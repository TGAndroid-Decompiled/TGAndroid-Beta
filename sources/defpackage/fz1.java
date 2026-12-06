package defpackage;

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class fz1 extends kb7 {
    public final kvc E0;
    public final ChatActivityEnterView F0;

    public fz1(ChatActivityEnterView chatActivityEnterView, Context context, nvb nvbVar, kvc kvcVar) {
        super(context, nvbVar);
        this.F0 = chatActivityEnterView;
        this.E0 = kvcVar;
    }

    @Override
    public final void m(long j) {
        this.F0.setEffectId(j);
        kvc kvcVar = this.E0;
        if (kvcVar != null) {
            kvcVar.invalidate();
        }
    }
}
