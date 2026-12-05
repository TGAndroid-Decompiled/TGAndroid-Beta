package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import java.util.WeakHashMap;
public final class ep extends uqc {
    public final byte a;
    public final Object b;

    public ep(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((dp) obj).b.E.setVisibility(0);
                return;
            case 1:
                op opVar = (op) obj;
                opVar.E.setVisibility(0);
                if (opVar.E.getParent() instanceof View) {
                    WeakHashMap weakHashMap = zoc.a;
                    poc.c((View) opVar.E.getParent());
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
                op opVar = ((dp) obj).b;
                opVar.E.setAlpha(1.0f);
                opVar.H.d(null);
                opVar.H = null;
                return;
            case 1:
                op opVar2 = (op) obj;
                opVar2.E.setAlpha(1.0f);
                opVar2.H.d(null);
                opVar2.H = null;
                return;
            default:
                op opVar3 = (op) ((aj2) obj).c;
                opVar3.E.setVisibility(8);
                PopupWindow popupWindow = opVar3.F;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (opVar3.E.getParent() instanceof View) {
                    WeakHashMap weakHashMap = zoc.a;
                    poc.c((View) opVar3.E.getParent());
                }
                opVar3.E.e();
                opVar3.H.d(null);
                opVar3.H = null;
                ViewGroup viewGroup = opVar3.K;
                WeakHashMap weakHashMap2 = zoc.a;
                poc.c(viewGroup);
                return;
        }
    }
}
