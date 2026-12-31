package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Date;
public final class r93 extends FrameLayout {
    public final kpa a;
    public long b;

    public r93(Context context, wue wueVar) {
        super(context);
        int i;
        int i2;
        int i3;
        float f;
        float f2;
        float f3;
        float f4;
        kpa kpaVar = new kpa(context);
        kpaVar.setTextSize(16);
        bwe.W(kpaVar, ave.d5, wueVar);
        if (rf6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        kpaVar.setGravity(i);
        addView(kpaVar);
        kpa kpaVar2 = new kpa(context);
        this.a = kpaVar2;
        kpaVar2.setTextSize(16);
        bwe.W(kpaVar2, ave.F6, wueVar);
        if (rf6.a0) {
            i2 = 3;
        } else {
            i2 = 5;
        }
        kpaVar2.setGravity(i2);
        addView(kpaVar2);
        kpaVar.l(rf6.a0("BoostingDateAndTime", null, 2131753494, new Object[0]), false);
        boolean z = rf6.a0;
        if (z) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        int i4 = i3 | 16;
        if (z) {
            f = 0.0f;
        } else {
            f = 21.0f;
        }
        if (z) {
            f2 = 21.0f;
        } else {
            f2 = 0.0f;
        }
        kpaVar.setLayoutParams(g2i.d(-1, -2.0f, i4, f, 0.0f, f2, 0.0f));
        boolean z2 = rf6.a0;
        int i5 = (z2 ? 3 : 5) | 16;
        if (z2) {
            f3 = 21.0f;
        } else {
            f3 = 0.0f;
        }
        if (z2) {
            f4 = 0.0f;
        } else {
            f4 = 21.0f;
        }
        kpaVar2.setLayoutParams(g2i.d(-1, -2.0f, i5, f3, 0.0f, f4, 0.0f));
        bwe.h(ave.b5, wueVar, this);
    }

    public long getSelectedTime() {
        return this.b;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(50.0f), 1073741824));
    }

    public void setDate(long j) {
        this.b = j;
        Date date = new Date(j);
        this.a.l(rf6.a0("formatDateAtTime", null, 2131742092, rf6.D0().p0().format(date), rf6.D0().o0().format(date)), false);
    }
}
