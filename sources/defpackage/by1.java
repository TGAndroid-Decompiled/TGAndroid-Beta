package defpackage;

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class by1 extends z87 {
    public final orc E0;
    public final ChatActivityEnterView F0;

    public by1(ChatActivityEnterView chatActivityEnterView, Context context, trb trbVar, orc orcVar) {
        super(context, trbVar);
        this.F0 = chatActivityEnterView;
        this.E0 = orcVar;
    }

    @Override
    public final void m(long j) {
        this.F0.setEffectId(j);
        orc orcVar = this.E0;
        if (orcVar != null) {
            orcVar.invalidate();
        }
    }
}
