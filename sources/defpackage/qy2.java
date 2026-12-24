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
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.TreeSet;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicMarkableReference;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.e;
public final class qy2 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public qy2(je1 je1Var, Throwable th) {
        this.a = (byte) 5;
        Map map = Collections.EMPTY_MAP;
        this.b = je1Var;
        this.c = th;
    }

    @Override
    public final void run() {
        String concat;
        bi9 bi9Var;
        float f;
        long j;
        int i = 0;
        boolean equals = false;
        switch (this.a) {
            case 0:
                bi9 bi9Var2 = (bi9) this.b;
                Object obj = this.c;
                if (bi9Var2 != null) {
                    bi9Var2.setOnItemClickListener((ph9) obj);
                    return;
                }
                return;
            case 1:
                t42 t42Var = (t42) this.b;
                String str = "";
                String lowerCase = ((String) this.c).trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    bm.g3(new qy2(t42Var, new ArrayList(), (byte) 2));
                    return;
                }
                String M3 = bm.M3(lowerCase);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = t42Var.f;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    u03 u03Var = (u03) obj2;
                    String str2 = u03Var.a;
                    if (str2 == null) {
                        str2 = str;
                    }
                    String lowerCase2 = str2.toLowerCase();
                    String lowerCase3 = bm.M3(u03Var.a).toLowerCase();
                    String str3 = u03Var.b;
                    if (str3 == null) {
                        str3 = str;
                    }
                    String lowerCase4 = str3.toLowerCase();
                    String lowerCase5 = bm.M3(u03Var.b).toLowerCase();
                    String str4 = u03Var.c;
                    if (str4 == null) {
                        str4 = str;
                    }
                    if (TextUtils.isEmpty(str4)) {
                        concat = str;
                    } else {
                        concat = "+".concat(str4);
                    }
                    String str5 = str;
                    if (lowerCase2.startsWith(lowerCase) || lowerCase2.contains(" ".concat(lowerCase)) || lowerCase3.startsWith(M3) || lowerCase3.contains(" ".concat(M3)) || lowerCase4.startsWith(lowerCase) || lowerCase4.contains(" ".concat(lowerCase)) || lowerCase5.startsWith(M3) || lowerCase5.contains(" ".concat(M3)) || str4.startsWith(lowerCase) || concat.startsWith(lowerCase)) {
                        arrayList.add(u03Var);
                    }
                    str = str5;
                }
                bm.g3(new qy2(t42Var, arrayList, (byte) 2));
                return;
            case 2:
                t42 t42Var2 = (t42) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                y03 y03Var = (y03) t42Var2.n;
                if (y03Var.f) {
                    t42Var2.e = arrayList3;
                    if (y03Var.e && (bi9Var = y03Var.a) != null) {
                        gi9 adapter = bi9Var.getAdapter();
                        t42 t42Var3 = y03Var.d;
                        if (adapter != t42Var3) {
                            y03Var.a.setAdapter(t42Var3);
                            y03Var.a.setFastScrollVisible(false);
                        }
                    }
                    t42Var2.f();
                    return;
                }
                return;
            case 3:
                ((l13) this.b).b((String) this.c, Boolean.FALSE);
                return;
            case 4:
                eh4 eh4Var = ((l13) ((je1) this.b).f).d;
                String b = v46.b(1024, (String) this.c);
                synchronized (((AtomicMarkableReference) eh4Var.h)) {
                    String str6 = (String) ((AtomicMarkableReference) eh4Var.h).getReference();
                    if (b == null) {
                        if (str6 == null) {
                            equals = true;
                        }
                    } else {
                        equals = b.equals(str6);
                    }
                    if (!equals) {
                        ((AtomicMarkableReference) eh4Var.h).set(b, true);
                        ((w23) ((b57) eh4Var.c).c).a(new eyb(eh4Var, (byte) 27));
                        return;
                    }
                    return;
                }
            case 5:
                Throwable th = (Throwable) this.c;
                Map map = Collections.EMPTY_MAP;
                l13 l13Var = (l13) ((je1) this.b).f;
                Thread currentThread = Thread.currentThread();
                l13Var.getClass();
                long currentTimeMillis = System.currentTimeMillis();
                v23 v23Var = l13Var.n;
                if (v23Var == null || !v23Var.e.get()) {
                    long j2 = currentTimeMillis / 1000;
                    String e = l13Var.e();
                    if (e == null) {
                        Log.w("FirebaseCrashlytics", "Tried to write a non-fatal exception while no session was open.", null);
                        return;
                    }
                    c84 c84Var = new c84(e, j2, map);
                    lla llaVar = l13Var.m;
                    String concat2 = "Persisting non-fatal event for session ".concat(e);
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", concat2, null);
                    }
                    llaVar.g(th, currentThread, "error", c84Var, false);
                    return;
                }
                return;
            case 6:
                ((ry0) this.b).dismiss();
                s11.u((Context) this.c, "https://t.me/BotFather?start=deletebot");
                return;
            case 7:
                bx3 bx3Var = (bx3) this.b;
                TreeSet treeSet = (TreeSet) this.c;
                String charSequence = bx3Var.getText().toString();
                String str7 = "bot";
                str7 = (i33.a(charSequence, "bot") || i33.c(charSequence, treeSet) != null) ? "" : "";
                ax3 ax3Var = bx3Var.d;
                ax3Var.setRightText(str7);
                int M = bm.M(15.0f);
                if (TextUtils.isEmpty(str7)) {
                    f = 21.0f;
                } else {
                    f = 63.0f;
                }
                ax3Var.setPadding(0, M, bm.M(f), bm.M(15.0f));
                return;
            case 8:
                pk7.u1(((y33) this.b).a).b4((TLRPC.Updates) this.c, false);
                return;
            case 9:
                ((w43) this.b).onResult((j43) this.c);
                return;
            case 10:
                s33 s33Var = (s33) this.c;
                w43 w43Var = ((g43) this.b).f;
                if (w43Var != null) {
                    w43Var.onResult(s33Var);
                    return;
                } else {
                    ry5.e("callback");
                    throw null;
                }
            case 11:
                ((w43) this.b).b((l33) this.c);
                return;
            case 12:
                n43 n43Var = (n43) this.b;
                TLObject tLObject = (TLObject) this.c;
                if (tLObject != null && (tLObject instanceof TL_phone.groupCallStreamRtmpUrl)) {
                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl = (TL_phone.groupCallStreamRtmpUrl) tLObject;
                    n43Var.S1 = groupcallstreamrtmpurl.url;
                    n43Var.T1 = groupcallstreamrtmpurl.key;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(n43Var.T1);
                    n43Var.U1 = spannableStringBuilder;
                    ?? obj3 = new Object();
                    obj3.a |= 256;
                    obj3.b = 0;
                    obj3.c = spannableStringBuilder.length();
                    n43Var.U1.setSpan(new hzb(obj3, 0), 0, n43Var.U1.length(), 0);
                    n43Var.V1.O(false);
                    return;
                }
                return;
            case 13:
                ((e53) this.b).e().b((uz4) this.c);
                return;
            case 14:
                ((e53) this.b).e().onResult((yz4) this.c);
                return;
            case 15:
                ((e53) this.b).e().b(((mj9) this.c).a);
                return;
            case 16:
                ((w43) this.b).b(this.c);
                return;
            case 17:
                j43 j43Var = (j43) this.c;
                w43 w43Var2 = ((l53) this.b).f;
                if (w43Var2 != null) {
                    w43Var2.onResult(j43Var);
                    return;
                } else {
                    ry5.e("callback");
                    throw null;
                }
            case 18:
                CredentialProviderPlayServicesImpl.runFallbackClearCredFlow$lambda$27$lambda$26$lambda$25$lambda$24((w43) this.b, (Exception) this.c);
                return;
            case 19:
                CredentialProviderPlayServicesImpl.onClearCredential$lambda$14$lambda$13$lambda$12((w43) this.b, (mj9) this.c);
                return;
            case 20:
                u73 u73Var = (u73) this.b;
                hf9 hf9Var = (hf9) this.c;
                u73Var.l = true;
                u73Var.a.invalidate();
                hf9Var.d1 = false;
                hf9Var.invalidate();
                u73Var.c(true);
                return;
            case 21:
                c83 c83Var = (c83) this.b;
                ta taVar = (ta) this.c;
                c83Var.getText().delete(c83Var.getText().getSpanStart(taVar), c83Var.getText().getSpanEnd(taVar));
                c83Var.setCursorVisible(true);
                c83Var.setLongClickable(true);
                return;
            case 22:
                g83 g83Var = (g83) this.b;
                Runnable runnable = (Runnable) this.c;
                Process.setThreadPriority(g83Var.c);
                StrictMode.ThreadPolicy threadPolicy = g83Var.d;
                if (threadPolicy != null) {
                    StrictMode.setThreadPolicy(threadPolicy);
                }
                runnable.run();
                return;
            case 23:
                zb3 zb3Var = (zb3) this.b;
                kp6 kp6Var = (kp6) this.c;
                ac3 ac3Var = zb3Var.Q2;
                Activity parentActivity = ac3Var.getParentActivity();
                wa4 wa4Var = ac3Var.b;
                int m = kp6Var.m();
                if (kp6Var.m() == 1) {
                    j = ((TLRPC.Dialog) kp6Var.n(0)).id;
                } else {
                    j = 0;
                }
                j41.x(parentActivity, wa4Var, m, j, p0c.u0(p0c.oj, zb3Var.H0), p0c.u0(p0c.qj, zb3Var.H0)).j();
                return;
            case 24:
                ld3 ld3Var = (ld3) this.b;
                is4 is4Var = (is4) this.c;
                md3 md3Var = ld3Var.d;
                if (md3Var.F != 0 && !ld3Var.c) {
                    Looper looper = md3Var.J;
                    looper.getClass();
                    ld3Var.b = md3Var.b(looper, ld3Var.a, is4Var, false);
                    md3Var.y.add(ld3Var);
                    return;
                }
                return;
            case 25:
                be3 be3Var = (be3) this.b;
                Uri uri = (Uri) this.c;
                be3Var.s = false;
                if (be3Var.a.equals(be3Var.y.I) || be3Var.x) {
                    be3Var.b(uri);
                    return;
                }
                return;
            case 26:
                e eVar = (e) this.c;
                sf3 sf3Var = (sf3) ((qf3) this.b).c;
                sf3Var.a();
                sf3Var.c();
                int v0 = p0c.v0(null, p0c.k6, false);
                cd9 cd9Var = sf3Var.d;
                cd9Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
                boolean i1 = p0c.i1();
                gxb gxbVar = sf3Var.e;
                if (i1) {
                    gxbVar.p(wi6.M0(2131745050, null), cd9Var, true);
                    gxbVar.y += 2;
                } else {
                    gxbVar.p(wi6.M0(2131745051, null), cd9Var, true);
                    gxbVar.y += 2;
                }
                p0c.L1(eVar);
                return;
            case 27:
                ((ig3) ((a57) this.b).c).i.b((buc) this.c);
                return;
            case 28:
                Callable callable = (Callable) this.b;
                vg3 vg3Var = (vg3) ((mnd) this.c).b;
                try {
                    vg3Var.k(callable.call());
                    return;
                } catch (Exception e2) {
                    vg3Var.l(e2);
                    return;
                }
            default:
                ((om3) this.b).f4((TLRPC.TL_attachMenuBot) this.c);
                return;
        }
    }

    public qy2(zb3 zb3Var, kp6 kp6Var, int i) {
        this.a = (byte) 23;
        this.b = zb3Var;
        this.c = kp6Var;
    }

    public qy2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
