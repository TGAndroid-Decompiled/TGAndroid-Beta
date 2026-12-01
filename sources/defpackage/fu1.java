package defpackage;

import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class fu1 extends hh8 {
    public final ArrayList a;
    public final int[] b = new int[2];
    public final ov1 c;

    public fu1(ov1 ov1Var, ArrayList arrayList) {
        this.c = ov1Var;
        this.a = arrayList;
    }

    @Override
    public final oh8 M(z77 z77Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        char c;
        char c2;
        ImageReceiver imageReceiver;
        yc2 yc2Var;
        z77 messageObject;
        wp9 wp9Var;
        TL_iv.PageBlock pageBlock;
        ImageReceiver imageReceiver2;
        fu1 fu1Var = this;
        ov1 ov1Var = fu1Var.c;
        if (ov1Var.A0 != null && i >= 0) {
            ArrayList arrayList = fu1Var.a;
            if (i < arrayList.size()) {
                TL_iv.PageBlock pageBlock2 = (TL_iv.PageBlock) arrayList.get(i);
                int childCount = ov1Var.A0.getChildCount();
                int i2 = 0;
                while (i2 < childCount) {
                    View childAt = ov1Var.A0.getChildAt(i2);
                    boolean z3 = childAt instanceof yc2;
                    int[] iArr = fu1Var.b;
                    if (z3 && (messageObject = (yc2Var = (yc2) childAt).getMessageObject()) != null && (wp9Var = messageObject.y2) != null) {
                        int[] iArr2 = new int[2];
                        ArrayList arrayList2 = wp9Var.g;
                        int i3 = 0;
                        while (true) {
                            if (i3 < arrayList2.size()) {
                                so9 so9Var = (so9) arrayList2.get(i3);
                                if (so9Var instanceof fp9) {
                                    fp9 fp9Var = (fp9) so9Var;
                                    pageBlock = fp9Var.t0;
                                    imageReceiver2 = fp9Var.a0;
                                } else if (so9Var instanceof rp9) {
                                    rp9 rp9Var = (rp9) so9Var;
                                    TL_iv.pageBlockVideo pageblockvideo = rp9Var.t0;
                                    imageReceiver2 = rp9Var.a0;
                                    pageBlock = pageblockvideo;
                                } else if (so9Var instanceof xo9) {
                                    ArrayList arrayList3 = ((xo9) so9Var).a0;
                                    int size = arrayList3.size();
                                    c = 0;
                                    int i4 = 0;
                                    while (i4 < size) {
                                        Object obj = arrayList3.get(i4);
                                        i4++;
                                        c2 = 1;
                                        mo9 mo9Var = (mo9) obj;
                                        if (mo9Var.b == pageBlock2) {
                                            Rect rect = so9Var.b;
                                            iArr2[0] = rect.left;
                                            iArr2[1] = so9Var.W + rect.top;
                                            imageReceiver = mo9Var.c;
                                            break;
                                        }
                                    }
                                    continue;
                                    i3++;
                                } else {
                                    c = 0;
                                    c2 = 1;
                                    if (so9Var instanceof jp9) {
                                        jp9 jp9Var = (jp9) so9Var;
                                        ArrayList arrayList4 = jp9Var.a0;
                                        int i5 = jp9Var.d0;
                                        if (i5 >= 0 && i5 < arrayList4.size() && ((mo9) arrayList4.get(i5)).b == pageBlock2) {
                                            Rect rect2 = so9Var.b;
                                            iArr2[0] = rect2.left;
                                            iArr2[1] = so9Var.W + rect2.top;
                                            imageReceiver = ((mo9) arrayList4.get(i5)).c;
                                            break;
                                        }
                                        i3++;
                                    } else {
                                        pageBlock = null;
                                        imageReceiver2 = null;
                                        if (pageBlock == pageBlock2 && imageReceiver2 != null) {
                                            Rect rect3 = so9Var.b;
                                            iArr2[c] = rect3.left;
                                            iArr2[c2] = so9Var.W + rect3.top;
                                            imageReceiver = imageReceiver2;
                                            break;
                                        }
                                        i3++;
                                    }
                                }
                                c = 0;
                                c2 = 1;
                                if (pageBlock == pageBlock2) {
                                    Rect rect32 = so9Var.b;
                                    iArr2[c] = rect32.left;
                                    iArr2[c2] = so9Var.W + rect32.top;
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
                            iArr[c] = yc2Var.getTextX() + iArr2[c] + iArr[c];
                            iArr[c2] = yc2Var.getTextY() + iArr2[c2] + iArr[c2];
                        }
                    } else {
                        c = 0;
                        c2 = 1;
                        imageReceiver = null;
                    }
                    if (imageReceiver == null) {
                        i2++;
                        fu1Var = this;
                    } else {
                        oh8 oh8Var = new oh8();
                        oh8Var.b = iArr[c];
                        oh8Var.c = iArr[c2];
                        oh8Var.d = ov1Var.A0;
                        oh8Var.a = imageReceiver;
                        oh8Var.e = imageReceiver.p();
                        oh8Var.h = imageReceiver.z();
                        oh8Var.j = (int) ((ov1Var.R9 - ov1Var.T9) - gl.M(4.0f));
                        oh8Var.i = (int) (ov1Var.s7(h6c.c) + ov1Var.w.d() + gl.M(9.0f) + ov1Var.ab + ov1Var.sd);
                        return oh8Var;
                    }
                }
                return null;
            }
            return null;
        }
        return null;
    }
}
