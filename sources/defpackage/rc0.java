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
public final class rc0 extends FrameLayout {
    public final t3b a;
    public final xf0 b;
    public final Switch c;
    public final ck2 d;
    public final View e;
    public TLRPC.TL_availableReaction f;
    public final boolean h;
    public boolean n;

    public rc0(Context context, boolean z, boolean z2) {
        super(context);
        this.h = z2;
        t3b t3bVar = new t3b(context);
        this.a = t3bVar;
        v18.i(t3bVar);
        m7c.W(t3bVar, j6c.A6, null);
        t3bVar.setTextSize(16);
        t3bVar.setTypeface(cm.o());
        t3bVar.setMaxLines(1);
        t3bVar.setMaxLines(1);
        t3bVar.setGravity(zdf.y() | 16);
        addView(t3bVar, zdf.i(-2.0f, -2.0f, 8388627, 81.0f, 0.0f, 61.0f, 0.0f));
        xf0 xf0Var = new xf0(context);
        this.b = xf0Var;
        xf0Var.setAspectFit(true);
        xf0Var.setLayerNum(1);
        addView(xf0Var, zdf.i(32.0f, 32.0f, 8388627, 23.0f, 0.0f, 0.0f, 0.0f));
        if (z) {
            ck2 ck2Var = new ck2(26, null, context);
            this.d = ck2Var;
            ck2Var.setDrawUnchecked(false);
            ck2Var.b(-1, -1, j6c.b7);
            ck2Var.setDrawBackgroundAsArc(-1);
            addView(ck2Var, zdf.i(26.0f, 26.0f, 8388629, 0.0f, 0.0f, 22.0f, 0.0f));
        } else {
            Switch r14 = new Switch(context, null);
            this.c = r14;
            r14.d(j6c.G6, j6c.H6, j6c.K6, j6c.L6);
            addView(r14, zdf.i(37.0f, 20.0f, 8388629, 0.0f, 0.0f, 22.0f, 0.0f));
        }
        View view = new View(context);
        this.e = view;
        view.setBackground(j6c.K0(false));
        addView(view, zdf.c(-1.0f, -1));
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
        t3b t3bVar = this.a;
        t3bVar.l(y40.f(t3bVar, str, false, null, 0), false);
        this.b.o(qy5.b(tL_availableReaction.activate_animation), "30_30_pcache", "tgs", av3.f(tL_availableReaction.static_icon, j6c.U6, 1.0f, null), tL_availableReaction);
        if (!this.h || !tL_availableReaction.premium || ztc.h(i).p()) {
            z3 = false;
        }
        this.n = z3;
        if (z3) {
            Drawable drawable = getContext().getDrawable(2131232504);
            m7c.x(this, drawable, j6c.Di, null, PorterDuff.Mode.MULTIPLY);
            t3bVar.i(drawable);
        } else {
            t3bVar.i(null);
        }
        Switch r1 = this.c;
        if (r1 != null) {
            r1.c(z, z2);
        }
        ck2 ck2Var = this.d;
        if (ck2Var != null) {
            ck2Var.a(z, z2);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float strokeWidth = j6c.h0.getStrokeWidth();
        int M = cm.M(81.0f);
        int i = 0;
        if (on6.a0) {
            i = M;
            M = 0;
        }
        canvas.drawLine(getPaddingLeft() + M, getHeight() - strokeWidth, (getWidth() - getPaddingRight()) - i, getHeight() - strokeWidth, j6c.h0);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        accessibilityNodeInfo.setClickable(true);
        boolean z = false;
        ck2 ck2Var = this.d;
        Switch r3 = this.c;
        if (r3 != null) {
            accessibilityNodeInfo.setCheckable(true);
            if (r3 != null) {
                z = r3.h;
            } else if (ck2Var != null) {
                z = ck2Var.a.q;
            }
            accessibilityNodeInfo.setChecked(z);
            accessibilityNodeInfo.setClassName("android.widget.Switch");
        } else {
            if (r3 != null) {
                z = r3.h;
            } else if (ck2Var != null) {
                z = ck2Var.a.q;
            }
            if (z) {
                accessibilityNodeInfo.setSelected(true);
            }
        }
        accessibilityNodeInfo.setContentDescription(this.a.getText());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec((int) (j6c.h0.getStrokeWidth() + cm.M(58.0f)), 1073741824));
    }

    public void setChecked(boolean z) {
        Switch r1 = this.c;
        if (r1 != null) {
            r1.c(z, false);
        }
        ck2 ck2Var = this.d;
        if (ck2Var != null) {
            ck2Var.a(z, false);
        }
    }
}
