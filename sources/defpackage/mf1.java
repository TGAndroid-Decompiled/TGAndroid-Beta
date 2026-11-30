package defpackage;

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class mf1 extends ye8 {
    public final yf1 a;

    public mf1(yf1 yf1Var) {
        this.a = yf1Var;
    }

    @Override
    public final ff8 M(y57 y57Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        fl1 fl1Var;
        y57 messageObject;
        ec2 ec2Var;
        y57 messageObject2;
        yf1 yf1Var = this.a;
        int childCount = yf1Var.w.getChildCount();
        int i2 = 0;
        while (true) {
            ImageReceiver imageReceiver = null;
            if (i2 >= childCount) {
                return null;
            }
            View childAt = yf1Var.w.getChildAt(i2);
            if (childAt instanceof ec2) {
                if (y57Var != null && (messageObject2 = (ec2Var = (ec2) childAt).getMessageObject()) != null && messageObject2.e1() == y57Var.e1()) {
                    imageReceiver = ec2Var.getPhotoImage();
                }
            } else if ((childAt instanceof fl1) && (messageObject = (fl1Var = (fl1) childAt).getMessageObject()) != null) {
                if (y57Var != null) {
                    if (messageObject.e1() == y57Var.e1()) {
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
                ff8 ff8Var = new ff8();
                ff8Var.b = iArr[0];
                ff8Var.c = iArr[1];
                ff8Var.d = yf1Var.w;
                ff8Var.a = imageReceiver;
                ff8Var.e = imageReceiver.p();
                ff8Var.h = imageReceiver.z();
                ff8Var.l = true;
                return ff8Var;
            }
            i2++;
        }
    }
}
