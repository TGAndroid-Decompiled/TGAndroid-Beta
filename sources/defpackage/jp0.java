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
public final class jp0 extends oa {
    public final z6c d;
    public un9 f;
    public qq0 h;
    public qq0 n;
    public sr5 r;
    public qq0 s;
    public TLRPC.Chat w;
    public ArrayList e = new ArrayList();
    public final HashMap x = new HashMap();

    public jp0(z6c z6cVar) {
        this.d = z6cVar;
        fj2 fj2Var = new fj2(this, (byte) 4);
        qs7 a0 = qs7.a0(yuc.w0);
        a0.a.b(new a30(a0, fj2Var, (byte) 11));
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        int i = vo9Var.f;
        if (i != 2 && i != 11 && i != 8 && i != 10 && i != 15 && i != 12 && i != 17 && i != 18) {
            return false;
        }
        return true;
    }

    public final int F(TLRPC.Chat chat) {
        Integer num;
        int i;
        TLRPC.ChatFull P0 = cq7.w1(yuc.w0).P0(chat.id);
        if (P0 != null && (i = P0.participants_count) > 0) {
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
            if (((ip0) this.e.get(i)).a == 7) {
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
        return ((ip0) this.e.get(i)).a;
    }

    @Override
    public final void t(vo9 vo9Var, int i) {
        boolean z;
        int i2;
        int i3;
        long j;
        boolean z2;
        int i4 = vo9Var.f;
        View view = vo9Var.a;
        ip0 ip0Var = (ip0) this.e.get(i);
        if (i4 != 0) {
            TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption = null;
            if (i4 != 2) {
                if (i4 != 5) {
                    if (i4 != 6) {
                        if (i4 != 7) {
                            String str = "";
                            switch (i4) {
                                case 9:
                                    jc2 jc2Var = (jc2) view;
                                    TLRPC.InputPeer inputPeer = ip0Var.d;
                                    if (inputPeer != null) {
                                        if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                                            TLRPC.Chat O0 = cq7.w1(yuc.w0).O0(Long.valueOf(inputPeer.chat_id));
                                            jc2Var.f(O0, ip0Var.i, ip0Var.g, F(O0));
                                        } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                                            TLRPC.Chat O02 = cq7.w1(yuc.w0).O0(Long.valueOf(inputPeer.channel_id));
                                            jc2Var.f(O02, ip0Var.i, ip0Var.g, F(O02));
                                        }
                                    } else {
                                        TLRPC.Chat chat = ip0Var.e;
                                        jc2Var.f(chat, ip0Var.i, ip0Var.g, F(chat));
                                    }
                                    jc2Var.setChatDeleteListener(this.n);
                                    return;
                                case 10:
                                    ((he3) view).setDate(ip0Var.h);
                                    return;
                                case 11:
                                    ee8 ee8Var = (ee8) view;
                                    byte b = ip0Var.l;
                                    boolean z3 = ip0Var.b;
                                    boolean z4 = ip0Var.g;
                                    List list = (List) ip0Var.f;
                                    TLRPC.Chat chat2 = this.w;
                                    ai0 ai0Var = ee8Var.d;
                                    ee8Var.s = b;
                                    boolean V = fh2.V(chat2);
                                    if (b == 0) {
                                        if (V) {
                                            i3 = 2131753553;
                                        } else {
                                            i3 = 2131753554;
                                        }
                                        ai0Var.k(uo6.a0(null, null, i3, new Object[0]));
                                    } else if (b == 1) {
                                        if (V) {
                                            i2 = 2131753291;
                                        } else {
                                            i2 = 2131753292;
                                        }
                                        ai0Var.k(uo6.a0(null, null, i2, new Object[0]));
                                    }
                                    ee8Var.f.a(z3, false);
                                    ee8Var.setDivider(z4);
                                    f8c.W(ee8Var.e, d7c.h5, ee8Var.a);
                                    if (list.size() == 0) {
                                        ee8Var.setSubtitle(ee8Var.e(uo6.M0(2131753477, null)));
                                        return;
                                    } else if (list.size() <= 3) {
                                        if (list.size() == 1) {
                                            ee8Var.setSubtitle(ee8Var.e(uo6.a0("BoostingFromAllCountries1", null, 2131753476, ((TLRPC.TL_help_country) list.get(0)).default_name)));
                                            return;
                                        } else if (list.size() == 2) {
                                            ee8Var.setSubtitle(ee8Var.e(uo6.a0("BoostingFromAllCountries2", null, 2131753475, ((TLRPC.TL_help_country) list.get(0)).default_name, ((TLRPC.TL_help_country) list.get(1)).default_name)));
                                            return;
                                        } else {
                                            ee8Var.setSubtitle(ee8Var.e(uo6.a0("BoostingFromAllCountries3", null, 2131753474, ((TLRPC.TL_help_country) list.get(0)).default_name, ((TLRPC.TL_help_country) list.get(1)).default_name, ((TLRPC.TL_help_country) list.get(2)).default_name)));
                                            return;
                                        }
                                    } else {
                                        ee8Var.setSubtitle(ee8Var.e(uo6.G(list.size(), "BoostingFromCountriesCount", new Object[0])));
                                        return;
                                    }
                                case 12:
                                    wy3 wy3Var = (wy3) view;
                                    TLObject tLObject = ip0Var.m;
                                    int i5 = ip0Var.i;
                                    int i6 = ip0Var.j;
                                    long j2 = ip0Var.h;
                                    CharSequence charSequence = ip0Var.c;
                                    boolean z5 = ip0Var.g;
                                    boolean z6 = ip0Var.b;
                                    wy3Var.w = tLObject;
                                    ai0 ai0Var2 = wy3Var.d;
                                    if (i5 >= 12) {
                                        ai0Var2.k(uo6.G(1, "Years", new Object[0]));
                                    } else {
                                        ai0Var2.k(uo6.G(i5, "Months", new Object[0]));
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
                                    wy3Var.setSubtitle(sb.toString());
                                    q4b q4bVar = wy3Var.s;
                                    yk0 h2 = yk0.h();
                                    if (i6 <= 0) {
                                        j2 = 0;
                                    }
                                    q4bVar.l(h2.e(j2, charSequence.toString()), false);
                                    wy3Var.setDivider(z5);
                                    wy3Var.f.a(z6, false);
                                    return;
                                case 13:
                                    wxb wxbVar = (wxb) view;
                                    wxbVar.setText(ip0Var.c);
                                    int i7 = ip0Var.i;
                                    kp kpVar = wxbVar.r;
                                    if (i7 > 0) {
                                        str = uo6.G(i7, "BoostingBoostsCountTitle", Integer.valueOf(i7));
                                    }
                                    kpVar.a();
                                    kpVar.c(str, true, true);
                                    return;
                                case 14:
                                    ((oq0) view).setGiveaway((TL_stories.PrepaidGiveaway) ip0Var.f);
                                    return;
                                case 15:
                                    rzb rzbVar = (rzb) view;
                                    CharSequence charSequence2 = ip0Var.c;
                                    boolean z7 = ip0Var.b;
                                    boolean z8 = ip0Var.g;
                                    rzbVar.O = ip0Var.l;
                                    rzbVar.f(charSequence2, z7, z8);
                                    return;
                                case 16:
                                    ya4 ya4Var = (ya4) view;
                                    ya4Var.setCount(ip0Var.i);
                                    ya4Var.setAfterTextChangedListener(this.s);
                                    return;
                                case 17:
                                    rdb rdbVar = (rdb) view;
                                    TLObject tLObject2 = ip0Var.m;
                                    if (tLObject2 != null) {
                                        tL_starsGiveawayOption = (TL_stars.TL_starsGiveawayOption) tLObject2;
                                    }
                                    int i8 = ip0Var.i;
                                    long j3 = ip0Var.h;
                                    boolean z9 = ip0Var.b;
                                    TextView textView = rdbVar.f;
                                    kp kpVar2 = rdbVar.e;
                                    if (rdbVar.r == tL_starsGiveawayOption) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    rdbVar.a.a(z9, z2);
                                    rdbVar.r = tL_starsGiveawayOption;
                                    if (z2) {
                                        kpVar2.a();
                                    }
                                    kp kpVar3 = rdbVar.d;
                                    if (tL_starsGiveawayOption == null) {
                                        kpVar3.c(rdbVar.h, false, true);
                                        kpVar2.c(rdbVar.n, z2, true);
                                        textView.setText("");
                                    } else {
                                        kpVar3.c(uo6.H(' ', "GiveawayStars", (int) tL_starsGiveawayOption.stars), false, true);
                                        kpVar2.c(uo6.H(',', "BoostingStarOptionPerUser", (int) j3), z2, true);
                                        textView.setText(yk0.h().e(tL_starsGiveawayOption.amount, tL_starsGiveawayOption.currency));
                                    }
                                    int i9 = i8 + 1;
                                    rdbVar.s = i9;
                                    if (!z2) {
                                        rdbVar.w.f(true, i9);
                                    }
                                    rdbVar.invalidate();
                                    return;
                                default:
                                    return;
                            }
                        }
                        l4c l4cVar = (l4c) view;
                        l4cVar.setText(ip0Var.c);
                        l4cVar.setBackground(ip0Var.g);
                        return;
                    }
                    ((tr5) view).setText(ip0Var.c);
                    return;
                }
                q5b q5bVar = (q5b) view;
                List list2 = ip0Var.k;
                int i10 = ip0Var.i;
                q5bVar.getClass();
                String[] strArr = new String[list2.size()];
                for (int i11 = 0; i11 < list2.size(); i11++) {
                    strArr[i11] = String.valueOf((Integer) list2.get(i11));
                }
                q5bVar.a.b(i10, null, strArr);
                q5bVar.setCallBack(this.h);
                return;
            }
            nq0 nq0Var = (nq0) view;
            byte b2 = ip0Var.l;
            int i12 = ip0Var.i;
            TLRPC.User user = (TLRPC.User) ip0Var.f;
            boolean z10 = ip0Var.b;
            yg0 yg0Var = nq0Var.c;
            z6c z6cVar = nq0Var.a;
            ai0 ai0Var3 = nq0Var.d;
            q4b q4bVar2 = nq0Var.e;
            le0 le0Var = nq0Var.b;
            if (nq0Var.s == b2) {
                z = true;
            } else {
                z = false;
            }
            nq0Var.s = b2;
            if (b2 == 0) {
                ai0Var3.k(uo6.M0(2131753496, null));
                nq0Var.setSubtitle(uo6.M0(2131753122, null));
                f8c.W(q4bVar2, d7c.l5, z6cVar);
                le0Var.f(16);
                le0Var.h(-15292942, -15630089);
                nq0Var.setDivider(true);
                f8c.Z(nq0Var, nq0Var.getContext(), 2131231239, d7c.V6);
            } else if (b2 == 1) {
                ai0Var3.k(uo6.M0(2131753548, null));
                if (i12 == 1 && user != null) {
                    nq0Var.setSubtitle(nq0Var.e(y50.f(q4bVar2, lvc.r(user), false, null, 0)));
                } else if (i12 > 0) {
                    nq0Var.setSubtitle(nq0Var.e(uo6.G(i12, "Recipient", new Object[0])));
                } else {
                    nq0Var.setSubtitle(nq0Var.e(uo6.M0(2131753240, null)));
                }
                f8c.W(q4bVar2, d7c.h5, z6cVar);
                le0Var.f(6);
                le0Var.h(-3905294, -6923014);
                nq0Var.setDivider(false);
                f8c.Z(nq0Var, nq0Var.getContext(), 2131231240, d7c.V6);
            } else if (b2 == 2) {
                ai0Var3.k(uo6.M0(2131753287, null));
                if (i12 == 1 && user != null) {
                    nq0Var.setSubtitle(nq0Var.e(y50.f(q4bVar2, lvc.r(user), false, null, 0)));
                } else if (i12 > 0) {
                    nq0Var.setSubtitle(nq0Var.e(uo6.G(i12, "Recipient", new Object[0])));
                } else {
                    nq0Var.setSubtitle(nq0Var.e(uo6.M0(2131753122, null)));
                }
                f8c.W(q4bVar2, d7c.h5, z6cVar);
                le0Var.f(25);
                le0Var.h(-3905294, -6923014);
                nq0Var.setDivider(true);
                f8c.Z(nq0Var, nq0Var.getContext(), 2131231239, d7c.V6);
            } else if (b2 == 3) {
                ai0Var3.k(w3c.b(uo6.M0(2131753212, null)));
                nq0Var.setSubtitle(uo6.M0(2131753122, null));
                f8c.W(q4bVar2, d7c.l5, z6cVar);
                le0Var.f(26);
                le0Var.h(-146917, -625593);
                nq0Var.setDivider(false);
                f8c.Z(nq0Var, nq0Var.getContext(), 2131231240, d7c.V6);
            }
            nq0Var.f.a(z10, z);
            yg0Var.setImageDrawable(le0Var);
            yg0Var.setRoundRadius(cn.M(20.0f));
            return;
        }
        sr5 sr5Var = (sr5) view;
        this.r = sr5Var;
        sr5Var.setBoostViaGifsText(this.w);
        this.r.setStars(ip0Var.g);
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        mhb mhbVar;
        boolean z;
        Context context = viewGroup.getContext();
        z6c z6cVar = this.d;
        switch (i) {
            case 2:
                mhbVar = new nq0(context, z6cVar);
                break;
            case 3:
                mhbVar = new View(context);
                break;
            case 4:
                int i2 = d7c.U6;
                View quaVar = new qua(context, d7c.u0(i2, z6cVar), 0);
                f8c.h(i2, z6cVar, quaVar);
                mhbVar = quaVar;
                break;
            case 5:
                mhbVar = new q5b(context, z6cVar);
                break;
            case 6:
                View tr5Var = new tr5(context, d7c.F6, 21, 15, 3, false, false, this.d);
                f8c.h(d7c.b5, z6cVar, tr5Var);
                mhbVar = tr5Var;
                break;
            case 7:
                mhbVar = new l4c(context, z6cVar);
                break;
            case 8:
                mhbVar = new ra(context, z6cVar);
                break;
            case 9:
                mhbVar = new jc2(context, z6cVar);
                break;
            case 10:
                mhbVar = new he3(context, z6cVar);
                break;
            case 11:
                ci0 ci0Var = new ci0(context, z6cVar);
                ci0Var.c.setVisibility(8);
                mhbVar = ci0Var;
                break;
            case 12:
                mhbVar = new wy3(context, z6cVar);
                break;
            case 13:
                View wxbVar = new wxb(context, z6cVar);
                f8c.h(d7c.b5, z6cVar, wxbVar);
                mhbVar = wxbVar;
                break;
            case 14:
                mhbVar = new nq0(context, z6cVar);
                break;
            case 15:
                a4c a4cVar = new a4c(context, z6cVar);
                a4cVar.setHeight(50);
                mhbVar = a4cVar;
                break;
            case 16:
                mhbVar = new ya4(context, z6cVar);
                break;
            case 17:
                mhbVar = new rdb(context, z6cVar);
                break;
            case 18:
                mhb mhbVar2 = new mhb(context);
                String M0 = uo6.M0(2131747401, null);
                if (mhbVar2.c == -1) {
                    z = true;
                } else {
                    z = false;
                }
                mhbVar2.c = -1;
                kp kpVar = mhbVar2.a;
                kpVar.c(M0, z, true);
                int i3 = d7c.i6;
                d7c.t0(i3);
                f8c.U(kpVar, i3, null);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                ImageView imageView = mhbVar2.b;
                f8c.s(imageView, i3, null, mode);
                if (z) {
                    imageView.animate().rotation(0.0f).setDuration(340L).setInterpolator(k93.h);
                } else {
                    imageView.setRotation(0.0f);
                }
                mhbVar2.d = false;
                mhbVar2.setWillNotDraw(true);
                mhbVar = mhbVar2;
                break;
            default:
                mhbVar = new sr5(context, z6cVar);
                break;
        }
        return jz6.h(mhbVar, mhbVar, -1, -2);
    }
}
