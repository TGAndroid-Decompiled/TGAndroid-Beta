package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.Utilities;
public final class mxc extends k11 {
    public final lxc R1;
    public suc S1;
    public final v4b T1;
    public final qa5 U1;

    public mxc(lxc lxcVar) {
        super(1, 0, lxcVar.f, (Context) lxcVar.a, false);
        this.R1 = lxcVar;
        this.t1 = 0.3f;
        p0(l8c.U6);
        cn.F2(this.n1);
        this.u1 = false;
        zi0 zi0Var = new zi0(this.Y0, new jzb(this, (byte) 19));
        uo9 uo9Var = this.m1;
        int i = this.v0;
        uo9Var.setPadding(i, 0, i, cn.n);
        this.m1.setClipToPadding(false);
        this.m1.z1();
        this.m1.setOnScrollListener(new ucb(this, (byte) 12));
        this.m1.addOnLayoutChangeListener(new vn1(this, (byte) 13));
        this.m1.setOnItemClickListener(new k0(this, lxcVar, (byte) 24));
        v4b v4bVar = new v4b(lxcVar.a, this.K0);
        this.T1 = v4bVar;
        v4bVar.setBackButtonImage(2131231249);
        v4bVar.setTitle(xo6.M0(2131750429, null));
        v4bVar.setActionBarMenuOnItemClick(new v49(this, (byte) 28));
        zi0Var.j((FrameLayout) this.b, this.m1, v4bVar, this.K0);
        int i2 = this.v0;
        cn.z3(v4bVar, i2, 0, i2, 0);
        qa5 b = zi0Var.b(v4bVar);
        this.U1 = b;
        v4bVar.setBackground(b);
        this.Y0.i(this.b);
        this.S1.O(false);
    }

    @Override
    public final to9 C0(uo9 uo9Var) {
        suc sucVar = new suc(uo9Var, getContext(), this.a, 0, false, new zib(this, (byte) 13), this.K0);
        this.S1 = sucVar;
        sucVar.r = false;
        return sucVar;
    }

    @Override
    public final CharSequence F0() {
        return xo6.M0(2131750429, null);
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
        uo9 uo9Var = this.m1;
        if (uo9Var.getChildCount() == 0) {
            f = uo9Var.getHeight();
        } else {
            f = 0.0f;
        }
        int i = 0;
        while (true) {
            if (i >= uo9Var.getChildCount()) {
                break;
            }
            View childAt = uo9Var.getChildAt(i);
            if (RecyclerView.U(childAt) == 1) {
                f = childAt.getY() + uo9Var.getY();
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
