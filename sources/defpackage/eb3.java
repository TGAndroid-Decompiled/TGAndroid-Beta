package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Date;
public final class eb3 extends FrameLayout {
    public final hua a;
    public long b;

    public eb3(Context context, wie wieVar) {
        super(context);
        int i;
        int i2;
        int i3;
        float f;
        float f2;
        float f3;
        float f4;
        hua huaVar = new hua(context);
        huaVar.setTextSize(16);
        cke.W(huaVar, aje.d5, wieVar);
        if (ki6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        huaVar.setGravity(i);
        addView(huaVar);
        hua huaVar2 = new hua(context);
        this.a = huaVar2;
        huaVar2.setTextSize(16);
        cke.W(huaVar2, aje.F6, wieVar);
        if (ki6.a0) {
            i2 = 3;
        } else {
            i2 = 5;
        }
        huaVar2.setGravity(i2);
        addView(huaVar2);
        huaVar.l(ki6.a0("BoostingDateAndTime", null, 2131753494, new Object[0]), false);
        boolean z = ki6.a0;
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
        huaVar.setLayoutParams(nqh.d(-1, -2.0f, i4, f, 0.0f, f2, 0.0f));
        boolean z2 = ki6.a0;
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
        huaVar2.setLayoutParams(nqh.d(-1, -2.0f, i5, f3, 0.0f, f4, 0.0f));
        cke.h(aje.b5, wieVar, this);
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
        this.a.l(ki6.a0("formatDateAtTime", null, 2131742129, ki6.D0().p0().format(date), ki6.D0().o0().format(date)), false);
    }
}
