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
import org.telegram.ui.ActionBar.e;
public final class sz2 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public sz2(yf1 yf1Var, Throwable th) {
        this.a = (byte) 7;
        Map map = Collections.EMPTY_MAP;
        this.b = yf1Var;
        this.c = th;
    }

    @Override
    public final void run() {
        String concat;
        String str;
        oo9 oo9Var;
        float f;
        long j;
        int i = 0;
        boolean equals = false;
        switch (this.a) {
            case 0:
                ((b03) this.b).a((TLRPC.User) this.c);
                return;
            case 1:
                b03 b03Var = (b03) this.b;
                SparseArray sparseArray = (SparseArray) this.c;
                if (!b03Var.s) {
                    b03Var.s = true;
                    HashMap hashMap = new HashMap();
                    HashMap H = b03Var.H();
                    HashMap hashMap2 = new HashMap();
                    for (Map.Entry entry : H.entrySet()) {
                        yz2 yz2Var = (yz2) entry.getValue();
                        for (int i2 = 0; i2 < yz2Var.g.size(); i2++) {
                            hashMap2.put((String) yz2Var.g.get(i2), yz2Var.b);
                        }
                    }
                    for (int i3 = 0; i3 < sparseArray.size(); i3++) {
                        yz2 yz2Var2 = (yz2) sparseArray.valueAt(i3);
                        int i4 = 0;
                        while (true) {
                            if (i4 >= yz2Var2.g.size()) {
                                break;
                            }
                            String str2 = (String) hashMap2.get((String) yz2Var2.g.get(i4));
                            if (str2 != null) {
                                yz2Var2.b = str2;
                                hashMap.put(str2, yz2Var2);
                            } else {
                                i4++;
                            }
                        }
                    }
                    if (a41.a) {
                        mk4.b("migrated contacts " + hashMap.size() + " of " + sparseArray.size());
                    }
                    b03Var.getMessagesStorage().e1(hashMap, true, false);
                    return;
                }
                return;
            case 2:
                oo9 oo9Var2 = (oo9) this.b;
                Object obj = this.c;
                if (oo9Var2 != null) {
                    oo9Var2.setOnItemClickListener((co9) obj);
                    return;
                }
                return;
            case 3:
                r62 r62Var = (r62) this.b;
                String str3 = "";
                String lowerCase = ((String) this.c).trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    an.h3(new sz2(r62Var, new ArrayList(), (byte) 4));
                    return;
                }
                String N3 = an.N3(lowerCase);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = r62Var.f;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    w23 w23Var = (w23) obj2;
                    String str4 = w23Var.a;
                    if (str4 == null) {
                        str4 = str3;
                    }
                    String lowerCase2 = str4.toLowerCase();
                    String lowerCase3 = an.N3(w23Var.a).toLowerCase();
                    String str5 = w23Var.b;
                    if (str5 == null) {
                        str5 = str3;
                    }
                    String lowerCase4 = str5.toLowerCase();
                    String lowerCase5 = an.N3(w23Var.b).toLowerCase();
                    String str6 = w23Var.c;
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
                        if (!lowerCase2.contains(" ".concat(lowerCase)) && !lowerCase3.startsWith(N3) && !lowerCase3.contains(" ".concat(N3)) && !lowerCase4.startsWith(lowerCase) && !lowerCase4.contains(" ".concat(lowerCase)) && !lowerCase5.startsWith(N3) && !lowerCase5.contains(" ".concat(N3)) && !str6.startsWith(lowerCase) && !concat.startsWith(lowerCase)) {
                            str3 = str;
                        }
                    } else {
                        str = str3;
                    }
                    arrayList.add(w23Var);
                    str3 = str;
                }
                an.h3(new sz2(r62Var, arrayList, (byte) 4));
                return;
            case 4:
                r62 r62Var2 = (r62) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                a33 a33Var = (a33) r62Var2.n;
                if (a33Var.f) {
                    r62Var2.e = arrayList3;
                    if (a33Var.e && (oo9Var = a33Var.a) != null) {
                        to9 adapter = oo9Var.getAdapter();
                        r62 r62Var3 = a33Var.d;
                        if (adapter != r62Var3) {
                            a33Var.a.setAdapter(r62Var3);
                            a33Var.a.setFastScrollVisible(false);
                        }
                    }
                    r62Var2.f();
                    return;
                }
                return;
            case 5:
                ((n33) this.b).b((String) this.c, Boolean.FALSE);
                return;
            case 6:
                tl4 tl4Var = ((n33) ((yf1) this.b).f).d;
                String b = oa6.b(1024, (String) this.c);
                synchronized (((AtomicMarkableReference) tl4Var.h)) {
                    String str7 = (String) ((AtomicMarkableReference) tl4Var.h).getReference();
                    if (b == null) {
                        if (str7 == null) {
                            equals = true;
                        }
                    } else {
                        equals = b.equals(str7);
                    }
                    if (!equals) {
                        ((AtomicMarkableReference) tl4Var.h).set(b, true);
                        ((y43) ((ta7) tl4Var.c).c).a(new g8e(tl4Var, (byte) 9));
                        return;
                    }
                    return;
                }
            case 7:
                Throwable th = (Throwable) this.c;
                Map map = Collections.EMPTY_MAP;
                n33 n33Var = (n33) ((yf1) this.b).f;
                Thread currentThread = Thread.currentThread();
                n33Var.getClass();
                long currentTimeMillis = System.currentTimeMillis();
                x43 x43Var = n33Var.n;
                if (x43Var == null || !x43Var.e.get()) {
                    long j2 = currentTimeMillis / 1000;
                    String e = n33Var.e();
                    if (e == null) {
                        Log.w("FirebaseCrashlytics", "Tried to write a non-fatal exception while no session was open.", null);
                        return;
                    }
                    bc4 bc4Var = new bc4(e, j2, map);
                    tsa tsaVar = n33Var.m;
                    String concat2 = "Persisting non-fatal event for session ".concat(e);
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", concat2, null);
                    }
                    tsaVar.g(th, currentThread, "error", bc4Var, false);
                    return;
                }
                return;
            case 8:
                ((d01) this.b).dismiss();
                g31.u((Context) this.c, "https://t.me/BotFather?start=deletebot");
                return;
            case 9:
                q04 q04Var = (q04) this.b;
                TreeSet treeSet = (TreeSet) this.c;
                String charSequence = q04Var.getText().toString();
                String str8 = "bot";
                str8 = (k53.a(charSequence, "bot") || k53.c(charSequence, treeSet) != null) ? "" : "";
                p04 p04Var = q04Var.d;
                p04Var.setRightText(str8);
                int M = an.M(15.0f);
                if (TextUtils.isEmpty(str8)) {
                    f = 21.0f;
                } else {
                    f = 63.0f;
                }
                p04Var.setPadding(0, M, an.M(f), an.M(15.0f));
                return;
            case 10:
                kq7.w1(((b63) this.b).a).f4((TLRPC.Updates) this.c, false);
                return;
            case 11:
                ((a73) this.b).onResult((m63) this.c);
                return;
            case 12:
                v53 v53Var = (v53) this.c;
                a73 a73Var = ((j63) this.b).f;
                if (a73Var != null) {
                    a73Var.onResult(v53Var);
                    return;
                } else {
                    i46.f("callback");
                    throw null;
                }
            case 13:
                ((a73) this.b).v((n53) this.c);
                return;
            case 14:
                q63 q63Var = (q63) this.b;
                TLObject tLObject = (TLObject) this.c;
                if (tLObject != null && (tLObject instanceof ipc)) {
                    ipc ipcVar = (ipc) tLObject;
                    q63Var.V1 = ipcVar.url;
                    q63Var.W1 = ipcVar.key;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(q63Var.W1);
                    q63Var.X1 = spannableStringBuilder;
                    ?? obj3 = new Object();
                    obj3.a |= 256;
                    obj3.b = 0;
                    obj3.c = spannableStringBuilder.length();
                    q63Var.X1.setSpan(new hqd(obj3, 0), 0, q63Var.X1.length(), 0);
                    q63Var.Y1.O(false);
                    return;
                }
                return;
            case 15:
                ((h73) this.b).e().v((q45) this.c);
                return;
            case 16:
                ((h73) this.b).e().onResult((u45) this.c);
                return;
            case 17:
                ((h73) this.b).e().v(((zp9) this.c).a);
                return;
            case 18:
                ((a73) this.b).v(this.c);
                return;
            case 19:
                m63 m63Var = (m63) this.c;
                a73 a73Var2 = ((o73) this.b).f;
                if (a73Var2 != null) {
                    a73Var2.onResult(m63Var);
                    return;
                } else {
                    i46.f("callback");
                    throw null;
                }
            case 20:
                CredentialProviderPlayServicesImpl.runFallbackClearCredFlow$lambda$27$lambda$26$lambda$25$lambda$24((a73) this.b, (Exception) this.c);
                return;
            case 21:
                CredentialProviderPlayServicesImpl.onClearCredential$lambda$14$lambda$13$lambda$12((a73) this.b, (zp9) this.c);
                return;
            case 22:
                x93 x93Var = (x93) this.b;
                vl9 vl9Var = (vl9) this.c;
                x93Var.l = true;
                x93Var.a.invalidate();
                vl9Var.g1 = false;
                vl9Var.invalidate();
                x93Var.c(true);
                return;
            case 23:
                fa3 fa3Var = (fa3) this.b;
                ta taVar = (ta) this.c;
                fa3Var.getText().delete(fa3Var.getText().getSpanStart(taVar), fa3Var.getText().getSpanEnd(taVar));
                fa3Var.setCursorVisible(true);
                fa3Var.setLongClickable(true);
                return;
            case 24:
                ja3 ja3Var = (ja3) this.b;
                Runnable runnable = (Runnable) this.c;
                Process.setThreadPriority(ja3Var.c);
                StrictMode.ThreadPolicy threadPolicy = ja3Var.d;
                if (threadPolicy != null) {
                    StrictMode.setThreadPolicy(threadPolicy);
                }
                runnable.run();
                return;
            case 25:
                ge3 ge3Var = (ge3) this.b;
                fv6 fv6Var = (fv6) this.c;
                he3 he3Var = ge3Var.T2;
                Activity parentActivity = he3Var.getParentActivity();
                gf4 gf4Var = he3Var.b;
                int m = fv6Var.m();
                if (fv6Var.m() == 1) {
                    j = ((TLRPC.Dialog) fv6Var.n(0)).id;
                } else {
                    j = 0;
                }
                x51.x(parentActivity, gf4Var, m, j, ord.u0(ord.oj, ge3Var.K0), ord.u0(ord.qj, ge3Var.K0)).j();
                return;
            case 26:
                cg3 cg3Var = (cg3) this.b;
                cx4 cx4Var = (cx4) this.c;
                dg3 dg3Var = cg3Var.d;
                if (dg3Var.I != 0 && !cg3Var.c) {
                    Looper looper = dg3Var.M;
                    looper.getClass();
                    cg3Var.b = dg3Var.a(looper, cg3Var.a, cx4Var, false);
                    dg3Var.y.add(cg3Var);
                    return;
                }
                return;
            case 27:
                xg3 xg3Var = (xg3) this.b;
                Uri uri = (Uri) this.c;
                xg3Var.s = false;
                if (xg3Var.a.equals(xg3Var.y.L) || xg3Var.x) {
                    xg3Var.b(uri);
                    return;
                }
                return;
            case 28:
                e eVar = (e) this.c;
                pi3 pi3Var = (pi3) ((ni3) this.b).c;
                pi3Var.a();
                pi3Var.c();
                int v0 = ord.v0(null, ord.k6, false);
                qj9 qj9Var = pi3Var.d;
                qj9Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
                boolean j1 = ord.j1();
                hod hodVar = pi3Var.e;
                if (j1) {
                    hodVar.p(qo6.M0(2131745022, null), qj9Var, true);
                    hodVar.y += 2;
                } else {
                    hodVar.p(qo6.M0(2131745023, null), qj9Var, true);
                    hodVar.y += 2;
                }
                ord.M1(eVar);
                return;
            default:
                ((rj3) this.b).h.l(((qj3) this.c).b.F);
                return;
        }
    }

    public sz2(ge3 ge3Var, fv6 fv6Var, int i) {
        this.a = (byte) 25;
        this.b = ge3Var;
        this.c = fv6Var;
    }

    public sz2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
