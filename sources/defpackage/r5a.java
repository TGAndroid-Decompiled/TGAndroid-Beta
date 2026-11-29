package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.ArrayList;
public final class r5a extends AnimatorListenerAdapter {
    public final byte a;
    public final ArrayList b;
    public final s5a c;

    public r5a(s5a s5aVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = s5aVar;
        this.b = arrayList;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        s5a s5aVar = this.c;
        ArrayList arrayList = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    s5aVar.removeView((View) arrayList.get(i));
                }
                s5aVar.getClass();
                s5aVar.h.clear();
                s5aVar.b = null;
                s5aVar.c = false;
                ((t5a) s5aVar.n).b.setAllowDrawCursor(true);
                return;
            default:
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    s5aVar.removeView((View) arrayList.get(i2));
                }
                s5aVar.h.clear();
                s5aVar.b = null;
                s5aVar.c = false;
                ((t5a) s5aVar.n).b.setAllowDrawCursor(true);
                return;
        }
    }
}
