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
public final class bmb extends ry0 implements tw7 {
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
    public jlb J1;
    public cqc K1;
    public nlb L1;
    public cqc M1;
    public hmb N1;
    public final boolean O1;
    public boolean P1;
    public boolean Q1;
    public BitmapDrawable R1;
    public gmb S1;
    public ks1 h1;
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

    public bmb(Context context, int i, n83 n83Var) {
        super(1, (k0c) n83Var, context, true);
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
        String string = pk7.u1(this.a).a4.getString("story_prv_contacts", null);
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
        String string2 = pk7.u1(this.a).a4.getString("story_prv_grpcontacts", null);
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
        String string3 = pk7.u1(this.a).a4.getString("story_prv_everyoneexcept", null);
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
        String string4 = pk7.u1(this.a).a4.getString("story_prv_grpeveryoneexcept", null);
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
        String string5 = pk7.u1(this.a).a4.getString("story_prv_excluded", null);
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
        this.p1 = I0(arrayList3, hashMap2).size();
        this.l1 = I0(arrayList, hashMap).size();
        this.s1 = !pk7.u1(this.a).a4.getBoolean("story_noforwards", r23);
        this.t1 = pk7.u1(this.a).a4.getBoolean("story_keep", z3);
        G0(context);
        this.h1.setAdapter(new clb(this, context, (byte) 0));
        en7 a0 = en7.a0(this.a);
        a0.a.b(new ijb(this, a0, (byte) 5));
        pk7.u1(this.a).Q1().R();
        pk7.u1(this.a).Q1().T();
    }

    public static HashSet I0(ArrayList arrayList, HashMap hashMap) {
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
        if (currentView instanceof vlb) {
            return ((vlb) currentView).T;
        }
        return true;
    }

    public final void A0(boolean z) {
        View[] viewPages;
        this.u1 = z;
        ks1 ks1Var = this.h1;
        if (ks1Var != null) {
            for (View view : ks1Var.getViewPages()) {
                if (view instanceof vlb) {
                    ((vlb) view).f(false);
                }
            }
        }
    }

    public final void B0() {
        View[] viewPages;
        plb plbVar;
        for (View view : this.h1.getViewPages()) {
            if ((view instanceof vlb) && (plbVar = ((vlb) view).y) != null) {
                bm.x1(plbVar.b);
            }
        }
    }

