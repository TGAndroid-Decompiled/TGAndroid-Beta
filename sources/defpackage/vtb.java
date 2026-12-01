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
public final class vtb extends FrameLayout implements xsb {
    public final xvb a;
    public final p3a b;
    public final bqb c;
    public final byte d;
    public final byte e;
    public final TextPaint f;
    public int h;
    public int n;
    public final ThemeActivity r;

    public vtb(ThemeActivity themeActivity, Context context) {
        super(context);
        wn5 wn5Var;
        this.r = themeActivity;
        this.d = (byte) 12;
        this.e = (byte) 30;
        setWillNotDraw(false);
        TextPaint textPaint = new TextPaint(1);
        this.f = textPaint;
        textPaint.setTextSize(gl.M(16.0f));
        p3a p3aVar = new p3a(context);
        this.b = p3aVar;
        p3aVar.setReportChanges(true);
        p3aVar.setSeparatorsCount(19);
        p3aVar.setDelegate(new xm8(this, (byte) 21));
        p3aVar.setImportantForAccessibility(2);
        addView(p3aVar, vxe.d(-1, 38.0f, 51, 5.0f, 5.0f, 39.0f, 0.0f));
        boolean z = r11.a;
        bqb bqbVar = new bqb(context);
        this.c = bqbVar;
        bqbVar.setBackground(etb.L0(false));
        bqbVar.f(ue6.M0(2131751789, null), wja.D0, false);
        bqbVar.setOnClickListener(new nxa(this, (byte) 16));
        wn5Var = ((e) themeActivity).parentLayout;
        xvb xvbVar = new xvb(context, wn5Var, 0);
        this.a = xvbVar;
        xvbVar.setImportantForAccessibility(4);
        addView(xvbVar, vxe.d(-1, -2.0f, 51, 0.0f, 53.0f, 0.0f, 0.0f));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(etb.Mj));
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.a.invalidate();
        this.b.invalidate();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int w0 = etb.w0(null, etb.I6, false);
        TextPaint textPaint = this.f;
        textPaint.setColor(w0);
        canvas.drawText(String.valueOf(wja.S0), getMeasuredWidth() - gl.M(39.0f), gl.M(28.0f), textPaint);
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
            int i3 = wja.S0;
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
        p3a p3aVar = this.b;
        if (p3aVar == null) {
            return;
        }
        try {
            int w0 = etb.w0(null, etb.Mj, false);
            if (w0 != this.n) {
                this.n = w0;
                p3aVar.setOuterColor(w0);
            }
            invalidate();
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }
}
