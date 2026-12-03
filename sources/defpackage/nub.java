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
public final class nub extends FrameLayout implements otb {
    public final pwb a;
    public final e4a b;
    public final tqb c;
    public final byte d;
    public final byte e;
    public final TextPaint f;
    public int h;
    public int n;
    public final ThemeActivity r;

    public nub(ThemeActivity themeActivity, Context context) {
        super(context);
        qo5 qo5Var;
        this.r = themeActivity;
        this.d = (byte) 12;
        this.e = (byte) 30;
        setWillNotDraw(false);
        TextPaint textPaint = new TextPaint(1);
        this.f = textPaint;
        textPaint.setTextSize(ol.M(16.0f));
        e4a e4aVar = new e4a(context);
        this.b = e4aVar;
        e4aVar.setReportChanges(true);
        e4aVar.setSeparatorsCount(19);
        e4aVar.setDelegate(new xc9(this, (byte) 15));
        e4aVar.setImportantForAccessibility(2);
        addView(e4aVar, sye.d(-1, 38.0f, 51, 5.0f, 5.0f, 39.0f, 0.0f));
        boolean z = d21.a;
        tqb tqbVar = new tqb(context);
        this.c = tqbVar;
        tqbVar.setBackground(wtb.L0(false));
        tqbVar.f(of6.M0(2131751789, null), lka.C0, false);
        tqbVar.setOnClickListener(new fya(this, (byte) 16));
        qo5Var = ((e) themeActivity).parentLayout;
        pwb pwbVar = new pwb(context, qo5Var, 0);
        this.a = pwbVar;
        pwbVar.setImportantForAccessibility(4);
        addView(pwbVar, sye.d(-1, -2.0f, 51, 0.0f, 53.0f, 0.0f, 0.0f));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.Mj));
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.a.invalidate();
        this.b.invalidate();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int w0 = wtb.w0(null, wtb.I6, false);
        TextPaint textPaint = this.f;
        textPaint.setColor(w0);
        canvas.drawText(String.valueOf(lka.R0), getMeasuredWidth() - ol.M(39.0f), ol.M(28.0f), textPaint);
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
            int i3 = lka.R0;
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
        e4a e4aVar = this.b;
        if (e4aVar == null) {
            return;
        }
        try {
            int w0 = wtb.w0(null, wtb.Mj, false);
            if (w0 != this.n) {
                this.n = w0;
                e4aVar.setOuterColor(w0);
            }
            invalidate();
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }
}
