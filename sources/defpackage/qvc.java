package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class qvc extends AnimatorListenerAdapter {
    public final ld2 a;
    public final f87 b;
    public final rvc c;

    public qvc(rvc rvcVar, ld2 ld2Var, f87 f87Var) {
        this.c = rvcVar;
        this.a = ld2Var;
        this.b = f87Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        this.a.setEnterTransitionInProgress(false);
        f87 f87Var = this.b;
        ArrayList arrayList = f87Var.a;
        rvc rvcVar = this.c;
        arrayList.remove(rvcVar);
        f87Var.a();
        f87Var.c.invalidate();
        ChatActivityEnterView.RecordCircle recordCircle = rvcVar.g;
        if (recordCircle != null) {
            recordCircle.O = false;
        }
    }
}
