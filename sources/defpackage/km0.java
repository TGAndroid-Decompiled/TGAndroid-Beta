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
public final class km0 extends ka {
    public final kqb d;
    public l99 f;
    public sn0 h;
    public sn0 n;
    public jg5 r;
    public sn0 s;
    public TLRPC.Chat w;
    public ArrayList e = new ArrayList();
    public final HashMap x = new HashMap();

    public km0(kqb kqbVar) {
        this.d = kqbVar;
        cf2 cf2Var = new cf2(this, (byte) 5);
        rg7 a0 = rg7.a0(pdc.t0);
        a0.a.c(new z20(a0, cf2Var, (byte) 8));
    }

    @Override
    public final boolean D(na9 na9Var) {
        int i = na9Var.f;
        if (i != 2 && i != 11 && i != 8 && i != 10 && i != 15 && i != 12 && i != 17 && i != 18) {
            return false;
        }
        return true;
    }

    public final int F(TLRPC.Chat chat) {
        Integer num;
        int i;
        TLRPC.ChatFull N0 = ce7.s1(pdc.t0).N0(chat.id);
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
            if (((jm0) this.e.get(i)).a == 7) {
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
        return ((jm0) this.e.get(i)).a;
    }

    @Override
    public final void t(na9 na9Var, int i) {
        boolean z;
        int i2;
        int i3;
        long j;
        boolean z2;
        int i4 = na9Var.f;
        View view = na9Var.a;
        jm0 jm0Var = (jm0) this.e.get(i);
        if (i4 != 0) {
            TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption = null;
            if (i4 != 2) {
                if (i4 != 5) {
                    if (i4 != 6) {
                        if (i4 != 7) {
                            String str = "";
                            switch (i4) {
                                case 9:
                                    p82 p82Var = (p82) view;
                                    TLRPC.InputPeer inputPeer = jm0Var.d;
                                    if (inputPeer != null) {
                                        if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                                            TLRPC.Chat M0 = ce7.s1(pdc.t0).M0(Long.valueOf(inputPeer.chat_id));
                                            p82Var.f(M0, jm0Var.i, jm0Var.g, F(M0));
                                        } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                                            TLRPC.Chat M02 = ce7.s1(pdc.t0).M0(Long.valueOf(inputPeer.channel_id));
                                            p82Var.f(M02, jm0Var.i, jm0Var.g, F(M02));
                                        }
                                    } else {
                                        TLRPC.Chat chat = jm0Var.e;
                                        p82Var.f(chat, jm0Var.i, jm0Var.g, F(chat));
                                    }
                                    p82Var.setChatDeleteListener(this.n);
                                    return;
                                case 10:
                                    ((n93) view).setDate(jm0Var.h);
                                    return;
                                case 11:
                                    h08 h08Var = (h08) view;
                                    byte b = jm0Var.l;
                                    boolean z3 = jm0Var.b;
                                    boolean z4 = jm0Var.g;
                                    List list = (List) jm0Var.f;
                                    TLRPC.Chat chat2 = this.w;
                                    ff0 ff0Var = h08Var.d;
                                    h08Var.s = b;
                                    boolean V = fd2.V(chat2);
                                    if (b == 0) {
                                        if (V) {
                                            i3 = 2131753583;
                                        } else {
                                            i3 = 2131753584;
                                        }
                                        ff0Var.k(sc6.a0(null, null, i3, new Object[0]));
                                    } else if (b == 1) {
                                        if (V) {
                                            i2 = 2131753321;
                                        } else {
                                            i2 = 2131753322;
                                        }
                                        ff0Var.k(sc6.a0(null, null, i2, new Object[0]));
                                    }
                                    h08Var.f.a(z3, false);
                                    h08Var.setDivider(z4);
                                    nrb.W(h08Var.e, pqb.n5, h08Var.a);
                                    if (list.size() == 0) {
                                        h08Var.setSubtitle(h08Var.e(sc6.M0(2131753507, null)));
                                        return;
                                    } else if (list.size() <= 3) {
                                        if (list.size() == 1) {
                                            h08Var.setSubtitle(h08Var.e(sc6.a0("BoostingFromAllCountries1", null, 2131753506, ((TLRPC.TL_help_country) list.get(0)).default_name)));
                                            return;
                                        } else if (list.size() == 2) {
                                            h08Var.setSubtitle(h08Var.e(sc6.a0("BoostingFromAllCountries2", null, 2131753505, ((TLRPC.TL_help_country) list.get(0)).default_name, ((TLRPC.TL_help_country) list.get(1)).default_name)));
                                            return;
                                        } else {
                                            h08Var.setSubtitle(h08Var.e(sc6.a0("BoostingFromAllCountries3", null, 2131753504, ((TLRPC.TL_help_country) list.get(0)).default_name, ((TLRPC.TL_help_country) list.get(1)).default_name, ((TLRPC.TL_help_country) list.get(2)).default_name)));
                                            return;
                                        }
                                    } else {
                                        h08Var.setSubtitle(h08Var.e(sc6.G(list.size(), "BoostingFromCountriesCount", new Object[0])));
                                        return;
                                    }
                                case 12:
                                    ms3 ms3Var = (ms3) view;
                                    TLObject tLObject = jm0Var.m;
                                    int i5 = jm0Var.i;
                                    int i6 = jm0Var.j;
                                    long j2 = jm0Var.h;
                                    CharSequence charSequence = jm0Var.c;
                                    boolean z5 = jm0Var.g;
                                    boolean z6 = jm0Var.b;
                                    ms3Var.w = tLObject;
                                    ff0 ff0Var2 = ms3Var.d;
                                    if (i5 >= 12) {
                                        ff0Var2.k(sc6.G(1, "Years", new Object[0]));
                                    } else {
                                        ff0Var2.k(sc6.G(i5, "Months", new Object[0]));
                                    }
                                    StringBuilder sb = new StringBuilder();
                                    di0 h = di0.h();
                                    if (i6 > 0) {
                                        j = j2 / i6;
                                    } else {
                                        j = j2;
                                    }
                                    sb.append(h.e(j, charSequence.toString()));
                                    sb.append(" x ");
                                    sb.append(i6);
                                    ms3Var.setSubtitle(sb.toString());
                                    qoa qoaVar = ms3Var.s;
                                    di0 h2 = di0.h();
                                    if (i6 <= 0) {
                                        j2 = 0;
                                    }
                                    qoaVar.l(h2.e(j2, charSequence.toString()), false);
                                    ms3Var.setDivider(z5);
                                    ms3Var.f.a(z6, false);
                                    return;
                                case 13:
                                    khb khbVar = (khb) view;
                                    khbVar.setText(jm0Var.c);
                                    int i7 = jm0Var.i;
                                    hn hnVar = khbVar.r;
                                    if (i7 > 0) {
                                        str = sc6.G(i7, "BoostingBoostsCountTitle", Integer.valueOf(i7));
                                    }
                                    hnVar.a();
                                    hnVar.c(str, true, true);
                                    return;
                                case 14:
                                    ((qn0) view).setGiveaway((TL_stories.PrepaidGiveaway) jm0Var.f);
                                    return;
                                case 15:
                                    ejb ejbVar = (ejb) view;
                                    CharSequence charSequence2 = jm0Var.c;
                                    boolean z7 = jm0Var.b;
                                    boolean z8 = jm0Var.g;
                                    ejbVar.L = jm0Var.l;
                                    ejbVar.f(charSequence2, z7, z8);
                                    return;
                                case 16:
                                    h44 h44Var = (h44) view;
                                    h44Var.setCount(jm0Var.i);
                                    h44Var.setAfterTextChangedListener(this.s);
                                    return;
                                case 17:
                                    oxa oxaVar = (oxa) view;
                                    TLObject tLObject2 = jm0Var.m;
                                    if (tLObject2 != null) {
                                        tL_starsGiveawayOption = (TL_stars.TL_starsGiveawayOption) tLObject2;
                                    }
                                    int i8 = jm0Var.i;
                                    long j3 = jm0Var.h;
                                    boolean z9 = jm0Var.b;
                                    TextView textView = oxaVar.f;
                                    hn hnVar2 = oxaVar.e;
                                    if (oxaVar.r == tL_starsGiveawayOption) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    oxaVar.a.a(z9, z2);
                                    oxaVar.r = tL_starsGiveawayOption;
                                    if (z2) {
                                        hnVar2.a();
                                    }
                                    hn hnVar3 = oxaVar.d;
                                    if (tL_starsGiveawayOption == null) {
                                        hnVar3.c(oxaVar.h, false, true);
                                        hnVar2.c(oxaVar.n, z2, true);
                                        textView.setText("");
                                    } else {
                                        hnVar3.c(sc6.H(' ', "GiveawayStars", (int) tL_starsGiveawayOption.stars), false, true);
                                        hnVar2.c(sc6.H(',', "BoostingStarOptionPerUser", (int) j3), z2, true);
                                        textView.setText(di0.h().e(tL_starsGiveawayOption.amount, tL_starsGiveawayOption.currency));
                                    }
                                    int i9 = i8 + 1;
                                    oxaVar.s = i9;
                                    if (!z2) {
                                        oxaVar.w.e(true, i9);
                                    }
                                    oxaVar.invalidate();
                                    return;
                                default:
                                    return;
                            }
                        }
                        wnb wnbVar = (wnb) view;
                        wnbVar.setText(jm0Var.c);
                        wnbVar.setBackground(jm0Var.g);
                        return;
                    }
                    ((kg5) view).setText(jm0Var.c);
                    return;
                }
                qpa qpaVar = (qpa) view;
                List list2 = jm0Var.k;
                int i10 = jm0Var.i;
                qpaVar.getClass();
                String[] strArr = new String[list2.size()];
                for (int i11 = 0; i11 < list2.size(); i11++) {
                    strArr[i11] = String.valueOf((Integer) list2.get(i11));
                }
                qpaVar.a.b(i10, null, strArr);
                qpaVar.setCallBack(this.h);
                return;
            }
            pn0 pn0Var = (pn0) view;
            byte b2 = jm0Var.l;
            int i12 = jm0Var.i;
            TLRPC.User user = (TLRPC.User) jm0Var.f;
            boolean z10 = jm0Var.b;
            de0 de0Var = pn0Var.c;
            kqb kqbVar = pn0Var.a;
            ff0 ff0Var3 = pn0Var.d;
            qoa qoaVar2 = pn0Var.e;
            rb0 rb0Var = pn0Var.b;
            if (pn0Var.s == b2) {
                z = true;
            } else {
                z = false;
            }
            pn0Var.s = b2;
            if (b2 == 0) {
                ff0Var3.k(sc6.M0(2131753526, null));
                pn0Var.setSubtitle(sc6.M0(2131753152, null));
                nrb.W(qoaVar2, pqb.r5, kqbVar);
                rb0Var.f(16);
                rb0Var.h(-15292942, -15630089);
                pn0Var.setDivider(true);
                nrb.Z(pn0Var, pn0Var.getContext(), 2131231236, pqb.b7);
            } else if (b2 == 1) {
                ff0Var3.k(sc6.M0(2131753578, null));
                if (i12 == 1 && user != null) {
                    pn0Var.setSubtitle(pn0Var.e(b00.f(qoaVar2, cec.r(user), false, null, 0)));
                } else if (i12 > 0) {
                    pn0Var.setSubtitle(pn0Var.e(sc6.G(i12, "Recipient", new Object[0])));
                } else {
                    pn0Var.setSubtitle(pn0Var.e(sc6.M0(2131753270, null)));
                }
                nrb.W(qoaVar2, pqb.n5, kqbVar);
                rb0Var.f(6);
                rb0Var.h(-3905294, -6923014);
                pn0Var.setDivider(false);
                nrb.Z(pn0Var, pn0Var.getContext(), 2131231237, pqb.b7);
            } else if (b2 == 2) {
                ff0Var3.k(sc6.M0(2131753317, null));
                if (i12 == 1 && user != null) {
                    pn0Var.setSubtitle(pn0Var.e(b00.f(qoaVar2, cec.r(user), false, null, 0)));
                } else if (i12 > 0) {
                    pn0Var.setSubtitle(pn0Var.e(sc6.G(i12, "Recipient", new Object[0])));
                } else {
                    pn0Var.setSubtitle(pn0Var.e(sc6.M0(2131753152, null)));
                }
                nrb.W(qoaVar2, pqb.n5, kqbVar);
                rb0Var.f(25);
                rb0Var.h(-3905294, -6923014);
                pn0Var.setDivider(true);
                nrb.Z(pn0Var, pn0Var.getContext(), 2131231236, pqb.b7);
            } else if (b2 == 3) {
                ff0Var3.k(hnb.b(sc6.M0(2131753242, null)));
                pn0Var.setSubtitle(sc6.M0(2131753152, null));
                nrb.W(qoaVar2, pqb.r5, kqbVar);
                rb0Var.f(26);
                rb0Var.h(-146917, -625593);
                pn0Var.setDivider(false);
                nrb.Z(pn0Var, pn0Var.getContext(), 2131231237, pqb.b7);
            }
            pn0Var.f.a(z10, z);
            de0Var.setImageDrawable(rb0Var);
            de0Var.setRoundRadius(gl.M(20.0f));
            return;
        }
        jg5 jg5Var = (jg5) view;
        this.r = jg5Var;
        jg5Var.setBoostViaGifsText(this.w);
        this.r.setStars(jm0Var.g);
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        l1b l1bVar;
        boolean z;
        Context context = viewGroup.getContext();
        kqb kqbVar = this.d;
        switch (i) {
            case 2:
                l1bVar = new pn0(context, kqbVar);
                break;
            case 3:
                l1bVar = new View(context);
                break;
            case 4:
                int i2 = pqb.a7;
                View efaVar = new efa(context, pqb.v0(i2, kqbVar), 0);
                nrb.h(i2, kqbVar, efaVar);
                l1bVar = efaVar;
                break;
            case 5:
                l1bVar = new qpa(context, kqbVar);
                break;
            case 6:
                View kg5Var = new kg5(context, pqb.L6, 21, 15, 3, false, false, this.d);
                nrb.h(pqb.h5, kqbVar, kg5Var);
                l1bVar = kg5Var;
                break;
            case 7:
                l1bVar = new wnb(context, kqbVar);
                break;
            case 8:
                l1bVar = new na(context, kqbVar);
                break;
            case 9:
                l1bVar = new p82(context, kqbVar);
                break;
            case 10:
                l1bVar = new n93(context, kqbVar);
                break;
            case 11:
                if0 if0Var = new if0(context, kqbVar);
                if0Var.c.setVisibility(8);
                l1bVar = if0Var;
                break;
            case 12:
                l1bVar = new ms3(context, kqbVar);
                break;
            case 13:
                View khbVar = new khb(context, kqbVar);
                nrb.h(pqb.h5, kqbVar, khbVar);
                l1bVar = khbVar;
                break;
            case 14:
                l1bVar = new pn0(context, kqbVar);
                break;
            case 15:
                lnb lnbVar = new lnb(context, kqbVar);
                lnbVar.setHeight(50);
                l1bVar = lnbVar;
                break;
            case 16:
                l1bVar = new h44(context, kqbVar);
                break;
            case 17:
                l1bVar = new oxa(context, kqbVar);
                break;
            case 18:
                l1b l1bVar2 = new l1b(context);
                String M0 = sc6.M0(2131747555, null);
                if (l1bVar2.c == -1) {
                    z = true;
                } else {
                    z = false;
                }
                l1bVar2.c = -1;
                hn hnVar = l1bVar2.a;
                hnVar.c(M0, z, true);
                int i3 = pqb.o6;
                pqb.u0(i3);
                nrb.U(hnVar, i3, null);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                ImageView imageView = l1bVar2.b;
                nrb.s(imageView, i3, null, mode);
                if (z) {
                    imageView.animate().rotation(0.0f).setDuration(340L).setInterpolator(t43.h);
                } else {
                    imageView.setRotation(0.0f);
                }
                l1bVar2.d = false;
                l1bVar2.setWillNotDraw(true);
                l1bVar = l1bVar2;
                break;
            default:
                l1bVar = new jg5(context, kqbVar);
                break;
        }
        return uv6.h(l1bVar, l1bVar, -1, -2);
    }
}
