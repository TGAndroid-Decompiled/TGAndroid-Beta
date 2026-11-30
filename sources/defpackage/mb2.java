package defpackage;

import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.Spannable;
import android.text.style.ClickableSpan;
import android.view.accessibility.AccessibilityNodeProvider;
import java.util.ArrayList;
public final class mb2 extends AccessibilityNodeProvider {
    public final ec2 a;
    private Path b = new Path();
    public final RectF c = new RectF();
    public final Rect d = new Rect();

    public mb2(ec2 ec2Var) {
        this.a = ec2Var;
    }

    public final ClickableSpan a(int i, boolean z) {
        if (i != 5000) {
            ec2 ec2Var = this.a;
            if (z) {
                int i2 = i - 3000;
                CharSequence charSequence = ec2Var.Q5.z;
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
            CharSequence charSequence2 = ec2Var.Q5.v;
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

    public final lm9 b(int[] iArr, int i) {
        pn9 pn9Var;
        int i2;
        y57 y57Var = this.a.Q5;
        if (y57Var != null && (pn9Var = y57Var.y2) != null) {
            ArrayList arrayList = pn9Var.g;
            int i3 = i - 6000;
            if (i3 >= 0) {
                int i4 = 0;
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    lm9 lm9Var = (lm9) arrayList.get(i5);
                    if (lm9Var.R()) {
                        if (lm9Var.r == null) {
                            i2 = 0;
                        } else {
                            i2 = 1;
                        }
                        int A = lm9Var.A() + i2 + i4;
                        if (i3 < A) {
                            iArr[0] = i3 - i4;
                            return lm9Var;
                        }
                        i4 = A;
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
