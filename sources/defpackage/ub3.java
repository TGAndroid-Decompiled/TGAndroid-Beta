package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Date;
public final class ub3 extends FrameLayout {
    public final xxa a;
    public long b;

    public ub3(Context context, k0c k0cVar) {
        super(context);
        int i;
        int i2;
        int i3;
        float f;
        float f2;
        float f3;
        float f4;
        xxa xxaVar = new xxa(context);
        xxaVar.setTextSize(16);
        r1c.W(xxaVar, p0c.d5, k0cVar);
        if (wi6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        xxaVar.setGravity(i);
        addView(xxaVar);
        xxa xxaVar2 = new xxa(context);
        this.a = xxaVar2;
        xxaVar2.setTextSize(16);
        r1c.W(xxaVar2, p0c.F6, k0cVar);
        if (wi6.a0) {
            i2 = 3;
        } else {
            i2 = 5;
        }
        xxaVar2.setGravity(i2);
        addView(xxaVar2);
        xxaVar.l(wi6.a0("BoostingDateAndTime", null, 2131753526, new Object[0]), false);
        boolean z = wi6.a0;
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
        xxaVar.setLayoutParams(n6f.d(-1, -2.0f, i4, f, 0.0f, f2, 0.0f));
        boolean z2 = wi6.a0;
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
        xxaVar2.setLayoutParams(n6f.d(-1, -2.0f, i5, f3, 0.0f, f4, 0.0f));
        r1c.h(p0c.b5, k0cVar, this);
    }

    public long getSelectedTime() {
        return this.b;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(50.0f), 1073741824));
    }

    public void setDate(long j) {
        this.b = j;
        Date date = new Date(j);
        this.a.l(wi6.a0("formatDateAtTime", null, 2131742157, wi6.D0().p0().format(date), wi6.D0().o0().format(date)), false);
    }
}
