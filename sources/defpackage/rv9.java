package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
public final class rv9 extends FrameLayout {
    public final wp9 a;
    public ikc b;

    public rv9(Context context, ule uleVar) {
        super(context);
        wp9 wp9Var = new wp9(context, uleVar);
        this.a = wp9Var;
        wp9Var.setTextSize(1, Math.max(8, apa.S0 - 2));
        wp9Var.setAllowNewlines(true);
        setCompact(false);
        addView(wp9Var, euh.e(-1, -2, 51));
    }

    public final void a() {
        int i;
        int i2;
        int i3;
        wp9 wp9Var = this.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) wp9Var.getLayoutParams();
        ikc ikcVar = this.b;
        if (ikcVar.align_right) {
            i = 5;
        } else if (ikcVar.align_center) {
            i = 1;
        } else {
            i = 3;
        }
        if (ikcVar.valign_middle) {
            i2 = i | 16;
        } else if (ikcVar.valign_bottom) {
            i2 = i | 80;
        } else {
            i2 = i | 48;
        }
        layoutParams.gravity = i2;
        wp9Var.setLayoutParams(layoutParams);
        ikc ikcVar2 = this.b;
        if (ikcVar2.align_right) {
            i3 = 53;
        } else if (ikcVar2.align_center) {
            i3 = 49;
        } else {
            i3 = 51;
        }
        wp9Var.setGravity(i3);
        wp9Var.setTypeface(null);
    }

    public final void b(defpackage.ikc r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rv9.b(ikc):void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        wp9 wp9Var = this.a;
        if (wp9Var.getVisibility() == 0 && motionEvent.getActionMasked() != 3) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            boolean z2 = false;
            if (x >= wp9Var.getLeft() && x < wp9Var.getRight()) {
                z = true;
            } else {
                z = false;
            }
            if (y < wp9Var.getTop() || y >= wp9Var.getBottom()) {
                z2 = true;
            }
            if (z && z2 && wp9Var.getHeight() > 0) {
                float max = Math.max(0.0f, Math.min(y - wp9Var.getTop(), wp9Var.getHeight() - 1));
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                obtain.setLocation(x - wp9Var.getLeft(), max);
                boolean onTouchEvent = wp9Var.onTouchEvent(obtain);
                obtain.recycle();
                return onTouchEvent;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void setCompact(boolean z) {
        wp9 wp9Var = this.a;
        if (z) {
            wp9Var.setPadding(nm.M(5.0f), nm.M(5.0f), nm.M(5.0f), nm.M(5.0f));
            wp9Var.setMinHeight(nm.M(18.0f));
            return;
        }
        wp9Var.setPadding(nm.M(12.0f), nm.M(8.0f), nm.M(12.0f), nm.M(9.0f));
        wp9Var.setMinHeight(nm.M(36.0f));
    }

    public void setLocked(boolean z) {
        this.a.setLocked(z);
    }
}
