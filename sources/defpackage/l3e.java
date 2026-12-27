package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.HashMap;
public final class l3e extends View {
    public final HashMap a;
    public final m3e b;

    public l3e(m3e m3eVar, Activity activity) {
        super(activity);
        this.b = m3eVar;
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
        u3e u3eVar = this.b.d;
        int size = View.MeasureSpec.getSize(i);
        int M2 = an.M(64.0f);
        int i6 = 0;
        int i7 = 0;
        for (int i8 = 0; i8 < u3eVar.b.size(); i8++) {
            if (u3eVar.b.get(i8) != null && ((n3e) u3eVar.b.get(i8)).c != null) {
                String str = ((n3e) u3eVar.b.get(i8)).c.title;
                HashMap hashMap = this.a;
                Boolean bool = (Boolean) hashMap.get(str);
                if (bool == null) {
                    int i9 = 50;
                    if (!qo6.a0) {
                        if (u3eVar.isInPreviewMode()) {
                            i5 = 11;
                        } else {
                            i5 = 50;
                        }
                        f = i5 + 4;
                    } else {
                        f = 18.0f;
                    }
                    int M3 = size - an.M(f);
                    if (!qo6.a0) {
                        M = an.M(22.0f);
                    } else {
                        if (u3eVar.isInPreviewMode()) {
                            i9 = 11;
                        }
                        M = an.M(i9 + 13);
                    }
                    if (ord.y0[0].measureText(str) <= (M3 - M) - ((int) Math.ceil(ord.F0.measureText("00:00")))) {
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
                int M4 = an.M(i4 + 64);
                if (((n3e) u3eVar.b.get(i8)).c.id == 1) {
                    M2 = M4;
                }
                if (((n3e) u3eVar.b.get(i8)).c.hidden) {
                    i6++;
                }
                i7 += M4;
            }
        }
        if (i6 > 0) {
            i3 = (((u3eVar.R.getMeasuredHeight() - u3eVar.R.getPaddingTop()) - u3eVar.R.getPaddingBottom()) - i7) + M2;
        } else {
            i3 = 0;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, i3), 1073741824));
    }
}
