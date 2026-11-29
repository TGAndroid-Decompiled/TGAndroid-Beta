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
public final class trb extends FrameLayout implements tqb {
    public final vtb a;
    public final n1a b;
    public final xnb c;
    public final byte d;
    public final byte e;
    public final TextPaint f;
    public int h;
    public int n;
    public final ThemeActivity r;

    public trb(ThemeActivity themeActivity, Context context) {
        super(context);
        qm5 qm5Var;
        this.r = themeActivity;
        this.d = (byte) 12;
        this.e = (byte) 30;
        setWillNotDraw(false);
        TextPaint textPaint = new TextPaint(1);
        this.f = textPaint;
        textPaint.setTextSize(hm.L(16.0f));
        n1a n1aVar = new n1a(context);
        this.b = n1aVar;
        n1aVar.setReportChanges(true);
        n1aVar.setSeparatorsCount(19);
        n1aVar.setDelegate(new et8(this, (byte) 19));
        n1aVar.setImportantForAccessibility(2);
        addView(n1aVar, dve.d(-1, 38.0f, 51, 5.0f, 5.0f, 39.0f, 0.0f));
        boolean z = f21.a;
        xnb xnbVar = new xnb(context);
        this.c = xnbVar;
        xnbVar.setBackground(brb.L0(false));
        xnbVar.f(nd6.M0(2131751765, null), rha.D0, false);
        xnbVar.setOnClickListener(new ama(this, (byte) 19));
        qm5Var = ((e) themeActivity).parentLayout;
        vtb vtbVar = new vtb(context, qm5Var, 0);
        this.a = vtbVar;
        vtbVar.setImportantForAccessibility(4);
        addView(vtbVar, dve.d(-1, -2.0f, 51, 0.0f, 53.0f, 0.0f, 0.0f));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.Mj));
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.a.invalidate();
        this.b.invalidate();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int w0 = brb.w0(null, brb.I6, false);
        TextPaint textPaint = this.f;
        textPaint.setColor(w0);
        canvas.drawText(String.valueOf(rha.S0), getMeasuredWidth() - hm.L(39.0f), hm.L(28.0f), textPaint);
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
            int i3 = rha.S0;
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
        n1a n1aVar = this.b;
        if (n1aVar == null) {
            return;
        }
        try {
            int w0 = brb.w0(null, brb.Mj, false);
            if (w0 != this.n) {
                this.n = w0;
                n1aVar.setOuterColor(w0);
            }
            invalidate();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }
}
