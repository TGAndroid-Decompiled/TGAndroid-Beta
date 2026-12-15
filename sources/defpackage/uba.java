package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.ArrayList;
public final class uba extends AnimatorListenerAdapter {
    public final byte a;
    public final ArrayList b;
    public final vba c;

    public uba(vba vbaVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = vbaVar;
        this.b = arrayList;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        vba vbaVar = this.c;
        ArrayList arrayList = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    vbaVar.removeView((View) arrayList.get(i));
                }
                vbaVar.getClass();
                vbaVar.h.clear();
                vbaVar.b = null;
                vbaVar.c = false;
                ((wba) vbaVar.n).b.setAllowDrawCursor(true);
                return;
            default:
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    vbaVar.removeView((View) arrayList.get(i2));
                }
                vbaVar.h.clear();
                vbaVar.b = null;
                vbaVar.c = false;
                ((wba) vbaVar.n).b.setAllowDrawCursor(true);
                return;
        }
    }
}
