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
public final class csa extends cg9 {
    public int F;
    public final qsa H;
    public final Context c;
    public final int d;
    public boolean r;
    public String x;
    public xd9 y;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public boolean s = false;
    public int w = 0;
    public int E = -1;
    public final zea G = new zea(this, (byte) 12);

    public csa(qsa qsaVar, Context context) {
        this.H = qsaVar;
        this.c = context;
        this.d = qsaVar.y1.getCurrentAccount();
        C(true);
    }

    @Override
    public final boolean D(eh9 eh9Var) {
        return true;
    }

    public final void E(xd9 xd9Var, String str) {
        long j;
        String str2;
        if (TextUtils.equals(str, this.x)) {
            xd9 xd9Var2 = this.y;
            if (xd9Var2 == null) {
                if (xd9Var == null) {
                    return;
                }
            } else if (xd9Var2.equals(xd9Var)) {
                return;
            }
        }
        this.x = str;
        this.y = xd9Var;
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
            k2a F1 = lj7.s1(i2).F1();
            int i4 = F1.a;
            ArrayList arrayList2 = F1.j;
            ArrayList arrayList3 = new ArrayList();
            if (!TextUtils.isEmpty(str)) {
                String L3 = bm.L3(str.toLowerCase());
                for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                    j2a j2aVar = (j2a) arrayList2.get(i5);
                    long j2 = j2aVar.a;
                    String str3 = null;
                    if (j2 == 2666000) {
                        str2 = hi6.M0(2131754237, null);
                    } else if (j2 == dlc.h(i4).e()) {
                        str2 = hi6.M0(2131748014, null);
                        str3 = hi6.M0(2131745541, null);
                    } else if (j2aVar.a >= 0) {
                        str2 = rlc.r(lj7.s1(i4).X1(Long.valueOf(j2aVar.a)));
                    } else {
                        TLRPC.Chat M0 = lj7.s1(i4).M0(Long.valueOf(-j2aVar.a));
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
                                    arrayList3.add(j2aVar);
                                }
                            }
                        } else {
                            arrayList3.add(j2aVar);
                        }
                    }
                }
            }
            arrayList.addAll(arrayList3);
        }
        while (true) {
            kra[] kraVarArr = this.H.n0;
            if (i3 >= kraVarArr.length) {
                break;
            }
            kra kraVar = kraVarArr[i3];
            if (kraVar.F == 11) {
                kraVar.w.e(true, true);
            }
            i3++;
        }
        if (this.y == null) {
            f();
        }
        zea zeaVar = this.G;
        bm.r(zeaVar);
        if (this.y != null) {
            j = 60;
        } else {
            j = 600;
        }
        bm.g3(zeaVar, j);
    }

    public final void F() {
        if (TextUtils.isEmpty(this.x) && this.y == null) {
            this.r = false;
            return;
        }
        TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
        int i = this.d;
        tL_messages_search.peer = lj7.s1(i).j1(dlc.h(i).e());
        tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterEmpty();
        tL_messages_search.q = this.x;
        xd9 xd9Var = this.y;
        if (xd9Var != null) {
            tL_messages_search.flags |= 8;
            tL_messages_search.saved_reaction.add(xd9Var.g());
        }
        ArrayList arrayList = this.h;
        if (arrayList.size() > 0) {
            tL_messages_search.offset_id = ((ab7) o40.h(1, arrayList)).f1();
        }
        tL_messages_search.limit = 10;
        this.s = false;
        int i2 = this.F + 1;
        this.F = i2;
        iy8 iy8Var = new iy8(this, i2, tL_messages_search, (byte) 13);
        if (this.y != null) {
            zl7 a0 = zl7.a0(i);
            a0.a.b(new ll7(a0, this.x, 0L, this.y.g(), 100, this.n.size(), false, new h85(this, iy8Var, (byte) 2)));
            return;
        }
        iy8Var.run();
    }

    public final void G(boolean z) {
        ArrayList arrayList;
        CharSequence a0;
        CharSequence charSequence;
        kra[] kraVarArr = this.H.n0;
        ArrayList arrayList2 = this.f;
        arrayList2.clear();
        HashSet hashSet = new HashSet();
        int i = 0;
        while (true) {
            ArrayList arrayList3 = this.h;
            if (i >= arrayList3.size()) {
                break;
            }
            ab7 ab7Var = (ab7) arrayList3.get(i);
            if (ab7Var != null && !hashSet.contains(Integer.valueOf(ab7Var.f1()))) {
                hashSet.add(Integer.valueOf(ab7Var.f1()));
                arrayList2.add(ab7Var);
            }
            i++;
        }
        int i2 = 0;
        while (true) {
            arrayList = this.n;
            if (i2 >= arrayList.size()) {
                break;
            }
            ab7 ab7Var2 = (ab7) arrayList.get(i2);
            if (ab7Var2 != null && !hashSet.contains(Integer.valueOf(ab7Var2.f1()))) {
                hashSet.add(Integer.valueOf(ab7Var2.f1()));
                arrayList2.add(ab7Var2);
            }
            i2++;
        }
        if (!z || !arrayList.isEmpty()) {
            for (int i3 = 0; i3 < kraVarArr.length; i3++) {
                if (kraVarArr[i3].F == 11 && arrayList2.isEmpty() && this.e.isEmpty()) {
                    kza kzaVar = kraVarArr[i3].w.d;
                    if (this.y != null && TextUtils.isEmpty(this.x)) {
                        String M0 = hi6.M0(2131747810, null);
                        xd9 xd9Var = this.y;
                        Paint.FontMetricsInt fontMetricsInt = kraVarArr[i3].w.d.getPaint().getFontMetricsInt();
                        if (!TextUtils.isEmpty(xd9Var.f)) {
                            charSequence = xd9Var.f;
                        } else {
                            SpannableString spannableString = new SpannableString("😀");
                            spannableString.setSpan(new bn(xd9Var.g, fontMetricsInt), 0, spannableString.length(), 17);
                            charSequence = spannableString;
                        }
                        a0 = bm.J2(M0, charSequence, "%s");
                    } else {
                        a0 = hi6.a0(null, null, 2131747812, this.x);
                    }
                    kzaVar.setText(a0);
                    kraVarArr[i3].w.f.setVisibility(8);
                    kraVarArr[i3].w.e(false, true);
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
                hash = Objects.hash(1, Long.valueOf(((j2a) arrayList.get(i)).a));
            } else {
                i -= arrayList.size();
                ArrayList arrayList2 = this.f;
                if (i < arrayList2.size()) {
                    hash = Objects.hash(2, Long.valueOf(((ab7) arrayList2.get(i)).Q1()), Integer.valueOf(((ab7) arrayList2.get(i)).f1()));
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
    public final void t(eh9 eh9Var, int i) {
        boolean z;
        if (i >= 0) {
            View view = eh9Var.a;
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
                    j2a j2aVar = (j2a) arrayList.get(i);
                    ki3Var.d0(j2aVar.a, j2aVar.d, j2aVar.c(), false, false);
                    return;
                }
                int size = i - arrayList.size();
                ArrayList arrayList2 = this.f;
                if (size < arrayList2.size()) {
                    ab7 ab7Var = (ab7) arrayList2.get(size);
                    ki3Var.d0(ab7Var.Q1(), ab7Var, ab7Var.k.date, false, false);
                }
            }
        }
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        qsa qsaVar = this.H;
        fo3 fo3Var = new fo3(null, this.c, true, qsaVar.y1.getCurrentAccount(), qsaVar.I1);
        fo3Var.setDialogCellDelegate(qsaVar);
        fo3Var.r0 = true;
        ezb.h(cyb.X5, qsaVar.I1, fo3Var);
        return new eh9(fo3Var);
    }
}
