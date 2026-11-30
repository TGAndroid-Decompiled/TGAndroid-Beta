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
public final class ela extends k99 {
    public int F;
    public final sla H;
    public final Context c;
    public final int d;
    public boolean r;
    public String x;
    public e79 y;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public boolean s = false;
    public int w = 0;
    public int E = -1;
    public final jz9 G = new jz9(this, (byte) 27);

    public ela(sla slaVar, Context context) {
        this.H = slaVar;
        this.c = context;
        this.d = slaVar.y1.getCurrentAccount();
        C(true);
    }

    @Override
    public final boolean D(na9 na9Var) {
        return true;
    }

    public final void E(e79 e79Var, String str) {
        long j;
        String str2;
        if (TextUtils.equals(str, this.x)) {
            e79 e79Var2 = this.y;
            if (e79Var2 == null) {
                if (e79Var == null) {
                    return;
                }
            } else if (e79Var2.equals(e79Var)) {
                return;
            }
        }
        this.x = str;
        this.y = e79Var;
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
            wv9 F1 = ce7.s1(i2).F1();
            int i4 = F1.a;
            ArrayList arrayList2 = F1.j;
            ArrayList arrayList3 = new ArrayList();
            if (!TextUtils.isEmpty(str)) {
                String J3 = gl.J3(str.toLowerCase());
                for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                    vv9 vv9Var = (vv9) arrayList2.get(i5);
                    long j2 = vv9Var.a;
                    String str3 = null;
                    if (j2 == 2666000) {
                        str2 = sc6.M0(2131754237, null);
                    } else if (j2 == pdc.h(i4).e()) {
                        str2 = sc6.M0(2131748049, null);
                        str3 = sc6.M0(2131745621, null);
                    } else if (vv9Var.a >= 0) {
                        str2 = cec.r(ce7.s1(i4).X1(Long.valueOf(vv9Var.a)));
                    } else {
                        TLRPC.Chat M0 = ce7.s1(i4).M0(Long.valueOf(-vv9Var.a));
                        if (M0 != null) {
                            str2 = M0.title;
                        } else {
                            str2 = "";
                        }
                    }
                    if (str2 != null) {
                        String J32 = gl.J3(str2.toLowerCase());
                        if (!J32.startsWith(J3) && !J32.contains(" ".concat(J3))) {
                            if (str3 != null) {
                                String J33 = gl.J3(str3.toLowerCase());
                                if (J33.startsWith(J3) || J33.contains(" ".concat(J3))) {
                                    arrayList3.add(vv9Var);
                                }
                            }
                        } else {
                            arrayList3.add(vv9Var);
                        }
                    }
                }
            }
            arrayList.addAll(arrayList3);
        }
        while (true) {
            nka[] nkaVarArr = this.H.n0;
            if (i3 >= nkaVarArr.length) {
                break;
            }
            nka nkaVar = nkaVarArr[i3];
            if (nkaVar.F == 11) {
                nkaVar.w.e(true, true);
            }
            i3++;
        }
        if (this.y == null) {
            f();
        }
        jz9 jz9Var = this.G;
        gl.r(jz9Var);
        if (this.y != null) {
            j = 60;
        } else {
            j = 600;
        }
        gl.e3(jz9Var, j);
    }

    public final void F() {
        if (TextUtils.isEmpty(this.x) && this.y == null) {
            this.r = false;
            return;
        }
        TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
        int i = this.d;
        tL_messages_search.peer = ce7.s1(i).j1(pdc.h(i).e());
        tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterEmpty();
        tL_messages_search.q = this.x;
        e79 e79Var = this.y;
        if (e79Var != null) {
            tL_messages_search.flags |= 8;
            tL_messages_search.saved_reaction.add(e79Var.g());
        }
        ArrayList arrayList = this.h;
        if (arrayList.size() > 0) {
            tL_messages_search.offset_id = ((y57) b00.g(1, arrayList)).e1();
        }
        tL_messages_search.limit = 10;
        this.s = false;
        int i2 = this.F + 1;
        this.F = i2;
        i59 i59Var = new i59(this, i2, tL_messages_search, (byte) 9);
        if (this.y != null) {
            rg7 a0 = rg7.a0(i);
            a0.a.c(new gg7(a0, this.x, 0L, this.y.g(), 100, this.n.size(), false, new h35(this, i59Var, (byte) 2)));
            return;
        }
        i59Var.run();
    }

    public final void G(boolean z) {
        ArrayList arrayList;
        CharSequence a0;
        CharSequence charSequence;
        nka[] nkaVarArr = this.H.n0;
        ArrayList arrayList2 = this.f;
        arrayList2.clear();
        HashSet hashSet = new HashSet();
        int i = 0;
        while (true) {
            ArrayList arrayList3 = this.h;
            if (i >= arrayList3.size()) {
                break;
            }
            y57 y57Var = (y57) arrayList3.get(i);
            if (y57Var != null && !hashSet.contains(Integer.valueOf(y57Var.e1()))) {
                hashSet.add(Integer.valueOf(y57Var.e1()));
                arrayList2.add(y57Var);
            }
            i++;
        }
        int i2 = 0;
        while (true) {
            arrayList = this.n;
            if (i2 >= arrayList.size()) {
                break;
            }
            y57 y57Var2 = (y57) arrayList.get(i2);
            if (y57Var2 != null && !hashSet.contains(Integer.valueOf(y57Var2.e1()))) {
                hashSet.add(Integer.valueOf(y57Var2.e1()));
                arrayList2.add(y57Var2);
            }
            i2++;
        }
        if (!z || !arrayList.isEmpty()) {
            for (int i3 = 0; i3 < nkaVarArr.length; i3++) {
                if (nkaVarArr[i3].F == 11 && arrayList2.isEmpty() && this.e.isEmpty()) {
                    fsa fsaVar = nkaVarArr[i3].w.d;
                    if (this.y != null && TextUtils.isEmpty(this.x)) {
                        String M0 = sc6.M0(2131747887, null);
                        e79 e79Var = this.y;
                        Paint.FontMetricsInt fontMetricsInt = nkaVarArr[i3].w.d.getPaint().getFontMetricsInt();
                        if (!TextUtils.isEmpty(e79Var.f)) {
                            charSequence = e79Var.f;
                        } else {
                            SpannableString spannableString = new SpannableString("😀");
                            spannableString.setSpan(new gm(e79Var.g, fontMetricsInt), 0, spannableString.length(), 17);
                            charSequence = spannableString;
                        }
                        a0 = gl.H2(M0, charSequence, "%s");
                    } else {
                        a0 = sc6.a0(null, null, 2131747889, this.x);
                    }
                    fsaVar.setText(a0);
                    nkaVarArr[i3].w.f.setVisibility(8);
                    nkaVarArr[i3].w.e(false, true);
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
                hash = Objects.hash(1, Long.valueOf(((vv9) arrayList.get(i)).a));
            } else {
                i -= arrayList.size();
                ArrayList arrayList2 = this.f;
                if (i < arrayList2.size()) {
                    hash = Objects.hash(2, Long.valueOf(((y57) arrayList2.get(i)).P1()), Integer.valueOf(((y57) arrayList2.get(i)).e1()));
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
    public final void t(na9 na9Var, int i) {
        boolean z;
        if (i >= 0) {
            View view = na9Var.a;
            if (view instanceof xf3) {
                xf3 xf3Var = (xf3) view;
                if (i + 1 < b()) {
                    z = true;
                } else {
                    z = false;
                }
                xf3Var.t2 = z;
                ArrayList arrayList = this.e;
                if (i < arrayList.size()) {
                    vv9 vv9Var = (vv9) arrayList.get(i);
                    xf3Var.e0(vv9Var.a, vv9Var.d, vv9Var.c(), false, false);
                    return;
                }
                int size = i - arrayList.size();
                ArrayList arrayList2 = this.f;
                if (size < arrayList2.size()) {
                    y57 y57Var = (y57) arrayList2.get(size);
                    xf3Var.e0(y57Var.P1(), y57Var, y57Var.k.date, false, false);
                }
            }
        }
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        xl3 xl3Var = new xl3((byte) 2, this.c, true);
        sla slaVar = this.H;
        xl3Var.setDialogCellDelegate(slaVar);
        xl3Var.s0 = true;
        nrb.h(pqb.d6, slaVar.I1, xl3Var);
        return new na9(xl3Var);
    }
}
