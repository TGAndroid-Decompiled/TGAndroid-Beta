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
                view.post((vg7) obj);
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
                t25 t25Var = (t25) obj;
                if (i4 - i2 != i8 - i6) {
                    bm.f3(new i25(t25Var, (byte) 2));
                    return;
                }
                return;
            case 5:
                d83 d83Var = (d83) obj;
                if (i4 - i2 != i8 - i6) {
                    d83Var.post(new wb5(d83Var, (byte) 17));
                    return;
                }
                return;
            case 6:
                s06 s06Var = (s06) obj;
                if (s06Var.G()) {
                    s06Var.R();
                    return;
                }
                return;
            case 7:
                ((d46) obj).d();
                return;
            case 8:
                ((ua8) obj).run();
                return;
            case 9:
                ((mw9) obj).c0();
                return;
            case 10:
                ((zka) obj).q0();
                return;
            case 11:
                qsa qsaVar = (qsa) obj;
                if (i4 - i2 != i8 - i6 && qsaVar.S1 != 0) {
                    view.post(new ooa(qsaVar, (byte) 2));
                    return;
                }
                return;
            case 12:
                sdb sdbVar = (sdb) obj;
                ea9 ea9Var = sdbVar.h;
                if (ea9Var != null && ea9Var.getLayout() != null) {
                    sdbVar.G = ea9Var.getLayout().getLineWidth(0);
                    return;
                }
                return;
            case 13:
                n3d n3dVar = (n3d) obj;
                if (i3 - i != i7 - i5 || i4 - i2 != i8 - i6) {
                    for (m3d m3dVar : n3dVar.f.values()) {
                        m3dVar.K = false;
                    }
                    n3dVar.h0();
                    return;
                }
                return;
            default:
                r3d r3dVar = (r3d) obj;
                if (i4 - i2 < i8 - i6) {
                    ArrayList arrayList = r3dVar.w;
                    int size = arrayList.size();
                    int i9 = 0;
                    while (i9 < size) {
                        Object obj2 = arrayList.get(i9);
                        i9++;
                        w5d w5dVar = (w5d) obj2;
                        if (w5dVar.hasFocus()) {
                            w5dVar.requestRectangleOnScreen(new Rect(0, 0, w5dVar.getWidth(), w5dVar.getHeight()), true);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }
}
