package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class kf9 extends d01 {
    public final ArrayList R1;
    public final ArrayList S1;
    public final bxb T1;
    public final v85 U1;
    public jf9 V1;
    public hf9 W1;

    public kf9(e eVar, vjd vjdVar, bxb bxbVar) {
        super(eVar, false);
        this.R1 = new ArrayList();
        this.S1 = new ArrayList();
        this.t1 = 0.3f;
        this.T1 = bxbVar;
        ArrayList<fjc> arrayList = vjdVar.my_boosts;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            fjc fjcVar = arrayList.get(i);
            i++;
            fjc fjcVar2 = fjcVar;
            ukc ukcVar = fjcVar2.peer;
            if (ukcVar != null && gj3.n(ukcVar) != (-bxbVar.id)) {
                this.S1.add(fjcVar2);
            }
        }
        ys0 ys0Var = new ys0(getContext(), this.K0, this.m1);
        ys0Var.setClickable(true);
        ys0Var.setOrientation(1);
        ys0Var.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
        ane.h(yle.b5, this.K0, ys0Var);
        v85 v85Var = new v85(getContext(), this.K0);
        this.U1 = v85Var;
        v85Var.k();
        v85Var.setCounterColor(-6785796);
        v85Var.setOnClickListener(new rz8(this, bxbVar, (byte) 6));
        ys0Var.addView(v85Var, euh.r(-1, 48, 87));
        ViewGroup viewGroup = this.b;
        int i2 = this.v0;
        viewGroup.addView(ys0Var, euh.f(-2.0f, -1, 87, i2, 0, i2, 0));
        ch9 ch9Var = this.m1;
        int i3 = this.v0;
        ch9Var.setPadding(i3, 0, i3, nm.M(64.0f));
        this.m1.setOnItemClickListener(new k0(this, bxbVar, (byte) 20));
        D();
        S0();
        U0(false);
        o41.a(this.c, new o00((byte) 12));
    }

    @Override
    public final bh9 C0(ch9 ch9Var) {
        return new vc(this, (byte) 15);
    }

    @Override
    public final CharSequence F0() {
        return fj6.M0(2131753276, null);
    }

    public final void U0(boolean z) {
        v85 v85Var = this.U1;
        boolean z2 = false;
        v85Var.setShowZero(false);
        ArrayList arrayList = this.R1;
        if (arrayList.size() > 1) {
            v85Var.i(fj6.M0(2131753271, null), z, true);
        } else {
            v85Var.i(fj6.M0(2131753276, null), z, true);
        }
        v85Var.c(arrayList.size(), z);
        if (arrayList.size() > 0) {
            z2 = true;
        }
        v85Var.setEnabled(z2);
    }

    @Override
    public final void j0() {
        this.W1.start();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.W1 = new hf9(this);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.W1.cancel();
    }
}
