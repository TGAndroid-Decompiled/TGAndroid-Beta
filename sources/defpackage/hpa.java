package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class hpa extends ij8 {
    public final ipa a;

    public hpa(ipa ipaVar) {
        this.a = ipaVar;
    }

    @Override
    public final boolean K() {
        return true;
    }

    @Override
    public final pj8 M(e97 e97Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver imageReceiver;
        ld2 ld2Var;
        e97 messageObject;
        kpa kpaVar = this.a.c;
        hna hnaVar = kpaVar.r;
        if (hnaVar != null) {
            int childCount = hnaVar.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = kpaVar.r.getChildAt(i2);
                if ((childAt instanceof ld2) && e97Var != null && (messageObject = (ld2Var = (ld2) childAt).getMessageObject()) != null && messageObject.f1() == e97Var.f1()) {
                    ArrayList arrayList = messageObject.s0;
                    if (arrayList != null && i >= 0 && i < arrayList.size()) {
                        imageReceiver = ld2Var.V1(((Integer) messageObject.s0.get(i)).intValue());
                    } else {
                        imageReceiver = ld2Var.V1(i);
                    }
                } else {
                    imageReceiver = null;
                }
                if (imageReceiver != null) {
                    int[] iArr = new int[2];
                    childAt.getLocationInWindow(iArr);
                    pj8 pj8Var = new pj8();
                    pj8Var.b = iArr[0];
                    pj8Var.c = childAt.getPaddingTop() + iArr[1];
                    pj8Var.d = kpaVar.r;
                    pj8Var.m = null;
                    pj8Var.a = imageReceiver;
                    if (z) {
                        pj8Var.e = imageReceiver.p();
                    }
                    pj8Var.h = imageReceiver.z();
                    pj8Var.j = 0;
                    pj8Var.i = 0;
                    return pj8Var;
                }
            }
        }
        return null;
    }
}
