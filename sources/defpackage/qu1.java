package defpackage;

import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class qu1 extends kn8 {
    public final ArrayList a;
    public final int[] b = new int[2];
    public final zv1 c;

    public qu1(zv1 zv1Var, ArrayList arrayList) {
        this.c = zv1Var;
        this.a = arrayList;
    }

    @Override
    public final rn8 M(fc7 fc7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        char c;
        char c2;
        ImageReceiver imageReceiver;
        yd2 yd2Var;
        fc7 messageObject;
        aw9 aw9Var;
        TL_iv.PageBlock pageBlock;
        ImageReceiver imageReceiver2;
        qu1 qu1Var = this;
        zv1 zv1Var = qu1Var.c;
        if (zv1Var.B0 != null && i >= 0) {
            ArrayList arrayList = qu1Var.a;
            if (i < arrayList.size()) {
                TL_iv.PageBlock pageBlock2 = (TL_iv.PageBlock) arrayList.get(i);
                int childCount = zv1Var.B0.getChildCount();
                int i2 = 0;
                while (i2 < childCount) {
                    View childAt = zv1Var.B0.getChildAt(i2);
                    boolean z3 = childAt instanceof yd2;
                    int[] iArr = qu1Var.b;
                    if (z3 && (messageObject = (yd2Var = (yd2) childAt).getMessageObject()) != null && (aw9Var = messageObject.z2) != null) {
                        int[] iArr2 = new int[2];
                        ArrayList arrayList2 = aw9Var.g;
                        int i3 = 0;
                        while (true) {
                            if (i3 < arrayList2.size()) {
                                wu9 wu9Var = (wu9) arrayList2.get(i3);
                                if (wu9Var instanceof jv9) {
                                    jv9 jv9Var = (jv9) wu9Var;
                                    pageBlock = jv9Var.t0;
                                    imageReceiver2 = jv9Var.a0;
                                } else if (wu9Var instanceof vv9) {
                                    vv9 vv9Var = (vv9) wu9Var;
                                    TL_iv.pageBlockVideo pageblockvideo = vv9Var.t0;
                                    imageReceiver2 = vv9Var.a0;
                                    pageBlock = pageblockvideo;
                                } else if (wu9Var instanceof bv9) {
                                    ArrayList arrayList3 = ((bv9) wu9Var).a0;
                                    int size = arrayList3.size();
                                    c = 0;
                                    int i4 = 0;
                                    while (i4 < size) {
                                        Object obj = arrayList3.get(i4);
                                        i4++;
                                        c2 = 1;
                                        qu9 qu9Var = (qu9) obj;
                                        if (qu9Var.b == pageBlock2) {
                                            Rect rect = wu9Var.b;
                                            iArr2[0] = rect.left;
                                            iArr2[1] = wu9Var.W + rect.top;
                                            imageReceiver = qu9Var.c;
                                            break;
                                        }
                                    }
                                    continue;
                                    i3++;
                                } else {
                                    c = 0;
                                    c2 = 1;
                                    if (wu9Var instanceof nv9) {
                                        nv9 nv9Var = (nv9) wu9Var;
                                        ArrayList arrayList4 = nv9Var.a0;
                                        int i5 = nv9Var.d0;
                                        if (i5 >= 0 && i5 < arrayList4.size() && ((qu9) arrayList4.get(i5)).b == pageBlock2) {
                                            Rect rect2 = wu9Var.b;
                                            iArr2[0] = rect2.left;
                                            iArr2[1] = wu9Var.W + rect2.top;
                                            imageReceiver = ((qu9) arrayList4.get(i5)).c;
                                            break;
                                        }
                                        i3++;
                                    } else {
                                        pageBlock = null;
                                        imageReceiver2 = null;
                                        if (pageBlock == pageBlock2 && imageReceiver2 != null) {
                                            Rect rect3 = wu9Var.b;
                                            iArr2[c] = rect3.left;
                                            iArr2[c2] = wu9Var.W + rect3.top;
                                            imageReceiver = imageReceiver2;
                                            break;
                                        }
                                        i3++;
                                    }
                                }
                                c = 0;
                                c2 = 1;
                                if (pageBlock == pageBlock2) {
                                    Rect rect32 = wu9Var.b;
                                    iArr2[c] = rect32.left;
                                    iArr2[c2] = wu9Var.W + rect32.top;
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
                            iArr[c] = yd2Var.getTextX() + iArr2[c] + iArr[c];
                            iArr[c2] = yd2Var.getTextY() + iArr2[c2] + iArr[c2];
                        }
                    } else {
                        c = 0;
                        c2 = 1;
                        imageReceiver = null;
                    }
                    if (imageReceiver == null) {
                        i2++;
                        qu1Var = this;
                    } else {
                        rn8 rn8Var = new rn8();
                        rn8Var.b = iArr[c];
                        rn8Var.c = iArr[c2];
                        rn8Var.d = zv1Var.B0;
                        rn8Var.a = imageReceiver;
                        rn8Var.e = imageReceiver.o();
                        rn8Var.h = imageReceiver.y();
                        rn8Var.j = (int) ((zv1Var.T9 - zv1Var.V9) - bm.M(4.0f));
                        rn8Var.i = (int) (zv1Var.r7(gec.c) + zv1Var.w.d() + bm.M(9.0f) + zv1Var.fb + zv1Var.Dd);
                        return rn8Var;
                    }
                }
                return null;
            }
            return null;
        }
        return null;
    }
}
