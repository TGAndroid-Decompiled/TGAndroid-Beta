package defpackage;

import android.graphics.Rect;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
public final class tn1 implements View.OnLayoutChangeListener {
    public final byte a;
    public final Object b;

    public tn1(Object obj, byte b) {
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
                un1 un1Var = (un1) obj;
                un1Var.c.setPivotX(textView.getMeasuredWidth() * 0.7f);
                un1Var.b.setPivotX(textView2.getMeasuredWidth() * 0.7f);
                return;
            case 1:
                view.post((rn7) obj);
                return;
            case 2:
                ((wx1) obj).fd();
                return;
            case 3:
                l00 l00Var = ((y42) obj).b;
                if (l00Var != null) {
                    if (i != i5 || i2 != i6 || i3 != i7 || i4 != i8) {
                        l00Var.requestLayout();
                        return;
                    }
                    return;
                }
                return;
            case 4:
                e85 e85Var = (e85) obj;
                if (i4 - i2 != i8 - i6) {
                    cn.g3(new t75(e85Var, (byte) 2));
                    return;
                }
                return;
            case 5:
                ia3 ia3Var = (ia3) obj;
                if (i4 - i2 != i8 - i6) {
                    ia3Var.post(new w85(ia3Var, (byte) 26));
                    return;
                }
                return;
            case 6:
                d76 d76Var = (d76) obj;
                if (d76Var.G()) {
                    d76Var.R();
                    return;
                }
                return;
            case 7:
                ((pa6) obj).d();
                return;
            case 8:
                ((ig9) obj).run();
                return;
            case 9:
                ((c4a) obj).f0();
                return;
            case 10:
                ((rta) obj).x0();
                return;
            case 11:
                a1b a1bVar = (a1b) obj;
                if (i4 - i2 != i8 - i6 && a1bVar.D1 != 0) {
                    view.post(new gxa(a1bVar, (byte) 1));
                    return;
                }
                return;
            case 12:
                mmb mmbVar = (mmb) obj;
                wh9 wh9Var = mmbVar.h;
                if (wh9Var != null && wh9Var.getLayout() != null) {
                    mmbVar.J = wh9Var.getLayout().getLineWidth(0);
                    return;
                }
                return;
            case 13:
                ewc ewcVar = (ewc) obj;
                if (i4 - i2 != i8 - i6) {
                    cn.g3(new wvc(ewcVar, (byte) 1));
                    return;
                }
                return;
            case 14:
                dfd dfdVar = (dfd) obj;
                if (i3 - i != i7 - i5 || i4 - i2 != i8 - i6) {
                    for (cfd cfdVar : dfdVar.f.values()) {
                        cfdVar.K = false;
                    }
                    dfdVar.h0();
                    return;
                }
                return;
            default:
                hfd hfdVar = (hfd) obj;
                if (i4 - i2 < i8 - i6) {
                    ArrayList arrayList = hfdVar.w;
                    int size = arrayList.size();
                    int i9 = 0;
                    while (i9 < size) {
                        Object obj2 = arrayList.get(i9);
                        i9++;
                        nhd nhdVar = (nhd) obj2;
                        if (nhdVar.hasFocus()) {
                            nhdVar.requestRectangleOnScreen(new Rect(0, 0, nhdVar.getWidth(), nhdVar.getHeight()), true);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }
}
