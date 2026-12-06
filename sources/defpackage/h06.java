package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class h06 extends LinearLayout {
    public boolean a;
    public final n06 b;

    public h06(n06 n06Var, Context context) {
        super(context);
        this.b = n06Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size;
        n06 n06Var = this.b;
        ArrayList arrayList = n06Var.o1;
        if (n06Var.r1 == 0) {
            int size2 = View.MeasureSpec.getSize(i);
            int M = ul.M(95.0f) * arrayList.size();
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) n06Var.l1.getLayoutParams();
            if (M > size2) {
                layoutParams.width = -1;
                layoutParams.gravity = 51;
                if (!this.a) {
                    TLRPC.Peer peer = n06Var.s1;
                    if (peer != null) {
                        arrayList.remove(peer);
                        arrayList.add(0, n06Var.s1);
                    }
                    this.a = true;
                }
            } else {
                layoutParams.width = -2;
                layoutParams.gravity = 49;
                if (!this.a) {
                    if (n06Var.s1 != null) {
                        if (arrayList.size() % 2 == 0) {
                            size = Math.max(0, (arrayList.size() / 2) - 1);
                        } else {
                            size = arrayList.size() / 2;
                        }
                        arrayList.remove(n06Var.s1);
                        arrayList.add(size, n06Var.s1);
                    }
                    this.a = true;
                }
            }
        }
        super.onMeasure(i, i2);
    }
}
