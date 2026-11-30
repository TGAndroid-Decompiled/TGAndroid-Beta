package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.ArrayList;
public final class r6a extends AnimatorListenerAdapter {
    public final byte a;
    public final ArrayList b;
    public final s6a c;

    public r6a(s6a s6aVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = s6aVar;
        this.b = arrayList;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        s6a s6aVar = this.c;
        ArrayList arrayList = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    s6aVar.removeView((View) arrayList.get(i));
                }
                s6aVar.getClass();
                s6aVar.h.clear();
                s6aVar.b = null;
                s6aVar.c = false;
                ((t6a) s6aVar.n).b.setAllowDrawCursor(true);
                return;
            default:
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    s6aVar.removeView((View) arrayList.get(i2));
                }
                s6aVar.h.clear();
                s6aVar.b = null;
                s6aVar.c = false;
                ((t6a) s6aVar.n).b.setAllowDrawCursor(true);
                return;
        }
    }
}
