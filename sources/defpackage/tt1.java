package defpackage;

import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class tt1 extends ye8 {
    public final ArrayList a;
    public final int[] b = new int[2];
    public final cv1 c;

    public tt1(cv1 cv1Var, ArrayList arrayList) {
        this.c = cv1Var;
        this.a = arrayList;
    }

    @Override
    public final ff8 M(y57 y57Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        char c;
        char c2;
        ImageReceiver imageReceiver;
        ec2 ec2Var;
        y57 messageObject;
        pn9 pn9Var;
        TL_iv.PageBlock pageBlock;
        ImageReceiver imageReceiver2;
        tt1 tt1Var = this;
        cv1 cv1Var = tt1Var.c;
        if (cv1Var.A0 != null && i >= 0) {
            ArrayList arrayList = tt1Var.a;
            if (i < arrayList.size()) {
                TL_iv.PageBlock pageBlock2 = (TL_iv.PageBlock) arrayList.get(i);
                int childCount = cv1Var.A0.getChildCount();
                int i2 = 0;
                while (i2 < childCount) {
                    View childAt = cv1Var.A0.getChildAt(i2);
                    boolean z3 = childAt instanceof ec2;
                    int[] iArr = tt1Var.b;
                    if (z3 && (messageObject = (ec2Var = (ec2) childAt).getMessageObject()) != null && (pn9Var = messageObject.y2) != null) {
                        int[] iArr2 = new int[2];
                        ArrayList arrayList2 = pn9Var.g;
                        int i3 = 0;
                        while (true) {
                            if (i3 < arrayList2.size()) {
                                lm9 lm9Var = (lm9) arrayList2.get(i3);
                                if (lm9Var instanceof ym9) {
                                    ym9 ym9Var = (ym9) lm9Var;
                                    pageBlock = ym9Var.r0;
                                    imageReceiver2 = ym9Var.Y;
                                } else if (lm9Var instanceof kn9) {
                                    kn9 kn9Var = (kn9) lm9Var;
                                    TL_iv.pageBlockVideo pageblockvideo = kn9Var.r0;
                                    imageReceiver2 = kn9Var.Y;
                                    pageBlock = pageblockvideo;
                                } else if (lm9Var instanceof qm9) {
                                    ArrayList arrayList3 = ((qm9) lm9Var).Y;
                                    int size = arrayList3.size();
                                    c = 0;
                                    int i4 = 0;
                                    while (i4 < size) {
                                        Object obj = arrayList3.get(i4);
                                        i4++;
                                        c2 = 1;
                                        fm9 fm9Var = (fm9) obj;
                                        if (fm9Var.b == pageBlock2) {
                                            Rect rect = lm9Var.b;
                                            iArr2[0] = rect.left;
                                            iArr2[1] = lm9Var.U + rect.top;
                                            imageReceiver = fm9Var.c;
                                            break;
                                        }
                                    }
                                    continue;
                                    i3++;
                                } else {
                                    c = 0;
                                    c2 = 1;
                                    if (lm9Var instanceof cn9) {
                                        cn9 cn9Var = (cn9) lm9Var;
                                        ArrayList arrayList4 = cn9Var.Y;
                                        int i5 = cn9Var.b0;
                                        if (i5 >= 0 && i5 < arrayList4.size() && ((fm9) arrayList4.get(i5)).b == pageBlock2) {
                                            Rect rect2 = lm9Var.b;
                                            iArr2[0] = rect2.left;
                                            iArr2[1] = lm9Var.U + rect2.top;
                                            imageReceiver = ((fm9) arrayList4.get(i5)).c;
                                            break;
                                        }
                                        i3++;
                                    } else {
                                        pageBlock = null;
                                        imageReceiver2 = null;
                                        if (pageBlock == pageBlock2 && imageReceiver2 != null) {
                                            Rect rect3 = lm9Var.b;
                                            iArr2[c] = rect3.left;
                                            iArr2[c2] = lm9Var.U + rect3.top;
                                            imageReceiver = imageReceiver2;
                                            break;
                                        }
                                        i3++;
                                    }
                                }
                                c = 0;
                                c2 = 1;
                                if (pageBlock == pageBlock2) {
                                    Rect rect32 = lm9Var.b;
                                    iArr2[c] = rect32.left;
                                    iArr2[c2] = lm9Var.U + rect32.top;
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
                            iArr[c] = ec2Var.getTextX() + iArr2[c] + iArr[c];
                            iArr[c2] = ec2Var.getTextY() + iArr2[c2] + iArr[c2];
                        }
                    } else {
                        c = 0;
                        c2 = 1;
                        imageReceiver = null;
                    }
                    if (imageReceiver == null) {
                        i2++;
                        tt1Var = this;
                    } else {
                        ff8 ff8Var = new ff8();
                        ff8Var.b = iArr[c];
                        ff8Var.c = iArr[c2];
                        ff8Var.d = cv1Var.A0;
                        ff8Var.a = imageReceiver;
                        ff8Var.e = imageReceiver.p();
                        ff8Var.h = imageReceiver.z();
                        ff8Var.j = (int) ((cv1Var.Q9 - cv1Var.S9) - gl.M(4.0f));
                        ff8Var.i = (int) (cv1Var.t7(y3c.c) + cv1Var.w.d() + gl.M(9.0f) + cv1Var.Za + cv1Var.pd);
                        return ff8Var;
                    }
                }
                return null;
            }
            return null;
        }
        return null;
    }
}
