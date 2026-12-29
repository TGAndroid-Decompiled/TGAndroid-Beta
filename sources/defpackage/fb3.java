package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Date;
public final class fb3 extends FrameLayout {
    public final bwa a;
    public long b;

    public fb3(Context context, ule uleVar) {
        super(context);
        int i;
        int i2;
        int i3;
        float f;
        float f2;
        float f3;
        float f4;
        bwa bwaVar = new bwa(context);
        bwaVar.setTextSize(16);
        ane.W(bwaVar, yle.d5, uleVar);
        if (fj6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        bwaVar.setGravity(i);
        addView(bwaVar);
        bwa bwaVar2 = new bwa(context);
        this.a = bwaVar2;
        bwaVar2.setTextSize(16);
        ane.W(bwaVar2, yle.F6, uleVar);
        if (fj6.a0) {
            i2 = 3;
        } else {
            i2 = 5;
        }
        bwaVar2.setGravity(i2);
        addView(bwaVar2);
        bwaVar.l(fj6.a0("BoostingDateAndTime", null, 2131753494, new Object[0]), false);
        boolean z = fj6.a0;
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
        bwaVar.setLayoutParams(euh.d(-1, -2.0f, i4, f, 0.0f, f2, 0.0f));
        boolean z2 = fj6.a0;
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
        bwaVar2.setLayoutParams(euh.d(-1, -2.0f, i5, f3, 0.0f, f4, 0.0f));
        ane.h(yle.b5, uleVar, this);
    }

    public long getSelectedTime() {
        return this.b;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(50.0f), 1073741824));
    }

    public void setDate(long j) {
        this.b = j;
        Date date = new Date(j);
        this.a.l(fj6.a0("formatDateAtTime", null, 2131742094, fj6.D0().p0().format(date), fj6.D0().o0().format(date)), false);
    }
}
