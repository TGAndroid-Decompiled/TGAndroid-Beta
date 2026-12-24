package defpackage;

import android.content.Context;
import android.view.View;
public final class lya extends View {
    public final byte a;
    public final oya b;

    public lya(oya oyaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = oyaVar;
    }

    @Override
    public final void invalidate() {
        switch (this.a) {
            case 0:
                super.invalidate();
                this.b.M();
                return;
            default:
                super.invalidate();
                return;
        }
    }

    @Override
    public final void onDraw(android.graphics.Canvas r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lya.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void setVisibility(int i) {
        switch (this.a) {
            case 0:
                super.setVisibility(i);
                mya myaVar = this.b.N;
                if (myaVar != null) {
                    myaVar.b();
                    return;
                }
                return;
            default:
                super.setVisibility(i);
                return;
        }
    }
}
