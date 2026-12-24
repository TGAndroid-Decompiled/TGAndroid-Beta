package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import java.util.WeakHashMap;
public final class sq extends h6d {
    public final byte a;
    public final Object b;

    public sq(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((rq) obj).b.H.setVisibility(0);
                return;
            case 1:
                cr crVar = (cr) obj;
                crVar.H.setVisibility(0);
                if (crVar.H.getParent() instanceof View) {
                    WeakHashMap weakHashMap = m4d.a;
                    c4d.c((View) crVar.H.getParent());
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void c() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                cr crVar = ((rq) obj).b;
                crVar.H.setAlpha(1.0f);
                crVar.K.d(null);
                crVar.K = null;
                return;
            case 1:
                cr crVar2 = (cr) obj;
                crVar2.H.setAlpha(1.0f);
                crVar2.K.d(null);
                crVar2.K = null;
                return;
            default:
                cr crVar3 = (cr) ((ab7) obj).c;
                crVar3.H.setVisibility(8);
                PopupWindow popupWindow = crVar3.I;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (crVar3.H.getParent() instanceof View) {
                    WeakHashMap weakHashMap = m4d.a;
                    c4d.c((View) crVar3.H.getParent());
                }
                crVar3.H.e();
                crVar3.K.d(null);
                crVar3.K = null;
                ViewGroup viewGroup = crVar3.N;
                WeakHashMap weakHashMap2 = m4d.a;
                c4d.c(viewGroup);
                return;
        }
    }
}
