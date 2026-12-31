package defpackage;

import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;
public final class mba extends qb9 {
    public final byte c;
    public int d;
    public final Object e;
    public final List f;
    public Object h;
    public final Object n;

    public mba(a4f a4fVar) {
        this.c = (byte) 1;
        this.n = a4fVar;
        this.e = new ArrayList();
        this.f = new ArrayList();
    }

    @Override
    public final boolean D(rc9 rc9Var) {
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
    public final void t(rc9 rc9Var, int i) {
        long j;
        String str;
        byte b = this.c;
        Object obj = this.n;
        boolean z = true;
        List list = this.f;
        switch (b) {
            case 0:
                bnc bncVar = (bnc) obj;
                oba obaVar = (oba) rc9Var.a;
                tuc tucVar = (tuc) list.get(i);
                bnc bncVar2 = tucVar.peer;
                long j2 = bncVar2.channel_id;
                if (j2 != 0) {
                    j = -j2;
                } else {
                    j = 0;
                }
                if (j == 0) {
                    long j3 = bncVar2.user_id;
                    if (j3 != 0) {
                        j = j3;
                    }
                }
                int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                gg7 gg7Var = (gg7) this.h;
                if (i2 < 0) {
                    iqb O0 = gg7Var.O0(Long.valueOf(-j));
                    if (O0 != null) {
                        if (tucVar.premium_required) {
                            StringBuilder sb = new StringBuilder();
                            String str2 = O0.title;
                            TextView textView = obaVar.b;
                            sb.append((Object) TextUtils.ellipsize(str2, textView.getPaint(), this.d - pm.M(100.0f), TextUtils.TruncateAt.END));
                            sb.append(" d");
                            SpannableString spannableString = new SpannableString(sb.toString());
                            fn2 fn2Var = new fn2(2131232260, 0);
                            fn2Var.n = 1;
                            fn2Var.c(pm.M(14.0f));
                            fn2Var.a(ave.w6);
                            spannableString.setSpan(fn2Var, spannableString.length() - 1, spannableString.length(), 33);
                            textView.setEllipsize(null);
                            textView.setText(spannableString);
                        } else {
                            obaVar.b.setEllipsize(TextUtils.TruncateAt.END);
                            obaVar.b.setText(O0.title);
                        }
                        TextView textView2 = obaVar.c;
                        if (gd2.T(O0) && !O0.megagroup) {
                            str = "Subscribers";
                        } else {
                            str = "Members";
                        }
                        textView2.setText(rf6.G(O0.participants_count, str, new Object[0]));
                        obaVar.a.setAvatar(O0);
                    }
                    apa apaVar = obaVar.a;
                    if (bncVar == null ? i != 0 : bncVar.channel_id != bncVar2.channel_id) {
                        z = false;
                    }
                    apaVar.a(z, false);
                    return;
                }
                s8d b2 = gg7Var.b2(Long.valueOf(j));
                if (b2 != null) {
                    obaVar.b.setText(iif.r(b2));
                    obaVar.c.setText(rf6.M0(2131742757, null));
                    obaVar.a.setAvatar(b2);
                }
                apa apaVar2 = obaVar.a;
                if (bncVar == null ? i != 0 : bncVar.user_id != bncVar2.user_id) {
                    z = false;
                }
                apaVar2.a(z, false);
                return;
            default:
                ArrayList arrayList = (ArrayList) this.e;
                iqb iqbVar = (iqb) arrayList.get(i);
                String str3 = (String) ((ArrayList) list).get(i);
                tg5 tg5Var = (tg5) rc9Var.a;
                String str4 = iqbVar.title;
                if (i == arrayList.size() - 1) {
                    z = false;
                }
                tg5Var.e(iqbVar, str4, str3, z);
                tg5Var.c(((a4f) obj).x.contains(Long.valueOf(iqbVar.id)), false);
                return;
        }
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        switch (this.c) {
            case 0:
                return new rc9(new oba(viewGroup.getContext(), (wue) this.e));
            default:
                return new rc9(new tg5(viewGroup.getContext(), 1, 0, false));
        }
    }

    public mba(wue wueVar, List list, gg7 gg7Var, int i, bnc bncVar) {
        this.c = (byte) 0;
        this.e = wueVar;
        this.f = list;
        this.h = gg7Var;
        this.d = i;
        this.n = bncVar;
    }
}
