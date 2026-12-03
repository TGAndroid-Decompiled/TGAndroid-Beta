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
public final class lw0 extends WebView {
    public static final int W = 0;
    public String E;
    public boolean F;
    public ly0 G;
    public int H;
    public int I;
    public Runnable J;
    public boolean K;
    public String L;
    public String M;
    public boolean N;
    public boolean O;
    public Bitmap P;
    public final HashMap Q;
    public pw0 R;
    public boolean S;
    public gw8 T;
    public ow0 U;
    public Runnable V;
    public final int a;
    public boolean b;
    public final boolean c;
    public String d;
    public m11 e;
    public lw0 f;
    public boolean h;
    public String n;
    public String r;
    public boolean s;
    public boolean w;
    public int x;
    public int y;

    public lw0(Context context, boolean z, long j) {
        super(context);
        int i = pw0.S0;
        pw0.S0 = i + 1;
        this.a = i;
        this.E = "about:blank";
        this.Q = new HashMap();
        this.c = z;
        b("created new webview " + this);
        setOnLongClickListener(new xv0(this));
        setWebViewClient(new zv0(this, z, context));
        setWebChromeClient(new iw0(this, context, z, j));
        setFindListener(new jw0(this));
        if (!z) {
            setDownloadListener(new kw0(this));
        }
    }

    public final void a(o4d o4dVar) {
        tv0 tv0Var;
        if (o4dVar != null) {
            pw0 pw0Var = this.R;
            boolean z = false;
            if (pw0Var != null && (tv0Var = pw0Var.c) != null) {
                int i = o4dVar.e;
                if (i != 0) {
                    tv0Var.o(i, true);
                    this.s = true;
                }
                int i2 = o4dVar.f;
                if (i2 != 0) {
                    this.R.c.o(i2, false);
                    this.w = true;
                } else {
                    i2 = -1;
                }
                Bitmap bitmap = o4dVar.i;
                if (bitmap != null) {
                    pw0 pw0Var2 = this.R;
                    this.P = bitmap;
                    pw0Var2.getClass();
                    this.N = true;
                }
                if (!TextUtils.isEmpty(o4dVar.d)) {
                    String str = o4dVar.d;
                    this.r = str;
                    pw0 pw0Var3 = this.R;
                    this.L = str;
                    pw0Var3.F();
                    z = true;
                }
                if (mka.r0) {
                    setBackgroundColor(i2);
                }
            }
            if (!z) {
                setTitle(null);
                pw0 pw0Var4 = this.R;
                if (pw0Var4 != null) {
                    pw0Var4.F();
                }
            }
        }
    }

    public final void b(String str) {
        ve4.b("[webview] #" + this.a + " " + str);
    }

    public final void c(String str) {
        evaluateJavascript(str, new Object());
    }

    @Override
    public final void clearHistory() {
        b("clearHistory");
        super.clearHistory();
    }

    public final void d(String str, o4d o4dVar) {
        ly0 ly0Var = this.G;
        if (ly0Var != null) {
            ly0Var.dismiss();
            this.G = null;
        }
        a(o4dVar);
        this.d = str;
        String X = pw0.X(str);
        b("loadUrl " + X + " with cached meta");
        super.loadUrl(X);
        pw0 pw0Var = this.R;
        if (pw0Var != null) {
            pw0Var.G(!super.canGoBack(), !canGoForward());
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
            o4d a = o4d.a(this);
            ka4 c = ka4.c();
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
            m11 m11Var = this.e;
            if (m11Var != null && a != null) {
                m11Var.d = a;
                x0e.c(m11Var);
            }
        }
    }

    public final void f(pw0 pw0Var, ow0 ow0Var) {
        boolean z;
        b("setContainers(" + pw0Var + ", " + ow0Var + ")");
        if (this.R == null && pw0Var != null) {
            z = true;
        } else {
            z = false;
        }
        this.R = pw0Var;
        this.U = ow0Var;
        if (z && !this.c) {
            c("window.__tg__postBackgroundChange && window.__tg__postBackgroundChange()");
        }
    }

    @Override
    public Bitmap getFavicon() {
        if (this.h) {
            return null;
        }
        return this.P;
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
        return this.I;
    }

    public int getSearchIndex() {
        return this.H;
    }

    @Override
    public String getTitle() {
        return this.L;
    }

    @Override
    public String getUrl() {
        if (this.F) {
            return this.E;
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
        StringBuilder l = zzb.l("loadData ", str, " ", str2, " ");
        l.append(str3);
        b(l.toString());
        super.loadData(str, str2, str3);
    }

    @Override
    public final void loadDataWithBaseURL(String str, String str2, String str3, String str4, String str5) {
        this.d = null;
        StringBuilder l = zzb.l("loadDataWithBaseURL ", str, " ", str2, " ");
        x07.u(l, str3, " ", str4, " ");
        l.append(str5);
        b(l.toString());
        super.loadDataWithBaseURL(str, str2, str3, str4, str5);
    }

    @Override
    public final void loadUrl(String str, Map map) {
        ly0 ly0Var = this.G;
        if (ly0Var != null) {
            ly0Var.dismiss();
            this.G = null;
        }
        if (!this.c) {
            a(ka4.c().b(pl.K0(str, true)));
        }
        this.d = str;
        String X = pw0.X(str);
        b("loadUrl " + X + " " + map);
        super.loadUrl(X, map);
        pw0 pw0Var = this.R;
        if (pw0Var != null) {
            pw0Var.G(!super.canGoBack(), !canGoForward());
        }
    }

    @Override
    public final void onAttachedToWindow() {
        b("attached");
        pl.u(getContext(), true);
        super.onAttachedToWindow();
    }

    @Override
    public final boolean onCheckIsTextEditor() {
        pw0 pw0Var = this.R;
        if (pw0Var == null) {
            b("onCheckIsTextEditor: no container");
            return false;
        }
        boolean isFocusable = pw0Var.isFocusable();
        b("onCheckIsTextEditor: " + isFocusable);
        return isFocusable;
    }

    @Override
    public final void onDetachedFromWindow() {
        b("detached");
        pl.u(getContext(), false);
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
        ow0 ow0Var = this.U;
        if (ow0Var != null) {
            getScrollX();
            getScrollY();
            ((m) ((ls9) ow0Var).b).M.d0();
        }
        getScrollX();
        getScrollY();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.R != null && motionEvent.getAction() == 0) {
            this.R.Q = System.currentTimeMillis();
            if (this.R.Q0 == null) {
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
        this.V = runnable;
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
        this.L = str;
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
        ly0 ly0Var = this.G;
        if (ly0Var != null) {
            ly0Var.dismiss();
            this.G = null;
        }
        if (!this.c) {
            a(ka4.c().b(pl.K0(str, true)));
        }
        this.d = str;
        String X = pw0.X(str);
        b("loadUrl " + X);
        super.loadUrl(X);
        pw0 pw0Var = this.R;
        if (pw0Var != null) {
            pw0Var.G(!super.canGoBack(), !canGoForward());
        }
    }
}
