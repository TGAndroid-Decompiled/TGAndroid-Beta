package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.ViewGroup;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;
public class ct7 extends sz0 implements h0c {
    public jmc O1;
    public final ViewGroup P1;
    public final Paint Q1;
    public float R1;

    public ct7(Context context, ViewGroup viewGroup, k0c k0cVar) {
        super(context, (e) null, true, false, k0cVar);
        this.Q1 = new Paint();
        this.q1 = 0.1f;
        this.P1 = viewGroup;
        bi9 bi9Var = this.j1;
        int i = this.s0;
        bi9Var.setPadding(i, 0, i, 0);
        updateColors();
        this.O1.O(false);
    }

    @Override
    public final ai9 C0(bi9 bi9Var) {
        jmc jmcVar = new jmc(bi9Var, getContext(), this.a, 0, true, new ny4(this, (byte) 22), this.H0);
        this.O1 = jmcVar;
        return jmcVar;
    }

    @Override
    public final CharSequence F0() {
        return null;
    }

    @Override
    public void K0(float f) {
        this.R1 = f;
        if (this.E != null) {
            this.E.setTranslationY(Math.max((this.b.getY() + f) + this.r0, this.E.getHeight() + (bm.M(56.0f) + bm.m)) - this.E.getBottom());
        }
    }

    @Override
    public final void T(Canvas canvas) {
        float width;
        float f;
        iy0 iy0Var = this.c;
        float height = iy0Var.getHeight();
        float max = Math.max(height - bm.n, this.b.getY() + this.R1 + this.r0);
        if (max >= height) {
            return;
        }
        if (this.b.getWidth() < iy0Var.getWidth()) {
            f = this.b.getX() + this.s0;
            width = (this.b.getX() + this.b.getWidth()) - this.s0;
        } else {
            width = iy0Var.getWidth();
            f = 0.0f;
        }
        canvas.drawRect(f, max, width, height, this.Q1);
    }

    public int U0() {
        return p0c.u0(p0c.U6, this.H0);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.U6));
    }

    @Override
    public void show() {
        boolean z;
        if (getWindow() != null) {
            bm.T(getWindow());
        }
        super.show();
        int U0 = U0();
        u0(U0);
        if (bm.B(U0) > 0.721f) {
            z = true;
        } else {
            z = false;
        }
        bm.m3(this, z);
        if (getWindow() != null) {
            getWindow().getDecorView().requestApplyInsets();
        }
    }

    @Override
    public final void u0(int i) {
        super.u0(i);
        bm.s3(this, 0, false, null);
    }

    @Override
    public final void updateColors() {
        int U0 = U0();
        this.Q1.setColor(U0);
        p0(U0);
        G(U0);
        ViewGroup viewGroup = this.P1;
        if (viewGroup != null) {
            viewGroup.invalidate();
        }
    }
}
