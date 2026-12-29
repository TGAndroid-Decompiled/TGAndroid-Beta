package defpackage;

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class az1 extends be7 {
    public final iof H0;
    public final ChatActivityEnterView I0;

    public az1(ChatActivityEnterView chatActivityEnterView, Context context, ule uleVar, iof iofVar) {
        super(context, uleVar);
        this.I0 = chatActivityEnterView;
        this.H0 = iofVar;
    }

    @Override
    public final void m(long j) {
        this.I0.setEffectId(j);
        iof iofVar = this.H0;
        if (iofVar != null) {
            iofVar.invalidate();
        }
    }
}
