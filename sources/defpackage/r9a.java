package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.ArrayList;
public final class r9a extends AnimatorListenerAdapter {
    public final byte a;
    public final ArrayList b;
    public final s9a c;

    public r9a(s9a s9aVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = s9aVar;
        this.b = arrayList;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        s9a s9aVar = this.c;
        ArrayList arrayList = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    s9aVar.removeView((View) arrayList.get(i));
                }
                s9aVar.getClass();
                s9aVar.h.clear();
                s9aVar.b = null;
                s9aVar.c = false;
                ((t9a) s9aVar.n).b.setAllowDrawCursor(true);
                return;
            default:
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    s9aVar.removeView((View) arrayList.get(i2));
                }
                s9aVar.h.clear();
                s9aVar.b = null;
                s9aVar.c = false;
                ((t9a) s9aVar.n).b.setAllowDrawCursor(true);
                return;
        }
    }
}
