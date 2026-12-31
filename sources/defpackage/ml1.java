package defpackage;

import android.graphics.Rect;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
public final class ml1 implements View.OnLayoutChangeListener {
    public final byte a;
    public final Object b;

    public ml1(Object obj, byte b) {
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
                nl1 nl1Var = (nl1) obj;
                nl1Var.c.setPivotX(textView.getMeasuredWidth() * 0.7f);
                nl1Var.b.setPivotX(textView2.getMeasuredWidth() * 0.7f);
                return;
            case 1:
                view.post((vd7) obj);
                return;
            case 2:
                ((wu1) obj).ld();
                return;
            case 3:
                qz qzVar = ((s12) obj).b;
                if (qzVar != null) {
                    if (i != i5 || i2 != i6 || i3 != i7 || i4 != i8) {
                        qzVar.requestLayout();
                        return;
                    }
                    return;
                }
                return;
            case 4:
                i15 i15Var = (i15) obj;
                if (i4 - i2 != i8 - i6) {
                    pm.h3(new z05(i15Var, (byte) 3));
                    return;
                }
                return;
            case 5:
                q53 q53Var = (q53) obj;
                if (i4 - i2 != i8 - i6) {
                    q53Var.post(new u65(q53Var, (byte) 23));
                    return;
                }
                return;
            case 6:
                wx5 wx5Var = (wx5) obj;
                if (wx5Var.G()) {
                    wx5Var.R();
                    return;
                }
                return;
            case 7:
                ((d16) obj).d();
                return;
            case 8:
                ((yy8) obj).run();
                return;
            case 9:
                ((jr9) obj).f0();
                return;
            case 10:
                ((jfa) obj).w0();
                return;
            case 11:
                tla tlaVar = (tla) obj;
                if (i4 - i2 != i8 - i6 && tlaVar.D1 != 0) {
                    view.post(new xia(tlaVar, (byte) 1));
                    return;
                }
                return;
            case 12:
                o6b o6bVar = (o6b) obj;
                s47 s47Var = o6bVar.h;
                if (s47Var != null && s47Var.getLayout() != null) {
                    o6bVar.J = s47Var.getLayout().getLineWidth(0);
                    return;
                }
                return;
            case 13:
                ajf ajfVar = (ajf) obj;
                if (i4 - i2 != i8 - i6) {
                    pm.h3(new uif(ajfVar, (byte) 1));
                    return;
                }
                return;
            case 14:
                y1g y1gVar = (y1g) obj;
                if (i3 - i != i7 - i5 || i4 - i2 != i8 - i6) {
                    for (x1g x1gVar : y1gVar.f.values()) {
                        x1gVar.K = false;
                    }
                    y1gVar.h0();
                    return;
                }
                return;
            default:
                c2g c2gVar = (c2g) obj;
                if (i4 - i2 < i8 - i6) {
                    ArrayList arrayList = c2gVar.w;
                    int size = arrayList.size();
                    int i9 = 0;
                    while (i9 < size) {
                        Object obj2 = arrayList.get(i9);
                        i9++;
                        d4g d4gVar = (d4g) obj2;
                        if (d4gVar.hasFocus()) {
                            d4gVar.requestRectangleOnScreen(new Rect(0, 0, d4gVar.getWidth(), d4gVar.getHeight()), true);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }
}
