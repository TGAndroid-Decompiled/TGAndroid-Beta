package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.Utilities;
public final class dpc extends sz0 {
    public final cpc O1;
    public jmc P1;
    public final dxa Q1;
    public final d55 R1;

    public dpc(cpc cpcVar) {
        super(1, 0, cpcVar.f, (Context) cpcVar.a, false);
        this.O1 = cpcVar;
        this.q1 = 0.3f;
        q0(p0c.U6);
        bm.F2(this.k1);
        this.r1 = false;
        oh0 oh0Var = new oh0(this.V0, new ztb(this, (byte) 14));
        bi9 bi9Var = this.j1;
        int i = this.s0;
        bi9Var.setPadding(i, 0, i, bm.n);
        this.j1.setClipToPadding(false);
        this.j1.z1();
        this.j1.setOnScrollListener(new kab(this, (byte) 11));
        this.j1.addOnLayoutChangeListener(new yl1(this, (byte) 13));
        this.j1.setOnItemClickListener(new l0(this, cpcVar, (byte) 24));
        dxa dxaVar = new dxa(cpcVar.a, this.H0);
        this.Q1 = dxaVar;
        dxaVar.setBackButtonImage(2131231248);
        dxaVar.setTitle(wi6.M0(2131750462, null));
        dxaVar.setActionBarMenuOnItemClick(new ey8(this, (byte) 28));
        oh0Var.j((FrameLayout) this.b, this.j1, dxaVar, this.H0);
        int i2 = this.s0;
        bm.z3(dxaVar, i2, 0, i2, 0);
        d55 b = oh0Var.b(dxaVar);
        this.R1 = b;
        dxaVar.setBackground(b);
        this.V0.i(this.b);
        this.P1.O(false);
    }

    @Override
    public final ai9 C0(bi9 bi9Var) {
        jmc jmcVar = new jmc(bi9Var, getContext(), this.a, 0, false, new bbb(this, (byte) 13), this.H0);
        this.P1 = jmcVar;
        jmcVar.r = false;
        return jmcVar;
    }

    @Override
    public final CharSequence F0() {
        return wi6.M0(2131750462, null);
    }

    @Override
    public final int K() {
        return bm.n;
    }

    @Override
    public final void N0(Canvas canvas, View view) {
        U0();
        super.N0(canvas, view);
    }

    public final void U0() {
        float f;
        bi9 bi9Var = this.j1;
        if (bi9Var.getChildCount() == 0) {
            f = bi9Var.getHeight();
        } else {
            f = 0.0f;
        }
        int i = 0;
        while (true) {
            if (i >= bi9Var.getChildCount()) {
                break;
            }
            View childAt = bi9Var.getChildAt(i);
            if (RecyclerView.U(childAt) == 1) {
                f = childAt.getY() + bi9Var.getY();
                break;
            }
            i++;
        }
        float max = Math.max(0.0f, f - bm.m);
        this.Q1.setTranslationY(max);
        this.R1.setAlpha((int) (Utilities.l(1.0f - (max / bm.M(24.0f))) * 255.0f));
    }

    @Override
    public final void W(Configuration configuration) {
        this.P1.O(false);
    }
}
