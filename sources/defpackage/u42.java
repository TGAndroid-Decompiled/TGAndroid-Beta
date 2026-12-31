package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
public final class u42 extends ii0 {
    public final byte H;
    public final ss7 I;
    public final Context x;
    public final wue y;

    public u42(wue wueVar, Context context, boolean z, boolean z2) {
        super(z, z2);
        this.x = context;
        this.y = wueVar;
        new zm4(context, null).setIsSingleCell(true);
    }

    @Override
    public final boolean D(rc9 rc9Var) {
        return true;
    }

    public final mgc H(int i) {
        int i2;
        ArrayList arrayList = this.f;
        if (!arrayList.isEmpty() && i - 1 >= 0 && i2 < arrayList.size()) {
            return (mgc) arrayList.get(i2);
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
    public final void f() {
        byte b = this.H;
        ss7 ss7Var = this.I;
        switch (b) {
            case 0:
                x42 x42Var = (x42) ss7Var;
                u42 u42Var = x42Var.l0;
                woa woaVar = x42Var.Q;
                if (woaVar != null) {
                    woaVar.setShowSearchProgress(u42Var.w);
                }
                TextView textView = x42Var.P;
                if (textView != null) {
                    textView.setText(rf6.a0(null, null, 2131747701, u42Var.h));
                }
                super.f();
                return;
            default:
                vg6 vg6Var = (vg6) ss7Var;
                woa woaVar2 = vg6Var.r;
                if (woaVar2 != null) {
                    woaVar2.setShowSearchProgress(vg6Var.W.w);
                }
                TextView textView2 = vg6Var.n;
                if (textView2 != null) {
                    textView2.setText(rf6.a0(null, null, 2131747701, vg6Var.W.h));
                }
                super.f();
                return;
        }
    }

    @Override
    public final void t(rc9 rc9Var, int i) {
        int i2;
        int i3 = rc9Var.f;
        View view = rc9Var.a;
        boolean z = true;
        if (i3 == 0) {
            mgc H = H(i);
            yg6 yg6Var = (yg6) view;
            if (H != null) {
                i2 = 2;
            } else {
                i2 = i;
            }
            if (i == b() - 1) {
                z = false;
            }
            yg6Var.a(H, i2, z, false);
        } else if (i3 == 1) {
            ((qa5) view).setText(rf6.M0(2131748358, null));
        }
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        View qa5Var;
        wue wueVar = this.y;
        Context context = this.x;
        if (i == 0) {
            qa5Var = new yg6(context, wueVar);
        } else {
            qa5Var = new qa5(context, wueVar);
        }
        return new rc9(qa5Var);
    }

    public u42(x42 x42Var, Context context, wue wueVar, boolean z) {
        this(wueVar, context, z, false);
        this.H = (byte) 0;
        this.I = x42Var;
    }

    public u42(vg6 vg6Var, Context context, wue wueVar, boolean z) {
        this(wueVar, context, false, z);
        this.H = (byte) 1;
        this.I = vg6Var;
    }
}
