package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.ArrayList;
public final class khb extends AnimatorListenerAdapter {
    public final byte a;
    public final ArrayList b;
    public final daa c;

    public khb(daa daaVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = daaVar;
        this.b = arrayList;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        daa daaVar = this.c;
        ArrayList arrayList = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    daaVar.removeView((View) arrayList.get(i));
                }
                daaVar.getClass();
                lhb lhbVar = (lhb) daaVar.n;
                daaVar.h.clear();
                daaVar.b = null;
                daaVar.c = false;
                lhbVar.b.setAllowDrawCursor(true);
                ahb ahbVar = lhbVar.h;
                if (ahbVar != null) {
                    ahbVar.run();
                }
                if (lhbVar.M) {
                    lhbVar.fullScroll(130);
                    lhbVar.M = false;
                    return;
                }
                return;
            default:
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    daaVar.removeView((View) arrayList.get(i2));
                }
                ArrayList arrayList2 = daaVar.h;
                lhb lhbVar2 = (lhb) daaVar.n;
                arrayList2.clear();
                daaVar.b = null;
                daaVar.c = false;
                lhbVar2.b.setAllowDrawCursor(true);
                ahb ahbVar2 = lhbVar2.h;
                if (ahbVar2 != null) {
                    ahbVar2.run();
                }
                if (lhbVar2.M) {
                    lhbVar2.fullScroll(130);
                    lhbVar2.M = false;
                    return;
                }
                return;
        }
    }
}
