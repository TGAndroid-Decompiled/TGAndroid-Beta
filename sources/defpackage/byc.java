package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class byc extends AnimatorListenerAdapter {
    public final yd2 a;
    public final y97 b;
    public final cyc c;

    public byc(cyc cycVar, yd2 yd2Var, y97 y97Var) {
        this.c = cycVar;
        this.a = yd2Var;
        this.b = y97Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        this.a.setEnterTransitionInProgress(false);
        y97 y97Var = this.b;
        ArrayList arrayList = y97Var.a;
        cyc cycVar = this.c;
        arrayList.remove(cycVar);
        y97Var.a();
        y97Var.c.invalidate();
        ChatActivityEnterView.RecordCircle recordCircle = cycVar.g;
        if (recordCircle != null) {
            recordCircle.O = false;
        }
    }
}
