package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public abstract class sj6 extends oi0 {
    public final Context x;
    public final wie y;

    public sj6(wie wieVar, Context context, boolean z, boolean z2) {
        super(z, z2);
        this.x = context;
        this.y = wieVar;
        new kp4(context, null).setIsSingleCell(true);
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
    public final void t(kg9 kg9Var, int i) {
        int i2;
        int i3 = kg9Var.f;
        View view = kg9Var.a;
        boolean z = true;
        if (i3 == 0) {
            TLRPC.TL_messageMediaVenue H = H(i);
            uj6 uj6Var = (uj6) view;
            if (H != null) {
                i2 = 2;
            } else {
                i2 = i;
            }
            if (i == b() - 1) {
                z = false;
            }
            uj6Var.a(H, i2, z, false);
        } else if (i3 == 1) {
            ((id5) view).setText(ki6.M0(2131748391, null));
        }
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        View id5Var;
        wie wieVar = this.y;
        Context context = this.x;
        if (i == 0) {
            id5Var = new uj6(context, wieVar);
        } else {
            id5Var = new id5(context, wieVar);
        }
        return new kg9(id5Var);
    }
}
