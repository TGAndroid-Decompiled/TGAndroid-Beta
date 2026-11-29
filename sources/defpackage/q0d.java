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
public final class q0d extends pcc implements kp7 {
    public l78 e;
    public final vt f;
    public long h;
    public long n;
    public long r;
    public int s;
    public int w;

    public q0d(vt vtVar) {
        this.f = vtVar;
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
    public final void Z(ArrayList arrayList, ncc nccVar) {
        String str;
        ArrayList<TL_account.WebDomainException> arrayList2;
        ArrayList<TL_account.WebDomainException> arrayList3;
        boolean T2 = getMessagesController().T2();
        arrayList.size();
        String M0 = nd6.M0(2131752806, null);
        ebc ebcVar = new ebc(9);
        ebcVar.d = 1;
        ebcVar.m = M0;
        ebcVar.L(T2);
        arrayList.add(ebcVar);
        arrayList.add(ebc.C(nd6.M0(2131752805, null)));
        int i = 0;
        if (!T2) {
            getMessagesController().V2();
            ebc i2 = ebc.i(17, nd6.M0(2131742533, null));
            i2.L(getMessagesController().V2());
            arrayList.add(i2);
            arrayList.add(ebc.C(nd6.M0(2131742532, null)));
            arrayList.add(ebc.u(nd6.M0(2131752814, null)));
            arrayList.size();
            l78 l78Var = this.e;
            String M02 = nd6.M0(2131752798, null);
            ebc ebcVar2 = new ebc(3);
            ebcVar2.d = 16;
            ebcVar2.H = l78Var;
            ebcVar2.m = M02;
            ebcVar2.r = true;
            arrayList.add(ebcVar2);
            TL_account.TL_webBrowserSettings tL_webBrowserSettings = getMessagesController().p5;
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
                int i3 = o0d.b;
                ebc K = ebc.K(o0d.class);
                K.m = str2;
                K.o = str3;
                K.C = j;
                arrayList.add(K);
            }
            arrayList.add(ebc.C(nd6.M0(2131752815, null)));
            if (!arrayList3.isEmpty()) {
                arrayList.size();
                ebc e = ebc.e(5, nd6.M0(2131752797, null));
                e.s = true;
                arrayList.add(e);
                arrayList.add(ebc.C(null));
                return;
            }
            return;
        }
        arrayList.size();
        String M03 = nd6.M0(2131752811, null);
        long j2 = this.n;
        String str4 = "";
        if (j2 <= 0) {
            str = "";
        } else {
            str = hm.i0(j2, false, false);
        }
        arrayList.add(ebc.d(3, 2131231781, M03, str));
        arrayList.size();
        String M04 = nd6.M0(2131752813, null);
        long j3 = this.h;
        if (j3 > 0) {
            str4 = hm.i0(j3, false, false);
        }
        arrayList.add(ebc.d(2, 2131231780, M04, str4));
        arrayList.add(ebc.C(nd6.M0(2131752809, null)));
        if (this.r > 0) {
            arrayList.size();
            arrayList.add(ebc.c(9, 2131231782, nd6.M0(2131752799, null)));
            arrayList.size();
            arrayList.add(ebc.d(7, 2131231780, nd6.M0(2131752804, null), nd6.H(',', "BrowserSettingsHistoryPages", (int) this.r)));
            arrayList.add(ebc.C(null));
        }
        arrayList.add(ebc.u(nd6.M0(2131752795, null)));
        arrayList.size();
        l78 l78Var2 = this.e;
        String M05 = nd6.M0(2131752798, null);
        ebc ebcVar3 = new ebc(3);
        ebcVar3.d = 15;
        ebcVar3.H = l78Var2;
        ebcVar3.m = M05;
        ebcVar3.r = true;
        arrayList.add(ebcVar3);
        TL_account.TL_webBrowserSettings tL_webBrowserSettings2 = getMessagesController().p5;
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
            int i5 = o0d.b;
            ebc K2 = ebc.K(o0d.class);
            K2.m = str5;
            K2.o = str6;
            K2.C = j4;
            arrayList.add(K2);
        }
        arrayList.add(ebc.C(nd6.M0(2131752796, null)));
        if (!arrayList2.isEmpty()) {
            arrayList.size();
            ebc e2 = ebc.e(5, nd6.M0(2131752797, null));
            e2.s = true;
            arrayList.add(e2);
            arrayList.add(ebc.C(null));
        }
        arrayList.size();
        arrayList.add(ebc.d(6, 2131232360, nd6.M0(2131745495, null), ty9.a().a));
        arrayList.add(ebc.C(nd6.M0(2131752791, null)));
        boolean z = f21.a;
    }

    @Override
    public final CharSequence a0() {
        return nd6.M0(2131752790, null);
    }

    @Override
    public final void b0(ebc ebcVar, View view) {
        View view2;
        int i;
        int i2;
        boolean z;
        int i3;
        int i4 = ebcVar.d;
        if (i4 == 12) {
            rha.I();
            ((xnb) view).setChecked(rha.s0);
        } else if (i4 == 13) {
            rha.t0 = !rha.t0;
            SharedPreferences.Editor edit = ye7.f1().edit();
            edit.putBoolean("onlyLocalInstantView", rha.t0);
            edit.apply();
            ((xnb) view).setChecked(rha.t0);
        } else if (i4 == 17) {
            boolean z2 = !getMessagesController().V2();
            ye7 messagesController = getMessagesController();
            TL_account.TL_webBrowserSettings tL_webBrowserSettings = messagesController.p5;
            if (tL_webBrowserSettings != null) {
                messagesController.J5(tL_webBrowserSettings.open_external_browser, z2);
            }
            ((xnb) view).setChecked(z2);
            this.a.g3.O(true);
        } else if (i4 == 1) {
            ye7 messagesController2 = getMessagesController();
            TL_account.TL_webBrowserSettings tL_webBrowserSettings2 = messagesController2.p5;
            if (tL_webBrowserSettings2 != null) {
                messagesController2.J5(!tL_webBrowserSettings2.open_external_browser, tL_webBrowserSettings2.display_close_button);
            }
            boolean T2 = getMessagesController().T2();
            xnb xnbVar = (xnb) view;
            xnbVar.setChecked(T2);
            if (T2) {
                i3 = brb.f6;
            } else {
                i3 = brb.e6;
            }
            xnbVar.b(brb.w0(null, i3, false), T2);
            this.a.g3.O(true);
        } else if (i4 == 10) {
            ye7 messagesController3 = getMessagesController();
            TL_account.TL_webBrowserSettings tL_webBrowserSettings3 = messagesController3.p5;
            if (tL_webBrowserSettings3 != null) {
                messagesController3.J5(tL_webBrowserSettings3.open_external_browser, true);
            }
            this.a.g3.O(true);
        } else if (i4 == 11) {
            ye7 messagesController4 = getMessagesController();
            TL_account.TL_webBrowserSettings tL_webBrowserSettings4 = messagesController4.p5;
            if (tL_webBrowserSettings4 != null) {
                messagesController4.J5(tL_webBrowserSettings4.open_external_browser, false);
            }
            this.a.g3.O(true);
        } else {
            String str = "";
            if (i4 == 2) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                String M0 = nd6.M0(2131752813, null);
                ie ieVar = alertDialog$Builder.a;
                ieVar.S = M0;
                if (this.h != 0) {
                    str = b10.k(new StringBuilder(" ("), hm.i0(this.h, false, false), ")");
                }
                ieVar.U = nd6.a0(null, null, 2131752812, str);
                alertDialog$Builder.j(nd6.M0(2131752034, null), new fe(this) {
                    public final q0d b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void v(ie ieVar2, int i5) {
                        byte b = r2;
                        q0d q0dVar = this.b;
                        switch (b) {
                            case 0:
                                a.b.deleteDatabase("webview.db");
                                a.b.deleteDatabase("webviewCache.db");
                                WebStorage.getInstance().deleteAllData();
                                try {
                                    WebView webView = new WebView(q0dVar.getParentActivity());
                                    webView.clearCache(true);
                                    webView.clearHistory();
                                    webView.destroy();
                                } catch (Exception unused) {
                                }
                                try {
                                    File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file.exists()) {
                                        q0d.d0(file, Boolean.FALSE);
                                    }
                                } catch (Exception e) {
                                    fd4.g(e, true);
                                }
                                try {
                                    File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                    if (file2.exists()) {
                                        q0d.d0(file2, null);
                                    }
                                } catch (Exception e2) {
                                    fd4.g(e2, true);
                                }
                                m94 c = m94.c();
                                HashMap hashMap = (HashMap) c.d;
                                if (hashMap == null) {
                                    c.b = false;
                                    c.a = true;
                                    c.d = new HashMap();
                                } else {
                                    hashMap.clear();
                                }
                                c.e();
                                q0dVar.f0();
                                return;
                            case 1:
                                CookieManager cookieManager = CookieManager.getInstance();
                                cookieManager.removeAllCookies(null);
                                cookieManager.flush();
                                try {
                                    File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file3.exists()) {
                                        q0d.d0(file3, Boolean.TRUE);
                                    }
                                } catch (Exception e3) {
                                    fd4.g(e3, true);
                                }
                                q0dVar.f0();
                                return;
                            case 2:
                                try {
                                    dxd.c.clear();
                                    dxd.d.clear();
                                    File file4 = new File(ad4.z(4), "webhistory.dat");
                                    if (file4.exists()) {
                                        file4.delete();
                                    }
                                } catch (Exception e4) {
                                    fd4.g(e4, true);
                                }
                                q0dVar.r = 0L;
                                q0dVar.a.g3.O(true);
                                return;
                            default:
                                ye7 messagesController5 = q0dVar.getMessagesController();
                                TL_account.TL_webBrowserSettings tL_webBrowserSettings5 = messagesController5.p5;
                                if (tL_webBrowserSettings5 != null) {
                                    tL_webBrowserSettings5.open_external_browser = true;
                                    tL_webBrowserSettings5.display_close_button = true;
                                    tL_webBrowserSettings5.external_exceptions.clear();
                                    messagesController5.p5.inapp_exceptions.clear();
                                    messagesController5.f5(messagesController5.p5);
                                }
                                messagesController5.getConnectionsManager().sendRequestTyped(new TL_account.deleteWebBrowserSettingsExceptions(), new lc((byte) 0), new ia7(messagesController5, (byte) 4));
                                q0dVar.a.g3.O(true);
                                return;
                        }
                    }
                });
                alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
            } else if (i4 == 3) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                String M02 = nd6.M0(2131752811, null);
                ie ieVar2 = alertDialog$Builder2.a;
                ieVar2.S = M02;
                if (this.n != 0) {
                    str = b10.k(new StringBuilder(" ("), hm.i0(this.n, false, false), ")");
                }
                ieVar2.U = nd6.a0(null, null, 2131752810, str);
                alertDialog$Builder2.j(nd6.M0(2131752034, null), new fe(this) {
                    public final q0d b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void v(ie ieVar22, int i5) {
                        byte b = r2;
                        q0d q0dVar = this.b;
                        switch (b) {
                            case 0:
                                a.b.deleteDatabase("webview.db");
                                a.b.deleteDatabase("webviewCache.db");
                                WebStorage.getInstance().deleteAllData();
                                try {
                                    WebView webView = new WebView(q0dVar.getParentActivity());
                                    webView.clearCache(true);
                                    webView.clearHistory();
                                    webView.destroy();
                                } catch (Exception unused) {
                                }
                                try {
                                    File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file.exists()) {
                                        q0d.d0(file, Boolean.FALSE);
                                    }
                                } catch (Exception e) {
                                    fd4.g(e, true);
                                }
                                try {
                                    File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                    if (file2.exists()) {
                                        q0d.d0(file2, null);
                                    }
                                } catch (Exception e2) {
                                    fd4.g(e2, true);
                                }
                                m94 c = m94.c();
                                HashMap hashMap = (HashMap) c.d;
                                if (hashMap == null) {
                                    c.b = false;
                                    c.a = true;
                                    c.d = new HashMap();
                                } else {
                                    hashMap.clear();
                                }
                                c.e();
                                q0dVar.f0();
                                return;
                            case 1:
                                CookieManager cookieManager = CookieManager.getInstance();
                                cookieManager.removeAllCookies(null);
                                cookieManager.flush();
                                try {
                                    File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file3.exists()) {
                                        q0d.d0(file3, Boolean.TRUE);
                                    }
                                } catch (Exception e3) {
                                    fd4.g(e3, true);
                                }
                                q0dVar.f0();
                                return;
                            case 2:
                                try {
                                    dxd.c.clear();
                                    dxd.d.clear();
                                    File file4 = new File(ad4.z(4), "webhistory.dat");
                                    if (file4.exists()) {
                                        file4.delete();
                                    }
                                } catch (Exception e4) {
                                    fd4.g(e4, true);
                                }
                                q0dVar.r = 0L;
                                q0dVar.a.g3.O(true);
                                return;
                            default:
                                ye7 messagesController5 = q0dVar.getMessagesController();
                                TL_account.TL_webBrowserSettings tL_webBrowserSettings5 = messagesController5.p5;
                                if (tL_webBrowserSettings5 != null) {
                                    tL_webBrowserSettings5.open_external_browser = true;
                                    tL_webBrowserSettings5.display_close_button = true;
                                    tL_webBrowserSettings5.external_exceptions.clear();
                                    messagesController5.p5.inapp_exceptions.clear();
                                    messagesController5.f5(messagesController5.p5);
                                }
                                messagesController5.getConnectionsManager().sendRequestTyped(new TL_account.deleteWebBrowserSettingsExceptions(), new lc((byte) 0), new ia7(messagesController5, (byte) 4));
                                q0dVar.a.g3.O(true);
                                return;
                        }
                    }
                });
                alertDialog$Builder2.g(nd6.M0(2131752538, null), null);
                alertDialog$Builder2.c(-1);
                alertDialog$Builder2.o();
            } else if (i4 == 7) {
                ArrayList a = dxd.a(null);
                int size = a.size();
                long j = Long.MAX_VALUE;
                int i5 = 0;
                while (i5 < size) {
                    Object obj = a.get(i5);
                    i5++;
                    j = Math.min(j, ((n11) obj).b);
                }
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                String M03 = nd6.M0(2131752804, null);
                ie ieVar3 = alertDialog$Builder3.a;
                ieVar3.S = M03;
                ieVar3.U = nd6.a0(null, null, 2131752803, nd6.u(j / 1000, false));
                alertDialog$Builder3.j(nd6.M0(2131752034, null), new fe(this) {
                    public final q0d b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void v(ie ieVar22, int i52) {
                        byte b = r2;
                        q0d q0dVar = this.b;
                        switch (b) {
                            case 0:
                                a.b.deleteDatabase("webview.db");
                                a.b.deleteDatabase("webviewCache.db");
                                WebStorage.getInstance().deleteAllData();
                                try {
                                    WebView webView = new WebView(q0dVar.getParentActivity());
                                    webView.clearCache(true);
                                    webView.clearHistory();
                                    webView.destroy();
                                } catch (Exception unused) {
                                }
                                try {
                                    File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file.exists()) {
                                        q0d.d0(file, Boolean.FALSE);
                                    }
                                } catch (Exception e) {
                                    fd4.g(e, true);
                                }
                                try {
                                    File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                    if (file2.exists()) {
                                        q0d.d0(file2, null);
                                    }
                                } catch (Exception e2) {
                                    fd4.g(e2, true);
                                }
                                m94 c = m94.c();
                                HashMap hashMap = (HashMap) c.d;
                                if (hashMap == null) {
                                    c.b = false;
                                    c.a = true;
                                    c.d = new HashMap();
                                } else {
                                    hashMap.clear();
                                }
                                c.e();
                                q0dVar.f0();
                                return;
                            case 1:
                                CookieManager cookieManager = CookieManager.getInstance();
                                cookieManager.removeAllCookies(null);
                                cookieManager.flush();
                                try {
                                    File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file3.exists()) {
                                        q0d.d0(file3, Boolean.TRUE);
                                    }
                                } catch (Exception e3) {
                                    fd4.g(e3, true);
                                }
                                q0dVar.f0();
                                return;
                            case 2:
                                try {
                                    dxd.c.clear();
                                    dxd.d.clear();
                                    File file4 = new File(ad4.z(4), "webhistory.dat");
                                    if (file4.exists()) {
                                        file4.delete();
                                    }
                                } catch (Exception e4) {
                                    fd4.g(e4, true);
                                }
                                q0dVar.r = 0L;
                                q0dVar.a.g3.O(true);
                                return;
                            default:
                                ye7 messagesController5 = q0dVar.getMessagesController();
                                TL_account.TL_webBrowserSettings tL_webBrowserSettings5 = messagesController5.p5;
                                if (tL_webBrowserSettings5 != null) {
                                    tL_webBrowserSettings5.open_external_browser = true;
                                    tL_webBrowserSettings5.display_close_button = true;
                                    tL_webBrowserSettings5.external_exceptions.clear();
                                    messagesController5.p5.inapp_exceptions.clear();
                                    messagesController5.f5(messagesController5.p5);
                                }
                                messagesController5.getConnectionsManager().sendRequestTyped(new TL_account.deleteWebBrowserSettingsExceptions(), new lc((byte) 0), new ia7(messagesController5, (byte) 4));
                                q0dVar.a.g3.O(true);
                                return;
                        }
                    }
                });
                alertDialog$Builder3.g(nd6.M0(2131752538, null), null);
                alertDialog$Builder3.c(-1);
                alertDialog$Builder3.o();
            } else if (i4 == 9) {
                ii5[] ii5VarArr = {null};
                e ii5Var = new ii5(null, new xt9(this, ii5VarArr, (byte) 26));
                ii5VarArr[0] = ii5Var;
                presentFragment(ii5Var);
            } else if (i4 == 5) {
                AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                String M04 = nd6.M0(2131742536, null);
                ie ieVar4 = alertDialog$Builder4.a;
                ieVar4.S = M04;
                ieVar4.U = nd6.M0(2131742537, null);
                alertDialog$Builder4.j(nd6.M0(2131751531, null), new fe(this) {
                    public final q0d b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void v(ie ieVar22, int i52) {
                        byte b = r2;
                        q0d q0dVar = this.b;
                        switch (b) {
                            case 0:
                                a.b.deleteDatabase("webview.db");
                                a.b.deleteDatabase("webviewCache.db");
                                WebStorage.getInstance().deleteAllData();
                                try {
                                    WebView webView = new WebView(q0dVar.getParentActivity());
                                    webView.clearCache(true);
                                    webView.clearHistory();
                                    webView.destroy();
                                } catch (Exception unused) {
                                }
                                try {
                                    File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file.exists()) {
                                        q0d.d0(file, Boolean.FALSE);
                                    }
                                } catch (Exception e) {
                                    fd4.g(e, true);
                                }
                                try {
                                    File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                    if (file2.exists()) {
                                        q0d.d0(file2, null);
                                    }
                                } catch (Exception e2) {
                                    fd4.g(e2, true);
                                }
                                m94 c = m94.c();
                                HashMap hashMap = (HashMap) c.d;
                                if (hashMap == null) {
                                    c.b = false;
                                    c.a = true;
                                    c.d = new HashMap();
                                } else {
                                    hashMap.clear();
                                }
                                c.e();
                                q0dVar.f0();
                                return;
                            case 1:
                                CookieManager cookieManager = CookieManager.getInstance();
                                cookieManager.removeAllCookies(null);
                                cookieManager.flush();
                                try {
                                    File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file3.exists()) {
                                        q0d.d0(file3, Boolean.TRUE);
                                    }
                                } catch (Exception e3) {
                                    fd4.g(e3, true);
                                }
                                q0dVar.f0();
                                return;
                            case 2:
                                try {
                                    dxd.c.clear();
                                    dxd.d.clear();
                                    File file4 = new File(ad4.z(4), "webhistory.dat");
                                    if (file4.exists()) {
                                        file4.delete();
                                    }
                                } catch (Exception e4) {
                                    fd4.g(e4, true);
                                }
                                q0dVar.r = 0L;
                                q0dVar.a.g3.O(true);
                                return;
                            default:
                                ye7 messagesController5 = q0dVar.getMessagesController();
                                TL_account.TL_webBrowserSettings tL_webBrowserSettings5 = messagesController5.p5;
                                if (tL_webBrowserSettings5 != null) {
                                    tL_webBrowserSettings5.open_external_browser = true;
                                    tL_webBrowserSettings5.display_close_button = true;
                                    tL_webBrowserSettings5.external_exceptions.clear();
                                    messagesController5.p5.inapp_exceptions.clear();
                                    messagesController5.f5(messagesController5.p5);
                                }
                                messagesController5.getConnectionsManager().sendRequestTyped(new TL_account.deleteWebBrowserSettingsExceptions(), new lc((byte) 0), new ia7(messagesController5, (byte) 4));
                                q0dVar.a.g3.O(true);
                                return;
                        }
                    }
                });
                alertDialog$Builder4.g(nd6.M0(2131752538, null), null);
                alertDialog$Builder4.c(-1);
                alertDialog$Builder4.o();
            } else if (ebcVar.H(o0d.class)) {
                p0d p0dVar = (p0d) view;
                String str2 = p0dVar.e;
                bw5 G = bw5.G((ViewGroup) this.fragmentView, null, p0dVar);
                G.s = (short) 40;
                G.b(2131231790, nd6.M0(2131746016, null), new hzc(this, str2, (byte) 4), false);
                G.a0();
            } else {
                int i6 = ebcVar.d;
                if (i6 == 6) {
                    if (getParentActivity() != null) {
                        AtomicReference atomicReference = new AtomicReference();
                        LinearLayout linearLayout = new LinearLayout(getParentActivity());
                        linearLayout.setOrientation(1);
                        ArrayList b = ty9.b();
                        int size2 = b.size();
                        CharSequence[] charSequenceArr = new CharSequence[size2];
                        for (int i7 = 0; i7 < size2; i7++) {
                            charSequenceArr[i7] = ((ty9) b.get(i7)).a;
                            y49 y49Var = new y49(getParentActivity(), null);
                            y49Var.setPadding(hm.L(4.0f), 0, hm.L(4.0f), 0);
                            y49Var.a(brb.w0(null, brb.g7, false), brb.w0(null, brb.E5, false));
                            CharSequence charSequence = charSequenceArr[i7];
                            if (i7 == rha.m0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            y49Var.b(charSequence, z);
                            int i8 = brb.i6;
                            hg0 f0 = brb.f0(brb.w0(null, i8, false), 2, -1);
                            wrb M = asb.M(i8);
                            y49Var.setBackground(f0);
                            asb.j(y49Var, f0, null, M, null);
                            linearLayout.addView(y49Var);
                            y49Var.setOnClickListener(new af(i7, view, atomicReference));
                        }
                        AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(getParentActivity());
                        String M05 = nd6.M0(2131745495, null);
                        ie ieVar5 = alertDialog$Builder5.a;
                        ieVar5.S = M05;
                        alertDialog$Builder5.n(linearLayout);
                        alertDialog$Builder5.g(nd6.M0(2131752538, null), null);
                        atomicReference.set(ieVar5);
                        showDialog(ieVar5);
                    }
                } else if (i6 == 15 || i6 == 16) {
                    boolean T22 = getMessagesController().T2();
                    if (getMessagesController().S2(T22)) {
                        jk.r0(this, nd6.M0(2131742534, null), nd6.M0(2131742535, null), null);
                        return;
                    }
                    Activity parentActivity = getParentActivity();
                    wqb resourceProvider = getResourceProvider();
                    sa saVar = new sa((byte) 11, this, T22);
                    Pattern pattern = jk.a;
                    Activity W = hm.W(parentActivity);
                    if (W != null) {
                        view2 = W.getCurrentFocus();
                    } else {
                        view2 = null;
                    }
                    ie[] ieVarArr = new ie[1];
                    AlertDialog$Builder alertDialog$Builder6 = new AlertDialog$Builder(0, resourceProvider, parentActivity);
                    if (T22) {
                        i = 2131752817;
                    } else {
                        i = 2131752816;
                    }
                    String M06 = nd6.M0(i, null);
                    ie ieVar6 = alertDialog$Builder6.a;
                    ieVar6.S = M06;
                    if (T22) {
                        i2 = 2131752819;
                    } else {
                        i2 = 2131752818;
                    }
                    ieVar6.U = nd6.M0(i2, null);
                    ?? editTextBoldCursor = new EditTextBoldCursor(parentActivity);
                    editTextBoldCursor.setTextSize(1, 16.0f);
                    int i9 = brb.j5;
                    asb.X(editTextBoldCursor, i9, resourceProvider);
                    asb.D(editTextBoldCursor, brb.Oi, resourceProvider);
                    editTextBoldCursor.setHint(nd6.M0(2131752820, null));
                    editTextBoldCursor.setInputType(17);
                    editTextBoldCursor.setImeOptions(6);
                    editTextBoldCursor.setSingleLine(true);
                    editTextBoldCursor.setFocusable(true);
                    editTextBoldCursor.setPadding(hm.L(16.0f), hm.L(13.0f), hm.L(16.0f), hm.L(13.0f));
                    editTextBoldCursor.setCursorWidth(1.5f);
                    editTextBoldCursor.A(brb.q6, resourceProvider);
                    ShapeDrawable b0 = brb.b0(hm.L(22.0f), brb.p1(0.06f, brb.v0(i9, resourceProvider)));
                    wrb K = asb.K(0.06f, i9);
                    editTextBoldCursor.setBackground(b0);
                    asb.j(editTextBoldCursor, b0, K, null, resourceProvider);
                    rb7 rb7Var = new rb7(editTextBoldCursor, saVar, ieVarArr, view2, (byte) 7);
                    editTextBoldCursor.setOnEditorActionListener(new j(rb7Var, (byte) 3));
                    LinearLayout linearLayout2 = new LinearLayout(parentActivity);
                    linearLayout2.setOrientation(1);
                    linearLayout2.addView((View) editTextBoldCursor, dve.k(24.0f, 4.0f, 24.0f, 9.0f, -1, -2));
                    alertDialog$Builder6.b();
                    alertDialog$Builder6.n(linearLayout2);
                    ieVar6.a = Math.min(hm.L(320.0f), (hm.q.x * 85) / 100);
                    alertDialog$Builder6.j(nd6.M0(2131751287, null), new m0(rb7Var, (byte) 19));
                    alertDialog$Builder6.g(nd6.M0(2131752538, null), new bh((byte) 17));
                    ieVarArr[0] = ieVar6;
                    ieVar6.k0 = false;
                    ieVar6.setOnDismissListener(new o1(editTextBoldCursor, (byte) 4));
                    ieVarArr[0].setOnShowListener(new eg(editTextBoldCursor, (byte) 1));
                    ieVarArr[0].show();
                }
            }
        }
    }

    @Override
    public final boolean c0(ebc ebcVar, View view) {
        return false;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        Drawable mutate = context.getResources().getDrawable(2131232576).mutate();
        Drawable e = b10.e(context, 2131232577);
        int themedColor = getThemedColor(brb.N6);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        mutate.setColorFilter(new PorterDuffColorFilter(themedColor, mode));
        e.setColorFilter(new PorterDuffColorFilter(getThemedColor(brb.k7), mode));
        l78 l78Var = new l78(mutate, e, (byte) 4);
        l78Var.y = hm.L(2.0f);
        this.e = l78Var;
        this.fragmentView = super.createView(context);
        this.a.t1();
        this.a.setSectionsDrawBackground(true);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        wa waVar;
        if (i == op7.U5 && (waVar = this.a) != null) {
            waVar.g3.O(true);
        }
    }

    public final void f0() {
        ncc nccVar;
        ArrayList a = dxd.a(new kk9(this, (byte) 29));
        if (a != null) {
            this.r = a.size();
            wa waVar = this.a;
            if (waVar != null && (nccVar = waVar.g3) != null && waVar.H) {
                nccVar.O(true);
            }
        }
        Utilities.e.c(new boc(this, (byte) 22));
    }

    @Override
    public final u99 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        f0();
        getNotificationCenter().b(this, op7.U5);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, op7.U5);
    }

    @Override
    public final void onThemeColorsChanged() {
        boolean z;
        super.onThemeColorsChanged();
        try {
            l78 l78Var = this.e;
            if (l78Var != null) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                int themedColor = getThemedColor(brb.N6);
                int themedColor2 = getThemedColor(brb.k7);
                if (themedColor != this.s || themedColor2 != this.w) {
                    this.s = themedColor;
                    this.w = themedColor2;
                    Drawable drawable = l78Var.a;
                    if (drawable != null) {
                        drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
                    }
                    Drawable drawable2 = l78Var.b;
                    if (drawable2 != null) {
                        drawable2.setColorFilter(new PorterDuffColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY));
                    }
                    wa waVar = this.a;
                    if (waVar != null) {
                        waVar.j1();
                    }
                }
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
