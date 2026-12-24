package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.webkit.WebChromeClient;
import android.widget.FrameLayout;
import org.telegram.ui.j;
import org.telegram.ui.o;
public final class qw extends WebChromeClient {
    public final byte a;
    public final KeyEvent.Callback b;

    public qw(KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.b = callback;
    }

    @Override
    public final void onHideCustomView() {
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                super.onHideCustomView();
                o oVar = ((j) callback).y;
                if (oVar.S != null) {
                    oVar.T.setVisibility(4);
                    oVar.T.removeView(oVar.S);
                    WebChromeClient.CustomViewCallback customViewCallback = oVar.W;
                    if (customViewCallback != null && !customViewCallback.getClass().getName().contains(".chromium.")) {
                        oVar.W.onCustomViewHidden();
                    }
                    oVar.S = null;
                    return;
                }
                return;
            default:
                super.onHideCustomView();
                n24 n24Var = (n24) callback;
                FrameLayout frameLayout = n24Var.n1;
                if (n24Var.m1 != null) {
                    n24Var.b.setVisibility(0);
                    frameLayout.setVisibility(4);
                    frameLayout.removeView(n24Var.m1);
                    WebChromeClient.CustomViewCallback customViewCallback2 = n24Var.o1;
                    if (customViewCallback2 != null && !customViewCallback2.getClass().getName().contains(".chromium.")) {
                        n24Var.o1.onCustomViewHidden();
                    }
                    n24Var.m1 = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                o oVar = ((j) callback).y;
                if (oVar.S != null) {
                    customViewCallback.onCustomViewHidden();
                    return;
                }
                oVar.S = view;
                oVar.W = customViewCallback;
                cn.h3(new b1(this, (byte) 24), 100L);
                return;
            default:
                n24 n24Var = (n24) callback;
                FrameLayout frameLayout = n24Var.n1;
                if (n24Var.m1 == null && !n24Var.D0()) {
                    n24Var.B0();
                    n24Var.m1 = view;
                    n24Var.b.setVisibility(4);
                    frameLayout.setVisibility(0);
                    frameLayout.addView(view, mgf.c(-1.0f, -1));
                    n24Var.o1 = customViewCallback;
                    return;
                }
                customViewCallback.onCustomViewHidden();
                return;
        }
    }

    @Override
    public final void onShowCustomView(View view, int i, WebChromeClient.CustomViewCallback customViewCallback) {
        switch (this.a) {
            case 0:
                onShowCustomView(view, customViewCallback);
                return;
            default:
                onShowCustomView(view, customViewCallback);
                return;
        }
    }
}
