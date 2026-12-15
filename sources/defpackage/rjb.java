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
public final class rjb extends vy0 implements kv7 {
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
    public zib J1;
    public qmc K1;
    public djb L1;
    public qmc M1;
    public xjb N1;
    public final boolean O1;
    public boolean P1;
    public boolean Q1;
    public BitmapDrawable R1;
    public wjb S1;
    public rs1 h1;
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

    public rjb(Context context, int i, s83 s83Var) {
        super(1, (rxb) s83Var, context, true);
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
        String string = ij7.s1(this.a).a4.getString("story_prv_contacts", null);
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
        String string2 = ij7.s1(this.a).a4.getString("story_prv_grpcontacts", null);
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
        String string3 = ij7.s1(this.a).a4.getString("story_prv_everyoneexcept", null);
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
        String string4 = ij7.s1(this.a).a4.getString("story_prv_grpeveryoneexcept", null);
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
        String string5 = ij7.s1(this.a).a4.getString("story_prv_excluded", null);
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
        this.s1 = !ij7.s1(this.a).a4.getBoolean("story_noforwards", r23);
        this.t1 = ij7.s1(this.a).a4.getBoolean("story_keep", z3);
        F0(context);
        this.h1.setAdapter(new sib(this, context, (byte) 0));
        wl7 a0 = wl7.a0(this.a);
        a0.a.b(new efb(this, a0, (byte) 23));
        ij7.s1(this.a).O1().R();
        ij7.s1(this.a).O1().T();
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
        if (currentView instanceof ljb) {
            return ((ljb) currentView).T;
        }
        return true;
    }

    public final void A0() {
        View[] viewPages;
        fjb fjbVar;
        for (View view : this.h1.getViewPages()) {
            if ((view instanceof ljb) && (fjbVar = ((ljb) view).y) != null) {
                bm.w1(fjbVar.b);
            }
        }
    }

