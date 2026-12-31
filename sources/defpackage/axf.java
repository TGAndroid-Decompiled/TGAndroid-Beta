package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class axf extends AnimatorListenerAdapter {
    public final hc2 a;
    public final e77 b;
    public final bxf c;

    public axf(bxf bxfVar, hc2 hc2Var, e77 e77Var) {
        this.c = bxfVar;
        this.a = hc2Var;
        this.b = e77Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        this.a.setEnterTransitionInProgress(false);
        e77 e77Var = this.b;
        bxf bxfVar = this.c;
        ((ArrayList) e77Var.b).remove(bxfVar);
        e77Var.a();
        ((ViewGroup) e77Var.d).invalidate();
        ChatActivityEnterView.RecordCircle recordCircle = bxfVar.g;
        if (recordCircle != null) {
            recordCircle.R = false;
        }
    }
}
