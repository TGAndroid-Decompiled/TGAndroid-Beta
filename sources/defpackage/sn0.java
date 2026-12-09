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
public final class sn0 extends oa {
    public final iwb d;
    public hf9 f;
    public ap0 h;
    public ap0 n;
    public yk5 r;
    public ap0 s;
    public TLRPC.Chat w;
    public ArrayList e = new ArrayList();
    public final HashMap x = new HashMap();

    public sn0(iwb iwbVar) {
        this.d = iwbVar;
        sg2 sg2Var = new sg2(this, (byte) 5);
        ml7 a0 = ml7.a0(njc.t0);
        a0.a.b(new f40(a0, sg2Var, (byte) 9));
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        int i = ig9Var.f;
        if (i != 2 && i != 11 && i != 8 && i != 10 && i != 15 && i != 12 && i != 17 && i != 18) {
            return false;
        }
        return true;
    }

    public final int F(TLRPC.Chat chat) {
        Integer num;
        int i;
        TLRPC.ChatFull N0 = xi7.s1(njc.t0).N0(chat.id);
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
            if (((rn0) this.e.get(i)).a == 7) {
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
        return ((rn0) this.e.get(i)).a;
    }

    @Override
    public final void t(ig9 ig9Var, int i) {
        boolean z;
        int i2;
        int i3;
        long j;
        boolean z2;
        int i4 = ig9Var.f;
        View view = ig9Var.a;
        rn0 rn0Var = (rn0) this.e.get(i);
        if (i4 != 0) {
            TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption = null;
            if (i4 != 2) {
                if (i4 != 5) {
                    if (i4 != 6) {
                        if (i4 != 7) {
                            String str = "";
                            switch (i4) {
                                case 9:
                                    ga2 ga2Var = (ga2) view;
                                    TLRPC.InputPeer inputPeer = rn0Var.d;
                                    if (inputPeer != null) {
                                        if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                                            TLRPC.Chat M0 = xi7.s1(njc.t0).M0(Long.valueOf(inputPeer.chat_id));
                                            ga2Var.f(M0, rn0Var.i, rn0Var.g, F(M0));
                                        } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                                            TLRPC.Chat M02 = xi7.s1(njc.t0).M0(Long.valueOf(inputPeer.channel_id));
                                            ga2Var.f(M02, rn0Var.i, rn0Var.g, F(M02));
                                        }
                                    } else {
                                        TLRPC.Chat chat = rn0Var.e;
                                        ga2Var.f(chat, rn0Var.i, rn0Var.g, F(chat));
                                    }
                                    ga2Var.setChatDeleteListener(this.n);
                                    return;
                                case 10:
                                    ((nb3) view).setDate(rn0Var.h);
                                    return;
                                case 11:
                                    f68 f68Var = (f68) view;
                                    byte b = rn0Var.l;
                                    boolean z3 = rn0Var.b;
                                    boolean z4 = rn0Var.g;
                                    List list = (List) rn0Var.f;
                                    TLRPC.Chat chat2 = this.w;
                                    ng0 ng0Var = f68Var.d;
                                    f68Var.s = b;
                                    boolean V = we2.V(chat2);
                                    if (b == 0) {
                                        if (V) {
                                            i3 = 2131753584;
                                        } else {
                                            i3 = 2131753585;
                                        }
                                        ng0Var.k(kh6.a0(null, null, i3, new Object[0]));
                                    } else if (b == 1) {
                                        if (V) {
                                            i2 = 2131753322;
                                        } else {
                                            i2 = 2131753323;
                                        }
                                        ng0Var.k(kh6.a0(null, null, i2, new Object[0]));
                                    }
                                    f68Var.f.a(z3, false);
                                    f68Var.setDivider(z4);
                                    lxb.W(f68Var.e, nwb.n5, f68Var.a);
                                    if (list.size() == 0) {
                                        f68Var.setSubtitle(f68Var.e(kh6.M0(2131753508, null)));
                                        return;
                                    } else if (list.size() <= 3) {
                                        if (list.size() == 1) {
                                            f68Var.setSubtitle(f68Var.e(kh6.a0("BoostingFromAllCountries1", null, 2131753507, ((TLRPC.TL_help_country) list.get(0)).default_name)));
                                            return;
                                        } else if (list.size() == 2) {
                                            f68Var.setSubtitle(f68Var.e(kh6.a0("BoostingFromAllCountries2", null, 2131753506, ((TLRPC.TL_help_country) list.get(0)).default_name, ((TLRPC.TL_help_country) list.get(1)).default_name)));
                                            return;
                                        } else {
                                            f68Var.setSubtitle(f68Var.e(kh6.a0("BoostingFromAllCountries3", null, 2131753505, ((TLRPC.TL_help_country) list.get(0)).default_name, ((TLRPC.TL_help_country) list.get(1)).default_name, ((TLRPC.TL_help_country) list.get(2)).default_name)));
                                            return;
                                        }
                                    } else {
                                        f68Var.setSubtitle(f68Var.e(kh6.G(list.size(), "BoostingFromCountriesCount", new Object[0])));
                                        return;
                                    }
                                case 12:
                                    ou3 ou3Var = (ou3) view;
                                    TLObject tLObject = rn0Var.m;
                                    int i5 = rn0Var.i;
                                    int i6 = rn0Var.j;
                                    long j2 = rn0Var.h;
                                    CharSequence charSequence = rn0Var.c;
                                    boolean z5 = rn0Var.g;
                                    boolean z6 = rn0Var.b;
                                    ou3Var.w = tLObject;
                                    ng0 ng0Var2 = ou3Var.d;
                                    if (i5 >= 12) {
                                        ng0Var2.k(kh6.G(1, "Years", new Object[0]));
                                    } else {
                                        ng0Var2.k(kh6.G(i5, "Months", new Object[0]));
                                    }
                                    StringBuilder sb = new StringBuilder();
                                    lj0 h = lj0.h();
                                    if (i6 > 0) {
                                        j = j2 / i6;
                                    } else {
                                        j = j2;
                                    }
                                    sb.append(h.e(j, charSequence.toString()));
                                    sb.append(" x ");
                                    sb.append(i6);
                                    ou3Var.setSubtitle(sb.toString());
                                    qua quaVar = ou3Var.s;
                                    lj0 h2 = lj0.h();
                                    if (i6 <= 0) {
                                        j2 = 0;
                                    }
                                    quaVar.l(h2.e(j2, charSequence.toString()), false);
                                    ou3Var.setDivider(z5);
                                    ou3Var.f.a(z6, false);
                                    return;
                                case 13:
                                    hnb hnbVar = (hnb) view;
                                    hnbVar.setText(rn0Var.c);
                                    int i7 = rn0Var.i;
                                    io ioVar = hnbVar.r;
                                    if (i7 > 0) {
                                        str = kh6.G(i7, "BoostingBoostsCountTitle", Integer.valueOf(i7));
                                    }
                                    ioVar.a();
                                    ioVar.c(str, true, true);
                                    return;
                                case 14:
                                    ((yo0) view).setGiveaway((TL_stories.PrepaidGiveaway) rn0Var.f);
                                    return;
                                case 15:
                                    bpb bpbVar = (bpb) view;
                                    CharSequence charSequence2 = rn0Var.c;
                                    boolean z7 = rn0Var.b;
                                    boolean z8 = rn0Var.g;
                                    bpbVar.L = rn0Var.l;
                                    bpbVar.f(charSequence2, z7, z8);
                                    return;
                                case 16:
                                    j64 j64Var = (j64) view;
                                    j64Var.setCount(rn0Var.i);
                                    j64Var.setAfterTextChangedListener(this.s);
                                    return;
                                case 17:
                                    l3b l3bVar = (l3b) view;
                                    TLObject tLObject2 = rn0Var.m;
                                    if (tLObject2 != null) {
                                        tL_starsGiveawayOption = (TL_stars.TL_starsGiveawayOption) tLObject2;
                                    }
                                    int i8 = rn0Var.i;
                                    long j3 = rn0Var.h;
                                    boolean z9 = rn0Var.b;
                                    TextView textView = l3bVar.f;
                                    io ioVar2 = l3bVar.e;
                                    if (l3bVar.r == tL_starsGiveawayOption) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    l3bVar.a.a(z9, z2);
                                    l3bVar.r = tL_starsGiveawayOption;
                                    if (z2) {
                                        ioVar2.a();
                                    }
                                    io ioVar3 = l3bVar.d;
                                    if (tL_starsGiveawayOption == null) {
                                        ioVar3.c(l3bVar.h, false, true);
                                        ioVar2.c(l3bVar.n, z2, true);
                                        textView.setText("");
                                    } else {
                                        ioVar3.c(kh6.H(' ', "GiveawayStars", (int) tL_starsGiveawayOption.stars), false, true);
                                        ioVar2.c(kh6.H(',', "BoostingStarOptionPerUser", (int) j3), z2, true);
                                        textView.setText(lj0.h().e(tL_starsGiveawayOption.amount, tL_starsGiveawayOption.currency));
                                    }
                                    int i9 = i8 + 1;
                                    l3bVar.s = i9;
                                    if (!z2) {
                                        l3bVar.w.e(true, i9);
                                    }
                                    l3bVar.invalidate();
                                    return;
                                default:
                                    return;
                            }
                        }
                        vtb vtbVar = (vtb) view;
                        vtbVar.setText(rn0Var.c);
                        vtbVar.setBackground(rn0Var.g);
                        return;
                    }
                    ((zk5) view).setText(rn0Var.c);
                    return;
                }
                ova ovaVar = (ova) view;
                List list2 = rn0Var.k;
                int i10 = rn0Var.i;
                ovaVar.getClass();
                String[] strArr = new String[list2.size()];
                for (int i11 = 0; i11 < list2.size(); i11++) {
                    strArr[i11] = String.valueOf((Integer) list2.get(i11));
                }
                ovaVar.a.b(i10, null, strArr);
                ovaVar.setCallBack(this.h);
                return;
            }
            xo0 xo0Var = (xo0) view;
            byte b2 = rn0Var.l;
            int i12 = rn0Var.i;
            TLRPC.User user = (TLRPC.User) rn0Var.f;
            boolean z10 = rn0Var.b;
            lf0 lf0Var = xo0Var.c;
            iwb iwbVar = xo0Var.a;
            ng0 ng0Var3 = xo0Var.d;
            qua quaVar2 = xo0Var.e;
            zc0 zc0Var = xo0Var.b;
            if (xo0Var.s == b2) {
                z = true;
            } else {
                z = false;
            }
            xo0Var.s = b2;
            if (b2 == 0) {
                ng0Var3.k(kh6.M0(2131753527, null));
                xo0Var.setSubtitle(kh6.M0(2131753153, null));
                lxb.W(quaVar2, nwb.r5, iwbVar);
                zc0Var.f(16);
                zc0Var.h(-15292942, -15630089);
                xo0Var.setDivider(true);
                lxb.Z(xo0Var, xo0Var.getContext(), 2131231236, nwb.b7);
            } else if (b2 == 1) {
                ng0Var3.k(kh6.M0(2131753579, null));
                if (i12 == 1 && user != null) {
                    xo0Var.setSubtitle(xo0Var.e(k10.f(quaVar2, bkc.r(user), false, null, 0)));
                } else if (i12 > 0) {
                    xo0Var.setSubtitle(xo0Var.e(kh6.G(i12, "Recipient", new Object[0])));
                } else {
                    xo0Var.setSubtitle(xo0Var.e(kh6.M0(2131753271, null)));
                }
                lxb.W(quaVar2, nwb.n5, iwbVar);
                zc0Var.f(6);
                zc0Var.h(-3905294, -6923014);
                xo0Var.setDivider(false);
                lxb.Z(xo0Var, xo0Var.getContext(), 2131231237, nwb.b7);
            } else if (b2 == 2) {
                ng0Var3.k(kh6.M0(2131753318, null));
                if (i12 == 1 && user != null) {
                    xo0Var.setSubtitle(xo0Var.e(k10.f(quaVar2, bkc.r(user), false, null, 0)));
                } else if (i12 > 0) {
                    xo0Var.setSubtitle(xo0Var.e(kh6.G(i12, "Recipient", new Object[0])));
                } else {
                    xo0Var.setSubtitle(xo0Var.e(kh6.M0(2131753153, null)));
                }
                lxb.W(quaVar2, nwb.n5, iwbVar);
                zc0Var.f(25);
                zc0Var.h(-3905294, -6923014);
                xo0Var.setDivider(true);
                lxb.Z(xo0Var, xo0Var.getContext(), 2131231236, nwb.b7);
            } else if (b2 == 3) {
                ng0Var3.k(gtb.b(kh6.M0(2131753243, null)));
                xo0Var.setSubtitle(kh6.M0(2131753153, null));
                lxb.W(quaVar2, nwb.r5, iwbVar);
                zc0Var.f(26);
                zc0Var.h(-146917, -625593);
                xo0Var.setDivider(false);
                lxb.Z(xo0Var, xo0Var.getContext(), 2131231237, nwb.b7);
            }
            xo0Var.f.a(z10, z);
            lf0Var.setImageDrawable(zc0Var);
            lf0Var.setRoundRadius(bm.M(20.0f));
            return;
        }
        yk5 yk5Var = (yk5) view;
        this.r = yk5Var;
        yk5Var.setBoostViaGifsText(this.w);
        this.r.setStars(rn0Var.g);
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        g7b g7bVar;
        boolean z;
        Context context = viewGroup.getContext();
        iwb iwbVar = this.d;
        switch (i) {
            case 2:
                g7bVar = new xo0(context, iwbVar);
                break;
            case 3:
                g7bVar = new View(context);
                break;
            case 4:
                int i2 = nwb.a7;
                View skaVar = new ska(context, nwb.w0(i2, iwbVar), 0);
                lxb.h(i2, iwbVar, skaVar);
                g7bVar = skaVar;
                break;
            case 5:
                g7bVar = new ova(context, iwbVar);
                break;
            case 6:
                View zk5Var = new zk5(context, nwb.L6, 21, 15, 3, false, false, this.d);
                lxb.h(nwb.h5, iwbVar, zk5Var);
                g7bVar = zk5Var;
                break;
            case 7:
                g7bVar = new vtb(context, iwbVar);
                break;
            case 8:
                g7bVar = new ra(context, iwbVar);
                break;
            case 9:
                g7bVar = new ga2(context, iwbVar);
                break;
            case 10:
                g7bVar = new nb3(context, iwbVar);
                break;
            case 11:
                qg0 qg0Var = new qg0(context, iwbVar);
                qg0Var.c.setVisibility(8);
                g7bVar = qg0Var;
                break;
            case 12:
                g7bVar = new ou3(context, iwbVar);
                break;
            case 13:
                View hnbVar = new hnb(context, iwbVar);
                lxb.h(nwb.h5, iwbVar, hnbVar);
                g7bVar = hnbVar;
                break;
            case 14:
                g7bVar = new xo0(context, iwbVar);
                break;
            case 15:
                ktb ktbVar = new ktb(context, iwbVar);
                ktbVar.setHeight(50);
                g7bVar = ktbVar;
                break;
            case 16:
                g7bVar = new j64(context, iwbVar);
                break;
            case 17:
                g7bVar = new l3b(context, iwbVar);
                break;
            case 18:
                g7b g7bVar2 = new g7b(context);
                String M0 = kh6.M0(2131747502, null);
                if (g7bVar2.c == -1) {
                    z = true;
                } else {
                    z = false;
                }
                g7bVar2.c = -1;
                io ioVar = g7bVar2.a;
                ioVar.c(M0, z, true);
                int i3 = nwb.o6;
                nwb.v0(i3);
                lxb.U(ioVar, i3, null);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                ImageView imageView = g7bVar2.b;
                lxb.s(imageView, i3, null, mode);
                if (z) {
                    imageView.animate().rotation(0.0f).setDuration(340L).setInterpolator(t63.h);
                } else {
                    imageView.setRotation(0.0f);
                }
                g7bVar2.d = false;
                g7bVar2.setWillNotDraw(true);
                g7bVar = g7bVar2;
                break;
            default:
                g7bVar = new yk5(context, iwbVar);
                break;
        }
        return j07.h(g7bVar, g7bVar, -1, -2);
    }
}
