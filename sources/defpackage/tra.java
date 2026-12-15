package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class tra extends ol8 {
    public final ura a;

    public tra(ura uraVar) {
        this.a = uraVar;
    }

    @Override
    public final boolean K() {
        return true;
    }

    @Override
    public final vl8 M(xa7 xa7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver imageReceiver;
        yd2 yd2Var;
        xa7 messageObject;
        wra wraVar = this.a.c;
        qpa qpaVar = wraVar.r;
        if (qpaVar != null) {
            int childCount = qpaVar.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = wraVar.r.getChildAt(i2);
                if ((childAt instanceof yd2) && xa7Var != null && (messageObject = (yd2Var = (yd2) childAt).getMessageObject()) != null && messageObject.f1() == xa7Var.f1()) {
                    ArrayList arrayList = messageObject.s0;
                    if (arrayList != null && i >= 0 && i < arrayList.size()) {
                        imageReceiver = yd2Var.U1(((Integer) messageObject.s0.get(i)).intValue());
                    } else {
                        imageReceiver = yd2Var.U1(i);
                    }
                } else {
                    imageReceiver = null;
                }
                if (imageReceiver != null) {
                    int[] iArr = new int[2];
                    childAt.getLocationInWindow(iArr);
                    vl8 vl8Var = new vl8();
                    vl8Var.b = iArr[0];
                    vl8Var.c = childAt.getPaddingTop() + iArr[1];
                    vl8Var.d = wraVar.r;
                    vl8Var.m = null;
                    vl8Var.a = imageReceiver;
                    if (z) {
                        vl8Var.e = imageReceiver.p();
                    }
                    vl8Var.h = imageReceiver.z();
                    vl8Var.j = 0;
                    vl8Var.i = 0;
                    return vl8Var;
                }
            }
        }
        return null;
    }
}
