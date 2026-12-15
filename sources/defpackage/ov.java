package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.webkit.WebChromeClient;
import android.widget.FrameLayout;
import org.telegram.ui.j;
import org.telegram.ui.o;
public final class ov extends WebChromeClient {
    public final byte a;
    public final KeyEvent.Callback b;

    public ov(KeyEvent.Callback callback, byte b) {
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
                hy3 hy3Var = (hy3) callback;
                FrameLayout frameLayout = hy3Var.k1;
                if (hy3Var.j1 != null) {
                    hy3Var.b.setVisibility(0);
                    frameLayout.setVisibility(4);
                    frameLayout.removeView(hy3Var.j1);
                    WebChromeClient.CustomViewCallback customViewCallback2 = hy3Var.l1;
                    if (customViewCallback2 != null && !customViewCallback2.getClass().getName().contains(".chromium.")) {
                        hy3Var.l1.onCustomViewHidden();
                    }
                    hy3Var.j1 = null;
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
                bm.g3(new c1(this, (byte) 22), 100L);
                return;
            default:
                hy3 hy3Var = (hy3) callback;
                FrameLayout frameLayout = hy3Var.k1;
                if (hy3Var.j1 == null && !hy3Var.C0()) {
                    hy3Var.A0();
                    hy3Var.j1 = view;
                    hy3Var.b.setVisibility(4);
                    frameLayout.setVisibility(0);
                    frameLayout.addView(view, x2f.c(-1.0f, -1));
                    hy3Var.l1 = customViewCallback;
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
