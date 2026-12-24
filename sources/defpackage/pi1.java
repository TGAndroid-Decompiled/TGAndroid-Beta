package defpackage;

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class pi1 extends wt8 {
    public final aj1 a;

    public pi1(aj1 aj1Var) {
        this.a = aj1Var;
    }

    @Override
    public final du8 M(fi7 fi7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        fo1 fo1Var;
        fi7 messageObject;
        eg2 eg2Var;
        fi7 messageObject2;
        aj1 aj1Var = this.a;
        int childCount = aj1Var.w.getChildCount();
        int i2 = 0;
        while (true) {
            ImageReceiver imageReceiver = null;
            if (i2 >= childCount) {
                return null;
            }
            View childAt = aj1Var.w.getChildAt(i2);
            if (childAt instanceof eg2) {
                if (fi7Var != null && (messageObject2 = (eg2Var = (eg2) childAt).getMessageObject()) != null && messageObject2.i1() == fi7Var.i1()) {
                    imageReceiver = eg2Var.getPhotoImage();
                }
            } else if ((childAt instanceof fo1) && (messageObject = (fo1Var = (fo1) childAt).getMessageObject()) != null) {
                if (fi7Var != null) {
                    if (messageObject.i1() == fi7Var.i1()) {
                        imageReceiver = fo1Var.getPhotoImage();
                    }
                } else if (fileLocation != null && messageObject.p0 != null) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= messageObject.p0.size()) {
                            break;
                        }
                        TLRPC.FileLocation fileLocation2 = ((TLRPC.PhotoSize) messageObject.p0.get(i3)).location;
                        if (fileLocation2.volume_id == fileLocation.volume_id && fileLocation2.local_id == fileLocation.local_id) {
                            imageReceiver = fo1Var.getPhotoImage();
                            break;
                        }
                        i3++;
                    }
                }
            }
            if (imageReceiver != null) {
                int[] iArr = new int[2];
                childAt.getLocationInWindow(iArr);
                du8 du8Var = new du8();
                du8Var.b = iArr[0];
                du8Var.c = iArr[1];
                du8Var.d = aj1Var.w;
                du8Var.a = imageReceiver;
                du8Var.e = imageReceiver.o();
                du8Var.h = imageReceiver.y();
                du8Var.l = true;
                return du8Var;
            }
            i2++;
        }
    }
}
