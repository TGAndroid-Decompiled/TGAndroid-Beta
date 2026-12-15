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
public final class tn0 extends oa {
    public final cyb d;
    public gg9 f;
    public bp0 h;
    public bp0 n;
    public xl5 r;
    public bp0 s;
    public TLRPC.Chat w;
    public ArrayList e = new ArrayList();
    public final HashMap x = new HashMap();

    public tn0(cyb cybVar) {
        this.d = cybVar;
        ah2 ah2Var = new ah2(this, (byte) 5);
        cm7 a0 = cm7.a0(ilc.t0);
        a0.a.b(new d40(a0, ah2Var, (byte) 9));
    }

    @Override
    public final boolean D(hh9 hh9Var) {
        int i = hh9Var.f;
        if (i != 2 && i != 11 && i != 8 && i != 10 && i != 15 && i != 12 && i != 17 && i != 18) {
            return false;
        }
        return true;
    }

    public final int F(TLRPC.Chat chat) {
        Integer num;
        int i;
        TLRPC.ChatFull N0 = oj7.s1(ilc.t0).N0(chat.id);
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
    public final void t(hh9 hh9Var, int i) {
        boolean z;
        int i2;
        int i3;
        long j;
        boolean z2;
        int i4 = hh9Var.f;
        View view = hh9Var.a;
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
                                    ha2 ha2Var = (ha2) view;
                                    TLRPC.InputPeer inputPeer = sn0Var.d;
                                    if (inputPeer != null) {
                                        if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                                            TLRPC.Chat M0 = oj7.s1(ilc.t0).M0(Long.valueOf(inputPeer.chat_id));
                                            ha2Var.f(M0, sn0Var.i, sn0Var.g, F(M0));
                                        } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                                            TLRPC.Chat M02 = oj7.s1(ilc.t0).M0(Long.valueOf(inputPeer.channel_id));
                                            ha2Var.f(M02, sn0Var.i, sn0Var.g, F(M02));
                                        }
                                    } else {
                                        TLRPC.Chat chat = sn0Var.e;
                                        ha2Var.f(chat, sn0Var.i, sn0Var.g, F(chat));
                                    }
                                    ha2Var.setChatDeleteListener(this.n);
                                    return;
                                case 10:
                                    ((zb3) view).setDate(sn0Var.h);
                                    return;
                                case 11:
                                    b78 b78Var = (b78) view;
                                    byte b = sn0Var.l;
                                    boolean z3 = sn0Var.b;
                                    boolean z4 = sn0Var.g;
                                    List list = (List) sn0Var.f;
                                    TLRPC.Chat chat2 = this.w;
                                    og0 og0Var = b78Var.d;
                                    b78Var.s = b;
                                    boolean V = bf2.V(chat2);
                                    if (b == 0) {
                                        if (V) {
                                            i3 = 2131753585;
                                        } else {
                                            i3 = 2131753586;
                                        }
                                        og0Var.k(ki6.a0(null, null, i3, new Object[0]));
                                    } else if (b == 1) {
                                        if (V) {
                                            i2 = 2131753323;
                                        } else {
                                            i2 = 2131753324;
                                        }
                                        og0Var.k(ki6.a0(null, null, i2, new Object[0]));
                                    }
                                    b78Var.f.a(z3, false);
                                    b78Var.setDivider(z4);
                                    izb.W(b78Var.e, gyb.h5, b78Var.a);
                                    if (list.size() == 0) {
                                        b78Var.setSubtitle(b78Var.e(ki6.M0(2131753509, null)));
                                        return;
                                    } else if (list.size() <= 3) {
                                        if (list.size() == 1) {
                                            b78Var.setSubtitle(b78Var.e(ki6.a0("BoostingFromAllCountries1", null, 2131753508, ((TLRPC.TL_help_country) list.get(0)).default_name)));
                                            return;
                                        } else if (list.size() == 2) {
                                            b78Var.setSubtitle(b78Var.e(ki6.a0("BoostingFromAllCountries2", null, 2131753507, ((TLRPC.TL_help_country) list.get(0)).default_name, ((TLRPC.TL_help_country) list.get(1)).default_name)));
                                            return;
                                        } else {
                                            b78Var.setSubtitle(b78Var.e(ki6.a0("BoostingFromAllCountries3", null, 2131753506, ((TLRPC.TL_help_country) list.get(0)).default_name, ((TLRPC.TL_help_country) list.get(1)).default_name, ((TLRPC.TL_help_country) list.get(2)).default_name)));
                                            return;
                                        }
                                    } else {
                                        b78Var.setSubtitle(b78Var.e(ki6.G(list.size(), "BoostingFromCountriesCount", new Object[0])));
                                        return;
                                    }
                                case 12:
                                    dv3 dv3Var = (dv3) view;
                                    TLObject tLObject = sn0Var.m;
                                    int i5 = sn0Var.i;
                                    int i6 = sn0Var.j;
                                    long j2 = sn0Var.h;
                                    CharSequence charSequence = sn0Var.c;
                                    boolean z5 = sn0Var.g;
                                    boolean z6 = sn0Var.b;
                                    dv3Var.w = tLObject;
                                    og0 og0Var2 = dv3Var.d;
                                    if (i5 >= 12) {
                                        og0Var2.k(ki6.G(1, "Years", new Object[0]));
                                    } else {
                                        og0Var2.k(ki6.G(i5, "Months", new Object[0]));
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
                                    dv3Var.setSubtitle(sb.toString());
                                    yva yvaVar = dv3Var.s;
                                    mj0 h2 = mj0.h();
                                    if (i6 <= 0) {
                                        j2 = 0;
                                    }
                                    yvaVar.l(h2.e(j2, charSequence.toString()), false);
                                    dv3Var.setDivider(z5);
                                    dv3Var.f.a(z6, false);
                                    return;
                                case 13:
                                    apb apbVar = (apb) view;
                                    apbVar.setText(sn0Var.c);
                                    int i7 = sn0Var.i;
                                    jo joVar = apbVar.r;
                                    if (i7 > 0) {
                                        str = ki6.G(i7, "BoostingBoostsCountTitle", Integer.valueOf(i7));
                                    }
                                    joVar.a();
                                    joVar.c(str, true, true);
                                    return;
                                case 14:
                                    ((zo0) view).setGiveaway((TL_stories.PrepaidGiveaway) sn0Var.f);
                                    return;
                                case 15:
                                    vqb vqbVar = (vqb) view;
                                    CharSequence charSequence2 = sn0Var.c;
                                    boolean z7 = sn0Var.b;
                                    boolean z8 = sn0Var.g;
                                    vqbVar.L = sn0Var.l;
                                    vqbVar.f(charSequence2, z7, z8);
                                    return;
                                case 16:
                                    z64 z64Var = (z64) view;
                                    z64Var.setCount(sn0Var.i);
                                    z64Var.setAfterTextChangedListener(this.s);
                                    return;
                                case 17:
                                    z4b z4bVar = (z4b) view;
                                    TLObject tLObject2 = sn0Var.m;
                                    if (tLObject2 != null) {
                                        tL_starsGiveawayOption = (TL_stars.TL_starsGiveawayOption) tLObject2;
                                    }
                                    int i8 = sn0Var.i;
                                    long j3 = sn0Var.h;
                                    boolean z9 = sn0Var.b;
                                    TextView textView = z4bVar.f;
                                    jo joVar2 = z4bVar.e;
                                    if (z4bVar.r == tL_starsGiveawayOption) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    z4bVar.a.a(z9, z2);
                                    z4bVar.r = tL_starsGiveawayOption;
                                    if (z2) {
                                        joVar2.a();
                                    }
                                    jo joVar3 = z4bVar.d;
                                    if (tL_starsGiveawayOption == null) {
                                        joVar3.c(z4bVar.h, false, true);
                                        joVar2.c(z4bVar.n, z2, true);
                                        textView.setText("");
                                    } else {
                                        joVar3.c(ki6.H(' ', "GiveawayStars", (int) tL_starsGiveawayOption.stars), false, true);
                                        joVar2.c(ki6.H(',', "BoostingStarOptionPerUser", (int) j3), z2, true);
                                        textView.setText(mj0.h().e(tL_starsGiveawayOption.amount, tL_starsGiveawayOption.currency));
                                    }
                                    int i9 = i8 + 1;
                                    z4bVar.s = i9;
                                    if (!z2) {
                                        z4bVar.w.e(true, i9);
                                    }
                                    z4bVar.invalidate();
                                    return;
                                default:
                                    return;
                            }
                        }
                        pvb pvbVar = (pvb) view;
                        pvbVar.setText(sn0Var.c);
                        pvbVar.setBackground(sn0Var.g);
                        return;
                    }
                    ((yl5) view).setText(sn0Var.c);
                    return;
                }
                wwa wwaVar = (wwa) view;
                List list2 = sn0Var.k;
                int i10 = sn0Var.i;
                wwaVar.getClass();
                String[] strArr = new String[list2.size()];
                for (int i11 = 0; i11 < list2.size(); i11++) {
                    strArr[i11] = String.valueOf((Integer) list2.get(i11));
                }
                wwaVar.a.b(i10, null, strArr);
                wwaVar.setCallBack(this.h);
                return;
            }
            yo0 yo0Var = (yo0) view;
            byte b2 = sn0Var.l;
            int i12 = sn0Var.i;
            TLRPC.User user = (TLRPC.User) sn0Var.f;
            boolean z10 = sn0Var.b;
            mf0 mf0Var = yo0Var.c;
            cyb cybVar = yo0Var.a;
            og0 og0Var3 = yo0Var.d;
            yva yvaVar2 = yo0Var.e;
            ad0 ad0Var = yo0Var.b;
            if (yo0Var.s == b2) {
                z = true;
            } else {
                z = false;
            }
            yo0Var.s = b2;
            if (b2 == 0) {
                og0Var3.k(ki6.M0(2131753528, null));
                yo0Var.setSubtitle(ki6.M0(2131753154, null));
                izb.W(yvaVar2, gyb.l5, cybVar);
                ad0Var.f(16);
                ad0Var.h(-15292942, -15630089);
                yo0Var.setDivider(true);
                izb.Z(yo0Var, yo0Var.getContext(), 2131231236, gyb.V6);
            } else if (b2 == 1) {
                og0Var3.k(ki6.M0(2131753580, null));
                if (i12 == 1 && user != null) {
                    yo0Var.setSubtitle(yo0Var.e(o40.f(yvaVar2, wlc.r(user), false, null, 0)));
                } else if (i12 > 0) {
                    yo0Var.setSubtitle(yo0Var.e(ki6.G(i12, "Recipient", new Object[0])));
                } else {
                    yo0Var.setSubtitle(yo0Var.e(ki6.M0(2131753272, null)));
                }
                izb.W(yvaVar2, gyb.h5, cybVar);
                ad0Var.f(6);
                ad0Var.h(-3905294, -6923014);
                yo0Var.setDivider(false);
                izb.Z(yo0Var, yo0Var.getContext(), 2131231237, gyb.V6);
            } else if (b2 == 2) {
                og0Var3.k(ki6.M0(2131753319, null));
                if (i12 == 1 && user != null) {
                    yo0Var.setSubtitle(yo0Var.e(o40.f(yvaVar2, wlc.r(user), false, null, 0)));
                } else if (i12 > 0) {
                    yo0Var.setSubtitle(yo0Var.e(ki6.G(i12, "Recipient", new Object[0])));
                } else {
                    yo0Var.setSubtitle(yo0Var.e(ki6.M0(2131753154, null)));
                }
                izb.W(yvaVar2, gyb.h5, cybVar);
                ad0Var.f(25);
                ad0Var.h(-3905294, -6923014);
                yo0Var.setDivider(true);
                izb.Z(yo0Var, yo0Var.getContext(), 2131231236, gyb.V6);
            } else if (b2 == 3) {
                og0Var3.k(avb.b(ki6.M0(2131753244, null)));
                yo0Var.setSubtitle(ki6.M0(2131753154, null));
                izb.W(yvaVar2, gyb.l5, cybVar);
                ad0Var.f(26);
                ad0Var.h(-146917, -625593);
                yo0Var.setDivider(false);
                izb.Z(yo0Var, yo0Var.getContext(), 2131231237, gyb.V6);
            }
            yo0Var.f.a(z10, z);
            mf0Var.setImageDrawable(ad0Var);
            mf0Var.setRoundRadius(bm.M(20.0f));
            return;
        }
        xl5 xl5Var = (xl5) view;
        this.r = xl5Var;
        xl5Var.setBoostViaGifsText(this.w);
        this.r.setStars(sn0Var.g);
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        v8b v8bVar;
        boolean z;
        Context context = viewGroup.getContext();
        cyb cybVar = this.d;
        switch (i) {
            case 2:
                v8bVar = new yo0(context, cybVar);
                break;
            case 3:
                v8bVar = new View(context);
                break;
            case 4:
                int i2 = gyb.U6;
                View cmaVar = new cma(context, gyb.u0(i2, cybVar), 0);
                izb.h(i2, cybVar, cmaVar);
                v8bVar = cmaVar;
                break;
            case 5:
                v8bVar = new wwa(context, cybVar);
                break;
            case 6:
                View yl5Var = new yl5(context, gyb.F6, 21, 15, 3, false, false, this.d);
                izb.h(gyb.b5, cybVar, yl5Var);
                v8bVar = yl5Var;
                break;
            case 7:
                v8bVar = new pvb(context, cybVar);
                break;
            case 8:
                v8bVar = new ra(context, cybVar);
                break;
            case 9:
                v8bVar = new ha2(context, cybVar);
                break;
            case 10:
                v8bVar = new zb3(context, cybVar);
                break;
            case 11:
                qg0 qg0Var = new qg0(context, cybVar);
                qg0Var.c.setVisibility(8);
                v8bVar = qg0Var;
                break;
            case 12:
                v8bVar = new dv3(context, cybVar);
                break;
            case 13:
                View apbVar = new apb(context, cybVar);
                izb.h(gyb.b5, cybVar, apbVar);
                v8bVar = apbVar;
                break;
            case 14:
                v8bVar = new yo0(context, cybVar);
                break;
            case 15:
                evb evbVar = new evb(context, cybVar);
                evbVar.setHeight(50);
                v8bVar = evbVar;
                break;
            case 16:
                v8bVar = new z64(context, cybVar);
                break;
            case 17:
                v8bVar = new z4b(context, cybVar);
                break;
            case 18:
                v8b v8bVar2 = new v8b(context);
                String M0 = ki6.M0(2131747478, null);
                if (v8bVar2.c == -1) {
                    z = true;
                } else {
                    z = false;
                }
                v8bVar2.c = -1;
                jo joVar = v8bVar2.a;
                joVar.c(M0, z, true);
                int i3 = gyb.i6;
                gyb.t0(i3);
                izb.U(joVar, i3, null);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                ImageView imageView = v8bVar2.b;
                izb.s(imageView, i3, null, mode);
                if (z) {
                    imageView.animate().rotation(0.0f).setDuration(340L).setInterpolator(f73.h);
                } else {
                    imageView.setRotation(0.0f);
                }
                v8bVar2.d = false;
                v8bVar2.setWillNotDraw(true);
                v8bVar = v8bVar2;
                break;
            default:
                v8bVar = new xl5(context, cybVar);
                break;
        }
        return g37.h(v8bVar, v8bVar, -1, -2);
    }
}
