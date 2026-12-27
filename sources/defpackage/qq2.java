package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.ColorPicker$RadioButton;
import org.telegram.ui.Components.q;
public final class qq2 extends AnimatorListenerAdapter {
    public final byte a;
    public final q b;

    public qq2(q qVar, byte b) {
        this.a = b;
        this.b = qVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        q qVar = this.b;
        switch (b) {
            case 0:
                if (qVar.O == qVar.P) {
                    qVar.K.setVisibility(4);
                }
                qVar.H = null;
                return;
            default:
                ColorPicker$RadioButton[] colorPicker$RadioButtonArr = qVar.w;
                if (qVar.O == 1) {
                    qVar.J.setVisibility(4);
                }
                for (int i = 0; i < colorPicker$RadioButtonArr.length; i++) {
                    if (colorPicker$RadioButtonArr[i].getTag(2131296463) == null) {
                        colorPicker$RadioButtonArr[i].setVisibility(4);
                    }
                }
                qVar.H = null;
                return;
        }
    }
}
