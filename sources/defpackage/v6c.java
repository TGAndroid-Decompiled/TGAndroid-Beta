package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.HashMap;
public final class v6c extends View {
    public final HashMap a;
    public final w6c b;

    public v6c(w6c w6cVar, Activity activity) {
        super(activity);
        this.b = w6cVar;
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
        f7c f7cVar = this.b.d;
        int size = View.MeasureSpec.getSize(i);
        int M2 = pl.M(64.0f);
        int i6 = 0;
        int i7 = 0;
        for (int i8 = 0; i8 < f7cVar.b.size(); i8++) {
            if (f7cVar.b.get(i8) != null && ((x6c) f7cVar.b.get(i8)).c != null) {
                String str = ((x6c) f7cVar.b.get(i8)).c.title;
                HashMap hashMap = this.a;
                Boolean bool = (Boolean) hashMap.get(str);
                if (bool == null) {
                    int i9 = 50;
                    if (!ag6.a0) {
                        if (f7cVar.isInPreviewMode()) {
                            i5 = 11;
                        } else {
                            i5 = 50;
                        }
                        f = i5 + 4;
                    } else {
                        f = 18.0f;
                    }
                    int M3 = size - pl.M(f);
                    if (!ag6.a0) {
                        M = pl.M(22.0f);
                    } else {
                        if (f7cVar.isInPreviewMode()) {
                            i9 = 11;
                        }
                        M = pl.M(i9 + 13);
                    }
                    if (lvb.A0[0].measureText(str) <= (M3 - M) - ((int) Math.ceil(lvb.H0.measureText("00:00")))) {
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
                int M4 = pl.M(i4 + 64);
                if (((x6c) f7cVar.b.get(i8)).c.id == 1) {
                    M2 = M4;
                }
                if (((x6c) f7cVar.b.get(i8)).c.hidden) {
                    i6++;
                }
                i7 += M4;
            }
        }
        if (i6 > 0) {
            i3 = (((f7cVar.O.getMeasuredHeight() - f7cVar.O.getPaddingTop()) - f7cVar.O.getPaddingBottom()) - i7) + M2;
        } else {
            i3 = 0;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, i3), 1073741824));
    }
}
