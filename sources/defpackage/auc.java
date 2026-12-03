package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class auc extends AnimatorListenerAdapter {
    public final ld2 a;
    public final t77 b;
    public final buc c;

    public auc(buc bucVar, ld2 ld2Var, t77 t77Var) {
        this.c = bucVar;
        this.a = ld2Var;
        this.b = t77Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        this.a.setEnterTransitionInProgress(false);
        t77 t77Var = this.b;
        ArrayList arrayList = t77Var.a;
        buc bucVar = this.c;
        arrayList.remove(bucVar);
        t77Var.a();
        t77Var.c.invalidate();
        ChatActivityEnterView.RecordCircle recordCircle = bucVar.g;
        if (recordCircle != null) {
            recordCircle.O = false;
        }
    }
}
