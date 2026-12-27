package defpackage;

import android.graphics.Rect;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
public final class pn1 implements View.OnLayoutChangeListener {
    public final byte a;
    public final Object b;

    public pn1(Object obj, byte b) {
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
                qn1 qn1Var = (qn1) obj;
                qn1Var.c.setPivotX(textView.getMeasuredWidth() * 0.7f);
                qn1Var.b.setPivotX(textView2.getMeasuredWidth() * 0.7f);
                return;
            case 1:
                view.post((yn7) obj);
                return;
            case 2:
                ((rx1) obj).jd();
                return;
            case 3:
                j00 j00Var = ((t42) obj).b;
                if (j00Var != null) {
                    if (i != i5 || i2 != i6 || i3 != i7 || i4 != i8) {
                        j00Var.requestLayout();
                        return;
                    }
                    return;
                }
                return;
            case 4:
                b85 b85Var = (b85) obj;
                if (i4 - i2 != i8 - i6) {
                    an.h3(new q75(b85Var, (byte) 2));
                    return;
                }
                return;
            case 5:
                ba3 ba3Var = (ba3) obj;
                if (i4 - i2 != i8 - i6) {
                    ba3Var.post(new lb5(ba3Var, (byte) 24));
                    return;
                }
                return;
            case 6:
                y66 y66Var = (y66) obj;
                if (y66Var.G()) {
                    y66Var.R();
                    return;
                }
                return;
            case 7:
                ((ka6) obj).d();
                return;
            case 8:
                ((zc9) obj).run();
                return;
            case 9:
                ((w4a) obj).f0();
                return;
            case 10:
                ((jua) obj).x0();
                return;
            case 11:
                s1b s1bVar = (s1b) obj;
                if (i4 - i2 != i8 - i6 && s1bVar.D1 != 0) {
                    view.post(new yxa(s1bVar, (byte) 1));
                    return;
                }
                return;
            case 12:
                enb enbVar = (enb) obj;
                qi9 qi9Var = enbVar.h;
                if (qi9Var != null && qi9Var.getLayout() != null) {
                    enbVar.J = qi9Var.getLayout().getLineWidth(0);
                    return;
                }
                return;
            case 13:
                sge sgeVar = (sge) obj;
                if (i4 - i2 != i8 - i6) {
                    an.h3(new kge(sgeVar, (byte) 1));
                    return;
                }
                return;
            case 14:
                uze uzeVar = (uze) obj;
                if (i3 - i != i7 - i5 || i4 - i2 != i8 - i6) {
                    for (tze tzeVar : uzeVar.f.values()) {
                        tzeVar.K = false;
                    }
                    uzeVar.h0();
                    return;
                }
                return;
            default:
                yze yzeVar = (yze) obj;
                if (i4 - i2 < i8 - i6) {
                    ArrayList arrayList = yzeVar.w;
                    int size = arrayList.size();
                    int i9 = 0;
                    while (i9 < size) {
                        Object obj2 = arrayList.get(i9);
                        i9++;
                        e2f e2fVar = (e2f) obj2;
                        if (e2fVar.hasFocus()) {
                            e2fVar.requestRectangleOnScreen(new Rect(0, 0, e2fVar.getWidth(), e2fVar.getHeight()), true);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }
}
