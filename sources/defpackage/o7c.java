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
public final class o7c extends FrameLayout implements w6c {
    public final dga a;
    public final byte b;
    public final TextPaint c;
    public int d;
    public final ThemeActivity e;

    public o7c(ThemeActivity themeActivity, Context context) {
        super(context);
        this.e = themeActivity;
        this.b = (byte) 17;
        setWillNotDraw(false);
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        textPaint.setTextSize(cn.M(16.0f));
        dga dgaVar = new dga(context);
        this.a = dgaVar;
        dgaVar.setReportChanges(true);
        dgaVar.setSeparatorsCount(18);
        dgaVar.setDelegate(new ap8(this, (byte) 25));
        dgaVar.setImportantForAccessibility(2);
        addView(dgaVar, eff.d(-1, 38.0f, 51, 5.0f, 5.0f, 39.0f, 0.0f));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.Ej));
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.a.invalidate();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int v0 = d7c.v0(null, d7c.C6, false);
        TextPaint textPaint = this.c;
        textPaint.setColor(v0);
        canvas.drawText(String.valueOf(xwa.U0), getMeasuredWidth() - cn.M(39.0f), cn.M(28.0f), textPaint);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        this.a.getSeekBarAccessibilityDelegate().e(this, accessibilityNodeInfo);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
        this.a.setProgress(xwa.U0 / this.b);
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
        dga dgaVar = this.a;
        if (dgaVar == null) {
            return;
        }
        try {
            int v0 = d7c.v0(null, d7c.Ej, false);
            if (v0 != this.d) {
                this.d = v0;
                dgaVar.setOuterColor(v0);
            }
            invalidate();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }
}
