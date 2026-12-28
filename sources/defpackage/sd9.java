package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class sd9 extends d01 {
    public final ArrayList R1;
    public final ArrayList S1;
    public final tub T1;
    public final u85 U1;
    public rd9 V1;
    public pd9 W1;

    public sd9(e eVar, bhd bhdVar, tub tubVar) {
        super(eVar, false);
        this.R1 = new ArrayList();
        this.S1 = new ArrayList();
        this.t1 = 0.3f;
        this.T1 = tubVar;
        ArrayList<ngc> arrayList = bhdVar.my_boosts;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            ngc ngcVar = arrayList.get(i);
            i++;
            ngc ngcVar2 = ngcVar;
            cic cicVar = ngcVar2.peer;
            if (cicVar != null && fj3.n(cicVar) != (-tubVar.id)) {
                this.S1.add(ngcVar2);
            }
        }
        ys0 ys0Var = new ys0(getContext(), this.K0, this.m1);
        ys0Var.setClickable(true);
        ys0Var.setOrientation(1);
        ys0Var.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
        cke.h(aje.b5, this.K0, ys0Var);
        u85 u85Var = new u85(getContext(), this.K0);
        this.U1 = u85Var;
        u85Var.k();
        u85Var.setCounterColor(-6785796);
        u85Var.setOnClickListener(new zx8(this, tubVar, (byte) 6));
        ys0Var.addView(u85Var, nqh.r(-1, 48, 87));
        ViewGroup viewGroup = this.b;
        int i2 = this.v0;
        viewGroup.addView(ys0Var, nqh.f(-2.0f, -1, 87, i2, 0, i2, 0));
        kf9 kf9Var = this.m1;
        int i3 = this.v0;
        kf9Var.setPadding(i3, 0, i3, nm.M(64.0f));
        this.m1.setOnItemClickListener(new k0(this, tubVar, (byte) 20));
        D();
        S0();
        U0(false);
        n41.a(this.c, new o00((byte) 12));
    }

    @Override
    public final jf9 C0(kf9 kf9Var) {
        return new vc(this, (byte) 15);
    }

    @Override
    public final CharSequence F0() {
        return ki6.M0(2131753276, null);
    }

    public final void U0(boolean z) {
        u85 u85Var = this.U1;
        boolean z2 = false;
        u85Var.setShowZero(false);
        ArrayList arrayList = this.R1;
        if (arrayList.size() > 1) {
            u85Var.i(ki6.M0(2131753271, null), z, true);
        } else {
            u85Var.i(ki6.M0(2131753276, null), z, true);
        }
        u85Var.c(arrayList.size(), z);
        if (arrayList.size() > 0) {
            z2 = true;
        }
        u85Var.setEnabled(z2);
    }

    @Override
    public final void j0() {
        this.W1.start();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.W1 = new pd9(this);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.W1.cancel();
    }
}
