package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import org.telegram.tgnet.tl.TL_iv;
public final class uq9 extends FrameLayout {
    public final xk9 a;
    public TL_iv.pageTableCell b;

    public uq9(Context context, atb atbVar) {
        super(context);
        xk9 xk9Var = new xk9(context, atbVar);
        this.a = xk9Var;
        xk9Var.setTextSize(1, Math.max(8, wja.S0 - 2));
        xk9Var.setAllowNewlines(true);
        setCompact(false);
        addView(xk9Var, vxe.e(-1, -2, 51));
    }

    public final void a() {
        int i;
        int i2;
        int i3;
        xk9 xk9Var = this.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) xk9Var.getLayoutParams();
        TL_iv.pageTableCell pagetablecell = this.b;
        if (pagetablecell.align_right) {
            i = 5;
        } else if (pagetablecell.align_center) {
            i = 1;
        } else {
            i = 3;
        }
        if (pagetablecell.valign_middle) {
            i2 = i | 16;
        } else if (pagetablecell.valign_bottom) {
            i2 = i | 80;
        } else {
            i2 = i | 48;
        }
        layoutParams.gravity = i2;
        xk9Var.setLayoutParams(layoutParams);
        TL_iv.pageTableCell pagetablecell2 = this.b;
        if (pagetablecell2.align_right) {
            i3 = 53;
        } else if (pagetablecell2.align_center) {
            i3 = 49;
        } else {
            i3 = 51;
        }
        xk9Var.setGravity(i3);
        xk9Var.setTypeface(null);
    }

    public final void b(org.telegram.tgnet.tl.TL_iv.pageTableCell r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uq9.b(org.telegram.tgnet.tl.TL_iv$pageTableCell):void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        xk9 xk9Var = this.a;
        if (xk9Var.getVisibility() == 0 && motionEvent.getActionMasked() != 3) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            boolean z2 = false;
            if (x >= xk9Var.getLeft() && x < xk9Var.getRight()) {
                z = true;
            } else {
                z = false;
            }
            if (y < xk9Var.getTop() || y >= xk9Var.getBottom()) {
                z2 = true;
            }
            if (z && z2 && xk9Var.getHeight() > 0) {
                float max = Math.max(0.0f, Math.min(y - xk9Var.getTop(), xk9Var.getHeight() - 1));
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                obtain.setLocation(x - xk9Var.getLeft(), max);
                boolean onTouchEvent = xk9Var.onTouchEvent(obtain);
                obtain.recycle();
                return onTouchEvent;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void setCompact(boolean z) {
        xk9 xk9Var = this.a;
        if (z) {
            xk9Var.setPadding(gl.M(5.0f), gl.M(5.0f), gl.M(5.0f), gl.M(5.0f));
            xk9Var.setMinHeight(gl.M(18.0f));
            return;
        }
        xk9Var.setPadding(gl.M(12.0f), gl.M(8.0f), gl.M(12.0f), gl.M(9.0f));
        xk9Var.setMinHeight(gl.M(36.0f));
    }

    public void setLocked(boolean z) {
        this.a.setLocked(z);
    }
}
