package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public abstract class si6 extends xh0 {
    public final Context x;
    public final iwb y;

    public si6(iwb iwbVar, Context context, boolean z, boolean z2) {
        super(z, z2);
        this.x = context;
        this.y = iwbVar;
        new bo4(context, null).setIsSingleCell(true);
    }

    @Override
    public final boolean D(ig9 ig9Var) {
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
    public final void t(ig9 ig9Var, int i) {
        int i2;
        int i3 = ig9Var.f;
        View view = ig9Var.a;
        boolean z = true;
        if (i3 == 0) {
            TLRPC.TL_messageMediaVenue H = H(i);
            ui6 ui6Var = (ui6) view;
            if (H != null) {
                i2 = 2;
            } else {
                i2 = i;
            }
            if (i == b() - 1) {
                z = false;
            }
            ui6Var.a(H, i2, z, false);
        } else if (i3 == 1) {
            ((bb5) view).setText(kh6.M0(2131748487, null));
        }
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        View bb5Var;
        iwb iwbVar = this.y;
        Context context = this.x;
        if (i == 0) {
            bb5Var = new ui6(context, iwbVar);
        } else {
            bb5Var = new bb5(context, iwbVar);
        }
        return new ig9(bb5Var);
    }
}
