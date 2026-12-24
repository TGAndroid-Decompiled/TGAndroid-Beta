package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.HashMap;
public final class jcc extends View {
    public final HashMap a;
    public final kcc b;

    public jcc(kcc kccVar, Activity activity) {
        super(activity);
        this.b = kccVar;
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
        scc sccVar = this.b.d;
        int size = View.MeasureSpec.getSize(i);
        int M2 = bm.M(64.0f);
        int i6 = 0;
        int i7 = 0;
        for (int i8 = 0; i8 < sccVar.b.size(); i8++) {
            if (sccVar.b.get(i8) != null && ((lcc) sccVar.b.get(i8)).c != null) {
                String str = ((lcc) sccVar.b.get(i8)).c.title;
                HashMap hashMap = this.a;
                Boolean bool = (Boolean) hashMap.get(str);
                if (bool == null) {
                    int i9 = 50;
                    if (!wi6.a0) {
                        if (sccVar.isInPreviewMode()) {
                            i5 = 11;
                        } else {
                            i5 = 50;
                        }
                        f = i5 + 4;
                    } else {
                        f = 18.0f;
                    }
                    int M3 = size - bm.M(f);
                    if (!wi6.a0) {
                        M = bm.M(22.0f);
                    } else {
                        if (sccVar.isInPreviewMode()) {
                            i9 = 11;
                        }
                        M = bm.M(i9 + 13);
                    }
                    if (p0c.y0[0].measureText(str) <= (M3 - M) - ((int) Math.ceil(p0c.F0.measureText("00:00")))) {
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
                int M4 = bm.M(i4 + 64);
                if (((lcc) sccVar.b.get(i8)).c.id == 1) {
                    M2 = M4;
                }
                if (((lcc) sccVar.b.get(i8)).c.hidden) {
                    i6++;
                }
                i7 += M4;
            }
        }
        if (i6 > 0) {
            i3 = (((sccVar.O.getMeasuredHeight() - sccVar.O.getPaddingTop()) - sccVar.O.getPaddingBottom()) - i7) + M2;
        } else {
            i3 = 0;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, i3), 1073741824));
    }
}
