package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class etc extends AnimatorListenerAdapter {
    public final yc2 a;
    public final b77 b;
    public final ftc c;

    public etc(ftc ftcVar, yc2 yc2Var, b77 b77Var) {
        this.c = ftcVar;
        this.a = yc2Var;
        this.b = b77Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        this.a.setEnterTransitionInProgress(false);
        b77 b77Var = this.b;
        ArrayList arrayList = b77Var.a;
        ftc ftcVar = this.c;
        arrayList.remove(ftcVar);
        b77Var.a();
        b77Var.c.invalidate();
        ChatActivityEnterView.RecordCircle recordCircle = ftcVar.g;
        if (recordCircle != null) {
            recordCircle.O = false;
        }
    }
}
