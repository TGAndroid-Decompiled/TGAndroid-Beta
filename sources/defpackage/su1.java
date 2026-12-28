package defpackage;

import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class su1 extends hl8 {
    public final ArrayList a;
    public final int[] b = new int[2];
    public final yv1 c;

    public su1(yv1 yv1Var, ArrayList arrayList) {
        this.c = yv1Var;
        this.a = arrayList;
    }

    @Override
    public final ol8 M(xa7 xa7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        char c;
        char c2;
        ImageReceiver imageReceiver;
        od2 od2Var;
        xa7 messageObject;
        ft9 ft9Var;
        TL_iv.PageBlock pageBlock;
        ImageReceiver imageReceiver2;
        su1 su1Var = this;
        yv1 yv1Var = su1Var.c;
        if (yv1Var.E0 != null && i >= 0) {
            ArrayList arrayList = su1Var.a;
            if (i < arrayList.size()) {
                TL_iv.PageBlock pageBlock2 = (TL_iv.PageBlock) arrayList.get(i);
                int childCount = yv1Var.E0.getChildCount();
                int i2 = 0;
                while (i2 < childCount) {
                    View childAt = yv1Var.E0.getChildAt(i2);
                    boolean z3 = childAt instanceof od2;
                    int[] iArr = su1Var.b;
                    if (z3 && (messageObject = (od2Var = (od2) childAt).getMessageObject()) != null && (ft9Var = messageObject.z2) != null) {
                        int[] iArr2 = new int[2];
                        ArrayList arrayList2 = ft9Var.g;
                        int i3 = 0;
                        while (true) {
                            if (i3 < arrayList2.size()) {
                                bs9 bs9Var = (bs9) arrayList2.get(i3);
                                if (bs9Var instanceof os9) {
                                    os9 os9Var = (os9) bs9Var;
                                    pageBlock = os9Var.w0;
                                    imageReceiver2 = os9Var.d0;
                                } else if (bs9Var instanceof at9) {
                                    at9 at9Var = (at9) bs9Var;
                                    TL_iv.pageBlockVideo pageblockvideo = at9Var.w0;
                                    imageReceiver2 = at9Var.d0;
                                    pageBlock = pageblockvideo;
                                } else if (bs9Var instanceof gs9) {
                                    ArrayList arrayList3 = ((gs9) bs9Var).d0;
                                    int size = arrayList3.size();
                                    c = 0;
                                    int i4 = 0;
                                    while (i4 < size) {
                                        Object obj = arrayList3.get(i4);
                                        i4++;
                                        c2 = 1;
                                        vr9 vr9Var = (vr9) obj;
                                        if (vr9Var.b == pageBlock2) {
                                            Rect rect = bs9Var.b;
                                            iArr2[0] = rect.left;
                                            iArr2[1] = bs9Var.Z + rect.top;
                                            imageReceiver = vr9Var.c;
                                            break;
                                        }
                                    }
                                    continue;
                                    i3++;
                                } else {
                                    c = 0;
                                    c2 = 1;
                                    if (bs9Var instanceof ss9) {
                                        ss9 ss9Var = (ss9) bs9Var;
                                        ArrayList arrayList4 = ss9Var.d0;
                                        int i5 = ss9Var.g0;
                                        if (i5 >= 0 && i5 < arrayList4.size() && ((vr9) arrayList4.get(i5)).b == pageBlock2) {
                                            Rect rect2 = bs9Var.b;
                                            iArr2[0] = rect2.left;
                                            iArr2[1] = bs9Var.Z + rect2.top;
                                            imageReceiver = ((vr9) arrayList4.get(i5)).c;
                                            break;
                                        }
                                        i3++;
                                    } else {
                                        pageBlock = null;
                                        imageReceiver2 = null;
                                        if (pageBlock == pageBlock2 && imageReceiver2 != null) {
                                            Rect rect3 = bs9Var.b;
                                            iArr2[c] = rect3.left;
                                            iArr2[c2] = bs9Var.Z + rect3.top;
                                            imageReceiver = imageReceiver2;
                                            break;
                                        }
                                        i3++;
                                    }
                                }
                                c = 0;
                                c2 = 1;
                                if (pageBlock == pageBlock2) {
                                    Rect rect32 = bs9Var.b;
                                    iArr2[c] = rect32.left;
                                    iArr2[c2] = bs9Var.Z + rect32.top;
                                    imageReceiver = imageReceiver2;
                                    break;
                                }
                                continue;
                                i3++;
                            } else {
                                c = 0;
                                c2 = 1;
                                imageReceiver = null;
                                break;
                            }
                        }
                        if (imageReceiver != null) {
                            childAt.getLocationInWindow(iArr);
                            iArr[c] = od2Var.getTextX() + iArr2[c] + iArr[c];
                            iArr[c2] = od2Var.getTextY() + iArr2[c2] + iArr[c2];
                        }
                    } else {
                        c = 0;
                        c2 = 1;
                        imageReceiver = null;
                    }
                    if (imageReceiver == null) {
                        i2++;
                        su1Var = this;
                    } else {
                        ol8 ol8Var = new ol8();
                        ol8Var.b = iArr[c];
                        ol8Var.c = iArr[c2];
                        ol8Var.d = yv1Var.E0;
                        ol8Var.a = imageReceiver;
                        ol8Var.e = imageReceiver.o();
                        ol8Var.h = imageReceiver.y();
                        ol8Var.j = (int) ((yv1Var.Y9 - yv1Var.aa) - nm.M(4.0f));
                        ol8Var.i = (int) (yv1Var.C7(jwe.c) + yv1Var.w.d() + nm.M(9.0f) + yv1Var.kb + yv1Var.Jd);
                        return ol8Var;
                    }
                }
                return null;
            }
            return null;
        }
        return null;
    }
}
