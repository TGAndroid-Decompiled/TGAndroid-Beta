package defpackage;

import android.content.Context;
import android.view.View;
public final class jsa extends View {
    public final byte a;
    public final psa b;

    public jsa(psa psaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = psaVar;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jsa.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void setVisibility(int i) {
        switch (this.a) {
            case 0:
                super.setVisibility(i);
                lsa lsaVar = this.b.N;
                if (lsaVar != null) {
                    lsaVar.b();
                    return;
                }
                return;
            default:
                super.setVisibility(i);
                return;
        }
    }
}
