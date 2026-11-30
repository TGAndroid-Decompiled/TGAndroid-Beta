package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.ArrayList;
public final class kcb extends AnimatorListenerAdapter {
    public final byte a;
    public final ArrayList b;
    public final l5a c;

    public kcb(l5a l5aVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = l5aVar;
        this.b = arrayList;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        l5a l5aVar = this.c;
        ArrayList arrayList = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    l5aVar.removeView((View) arrayList.get(i));
                }
                l5aVar.getClass();
                lcb lcbVar = (lcb) l5aVar.n;
                l5aVar.h.clear();
                l5aVar.b = null;
                l5aVar.c = false;
                lcbVar.b.setAllowDrawCursor(true);
                acb acbVar = lcbVar.h;
                if (acbVar != null) {
                    acbVar.run();
                }
                if (lcbVar.M) {
                    lcbVar.fullScroll(130);
                    lcbVar.M = false;
                    return;
                }
                return;
            default:
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    l5aVar.removeView((View) arrayList.get(i2));
                }
                ArrayList arrayList2 = l5aVar.h;
                lcb lcbVar2 = (lcb) l5aVar.n;
                arrayList2.clear();
                l5aVar.b = null;
                l5aVar.c = false;
                lcbVar2.b.setAllowDrawCursor(true);
                acb acbVar2 = lcbVar2.h;
                if (acbVar2 != null) {
                    acbVar2.run();
                }
                if (lcbVar2.M) {
                    lcbVar2.fullScroll(130);
                    lcbVar2.M = false;
                    return;
                }
                return;
        }
    }
}
