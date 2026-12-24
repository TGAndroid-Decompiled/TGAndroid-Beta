package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class hu extends to9 {
    public final Context c;
    public final iu d;

    public hu(iu iuVar, Context context) {
        this.d = iuVar;
        this.c = context;
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        if (vp9Var.f == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.d.K;
    }

    @Override
    public final int d(int i) {
        iu iuVar = this.d;
        if (i < iuVar.y || i >= iuVar.H) {
            if (i == iuVar.I) {
                return 1;
            }
            if (i != iuVar.J && i != iuVar.x) {
                return 0;
            }
            return 2;
        }
        return 0;
    }

    @Override
    public final void t(vp9 vp9Var, int i) {
        int i2;
        boolean z;
        int i3;
        View view = vp9Var.a;
        iu iuVar = this.d;
        ArrayList arrayList = iuVar.h;
        if (d(i) == 0) {
            int i4 = i - iuVar.y;
            fu fuVar = (fu) view;
            TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList.get(i4);
            boolean z2 = true;
            if (i4 != arrayList.size() - 1) {
                z = true;
            } else {
                z = false;
            }
            fuVar.b(stickerSetCovered, z);
            md9 md9Var = fuVar.f;
            i3 = ((e) iuVar).currentAccount;
            boolean E0 = x57.e0(i3).E0(stickerSetCovered.set.id, true);
            fuVar.a(E0, false, false);
            mv6 mv6Var = iuVar.a;
            if (E0) {
                mv6Var.l(stickerSetCovered.set.id);
                if (md9Var != null) {
                    md9Var.a(false, false);
                }
            } else {
                if (mv6Var.h(stickerSetCovered.set.id) < 0) {
                    z2 = false;
                }
                if (md9Var != null) {
                    md9Var.a(z2, false);
                }
            }
            fuVar.setOnCheckedChangeListener(new n(this, stickerSetCovered, (byte) 13));
        } else if (d(i) == 2) {
            s5c s5cVar = (s5c) view;
            if (i == iuVar.x) {
                s5cVar.setTopPadding(17);
                s5cVar.setBottomPadding(10);
                if (iuVar.L == 5) {
                    i2 = 2131754088;
                } else {
                    i2 = 2131754077;
                }
                s5cVar.setText(xo6.M0(i2, null));
                return;
            }
            s5cVar.setTopPadding(10);
            s5cVar.setBottomPadding(17);
            s5cVar.setText(null);
        }
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        View view = null;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    view = new s5c(context);
                }
            } else {
                view = new co6(context);
            }
        } else {
            fu fuVar = new fu(context, true);
            n9c.h(l8c.X5, null, fuVar);
            view = fuVar;
        }
        view.setLayoutParams(new hp9(-1, -2));
        return new vp9(view);
    }
}
