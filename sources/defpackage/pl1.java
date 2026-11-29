package defpackage;

import android.graphics.Rect;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
public final class pl1 implements View.OnLayoutChangeListener {
    public final byte a;
    public final Object b;

    public pl1(Object obj, byte b) {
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
                ql1 ql1Var = (ql1) obj;
                ql1Var.c.setPivotX(textView.getMeasuredWidth() * 0.7f);
                ql1Var.b.setPivotX(textView2.getMeasuredWidth() * 0.7f);
                return;
            case 1:
                view.post((pc7) obj);
                return;
            case 2:
                uy4 uy4Var = (uy4) obj;
                if (i4 - i2 != i8 - i6) {
                    hm.c3(new jy4(uy4Var, (byte) 2));
                    return;
                }
                return;
            case 3:
                bw5 bw5Var = (bw5) obj;
                if (bw5Var.E()) {
                    bw5Var.P();
                    return;
                }
                return;
            case 4:
                ((nz5) obj).d();
                return;
            case 5:
                ((iq9) obj).a0();
                return;
            case 6:
                ((mea) obj).p0();
                return;
            case 7:
                r6b r6bVar = (r6b) obj;
                r39 r39Var = r6bVar.h;
                if (r39Var != null && r39Var.getLayout() != null) {
                    r6bVar.G = r39Var.getLayout().getLineWidth(0);
                    return;
                }
                return;
            case 8:
                cwc cwcVar = (cwc) obj;
                if (i3 - i != i7 - i5 || i4 - i2 != i8 - i6) {
                    for (bwc bwcVar : cwcVar.f.values()) {
                        bwcVar.K = false;
                    }
                    cwcVar.h0();
                    return;
                }
                return;
            default:
                gwc gwcVar = (gwc) obj;
                if (i4 - i2 < i8 - i6) {
                    ArrayList arrayList = gwcVar.w;
                    int size = arrayList.size();
                    int i9 = 0;
                    while (i9 < size) {
                        Object obj2 = arrayList.get(i9);
                        i9++;
                        eyc eycVar = (eyc) obj2;
                        if (eycVar.hasFocus()) {
                            eycVar.requestRectangleOnScreen(new Rect(0, 0, eycVar.getWidth(), eycVar.getHeight()), true);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }
}
