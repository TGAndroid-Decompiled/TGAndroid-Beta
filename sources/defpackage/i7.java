package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.ArrayList;
public final class i7 extends AnimatorListenerAdapter {
    public final byte a;
    public final ArrayList b;
    public final t7 c;

    public i7(t7 t7Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = t7Var;
        this.b = arrayList;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        int i = 0;
        t7 t7Var = this.c;
        ArrayList arrayList = this.b;
        switch (b) {
            case 0:
                t7Var.J.setAlpha(0.0f);
                while (i < arrayList.size()) {
                    ((View) arrayList.get(i)).setAlpha(1.0f);
                    i++;
                }
                t7Var.J.setVisibility(8);
                return;
            default:
                t7Var.J.setAlpha(1.0f);
                while (i < arrayList.size()) {
                    ((View) arrayList.get(i)).setAlpha(0.0f);
                    i++;
                }
                return;
        }
    }
}
