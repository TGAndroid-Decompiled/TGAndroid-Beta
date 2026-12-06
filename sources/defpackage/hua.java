package defpackage;

import android.content.Context;
import android.view.View;
public final class hua extends View {
    public final byte a;
    public final kua b;

    public hua(kua kuaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = kuaVar;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hua.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void setVisibility(int i) {
        switch (this.a) {
            case 0:
                super.setVisibility(i);
                iua iuaVar = this.b.N;
                if (iuaVar != null) {
                    iuaVar.b();
                    return;
                }
                return;
            default:
                super.setVisibility(i);
                return;
        }
    }
}
