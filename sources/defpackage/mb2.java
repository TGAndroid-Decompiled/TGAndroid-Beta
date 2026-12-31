package defpackage;

import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.Spannable;
import android.text.style.ClickableSpan;
import android.view.accessibility.AccessibilityNodeProvider;
import java.util.ArrayList;
public final class mb2 extends AccessibilityNodeProvider {
    public final hc2 a;
    private Path b = new Path();
    public final RectF c = new RectF();
    public final Rect d = new Rect();

    public mb2(hc2 hc2Var) {
        this.a = hc2Var;
    }

    public final ClickableSpan a(int i, boolean z) {
        if (i != 5000) {
            hc2 hc2Var = this.a;
            if (z) {
                int i2 = i - 3000;
                CharSequence charSequence = hc2Var.W5.z;
                if ((charSequence instanceof Spannable) && i2 >= 0) {
                    Spannable spannable = (Spannable) charSequence;
                    ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannable.getSpans(0, spannable.length(), ClickableSpan.class);
                    if (clickableSpanArr.length > i2) {
                        return clickableSpanArr[i2];
                    }
                    return null;
                }
                return null;
            }
            int i3 = i - 2000;
            CharSequence charSequence2 = hc2Var.W5.v;
            if ((charSequence2 instanceof Spannable) && i3 >= 0) {
                Spannable spannable2 = (Spannable) charSequence2;
                ClickableSpan[] clickableSpanArr2 = (ClickableSpan[]) spannable2.getSpans(0, spannable2.length(), ClickableSpan.class);
                if (clickableSpanArr2.length > i3) {
                    return clickableSpanArr2[i3];
                }
                return null;
            }
            return null;
        }
        return null;
    }

    public final bo9 b(int[] iArr, int i) {
        fp9 fp9Var;
        int i2;
        z77 z77Var = this.a.W5;
        if (z77Var != null && (fp9Var = z77Var.z2) != null) {
            ArrayList arrayList = fp9Var.g;
            int i3 = i - 6000;
            if (i3 >= 0) {
                int i4 = 0;
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    bo9 bo9Var = (bo9) arrayList.get(i5);
                    if (bo9Var.T()) {
                        if (bo9Var.r == null) {
                            i2 = 0;
                        } else {
                            i2 = 1;
                        }
                        int C = bo9Var.C() + i2 + i4;
                        if (i3 < C) {
                            iArr[0] = i3 - i4;
                            return bo9Var;
                        }
                        i4 = C;
                    }
                }
                return null;
            }
            return null;
        }
        return null;
    }

    @Override
    public final android.view.accessibility.AccessibilityNodeInfo createAccessibilityNodeInfo(int r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mb2.createAccessibilityNodeInfo(int):android.view.accessibility.AccessibilityNodeInfo");
    }

    @Override
    public final boolean performAction(int r10, int r11, android.os.Bundle r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mb2.performAction(int, int, android.os.Bundle):boolean");
    }
}
