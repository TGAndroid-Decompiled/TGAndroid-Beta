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
public final class qtb extends FrameLayout implements ssb {
    public final svb a;
    public final l3a b;
    public final wpb c;
    public final byte d;
    public final byte e;
    public final TextPaint f;
    public int h;
    public int n;
    public final ThemeActivity r;

    public qtb(ThemeActivity themeActivity, Context context) {
        super(context);
        wn5 wn5Var;
        this.r = themeActivity;
        this.d = (byte) 12;
        this.e = (byte) 30;
        setWillNotDraw(false);
        TextPaint textPaint = new TextPaint(1);
        this.f = textPaint;
        textPaint.setTextSize(gl.M(16.0f));
        l3a l3aVar = new l3a(context);
        this.b = l3aVar;
        l3aVar.setReportChanges(true);
        l3aVar.setSeparatorsCount(19);
        l3aVar.setDelegate(new tm8(this, (byte) 21));
        l3aVar.setImportantForAccessibility(2);
        addView(l3aVar, rxe.d(-1, 38.0f, 51, 5.0f, 5.0f, 39.0f, 0.0f));
        boolean z = r11.a;
        wpb wpbVar = new wpb(context);
        this.c = wpbVar;
        wpbVar.setBackground(zsb.L0(false));
        wpbVar.f(ue6.M0(2131751789, null), sja.D0, false);
        wpbVar.setOnClickListener(new jxa(this, (byte) 16));
        wn5Var = ((e) themeActivity).parentLayout;
        svb svbVar = new svb(context, wn5Var, 0);
        this.a = svbVar;
        svbVar.setImportantForAccessibility(4);
        addView(svbVar, rxe.d(-1, -2.0f, 51, 0.0f, 53.0f, 0.0f, 0.0f));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(zsb.Mj));
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.a.invalidate();
        this.b.invalidate();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int w0 = zsb.w0(null, zsb.I6, false);
        TextPaint textPaint = this.f;
        textPaint.setColor(w0);
        canvas.drawText(String.valueOf(sja.S0), getMeasuredWidth() - gl.M(39.0f), gl.M(28.0f), textPaint);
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
            int i3 = sja.S0;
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
        l3a l3aVar = this.b;
        if (l3aVar == null) {
            return;
        }
        try {
            int w0 = zsb.w0(null, zsb.Mj, false);
            if (w0 != this.n) {
                this.n = w0;
                l3aVar.setOuterColor(w0);
            }
            invalidate();
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }
}
