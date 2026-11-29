package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import org.telegram.tgnet.tl.TL_iv;
public final class so9 extends FrameLayout {
    public final vi9 a;
    public TL_iv.pageTableCell b;

    public so9(Context context, wqb wqbVar) {
        super(context);
        vi9 vi9Var = new vi9(context, wqbVar);
        this.a = vi9Var;
        vi9Var.setTextSize(1, Math.max(8, rha.S0 - 2));
        vi9Var.setAllowNewlines(true);
        setCompact(false);
        addView(vi9Var, dve.e(-1, -2, 51));
    }

    public final void a() {
        int i;
        int i2;
        int i3;
        vi9 vi9Var = this.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) vi9Var.getLayoutParams();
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
        vi9Var.setLayoutParams(layoutParams);
        TL_iv.pageTableCell pagetablecell2 = this.b;
        if (pagetablecell2.align_right) {
            i3 = 53;
        } else if (pagetablecell2.align_center) {
            i3 = 49;
        } else {
            i3 = 51;
        }
        vi9Var.setGravity(i3);
        vi9Var.setTypeface(null);
    }

    public final void b(org.telegram.tgnet.tl.TL_iv.pageTableCell r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.so9.b(org.telegram.tgnet.tl.TL_iv$pageTableCell):void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        vi9 vi9Var = this.a;
        if (vi9Var.getVisibility() == 0 && motionEvent.getActionMasked() != 3) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            boolean z2 = false;
            if (x >= vi9Var.getLeft() && x < vi9Var.getRight()) {
                z = true;
            } else {
                z = false;
            }
            if (y < vi9Var.getTop() || y >= vi9Var.getBottom()) {
                z2 = true;
            }
            if (z && z2 && vi9Var.getHeight() > 0) {
                float max = Math.max(0.0f, Math.min(y - vi9Var.getTop(), vi9Var.getHeight() - 1));
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                obtain.setLocation(x - vi9Var.getLeft(), max);
                boolean onTouchEvent = vi9Var.onTouchEvent(obtain);
                obtain.recycle();
                return onTouchEvent;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void setCompact(boolean z) {
        vi9 vi9Var = this.a;
        if (z) {
            vi9Var.setPadding(hm.L(5.0f), hm.L(5.0f), hm.L(5.0f), hm.L(5.0f));
            vi9Var.setMinHeight(hm.L(18.0f));
            return;
        }
        vi9Var.setPadding(hm.L(12.0f), hm.L(8.0f), hm.L(12.0f), hm.L(9.0f));
        vi9Var.setMinHeight(hm.L(36.0f));
    }

    public void setLocked(boolean z) {
        this.a.setLocked(z);
    }
}
