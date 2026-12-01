package defpackage;

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class ny1 extends aa7 {
    public final rsc E0;
    public final ChatActivityEnterView F0;

    public ny1(ChatActivityEnterView chatActivityEnterView, Context context, ysb ysbVar, rsc rscVar) {
        super(context, ysbVar);
        this.F0 = chatActivityEnterView;
        this.E0 = rscVar;
    }

    @Override
    public final void m(long j) {
        this.F0.setEffectId(j);
        rsc rscVar = this.E0;
        if (rscVar != null) {
            rscVar.invalidate();
        }
    }
}
