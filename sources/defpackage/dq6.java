package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public abstract class dq6 extends kj0 {
    public final Context x;
    public final z6c y;

    public dq6(z6c z6cVar, Context context, boolean z, boolean z2) {
        super(z, z2);
        this.x = context;
        this.y = z6cVar;
        new nt4(context, null).setIsSingleCell(true);
    }

    @Override
    public final boolean D(vo9 vo9Var) {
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
    public final void t(vo9 vo9Var, int i) {
        int i2;
        int i3 = vo9Var.f;
        View view = vo9Var.a;
        boolean z = true;
        if (i3 == 0) {
            TLRPC.TL_messageMediaVenue H = H(i);
            fq6 fq6Var = (fq6) view;
            if (H != null) {
                i2 = 2;
            } else {
                i2 = i;
            }
            if (i == b() - 1) {
                z = false;
            }
            fq6Var.a(H, i2, z, false);
        } else if (i3 == 1) {
            ((rh5) view).setText(uo6.M0(2131748391, null));
        }
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        View rh5Var;
        z6c z6cVar = this.y;
        Context context = this.x;
        if (i == 0) {
            rh5Var = new fq6(context, z6cVar);
        } else {
            rh5Var = new rh5(context, z6cVar);
        }
        return new vo9(rh5Var);
    }
}
