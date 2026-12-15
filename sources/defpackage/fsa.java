package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class fsa extends fg9 {
    public int F;
    public final tsa H;
    public final Context c;
    public final int d;
    public boolean r;
    public String x;
    public ae9 y;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public boolean s = false;
    public int w = 0;
    public int E = -1;
    public final bfa G = new bfa(this, (byte) 13);

    public fsa(tsa tsaVar, Context context) {
        this.H = tsaVar;
        this.c = context;
        this.d = tsaVar.y1.getCurrentAccount();
        C(true);
    }

    @Override
    public final boolean D(hh9 hh9Var) {
        return true;
    }

    public final void E(ae9 ae9Var, String str) {
        long j;
        String str2;
        if (TextUtils.equals(str, this.x)) {
            ae9 ae9Var2 = this.y;
            if (ae9Var2 == null) {
                if (ae9Var == null) {
                    return;
                }
            } else if (ae9Var2.equals(ae9Var)) {
                return;
            }
        }
        this.x = str;
        this.y = ae9Var;
        int i = this.E;
        int i2 = this.d;
        if (i >= 0) {
            ConnectionsManager.getInstance(i2).cancelRequest(this.E, true);
            this.E = -1;
        }
        this.n.clear();
        this.h.clear();
        this.f.clear();
        int i3 = 0;
        this.w = 0;
        this.s = false;
        this.r = true;
        ArrayList arrayList = this.e;
        arrayList.clear();
        if (this.y == null) {
            n2a F1 = oj7.s1(i2).F1();
            int i4 = F1.a;
            ArrayList arrayList2 = F1.j;
            ArrayList arrayList3 = new ArrayList();
            if (!TextUtils.isEmpty(str)) {
                String L3 = bm.L3(str.toLowerCase());
                for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                    m2a m2aVar = (m2a) arrayList2.get(i5);
                    long j2 = m2aVar.a;
                    String str3 = null;
                    if (j2 == 2666000) {
                        str2 = ki6.M0(2131754237, null);
                    } else if (j2 == ilc.h(i4).e()) {
                        str2 = ki6.M0(2131748014, null);
                        str3 = ki6.M0(2131745541, null);
                    } else if (m2aVar.a >= 0) {
                        str2 = wlc.r(oj7.s1(i4).X1(Long.valueOf(m2aVar.a)));
                    } else {
                        TLRPC.Chat M0 = oj7.s1(i4).M0(Long.valueOf(-m2aVar.a));
                        if (M0 != null) {
                            str2 = M0.title;
                        } else {
                            str2 = "";
                        }
                    }
                    if (str2 != null) {
                        String L32 = bm.L3(str2.toLowerCase());
                        if (!L32.startsWith(L3) && !L32.contains(" ".concat(L3))) {
                            if (str3 != null) {
                                String L33 = bm.L3(str3.toLowerCase());
                                if (L33.startsWith(L3) || L33.contains(" ".concat(L3))) {
                                    arrayList3.add(m2aVar);
                                }
                            }
                        } else {
                            arrayList3.add(m2aVar);
                        }
                    }
                }
            }
            arrayList.addAll(arrayList3);
        }
        while (true) {
            nra[] nraVarArr = this.H.n0;
            if (i3 >= nraVarArr.length) {
                break;
            }
            nra nraVar = nraVarArr[i3];
            if (nraVar.F == 11) {
                nraVar.w.e(true, true);
            }
            i3++;
        }
        if (this.y == null) {
            f();
        }
        bfa bfaVar = this.G;
        bm.r(bfaVar);
        if (this.y != null) {
            j = 60;
        } else {
            j = 600;
        }
        bm.g3(bfaVar, j);
    }

    public final void F() {
        if (TextUtils.isEmpty(this.x) && this.y == null) {
            this.r = false;
            return;
        }
        TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
        int i = this.d;
        tL_messages_search.peer = oj7.s1(i).j1(ilc.h(i).e());
        tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterEmpty();
        tL_messages_search.q = this.x;
        ae9 ae9Var = this.y;
        if (ae9Var != null) {
            tL_messages_search.flags |= 8;
            tL_messages_search.saved_reaction.add(ae9Var.g());
        }
        ArrayList arrayList = this.h;
        if (arrayList.size() > 0) {
            tL_messages_search.offset_id = ((db7) o40.h(1, arrayList)).f1();
        }
        tL_messages_search.limit = 10;
        this.s = false;
        int i2 = this.F + 1;
        this.F = i2;
        ly8 ly8Var = new ly8(this, i2, tL_messages_search, (byte) 13);
        if (this.y != null) {
            cm7 a0 = cm7.a0(i);
            a0.a.b(new ol7(a0, this.x, 0L, this.y.g(), 100, this.n.size(), false, new k85(this, ly8Var, (byte) 2)));
            return;
        }
        ly8Var.run();
    }

    public final void G(boolean z) {
        ArrayList arrayList;
        CharSequence a0;
        CharSequence charSequence;
        nra[] nraVarArr = this.H.n0;
        ArrayList arrayList2 = this.f;
        arrayList2.clear();
        HashSet hashSet = new HashSet();
        int i = 0;
        while (true) {
            ArrayList arrayList3 = this.h;
            if (i >= arrayList3.size()) {
                break;
            }
            db7 db7Var = (db7) arrayList3.get(i);
            if (db7Var != null && !hashSet.contains(Integer.valueOf(db7Var.f1()))) {
                hashSet.add(Integer.valueOf(db7Var.f1()));
                arrayList2.add(db7Var);
            }
            i++;
        }
        int i2 = 0;
        while (true) {
            arrayList = this.n;
            if (i2 >= arrayList.size()) {
                break;
            }
            db7 db7Var2 = (db7) arrayList.get(i2);
            if (db7Var2 != null && !hashSet.contains(Integer.valueOf(db7Var2.f1()))) {
                hashSet.add(Integer.valueOf(db7Var2.f1()));
                arrayList2.add(db7Var2);
            }
            i2++;
        }
        if (!z || !arrayList.isEmpty()) {
            for (int i3 = 0; i3 < nraVarArr.length; i3++) {
                if (nraVarArr[i3].F == 11 && arrayList2.isEmpty() && this.e.isEmpty()) {
                    nza nzaVar = nraVarArr[i3].w.d;
                    if (this.y != null && TextUtils.isEmpty(this.x)) {
                        String M0 = ki6.M0(2131747810, null);
                        ae9 ae9Var = this.y;
                        Paint.FontMetricsInt fontMetricsInt = nraVarArr[i3].w.d.getPaint().getFontMetricsInt();
                        if (!TextUtils.isEmpty(ae9Var.f)) {
                            charSequence = ae9Var.f;
                        } else {
                            SpannableString spannableString = new SpannableString("😀");
                            spannableString.setSpan(new bn(ae9Var.g, fontMetricsInt), 0, spannableString.length(), 17);
                            charSequence = spannableString;
                        }
                        a0 = bm.J2(M0, charSequence, "%s");
                    } else {
                        a0 = ki6.a0(null, null, 2131747812, this.x);
                    }
                    nzaVar.setText(a0);
                    nraVarArr[i3].w.f.setVisibility(8);
                    nraVarArr[i3].w.e(false, true);
                }
            }
        }
        f();
    }

    @Override
    public final int b() {
        return this.f.size() + this.e.size();
    }

    @Override
    public final long c(int i) {
        int hash;
        if (i >= 0) {
            ArrayList arrayList = this.e;
            if (i < arrayList.size()) {
                hash = Objects.hash(1, Long.valueOf(((m2a) arrayList.get(i)).a));
            } else {
                i -= arrayList.size();
                ArrayList arrayList2 = this.f;
                if (i < arrayList2.size()) {
                    hash = Objects.hash(2, Long.valueOf(((db7) arrayList2.get(i)).Q1()), Integer.valueOf(((db7) arrayList2.get(i)).f1()));
                }
            }
            return hash;
        }
        return i;
    }

    @Override
    public final int d(int i) {
        return 23;
    }

    @Override
    public final void t(hh9 hh9Var, int i) {
        boolean z;
        if (i >= 0) {
            View view = hh9Var.a;
            if (view instanceof ki3) {
                ki3 ki3Var = (ki3) view;
                if (i + 1 < b()) {
                    z = true;
                } else {
                    z = false;
                }
                ki3Var.s2 = z;
                ArrayList arrayList = this.e;
                if (i < arrayList.size()) {
                    m2a m2aVar = (m2a) arrayList.get(i);
                    ki3Var.d0(m2aVar.a, m2aVar.d, m2aVar.c(), false, false);
                    return;
                }
                int size = i - arrayList.size();
                ArrayList arrayList2 = this.f;
                if (size < arrayList2.size()) {
                    db7 db7Var = (db7) arrayList2.get(size);
                    ki3Var.d0(db7Var.Q1(), db7Var, db7Var.k.date, false, false);
                }
            }
        }
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        tsa tsaVar = this.H;
        fo3 fo3Var = new fo3(null, this.c, true, tsaVar.y1.getCurrentAccount(), tsaVar.I1);
        fo3Var.setDialogCellDelegate(tsaVar);
        fo3Var.r0 = true;
        izb.h(gyb.X5, tsaVar.I1, fo3Var);
        return new hh9(fo3Var);
    }
}
