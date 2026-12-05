package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class c06 extends LinearLayout {
    public boolean a;
    public final i06 b;

    public c06(i06 i06Var, Context context) {
        super(context);
        this.b = i06Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size;
        i06 i06Var = this.b;
        ArrayList arrayList = i06Var.o1;
        if (i06Var.r1 == 0) {
            int size2 = View.MeasureSpec.getSize(i);
            int M = pl.M(95.0f) * arrayList.size();
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) i06Var.l1.getLayoutParams();
            if (M > size2) {
                layoutParams.width = -1;
                layoutParams.gravity = 51;
                if (!this.a) {
                    TLRPC.Peer peer = i06Var.s1;
                    if (peer != null) {
                        arrayList.remove(peer);
                        arrayList.add(0, i06Var.s1);
                    }
                    this.a = true;
                }
            } else {
                layoutParams.width = -2;
                layoutParams.gravity = 49;
                if (!this.a) {
                    if (i06Var.s1 != null) {
                        if (arrayList.size() % 2 == 0) {
                            size = Math.max(0, (arrayList.size() / 2) - 1);
                        } else {
                            size = arrayList.size() / 2;
                        }
                        arrayList.remove(i06Var.s1);
                        arrayList.add(size, i06Var.s1);
                    }
                    this.a = true;
                }
            }
        }
        super.onMeasure(i, i2);
    }
}
