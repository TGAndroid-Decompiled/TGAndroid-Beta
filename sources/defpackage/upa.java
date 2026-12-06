package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class upa extends qj8 {
    public final vpa a;

    public upa(vpa vpaVar) {
        this.a = vpaVar;
    }

    @Override
    public final boolean K() {
        return true;
    }

    @Override
    public final xj8 M(k97 k97Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver imageReceiver;
        qd2 qd2Var;
        k97 messageObject;
        xpa xpaVar = this.a.c;
        tna tnaVar = xpaVar.r;
        if (tnaVar != null) {
            int childCount = tnaVar.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = xpaVar.r.getChildAt(i2);
                if ((childAt instanceof qd2) && k97Var != null && (messageObject = (qd2Var = (qd2) childAt).getMessageObject()) != null && messageObject.f1() == k97Var.f1()) {
                    ArrayList arrayList = messageObject.s0;
                    if (arrayList != null && i >= 0 && i < arrayList.size()) {
                        imageReceiver = qd2Var.U1(((Integer) messageObject.s0.get(i)).intValue());
                    } else {
                        imageReceiver = qd2Var.U1(i);
                    }
                } else {
                    imageReceiver = null;
                }
                if (imageReceiver != null) {
                    int[] iArr = new int[2];
                    childAt.getLocationInWindow(iArr);
                    xj8 xj8Var = new xj8();
                    xj8Var.b = iArr[0];
                    xj8Var.c = childAt.getPaddingTop() + iArr[1];
                    xj8Var.d = xpaVar.r;
                    xj8Var.m = null;
                    xj8Var.a = imageReceiver;
                    if (z) {
                        xj8Var.e = imageReceiver.p();
                    }
                    xj8Var.h = imageReceiver.z();
                    xj8Var.j = 0;
                    xj8Var.i = 0;
                    return xj8Var;
                }
            }
        }
        return null;
    }
}
