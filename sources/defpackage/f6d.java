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
public final class f6d extends thc implements nu7 {
    public oc8 e;
    public final tt f;
    public long h;
    public long n;
    public long r;
    public int s;
    public int w;

    public f6d(tt ttVar) {
        this.f = ttVar;
    }

    public static boolean e0(File file, Boolean bool) {
        boolean z;
        if (file == null || !file.exists()) {
            return false;
        }
        if (file.isDirectory()) {
            File[] listFiles = file.listFiles();
            if (listFiles != null) {
                z = true;
                for (File file2 : listFiles) {
                    if ((bool == null || bool.booleanValue() == file2.getName().startsWith("Cookies")) && !e0(file2, bool)) {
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

    public static long f0(File file, Boolean bool) {
        long j = 0;
        if (file == null || !file.exists()) {
            return 0L;
        }
        if (file.isDirectory()) {
            File[] listFiles = file.listFiles();
            if (listFiles != null) {
                for (File file2 : listFiles) {
                    j += f0(file2, bool);
                }
                return j;
            }
        } else if (bool == null || bool.booleanValue() == file.getName().startsWith("Cookies")) {
            return file.length();
        }
        return 0L;
    }

    @Override
    public final void a0(ArrayList arrayList, rhc rhcVar) {
        String str;
        ArrayList<TL_account.WebDomainException> arrayList2;
        ArrayList<TL_account.WebDomainException> arrayList3;
        boolean S2 = getMessagesController().S2();
        arrayList.size();
        String M0 = jh6.M0(2131752832, null);
        ggc ggcVar = new ggc(9);
        ggcVar.d = 1;
        ggcVar.m = M0;
        ggcVar.M(S2);
        arrayList.add(ggcVar);
        arrayList.add(ggc.D(jh6.M0(2131752831, null)));
        int i = 0;
        if (!S2) {
            getMessagesController().U2();
            ggc i2 = ggc.i(17, jh6.M0(2131742411, null));
            i2.M(getMessagesController().U2());
            arrayList.add(i2);
            arrayList.add(ggc.D(jh6.M0(2131742410, null)));
            arrayList.add(ggc.v(jh6.M0(2131752840, null)));
            arrayList.size();
            oc8 oc8Var = this.e;
            String M02 = jh6.M0(2131752824, null);
            ggc ggcVar2 = new ggc(3);
            ggcVar2.d = 16;
            ggcVar2.H = oc8Var;
            ggcVar2.m = M02;
            ggcVar2.r = true;
            arrayList.add(ggcVar2);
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
                int i3 = d6d.b;
                ggc L = ggc.L(d6d.class);
                L.m = str2;
                L.o = str3;
                L.C = j;
                arrayList.add(L);
            }
            arrayList.add(ggc.D(jh6.M0(2131752841, null)));
            if (!arrayList3.isEmpty()) {
                arrayList.size();
                ggc e = ggc.e(5, jh6.M0(2131752823, null));
                e.s = true;
                arrayList.add(e);
                arrayList.add(ggc.D(null));
                return;
            }
            return;
        }
        arrayList.size();
        String M03 = jh6.M0(2131752837, null);
        long j2 = this.n;
        String str4 = "";
        if (j2 <= 0) {
            str = "";
        } else {
            str = am.j0(j2, false, false);
        }
        arrayList.add(ggc.d(3, 2131231784, M03, str));
        arrayList.size();
        String M04 = jh6.M0(2131752839, null);
        long j3 = this.h;
        if (j3 > 0) {
            str4 = am.j0(j3, false, false);
        }
        arrayList.add(ggc.d(2, 2131231783, M04, str4));
        arrayList.add(ggc.D(jh6.M0(2131752835, null)));
        if (this.r > 0) {
            arrayList.size();
            arrayList.add(ggc.c(9, 2131231785, jh6.M0(2131752825, null)));
            arrayList.size();
            arrayList.add(ggc.d(7, 2131231783, jh6.M0(2131752830, null), jh6.H(',', "BrowserSettingsHistoryPages", (int) this.r)));
            arrayList.add(ggc.D(null));
        }
        arrayList.add(ggc.v(jh6.M0(2131752821, null)));
        arrayList.size();
        oc8 oc8Var2 = this.e;
        String M05 = jh6.M0(2131752824, null);
        ggc ggcVar3 = new ggc(3);
        ggcVar3.d = 15;
        ggcVar3.H = oc8Var2;
        ggcVar3.m = M05;
        ggcVar3.r = true;
        arrayList.add(ggcVar3);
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
            int i5 = d6d.b;
            ggc L2 = ggc.L(d6d.class);
            L2.m = str5;
            L2.o = str6;
            L2.C = j4;
            arrayList.add(L2);
        }
        arrayList.add(ggc.D(jh6.M0(2131752822, null)));
        if (!arrayList2.isEmpty()) {
            arrayList.size();
            ggc e2 = ggc.e(5, jh6.M0(2131752823, null));
            e2.s = true;
            arrayList.add(e2);
            arrayList.add(ggc.D(null));
        }
        arrayList.size();
        arrayList.add(ggc.d(6, 2131232364, jh6.M0(2131745455, null), q3a.a().a));
        arrayList.add(ggc.D(jh6.M0(2131752817, null)));
        boolean z = o21.a;
    }

    @Override
    public final CharSequence b0() {
        return jh6.M0(2131752816, null);
    }

    @Override
    public final void c0(ggc ggcVar, View view) {
        View view2;
        int i;
        int i2;
        boolean z;
        int i3;
        int i4 = ggcVar.d;
        if (i4 == 12) {
            uma.I();
            ((ftb) view).setChecked(uma.r0);
        } else if (i4 == 13) {
            uma.s0 = !uma.s0;
            SharedPreferences.Editor edit = li7.e1().edit();
            edit.putBoolean("onlyLocalInstantView", uma.s0);
            edit.apply();
            ((ftb) view).setChecked(uma.s0);
        } else if (i4 == 17) {
            boolean z2 = !getMessagesController().U2();
            li7 messagesController = getMessagesController();
            TL_account.TL_webBrowserSettings tL_webBrowserSettings = messagesController.s5;
            if (tL_webBrowserSettings != null) {
                messagesController.K5(tL_webBrowserSettings.open_external_browser, z2);
            }
            ((ftb) view).setChecked(z2);
            this.a.h3.O(true);
        } else if (i4 == 1) {
            li7 messagesController2 = getMessagesController();
            TL_account.TL_webBrowserSettings tL_webBrowserSettings2 = messagesController2.s5;
            if (tL_webBrowserSettings2 != null) {
                messagesController2.K5(!tL_webBrowserSettings2.open_external_browser, tL_webBrowserSettings2.display_close_button);
            }
            boolean S2 = getMessagesController().S2();
            ftb ftbVar = (ftb) view;
            ftbVar.setChecked(S2);
            if (S2) {
                i3 = jwb.f6;
            } else {
                i3 = jwb.e6;
            }
            ftbVar.b(jwb.x0(null, i3, false), S2);
            this.a.h3.O(true);
        } else if (i4 == 10) {
            li7 messagesController3 = getMessagesController();
            TL_account.TL_webBrowserSettings tL_webBrowserSettings3 = messagesController3.s5;
            if (tL_webBrowserSettings3 != null) {
                messagesController3.K5(tL_webBrowserSettings3.open_external_browser, true);
            }
            this.a.h3.O(true);
        } else if (i4 == 11) {
            li7 messagesController4 = getMessagesController();
            TL_account.TL_webBrowserSettings tL_webBrowserSettings4 = messagesController4.s5;
            if (tL_webBrowserSettings4 != null) {
                messagesController4.K5(tL_webBrowserSettings4.open_external_browser, false);
            }
            this.a.h3.O(true);
        } else {
            String str = "";
            if (i4 == 2) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                String M0 = jh6.M0(2131752839, null);
                ce ceVar = alertDialog$Builder.a;
                ceVar.S = M0;
                if (this.h != 0) {
                    str = j10.k(new StringBuilder(" ("), am.j0(this.h, false, false), ")");
                }
                ceVar.U = jh6.a0(null, null, 2131752838, str);
                alertDialog$Builder.j(jh6.M0(2131752060, null), new ud(this) {
                    public final f6d b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void p(ce ceVar2, int i5) {
                        byte b = r2;
                        f6d f6dVar = this.b;
                        switch (b) {
                            case 0:
                                a.b.deleteDatabase("webview.db");
                                a.b.deleteDatabase("webviewCache.db");
                                WebStorage.getInstance().deleteAllData();
                                try {
                                    WebView webView = new WebView(f6dVar.getParentActivity());
                                    webView.clearCache(true);
                                    webView.clearHistory();
                                    webView.destroy();
                                } catch (Exception unused) {
                                }
                                try {
                                    File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file.exists()) {
                                        f6d.e0(file, Boolean.FALSE);
                                    }
                                } catch (Exception e) {
                                    lf4.g(e, true);
                                }
                                try {
                                    File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                    if (file2.exists()) {
                                        f6d.e0(file2, null);
                                    }
                                } catch (Exception e2) {
                                    lf4.g(e2, true);
                                }
                                qa4 c = qa4.c();
                                HashMap hashMap = (HashMap) c.d;
                                if (hashMap == null) {
                                    c.b = false;
                                    c.a = true;
                                    c.d = new HashMap();
                                } else {
                                    hashMap.clear();
                                }
                                c.e();
                                f6dVar.g0();
                                return;
                            case 1:
                                CookieManager cookieManager = CookieManager.getInstance();
                                cookieManager.removeAllCookies(null);
                                cookieManager.flush();
                                try {
                                    File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file3.exists()) {
                                        f6d.e0(file3, Boolean.TRUE);
                                    }
                                } catch (Exception e3) {
                                    lf4.g(e3, true);
                                }
                                f6dVar.g0();
                                return;
                            case 2:
                                try {
                                    e3e.c.clear();
                                    e3e.d.clear();
                                    File file4 = new File(gf4.A(4), "webhistory.dat");
                                    if (file4.exists()) {
                                        file4.delete();
                                    }
                                } catch (Exception e4) {
                                    lf4.g(e4, true);
                                }
                                f6dVar.r = 0L;
                                f6dVar.a.h3.O(true);
                                return;
                            default:
                                li7 messagesController5 = f6dVar.getMessagesController();
                                TL_account.TL_webBrowserSettings tL_webBrowserSettings5 = messagesController5.s5;
                                if (tL_webBrowserSettings5 != null) {
                                    tL_webBrowserSettings5.open_external_browser = true;
                                    tL_webBrowserSettings5.display_close_button = true;
                                    tL_webBrowserSettings5.external_exceptions.clear();
                                    messagesController5.s5.inapp_exceptions.clear();
                                    messagesController5.f5(messagesController5.s5);
                                }
                                messagesController5.getConnectionsManager().sendRequestTyped(new TL_account.deleteWebBrowserSettingsExceptions(), new sc((byte) 0), new rd7(messagesController5, (byte) 4));
                                f6dVar.a.h3.O(true);
                                return;
                        }
                    }
                });
                alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
            } else if (i4 == 3) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                String M02 = jh6.M0(2131752837, null);
                ce ceVar2 = alertDialog$Builder2.a;
                ceVar2.S = M02;
                if (this.n != 0) {
                    str = j10.k(new StringBuilder(" ("), am.j0(this.n, false, false), ")");
                }
                ceVar2.U = jh6.a0(null, null, 2131752836, str);
                alertDialog$Builder2.j(jh6.M0(2131752060, null), new ud(this) {
                    public final f6d b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void p(ce ceVar22, int i5) {
                        byte b = r2;
                        f6d f6dVar = this.b;
                        switch (b) {
                            case 0:
                                a.b.deleteDatabase("webview.db");
                                a.b.deleteDatabase("webviewCache.db");
                                WebStorage.getInstance().deleteAllData();
                                try {
                                    WebView webView = new WebView(f6dVar.getParentActivity());
                                    webView.clearCache(true);
                                    webView.clearHistory();
                                    webView.destroy();
                                } catch (Exception unused) {
                                }
                                try {
                                    File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file.exists()) {
                                        f6d.e0(file, Boolean.FALSE);
                                    }
                                } catch (Exception e) {
                                    lf4.g(e, true);
                                }
                                try {
                                    File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                    if (file2.exists()) {
                                        f6d.e0(file2, null);
                                    }
                                } catch (Exception e2) {
                                    lf4.g(e2, true);
                                }
                                qa4 c = qa4.c();
                                HashMap hashMap = (HashMap) c.d;
                                if (hashMap == null) {
                                    c.b = false;
                                    c.a = true;
                                    c.d = new HashMap();
                                } else {
                                    hashMap.clear();
                                }
                                c.e();
                                f6dVar.g0();
                                return;
                            case 1:
                                CookieManager cookieManager = CookieManager.getInstance();
                                cookieManager.removeAllCookies(null);
                                cookieManager.flush();
                                try {
                                    File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file3.exists()) {
                                        f6d.e0(file3, Boolean.TRUE);
                                    }
                                } catch (Exception e3) {
                                    lf4.g(e3, true);
                                }
                                f6dVar.g0();
                                return;
                            case 2:
                                try {
                                    e3e.c.clear();
                                    e3e.d.clear();
                                    File file4 = new File(gf4.A(4), "webhistory.dat");
                                    if (file4.exists()) {
                                        file4.delete();
                                    }
                                } catch (Exception e4) {
                                    lf4.g(e4, true);
                                }
                                f6dVar.r = 0L;
                                f6dVar.a.h3.O(true);
                                return;
                            default:
                                li7 messagesController5 = f6dVar.getMessagesController();
                                TL_account.TL_webBrowserSettings tL_webBrowserSettings5 = messagesController5.s5;
                                if (tL_webBrowserSettings5 != null) {
                                    tL_webBrowserSettings5.open_external_browser = true;
                                    tL_webBrowserSettings5.display_close_button = true;
                                    tL_webBrowserSettings5.external_exceptions.clear();
                                    messagesController5.s5.inapp_exceptions.clear();
                                    messagesController5.f5(messagesController5.s5);
                                }
                                messagesController5.getConnectionsManager().sendRequestTyped(new TL_account.deleteWebBrowserSettingsExceptions(), new sc((byte) 0), new rd7(messagesController5, (byte) 4));
                                f6dVar.a.h3.O(true);
                                return;
                        }
                    }
                });
                alertDialog$Builder2.g(jh6.M0(2131752564, null), null);
                alertDialog$Builder2.c(-1);
                alertDialog$Builder2.o();
            } else if (i4 == 7) {
                ArrayList a = e3e.a(null);
                int size = a.size();
                long j = Long.MAX_VALUE;
                int i5 = 0;
                while (i5 < size) {
                    Object obj = a.get(i5);
                    i5++;
                    j = Math.min(j, ((w11) obj).b);
                }
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                String M03 = jh6.M0(2131752830, null);
                ce ceVar3 = alertDialog$Builder3.a;
                ceVar3.S = M03;
                ceVar3.U = jh6.a0(null, null, 2131752829, jh6.u(j / 1000, false));
                alertDialog$Builder3.j(jh6.M0(2131752060, null), new ud(this) {
                    public final f6d b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void p(ce ceVar22, int i52) {
                        byte b = r2;
                        f6d f6dVar = this.b;
                        switch (b) {
                            case 0:
                                a.b.deleteDatabase("webview.db");
                                a.b.deleteDatabase("webviewCache.db");
                                WebStorage.getInstance().deleteAllData();
                                try {
                                    WebView webView = new WebView(f6dVar.getParentActivity());
                                    webView.clearCache(true);
                                    webView.clearHistory();
                                    webView.destroy();
                                } catch (Exception unused) {
                                }
                                try {
                                    File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file.exists()) {
                                        f6d.e0(file, Boolean.FALSE);
                                    }
                                } catch (Exception e) {
                                    lf4.g(e, true);
                                }
                                try {
                                    File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                    if (file2.exists()) {
                                        f6d.e0(file2, null);
                                    }
                                } catch (Exception e2) {
                                    lf4.g(e2, true);
                                }
                                qa4 c = qa4.c();
                                HashMap hashMap = (HashMap) c.d;
                                if (hashMap == null) {
                                    c.b = false;
                                    c.a = true;
                                    c.d = new HashMap();
                                } else {
                                    hashMap.clear();
                                }
                                c.e();
                                f6dVar.g0();
                                return;
                            case 1:
                                CookieManager cookieManager = CookieManager.getInstance();
                                cookieManager.removeAllCookies(null);
                                cookieManager.flush();
                                try {
                                    File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file3.exists()) {
                                        f6d.e0(file3, Boolean.TRUE);
                                    }
                                } catch (Exception e3) {
                                    lf4.g(e3, true);
                                }
                                f6dVar.g0();
                                return;
                            case 2:
                                try {
                                    e3e.c.clear();
                                    e3e.d.clear();
                                    File file4 = new File(gf4.A(4), "webhistory.dat");
                                    if (file4.exists()) {
                                        file4.delete();
                                    }
                                } catch (Exception e4) {
                                    lf4.g(e4, true);
                                }
                                f6dVar.r = 0L;
                                f6dVar.a.h3.O(true);
                                return;
                            default:
                                li7 messagesController5 = f6dVar.getMessagesController();
                                TL_account.TL_webBrowserSettings tL_webBrowserSettings5 = messagesController5.s5;
                                if (tL_webBrowserSettings5 != null) {
                                    tL_webBrowserSettings5.open_external_browser = true;
                                    tL_webBrowserSettings5.display_close_button = true;
                                    tL_webBrowserSettings5.external_exceptions.clear();
                                    messagesController5.s5.inapp_exceptions.clear();
                                    messagesController5.f5(messagesController5.s5);
                                }
                                messagesController5.getConnectionsManager().sendRequestTyped(new TL_account.deleteWebBrowserSettingsExceptions(), new sc((byte) 0), new rd7(messagesController5, (byte) 4));
                                f6dVar.a.h3.O(true);
                                return;
                        }
                    }
                });
                alertDialog$Builder3.g(jh6.M0(2131752564, null), null);
                alertDialog$Builder3.c(-1);
                alertDialog$Builder3.o();
            } else if (i4 == 9) {
                am5[] am5VarArr = {null};
                e am5Var = new am5(null, new yn9(this, am5VarArr, (byte) 27));
                am5VarArr[0] = am5Var;
                presentFragment(am5Var);
            } else if (i4 == 5) {
                AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                String M04 = jh6.M0(2131742414, null);
                ce ceVar4 = alertDialog$Builder4.a;
                ceVar4.S = M04;
                ceVar4.U = jh6.M0(2131742415, null);
                alertDialog$Builder4.j(jh6.M0(2131751557, null), new ud(this) {
                    public final f6d b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void p(ce ceVar22, int i52) {
                        byte b = r2;
                        f6d f6dVar = this.b;
                        switch (b) {
                            case 0:
                                a.b.deleteDatabase("webview.db");
                                a.b.deleteDatabase("webviewCache.db");
                                WebStorage.getInstance().deleteAllData();
                                try {
                                    WebView webView = new WebView(f6dVar.getParentActivity());
                                    webView.clearCache(true);
                                    webView.clearHistory();
                                    webView.destroy();
                                } catch (Exception unused) {
                                }
                                try {
                                    File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file.exists()) {
                                        f6d.e0(file, Boolean.FALSE);
                                    }
                                } catch (Exception e) {
                                    lf4.g(e, true);
                                }
                                try {
                                    File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                    if (file2.exists()) {
                                        f6d.e0(file2, null);
                                    }
                                } catch (Exception e2) {
                                    lf4.g(e2, true);
                                }
                                qa4 c = qa4.c();
                                HashMap hashMap = (HashMap) c.d;
                                if (hashMap == null) {
                                    c.b = false;
                                    c.a = true;
                                    c.d = new HashMap();
                                } else {
                                    hashMap.clear();
                                }
                                c.e();
                                f6dVar.g0();
                                return;
                            case 1:
                                CookieManager cookieManager = CookieManager.getInstance();
                                cookieManager.removeAllCookies(null);
                                cookieManager.flush();
                                try {
                                    File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file3.exists()) {
                                        f6d.e0(file3, Boolean.TRUE);
                                    }
                                } catch (Exception e3) {
                                    lf4.g(e3, true);
                                }
                                f6dVar.g0();
                                return;
                            case 2:
                                try {
                                    e3e.c.clear();
                                    e3e.d.clear();
                                    File file4 = new File(gf4.A(4), "webhistory.dat");
                                    if (file4.exists()) {
                                        file4.delete();
                                    }
                                } catch (Exception e4) {
                                    lf4.g(e4, true);
                                }
                                f6dVar.r = 0L;
                                f6dVar.a.h3.O(true);
                                return;
                            default:
                                li7 messagesController5 = f6dVar.getMessagesController();
                                TL_account.TL_webBrowserSettings tL_webBrowserSettings5 = messagesController5.s5;
                                if (tL_webBrowserSettings5 != null) {
                                    tL_webBrowserSettings5.open_external_browser = true;
                                    tL_webBrowserSettings5.display_close_button = true;
                                    tL_webBrowserSettings5.external_exceptions.clear();
                                    messagesController5.s5.inapp_exceptions.clear();
                                    messagesController5.f5(messagesController5.s5);
                                }
                                messagesController5.getConnectionsManager().sendRequestTyped(new TL_account.deleteWebBrowserSettingsExceptions(), new sc((byte) 0), new rd7(messagesController5, (byte) 4));
                                f6dVar.a.h3.O(true);
                                return;
                        }
                    }
                });
                alertDialog$Builder4.g(jh6.M0(2131752564, null), null);
                alertDialog$Builder4.c(-1);
                alertDialog$Builder4.o();
            } else if (ggcVar.I(d6d.class)) {
                e6d e6dVar = (e6d) view;
                String str2 = e6dVar.e;
                uz5 I = uz5.I((ViewGroup) this.fragmentView, null, e6dVar);
                I.s = (short) 40;
                I.b(2131231793, jh6.M0(2131745979, null), new xvc(this, str2, (byte) 29), false);
                I.c0();
            } else {
                int i6 = ggcVar.d;
                if (i6 == 6) {
                    if (getParentActivity() != null) {
                        AtomicReference atomicReference = new AtomicReference();
                        LinearLayout linearLayout = new LinearLayout(getParentActivity());
                        linearLayout.setOrientation(1);
                        ArrayList b = q3a.b();
                        int size2 = b.size();
                        CharSequence[] charSequenceArr = new CharSequence[size2];
                        for (int i7 = 0; i7 < size2; i7++) {
                            charSequenceArr[i7] = ((q3a) b.get(i7)).a;
                            ha9 ha9Var = new ha9(getParentActivity(), null);
                            ha9Var.setPadding(am.M(4.0f), 0, am.M(4.0f), 0);
                            ha9Var.a(jwb.x0(null, jwb.g7, false), jwb.x0(null, jwb.E5, false));
                            CharSequence charSequence = charSequenceArr[i7];
                            if (i7 == uma.l0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ha9Var.b(charSequence, z);
                            int i8 = jwb.i6;
                            pg0 f0 = jwb.f0(jwb.x0(null, i8, false), 2, -1);
                            dxb M = hxb.M(i8);
                            ha9Var.setBackground(f0);
                            hxb.j(ha9Var, f0, null, M, null);
                            linearLayout.addView(ha9Var);
                            ha9Var.setOnClickListener(new te(i7, view, atomicReference));
                        }
                        AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(getParentActivity());
                        String M05 = jh6.M0(2131745455, null);
                        ce ceVar5 = alertDialog$Builder5.a;
                        ceVar5.S = M05;
                        alertDialog$Builder5.n(linearLayout);
                        alertDialog$Builder5.g(jh6.M0(2131752564, null), null);
                        atomicReference.set(ceVar5);
                        showDialog(ceVar5);
                    }
                } else if (i6 == 15 || i6 == 16) {
                    boolean S22 = getMessagesController().S2();
                    if (getMessagesController().R2(S22)) {
                        ck.r0(this, jh6.M0(2131742412, null), jh6.M0(2131742413, null), null);
                        return;
                    }
                    Activity parentActivity = getParentActivity();
                    ewb resourceProvider = getResourceProvider();
                    ua uaVar = new ua((byte) 12, this, S22);
                    Pattern pattern = ck.a;
                    Activity X = am.X(parentActivity);
                    if (X != null) {
                        view2 = X.getCurrentFocus();
                    } else {
                        view2 = null;
                    }
                    ce[] ceVarArr = new ce[1];
                    AlertDialog$Builder alertDialog$Builder6 = new AlertDialog$Builder(0, resourceProvider, parentActivity);
                    if (S22) {
                        i = 2131752843;
                    } else {
                        i = 2131752842;
                    }
                    String M06 = jh6.M0(i, null);
                    ce ceVar6 = alertDialog$Builder6.a;
                    ceVar6.S = M06;
                    if (S22) {
                        i2 = 2131752845;
                    } else {
                        i2 = 2131752844;
                    }
                    ceVar6.U = jh6.M0(i2, null);
                    ?? editTextBoldCursor = new EditTextBoldCursor(parentActivity);
                    editTextBoldCursor.setTextSize(1, 16.0f);
                    int i9 = jwb.j5;
                    hxb.X(editTextBoldCursor, i9, resourceProvider);
                    hxb.D(editTextBoldCursor, jwb.Mi, resourceProvider);
                    editTextBoldCursor.setHint(jh6.M0(2131752846, null));
                    editTextBoldCursor.setInputType(17);
                    editTextBoldCursor.setImeOptions(6);
                    editTextBoldCursor.setSingleLine(true);
                    editTextBoldCursor.setFocusable(true);
                    editTextBoldCursor.setPadding(am.M(16.0f), am.M(13.0f), am.M(16.0f), am.M(13.0f));
                    editTextBoldCursor.setCursorWidth(1.5f);
                    editTextBoldCursor.B(jwb.q6, resourceProvider);
                    ShapeDrawable b0 = jwb.b0(am.M(22.0f), jwb.r1(0.06f, jwb.w0(i9, resourceProvider)));
                    dxb K = hxb.K(0.06f, i9);
                    editTextBoldCursor.setBackground(b0);
                    hxb.j(editTextBoldCursor, b0, K, null, resourceProvider);
                    bf7 bf7Var = new bf7(editTextBoldCursor, uaVar, ceVarArr, view2, (byte) 7);
                    editTextBoldCursor.setOnEditorActionListener(new t6(bf7Var, (byte) 1));
                    LinearLayout linearLayout2 = new LinearLayout(parentActivity);
                    linearLayout2.setOrientation(1);
                    linearLayout2.addView((View) editTextBoldCursor, b1f.k(24.0f, 4.0f, 24.0f, 9.0f, -1, -2));
                    alertDialog$Builder6.b();
                    alertDialog$Builder6.n(linearLayout2);
                    ceVar6.a = Math.min(am.M(320.0f), (am.q.x * 85) / 100);
                    alertDialog$Builder6.j(jh6.M0(2131751313, null), new m0(bf7Var, (byte) 17));
                    alertDialog$Builder6.g(jh6.M0(2131752564, null), new ug((byte) 17));
                    ceVarArr[0] = ceVar6;
                    ceVar6.k0 = false;
                    ceVar6.setOnDismissListener(new o1(editTextBoldCursor, (byte) 4));
                    ceVarArr[0].setOnShowListener(new xf(editTextBoldCursor, (byte) 1));
                    ceVarArr[0].show();
                }
            }
        }
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        Drawable mutate = context.getResources().getDrawable(2131232585).mutate();
        Drawable e = j10.e(context, 2131232586);
        int themedColor = getThemedColor(jwb.N6);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        mutate.setColorFilter(new PorterDuffColorFilter(themedColor, mode));
        e.setColorFilter(new PorterDuffColorFilter(getThemedColor(jwb.k7), mode));
        oc8 oc8Var = new oc8(mutate, e, (byte) 4);
        oc8Var.y = am.M(2.0f);
        this.e = oc8Var;
        this.fragmentView = super.createView(context);
        this.a.y1();
        this.a.setSectionsDrawBackground(true);
        return this.fragmentView;
    }

    @Override
    public final boolean d0(ggc ggcVar, View view) {
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ya yaVar;
        if (i == ru7.W5 && (yaVar = this.a) != null) {
            yaVar.h3.O(true);
        }
    }

    public final void g0() {
        rhc rhcVar;
        ArrayList a = e3e.a(new ox9(this, (byte) 29));
        if (a != null) {
            this.r = a.size();
            ya yaVar = this.a;
            if (yaVar != null && (rhcVar = yaVar.h3) != null && yaVar.H) {
                rhcVar.O(true);
            }
        }
        Utilities.e.b(new j2d(this, (byte) 5));
    }

    @Override
    public final ye9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        g0();
        getNotificationCenter().b(this, ru7.W5);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, ru7.W5);
    }

    @Override
    public final void onThemeColorsChanged() {
        boolean z;
        super.onThemeColorsChanged();
        try {
            oc8 oc8Var = this.e;
            if (oc8Var != null) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                int themedColor = getThemedColor(jwb.N6);
                int themedColor2 = getThemedColor(jwb.k7);
                if (themedColor != this.s || themedColor2 != this.w) {
                    this.s = themedColor;
                    this.w = themedColor2;
                    Drawable drawable = oc8Var.a;
                    if (drawable != null) {
                        drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
                    }
                    Drawable drawable2 = oc8Var.b;
                    if (drawable2 != null) {
                        drawable2.setColorFilter(new PorterDuffColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY));
                    }
                    ya yaVar = this.a;
                    if (yaVar != null) {
                        yaVar.m1();
                    }
                }
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
