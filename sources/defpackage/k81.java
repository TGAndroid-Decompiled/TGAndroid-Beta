package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class k81 extends if8 {
    public u99 a;
    public final x81 b;

    public k81(x81 x81Var) {
        this.b = x81Var;
    }

    @Override
    public final pf8 M(s67 s67Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        dma dmaVar;
        u99 listView = this.b.getListView();
        int i2 = 0;
        while (true) {
            if (i2 < listView.getChildCount()) {
                View childAt = listView.getChildAt(i2);
                if (RecyclerView.S(childAt) == i && (childAt instanceof dma)) {
                    dmaVar = (dma) childAt;
                    break;
                }
                i2++;
            } else {
                dmaVar = null;
                break;
            }
        }
        if (dmaVar == null) {
            return null;
        }
        int[] iArr = new int[2];
        dmaVar.getLocationInWindow(iArr);
        pf8 pf8Var = new pf8();
        pf8Var.b = iArr[0];
        pf8Var.c = iArr[1];
        pf8Var.d = this.a;
        ImageReceiver imageReceiver = dmaVar.c;
        pf8Var.a = imageReceiver;
        pf8Var.e = imageReceiver.p();
        pf8Var.k = dmaVar.getScaleX();
        return pf8Var;
    }
}
