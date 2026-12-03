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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
public final class hn0 extends la {
    public final rtb d;
    public lc9 f;
    public po0 h;
    public po0 n;
    public ej5 r;
    public po0 s;
    public TLRPC.Chat w;
    public ArrayList e = new ArrayList();
    public final HashMap x = new HashMap();

    public hn0(rtb rtbVar) {
        this.d = rtbVar;
        jg2 jg2Var = new jg2(this, (byte) 5);
        oj7 a0 = oj7.a0(xgc.t0);
        a0.a.c(new w30(a0, jg2Var, (byte) 8));
    }

    @Override
    public final boolean D(od9 od9Var) {
        int i = od9Var.f;
        if (i != 2 && i != 11 && i != 8 && i != 10 && i != 15 && i != 12 && i != 17 && i != 18) {
            return false;
        }
        return true;
    }

    public final int F(TLRPC.Chat chat) {
        Integer num;
        int i;
        TLRPC.ChatFull N0 = yg7.s1(xgc.t0).N0(chat.id);
        if (N0 != null && (i = N0.participants_count) > 0) {
            return i;
        }
        HashMap hashMap = this.x;
        if (!hashMap.isEmpty() && (num = (Integer) hashMap.get(Long.valueOf(chat.id))) != null) {
            return num.intValue();
        }
        return chat.participants_count;
    }

