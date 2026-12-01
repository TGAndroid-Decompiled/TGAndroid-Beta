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
                ((la8) obj).run();
                return;
            case 7:
                ((ks9) obj).a0();
                return;
            case 8:
                ((rga) obj).p0();
                return;
            case 9:
                w8b w8bVar = (w8b) obj;
                u59 u59Var = w8bVar.h;
                if (u59Var != null && u59Var.getLayout() != null) {
                    w8bVar.G = u59Var.getLayout().getLineWidth(0);
                    return;
                }
                return;
            case 10:
                iyc iycVar = (iyc) obj;
                if (i3 - i != i7 - i5 || i4 - i2 != i8 - i6) {
                    for (hyc hycVar : iycVar.f.values()) {
                        hycVar.K = false;
                    }
                    iycVar.h0();
                    return;
                }
                return;
            default:
                myc mycVar = (myc) obj;
                if (i4 - i2 < i8 - i6) {
                    ArrayList arrayList = mycVar.w;
                    int size = arrayList.size();
                    int i9 = 0;
                    while (i9 < size) {
                        Object obj2 = arrayList.get(i9);
                        i9++;
                        q0d q0dVar = (q0d) obj2;
                        if (q0dVar.hasFocus()) {
                            q0dVar.requestRectangleOnScreen(new Rect(0, 0, q0dVar.getWidth(), q0dVar.getHeight()), true);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }
}
