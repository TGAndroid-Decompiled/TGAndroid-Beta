package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.ArrayList;
public final class lka extends AnimatorListenerAdapter {
    public final byte a;
    public final ArrayList b;
    public final mka c;

    public lka(mka mkaVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = mkaVar;
        this.b = arrayList;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        mka mkaVar = this.c;
        ArrayList arrayList = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    mkaVar.removeView((View) arrayList.get(i));
                }
                mkaVar.getClass();
                mkaVar.h.clear();
                mkaVar.b = null;
                mkaVar.c = false;
                ((nka) mkaVar.n).b.setAllowDrawCursor(true);
                return;
            default:
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    mkaVar.removeView((View) arrayList.get(i2));
                }
                mkaVar.h.clear();
                mkaVar.b = null;
                mkaVar.c = false;
                ((nka) mkaVar.n).b.setAllowDrawCursor(true);
                return;
        }
    }
}
