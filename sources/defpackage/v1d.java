package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class v1d extends AnimatorListenerAdapter {
    public final yd2 a;
    public final gb7 b;
    public final w1d c;

    public v1d(w1d w1dVar, yd2 yd2Var, gb7 gb7Var) {
        this.c = w1dVar;
        this.a = yd2Var;
        this.b = gb7Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        this.a.setEnterTransitionInProgress(false);
        gb7 gb7Var = this.b;
        ArrayList arrayList = gb7Var.a;
        w1d w1dVar = this.c;
        arrayList.remove(w1dVar);
        gb7Var.a();
        gb7Var.c.invalidate();
        ChatActivityEnterView.RecordCircle recordCircle = w1dVar.g;
        if (recordCircle != null) {
            recordCircle.O = false;
        }
    }
}
