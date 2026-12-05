package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Date;
public final class db3 extends FrameLayout {
    public final gta a;
    public long b;

    public db3(Context context, hvb hvbVar) {
        super(context);
        int i;
        int i2;
        int i3;
        float f;
        float f2;
        float f3;
        float f4;
        gta gtaVar = new gta(context);
        gtaVar.setTextSize(16);
        jwb.W(gtaVar, lvb.j5, hvbVar);
        if (ag6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        gtaVar.setGravity(i);
        addView(gtaVar);
        gta gtaVar2 = new gta(context);
        this.a = gtaVar2;
        gtaVar2.setTextSize(16);
        jwb.W(gtaVar2, lvb.L6, hvbVar);
        if (ag6.a0) {
            i2 = 3;
        } else {
            i2 = 5;
        }
        gtaVar2.setGravity(i2);
        addView(gtaVar2);
        gtaVar.l(ag6.a0("BoostingDateAndTime", null, 2131753524, new Object[0]), false);
        boolean z = ag6.a0;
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
        gtaVar.setLayoutParams(j0f.d(-1, -2.0f, i4, f, 0.0f, f2, 0.0f));
        boolean z2 = ag6.a0;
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
        gtaVar2.setLayoutParams(j0f.d(-1, -2.0f, i5, f3, 0.0f, f4, 0.0f));
        jwb.h(lvb.h5, hvbVar, this);
    }

    public long getSelectedTime() {
        return this.b;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(50.0f), 1073741824));
    }

    public void setDate(long j) {
        this.b = j;
        Date date = new Date(j);
        this.a.l(ag6.a0("formatDateAtTime", null, 2131742282, ag6.D0().p0().format(date), ag6.D0().o0().format(date)), false);
    }
}
