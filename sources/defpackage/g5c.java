package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.HashMap;
public final class g5c extends View {
    public final HashMap a;
    public final h5c b;

    public g5c(h5c h5cVar, Activity activity) {
        super(activity);
        this.b = h5cVar;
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
        q5c q5cVar = this.b.d;
        int size = View.MeasureSpec.getSize(i);
        int M2 = ol.M(64.0f);
        int i6 = 0;
        int i7 = 0;
        for (int i8 = 0; i8 < q5cVar.b.size(); i8++) {
            if (q5cVar.b.get(i8) != null && ((i5c) q5cVar.b.get(i8)).c != null) {
                String str = ((i5c) q5cVar.b.get(i8)).c.title;
                HashMap hashMap = this.a;
                Boolean bool = (Boolean) hashMap.get(str);
                if (bool == null) {
                    int i9 = 50;
                    if (!of6.a0) {
                        if (q5cVar.isInPreviewMode()) {
                            i5 = 11;
                        } else {
                            i5 = 50;
                        }
                        f = i5 + 4;
                    } else {
                        f = 18.0f;
                    }
                    int M3 = size - ol.M(f);
                    if (!of6.a0) {
                        M = ol.M(22.0f);
                    } else {
                        if (q5cVar.isInPreviewMode()) {
                            i9 = 11;
                        }
                        M = ol.M(i9 + 13);
                    }
                    if (wtb.A0[0].measureText(str) <= (M3 - M) - ((int) Math.ceil(wtb.H0.measureText("00:00")))) {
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
                if (((i5c) q5cVar.b.get(i8)).c.id == 1) {
                    M2 = M4;
                }
                if (((i5c) q5cVar.b.get(i8)).c.hidden) {
                    i6++;
                }
                i7 += M4;
            }
        }
        if (i6 > 0) {
            i3 = (((q5cVar.O.getMeasuredHeight() - q5cVar.O.getPaddingTop()) - q5cVar.O.getPaddingBottom()) - i7) + M2;
        } else {
            i3 = 0;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, i3), 1073741824));
    }
}
