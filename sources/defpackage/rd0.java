package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.Switch;
public final class rd0 extends FrameLayout {
    public final p5b a;
    public final yg0 b;
    public final Switch c;
    public final fl2 d;
    public final View e;
    public TLRPC.TL_availableReaction f;
    public final boolean h;
    public boolean n;

    public rd0(Context context, boolean z, boolean z2) {
        super(context);
        this.h = z2;
        p5b p5bVar = new p5b(context);
        this.a = p5bVar;
        j38.i(p5bVar);
        n9c.W(p5bVar, l8c.A6, null);
        p5bVar.setTextSize(16);
        p5bVar.setTypeface(cn.o());
        p5bVar.setMaxLines(1);
        p5bVar.setMaxLines(1);
        p5bVar.setGravity(mgf.y() | 16);
        addView(p5bVar, mgf.i(-2.0f, -2.0f, 8388627, 81.0f, 0.0f, 61.0f, 0.0f));
        yg0 yg0Var = new yg0(context);
        this.b = yg0Var;
        yg0Var.setAspectFit(true);
        yg0Var.setLayerNum(1);
        addView(yg0Var, mgf.i(32.0f, 32.0f, 8388627, 23.0f, 0.0f, 0.0f, 0.0f));
        if (z) {
            fl2 fl2Var = new fl2(26, null, context);
            this.d = fl2Var;
            fl2Var.setDrawUnchecked(false);
            fl2Var.b(-1, -1, l8c.b7);
            fl2Var.setDrawBackgroundAsArc(-1);
            addView(fl2Var, mgf.i(26.0f, 26.0f, 8388629, 0.0f, 0.0f, 22.0f, 0.0f));
        } else {
            Switch r14 = new Switch(context, null);
            this.c = r14;
            r14.d(l8c.G6, l8c.H6, l8c.K6, l8c.L6);
            addView(r14, mgf.i(37.0f, 20.0f, 8388629, 0.0f, 0.0f, 22.0f, 0.0f));
        }
        View view = new View(context);
        this.e = view;
        view.setBackground(l8c.L0(false));
        addView(view, mgf.c(-1.0f, -1));
        setWillNotDraw(false);
    }

    public final void a(TLRPC.TL_availableReaction tL_availableReaction, boolean z, int i) {
        boolean z2;
        TLRPC.TL_availableReaction tL_availableReaction2 = this.f;
        boolean z3 = true;
        if (tL_availableReaction2 != null && tL_availableReaction.reaction.equals(tL_availableReaction2.reaction)) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.f = tL_availableReaction;
        String str = tL_availableReaction.title;
        p5b p5bVar = this.a;
        p5bVar.l(y50.f(p5bVar, str, false, null, 0), false);
        this.b.o(xz5.b(tL_availableReaction.activate_animation), "30_30_pcache", "tgs", hw3.f(tL_availableReaction.static_icon, l8c.U6, 1.0f, null), tL_availableReaction);
        if (!this.h || !tL_availableReaction.premium || hwc.h(i).p()) {
            z3 = false;
        }
        this.n = z3;
        if (z3) {
            Drawable drawable = getContext().getDrawable(2131232505);
            n9c.x(this, drawable, l8c.Di, null, PorterDuff.Mode.MULTIPLY);
            p5bVar.i(drawable);
        } else {
            p5bVar.i(null);
        }
        Switch r1 = this.c;
        if (r1 != null) {
            r1.c(z, z2);
        }
        fl2 fl2Var = this.d;
        if (fl2Var != null) {
            fl2Var.a(z, z2);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float strokeWidth = l8c.h0.getStrokeWidth();
        int M = cn.M(81.0f);
        int i = 0;
        if (xo6.a0) {
            i = M;
            M = 0;
        }
        canvas.drawLine(getPaddingLeft() + M, getHeight() - strokeWidth, (getWidth() - getPaddingRight()) - i, getHeight() - strokeWidth, l8c.h0);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        accessibilityNodeInfo.setClickable(true);
        boolean z = false;
        fl2 fl2Var = this.d;
        Switch r3 = this.c;
        if (r3 != null) {
            accessibilityNodeInfo.setCheckable(true);
            if (r3 != null) {
                z = r3.h;
            } else if (fl2Var != null) {
                z = fl2Var.a.q;
            }
            accessibilityNodeInfo.setChecked(z);
            accessibilityNodeInfo.setClassName("android.widget.Switch");
        } else {
            if (r3 != null) {
                z = r3.h;
            } else if (fl2Var != null) {
                z = fl2Var.a.q;
            }
            if (z) {
                accessibilityNodeInfo.setSelected(true);
            }
        }
        accessibilityNodeInfo.setContentDescription(this.a.getText());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec((int) (l8c.h0.getStrokeWidth() + cn.M(58.0f)), 1073741824));
    }

    public void setChecked(boolean z) {
        Switch r1 = this.c;
        if (r1 != null) {
            r1.c(z, false);
        }
        fl2 fl2Var = this.d;
        if (fl2Var != null) {
            fl2Var.a(z, false);
        }
    }
}
