package defpackage;

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class rh1 extends js8 {
    public final ci1 a;

    public rh1(ci1 ci1Var) {
        this.a = ci1Var;
    }

    @Override
    public final qs8 M(ug7 ug7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        hn1 hn1Var;
        ug7 messageObject;
        bf2 bf2Var;
        ug7 messageObject2;
        ci1 ci1Var = this.a;
        int childCount = ci1Var.w.getChildCount();
        int i2 = 0;
        while (true) {
            ImageReceiver imageReceiver = null;
            if (i2 >= childCount) {
                return null;
            }
            View childAt = ci1Var.w.getChildAt(i2);
            if (childAt instanceof bf2) {
                if (ug7Var != null && (messageObject2 = (bf2Var = (bf2) childAt).getMessageObject()) != null && messageObject2.f1() == ug7Var.f1()) {
                    imageReceiver = bf2Var.getPhotoImage();
                }
            } else if ((childAt instanceof hn1) && (messageObject = (hn1Var = (hn1) childAt).getMessageObject()) != null) {
                if (ug7Var != null) {
                    if (messageObject.f1() == ug7Var.f1()) {
                        imageReceiver = hn1Var.getPhotoImage();
                    }
                } else if (fileLocation != null && messageObject.p0 != null) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= messageObject.p0.size()) {
                            break;
                        }
                        TLRPC.FileLocation fileLocation2 = ((TLRPC.PhotoSize) messageObject.p0.get(i3)).location;
                        if (fileLocation2.volume_id == fileLocation.volume_id && fileLocation2.local_id == fileLocation.local_id) {
                            imageReceiver = hn1Var.getPhotoImage();
                            break;
                        }
                        i3++;
                    }
                }
            }
            if (imageReceiver != null) {
                int[] iArr = new int[2];
                childAt.getLocationInWindow(iArr);
                qs8 qs8Var = new qs8();
                qs8Var.b = iArr[0];
                qs8Var.c = iArr[1];
                qs8Var.d = ci1Var.w;
                qs8Var.a = imageReceiver;
                qs8Var.e = imageReceiver.o();
                qs8Var.h = imageReceiver.y();
                qs8Var.l = true;
                return qs8Var;
            }
            i2++;
        }
    }
}
