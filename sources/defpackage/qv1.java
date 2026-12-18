package defpackage;

import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class qv1 extends js8 {
    public final ArrayList a;
    public final int[] b = new int[2];
    public final zw1 c;

    public qv1(zw1 zw1Var, ArrayList arrayList) {
        this.c = zw1Var;
        this.a = arrayList;
    }

    @Override
    public final qs8 M(ug7 ug7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        char c;
        char c2;
        ImageReceiver imageReceiver;
        bf2 bf2Var;
        ug7 messageObject;
        d1a d1aVar;
        TL_iv.PageBlock pageBlock;
        ImageReceiver imageReceiver2;
        qv1 qv1Var = this;
        zw1 zw1Var = qv1Var.c;
        if (zw1Var.D0 != null && i >= 0) {
            ArrayList arrayList = qv1Var.a;
            if (i < arrayList.size()) {
                TL_iv.PageBlock pageBlock2 = (TL_iv.PageBlock) arrayList.get(i);
                int childCount = zw1Var.D0.getChildCount();
                int i2 = 0;
                while (i2 < childCount) {
                    View childAt = zw1Var.D0.getChildAt(i2);
                    boolean z3 = childAt instanceof bf2;
                    int[] iArr = qv1Var.b;
                    if (z3 && (messageObject = (bf2Var = (bf2) childAt).getMessageObject()) != null && (d1aVar = messageObject.y2) != null) {
                        int[] iArr2 = new int[2];
                        ArrayList arrayList2 = d1aVar.g;
                        int i3 = 0;
                        while (true) {
                            if (i3 < arrayList2.size()) {
                                yz9 yz9Var = (yz9) arrayList2.get(i3);
                                if (yz9Var instanceof l0a) {
                                    l0a l0aVar = (l0a) yz9Var;
                                    pageBlock = l0aVar.w0;
                                    imageReceiver2 = l0aVar.d0;
                                } else if (yz9Var instanceof y0a) {
                                    y0a y0aVar = (y0a) yz9Var;
                                    TL_iv.pageBlockVideo pageblockvideo = y0aVar.w0;
                                    imageReceiver2 = y0aVar.d0;
                                    pageBlock = pageblockvideo;
                                } else if (yz9Var instanceof d0a) {
                                    ArrayList arrayList3 = ((d0a) yz9Var).d0;
                                    int size = arrayList3.size();
                                    c = 0;
                                    int i4 = 0;
                                    while (i4 < size) {
                                        Object obj = arrayList3.get(i4);
                                        i4++;
                                        c2 = 1;
                                        sz9 sz9Var = (sz9) obj;
                                        if (sz9Var.b == pageBlock2) {
                                            Rect rect = yz9Var.b;
                                            iArr2[0] = rect.left;
                                            iArr2[1] = yz9Var.Z + rect.top;
                                            imageReceiver = sz9Var.c;
                                            break;
                                        }
                                    }
                                    continue;
                                    i3++;
                                } else {
                                    c = 0;
                                    c2 = 1;
                                    if (yz9Var instanceof p0a) {
                                        p0a p0aVar = (p0a) yz9Var;
                                        ArrayList arrayList4 = p0aVar.d0;
                                        int i5 = p0aVar.g0;
                                        if (i5 >= 0 && i5 < arrayList4.size() && ((sz9) arrayList4.get(i5)).b == pageBlock2) {
                                            Rect rect2 = yz9Var.b;
                                            iArr2[0] = rect2.left;
                                            iArr2[1] = yz9Var.Z + rect2.top;
                                            imageReceiver = ((sz9) arrayList4.get(i5)).c;
                                            break;
                                        }
                                        i3++;
                                    } else {
                                        pageBlock = null;
                                        imageReceiver2 = null;
                                        if (pageBlock == pageBlock2 && imageReceiver2 != null) {
                                            Rect rect3 = yz9Var.b;
                                            iArr2[c] = rect3.left;
                                            iArr2[c2] = yz9Var.Z + rect3.top;
                                            imageReceiver = imageReceiver2;
                                            break;
                                        }
                                        i3++;
                                    }
                                }
                                c = 0;
                                c2 = 1;
                                if (pageBlock == pageBlock2) {
                                    Rect rect32 = yz9Var.b;
                                    iArr2[c] = rect32.left;
                                    iArr2[c2] = yz9Var.Z + rect32.top;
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
                            iArr[c] = bf2Var.getTextX() + iArr2[c] + iArr[c];
                            iArr[c2] = bf2Var.getTextY() + iArr2[c2] + iArr[c2];
                        }
                    } else {
                        c = 0;
                        c2 = 1;
                        imageReceiver = null;
                    }
                    if (imageReceiver == null) {
                        i2++;
                        qv1Var = this;
                    } else {
                        qs8 qs8Var = new qs8();
                        qs8Var.b = iArr[c];
                        qs8Var.c = iArr[c2];
                        qs8Var.d = zw1Var.D0;
                        qs8Var.a = imageReceiver;
                        qs8Var.e = imageReceiver.o();
                        qs8Var.h = imageReceiver.y();
                        qs8Var.j = (int) ((zw1Var.V9 - zw1Var.X9) - cm.M(4.0f));
                        qs8Var.i = (int) (zw1Var.x7(akc.c) + zw1Var.w.d() + cm.M(9.0f) + zw1Var.hb + zw1Var.Ed);
                        return qs8Var;
                    }
                }
                return null;
            }
            return null;
        }
        return null;
    }
}
