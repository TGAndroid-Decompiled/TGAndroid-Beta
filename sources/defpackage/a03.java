package defpackage;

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
import android.util.SparseArray;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicMarkableReference;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.e;
public final class a03 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public a03(eg1 eg1Var, Throwable th) {
        this.a = (byte) 7;
        Map map = Collections.EMPTY_MAP;
        this.b = eg1Var;
        this.c = th;
    }

    @Override
    public final void run() {
        String concat;
        String str;
        uo9 uo9Var;
        float f;
        long j;
        int i = 0;
        boolean equals = false;
        switch (this.a) {
            case 0:
                ((j03) this.b).a((TLRPC.User) this.c);
                return;
            case 1:
                j03 j03Var = (j03) this.b;
                SparseArray sparseArray = (SparseArray) this.c;
                if (!j03Var.s) {
                    j03Var.s = true;
                    HashMap hashMap = new HashMap();
                    HashMap H = j03Var.H();
                    HashMap hashMap2 = new HashMap();
                    for (Map.Entry entry : H.entrySet()) {
                        g03 g03Var = (g03) entry.getValue();
                        for (int i2 = 0; i2 < g03Var.g.size(); i2++) {
                            hashMap2.put((String) g03Var.g.get(i2), g03Var.b);
                        }
                    }
                    for (int i3 = 0; i3 < sparseArray.size(); i3++) {
                        g03 g03Var2 = (g03) sparseArray.valueAt(i3);
                        int i4 = 0;
                        while (true) {
                            if (i4 >= g03Var2.g.size()) {
                                break;
                            }
                            String str2 = (String) hashMap2.get((String) g03Var2.g.get(i4));
                            if (str2 != null) {
                                g03Var2.b = str2;
                                hashMap.put(str2, g03Var2);
                            } else {
                                i4++;
                            }
                        }
                    }
                    if (g41.a) {
                        tk4.b("migrated contacts " + hashMap.size() + " of " + sparseArray.size());
                    }
                    j03Var.getMessagesStorage().d1(hashMap, true, false);
                    return;
                }
                return;
            case 2:
                uo9 uo9Var2 = (uo9) this.b;
                Object obj = this.c;
                if (uo9Var2 != null) {
                    uo9Var2.setOnItemClickListener((io9) obj);
                    return;
                }
                return;
            case 3:
                y62 y62Var = (y62) this.b;
                String str3 = "";
                String lowerCase = ((String) this.c).trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    cn.g3(new a03(y62Var, new ArrayList(), (byte) 4));
                    return;
                }
                String M3 = cn.M3(lowerCase);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = y62Var.f;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    e33 e33Var = (e33) obj2;
                    String str4 = e33Var.a;
                    if (str4 == null) {
                        str4 = str3;
                    }
                    String lowerCase2 = str4.toLowerCase();
                    String lowerCase3 = cn.M3(e33Var.a).toLowerCase();
                    String str5 = e33Var.b;
                    if (str5 == null) {
                        str5 = str3;
                    }
                    String lowerCase4 = str5.toLowerCase();
                    String lowerCase5 = cn.M3(e33Var.b).toLowerCase();
                    String str6 = e33Var.c;
                    if (str6 == null) {
                        str6 = str3;
                    }
                    if (TextUtils.isEmpty(str6)) {
                        concat = str3;
                    } else {
                        concat = "+".concat(str6);
                    }
                    if (!lowerCase2.startsWith(lowerCase)) {
                        str = str3;
                        if (!lowerCase2.contains(" ".concat(lowerCase)) && !lowerCase3.startsWith(M3) && !lowerCase3.contains(" ".concat(M3)) && !lowerCase4.startsWith(lowerCase) && !lowerCase4.contains(" ".concat(lowerCase)) && !lowerCase5.startsWith(M3) && !lowerCase5.contains(" ".concat(M3)) && !str6.startsWith(lowerCase) && !concat.startsWith(lowerCase)) {
                            str3 = str;
                        }
                    } else {
                        str = str3;
                    }
                    arrayList.add(e33Var);
                    str3 = str;
                }
                cn.g3(new a03(y62Var, arrayList, (byte) 4));
                return;
            case 4:
                y62 y62Var2 = (y62) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                i33 i33Var = (i33) y62Var2.n;
                if (i33Var.f) {
                    y62Var2.e = arrayList3;
                    if (i33Var.e && (uo9Var = i33Var.a) != null) {
                        zo9 adapter = uo9Var.getAdapter();
                        y62 y62Var3 = i33Var.d;
                        if (adapter != y62Var3) {
                            i33Var.a.setAdapter(y62Var3);
                            i33Var.a.setFastScrollVisible(false);
                        }
                    }
                    y62Var2.f();
                    return;
                }
                return;
            case 5:
                ((v33) this.b).b((String) this.c, Boolean.FALSE);
                return;
            case 6:
                am4 am4Var = ((v33) ((eg1) this.b).f).d;
                String b = wa6.b(1024, (String) this.c);
                synchronized (((AtomicMarkableReference) am4Var.h)) {
                    String str7 = (String) ((AtomicMarkableReference) am4Var.h).getReference();
                    if (b == null) {
                        if (str7 == null) {
                            equals = true;
                        }
                    } else {
                        equals = b.equals(str7);
                    }
                    if (!equals) {
                        ((AtomicMarkableReference) am4Var.h).set(b, true);
                        ((g53) ((bb7) am4Var.c).c).a(new bpc(am4Var, (byte) 9));
                        return;
                    }
                    return;
                }
            case 7:
                Throwable th = (Throwable) this.c;
                Map map = Collections.EMPTY_MAP;
                v33 v33Var = (v33) ((eg1) this.b).f;
                Thread currentThread = Thread.currentThread();
                v33Var.getClass();
                long currentTimeMillis = System.currentTimeMillis();
                f53 f53Var = v33Var.n;
                if (f53Var == null || !f53Var.e.get()) {
                    long j2 = currentTimeMillis / 1000;
                    String e = v33Var.e();
                    if (e == null) {
                        Log.w("FirebaseCrashlytics", "Tried to write a non-fatal exception while no session was open.", null);
                        return;
                    }
                    ic4 ic4Var = new ic4(e, j2, map);
                    bta btaVar = v33Var.m;
                    String concat2 = "Persisting non-fatal event for session ".concat(e);
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", concat2, null);
                    }
                    btaVar.g(th, currentThread, "error", ic4Var, false);
                    return;
                }
                return;
            case 8:
                ((i01) this.b).dismiss();
                m31.u((Context) this.c, "https://t.me/BotFather?start=deletebot");
                return;
            case 9:
                v04 v04Var = (v04) this.b;
                TreeSet treeSet = (TreeSet) this.c;
                String charSequence = v04Var.getText().toString();
                String str8 = "bot";
                str8 = (s53.a(charSequence, "bot") || s53.c(charSequence, treeSet) != null) ? "" : "";
                u04 u04Var = v04Var.d;
                u04Var.setRightText(str8);
                int M = cn.M(15.0f);
                if (TextUtils.isEmpty(str8)) {
                    f = 21.0f;
                } else {
                    f = 63.0f;
                }
                u04Var.setPadding(0, M, cn.M(f), cn.M(15.0f));
                return;
            case 10:
                pq7.v1(((j63) this.b).a).d4((TLRPC.Updates) this.c, false);
                return;
            case 11:
                ((i73) this.b).onResult((u63) this.c);
                return;
            case 12:
                d63 d63Var = (d63) this.c;
                i73 i73Var = ((r63) this.b).f;
                if (i73Var != null) {
                    i73Var.onResult(d63Var);
                    return;
                } else {
                    q46.e("callback");
                    throw null;
                }
            case 13:
                ((i73) this.b).b((v53) this.c);
                return;
            case 14:
                y63 y63Var = (y63) this.b;
                TLObject tLObject = (TLObject) this.c;
                if (tLObject != null && (tLObject instanceof TL_phone.groupCallStreamRtmpUrl)) {
                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl = (TL_phone.groupCallStreamRtmpUrl) tLObject;
                    y63Var.V1 = groupcallstreamrtmpurl.url;
                    y63Var.W1 = groupcallstreamrtmpurl.key;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(y63Var.W1);
                    y63Var.X1 = spannableStringBuilder;
                    ?? obj3 = new Object();
                    obj3.a |= 256;
                    obj3.b = 0;
                    obj3.c = spannableStringBuilder.length();
                    y63Var.X1.setSpan(new d7c(obj3, 0), 0, y63Var.X1.length(), 0);
                    y63Var.Y1.O(false);
                    return;
                }
                return;
            case 15:
                ((q73) this.b).e().b((v45) this.c);
                return;
            case 16:
                ((q73) this.b).e().onResult((z45) this.c);
                return;
            case 17:
                ((q73) this.b).e().b(((fq9) this.c).a);
                return;
            case 18:
                ((i73) this.b).b(this.c);
                return;
            case 19:
                u63 u63Var = (u63) this.c;
                i73 i73Var2 = ((x73) this.b).f;
                if (i73Var2 != null) {
                    i73Var2.onResult(u63Var);
                    return;
                } else {
                    q46.e("callback");
                    throw null;
                }
            case 20:
                CredentialProviderPlayServicesImpl.m3$r8$lambda$YStfLpvTYNV4aBlhmDnsDCQbtg((i73) this.b, (Exception) this.c);
                return;
            case 21:
                CredentialProviderPlayServicesImpl.$r8$lambda$6hgEWG45v25sqOSwyxD9AA8BabI((i73) this.b, (fq9) this.c);
                return;
            case 22:
                ga3 ga3Var = (ga3) this.b;
                bm9 bm9Var = (bm9) this.c;
                ga3Var.l = true;
                ga3Var.a.invalidate();
                bm9Var.g1 = false;
                bm9Var.invalidate();
                ga3Var.c(true);
                return;
            case 23:
                oa3 oa3Var = (oa3) this.b;
                ta taVar = (ta) this.c;
                oa3Var.getText().delete(oa3Var.getText().getSpanStart(taVar), oa3Var.getText().getSpanEnd(taVar));
                oa3Var.setCursorVisible(true);
                oa3Var.setLongClickable(true);
                return;
            case 24:
                sa3 sa3Var = (sa3) this.b;
                Runnable runnable = (Runnable) this.c;
                Process.setThreadPriority(sa3Var.c);
                StrictMode.ThreadPolicy threadPolicy = sa3Var.d;
                if (threadPolicy != null) {
                    StrictMode.setThreadPolicy(threadPolicy);
                }
                runnable.run();
                return;
            case 25:
                oe3 oe3Var = (oe3) this.b;
                mv6 mv6Var = (mv6) this.c;
                pe3 pe3Var = oe3Var.T2;
                Activity parentActivity = pe3Var.getParentActivity();
                nf4 nf4Var = pe3Var.b;
                int m = mv6Var.m();
                if (mv6Var.m() == 1) {
                    j = ((TLRPC.Dialog) mv6Var.n(0)).id;
                } else {
                    j = 0;
                }
                d61.x(parentActivity, nf4Var, m, j, l8c.u0(l8c.oj, oe3Var.K0), l8c.u0(l8c.qj, oe3Var.K0)).j();
                return;
            case 26:
                jg3 jg3Var = (jg3) this.b;
                ix4 ix4Var = (ix4) this.c;
                lg3 lg3Var = jg3Var.d;
                if (lg3Var.I != 0 && !jg3Var.c) {
                    Looper looper = lg3Var.M;
                    looper.getClass();
                    jg3Var.b = lg3Var.a(looper, jg3Var.a, ix4Var, false);
                    lg3Var.y.add(jg3Var);
                    return;
                }
                return;
            case 27:
                fh3 fh3Var = (fh3) this.b;
                Uri uri = (Uri) this.c;
                fh3Var.s = false;
                if (fh3Var.a.equals(fh3Var.y.L) || fh3Var.x) {
                    fh3Var.b(uri);
                    return;
                }
                return;
            case 28:
                e eVar = (e) this.c;
                yi3 yi3Var = (yi3) ((wi3) this.b).c;
                yi3Var.a();
                yi3Var.c();
                int v0 = l8c.v0(null, l8c.k6, false);
                vj9 vj9Var = yi3Var.d;
                vj9Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
                boolean j1 = l8c.j1();
                c5c c5cVar = yi3Var.e;
                if (j1) {
                    c5cVar.p(xo6.M0(2131745019, null), vj9Var, true);
                    c5cVar.y += 2;
                } else {
                    c5cVar.p(xo6.M0(2131745020, null), vj9Var, true);
                    c5cVar.y += 2;
                }
                l8c.M1(eVar);
                return;
            default:
                ((ak3) this.b).h.k(((zj3) this.c).b.F);
                return;
        }
    }

    public a03(oe3 oe3Var, mv6 mv6Var, int i) {
        this.a = (byte) 25;
        this.b = oe3Var;
        this.c = mv6Var;
    }

    public a03(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
