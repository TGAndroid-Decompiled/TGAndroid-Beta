package defpackage;

import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class tu1 extends zm8 {
    public final ArrayList a;
    public final int[] b = new int[2];
    public final yv1 c;

    public tu1(yv1 yv1Var, ArrayList arrayList) {
        this.c = yv1Var;
        this.a = arrayList;
    }

    @Override
    public final gn8 M(dc7 dc7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        char c;
        char c2;
        ImageReceiver imageReceiver;
        pd2 pd2Var;
        dc7 messageObject;
        xu9 xu9Var;
        TL_iv.PageBlock pageBlock;
        ImageReceiver imageReceiver2;
        tu1 tu1Var = this;
        yv1 yv1Var = tu1Var.c;
        if (yv1Var.E0 != null && i >= 0) {
            ArrayList arrayList = tu1Var.a;
            if (i < arrayList.size()) {
                TL_iv.PageBlock pageBlock2 = (TL_iv.PageBlock) arrayList.get(i);
                int childCount = yv1Var.E0.getChildCount();
                int i2 = 0;
                while (i2 < childCount) {
                    View childAt = yv1Var.E0.getChildAt(i2);
                    boolean z3 = childAt instanceof pd2;
                    int[] iArr = tu1Var.b;
                    if (z3 && (messageObject = (pd2Var = (pd2) childAt).getMessageObject()) != null && (xu9Var = messageObject.z2) != null) {
                        int[] iArr2 = new int[2];
                        ArrayList arrayList2 = xu9Var.g;
                        int i3 = 0;
                        while (true) {
                            if (i3 < arrayList2.size()) {
                                tt9 tt9Var = (tt9) arrayList2.get(i3);
                                if (tt9Var instanceof gu9) {
                                    gu9 gu9Var = (gu9) tt9Var;
                                    pageBlock = gu9Var.w0;
                                    imageReceiver2 = gu9Var.d0;
                                } else if (tt9Var instanceof su9) {
                                    su9 su9Var = (su9) tt9Var;
                                    TL_iv.pageBlockVideo pageblockvideo = su9Var.w0;
                                    imageReceiver2 = su9Var.d0;
                                    pageBlock = pageblockvideo;
                                } else if (tt9Var instanceof yt9) {
                                    ArrayList arrayList3 = ((yt9) tt9Var).d0;
                                    int size = arrayList3.size();
                                    c = 0;
                                    int i4 = 0;
                                    while (i4 < size) {
                                        Object obj = arrayList3.get(i4);
                                        i4++;
                                        c2 = 1;
                                        nt9 nt9Var = (nt9) obj;
                                        if (nt9Var.b == pageBlock2) {
                                            Rect rect = tt9Var.b;
                                            iArr2[0] = rect.left;
                                            iArr2[1] = tt9Var.Z + rect.top;
                                            imageReceiver = nt9Var.c;
                                            break;
                                        }
                                    }
                                    continue;
                                    i3++;
                                } else {
                                    c = 0;
                                    c2 = 1;
                                    if (tt9Var instanceof ku9) {
                                        ku9 ku9Var = (ku9) tt9Var;
                                        ArrayList arrayList4 = ku9Var.d0;
                                        int i5 = ku9Var.g0;
                                        if (i5 >= 0 && i5 < arrayList4.size() && ((nt9) arrayList4.get(i5)).b == pageBlock2) {
                                            Rect rect2 = tt9Var.b;
                                            iArr2[0] = rect2.left;
                                            iArr2[1] = tt9Var.Z + rect2.top;
                                            imageReceiver = ((nt9) arrayList4.get(i5)).c;
                                            break;
                                        }
                                        i3++;
                                    } else {
                                        pageBlock = null;
                                        imageReceiver2 = null;
                                        if (pageBlock == pageBlock2 && imageReceiver2 != null) {
                                            Rect rect3 = tt9Var.b;
                                            iArr2[c] = rect3.left;
                                            iArr2[c2] = tt9Var.Z + rect3.top;
                                            imageReceiver = imageReceiver2;
                                            break;
                                        }
                                        i3++;
                                    }
                                }
                                c = 0;
                                c2 = 1;
                                if (pageBlock == pageBlock2) {
                                    Rect rect32 = tt9Var.b;
                                    iArr2[c] = rect32.left;
                                    iArr2[c2] = tt9Var.Z + rect32.top;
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
                            iArr[c] = pd2Var.getTextX() + iArr2[c] + iArr[c];
                            iArr[c2] = pd2Var.getTextY() + iArr2[c2] + iArr[c2];
                        }
                    } else {
                        c = 0;
                        c2 = 1;
                        imageReceiver = null;
                    }
                    if (imageReceiver == null) {
                        i2++;
                        tu1Var = this;
                    } else {
                        gn8 gn8Var = new gn8();
                        gn8Var.b = iArr[c];
                        gn8Var.c = iArr[c2];
                        gn8Var.d = yv1Var.E0;
                        gn8Var.a = imageReceiver;
                        gn8Var.e = imageReceiver.o();
                        gn8Var.h = imageReceiver.y();
                        gn8Var.j = (int) ((yv1Var.Y9 - yv1Var.aa) - nm.M(4.0f));
                        gn8Var.i = (int) (yv1Var.C7(nze.c) + yv1Var.w.d() + nm.M(9.0f) + yv1Var.kb + yv1Var.Jd);
                        return gn8Var;
                    }
                }
                return null;
            }
            return null;
        }
        return null;
    }
}
