package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.HashMap;
public final class g3c extends View {
    public final HashMap a;
    public final h3c b;

    public g3c(h3c h3cVar, Activity activity) {
        super(activity);
        this.b = h3cVar;
        this.a = new HashMap();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        float f;
        int M;
        boolean z;
        int i5;
        r3c r3cVar = this.b.d;
        int size = View.MeasureSpec.getSize(i);
        int M2 = hl.M(64.0f);
        int i6 = 0;
        int i7 = 0;
        for (int i8 = 0; i8 < r3cVar.b.size(); i8++) {
            if (r3cVar.b.get(i8) != null && ((i3c) r3cVar.b.get(i8)).c != null) {
                String str = ((i3c) r3cVar.b.get(i8)).c.title;
                HashMap hashMap = this.a;
                Boolean bool = (Boolean) hashMap.get(str);
                if (bool == null) {
                    int i9 = 50;
                    if (!xd6.a0) {
                        if (r3cVar.isInPreviewMode()) {
                            i5 = 11;
                        } else {
                            i5 = 50;
                        }
                        f = i5 + 4;
                    } else {
                        f = 18.0f;
                    }
                    int M3 = size - hl.M(f);
                    if (!xd6.a0) {
                        M = hl.M(22.0f);
                    } else {
                        if (r3cVar.isInPreviewMode()) {
                            i9 = 11;
                        }
                        M = hl.M(i9 + 13);
                    }
                    if (xrb.A0[0].measureText(str) <= (M3 - M) - ((int) Math.ceil(xrb.H0.measureText("00:00")))) {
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
                int M4 = hl.M(i4 + 64);
                if (((i3c) r3cVar.b.get(i8)).c.id == 1) {
                    M2 = M4;
                }
                if (((i3c) r3cVar.b.get(i8)).c.hidden) {
                    i6++;
                }
                i7 += M4;
            }
        }
        if (i6 > 0) {
            i3 = (((r3cVar.O.getMeasuredHeight() - r3cVar.O.getPaddingTop()) - r3cVar.O.getPaddingBottom()) - i7) + M2;
        } else {
            i3 = 0;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, i3), 1073741824));
    }
}
