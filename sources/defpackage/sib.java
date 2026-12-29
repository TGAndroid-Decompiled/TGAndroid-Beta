package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
public final class sib extends u6f {
    public static final int b = 0;

    static {
        u6f.h(new u6f());
    }

    @Override
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        d5d d5dVar;
        boolean z2;
        float f;
        float f2;
        float f3;
        float f4;
        String str;
        tib tibVar = (tib) view;
        Object obj = v6fVar.H;
        if (obj instanceof d5d) {
            d5dVar = (d5d) obj;
        } else {
            d5dVar = null;
        }
        View.OnClickListener onClickListener = v6fVar.E;
        vo voVar = tibVar.e;
        ImageView imageView = tibVar.b;
        ImageView imageView2 = tibVar.c;
        if (d5dVar != null && !(d5dVar instanceof j5d)) {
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
        vo voVar2 = tibVar.d;
        if (z2) {
            if (TextUtils.isEmpty(d5dVar.site_name)) {
                str = d5dVar.title;
            } else {
                str = d5dVar.site_name;
            }
            voVar2.c(str, false, true);
            voVar.c(d5dVar.description, false, true);
        } else {
            voVar2.c(tibVar.h, false, true);
            voVar.c(tibVar.n, false, true);
        }
        tibVar.f.setOnClickListener(onClickListener);
    }

    @Override
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        return new tib(context);
    }
}
