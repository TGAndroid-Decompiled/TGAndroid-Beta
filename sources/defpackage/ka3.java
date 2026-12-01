package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Date;
public final class ka3 extends FrameLayout {
    public final dra a;
    public long b;

    public ka3(Context context, ysb ysbVar) {
        super(context);
        int i;
        int i2;
        int i3;
        float f;
        float f2;
        float f3;
        float f4;
        dra draVar = new dra(context);
        draVar.setTextSize(16);
        aub.W(draVar, ctb.j5, ysbVar);
        if (ve6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        draVar.setGravity(i);
        addView(draVar);
        dra draVar2 = new dra(context);
        this.a = draVar2;
        draVar2.setTextSize(16);
        aub.W(draVar2, ctb.L6, ysbVar);
        if (ve6.a0) {
            i2 = 3;
        } else {
            i2 = 5;
        }
        draVar2.setGravity(i2);
        addView(draVar2);
        draVar.l(ve6.a0("BoostingDateAndTime", null, 2131753524, new Object[0]), false);
        boolean z = ve6.a0;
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
        draVar.setLayoutParams(uxe.d(-1, -2.0f, i4, f, 0.0f, f2, 0.0f));
        boolean z2 = ve6.a0;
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
        draVar2.setLayoutParams(uxe.d(-1, -2.0f, i5, f3, 0.0f, f4, 0.0f));
        aub.h(ctb.h5, ysbVar, this);
    }

    public long getSelectedTime() {
        return this.b;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(50.0f), 1073741824));
    }

    public void setDate(long j) {
        this.b = j;
        Date date = new Date(j);
        this.a.l(ve6.a0("formatDateAtTime", null, 2131742333, ve6.D0().p0().format(date), ve6.D0().o0().format(date)), false);
    }
}
