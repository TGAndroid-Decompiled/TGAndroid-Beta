package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class kna extends lh8 {
    public final lna a;

    public kna(lna lnaVar) {
        this.a = lnaVar;
    }

    @Override
    public final boolean K() {
        return true;
    }

    @Override
    public final sh8 M(z77 z77Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver imageReceiver;
        yc2 yc2Var;
        z77 messageObject;
        nna nnaVar = this.a.c;
        jla jlaVar = nnaVar.r;
        if (jlaVar != null) {
            int childCount = jlaVar.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = nnaVar.r.getChildAt(i2);
                if ((childAt instanceof yc2) && z77Var != null && (messageObject = (yc2Var = (yc2) childAt).getMessageObject()) != null && messageObject.e1() == z77Var.e1()) {
                    ArrayList arrayList = messageObject.s0;
                    if (arrayList != null && i >= 0 && i < arrayList.size()) {
                        imageReceiver = yc2Var.V1(((Integer) messageObject.s0.get(i)).intValue());
                    } else {
                        imageReceiver = yc2Var.V1(i);
                    }
                } else {
                    imageReceiver = null;
                }
                if (imageReceiver != null) {
                    int[] iArr = new int[2];
                    childAt.getLocationInWindow(iArr);
                    sh8 sh8Var = new sh8();
                    sh8Var.b = iArr[0];
                    sh8Var.c = childAt.getPaddingTop() + iArr[1];
                    sh8Var.d = nnaVar.r;
                    sh8Var.m = null;
                    sh8Var.a = imageReceiver;
                    if (z) {
                        sh8Var.e = imageReceiver.p();
                    }
                    sh8Var.h = imageReceiver.z();
                    sh8Var.j = 0;
                    sh8Var.i = 0;
                    return sh8Var;
                }
            }
        }
        return null;
    }
}
