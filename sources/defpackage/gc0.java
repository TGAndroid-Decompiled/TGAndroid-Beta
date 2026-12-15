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
public final class gc0 extends FrameLayout {
    public final sva a;
    public final mf0 b;
    public final Switch c;
    public final yi2 d;
    public final View e;
    public TLRPC.TL_availableReaction f;
    public final boolean h;
    public boolean n;

    public gc0(Context context, boolean z, boolean z2) {
        super(context);
        this.h = z2;
        sva svaVar = new sva(context);
        this.a = svaVar;
        ov7.i(svaVar);
        xyb.W(svaVar, vxb.A6, null);
        svaVar.setTextSize(16);
        svaVar.setTypeface(bm.o());
        svaVar.setMaxLines(1);
        svaVar.setMaxLines(1);
        svaVar.setGravity(x2f.y() | 16);
        addView(svaVar, x2f.i(-2.0f, -2.0f, 8388627, 81.0f, 0.0f, 61.0f, 0.0f));
        mf0 mf0Var = new mf0(context);
        this.b = mf0Var;
        mf0Var.setAspectFit(true);
        mf0Var.setLayerNum(1);
        addView(mf0Var, x2f.i(32.0f, 32.0f, 8388627, 23.0f, 0.0f, 0.0f, 0.0f));
        if (z) {
            yi2 yi2Var = new yi2(26, null, context);
            this.d = yi2Var;
            yi2Var.setDrawUnchecked(false);
            yi2Var.b(-1, -1, vxb.b7);
            yi2Var.setDrawBackgroundAsArc(-1);
            addView(yi2Var, x2f.i(26.0f, 26.0f, 8388629, 0.0f, 0.0f, 22.0f, 0.0f));
        } else {
            Switch r14 = new Switch(context, null);
            this.c = r14;
            r14.d(vxb.G6, vxb.H6, vxb.K6, vxb.L6);
            addView(r14, x2f.i(37.0f, 20.0f, 8388629, 0.0f, 0.0f, 22.0f, 0.0f));
        }
        View view = new View(context);
        this.e = view;
        view.setBackground(vxb.K0(false));
        addView(view, x2f.c(-1.0f, -1));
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
        sva svaVar = this.a;
        svaVar.l(o40.f(svaVar, str, false, null, 0), false);
        this.b.o(qt5.b(tL_availableReaction.activate_animation), "30_30_pcache", "tgs", is3.f(tL_availableReaction.static_icon, vxb.U6, 1.0f, null), tL_availableReaction);
        if (!this.h || !tL_availableReaction.premium || wkc.h(i).p()) {
            z3 = false;
        }
        this.n = z3;
        if (z3) {
            Drawable drawable = getContext().getDrawable(2131232500);
            xyb.x(this, drawable, vxb.Di, null, PorterDuff.Mode.MULTIPLY);
            svaVar.i(drawable);
        } else {
            svaVar.i(null);
        }
        Switch r1 = this.c;
        if (r1 != null) {
            r1.c(z, z2);
        }
        yi2 yi2Var = this.d;
        if (yi2Var != null) {
            yi2Var.a(z, z2);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float strokeWidth = vxb.h0.getStrokeWidth();
        int M = bm.M(81.0f);
        int i = 0;
        if (fi6.a0) {
            i = M;
            M = 0;
        }
        canvas.drawLine(getPaddingLeft() + M, getHeight() - strokeWidth, (getWidth() - getPaddingRight()) - i, getHeight() - strokeWidth, vxb.h0);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        accessibilityNodeInfo.setClickable(true);
        boolean z = false;
        yi2 yi2Var = this.d;
        Switch r3 = this.c;
        if (r3 != null) {
            accessibilityNodeInfo.setCheckable(true);
            if (r3 != null) {
                z = r3.h;
            } else if (yi2Var != null) {
                z = yi2Var.a.q;
            }
            accessibilityNodeInfo.setChecked(z);
            accessibilityNodeInfo.setClassName("android.widget.Switch");
        } else {
            if (r3 != null) {
                z = r3.h;
            } else if (yi2Var != null) {
                z = yi2Var.a.q;
            }
            if (z) {
                accessibilityNodeInfo.setSelected(true);
            }
        }
        accessibilityNodeInfo.setContentDescription(this.a.getText());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec((int) (vxb.h0.getStrokeWidth() + bm.M(58.0f)), 1073741824));
    }

    public void setChecked(boolean z) {
        Switch r1 = this.c;
        if (r1 != null) {
            r1.c(z, false);
        }
        yi2 yi2Var = this.d;
        if (yi2Var != null) {
            yi2Var.a(z, false);
        }
    }
}
