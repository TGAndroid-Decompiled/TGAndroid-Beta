package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.ArrayList;
public final class ltb extends AnimatorListenerAdapter {
    public final byte a;
    public final ArrayList b;
    public final fla c;

    public ltb(fla flaVar, ArrayList arrayList, byte b) {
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
                mtb mtbVar = (mtb) flaVar.n;
                flaVar.h.clear();
                flaVar.b = null;
                flaVar.c = false;
                mtbVar.b.setAllowDrawCursor(true);
                btb btbVar = mtbVar.h;
                if (btbVar != null) {
                    btbVar.run();
                }
                if (mtbVar.P) {
                    mtbVar.fullScroll(130);
                    mtbVar.P = false;
                    return;
                }
                return;
            default:
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    flaVar.removeView((View) arrayList.get(i2));
                }
                ArrayList arrayList2 = flaVar.h;
                mtb mtbVar2 = (mtb) flaVar.n;
                arrayList2.clear();
                flaVar.b = null;
                flaVar.c = false;
                mtbVar2.b.setAllowDrawCursor(true);
                btb btbVar2 = mtbVar2.h;
                if (btbVar2 != null) {
                    btbVar2.run();
                }
                if (mtbVar2.P) {
                    mtbVar2.fullScroll(130);
                    mtbVar2.P = false;
                    return;
                }
                return;
        }
    }
}
