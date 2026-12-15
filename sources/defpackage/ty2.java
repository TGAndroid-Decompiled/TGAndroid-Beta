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
public final class ty2 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public ty2(ne1 ne1Var, Throwable th) {
        this.a = (byte) 5;
        Map map = Collections.EMPTY_MAP;
        this.b = ne1Var;
        this.c = th;
    }

    @Override
    public final void run() {
        String concat;
        ag9 ag9Var;
        float f;
        long j;
        int i = 0;
        boolean equals = false;
        switch (this.a) {
            case 0:
                ag9 ag9Var2 = (ag9) this.b;
                Object obj = this.c;
                if (ag9Var2 != null) {
                    ag9Var2.setOnItemClickListener((of9) obj);
                    return;
                }
                return;
            case 1:
                z42 z42Var = (z42) this.b;
                String str = "";
                String lowerCase = ((String) this.c).trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    bm.f3(new ty2(z42Var, new ArrayList(), (byte) 2));
                    return;
                }
                String L3 = bm.L3(lowerCase);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = z42Var.f;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    x03 x03Var = (x03) obj2;
                    String str2 = x03Var.a;
                    if (str2 == null) {
                        str2 = str;
                    }
                    String lowerCase2 = str2.toLowerCase();
                    String lowerCase3 = bm.L3(x03Var.a).toLowerCase();
                    String str3 = x03Var.b;
                    if (str3 == null) {
                        str3 = str;
                    }
                    String lowerCase4 = str3.toLowerCase();
                    String lowerCase5 = bm.L3(x03Var.b).toLowerCase();
                    String str4 = x03Var.c;
                    if (str4 == null) {
                        str4 = str;
                    }
                    if (TextUtils.isEmpty(str4)) {
                        concat = str;
                    } else {
                        concat = "+".concat(str4);
                    }
                    String str5 = str;
                    if (lowerCase2.startsWith(lowerCase) || lowerCase2.contains(" ".concat(lowerCase)) || lowerCase3.startsWith(L3) || lowerCase3.contains(" ".concat(L3)) || lowerCase4.startsWith(lowerCase) || lowerCase4.contains(" ".concat(lowerCase)) || lowerCase5.startsWith(L3) || lowerCase5.contains(" ".concat(L3)) || str4.startsWith(lowerCase) || concat.startsWith(lowerCase)) {
                        arrayList.add(x03Var);
                    }
                    str = str5;
                }
                bm.f3(new ty2(z42Var, arrayList, (byte) 2));
                return;
            case 2:
                z42 z42Var2 = (z42) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                b13 b13Var = (b13) z42Var2.n;
                if (b13Var.f) {
                    z42Var2.e = arrayList3;
                    if (b13Var.e && (ag9Var = b13Var.a) != null) {
                        fg9 adapter = ag9Var.getAdapter();
                        z42 z42Var3 = b13Var.d;
                        if (adapter != z42Var3) {
                            b13Var.a.setAdapter(z42Var3);
                            b13Var.a.setFastScrollVisible(false);
                        }
                    }
                    z42Var2.f();
                    return;
                }
                return;
            case 3:
                ((o13) this.b).b((String) this.c, Boolean.FALSE);
                return;
            case 4:
                it2 it2Var = ((o13) ((ne1) this.b).f).d;
                String b = f46.b(1024, (String) this.c);
                synchronized (((AtomicMarkableReference) it2Var.h)) {
                    String str6 = (String) ((AtomicMarkableReference) it2Var.h).getReference();
                    if (b == null) {
                        if (str6 == null) {
                            equals = true;
                        }
                    } else {
                        equals = b.equals(str6);
                    }
                    if (!equals) {
                        ((AtomicMarkableReference) it2Var.h).set(b, true);
                        ((y23) ((s37) it2Var.b).c).a(new vtb(it2Var, (byte) 28));
                        return;
                    }
                    return;
                }
            case 5:
                Throwable th = (Throwable) this.c;
                Map map = Collections.EMPTY_MAP;
                o13 o13Var = (o13) ((ne1) this.b).f;
                Thread currentThread = Thread.currentThread();
                o13Var.getClass();
                long currentTimeMillis = System.currentTimeMillis();
                x23 x23Var = o13Var.n;
                if (x23Var == null || !x23Var.e.get()) {
                    long j2 = currentTimeMillis / 1000;
                    String e = o13Var.e();
                    if (e == null) {
                        Log.w("FirebaseCrashlytics", "Tried to write a non-fatal exception while no session was open.", null);
                        return;
                    }
                    c84 c84Var = new c84(e, j2, map);
                    ija ijaVar = o13Var.m;
                    String concat2 = "Persisting non-fatal event for session ".concat(e);
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", concat2, null);
                    }
                    ijaVar.g(th, currentThread, "error", c84Var, false);
                    return;
                }
                return;
            case 6:
                ((vy0) this.b).dismiss();
                v11.u((Context) this.c, "https://t.me/BotFather?start=deletebot");
                return;
            case 7:
                xw3 xw3Var = (xw3) this.b;
                TreeSet treeSet = (TreeSet) this.c;
                String charSequence = xw3Var.getText().toString();
                String str7 = "bot";
                str7 = (l33.a(charSequence, "bot") || l33.c(charSequence, treeSet) != null) ? "" : "";
                ww3 ww3Var = xw3Var.d;
                ww3Var.setRightText(str7);
                int M = bm.M(15.0f);
                if (TextUtils.isEmpty(str7)) {
                    f = 21.0f;
                } else {
                    f = 63.0f;
                }
                ww3Var.setPadding(0, M, bm.M(f), bm.M(15.0f));
                return;
            case 8:
                ij7.s1(((c43) this.b).a).Z3((TLRPC.Updates) this.c, false);
                return;
            case 9:
                ((a53) this.b).onResult((n43) this.c);
                return;
            case 10:
                w33 w33Var = (w33) this.c;
                a53 a53Var = ((k43) this.b).f;
                if (a53Var != null) {
                    a53Var.onResult(w33Var);
                    return;
                } else {
                    by5.e("callback");
                    throw null;
                }
            case 11:
                ((a53) this.b).M((o33) this.c);
                return;
            case 12:
                r43 r43Var = (r43) this.b;
                TLObject tLObject = (TLObject) this.c;
                if (tLObject != null && (tLObject instanceof TL_phone.groupCallStreamRtmpUrl)) {
                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl = (TL_phone.groupCallStreamRtmpUrl) tLObject;
                    r43Var.S1 = groupcallstreamrtmpurl.url;
                    r43Var.T1 = groupcallstreamrtmpurl.key;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(r43Var.T1);
                    r43Var.U1 = spannableStringBuilder;
                    ?? obj3 = new Object();
                    obj3.a |= 256;
                    obj3.b = 0;
                    obj3.c = spannableStringBuilder.length();
                    r43Var.U1.setSpan(new pwb(obj3, 0), 0, r43Var.U1.length(), 0);
                    r43Var.V1.O(false);
                    return;
                }
                return;
            case 13:
                ((i53) this.b).e().M((lz4) this.c);
                return;
            case 14:
                ((i53) this.b).e().onResult((pz4) this.c);
                return;
            case 15:
                ((i53) this.b).e().M(((lh9) this.c).a);
                return;
            case 16:
                ((a53) this.b).M(this.c);
                return;
            case 17:
                n43 n43Var = (n43) this.c;
                a53 a53Var2 = ((p53) this.b).f;
                if (a53Var2 != null) {
                    a53Var2.onResult(n43Var);
                    return;
                } else {
                    by5.e("callback");
                    throw null;
                }
            case 18:
                CredentialProviderPlayServicesImpl.runFallbackClearCredFlow$lambda$27$lambda$26$lambda$25$lambda$24((a53) this.b, (Exception) this.c);
                return;
            case 19:
                CredentialProviderPlayServicesImpl.onClearCredential$lambda$14$lambda$13$lambda$12((a53) this.b, (lh9) this.c);
                return;
            case 20:
                z73 z73Var = (z73) this.b;
                gd9 gd9Var = (gd9) this.c;
                z73Var.l = true;
                z73Var.a.invalidate();
                gd9Var.d1 = false;
                gd9Var.invalidate();
                z73Var.c(true);
                return;
            case 21:
                h83 h83Var = (h83) this.b;
                ta taVar = (ta) this.c;
                h83Var.getText().delete(h83Var.getText().getSpanStart(taVar), h83Var.getText().getSpanEnd(taVar));
                h83Var.setCursorVisible(true);
                h83Var.setLongClickable(true);
                return;
            case 22:
                l83 l83Var = (l83) this.b;
                Runnable runnable = (Runnable) this.c;
                Process.setThreadPriority(l83Var.c);
                StrictMode.ThreadPolicy threadPolicy = l83Var.d;
                if (threadPolicy != null) {
                    StrictMode.setThreadPolicy(threadPolicy);
                }
                runnable.run();
                return;
            case 23:
                ec3 ec3Var = (ec3) this.b;
                ro6 ro6Var = (ro6) this.c;
                fc3 fc3Var = ec3Var.Q2;
                Activity parentActivity = fc3Var.getParentActivity();
                wa4 wa4Var = fc3Var.b;
                int m = ro6Var.m();
                if (ro6Var.m() == 1) {
                    j = ((TLRPC.Dialog) ro6Var.n(0)).id;
                } else {
                    j = 0;
                }
                m41.x(parentActivity, wa4Var, m, j, vxb.u0(vxb.oj, ec3Var.H0), vxb.u0(vxb.qj, ec3Var.H0)).j();
                return;
            case 24:
                rd3 rd3Var = (rd3) this.b;
                fs4 fs4Var = (fs4) this.c;
                sd3 sd3Var = rd3Var.d;
                if (sd3Var.F != 0 && !rd3Var.c) {
                    Looper looper = sd3Var.J;
                    looper.getClass();
                    rd3Var.b = sd3Var.b(looper, rd3Var.a, fs4Var, false);
                    sd3Var.y.add(rd3Var);
                    return;
                }
                return;
            case 25:
                ge3 ge3Var = (ge3) this.b;
                Uri uri = (Uri) this.c;
                ge3Var.s = false;
                if (ge3Var.a.equals(ge3Var.y.I) || ge3Var.x) {
                    ge3Var.b(uri);
                    return;
                }
                return;
            case 26:
                e eVar = (e) this.c;
                vf3 vf3Var = (vf3) ((tf3) this.b).c;
                vf3Var.a();
                vf3Var.c();
                int v0 = vxb.v0(null, vxb.k6, false);
                ab9 ab9Var = vf3Var.d;
                ab9Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
                boolean i1 = vxb.i1();
                pub pubVar = vf3Var.e;
                if (i1) {
                    pubVar.p(fi6.M0(2131745100, null), ab9Var, true);
                    pubVar.y += 2;
                } else {
                    pubVar.p(fi6.M0(2131745101, null), ab9Var, true);
                    pubVar.y += 2;
                }
                vxb.L1(eVar);
                return;
            case 27:
                ((lg3) ((vj2) this.b).c).i.b((iqc) this.c);
                return;
            case 28:
                Callable callable = (Callable) this.b;
                yg3 yg3Var = (yg3) ((ui9) this.c).a;
                try {
                    yg3Var.k(callable.call());
                    return;
                } catch (Exception e2) {
                    yg3Var.l(e2);
                    return;
                }
            default:
                ((nm3) this.b).f4((TLRPC.TL_attachMenuBot) this.c);
                return;
        }
    }

    public ty2(ec3 ec3Var, ro6 ro6Var, int i) {
        this.a = (byte) 23;
        this.b = ec3Var;
        this.c = ro6Var;
    }

    public ty2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
