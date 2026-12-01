package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.ArrayList;
public final class u7a extends AnimatorListenerAdapter {
    public final byte a;
    public final ArrayList b;
    public final v7a c;

    public u7a(v7a v7aVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = v7aVar;
        this.b = arrayList;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        v7a v7aVar = this.c;
        ArrayList arrayList = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    v7aVar.removeView((View) arrayList.get(i));
                }
                v7aVar.getClass();
                v7aVar.h.clear();
                v7aVar.b = null;
                v7aVar.c = false;
                ((w7a) v7aVar.n).b.setAllowDrawCursor(true);
                return;
            default:
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    v7aVar.removeView((View) arrayList.get(i2));
                }
                v7aVar.h.clear();
                v7aVar.b = null;
                v7aVar.c = false;
                ((w7a) v7aVar.n).b.setAllowDrawCursor(true);
                return;
        }
    }
}
