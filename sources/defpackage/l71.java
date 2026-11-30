package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class l71 extends gg8 {
    public ra9 a;
    public final x71 b;

    public l71(x71 x71Var) {
        this.b = x71Var;
    }

    @Override
    public final ng8 M(a77 a77Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        cna cnaVar;
        ra9 listView = this.b.getListView();
        int i2 = 0;
        while (true) {
            if (i2 < listView.getChildCount()) {
                View childAt = listView.getChildAt(i2);
                if (RecyclerView.S(childAt) == i && (childAt instanceof cna)) {
                    cnaVar = (cna) childAt;
                    break;
                }
                i2++;
            } else {
                cnaVar = null;
                break;
            }
        }
        if (cnaVar == null) {
            return null;
        }
        int[] iArr = new int[2];
        cnaVar.getLocationInWindow(iArr);
        ng8 ng8Var = new ng8();
        ng8Var.b = iArr[0];
        ng8Var.c = iArr[1];
        ng8Var.d = this.a;
        ImageReceiver imageReceiver = cnaVar.c;
        ng8Var.a = imageReceiver;
        ng8Var.e = imageReceiver.p();
        ng8Var.k = cnaVar.getScaleX();
        return ng8Var;
    }
}
