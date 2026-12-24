package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class v26 extends LinearLayout {
    public boolean a;
    public final b36 b;

    public v26(b36 b36Var, Context context) {
        super(context);
        this.b = b36Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size;
        b36 b36Var = this.b;
        ArrayList arrayList = b36Var.o1;
        if (b36Var.r1 == 0) {
            int size2 = View.MeasureSpec.getSize(i);
            int M = bm.M(95.0f) * arrayList.size();
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) b36Var.l1.getLayoutParams();
            if (M > size2) {
                layoutParams.width = -1;
                layoutParams.gravity = 51;
                if (!this.a) {
                    TLRPC.Peer peer = b36Var.s1;
                    if (peer != null) {
                        arrayList.remove(peer);
                        arrayList.add(0, b36Var.s1);
                    }
                    this.a = true;
                }
            } else {
                layoutParams.width = -2;
                layoutParams.gravity = 49;
                if (!this.a) {
                    if (b36Var.s1 != null) {
                        if (arrayList.size() % 2 == 0) {
                            size = Math.max(0, (arrayList.size() / 2) - 1);
                        } else {
                            size = arrayList.size() / 2;
                        }
                        arrayList.remove(b36Var.s1);
                        arrayList.add(size, b36Var.s1);
                    }
                    this.a = true;
                }
            }
        }
        super.onMeasure(i, i2);
    }
}
