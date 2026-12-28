package defpackage;

import android.graphics.Canvas;
import java.util.ArrayList;
public final class kg0 extends nh0 {
    @Override
    public float getMinDistance() {
        return 0.1f;
    }

    @Override
    public final void k(android.graphics.Canvas r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kg0.k(android.graphics.Canvas):void");
    }

    @Override
    public final void onDraw(Canvas canvas) {
        F();
        k(canvas);
        i(canvas);
        ArrayList arrayList = this.b;
        this.q0 = arrayList.size();
        int i = 0;
        while (true) {
            this.r0 = i;
            int i2 = this.r0;
            if (i2 < this.q0) {
                l(canvas, (gm1) arrayList.get(i2));
                p(canvas, (gm1) arrayList.get(this.r0));
                i = this.r0 + 1;
            } else {
                j(canvas);
                m(canvas);
                super.onDraw(canvas);
                return;
            }
        }
    }

    @Override
    public final void o(Canvas canvas) {
    }
}
