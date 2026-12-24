package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.CookieManager;
import android.webkit.WebStorage;
import android.webkit.WebView;
import android.widget.LinearLayout;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_account_deleteWebBrowserSettingsExceptions;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class ubd extends lmc implements tw7 {
    public lf8 e;
    public final ut f;
    public long h;
    public long n;
    public long r;
    public int s;
    public int w;

    public ubd(ut utVar) {
        this.f = utVar;
    }

    public static boolean d0(File file, Boolean bool) {
        boolean z;
        if (file == null || !file.exists()) {
            return false;
        }
        if (file.isDirectory()) {
            File[] listFiles = file.listFiles();
            if (listFiles != null) {
                z = true;
                for (File file2 : listFiles) {
                    if ((bool == null || bool.booleanValue() == file2.getName().startsWith("Cookies")) && !d0(file2, bool)) {
                        z = false;
                    }
                }
            } else {
                z = true;
            }
            if (z) {
                file.delete();
            }
        } else if (bool != null && bool.booleanValue() != file.getName().startsWith("Cookies")) {
            return false;
        } else {
            file.delete();
        }
        return true;
    }

    public static long e0(File file, Boolean bool) {
        long j = 0;
        if (file == null || !file.exists()) {
            return 0L;
        }
        if (file.isDirectory()) {
            File[] listFiles = file.listFiles();
            if (listFiles != null) {
                for (File file2 : listFiles) {
                    j += e0(file2, bool);
                }
                return j;
            }
        } else if (bool == null || bool.booleanValue() == file.getName().startsWith("Cookies")) {
            return file.length();
        }
        return 0L;
    }

    @Override
    public final void Z(ArrayList arrayList, jmc jmcVar) {
        String str;
        ArrayList<TL_account.WebDomainException> arrayList2;
        ArrayList<TL_account.WebDomainException> arrayList3;
        boolean T2 = getMessagesController().T2();
        arrayList.size();
        String M0 = wi6.M0(2131752832, null);
        ykc ykcVar = new ykc(9);
        ykcVar.d = 1;
        ykcVar.m = M0;
        ykcVar.N(T2);
        arrayList.add(ykcVar);
        arrayList.add(ykc.E(wi6.M0(2131752831, null)));
        int i = 0;
        if (!T2) {
            getMessagesController().V2();
            ykc i2 = ykc.i(17, wi6.M0(2131742308, null));
            i2.N(getMessagesController().V2());
            arrayList.add(i2);
            arrayList.add(ykc.E(wi6.M0(2131742307, null)));
            arrayList.add(ykc.v(wi6.M0(2131752840, null)));
            arrayList.size();
            lf8 lf8Var = this.e;
            String M02 = wi6.M0(2131752824, null);
            ykc ykcVar2 = new ykc(3);
            ykcVar2.d = 16;
            ykcVar2.H = lf8Var;
            ykcVar2.m = M02;
            ykcVar2.r = true;
            arrayList.add(ykcVar2);
            TL_account.TL_webBrowserSettings tL_webBrowserSettings = getMessagesController().s5;
            if (tL_webBrowserSettings == null) {
                arrayList3 = new ArrayList<>();
            } else {
                arrayList3 = tL_webBrowserSettings.inapp_exceptions;
            }
            int size = arrayList3.size();
            while (i < size) {
                TL_account.WebDomainException webDomainException = arrayList3.get(i);
                i++;
                TL_account.WebDomainException webDomainException2 = webDomainException;
                String str2 = webDomainException2.domain;
                String str3 = webDomainException2.title;
                long j = webDomainException2.favicon;
                int i3 = sbd.b;
                ykc M = ykc.M(sbd.class);
                M.m = str2;
                M.o = str3;
                M.C = j;
                arrayList.add(M);
            }
            arrayList.add(ykc.E(wi6.M0(2131752841, null)));
            if (!arrayList3.isEmpty()) {
                arrayList.size();
                ykc e = ykc.e(5, wi6.M0(2131752823, null));
                e.s = true;
                arrayList.add(e);
                arrayList.add(ykc.E(null));
                return;
            }
            return;
        }
        arrayList.size();
        String M03 = wi6.M0(2131752837, null);
        long j2 = this.n;
        String str4 = "";
        if (j2 <= 0) {
            str = "";
        } else {
            str = bm.j0(j2, false, false);
        }
        arrayList.add(ykc.d(3, 2131231788, M03, str));
        arrayList.size();
        String M04 = wi6.M0(2131752839, null);
        long j3 = this.h;
        if (j3 > 0) {
            str4 = bm.j0(j3, false, false);
        }
        arrayList.add(ykc.d(2, 2131231787, M04, str4));
        arrayList.add(ykc.E(wi6.M0(2131752835, null)));
        if (this.r > 0) {
            arrayList.size();
            arrayList.add(ykc.c(9, 2131231789, wi6.M0(2131752825, null)));
            arrayList.size();
            arrayList.add(ykc.d(7, 2131231787, wi6.M0(2131752830, null), wi6.H(',', "BrowserSettingsHistoryPages", (int) this.r)));
            arrayList.add(ykc.E(null));
        }
        arrayList.add(ykc.v(wi6.M0(2131752821, null)));
        arrayList.size();
        lf8 lf8Var2 = this.e;
        String M05 = wi6.M0(2131752824, null);
        ykc ykcVar3 = new ykc(3);
        ykcVar3.d = 15;
        ykcVar3.H = lf8Var2;
        ykcVar3.m = M05;
        ykcVar3.r = true;
        arrayList.add(ykcVar3);
        TL_account.TL_webBrowserSettings tL_webBrowserSettings2 = getMessagesController().s5;
        if (tL_webBrowserSettings2 == null) {
            arrayList2 = new ArrayList<>();
        } else {
            arrayList2 = tL_webBrowserSettings2.external_exceptions;
        }
        int size2 = arrayList2.size();
        int i4 = 0;
        while (i4 < size2) {
            TL_account.WebDomainException webDomainException3 = arrayList2.get(i4);
            i4++;
            TL_account.WebDomainException webDomainException4 = webDomainException3;
            String str5 = webDomainException4.domain;
            String str6 = webDomainException4.title;
            long j4 = webDomainException4.favicon;
            int i5 = sbd.b;
            ykc M2 = ykc.M(sbd.class);
            M2.m = str5;
            M2.o = str6;
            M2.C = j4;
            arrayList.add(M2);
        }
        arrayList.add(ykc.E(wi6.M0(2131752822, null)));
        if (!arrayList2.isEmpty()) {
            arrayList.size();
            ykc e2 = ykc.e(5, wi6.M0(2131752823, null));
            e2.s = true;
            arrayList.add(e2);
            arrayList.add(ykc.E(null));
        }
        arrayList.size();
        arrayList.add(ykc.d(6, 2131232368, wi6.M0(2131745389, null), x6a.a().a));
        arrayList.add(ykc.E(wi6.M0(2131752817, null)));
        boolean z = l21.a;
    }

    @Override
    public final CharSequence a0() {
        return wi6.M0(2131752816, null);
    }

    @Override
    public final void b0(ykc ykcVar, View view) {
        View view2;
        int i;
        int i2;
        boolean z;
        int i3;
        int i4 = ykcVar.d;
        if (i4 == 12) {
            hqa.K();
            ((kxb) view).setChecked(hqa.q0);
        } else if (i4 == 13) {
            hqa.r0 = !hqa.r0;
            SharedPreferences.Editor edit = pk7.e1().edit();
            edit.putBoolean("onlyLocalInstantView", hqa.r0);
            edit.apply();
            ((kxb) view).setChecked(hqa.r0);
        } else if (i4 == 17) {
            boolean z2 = !getMessagesController().V2();
            pk7 messagesController = getMessagesController();
            TL_account.TL_webBrowserSettings tL_webBrowserSettings = messagesController.s5;
            if (tL_webBrowserSettings != null) {
                messagesController.M5(tL_webBrowserSettings.open_external_browser, z2);
            }
            ((kxb) view).setChecked(z2);
            this.a.g3.O(true);
        } else if (i4 == 1) {
            pk7 messagesController2 = getMessagesController();
            TL_account.TL_webBrowserSettings tL_webBrowserSettings2 = messagesController2.s5;
            if (tL_webBrowserSettings2 != null) {
                messagesController2.M5(!tL_webBrowserSettings2.open_external_browser, tL_webBrowserSettings2.display_close_button);
            }
            boolean T2 = getMessagesController().T2();
            kxb kxbVar = (kxb) view;
            kxbVar.setChecked(T2);
            if (T2) {
                i3 = p0c.Z5;
            } else {
                i3 = p0c.Y5;
            }
            kxbVar.b(p0c.v0(null, i3, false), T2);
            this.a.g3.O(true);
        } else if (i4 == 10) {
            pk7 messagesController3 = getMessagesController();
            TL_account.TL_webBrowserSettings tL_webBrowserSettings3 = messagesController3.s5;
            if (tL_webBrowserSettings3 != null) {
                messagesController3.M5(tL_webBrowserSettings3.open_external_browser, true);
            }
            this.a.g3.O(true);
        } else if (i4 == 11) {
            pk7 messagesController4 = getMessagesController();
            TL_account.TL_webBrowserSettings tL_webBrowserSettings4 = messagesController4.s5;
            if (tL_webBrowserSettings4 != null) {
                messagesController4.M5(tL_webBrowserSettings4.open_external_browser, false);
            }
            this.a.g3.O(true);
        } else {
            String str = "";
            if (i4 == 2) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                String M0 = wi6.M0(2131752839, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                if (this.h != 0) {
                    str = o40.l(new StringBuilder(" ("), bm.j0(this.h, false, false), ")");
                }
                deVar.U = wi6.a0(null, null, 2131752838, str);
                alertDialog$Builder.j(wi6.M0(2131752057, null), new vd(this) {
                    public final ubd b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void u(de deVar2, int i5) {
                        byte b = r2;
                        ubd ubdVar = this.b;
                        switch (b) {
                            case 0:
                                a.b.deleteDatabase("webview.db");
                                a.b.deleteDatabase("webviewCache.db");
                                WebStorage.getInstance().deleteAllData();
                                try {
                                    WebView webView = new WebView(ubdVar.getParentActivity());
                                    webView.clearCache(true);
                                    webView.clearHistory();
                                    webView.destroy();
                                } catch (Exception unused) {
                                }
                                try {
                                    File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file.exists()) {
                                        ubd.d0(file, Boolean.FALSE);
                                    }
                                } catch (Exception e) {
                                    zf4.g(e, true);
                                }
                                try {
                                    File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                    if (file2.exists()) {
                                        ubd.d0(file2, null);
                                    }
                                } catch (Exception e2) {
                                    zf4.g(e2, true);
                                }
                                eb4 c = eb4.c();
                                HashMap hashMap = (HashMap) c.d;
                                if (hashMap == null) {
                                    c.b = false;
                                    c.a = true;
                                    c.d = new HashMap();
                                } else {
                                    hashMap.clear();
                                }
                                c.e();
                                ubdVar.f0();
                                return;
                            case 1:
                                CookieManager cookieManager = CookieManager.getInstance();
                                cookieManager.removeAllCookies(null);
                                cookieManager.flush();
                                try {
                                    File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file3.exists()) {
                                        ubd.d0(file3, Boolean.TRUE);
                                    }
                                } catch (Exception e3) {
                                    zf4.g(e3, true);
                                }
                                ubdVar.f0();
                                return;
                            case 2:
                                try {
                                    g8e.c.clear();
                                    g8e.d.clear();
                                    File file4 = new File(uf4.B(4), "webhistory.dat");
                                    if (file4.exists()) {
                                        file4.delete();
                                    }
                                } catch (Exception e4) {
                                    zf4.g(e4, true);
                                }
                                ubdVar.r = 0L;
                                ubdVar.a.g3.O(true);
                                return;
                            default:
                                pk7 messagesController5 = ubdVar.getMessagesController();
                                TL_account.TL_webBrowserSettings tL_webBrowserSettings5 = messagesController5.s5;
                                if (tL_webBrowserSettings5 != null) {
                                    tL_webBrowserSettings5.open_external_browser = true;
                                    tL_webBrowserSettings5.display_close_button = true;
                                    tL_webBrowserSettings5.external_exceptions.clear();
                                    messagesController5.s5.inapp_exceptions.clear();
                                    messagesController5.h5(messagesController5.s5);
                                }
                                messagesController5.getConnectionsManager().sendRequestTyped(new TLMethod_account_deleteWebBrowserSettingsExceptions(), new tc((byte) 0), new yf7(messagesController5, (byte) 4));
                                ubdVar.a.g3.O(true);
                                return;
                        }
                    }
                });
                alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
            } else if (i4 == 3) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                String M02 = wi6.M0(2131752837, null);
                de deVar2 = alertDialog$Builder2.a;
                deVar2.S = M02;
                if (this.n != 0) {
                    str = o40.l(new StringBuilder(" ("), bm.j0(this.n, false, false), ")");
                }
                deVar2.U = wi6.a0(null, null, 2131752836, str);
                alertDialog$Builder2.j(wi6.M0(2131752057, null), new vd(this) {
                    public final ubd b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void u(de deVar22, int i5) {
                        byte b = r2;
                        ubd ubdVar = this.b;
                        switch (b) {
                            case 0:
                                a.b.deleteDatabase("webview.db");
                                a.b.deleteDatabase("webviewCache.db");
                                WebStorage.getInstance().deleteAllData();
                                try {
                                    WebView webView = new WebView(ubdVar.getParentActivity());
                                    webView.clearCache(true);
                                    webView.clearHistory();
                                    webView.destroy();
                                } catch (Exception unused) {
                                }
                                try {
                                    File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file.exists()) {
                                        ubd.d0(file, Boolean.FALSE);
                                    }
                                } catch (Exception e) {
                                    zf4.g(e, true);
                                }
                                try {
                                    File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                    if (file2.exists()) {
                                        ubd.d0(file2, null);
                                    }
                                } catch (Exception e2) {
                                    zf4.g(e2, true);
                                }
                                eb4 c = eb4.c();
                                HashMap hashMap = (HashMap) c.d;
                                if (hashMap == null) {
                                    c.b = false;
                                    c.a = true;
                                    c.d = new HashMap();
                                } else {
                                    hashMap.clear();
                                }
                                c.e();
                                ubdVar.f0();
                                return;
                            case 1:
                                CookieManager cookieManager = CookieManager.getInstance();
                                cookieManager.removeAllCookies(null);
                                cookieManager.flush();
                                try {
                                    File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file3.exists()) {
                                        ubd.d0(file3, Boolean.TRUE);
                                    }
                                } catch (Exception e3) {
                                    zf4.g(e3, true);
                                }
                                ubdVar.f0();
                                return;
                            case 2:
                                try {
                                    g8e.c.clear();
                                    g8e.d.clear();
                                    File file4 = new File(uf4.B(4), "webhistory.dat");
                                    if (file4.exists()) {
                                        file4.delete();
                                    }
                                } catch (Exception e4) {
                                    zf4.g(e4, true);
                                }
                                ubdVar.r = 0L;
                                ubdVar.a.g3.O(true);
                                return;
                            default:
                                pk7 messagesController5 = ubdVar.getMessagesController();
                                TL_account.TL_webBrowserSettings tL_webBrowserSettings5 = messagesController5.s5;
                                if (tL_webBrowserSettings5 != null) {
                                    tL_webBrowserSettings5.open_external_browser = true;
                                    tL_webBrowserSettings5.display_close_button = true;
                                    tL_webBrowserSettings5.external_exceptions.clear();
                                    messagesController5.s5.inapp_exceptions.clear();
                                    messagesController5.h5(messagesController5.s5);
                                }
                                messagesController5.getConnectionsManager().sendRequestTyped(new TLMethod_account_deleteWebBrowserSettingsExceptions(), new tc((byte) 0), new yf7(messagesController5, (byte) 4));
                                ubdVar.a.g3.O(true);
                                return;
                        }
                    }
                });
                alertDialog$Builder2.g(wi6.M0(2131752564, null), null);
                alertDialog$Builder2.c(-1);
                alertDialog$Builder2.o();
            } else if (i4 == 7) {
                ArrayList a = g8e.a(null);
                int size = a.size();
                long j = Long.MAX_VALUE;
                int i5 = 0;
                while (i5 < size) {
                    Object obj = a.get(i5);
                    i5++;
                    j = Math.min(j, ((t11) obj).b);
                }
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                String M03 = wi6.M0(2131752830, null);
                de deVar3 = alertDialog$Builder3.a;
                deVar3.S = M03;
                deVar3.U = wi6.a0(null, null, 2131752829, wi6.u(j / 1000, false));
                alertDialog$Builder3.j(wi6.M0(2131752057, null), new vd(this) {
                    public final ubd b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void u(de deVar22, int i52) {
                        byte b = r2;
                        ubd ubdVar = this.b;
                        switch (b) {
                            case 0:
                                a.b.deleteDatabase("webview.db");
                                a.b.deleteDatabase("webviewCache.db");
                                WebStorage.getInstance().deleteAllData();
                                try {
                                    WebView webView = new WebView(ubdVar.getParentActivity());
                                    webView.clearCache(true);
                                    webView.clearHistory();
                                    webView.destroy();
                                } catch (Exception unused) {
                                }
                                try {
                                    File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file.exists()) {
                                        ubd.d0(file, Boolean.FALSE);
                                    }
                                } catch (Exception e) {
                                    zf4.g(e, true);
                                }
                                try {
                                    File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                    if (file2.exists()) {
                                        ubd.d0(file2, null);
                                    }
                                } catch (Exception e2) {
                                    zf4.g(e2, true);
                                }
                                eb4 c = eb4.c();
                                HashMap hashMap = (HashMap) c.d;
                                if (hashMap == null) {
                                    c.b = false;
                                    c.a = true;
                                    c.d = new HashMap();
                                } else {
                                    hashMap.clear();
                                }
                                c.e();
                                ubdVar.f0();
                                return;
                            case 1:
                                CookieManager cookieManager = CookieManager.getInstance();
                                cookieManager.removeAllCookies(null);
                                cookieManager.flush();
                                try {
                                    File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file3.exists()) {
                                        ubd.d0(file3, Boolean.TRUE);
                                    }
                                } catch (Exception e3) {
                                    zf4.g(e3, true);
                                }
                                ubdVar.f0();
                                return;
                            case 2:
                                try {
                                    g8e.c.clear();
                                    g8e.d.clear();
                                    File file4 = new File(uf4.B(4), "webhistory.dat");
                                    if (file4.exists()) {
                                        file4.delete();
                                    }
                                } catch (Exception e4) {
                                    zf4.g(e4, true);
                                }
                                ubdVar.r = 0L;
                                ubdVar.a.g3.O(true);
                                return;
                            default:
                                pk7 messagesController5 = ubdVar.getMessagesController();
                                TL_account.TL_webBrowserSettings tL_webBrowserSettings5 = messagesController5.s5;
                                if (tL_webBrowserSettings5 != null) {
                                    tL_webBrowserSettings5.open_external_browser = true;
                                    tL_webBrowserSettings5.display_close_button = true;
                                    tL_webBrowserSettings5.external_exceptions.clear();
                                    messagesController5.s5.inapp_exceptions.clear();
                                    messagesController5.h5(messagesController5.s5);
                                }
                                messagesController5.getConnectionsManager().sendRequestTyped(new TLMethod_account_deleteWebBrowserSettingsExceptions(), new tc((byte) 0), new yf7(messagesController5, (byte) 4));
                                ubdVar.a.g3.O(true);
                                return;
                        }
                    }
                });
                alertDialog$Builder3.g(wi6.M0(2131752564, null), null);
                alertDialog$Builder3.c(-1);
                alertDialog$Builder3.o();
            } else if (i4 == 9) {
                ln5[] ln5VarArr = {null};
                e ln5Var = new ln5(null, new a7d(this, ln5VarArr, (byte) 4));
                ln5VarArr[0] = ln5Var;
                presentFragment(ln5Var);
            } else if (i4 == 5) {
                AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                String M04 = wi6.M0(2131742311, null);
                de deVar4 = alertDialog$Builder4.a;
                deVar4.S = M04;
                deVar4.U = wi6.M0(2131742312, null);
                alertDialog$Builder4.j(wi6.M0(2131751554, null), new vd(this) {
                    public final ubd b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void u(de deVar22, int i52) {
                        byte b = r2;
                        ubd ubdVar = this.b;
                        switch (b) {
                            case 0:
                                a.b.deleteDatabase("webview.db");
                                a.b.deleteDatabase("webviewCache.db");
                                WebStorage.getInstance().deleteAllData();
                                try {
                                    WebView webView = new WebView(ubdVar.getParentActivity());
                                    webView.clearCache(true);
                                    webView.clearHistory();
                                    webView.destroy();
                                } catch (Exception unused) {
                                }
                                try {
                                    File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file.exists()) {
                                        ubd.d0(file, Boolean.FALSE);
                                    }
                                } catch (Exception e) {
                                    zf4.g(e, true);
                                }
                                try {
                                    File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                    if (file2.exists()) {
                                        ubd.d0(file2, null);
                                    }
                                } catch (Exception e2) {
                                    zf4.g(e2, true);
                                }
                                eb4 c = eb4.c();
                                HashMap hashMap = (HashMap) c.d;
                                if (hashMap == null) {
                                    c.b = false;
                                    c.a = true;
                                    c.d = new HashMap();
                                } else {
                                    hashMap.clear();
                                }
                                c.e();
                                ubdVar.f0();
                                return;
                            case 1:
                                CookieManager cookieManager = CookieManager.getInstance();
                                cookieManager.removeAllCookies(null);
                                cookieManager.flush();
                                try {
                                    File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file3.exists()) {
                                        ubd.d0(file3, Boolean.TRUE);
                                    }
                                } catch (Exception e3) {
                                    zf4.g(e3, true);
                                }
                                ubdVar.f0();
                                return;
                            case 2:
                                try {
                                    g8e.c.clear();
                                    g8e.d.clear();
                                    File file4 = new File(uf4.B(4), "webhistory.dat");
                                    if (file4.exists()) {
                                        file4.delete();
                                    }
                                } catch (Exception e4) {
                                    zf4.g(e4, true);
                                }
                                ubdVar.r = 0L;
                                ubdVar.a.g3.O(true);
                                return;
                            default:
                                pk7 messagesController5 = ubdVar.getMessagesController();
                                TL_account.TL_webBrowserSettings tL_webBrowserSettings5 = messagesController5.s5;
                                if (tL_webBrowserSettings5 != null) {
                                    tL_webBrowserSettings5.open_external_browser = true;
                                    tL_webBrowserSettings5.display_close_button = true;
                                    tL_webBrowserSettings5.external_exceptions.clear();
                                    messagesController5.s5.inapp_exceptions.clear();
                                    messagesController5.h5(messagesController5.s5);
                                }
                                messagesController5.getConnectionsManager().sendRequestTyped(new TLMethod_account_deleteWebBrowserSettingsExceptions(), new tc((byte) 0), new yf7(messagesController5, (byte) 4));
                                ubdVar.a.g3.O(true);
                                return;
                        }
                    }
                });
                alertDialog$Builder4.g(wi6.M0(2131752564, null), null);
                alertDialog$Builder4.c(-1);
                alertDialog$Builder4.o();
            } else if (ykcVar.J(sbd.class)) {
                tbd tbdVar = (tbd) view;
                String str2 = tbdVar.e;
                g16 I = g16.I((ViewGroup) this.fragmentView, null, tbdVar);
                I.s = (short) 40;
                I.b(2131231797, wi6.M0(2131745913, null), new c5d(this, str2, (byte) 16), false);
                I.c0();
            } else {
                int i6 = ykcVar.d;
                if (i6 == 6) {
                    if (getParentActivity() != null) {
                        AtomicReference atomicReference = new AtomicReference();
                        LinearLayout linearLayout = new LinearLayout(getParentActivity());
                        linearLayout.setOrientation(1);
                        ArrayList b = x6a.b();
                        int size2 = b.size();
                        CharSequence[] charSequenceArr = new CharSequence[size2];
                        for (int i7 = 0; i7 < size2; i7++) {
                            charSequenceArr[i7] = ((x6a) b.get(i7)).a;
                            kd9 kd9Var = new kd9(getParentActivity(), null);
                            kd9Var.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
                            kd9Var.a(p0c.v0(null, p0c.a7, false), p0c.v0(null, p0c.y5, false));
                            CharSequence charSequence = charSequenceArr[i7];
                            if (i7 == hqa.k0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            kd9Var.b(charSequence, z);
                            int i8 = p0c.c6;
                            tx9 d0 = p0c.d0(p0c.v0(null, i8, false), 2, -1);
                            n1c M = r1c.M(i8);
                            kd9Var.setBackground(d0);
                            r1c.j(kd9Var, d0, null, M, null);
                            linearLayout.addView(kd9Var);
                            kd9Var.setOnClickListener(new ue(i7, view, atomicReference));
                        }
                        AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(getParentActivity());
                        String M05 = wi6.M0(2131745389, null);
                        de deVar5 = alertDialog$Builder5.a;
                        deVar5.S = M05;
                        alertDialog$Builder5.n(linearLayout);
                        alertDialog$Builder5.g(wi6.M0(2131752564, null), null);
                        atomicReference.set(deVar5);
                        showDialog(deVar5);
                    }
                } else if (i6 == 15 || i6 == 16) {
                    boolean T22 = getMessagesController().T2();
                    if (getMessagesController().S2(T22)) {
                        dk.r0(this, wi6.M0(2131742309, null), wi6.M0(2131742310, null), null);
                        return;
                    }
                    Activity parentActivity = getParentActivity();
                    k0c resourceProvider = getResourceProvider();
                    va vaVar = new va((byte) 12, this, T22);
                    Pattern pattern = dk.a;
                    Activity X = bm.X(parentActivity);
                    if (X != null) {
                        view2 = X.getCurrentFocus();
                    } else {
                        view2 = null;
                    }
                    de[] deVarArr = new de[1];
                    AlertDialog$Builder alertDialog$Builder6 = new AlertDialog$Builder(0, resourceProvider, parentActivity);
                    if (T22) {
                        i = 2131752843;
                    } else {
                        i = 2131752842;
                    }
                    String M06 = wi6.M0(i, null);
                    de deVar6 = alertDialog$Builder6.a;
                    deVar6.S = M06;
                    if (T22) {
                        i2 = 2131752845;
                    } else {
                        i2 = 2131752844;
                    }
                    deVar6.U = wi6.M0(i2, null);
                    ?? editTextBoldCursor = new EditTextBoldCursor(parentActivity);
                    editTextBoldCursor.setTextSize(1, 16.0f);
                    int i9 = p0c.d5;
                    r1c.X(editTextBoldCursor, i9, resourceProvider);
                    r1c.D(editTextBoldCursor, p0c.Gi, resourceProvider);
                    editTextBoldCursor.setHint(wi6.M0(2131752846, null));
                    editTextBoldCursor.setInputType(17);
                    editTextBoldCursor.setImeOptions(6);
                    editTextBoldCursor.setSingleLine(true);
                    editTextBoldCursor.setFocusable(true);
                    editTextBoldCursor.setPadding(bm.M(16.0f), bm.M(13.0f), bm.M(16.0f), bm.M(13.0f));
                    editTextBoldCursor.setCursorWidth(1.5f);
                    editTextBoldCursor.B(p0c.k6, resourceProvider);
                    ShapeDrawable Z = p0c.Z(bm.M(22.0f), p0c.p1(0.06f, p0c.u0(i9, resourceProvider)));
                    n1c K = r1c.K(0.06f, i9);
                    editTextBoldCursor.setBackground(Z);
                    r1c.j(editTextBoldCursor, Z, K, null, resourceProvider);
                    og7 og7Var = new og7(editTextBoldCursor, vaVar, deVarArr, view2, (byte) 7);
                    editTextBoldCursor.setOnEditorActionListener(new t6(og7Var, (byte) 1));
                    LinearLayout linearLayout2 = new LinearLayout(parentActivity);
                    linearLayout2.setOrientation(1);
                    linearLayout2.addView((View) editTextBoldCursor, o6f.k(24.0f, 4.0f, 24.0f, 9.0f, -1, -2));
                    alertDialog$Builder6.b();
                    alertDialog$Builder6.n(linearLayout2);
                    deVar6.a = Math.min(bm.M(320.0f), (bm.q.x * 85) / 100);
                    alertDialog$Builder6.j(wi6.M0(2131751310, null), new m0(og7Var, (byte) 17));
                    alertDialog$Builder6.g(wi6.M0(2131752564, null), new vg((byte) 17));
                    deVarArr[0] = deVar6;
                    deVar6.k0 = false;
                    deVar6.setOnDismissListener(new o1(editTextBoldCursor, (byte) 4));
                    deVarArr[0].setOnShowListener(new yf(editTextBoldCursor, (byte) 1));
                    deVarArr[0].show();
                }
            }
        }
    }

    @Override
    public final boolean c0(ykc ykcVar, View view) {
        return false;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        Drawable mutate = context.getResources().getDrawable(2131232589).mutate();
        Drawable e = o40.e(context, 2131232590);
        int themedColor = getThemedColor(p0c.H6);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        mutate.setColorFilter(new PorterDuffColorFilter(themedColor, mode));
        e.setColorFilter(new PorterDuffColorFilter(getThemedColor(p0c.e7), mode));
        lf8 lf8Var = new lf8(mutate, e, (byte) 4);
        lf8Var.y = bm.M(2.0f);
        this.e = lf8Var;
        this.fragmentView = super.createView(context);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        za zaVar;
        if (i == xw7.Z5 && (zaVar = this.a) != null) {
            zaVar.g3.O(true);
        }
    }

    public final void f0() {
        jmc jmcVar;
        ArrayList a = g8e.a(new wxc(this, (byte) 5));
        if (a != null) {
            this.r = a.size();
            za zaVar = this.a;
            if (zaVar != null && (jmcVar = zaVar.g3) != null && zaVar.H) {
                jmcVar.O(true);
            }
        }
        Utilities.e.b(new j6d(this, (byte) 9));
    }

    @Override
    public final bi9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        f0();
        getNotificationCenter().b(this, xw7.Z5);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, xw7.Z5);
    }

    @Override
    public final void onThemeColorsChanged() {
        boolean z;
        super.onThemeColorsChanged();
        try {
            lf8 lf8Var = this.e;
            if (lf8Var != null) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                int themedColor = getThemedColor(p0c.H6);
                int themedColor2 = getThemedColor(p0c.e7);
                if (themedColor != this.s || themedColor2 != this.w) {
                    this.s = themedColor;
                    this.w = themedColor2;
                    Drawable drawable = lf8Var.a;
                    if (drawable != null) {
                        drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
                    }
                    Drawable drawable2 = lf8Var.b;
                    if (drawable2 != null) {
                        drawable2.setColorFilter(new PorterDuffColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY));
                    }
                    za zaVar = this.a;
                    if (zaVar != null) {
                        zaVar.n1();
                    }
                }
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
