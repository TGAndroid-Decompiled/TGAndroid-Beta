package defpackage;

import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class bv1 extends xk8 {
    public final ArrayList a;
    public final int[] b = new int[2];
    public final kw1 c;

    public bv1(kw1 kw1Var, ArrayList arrayList) {
        this.c = kw1Var;
        this.a = arrayList;
    }

    @Override
    public final el8 M(pa7 pa7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        char c;
        char c2;
        ImageReceiver imageReceiver;
        vd2 vd2Var;
        pa7 messageObject;
        bt9 bt9Var;
        TL_iv.PageBlock pageBlock;
        ImageReceiver imageReceiver2;
        bv1 bv1Var = this;
        kw1 kw1Var = bv1Var.c;
        if (kw1Var.A0 != null && i >= 0) {
            ArrayList arrayList = bv1Var.a;
            if (i < arrayList.size()) {
                TL_iv.PageBlock pageBlock2 = (TL_iv.PageBlock) arrayList.get(i);
                int childCount = kw1Var.A0.getChildCount();
                int i2 = 0;
                while (i2 < childCount) {
                    View childAt = kw1Var.A0.getChildAt(i2);
                    boolean z3 = childAt instanceof vd2;
                    int[] iArr = bv1Var.b;
                    if (z3 && (messageObject = (vd2Var = (vd2) childAt).getMessageObject()) != null && (bt9Var = messageObject.y2) != null) {
                        int[] iArr2 = new int[2];
                        ArrayList arrayList2 = bt9Var.g;
                        int i3 = 0;
                        while (true) {
                            if (i3 < arrayList2.size()) {
                                xr9 xr9Var = (xr9) arrayList2.get(i3);
                                if (xr9Var instanceof ks9) {
                                    ks9 ks9Var = (ks9) xr9Var;
                                    pageBlock = ks9Var.t0;
                                    imageReceiver2 = ks9Var.a0;
                                } else if (xr9Var instanceof ws9) {
                                    ws9 ws9Var = (ws9) xr9Var;
                                    TL_iv.pageBlockVideo pageblockvideo = ws9Var.t0;
                                    imageReceiver2 = ws9Var.a0;
                                    pageBlock = pageblockvideo;
                                } else if (xr9Var instanceof cs9) {
                                    ArrayList arrayList3 = ((cs9) xr9Var).a0;
                                    int size = arrayList3.size();
                                    c = 0;
                                    int i4 = 0;
                                    while (i4 < size) {
                                        Object obj = arrayList3.get(i4);
                                        i4++;
                                        c2 = 1;
                                        rr9 rr9Var = (rr9) obj;
                                        if (rr9Var.b == pageBlock2) {
                                            Rect rect = xr9Var.b;
                                            iArr2[0] = rect.left;
                                            iArr2[1] = xr9Var.W + rect.top;
                                            imageReceiver = rr9Var.c;
                                            break;
                                        }
                                    }
                                    continue;
                                    i3++;
                                } else {
                                    c = 0;
                                    c2 = 1;
                                    if (xr9Var instanceof os9) {
                                        os9 os9Var = (os9) xr9Var;
                                        ArrayList arrayList4 = os9Var.a0;
                                        int i5 = os9Var.d0;
                                        if (i5 >= 0 && i5 < arrayList4.size() && ((rr9) arrayList4.get(i5)).b == pageBlock2) {
                                            Rect rect2 = xr9Var.b;
                                            iArr2[0] = rect2.left;
                                            iArr2[1] = xr9Var.W + rect2.top;
                                            imageReceiver = ((rr9) arrayList4.get(i5)).c;
                                            break;
                                        }
                                        i3++;
                                    } else {
                                        pageBlock = null;
                                        imageReceiver2 = null;
                                        if (pageBlock == pageBlock2 && imageReceiver2 != null) {
                                            Rect rect3 = xr9Var.b;
                                            iArr2[c] = rect3.left;
                                            iArr2[c2] = xr9Var.W + rect3.top;
                                            imageReceiver = imageReceiver2;
                                            break;
                                        }
                                        i3++;
                                    }
                                }
                                c = 0;
                                c2 = 1;
                                if (pageBlock == pageBlock2) {
                                    Rect rect32 = xr9Var.b;
                                    iArr2[c] = rect32.left;
                                    iArr2[c2] = xr9Var.W + rect32.top;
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
                            iArr[c] = vd2Var.getTextX() + iArr2[c] + iArr[c];
                            iArr[c2] = vd2Var.getTextY() + iArr2[c2] + iArr[c2];
                        }
                    } else {
                        c = 0;
                        c2 = 1;
                        imageReceiver = null;
                    }
                    if (imageReceiver == null) {
                        i2++;
                        bv1Var = this;
                    } else {
                        el8 el8Var = new el8();
                        el8Var.b = iArr[c];
                        el8Var.c = iArr[c2];
                        el8Var.d = kw1Var.A0;
                        el8Var.a = imageReceiver;
                        el8Var.e = imageReceiver.p();
                        el8Var.h = imageReceiver.z();
                        el8Var.j = (int) ((kw1Var.R9 - kw1Var.T9) - bm.M(4.0f));
                        el8Var.i = (int) (kw1Var.t7(t9c.c) + kw1Var.w.d() + bm.M(9.0f) + kw1Var.ab + kw1Var.xd);
                        return el8Var;
                    }
                }
                return null;
            }
            return null;
        }
        return null;
    }
}
