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
public final class udb extends nx0 implements hq7 {
    public static final int X1 = 0;
    public boolean A1;
    public int B1;
    public int C1;
    public final ArrayList D1;
    public boolean E1;
    public boolean F1;
    public int G1;
    public int H1;
    public boolean I1;
    public HashMap J1;
    public int K1;
    public final Paint L1;
    public ArrayList M1;
    public ddb N1;
    public ngc O1;
    public hdb P1;
    public ngc Q1;
    public aeb R1;
    public final boolean S1;
    public boolean T1;
    public boolean U1;
    public BitmapDrawable V1;
    public zdb W1;
    public kr1 l1;
    public TLRPC.InputPeer m1;
    public final ArrayList n1;
    public final HashMap o1;
    public int p1;
    public final ArrayList q1;
    public final ArrayList r1;
    public final HashMap s1;
    public int t1;
    public final HashSet u1;
    public boolean v1;
    public boolean w1;
    public boolean x1;
    public boolean y1;
    public boolean z1;

    public udb(Context context, int i, j63 j63Var) {
        super(1, (trb) j63Var, context, true);
        int i2;
        char c;
        int i3 = 1;
        ArrayList arrayList = new ArrayList();
        this.n1 = arrayList;
        HashMap hashMap = new HashMap();
        this.o1 = hashMap;
        char c2 = 0;
        this.p1 = 0;
        ArrayList arrayList2 = new ArrayList();
        this.q1 = arrayList2;
        ArrayList arrayList3 = new ArrayList();
        this.r1 = arrayList3;
        HashMap hashMap2 = new HashMap();
        this.s1 = hashMap2;
        this.t1 = 0;
        this.u1 = new HashSet();
        this.v1 = true;
        this.w1 = true;
        this.x1 = false;
        this.y1 = true;
        this.z1 = true;
        this.A1 = false;
        this.B1 = 0;
        this.C1 = 1;
        this.D1 = new ArrayList();
        this.G1 = 1;
        this.H1 = 4;
        this.J1 = new HashMap();
        this.K1 = 86400;
        this.L1 = new Paint(1);
        this.S1 = true;
        this.T1 = false;
        this.K1 = i;
        String string = ef7.s1(this.a).Y3.getString("story_prv_contacts", null);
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
        String string2 = ef7.s1(this.a).Y3.getString("story_prv_grpcontacts", null);
        if (string2 != null) {
            String[] split2 = string2.split(";");
            hashMap2.clear();
            int i4 = 0;
            while (i4 < split2.length) {
                String[] split3 = split2[i4].split(",");
                if (split3.length > 0) {
                    try {
                        long parseLong = Long.parseLong(split3[c2]);
                        i2 = i3;
                        ArrayList arrayList4 = new ArrayList();
                        c = c2;
                        for (int i5 = i2; i5 < split3.length; i5++) {
                            arrayList4.add(Long.valueOf(Long.parseLong(split3[i5])));
                        }
                        hashMap2.put(Long.valueOf(parseLong), arrayList4);
                    } catch (Exception unused2) {
                    }
                    i4++;
                    c2 = c;
                    i3 = i2;
                }
                i2 = i3;
                c = c2;
                i4++;
                c2 = c;
                i3 = i2;
            }
        }
        boolean z = i3;
        boolean z2 = c2;
        String string3 = ef7.s1(this.a).Y3.getString("story_prv_everyoneexcept", null);
        if (string3 != null) {
            String[] split4 = string3.split(",");
            arrayList.clear();
            for (int i6 = z2 ? 1 : 0; i6 < split4.length; i6++) {
                try {
                    arrayList.add(Long.valueOf(Long.parseLong(split4[i6])));
                } catch (Exception unused3) {
                }
            }
        }
        String string4 = ef7.s1(this.a).Y3.getString("story_prv_grpeveryoneexcept", null);
        if (string4 != null) {
            String[] split5 = string4.split(";");
            hashMap.clear();
            for (int i7 = z2 ? 1 : 0; i7 < split5.length; i7++) {
                String[] split6 = split5[i7].split(",");
                if (split6.length > 0) {
                    try {
                        long parseLong2 = Long.parseLong(split6[z2 ? 1 : 0]);
                        ArrayList arrayList5 = new ArrayList();
                        for (int i8 = z ? 1 : 0; i8 < split6.length; i8++) {
                            arrayList5.add(Long.valueOf(Long.parseLong(split6[i8])));
                        }
                        hashMap.put(Long.valueOf(parseLong2), arrayList5);
                    } catch (Exception unused4) {
                    }
                }
            }
        }
        String string5 = ef7.s1(this.a).Y3.getString("story_prv_excluded", null);
        if (string5 != null) {
            String[] split7 = string5.split(",");
            arrayList2.clear();
            for (int i9 = z2 ? 1 : 0; i9 < split7.length; i9++) {
                try {
                    arrayList2.add(Long.valueOf(Long.parseLong(split7[i9])));
                } catch (Exception unused5) {
                }
            }
        }
        this.t1 = N0(arrayList3, hashMap2).size();
        this.p1 = N0(arrayList, hashMap).size();
        this.w1 = !ef7.s1(this.a).Y3.getBoolean("story_noforwards", z2);
        this.x1 = ef7.s1(this.a).Y3.getBoolean("story_keep", z);
        L0(context);
        this.l1.setAdapter(new wcb(this, context, (byte) 0));
        uh7 a0 = uh7.a0(this.a);
        a0.a.c(new pcb(this, a0, z ? (byte) 1 : (byte) 0));
        ef7.s1(this.a).O1().R();
        ef7.s1(this.a).O1().T();
    }

