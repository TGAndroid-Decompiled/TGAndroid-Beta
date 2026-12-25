package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import org.telegram.tgnet.tl.TL_iv;
public final class l2a extends FrameLayout {
    public final pw9 a;
    public TL_iv.pageTableCell b;

    public l2a(Context context, z6c z6cVar) {
        super(context);
        pw9 pw9Var = new pw9(context, z6cVar);
        this.a = pw9Var;
        pw9Var.setTextSize(1, Math.max(8, xwa.S0 - 2));
        pw9Var.setAllowNewlines(true);
        setCompact(false);
        addView(pw9Var, eff.e(-1, -2, 51));
    }

    public final void a() {
        int i;
        int i2;
        int i3;
        pw9 pw9Var = this.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) pw9Var.getLayoutParams();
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
        pw9Var.setLayoutParams(layoutParams);
        TL_iv.pageTableCell pagetablecell2 = this.b;
        if (pagetablecell2.align_right) {
            i3 = 53;
        } else if (pagetablecell2.align_center) {
            i3 = 49;
        } else {
            i3 = 51;
        }
        pw9Var.setGravity(i3);
        pw9Var.setTypeface(null);
    }

    public final void b(org.telegram.tgnet.tl.TL_iv.pageTableCell r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l2a.b(org.telegram.tgnet.tl.TL_iv$pageTableCell):void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        pw9 pw9Var = this.a;
        if (pw9Var.getVisibility() == 0 && motionEvent.getActionMasked() != 3) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            boolean z2 = false;
            if (x >= pw9Var.getLeft() && x < pw9Var.getRight()) {
                z = true;
            } else {
                z = false;
            }
            if (y < pw9Var.getTop() || y >= pw9Var.getBottom()) {
                z2 = true;
            }
            if (z && z2 && pw9Var.getHeight() > 0) {
                float max = Math.max(0.0f, Math.min(y - pw9Var.getTop(), pw9Var.getHeight() - 1));
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                obtain.setLocation(x - pw9Var.getLeft(), max);
                boolean onTouchEvent = pw9Var.onTouchEvent(obtain);
                obtain.recycle();
                return onTouchEvent;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void setCompact(boolean z) {
        pw9 pw9Var = this.a;
        if (z) {
            pw9Var.setPadding(cn.M(5.0f), cn.M(5.0f), cn.M(5.0f), cn.M(5.0f));
            pw9Var.setMinHeight(cn.M(18.0f));
            return;
        }
        pw9Var.setPadding(cn.M(12.0f), cn.M(8.0f), cn.M(12.0f), cn.M(9.0f));
        pw9Var.setMinHeight(cn.M(36.0f));
    }

    public void setLocked(boolean z) {
        this.a.setLocked(z);
    }
}
