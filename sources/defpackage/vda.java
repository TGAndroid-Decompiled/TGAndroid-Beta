package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.ArrayList;
public final class vda extends AnimatorListenerAdapter {
    public final byte a;
    public final ArrayList b;
    public final wda c;

    public vda(wda wdaVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = wdaVar;
        this.b = arrayList;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        wda wdaVar = this.c;
        ArrayList arrayList = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    wdaVar.removeView((View) arrayList.get(i));
                }
                wdaVar.getClass();
                wdaVar.h.clear();
                wdaVar.b = null;
                wdaVar.c = false;
                ((xda) wdaVar.n).b.setAllowDrawCursor(true);
                return;
            default:
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    wdaVar.removeView((View) arrayList.get(i2));
                }
                wdaVar.h.clear();
                wdaVar.b = null;
                wdaVar.c = false;
                ((xda) wdaVar.n).b.setAllowDrawCursor(true);
                return;
        }
    }
}
