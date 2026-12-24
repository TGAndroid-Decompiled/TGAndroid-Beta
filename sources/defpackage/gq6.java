package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public abstract class gq6 extends kj0 {
    public final Context x;
    public final h8c y;

    public gq6(h8c h8cVar, Context context, boolean z, boolean z2) {
        super(z, z2);
        this.x = context;
        this.y = h8cVar;
        new pt4(context, null).setIsSingleCell(true);
    }

    @Override
    public final boolean D(vp9 vp9Var) {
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
    public final void t(vp9 vp9Var, int i) {
        int i2;
        int i3 = vp9Var.f;
        View view = vp9Var.a;
        boolean z = true;
        if (i3 == 0) {
            TLRPC.TL_messageMediaVenue H = H(i);
            iq6 iq6Var = (iq6) view;
            if (H != null) {
                i2 = 2;
            } else {
                i2 = i;
            }
            if (i == b() - 1) {
                z = false;
            }
            iq6Var.a(H, i2, z, false);
        } else if (i3 == 1) {
            ((vh5) view).setText(xo6.M0(2131748388, null));
        }
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        View vh5Var;
        h8c h8cVar = this.y;
        Context context = this.x;
        if (i == 0) {
            vh5Var = new iq6(context, h8cVar);
        } else {
            vh5Var = new vh5(context, h8cVar);
        }
        return new vp9(vh5Var);
    }
}
