package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Date;
public final class lb3 extends FrameLayout {
    public final kua a;
    public long b;

    public lb3(Context context, ewb ewbVar) {
        super(context);
        int i;
        int i2;
        int i3;
        float f;
        float f2;
        float f3;
        float f4;
        kua kuaVar = new kua(context);
        kuaVar.setTextSize(16);
        hxb.W(kuaVar, jwb.j5, ewbVar);
        if (jh6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        kuaVar.setGravity(i);
        addView(kuaVar);
        kua kuaVar2 = new kua(context);
        this.a = kuaVar2;
        kuaVar2.setTextSize(16);
        hxb.W(kuaVar2, jwb.L6, ewbVar);
        if (jh6.a0) {
            i2 = 3;
        } else {
            i2 = 5;
        }
        kuaVar2.setGravity(i2);
        addView(kuaVar2);
        kuaVar.l(jh6.a0("BoostingDateAndTime", null, 2131753526, new Object[0]), false);
        boolean z = jh6.a0;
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
        kuaVar.setLayoutParams(b1f.d(-1, -2.0f, i4, f, 0.0f, f2, 0.0f));
        boolean z2 = jh6.a0;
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
        kuaVar2.setLayoutParams(b1f.d(-1, -2.0f, i5, f3, 0.0f, f4, 0.0f));
        hxb.h(jwb.h5, ewbVar, this);
    }

    public long getSelectedTime() {
        return this.b;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(am.M(50.0f), 1073741824));
    }

    public void setDate(long j) {
        this.b = j;
        Date date = new Date(j);
        this.a.l(jh6.a0("formatDateAtTime", null, 2131742260, jh6.D0().p0().format(date), jh6.D0().o0().format(date)), false);
    }
}
