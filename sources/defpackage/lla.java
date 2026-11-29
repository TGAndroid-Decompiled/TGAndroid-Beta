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
public final class lla extends t99 {
    public int F;
    public final zla H;
    public final Context c;
    public final int d;
    public boolean r;
    public String x;
    public l79 y;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public boolean s = false;
    public int w = 0;
    public int E = -1;
    public final xy9 G = new xy9(this, (byte) 28);

    public lla(zla zlaVar, Context context) {
        this.H = zlaVar;
        this.c = context;
        this.d = zlaVar.y1.getCurrentAccount();
        C(true);
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        return true;
    }

    public final void E(l79 l79Var, String str) {
        long j;
        String str2;
        if (TextUtils.equals(str, this.x)) {
            l79 l79Var2 = this.y;
            if (l79Var2 == null) {
                if (l79Var == null) {
                    return;
                }
            } else if (l79Var2.equals(l79Var)) {
                return;
            }
        }
        this.x = str;
        this.y = l79Var;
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
            gw9 G1 = ye7.t1(i2).G1();
            int i4 = G1.a;
            ArrayList arrayList2 = G1.j;
            ArrayList arrayList3 = new ArrayList();
            if (!TextUtils.isEmpty(str)) {
                String I3 = hm.I3(str.toLowerCase());
                for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                    fw9 fw9Var = (fw9) arrayList2.get(i5);
                    long j2 = fw9Var.a;
                    String str3 = null;
                    if (j2 == 2666000) {
                        str2 = nd6.M0(2131754213, null);
                    } else if (j2 == aec.h(i4).e()) {
                        str2 = nd6.M0(2131748025, null);
                        str3 = nd6.M0(2131745597, null);
                    } else if (fw9Var.a >= 0) {
                        str2 = nec.r(ye7.t1(i4).Y1(Long.valueOf(fw9Var.a)));
                    } else {
                        TLRPC.Chat N0 = ye7.t1(i4).N0(Long.valueOf(-fw9Var.a));
                        if (N0 != null) {
                            str2 = N0.title;
                        } else {
                            str2 = "";
                        }
                    }
                    if (str2 != null) {
                        String I32 = hm.I3(str2.toLowerCase());
                        if (!I32.startsWith(I3) && !I32.contains(" ".concat(I3))) {
                            if (str3 != null) {
                                String I33 = hm.I3(str3.toLowerCase());
                                if (I33.startsWith(I3) || I33.contains(" ".concat(I3))) {
                                    arrayList3.add(fw9Var);
                                }
                            }
                        } else {
                            arrayList3.add(fw9Var);
                        }
                    }
                }
            }
            arrayList.addAll(arrayList3);
        }
        while (true) {
            uka[] ukaVarArr = this.H.n0;
            if (i3 >= ukaVarArr.length) {
                break;
            }
            uka ukaVar = ukaVarArr[i3];
            if (ukaVar.F == 11) {
                ukaVar.w.e(true, true);
            }
            i3++;
        }
        if (this.y == null) {
            f();
        }
        xy9 xy9Var = this.G;
        hm.r(xy9Var);
        if (this.y != null) {
            j = 60;
        } else {
            j = 600;
        }
        hm.d3(xy9Var, j);
    }

    public final void F() {
        if (TextUtils.isEmpty(this.x) && this.y == null) {
            this.r = false;
            return;
        }
        TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
        int i = this.d;
        tL_messages_search.peer = ye7.t1(i).k1(aec.h(i).e());
        tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterEmpty();
        tL_messages_search.q = this.x;
        l79 l79Var = this.y;
        if (l79Var != null) {
            tL_messages_search.flags |= 8;
            tL_messages_search.saved_reaction.add(l79Var.g());
        }
        ArrayList arrayList = this.h;
        if (arrayList.size() > 0) {
            tL_messages_search.offset_id = ((s67) b10.g(1, arrayList)).e1();
        }
        tL_messages_search.limit = 10;
        this.s = false;
        int i2 = this.F + 1;
        this.F = i2;
        p59 p59Var = new p59(this, i2, tL_messages_search, (byte) 9);
        if (this.y != null) {
            nh7 a0 = nh7.a0(i);
            a0.a.c(new ch7(a0, this.x, 0L, this.y.g(), 100, this.n.size(), false, new c45(this, p59Var, (byte) 2)));
            return;
        }
        p59Var.run();
    }

    public final void G(boolean z) {
        ArrayList arrayList;
        CharSequence a0;
        CharSequence charSequence;
        uka[] ukaVarArr = this.H.n0;
        ArrayList arrayList2 = this.f;
        arrayList2.clear();
        HashSet hashSet = new HashSet();
        int i = 0;
        while (true) {
            ArrayList arrayList3 = this.h;
            if (i >= arrayList3.size()) {
                break;
            }
            s67 s67Var = (s67) arrayList3.get(i);
            if (s67Var != null && !hashSet.contains(Integer.valueOf(s67Var.e1()))) {
                hashSet.add(Integer.valueOf(s67Var.e1()));
                arrayList2.add(s67Var);
            }
            i++;
        }
        int i2 = 0;
        while (true) {
            arrayList = this.n;
            if (i2 >= arrayList.size()) {
                break;
            }
            s67 s67Var2 = (s67) arrayList.get(i2);
            if (s67Var2 != null && !hashSet.contains(Integer.valueOf(s67Var2.e1()))) {
                hashSet.add(Integer.valueOf(s67Var2.e1()));
                arrayList2.add(s67Var2);
            }
            i2++;
        }
        if (!z || !arrayList.isEmpty()) {
            for (int i3 = 0; i3 < ukaVarArr.length; i3++) {
                if (ukaVarArr[i3].F == 11 && arrayList2.isEmpty() && this.e.isEmpty()) {
                    osa osaVar = ukaVarArr[i3].w.d;
                    if (this.y != null && TextUtils.isEmpty(this.x)) {
                        String M0 = nd6.M0(2131747863, null);
                        l79 l79Var = this.y;
                        Paint.FontMetricsInt fontMetricsInt = ukaVarArr[i3].w.d.getPaint().getFontMetricsInt();
                        if (!TextUtils.isEmpty(l79Var.f)) {
                            charSequence = l79Var.f;
                        } else {
                            SpannableString spannableString = new SpannableString("😀");
                            spannableString.setSpan(new hn(l79Var.g, fontMetricsInt), 0, spannableString.length(), 17);
                            charSequence = spannableString;
                        }
                        a0 = hm.G2(M0, charSequence, "%s");
                    } else {
                        a0 = nd6.a0(null, null, 2131747865, this.x);
                    }
                    osaVar.setText(a0);
                    ukaVarArr[i3].w.f.setVisibility(8);
                    ukaVarArr[i3].w.e(false, true);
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
                hash = Objects.hash(1, Long.valueOf(((fw9) arrayList.get(i)).a));
            } else {
                i -= arrayList.size();
                ArrayList arrayList2 = this.f;
                if (i < arrayList2.size()) {
                    hash = Objects.hash(2, Long.valueOf(((s67) arrayList2.get(i)).P1()), Integer.valueOf(((s67) arrayList2.get(i)).e1()));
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
    public final void t(xa9 xa9Var, int i) {
        boolean z;
        if (i >= 0) {
            View view = xa9Var.a;
            if (view instanceof xg3) {
                xg3 xg3Var = (xg3) view;
                if (i + 1 < b()) {
                    z = true;
                } else {
                    z = false;
                }
                xg3Var.t2 = z;
                ArrayList arrayList = this.e;
                if (i < arrayList.size()) {
                    fw9 fw9Var = (fw9) arrayList.get(i);
                    xg3Var.f0(fw9Var.a, fw9Var.d, fw9Var.c(), false, false);
                    return;
                }
                int size = i - arrayList.size();
                ArrayList arrayList2 = this.f;
                if (size < arrayList2.size()) {
                    s67 s67Var = (s67) arrayList2.get(size);
                    xg3Var.f0(s67Var.P1(), s67Var, s67Var.k.date, false, false);
                }
            }
        }
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        um3 um3Var = new um3((byte) 2, this.c, true);
        zla zlaVar = this.H;
        um3Var.setDialogCellDelegate(zlaVar);
        um3Var.s0 = true;
        asb.h(brb.d6, zlaVar.I1, um3Var);
        return new xa9(um3Var);
    }
}
