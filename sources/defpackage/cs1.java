package defpackage;

import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class cs1 extends mi9 {
    public final zv1 a;

    public cs1(zv1 zv1Var) {
        this.a = zv1Var;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, zi9 zi9Var) {
        float[] fArr;
        iu1 iu1Var;
        fc7 fc7Var;
        boolean z;
        boolean z2;
        int i;
        int i2 = 0;
        rect.bottom = 0;
        rect.top = 0;
        boolean z3 = view instanceof im1;
        zv1 zv1Var = this.a;
        if (z3 && zv1Var.R7()) {
            int M = bm.M(2.0f);
            rect.bottom = M;
            rect.top = M;
        } else if (view instanceof yd2) {
            yd2 yd2Var = (yd2) view;
            if (zv1Var.R7() && (iu1Var = zv1Var.E0) != null) {
                ArrayList G = iu1Var.G();
                int U = RecyclerView.U(view) - zv1Var.E0.K;
                boolean z4 = true;
                if (U >= 0 && (i = U + 1) < G.size()) {
                    fc7Var = (fc7) G.get(i);
                } else {
                    fc7Var = null;
                }
                if (fc7Var != null && !fc7Var.l0 && fc7Var.Y3()) {
                    z = true;
                } else {
                    z = false;
                }
                yd2Var.setCompactAfterOwn(z);
                if (fc7Var != null && !fc7Var.l0 && !(fc7Var.k instanceof TLRPC.TL_messageService)) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                yd2Var.setCompactAfterService(z2);
                if (fc7Var == null || fc7Var.D != 6) {
                    z4 = false;
                }
                yd2Var.setCompactAfterUnread(z4);
            }
            rect.top = yd2Var.getCompactMessageSpacing();
            ac7 currentMessagesGroup = yd2Var.getCurrentMessagesGroup();
            if (currentMessagesGroup != null) {
                ArrayList arrayList = currentMessagesGroup.e;
                xb7 currentPosition = yd2Var.getCurrentPosition();
                if (currentPosition != null && currentPosition.m != null) {
                    Point point = bm.q;
                    float max = Math.max(point.x, point.y) * 0.5f;
                    int extraInsetHeight = yd2Var.getExtraInsetHeight();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= currentPosition.m.length) {
                            break;
                        }
                        extraInsetHeight += (int) Math.ceil(fArr[i3] * max);
                        i3++;
                    }
                    int round = (Math.round(bm.p * 7.0f) * (currentPosition.d - currentPosition.c)) + extraInsetHeight;
                    int size = arrayList.size();
                    while (true) {
                        if (i2 < size) {
                            xb7 xb7Var = (xb7) arrayList.get(i2);
                            byte b = xb7Var.c;
                            byte b2 = currentPosition.c;
                            if (b == b2 && ((xb7Var.a != currentPosition.a || xb7Var.b != currentPosition.b || b != b2 || xb7Var.d != currentPosition.d) && b == b2)) {
                                round = nu9.f(4.0f, (int) Math.ceil(max * xb7Var.f), round);
                                break;
                            }
                            i2++;
                        } else {
                            break;
                        }
                    }
                    rect.bottom = -round;
                }
            }
        }
    }
}
