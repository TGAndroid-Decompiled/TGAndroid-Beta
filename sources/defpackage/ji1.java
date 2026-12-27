package defpackage;

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class ji1 extends st8 {
    public final ui1 a;

    public ji1(ui1 ui1Var) {
        this.a = ui1Var;
    }

    @Override
    public final zt8 M(vh7 vh7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        zn1 zn1Var;
        vh7 messageObject;
        wf2 wf2Var;
        vh7 messageObject2;
        ui1 ui1Var = this.a;
        int childCount = ui1Var.w.getChildCount();
        int i2 = 0;
        while (true) {
            ImageReceiver imageReceiver = null;
            if (i2 >= childCount) {
                return null;
            }
            View childAt = ui1Var.w.getChildAt(i2);
            if (childAt instanceof wf2) {
                if (vh7Var != null && (messageObject2 = (wf2Var = (wf2) childAt).getMessageObject()) != null && messageObject2.i1() == vh7Var.i1()) {
                    imageReceiver = wf2Var.getPhotoImage();
                }
            } else if ((childAt instanceof zn1) && (messageObject = (zn1Var = (zn1) childAt).getMessageObject()) != null) {
                if (vh7Var != null) {
                    if (messageObject.i1() == vh7Var.i1()) {
                        imageReceiver = zn1Var.getPhotoImage();
                    }
                } else if (fileLocation != null && messageObject.p0 != null) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= messageObject.p0.size()) {
                            break;
                        }
                        TLRPC.FileLocation fileLocation2 = ((TLRPC.PhotoSize) messageObject.p0.get(i3)).location;
                        if (fileLocation2.volume_id == fileLocation.volume_id && fileLocation2.local_id == fileLocation.local_id) {
                            imageReceiver = zn1Var.getPhotoImage();
                            break;
                        }
                        i3++;
                    }
                }
            }
            if (imageReceiver != null) {
                int[] iArr = new int[2];
                childAt.getLocationInWindow(iArr);
                zt8 zt8Var = new zt8();
                zt8Var.b = iArr[0];
                zt8Var.c = iArr[1];
                zt8Var.d = ui1Var.w;
                zt8Var.a = imageReceiver;
                zt8Var.e = imageReceiver.o();
                zt8Var.h = imageReceiver.y();
                zt8Var.l = true;
                return zt8Var;
            }
            i2++;
        }
    }
}
