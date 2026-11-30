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
public final class mv2 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public mv2(bd1 bd1Var, Throwable th) {
        this.a = (byte) 7;
        Map map = Collections.EMPTY_MAP;
        this.b = bd1Var;
        this.c = th;
    }

    @Override
    public final void run() {
        String concat;
        String str;
        ra9 ra9Var;
        float f;
        long j;
        int i = 0;
        boolean equals = false;
        switch (this.a) {
            case 0:
                ((wv2) this.b).a((TLRPC.User) this.c);
                return;
            case 1:
                wv2 wv2Var = (wv2) this.b;
                SparseArray sparseArray = (SparseArray) this.c;
                if (!wv2Var.s) {
                    wv2Var.s = true;
                    HashMap hashMap = new HashMap();
                    HashMap H = wv2Var.H();
                    HashMap hashMap2 = new HashMap();
                    for (Map.Entry entry : H.entrySet()) {
                        tv2 tv2Var = (tv2) entry.getValue();
                        for (int i2 = 0; i2 < tv2Var.g.size(); i2++) {
                            hashMap2.put((String) tv2Var.g.get(i2), tv2Var.b);
                        }
                    }
                    for (int i3 = 0; i3 < sparseArray.size(); i3++) {
                        tv2 tv2Var2 = (tv2) sparseArray.valueAt(i3);
                        int i4 = 0;
                        while (true) {
                            if (i4 >= tv2Var2.g.size()) {
                                break;
                            }
                            String str2 = (String) hashMap2.get((String) tv2Var2.g.get(i4));
                            if (str2 != null) {
                                tv2Var2.b = str2;
                                hashMap.put(str2, tv2Var2);
                            } else {
                                i4++;
                            }
                        }
                    }
                    if (g11.a) {
                        ed4.b("migrated contacts " + hashMap.size() + " of " + sparseArray.size());
                    }
                    wv2Var.getMessagesStorage().a1(hashMap, true, false);
                    return;
                }
                return;
            case 2:
                ra9 ra9Var2 = (ra9) this.b;
                Object obj = this.c;
                if (ra9Var2 != null) {
                    ra9Var2.setOnItemClickListener((fa9) obj);
                    return;
                }
                return;
            case 3:
                r32 r32Var = (r32) this.b;
                String str3 = "";
                String lowerCase = ((String) this.c).trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    hl.d3(new mv2(r32Var, new ArrayList(), (byte) 4));
                    return;
                }
                String J3 = hl.J3(lowerCase);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = r32Var.f;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    ry2 ry2Var = (ry2) obj2;
                    String str4 = ry2Var.a;
                    if (str4 == null) {
                        str4 = str3;
                    }
                    String lowerCase2 = str4.toLowerCase();
                    String lowerCase3 = hl.J3(ry2Var.a).toLowerCase();
                    String str5 = ry2Var.b;
                    if (str5 == null) {
                        str5 = str3;
                    }
                    String lowerCase4 = str5.toLowerCase();
                    String lowerCase5 = hl.J3(ry2Var.b).toLowerCase();
                    String str6 = ry2Var.c;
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
                    arrayList.add(ry2Var);
                    str3 = str;
                }
                hl.d3(new mv2(r32Var, arrayList, (byte) 4));
                return;
            case 4:
                r32 r32Var2 = (r32) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                vy2 vy2Var = (vy2) r32Var2.n;
                if (vy2Var.f) {
                    r32Var2.e = arrayList3;
                    if (vy2Var.e && (ra9Var = vy2Var.a) != null) {
                        xa9 adapter = ra9Var.getAdapter();
                        r32 r32Var3 = vy2Var.d;
                        if (adapter != r32Var3) {
                            vy2Var.a.setAdapter(r32Var3);
                            vy2Var.a.setFastScrollVisible(false);
                        }
                    }
                    r32Var2.f();
                    return;
                }
                return;
            case 5:
                ((iz2) this.b).b((String) this.c, Boolean.FALSE);
                return;
            case 6:
                hr2 hr2Var = ((iz2) ((bd1) this.b).f).d;
                String b = zz5.b(1024, (String) this.c);
                synchronized (((AtomicMarkableReference) hr2Var.h)) {
                    String str7 = (String) ((AtomicMarkableReference) hr2Var.h).getReference();
                    if (b == null) {
                        if (str7 == null) {
                            equals = true;
                        }
                    } else {
                        equals = b.equals(str7);
                    }
                    if (!equals) {
                        ((AtomicMarkableReference) hr2Var.h).set(b, true);
                        ((s03) ((wz6) hr2Var.b).c).a(new y1c(hr2Var, (byte) 13));
                        return;
                    }
                    return;
                }
            case 7:
                Throwable th = (Throwable) this.c;
                Map map = Collections.EMPTY_MAP;
                iz2 iz2Var = (iz2) ((bd1) this.b).f;
                Thread currentThread = Thread.currentThread();
                iz2Var.getClass();
                long currentTimeMillis = System.currentTimeMillis();
                r03 r03Var = iz2Var.n;
                if (r03Var == null || !r03Var.e.get()) {
                    long j2 = currentTimeMillis / 1000;
                    String e = iz2Var.e();
                    if (e == null) {
                        Log.w("FirebaseCrashlytics", "Tried to write a non-fatal exception while no session was open.", null);
                        return;
                    }
                    r54 r54Var = new r54(e, j2, map);
                    yda ydaVar = iz2Var.m;
                    String concat2 = "Persisting non-fatal event for session ".concat(e);
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", concat2, null);
                    }
                    ydaVar.g(th, currentThread, "error", r54Var, false);
                    return;
                }
                return;
            case 8:
                ((nx0) this.b).dismiss();
                n01.u((Context) this.c, "https://t.me/BotFather?start=deletebot");
                return;
            case 9:
                nu3 nu3Var = (nu3) this.b;
                TreeSet treeSet = (TreeSet) this.c;
                String charSequence = nu3Var.getText().toString();
                String str8 = "bot";
                str8 = (d13.a(charSequence, "bot") || d13.c(charSequence, treeSet) != null) ? "" : "";
                mu3 mu3Var = nu3Var.d;
                mu3Var.setRightText(str8);
                int M = hl.M(15.0f);
                if (TextUtils.isEmpty(str8)) {
                    f = 21.0f;
                } else {
                    f = 63.0f;
                }
                mu3Var.setPadding(0, M, hl.M(f), hl.M(15.0f));
                return;
            case 10:
                ef7.s1(((t13) this.b).a).Y3((TLRPC.Updates) this.c, false);
                return;
            case 11:
                ((s23) this.b).onResult((e23) this.c);
                return;
            case 12:
                n13 n13Var = (n13) this.c;
                s23 s23Var = ((b23) this.b).f;
                if (s23Var != null) {
                    s23Var.onResult(n13Var);
                    return;
                } else {
                    xt5.e("callback");
                    throw null;
                }
            case 13:
                ((s23) this.b).a((g13) this.c);
                return;
            case 14:
                i23 i23Var = (i23) this.b;
                TLObject tLObject = (TLObject) this.c;
                if (tLObject != null && (tLObject instanceof TL_phone.groupCallStreamRtmpUrl)) {
                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl = (TL_phone.groupCallStreamRtmpUrl) tLObject;
                    i23Var.W1 = groupcallstreamrtmpurl.url;
                    i23Var.X1 = groupcallstreamrtmpurl.key;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(i23Var.X1);
                    i23Var.Y1 = spannableStringBuilder;
                    ?? obj3 = new Object();
                    obj3.a |= 256;
                    obj3.b = 0;
                    obj3.c = spannableStringBuilder.length();
                    i23Var.Y1.setSpan(new qqb(obj3, 0), 0, i23Var.Y1.length(), 0);
                    i23Var.Z1.O(false);
                    return;
                }
                return;
            case 15:
                ((z23) this.b).e().a((pw4) this.c);
                return;
            case 16:
                ((z23) this.b).e().onResult((tw4) this.c);
                return;
            case 17:
                ((z23) this.b).e().a(((ec9) this.c).a);
                return;
            case 18:
                ((s23) this.b).a(this.c);
                return;
            case 19:
                e23 e23Var = (e23) this.c;
                s23 s23Var2 = ((g33) this.b).f;
                if (s23Var2 != null) {
                    s23Var2.onResult(e23Var);
                    return;
                } else {
                    xt5.e("callback");
                    throw null;
                }
            case 20:
                CredentialProviderPlayServicesImpl.runFallbackClearCredFlow$lambda$27$lambda$26$lambda$25$lambda$24((s23) this.b, (Exception) this.c);
                return;
            case 21:
                CredentialProviderPlayServicesImpl.onClearCredential$lambda$14$lambda$13$lambda$12((s23) this.b, (ec9) this.c);
                return;
            case 22:
                p53 p53Var = (p53) this.b;
                w79 w79Var = (w79) this.c;
                p53Var.l = true;
                p53Var.a.invalidate();
                w79Var.d1 = false;
                w79Var.invalidate();
                p53Var.c(true);
                return;
            case 23:
                x53 x53Var = (x53) this.b;
                qa qaVar = (qa) this.c;
                x53Var.getText().delete(x53Var.getText().getSpanStart(qaVar), x53Var.getText().getSpanEnd(qaVar));
                x53Var.setCursorVisible(true);
                x53Var.setLongClickable(true);
                return;
            case 24:
                b63 b63Var = (b63) this.b;
                Runnable runnable = (Runnable) this.c;
                Process.setThreadPriority(b63Var.c);
                StrictMode.ThreadPolicy threadPolicy = b63Var.d;
                if (threadPolicy != null) {
                    StrictMode.setThreadPolicy(threadPolicy);
                }
                runnable.run();
                return;
            case 25:
                v93 v93Var = (v93) this.b;
                ik6 ik6Var = (ik6) this.c;
                w93 w93Var = v93Var.U2;
                Activity parentActivity = w93Var.getParentActivity();
                m84 m84Var = w93Var.b;
                int m = ik6Var.m();
                if (ik6Var.m() == 1) {
                    j = ((TLRPC.Dialog) ik6Var.n(0)).id;
                } else {
                    j = 0;
                }
                e31.x(parentActivity, m84Var, m, j, xrb.v0(xrb.wj, v93Var.J0), xrb.v0(xrb.yj, v93Var.J0)).j();
                return;
            case 26:
                hb3 hb3Var = (hb3) this.b;
                np4 np4Var = (np4) this.c;
                ib3 ib3Var = hb3Var.d;
                if (ib3Var.F != 0 && !hb3Var.c) {
                    Looper looper = ib3Var.J;
                    looper.getClass();
                    hb3Var.b = ib3Var.b(looper, hb3Var.a, np4Var, false);
                    ib3Var.y.add(hb3Var);
                    return;
                }
                return;
            case 27:
                wb3 wb3Var = (wb3) this.b;
                Uri uri = (Uri) this.c;
                wb3Var.s = false;
                if (wb3Var.a.equals(wb3Var.y.I) || wb3Var.x) {
                    wb3Var.b(uri);
                    return;
                }
                return;
            case 28:
                e eVar = (e) this.c;
                md3 md3Var = (md3) ((kd3) this.b).c;
                md3Var.a();
                md3Var.c();
                int w0 = xrb.w0(null, xrb.q6, false);
                p59 p59Var = md3Var.d;
                p59Var.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
                boolean i1 = xrb.i1();
                pob pobVar = md3Var.e;
                if (i1) {
                    pobVar.p(xd6.M0(2131745186, null), p59Var, true);
                    pobVar.x += 2;
                } else {
                    pobVar.p(xd6.M0(2131745187, null), p59Var, true);
                    pobVar.x += 2;
                }
                xrb.K1(eVar);
                return;
            default:
                ((be3) ((vz6) this.b).c).i.a((fkc) this.c);
                return;
        }
    }

    public mv2(v93 v93Var, ik6 ik6Var, int i) {
        this.a = (byte) 25;
        this.b = v93Var;
        this.c = ik6Var;
    }

    public mv2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
