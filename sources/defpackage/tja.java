package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.ArrayList;
public final class tja extends AnimatorListenerAdapter {
    public final byte a;
    public final ArrayList b;
    public final uja c;

    public tja(uja ujaVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = ujaVar;
        this.b = arrayList;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        uja ujaVar = this.c;
        ArrayList arrayList = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    ujaVar.removeView((View) arrayList.get(i));
                }
                ujaVar.getClass();
                ujaVar.h.clear();
                ujaVar.b = null;
                ujaVar.c = false;
                ((vja) ujaVar.n).b.setAllowDrawCursor(true);
                return;
            default:
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ujaVar.removeView((View) arrayList.get(i2));
                }
                ujaVar.h.clear();
                ujaVar.b = null;
                ujaVar.c = false;
                ((vja) ujaVar.n).b.setAllowDrawCursor(true);
                return;
        }
    }
}
