package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.ViewGroup;
import java.util.HashSet;
public class pn7 extends nz0 implements tqb {
    public ncc S1;
    public final ViewGroup T1;
    public final Paint U1;
    public float V1;

    public pn7(Context context, ViewGroup viewGroup, wqb wqbVar) {
        super(context, null, true, false, wqbVar);
        this.U1 = new Paint();
        this.u1 = 0.1f;
        this.T1 = viewGroup;
        u99 u99Var = this.n1;
        int i = this.u0;
        u99Var.setPadding(i, 0, i, 0);
        updateColors();
        this.S1.O(false);
    }

    @Override
    public final t99 H0(u99 u99Var) {
        ncc nccVar = new ncc(u99Var, getContext(), this.a, 0, true, new iv4(this, (byte) 21), this.J0);
        this.S1 = nccVar;
        return nccVar;
    }

    @Override
    public final CharSequence K0() {
        return null;
    }

    @Override
    public void P0(float f) {
        this.V1 = f;
        if (this.F != null) {
            this.F.setTranslationY(Math.max((this.b.getY() + f) + this.t0, this.F.getHeight() + (hm.L(56.0f) + hm.m)) - this.F.getBottom());
        }
    }

    @Override
    public final void W(Canvas canvas) {
        float width;
        float f;
        dy0 dy0Var = this.c;
        float height = dy0Var.getHeight();
        float max = Math.max(height - hm.n, this.b.getY() + this.V1 + this.t0);
        if (max >= height) {
            return;
        }
        if (this.b.getWidth() < dy0Var.getWidth()) {
            f = this.b.getX() + this.u0;
            width = (this.b.getX() + this.b.getWidth()) - this.u0;
        } else {
            width = dy0Var.getWidth();
            f = 0.0f;
        }
        canvas.drawRect(f, max, width, height, this.U1);
    }

    public int Z0() {
        return brb.v0(brb.a7, this.J0);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.a7));
    }

    @Override
    public void show() {
        boolean z;
        if (getWindow() != null) {
            hm.S(getWindow());
        }
        super.show();
        int Z0 = Z0();
        y0(Z0);
        if (hm.B(Z0) > 0.721f) {
            z = true;
        } else {
            z = false;
        }
        hm.i3(this, z);
        if (getWindow() != null) {
            getWindow().getDecorView().requestApplyInsets();
        }
    }

    @Override
    public final void updateColors() {
        int Z0 = Z0();
        this.U1.setColor(Z0);
        t0(Z0);
        K(Z0);
        ViewGroup viewGroup = this.T1;
        if (viewGroup != null) {
            viewGroup.invalidate();
        }
    }

    @Override
    public final void y0(int i) {
        super.y0(i);
        hm.o3(this, 0, false, null);
    }
}
