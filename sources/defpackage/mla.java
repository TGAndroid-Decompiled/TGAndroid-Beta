package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.ArrayList;
public final class mla extends AnimatorListenerAdapter {
    public final byte a;
    public final ArrayList b;
    public final nla c;

    public mla(nla nlaVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = nlaVar;
        this.b = arrayList;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        nla nlaVar = this.c;
        ArrayList arrayList = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    nlaVar.removeView((View) arrayList.get(i));
                }
                nlaVar.getClass();
                nlaVar.h.clear();
                nlaVar.b = null;
                nlaVar.c = false;
                ((ola) nlaVar.n).b.setAllowDrawCursor(true);
                return;
            default:
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    nlaVar.removeView((View) arrayList.get(i2));
                }
                nlaVar.h.clear();
                nlaVar.b = null;
                nlaVar.c = false;
                ((ola) nlaVar.n).b.setAllowDrawCursor(true);
                return;
        }
    }
}
