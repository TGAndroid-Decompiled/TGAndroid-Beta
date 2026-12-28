package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.telegram.tgnet.TLObject;
public final class ko0 extends ma {
    public final wie d;
    public kf9 f;
    public qp0 h;
    public qp0 n;
    public yl5 r;
    public qp0 s;
    public tub w;
    public ArrayList e = new ArrayList();
    public final HashMap x = new HashMap();

    public ko0(wie wieVar) {
        this.d = wieVar;
        mg2 mg2Var = new mg2(this, (byte) 4);
        xl7 b0 = xl7.b0(b6f.w0);
        b0.a.b(new j20(b0, mg2Var, (byte) 11));
    }

    @Override
    public final boolean D(kg9 kg9Var) {
        int i = kg9Var.f;
        if (i != 2 && i != 11 && i != 8 && i != 10 && i != 15 && i != 12 && i != 17 && i != 18) {
            return false;
        }
        return true;
    }

    public final int F(tub tubVar) {
        Integer num;
        int i;
        vub P0 = gj7.w1(b6f.w0).P0(tubVar.id);
        if (P0 != null && (i = P0.participants_count) > 0) {
            return i;
        }
        HashMap hashMap = this.x;
        if (!hashMap.isEmpty() && (num = (Integer) hashMap.get(Long.valueOf(tubVar.id))) != null) {
            return num.intValue();
        }
        return tubVar.participants_count;
    }

    public final void G() {
        for (int i = 0; i < this.e.size(); i++) {
            if (((jo0) this.e.get(i)).a == 7) {
                g(i);
            }
        }
    }

    @Override
    public final int b() {
        return this.e.size();
    }

    @Override
    public final int d(int i) {
        return ((jo0) this.e.get(i)).a;
    }

