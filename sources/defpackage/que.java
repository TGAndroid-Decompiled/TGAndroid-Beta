package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class que extends AnimatorListenerAdapter {
    public final wf2 a;
    public final xg7 b;
    public final rue c;

    public que(rue rueVar, wf2 wf2Var, xg7 xg7Var) {
        this.c = rueVar;
        this.a = wf2Var;
        this.b = xg7Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        this.a.setEnterTransitionInProgress(false);
        xg7 xg7Var = this.b;
        ArrayList arrayList = xg7Var.a;
        rue rueVar = this.c;
        arrayList.remove(rueVar);
        xg7Var.a();
        xg7Var.c.invalidate();
        ChatActivityEnterView.RecordCircle recordCircle = rueVar.g;
        if (recordCircle != null) {
            recordCircle.R = false;
        }
    }
}
