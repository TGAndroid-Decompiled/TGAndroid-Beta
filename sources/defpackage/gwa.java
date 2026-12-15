package defpackage;

import android.content.Context;
import android.view.View;
public final class gwa extends View {
    public final byte a;
    public final jwa b;

    public gwa(jwa jwaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = jwaVar;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gwa.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void setVisibility(int i) {
        switch (this.a) {
            case 0:
                super.setVisibility(i);
                hwa hwaVar = this.b.N;
                if (hwaVar != null) {
                    hwaVar.b();
                    return;
                }
                return;
            default:
                super.setVisibility(i);
                return;
        }
    }
}
