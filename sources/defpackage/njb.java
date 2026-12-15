package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.ArrayList;
public final class njb extends AnimatorListenerAdapter {
    public final byte a;
    public final ArrayList b;
    public final vba c;

    public njb(vba vbaVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = vbaVar;
        this.b = arrayList;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        vba vbaVar = this.c;
        ArrayList arrayList = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    vbaVar.removeView((View) arrayList.get(i));
                }
                vbaVar.getClass();
                ojb ojbVar = (ojb) vbaVar.n;
                vbaVar.h.clear();
                vbaVar.b = null;
                vbaVar.c = false;
                ojbVar.b.setAllowDrawCursor(true);
                cjb cjbVar = ojbVar.h;
                if (cjbVar != null) {
                    cjbVar.run();
                }
                if (ojbVar.M) {
                    ojbVar.fullScroll(130);
                    ojbVar.M = false;
                    return;
                }
                return;
            default:
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    vbaVar.removeView((View) arrayList.get(i2));
                }
                ArrayList arrayList2 = vbaVar.h;
                ojb ojbVar2 = (ojb) vbaVar.n;
                arrayList2.clear();
                vbaVar.b = null;
                vbaVar.c = false;
                ojbVar2.b.setAllowDrawCursor(true);
                cjb cjbVar2 = ojbVar2.h;
                if (cjbVar2 != null) {
                    cjbVar2.run();
                }
                if (ojbVar2.M) {
                    ojbVar2.fullScroll(130);
                    ojbVar2.M = false;
                    return;
                }
                return;
        }
    }
}
