package defpackage;

import android.animation.ValueAnimator;
public final class dmb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final gmb b;

    public dmb(gmb gmbVar, byte b) {
        this.a = b;
        this.b = gmbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        gmb gmbVar = this.b;
        switch (b) {
            case 0:
                smb smbVar = gmbVar.j0;
                smbVar.Y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                smbVar.V();
                return;
            default:
                smb smbVar2 = gmbVar.j0;
                smbVar2.X = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                smbVar2.V();
                return;
        }
    }
}
