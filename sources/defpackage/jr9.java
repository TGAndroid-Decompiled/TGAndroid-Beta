package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import org.telegram.tgnet.tl.TL_iv;
public final class jr9 extends FrameLayout {
    public final ml9 a;
    public TL_iv.pageTableCell b;

    public jr9(Context context, rtb rtbVar) {
        super(context);
        ml9 ml9Var = new ml9(context, rtbVar);
        this.a = ml9Var;
        ml9Var.setTextSize(1, Math.max(8, lka.R0 - 2));
        ml9Var.setAllowNewlines(true);
        setCompact(false);
        addView(ml9Var, sye.e(-1, -2, 51));
    }

    public final void a() {
        int i;
        int i2;
        int i3;
        ml9 ml9Var = this.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ml9Var.getLayoutParams();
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
        ml9Var.setLayoutParams(layoutParams);
        TL_iv.pageTableCell pagetablecell2 = this.b;
        if (pagetablecell2.align_right) {
            i3 = 53;
        } else if (pagetablecell2.align_center) {
            i3 = 49;
        } else {
            i3 = 51;
        }
        ml9Var.setGravity(i3);
        ml9Var.setTypeface(null);
    }

    public final void b(org.telegram.tgnet.tl.TL_iv.pageTableCell r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jr9.b(org.telegram.tgnet.tl.TL_iv$pageTableCell):void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        ml9 ml9Var = this.a;
        if (ml9Var.getVisibility() == 0 && motionEvent.getActionMasked() != 3) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            boolean z2 = false;
            if (x >= ml9Var.getLeft() && x < ml9Var.getRight()) {
                z = true;
            } else {
                z = false;
            }
            if (y < ml9Var.getTop() || y >= ml9Var.getBottom()) {
                z2 = true;
            }
            if (z && z2 && ml9Var.getHeight() > 0) {
                float max = Math.max(0.0f, Math.min(y - ml9Var.getTop(), ml9Var.getHeight() - 1));
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                obtain.setLocation(x - ml9Var.getLeft(), max);
                boolean onTouchEvent = ml9Var.onTouchEvent(obtain);
                obtain.recycle();
                return onTouchEvent;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void setCompact(boolean z) {
        ml9 ml9Var = this.a;
        if (z) {
            ml9Var.setPadding(ol.M(5.0f), ol.M(5.0f), ol.M(5.0f), ol.M(5.0f));
            ml9Var.setMinHeight(ol.M(18.0f));
            return;
        }
        ml9Var.setPadding(ol.M(12.0f), ol.M(8.0f), ol.M(12.0f), ol.M(9.0f));
        ml9Var.setMinHeight(ol.M(36.0f));
    }

    public void setLocked(boolean z) {
        this.a.setLocked(z);
    }
}
