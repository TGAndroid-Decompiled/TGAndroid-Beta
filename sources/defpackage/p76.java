package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class p76 extends LinearLayout {
    public boolean a;
    public final v76 b;

    public p76(v76 v76Var, Context context) {
        super(context);
        this.b = v76Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size;
        v76 v76Var = this.b;
        ArrayList arrayList = v76Var.r1;
        if (v76Var.u1 == 0) {
            int size2 = View.MeasureSpec.getSize(i);
            int M = cm.M(95.0f) * arrayList.size();
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) v76Var.o1.getLayoutParams();
            if (M > size2) {
                layoutParams.width = -1;
                layoutParams.gravity = 51;
                if (!this.a) {
                    TLRPC.Peer peer = v76Var.v1;
                    if (peer != null) {
                        arrayList.remove(peer);
                        arrayList.add(0, v76Var.v1);
                    }
                    this.a = true;
                }
            } else {
                layoutParams.width = -2;
                layoutParams.gravity = 49;
                if (!this.a) {
                    if (v76Var.v1 != null) {
                        if (arrayList.size() % 2 == 0) {
                            size = Math.max(0, (arrayList.size() / 2) - 1);
                        } else {
                            size = arrayList.size() / 2;
                        }
                        arrayList.remove(v76Var.v1);
                        arrayList.add(size, v76Var.v1);
                    }
                    this.a = true;
                }
            }
        }
        super.onMeasure(i, i2);
    }
}
