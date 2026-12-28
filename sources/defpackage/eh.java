package defpackage;

import android.view.View;
import android.widget.LinearLayout;
public final class eh implements View.OnClickListener {
    public final byte a = 0;
    public final int[] b;
    public final LinearLayout c;

    public eh(LinearLayout linearLayout, int[] iArr) {
        this.c = linearLayout;
        this.b = iArr;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        boolean z2;
        byte b = this.a;
        LinearLayout linearLayout = this.c;
        int[] iArr = this.b;
        switch (b) {
            case 0:
                int childCount = linearLayout.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    xa9 xa9Var = (xa9) linearLayout.getChildAt(i);
                    if (xa9Var == view) {
                        z = true;
                    } else {
                        z = false;
                    }
                    xa9Var.c.a(z, true);
                }
                iArr[0] = zfe.f[((Integer) view.getTag()).intValue()];
                return;
            default:
                iArr[0] = ((Integer) view.getTag()).intValue();
                int childCount2 = linearLayout.getChildCount();
                for (int i2 = 0; i2 < childCount2; i2++) {
                    View childAt = linearLayout.getChildAt(i2);
                    if (childAt instanceof xa9) {
                        xa9 xa9Var2 = (xa9) childAt;
                        if (childAt == view) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        xa9Var2.c.a(z2, true);
                    }
                }
                return;
        }
    }

    public eh(int[] iArr, LinearLayout linearLayout) {
        this.b = iArr;
        this.c = linearLayout;
    }
}
