package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.ArrayList;
public final class caa extends AnimatorListenerAdapter {
    public final byte a;
    public final ArrayList b;
    public final daa c;

    public caa(daa daaVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = daaVar;
        this.b = arrayList;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        daa daaVar = this.c;
        ArrayList arrayList = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    daaVar.removeView((View) arrayList.get(i));
                }
                daaVar.getClass();
                daaVar.h.clear();
                daaVar.b = null;
                daaVar.c = false;
                ((eaa) daaVar.n).b.setAllowDrawCursor(true);
                return;
            default:
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    daaVar.removeView((View) arrayList.get(i2));
                }
                daaVar.h.clear();
                daaVar.b = null;
                daaVar.c = false;
                ((eaa) daaVar.n).b.setAllowDrawCursor(true);
                return;
        }
    }
}
