package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.webkit.WebChromeClient;
import android.widget.FrameLayout;
import org.telegram.ui.j;
import org.telegram.ui.o;
public final class ow extends WebChromeClient {
    public final byte a;
    public final KeyEvent.Callback b;

    public ow(KeyEvent.Callback callback, byte b) {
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
                i24 i24Var = (i24) callback;
                FrameLayout frameLayout = i24Var.n1;
                if (i24Var.m1 != null) {
                    i24Var.b.setVisibility(0);
                    frameLayout.setVisibility(4);
                    frameLayout.removeView(i24Var.m1);
                    WebChromeClient.CustomViewCallback customViewCallback2 = i24Var.o1;
                    if (customViewCallback2 != null && !customViewCallback2.getClass().getName().contains(".chromium.")) {
                        i24Var.o1.onCustomViewHidden();
                    }
                    i24Var.m1 = null;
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
                an.i3(new b1(this, (byte) 24), 100L);
                return;
            default:
                i24 i24Var = (i24) callback;
                FrameLayout frameLayout = i24Var.n1;
                if (i24Var.m1 == null && !i24Var.D0()) {
                    i24Var.B0();
                    i24Var.m1 = view;
                    i24Var.b.setVisibility(4);
                    frameLayout.setVisibility(0);
                    frameLayout.addView(view, tzg.c(-1.0f, -1));
                    i24Var.o1 = customViewCallback;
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
