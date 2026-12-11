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
public final class axb extends FrameLayout implements bwb {
    public final czb a;
    public final l6a b;
    public final ftb c;
    public final byte d;
    public final byte e;
    public final TextPaint f;
    public int h;
    public int n;
    public final ThemeActivity r;

    public axb(ThemeActivity themeActivity, Context context) {
        super(context);
        iq5 iq5Var;
        this.r = themeActivity;
        this.d = (byte) 12;
        this.e = (byte) 30;
        setWillNotDraw(false);
        TextPaint textPaint = new TextPaint(1);
        this.f = textPaint;
        textPaint.setTextSize(am.M(16.0f));
        l6a l6aVar = new l6a(context);
        this.b = l6aVar;
        l6aVar.setReportChanges(true);
        l6aVar.setSeparatorsCount(19);
        l6aVar.setDelegate(new uj9(this, (byte) 14));
        l6aVar.setImportantForAccessibility(2);
        addView(l6aVar, b1f.d(-1, 38.0f, 51, 5.0f, 5.0f, 39.0f, 0.0f));
        boolean z = o21.a;
        ftb ftbVar = new ftb(context);
        this.c = ftbVar;
        ftbVar.setBackground(jwb.M0(false));
        ftbVar.f(jh6.M0(2131751791, null), uma.C0, false);
        ftbVar.setOnClickListener(new opa(this, (byte) 22));
        iq5Var = ((e) themeActivity).parentLayout;
        czb czbVar = new czb(context, iq5Var, 0);
        this.a = czbVar;
        czbVar.setImportantForAccessibility(4);
        addView(czbVar, b1f.d(-1, -2.0f, 51, 0.0f, 53.0f, 0.0f, 0.0f));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(jwb.Kj));
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.a.invalidate();
        this.b.invalidate();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int x0 = jwb.x0(null, jwb.I6, false);
        TextPaint textPaint = this.f;
        textPaint.setColor(x0);
        canvas.drawText(String.valueOf(uma.R0), getMeasuredWidth() - am.M(39.0f), am.M(28.0f), textPaint);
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
            int i3 = uma.R0;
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
        l6a l6aVar = this.b;
        if (l6aVar == null) {
            return;
        }
        try {
            int x0 = jwb.x0(null, jwb.Kj, false);
            if (x0 != this.n) {
                this.n = x0;
                l6aVar.setOuterColor(x0);
            }
            invalidate();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }
}
