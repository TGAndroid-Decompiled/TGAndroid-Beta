package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public abstract class sj6 extends yh0 {
    public final Context x;
    public final cyb y;

    public sj6(cyb cybVar, Context context, boolean z, boolean z2) {
        super(z, z2);
        this.x = context;
        this.y = cybVar;
        new ro4(context, null).setIsSingleCell(true);
    }

    @Override
    public final boolean D(hh9 hh9Var) {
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
    public final void t(hh9 hh9Var, int i) {
        int i2;
        int i3 = hh9Var.f;
        View view = hh9Var.a;
        boolean z = true;
        if (i3 == 0) {
            TLRPC.TL_messageMediaVenue H = H(i);
            uj6 uj6Var = (uj6) view;
            if (H != null) {
                i2 = 2;
            } else {
                i2 = i;
            }
            if (i == b() - 1) {
                z = false;
            }
            uj6Var.a(H, i2, z, false);
        } else if (i3 == 1) {
            ((yb5) view).setText(ki6.M0(2131748470, null));
        }
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        View yb5Var;
        cyb cybVar = this.y;
        Context context = this.x;
        if (i == 0) {
            yb5Var = new uj6(context, cybVar);
        } else {
            yb5Var = new yb5(context, cybVar);
        }
        return new hh9(yb5Var);
    }
}
