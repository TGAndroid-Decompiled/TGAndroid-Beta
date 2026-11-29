package defpackage;

import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class qu1 extends if8 {
    public final ArrayList a;
    public final int[] b = new int[2];
    public final zv1 c;

    public qu1(zv1 zv1Var, ArrayList arrayList) {
        this.c = zv1Var;
        this.a = arrayList;
    }

    @Override
    public final pf8 M(s67 s67Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        char c;
        char c2;
        ImageReceiver imageReceiver;
        bd2 bd2Var;
        s67 messageObject;
        zn9 zn9Var;
        TL_iv.PageBlock pageBlock;
        ImageReceiver imageReceiver2;
        qu1 qu1Var = this;
        zv1 zv1Var = qu1Var.c;
        if (zv1Var.A0 != null && i >= 0) {
            ArrayList arrayList = qu1Var.a;
            if (i < arrayList.size()) {
                TL_iv.PageBlock pageBlock2 = (TL_iv.PageBlock) arrayList.get(i);
                int childCount = zv1Var.A0.getChildCount();
                int i2 = 0;
                while (i2 < childCount) {
                    View childAt = zv1Var.A0.getChildAt(i2);
                    boolean z3 = childAt instanceof bd2;
                    int[] iArr = qu1Var.b;
                    if (z3 && (messageObject = (bd2Var = (bd2) childAt).getMessageObject()) != null && (zn9Var = messageObject.y2) != null) {
                        int[] iArr2 = new int[2];
                        ArrayList arrayList2 = zn9Var.g;
                        int i3 = 0;
                        while (true) {
                            if (i3 < arrayList2.size()) {
                                vm9 vm9Var = (vm9) arrayList2.get(i3);
                                if (vm9Var instanceof in9) {
                                    in9 in9Var = (in9) vm9Var;
                                    pageBlock = in9Var.r0;
                                    imageReceiver2 = in9Var.Y;
                                } else if (vm9Var instanceof un9) {
                                    un9 un9Var = (un9) vm9Var;
                                    TL_iv.pageBlockVideo pageblockvideo = un9Var.r0;
                                    imageReceiver2 = un9Var.Y;
                                    pageBlock = pageblockvideo;
                                } else if (vm9Var instanceof an9) {
                                    ArrayList arrayList3 = ((an9) vm9Var).Y;
                                    int size = arrayList3.size();
                                    c = 0;
                                    int i4 = 0;
                                    while (i4 < size) {
                                        Object obj = arrayList3.get(i4);
                                        i4++;
                                        c2 = 1;
                                        pm9 pm9Var = (pm9) obj;
                                        if (pm9Var.b == pageBlock2) {
                                            Rect rect = vm9Var.b;
                                            iArr2[0] = rect.left;
                                            iArr2[1] = vm9Var.U + rect.top;
                                            imageReceiver = pm9Var.c;
                                            break;
                                        }
                                    }
                                    continue;
                                    i3++;
                                } else {
                                    c = 0;
                                    c2 = 1;
                                    if (vm9Var instanceof mn9) {
                                        mn9 mn9Var = (mn9) vm9Var;
                                        ArrayList arrayList4 = mn9Var.Y;
                                        int i5 = mn9Var.b0;
                                        if (i5 >= 0 && i5 < arrayList4.size() && ((pm9) arrayList4.get(i5)).b == pageBlock2) {
                                            Rect rect2 = vm9Var.b;
                                            iArr2[0] = rect2.left;
                                            iArr2[1] = vm9Var.U + rect2.top;
                                            imageReceiver = ((pm9) arrayList4.get(i5)).c;
                                            break;
                                        }
                                        i3++;
                                    } else {
                                        pageBlock = null;
                                        imageReceiver2 = null;
                                        if (pageBlock == pageBlock2 && imageReceiver2 != null) {
                                            Rect rect3 = vm9Var.b;
                                            iArr2[c] = rect3.left;
                                            iArr2[c2] = vm9Var.U + rect3.top;
                                            imageReceiver = imageReceiver2;
                                            break;
                                        }
                                        i3++;
                                    }
                                }
                                c = 0;
                                c2 = 1;
                                if (pageBlock == pageBlock2) {
                                    Rect rect32 = vm9Var.b;
                                    iArr2[c] = rect32.left;
                                    iArr2[c2] = vm9Var.U + rect32.top;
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
                            iArr[c] = bd2Var.getTextX() + iArr2[c] + iArr[c];
                            iArr[c2] = bd2Var.getTextY() + iArr2[c2] + iArr[c2];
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
                        pf8 pf8Var = new pf8();
                        pf8Var.b = iArr[c];
                        pf8Var.c = iArr[c2];
                        pf8Var.d = zv1Var.A0;
                        pf8Var.a = imageReceiver;
                        pf8Var.e = imageReceiver.p();
                        pf8Var.h = imageReceiver.z();
                        pf8Var.j = (int) ((zv1Var.Q9 - zv1Var.S9) - hm.L(4.0f));
                        pf8Var.i = (int) (zv1Var.u7(i4c.c) + zv1Var.w.d() + hm.L(9.0f) + zv1Var.Za + zv1Var.rd);
                        return pf8Var;
                    }
                }
                return null;
            }
            return null;
        }
        return null;
    }
}
