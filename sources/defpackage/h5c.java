package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.HashMap;
public final class h5c extends View {
    public final HashMap a;
    public final i5c b;

    public h5c(i5c i5cVar, Activity activity) {
        super(activity);
        this.b = i5cVar;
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
        r5c r5cVar = this.b.d;
        int size = View.MeasureSpec.getSize(i);
        int M2 = ol.M(64.0f);
        int i6 = 0;
        int i7 = 0;
        for (int i8 = 0; i8 < r5cVar.b.size(); i8++) {
            if (r5cVar.b.get(i8) != null && ((j5c) r5cVar.b.get(i8)).c != null) {
                String str = ((j5c) r5cVar.b.get(i8)).c.title;
                HashMap hashMap = this.a;
                Boolean bool = (Boolean) hashMap.get(str);
                if (bool == null) {
                    int i9 = 50;
                    if (!pf6.a0) {
                        if (r5cVar.isInPreviewMode()) {
                            i5 = 11;
                        } else {
                            i5 = 50;
                        }
                        f = i5 + 4;
                    } else {
                        f = 18.0f;
                    }
                    int M3 = size - ol.M(f);
                    if (!pf6.a0) {
                        M = ol.M(22.0f);
                    } else {
                        if (r5cVar.isInPreviewMode()) {
                            i9 = 11;
                        }
                        M = ol.M(i9 + 13);
                    }
                    if (xtb.A0[0].measureText(str) <= (M3 - M) - ((int) Math.ceil(xtb.H0.measureText("00:00")))) {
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
                int M4 = ol.M(i4 + 64);
                if (((j5c) r5cVar.b.get(i8)).c.id == 1) {
                    M2 = M4;
                }
                if (((j5c) r5cVar.b.get(i8)).c.hidden) {
                    i6++;
                }
                i7 += M4;
            }
        }
        if (i6 > 0) {
            i3 = (((r5cVar.O.getMeasuredHeight() - r5cVar.O.getPaddingTop()) - r5cVar.O.getPaddingBottom()) - i7) + M2;
        } else {
            i3 = 0;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, i3), 1073741824));
    }
}
