package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
public final class loc extends AnimatorListenerAdapter {
    public final byte a;
    public final woc b;

    public loc(woc wocVar, byte b) {
        this.a = b;
        this.b = wocVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        woc wocVar = this.b;
        switch (b) {
            case 0:
                View[] viewArr = wocVar.e;
                View[] viewArr2 = wocVar.e;
                if (viewArr[1] != null) {
                    wocVar.F();
                    wocVar.h.put(wocVar.f[1], viewArr2[1]);
                    wocVar.removeView(viewArr2[1]);
                    wocVar.E(viewArr2[0], 0.0f);
                    viewArr2[1] = null;
                }
                wocVar.T = null;
                wocVar.w(true);
                moc mocVar = wocVar.N;
                if (mocVar != null) {
                    mocVar.w.invalidate();
                    wocVar.N.w.m1();
                    wocVar.N.invalidate();
                }
                wocVar.t();
                wocVar.K.e();
                return;
            case 1:
                wocVar.x = null;
                View[] viewArr3 = wocVar.e;
                if (viewArr3[1] != null) {
                    if (!wocVar.G) {
                        wocVar.F();
                    }
                    wocVar.h.put(wocVar.f[1], viewArr3[1]);
                    wocVar.removeView(viewArr3[1]);
                    viewArr3[1].setVisibility(8);
                    viewArr3[1] = null;
                }
                wocVar.y = false;
                wocVar.J = false;
                moc mocVar2 = wocVar.N;
                if (mocVar2 != null) {
                    mocVar2.setEnabled(true);
                }
                wocVar.w(false);
                wocVar.t();
                wocVar.K.e();
                return;
            case 2:
                wocVar.x = null;
                View[] viewArr4 = wocVar.e;
                View view = viewArr4[1];
                if (view != null) {
                    wocVar.removeView(view);
                    viewArr4[1] = null;
                }
                wocVar.y = false;
                moc mocVar3 = wocVar.N;
                if (mocVar3 != null) {
                    mocVar3.setEnabled(true);
                    moc mocVar4 = wocVar.N;
                    mocVar4.K = false;
                    mocVar4.a = 1.0f;
                    mocVar4.w.m1();
                    wocVar.N.invalidate();
                    return;
                }
                return;
            default:
                wocVar.x = null;
                View[] viewArr5 = wocVar.e;
                if (viewArr5[1] != null) {
                    if (!wocVar.G) {
                        wocVar.F();
                    }
                    wocVar.h.put(wocVar.f[1], viewArr5[1]);
                    wocVar.removeView(viewArr5[1]);
                    viewArr5[1].setVisibility(8);
                    viewArr5[1] = null;
                }
                wocVar.y = false;
                wocVar.J = false;
                moc mocVar5 = wocVar.N;
                if (mocVar5 != null) {
                    mocVar5.setEnabled(true);
                }
                wocVar.w(false);
                wocVar.t();
                wocVar.K.e();
                return;
        }
    }
}
