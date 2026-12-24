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
public final class a1c extends FrameLayout implements h0c {
    public final q9a a;
    public final byte b;
    public final TextPaint c;
    public int d;
    public final ThemeActivity e;

    public a1c(ThemeActivity themeActivity, Context context) {
        super(context);
        this.e = themeActivity;
        this.b = (byte) 17;
        setWillNotDraw(false);
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        textPaint.setTextSize(bm.M(16.0f));
        q9a q9aVar = new q9a(context);
        this.a = q9aVar;
        q9aVar.setReportChanges(true);
        q9aVar.setSeparatorsCount(18);
        q9aVar.setDelegate(new k59(this, (byte) 17));
        q9aVar.setImportantForAccessibility(2);
        addView(q9aVar, o6f.d(-1, 38.0f, 51, 5.0f, 5.0f, 39.0f, 0.0f));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.Ej));
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.a.invalidate();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int v0 = p0c.v0(null, p0c.C6, false);
        TextPaint textPaint = this.c;
        textPaint.setColor(v0);
        canvas.drawText(String.valueOf(hqa.V0), getMeasuredWidth() - bm.M(39.0f), bm.M(28.0f), textPaint);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        this.a.getSeekBarAccessibilityDelegate().e(this, accessibilityNodeInfo);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
        this.a.setProgress(hqa.V0 / this.b);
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
        q9a q9aVar = this.a;
        if (q9aVar == null) {
            return;
        }
        try {
            int v0 = p0c.v0(null, p0c.Ej, false);
            if (v0 != this.d) {
                this.d = v0;
                q9aVar.setOuterColor(v0);
            }
            invalidate();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }
}
