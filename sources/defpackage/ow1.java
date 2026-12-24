package defpackage;

import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class ow1 extends wt8 {
    public final ArrayList a;
    public final int[] b = new int[2];
    public final yx1 c;

    public ow1(yx1 yx1Var, ArrayList arrayList) {
        this.c = yx1Var;
        this.a = arrayList;
    }

    @Override
    public final du8 M(fi7 fi7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        char c;
        char c2;
        ImageReceiver imageReceiver;
        eg2 eg2Var;
        fi7 messageObject;
        t2a t2aVar;
        TL_iv.PageBlock pageBlock;
        ImageReceiver imageReceiver2;
        ow1 ow1Var = this;
        yx1 yx1Var = ow1Var.c;
        if (yx1Var.E0 != null && i >= 0) {
            ArrayList arrayList = ow1Var.a;
            if (i < arrayList.size()) {
                TL_iv.PageBlock pageBlock2 = (TL_iv.PageBlock) arrayList.get(i);
                int childCount = yx1Var.E0.getChildCount();
                int i2 = 0;
                while (i2 < childCount) {
                    View childAt = yx1Var.E0.getChildAt(i2);
                    boolean z3 = childAt instanceof eg2;
                    int[] iArr = ow1Var.b;
                    if (z3 && (messageObject = (eg2Var = (eg2) childAt).getMessageObject()) != null && (t2aVar = messageObject.z2) != null) {
                        int[] iArr2 = new int[2];
                        ArrayList arrayList2 = t2aVar.g;
                        int i3 = 0;
                        while (true) {
                            if (i3 < arrayList2.size()) {
                                p1a p1aVar = (p1a) arrayList2.get(i3);
                                if (p1aVar instanceof c2a) {
                                    c2a c2aVar = (c2a) p1aVar;
                                    pageBlock = c2aVar.w0;
                                    imageReceiver2 = c2aVar.d0;
                                } else if (p1aVar instanceof o2a) {
                                    o2a o2aVar = (o2a) p1aVar;
                                    TL_iv.pageBlockVideo pageblockvideo = o2aVar.w0;
                                    imageReceiver2 = o2aVar.d0;
                                    pageBlock = pageblockvideo;
                                } else if (p1aVar instanceof u1a) {
                                    ArrayList arrayList3 = ((u1a) p1aVar).d0;
                                    int size = arrayList3.size();
                                    c = 0;
                                    int i4 = 0;
                                    while (i4 < size) {
                                        Object obj = arrayList3.get(i4);
                                        i4++;
                                        c2 = 1;
                                        j1a j1aVar = (j1a) obj;
                                        if (j1aVar.b == pageBlock2) {
                                            Rect rect = p1aVar.b;
                                            iArr2[0] = rect.left;
                                            iArr2[1] = p1aVar.Z + rect.top;
                                            imageReceiver = j1aVar.c;
                                            break;
                                        }
                                    }
                                    continue;
                                    i3++;
                                } else {
                                    c = 0;
                                    c2 = 1;
                                    if (p1aVar instanceof g2a) {
                                        g2a g2aVar = (g2a) p1aVar;
                                        ArrayList arrayList4 = g2aVar.d0;
                                        int i5 = g2aVar.g0;
                                        if (i5 >= 0 && i5 < arrayList4.size() && ((j1a) arrayList4.get(i5)).b == pageBlock2) {
                                            Rect rect2 = p1aVar.b;
                                            iArr2[0] = rect2.left;
                                            iArr2[1] = p1aVar.Z + rect2.top;
                                            imageReceiver = ((j1a) arrayList4.get(i5)).c;
                                            break;
                                        }
                                        i3++;
                                    } else {
                                        pageBlock = null;
                                        imageReceiver2 = null;
                                        if (pageBlock == pageBlock2 && imageReceiver2 != null) {
                                            Rect rect3 = p1aVar.b;
                                            iArr2[c] = rect3.left;
                                            iArr2[c2] = p1aVar.Z + rect3.top;
                                            imageReceiver = imageReceiver2;
                                            break;
                                        }
                                        i3++;
                                    }
                                }
                                c = 0;
                                c2 = 1;
                                if (pageBlock == pageBlock2) {
                                    Rect rect32 = p1aVar.b;
                                    iArr2[c] = rect32.left;
                                    iArr2[c2] = p1aVar.Z + rect32.top;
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
                            iArr[c] = eg2Var.getTextX() + iArr2[c] + iArr[c];
                            iArr[c2] = eg2Var.getTextY() + iArr2[c2] + iArr[c2];
                        }
                    } else {
                        c = 0;
                        c2 = 1;
                        imageReceiver = null;
                    }
                    if (imageReceiver == null) {
                        i2++;
                        ow1Var = this;
                    } else {
                        du8 du8Var = new du8();
                        du8Var.b = iArr[c];
                        du8Var.c = iArr[c2];
                        du8Var.d = yx1Var.E0;
                        du8Var.a = imageReceiver;
                        du8Var.e = imageReceiver.o();
                        du8Var.h = imageReceiver.y();
                        du8Var.j = (int) ((yx1Var.X9 - yx1Var.Z9) - cn.M(4.0f));
                        du8Var.i = (int) (yx1Var.z7(emc.c) + yx1Var.w.d() + cn.M(9.0f) + yx1Var.jb + yx1Var.Id);
                        return du8Var;
                    }
                }
                return null;
            }
            return null;
        }
        return null;
    }
}
