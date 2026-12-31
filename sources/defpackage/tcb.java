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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class tcb extends sy0 implements ss7 {
    public static final int W1 = 0;
    public int A1;
    public int B1;
    public final ArrayList C1;
    public boolean D1;
    public boolean E1;
    public int F1;
    public int G1;
    public boolean H1;
    public HashMap I1;
    public int J1;
    public final Paint K1;
    public ArrayList L1;
    public bcb M1;
    public yjf N1;
    public fcb O1;
    public yjf P1;
    public ycb Q1;
    public final boolean R1;
    public boolean S1;
    public boolean T1;
    public BitmapDrawable U1;
    public xcb V1;
    public tr1 k1;
    public h4c l1;
    public final ArrayList m1;
    public final HashMap n1;
    public int o1;
    public final ArrayList p1;
    public final ArrayList q1;
    public final HashMap r1;
    public int s1;
    public final HashSet t1;
    public boolean u1;
    public boolean v1;
    public boolean w1;
    public boolean x1;
    public boolean y1;
    public boolean z1;

    public tcb(Context context, int i, j63 j63Var) {
        super(1, (wue) j63Var, context, true);
        boolean z;
        char c;
        boolean z2 = true;
        ArrayList arrayList = new ArrayList();
        this.m1 = arrayList;
        HashMap hashMap = new HashMap();
        this.n1 = hashMap;
        char c2 = 0;
        this.o1 = 0;
        ArrayList arrayList2 = new ArrayList();
        this.p1 = arrayList2;
        ArrayList arrayList3 = new ArrayList();
        this.q1 = arrayList3;
        HashMap hashMap2 = new HashMap();
        this.r1 = hashMap2;
        this.s1 = 0;
        this.t1 = new HashSet();
        this.u1 = true;
        this.v1 = true;
        this.w1 = false;
        this.x1 = true;
        this.y1 = true;
        this.z1 = false;
        this.A1 = 0;
        this.B1 = 1;
        this.C1 = new ArrayList();
        this.F1 = 1;
        this.G1 = 4;
        this.I1 = new HashMap();
        this.J1 = 86400;
        this.K1 = new Paint(1);
        this.R1 = true;
        this.S1 = false;
        this.J1 = i;
        String string = gg7.w1(this.a).d4.getString("story_prv_contacts", null);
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
        String string2 = gg7.w1(this.a).d4.getString("story_prv_grpcontacts", null);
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
        String string3 = gg7.w1(this.a).d4.getString("story_prv_everyoneexcept", null);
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
        String string4 = gg7.w1(this.a).d4.getString("story_prv_grpeveryoneexcept", null);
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
        String string5 = gg7.w1(this.a).d4.getString("story_prv_excluded", null);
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
        this.s1 = I0(arrayList3, hashMap2).size();
        this.o1 = I0(arrayList, hashMap).size();
        this.v1 = !gg7.w1(this.a).d4.getBoolean("story_noforwards", r23);
        this.w1 = gg7.w1(this.a).d4.getBoolean("story_keep", z3);
        F0(context);
        this.k1.setAdapter(new xbb(this, context, (byte) 0));
        wi7 c0 = wi7.c0(this.a);
        c0.a.b(new q8b(this, c0, (byte) 19));
        gg7.w1(this.a).S1().R();
        gg7.w1(this.a).S1().T();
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

    public final void A0() {
        View[] viewPages;
        hcb hcbVar;
        for (View view : this.k1.getViewPages()) {
            if ((view instanceof ncb) && (hcbVar = ((ncb) view).y) != null) {
                pm.x1(hcbVar.b);
            }
        }
    }

    public final void B0(rcb rcbVar, Runnable runnable, boolean z) {
        ArrayList arrayList = new ArrayList();
        if (this.L1 != null) {
            gg7 w1 = gg7.w1(this.a);
            for (int i = 0; i < this.L1.size(); i++) {
                String str = (String) this.L1.get(i);
                TLObject g2 = w1.g2(str);
                if (g2 instanceof s8d) {
                    s8d s8dVar = (s8d) g2;
                    s8d b2 = w1.b2(Long.valueOf(s8dVar.id));
                    if (b2 != null) {
                        s8dVar = b2;
                    }
                    if (!s8dVar.bot && !rcbVar.b(s8dVar)) {
                        arrayList.add(str);
                    }
                }
            }
        }
        k61 k61Var = null;
        if (!arrayList.isEmpty() && !z) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (int i2 = 0; i2 < Math.min(2, arrayList.size()); i2++) {
                if (i2 > 0) {
                    spannableStringBuilder.append((CharSequence) ", ");
                }
                SpannableString spannableString = new SpannableString("@" + ((String) arrayList.get(i2)));
                spannableString.setSpan(new xef(pm.o()), 0, spannableString.length(), 33);
                spannableStringBuilder.append((CharSequence) spannableString);
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
            String M0 = rf6.M0(2131743903, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = pm.L2(rf6.M0(2131743902, null), spannableStringBuilder, "%s");
            alertDialog$Builder.j(rf6.M0(2131746276, null), new da8(this, rcbVar, runnable, (byte) 16));
            qp8.z(null, 2131752532, alertDialog$Builder, null);
            return;
        }
        View view = this.k1.getViewPages()[0];
        if (view instanceof ncb) {
            k61Var = ((ncb) view).w;
        }
        if (k61Var != null) {
            k61Var.setLoading(true);
        }
        bcb bcbVar = this.M1;
        if (bcbVar != null) {
            bcbVar.c(rcbVar, this.u1, this.v1, this.w1, this.z1, this.l1, this.A1, new q8b(k61Var, runnable, (byte) 21), new jva(k61Var, (byte) 29));
        } else {
            runnable.run();
        }
    }

    @Override
    public final void C() {
        ws7.f(this.a).n(this, ws7.N);
        ws7.f(this.a).n(this, ws7.d3);
        ws7.f(this.a).n(this, ws7.f3);
        super.C();
    }

    public final ArrayList C0() {
        ArrayList D0 = D0();
        int i = 0;
        while (i < D0.size()) {
            TLObject tLObject = (TLObject) D0.get(i);
            if ((tLObject instanceof s8d) && !((s8d) tLObject).close_friend) {
                D0.remove(i);
                i--;
            }
            i++;
        }
        return D0;
    }

    public final ArrayList D0() {
        s8d b2;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = uv2.r(this.a).i0;
        if (arrayList2 == null || arrayList2.isEmpty()) {
            uv2.r(this.a).A(0L, false);
        }
        gg7 w1 = gg7.w1(this.a);
        if (arrayList2 != null) {
            for (int i = 0; i < arrayList2.size(); i++) {
                jub jubVar = (jub) arrayList2.get(i);
                if (jubVar != null && (b2 = w1.b2(Long.valueOf(jubVar.user_id))) != null && !iif.D(b2) && !b2.bot && b2.id != 777000) {
                    arrayList.add(b2);
                }
            }
        }
        return arrayList;
    }

    public final int E0(iqb iqbVar) {
        Integer num;
        int i;
        lqb P0 = gg7.w1(this.a).P0(iqbVar.id);
        if (P0 != null && (i = P0.participants_count) > 0) {
            return i;
        }
        HashMap hashMap = this.I1;
        if (hashMap != null && (num = (Integer) hashMap.get(Long.valueOf(iqbVar.id))) != null) {
            return num.intValue();
        }
        return iqbVar.participants_count;
    }

    public final void F0(Context context) {
        c41.a(this.c, new k00((byte) 14));
        ws7.f(this.a).b(this, ws7.N);
        ws7.f(this.a).b(this, ws7.d3);
        ws7.f(this.a).b(this, ws7.f3);
        int i = ave.b5;
        this.K1.setColor(ave.u0(i, this.K0));
        F(i);
        this.b = new acb(this, context);
        tr1 tr1Var = new tr1((byte) 10, context, this);
        this.k1 = tr1Var;
        int i2 = this.v0;
        tr1Var.setPadding(i2, 0, i2, 0);
        this.b.addView(this.k1, g2i.e(-1, -1, 119));
    }

    public final void H0(boolean z) {
        View[] viewPages;
        this.S1 = z;
        tr1 tr1Var = this.k1;
        if (tr1Var != null) {
            for (View view : tr1Var.getViewPages()) {
                if (view instanceof ncb) {
                    ncb ncbVar = (ncb) view;
                    ncbVar.h(false);
                    ncbVar.f(false);
                }
            }
        }
    }

    public final void J0(int i) {
        View[] viewPages;
        this.B1 = i;
        tr1 tr1Var = this.k1;
        if (tr1Var != null) {
            for (View view : tr1Var.getViewPages()) {
                if (view instanceof ncb) {
                    ((ncb) view).f(false);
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
        this.U1 = bitmapDrawable;
        tr1 tr1Var = this.k1;
        if (tr1Var != null) {
            for (View view : tr1Var.getViewPages()) {
                if (view instanceof ncb) {
                    ncb ncbVar = (ncb) view;
                    ncbVar.h(false);
                    ncbVar.f(false);
                }
            }
        }
    }

    public final void L0() {
        this.D1 = true;
        View[] viewPages = this.k1.getViewPages();
        View view = viewPages[0];
        if (view instanceof ncb) {
            ncb ncbVar = (ncb) view;
            ncbVar.b(ncbVar.a);
        }
        View view2 = viewPages[1];
        if (view2 instanceof ncb) {
            ncb ncbVar2 = (ncb) view2;
            ncbVar2.b(ncbVar2.a);
        }
    }

    public final void M0(h4c h4cVar) {
        this.l1 = h4cVar;
        this.t1.clear();
        View[] viewPages = this.k1.getViewPages();
        View view = viewPages[0];
        if (view instanceof ncb) {
            ncb ncbVar = (ncb) view;
            ncbVar.b(ncbVar.a);
        }
        View view2 = viewPages[1];
        if (view2 instanceof ncb) {
            ncb ncbVar2 = (ncb) view2;
            ncbVar2.b(ncbVar2.a);
        }
    }

    public final void N0(rcb rcbVar) {
        if (rcbVar != null) {
            HashMap hashMap = rcbVar.d;
            int i = rcbVar.a;
            ArrayList arrayList = rcbVar.c;
            this.G1 = i;
            if (i == 2) {
                ArrayList arrayList2 = this.p1;
                arrayList2.clear();
                arrayList2.addAll(arrayList);
            } else if (i == 3) {
                ArrayList arrayList3 = this.q1;
                arrayList3.clear();
                arrayList3.addAll(arrayList);
                HashMap hashMap2 = this.r1;
                hashMap2.clear();
                hashMap2.putAll(hashMap);
                this.s1 = I0(arrayList3, hashMap2).size();
            } else if (i == 4) {
                ArrayList arrayList4 = this.m1;
                arrayList4.clear();
                arrayList4.addAll(arrayList);
                HashMap hashMap3 = this.n1;
                hashMap3.clear();
                hashMap3.putAll(hashMap);
                this.o1 = I0(arrayList4, hashMap3).size();
            }
            if (i == 5) {
                this.H1 = true;
                this.F1 = 5;
                ArrayList arrayList5 = this.C1;
                arrayList5.clear();
                arrayList5.addAll(rcbVar.f);
                this.k1.setPosition(1);
            }
            View[] viewPages = this.k1.getViewPages();
            View view = viewPages[0];
            if (view instanceof ncb) {
                ncb ncbVar = (ncb) view;
                ncbVar.b(ncbVar.a);
            }
            View view2 = viewPages[1];
            if (view2 instanceof ncb) {
                ncb ncbVar2 = (ncb) view2;
                ncbVar2.b(ncbVar2.a);
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        tr1 tr1Var = this.k1;
        if (tr1Var != null) {
            int i3 = 0;
            if (i == ws7.N) {
                View[] viewPages = tr1Var.getViewPages();
                View view = viewPages[0];
                if (view instanceof ncb) {
                    ((ncb) view).h(true);
                }
                View view2 = viewPages[1];
                if (view2 instanceof ncb) {
                    ((ncb) view2).h(true);
                }
            } else if (i == ws7.d3) {
                View[] viewPages2 = tr1Var.getViewPages();
                while (i3 < viewPages2.length) {
                    View view3 = viewPages2[i3];
                    if (view3 instanceof ncb) {
                        ncb ncbVar = (ncb) view3;
                        int i4 = ncbVar.a;
                        if (i4 == 6) {
                            ncbVar.a(true);
                        } else if (i4 == 0) {
                            ncbVar.h(true);
                        }
                    }
                    i3++;
                }
            } else if (i == ws7.f3) {
                View[] viewPages3 = tr1Var.getViewPages();
                while (i3 < viewPages3.length) {
                    View view4 = viewPages3[i3];
                    if (view4 instanceof ncb) {
                        ncb ncbVar2 = (ncb) view4;
                        if (ncbVar2.a == 0) {
                            ncbVar2.h(true);
                        }
                    }
                    i3++;
                }
            }
        }
    }

    @Override
    public final void dismiss() {
        rcb rcbVar;
        rcb rcbVar2;
        yjf yjfVar = this.N1;
        ArrayList arrayList = this.p1;
        HashMap hashMap = this.n1;
        ArrayList arrayList2 = this.m1;
        HashMap hashMap2 = this.r1;
        ArrayList arrayList3 = this.q1;
        if (yjfVar != null) {
            int i = this.G1;
            if (i == 3) {
                rcbVar2 = new rcb(this.G1, this.a, new ArrayList(I0(arrayList3, hashMap2)));
                ArrayList arrayList4 = rcbVar2.c;
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
                HashMap hashMap3 = rcbVar2.d;
                hashMap3.clear();
                hashMap3.putAll(hashMap2);
            } else if (i == 4) {
                rcbVar2 = new rcb(this.G1, this.a, new ArrayList(I0(arrayList2, hashMap)));
                ArrayList arrayList5 = rcbVar2.c;
                arrayList5.clear();
                arrayList5.addAll(arrayList2);
                HashMap hashMap4 = rcbVar2.d;
                hashMap4.clear();
                hashMap4.putAll(hashMap);
            } else {
                int i2 = this.a;
                if (i == 2) {
                    rcbVar = new rcb(i, i2, arrayList);
                } else {
                    rcbVar = new rcb(i, i2, (ArrayList) null);
                }
                rcbVar2 = rcbVar;
            }
            this.N1.a(rcbVar2);
            this.N1 = null;
        }
        c41.h(this.c);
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
        gg7.w1(this.a).d4.edit().putString("story_prv_everyoneexcept", TextUtils.join(",", arrayList2)).putString("story_prv_grpeveryoneexcept", sb2.toString()).putString("story_prv_contacts", TextUtils.join(",", arrayList3)).putString("story_prv_grpcontacts", sb.toString()).putString("story_prv_excluded", TextUtils.join(",", arrayList)).putBoolean("story_noforwards", !this.v1).putBoolean("story_keep", this.w1).apply();
        super.dismiss();
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            this.K1.setColor(ave.u0(ave.b5, this.K0));
            ViewGroup viewGroup = this.b;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void onBackPressed() {
        if (this.k1.getCurrentPosition() > 0) {
            A0();
            tr1 tr1Var = this.k1;
            tr1Var.C(tr1Var.getCurrentPosition() - 1);
            return;
        }
        super.onBackPressed();
    }

    @Override
    public final boolean z() {
        View currentView = this.k1.getCurrentView();
        if (currentView instanceof ncb) {
            return ((ncb) currentView).W;
        }
        return true;
    }

    public final void z0(boolean z) {
        View[] viewPages;
        this.x1 = z;
        tr1 tr1Var = this.k1;
        if (tr1Var != null) {
            for (View view : tr1Var.getViewPages()) {
                if (view instanceof ncb) {
                    ((ncb) view).f(false);
                }
            }
        }
    }

    public tcb(Context context, wue wueVar) {
        super(1, wueVar, context, true);
        this.m1 = new ArrayList();
        this.n1 = new HashMap();
        this.o1 = 0;
        this.p1 = new ArrayList();
        this.q1 = new ArrayList();
        this.r1 = new HashMap();
        this.s1 = 0;
        this.t1 = new HashSet();
        this.u1 = true;
        this.v1 = true;
        this.w1 = false;
        this.x1 = true;
        this.y1 = true;
        this.z1 = false;
        this.A1 = 0;
        this.B1 = 1;
        this.C1 = new ArrayList();
        this.F1 = 1;
        this.G1 = 4;
        this.I1 = new HashMap();
        this.J1 = 86400;
        this.K1 = new Paint(1);
        this.R1 = true;
        this.S1 = false;
        F0(context);
        this.k1.setAdapter(new xbb(this, context, (byte) 1));
    }
}
