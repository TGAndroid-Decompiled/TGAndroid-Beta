package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.CookieManager;
import android.webkit.WebView;
import java.util.HashMap;
import java.util.Map;
import org.telegram.messenger.Utilities;
import org.telegram.ui.k;
public final class sw0 extends WebView {
    public static final int c0 = 0;
    public String H;
    public boolean I;
    public sy0 J;
    public int K;
    public int L;
    public Runnable M;
    public boolean N;
    public String O;
    public String P;
    public boolean Q;
    public boolean R;
    public Bitmap S;
    public final HashMap T;
    public ww0 U;
    public boolean V;
    public g88 W;
    public final int a;
    public vw0 a0;
    public boolean b;
    public Runnable b0;
    public final boolean c;
    public String d;
    public u11 e;
    public sw0 f;
    public boolean h;
    public String n;
    public String r;
    public boolean s;
    public boolean w;
    public int x;
    public int y;

    public sw0(Context context, boolean z, long j) {
        super(context);
        int i = ww0.V0;
        ww0.V0 = i + 1;
        this.a = i;
        this.H = "about:blank";
        this.T = new HashMap();
        this.c = z;
        b("created new webview " + this);
        setOnLongClickListener(new ew0(this));
        setWebViewClient(new gw0(this, z, context));
        setWebChromeClient(new pw0(this, context, z, j));
        setFindListener(new qw0(this));
        if (!z) {
            setDownloadListener(new rw0(this));
        }
    }

    public final void a(d7g d7gVar) {
        aw0 aw0Var;
        if (d7gVar != null) {
            ww0 ww0Var = this.U;
            boolean z = false;
            if (ww0Var != null && (aw0Var = ww0Var.c) != null) {
                int i = d7gVar.e;
                if (i != 0) {
                    aw0Var.J(i, true);
                    this.s = true;
                }
                int i2 = d7gVar.f;
                if (i2 != 0) {
                    this.U.c.J(i2, false);
                    this.w = true;
                } else {
                    i2 = -1;
                }
                Bitmap bitmap = d7gVar.i;
                if (bitmap != null) {
                    ww0 ww0Var2 = this.U;
                    this.S = bitmap;
                    ww0Var2.getClass();
                    this.Q = true;
                }
                if (!TextUtils.isEmpty(d7gVar.d)) {
                    String str = d7gVar.d;
                    this.r = str;
                    ww0 ww0Var3 = this.U;
                    this.O = str;
                    ww0Var3.F();
                    z = true;
                }
                if (oia.q0) {
                    setBackgroundColor(i2);
                }
            }
            if (!z) {
                setTitle(null);
                ww0 ww0Var4 = this.U;
                if (ww0Var4 != null) {
                    ww0Var4.F();
                }
            }
        }
    }

    public final void b(String str) {
        qe4.b("[webview] #" + this.a + " " + str);
    }

    public final void c(String str) {
        evaluateJavascript(str, new Object());
    }

    @Override
    public final void clearHistory() {
        b("clearHistory");
        super.clearHistory();
    }

    public final void d(String str, d7g d7gVar) {
        sy0 sy0Var = this.J;
        if (sy0Var != null) {
            sy0Var.dismiss();
            this.J = null;
        }
        a(d7gVar);
        this.d = str;
        String X = ww0.X(str);
        b("loadUrl " + X + " with cached meta");
        super.loadUrl(X);
        ww0 ww0Var = this.U;
        if (ww0Var != null) {
            ww0Var.G(!super.canGoBack(), !canGoForward());
        }
    }

    @Override
    public final void destroy() {
        b("destroy");
        super.destroy();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        return super.drawChild(canvas, view, j);
    }

    public final void e() {
        if (!this.c) {
            d7g a = d7g.a(this);
            ba4 c = ba4.c();
            if (a == null) {
                c.getClass();
            } else {
                if (((HashMap) c.d) == null) {
                    c.d = new HashMap();
                }
                if (!TextUtils.isEmpty(a.b)) {
                    ((HashMap) c.d).put(a.b, a);
                    c.d();
                    c.e();
                }
            }
            u11 u11Var = this.e;
            if (u11Var != null && a != null) {
                u11Var.d = a;
                p4h.c(u11Var);
            }
        }
    }

    public final void f(ww0 ww0Var, vw0 vw0Var) {
        boolean z;
        b("setContainers(" + ww0Var + ", " + vw0Var + ")");
        if (this.U == null && ww0Var != null) {
            z = true;
        } else {
            z = false;
        }
        this.U = ww0Var;
        this.a0 = vw0Var;
        if (z && !this.c) {
            c("window.__tg__postBackgroundChange && window.__tg__postBackgroundChange()");
        }
    }

    @Override
    public Bitmap getFavicon() {
        if (this.h) {
            return null;
        }
        return this.S;
    }

    public String getOpenURL() {
        return this.d;
    }

    public float getScrollProgress() {
        float max = Math.max(1, computeVerticalScrollRange() - computeVerticalScrollExtent());
        if (max <= getHeight()) {
            return 0.0f;
        }
        return Utilities.l(getScrollY() / max);
    }

    public int getSearchCount() {
        return this.L;
    }

    public int getSearchIndex() {
        return this.K;
    }

