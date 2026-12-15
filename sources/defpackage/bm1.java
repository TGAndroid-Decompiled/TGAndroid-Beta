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
                view.post((yg7) obj);
                return;
            case 2:
                ((gw1) obj).Rc();
                return;
            case 3:
                ez ezVar = ((b32) obj).b;
                if (ezVar != null) {
                    if (i != i5 || i2 != i6 || i3 != i7 || i4 != i8) {
                        ezVar.requestLayout();
                        return;
                    }
                    return;
                }
                return;
            case 4:
                w25 w25Var = (w25) obj;
                if (i4 - i2 != i8 - i6) {
                    bm.f3(new l25(w25Var, (byte) 2));
                    return;
                }
                return;
            case 5:
                d83 d83Var = (d83) obj;
                if (i4 - i2 != i8 - i6) {
                    d83Var.post(new ra5(d83Var, (byte) 18));
                    return;
                }
                return;
            case 6:
                v06 v06Var = (v06) obj;
                if (v06Var.G()) {
                    v06Var.R();
                    return;
                }
                return;
            case 7:
                ((g46) obj).d();
                return;
            case 8:
                ((xa8) obj).run();
                return;
            case 9:
                ((pw9) obj).c0();
                return;
            case 10:
                ((cla) obj).q0();
                return;
            case 11:
                tsa tsaVar = (tsa) obj;
                if (i4 - i2 != i8 - i6 && tsaVar.S1 != 0) {
                    view.post(new roa(tsaVar, (byte) 2));
                    return;
                }
                return;
            case 12:
                vdb vdbVar = (vdb) obj;
                ha9 ha9Var = vdbVar.h;
                if (ha9Var != null && ha9Var.getLayout() != null) {
                    vdbVar.G = ha9Var.getLayout().getLineWidth(0);
                    return;
                }
                return;
            case 13:
                r3d r3dVar = (r3d) obj;
                if (i3 - i != i7 - i5 || i4 - i2 != i8 - i6) {
                    for (q3d q3dVar : r3dVar.f.values()) {
                        q3dVar.K = false;
                    }
                    r3dVar.h0();
                    return;
                }
                return;
            default:
                v3d v3dVar = (v3d) obj;
                if (i4 - i2 < i8 - i6) {
                    ArrayList arrayList = v3dVar.w;
                    int size = arrayList.size();
                    int i9 = 0;
                    while (i9 < size) {
                        Object obj2 = arrayList.get(i9);
                        i9++;
                        a6d a6dVar = (a6d) obj2;
                        if (a6dVar.hasFocus()) {
                            a6dVar.requestRectangleOnScreen(new Rect(0, 0, a6dVar.getWidth(), a6dVar.getHeight()), true);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }
}
