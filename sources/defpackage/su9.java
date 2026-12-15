package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import org.telegram.tgnet.tl.TL_iv;
public final class su9 extends FrameLayout {
    public final vo9 a;
    public TL_iv.pageTableCell b;

    public su9(Context context, rxb rxbVar) {
        super(context);
        vo9 vo9Var = new vo9(context, rxbVar);
        this.a = vo9Var;
        vo9Var.setTextSize(1, Math.max(8, doa.S0 - 2));
        vo9Var.setAllowNewlines(true);
        setCompact(false);
        addView(vo9Var, x2f.e(-1, -2, 51));
    }

    public final void a() {
        int i;
        int i2;
        int i3;
        vo9 vo9Var = this.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) vo9Var.getLayoutParams();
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
        vo9Var.setLayoutParams(layoutParams);
        TL_iv.pageTableCell pagetablecell2 = this.b;
        if (pagetablecell2.align_right) {
            i3 = 53;
        } else if (pagetablecell2.align_center) {
            i3 = 49;
        } else {
            i3 = 51;
        }
        vo9Var.setGravity(i3);
        vo9Var.setTypeface(null);
    }

    public final void b(org.telegram.tgnet.tl.TL_iv.pageTableCell r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.su9.b(org.telegram.tgnet.tl.TL_iv$pageTableCell):void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        vo9 vo9Var = this.a;
        if (vo9Var.getVisibility() == 0 && motionEvent.getActionMasked() != 3) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            boolean z2 = false;
            if (x >= vo9Var.getLeft() && x < vo9Var.getRight()) {
                z = true;
            } else {
                z = false;
            }
            if (y < vo9Var.getTop() || y >= vo9Var.getBottom()) {
                z2 = true;
            }
            if (z && z2 && vo9Var.getHeight() > 0) {
                float max = Math.max(0.0f, Math.min(y - vo9Var.getTop(), vo9Var.getHeight() - 1));
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                obtain.setLocation(x - vo9Var.getLeft(), max);
                boolean onTouchEvent = vo9Var.onTouchEvent(obtain);
                obtain.recycle();
                return onTouchEvent;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void setCompact(boolean z) {
        vo9 vo9Var = this.a;
        if (z) {
            vo9Var.setPadding(bm.M(5.0f), bm.M(5.0f), bm.M(5.0f), bm.M(5.0f));
            vo9Var.setMinHeight(bm.M(18.0f));
            return;
        }
        vo9Var.setPadding(bm.M(12.0f), bm.M(8.0f), bm.M(12.0f), bm.M(9.0f));
        vo9Var.setMinHeight(bm.M(36.0f));
    }

    public void setLocked(boolean z) {
        this.a.setLocked(z);
    }
}
