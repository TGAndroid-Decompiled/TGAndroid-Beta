package defpackage;

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class d02 extends ui7 {
    public final j8d H0;
    public final ChatActivityEnterView I0;

    public d02(ChatActivityEnterView chatActivityEnterView, Context context, f6c f6cVar, j8d j8dVar) {
        super(context, f6cVar);
        this.I0 = chatActivityEnterView;
        this.H0 = j8dVar;
    }

    @Override
    public final void m(long j) {
        this.I0.setEffectId(j);
        j8d j8dVar = this.H0;
        if (j8dVar != null) {
            j8dVar.invalidate();
        }
    }
}
