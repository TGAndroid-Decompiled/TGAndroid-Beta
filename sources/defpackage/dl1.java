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
                qz4 qz4Var = (qz4) obj;
                if (i4 - i2 != i8 - i6) {
                    gl.d3(new fz4(qz4Var, (byte) 2));
                    return;
                }
                return;
            case 4:
                ix5 ix5Var = (ix5) obj;
                if (ix5Var.G()) {
                    ix5Var.R();
                    return;
                }
                return;
            case 5:
                ((t06) obj).d();
                return;
            case 6:
                ((pa8) obj).run();
                return;
            case 7:
                ((is9) obj).a0();
                return;
            case 8:
                ((qga) obj).o0();
                return;
            case 9:
                v8b v8bVar = (v8b) obj;
                s59 s59Var = v8bVar.h;
                if (s59Var != null && s59Var.getLayout() != null) {
                    v8bVar.G = s59Var.getLayout().getLineWidth(0);
                    return;
                }
                return;
            case 10:
                hyc hycVar = (hyc) obj;
                if (i3 - i != i7 - i5 || i4 - i2 != i8 - i6) {
                    for (gyc gycVar : hycVar.f.values()) {
                        gycVar.K = false;
                    }
                    hycVar.h0();
                    return;
                }
                return;
            default:
                lyc lycVar = (lyc) obj;
                if (i4 - i2 < i8 - i6) {
                    ArrayList arrayList = lycVar.w;
                    int size = arrayList.size();
                    int i9 = 0;
                    while (i9 < size) {
                        Object obj2 = arrayList.get(i9);
                        i9++;
                        p0d p0dVar = (p0d) obj2;
                        if (p0dVar.hasFocus()) {
                            p0dVar.requestRectangleOnScreen(new Rect(0, 0, p0dVar.getWidth(), p0dVar.getHeight()), true);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }
}
