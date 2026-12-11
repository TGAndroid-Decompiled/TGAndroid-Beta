package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class kqa extends nk8 {
    public final lqa a;

    public kqa(lqa lqaVar) {
        this.a = lqaVar;
    }

    @Override
    public final boolean K() {
        return true;
    }

    @Override
    public final vk8 M(ca7 ca7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver imageReceiver;
        td2 td2Var;
        ca7 messageObject;
        nqa nqaVar = this.a.c;
        hoa hoaVar = nqaVar.r;
        if (hoaVar != null) {
            int childCount = hoaVar.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = nqaVar.r.getChildAt(i2);
                if ((childAt instanceof td2) && ca7Var != null && (messageObject = (td2Var = (td2) childAt).getMessageObject()) != null && messageObject.f1() == ca7Var.f1()) {
                    ArrayList arrayList = messageObject.s0;
                    if (arrayList != null && i >= 0 && i < arrayList.size()) {
                        imageReceiver = td2Var.X1(((Integer) messageObject.s0.get(i)).intValue());
                    } else {
                        imageReceiver = td2Var.X1(i);
                    }
                } else {
                    imageReceiver = null;
                }
                if (imageReceiver != null) {
                    int[] iArr = new int[2];
                    childAt.getLocationInWindow(iArr);
                    vk8 vk8Var = new vk8();
                    vk8Var.b = iArr[0];
                    vk8Var.c = childAt.getPaddingTop() + iArr[1];
                    vk8Var.d = nqaVar.r;
                    vk8Var.m = null;
                    vk8Var.a = imageReceiver;
                    if (z) {
                        vk8Var.e = imageReceiver.p();
                    }
                    vk8Var.h = imageReceiver.z();
                    vk8Var.j = 0;
                    vk8Var.i = 0;
                    return vk8Var;
                }
            }
        }
        return null;
    }
}
