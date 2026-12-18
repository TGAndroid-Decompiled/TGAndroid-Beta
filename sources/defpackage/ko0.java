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
public final class ko0 extends oa {
    public final f6c d;
    public bn9 f;
    public rp0 h;
    public rp0 n;
    public pq5 r;
    public rp0 s;
    public TLRPC.Chat w;
    public ArrayList e = new ArrayList();
    public final HashMap x = new HashMap();

    public ko0(f6c f6cVar) {
        this.d = f6cVar;
        di2 di2Var = new di2(this, (byte) 4);
        sr7 a0 = sr7.a0(ztc.w0);
        a0.a.b(new n40(a0, di2Var, (byte) 10));
    }

    @Override
    public final boolean D(co9 co9Var) {
        int i = co9Var.f;
        if (i != 2 && i != 11 && i != 8 && i != 10 && i != 15 && i != 12 && i != 17 && i != 18) {
            return false;
        }
        return true;
    }

    public final int F(TLRPC.Chat chat) {
        Integer num;
        int i;
        TLRPC.ChatFull N0 = ep7.s1(ztc.w0).N0(chat.id);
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
            if (((jo0) this.e.get(i)).a == 7) {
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
        return ((jo0) this.e.get(i)).a;
    }

    @Override
    public final void t(co9 co9Var, int i) {
        boolean z;
        int i2;
        int i3;
        long j;
        boolean z2;
        int i4 = co9Var.f;
        View view = co9Var.a;
        jo0 jo0Var = (jo0) this.e.get(i);
        if (i4 != 0) {
            TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption = null;
            if (i4 != 2) {
                if (i4 != 5) {
                    if (i4 != 6) {
                        if (i4 != 7) {
                            String str = "";
                            switch (i4) {
                                case 9:
                                    kb2 kb2Var = (kb2) view;
                                    TLRPC.InputPeer inputPeer = jo0Var.d;
                                    if (inputPeer != null) {
                                        if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                                            TLRPC.Chat M0 = ep7.s1(ztc.w0).M0(Long.valueOf(inputPeer.chat_id));
                                            kb2Var.f(M0, jo0Var.i, jo0Var.g, F(M0));
                                        } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                                            TLRPC.Chat M02 = ep7.s1(ztc.w0).M0(Long.valueOf(inputPeer.channel_id));
                                            kb2Var.f(M02, jo0Var.i, jo0Var.g, F(M02));
                                        }
                                    } else {
                                        TLRPC.Chat chat = jo0Var.e;
                                        kb2Var.f(chat, jo0Var.i, jo0Var.g, F(chat));
                                    }
                                    kb2Var.setChatDeleteListener(this.n);
                                    return;
                                case 10:
                                    ((fd3) view).setDate(jo0Var.h);
                                    return;
                                case 11:
                                    pd8 pd8Var = (pd8) view;
                                    byte b = jo0Var.l;
                                    boolean z3 = jo0Var.b;
                                    boolean z4 = jo0Var.g;
                                    List list = (List) jo0Var.f;
                                    TLRPC.Chat chat2 = this.w;
                                    zg0 zg0Var = pd8Var.d;
                                    pd8Var.s = b;
                                    boolean V = dg2.V(chat2);
                                    if (b == 0) {
                                        if (V) {
                                            i3 = 2131753585;
                                        } else {
                                            i3 = 2131753586;
                                        }
                                        zg0Var.k(on6.a0(null, null, i3, new Object[0]));
                                    } else if (b == 1) {
                                        if (V) {
                                            i2 = 2131753323;
                                        } else {
                                            i2 = 2131753324;
                                        }
                                        zg0Var.k(on6.a0(null, null, i2, new Object[0]));
                                    }
                                    pd8Var.f.a(z3, false);
                                    pd8Var.setDivider(z4);
                                    m7c.W(pd8Var.e, j6c.h5, pd8Var.a);
                                    if (list.size() == 0) {
                                        pd8Var.setSubtitle(pd8Var.e(on6.M0(2131753509, null)));
                                        return;
                                    } else if (list.size() <= 3) {
                                        if (list.size() == 1) {
                                            pd8Var.setSubtitle(pd8Var.e(on6.a0("BoostingFromAllCountries1", null, 2131753508, ((TLRPC.TL_help_country) list.get(0)).default_name)));
                                            return;
                                        } else if (list.size() == 2) {
                                            pd8Var.setSubtitle(pd8Var.e(on6.a0("BoostingFromAllCountries2", null, 2131753507, ((TLRPC.TL_help_country) list.get(0)).default_name, ((TLRPC.TL_help_country) list.get(1)).default_name)));
                                            return;
                                        } else {
                                            pd8Var.setSubtitle(pd8Var.e(on6.a0("BoostingFromAllCountries3", null, 2131753506, ((TLRPC.TL_help_country) list.get(0)).default_name, ((TLRPC.TL_help_country) list.get(1)).default_name, ((TLRPC.TL_help_country) list.get(2)).default_name)));
                                            return;
                                        }
                                    } else {
                                        pd8Var.setSubtitle(pd8Var.e(on6.G(list.size(), "BoostingFromCountriesCount", new Object[0])));
                                        return;
                                    }
                                case 12:
                                    qx3 qx3Var = (qx3) view;
                                    TLObject tLObject = jo0Var.m;
                                    int i5 = jo0Var.i;
                                    int i6 = jo0Var.j;
                                    long j2 = jo0Var.h;
                                    CharSequence charSequence = jo0Var.c;
                                    boolean z5 = jo0Var.g;
                                    boolean z6 = jo0Var.b;
                                    qx3Var.w = tLObject;
                                    zg0 zg0Var2 = qx3Var.d;
                                    if (i5 >= 12) {
                                        zg0Var2.k(on6.G(1, "Years", new Object[0]));
                                    } else {
                                        zg0Var2.k(on6.G(i5, "Months", new Object[0]));
                                    }
                                    StringBuilder sb = new StringBuilder();
                                    yj0 h = yj0.h();
                                    if (i6 > 0) {
                                        j = j2 / i6;
                                    } else {
                                        j = j2;
                                    }
                                    sb.append(h.e(j, charSequence.toString()));
                                    sb.append(" x ");
                                    sb.append(i6);
                                    qx3Var.setSubtitle(sb.toString());
                                    t3b t3bVar = qx3Var.s;
                                    yj0 h2 = yj0.h();
                                    if (i6 <= 0) {
                                        j2 = 0;
                                    }
                                    t3bVar.l(h2.e(j2, charSequence.toString()), false);
                                    qx3Var.setDivider(z5);
                                    qx3Var.f.a(z6, false);
                                    return;
                                case 13:
                                    axb axbVar = (axb) view;
                                    axbVar.setText(jo0Var.c);
                                    int i7 = jo0Var.i;
                                    ko koVar = axbVar.r;
                                    if (i7 > 0) {
                                        str = on6.G(i7, "BoostingBoostsCountTitle", Integer.valueOf(i7));
                                    }
                                    koVar.a();
                                    koVar.c(str, true, true);
                                    return;
                                case 14:
                                    ((pp0) view).setGiveaway((TL_stories.PrepaidGiveaway) jo0Var.f);
                                    return;
                                case 15:
                                    wyb wybVar = (wyb) view;
                                    CharSequence charSequence2 = jo0Var.c;
                                    boolean z7 = jo0Var.b;
                                    boolean z8 = jo0Var.g;
                                    wybVar.O = jo0Var.l;
                                    wybVar.f(charSequence2, z7, z8);
                                    return;
                                case 16:
                                    t94 t94Var = (t94) view;
                                    t94Var.setCount(jo0Var.i);
                                    t94Var.setAfterTextChangedListener(this.s);
                                    return;
                                case 17:
                                    tcb tcbVar = (tcb) view;
                                    TLObject tLObject2 = jo0Var.m;
                                    if (tLObject2 != null) {
                                        tL_starsGiveawayOption = (TL_stars.TL_starsGiveawayOption) tLObject2;
                                    }
                                    int i8 = jo0Var.i;
                                    long j3 = jo0Var.h;
                                    boolean z9 = jo0Var.b;
                                    TextView textView = tcbVar.f;
                                    ko koVar2 = tcbVar.e;
                                    if (tcbVar.r == tL_starsGiveawayOption) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    tcbVar.a.a(z9, z2);
                                    tcbVar.r = tL_starsGiveawayOption;
                                    if (z2) {
                                        koVar2.a();
                                    }
                                    ko koVar3 = tcbVar.d;
                                    if (tL_starsGiveawayOption == null) {
                                        koVar3.c(tcbVar.h, false, true);
                                        koVar2.c(tcbVar.n, z2, true);
                                        textView.setText("");
                                    } else {
                                        koVar3.c(on6.H(' ', "GiveawayStars", (int) tL_starsGiveawayOption.stars), false, true);
                                        koVar2.c(on6.H(',', "BoostingStarOptionPerUser", (int) j3), z2, true);
                                        textView.setText(yj0.h().e(tL_starsGiveawayOption.amount, tL_starsGiveawayOption.currency));
                                    }
                                    int i9 = i8 + 1;
                                    tcbVar.s = i9;
                                    if (!z2) {
                                        tcbVar.w.e(true, i9);
                                    }
                                    tcbVar.invalidate();
                                    return;
                                default:
                                    return;
                            }
                        }
                        q3c q3cVar = (q3c) view;
                        q3cVar.setText(jo0Var.c);
                        q3cVar.setBackground(jo0Var.g);
                        return;
                    }
                    ((qq5) view).setText(jo0Var.c);
                    return;
                }
                s4b s4bVar = (s4b) view;
                List list2 = jo0Var.k;
                int i10 = jo0Var.i;
                s4bVar.getClass();
                String[] strArr = new String[list2.size()];
                for (int i11 = 0; i11 < list2.size(); i11++) {
                    strArr[i11] = String.valueOf((Integer) list2.get(i11));
                }
                s4bVar.a.b(i10, null, strArr);
                s4bVar.setCallBack(this.h);
                return;
            }
            op0 op0Var = (op0) view;
            byte b2 = jo0Var.l;
            int i12 = jo0Var.i;
            TLRPC.User user = (TLRPC.User) jo0Var.f;
            boolean z10 = jo0Var.b;
            xf0 xf0Var = op0Var.c;
            f6c f6cVar = op0Var.a;
            zg0 zg0Var3 = op0Var.d;
            t3b t3bVar2 = op0Var.e;
            ld0 ld0Var = op0Var.b;
            if (op0Var.s == b2) {
                z = true;
            } else {
                z = false;
            }
            op0Var.s = b2;
            if (b2 == 0) {
                zg0Var3.k(on6.M0(2131753528, null));
                op0Var.setSubtitle(on6.M0(2131753154, null));
                m7c.W(t3bVar2, j6c.l5, f6cVar);
                ld0Var.f(16);
                ld0Var.h(-15292942, -15630089);
                op0Var.setDivider(true);
                m7c.Z(op0Var, op0Var.getContext(), 2131231238, j6c.V6);
            } else if (b2 == 1) {
                zg0Var3.k(on6.M0(2131753580, null));
                if (i12 == 1 && user != null) {
                    op0Var.setSubtitle(op0Var.e(y40.f(t3bVar2, muc.r(user), false, null, 0)));
                } else if (i12 > 0) {
                    op0Var.setSubtitle(op0Var.e(on6.G(i12, "Recipient", new Object[0])));
                } else {
                    op0Var.setSubtitle(op0Var.e(on6.M0(2131753272, null)));
                }
                m7c.W(t3bVar2, j6c.h5, f6cVar);
                ld0Var.f(6);
                ld0Var.h(-3905294, -6923014);
                op0Var.setDivider(false);
                m7c.Z(op0Var, op0Var.getContext(), 2131231239, j6c.V6);
            } else if (b2 == 2) {
                zg0Var3.k(on6.M0(2131753319, null));
                if (i12 == 1 && user != null) {
                    op0Var.setSubtitle(op0Var.e(y40.f(t3bVar2, muc.r(user), false, null, 0)));
                } else if (i12 > 0) {
                    op0Var.setSubtitle(op0Var.e(on6.G(i12, "Recipient", new Object[0])));
                } else {
                    op0Var.setSubtitle(op0Var.e(on6.M0(2131753154, null)));
                }
                m7c.W(t3bVar2, j6c.h5, f6cVar);
                ld0Var.f(25);
                ld0Var.h(-3905294, -6923014);
                op0Var.setDivider(true);
                m7c.Z(op0Var, op0Var.getContext(), 2131231238, j6c.V6);
            } else if (b2 == 3) {
                zg0Var3.k(b3c.b(on6.M0(2131753244, null)));
                op0Var.setSubtitle(on6.M0(2131753154, null));
                m7c.W(t3bVar2, j6c.l5, f6cVar);
                ld0Var.f(26);
                ld0Var.h(-146917, -625593);
                op0Var.setDivider(false);
                m7c.Z(op0Var, op0Var.getContext(), 2131231239, j6c.V6);
            }
            op0Var.f.a(z10, z);
            xf0Var.setImageDrawable(ld0Var);
            xf0Var.setRoundRadius(cm.M(20.0f));
            return;
        }
        pq5 pq5Var = (pq5) view;
        this.r = pq5Var;
        pq5Var.setBoostViaGifsText(this.w);
        this.r.setStars(jo0Var.g);
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        ogb ogbVar;
        boolean z;
        Context context = viewGroup.getContext();
        f6c f6cVar = this.d;
        switch (i) {
            case 2:
                ogbVar = new op0(context, f6cVar);
                break;
            case 3:
                ogbVar = new View(context);
                break;
            case 4:
                int i2 = j6c.U6;
                View auaVar = new aua(context, j6c.u0(i2, f6cVar), 0);
                m7c.h(i2, f6cVar, auaVar);
                ogbVar = auaVar;
                break;
            case 5:
                ogbVar = new s4b(context, f6cVar);
                break;
            case 6:
                View qq5Var = new qq5(context, j6c.F6, 21, 15, 3, false, false, this.d);
                m7c.h(j6c.b5, f6cVar, qq5Var);
                ogbVar = qq5Var;
                break;
            case 7:
                ogbVar = new q3c(context, f6cVar);
                break;
            case 8:
                ogbVar = new ra(context, f6cVar);
                break;
            case 9:
                ogbVar = new kb2(context, f6cVar);
                break;
            case 10:
                ogbVar = new fd3(context, f6cVar);
                break;
            case 11:
                bh0 bh0Var = new bh0(context, f6cVar);
                bh0Var.c.setVisibility(8);
                ogbVar = bh0Var;
                break;
            case 12:
                ogbVar = new qx3(context, f6cVar);
                break;
            case 13:
                View axbVar = new axb(context, f6cVar);
                m7c.h(j6c.b5, f6cVar, axbVar);
                ogbVar = axbVar;
                break;
            case 14:
                ogbVar = new op0(context, f6cVar);
                break;
            case 15:
                f3c f3cVar = new f3c(context, f6cVar);
                f3cVar.setHeight(50);
                ogbVar = f3cVar;
                break;
            case 16:
                ogbVar = new t94(context, f6cVar);
                break;
            case 17:
                ogbVar = new tcb(context, f6cVar);
                break;
            case 18:
                ogb ogbVar2 = new ogb(context);
                String M0 = on6.M0(2131747442, null);
                if (ogbVar2.c == -1) {
                    z = true;
                } else {
                    z = false;
                }
                ogbVar2.c = -1;
                ko koVar = ogbVar2.a;
                koVar.c(M0, z, true);
                int i3 = j6c.i6;
                j6c.t0(i3);
                m7c.U(koVar, i3, null);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                ImageView imageView = ogbVar2.b;
                m7c.s(imageView, i3, null, mode);
                if (z) {
                    imageView.animate().rotation(0.0f).setDuration(340L).setInterpolator(i83.h);
                } else {
                    imageView.setRotation(0.0f);
                }
                ogbVar2.d = false;
                ogbVar2.setWillNotDraw(true);
                ogbVar = ogbVar2;
                break;
            default:
                ogbVar = new pq5(context, f6cVar);
                break;
        }
        return ny6.g(ogbVar, ogbVar, -1, -2);
    }
}
