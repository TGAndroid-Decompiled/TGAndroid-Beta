package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.ViewGroup;
import java.util.HashSet;
public class um7 extends oy0 implements hqb {
    public ccc S1;
    public final ViewGroup T1;
    public final Paint U1;
    public float V1;

    public um7(Context context, ViewGroup viewGroup, kqb kqbVar) {
        super(context, null, true, false, kqbVar);
        this.U1 = new Paint();
        this.u1 = 0.1f;
        this.T1 = viewGroup;
        l99 l99Var = this.n1;
        int i = this.u0;
        l99Var.setPadding(i, 0, i, 0);
        updateColors();
        this.S1.O(false);
    }

    @Override
    public final k99 H0(l99 l99Var) {
        ccc cccVar = new ccc(l99Var, getContext(), this.a, 0, true, new vu4(this, (byte) 21), this.J0);
        this.S1 = cccVar;
        return cccVar;
    }

    @Override
    public final CharSequence K0() {
        return null;
    }

    @Override
    public void P0(float f) {
        this.V1 = f;
        if (this.F != null) {
            this.F.setTranslationY(Math.max((this.b.getY() + f) + this.t0, this.F.getHeight() + (gl.M(56.0f) + gl.m)) - this.F.getBottom());
        }
    }

    @Override
    public final void W(Canvas canvas) {
        float width;
        float f;
        ex0 ex0Var = this.c;
        float height = ex0Var.getHeight();
        float max = Math.max(height - gl.n, this.b.getY() + this.V1 + this.t0);
        if (max >= height) {
            return;
        }
        if (this.b.getWidth() < ex0Var.getWidth()) {
            f = this.b.getX() + this.u0;
            width = (this.b.getX() + this.b.getWidth()) - this.u0;
        } else {
            width = ex0Var.getWidth();
            f = 0.0f;
        }
        canvas.drawRect(f, max, width, height, this.U1);
    }

    public int Z0() {
        return pqb.v0(pqb.a7, this.J0);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(pqb.a7));
    }

    @Override
    public void show() {
        boolean z;
        if (getWindow() != null) {
            gl.T(getWindow());
        }
        super.show();
        int Z0 = Z0();
        y0(Z0);
        if (gl.B(Z0) > 0.721f) {
            z = true;
        } else {
            z = false;
        }
        gl.j3(this, z);
        if (getWindow() != null) {
            getWindow().getDecorView().requestApplyInsets();
        }
    }

    @Override
    public final void updateColors() {
        int Z0 = Z0();
        this.U1.setColor(Z0);
        s0(Z0);
        K(Z0);
        ViewGroup viewGroup = this.T1;
        if (viewGroup != null) {
            viewGroup.invalidate();
        }
    }

    @Override
    public final void y0(int i) {
        super.y0(i);
        gl.p3(this, 0, false, null);
    }
}
