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
public final class b3d extends sec implements kr7 {
    public m98 e;
    public final ts f;
    public long h;
    public long n;
    public long r;
    public int s;
    public int w;

    public b3d(ts tsVar) {
        this.f = tsVar;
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
    public final void Z(ArrayList arrayList, qec qecVar) {
        String str;
        ArrayList<TL_account.WebDomainException> arrayList2;
        ArrayList<TL_account.WebDomainException> arrayList3;
        boolean S2 = getMessagesController().S2();
        arrayList.size();
        String M0 = ue6.M0(2131752830, null);
        hdc hdcVar = new hdc(9);
        hdcVar.d = 1;
        hdcVar.m = M0;
        hdcVar.M(S2);
        arrayList.add(hdcVar);
        arrayList.add(hdc.D(ue6.M0(2131752829, null)));
        int i = 0;
        if (!S2) {
            getMessagesController().U2();
            hdc i2 = hdc.i(17, ue6.M0(2131742482, null));
            i2.M(getMessagesController().U2());
            arrayList.add(i2);
            arrayList.add(hdc.D(ue6.M0(2131742481, null)));
            arrayList.add(hdc.v(ue6.M0(2131752838, null)));
            arrayList.size();
            m98 m98Var = this.e;
            String M02 = ue6.M0(2131752822, null);
            hdc hdcVar2 = new hdc(3);
            hdcVar2.d = 16;
            hdcVar2.H = m98Var;
            hdcVar2.m = M02;
            hdcVar2.r = true;
            arrayList.add(hdcVar2);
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
                int i3 = z2d.b;
                hdc L = hdc.L(z2d.class);
                L.m = str2;
                L.o = str3;
                L.C = j;
                arrayList.add(L);
            }
            arrayList.add(hdc.D(ue6.M0(2131752839, null)));
            if (!arrayList3.isEmpty()) {
                arrayList.size();
                hdc e = hdc.e(5, ue6.M0(2131752821, null));
                e.s = true;
                arrayList.add(e);
                arrayList.add(hdc.D(null));
                return;
            }
            return;
        }
        arrayList.size();
        String M03 = ue6.M0(2131752835, null);
        long j2 = this.n;
        String str4 = "";
        if (j2 <= 0) {
            str = "";
        } else {
            str = gl.j0(j2, false, false);
        }
        arrayList.add(hdc.d(3, 2131231783, M03, str));
        arrayList.size();
        String M04 = ue6.M0(2131752837, null);
        long j3 = this.h;
        if (j3 > 0) {
            str4 = gl.j0(j3, false, false);
        }
        arrayList.add(hdc.d(2, 2131231782, M04, str4));
        arrayList.add(hdc.D(ue6.M0(2131752833, null)));
        if (this.r > 0) {
            arrayList.size();
            arrayList.add(hdc.c(9, 2131231784, ue6.M0(2131752823, null)));
            arrayList.size();
            arrayList.add(hdc.d(7, 2131231782, ue6.M0(2131752828, null), ue6.H(',', "BrowserSettingsHistoryPages", (int) this.r)));
            arrayList.add(hdc.D(null));
        }
        arrayList.add(hdc.v(ue6.M0(2131752819, null)));
        arrayList.size();
        m98 m98Var2 = this.e;
        String M05 = ue6.M0(2131752822, null);
        hdc hdcVar3 = new hdc(3);
        hdcVar3.d = 15;
        hdcVar3.H = m98Var2;
        hdcVar3.m = M05;
        hdcVar3.r = true;
        arrayList.add(hdcVar3);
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
            int i5 = z2d.b;
            hdc L2 = hdc.L(z2d.class);
            L2.m = str5;
            L2.o = str6;
            L2.C = j4;
            arrayList.add(L2);
        }
        arrayList.add(hdc.D(ue6.M0(2131752820, null)));
        if (!arrayList2.isEmpty()) {
            arrayList.size();
            hdc e2 = hdc.e(5, ue6.M0(2131752821, null));
            e2.s = true;
            arrayList.add(e2);
            arrayList.add(hdc.D(null));
        }
        arrayList.size();
        arrayList.add(hdc.d(6, 2131232362, ue6.M0(2131745517, null), w0a.a().a));
        arrayList.add(hdc.D(ue6.M0(2131752815, null)));
        boolean z = r11.a;
    }

    @Override
    public final CharSequence a0() {
        return ue6.M0(2131752814, null);
    }

    @Override
    public final void b0(hdc hdcVar, View view) {
        View view2;
        int i;
        int i2;
        boolean z;
        int i3;
        int i4 = hdcVar.d;
        if (i4 == 12) {
            wja.I();
            ((bqb) view).setChecked(wja.s0);
        } else if (i4 == 13) {
            wja.t0 = !wja.t0;
            SharedPreferences.Editor edit = fg7.e1().edit();
            edit.putBoolean("onlyLocalInstantView", wja.t0);
            edit.apply();
            ((bqb) view).setChecked(wja.t0);
        } else if (i4 == 17) {
            boolean z2 = !getMessagesController().U2();
            fg7 messagesController = getMessagesController();
            TL_account.TL_webBrowserSettings tL_webBrowserSettings = messagesController.o5;
            if (tL_webBrowserSettings != null) {
                messagesController.I5(tL_webBrowserSettings.open_external_browser, z2);
            }
            ((bqb) view).setChecked(z2);
            this.a.g3.O(true);
        } else if (i4 == 1) {
            fg7 messagesController2 = getMessagesController();
            TL_account.TL_webBrowserSettings tL_webBrowserSettings2 = messagesController2.o5;
            if (tL_webBrowserSettings2 != null) {
                messagesController2.I5(!tL_webBrowserSettings2.open_external_browser, tL_webBrowserSettings2.display_close_button);
            }
            boolean S2 = getMessagesController().S2();
            bqb bqbVar = (bqb) view;
            bqbVar.setChecked(S2);
            if (S2) {
                i3 = etb.f6;
            } else {
                i3 = etb.e6;
            }
            bqbVar.b(etb.w0(null, i3, false), S2);
            this.a.g3.O(true);
        } else if (i4 == 10) {
            fg7 messagesController3 = getMessagesController();
            TL_account.TL_webBrowserSettings tL_webBrowserSettings3 = messagesController3.o5;
            if (tL_webBrowserSettings3 != null) {
                messagesController3.I5(tL_webBrowserSettings3.open_external_browser, true);
            }
            this.a.g3.O(true);
        } else if (i4 == 11) {
            fg7 messagesController4 = getMessagesController();
            TL_account.TL_webBrowserSettings tL_webBrowserSettings4 = messagesController4.o5;
            if (tL_webBrowserSettings4 != null) {
                messagesController4.I5(tL_webBrowserSettings4.open_external_browser, false);
            }
            this.a.g3.O(true);
        } else {
            String str = "";
            if (i4 == 2) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                String M0 = ue6.M0(2131752837, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                if (this.h != 0) {
                    str = m00.k(new StringBuilder(" ("), gl.j0(this.h, false, false), ")");
                }
                hdVar.U = ue6.a0(null, null, 2131752836, str);
                alertDialog$Builder.j(ue6.M0(2131752058, null), new ed(this) {
                    public final b3d b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void r(hd hdVar2, int i5) {
                        byte b = r2;
                        b3d b3dVar = this.b;
                        switch (b) {
                            case 0:
                                a.b.deleteDatabase("webview.db");
                                a.b.deleteDatabase("webviewCache.db");
                                WebStorage.getInstance().deleteAllData();
                                try {
                                    WebView webView = new WebView(b3dVar.getParentActivity());
                                    webView.clearCache(true);
                                    webView.clearHistory();
                                    webView.destroy();
                                } catch (Exception unused) {
                                }
                                try {
                                    File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file.exists()) {
                                        b3d.d0(file, Boolean.FALSE);
                                    }
                                } catch (Exception e) {
                                    zd4.g(e, true);
                                }
                                try {
                                    File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                    if (file2.exists()) {
                                        b3d.d0(file2, null);
                                    }
                                } catch (Exception e2) {
                                    zd4.g(e2, true);
                                }
                                p94 c = p94.c();
                                HashMap hashMap = (HashMap) c.d;
                                if (hashMap == null) {
                                    c.b = false;
                                    c.a = true;
                                    c.d = new HashMap();
                                } else {
                                    hashMap.clear();
                                }
                                c.e();
                                b3dVar.f0();
                                return;
                            case 1:
                                CookieManager cookieManager = CookieManager.getInstance();
                                cookieManager.removeAllCookies(null);
                                cookieManager.flush();
                                try {
                                    File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file3.exists()) {
                                        b3d.d0(file3, Boolean.TRUE);
                                    }
                                } catch (Exception e3) {
                                    zd4.g(e3, true);
                                }
                                b3dVar.f0();
                                return;
                            case 2:
                                try {
                                    yzd.c.clear();
                                    yzd.d.clear();
                                    File file4 = new File(ud4.A(4), "webhistory.dat");
                                    if (file4.exists()) {
                                        file4.delete();
                                    }
                                } catch (Exception e4) {
                                    zd4.g(e4, true);
                                }
                                b3dVar.r = 0L;
                                b3dVar.a.g3.O(true);
                                return;
                            default:
                                fg7 messagesController5 = b3dVar.getMessagesController();
                                TL_account.TL_webBrowserSettings tL_webBrowserSettings5 = messagesController5.o5;
                                if (tL_webBrowserSettings5 != null) {
                                    tL_webBrowserSettings5.open_external_browser = true;
                                    tL_webBrowserSettings5.display_close_button = true;
                                    tL_webBrowserSettings5.external_exceptions.clear();
                                    messagesController5.o5.inapp_exceptions.clear();
                                    messagesController5.e5(messagesController5.o5);
                                }
                                messagesController5.getConnectionsManager().sendRequestTyped(new TL_account.deleteWebBrowserSettingsExceptions(), new hc((byte) 0), new pb7(messagesController5, (byte) 4));
                                b3dVar.a.g3.O(true);
                                return;
                        }
                    }
                });
                alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
            } else if (i4 == 3) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                String M02 = ue6.M0(2131752835, null);
                hd hdVar2 = alertDialog$Builder2.a;
                hdVar2.S = M02;
                if (this.n != 0) {
                    str = m00.k(new StringBuilder(" ("), gl.j0(this.n, false, false), ")");
                }
                hdVar2.U = ue6.a0(null, null, 2131752834, str);
                alertDialog$Builder2.j(ue6.M0(2131752058, null), new ed(this) {
                    public final b3d b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void r(hd hdVar22, int i5) {
                        byte b = r2;
                        b3d b3dVar = this.b;
                        switch (b) {
                            case 0:
                                a.b.deleteDatabase("webview.db");
                                a.b.deleteDatabase("webviewCache.db");
                                WebStorage.getInstance().deleteAllData();
                                try {
                                    WebView webView = new WebView(b3dVar.getParentActivity());
                                    webView.clearCache(true);
                                    webView.clearHistory();
                                    webView.destroy();
                                } catch (Exception unused) {
                                }
                                try {
                                    File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file.exists()) {
                                        b3d.d0(file, Boolean.FALSE);
                                    }
                                } catch (Exception e) {
                                    zd4.g(e, true);
                                }
                                try {
                                    File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                    if (file2.exists()) {
                                        b3d.d0(file2, null);
                                    }
                                } catch (Exception e2) {
                                    zd4.g(e2, true);
                                }
                                p94 c = p94.c();
                                HashMap hashMap = (HashMap) c.d;
                                if (hashMap == null) {
                                    c.b = false;
                                    c.a = true;
                                    c.d = new HashMap();
                                } else {
                                    hashMap.clear();
                                }
                                c.e();
                                b3dVar.f0();
                                return;
                            case 1:
                                CookieManager cookieManager = CookieManager.getInstance();
                                cookieManager.removeAllCookies(null);
                                cookieManager.flush();
                                try {
                                    File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file3.exists()) {
                                        b3d.d0(file3, Boolean.TRUE);
                                    }
                                } catch (Exception e3) {
                                    zd4.g(e3, true);
                                }
                                b3dVar.f0();
                                return;
                            case 2:
                                try {
                                    yzd.c.clear();
                                    yzd.d.clear();
                                    File file4 = new File(ud4.A(4), "webhistory.dat");
                                    if (file4.exists()) {
                                        file4.delete();
                                    }
                                } catch (Exception e4) {
                                    zd4.g(e4, true);
                                }
                                b3dVar.r = 0L;
                                b3dVar.a.g3.O(true);
                                return;
                            default:
                                fg7 messagesController5 = b3dVar.getMessagesController();
                                TL_account.TL_webBrowserSettings tL_webBrowserSettings5 = messagesController5.o5;
                                if (tL_webBrowserSettings5 != null) {
                                    tL_webBrowserSettings5.open_external_browser = true;
                                    tL_webBrowserSettings5.display_close_button = true;
                                    tL_webBrowserSettings5.external_exceptions.clear();
                                    messagesController5.o5.inapp_exceptions.clear();
                                    messagesController5.e5(messagesController5.o5);
                                }
                                messagesController5.getConnectionsManager().sendRequestTyped(new TL_account.deleteWebBrowserSettingsExceptions(), new hc((byte) 0), new pb7(messagesController5, (byte) 4));
                                b3dVar.a.g3.O(true);
                                return;
                        }
                    }
                });
                alertDialog$Builder2.g(ue6.M0(2131752562, null), null);
                alertDialog$Builder2.c(-1);
                alertDialog$Builder2.o();
            } else if (i4 == 7) {
                ArrayList a = yzd.a(null);
                int size = a.size();
                long j = Long.MAX_VALUE;
                int i5 = 0;
                while (i5 < size) {
                    Object obj = a.get(i5);
                    i5++;
                    j = Math.min(j, ((z01) obj).b);
                }
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                String M03 = ue6.M0(2131752828, null);
                hd hdVar3 = alertDialog$Builder3.a;
                hdVar3.S = M03;
                hdVar3.U = ue6.a0(null, null, 2131752827, ue6.u(j / 1000, false));
                alertDialog$Builder3.j(ue6.M0(2131752058, null), new ed(this) {
                    public final b3d b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void r(hd hdVar22, int i52) {
                        byte b = r2;
                        b3d b3dVar = this.b;
                        switch (b) {
                            case 0:
                                a.b.deleteDatabase("webview.db");
                                a.b.deleteDatabase("webviewCache.db");
                                WebStorage.getInstance().deleteAllData();
                                try {
                                    WebView webView = new WebView(b3dVar.getParentActivity());
                                    webView.clearCache(true);
                                    webView.clearHistory();
                                    webView.destroy();
                                } catch (Exception unused) {
                                }
                                try {
                                    File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file.exists()) {
                                        b3d.d0(file, Boolean.FALSE);
                                    }
                                } catch (Exception e) {
                                    zd4.g(e, true);
                                }
                                try {
                                    File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                    if (file2.exists()) {
                                        b3d.d0(file2, null);
                                    }
                                } catch (Exception e2) {
                                    zd4.g(e2, true);
                                }
                                p94 c = p94.c();
                                HashMap hashMap = (HashMap) c.d;
                                if (hashMap == null) {
                                    c.b = false;
                                    c.a = true;
                                    c.d = new HashMap();
                                } else {
                                    hashMap.clear();
                                }
                                c.e();
                                b3dVar.f0();
                                return;
                            case 1:
                                CookieManager cookieManager = CookieManager.getInstance();
                                cookieManager.removeAllCookies(null);
                                cookieManager.flush();
                                try {
                                    File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file3.exists()) {
                                        b3d.d0(file3, Boolean.TRUE);
                                    }
                                } catch (Exception e3) {
                                    zd4.g(e3, true);
                                }
                                b3dVar.f0();
                                return;
                            case 2:
                                try {
                                    yzd.c.clear();
                                    yzd.d.clear();
                                    File file4 = new File(ud4.A(4), "webhistory.dat");
                                    if (file4.exists()) {
                                        file4.delete();
                                    }
                                } catch (Exception e4) {
                                    zd4.g(e4, true);
                                }
                                b3dVar.r = 0L;
                                b3dVar.a.g3.O(true);
                                return;
                            default:
                                fg7 messagesController5 = b3dVar.getMessagesController();
                                TL_account.TL_webBrowserSettings tL_webBrowserSettings5 = messagesController5.o5;
                                if (tL_webBrowserSettings5 != null) {
                                    tL_webBrowserSettings5.open_external_browser = true;
                                    tL_webBrowserSettings5.display_close_button = true;
                                    tL_webBrowserSettings5.external_exceptions.clear();
                                    messagesController5.o5.inapp_exceptions.clear();
                                    messagesController5.e5(messagesController5.o5);
                                }
                                messagesController5.getConnectionsManager().sendRequestTyped(new TL_account.deleteWebBrowserSettingsExceptions(), new hc((byte) 0), new pb7(messagesController5, (byte) 4));
                                b3dVar.a.g3.O(true);
                                return;
                        }
                    }
                });
                alertDialog$Builder3.g(ue6.M0(2131752562, null), null);
                alertDialog$Builder3.c(-1);
                alertDialog$Builder3.o();
            } else if (i4 == 9) {
                nj5[] nj5VarArr = {null};
                e nj5Var = new nj5(null, new zv9(this, nj5VarArr, (byte) 26));
                nj5VarArr[0] = nj5Var;
                presentFragment(nj5Var);
            } else if (i4 == 5) {
                AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                String M04 = ue6.M0(2131742485, null);
                hd hdVar4 = alertDialog$Builder4.a;
                hdVar4.S = M04;
                hdVar4.U = ue6.M0(2131742486, null);
                alertDialog$Builder4.j(ue6.M0(2131751555, null), new ed(this) {
                    public final b3d b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void r(hd hdVar22, int i52) {
                        byte b = r2;
                        b3d b3dVar = this.b;
                        switch (b) {
                            case 0:
                                a.b.deleteDatabase("webview.db");
                                a.b.deleteDatabase("webviewCache.db");
                                WebStorage.getInstance().deleteAllData();
                                try {
                                    WebView webView = new WebView(b3dVar.getParentActivity());
                                    webView.clearCache(true);
                                    webView.clearHistory();
                                    webView.destroy();
                                } catch (Exception unused) {
                                }
                                try {
                                    File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file.exists()) {
                                        b3d.d0(file, Boolean.FALSE);
                                    }
                                } catch (Exception e) {
                                    zd4.g(e, true);
                                }
                                try {
                                    File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                    if (file2.exists()) {
                                        b3d.d0(file2, null);
                                    }
                                } catch (Exception e2) {
                                    zd4.g(e2, true);
                                }
                                p94 c = p94.c();
                                HashMap hashMap = (HashMap) c.d;
                                if (hashMap == null) {
                                    c.b = false;
                                    c.a = true;
                                    c.d = new HashMap();
                                } else {
                                    hashMap.clear();
                                }
                                c.e();
                                b3dVar.f0();
                                return;
                            case 1:
                                CookieManager cookieManager = CookieManager.getInstance();
                                cookieManager.removeAllCookies(null);
                                cookieManager.flush();
                                try {
                                    File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file3.exists()) {
                                        b3d.d0(file3, Boolean.TRUE);
                                    }
                                } catch (Exception e3) {
                                    zd4.g(e3, true);
                                }
                                b3dVar.f0();
                                return;
                            case 2:
                                try {
                                    yzd.c.clear();
                                    yzd.d.clear();
                                    File file4 = new File(ud4.A(4), "webhistory.dat");
                                    if (file4.exists()) {
                                        file4.delete();
                                    }
                                } catch (Exception e4) {
                                    zd4.g(e4, true);
                                }
                                b3dVar.r = 0L;
                                b3dVar.a.g3.O(true);
                                return;
                            default:
                                fg7 messagesController5 = b3dVar.getMessagesController();
                                TL_account.TL_webBrowserSettings tL_webBrowserSettings5 = messagesController5.o5;
                                if (tL_webBrowserSettings5 != null) {
                                    tL_webBrowserSettings5.open_external_browser = true;
                                    tL_webBrowserSettings5.display_close_button = true;
                                    tL_webBrowserSettings5.external_exceptions.clear();
                                    messagesController5.o5.inapp_exceptions.clear();
                                    messagesController5.e5(messagesController5.o5);
                                }
                                messagesController5.getConnectionsManager().sendRequestTyped(new TL_account.deleteWebBrowserSettingsExceptions(), new hc((byte) 0), new pb7(messagesController5, (byte) 4));
                                b3dVar.a.g3.O(true);
                                return;
                        }
                    }
                });
                alertDialog$Builder4.g(ue6.M0(2131752562, null), null);
                alertDialog$Builder4.c(-1);
                alertDialog$Builder4.o();
            } else if (hdcVar.I(z2d.class)) {
                a3d a3dVar = (a3d) view;
                String str2 = a3dVar.e;
                hx5 I = hx5.I((ViewGroup) this.fragmentView, null, a3dVar);
                I.s = (short) 40;
                I.b(2131231792, ue6.M0(2131746038, null), new vyc(this, str2, (byte) 8), false);
                I.c0();
            } else {
                int i6 = hdcVar.d;
                if (i6 == 6) {
                    if (getParentActivity() != null) {
                        AtomicReference atomicReference = new AtomicReference();
                        LinearLayout linearLayout = new LinearLayout(getParentActivity());
                        linearLayout.setOrientation(1);
                        ArrayList b = w0a.b();
                        int size2 = b.size();
                        CharSequence[] charSequenceArr = new CharSequence[size2];
                        for (int i7 = 0; i7 < size2; i7++) {
                            charSequenceArr[i7] = ((w0a) b.get(i7)).a;
                            b79 b79Var = new b79(getParentActivity(), null);
                            b79Var.setPadding(gl.M(4.0f), 0, gl.M(4.0f), 0);
                            b79Var.a(etb.w0(null, etb.g7, false), etb.w0(null, etb.E5, false));
                            CharSequence charSequence = charSequenceArr[i7];
                            if (i7 == wja.m0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            b79Var.b(charSequence, z);
                            int i8 = etb.i6;
                            rf0 f0 = etb.f0(etb.w0(null, i8, false), 2, -1);
                            ytb M = cub.M(i8);
                            b79Var.setBackground(f0);
                            cub.j(b79Var, f0, null, M, null);
                            linearLayout.addView(b79Var);
                            b79Var.setOnClickListener(new zd(i7, view, atomicReference));
                        }
                        AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(getParentActivity());
                        String M05 = ue6.M0(2131745517, null);
                        hd hdVar5 = alertDialog$Builder5.a;
                        hdVar5.S = M05;
                        alertDialog$Builder5.n(linearLayout);
                        alertDialog$Builder5.g(ue6.M0(2131752562, null), null);
                        atomicReference.set(hdVar5);
                        showDialog(hdVar5);
                    }
                } else if (i6 == 15 || i6 == 16) {
                    boolean S22 = getMessagesController().S2();
                    if (getMessagesController().R2(S22)) {
                        ij.r0(this, ue6.M0(2131742483, null), ue6.M0(2131742484, null), null);
                        return;
                    }
                    Activity parentActivity = getParentActivity();
                    atb resourceProvider = getResourceProvider();
                    ra raVar = new ra((byte) 11, this, S22);
                    Pattern pattern = ij.a;
                    Activity X = gl.X(parentActivity);
                    if (X != null) {
                        view2 = X.getCurrentFocus();
                    } else {
                        view2 = null;
                    }
                    hd[] hdVarArr = new hd[1];
                    AlertDialog$Builder alertDialog$Builder6 = new AlertDialog$Builder(0, resourceProvider, parentActivity);
                    if (S22) {
                        i = 2131752841;
                    } else {
                        i = 2131752840;
                    }
                    String M06 = ue6.M0(i, null);
                    hd hdVar6 = alertDialog$Builder6.a;
                    hdVar6.S = M06;
                    if (S22) {
                        i2 = 2131752843;
                    } else {
                        i2 = 2131752842;
                    }
                    hdVar6.U = ue6.M0(i2, null);
                    ?? editTextBoldCursor = new EditTextBoldCursor(parentActivity);
                    editTextBoldCursor.setTextSize(1, 16.0f);
                    int i9 = etb.j5;
                    cub.X(editTextBoldCursor, i9, resourceProvider);
                    cub.D(editTextBoldCursor, etb.Oi, resourceProvider);
                    editTextBoldCursor.setHint(ue6.M0(2131752844, null));
                    editTextBoldCursor.setInputType(17);
                    editTextBoldCursor.setImeOptions(6);
                    editTextBoldCursor.setSingleLine(true);
                    editTextBoldCursor.setFocusable(true);
                    editTextBoldCursor.setPadding(gl.M(16.0f), gl.M(13.0f), gl.M(16.0f), gl.M(13.0f));
                    editTextBoldCursor.setCursorWidth(1.5f);
                    editTextBoldCursor.A(etb.q6, resourceProvider);
                    ShapeDrawable b0 = etb.b0(gl.M(22.0f), etb.p1(0.06f, etb.v0(i9, resourceProvider)));
                    ytb K = cub.K(0.06f, i9);
                    editTextBoldCursor.setBackground(b0);
                    cub.j(editTextBoldCursor, b0, K, null, resourceProvider);
                    yc7 yc7Var = new yc7(editTextBoldCursor, raVar, hdVarArr, view2, (byte) 7);
                    editTextBoldCursor.setOnEditorActionListener(new j(yc7Var, (byte) 2));
                    LinearLayout linearLayout2 = new LinearLayout(parentActivity);
                    linearLayout2.setOrientation(1);
                    linearLayout2.addView((View) editTextBoldCursor, vxe.k(24.0f, 4.0f, 24.0f, 9.0f, -1, -2));
                    alertDialog$Builder6.b();
                    alertDialog$Builder6.n(linearLayout2);
                    hdVar6.a = Math.min(gl.M(320.0f), (gl.q.x * 85) / 100);
                    alertDialog$Builder6.j(ue6.M0(2131751311, null), new m0(yc7Var, (byte) 17));
                    alertDialog$Builder6.g(ue6.M0(2131752562, null), new ag((byte) 17));
                    hdVarArr[0] = hdVar6;
                    hdVar6.k0 = false;
                    hdVar6.setOnDismissListener(new o1(editTextBoldCursor, (byte) 4));
                    hdVarArr[0].setOnShowListener(new cf(editTextBoldCursor, (byte) 1));
                    hdVarArr[0].show();
                }
            }
        }
    }

    @Override
    public final boolean c0(hdc hdcVar, View view) {
        return false;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        Drawable mutate = context.getResources().getDrawable(2131232579).mutate();
        Drawable e = m00.e(context, 2131232580);
        int themedColor = getThemedColor(etb.N6);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        mutate.setColorFilter(new PorterDuffColorFilter(themedColor, mode));
        e.setColorFilter(new PorterDuffColorFilter(getThemedColor(etb.k7), mode));
        m98 m98Var = new m98(mutate, e, (byte) 4);
        m98Var.y = gl.M(2.0f);
        this.e = m98Var;
        this.fragmentView = super.createView(context);
        this.a.x1();
        this.a.setSectionsDrawBackground(true);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        va vaVar;
        if (i == or7.U5 && (vaVar = this.a) != null) {
            vaVar.g3.O(true);
        }
    }

    public final void f0() {
        qec qecVar;
        ArrayList a = yzd.a(new lm9(this, (byte) 29));
        if (a != null) {
            this.r = a.size();
            va vaVar = this.a;
            if (vaVar != null && (qecVar = vaVar.g3) != null && vaVar.H) {
                qecVar.O(true);
            }
        }
        Utilities.e.c(new lpc(this, (byte) 27));
    }

    @Override
    public final ub9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        f0();
        getNotificationCenter().b(this, or7.U5);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, or7.U5);
    }

    @Override
    public final void onThemeColorsChanged() {
        boolean z;
        super.onThemeColorsChanged();
        try {
            m98 m98Var = this.e;
            if (m98Var != null) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                int themedColor = getThemedColor(etb.N6);
                int themedColor2 = getThemedColor(etb.k7);
                if (themedColor != this.s || themedColor2 != this.w) {
                    this.s = themedColor;
                    this.w = themedColor2;
                    Drawable drawable = m98Var.a;
                    if (drawable != null) {
                        drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
                    }
                    Drawable drawable2 = m98Var.b;
                    if (drawable2 != null) {
                        drawable2.setColorFilter(new PorterDuffColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY));
                    }
                    va vaVar = this.a;
                    if (vaVar != null) {
                        vaVar.l1();
                    }
                }
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
