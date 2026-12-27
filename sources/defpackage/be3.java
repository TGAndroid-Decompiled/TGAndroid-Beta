package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Date;
public final class be3 extends FrameLayout {
    public final i5b a;
    public long b;

    public be3(Context context, krd krdVar) {
        super(context);
        int i;
        int i2;
        int i3;
        float f;
        float f2;
        float f3;
        float f4;
        i5b i5bVar = new i5b(context);
        i5bVar.setTextSize(16);
        qsd.W(i5bVar, ord.d5, krdVar);
        if (qo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        i5bVar.setGravity(i);
        addView(i5bVar);
        i5b i5bVar2 = new i5b(context);
        this.a = i5bVar2;
        i5bVar2.setTextSize(16);
        qsd.W(i5bVar2, ord.F6, krdVar);
        if (qo6.a0) {
            i2 = 3;
        } else {
            i2 = 5;
        }
        i5bVar2.setGravity(i2);
        addView(i5bVar2);
        i5bVar.l(qo6.a0("BoostingDateAndTime", null, 2131753494, new Object[0]), false);
        boolean z = qo6.a0;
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
        i5bVar.setLayoutParams(tzg.d(-1, -2.0f, i4, f, 0.0f, f2, 0.0f));
        boolean z2 = qo6.a0;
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
        i5bVar2.setLayoutParams(tzg.d(-1, -2.0f, i5, f3, 0.0f, f4, 0.0f));
        qsd.h(ord.b5, krdVar, this);
    }

    public long getSelectedTime() {
        return this.b;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(50.0f), 1073741824));
    }

    public void setDate(long j) {
        this.b = j;
        Date date = new Date(j);
        this.a.l(qo6.a0("formatDateAtTime", null, 2131742129, qo6.D0().p0().format(date), qo6.D0().o0().format(date)), false);
    }
}
