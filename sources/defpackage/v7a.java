package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.ArrayList;
public final class v7a extends AnimatorListenerAdapter {
    public final byte a;
    public final ArrayList b;
    public final w7a c;

    public v7a(w7a w7aVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = w7aVar;
        this.b = arrayList;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        w7a w7aVar = this.c;
        ArrayList arrayList = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    w7aVar.removeView((View) arrayList.get(i));
                }
                w7aVar.getClass();
                w7aVar.h.clear();
                w7aVar.b = null;
                w7aVar.c = false;
                ((x7a) w7aVar.n).b.setAllowDrawCursor(true);
                return;
            default:
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    w7aVar.removeView((View) arrayList.get(i2));
                }
                w7aVar.h.clear();
                w7aVar.b = null;
                w7aVar.c = false;
                ((x7a) w7aVar.n).b.setAllowDrawCursor(true);
                return;
        }
    }
}
