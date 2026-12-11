package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class iwc extends AnimatorListenerAdapter {
    public final td2 a;
    public final d97 b;
    public final jwc c;

    public iwc(jwc jwcVar, td2 td2Var, d97 d97Var) {
        this.c = jwcVar;
        this.a = td2Var;
        this.b = d97Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        this.a.setEnterTransitionInProgress(false);
        d97 d97Var = this.b;
        ArrayList arrayList = d97Var.a;
        jwc jwcVar = this.c;
        arrayList.remove(jwcVar);
        d97Var.a();
        d97Var.c.invalidate();
        ChatActivityEnterView.RecordCircle recordCircle = jwcVar.g;
        if (recordCircle != null) {
            recordCircle.O = false;
        }
    }
}
