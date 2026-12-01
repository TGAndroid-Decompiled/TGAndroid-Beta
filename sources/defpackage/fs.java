package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class fs extends sb9 {
    public final Context c;
    public final gs d;

    public fs(gs gsVar, Context context) {
        this.d = gsVar;
        this.c = context;
    }

    @Override
    public final boolean D(yc9 yc9Var) {
        if (yc9Var.f == 0) {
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
        gs gsVar = this.d;
        if (i < gsVar.y || i >= gsVar.E) {
            if (i == gsVar.F) {
                return 1;
            }
            if (i != gsVar.G && i != gsVar.x) {
                return 0;
            }
            return 2;
        }
        return 0;
    }

    @Override
    public final void t(yc9 yc9Var, int i) {
        int i2;
        boolean z;
        int i3;
        View view = yc9Var.a;
        gs gsVar = this.d;
        ArrayList arrayList = gsVar.h;
        if (d(i) == 0) {
            int i4 = i - gsVar.y;
            ds dsVar = (ds) view;
            TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList.get(i4);
            boolean z2 = true;
            if (i4 != arrayList.size() - 1) {
                z = true;
            } else {
                z = false;
            }
            dsVar.b(stickerSetCovered, z);
            m09 m09Var = dsVar.f;
            i3 = ((e) gsVar).currentAccount;
            boolean D0 = ov6.d0(i3).D0(stickerSetCovered.set.id, true);
            dsVar.a(D0, false, false);
            gl6 gl6Var = gsVar.a;
            if (D0) {
                gl6Var.l(stickerSetCovered.set.id);
                if (m09Var != null) {
                    m09Var.a(false, false);
                }
            } else {
                if (gl6Var.h(stickerSetCovered.set.id) < 0) {
                    z2 = false;
                }
                if (m09Var != null) {
                    m09Var.a(z2, false);
                }
            }
            dsVar.setOnCheckedChangeListener(new o(this, stickerSetCovered, (byte) 13));
        } else if (d(i) == 2) {
            lqb lqbVar = (lqb) view;
            if (i == gsVar.x) {
                lqbVar.setTopPadding(17);
                lqbVar.setBottomPadding(10);
                if (gsVar.I == 5) {
                    i2 = 2131754120;
                } else {
                    i2 = 2131754109;
                }
                lqbVar.setText(ve6.M0(i2, null));
                return;
            }
            lqbVar.setTopPadding(10);
            lqbVar.setBottomPadding(17);
            lqbVar.setText(null);
        }
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        View view = null;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    view = new lqb(context);
                }
            } else {
                view = new ae6(context);
            }
        } else {
            ds dsVar = new ds(context, true);
            aub.h(ctb.d6, null, dsVar);
            view = dsVar;
        }
        view.setLayoutParams(new kc9(-1, -2));
        return new yc9(view);
    }
}
