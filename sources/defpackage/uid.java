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
public final class uid extends msc implements r18 {
    public nk8 e;
    public final wt f;
    public long h;
    public long n;
    public long r;
    public int s;
    public int w;

    public uid(wt wtVar) {
        this.f = wtVar;
    }

    public static boolean k0(File file, Boolean bool) {
        boolean z;
        if (file == null || !file.exists()) {
            return false;
        }
        if (file.isDirectory()) {
            File[] listFiles = file.listFiles();
            if (listFiles != null) {
                z = true;
                for (File file2 : listFiles) {
                    if ((bool == null || bool.booleanValue() == file2.getName().startsWith("Cookies")) && !k0(file2, bool)) {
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

    public static long l0(File file, Boolean bool) {
        long j = 0;
        if (file == null || !file.exists()) {
            return 0L;
        }
        if (file.isDirectory()) {
            File[] listFiles = file.listFiles();
            if (listFiles != null) {
                for (File file2 : listFiles) {
                    j += l0(file2, bool);
                }
                return j;
            }
        } else if (bool == null || bool.booleanValue() == file.getName().startsWith("Cookies")) {
            return file.length();
        }
        return 0L;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        Drawable mutate = context.getResources().getDrawable(2131232589).mutate();
        Drawable e = y40.e(context, 2131232590);
        int themedColor = getThemedColor(j6c.H6);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        mutate.setColorFilter(new PorterDuffColorFilter(themedColor, mode));
        e.setColorFilter(new PorterDuffColorFilter(getThemedColor(j6c.e7), mode));
        nk8 nk8Var = new nk8(mutate, e, (byte) 4);
        nk8Var.y = cm.M(2.0f);
        this.e = nk8Var;
        this.fragmentView = super.createView(context);
        this.a.y1();
        this.a.setSectionsDrawBackground(true);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        za zaVar;
        if (i == v18.W5 && (zaVar = this.a) != null) {
            zaVar.k3.O(true);
        }
    }

    @Override
    public final void g0(ArrayList arrayList, ksc kscVar) {
        String str;
        ArrayList<TL_account.WebDomainException> arrayList2;
        ArrayList<TL_account.WebDomainException> arrayList3;
        boolean S2 = getMessagesController().S2();
        arrayList.size();
        String M0 = on6.M0(2131752832, null);
        zqc zqcVar = new zqc(9);
        zqcVar.d = 1;
        zqcVar.m = M0;
        zqcVar.N(S2);
        arrayList.add(zqcVar);
        arrayList.add(zqc.E(on6.M0(2131752831, null)));
        int i = 0;
        if (!S2) {
            getMessagesController().U2();
            zqc i2 = zqc.i(17, on6.M0(2131742353, null));
            i2.N(getMessagesController().U2());
            arrayList.add(i2);
            arrayList.add(zqc.E(on6.M0(2131742352, null)));
            arrayList.add(zqc.v(on6.M0(2131752840, null)));
            arrayList.size();
            nk8 nk8Var = this.e;
            String M02 = on6.M0(2131752824, null);
            zqc zqcVar2 = new zqc(3);
            zqcVar2.d = 16;
            zqcVar2.H = nk8Var;
            zqcVar2.m = M02;
            zqcVar2.r = true;
            arrayList.add(zqcVar2);
            TL_account.TL_webBrowserSettings tL_webBrowserSettings = getMessagesController().v5;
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
                int i3 = sid.b;
                zqc M = zqc.M(sid.class);
                M.m = str2;
                M.o = str3;
                M.C = j;
                arrayList.add(M);
            }
            arrayList.add(zqc.E(on6.M0(2131752841, null)));
            if (!arrayList3.isEmpty()) {
                arrayList.size();
                zqc e = zqc.e(5, on6.M0(2131752823, null));
                e.s = true;
                arrayList.add(e);
                arrayList.add(zqc.E(null));
                return;
            }
            return;
        }
        arrayList.size();
        String M03 = on6.M0(2131752837, null);
        long j2 = this.n;
        String str4 = "";
        if (j2 <= 0) {
            str = "";
        } else {
            str = cm.j0(j2, false, false);
        }
        arrayList.add(zqc.d(3, 2131231788, M03, str));
        arrayList.size();
        String M04 = on6.M0(2131752839, null);
        long j3 = this.h;
        if (j3 > 0) {
            str4 = cm.j0(j3, false, false);
        }
        arrayList.add(zqc.d(2, 2131231787, M04, str4));
        arrayList.add(zqc.E(on6.M0(2131752835, null)));
        if (this.r > 0) {
            arrayList.size();
            arrayList.add(zqc.c(9, 2131231789, on6.M0(2131752825, null)));
            arrayList.size();
            arrayList.add(zqc.d(7, 2131231787, on6.M0(2131752830, null), on6.H(',', "BrowserSettingsHistoryPages", (int) this.r)));
            arrayList.add(zqc.E(null));
        }
        arrayList.add(zqc.v(on6.M0(2131752821, null)));
        arrayList.size();
        nk8 nk8Var2 = this.e;
        String M05 = on6.M0(2131752824, null);
        zqc zqcVar3 = new zqc(3);
        zqcVar3.d = 15;
        zqcVar3.H = nk8Var2;
        zqcVar3.m = M05;
        zqcVar3.r = true;
        arrayList.add(zqcVar3);
        TL_account.TL_webBrowserSettings tL_webBrowserSettings2 = getMessagesController().v5;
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
            int i5 = sid.b;
            zqc M2 = zqc.M(sid.class);
            M2.m = str5;
            M2.o = str6;
            M2.C = j4;
            arrayList.add(M2);
        }
        arrayList.add(zqc.E(on6.M0(2131752822, null)));
        if (!arrayList2.isEmpty()) {
            arrayList.size();
            zqc e2 = zqc.e(5, on6.M0(2131752823, null));
            e2.s = true;
            arrayList.add(e2);
            arrayList.add(zqc.E(null));
        }
        arrayList.size();
        arrayList.add(zqc.d(6, 2131232368, on6.M0(2131745403, null), sca.a().a));
        arrayList.add(zqc.E(on6.M0(2131752817, null)));
        boolean z = g31.a;
    }

    @Override
    public final bn9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final CharSequence h0() {
        return on6.M0(2131752816, null);
    }

    @Override
    public final void i0(zqc zqcVar, View view) {
        View view2;
        int i;
        int i2;
        boolean z;
        int i3;
        int i4 = zqcVar.d;
        if (i4 == 12) {
            hwa.I();
            ((f3c) view).setChecked(hwa.r0);
        } else if (i4 == 13) {
            hwa.s0 = !hwa.s0;
            SharedPreferences.Editor edit = ep7.e1().edit();
            edit.putBoolean("onlyLocalInstantView", hwa.s0);
            edit.apply();
            ((f3c) view).setChecked(hwa.s0);
        } else if (i4 == 17) {
            boolean z2 = !getMessagesController().U2();
            ep7 messagesController = getMessagesController();
            TL_account.TL_webBrowserSettings tL_webBrowserSettings = messagesController.v5;
            if (tL_webBrowserSettings != null) {
                messagesController.K5(tL_webBrowserSettings.open_external_browser, z2);
            }
            ((f3c) view).setChecked(z2);
            this.a.k3.O(true);
        } else if (i4 == 1) {
            ep7 messagesController2 = getMessagesController();
            TL_account.TL_webBrowserSettings tL_webBrowserSettings2 = messagesController2.v5;
            if (tL_webBrowserSettings2 != null) {
                messagesController2.K5(!tL_webBrowserSettings2.open_external_browser, tL_webBrowserSettings2.display_close_button);
            }
            boolean S2 = getMessagesController().S2();
            f3c f3cVar = (f3c) view;
            f3cVar.setChecked(S2);
            if (S2) {
                i3 = j6c.Z5;
            } else {
                i3 = j6c.Y5;
            }
            f3cVar.b(j6c.v0(null, i3, false), S2);
            this.a.k3.O(true);
        } else if (i4 == 10) {
            ep7 messagesController3 = getMessagesController();
            TL_account.TL_webBrowserSettings tL_webBrowserSettings3 = messagesController3.v5;
            if (tL_webBrowserSettings3 != null) {
                messagesController3.K5(tL_webBrowserSettings3.open_external_browser, true);
            }
            this.a.k3.O(true);
        } else if (i4 == 11) {
            ep7 messagesController4 = getMessagesController();
            TL_account.TL_webBrowserSettings tL_webBrowserSettings4 = messagesController4.v5;
            if (tL_webBrowserSettings4 != null) {
                messagesController4.K5(tL_webBrowserSettings4.open_external_browser, false);
            }
            this.a.k3.O(true);
        } else {
            String str = "";
            if (i4 == 2) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                String M0 = on6.M0(2131752839, null);
                ee eeVar = alertDialog$Builder.a;
                eeVar.V = M0;
                if (this.h != 0) {
                    str = y40.k(new StringBuilder(" ("), cm.j0(this.h, false, false), ")");
                }
                eeVar.X = on6.a0(null, null, 2131752838, str);
                alertDialog$Builder.j(on6.M0(2131752060, null), new wd(this) {
                    public final uid b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void p(ee eeVar2, int i5) {
                        byte b = r2;
                        uid uidVar = this.b;
                        switch (b) {
                            case 0:
                                a.b.deleteDatabase("webview.db");
                                a.b.deleteDatabase("webviewCache.db");
                                WebStorage.getInstance().deleteAllData();
                                try {
                                    WebView webView = new WebView(uidVar.getParentActivity());
                                    webView.clearCache(true);
                                    webView.clearHistory();
                                    webView.destroy();
                                } catch (Exception unused) {
                                }
                                try {
                                    File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file.exists()) {
                                        uid.k0(file, Boolean.FALSE);
                                    }
                                } catch (Exception e) {
                                    pj4.g(e, true);
                                }
                                try {
                                    File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                    if (file2.exists()) {
                                        uid.k0(file2, null);
                                    }
                                } catch (Exception e2) {
                                    pj4.g(e2, true);
                                }
                                ue4 c = ue4.c();
                                HashMap hashMap = (HashMap) c.d;
                                if (hashMap == null) {
                                    c.b = false;
                                    c.a = true;
                                    c.d = new HashMap();
                                } else {
                                    hashMap.clear();
                                }
                                c.e();
                                uidVar.m0();
                                return;
                            case 1:
                                CookieManager cookieManager = CookieManager.getInstance();
                                cookieManager.removeAllCookies(null);
                                cookieManager.flush();
                                try {
                                    File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file3.exists()) {
                                        uid.k0(file3, Boolean.TRUE);
                                    }
                                } catch (Exception e3) {
                                    pj4.g(e3, true);
                                }
                                uidVar.m0();
                                return;
                            case 2:
                                try {
                                    cge.c.clear();
                                    cge.d.clear();
                                    File file4 = new File(kj4.A(4), "webhistory.dat");
                                    if (file4.exists()) {
                                        file4.delete();
                                    }
                                } catch (Exception e4) {
                                    pj4.g(e4, true);
                                }
                                uidVar.r = 0L;
                                uidVar.a.k3.O(true);
                                return;
                            default:
                                ep7 messagesController5 = uidVar.getMessagesController();
                                TL_account.TL_webBrowserSettings tL_webBrowserSettings5 = messagesController5.v5;
                                if (tL_webBrowserSettings5 != null) {
                                    tL_webBrowserSettings5.open_external_browser = true;
                                    tL_webBrowserSettings5.display_close_button = true;
                                    tL_webBrowserSettings5.external_exceptions.clear();
                                    messagesController5.v5.inapp_exceptions.clear();
                                    messagesController5.f5(messagesController5.v5);
                                }
                                messagesController5.getConnectionsManager().sendRequestTyped(new TL_account.deleteWebBrowserSettingsExceptions(), new tc((byte) 0), new kk7(messagesController5, (byte) 4));
                                uidVar.a.k3.O(true);
                                return;
                        }
                    }
                });
                alertDialog$Builder.g(on6.M0(2131752564, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
            } else if (i4 == 3) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                String M02 = on6.M0(2131752837, null);
                ee eeVar2 = alertDialog$Builder2.a;
                eeVar2.V = M02;
                if (this.n != 0) {
                    str = y40.k(new StringBuilder(" ("), cm.j0(this.n, false, false), ")");
                }
                eeVar2.X = on6.a0(null, null, 2131752836, str);
                alertDialog$Builder2.j(on6.M0(2131752060, null), new wd(this) {
                    public final uid b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void p(ee eeVar22, int i5) {
                        byte b = r2;
                        uid uidVar = this.b;
                        switch (b) {
                            case 0:
                                a.b.deleteDatabase("webview.db");
                                a.b.deleteDatabase("webviewCache.db");
                                WebStorage.getInstance().deleteAllData();
                                try {
                                    WebView webView = new WebView(uidVar.getParentActivity());
                                    webView.clearCache(true);
                                    webView.clearHistory();
                                    webView.destroy();
                                } catch (Exception unused) {
                                }
                                try {
                                    File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file.exists()) {
                                        uid.k0(file, Boolean.FALSE);
                                    }
                                } catch (Exception e) {
                                    pj4.g(e, true);
                                }
                                try {
                                    File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                    if (file2.exists()) {
                                        uid.k0(file2, null);
                                    }
                                } catch (Exception e2) {
                                    pj4.g(e2, true);
                                }
                                ue4 c = ue4.c();
                                HashMap hashMap = (HashMap) c.d;
                                if (hashMap == null) {
                                    c.b = false;
                                    c.a = true;
                                    c.d = new HashMap();
                                } else {
                                    hashMap.clear();
                                }
                                c.e();
                                uidVar.m0();
                                return;
                            case 1:
                                CookieManager cookieManager = CookieManager.getInstance();
                                cookieManager.removeAllCookies(null);
                                cookieManager.flush();
                                try {
                                    File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file3.exists()) {
                                        uid.k0(file3, Boolean.TRUE);
                                    }
                                } catch (Exception e3) {
                                    pj4.g(e3, true);
                                }
                                uidVar.m0();
                                return;
                            case 2:
                                try {
                                    cge.c.clear();
                                    cge.d.clear();
                                    File file4 = new File(kj4.A(4), "webhistory.dat");
                                    if (file4.exists()) {
                                        file4.delete();
                                    }
                                } catch (Exception e4) {
                                    pj4.g(e4, true);
                                }
                                uidVar.r = 0L;
                                uidVar.a.k3.O(true);
                                return;
                            default:
                                ep7 messagesController5 = uidVar.getMessagesController();
                                TL_account.TL_webBrowserSettings tL_webBrowserSettings5 = messagesController5.v5;
                                if (tL_webBrowserSettings5 != null) {
                                    tL_webBrowserSettings5.open_external_browser = true;
                                    tL_webBrowserSettings5.display_close_button = true;
                                    tL_webBrowserSettings5.external_exceptions.clear();
                                    messagesController5.v5.inapp_exceptions.clear();
                                    messagesController5.f5(messagesController5.v5);
                                }
                                messagesController5.getConnectionsManager().sendRequestTyped(new TL_account.deleteWebBrowserSettingsExceptions(), new tc((byte) 0), new kk7(messagesController5, (byte) 4));
                                uidVar.a.k3.O(true);
                                return;
                        }
                    }
                });
                alertDialog$Builder2.g(on6.M0(2131752564, null), null);
                alertDialog$Builder2.c(-1);
                alertDialog$Builder2.o();
            } else if (i4 == 7) {
                ArrayList a = cge.a(null);
                int size = a.size();
                long j = Long.MAX_VALUE;
                int i5 = 0;
                while (i5 < size) {
                    Object obj = a.get(i5);
                    i5++;
                    j = Math.min(j, ((n21) obj).b);
                }
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                String M03 = on6.M0(2131752830, null);
                ee eeVar3 = alertDialog$Builder3.a;
                eeVar3.V = M03;
                eeVar3.X = on6.a0(null, null, 2131752829, on6.u(j / 1000, false));
                alertDialog$Builder3.j(on6.M0(2131752060, null), new wd(this) {
                    public final uid b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void p(ee eeVar22, int i52) {
                        byte b = r2;
                        uid uidVar = this.b;
                        switch (b) {
                            case 0:
                                a.b.deleteDatabase("webview.db");
                                a.b.deleteDatabase("webviewCache.db");
                                WebStorage.getInstance().deleteAllData();
                                try {
                                    WebView webView = new WebView(uidVar.getParentActivity());
                                    webView.clearCache(true);
                                    webView.clearHistory();
                                    webView.destroy();
                                } catch (Exception unused) {
                                }
                                try {
                                    File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file.exists()) {
                                        uid.k0(file, Boolean.FALSE);
                                    }
                                } catch (Exception e) {
                                    pj4.g(e, true);
                                }
                                try {
                                    File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                    if (file2.exists()) {
                                        uid.k0(file2, null);
                                    }
                                } catch (Exception e2) {
                                    pj4.g(e2, true);
                                }
                                ue4 c = ue4.c();
                                HashMap hashMap = (HashMap) c.d;
                                if (hashMap == null) {
                                    c.b = false;
                                    c.a = true;
                                    c.d = new HashMap();
                                } else {
                                    hashMap.clear();
                                }
                                c.e();
                                uidVar.m0();
                                return;
                            case 1:
                                CookieManager cookieManager = CookieManager.getInstance();
                                cookieManager.removeAllCookies(null);
                                cookieManager.flush();
                                try {
                                    File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file3.exists()) {
                                        uid.k0(file3, Boolean.TRUE);
                                    }
                                } catch (Exception e3) {
                                    pj4.g(e3, true);
                                }
                                uidVar.m0();
                                return;
                            case 2:
                                try {
                                    cge.c.clear();
                                    cge.d.clear();
                                    File file4 = new File(kj4.A(4), "webhistory.dat");
                                    if (file4.exists()) {
                                        file4.delete();
                                    }
                                } catch (Exception e4) {
                                    pj4.g(e4, true);
                                }
                                uidVar.r = 0L;
                                uidVar.a.k3.O(true);
                                return;
                            default:
                                ep7 messagesController5 = uidVar.getMessagesController();
                                TL_account.TL_webBrowserSettings tL_webBrowserSettings5 = messagesController5.v5;
                                if (tL_webBrowserSettings5 != null) {
                                    tL_webBrowserSettings5.open_external_browser = true;
                                    tL_webBrowserSettings5.display_close_button = true;
                                    tL_webBrowserSettings5.external_exceptions.clear();
                                    messagesController5.v5.inapp_exceptions.clear();
                                    messagesController5.f5(messagesController5.v5);
                                }
                                messagesController5.getConnectionsManager().sendRequestTyped(new TL_account.deleteWebBrowserSettingsExceptions(), new tc((byte) 0), new kk7(messagesController5, (byte) 4));
                                uidVar.a.k3.O(true);
                                return;
                        }
                    }
                });
                alertDialog$Builder3.g(on6.M0(2131752564, null), null);
                alertDialog$Builder3.c(-1);
                alertDialog$Builder3.o();
            } else if (i4 == 9) {
                sr5[] sr5VarArr = {null};
                e sr5Var = new sr5(null, new tv9(this, sr5VarArr, (byte) 29));
                sr5VarArr[0] = sr5Var;
                presentFragment(sr5Var);
            } else if (i4 == 5) {
                AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                String M04 = on6.M0(2131742356, null);
                ee eeVar4 = alertDialog$Builder4.a;
                eeVar4.V = M04;
                eeVar4.X = on6.M0(2131742357, null);
                alertDialog$Builder4.j(on6.M0(2131751557, null), new wd(this) {
                    public final uid b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void p(ee eeVar22, int i52) {
                        byte b = r2;
                        uid uidVar = this.b;
                        switch (b) {
                            case 0:
                                a.b.deleteDatabase("webview.db");
                                a.b.deleteDatabase("webviewCache.db");
                                WebStorage.getInstance().deleteAllData();
                                try {
                                    WebView webView = new WebView(uidVar.getParentActivity());
                                    webView.clearCache(true);
                                    webView.clearHistory();
                                    webView.destroy();
                                } catch (Exception unused) {
                                }
                                try {
                                    File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file.exists()) {
                                        uid.k0(file, Boolean.FALSE);
                                    }
                                } catch (Exception e) {
                                    pj4.g(e, true);
                                }
                                try {
                                    File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                    if (file2.exists()) {
                                        uid.k0(file2, null);
                                    }
                                } catch (Exception e2) {
                                    pj4.g(e2, true);
                                }
                                ue4 c = ue4.c();
                                HashMap hashMap = (HashMap) c.d;
                                if (hashMap == null) {
                                    c.b = false;
                                    c.a = true;
                                    c.d = new HashMap();
                                } else {
                                    hashMap.clear();
                                }
                                c.e();
                                uidVar.m0();
                                return;
                            case 1:
                                CookieManager cookieManager = CookieManager.getInstance();
                                cookieManager.removeAllCookies(null);
                                cookieManager.flush();
                                try {
                                    File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file3.exists()) {
                                        uid.k0(file3, Boolean.TRUE);
                                    }
                                } catch (Exception e3) {
                                    pj4.g(e3, true);
                                }
                                uidVar.m0();
                                return;
                            case 2:
                                try {
                                    cge.c.clear();
                                    cge.d.clear();
                                    File file4 = new File(kj4.A(4), "webhistory.dat");
                                    if (file4.exists()) {
                                        file4.delete();
                                    }
                                } catch (Exception e4) {
                                    pj4.g(e4, true);
                                }
                                uidVar.r = 0L;
                                uidVar.a.k3.O(true);
                                return;
                            default:
                                ep7 messagesController5 = uidVar.getMessagesController();
                                TL_account.TL_webBrowserSettings tL_webBrowserSettings5 = messagesController5.v5;
                                if (tL_webBrowserSettings5 != null) {
                                    tL_webBrowserSettings5.open_external_browser = true;
                                    tL_webBrowserSettings5.display_close_button = true;
                                    tL_webBrowserSettings5.external_exceptions.clear();
                                    messagesController5.v5.inapp_exceptions.clear();
                                    messagesController5.f5(messagesController5.v5);
                                }
                                messagesController5.getConnectionsManager().sendRequestTyped(new TL_account.deleteWebBrowserSettingsExceptions(), new tc((byte) 0), new kk7(messagesController5, (byte) 4));
                                uidVar.a.k3.O(true);
                                return;
                        }
                    }
                });
                alertDialog$Builder4.g(on6.M0(2131752564, null), null);
                alertDialog$Builder4.c(-1);
                alertDialog$Builder4.o();
            } else if (zqcVar.J(sid.class)) {
                tid tidVar = (tid) view;
                String str2 = tidVar.e;
                y56 I = y56.I((ViewGroup) this.fragmentView, null, tidVar);
                I.s = (short) 40;
                I.b(2131231797, on6.M0(2131745927, null), new mad(this, str2, (byte) 21), false);
                I.c0();
            } else {
                int i6 = zqcVar.d;
                if (i6 == 6) {
                    if (getParentActivity() != null) {
                        AtomicReference atomicReference = new AtomicReference();
                        LinearLayout linearLayout = new LinearLayout(getParentActivity());
                        linearLayout.setOrientation(1);
                        ArrayList b = sca.b();
                        int size2 = b.size();
                        CharSequence[] charSequenceArr = new CharSequence[size2];
                        for (int i7 = 0; i7 < size2; i7++) {
                            charSequenceArr[i7] = ((sca) b.get(i7)).a;
                            ji9 ji9Var = new ji9(getParentActivity(), null);
                            ji9Var.setPadding(cm.M(4.0f), 0, cm.M(4.0f), 0);
                            ji9Var.a(j6c.v0(null, j6c.a7, false), j6c.v0(null, j6c.y5, false));
                            CharSequence charSequence = charSequenceArr[i7];
                            if (i7 == hwa.l0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ji9Var.b(charSequence, z);
                            int i8 = j6c.c6;
                            w2a c0 = j6c.c0(j6c.v0(null, i8, false), 2, -1);
                            i7c M = m7c.M(i8);
                            ji9Var.setBackground(c0);
                            m7c.j(ji9Var, c0, null, M, null);
                            linearLayout.addView(ji9Var);
                            ji9Var.setOnClickListener(new ve(i7, view, atomicReference));
                        }
                        AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(getParentActivity());
                        String M05 = on6.M0(2131745403, null);
                        ee eeVar5 = alertDialog$Builder5.a;
                        eeVar5.V = M05;
                        alertDialog$Builder5.n(linearLayout);
                        alertDialog$Builder5.g(on6.M0(2131752564, null), null);
                        atomicReference.set(eeVar5);
                        showDialog(eeVar5);
                    }
                } else if (i6 == 15 || i6 == 16) {
                    boolean S22 = getMessagesController().S2();
                    if (getMessagesController().R2(S22)) {
                        ek.r0(this, on6.M0(2131742354, null), on6.M0(2131742355, null), null);
                        return;
                    }
                    Activity parentActivity = getParentActivity();
                    f6c resourceProvider = getResourceProvider();
                    va vaVar = new va((byte) 12, this, S22);
                    Pattern pattern = ek.a;
                    Activity X = cm.X(parentActivity);
                    if (X != null) {
                        view2 = X.getCurrentFocus();
                    } else {
                        view2 = null;
                    }
                    ee[] eeVarArr = new ee[1];
                    AlertDialog$Builder alertDialog$Builder6 = new AlertDialog$Builder(0, resourceProvider, parentActivity);
                    if (S22) {
                        i = 2131752843;
                    } else {
                        i = 2131752842;
                    }
                    String M06 = on6.M0(i, null);
                    ee eeVar6 = alertDialog$Builder6.a;
                    eeVar6.V = M06;
                    if (S22) {
                        i2 = 2131752845;
                    } else {
                        i2 = 2131752844;
                    }
                    eeVar6.X = on6.M0(i2, null);
                    ?? editTextBoldCursor = new EditTextBoldCursor(parentActivity);
                    editTextBoldCursor.setTextSize(1, 16.0f);
                    int i9 = j6c.d5;
                    m7c.X(editTextBoldCursor, i9, resourceProvider);
                    m7c.D(editTextBoldCursor, j6c.Gi, resourceProvider);
                    editTextBoldCursor.setHint(on6.M0(2131752846, null));
                    editTextBoldCursor.setInputType(17);
                    editTextBoldCursor.setImeOptions(6);
                    editTextBoldCursor.setSingleLine(true);
                    editTextBoldCursor.setFocusable(true);
                    editTextBoldCursor.setPadding(cm.M(16.0f), cm.M(13.0f), cm.M(16.0f), cm.M(13.0f));
                    editTextBoldCursor.setCursorWidth(1.5f);
                    editTextBoldCursor.B(j6c.k6, resourceProvider);
                    ShapeDrawable Y = j6c.Y(cm.M(22.0f), j6c.p1(0.06f, j6c.u0(i9, resourceProvider)));
                    i7c K = m7c.K(0.06f, i9);
                    editTextBoldCursor.setBackground(Y);
                    m7c.j(editTextBoldCursor, Y, K, null, resourceProvider);
                    tl7 tl7Var = new tl7(editTextBoldCursor, vaVar, eeVarArr, view2, (byte) 7);
                    editTextBoldCursor.setOnEditorActionListener(new t6(tl7Var, (byte) 1));
                    LinearLayout linearLayout2 = new LinearLayout(parentActivity);
                    linearLayout2.setOrientation(1);
                    linearLayout2.addView((View) editTextBoldCursor, zdf.k(24.0f, 4.0f, 24.0f, 9.0f, -1, -2));
                    alertDialog$Builder6.b();
                    alertDialog$Builder6.n(linearLayout2);
                    eeVar6.a = Math.min(cm.M(320.0f), (cm.q.x * 85) / 100);
                    alertDialog$Builder6.j(on6.M0(2131751313, null), new l0(tl7Var, (byte) 17));
                    alertDialog$Builder6.g(on6.M0(2131752564, null), new wg((byte) 18));
                    eeVarArr[0] = eeVar6;
                    eeVar6.n0 = false;
                    eeVar6.setOnDismissListener(new n1(editTextBoldCursor, (byte) 4));
                    eeVarArr[0].setOnShowListener(new zf(editTextBoldCursor, (byte) 1));
                    eeVarArr[0].show();
                }
            }
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean j0(zqc zqcVar, View view) {
        return false;
    }

    public final void m0() {
        ksc kscVar;
        ArrayList a = cge.a(new pdd(this, (byte) 2));
        if (a != null) {
            this.r = a.size();
            za zaVar = this.a;
            if (zaVar != null && (kscVar = zaVar.k3) != null && zaVar.K) {
                kscVar.O(true);
            }
        }
        Utilities.e.b(new m6d(this, (byte) 21));
    }

    @Override
    public final boolean onFragmentCreate() {
        m0();
        getNotificationCenter().b(this, v18.W5);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, v18.W5);
    }

    @Override
    public final void onThemeColorsChanged() {
        boolean z;
        super.onThemeColorsChanged();
        try {
            nk8 nk8Var = this.e;
            if (nk8Var != null) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                int themedColor = getThemedColor(j6c.H6);
                int themedColor2 = getThemedColor(j6c.e7);
                if (themedColor != this.s || themedColor2 != this.w) {
                    this.s = themedColor;
                    this.w = themedColor2;
                    Drawable drawable = nk8Var.a;
                    if (drawable != null) {
                        drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
                    }
                    Drawable drawable2 = nk8Var.b;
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
            pj4.g(e, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
