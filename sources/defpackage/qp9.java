package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import org.telegram.tgnet.tl.TL_iv;
public final class qp9 extends FrameLayout {
    public final tj9 a;
    public TL_iv.pageTableCell b;

    public qp9(Context context, trb trbVar) {
        super(context);
        tj9 tj9Var = new tj9(context, trbVar);
        this.a = tj9Var;
        tj9Var.setTextSize(1, Math.max(8, qia.S0 - 2));
        tj9Var.setAllowNewlines(true);
        setCompact(false);
        addView(tj9Var, rwe.e(-1, -2, 51));
    }

    public final void a() {
        int i;
        int i2;
        int i3;
        tj9 tj9Var = this.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) tj9Var.getLayoutParams();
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
        tj9Var.setLayoutParams(layoutParams);
        TL_iv.pageTableCell pagetablecell2 = this.b;
        if (pagetablecell2.align_right) {
            i3 = 53;
        } else if (pagetablecell2.align_center) {
            i3 = 49;
        } else {
            i3 = 51;
        }
        tj9Var.setGravity(i3);
        tj9Var.setTypeface(null);
    }

    public final void b(org.telegram.tgnet.tl.TL_iv.pageTableCell r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qp9.b(org.telegram.tgnet.tl.TL_iv$pageTableCell):void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        tj9 tj9Var = this.a;
        if (tj9Var.getVisibility() == 0 && motionEvent.getActionMasked() != 3) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            boolean z2 = false;
            if (x >= tj9Var.getLeft() && x < tj9Var.getRight()) {
                z = true;
            } else {
                z = false;
            }
            if (y < tj9Var.getTop() || y >= tj9Var.getBottom()) {
                z2 = true;
            }
            if (z && z2 && tj9Var.getHeight() > 0) {
                float max = Math.max(0.0f, Math.min(y - tj9Var.getTop(), tj9Var.getHeight() - 1));
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                obtain.setLocation(x - tj9Var.getLeft(), max);
                boolean onTouchEvent = tj9Var.onTouchEvent(obtain);
                obtain.recycle();
                return onTouchEvent;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void setCompact(boolean z) {
        tj9 tj9Var = this.a;
        if (z) {
            tj9Var.setPadding(hl.M(5.0f), hl.M(5.0f), hl.M(5.0f), hl.M(5.0f));
            tj9Var.setMinHeight(hl.M(18.0f));
            return;
        }
        tj9Var.setPadding(hl.M(12.0f), hl.M(8.0f), hl.M(12.0f), hl.M(9.0f));
        tj9Var.setMinHeight(hl.M(36.0f));
    }

    public void setLocked(boolean z) {
        this.a.setLocked(z);
    }
}
