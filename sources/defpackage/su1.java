package defpackage;

import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class su1 extends ai8 {
    public final ArrayList a;
    public final int[] b = new int[2];
    public final bw1 c;

    public su1(bw1 bw1Var, ArrayList arrayList) {
        this.c = bw1Var;
        this.a = arrayList;
    }

    @Override
    public final hi8 M(s87 s87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        char c;
        char c2;
        ImageReceiver imageReceiver;
        ld2 ld2Var;
        s87 messageObject;
        qq9 qq9Var;
        TL_iv.PageBlock pageBlock;
        ImageReceiver imageReceiver2;
        su1 su1Var = this;
        bw1 bw1Var = su1Var.c;
        if (bw1Var.A0 != null && i >= 0) {
            ArrayList arrayList = su1Var.a;
            if (i < arrayList.size()) {
                TL_iv.PageBlock pageBlock2 = (TL_iv.PageBlock) arrayList.get(i);
                int childCount = bw1Var.A0.getChildCount();
                int i2 = 0;
                while (i2 < childCount) {
                    View childAt = bw1Var.A0.getChildAt(i2);
                    boolean z3 = childAt instanceof ld2;
                    int[] iArr = su1Var.b;
                    if (z3 && (messageObject = (ld2Var = (ld2) childAt).getMessageObject()) != null && (qq9Var = messageObject.y2) != null) {
                        int[] iArr2 = new int[2];
                        ArrayList arrayList2 = qq9Var.g;
                        int i3 = 0;
                        while (true) {
                            if (i3 < arrayList2.size()) {
                                mp9 mp9Var = (mp9) arrayList2.get(i3);
                                if (mp9Var instanceof zp9) {
                                    zp9 zp9Var = (zp9) mp9Var;
                                    pageBlock = zp9Var.t0;
                                    imageReceiver2 = zp9Var.a0;
                                } else if (mp9Var instanceof lq9) {
                                    lq9 lq9Var = (lq9) mp9Var;
                                    TL_iv.pageBlockVideo pageblockvideo = lq9Var.t0;
                                    imageReceiver2 = lq9Var.a0;
                                    pageBlock = pageblockvideo;
                                } else if (mp9Var instanceof rp9) {
                                    ArrayList arrayList3 = ((rp9) mp9Var).a0;
                                    int size = arrayList3.size();
                                    c = 0;
                                    int i4 = 0;
                                    while (i4 < size) {
                                        Object obj = arrayList3.get(i4);
                                        i4++;
                                        c2 = 1;
                                        gp9 gp9Var = (gp9) obj;
                                        if (gp9Var.b == pageBlock2) {
                                            Rect rect = mp9Var.b;
                                            iArr2[0] = rect.left;
                                            iArr2[1] = mp9Var.W + rect.top;
                                            imageReceiver = gp9Var.c;
                                            break;
                                        }
                                    }
                                    continue;
                                    i3++;
                                } else {
                                    c = 0;
                                    c2 = 1;
                                    if (mp9Var instanceof dq9) {
                                        dq9 dq9Var = (dq9) mp9Var;
                                        ArrayList arrayList4 = dq9Var.a0;
                                        int i5 = dq9Var.d0;
                                        if (i5 >= 0 && i5 < arrayList4.size() && ((gp9) arrayList4.get(i5)).b == pageBlock2) {
                                            Rect rect2 = mp9Var.b;
                                            iArr2[0] = rect2.left;
                                            iArr2[1] = mp9Var.W + rect2.top;
                                            imageReceiver = ((gp9) arrayList4.get(i5)).c;
                                            break;
                                        }
                                        i3++;
                                    } else {
                                        pageBlock = null;
                                        imageReceiver2 = null;
                                        if (pageBlock == pageBlock2 && imageReceiver2 != null) {
                                            Rect rect3 = mp9Var.b;
                                            iArr2[c] = rect3.left;
                                            iArr2[c2] = mp9Var.W + rect3.top;
                                            imageReceiver = imageReceiver2;
                                            break;
                                        }
                                        i3++;
                                    }
                                }
                                c = 0;
                                c2 = 1;
                                if (pageBlock == pageBlock2) {
                                    Rect rect32 = mp9Var.b;
                                    iArr2[c] = rect32.left;
                                    iArr2[c2] = mp9Var.W + rect32.top;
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
                            iArr[c] = ld2Var.getTextX() + iArr2[c] + iArr[c];
                            iArr[c2] = ld2Var.getTextY() + iArr2[c2] + iArr[c2];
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
                        hi8 hi8Var = new hi8();
                        hi8Var.b = iArr[c];
                        hi8Var.c = iArr[c2];
                        hi8Var.d = bw1Var.A0;
                        hi8Var.a = imageReceiver;
                        hi8Var.e = imageReceiver.p();
                        hi8Var.h = imageReceiver.z();
                        hi8Var.j = (int) ((bw1Var.R9 - bw1Var.T9) - ol.M(4.0f));
                        hi8Var.i = (int) (bw1Var.t7(e7c.c) + bw1Var.w.d() + ol.M(9.0f) + bw1Var.ab + bw1Var.sd);
                        return hi8Var;
                    }
                }
                return null;
            }
            return null;
        }
        return null;
    }
}
