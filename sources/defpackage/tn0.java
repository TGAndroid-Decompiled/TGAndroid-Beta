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
public final class tn0 extends na {
    public final ewb d;
    public ye9 f;
    public bp0 h;
    public bp0 n;
    public xk5 r;
    public bp0 s;
    public TLRPC.Chat w;
    public ArrayList e = new ArrayList();
    public final HashMap x = new HashMap();

    public tn0(ewb ewbVar) {
        this.d = ewbVar;
        rg2 rg2Var = new rg2(this, (byte) 5);
        zk7 a0 = zk7.a0(djc.t0);
        a0.a.b(new d40(a0, rg2Var, (byte) 9));
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        int i = zf9Var.f;
        if (i != 2 && i != 11 && i != 8 && i != 10 && i != 15 && i != 12 && i != 17 && i != 18) {
            return false;
        }
        return true;
    }

    public final int F(TLRPC.Chat chat) {
        Integer num;
        int i;
        TLRPC.ChatFull N0 = li7.s1(djc.t0).N0(chat.id);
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
            if (((sn0) this.e.get(i)).a == 7) {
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
        return ((sn0) this.e.get(i)).a;
    }

    @Override
    public final void t(zf9 zf9Var, int i) {
        boolean z;
        int i2;
        int i3;
        long j;
        boolean z2;
        int i4 = zf9Var.f;
        View view = zf9Var.a;
        sn0 sn0Var = (sn0) this.e.get(i);
        if (i4 != 0) {
            TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption = null;
            if (i4 != 2) {
                if (i4 != 5) {
                    if (i4 != 6) {
                        if (i4 != 7) {
                            String str = "";
                            switch (i4) {
                                case 9:
                                    ea2 ea2Var = (ea2) view;
                                    TLRPC.InputPeer inputPeer = sn0Var.d;
                                    if (inputPeer != null) {
                                        if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                                            TLRPC.Chat M0 = li7.s1(djc.t0).M0(Long.valueOf(inputPeer.chat_id));
                                            ea2Var.f(M0, sn0Var.i, sn0Var.g, F(M0));
                                        } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                                            TLRPC.Chat M02 = li7.s1(djc.t0).M0(Long.valueOf(inputPeer.channel_id));
                                            ea2Var.f(M02, sn0Var.i, sn0Var.g, F(M02));
                                        }
                                    } else {
                                        TLRPC.Chat chat = sn0Var.e;
                                        ea2Var.f(chat, sn0Var.i, sn0Var.g, F(chat));
                                    }
                                    ea2Var.setChatDeleteListener(this.n);
                                    return;
                                case 10:
                                    ((lb3) view).setDate(sn0Var.h);
                                    return;
                                case 11:
                                    u58 u58Var = (u58) view;
                                    byte b = sn0Var.l;
                                    boolean z3 = sn0Var.b;
                                    boolean z4 = sn0Var.g;
                                    List list = (List) sn0Var.f;
                                    TLRPC.Chat chat2 = this.w;
                                    ng0 ng0Var = u58Var.d;
                                    u58Var.s = b;
                                    boolean V = ve2.V(chat2);
                                    if (b == 0) {
                                        if (V) {
                                            i3 = 2131753585;
                                        } else {
                                            i3 = 2131753586;
                                        }
                                        ng0Var.k(jh6.a0(null, null, i3, new Object[0]));
                                    } else if (b == 1) {
                                        if (V) {
                                            i2 = 2131753323;
                                        } else {
                                            i2 = 2131753324;
                                        }
                                        ng0Var.k(jh6.a0(null, null, i2, new Object[0]));
                                    }
                                    u58Var.f.a(z3, false);
                                    u58Var.setDivider(z4);
                                    hxb.W(u58Var.e, jwb.n5, u58Var.a);
                                    if (list.size() == 0) {
                                        u58Var.setSubtitle(u58Var.e(jh6.M0(2131753509, null)));
                                        return;
                                    } else if (list.size() <= 3) {
                                        if (list.size() == 1) {
                                            u58Var.setSubtitle(u58Var.e(jh6.a0("BoostingFromAllCountries1", null, 2131753508, ((TLRPC.TL_help_country) list.get(0)).default_name)));
                                            return;
                                        } else if (list.size() == 2) {
                                            u58Var.setSubtitle(u58Var.e(jh6.a0("BoostingFromAllCountries2", null, 2131753507, ((TLRPC.TL_help_country) list.get(0)).default_name, ((TLRPC.TL_help_country) list.get(1)).default_name)));
                                            return;
                                        } else {
                                            u58Var.setSubtitle(u58Var.e(jh6.a0("BoostingFromAllCountries3", null, 2131753506, ((TLRPC.TL_help_country) list.get(0)).default_name, ((TLRPC.TL_help_country) list.get(1)).default_name, ((TLRPC.TL_help_country) list.get(2)).default_name)));
                                            return;
                                        }
                                    } else {
                                        u58Var.setSubtitle(u58Var.e(jh6.G(list.size(), "BoostingFromCountriesCount", new Object[0])));
                                        return;
                                    }
                                case 12:
                                    mu3 mu3Var = (mu3) view;
                                    TLObject tLObject = sn0Var.m;
                                    int i5 = sn0Var.i;
                                    int i6 = sn0Var.j;
                                    long j2 = sn0Var.h;
                                    CharSequence charSequence = sn0Var.c;
                                    boolean z5 = sn0Var.g;
                                    boolean z6 = sn0Var.b;
                                    mu3Var.w = tLObject;
                                    ng0 ng0Var2 = mu3Var.d;
                                    if (i5 >= 12) {
                                        ng0Var2.k(jh6.G(1, "Years", new Object[0]));
                                    } else {
                                        ng0Var2.k(jh6.G(i5, "Months", new Object[0]));
                                    }
                                    StringBuilder sb = new StringBuilder();
                                    mj0 h = mj0.h();
                                    if (i6 > 0) {
                                        j = j2 / i6;
                                    } else {
                                        j = j2;
                                    }
                                    sb.append(h.e(j, charSequence.toString()));
                                    sb.append(" x ");
                                    sb.append(i6);
                                    mu3Var.setSubtitle(sb.toString());
                                    kua kuaVar = mu3Var.s;
                                    mj0 h2 = mj0.h();
                                    if (i6 <= 0) {
                                        j2 = 0;
                                    }
                                    kuaVar.l(h2.e(j2, charSequence.toString()), false);
                                    mu3Var.setDivider(z5);
                                    mu3Var.f.a(z6, false);
                                    return;
                                case 13:
                                    dnb dnbVar = (dnb) view;
                                    dnbVar.setText(sn0Var.c);
                                    int i7 = sn0Var.i;
                                    io ioVar = dnbVar.r;
                                    if (i7 > 0) {
                                        str = jh6.G(i7, "BoostingBoostsCountTitle", Integer.valueOf(i7));
                                    }
                                    ioVar.a();
                                    ioVar.c(str, true, true);
                                    return;
                                case 14:
                                    ((zo0) view).setGiveaway((TL_stories.PrepaidGiveaway) sn0Var.f);
                                    return;
                                case 15:
                                    xob xobVar = (xob) view;
                                    CharSequence charSequence2 = sn0Var.c;
                                    boolean z7 = sn0Var.b;
                                    boolean z8 = sn0Var.g;
                                    xobVar.L = sn0Var.l;
                                    xobVar.f(charSequence2, z7, z8);
                                    return;
                                case 16:
                                    h64 h64Var = (h64) view;
                                    h64Var.setCount(sn0Var.i);
                                    h64Var.setAfterTextChangedListener(this.s);
                                    return;
                                case 17:
                                    h3b h3bVar = (h3b) view;
                                    TLObject tLObject2 = sn0Var.m;
                                    if (tLObject2 != null) {
                                        tL_starsGiveawayOption = (TL_stars.TL_starsGiveawayOption) tLObject2;
                                    }
                                    int i8 = sn0Var.i;
                                    long j3 = sn0Var.h;
                                    boolean z9 = sn0Var.b;
                                    TextView textView = h3bVar.f;
                                    io ioVar2 = h3bVar.e;
                                    if (h3bVar.r == tL_starsGiveawayOption) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    h3bVar.a.a(z9, z2);
                                    h3bVar.r = tL_starsGiveawayOption;
                                    if (z2) {
                                        ioVar2.a();
                                    }
                                    io ioVar3 = h3bVar.d;
                                    if (tL_starsGiveawayOption == null) {
                                        ioVar3.c(h3bVar.h, false, true);
                                        ioVar2.c(h3bVar.n, z2, true);
                                        textView.setText("");
                                    } else {
                                        ioVar3.c(jh6.H(' ', "GiveawayStars", (int) tL_starsGiveawayOption.stars), false, true);
                                        ioVar2.c(jh6.H(',', "BoostingStarOptionPerUser", (int) j3), z2, true);
                                        textView.setText(mj0.h().e(tL_starsGiveawayOption.amount, tL_starsGiveawayOption.currency));
                                    }
                                    int i9 = i8 + 1;
                                    h3bVar.s = i9;
                                    if (!z2) {
                                        h3bVar.w.e(true, i9);
                                    }
                                    h3bVar.invalidate();
                                    return;
                                default:
                                    return;
                            }
                        }
                        qtb qtbVar = (qtb) view;
                        qtbVar.setText(sn0Var.c);
                        qtbVar.setBackground(sn0Var.g);
                        return;
                    }
                    ((yk5) view).setText(sn0Var.c);
                    return;
                }
                iva ivaVar = (iva) view;
                List list2 = sn0Var.k;
                int i10 = sn0Var.i;
                ivaVar.getClass();
                String[] strArr = new String[list2.size()];
                for (int i11 = 0; i11 < list2.size(); i11++) {
                    strArr[i11] = String.valueOf((Integer) list2.get(i11));
                }
                ivaVar.a.b(i10, null, strArr);
                ivaVar.setCallBack(this.h);
                return;
            }
            yo0 yo0Var = (yo0) view;
            byte b2 = sn0Var.l;
            int i12 = sn0Var.i;
            TLRPC.User user = (TLRPC.User) sn0Var.f;
            boolean z10 = sn0Var.b;
            lf0 lf0Var = yo0Var.c;
            ewb ewbVar = yo0Var.a;
            ng0 ng0Var3 = yo0Var.d;
            kua kuaVar2 = yo0Var.e;
            zc0 zc0Var = yo0Var.b;
            if (yo0Var.s == b2) {
                z = true;
            } else {
                z = false;
            }
            yo0Var.s = b2;
            if (b2 == 0) {
                ng0Var3.k(jh6.M0(2131753528, null));
                yo0Var.setSubtitle(jh6.M0(2131753154, null));
                hxb.W(kuaVar2, jwb.r5, ewbVar);
                zc0Var.f(16);
                zc0Var.h(-15292942, -15630089);
                yo0Var.setDivider(true);
                hxb.Z(yo0Var, yo0Var.getContext(), 2131231236, jwb.b7);
            } else if (b2 == 1) {
                ng0Var3.k(jh6.M0(2131753580, null));
                if (i12 == 1 && user != null) {
                    yo0Var.setSubtitle(yo0Var.e(j10.f(kuaVar2, rjc.r(user), false, null, 0)));
                } else if (i12 > 0) {
                    yo0Var.setSubtitle(yo0Var.e(jh6.G(i12, "Recipient", new Object[0])));
                } else {
                    yo0Var.setSubtitle(yo0Var.e(jh6.M0(2131753272, null)));
                }
                hxb.W(kuaVar2, jwb.n5, ewbVar);
                zc0Var.f(6);
                zc0Var.h(-3905294, -6923014);
                yo0Var.setDivider(false);
                hxb.Z(yo0Var, yo0Var.getContext(), 2131231237, jwb.b7);
            } else if (b2 == 2) {
                ng0Var3.k(jh6.M0(2131753319, null));
                if (i12 == 1 && user != null) {
                    yo0Var.setSubtitle(yo0Var.e(j10.f(kuaVar2, rjc.r(user), false, null, 0)));
                } else if (i12 > 0) {
                    yo0Var.setSubtitle(yo0Var.e(jh6.G(i12, "Recipient", new Object[0])));
                } else {
                    yo0Var.setSubtitle(yo0Var.e(jh6.M0(2131753154, null)));
                }
                hxb.W(kuaVar2, jwb.n5, ewbVar);
                zc0Var.f(25);
                zc0Var.h(-3905294, -6923014);
                yo0Var.setDivider(true);
                hxb.Z(yo0Var, yo0Var.getContext(), 2131231236, jwb.b7);
            } else if (b2 == 3) {
                ng0Var3.k(btb.b(jh6.M0(2131753244, null)));
                yo0Var.setSubtitle(jh6.M0(2131753154, null));
                hxb.W(kuaVar2, jwb.r5, ewbVar);
                zc0Var.f(26);
                zc0Var.h(-146917, -625593);
                yo0Var.setDivider(false);
                hxb.Z(yo0Var, yo0Var.getContext(), 2131231237, jwb.b7);
            }
            yo0Var.f.a(z10, z);
            lf0Var.setImageDrawable(zc0Var);
            lf0Var.setRoundRadius(am.M(20.0f));
            return;
        }
        xk5 xk5Var = (xk5) view;
        this.r = xk5Var;
        xk5Var.setBoostViaGifsText(this.w);
        this.r.setStars(sn0Var.g);
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        c7b c7bVar;
        boolean z;
        Context context = viewGroup.getContext();
        ewb ewbVar = this.d;
        switch (i) {
            case 2:
                c7bVar = new yo0(context, ewbVar);
                break;
            case 3:
                c7bVar = new View(context);
                break;
            case 4:
                int i2 = jwb.a7;
                View mkaVar = new mka(context, jwb.w0(i2, ewbVar), 0);
                hxb.h(i2, ewbVar, mkaVar);
                c7bVar = mkaVar;
                break;
            case 5:
                c7bVar = new iva(context, ewbVar);
                break;
            case 6:
                View yk5Var = new yk5(context, jwb.L6, 21, 15, 3, false, false, this.d);
                hxb.h(jwb.h5, ewbVar, yk5Var);
                c7bVar = yk5Var;
                break;
            case 7:
                c7bVar = new qtb(context, ewbVar);
                break;
            case 8:
                c7bVar = new qa(context, ewbVar);
                break;
            case 9:
                c7bVar = new ea2(context, ewbVar);
                break;
            case 10:
                c7bVar = new lb3(context, ewbVar);
                break;
            case 11:
                qg0 qg0Var = new qg0(context, ewbVar);
                qg0Var.c.setVisibility(8);
                c7bVar = qg0Var;
                break;
            case 12:
                c7bVar = new mu3(context, ewbVar);
                break;
            case 13:
                View dnbVar = new dnb(context, ewbVar);
                hxb.h(jwb.h5, ewbVar, dnbVar);
                c7bVar = dnbVar;
                break;
            case 14:
                c7bVar = new yo0(context, ewbVar);
                break;
            case 15:
                ftb ftbVar = new ftb(context, ewbVar);
                ftbVar.setHeight(50);
                c7bVar = ftbVar;
                break;
            case 16:
                c7bVar = new h64(context, ewbVar);
                break;
            case 17:
                c7bVar = new h3b(context, ewbVar);
                break;
            case 18:
                c7b c7bVar2 = new c7b(context);
                String M0 = jh6.M0(2131747494, null);
                if (c7bVar2.c == -1) {
                    z = true;
                } else {
                    z = false;
                }
                c7bVar2.c = -1;
                io ioVar = c7bVar2.a;
                ioVar.c(M0, z, true);
                int i3 = jwb.o6;
                jwb.v0(i3);
                hxb.U(ioVar, i3, null);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                ImageView imageView = c7bVar2.b;
                hxb.s(imageView, i3, null, mode);
                if (z) {
                    imageView.animate().rotation(0.0f).setDuration(340L).setInterpolator(r63.h);
                } else {
                    imageView.setRotation(0.0f);
                }
                c7bVar2.d = false;
                c7bVar2.setWillNotDraw(true);
                c7bVar = c7bVar2;
                break;
            default:
                c7bVar = new xk5(context, ewbVar);
                break;
        }
        return xz6.h(c7bVar, c7bVar, -1, -2);
    }
}
