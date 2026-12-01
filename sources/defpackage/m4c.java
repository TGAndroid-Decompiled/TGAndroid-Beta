package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.HashMap;
public final class m4c extends View {
    public final HashMap a;
    public final n4c b;

    public m4c(n4c n4cVar, Activity activity) {
        super(activity);
        this.b = n4cVar;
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
        w4c w4cVar = this.b.d;
        int size = View.MeasureSpec.getSize(i);
        int M2 = gl.M(64.0f);
        int i6 = 0;
        int i7 = 0;
        for (int i8 = 0; i8 < w4cVar.b.size(); i8++) {
            if (w4cVar.b.get(i8) != null && ((o4c) w4cVar.b.get(i8)).c != null) {
                String str = ((o4c) w4cVar.b.get(i8)).c.title;
                HashMap hashMap = this.a;
                Boolean bool = (Boolean) hashMap.get(str);
                if (bool == null) {
                    int i9 = 50;
                    if (!ve6.a0) {
                        if (w4cVar.isInPreviewMode()) {
                            i5 = 11;
                        } else {
                            i5 = 50;
                        }
                        f = i5 + 4;
                    } else {
                        f = 18.0f;
                    }
                    int M3 = size - gl.M(f);
                    if (!ve6.a0) {
                        M = gl.M(22.0f);
                    } else {
                        if (w4cVar.isInPreviewMode()) {
                            i9 = 11;
                        }
                        M = gl.M(i9 + 13);
                    }
                    if (ctb.A0[0].measureText(str) <= (M3 - M) - ((int) Math.ceil(ctb.H0.measureText("00:00")))) {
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
                int M4 = gl.M(i4 + 64);
                if (((o4c) w4cVar.b.get(i8)).c.id == 1) {
                    M2 = M4;
                }
                if (((o4c) w4cVar.b.get(i8)).c.hidden) {
                    i6++;
                }
                i7 += M4;
            }
        }
        if (i6 > 0) {
            i3 = (((w4cVar.O.getMeasuredHeight() - w4cVar.O.getPaddingTop()) - w4cVar.O.getPaddingBottom()) - i7) + M2;
        } else {
            i3 = 0;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, i3), 1073741824));
    }
}
