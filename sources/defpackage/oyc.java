package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class oyc extends AnimatorListenerAdapter {
    public final yd2 a;
    public final fa7 b;
    public final pyc c;

    public oyc(pyc pycVar, yd2 yd2Var, fa7 fa7Var) {
        this.c = pycVar;
        this.a = yd2Var;
        this.b = fa7Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        this.a.setEnterTransitionInProgress(false);
        fa7 fa7Var = this.b;
        ArrayList arrayList = fa7Var.a;
        pyc pycVar = this.c;
        arrayList.remove(pycVar);
        fa7Var.a();
        fa7Var.c.invalidate();
        ChatActivityEnterView.RecordCircle recordCircle = pycVar.g;
        if (recordCircle != null) {
            recordCircle.O = false;
        }
    }
}
