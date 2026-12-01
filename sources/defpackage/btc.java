package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class btc extends AnimatorListenerAdapter {
    public final yc2 a;
    public final a77 b;
    public final ctc c;

    public btc(ctc ctcVar, yc2 yc2Var, a77 a77Var) {
        this.c = ctcVar;
        this.a = yc2Var;
        this.b = a77Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        this.a.setEnterTransitionInProgress(false);
        a77 a77Var = this.b;
        ArrayList arrayList = a77Var.a;
        ctc ctcVar = this.c;
        arrayList.remove(ctcVar);
        a77Var.a();
        a77Var.c.invalidate();
        ChatActivityEnterView.RecordCircle recordCircle = ctcVar.g;
        if (recordCircle != null) {
            recordCircle.O = false;
        }
    }
}