    @Override
    public String getTitle() {
        return this.O;
    }

    @Override
    public String getUrl() {
        if (this.I) {
            return this.H;
        }
        return super.getUrl();
    }

    @Override
    public final void goBack() {
        b("goBack");
        super.goBack();
    }

    @Override
    public final void goForward() {
        b("goForward");
        super.goForward();
    }

    @Override
    public final void loadData(String str, String str2, String str3) {
        this.d = null;
        StringBuilder o = loa.o("loadData ", str, " ", str2, " ");
        o.append(str3);
        b(o.toString());
        super.loadData(str, str2, str3);
    }

    @Override
    public final void loadDataWithBaseURL(String str, String str2, String str3, String str4, String str5) {
        this.d = null;
        StringBuilder o = loa.o("loadDataWithBaseURL ", str, " ", str2, " ");
        dd8.r(o, str3, " ", str4, " ");
        o.append(str5);
        b(o.toString());
        super.loadDataWithBaseURL(str, str2, str3, str4, str5);
    }

    @Override
    public final void loadUrl(String str, Map map) {
        sy0 sy0Var = this.J;
        if (sy0Var != null) {
            sy0Var.dismiss();
            this.J = null;
        }
        if (!this.c) {
            a(ba4.c().b(pm.L0(str, true)));
        }
        this.d = str;
        String X = ww0.X(str);
        b("loadUrl " + X + " " + map);
        super.loadUrl(X, map);
        ww0 ww0Var = this.U;
        if (ww0Var != null) {
            ww0Var.G(!super.canGoBack(), !canGoForward());
        }
    }

    @Override
    public final void onAttachedToWindow() {
        b("attached");
        pm.u(getContext(), true);
        super.onAttachedToWindow();
    }

    @Override
    public final boolean onCheckIsTextEditor() {
        ww0 ww0Var = this.U;
        if (ww0Var == null) {
            b("onCheckIsTextEditor: no container");
            return false;
        }
        boolean isFocusable = ww0Var.isFocusable();
        b("onCheckIsTextEditor: " + isFocusable);
        return isFocusable;
    }

    @Override
    public final void onDetachedFromWindow() {
        b("detached");
        pm.u(getContext(), false);
        super.onDetachedFromWindow();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 1073741824));
    }

    @Override
    public final void onPause() {
        b("onPause");
        super.onPause();
    }

    @Override
    public final void onResume() {
        b("onResume");
        super.onResume();
    }

    @Override
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        vw0 vw0Var = this.a0;
        if (vw0Var != null) {
            getScrollX();
            getScrollY();
            ((k) ((jt2) vw0Var).b).P.d0();
        }
        getScrollX();
        getScrollY();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.U != null && motionEvent.getAction() == 0) {
            this.U.T = System.currentTimeMillis();
            if (this.U.T0 == null) {
                getSettings().setMediaPlaybackRequiresUserGesture(false);
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override
    public final void pauseTimers() {
        b("pauseTimers");
        super.pauseTimers();
    }

    @Override
    public final void postUrl(String str, byte[] bArr) {
        b("postUrl " + str + " " + bArr);
        super.postUrl(str, bArr);
    }

    @Override
    public final void reload() {
        CookieManager.getInstance().flush();
        b("reload");
        super.reload();
    }

    @Override
    public final void resumeTimers() {
        b("resumeTimers");
        super.resumeTimers();
    }

    public void setCloseListener(Runnable runnable) {
        this.b0 = runnable;
    }

    @Override
    public void setFocusable(int i) {
        b("setFocusable " + i);
        super.setFocusable(i);
    }

    @Override
    public void setFocusableInTouchMode(boolean z) {
        b("setFocusableInTouchMode " + z);
        super.setFocusableInTouchMode(z);
    }

    @Override
    public void setFocusedByDefault(boolean z) {
        b("setFocusedByDefault " + z);
        super.setFocusedByDefault(z);
    }

    public void setScrollProgress(float f) {
        setScrollY((int) (f * Math.max(1, computeVerticalScrollRange() - computeVerticalScrollExtent())));
    }

    @Override
    public void setScrollX(int i) {
        super.setScrollX(i);
    }

    @Override
    public void setScrollY(int i) {
        super.setScrollY(i);
    }

    public void setTitle(String str) {
        this.O = str;
    }

    @Override
    public final void stopLoading() {
        b("stopLoading");
        super.stopLoading();
    }

    @Override
    public final void stopNestedScroll() {
        b("stopNestedScroll");
        super.stopNestedScroll();
    }

    @Override
    public void setFocusable(boolean z) {
        b("setFocusable " + z);
        super.setFocusable(z);
    }

    @Override
    public final void loadUrl(String str) {
        sy0 sy0Var = this.J;
        if (sy0Var != null) {
            sy0Var.dismiss();
            this.J = null;
        }
        if (!this.c) {
            a(ba4.c().b(pm.L0(str, true)));
        }
        this.d = str;
        String X = ww0.X(str);
        b("loadUrl " + X);
        super.loadUrl(X);
        ww0 ww0Var = this.U;
        if (ww0Var != null) {
            ww0Var.G(!super.canGoBack(), !canGoForward());
        }
    }
}
