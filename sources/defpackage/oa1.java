package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class oa1 extends wt8 {
    public uo9 a;
    public final ab1 b;

    public oa1(ab1 ab1Var) {
        this.b = ab1Var;
    }

    @Override
    public final du8 M(fi7 fi7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        d2b d2bVar;
        uo9 listView = this.b.getListView();
        int i2 = 0;
        while (true) {
            if (i2 < listView.getChildCount()) {
                View childAt = listView.getChildAt(i2);
                if (RecyclerView.U(childAt) == i && (childAt instanceof d2b)) {
                    d2bVar = (d2b) childAt;
                    break;
                }
                i2++;
            } else {
                d2bVar = null;
                break;
            }
        }
        if (d2bVar == null) {
            return null;
        }
        int[] iArr = new int[2];
        d2bVar.getLocationInWindow(iArr);
        du8 du8Var = new du8();
        du8Var.b = iArr[0];
        du8Var.c = iArr[1];
        du8Var.d = this.a;
        ImageReceiver imageReceiver = d2bVar.c;
        du8Var.a = imageReceiver;
        du8Var.e = imageReceiver.o();
        du8Var.k = d2bVar.getScaleX();
        return du8Var;
    }
}
