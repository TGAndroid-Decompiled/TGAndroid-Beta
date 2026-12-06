package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import java.util.WeakHashMap;
public final class jp extends brc {
    public final byte a;
    public final Object b;

    public jp(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ip) obj).b.E.setVisibility(0);
                return;
            case 1:
                tp tpVar = (tp) obj;
                tpVar.E.setVisibility(0);
                if (tpVar.E.getParent() instanceof View) {
                    WeakHashMap weakHashMap = gpc.a;
                    woc.c((View) tpVar.E.getParent());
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
                tp tpVar = ((ip) obj).b;
                tpVar.E.setAlpha(1.0f);
                tpVar.H.d(null);
                tpVar.H = null;
                return;
            case 1:
                tp tpVar2 = (tp) obj;
                tpVar2.E.setAlpha(1.0f);
                tpVar2.H.d(null);
                tpVar2.H = null;
                return;
            default:
                tp tpVar3 = (tp) ((fj2) obj).c;
                tpVar3.E.setVisibility(8);
                PopupWindow popupWindow = tpVar3.F;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (tpVar3.E.getParent() instanceof View) {
                    WeakHashMap weakHashMap = gpc.a;
                    woc.c((View) tpVar3.E.getParent());
                }
                tpVar3.E.e();
                tpVar3.H.d(null);
                tpVar3.H = null;
                ViewGroup viewGroup = tpVar3.K;
                WeakHashMap weakHashMap2 = gpc.a;
                woc.c(viewGroup);
                return;
        }
    }
}
