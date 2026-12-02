package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class buc extends AnimatorListenerAdapter {
    public final ld2 a;
    public final u77 b;
    public final cuc c;

    public buc(cuc cucVar, ld2 ld2Var, u77 u77Var) {
        this.c = cucVar;
        this.a = ld2Var;
        this.b = u77Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        this.a.setEnterTransitionInProgress(false);
        u77 u77Var = this.b;
        ArrayList arrayList = u77Var.a;
        cuc cucVar = this.c;
        arrayList.remove(cucVar);
        u77Var.a();
        u77Var.c.invalidate();
        ChatActivityEnterView.RecordCircle recordCircle = cucVar.g;
        if (recordCircle != null) {
            recordCircle.O = false;
        }
    }
}
