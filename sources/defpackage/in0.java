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
public final class in0 extends la {
    public final stb d;
    public mc9 f;
    public qo0 h;
    public qo0 n;
    public gj5 r;
    public qo0 s;
    public TLRPC.Chat w;
    public ArrayList e = new ArrayList();
    public final HashMap x = new HashMap();

    public in0(stb stbVar) {
        this.d = stbVar;
        kg2 kg2Var = new kg2(this, (byte) 5);
        pj7 a0 = pj7.a0(ygc.t0);
        a0.a.b(new x30(a0, kg2Var, (byte) 8));
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        int i = pd9Var.f;
        if (i != 2 && i != 11 && i != 8 && i != 10 && i != 15 && i != 12 && i != 17 && i != 18) {
            return false;
        }
        return true;
    }

    public final int F(TLRPC.Chat chat) {
        Integer num;
        int i;
        TLRPC.ChatFull N0 = ah7.s1(ygc.t0).N0(chat.id);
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
            if (((hn0) this.e.get(i)).a == 7) {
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
        return ((hn0) this.e.get(i)).a;
    }

    @Override
    public final void t(pd9 pd9Var, int i) {
        boolean z;
        int i2;
        int i3;
        long j;
        boolean z2;
        int i4 = pd9Var.f;
        View view = pd9Var.a;
        hn0 hn0Var = (hn0) this.e.get(i);
        if (i4 != 0) {
            TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption = null;
            if (i4 != 2) {
                if (i4 != 5) {
                    if (i4 != 6) {
                        if (i4 != 7) {
                            String str = "";
                            switch (i4) {
                                case 9:
                                    y92 y92Var = (y92) view;
                                    TLRPC.InputPeer inputPeer = hn0Var.d;
                                    if (inputPeer != null) {
                                        if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                                            TLRPC.Chat M0 = ah7.s1(ygc.t0).M0(Long.valueOf(inputPeer.chat_id));
                                            y92Var.f(M0, hn0Var.i, hn0Var.g, F(M0));
                                        } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                                            TLRPC.Chat M02 = ah7.s1(ygc.t0).M0(Long.valueOf(inputPeer.channel_id));
                                            y92Var.f(M02, hn0Var.i, hn0Var.g, F(M02));
                                        }
                                    } else {
                                        TLRPC.Chat chat = hn0Var.e;
                                        y92Var.f(chat, hn0Var.i, hn0Var.g, F(chat));
                                    }
                                    y92Var.setChatDeleteListener(this.n);
                                    return;
                                case 10:
                                    ((eb3) view).setDate(hn0Var.h);
                                    return;
                                case 11:
                                    j38 j38Var = (j38) view;
                                    byte b = hn0Var.l;
                                    boolean z3 = hn0Var.b;
                                    boolean z4 = hn0Var.g;
                                    List list = (List) hn0Var.f;
                                    TLRPC.Chat chat2 = this.w;
                                    dg0 dg0Var = j38Var.d;
                                    j38Var.s = b;
                                    boolean V = oe2.V(chat2);
                                    if (b == 0) {
                                        if (V) {
                                            i3 = 2131753583;
                                        } else {
                                            i3 = 2131753584;
                                        }
                                        dg0Var.k(qf6.a0(null, null, i3, new Object[0]));
                                    } else if (b == 1) {
                                        if (V) {
                                            i2 = 2131753321;
                                        } else {
                                            i2 = 2131753322;
                                        }
                                        dg0Var.k(qf6.a0(null, null, i2, new Object[0]));
                                    }
                                    j38Var.f.a(z3, false);
                                    j38Var.setDivider(z4);
                                    uub.W(j38Var.e, wtb.n5, j38Var.a);
                                    if (list.size() == 0) {
                                        j38Var.setSubtitle(j38Var.e(qf6.M0(2131753507, null)));
                                        return;
                                    } else if (list.size() <= 3) {
                                        if (list.size() == 1) {
                                            j38Var.setSubtitle(j38Var.e(qf6.a0("BoostingFromAllCountries1", null, 2131753506, ((TLRPC.TL_help_country) list.get(0)).default_name)));
                                            return;
                                        } else if (list.size() == 2) {
                                            j38Var.setSubtitle(j38Var.e(qf6.a0("BoostingFromAllCountries2", null, 2131753505, ((TLRPC.TL_help_country) list.get(0)).default_name, ((TLRPC.TL_help_country) list.get(1)).default_name)));
                                            return;
                                        } else {
                                            j38Var.setSubtitle(j38Var.e(qf6.a0("BoostingFromAllCountries3", null, 2131753504, ((TLRPC.TL_help_country) list.get(0)).default_name, ((TLRPC.TL_help_country) list.get(1)).default_name, ((TLRPC.TL_help_country) list.get(2)).default_name)));
                                            return;
                                        }
                                    } else {
                                        j38Var.setSubtitle(j38Var.e(qf6.G(list.size(), "BoostingFromCountriesCount", new Object[0])));
                                        return;
                                    }
                                case 12:
                                    fu3 fu3Var = (fu3) view;
                                    TLObject tLObject = hn0Var.m;
                                    int i5 = hn0Var.i;
                                    int i6 = hn0Var.j;
                                    long j2 = hn0Var.h;
                                    CharSequence charSequence = hn0Var.c;
                                    boolean z5 = hn0Var.g;
                                    boolean z6 = hn0Var.b;
                                    fu3Var.w = tLObject;
                                    dg0 dg0Var2 = fu3Var.d;
                                    if (i5 >= 12) {
                                        dg0Var2.k(qf6.G(1, "Years", new Object[0]));
                                    } else {
                                        dg0Var2.k(qf6.G(i5, "Months", new Object[0]));
                                    }
                                    StringBuilder sb = new StringBuilder();
                                    bj0 h = bj0.h();
                                    if (i6 > 0) {
                                        j = j2 / i6;
                                    } else {
                                        j = j2;
                                    }
                                    sb.append(h.e(j, charSequence.toString()));
                                    sb.append(" x ");
                                    sb.append(i6);
                                    fu3Var.setSubtitle(sb.toString());
                                    ura uraVar = fu3Var.s;
                                    bj0 h2 = bj0.h();
                                    if (i6 <= 0) {
                                        j2 = 0;
                                    }
                                    uraVar.l(h2.e(j2, charSequence.toString()), false);
                                    fu3Var.setDivider(z5);
                                    fu3Var.f.a(z6, false);
                                    return;
                                case 13:
                                    qkb qkbVar = (qkb) view;
                                    qkbVar.setText(hn0Var.c);
                                    int i7 = hn0Var.i;
                                    vn vnVar = qkbVar.r;
                                    if (i7 > 0) {
                                        str = qf6.G(i7, "BoostingBoostsCountTitle", Integer.valueOf(i7));
                                    }
                                    vnVar.a();
                                    vnVar.c(str, true, true);
                                    return;
                                case 14:
                                    ((oo0) view).setGiveaway((TL_stories.PrepaidGiveaway) hn0Var.f);
                                    return;
                                case 15:
                                    kmb kmbVar = (kmb) view;
                                    CharSequence charSequence2 = hn0Var.c;
                                    boolean z7 = hn0Var.b;
                                    boolean z8 = hn0Var.g;
                                    kmbVar.L = hn0Var.l;
                                    kmbVar.f(charSequence2, z7, z8);
                                    return;
                                case 16:
                                    b64 b64Var = (b64) view;
                                    b64Var.setCount(hn0Var.i);
                                    b64Var.setAfterTextChangedListener(this.s);
                                    return;
                                case 17:
                                    u0b u0bVar = (u0b) view;
                                    TLObject tLObject2 = hn0Var.m;
                                    if (tLObject2 != null) {
                                        tL_starsGiveawayOption = (TL_stars.TL_starsGiveawayOption) tLObject2;
                                    }
                                    int i8 = hn0Var.i;
                                    long j3 = hn0Var.h;
                                    boolean z9 = hn0Var.b;
                                    TextView textView = u0bVar.f;
                                    vn vnVar2 = u0bVar.e;
                                    if (u0bVar.r == tL_starsGiveawayOption) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    u0bVar.a.a(z9, z2);
                                    u0bVar.r = tL_starsGiveawayOption;
                                    if (z2) {
                                        vnVar2.a();
                                    }
                                    vn vnVar3 = u0bVar.d;
                                    if (tL_starsGiveawayOption == null) {
                                        vnVar3.c(u0bVar.h, false, true);
                                        vnVar2.c(u0bVar.n, z2, true);
                                        textView.setText("");
                                    } else {
                                        vnVar3.c(qf6.H(' ', "GiveawayStars", (int) tL_starsGiveawayOption.stars), false, true);
                                        vnVar2.c(qf6.H(',', "BoostingStarOptionPerUser", (int) j3), z2, true);
                                        textView.setText(bj0.h().e(tL_starsGiveawayOption.amount, tL_starsGiveawayOption.currency));
                                    }
                                    int i9 = i8 + 1;
                                    u0bVar.s = i9;
                                    if (!z2) {
                                        u0bVar.w.e(true, i9);
                                    }
                                    u0bVar.invalidate();
                                    return;
                                default:
                                    return;
                            }
                        }
                        frb frbVar = (frb) view;
                        frbVar.setText(hn0Var.c);
                        frbVar.setBackground(hn0Var.g);
                        return;
                    }
                    ((hj5) view).setText(hn0Var.c);
                    return;
                }
                wsa wsaVar = (wsa) view;
                List list2 = hn0Var.k;
                int i10 = hn0Var.i;
                wsaVar.getClass();
                String[] strArr = new String[list2.size()];
                for (int i11 = 0; i11 < list2.size(); i11++) {
                    strArr[i11] = String.valueOf((Integer) list2.get(i11));
                }
                wsaVar.a.b(i10, null, strArr);
                wsaVar.setCallBack(this.h);
                return;
            }
            no0 no0Var = (no0) view;
            byte b2 = hn0Var.l;
            int i12 = hn0Var.i;
            TLRPC.User user = (TLRPC.User) hn0Var.f;
            boolean z10 = hn0Var.b;
            bf0 bf0Var = no0Var.c;
            stb stbVar = no0Var.a;
            dg0 dg0Var3 = no0Var.d;
            ura uraVar2 = no0Var.e;
            pc0 pc0Var = no0Var.b;
            if (no0Var.s == b2) {
                z = true;
            } else {
                z = false;
            }
            no0Var.s = b2;
            if (b2 == 0) {
                dg0Var3.k(qf6.M0(2131753526, null));
                no0Var.setSubtitle(qf6.M0(2131753152, null));
                uub.W(uraVar2, wtb.r5, stbVar);
                pc0Var.f(16);
                pc0Var.h(-15292942, -15630089);
                no0Var.setDivider(true);
                uub.Z(no0Var, no0Var.getContext(), 2131231236, wtb.b7);
            } else if (b2 == 1) {
                dg0Var3.k(qf6.M0(2131753578, null));
                if (i12 == 1 && user != null) {
                    no0Var.setSubtitle(no0Var.e(a10.f(uraVar2, mhc.r(user), false, null, 0)));
                } else if (i12 > 0) {
                    no0Var.setSubtitle(no0Var.e(qf6.G(i12, "Recipient", new Object[0])));
                } else {
                    no0Var.setSubtitle(no0Var.e(qf6.M0(2131753270, null)));
                }
                uub.W(uraVar2, wtb.n5, stbVar);
                pc0Var.f(6);
                pc0Var.h(-3905294, -6923014);
                no0Var.setDivider(false);
                uub.Z(no0Var, no0Var.getContext(), 2131231237, wtb.b7);
            } else if (b2 == 2) {
                dg0Var3.k(qf6.M0(2131753317, null));
                if (i12 == 1 && user != null) {
                    no0Var.setSubtitle(no0Var.e(a10.f(uraVar2, mhc.r(user), false, null, 0)));
                } else if (i12 > 0) {
                    no0Var.setSubtitle(no0Var.e(qf6.G(i12, "Recipient", new Object[0])));
                } else {
                    no0Var.setSubtitle(no0Var.e(qf6.M0(2131753152, null)));
                }
                uub.W(uraVar2, wtb.n5, stbVar);
                pc0Var.f(25);
                pc0Var.h(-3905294, -6923014);
                no0Var.setDivider(true);
                uub.Z(no0Var, no0Var.getContext(), 2131231236, wtb.b7);
            } else if (b2 == 3) {
                dg0Var3.k(qqb.b(qf6.M0(2131753242, null)));
                no0Var.setSubtitle(qf6.M0(2131753152, null));
                uub.W(uraVar2, wtb.r5, stbVar);
                pc0Var.f(26);
                pc0Var.h(-146917, -625593);
                no0Var.setDivider(false);
                uub.Z(no0Var, no0Var.getContext(), 2131231237, wtb.b7);
            }
            no0Var.f.a(z10, z);
            bf0Var.setImageDrawable(pc0Var);
            bf0Var.setRoundRadius(pl.M(20.0f));
            return;
        }
        gj5 gj5Var = (gj5) view;
        this.r = gj5Var;
        gj5Var.setBoostViaGifsText(this.w);
        this.r.setStars(hn0Var.g);
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        p4b p4bVar;
        boolean z;
        Context context = viewGroup.getContext();
        stb stbVar = this.d;
        switch (i) {
            case 2:
                p4bVar = new no0(context, stbVar);
                break;
            case 3:
                p4bVar = new View(context);
                break;
            case 4:
                int i2 = wtb.a7;
                View fiaVar = new fia(context, wtb.v0(i2, stbVar), 0);
                uub.h(i2, stbVar, fiaVar);
                p4bVar = fiaVar;
                break;
            case 5:
                p4bVar = new wsa(context, stbVar);
                break;
            case 6:
                View hj5Var = new hj5(context, wtb.L6, 21, 15, 3, false, false, this.d);
                uub.h(wtb.h5, stbVar, hj5Var);
                p4bVar = hj5Var;
                break;
            case 7:
                p4bVar = new frb(context, stbVar);
                break;
            case 8:
                p4bVar = new oa(context, stbVar);
                break;
            case 9:
                p4bVar = new y92(context, stbVar);
                break;
            case 10:
                p4bVar = new eb3(context, stbVar);
                break;
            case 11:
                gg0 gg0Var = new gg0(context, stbVar);
                gg0Var.c.setVisibility(8);
                p4bVar = gg0Var;
                break;
            case 12:
                p4bVar = new fu3(context, stbVar);
                break;
            case 13:
                View qkbVar = new qkb(context, stbVar);
                uub.h(wtb.h5, stbVar, qkbVar);
                p4bVar = qkbVar;
                break;
            case 14:
                p4bVar = new no0(context, stbVar);
                break;
            case 15:
                uqb uqbVar = new uqb(context, stbVar);
                uqbVar.setHeight(50);
                p4bVar = uqbVar;
                break;
            case 16:
                p4bVar = new b64(context, stbVar);
                break;
            case 17:
                p4bVar = new u0b(context, stbVar);
                break;
            case 18:
                p4b p4bVar2 = new p4b(context);
                String M0 = qf6.M0(2131747550, null);
                if (p4bVar2.c == -1) {
                    z = true;
                } else {
                    z = false;
                }
                p4bVar2.c = -1;
                vn vnVar = p4bVar2.a;
                vnVar.c(M0, z, true);
                int i3 = wtb.o6;
                wtb.u0(i3);
                uub.U(vnVar, i3, null);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                ImageView imageView = p4bVar2.b;
                uub.s(imageView, i3, null, mode);
                if (z) {
                    imageView.animate().rotation(0.0f).setDuration(340L).setInterpolator(k63.h);
                } else {
                    imageView.setRotation(0.0f);
                }
                p4bVar2.d = false;
                p4bVar2.setWillNotDraw(true);
                p4bVar = p4bVar2;
                break;
            default:
                p4bVar = new gj5(context, stbVar);
                break;
        }
        return x07.h(p4bVar, p4bVar, -1, -2);
    }
}
