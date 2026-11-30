package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.os.Bundle;
import android.text.TextPaint;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ThemeActivity;
public final class osb extends FrameLayout implements qrb {
    public final qub a;
    public final m2a b;
    public final tob c;
    public final byte d;
    public final byte e;
    public final TextPaint f;
    public int h;
    public int n;
    public final ThemeActivity r;

    public osb(ThemeActivity themeActivity, Context context) {
        super(context);
        zm5 zm5Var;
        this.r = themeActivity;
        this.d = (byte) 12;
        this.e = (byte) 30;
        setWillNotDraw(false);
        TextPaint textPaint = new TextPaint(1);
        this.f = textPaint;
        textPaint.setTextSize(hl.M(16.0f));
        m2a m2aVar = new m2a(context);
        this.b = m2aVar;
        m2aVar.setReportChanges(true);
        m2aVar.setSeparatorsCount(19);
        m2aVar.setDelegate(new du8(this, (byte) 19));
        m2aVar.setImportantForAccessibility(2);
        addView(m2aVar, rwe.d(-1, 38.0f, 51, 5.0f, 5.0f, 39.0f, 0.0f));
        boolean z = g11.a;
        tob tobVar = new tob(context);
        this.c = tobVar;
        tobVar.setBackground(xrb.L0(false));
        tobVar.f(xd6.M0(2131751789, null), qia.D0, false);
        tobVar.setOnClickListener(new iwa(this, (byte) 16));
        zm5Var = ((e) themeActivity).parentLayout;
        qub qubVar = new qub(context, zm5Var, 0);
        this.a = qubVar;
        qubVar.setImportantForAccessibility(4);
        addView(qubVar, rwe.d(-1, -2.0f, 51, 0.0f, 53.0f, 0.0f, 0.0f));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xrb.Mj));
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.a.invalidate();
        this.b.invalidate();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int w0 = xrb.w0(null, xrb.I6, false);
        TextPaint textPaint = this.f;
        textPaint.setColor(w0);
        canvas.drawText(String.valueOf(qia.S0), getMeasuredWidth() - hl.M(39.0f), hl.M(28.0f), textPaint);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        this.b.getSeekBarAccessibilityDelegate().e(this, accessibilityNodeInfo);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i);
        if (this.h != size) {
            int i3 = qia.S0;
            byte b = this.d;
            this.b.setProgress((i3 - b) / (this.e - b));
            this.h = size;
        }
    }

    @Override
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        if (!super.performAccessibilityAction(i, bundle) && !this.b.getSeekBarAccessibilityDelegate().g(this, i, bundle)) {
            return false;
        }
        return true;
    }

    @Override
    public final void updateColors() {
        m2a m2aVar = this.b;
        if (m2aVar == null) {
            return;
        }
        try {
            int w0 = xrb.w0(null, xrb.Mj, false);
            if (w0 != this.n) {
                this.n = w0;
                m2aVar.setOuterColor(w0);
            }
            invalidate();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }
}
