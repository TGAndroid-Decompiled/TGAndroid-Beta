package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import org.telegram.ui.ActionBar.e;
public final class i82 extends de0 {
    public final h82 H;
    public final e I;
    public final boolean J;
    public final trb K;
    public final m82 L;

    public i82(m82 m82Var, Context context, e eVar, boolean z, trb trbVar) {
        super(context);
        this.L = m82Var;
        this.I = eVar;
        this.J = z;
        this.K = trbVar;
        this.H = new h82(this);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        long j;
        m82 m82Var = this.L;
        if (m82Var.b && this.e == null) {
            h82 h82Var = this.H;
            h82Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            h82Var.a = true;
            h82Var.v = true;
            h82Var.J = this.K;
            Integer num = m82Var.c;
            if (num != null) {
                h82Var.z = num.intValue();
            }
            cv1 cv1Var = m82Var.H;
            if (cv1Var != null) {
                j = cv1Var.a();
            } else {
                e eVar = this.I;
                if (eVar instanceof r3c) {
                    j = -((r3c) eVar).a;
                } else {
                    j = 0;
                }
            }
            pab.h(j, canvas, this.a, h82Var);
            return;
        }
        super.onDraw(canvas);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.J && getImageReceiver().E()) {
            accessibilityNodeInfo.setText(xd6.M0(2131754793, null));
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, xd6.M0(2131747536, null)));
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
