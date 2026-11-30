package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Date;
public final class n93 extends FrameLayout {
    public final qoa a;
    public long b;

    public n93(Context context, kqb kqbVar) {
        super(context);
        int i;
        int i2;
        int i3;
        float f;
        float f2;
        float f3;
        float f4;
        qoa qoaVar = new qoa(context);
        qoaVar.setTextSize(16);
        nrb.W(qoaVar, pqb.j5, kqbVar);
        if (sc6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        qoaVar.setGravity(i);
        addView(qoaVar);
        qoa qoaVar2 = new qoa(context);
        this.a = qoaVar2;
        qoaVar2.setTextSize(16);
        nrb.W(qoaVar2, pqb.L6, kqbVar);
        if (sc6.a0) {
            i2 = 3;
        } else {
            i2 = 5;
        }
        qoaVar2.setGravity(i2);
        addView(qoaVar2);
        qoaVar.l(sc6.a0("BoostingDateAndTime", null, 2131753524, new Object[0]), false);
        boolean z = sc6.a0;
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
        qoaVar.setLayoutParams(que.d(-1, -2.0f, i4, f, 0.0f, f2, 0.0f));
        boolean z2 = sc6.a0;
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
        qoaVar2.setLayoutParams(que.d(-1, -2.0f, i5, f3, 0.0f, f4, 0.0f));
        nrb.h(pqb.h5, kqbVar, this);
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
        this.a.l(sc6.a0("formatDateAtTime", null, 2131742406, sc6.D0().p0().format(date), sc6.D0().o0().format(date)), false);
    }
}
