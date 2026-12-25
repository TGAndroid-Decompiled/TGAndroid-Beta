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
public final class akd extends ltc implements r28 {
    public zk8 e;
    public final wu f;
    public long h;
    public long n;
    public long r;
    public int s;
    public int w;

    public akd(wu wuVar) {
        this.f = wuVar;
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
        Drawable mutate = context.getResources().getDrawable(2131232590).mutate();
        Drawable e = y50.e(context, 2131232591);
        int themedColor = getThemedColor(d7c.H6);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        mutate.setColorFilter(new PorterDuffColorFilter(themedColor, mode));
        e.setColorFilter(new PorterDuffColorFilter(getThemedColor(d7c.e7), mode));
        zk8 zk8Var = new zk8(mutate, e, (byte) 4);
        zk8Var.y = cn.M(2.0f);
        this.e = zk8Var;
        this.fragmentView = super.createView(context);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        za zaVar;
        if (i == v28.a6 && (zaVar = this.a) != null) {
            zaVar.j3.O(true);
        }
    }

    @Override
    public final void g0(ArrayList arrayList, jtc jtcVar) {
        String str;
        ArrayList<TL_account.WebDomainException> arrayList2;
        ArrayList<TL_account.WebDomainException> arrayList3;
        boolean W2 = getMessagesController().W2();
        arrayList.size();
        String M0 = uo6.M0(2131752800, null);
        yrc yrcVar = new yrc(9);
        yrcVar.d = 1;
        yrcVar.m = M0;
        yrcVar.N(W2);
        arrayList.add(yrcVar);
        arrayList.add(yrc.E(uo6.M0(2131752799, null)));
        int i = 0;
        if (!W2) {
            getMessagesController().Y2();
            yrc i2 = yrc.i(17, uo6.M0(2131742280, null));
            i2.N(getMessagesController().Y2());
            arrayList.add(i2);
            arrayList.add(yrc.E(uo6.M0(2131742279, null)));
            arrayList.add(yrc.v(uo6.M0(2131752808, null)));
            arrayList.size();
            zk8 zk8Var = this.e;
            String M02 = uo6.M0(2131752792, null);
            yrc yrcVar2 = new yrc(3);
            yrcVar2.d = 16;
            yrcVar2.H = zk8Var;
            yrcVar2.m = M02;
            yrcVar2.r = true;
            arrayList.add(yrcVar2);
            TL_account.TL_webBrowserSettings tL_webBrowserSettings = getMessagesController().w5;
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
                int i3 = yjd.b;
                yrc M = yrc.M(yjd.class);
                M.m = str2;
                M.o = str3;
                M.C = j;
                arrayList.add(M);
            }
            arrayList.add(yrc.E(uo6.M0(2131752809, null)));
            if (!arrayList3.isEmpty()) {
                arrayList.size();
                yrc e = yrc.e(5, uo6.M0(2131752791, null));
                e.s = true;
                arrayList.add(e);
                arrayList.add(yrc.E(null));
                return;
            }
            return;
        }
        arrayList.size();
        String M03 = uo6.M0(2131752805, null);
        long j2 = this.n;
        String str4 = "";
        if (j2 <= 0) {
            str = "";
        } else {
            str = cn.j0(j2, false, false);
        }
        arrayList.add(yrc.d(3, 2131231789, M03, str));
        arrayList.size();
        String M04 = uo6.M0(2131752807, null);
        long j3 = this.h;
        if (j3 > 0) {
            str4 = cn.j0(j3, false, false);
        }
        arrayList.add(yrc.d(2, 2131231788, M04, str4));
        arrayList.add(yrc.E(uo6.M0(2131752803, null)));
        if (this.r > 0) {
            arrayList.size();
            arrayList.add(yrc.c(9, 2131231790, uo6.M0(2131752793, null)));
            arrayList.size();
            arrayList.add(yrc.d(7, 2131231788, uo6.M0(2131752798, null), uo6.H(',', "BrowserSettingsHistoryPages", (int) this.r)));
            arrayList.add(yrc.E(null));
        }
        arrayList.add(yrc.v(uo6.M0(2131752789, null)));
        arrayList.size();
        zk8 zk8Var2 = this.e;
        String M05 = uo6.M0(2131752792, null);
        yrc yrcVar3 = new yrc(3);
        yrcVar3.d = 15;
        yrcVar3.H = zk8Var2;
        yrcVar3.m = M05;
        yrcVar3.r = true;
        arrayList.add(yrcVar3);
        TL_account.TL_webBrowserSettings tL_webBrowserSettings2 = getMessagesController().w5;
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
            int i5 = yjd.b;
            yrc M2 = yrc.M(yjd.class);
            M2.m = str5;
            M2.o = str6;
            M2.C = j4;
            arrayList.add(M2);
        }
        arrayList.add(yrc.E(uo6.M0(2131752790, null)));
        if (!arrayList2.isEmpty()) {
            arrayList.size();
            yrc e2 = yrc.e(5, uo6.M0(2131752791, null));
            e2.s = true;
            arrayList.add(e2);
            arrayList.add(yrc.E(null));
        }
        arrayList.size();
        arrayList.add(yrc.d(6, 2131232369, uo6.M0(2131745361, null), hda.a().a));
        arrayList.add(yrc.E(uo6.M0(2131752785, null)));
        boolean z = e41.a;
    }

    @Override
    public final un9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final CharSequence h0() {
        return uo6.M0(2131752784, null);
    }

    @Override
    public final void i0(yrc yrcVar, View view) {
        View view2;
        int i;
        int i2;
        boolean z;
        int i3;
        int i4 = yrcVar.d;
        if (i4 == 12) {
            xwa.K();
            ((a4c) view).setChecked(xwa.q0);
        } else if (i4 == 13) {
            xwa.r0 = !xwa.r0;
            SharedPreferences.Editor edit = cq7.g1().edit();
            edit.putBoolean("onlyLocalInstantView", xwa.r0);
            edit.apply();
            ((a4c) view).setChecked(xwa.r0);
        } else if (i4 == 17) {
            boolean z2 = !getMessagesController().Y2();
            cq7 messagesController = getMessagesController();
            TL_account.TL_webBrowserSettings tL_webBrowserSettings = messagesController.w5;
            if (tL_webBrowserSettings != null) {
                messagesController.P5(tL_webBrowserSettings.open_external_browser, z2);
            }
            ((a4c) view).setChecked(z2);
            this.a.j3.O(true);
        } else if (i4 == 1) {
            cq7 messagesController2 = getMessagesController();
            TL_account.TL_webBrowserSettings tL_webBrowserSettings2 = messagesController2.w5;
            if (tL_webBrowserSettings2 != null) {
                messagesController2.P5(!tL_webBrowserSettings2.open_external_browser, tL_webBrowserSettings2.display_close_button);
            }
            boolean W2 = getMessagesController().W2();
            a4c a4cVar = (a4c) view;
            a4cVar.setChecked(W2);
            if (W2) {
                i3 = d7c.Z5;
            } else {
                i3 = d7c.Y5;
            }
            a4cVar.b(d7c.v0(null, i3, false), W2);
            this.a.j3.O(true);
        } else if (i4 == 10) {
            cq7 messagesController3 = getMessagesController();
            TL_account.TL_webBrowserSettings tL_webBrowserSettings3 = messagesController3.w5;
            if (tL_webBrowserSettings3 != null) {
                messagesController3.P5(tL_webBrowserSettings3.open_external_browser, true);
            }
            this.a.j3.O(true);
        } else if (i4 == 11) {
            cq7 messagesController4 = getMessagesController();
            TL_account.TL_webBrowserSettings tL_webBrowserSettings4 = messagesController4.w5;
            if (tL_webBrowserSettings4 != null) {
                messagesController4.P5(tL_webBrowserSettings4.open_external_browser, false);
            }
            this.a.j3.O(true);
        } else {
            String str = "";
            if (i4 == 2) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                String M0 = uo6.M0(2131752807, null);
                ef efVar = alertDialog$Builder.a;
                efVar.V = M0;
                if (this.h != 0) {
                    str = y50.k(new StringBuilder(" ("), cn.j0(this.h, false, false), ")");
                }
                efVar.X = uo6.a0(null, null, 2131752806, str);
                alertDialog$Builder.j(uo6.M0(2131752024, null), new we(this) {
                    public final akd b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void y(ef efVar2, int i5) {
                        byte b = r2;
                        akd akdVar = this.b;
                        switch (b) {
                            case 0:
                                a.b.deleteDatabase("webview.db");
                                a.b.deleteDatabase("webviewCache.db");
                                WebStorage.getInstance().deleteAllData();
                                try {
                                    WebView webView = new WebView(akdVar.getParentActivity());
                                    webView.clearCache(true);
                                    webView.clearHistory();
                                    webView.destroy();
                                } catch (Exception unused) {
                                }
                                try {
                                    File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file.exists()) {
                                        akd.k0(file, Boolean.FALSE);
                                    }
                                } catch (Exception e) {
                                    rk4.g(e, true);
                                }
                                try {
                                    File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                    if (file2.exists()) {
                                        akd.k0(file2, null);
                                    }
                                } catch (Exception e2) {
                                    rk4.g(e2, true);
                                }
                                wf4 c = wf4.c();
                                HashMap hashMap = (HashMap) c.d;
                                if (hashMap == null) {
                                    c.b = false;
                                    c.a = true;
                                    c.d = new HashMap();
                                } else {
                                    hashMap.clear();
                                }
                                c.e();
                                akdVar.m0();
                                return;
                            case 1:
                                CookieManager cookieManager = CookieManager.getInstance();
                                cookieManager.removeAllCookies(null);
                                cookieManager.flush();
                                try {
                                    File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file3.exists()) {
                                        akd.k0(file3, Boolean.TRUE);
                                    }
                                } catch (Exception e3) {
                                    rk4.g(e3, true);
                                }
                                akdVar.m0();
                                return;
                            case 2:
                                try {
                                    ohe.c.clear();
                                    ohe.d.clear();
                                    File file4 = new File(mk4.B(4), "webhistory.dat");
                                    if (file4.exists()) {
                                        file4.delete();
                                    }
                                } catch (Exception e4) {
                                    rk4.g(e4, true);
                                }
                                akdVar.r = 0L;
                                akdVar.a.j3.O(true);
                                return;
                            default:
                                cq7 messagesController5 = akdVar.getMessagesController();
                                TL_account.TL_webBrowserSettings tL_webBrowserSettings5 = messagesController5.w5;
                                if (tL_webBrowserSettings5 != null) {
                                    tL_webBrowserSettings5.open_external_browser = true;
                                    tL_webBrowserSettings5.display_close_button = true;
                                    tL_webBrowserSettings5.external_exceptions.clear();
                                    messagesController5.w5.inapp_exceptions.clear();
                                    messagesController5.k5(messagesController5.w5);
                                }
                                messagesController5.getConnectionsManager().sendRequestTyped(new TLMethod_account_deleteWebBrowserSettingsExceptions(), new oc((byte) 0), new il7(messagesController5, (byte) 4));
                                akdVar.a.j3.O(true);
                                return;
                        }
                    }
                });
                alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
            } else if (i4 == 3) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                String M02 = uo6.M0(2131752805, null);
                ef efVar2 = alertDialog$Builder2.a;
                efVar2.V = M02;
                if (this.n != 0) {
                    str = y50.k(new StringBuilder(" ("), cn.j0(this.n, false, false), ")");
                }
                efVar2.X = uo6.a0(null, null, 2131752804, str);
                alertDialog$Builder2.j(uo6.M0(2131752024, null), new we(this) {
                    public final akd b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void y(ef efVar22, int i5) {
                        byte b = r2;
                        akd akdVar = this.b;
                        switch (b) {
                            case 0:
                                a.b.deleteDatabase("webview.db");
                                a.b.deleteDatabase("webviewCache.db");
                                WebStorage.getInstance().deleteAllData();
                                try {
                                    WebView webView = new WebView(akdVar.getParentActivity());
                                    webView.clearCache(true);
                                    webView.clearHistory();
                                    webView.destroy();
                                } catch (Exception unused) {
                                }
                                try {
                                    File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file.exists()) {
                                        akd.k0(file, Boolean.FALSE);
                                    }
                                } catch (Exception e) {
                                    rk4.g(e, true);
                                }
                                try {
                                    File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                    if (file2.exists()) {
                                        akd.k0(file2, null);
                                    }
                                } catch (Exception e2) {
                                    rk4.g(e2, true);
                                }
                                wf4 c = wf4.c();
                                HashMap hashMap = (HashMap) c.d;
                                if (hashMap == null) {
                                    c.b = false;
                                    c.a = true;
                                    c.d = new HashMap();
                                } else {
                                    hashMap.clear();
                                }
                                c.e();
                                akdVar.m0();
                                return;
                            case 1:
                                CookieManager cookieManager = CookieManager.getInstance();
                                cookieManager.removeAllCookies(null);
                                cookieManager.flush();
                                try {
                                    File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file3.exists()) {
                                        akd.k0(file3, Boolean.TRUE);
                                    }
                                } catch (Exception e3) {
                                    rk4.g(e3, true);
                                }
                                akdVar.m0();
                                return;
                            case 2:
                                try {
                                    ohe.c.clear();
                                    ohe.d.clear();
                                    File file4 = new File(mk4.B(4), "webhistory.dat");
                                    if (file4.exists()) {
                                        file4.delete();
                                    }
                                } catch (Exception e4) {
                                    rk4.g(e4, true);
                                }
                                akdVar.r = 0L;
                                akdVar.a.j3.O(true);
                                return;
                            default:
                                cq7 messagesController5 = akdVar.getMessagesController();
                                TL_account.TL_webBrowserSettings tL_webBrowserSettings5 = messagesController5.w5;
                                if (tL_webBrowserSettings5 != null) {
                                    tL_webBrowserSettings5.open_external_browser = true;
                                    tL_webBrowserSettings5.display_close_button = true;
                                    tL_webBrowserSettings5.external_exceptions.clear();
                                    messagesController5.w5.inapp_exceptions.clear();
                                    messagesController5.k5(messagesController5.w5);
                                }
                                messagesController5.getConnectionsManager().sendRequestTyped(new TLMethod_account_deleteWebBrowserSettingsExceptions(), new oc((byte) 0), new il7(messagesController5, (byte) 4));
                                akdVar.a.j3.O(true);
                                return;
                        }
                    }
                });
                alertDialog$Builder2.g(uo6.M0(2131752532, null), null);
                alertDialog$Builder2.c(-1);
                alertDialog$Builder2.o();
            } else if (i4 == 7) {
                ArrayList a = ohe.a(null);
                int size = a.size();
                long j = Long.MAX_VALUE;
                int i5 = 0;
                while (i5 < size) {
                    Object obj = a.get(i5);
                    i5++;
                    j = Math.min(j, ((l31) obj).b);
                }
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                String M03 = uo6.M0(2131752798, null);
                ef efVar3 = alertDialog$Builder3.a;
                efVar3.V = M03;
                efVar3.X = uo6.a0(null, null, 2131752797, uo6.u(j / 1000, false));
                alertDialog$Builder3.j(uo6.M0(2131752024, null), new we(this) {
                    public final akd b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void y(ef efVar22, int i52) {
                        byte b = r2;
                        akd akdVar = this.b;
                        switch (b) {
                            case 0:
                                a.b.deleteDatabase("webview.db");
                                a.b.deleteDatabase("webviewCache.db");
                                WebStorage.getInstance().deleteAllData();
                                try {
                                    WebView webView = new WebView(akdVar.getParentActivity());
                                    webView.clearCache(true);
                                    webView.clearHistory();
                                    webView.destroy();
                                } catch (Exception unused) {
                                }
                                try {
                                    File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file.exists()) {
                                        akd.k0(file, Boolean.FALSE);
                                    }
                                } catch (Exception e) {
                                    rk4.g(e, true);
                                }
                                try {
                                    File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                    if (file2.exists()) {
                                        akd.k0(file2, null);
                                    }
                                } catch (Exception e2) {
                                    rk4.g(e2, true);
                                }
                                wf4 c = wf4.c();
                                HashMap hashMap = (HashMap) c.d;
                                if (hashMap == null) {
                                    c.b = false;
                                    c.a = true;
                                    c.d = new HashMap();
                                } else {
                                    hashMap.clear();
                                }
                                c.e();
                                akdVar.m0();
                                return;
                            case 1:
                                CookieManager cookieManager = CookieManager.getInstance();
                                cookieManager.removeAllCookies(null);
                                cookieManager.flush();
                                try {
                                    File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file3.exists()) {
                                        akd.k0(file3, Boolean.TRUE);
                                    }
                                } catch (Exception e3) {
                                    rk4.g(e3, true);
                                }
                                akdVar.m0();
                                return;
                            case 2:
                                try {
                                    ohe.c.clear();
                                    ohe.d.clear();
                                    File file4 = new File(mk4.B(4), "webhistory.dat");
                                    if (file4.exists()) {
                                        file4.delete();
                                    }
                                } catch (Exception e4) {
                                    rk4.g(e4, true);
                                }
                                akdVar.r = 0L;
                                akdVar.a.j3.O(true);
                                return;
                            default:
                                cq7 messagesController5 = akdVar.getMessagesController();
                                TL_account.TL_webBrowserSettings tL_webBrowserSettings5 = messagesController5.w5;
                                if (tL_webBrowserSettings5 != null) {
                                    tL_webBrowserSettings5.open_external_browser = true;
                                    tL_webBrowserSettings5.display_close_button = true;
                                    tL_webBrowserSettings5.external_exceptions.clear();
                                    messagesController5.w5.inapp_exceptions.clear();
                                    messagesController5.k5(messagesController5.w5);
                                }
                                messagesController5.getConnectionsManager().sendRequestTyped(new TLMethod_account_deleteWebBrowserSettingsExceptions(), new oc((byte) 0), new il7(messagesController5, (byte) 4));
                                akdVar.a.j3.O(true);
                                return;
                        }
                    }
                });
                alertDialog$Builder3.g(uo6.M0(2131752532, null), null);
                alertDialog$Builder3.c(-1);
                alertDialog$Builder3.o();
            } else if (i4 == 9) {
                vs5[] vs5VarArr = {null};
                e vs5Var = new vs5(null, new gfd(this, vs5VarArr, (byte) 4));
                vs5VarArr[0] = vs5Var;
                presentFragment(vs5Var);
            } else if (i4 == 5) {
                AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                String M04 = uo6.M0(2131742283, null);
                ef efVar4 = alertDialog$Builder4.a;
                efVar4.V = M04;
                efVar4.X = uo6.M0(2131742284, null);
                alertDialog$Builder4.j(uo6.M0(2131751521, null), new we(this) {
                    public final akd b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void y(ef efVar22, int i52) {
                        byte b = r2;
                        akd akdVar = this.b;
                        switch (b) {
                            case 0:
                                a.b.deleteDatabase("webview.db");
                                a.b.deleteDatabase("webviewCache.db");
                                WebStorage.getInstance().deleteAllData();
                                try {
                                    WebView webView = new WebView(akdVar.getParentActivity());
                                    webView.clearCache(true);
                                    webView.clearHistory();
                                    webView.destroy();
                                } catch (Exception unused) {
                                }
                                try {
                                    File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file.exists()) {
                                        akd.k0(file, Boolean.FALSE);
                                    }
                                } catch (Exception e) {
                                    rk4.g(e, true);
                                }
                                try {
                                    File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                    if (file2.exists()) {
                                        akd.k0(file2, null);
                                    }
                                } catch (Exception e2) {
                                    rk4.g(e2, true);
                                }
                                wf4 c = wf4.c();
                                HashMap hashMap = (HashMap) c.d;
                                if (hashMap == null) {
                                    c.b = false;
                                    c.a = true;
                                    c.d = new HashMap();
                                } else {
                                    hashMap.clear();
                                }
                                c.e();
                                akdVar.m0();
                                return;
                            case 1:
                                CookieManager cookieManager = CookieManager.getInstance();
                                cookieManager.removeAllCookies(null);
                                cookieManager.flush();
                                try {
                                    File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file3.exists()) {
                                        akd.k0(file3, Boolean.TRUE);
                                    }
                                } catch (Exception e3) {
                                    rk4.g(e3, true);
                                }
                                akdVar.m0();
                                return;
                            case 2:
                                try {
                                    ohe.c.clear();
                                    ohe.d.clear();
                                    File file4 = new File(mk4.B(4), "webhistory.dat");
                                    if (file4.exists()) {
                                        file4.delete();
                                    }
                                } catch (Exception e4) {
                                    rk4.g(e4, true);
                                }
                                akdVar.r = 0L;
                                akdVar.a.j3.O(true);
                                return;
                            default:
                                cq7 messagesController5 = akdVar.getMessagesController();
                                TL_account.TL_webBrowserSettings tL_webBrowserSettings5 = messagesController5.w5;
                                if (tL_webBrowserSettings5 != null) {
                                    tL_webBrowserSettings5.open_external_browser = true;
                                    tL_webBrowserSettings5.display_close_button = true;
                                    tL_webBrowserSettings5.external_exceptions.clear();
                                    messagesController5.w5.inapp_exceptions.clear();
                                    messagesController5.k5(messagesController5.w5);
                                }
                                messagesController5.getConnectionsManager().sendRequestTyped(new TLMethod_account_deleteWebBrowserSettingsExceptions(), new oc((byte) 0), new il7(messagesController5, (byte) 4));
                                akdVar.a.j3.O(true);
                                return;
                        }
                    }
                });
                alertDialog$Builder4.g(uo6.M0(2131752532, null), null);
                alertDialog$Builder4.c(-1);
                alertDialog$Builder4.o();
            } else if (yrcVar.J(yjd.class)) {
                zjd zjdVar = (zjd) view;
                String str2 = zjdVar.e;
                d76 I = d76.I((ViewGroup) this.fragmentView, null, zjdVar);
                I.s = (short) 40;
                I.b(2131231798, uo6.M0(2131745885, null), new xjd(this, str2, (byte) 0), false);
                I.c0();
            } else {
                int i6 = yrcVar.d;
                if (i6 == 6) {
                    if (getParentActivity() != null) {
                        AtomicReference atomicReference = new AtomicReference();
                        LinearLayout linearLayout = new LinearLayout(getParentActivity());
                        linearLayout.setOrientation(1);
                        ArrayList b = hda.b();
                        int size2 = b.size();
                        CharSequence[] charSequenceArr = new CharSequence[size2];
                        for (int i7 = 0; i7 < size2; i7++) {
                            charSequenceArr[i7] = ((hda) b.get(i7)).a;
                            dj9 dj9Var = new dj9(getParentActivity(), null);
                            dj9Var.setPadding(cn.M(4.0f), 0, cn.M(4.0f), 0);
                            dj9Var.a(d7c.v0(null, d7c.a7, false), d7c.v0(null, d7c.y5, false));
                            CharSequence charSequence = charSequenceArr[i7];
                            if (i7 == xwa.k0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            dj9Var.b(charSequence, z);
                            int i8 = d7c.c6;
                            k3a d0 = d7c.d0(d7c.v0(null, i8, false), 2, -1);
                            b8c M = f8c.M(i8);
                            dj9Var.setBackground(d0);
                            f8c.j(dj9Var, d0, null, M, null);
                            linearLayout.addView(dj9Var);
                            dj9Var.setOnClickListener(new wf(i7, view, atomicReference));
                        }
                        AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(getParentActivity());
                        String M05 = uo6.M0(2131745361, null);
                        ef efVar5 = alertDialog$Builder5.a;
                        efVar5.V = M05;
                        alertDialog$Builder5.n(linearLayout);
                        alertDialog$Builder5.g(uo6.M0(2131752532, null), null);
                        atomicReference.set(efVar5);
                        showDialog(efVar5);
                    }
                } else if (i6 == 15 || i6 == 16) {
                    boolean W22 = getMessagesController().W2();
                    if (getMessagesController().V2(W22)) {
                        el.r0(this, uo6.M0(2131742281, null), uo6.M0(2131742282, null), null);
                        return;
                    }
                    Activity parentActivity = getParentActivity();
                    z6c resourceProvider = getResourceProvider();
                    va vaVar = new va((byte) 12, this, W22);
                    Pattern pattern = el.a;
                    Activity X = cn.X(parentActivity);
                    if (X != null) {
                        view2 = X.getCurrentFocus();
                    } else {
                        view2 = null;
                    }
                    ef[] efVarArr = new ef[1];
                    AlertDialog$Builder alertDialog$Builder6 = new AlertDialog$Builder(0, resourceProvider, parentActivity);
                    if (W22) {
                        i = 2131752811;
                    } else {
                        i = 2131752810;
                    }
                    String M06 = uo6.M0(i, null);
                    ef efVar6 = alertDialog$Builder6.a;
                    efVar6.V = M06;
                    if (W22) {
                        i2 = 2131752813;
                    } else {
                        i2 = 2131752812;
                    }
                    efVar6.X = uo6.M0(i2, null);
                    ?? editTextBoldCursor = new EditTextBoldCursor(parentActivity);
                    editTextBoldCursor.setTextSize(1, 16.0f);
                    int i9 = d7c.d5;
                    f8c.X(editTextBoldCursor, i9, resourceProvider);
                    f8c.D(editTextBoldCursor, d7c.Gi, resourceProvider);
                    editTextBoldCursor.setHint(uo6.M0(2131752814, null));
                    editTextBoldCursor.setInputType(17);
                    editTextBoldCursor.setImeOptions(6);
                    editTextBoldCursor.setSingleLine(true);
                    editTextBoldCursor.setFocusable(true);
                    editTextBoldCursor.setPadding(cn.M(16.0f), cn.M(13.0f), cn.M(16.0f), cn.M(13.0f));
                    editTextBoldCursor.setCursorWidth(1.5f);
                    editTextBoldCursor.B(d7c.k6, resourceProvider);
                    ShapeDrawable Z = d7c.Z(cn.M(22.0f), d7c.q1(0.06f, d7c.u0(i9, resourceProvider)));
                    b8c K = f8c.K(0.06f, i9);
                    editTextBoldCursor.setBackground(Z);
                    f8c.j(editTextBoldCursor, Z, K, null, resourceProvider);
                    xl7 xl7Var = new xl7(editTextBoldCursor, vaVar, efVarArr, view2, (byte) 7);
                    editTextBoldCursor.setOnEditorActionListener(new t6(xl7Var, (byte) 2));
                    LinearLayout linearLayout2 = new LinearLayout(parentActivity);
                    linearLayout2.setOrientation(1);
                    linearLayout2.addView((View) editTextBoldCursor, eff.k(24.0f, 4.0f, 24.0f, 9.0f, -1, -2));
                    alertDialog$Builder6.b();
                    alertDialog$Builder6.n(linearLayout2);
                    efVar6.a = Math.min(cn.M(320.0f), (cn.q.x * 85) / 100);
                    alertDialog$Builder6.j(uo6.M0(2131751277, null), new l0(xl7Var, (byte) 19));
                    alertDialog$Builder6.g(uo6.M0(2131752532, null), new wh((byte) 18));
                    efVarArr[0] = efVar6;
                    efVar6.n0 = false;
                    efVar6.setOnDismissListener(new n1(editTextBoldCursor, (byte) 4));
                    efVarArr[0].setOnShowListener(new zg(editTextBoldCursor, (byte) 1));
                    efVarArr[0].show();
                }
            }
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean j0(yrc yrcVar, View view) {
        return false;
    }

    public final void m0() {
        jtc jtcVar;
        ArrayList a = ohe.a(new p9d(this, (byte) 3));
        if (a != null) {
            this.r = a.size();
            za zaVar = this.a;
            if (zaVar != null && (jtcVar = zaVar.j3) != null && zaVar.K) {
                jtcVar.O(true);
            }
        }
        Utilities.e.b(new z5d(this, (byte) 27));
    }

    @Override
    public final boolean onFragmentCreate() {
        m0();
        getNotificationCenter().b(this, v28.a6);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, v28.a6);
    }

    @Override
    public final void onThemeColorsChanged() {
        boolean z;
        super.onThemeColorsChanged();
        try {
            zk8 zk8Var = this.e;
            if (zk8Var != null) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                int themedColor = getThemedColor(d7c.H6);
                int themedColor2 = getThemedColor(d7c.e7);
                if (themedColor != this.s || themedColor2 != this.w) {
                    this.s = themedColor;
                    this.w = themedColor2;
                    Drawable drawable = zk8Var.a;
                    if (drawable != null) {
                        drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
                    }
                    Drawable drawable2 = zk8Var.b;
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
            rk4.g(e, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