    @Override
    public final void t(kg9 kg9Var, int i) {
        boolean z;
        int i2;
        int i3;
        long j;
        boolean z2;
        int i4 = kg9Var.f;
        View view = kg9Var.a;
        jo0 jo0Var = (jo0) this.e.get(i);
        if (i4 != 0) {
            mqc mqcVar = null;
            if (i4 != 2) {
                if (i4 != 5) {
                    if (i4 != 6) {
                        if (i4 != 7) {
                            String str = "";
                            switch (i4) {
                                case 9:
                                    ba2 ba2Var = (ba2) view;
                                    p5c p5cVar = jo0Var.d;
                                    if (p5cVar != null) {
                                        if (p5cVar instanceof v5c) {
                                            tub O0 = gj7.w1(b6f.w0).O0(Long.valueOf(p5cVar.chat_id));
                                            ba2Var.f(O0, jo0Var.i, jo0Var.g, F(O0));
                                        } else if (p5cVar instanceof r5c) {
                                            tub O02 = gj7.w1(b6f.w0).O0(Long.valueOf(p5cVar.channel_id));
                                            ba2Var.f(O02, jo0Var.i, jo0Var.g, F(O02));
                                        }
                                    } else {
                                        tub tubVar = jo0Var.e;
                                        ba2Var.f(tubVar, jo0Var.i, jo0Var.g, F(tubVar));
                                    }
                                    ba2Var.setChatDeleteListener(this.n);
                                    return;
                                case 10:
                                    ((eb3) view).setDate(jo0Var.h);
                                    return;
                                case 11:
                                    f78 f78Var = (f78) view;
                                    byte b = jo0Var.l;
                                    boolean z3 = jo0Var.b;
                                    boolean z4 = jo0Var.g;
                                    List list = (List) jo0Var.f;
                                    tub tubVar2 = this.w;
                                    eh0 eh0Var = f78Var.d;
                                    f78Var.s = b;
                                    boolean V = pe2.V(tubVar2);
                                    if (b == 0) {
                                        if (V) {
                                            i3 = 2131753553;
                                        } else {
                                            i3 = 2131753554;
                                        }
                                        eh0Var.k(ki6.a0(null, null, i3, new Object[0]));
                                    } else if (b == 1) {
                                        if (V) {
                                            i2 = 2131753291;
                                        } else {
                                            i2 = 2131753292;
                                        }
                                        eh0Var.k(ki6.a0(null, null, i2, new Object[0]));
                                    }
                                    f78Var.f.a(z3, false);
                                    f78Var.setDivider(z4);
                                    cke.W(f78Var.e, aje.h5, f78Var.a);
                                    if (list.size() == 0) {
                                        f78Var.setSubtitle(f78Var.e(ki6.M0(2131753477, null)));
                                        return;
                                    } else if (list.size() <= 3) {
                                        if (list.size() == 1) {
                                            f78Var.setSubtitle(f78Var.e(ki6.a0("BoostingFromAllCountries1", null, 2131753476, ((t8d) list.get(0)).default_name)));
                                            return;
                                        } else if (list.size() == 2) {
                                            f78Var.setSubtitle(f78Var.e(ki6.a0("BoostingFromAllCountries2", null, 2131753475, ((t8d) list.get(0)).default_name, ((t8d) list.get(1)).default_name)));
                                            return;
                                        } else {
                                            f78Var.setSubtitle(f78Var.e(ki6.a0("BoostingFromAllCountries3", null, 2131753474, ((t8d) list.get(0)).default_name, ((t8d) list.get(1)).default_name, ((t8d) list.get(2)).default_name)));
                                            return;
                                        }
                                    } else {
                                        f78Var.setSubtitle(f78Var.e(ki6.G(list.size(), "BoostingFromCountriesCount", new Object[0])));
                                        return;
                                    }
                                case 12:
                                    rv3 rv3Var = (rv3) view;
                                    TLObject tLObject = jo0Var.m;
                                    int i5 = jo0Var.i;
                                    int i6 = jo0Var.j;
                                    long j2 = jo0Var.h;
                                    CharSequence charSequence = jo0Var.c;
                                    boolean z5 = jo0Var.g;
                                    boolean z6 = jo0Var.b;
                                    rv3Var.w = tLObject;
                                    eh0 eh0Var2 = rv3Var.d;
                                    if (i5 >= 12) {
                                        eh0Var2.k(ki6.G(1, "Years", new Object[0]));
                                    } else {
                                        eh0Var2.k(ki6.G(i5, "Months", new Object[0]));
                                    }
                                    StringBuilder sb = new StringBuilder();
                                    ck0 h = ck0.h();
                                    if (i6 > 0) {
                                        j = j2 / i6;
                                    } else {
                                        j = j2;
                                    }
                                    sb.append(h.e(j, charSequence.toString()));
                                    sb.append(" x ");
                                    sb.append(i6);
                                    rv3Var.setSubtitle(sb.toString());
                                    hua huaVar = rv3Var.s;
                                    ck0 h2 = ck0.h();
                                    if (i6 <= 0) {
                                        j2 = 0;
                                    }
                                    huaVar.l(h2.e(j2, charSequence.toString()), false);
                                    rv3Var.setDivider(z5);
                                    rv3Var.f.a(z6, false);
                                    return;
                                case 13:
                                    zmb zmbVar = (zmb) view;
                                    zmbVar.setText(jo0Var.c);
                                    int i7 = jo0Var.i;
                                    vo voVar = zmbVar.r;
                                    if (i7 > 0) {
                                        str = ki6.G(i7, "BoostingBoostsCountTitle", Integer.valueOf(i7));
                                    }
                                    voVar.a();
                                    voVar.c(str, true, true);
                                    return;
                                case 14:
                                    ((op0) view).setGiveaway((gkc) jo0Var.f);
                                    return;
                                case 15:
                                    tob tobVar = (tob) view;
                                    CharSequence charSequence2 = jo0Var.c;
                                    boolean z7 = jo0Var.b;
                                    boolean z8 = jo0Var.g;
                                    tobVar.O = jo0Var.l;
                                    tobVar.f(charSequence2, z7, z8);
                                    return;
                                case 16:
                                    e74 e74Var = (e74) view;
                                    e74Var.setCount(jo0Var.i);
                                    e74Var.setAfterTextChangedListener(this.s);
                                    return;
                                case 17:
                                    g3b g3bVar = (g3b) view;
                                    TLObject tLObject2 = jo0Var.m;
                                    if (tLObject2 != null) {
                                        mqcVar = (mqc) tLObject2;
                                    }
                                    int i8 = jo0Var.i;
                                    long j3 = jo0Var.h;
                                    boolean z9 = jo0Var.b;
                                    TextView textView = g3bVar.f;
                                    vo voVar2 = g3bVar.e;
                                    if (g3bVar.r == mqcVar) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    g3bVar.a.a(z9, z2);
                                    g3bVar.r = mqcVar;
                                    if (z2) {
                                        voVar2.a();
                                    }
                                    vo voVar3 = g3bVar.d;
                                    if (mqcVar == null) {
                                        voVar3.c(g3bVar.h, false, true);
                                        voVar2.c(g3bVar.n, z2, true);
                                        textView.setText("");
                                    } else {
                                        voVar3.c(ki6.H(' ', "GiveawayStars", (int) mqcVar.stars), false, true);
                                        voVar2.c(ki6.H(',', "BoostingStarOptionPerUser", (int) j3), z2, true);
                                        textView.setText(ck0.h().e(mqcVar.amount, mqcVar.currency));
                                    }
                                    int i9 = i8 + 1;
                                    g3bVar.s = i9;
                                    if (!z2) {
                                        g3bVar.w.f(true, i9);
                                    }
                                    g3bVar.invalidate();
                                    return;
                                default:
                                    return;
                            }
                        }
                        ige igeVar = (ige) view;
                        igeVar.setText(jo0Var.c);
                        igeVar.setBackground(jo0Var.g);
                        return;
                    }
                    ((zl5) view).setText(jo0Var.c);
                    return;
                }
                gva gvaVar = (gva) view;
                List list2 = jo0Var.k;
                int i10 = jo0Var.i;
                gvaVar.getClass();
                String[] strArr = new String[list2.size()];
                for (int i11 = 0; i11 < list2.size(); i11++) {
                    strArr[i11] = String.valueOf((Integer) list2.get(i11));
                }
                gvaVar.a.b(i10, null, strArr);
                gvaVar.setCallBack(this.h);
                return;
            }
            np0 np0Var = (np0) view;
            byte b2 = jo0Var.l;
            int i12 = jo0Var.i;
            qzc qzcVar = (qzc) jo0Var.f;
            boolean z10 = jo0Var.b;
            cg0 cg0Var = np0Var.c;
            wie wieVar = np0Var.a;
            eh0 eh0Var3 = np0Var.d;
            hua huaVar2 = np0Var.e;
            sd0 sd0Var = np0Var.b;
            if (np0Var.s == b2) {
                z = true;
            } else {
                z = false;
            }
            np0Var.s = b2;
            if (b2 == 0) {
                eh0Var3.k(ki6.M0(2131753496, null));
                np0Var.setSubtitle(ki6.M0(2131753122, null));
                cke.W(huaVar2, aje.l5, wieVar);
                sd0Var.f(16);
                sd0Var.h(-15292942, -15630089);
                np0Var.setDivider(true);
                cke.Z(np0Var, np0Var.getContext(), 2131231239, aje.V6);
            } else if (b2 == 1) {
                eh0Var3.k(ki6.M0(2131753548, null));
                if (i12 == 1 && qzcVar != null) {
                    np0Var.setSubtitle(np0Var.e(h50.f(huaVar2, n6f.r(qzcVar), false, null, 0)));
                } else if (i12 > 0) {
                    np0Var.setSubtitle(np0Var.e(ki6.G(i12, "Recipient", new Object[0])));
                } else {
                    np0Var.setSubtitle(np0Var.e(ki6.M0(2131753240, null)));
                }
                cke.W(huaVar2, aje.h5, wieVar);
                sd0Var.f(6);
                sd0Var.h(-3905294, -6923014);
                np0Var.setDivider(false);
                cke.Z(np0Var, np0Var.getContext(), 2131231240, aje.V6);
            } else if (b2 == 2) {
                eh0Var3.k(ki6.M0(2131753287, null));
                if (i12 == 1 && qzcVar != null) {
                    np0Var.setSubtitle(np0Var.e(h50.f(huaVar2, n6f.r(qzcVar), false, null, 0)));
                } else if (i12 > 0) {
                    np0Var.setSubtitle(np0Var.e(ki6.G(i12, "Recipient", new Object[0])));
                } else {
                    np0Var.setSubtitle(np0Var.e(ki6.M0(2131753122, null)));
                }
                cke.W(huaVar2, aje.h5, wieVar);
                sd0Var.f(25);
                sd0Var.h(-3905294, -6923014);
                np0Var.setDivider(true);
                cke.Z(np0Var, np0Var.getContext(), 2131231239, aje.V6);
            } else if (b2 == 3) {
                eh0Var3.k(tfe.b(ki6.M0(2131753212, null)));
                np0Var.setSubtitle(ki6.M0(2131753122, null));
                cke.W(huaVar2, aje.l5, wieVar);
                sd0Var.f(26);
                sd0Var.h(-146917, -625593);
                np0Var.setDivider(false);
                cke.Z(np0Var, np0Var.getContext(), 2131231240, aje.V6);
            }
            np0Var.f.a(z10, z);
            cg0Var.setImageDrawable(sd0Var);
            cg0Var.setRoundRadius(nm.M(20.0f));
            return;
        }
        yl5 yl5Var = (yl5) view;
        this.r = yl5Var;
        yl5Var.setBoostViaGifsText(this.w);
        this.r.setStars(jo0Var.g);
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        b7b b7bVar;
        boolean z;
        Context context = viewGroup.getContext();
        wie wieVar = this.d;
        switch (i) {
            case 2:
                b7bVar = new np0(context, wieVar);
                break;
            case 3:
                b7bVar = new View(context);
                break;
            case 4:
                int i2 = aje.U6;
                View ykaVar = new yka(context, aje.u0(i2, wieVar), 0);
                cke.h(i2, wieVar, ykaVar);
                b7bVar = ykaVar;
                break;
            case 5:
                b7bVar = new gva(context, wieVar);
                break;
            case 6:
                View zl5Var = new zl5(context, aje.F6, 21, 15, 3, false, false, this.d);
                cke.h(aje.b5, wieVar, zl5Var);
                b7bVar = zl5Var;
                break;
            case 7:
                b7bVar = new ige(context, wieVar);
                break;
            case 8:
                b7bVar = new pa(context, wieVar);
                break;
            case 9:
                b7bVar = new ba2(context, wieVar);
                break;
            case 10:
                b7bVar = new eb3(context, wieVar);
                break;
            case 11:
                gh0 gh0Var = new gh0(context, wieVar);
                gh0Var.c.setVisibility(8);
                b7bVar = gh0Var;
                break;
            case 12:
                b7bVar = new rv3(context, wieVar);
                break;
            case 13:
                View zmbVar = new zmb(context, wieVar);
                cke.h(aje.b5, wieVar, zmbVar);
                b7bVar = zmbVar;
                break;
            case 14:
                b7bVar = new np0(context, wieVar);
                break;
            case 15:
                xfe xfeVar = new xfe(context, wieVar);
                xfeVar.setHeight(50);
                b7bVar = xfeVar;
                break;
            case 16:
                b7bVar = new e74(context, wieVar);
                break;
            case 17:
                b7bVar = new g3b(context, wieVar);
                break;
            case 18:
                b7b b7bVar2 = new b7b(context);
                String M0 = ki6.M0(2131747401, null);
                if (b7bVar2.c == -1) {
                    z = true;
                } else {
                    z = false;
                }
                b7bVar2.c = -1;
                vo voVar = b7bVar2.a;
                voVar.c(M0, z, true);
                int i3 = aje.i6;
                aje.t0(i3);
                cke.U(voVar, i3, null);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                ImageView imageView = b7bVar2.b;
                cke.s(imageView, i3, null, mode);
                if (z) {
                    imageView.animate().rotation(0.0f).setDuration(340L).setInterpolator(h63.h);
                } else {
                    imageView.setRotation(0.0f);
                }
                b7bVar2.d = false;
                b7bVar2.setWillNotDraw(true);
                b7bVar = b7bVar2;
                break;
            default:
                b7bVar = new yl5(context, wieVar);
                break;
        }
        return ss6.i(b7bVar, b7bVar, -1, -2);
    }
}
