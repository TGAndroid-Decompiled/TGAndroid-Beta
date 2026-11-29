package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class fla extends if8 {
    public final gla a;

    public fla(gla glaVar) {
        this.a = glaVar;
    }

    @Override
    public final boolean K() {
        return true;
    }

    @Override
    public final pf8 M(s67 s67Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver imageReceiver;
        bd2 bd2Var;
        s67 messageObject;
        ila ilaVar = this.a.c;
        eja ejaVar = ilaVar.r;
        if (ejaVar != null) {
            int childCount = ejaVar.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = ilaVar.r.getChildAt(i2);
                if ((childAt instanceof bd2) && s67Var != null && (messageObject = (bd2Var = (bd2) childAt).getMessageObject()) != null && messageObject.e1() == s67Var.e1()) {
                    ArrayList arrayList = messageObject.s0;
                    if (arrayList != null && i >= 0 && i < arrayList.size()) {
                        imageReceiver = bd2Var.V1(((Integer) messageObject.s0.get(i)).intValue());
                    } else {
                        imageReceiver = bd2Var.V1(i);
                    }
                } else {
                    imageReceiver = null;
                }
                if (imageReceiver != null) {
                    int[] iArr = new int[2];
                    childAt.getLocationInWindow(iArr);
                    pf8 pf8Var = new pf8();
                    pf8Var.b = iArr[0];
                    pf8Var.c = childAt.getPaddingTop() + iArr[1];
                    pf8Var.d = ilaVar.r;
                    pf8Var.m = null;
                    pf8Var.a = imageReceiver;
                    if (z) {
                        pf8Var.e = imageReceiver.p();
                    }
                    pf8Var.h = imageReceiver.z();
                    pf8Var.j = 0;
                    pf8Var.i = 0;
                    return pf8Var;
                }
            }
        }
        return null;
    }
}
