package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Date;
public final class ka3 extends FrameLayout {
    public final ara a;
    public long b;

    public ka3(Context context, vsb vsbVar) {
        super(context);
        int i;
        int i2;
        int i3;
        float f;
        float f2;
        float f3;
        float f4;
        ara araVar = new ara(context);
        araVar.setTextSize(16);
        xtb.W(araVar, zsb.j5, vsbVar);
        if (ue6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        araVar.setGravity(i);
        addView(araVar);
        ara araVar2 = new ara(context);
        this.a = araVar2;
        araVar2.setTextSize(16);
        xtb.W(araVar2, zsb.L6, vsbVar);
        if (ue6.a0) {
            i2 = 3;
        } else {
            i2 = 5;
        }
        araVar2.setGravity(i2);
        addView(araVar2);
        araVar.l(ue6.a0("BoostingDateAndTime", null, 2131753524, new Object[0]), false);
        boolean z = ue6.a0;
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
        araVar.setLayoutParams(rxe.d(-1, -2.0f, i4, f, 0.0f, f2, 0.0f));
        boolean z2 = ue6.a0;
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
        araVar2.setLayoutParams(rxe.d(-1, -2.0f, i5, f3, 0.0f, f4, 0.0f));
        xtb.h(zsb.h5, vsbVar, this);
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
        this.a.l(ue6.a0("formatDateAtTime", null, 2131742333, ue6.D0().p0().format(date), ue6.D0().o0().format(date)), false);
    }
}
