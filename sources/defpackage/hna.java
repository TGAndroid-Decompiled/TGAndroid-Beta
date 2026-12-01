package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class hna extends hh8 {
    public final ina a;

    public hna(ina inaVar) {
        this.a = inaVar;
    }

    @Override
    public final boolean K() {
        return true;
    }

    @Override
    public final oh8 M(z77 z77Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver imageReceiver;
        yc2 yc2Var;
        z77 messageObject;
        kna knaVar = this.a.c;
        gla glaVar = knaVar.r;
        if (glaVar != null) {
            int childCount = glaVar.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = knaVar.r.getChildAt(i2);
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
                    oh8 oh8Var = new oh8();
                    oh8Var.b = iArr[0];
                    oh8Var.c = childAt.getPaddingTop() + iArr[1];
                    oh8Var.d = knaVar.r;
                    oh8Var.m = null;
                    oh8Var.a = imageReceiver;
                    if (z) {
                        oh8Var.e = imageReceiver.p();
                    }
                    oh8Var.h = imageReceiver.z();
                    oh8Var.j = 0;
                    oh8Var.i = 0;
                    return oh8Var;
                }
            }
        }
        return null;
    }
}
