package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.ViewGroup;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;
public class lz7 extends e11 implements hrd {
    public wde R1;
    public final ViewGroup S1;
    public final Paint T1;
    public float U1;

    public lz7(Context context, ViewGroup viewGroup, krd krdVar) {
        super(context, (e) null, true, false, krdVar);
        this.T1 = new Paint();
        this.t1 = 0.1f;
        this.S1 = viewGroup;
        oo9 oo9Var = this.m1;
        int i = this.v0;
        oo9Var.setPadding(i, 0, i, 0);
        updateColors();
        this.R1.O(false);
    }

    @Override
    public final no9 C0(oo9 oo9Var) {
        wde wdeVar = new wde(oo9Var, getContext(), this.a, 0, true, new j35(this, (byte) 22), this.K0);
        this.R1 = wdeVar;
        return wdeVar;
    }

    @Override
    public final CharSequence F0() {
        return null;
    }

    @Override
    public void K0(float f) {
        this.U1 = f;
        if (this.H != null) {
            this.H.setTranslationY(Math.max((this.b.getY() + f) + this.u0, this.H.getHeight() + (an.M(56.0f) + an.m)) - this.H.getBottom());
        }
    }

    @Override
    public final void T(Canvas canvas) {
        float width;
        float f;
        uz0 uz0Var = this.c;
        float height = uz0Var.getHeight();
        float max = Math.max(height - an.n, this.b.getY() + this.U1 + this.u0);
        if (max >= height) {
            return;
        }
        if (this.b.getWidth() < uz0Var.getWidth()) {
            f = this.b.getX() + this.v0;
            width = (this.b.getX() + this.b.getWidth()) - this.v0;
        } else {
            width = uz0Var.getWidth();
            f = 0.0f;
        }
        canvas.drawRect(f, max, width, height, this.T1);
    }

    public int U0() {
        return ord.u0(ord.U6, this.K0);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.U6));
    }

    @Override
    public void show() {
        boolean z;
        if (getWindow() != null) {
            an.T(getWindow());
        }
        super.show();
        int U0 = U0();
        u0(U0);
        if (an.B(U0) > 0.721f) {
            z = true;
        } else {
            z = false;
        }
        an.n3(this, z);
        if (getWindow() != null) {
            getWindow().getDecorView().requestApplyInsets();
        }
    }

    @Override
    public final void u0(int i) {
        super.u0(i);
        an.t3(this, 0, false, null);
    }

    @Override
    public final void updateColors() {
        int U0 = U0();
        this.T1.setColor(U0);
        p0(U0);
        E(U0);
        ViewGroup viewGroup = this.S1;
        if (viewGroup != null) {
            viewGroup.invalidate();
        }
    }
}
