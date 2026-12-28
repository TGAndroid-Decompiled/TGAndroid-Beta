package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.ArrayList;
public final class cba extends AnimatorListenerAdapter {
    public final byte a;
    public final ArrayList b;
    public final dba c;

    public cba(dba dbaVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = dbaVar;
        this.b = arrayList;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        dba dbaVar = this.c;
        ArrayList arrayList = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    dbaVar.removeView((View) arrayList.get(i));
                }
                dbaVar.getClass();
                dbaVar.h.clear();
                dbaVar.b = null;
                dbaVar.c = false;
                ((eba) dbaVar.n).b.setAllowDrawCursor(true);
                return;
            default:
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    dbaVar.removeView((View) arrayList.get(i2));
                }
                dbaVar.h.clear();
                dbaVar.b = null;
                dbaVar.c = false;
                ((eba) dbaVar.n).b.setAllowDrawCursor(true);
                return;
        }
    }
}
