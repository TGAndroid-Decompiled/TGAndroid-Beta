package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class u86 extends LinearLayout {
    public boolean a;
    public final a96 b;

    public u86(a96 a96Var, Context context) {
        super(context);
        this.b = a96Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size;
        a96 a96Var = this.b;
        ArrayList arrayList = a96Var.r1;
        if (a96Var.u1 == 0) {
            int size2 = View.MeasureSpec.getSize(i);
            int M = cn.M(95.0f) * arrayList.size();
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) a96Var.o1.getLayoutParams();
            if (M > size2) {
                layoutParams.width = -1;
                layoutParams.gravity = 51;
                if (!this.a) {
                    TLRPC.Peer peer = a96Var.v1;
                    if (peer != null) {
                        arrayList.remove(peer);
                        arrayList.add(0, a96Var.v1);
                    }
                    this.a = true;
                }
            } else {
                layoutParams.width = -2;
                layoutParams.gravity = 49;
                if (!this.a) {
                    if (a96Var.v1 != null) {
                        if (arrayList.size() % 2 == 0) {
                            size = Math.max(0, (arrayList.size() / 2) - 1);
                        } else {
                            size = arrayList.size() / 2;
                        }
                        arrayList.remove(a96Var.v1);
                        arrayList.add(size, a96Var.v1);
                    }
                    this.a = true;
                }
            }
        }
        super.onMeasure(i, i2);
    }
}
