package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import org.telegram.ui.ActionBar.e;
public final class s92 extends cg0 {
    public final r92 K;
    public final e L;
    public final boolean M;
    public final ule N;
    public final v92 O;

    public s92(v92 v92Var, Context context, e eVar, boolean z, ule uleVar) {
        super(context);
        this.O = v92Var;
        this.L = eVar;
        this.M = z;
        this.N = uleVar;
        this.K = new r92(this);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        long j;
        v92 v92Var = this.O;
        if (v92Var.b && this.e == null) {
            r92 r92Var = this.K;
            r92Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            r92Var.a = true;
            r92Var.v = true;
            r92Var.J = this.N;
            Integer num = v92Var.c;
            if (num != null) {
                r92Var.z = num.intValue();
            }
            yv1 yv1Var = v92Var.K;
            if (yv1Var != null) {
                j = yv1Var.a();
            } else {
                e eVar = this.L;
                if (eVar instanceof xxe) {
                    j = -((xxe) eVar).a;
                } else {
                    j = 0;
                }
            }
            mgb.h(j, canvas, this.a, r92Var);
            return;
        }
        super.onDraw(canvas);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.M && getImageReceiver().D()) {
            accessibilityNodeInfo.setText(fj6.M0(2131754793, null));
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, fj6.M0(2131747349, null)));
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
