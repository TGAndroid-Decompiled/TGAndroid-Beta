package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Date;
public final class db3 extends FrameLayout {
    public final tra a;
    public long b;

    public db3(Context context, rtb rtbVar) {
        super(context);
        int i;
        int i2;
        int i3;
        float f;
        float f2;
        float f3;
        float f4;
        tra traVar = new tra(context);
        traVar.setTextSize(16);
        uub.W(traVar, wtb.j5, rtbVar);
        if (of6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        traVar.setGravity(i);
        addView(traVar);
        tra traVar2 = new tra(context);
        this.a = traVar2;
        traVar2.setTextSize(16);
        uub.W(traVar2, wtb.L6, rtbVar);
        if (of6.a0) {
            i2 = 3;
        } else {
            i2 = 5;
        }
        traVar2.setGravity(i2);
        addView(traVar2);
        traVar.l(of6.a0("BoostingDateAndTime", null, 2131753524, new Object[0]), false);
        boolean z = of6.a0;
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
        traVar.setLayoutParams(sye.d(-1, -2.0f, i4, f, 0.0f, f2, 0.0f));
        boolean z2 = of6.a0;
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
        traVar2.setLayoutParams(sye.d(-1, -2.0f, i5, f3, 0.0f, f4, 0.0f));
        uub.h(wtb.h5, rtbVar, this);
    }

    public long getSelectedTime() {
        return this.b;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(50.0f), 1073741824));
    }

    public void setDate(long j) {
        this.b = j;
        Date date = new Date(j);
        this.a.l(of6.a0("formatDateAtTime", null, 2131742327, of6.D0().p0().format(date), of6.D0().o0().format(date)), false);
    }
}
