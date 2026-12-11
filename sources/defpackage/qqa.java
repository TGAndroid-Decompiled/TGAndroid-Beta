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
public final class qqa extends xe9 {
    public int F;
    public final era H;
    public final Context c;
    public final int d;
    public boolean r;
    public String x;
    public sc9 y;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public boolean s = false;
    public int w = 0;
    public int E = -1;
    public final jia G = new jia(this, (byte) 9);

    public qqa(era eraVar, Context context) {
        this.H = eraVar;
        this.c = context;
        this.d = eraVar.y1.getCurrentAccount();
        C(true);
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        return true;
    }

    public final void E(sc9 sc9Var, String str) {
        long j;
        String str2;
        if (TextUtils.equals(str, this.x)) {
            sc9 sc9Var2 = this.y;
            if (sc9Var2 == null) {
                if (sc9Var == null) {
                    return;
                }
            } else if (sc9Var2.equals(sc9Var)) {
                return;
            }
        }
        this.x = str;
        this.y = sc9Var;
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
            b1a F1 = li7.s1(i2).F1();
            int i4 = F1.a;
            ArrayList arrayList2 = F1.j;
            ArrayList arrayList3 = new ArrayList();
            if (!TextUtils.isEmpty(str)) {
                String L3 = am.L3(str.toLowerCase());
                for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                    a1a a1aVar = (a1a) arrayList2.get(i5);
                    long j2 = a1aVar.a;
                    String str3 = null;
                    if (j2 == 2666000) {
                        str2 = jh6.M0(2131754237, null);
                    } else if (j2 == djc.h(i4).e()) {
                        str2 = jh6.M0(2131748030, null);
                        str3 = jh6.M0(2131745557, null);
                    } else if (a1aVar.a >= 0) {
                        str2 = rjc.r(li7.s1(i4).X1(Long.valueOf(a1aVar.a)));
                    } else {
                        TLRPC.Chat M0 = li7.s1(i4).M0(Long.valueOf(-a1aVar.a));
                        if (M0 != null) {
                            str2 = M0.title;
                        } else {
                            str2 = "";
                        }
                    }
                    if (str2 != null) {
                        String L32 = am.L3(str2.toLowerCase());
                        if (!L32.startsWith(L3) && !L32.contains(" ".concat(L3))) {
                            if (str3 != null) {
                                String L33 = am.L3(str3.toLowerCase());
                                if (L33.startsWith(L3) || L33.contains(" ".concat(L3))) {
                                    arrayList3.add(a1aVar);
                                }
                            }
                        } else {
                            arrayList3.add(a1aVar);
                        }
                    }
                }
            }
            arrayList.addAll(arrayList3);
        }
        while (true) {
            ypa[] ypaVarArr = this.H.n0;
            if (i3 >= ypaVarArr.length) {
                break;
            }
            ypa ypaVar = ypaVarArr[i3];
            if (ypaVar.F == 11) {
                ypaVar.w.e(true, true);
            }
            i3++;
        }
        if (this.y == null) {
            f();
        }
        jia jiaVar = this.G;
        am.r(jiaVar);
        if (this.y != null) {
            j = 60;
        } else {
            j = 600;
        }
        am.g3(jiaVar, j);
    }

    public final void F() {
        if (TextUtils.isEmpty(this.x) && this.y == null) {
            this.r = false;
            return;
        }
        TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
        int i = this.d;
        tL_messages_search.peer = li7.s1(i).j1(djc.h(i).e());
        tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterEmpty();
        tL_messages_search.q = this.x;
        sc9 sc9Var = this.y;
        if (sc9Var != null) {
            tL_messages_search.flags |= 8;
            tL_messages_search.saved_reaction.add(sc9Var.g());
        }
        ArrayList arrayList = this.h;
        if (arrayList.size() > 0) {
            tL_messages_search.offset_id = ((ca7) j10.g(1, arrayList)).f1();
        }
        tL_messages_search.limit = 10;
        this.s = false;
        int i2 = this.F + 1;
        this.F = i2;
        hz8 hz8Var = new hz8(this, i2, tL_messages_search, (byte) 12);
        if (this.y != null) {
            zk7 a0 = zk7.a0(i);
            a0.a.b(new mk7(a0, this.x, 0L, this.y.g(), 100, this.n.size(), false, new p75(this, hz8Var, (byte) 2)));
            return;
        }
        hz8Var.run();
    }

    public final void G(boolean z) {
        ArrayList arrayList;
        CharSequence a0;
        CharSequence charSequence;
        ypa[] ypaVarArr = this.H.n0;
        ArrayList arrayList2 = this.f;
        arrayList2.clear();
        HashSet hashSet = new HashSet();
        int i = 0;
        while (true) {
            ArrayList arrayList3 = this.h;
            if (i >= arrayList3.size()) {
                break;
            }
            ca7 ca7Var = (ca7) arrayList3.get(i);
            if (ca7Var != null && !hashSet.contains(Integer.valueOf(ca7Var.f1()))) {
                hashSet.add(Integer.valueOf(ca7Var.f1()));
                arrayList2.add(ca7Var);
            }
            i++;
        }
        int i2 = 0;
        while (true) {
            arrayList = this.n;
            if (i2 >= arrayList.size()) {
                break;
            }
            ca7 ca7Var2 = (ca7) arrayList.get(i2);
            if (ca7Var2 != null && !hashSet.contains(Integer.valueOf(ca7Var2.f1()))) {
                hashSet.add(Integer.valueOf(ca7Var2.f1()));
                arrayList2.add(ca7Var2);
            }
            i2++;
        }
        if (!z || !arrayList.isEmpty()) {
            for (int i3 = 0; i3 < ypaVarArr.length; i3++) {
                if (ypaVarArr[i3].F == 11 && arrayList2.isEmpty() && this.e.isEmpty()) {
                    xxa xxaVar = ypaVarArr[i3].w.d;
                    if (this.y != null && TextUtils.isEmpty(this.x)) {
                        String M0 = jh6.M0(2131747826, null);
                        sc9 sc9Var = this.y;
                        Paint.FontMetricsInt fontMetricsInt = ypaVarArr[i3].w.d.getPaint().getFontMetricsInt();
                        if (!TextUtils.isEmpty(sc9Var.f)) {
                            charSequence = sc9Var.f;
                        } else {
                            SpannableString spannableString = new SpannableString("😀");
                            spannableString.setSpan(new an(sc9Var.g, fontMetricsInt), 0, spannableString.length(), 17);
                            charSequence = spannableString;
                        }
                        a0 = am.J2(M0, charSequence, "%s");
                    } else {
                        a0 = jh6.a0(null, null, 2131747828, this.x);
                    }
                    xxaVar.setText(a0);
                    ypaVarArr[i3].w.f.setVisibility(8);
                    ypaVarArr[i3].w.e(false, true);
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
                hash = Objects.hash(1, Long.valueOf(((a1a) arrayList.get(i)).a));
            } else {
                i -= arrayList.size();
                ArrayList arrayList2 = this.f;
                if (i < arrayList2.size()) {
                    hash = Objects.hash(2, Long.valueOf(((ca7) arrayList2.get(i)).Q1()), Integer.valueOf(((ca7) arrayList2.get(i)).f1()));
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
    public final void t(zf9 zf9Var, int i) {
        boolean z;
        if (i >= 0) {
            View view = zf9Var.a;
            if (view instanceof xh3) {
                xh3 xh3Var = (xh3) view;
                if (i + 1 < b()) {
                    z = true;
                } else {
                    z = false;
                }
                xh3Var.s2 = z;
                ArrayList arrayList = this.e;
                if (i < arrayList.size()) {
                    a1a a1aVar = (a1a) arrayList.get(i);
                    xh3Var.d0(a1aVar.a, a1aVar.d, a1aVar.c(), false, false);
                    return;
                }
                int size = i - arrayList.size();
                ArrayList arrayList2 = this.f;
                if (size < arrayList2.size()) {
                    ca7 ca7Var = (ca7) arrayList2.get(size);
                    xh3Var.d0(ca7Var.Q1(), ca7Var, ca7Var.k.date, false, false);
                }
            }
        }
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        era eraVar = this.H;
        sn3 sn3Var = new sn3(null, this.c, true, eraVar.y1.getCurrentAccount(), eraVar.I1);
        sn3Var.setDialogCellDelegate(eraVar);
        sn3Var.r0 = true;
        hxb.h(jwb.d6, eraVar.I1, sn3Var);
        return new zf9(sn3Var);
    }
}
