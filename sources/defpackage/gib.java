package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.ArrayList;
public final class gib extends AnimatorListenerAdapter {
    public final byte a;
    public final ArrayList b;
    public final yaa c;

    public gib(yaa yaaVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = yaaVar;
        this.b = arrayList;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        yaa yaaVar = this.c;
        ArrayList arrayList = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    yaaVar.removeView((View) arrayList.get(i));
                }
                yaaVar.getClass();
                hib hibVar = (hib) yaaVar.n;
                yaaVar.h.clear();
                yaaVar.b = null;
                yaaVar.c = false;
                hibVar.b.setAllowDrawCursor(true);
                vhb vhbVar = hibVar.h;
                if (vhbVar != null) {
                    vhbVar.run();
                }
                if (hibVar.M) {
                    hibVar.fullScroll(130);
                    hibVar.M = false;
                    return;
                }
                return;
            default:
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    yaaVar.removeView((View) arrayList.get(i2));
                }
                ArrayList arrayList2 = yaaVar.h;
                hib hibVar2 = (hib) yaaVar.n;
                arrayList2.clear();
                yaaVar.b = null;
                yaaVar.c = false;
                hibVar2.b.setAllowDrawCursor(true);
                vhb vhbVar2 = hibVar2.h;
                if (vhbVar2 != null) {
                    vhbVar2.run();
                }
                if (hibVar2.M) {
                    hibVar2.fullScroll(130);
                    hibVar2.M = false;
                    return;
                }
                return;
        }
    }
}
