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
public final class m8d extends vjc implements ov7 {
    public ud8 e;
    public final ut f;
    public long h;
    public long n;
    public long r;
    public int s;
    public int w;

    public m8d(ut utVar) {
        this.f = utVar;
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
    public final void a0(ArrayList arrayList, tjc tjcVar) {
        String str;
        ArrayList<TL_account.WebDomainException> arrayList2;
        ArrayList<TL_account.WebDomainException> arrayList3;
        boolean S2 = getMessagesController().S2();
        arrayList.size();
        String M0 = ii6.M0(2131752832, null);
        iic iicVar = new iic(9);
        iicVar.d = 1;
        iicVar.m = M0;
        iicVar.N(S2);
        arrayList.add(iicVar);
        arrayList.add(iic.E(ii6.M0(2131752831, null)));
        int i = 0;
        if (!S2) {
            getMessagesController().U2();
            iic i2 = iic.i(17, ii6.M0(2131742391, null));
            i2.N(getMessagesController().U2());
            arrayList.add(i2);
            arrayList.add(iic.E(ii6.M0(2131742390, null)));
            arrayList.add(iic.v(ii6.M0(2131752840, null)));
            arrayList.size();
            ud8 ud8Var = this.e;
            String M02 = ii6.M0(2131752824, null);
            iic iicVar2 = new iic(3);
            iicVar2.d = 16;
            iicVar2.H = ud8Var;
            iicVar2.m = M02;
            iicVar2.r = true;
            arrayList.add(iicVar2);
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
                int i3 = k8d.b;
                iic M = iic.M(k8d.class);
                M.m = str2;
                M.o = str3;
                M.C = j;
                arrayList.add(M);
            }
            arrayList.add(iic.E(ii6.M0(2131752841, null)));
            if (!arrayList3.isEmpty()) {
                arrayList.size();
                iic e = iic.e(5, ii6.M0(2131752823, null));
                e.s = true;
                arrayList.add(e);
                arrayList.add(iic.E(null));
                return;
            }
            return;
        }
        arrayList.size();
        String M03 = ii6.M0(2131752837, null);
        long j2 = this.n;
        String str4 = "";
        if (j2 <= 0) {
            str = "";
        } else {
            str = bm.j0(j2, false, false);
        }
        arrayList.add(iic.d(3, 2131231784, M03, str));
        arrayList.size();
        String M04 = ii6.M0(2131752839, null);
        long j3 = this.h;
        if (j3 > 0) {
            str4 = bm.j0(j3, false, false);
        }
        arrayList.add(iic.d(2, 2131231783, M04, str4));
        arrayList.add(iic.E(ii6.M0(2131752835, null)));
        if (this.r > 0) {
            arrayList.size();
            arrayList.add(iic.c(9, 2131231785, ii6.M0(2131752825, null)));
            arrayList.size();
            arrayList.add(iic.d(7, 2131231783, ii6.M0(2131752830, null), ii6.H(',', "BrowserSettingsHistoryPages", (int) this.r)));
            arrayList.add(iic.E(null));
        }
        arrayList.add(iic.v(ii6.M0(2131752821, null)));
        arrayList.size();
        ud8 ud8Var2 = this.e;
        String M05 = ii6.M0(2131752824, null);
        iic iicVar3 = new iic(3);
        iicVar3.d = 15;
        iicVar3.H = ud8Var2;
        iicVar3.m = M05;
        iicVar3.r = true;
        arrayList.add(iicVar3);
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
            int i5 = k8d.b;
            iic M2 = iic.M(k8d.class);
            M2.m = str5;
            M2.o = str6;
            M2.C = j4;
            arrayList.add(M2);
        }
        arrayList.add(iic.E(ii6.M0(2131752822, null)));
        if (!arrayList2.isEmpty()) {
            arrayList.size();
            iic e2 = iic.e(5, ii6.M0(2131752823, null));
            e2.s = true;
            arrayList.add(e2);
            arrayList.add(iic.E(null));
        }
        arrayList.size();
        arrayList.add(iic.d(6, 2131232364, ii6.M0(2131745439, null), z4a.a().a));
        arrayList.add(iic.E(ii6.M0(2131752817, null)));
        boolean z = o21.a;
    }

    @Override
    public final CharSequence b0() {
        return ii6.M0(2131752816, null);
    }

    @Override
    public final void c0(iic iicVar, View view) {
        View view2;
        int i;
        int i2;
        boolean z;
        int i3;
        int i4 = iicVar.d;
        if (i4 == 12) {
            hoa.I();
            ((cvb) view).setChecked(hoa.r0);
        } else if (i4 == 13) {
            hoa.s0 = !hoa.s0;
            SharedPreferences.Editor edit = mj7.e1().edit();
            edit.putBoolean("onlyLocalInstantView", hoa.s0);
            edit.apply();
            ((cvb) view).setChecked(hoa.s0);
        } else if (i4 == 17) {
            boolean z2 = !getMessagesController().U2();
            mj7 messagesController = getMessagesController();
            TL_account.TL_webBrowserSettings tL_webBrowserSettings = messagesController.s5;
            if (tL_webBrowserSettings != null) {
                messagesController.K5(tL_webBrowserSettings.open_external_browser, z2);
            }
            ((cvb) view).setChecked(z2);
            this.a.h3.O(true);
        } else if (i4 == 1) {
            mj7 messagesController2 = getMessagesController();
            TL_account.TL_webBrowserSettings tL_webBrowserSettings2 = messagesController2.s5;
            if (tL_webBrowserSettings2 != null) {
                messagesController2.K5(!tL_webBrowserSettings2.open_external_browser, tL_webBrowserSettings2.display_close_button);
            }
            boolean S2 = getMessagesController().S2();
            cvb cvbVar = (cvb) view;
            cvbVar.setChecked(S2);
            if (S2) {
                i3 = eyb.Z5;
            } else {
                i3 = eyb.Y5;
            }
            cvbVar.b(eyb.v0(null, i3, false), S2);
            this.a.h3.O(true);
        } else if (i4 == 10) {
            mj7 messagesController3 = getMessagesController();
            TL_account.TL_webBrowserSettings tL_webBrowserSettings3 = messagesController3.s5;
            if (tL_webBrowserSettings3 != null) {
                messagesController3.K5(tL_webBrowserSettings3.open_external_browser, true);
            }
            this.a.h3.O(true);
        } else if (i4 == 11) {
            mj7 messagesController4 = getMessagesController();
            TL_account.TL_webBrowserSettings tL_webBrowserSettings4 = messagesController4.s5;
            if (tL_webBrowserSettings4 != null) {
                messagesController4.K5(tL_webBrowserSettings4.open_external_browser, false);
            }
            this.a.h3.O(true);
        } else {
            String str = "";
            if (i4 == 2) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                String M0 = ii6.M0(2131752839, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                if (this.h != 0) {
                    str = o40.l(new StringBuilder(" ("), bm.j0(this.h, false, false), ")");
                }
                deVar.U = ii6.a0(null, null, 2131752838, str);
                alertDialog$Builder.j(ii6.M0(2131752060, null), new vd(this) {
                    public final m8d b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void o(de deVar2, int i5) {
                        byte b = r2;
                        m8d m8dVar = this.b;
                        switch (b) {
                            case 0:
                                a.b.deleteDatabase("webview.db");
                                a.b.deleteDatabase("webviewCache.db");
                                WebStorage.getInstance().deleteAllData();
                                try {
                                    WebView webView = new WebView(m8dVar.getParentActivity());
                                    webView.clearCache(true);
                                    webView.clearHistory();
                                    webView.destroy();
                                } catch (Exception unused) {
                                }
                                try {
                                    File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file.exists()) {
                                        m8d.e0(file, Boolean.FALSE);
                                    }
                                } catch (Exception e) {
                                    cg4.g(e, true);
                                }
                                try {
                                    File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                    if (file2.exists()) {
                                        m8d.e0(file2, null);
                                    }
                                } catch (Exception e2) {
                                    cg4.g(e2, true);
                                }
                                hb4 c = hb4.c();
                                HashMap hashMap = (HashMap) c.d;
                                if (hashMap == null) {
                                    c.b = false;
                                    c.a = true;
                                    c.d = new HashMap();
                                } else {
                                    hashMap.clear();
                                }
                                c.e();
                                m8dVar.g0();
                                return;
                            case 1:
                                CookieManager cookieManager = CookieManager.getInstance();
                                cookieManager.removeAllCookies(null);
                                cookieManager.flush();
                                try {
                                    File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file3.exists()) {
                                        m8d.e0(file3, Boolean.TRUE);
                                    }
                                } catch (Exception e3) {
                                    cg4.g(e3, true);
                                }
                                m8dVar.g0();
                                return;
                            case 2:
                                try {
                                    i5e.c.clear();
                                    i5e.d.clear();
                                    File file4 = new File(xf4.A(4), "webhistory.dat");
                                    if (file4.exists()) {
                                        file4.delete();
                                    }
                                } catch (Exception e4) {
                                    cg4.g(e4, true);
                                }
                                m8dVar.r = 0L;
                                m8dVar.a.h3.O(true);
                                return;
                            default:
                                mj7 messagesController5 = m8dVar.getMessagesController();
                                TL_account.TL_webBrowserSettings tL_webBrowserSettings5 = messagesController5.s5;
                                if (tL_webBrowserSettings5 != null) {
                                    tL_webBrowserSettings5.open_external_browser = true;
                                    tL_webBrowserSettings5.display_close_button = true;
                                    tL_webBrowserSettings5.external_exceptions.clear();
                                    messagesController5.s5.inapp_exceptions.clear();
                                    messagesController5.f5(messagesController5.s5);
                                }
                                messagesController5.getConnectionsManager().sendRequestTyped(new TL_account.deleteWebBrowserSettingsExceptions(), new tc((byte) 0), new se7(messagesController5, (byte) 4));
                                m8dVar.a.h3.O(true);
                                return;
                        }
                    }
                });
                alertDialog$Builder.g(ii6.M0(2131752564, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
            } else if (i4 == 3) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                String M02 = ii6.M0(2131752837, null);
                de deVar2 = alertDialog$Builder2.a;
                deVar2.S = M02;
                if (this.n != 0) {
                    str = o40.l(new StringBuilder(" ("), bm.j0(this.n, false, false), ")");
                }
                deVar2.U = ii6.a0(null, null, 2131752836, str);
                alertDialog$Builder2.j(ii6.M0(2131752060, null), new vd(this) {
                    public final m8d b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void o(de deVar22, int i5) {
                        byte b = r2;
                        m8d m8dVar = this.b;
                        switch (b) {
                            case 0:
                                a.b.deleteDatabase("webview.db");
                                a.b.deleteDatabase("webviewCache.db");
                                WebStorage.getInstance().deleteAllData();
                                try {
                                    WebView webView = new WebView(m8dVar.getParentActivity());
                                    webView.clearCache(true);
                                    webView.clearHistory();
                                    webView.destroy();
                                } catch (Exception unused) {
                                }
                                try {
                                    File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file.exists()) {
                                        m8d.e0(file, Boolean.FALSE);
                                    }
                                } catch (Exception e) {
                                    cg4.g(e, true);
                                }
                                try {
                                    File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                    if (file2.exists()) {
                                        m8d.e0(file2, null);
                                    }
                                } catch (Exception e2) {
                                    cg4.g(e2, true);
                                }
                                hb4 c = hb4.c();
                                HashMap hashMap = (HashMap) c.d;
                                if (hashMap == null) {
                                    c.b = false;
                                    c.a = true;
                                    c.d = new HashMap();
                                } else {
                                    hashMap.clear();
                                }
                                c.e();
                                m8dVar.g0();
                                return;
                            case 1:
                                CookieManager cookieManager = CookieManager.getInstance();
                                cookieManager.removeAllCookies(null);
                                cookieManager.flush();
                                try {
                                    File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file3.exists()) {
                                        m8d.e0(file3, Boolean.TRUE);
                                    }
                                } catch (Exception e3) {
                                    cg4.g(e3, true);
                                }
                                m8dVar.g0();
                                return;
                            case 2:
                                try {
                                    i5e.c.clear();
                                    i5e.d.clear();
                                    File file4 = new File(xf4.A(4), "webhistory.dat");
                                    if (file4.exists()) {
                                        file4.delete();
                                    }
                                } catch (Exception e4) {
                                    cg4.g(e4, true);
                                }
                                m8dVar.r = 0L;
                                m8dVar.a.h3.O(true);
                                return;
                            default:
                                mj7 messagesController5 = m8dVar.getMessagesController();
                                TL_account.TL_webBrowserSettings tL_webBrowserSettings5 = messagesController5.s5;
                                if (tL_webBrowserSettings5 != null) {
                                    tL_webBrowserSettings5.open_external_browser = true;
                                    tL_webBrowserSettings5.display_close_button = true;
                                    tL_webBrowserSettings5.external_exceptions.clear();
                                    messagesController5.s5.inapp_exceptions.clear();
                                    messagesController5.f5(messagesController5.s5);
                                }
                                messagesController5.getConnectionsManager().sendRequestTyped(new TL_account.deleteWebBrowserSettingsExceptions(), new tc((byte) 0), new se7(messagesController5, (byte) 4));
                                m8dVar.a.h3.O(true);
                                return;
                        }
                    }
                });
                alertDialog$Builder2.g(ii6.M0(2131752564, null), null);
                alertDialog$Builder2.c(-1);
                alertDialog$Builder2.o();
            } else if (i4 == 7) {
                ArrayList a = i5e.a(null);
                int size = a.size();
                long j = Long.MAX_VALUE;
                int i5 = 0;
                while (i5 < size) {
                    Object obj = a.get(i5);
                    i5++;
                    j = Math.min(j, ((w11) obj).b);
                }
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                String M03 = ii6.M0(2131752830, null);
                de deVar3 = alertDialog$Builder3.a;
                deVar3.S = M03;
                deVar3.U = ii6.a0(null, null, 2131752829, ii6.u(j / 1000, false));
                alertDialog$Builder3.j(ii6.M0(2131752060, null), new vd(this) {
                    public final m8d b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void o(de deVar22, int i52) {
                        byte b = r2;
                        m8d m8dVar = this.b;
                        switch (b) {
                            case 0:
                                a.b.deleteDatabase("webview.db");
                                a.b.deleteDatabase("webviewCache.db");
                                WebStorage.getInstance().deleteAllData();
                                try {
                                    WebView webView = new WebView(m8dVar.getParentActivity());
                                    webView.clearCache(true);
                                    webView.clearHistory();
                                    webView.destroy();
                                } catch (Exception unused) {
                                }
                                try {
                                    File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file.exists()) {
                                        m8d.e0(file, Boolean.FALSE);
                                    }
                                } catch (Exception e) {
                                    cg4.g(e, true);
                                }
                                try {
                                    File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                    if (file2.exists()) {
                                        m8d.e0(file2, null);
                                    }
                                } catch (Exception e2) {
                                    cg4.g(e2, true);
                                }
                                hb4 c = hb4.c();
                                HashMap hashMap = (HashMap) c.d;
                                if (hashMap == null) {
                                    c.b = false;
                                    c.a = true;
                                    c.d = new HashMap();
                                } else {
                                    hashMap.clear();
                                }
                                c.e();
                                m8dVar.g0();
                                return;
                            case 1:
                                CookieManager cookieManager = CookieManager.getInstance();
                                cookieManager.removeAllCookies(null);
                                cookieManager.flush();
                                try {
                                    File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file3.exists()) {
                                        m8d.e0(file3, Boolean.TRUE);
                                    }
                                } catch (Exception e3) {
                                    cg4.g(e3, true);
                                }
                                m8dVar.g0();
                                return;
                            case 2:
                                try {
                                    i5e.c.clear();
                                    i5e.d.clear();
                                    File file4 = new File(xf4.A(4), "webhistory.dat");
                                    if (file4.exists()) {
                                        file4.delete();
                                    }
                                } catch (Exception e4) {
                                    cg4.g(e4, true);
                                }
                                m8dVar.r = 0L;
                                m8dVar.a.h3.O(true);
                                return;
                            default:
                                mj7 messagesController5 = m8dVar.getMessagesController();
                                TL_account.TL_webBrowserSettings tL_webBrowserSettings5 = messagesController5.s5;
                                if (tL_webBrowserSettings5 != null) {
                                    tL_webBrowserSettings5.open_external_browser = true;
                                    tL_webBrowserSettings5.display_close_button = true;
                                    tL_webBrowserSettings5.external_exceptions.clear();
                                    messagesController5.s5.inapp_exceptions.clear();
                                    messagesController5.f5(messagesController5.s5);
                                }
                                messagesController5.getConnectionsManager().sendRequestTyped(new TL_account.deleteWebBrowserSettingsExceptions(), new tc((byte) 0), new se7(messagesController5, (byte) 4));
                                m8dVar.a.h3.O(true);
                                return;
                        }
                    }
                });
                alertDialog$Builder3.g(ii6.M0(2131752564, null), null);
                alertDialog$Builder3.c(-1);
                alertDialog$Builder3.o();
            } else if (i4 == 9) {
                ym5[] ym5VarArr = {null};
                e ym5Var = new ym5(null, new uo9(this, ym5VarArr, (byte) 29));
                ym5VarArr[0] = ym5Var;
                presentFragment(ym5Var);
            } else if (i4 == 5) {
                AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                String M04 = ii6.M0(2131742394, null);
                de deVar4 = alertDialog$Builder4.a;
                deVar4.S = M04;
                deVar4.U = ii6.M0(2131742395, null);
                alertDialog$Builder4.j(ii6.M0(2131751557, null), new vd(this) {
                    public final m8d b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void o(de deVar22, int i52) {
                        byte b = r2;
                        m8d m8dVar = this.b;
                        switch (b) {
                            case 0:
                                a.b.deleteDatabase("webview.db");
                                a.b.deleteDatabase("webviewCache.db");
                                WebStorage.getInstance().deleteAllData();
                                try {
                                    WebView webView = new WebView(m8dVar.getParentActivity());
                                    webView.clearCache(true);
                                    webView.clearHistory();
                                    webView.destroy();
                                } catch (Exception unused) {
                                }
                                try {
                                    File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file.exists()) {
                                        m8d.e0(file, Boolean.FALSE);
                                    }
                                } catch (Exception e) {
                                    cg4.g(e, true);
                                }
                                try {
                                    File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                    if (file2.exists()) {
                                        m8d.e0(file2, null);
                                    }
                                } catch (Exception e2) {
                                    cg4.g(e2, true);
                                }
                                hb4 c = hb4.c();
                                HashMap hashMap = (HashMap) c.d;
                                if (hashMap == null) {
                                    c.b = false;
                                    c.a = true;
                                    c.d = new HashMap();
                                } else {
                                    hashMap.clear();
                                }
                                c.e();
                                m8dVar.g0();
                                return;
                            case 1:
                                CookieManager cookieManager = CookieManager.getInstance();
                                cookieManager.removeAllCookies(null);
                                cookieManager.flush();
                                try {
                                    File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file3.exists()) {
                                        m8d.e0(file3, Boolean.TRUE);
                                    }
                                } catch (Exception e3) {
                                    cg4.g(e3, true);
                                }
                                m8dVar.g0();
                                return;
                            case 2:
                                try {
                                    i5e.c.clear();
                                    i5e.d.clear();
                                    File file4 = new File(xf4.A(4), "webhistory.dat");
                                    if (file4.exists()) {
                                        file4.delete();
                                    }
                                } catch (Exception e4) {
                                    cg4.g(e4, true);
                                }
                                m8dVar.r = 0L;
                                m8dVar.a.h3.O(true);
                                return;
                            default:
                                mj7 messagesController5 = m8dVar.getMessagesController();
                                TL_account.TL_webBrowserSettings tL_webBrowserSettings5 = messagesController5.s5;
                                if (tL_webBrowserSettings5 != null) {
                                    tL_webBrowserSettings5.open_external_browser = true;
                                    tL_webBrowserSettings5.display_close_button = true;
                                    tL_webBrowserSettings5.external_exceptions.clear();
                                    messagesController5.s5.inapp_exceptions.clear();
                                    messagesController5.f5(messagesController5.s5);
                                }
                                messagesController5.getConnectionsManager().sendRequestTyped(new TL_account.deleteWebBrowserSettingsExceptions(), new tc((byte) 0), new se7(messagesController5, (byte) 4));
                                m8dVar.a.h3.O(true);
                                return;
                        }
                    }
                });
                alertDialog$Builder4.g(ii6.M0(2131752564, null), null);
                alertDialog$Builder4.c(-1);
                alertDialog$Builder4.o();
            } else if (iicVar.J(k8d.class)) {
                l8d l8dVar = (l8d) view;
                String str2 = l8dVar.e;
                t06 I = t06.I((ViewGroup) this.fragmentView, null, l8dVar);
                I.s = (short) 40;
                I.b(2131231793, ii6.M0(2131745963, null), new j8d(this, str2, (byte) 0), false);
                I.c0();
            } else {
                int i6 = iicVar.d;
                if (i6 == 6) {
                    if (getParentActivity() != null) {
                        AtomicReference atomicReference = new AtomicReference();
                        LinearLayout linearLayout = new LinearLayout(getParentActivity());
                        linearLayout.setOrientation(1);
                        ArrayList b = z4a.b();
                        int size2 = b.size();
                        CharSequence[] charSequenceArr = new CharSequence[size2];
                        for (int i7 = 0; i7 < size2; i7++) {
                            charSequenceArr[i7] = ((z4a) b.get(i7)).a;
                            mb9 mb9Var = new mb9(getParentActivity(), null);
                            mb9Var.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
                            mb9Var.a(eyb.v0(null, eyb.a7, false), eyb.v0(null, eyb.y5, false));
                            CharSequence charSequence = charSequenceArr[i7];
                            if (i7 == hoa.l0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            mb9Var.b(charSequence, z);
                            int i8 = eyb.c6;
                            xv9 c0 = eyb.c0(eyb.v0(null, i8, false), 2, -1);
                            czb M = gzb.M(i8);
                            mb9Var.setBackground(c0);
                            gzb.j(mb9Var, c0, null, M, null);
                            linearLayout.addView(mb9Var);
                            mb9Var.setOnClickListener(new ue(i7, view, atomicReference));
                        }
                        AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(getParentActivity());
                        String M05 = ii6.M0(2131745439, null);
                        de deVar5 = alertDialog$Builder5.a;
                        deVar5.S = M05;
                        alertDialog$Builder5.n(linearLayout);
                        alertDialog$Builder5.g(ii6.M0(2131752564, null), null);
                        atomicReference.set(deVar5);
                        showDialog(deVar5);
                    }
                } else if (i6 == 15 || i6 == 16) {
                    boolean S22 = getMessagesController().S2();
                    if (getMessagesController().R2(S22)) {
                        dk.r0(this, ii6.M0(2131742392, null), ii6.M0(2131742393, null), null);
                        return;
                    }
                    Activity parentActivity = getParentActivity();
                    ayb resourceProvider = getResourceProvider();
                    va vaVar = new va((byte) 12, this, S22);
                    Pattern pattern = dk.a;
                    Activity X = bm.X(parentActivity);
                    if (X != null) {
                        view2 = X.getCurrentFocus();
                    } else {
                        view2 = null;
                    }
                    de[] deVarArr = new de[1];
                    AlertDialog$Builder alertDialog$Builder6 = new AlertDialog$Builder(0, resourceProvider, parentActivity);
                    if (S22) {
                        i = 2131752843;
                    } else {
                        i = 2131752842;
                    }
                    String M06 = ii6.M0(i, null);
                    de deVar6 = alertDialog$Builder6.a;
                    deVar6.S = M06;
                    if (S22) {
                        i2 = 2131752845;
                    } else {
                        i2 = 2131752844;
                    }
                    deVar6.U = ii6.M0(i2, null);
                    ?? editTextBoldCursor = new EditTextBoldCursor(parentActivity);
                    editTextBoldCursor.setTextSize(1, 16.0f);
                    int i9 = eyb.d5;
                    gzb.X(editTextBoldCursor, i9, resourceProvider);
                    gzb.D(editTextBoldCursor, eyb.Gi, resourceProvider);
                    editTextBoldCursor.setHint(ii6.M0(2131752846, null));
                    editTextBoldCursor.setInputType(17);
                    editTextBoldCursor.setImeOptions(6);
                    editTextBoldCursor.setSingleLine(true);
                    editTextBoldCursor.setFocusable(true);
                    editTextBoldCursor.setPadding(bm.M(16.0f), bm.M(13.0f), bm.M(16.0f), bm.M(13.0f));
                    editTextBoldCursor.setCursorWidth(1.5f);
                    editTextBoldCursor.B(eyb.k6, resourceProvider);
                    ShapeDrawable Y = eyb.Y(bm.M(22.0f), eyb.p1(0.06f, eyb.u0(i9, resourceProvider)));
                    czb K = gzb.K(0.06f, i9);
                    editTextBoldCursor.setBackground(Y);
                    gzb.j(editTextBoldCursor, Y, K, null, resourceProvider);
                    cg7 cg7Var = new cg7(editTextBoldCursor, vaVar, deVarArr, view2, (byte) 7);
                    editTextBoldCursor.setOnEditorActionListener(new t6(cg7Var, (byte) 1));
                    LinearLayout linearLayout2 = new LinearLayout(parentActivity);
                    linearLayout2.setOrientation(1);
                    linearLayout2.addView((View) editTextBoldCursor, j3f.k(24.0f, 4.0f, 24.0f, 9.0f, -1, -2));
                    alertDialog$Builder6.b();
                    alertDialog$Builder6.n(linearLayout2);
                    deVar6.a = Math.min(bm.M(320.0f), (bm.q.x * 85) / 100);
                    alertDialog$Builder6.j(ii6.M0(2131751313, null), new m0(cg7Var, (byte) 17));
                    alertDialog$Builder6.g(ii6.M0(2131752564, null), new vg((byte) 17));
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
    public final View createView(Context context) {
        setHasOwnBackground(true);
        Drawable mutate = context.getResources().getDrawable(2131232585).mutate();
        Drawable e = o40.e(context, 2131232586);
        int themedColor = getThemedColor(eyb.H6);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        mutate.setColorFilter(new PorterDuffColorFilter(themedColor, mode));
        e.setColorFilter(new PorterDuffColorFilter(getThemedColor(eyb.e7), mode));
        ud8 ud8Var = new ud8(mutate, e, (byte) 4);
        ud8Var.y = bm.M(2.0f);
        this.e = ud8Var;
        this.fragmentView = super.createView(context);
        this.a.y1();
        this.a.setSectionsDrawBackground(true);
        return this.fragmentView;
    }

    @Override
    public final boolean d0(iic iicVar, View view) {
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        za zaVar;
        if (i == sv7.W5 && (zaVar = this.a) != null) {
            zaVar.h3.O(true);
        }
    }

    public final void g0() {
        tjc tjcVar;
        ArrayList a = i5e.a(new s3d(this, (byte) 1));
        if (a != null) {
            this.r = a.size();
            za zaVar = this.a;
            if (zaVar != null && (tjcVar = zaVar.h3) != null && zaVar.H) {
                tjcVar.O(true);
            }
        }
        Utilities.e.b(new b3d(this, (byte) 8));
    }

    @Override
    public final eg9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        g0();
        getNotificationCenter().b(this, sv7.W5);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, sv7.W5);
    }

    @Override
    public final void onThemeColorsChanged() {
        boolean z;
        super.onThemeColorsChanged();
        try {
            ud8 ud8Var = this.e;
            if (ud8Var != null) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                int themedColor = getThemedColor(eyb.H6);
                int themedColor2 = getThemedColor(eyb.e7);
                if (themedColor != this.s || themedColor2 != this.w) {
                    this.s = themedColor;
                    this.w = themedColor2;
                    Drawable drawable = ud8Var.a;
                    if (drawable != null) {
                        drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
                    }
                    Drawable drawable2 = ud8Var.b;
                    if (drawable2 != null) {
                        drawable2.setColorFilter(new PorterDuffColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY));
                    }
                    za zaVar = this.a;
                    if (zaVar != null) {
                        zaVar.m1();
                    }
                }
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
