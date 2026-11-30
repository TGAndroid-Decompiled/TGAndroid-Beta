package defpackage;

import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class tt1 extends gg8 {
    public final ArrayList a;
    public final int[] b = new int[2];
    public final cv1 c;

    public tt1(cv1 cv1Var, ArrayList arrayList) {
        this.c = cv1Var;
        this.a = arrayList;
    }

    @Override
    public final ng8 M(a77 a77Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        char c;
        char c2;
        ImageReceiver imageReceiver;
        fc2 fc2Var;
        a77 messageObject;
        wo9 wo9Var;
        TL_iv.PageBlock pageBlock;
        ImageReceiver imageReceiver2;
        tt1 tt1Var = this;
        cv1 cv1Var = tt1Var.c;
        if (cv1Var.A0 != null && i >= 0) {
            ArrayList arrayList = tt1Var.a;
            if (i < arrayList.size()) {
                TL_iv.PageBlock pageBlock2 = (TL_iv.PageBlock) arrayList.get(i);
                int childCount = cv1Var.A0.getChildCount();
                int i2 = 0;
                while (i2 < childCount) {
                    View childAt = cv1Var.A0.getChildAt(i2);
                    boolean z3 = childAt instanceof fc2;
                    int[] iArr = tt1Var.b;
                    if (z3 && (messageObject = (fc2Var = (fc2) childAt).getMessageObject()) != null && (wo9Var = messageObject.y2) != null) {
                        int[] iArr2 = new int[2];
                        ArrayList arrayList2 = wo9Var.g;
                        int i3 = 0;
                        while (true) {
                            if (i3 < arrayList2.size()) {
                                sn9 sn9Var = (sn9) arrayList2.get(i3);
                                if (sn9Var instanceof fo9) {
                                    fo9 fo9Var = (fo9) sn9Var;
                                    pageBlock = fo9Var.t0;
                                    imageReceiver2 = fo9Var.a0;
                                } else if (sn9Var instanceof ro9) {
                                    ro9 ro9Var = (ro9) sn9Var;
                                    TL_iv.pageBlockVideo pageblockvideo = ro9Var.t0;
                                    imageReceiver2 = ro9Var.a0;
                                    pageBlock = pageblockvideo;
                                } else if (sn9Var instanceof xn9) {
                                    ArrayList arrayList3 = ((xn9) sn9Var).a0;
                                    int size = arrayList3.size();
                                    c = 0;
                                    int i4 = 0;
                                    while (i4 < size) {
                                        Object obj = arrayList3.get(i4);
                                        i4++;
                                        c2 = 1;
                                        mn9 mn9Var = (mn9) obj;
                                        if (mn9Var.b == pageBlock2) {
                                            Rect rect = sn9Var.b;
                                            iArr2[0] = rect.left;
                                            iArr2[1] = sn9Var.W + rect.top;
                                            imageReceiver = mn9Var.c;
                                            break;
                                        }
                                    }
                                    continue;
                                    i3++;
                                } else {
                                    c = 0;
                                    c2 = 1;
                                    if (sn9Var instanceof jo9) {
                                        jo9 jo9Var = (jo9) sn9Var;
                                        ArrayList arrayList4 = jo9Var.a0;
                                        int i5 = jo9Var.d0;
                                        if (i5 >= 0 && i5 < arrayList4.size() && ((mn9) arrayList4.get(i5)).b == pageBlock2) {
                                            Rect rect2 = sn9Var.b;
                                            iArr2[0] = rect2.left;
                                            iArr2[1] = sn9Var.W + rect2.top;
                                            imageReceiver = ((mn9) arrayList4.get(i5)).c;
                                            break;
                                        }
                                        i3++;
                                    } else {
                                        pageBlock = null;
                                        imageReceiver2 = null;
                                        if (pageBlock == pageBlock2 && imageReceiver2 != null) {
                                            Rect rect3 = sn9Var.b;
                                            iArr2[c] = rect3.left;
                                            iArr2[c2] = sn9Var.W + rect3.top;
                                            imageReceiver = imageReceiver2;
                                            break;
                                        }
                                        i3++;
                                    }
                                }
                                c = 0;
                                c2 = 1;
                                if (pageBlock == pageBlock2) {
                                    Rect rect32 = sn9Var.b;
                                    iArr2[c] = rect32.left;
                                    iArr2[c2] = sn9Var.W + rect32.top;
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
                            iArr[c] = fc2Var.getTextX() + iArr2[c] + iArr[c];
                            iArr[c2] = fc2Var.getTextY() + iArr2[c2] + iArr[c2];
                        }
                    } else {
                        c = 0;
                        c2 = 1;
                        imageReceiver = null;
                    }
                    if (imageReceiver == null) {
                        i2++;
                        tt1Var = this;
                    } else {
                        ng8 ng8Var = new ng8();
                        ng8Var.b = iArr[c];
                        ng8Var.c = iArr[c2];
                        ng8Var.d = cv1Var.A0;
                        ng8Var.a = imageReceiver;
                        ng8Var.e = imageReceiver.p();
                        ng8Var.h = imageReceiver.z();
                        ng8Var.j = (int) ((cv1Var.R9 - cv1Var.T9) - hl.M(4.0f));
                        ng8Var.i = (int) (cv1Var.s7(f5c.c) + cv1Var.w.d() + hl.M(9.0f) + cv1Var.ab + cv1Var.sd);
                        return ng8Var;
                    }
                }
                return null;
            }
            return null;
        }
        return null;
    }
}
