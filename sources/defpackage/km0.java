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
public final class km0 extends la {
    public final trb d;
    public ra9 f;
    public sn0 h;
    public sn0 n;
    public nh5 r;
    public sn0 s;
    public TLRPC.Chat w;
    public ArrayList e = new ArrayList();
    public final HashMap x = new HashMap();

    public km0(trb trbVar) {
        this.d = trbVar;
        df2 df2Var = new df2(this, (byte) 5);
        uh7 a0 = uh7.a0(wec.t0);
        a0.a.c(new z20(a0, df2Var, (byte) 8));
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        int i = ub9Var.f;
        if (i != 2 && i != 11 && i != 8 && i != 10 && i != 15 && i != 12 && i != 17 && i != 18) {
            return false;
        }
        return true;
    }

    public final int F(TLRPC.Chat chat) {
        Integer num;
        int i;
        TLRPC.ChatFull N0 = ef7.s1(wec.t0).N0(chat.id);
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
    public final void t(ub9 ub9Var, int i) {
        boolean z;
        int i2;
        int i3;
        long j;
        boolean z2;
        int i4 = ub9Var.f;
        View view = ub9Var.a;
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
                                    q82 q82Var = (q82) view;
                                    TLRPC.InputPeer inputPeer = jm0Var.d;
                                    if (inputPeer != null) {
                                        if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                                            TLRPC.Chat M0 = ef7.s1(wec.t0).M0(Long.valueOf(inputPeer.chat_id));
                                            q82Var.f(M0, jm0Var.i, jm0Var.g, F(M0));
                                        } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                                            TLRPC.Chat M02 = ef7.s1(wec.t0).M0(Long.valueOf(inputPeer.channel_id));
                                            q82Var.f(M02, jm0Var.i, jm0Var.g, F(M02));
                                        }
                                    } else {
                                        TLRPC.Chat chat = jm0Var.e;
                                        q82Var.f(chat, jm0Var.i, jm0Var.g, F(chat));
                                    }
                                    q82Var.setChatDeleteListener(this.n);
                                    return;
                                case 10:
                                    ((q93) view).setDate(jm0Var.h);
                                    return;
                                case 11:
                                    o18 o18Var = (o18) view;
                                    byte b = jm0Var.l;
                                    boolean z3 = jm0Var.b;
                                    boolean z4 = jm0Var.g;
                                    List list = (List) jm0Var.f;
                                    TLRPC.Chat chat2 = this.w;
                                    ff0 ff0Var = o18Var.d;
                                    o18Var.s = b;
                                    boolean V = gd2.V(chat2);
                                    if (b == 0) {
                                        if (V) {
                                            i3 = 2131753583;
                                        } else {
                                            i3 = 2131753584;
                                        }
                                        ff0Var.k(xd6.a0(null, null, i3, new Object[0]));
                                    } else if (b == 1) {
                                        if (V) {
                                            i2 = 2131753321;
                                        } else {
                                            i2 = 2131753322;
                                        }
                                        ff0Var.k(xd6.a0(null, null, i2, new Object[0]));
                                    }
                                    o18Var.f.a(z3, false);
                                    o18Var.setDivider(z4);
                                    vsb.W(o18Var.e, xrb.n5, o18Var.a);
                                    if (list.size() == 0) {
                                        o18Var.setSubtitle(o18Var.e(xd6.M0(2131753507, null)));
                                        return;
                                    } else if (list.size() <= 3) {
                                        if (list.size() == 1) {
                                            o18Var.setSubtitle(o18Var.e(xd6.a0("BoostingFromAllCountries1", null, 2131753506, ((TLRPC.TL_help_country) list.get(0)).default_name)));
                                            return;
                                        } else if (list.size() == 2) {
                                            o18Var.setSubtitle(o18Var.e(xd6.a0("BoostingFromAllCountries2", null, 2131753505, ((TLRPC.TL_help_country) list.get(0)).default_name, ((TLRPC.TL_help_country) list.get(1)).default_name)));
                                            return;
                                        } else {
                                            o18Var.setSubtitle(o18Var.e(xd6.a0("BoostingFromAllCountries3", null, 2131753504, ((TLRPC.TL_help_country) list.get(0)).default_name, ((TLRPC.TL_help_country) list.get(1)).default_name, ((TLRPC.TL_help_country) list.get(2)).default_name)));
                                            return;
                                        }
                                    } else {
                                        o18Var.setSubtitle(o18Var.e(xd6.G(list.size(), "BoostingFromCountriesCount", new Object[0])));
                                        return;
                                    }
                                case 12:
                                    qs3 qs3Var = (qs3) view;
                                    TLObject tLObject = jm0Var.m;
                                    int i5 = jm0Var.i;
                                    int i6 = jm0Var.j;
                                    long j2 = jm0Var.h;
                                    CharSequence charSequence = jm0Var.c;
                                    boolean z5 = jm0Var.g;
                                    boolean z6 = jm0Var.b;
                                    qs3Var.w = tLObject;
                                    ff0 ff0Var2 = qs3Var.d;
                                    if (i5 >= 12) {
                                        ff0Var2.k(xd6.G(1, "Years", new Object[0]));
                                    } else {
                                        ff0Var2.k(xd6.G(i5, "Months", new Object[0]));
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
                                    qs3Var.setSubtitle(sb.toString());
                                    xpa xpaVar = qs3Var.s;
                                    di0 h2 = di0.h();
                                    if (i6 <= 0) {
                                        j2 = 0;
                                    }
                                    xpaVar.l(h2.e(j2, charSequence.toString()), false);
                                    qs3Var.setDivider(z5);
                                    qs3Var.f.a(z6, false);
                                    return;
                                case 13:
                                    rib ribVar = (rib) view;
                                    ribVar.setText(jm0Var.c);
                                    int i7 = jm0Var.i;
                                    in inVar = ribVar.r;
                                    if (i7 > 0) {
                                        str = xd6.G(i7, "BoostingBoostsCountTitle", Integer.valueOf(i7));
                                    }
                                    inVar.a();
                                    inVar.c(str, true, true);
                                    return;
                                case 14:
                                    ((qn0) view).setGiveaway((TL_stories.PrepaidGiveaway) jm0Var.f);
                                    return;
                                case 15:
                                    lkb lkbVar = (lkb) view;
                                    CharSequence charSequence2 = jm0Var.c;
                                    boolean z7 = jm0Var.b;
                                    boolean z8 = jm0Var.g;
                                    lkbVar.L = jm0Var.l;
                                    lkbVar.f(charSequence2, z7, z8);
                                    return;
                                case 16:
                                    k44 k44Var = (k44) view;
                                    k44Var.setCount(jm0Var.i);
                                    k44Var.setAfterTextChangedListener(this.s);
                                    return;
                                case 17:
                                    wya wyaVar = (wya) view;
                                    TLObject tLObject2 = jm0Var.m;
                                    if (tLObject2 != null) {
                                        tL_starsGiveawayOption = (TL_stars.TL_starsGiveawayOption) tLObject2;
                                    }
                                    int i8 = jm0Var.i;
                                    long j3 = jm0Var.h;
                                    boolean z9 = jm0Var.b;
                                    TextView textView = wyaVar.f;
                                    in inVar2 = wyaVar.e;
                                    if (wyaVar.r == tL_starsGiveawayOption) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    wyaVar.a.a(z9, z2);
                                    wyaVar.r = tL_starsGiveawayOption;
                                    if (z2) {
                                        inVar2.a();
                                    }
                                    in inVar3 = wyaVar.d;
                                    if (tL_starsGiveawayOption == null) {
                                        inVar3.c(wyaVar.h, false, true);
                                        inVar2.c(wyaVar.n, z2, true);
                                        textView.setText("");
                                    } else {
                                        inVar3.c(xd6.H(' ', "GiveawayStars", (int) tL_starsGiveawayOption.stars), false, true);
                                        inVar2.c(xd6.H(',', "BoostingStarOptionPerUser", (int) j3), z2, true);
                                        textView.setText(di0.h().e(tL_starsGiveawayOption.amount, tL_starsGiveawayOption.currency));
                                    }
                                    int i9 = i8 + 1;
                                    wyaVar.s = i9;
                                    if (!z2) {
                                        wyaVar.w.e(true, i9);
                                    }
                                    wyaVar.invalidate();
                                    return;
                                default:
                                    return;
                            }
                        }
                        epb epbVar = (epb) view;
                        epbVar.setText(jm0Var.c);
                        epbVar.setBackground(jm0Var.g);
                        return;
                    }
                    ((oh5) view).setText(jm0Var.c);
                    return;
                }
                yqa yqaVar = (yqa) view;
                List list2 = jm0Var.k;
                int i10 = jm0Var.i;
                yqaVar.getClass();
                String[] strArr = new String[list2.size()];
                for (int i11 = 0; i11 < list2.size(); i11++) {
                    strArr[i11] = String.valueOf((Integer) list2.get(i11));
                }
                yqaVar.a.b(i10, null, strArr);
                yqaVar.setCallBack(this.h);
                return;
            }
            pn0 pn0Var = (pn0) view;
            byte b2 = jm0Var.l;
            int i12 = jm0Var.i;
            TLRPC.User user = (TLRPC.User) jm0Var.f;
            boolean z10 = jm0Var.b;
            de0 de0Var = pn0Var.c;
            trb trbVar = pn0Var.a;
            ff0 ff0Var3 = pn0Var.d;
            xpa xpaVar2 = pn0Var.e;
            rb0 rb0Var = pn0Var.b;
            if (pn0Var.s == b2) {
                z = true;
            } else {
                z = false;
            }
            pn0Var.s = b2;
            if (b2 == 0) {
                ff0Var3.k(xd6.M0(2131753526, null));
                pn0Var.setSubtitle(xd6.M0(2131753152, null));
                vsb.W(xpaVar2, xrb.r5, trbVar);
                rb0Var.f(16);
                rb0Var.h(-15292942, -15630089);
                pn0Var.setDivider(true);
                vsb.Z(pn0Var, pn0Var.getContext(), 2131231236, xrb.b7);
            } else if (b2 == 1) {
                ff0Var3.k(xd6.M0(2131753578, null));
                if (i12 == 1 && user != null) {
                    pn0Var.setSubtitle(pn0Var.e(b00.f(xpaVar2, jfc.r(user), false, null, 0)));
                } else if (i12 > 0) {
                    pn0Var.setSubtitle(pn0Var.e(xd6.G(i12, "Recipient", new Object[0])));
                } else {
                    pn0Var.setSubtitle(pn0Var.e(xd6.M0(2131753270, null)));
                }
                vsb.W(xpaVar2, xrb.n5, trbVar);
                rb0Var.f(6);
                rb0Var.h(-3905294, -6923014);
                pn0Var.setDivider(false);
                vsb.Z(pn0Var, pn0Var.getContext(), 2131231237, xrb.b7);
            } else if (b2 == 2) {
                ff0Var3.k(xd6.M0(2131753317, null));
                if (i12 == 1 && user != null) {
                    pn0Var.setSubtitle(pn0Var.e(b00.f(xpaVar2, jfc.r(user), false, null, 0)));
                } else if (i12 > 0) {
                    pn0Var.setSubtitle(pn0Var.e(xd6.G(i12, "Recipient", new Object[0])));
                } else {
                    pn0Var.setSubtitle(pn0Var.e(xd6.M0(2131753152, null)));
                }
                vsb.W(xpaVar2, xrb.n5, trbVar);
                rb0Var.f(25);
                rb0Var.h(-3905294, -6923014);
                pn0Var.setDivider(true);
                vsb.Z(pn0Var, pn0Var.getContext(), 2131231236, xrb.b7);
            } else if (b2 == 3) {
                ff0Var3.k(pob.b(xd6.M0(2131753242, null)));
                pn0Var.setSubtitle(xd6.M0(2131753152, null));
                vsb.W(xpaVar2, xrb.r5, trbVar);
                rb0Var.f(26);
                rb0Var.h(-146917, -625593);
                pn0Var.setDivider(false);
                vsb.Z(pn0Var, pn0Var.getContext(), 2131231237, xrb.b7);
            }
            pn0Var.f.a(z10, z);
            de0Var.setImageDrawable(rb0Var);
            de0Var.setRoundRadius(hl.M(20.0f));
            return;
        }
        nh5 nh5Var = (nh5) view;
        this.r = nh5Var;
        nh5Var.setBoostViaGifsText(this.w);
        this.r.setStars(jm0Var.g);
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        r2b r2bVar;
        boolean z;
        Context context = viewGroup.getContext();
        trb trbVar = this.d;
        switch (i) {
            case 2:
                r2bVar = new pn0(context, trbVar);
                break;
            case 3:
                r2bVar = new View(context);
                break;
            case 4:
                int i2 = xrb.a7;
                View kgaVar = new kga(context, xrb.v0(i2, trbVar), 0);
                vsb.h(i2, trbVar, kgaVar);
                r2bVar = kgaVar;
                break;
            case 5:
                r2bVar = new yqa(context, trbVar);
                break;
            case 6:
                View oh5Var = new oh5(context, xrb.L6, 21, 15, 3, false, false, this.d);
                vsb.h(xrb.h5, trbVar, oh5Var);
                r2bVar = oh5Var;
                break;
            case 7:
                r2bVar = new epb(context, trbVar);
                break;
            case 8:
                r2bVar = new oa(context, trbVar);
                break;
            case 9:
                r2bVar = new q82(context, trbVar);
                break;
            case 10:
                r2bVar = new q93(context, trbVar);
                break;
            case 11:
                if0 if0Var = new if0(context, trbVar);
                if0Var.c.setVisibility(8);
                r2bVar = if0Var;
                break;
            case 12:
                r2bVar = new qs3(context, trbVar);
                break;
            case 13:
                View ribVar = new rib(context, trbVar);
                vsb.h(xrb.h5, trbVar, ribVar);
                r2bVar = ribVar;
                break;
            case 14:
                r2bVar = new pn0(context, trbVar);
                break;
            case 15:
                tob tobVar = new tob(context, trbVar);
                tobVar.setHeight(50);
                r2bVar = tobVar;
                break;
            case 16:
                r2bVar = new k44(context, trbVar);
                break;
            case 17:
                r2bVar = new wya(context, trbVar);
                break;
            case 18:
                r2b r2bVar2 = new r2b(context);
                String M0 = xd6.M0(2131747555, null);
                if (r2bVar2.c == -1) {
                    z = true;
                } else {
                    z = false;
                }
                r2bVar2.c = -1;
                in inVar = r2bVar2.a;
                inVar.c(M0, z, true);
                int i3 = xrb.o6;
                xrb.u0(i3);
                vsb.U(inVar, i3, null);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                ImageView imageView = r2bVar2.b;
                vsb.s(imageView, i3, null, mode);
                if (z) {
                    imageView.animate().rotation(0.0f).setDuration(340L).setInterpolator(v43.h);
                } else {
                    imageView.setRotation(0.0f);
                }
                r2bVar2.d = false;
                r2bVar2.setWillNotDraw(true);
                r2bVar = r2bVar2;
                break;
            default:
                r2bVar = new nh5(context, trbVar);
                break;
        }
        return uv6.h(r2bVar, r2bVar, -1, -2);
    }
}
