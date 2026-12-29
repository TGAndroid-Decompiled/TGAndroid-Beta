package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.webkit.WebChromeClient;
import android.widget.FrameLayout;
import org.telegram.ui.h;
import org.telegram.ui.l;
public final class aw extends WebChromeClient {
    public final byte a;
    public final KeyEvent.Callback b;

    public aw(KeyEvent.Callback callback, byte b) {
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
                l lVar = ((h) callback).y;
                if (lVar.S != null) {
                    lVar.T.setVisibility(4);
                    lVar.T.removeView(lVar.S);
                    WebChromeClient.CustomViewCallback customViewCallback = lVar.W;
                    if (customViewCallback != null && !customViewCallback.getClass().getName().contains(".chromium.")) {
                        lVar.W.onCustomViewHidden();
                    }
                    lVar.S = null;
                    return;
                }
                return;
            default:
                super.onHideCustomView();
                hz3 hz3Var = (hz3) callback;
                FrameLayout frameLayout = hz3Var.n1;
                if (hz3Var.m1 != null) {
                    hz3Var.b.setVisibility(0);
                    frameLayout.setVisibility(4);
                    frameLayout.removeView(hz3Var.m1);
                    WebChromeClient.CustomViewCallback customViewCallback2 = hz3Var.o1;
                    if (customViewCallback2 != null && !customViewCallback2.getClass().getName().contains(".chromium.")) {
                        hz3Var.o1.onCustomViewHidden();
                    }
                    hz3Var.m1 = null;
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
                l lVar = ((h) callback).y;
                if (lVar.S != null) {
                    customViewCallback.onCustomViewHidden();
                    return;
                }
                lVar.S = view;
                lVar.W = customViewCallback;
                nm.i3(new b1(this, (byte) 24), 100L);
                return;
            default:
                hz3 hz3Var = (hz3) callback;
                FrameLayout frameLayout = hz3Var.n1;
                if (hz3Var.m1 == null && !hz3Var.D0()) {
                    hz3Var.B0();
                    hz3Var.m1 = view;
                    hz3Var.b.setVisibility(4);
                    frameLayout.setVisibility(0);
                    frameLayout.addView(view, euh.c(-1.0f, -1));
                    hz3Var.o1 = customViewCallback;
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
