package defpackage;

import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class mw1 extends ws8 {
    public final ArrayList a;
    public final int[] b = new int[2];
    public final wx1 c;

    public mw1(wx1 wx1Var, ArrayList arrayList) {
        this.c = wx1Var;
        this.a = arrayList;
    }

    @Override
    public final dt8 M(qh7 qh7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        char c;
        char c2;
        ImageReceiver imageReceiver;
        dg2 dg2Var;
        qh7 messageObject;
        s1a s1aVar;
        TL_iv.PageBlock pageBlock;
        ImageReceiver imageReceiver2;
        mw1 mw1Var = this;
        wx1 wx1Var = mw1Var.c;
        if (wx1Var.E0 != null && i >= 0) {
            ArrayList arrayList = mw1Var.a;
            if (i < arrayList.size()) {
                TL_iv.PageBlock pageBlock2 = (TL_iv.PageBlock) arrayList.get(i);
                int childCount = wx1Var.E0.getChildCount();
                int i2 = 0;
                while (i2 < childCount) {
                    View childAt = wx1Var.E0.getChildAt(i2);
                    boolean z3 = childAt instanceof dg2;
                    int[] iArr = mw1Var.b;
                    if (z3 && (messageObject = (dg2Var = (dg2) childAt).getMessageObject()) != null && (s1aVar = messageObject.z2) != null) {
                        int[] iArr2 = new int[2];
                        ArrayList arrayList2 = s1aVar.g;
                        int i3 = 0;
                        while (true) {
                            if (i3 < arrayList2.size()) {
                                o0a o0aVar = (o0a) arrayList2.get(i3);
                                if (o0aVar instanceof b1a) {
                                    b1a b1aVar = (b1a) o0aVar;
                                    pageBlock = b1aVar.w0;
                                    imageReceiver2 = b1aVar.d0;
                                } else if (o0aVar instanceof n1a) {
                                    n1a n1aVar = (n1a) o0aVar;
                                    TL_iv.pageBlockVideo pageblockvideo = n1aVar.w0;
                                    imageReceiver2 = n1aVar.d0;
                                    pageBlock = pageblockvideo;
                                } else if (o0aVar instanceof t0a) {
                                    ArrayList arrayList3 = ((t0a) o0aVar).d0;
                                    int size = arrayList3.size();
                                    c = 0;
                                    int i4 = 0;
                                    while (i4 < size) {
                                        Object obj = arrayList3.get(i4);
                                        i4++;
                                        c2 = 1;
                                        i0a i0aVar = (i0a) obj;
                                        if (i0aVar.b == pageBlock2) {
                                            Rect rect = o0aVar.b;
                                            iArr2[0] = rect.left;
                                            iArr2[1] = o0aVar.Z + rect.top;
                                            imageReceiver = i0aVar.c;
                                            break;
                                        }
                                    }
                                    continue;
                                    i3++;
                                } else {
                                    c = 0;
                                    c2 = 1;
                                    if (o0aVar instanceof f1a) {
                                        f1a f1aVar = (f1a) o0aVar;
                                        ArrayList arrayList4 = f1aVar.d0;
                                        int i5 = f1aVar.g0;
                                        if (i5 >= 0 && i5 < arrayList4.size() && ((i0a) arrayList4.get(i5)).b == pageBlock2) {
                                            Rect rect2 = o0aVar.b;
                                            iArr2[0] = rect2.left;
                                            iArr2[1] = o0aVar.Z + rect2.top;
                                            imageReceiver = ((i0a) arrayList4.get(i5)).c;
                                            break;
                                        }
                                        i3++;
                                    } else {
                                        pageBlock = null;
                                        imageReceiver2 = null;
                                        if (pageBlock == pageBlock2 && imageReceiver2 != null) {
                                            Rect rect3 = o0aVar.b;
                                            iArr2[c] = rect3.left;
                                            iArr2[c2] = o0aVar.Z + rect3.top;
                                            imageReceiver = imageReceiver2;
                                            break;
                                        }
                                        i3++;
                                    }
                                }
                                c = 0;
                                c2 = 1;
                                if (pageBlock == pageBlock2) {
                                    Rect rect32 = o0aVar.b;
                                    iArr2[c] = rect32.left;
                                    iArr2[c2] = o0aVar.Z + rect32.top;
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
                            iArr[c] = dg2Var.getTextX() + iArr2[c] + iArr[c];
                            iArr[c2] = dg2Var.getTextY() + iArr2[c2] + iArr[c2];
                        }
                    } else {
                        c = 0;
                        c2 = 1;
                        imageReceiver = null;
                    }
                    if (imageReceiver == null) {
                        i2++;
                        mw1Var = this;
                    } else {
                        dt8 dt8Var = new dt8();
                        dt8Var.b = iArr[c];
                        dt8Var.c = iArr[c2];
                        dt8Var.d = wx1Var.E0;
                        dt8Var.a = imageReceiver;
                        dt8Var.e = imageReceiver.o();
                        dt8Var.h = imageReceiver.y();
                        dt8Var.j = (int) ((wx1Var.X9 - wx1Var.Z9) - cn.M(4.0f));
                        dt8Var.i = (int) (wx1Var.z7(ukc.c) + wx1Var.w.d() + cn.M(9.0f) + wx1Var.jb + wx1Var.Id);
                        return dt8Var;
                    }
                }
                return null;
            }
            return null;
        }
        return null;
    }
}
