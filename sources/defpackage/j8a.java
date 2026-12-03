package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.ArrayList;
public final class j8a extends AnimatorListenerAdapter {
    public final byte a;
    public final ArrayList b;
    public final k8a c;

    public j8a(k8a k8aVar, ArrayList arrayList, byte b) {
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
                k8aVar.h.clear();
                k8aVar.b = null;
                k8aVar.c = false;
                ((l8a) k8aVar.n).b.setAllowDrawCursor(true);
                return;
            default:
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    k8aVar.removeView((View) arrayList.get(i2));
                }
                k8aVar.h.clear();
                k8aVar.b = null;
                k8aVar.c = false;
                ((l8a) k8aVar.n).b.setAllowDrawCursor(true);
                return;
        }
    }
}
