package defpackage;

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class lg1 extends bi8 {
    public final xg1 a;

    public lg1(xg1 xg1Var) {
        this.a = xg1Var;
    }

    @Override
    public final ii8 M(t87 t87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        em1 em1Var;
        t87 messageObject;
        ld2 ld2Var;
        t87 messageObject2;
        xg1 xg1Var = this.a;
        int childCount = xg1Var.w.getChildCount();
        int i2 = 0;
        while (true) {
            ImageReceiver imageReceiver = null;
            if (i2 >= childCount) {
                return null;
            }
            View childAt = xg1Var.w.getChildAt(i2);
            if (childAt instanceof ld2) {
                if (t87Var != null && (messageObject2 = (ld2Var = (ld2) childAt).getMessageObject()) != null && messageObject2.e1() == t87Var.e1()) {
                    imageReceiver = ld2Var.getPhotoImage();
                }
            } else if ((childAt instanceof em1) && (messageObject = (em1Var = (em1) childAt).getMessageObject()) != null) {
                if (t87Var != null) {
                    if (messageObject.e1() == t87Var.e1()) {
                        imageReceiver = em1Var.getPhotoImage();
                    }
                } else if (fileLocation != null && messageObject.p0 != null) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= messageObject.p0.size()) {
                            break;
                        }
                        TLRPC.FileLocation fileLocation2 = ((TLRPC.PhotoSize) messageObject.p0.get(i3)).location;
                        if (fileLocation2.volume_id == fileLocation.volume_id && fileLocation2.local_id == fileLocation.local_id) {
                            imageReceiver = em1Var.getPhotoImage();
                            break;
                        }
                        i3++;
                    }
                }
            }
            if (imageReceiver != null) {
                int[] iArr = new int[2];
                childAt.getLocationInWindow(iArr);
                ii8 ii8Var = new ii8();
                ii8Var.b = iArr[0];
                ii8Var.c = iArr[1];
                ii8Var.d = xg1Var.w;
                ii8Var.a = imageReceiver;
                ii8Var.e = imageReceiver.p();
                ii8Var.h = imageReceiver.z();
                ii8Var.l = true;
                return ii8Var;
            }
            i2++;
        }
    }
}
