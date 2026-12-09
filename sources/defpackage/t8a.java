package defpackage;

import android.content.Context;
import android.view.View;
public final class t8a extends dt8 {
    public final u8a N;

    public t8a(u8a u8aVar, Context context) {
        super(2, null, context);
        this.N = u8aVar;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        u8a u8aVar = this.N;
        if (u8aVar.getParent() instanceof View) {
            ((View) u8aVar.getParent()).invalidate();
        }
    }
}
