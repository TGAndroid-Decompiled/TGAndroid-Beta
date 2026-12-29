package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import java.util.WeakHashMap;
public final class dq extends yjf {
    public final byte a;
    public final Object b;

    public dq(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((cq) obj).b.H.setVisibility(0);
                return;
            case 1:
                nq nqVar = (nq) obj;
                nqVar.H.setVisibility(0);
                if (nqVar.H.getParent() instanceof View) {
                    WeakHashMap weakHashMap = cif.a;
                    shf.c((View) nqVar.H.getParent());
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
                nq nqVar = ((cq) obj).b;
                nqVar.H.setAlpha(1.0f);
                nqVar.K.d(null);
                nqVar.K = null;
                return;
            case 1:
                nq nqVar2 = (nq) obj;
                nqVar2.H.setAlpha(1.0f);
                nqVar2.K.d(null);
                nqVar2.K = null;
                return;
            default:
                nq nqVar3 = (nq) ((c57) obj).c;
                nqVar3.H.setVisibility(8);
                PopupWindow popupWindow = nqVar3.I;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (nqVar3.H.getParent() instanceof View) {
                    WeakHashMap weakHashMap = cif.a;
                    shf.c((View) nqVar3.H.getParent());
                }
                nqVar3.H.e();
                nqVar3.K.d(null);
                nqVar3.K = null;
                ViewGroup viewGroup = nqVar3.N;
                WeakHashMap weakHashMap2 = cif.a;
                shf.c(viewGroup);
                return;
        }
    }
}
