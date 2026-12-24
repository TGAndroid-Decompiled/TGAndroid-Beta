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
public final class rn0 extends oa {
    public final k0c d;
    public bi9 f;
    public zo0 h;
    public zo0 n;
    public im5 r;
    public zo0 s;
    public TLRPC.Chat w;
    public ArrayList e = new ArrayList();
    public final HashMap x = new HashMap();

    public rn0(k0c k0cVar) {
        this.d = k0cVar;
        ah2 ah2Var = new ah2(this, (byte) 5);
        en7 a0 = en7.a0(znc.t0);
        a0.a.b(new d40(a0, ah2Var, (byte) 9));
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        int i = cj9Var.f;
        if (i != 2 && i != 11 && i != 8 && i != 10 && i != 15 && i != 12 && i != 17 && i != 18) {
            return false;
        }
        return true;
    }

    public final int F(TLRPC.Chat chat) {
        Integer num;
        int i;
        TLRPC.ChatFull N0 = pk7.u1(znc.t0).N0(chat.id);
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
            if (((qn0) this.e.get(i)).a == 7) {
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
        return ((qn0) this.e.get(i)).a;
    }

    @Override
    public final void t(cj9 cj9Var, int i) {
        boolean z;
        int i2;
        int i3;
        long j;
        boolean z2;
        int i4 = cj9Var.f;
        View view = cj9Var.a;
        qn0 qn0Var = (qn0) this.e.get(i);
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
                                    TLRPC.InputPeer inputPeer = qn0Var.d;
                                    if (inputPeer != null) {
                                        if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                                            TLRPC.Chat M0 = pk7.u1(znc.t0).M0(Long.valueOf(inputPeer.chat_id));
                                            ga2Var.f(M0, qn0Var.i, qn0Var.g, F(M0));
                                        } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                                            TLRPC.Chat M02 = pk7.u1(znc.t0).M0(Long.valueOf(inputPeer.channel_id));
                                            ga2Var.f(M02, qn0Var.i, qn0Var.g, F(M02));
                                        }
                                    } else {
                                        TLRPC.Chat chat = qn0Var.e;
                                        ga2Var.f(chat, qn0Var.i, qn0Var.g, F(chat));
                                    }
                                    ga2Var.setChatDeleteListener(this.n);
                                    return;
                                case 10:
                                    ((ub3) view).setDate(qn0Var.h);
                                    return;
                                case 11:
                                    s88 s88Var = (s88) view;
                                    byte b = qn0Var.l;
                                    boolean z3 = qn0Var.b;
                                    boolean z4 = qn0Var.g;
                                    List list = (List) qn0Var.f;
                                    TLRPC.Chat chat2 = this.w;
                                    og0 og0Var = s88Var.d;
                                    s88Var.s = b;
                                    boolean V = bf2.V(chat2);
                                    if (b == 0) {
                                        if (V) {
                                            i3 = 2131753585;
                                        } else {
                                            i3 = 2131753586;
                                        }
                                        og0Var.k(wi6.a0(null, null, i3, new Object[0]));
                                    } else if (b == 1) {
                                        if (V) {
                                            i2 = 2131753323;
                                        } else {
                                            i2 = 2131753324;
                                        }
                                        og0Var.k(wi6.a0(null, null, i2, new Object[0]));
                                    }
                                    s88Var.f.a(z3, false);
                                    s88Var.setDivider(z4);
                                    r1c.W(s88Var.e, p0c.h5, s88Var.a);
                                    if (list.size() == 0) {
                                        s88Var.setSubtitle(s88Var.e(wi6.M0(2131753509, null)));
                                        return;
                                    } else if (list.size() <= 3) {
                                        if (list.size() == 1) {
                                            s88Var.setSubtitle(s88Var.e(wi6.a0("BoostingFromAllCountries1", null, 2131753508, ((TLRPC.TL_help_country) list.get(0)).default_name)));
                                            return;
                                        } else if (list.size() == 2) {
                                            s88Var.setSubtitle(s88Var.e(wi6.a0("BoostingFromAllCountries2", null, 2131753507, ((TLRPC.TL_help_country) list.get(0)).default_name, ((TLRPC.TL_help_country) list.get(1)).default_name)));
                                            return;
                                        } else {
                                            s88Var.setSubtitle(s88Var.e(wi6.a0("BoostingFromAllCountries3", null, 2131753506, ((TLRPC.TL_help_country) list.get(0)).default_name, ((TLRPC.TL_help_country) list.get(1)).default_name, ((TLRPC.TL_help_country) list.get(2)).default_name)));
                                            return;
                                        }
                                    } else {
                                        s88Var.setSubtitle(s88Var.e(wi6.G(list.size(), "BoostingFromCountriesCount", new Object[0])));
                                        return;
                                    }
                                case 12:
                                    ev3 ev3Var = (ev3) view;
                                    TLObject tLObject = qn0Var.m;
                                    int i5 = qn0Var.i;
                                    int i6 = qn0Var.j;
                                    long j2 = qn0Var.h;
                                    CharSequence charSequence = qn0Var.c;
                                    boolean z5 = qn0Var.g;
                                    boolean z6 = qn0Var.b;
                                    ev3Var.w = tLObject;
                                    og0 og0Var2 = ev3Var.d;
                                    if (i5 >= 12) {
                                        og0Var2.k(wi6.G(1, "Years", new Object[0]));
                                    } else {
                                        og0Var2.k(wi6.G(i5, "Months", new Object[0]));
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
                                    ev3Var.setSubtitle(sb.toString());
                                    xxa xxaVar = ev3Var.s;
                                    mj0 h2 = mj0.h();
                                    if (i6 <= 0) {
                                        j2 = 0;
                                    }
                                    xxaVar.l(h2.e(j2, charSequence.toString()), false);
                                    ev3Var.setDivider(z5);
                                    ev3Var.f.a(z6, false);
                                    return;
                                case 13:
                                    hrb hrbVar = (hrb) view;
                                    hrbVar.setText(qn0Var.c);
                                    int i7 = qn0Var.i;
                                    jo joVar = hrbVar.r;
                                    if (i7 > 0) {
                                        str = wi6.G(i7, "BoostingBoostsCountTitle", Integer.valueOf(i7));
                                    }
                                    joVar.a();
                                    joVar.c(str, true, true);
                                    return;
                                case 14:
                                    ((xo0) view).setGiveaway((TL_stories.PrepaidGiveaway) qn0Var.f);
                                    return;
                                case 15:
                                    btb btbVar = (btb) view;
                                    CharSequence charSequence2 = qn0Var.c;
                                    boolean z7 = qn0Var.b;
                                    boolean z8 = qn0Var.g;
                                    btbVar.L = qn0Var.l;
                                    btbVar.f(charSequence2, z7, z8);
                                    return;
                                case 16:
                                    w64 w64Var = (w64) view;
                                    w64Var.setCount(qn0Var.i);
                                    w64Var.setAfterTextChangedListener(this.s);
                                    return;
                                case 17:
                                    s6b s6bVar = (s6b) view;
                                    TLObject tLObject2 = qn0Var.m;
                                    if (tLObject2 != null) {
                                        tL_starsGiveawayOption = (TL_stars.TL_starsGiveawayOption) tLObject2;
                                    }
                                    int i8 = qn0Var.i;
                                    long j3 = qn0Var.h;
                                    boolean z9 = qn0Var.b;
                                    TextView textView = s6bVar.f;
                                    jo joVar2 = s6bVar.e;
                                    if (s6bVar.r == tL_starsGiveawayOption) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    s6bVar.a.a(z9, z2);
                                    s6bVar.r = tL_starsGiveawayOption;
                                    if (z2) {
                                        joVar2.a();
                                    }
                                    jo joVar3 = s6bVar.d;
                                    if (tL_starsGiveawayOption == null) {
                                        joVar3.c(s6bVar.h, false, true);
                                        joVar2.c(s6bVar.n, z2, true);
                                        textView.setText("");
                                    } else {
                                        joVar3.c(wi6.H(' ', "GiveawayStars", (int) tL_starsGiveawayOption.stars), false, true);
                                        joVar2.c(wi6.H(',', "BoostingStarOptionPerUser", (int) j3), z2, true);
                                        textView.setText(mj0.h().e(tL_starsGiveawayOption.amount, tL_starsGiveawayOption.currency));
                                    }
                                    int i9 = i8 + 1;
                                    s6bVar.s = i9;
                                    if (!z2) {
                                        s6bVar.w.f(true, i9);
                                    }
                                    s6bVar.invalidate();
                                    return;
                                default:
                                    return;
                            }
                        }
                        vxb vxbVar = (vxb) view;
                        vxbVar.setText(qn0Var.c);
                        vxbVar.setBackground(qn0Var.g);
                        return;
                    }
                    ((jm5) view).setText(qn0Var.c);
                    return;
                }
                vya vyaVar = (vya) view;
                List list2 = qn0Var.k;
                int i10 = qn0Var.i;
                vyaVar.getClass();
                String[] strArr = new String[list2.size()];
                for (int i11 = 0; i11 < list2.size(); i11++) {
                    strArr[i11] = String.valueOf((Integer) list2.get(i11));
                }
                vyaVar.a.b(i10, null, strArr);
                vyaVar.setCallBack(this.h);
                return;
            }
            wo0 wo0Var = (wo0) view;
            byte b2 = qn0Var.l;
            int i12 = qn0Var.i;
            TLRPC.User user = (TLRPC.User) qn0Var.f;
            boolean z10 = qn0Var.b;
            mf0 mf0Var = wo0Var.c;
            k0c k0cVar = wo0Var.a;
            og0 og0Var3 = wo0Var.d;
            xxa xxaVar2 = wo0Var.e;
            ad0 ad0Var = wo0Var.b;
            if (wo0Var.s == b2) {
                z = true;
            } else {
                z = false;
            }
            wo0Var.s = b2;
            if (b2 == 0) {
                og0Var3.k(wi6.M0(2131753528, null));
                wo0Var.setSubtitle(wi6.M0(2131753154, null));
                r1c.W(xxaVar2, p0c.l5, k0cVar);
                ad0Var.f(16);
                ad0Var.h(-15292942, -15630089);
                wo0Var.setDivider(true);
                r1c.Z(wo0Var, wo0Var.getContext(), 2131231238, p0c.V6);
            } else if (b2 == 1) {
                og0Var3.k(wi6.M0(2131753580, null));
                if (i12 == 1 && user != null) {
                    wo0Var.setSubtitle(wo0Var.e(o40.f(xxaVar2, moc.r(user), false, null, 0)));
                } else if (i12 > 0) {
                    wo0Var.setSubtitle(wo0Var.e(wi6.G(i12, "Recipient", new Object[0])));
                } else {
                    wo0Var.setSubtitle(wo0Var.e(wi6.M0(2131753272, null)));
                }
                r1c.W(xxaVar2, p0c.h5, k0cVar);
                ad0Var.f(6);
                ad0Var.h(-3905294, -6923014);
                wo0Var.setDivider(false);
                r1c.Z(wo0Var, wo0Var.getContext(), 2131231239, p0c.V6);
            } else if (b2 == 2) {
                og0Var3.k(wi6.M0(2131753319, null));
                if (i12 == 1 && user != null) {
                    wo0Var.setSubtitle(wo0Var.e(o40.f(xxaVar2, moc.r(user), false, null, 0)));
                } else if (i12 > 0) {
                    wo0Var.setSubtitle(wo0Var.e(wi6.G(i12, "Recipient", new Object[0])));
                } else {
                    wo0Var.setSubtitle(wo0Var.e(wi6.M0(2131753154, null)));
                }
                r1c.W(xxaVar2, p0c.h5, k0cVar);
                ad0Var.f(25);
                ad0Var.h(-3905294, -6923014);
                wo0Var.setDivider(true);
                r1c.Z(wo0Var, wo0Var.getContext(), 2131231238, p0c.V6);
            } else if (b2 == 3) {
                og0Var3.k(gxb.b(wi6.M0(2131753244, null)));
                wo0Var.setSubtitle(wi6.M0(2131753154, null));
                r1c.W(xxaVar2, p0c.l5, k0cVar);
                ad0Var.f(26);
                ad0Var.h(-146917, -625593);
                wo0Var.setDivider(false);
                r1c.Z(wo0Var, wo0Var.getContext(), 2131231239, p0c.V6);
            }
            wo0Var.f.a(z10, z);
            mf0Var.setImageDrawable(ad0Var);
            mf0Var.setRoundRadius(bm.M(20.0f));
            return;
        }
        im5 im5Var = (im5) view;
        this.r = im5Var;
        im5Var.setBoostViaGifsText(this.w);
        this.r.setStars(qn0Var.g);
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        oab oabVar;
        boolean z;
        Context context = viewGroup.getContext();
        k0c k0cVar = this.d;
        switch (i) {
            case 2:
                oabVar = new wo0(context, k0cVar);
                break;
            case 3:
                oabVar = new View(context);
                break;
            case 4:
                int i2 = p0c.U6;
                View aoaVar = new aoa(context, p0c.u0(i2, k0cVar), 0);
                r1c.h(i2, k0cVar, aoaVar);
                oabVar = aoaVar;
                break;
            case 5:
                oabVar = new vya(context, k0cVar);
                break;
            case 6:
                View jm5Var = new jm5(context, p0c.F6, 21, 15, 3, false, false, this.d);
                r1c.h(p0c.b5, k0cVar, jm5Var);
                oabVar = jm5Var;
                break;
            case 7:
                oabVar = new vxb(context, k0cVar);
                break;
            case 8:
                oabVar = new ra(context, k0cVar);
                break;
            case 9:
                oabVar = new ga2(context, k0cVar);
                break;
            case 10:
                oabVar = new ub3(context, k0cVar);
                break;
            case 11:
                qg0 qg0Var = new qg0(context, k0cVar);
                qg0Var.c.setVisibility(8);
                oabVar = qg0Var;
                break;
            case 12:
                oabVar = new ev3(context, k0cVar);
                break;
            case 13:
                View hrbVar = new hrb(context, k0cVar);
                r1c.h(p0c.b5, k0cVar, hrbVar);
                oabVar = hrbVar;
                break;
            case 14:
                oabVar = new wo0(context, k0cVar);
                break;
            case 15:
                kxb kxbVar = new kxb(context, k0cVar);
                kxbVar.setHeight(50);
                oabVar = kxbVar;
                break;
            case 16:
                oabVar = new w64(context, k0cVar);
                break;
            case 17:
                oabVar = new s6b(context, k0cVar);
                break;
            case 18:
                oab oabVar2 = new oab(context);
                String M0 = wi6.M0(2131747429, null);
                if (oabVar2.c == -1) {
                    z = true;
                } else {
                    z = false;
                }
                oabVar2.c = -1;
                jo joVar = oabVar2.a;
                joVar.c(M0, z, true);
                int i3 = p0c.i6;
                p0c.t0(i3);
                r1c.U(joVar, i3, null);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                ImageView imageView = oabVar2.b;
                r1c.s(imageView, i3, null, mode);
                if (z) {
                    imageView.animate().rotation(0.0f).setDuration(340L).setInterpolator(a73.h);
                } else {
                    imageView.setRotation(0.0f);
                }
                oabVar2.d = false;
                oabVar2.setWillNotDraw(true);
                oabVar = oabVar2;
                break;
            default:
                oabVar = new im5(context, k0cVar);
                break;
        }
        return j47.h(oabVar, oabVar, -1, -2);
    }
}
