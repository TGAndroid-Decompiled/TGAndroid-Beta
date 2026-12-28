package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import org.telegram.ui.ActionBar.e;
public final class r92 extends cg0 {
    public final q92 K;
    public final e L;
    public final boolean M;
    public final wie N;
    public final u92 O;

    public r92(u92 u92Var, Context context, e eVar, boolean z, wie wieVar) {
        super(context);
        this.O = u92Var;
        this.L = eVar;
        this.M = z;
        this.N = wieVar;
        this.K = new q92(this);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        long j;
        u92 u92Var = this.O;
        if (u92Var.b && this.e == null) {
            q92 q92Var = this.K;
            q92Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            q92Var.a = true;
            q92Var.v = true;
            q92Var.J = this.N;
            Integer num = u92Var.c;
            if (num != null) {
                q92Var.z = num.intValue();
            }
            yv1 yv1Var = u92Var.K;
            if (yv1Var != null) {
                j = yv1Var.a();
            } else {
                e eVar = this.L;
                if (eVar instanceof uue) {
                    j = -((uue) eVar).a;
                } else {
                    j = 0;
                }
            }
            teb.h(j, canvas, this.a, q92Var);
            return;
        }
        super.onDraw(canvas);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.M && getImageReceiver().D()) {
            accessibilityNodeInfo.setText(ki6.M0(2131754793, null));
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, ki6.M0(2131747382, null)));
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
