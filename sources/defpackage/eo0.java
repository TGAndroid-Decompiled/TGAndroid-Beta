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
public final class eo0 extends oa {
    public final wue d;
    public rb9 f;
    public jp0 h;
    public jp0 n;
    public wi5 r;
    public jp0 s;
    public iqb w;
    public ArrayList e = new ArrayList();
    public final HashMap x = new HashMap();

    public eo0(wue wueVar) {
        this.d = wueVar;
        af2 af2Var = new af2(this, (byte) 4);
        wi7 c0 = wi7.c0(zhf.w0);
        c0.a.b(new e20(c0, af2Var, (byte) 11));
    }

    @Override
    public final boolean D(rc9 rc9Var) {
        int i = rc9Var.f;
        if (i != 2 && i != 11 && i != 8 && i != 10 && i != 15 && i != 12 && i != 17 && i != 18) {
            return false;
        }
        return true;
    }

    public final int F(iqb iqbVar) {
        Integer num;
        int i;
        lqb P0 = gg7.w1(zhf.w0).P0(iqbVar.id);
        if (P0 != null && (i = P0.participants_count) > 0) {
            return i;
        }
        HashMap hashMap = this.x;
        if (!hashMap.isEmpty() && (num = (Integer) hashMap.get(Long.valueOf(iqbVar.id))) != null) {
            return num.intValue();
        }
        return iqbVar.participants_count;
    }

