package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import java.util.WeakHashMap;
public final class qp extends krc {
    public final byte a;
    public final Object b;

    public qp(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((pp) obj).b.E.setVisibility(0);
                return;
            case 1:
                aq aqVar = (aq) obj;
                aqVar.E.setVisibility(0);
                if (aqVar.E.getParent() instanceof View) {
                    WeakHashMap weakHashMap = qpc.a;
                    gpc.c((View) aqVar.E.getParent());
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
                aq aqVar = ((pp) obj).b;
                aqVar.E.setAlpha(1.0f);
                aqVar.H.d(null);
                aqVar.H = null;
                return;
            case 1:
                aq aqVar2 = (aq) obj;
                aqVar2.E.setAlpha(1.0f);
                aqVar2.H.d(null);
                aqVar2.H = null;
                return;
            default:
                aq aqVar3 = (aq) ((jj2) obj).c;
                aqVar3.E.setVisibility(8);
                PopupWindow popupWindow = aqVar3.F;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (aqVar3.E.getParent() instanceof View) {
                    WeakHashMap weakHashMap = qpc.a;
                    gpc.c((View) aqVar3.E.getParent());
                }
                aqVar3.E.e();
                aqVar3.H.d(null);
                aqVar3.H = null;
                ViewGroup viewGroup = aqVar3.K;
                WeakHashMap weakHashMap2 = qpc.a;
                gpc.c(viewGroup);
                return;
        }
    }
}
