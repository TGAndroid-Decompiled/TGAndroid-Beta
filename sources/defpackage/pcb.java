package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.ArrayList;
public final class pcb extends AnimatorListenerAdapter {
    public final byte a;
    public final ArrayList b;
    public final x6a c;

    public pcb(x6a x6aVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = x6aVar;
        this.b = arrayList;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        x6a x6aVar = this.c;
        ArrayList arrayList = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    x6aVar.removeView((View) arrayList.get(i));
                }
                x6aVar.getClass();
                qcb qcbVar = (qcb) x6aVar.n;
                x6aVar.h.clear();
                x6aVar.b = null;
                x6aVar.c = false;
                qcbVar.b.setAllowDrawCursor(true);
                ecb ecbVar = qcbVar.h;
                if (ecbVar != null) {
                    ecbVar.run();
                }
                if (qcbVar.P) {
                    qcbVar.fullScroll(130);
                    qcbVar.P = false;
                    return;
                }
                return;
            default:
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    x6aVar.removeView((View) arrayList.get(i2));
                }
                ArrayList arrayList2 = x6aVar.h;
                qcb qcbVar2 = (qcb) x6aVar.n;
                arrayList2.clear();
                x6aVar.b = null;
                x6aVar.c = false;
                qcbVar2.b.setAllowDrawCursor(true);
                ecb ecbVar2 = qcbVar2.h;
                if (ecbVar2 != null) {
                    ecbVar2.run();
                }
                if (qcbVar2.P) {
                    qcbVar2.fullScroll(130);
                    qcbVar2.P = false;
                    return;
                }
                return;
        }
    }
}
