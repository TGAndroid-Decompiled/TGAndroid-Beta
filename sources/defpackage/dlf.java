package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class dlf extends AnimatorListenerAdapter {
    public final od2 a;
    public final z97 b;
    public final elf c;

    public dlf(elf elfVar, od2 od2Var, z97 z97Var) {
        this.c = elfVar;
        this.a = od2Var;
        this.b = z97Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        this.a.setEnterTransitionInProgress(false);
        z97 z97Var = this.b;
        elf elfVar = this.c;
        ((ArrayList) z97Var.c).remove(elfVar);
        z97Var.a();
        ((ViewGroup) z97Var.d).invalidate();
        ChatActivityEnterView.RecordCircle recordCircle = elfVar.g;
        if (recordCircle != null) {
            recordCircle.R = false;
        }
    }
}
