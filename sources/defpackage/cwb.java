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
public final class cwb extends FrameLayout implements evb {
    public final fyb a;
    public final n5a b;
    public final hsb c;
    public final byte d;
    public final byte e;
    public final TextPaint f;
    public int h;
    public int n;
    public final ThemeActivity r;

    public cwb(ThemeActivity themeActivity, Context context) {
        super(context);
        zo5 zo5Var;
        this.r = themeActivity;
        this.d = (byte) 12;
        this.e = (byte) 30;
        setWillNotDraw(false);
        TextPaint textPaint = new TextPaint(1);
        this.f = textPaint;
        textPaint.setTextSize(pl.M(16.0f));
        n5a n5aVar = new n5a(context);
        this.b = n5aVar;
        n5aVar.setReportChanges(true);
        n5aVar.setSeparatorsCount(19);
        n5aVar.setDelegate(new mc9(this, (byte) 16));
        n5aVar.setImportantForAccessibility(2);
        addView(n5aVar, j0f.d(-1, 38.0f, 51, 5.0f, 5.0f, 39.0f, 0.0f));
        boolean z = e21.a;
        hsb hsbVar = new hsb(context);
        this.c = hsbVar;
        hsbVar.setBackground(lvb.L0(false));
        hsbVar.f(ag6.M0(2131751789, null), tla.C0, false);
        hsbVar.setOnClickListener(new dya(this, (byte) 17));
        zo5Var = ((e) themeActivity).parentLayout;
        fyb fybVar = new fyb(context, zo5Var, 0);
        this.a = fybVar;
        fybVar.setImportantForAccessibility(4);
        addView(fybVar, j0f.d(-1, -2.0f, 51, 0.0f, 53.0f, 0.0f, 0.0f));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(lvb.Mj));
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.a.invalidate();
        this.b.invalidate();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int w0 = lvb.w0(null, lvb.I6, false);
        TextPaint textPaint = this.f;
        textPaint.setColor(w0);
        canvas.drawText(String.valueOf(tla.R0), getMeasuredWidth() - pl.M(39.0f), pl.M(28.0f), textPaint);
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
            int i3 = tla.R0;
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
        n5a n5aVar = this.b;
        if (n5aVar == null) {
            return;
        }
        try {
            int w0 = lvb.w0(null, lvb.Mj, false);
            if (w0 != this.n) {
                this.n = w0;
                n5aVar.setOuterColor(w0);
            }
            invalidate();
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }
}
