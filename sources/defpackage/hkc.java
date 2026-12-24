package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.HashMap;
public final class hkc extends View {
    public final HashMap a;
    public final ikc b;

    public hkc(ikc ikcVar, Activity activity) {
        super(activity);
        this.b = ikcVar;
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
        qkc qkcVar = this.b.d;
        int size = View.MeasureSpec.getSize(i);
        int M2 = cn.M(64.0f);
        int i6 = 0;
        int i7 = 0;
        for (int i8 = 0; i8 < qkcVar.b.size(); i8++) {
            if (qkcVar.b.get(i8) != null && ((jkc) qkcVar.b.get(i8)).c != null) {
                String str = ((jkc) qkcVar.b.get(i8)).c.title;
                HashMap hashMap = this.a;
                Boolean bool = (Boolean) hashMap.get(str);
                if (bool == null) {
                    int i9 = 50;
                    if (!xo6.a0) {
                        if (qkcVar.isInPreviewMode()) {
                            i5 = 11;
                        } else {
                            i5 = 50;
                        }
                        f = i5 + 4;
                    } else {
                        f = 18.0f;
                    }
                    int M3 = size - cn.M(f);
                    if (!xo6.a0) {
                        M = cn.M(22.0f);
                    } else {
                        if (qkcVar.isInPreviewMode()) {
                            i9 = 11;
                        }
                        M = cn.M(i9 + 13);
                    }
                    if (l8c.y0[0].measureText(str) <= (M3 - M) - ((int) Math.ceil(l8c.F0.measureText("00:00")))) {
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
                int M4 = cn.M(i4 + 64);
                if (((jkc) qkcVar.b.get(i8)).c.id == 1) {
                    M2 = M4;
                }
                if (((jkc) qkcVar.b.get(i8)).c.hidden) {
                    i6++;
                }
                i7 += M4;
            }
        }
        if (i6 > 0) {
            i3 = (((qkcVar.R.getMeasuredHeight() - qkcVar.R.getPaddingTop()) - qkcVar.R.getPaddingBottom()) - i7) + M2;
        } else {
            i3 = 0;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, i3), 1073741824));
    }
}
