package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.webkit.CookieManager;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.FrameLayout;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.SerializedData;
import org.telegram.ui.ActionBar.e;
public final class o8g extends e {
    public WebView a;
    public t7 b;
    public ex2 c;
    public final String d;
    public final String e;
    public final String f;
    public final String h;
    public final z77 n;
    public final String r;
    public o6a s;

    public o8g(String str, String str2, String str3, String str4, z77 z77Var) {
        super(null);
        String i;
        this.s = new o6a(this, (byte) 25);
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.n = z77Var;
        this.r = str4;
        StringBuilder sb = new StringBuilder("https://");
        sb.append(gg7.w1(this.currentAccount).S2);
        sb.append("/");
        sb.append(str2);
        if (TextUtils.isEmpty(str4)) {
            i = "";
        } else {
            i = c50.i("?game=", str4);
        }
        sb.append(i);
        this.h = sb.toString();
    }

    public static void f0(String str, z77 z77Var, Activity activity, String str2, String str3) {
        String str4;
        String str5;
        try {
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("botshare", 0);
            String string = sharedPreferences.getString(String.valueOf(z77Var.j1()), null);
            String str6 = "";
            if (string == null) {
                str4 = "";
            } else {
                str4 = string;
            }
            StringBuilder sb = new StringBuilder(str4);
            StringBuilder sb2 = new StringBuilder("tgShareScoreUrl=" + URLEncoder.encode("tgb://share_game_score?hash=", "UTF-8"));
            if (string == null) {
                char[] cArr = {'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z'};
                for (int i = 0; i < 20; i++) {
                    sb.append(cArr[Utilities.b.nextInt(52)]);
                }
            }
            sb2.append((CharSequence) sb);
            int indexOf = str.indexOf(35);
            if (indexOf < 0) {
                str5 = str + "#" + ((Object) sb2);
            } else {
                String substring = str.substring(indexOf + 1);
                if (substring.indexOf(61) < 0 && substring.indexOf(63) < 0) {
                    if (substring.length() > 0) {
                        str5 = str + "?" + ((Object) sb2);
                    } else {
                        str5 = str + ((Object) sb2);
                    }
                } else {
                    str5 = str + "&" + ((Object) sb2);
                }
            }
            SharedPreferences.Editor edit = sharedPreferences.edit();
            edit.putInt(((Object) sb) + "_date", (int) (System.currentTimeMillis() / 1000));
            SerializedData serializedData = new SerializedData(z77Var.k.getObjectSize());
            z77Var.k.serializeToStream(serializedData);
            edit.putString(((Object) sb) + "_m", Utilities.f(serializedData.toByteArray()));
            String str7 = ((Object) sb) + "_link";
            StringBuilder sb3 = new StringBuilder();
            sb3.append("https://");
            sb3.append(gg7.w1(z77Var.K1).S2);
            sb3.append("/");
            sb3.append(str3);
            if (!TextUtils.isEmpty(str2)) {
                str6 = "?game=" + str2;
            }
            sb3.append(str6);
            edit.putString(str7, sb3.toString());
            edit.commit();
            j4h.q(activity, str5, false);
            serializedData.cleanup();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ave.C7));
        hashSet.add(Integer.valueOf(ave.B7));
        hashSet.add(Integer.valueOf(ave.X5));
        hashSet.add(Integer.valueOf(ave.y7));
        hashSet.add(Integer.valueOf(ave.x7));
        hashSet.add(Integer.valueOf(ave.n8));
        hashSet.add(Integer.valueOf(ave.u8));
        hashSet.add(Integer.valueOf(ave.p8));
        hashSet.add(Integer.valueOf(ave.m8));
    }

    @Override
    public final View createView(Context context) {
        this.actionBar.setBackButtonImage(2131231249);
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setActionBarMenuOnItemClick(new u4f(this, (byte) 10));
        t6 y = this.actionBar.y();
        this.b = y.f(1, 2131232758, pm.M(54.0f));
        y.a(0, 2131231253).e(2, 2131232280, rf6.M0(2131747328, null));
        this.actionBar.setTitle(this.f);
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        aVar.setSubtitle("@" + this.e);
        ex2 ex2Var = new ex2(context, 1);
        this.c = ex2Var;
        this.b.addView(ex2Var, g2i.c(-1.0f, -1));
        this.c.setAlpha(0.0f);
        this.c.setScaleX(0.1f);
        this.c.setScaleY(0.1f);
        this.c.setVisibility(4);
        pm.u(context, true);
        WebView webView = new WebView(context);
        this.a = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        this.a.getSettings().setDomStorageEnabled(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.a.setLayerType(2, null);
        this.a.getSettings().setLayoutAlgorithm(WebSettings.LayoutAlgorithm.TEXT_AUTOSIZING);
        this.a.getSettings().setMediaPlaybackRequiresUserGesture(false);
        this.a.getSettings().setMixedContentMode(0);
        CookieManager.getInstance().setAcceptThirdPartyCookies(this.a, true);
        this.a.addJavascriptInterface(new n8g(this), "TelegramWebviewProxy");
        this.a.setWebViewClient(new aw(this, (byte) 4));
        frameLayout.addView(this.a, g2i.c(-1.0f, -1));
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new dwe(this.actionBar, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.A8));
        arrayList.add(new dwe(this.actionBar, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.y8));
        arrayList.add(new dwe(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.z8));
        return arrayList;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        pm.u(getParentActivity(), false);
        pm.r(this.s);
        this.a.setLayerType(0, null);
        this.s = null;
        try {
            ViewParent parent = this.a.getParent();
            if (parent != null) {
                ((FrameLayout) parent).removeView(this.a);
            }
            this.a.stopLoading();
            this.a.loadUrl("about:blank");
            this.a.destroy();
            this.a = null;
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        pm.r(this.s);
        this.s.run();
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null) {
                aVar.M(ave.v0(null, ave.A8, false), false);
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        WebView webView;
        if (z && !z2 && (webView = this.a) != null) {
            webView.loadUrl(this.d);
        }
    }
}
