package defpackage;

import android.graphics.Rect;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
public final class ql1 implements View.OnLayoutChangeListener {
    public final byte a;
    public final Object b;

    public ql1(Object obj, byte b) {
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
                rl1 rl1Var = (rl1) obj;
                rl1Var.c.setPivotX(textView.getMeasuredWidth() * 0.7f);
                rl1Var.b.setPivotX(textView2.getMeasuredWidth() * 0.7f);
                return;
            case 1:
                view.post((oe7) obj);
                return;
            case 2:
                ty tyVar = ((w22) obj).b;
                if (tyVar != null) {
                    if (i != i5 || i2 != i6 || i3 != i7 || i4 != i8) {
                        tyVar.requestLayout();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                j05 j05Var = (j05) obj;
                if (i4 - i2 != i8 - i6) {
                    ol.d3(new yz4(j05Var, (byte) 2));
                    return;
                }
                return;
            case 4:
                by5 by5Var = (by5) obj;
                if (by5Var.G()) {
                    by5Var.R();
                    return;
                }
                return;
            case 5:
                ((m16) obj).d();
                return;
            case 6:
                ((ab8) obj).run();
                return;
            case 7:
                ((zs9) obj).a0();
                return;
            case 8:
                ((fha) obj).p0();
                return;
            case 9:
                o9b o9bVar = (o9b) obj;
                l69 l69Var = o9bVar.h;
                if (l69Var != null && l69Var.getLayout() != null) {
                    o9bVar.G = l69Var.getLayout().getLineWidth(0);
                    return;
                }
                return;
            case 10:
                dzc dzcVar = (dzc) obj;
                if (i3 - i != i7 - i5 || i4 - i2 != i8 - i6) {
                    for (czc czcVar : dzcVar.f.values()) {
                        czcVar.K = false;
                    }
                    dzcVar.h0();
                    return;
                }
                return;
            default:
                gzc gzcVar = (gzc) obj;
                if (i4 - i2 < i8 - i6) {
                    ArrayList arrayList = gzcVar.w;
                    int size = arrayList.size();
                    int i9 = 0;
                    while (i9 < size) {
                        Object obj2 = arrayList.get(i9);
                        i9++;
                        k1d k1dVar = (k1d) obj2;
                        if (k1dVar.hasFocus()) {
                            k1dVar.requestRectangleOnScreen(new Rect(0, 0, k1dVar.getWidth(), k1dVar.getHeight()), true);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }
}
