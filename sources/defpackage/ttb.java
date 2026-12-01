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
public final class ttb extends FrameLayout implements vsb {
    public final vvb a;
    public final o3a b;
    public final zpb c;
    public final byte d;
    public final byte e;
    public final TextPaint f;
    public int h;
    public int n;
    public final ThemeActivity r;

    public ttb(ThemeActivity themeActivity, Context context) {
        super(context);
        xn5 xn5Var;
        this.r = themeActivity;
        this.d = (byte) 12;
        this.e = (byte) 30;
        setWillNotDraw(false);
        TextPaint textPaint = new TextPaint(1);
        this.f = textPaint;
        textPaint.setTextSize(gl.M(16.0f));
        o3a o3aVar = new o3a(context);
        this.b = o3aVar;
        o3aVar.setReportChanges(true);
        o3aVar.setSeparatorsCount(19);
        o3aVar.setDelegate(new wm8(this, (byte) 21));
        o3aVar.setImportantForAccessibility(2);
        addView(o3aVar, uxe.d(-1, 38.0f, 51, 5.0f, 5.0f, 39.0f, 0.0f));
        boolean z = r11.a;
        zpb zpbVar = new zpb(context);
        this.c = zpbVar;
        zpbVar.setBackground(ctb.L0(false));
        zpbVar.f(ve6.M0(2131751789, null), vja.D0, false);
        zpbVar.setOnClickListener(new mxa(this, (byte) 16));
        xn5Var = ((e) themeActivity).parentLayout;
        vvb vvbVar = new vvb(context, xn5Var, 0);
        this.a = vvbVar;
        vvbVar.setImportantForAccessibility(4);
        addView(vvbVar, uxe.d(-1, -2.0f, 51, 0.0f, 53.0f, 0.0f, 0.0f));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ctb.Mj));
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.a.invalidate();
        this.b.invalidate();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int w0 = ctb.w0(null, ctb.I6, false);
        TextPaint textPaint = this.f;
        textPaint.setColor(w0);
        canvas.drawText(String.valueOf(vja.S0), getMeasuredWidth() - gl.M(39.0f), gl.M(28.0f), textPaint);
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
            int i3 = vja.S0;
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
        o3a o3aVar = this.b;
        if (o3aVar == null) {
            return;
        }
        try {
            int w0 = ctb.w0(null, ctb.Mj, false);
            if (w0 != this.n) {
                this.n = w0;
                o3aVar.setOuterColor(w0);
            }
            invalidate();
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }
}
