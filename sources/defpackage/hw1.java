package defpackage;

import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class hw1 extends st8 {
    public final ArrayList a;
    public final int[] b = new int[2];
    public final rx1 c;

    public hw1(rx1 rx1Var, ArrayList arrayList) {
        this.c = rx1Var;
        this.a = arrayList;
    }

    @Override
    public final zt8 M(vh7 vh7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        char c;
        char c2;
        ImageReceiver imageReceiver;
        wf2 wf2Var;
        vh7 messageObject;
        m2a m2aVar;
        TL_iv.PageBlock pageBlock;
        ImageReceiver imageReceiver2;
        hw1 hw1Var = this;
        rx1 rx1Var = hw1Var.c;
        if (rx1Var.E0 != null && i >= 0) {
            ArrayList arrayList = hw1Var.a;
            if (i < arrayList.size()) {
                TL_iv.PageBlock pageBlock2 = (TL_iv.PageBlock) arrayList.get(i);
                int childCount = rx1Var.E0.getChildCount();
                int i2 = 0;
                while (i2 < childCount) {
                    View childAt = rx1Var.E0.getChildAt(i2);
                    boolean z3 = childAt instanceof wf2;
                    int[] iArr = hw1Var.b;
                    if (z3 && (messageObject = (wf2Var = (wf2) childAt).getMessageObject()) != null && (m2aVar = messageObject.z2) != null) {
                        int[] iArr2 = new int[2];
                        ArrayList arrayList2 = m2aVar.g;
                        int i3 = 0;
                        while (true) {
                            if (i3 < arrayList2.size()) {
                                i1a i1aVar = (i1a) arrayList2.get(i3);
                                if (i1aVar instanceof v1a) {
                                    v1a v1aVar = (v1a) i1aVar;
                                    pageBlock = v1aVar.w0;
                                    imageReceiver2 = v1aVar.d0;
                                } else if (i1aVar instanceof h2a) {
                                    h2a h2aVar = (h2a) i1aVar;
                                    TL_iv.pageBlockVideo pageblockvideo = h2aVar.w0;
                                    imageReceiver2 = h2aVar.d0;
                                    pageBlock = pageblockvideo;
                                } else if (i1aVar instanceof n1a) {
                                    ArrayList arrayList3 = ((n1a) i1aVar).d0;
                                    int size = arrayList3.size();
                                    c = 0;
                                    int i4 = 0;
                                    while (i4 < size) {
                                        Object obj = arrayList3.get(i4);
                                        i4++;
                                        c2 = 1;
                                        c1a c1aVar = (c1a) obj;
                                        if (c1aVar.b == pageBlock2) {
                                            Rect rect = i1aVar.b;
                                            iArr2[0] = rect.left;
                                            iArr2[1] = i1aVar.Z + rect.top;
                                            imageReceiver = c1aVar.c;
                                            break;
                                        }
                                    }
                                    continue;
                                    i3++;
                                } else {
                                    c = 0;
                                    c2 = 1;
                                    if (i1aVar instanceof z1a) {
                                        z1a z1aVar = (z1a) i1aVar;
                                        ArrayList arrayList4 = z1aVar.d0;
                                        int i5 = z1aVar.g0;
                                        if (i5 >= 0 && i5 < arrayList4.size() && ((c1a) arrayList4.get(i5)).b == pageBlock2) {
                                            Rect rect2 = i1aVar.b;
                                            iArr2[0] = rect2.left;
                                            iArr2[1] = i1aVar.Z + rect2.top;
                                            imageReceiver = ((c1a) arrayList4.get(i5)).c;
                                            break;
                                        }
                                        i3++;
                                    } else {
                                        pageBlock = null;
                                        imageReceiver2 = null;
                                        if (pageBlock == pageBlock2 && imageReceiver2 != null) {
                                            Rect rect3 = i1aVar.b;
                                            iArr2[c] = rect3.left;
                                            iArr2[c2] = i1aVar.Z + rect3.top;
                                            imageReceiver = imageReceiver2;
                                            break;
                                        }
                                        i3++;
                                    }
                                }
                                c = 0;
                                c2 = 1;
                                if (pageBlock == pageBlock2) {
                                    Rect rect32 = i1aVar.b;
                                    iArr2[c] = rect32.left;
                                    iArr2[c2] = i1aVar.Z + rect32.top;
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
                            iArr[c] = wf2Var.getTextX() + iArr2[c] + iArr[c];
                            iArr[c2] = wf2Var.getTextY() + iArr2[c2] + iArr[c2];
                        }
                    } else {
                        c = 0;
                        c2 = 1;
                        imageReceiver = null;
                    }
                    if (imageReceiver == null) {
                        i2++;
                        hw1Var = this;
                    } else {
                        zt8 zt8Var = new zt8();
                        zt8Var.b = iArr[c];
                        zt8Var.c = iArr[c2];
                        zt8Var.d = rx1Var.E0;
                        zt8Var.a = imageReceiver;
                        zt8Var.e = imageReceiver.o();
                        zt8Var.h = imageReceiver.y();
                        zt8Var.j = (int) ((rx1Var.Y9 - rx1Var.aa) - an.M(4.0f));
                        zt8Var.i = (int) (rx1Var.C7(i5e.c) + rx1Var.w.d() + an.M(9.0f) + rx1Var.kb + rx1Var.Jd);
                        return zt8Var;
                    }
                }
                return null;
            }
            return null;
        }
        return null;
    }
}
