package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Date;
public final class nb3 extends FrameLayout {
    public final qua a;
    public long b;

    public nb3(Context context, iwb iwbVar) {
        super(context);
        int i;
        int i2;
        int i3;
        float f;
        float f2;
        float f3;
        float f4;
        qua quaVar = new qua(context);
        quaVar.setTextSize(16);
        lxb.W(quaVar, nwb.j5, iwbVar);
        if (kh6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        quaVar.setGravity(i);
        addView(quaVar);
        qua quaVar2 = new qua(context);
        this.a = quaVar2;
        quaVar2.setTextSize(16);
        lxb.W(quaVar2, nwb.L6, iwbVar);
        if (kh6.a0) {
            i2 = 3;
        } else {
            i2 = 5;
        }
        quaVar2.setGravity(i2);
        addView(quaVar2);
        quaVar.l(kh6.a0("BoostingDateAndTime", null, 2131753525, new Object[0]), false);
        boolean z = kh6.a0;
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
        quaVar.setLayoutParams(k1f.d(-1, -2.0f, i4, f, 0.0f, f2, 0.0f));
        boolean z2 = kh6.a0;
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
        quaVar2.setLayoutParams(k1f.d(-1, -2.0f, i5, f3, 0.0f, f4, 0.0f));
        lxb.h(nwb.h5, iwbVar, this);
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
        this.a.l(kh6.a0("formatDateAtTime", null, 2131742274, kh6.D0().p0().format(date), kh6.D0().o0().format(date)), false);
    }
}
