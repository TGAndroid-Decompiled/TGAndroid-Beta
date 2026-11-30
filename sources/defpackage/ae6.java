package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public abstract class ae6 extends og0 {
    public final Context x;
    public final kqb y;

    public ae6(kqb kqbVar, Context context, boolean z, boolean z2) {
        super(z, z2);
        this.x = context;
        this.y = kqbVar;
        new pl4(context, null).setIsSingleCell(true);
    }

    @Override
    public final boolean D(na9 na9Var) {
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
    public final void t(na9 na9Var, int i) {
        int i2;
        int i3 = na9Var.f;
        View view = na9Var.a;
        boolean z = true;
        if (i3 == 0) {
            TLRPC.TL_messageMediaVenue H = H(i);
            ce6 ce6Var = (ce6) view;
            if (H != null) {
                i2 = 2;
            } else {
                i2 = i;
            }
            if (i == b() - 1) {
                z = false;
            }
            ce6Var.a(H, i2, z, false);
        } else if (i3 == 1) {
            ((m65) view).setText(sc6.M0(2131748498, null));
        }
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        View m65Var;
        kqb kqbVar = this.y;
        Context context = this.x;
        if (i == 0) {
            m65Var = new ce6(context, kqbVar);
        } else {
            m65Var = new m65(context, kqbVar);
        }
        return new na9(m65Var);
    }
}
