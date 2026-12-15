package defpackage;

import android.content.Context;
import android.view.View;
public final class mwa extends View {
    public final byte a;
    public final pwa b;

    public mwa(pwa pwaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = pwaVar;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mwa.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void setVisibility(int i) {
        switch (this.a) {
            case 0:
                super.setVisibility(i);
                nwa nwaVar = this.b.N;
                if (nwaVar != null) {
                    nwaVar.b();
                    return;
                }
                return;
            default:
                super.setVisibility(i);
                return;
        }
    }
}
