package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import org.telegram.tgnet.tl.TL_iv;
public final class ut9 extends FrameLayout {
    public final yn9 a;
    public TL_iv.pageTableCell b;

    public ut9(Context context, iwb iwbVar) {
        super(context);
        yn9 yn9Var = new yn9(context, iwbVar);
        this.a = yn9Var;
        yn9Var.setTextSize(1, Math.max(8, bna.R0 - 2));
        yn9Var.setAllowNewlines(true);
        setCompact(false);
        addView(yn9Var, k1f.e(-1, -2, 51));
    }

    public final void a() {
        int i;
        int i2;
        int i3;
        yn9 yn9Var = this.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) yn9Var.getLayoutParams();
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
        yn9Var.setLayoutParams(layoutParams);
        TL_iv.pageTableCell pagetablecell2 = this.b;
        if (pagetablecell2.align_right) {
            i3 = 53;
        } else if (pagetablecell2.align_center) {
            i3 = 49;
        } else {
            i3 = 51;
        }
        yn9Var.setGravity(i3);
        yn9Var.setTypeface(null);
    }

    public final void b(org.telegram.tgnet.tl.TL_iv.pageTableCell r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ut9.b(org.telegram.tgnet.tl.TL_iv$pageTableCell):void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        yn9 yn9Var = this.a;
        if (yn9Var.getVisibility() == 0 && motionEvent.getActionMasked() != 3) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            boolean z2 = false;
            if (x >= yn9Var.getLeft() && x < yn9Var.getRight()) {
                z = true;
            } else {
                z = false;
            }
            if (y < yn9Var.getTop() || y >= yn9Var.getBottom()) {
                z2 = true;
            }
            if (z && z2 && yn9Var.getHeight() > 0) {
                float max = Math.max(0.0f, Math.min(y - yn9Var.getTop(), yn9Var.getHeight() - 1));
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                obtain.setLocation(x - yn9Var.getLeft(), max);
                boolean onTouchEvent = yn9Var.onTouchEvent(obtain);
                obtain.recycle();
                return onTouchEvent;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void setCompact(boolean z) {
        yn9 yn9Var = this.a;
        if (z) {
            yn9Var.setPadding(bm.M(5.0f), bm.M(5.0f), bm.M(5.0f), bm.M(5.0f));
            yn9Var.setMinHeight(bm.M(18.0f));
            return;
        }
        yn9Var.setPadding(bm.M(12.0f), bm.M(8.0f), bm.M(12.0f), bm.M(9.0f));
        yn9Var.setMinHeight(bm.M(36.0f));
    }

    public void setLocked(boolean z) {
        this.a.setLocked(z);
    }
}
