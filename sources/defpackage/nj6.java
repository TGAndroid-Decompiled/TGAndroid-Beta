package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public abstract class nj6 extends yh0 {
    public final Context x;
    public final rxb y;

    public nj6(rxb rxbVar, Context context, boolean z, boolean z2) {
        super(z, z2);
        this.x = context;
        this.y = rxbVar;
        new oo4(context, null).setIsSingleCell(true);
    }

    @Override
    public final boolean D(bh9 bh9Var) {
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
    public final void t(bh9 bh9Var, int i) {
        int i2;
        int i3 = bh9Var.f;
        View view = bh9Var.a;
        boolean z = true;
        if (i3 == 0) {
            TLRPC.TL_messageMediaVenue H = H(i);
            pj6 pj6Var = (pj6) view;
            if (H != null) {
                i2 = 2;
            } else {
                i2 = i;
            }
            if (i == b() - 1) {
                z = false;
            }
            pj6Var.a(H, i2, z, false);
        } else if (i3 == 1) {
            ((sb5) view).setText(fi6.M0(2131748470, null));
        }
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        View sb5Var;
        rxb rxbVar = this.y;
        Context context = this.x;
        if (i == 0) {
            sb5Var = new pj6(context, rxbVar);
        } else {
            sb5Var = new sb5(context, rxbVar);
        }
        return new bh9(sb5Var);
    }
}
