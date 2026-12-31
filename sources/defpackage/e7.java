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
public final class e7 extends ImageView {
    public final byte a;
    public final Object b;

    public e7(byte b, Context context, Object obj) {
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
                dc5 dc5Var = (dc5) this.b;
                dc5Var.j0.invalidate();
                dc5Var.invalidate();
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
                t7 t7Var = (t7) this.b;
                e7 e7Var = t7Var.s;
                if (tag == null) {
                    e7Var.setVisibility(4);
                    t7Var.s.setAlpha(0.0f);
                    t7Var.s.setRotation(45.0f);
                    t7Var.s.setScaleX(0.0f);
                    t7Var.s.setScaleY(0.0f);
                    return;
                }
                e7Var.setAlpha(1.0f);
                t7Var.s.setRotation(0.0f);
                t7Var.s.setScaleX(1.0f);
                t7Var.s.setScaleY(1.0f);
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
                if (((nef) this.b).n.getTransformationMethod() != null) {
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
        a34 a34Var;
        switch (this.a) {
            case 2:
                w34 w34Var = (w34) this.b;
                if (motionEvent.getAction() == 0) {
                    w34Var.T1 = true;
                    w34Var.U1 = false;
                    pm.i3(new w03(w34Var, 350, (byte) 6), 350L);
                } else if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
                    w34Var.T1 = false;
                    if (!w34Var.U1 && (a34Var = w34Var.x1) != null && a34Var.j()) {
                        try {
                            w34Var.y.performHapticFeedback(3);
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
                        ((wj5) obj).setTranslationY(f);
                    }
                }
                tg8 tg8Var = photoViewer.k1;
                if (tg8Var != null) {
                    tg8Var.setTranslationY(f);
                }
                ed6 ed6Var = photoViewer.j1;
                if (ed6Var != null) {
                    ed6Var.setTranslationY(f);
                    return;
                }
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }
}
