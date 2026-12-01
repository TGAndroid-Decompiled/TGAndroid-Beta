package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.ArrayList;
public final class reb extends AnimatorListenerAdapter {
    public final byte a;
    public final ArrayList b;
    public final s7a c;

    public reb(s7a s7aVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = s7aVar;
        this.b = arrayList;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        s7a s7aVar = this.c;
        ArrayList arrayList = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    s7aVar.removeView((View) arrayList.get(i));
                }
                s7aVar.getClass();
                seb sebVar = (seb) s7aVar.n;
                s7aVar.h.clear();
                s7aVar.b = null;
                s7aVar.c = false;
                sebVar.b.setAllowDrawCursor(true);
                geb gebVar = sebVar.h;
                if (gebVar != null) {
                    gebVar.run();
                }
                if (sebVar.M) {
                    sebVar.fullScroll(130);
                    sebVar.M = false;
                    return;
                }
                return;
            default:
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    s7aVar.removeView((View) arrayList.get(i2));
                }
                ArrayList arrayList2 = s7aVar.h;
                seb sebVar2 = (seb) s7aVar.n;
                arrayList2.clear();
                s7aVar.b = null;
                s7aVar.c = false;
                sebVar2.b.setAllowDrawCursor(true);
                geb gebVar2 = sebVar2.h;
                if (gebVar2 != null) {
                    gebVar2.run();
                }
                if (sebVar2.M) {
                    sebVar2.fullScroll(130);
                    sebVar2.M = false;
                    return;
                }
                return;
        }
    }
}
