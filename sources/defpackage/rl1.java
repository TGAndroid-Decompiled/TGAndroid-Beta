package defpackage;

import android.graphics.Rect;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
public final class rl1 implements View.OnLayoutChangeListener {
    public final byte a;
    public final Object b;

    public rl1(Object obj, byte b) {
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
                sl1 sl1Var = (sl1) obj;
                sl1Var.c.setPivotX(textView.getMeasuredWidth() * 0.7f);
                sl1Var.b.setPivotX(textView2.getMeasuredWidth() * 0.7f);
                return;
            case 1:
                view.post((pe7) obj);
                return;
            case 2:
                ((cw1) obj).Rc();
                return;
            case 3:
                uy uyVar = ((x22) obj).b;
                if (uyVar != null) {
                    if (i != i5 || i2 != i6 || i3 != i7 || i4 != i8) {
                        uyVar.requestLayout();
                        return;
                    }
                    return;
                }
                return;
            case 4:
                l05 l05Var = (l05) obj;
                if (i4 - i2 != i8 - i6) {
                    pl.e3(new a05(l05Var, (byte) 2));
                    return;
                }
                return;
            case 5:
                dy5 dy5Var = (dy5) obj;
                if (dy5Var.G()) {
                    dy5Var.R();
                    return;
                }
                return;
            case 6:
                ((o16) obj).d();
                return;
            case 7:
                ((bb8) obj).run();
                return;
            case 8:
                ((at9) obj).a0();
                return;
            case 9:
                ((gha) obj).p0();
                return;
            case 10:
                p9b p9bVar = (p9b) obj;
                m69 m69Var = p9bVar.h;
                if (m69Var != null && m69Var.getLayout() != null) {
                    p9bVar.G = m69Var.getLayout().getLineWidth(0);
                    return;
                }
                return;
            case 11:
                ezc ezcVar = (ezc) obj;
                if (i3 - i != i7 - i5 || i4 - i2 != i8 - i6) {
                    for (dzc dzcVar : ezcVar.f.values()) {
                        dzcVar.K = false;
                    }
                    ezcVar.h0();
                    return;
                }
                return;
            default:
                hzc hzcVar = (hzc) obj;
                if (i4 - i2 < i8 - i6) {
                    ArrayList arrayList = hzcVar.w;
                    int size = arrayList.size();
                    int i9 = 0;
                    while (i9 < size) {
                        Object obj2 = arrayList.get(i9);
                        i9++;
                        l1d l1dVar = (l1d) obj2;
                        if (l1dVar.hasFocus()) {
                            l1dVar.requestRectangleOnScreen(new Rect(0, 0, l1dVar.getWidth(), l1dVar.getHeight()), true);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }
}
