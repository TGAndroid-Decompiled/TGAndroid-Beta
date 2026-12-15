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
    public final yxb d;
    public dg9 f;
    public bp0 h;
    public bp0 n;
    public ul5 r;
    public bp0 s;
    public TLRPC.Chat w;
    public ArrayList e = new ArrayList();
    public final HashMap x = new HashMap();

    public tn0(yxb yxbVar) {
        this.d = yxbVar;
        ah2 ah2Var = new ah2(this, (byte) 5);
        zl7 a0 = zl7.a0(dlc.t0);
        a0.a.b(new d40(a0, ah2Var, (byte) 9));
    }

    @Override
    public final boolean D(eh9 eh9Var) {
        int i = eh9Var.f;
        if (i != 2 && i != 11 && i != 8 && i != 10 && i != 15 && i != 12 && i != 17 && i != 18) {
            return false;
        }
        return true;
    }

    public final int F(TLRPC.Chat chat) {
        Integer num;
        int i;
        TLRPC.ChatFull N0 = lj7.s1(dlc.t0).N0(chat.id);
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
    public final void t(eh9 eh9Var, int i) {
        boolean z;
        int i2;
        int i3;
        long j;
        boolean z2;
        int i4 = eh9Var.f;
        View view = eh9Var.a;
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
                                            TLRPC.Chat M0 = lj7.s1(dlc.t0).M0(Long.valueOf(inputPeer.chat_id));
                                            ha2Var.f(M0, sn0Var.i, sn0Var.g, F(M0));
                                        } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                                            TLRPC.Chat M02 = lj7.s1(dlc.t0).M0(Long.valueOf(inputPeer.channel_id));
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
                                    y68 y68Var = (y68) view;
                                    byte b = sn0Var.l;
                                    boolean z3 = sn0Var.b;
                                    boolean z4 = sn0Var.g;
                                    List list = (List) sn0Var.f;
                                    TLRPC.Chat chat2 = this.w;
                                    og0 og0Var = y68Var.d;
                                    y68Var.s = b;
                                    boolean V = bf2.V(chat2);
                                    if (b == 0) {
                                        if (V) {
                                            i3 = 2131753585;
                                        } else {
                                            i3 = 2131753586;
                                        }
                                        og0Var.k(hi6.a0(null, null, i3, new Object[0]));
                                    } else if (b == 1) {
                                        if (V) {
                                            i2 = 2131753323;
                                        } else {
                                            i2 = 2131753324;
                                        }
                                        og0Var.k(hi6.a0(null, null, i2, new Object[0]));
                                    }
                                    y68Var.f.a(z3, false);
                                    y68Var.setDivider(z4);
                                    ezb.W(y68Var.e, cyb.h5, y68Var.a);
                                    if (list.size() == 0) {
                                        y68Var.setSubtitle(y68Var.e(hi6.M0(2131753509, null)));
                                        return;
                                    } else if (list.size() <= 3) {
                                        if (list.size() == 1) {
                                            y68Var.setSubtitle(y68Var.e(hi6.a0("BoostingFromAllCountries1", null, 2131753508, ((TLRPC.TL_help_country) list.get(0)).default_name)));
                                            return;
                                        } else if (list.size() == 2) {
                                            y68Var.setSubtitle(y68Var.e(hi6.a0("BoostingFromAllCountries2", null, 2131753507, ((TLRPC.TL_help_country) list.get(0)).default_name, ((TLRPC.TL_help_country) list.get(1)).default_name)));
                                            return;
                                        } else {
                                            y68Var.setSubtitle(y68Var.e(hi6.a0("BoostingFromAllCountries3", null, 2131753506, ((TLRPC.TL_help_country) list.get(0)).default_name, ((TLRPC.TL_help_country) list.get(1)).default_name, ((TLRPC.TL_help_country) list.get(2)).default_name)));
                                            return;
                                        }
                                    } else {
                                        y68Var.setSubtitle(y68Var.e(hi6.G(list.size(), "BoostingFromCountriesCount", new Object[0])));
                                        return;
                                    }
                                case 12:
                                    cv3 cv3Var = (cv3) view;
                                    TLObject tLObject = sn0Var.m;
                                    int i5 = sn0Var.i;
                                    int i6 = sn0Var.j;
                                    long j2 = sn0Var.h;
                                    CharSequence charSequence = sn0Var.c;
                                    boolean z5 = sn0Var.g;
                                    boolean z6 = sn0Var.b;
                                    cv3Var.w = tLObject;
                                    og0 og0Var2 = cv3Var.d;
                                    if (i5 >= 12) {
                                        og0Var2.k(hi6.G(1, "Years", new Object[0]));
                                    } else {
                                        og0Var2.k(hi6.G(i5, "Months", new Object[0]));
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
                                    cv3Var.setSubtitle(sb.toString());
                                    vva vvaVar = cv3Var.s;
                                    mj0 h2 = mj0.h();
                                    if (i6 <= 0) {
                                        j2 = 0;
                                    }
                                    vvaVar.l(h2.e(j2, charSequence.toString()), false);
                                    cv3Var.setDivider(z5);
                                    cv3Var.f.a(z6, false);
                                    return;
                                case 13:
                                    vob vobVar = (vob) view;
                                    vobVar.setText(sn0Var.c);
                                    int i7 = sn0Var.i;
                                    jo joVar = vobVar.r;
                                    if (i7 > 0) {
                                        str = hi6.G(i7, "BoostingBoostsCountTitle", Integer.valueOf(i7));
                                    }
                                    joVar.a();
                                    joVar.c(str, true, true);
                                    return;
                                case 14:
                                    ((zo0) view).setGiveaway((TL_stories.PrepaidGiveaway) sn0Var.f);
                                    return;
                                case 15:
                                    pqb pqbVar = (pqb) view;
                                    CharSequence charSequence2 = sn0Var.c;
                                    boolean z7 = sn0Var.b;
                                    boolean z8 = sn0Var.g;
                                    pqbVar.L = sn0Var.l;
                                    pqbVar.f(charSequence2, z7, z8);
                                    return;
                                case 16:
                                    y64 y64Var = (y64) view;
                                    y64Var.setCount(sn0Var.i);
                                    y64Var.setAfterTextChangedListener(this.s);
                                    return;
                                case 17:
                                    w4b w4bVar = (w4b) view;
                                    TLObject tLObject2 = sn0Var.m;
                                    if (tLObject2 != null) {
                                        tL_starsGiveawayOption = (TL_stars.TL_starsGiveawayOption) tLObject2;
                                    }
                                    int i8 = sn0Var.i;
                                    long j3 = sn0Var.h;
                                    boolean z9 = sn0Var.b;
                                    TextView textView = w4bVar.f;
                                    jo joVar2 = w4bVar.e;
                                    if (w4bVar.r == tL_starsGiveawayOption) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    w4bVar.a.a(z9, z2);
                                    w4bVar.r = tL_starsGiveawayOption;
                                    if (z2) {
                                        joVar2.a();
                                    }
                                    jo joVar3 = w4bVar.d;
                                    if (tL_starsGiveawayOption == null) {
                                        joVar3.c(w4bVar.h, false, true);
                                        joVar2.c(w4bVar.n, z2, true);
                                        textView.setText("");
                                    } else {
                                        joVar3.c(hi6.H(' ', "GiveawayStars", (int) tL_starsGiveawayOption.stars), false, true);
                                        joVar2.c(hi6.H(',', "BoostingStarOptionPerUser", (int) j3), z2, true);
                                        textView.setText(mj0.h().e(tL_starsGiveawayOption.amount, tL_starsGiveawayOption.currency));
                                    }
                                    int i9 = i8 + 1;
                                    w4bVar.s = i9;
                                    if (!z2) {
                                        w4bVar.w.e(true, i9);
                                    }
                                    w4bVar.invalidate();
                                    return;
                                default:
                                    return;
                            }
                        }
                        lvb lvbVar = (lvb) view;
                        lvbVar.setText(sn0Var.c);
                        lvbVar.setBackground(sn0Var.g);
                        return;
                    }
                    ((vl5) view).setText(sn0Var.c);
                    return;
                }
                twa twaVar = (twa) view;
                List list2 = sn0Var.k;
                int i10 = sn0Var.i;
                twaVar.getClass();
                String[] strArr = new String[list2.size()];
                for (int i11 = 0; i11 < list2.size(); i11++) {
                    strArr[i11] = String.valueOf((Integer) list2.get(i11));
                }
                twaVar.a.b(i10, null, strArr);
                twaVar.setCallBack(this.h);
                return;
            }
            yo0 yo0Var = (yo0) view;
            byte b2 = sn0Var.l;
            int i12 = sn0Var.i;
            TLRPC.User user = (TLRPC.User) sn0Var.f;
            boolean z10 = sn0Var.b;
            mf0 mf0Var = yo0Var.c;
            yxb yxbVar = yo0Var.a;
            og0 og0Var3 = yo0Var.d;
            vva vvaVar2 = yo0Var.e;
            ad0 ad0Var = yo0Var.b;
            if (yo0Var.s == b2) {
                z = true;
            } else {
                z = false;
            }
            yo0Var.s = b2;
            if (b2 == 0) {
                og0Var3.k(hi6.M0(2131753528, null));
                yo0Var.setSubtitle(hi6.M0(2131753154, null));
                ezb.W(vvaVar2, cyb.l5, yxbVar);
                ad0Var.f(16);
                ad0Var.h(-15292942, -15630089);
                yo0Var.setDivider(true);
                ezb.Z(yo0Var, yo0Var.getContext(), 2131231236, cyb.V6);
            } else if (b2 == 1) {
                og0Var3.k(hi6.M0(2131753580, null));
                if (i12 == 1 && user != null) {
                    yo0Var.setSubtitle(yo0Var.e(o40.f(vvaVar2, rlc.r(user), false, null, 0)));
                } else if (i12 > 0) {
                    yo0Var.setSubtitle(yo0Var.e(hi6.G(i12, "Recipient", new Object[0])));
                } else {
                    yo0Var.setSubtitle(yo0Var.e(hi6.M0(2131753272, null)));
                }
                ezb.W(vvaVar2, cyb.h5, yxbVar);
                ad0Var.f(6);
                ad0Var.h(-3905294, -6923014);
                yo0Var.setDivider(false);
                ezb.Z(yo0Var, yo0Var.getContext(), 2131231237, cyb.V6);
            } else if (b2 == 2) {
                og0Var3.k(hi6.M0(2131753319, null));
                if (i12 == 1 && user != null) {
                    yo0Var.setSubtitle(yo0Var.e(o40.f(vvaVar2, rlc.r(user), false, null, 0)));
                } else if (i12 > 0) {
                    yo0Var.setSubtitle(yo0Var.e(hi6.G(i12, "Recipient", new Object[0])));
                } else {
                    yo0Var.setSubtitle(yo0Var.e(hi6.M0(2131753154, null)));
                }
                ezb.W(vvaVar2, cyb.h5, yxbVar);
                ad0Var.f(25);
                ad0Var.h(-3905294, -6923014);
                yo0Var.setDivider(true);
                ezb.Z(yo0Var, yo0Var.getContext(), 2131231236, cyb.V6);
            } else if (b2 == 3) {
                og0Var3.k(wub.b(hi6.M0(2131753244, null)));
                yo0Var.setSubtitle(hi6.M0(2131753154, null));
                ezb.W(vvaVar2, cyb.l5, yxbVar);
                ad0Var.f(26);
                ad0Var.h(-146917, -625593);
                yo0Var.setDivider(false);
                ezb.Z(yo0Var, yo0Var.getContext(), 2131231237, cyb.V6);
            }
            yo0Var.f.a(z10, z);
            mf0Var.setImageDrawable(ad0Var);
            mf0Var.setRoundRadius(bm.M(20.0f));
            return;
        }
        ul5 ul5Var = (ul5) view;
        this.r = ul5Var;
        ul5Var.setBoostViaGifsText(this.w);
        this.r.setStars(sn0Var.g);
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        r8b r8bVar;
        boolean z;
        Context context = viewGroup.getContext();
        yxb yxbVar = this.d;
        switch (i) {
            case 2:
                r8bVar = new yo0(context, yxbVar);
                break;
            case 3:
                r8bVar = new View(context);
                break;
            case 4:
                int i2 = cyb.U6;
                View zlaVar = new zla(context, cyb.u0(i2, yxbVar), 0);
                ezb.h(i2, yxbVar, zlaVar);
                r8bVar = zlaVar;
                break;
            case 5:
                r8bVar = new twa(context, yxbVar);
                break;
            case 6:
                View vl5Var = new vl5(context, cyb.F6, 21, 15, 3, false, false, this.d);
                ezb.h(cyb.b5, yxbVar, vl5Var);
                r8bVar = vl5Var;
                break;
            case 7:
                r8bVar = new lvb(context, yxbVar);
                break;
            case 8:
                r8bVar = new ra(context, yxbVar);
                break;
            case 9:
                r8bVar = new ha2(context, yxbVar);
                break;
            case 10:
                r8bVar = new zb3(context, yxbVar);
                break;
            case 11:
                qg0 qg0Var = new qg0(context, yxbVar);
                qg0Var.c.setVisibility(8);
                r8bVar = qg0Var;
                break;
            case 12:
                r8bVar = new cv3(context, yxbVar);
                break;
            case 13:
                View vobVar = new vob(context, yxbVar);
                ezb.h(cyb.b5, yxbVar, vobVar);
                r8bVar = vobVar;
                break;
            case 14:
                r8bVar = new yo0(context, yxbVar);
                break;
            case 15:
                avb avbVar = new avb(context, yxbVar);
                avbVar.setHeight(50);
                r8bVar = avbVar;
                break;
            case 16:
                r8bVar = new y64(context, yxbVar);
                break;
            case 17:
                r8bVar = new w4b(context, yxbVar);
                break;
            case 18:
                r8b r8bVar2 = new r8b(context);
                String M0 = hi6.M0(2131747478, null);
                if (r8bVar2.c == -1) {
                    z = true;
                } else {
                    z = false;
                }
                r8bVar2.c = -1;
                jo joVar = r8bVar2.a;
                joVar.c(M0, z, true);
                int i3 = cyb.i6;
                cyb.t0(i3);
                ezb.U(joVar, i3, null);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                ImageView imageView = r8bVar2.b;
                ezb.s(imageView, i3, null, mode);
                if (z) {
                    imageView.animate().rotation(0.0f).setDuration(340L).setInterpolator(f73.h);
                } else {
                    imageView.setRotation(0.0f);
                }
                r8bVar2.d = false;
                r8bVar2.setWillNotDraw(true);
                r8bVar = r8bVar2;
                break;
            default:
                r8bVar = new ul5(context, yxbVar);
                break;
        }
        return d37.h(r8bVar, r8bVar, -1, -2);
    }
}
