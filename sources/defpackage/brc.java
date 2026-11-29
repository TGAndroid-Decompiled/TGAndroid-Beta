package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class brc extends AnimatorListenerAdapter {
    public final bd2 a;
    public final n22 b;
    public final crc c;

    public brc(crc crcVar, bd2 bd2Var, n22 n22Var) {
        this.c = crcVar;
        this.a = bd2Var;
        this.b = n22Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        this.a.setEnterTransitionInProgress(false);
        n22 n22Var = this.b;
        crc crcVar = this.c;
        ((ArrayList) n22Var.c).remove(crcVar);
        n22Var.a();
        ((ViewGroup) n22Var.d).invalidate();
        ChatActivityEnterView.RecordCircle recordCircle = crcVar.g;
        if (recordCircle != null) {
            recordCircle.O = false;
        }
    }
}
