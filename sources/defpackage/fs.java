package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class fs extends tb9 {
    public final Context c;
    public final gs d;

    public fs(gs gsVar, Context context) {
        this.d = gsVar;
        this.c = context;
    }

    @Override
    public final boolean D(zc9 zc9Var) {
        if (zc9Var.f == 0) {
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
    public final void t(zc9 zc9Var, int i) {
        int i2;
        boolean z;
        int i3;
        View view = zc9Var.a;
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
            n09 n09Var = dsVar.f;
            i3 = ((e) gsVar).currentAccount;
            boolean D0 = nv6.d0(i3).D0(stickerSetCovered.set.id, true);
            dsVar.a(D0, false, false);
            fl6 fl6Var = gsVar.a;
            if (D0) {
                fl6Var.l(stickerSetCovered.set.id);
                if (n09Var != null) {
                    n09Var.a(false, false);
                }
            } else {
                if (fl6Var.h(stickerSetCovered.set.id) < 0) {
                    z2 = false;
                }
                if (n09Var != null) {
                    n09Var.a(z2, false);
                }
            }
            dsVar.setOnCheckedChangeListener(new o(this, stickerSetCovered, (byte) 13));
        } else if (d(i) == 2) {
            nqb nqbVar = (nqb) view;
            if (i == gsVar.x) {
                nqbVar.setTopPadding(17);
                nqbVar.setBottomPadding(10);
                if (gsVar.I == 5) {
                    i2 = 2131754120;
                } else {
                    i2 = 2131754109;
                }
                nqbVar.setText(ue6.M0(i2, null));
                return;
            }
            nqbVar.setTopPadding(10);
            nqbVar.setBottomPadding(17);
            nqbVar.setText(null);
        }
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        View view = null;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    view = new nqb(context);
                }
            } else {
                view = new zd6(context);
            }
        } else {
            ds dsVar = new ds(context, true);
            cub.h(etb.d6, null, dsVar);
            view = dsVar;
        }
        view.setLayoutParams(new lc9(-1, -2));
        return new zc9(view);
    }
}
