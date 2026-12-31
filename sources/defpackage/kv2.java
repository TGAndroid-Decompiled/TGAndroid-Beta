package defpackage;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.net.Uri;
import android.os.Looper;
import android.os.Process;
import android.os.StrictMode;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Log;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicMarkableReference;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
public final class kv2 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public kv2(be1 be1Var, Throwable th) {
        this.a = (byte) 7;
        Map map = Collections.EMPTY_MAP;
        this.b = be1Var;
        this.c = th;
    }

    @Override
    public final void run() {
        s8d f;
        String concat;
        rb9 rb9Var;
        float f2;
        long j;
        int i = 0;
        boolean equals = false;
        int i2 = 0;
        switch (this.a) {
            case 0:
                uv2 uv2Var = (uv2) this.b;
                us8 us8Var = (us8) this.c;
                AccountManager accountManager = AccountManager.get(a.b);
                try {
                    Account[] accountsByType = accountManager.getAccountsByType("org.telegram.messenger");
                    uv2Var.a = null;
                    int i3 = 0;
                    while (i3 < accountsByType.length) {
                        Account account = accountsByType[i3];
                        int i4 = i;
                        while (true) {
                            if (i4 >= 4) {
                                break;
                            }
                            if (zhf.h(i4).f() != null) {
                                if (account.name.equals("" + f.id)) {
                                    accountManager.removeAccount(account, null, null);
                                }
                            }
                            i4++;
                        }
                        i3++;
                        i = 0;
                    }
                } catch (Throwable unused) {
                }
                try {
                    Account account2 = new Account("" + uv2Var.getUserConfig().e(), "org.telegram.messenger");
                    uv2Var.a = account2;
                    accountManager.addAccountExplicitly(account2, "", null);
                } catch (Exception unused2) {
                }
                uv2Var.getMessagesStorage().f1(new HashMap(), false, true);
                uv2Var.getMessagesStorage().i1(new ArrayList(), true);
                uv2Var.e0.clear();
                uv2Var.i0.clear();
                uv2Var.j0.clear();
                uv2Var.k0.clear();
                uv2Var.m0.clear();
                uv2Var.l0.clear();
                uv2Var.f0.clear();
                uv2Var.g0.clear();
                uv2Var.h0.clear();
                uv2Var.x.clear();
                uv2Var.n0.clear();
                uv2Var.o0.clear();
                uv2Var.p0.clear();
                uv2Var.getNotificationCenter().k(25, new Object[0]);
                uv2Var.A(0L, false);
                us8Var.run();
                return;
            case 1:
                ((uv2) this.b).a((s8d) this.c);
                return;
            case 2:
                rb9 rb9Var2 = (rb9) this.b;
                Object obj = this.c;
                if (rb9Var2 != null) {
                    rb9Var2.setOnItemClickListener((fb9) obj);
                    return;
                }
                return;
            case 3:
                q32 q32Var = (q32) this.b;
                String str = "";
                String lowerCase = ((String) this.c).trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    pm.h3(new kv2(q32Var, new ArrayList(), (byte) 4));
                    return;
                }
                String N3 = pm.N3(lowerCase);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = q32Var.f;
                int size = arrayList2.size();
                while (i2 < size) {
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    oy2 oy2Var = (oy2) obj2;
                    String str2 = oy2Var.a;
                    if (str2 == null) {
                        str2 = str;
                    }
                    String lowerCase2 = str2.toLowerCase();
                    String lowerCase3 = pm.N3(oy2Var.a).toLowerCase();
                    String str3 = oy2Var.b;
                    if (str3 == null) {
                        str3 = str;
                    }
                    String lowerCase4 = str3.toLowerCase();
                    String lowerCase5 = pm.N3(oy2Var.b).toLowerCase();
                    String str4 = oy2Var.c;
                    if (str4 == null) {
                        str4 = str;
                    }
                    if (TextUtils.isEmpty(str4)) {
                        concat = str;
                    } else {
                        concat = "+".concat(str4);
                    }
                    String str5 = str;
                    if (lowerCase2.startsWith(lowerCase) || lowerCase2.contains(" ".concat(lowerCase)) || lowerCase3.startsWith(N3) || lowerCase3.contains(" ".concat(N3)) || lowerCase4.startsWith(lowerCase) || lowerCase4.contains(" ".concat(lowerCase)) || lowerCase5.startsWith(N3) || lowerCase5.contains(" ".concat(N3)) || str4.startsWith(lowerCase) || concat.startsWith(lowerCase)) {
                        arrayList.add(oy2Var);
                    }
                    str = str5;
                }
                pm.h3(new kv2(q32Var, arrayList, (byte) 4));
                return;
            case 4:
                q32 q32Var2 = (q32) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                sy2 sy2Var = (sy2) q32Var2.n;
                if (sy2Var.f) {
                    q32Var2.e = arrayList3;
                    if (sy2Var.e && (rb9Var = sy2Var.a) != null) {
                        vb9 adapter = rb9Var.getAdapter();
                        q32 q32Var3 = sy2Var.d;
                        if (adapter != q32Var3) {
                            sy2Var.a.setAdapter(q32Var3);
                            sy2Var.a.setFastScrollVisible(false);
                        }
                    }
                    q32Var2.f();
                    return;
                }
                return;
            case 5:
                ((fz2) this.b).b((String) this.c, Boolean.FALSE);
                return;
            case 6:
                xf4 xf4Var = ((fz2) ((be1) this.b).f).d;
                String b = h16.b(1024, (String) this.c);
                synchronized (((AtomicMarkableReference) xf4Var.h)) {
                    String str6 = (String) ((AtomicMarkableReference) xf4Var.h).getReference();
                    if (b == null) {
                        if (str6 == null) {
                            equals = true;
                        }
                    } else {
                        equals = b.equals(str6);
                    }
                    if (!equals) {
                        ((AtomicMarkableReference) xf4Var.h).set(b, true);
                        ((p03) ((f17) xf4Var.c).c).a(new u8f(xf4Var, (byte) 15));
                        return;
                    }
                    return;
                }
            case 7:
                Throwable th = (Throwable) this.c;
                Map map = Collections.EMPTY_MAP;
                fz2 fz2Var = (fz2) ((be1) this.b).f;
                Thread currentThread = Thread.currentThread();
                fz2Var.getClass();
                long currentTimeMillis = System.currentTimeMillis();
                o03 o03Var = fz2Var.n;
                if (o03Var == null || !o03Var.e.get()) {
                    long j2 = currentTimeMillis / 1000;
                    String e = fz2Var.e();
                    if (e == null) {
                        Log.w("FirebaseCrashlytics", "Tried to write a non-fatal exception while no session was open.", null);
                        return;
                    }
                    m64 m64Var = new m64(e, j2, map);
                    xda xdaVar = fz2Var.m;
                    String concat2 = "Persisting non-fatal event for session ".concat(e);
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", concat2, null);
                    }
                    xdaVar.g(th, currentThread, "error", m64Var, false);
                    return;
                }
                return;
            case 8:
                ((sy0) this.b).dismiss();
                j4h.u((Context) this.c, "https://t.me/BotFather?start=deletebot");
                return;
            case 9:
                zv3 zv3Var = (zv3) this.b;
                TreeSet treeSet = (TreeSet) this.c;
                String charSequence = zv3Var.getText().toString();
                String str7 = "bot";
                str7 = (b13.a(charSequence, "bot") || b13.c(charSequence, treeSet) != null) ? "" : "";
                yv3 yv3Var = zv3Var.d;
                yv3Var.setRightText(str7);
                int M = pm.M(15.0f);
                if (TextUtils.isEmpty(str7)) {
                    f2 = 21.0f;
                } else {
                    f2 = 63.0f;
                }
                yv3Var.setPadding(0, M, pm.M(f2), pm.M(15.0f));
                return;
            case 10:
                gg7.w1(((r13) this.b).a).d4((g8d) this.c, false);
                return;
            case 11:
                ((p23) this.b).onResult((c23) this.c);
                return;
            case 12:
                m13 m13Var = (m13) this.c;
                p23 p23Var = ((z13) this.b).f;
                if (p23Var != null) {
                    p23Var.onResult(m13Var);
                    return;
                } else {
                    lv5.f("callback");
                    throw null;
                }
            case 13:
                ((p23) this.b).f((e13) this.c);
                return;
            case 14:
                g23 g23Var = (g23) this.b;
                TLObject tLObject = (TLObject) this.c;
                if (tLObject != null && (tLObject instanceof fsd)) {
                    fsd fsdVar = (fsd) tLObject;
                    g23Var.V1 = fsdVar.url;
                    g23Var.W1 = fsdVar.key;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(g23Var.W1);
                    g23Var.X1 = spannableStringBuilder;
                    ?? obj3 = new Object();
                    obj3.a |= 256;
                    obj3.b = 0;
                    obj3.c = spannableStringBuilder.length();
                    g23Var.X1.setSpan(new rte(obj3, 0), 0, g23Var.X1.length(), 0);
                    g23Var.Y1.O(false);
                    return;
                }
                return;
            case 15:
                ((w23) this.b).e().f((ay4) this.c);
                return;
            case 16:
                ((w23) this.b).e().onResult((ey4) this.c);
                return;
            case 17:
                ((w23) this.b).e().f(((cd9) this.c).a);
                return;
            case 18:
                ((p23) this.b).f(this.c);
                return;
            case 19:
                c23 c23Var = (c23) this.c;
                p23 p23Var2 = ((d33) this.b).f;
                if (p23Var2 != null) {
                    p23Var2.onResult(c23Var);
                    return;
                } else {
                    lv5.f("callback");
                    throw null;
                }
            case 20:
                CredentialProviderPlayServicesImpl.runFallbackClearCredFlow$lambda$27$lambda$26$lambda$25$lambda$24((p23) this.b, (Exception) this.c);
                return;
            case 21:
                CredentialProviderPlayServicesImpl.onClearCredential$lambda$14$lambda$13$lambda$12((p23) this.b, (cd9) this.c);
                return;
            case 22:
                n53 n53Var = (n53) this.b;
                c99 c99Var = (c99) this.c;
                n53Var.l = true;
                n53Var.a.invalidate();
                c99Var.g1 = false;
                c99Var.invalidate();
                n53Var.c(true);
                return;
            case 23:
                u53 u53Var = (u53) this.b;
                ta taVar = (ta) this.c;
                u53Var.getText().delete(u53Var.getText().getSpanStart(taVar), u53Var.getText().getSpanEnd(taVar));
                u53Var.setCursorVisible(true);
                u53Var.setLongClickable(true);
                return;
            case 24:
                y53 y53Var = (y53) this.b;
                Runnable runnable = (Runnable) this.c;
                Process.setThreadPriority(y53Var.c);
                StrictMode.ThreadPolicy threadPolicy = y53Var.d;
                if (threadPolicy != null) {
                    StrictMode.setThreadPolicy(threadPolicy);
                }
                runnable.run();
                return;
            case 25:
                v vVar = (v) this.b;
                bm6 bm6Var = (bm6) this.c;
                w93 w93Var = (w93) vVar.U2;
                Activity parentActivity = w93Var.getParentActivity();
                pt0 pt0Var = w93Var.b;
                int m = bm6Var.m();
                if (bm6Var.m() == 1) {
                    j = ((qub) bm6Var.n(0)).id;
                } else {
                    j = 0;
                }
                j41.x(parentActivity, pt0Var, m, j, ave.u0(ave.oj, vVar.K0), ave.u0(ave.qj, vVar.K0)).j();
                return;
            case 26:
                rb3 rb3Var = (rb3) this.b;
                qq4 qq4Var = (qq4) this.c;
                sb3 sb3Var = rb3Var.d;
                if (sb3Var.I != 0 && !rb3Var.c) {
                    Looper looper = sb3Var.M;
                    looper.getClass();
                    rb3Var.b = sb3Var.c(looper, rb3Var.a, qq4Var, false);
                    sb3Var.y.add(rb3Var);
                    return;
                }
                return;
            case 27:
                mc3 mc3Var = (mc3) this.b;
                Uri uri = (Uri) this.c;
                mc3Var.s = false;
                if (mc3Var.a.equals(mc3Var.y.L) || mc3Var.x) {
                    mc3Var.b(uri);
                    return;
                }
                return;
            case 28:
                e eVar = (e) this.c;
                ee3 ee3Var = (ee3) ((ce3) this.b).c;
                ee3Var.a();
                ee3Var.c();
                int v0 = ave.v0(null, ave.k6, false);
                a79 a79Var = ee3Var.d;
                a79Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
                boolean j1 = ave.j1();
                rre rreVar = ee3Var.e;
                if (j1) {
                    rreVar.p(rf6.M0(2131744989, null), a79Var, true);
                    rreVar.y += 2;
                } else {
                    rreVar.p(rf6.M0(2131744990, null), a79Var, true);
                    rreVar.y += 2;
                }
                ave.M1(eVar);
                return;
            default:
                ((gf3) this.b).h.k(((ff3) this.c).b.F);
                return;
        }
    }

    public kv2(v vVar, bm6 bm6Var, int i) {
        this.a = (byte) 25;
        this.b = vVar;
        this.c = bm6Var;
    }

    public kv2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
