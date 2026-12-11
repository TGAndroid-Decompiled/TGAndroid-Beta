package defpackage;

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class tg1 extends nk8 {
    public final fh1 a;

    public tg1(fh1 fh1Var) {
        this.a = fh1Var;
    }

    @Override
    public final vk8 M(ca7 ca7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        mm1 mm1Var;
        ca7 messageObject;
        td2 td2Var;
        ca7 messageObject2;
        fh1 fh1Var = this.a;
        int childCount = fh1Var.w.getChildCount();
        int i2 = 0;
        while (true) {
            ImageReceiver imageReceiver = null;
            if (i2 >= childCount) {
                return null;
            }
            View childAt = fh1Var.w.getChildAt(i2);
            if (childAt instanceof td2) {
                if (ca7Var != null && (messageObject2 = (td2Var = (td2) childAt).getMessageObject()) != null && messageObject2.f1() == ca7Var.f1()) {
                    imageReceiver = td2Var.getPhotoImage();
                }
            } else if ((childAt instanceof mm1) && (messageObject = (mm1Var = (mm1) childAt).getMessageObject()) != null) {
                if (ca7Var != null) {
                    if (messageObject.f1() == ca7Var.f1()) {
                        imageReceiver = mm1Var.getPhotoImage();
                    }
                } else if (fileLocation != null && messageObject.p0 != null) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= messageObject.p0.size()) {
                            break;
                        }
                        TLRPC.FileLocation fileLocation2 = ((TLRPC.PhotoSize) messageObject.p0.get(i3)).location;
                        if (fileLocation2.volume_id == fileLocation.volume_id && fileLocation2.local_id == fileLocation.local_id) {
                            imageReceiver = mm1Var.getPhotoImage();
                            break;
                        }
                        i3++;
                    }
                }
            }
            if (imageReceiver != null) {
                int[] iArr = new int[2];
                childAt.getLocationInWindow(iArr);
                vk8 vk8Var = new vk8();
                vk8Var.b = iArr[0];
                vk8Var.c = iArr[1];
                vk8Var.d = fh1Var.w;
                vk8Var.a = imageReceiver;
                vk8Var.e = imageReceiver.p();
                vk8Var.h = imageReceiver.z();
                vk8Var.l = true;
                return vk8Var;
            }
            i2++;
        }
    }
}
