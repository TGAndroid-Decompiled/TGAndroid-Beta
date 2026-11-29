package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public abstract class ve6 extends ph0 {
    public final Context x;
    public final wqb y;

    public ve6(wqb wqbVar, Context context, boolean z, boolean z2) {
        super(z, z2);
        this.x = context;
        this.y = wqbVar;
        new xl4(context, null).setIsSingleCell(true);
    }

    @Override
    public final boolean D(xa9 xa9Var) {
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
    public final void t(xa9 xa9Var, int i) {
        int i2;
        int i3 = xa9Var.f;
        View view = xa9Var.a;
        boolean z = true;
        if (i3 == 0) {
            TLRPC.TL_messageMediaVenue H = H(i);
            xe6 xe6Var = (xe6) view;
            if (H != null) {
                i2 = 2;
            } else {
                i2 = i;
            }
            if (i == b() - 1) {
                z = false;
            }
            xe6Var.a(H, i2, z, false);
        } else if (i3 == 1) {
            ((h75) view).setText(nd6.M0(2131748474, null));
        }
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        View h75Var;
        wqb wqbVar = this.y;
        Context context = this.x;
        if (i == 0) {
            h75Var = new xe6(context, wqbVar);
        } else {
            h75Var = new h75(context, wqbVar);
        }
        return new xa9(h75Var);
    }
}
