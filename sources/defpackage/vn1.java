package defpackage;

import android.graphics.Rect;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
public final class vn1 implements View.OnLayoutChangeListener {
    public final byte a;
    public final Object b;

    public vn1(Object obj, byte b) {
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
                wn1 wn1Var = (wn1) obj;
                wn1Var.c.setPivotX(textView.getMeasuredWidth() * 0.7f);
                wn1Var.b.setPivotX(textView2.getMeasuredWidth() * 0.7f);
                return;
            case 1:
                view.post((fo7) obj);
                return;
            case 2:
                ((yx1) obj).ed();
                return;
            case 3:
                l00 l00Var = ((a52) obj).b;
                if (l00Var != null) {
                    if (i != i5 || i2 != i6 || i3 != i7 || i4 != i8) {
                        l00Var.requestLayout();
                        return;
                    }
                    return;
                }
                return;
            case 4:
                g85 g85Var = (g85) obj;
                if (i4 - i2 != i8 - i6) {
                    cn.g3(new w75(g85Var, (byte) 2));
                    return;
                }
                return;
            case 5:
                ka3 ka3Var = (ka3) obj;
                if (i4 - i2 != i8 - i6) {
                    ka3Var.post(new rb5(ka3Var, (byte) 24));
                    return;
                }
                return;
            case 6:
                g76 g76Var = (g76) obj;
                if (g76Var.G()) {
                    g76Var.R();
                    return;
                }
                return;
            case 7:
                ((sa6) obj).d();
                return;
            case 8:
                ((dd9) obj).run();
                return;
            case 9:
                ((d5a) obj).d0();
                return;
            case 10:
                ((rua) obj).x0();
                return;
            case 11:
                a2b a2bVar = (a2b) obj;
                if (i4 - i2 != i8 - i6 && a2bVar.D1 != 0) {
                    view.post(new hya(a2bVar, (byte) 1));
                    return;
                }
                return;
            case 12:
                lnb lnbVar = (lnb) obj;
                wi9 wi9Var = lnbVar.h;
                if (wi9Var != null && wi9Var.getLayout() != null) {
                    lnbVar.J = wi9Var.getLayout().getLineWidth(0);
                    return;
                }
                return;
            case 13:
                mxc mxcVar = (mxc) obj;
                if (i4 - i2 != i8 - i6) {
                    cn.g3(new hxc(mxcVar, (byte) 1));
                    return;
                }
                return;
            case 14:
                mgd mgdVar = (mgd) obj;
                if (i3 - i != i7 - i5 || i4 - i2 != i8 - i6) {
                    for (lgd lgdVar : mgdVar.f.values()) {
                        lgdVar.K = false;
                    }
                    mgdVar.h0();
                    return;
                }
                return;
            default:
                pgd pgdVar = (pgd) obj;
                if (i4 - i2 < i8 - i6) {
                    ArrayList arrayList = pgdVar.w;
                    int size = arrayList.size();
                    int i9 = 0;
                    while (i9 < size) {
                        Object obj2 = arrayList.get(i9);
                        i9++;
                        wid widVar = (wid) obj2;
                        if (widVar.hasFocus()) {
                            widVar.requestRectangleOnScreen(new Rect(0, 0, widVar.getWidth(), widVar.getHeight()), true);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }
}
