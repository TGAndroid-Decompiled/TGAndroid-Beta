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
public final class kma extends qa9 {
    public int F;
    public final yma H;
    public final Context c;
    public final int d;
    public boolean r;
    public String x;
    public k89 y;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public boolean s = false;
    public int w = 0;
    public int E = -1;
    public final q0a G = new q0a(this, (byte) 27);

    public kma(yma ymaVar, Context context) {
        this.H = ymaVar;
        this.c = context;
        this.d = ymaVar.y1.getCurrentAccount();
        C(true);
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        return true;
    }

    public final void E(k89 k89Var, String str) {
        long j;
        String str2;
        if (TextUtils.equals(str, this.x)) {
            k89 k89Var2 = this.y;
            if (k89Var2 == null) {
                if (k89Var == null) {
                    return;
                }
            } else if (k89Var2.equals(k89Var)) {
                return;
            }
        }
        this.x = str;
        this.y = k89Var;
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
            ex9 F1 = ef7.s1(i2).F1();
            int i4 = F1.a;
            ArrayList arrayList2 = F1.j;
            ArrayList arrayList3 = new ArrayList();
            if (!TextUtils.isEmpty(str)) {
                String J3 = hl.J3(str.toLowerCase());
                for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                    dx9 dx9Var = (dx9) arrayList2.get(i5);
                    long j2 = dx9Var.a;
                    String str3 = null;
                    if (j2 == 2666000) {
                        str2 = xd6.M0(2131754237, null);
                    } else if (j2 == wec.h(i4).e()) {
                        str2 = xd6.M0(2131748049, null);
                        str3 = xd6.M0(2131745621, null);
                    } else if (dx9Var.a >= 0) {
                        str2 = jfc.r(ef7.s1(i4).X1(Long.valueOf(dx9Var.a)));
                    } else {
                        TLRPC.Chat M0 = ef7.s1(i4).M0(Long.valueOf(-dx9Var.a));
                        if (M0 != null) {
                            str2 = M0.title;
                        } else {
                            str2 = "";
                        }
                    }
                    if (str2 != null) {
                        String J32 = hl.J3(str2.toLowerCase());
                        if (!J32.startsWith(J3) && !J32.contains(" ".concat(J3))) {
                            if (str3 != null) {
                                String J33 = hl.J3(str3.toLowerCase());
                                if (J33.startsWith(J3) || J33.contains(" ".concat(J3))) {
                                    arrayList3.add(dx9Var);
                                }
                            }
                        } else {
                            arrayList3.add(dx9Var);
                        }
                    }
                }
            }
            arrayList.addAll(arrayList3);
        }
        while (true) {
            tla[] tlaVarArr = this.H.n0;
            if (i3 >= tlaVarArr.length) {
                break;
            }
            tla tlaVar = tlaVarArr[i3];
            if (tlaVar.F == 11) {
                tlaVar.w.e(true, true);
            }
            i3++;
        }
        if (this.y == null) {
            f();
        }
        q0a q0aVar = this.G;
        hl.r(q0aVar);
        if (this.y != null) {
            j = 60;
        } else {
            j = 600;
        }
        hl.e3(q0aVar, j);
    }

    public final void F() {
        if (TextUtils.isEmpty(this.x) && this.y == null) {
            this.r = false;
            return;
        }
        TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
        int i = this.d;
        tL_messages_search.peer = ef7.s1(i).j1(wec.h(i).e());
        tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterEmpty();
        tL_messages_search.q = this.x;
        k89 k89Var = this.y;
        if (k89Var != null) {
            tL_messages_search.flags |= 8;
            tL_messages_search.saved_reaction.add(k89Var.g());
        }
        ArrayList arrayList = this.h;
        if (arrayList.size() > 0) {
            tL_messages_search.offset_id = ((a77) b00.g(1, arrayList)).e1();
        }
        tL_messages_search.limit = 10;
        this.s = false;
        int i2 = this.F + 1;
        this.F = i2;
        o69 o69Var = new o69(this, i2, tL_messages_search, (byte) 9);
        if (this.y != null) {
            uh7 a0 = uh7.a0(i);
            a0.a.c(new jh7(a0, this.x, 0L, this.y.g(), 100, this.n.size(), false, new e45(this, o69Var, (byte) 2)));
            return;
        }
        o69Var.run();
    }

    public final void G(boolean z) {
        ArrayList arrayList;
        CharSequence a0;
        CharSequence charSequence;
        tla[] tlaVarArr = this.H.n0;
        ArrayList arrayList2 = this.f;
        arrayList2.clear();
        HashSet hashSet = new HashSet();
        int i = 0;
        while (true) {
            ArrayList arrayList3 = this.h;
            if (i >= arrayList3.size()) {
                break;
            }
            a77 a77Var = (a77) arrayList3.get(i);
            if (a77Var != null && !hashSet.contains(Integer.valueOf(a77Var.e1()))) {
                hashSet.add(Integer.valueOf(a77Var.e1()));
                arrayList2.add(a77Var);
            }
            i++;
        }
        int i2 = 0;
        while (true) {
            arrayList = this.n;
            if (i2 >= arrayList.size()) {
                break;
            }
            a77 a77Var2 = (a77) arrayList.get(i2);
            if (a77Var2 != null && !hashSet.contains(Integer.valueOf(a77Var2.e1()))) {
                hashSet.add(Integer.valueOf(a77Var2.e1()));
                arrayList2.add(a77Var2);
            }
            i2++;
        }
        if (!z || !arrayList.isEmpty()) {
            for (int i3 = 0; i3 < tlaVarArr.length; i3++) {
                if (tlaVarArr[i3].F == 11 && arrayList2.isEmpty() && this.e.isEmpty()) {
                    nta ntaVar = tlaVarArr[i3].w.d;
                    if (this.y != null && TextUtils.isEmpty(this.x)) {
                        String M0 = xd6.M0(2131747887, null);
                        k89 k89Var = this.y;
                        Paint.FontMetricsInt fontMetricsInt = tlaVarArr[i3].w.d.getPaint().getFontMetricsInt();
                        if (!TextUtils.isEmpty(k89Var.f)) {
                            charSequence = k89Var.f;
                        } else {
                            SpannableString spannableString = new SpannableString("😀");
                            spannableString.setSpan(new hm(k89Var.g, fontMetricsInt), 0, spannableString.length(), 17);
                            charSequence = spannableString;
                        }
                        a0 = hl.H2(M0, charSequence, "%s");
                    } else {
                        a0 = xd6.a0(null, null, 2131747889, this.x);
                    }
                    ntaVar.setText(a0);
                    tlaVarArr[i3].w.f.setVisibility(8);
                    tlaVarArr[i3].w.e(false, true);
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
                hash = Objects.hash(1, Long.valueOf(((dx9) arrayList.get(i)).a));
            } else {
                i -= arrayList.size();
                ArrayList arrayList2 = this.f;
                if (i < arrayList2.size()) {
                    hash = Objects.hash(2, Long.valueOf(((a77) arrayList2.get(i)).P1()), Integer.valueOf(((a77) arrayList2.get(i)).e1()));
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
    public final void t(ub9 ub9Var, int i) {
        boolean z;
        if (i >= 0) {
            View view = ub9Var.a;
            if (view instanceof ag3) {
                ag3 ag3Var = (ag3) view;
                if (i + 1 < b()) {
                    z = true;
                } else {
                    z = false;
                }
                ag3Var.t2 = z;
                ArrayList arrayList = this.e;
                if (i < arrayList.size()) {
                    dx9 dx9Var = (dx9) arrayList.get(i);
                    ag3Var.f0(dx9Var.a, dx9Var.d, dx9Var.c(), false, false);
                    return;
                }
                int size = i - arrayList.size();
                ArrayList arrayList2 = this.f;
                if (size < arrayList2.size()) {
                    a77 a77Var = (a77) arrayList2.get(size);
                    ag3Var.f0(a77Var.P1(), a77Var, a77Var.k.date, false, false);
                }
            }
        }
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        zl3 zl3Var = new zl3((byte) 2, this.c, true);
        yma ymaVar = this.H;
        zl3Var.setDialogCellDelegate(ymaVar);
        zl3Var.s0 = true;
        vsb.h(xrb.d6, ymaVar.I1, zl3Var);
        return new ub9(zl3Var);
    }
}
