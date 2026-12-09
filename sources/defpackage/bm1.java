package defpackage;

import android.graphics.Rect;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
public final class bm1 implements View.OnLayoutChangeListener {
    public final byte a;
    public final Object b;

    public bm1(Object obj, byte b) {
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
                cm1 cm1Var = (cm1) obj;
                cm1Var.c.setPivotX(textView.getMeasuredWidth() * 0.7f);
                cm1Var.b.setPivotX(textView2.getMeasuredWidth() * 0.7f);
                return;
            case 1:
                view.post((ig7) obj);
                return;
            case 2:
                ((kw1) obj).Tc();
                return;
            case 3:
                fz fzVar = ((f32) obj).b;
                if (fzVar != null) {
                    if (i != i5 || i2 != i6 || i3 != i7 || i4 != i8) {
                        fzVar.requestLayout();
                        return;
                    }
                    return;
                }
                return;
            case 4:
                d25 d25Var = (d25) obj;
                if (i4 - i2 != i8 - i6) {
                    bm.f3(new s15(d25Var, (byte) 2));
                    return;
                }
                return;
            case 5:
                wz5 wz5Var = (wz5) obj;
                if (wz5Var.G()) {
                    wz5Var.R();
                    return;
                }
                return;
            case 6:
                ((h36) obj).d();
                return;
            case 7:
                ((jl9) obj).h0(i, i3, i5, i7);
                return;
            case 8:
                ((wd8) obj).run();
                return;
            case 9:
                ((mv9) obj).c0();
                return;
            case 10:
                ((tja) obj).p0();
                return;
            case 11:
                kra kraVar = (kra) obj;
                if (i4 - i2 != i8 - i6 && kraVar.S1 != 0) {
                    view.post(new jna(kraVar, (byte) 2));
                    return;
                }
                return;
            case 12:
                gcb gcbVar = (gcb) obj;
                j99 j99Var = gcbVar.h;
                if (j99Var != null && j99Var.getLayout() != null) {
                    gcbVar.G = j99Var.getLayout().getLineWidth(0);
                    return;
                }
                return;
            case 13:
                t1d t1dVar = (t1d) obj;
                if (i3 - i != i7 - i5 || i4 - i2 != i8 - i6) {
                    for (s1d s1dVar : t1dVar.f.values()) {
                        s1dVar.K = false;
                    }
                    t1dVar.h0();
                    return;
                }
                return;
            default:
                w1d w1dVar = (w1d) obj;
                if (i4 - i2 < i8 - i6) {
                    ArrayList arrayList = w1dVar.w;
                    int size = arrayList.size();
                    int i9 = 0;
                    while (i9 < size) {
                        Object obj2 = arrayList.get(i9);
                        i9++;
                        d4d d4dVar = (d4d) obj2;
                        if (d4dVar.hasFocus()) {
                            d4dVar.requestRectangleOnScreen(new Rect(0, 0, d4dVar.getWidth(), d4dVar.getHeight()), true);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }
}
