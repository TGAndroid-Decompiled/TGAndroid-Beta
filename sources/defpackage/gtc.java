package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class gtc extends AnimatorListenerAdapter {
    public final yc2 a;
    public final a77 b;
    public final htc c;

    public gtc(htc htcVar, yc2 yc2Var, a77 a77Var) {
        this.c = htcVar;
        this.a = yc2Var;
        this.b = a77Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        this.a.setEnterTransitionInProgress(false);
        a77 a77Var = this.b;
        ArrayList arrayList = a77Var.a;
        htc htcVar = this.c;
        arrayList.remove(htcVar);
        a77Var.a();
        a77Var.c.invalidate();
        ChatActivityEnterView.RecordCircle recordCircle = htcVar.g;
        if (recordCircle != null) {
            recordCircle.O = false;
        }
    }
}
