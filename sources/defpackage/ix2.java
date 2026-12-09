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
public final class ix2 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public ix2(ke1 ke1Var, Throwable th) {
        this.a = (byte) 7;
        Map map = Collections.EMPTY_MAP;
        this.b = ke1Var;
        this.c = th;
    }

    @Override
    public final void run() {
        String concat;
        String str;
        hf9 hf9Var;
        float f;
        long j;
        int i = 0;
        boolean equals = false;
        switch (this.a) {
            case 0:
                ((sx2) this.b).a((TLRPC.User) this.c);
                return;
            case 1:
                sx2 sx2Var = (sx2) this.b;
                SparseArray sparseArray = (SparseArray) this.c;
                if (!sx2Var.s) {
                    sx2Var.s = true;
                    HashMap hashMap = new HashMap();
                    HashMap H = sx2Var.H();
                    HashMap hashMap2 = new HashMap();
                    for (Map.Entry entry : H.entrySet()) {
                        px2 px2Var = (px2) entry.getValue();
                        for (int i2 = 0; i2 < px2Var.g.size(); i2++) {
                            hashMap2.put((String) px2Var.g.get(i2), px2Var.b);
                        }
                    }
                    for (int i3 = 0; i3 < sparseArray.size(); i3++) {
                        px2 px2Var2 = (px2) sparseArray.valueAt(i3);
                        int i4 = 0;
                        while (true) {
                            if (i4 >= px2Var2.g.size()) {
                                break;
                            }
                            String str2 = (String) hashMap2.get((String) px2Var2.g.get(i4));
                            if (str2 != null) {
                                px2Var2.b = str2;
                                hashMap.put(str2, px2Var2);
                            } else {
                                i4++;
                            }
                        }
                    }
                    if (o21.a) {
                        mf4.b("migrated contacts " + hashMap.size() + " of " + sparseArray.size());
                    }
                    sx2Var.getMessagesStorage().b1(hashMap, true, false);
                    return;
                }
                return;
            case 2:
                hf9 hf9Var2 = (hf9) this.b;
                Object obj = this.c;
                if (hf9Var2 != null) {
                    hf9Var2.setOnItemClickListener((ve9) obj);
                    return;
                }
                return;
            case 3:
                d52 d52Var = (d52) this.b;
                String str3 = "";
                String lowerCase = ((String) this.c).trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    bm.f3(new ix2(d52Var, new ArrayList(), (byte) 4));
                    return;
                }
                String L3 = bm.L3(lowerCase);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = d52Var.f;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    n03 n03Var = (n03) obj2;
                    String str4 = n03Var.a;
                    if (str4 == null) {
                        str4 = str3;
                    }
                    String lowerCase2 = str4.toLowerCase();
                    String lowerCase3 = bm.L3(n03Var.a).toLowerCase();
                    String str5 = n03Var.b;
                    if (str5 == null) {
                        str5 = str3;
                    }
                    String lowerCase4 = str5.toLowerCase();
                    String lowerCase5 = bm.L3(n03Var.b).toLowerCase();
                    String str6 = n03Var.c;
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
                        if (!lowerCase2.contains(" ".concat(lowerCase)) && !lowerCase3.startsWith(L3) && !lowerCase3.contains(" ".concat(L3)) && !lowerCase4.startsWith(lowerCase) && !lowerCase4.contains(" ".concat(lowerCase)) && !lowerCase5.startsWith(L3) && !lowerCase5.contains(" ".concat(L3)) && !str6.startsWith(lowerCase) && !concat.startsWith(lowerCase)) {
                            str3 = str;
                        }
                    } else {
                        str = str3;
                    }
                    arrayList.add(n03Var);
                    str3 = str;
                }
                bm.f3(new ix2(d52Var, arrayList, (byte) 4));
                return;
            case 4:
                d52 d52Var2 = (d52) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                r03 r03Var = (r03) d52Var2.n;
                if (r03Var.f) {
                    d52Var2.e = arrayList3;
                    if (r03Var.e && (hf9Var = r03Var.a) != null) {
                        mf9 adapter = hf9Var.getAdapter();
                        d52 d52Var3 = r03Var.d;
                        if (adapter != d52Var3) {
                            r03Var.a.setAdapter(d52Var3);
                            r03Var.a.setFastScrollVisible(false);
                        }
                    }
                    d52Var2.f();
                    return;
                }
                return;
            case 5:
                ((e13) this.b).b((String) this.c, Boolean.FALSE);
                return;
            case 6:
                xs2 xs2Var = ((e13) ((ke1) this.b).f).d;
                String b = l36.b(1024, (String) this.c);
                synchronized (((AtomicMarkableReference) xs2Var.h)) {
                    String str7 = (String) ((AtomicMarkableReference) xs2Var.h).getReference();
                    if (b == null) {
                        if (str7 == null) {
                            equals = true;
                        }
                    } else {
                        equals = b.equals(str7);
                    }
                    if (!equals) {
                        ((AtomicMarkableReference) xs2Var.h).set(b, true);
                        ((o23) ((j37) xs2Var.b).c).a(new psb(xs2Var, (byte) 27));
                        return;
                    }
                    return;
                }
            case 7:
                Throwable th = (Throwable) this.c;
                Map map = Collections.EMPTY_MAP;
                e13 e13Var = (e13) ((ke1) this.b).f;
                Thread currentThread = Thread.currentThread();
                e13Var.getClass();
                long currentTimeMillis = System.currentTimeMillis();
                n23 n23Var = e13Var.n;
                if (n23Var == null || !n23Var.e.get()) {
                    long j2 = currentTimeMillis / 1000;
                    String e = e13Var.e();
                    if (e == null) {
                        Log.w("FirebaseCrashlytics", "Tried to write a non-fatal exception while no session was open.", null);
                        return;
                    }
                    p74 p74Var = new p74(e, j2, map);
                    fia fiaVar = e13Var.m;
                    String concat2 = "Persisting non-fatal event for session ".concat(e);
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", concat2, null);
                    }
                    fiaVar.g(th, currentThread, "error", p74Var, false);
                    return;
                }
                return;
            case 8:
                ((vy0) this.b).dismiss();
                v11.u((Context) this.c, "https://t.me/BotFather?start=deletebot");
                return;
            case 9:
                lw3 lw3Var = (lw3) this.b;
                TreeSet treeSet = (TreeSet) this.c;
                String charSequence = lw3Var.getText().toString();
                String str8 = "bot";
                str8 = (a33.a(charSequence, "bot") || a33.c(charSequence, treeSet) != null) ? "" : "";
                kw3 kw3Var = lw3Var.d;
                kw3Var.setRightText(str8);
                int M = bm.M(15.0f);
                if (TextUtils.isEmpty(str8)) {
                    f = 21.0f;
                } else {
                    f = 63.0f;
                }
                kw3Var.setPadding(0, M, bm.M(f), bm.M(15.0f));
                return;
            case 10:
                xi7.s1(((r33) this.b).a).Z3((TLRPC.Updates) this.c, false);
                return;
            case 11:
                ((p43) this.b).onResult((c43) this.c);
                return;
            case 12:
                l33 l33Var = (l33) this.c;
                p43 p43Var = ((z33) this.b).f;
                if (p43Var != null) {
                    p43Var.onResult(l33Var);
                    return;
                } else {
                    hx5.e("callback");
                    throw null;
                }
            case 13:
                ((p43) this.b).F((d33) this.c);
                return;
            case 14:
                g43 g43Var = (g43) this.b;
                TLObject tLObject = (TLObject) this.c;
                if (tLObject != null && (tLObject instanceof TL_phone.groupCallStreamRtmpUrl)) {
                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl = (TL_phone.groupCallStreamRtmpUrl) tLObject;
                    g43Var.S1 = groupcallstreamrtmpurl.url;
                    g43Var.T1 = groupcallstreamrtmpurl.key;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(g43Var.T1);
                    g43Var.U1 = spannableStringBuilder;
                    ?? obj3 = new Object();
                    obj3.a |= 256;
                    obj3.b = 0;
                    obj3.c = spannableStringBuilder.length();
                    g43Var.U1.setSpan(new gvb(obj3, 0), 0, g43Var.U1.length(), 0);
                    g43Var.V1.O(false);
                    return;
                }
                return;
            case 15:
                ((w43) this.b).e().F((zy4) this.c);
                return;
            case 16:
                ((w43) this.b).e().onResult((dz4) this.c);
                return;
            case 17:
                ((w43) this.b).e().F(((sg9) this.c).a);
                return;
            case 18:
                ((p43) this.b).F(this.c);
                return;
            case 19:
                c43 c43Var = (c43) this.c;
                p43 p43Var2 = ((d53) this.b).f;
                if (p43Var2 != null) {
                    p43Var2.onResult(c43Var);
                    return;
                } else {
                    hx5.e("callback");
                    throw null;
                }
            case 20:
                CredentialProviderPlayServicesImpl.m4$r8$lambda$YStfLpvTYNV4aBlhmDnsDCQbtg((p43) this.b, (Exception) this.c);
                return;
            case 21:
                CredentialProviderPlayServicesImpl.$r8$lambda$6hgEWG45v25sqOSwyxD9AA8BabI((p43) this.b, (sg9) this.c);
                return;
            case 22:
                n73 n73Var = (n73) this.b;
                nc9 nc9Var = (nc9) this.c;
                n73Var.l = true;
                n73Var.a.invalidate();
                nc9Var.d1 = false;
                nc9Var.invalidate();
                n73Var.c(true);
                return;
            case 23:
                v73 v73Var = (v73) this.b;
                ta taVar = (ta) this.c;
                v73Var.getText().delete(v73Var.getText().getSpanStart(taVar), v73Var.getText().getSpanEnd(taVar));
                v73Var.setCursorVisible(true);
                v73Var.setLongClickable(true);
                return;
            case 24:
                z73 z73Var = (z73) this.b;
                Runnable runnable = (Runnable) this.c;
                Process.setThreadPriority(z73Var.c);
                StrictMode.ThreadPolicy threadPolicy = z73Var.d;
                if (threadPolicy != null) {
                    StrictMode.setThreadPolicy(threadPolicy);
                }
                runnable.run();
                return;
            case 25:
                sb3 sb3Var = (sb3) this.b;
                wn6 wn6Var = (wn6) this.c;
                tb3 tb3Var = sb3Var.Q2;
                Activity parentActivity = tb3Var.getParentActivity();
                ja4 ja4Var = tb3Var.b;
                int m = wn6Var.m();
                if (wn6Var.m() == 1) {
                    j = ((TLRPC.Dialog) wn6Var.n(0)).id;
                } else {
                    j = 0;
                }
                m41.x(parentActivity, ja4Var, m, j, nwb.w0(nwb.uj, sb3Var.H0), nwb.w0(nwb.wj, sb3Var.H0)).j();
                return;
            case 26:
                fd3 fd3Var = (fd3) this.b;
                ur4 ur4Var = (ur4) this.c;
                gd3 gd3Var = fd3Var.d;
                if (gd3Var.F != 0 && !fd3Var.c) {
                    Looper looper = gd3Var.J;
                    looper.getClass();
                    fd3Var.b = gd3Var.b(looper, fd3Var.a, ur4Var, false);
                    gd3Var.y.add(fd3Var);
                    return;
                }
                return;
            case 27:
                ud3 ud3Var = (ud3) this.b;
                Uri uri = (Uri) this.c;
                ud3Var.s = false;
                if (ud3Var.a.equals(ud3Var.y.I) || ud3Var.x) {
                    ud3Var.b(uri);
                    return;
                }
                return;
            case 28:
                e eVar = (e) this.c;
                kf3 kf3Var = (kf3) ((if3) this.b).c;
                kf3Var.a();
                kf3Var.c();
                int x0 = nwb.x0(null, nwb.q6, false);
                ia9 ia9Var = kf3Var.d;
                ia9Var.setColorFilter(new PorterDuffColorFilter(x0, PorterDuff.Mode.SRC_IN));
                boolean k1 = nwb.k1();
                gtb gtbVar = kf3Var.e;
                if (k1) {
                    gtbVar.p(kh6.M0(2131745130, null), ia9Var, true);
                    gtbVar.x += 2;
                } else {
                    gtbVar.p(kh6.M0(2131745131, null), ia9Var, true);
                    gtbVar.x += 2;
                }
                nwb.M1(eVar);
                return;
            default:
                ((zf3) ((jj2) this.b).c).i.b((zoc) this.c);
                return;
        }
    }

    public ix2(sb3 sb3Var, wn6 wn6Var, int i) {
        this.a = (byte) 25;
        this.b = sb3Var;
        this.c = wn6Var;
    }

    public ix2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
