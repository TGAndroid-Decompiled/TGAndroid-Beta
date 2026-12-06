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
public final class nn0 extends na {
    public final nvb d;
    public ce9 f;
    public vo0 h;
    public vo0 n;
    public uj5 r;
    public vo0 s;
    public TLRPC.Chat w;
    public ArrayList e = new ArrayList();
    public final HashMap x = new HashMap();

    public nn0(nvb nvbVar) {
        this.d = nvbVar;
        og2 og2Var = new og2(this, (byte) 5);
        gk7 a0 = gk7.a0(uic.t0);
        a0.a.b(new c40(a0, og2Var, (byte) 8));
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        int i = ef9Var.f;
        if (i != 2 && i != 11 && i != 8 && i != 10 && i != 15 && i != 12 && i != 17 && i != 18) {
            return false;
        }
        return true;
    }

    public final int F(TLRPC.Chat chat) {
        Integer num;
        int i;
        TLRPC.ChatFull N0 = qh7.s1(uic.t0).N0(chat.id);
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
            if (((mn0) this.e.get(i)).a == 7) {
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
        return ((mn0) this.e.get(i)).a;
    }

    @Override
    public final void t(ef9 ef9Var, int i) {
        boolean z;
        int i2;
        int i3;
        long j;
        boolean z2;
        int i4 = ef9Var.f;
        View view = ef9Var.a;
        mn0 mn0Var = (mn0) this.e.get(i);
        if (i4 != 0) {
            TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption = null;
            if (i4 != 2) {
                if (i4 != 5) {
                    if (i4 != 6) {
                        if (i4 != 7) {
                            String str = "";
                            switch (i4) {
                                case 9:
                                    ca2 ca2Var = (ca2) view;
                                    TLRPC.InputPeer inputPeer = mn0Var.d;
                                    if (inputPeer != null) {
                                        if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                                            TLRPC.Chat M0 = qh7.s1(uic.t0).M0(Long.valueOf(inputPeer.chat_id));
                                            ca2Var.f(M0, mn0Var.i, mn0Var.g, F(M0));
                                        } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                                            TLRPC.Chat M02 = qh7.s1(uic.t0).M0(Long.valueOf(inputPeer.channel_id));
                                            ca2Var.f(M02, mn0Var.i, mn0Var.g, F(M02));
                                        }
                                    } else {
                                        TLRPC.Chat chat = mn0Var.e;
                                        ca2Var.f(chat, mn0Var.i, mn0Var.g, F(chat));
                                    }
                                    ca2Var.setChatDeleteListener(this.n);
                                    return;
                                case 10:
                                    ((ib3) view).setDate(mn0Var.h);
                                    return;
                                case 11:
                                    x48 x48Var = (x48) view;
                                    byte b = mn0Var.l;
                                    boolean z3 = mn0Var.b;
                                    boolean z4 = mn0Var.g;
                                    List list = (List) mn0Var.f;
                                    TLRPC.Chat chat2 = this.w;
                                    ig0 ig0Var = x48Var.d;
                                    x48Var.s = b;
                                    boolean V = se2.V(chat2);
                                    if (b == 0) {
                                        if (V) {
                                            i3 = 2131753584;
                                        } else {
                                            i3 = 2131753585;
                                        }
                                        ig0Var.k(fg6.a0(null, null, i3, new Object[0]));
                                    } else if (b == 1) {
                                        if (V) {
                                            i2 = 2131753322;
                                        } else {
                                            i2 = 2131753323;
                                        }
                                        ig0Var.k(fg6.a0(null, null, i2, new Object[0]));
                                    }
                                    x48Var.f.a(z3, false);
                                    x48Var.setDivider(z4);
                                    qwb.W(x48Var.e, svb.n5, x48Var.a);
                                    if (list.size() == 0) {
                                        x48Var.setSubtitle(x48Var.e(fg6.M0(2131753508, null)));
                                        return;
                                    } else if (list.size() <= 3) {
                                        if (list.size() == 1) {
                                            x48Var.setSubtitle(x48Var.e(fg6.a0("BoostingFromAllCountries1", null, 2131753507, ((TLRPC.TL_help_country) list.get(0)).default_name)));
                                            return;
                                        } else if (list.size() == 2) {
                                            x48Var.setSubtitle(x48Var.e(fg6.a0("BoostingFromAllCountries2", null, 2131753506, ((TLRPC.TL_help_country) list.get(0)).default_name, ((TLRPC.TL_help_country) list.get(1)).default_name)));
                                            return;
                                        } else {
                                            x48Var.setSubtitle(x48Var.e(fg6.a0("BoostingFromAllCountries3", null, 2131753505, ((TLRPC.TL_help_country) list.get(0)).default_name, ((TLRPC.TL_help_country) list.get(1)).default_name, ((TLRPC.TL_help_country) list.get(2)).default_name)));
                                            return;
                                        }
                                    } else {
                                        x48Var.setSubtitle(x48Var.e(fg6.G(list.size(), "BoostingFromCountriesCount", new Object[0])));
                                        return;
                                    }
                                case 12:
                                    ku3 ku3Var = (ku3) view;
                                    TLObject tLObject = mn0Var.m;
                                    int i5 = mn0Var.i;
                                    int i6 = mn0Var.j;
                                    long j2 = mn0Var.h;
                                    CharSequence charSequence = mn0Var.c;
                                    boolean z5 = mn0Var.g;
                                    boolean z6 = mn0Var.b;
                                    ku3Var.w = tLObject;
                                    ig0 ig0Var2 = ku3Var.d;
                                    if (i5 >= 12) {
                                        ig0Var2.k(fg6.G(1, "Years", new Object[0]));
                                    } else {
                                        ig0Var2.k(fg6.G(i5, "Months", new Object[0]));
                                    }
                                    StringBuilder sb = new StringBuilder();
                                    gj0 h = gj0.h();
                                    if (i6 > 0) {
                                        j = j2 / i6;
                                    } else {
                                        j = j2;
                                    }
                                    sb.append(h.e(j, charSequence.toString()));
                                    sb.append(" x ");
                                    sb.append(i6);
                                    ku3Var.setSubtitle(sb.toString());
                                    tta ttaVar = ku3Var.s;
                                    gj0 h2 = gj0.h();
                                    if (i6 <= 0) {
                                        j2 = 0;
                                    }
                                    ttaVar.l(h2.e(j2, charSequence.toString()), false);
                                    ku3Var.setDivider(z5);
                                    ku3Var.f.a(z6, false);
                                    return;
                                case 13:
                                    lmb lmbVar = (lmb) view;
                                    lmbVar.setText(mn0Var.c);
                                    int i7 = mn0Var.i;
                                    ao aoVar = lmbVar.r;
                                    if (i7 > 0) {
                                        str = fg6.G(i7, "BoostingBoostsCountTitle", Integer.valueOf(i7));
                                    }
                                    aoVar.a();
                                    aoVar.c(str, true, true);
                                    return;
                                case 14:
                                    ((to0) view).setGiveaway((TL_stories.PrepaidGiveaway) mn0Var.f);
                                    return;
                                case 15:
                                    fob fobVar = (fob) view;
                                    CharSequence charSequence2 = mn0Var.c;
                                    boolean z7 = mn0Var.b;
                                    boolean z8 = mn0Var.g;
                                    fobVar.L = mn0Var.l;
                                    fobVar.f(charSequence2, z7, z8);
                                    return;
                                case 16:
                                    f64 f64Var = (f64) view;
                                    f64Var.setCount(mn0Var.i);
                                    f64Var.setAfterTextChangedListener(this.s);
                                    return;
                                case 17:
                                    q2b q2bVar = (q2b) view;
                                    TLObject tLObject2 = mn0Var.m;
                                    if (tLObject2 != null) {
                                        tL_starsGiveawayOption = (TL_stars.TL_starsGiveawayOption) tLObject2;
                                    }
                                    int i8 = mn0Var.i;
                                    long j3 = mn0Var.h;
                                    boolean z9 = mn0Var.b;
                                    TextView textView = q2bVar.f;
                                    ao aoVar2 = q2bVar.e;
                                    if (q2bVar.r == tL_starsGiveawayOption) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    q2bVar.a.a(z9, z2);
                                    q2bVar.r = tL_starsGiveawayOption;
                                    if (z2) {
                                        aoVar2.a();
                                    }
                                    ao aoVar3 = q2bVar.d;
                                    if (tL_starsGiveawayOption == null) {
                                        aoVar3.c(q2bVar.h, false, true);
                                        aoVar2.c(q2bVar.n, z2, true);
                                        textView.setText("");
                                    } else {
                                        aoVar3.c(fg6.H(' ', "GiveawayStars", (int) tL_starsGiveawayOption.stars), false, true);
                                        aoVar2.c(fg6.H(',', "BoostingStarOptionPerUser", (int) j3), z2, true);
                                        textView.setText(gj0.h().e(tL_starsGiveawayOption.amount, tL_starsGiveawayOption.currency));
                                    }
                                    int i9 = i8 + 1;
                                    q2bVar.s = i9;
                                    if (!z2) {
                                        q2bVar.w.e(true, i9);
                                    }
                                    q2bVar.invalidate();
                                    return;
                                default:
                                    return;
                            }
                        }
                        zsb zsbVar = (zsb) view;
                        zsbVar.setText(mn0Var.c);
                        zsbVar.setBackground(mn0Var.g);
                        return;
                    }
                    ((vj5) view).setText(mn0Var.c);
                    return;
                }
                rua ruaVar = (rua) view;
                List list2 = mn0Var.k;
                int i10 = mn0Var.i;
                ruaVar.getClass();
                String[] strArr = new String[list2.size()];
                for (int i11 = 0; i11 < list2.size(); i11++) {
                    strArr[i11] = String.valueOf((Integer) list2.get(i11));
                }
                ruaVar.a.b(i10, null, strArr);
                ruaVar.setCallBack(this.h);
                return;
            }
            so0 so0Var = (so0) view;
            byte b2 = mn0Var.l;
            int i12 = mn0Var.i;
            TLRPC.User user = (TLRPC.User) mn0Var.f;
            boolean z10 = mn0Var.b;
            gf0 gf0Var = so0Var.c;
            nvb nvbVar = so0Var.a;
            ig0 ig0Var3 = so0Var.d;
            tta ttaVar2 = so0Var.e;
            uc0 uc0Var = so0Var.b;
            if (so0Var.s == b2) {
                z = true;
            } else {
                z = false;
            }
            so0Var.s = b2;
            if (b2 == 0) {
                ig0Var3.k(fg6.M0(2131753527, null));
                so0Var.setSubtitle(fg6.M0(2131753153, null));
                qwb.W(ttaVar2, svb.r5, nvbVar);
                uc0Var.f(16);
                uc0Var.h(-15292942, -15630089);
                so0Var.setDivider(true);
                qwb.Z(so0Var, so0Var.getContext(), 2131231236, svb.b7);
            } else if (b2 == 1) {
                ig0Var3.k(fg6.M0(2131753579, null));
                if (i12 == 1 && user != null) {
                    so0Var.setSubtitle(so0Var.e(f10.f(ttaVar2, ijc.r(user), false, null, 0)));
                } else if (i12 > 0) {
                    so0Var.setSubtitle(so0Var.e(fg6.G(i12, "Recipient", new Object[0])));
                } else {
                    so0Var.setSubtitle(so0Var.e(fg6.M0(2131753271, null)));
                }
                qwb.W(ttaVar2, svb.n5, nvbVar);
                uc0Var.f(6);
                uc0Var.h(-3905294, -6923014);
                so0Var.setDivider(false);
                qwb.Z(so0Var, so0Var.getContext(), 2131231237, svb.b7);
            } else if (b2 == 2) {
                ig0Var3.k(fg6.M0(2131753318, null));
                if (i12 == 1 && user != null) {
                    so0Var.setSubtitle(so0Var.e(f10.f(ttaVar2, ijc.r(user), false, null, 0)));
                } else if (i12 > 0) {
                    so0Var.setSubtitle(so0Var.e(fg6.G(i12, "Recipient", new Object[0])));
                } else {
                    so0Var.setSubtitle(so0Var.e(fg6.M0(2131753153, null)));
                }
                qwb.W(ttaVar2, svb.n5, nvbVar);
                uc0Var.f(25);
                uc0Var.h(-3905294, -6923014);
                so0Var.setDivider(true);
                qwb.Z(so0Var, so0Var.getContext(), 2131231236, svb.b7);
            } else if (b2 == 3) {
                ig0Var3.k(ksb.b(fg6.M0(2131753243, null)));
                so0Var.setSubtitle(fg6.M0(2131753153, null));
                qwb.W(ttaVar2, svb.r5, nvbVar);
                uc0Var.f(26);
                uc0Var.h(-146917, -625593);
                so0Var.setDivider(false);
                qwb.Z(so0Var, so0Var.getContext(), 2131231237, svb.b7);
            }
            so0Var.f.a(z10, z);
            gf0Var.setImageDrawable(uc0Var);
            gf0Var.setRoundRadius(ul.M(20.0f));
            return;
        }
        uj5 uj5Var = (uj5) view;
        this.r = uj5Var;
        uj5Var.setBoostViaGifsText(this.w);
        this.r.setStars(mn0Var.g);
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        k6b k6bVar;
        boolean z;
        Context context = viewGroup.getContext();
        nvb nvbVar = this.d;
        switch (i) {
            case 2:
                k6bVar = new so0(context, nvbVar);
                break;
            case 3:
                k6bVar = new View(context);
                break;
            case 4:
                int i2 = svb.a7;
                View xjaVar = new xja(context, svb.w0(i2, nvbVar), 0);
                qwb.h(i2, nvbVar, xjaVar);
                k6bVar = xjaVar;
                break;
            case 5:
                k6bVar = new rua(context, nvbVar);
                break;
            case 6:
                View vj5Var = new vj5(context, svb.L6, 21, 15, 3, false, false, this.d);
                qwb.h(svb.h5, nvbVar, vj5Var);
                k6bVar = vj5Var;
                break;
            case 7:
                k6bVar = new zsb(context, nvbVar);
                break;
            case 8:
                k6bVar = new qa(context, nvbVar);
                break;
            case 9:
                k6bVar = new ca2(context, nvbVar);
                break;
            case 10:
                k6bVar = new ib3(context, nvbVar);
                break;
            case 11:
                lg0 lg0Var = new lg0(context, nvbVar);
                lg0Var.c.setVisibility(8);
                k6bVar = lg0Var;
                break;
            case 12:
                k6bVar = new ku3(context, nvbVar);
                break;
            case 13:
                View lmbVar = new lmb(context, nvbVar);
                qwb.h(svb.h5, nvbVar, lmbVar);
                k6bVar = lmbVar;
                break;
            case 14:
                k6bVar = new so0(context, nvbVar);
                break;
            case 15:
                osb osbVar = new osb(context, nvbVar);
                osbVar.setHeight(50);
                k6bVar = osbVar;
                break;
            case 16:
                k6bVar = new f64(context, nvbVar);
                break;
            case 17:
                k6bVar = new q2b(context, nvbVar);
                break;
            case 18:
                k6b k6bVar2 = new k6b(context);
                String M0 = fg6.M0(2131747511, null);
                if (k6bVar2.c == -1) {
                    z = true;
                } else {
                    z = false;
                }
                k6bVar2.c = -1;
                ao aoVar = k6bVar2.a;
                aoVar.c(M0, z, true);
                int i3 = svb.o6;
                svb.v0(i3);
                qwb.U(aoVar, i3, null);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                ImageView imageView = k6bVar2.b;
                qwb.s(imageView, i3, null, mode);
                if (z) {
                    imageView.animate().rotation(0.0f).setDuration(340L).setInterpolator(n63.h);
                } else {
                    imageView.setRotation(0.0f);
                }
                k6bVar2.d = false;
                k6bVar2.setWillNotDraw(true);
                k6bVar = k6bVar2;
                break;
            default:
                k6bVar = new uj5(context, nvbVar);
                break;
        }
        return ez6.h(k6bVar, k6bVar, -1, -2);
    }
}
