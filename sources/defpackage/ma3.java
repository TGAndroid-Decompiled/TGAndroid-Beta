package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Date;
public final class ma3 extends FrameLayout {
    public final yoa a;
    public long b;

    public ma3(Context context, wqb wqbVar) {
        super(context);
        int i;
        int i2;
        int i3;
        float f;
        float f2;
        float f3;
        float f4;
        yoa yoaVar = new yoa(context);
        yoaVar.setTextSize(16);
        asb.W(yoaVar, brb.j5, wqbVar);
        if (nd6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        yoaVar.setGravity(i);
        addView(yoaVar);
        yoa yoaVar2 = new yoa(context);
        this.a = yoaVar2;
        yoaVar2.setTextSize(16);
        asb.W(yoaVar2, brb.L6, wqbVar);
        if (nd6.a0) {
            i2 = 3;
        } else {
            i2 = 5;
        }
        yoaVar2.setGravity(i2);
        addView(yoaVar2);
        yoaVar.l(nd6.a0("BoostingDateAndTime", null, 2131753500, new Object[0]), false);
        boolean z = nd6.a0;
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
        yoaVar.setLayoutParams(dve.d(-1, -2.0f, i4, f, 0.0f, f2, 0.0f));
        boolean z2 = nd6.a0;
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
        yoaVar2.setLayoutParams(dve.d(-1, -2.0f, i5, f3, 0.0f, f4, 0.0f));
        asb.h(brb.h5, wqbVar, this);
    }

    public long getSelectedTime() {
        return this.b;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(50.0f), 1073741824));
    }

    public void setDate(long j) {
        this.b = j;
        Date date = new Date(j);
        this.a.l(nd6.a0("formatDateAtTime", null, 2131742382, nd6.D0().p0().format(date), nd6.D0().o0().format(date)), false);
    }
}
