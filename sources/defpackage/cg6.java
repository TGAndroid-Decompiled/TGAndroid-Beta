package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public abstract class cg6 extends zg0 {
    public final Context x;
    public final atb y;

    public cg6(atb atbVar, Context context, boolean z, boolean z2) {
        super(z, z2);
        this.x = context;
        this.y = atbVar;
        new rm4(context, null).setIsSingleCell(true);
    }

    @Override
    public final boolean D(zc9 zc9Var) {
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
    public final void t(zc9 zc9Var, int i) {
        int i2;
        int i3 = zc9Var.f;
        View view = zc9Var.a;
        boolean z = true;
        if (i3 == 0) {
            TLRPC.TL_messageMediaVenue H = H(i);
            eg6 eg6Var = (eg6) view;
            if (H != null) {
                i2 = 2;
            } else {
                i2 = i;
            }
            if (i == b() - 1) {
                z = false;
            }
            eg6Var.a(H, i2, z, false);
        } else if (i3 == 1) {
            ((m85) view).setText(ue6.M0(2131748495, null));
        }
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
        View m85Var;
        atb atbVar = this.y;
        Context context = this.x;
        if (i == 0) {
            m85Var = new eg6(context, atbVar);
        } else {
            m85Var = new m85(context, atbVar);
        }
        return new zc9(m85Var);
    }
}
