package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Date;
public final class fd3 extends FrameLayout {
    public final t3b a;
    public long b;

    public fd3(Context context, f6c f6cVar) {
        super(context);
        int i;
        int i2;
        int i3;
        float f;
        float f2;
        float f3;
        float f4;
        t3b t3bVar = new t3b(context);
        t3bVar.setTextSize(16);
        m7c.W(t3bVar, j6c.d5, f6cVar);
        if (on6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        t3bVar.setGravity(i);
        addView(t3bVar);
        t3b t3bVar2 = new t3b(context);
        this.a = t3bVar2;
        t3bVar2.setTextSize(16);
        m7c.W(t3bVar2, j6c.F6, f6cVar);
        if (on6.a0) {
            i2 = 3;
        } else {
            i2 = 5;
        }
        t3bVar2.setGravity(i2);
        addView(t3bVar2);
        t3bVar.l(on6.a0("BoostingDateAndTime", null, 2131753526, new Object[0]), false);
        boolean z = on6.a0;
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
        t3bVar.setLayoutParams(zdf.d(-1, -2.0f, i4, f, 0.0f, f2, 0.0f));
        boolean z2 = on6.a0;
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
        t3bVar2.setLayoutParams(zdf.d(-1, -2.0f, i5, f3, 0.0f, f4, 0.0f));
        m7c.h(j6c.b5, f6cVar, this);
    }

    public long getSelectedTime() {
        return this.b;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(50.0f), 1073741824));
    }

    public void setDate(long j) {
        this.b = j;
        Date date = new Date(j);
        this.a.l(on6.a0("formatDateAtTime", null, 2131742202, on6.D0().p0().format(date), on6.D0().o0().format(date)), false);
    }
}
