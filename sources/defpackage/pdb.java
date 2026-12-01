package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;
public final class pdb extends edc {
    public static final int b = 0;

    static {
        edc.h(new edc());
    }

    @Override
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        TLRPC.WebPage webPage;
        boolean z2;
        float f;
        float f2;
        float f3;
        float f4;
        String str;
        qdb qdbVar = (qdb) view;
        Object obj = fdcVar.H;
        if (obj instanceof TLRPC.WebPage) {
            webPage = (TLRPC.WebPage) obj;
        } else {
            webPage = null;
        }
        View.OnClickListener onClickListener = fdcVar.E;
        hn hnVar = qdbVar.e;
        ImageView imageView = qdbVar.b;
        ImageView imageView2 = qdbVar.c;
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
        hn hnVar2 = qdbVar.d;
        if (z2) {
            if (TextUtils.isEmpty(webPage.site_name)) {
                str = webPage.title;
            } else {
                str = webPage.site_name;
            }
            hnVar2.c(str, false, true);
            hnVar.c(webPage.description, false, true);
        } else {
            hnVar2.c(qdbVar.h, false, true);
            hnVar.c(qdbVar.n, false, true);
        }
        qdbVar.f.setOnClickListener(onClickListener);
    }

    @Override
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        return new qdb(context);
    }
}
