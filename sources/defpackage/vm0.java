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
public final class vm0 extends ka {
    public final ysb d;
    public tb9 f;
    public do0 h;
    public do0 n;
    public li5 r;
    public do0 s;
    public TLRPC.Chat w;
    public ArrayList e = new ArrayList();
    public final HashMap x = new HashMap();

    public vm0(ysb ysbVar) {
        this.d = ysbVar;
        wf2 wf2Var = new wf2(this, (byte) 5);
        vi7 a0 = vi7.a0(bgc.t0);
        a0.a.c(new j30(a0, wf2Var, (byte) 8));
    }

    @Override
    public final boolean D(yc9 yc9Var) {
        int i = yc9Var.f;
        if (i != 2 && i != 11 && i != 8 && i != 10 && i != 15 && i != 12 && i != 17 && i != 18) {
            return false;
        }
        return true;
    }

    public final int F(TLRPC.Chat chat) {
        Integer num;
        int i;
        TLRPC.ChatFull N0 = fg7.s1(bgc.t0).N0(chat.id);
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
            if (((um0) this.e.get(i)).a == 7) {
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
        return ((um0) this.e.get(i)).a;
    }

    @Override
    public final void t(yc9 yc9Var, int i) {
        boolean z;
        int i2;
        int i3;
        long j;
        boolean z2;
        int i4 = yc9Var.f;
        View view = yc9Var.a;
        um0 um0Var = (um0) this.e.get(i);
        if (i4 != 0) {
            TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption = null;
            if (i4 != 2) {
                if (i4 != 5) {
                    if (i4 != 6) {
                        if (i4 != 7) {
                            String str = "";
                            switch (i4) {
                                case 9:
                                    k92 k92Var = (k92) view;
                                    TLRPC.InputPeer inputPeer = um0Var.d;
                                    if (inputPeer != null) {
                                        if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                                            TLRPC.Chat M0 = fg7.s1(bgc.t0).M0(Long.valueOf(inputPeer.chat_id));
                                            k92Var.f(M0, um0Var.i, um0Var.g, F(M0));
                                        } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                                            TLRPC.Chat M02 = fg7.s1(bgc.t0).M0(Long.valueOf(inputPeer.channel_id));
                                            k92Var.f(M02, um0Var.i, um0Var.g, F(M02));
                                        }
                                    } else {
                                        TLRPC.Chat chat = um0Var.e;
                                        k92Var.f(chat, um0Var.i, um0Var.g, F(chat));
                                    }
                                    k92Var.setChatDeleteListener(this.n);
                                    return;
                                case 10:
                                    ((ka3) view).setDate(um0Var.h);
                                    return;
                                case 11:
                                    s28 s28Var = (s28) view;
                                    byte b = um0Var.l;
                                    boolean z3 = um0Var.b;
                                    boolean z4 = um0Var.g;
                                    List list = (List) um0Var.f;
                                    TLRPC.Chat chat2 = this.w;
                                    pf0 pf0Var = s28Var.d;
                                    s28Var.s = b;
                                    boolean V = ae2.V(chat2);
                                    if (b == 0) {
                                        if (V) {
                                            i3 = 2131753583;
                                        } else {
                                            i3 = 2131753584;
                                        }
                                        pf0Var.k(ve6.a0(null, null, i3, new Object[0]));
                                    } else if (b == 1) {
                                        if (V) {
                                            i2 = 2131753321;
                                        } else {
                                            i2 = 2131753322;
                                        }
                                        pf0Var.k(ve6.a0(null, null, i2, new Object[0]));
                                    }
                                    s28Var.f.a(z3, false);
                                    s28Var.setDivider(z4);
                                    aub.W(s28Var.e, ctb.n5, s28Var.a);
                                    if (list.size() == 0) {
                                        s28Var.setSubtitle(s28Var.e(ve6.M0(2131753507, null)));
                                        return;
                                    } else if (list.size() <= 3) {
                                        if (list.size() == 1) {
                                            s28Var.setSubtitle(s28Var.e(ve6.a0("BoostingFromAllCountries1", null, 2131753506, ((TLRPC.TL_help_country) list.get(0)).default_name)));
                                            return;
                                        } else if (list.size() == 2) {
                                            s28Var.setSubtitle(s28Var.e(ve6.a0("BoostingFromAllCountries2", null, 2131753505, ((TLRPC.TL_help_country) list.get(0)).default_name, ((TLRPC.TL_help_country) list.get(1)).default_name)));
                                            return;
                                        } else {
                                            s28Var.setSubtitle(s28Var.e(ve6.a0("BoostingFromAllCountries3", null, 2131753504, ((TLRPC.TL_help_country) list.get(0)).default_name, ((TLRPC.TL_help_country) list.get(1)).default_name, ((TLRPC.TL_help_country) list.get(2)).default_name)));
                                            return;
                                        }
                                    } else {
                                        s28Var.setSubtitle(s28Var.e(ve6.G(list.size(), "BoostingFromCountriesCount", new Object[0])));
                                        return;
                                    }
                                case 12:
                                    lt3 lt3Var = (lt3) view;
                                    TLObject tLObject = um0Var.m;
                                    int i5 = um0Var.i;
                                    int i6 = um0Var.j;
                                    long j2 = um0Var.h;
                                    CharSequence charSequence = um0Var.c;
                                    boolean z5 = um0Var.g;
                                    boolean z6 = um0Var.b;
                                    lt3Var.w = tLObject;
                                    pf0 pf0Var2 = lt3Var.d;
                                    if (i5 >= 12) {
                                        pf0Var2.k(ve6.G(1, "Years", new Object[0]));
                                    } else {
                                        pf0Var2.k(ve6.G(i5, "Months", new Object[0]));
                                    }
                                    StringBuilder sb = new StringBuilder();
                                    ni0 h = ni0.h();
                                    if (i6 > 0) {
                                        j = j2 / i6;
                                    } else {
                                        j = j2;
                                    }
                                    sb.append(h.e(j, charSequence.toString()));
                                    sb.append(" x ");
                                    sb.append(i6);
                                    lt3Var.setSubtitle(sb.toString());
                                    dra draVar = lt3Var.s;
                                    ni0 h2 = ni0.h();
                                    if (i6 <= 0) {
                                        j2 = 0;
                                    }
                                    draVar.l(h2.e(j2, charSequence.toString()), false);
                                    lt3Var.setDivider(z5);
                                    lt3Var.f.a(z6, false);
                                    return;
                                case 13:
                                    wjb wjbVar = (wjb) view;
                                    wjbVar.setText(um0Var.c);
                                    int i7 = um0Var.i;
                                    hn hnVar = wjbVar.r;
                                    if (i7 > 0) {
                                        str = ve6.G(i7, "BoostingBoostsCountTitle", Integer.valueOf(i7));
                                    }
                                    hnVar.a();
                                    hnVar.c(str, true, true);
                                    return;
                                case 14:
                                    ((bo0) view).setGiveaway((TL_stories.PrepaidGiveaway) um0Var.f);
                                    return;
                                case 15:
                                    qlb qlbVar = (qlb) view;
                                    CharSequence charSequence2 = um0Var.c;
                                    boolean z7 = um0Var.b;
                                    boolean z8 = um0Var.g;
                                    qlbVar.L = um0Var.l;
                                    qlbVar.f(charSequence2, z7, z8);
                                    return;
                                case 16:
                                    g54 g54Var = (g54) view;
                                    g54Var.setCount(um0Var.i);
                                    g54Var.setAfterTextChangedListener(this.s);
                                    return;
                                case 17:
                                    a0b a0bVar = (a0b) view;
                                    TLObject tLObject2 = um0Var.m;
                                    if (tLObject2 != null) {
                                        tL_starsGiveawayOption = (TL_stars.TL_starsGiveawayOption) tLObject2;
                                    }
                                    int i8 = um0Var.i;
                                    long j3 = um0Var.h;
                                    boolean z9 = um0Var.b;
                                    TextView textView = a0bVar.f;
                                    hn hnVar2 = a0bVar.e;
                                    if (a0bVar.r == tL_starsGiveawayOption) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    a0bVar.a.a(z9, z2);
                                    a0bVar.r = tL_starsGiveawayOption;
                                    if (z2) {
                                        hnVar2.a();
                                    }
                                    hn hnVar3 = a0bVar.d;
                                    if (tL_starsGiveawayOption == null) {
                                        hnVar3.c(a0bVar.h, false, true);
                                        hnVar2.c(a0bVar.n, z2, true);
                                        textView.setText("");
                                    } else {
                                        hnVar3.c(ve6.H(' ', "GiveawayStars", (int) tL_starsGiveawayOption.stars), false, true);
                                        hnVar2.c(ve6.H(',', "BoostingStarOptionPerUser", (int) j3), z2, true);
                                        textView.setText(ni0.h().e(tL_starsGiveawayOption.amount, tL_starsGiveawayOption.currency));
                                    }
                                    int i9 = i8 + 1;
                                    a0bVar.s = i9;
                                    if (!z2) {
                                        a0bVar.w.e(true, i9);
                                    }
                                    a0bVar.invalidate();
                                    return;
                                default:
                                    return;
                            }
                        }
                        kqb kqbVar = (kqb) view;
                        kqbVar.setText(um0Var.c);
                        kqbVar.setBackground(um0Var.g);
                        return;
                    }
                    ((mi5) view).setText(um0Var.c);
                    return;
                }
                csa csaVar = (csa) view;
                List list2 = um0Var.k;
                int i10 = um0Var.i;
                csaVar.getClass();
                String[] strArr = new String[list2.size()];
                for (int i11 = 0; i11 < list2.size(); i11++) {
                    strArr[i11] = String.valueOf((Integer) list2.get(i11));
                }
                csaVar.a.b(i10, null, strArr);
                csaVar.setCallBack(this.h);
                return;
            }
            ao0 ao0Var = (ao0) view;
            byte b2 = um0Var.l;
            int i12 = um0Var.i;
            TLRPC.User user = (TLRPC.User) um0Var.f;
            boolean z10 = um0Var.b;
            ne0 ne0Var = ao0Var.c;
            ysb ysbVar = ao0Var.a;
            pf0 pf0Var3 = ao0Var.d;
            dra draVar2 = ao0Var.e;
            bc0 bc0Var = ao0Var.b;
            if (ao0Var.s == b2) {
                z = true;
            } else {
                z = false;
            }
            ao0Var.s = b2;
            if (b2 == 0) {
                pf0Var3.k(ve6.M0(2131753526, null));
                ao0Var.setSubtitle(ve6.M0(2131753152, null));
                aub.W(draVar2, ctb.r5, ysbVar);
                bc0Var.f(16);
                bc0Var.h(-15292942, -15630089);
                ao0Var.setDivider(true);
                aub.Z(ao0Var, ao0Var.getContext(), 2131231236, ctb.b7);
            } else if (b2 == 1) {
                pf0Var3.k(ve6.M0(2131753578, null));
                if (i12 == 1 && user != null) {
                    ao0Var.setSubtitle(ao0Var.e(m00.f(draVar2, ogc.r(user), false, null, 0)));
                } else if (i12 > 0) {
                    ao0Var.setSubtitle(ao0Var.e(ve6.G(i12, "Recipient", new Object[0])));
                } else {
                    ao0Var.setSubtitle(ao0Var.e(ve6.M0(2131753270, null)));
                }
                aub.W(draVar2, ctb.n5, ysbVar);
                bc0Var.f(6);
                bc0Var.h(-3905294, -6923014);
                ao0Var.setDivider(false);
                aub.Z(ao0Var, ao0Var.getContext(), 2131231237, ctb.b7);
            } else if (b2 == 2) {
                pf0Var3.k(ve6.M0(2131753317, null));
                if (i12 == 1 && user != null) {
                    ao0Var.setSubtitle(ao0Var.e(m00.f(draVar2, ogc.r(user), false, null, 0)));
                } else if (i12 > 0) {
                    ao0Var.setSubtitle(ao0Var.e(ve6.G(i12, "Recipient", new Object[0])));
                } else {
                    ao0Var.setSubtitle(ao0Var.e(ve6.M0(2131753152, null)));
                }
                aub.W(draVar2, ctb.n5, ysbVar);
                bc0Var.f(25);
                bc0Var.h(-3905294, -6923014);
                ao0Var.setDivider(true);
                aub.Z(ao0Var, ao0Var.getContext(), 2131231236, ctb.b7);
            } else if (b2 == 3) {
                pf0Var3.k(vpb.b(ve6.M0(2131753242, null)));
                ao0Var.setSubtitle(ve6.M0(2131753152, null));
                aub.W(draVar2, ctb.r5, ysbVar);
                bc0Var.f(26);
                bc0Var.h(-146917, -625593);
                ao0Var.setDivider(false);
                aub.Z(ao0Var, ao0Var.getContext(), 2131231237, ctb.b7);
            }
            ao0Var.f.a(z10, z);
            ne0Var.setImageDrawable(bc0Var);
            ne0Var.setRoundRadius(gl.M(20.0f));
            return;
        }
        li5 li5Var = (li5) view;
        this.r = li5Var;
        li5Var.setBoostViaGifsText(this.w);
        this.r.setStars(um0Var.g);
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        v3b v3bVar;
        boolean z;
        Context context = viewGroup.getContext();
        ysb ysbVar = this.d;
        switch (i) {
            case 2:
                v3bVar = new ao0(context, ysbVar);
                break;
            case 3:
                v3bVar = new View(context);
                break;
            case 4:
                int i2 = ctb.a7;
                View ohaVar = new oha(context, ctb.v0(i2, ysbVar), 0);
                aub.h(i2, ysbVar, ohaVar);
                v3bVar = ohaVar;
                break;
            case 5:
                v3bVar = new csa(context, ysbVar);
                break;
            case 6:
                View mi5Var = new mi5(context, ctb.L6, 21, 15, 3, false, false, this.d);
                aub.h(ctb.h5, ysbVar, mi5Var);
                v3bVar = mi5Var;
                break;
            case 7:
                v3bVar = new kqb(context, ysbVar);
                break;
            case 8:
                v3bVar = new na(context, ysbVar);
                break;
            case 9:
                v3bVar = new k92(context, ysbVar);
                break;
            case 10:
                v3bVar = new ka3(context, ysbVar);
                break;
            case 11:
                sf0 sf0Var = new sf0(context, ysbVar);
                sf0Var.c.setVisibility(8);
                v3bVar = sf0Var;
                break;
            case 12:
                v3bVar = new lt3(context, ysbVar);
                break;
            case 13:
                View wjbVar = new wjb(context, ysbVar);
                aub.h(ctb.h5, ysbVar, wjbVar);
                v3bVar = wjbVar;
                break;
            case 14:
                v3bVar = new ao0(context, ysbVar);
                break;
            case 15:
                zpb zpbVar = new zpb(context, ysbVar);
                zpbVar.setHeight(50);
                v3bVar = zpbVar;
                break;
            case 16:
                v3bVar = new g54(context, ysbVar);
                break;
            case 17:
                v3bVar = new a0b(context, ysbVar);
                break;
            case 18:
                v3b v3bVar2 = new v3b(context);
                String M0 = ve6.M0(2131747555, null);
                if (v3bVar2.c == -1) {
                    z = true;
                } else {
                    z = false;
                }
                v3bVar2.c = -1;
                hn hnVar = v3bVar2.a;
                hnVar.c(M0, z, true);
                int i3 = ctb.o6;
                ctb.u0(i3);
                aub.U(hnVar, i3, null);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                ImageView imageView = v3bVar2.b;
                aub.s(imageView, i3, null, mode);
                if (z) {
                    imageView.animate().rotation(0.0f).setDuration(340L).setInterpolator(q53.h);
                } else {
                    imageView.setRotation(0.0f);
                }
                v3bVar2.d = false;
                v3bVar2.setWillNotDraw(true);
                v3bVar = v3bVar2;
                break;
            default:
                v3bVar = new li5(context, ysbVar);
                break;
        }
        return sw6.h(v3bVar, v3bVar, -1, -2);
    }
}
