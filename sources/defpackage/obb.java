package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
public final class obb extends zef {
    public static final int b = 0;

    static {
        zef.h(new zef());
    }

    @Override
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        tcd tcdVar;
        boolean z2;
        float f;
        float f2;
        float f3;
        float f4;
        String str;
        pbb pbbVar = (pbb) view;
        Object obj = affVar.H;
        if (obj instanceof tcd) {
            tcdVar = (tcd) obj;
        } else {
            tcdVar = null;
        }
        View.OnClickListener onClickListener = affVar.E;
        xo xoVar = pbbVar.e;
        ImageView imageView = pbbVar.b;
        ImageView imageView2 = pbbVar.c;
        if (tcdVar != null && !(tcdVar instanceof jdd)) {
            z2 = true;
        } else {
            z2 = false;
        }
        float f5 = 0.0f;
        float f6 = 1.0f;
        if (z2) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        imageView.setAlpha(f);
        if (z2) {
            f2 = 1.0f;
        } else {
            f2 = 0.4f;
        }
        imageView.setScaleX(f2);
        if (z2) {
            f3 = 1.0f;
        } else {
            f3 = 0.4f;
        }
        imageView.setScaleY(f3);
        if (!z2) {
            f5 = 1.0f;
        }
        imageView2.setAlpha(f5);
        if (z2) {
            f4 = 0.4f;
        } else {
            f4 = 1.0f;
        }
        imageView2.setScaleX(f4);
        if (z2) {
            f6 = 0.4f;
        }
        imageView2.setScaleY(f6);
        xo xoVar2 = pbbVar.d;
        if (z2) {
            if (TextUtils.isEmpty(tcdVar.site_name)) {
                str = tcdVar.title;
            } else {
                str = tcdVar.site_name;
            }
            xoVar2.c(str, false, true);
            xoVar.c(tcdVar.description, false, true);
        } else {
            xoVar2.c(pbbVar.h, false, true);
            xoVar.c(pbbVar.n, false, true);
        }
        pbbVar.f.setOnClickListener(onClickListener);
    }

    @Override
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        return new pbb(context);
    }
}
