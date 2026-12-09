package defpackage;

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class vg1 extends xk8 {
    public final hh1 a;

    public vg1(hh1 hh1Var) {
        this.a = hh1Var;
    }

    @Override
    public final el8 M(pa7 pa7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        pm1 pm1Var;
        pa7 messageObject;
        vd2 vd2Var;
        pa7 messageObject2;
        hh1 hh1Var = this.a;
        int childCount = hh1Var.w.getChildCount();
        int i2 = 0;
        while (true) {
            ImageReceiver imageReceiver = null;
            if (i2 >= childCount) {
                return null;
            }
            View childAt = hh1Var.w.getChildAt(i2);
            if (childAt instanceof vd2) {
                if (pa7Var != null && (messageObject2 = (vd2Var = (vd2) childAt).getMessageObject()) != null && messageObject2.f1() == pa7Var.f1()) {
                    imageReceiver = vd2Var.getPhotoImage();
                }
            } else if ((childAt instanceof pm1) && (messageObject = (pm1Var = (pm1) childAt).getMessageObject()) != null) {
                if (pa7Var != null) {
                    if (messageObject.f1() == pa7Var.f1()) {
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
                el8 el8Var = new el8();
                el8Var.b = iArr[0];
                el8Var.c = iArr[1];
                el8Var.d = hh1Var.w;
                el8Var.a = imageReceiver;
                el8Var.e = imageReceiver.p();
                el8Var.h = imageReceiver.z();
                el8Var.l = true;
                return el8Var;
            }
            i2++;
        }
    }
}
