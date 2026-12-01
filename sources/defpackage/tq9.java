package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import org.telegram.tgnet.tl.TL_iv;
public final class tq9 extends FrameLayout {
    public final wk9 a;
    public TL_iv.pageTableCell b;

    public tq9(Context context, ysb ysbVar) {
        super(context);
        wk9 wk9Var = new wk9(context, ysbVar);
        this.a = wk9Var;
        wk9Var.setTextSize(1, Math.max(8, vja.S0 - 2));
        wk9Var.setAllowNewlines(true);
        setCompact(false);
        addView(wk9Var, uxe.e(-1, -2, 51));
    }

    public final void a() {
        int i;
        int i2;
        int i3;
        wk9 wk9Var = this.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) wk9Var.getLayoutParams();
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
        wk9Var.setLayoutParams(layoutParams);
        TL_iv.pageTableCell pagetablecell2 = this.b;
        if (pagetablecell2.align_right) {
            i3 = 53;
        } else if (pagetablecell2.align_center) {
            i3 = 49;
        } else {
            i3 = 51;
        }
        wk9Var.setGravity(i3);
        wk9Var.setTypeface(null);
    }

    public final void b(org.telegram.tgnet.tl.TL_iv.pageTableCell r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tq9.b(org.telegram.tgnet.tl.TL_iv$pageTableCell):void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        wk9 wk9Var = this.a;
        if (wk9Var.getVisibility() == 0 && motionEvent.getActionMasked() != 3) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            boolean z2 = false;
            if (x >= wk9Var.getLeft() && x < wk9Var.getRight()) {
                z = true;
            } else {
                z = false;
            }
            if (y < wk9Var.getTop() || y >= wk9Var.getBottom()) {
                z2 = true;
            }
            if (z && z2 && wk9Var.getHeight() > 0) {
                float max = Math.max(0.0f, Math.min(y - wk9Var.getTop(), wk9Var.getHeight() - 1));
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                obtain.setLocation(x - wk9Var.getLeft(), max);
                boolean onTouchEvent = wk9Var.onTouchEvent(obtain);
                obtain.recycle();
                return onTouchEvent;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void setCompact(boolean z) {
        wk9 wk9Var = this.a;
        if (z) {
            wk9Var.setPadding(gl.M(5.0f), gl.M(5.0f), gl.M(5.0f), gl.M(5.0f));
            wk9Var.setMinHeight(gl.M(18.0f));
            return;
        }
        wk9Var.setPadding(gl.M(12.0f), gl.M(8.0f), gl.M(12.0f), gl.M(9.0f));
        wk9Var.setMinHeight(gl.M(36.0f));
    }

    public void setLocked(boolean z) {
        this.a.setLocked(z);
    }
}
