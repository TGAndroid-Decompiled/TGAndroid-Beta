package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class kib extends vy0 implements zu7 {
    public static final int T1 = 0;
    public boolean A1;
    public boolean B1;
    public int C1;
    public int D1;
    public boolean E1;
    public HashMap F1;
    public int G1;
    public final Paint H1;
    public ArrayList I1;
    public shb J1;
    public glc K1;
    public xhb L1;
    public glc M1;
    public rib N1;
    public final boolean O1;
    public boolean P1;
    public boolean Q1;
    public BitmapDrawable R1;
    public pib S1;
    public ts1 h1;
    public TLRPC.InputPeer i1;
    public final ArrayList j1;
    public final HashMap k1;
    public int l1;
    public final ArrayList m1;
    public final ArrayList n1;
    public final HashMap o1;
    public int p1;
    public final HashSet q1;
    public boolean r1;
    public boolean s1;
    public boolean t1;
    public boolean u1;
    public boolean v1;
    public boolean w1;
    public int x1;
    public int y1;
    public final ArrayList z1;

    public kib(Context context, int i, g83 g83Var) {
        super(1, (iwb) g83Var, context, true);
        boolean z;
        char c;
        boolean z2 = true;
        ArrayList arrayList = new ArrayList();
        this.j1 = arrayList;
        HashMap hashMap = new HashMap();
        this.k1 = hashMap;
        char c2 = 0;
        this.l1 = 0;
        ArrayList arrayList2 = new ArrayList();
        this.m1 = arrayList2;
        ArrayList arrayList3 = new ArrayList();
        this.n1 = arrayList3;
        HashMap hashMap2 = new HashMap();
        this.o1 = hashMap2;
        this.p1 = 0;
        this.q1 = new HashSet();
        this.r1 = true;
        this.s1 = true;
        this.t1 = false;
        this.u1 = true;
        this.v1 = true;
        this.w1 = false;
        this.x1 = 0;
        this.y1 = 1;
        this.z1 = new ArrayList();
        this.C1 = 1;
        this.D1 = 4;
        this.F1 = new HashMap();
        this.G1 = 86400;
        this.H1 = new Paint(1);
        this.O1 = true;
        this.P1 = false;
        this.G1 = i;
        String string = xi7.s1(this.a).a4.getString("story_prv_contacts", null);
        if (string != null) {
            String[] split = string.split(",");
            arrayList3.clear();
            for (String str : split) {
                try {
                    arrayList3.add(Long.valueOf(Long.parseLong(str)));
                } catch (Exception unused) {
                }
            }
        }
        String string2 = xi7.s1(this.a).a4.getString("story_prv_grpcontacts", null);
        if (string2 != null) {
            String[] split2 = string2.split(";");
            hashMap2.clear();
            int i2 = 0;
            while (i2 < split2.length) {
                String[] split3 = split2[i2].split(",");
                if (split3.length > 0) {
                    try {
                        long parseLong = Long.parseLong(split3[c2]);
                        z = z2;
                        ArrayList arrayList4 = new ArrayList();
                        c = c2;
                        for (int i3 = z; i3 < split3.length; i3++) {
                            arrayList4.add(Long.valueOf(Long.parseLong(split3[i3])));
                        }
                        hashMap2.put(Long.valueOf(parseLong), arrayList4);
                    } catch (Exception unused2) {
                    }
                    i2++;
                    c2 = c;
                    z2 = z;
                }
                z = z2;
                c = c2;
                i2++;
                c2 = c;
                z2 = z;
            }
        }
        boolean z3 = z2;
        ?? r23 = c2;
        String string3 = xi7.s1(this.a).a4.getString("story_prv_everyoneexcept", null);
        if (string3 != null) {
            String[] split4 = string3.split(",");
            arrayList.clear();
            for (int i4 = r23 == true ? 1 : 0; i4 < split4.length; i4++) {
                try {
                    arrayList.add(Long.valueOf(Long.parseLong(split4[i4])));
                } catch (Exception unused3) {
                }
            }
        }
        String string4 = xi7.s1(this.a).a4.getString("story_prv_grpeveryoneexcept", null);
        if (string4 != null) {
            String[] split5 = string4.split(";");
            hashMap.clear();
            for (int i5 = r23 == true ? 1 : 0; i5 < split5.length; i5++) {
                String[] split6 = split5[i5].split(",");
                if (split6.length > 0) {
                    try {
                        long parseLong2 = Long.parseLong(split6[r23 == true ? 1 : 0]);
                        ArrayList arrayList5 = new ArrayList();
                        for (int i6 = z3; i6 < split6.length; i6++) {
                            arrayList5.add(Long.valueOf(Long.parseLong(split6[i6])));
                        }
                        hashMap.put(Long.valueOf(parseLong2), arrayList5);
                    } catch (Exception unused4) {
                    }
                }
            }
        }
        String string5 = xi7.s1(this.a).a4.getString("story_prv_excluded", null);
        if (string5 != null) {
            String[] split7 = string5.split(",");
            arrayList2.clear();
            for (int i7 = r23 == true ? 1 : 0; i7 < split7.length; i7++) {
                try {
                    arrayList2.add(Long.valueOf(Long.parseLong(split7[i7])));
                } catch (Exception unused5) {
                }
            }
        }
        this.p1 = H0(arrayList3, hashMap2).size();
        this.l1 = H0(arrayList, hashMap).size();
        this.s1 = !xi7.s1(this.a).a4.getBoolean("story_noforwards", r23);
        this.t1 = xi7.s1(this.a).a4.getBoolean("story_keep", z3);
        F0(context);
        this.h1.setAdapter(new lhb(this, context, (byte) 0));
        ml7 a0 = ml7.a0(this.a);
        a0.a.b(new xdb(this, a0, (byte) 23));
        xi7.s1(this.a).O1().R();
        xi7.s1(this.a).O1().T();
    }

    public static HashSet H0(ArrayList arrayList, HashMap hashMap) {
        HashSet hashSet = new HashSet();
        if (arrayList != null) {
            hashSet.addAll(arrayList);
        }
        if (hashMap != null) {
            for (ArrayList arrayList2 : hashMap.values()) {
                hashSet.addAll(arrayList2);
            }
        }
        return hashSet;
    }

    @Override
    public final boolean A() {
        View currentView = this.h1.getCurrentView();
        if (currentView instanceof fib) {
            return ((fib) currentView).T;
        }
        return true;
    }

    public final void A0() {
        View[] viewPages;
        zhb zhbVar;
        for (View view : this.h1.getViewPages()) {
            if ((view instanceof fib) && (zhbVar = ((fib) view).y) != null) {
                bm.w1(zhbVar.b);
            }
        }
    }

    public final void B0(iib iibVar, Runnable runnable, boolean z) {
        ArrayList arrayList = new ArrayList();
        if (this.I1 != null) {
            xi7 s1 = xi7.s1(this.a);
            for (int i = 0; i < this.I1.size(); i++) {
                String str = (String) this.I1.get(i);
                TLObject c2 = s1.c2(str);
                if (c2 instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) c2;
                    TLRPC.User X1 = s1.X1(Long.valueOf(user.id));
                    if (X1 != null) {
                        user = X1;
                    }
                    if (!user.bot && !iibVar.b(user)) {
                        arrayList.add(str);
                    }
                }
            }
        }
        l61 l61Var = null;
        if (!arrayList.isEmpty() && !z) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (int i2 = 0; i2 < Math.min(2, arrayList.size()); i2++) {
                if (i2 > 0) {
                    spannableStringBuilder.append((CharSequence) ", ");
                }
                SpannableString spannableString = new SpannableString("@" + ((String) arrayList.get(i2)));
                spannableString.setSpan(new pgc(bm.o()), 0, spannableString.length(), 33);
                spannableStringBuilder.append((CharSequence) spannableString);
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, getContext());
            String M0 = kh6.M0(2131744076, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = bm.J2(kh6.M0(2131744075, null), spannableStringBuilder, "%s");
            alertDialog$Builder.j(kh6.M0(2131746411, null), new ic8(this, iibVar, runnable, (byte) 16));
            js8.y(null, 2131752563, alertDialog$Builder, null);
            return;
        }
        View view = this.h1.getViewPages()[0];
        if (view instanceof fib) {
            l61Var = ((fib) view).w;
        }
        if (l61Var != null) {
            l61Var.setLoading(true);
        }
        shb shbVar = this.J1;
        if (shbVar != null) {
            shbVar.d(iibVar, this.r1, this.s1, this.t1, this.w1, this.i1, this.x1, new xdb(l61Var, runnable, (byte) 25), new n7b(l61Var, (byte) 17));
        } else {
            runnable.run();
        }
    }

    public final ArrayList C0() {
        ArrayList D0 = D0();
        int i = 0;
        while (i < D0.size()) {
            TLObject tLObject = (TLObject) D0.get(i);
            if ((tLObject instanceof TLRPC.User) && !((TLRPC.User) tLObject).close_friend) {
                D0.remove(i);
                i--;
            }
            i++;
        }
        return D0;
    }

    public final ArrayList D0() {
        TLRPC.User X1;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = sx2.r(this.a).f0;
        if (arrayList2 == null || arrayList2.isEmpty()) {
            sx2.r(this.a).A(0L, false);
        }
        xi7 s1 = xi7.s1(this.a);
        if (arrayList2 != null) {
            for (int i = 0; i < arrayList2.size(); i++) {
                TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) arrayList2.get(i);
                if (tL_contact != null && (X1 = s1.X1(Long.valueOf(tL_contact.user_id))) != null && !bkc.D(X1) && !X1.bot && X1.id != 777000) {
                    arrayList.add(X1);
                }
            }
        }
        return arrayList;
    }

    public final int E0(TLRPC.Chat chat) {
        Integer num;
        int i;
        TLRPC.ChatFull N0 = xi7.s1(this.a).N0(chat.id);
        if (N0 != null && (i = N0.participants_count) > 0) {
            return i;
        }
        HashMap hashMap = this.F1;
        if (hashMap != null && (num = (Integer) hashMap.get(Long.valueOf(chat.id))) != null) {
            return num.intValue();
        }
        return chat.participants_count;
    }

    @Override
    public final void F() {
        dv7.f(this.a).n(this, dv7.N);
        dv7.f(this.a).n(this, dv7.d3);
        dv7.f(this.a).n(this, dv7.f3);
        super.F();
    }

    public final void F0(Context context) {
        e41.a(this.c, new zz((byte) 14));
        dv7.f(this.a).b(this, dv7.N);
        dv7.f(this.a).b(this, dv7.d3);
        dv7.f(this.a).b(this, dv7.f3);
        int i = nwb.h5;
        this.H1.setColor(nwb.w0(i, this.H0));
        I(i);
        this.b = new rhb(this, context);
        ts1 ts1Var = new ts1((byte) 8, context, this);
        this.h1 = ts1Var;
        int i2 = this.s0;
        ts1Var.setPadding(i2, 0, i2, 0);
        this.b.addView(this.h1, k1f.e(-1, -1, 119));
    }

    public final void G0(boolean z) {
        View[] viewPages;
        this.P1 = z;
        ts1 ts1Var = this.h1;
        if (ts1Var != null) {
            for (View view : ts1Var.getViewPages()) {
                if (view instanceof fib) {
                    fib fibVar = (fib) view;
                    fibVar.h(false);
                    fibVar.f(false);
                }
            }
        }
    }

    public final void I0(int i) {
        View[] viewPages;
        this.y1 = i;
        ts1 ts1Var = this.h1;
        if (ts1Var != null) {
            for (View view : ts1Var.getViewPages()) {
                if (view instanceof fib) {
                    ((fib) view).f(false);
                }
            }
        }
    }

    public final void J0(Bitmap bitmap) {
        BitmapDrawable bitmapDrawable;
        View[] viewPages;
        if (bitmap == null) {
            bitmapDrawable = null;
        } else {
            bitmapDrawable = new BitmapDrawable(bitmap);
        }
        this.R1 = bitmapDrawable;
        ts1 ts1Var = this.h1;
        if (ts1Var != null) {
            for (View view : ts1Var.getViewPages()) {
                if (view instanceof fib) {
                    fib fibVar = (fib) view;
                    fibVar.h(false);
                    fibVar.f(false);
                }
            }
        }
    }

    public final void K0() {
        this.A1 = true;
        View[] viewPages = this.h1.getViewPages();
        View view = viewPages[0];
        if (view instanceof fib) {
            fib fibVar = (fib) view;
            fibVar.b(fibVar.a);
        }
        View view2 = viewPages[1];
        if (view2 instanceof fib) {
            fib fibVar2 = (fib) view2;
            fibVar2.b(fibVar2.a);
        }
    }

    public final void L0(TLRPC.InputPeer inputPeer) {
        this.i1 = inputPeer;
        this.q1.clear();
        View[] viewPages = this.h1.getViewPages();
        View view = viewPages[0];
        if (view instanceof fib) {
            fib fibVar = (fib) view;
            fibVar.b(fibVar.a);
        }
        View view2 = viewPages[1];
        if (view2 instanceof fib) {
            fib fibVar2 = (fib) view2;
            fibVar2.b(fibVar2.a);
        }
    }

    public final void M0(iib iibVar) {
        if (iibVar != null) {
            HashMap hashMap = iibVar.d;
            int i = iibVar.a;
            ArrayList arrayList = iibVar.c;
            this.D1 = i;
            if (i == 2) {
                ArrayList arrayList2 = this.m1;
                arrayList2.clear();
                arrayList2.addAll(arrayList);
            } else if (i == 3) {
                ArrayList arrayList3 = this.n1;
                arrayList3.clear();
                arrayList3.addAll(arrayList);
                HashMap hashMap2 = this.o1;
                hashMap2.clear();
                hashMap2.putAll(hashMap);
                this.p1 = H0(arrayList3, hashMap2).size();
            } else if (i == 4) {
                ArrayList arrayList4 = this.j1;
                arrayList4.clear();
                arrayList4.addAll(arrayList);
                HashMap hashMap3 = this.k1;
                hashMap3.clear();
                hashMap3.putAll(hashMap);
                this.l1 = H0(arrayList4, hashMap3).size();
            }
            if (i == 5) {
                this.E1 = true;
                this.C1 = 5;
                ArrayList arrayList5 = this.z1;
                arrayList5.clear();
                arrayList5.addAll(iibVar.f);
                this.h1.setPosition(1);
            }
            View[] viewPages = this.h1.getViewPages();
            View view = viewPages[0];
            if (view instanceof fib) {
                fib fibVar = (fib) view;
                fibVar.b(fibVar.a);
            }
            View view2 = viewPages[1];
            if (view2 instanceof fib) {
                fib fibVar2 = (fib) view2;
                fibVar2.b(fibVar2.a);
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ts1 ts1Var = this.h1;
        if (ts1Var != null) {
            int i3 = 0;
            if (i == dv7.N) {
                View[] viewPages = ts1Var.getViewPages();
                View view = viewPages[0];
                if (view instanceof fib) {
                    ((fib) view).h(true);
                }
                View view2 = viewPages[1];
                if (view2 instanceof fib) {
                    ((fib) view2).h(true);
                }
            } else if (i == dv7.d3) {
                View[] viewPages2 = ts1Var.getViewPages();
                while (i3 < viewPages2.length) {
                    View view3 = viewPages2[i3];
                    if (view3 instanceof fib) {
                        fib fibVar = (fib) view3;
                        int i4 = fibVar.a;
                        if (i4 == 6) {
                            fibVar.a(true);
                        } else if (i4 == 0) {
                            fibVar.h(true);
                        }
                    }
                    i3++;
                }
            } else if (i == dv7.f3) {
                View[] viewPages3 = ts1Var.getViewPages();
                while (i3 < viewPages3.length) {
                    View view4 = viewPages3[i3];
                    if (view4 instanceof fib) {
                        fib fibVar2 = (fib) view4;
                        if (fibVar2.a == 0) {
                            fibVar2.h(true);
                        }
                    }
                    i3++;
                }
            }
        }
    }

    @Override
    public final void dismiss() {
        iib iibVar;
        iib iibVar2;
        glc glcVar = this.K1;
        ArrayList arrayList = this.m1;
        HashMap hashMap = this.k1;
        ArrayList arrayList2 = this.j1;
        HashMap hashMap2 = this.o1;
        ArrayList arrayList3 = this.n1;
        if (glcVar != null) {
            int i = this.D1;
            if (i == 3) {
                iibVar2 = new iib(this.D1, this.a, new ArrayList(H0(arrayList3, hashMap2)));
                ArrayList arrayList4 = iibVar2.c;
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
                HashMap hashMap3 = iibVar2.d;
                hashMap3.clear();
                hashMap3.putAll(hashMap2);
            } else if (i == 4) {
                iibVar2 = new iib(this.D1, this.a, new ArrayList(H0(arrayList2, hashMap)));
                ArrayList arrayList5 = iibVar2.c;
                arrayList5.clear();
                arrayList5.addAll(arrayList2);
                HashMap hashMap4 = iibVar2.d;
                hashMap4.clear();
                hashMap4.putAll(hashMap);
            } else {
                int i2 = this.a;
                if (i == 2) {
                    iibVar = new iib(i, i2, arrayList);
                } else {
                    iibVar = new iib(i, i2, (ArrayList) null);
                }
                iibVar2 = iibVar;
            }
            this.K1.a(iibVar2);
            this.K1 = null;
        }
        e41.h(this.c);
        StringBuilder sb = new StringBuilder();
        for (Map.Entry entry : hashMap2.entrySet()) {
            if (sb.length() > 0) {
                sb.append(";");
            }
            sb.append(entry.getKey());
            sb.append(",");
            sb.append(TextUtils.join(",", (Iterable) entry.getValue()));
        }
        StringBuilder sb2 = new StringBuilder();
        for (Map.Entry entry2 : hashMap.entrySet()) {
            if (sb2.length() > 0) {
                sb2.append(";");
            }
            sb2.append(entry2.getKey());
            sb2.append(",");
            sb2.append(TextUtils.join(",", (Iterable) entry2.getValue()));
        }
        xi7.s1(this.a).a4.edit().putString("story_prv_everyoneexcept", TextUtils.join(",", arrayList2)).putString("story_prv_grpeveryoneexcept", sb2.toString()).putString("story_prv_contacts", TextUtils.join(",", arrayList3)).putString("story_prv_grpcontacts", sb.toString()).putString("story_prv_excluded", TextUtils.join(",", arrayList)).putBoolean("story_noforwards", !this.s1).putBoolean("story_keep", this.t1).apply();
        super.dismiss();
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            this.H1.setColor(nwb.w0(nwb.h5, this.H0));
            ViewGroup viewGroup = this.b;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final void onBackPressed() {
        if (this.h1.getCurrentPosition() > 0) {
            A0();
            ts1 ts1Var = this.h1;
            ts1Var.E(ts1Var.getCurrentPosition() - 1);
            return;
        }
        super.onBackPressed();
    }

    public final void z0(boolean z) {
        View[] viewPages;
        this.u1 = z;
        ts1 ts1Var = this.h1;
        if (ts1Var != null) {
            for (View view : ts1Var.getViewPages()) {
                if (view instanceof fib) {
                    ((fib) view).f(false);
                }
            }
        }
    }

    public kib(Context context, iwb iwbVar) {
        super(1, iwbVar, context, true);
        this.j1 = new ArrayList();
        this.k1 = new HashMap();
        this.l1 = 0;
        this.m1 = new ArrayList();
        this.n1 = new ArrayList();
        this.o1 = new HashMap();
        this.p1 = 0;
        this.q1 = new HashSet();
        this.r1 = true;
        this.s1 = true;
        this.t1 = false;
        this.u1 = true;
        this.v1 = true;
        this.w1 = false;
        this.x1 = 0;
        this.y1 = 1;
        this.z1 = new ArrayList();
        this.C1 = 1;
        this.D1 = 4;
        this.F1 = new HashMap();
        this.G1 = 86400;
        this.H1 = new Paint(1);
        this.O1 = true;
        this.P1 = false;
        F0(context);
        this.h1.setAdapter(new lhb(this, context, (byte) 1));
    }
}
