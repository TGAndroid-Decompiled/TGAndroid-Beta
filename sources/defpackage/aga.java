package defpackage;

import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;
public final class aga extends jf9 {
    public final byte c;
    public int d;
    public final Object e;
    public final List f;
    public Object h;
    public final Object n;

    public aga(dse dseVar) {
        this.c = (byte) 1;
        this.n = dseVar;
        this.e = new ArrayList();
        this.f = new ArrayList();
    }

    @Override
    public final boolean D(kg9 kg9Var) {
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
    public final void t(kg9 kg9Var, int i) {
        long j;
        String str;
        byte b = this.c;
        Object obj = this.n;
        boolean z = true;
        List list = this.f;
        switch (b) {
            case 0:
                cic cicVar = (cic) obj;
                cga cgaVar = (cga) kg9Var.a;
                snc sncVar = (snc) list.get(i);
                cic cicVar2 = sncVar.peer;
                long j2 = cicVar2.channel_id;
                if (j2 != 0) {
                    j = -j2;
                } else {
                    j = 0;
                }
                if (j == 0) {
                    long j3 = cicVar2.user_id;
                    if (j3 != 0) {
                        j = j3;
                    }
                }
                int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                gj7 gj7Var = (gj7) this.h;
                if (i2 < 0) {
                    tub O0 = gj7Var.O0(Long.valueOf(-j));
                    if (O0 != null) {
                        if (sncVar.premium_required) {
                            StringBuilder sb = new StringBuilder();
                            String str2 = O0.title;
                            TextView textView = cgaVar.b;
                            sb.append((Object) TextUtils.ellipsize(str2, textView.getPaint(), this.d - nm.M(100.0f), TextUtils.TruncateAt.END));
                            sb.append(" d");
                            SpannableString spannableString = new SpannableString(sb.toString());
                            so2 so2Var = new so2(2131232260, 0);
                            so2Var.n = 1;
                            so2Var.c(nm.M(14.0f));
                            so2Var.a(aje.w6);
                            spannableString.setSpan(so2Var, spannableString.length() - 1, spannableString.length(), 33);
                            textView.setEllipsize(null);
                            textView.setText(spannableString);
                        } else {
                            cgaVar.b.setEllipsize(TextUtils.TruncateAt.END);
                            cgaVar.b.setText(O0.title);
                        }
                        TextView textView2 = cgaVar.c;
                        if (pe2.T(O0) && !O0.megagroup) {
                            str = "Subscribers";
                        } else {
                            str = "Members";
                        }
                        textView2.setText(ki6.G(O0.participants_count, str, new Object[0]));
                        cgaVar.a.setAvatar(O0);
                    }
                    xta xtaVar = cgaVar.a;
                    if (cicVar == null ? i != 0 : cicVar.channel_id != cicVar2.channel_id) {
                        z = false;
                    }
                    xtaVar.a(z, false);
                    return;
                }
                qzc b2 = gj7Var.b2(Long.valueOf(j));
                if (b2 != null) {
                    cgaVar.b.setText(n6f.r(b2));
                    cgaVar.c.setText(ki6.M0(2131742794, null));
                    cgaVar.a.setAvatar(b2);
                }
                xta xtaVar2 = cgaVar.a;
                if (cicVar == null ? i != 0 : cicVar.user_id != cicVar2.user_id) {
                    z = false;
                }
                xtaVar2.a(z, false);
                return;
            default:
                ArrayList arrayList = (ArrayList) this.e;
                tub tubVar = (tub) arrayList.get(i);
                String str3 = (String) ((ArrayList) list).get(i);
                qj5 qj5Var = (qj5) kg9Var.a;
                String str4 = tubVar.title;
                if (i == arrayList.size() - 1) {
                    z = false;
                }
                qj5Var.e(tubVar, str4, str3, z);
                qj5Var.c(((dse) obj).x.contains(Long.valueOf(tubVar.id)), false);
                return;
        }
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        switch (this.c) {
            case 0:
                return new kg9(new cga(viewGroup.getContext(), (wie) this.e));
            default:
                return new kg9(new qj5(viewGroup.getContext(), 1, 0, false));
        }
    }

    public aga(wie wieVar, List list, gj7 gj7Var, int i, cic cicVar) {
        this.c = (byte) 0;
        this.e = wieVar;
        this.f = list;
        this.h = gj7Var;
        this.d = i;
        this.n = cicVar;
    }
}
