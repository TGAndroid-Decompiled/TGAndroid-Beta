package defpackage;

import android.view.View;
import android.widget.LinearLayout;
public final class hg implements View.OnClickListener {
    public final byte a = 0;
    public final int[] b;
    public final LinearLayout c;

    public hg(LinearLayout linearLayout, int[] iArr) {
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
                    mb9 mb9Var = (mb9) linearLayout.getChildAt(i);
                    if (mb9Var == view) {
                        z = true;
                    } else {
                        z = false;
                    }
                    mb9Var.c.a(z, true);
                }
                iArr[0] = evb.f[((Integer) view.getTag()).intValue()];
                return;
            default:
                iArr[0] = ((Integer) view.getTag()).intValue();
                int childCount2 = linearLayout.getChildCount();
                for (int i2 = 0; i2 < childCount2; i2++) {
                    View childAt = linearLayout.getChildAt(i2);
                    if (childAt instanceof mb9) {
                        mb9 mb9Var2 = (mb9) childAt;
                        if (childAt == view) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        mb9Var2.c.a(z2, true);
                    }
                }
                return;
        }
    }

    public hg(int[] iArr, LinearLayout linearLayout) {
        this.b = iArr;
        this.c = linearLayout;
    }
}
