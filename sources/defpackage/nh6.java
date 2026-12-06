package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public abstract class nh6 extends rh0 {
    public final Context x;
    public final nvb y;

    public nh6(nvb nvbVar, Context context, boolean z, boolean z2) {
        super(z, z2);
        this.x = context;
        this.y = nvbVar;
        new wn4(context, null).setIsSingleCell(true);
    }

    @Override
    public final boolean D(ef9 ef9Var) {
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
    public final void t(ef9 ef9Var, int i) {
        int i2;
        int i3 = ef9Var.f;
        View view = ef9Var.a;
        boolean z = true;
        if (i3 == 0) {
            TLRPC.TL_messageMediaVenue H = H(i);
            ph6 ph6Var = (ph6) view;
            if (H != null) {
                i2 = 2;
            } else {
                i2 = i;
            }
            if (i == b() - 1) {
                z = false;
            }
            ph6Var.a(H, i2, z, false);
        } else if (i3 == 1) {
            ((w95) view).setText(fg6.M0(2131748496, null));
        }
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        View w95Var;
        nvb nvbVar = this.y;
        Context context = this.x;
        if (i == 0) {
            w95Var = new ph6(context, nvbVar);
        } else {
            w95Var = new w95(context, nvbVar);
        }
        return new ef9(w95Var);
    }
}
