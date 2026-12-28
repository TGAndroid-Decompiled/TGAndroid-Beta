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
public final class cx0 extends WebView {
    public static final int c0 = 0;
    public String H;
    public boolean I;
    public dz0 J;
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
    public hx0 U;
    public boolean V;
    public p77 W;
    public final int a;
    public gx0 a0;
    public boolean b;
    public Runnable b0;
    public final boolean c;
    public String d;
    public f21 e;
    public cx0 f;
    public boolean h;
    public String n;
    public String r;
    public boolean s;
    public boolean w;
    public int x;
    public int y;

    public cx0(Context context, boolean z, long j) {
        super(context);
        int i = hx0.V0;
        hx0.V0 = i + 1;
        this.a = i;
        this.H = "about:blank";
        this.T = new HashMap();
        this.c = z;
        b("created new webview " + this);
        setOnLongClickListener(new ow0(this));
        setWebViewClient(new qw0(this, z, context));
        setWebChromeClient(new zw0(this, context, z, j));
        setFindListener(new ax0(this));
        if (!z) {
            setDownloadListener(new bx0(this));
        }
    }

    public final void a(ovf ovfVar) {
        kw0 kw0Var;
        if (ovfVar != null) {
            hx0 hx0Var = this.U;
            boolean z = false;
            if (hx0Var != null && (kw0Var = hx0Var.c) != null) {
                int i = ovfVar.e;
                if (i != 0) {
                    kw0Var.W(i, true);
                    this.s = true;
                }
                int i2 = ovfVar.f;
                if (i2 != 0) {
                    this.U.c.W(i2, false);
                    this.w = true;
                } else {
                    i2 = -1;
                }
                Bitmap bitmap = ovfVar.i;
                if (bitmap != null) {
                    hx0 hx0Var2 = this.U;
                    this.S = bitmap;
                    hx0Var2.getClass();
                    this.Q = true;
                }
                if (!TextUtils.isEmpty(ovfVar.d)) {
                    String str = ovfVar.d;
                    this.r = str;
                    hx0 hx0Var3 = this.U;
                    this.O = str;
                    hx0Var3.F();
                    z = true;
                }
                if (fna.q0) {
                    setBackgroundColor(i2);
                }
            }
            if (!z) {
                setTitle(null);
                hx0 hx0Var4 = this.U;
                if (hx0Var4 != null) {
                    hx0Var4.F();
                }
            }
        }
    }

    public final void b(String str) {
        tg4.b("[webview] #" + this.a + " " + str);
    }

    public final void c(String str) {
        evaluateJavascript(str, new Object());
    }

    @Override
    public final void clearHistory() {
        b("clearHistory");
        super.clearHistory();
    }

    public final void d(String str, ovf ovfVar) {
        dz0 dz0Var = this.J;
        if (dz0Var != null) {
            dz0Var.dismiss();
            this.J = null;
        }
        a(ovfVar);
        this.d = str;
        String X = hx0.X(str);
        b("loadUrl " + X + " with cached meta");
        super.loadUrl(X);
        hx0 hx0Var = this.U;
        if (hx0Var != null) {
            hx0Var.G(!super.canGoBack(), !canGoForward());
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
            ovf a = ovf.a(this);
            bc4 c = bc4.c();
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
            f21 f21Var = this.e;
            if (f21Var != null && a != null) {
                f21Var.d = a;
                vsg.c(f21Var);
            }
        }
    }

    public final void f(hx0 hx0Var, gx0 gx0Var) {
        boolean z;
        b("setContainers(" + hx0Var + ", " + gx0Var + ")");
        if (this.U == null && hx0Var != null) {
            z = true;
        } else {
            z = false;
        }
        this.U = hx0Var;
        this.a0 = gx0Var;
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
        StringBuilder n = emb.n("loadData ", str, " ", str2, " ");
        n.append(str3);
        b(n.toString());
        super.loadData(str, str2, str3);
    }

    @Override
    public final void loadDataWithBaseURL(String str, String str2, String str3, String str4, String str5) {
        this.d = null;
        StringBuilder n = emb.n("loadDataWithBaseURL ", str, " ", str2, " ");
        ss6.x(n, str3, " ", str4, " ");
        n.append(str5);
        b(n.toString());
        super.loadDataWithBaseURL(str, str2, str3, str4, str5);
    }

    @Override
    public final void loadUrl(String str, Map map) {
        dz0 dz0Var = this.J;
        if (dz0Var != null) {
            dz0Var.dismiss();
            this.J = null;
        }
        if (!this.c) {
            a(bc4.c().b(nm.L0(str, true)));
        }
        this.d = str;
        String X = hx0.X(str);
        b("loadUrl " + X + " " + map);
        super.loadUrl(X, map);
        hx0 hx0Var = this.U;
        if (hx0Var != null) {
            hx0Var.G(!super.canGoBack(), !canGoForward());
        }
    }

    @Override
    public final void onAttachedToWindow() {
        b("attached");
        nm.u(getContext(), true);
        super.onAttachedToWindow();
    }

    @Override
    public final boolean onCheckIsTextEditor() {
        hx0 hx0Var = this.U;
        if (hx0Var == null) {
            b("onCheckIsTextEditor: no container");
            return false;
        }
        boolean isFocusable = hx0Var.isFocusable();
        b("onCheckIsTextEditor: " + isFocusable);
        return isFocusable;
    }

    @Override
    public final void onDetachedFromWindow() {
        b("detached");
        nm.u(getContext(), false);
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
        gx0 gx0Var = this.a0;
        if (gx0Var != null) {
            getScrollX();
            getScrollY();
            ((k) ((i75) gx0Var).b).P.d0();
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
        dz0 dz0Var = this.J;
        if (dz0Var != null) {
            dz0Var.dismiss();
            this.J = null;
        }
        if (!this.c) {
            a(bc4.c().b(nm.L0(str, true)));
        }
        this.d = str;
        String X = hx0.X(str);
        b("loadUrl " + X);
        super.loadUrl(X);
        hx0 hx0Var = this.U;
        if (hx0Var != null) {
            hx0Var.G(!super.canGoBack(), !canGoForward());
        }
    }
}
