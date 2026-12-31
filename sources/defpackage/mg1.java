package defpackage;

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class mg1 extends ei8 {
    public final vg1 a;

    public mg1(vg1 vg1Var) {
        this.a = vg1Var;
    }

    @Override
    public final li8 M(z77 z77Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        wl1 wl1Var;
        z77 messageObject;
        hc2 hc2Var;
        z77 messageObject2;
        vg1 vg1Var = this.a;
        int childCount = vg1Var.w.getChildCount();
        int i2 = 0;
        while (true) {
            ImageReceiver imageReceiver = null;
            if (i2 >= childCount) {
                return null;
            }
            View childAt = vg1Var.w.getChildAt(i2);
            if (childAt instanceof hc2) {
                if (z77Var != null && (messageObject2 = (hc2Var = (hc2) childAt).getMessageObject()) != null && messageObject2.j1() == z77Var.j1()) {
                    imageReceiver = hc2Var.getPhotoImage();
                }
            } else if ((childAt instanceof wl1) && (messageObject = (wl1Var = (wl1) childAt).getMessageObject()) != null) {
                if (z77Var != null) {
                    if (messageObject.j1() == z77Var.j1()) {
                        imageReceiver = wl1Var.getPhotoImage();
                    }
                } else if (fileLocation != null && messageObject.p0 != null) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= messageObject.p0.size()) {
                            break;
                        }
                        TLRPC.FileLocation fileLocation2 = ((TLRPC.PhotoSize) messageObject.p0.get(i3)).location;
                        if (fileLocation2.volume_id == fileLocation.volume_id && fileLocation2.local_id == fileLocation.local_id) {
                            imageReceiver = wl1Var.getPhotoImage();
                            break;
                        }
                        i3++;
                    }
                }
            }
            if (imageReceiver != null) {
                int[] iArr = new int[2];
                childAt.getLocationInWindow(iArr);
                li8 li8Var = new li8();
                li8Var.b = iArr[0];
                li8Var.c = iArr[1];
                li8Var.d = vg1Var.w;
                li8Var.a = imageReceiver;
                li8Var.e = imageReceiver.o();
                li8Var.h = imageReceiver.y();
                li8Var.l = true;
                return li8Var;
            }
            i2++;
        }
    }
}
