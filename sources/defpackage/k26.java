package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class k26 extends LinearLayout {
    public boolean a;
    public final q26 b;

    public k26(q26 q26Var, Context context) {
        super(context);
        this.b = q26Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size;
        q26 q26Var = this.b;
        ArrayList arrayList = q26Var.o1;
        if (q26Var.r1 == 0) {
            int size2 = View.MeasureSpec.getSize(i);
            int M = bm.M(95.0f) * arrayList.size();
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) q26Var.l1.getLayoutParams();
            if (M > size2) {
                layoutParams.width = -1;
                layoutParams.gravity = 51;
                if (!this.a) {
                    TLRPC.Peer peer = q26Var.s1;
                    if (peer != null) {
                        arrayList.remove(peer);
                        arrayList.add(0, q26Var.s1);
                    }
                    this.a = true;
                }
            } else {
                layoutParams.width = -2;
                layoutParams.gravity = 49;
                if (!this.a) {
                    if (q26Var.s1 != null) {
                        if (arrayList.size() % 2 == 0) {
                            size = Math.max(0, (arrayList.size() / 2) - 1);
                        } else {
                            size = arrayList.size() / 2;
                        }
                        arrayList.remove(q26Var.s1);
                        arrayList.add(size, q26Var.s1);
                    }
                    this.a = true;
                }
            }
        }
        super.onMeasure(i, i2);
    }
}
