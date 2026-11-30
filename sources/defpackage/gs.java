package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class gs extends k99 {
    public final Context c;
    public final hs d;

    public gs(hs hsVar, Context context) {
        this.d = hsVar;
        this.c = context;
    }

    @Override
    public final boolean D(na9 na9Var) {
        if (na9Var.f == 0) {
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
        hs hsVar = this.d;
        if (i < hsVar.y || i >= hsVar.E) {
            if (i == hsVar.F) {
                return 1;
            }
            if (i != hsVar.G && i != hsVar.x) {
                return 0;
            }
            return 2;
        }
        return 0;
    }

    @Override
    public final void t(na9 na9Var, int i) {
        int i2;
        boolean z;
        int i3;
        View view = na9Var.a;
        hs hsVar = this.d;
        ArrayList arrayList = hsVar.h;
        if (d(i) == 0) {
            int i4 = i - hsVar.y;
            es esVar = (es) view;
            TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList.get(i4);
            boolean z2 = true;
            if (i4 != arrayList.size() - 1) {
                z = true;
            } else {
                z = false;
            }
            esVar.b(stickerSetCovered, z);
            ay8 ay8Var = esVar.f;
            i3 = ((e) hsVar).currentAccount;
            boolean D0 = ot6.d0(i3).D0(stickerSetCovered.set.id, true);
            esVar.a(D0, false, false);
            ej6 ej6Var = hsVar.a;
            if (D0) {
                ej6Var.l(stickerSetCovered.set.id);
                if (ay8Var != null) {
                    ay8Var.a(false, false);
                }
            } else {
                if (ej6Var.h(stickerSetCovered.set.id) < 0) {
                    z2 = false;
                }
                if (ay8Var != null) {
                    ay8Var.a(z2, false);
                }
            }
            esVar.setOnCheckedChangeListener(new o(this, stickerSetCovered, (byte) 13));
        } else if (d(i) == 2) {
            xnb xnbVar = (xnb) view;
            if (i == hsVar.x) {
                xnbVar.setTopPadding(17);
                xnbVar.setBottomPadding(10);
                if (hsVar.I == 5) {
                    i2 = 2131754120;
                } else {
                    i2 = 2131754109;
                }
                xnbVar.setText(sc6.M0(i2, null));
                return;
            }
            xnbVar.setTopPadding(10);
            xnbVar.setBottomPadding(17);
            xnbVar.setText(null);
        }
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        View view = null;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    view = new xnb(context);
                }
            } else {
                view = new yb6(context);
            }
        } else {
            es esVar = new es(context, true);
            nrb.h(pqb.d6, null, esVar);
            view = esVar;
        }
        view.setLayoutParams(new z99(-1, -2));
        return new na9(view);
    }
}
