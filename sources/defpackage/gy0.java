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
import org.telegram.ui.m;
public final class gy0 extends WebView {
    public static final int c0 = 0;
    public String H;
    public boolean I;
    public h01 J;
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
    public ly0 U;
    public boolean V;
    public ef9 W;
    public final int a;
    public ky0 a0;
    public boolean b;
    public Runnable b0;
    public final boolean c;
    public String d;
    public l31 e;
    public gy0 f;
    public boolean h;
    public String n;
    public String r;
    public boolean s;
    public boolean w;
    public int x;
    public int y;

    public gy0(Context context, boolean z, long j) {
        super(context);
        int i = ly0.V0;
        ly0.V0 = i + 1;
        this.a = i;
        this.H = "about:blank";
        this.T = new HashMap();
        this.c = z;
        b("created new webview " + this);
        setOnLongClickListener(new sx0(this));
        setWebViewClient(new ux0(this, z, context));
        setWebChromeClient(new dy0(this, context, z, j));
        setFindListener(new ey0(this));
        if (!z) {
            setDownloadListener(new fy0(this));
        }
    }

    public final void a(qkd qkdVar) {
        ox0 ox0Var;
        if (qkdVar != null) {
            ly0 ly0Var = this.U;
            boolean z = false;
            if (ly0Var != null && (ox0Var = ly0Var.c) != null) {
                int i = qkdVar.e;
                if (i != 0) {
                    ox0Var.o(i, true);
                    this.s = true;
                }
                int i2 = qkdVar.f;
                if (i2 != 0) {
                    this.U.c.o(i2, false);
                    this.w = true;
                } else {
                    i2 = -1;
                }
                Bitmap bitmap = qkdVar.i;
                if (bitmap != null) {
                    ly0 ly0Var2 = this.U;
                    this.S = bitmap;
                    ly0Var2.getClass();
                    this.Q = true;
                }
                if (!TextUtils.isEmpty(qkdVar.d)) {
                    String str = qkdVar.d;
                    this.r = str;
                    ly0 ly0Var3 = this.U;
                    this.O = str;
                    ly0Var3.F();
                    z = true;
                }
                if (xwa.q0) {
                    setBackgroundColor(i2);
                }
            }
            if (!z) {
                setTitle(null);
                ly0 ly0Var4 = this.U;
                if (ly0Var4 != null) {
                    ly0Var4.F();
                }
            }
        }
    }

    public final void b(String str) {
        rk4.b("[webview] #" + this.a + " " + str);
    }

    public final void c(String str) {
        evaluateJavascript(str, new Object());
    }

    @Override
    public final void clearHistory() {
        b("clearHistory");
        super.clearHistory();
    }

    public final void d(String str, qkd qkdVar) {
        h01 h01Var = this.J;
        if (h01Var != null) {
            h01Var.dismiss();
            this.J = null;
        }
        a(qkdVar);
        this.d = str;
        String X = ly0.X(str);
        b("loadUrl " + X + " with cached meta");
        super.loadUrl(X);
        ly0 ly0Var = this.U;
        if (ly0Var != null) {
            ly0Var.G(!super.canGoBack(), !canGoForward());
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
            qkd a = qkd.a(this);
            wf4 c = wf4.c();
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
            l31 l31Var = this.e;
            if (l31Var != null && a != null) {
                l31Var.d = a;
                ohe.c(l31Var);
            }
        }
    }

    public final void f(ly0 ly0Var, ky0 ky0Var) {
        boolean z;
        b("setContainers(" + ly0Var + ", " + ky0Var + ")");
        if (this.U == null && ly0Var != null) {
            z = true;
        } else {
            z = false;
        }
        this.U = ly0Var;
        this.a0 = ky0Var;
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
        StringBuilder m = bxb.m("loadData ", str, " ", str2, " ");
        m.append(str3);
        b(m.toString());
        super.loadData(str, str2, str3);
    }

    @Override
    public final void loadDataWithBaseURL(String str, String str2, String str3, String str4, String str5) {
        this.d = null;
        StringBuilder m = bxb.m("loadDataWithBaseURL ", str, " ", str2, " ");
        jz6.w(m, str3, " ", str4, " ");
        m.append(str5);
        b(m.toString());
        super.loadDataWithBaseURL(str, str2, str3, str4, str5);
    }

    @Override
    public final void loadUrl(String str, Map map) {
        h01 h01Var = this.J;
        if (h01Var != null) {
            h01Var.dismiss();
            this.J = null;
        }
        if (!this.c) {
            a(wf4.c().b(cn.L0(str, true)));
        }
        this.d = str;
        String X = ly0.X(str);
        b("loadUrl " + X + " " + map);
        super.loadUrl(X, map);
        ly0 ly0Var = this.U;
        if (ly0Var != null) {
            ly0Var.G(!super.canGoBack(), !canGoForward());
        }
    }

    @Override
    public final void onAttachedToWindow() {
        b("attached");
        cn.u(getContext(), true);
        super.onAttachedToWindow();
    }

    @Override
    public final boolean onCheckIsTextEditor() {
        ly0 ly0Var = this.U;
        if (ly0Var == null) {
            b("onCheckIsTextEditor: no container");
            return false;
        }
        boolean isFocusable = ly0Var.isFocusable();
        b("onCheckIsTextEditor: " + isFocusable);
        return isFocusable;
    }

    @Override
    public final void onDetachedFromWindow() {
        b("detached");
        cn.u(getContext(), false);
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
        ky0 ky0Var = this.a0;
        if (ky0Var != null) {
            getScrollX();
            getScrollY();
            ((m) ((m3a) ky0Var).b).P.d0();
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
        h01 h01Var = this.J;
        if (h01Var != null) {
            h01Var.dismiss();
            this.J = null;
        }
        if (!this.c) {
            a(wf4.c().b(cn.L0(str, true)));
        }
        this.d = str;
        String X = ly0.X(str);
        b("loadUrl " + X);
        super.loadUrl(X);
        ly0 ly0Var = this.U;
        if (ly0Var != null) {
            ly0Var.G(!super.canGoBack(), !canGoForward());
        }
    }
}
