package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import java.util.WeakHashMap;
public final class sp extends x3d {
    public final byte a;
    public final Object b;

    public sp(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((rp) obj).b.H.setVisibility(0);
                return;
            case 1:
                cq cqVar = (cq) obj;
                cqVar.H.setVisibility(0);
                if (cqVar.H.getParent() instanceof View) {
                    WeakHashMap weakHashMap = c2d.a;
                    s1d.c((View) cqVar.H.getParent());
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
                cq cqVar = ((rp) obj).b;
                cqVar.H.setAlpha(1.0f);
                cqVar.K.d(null);
                cqVar.K = null;
                return;
            case 1:
                cq cqVar2 = (cq) obj;
                cqVar2.H.setAlpha(1.0f);
                cqVar2.K.d(null);
                cqVar2.K = null;
                return;
            default:
                cq cqVar3 = (cq) ((yk2) obj).c;
                cqVar3.H.setVisibility(8);
                PopupWindow popupWindow = cqVar3.I;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (cqVar3.H.getParent() instanceof View) {
                    WeakHashMap weakHashMap = c2d.a;
                    s1d.c((View) cqVar3.H.getParent());
                }
                cqVar3.H.e();
                cqVar3.K.d(null);
                cqVar3.K = null;
                ViewGroup viewGroup = cqVar3.N;
                WeakHashMap weakHashMap2 = c2d.a;
                s1d.c(viewGroup);
                return;
        }
    }
}
