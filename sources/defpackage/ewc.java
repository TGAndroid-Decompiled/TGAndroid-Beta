package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.Utilities;
public final class ewc extends j11 {
    public final dwc R1;
    public jtc S1;
    public final v3b T1;
    public final oa5 U1;
    public boolean V1;

    public ewc(dwc dwcVar) {
        super(1, 0, dwcVar.f, (Context) dwcVar.a, false);
        this.R1 = dwcVar;
        this.t1 = 0.3f;
        p0(d7c.U6);
        cn.F2(this.n1);
        this.u1 = false;
        zi0 zi0Var = new zi0(this.Y0, new p0c(this, (byte) 18));
        un9 un9Var = this.m1;
        int i = this.v0;
        un9Var.setPadding(i, 0, i, cn.n);
        this.m1.setClipToPadding(false);
        this.m1.z1();
        this.m1.setOnScrollListener(new wbb(this, (byte) 12));
        this.m1.addOnLayoutChangeListener(new tn1(this, (byte) 13));
        this.m1.setOnItemClickListener(new k0(this, dwcVar, (byte) 24));
        v3b v3bVar = new v3b(dwcVar.a, this.K0);
        this.T1 = v3bVar;
        v3bVar.setBackButtonImage(2131231249);
        v3bVar.setTitle(uo6.M0(2131750429, null));
        v3bVar.setActionBarMenuOnItemClick(new y39(this, (byte) 27));
        zi0Var.j((FrameLayout) this.b, this.m1, v3bVar, this.K0);
        int i2 = this.v0;
        cn.z3(v3bVar, i2, 0, i2, 0);
        oa5 b = zi0Var.b(v3bVar);
        this.U1 = b;
        v3bVar.setBackground(b);
        this.Y0.i(this.b);
        this.S1.O(false);
    }

    @Override
    public final tn9 C0(un9 un9Var) {
        jtc jtcVar = new jtc(un9Var, getContext(), this.a, 0, false, new aib(this, (byte) 13), this.K0);
        this.S1 = jtcVar;
        jtcVar.r = false;
        return jtcVar;
    }

    @Override
    public final CharSequence F0() {
        return uo6.M0(2131750429, null);
    }

    @Override
    public final int K() {
        return cn.n;
    }

    @Override
    public final void N0(Canvas canvas, View view) {
        U0();
        super.N0(canvas, view);
    }

    public final void U0() {
        float f;
        un9 un9Var = this.m1;
        if (un9Var.getChildCount() == 0) {
            f = un9Var.getHeight();
        } else {
            f = 0.0f;
        }
        int i = 0;
        while (true) {
            if (i >= un9Var.getChildCount()) {
                break;
            }
            View childAt = un9Var.getChildAt(i);
            if (RecyclerView.U(childAt) == 1) {
                f = childAt.getY() + un9Var.getY();
                break;
            }
            i++;
        }
        float max = Math.max(0.0f, f - cn.m);
        this.T1.setTranslationY(max);
        this.U1.setAlpha((int) (Utilities.l(1.0f - (max / cn.M(24.0f))) * 255.0f));
    }

    @Override
    public final void W(Configuration configuration) {
        this.S1.O(false);
    }
}
