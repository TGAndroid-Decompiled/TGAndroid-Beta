package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Date;
public final class ib3 extends FrameLayout {
    public final tta a;
    public long b;

    public ib3(Context context, nvb nvbVar) {
        super(context);
        int i;
        int i2;
        int i3;
        float f;
        float f2;
        float f3;
        float f4;
        tta ttaVar = new tta(context);
        ttaVar.setTextSize(16);
        qwb.W(ttaVar, svb.j5, nvbVar);
        if (fg6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        ttaVar.setGravity(i);
        addView(ttaVar);
        tta ttaVar2 = new tta(context);
        this.a = ttaVar2;
        ttaVar2.setTextSize(16);
        qwb.W(ttaVar2, svb.L6, nvbVar);
        if (fg6.a0) {
            i2 = 3;
        } else {
            i2 = 5;
        }
        ttaVar2.setGravity(i2);
        addView(ttaVar2);
        ttaVar.l(fg6.a0("BoostingDateAndTime", null, 2131753525, new Object[0]), false);
        boolean z = fg6.a0;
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
        ttaVar.setLayoutParams(n0f.d(-1, -2.0f, i4, f, 0.0f, f2, 0.0f));
        boolean z2 = fg6.a0;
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
        ttaVar2.setLayoutParams(n0f.d(-1, -2.0f, i5, f3, 0.0f, f4, 0.0f));
        qwb.h(svb.h5, nvbVar, this);
    }

    public long getSelectedTime() {
        return this.b;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(50.0f), 1073741824));
    }

    public void setDate(long j) {
        this.b = j;
        Date date = new Date(j);
        this.a.l(fg6.a0("formatDateAtTime", null, 2131742283, fg6.D0().p0().format(date), fg6.D0().o0().format(date)), false);
    }
}
