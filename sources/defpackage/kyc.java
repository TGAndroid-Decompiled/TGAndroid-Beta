package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class kyc extends AnimatorListenerAdapter {
    public final yd2 a;
    public final ba7 b;
    public final lyc c;

    public kyc(lyc lycVar, yd2 yd2Var, ba7 ba7Var) {
        this.c = lycVar;
        this.a = yd2Var;
        this.b = ba7Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        this.a.setEnterTransitionInProgress(false);
        ba7 ba7Var = this.b;
        ArrayList arrayList = ba7Var.a;
        lyc lycVar = this.c;
        arrayList.remove(lycVar);
        ba7Var.a();
        ba7Var.c.invalidate();
        ChatActivityEnterView.RecordCircle recordCircle = lycVar.g;
        if (recordCircle != null) {
            recordCircle.O = false;
        }
    }
}
