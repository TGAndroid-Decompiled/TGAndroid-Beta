package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import java.util.WeakHashMap;
public final class qq extends npe {
    public final byte a;
    public final Object b;

    public qq(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((pq) obj).b.H.setVisibility(0);
                return;
            case 1:
                ar arVar = (ar) obj;
                arVar.H.setVisibility(0);
                if (arVar.H.getParent() instanceof View) {
                    WeakHashMap weakHashMap = sne.a;
                    ine.c((View) arVar.H.getParent());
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
                ar arVar = ((pq) obj).b;
                arVar.H.setAlpha(1.0f);
                arVar.K.d(null);
                arVar.K = null;
                return;
            case 1:
                ar arVar2 = (ar) obj;
                arVar2.H.setAlpha(1.0f);
                arVar2.K.d(null);
                arVar2.K = null;
                return;
            default:
                ar arVar3 = (ar) ((sa7) obj).c;
                arVar3.H.setVisibility(8);
                PopupWindow popupWindow = arVar3.I;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (arVar3.H.getParent() instanceof View) {
                    WeakHashMap weakHashMap = sne.a;
                    ine.c((View) arVar3.H.getParent());
                }
                arVar3.H.e();
                arVar3.K.d(null);
                arVar3.K = null;
                ViewGroup viewGroup = arVar3.N;
                WeakHashMap weakHashMap2 = sne.a;
                ine.c(viewGroup);
                return;
        }
    }
}
