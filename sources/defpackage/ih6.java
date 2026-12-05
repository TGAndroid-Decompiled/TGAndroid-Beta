package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public abstract class ih6 extends nh0 {
    public final Context x;
    public final hvb y;

    public ih6(hvb hvbVar, Context context, boolean z, boolean z2) {
        super(z, z2);
        this.x = context;
        this.y = hvbVar;
        new vn4(context, null).setIsSingleCell(true);
    }

    @Override
    public final boolean D(ue9 ue9Var) {
        return true;
    }

    public final TLRPC.TL_messageMediaVenue H(int i) {
        int i2;
        ArrayList arrayList = this.f;
        if (!arrayList.isEmpty() && i - 1 >= 0 && i2 < arrayList.size()) {
            return (TLRPC.TL_messageMediaVenue) arrayList.get(i2);
        }
        return null;
    }

    @Override
    public final int b() {
        ArrayList arrayList = this.f;
        if (arrayList.isEmpty()) {
            if (this.w) {
                return 3;
            }
            return 0;
        }
        return arrayList.size() + 1;
    }

    @Override
    public final int d(int i) {
        if (i == 0 && !this.f.isEmpty()) {
            return 1;
        }
        return 0;
    }

    @Override
    public final void t(ue9 ue9Var, int i) {
        int i2;
        int i3 = ue9Var.f;
        View view = ue9Var.a;
        boolean z = true;
        if (i3 == 0) {
            TLRPC.TL_messageMediaVenue H = H(i);
            kh6 kh6Var = (kh6) view;
            if (H != null) {
                i2 = 2;
            } else {
                i2 = i;
            }
            if (i == b() - 1) {
                z = false;
            }
            kh6Var.a(H, i2, z, false);
        } else if (i3 == 1) {
            ((q95) view).setText(ag6.M0(2131748495, null));
        }
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        View q95Var;
        hvb hvbVar = this.y;
        Context context = this.x;
        if (i == 0) {
            q95Var = new kh6(context, hvbVar);
        } else {
            q95Var = new q95(context, hvbVar);
        }
        return new ue9(q95Var);
    }
}
