package defpackage;

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class ah1 extends hl8 {
    public final jh1 a;

    public ah1(jh1 jh1Var) {
        this.a = jh1Var;
    }

    @Override
    public final ol8 M(xa7 xa7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        om1 om1Var;
        xa7 messageObject;
        od2 od2Var;
        xa7 messageObject2;
        jh1 jh1Var = this.a;
        int childCount = jh1Var.w.getChildCount();
        int i2 = 0;
        while (true) {
            ImageReceiver imageReceiver = null;
            if (i2 >= childCount) {
                return null;
            }
            View childAt = jh1Var.w.getChildAt(i2);
            if (childAt instanceof od2) {
                if (xa7Var != null && (messageObject2 = (od2Var = (od2) childAt).getMessageObject()) != null && messageObject2.j1() == xa7Var.j1()) {
                    imageReceiver = od2Var.getPhotoImage();
                }
            } else if ((childAt instanceof om1) && (messageObject = (om1Var = (om1) childAt).getMessageObject()) != null) {
                if (xa7Var != null) {
                    if (messageObject.j1() == xa7Var.j1()) {
                        imageReceiver = om1Var.getPhotoImage();
                    }
                } else if (fileLocation != null && messageObject.p0 != null) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= messageObject.p0.size()) {
                            break;
                        }
                        TLRPC.FileLocation fileLocation2 = ((TLRPC.PhotoSize) messageObject.p0.get(i3)).location;
                        if (fileLocation2.volume_id == fileLocation.volume_id && fileLocation2.local_id == fileLocation.local_id) {
                            imageReceiver = om1Var.getPhotoImage();
                            break;
                        }
                        i3++;
                    }
                }
            }
            if (imageReceiver != null) {
                int[] iArr = new int[2];
                childAt.getLocationInWindow(iArr);
                ol8 ol8Var = new ol8();
                ol8Var.b = iArr[0];
                ol8Var.c = iArr[1];
                ol8Var.d = jh1Var.w;
                ol8Var.a = imageReceiver;
                ol8Var.e = imageReceiver.o();
                ol8Var.h = imageReceiver.y();
                ol8Var.l = true;
                return ol8Var;
            }
            i2++;
        }
    }
}
