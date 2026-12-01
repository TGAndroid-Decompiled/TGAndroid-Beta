package defpackage;

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class ny1 extends z97 {
    public final osc E0;
    public final ChatActivityEnterView F0;

    public ny1(ChatActivityEnterView chatActivityEnterView, Context context, vsb vsbVar, osc oscVar) {
        super(context, vsbVar);
        this.F0 = chatActivityEnterView;
        this.E0 = oscVar;
    }

    @Override
    public final void m(long j) {
        this.F0.setEffectId(j);
        osc oscVar = this.E0;
        if (oscVar != null) {
            oscVar.invalidate();
        }
    }
}
