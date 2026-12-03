package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.ArrayList;
public final class k8a extends AnimatorListenerAdapter {
    public final byte a;
    public final ArrayList b;
    public final l8a c;

    public k8a(l8a l8aVar, ArrayList arrayList, byte b) {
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
                l8aVar.h.clear();
                l8aVar.b = null;
                l8aVar.c = false;
                ((m8a) l8aVar.n).b.setAllowDrawCursor(true);
                return;
            default:
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    l8aVar.removeView((View) arrayList.get(i2));
                }
                l8aVar.h.clear();
                l8aVar.b = null;
                l8aVar.c = false;
                ((m8a) l8aVar.n).b.setAllowDrawCursor(true);
                return;
        }
    }
}
