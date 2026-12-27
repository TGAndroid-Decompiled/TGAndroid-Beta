package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import org.telegram.tgnet.tl.TL_iv;
public final class f3a extends FrameLayout {
    public final ix9 a;
    public TL_iv.pageTableCell b;

    public f3a(Context context, krd krdVar) {
        super(context);
        ix9 ix9Var = new ix9(context, krdVar);
        this.a = ix9Var;
        ix9Var.setTextSize(1, Math.max(8, pxa.S0 - 2));
        ix9Var.setAllowNewlines(true);
        setCompact(false);
        addView(ix9Var, tzg.e(-1, -2, 51));
    }

    public final void a() {
        int i;
        int i2;
        int i3;
        ix9 ix9Var = this.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ix9Var.getLayoutParams();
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
        ix9Var.setLayoutParams(layoutParams);
        TL_iv.pageTableCell pagetablecell2 = this.b;
        if (pagetablecell2.align_right) {
            i3 = 53;
        } else if (pagetablecell2.align_center) {
            i3 = 49;
        } else {
            i3 = 51;
        }
        ix9Var.setGravity(i3);
        ix9Var.setTypeface(null);
    }

    public final void b(org.telegram.tgnet.tl.TL_iv.pageTableCell r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f3a.b(org.telegram.tgnet.tl.TL_iv$pageTableCell):void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        ix9 ix9Var = this.a;
        if (ix9Var.getVisibility() == 0 && motionEvent.getActionMasked() != 3) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            boolean z2 = false;
            if (x >= ix9Var.getLeft() && x < ix9Var.getRight()) {
                z = true;
            } else {
                z = false;
            }
            if (y < ix9Var.getTop() || y >= ix9Var.getBottom()) {
                z2 = true;
            }
            if (z && z2 && ix9Var.getHeight() > 0) {
                float max = Math.max(0.0f, Math.min(y - ix9Var.getTop(), ix9Var.getHeight() - 1));
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                obtain.setLocation(x - ix9Var.getLeft(), max);
                boolean onTouchEvent = ix9Var.onTouchEvent(obtain);
                obtain.recycle();
                return onTouchEvent;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void setCompact(boolean z) {
        ix9 ix9Var = this.a;
        if (z) {
            ix9Var.setPadding(an.M(5.0f), an.M(5.0f), an.M(5.0f), an.M(5.0f));
            ix9Var.setMinHeight(an.M(18.0f));
            return;
        }
        ix9Var.setPadding(an.M(12.0f), an.M(8.0f), an.M(12.0f), an.M(9.0f));
        ix9Var.setMinHeight(an.M(36.0f));
    }

    public void setLocked(boolean z) {
        this.a.setLocked(z);
    }
}
