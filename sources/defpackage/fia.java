package defpackage;

import android.content.Context;
import android.view.View;
public final class fia extends f19 {
    public final gia Q;

    public fia(gia giaVar, Context context) {
        super(2, null, context);
        this.Q = giaVar;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        gia giaVar = this.Q;
        if (giaVar.getParent() instanceof View) {
            ((View) giaVar.getParent()).invalidate();
        }
    }
}
