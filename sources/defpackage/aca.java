package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.ArrayList;
public final class aca extends AnimatorListenerAdapter {
    public final byte a;
    public final ArrayList b;
    public final bca c;

    public aca(bca bcaVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = bcaVar;
        this.b = arrayList;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        bca bcaVar = this.c;
        ArrayList arrayList = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    bcaVar.removeView((View) arrayList.get(i));
                }
                bcaVar.getClass();
                bcaVar.h.clear();
                bcaVar.b = null;
                bcaVar.c = false;
                ((cca) bcaVar.n).b.setAllowDrawCursor(true);
                return;
            default:
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    bcaVar.removeView((View) arrayList.get(i2));
                }
                bcaVar.h.clear();
                bcaVar.b = null;
                bcaVar.c = false;
                ((cca) bcaVar.n).b.setAllowDrawCursor(true);
                return;
        }
    }
}
