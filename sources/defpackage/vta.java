package defpackage;

import android.content.Context;
import android.view.View;
public final class vta extends View {
    public final byte a;
    public final bua b;

    public vta(bua buaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = buaVar;
    }

    @Override
    public final void invalidate() {
        switch (this.a) {
            case 0:
                super.invalidate();
                this.b.T();
                return;
            default:
                super.invalidate();
                return;
        }
    }

    @Override
    public final void onDraw(android.graphics.Canvas r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vta.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void setVisibility(int i) {
        switch (this.a) {
            case 0:
                super.setVisibility(i);
                xta xtaVar = this.b.N;
                if (xtaVar != null) {
                    xtaVar.b();
                    return;
                }
                return;
            default:
                super.setVisibility(i);
                return;
        }
    }
}
