package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class reb extends AnimatorListenerAdapter {
    public final byte a;
    public final teb b;

    public reb(teb tebVar, byte b) {
        this.a = b;
        this.b = tebVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        teb tebVar = this.b;
        switch (b) {
            case 0:
                efb efbVar = tebVar.m0;
                efbVar.b0 = 0.0f;
                efbVar.V();
                return;
            default:
                efb efbVar2 = tebVar.m0;
                efbVar2.a0 = 0.0f;
                efbVar2.d0 = 0.0f;
                efbVar2.V();
                return;
        }
    }
}
