package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Date;
public final class q93 extends FrameLayout {
    public final xpa a;
    public long b;

    public q93(Context context, trb trbVar) {
        super(context);
        int i;
        int i2;
        int i3;
        float f;
        float f2;
        float f3;
        float f4;
        xpa xpaVar = new xpa(context);
        xpaVar.setTextSize(16);
        vsb.W(xpaVar, xrb.j5, trbVar);
        if (xd6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        xpaVar.setGravity(i);
        addView(xpaVar);
        xpa xpaVar2 = new xpa(context);
        this.a = xpaVar2;
        xpaVar2.setTextSize(16);
        vsb.W(xpaVar2, xrb.L6, trbVar);
        if (xd6.a0) {
            i2 = 3;
        } else {
            i2 = 5;
        }
        xpaVar2.setGravity(i2);
        addView(xpaVar2);
        xpaVar.l(xd6.a0("BoostingDateAndTime", null, 2131753524, new Object[0]), false);
        boolean z = xd6.a0;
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
        xpaVar.setLayoutParams(rwe.d(-1, -2.0f, i4, f, 0.0f, f2, 0.0f));
        boolean z2 = xd6.a0;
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
        xpaVar2.setLayoutParams(rwe.d(-1, -2.0f, i5, f3, 0.0f, f4, 0.0f));
        vsb.h(xrb.h5, trbVar, this);
    }

    public long getSelectedTime() {
        return this.b;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hl.M(50.0f), 1073741824));
    }

    public void setDate(long j) {
        this.b = j;
        Date date = new Date(j);
        this.a.l(xd6.a0("formatDateAtTime", null, 2131742333, xd6.D0().p0().format(date), xd6.D0().o0().format(date)), false);
    }
}
