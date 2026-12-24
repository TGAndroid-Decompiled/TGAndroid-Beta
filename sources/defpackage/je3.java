package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Date;
public final class je3 extends FrameLayout {
    public final p5b a;
    public long b;

    public je3(Context context, h8c h8cVar) {
        super(context);
        int i;
        int i2;
        int i3;
        float f;
        float f2;
        float f3;
        float f4;
        p5b p5bVar = new p5b(context);
        p5bVar.setTextSize(16);
        n9c.W(p5bVar, l8c.d5, h8cVar);
        if (xo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        p5bVar.setGravity(i);
        addView(p5bVar);
        p5b p5bVar2 = new p5b(context);
        this.a = p5bVar2;
        p5bVar2.setTextSize(16);
        n9c.W(p5bVar2, l8c.F6, h8cVar);
        if (xo6.a0) {
            i2 = 3;
        } else {
            i2 = 5;
        }
        p5bVar2.setGravity(i2);
        addView(p5bVar2);
        p5bVar.l(xo6.a0("BoostingDateAndTime", null, 2131753494, new Object[0]), false);
        boolean z = xo6.a0;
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
        p5bVar.setLayoutParams(mgf.d(-1, -2.0f, i4, f, 0.0f, f2, 0.0f));
        boolean z2 = xo6.a0;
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
        p5bVar2.setLayoutParams(mgf.d(-1, -2.0f, i5, f3, 0.0f, f4, 0.0f));
        n9c.h(l8c.b5, h8cVar, this);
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
        this.a.l(xo6.a0("formatDateAtTime", null, 2131742126, xo6.D0().p0().format(date), xo6.D0().o0().format(date)), false);
    }
}
