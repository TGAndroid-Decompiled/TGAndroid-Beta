package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class n91 extends js8 {
    public bn9 a;
    public final aa1 b;

    public n91(aa1 aa1Var) {
        this.b = aa1Var;
    }

    @Override
    public final qs8 M(ug7 ug7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        p0b p0bVar;
        bn9 listView = this.b.getListView();
        int i2 = 0;
        while (true) {
            if (i2 < listView.getChildCount()) {
                View childAt = listView.getChildAt(i2);
                if (RecyclerView.U(childAt) == i && (childAt instanceof p0b)) {
                    p0bVar = (p0b) childAt;
                    break;
                }
                i2++;
            } else {
                p0bVar = null;
                break;
            }
        }
        if (p0bVar == null) {
            return null;
        }
        int[] iArr = new int[2];
        p0bVar.getLocationInWindow(iArr);
        qs8 qs8Var = new qs8();
        qs8Var.b = iArr[0];
        qs8Var.c = iArr[1];
        qs8Var.d = this.a;
        ImageReceiver imageReceiver = p0bVar.c;
        qs8Var.a = imageReceiver;
        qs8Var.e = imageReceiver.o();
        qs8Var.k = p0bVar.getScaleX();
        return qs8Var;
    }
}
