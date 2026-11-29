package defpackage;

import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.Spannable;
import android.text.style.ClickableSpan;
import android.view.accessibility.AccessibilityNodeProvider;
import java.util.ArrayList;
public final class jc2 extends AccessibilityNodeProvider {
    public final bd2 a;
    private Path b = new Path();
    public final RectF c = new RectF();
    public final Rect d = new Rect();

    public jc2(bd2 bd2Var) {
        this.a = bd2Var;
    }

    public final ClickableSpan a(int i, boolean z) {
        if (i != 5000) {
            bd2 bd2Var = this.a;
            if (z) {
                int i2 = i - 3000;
                CharSequence charSequence = bd2Var.Q5.z;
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
            CharSequence charSequence2 = bd2Var.Q5.v;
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

    public final vm9 b(int[] iArr, int i) {
        zn9 zn9Var;
        int i2;
        s67 s67Var = this.a.Q5;
        if (s67Var != null && (zn9Var = s67Var.y2) != null) {
            ArrayList arrayList = zn9Var.g;
            int i3 = i - 6000;
            if (i3 >= 0) {
                int i4 = 0;
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    vm9 vm9Var = (vm9) arrayList.get(i5);
                    if (vm9Var.R()) {
                        if (vm9Var.r == null) {
                            i2 = 0;
                        } else {
                            i2 = 1;
                        }
                        int B = vm9Var.B() + i2 + i4;
                        if (i3 < B) {
                            iArr[0] = i3 - i4;
                            return vm9Var;
                        }
                        i4 = B;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jc2.createAccessibilityNodeInfo(int):android.view.accessibility.AccessibilityNodeInfo");
    }

    @Override
    public final boolean performAction(int r10, int r11, android.os.Bundle r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jc2.performAction(int, int, android.os.Bundle):boolean");
    }
}
