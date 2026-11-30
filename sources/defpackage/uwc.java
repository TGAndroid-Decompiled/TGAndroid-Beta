package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;
public final class uwc extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public uwc(Object obj, byte b) {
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
                ywc ywcVar = (ywc) obj;
                ywcVar.n = null;
                uuc uucVar = ywcVar.d;
                if (ywcVar.x) {
                    i = 4;
                } else {
                    i = 0;
                }
                uucVar.setVisibility(i);
                TextView textView = ywcVar.f;
                if (ywcVar.y) {
                    i2 = 0;
                }
                textView.setVisibility(i2);
                return;
            case 1:
                ((e1d) obj).f0 = null;
                return;
            case 2:
                ((g2d) ((su) obj).b).c.setVisibility(4);
                return;
            default:
                ((o6d) obj).L = null;
                return;
        }
    }
}
