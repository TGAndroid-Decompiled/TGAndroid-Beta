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
public final class jwb extends FrameLayout implements kvb {
    public final myb a;
    public final x5a b;
    public final osb c;
    public final byte d;
    public final byte e;
    public final TextPaint f;
    public int h;
    public int n;
    public final ThemeActivity r;

    public jwb(ThemeActivity themeActivity, Context context) {
        super(context);
        fp5 fp5Var;
        this.r = themeActivity;
        this.d = (byte) 12;
        this.e = (byte) 30;
        setWillNotDraw(false);
        TextPaint textPaint = new TextPaint(1);
        this.f = textPaint;
        textPaint.setTextSize(ul.M(16.0f));
        x5a x5aVar = new x5a(context);
        this.b = x5aVar;
        x5aVar.setReportChanges(true);
        x5aVar.setSeparatorsCount(19);
        x5aVar.setDelegate(new sg9(this, (byte) 15));
        x5aVar.setImportantForAccessibility(2);
        addView(x5aVar, n0f.d(-1, 38.0f, 51, 5.0f, 5.0f, 39.0f, 0.0f));
        boolean z = j21.a;
        osb osbVar = new osb(context);
        this.c = osbVar;
        osbVar.setBackground(svb.M0(false));
        osbVar.f(fg6.M0(2131751790, null), fma.C0, false);
        osbVar.setOnClickListener(new mya(this, (byte) 17));
        fp5Var = ((e) themeActivity).parentLayout;
        myb mybVar = new myb(context, fp5Var, 0);
        this.a = mybVar;
        mybVar.setImportantForAccessibility(4);
        addView(mybVar, n0f.d(-1, -2.0f, 51, 0.0f, 53.0f, 0.0f, 0.0f));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.Kj));
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.a.invalidate();
        this.b.invalidate();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int x0 = svb.x0(null, svb.I6, false);
        TextPaint textPaint = this.f;
        textPaint.setColor(x0);
        canvas.drawText(String.valueOf(fma.R0), getMeasuredWidth() - ul.M(39.0f), ul.M(28.0f), textPaint);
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
            int i3 = fma.R0;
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
        x5a x5aVar = this.b;
        if (x5aVar == null) {
            return;
        }
        try {
            int x0 = svb.x0(null, svb.Kj, false);
            if (x0 != this.n) {
                this.n = x0;
                x5aVar.setOuterColor(x0);
            }
            invalidate();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }
}
