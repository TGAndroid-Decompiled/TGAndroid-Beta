package defpackage;

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class rg1 extends qj8 {
    public final dh1 a;

    public rg1(dh1 dh1Var) {
        this.a = dh1Var;
    }

    @Override
    public final xj8 M(k97 k97Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        km1 km1Var;
        k97 messageObject;
        qd2 qd2Var;
        k97 messageObject2;
        dh1 dh1Var = this.a;
        int childCount = dh1Var.w.getChildCount();
        int i2 = 0;
        while (true) {
            ImageReceiver imageReceiver = null;
            if (i2 >= childCount) {
                return null;
            }
            View childAt = dh1Var.w.getChildAt(i2);
            if (childAt instanceof qd2) {
                if (k97Var != null && (messageObject2 = (qd2Var = (qd2) childAt).getMessageObject()) != null && messageObject2.f1() == k97Var.f1()) {
                    imageReceiver = qd2Var.getPhotoImage();
                }
            } else if ((childAt instanceof km1) && (messageObject = (km1Var = (km1) childAt).getMessageObject()) != null) {
                if (k97Var != null) {
                    if (messageObject.f1() == k97Var.f1()) {
                        imageReceiver = km1Var.getPhotoImage();
                    }
                } else if (fileLocation != null && messageObject.p0 != null) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= messageObject.p0.size()) {
                            break;
                        }
                        TLRPC.FileLocation fileLocation2 = ((TLRPC.PhotoSize) messageObject.p0.get(i3)).location;
                        if (fileLocation2.volume_id == fileLocation.volume_id && fileLocation2.local_id == fileLocation.local_id) {
                            imageReceiver = km1Var.getPhotoImage();
                            break;
                        }
                        i3++;
                    }
                }
            }
            if (imageReceiver != null) {
                int[] iArr = new int[2];
                childAt.getLocationInWindow(iArr);
                xj8 xj8Var = new xj8();
                xj8Var.b = iArr[0];
                xj8Var.c = iArr[1];
                xj8Var.d = dh1Var.w;
                xj8Var.a = imageReceiver;
                xj8Var.e = imageReceiver.p();
                xj8Var.h = imageReceiver.z();
                xj8Var.l = true;
                return xj8Var;
            }
            i2++;
        }
    }
}
