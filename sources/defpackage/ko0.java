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
    public final ule d;
    public ch9 f;
    public qp0 h;
    public qp0 n;
    public am5 r;
    public qp0 s;
    public bxb w;
    public ArrayList e = new ArrayList();
    public final HashMap x = new HashMap();

    public ko0(ule uleVar) {
        this.d = uleVar;
        ng2 ng2Var = new ng2(this, (byte) 4);
        cn7 c0 = cn7.c0(t9f.w0);
        c0.a.b(new j20(c0, ng2Var, (byte) 11));
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        int i = ci9Var.f;
        if (i != 2 && i != 11 && i != 8 && i != 10 && i != 15 && i != 12 && i != 17 && i != 18) {
            return false;
        }
        return true;
    }

    public final int F(bxb bxbVar) {
        Integer num;
        int i;
        dxb P0 = mk7.w1(t9f.w0).P0(bxbVar.id);
        if (P0 != null && (i = P0.participants_count) > 0) {
            return i;
        }
        HashMap hashMap = this.x;
        if (!hashMap.isEmpty() && (num = (Integer) hashMap.get(Long.valueOf(bxbVar.id))) != null) {
            return num.intValue();
        }
        return bxbVar.participants_count;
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
    public final void t(ci9 ci9Var, int i) {
        boolean z;
        int i2;
        int i3;
        long j;
        boolean z2;
        int i4 = ci9Var.f;
        View view = ci9Var.a;
        jo0 jo0Var = (jo0) this.e.get(i);
        if (i4 != 0) {
            etc etcVar = null;
            if (i4 != 2) {
                if (i4 != 5) {
                    if (i4 != 6) {
                        if (i4 != 7) {
                            String str = "";
                            switch (i4) {
                                case 9:
                                    ca2 ca2Var = (ca2) view;
                                    g8c g8cVar = jo0Var.d;
                                    if (g8cVar != null) {
                                        if (g8cVar instanceof m8c) {
                                            bxb O0 = mk7.w1(t9f.w0).O0(Long.valueOf(g8cVar.chat_id));
                                            ca2Var.f(O0, jo0Var.i, jo0Var.g, F(O0));
                                        } else if (g8cVar instanceof i8c) {
                                            bxb O02 = mk7.w1(t9f.w0).O0(Long.valueOf(g8cVar.channel_id));
                                            ca2Var.f(O02, jo0Var.i, jo0Var.g, F(O02));
                                        }
                                    } else {
                                        bxb bxbVar = jo0Var.e;
                                        ca2Var.f(bxbVar, jo0Var.i, jo0Var.g, F(bxbVar));
                                    }
                                    ca2Var.setChatDeleteListener(this.n);
                                    return;
                                case 10:
                                    ((fb3) view).setDate(jo0Var.h);
                                    return;
                                case 11:
                                    x88 x88Var = (x88) view;
                                    byte b = jo0Var.l;
                                    boolean z3 = jo0Var.b;
                                    boolean z4 = jo0Var.g;
                                    List list = (List) jo0Var.f;
                                    bxb bxbVar2 = this.w;
                                    eh0 eh0Var = x88Var.d;
                                    x88Var.s = b;
                                    boolean V = qe2.V(bxbVar2);
                                    if (b == 0) {
                                        if (V) {
                                            i3 = 2131753553;
                                        } else {
                                            i3 = 2131753554;
                                        }
                                        eh0Var.k(fj6.a0(null, null, i3, new Object[0]));
                                    } else if (b == 1) {
                                        if (V) {
                                            i2 = 2131753291;
                                        } else {
                                            i2 = 2131753292;
                                        }
                                        eh0Var.k(fj6.a0(null, null, i2, new Object[0]));
                                    }
                                    x88Var.f.a(z3, false);
                                    x88Var.setDivider(z4);
                                    ane.W(x88Var.e, yle.h5, x88Var.a);
                                    if (list.size() == 0) {
                                        x88Var.setSubtitle(x88Var.e(fj6.M0(2131753477, null)));
                                        return;
                                    } else if (list.size() <= 3) {
                                        if (list.size() == 1) {
                                            x88Var.setSubtitle(x88Var.e(fj6.a0("BoostingFromAllCountries1", null, 2131753476, ((nbd) list.get(0)).default_name)));
                                            return;
                                        } else if (list.size() == 2) {
                                            x88Var.setSubtitle(x88Var.e(fj6.a0("BoostingFromAllCountries2", null, 2131753475, ((nbd) list.get(0)).default_name, ((nbd) list.get(1)).default_name)));
                                            return;
                                        } else {
                                            x88Var.setSubtitle(x88Var.e(fj6.a0("BoostingFromAllCountries3", null, 2131753474, ((nbd) list.get(0)).default_name, ((nbd) list.get(1)).default_name, ((nbd) list.get(2)).default_name)));
                                            return;
                                        }
                                    } else {
                                        x88Var.setSubtitle(x88Var.e(fj6.G(list.size(), "BoostingFromCountriesCount", new Object[0])));
                                        return;
                                    }
                                case 12:
                                    sv3 sv3Var = (sv3) view;
                                    TLObject tLObject = jo0Var.m;
                                    int i5 = jo0Var.i;
                                    int i6 = jo0Var.j;
                                    long j2 = jo0Var.h;
                                    CharSequence charSequence = jo0Var.c;
                                    boolean z5 = jo0Var.g;
                                    boolean z6 = jo0Var.b;
                                    sv3Var.w = tLObject;
                                    eh0 eh0Var2 = sv3Var.d;
                                    if (i5 >= 12) {
                                        eh0Var2.k(fj6.G(1, "Years", new Object[0]));
                                    } else {
                                        eh0Var2.k(fj6.G(i5, "Months", new Object[0]));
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
                                    sv3Var.setSubtitle(sb.toString());
                                    bwa bwaVar = sv3Var.s;
                                    ck0 h2 = ck0.h();
                                    if (i6 <= 0) {
                                        j2 = 0;
                                    }
                                    bwaVar.l(h2.e(j2, charSequence.toString()), false);
                                    sv3Var.setDivider(z5);
                                    sv3Var.f.a(z6, false);
                                    return;
                                case 13:
                                    hpb hpbVar = (hpb) view;
                                    hpbVar.setText(jo0Var.c);
                                    int i7 = jo0Var.i;
                                    vo voVar = hpbVar.r;
                                    if (i7 > 0) {
                                        str = fj6.G(i7, "BoostingBoostsCountTitle", Integer.valueOf(i7));
                                    }
                                    voVar.a();
                                    voVar.c(str, true, true);
                                    return;
                                case 14:
                                    ((op0) view).setGiveaway((ymc) jo0Var.f);
                                    return;
                                case 15:
                                    brb brbVar = (brb) view;
                                    CharSequence charSequence2 = jo0Var.c;
                                    boolean z7 = jo0Var.b;
                                    boolean z8 = jo0Var.g;
                                    brbVar.O = jo0Var.l;
                                    brbVar.f(charSequence2, z7, z8);
                                    return;
                                case 16:
                                    f74 f74Var = (f74) view;
                                    f74Var.setCount(jo0Var.i);
                                    f74Var.setAfterTextChangedListener(this.s);
                                    return;
                                case 17:
                                    z4b z4bVar = (z4b) view;
                                    TLObject tLObject2 = jo0Var.m;
                                    if (tLObject2 != null) {
                                        etcVar = (etc) tLObject2;
                                    }
                                    int i8 = jo0Var.i;
                                    long j3 = jo0Var.h;
                                    boolean z9 = jo0Var.b;
                                    TextView textView = z4bVar.f;
                                    vo voVar2 = z4bVar.e;
                                    if (z4bVar.r == etcVar) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    z4bVar.a.a(z9, z2);
                                    z4bVar.r = etcVar;
                                    if (z2) {
                                        voVar2.a();
                                    }
                                    vo voVar3 = z4bVar.d;
                                    if (etcVar == null) {
                                        voVar3.c(z4bVar.h, false, true);
                                        voVar2.c(z4bVar.n, z2, true);
                                        textView.setText("");
                                    } else {
                                        voVar3.c(fj6.H(' ', "GiveawayStars", (int) etcVar.stars), false, true);
                                        voVar2.c(fj6.H(',', "BoostingStarOptionPerUser", (int) j3), z2, true);
                                        textView.setText(ck0.h().e(etcVar.amount, etcVar.currency));
                                    }
                                    int i9 = i8 + 1;
                                    z4bVar.s = i9;
                                    if (!z2) {
                                        z4bVar.w.f(true, i9);
                                    }
                                    z4bVar.invalidate();
                                    return;
                                default:
                                    return;
                            }
                        }
                        eje ejeVar = (eje) view;
                        ejeVar.setText(jo0Var.c);
                        ejeVar.setBackground(jo0Var.g);
                        return;
                    }
                    ((bm5) view).setText(jo0Var.c);
                    return;
                }
                bxa bxaVar = (bxa) view;
                List list2 = jo0Var.k;
                int i10 = jo0Var.i;
                bxaVar.getClass();
                String[] strArr = new String[list2.size()];
                for (int i11 = 0; i11 < list2.size(); i11++) {
                    strArr[i11] = String.valueOf((Integer) list2.get(i11));
                }
                bxaVar.a.b(i10, null, strArr);
                bxaVar.setCallBack(this.h);
                return;
            }
            np0 np0Var = (np0) view;
            byte b2 = jo0Var.l;
            int i12 = jo0Var.i;
            k2d k2dVar = (k2d) jo0Var.f;
            boolean z10 = jo0Var.b;
            cg0 cg0Var = np0Var.c;
            ule uleVar = np0Var.a;
            eh0 eh0Var3 = np0Var.d;
            bwa bwaVar2 = np0Var.e;
            sd0 sd0Var = np0Var.b;
            if (np0Var.s == b2) {
                z = true;
            } else {
                z = false;
            }
            np0Var.s = b2;
            if (b2 == 0) {
                eh0Var3.k(fj6.M0(2131753496, null));
                np0Var.setSubtitle(fj6.M0(2131753122, null));
                ane.W(bwaVar2, yle.l5, uleVar);
                sd0Var.f(16);
                sd0Var.h(-15292942, -15630089);
                np0Var.setDivider(true);
                ane.Z(np0Var, np0Var.getContext(), 2131231239, yle.V6);
            } else if (b2 == 1) {
                eh0Var3.k(fj6.M0(2131753548, null));
                if (i12 == 1 && k2dVar != null) {
                    np0Var.setSubtitle(np0Var.e(h50.f(bwaVar2, faf.r(k2dVar), false, null, 0)));
                } else if (i12 > 0) {
                    np0Var.setSubtitle(np0Var.e(fj6.G(i12, "Recipient", new Object[0])));
                } else {
                    np0Var.setSubtitle(np0Var.e(fj6.M0(2131753240, null)));
                }
                ane.W(bwaVar2, yle.h5, uleVar);
                sd0Var.f(6);
                sd0Var.h(-3905294, -6923014);
                np0Var.setDivider(false);
                ane.Z(np0Var, np0Var.getContext(), 2131231240, yle.V6);
            } else if (b2 == 2) {
                eh0Var3.k(fj6.M0(2131753287, null));
                if (i12 == 1 && k2dVar != null) {
                    np0Var.setSubtitle(np0Var.e(h50.f(bwaVar2, faf.r(k2dVar), false, null, 0)));
                } else if (i12 > 0) {
                    np0Var.setSubtitle(np0Var.e(fj6.G(i12, "Recipient", new Object[0])));
                } else {
                    np0Var.setSubtitle(np0Var.e(fj6.M0(2131753122, null)));
                }
                ane.W(bwaVar2, yle.h5, uleVar);
                sd0Var.f(25);
                sd0Var.h(-3905294, -6923014);
                np0Var.setDivider(true);
                ane.Z(np0Var, np0Var.getContext(), 2131231239, yle.V6);
            } else if (b2 == 3) {
                eh0Var3.k(pie.b(fj6.M0(2131753212, null)));
                np0Var.setSubtitle(fj6.M0(2131753122, null));
                ane.W(bwaVar2, yle.l5, uleVar);
                sd0Var.f(26);
                sd0Var.h(-146917, -625593);
                np0Var.setDivider(false);
                ane.Z(np0Var, np0Var.getContext(), 2131231240, yle.V6);
            }
            np0Var.f.a(z10, z);
            cg0Var.setImageDrawable(sd0Var);
            cg0Var.setRoundRadius(nm.M(20.0f));
            return;
        }
        am5 am5Var = (am5) view;
        this.r = am5Var;
        am5Var.setBoostViaGifsText(this.w);
        this.r.setStars(jo0Var.g);
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        u8b u8bVar;
        boolean z;
        Context context = viewGroup.getContext();
        ule uleVar = this.d;
        switch (i) {
            case 2:
                u8bVar = new np0(context, uleVar);
                break;
            case 3:
                u8bVar = new View(context);
                break;
            case 4:
                int i2 = yle.U6;
                View tmaVar = new tma(context, yle.u0(i2, uleVar), 0);
                ane.h(i2, uleVar, tmaVar);
                u8bVar = tmaVar;
                break;
            case 5:
                u8bVar = new bxa(context, uleVar);
                break;
            case 6:
                View bm5Var = new bm5(context, yle.F6, 21, 15, 3, false, false, this.d);
                ane.h(yle.b5, uleVar, bm5Var);
                u8bVar = bm5Var;
                break;
            case 7:
                u8bVar = new eje(context, uleVar);
                break;
            case 8:
                u8bVar = new pa(context, uleVar);
                break;
            case 9:
                u8bVar = new ca2(context, uleVar);
                break;
            case 10:
                u8bVar = new fb3(context, uleVar);
                break;
            case 11:
                gh0 gh0Var = new gh0(context, uleVar);
                gh0Var.c.setVisibility(8);
                u8bVar = gh0Var;
                break;
            case 12:
                u8bVar = new sv3(context, uleVar);
                break;
            case 13:
                View hpbVar = new hpb(context, uleVar);
                ane.h(yle.b5, uleVar, hpbVar);
                u8bVar = hpbVar;
                break;
            case 14:
                u8bVar = new np0(context, uleVar);
                break;
            case 15:
                tie tieVar = new tie(context, uleVar);
                tieVar.setHeight(50);
                u8bVar = tieVar;
                break;
            case 16:
                u8bVar = new f74(context, uleVar);
                break;
            case 17:
                u8bVar = new z4b(context, uleVar);
                break;
            case 18:
                u8b u8bVar2 = new u8b(context);
                String M0 = fj6.M0(2131747368, null);
                if (u8bVar2.c == -1) {
                    z = true;
                } else {
                    z = false;
                }
                u8bVar2.c = -1;
                vo voVar = u8bVar2.a;
                voVar.c(M0, z, true);
                int i3 = yle.i6;
                yle.t0(i3);
                ane.U(voVar, i3, null);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                ImageView imageView = u8bVar2.b;
                ane.s(imageView, i3, null, mode);
                if (z) {
                    imageView.animate().rotation(0.0f).setDuration(340L).setInterpolator(i63.h);
                } else {
                    imageView.setRotation(0.0f);
                }
                u8bVar2.d = false;
                u8bVar2.setWillNotDraw(true);
                u8bVar = u8bVar2;
                break;
            default:
                u8bVar = new am5(context, uleVar);
                break;
        }
        return zt6.i(u8bVar, u8bVar, -1, -2);
    }
}
