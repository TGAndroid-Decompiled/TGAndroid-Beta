package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import java.util.WeakHashMap;
public final class qo extends doc {
    public final byte a;
    public final Object b;

    public qo(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((po) obj).b.E.setVisibility(0);
                return;
            case 1:
                ap apVar = (ap) obj;
                apVar.E.setVisibility(0);
                if (apVar.E.getParent() instanceof View) {
                    WeakHashMap weakHashMap = imc.a;
                    ylc.c((View) apVar.E.getParent());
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
                ap apVar = ((po) obj).b;
                apVar.E.setAlpha(1.0f);
                apVar.H.d(null);
                apVar.H = null;
                return;
            case 1:
                ap apVar2 = (ap) obj;
                apVar2.E.setAlpha(1.0f);
                apVar2.H.d(null);
                apVar2.H = null;
                return;
            default:
                ap apVar3 = (ap) ((ni2) obj).c;
                apVar3.E.setVisibility(8);
                PopupWindow popupWindow = apVar3.F;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (apVar3.E.getParent() instanceof View) {
                    WeakHashMap weakHashMap = imc.a;
                    ylc.c((View) apVar3.E.getParent());
                }
                apVar3.E.e();
                apVar3.H.d(null);
                apVar3.H = null;
                ViewGroup viewGroup = apVar3.K;
                WeakHashMap weakHashMap2 = imc.a;
                ylc.c(viewGroup);
                return;
        }
    }
}
