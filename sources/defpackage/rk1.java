package defpackage;

import android.graphics.Rect;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
public final class rk1 implements View.OnLayoutChangeListener {
    public final byte a;
    public final Object b;

    public rk1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        TextView textView;
        TextView textView2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                sk1 sk1Var = (sk1) obj;
                sk1Var.c.setPivotX(textView.getMeasuredWidth() * 0.7f);
                sk1Var.b.setPivotX(textView2.getMeasuredWidth() * 0.7f);
                return;
            case 1:
                view.post((vc7) obj);
                return;
            case 2:
                ty4 ty4Var = (ty4) obj;
                if (i4 - i2 != i8 - i6) {
                    hl.d3(new iy4(ty4Var, (byte) 2));
                    return;
                }
                return;
            case 3:
                jw5 jw5Var = (jw5) obj;
                if (jw5Var.G()) {
                    jw5Var.R();
                    return;
                }
                return;
            case 4:
                ((vz5) obj).d();
                return;
            case 5:
                ((h98) obj).run();
                return;
            case 6:
                ((gr9) obj).a0();
                return;
            case 7:
                ((mfa) obj).o0();
                return;
            case 8:
                q7b q7bVar = (q7b) obj;
                q49 q49Var = q7bVar.h;
                if (q49Var != null && q49Var.getLayout() != null) {
                    q7bVar.G = q49Var.getLayout().getLineWidth(0);
                    return;
                }
                return;
            case 9:
                dxc dxcVar = (dxc) obj;
                if (i3 - i != i7 - i5 || i4 - i2 != i8 - i6) {
                    for (cxc cxcVar : dxcVar.f.values()) {
                        cxcVar.K = false;
                    }
                    dxcVar.h0();
                    return;
                }
                return;
            default:
                hxc hxcVar = (hxc) obj;
                if (i4 - i2 < i8 - i6) {
                    ArrayList arrayList = hxcVar.w;
                    int size = arrayList.size();
                    int i9 = 0;
                    while (i9 < size) {
                        Object obj2 = arrayList.get(i9);
                        i9++;
                        mzc mzcVar = (mzc) obj2;
                        if (mzcVar.hasFocus()) {
                            mzcVar.requestRectangleOnScreen(new Rect(0, 0, mzcVar.getWidth(), mzcVar.getHeight()), true);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }
}
