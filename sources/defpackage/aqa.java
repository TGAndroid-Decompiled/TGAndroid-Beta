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
public final class aqa extends be9 {
    public int F;
    public final oqa H;
    public final Context c;
    public final int d;
    public boolean r;
    public String x;
    public wb9 y;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public boolean s = false;
    public int w = 0;
    public int E = -1;
    public final kna G = new kna(this, (byte) 5);

    public aqa(oqa oqaVar, Context context) {
        this.H = oqaVar;
        this.c = context;
        this.d = oqaVar.y1.getCurrentAccount();
        C(true);
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        return true;
    }

    public final void E(wb9 wb9Var, String str) {
        long j;
        String str2;
        if (TextUtils.equals(str, this.x)) {
            wb9 wb9Var2 = this.y;
            if (wb9Var2 == null) {
                if (wb9Var == null) {
                    return;
                }
            } else if (wb9Var2.equals(wb9Var)) {
                return;
            }
        }
        this.x = str;
        this.y = wb9Var;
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
            p0a F1 = qh7.s1(i2).F1();
            int i4 = F1.a;
            ArrayList arrayList2 = F1.j;
            ArrayList arrayList3 = new ArrayList();
            if (!TextUtils.isEmpty(str)) {
                String K3 = ul.K3(str.toLowerCase());
                for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                    o0a o0aVar = (o0a) arrayList2.get(i5);
                    long j2 = o0aVar.a;
                    String str3 = null;
                    if (j2 == 2666000) {
                        str2 = fg6.M0(2131754237, null);
                    } else if (j2 == uic.h(i4).e()) {
                        str2 = fg6.M0(2131748047, null);
                        str3 = fg6.M0(2131745574, null);
                    } else if (o0aVar.a >= 0) {
                        str2 = ijc.r(qh7.s1(i4).X1(Long.valueOf(o0aVar.a)));
                    } else {
                        TLRPC.Chat M0 = qh7.s1(i4).M0(Long.valueOf(-o0aVar.a));
                        if (M0 != null) {
                            str2 = M0.title;
                        } else {
                            str2 = "";
                        }
                    }
                    if (str2 != null) {
                        String K32 = ul.K3(str2.toLowerCase());
                        if (!K32.startsWith(K3) && !K32.contains(" ".concat(K3))) {
                            if (str3 != null) {
                                String K33 = ul.K3(str3.toLowerCase());
                                if (K33.startsWith(K3) || K33.contains(" ".concat(K3))) {
                                    arrayList3.add(o0aVar);
                                }
                            }
                        } else {
                            arrayList3.add(o0aVar);
                        }
                    }
                }
            }
            arrayList.addAll(arrayList3);
        }
        while (true) {
            jpa[] jpaVarArr = this.H.n0;
            if (i3 >= jpaVarArr.length) {
                break;
            }
            jpa jpaVar = jpaVarArr[i3];
            if (jpaVar.F == 11) {
                jpaVar.w.e(true, true);
            }
            i3++;
        }
        if (this.y == null) {
            f();
        }
        kna knaVar = this.G;
        ul.r(knaVar);
        if (this.y != null) {
            j = 60;
        } else {
            j = 600;
        }
        ul.f3(knaVar, j);
    }

    public final void F() {
        if (TextUtils.isEmpty(this.x) && this.y == null) {
            this.r = false;
            return;
        }
        TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
        int i = this.d;
        tL_messages_search.peer = qh7.s1(i).j1(uic.h(i).e());
        tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterEmpty();
        tL_messages_search.q = this.x;
        wb9 wb9Var = this.y;
        if (wb9Var != null) {
            tL_messages_search.flags |= 8;
            tL_messages_search.saved_reaction.add(wb9Var.g());
        }
        ArrayList arrayList = this.h;
        if (arrayList.size() > 0) {
            tL_messages_search.offset_id = ((k97) f10.g(1, arrayList)).f1();
        }
        tL_messages_search.limit = 10;
        this.s = false;
        int i2 = this.F + 1;
        this.F = i2;
        j69 j69Var = new j69(this, i2, tL_messages_search, (byte) 10);
        if (this.y != null) {
            gk7 a0 = gk7.a0(i);
            a0.a.b(new tj7(a0, this.x, 0L, this.y.g(), 100, this.n.size(), false, new l65(this, j69Var, (byte) 2)));
            return;
        }
        j69Var.run();
    }

    public final void G(boolean z) {
        ArrayList arrayList;
        CharSequence a0;
        CharSequence charSequence;
        jpa[] jpaVarArr = this.H.n0;
        ArrayList arrayList2 = this.f;
        arrayList2.clear();
        HashSet hashSet = new HashSet();
        int i = 0;
        while (true) {
            ArrayList arrayList3 = this.h;
            if (i >= arrayList3.size()) {
                break;
            }
            k97 k97Var = (k97) arrayList3.get(i);
            if (k97Var != null && !hashSet.contains(Integer.valueOf(k97Var.f1()))) {
                hashSet.add(Integer.valueOf(k97Var.f1()));
                arrayList2.add(k97Var);
            }
            i++;
        }
        int i2 = 0;
        while (true) {
            arrayList = this.n;
            if (i2 >= arrayList.size()) {
                break;
            }
            k97 k97Var2 = (k97) arrayList.get(i2);
            if (k97Var2 != null && !hashSet.contains(Integer.valueOf(k97Var2.f1()))) {
                hashSet.add(Integer.valueOf(k97Var2.f1()));
                arrayList2.add(k97Var2);
            }
            i2++;
        }
        if (!z || !arrayList.isEmpty()) {
            for (int i3 = 0; i3 < jpaVarArr.length; i3++) {
                if (jpaVarArr[i3].F == 11 && arrayList2.isEmpty() && this.e.isEmpty()) {
                    hxa hxaVar = jpaVarArr[i3].w.d;
                    if (this.y != null && TextUtils.isEmpty(this.x)) {
                        String M0 = fg6.M0(2131747843, null);
                        wb9 wb9Var = this.y;
                        Paint.FontMetricsInt fontMetricsInt = jpaVarArr[i3].w.d.getPaint().getFontMetricsInt();
                        if (!TextUtils.isEmpty(wb9Var.f)) {
                            charSequence = wb9Var.f;
                        } else {
                            SpannableString spannableString = new SpannableString("😀");
                            spannableString.setSpan(new um(wb9Var.g, fontMetricsInt), 0, spannableString.length(), 17);
                            charSequence = spannableString;
                        }
                        a0 = ul.I2(M0, charSequence, "%s");
                    } else {
                        a0 = fg6.a0(null, null, 2131747845, this.x);
                    }
                    hxaVar.setText(a0);
                    jpaVarArr[i3].w.f.setVisibility(8);
                    jpaVarArr[i3].w.e(false, true);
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
                hash = Objects.hash(1, Long.valueOf(((o0a) arrayList.get(i)).a));
            } else {
                i -= arrayList.size();
                ArrayList arrayList2 = this.f;
                if (i < arrayList2.size()) {
                    hash = Objects.hash(2, Long.valueOf(((k97) arrayList2.get(i)).Q1()), Integer.valueOf(((k97) arrayList2.get(i)).f1()));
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
    public final void t(ef9 ef9Var, int i) {
        boolean z;
        if (i >= 0) {
            View view = ef9Var.a;
            if (view instanceof sh3) {
                sh3 sh3Var = (sh3) view;
                if (i + 1 < b()) {
                    z = true;
                } else {
                    z = false;
                }
                sh3Var.s2 = z;
                ArrayList arrayList = this.e;
                if (i < arrayList.size()) {
                    o0a o0aVar = (o0a) arrayList.get(i);
                    sh3Var.e0(o0aVar.a, o0aVar.d, o0aVar.c(), false, false);
                    return;
                }
                int size = i - arrayList.size();
                ArrayList arrayList2 = this.f;
                if (size < arrayList2.size()) {
                    k97 k97Var = (k97) arrayList2.get(size);
                    sh3Var.e0(k97Var.Q1(), k97Var, k97Var.k.date, false, false);
                }
            }
        }
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        oqa oqaVar = this.H;
        qn3 qn3Var = new qn3(null, this.c, true, oqaVar.y1.getCurrentAccount(), oqaVar.I1);
        qn3Var.setDialogCellDelegate(oqaVar);
        qn3Var.r0 = true;
        qwb.h(svb.d6, oqaVar.I1, qn3Var);
        return new ef9(qn3Var);
    }
}
