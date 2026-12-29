package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public abstract class nk6 extends oi0 {
    public final Context x;
    public final ule y;

    public nk6(ule uleVar, Context context, boolean z, boolean z2) {
        super(z, z2);
        this.x = context;
        this.y = uleVar;
        new lp4(context, null).setIsSingleCell(true);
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
    public final void t(ci9 ci9Var, int i) {
        int i2;
        int i3 = ci9Var.f;
        View view = ci9Var.a;
        boolean z = true;
        if (i3 == 0) {
            TLRPC.TL_messageMediaVenue H = H(i);
            pk6 pk6Var = (pk6) view;
            if (H != null) {
                i2 = 2;
            } else {
                i2 = i;
            }
            if (i == b() - 1) {
                z = false;
            }
            pk6Var.a(H, i2, z, false);
        } else if (i3 == 1) {
            ((kd5) view).setText(fj6.M0(2131748358, null));
        }
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        View kd5Var;
        ule uleVar = this.y;
        Context context = this.x;
        if (i == 0) {
            kd5Var = new pk6(context, uleVar);
        } else {
            kd5Var = new kd5(context, uleVar);
        }
        return new ci9(kd5Var);
    }
}
