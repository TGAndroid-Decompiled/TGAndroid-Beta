package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.ArrayList;
public final class ela extends AnimatorListenerAdapter {
    public final byte a;
    public final ArrayList b;
    public final fla c;

    public ela(fla flaVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = flaVar;
        this.b = arrayList;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        fla flaVar = this.c;
        ArrayList arrayList = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    flaVar.removeView((View) arrayList.get(i));
                }
                flaVar.getClass();
                flaVar.h.clear();
                flaVar.b = null;
                flaVar.c = false;
                ((gla) flaVar.n).b.setAllowDrawCursor(true);
                return;
            default:
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    flaVar.removeView((View) arrayList.get(i2));
                }
                flaVar.h.clear();
                flaVar.b = null;
                flaVar.c = false;
                ((gla) flaVar.n).b.setAllowDrawCursor(true);
                return;
        }
    }
}
