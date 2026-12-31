package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class s81 extends ei8 {
    public rb9 a;
    public final e91 b;

    public s81(e91 e91Var) {
        this.b = e91Var;
    }

    @Override
    public final li8 M(z77 z77Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        wla wlaVar;
        rb9 listView = this.b.getListView();
        int i2 = 0;
        while (true) {
            if (i2 < listView.getChildCount()) {
                View childAt = listView.getChildAt(i2);
                if (RecyclerView.U(childAt) == i && (childAt instanceof wla)) {
                    wlaVar = (wla) childAt;
                    break;
                }
                i2++;
            } else {
                wlaVar = null;
                break;
            }
        }
        if (wlaVar == null) {
            return null;
        }
        int[] iArr = new int[2];
        wlaVar.getLocationInWindow(iArr);
        li8 li8Var = new li8();
        li8Var.b = iArr[0];
        li8Var.c = iArr[1];
        li8Var.d = this.a;
        ImageReceiver imageReceiver = wlaVar.c;
        li8Var.a = imageReceiver;
        li8Var.e = imageReceiver.o();
        li8Var.k = wlaVar.getScaleX();
        return li8Var;
    }
}
