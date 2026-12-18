package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;
public final class mqb extends yqc {
    public static final int b = 0;

    static {
        yqc.h(new yqc());
    }

    @Override
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        TLRPC.WebPage webPage;
        boolean z2;
        float f;
        float f2;
        float f3;
        float f4;
        String str;
        nqb nqbVar = (nqb) view;
        Object obj = zqcVar.H;
        if (obj instanceof TLRPC.WebPage) {
            webPage = (TLRPC.WebPage) obj;
        } else {
            webPage = null;
        }
        View.OnClickListener onClickListener = zqcVar.E;
        ko koVar = nqbVar.e;
        ImageView imageView = nqbVar.b;
        ImageView imageView2 = nqbVar.c;
        if (webPage != null && !(webPage instanceof TLRPC.TL_webPagePending)) {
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
        ko koVar2 = nqbVar.d;
        if (z2) {
            if (TextUtils.isEmpty(webPage.site_name)) {
                str = webPage.title;
            } else {
                str = webPage.site_name;
            }
            koVar2.c(str, false, true);
            koVar.c(webPage.description, false, true);
        } else {
            koVar2.c(nqbVar.h, false, true);
            koVar.c(nqbVar.n, false, true);
        }
        nqbVar.f.setOnClickListener(onClickListener);
    }

    @Override
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        return new nqb(context);
    }
}