    public final void G() {
        for (int i = 0; i < this.e.size(); i++) {
            if (((do0) this.e.get(i)).a == 7) {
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
        return ((do0) this.e.get(i)).a;
    }

    @Override
    public final void t(rc9 rc9Var, int i) {
        boolean z;
        int i2;
        int i3;
        long j;
        boolean z2;
        int i4 = rc9Var.f;
        View view = rc9Var.a;
        do0 do0Var = (do0) this.e.get(i);
        if (i4 != 0) {
            byc bycVar = null;
            if (i4 != 2) {
                if (i4 != 5) {
                    if (i4 != 6) {
                        if (i4 != 7) {
                            String str = "";
                            switch (i4) {
                                case 9:
                                    v82 v82Var = (v82) view;
                                    h4c h4cVar = do0Var.d;
                                    if (h4cVar != null) {
                                        if (h4cVar instanceof n4c) {
                                            iqb O0 = gg7.w1(zhf.w0).O0(Long.valueOf(h4cVar.chat_id));
                                            v82Var.f(O0, do0Var.i, do0Var.g, F(O0));
                                        } else if (h4cVar instanceof j4c) {
                                            iqb O02 = gg7.w1(zhf.w0).O0(Long.valueOf(h4cVar.channel_id));
                                            v82Var.f(O02, do0Var.i, do0Var.g, F(O02));
                                        }
                                    } else {
                                        iqb iqbVar = do0Var.e;
                                        v82Var.f(iqbVar, do0Var.i, do0Var.g, F(iqbVar));
                                    }
                                    v82Var.setChatDeleteListener(this.n);
                                    return;
                                case 10:
                                    ((r93) view).setDate(do0Var.h);
                                    return;
                                case 11:
                                    n48 n48Var = (n48) view;
                                    byte b = do0Var.l;
                                    boolean z3 = do0Var.b;
                                    boolean z4 = do0Var.g;
                                    List list = (List) do0Var.f;
                                    iqb iqbVar2 = this.w;
                                    yg0 yg0Var = n48Var.d;
                                    n48Var.s = b;
                                    boolean V = gd2.V(iqbVar2);
                                    if (b == 0) {
                                        if (V) {
                                            i3 = 2131753553;
                                        } else {
                                            i3 = 2131753554;
                                        }
                                        yg0Var.k(rf6.a0(null, null, i3, new Object[0]));
                                    } else if (b == 1) {
                                        if (V) {
                                            i2 = 2131753291;
                                        } else {
                                            i2 = 2131753292;
                                        }
                                        yg0Var.k(rf6.a0(null, null, i2, new Object[0]));
                                    }
                                    n48Var.f.a(z3, false);
                                    n48Var.setDivider(z4);
                                    bwe.W(n48Var.e, ave.h5, n48Var.a);
                                    if (list.size() == 0) {
                                        n48Var.setSubtitle(n48Var.e(rf6.M0(2131753477, null)));
                                        return;
                                    } else if (list.size() <= 3) {
                                        if (list.size() == 1) {
                                            n48Var.setSubtitle(n48Var.e(rf6.a0("BoostingFromAllCountries1", null, 2131753476, ((qjd) list.get(0)).default_name)));
                                            return;
                                        } else if (list.size() == 2) {
                                            n48Var.setSubtitle(n48Var.e(rf6.a0("BoostingFromAllCountries2", null, 2131753475, ((qjd) list.get(0)).default_name, ((qjd) list.get(1)).default_name)));
                                            return;
                                        } else {
                                            n48Var.setSubtitle(n48Var.e(rf6.a0("BoostingFromAllCountries3", null, 2131753474, ((qjd) list.get(0)).default_name, ((qjd) list.get(1)).default_name, ((qjd) list.get(2)).default_name)));
                                            return;
                                        }
                                    } else {
                                        n48Var.setSubtitle(n48Var.e(rf6.G(list.size(), "BoostingFromCountriesCount", new Object[0])));
                                        return;
                                    }
                                case 12:
                                    cu3 cu3Var = (cu3) view;
                                    TLObject tLObject = do0Var.m;
                                    int i5 = do0Var.i;
                                    int i6 = do0Var.j;
                                    long j2 = do0Var.h;
                                    CharSequence charSequence = do0Var.c;
                                    boolean z5 = do0Var.g;
                                    boolean z6 = do0Var.b;
                                    cu3Var.w = tLObject;
                                    yg0 yg0Var2 = cu3Var.d;
                                    if (i5 >= 12) {
                                        yg0Var2.k(rf6.G(1, "Years", new Object[0]));
                                    } else {
                                        yg0Var2.k(rf6.G(i5, "Months", new Object[0]));
                                    }
                                    StringBuilder sb = new StringBuilder();
                                    wj0 h = wj0.h();
                                    if (i6 > 0) {
                                        j = j2 / i6;
                                    } else {
                                        j = j2;
                                    }
                                    sb.append(h.e(j, charSequence.toString()));
                                    sb.append(" x ");
                                    sb.append(i6);
                                    cu3Var.setSubtitle(sb.toString());
                                    kpa kpaVar = cu3Var.s;
                                    wj0 h2 = wj0.h();
                                    if (i6 <= 0) {
                                        j2 = 0;
                                    }
                                    kpaVar.l(h2.e(j2, charSequence.toString()), false);
                                    cu3Var.setDivider(z5);
                                    cu3Var.f.a(z6, false);
                                    return;
                                case 13:
                                    whb whbVar = (whb) view;
                                    whbVar.setText(do0Var.c);
                                    int i7 = do0Var.i;
                                    xo xoVar = whbVar.r;
                                    if (i7 > 0) {
                                        str = rf6.G(i7, "BoostingBoostsCountTitle", Integer.valueOf(i7));
                                    }
                                    xoVar.a();
                                    xoVar.c(str, true, true);
                                    return;
                                case 14:
                                    ((hp0) view).setGiveaway((upc) do0Var.f);
                                    return;
                                case 15:
                                    qjb qjbVar = (qjb) view;
                                    CharSequence charSequence2 = do0Var.c;
                                    boolean z7 = do0Var.b;
                                    boolean z8 = do0Var.g;
                                    qjbVar.O = do0Var.l;
                                    qjbVar.f(charSequence2, z7, z8);
                                    return;
                                case 16:
                                    h54 h54Var = (h54) view;
                                    h54Var.setCount(do0Var.i);
                                    h54Var.setAfterTextChangedListener(this.s);
                                    return;
                                case 17:
                                    dya dyaVar = (dya) view;
                                    TLObject tLObject2 = do0Var.m;
                                    if (tLObject2 != null) {
                                        bycVar = (byc) tLObject2;
                                    }
                                    int i8 = do0Var.i;
                                    long j3 = do0Var.h;
                                    boolean z9 = do0Var.b;
                                    TextView textView = dyaVar.f;
                                    xo xoVar2 = dyaVar.e;
                                    if (dyaVar.r == bycVar) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    dyaVar.a.a(z9, z2);
                                    dyaVar.r = bycVar;
                                    if (z2) {
                                        xoVar2.a();
                                    }
                                    xo xoVar3 = dyaVar.d;
                                    if (bycVar == null) {
                                        xoVar3.c(dyaVar.h, false, true);
                                        xoVar2.c(dyaVar.n, z2, true);
                                        textView.setText("");
                                    } else {
                                        xoVar3.c(rf6.H(' ', "GiveawayStars", (int) bycVar.stars), false, true);
                                        xoVar2.c(rf6.H(',', "BoostingStarOptionPerUser", (int) j3), z2, true);
                                        textView.setText(wj0.h().e(bycVar.amount, bycVar.currency));
                                    }
                                    int i9 = i8 + 1;
                                    dyaVar.s = i9;
                                    if (!z2) {
                                        dyaVar.w.f(true, i9);
                                    }
                                    dyaVar.invalidate();
                                    return;
                                default:
                                    return;
                            }
                        }
                        gse gseVar = (gse) view;
                        gseVar.setText(do0Var.c);
                        gseVar.setBackground(do0Var.g);
                        return;
                    }
                    ((xi5) view).setText(do0Var.c);
                    return;
                }
                jqa jqaVar = (jqa) view;
                List list2 = do0Var.k;
                int i10 = do0Var.i;
                jqaVar.getClass();
                String[] strArr = new String[list2.size()];
                for (int i11 = 0; i11 < list2.size(); i11++) {
                    strArr[i11] = String.valueOf((Integer) list2.get(i11));
                }
                jqaVar.a.b(i10, null, strArr);
                jqaVar.setCallBack(this.h);
                return;
            }
            gp0 gp0Var = (gp0) view;
            byte b2 = do0Var.l;
            int i12 = do0Var.i;
            s8d s8dVar = (s8d) do0Var.f;
            boolean z10 = do0Var.b;
            wf0 wf0Var = gp0Var.c;
            wue wueVar = gp0Var.a;
            yg0 yg0Var3 = gp0Var.d;
            kpa kpaVar2 = gp0Var.e;
            nd0 nd0Var = gp0Var.b;
            if (gp0Var.s == b2) {
                z = true;
            } else {
                z = false;
            }
            gp0Var.s = b2;
            if (b2 == 0) {
                yg0Var3.k(rf6.M0(2131753496, null));
                gp0Var.setSubtitle(rf6.M0(2131753122, null));
                bwe.W(kpaVar2, ave.l5, wueVar);
                nd0Var.f(16);
                nd0Var.h(-15292942, -15630089);
                gp0Var.setDivider(true);
                bwe.Z(gp0Var, gp0Var.getContext(), 2131231239, ave.V6);
            } else if (b2 == 1) {
                yg0Var3.k(rf6.M0(2131753548, null));
                if (i12 == 1 && s8dVar != null) {
                    gp0Var.setSubtitle(gp0Var.e(c50.f(kpaVar2, iif.r(s8dVar), false, null, 0)));
                } else if (i12 > 0) {
                    gp0Var.setSubtitle(gp0Var.e(rf6.G(i12, "Recipient", new Object[0])));
                } else {
                    gp0Var.setSubtitle(gp0Var.e(rf6.M0(2131753240, null)));
                }
                bwe.W(kpaVar2, ave.h5, wueVar);
                nd0Var.f(6);
                nd0Var.h(-3905294, -6923014);
                gp0Var.setDivider(false);
                bwe.Z(gp0Var, gp0Var.getContext(), 2131231240, ave.V6);
            } else if (b2 == 2) {
                yg0Var3.k(rf6.M0(2131753287, null));
                if (i12 == 1 && s8dVar != null) {
                    gp0Var.setSubtitle(gp0Var.e(c50.f(kpaVar2, iif.r(s8dVar), false, null, 0)));
                } else if (i12 > 0) {
                    gp0Var.setSubtitle(gp0Var.e(rf6.G(i12, "Recipient", new Object[0])));
                } else {
                    gp0Var.setSubtitle(gp0Var.e(rf6.M0(2131753122, null)));
                }
                bwe.W(kpaVar2, ave.h5, wueVar);
                nd0Var.f(25);
                nd0Var.h(-3905294, -6923014);
                gp0Var.setDivider(true);
                bwe.Z(gp0Var, gp0Var.getContext(), 2131231239, ave.V6);
            } else if (b2 == 3) {
                yg0Var3.k(rre.b(rf6.M0(2131753212, null)));
                gp0Var.setSubtitle(rf6.M0(2131753122, null));
                bwe.W(kpaVar2, ave.l5, wueVar);
                nd0Var.f(26);
                nd0Var.h(-146917, -625593);
                gp0Var.setDivider(false);
                bwe.Z(gp0Var, gp0Var.getContext(), 2131231240, ave.V6);
            }
            gp0Var.f.a(z10, z);
            wf0Var.setImageDrawable(nd0Var);
            wf0Var.setRoundRadius(pm.M(20.0f));
            return;
        }
        wi5 wi5Var = (wi5) view;
        this.r = wi5Var;
        wi5Var.setBoostViaGifsText(this.w);
        this.r.setStars(do0Var.g);
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        w1b w1bVar;
        boolean z;
        Context context = viewGroup.getContext();
        wue wueVar = this.d;
        switch (i) {
            case 2:
                w1bVar = new gp0(context, wueVar);
                break;
            case 3:
                w1bVar = new View(context);
                break;
            case 4:
                int i2 = ave.U6;
                View igaVar = new iga(context, ave.u0(i2, wueVar), 0);
                bwe.h(i2, wueVar, igaVar);
                w1bVar = igaVar;
                break;
            case 5:
                w1bVar = new jqa(context, wueVar);
                break;
            case 6:
                View xi5Var = new xi5(context, ave.F6, 21, 15, 3, false, false, this.d);
                bwe.h(ave.b5, wueVar, xi5Var);
                w1bVar = xi5Var;
                break;
            case 7:
                w1bVar = new gse(context, wueVar);
                break;
            case 8:
                w1bVar = new ra(context, wueVar);
                break;
            case 9:
                w1bVar = new v82(context, wueVar);
                break;
            case 10:
                w1bVar = new r93(context, wueVar);
                break;
            case 11:
                ah0 ah0Var = new ah0(context, wueVar);
                ah0Var.c.setVisibility(8);
                w1bVar = ah0Var;
                break;
            case 12:
                w1bVar = new cu3(context, wueVar);
                break;
            case 13:
                View whbVar = new whb(context, wueVar);
                bwe.h(ave.b5, wueVar, whbVar);
                w1bVar = whbVar;
                break;
            case 14:
                w1bVar = new gp0(context, wueVar);
                break;
            case 15:
                vre vreVar = new vre(context, wueVar);
                vreVar.setHeight(50);
                w1bVar = vreVar;
                break;
            case 16:
                w1bVar = new h54(context, wueVar);
                break;
            case 17:
                w1bVar = new dya(context, wueVar);
                break;
            case 18:
                w1b w1bVar2 = new w1b(context);
                String M0 = rf6.M0(2131747368, null);
                if (w1bVar2.c == -1) {
                    z = true;
                } else {
                    z = false;
                }
                w1bVar2.c = -1;
                xo xoVar = w1bVar2.a;
                xoVar.c(M0, z, true);
                int i3 = ave.i6;
                ave.t0(i3);
                bwe.U(xoVar, i3, null);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                ImageView imageView = w1bVar2.b;
                bwe.s(imageView, i3, null, mode);
                if (z) {
                    imageView.animate().rotation(0.0f).setDuration(340L).setInterpolator(t43.h);
                } else {
                    imageView.setRotation(0.0f);
                }
                w1bVar2.d = false;
                w1bVar2.setWillNotDraw(true);
                w1bVar = w1bVar2;
                break;
            default:
                w1bVar = new wi5(context, wueVar);
                break;
        }
        return zo6.j(w1bVar, w1bVar, -1, -2);
    }
}
