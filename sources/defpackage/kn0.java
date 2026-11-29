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
public final class kn0 extends la {
    public final wqb d;
    public u99 f;
    public so0 h;
    public so0 n;
    public eh5 r;
    public so0 s;
    public TLRPC.Chat w;
    public ArrayList e = new ArrayList();
    public final HashMap x = new HashMap();

    public kn0(wqb wqbVar) {
        this.d = wqbVar;
        zf2 zf2Var = new zf2(this, (byte) 5);
        nh7 a0 = nh7.a0(aec.t0);
        a0.a.c(new x30(a0, zf2Var, (byte) 9));
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        int i = xa9Var.f;
        if (i != 2 && i != 11 && i != 8 && i != 10 && i != 15 && i != 12 && i != 17 && i != 18) {
            return false;
        }
        return true;
    }

    public final int F(TLRPC.Chat chat) {
        Integer num;
        int i;
        TLRPC.ChatFull O0 = ye7.t1(aec.t0).O0(chat.id);
        if (O0 != null && (i = O0.participants_count) > 0) {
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
            if (((jn0) this.e.get(i)).a == 7) {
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
        return ((jn0) this.e.get(i)).a;
    }

    @Override
    public final void t(xa9 xa9Var, int i) {
        boolean z;
        int i2;
        int i3;
        long j;
        boolean z2;
        int i4 = xa9Var.f;
        View view = xa9Var.a;
        jn0 jn0Var = (jn0) this.e.get(i);
        if (i4 != 0) {
            TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption = null;
            if (i4 != 2) {
                if (i4 != 5) {
                    if (i4 != 6) {
                        if (i4 != 7) {
                            String str = "";
                            switch (i4) {
                                case 9:
                                    m92 m92Var = (m92) view;
                                    TLRPC.InputPeer inputPeer = jn0Var.d;
                                    if (inputPeer != null) {
                                        if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                                            TLRPC.Chat N0 = ye7.t1(aec.t0).N0(Long.valueOf(inputPeer.chat_id));
                                            m92Var.f(N0, jn0Var.i, jn0Var.g, F(N0));
                                        } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                                            TLRPC.Chat N02 = ye7.t1(aec.t0).N0(Long.valueOf(inputPeer.channel_id));
                                            m92Var.f(N02, jn0Var.i, jn0Var.g, F(N02));
                                        }
                                    } else {
                                        TLRPC.Chat chat = jn0Var.e;
                                        m92Var.f(chat, jn0Var.i, jn0Var.g, F(chat));
                                    }
                                    m92Var.setChatDeleteListener(this.n);
                                    return;
                                case 10:
                                    ((ma3) view).setDate(jn0Var.h);
                                    return;
                                case 11:
                                    t08 t08Var = (t08) view;
                                    byte b = jn0Var.l;
                                    boolean z3 = jn0Var.b;
                                    boolean z4 = jn0Var.g;
                                    List list = (List) jn0Var.f;
                                    TLRPC.Chat chat2 = this.w;
                                    fg0 fg0Var = t08Var.d;
                                    t08Var.s = b;
                                    boolean V = de2.V(chat2);
                                    if (b == 0) {
                                        if (V) {
                                            i3 = 2131753559;
                                        } else {
                                            i3 = 2131753560;
                                        }
                                        fg0Var.k(nd6.a0(null, null, i3, new Object[0]));
                                    } else if (b == 1) {
                                        if (V) {
                                            i2 = 2131753297;
                                        } else {
                                            i2 = 2131753298;
                                        }
                                        fg0Var.k(nd6.a0(null, null, i2, new Object[0]));
                                    }
                                    t08Var.f.a(z3, false);
                                    t08Var.setDivider(z4);
                                    asb.W(t08Var.e, brb.n5, t08Var.a);
                                    if (list.size() == 0) {
                                        t08Var.setSubtitle(t08Var.e(nd6.M0(2131753483, null)));
                                        return;
                                    } else if (list.size() <= 3) {
                                        if (list.size() == 1) {
                                            t08Var.setSubtitle(t08Var.e(nd6.a0("BoostingFromAllCountries1", null, 2131753482, ((TLRPC.TL_help_country) list.get(0)).default_name)));
                                            return;
                                        } else if (list.size() == 2) {
                                            t08Var.setSubtitle(t08Var.e(nd6.a0("BoostingFromAllCountries2", null, 2131753481, ((TLRPC.TL_help_country) list.get(0)).default_name, ((TLRPC.TL_help_country) list.get(1)).default_name)));
                                            return;
                                        } else {
                                            t08Var.setSubtitle(t08Var.e(nd6.a0("BoostingFromAllCountries3", null, 2131753480, ((TLRPC.TL_help_country) list.get(0)).default_name, ((TLRPC.TL_help_country) list.get(1)).default_name, ((TLRPC.TL_help_country) list.get(2)).default_name)));
                                            return;
                                        }
                                    } else {
                                        t08Var.setSubtitle(t08Var.e(nd6.G(list.size(), "BoostingFromCountriesCount", new Object[0])));
                                        return;
                                    }
                                case 12:
                                    lt3 lt3Var = (lt3) view;
                                    TLObject tLObject = jn0Var.m;
                                    int i5 = jn0Var.i;
                                    int i6 = jn0Var.j;
                                    long j2 = jn0Var.h;
                                    CharSequence charSequence = jn0Var.c;
                                    boolean z5 = jn0Var.g;
                                    boolean z6 = jn0Var.b;
                                    lt3Var.w = tLObject;
                                    fg0 fg0Var2 = lt3Var.d;
                                    if (i5 >= 12) {
                                        fg0Var2.k(nd6.G(1, "Years", new Object[0]));
                                    } else {
                                        fg0Var2.k(nd6.G(i5, "Months", new Object[0]));
                                    }
                                    StringBuilder sb = new StringBuilder();
                                    dj0 h = dj0.h();
                                    if (i6 > 0) {
                                        j = j2 / i6;
                                    } else {
                                        j = j2;
                                    }
                                    sb.append(h.e(j, charSequence.toString()));
                                    sb.append(" x ");
                                    sb.append(i6);
                                    lt3Var.setSubtitle(sb.toString());
                                    yoa yoaVar = lt3Var.s;
                                    dj0 h2 = dj0.h();
                                    if (i6 <= 0) {
                                        j2 = 0;
                                    }
                                    yoaVar.l(h2.e(j2, charSequence.toString()), false);
                                    lt3Var.setDivider(z5);
                                    lt3Var.f.a(z6, false);
                                    return;
                                case 13:
                                    uhb uhbVar = (uhb) view;
                                    uhbVar.setText(jn0Var.c);
                                    int i7 = jn0Var.i;
                                    jo joVar = uhbVar.r;
                                    if (i7 > 0) {
                                        str = nd6.G(i7, "BoostingBoostsCountTitle", Integer.valueOf(i7));
                                    }
                                    joVar.a();
                                    joVar.c(str, true, true);
                                    return;
                                case 14:
                                    ((qo0) view).setGiveaway((TL_stories.PrepaidGiveaway) jn0Var.f);
                                    return;
                                case 15:
                                    ojb ojbVar = (ojb) view;
                                    CharSequence charSequence2 = jn0Var.c;
                                    boolean z7 = jn0Var.b;
                                    boolean z8 = jn0Var.g;
                                    ojbVar.L = jn0Var.l;
                                    ojbVar.f(charSequence2, z7, z8);
                                    return;
                                case 16:
                                    d54 d54Var = (d54) view;
                                    d54Var.setCount(jn0Var.i);
                                    d54Var.setAfterTextChangedListener(this.s);
                                    return;
                                case 17:
                                    wxa wxaVar = (wxa) view;
                                    TLObject tLObject2 = jn0Var.m;
                                    if (tLObject2 != null) {
                                        tL_starsGiveawayOption = (TL_stars.TL_starsGiveawayOption) tLObject2;
                                    }
                                    int i8 = jn0Var.i;
                                    long j3 = jn0Var.h;
                                    boolean z9 = jn0Var.b;
                                    TextView textView = wxaVar.f;
                                    jo joVar2 = wxaVar.e;
                                    if (wxaVar.r == tL_starsGiveawayOption) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    wxaVar.a.a(z9, z2);
                                    wxaVar.r = tL_starsGiveawayOption;
                                    if (z2) {
                                        joVar2.a();
                                    }
                                    jo joVar3 = wxaVar.d;
                                    if (tL_starsGiveawayOption == null) {
                                        joVar3.c(wxaVar.h, false, true);
                                        joVar2.c(wxaVar.n, z2, true);
                                        textView.setText("");
                                    } else {
                                        joVar3.c(nd6.H(' ', "GiveawayStars", (int) tL_starsGiveawayOption.stars), false, true);
                                        joVar2.c(nd6.H(',', "BoostingStarOptionPerUser", (int) j3), z2, true);
                                        textView.setText(dj0.h().e(tL_starsGiveawayOption.amount, tL_starsGiveawayOption.currency));
                                    }
                                    int i9 = i8 + 1;
                                    wxaVar.s = i9;
                                    if (!z2) {
                                        wxaVar.w.e(true, i9);
                                    }
                                    wxaVar.invalidate();
                                    return;
                                default:
                                    return;
                            }
                        }
                        iob iobVar = (iob) view;
                        iobVar.setText(jn0Var.c);
                        iobVar.setBackground(jn0Var.g);
                        return;
                    }
                    ((fh5) view).setText(jn0Var.c);
                    return;
                }
                zpa zpaVar = (zpa) view;
                List list2 = jn0Var.k;
                int i10 = jn0Var.i;
                zpaVar.getClass();
                String[] strArr = new String[list2.size()];
                for (int i11 = 0; i11 < list2.size(); i11++) {
                    strArr[i11] = String.valueOf((Integer) list2.get(i11));
                }
                zpaVar.a.b(i10, null, strArr);
                zpaVar.setCallBack(this.h);
                return;
            }
            po0 po0Var = (po0) view;
            byte b2 = jn0Var.l;
            int i12 = jn0Var.i;
            TLRPC.User user = (TLRPC.User) jn0Var.f;
            boolean z10 = jn0Var.b;
            df0 df0Var = po0Var.c;
            wqb wqbVar = po0Var.a;
            fg0 fg0Var3 = po0Var.d;
            yoa yoaVar2 = po0Var.e;
            rc0 rc0Var = po0Var.b;
            if (po0Var.s == b2) {
                z = true;
            } else {
                z = false;
            }
            po0Var.s = b2;
            if (b2 == 0) {
                fg0Var3.k(nd6.M0(2131753502, null));
                po0Var.setSubtitle(nd6.M0(2131753128, null));
                asb.W(yoaVar2, brb.r5, wqbVar);
                rc0Var.f(16);
                rc0Var.h(-15292942, -15630089);
                po0Var.setDivider(true);
                asb.Z(po0Var, po0Var.getContext(), 2131231234, brb.b7);
            } else if (b2 == 1) {
                fg0Var3.k(nd6.M0(2131753554, null));
                if (i12 == 1 && user != null) {
                    po0Var.setSubtitle(po0Var.e(b10.f(yoaVar2, nec.r(user), false, null, 0)));
                } else if (i12 > 0) {
                    po0Var.setSubtitle(po0Var.e(nd6.G(i12, "Recipient", new Object[0])));
                } else {
                    po0Var.setSubtitle(po0Var.e(nd6.M0(2131753246, null)));
                }
                asb.W(yoaVar2, brb.n5, wqbVar);
                rc0Var.f(6);
                rc0Var.h(-3905294, -6923014);
                po0Var.setDivider(false);
                asb.Z(po0Var, po0Var.getContext(), 2131231235, brb.b7);
            } else if (b2 == 2) {
                fg0Var3.k(nd6.M0(2131753293, null));
                if (i12 == 1 && user != null) {
                    po0Var.setSubtitle(po0Var.e(b10.f(yoaVar2, nec.r(user), false, null, 0)));
                } else if (i12 > 0) {
                    po0Var.setSubtitle(po0Var.e(nd6.G(i12, "Recipient", new Object[0])));
                } else {
                    po0Var.setSubtitle(po0Var.e(nd6.M0(2131753128, null)));
                }
                asb.W(yoaVar2, brb.n5, wqbVar);
                rc0Var.f(25);
                rc0Var.h(-3905294, -6923014);
                po0Var.setDivider(true);
                asb.Z(po0Var, po0Var.getContext(), 2131231234, brb.b7);
            } else if (b2 == 3) {
                fg0Var3.k(tnb.b(nd6.M0(2131753218, null)));
                po0Var.setSubtitle(nd6.M0(2131753128, null));
                asb.W(yoaVar2, brb.r5, wqbVar);
                rc0Var.f(26);
                rc0Var.h(-146917, -625593);
                po0Var.setDivider(false);
                asb.Z(po0Var, po0Var.getContext(), 2131231235, brb.b7);
            }
            po0Var.f.a(z10, z);
            df0Var.setImageDrawable(rc0Var);
            df0Var.setRoundRadius(hm.L(20.0f));
            return;
        }
        eh5 eh5Var = (eh5) view;
        this.r = eh5Var;
        eh5Var.setBoostViaGifsText(this.w);
        this.r.setStars(jn0Var.g);
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        r1b r1bVar;
        boolean z;
        Context context = viewGroup.getContext();
        wqb wqbVar = this.d;
        switch (i) {
            case 2:
                r1bVar = new po0(context, wqbVar);
                break;
            case 3:
                r1bVar = new View(context);
                break;
            case 4:
                int i2 = brb.a7;
                View kfaVar = new kfa(context, brb.v0(i2, wqbVar), 0);
                asb.h(i2, wqbVar, kfaVar);
                r1bVar = kfaVar;
                break;
            case 5:
                r1bVar = new zpa(context, wqbVar);
                break;
            case 6:
                View fh5Var = new fh5(context, brb.L6, 21, 15, 3, false, false, this.d);
                asb.h(brb.h5, wqbVar, fh5Var);
                r1bVar = fh5Var;
                break;
            case 7:
                r1bVar = new iob(context, wqbVar);
                break;
            case 8:
                r1bVar = new oa(context, wqbVar);
                break;
            case 9:
                r1bVar = new m92(context, wqbVar);
                break;
            case 10:
                r1bVar = new ma3(context, wqbVar);
                break;
            case 11:
                ig0 ig0Var = new ig0(context, wqbVar);
                ig0Var.c.setVisibility(8);
                r1bVar = ig0Var;
                break;
            case 12:
                r1bVar = new lt3(context, wqbVar);
                break;
            case 13:
                View uhbVar = new uhb(context, wqbVar);
                asb.h(brb.h5, wqbVar, uhbVar);
                r1bVar = uhbVar;
                break;
            case 14:
                r1bVar = new po0(context, wqbVar);
                break;
            case 15:
                xnb xnbVar = new xnb(context, wqbVar);
                xnbVar.setHeight(50);
                r1bVar = xnbVar;
                break;
            case 16:
                r1bVar = new d54(context, wqbVar);
                break;
            case 17:
                r1bVar = new wxa(context, wqbVar);
                break;
            case 18:
                r1b r1bVar2 = new r1b(context);
                String M0 = nd6.M0(2131747531, null);
                if (r1bVar2.c == -1) {
                    z = true;
                } else {
                    z = false;
                }
                r1bVar2.c = -1;
                jo joVar = r1bVar2.a;
                joVar.c(M0, z, true);
                int i3 = brb.o6;
                brb.u0(i3);
                asb.U(joVar, i3, null);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                ImageView imageView = r1bVar2.b;
                asb.s(imageView, i3, null, mode);
                if (z) {
                    imageView.animate().rotation(0.0f).setDuration(340L).setInterpolator(r53.h);
                } else {
                    imageView.setRotation(0.0f);
                }
                r1bVar2.d = false;
                r1bVar2.setWillNotDraw(true);
                r1bVar = r1bVar2;
                break;
            default:
                r1bVar = new eh5(context, wqbVar);
                break;
        }
        return ow6.h(r1bVar, r1bVar, -1, -2);
    }
}
