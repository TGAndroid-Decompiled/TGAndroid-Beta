package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.ArrayList;
public final class r7a extends AnimatorListenerAdapter {
    public final byte a;
    public final ArrayList b;
    public final s7a c;

    public r7a(s7a s7aVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = s7aVar;
        this.b = arrayList;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        s7a s7aVar = this.c;
        ArrayList arrayList = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    s7aVar.removeView((View) arrayList.get(i));
                }
                s7aVar.getClass();
                s7aVar.h.clear();
                s7aVar.b = null;
                s7aVar.c = false;
                ((t7a) s7aVar.n).b.setAllowDrawCursor(true);
                return;
            default:
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    s7aVar.removeView((View) arrayList.get(i2));
                }
                s7aVar.h.clear();
                s7aVar.b = null;
                s7aVar.c = false;
                ((t7a) s7aVar.n).b.setAllowDrawCursor(true);
                return;
        }
    }
}
