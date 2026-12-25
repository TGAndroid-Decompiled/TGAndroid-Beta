package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
public final class j0a extends xrc {
    public static final int b = 0;

    static {
        xrc.h(new xrc());
    }

    @Override
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        k0a k0aVar = (k0a) view;
        k0aVar.set((TL_iv.RichMessage) yrcVar.H);
        k0aVar.setTranslationLoading(yrcVar.e);
    }

    @Override
    public final boolean c(yrc yrcVar, yrc yrcVar2) {
        if (yrcVar.d == yrcVar2.d && yrcVar.H == yrcVar2.H && yrcVar.e == yrcVar2.e) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        k0a k0aVar = new k0a(i, z6cVar, context);
        k0aVar.setPadding(cn.M(20.0f), 0, cn.M(20.0f), cn.M(16.0f));
        return k0aVar;
    }

    @Override
    public final boolean e(yrc yrcVar, yrc yrcVar2) {
        if (yrcVar.d == yrcVar2.d) {
            return true;
        }
        return false;
    }
}
