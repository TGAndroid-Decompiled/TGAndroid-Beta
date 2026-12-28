package defpackage;

import android.graphics.Rect;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
public final class em1 implements View.OnLayoutChangeListener {
    public final byte a;
    public final Object b;

    public em1(Object obj, byte b) {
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
                fm1 fm1Var = (fm1) obj;
                fm1Var.c.setPivotX(textView.getMeasuredWidth() * 0.7f);
                fm1Var.b.setPivotX(textView2.getMeasuredWidth() * 0.7f);
                return;
            case 1:
                view.post((sg7) obj);
                return;
            case 2:
                ((yv1) obj).jd();
                return;
            case 3:
                uz uzVar = ((v22) obj).b;
                if (uzVar != null) {
                    if (i != i5 || i2 != i6 || i3 != i7 || i4 != i8) {
                        uzVar.requestLayout();
                        return;
                    }
                    return;
                }
                return;
            case 4:
                z35 z35Var = (z35) obj;
                if (i4 - i2 != i8 - i6) {
                    nm.h3(new p35(z35Var, (byte) 3));
                    return;
                }
                return;
            case 5:
                f73 f73Var = (f73) obj;
                if (i4 - i2 != i8 - i6) {
                    f73Var.post(new r45(f73Var, (byte) 26));
                    return;
                }
                return;
            case 6:
                g16 g16Var = (g16) obj;
                if (g16Var.G()) {
                    g16Var.R();
                    return;
                }
                return;
            case 7:
                ((n46) obj).d();
                return;
            case 8:
                ((d89) obj).run();
                return;
            case 9:
                ((ov9) obj).f0();
                return;
            case 10:
                ((zja) obj).x0();
                return;
            case 11:
                uqa uqaVar = (uqa) obj;
                if (i4 - i2 != i8 - i6 && uqaVar.D1 != 0) {
                    view.post(new ona(uqaVar, (byte) 1));
                    return;
                }
                return;
            case 12:
                wbb wbbVar = (wbb) obj;
                l77 l77Var = wbbVar.h;
                if (l77Var != null && l77Var.getLayout() != null) {
                    wbbVar.J = l77Var.getLayout().getLineWidth(0);
                    return;
                }
                return;
            case 13:
                e7f e7fVar = (e7f) obj;
                if (i4 - i2 != i8 - i6) {
                    nm.h3(new y6f(e7fVar, (byte) 1));
                    return;
                }
                return;
            case 14:
                hqf hqfVar = (hqf) obj;
                if (i3 - i != i7 - i5 || i4 - i2 != i8 - i6) {
                    for (gqf gqfVar : hqfVar.f.values()) {
                        gqfVar.K = false;
                    }
                    hqfVar.h0();
                    return;
                }
                return;
            default:
                lqf lqfVar = (lqf) obj;
                if (i4 - i2 < i8 - i6) {
                    ArrayList arrayList = lqfVar.w;
                    int size = arrayList.size();
                    int i9 = 0;
                    while (i9 < size) {
                        Object obj2 = arrayList.get(i9);
                        i9++;
                        psf psfVar = (psf) obj2;
                        if (psfVar.hasFocus()) {
                            psfVar.requestRectangleOnScreen(new Rect(0, 0, psfVar.getWidth(), psfVar.getHeight()), true);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }
}
