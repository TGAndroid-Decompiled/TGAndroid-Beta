package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.ArrayList;
public final class qaa extends AnimatorListenerAdapter {
    public final byte a;
    public final ArrayList b;
    public final raa c;

    public qaa(raa raaVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = raaVar;
        this.b = arrayList;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        raa raaVar = this.c;
        ArrayList arrayList = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    raaVar.removeView((View) arrayList.get(i));
                }
                raaVar.getClass();
                raaVar.h.clear();
                raaVar.b = null;
                raaVar.c = false;
                ((saa) raaVar.n).b.setAllowDrawCursor(true);
                return;
            default:
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    raaVar.removeView((View) arrayList.get(i2));
                }
                raaVar.h.clear();
                raaVar.b = null;
                raaVar.c = false;
                ((saa) raaVar.n).b.setAllowDrawCursor(true);
                return;
        }
    }
}
