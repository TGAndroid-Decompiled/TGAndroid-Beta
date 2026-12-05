package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import org.telegram.tgnet.tl.TL_iv;
public final class os9 extends FrameLayout {
    public final tm9 a;
    public TL_iv.pageTableCell b;

    public os9(Context context, hvb hvbVar) {
        super(context);
        tm9 tm9Var = new tm9(context, hvbVar);
        this.a = tm9Var;
        tm9Var.setTextSize(1, Math.max(8, tla.R0 - 2));
        tm9Var.setAllowNewlines(true);
        setCompact(false);
        addView(tm9Var, j0f.e(-1, -2, 51));
    }

    public final void a() {
        int i;
        int i2;
        int i3;
        tm9 tm9Var = this.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) tm9Var.getLayoutParams();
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
        tm9Var.setLayoutParams(layoutParams);
        TL_iv.pageTableCell pagetablecell2 = this.b;
        if (pagetablecell2.align_right) {
            i3 = 53;
        } else if (pagetablecell2.align_center) {
            i3 = 49;
        } else {
            i3 = 51;
        }
        tm9Var.setGravity(i3);
        tm9Var.setTypeface(null);
    }

    public final void b(org.telegram.tgnet.tl.TL_iv.pageTableCell r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.os9.b(org.telegram.tgnet.tl.TL_iv$pageTableCell):void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        tm9 tm9Var = this.a;
        if (tm9Var.getVisibility() == 0 && motionEvent.getActionMasked() != 3) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            boolean z2 = false;
            if (x >= tm9Var.getLeft() && x < tm9Var.getRight()) {
                z = true;
            } else {
                z = false;
            }
            if (y < tm9Var.getTop() || y >= tm9Var.getBottom()) {
                z2 = true;
            }
            if (z && z2 && tm9Var.getHeight() > 0) {
                float max = Math.max(0.0f, Math.min(y - tm9Var.getTop(), tm9Var.getHeight() - 1));
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                obtain.setLocation(x - tm9Var.getLeft(), max);
                boolean onTouchEvent = tm9Var.onTouchEvent(obtain);
                obtain.recycle();
                return onTouchEvent;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void setCompact(boolean z) {
        tm9 tm9Var = this.a;
        if (z) {
            tm9Var.setPadding(pl.M(5.0f), pl.M(5.0f), pl.M(5.0f), pl.M(5.0f));
            tm9Var.setMinHeight(pl.M(18.0f));
            return;
        }
        tm9Var.setPadding(pl.M(12.0f), pl.M(8.0f), pl.M(12.0f), pl.M(9.0f));
        tm9Var.setMinHeight(pl.M(36.0f));
    }

    public void setLocked(boolean z) {
        this.a.setLocked(z);
    }
}
