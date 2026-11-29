package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.HashMap;
public final class k2c extends View {
    public final HashMap a;
    public final l2c b;

    public k2c(l2c l2cVar, Activity activity) {
        super(activity);
        this.b = l2cVar;
        this.a = new HashMap();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        float f;
        int L;
        boolean z;
        int i5;
        u2c u2cVar = this.b.d;
        int size = View.MeasureSpec.getSize(i);
        int L2 = hm.L(64.0f);
        int i6 = 0;
        int i7 = 0;
        for (int i8 = 0; i8 < u2cVar.b.size(); i8++) {
            if (u2cVar.b.get(i8) != null && ((m2c) u2cVar.b.get(i8)).c != null) {
                String str = ((m2c) u2cVar.b.get(i8)).c.title;
                HashMap hashMap = this.a;
                Boolean bool = (Boolean) hashMap.get(str);
                if (bool == null) {
                    int i9 = 50;
                    if (!nd6.a0) {
                        if (u2cVar.isInPreviewMode()) {
                            i5 = 11;
                        } else {
                            i5 = 50;
                        }
                        f = i5 + 4;
                    } else {
                        f = 18.0f;
                    }
                    int L3 = size - hm.L(f);
                    if (!nd6.a0) {
                        L = hm.L(22.0f);
                    } else {
                        if (u2cVar.isInPreviewMode()) {
                            i9 = 11;
                        }
                        L = hm.L(i9 + 13);
                    }
                    if (brb.A0[0].measureText(str) <= (L3 - L) - ((int) Math.ceil(brb.H0.measureText("00:00")))) {
                        z = true;
                    } else {
                        z = false;
                    }
                    bool = Boolean.valueOf(z);
                    hashMap.put(str, bool);
                }
                if (!bool.booleanValue()) {
                    i4 = 20;
                } else {
                    i4 = 0;
                }
                int L4 = hm.L(i4 + 64);
                if (((m2c) u2cVar.b.get(i8)).c.id == 1) {
                    L2 = L4;
                }
                if (((m2c) u2cVar.b.get(i8)).c.hidden) {
                    i6++;
                }
                i7 += L4;
            }
        }
        if (i6 > 0) {
            i3 = (((u2cVar.O.getMeasuredHeight() - u2cVar.O.getPaddingTop()) - u2cVar.O.getPaddingBottom()) - i7) + L2;
        } else {
            i3 = 0;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, i3), 1073741824));
    }
}
