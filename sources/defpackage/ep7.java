package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.ViewGroup;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;
public class ep7 extends sz0 implements tue {
    public kgf R1;
    public final ViewGroup S1;
    public final Paint T1;
    public float U1;

    public ep7(Context context, ViewGroup viewGroup, wue wueVar) {
        super(context, (e) null, true, false, wueVar);
        this.T1 = new Paint();
        this.t1 = 0.1f;
        this.S1 = viewGroup;
        rb9 rb9Var = this.m1;
        int i = this.v0;
        rb9Var.setPadding(i, 0, i, 0);
        updateColors();
        this.R1.O(false);
    }

    @Override
    public final qb9 B0(rb9 rb9Var) {
        kgf kgfVar = new kgf(rb9Var, getContext(), this.a, 0, true, new tw4(this, (byte) 22), this.K0);
        this.R1 = kgfVar;
        return kgfVar;
    }

    @Override
    public final CharSequence E0() {
        return null;
    }

    @Override
    public void K0(float f) {
        this.U1 = f;
        if (this.H != null) {
            this.H.setTranslationY(Math.max((this.b.getY() + f) + this.u0, this.H.getHeight() + (pm.M(56.0f) + pm.m)) - this.H.getBottom());
        }
    }

    @Override
    public final void T(Canvas canvas) {
        float width;
        float f;
        jy0 jy0Var = this.c;
        float height = jy0Var.getHeight();
        float max = Math.max(height - pm.n, this.b.getY() + this.U1 + this.u0);
        if (max >= height) {
            return;
        }
        if (this.b.getWidth() < jy0Var.getWidth()) {
            f = this.b.getX() + this.v0;
            width = (this.b.getX() + this.b.getWidth()) - this.v0;
        } else {
            width = jy0Var.getWidth();
            f = 0.0f;
        }
        canvas.drawRect(f, max, width, height, this.T1);
    }

    public int U0() {
        return ave.u0(ave.U6, this.K0);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.U6));
    }

    @Override
    public void show() {
        boolean z;
        if (getWindow() != null) {
            pm.T(getWindow());
        }
        super.show();
        int U0 = U0();
        t0(U0);
        if (pm.B(U0) > 0.721f) {
            z = true;
        } else {
            z = false;
        }
        pm.n3(this, z);
        if (getWindow() != null) {
            getWindow().getDecorView().requestApplyInsets();
        }
    }

    @Override
    public final void t0(int i) {
        super.t0(i);
        pm.t3(this, 0, false, null);
    }

    @Override
    public final void updateColors() {
        int U0 = U0();
        this.T1.setColor(U0);
        o0(U0);
        E(U0);
        ViewGroup viewGroup = this.S1;
        if (viewGroup != null) {
            viewGroup.invalidate();
        }
    }
}
