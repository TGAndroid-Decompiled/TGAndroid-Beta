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
    public final hvb d;
    public td9 f;
    public qo0 h;
    public qo0 n;
    public oj5 r;
    public qo0 s;
    public TLRPC.Chat w;
    public ArrayList e = new ArrayList();
    public final HashMap x = new HashMap();

    public in0(hvb hvbVar) {
        this.d = hvbVar;
        jg2 jg2Var = new jg2(this, (byte) 5);
        ak7 a0 = ak7.a0(nic.t0);
        a0.a.b(new x30(a0, jg2Var, (byte) 8));
    }

    @Override
    public final boolean D(ue9 ue9Var) {
        int i = ue9Var.f;
        if (i != 2 && i != 11 && i != 8 && i != 10 && i != 15 && i != 12 && i != 17 && i != 18) {
            return false;
        }
        return true;
    }

    public final int F(TLRPC.Chat chat) {
        Integer num;
        int i;
        TLRPC.ChatFull N0 = kh7.s1(nic.t0).N0(chat.id);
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
    public final void t(ue9 ue9Var, int i) {
        boolean z;
        int i2;
        int i3;
        long j;
        boolean z2;
        int i4 = ue9Var.f;
        View view = ue9Var.a;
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
                                    x92 x92Var = (x92) view;
                                    TLRPC.InputPeer inputPeer = hn0Var.d;
                                    if (inputPeer != null) {
                                        if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                                            TLRPC.Chat M0 = kh7.s1(nic.t0).M0(Long.valueOf(inputPeer.chat_id));
                                            x92Var.f(M0, hn0Var.i, hn0Var.g, F(M0));
                                        } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                                            TLRPC.Chat M02 = kh7.s1(nic.t0).M0(Long.valueOf(inputPeer.channel_id));
                                            x92Var.f(M02, hn0Var.i, hn0Var.g, F(M02));
                                        }
                                    } else {
                                        TLRPC.Chat chat = hn0Var.e;
                                        x92Var.f(chat, hn0Var.i, hn0Var.g, F(chat));
                                    }
                                    x92Var.setChatDeleteListener(this.n);
                                    return;
                                case 10:
                                    ((db3) view).setDate(hn0Var.h);
                                    return;
                                case 11:
                                    r48 r48Var = (r48) view;
                                    byte b = hn0Var.l;
                                    boolean z3 = hn0Var.b;
                                    boolean z4 = hn0Var.g;
                                    List list = (List) hn0Var.f;
                                    TLRPC.Chat chat2 = this.w;
                                    dg0 dg0Var = r48Var.d;
                                    r48Var.s = b;
                                    boolean V = ne2.V(chat2);
                                    if (b == 0) {
                                        if (V) {
                                            i3 = 2131753583;
                                        } else {
                                            i3 = 2131753584;
                                        }
                                        dg0Var.k(ag6.a0(null, null, i3, new Object[0]));
                                    } else if (b == 1) {
                                        if (V) {
                                            i2 = 2131753321;
                                        } else {
                                            i2 = 2131753322;
                                        }
                                        dg0Var.k(ag6.a0(null, null, i2, new Object[0]));
                                    }
                                    r48Var.f.a(z3, false);
                                    r48Var.setDivider(z4);
                                    jwb.W(r48Var.e, lvb.n5, r48Var.a);
                                    if (list.size() == 0) {
                                        r48Var.setSubtitle(r48Var.e(ag6.M0(2131753507, null)));
                                        return;
                                    } else if (list.size() <= 3) {
                                        if (list.size() == 1) {
                                            r48Var.setSubtitle(r48Var.e(ag6.a0("BoostingFromAllCountries1", null, 2131753506, ((TLRPC.TL_help_country) list.get(0)).default_name)));
                                            return;
                                        } else if (list.size() == 2) {
                                            r48Var.setSubtitle(r48Var.e(ag6.a0("BoostingFromAllCountries2", null, 2131753505, ((TLRPC.TL_help_country) list.get(0)).default_name, ((TLRPC.TL_help_country) list.get(1)).default_name)));
                                            return;
                                        } else {
                                            r48Var.setSubtitle(r48Var.e(ag6.a0("BoostingFromAllCountries3", null, 2131753504, ((TLRPC.TL_help_country) list.get(0)).default_name, ((TLRPC.TL_help_country) list.get(1)).default_name, ((TLRPC.TL_help_country) list.get(2)).default_name)));
                                            return;
                                        }
                                    } else {
                                        r48Var.setSubtitle(r48Var.e(ag6.G(list.size(), "BoostingFromCountriesCount", new Object[0])));
                                        return;
                                    }
                                case 12:
                                    gu3 gu3Var = (gu3) view;
                                    TLObject tLObject = hn0Var.m;
                                    int i5 = hn0Var.i;
                                    int i6 = hn0Var.j;
                                    long j2 = hn0Var.h;
                                    CharSequence charSequence = hn0Var.c;
                                    boolean z5 = hn0Var.g;
                                    boolean z6 = hn0Var.b;
                                    gu3Var.w = tLObject;
                                    dg0 dg0Var2 = gu3Var.d;
                                    if (i5 >= 12) {
                                        dg0Var2.k(ag6.G(1, "Years", new Object[0]));
                                    } else {
                                        dg0Var2.k(ag6.G(i5, "Months", new Object[0]));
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
                                    gu3Var.setSubtitle(sb.toString());
                                    gta gtaVar = gu3Var.s;
                                    bj0 h2 = bj0.h();
                                    if (i6 <= 0) {
                                        j2 = 0;
                                    }
                                    gtaVar.l(h2.e(j2, charSequence.toString()), false);
                                    gu3Var.setDivider(z5);
                                    gu3Var.f.a(z6, false);
                                    return;
                                case 13:
                                    dmb dmbVar = (dmb) view;
                                    dmbVar.setText(hn0Var.c);
                                    int i7 = hn0Var.i;
                                    vn vnVar = dmbVar.r;
                                    if (i7 > 0) {
                                        str = ag6.G(i7, "BoostingBoostsCountTitle", Integer.valueOf(i7));
                                    }
                                    vnVar.a();
                                    vnVar.c(str, true, true);
                                    return;
                                case 14:
                                    ((oo0) view).setGiveaway((TL_stories.PrepaidGiveaway) hn0Var.f);
                                    return;
                                case 15:
                                    xnb xnbVar = (xnb) view;
                                    CharSequence charSequence2 = hn0Var.c;
                                    boolean z7 = hn0Var.b;
                                    boolean z8 = hn0Var.g;
                                    xnbVar.L = hn0Var.l;
                                    xnbVar.f(charSequence2, z7, z8);
                                    return;
                                case 16:
                                    b64 b64Var = (b64) view;
                                    b64Var.setCount(hn0Var.i);
                                    b64Var.setAfterTextChangedListener(this.s);
                                    return;
                                case 17:
                                    h2b h2bVar = (h2b) view;
                                    TLObject tLObject2 = hn0Var.m;
                                    if (tLObject2 != null) {
                                        tL_starsGiveawayOption = (TL_stars.TL_starsGiveawayOption) tLObject2;
                                    }
                                    int i8 = hn0Var.i;
                                    long j3 = hn0Var.h;
                                    boolean z9 = hn0Var.b;
                                    TextView textView = h2bVar.f;
                                    vn vnVar2 = h2bVar.e;
                                    if (h2bVar.r == tL_starsGiveawayOption) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    h2bVar.a.a(z9, z2);
                                    h2bVar.r = tL_starsGiveawayOption;
                                    if (z2) {
                                        vnVar2.a();
                                    }
                                    vn vnVar3 = h2bVar.d;
                                    if (tL_starsGiveawayOption == null) {
                                        vnVar3.c(h2bVar.h, false, true);
                                        vnVar2.c(h2bVar.n, z2, true);
                                        textView.setText("");
                                    } else {
                                        vnVar3.c(ag6.H(' ', "GiveawayStars", (int) tL_starsGiveawayOption.stars), false, true);
                                        vnVar2.c(ag6.H(',', "BoostingStarOptionPerUser", (int) j3), z2, true);
                                        textView.setText(bj0.h().e(tL_starsGiveawayOption.amount, tL_starsGiveawayOption.currency));
                                    }
                                    int i9 = i8 + 1;
                                    h2bVar.s = i9;
                                    if (!z2) {
                                        h2bVar.w.e(true, i9);
                                    }
                                    h2bVar.invalidate();
                                    return;
                                default:
                                    return;
                            }
                        }
                        ssb ssbVar = (ssb) view;
                        ssbVar.setText(hn0Var.c);
                        ssbVar.setBackground(hn0Var.g);
                        return;
                    }
                    ((pj5) view).setText(hn0Var.c);
                    return;
                }
                iua iuaVar = (iua) view;
                List list2 = hn0Var.k;
                int i10 = hn0Var.i;
                iuaVar.getClass();
                String[] strArr = new String[list2.size()];
                for (int i11 = 0; i11 < list2.size(); i11++) {
                    strArr[i11] = String.valueOf((Integer) list2.get(i11));
                }
                iuaVar.a.b(i10, null, strArr);
                iuaVar.setCallBack(this.h);
                return;
            }
            no0 no0Var = (no0) view;
            byte b2 = hn0Var.l;
            int i12 = hn0Var.i;
            TLRPC.User user = (TLRPC.User) hn0Var.f;
            boolean z10 = hn0Var.b;
            bf0 bf0Var = no0Var.c;
            hvb hvbVar = no0Var.a;
            dg0 dg0Var3 = no0Var.d;
            gta gtaVar2 = no0Var.e;
            pc0 pc0Var = no0Var.b;
            if (no0Var.s == b2) {
                z = true;
            } else {
                z = false;
            }
            no0Var.s = b2;
            if (b2 == 0) {
                dg0Var3.k(ag6.M0(2131753526, null));
                no0Var.setSubtitle(ag6.M0(2131753152, null));
                jwb.W(gtaVar2, lvb.r5, hvbVar);
                pc0Var.f(16);
                pc0Var.h(-15292942, -15630089);
                no0Var.setDivider(true);
                jwb.Z(no0Var, no0Var.getContext(), 2131231236, lvb.b7);
            } else if (b2 == 1) {
                dg0Var3.k(ag6.M0(2131753578, null));
                if (i12 == 1 && user != null) {
                    no0Var.setSubtitle(no0Var.e(a10.f(gtaVar2, bjc.r(user), false, null, 0)));
                } else if (i12 > 0) {
                    no0Var.setSubtitle(no0Var.e(ag6.G(i12, "Recipient", new Object[0])));
                } else {
                    no0Var.setSubtitle(no0Var.e(ag6.M0(2131753270, null)));
                }
                jwb.W(gtaVar2, lvb.n5, hvbVar);
                pc0Var.f(6);
                pc0Var.h(-3905294, -6923014);
                no0Var.setDivider(false);
                jwb.Z(no0Var, no0Var.getContext(), 2131231237, lvb.b7);
            } else if (b2 == 2) {
                dg0Var3.k(ag6.M0(2131753317, null));
                if (i12 == 1 && user != null) {
                    no0Var.setSubtitle(no0Var.e(a10.f(gtaVar2, bjc.r(user), false, null, 0)));
                } else if (i12 > 0) {
                    no0Var.setSubtitle(no0Var.e(ag6.G(i12, "Recipient", new Object[0])));
                } else {
                    no0Var.setSubtitle(no0Var.e(ag6.M0(2131753152, null)));
                }
                jwb.W(gtaVar2, lvb.n5, hvbVar);
                pc0Var.f(25);
                pc0Var.h(-3905294, -6923014);
                no0Var.setDivider(true);
                jwb.Z(no0Var, no0Var.getContext(), 2131231236, lvb.b7);
            } else if (b2 == 3) {
                dg0Var3.k(dsb.b(ag6.M0(2131753242, null)));
                no0Var.setSubtitle(ag6.M0(2131753152, null));
                jwb.W(gtaVar2, lvb.r5, hvbVar);
                pc0Var.f(26);
                pc0Var.h(-146917, -625593);
                no0Var.setDivider(false);
                jwb.Z(no0Var, no0Var.getContext(), 2131231237, lvb.b7);
            }
            no0Var.f.a(z10, z);
            bf0Var.setImageDrawable(pc0Var);
            bf0Var.setRoundRadius(pl.M(20.0f));
            return;
        }
        oj5 oj5Var = (oj5) view;
        this.r = oj5Var;
        oj5Var.setBoostViaGifsText(this.w);
        this.r.setStars(hn0Var.g);
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        b6b b6bVar;
        boolean z;
        Context context = viewGroup.getContext();
        hvb hvbVar = this.d;
        switch (i) {
            case 2:
                b6bVar = new no0(context, hvbVar);
                break;
            case 3:
                b6bVar = new View(context);
                break;
            case 4:
                int i2 = lvb.a7;
                View mjaVar = new mja(context, lvb.v0(i2, hvbVar), 0);
                jwb.h(i2, hvbVar, mjaVar);
                b6bVar = mjaVar;
                break;
            case 5:
                b6bVar = new iua(context, hvbVar);
                break;
            case 6:
                View pj5Var = new pj5(context, lvb.L6, 21, 15, 3, false, false, this.d);
                jwb.h(lvb.h5, hvbVar, pj5Var);
                b6bVar = pj5Var;
                break;
            case 7:
                b6bVar = new ssb(context, hvbVar);
                break;
            case 8:
                b6bVar = new oa(context, hvbVar);
                break;
            case 9:
                b6bVar = new x92(context, hvbVar);
                break;
            case 10:
                b6bVar = new db3(context, hvbVar);
                break;
            case 11:
                gg0 gg0Var = new gg0(context, hvbVar);
                gg0Var.c.setVisibility(8);
                b6bVar = gg0Var;
                break;
            case 12:
                b6bVar = new gu3(context, hvbVar);
                break;
            case 13:
                View dmbVar = new dmb(context, hvbVar);
                jwb.h(lvb.h5, hvbVar, dmbVar);
                b6bVar = dmbVar;
                break;
            case 14:
                b6bVar = new no0(context, hvbVar);
                break;
            case 15:
                hsb hsbVar = new hsb(context, hvbVar);
                hsbVar.setHeight(50);
                b6bVar = hsbVar;
                break;
            case 16:
                b6bVar = new b64(context, hvbVar);
                break;
            case 17:
                b6bVar = new h2b(context, hvbVar);
                break;
            case 18:
                b6b b6bVar2 = new b6b(context);
                String M0 = ag6.M0(2131747510, null);
                if (b6bVar2.c == -1) {
                    z = true;
                } else {
                    z = false;
                }
                b6bVar2.c = -1;
                vn vnVar = b6bVar2.a;
                vnVar.c(M0, z, true);
                int i3 = lvb.o6;
                lvb.u0(i3);
                jwb.U(vnVar, i3, null);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                ImageView imageView = b6bVar2.b;
                jwb.s(imageView, i3, null, mode);
                if (z) {
                    imageView.animate().rotation(0.0f).setDuration(340L).setInterpolator(j63.h);
                } else {
                    imageView.setRotation(0.0f);
                }
                b6bVar2.d = false;
                b6bVar2.setWillNotDraw(true);
                b6bVar = b6bVar2;
                break;
            default:
                b6bVar = new oj5(context, hvbVar);
                break;
        }
        return wx6.h(b6bVar, b6bVar, -1, -2);
    }
}
