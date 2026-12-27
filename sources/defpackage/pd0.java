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
public final class pd0 extends FrameLayout {
    public final i5b a;
    public final vg0 b;
    public final Switch c;
    public final wk2 d;
    public final View e;
    public TLRPC.TL_availableReaction f;
    public final boolean h;
    public boolean n;

    public pd0(Context context, boolean z, boolean z2) {
        super(context);
        this.h = z2;
        i5b i5bVar = new i5b(context);
        this.a = i5bVar;
        e38.i(i5bVar);
        qsd.W(i5bVar, ord.A6, null);
        i5bVar.setTextSize(16);
        i5bVar.setTypeface(an.o());
        i5bVar.setMaxLines(1);
        i5bVar.setMaxLines(1);
        i5bVar.setGravity(tzg.y() | 16);
        addView(i5bVar, tzg.i(-2.0f, -2.0f, 8388627, 81.0f, 0.0f, 61.0f, 0.0f));
        vg0 vg0Var = new vg0(context);
        this.b = vg0Var;
        vg0Var.setAspectFit(true);
        vg0Var.setLayerNum(1);
        addView(vg0Var, tzg.i(32.0f, 32.0f, 8388627, 23.0f, 0.0f, 0.0f, 0.0f));
        if (z) {
            wk2 wk2Var = new wk2(26, null, context);
            this.d = wk2Var;
            wk2Var.setDrawUnchecked(false);
            wk2Var.b(-1, -1, ord.b7);
            wk2Var.setDrawBackgroundAsArc(-1);
            addView(wk2Var, tzg.i(26.0f, 26.0f, 8388629, 0.0f, 0.0f, 22.0f, 0.0f));
        } else {
            Switch r14 = new Switch(context, null);
            this.c = r14;
            r14.d(ord.G6, ord.H6, ord.K6, ord.L6);
            addView(r14, tzg.i(37.0f, 20.0f, 8388629, 0.0f, 0.0f, 22.0f, 0.0f));
        }
        View view = new View(context);
        this.e = view;
        view.setBackground(ord.L0(false));
        addView(view, tzg.c(-1.0f, -1));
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
        i5b i5bVar = this.a;
        i5bVar.l(w50.f(i5bVar, str, false, null, 0), false);
        this.b.o(oz5.b(tL_availableReaction.activate_animation), "30_30_pcache", "tgs", bw3.f(tL_availableReaction.static_icon, ord.U6, 1.0f, null), tL_availableReaction);
        if (!this.h || !tL_availableReaction.premium || mfe.h(i).p()) {
            z3 = false;
        }
        this.n = z3;
        if (z3) {
            Drawable drawable = getContext().getDrawable(2131232505);
            qsd.x(this, drawable, ord.Di, null, PorterDuff.Mode.MULTIPLY);
            i5bVar.i(drawable);
        } else {
            i5bVar.i(null);
        }
        Switch r1 = this.c;
        if (r1 != null) {
            r1.c(z, z2);
        }
        wk2 wk2Var = this.d;
        if (wk2Var != null) {
            wk2Var.a(z, z2);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float strokeWidth = ord.h0.getStrokeWidth();
        int M = an.M(81.0f);
        int i = 0;
        if (qo6.a0) {
            i = M;
            M = 0;
        }
        canvas.drawLine(getPaddingLeft() + M, getHeight() - strokeWidth, (getWidth() - getPaddingRight()) - i, getHeight() - strokeWidth, ord.h0);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        accessibilityNodeInfo.setClickable(true);
        boolean z = false;
        wk2 wk2Var = this.d;
        Switch r3 = this.c;
        if (r3 != null) {
            accessibilityNodeInfo.setCheckable(true);
            if (r3 != null) {
                z = r3.h;
            } else if (wk2Var != null) {
                z = wk2Var.a.q;
            }
            accessibilityNodeInfo.setChecked(z);
            accessibilityNodeInfo.setClassName("android.widget.Switch");
        } else {
            if (r3 != null) {
                z = r3.h;
            } else if (wk2Var != null) {
                z = wk2Var.a.q;
            }
            if (z) {
                accessibilityNodeInfo.setSelected(true);
            }
        }
        accessibilityNodeInfo.setContentDescription(this.a.getText());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec((int) (ord.h0.getStrokeWidth() + an.M(58.0f)), 1073741824));
    }

    public void setChecked(boolean z) {
        Switch r1 = this.c;
        if (r1 != null) {
            r1.c(z, false);
        }
        wk2 wk2Var = this.d;
        if (wk2Var != null) {
            wk2Var.a(z, false);
        }
    }
}
