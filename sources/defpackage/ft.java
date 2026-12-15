package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ft extends dg9 {
    public final Context c;
    public final gt d;

    public ft(gt gtVar, Context context) {
        this.d = gtVar;
        this.c = context;
    }

    @Override
    public final boolean D(fh9 fh9Var) {
        if (fh9Var.f == 0) {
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
    public final void t(fh9 fh9Var, int i) {
        int i2;
        boolean z;
        int i3;
        View view = fh9Var.a;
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
            a59 a59Var = dtVar.f;
            i3 = ((e) gtVar).currentAccount;
            boolean D0 = qy6.d0(i3).D0(stickerSetCovered.set.id, true);
            dtVar.a(D0, false, false);
            uo6 uo6Var = gtVar.a;
            if (D0) {
                uo6Var.l(stickerSetCovered.set.id);
                if (a59Var != null) {
                    a59Var.a(false, false);
                }
            } else {
                if (uo6Var.h(stickerSetCovered.set.id) < 0) {
                    z2 = false;
                }
                if (a59Var != null) {
                    a59Var.a(z2, false);
                }
            }
            dtVar.setOnCheckedChangeListener(new o(this, stickerSetCovered, (byte) 13));
        } else if (d(i) == 2) {
            ovb ovbVar = (ovb) view;
            if (i == gtVar.x) {
                ovbVar.setTopPadding(17);
                ovbVar.setBottomPadding(10);
                if (gtVar.I == 5) {
                    i2 = 2131754120;
                } else {
                    i2 = 2131754109;
                }
                ovbVar.setText(ii6.M0(i2, null));
                return;
            }
            ovbVar.setTopPadding(10);
            ovbVar.setBottomPadding(17);
            ovbVar.setText(null);
        }
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        View view = null;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    view = new ovb(context);
                }
            } else {
                view = new nh6(context);
            }
        } else {
            dt dtVar = new dt(context, true);
            gzb.h(eyb.X5, null, dtVar);
            view = dtVar;
        }
        view.setLayoutParams(new rg9(-1, -2));
        return new fh9(view);
    }
}
