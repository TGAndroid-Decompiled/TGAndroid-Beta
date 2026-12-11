package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.ArrayList;
public final class aib extends AnimatorListenerAdapter {
    public final byte a;
    public final ArrayList b;
    public final raa c;

    public aib(raa raaVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = raaVar;
        this.b = arrayList;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        raa raaVar = this.c;
        ArrayList arrayList = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    raaVar.removeView((View) arrayList.get(i));
                }
                raaVar.getClass();
                bib bibVar = (bib) raaVar.n;
                raaVar.h.clear();
                raaVar.b = null;
                raaVar.c = false;
                bibVar.b.setAllowDrawCursor(true);
                qhb qhbVar = bibVar.h;
                if (qhbVar != null) {
                    qhbVar.run();
                }
                if (bibVar.M) {
                    bibVar.fullScroll(130);
                    bibVar.M = false;
                    return;
                }
                return;
            default:
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    raaVar.removeView((View) arrayList.get(i2));
                }
                ArrayList arrayList2 = raaVar.h;
                bib bibVar2 = (bib) raaVar.n;
                arrayList2.clear();
                raaVar.b = null;
                raaVar.c = false;
                bibVar2.b.setAllowDrawCursor(true);
                qhb qhbVar2 = bibVar2.h;
                if (qhbVar2 != null) {
                    qhbVar2.run();
                }
                if (bibVar2.M) {
                    bibVar2.fullScroll(130);
                    bibVar2.M = false;
                    return;
                }
                return;
        }
    }
}
