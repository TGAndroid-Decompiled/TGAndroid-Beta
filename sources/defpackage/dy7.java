package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.ViewGroup;
import java.util.HashSet;
public class dy7 extends k01 implements c6c {
    public ksc R1;
    public final ViewGroup S1;
    public final Paint T1;
    public float U1;

    public dy7(Context context, ViewGroup viewGroup, f6c f6cVar) {
        super(context, null, true, false, f6cVar);
        this.T1 = new Paint();
        this.t1 = 0.1f;
        this.S1 = viewGroup;
        bn9 bn9Var = this.m1;
        int i = this.v0;
        bn9Var.setPadding(i, 0, i, 0);
        updateColors();
        this.R1.O(false);
    }

    @Override
    public final an9 B0(bn9 bn9Var) {
        ksc kscVar = new ksc(bn9Var, getContext(), this.a, 0, true, new k25(this, (byte) 22), this.K0);
        this.R1 = kscVar;
        return kscVar;
    }

    @Override
    public final CharSequence E0() {
        return null;
    }

    @Override
    public void J0(float f) {
        this.U1 = f;
        if (this.H != null) {
            this.H.setTranslationY(Math.max((this.b.getY() + f) + this.u0, this.H.getHeight() + (cm.M(56.0f) + cm.m)) - this.H.getBottom());
        }
    }

    @Override
    public final void R(Canvas canvas) {
        float width;
        float f;
        az0 az0Var = this.c;
        float height = az0Var.getHeight();
        float max = Math.max(height - cm.n, this.b.getY() + this.U1 + this.u0);
        if (max >= height) {
            return;
        }
        if (this.b.getWidth() < az0Var.getWidth()) {
            f = this.b.getX() + this.v0;
            width = (this.b.getX() + this.b.getWidth()) - this.v0;
        } else {
            width = az0Var.getWidth();
            f = 0.0f;
        }
        canvas.drawRect(f, max, width, height, this.T1);
    }

    public int T0() {
        return j6c.u0(j6c.U6, this.K0);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.U6));
    }

    @Override
    public final void s0(int i) {
        super.s0(i);
        cm.r3(this, 0, false, null);
    }

    @Override
    public void show() {
        boolean z;
        if (getWindow() != null) {
            cm.T(getWindow());
        }
        super.show();
        int T0 = T0();
        s0(T0);
        if (cm.B(T0) > 0.721f) {
            z = true;
        } else {
            z = false;
        }
        cm.l3(this, z);
        if (getWindow() != null) {
            getWindow().getDecorView().requestApplyInsets();
        }
    }

    @Override
    public final void updateColors() {
        int T0 = T0();
        this.T1.setColor(T0);
        n0(T0);
        E(T0);
        ViewGroup viewGroup = this.S1;
        if (viewGroup != null) {
            viewGroup.invalidate();
        }
    }
}
