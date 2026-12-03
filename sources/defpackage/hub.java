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
public final class hub extends FrameLayout implements ptb {
    public final f4a a;
    public final byte b;
    public final TextPaint c;
    public int d;
    public final ThemeActivity e;

    public hub(ThemeActivity themeActivity, Context context) {
        super(context);
        this.e = themeActivity;
        this.b = (byte) 17;
        setWillNotDraw(false);
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        textPaint.setTextSize(pl.M(16.0f));
        f4a f4aVar = new f4a(context);
        this.a = f4aVar;
        f4aVar.setReportChanges(true);
        f4aVar.setSeparatorsCount(18);
        f4aVar.setDelegate(new v59(this, (byte) 15));
        f4aVar.setImportantForAccessibility(2);
        addView(f4aVar, sye.d(-1, 38.0f, 51, 5.0f, 5.0f, 39.0f, 0.0f));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.Mj));
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.a.invalidate();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int w0 = wtb.w0(null, wtb.I6, false);
        TextPaint textPaint = this.c;
        textPaint.setColor(w0);
        canvas.drawText(String.valueOf(mka.T0), getMeasuredWidth() - pl.M(39.0f), pl.M(28.0f), textPaint);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        this.a.getSeekBarAccessibilityDelegate().e(this, accessibilityNodeInfo);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
        this.a.setProgress(mka.T0 / this.b);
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
        f4a f4aVar = this.a;
        if (f4aVar == null) {
            return;
        }
        try {
            int w0 = wtb.w0(null, wtb.Mj, false);
            if (w0 != this.d) {
                this.d = w0;
                f4aVar.setOuterColor(w0);
            }
            invalidate();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }
}
