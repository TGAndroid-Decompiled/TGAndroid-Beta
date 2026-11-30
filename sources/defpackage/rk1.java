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
                view.post((tb7) obj);
                return;
            case 2:
                yx4 yx4Var = (yx4) obj;
                if (i4 - i2 != i8 - i6) {
                    gl.d3(new nx4(yx4Var, (byte) 2));
                    return;
                }
                return;
            case 3:
                gv5 gv5Var = (gv5) obj;
                if (gv5Var.G()) {
                    gv5Var.R();
                    return;
                }
                return;
            case 4:
                ((sy5) obj).d();
                return;
            case 5:
                ((a88) obj).run();
                return;
            case 6:
                ((yp9) obj).a0();
                return;
            case 7:
                ((gea) obj).n0();
                return;
            case 8:
                k6b k6bVar = (k6b) obj;
                k39 k39Var = k6bVar.h;
                if (k39Var != null && k39Var.getLayout() != null) {
                    k6bVar.G = k39Var.getLayout().getLineWidth(0);
                    return;
                }
                return;
            case 9:
                tvc tvcVar = (tvc) obj;
                if (i3 - i != i7 - i5 || i4 - i2 != i8 - i6) {
                    for (svc svcVar : tvcVar.f.values()) {
                        svcVar.K = false;
                    }
                    tvcVar.h0();
                    return;
                }
                return;
            default:
                wvc wvcVar = (wvc) obj;
                if (i4 - i2 < i8 - i6) {
                    ArrayList arrayList = wvcVar.w;
                    int size = arrayList.size();
                    int i9 = 0;
                    while (i9 < size) {
                        Object obj2 = arrayList.get(i9);
                        i9++;
                        uxc uxcVar = (uxc) obj2;
                        if (uxcVar.hasFocus()) {
                            uxcVar.requestRectangleOnScreen(new Rect(0, 0, uxcVar.getWidth(), uxcVar.getHeight()), true);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }
}
