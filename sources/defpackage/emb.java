package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class emb extends AnimatorListenerAdapter {
    public final byte a;
    public final gmb b;

    public emb(gmb gmbVar, byte b) {
        this.a = b;
        this.b = gmbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        gmb gmbVar = this.b;
        switch (b) {
            case 0:
                smb smbVar = gmbVar.j0;
                smbVar.Y = 0.0f;
                smbVar.V();
                return;
            default:
                smb smbVar2 = gmbVar.j0;
                smbVar2.X = 0.0f;
                smbVar2.a0 = 0.0f;
                smbVar2.V();
                return;
        }
    }
}
