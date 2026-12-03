package defpackage;

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class mg1 extends bi8 {
    public final yg1 a;

    public mg1(yg1 yg1Var) {
        this.a = yg1Var;
    }

    @Override
    public final ii8 M(u87 u87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        fm1 fm1Var;
        u87 messageObject;
        md2 md2Var;
        u87 messageObject2;
        yg1 yg1Var = this.a;
        int childCount = yg1Var.w.getChildCount();
        int i2 = 0;
        while (true) {
            ImageReceiver imageReceiver = null;
            if (i2 >= childCount) {
                return null;
            }
            View childAt = yg1Var.w.getChildAt(i2);
            if (childAt instanceof md2) {
                if (u87Var != null && (messageObject2 = (md2Var = (md2) childAt).getMessageObject()) != null && messageObject2.f1() == u87Var.f1()) {
                    imageReceiver = md2Var.getPhotoImage();
                }
            } else if ((childAt instanceof fm1) && (messageObject = (fm1Var = (fm1) childAt).getMessageObject()) != null) {
                if (u87Var != null) {
                    if (messageObject.f1() == u87Var.f1()) {
                        imageReceiver = fm1Var.getPhotoImage();
                    }
                } else if (fileLocation != null && messageObject.p0 != null) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= messageObject.p0.size()) {
                            break;
                        }
                        TLRPC.FileLocation fileLocation2 = ((TLRPC.PhotoSize) messageObject.p0.get(i3)).location;
                        if (fileLocation2.volume_id == fileLocation.volume_id && fileLocation2.local_id == fileLocation.local_id) {
                            imageReceiver = fm1Var.getPhotoImage();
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
                ii8Var.d = yg1Var.w;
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
