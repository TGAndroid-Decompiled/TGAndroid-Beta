package defpackage;

import android.content.Context;
import android.view.View;
public final class h15 extends zef {
    public static final int b = 0;

    static {
        zef.h(new zef());
    }

    @Override
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        b7a b7aVar = (b7a) view;
        b7aVar.setUser((s8d) affVar.H);
        CharSequence charSequence = affVar.n;
        if (charSequence != null) {
            b7aVar.setSubtitle(charSequence);
            b7aVar.setSubtitleColorKey(ave.l5);
        }
        b7aVar.setOptions(affVar.E);
        b7aVar.setDivider(z);
    }

    @Override
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        b7a b7aVar = new b7a(context, false, false, wueVar, false);
        b7aVar.setCellBackgroundVisible(false);
        return b7aVar;
    }
}
