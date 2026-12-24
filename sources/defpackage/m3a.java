package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import org.telegram.tgnet.tl.TL_iv;
public final class m3a extends FrameLayout {
    public final px9 a;
    public TL_iv.pageTableCell b;

    public m3a(Context context, h8c h8cVar) {
        super(context);
        px9 px9Var = new px9(context, h8cVar);
        this.a = px9Var;
        px9Var.setTextSize(1, Math.max(8, yxa.S0 - 2));
        px9Var.setAllowNewlines(true);
        setCompact(false);
        addView(px9Var, mgf.e(-1, -2, 51));
    }

    public final void a() {
        int i;
        int i2;
        int i3;
        px9 px9Var = this.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) px9Var.getLayoutParams();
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
        px9Var.setLayoutParams(layoutParams);
        TL_iv.pageTableCell pagetablecell2 = this.b;
        if (pagetablecell2.align_right) {
            i3 = 53;
        } else if (pagetablecell2.align_center) {
            i3 = 49;
        } else {
            i3 = 51;
        }
        px9Var.setGravity(i3);
        px9Var.setTypeface(null);
    }

    public final void b(org.telegram.tgnet.tl.TL_iv.pageTableCell r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m3a.b(org.telegram.tgnet.tl.TL_iv$pageTableCell):void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        px9 px9Var = this.a;
        if (px9Var.getVisibility() == 0 && motionEvent.getActionMasked() != 3) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            boolean z2 = false;
            if (x >= px9Var.getLeft() && x < px9Var.getRight()) {
                z = true;
            } else {
                z = false;
            }
            if (y < px9Var.getTop() || y >= px9Var.getBottom()) {
                z2 = true;
            }
            if (z && z2 && px9Var.getHeight() > 0) {
                float max = Math.max(0.0f, Math.min(y - px9Var.getTop(), px9Var.getHeight() - 1));
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                obtain.setLocation(x - px9Var.getLeft(), max);
                boolean onTouchEvent = px9Var.onTouchEvent(obtain);
                obtain.recycle();
                return onTouchEvent;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void setCompact(boolean z) {
        px9 px9Var = this.a;
        if (z) {
            px9Var.setPadding(cn.M(5.0f), cn.M(5.0f), cn.M(5.0f), cn.M(5.0f));
            px9Var.setMinHeight(cn.M(18.0f));
            return;
        }
        px9Var.setPadding(cn.M(12.0f), cn.M(8.0f), cn.M(12.0f), cn.M(9.0f));
        px9Var.setMinHeight(cn.M(36.0f));
    }

    public void setLocked(boolean z) {
        this.a.setLocked(z);
    }
}
