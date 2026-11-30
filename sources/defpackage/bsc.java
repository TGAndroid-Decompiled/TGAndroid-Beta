package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class bsc extends AnimatorListenerAdapter {
    public final fc2 a;
    public final r12 b;
    public final csc c;

    public bsc(csc cscVar, fc2 fc2Var, r12 r12Var) {
        this.c = cscVar;
        this.a = fc2Var;
        this.b = r12Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        this.a.setEnterTransitionInProgress(false);
        r12 r12Var = this.b;
        csc cscVar = this.c;
        ((ArrayList) r12Var.c).remove(cscVar);
        r12Var.a();
        ((ViewGroup) r12Var.d).invalidate();
        ChatActivityEnterView.RecordCircle recordCircle = cscVar.g;
        if (recordCircle != null) {
            recordCircle.O = false;
        }
    }
}
