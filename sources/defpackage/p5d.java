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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class p5d extends chc implements nt7 {
    public lb8 e;
    public final ht f;
    public long h;
    public long n;
    public long r;
    public int s;
    public int w;

    public p5d(ht htVar) {
        this.f = htVar;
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
    public final void Z(ArrayList arrayList, ahc ahcVar) {
        String str;
        ArrayList<TL_account.WebDomainException> arrayList2;
        ArrayList<TL_account.WebDomainException> arrayList3;
        boolean S2 = getMessagesController().S2();
        arrayList.size();
        String M0 = ag6.M0(2131752830, null);
        rfc rfcVar = new rfc(9);
        rfcVar.d = 1;
        rfcVar.m = M0;
        rfcVar.M(S2);
        arrayList.add(rfcVar);
        arrayList.add(rfc.D(ag6.M0(2131752829, null)));
        int i = 0;
        if (!S2) {
            getMessagesController().U2();
            rfc i2 = rfc.i(17, ag6.M0(2131742433, null));
            i2.M(getMessagesController().U2());
            arrayList.add(i2);
            arrayList.add(rfc.D(ag6.M0(2131742432, null)));
            arrayList.add(rfc.v(ag6.M0(2131752838, null)));
            arrayList.size();
            lb8 lb8Var = this.e;
            String M02 = ag6.M0(2131752822, null);
            rfc rfcVar2 = new rfc(3);
            rfcVar2.d = 16;
            rfcVar2.H = lb8Var;
            rfcVar2.m = M02;
            rfcVar2.r = true;
            arrayList.add(rfcVar2);
            TL_account.TL_webBrowserSettings tL_webBrowserSettings = getMessagesController().q5;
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
                int i3 = n5d.b;
                rfc L = rfc.L(n5d.class);
                L.m = str2;
                L.o = str3;
                L.C = j;
                arrayList.add(L);
            }
            arrayList.add(rfc.D(ag6.M0(2131752839, null)));
            if (!arrayList3.isEmpty()) {
                arrayList.size();
                rfc e = rfc.e(5, ag6.M0(2131752821, null));
                e.s = true;
                arrayList.add(e);
                arrayList.add(rfc.D(null));
                return;
            }
            return;
        }
        arrayList.size();
        String M03 = ag6.M0(2131752835, null);
        long j2 = this.n;
        String str4 = "";
        if (j2 <= 0) {
            str = "";
        } else {
            str = pl.j0(j2, false, false);
        }
        arrayList.add(rfc.d(3, 2131231783, M03, str));
        arrayList.size();
        String M04 = ag6.M0(2131752837, null);
        long j3 = this.h;
        if (j3 > 0) {
            str4 = pl.j0(j3, false, false);
        }
        arrayList.add(rfc.d(2, 2131231782, M04, str4));
        arrayList.add(rfc.D(ag6.M0(2131752833, null)));
        if (this.r > 0) {
            arrayList.size();
            arrayList.add(rfc.c(9, 2131231784, ag6.M0(2131752823, null)));
            arrayList.size();
            arrayList.add(rfc.d(7, 2131231782, ag6.M0(2131752828, null), ag6.H(',', "BrowserSettingsHistoryPages", (int) this.r)));
            arrayList.add(rfc.D(null));
        }
        arrayList.add(rfc.v(ag6.M0(2131752819, null)));
        arrayList.size();
        lb8 lb8Var2 = this.e;
        String M05 = ag6.M0(2131752822, null);
        rfc rfcVar3 = new rfc(3);
        rfcVar3.d = 15;
        rfcVar3.H = lb8Var2;
        rfcVar3.m = M05;
        rfcVar3.r = true;
        arrayList.add(rfcVar3);
        TL_account.TL_webBrowserSettings tL_webBrowserSettings2 = getMessagesController().q5;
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
            int i5 = n5d.b;
            rfc L2 = rfc.L(n5d.class);
            L2.m = str5;
            L2.o = str6;
            L2.C = j4;
            arrayList.add(L2);
        }
        arrayList.add(rfc.D(ag6.M0(2131752820, null)));
        if (!arrayList2.isEmpty()) {
            arrayList.size();
            rfc e2 = rfc.e(5, ag6.M0(2131752821, null));
            e2.s = true;
            arrayList.add(e2);
            arrayList.add(rfc.D(null));
        }
        arrayList.size();
        arrayList.add(rfc.d(6, 2131232362, ag6.M0(2131745471, null), s2a.a().a));
        arrayList.add(rfc.D(ag6.M0(2131752815, null)));
        boolean z = e21.a;
    }

    @Override
    public final CharSequence a0() {
        return ag6.M0(2131752814, null);
    }

    @Override
    public final void b0(rfc rfcVar, View view) {
        View view2;
        int i;
        int i2;
        boolean z;
        int i3;
        int i4 = rfcVar.d;
        if (i4 == 12) {
            tla.I();
            ((hsb) view).setChecked(tla.r0);
        } else if (i4 == 13) {
            tla.s0 = !tla.s0;
            SharedPreferences.Editor edit = kh7.e1().edit();
            edit.putBoolean("onlyLocalInstantView", tla.s0);
            edit.apply();
            ((hsb) view).setChecked(tla.s0);
        } else if (i4 == 17) {
            boolean z2 = !getMessagesController().U2();
            kh7 messagesController = getMessagesController();
            TL_account.TL_webBrowserSettings tL_webBrowserSettings = messagesController.q5;
            if (tL_webBrowserSettings != null) {
                messagesController.K5(tL_webBrowserSettings.open_external_browser, z2);
            }
            ((hsb) view).setChecked(z2);
            this.a.g3.O(true);
        } else if (i4 == 1) {
            kh7 messagesController2 = getMessagesController();
            TL_account.TL_webBrowserSettings tL_webBrowserSettings2 = messagesController2.q5;
            if (tL_webBrowserSettings2 != null) {
                messagesController2.K5(!tL_webBrowserSettings2.open_external_browser, tL_webBrowserSettings2.display_close_button);
            }
            boolean S2 = getMessagesController().S2();
            hsb hsbVar = (hsb) view;
            hsbVar.setChecked(S2);
            if (S2) {
                i3 = lvb.f6;
            } else {
                i3 = lvb.e6;
            }
            hsbVar.b(lvb.w0(null, i3, false), S2);
            this.a.g3.O(true);
        } else if (i4 == 10) {
            kh7 messagesController3 = getMessagesController();
            TL_account.TL_webBrowserSettings tL_webBrowserSettings3 = messagesController3.q5;
            if (tL_webBrowserSettings3 != null) {
                messagesController3.K5(tL_webBrowserSettings3.open_external_browser, true);
            }
            this.a.g3.O(true);
        } else if (i4 == 11) {
            kh7 messagesController4 = getMessagesController();
            TL_account.TL_webBrowserSettings tL_webBrowserSettings4 = messagesController4.q5;
            if (tL_webBrowserSettings4 != null) {
                messagesController4.K5(tL_webBrowserSettings4.open_external_browser, false);
            }
            this.a.g3.O(true);
        } else {
            String str = "";
            if (i4 == 2) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                String M0 = ag6.M0(2131752837, null);
                qd qdVar = alertDialog$Builder.a;
                qdVar.S = M0;
                if (this.h != 0) {
                    str = a10.k(new StringBuilder(" ("), pl.j0(this.h, false, false), ")");
                }
                qdVar.U = ag6.a0(null, null, 2131752836, str);
                alertDialog$Builder.j(ag6.M0(2131752058, null), new nd(this) {
                    public final p5d b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void n(qd qdVar2, int i5) {
                        byte b = r2;
                        p5d p5dVar = this.b;
                        switch (b) {
                            case 0:
                                a.b.deleteDatabase("webview.db");
                                a.b.deleteDatabase("webviewCache.db");
                                WebStorage.getInstance().deleteAllData();
                                try {
                                    WebView webView = new WebView(p5dVar.getParentActivity());
                                    webView.clearCache(true);
                                    webView.clearHistory();
                                    webView.destroy();
                                } catch (Exception unused) {
                                }
                                try {
                                    File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file.exists()) {
                                        p5d.d0(file, Boolean.FALSE);
                                    }
                                } catch (Exception e) {
                                    ef4.g(e, true);
                                }
                                try {
                                    File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                    if (file2.exists()) {
                                        p5d.d0(file2, null);
                                    }
                                } catch (Exception e2) {
                                    ef4.g(e2, true);
                                }
                                ja4 c = ja4.c();
                                HashMap hashMap = (HashMap) c.d;
                                if (hashMap == null) {
                                    c.b = false;
                                    c.a = true;
                                    c.d = new HashMap();
                                } else {
                                    hashMap.clear();
                                }
                                c.e();
                                p5dVar.f0();
                                return;
                            case 1:
                                CookieManager cookieManager = CookieManager.getInstance();
                                cookieManager.removeAllCookies(null);
                                cookieManager.flush();
                                try {
                                    File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file3.exists()) {
                                        p5d.d0(file3, Boolean.TRUE);
                                    }
                                } catch (Exception e3) {
                                    ef4.g(e3, true);
                                }
                                p5dVar.f0();
                                return;
                            case 2:
                                try {
                                    n2e.c.clear();
                                    n2e.d.clear();
                                    File file4 = new File(ze4.A(4), "webhistory.dat");
                                    if (file4.exists()) {
                                        file4.delete();
                                    }
                                } catch (Exception e4) {
                                    ef4.g(e4, true);
                                }
                                p5dVar.r = 0L;
                                p5dVar.a.g3.O(true);
                                return;
                            default:
                                kh7 messagesController5 = p5dVar.getMessagesController();
                                TL_account.TL_webBrowserSettings tL_webBrowserSettings5 = messagesController5.q5;
                                if (tL_webBrowserSettings5 != null) {
                                    tL_webBrowserSettings5.open_external_browser = true;
                                    tL_webBrowserSettings5.display_close_button = true;
                                    tL_webBrowserSettings5.external_exceptions.clear();
                                    messagesController5.q5.inapp_exceptions.clear();
                                    messagesController5.f5(messagesController5.q5);
                                }
                                messagesController5.getConnectionsManager().sendRequestTyped(new TL_account.deleteWebBrowserSettingsExceptions(), new qc((byte) 0), new rc7(messagesController5, (byte) 4));
                                p5dVar.a.g3.O(true);
                                return;
                        }
                    }
                });
                alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
            } else if (i4 == 3) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                String M02 = ag6.M0(2131752835, null);
                qd qdVar2 = alertDialog$Builder2.a;
                qdVar2.S = M02;
                if (this.n != 0) {
                    str = a10.k(new StringBuilder(" ("), pl.j0(this.n, false, false), ")");
                }
                qdVar2.U = ag6.a0(null, null, 2131752834, str);
                alertDialog$Builder2.j(ag6.M0(2131752058, null), new nd(this) {
                    public final p5d b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void n(qd qdVar22, int i5) {
                        byte b = r2;
                        p5d p5dVar = this.b;
                        switch (b) {
                            case 0:
                                a.b.deleteDatabase("webview.db");
                                a.b.deleteDatabase("webviewCache.db");
                                WebStorage.getInstance().deleteAllData();
                                try {
                                    WebView webView = new WebView(p5dVar.getParentActivity());
                                    webView.clearCache(true);
                                    webView.clearHistory();
                                    webView.destroy();
                                } catch (Exception unused) {
                                }
                                try {
                                    File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file.exists()) {
                                        p5d.d0(file, Boolean.FALSE);
                                    }
                                } catch (Exception e) {
                                    ef4.g(e, true);
                                }
                                try {
                                    File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                    if (file2.exists()) {
                                        p5d.d0(file2, null);
                                    }
                                } catch (Exception e2) {
                                    ef4.g(e2, true);
                                }
                                ja4 c = ja4.c();
                                HashMap hashMap = (HashMap) c.d;
                                if (hashMap == null) {
                                    c.b = false;
                                    c.a = true;
                                    c.d = new HashMap();
                                } else {
                                    hashMap.clear();
                                }
                                c.e();
                                p5dVar.f0();
                                return;
                            case 1:
                                CookieManager cookieManager = CookieManager.getInstance();
                                cookieManager.removeAllCookies(null);
                                cookieManager.flush();
                                try {
                                    File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file3.exists()) {
                                        p5d.d0(file3, Boolean.TRUE);
                                    }
                                } catch (Exception e3) {
                                    ef4.g(e3, true);
                                }
                                p5dVar.f0();
                                return;
                            case 2:
                                try {
                                    n2e.c.clear();
                                    n2e.d.clear();
                                    File file4 = new File(ze4.A(4), "webhistory.dat");
                                    if (file4.exists()) {
                                        file4.delete();
                                    }
                                } catch (Exception e4) {
                                    ef4.g(e4, true);
                                }
                                p5dVar.r = 0L;
                                p5dVar.a.g3.O(true);
                                return;
                            default:
                                kh7 messagesController5 = p5dVar.getMessagesController();
                                TL_account.TL_webBrowserSettings tL_webBrowserSettings5 = messagesController5.q5;
                                if (tL_webBrowserSettings5 != null) {
                                    tL_webBrowserSettings5.open_external_browser = true;
                                    tL_webBrowserSettings5.display_close_button = true;
                                    tL_webBrowserSettings5.external_exceptions.clear();
                                    messagesController5.q5.inapp_exceptions.clear();
                                    messagesController5.f5(messagesController5.q5);
                                }
                                messagesController5.getConnectionsManager().sendRequestTyped(new TL_account.deleteWebBrowserSettingsExceptions(), new qc((byte) 0), new rc7(messagesController5, (byte) 4));
                                p5dVar.a.g3.O(true);
                                return;
                        }
                    }
                });
                alertDialog$Builder2.g(ag6.M0(2131752562, null), null);
                alertDialog$Builder2.c(-1);
                alertDialog$Builder2.o();
            } else if (i4 == 7) {
                ArrayList a = n2e.a(null);
                int size = a.size();
                long j = Long.MAX_VALUE;
                int i5 = 0;
                while (i5 < size) {
                    Object obj = a.get(i5);
                    i5++;
                    j = Math.min(j, ((m11) obj).b);
                }
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                String M03 = ag6.M0(2131752828, null);
                qd qdVar3 = alertDialog$Builder3.a;
                qdVar3.S = M03;
                qdVar3.U = ag6.a0(null, null, 2131752827, ag6.u(j / 1000, false));
                alertDialog$Builder3.j(ag6.M0(2131752058, null), new nd(this) {
                    public final p5d b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void n(qd qdVar22, int i52) {
                        byte b = r2;
                        p5d p5dVar = this.b;
                        switch (b) {
                            case 0:
                                a.b.deleteDatabase("webview.db");
                                a.b.deleteDatabase("webviewCache.db");
                                WebStorage.getInstance().deleteAllData();
                                try {
                                    WebView webView = new WebView(p5dVar.getParentActivity());
                                    webView.clearCache(true);
                                    webView.clearHistory();
                                    webView.destroy();
                                } catch (Exception unused) {
                                }
                                try {
                                    File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file.exists()) {
                                        p5d.d0(file, Boolean.FALSE);
                                    }
                                } catch (Exception e) {
                                    ef4.g(e, true);
                                }
                                try {
                                    File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                    if (file2.exists()) {
                                        p5d.d0(file2, null);
                                    }
                                } catch (Exception e2) {
                                    ef4.g(e2, true);
                                }
                                ja4 c = ja4.c();
                                HashMap hashMap = (HashMap) c.d;
                                if (hashMap == null) {
                                    c.b = false;
                                    c.a = true;
                                    c.d = new HashMap();
                                } else {
                                    hashMap.clear();
                                }
                                c.e();
                                p5dVar.f0();
                                return;
                            case 1:
                                CookieManager cookieManager = CookieManager.getInstance();
                                cookieManager.removeAllCookies(null);
                                cookieManager.flush();
                                try {
                                    File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file3.exists()) {
                                        p5d.d0(file3, Boolean.TRUE);
                                    }
                                } catch (Exception e3) {
                                    ef4.g(e3, true);
                                }
                                p5dVar.f0();
                                return;
                            case 2:
                                try {
                                    n2e.c.clear();
                                    n2e.d.clear();
                                    File file4 = new File(ze4.A(4), "webhistory.dat");
                                    if (file4.exists()) {
                                        file4.delete();
                                    }
                                } catch (Exception e4) {
                                    ef4.g(e4, true);
                                }
                                p5dVar.r = 0L;
                                p5dVar.a.g3.O(true);
                                return;
                            default:
                                kh7 messagesController5 = p5dVar.getMessagesController();
                                TL_account.TL_webBrowserSettings tL_webBrowserSettings5 = messagesController5.q5;
                                if (tL_webBrowserSettings5 != null) {
                                    tL_webBrowserSettings5.open_external_browser = true;
                                    tL_webBrowserSettings5.display_close_button = true;
                                    tL_webBrowserSettings5.external_exceptions.clear();
                                    messagesController5.q5.inapp_exceptions.clear();
                                    messagesController5.f5(messagesController5.q5);
                                }
                                messagesController5.getConnectionsManager().sendRequestTyped(new TL_account.deleteWebBrowserSettingsExceptions(), new qc((byte) 0), new rc7(messagesController5, (byte) 4));
                                p5dVar.a.g3.O(true);
                                return;
                        }
                    }
                });
                alertDialog$Builder3.g(ag6.M0(2131752562, null), null);
                alertDialog$Builder3.c(-1);
                alertDialog$Builder3.o();
            } else if (i4 == 9) {
                rk5[] rk5VarArr = {null};
                e rk5Var = new rk5(null, new xx9(this, rk5VarArr, (byte) 26));
                rk5VarArr[0] = rk5Var;
                presentFragment(rk5Var);
            } else if (i4 == 5) {
                AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                String M04 = ag6.M0(2131742436, null);
                qd qdVar4 = alertDialog$Builder4.a;
                qdVar4.S = M04;
                qdVar4.U = ag6.M0(2131742437, null);
                alertDialog$Builder4.j(ag6.M0(2131751555, null), new nd(this) {
                    public final p5d b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void n(qd qdVar22, int i52) {
                        byte b = r2;
                        p5d p5dVar = this.b;
                        switch (b) {
                            case 0:
                                a.b.deleteDatabase("webview.db");
                                a.b.deleteDatabase("webviewCache.db");
                                WebStorage.getInstance().deleteAllData();
                                try {
                                    WebView webView = new WebView(p5dVar.getParentActivity());
                                    webView.clearCache(true);
                                    webView.clearHistory();
                                    webView.destroy();
                                } catch (Exception unused) {
                                }
                                try {
                                    File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file.exists()) {
                                        p5d.d0(file, Boolean.FALSE);
                                    }
                                } catch (Exception e) {
                                    ef4.g(e, true);
                                }
                                try {
                                    File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                    if (file2.exists()) {
                                        p5d.d0(file2, null);
                                    }
                                } catch (Exception e2) {
                                    ef4.g(e2, true);
                                }
                                ja4 c = ja4.c();
                                HashMap hashMap = (HashMap) c.d;
                                if (hashMap == null) {
                                    c.b = false;
                                    c.a = true;
                                    c.d = new HashMap();
                                } else {
                                    hashMap.clear();
                                }
                                c.e();
                                p5dVar.f0();
                                return;
                            case 1:
                                CookieManager cookieManager = CookieManager.getInstance();
                                cookieManager.removeAllCookies(null);
                                cookieManager.flush();
                                try {
                                    File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file3.exists()) {
                                        p5d.d0(file3, Boolean.TRUE);
                                    }
                                } catch (Exception e3) {
                                    ef4.g(e3, true);
                                }
                                p5dVar.f0();
                                return;
                            case 2:
                                try {
                                    n2e.c.clear();
                                    n2e.d.clear();
                                    File file4 = new File(ze4.A(4), "webhistory.dat");
                                    if (file4.exists()) {
                                        file4.delete();
                                    }
                                } catch (Exception e4) {
                                    ef4.g(e4, true);
                                }
                                p5dVar.r = 0L;
                                p5dVar.a.g3.O(true);
                                return;
                            default:
                                kh7 messagesController5 = p5dVar.getMessagesController();
                                TL_account.TL_webBrowserSettings tL_webBrowserSettings5 = messagesController5.q5;
                                if (tL_webBrowserSettings5 != null) {
                                    tL_webBrowserSettings5.open_external_browser = true;
                                    tL_webBrowserSettings5.display_close_button = true;
                                    tL_webBrowserSettings5.external_exceptions.clear();
                                    messagesController5.q5.inapp_exceptions.clear();
                                    messagesController5.f5(messagesController5.q5);
                                }
                                messagesController5.getConnectionsManager().sendRequestTyped(new TL_account.deleteWebBrowserSettingsExceptions(), new qc((byte) 0), new rc7(messagesController5, (byte) 4));
                                p5dVar.a.g3.O(true);
                                return;
                        }
                    }
                });
                alertDialog$Builder4.g(ag6.M0(2131752562, null), null);
                alertDialog$Builder4.c(-1);
                alertDialog$Builder4.o();
            } else if (rfcVar.I(n5d.class)) {
                o5d o5dVar = (o5d) view;
                String str2 = o5dVar.e;
                ny5 I = ny5.I((ViewGroup) this.fragmentView, null, o5dVar);
                I.s = (short) 40;
                I.b(2131231792, ag6.M0(2131745995, null), new ixc(this, str2, (byte) 19), false);
                I.c0();
            } else {
                int i6 = rfcVar.d;
                if (i6 == 6) {
                    if (getParentActivity() != null) {
                        AtomicReference atomicReference = new AtomicReference();
                        LinearLayout linearLayout = new LinearLayout(getParentActivity());
                        linearLayout.setOrientation(1);
                        ArrayList b = s2a.b();
                        int size2 = b.size();
                        CharSequence[] charSequenceArr = new CharSequence[size2];
                        for (int i7 = 0; i7 < size2; i7++) {
                            charSequenceArr[i7] = ((s2a) b.get(i7)).a;
                            c99 c99Var = new c99(getParentActivity(), null);
                            c99Var.setPadding(pl.M(4.0f), 0, pl.M(4.0f), 0);
                            c99Var.a(lvb.w0(null, lvb.g7, false), lvb.w0(null, lvb.E5, false));
                            CharSequence charSequence = charSequenceArr[i7];
                            if (i7 == tla.l0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            c99Var.b(charSequence, z);
                            int i8 = lvb.i6;
                            fg0 f0 = lvb.f0(lvb.w0(null, i8, false), 2, -1);
                            fwb M = jwb.M(i8);
                            c99Var.setBackground(f0);
                            jwb.j(c99Var, f0, null, M, null);
                            linearLayout.addView(c99Var);
                            c99Var.setOnClickListener(new ie(i7, view, atomicReference));
                        }
                        AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(getParentActivity());
                        String M05 = ag6.M0(2131745471, null);
                        qd qdVar5 = alertDialog$Builder5.a;
                        qdVar5.S = M05;
                        alertDialog$Builder5.n(linearLayout);
                        alertDialog$Builder5.g(ag6.M0(2131752562, null), null);
                        atomicReference.set(qdVar5);
                        showDialog(qdVar5);
                    }
                } else if (i6 == 15 || i6 == 16) {
                    boolean S22 = getMessagesController().S2();
                    if (getMessagesController().R2(S22)) {
                        rj.r0(this, ag6.M0(2131742434, null), ag6.M0(2131742435, null), null);
                        return;
                    }
                    Activity parentActivity = getParentActivity();
                    hvb resourceProvider = getResourceProvider();
                    sa saVar = new sa((byte) 11, this, S22);
                    Pattern pattern = rj.a;
                    Activity X = pl.X(parentActivity);
                    if (X != null) {
                        view2 = X.getCurrentFocus();
                    } else {
                        view2 = null;
                    }
                    qd[] qdVarArr = new qd[1];
                    AlertDialog$Builder alertDialog$Builder6 = new AlertDialog$Builder(0, resourceProvider, parentActivity);
                    if (S22) {
                        i = 2131752841;
                    } else {
                        i = 2131752840;
                    }
                    String M06 = ag6.M0(i, null);
                    qd qdVar6 = alertDialog$Builder6.a;
                    qdVar6.S = M06;
                    if (S22) {
                        i2 = 2131752843;
                    } else {
                        i2 = 2131752842;
                    }
                    qdVar6.U = ag6.M0(i2, null);
                    ?? editTextBoldCursor = new EditTextBoldCursor(parentActivity);
                    editTextBoldCursor.setTextSize(1, 16.0f);
                    int i9 = lvb.j5;
                    jwb.X(editTextBoldCursor, i9, resourceProvider);
                    jwb.D(editTextBoldCursor, lvb.Oi, resourceProvider);
                    editTextBoldCursor.setHint(ag6.M0(2131752844, null));
                    editTextBoldCursor.setInputType(17);
                    editTextBoldCursor.setImeOptions(6);
                    editTextBoldCursor.setSingleLine(true);
                    editTextBoldCursor.setFocusable(true);
                    editTextBoldCursor.setPadding(pl.M(16.0f), pl.M(13.0f), pl.M(16.0f), pl.M(13.0f));
                    editTextBoldCursor.setCursorWidth(1.5f);
                    editTextBoldCursor.B(lvb.q6, resourceProvider);
                    ShapeDrawable b0 = lvb.b0(pl.M(22.0f), lvb.p1(0.06f, lvb.v0(i9, resourceProvider)));
                    fwb K = jwb.K(0.06f, i9);
                    editTextBoldCursor.setBackground(b0);
                    jwb.j(editTextBoldCursor, b0, K, null, resourceProvider);
                    ed7 ed7Var = new ed7(editTextBoldCursor, saVar, qdVarArr, view2, (byte) 7);
                    editTextBoldCursor.setOnEditorActionListener(new s6(ed7Var, (byte) 1));
                    LinearLayout linearLayout2 = new LinearLayout(parentActivity);
                    linearLayout2.setOrientation(1);
                    linearLayout2.addView((View) editTextBoldCursor, j0f.k(24.0f, 4.0f, 24.0f, 9.0f, -1, -2));
                    alertDialog$Builder6.b();
                    alertDialog$Builder6.n(linearLayout2);
                    qdVar6.a = Math.min(pl.M(320.0f), (pl.q.x * 85) / 100);
                    alertDialog$Builder6.j(ag6.M0(2131751311, null), new m0(ed7Var, (byte) 17));
                    alertDialog$Builder6.g(ag6.M0(2131752562, null), new jg((byte) 17));
                    qdVarArr[0] = qdVar6;
                    qdVar6.k0 = false;
                    qdVar6.setOnDismissListener(new o1(editTextBoldCursor, (byte) 4));
                    qdVarArr[0].setOnShowListener(new mf(editTextBoldCursor, (byte) 1));
                    qdVarArr[0].show();
                }
            }
        }
    }

    @Override
    public final boolean c0(rfc rfcVar, View view) {
        return false;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        Drawable mutate = context.getResources().getDrawable(2131232583).mutate();
        Drawable e = a10.e(context, 2131232584);
        int themedColor = getThemedColor(lvb.N6);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        mutate.setColorFilter(new PorterDuffColorFilter(themedColor, mode));
        e.setColorFilter(new PorterDuffColorFilter(getThemedColor(lvb.k7), mode));
        lb8 lb8Var = new lb8(mutate, e, (byte) 4);
        lb8Var.y = pl.M(2.0f);
        this.e = lb8Var;
        this.fragmentView = super.createView(context);
        this.a.x1();
        this.a.setSectionsDrawBackground(true);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        wa waVar;
        if (i == rt7.W5 && (waVar = this.a) != null) {
            waVar.g3.O(true);
        }
    }

    public final void f0() {
        ahc ahcVar;
        ArrayList a = n2e.a(new pw9(this, (byte) 28));
        if (a != null) {
            this.r = a.size();
            wa waVar = this.a;
            if (waVar != null && (ahcVar = waVar.g3) != null && waVar.H) {
                ahcVar.O(true);
            }
        }
        Utilities.e.b(new i5d(this, (byte) 1));
    }

    @Override
    public final td9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        f0();
        getNotificationCenter().b(this, rt7.W5);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, rt7.W5);
    }

    @Override
    public final void onThemeColorsChanged() {
        boolean z;
        super.onThemeColorsChanged();
        try {
            lb8 lb8Var = this.e;
            if (lb8Var != null) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                int themedColor = getThemedColor(lvb.N6);
                int themedColor2 = getThemedColor(lvb.k7);
                if (themedColor != this.s || themedColor2 != this.w) {
                    this.s = themedColor;
                    this.w = themedColor2;
                    Drawable drawable = lb8Var.a;
                    if (drawable != null) {
                        drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
                    }
                    Drawable drawable2 = lb8Var.b;
                    if (drawable2 != null) {
                        drawable2.setColorFilter(new PorterDuffColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY));
                    }
                    wa waVar = this.a;
                    if (waVar != null) {
                        waVar.l1();
                    }
                }
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
