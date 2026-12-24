package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import org.telegram.ui.ActionBar.e;
public final class ac2 extends yg0 {
    public final zb2 K;
    public final e L;
    public final boolean M;
    public final h8c N;
    public final ec2 O;

    public ac2(ec2 ec2Var, Context context, e eVar, boolean z, h8c h8cVar) {
        super(context);
        this.O = ec2Var;
        this.L = eVar;
        this.M = z;
        this.N = h8cVar;
        this.K = new zb2(this);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        long j;
        ec2 ec2Var = this.O;
        if (ec2Var.b && this.e == null) {
            zb2 zb2Var = this.K;
            zb2Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            zb2Var.a = true;
            zb2Var.v = true;
            zb2Var.J = this.N;
            Integer num = ec2Var.c;
            if (num != null) {
                zb2Var.z = num.intValue();
            }
            yx1 yx1Var = ec2Var.K;
            if (yx1Var != null) {
                j = yx1Var.a();
            } else {
                e eVar = this.L;
                if (eVar instanceof qkc) {
                    j = -((qkc) eVar).a;
                } else {
                    j = 0;
                }
            }
            kqb.h(j, canvas, this.a, zb2Var);
            return;
        }
        super.onDraw(canvas);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.M && getImageReceiver().D()) {
            accessibilityNodeInfo.setText(xo6.M0(2131754793, null));
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, xo6.M0(2131747379, null)));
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
