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
public final class goa extends lc9 {
    public int F;
    public final uoa H;
    public final Context c;
    public final int d;
    public boolean r;
    public String x;
    public ga9 y;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public boolean s = false;
    public int w = 0;
    public int E = -1;
    public final doa G = new doa(this, (byte) 1);

    public goa(uoa uoaVar, Context context) {
        this.H = uoaVar;
        this.c = context;
        this.d = uoaVar.y1.getCurrentAccount();
        C(true);
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        return true;
    }

    public final void E(ga9 ga9Var, String str) {
        long j;
        String str2;
        if (TextUtils.equals(str, this.x)) {
            ga9 ga9Var2 = this.y;
            if (ga9Var2 == null) {
                if (ga9Var == null) {
                    return;
                }
            } else if (ga9Var2.equals(ga9Var)) {
                return;
            }
        }
        this.x = str;
        this.y = ga9Var;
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
            xy9 F1 = ah7.s1(i2).F1();
            int i4 = F1.a;
            ArrayList arrayList2 = F1.j;
            ArrayList arrayList3 = new ArrayList();
            if (!TextUtils.isEmpty(str)) {
                String K3 = pl.K3(str.toLowerCase());
                for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                    wy9 wy9Var = (wy9) arrayList2.get(i5);
                    long j2 = wy9Var.a;
                    String str3 = null;
                    if (j2 == 2666000) {
                        str2 = qf6.M0(2131754237, null);
                    } else if (j2 == ygc.h(i4).e()) {
                        str2 = qf6.M0(2131748046, null);
                        str3 = qf6.M0(2131745614, null);
                    } else if (wy9Var.a >= 0) {
                        str2 = mhc.r(ah7.s1(i4).X1(Long.valueOf(wy9Var.a)));
                    } else {
                        TLRPC.Chat M0 = ah7.s1(i4).M0(Long.valueOf(-wy9Var.a));
                        if (M0 != null) {
                            str2 = M0.title;
                        } else {
                            str2 = "";
                        }
                    }
                    if (str2 != null) {
                        String K32 = pl.K3(str2.toLowerCase());
                        if (!K32.startsWith(K3) && !K32.contains(" ".concat(K3))) {
                            if (str3 != null) {
                                String K33 = pl.K3(str3.toLowerCase());
                                if (K33.startsWith(K3) || K33.contains(" ".concat(K3))) {
                                    arrayList3.add(wy9Var);
                                }
                            }
                        } else {
                            arrayList3.add(wy9Var);
                        }
                    }
                }
            }
            arrayList.addAll(arrayList3);
        }
        while (true) {
            pna[] pnaVarArr = this.H.n0;
            if (i3 >= pnaVarArr.length) {
                break;
            }
            pna pnaVar = pnaVarArr[i3];
            if (pnaVar.F == 11) {
                pnaVar.w.e(true, true);
            }
            i3++;
        }
        if (this.y == null) {
            f();
        }
        doa doaVar = this.G;
        pl.r(doaVar);
        if (this.y != null) {
            j = 60;
        } else {
            j = 600;
        }
        pl.f3(doaVar, j);
    }

    public final void F() {
        if (TextUtils.isEmpty(this.x) && this.y == null) {
            this.r = false;
            return;
        }
        TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
        int i = this.d;
        tL_messages_search.peer = ah7.s1(i).j1(ygc.h(i).e());
        tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterEmpty();
        tL_messages_search.q = this.x;
        ga9 ga9Var = this.y;
        if (ga9Var != null) {
            tL_messages_search.flags |= 8;
            tL_messages_search.saved_reaction.add(ga9Var.g());
        }
        ArrayList arrayList = this.h;
        if (arrayList.size() > 0) {
            tL_messages_search.offset_id = ((u87) a10.g(1, arrayList)).f1();
        }
        tL_messages_search.limit = 10;
        this.s = false;
        int i2 = this.F + 1;
        this.F = i2;
        q49 q49Var = new q49(this, i2, tL_messages_search, (byte) 10);
        if (this.y != null) {
            pj7 a0 = pj7.a0(i);
            a0.a.b(new cj7(a0, this.x, 0L, this.y.g(), 100, this.n.size(), false, new x55(this, q49Var, (byte) 2)));
            return;
        }
        q49Var.run();
    }

    public final void G(boolean z) {
        ArrayList arrayList;
        CharSequence a0;
        CharSequence charSequence;
        pna[] pnaVarArr = this.H.n0;
        ArrayList arrayList2 = this.f;
        arrayList2.clear();
        HashSet hashSet = new HashSet();
        int i = 0;
        while (true) {
            ArrayList arrayList3 = this.h;
            if (i >= arrayList3.size()) {
                break;
            }
            u87 u87Var = (u87) arrayList3.get(i);
            if (u87Var != null && !hashSet.contains(Integer.valueOf(u87Var.f1()))) {
                hashSet.add(Integer.valueOf(u87Var.f1()));
                arrayList2.add(u87Var);
            }
            i++;
        }
        int i2 = 0;
        while (true) {
            arrayList = this.n;
            if (i2 >= arrayList.size()) {
                break;
            }
            u87 u87Var2 = (u87) arrayList.get(i2);
            if (u87Var2 != null && !hashSet.contains(Integer.valueOf(u87Var2.f1()))) {
                hashSet.add(Integer.valueOf(u87Var2.f1()));
                arrayList2.add(u87Var2);
            }
            i2++;
        }
        if (!z || !arrayList.isEmpty()) {
            for (int i3 = 0; i3 < pnaVarArr.length; i3++) {
                if (pnaVarArr[i3].F == 11 && arrayList2.isEmpty() && this.e.isEmpty()) {
                    lva lvaVar = pnaVarArr[i3].w.d;
                    if (this.y != null && TextUtils.isEmpty(this.x)) {
                        String M0 = qf6.M0(2131747882, null);
                        ga9 ga9Var = this.y;
                        Paint.FontMetricsInt fontMetricsInt = pnaVarArr[i3].w.d.getPaint().getFontMetricsInt();
                        if (!TextUtils.isEmpty(ga9Var.f)) {
                            charSequence = ga9Var.f;
                        } else {
                            SpannableString spannableString = new SpannableString("😀");
                            spannableString.setSpan(new pm(ga9Var.g, fontMetricsInt), 0, spannableString.length(), 17);
                            charSequence = spannableString;
                        }
                        a0 = pl.I2(M0, charSequence, "%s");
                    } else {
                        a0 = qf6.a0(null, null, 2131747884, this.x);
                    }
                    lvaVar.setText(a0);
                    pnaVarArr[i3].w.f.setVisibility(8);
                    pnaVarArr[i3].w.e(false, true);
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
                hash = Objects.hash(1, Long.valueOf(((wy9) arrayList.get(i)).a));
            } else {
                i -= arrayList.size();
                ArrayList arrayList2 = this.f;
                if (i < arrayList2.size()) {
                    hash = Objects.hash(2, Long.valueOf(((u87) arrayList2.get(i)).Q1()), Integer.valueOf(((u87) arrayList2.get(i)).f1()));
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
    public final void t(pd9 pd9Var, int i) {
        boolean z;
        if (i >= 0) {
            View view = pd9Var.a;
            if (view instanceof nh3) {
                nh3 nh3Var = (nh3) view;
                if (i + 1 < b()) {
                    z = true;
                } else {
                    z = false;
                }
                nh3Var.t2 = z;
                ArrayList arrayList = this.e;
                if (i < arrayList.size()) {
                    wy9 wy9Var = (wy9) arrayList.get(i);
                    nh3Var.f0(wy9Var.a, wy9Var.d, wy9Var.c(), false, false);
                    return;
                }
                int size = i - arrayList.size();
                ArrayList arrayList2 = this.f;
                if (size < arrayList2.size()) {
                    u87 u87Var = (u87) arrayList2.get(size);
                    nh3Var.f0(u87Var.Q1(), u87Var, u87Var.k.date, false, false);
                }
            }
        }
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        ln3 ln3Var = new ln3((byte) 2, this.c, true);
        uoa uoaVar = this.H;
        ln3Var.setDialogCellDelegate(uoaVar);
        ln3Var.s0 = true;
        uub.h(wtb.d6, uoaVar.I1, ln3Var);
        return new pd9(ln3Var);
    }
}
