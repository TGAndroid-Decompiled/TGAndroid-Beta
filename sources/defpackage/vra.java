package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class vra extends zm8 {
    public final wra a;

    public vra(wra wraVar) {
        this.a = wraVar;
    }

    @Override
    public final boolean K() {
        return true;
    }

    @Override
    public final gn8 M(dc7 dc7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver imageReceiver;
        pd2 pd2Var;
        dc7 messageObject;
        xra xraVar = this.a.c;
        kqa kqaVar = xraVar.r;
        if (kqaVar != null) {
            int childCount = kqaVar.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = xraVar.r.getChildAt(i2);
                if ((childAt instanceof pd2) && dc7Var != null && (messageObject = (pd2Var = (pd2) childAt).getMessageObject()) != null && messageObject.j1() == dc7Var.j1()) {
                    ArrayList arrayList = messageObject.s0;
                    if (arrayList != null && i >= 0 && i < arrayList.size()) {
                        imageReceiver = pd2Var.b2(((Integer) messageObject.s0.get(i)).intValue());
                    } else {
                        imageReceiver = pd2Var.b2(i);
                    }
                } else {
                    imageReceiver = null;
                }
                if (imageReceiver != null) {
                    int[] iArr = new int[2];
                    childAt.getLocationInWindow(iArr);
                    gn8 gn8Var = new gn8();
                    gn8Var.b = iArr[0];
                    gn8Var.c = childAt.getPaddingTop() + iArr[1];
                    gn8Var.d = xraVar.r;
                    gn8Var.m = null;
                    gn8Var.a = imageReceiver;
                    if (z) {
                        gn8Var.e = imageReceiver.o();
                    }
                    gn8Var.h = imageReceiver.y();
                    gn8Var.j = 0;
                    gn8Var.i = 0;
                    return gn8Var;
                }
            }
        }
        return null;
    }
}
