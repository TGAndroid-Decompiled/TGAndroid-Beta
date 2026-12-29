package defpackage;

import android.content.Context;
import android.view.View;
public final class rwa extends View {
    public final byte a;
    public final uwa b;

    public rwa(uwa uwaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = uwaVar;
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
    public final void onDraw(android.graphics.Canvas r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rwa.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void setVisibility(int i) {
        switch (this.a) {
            case 0:
                super.setVisibility(i);
                swa swaVar = this.b.Q;
                if (swaVar != null) {
                    swaVar.b();
                    return;
                }
                return;
            default:
                super.setVisibility(i);
                return;
        }
    }
}