    public final void G() {
        for (int i = 0; i < this.e.size(); i++) {
            if (((gn0) this.e.get(i)).a == 7) {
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
        return ((gn0) this.e.get(i)).a;
    }

    @Override
    public final void t(od9 od9Var, int i) {
        boolean z;
        int i2;
        int i3;
        long j;
        boolean z2;
        int i4 = od9Var.f;
        View view = od9Var.a;
        gn0 gn0Var = (gn0) this.e.get(i);
        if (i4 != 0) {
            TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption = null;
            if (i4 != 2) {
                if (i4 != 5) {
                    if (i4 != 6) {
                        if (i4 != 7) {
                            String str = "";
                            switch (i4) {
                                case 9:
                                    x92 x92Var = (x92) view;
                                    TLRPC.InputPeer inputPeer = gn0Var.d;
                                    if (inputPeer != null) {
                                        if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                                            TLRPC.Chat M0 = yg7.s1(xgc.t0).M0(Long.valueOf(inputPeer.chat_id));
                                            x92Var.f(M0, gn0Var.i, gn0Var.g, F(M0));
                                        } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                                            TLRPC.Chat M02 = yg7.s1(xgc.t0).M0(Long.valueOf(inputPeer.channel_id));
                                            x92Var.f(M02, gn0Var.i, gn0Var.g, F(M02));
                                        }
                                    } else {
                                        TLRPC.Chat chat = gn0Var.e;
                                        x92Var.f(chat, gn0Var.i, gn0Var.g, F(chat));
                                    }
                                    x92Var.setChatDeleteListener(this.n);
                                    return;
                                case 10:
                                    ((db3) view).setDate(gn0Var.h);
                                    return;
                                case 11:
                                    i38 i38Var = (i38) view;
                                    byte b = gn0Var.l;
                                    boolean z3 = gn0Var.b;
                                    boolean z4 = gn0Var.g;
                                    List list = (List) gn0Var.f;
                                    TLRPC.Chat chat2 = this.w;
                                    cg0 cg0Var = i38Var.d;
                                    i38Var.s = b;
                                    boolean V = ne2.V(chat2);
                                    if (b == 0) {
                                        if (V) {
                                            i3 = 2131753583;
                                        } else {
                                            i3 = 2131753584;
                                        }
                                        cg0Var.k(of6.a0(null, null, i3, new Object[0]));
                                    } else if (b == 1) {
                                        if (V) {
                                            i2 = 2131753321;
                                        } else {
                                            i2 = 2131753322;
                                        }
                                        cg0Var.k(of6.a0(null, null, i2, new Object[0]));
                                    }
                                    i38Var.f.a(z3, false);
                                    i38Var.setDivider(z4);
                                    uub.W(i38Var.e, wtb.n5, i38Var.a);
                                    if (list.size() == 0) {
                                        i38Var.setSubtitle(i38Var.e(of6.M0(2131753507, null)));
                                        return;
                                    } else if (list.size() <= 3) {
                                        if (list.size() == 1) {
                                            i38Var.setSubtitle(i38Var.e(of6.a0("BoostingFromAllCountries1", null, 2131753506, ((TLRPC.TL_help_country) list.get(0)).default_name)));
                                            return;
                                        } else if (list.size() == 2) {
                                            i38Var.setSubtitle(i38Var.e(of6.a0("BoostingFromAllCountries2", null, 2131753505, ((TLRPC.TL_help_country) list.get(0)).default_name, ((TLRPC.TL_help_country) list.get(1)).default_name)));
                                            return;
                                        } else {
                                            i38Var.setSubtitle(i38Var.e(of6.a0("BoostingFromAllCountries3", null, 2131753504, ((TLRPC.TL_help_country) list.get(0)).default_name, ((TLRPC.TL_help_country) list.get(1)).default_name, ((TLRPC.TL_help_country) list.get(2)).default_name)));
                                            return;
                                        }
                                    } else {
                                        i38Var.setSubtitle(i38Var.e(of6.G(list.size(), "BoostingFromCountriesCount", new Object[0])));
                                        return;
                                    }
                                case 12:
                                    eu3 eu3Var = (eu3) view;
                                    TLObject tLObject = gn0Var.m;
                                    int i5 = gn0Var.i;
                                    int i6 = gn0Var.j;
                                    long j2 = gn0Var.h;
                                    CharSequence charSequence = gn0Var.c;
                                    boolean z5 = gn0Var.g;
                                    boolean z6 = gn0Var.b;
                                    eu3Var.w = tLObject;
                                    cg0 cg0Var2 = eu3Var.d;
                                    if (i5 >= 12) {
                                        cg0Var2.k(of6.G(1, "Years", new Object[0]));
                                    } else {
                                        cg0Var2.k(of6.G(i5, "Months", new Object[0]));
                                    }
                                    StringBuilder sb = new StringBuilder();
                                    aj0 h = aj0.h();
                                    if (i6 > 0) {
                                        j = j2 / i6;
                                    } else {
                                        j = j2;
                                    }
                                    sb.append(h.e(j, charSequence.toString()));
                                    sb.append(" x ");
                                    sb.append(i6);
                                    eu3Var.setSubtitle(sb.toString());
                                    tra traVar = eu3Var.s;
                                    aj0 h2 = aj0.h();
                                    if (i6 <= 0) {
                                        j2 = 0;
                                    }
                                    traVar.l(h2.e(j2, charSequence.toString()), false);
                                    eu3Var.setDivider(z5);
                                    eu3Var.f.a(z6, false);
                                    return;
                                case 13:
                                    pkb pkbVar = (pkb) view;
                                    pkbVar.setText(gn0Var.c);
                                    int i7 = gn0Var.i;
                                    un unVar = pkbVar.r;
                                    if (i7 > 0) {
                                        str = of6.G(i7, "BoostingBoostsCountTitle", Integer.valueOf(i7));
                                    }
                                    unVar.a();
                                    unVar.c(str, true, true);
                                    return;
                                case 14:
                                    ((no0) view).setGiveaway((TL_stories.PrepaidGiveaway) gn0Var.f);
                                    return;
                                case 15:
                                    jmb jmbVar = (jmb) view;
                                    CharSequence charSequence2 = gn0Var.c;
                                    boolean z7 = gn0Var.b;
                                    boolean z8 = gn0Var.g;
                                    jmbVar.L = gn0Var.l;
                                    jmbVar.f(charSequence2, z7, z8);
                                    return;
                                case 16:
                                    a64 a64Var = (a64) view;
                                    a64Var.setCount(gn0Var.i);
                                    a64Var.setAfterTextChangedListener(this.s);
                                    return;
                                case 17:
                                    t0b t0bVar = (t0b) view;
                                    TLObject tLObject2 = gn0Var.m;
                                    if (tLObject2 != null) {
                                        tL_starsGiveawayOption = (TL_stars.TL_starsGiveawayOption) tLObject2;
                                    }
                                    int i8 = gn0Var.i;
                                    long j3 = gn0Var.h;
                                    boolean z9 = gn0Var.b;
                                    TextView textView = t0bVar.f;
                                    un unVar2 = t0bVar.e;
                                    if (t0bVar.r == tL_starsGiveawayOption) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    t0bVar.a.a(z9, z2);
                                    t0bVar.r = tL_starsGiveawayOption;
                                    if (z2) {
                                        unVar2.a();
                                    }
                                    un unVar3 = t0bVar.d;
                                    if (tL_starsGiveawayOption == null) {
                                        unVar3.c(t0bVar.h, false, true);
                                        unVar2.c(t0bVar.n, z2, true);
                                        textView.setText("");
                                    } else {
                                        unVar3.c(of6.H(' ', "GiveawayStars", (int) tL_starsGiveawayOption.stars), false, true);
                                        unVar2.c(of6.H(',', "BoostingStarOptionPerUser", (int) j3), z2, true);
                                        textView.setText(aj0.h().e(tL_starsGiveawayOption.amount, tL_starsGiveawayOption.currency));
                                    }
                                    int i9 = i8 + 1;
                                    t0bVar.s = i9;
                                    if (!z2) {
                                        t0bVar.w.e(true, i9);
                                    }
                                    t0bVar.invalidate();
                                    return;
                                default:
                                    return;
                            }
                        }
                        erb erbVar = (erb) view;
                        erbVar.setText(gn0Var.c);
                        erbVar.setBackground(gn0Var.g);
                        return;
                    }
                    ((fj5) view).setText(gn0Var.c);
                    return;
                }
                vsa vsaVar = (vsa) view;
                List list2 = gn0Var.k;
                int i10 = gn0Var.i;
                vsaVar.getClass();
                String[] strArr = new String[list2.size()];
                for (int i11 = 0; i11 < list2.size(); i11++) {
                    strArr[i11] = String.valueOf((Integer) list2.get(i11));
                }
                vsaVar.a.b(i10, null, strArr);
                vsaVar.setCallBack(this.h);
                return;
            }
            mo0 mo0Var = (mo0) view;
            byte b2 = gn0Var.l;
            int i12 = gn0Var.i;
            TLRPC.User user = (TLRPC.User) gn0Var.f;
            boolean z10 = gn0Var.b;
            af0 af0Var = mo0Var.c;
            rtb rtbVar = mo0Var.a;
            cg0 cg0Var3 = mo0Var.d;
            tra traVar2 = mo0Var.e;
            oc0 oc0Var = mo0Var.b;
            if (mo0Var.s == b2) {
                z = true;
            } else {
                z = false;
            }
            mo0Var.s = b2;
            if (b2 == 0) {
                cg0Var3.k(of6.M0(2131753526, null));
                mo0Var.setSubtitle(of6.M0(2131753152, null));
                uub.W(traVar2, wtb.r5, rtbVar);
                oc0Var.f(16);
                oc0Var.h(-15292942, -15630089);
                mo0Var.setDivider(true);
                uub.Z(mo0Var, mo0Var.getContext(), 2131231236, wtb.b7);
            } else if (b2 == 1) {
                cg0Var3.k(of6.M0(2131753578, null));
                if (i12 == 1 && user != null) {
                    mo0Var.setSubtitle(mo0Var.e(z00.f(traVar2, lhc.r(user), false, null, 0)));
                } else if (i12 > 0) {
                    mo0Var.setSubtitle(mo0Var.e(of6.G(i12, "Recipient", new Object[0])));
                } else {
                    mo0Var.setSubtitle(mo0Var.e(of6.M0(2131753270, null)));
                }
                uub.W(traVar2, wtb.n5, rtbVar);
                oc0Var.f(6);
                oc0Var.h(-3905294, -6923014);
                mo0Var.setDivider(false);
                uub.Z(mo0Var, mo0Var.getContext(), 2131231237, wtb.b7);
            } else if (b2 == 2) {
                cg0Var3.k(of6.M0(2131753317, null));
                if (i12 == 1 && user != null) {
                    mo0Var.setSubtitle(mo0Var.e(z00.f(traVar2, lhc.r(user), false, null, 0)));
                } else if (i12 > 0) {
                    mo0Var.setSubtitle(mo0Var.e(of6.G(i12, "Recipient", new Object[0])));
                } else {
                    mo0Var.setSubtitle(mo0Var.e(of6.M0(2131753152, null)));
                }
                uub.W(traVar2, wtb.n5, rtbVar);
                oc0Var.f(25);
                oc0Var.h(-3905294, -6923014);
                mo0Var.setDivider(true);
                uub.Z(mo0Var, mo0Var.getContext(), 2131231236, wtb.b7);
            } else if (b2 == 3) {
                cg0Var3.k(pqb.b(of6.M0(2131753242, null)));
                mo0Var.setSubtitle(of6.M0(2131753152, null));
                uub.W(traVar2, wtb.r5, rtbVar);
                oc0Var.f(26);
                oc0Var.h(-146917, -625593);
                mo0Var.setDivider(false);
                uub.Z(mo0Var, mo0Var.getContext(), 2131231237, wtb.b7);
            }
            mo0Var.f.a(z10, z);
            af0Var.setImageDrawable(oc0Var);
            af0Var.setRoundRadius(ol.M(20.0f));
            return;
        }
        ej5 ej5Var = (ej5) view;
        this.r = ej5Var;
        ej5Var.setBoostViaGifsText(this.w);
        this.r.setStars(gn0Var.g);
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        o4b o4bVar;
        boolean z;
        Context context = viewGroup.getContext();
        rtb rtbVar = this.d;
        switch (i) {
            case 2:
                o4bVar = new mo0(context, rtbVar);
                break;
            case 3:
                o4bVar = new View(context);
                break;
            case 4:
                int i2 = wtb.a7;
                View eiaVar = new eia(context, wtb.v0(i2, rtbVar), 0);
                uub.h(i2, rtbVar, eiaVar);
                o4bVar = eiaVar;
                break;
            case 5:
                o4bVar = new vsa(context, rtbVar);
                break;
            case 6:
                View fj5Var = new fj5(context, wtb.L6, 21, 15, 3, false, false, this.d);
                uub.h(wtb.h5, rtbVar, fj5Var);
                o4bVar = fj5Var;
                break;
            case 7:
                o4bVar = new erb(context, rtbVar);
                break;
            case 8:
                o4bVar = new oa(context, rtbVar);
                break;
            case 9:
                o4bVar = new x92(context, rtbVar);
                break;
            case 10:
                o4bVar = new db3(context, rtbVar);
                break;
            case 11:
                fg0 fg0Var = new fg0(context, rtbVar);
                fg0Var.c.setVisibility(8);
                o4bVar = fg0Var;
                break;
            case 12:
                o4bVar = new eu3(context, rtbVar);
                break;
            case 13:
                View pkbVar = new pkb(context, rtbVar);
                uub.h(wtb.h5, rtbVar, pkbVar);
                o4bVar = pkbVar;
                break;
            case 14:
                o4bVar = new mo0(context, rtbVar);
                break;
            case 15:
                tqb tqbVar = new tqb(context, rtbVar);
                tqbVar.setHeight(50);
                o4bVar = tqbVar;
                break;
            case 16:
                o4bVar = new a64(context, rtbVar);
                break;
            case 17:
                o4bVar = new t0b(context, rtbVar);
                break;
            case 18:
                o4b o4bVar2 = new o4b(context);
                String M0 = of6.M0(2131747550, null);
                if (o4bVar2.c == -1) {
                    z = true;
                } else {
                    z = false;
                }
                o4bVar2.c = -1;
                un unVar = o4bVar2.a;
                unVar.c(M0, z, true);
                int i3 = wtb.o6;
                wtb.u0(i3);
                uub.U(unVar, i3, null);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                ImageView imageView = o4bVar2.b;
                uub.s(imageView, i3, null, mode);
                if (z) {
                    imageView.animate().rotation(0.0f).setDuration(340L).setInterpolator(j63.h);
                } else {
                    imageView.setRotation(0.0f);
                }
                o4bVar2.d = false;
                o4bVar2.setWillNotDraw(true);
                o4bVar = o4bVar2;
                break;
            default:
                o4bVar = new ej5(context, rtbVar);
                break;
        }
        return my6.h(o4bVar, o4bVar, -1, -2);
    }
}
