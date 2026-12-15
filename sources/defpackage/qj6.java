package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public abstract class qj6 extends yh0 {
    public final Context x;
    public final ayb y;

    public qj6(ayb aybVar, Context context, boolean z, boolean z2) {
        super(z, z2);
        this.x = context;
        this.y = aybVar;
        new ro4(context, null).setIsSingleCell(true);
    }

    @Override
    public final boolean D(fh9 fh9Var) {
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
    public final void t(fh9 fh9Var, int i) {
        int i2;
        int i3 = fh9Var.f;
        View view = fh9Var.a;
        boolean z = true;
        if (i3 == 0) {
            TLRPC.TL_messageMediaVenue H = H(i);
            sj6 sj6Var = (sj6) view;
            if (H != null) {
                i2 = 2;
            } else {
                i2 = i;
            }
            if (i == b() - 1) {
                z = false;
            }
            sj6Var.a(H, i2, z, false);
        } else if (i3 == 1) {
            ((vb5) view).setText(ii6.M0(2131748470, null));
        }
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        View vb5Var;
        ayb aybVar = this.y;
        Context context = this.x;
        if (i == 0) {
            vb5Var = new sj6(context, aybVar);
        } else {
            vb5Var = new vb5(context, aybVar);
        }
        return new fh9(vb5Var);
    }
}
