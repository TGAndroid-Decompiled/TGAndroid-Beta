package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class o81 extends qj8 {
    public ce9 a;
    public final a91 b;

    public o81(a91 a91Var) {
        this.b = a91Var;
    }

    @Override
    public final xj8 M(k97 k97Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        sqa sqaVar;
        ce9 listView = this.b.getListView();
        int i2 = 0;
        while (true) {
            if (i2 < listView.getChildCount()) {
                View childAt = listView.getChildAt(i2);
                if (RecyclerView.S(childAt) == i && (childAt instanceof sqa)) {
                    sqaVar = (sqa) childAt;
                    break;
                }
                i2++;
            } else {
                sqaVar = null;
                break;
            }
        }
        if (sqaVar == null) {
            return null;
        }
        int[] iArr = new int[2];
        sqaVar.getLocationInWindow(iArr);
        xj8 xj8Var = new xj8();
        xj8Var.b = iArr[0];
        xj8Var.c = iArr[1];
        xj8Var.d = this.a;
        ImageReceiver imageReceiver = sqaVar.c;
        xj8Var.a = imageReceiver;
        xj8Var.e = imageReceiver.p();
        xj8Var.k = sqaVar.getScaleX();
        return xj8Var;
    }
}
