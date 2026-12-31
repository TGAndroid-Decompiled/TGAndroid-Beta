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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class n6g extends mgf implements ss7 {
    public sa8 e;
    public final hu f;
    public long h;
    public long n;
    public long r;
    public int s;
    public int w;

    public n6g(hu huVar) {
        this.f = huVar;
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
        Drawable e = c50.e(context, 2131232591);
        int themedColor = getThemedColor(ave.H6);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        mutate.setColorFilter(new PorterDuffColorFilter(themedColor, mode));
        e.setColorFilter(new PorterDuffColorFilter(getThemedColor(ave.e7), mode));
        sa8 sa8Var = new sa8(mutate, e, (byte) 4);
        sa8Var.y = pm.M(2.0f);
        this.e = sa8Var;
        this.fragmentView = super.createView(context);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        za zaVar;
        if (i == ws7.a6 && (zaVar = this.a) != null) {
            zaVar.j3.O(true);
        }
    }

    @Override
    public final void e0(ArrayList arrayList, kgf kgfVar) {
        String str;
        ArrayList<scd> arrayList2;
        ArrayList<scd> arrayList3;
        boolean U2 = getMessagesController().U2();
        arrayList.size();
        String M0 = rf6.M0(2131752800, null);
        aff affVar = new aff(9);
        affVar.d = 1;
        affVar.m = M0;
        affVar.N(U2);
        arrayList.add(affVar);
        arrayList.add(aff.E(rf6.M0(2131752799, null)));
        int i = 0;
        if (!U2) {
            getMessagesController().W2();
            aff i2 = aff.i(17, rf6.M0(2131742243, null));
            i2.N(getMessagesController().W2());
            arrayList.add(i2);
            arrayList.add(aff.E(rf6.M0(2131742242, null)));
            arrayList.add(aff.v(rf6.M0(2131752808, null)));
            arrayList.size();
            sa8 sa8Var = this.e;
            String M02 = rf6.M0(2131752792, null);
            aff affVar2 = new aff(3);
            affVar2.d = 16;
            affVar2.H = sa8Var;
            affVar2.m = M02;
            affVar2.r = true;
            arrayList.add(affVar2);
            rfd rfdVar = getMessagesController().w5;
            if (rfdVar == null) {
                arrayList3 = new ArrayList<>();
            } else {
                arrayList3 = rfdVar.inapp_exceptions;
            }
            int size = arrayList3.size();
            while (i < size) {
                scd scdVar = arrayList3.get(i);
                i++;
                scd scdVar2 = scdVar;
                String str2 = scdVar2.domain;
                String str3 = scdVar2.title;
                long j = scdVar2.favicon;
                int i3 = l6g.b;
                aff M = aff.M(l6g.class);
                M.m = str2;
                M.o = str3;
                M.C = j;
                arrayList.add(M);
            }
            arrayList.add(aff.E(rf6.M0(2131752809, null)));
            if (!arrayList3.isEmpty()) {
                arrayList.size();
                aff e = aff.e(5, rf6.M0(2131752791, null));
                e.s = true;
                arrayList.add(e);
                arrayList.add(aff.E(null));
                return;
            }
            return;
        }
        arrayList.size();
        String M03 = rf6.M0(2131752805, null);
        long j2 = this.n;
        String str4 = "";
        if (j2 <= 0) {
            str = "";
        } else {
            str = pm.j0(j2, false, false);
        }
        arrayList.add(aff.d(3, 2131231789, M03, str));
        arrayList.size();
        String M04 = rf6.M0(2131752807, null);
        long j3 = this.h;
        if (j3 > 0) {
            str4 = pm.j0(j3, false, false);
        }
        arrayList.add(aff.d(2, 2131231788, M04, str4));
        arrayList.add(aff.E(rf6.M0(2131752803, null)));
        if (this.r > 0) {
            arrayList.size();
            arrayList.add(aff.c(9, 2131231790, rf6.M0(2131752793, null)));
            arrayList.size();
            arrayList.add(aff.d(7, 2131231788, rf6.M0(2131752798, null), rf6.H(',', "BrowserSettingsHistoryPages", (int) this.r)));
            arrayList.add(aff.E(null));
        }
        arrayList.add(aff.v(rf6.M0(2131752789, null)));
        arrayList.size();
        sa8 sa8Var2 = this.e;
        String M05 = rf6.M0(2131752792, null);
        aff affVar3 = new aff(3);
        affVar3.d = 15;
        affVar3.H = sa8Var2;
        affVar3.m = M05;
        affVar3.r = true;
        arrayList.add(affVar3);
        rfd rfdVar2 = getMessagesController().w5;
        if (rfdVar2 == null) {
            arrayList2 = new ArrayList<>();
        } else {
            arrayList2 = rfdVar2.external_exceptions;
        }
        int size2 = arrayList2.size();
        int i4 = 0;
        while (i4 < size2) {
            scd scdVar3 = arrayList2.get(i4);
            i4++;
            scd scdVar4 = scdVar3;
            String str5 = scdVar4.domain;
            String str6 = scdVar4.title;
            long j4 = scdVar4.favicon;
            int i5 = l6g.b;
            aff M2 = aff.M(l6g.class);
            M2.m = str5;
            M2.o = str6;
            M2.C = j4;
            arrayList.add(M2);
        }
        arrayList.add(aff.E(rf6.M0(2131752790, null)));
        if (!arrayList2.isEmpty()) {
            arrayList.size();
            aff e2 = aff.e(5, rf6.M0(2131752791, null));
            e2.s = true;
            arrayList.add(e2);
            arrayList.add(aff.E(null));
        }
        arrayList.size();
        arrayList.add(aff.d(6, 2131232369, rf6.M0(2131745328, null), c0a.a().a));
        arrayList.add(aff.E(rf6.M0(2131752785, null)));
        boolean z = n21.a;
    }

    @Override
    public final CharSequence f0() {
        return rf6.M0(2131752784, null);
    }

    @Override
    public final rb9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final void i0(aff affVar, View view) {
        View view2;
        int i;
        int i2;
        boolean z;
        int i3;
        int i4 = affVar.d;
        if (i4 == 12) {
            oia.K();
            ((vre) view).setChecked(oia.q0);
        } else if (i4 == 13) {
            oia.r0 = !oia.r0;
            SharedPreferences.Editor edit = gg7.g1().edit();
            edit.putBoolean("onlyLocalInstantView", oia.r0);
            edit.apply();
            ((vre) view).setChecked(oia.r0);
        } else if (i4 == 17) {
            boolean z2 = !getMessagesController().W2();
            gg7 messagesController = getMessagesController();
            rfd rfdVar = messagesController.w5;
            if (rfdVar != null) {
                messagesController.O5(rfdVar.open_external_browser, z2);
            }
            ((vre) view).setChecked(z2);
            this.a.j3.O(true);
        } else if (i4 == 1) {
            gg7 messagesController2 = getMessagesController();
            rfd rfdVar2 = messagesController2.w5;
            if (rfdVar2 != null) {
                messagesController2.O5(!rfdVar2.open_external_browser, rfdVar2.display_close_button);
            }
            boolean U2 = getMessagesController().U2();
            vre vreVar = (vre) view;
            vreVar.setChecked(U2);
            if (U2) {
                i3 = ave.Z5;
            } else {
                i3 = ave.Y5;
            }
            vreVar.b(ave.v0(null, i3, false), U2);
            this.a.j3.O(true);
        } else if (i4 == 10) {
            gg7 messagesController3 = getMessagesController();
            rfd rfdVar3 = messagesController3.w5;
            if (rfdVar3 != null) {
                messagesController3.O5(rfdVar3.open_external_browser, true);
            }
            this.a.j3.O(true);
        } else if (i4 == 11) {
            gg7 messagesController4 = getMessagesController();
            rfd rfdVar4 = messagesController4.w5;
            if (rfdVar4 != null) {
                messagesController4.O5(rfdVar4.open_external_browser, false);
            }
            this.a.j3.O(true);
        } else {
            String str = "";
            if (i4 == 2) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                String M0 = rf6.M0(2131752807, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M0;
                if (this.h != 0) {
                    str = c50.k(new StringBuilder(" ("), pm.j0(this.h, false, false), ")");
                }
                bfVar.X = rf6.a0(null, null, 2131752806, str);
                alertDialog$Builder.j(rf6.M0(2131752024, null), new te(this) {
                    public final n6g b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void q(bf bfVar2, int i5) {
                        byte b = r2;
                        n6g n6gVar = this.b;
                        switch (b) {
                            case 0:
                                a.b.deleteDatabase("webview.db");
                                a.b.deleteDatabase("webviewCache.db");
                                WebStorage.getInstance().deleteAllData();
                                try {
                                    WebView webView = new WebView(n6gVar.getParentActivity());
                                    webView.clearCache(true);
                                    webView.clearHistory();
                                    webView.destroy();
                                } catch (Exception unused) {
                                }
                                try {
                                    File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file.exists()) {
                                        n6g.k0(file, Boolean.FALSE);
                                    }
                                } catch (Exception e) {
                                    qe4.g(e, true);
                                }
                                try {
                                    File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                    if (file2.exists()) {
                                        n6g.k0(file2, null);
                                    }
                                } catch (Exception e2) {
                                    qe4.g(e2, true);
                                }
                                ba4 c = ba4.c();
                                HashMap hashMap = (HashMap) c.d;
                                if (hashMap == null) {
                                    c.b = false;
                                    c.a = true;
                                    c.d = new HashMap();
                                } else {
                                    hashMap.clear();
                                }
                                c.e();
                                n6gVar.m0();
                                return;
                            case 1:
                                CookieManager cookieManager = CookieManager.getInstance();
                                cookieManager.removeAllCookies(null);
                                cookieManager.flush();
                                try {
                                    File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file3.exists()) {
                                        n6g.k0(file3, Boolean.TRUE);
                                    }
                                } catch (Exception e3) {
                                    qe4.g(e3, true);
                                }
                                n6gVar.m0();
                                return;
                            case 2:
                                try {
                                    p4h.c.clear();
                                    p4h.d.clear();
                                    File file4 = new File(le4.B(4), "webhistory.dat");
                                    if (file4.exists()) {
                                        file4.delete();
                                    }
                                } catch (Exception e4) {
                                    qe4.g(e4, true);
                                }
                                n6gVar.r = 0L;
                                n6gVar.a.j3.O(true);
                                return;
                            default:
                                gg7 messagesController5 = n6gVar.getMessagesController();
                                rfd rfdVar5 = messagesController5.w5;
                                if (rfdVar5 != null) {
                                    rfdVar5.open_external_browser = true;
                                    rfdVar5.display_close_button = true;
                                    rfdVar5.external_exceptions.clear();
                                    messagesController5.w5.inapp_exceptions.clear();
                                    messagesController5.j5(messagesController5.w5);
                                }
                                messagesController5.getConnectionsManager().sendRequestTyped(new ewd((byte) 0), new mc((byte) 0), new mb7(messagesController5, (byte) 4));
                                n6gVar.a.j3.O(true);
                                return;
                        }
                    }
                });
                alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
            } else if (i4 == 3) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                String M02 = rf6.M0(2131752805, null);
                bf bfVar2 = alertDialog$Builder2.a;
                bfVar2.V = M02;
                if (this.n != 0) {
                    str = c50.k(new StringBuilder(" ("), pm.j0(this.n, false, false), ")");
                }
                bfVar2.X = rf6.a0(null, null, 2131752804, str);
                alertDialog$Builder2.j(rf6.M0(2131752024, null), new te(this) {
                    public final n6g b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void q(bf bfVar22, int i5) {
                        byte b = r2;
                        n6g n6gVar = this.b;
                        switch (b) {
                            case 0:
                                a.b.deleteDatabase("webview.db");
                                a.b.deleteDatabase("webviewCache.db");
                                WebStorage.getInstance().deleteAllData();
                                try {
                                    WebView webView = new WebView(n6gVar.getParentActivity());
                                    webView.clearCache(true);
                                    webView.clearHistory();
                                    webView.destroy();
                                } catch (Exception unused) {
                                }
                                try {
                                    File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file.exists()) {
                                        n6g.k0(file, Boolean.FALSE);
                                    }
                                } catch (Exception e) {
                                    qe4.g(e, true);
                                }
                                try {
                                    File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                    if (file2.exists()) {
                                        n6g.k0(file2, null);
                                    }
                                } catch (Exception e2) {
                                    qe4.g(e2, true);
                                }
                                ba4 c = ba4.c();
                                HashMap hashMap = (HashMap) c.d;
                                if (hashMap == null) {
                                    c.b = false;
                                    c.a = true;
                                    c.d = new HashMap();
                                } else {
                                    hashMap.clear();
                                }
                                c.e();
                                n6gVar.m0();
                                return;
                            case 1:
                                CookieManager cookieManager = CookieManager.getInstance();
                                cookieManager.removeAllCookies(null);
                                cookieManager.flush();
                                try {
                                    File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file3.exists()) {
                                        n6g.k0(file3, Boolean.TRUE);
                                    }
                                } catch (Exception e3) {
                                    qe4.g(e3, true);
                                }
                                n6gVar.m0();
                                return;
                            case 2:
                                try {
                                    p4h.c.clear();
                                    p4h.d.clear();
                                    File file4 = new File(le4.B(4), "webhistory.dat");
                                    if (file4.exists()) {
                                        file4.delete();
                                    }
                                } catch (Exception e4) {
                                    qe4.g(e4, true);
                                }
                                n6gVar.r = 0L;
                                n6gVar.a.j3.O(true);
                                return;
                            default:
                                gg7 messagesController5 = n6gVar.getMessagesController();
                                rfd rfdVar5 = messagesController5.w5;
                                if (rfdVar5 != null) {
                                    rfdVar5.open_external_browser = true;
                                    rfdVar5.display_close_button = true;
                                    rfdVar5.external_exceptions.clear();
                                    messagesController5.w5.inapp_exceptions.clear();
                                    messagesController5.j5(messagesController5.w5);
                                }
                                messagesController5.getConnectionsManager().sendRequestTyped(new ewd((byte) 0), new mc((byte) 0), new mb7(messagesController5, (byte) 4));
                                n6gVar.a.j3.O(true);
                                return;
                        }
                    }
                });
                alertDialog$Builder2.g(rf6.M0(2131752532, null), null);
                alertDialog$Builder2.c(-1);
                alertDialog$Builder2.o();
            } else if (i4 == 7) {
                ArrayList a = p4h.a(null);
                int size = a.size();
                long j = Long.MAX_VALUE;
                int i5 = 0;
                while (i5 < size) {
                    Object obj = a.get(i5);
                    i5++;
                    j = Math.min(j, ((u11) obj).b);
                }
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                String M03 = rf6.M0(2131752798, null);
                bf bfVar3 = alertDialog$Builder3.a;
                bfVar3.V = M03;
                bfVar3.X = rf6.a0(null, null, 2131752797, rf6.u(j / 1000, false));
                alertDialog$Builder3.j(rf6.M0(2131752024, null), new te(this) {
                    public final n6g b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void q(bf bfVar22, int i52) {
                        byte b = r2;
                        n6g n6gVar = this.b;
                        switch (b) {
                            case 0:
                                a.b.deleteDatabase("webview.db");
                                a.b.deleteDatabase("webviewCache.db");
                                WebStorage.getInstance().deleteAllData();
                                try {
                                    WebView webView = new WebView(n6gVar.getParentActivity());
                                    webView.clearCache(true);
                                    webView.clearHistory();
                                    webView.destroy();
                                } catch (Exception unused) {
                                }
                                try {
                                    File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file.exists()) {
                                        n6g.k0(file, Boolean.FALSE);
                                    }
                                } catch (Exception e) {
                                    qe4.g(e, true);
                                }
                                try {
                                    File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                    if (file2.exists()) {
                                        n6g.k0(file2, null);
                                    }
                                } catch (Exception e2) {
                                    qe4.g(e2, true);
                                }
                                ba4 c = ba4.c();
                                HashMap hashMap = (HashMap) c.d;
                                if (hashMap == null) {
                                    c.b = false;
                                    c.a = true;
                                    c.d = new HashMap();
                                } else {
                                    hashMap.clear();
                                }
                                c.e();
                                n6gVar.m0();
                                return;
                            case 1:
                                CookieManager cookieManager = CookieManager.getInstance();
                                cookieManager.removeAllCookies(null);
                                cookieManager.flush();
                                try {
                                    File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file3.exists()) {
                                        n6g.k0(file3, Boolean.TRUE);
                                    }
                                } catch (Exception e3) {
                                    qe4.g(e3, true);
                                }
                                n6gVar.m0();
                                return;
                            case 2:
                                try {
                                    p4h.c.clear();
                                    p4h.d.clear();
                                    File file4 = new File(le4.B(4), "webhistory.dat");
                                    if (file4.exists()) {
                                        file4.delete();
                                    }
                                } catch (Exception e4) {
                                    qe4.g(e4, true);
                                }
                                n6gVar.r = 0L;
                                n6gVar.a.j3.O(true);
                                return;
                            default:
                                gg7 messagesController5 = n6gVar.getMessagesController();
                                rfd rfdVar5 = messagesController5.w5;
                                if (rfdVar5 != null) {
                                    rfdVar5.open_external_browser = true;
                                    rfdVar5.display_close_button = true;
                                    rfdVar5.external_exceptions.clear();
                                    messagesController5.w5.inapp_exceptions.clear();
                                    messagesController5.j5(messagesController5.w5);
                                }
                                messagesController5.getConnectionsManager().sendRequestTyped(new ewd((byte) 0), new mc((byte) 0), new mb7(messagesController5, (byte) 4));
                                n6gVar.a.j3.O(true);
                                return;
                        }
                    }
                });
                alertDialog$Builder3.g(rf6.M0(2131752532, null), null);
                alertDialog$Builder3.c(-1);
                alertDialog$Builder3.o();
            } else if (i4 == 9) {
                zj5[] zj5VarArr = {null};
                e zj5Var = new zj5(null, new b2g(this, zj5VarArr, (byte) 4));
                zj5VarArr[0] = zj5Var;
                presentFragment(zj5Var);
            } else if (i4 == 5) {
                AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                String M04 = rf6.M0(2131742246, null);
                bf bfVar4 = alertDialog$Builder4.a;
                bfVar4.V = M04;
                bfVar4.X = rf6.M0(2131742247, null);
                alertDialog$Builder4.j(rf6.M0(2131751521, null), new te(this) {
                    public final n6g b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void q(bf bfVar22, int i52) {
                        byte b = r2;
                        n6g n6gVar = this.b;
                        switch (b) {
                            case 0:
                                a.b.deleteDatabase("webview.db");
                                a.b.deleteDatabase("webviewCache.db");
                                WebStorage.getInstance().deleteAllData();
                                try {
                                    WebView webView = new WebView(n6gVar.getParentActivity());
                                    webView.clearCache(true);
                                    webView.clearHistory();
                                    webView.destroy();
                                } catch (Exception unused) {
                                }
                                try {
                                    File file = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file.exists()) {
                                        n6g.k0(file, Boolean.FALSE);
                                    }
                                } catch (Exception e) {
                                    qe4.g(e, true);
                                }
                                try {
                                    File file2 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                                    if (file2.exists()) {
                                        n6g.k0(file2, null);
                                    }
                                } catch (Exception e2) {
                                    qe4.g(e2, true);
                                }
                                ba4 c = ba4.c();
                                HashMap hashMap = (HashMap) c.d;
                                if (hashMap == null) {
                                    c.b = false;
                                    c.a = true;
                                    c.d = new HashMap();
                                } else {
                                    hashMap.clear();
                                }
                                c.e();
                                n6gVar.m0();
                                return;
                            case 1:
                                CookieManager cookieManager = CookieManager.getInstance();
                                cookieManager.removeAllCookies(null);
                                cookieManager.flush();
                                try {
                                    File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                                    if (file3.exists()) {
                                        n6g.k0(file3, Boolean.TRUE);
                                    }
                                } catch (Exception e3) {
                                    qe4.g(e3, true);
                                }
                                n6gVar.m0();
                                return;
                            case 2:
                                try {
                                    p4h.c.clear();
                                    p4h.d.clear();
                                    File file4 = new File(le4.B(4), "webhistory.dat");
                                    if (file4.exists()) {
                                        file4.delete();
                                    }
                                } catch (Exception e4) {
                                    qe4.g(e4, true);
                                }
                                n6gVar.r = 0L;
                                n6gVar.a.j3.O(true);
                                return;
                            default:
                                gg7 messagesController5 = n6gVar.getMessagesController();
                                rfd rfdVar5 = messagesController5.w5;
                                if (rfdVar5 != null) {
                                    rfdVar5.open_external_browser = true;
                                    rfdVar5.display_close_button = true;
                                    rfdVar5.external_exceptions.clear();
                                    messagesController5.w5.inapp_exceptions.clear();
                                    messagesController5.j5(messagesController5.w5);
                                }
                                messagesController5.getConnectionsManager().sendRequestTyped(new ewd((byte) 0), new mc((byte) 0), new mb7(messagesController5, (byte) 4));
                                n6gVar.a.j3.O(true);
                                return;
                        }
                    }
                });
                alertDialog$Builder4.g(rf6.M0(2131752532, null), null);
                alertDialog$Builder4.c(-1);
                alertDialog$Builder4.o();
            } else if (affVar.J(l6g.class)) {
                m6g m6gVar = (m6g) view;
                String str2 = m6gVar.e;
                wx5 I = wx5.I((ViewGroup) this.fragmentView, null, m6gVar);
                I.s = (short) 40;
                I.b(2131231798, rf6.M0(2131745852, null), new d5g(this, str2, (byte) 6), false);
                I.c0();
            } else {
                int i6 = affVar.d;
                if (i6 == 6) {
                    if (getParentActivity() != null) {
                        AtomicReference atomicReference = new AtomicReference();
                        LinearLayout linearLayout = new LinearLayout(getParentActivity());
                        linearLayout.setOrientation(1);
                        ArrayList b = c0a.b();
                        int size2 = b.size();
                        CharSequence[] charSequenceArr = new CharSequence[size2];
                        for (int i7 = 0; i7 < size2; i7++) {
                            charSequenceArr[i7] = ((c0a) b.get(i7)).a;
                            i79 i79Var = new i79(getParentActivity(), null);
                            i79Var.setPadding(pm.M(4.0f), 0, pm.M(4.0f), 0);
                            i79Var.a(ave.v0(null, ave.a7, false), ave.v0(null, ave.y5, false));
                            CharSequence charSequence = charSequenceArr[i7];
                            if (i7 == oia.k0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            i79Var.b(charSequence, z);
                            int i8 = ave.c6;
                            rq9 d0 = ave.d0(ave.v0(null, i8, false), 2, -1);
                            xve M = bwe.M(i8);
                            i79Var.setBackground(d0);
                            bwe.j(i79Var, d0, null, M, null);
                            linearLayout.addView(i79Var);
                            i79Var.setOnClickListener(new ag(i7, view, atomicReference));
                        }
                        AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(getParentActivity());
                        String M05 = rf6.M0(2131745328, null);
                        bf bfVar5 = alertDialog$Builder5.a;
                        bfVar5.V = M05;
                        alertDialog$Builder5.n(linearLayout);
                        alertDialog$Builder5.g(rf6.M0(2131752532, null), null);
                        atomicReference.set(bfVar5);
                        showDialog(bfVar5);
                    }
                } else if (i6 == 15 || i6 == 16) {
                    boolean U22 = getMessagesController().U2();
                    if (getMessagesController().T2(U22)) {
                        sk.r0(this, rf6.M0(2131742244, null), rf6.M0(2131742245, null), null);
                        return;
                    }
                    Activity parentActivity = getParentActivity();
                    wue resourceProvider = getResourceProvider();
                    va vaVar = new va(this, U22, (byte) 12);
                    Pattern pattern = sk.a;
                    Activity X = pm.X(parentActivity);
                    if (X != null) {
                        view2 = X.getCurrentFocus();
                    } else {
                        view2 = null;
                    }
                    bf[] bfVarArr = new bf[1];
                    AlertDialog$Builder alertDialog$Builder6 = new AlertDialog$Builder(0, resourceProvider, parentActivity);
                    if (U22) {
                        i = 2131752811;
                    } else {
                        i = 2131752810;
                    }
                    String M06 = rf6.M0(i, null);
                    bf bfVar6 = alertDialog$Builder6.a;
                    bfVar6.V = M06;
                    if (U22) {
                        i2 = 2131752813;
                    } else {
                        i2 = 2131752812;
                    }
                    bfVar6.X = rf6.M0(i2, null);
                    ?? editTextBoldCursor = new EditTextBoldCursor(parentActivity);
                    editTextBoldCursor.setTextSize(1, 16.0f);
                    int i9 = ave.d5;
                    bwe.X(editTextBoldCursor, i9, resourceProvider);
                    bwe.D(editTextBoldCursor, ave.Gi, resourceProvider);
                    editTextBoldCursor.setHint(rf6.M0(2131752814, null));
                    editTextBoldCursor.setInputType(17);
                    editTextBoldCursor.setImeOptions(6);
                    editTextBoldCursor.setSingleLine(true);
                    editTextBoldCursor.setFocusable(true);
                    editTextBoldCursor.setPadding(pm.M(16.0f), pm.M(13.0f), pm.M(16.0f), pm.M(13.0f));
                    editTextBoldCursor.setCursorWidth(1.5f);
                    editTextBoldCursor.B(ave.k6, resourceProvider);
                    ShapeDrawable Z = ave.Z(pm.M(22.0f), ave.q1(0.06f, ave.u0(i9, resourceProvider)));
                    xve K = bwe.K(0.06f, i9);
                    editTextBoldCursor.setBackground(Z);
                    bwe.j(editTextBoldCursor, Z, K, null, resourceProvider);
                    ic7 ic7Var = new ic7(editTextBoldCursor, vaVar, bfVarArr, view2, (byte) 7);
                    editTextBoldCursor.setOnEditorActionListener(new u6(ic7Var, (byte) 2));
                    LinearLayout linearLayout2 = new LinearLayout(parentActivity);
                    linearLayout2.setOrientation(1);
                    linearLayout2.addView((View) editTextBoldCursor, g2i.k(24.0f, 4.0f, 24.0f, 9.0f, -1, -2));
                    alertDialog$Builder6.b();
                    alertDialog$Builder6.n(linearLayout2);
                    bfVar6.a = Math.min(pm.M(320.0f), (pm.q.x * 85) / 100);
                    alertDialog$Builder6.j(rf6.M0(2131751277, null), new l0(ic7Var, (byte) 19));
                    alertDialog$Builder6.g(rf6.M0(2131752532, null), new uh((byte) 18));
                    bfVarArr[0] = bfVar6;
                    bfVar6.n0 = false;
                    bfVar6.setOnDismissListener(new n1(editTextBoldCursor, (byte) 4));
                    bfVarArr[0].setOnShowListener(new wg(editTextBoldCursor, (byte) 1));
                    bfVarArr[0].show();
                }
            }
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean j0(aff affVar, View view) {
        return false;
    }

    public final void m0() {
        kgf kgfVar;
        ArrayList a = p4h.a(new qwf(this, (byte) 3));
        if (a != null) {
            this.r = a.size();
            za zaVar = this.a;
            if (zaVar != null && (kgfVar = zaVar.j3) != null && zaVar.K) {
                kgfVar.O(true);
            }
        }
        Utilities.e.b(new b5g(this, (byte) 3));
    }

    @Override
    public final boolean onFragmentCreate() {
        m0();
        getNotificationCenter().b(this, ws7.a6);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, ws7.a6);
    }

    @Override
    public final void onThemeColorsChanged() {
        boolean z;
        super.onThemeColorsChanged();
        try {
            sa8 sa8Var = this.e;
            if (sa8Var != null) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                int themedColor = getThemedColor(ave.H6);
                int themedColor2 = getThemedColor(ave.e7);
                if (themedColor != this.s || themedColor2 != this.w) {
                    this.s = themedColor;
                    this.w = themedColor2;
                    Drawable drawable = sa8Var.a;
                    if (drawable != null) {
                        drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
                    }
                    Drawable drawable2 = sa8Var.b;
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
            qe4.g(e, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
