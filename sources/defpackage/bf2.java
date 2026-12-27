package defpackage;

import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.Spannable;
import android.text.style.ClickableSpan;
import android.view.accessibility.AccessibilityNodeProvider;
import java.util.ArrayList;
public final class bf2 extends AccessibilityNodeProvider {
    public final wf2 a;
    private Path b = new Path();
    public final RectF c = new RectF();
    public final Rect d = new Rect();

    public bf2(wf2 wf2Var) {
        this.a = wf2Var;
    }

    public final ClickableSpan a(int i, boolean z) {
        if (i != 5000) {
            wf2 wf2Var = this.a;
            if (z) {
                int i2 = i - 3000;
                CharSequence charSequence = wf2Var.W5.z;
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
            CharSequence charSequence2 = wf2Var.W5.v;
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

    public final i1a b(int[] iArr, int i) {
        m2a m2aVar;
        int i2;
        vh7 vh7Var = this.a.W5;
        if (vh7Var != null && (m2aVar = vh7Var.z2) != null) {
            ArrayList arrayList = m2aVar.g;
            int i3 = i - 6000;
            if (i3 >= 0) {
                int i4 = 0;
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    i1a i1aVar = (i1a) arrayList.get(i5);
                    if (i1aVar.T()) {
                        if (i1aVar.r == null) {
                            i2 = 0;
                        } else {
                            i2 = 1;
                        }
                        int C = i1aVar.C() + i2 + i4;
                        if (i3 < C) {
                            iArr[0] = i3 - i4;
                            return i1aVar;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bf2.createAccessibilityNodeInfo(int):android.view.accessibility.AccessibilityNodeInfo");
    }

    @Override
    public final boolean performAction(int r10, int r11, android.os.Bundle r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bf2.performAction(int, int, android.os.Bundle):boolean");
    }
}
