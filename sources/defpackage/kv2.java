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
public final class kv2 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public kv2(bd1 bd1Var, Throwable th) {
        this.a = (byte) 7;
        Map map = Collections.EMPTY_MAP;
        this.b = bd1Var;
        this.c = th;
    }

    @Override
    public final void run() {
        String concat;
        String str;
        l99 l99Var;
        float f;
        long j;
        int i = 0;
        boolean equals = false;
        switch (this.a) {
            case 0:
                ((uv2) this.b).a((TLRPC.User) this.c);
                return;
            case 1:
                uv2 uv2Var = (uv2) this.b;
                SparseArray sparseArray = (SparseArray) this.c;
                if (!uv2Var.s) {
                    uv2Var.s = true;
                    HashMap hashMap = new HashMap();
                    HashMap H = uv2Var.H();
                    HashMap hashMap2 = new HashMap();
                    for (Map.Entry entry : H.entrySet()) {
                        rv2 rv2Var = (rv2) entry.getValue();
                        for (int i2 = 0; i2 < rv2Var.g.size(); i2++) {
                            hashMap2.put((String) rv2Var.g.get(i2), rv2Var.b);
                        }
                    }
                    for (int i3 = 0; i3 < sparseArray.size(); i3++) {
                        rv2 rv2Var2 = (rv2) sparseArray.valueAt(i3);
                        int i4 = 0;
                        while (true) {
                            if (i4 >= rv2Var2.g.size()) {
                                break;
                            }
                            String str2 = (String) hashMap2.get((String) rv2Var2.g.get(i4));
                            if (str2 != null) {
                                rv2Var2.b = str2;
                                hashMap.put(str2, rv2Var2);
                            } else {
                                i4++;
                            }
                        }
                    }
                    if (g11.a) {
                        yc4.b("migrated contacts " + hashMap.size() + " of " + sparseArray.size());
                    }
                    uv2Var.getMessagesStorage().a1(hashMap, true, false);
                    return;
                }
                return;
            case 2:
                l99 l99Var2 = (l99) this.b;
                Object obj = this.c;
                if (l99Var2 != null) {
                    l99Var2.setOnItemClickListener((z89) obj);
                    return;
                }
                return;
            case 3:
                r32 r32Var = (r32) this.b;
                String str3 = "";
                String lowerCase = ((String) this.c).trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    gl.d3(new kv2(r32Var, new ArrayList(), (byte) 4));
                    return;
                }
                String J3 = gl.J3(lowerCase);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = r32Var.f;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    py2 py2Var = (py2) obj2;
                    String str4 = py2Var.a;
                    if (str4 == null) {
                        str4 = str3;
                    }
                    String lowerCase2 = str4.toLowerCase();
                    String lowerCase3 = gl.J3(py2Var.a).toLowerCase();
                    String str5 = py2Var.b;
                    if (str5 == null) {
                        str5 = str3;
                    }
                    String lowerCase4 = str5.toLowerCase();
                    String lowerCase5 = gl.J3(py2Var.b).toLowerCase();
                    String str6 = py2Var.c;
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
                        if (!lowerCase2.contains(" ".concat(lowerCase)) && !lowerCase3.startsWith(J3) && !lowerCase3.contains(" ".concat(J3)) && !lowerCase4.startsWith(lowerCase) && !lowerCase4.contains(" ".concat(lowerCase)) && !lowerCase5.startsWith(J3) && !lowerCase5.contains(" ".concat(J3)) && !str6.startsWith(lowerCase) && !concat.startsWith(lowerCase)) {
                            str3 = str;
                        }
                    } else {
                        str = str3;
                    }
                    arrayList.add(py2Var);
                    str3 = str;
                }
                gl.d3(new kv2(r32Var, arrayList, (byte) 4));
                return;
            case 4:
                r32 r32Var2 = (r32) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                ty2 ty2Var = (ty2) r32Var2.n;
                if (ty2Var.f) {
                    r32Var2.e = arrayList3;
                    if (ty2Var.e && (l99Var = ty2Var.a) != null) {
                        r99 adapter = l99Var.getAdapter();
                        r32 r32Var3 = ty2Var.d;
                        if (adapter != r32Var3) {
                            ty2Var.a.setAdapter(r32Var3);
                            ty2Var.a.setFastScrollVisible(false);
                        }
                    }
                    r32Var2.f();
                    return;
                }
                return;
            case 5:
                ((hz2) this.b).b((String) this.c, Boolean.FALSE);
                return;
            case 6:
                ce4 ce4Var = ((hz2) ((bd1) this.b).f).d;
                String b = wy5.b(1024, (String) this.c);
                synchronized (((AtomicMarkableReference) ce4Var.g)) {
                    String str7 = (String) ((AtomicMarkableReference) ce4Var.g).getReference();
                    if (b == null) {
                        if (str7 == null) {
                            equals = true;
                        }
                    } else {
                        equals = b.equals(str7);
                    }
                    if (!equals) {
                        ((AtomicMarkableReference) ce4Var.g).set(b, true);
                        ((r03) ((vy6) ce4Var.c).c).a(new l1c(ce4Var, (byte) 11));
                        return;
                    }
                    return;
                }
            case 7:
                Throwable th = (Throwable) this.c;
                Map map = Collections.EMPTY_MAP;
                hz2 hz2Var = (hz2) ((bd1) this.b).f;
                Thread currentThread = Thread.currentThread();
                hz2Var.getClass();
                long currentTimeMillis = System.currentTimeMillis();
                q03 q03Var = hz2Var.n;
                if (q03Var == null || !q03Var.e.get()) {
                    long j2 = currentTimeMillis / 1000;
                    String e = hz2Var.e();
                    if (e == null) {
                        Log.w("FirebaseCrashlytics", "Tried to write a non-fatal exception while no session was open.", null);
                        return;
                    }
                    p54 p54Var = new p54(e, j2, map);
                    sca scaVar = hz2Var.m;
                    String concat2 = "Persisting non-fatal event for session ".concat(e);
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", concat2, null);
                    }
                    scaVar.g(th, currentThread, "error", p54Var, false);
                    return;
                }
                return;
            case 8:
                ((nx0) this.b).dismiss();
                n01.u((Context) this.c, "https://t.me/BotFather?start=deletebot");
                return;
            case 9:
                ju3 ju3Var = (ju3) this.b;
                TreeSet treeSet = (TreeSet) this.c;
                String charSequence = ju3Var.getText().toString();
                String str8 = "bot";
                str8 = (c13.a(charSequence, "bot") || c13.c(charSequence, treeSet) != null) ? "" : "";
                iu3 iu3Var = ju3Var.d;
                iu3Var.setRightText(str8);
                int M = gl.M(15.0f);
                if (TextUtils.isEmpty(str8)) {
                    f = 21.0f;
                } else {
                    f = 63.0f;
                }
                iu3Var.setPadding(0, M, gl.M(f), gl.M(15.0f));
                return;
            case 10:
                ce7.s1(((s13) this.b).a).Y3((TLRPC.Updates) this.c, false);
                return;
            case 11:
                ((q23) this.b).onResult((d23) this.c);
                return;
            case 12:
                m13 m13Var = (m13) this.c;
                q23 q23Var = ((a23) this.b).f;
                if (q23Var != null) {
                    q23Var.onResult(m13Var);
                    return;
                } else {
                    us5.e("callback");
                    throw null;
                }
            case 13:
                ((q23) this.b).B((f13) this.c);
                return;
            case 14:
                h23 h23Var = (h23) this.b;
                TLObject tLObject = (TLObject) this.c;
                if (tLObject != null && (tLObject instanceof TL_phone.groupCallStreamRtmpUrl)) {
                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl = (TL_phone.groupCallStreamRtmpUrl) tLObject;
                    h23Var.W1 = groupcallstreamrtmpurl.url;
                    h23Var.X1 = groupcallstreamrtmpurl.key;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(h23Var.X1);
                    h23Var.Y1 = spannableStringBuilder;
                    ?? obj3 = new Object();
                    obj3.a |= 256;
                    obj3.b = 0;
                    obj3.c = spannableStringBuilder.length();
                    h23Var.Y1.setSpan(new ipb(obj3, 0), 0, h23Var.Y1.length(), 0);
                    h23Var.Z1.O(false);
                    return;
                }
                return;
            case 15:
                ((x23) this.b).e().B((uv4) this.c);
                return;
            case 16:
                ((x23) this.b).e().onResult((yv4) this.c);
                return;
            case 17:
                ((x23) this.b).e().B(((xa9) this.c).a);
                return;
            case 18:
                ((q23) this.b).B(this.c);
                return;
            case 19:
                d23 d23Var = (d23) this.c;
                q23 q23Var2 = ((e33) this.b).f;
                if (q23Var2 != null) {
                    q23Var2.onResult(d23Var);
                    return;
                } else {
                    us5.e("callback");
                    throw null;
                }
            case 20:
                CredentialProviderPlayServicesImpl.runFallbackClearCredFlow$lambda$27$lambda$26$lambda$25$lambda$24((q23) this.b, (Exception) this.c);
                return;
            case 21:
                CredentialProviderPlayServicesImpl.onClearCredential$lambda$14$lambda$13$lambda$12((q23) this.b, (xa9) this.c);
                return;
            case 22:
                n53 n53Var = (n53) this.b;
                q69 q69Var = (q69) this.c;
                n53Var.l = true;
                n53Var.a.invalidate();
                q69Var.d1 = false;
                q69Var.invalidate();
                n53Var.c(true);
                return;
            case 23:
                v53 v53Var = (v53) this.b;
                pa paVar = (pa) this.c;
                v53Var.getText().delete(v53Var.getText().getSpanStart(paVar), v53Var.getText().getSpanEnd(paVar));
                v53Var.setCursorVisible(true);
                v53Var.setLongClickable(true);
                return;
            case 24:
                z53 z53Var = (z53) this.b;
                Runnable runnable = (Runnable) this.c;
                Process.setThreadPriority(z53Var.c);
                StrictMode.ThreadPolicy threadPolicy = z53Var.d;
                if (threadPolicy != null) {
                    StrictMode.setThreadPolicy(threadPolicy);
                }
                runnable.run();
                return;
            case 25:
                s93 s93Var = (s93) this.b;
                ej6 ej6Var = (ej6) this.c;
                t93 t93Var = s93Var.U2;
                Activity parentActivity = t93Var.getParentActivity();
                k84 k84Var = t93Var.b;
                int m = ej6Var.m();
                if (ej6Var.m() == 1) {
                    j = ((TLRPC.Dialog) ej6Var.n(0)).id;
                } else {
                    j = 0;
                }
                e31.x(parentActivity, k84Var, m, j, pqb.v0(pqb.wj, s93Var.J0), pqb.v0(pqb.yj, s93Var.J0)).j();
                return;
            case 26:
                eb3 eb3Var = (eb3) this.b;
                ip4 ip4Var = (ip4) this.c;
                fb3 fb3Var = eb3Var.d;
                if (fb3Var.F != 0 && !eb3Var.c) {
                    Looper looper = fb3Var.J;
                    looper.getClass();
                    eb3Var.b = fb3Var.b(looper, eb3Var.a, ip4Var, false);
                    fb3Var.y.add(eb3Var);
                    return;
                }
                return;
            case 27:
                tb3 tb3Var = (tb3) this.b;
                Uri uri = (Uri) this.c;
                tb3Var.s = false;
                if (tb3Var.a.equals(tb3Var.y.I) || tb3Var.x) {
                    tb3Var.b(uri);
                    return;
                }
                return;
            case 28:
                e eVar = (e) this.c;
                jd3 jd3Var = (jd3) ((hd3) this.b).c;
                jd3Var.a();
                jd3Var.c();
                int w0 = pqb.w0(null, pqb.q6, false);
                j49 j49Var = jd3Var.d;
                j49Var.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
                boolean i1 = pqb.i1();
                hnb hnbVar = jd3Var.e;
                if (i1) {
                    hnbVar.p(sc6.M0(2131745186, null), j49Var, true);
                    hnbVar.x += 2;
                } else {
                    hnbVar.p(sc6.M0(2131745187, null), j49Var, true);
                    hnbVar.x += 2;
                }
                pqb.K1(eVar);
                return;
            default:
                ((yd3) ((uy6) this.b).c).i.a((xic) this.c);
                return;
        }
    }

    public kv2(s93 s93Var, ej6 ej6Var, int i) {
        this.a = (byte) 25;
        this.b = s93Var;
        this.c = ej6Var;
    }

    public kv2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
