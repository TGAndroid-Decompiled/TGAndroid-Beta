package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class ma1 extends ws8 {
    public un9 a;
    public final ya1 b;

    public ma1(ya1 ya1Var) {
        this.b = ya1Var;
    }

    @Override
    public final dt8 M(qh7 qh7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        d1b d1bVar;
        un9 listView = this.b.getListView();
        int i2 = 0;
        while (true) {
            if (i2 < listView.getChildCount()) {
                View childAt = listView.getChildAt(i2);
                if (RecyclerView.U(childAt) == i && (childAt instanceof d1b)) {
                    d1bVar = (d1b) childAt;
                    break;
                }
                i2++;
            } else {
                d1bVar = null;
                break;
            }
        }
        if (d1bVar == null) {
            return null;
        }
        int[] iArr = new int[2];
        d1bVar.getLocationInWindow(iArr);
        dt8 dt8Var = new dt8();
        dt8Var.b = iArr[0];
        dt8Var.c = iArr[1];
        dt8Var.d = this.a;
        ImageReceiver imageReceiver = d1bVar.c;
        dt8Var.a = imageReceiver;
        dt8Var.e = imageReceiver.o();
        dt8Var.k = d1bVar.getScaleX();
        return dt8Var;
    }
}
