package defpackage;

import android.view.View;
import android.widget.LinearLayout;
public final class ig implements View.OnClickListener {
    public final byte a = 0;
    public final int[] b;
    public final LinearLayout c;

    public ig(LinearLayout linearLayout, int[] iArr) {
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
                    ji9 ji9Var = (ji9) linearLayout.getChildAt(i);
                    if (ji9Var == view) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ji9Var.c.a(z, true);
                }
                iArr[0] = h3c.f[((Integer) view.getTag()).intValue()];
                return;
            default:
                iArr[0] = ((Integer) view.getTag()).intValue();
                int childCount2 = linearLayout.getChildCount();
                for (int i2 = 0; i2 < childCount2; i2++) {
                    View childAt = linearLayout.getChildAt(i2);
                    if (childAt instanceof ji9) {
                        ji9 ji9Var2 = (ji9) childAt;
                        if (childAt == view) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        ji9Var2.c.a(z2, true);
                    }
                }
                return;
        }
    }

    public ig(int[] iArr, LinearLayout linearLayout) {
        this.b = iArr;
        this.c = linearLayout;
    }
}
