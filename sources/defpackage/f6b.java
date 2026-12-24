package defpackage;

import android.content.Context;
import android.view.View;
public final class f6b extends View {
    public final byte a;
    public final i6b b;

    public f6b(i6b i6bVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = i6bVar;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f6b.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void setVisibility(int i) {
        switch (this.a) {
            case 0:
                super.setVisibility(i);
                g6b g6bVar = this.b.Q;
                if (g6bVar != null) {
                    g6bVar.b();
                    return;
                }
                return;
            default:
                super.setVisibility(i);
                return;
        }
    }
}
