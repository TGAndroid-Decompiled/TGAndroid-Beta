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
public final class gx2 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public gx2(je1 je1Var, Throwable th) {
        this.a = (byte) 7;
        Map map = Collections.EMPTY_MAP;
        this.b = je1Var;
        this.c = th;
    }

    @Override
    public final void run() {
        String concat;
        String str;
        ye9 ye9Var;
        float f;
        long j;
        int i = 0;
        boolean equals = false;
        switch (this.a) {
            case 0:
                ((px2) this.b).a((TLRPC.User) this.c);
                return;
            case 1:
                px2 px2Var = (px2) this.b;
                SparseArray sparseArray = (SparseArray) this.c;
                if (!px2Var.s) {
                    px2Var.s = true;
                    HashMap hashMap = new HashMap();
                    HashMap H = px2Var.H();
                    HashMap hashMap2 = new HashMap();
                    for (Map.Entry entry : H.entrySet()) {
                        mx2 mx2Var = (mx2) entry.getValue();
                        for (int i2 = 0; i2 < mx2Var.g.size(); i2++) {
                            hashMap2.put((String) mx2Var.g.get(i2), mx2Var.b);
                        }
                    }
                    for (int i3 = 0; i3 < sparseArray.size(); i3++) {
                        mx2 mx2Var2 = (mx2) sparseArray.valueAt(i3);
                        int i4 = 0;
                        while (true) {
                            if (i4 >= mx2Var2.g.size()) {
                                break;
                            }
                            String str2 = (String) hashMap2.get((String) mx2Var2.g.get(i4));
                            if (str2 != null) {
                                mx2Var2.b = str2;
                                hashMap.put(str2, mx2Var2);
                            } else {
                                i4++;
                            }
                        }
                    }
                    if (o21.a) {
                        lf4.b("migrated contacts " + hashMap.size() + " of " + sparseArray.size());
                    }
                    px2Var.getMessagesStorage().b1(hashMap, true, false);
                    return;
                }
                return;
            case 2:
                ye9 ye9Var2 = (ye9) this.b;
                Object obj = this.c;
                if (ye9Var2 != null) {
                    ye9Var2.setOnItemClickListener((me9) obj);
                    return;
                }
                return;
            case 3:
                z42 z42Var = (z42) this.b;
                String str3 = "";
                String lowerCase = ((String) this.c).trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    am.f3(new gx2(z42Var, new ArrayList(), (byte) 4));
                    return;
                }
                String L3 = am.L3(lowerCase);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = z42Var.f;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    k03 k03Var = (k03) obj2;
                    String str4 = k03Var.a;
                    if (str4 == null) {
                        str4 = str3;
                    }
                    String lowerCase2 = str4.toLowerCase();
                    String lowerCase3 = am.L3(k03Var.a).toLowerCase();
                    String str5 = k03Var.b;
                    if (str5 == null) {
                        str5 = str3;
                    }
                    String lowerCase4 = str5.toLowerCase();
                    String lowerCase5 = am.L3(k03Var.b).toLowerCase();
                    String str6 = k03Var.c;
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
                    arrayList.add(k03Var);
                    str3 = str;
                }
                am.f3(new gx2(z42Var, arrayList, (byte) 4));
                return;
            case 4:
                z42 z42Var2 = (z42) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                o03 o03Var = (o03) z42Var2.n;
                if (o03Var.f) {
                    z42Var2.e = arrayList3;
                    if (o03Var.e && (ye9Var = o03Var.a) != null) {
                        df9 adapter = ye9Var.getAdapter();
                        z42 z42Var3 = o03Var.d;
                        if (adapter != z42Var3) {
                            o03Var.a.setAdapter(z42Var3);
                            o03Var.a.setFastScrollVisible(false);
                        }
                    }
                    z42Var2.f();
                    return;
                }
                return;
            case 5:
                ((b13) this.b).b((String) this.c, Boolean.FALSE);
                return;
            case 6:
                ws2 ws2Var = ((b13) ((je1) this.b).f).d;
                String b = j36.b(1024, (String) this.c);
                synchronized (((AtomicMarkableReference) ws2Var.h)) {
                    String str7 = (String) ((AtomicMarkableReference) ws2Var.h).getReference();
                    if (b == null) {
                        if (str7 == null) {
                            equals = true;
                        }
                    } else {
                        equals = b.equals(str7);
                    }
                    if (!equals) {
                        ((AtomicMarkableReference) ws2Var.h).set(b, true);
                        ((m23) ((x27) ws2Var.b).c).a(new hub(ws2Var, (byte) 25));
                        return;
                    }
                    return;
                }
            case 7:
                Throwable th = (Throwable) this.c;
                Map map = Collections.EMPTY_MAP;
                b13 b13Var = (b13) ((je1) this.b).f;
                Thread currentThread = Thread.currentThread();
                b13Var.getClass();
                long currentTimeMillis = System.currentTimeMillis();
                l23 l23Var = b13Var.n;
                if (l23Var == null || !l23Var.e.get()) {
                    long j2 = currentTimeMillis / 1000;
                    String e = b13Var.e();
                    if (e == null) {
                        Log.w("FirebaseCrashlytics", "Tried to write a non-fatal exception while no session was open.", null);
                        return;
                    }
                    o74 o74Var = new o74(e, j2, map);
                    xha xhaVar = b13Var.m;
                    String concat2 = "Persisting non-fatal event for session ".concat(e);
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", concat2, null);
                    }
                    xhaVar.g(th, currentThread, "error", o74Var, false);
                    return;
                }
                return;
            case 8:
                ((vy0) this.b).dismiss();
                v11.u((Context) this.c, "https://t.me/BotFather?start=deletebot");
                return;
            case 9:
                jw3 jw3Var = (jw3) this.b;
                TreeSet treeSet = (TreeSet) this.c;
                String charSequence = jw3Var.getText().toString();
                String str8 = "bot";
                str8 = (y23.a(charSequence, "bot") || y23.c(charSequence, treeSet) != null) ? "" : "";
                iw3 iw3Var = jw3Var.d;
                iw3Var.setRightText(str8);
                int M = am.M(15.0f);
                if (TextUtils.isEmpty(str8)) {
                    f = 21.0f;
                } else {
                    f = 63.0f;
                }
                iw3Var.setPadding(0, M, am.M(f), am.M(15.0f));
                return;
            case 10:
                li7.s1(((p33) this.b).a).Z3((TLRPC.Updates) this.c, false);
                return;
            case 11:
                ((n43) this.b).onResult((a43) this.c);
                return;
            case 12:
                j33 j33Var = (j33) this.c;
                n43 n43Var = ((x33) this.b).f;
                if (n43Var != null) {
                    n43Var.onResult(j33Var);
                    return;
                } else {
                    fx5.e("callback");
                    throw null;
                }
            case 13:
                ((n43) this.b).D((b33) this.c);
                return;
            case 14:
                e43 e43Var = (e43) this.b;
                TLObject tLObject = (TLObject) this.c;
                if (tLObject != null && (tLObject instanceof TL_phone.groupCallStreamRtmpUrl)) {
                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl = (TL_phone.groupCallStreamRtmpUrl) tLObject;
                    e43Var.S1 = groupcallstreamrtmpurl.url;
                    e43Var.T1 = groupcallstreamrtmpurl.key;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(e43Var.T1);
                    e43Var.U1 = spannableStringBuilder;
                    ?? obj3 = new Object();
                    obj3.a |= 256;
                    obj3.b = 0;
                    obj3.c = spannableStringBuilder.length();
                    e43Var.U1.setSpan(new cvb(obj3, 0), 0, e43Var.U1.length(), 0);
                    e43Var.V1.O(false);
                    return;
                }
                return;
            case 15:
                ((u43) this.b).e().D((xy4) this.c);
                return;
            case 16:
                ((u43) this.b).e().onResult((bz4) this.c);
                return;
            case 17:
                ((u43) this.b).e().D(((jg9) this.c).a);
                return;
            case 18:
                ((n43) this.b).D(this.c);
                return;
            case 19:
                a43 a43Var = (a43) this.c;
                n43 n43Var2 = ((b53) this.b).f;
                if (n43Var2 != null) {
                    n43Var2.onResult(a43Var);
                    return;
                } else {
                    fx5.e("callback");
                    throw null;
                }
            case 20:
                CredentialProviderPlayServicesImpl.m3$r8$lambda$YStfLpvTYNV4aBlhmDnsDCQbtg((n43) this.b, (Exception) this.c);
                return;
            case 21:
                CredentialProviderPlayServicesImpl.$r8$lambda$6hgEWG45v25sqOSwyxD9AA8BabI((n43) this.b, (jg9) this.c);
                return;
            case 22:
                l73 l73Var = (l73) this.b;
                ec9 ec9Var = (ec9) this.c;
                l73Var.l = true;
                l73Var.a.invalidate();
                ec9Var.d1 = false;
                ec9Var.invalidate();
                l73Var.c(true);
                return;
            case 23:
                t73 t73Var = (t73) this.b;
                sa saVar = (sa) this.c;
                t73Var.getText().delete(t73Var.getText().getSpanStart(saVar), t73Var.getText().getSpanEnd(saVar));
                t73Var.setCursorVisible(true);
                t73Var.setLongClickable(true);
                return;
            case 24:
                x73 x73Var = (x73) this.b;
                Runnable runnable = (Runnable) this.c;
                Process.setThreadPriority(x73Var.c);
                StrictMode.ThreadPolicy threadPolicy = x73Var.d;
                if (threadPolicy != null) {
                    StrictMode.setThreadPolicy(threadPolicy);
                }
                runnable.run();
                return;
            case 25:
                qb3 qb3Var = (qb3) this.b;
                vn6 vn6Var = (vn6) this.c;
                rb3 rb3Var = qb3Var.Q2;
                Activity parentActivity = rb3Var.getParentActivity();
                ia4 ia4Var = rb3Var.b;
                int m = vn6Var.m();
                if (vn6Var.m() == 1) {
                    j = ((TLRPC.Dialog) vn6Var.n(0)).id;
                } else {
                    j = 0;
                }
                m41.x(parentActivity, ia4Var, m, j, jwb.w0(jwb.uj, qb3Var.H0), jwb.w0(jwb.wj, qb3Var.H0)).j();
                return;
            case 26:
                cd3 cd3Var = (cd3) this.b;
                sr4 sr4Var = (sr4) this.c;
                ed3 ed3Var = cd3Var.d;
                if (ed3Var.F != 0 && !cd3Var.c) {
                    Looper looper = ed3Var.J;
                    looper.getClass();
                    cd3Var.b = ed3Var.b(looper, cd3Var.a, sr4Var, false);
                    ed3Var.y.add(cd3Var);
                    return;
                }
                return;
            case 27:
                sd3 sd3Var = (sd3) this.b;
                Uri uri = (Uri) this.c;
                sd3Var.s = false;
                if (sd3Var.a.equals(sd3Var.y.I) || sd3Var.x) {
                    sd3Var.b(uri);
                    return;
                }
                return;
            case 28:
                e eVar = (e) this.c;
                if3 if3Var = (if3) ((gf3) this.b).c;
                if3Var.a();
                if3Var.c();
                int x0 = jwb.x0(null, jwb.q6, false);
                z99 z99Var = if3Var.d;
                z99Var.setColorFilter(new PorterDuffColorFilter(x0, PorterDuff.Mode.SRC_IN));
                boolean k1 = jwb.k1();
                btb btbVar = if3Var.e;
                if (k1) {
                    btbVar.p(jh6.M0(2131745116, null), z99Var, true);
                    btbVar.y += 2;
                } else {
                    btbVar.p(jh6.M0(2131745117, null), z99Var, true);
                    btbVar.y += 2;
                }
                jwb.M1(eVar);
                return;
            default:
                ((yf3) ((jj2) this.b).c).i.b((poc) this.c);
                return;
        }
    }

    public gx2(qb3 qb3Var, vn6 vn6Var, int i) {
        this.a = (byte) 25;
        this.b = qb3Var;
        this.c = vn6Var;
    }

    public gx2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
