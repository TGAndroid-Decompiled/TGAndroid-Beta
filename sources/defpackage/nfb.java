package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.ArrayList;
public final class nfb extends AnimatorListenerAdapter {
    public final byte a;
    public final ArrayList b;
    public final k8a c;

    public nfb(k8a k8aVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = k8aVar;
        this.b = arrayList;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        k8a k8aVar = this.c;
        ArrayList arrayList = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    k8aVar.removeView((View) arrayList.get(i));
                }
                k8aVar.getClass();
                ofb ofbVar = (ofb) k8aVar.n;
                k8aVar.h.clear();
                k8aVar.b = null;
                k8aVar.c = false;
                ofbVar.b.setAllowDrawCursor(true);
                cfb cfbVar = ofbVar.h;
                if (cfbVar != null) {
                    cfbVar.run();
                }
                if (ofbVar.M) {
                    ofbVar.fullScroll(130);
                    ofbVar.M = false;
                    return;
                }
                return;
            default:
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    k8aVar.removeView((View) arrayList.get(i2));
                }
                ArrayList arrayList2 = k8aVar.h;
                ofb ofbVar2 = (ofb) k8aVar.n;
                arrayList2.clear();
                k8aVar.b = null;
                k8aVar.c = false;
                ofbVar2.b.setAllowDrawCursor(true);
                cfb cfbVar2 = ofbVar2.h;
                if (cfbVar2 != null) {
                    cfbVar2.run();
                }
                if (ofbVar2.M) {
                    ofbVar2.fullScroll(130);
                    ofbVar2.M = false;
                    return;
                }
                return;
        }
    }
}
