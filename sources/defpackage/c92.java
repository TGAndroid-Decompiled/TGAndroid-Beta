package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import org.telegram.ui.ActionBar.e;
public final class c92 extends ne0 {
    public final b92 H;
    public final e I;
    public final boolean J;
    public final atb K;
    public final g92 L;

    public c92(g92 g92Var, Context context, e eVar, boolean z, atb atbVar) {
        super(context);
        this.L = g92Var;
        this.I = eVar;
        this.J = z;
        this.K = atbVar;
        this.H = new b92(this);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        long j;
        g92 g92Var = this.L;
        if (g92Var.b && this.e == null) {
            b92 b92Var = this.H;
            b92Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            b92Var.a = true;
            b92Var.v = true;
            b92Var.J = this.K;
            Integer num = g92Var.c;
            if (num != null) {
                b92Var.z = num.intValue();
            }
            ov1 ov1Var = g92Var.H;
            if (ov1Var != null) {
                j = ov1Var.a();
            } else {
                e eVar = this.I;
                if (eVar instanceof y4c) {
                    j = -((y4c) eVar).a;
                } else {
                    j = 0;
                }
            }
            vbb.h(j, canvas, this.a, b92Var);
            return;
        }
        super.onDraw(canvas);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.J && getImageReceiver().E()) {
            accessibilityNodeInfo.setText(ue6.M0(2131754793, null));
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, ue6.M0(2131747534, null)));
            return;
        }
        accessibilityNodeInfo.setVisibleToUser(false);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.L.b && this.H.a(this, motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }
}
