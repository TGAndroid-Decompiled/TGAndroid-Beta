package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class rx5 extends LinearLayout {
    public boolean a;
    public final xx5 b;

    public rx5(xx5 xx5Var, Context context) {
        super(context);
        this.b = xx5Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size;
        xx5 xx5Var = this.b;
        ArrayList arrayList = xx5Var.s1;
        if (xx5Var.v1 == 0) {
            int size2 = View.MeasureSpec.getSize(i);
            int L = hm.L(95.0f) * arrayList.size();
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) xx5Var.p1.getLayoutParams();
            if (L > size2) {
                layoutParams.width = -1;
                layoutParams.gravity = 51;
                if (!this.a) {
                    TLRPC.Peer peer = xx5Var.w1;
                    if (peer != null) {
                        arrayList.remove(peer);
                        arrayList.add(0, xx5Var.w1);
                    }
                    this.a = true;
                }
            } else {
                layoutParams.width = -2;
                layoutParams.gravity = 49;
                if (!this.a) {
                    if (xx5Var.w1 != null) {
                        if (arrayList.size() % 2 == 0) {
                            size = Math.max(0, (arrayList.size() / 2) - 1);
                        } else {
                            size = arrayList.size() / 2;
                        }
                        arrayList.remove(xx5Var.w1);
                        arrayList.add(size, xx5Var.w1);
                    }
                    this.a = true;
                }
            }
        }
        super.onMeasure(i, i2);
    }
}
