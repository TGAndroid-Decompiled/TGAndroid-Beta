package defpackage;

import android.graphics.Rect;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
public final class dl1 implements View.OnLayoutChangeListener {
    public final byte a;
    public final Object b;

    public dl1(Object obj, byte b) {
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
                el1 el1Var = (el1) obj;
                el1Var.c.setPivotX(textView.getMeasuredWidth() * 0.7f);
                el1Var.b.setPivotX(textView2.getMeasuredWidth() * 0.7f);
                return;
            case 1:
                view.post((wd7) obj);
                return;
            case 2:
                gy gyVar = ((j22) obj).b;
                if (gyVar != null) {
                    if (i != i5 || i2 != i6 || i3 != i7 || i4 != i8) {
                        gyVar.requestLayout();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                pz4 pz4Var = (pz4) obj;
                if (i4 - i2 != i8 - i6) {
                    gl.d3(new ez4(pz4Var, (byte) 2));
                    return;
                }
                return;
            case 4:
                hx5 hx5Var = (hx5) obj;
                if (hx5Var.G()) {
                    hx5Var.R();
                    return;
                }
                return;
            case 5:
                ((s06) obj).d();
                return;
            case 6:
                ((ma8) obj).run();
                return;
            case 7:
                ((fs9) obj).a0();
                return;
            case 8:
                ((nga) obj).o0();
                return;
            case 9:
                s8b s8bVar = (s8b) obj;
                p59 p59Var = s8bVar.h;
                if (p59Var != null && p59Var.getLayout() != null) {
                    s8bVar.G = p59Var.getLayout().getLineWidth(0);
                    return;
                }
                return;
            case 10:
                eyc eycVar = (eyc) obj;
                if (i3 - i != i7 - i5 || i4 - i2 != i8 - i6) {
                    for (dyc dycVar : eycVar.f.values()) {
                        dycVar.K = false;
                    }
                    eycVar.h0();
                    return;
                }
                return;
            default:
                iyc iycVar = (iyc) obj;
                if (i4 - i2 < i8 - i6) {
                    ArrayList arrayList = iycVar.w;
                    int size = arrayList.size();
                    int i9 = 0;
                    while (i9 < size) {
                        Object obj2 = arrayList.get(i9);
                        i9++;
                        m0d m0dVar = (m0d) obj2;
                        if (m0dVar.hasFocus()) {
                            m0dVar.requestRectangleOnScreen(new Rect(0, 0, m0dVar.getWidth(), m0dVar.getHeight()), true);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }
}
