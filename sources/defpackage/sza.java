package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class sza extends js8 {
    public final tza a;

    public sza(tza tzaVar) {
        this.a = tzaVar;
    }

    @Override
    public final boolean K() {
        return true;
    }

    @Override
    public final qs8 M(ug7 ug7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver imageReceiver;
        bf2 bf2Var;
        ug7 messageObject;
        vza vzaVar = this.a.c;
        txa txaVar = vzaVar.r;
        if (txaVar != null) {
            int childCount = txaVar.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = vzaVar.r.getChildAt(i2);
                if ((childAt instanceof bf2) && ug7Var != null && (messageObject = (bf2Var = (bf2) childAt).getMessageObject()) != null && messageObject.f1() == ug7Var.f1()) {
                    ArrayList arrayList = messageObject.s0;
                    if (arrayList != null && i >= 0 && i < arrayList.size()) {
                        imageReceiver = bf2Var.V1(((Integer) messageObject.s0.get(i)).intValue());
                    } else {
                        imageReceiver = bf2Var.V1(i);
                    }
                } else {
                    imageReceiver = null;
                }
                if (imageReceiver != null) {
                    int[] iArr = new int[2];
                    childAt.getLocationInWindow(iArr);
                    qs8 qs8Var = new qs8();
                    qs8Var.b = iArr[0];
                    qs8Var.c = childAt.getPaddingTop() + iArr[1];
                    qs8Var.d = vzaVar.r;
                    qs8Var.m = null;
                    qs8Var.a = imageReceiver;
                    if (z) {
                        qs8Var.e = imageReceiver.o();
                    }
                    qs8Var.h = imageReceiver.y();
                    qs8Var.j = 0;
                    qs8Var.i = 0;
                    return qs8Var;
                }
            }
        }
        return null;
    }
}
