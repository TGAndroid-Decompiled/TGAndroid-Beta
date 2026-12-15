package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.os.Bundle;
import android.text.TextPaint;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.ui.ThemeActivity;
public final class gyb extends FrameLayout implements oxb {
    public final p7a a;
    public final byte b;
    public final TextPaint c;
    public int d;
    public final ThemeActivity e;

    public gyb(ThemeActivity themeActivity, Context context) {
        super(context);
        this.e = themeActivity;
        this.b = (byte) 17;
        setWillNotDraw(false);
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        textPaint.setTextSize(bm.M(16.0f));
        p7a p7aVar = new p7a(context);
        this.a = p7aVar;
        p7aVar.setReportChanges(true);
        p7aVar.setSeparatorsCount(18);
        p7aVar.setDelegate(new o89(this, (byte) 16));
        p7aVar.setImportantForAccessibility(2);
        addView(p7aVar, x2f.d(-1, 38.0f, 51, 5.0f, 5.0f, 39.0f, 0.0f));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(vxb.Ej));
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.a.invalidate();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int v0 = vxb.v0(null, vxb.C6, false);
        TextPaint textPaint = this.c;
        textPaint.setColor(v0);
        canvas.drawText(String.valueOf(doa.U0), getMeasuredWidth() - bm.M(39.0f), bm.M(28.0f), textPaint);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        this.a.getSeekBarAccessibilityDelegate().e(this, accessibilityNodeInfo);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
        this.a.setProgress(doa.U0 / this.b);
    }

    @Override
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        if (!super.performAccessibilityAction(i, bundle) && !this.a.getSeekBarAccessibilityDelegate().g(this, i, bundle)) {
            return false;
        }
        return true;
    }

    @Override
    public final void updateColors() {
        p7a p7aVar = this.a;
        if (p7aVar == null) {
            return;
        }
        try {
            int v0 = vxb.v0(null, vxb.Ej, false);
            if (v0 != this.d) {
                this.d = v0;
                p7aVar.setOuterColor(v0);
            }
            invalidate();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }
}
