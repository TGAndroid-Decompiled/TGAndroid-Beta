package defpackage;

import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class tu1 extends bi8 {
    public final ArrayList a;
    public final int[] b = new int[2];
    public final cw1 c;

    public tu1(cw1 cw1Var, ArrayList arrayList) {
        this.c = cw1Var;
        this.a = arrayList;
    }

    @Override
    public final ii8 M(u87 u87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        char c;
        char c2;
        ImageReceiver imageReceiver;
        md2 md2Var;
        u87 messageObject;
        rq9 rq9Var;
        TL_iv.PageBlock pageBlock;
        ImageReceiver imageReceiver2;
        tu1 tu1Var = this;
        cw1 cw1Var = tu1Var.c;
        if (cw1Var.A0 != null && i >= 0) {
            ArrayList arrayList = tu1Var.a;
            if (i < arrayList.size()) {
                TL_iv.PageBlock pageBlock2 = (TL_iv.PageBlock) arrayList.get(i);
                int childCount = cw1Var.A0.getChildCount();
                int i2 = 0;
                while (i2 < childCount) {
                    View childAt = cw1Var.A0.getChildAt(i2);
                    boolean z3 = childAt instanceof md2;
                    int[] iArr = tu1Var.b;
                    if (z3 && (messageObject = (md2Var = (md2) childAt).getMessageObject()) != null && (rq9Var = messageObject.y2) != null) {
                        int[] iArr2 = new int[2];
                        ArrayList arrayList2 = rq9Var.g;
                        int i3 = 0;
                        while (true) {
                            if (i3 < arrayList2.size()) {
                                np9 np9Var = (np9) arrayList2.get(i3);
                                if (np9Var instanceof aq9) {
                                    aq9 aq9Var = (aq9) np9Var;
                                    pageBlock = aq9Var.t0;
                                    imageReceiver2 = aq9Var.a0;
                                } else if (np9Var instanceof mq9) {
                                    mq9 mq9Var = (mq9) np9Var;
                                    TL_iv.pageBlockVideo pageblockvideo = mq9Var.t0;
                                    imageReceiver2 = mq9Var.a0;
                                    pageBlock = pageblockvideo;
                                } else if (np9Var instanceof sp9) {
                                    ArrayList arrayList3 = ((sp9) np9Var).a0;
                                    int size = arrayList3.size();
                                    c = 0;
                                    int i4 = 0;
                                    while (i4 < size) {
                                        Object obj = arrayList3.get(i4);
                                        i4++;
                                        c2 = 1;
                                        hp9 hp9Var = (hp9) obj;
                                        if (hp9Var.b == pageBlock2) {
                                            Rect rect = np9Var.b;
                                            iArr2[0] = rect.left;
                                            iArr2[1] = np9Var.W + rect.top;
                                            imageReceiver = hp9Var.c;
                                            break;
                                        }
                                    }
                                    continue;
                                    i3++;
                                } else {
                                    c = 0;
                                    c2 = 1;
                                    if (np9Var instanceof eq9) {
                                        eq9 eq9Var = (eq9) np9Var;
                                        ArrayList arrayList4 = eq9Var.a0;
                                        int i5 = eq9Var.d0;
                                        if (i5 >= 0 && i5 < arrayList4.size() && ((hp9) arrayList4.get(i5)).b == pageBlock2) {
                                            Rect rect2 = np9Var.b;
                                            iArr2[0] = rect2.left;
                                            iArr2[1] = np9Var.W + rect2.top;
                                            imageReceiver = ((hp9) arrayList4.get(i5)).c;
                                            break;
                                        }
                                        i3++;
                                    } else {
                                        pageBlock = null;
                                        imageReceiver2 = null;
                                        if (pageBlock == pageBlock2 && imageReceiver2 != null) {
                                            Rect rect3 = np9Var.b;
                                            iArr2[c] = rect3.left;
                                            iArr2[c2] = np9Var.W + rect3.top;
                                            imageReceiver = imageReceiver2;
                                            break;
                                        }
                                        i3++;
                                    }
                                }
                                c = 0;
                                c2 = 1;
                                if (pageBlock == pageBlock2) {
                                    Rect rect32 = np9Var.b;
                                    iArr2[c] = rect32.left;
                                    iArr2[c2] = np9Var.W + rect32.top;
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
                            iArr[c] = md2Var.getTextX() + iArr2[c] + iArr[c];
                            iArr[c2] = md2Var.getTextY() + iArr2[c2] + iArr[c2];
                        }
                    } else {
                        c = 0;
                        c2 = 1;
                        imageReceiver = null;
                    }
                    if (imageReceiver == null) {
                        i2++;
                        tu1Var = this;
                    } else {
                        ii8 ii8Var = new ii8();
                        ii8Var.b = iArr[c];
                        ii8Var.c = iArr[c2];
                        ii8Var.d = cw1Var.A0;
                        ii8Var.a = imageReceiver;
                        ii8Var.e = imageReceiver.p();
                        ii8Var.h = imageReceiver.z();
                        ii8Var.j = (int) ((cw1Var.R9 - cw1Var.T9) - pl.M(4.0f));
                        ii8Var.i = (int) (cw1Var.t7(f7c.c) + cw1Var.w.d() + pl.M(9.0f) + cw1Var.ab + cw1Var.sd);
                        return ii8Var;
                    }
                }
                return null;
            }
            return null;
        }
        return null;
    }
}
