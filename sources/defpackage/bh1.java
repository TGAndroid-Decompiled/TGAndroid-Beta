package defpackage;

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class bh1 extends zm8 {
    public final kh1 a;

    public bh1(kh1 kh1Var) {
        this.a = kh1Var;
    }

    @Override
    public final gn8 M(dc7 dc7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        pm1 pm1Var;
        dc7 messageObject;
        pd2 pd2Var;
        dc7 messageObject2;
        kh1 kh1Var = this.a;
        int childCount = kh1Var.w.getChildCount();
        int i2 = 0;
        while (true) {
            ImageReceiver imageReceiver = null;
            if (i2 >= childCount) {
                return null;
            }
            View childAt = kh1Var.w.getChildAt(i2);
            if (childAt instanceof pd2) {
                if (dc7Var != null && (messageObject2 = (pd2Var = (pd2) childAt).getMessageObject()) != null && messageObject2.j1() == dc7Var.j1()) {
                    imageReceiver = pd2Var.getPhotoImage();
                }
            } else if ((childAt instanceof pm1) && (messageObject = (pm1Var = (pm1) childAt).getMessageObject()) != null) {
                if (dc7Var != null) {
                    if (messageObject.j1() == dc7Var.j1()) {
                        imageReceiver = pm1Var.getPhotoImage();
                    }
                } else if (fileLocation != null && messageObject.p0 != null) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= messageObject.p0.size()) {
                            break;
                        }
                        TLRPC.FileLocation fileLocation2 = ((TLRPC.PhotoSize) messageObject.p0.get(i3)).location;
                        if (fileLocation2.volume_id == fileLocation.volume_id && fileLocation2.local_id == fileLocation.local_id) {
                            imageReceiver = pm1Var.getPhotoImage();
                            break;
                        }
                        i3++;
                    }
                }
            }
            if (imageReceiver != null) {
                int[] iArr = new int[2];
                childAt.getLocationInWindow(iArr);
                gn8 gn8Var = new gn8();
                gn8Var.b = iArr[0];
                gn8Var.c = iArr[1];
                gn8Var.d = kh1Var.w;
                gn8Var.a = imageReceiver;
                gn8Var.e = imageReceiver.o();
                gn8Var.h = imageReceiver.y();
                gn8Var.l = true;
                return gn8Var;
            }
            i2++;
        }
    }
}