    public final void C0(zlb zlbVar, Runnable runnable, boolean z) {
        ArrayList arrayList = new ArrayList();
        if (this.I1 != null) {
            pk7 u1 = pk7.u1(this.a);
            for (int i = 0; i < this.I1.size(); i++) {
                String str = (String) this.I1.get(i);
                TLObject e2 = u1.e2(str);
                if (e2 instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) e2;
                    TLRPC.User Z1 = u1.Z1(Long.valueOf(user.id));
                    if (Z1 != null) {
                        user = Z1;
                    }
                    if (!user.bot && !zlbVar.b(user)) {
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
                spannableString.setSpan(new vkc(bm.o()), 0, spannableString.length(), 33);
                spannableStringBuilder.append((CharSequence) spannableString);
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, getContext());
            String M0 = wi6.M0(2131743967, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = bm.K2(wi6.M0(2131743966, null), spannableStringBuilder, "%s");
            alertDialog$Builder.j(wi6.M0(2131746337, null), new ve8(this, zlbVar, runnable, (byte) 16));
            vu8.z(null, 2131752564, alertDialog$Builder, null);
            return;
        }
        View view = this.h1.getViewPages()[0];
        if (view instanceof vlb) {
            l61Var = ((vlb) view).w;
        }
        if (l61Var != null) {
            l61Var.setLoading(true);
        }
        jlb jlbVar = this.J1;
        if (jlbVar != null) {
            jlbVar.c(zlbVar, this.r1, this.s1, this.t1, this.w1, this.i1, this.x1, new ijb(l61Var, runnable, (byte) 7), new mcb(l61Var, (byte) 16));
        } else {
            runnable.run();
        }
    }

    public final ArrayList D0() {
        ArrayList E0 = E0();
        int i = 0;
        while (i < E0.size()) {
            TLObject tLObject = (TLObject) E0.get(i);
            if ((tLObject instanceof TLRPC.User) && !((TLRPC.User) tLObject).close_friend) {
                E0.remove(i);
                i--;
            }
            i++;
        }
        return E0;
    }

    @Override
    public final void E() {
        xw7.f(this.a).n(this, xw7.N);
        xw7.f(this.a).n(this, xw7.d3);
        xw7.f(this.a).n(this, xw7.f3);
        super.E();
    }

    public final ArrayList E0() {
        TLRPC.User Z1;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = yx2.r(this.a).f0;
        if (arrayList2 == null || arrayList2.isEmpty()) {
            yx2.r(this.a).A(0L, false);
        }
        pk7 u1 = pk7.u1(this.a);
        if (arrayList2 != null) {
            for (int i = 0; i < arrayList2.size(); i++) {
                TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) arrayList2.get(i);
                if (tL_contact != null && (Z1 = u1.Z1(Long.valueOf(tL_contact.user_id))) != null && !moc.D(Z1) && !Z1.bot && Z1.id != 777000) {
                    arrayList.add(Z1);
                }
            }
        }
        return arrayList;
    }

    public final int F0(TLRPC.Chat chat) {
        Integer num;
        int i;
        TLRPC.ChatFull N0 = pk7.u1(this.a).N0(chat.id);
        if (N0 != null && (i = N0.participants_count) > 0) {
            return i;
        }
        HashMap hashMap = this.F1;
        if (hashMap != null && (num = (Integer) hashMap.get(Long.valueOf(chat.id))) != null) {
            return num.intValue();
        }
        return chat.participants_count;
    }

    public final void G0(Context context) {
        b41.a(this.c, new a00((byte) 13));
        xw7.f(this.a).b(this, xw7.N);
        xw7.f(this.a).b(this, xw7.d3);
        xw7.f(this.a).b(this, xw7.f3);
        int i = p0c.b5;
        this.H1.setColor(p0c.u0(i, this.H0));
        H(i);
        this.b = new ilb(this, context);
        ks1 ks1Var = new ks1((byte) 8, context, this);
        this.h1 = ks1Var;
        int i2 = this.s0;
        ks1Var.setPadding(i2, 0, i2, 0);
        this.b.addView(this.h1, n6f.e(-1, -1, 119));
    }

    public final void H0(boolean z) {
        View[] viewPages;
        this.P1 = z;
        ks1 ks1Var = this.h1;
        if (ks1Var != null) {
            for (View view : ks1Var.getViewPages()) {
                if (view instanceof vlb) {
                    vlb vlbVar = (vlb) view;
                    vlbVar.h(false);
                    vlbVar.f(false);
                }
            }
        }
    }

    public final void J0(int i) {
        View[] viewPages;
        this.y1 = i;
        ks1 ks1Var = this.h1;
        if (ks1Var != null) {
            for (View view : ks1Var.getViewPages()) {
                if (view instanceof vlb) {
                    ((vlb) view).f(false);
                }
            }
        }
    }

    public final void K0(Bitmap bitmap) {
        BitmapDrawable bitmapDrawable;
        View[] viewPages;
        if (bitmap == null) {
            bitmapDrawable = null;
        } else {
            bitmapDrawable = new BitmapDrawable(bitmap);
        }
        this.R1 = bitmapDrawable;
        ks1 ks1Var = this.h1;
        if (ks1Var != null) {
            for (View view : ks1Var.getViewPages()) {
                if (view instanceof vlb) {
                    vlb vlbVar = (vlb) view;
                    vlbVar.h(false);
                    vlbVar.f(false);
                }
            }
        }
    }

    public final void L0() {
        this.A1 = true;
        View[] viewPages = this.h1.getViewPages();
        View view = viewPages[0];
        if (view instanceof vlb) {
            vlb vlbVar = (vlb) view;
            vlbVar.b(vlbVar.a);
        }
        View view2 = viewPages[1];
        if (view2 instanceof vlb) {
            vlb vlbVar2 = (vlb) view2;
            vlbVar2.b(vlbVar2.a);
        }
    }

    public final void M0(TLRPC.InputPeer inputPeer) {
        this.i1 = inputPeer;
        this.q1.clear();
        View[] viewPages = this.h1.getViewPages();
        View view = viewPages[0];
        if (view instanceof vlb) {
            vlb vlbVar = (vlb) view;
            vlbVar.b(vlbVar.a);
        }
        View view2 = viewPages[1];
        if (view2 instanceof vlb) {
            vlb vlbVar2 = (vlb) view2;
            vlbVar2.b(vlbVar2.a);
        }
    }

    public final void N0(zlb zlbVar) {
        if (zlbVar != null) {
            HashMap hashMap = zlbVar.d;
            int i = zlbVar.a;
            ArrayList arrayList = zlbVar.c;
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
                this.p1 = I0(arrayList3, hashMap2).size();
            } else if (i == 4) {
                ArrayList arrayList4 = this.j1;
                arrayList4.clear();
                arrayList4.addAll(arrayList);
                HashMap hashMap3 = this.k1;
                hashMap3.clear();
                hashMap3.putAll(hashMap);
                this.l1 = I0(arrayList4, hashMap3).size();
            }
            if (i == 5) {
                this.E1 = true;
                this.C1 = 5;
                ArrayList arrayList5 = this.z1;
                arrayList5.clear();
                arrayList5.addAll(zlbVar.f);
                this.h1.setPosition(1);
            }
            View[] viewPages = this.h1.getViewPages();
            View view = viewPages[0];
            if (view instanceof vlb) {
                vlb vlbVar = (vlb) view;
                vlbVar.b(vlbVar.a);
            }
            View view2 = viewPages[1];
            if (view2 instanceof vlb) {
                vlb vlbVar2 = (vlb) view2;
                vlbVar2.b(vlbVar2.a);
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ks1 ks1Var = this.h1;
        if (ks1Var != null) {
            int i3 = 0;
            if (i == xw7.N) {
                View[] viewPages = ks1Var.getViewPages();
                View view = viewPages[0];
                if (view instanceof vlb) {
                    ((vlb) view).h(true);
                }
                View view2 = viewPages[1];
                if (view2 instanceof vlb) {
                    ((vlb) view2).h(true);
                }
            } else if (i == xw7.d3) {
                View[] viewPages2 = ks1Var.getViewPages();
                while (i3 < viewPages2.length) {
                    View view3 = viewPages2[i3];
                    if (view3 instanceof vlb) {
                        vlb vlbVar = (vlb) view3;
                        int i4 = vlbVar.a;
                        if (i4 == 6) {
                            vlbVar.a(true);
                        } else if (i4 == 0) {
                            vlbVar.h(true);
                        }
                    }
                    i3++;
                }
            } else if (i == xw7.f3) {
                View[] viewPages3 = ks1Var.getViewPages();
                while (i3 < viewPages3.length) {
                    View view4 = viewPages3[i3];
                    if (view4 instanceof vlb) {
                        vlb vlbVar2 = (vlb) view4;
                        if (vlbVar2.a == 0) {
                            vlbVar2.h(true);
                        }
                    }
                    i3++;
                }
            }
        }
    }

    @Override
    public final void dismiss() {
        zlb zlbVar;
        zlb zlbVar2;
        cqc cqcVar = this.K1;
        ArrayList arrayList = this.m1;
        HashMap hashMap = this.k1;
        ArrayList arrayList2 = this.j1;
        HashMap hashMap2 = this.o1;
        ArrayList arrayList3 = this.n1;
        if (cqcVar != null) {
            int i = this.D1;
            if (i == 3) {
                zlbVar2 = new zlb(this.D1, this.a, new ArrayList(I0(arrayList3, hashMap2)));
                ArrayList arrayList4 = zlbVar2.c;
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
                HashMap hashMap3 = zlbVar2.d;
                hashMap3.clear();
                hashMap3.putAll(hashMap2);
            } else if (i == 4) {
                zlbVar2 = new zlb(this.D1, this.a, new ArrayList(I0(arrayList2, hashMap)));
                ArrayList arrayList5 = zlbVar2.c;
                arrayList5.clear();
                arrayList5.addAll(arrayList2);
                HashMap hashMap4 = zlbVar2.d;
                hashMap4.clear();
                hashMap4.putAll(hashMap);
            } else {
                int i2 = this.a;
                if (i == 2) {
                    zlbVar = new zlb(i, i2, arrayList);
                } else {
                    zlbVar = new zlb(i, i2, (ArrayList) null);
                }
                zlbVar2 = zlbVar;
            }
            this.K1.a(zlbVar2);
            this.K1 = null;
        }
        b41.h(this.c);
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
        pk7.u1(this.a).a4.edit().putString("story_prv_everyoneexcept", TextUtils.join(",", arrayList2)).putString("story_prv_grpeveryoneexcept", sb2.toString()).putString("story_prv_contacts", TextUtils.join(",", arrayList3)).putString("story_prv_grpcontacts", sb.toString()).putString("story_prv_excluded", TextUtils.join(",", arrayList)).putBoolean("story_noforwards", !this.s1).putBoolean("story_keep", this.t1).apply();
        super.dismiss();
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            this.H1.setColor(p0c.u0(p0c.b5, this.H0));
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
            B0();
            ks1 ks1Var = this.h1;
            ks1Var.E(ks1Var.getCurrentPosition() - 1);
            return;
        }
        super.onBackPressed();
    }

    public bmb(Context context, k0c k0cVar) {
        super(1, k0cVar, context, true);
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
        G0(context);
        this.h1.setAdapter(new clb(this, context, (byte) 1));
    }
}
