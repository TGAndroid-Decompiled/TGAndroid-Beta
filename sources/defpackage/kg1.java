package defpackage;

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class kg1 extends if8 {
    public final wg1 a;

    public kg1(wg1 wg1Var) {
        this.a = wg1Var;
    }

    @Override
    public final pf8 M(s67 s67Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        dm1 dm1Var;
        s67 messageObject;
        bd2 bd2Var;
        s67 messageObject2;
        wg1 wg1Var = this.a;
        int childCount = wg1Var.w.getChildCount();
        int i2 = 0;
        while (true) {
            ImageReceiver imageReceiver = null;
            if (i2 >= childCount) {
                return null;
            }
            View childAt = wg1Var.w.getChildAt(i2);
            if (childAt instanceof bd2) {
                if (s67Var != null && (messageObject2 = (bd2Var = (bd2) childAt).getMessageObject()) != null && messageObject2.e1() == s67Var.e1()) {
                    imageReceiver = bd2Var.getPhotoImage();
                }
            } else if ((childAt instanceof dm1) && (messageObject = (dm1Var = (dm1) childAt).getMessageObject()) != null) {
                if (s67Var != null) {
                    if (messageObject.e1() == s67Var.e1()) {
                        imageReceiver = dm1Var.getPhotoImage();
                    }
                } else if (fileLocation != null && messageObject.p0 != null) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= messageObject.p0.size()) {
                            break;
                        }
                        TLRPC.FileLocation fileLocation2 = ((TLRPC.PhotoSize) messageObject.p0.get(i3)).location;
                        if (fileLocation2.volume_id == fileLocation.volume_id && fileLocation2.local_id == fileLocation.local_id) {
                            imageReceiver = dm1Var.getPhotoImage();
                            break;
                        }
                        i3++;
                    }
                }
            }
            if (imageReceiver != null) {
                int[] iArr = new int[2];
                childAt.getLocationInWindow(iArr);
                pf8 pf8Var = new pf8();
                pf8Var.b = iArr[0];
                pf8Var.c = iArr[1];
                pf8Var.d = wg1Var.w;
                pf8Var.a = imageReceiver;
                pf8Var.e = imageReceiver.p();
                pf8Var.h = imageReceiver.z();
                pf8Var.l = true;
                return pf8Var;
            }
            i2++;
        }
    }
}
