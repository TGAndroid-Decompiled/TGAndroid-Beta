package defpackage;

import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class vt1 extends ei8 {
    public final ArrayList a;
    public final int[] b = new int[2];
    public final wu1 c;

    public vt1(wu1 wu1Var, ArrayList arrayList) {
        this.c = wu1Var;
        this.a = arrayList;
    }

    @Override
    public final li8 M(z77 z77Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        char c;
        char c2;
        ImageReceiver imageReceiver;
        hc2 hc2Var;
        z77 messageObject;
        fp9 fp9Var;
        wjc wjcVar;
        ImageReceiver imageReceiver2;
        vt1 vt1Var = this;
        wu1 wu1Var = vt1Var.c;
        if (wu1Var.E0 != null && i >= 0) {
            ArrayList arrayList = vt1Var.a;
            if (i < arrayList.size()) {
                wjc wjcVar2 = (wjc) arrayList.get(i);
                int childCount = wu1Var.E0.getChildCount();
                int i2 = 0;
                while (i2 < childCount) {
                    View childAt = wu1Var.E0.getChildAt(i2);
                    boolean z3 = childAt instanceof hc2;
                    int[] iArr = vt1Var.b;
                    if (z3 && (messageObject = (hc2Var = (hc2) childAt).getMessageObject()) != null && (fp9Var = messageObject.z2) != null) {
                        int[] iArr2 = new int[2];
                        ArrayList arrayList2 = fp9Var.g;
                        int i3 = 0;
                        while (true) {
                            if (i3 < arrayList2.size()) {
                                bo9 bo9Var = (bo9) arrayList2.get(i3);
                                if (bo9Var instanceof oo9) {
                                    oo9 oo9Var = (oo9) bo9Var;
                                    wjcVar = oo9Var.w0;
                                    imageReceiver2 = oo9Var.d0;
                                } else if (bo9Var instanceof ap9) {
                                    ap9 ap9Var = (ap9) bo9Var;
                                    wlc wlcVar = ap9Var.w0;
                                    imageReceiver2 = ap9Var.d0;
                                    wjcVar = wlcVar;
                                } else if (bo9Var instanceof go9) {
                                    ArrayList arrayList3 = ((go9) bo9Var).d0;
                                    int size = arrayList3.size();
                                    c = 0;
                                    int i4 = 0;
                                    while (i4 < size) {
                                        Object obj = arrayList3.get(i4);
                                        i4++;
                                        c2 = 1;
                                        vn9 vn9Var = (vn9) obj;
                                        if (vn9Var.b == wjcVar2) {
                                            Rect rect = bo9Var.b;
                                            iArr2[0] = rect.left;
                                            iArr2[1] = bo9Var.Z + rect.top;
                                            imageReceiver = vn9Var.c;
                                            break;
                                        }
                                    }
                                    continue;
                                    i3++;
                                } else {
                                    c = 0;
                                    c2 = 1;
                                    if (bo9Var instanceof so9) {
                                        so9 so9Var = (so9) bo9Var;
                                        ArrayList arrayList4 = so9Var.d0;
                                        int i5 = so9Var.g0;
                                        if (i5 >= 0 && i5 < arrayList4.size() && ((vn9) arrayList4.get(i5)).b == wjcVar2) {
                                            Rect rect2 = bo9Var.b;
                                            iArr2[0] = rect2.left;
                                            iArr2[1] = bo9Var.Z + rect2.top;
                                            imageReceiver = ((vn9) arrayList4.get(i5)).c;
                                            break;
                                        }
                                        i3++;
                                    } else {
                                        wjcVar = null;
                                        imageReceiver2 = null;
                                        if (wjcVar == wjcVar2 && imageReceiver2 != null) {
                                            Rect rect3 = bo9Var.b;
                                            iArr2[c] = rect3.left;
                                            iArr2[c2] = bo9Var.Z + rect3.top;
                                            imageReceiver = imageReceiver2;
                                            break;
                                        }
                                        i3++;
                                    }
                                }
                                c = 0;
                                c2 = 1;
                                if (wjcVar == wjcVar2) {
                                    Rect rect32 = bo9Var.b;
                                    iArr2[c] = rect32.left;
                                    iArr2[c2] = bo9Var.Z + rect32.top;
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
                            iArr[c] = hc2Var.getTextX() + iArr2[c] + iArr[c];
                            iArr[c2] = hc2Var.getTextY() + iArr2[c2] + iArr[c2];
                        }
                    } else {
                        c = 0;
                        c2 = 1;
                        imageReceiver = null;
                    }
                    if (imageReceiver == null) {
                        i2++;
                        vt1Var = this;
                    } else {
                        li8 li8Var = new li8();
                        li8Var.b = iArr[c];
                        li8Var.c = iArr[c2];
                        li8Var.d = wu1Var.E0;
                        li8Var.a = imageReceiver;
                        li8Var.e = imageReceiver.o();
                        li8Var.h = imageReceiver.y();
                        li8Var.j = (int) ((wu1Var.Y9 - wu1Var.aa) - pm.M(4.0f));
                        li8Var.i = (int) (wu1Var.C7(v7f.c) + wu1Var.w.d() + pm.M(9.0f) + wu1Var.kb + wu1Var.Jd);
                        return li8Var;
                    }
                }
                return null;
            }
            return null;
        }
        return null;
    }
}
