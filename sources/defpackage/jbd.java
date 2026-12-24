package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class jbd extends AnimatorListenerAdapter {
    public final eg2 a;
    public final hh7 b;
    public final kbd c;

    public jbd(kbd kbdVar, eg2 eg2Var, hh7 hh7Var) {
        this.c = kbdVar;
        this.a = eg2Var;
        this.b = hh7Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        this.a.setEnterTransitionInProgress(false);
        hh7 hh7Var = this.b;
        ArrayList arrayList = hh7Var.a;
        kbd kbdVar = this.c;
        arrayList.remove(kbdVar);
        hh7Var.a();
        hh7Var.c.invalidate();
        ChatActivityEnterView.RecordCircle recordCircle = kbdVar.g;
        if (recordCircle != null) {
            recordCircle.R = false;
        }
    }
}
