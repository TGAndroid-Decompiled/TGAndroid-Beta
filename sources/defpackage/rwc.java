package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class rwc extends AnimatorListenerAdapter {
    public final vd2 a;
    public final q97 b;
    public final swc c;

    public rwc(swc swcVar, vd2 vd2Var, q97 q97Var) {
        this.c = swcVar;
        this.a = vd2Var;
        this.b = q97Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        this.a.setEnterTransitionInProgress(false);
        q97 q97Var = this.b;
        ArrayList arrayList = q97Var.a;
        swc swcVar = this.c;
        arrayList.remove(swcVar);
        q97Var.a();
        q97Var.c.invalidate();
        ChatActivityEnterView.RecordCircle recordCircle = swcVar.g;
        if (recordCircle != null) {
            recordCircle.O = false;
        }
    }
}
