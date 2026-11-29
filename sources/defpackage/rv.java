package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.webkit.WebChromeClient;
import android.widget.FrameLayout;
import org.telegram.ui.j;
import org.telegram.ui.o;
public final class rv extends WebChromeClient {
    public final byte a;
    public final KeyEvent.Callback b;

    public rv(KeyEvent.Callback callback, byte b) {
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
                nw3 nw3Var = (nw3) callback;
                FrameLayout frameLayout = nw3Var.o1;
                if (nw3Var.n1 != null) {
                    nw3Var.b.setVisibility(0);
                    frameLayout.setVisibility(4);
                    frameLayout.removeView(nw3Var.n1);
                    WebChromeClient.CustomViewCallback customViewCallback2 = nw3Var.p1;
                    if (customViewCallback2 != null && !customViewCallback2.getClass().getName().contains(".chromium.")) {
                        nw3Var.p1.onCustomViewHidden();
                    }
                    nw3Var.n1 = null;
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
                hm.d3(new c1(this, (byte) 23), 100L);
                return;
            default:
                nw3 nw3Var = (nw3) callback;
                FrameLayout frameLayout = nw3Var.o1;
                if (nw3Var.n1 == null && !nw3Var.I0()) {
                    nw3Var.G0();
                    nw3Var.n1 = view;
                    nw3Var.b.setVisibility(4);
                    frameLayout.setVisibility(0);
                    frameLayout.addView(view, dve.c(-1.0f, -1));
                    nw3Var.p1 = customViewCallback;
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
