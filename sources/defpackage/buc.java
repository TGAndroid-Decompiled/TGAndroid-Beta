package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class buc extends AnimatorListenerAdapter {
    public final md2 a;
    public final v77 b;
    public final cuc c;

    public buc(cuc cucVar, md2 md2Var, v77 v77Var) {
        this.c = cucVar;
        this.a = md2Var;
        this.b = v77Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        this.a.setEnterTransitionInProgress(false);
        v77 v77Var = this.b;
        ArrayList arrayList = v77Var.a;
        cuc cucVar = this.c;
        arrayList.remove(cucVar);
        v77Var.a();
        v77Var.c.invalidate();
        ChatActivityEnterView.RecordCircle recordCircle = cucVar.g;
        if (recordCircle != null) {
            recordCircle.O = false;
        }
    }
}
