package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class g1b extends wt8 {
    public final h1b a;

    public g1b(h1b h1bVar) {
        this.a = h1bVar;
    }

    @Override
    public final boolean K() {
        return true;
    }

    @Override
    public final du8 M(fi7 fi7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver imageReceiver;
        eg2 eg2Var;
        fi7 messageObject;
        j1b j1bVar = this.a.c;
        kza kzaVar = j1bVar.r;
        if (kzaVar != null) {
            int childCount = kzaVar.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = j1bVar.r.getChildAt(i2);
                if ((childAt instanceof eg2) && fi7Var != null && (messageObject = (eg2Var = (eg2) childAt).getMessageObject()) != null && messageObject.i1() == fi7Var.i1()) {
                    ArrayList arrayList = messageObject.s0;
                    if (arrayList != null && i >= 0 && i < arrayList.size()) {
                        imageReceiver = eg2Var.Y1(((Integer) messageObject.s0.get(i)).intValue());
                    } else {
                        imageReceiver = eg2Var.Y1(i);
                    }
                } else {
                    imageReceiver = null;
                }
                if (imageReceiver != null) {
                    int[] iArr = new int[2];
                    childAt.getLocationInWindow(iArr);
                    du8 du8Var = new du8();
                    du8Var.b = iArr[0];
                    du8Var.c = childAt.getPaddingTop() + iArr[1];
                    du8Var.d = j1bVar.r;
                    du8Var.m = null;
                    du8Var.a = imageReceiver;
                    if (z) {
                        du8Var.e = imageReceiver.o();
                    }
                    du8Var.h = imageReceiver.y();
                    du8Var.j = 0;
                    du8Var.i = 0;
                    return du8Var;
                }
            }
        }
        return null;
    }
}
