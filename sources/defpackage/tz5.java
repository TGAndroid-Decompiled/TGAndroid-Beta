package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class tz5 extends LinearLayout {
    public boolean a;
    public final zz5 b;

    public tz5(zz5 zz5Var, Context context) {
        super(context);
        this.b = zz5Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size;
        zz5 zz5Var = this.b;
        ArrayList arrayList = zz5Var.o1;
        if (zz5Var.r1 == 0) {
            int size2 = View.MeasureSpec.getSize(i);
            int M = pl.M(95.0f) * arrayList.size();
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) zz5Var.l1.getLayoutParams();
            if (M > size2) {
                layoutParams.width = -1;
                layoutParams.gravity = 51;
                if (!this.a) {
                    TLRPC.Peer peer = zz5Var.s1;
                    if (peer != null) {
                        arrayList.remove(peer);
                        arrayList.add(0, zz5Var.s1);
                    }
                    this.a = true;
                }
            } else {
                layoutParams.width = -2;
                layoutParams.gravity = 49;
                if (!this.a) {
                    if (zz5Var.s1 != null) {
                        if (arrayList.size() % 2 == 0) {
                            size = Math.max(0, (arrayList.size() / 2) - 1);
                        } else {
                            size = arrayList.size() / 2;
                        }
                        arrayList.remove(zz5Var.s1);
                        arrayList.add(size, zz5Var.s1);
                    }
                    this.a = true;
                }
            }
        }
        super.onMeasure(i, i2);
    }
}
