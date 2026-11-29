package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.ArrayList;
public final class scb extends AnimatorListenerAdapter {
    public final byte a;
    public final ArrayList b;
    public final s5a c;

    public scb(s5a s5aVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = s5aVar;
        this.b = arrayList;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        s5a s5aVar = this.c;
        ArrayList arrayList = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    s5aVar.removeView((View) arrayList.get(i));
                }
                s5aVar.getClass();
                tcb tcbVar = (tcb) s5aVar.n;
                s5aVar.h.clear();
                s5aVar.b = null;
                s5aVar.c = false;
                tcbVar.b.setAllowDrawCursor(true);
                hcb hcbVar = tcbVar.h;
                if (hcbVar != null) {
                    hcbVar.run();
                }
                if (tcbVar.M) {
                    tcbVar.fullScroll(130);
                    tcbVar.M = false;
                    return;
                }
                return;
            default:
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    s5aVar.removeView((View) arrayList.get(i2));
                }
                ArrayList arrayList2 = s5aVar.h;
                tcb tcbVar2 = (tcb) s5aVar.n;
                arrayList2.clear();
                s5aVar.b = null;
                s5aVar.c = false;
                tcbVar2.b.setAllowDrawCursor(true);
                hcb hcbVar2 = tcbVar2.h;
                if (hcbVar2 != null) {
                    hcbVar2.run();
                }
                if (tcbVar2.M) {
                    tcbVar2.fullScroll(130);
                    tcbVar2.M = false;
                    return;
                }
                return;
        }
    }
}
