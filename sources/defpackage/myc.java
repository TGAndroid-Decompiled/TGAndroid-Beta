package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class myc extends AnimatorListenerAdapter {
    public final yd2 a;
    public final ca7 b;
    public final nyc c;

    public myc(nyc nycVar, yd2 yd2Var, ca7 ca7Var) {
        this.c = nycVar;
        this.a = yd2Var;
        this.b = ca7Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        this.a.setEnterTransitionInProgress(false);
        ca7 ca7Var = this.b;
        ArrayList arrayList = ca7Var.a;
        nyc nycVar = this.c;
        arrayList.remove(nycVar);
        ca7Var.a();
        ca7Var.c.invalidate();
        ChatActivityEnterView.RecordCircle recordCircle = nycVar.g;
        if (recordCircle != null) {
            recordCircle.O = false;
        }
    }
}
