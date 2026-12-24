package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.p;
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
            case 2:
                super.invalidate();
                de5 de5Var = (de5) this.b;
                de5Var.g0.invalidate();
                de5Var.invalidate();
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
            case 4:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                boolean z = true;
                accessibilityNodeInfo.setCheckable(true);
                if (((lkc) this.b).n.getTransformationMethod() != null) {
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
            case 2:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(a.getCurrentActionBarHeight(), 1073741824));
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final void setAlpha(float f) {
        switch (this.a) {
            case 1:
                super.setAlpha(f);
                ((p) this.b).y.invalidate();
                return;
            default:
                super.setAlpha(f);
                return;
        }
    }

    @Override
    public final void setTranslationY(float f) {
        switch (this.a) {
            case 3:
                super.setTranslationY(f);
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                ArrayList arrayList = photoViewer.i1;
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((in5) obj).setTranslationY(f);
                    }
                }
                wl8 wl8Var = photoViewer.h1;
                if (wl8Var != null) {
                    wl8Var.setTranslationY(f);
                }
                ah6 ah6Var = photoViewer.g1;
                if (ah6Var != null) {
                    ah6Var.setTranslationY(f);
                    return;
                }
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }
}
