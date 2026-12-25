package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Date;
public final class he3 extends FrameLayout {
    public final q4b a;
    public long b;

    public he3(Context context, z6c z6cVar) {
        super(context);
        int i;
        int i2;
        int i3;
        float f;
        float f2;
        float f3;
        float f4;
        q4b q4bVar = new q4b(context);
        q4bVar.setTextSize(16);
        f8c.W(q4bVar, d7c.d5, z6cVar);
        if (uo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        q4bVar.setGravity(i);
        addView(q4bVar);
        q4b q4bVar2 = new q4b(context);
        this.a = q4bVar2;
        q4bVar2.setTextSize(16);
        f8c.W(q4bVar2, d7c.F6, z6cVar);
        if (uo6.a0) {
            i2 = 3;
        } else {
            i2 = 5;
        }
        q4bVar2.setGravity(i2);
        addView(q4bVar2);
        q4bVar.l(uo6.a0("BoostingDateAndTime", null, 2131753494, new Object[0]), false);
        boolean z = uo6.a0;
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
        q4bVar.setLayoutParams(eff.d(-1, -2.0f, i4, f, 0.0f, f2, 0.0f));
        boolean z2 = uo6.a0;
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
        q4bVar2.setLayoutParams(eff.d(-1, -2.0f, i5, f3, 0.0f, f4, 0.0f));
        f8c.h(d7c.b5, z6cVar, this);
    }

    public long getSelectedTime() {
        return this.b;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(50.0f), 1073741824));
    }

    public void setDate(long j) {
        this.b = j;
        Date date = new Date(j);
        this.a.l(uo6.a0("formatDateAtTime", null, 2131742129, uo6.D0().p0().format(date), uo6.D0().o0().format(date)), false);
    }
}
