package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.q;
import org.telegram.ui.PhotoViewer;
public final class c7 extends ImageView {
    public final byte a;
    public final Object b;

    public c7(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void draw(Canvas canvas) {
        switch (this.a) {
            case 0:
                getBackground().draw(canvas);
                super.draw(canvas);
                return;
            default:
                super.draw(canvas);
                return;
        }
    }

    @Override
    public final void invalidate() {
        switch (this.a) {
            case 3:
                super.invalidate();
                we5 we5Var = (we5) this.b;
                we5Var.j0.invalidate();
                we5Var.invalidate();
                return;
            default:
                super.invalidate();
                return;
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        switch (this.a) {
            case 0:
                super.onDetachedFromWindow();
                clearAnimation();
                Object tag = getTag();
                r7 r7Var = (r7) this.b;
                c7 c7Var = r7Var.s;
                if (tag == null) {
                    c7Var.setVisibility(4);
                    r7Var.s.setAlpha(0.0f);
                    r7Var.s.setRotation(45.0f);
                    r7Var.s.setScaleX(0.0f);
                    r7Var.s.setScaleY(0.0f);
                    return;
                }
                c7Var.setAlpha(1.0f);
                r7Var.s.setRotation(0.0f);
                r7Var.s.setScaleX(1.0f);
                r7Var.s.setScaleY(1.0f);
                return;
            default:
                super.onDetachedFromWindow();
                return;
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        switch (this.a) {
            case 5:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                boolean z = true;
                accessibilityNodeInfo.setCheckable(true);
                if (((q2f) this.b).n.getTransformationMethod() != null) {
                    z = false;
                }
                accessibilityNodeInfo.setChecked(z);
                return;
            default:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 3:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(a.getCurrentActionBarHeight(), 1073741824));
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        v44 v44Var;
        switch (this.a) {
            case 2:
                t54 t54Var = (t54) this.b;
                if (motionEvent.getAction() == 0) {
                    t54Var.T1 = true;
                    t54Var.U1 = false;
                    nm.i3(new k23(t54Var, 350, (byte) 6), 350L);
                } else if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
                    t54Var.T1 = false;
                    if (!t54Var.U1 && (v44Var = t54Var.x1) != null && v44Var.j()) {
                        try {
                            t54Var.y.performHapticFeedback(3);
                        } catch (Exception unused) {
                        }
                    }
                }
                super.onTouchEvent(motionEvent);
                return true;
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override
    public final void setAlpha(float f) {
        switch (this.a) {
            case 1:
                super.setAlpha(f);
                ((q) this.b).y.invalidate();
                return;
            default:
                super.setAlpha(f);
                return;
        }
    }

    @Override
    public final void setTranslationY(float f) {
        switch (this.a) {
            case 4:
                super.setTranslationY(f);
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                ArrayList arrayList = photoViewer.l1;
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((ym5) obj).setTranslationY(f);
                    }
                }
                wj8 wj8Var = photoViewer.k1;
                if (wj8Var != null) {
                    wj8Var.setTranslationY(f);
                }
                og6 og6Var = photoViewer.j1;
                if (og6Var != null) {
                    og6Var.setTranslationY(f);
                    return;
                }
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }
}
