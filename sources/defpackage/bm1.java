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
                view.post((sg7) obj);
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
                r25 r25Var = (r25) obj;
                if (i4 - i2 != i8 - i6) {
                    bm.f3(new g25(r25Var, (byte) 2));
                    return;
                }
                return;
            case 5:
                d83 d83Var = (d83) obj;
                if (i4 - i2 != i8 - i6) {
                    d83Var.post(new ub5(d83Var, (byte) 17));
                    return;
                }
                return;
            case 6:
                q06 q06Var = (q06) obj;
                if (q06Var.G()) {
                    q06Var.R();
                    return;
                }
                return;
            case 7:
                ((b46) obj).d();
                return;
            case 8:
                ((ra8) obj).run();
                return;
            case 9:
                ((jw9) obj).c0();
                return;
            case 10:
                ((wka) obj).q0();
                return;
            case 11:
                nsa nsaVar = (nsa) obj;
                if (i4 - i2 != i8 - i6 && nsaVar.S1 != 0) {
                    view.post(new loa(nsaVar, (byte) 2));
                    return;
                }
                return;
            case 12:
                pdb pdbVar = (pdb) obj;
                ba9 ba9Var = pdbVar.h;
                if (ba9Var != null && ba9Var.getLayout() != null) {
                    pdbVar.G = ba9Var.getLayout().getLineWidth(0);
                    return;
                }
                return;
            case 13:
                e3d e3dVar = (e3d) obj;
                if (i3 - i != i7 - i5 || i4 - i2 != i8 - i6) {
                    for (d3d d3dVar : e3dVar.f.values()) {
                        d3dVar.K = false;
                    }
                    e3dVar.h0();
                    return;
                }
                return;
            default:
                h3d h3dVar = (h3d) obj;
                if (i4 - i2 < i8 - i6) {
                    ArrayList arrayList = h3dVar.w;
                    int size = arrayList.size();
                    int i9 = 0;
                    while (i9 < size) {
                        Object obj2 = arrayList.get(i9);
                        i9++;
                        m5d m5dVar = (m5d) obj2;
                        if (m5dVar.hasFocus()) {
                            m5dVar.requestRectangleOnScreen(new Rect(0, 0, m5dVar.getWidth(), m5dVar.getHeight()), true);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }
}
