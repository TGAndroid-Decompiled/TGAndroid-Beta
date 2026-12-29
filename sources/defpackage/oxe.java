package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.HashMap;
public final class oxe extends View {
    public final HashMap a;
    public final pxe b;

    public oxe(pxe pxeVar, Activity activity) {
        super(activity);
        this.b = pxeVar;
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
        xxe xxeVar = this.b.d;
        int size = View.MeasureSpec.getSize(i);
        int M2 = nm.M(64.0f);
        int i6 = 0;
        int i7 = 0;
        for (int i8 = 0; i8 < xxeVar.b.size(); i8++) {
            if (xxeVar.b.get(i8) != null && ((qxe) xxeVar.b.get(i8)).c != null) {
                String str = ((qxe) xxeVar.b.get(i8)).c.title;
                HashMap hashMap = this.a;
                Boolean bool = (Boolean) hashMap.get(str);
                if (bool == null) {
                    int i9 = 50;
                    if (!fj6.a0) {
                        if (xxeVar.isInPreviewMode()) {
                            i5 = 11;
                        } else {
                            i5 = 50;
                        }
                        f = i5 + 4;
                    } else {
                        f = 18.0f;
                    }
                    int M3 = size - nm.M(f);
                    if (!fj6.a0) {
                        M = nm.M(22.0f);
                    } else {
                        if (xxeVar.isInPreviewMode()) {
                            i9 = 11;
                        }
                        M = nm.M(i9 + 13);
                    }
                    if (yle.y0[0].measureText(str) <= (M3 - M) - ((int) Math.ceil(yle.F0.measureText("00:00")))) {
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
                int M4 = nm.M(i4 + 64);
                if (((qxe) xxeVar.b.get(i8)).c.id == 1) {
                    M2 = M4;
                }
                if (((qxe) xxeVar.b.get(i8)).c.hidden) {
                    i6++;
                }
                i7 += M4;
            }
        }
        if (i6 > 0) {
            i3 = (((xxeVar.R.getMeasuredHeight() - xxeVar.R.getPaddingTop()) - xxeVar.R.getPaddingBottom()) - i7) + M2;
        } else {
            i3 = 0;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, i3), 1073741824));
    }
}
