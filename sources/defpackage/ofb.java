package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.ArrayList;
public final class ofb extends AnimatorListenerAdapter {
    public final byte a;
    public final ArrayList b;
    public final l8a c;

    public ofb(l8a l8aVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = l8aVar;
        this.b = arrayList;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        l8a l8aVar = this.c;
        ArrayList arrayList = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    l8aVar.removeView((View) arrayList.get(i));
                }
                l8aVar.getClass();
                pfb pfbVar = (pfb) l8aVar.n;
                l8aVar.h.clear();
                l8aVar.b = null;
                l8aVar.c = false;
                pfbVar.b.setAllowDrawCursor(true);
                dfb dfbVar = pfbVar.h;
                if (dfbVar != null) {
                    dfbVar.run();
                }
                if (pfbVar.M) {
                    pfbVar.fullScroll(130);
                    pfbVar.M = false;
                    return;
                }
                return;
            default:
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    l8aVar.removeView((View) arrayList.get(i2));
                }
                ArrayList arrayList2 = l8aVar.h;
                pfb pfbVar2 = (pfb) l8aVar.n;
                arrayList2.clear();
                l8aVar.b = null;
                l8aVar.c = false;
                pfbVar2.b.setAllowDrawCursor(true);
                dfb dfbVar2 = pfbVar2.h;
                if (dfbVar2 != null) {
                    dfbVar2.run();
                }
                if (pfbVar2.M) {
                    pfbVar2.fullScroll(130);
                    pfbVar2.M = false;
                    return;
                }
                return;
        }
    }
}
