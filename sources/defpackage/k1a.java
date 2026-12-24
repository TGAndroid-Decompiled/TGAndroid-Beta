package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
public final class k1a extends gtc {
    public static final int b = 0;

    static {
        gtc.h(new gtc());
    }

    @Override
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        l1a l1aVar = (l1a) view;
        l1aVar.set((TL_iv.RichMessage) htcVar.H);
        l1aVar.setTranslationLoading(htcVar.e);
    }

    @Override
    public final boolean c(htc htcVar, htc htcVar2) {
        if (htcVar.d == htcVar2.d && htcVar.H == htcVar2.H && htcVar.e == htcVar2.e) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        l1a l1aVar = new l1a(i, h8cVar, context);
        l1aVar.setPadding(cn.M(20.0f), 0, cn.M(20.0f), cn.M(16.0f));
        return l1aVar;
    }

    @Override
    public final boolean e(htc htcVar, htc htcVar2) {
        if (htcVar.d == htcVar2.d) {
            return true;
        }
        return false;
    }
}
