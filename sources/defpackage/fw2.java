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
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicMarkableReference;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.e;
public final class fw2 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public fw2(nd1 nd1Var, Throwable th) {
        this.a = (byte) 6;
        Map map = Collections.EMPTY_MAP;
        this.b = nd1Var;
        this.c = th;
    }

    @Override
    public final void run() {
        String concat;
        String str;
        tb9 tb9Var;
        float f;
        long j;
        int i = 0;
        boolean equals = false;
        switch (this.a) {
            case 0:
                pw2 pw2Var = (pw2) this.b;
                SparseArray sparseArray = (SparseArray) this.c;
                if (!pw2Var.s) {
                    pw2Var.s = true;
                    HashMap hashMap = new HashMap();
                    HashMap H = pw2Var.H();
                    HashMap hashMap2 = new HashMap();
                    for (Map.Entry entry : H.entrySet()) {
                        mw2 mw2Var = (mw2) entry.getValue();
                        for (int i2 = 0; i2 < mw2Var.g.size(); i2++) {
                            hashMap2.put((String) mw2Var.g.get(i2), mw2Var.b);
                        }
                    }
                    for (int i3 = 0; i3 < sparseArray.size(); i3++) {
                        mw2 mw2Var2 = (mw2) sparseArray.valueAt(i3);
                        int i4 = 0;
                        while (true) {
                            if (i4 >= mw2Var2.g.size()) {
                                break;
                            }
                            String str2 = (String) hashMap2.get((String) mw2Var2.g.get(i4));
                            if (str2 != null) {
                                mw2Var2.b = str2;
                                hashMap.put(str2, mw2Var2);
                            } else {
                                i4++;
                            }
                        }
                    }
                    if (r11.a) {
                        ae4.b("migrated contacts " + hashMap.size() + " of " + sparseArray.size());
                    }
                    pw2Var.getMessagesStorage().a1(hashMap, true, false);
                    return;
                }
                return;
            case 1:
                tb9 tb9Var2 = (tb9) this.b;
                Object obj = this.c;
                if (tb9Var2 != null) {
                    tb9Var2.setOnItemClickListener((hb9) obj);
                    return;
                }
                return;
            case 2:
                h42 h42Var = (h42) this.b;
                String str3 = "";
                String lowerCase = ((String) this.c).trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    gl.d3(new fw2(h42Var, new ArrayList(), (byte) 3));
                    return;
                }
                String J3 = gl.J3(lowerCase);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = h42Var.f;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    kz2 kz2Var = (kz2) obj2;
                    String str4 = kz2Var.a;
                    if (str4 == null) {
                        str4 = str3;
                    }
                    String lowerCase2 = str4.toLowerCase();
                    String lowerCase3 = gl.J3(kz2Var.a).toLowerCase();
                    String str5 = kz2Var.b;
                    if (str5 == null) {
                        str5 = str3;
                    }
                    String lowerCase4 = str5.toLowerCase();
                    String lowerCase5 = gl.J3(kz2Var.b).toLowerCase();
                    String str6 = kz2Var.c;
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
                    arrayList.add(kz2Var);
                    str3 = str;
                }
                gl.d3(new fw2(h42Var, arrayList, (byte) 3));
                return;
            case 3:
                h42 h42Var2 = (h42) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                oz2 oz2Var = (oz2) h42Var2.n;
                if (oz2Var.f) {
                    h42Var2.e = arrayList3;
                    if (oz2Var.e && (tb9Var = oz2Var.a) != null) {
                        bc9 adapter = tb9Var.getAdapter();
                        h42 h42Var3 = oz2Var.d;
                        if (adapter != h42Var3) {
                            oz2Var.a.setAdapter(h42Var3);
                            oz2Var.a.setFastScrollVisible(false);
                        }
                    }
                    h42Var2.f();
                    return;
                }
                return;
            case 4:
                ((b03) this.b).b((String) this.c, Boolean.FALSE);
                return;
            case 5:
                as2 as2Var = ((b03) ((nd1) this.b).f).d;
                String b = x06.b(1024, (String) this.c);
                synchronized (((AtomicMarkableReference) as2Var.h)) {
                    String str7 = (String) ((AtomicMarkableReference) as2Var.h).getReference();
                    if (b == null) {
                        if (str7 == null) {
                            equals = true;
                        }
                    } else {
                        equals = b.equals(str7);
                    }
                    if (!equals) {
                        ((AtomicMarkableReference) as2Var.h).set(b, true);
                        ((l13) ((v07) as2Var.b).c).a(new ixb(as2Var, (byte) 15));
                        return;
                    }
                    return;
                }
            case 6:
                Throwable th = (Throwable) this.c;
                Map map = Collections.EMPTY_MAP;
                b03 b03Var = (b03) ((nd1) this.b).f;
                Thread currentThread = Thread.currentThread();
                b03Var.getClass();
                long currentTimeMillis = System.currentTimeMillis();
                k13 k13Var = b03Var.n;
                if (k13Var == null || !k13Var.e.get()) {
                    long j2 = currentTimeMillis / 1000;
                    String e = b03Var.e();
                    if (e == null) {
                        Log.w("FirebaseCrashlytics", "Tried to write a non-fatal exception while no session was open.", null);
                        return;
                    }
                    n64 n64Var = new n64(e, j2, map);
                    cfa cfaVar = b03Var.m;
                    String concat2 = "Persisting non-fatal event for session ".concat(e);
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", concat2, null);
                    }
                    cfaVar.g(th, currentThread, "error", n64Var, false);
                    return;
                }
                return;
            case 7:
                ((yx0) this.b).dismiss();
                y01.u((Context) this.c, "https://t.me/BotFather?start=deletebot");
                return;
            case 8:
                iv3 iv3Var = (iv3) this.b;
                TreeSet treeSet = (TreeSet) this.c;
                String charSequence = iv3Var.getText().toString();
                String str8 = "bot";
                str8 = (w13.a(charSequence, "bot") || w13.c(charSequence, treeSet) != null) ? "" : "";
                hv3 hv3Var = iv3Var.d;
                hv3Var.setRightText(str8);
                int M = gl.M(15.0f);
                if (TextUtils.isEmpty(str8)) {
                    f = 21.0f;
                } else {
                    f = 63.0f;
                }
                hv3Var.setPadding(0, M, gl.M(f), gl.M(15.0f));
                return;
            case 9:
                fg7.s1(((n23) this.b).a).Y3((TLRPC.Updates) this.c, false);
                return;
            case 10:
                ((l33) this.b).onResult((y23) this.c);
                return;
            case 11:
                h23 h23Var = (h23) this.c;
                l33 l33Var = ((v23) this.b).f;
                if (l33Var != null) {
                    l33Var.onResult(h23Var);
                    return;
                } else {
                    vu5.e("callback");
                    throw null;
                }
            case 12:
                ((l33) this.b).a((z13) this.c);
                return;
            case 13:
                c33 c33Var = (c33) this.b;
                TLObject tLObject = (TLObject) this.c;
                if (tLObject != null && (tLObject instanceof TL_phone.groupCallStreamRtmpUrl)) {
                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl = (TL_phone.groupCallStreamRtmpUrl) tLObject;
                    c33Var.S1 = groupcallstreamrtmpurl.url;
                    c33Var.T1 = groupcallstreamrtmpurl.key;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(c33Var.T1);
                    c33Var.U1 = spannableStringBuilder;
                    ?? obj3 = new Object();
                    obj3.a |= 256;
                    obj3.b = 0;
                    obj3.c = spannableStringBuilder.length();
                    c33Var.U1.setSpan(new vrb(obj3, 0), 0, c33Var.U1.length(), 0);
                    c33Var.V1.O(false);
                    return;
                }
                return;
            case 14:
                ((t33) this.b).e().a((mx4) this.c);
                return;
            case 15:
                ((t33) this.b).e().onResult((qx4) this.c);
                return;
            case 16:
                ((t33) this.b).e().a(((id9) this.c).a);
                return;
            case 17:
                ((l33) this.b).a(this.c);
                return;
            case 18:
                y23 y23Var = (y23) this.c;
                l33 l33Var2 = ((a43) this.b).f;
                if (l33Var2 != null) {
                    l33Var2.onResult(y23Var);
                    return;
                } else {
                    vu5.e("callback");
                    throw null;
                }
            case 19:
                CredentialProviderPlayServicesImpl.m3$r8$lambda$YStfLpvTYNV4aBlhmDnsDCQbtg((l33) this.b, (Exception) this.c);
                return;
            case 20:
                CredentialProviderPlayServicesImpl.$r8$lambda$6hgEWG45v25sqOSwyxD9AA8BabI((l33) this.b, (id9) this.c);
                return;
            case 21:
                k63 k63Var = (k63) this.b;
                y89 y89Var = (y89) this.c;
                k63Var.l = true;
                k63Var.a.invalidate();
                y89Var.d1 = false;
                y89Var.invalidate();
                k63Var.c(true);
                return;
            case 22:
                s63 s63Var = (s63) this.b;
                pa paVar = (pa) this.c;
                s63Var.getText().delete(s63Var.getText().getSpanStart(paVar), s63Var.getText().getSpanEnd(paVar));
                s63Var.setCursorVisible(true);
                s63Var.setLongClickable(true);
                return;
            case 23:
                w63 w63Var = (w63) this.b;
                Runnable runnable = (Runnable) this.c;
                Process.setThreadPriority(w63Var.c);
                StrictMode.ThreadPolicy threadPolicy = w63Var.d;
                if (threadPolicy != null) {
                    StrictMode.setThreadPolicy(threadPolicy);
                }
                runnable.run();
                return;
            case 24:
                pa3 pa3Var = (pa3) this.b;
                gl6 gl6Var = (gl6) this.c;
                qa3 qa3Var = pa3Var.Q2;
                Activity parentActivity = qa3Var.getParentActivity();
                i94 i94Var = qa3Var.b;
                int m = gl6Var.m();
                if (gl6Var.m() == 1) {
                    j = ((TLRPC.Dialog) gl6Var.n(0)).id;
                } else {
                    j = 0;
                }
                p31.x(parentActivity, i94Var, m, j, ctb.v0(ctb.wj, pa3Var.H0), ctb.v0(ctb.yj, pa3Var.H0)).j();
                return;
            case 25:
                bc3 bc3Var = (bc3) this.b;
                kq4 kq4Var = (kq4) this.c;
                cc3 cc3Var = bc3Var.d;
                if (cc3Var.F != 0 && !bc3Var.c) {
                    Looper looper = cc3Var.J;
                    looper.getClass();
                    bc3Var.b = cc3Var.b(looper, bc3Var.a, kq4Var, false);
                    cc3Var.y.add(bc3Var);
                    return;
                }
                return;
            case 26:
                qc3 qc3Var = (qc3) this.b;
                Uri uri = (Uri) this.c;
                qc3Var.s = false;
                if (qc3Var.a.equals(qc3Var.y.I) || qc3Var.x) {
                    qc3Var.b(uri);
                    return;
                }
                return;
            case 27:
                e eVar = (e) this.c;
                ge3 ge3Var = (ge3) ((ee3) this.b).c;
                ge3Var.a();
                ge3Var.c();
                int w0 = ctb.w0(null, ctb.q6, false);
                r69 r69Var = ge3Var.d;
                r69Var.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
                boolean i1 = ctb.i1();
                vpb vpbVar = ge3Var.e;
                if (i1) {
                    vpbVar.p(ve6.M0(2131745186, null), r69Var, true);
                    vpbVar.x += 2;
                } else {
                    vpbVar.p(ve6.M0(2131745187, null), r69Var, true);
                    vpbVar.x += 2;
                }
                ctb.K1(eVar);
                return;
            case 28:
                ((we3) ((ni2) this.b).c).i.a((klc) this.c);
                return;
            default:
                Callable callable = (Callable) this.b;
                jf3 jf3Var = (jf3) ((m25) this.c).a;
                try {
                    jf3Var.k(callable.call());
                    return;
                } catch (Exception e2) {
                    jf3Var.l(e2);
                    return;
                }
        }
    }

    public fw2(pa3 pa3Var, gl6 gl6Var, int i) {
        this.a = (byte) 24;
        this.b = pa3Var;
        this.c = gl6Var;
    }

    public fw2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
