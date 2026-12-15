package defpackage;

import android.content.Context;
import android.view.View;
public final class jwa extends View {
    public final byte a;
    public final mwa b;

    public jwa(mwa mwaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = mwaVar;
    }

    @Override
    public final void invalidate() {
        switch (this.a) {
            case 0:
                super.invalidate();
                this.b.L();
                return;
            default:
                super.invalidate();
                return;
        }
    }

    @Override
    public final void onDraw(android.graphics.Canvas r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jwa.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void setVisibility(int i) {
        switch (this.a) {
            case 0:
                super.setVisibility(i);
                kwa kwaVar = this.b.N;
                if (kwaVar != null) {
                    kwaVar.b();
                    return;
                }
                return;
            default:
                super.setVisibility(i);
                return;
        }
    }
}
