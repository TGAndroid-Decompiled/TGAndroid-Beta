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
public final class ntb extends FrameLayout implements vsb {
    public final o3a a;
    public final byte b;
    public final TextPaint c;
    public int d;
    public final ThemeActivity e;

    public ntb(ThemeActivity themeActivity, Context context) {
        super(context);
        this.e = themeActivity;
        this.b = (byte) 17;
        setWillNotDraw(false);
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        textPaint.setTextSize(gl.M(16.0f));
        o3a o3aVar = new o3a(context);
        this.a = o3aVar;
        o3aVar.setReportChanges(true);
        o3aVar.setSeparatorsCount(18);
        o3aVar.setDelegate(new qu8(this, (byte) 18));
        o3aVar.setImportantForAccessibility(2);
        addView(o3aVar, uxe.d(-1, 38.0f, 51, 5.0f, 5.0f, 39.0f, 0.0f));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ctb.Mj));
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.a.invalidate();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int w0 = ctb.w0(null, ctb.I6, false);
        TextPaint textPaint = this.c;
        textPaint.setColor(w0);
        canvas.drawText(String.valueOf(vja.U0), getMeasuredWidth() - gl.M(39.0f), gl.M(28.0f), textPaint);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        this.a.getSeekBarAccessibilityDelegate().e(this, accessibilityNodeInfo);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
        this.a.setProgress(vja.U0 / this.b);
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
        o3a o3aVar = this.a;
        if (o3aVar == null) {
            return;
        }
        try {
            int w0 = ctb.w0(null, ctb.Mj, false);
            if (w0 != this.d) {
                this.d = w0;
                o3aVar.setOuterColor(w0);
            }
            invalidate();
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }
}
