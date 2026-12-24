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
public final class kp0 extends oa {
    public final h8c d;
    public uo9 f;
    public rq0 h;
    public rq0 n;
    public wr5 r;
    public rq0 s;
    public TLRPC.Chat w;
    public ArrayList e = new ArrayList();
    public final HashMap x = new HashMap();

    public kp0(h8c h8cVar) {
        this.d = h8cVar;
        hj2 hj2Var = new hj2(this, (byte) 4);
        et7 a0 = et7.a0(hwc.w0);
        a0.a.b(new a30(a0, hj2Var, (byte) 11));
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        int i = vp9Var.f;
        if (i != 2 && i != 11 && i != 8 && i != 10 && i != 15 && i != 12 && i != 17 && i != 18) {
            return false;
        }
        return true;
    }

    public final int F(TLRPC.Chat chat) {
        Integer num;
        int i;
        TLRPC.ChatFull O0 = pq7.v1(hwc.w0).O0(chat.id);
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
            if (((jp0) this.e.get(i)).a == 7) {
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
        return ((jp0) this.e.get(i)).a;
    }

    @Override
    public final void t(vp9 vp9Var, int i) {
        boolean z;
        int i2;
        int i3;
        long j;
        boolean z2;
        int i4 = vp9Var.f;
        View view = vp9Var.a;
        jp0 jp0Var = (jp0) this.e.get(i);
        if (i4 != 0) {
            TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption = null;
            if (i4 != 2) {
                if (i4 != 5) {
                    if (i4 != 6) {
                        if (i4 != 7) {
                            String str = "";
                            switch (i4) {
                                case 9:
                                    lc2 lc2Var = (lc2) view;
                                    TLRPC.InputPeer inputPeer = jp0Var.d;
                                    if (inputPeer != null) {
                                        if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                                            TLRPC.Chat N0 = pq7.v1(hwc.w0).N0(Long.valueOf(inputPeer.chat_id));
                                            lc2Var.f(N0, jp0Var.i, jp0Var.g, F(N0));
                                        } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                                            TLRPC.Chat N02 = pq7.v1(hwc.w0).N0(Long.valueOf(inputPeer.channel_id));
                                            lc2Var.f(N02, jp0Var.i, jp0Var.g, F(N02));
                                        }
                                    } else {
                                        TLRPC.Chat chat = jp0Var.e;
                                        lc2Var.f(chat, jp0Var.i, jp0Var.g, F(chat));
                                    }
                                    lc2Var.setChatDeleteListener(this.n);
                                    return;
                                case 10:
                                    ((je3) view).setDate(jp0Var.h);
                                    return;
                                case 11:
                                    ef8 ef8Var = (ef8) view;
                                    byte b = jp0Var.l;
                                    boolean z3 = jp0Var.b;
                                    boolean z4 = jp0Var.g;
                                    List list = (List) jp0Var.f;
                                    TLRPC.Chat chat2 = this.w;
                                    ai0 ai0Var = ef8Var.d;
                                    ef8Var.s = b;
                                    boolean V = hh2.V(chat2);
                                    if (b == 0) {
                                        if (V) {
                                            i3 = 2131753553;
                                        } else {
                                            i3 = 2131753554;
                                        }
                                        ai0Var.k(xo6.a0(null, null, i3, new Object[0]));
                                    } else if (b == 1) {
                                        if (V) {
                                            i2 = 2131753291;
                                        } else {
                                            i2 = 2131753292;
                                        }
                                        ai0Var.k(xo6.a0(null, null, i2, new Object[0]));
                                    }
                                    ef8Var.f.a(z3, false);
                                    ef8Var.setDivider(z4);
                                    n9c.W(ef8Var.e, l8c.h5, ef8Var.a);
                                    if (list.size() == 0) {
                                        ef8Var.setSubtitle(ef8Var.e(xo6.M0(2131753477, null)));
                                        return;
                                    } else if (list.size() <= 3) {
                                        if (list.size() == 1) {
                                            ef8Var.setSubtitle(ef8Var.e(xo6.a0("BoostingFromAllCountries1", null, 2131753476, ((TLRPC.TL_help_country) list.get(0)).default_name)));
                                            return;
                                        } else if (list.size() == 2) {
                                            ef8Var.setSubtitle(ef8Var.e(xo6.a0("BoostingFromAllCountries2", null, 2131753475, ((TLRPC.TL_help_country) list.get(0)).default_name, ((TLRPC.TL_help_country) list.get(1)).default_name)));
                                            return;
                                        } else {
                                            ef8Var.setSubtitle(ef8Var.e(xo6.a0("BoostingFromAllCountries3", null, 2131753474, ((TLRPC.TL_help_country) list.get(0)).default_name, ((TLRPC.TL_help_country) list.get(1)).default_name, ((TLRPC.TL_help_country) list.get(2)).default_name)));
                                            return;
                                        }
                                    } else {
                                        ef8Var.setSubtitle(ef8Var.e(xo6.G(list.size(), "BoostingFromCountriesCount", new Object[0])));
                                        return;
                                    }
                                case 12:
                                    yy3 yy3Var = (yy3) view;
                                    TLObject tLObject = jp0Var.m;
                                    int i5 = jp0Var.i;
                                    int i6 = jp0Var.j;
                                    long j2 = jp0Var.h;
                                    CharSequence charSequence = jp0Var.c;
                                    boolean z5 = jp0Var.g;
                                    boolean z6 = jp0Var.b;
                                    yy3Var.w = tLObject;
                                    ai0 ai0Var2 = yy3Var.d;
                                    if (i5 >= 12) {
                                        ai0Var2.k(xo6.G(1, "Years", new Object[0]));
                                    } else {
                                        ai0Var2.k(xo6.G(i5, "Months", new Object[0]));
                                    }
                                    StringBuilder sb = new StringBuilder();
                                    yk0 h = yk0.h();
                                    if (i6 > 0) {
                                        j = j2 / i6;
                                    } else {
                                        j = j2;
                                    }
                                    sb.append(h.e(j, charSequence.toString()));
                                    sb.append(" x ");
                                    sb.append(i6);
                                    yy3Var.setSubtitle(sb.toString());
                                    p5b p5bVar = yy3Var.s;
                                    yk0 h2 = yk0.h();
                                    if (i6 <= 0) {
                                        j2 = 0;
                                    }
                                    p5bVar.l(h2.e(j2, charSequence.toString()), false);
                                    yy3Var.setDivider(z5);
                                    yy3Var.f.a(z6, false);
                                    return;
                                case 13:
                                    czb czbVar = (czb) view;
                                    czbVar.setText(jp0Var.c);
                                    int i7 = jp0Var.i;
                                    kp kpVar = czbVar.r;
                                    if (i7 > 0) {
                                        str = xo6.G(i7, "BoostingBoostsCountTitle", Integer.valueOf(i7));
                                    }
                                    kpVar.a();
                                    kpVar.c(str, true, true);
                                    return;
                                case 14:
                                    ((pq0) view).setGiveaway((TL_stories.PrepaidGiveaway) jp0Var.f);
                                    return;
                                case 15:
                                    y0c y0cVar = (y0c) view;
                                    CharSequence charSequence2 = jp0Var.c;
                                    boolean z7 = jp0Var.b;
                                    boolean z8 = jp0Var.g;
                                    y0cVar.O = jp0Var.l;
                                    y0cVar.f(charSequence2, z7, z8);
                                    return;
                                case 16:
                                    ab4 ab4Var = (ab4) view;
                                    ab4Var.setCount(jp0Var.i);
                                    ab4Var.setAfterTextChangedListener(this.s);
                                    return;
                                case 17:
                                    qeb qebVar = (qeb) view;
                                    TLObject tLObject2 = jp0Var.m;
                                    if (tLObject2 != null) {
                                        tL_starsGiveawayOption = (TL_stars.TL_starsGiveawayOption) tLObject2;
                                    }
                                    int i8 = jp0Var.i;
                                    long j3 = jp0Var.h;
                                    boolean z9 = jp0Var.b;
                                    TextView textView = qebVar.f;
                                    kp kpVar2 = qebVar.e;
                                    if (qebVar.r == tL_starsGiveawayOption) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    qebVar.a.a(z9, z2);
                                    qebVar.r = tL_starsGiveawayOption;
                                    if (z2) {
                                        kpVar2.a();
                                    }
                                    kp kpVar3 = qebVar.d;
                                    if (tL_starsGiveawayOption == null) {
                                        kpVar3.c(qebVar.h, false, true);
                                        kpVar2.c(qebVar.n, z2, true);
                                        textView.setText("");
                                    } else {
                                        kpVar3.c(xo6.H(' ', "GiveawayStars", (int) tL_starsGiveawayOption.stars), false, true);
                                        kpVar2.c(xo6.H(',', "BoostingStarOptionPerUser", (int) j3), z2, true);
                                        textView.setText(yk0.h().e(tL_starsGiveawayOption.amount, tL_starsGiveawayOption.currency));
                                    }
                                    int i9 = i8 + 1;
                                    qebVar.s = i9;
                                    if (!z2) {
                                        qebVar.w.f(true, i9);
                                    }
                                    qebVar.invalidate();
                                    return;
                                default:
                                    return;
                            }
                        }
                        r5c r5cVar = (r5c) view;
                        r5cVar.setText(jp0Var.c);
                        r5cVar.setBackground(jp0Var.g);
                        return;
                    }
                    ((xr5) view).setText(jp0Var.c);
                    return;
                }
                p6b p6bVar = (p6b) view;
                List list2 = jp0Var.k;
                int i10 = jp0Var.i;
                p6bVar.getClass();
                String[] strArr = new String[list2.size()];
                for (int i11 = 0; i11 < list2.size(); i11++) {
                    strArr[i11] = String.valueOf((Integer) list2.get(i11));
                }
                p6bVar.a.b(i10, null, strArr);
                p6bVar.setCallBack(this.h);
                return;
            }
            oq0 oq0Var = (oq0) view;
            byte b2 = jp0Var.l;
            int i12 = jp0Var.i;
            TLRPC.User user = (TLRPC.User) jp0Var.f;
            boolean z10 = jp0Var.b;
            yg0 yg0Var = oq0Var.c;
            h8c h8cVar = oq0Var.a;
            ai0 ai0Var3 = oq0Var.d;
            p5b p5bVar2 = oq0Var.e;
            le0 le0Var = oq0Var.b;
            if (oq0Var.s == b2) {
                z = true;
            } else {
                z = false;
            }
            oq0Var.s = b2;
            if (b2 == 0) {
                ai0Var3.k(xo6.M0(2131753496, null));
                oq0Var.setSubtitle(xo6.M0(2131753122, null));
                n9c.W(p5bVar2, l8c.l5, h8cVar);
                le0Var.f(16);
                le0Var.h(-15292942, -15630089);
                oq0Var.setDivider(true);
                n9c.Z(oq0Var, oq0Var.getContext(), 2131231239, l8c.V6);
            } else if (b2 == 1) {
                ai0Var3.k(xo6.M0(2131753548, null));
                if (i12 == 1 && user != null) {
                    oq0Var.setSubtitle(oq0Var.e(y50.f(p5bVar2, uwc.r(user), false, null, 0)));
                } else if (i12 > 0) {
                    oq0Var.setSubtitle(oq0Var.e(xo6.G(i12, "Recipient", new Object[0])));
                } else {
                    oq0Var.setSubtitle(oq0Var.e(xo6.M0(2131753240, null)));
                }
                n9c.W(p5bVar2, l8c.h5, h8cVar);
                le0Var.f(6);
                le0Var.h(-3905294, -6923014);
                oq0Var.setDivider(false);
                n9c.Z(oq0Var, oq0Var.getContext(), 2131231240, l8c.V6);
            } else if (b2 == 2) {
                ai0Var3.k(xo6.M0(2131753287, null));
                if (i12 == 1 && user != null) {
                    oq0Var.setSubtitle(oq0Var.e(y50.f(p5bVar2, uwc.r(user), false, null, 0)));
                } else if (i12 > 0) {
                    oq0Var.setSubtitle(oq0Var.e(xo6.G(i12, "Recipient", new Object[0])));
                } else {
                    oq0Var.setSubtitle(oq0Var.e(xo6.M0(2131753122, null)));
                }
                n9c.W(p5bVar2, l8c.h5, h8cVar);
                le0Var.f(25);
                le0Var.h(-3905294, -6923014);
                oq0Var.setDivider(true);
                n9c.Z(oq0Var, oq0Var.getContext(), 2131231239, l8c.V6);
            } else if (b2 == 3) {
                ai0Var3.k(c5c.b(xo6.M0(2131753212, null)));
                oq0Var.setSubtitle(xo6.M0(2131753122, null));
                n9c.W(p5bVar2, l8c.l5, h8cVar);
                le0Var.f(26);
                le0Var.h(-146917, -625593);
                oq0Var.setDivider(false);
                n9c.Z(oq0Var, oq0Var.getContext(), 2131231240, l8c.V6);
            }
            oq0Var.f.a(z10, z);
            yg0Var.setImageDrawable(le0Var);
            yg0Var.setRoundRadius(cn.M(20.0f));
            return;
        }
        wr5 wr5Var = (wr5) view;
        this.r = wr5Var;
        wr5Var.setBoostViaGifsText(this.w);
        this.r.setStars(jp0Var.g);
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        lib libVar;
        boolean z;
        Context context = viewGroup.getContext();
        h8c h8cVar = this.d;
        switch (i) {
            case 2:
                libVar = new oq0(context, h8cVar);
                break;
            case 3:
                libVar = new View(context);
                break;
            case 4:
                int i2 = l8c.U6;
                View qvaVar = new qva(context, l8c.u0(i2, h8cVar), 0);
                n9c.h(i2, h8cVar, qvaVar);
                libVar = qvaVar;
                break;
            case 5:
                libVar = new p6b(context, h8cVar);
                break;
            case 6:
                View xr5Var = new xr5(context, l8c.F6, 21, 15, 3, false, false, this.d);
                n9c.h(l8c.b5, h8cVar, xr5Var);
                libVar = xr5Var;
                break;
            case 7:
                libVar = new r5c(context, h8cVar);
                break;
            case 8:
                libVar = new ra(context, h8cVar);
                break;
            case 9:
                libVar = new lc2(context, h8cVar);
                break;
            case 10:
                libVar = new je3(context, h8cVar);
                break;
            case 11:
                ci0 ci0Var = new ci0(context, h8cVar);
                ci0Var.c.setVisibility(8);
                libVar = ci0Var;
                break;
            case 12:
                libVar = new yy3(context, h8cVar);
                break;
            case 13:
                View czbVar = new czb(context, h8cVar);
                n9c.h(l8c.b5, h8cVar, czbVar);
                libVar = czbVar;
                break;
            case 14:
                libVar = new oq0(context, h8cVar);
                break;
            case 15:
                g5c g5cVar = new g5c(context, h8cVar);
                g5cVar.setHeight(50);
                libVar = g5cVar;
                break;
            case 16:
                libVar = new ab4(context, h8cVar);
                break;
            case 17:
                libVar = new qeb(context, h8cVar);
                break;
            case 18:
                lib libVar2 = new lib(context);
                String M0 = xo6.M0(2131747398, null);
                if (libVar2.c == -1) {
                    z = true;
                } else {
                    z = false;
                }
                libVar2.c = -1;
                kp kpVar = libVar2.a;
                kpVar.c(M0, z, true);
                int i3 = l8c.i6;
                l8c.t0(i3);
                n9c.U(kpVar, i3, null);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                ImageView imageView = libVar2.b;
                n9c.s(imageView, i3, null, mode);
                if (z) {
                    imageView.animate().rotation(0.0f).setDuration(340L).setInterpolator(m93.h);
                } else {
                    imageView.setRotation(0.0f);
                }
                libVar2.d = false;
                libVar2.setWillNotDraw(true);
                libVar = libVar2;
                break;
            default:
                libVar = new wr5(context, h8cVar);
                break;
        }
        return yz6.g(libVar, libVar, -1, -2);
    }
}