    public static HashSet N0(ArrayList arrayList, HashMap hashMap) {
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
    public final boolean D() {
        View currentView = this.l1.getCurrentView();
        if (currentView instanceof pdb) {
            return ((pdb) currentView).T;
        }
        return true;
    }

    public final void F0(boolean z) {
        View[] viewPages;
        this.y1 = z;
        kr1 kr1Var = this.l1;
        if (kr1Var != null) {
            for (View view : kr1Var.getViewPages()) {
                if (view instanceof pdb) {
                    ((pdb) view).f(false);
                }
            }
        }
    }

    public final void G0() {
        View[] viewPages;
        jdb jdbVar;
        for (View view : this.l1.getViewPages()) {
            if ((view instanceof pdb) && (jdbVar = ((pdb) view).y) != null) {
                hl.u1(jdbVar.b);
            }
        }
    }

    @Override
    public final void H() {
        lq7.f(this.a).n(this, lq7.N);
        lq7.f(this.a).n(this, lq7.b3);
        lq7.f(this.a).n(this, lq7.d3);
        super.H();
    }

    public final void H0(sdb sdbVar, Runnable runnable, boolean z) {
        ArrayList arrayList = new ArrayList();
        if (this.M1 != null) {
            ef7 s1 = ef7.s1(this.a);
            for (int i = 0; i < this.M1.size(); i++) {
                String str = (String) this.M1.get(i);
                TLObject c2 = s1.c2(str);
                if (c2 instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) c2;
                    TLRPC.User X12 = s1.X1(Long.valueOf(user.id));
                    if (X12 != null) {
                        user = X12;
                    }
                    if (!user.bot && !sdbVar.b(user)) {
                        arrayList.add(str);
                    }
                }
            }
        }
        d51 d51Var = null;
        if (!arrayList.isEmpty() && !z) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (int i2 = 0; i2 < Math.min(2, arrayList.size()); i2++) {
                if (i2 > 0) {
                    spannableStringBuilder.append((CharSequence) ", ");
                }
                SpannableString spannableString = new SpannableString("@" + ((String) arrayList.get(i2)));
                spannableString.setSpan(new xbc(hl.o()), 0, spannableString.length(), 33);
                spannableStringBuilder.append((CharSequence) spannableString);
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.J0, getContext());
            String M0 = xd6.M0(2131744135, null);
            id idVar = alertDialog$Builder.a;
            idVar.S = M0;
            idVar.U = hl.H2(xd6.M0(2131744134, null), spannableStringBuilder, "%s");
            alertDialog$Builder.j(xd6.M0(2131746464, null), new u78(this, sdbVar, runnable, (byte) 16));
            tn8.y(null, 2131752562, alertDialog$Builder, null);
            return;
        }
        View view = this.l1.getViewPages()[0];
        if (view instanceof pdb) {
            d51Var = ((pdb) view).w;
        }
        if (d51Var != null) {
            d51Var.setLoading(true);
        }
        ddb ddbVar = this.N1;
        if (ddbVar != null) {
            ddbVar.c(sdbVar, this.v1, this.w1, this.x1, this.A1, this.m1, this.B1, new pcb(d51Var, runnable, (byte) 3), new qbb(d51Var, (byte) 3));
        } else {
            runnable.run();
        }
    }

    public final ArrayList I0() {
        ArrayList J0 = J0();
        int i = 0;
        while (i < J0.size()) {
            TLObject tLObject = (TLObject) J0.get(i);
            if ((tLObject instanceof TLRPC.User) && !((TLRPC.User) tLObject).close_friend) {
                J0.remove(i);
                i--;
            }
            i++;
        }
        return J0;
    }

    public final ArrayList J0() {
        TLRPC.User X12;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = wv2.r(this.a).f0;
        if (arrayList2 == null || arrayList2.isEmpty()) {
            wv2.r(this.a).A(0L, false);
        }
        ef7 s1 = ef7.s1(this.a);
        if (arrayList2 != null) {
            for (int i = 0; i < arrayList2.size(); i++) {
                TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) arrayList2.get(i);
                if (tL_contact != null && (X12 = s1.X1(Long.valueOf(tL_contact.user_id))) != null && !jfc.D(X12) && !X12.bot && X12.id != 777000) {
                    arrayList.add(X12);
                }
            }
        }
        return arrayList;
    }

    public final int K0(TLRPC.Chat chat) {
        Integer num;
        int i;
        TLRPC.ChatFull N0 = ef7.s1(this.a).N0(chat.id);
        if (N0 != null && (i = N0.participants_count) > 0) {
            return i;
        }
        HashMap hashMap = this.J1;
        if (hashMap != null && (num = (Integer) hashMap.get(Long.valueOf(chat.id))) != null) {
            return num.intValue();
        }
        return chat.participants_count;
    }

    public final void L0(Context context) {
        w21.a(this.c, new oy((byte) 13));
        lq7.f(this.a).b(this, lq7.N);
        lq7.f(this.a).b(this, lq7.b3);
        lq7.f(this.a).b(this, lq7.d3);
        int i = xrb.h5;
        this.L1.setColor(xrb.v0(i, this.J0));
        L(i);
        this.b = new cdb(this, context);
        kr1 kr1Var = new kr1((byte) 8, context, this);
        this.l1 = kr1Var;
        int i2 = this.u0;
        kr1Var.setPadding(i2, 0, i2, 0);
        this.b.addView(this.l1, rwe.e(-1, -1, 119));
    }

    public final void M0(boolean z) {
        View[] viewPages;
        this.T1 = z;
        kr1 kr1Var = this.l1;
        if (kr1Var != null) {
            for (View view : kr1Var.getViewPages()) {
                if (view instanceof pdb) {
                    pdb pdbVar = (pdb) view;
                    pdbVar.h(false);
                    pdbVar.f(false);
                }
            }
        }
    }

    public final void O0(int i) {
        View[] viewPages;
        this.C1 = i;
        kr1 kr1Var = this.l1;
        if (kr1Var != null) {
            for (View view : kr1Var.getViewPages()) {
                if (view instanceof pdb) {
                    ((pdb) view).f(false);
                }
            }
        }
    }

    public final void P0(Bitmap bitmap) {
        BitmapDrawable bitmapDrawable;
        View[] viewPages;
        if (bitmap == null) {
            bitmapDrawable = null;
        } else {
            bitmapDrawable = new BitmapDrawable(bitmap);
        }
        this.V1 = bitmapDrawable;
        kr1 kr1Var = this.l1;
        if (kr1Var != null) {
            for (View view : kr1Var.getViewPages()) {
                if (view instanceof pdb) {
                    pdb pdbVar = (pdb) view;
                    pdbVar.h(false);
                    pdbVar.f(false);
                }
            }
        }
    }

    public final void Q0() {
        this.E1 = true;
        View[] viewPages = this.l1.getViewPages();
        View view = viewPages[0];
        if (view instanceof pdb) {
            pdb pdbVar = (pdb) view;
            pdbVar.b(pdbVar.a);
        }
        View view2 = viewPages[1];
        if (view2 instanceof pdb) {
            pdb pdbVar2 = (pdb) view2;
            pdbVar2.b(pdbVar2.a);
        }
    }

    public final void R0(TLRPC.InputPeer inputPeer) {
        this.m1 = inputPeer;
        this.u1.clear();
        View[] viewPages = this.l1.getViewPages();
        View view = viewPages[0];
        if (view instanceof pdb) {
            pdb pdbVar = (pdb) view;
            pdbVar.b(pdbVar.a);
        }
        View view2 = viewPages[1];
        if (view2 instanceof pdb) {
            pdb pdbVar2 = (pdb) view2;
            pdbVar2.b(pdbVar2.a);
        }
    }

    public final void S0(sdb sdbVar) {
        if (sdbVar != null) {
            HashMap hashMap = sdbVar.d;
            int i = sdbVar.a;
            ArrayList arrayList = sdbVar.c;
            this.H1 = i;
            if (i == 2) {
                ArrayList arrayList2 = this.q1;
                arrayList2.clear();
                arrayList2.addAll(arrayList);
            } else if (i == 3) {
                ArrayList arrayList3 = this.r1;
                arrayList3.clear();
                arrayList3.addAll(arrayList);
                HashMap hashMap2 = this.s1;
                hashMap2.clear();
                hashMap2.putAll(hashMap);
                this.t1 = N0(arrayList3, hashMap2).size();
            } else if (i == 4) {
                ArrayList arrayList4 = this.n1;
                arrayList4.clear();
                arrayList4.addAll(arrayList);
                HashMap hashMap3 = this.o1;
                hashMap3.clear();
                hashMap3.putAll(hashMap);
                this.p1 = N0(arrayList4, hashMap3).size();
            }
            if (i == 5) {
                this.I1 = true;
                this.G1 = 5;
                ArrayList arrayList5 = this.D1;
                arrayList5.clear();
                arrayList5.addAll(sdbVar.f);
                this.l1.setPosition(1);
            }
            View[] viewPages = this.l1.getViewPages();
            View view = viewPages[0];
            if (view instanceof pdb) {
                pdb pdbVar = (pdb) view;
                pdbVar.b(pdbVar.a);
            }
            View view2 = viewPages[1];
            if (view2 instanceof pdb) {
                pdb pdbVar2 = (pdb) view2;
                pdbVar2.b(pdbVar2.a);
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        kr1 kr1Var = this.l1;
        if (kr1Var != null) {
            int i3 = 0;
            if (i == lq7.N) {
                View[] viewPages = kr1Var.getViewPages();
                View view = viewPages[0];
                if (view instanceof pdb) {
                    ((pdb) view).h(true);
                }
                View view2 = viewPages[1];
                if (view2 instanceof pdb) {
                    ((pdb) view2).h(true);
                }
            } else if (i == lq7.b3) {
                View[] viewPages2 = kr1Var.getViewPages();
                while (i3 < viewPages2.length) {
                    View view3 = viewPages2[i3];
                    if (view3 instanceof pdb) {
                        pdb pdbVar = (pdb) view3;
                        int i4 = pdbVar.a;
                        if (i4 == 6) {
                            pdbVar.a(true);
                        } else if (i4 == 0) {
                            pdbVar.h(true);
                        }
                    }
                    i3++;
                }
            } else if (i == lq7.d3) {
                View[] viewPages3 = kr1Var.getViewPages();
                while (i3 < viewPages3.length) {
                    View view4 = viewPages3[i3];
                    if (view4 instanceof pdb) {
                        pdb pdbVar2 = (pdb) view4;
                        if (pdbVar2.a == 0) {
                            pdbVar2.h(true);
                        }
                    }
                    i3++;
                }
            }
        }
    }

    @Override
    public final void dismiss() {
        sdb sdbVar;
        sdb sdbVar2;
        ngc ngcVar = this.O1;
        ArrayList arrayList = this.q1;
        HashMap hashMap = this.o1;
        ArrayList arrayList2 = this.n1;
        HashMap hashMap2 = this.s1;
        ArrayList arrayList3 = this.r1;
        if (ngcVar != null) {
            int i = this.H1;
            if (i == 3) {
                sdbVar2 = new sdb(this.H1, this.a, new ArrayList(N0(arrayList3, hashMap2)));
                ArrayList arrayList4 = sdbVar2.c;
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
                HashMap hashMap3 = sdbVar2.d;
                hashMap3.clear();
                hashMap3.putAll(hashMap2);
            } else if (i == 4) {
                sdbVar2 = new sdb(this.H1, this.a, new ArrayList(N0(arrayList2, hashMap)));
                ArrayList arrayList5 = sdbVar2.c;
                arrayList5.clear();
                arrayList5.addAll(arrayList2);
                HashMap hashMap4 = sdbVar2.d;
                hashMap4.clear();
                hashMap4.putAll(hashMap);
            } else {
                int i2 = this.a;
                if (i == 2) {
                    sdbVar = new sdb(i, i2, arrayList);
                } else {
                    sdbVar = new sdb(i, i2, (ArrayList) null);
                }
                sdbVar2 = sdbVar;
            }
            this.O1.a(sdbVar2);
            this.O1 = null;
        }
        w21.h(this.c);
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
        ef7.s1(this.a).Y3.edit().putString("story_prv_everyoneexcept", TextUtils.join(",", arrayList2)).putString("story_prv_grpeveryoneexcept", sb2.toString()).putString("story_prv_contacts", TextUtils.join(",", arrayList3)).putString("story_prv_grpcontacts", sb.toString()).putString("story_prv_excluded", TextUtils.join(",", arrayList)).putBoolean("story_noforwards", !this.w1).putBoolean("story_keep", this.x1).apply();
        super.dismiss();
    }

    @Override
    public final void onBackPressed() {
        if (this.l1.getCurrentPosition() > 0) {
            G0();
            kr1 kr1Var = this.l1;
            kr1Var.F(kr1Var.getCurrentPosition() - 1);
            return;
        }
        super.onBackPressed();
    }

    @Override
    public final void q0() {
        super.q0();
        try {
            this.L1.setColor(xrb.v0(xrb.h5, this.J0));
            ViewGroup viewGroup = this.b;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    public udb(Context context, trb trbVar) {
        super(1, trbVar, context, true);
        this.n1 = new ArrayList();
        this.o1 = new HashMap();
        this.p1 = 0;
        this.q1 = new ArrayList();
        this.r1 = new ArrayList();
        this.s1 = new HashMap();
        this.t1 = 0;
        this.u1 = new HashSet();
        this.v1 = true;
        this.w1 = true;
        this.x1 = false;
        this.y1 = true;
        this.z1 = true;
        this.A1 = false;
        this.B1 = 0;
        this.C1 = 1;
        this.D1 = new ArrayList();
        this.G1 = 1;
        this.H1 = 4;
        this.J1 = new HashMap();
        this.K1 = 86400;
        this.L1 = new Paint(1);
        this.S1 = true;
        this.T1 = false;
        L0(context);
        this.l1.setAdapter(new wcb(this, context, (byte) 1));
    }
}
