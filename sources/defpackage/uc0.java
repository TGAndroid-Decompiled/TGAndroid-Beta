package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import org.telegram.ui.Components.Switch;
public final class uc0 extends FrameLayout {
    public final kpa a;
    public final wf0 b;
    public final Switch c;
    public final xg2 d;
    public final View e;
    public blb f;
    public final boolean h;
    public boolean n;

    public uc0(Context context, boolean z, boolean z2) {
        super(context);
        this.h = z2;
        kpa kpaVar = new kpa(context);
        this.a = kpaVar;
        ws7.i(kpaVar);
        bwe.W(kpaVar, ave.A6, null);
        kpaVar.setTextSize(16);
        kpaVar.setTypeface(pm.o());
        kpaVar.setMaxLines(1);
        kpaVar.setMaxLines(1);
        kpaVar.setGravity(g2i.y() | 16);
        addView(kpaVar, g2i.i(-2.0f, -2.0f, 8388627, 81.0f, 0.0f, 61.0f, 0.0f));
        wf0 wf0Var = new wf0(context);
        this.b = wf0Var;
        wf0Var.setAspectFit(true);
        wf0Var.setLayerNum(1);
        addView(wf0Var, g2i.i(32.0f, 32.0f, 8388627, 23.0f, 0.0f, 0.0f, 0.0f));
        if (z) {
            xg2 xg2Var = new xg2(26, null, context);
            this.d = xg2Var;
            xg2Var.setDrawUnchecked(false);
            xg2Var.b(-1, -1, ave.b7);
            xg2Var.setDrawBackgroundAsArc(-1);
            addView(xg2Var, g2i.i(26.0f, 26.0f, 8388629, 0.0f, 0.0f, 22.0f, 0.0f));
        } else {
            Switch r14 = new Switch(context, null);
            this.c = r14;
            r14.d(ave.G6, ave.H6, ave.K6, ave.L6);
            addView(r14, g2i.i(37.0f, 20.0f, 8388629, 0.0f, 0.0f, 22.0f, 0.0f));
        }
        View view = new View(context);
        this.e = view;
        view.setBackground(ave.L0(false));
        addView(view, g2i.c(-1.0f, -1));
        setWillNotDraw(false);
    }

    public final void a(blb blbVar, boolean z, int i) {
        boolean z2;
        blb blbVar2 = this.f;
        boolean z3 = true;
        if (blbVar2 != null && blbVar.reaction.equals(blbVar2.reaction)) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.f = blbVar;
        String str = blbVar.title;
        kpa kpaVar = this.a;
        kpaVar.l(c50.f(kpaVar, str, false, null, 0), false);
        this.b.o(tq5.c(blbVar.activate_animation), "30_30_pcache", "tgs", lr3.f(blbVar.static_icon, ave.U6, 1.0f, null), blbVar);
        if (!this.h || !blbVar.premium || zhf.h(i).p()) {
            z3 = false;
        }
        this.n = z3;
        if (z3) {
            Drawable drawable = getContext().getDrawable(2131232505);
            bwe.x(this, drawable, ave.Di, null, PorterDuff.Mode.MULTIPLY);
            kpaVar.i(drawable);
        } else {
            kpaVar.i(null);
        }
        Switch r1 = this.c;
        if (r1 != null) {
            r1.c(z, z2);
        }
        xg2 xg2Var = this.d;
        if (xg2Var != null) {
            xg2Var.a(z, z2);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float strokeWidth = ave.h0.getStrokeWidth();
        int M = pm.M(81.0f);
        int i = 0;
        if (rf6.a0) {
            i = M;
            M = 0;
        }
        canvas.drawLine(getPaddingLeft() + M, getHeight() - strokeWidth, (getWidth() - getPaddingRight()) - i, getHeight() - strokeWidth, ave.h0);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        accessibilityNodeInfo.setClickable(true);
        boolean z = false;
        xg2 xg2Var = this.d;
        Switch r3 = this.c;
        if (r3 != null) {
            accessibilityNodeInfo.setCheckable(true);
            if (r3 != null) {
                z = r3.h;
            } else if (xg2Var != null) {
                z = xg2Var.a.q;
            }
            accessibilityNodeInfo.setChecked(z);
            accessibilityNodeInfo.setClassName("android.widget.Switch");
        } else {
            if (r3 != null) {
                z = r3.h;
            } else if (xg2Var != null) {
                z = xg2Var.a.q;
            }
            if (z) {
                accessibilityNodeInfo.setSelected(true);
            }
        }
        accessibilityNodeInfo.setContentDescription(this.a.getText());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec((int) (ave.h0.getStrokeWidth() + pm.M(58.0f)), 1073741824));
    }

    public void setChecked(boolean z) {
        Switch r1 = this.c;
        if (r1 != null) {
            r1.c(z, false);
        }
        xg2 xg2Var = this.d;
        if (xg2Var != null) {
            xg2Var.a(z, false);
        }
    }
}
