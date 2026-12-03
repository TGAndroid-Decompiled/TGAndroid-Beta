package defpackage;

import android.content.Context;
import android.view.View;
public final class isa extends View {
    public final byte a;
    public final osa b;

    public isa(osa osaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = osaVar;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.isa.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void setVisibility(int i) {
        switch (this.a) {
            case 0:
                super.setVisibility(i);
                ksa ksaVar = this.b.N;
                if (ksaVar != null) {
                    ksaVar.b();
                    return;
                }
                return;
            default:
                super.setVisibility(i);
                return;
        }
    }
}
