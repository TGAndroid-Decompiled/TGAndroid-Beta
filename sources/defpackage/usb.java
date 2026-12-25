package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.ArrayList;
public final class usb extends AnimatorListenerAdapter {
    public final byte a;
    public final ArrayList b;
    public final mka c;

    public usb(mka mkaVar, ArrayList arrayList, byte b) {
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
                vsb vsbVar = (vsb) mkaVar.n;
                mkaVar.h.clear();
                mkaVar.b = null;
                mkaVar.c = false;
                vsbVar.b.setAllowDrawCursor(true);
                jsb jsbVar = vsbVar.h;
                if (jsbVar != null) {
                    jsbVar.run();
                }
                if (vsbVar.P) {
                    vsbVar.fullScroll(130);
                    vsbVar.P = false;
                    return;
                }
                return;
            default:
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    mkaVar.removeView((View) arrayList.get(i2));
                }
                ArrayList arrayList2 = mkaVar.h;
                vsb vsbVar2 = (vsb) mkaVar.n;
                arrayList2.clear();
                mkaVar.b = null;
                mkaVar.c = false;
                vsbVar2.b.setAllowDrawCursor(true);
                jsb jsbVar2 = vsbVar2.h;
                if (jsbVar2 != null) {
                    jsbVar2.run();
                }
                if (vsbVar2.P) {
                    vsbVar2.fullScroll(130);
                    vsbVar2.P = false;
                    return;
                }
                return;
        }
    }
}
