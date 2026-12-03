package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ts extends lc9 {
    public final Context c;
    public final us d;

    public ts(us usVar, Context context) {
        this.d = usVar;
        this.c = context;
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        if (pd9Var.f == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.d.H;
    }

    @Override
    public final int d(int i) {
        us usVar = this.d;
        if (i < usVar.y || i >= usVar.E) {
            if (i == usVar.F) {
                return 1;
            }
            if (i != usVar.G && i != usVar.x) {
                return 0;
            }
            return 2;
        }
        return 0;
    }

    @Override
    public final void t(pd9 pd9Var, int i) {
        int i2;
        boolean z;
        int i3;
        View view = pd9Var.a;
        us usVar = this.d;
        ArrayList arrayList = usVar.h;
        if (d(i) == 0) {
            int i4 = i - usVar.y;
            rs rsVar = (rs) view;
            TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList.get(i4);
            boolean z2 = true;
            if (i4 != arrayList.size() - 1) {
                z = true;
            } else {
                z = false;
            }
            rsVar.b(stickerSetCovered, z);
            e19 e19Var = rsVar.f;
            i3 = ((e) usVar).currentAccount;
            boolean D0 = iw6.d0(i3).D0(stickerSetCovered.set.id, true);
            rsVar.a(D0, false, false);
            bm6 bm6Var = usVar.a;
            if (D0) {
                bm6Var.l(stickerSetCovered.set.id);
                if (e19Var != null) {
                    e19Var.a(false, false);
                }
            } else {
                if (bm6Var.h(stickerSetCovered.set.id) < 0) {
                    z2 = false;
                }
                if (e19Var != null) {
                    e19Var.a(z2, false);
                }
            }
            rsVar.setOnCheckedChangeListener(new o(this, stickerSetCovered, (byte) 13));
        } else if (d(i) == 2) {
            grb grbVar = (grb) view;
            if (i == usVar.x) {
                grbVar.setTopPadding(17);
                grbVar.setBottomPadding(10);
                if (usVar.I == 5) {
                    i2 = 2131754120;
                } else {
                    i2 = 2131754109;
                }
                grbVar.setText(qf6.M0(i2, null));
                return;
            }
            grbVar.setTopPadding(10);
            grbVar.setBottomPadding(17);
            grbVar.setText(null);
        }
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        View view = null;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    view = new grb(context);
                }
            } else {
                view = new ve6(context);
            }
        } else {
            rs rsVar = new rs(context, true);
            uub.h(wtb.d6, null, rsVar);
            view = rsVar;
        }
        view.setLayoutParams(new bd9(-1, -2));
        return new pd9(view);
    }
}
