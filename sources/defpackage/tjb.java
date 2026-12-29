package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.ArrayList;
public final class tjb extends AnimatorListenerAdapter {
    public final byte a;
    public final ArrayList b;
    public final xca c;

    public tjb(xca xcaVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = xcaVar;
        this.b = arrayList;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        xca xcaVar = this.c;
        ArrayList arrayList = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    xcaVar.removeView((View) arrayList.get(i));
                }
                xcaVar.getClass();
                ujb ujbVar = (ujb) xcaVar.n;
                xcaVar.h.clear();
                xcaVar.b = null;
                xcaVar.c = false;
                ujbVar.b.setAllowDrawCursor(true);
                jjb jjbVar = ujbVar.h;
                if (jjbVar != null) {
                    jjbVar.run();
                }
                if (ujbVar.P) {
                    ujbVar.fullScroll(130);
                    ujbVar.P = false;
                    return;
                }
                return;
            default:
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    xcaVar.removeView((View) arrayList.get(i2));
                }
                ArrayList arrayList2 = xcaVar.h;
                ujb ujbVar2 = (ujb) xcaVar.n;
                arrayList2.clear();
                xcaVar.b = null;
                xcaVar.c = false;
                ujbVar2.b.setAllowDrawCursor(true);
                jjb jjbVar2 = ujbVar2.h;
                if (jjbVar2 != null) {
                    jjbVar2.run();
                }
                if (ujbVar2.P) {
                    ujbVar2.fullScroll(130);
                    ujbVar2.P = false;
                    return;
                }
                return;
        }
    }
}
