package defpackage;

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class ni1 extends ws8 {
    public final yi1 a;

    public ni1(yi1 yi1Var) {
        this.a = yi1Var;
    }

    @Override
    public final dt8 M(qh7 qh7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        do1 do1Var;
        qh7 messageObject;
        dg2 dg2Var;
        qh7 messageObject2;
        yi1 yi1Var = this.a;
        int childCount = yi1Var.w.getChildCount();
        int i2 = 0;
        while (true) {
            ImageReceiver imageReceiver = null;
            if (i2 >= childCount) {
                return null;
            }
            View childAt = yi1Var.w.getChildAt(i2);
            if (childAt instanceof dg2) {
                if (qh7Var != null && (messageObject2 = (dg2Var = (dg2) childAt).getMessageObject()) != null && messageObject2.i1() == qh7Var.i1()) {
                    imageReceiver = dg2Var.getPhotoImage();
                }
            } else if ((childAt instanceof do1) && (messageObject = (do1Var = (do1) childAt).getMessageObject()) != null) {
                if (qh7Var != null) {
                    if (messageObject.i1() == qh7Var.i1()) {
                        imageReceiver = do1Var.getPhotoImage();
                    }
                } else if (fileLocation != null && messageObject.p0 != null) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= messageObject.p0.size()) {
                            break;
                        }
                        TLRPC.FileLocation fileLocation2 = ((TLRPC.PhotoSize) messageObject.p0.get(i3)).location;
                        if (fileLocation2.volume_id == fileLocation.volume_id && fileLocation2.local_id == fileLocation.local_id) {
                            imageReceiver = do1Var.getPhotoImage();
                            break;
                        }
                        i3++;
                    }
                }
            }
            if (imageReceiver != null) {
                int[] iArr = new int[2];
                childAt.getLocationInWindow(iArr);
                dt8 dt8Var = new dt8();
                dt8Var.b = iArr[0];
                dt8Var.c = iArr[1];
                dt8Var.d = yi1Var.w;
                dt8Var.a = imageReceiver;
                dt8Var.e = imageReceiver.o();
                dt8Var.h = imageReceiver.y();
                dt8Var.l = true;
                return dt8Var;
            }
            i2++;
        }
    }
}
