package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import java.util.WeakHashMap;
public final class fq extends csf {
    public final byte a;
    public final Object b;

    public fq(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((eq) obj).b.H.setVisibility(0);
                return;
            case 1:
                pq pqVar = (pq) obj;
                pqVar.H.setVisibility(0);
                if (pqVar.H.getParent() instanceof View) {
                    WeakHashMap weakHashMap = fqf.a;
                    vpf.c((View) pqVar.H.getParent());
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
                pq pqVar = ((eq) obj).b;
                pqVar.H.setAlpha(1.0f);
                pqVar.K.d(null);
                pqVar.K = null;
                return;
            case 1:
                pq pqVar2 = (pq) obj;
                pqVar2.H.setAlpha(1.0f);
                pqVar2.K.d(null);
                pqVar2.K = null;
                return;
            default:
                pq pqVar3 = (pq) ((e17) obj).c;
                pqVar3.H.setVisibility(8);
                PopupWindow popupWindow = pqVar3.I;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (pqVar3.H.getParent() instanceof View) {
                    WeakHashMap weakHashMap = fqf.a;
                    vpf.c((View) pqVar3.H.getParent());
                }
                pqVar3.H.e();
                pqVar3.K.d(null);
                pqVar3.K = null;
                ViewGroup viewGroup = pqVar3.N;
                WeakHashMap weakHashMap2 = fqf.a;
                vpf.c(viewGroup);
                return;
        }
    }
}
