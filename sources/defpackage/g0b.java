package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class g0b extends ws8 {
    public final h0b a;

    public g0b(h0b h0bVar) {
        this.a = h0bVar;
    }

    @Override
    public final boolean K() {
        return true;
    }

    @Override
    public final dt8 M(qh7 qh7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver imageReceiver;
        dg2 dg2Var;
        qh7 messageObject;
        j0b j0bVar = this.a.c;
        kya kyaVar = j0bVar.r;
        if (kyaVar != null) {
            int childCount = kyaVar.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = j0bVar.r.getChildAt(i2);
                if ((childAt instanceof dg2) && qh7Var != null && (messageObject = (dg2Var = (dg2) childAt).getMessageObject()) != null && messageObject.i1() == qh7Var.i1()) {
                    ArrayList arrayList = messageObject.s0;
                    if (arrayList != null && i >= 0 && i < arrayList.size()) {
                        imageReceiver = dg2Var.Y1(((Integer) messageObject.s0.get(i)).intValue());
                    } else {
                        imageReceiver = dg2Var.Y1(i);
                    }
                } else {
                    imageReceiver = null;
                }
                if (imageReceiver != null) {
                    int[] iArr = new int[2];
                    childAt.getLocationInWindow(iArr);
                    dt8 dt8Var = new dt8();
                    dt8Var.b = iArr[0];
                    dt8Var.c = childAt.getPaddingTop() + iArr[1];
                    dt8Var.d = j0bVar.r;
                    dt8Var.m = null;
                    dt8Var.a = imageReceiver;
                    if (z) {
                        dt8Var.e = imageReceiver.o();
                    }
                    dt8Var.h = imageReceiver.y();
                    dt8Var.j = 0;
                    dt8Var.i = 0;
                    return dt8Var;
                }
            }
        }
        return null;
    }
}
