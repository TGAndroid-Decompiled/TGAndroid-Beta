package defpackage;

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class b12 extends fk7 {
    public final vad H0;
    public final ChatActivityEnterView I0;

    public b12(ChatActivityEnterView chatActivityEnterView, Context context, h8c h8cVar, vad vadVar) {
        super(context, h8cVar);
        this.I0 = chatActivityEnterView;
        this.H0 = vadVar;
    }

    @Override
    public final void m(long j) {
        this.I0.setEffectId(j);
        vad vadVar = this.H0;
        if (vadVar != null) {
            vadVar.invalidate();
        }
    }
}
