package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.webkit.WebChromeClient;
import android.widget.FrameLayout;
import org.telegram.ui.j;
import org.telegram.ui.o;
public final class nv extends WebChromeClient {
    public final byte a;
    public final KeyEvent.Callback b;

    public nv(KeyEvent.Callback callback, byte b) {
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
                if (oVar.P != null) {
                    oVar.Q.setVisibility(4);
                    oVar.Q.removeView(oVar.P);
                    WebChromeClient.CustomViewCallback customViewCallback = oVar.T;
                    if (customViewCallback != null && !customViewCallback.getClass().getName().contains(".chromium.")) {
                        oVar.T.onCustomViewHidden();
                    }
                    oVar.P = null;
                    return;
                }
                return;
            default:
                super.onHideCustomView();
                tx3 tx3Var = (tx3) callback;
                FrameLayout frameLayout = tx3Var.k1;
                if (tx3Var.j1 != null) {
                    tx3Var.b.setVisibility(0);
                    frameLayout.setVisibility(4);
                    frameLayout.removeView(tx3Var.j1);
                    WebChromeClient.CustomViewCallback customViewCallback2 = tx3Var.l1;
                    if (customViewCallback2 != null && !customViewCallback2.getClass().getName().contains(".chromium.")) {
                        tx3Var.l1.onCustomViewHidden();
                    }
                    tx3Var.j1 = null;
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
                if (oVar.P != null) {
                    customViewCallback.onCustomViewHidden();
                    return;
                }
                oVar.P = view;
                oVar.T = customViewCallback;
                am.g3(new c1(this, (byte) 22), 100L);
                return;
            default:
                tx3 tx3Var = (tx3) callback;
                FrameLayout frameLayout = tx3Var.k1;
                if (tx3Var.j1 == null && !tx3Var.C0()) {
                    tx3Var.A0();
                    tx3Var.j1 = view;
                    tx3Var.b.setVisibility(4);
                    frameLayout.setVisibility(0);
                    frameLayout.addView(view, b1f.c(-1.0f, -1));
                    tx3Var.l1 = customViewCallback;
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
