package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class rz5 extends LinearLayout {
    public boolean a;
    public final xz5 b;

    public rz5(xz5 xz5Var, Context context) {
        super(context);
        this.b = xz5Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size;
        xz5 xz5Var = this.b;
        ArrayList arrayList = xz5Var.o1;
        if (xz5Var.r1 == 0) {
            int size2 = View.MeasureSpec.getSize(i);
            int M = ol.M(95.0f) * arrayList.size();
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) xz5Var.l1.getLayoutParams();
            if (M > size2) {
                layoutParams.width = -1;
                layoutParams.gravity = 51;
                if (!this.a) {
                    TLRPC.Peer peer = xz5Var.s1;
                    if (peer != null) {
                        arrayList.remove(peer);
                        arrayList.add(0, xz5Var.s1);
                    }
                    this.a = true;
                }
            } else {
                layoutParams.width = -2;
                layoutParams.gravity = 49;
                if (!this.a) {
                    if (xz5Var.s1 != null) {
                        if (arrayList.size() % 2 == 0) {
                            size = Math.max(0, (arrayList.size() / 2) - 1);
                        } else {
                            size = arrayList.size() / 2;
                        }
                        arrayList.remove(xz5Var.s1);
                        arrayList.add(size, xz5Var.s1);
                    }
                    this.a = true;
                }
            }
        }
        super.onMeasure(i, i2);
    }
}
