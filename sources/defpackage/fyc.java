package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;
public final class fyc extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public fyc(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int i;
        byte b = this.a;
        int i2 = 4;
        Object obj = this.b;
        switch (b) {
            case 0:
                jyc jycVar = (jyc) obj;
                jycVar.n = null;
                ewc ewcVar = jycVar.d;
                if (jycVar.x) {
                    i = 4;
                } else {
                    i = 0;
                }
                ewcVar.setVisibility(i);
                TextView textView = jycVar.f;
                if (jycVar.y) {
                    i2 = 0;
                }
                textView.setVisibility(i2);
                return;
            case 1:
                ((w2d) obj).f0 = null;
                return;
            case 2:
                ((x3d) ((su) obj).b).c.setVisibility(4);
                return;
            default:
                ((g8d) obj).L = null;
                return;
        }
    }
}
