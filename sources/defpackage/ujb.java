package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.ArrayList;
public final class ujb extends AnimatorListenerAdapter {
    public final byte a;
    public final ArrayList b;
    public final yba c;

    public ujb(yba ybaVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = ybaVar;
        this.b = arrayList;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        yba ybaVar = this.c;
        ArrayList arrayList = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    ybaVar.removeView((View) arrayList.get(i));
                }
                ybaVar.getClass();
                vjb vjbVar = (vjb) ybaVar.n;
                ybaVar.h.clear();
                ybaVar.b = null;
                ybaVar.c = false;
                vjbVar.b.setAllowDrawCursor(true);
                jjb jjbVar = vjbVar.h;
                if (jjbVar != null) {
                    jjbVar.run();
                }
                if (vjbVar.M) {
                    vjbVar.fullScroll(130);
                    vjbVar.M = false;
                    return;
                }
                return;
            default:
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ybaVar.removeView((View) arrayList.get(i2));
                }
                ArrayList arrayList2 = ybaVar.h;
                vjb vjbVar2 = (vjb) ybaVar.n;
                arrayList2.clear();
                ybaVar.b = null;
                ybaVar.c = false;
                vjbVar2.b.setAllowDrawCursor(true);
                jjb jjbVar2 = vjbVar2.h;
                if (jjbVar2 != null) {
                    jjbVar2.run();
                }
                if (vjbVar2.M) {
                    vjbVar2.fullScroll(130);
                    vjbVar2.M = false;
                    return;
                }
                return;
        }
    }
}
