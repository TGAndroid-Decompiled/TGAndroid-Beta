package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.ViewGroup;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;
public class oz7 extends k11 implements e8c {
    public suc R1;
    public final ViewGroup S1;
    public final Paint T1;
    public float U1;

    public oz7(Context context, ViewGroup viewGroup, h8c h8cVar) {
        super(context, (e) null, true, false, h8cVar);
        this.T1 = new Paint();
        this.t1 = 0.1f;
        this.S1 = viewGroup;
        uo9 uo9Var = this.m1;
        int i = this.v0;
        uo9Var.setPadding(i, 0, i, 0);
        updateColors();
        this.R1.O(false);
    }

    @Override
    public final to9 C0(uo9 uo9Var) {
        suc sucVar = new suc(uo9Var, getContext(), this.a, 0, true, new o35(this, (byte) 22), this.K0);
        this.R1 = sucVar;
        return sucVar;
    }

    @Override
    public void K0(float f) {
        this.U1 = f;
        if (this.H != null) {
            this.H.setTranslationY(Math.max((this.b.getY() + f) + this.u0, this.H.getHeight() + (cn.M(56.0f) + cn.m)) - this.H.getBottom());
        }
    }

    @Override
    public final void T(Canvas canvas) {
        float width;
        float f;
        zz0 zz0Var = this.c;
        float height = zz0Var.getHeight();
        float max = Math.max(height - cn.n, this.b.getY() + this.U1 + this.u0);
        if (max >= height) {
            return;
        }
        if (this.b.getWidth() < zz0Var.getWidth()) {
            f = this.b.getX() + this.v0;
            width = (this.b.getX() + this.b.getWidth()) - this.v0;
        } else {
            width = zz0Var.getWidth();
            f = 0.0f;
        }
        canvas.drawRect(f, max, width, height, this.T1);
    }

    public int U0() {
        return l8c.u0(l8c.U6, this.K0);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.U6));
    }

    @Override
    public void show() {
        boolean z;
        if (getWindow() != null) {
            cn.T(getWindow());
        }
        super.show();
        int U0 = U0();
        t0(U0);
        if (cn.B(U0) > 0.721f) {
            z = true;
        } else {
            z = false;
        }
        cn.m3(this, z);
        if (getWindow() != null) {
            getWindow().getDecorView().requestApplyInsets();
        }
    }

    @Override
    public final void t0(int i) {
        super.t0(i);
        cn.s3(this, 0, false, null);
    }

    @Override
    public final void updateColors() {
        int U0 = U0();
        this.T1.setColor(U0);
        o0(U0);
        F(U0);
        ViewGroup viewGroup = this.S1;
        if (viewGroup != null) {
            viewGroup.invalidate();
        }
    }
}
