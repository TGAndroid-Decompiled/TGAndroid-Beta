package defpackage;

import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;
public final class tha extends bh9 {
    public final byte c;
    public int d;
    public final Object e;
    public final List f;
    public Object h;
    public final Object n;

    public tha(eve eveVar) {
        this.c = (byte) 1;
        this.n = eveVar;
        this.e = new ArrayList();
        this.f = new ArrayList();
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        byte b = this.c;
        return true;
    }

    @Override
    public final int b() {
        switch (this.c) {
            case 0:
                return this.f.size();
            default:
                return ((ArrayList) this.e).size();
        }
    }

    @Override
    public final void t(ci9 ci9Var, int i) {
        long j;
        String str;
        byte b = this.c;
        Object obj = this.n;
        boolean z = true;
        List list = this.f;
        switch (b) {
            case 0:
                ukc ukcVar = (ukc) obj;
                vha vhaVar = (vha) ci9Var.a;
                kqc kqcVar = (kqc) list.get(i);
                ukc ukcVar2 = kqcVar.peer;
                long j2 = ukcVar2.channel_id;
                if (j2 != 0) {
                    j = -j2;
                } else {
                    j = 0;
                }
                if (j == 0) {
                    long j3 = ukcVar2.user_id;
                    if (j3 != 0) {
                        j = j3;
                    }
                }
                int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                mk7 mk7Var = (mk7) this.h;
                if (i2 < 0) {
                    bxb O0 = mk7Var.O0(Long.valueOf(-j));
                    if (O0 != null) {
                        if (kqcVar.premium_required) {
                            StringBuilder sb = new StringBuilder();
                            String str2 = O0.title;
                            TextView textView = vhaVar.b;
                            sb.append((Object) TextUtils.ellipsize(str2, textView.getPaint(), this.d - nm.M(100.0f), TextUtils.TruncateAt.END));
                            sb.append(" d");
                            SpannableString spannableString = new SpannableString(sb.toString());
                            to2 to2Var = new to2(2131232260, 0);
                            to2Var.n = 1;
                            to2Var.c(nm.M(14.0f));
                            to2Var.a(yle.w6);
                            spannableString.setSpan(to2Var, spannableString.length() - 1, spannableString.length(), 33);
                            textView.setEllipsize(null);
                            textView.setText(spannableString);
                        } else {
                            vhaVar.b.setEllipsize(TextUtils.TruncateAt.END);
                            vhaVar.b.setText(O0.title);
                        }
                        TextView textView2 = vhaVar.c;
                        if (qe2.T(O0) && !O0.megagroup) {
                            str = "Subscribers";
                        } else {
                            str = "Members";
                        }
                        textView2.setText(fj6.G(O0.participants_count, str, new Object[0]));
                        vhaVar.a.setAvatar(O0);
                    }
                    rva rvaVar = vhaVar.a;
                    if (ukcVar == null ? i != 0 : ukcVar.channel_id != ukcVar2.channel_id) {
                        z = false;
                    }
                    rvaVar.a(z, false);
                    return;
                }
                k2d b2 = mk7Var.b2(Long.valueOf(j));
                if (b2 != null) {
                    vhaVar.b.setText(faf.r(b2));
                    vhaVar.c.setText(fj6.M0(2131742759, null));
                    vhaVar.a.setAvatar(b2);
                }
                rva rvaVar2 = vhaVar.a;
                if (ukcVar == null ? i != 0 : ukcVar.user_id != ukcVar2.user_id) {
                    z = false;
                }
                rvaVar2.a(z, false);
                return;
            default:
                ArrayList arrayList = (ArrayList) this.e;
                bxb bxbVar = (bxb) arrayList.get(i);
                String str3 = (String) ((ArrayList) list).get(i);
                sj5 sj5Var = (sj5) ci9Var.a;
                String str4 = bxbVar.title;
                if (i == arrayList.size() - 1) {
                    z = false;
                }
                sj5Var.e(bxbVar, str4, str3, z);
                sj5Var.c(((eve) obj).x.contains(Long.valueOf(bxbVar.id)), false);
                return;
        }
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        switch (this.c) {
            case 0:
                return new ci9(new vha(viewGroup.getContext(), (ule) this.e));
            default:
                return new ci9(new sj5(viewGroup.getContext(), 1, 0, false));
        }
    }

    public tha(ule uleVar, List list, mk7 mk7Var, int i, ukc ukcVar) {
        this.c = (byte) 0;
        this.e = uleVar;
        this.f = list;
        this.h = mk7Var;
        this.d = i;
        this.n = ukcVar;
    }
}
