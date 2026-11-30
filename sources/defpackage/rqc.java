package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class rqc extends AnimatorListenerAdapter {
    public final ec2 a;
    public final r12 b;
    public final sqc c;

    public rqc(sqc sqcVar, ec2 ec2Var, r12 r12Var) {
        this.c = sqcVar;
        this.a = ec2Var;
        this.b = r12Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        this.a.setEnterTransitionInProgress(false);
        r12 r12Var = this.b;
        sqc sqcVar = this.c;
        ((ArrayList) r12Var.c).remove(sqcVar);
        r12Var.a();
        ((ViewGroup) r12Var.d).invalidate();
        ChatActivityEnterView.RecordCircle recordCircle = sqcVar.g;
        if (recordCircle != null) {
            recordCircle.O = false;
        }
    }
}
