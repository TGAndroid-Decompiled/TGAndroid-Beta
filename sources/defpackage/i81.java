package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class i81 extends ai8 {
    public lc9 a;
    public final u81 b;

    public i81(u81 u81Var) {
        this.b = u81Var;
    }

    @Override
    public final hi8 M(s87 s87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        xoa xoaVar;
        lc9 listView = this.b.getListView();
        int i2 = 0;
        while (true) {
            if (i2 < listView.getChildCount()) {
                View childAt = listView.getChildAt(i2);
                if (RecyclerView.S(childAt) == i && (childAt instanceof xoa)) {
                    xoaVar = (xoa) childAt;
                    break;
                }
                i2++;
            } else {
                xoaVar = null;
                break;
            }
        }
        if (xoaVar == null) {
            return null;
        }
        int[] iArr = new int[2];
        xoaVar.getLocationInWindow(iArr);
        hi8 hi8Var = new hi8();
        hi8Var.b = iArr[0];
        hi8Var.c = iArr[1];
        hi8Var.d = this.a;
        ImageReceiver imageReceiver = xoaVar.c;
        hi8Var.a = imageReceiver;
        hi8Var.e = imageReceiver.p();
        hi8Var.k = xoaVar.getScaleX();
        return hi8Var;
    }
}
