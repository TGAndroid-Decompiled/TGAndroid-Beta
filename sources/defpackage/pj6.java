package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public abstract class pj6 extends yh0 {
    public final Context x;
    public final yxb y;

    public pj6(yxb yxbVar, Context context, boolean z, boolean z2) {
        super(z, z2);
        this.x = context;
        this.y = yxbVar;
        new qo4(context, null).setIsSingleCell(true);
    }

    @Override
    public final boolean D(eh9 eh9Var) {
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
    public final void t(eh9 eh9Var, int i) {
        int i2;
        int i3 = eh9Var.f;
        View view = eh9Var.a;
        boolean z = true;
        if (i3 == 0) {
            TLRPC.TL_messageMediaVenue H = H(i);
            rj6 rj6Var = (rj6) view;
            if (H != null) {
                i2 = 2;
            } else {
                i2 = i;
            }
            if (i == b() - 1) {
                z = false;
            }
            rj6Var.a(H, i2, z, false);
        } else if (i3 == 1) {
            ((ub5) view).setText(hi6.M0(2131748470, null));
        }
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        View ub5Var;
        yxb yxbVar = this.y;
        Context context = this.x;
        if (i == 0) {
            ub5Var = new rj6(context, yxbVar);
        } else {
            ub5Var = new ub5(context, yxbVar);
        }
        return new eh9(ub5Var);
    }
}
