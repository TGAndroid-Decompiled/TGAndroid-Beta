package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public abstract class dg6 extends zg0 {
    public final Context x;
    public final ysb y;

    public dg6(ysb ysbVar, Context context, boolean z, boolean z2) {
        super(z, z2);
        this.x = context;
        this.y = ysbVar;
        new sm4(context, null).setIsSingleCell(true);
    }

    @Override
    public final boolean D(yc9 yc9Var) {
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
    public final void t(yc9 yc9Var, int i) {
        int i2;
        int i3 = yc9Var.f;
        View view = yc9Var.a;
        boolean z = true;
        if (i3 == 0) {
            TLRPC.TL_messageMediaVenue H = H(i);
            fg6 fg6Var = (fg6) view;
            if (H != null) {
                i2 = 2;
            } else {
                i2 = i;
            }
            if (i == b() - 1) {
                z = false;
            }
            fg6Var.a(H, i2, z, false);
        } else if (i3 == 1) {
            ((n85) view).setText(ve6.M0(2131748498, null));
        }
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        View n85Var;
        ysb ysbVar = this.y;
        Context context = this.x;
        if (i == 0) {
            n85Var = new fg6(context, ysbVar);
        } else {
            n85Var = new n85(context, ysbVar);
        }
        return new yc9(n85Var);
    }
}
