package defpackage;

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class ug1 extends kn8 {
    public final fh1 a;

    public ug1(fh1 fh1Var) {
        this.a = fh1Var;
    }

    @Override
    public final rn8 M(fc7 fc7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        im1 im1Var;
        fc7 messageObject;
        yd2 yd2Var;
        fc7 messageObject2;
        fh1 fh1Var = this.a;
        int childCount = fh1Var.w.getChildCount();
        int i2 = 0;
        while (true) {
            ImageReceiver imageReceiver = null;
            if (i2 >= childCount) {
                return null;
            }
            View childAt = fh1Var.w.getChildAt(i2);
            if (childAt instanceof yd2) {
                if (fc7Var != null && (messageObject2 = (yd2Var = (yd2) childAt).getMessageObject()) != null && messageObject2.i1() == fc7Var.i1()) {
                    imageReceiver = yd2Var.getPhotoImage();
                }
            } else if ((childAt instanceof im1) && (messageObject = (im1Var = (im1) childAt).getMessageObject()) != null) {
                if (fc7Var != null) {
                    if (messageObject.i1() == fc7Var.i1()) {
                        imageReceiver = im1Var.getPhotoImage();
                    }
                } else if (fileLocation != null && messageObject.p0 != null) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= messageObject.p0.size()) {
                            break;
                        }
                        TLRPC.FileLocation fileLocation2 = ((TLRPC.PhotoSize) messageObject.p0.get(i3)).location;
                        if (fileLocation2.volume_id == fileLocation.volume_id && fileLocation2.local_id == fileLocation.local_id) {
                            imageReceiver = im1Var.getPhotoImage();
                            break;
                        }
                        i3++;
                    }
                }
            }
            if (imageReceiver != null) {
                int[] iArr = new int[2];
                childAt.getLocationInWindow(iArr);
                rn8 rn8Var = new rn8();
                rn8Var.b = iArr[0];
                rn8Var.c = iArr[1];
                rn8Var.d = fh1Var.w;
                rn8Var.a = imageReceiver;
                rn8Var.e = imageReceiver.o();
                rn8Var.h = imageReceiver.y();
                rn8Var.l = true;
                return rn8Var;
            }
            i2++;
        }
    }
}