    public final void B0(pjb pjbVar, Runnable runnable, boolean z) {
        ArrayList arrayList = new ArrayList();
        if (this.I1 != null) {
            ij7 s1 = ij7.s1(this.a);
            for (int i = 0; i < this.I1.size(); i++) {
                String str = (String) this.I1.get(i);
                TLObject c2 = s1.c2(str);
                if (c2 instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) c2;
                    TLRPC.User X1 = s1.X1(Long.valueOf(user.id));
                    if (X1 != null) {
                        user = X1;
                    }
                    if (!user.bot && !pjbVar.b(user)) {
                        arrayList.add(str);
                    }
                }
            }
        }
        o61 o61Var = null;
        if (!arrayList.isEmpty() && !z) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (int i2 = 0; i2 < Math.min(2, arrayList.size()); i2++) {
                if (i2 > 0) {
                    spannableStringBuilder.append((CharSequence) ", ");
                }
                SpannableString spannableString = new SpannableString("@" + ((String) arrayList.get(i2)));
                spannableString.setSpan(new whc(bm.o()), 0, spannableString.length(), 33);
                spannableStringBuilder.append((CharSequence) spannableString);
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, getContext());
            String M0 = fi6.M0(2131744046, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = bm.J2(fi6.M0(2131744045, null), spannableStringBuilder, "%s");
            alertDialog$Builder.j(fi6.M0(2131746387, null), new bd8(this, pjbVar, runnable, (byte) 16));
            zs8.z(null, 2131752564, alertDialog$Builder, null);
            return;
        }
        View view = this.h1.getViewPages()[0];
        if (view instanceof ljb) {
            o61Var = ((ljb) view).w;
        }
        if (o61Var != null) {
            o61Var.setLoading(true);
        }
        zib zibVar = this.J1;
        if (zibVar != null) {
            zibVar.c(pjbVar, this.r1, this.s1, this.t1, this.w1, this.i1, this.x1, new efb(o61Var, runnable, (byte) 25), new u8b(o61Var, (byte) 18));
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
        ArrayList arrayList2 = by2.r(this.a).f0;
        if (arrayList2 == null || arrayList2.isEmpty()) {
            by2.r(this.a).A(0L, false);
        }
        ij7 s1 = ij7.s1(this.a);
        if (arrayList2 != null) {
            for (int i = 0; i < arrayList2.size(); i++) {
                TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) arrayList2.get(i);
                if (tL_contact != null && (X1 = s1.X1(Long.valueOf(tL_contact.user_id))) != null && !klc.D(X1) && !X1.bot && X1.id != 777000) {
                    arrayList.add(X1);
                }
            }
        }
        return arrayList;
    }

    @Override
    public final void E() {
        ov7.f(this.a).n(this, ov7.N);
        ov7.f(this.a).n(this, ov7.d3);
        ov7.f(this.a).n(this, ov7.f3);
        super.E();
    }

    public final int E0(TLRPC.Chat chat) {
        Integer num;
        int i;
        TLRPC.ChatFull N0 = ij7.s1(this.a).N0(chat.id);
        if (N0 != null && (i = N0.participants_count) > 0) {
            return i;
        }
        HashMap hashMap = this.F1;
        if (hashMap != null && (num = (Integer) hashMap.get(Long.valueOf(chat.id))) != null) {
            return num.intValue();
        }
        return chat.participants_count;
    }

    public final void F0(Context context) {
        e41.a(this.c, new zz((byte) 14));
        ov7.f(this.a).b(this, ov7.N);
        ov7.f(this.a).b(this, ov7.d3);
        ov7.f(this.a).b(this, ov7.f3);
        int i = vxb.b5;
        this.H1.setColor(vxb.u0(i, this.H0));
        I(i);
        this.b = new yib(this, context);
        rs1 rs1Var = new rs1((byte) 8, context, this);
        this.h1 = rs1Var;
        int i2 = this.s0;
        rs1Var.setPadding(i2, 0, i2, 0);
        this.b.addView(this.h1, x2f.e(-1, -1, 119));
    }

    public final void G0(boolean z) {
        View[] viewPages;
        this.P1 = z;
        rs1 rs1Var = this.h1;
        if (rs1Var != null) {
            for (View view : rs1Var.getViewPages()) {
                if (view instanceof ljb) {
                    ljb ljbVar = (ljb) view;
                    ljbVar.h(false);
                    ljbVar.f(false);
                }
            }
        }
    }

    public final void I0(int i) {
        View[] viewPages;
        this.y1 = i;
        rs1 rs1Var = this.h1;
        if (rs1Var != null) {
            for (View view : rs1Var.getViewPages()) {
                if (view instanceof ljb) {
                    ((ljb) view).f(false);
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
        rs1 rs1Var = this.h1;
        if (rs1Var != null) {
            for (View view : rs1Var.getViewPages()) {
                if (view instanceof ljb) {
                    ljb ljbVar = (ljb) view;
                    ljbVar.h(false);
                    ljbVar.f(false);
                }
            }
        }
    }

    public final void K0() {
        this.A1 = true;
        View[] viewPages = this.h1.getViewPages();
        View view = viewPages[0];
        if (view instanceof ljb) {
            ljb ljbVar = (ljb) view;
            ljbVar.b(ljbVar.a);
        }
        View view2 = viewPages[1];
        if (view2 instanceof ljb) {
            ljb ljbVar2 = (ljb) view2;
            ljbVar2.b(ljbVar2.a);
        }
    }

    public final void L0(TLRPC.InputPeer inputPeer) {
        this.i1 = inputPeer;
        this.q1.clear();
        View[] viewPages = this.h1.getViewPages();
        View view = viewPages[0];
        if (view instanceof ljb) {
            ljb ljbVar = (ljb) view;
            ljbVar.b(ljbVar.a);
        }
        View view2 = viewPages[1];
        if (view2 instanceof ljb) {
            ljb ljbVar2 = (ljb) view2;
            ljbVar2.b(ljbVar2.a);
        }
    }

    public final void M0(pjb pjbVar) {
        if (pjbVar != null) {
            HashMap hashMap = pjbVar.d;
            int i = pjbVar.a;
            ArrayList arrayList = pjbVar.c;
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
                arrayList5.addAll(pjbVar.f);
                this.h1.setPosition(1);
            }
            View[] viewPages = this.h1.getViewPages();
            View view = viewPages[0];
            if (view instanceof ljb) {
                ljb ljbVar = (ljb) view;
                ljbVar.b(ljbVar.a);
            }
            View view2 = viewPages[1];
            if (view2 instanceof ljb) {
                ljb ljbVar2 = (ljb) view2;
                ljbVar2.b(ljbVar2.a);
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        rs1 rs1Var = this.h1;
        if (rs1Var != null) {
            int i3 = 0;
            if (i == ov7.N) {
                View[] viewPages = rs1Var.getViewPages();
                View view = viewPages[0];
                if (view instanceof ljb) {
                    ((ljb) view).h(true);
                }
                View view2 = viewPages[1];
                if (view2 instanceof ljb) {
                    ((ljb) view2).h(true);
                }
            } else if (i == ov7.d3) {
                View[] viewPages2 = rs1Var.getViewPages();
                while (i3 < viewPages2.length) {
                    View view3 = viewPages2[i3];
                    if (view3 instanceof ljb) {
                        ljb ljbVar = (ljb) view3;
                        int i4 = ljbVar.a;
                        if (i4 == 6) {
                            ljbVar.a(true);
                        } else if (i4 == 0) {
                            ljbVar.h(true);
                        }
                    }
                    i3++;
                }
            } else if (i == ov7.f3) {
                View[] viewPages3 = rs1Var.getViewPages();
                while (i3 < viewPages3.length) {
                    View view4 = viewPages3[i3];
                    if (view4 instanceof ljb) {
                        ljb ljbVar2 = (ljb) view4;
                        if (ljbVar2.a == 0) {
                            ljbVar2.h(true);
                        }
                    }
                    i3++;
                }
            }
        }
    }

    @Override
    public final void dismiss() {
        pjb pjbVar;
        pjb pjbVar2;
        qmc qmcVar = this.K1;
        ArrayList arrayList = this.m1;
        HashMap hashMap = this.k1;
        ArrayList arrayList2 = this.j1;
        HashMap hashMap2 = this.o1;
        ArrayList arrayList3 = this.n1;
        if (qmcVar != null) {
            int i = this.D1;
            if (i == 3) {
                pjbVar2 = new pjb(this.D1, this.a, new ArrayList(H0(arrayList3, hashMap2)));
                ArrayList arrayList4 = pjbVar2.c;
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
                HashMap hashMap3 = pjbVar2.d;
                hashMap3.clear();
                hashMap3.putAll(hashMap2);
            } else if (i == 4) {
                pjbVar2 = new pjb(this.D1, this.a, new ArrayList(H0(arrayList2, hashMap)));
                ArrayList arrayList5 = pjbVar2.c;
                arrayList5.clear();
                arrayList5.addAll(arrayList2);
                HashMap hashMap4 = pjbVar2.d;
                hashMap4.clear();
                hashMap4.putAll(hashMap);
            } else {
                int i2 = this.a;
                if (i == 2) {
                    pjbVar = new pjb(i, i2, arrayList);
                } else {
                    pjbVar = new pjb(i, i2, (ArrayList) null);
                }
                pjbVar2 = pjbVar;
            }
            this.K1.a(pjbVar2);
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
        ij7.s1(this.a).a4.edit().putString("story_prv_everyoneexcept", TextUtils.join(",", arrayList2)).putString("story_prv_grpeveryoneexcept", sb2.toString()).putString("story_prv_contacts", TextUtils.join(",", arrayList3)).putString("story_prv_grpcontacts", sb.toString()).putString("story_prv_excluded", TextUtils.join(",", arrayList)).putBoolean("story_noforwards", !this.s1).putBoolean("story_keep", this.t1).apply();
        super.dismiss();
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            this.H1.setColor(vxb.u0(vxb.b5, this.H0));
            ViewGroup viewGroup = this.b;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void onBackPressed() {
        if (this.h1.getCurrentPosition() > 0) {
            A0();
            rs1 rs1Var = this.h1;
            rs1Var.E(rs1Var.getCurrentPosition() - 1);
            return;
        }
        super.onBackPressed();
    }

    public final void z0(boolean z) {
        View[] viewPages;
        this.u1 = z;
        rs1 rs1Var = this.h1;
        if (rs1Var != null) {
            for (View view : rs1Var.getViewPages()) {
                if (view instanceof ljb) {
                    ((ljb) view).f(false);
                }
            }
        }
    }

    public rjb(Context context, rxb rxbVar) {
        super(1, rxbVar, context, true);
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
        this.h1.setAdapter(new sib(this, context, (byte) 1));
    }
}
