package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import java.util.WeakHashMap;
public final class dp extends epc {
    public final byte a;
    public final Object b;

    public dp(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((cp) obj).b.E.setVisibility(0);
                return;
            case 1:
                np npVar = (np) obj;
                npVar.E.setVisibility(0);
                if (npVar.E.getParent() instanceof View) {
                    WeakHashMap weakHashMap = jnc.a;
                    zmc.c((View) npVar.E.getParent());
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
                np npVar = ((cp) obj).b;
                npVar.E.setAlpha(1.0f);
                npVar.H.d(null);
                npVar.H = null;
                return;
            case 1:
                np npVar2 = (np) obj;
                npVar2.E.setAlpha(1.0f);
                npVar2.H.d(null);
                npVar2.H = null;
                return;
            default:
                np npVar3 = (np) ((aj2) obj).c;
                npVar3.E.setVisibility(8);
                PopupWindow popupWindow = npVar3.F;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (npVar3.E.getParent() instanceof View) {
                    WeakHashMap weakHashMap = jnc.a;
                    zmc.c((View) npVar3.E.getParent());
                }
                npVar3.E.e();
                npVar3.H.d(null);
                npVar3.H = null;
                ViewGroup viewGroup = npVar3.K;
                WeakHashMap weakHashMap2 = jnc.a;
                zmc.c(viewGroup);
                return;
        }
    }
}
