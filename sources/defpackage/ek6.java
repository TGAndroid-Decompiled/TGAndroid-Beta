package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public abstract class ek6 extends yh0 {
    public final Context x;
    public final k0c y;

    public ek6(k0c k0cVar, Context context, boolean z, boolean z2) {
        super(z, z2);
        this.x = context;
        this.y = k0cVar;
        new po4(context, null).setIsSingleCell(true);
    }

    @Override
    public final boolean D(cj9 cj9Var) {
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
    public final void t(cj9 cj9Var, int i) {
        int i2;
        int i3 = cj9Var.f;
        View view = cj9Var.a;
        boolean z = true;
        if (i3 == 0) {
            TLRPC.TL_messageMediaVenue H = H(i);
            gk6 gk6Var = (gk6) view;
            if (H != null) {
                i2 = 2;
            } else {
                i2 = i;
            }
            if (i == b() - 1) {
                z = false;
            }
            gk6Var.a(H, i2, z, false);
        } else if (i3 == 1) {
            ((ec5) view).setText(wi6.M0(2131748421, null));
        }
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        View ec5Var;
        k0c k0cVar = this.y;
        Context context = this.x;
        if (i == 0) {
            ec5Var = new gk6(context, k0cVar);
        } else {
            ec5Var = new ec5(context, k0cVar);
        }
        return new cj9(ec5Var);
    }
}
