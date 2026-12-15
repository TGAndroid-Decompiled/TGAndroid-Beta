package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class i26 extends LinearLayout {
    public boolean a;
    public final o26 b;

    public i26(o26 o26Var, Context context) {
        super(context);
        this.b = o26Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size;
        o26 o26Var = this.b;
        ArrayList arrayList = o26Var.o1;
        if (o26Var.r1 == 0) {
            int size2 = View.MeasureSpec.getSize(i);
            int M = bm.M(95.0f) * arrayList.size();
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) o26Var.l1.getLayoutParams();
            if (M > size2) {
                layoutParams.width = -1;
                layoutParams.gravity = 51;
                if (!this.a) {
                    TLRPC.Peer peer = o26Var.s1;
                    if (peer != null) {
                        arrayList.remove(peer);
                        arrayList.add(0, o26Var.s1);
                    }
                    this.a = true;
                }
            } else {
                layoutParams.width = -2;
                layoutParams.gravity = 49;
                if (!this.a) {
                    if (o26Var.s1 != null) {
                        if (arrayList.size() % 2 == 0) {
                            size = Math.max(0, (arrayList.size() / 2) - 1);
                        } else {
                            size = arrayList.size() / 2;
                        }
                        arrayList.remove(o26Var.s1);
                        arrayList.add(size, o26Var.s1);
                    }
                    this.a = true;
                }
            }
        }
        super.onMeasure(i, i2);
    }
}
