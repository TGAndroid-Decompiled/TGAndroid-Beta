package defpackage;

import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class su1 extends ij8 {
    public final ArrayList a;
    public final int[] b = new int[2];
    public final bw1 c;

    public su1(bw1 bw1Var, ArrayList arrayList) {
        this.c = bw1Var;
        this.a = arrayList;
    }

    @Override
    public final pj8 M(e97 e97Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        char c;
        char c2;
        ImageReceiver imageReceiver;
        ld2 ld2Var;
        e97 messageObject;
        vr9 vr9Var;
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
                    if (z3 && (messageObject = (ld2Var = (ld2) childAt).getMessageObject()) != null && (vr9Var = messageObject.y2) != null) {
                        int[] iArr2 = new int[2];
                        ArrayList arrayList2 = vr9Var.g;
                        int i3 = 0;
                        while (true) {
                            if (i3 < arrayList2.size()) {
                                rq9 rq9Var = (rq9) arrayList2.get(i3);
                                if (rq9Var instanceof er9) {
                                    er9 er9Var = (er9) rq9Var;
                                    pageBlock = er9Var.t0;
                                    imageReceiver2 = er9Var.a0;
                                } else if (rq9Var instanceof qr9) {
                                    qr9 qr9Var = (qr9) rq9Var;
                                    TL_iv.pageBlockVideo pageblockvideo = qr9Var.t0;
                                    imageReceiver2 = qr9Var.a0;
                                    pageBlock = pageblockvideo;
                                } else if (rq9Var instanceof wq9) {
                                    ArrayList arrayList3 = ((wq9) rq9Var).a0;
                                    int size = arrayList3.size();
                                    c = 0;
                                    int i4 = 0;
                                    while (i4 < size) {
                                        Object obj = arrayList3.get(i4);
                                        i4++;
                                        c2 = 1;
                                        lq9 lq9Var = (lq9) obj;
                                        if (lq9Var.b == pageBlock2) {
                                            Rect rect = rq9Var.b;
                                            iArr2[0] = rect.left;
                                            iArr2[1] = rq9Var.W + rect.top;
                                            imageReceiver = lq9Var.c;
                                            break;
                                        }
                                    }
                                    continue;
                                    i3++;
                                } else {
                                    c = 0;
                                    c2 = 1;
                                    if (rq9Var instanceof ir9) {
                                        ir9 ir9Var = (ir9) rq9Var;
                                        ArrayList arrayList4 = ir9Var.a0;
                                        int i5 = ir9Var.d0;
                                        if (i5 >= 0 && i5 < arrayList4.size() && ((lq9) arrayList4.get(i5)).b == pageBlock2) {
                                            Rect rect2 = rq9Var.b;
                                            iArr2[0] = rect2.left;
                                            iArr2[1] = rq9Var.W + rect2.top;
                                            imageReceiver = ((lq9) arrayList4.get(i5)).c;
                                            break;
                                        }
                                        i3++;
                                    } else {
                                        pageBlock = null;
                                        imageReceiver2 = null;
                                        if (pageBlock == pageBlock2 && imageReceiver2 != null) {
                                            Rect rect3 = rq9Var.b;
                                            iArr2[c] = rect3.left;
                                            iArr2[c2] = rq9Var.W + rect3.top;
                                            imageReceiver = imageReceiver2;
                                            break;
                                        }
                                        i3++;
                                    }
                                }
                                c = 0;
                                c2 = 1;
                                if (pageBlock == pageBlock2) {
                                    Rect rect32 = rq9Var.b;
                                    iArr2[c] = rect32.left;
                                    iArr2[c2] = rq9Var.W + rect32.top;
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
                        pj8 pj8Var = new pj8();
                        pj8Var.b = iArr[c];
                        pj8Var.c = iArr[c2];
                        pj8Var.d = bw1Var.A0;
                        pj8Var.a = imageReceiver;
                        pj8Var.e = imageReceiver.p();
                        pj8Var.h = imageReceiver.z();
                        pj8Var.j = (int) ((bw1Var.R9 - bw1Var.T9) - pl.M(4.0f));
                        pj8Var.i = (int) (bw1Var.t7(t8c.c) + bw1Var.w.d() + pl.M(9.0f) + bw1Var.ab + bw1Var.xd);
                        return pj8Var;
                    }
                }
                return null;
            }
            return null;
        }
        return null;
    }
}
