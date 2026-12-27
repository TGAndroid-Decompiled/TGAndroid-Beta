package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import org.telegram.ui.ActionBar.e;
public final class sb2 extends vg0 {
    public final rb2 K;
    public final e L;
    public final boolean M;
    public final krd N;
    public final wb2 O;

    public sb2(wb2 wb2Var, Context context, e eVar, boolean z, krd krdVar) {
        super(context);
        this.O = wb2Var;
        this.L = eVar;
        this.M = z;
        this.N = krdVar;
        this.K = new rb2(this);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        long j;
        wb2 wb2Var = this.O;
        if (wb2Var.b && this.e == null) {
            rb2 rb2Var = this.K;
            rb2Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            rb2Var.a = true;
            rb2Var.v = true;
            rb2Var.J = this.N;
            Integer num = wb2Var.c;
            if (num != null) {
                rb2Var.z = num.intValue();
            }
            rx1 rx1Var = wb2Var.K;
            if (rx1Var != null) {
                j = rx1Var.a();
            } else {
                e eVar = this.L;
                if (eVar instanceof u3e) {
                    j = -((u3e) eVar).a;
                } else {
                    j = 0;
                }
            }
            dqb.h(j, canvas, this.a, rb2Var);
            return;
        }
        super.onDraw(canvas);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.M && getImageReceiver().D()) {
            accessibilityNodeInfo.setText(qo6.M0(2131754793, null));
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, qo6.M0(2131747382, null)));
            return;
        }
        accessibilityNodeInfo.setVisibleToUser(false);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.O.b && this.K.a(this, motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }
}
