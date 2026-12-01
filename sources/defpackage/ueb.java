package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.ArrayList;
public final class ueb extends AnimatorListenerAdapter {
    public final byte a;
    public final ArrayList b;
    public final v7a c;

    public ueb(v7a v7aVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = v7aVar;
        this.b = arrayList;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        v7a v7aVar = this.c;
        ArrayList arrayList = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    v7aVar.removeView((View) arrayList.get(i));
                }
                v7aVar.getClass();
                veb vebVar = (veb) v7aVar.n;
                v7aVar.h.clear();
                v7aVar.b = null;
                v7aVar.c = false;
                vebVar.b.setAllowDrawCursor(true);
                jeb jebVar = vebVar.h;
                if (jebVar != null) {
                    jebVar.run();
                }
                if (vebVar.M) {
                    vebVar.fullScroll(130);
                    vebVar.M = false;
                    return;
                }
                return;
            default:
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    v7aVar.removeView((View) arrayList.get(i2));
                }
                ArrayList arrayList2 = v7aVar.h;
                veb vebVar2 = (veb) v7aVar.n;
                arrayList2.clear();
                v7aVar.b = null;
                v7aVar.c = false;
                vebVar2.b.setAllowDrawCursor(true);
                jeb jebVar2 = vebVar2.h;
                if (jebVar2 != null) {
                    jebVar2.run();
                }
                if (vebVar2.M) {
                    vebVar2.fullScroll(130);
                    vebVar2.M = false;
                    return;
                }
                return;
        }
    }
}
