package defpackage;

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class fz1 extends ed7 {
    public final ayc E0;
    public final ChatActivityEnterView F0;

    public fz1(ChatActivityEnterView chatActivityEnterView, Context context, cyb cybVar, ayc aycVar) {
        super(context, cybVar);
        this.F0 = chatActivityEnterView;
        this.E0 = aycVar;
    }

    @Override
    public final void m(long j) {
        this.F0.setEffectId(j);
        ayc aycVar = this.E0;
        if (aycVar != null) {
            aycVar.invalidate();
        }
    }
}
