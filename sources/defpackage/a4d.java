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
public final class a4d extends nfc implements as7 {
    public ca8 e;
    public final gt f;
    public long h;
    public long n;
    public long r;
    public int s;
    public int w;

    public a4d(gt gtVar) {
        this.f = gtVar;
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
    public final void Z(ArrayList arrayList, lfc lfcVar) {
        String str;
        ArrayList<TL_account.WebDomainException> arrayList2;
        ArrayList<TL_account.WebDomainException> arrayList3;
        boolean R2 = getMessagesController().R2();
        arrayList.size();
        String M0 = pf6.M0(2131752830, null);
        cec cecVar = new cec(9);
        cecVar.d = 1;
        cecVar.m = M0;
        cecVar.M(R2);
        arrayList.add(cecVar);
        arrayList.add(cec.D(pf6.M0(2131752829, null)));
        int i = 0;
        if (!R2) {
            getMessagesController().T2();
            cec i2 = cec.i(17, pf6.M0(2131742478, null));
            i2.M(getMessagesController().T2());
            arrayList.add(i2);
            arrayList.add(cec.D(pf6.M0(2131742477, null)));
            arrayList.add(cec.v(pf6.M0(2131752838, null)));
            arrayList.size();
            ca8 ca8Var = this.e;
            String M02 = pf6.M0(2131752822, null);
            cec cecVar2 = new cec(3);
            cecVar2.d = 16;
            cecVar2.H = ca8Var;
            cecVar2.m = M02;
            cecVar2.r = true;
            arrayList.add(cecVar2);
            TL_account.TL_webBrowserSettings tL_webBrowserSettings = getMessagesController().o5;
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
                int i3 = y3d.b;
                cec L = cec.L(y3d.class);
                L.m = str2;
                L.o = str3;
                L.C = j;
                arrayList.add(L);
            }
            arrayList.add(cec.D(pf6.M0(2131752839, null)));
            if (!arrayList3.isEmpty()) {
                arrayList.size();
                cec e = cec.e(5, pf6.M0(2131752821, null));
                e.s = true;
                arrayList.add(e);
                arrayList.add(cec.D(null));
                return;
            }
            return;
        }
        arrayList.size();
        String M03 = pf6.M0(2131752835, null);
        long j2 = this.n;
        String str4 = "";
        if (j2 <= 0) {
            str = "";
        } else {
            str = ol.j0(j2, false, false);
        }
        arrayList.add(cec.d(3, 2131231783, M03, str));
        arrayList.size();
        String M04 = pf6.M0(2131752837, null);
        long j3 = this.h;
        if (j3 > 0) {
            str4 = ol.j0(j3, false, false);
        }
        arrayList.add(cec.d(2, 2131231782, M04, str4));
        arrayList.add(cec.D(pf6.M0(2131752833, null)));
        if (this.r > 0) {
            arrayList.size();
            arrayList.add(cec.c(9, 2131231784, pf6.M0(2131752823, null)));
            arrayList.size();
            arrayList.add(cec.d(7, 2131231782, pf6.M0(2131752828, null), pf6.H(',', "BrowserSettingsHistoryPages", (int) this.r)));
            arrayList.add(cec.D(null));
        }
        arrayList.add(cec.v(pf6.M0(2131752819, null)));
        arrayList.size();
        ca8 ca8Var2 = this.e;
        String M05 = pf6.M0(2131752822, null);
        cec cecVar3 = new cec(3);
        cecVar3.d = 15;
        cecVar3.H = ca8Var2;
        cecVar3.m = M05;
        cecVar3.r = true;
        arrayList.add(cecVar3);
        TL_account.TL_webBrowserSettings tL_webBrowserSettings2 = getMessagesController().o5;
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
            int i5 = y3d.b;
            cec L2 = cec.L(y3d.class);
            L2.m = str5;
            L2.o = str6;
            L2.C = j4;
            arrayList.add(L2);
        }
        arrayList.add(cec.D(pf6.M0(2131752820, null)));
        if (!arrayList2.isEmpty()) {
            arrayList.size();
            cec e2 = cec.e(5, pf6.M0(2131752821, null));
            e2.s = true;
            arrayList.add(e2);
            arrayList.add(cec.D(null));
        }
        arrayList.size();
        arrayList.add(cec.d(6, 2131232362, pf6.M0(2131745514, null), m1a.a().a));
        arrayList.add(cec.D(pf6.M0(2131752815, null)));
        boolean z = d21.a;
    }

    @Override
    public final CharSequence a0() {
        return pf6.M0(2131752814, null);
    }

    @Override
    public final void b0(cec cecVar, View view) {
        View view2;
        int i;
        int i2;
        boolean z;
        int i3;
        int i4 = cecVar.d;
        if (i4 == 12) {
            mka.I();
            ((uqb) view).setChecked(mka.r0);
        } else if (i4 == 13) {
            mka.s0 = !mka.s0;
            SharedPreferences.Editor edit = zg7.e1().edit();
            edit.putBoolean("onlyLocalInstantView", mka.s0);
            edit.apply();
            ((uqb) view).setChecked(mka.s0);
        } else if (i4 == 17) {
            boolean z2 = !getMessagesController().T2();
            zg7 messagesController = getMessagesController();
            TL_account.TL_webBrowserSettings tL_webBrowserSettings = messagesController.o5;
            if (tL_webBrowserSettings != null) {
                messagesController.H5(tL_webBrowserSettings.open_external_browser, z2);
            }
            ((uqb) view).setChecked(z2);
            this.a.g3.O(true);
        } else if (i4 == 1) {
            zg7 messagesController2 = getMessagesController();
            TL_account.TL_webBrowserSettings tL_webBrowserSettings2 = messagesController2.o5;
            if (tL_webBrowserSettings2 != null) {
                messagesController2.H5(!tL_webBrowserSettings2.open_external_browser, tL_webBrowserSettings2.display_close_button);
            }
            boolean R2 = getMessagesController().R2();
            uqb uqbVar = (uqb) view;
            uqbVar.setChecked(R2);
            if (R2) {
                i3 = xtb.f6;
            } else {
                i3 = xtb.e6;
            }
            uqbVar.b(xtb.w0(null, i3, false), R2);
            this.a.g3.O(true);
        } else if (i4 == 10) {
            zg7 messagesController3 = getMessagesController();
            TL_account.TL_webBrowserSettings tL_webBrowserSettings3 = messagesController3.o5;
            if (tL_webBrowserSettings3 != null) {
                messagesController3.H5(tL_webBrowserSettings3.open_external_browser, true);
            }
            this.a.g3.O(true);
        } else if (i4 == 11) {
            zg7 messagesController4 = getMessagesController();
            TL_account.TL_webBrowserSettings tL_webBrowserSettings4 = messagesController4.o5;
            if (tL_webBrowserSettings4 != null) {
                messagesController4.H5(tL_webBrowserSettings4.open_external_browser, false);
            }
            this.a.g3.O(true);
        } else {
            String str = "";
            if (i4 == 2) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                String M0 = pf6.M0(2131752837, null);
                pd pdVar = alertDialog$Builder.a;
                pdVar.S = M0;
                if (this.h != 0) {
                    str = z00.k(new StringBuilder(" ("), ol.j0(this.h, false, false), ")");
                }
                pdVar.U = pf6.a0(null, null, 2131752836, str);
                alertDialog$Builder.j(pf6.M0(2131752058, null), new md(this) {
                    public final a4d b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void n(pd pdVar2, int i5) {
                        byte b = r2;
                        a4d a4dVar = this.b;
                        switch (b) {
                            case 0:
                                a.b.deleteDatabase("webview.db");
                                a.b.deleteDatabase("webviewCache.db");
                                WebStorage.getInstance().deleteAllData();
                                try {
                                    WebView webView = new WebView(a4dVar.getParentActivity());
                                    webView.clearCache(true);
                                    webView.clearHistory();
                                    webView.destroy();
                                } catch (Exception unused) {
                                }
                                try {
                                    File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file.exists()) {
                                        a4d.d0(file, Boolean.FALSE);
                                    }
                                } catch (Exception e) {
                                    ve4.g(e, true);
                                }
                                try {
                                    File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                    if (file2.exists()) {
                                        a4d.d0(file2, null);
                                    }
                                } catch (Exception e2) {
                                    ve4.g(e2, true);
                                }
                                ka4 c = ka4.c();
                                HashMap hashMap = (HashMap) c.d;
                                if (hashMap == null) {
                                    c.b = false;
                                    c.a = true;
                                    c.d = new HashMap();
                                } else {
                                    hashMap.clear();
                                }
                                c.e();
                                a4dVar.f0();
                                return;
                            case 1:
                                CookieManager cookieManager = CookieManager.getInstance();
                                cookieManager.removeAllCookies(null);
                                cookieManager.flush();
                                try {
                                    File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file3.exists()) {
                                        a4d.d0(file3, Boolean.TRUE);
                                    }
                                } catch (Exception e3) {
                                    ve4.g(e3, true);
                                }
                                a4dVar.f0();
                                return;
                            case 2:
                                try {
                                    y0e.c.clear();
                                    y0e.d.clear();
                                    File file4 = new File(qe4.A(4), "webhistory.dat");
                                    if (file4.exists()) {
                                        file4.delete();
                                    }
                                } catch (Exception e4) {
                                    ve4.g(e4, true);
                                }
                                a4dVar.r = 0L;
                                a4dVar.a.g3.O(true);
                                return;
                            default:
                                zg7 messagesController5 = a4dVar.getMessagesController();
                                TL_account.TL_webBrowserSettings tL_webBrowserSettings5 = messagesController5.o5;
                                if (tL_webBrowserSettings5 != null) {
                                    tL_webBrowserSettings5.open_external_browser = true;
                                    tL_webBrowserSettings5.display_close_button = true;
                                    tL_webBrowserSettings5.external_exceptions.clear();
                                    messagesController5.o5.inapp_exceptions.clear();
                                    messagesController5.d5(messagesController5.o5);
                                }
                                messagesController5.getConnectionsManager().sendRequestTyped(new TL_account.deleteWebBrowserSettingsExceptions(), new pc((byte) 0), new ic7(messagesController5, (byte) 4));
                                a4dVar.a.g3.O(true);
                                return;
                        }
                    }
                });
                alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
            } else if (i4 == 3) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                String M02 = pf6.M0(2131752835, null);
                pd pdVar2 = alertDialog$Builder2.a;
                pdVar2.S = M02;
                if (this.n != 0) {
                    str = z00.k(new StringBuilder(" ("), ol.j0(this.n, false, false), ")");
                }
                pdVar2.U = pf6.a0(null, null, 2131752834, str);
                alertDialog$Builder2.j(pf6.M0(2131752058, null), new md(this) {
                    public final a4d b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void n(pd pdVar22, int i5) {
                        byte b = r2;
                        a4d a4dVar = this.b;
                        switch (b) {
                            case 0:
                                a.b.deleteDatabase("webview.db");
                                a.b.deleteDatabase("webviewCache.db");
                                WebStorage.getInstance().deleteAllData();
                                try {
                                    WebView webView = new WebView(a4dVar.getParentActivity());
                                    webView.clearCache(true);
                                    webView.clearHistory();
                                    webView.destroy();
                                } catch (Exception unused) {
                                }
                                try {
                                    File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file.exists()) {
                                        a4d.d0(file, Boolean.FALSE);
                                    }
                                } catch (Exception e) {
                                    ve4.g(e, true);
                                }
                                try {
                                    File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                    if (file2.exists()) {
                                        a4d.d0(file2, null);
                                    }
                                } catch (Exception e2) {
                                    ve4.g(e2, true);
                                }
                                ka4 c = ka4.c();
                                HashMap hashMap = (HashMap) c.d;
                                if (hashMap == null) {
                                    c.b = false;
                                    c.a = true;
                                    c.d = new HashMap();
                                } else {
                                    hashMap.clear();
                                }
                                c.e();
                                a4dVar.f0();
                                return;
                            case 1:
                                CookieManager cookieManager = CookieManager.getInstance();
                                cookieManager.removeAllCookies(null);
                                cookieManager.flush();
                                try {
                                    File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file3.exists()) {
                                        a4d.d0(file3, Boolean.TRUE);
                                    }
                                } catch (Exception e3) {
                                    ve4.g(e3, true);
                                }
                                a4dVar.f0();
                                return;
                            case 2:
                                try {
                                    y0e.c.clear();
                                    y0e.d.clear();
                                    File file4 = new File(qe4.A(4), "webhistory.dat");
                                    if (file4.exists()) {
                                        file4.delete();
                                    }
                                } catch (Exception e4) {
                                    ve4.g(e4, true);
                                }
                                a4dVar.r = 0L;
                                a4dVar.a.g3.O(true);
                                return;
                            default:
                                zg7 messagesController5 = a4dVar.getMessagesController();
                                TL_account.TL_webBrowserSettings tL_webBrowserSettings5 = messagesController5.o5;
                                if (tL_webBrowserSettings5 != null) {
                                    tL_webBrowserSettings5.open_external_browser = true;
                                    tL_webBrowserSettings5.display_close_button = true;
                                    tL_webBrowserSettings5.external_exceptions.clear();
                                    messagesController5.o5.inapp_exceptions.clear();
                                    messagesController5.d5(messagesController5.o5);
                                }
                                messagesController5.getConnectionsManager().sendRequestTyped(new TL_account.deleteWebBrowserSettingsExceptions(), new pc((byte) 0), new ic7(messagesController5, (byte) 4));
                                a4dVar.a.g3.O(true);
                                return;
                        }
                    }
                });
                alertDialog$Builder2.g(pf6.M0(2131752562, null), null);
                alertDialog$Builder2.c(-1);
                alertDialog$Builder2.o();
            } else if (i4 == 7) {
                ArrayList a = y0e.a(null);
                int size = a.size();
                long j = Long.MAX_VALUE;
                int i5 = 0;
                while (i5 < size) {
                    Object obj = a.get(i5);
                    i5++;
                    j = Math.min(j, ((l11) obj).b);
                }
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                String M03 = pf6.M0(2131752828, null);
                pd pdVar3 = alertDialog$Builder3.a;
                pdVar3.S = M03;
                pdVar3.U = pf6.a0(null, null, 2131752827, pf6.u(j / 1000, false));
                alertDialog$Builder3.j(pf6.M0(2131752058, null), new md(this) {
                    public final a4d b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void n(pd pdVar22, int i52) {
                        byte b = r2;
                        a4d a4dVar = this.b;
                        switch (b) {
                            case 0:
                                a.b.deleteDatabase("webview.db");
                                a.b.deleteDatabase("webviewCache.db");
                                WebStorage.getInstance().deleteAllData();
                                try {
                                    WebView webView = new WebView(a4dVar.getParentActivity());
                                    webView.clearCache(true);
                                    webView.clearHistory();
                                    webView.destroy();
                                } catch (Exception unused) {
                                }
                                try {
                                    File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file.exists()) {
                                        a4d.d0(file, Boolean.FALSE);
                                    }
                                } catch (Exception e) {
                                    ve4.g(e, true);
                                }
                                try {
                                    File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                    if (file2.exists()) {
                                        a4d.d0(file2, null);
                                    }
                                } catch (Exception e2) {
                                    ve4.g(e2, true);
                                }
                                ka4 c = ka4.c();
                                HashMap hashMap = (HashMap) c.d;
                                if (hashMap == null) {
                                    c.b = false;
                                    c.a = true;
                                    c.d = new HashMap();
                                } else {
                                    hashMap.clear();
                                }
                                c.e();
                                a4dVar.f0();
                                return;
                            case 1:
                                CookieManager cookieManager = CookieManager.getInstance();
                                cookieManager.removeAllCookies(null);
                                cookieManager.flush();
                                try {
                                    File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file3.exists()) {
                                        a4d.d0(file3, Boolean.TRUE);
                                    }
                                } catch (Exception e3) {
                                    ve4.g(e3, true);
                                }
                                a4dVar.f0();
                                return;
                            case 2:
                                try {
                                    y0e.c.clear();
                                    y0e.d.clear();
                                    File file4 = new File(qe4.A(4), "webhistory.dat");
                                    if (file4.exists()) {
                                        file4.delete();
                                    }
                                } catch (Exception e4) {
                                    ve4.g(e4, true);
                                }
                                a4dVar.r = 0L;
                                a4dVar.a.g3.O(true);
                                return;
                            default:
                                zg7 messagesController5 = a4dVar.getMessagesController();
                                TL_account.TL_webBrowserSettings tL_webBrowserSettings5 = messagesController5.o5;
                                if (tL_webBrowserSettings5 != null) {
                                    tL_webBrowserSettings5.open_external_browser = true;
                                    tL_webBrowserSettings5.display_close_button = true;
                                    tL_webBrowserSettings5.external_exceptions.clear();
                                    messagesController5.o5.inapp_exceptions.clear();
                                    messagesController5.d5(messagesController5.o5);
                                }
                                messagesController5.getConnectionsManager().sendRequestTyped(new TL_account.deleteWebBrowserSettingsExceptions(), new pc((byte) 0), new ic7(messagesController5, (byte) 4));
                                a4dVar.a.g3.O(true);
                                return;
                        }
                    }
                });
                alertDialog$Builder3.g(pf6.M0(2131752562, null), null);
                alertDialog$Builder3.c(-1);
                alertDialog$Builder3.o();
            } else if (i4 == 9) {
                ik5[] ik5VarArr = {null};
                e ik5Var = new ik5(null, new pw9(this, ik5VarArr, (byte) 26));
                ik5VarArr[0] = ik5Var;
                presentFragment(ik5Var);
            } else if (i4 == 5) {
                AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                String M04 = pf6.M0(2131742481, null);
                pd pdVar4 = alertDialog$Builder4.a;
                pdVar4.S = M04;
                pdVar4.U = pf6.M0(2131742482, null);
                alertDialog$Builder4.j(pf6.M0(2131751555, null), new md(this) {
                    public final a4d b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void n(pd pdVar22, int i52) {
                        byte b = r2;
                        a4d a4dVar = this.b;
                        switch (b) {
                            case 0:
                                a.b.deleteDatabase("webview.db");
                                a.b.deleteDatabase("webviewCache.db");
                                WebStorage.getInstance().deleteAllData();
                                try {
                                    WebView webView = new WebView(a4dVar.getParentActivity());
                                    webView.clearCache(true);
                                    webView.clearHistory();
                                    webView.destroy();
                                } catch (Exception unused) {
                                }
                                try {
                                    File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file.exists()) {
                                        a4d.d0(file, Boolean.FALSE);
                                    }
                                } catch (Exception e) {
                                    ve4.g(e, true);
                                }
                                try {
                                    File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                    if (file2.exists()) {
                                        a4d.d0(file2, null);
                                    }
                                } catch (Exception e2) {
                                    ve4.g(e2, true);
                                }
                                ka4 c = ka4.c();
                                HashMap hashMap = (HashMap) c.d;
                                if (hashMap == null) {
                                    c.b = false;
                                    c.a = true;
                                    c.d = new HashMap();
                                } else {
                                    hashMap.clear();
                                }
                                c.e();
                                a4dVar.f0();
                                return;
                            case 1:
                                CookieManager cookieManager = CookieManager.getInstance();
                                cookieManager.removeAllCookies(null);
                                cookieManager.flush();
                                try {
                                    File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file3.exists()) {
                                        a4d.d0(file3, Boolean.TRUE);
                                    }
                                } catch (Exception e3) {
                                    ve4.g(e3, true);
                                }
                                a4dVar.f0();
                                return;
                            case 2:
                                try {
                                    y0e.c.clear();
                                    y0e.d.clear();
                                    File file4 = new File(qe4.A(4), "webhistory.dat");
                                    if (file4.exists()) {
                                        file4.delete();
                                    }
                                } catch (Exception e4) {
                                    ve4.g(e4, true);
                                }
                                a4dVar.r = 0L;
                                a4dVar.a.g3.O(true);
                                return;
                            default:
                                zg7 messagesController5 = a4dVar.getMessagesController();
                                TL_account.TL_webBrowserSettings tL_webBrowserSettings5 = messagesController5.o5;
                                if (tL_webBrowserSettings5 != null) {
                                    tL_webBrowserSettings5.open_external_browser = true;
                                    tL_webBrowserSettings5.display_close_button = true;
                                    tL_webBrowserSettings5.external_exceptions.clear();
                                    messagesController5.o5.inapp_exceptions.clear();
                                    messagesController5.d5(messagesController5.o5);
                                }
                                messagesController5.getConnectionsManager().sendRequestTyped(new TL_account.deleteWebBrowserSettingsExceptions(), new pc((byte) 0), new ic7(messagesController5, (byte) 4));
                                a4dVar.a.g3.O(true);
                                return;
                        }
                    }
                });
                alertDialog$Builder4.g(pf6.M0(2131752562, null), null);
                alertDialog$Builder4.c(-1);
                alertDialog$Builder4.o();
            } else if (cecVar.I(y3d.class)) {
                z3d z3dVar = (z3d) view;
                String str2 = z3dVar.e;
                cy5 I = cy5.I((ViewGroup) this.fragmentView, null, z3dVar);
                I.s = (short) 40;
                I.b(2131231792, pf6.M0(2131746035, null), new qzc(this, str2, (byte) 8), false);
                I.c0();
            } else {
                int i6 = cecVar.d;
                if (i6 == 6) {
                    if (getParentActivity() != null) {
                        AtomicReference atomicReference = new AtomicReference();
                        LinearLayout linearLayout = new LinearLayout(getParentActivity());
                        linearLayout.setOrientation(1);
                        ArrayList b = m1a.b();
                        int size2 = b.size();
                        CharSequence[] charSequenceArr = new CharSequence[size2];
                        for (int i7 = 0; i7 < size2; i7++) {
                            charSequenceArr[i7] = ((m1a) b.get(i7)).a;
                            t79 t79Var = new t79(getParentActivity(), null);
                            t79Var.setPadding(ol.M(4.0f), 0, ol.M(4.0f), 0);
                            t79Var.a(xtb.w0(null, xtb.g7, false), xtb.w0(null, xtb.E5, false));
                            CharSequence charSequence = charSequenceArr[i7];
                            if (i7 == mka.l0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            t79Var.b(charSequence, z);
                            int i8 = xtb.i6;
                            eg0 f0 = xtb.f0(xtb.w0(null, i8, false), 2, -1);
                            rub M = vub.M(i8);
                            t79Var.setBackground(f0);
                            vub.j(t79Var, f0, null, M, null);
                            linearLayout.addView(t79Var);
                            t79Var.setOnClickListener(new he(i7, view, atomicReference));
                        }
                        AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(getParentActivity());
                        String M05 = pf6.M0(2131745514, null);
                        pd pdVar5 = alertDialog$Builder5.a;
                        pdVar5.S = M05;
                        alertDialog$Builder5.n(linearLayout);
                        alertDialog$Builder5.g(pf6.M0(2131752562, null), null);
                        atomicReference.set(pdVar5);
                        showDialog(pdVar5);
                    }
                } else if (i6 == 15 || i6 == 16) {
                    boolean R22 = getMessagesController().R2();
                    if (getMessagesController().Q2(R22)) {
                        qj.r0(this, pf6.M0(2131742479, null), pf6.M0(2131742480, null), null);
                        return;
                    }
                    Activity parentActivity = getParentActivity();
                    stb resourceProvider = getResourceProvider();
                    sa saVar = new sa((byte) 11, this, R22);
                    Pattern pattern = qj.a;
                    Activity X = ol.X(parentActivity);
                    if (X != null) {
                        view2 = X.getCurrentFocus();
                    } else {
                        view2 = null;
                    }
                    pd[] pdVarArr = new pd[1];
                    AlertDialog$Builder alertDialog$Builder6 = new AlertDialog$Builder(0, resourceProvider, parentActivity);
                    if (R22) {
                        i = 2131752841;
                    } else {
                        i = 2131752840;
                    }
                    String M06 = pf6.M0(i, null);
                    pd pdVar6 = alertDialog$Builder6.a;
                    pdVar6.S = M06;
                    if (R22) {
                        i2 = 2131752843;
                    } else {
                        i2 = 2131752842;
                    }
                    pdVar6.U = pf6.M0(i2, null);
                    ?? editTextBoldCursor = new EditTextBoldCursor(parentActivity);
                    editTextBoldCursor.setTextSize(1, 16.0f);
                    int i9 = xtb.j5;
                    vub.X(editTextBoldCursor, i9, resourceProvider);
                    vub.D(editTextBoldCursor, xtb.Oi, resourceProvider);
                    editTextBoldCursor.setHint(pf6.M0(2131752844, null));
                    editTextBoldCursor.setInputType(17);
                    editTextBoldCursor.setImeOptions(6);
                    editTextBoldCursor.setSingleLine(true);
                    editTextBoldCursor.setFocusable(true);
                    editTextBoldCursor.setPadding(ol.M(16.0f), ol.M(13.0f), ol.M(16.0f), ol.M(13.0f));
                    editTextBoldCursor.setCursorWidth(1.5f);
                    editTextBoldCursor.B(xtb.q6, resourceProvider);
                    ShapeDrawable b0 = xtb.b0(ol.M(22.0f), xtb.p1(0.06f, xtb.v0(i9, resourceProvider)));
                    rub K = vub.K(0.06f, i9);
                    editTextBoldCursor.setBackground(b0);
                    vub.j(editTextBoldCursor, b0, K, null, resourceProvider);
                    rd7 rd7Var = new rd7(editTextBoldCursor, saVar, pdVarArr, view2, (byte) 7);
                    editTextBoldCursor.setOnEditorActionListener(new j(rd7Var, (byte) 2));
                    LinearLayout linearLayout2 = new LinearLayout(parentActivity);
                    linearLayout2.setOrientation(1);
                    linearLayout2.addView((View) editTextBoldCursor, tye.k(24.0f, 4.0f, 24.0f, 9.0f, -1, -2));
                    alertDialog$Builder6.b();
                    alertDialog$Builder6.n(linearLayout2);
                    pdVar6.a = Math.min(ol.M(320.0f), (ol.q.x * 85) / 100);
                    alertDialog$Builder6.j(pf6.M0(2131751311, null), new m0(rd7Var, (byte) 17));
                    alertDialog$Builder6.g(pf6.M0(2131752562, null), new ig((byte) 17));
                    pdVarArr[0] = pdVar6;
                    pdVar6.k0 = false;
                    pdVar6.setOnDismissListener(new o1(editTextBoldCursor, (byte) 4));
                    pdVarArr[0].setOnShowListener(new lf(editTextBoldCursor, (byte) 1));
                    pdVarArr[0].show();
                }
            }
        }
    }

    @Override
    public final boolean c0(cec cecVar, View view) {
        return false;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        Drawable mutate = context.getResources().getDrawable(2131232579).mutate();
        Drawable e = z00.e(context, 2131232580);
        int themedColor = getThemedColor(xtb.N6);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        mutate.setColorFilter(new PorterDuffColorFilter(themedColor, mode));
        e.setColorFilter(new PorterDuffColorFilter(getThemedColor(xtb.k7), mode));
        ca8 ca8Var = new ca8(mutate, e, (byte) 4);
        ca8Var.y = ol.M(2.0f);
        this.e = ca8Var;
        this.fragmentView = super.createView(context);
        this.a.y1();
        this.a.setSectionsDrawBackground(true);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        wa waVar;
        if (i == es7.U5 && (waVar = this.a) != null) {
            waVar.g3.O(true);
        }
    }

    public final void f0() {
        lfc lfcVar;
        ArrayList a = y0e.a(new bn9(this, (byte) 29));
        if (a != null) {
            this.r = a.size();
            wa waVar = this.a;
            if (waVar != null && (lfcVar = waVar.g3) != null && waVar.H) {
                lfcVar.O(true);
            }
        }
        Utilities.e.c(new iqc(this, (byte) 25));
    }

    @Override
    public final mc9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        f0();
        getNotificationCenter().b(this, es7.U5);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, es7.U5);
    }

    @Override
    public final void onThemeColorsChanged() {
        boolean z;
        super.onThemeColorsChanged();
        try {
            ca8 ca8Var = this.e;
            if (ca8Var != null) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                int themedColor = getThemedColor(xtb.N6);
                int themedColor2 = getThemedColor(xtb.k7);
                if (themedColor != this.s || themedColor2 != this.w) {
                    this.s = themedColor;
                    this.w = themedColor2;
                    Drawable drawable = ca8Var.a;
                    if (drawable != null) {
                        drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
                    }
                    Drawable drawable2 = ca8Var.b;
                    if (drawable2 != null) {
                        drawable2.setColorFilter(new PorterDuffColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY));
                    }
                    wa waVar = this.a;
                    if (waVar != null) {
                        waVar.m1();
                    }
                }
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
