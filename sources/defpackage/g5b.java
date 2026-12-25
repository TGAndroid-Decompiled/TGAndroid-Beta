package defpackage;

import android.content.Context;
import android.view.View;
public final class g5b extends View {
    public final byte a;
    public final j5b b;

    public g5b(j5b j5bVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = j5bVar;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g5b.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void setVisibility(int i) {
        switch (this.a) {
            case 0:
                super.setVisibility(i);
                h5b h5bVar = this.b.Q;
                if (h5bVar != null) {
                    h5bVar.b();
                    return;
                }
                return;
            default:
                super.setVisibility(i);
                return;
        }
    }
}
