package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ft extends cg9 {
    public final Context c;
    public final gt d;

    public ft(gt gtVar, Context context) {
        this.d = gtVar;
        this.c = context;
    }

    @Override
    public final boolean D(eh9 eh9Var) {
        if (eh9Var.f == 0) {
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
        gt gtVar = this.d;
        if (i < gtVar.y || i >= gtVar.E) {
            if (i == gtVar.F) {
                return 1;
            }
            if (i != gtVar.G && i != gtVar.x) {
                return 0;
            }
            return 2;
        }
        return 0;
    }

    @Override
    public final void t(eh9 eh9Var, int i) {
        int i2;
        boolean z;
        int i3;
        View view = eh9Var.a;
        gt gtVar = this.d;
        ArrayList arrayList = gtVar.h;
        if (d(i) == 0) {
            int i4 = i - gtVar.y;
            dt dtVar = (dt) view;
            TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList.get(i4);
            boolean z2 = true;
            if (i4 != arrayList.size() - 1) {
                z = true;
            } else {
                z = false;
            }
            dtVar.b(stickerSetCovered, z);
            z49 z49Var = dtVar.f;
            i3 = ((e) gtVar).currentAccount;
            boolean D0 = py6.d0(i3).D0(stickerSetCovered.set.id, true);
            dtVar.a(D0, false, false);
            to6 to6Var = gtVar.a;
            if (D0) {
                to6Var.l(stickerSetCovered.set.id);
                if (z49Var != null) {
                    z49Var.a(false, false);
                }
            } else {
                if (to6Var.h(stickerSetCovered.set.id) < 0) {
                    z2 = false;
                }
                if (z49Var != null) {
                    z49Var.a(z2, false);
                }
            }
            dtVar.setOnCheckedChangeListener(new o(this, stickerSetCovered, (byte) 13));
        } else if (d(i) == 2) {
            mvb mvbVar = (mvb) view;
            if (i == gtVar.x) {
                mvbVar.setTopPadding(17);
                mvbVar.setBottomPadding(10);
                if (gtVar.I == 5) {
                    i2 = 2131754120;
                } else {
                    i2 = 2131754109;
                }
                mvbVar.setText(hi6.M0(i2, null));
                return;
            }
            mvbVar.setTopPadding(10);
            mvbVar.setBottomPadding(17);
            mvbVar.setText(null);
        }
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        View view = null;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    view = new mvb(context);
                }
            } else {
                view = new mh6(context);
            }
        } else {
            dt dtVar = new dt(context, true);
            ezb.h(cyb.X5, null, dtVar);
            view = dtVar;
        }
        view.setLayoutParams(new qg9(-1, -2));
        return new eh9(view);
    }
}
