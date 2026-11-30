package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public abstract class ff6 extends og0 {
    public final Context x;
    public final trb y;

    public ff6(trb trbVar, Context context, boolean z, boolean z2) {
        super(z, z2);
        this.x = context;
        this.y = trbVar;
        new ul4(context, null).setIsSingleCell(true);
    }

    @Override
    public final boolean D(ub9 ub9Var) {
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
    public final void t(ub9 ub9Var, int i) {
        int i2;
        int i3 = ub9Var.f;
        View view = ub9Var.a;
        boolean z = true;
        if (i3 == 0) {
            TLRPC.TL_messageMediaVenue H = H(i);
            hf6 hf6Var = (hf6) view;
            if (H != null) {
                i2 = 2;
            } else {
                i2 = i;
            }
            if (i == b() - 1) {
                z = false;
            }
            hf6Var.a(H, i2, z, false);
        } else if (i3 == 1) {
            ((p75) view).setText(xd6.M0(2131748498, null));
        }
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        View p75Var;
        trb trbVar = this.y;
        Context context = this.x;
        if (i == 0) {
            p75Var = new hf6(context, trbVar);
        } else {
            p75Var = new p75(context, trbVar);
        }
        return new ub9(p75Var);
    }
}
