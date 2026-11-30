package defpackage;

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class mf1 extends gg8 {
    public final yf1 a;

    public mf1(yf1 yf1Var) {
        this.a = yf1Var;
    }

    @Override
    public final ng8 M(a77 a77Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        fl1 fl1Var;
        a77 messageObject;
        fc2 fc2Var;
        a77 messageObject2;
        yf1 yf1Var = this.a;
        int childCount = yf1Var.w.getChildCount();
        int i2 = 0;
        while (true) {
            ImageReceiver imageReceiver = null;
            if (i2 >= childCount) {
                return null;
            }
            View childAt = yf1Var.w.getChildAt(i2);
            if (childAt instanceof fc2) {
                if (a77Var != null && (messageObject2 = (fc2Var = (fc2) childAt).getMessageObject()) != null && messageObject2.e1() == a77Var.e1()) {
                    imageReceiver = fc2Var.getPhotoImage();
                }
            } else if ((childAt instanceof fl1) && (messageObject = (fl1Var = (fl1) childAt).getMessageObject()) != null) {
                if (a77Var != null) {
                    if (messageObject.e1() == a77Var.e1()) {
                        imageReceiver = fl1Var.getPhotoImage();
                    }
                } else if (fileLocation != null && messageObject.p0 != null) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= messageObject.p0.size()) {
                            break;
                        }
                        TLRPC.FileLocation fileLocation2 = ((TLRPC.PhotoSize) messageObject.p0.get(i3)).location;
                        if (fileLocation2.volume_id == fileLocation.volume_id && fileLocation2.local_id == fileLocation.local_id) {
                            imageReceiver = fl1Var.getPhotoImage();
                            break;
                        }
                        i3++;
                    }
                }
            }
            if (imageReceiver != null) {
                int[] iArr = new int[2];
                childAt.getLocationInWindow(iArr);
                ng8 ng8Var = new ng8();
                ng8Var.b = iArr[0];
                ng8Var.c = iArr[1];
                ng8Var.d = yf1Var.w;
                ng8Var.a = imageReceiver;
                ng8Var.e = imageReceiver.p();
                ng8Var.h = imageReceiver.z();
                ng8Var.l = true;
                return ng8Var;
            }
            i2++;
        }
    }
}
