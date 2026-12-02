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
public final class hn0 extends la {
    public final stb d;
    public mc9 f;
    public po0 h;
    public po0 n;
    public fj5 r;
    public po0 s;
    public TLRPC.Chat w;
    public ArrayList e = new ArrayList();
    public final HashMap x = new HashMap();

    public hn0(stb stbVar) {
        this.d = stbVar;
        jg2 jg2Var = new jg2(this, (byte) 5);
        pj7 a0 = pj7.a0(ygc.t0);
        a0.a.c(new w30(a0, jg2Var, (byte) 8));
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        int i = pd9Var.f;
        if (i != 2 && i != 11 && i != 8 && i != 10 && i != 15 && i != 12 && i != 17 && i != 18) {
            return false;
        }
        return true;
    }

    public final int F(TLRPC.Chat chat) {
        Integer num;
        int i;
        TLRPC.ChatFull N0 = zg7.s1(ygc.t0).N0(chat.id);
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
            if (((gn0) this.e.get(i)).a == 7) {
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
        return ((gn0) this.e.get(i)).a;
    }

    @Override
    public final void t(pd9 pd9Var, int i) {
        boolean z;
        int i2;
        int i3;
        long j;
        boolean z2;
        int i4 = pd9Var.f;
        View view = pd9Var.a;
        gn0 gn0Var = (gn0) this.e.get(i);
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
                                    TLRPC.InputPeer inputPeer = gn0Var.d;
                                    if (inputPeer != null) {
                                        if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                                            TLRPC.Chat M0 = zg7.s1(ygc.t0).M0(Long.valueOf(inputPeer.chat_id));
                                            x92Var.f(M0, gn0Var.i, gn0Var.g, F(M0));
                                        } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                                            TLRPC.Chat M02 = zg7.s1(ygc.t0).M0(Long.valueOf(inputPeer.channel_id));
                                            x92Var.f(M02, gn0Var.i, gn0Var.g, F(M02));
                                        }
                                    } else {
                                        TLRPC.Chat chat = gn0Var.e;
                                        x92Var.f(chat, gn0Var.i, gn0Var.g, F(chat));
                                    }
                                    x92Var.setChatDeleteListener(this.n);
                                    return;
                                case 10:
                                    ((db3) view).setDate(gn0Var.h);
                                    return;
                                case 11:
                                    j38 j38Var = (j38) view;
                                    byte b = gn0Var.l;
                                    boolean z3 = gn0Var.b;
                                    boolean z4 = gn0Var.g;
                                    List list = (List) gn0Var.f;
                                    TLRPC.Chat chat2 = this.w;
                                    cg0 cg0Var = j38Var.d;
                                    j38Var.s = b;
                                    boolean V = ne2.V(chat2);
                                    if (b == 0) {
                                        if (V) {
                                            i3 = 2131753583;
                                        } else {
                                            i3 = 2131753584;
                                        }
                                        cg0Var.k(pf6.a0(null, null, i3, new Object[0]));
                                    } else if (b == 1) {
                                        if (V) {
                                            i2 = 2131753321;
                                        } else {
                                            i2 = 2131753322;
                                        }
                                        cg0Var.k(pf6.a0(null, null, i2, new Object[0]));
                                    }
                                    j38Var.f.a(z3, false);
                                    j38Var.setDivider(z4);
                                    vub.W(j38Var.e, xtb.n5, j38Var.a);
                                    if (list.size() == 0) {
                                        j38Var.setSubtitle(j38Var.e(pf6.M0(2131753507, null)));
                                        return;
                                    } else if (list.size() <= 3) {
                                        if (list.size() == 1) {
                                            j38Var.setSubtitle(j38Var.e(pf6.a0("BoostingFromAllCountries1", null, 2131753506, ((TLRPC.TL_help_country) list.get(0)).default_name)));
                                            return;
                                        } else if (list.size() == 2) {
                                            j38Var.setSubtitle(j38Var.e(pf6.a0("BoostingFromAllCountries2", null, 2131753505, ((TLRPC.TL_help_country) list.get(0)).default_name, ((TLRPC.TL_help_country) list.get(1)).default_name)));
                                            return;
                                        } else {
                                            j38Var.setSubtitle(j38Var.e(pf6.a0("BoostingFromAllCountries3", null, 2131753504, ((TLRPC.TL_help_country) list.get(0)).default_name, ((TLRPC.TL_help_country) list.get(1)).default_name, ((TLRPC.TL_help_country) list.get(2)).default_name)));
                                            return;
                                        }
                                    } else {
                                        j38Var.setSubtitle(j38Var.e(pf6.G(list.size(), "BoostingFromCountriesCount", new Object[0])));
                                        return;
                                    }
                                case 12:
                                    eu3 eu3Var = (eu3) view;
                                    TLObject tLObject = gn0Var.m;
                                    int i5 = gn0Var.i;
                                    int i6 = gn0Var.j;
                                    long j2 = gn0Var.h;
                                    CharSequence charSequence = gn0Var.c;
                                    boolean z5 = gn0Var.g;
                                    boolean z6 = gn0Var.b;
                                    eu3Var.w = tLObject;
                                    cg0 cg0Var2 = eu3Var.d;
                                    if (i5 >= 12) {
                                        cg0Var2.k(pf6.G(1, "Years", new Object[0]));
                                    } else {
                                        cg0Var2.k(pf6.G(i5, "Months", new Object[0]));
                                    }
                                    StringBuilder sb = new StringBuilder();
                                    aj0 h = aj0.h();
                                    if (i6 > 0) {
                                        j = j2 / i6;
                                    } else {
                                        j = j2;
                                    }
                                    sb.append(h.e(j, charSequence.toString()));
                                    sb.append(" x ");
                                    sb.append(i6);
                                    eu3Var.setSubtitle(sb.toString());
                                    ura uraVar = eu3Var.s;
                                    aj0 h2 = aj0.h();
                                    if (i6 <= 0) {
                                        j2 = 0;
                                    }
                                    uraVar.l(h2.e(j2, charSequence.toString()), false);
                                    eu3Var.setDivider(z5);
                                    eu3Var.f.a(z6, false);
                                    return;
                                case 13:
                                    qkb qkbVar = (qkb) view;
                                    qkbVar.setText(gn0Var.c);
                                    int i7 = gn0Var.i;
                                    un unVar = qkbVar.r;
                                    if (i7 > 0) {
                                        str = pf6.G(i7, "BoostingBoostsCountTitle", Integer.valueOf(i7));
                                    }
                                    unVar.a();
                                    unVar.c(str, true, true);
                                    return;
                                case 14:
                                    ((no0) view).setGiveaway((TL_stories.PrepaidGiveaway) gn0Var.f);
                                    return;
                                case 15:
                                    kmb kmbVar = (kmb) view;
                                    CharSequence charSequence2 = gn0Var.c;
                                    boolean z7 = gn0Var.b;
                                    boolean z8 = gn0Var.g;
                                    kmbVar.L = gn0Var.l;
                                    kmbVar.f(charSequence2, z7, z8);
                                    return;
                                case 16:
                                    a64 a64Var = (a64) view;
                                    a64Var.setCount(gn0Var.i);
                                    a64Var.setAfterTextChangedListener(this.s);
                                    return;
                                case 17:
                                    u0b u0bVar = (u0b) view;
                                    TLObject tLObject2 = gn0Var.m;
                                    if (tLObject2 != null) {
                                        tL_starsGiveawayOption = (TL_stars.TL_starsGiveawayOption) tLObject2;
                                    }
                                    int i8 = gn0Var.i;
                                    long j3 = gn0Var.h;
                                    boolean z9 = gn0Var.b;
                                    TextView textView = u0bVar.f;
                                    un unVar2 = u0bVar.e;
                                    if (u0bVar.r == tL_starsGiveawayOption) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    u0bVar.a.a(z9, z2);
                                    u0bVar.r = tL_starsGiveawayOption;
                                    if (z2) {
                                        unVar2.a();
                                    }
                                    un unVar3 = u0bVar.d;
                                    if (tL_starsGiveawayOption == null) {
                                        unVar3.c(u0bVar.h, false, true);
                                        unVar2.c(u0bVar.n, z2, true);
                                        textView.setText("");
                                    } else {
                                        unVar3.c(pf6.H(' ', "GiveawayStars", (int) tL_starsGiveawayOption.stars), false, true);
                                        unVar2.c(pf6.H(',', "BoostingStarOptionPerUser", (int) j3), z2, true);
                                        textView.setText(aj0.h().e(tL_starsGiveawayOption.amount, tL_starsGiveawayOption.currency));
                                    }
                                    int i9 = i8 + 1;
                                    u0bVar.s = i9;
                                    if (!z2) {
                                        u0bVar.w.e(true, i9);
                                    }
                                    u0bVar.invalidate();
                                    return;
                                default:
                                    return;
                            }
                        }
                        frb frbVar = (frb) view;
                        frbVar.setText(gn0Var.c);
                        frbVar.setBackground(gn0Var.g);
                        return;
                    }
                    ((gj5) view).setText(gn0Var.c);
                    return;
                }
                wsa wsaVar = (wsa) view;
                List list2 = gn0Var.k;
                int i10 = gn0Var.i;
                wsaVar.getClass();
                String[] strArr = new String[list2.size()];
                for (int i11 = 0; i11 < list2.size(); i11++) {
                    strArr[i11] = String.valueOf((Integer) list2.get(i11));
                }
                wsaVar.a.b(i10, null, strArr);
                wsaVar.setCallBack(this.h);
                return;
            }
            mo0 mo0Var = (mo0) view;
            byte b2 = gn0Var.l;
            int i12 = gn0Var.i;
            TLRPC.User user = (TLRPC.User) gn0Var.f;
            boolean z10 = gn0Var.b;
            af0 af0Var = mo0Var.c;
            stb stbVar = mo0Var.a;
            cg0 cg0Var3 = mo0Var.d;
            ura uraVar2 = mo0Var.e;
            oc0 oc0Var = mo0Var.b;
            if (mo0Var.s == b2) {
                z = true;
            } else {
                z = false;
            }
            mo0Var.s = b2;
            if (b2 == 0) {
                cg0Var3.k(pf6.M0(2131753526, null));
                mo0Var.setSubtitle(pf6.M0(2131753152, null));
                vub.W(uraVar2, xtb.r5, stbVar);
                oc0Var.f(16);
                oc0Var.h(-15292942, -15630089);
                mo0Var.setDivider(true);
                vub.Z(mo0Var, mo0Var.getContext(), 2131231236, xtb.b7);
            } else if (b2 == 1) {
                cg0Var3.k(pf6.M0(2131753578, null));
                if (i12 == 1 && user != null) {
                    mo0Var.setSubtitle(mo0Var.e(z00.f(uraVar2, mhc.r(user), false, null, 0)));
                } else if (i12 > 0) {
                    mo0Var.setSubtitle(mo0Var.e(pf6.G(i12, "Recipient", new Object[0])));
                } else {
                    mo0Var.setSubtitle(mo0Var.e(pf6.M0(2131753270, null)));
                }
                vub.W(uraVar2, xtb.n5, stbVar);
                oc0Var.f(6);
                oc0Var.h(-3905294, -6923014);
                mo0Var.setDivider(false);
                vub.Z(mo0Var, mo0Var.getContext(), 2131231237, xtb.b7);
            } else if (b2 == 2) {
                cg0Var3.k(pf6.M0(2131753317, null));
                if (i12 == 1 && user != null) {
                    mo0Var.setSubtitle(mo0Var.e(z00.f(uraVar2, mhc.r(user), false, null, 0)));
                } else if (i12 > 0) {
                    mo0Var.setSubtitle(mo0Var.e(pf6.G(i12, "Recipient", new Object[0])));
                } else {
                    mo0Var.setSubtitle(mo0Var.e(pf6.M0(2131753152, null)));
                }
                vub.W(uraVar2, xtb.n5, stbVar);
                oc0Var.f(25);
                oc0Var.h(-3905294, -6923014);
                mo0Var.setDivider(true);
                vub.Z(mo0Var, mo0Var.getContext(), 2131231236, xtb.b7);
            } else if (b2 == 3) {
                cg0Var3.k(qqb.b(pf6.M0(2131753242, null)));
                mo0Var.setSubtitle(pf6.M0(2131753152, null));
                vub.W(uraVar2, xtb.r5, stbVar);
                oc0Var.f(26);
                oc0Var.h(-146917, -625593);
                mo0Var.setDivider(false);
                vub.Z(mo0Var, mo0Var.getContext(), 2131231237, xtb.b7);
            }
            mo0Var.f.a(z10, z);
            af0Var.setImageDrawable(oc0Var);
            af0Var.setRoundRadius(ol.M(20.0f));
            return;
        }
        fj5 fj5Var = (fj5) view;
        this.r = fj5Var;
        fj5Var.setBoostViaGifsText(this.w);
        this.r.setStars(gn0Var.g);
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        p4b p4bVar;
        boolean z;
        Context context = viewGroup.getContext();
        stb stbVar = this.d;
        switch (i) {
            case 2:
                p4bVar = new mo0(context, stbVar);
                break;
            case 3:
                p4bVar = new View(context);
                break;
            case 4:
                int i2 = xtb.a7;
                View fiaVar = new fia(context, xtb.v0(i2, stbVar), 0);
                vub.h(i2, stbVar, fiaVar);
                p4bVar = fiaVar;
                break;
            case 5:
                p4bVar = new wsa(context, stbVar);
                break;
            case 6:
                View gj5Var = new gj5(context, xtb.L6, 21, 15, 3, false, false, this.d);
                vub.h(xtb.h5, stbVar, gj5Var);
                p4bVar = gj5Var;
                break;
            case 7:
                p4bVar = new frb(context, stbVar);
                break;
            case 8:
                p4bVar = new oa(context, stbVar);
                break;
            case 9:
                p4bVar = new x92(context, stbVar);
                break;
            case 10:
                p4bVar = new db3(context, stbVar);
                break;
            case 11:
                fg0 fg0Var = new fg0(context, stbVar);
                fg0Var.c.setVisibility(8);
                p4bVar = fg0Var;
                break;
            case 12:
                p4bVar = new eu3(context, stbVar);
                break;
            case 13:
                View qkbVar = new qkb(context, stbVar);
                vub.h(xtb.h5, stbVar, qkbVar);
                p4bVar = qkbVar;
                break;
            case 14:
                p4bVar = new mo0(context, stbVar);
                break;
            case 15:
                uqb uqbVar = new uqb(context, stbVar);
                uqbVar.setHeight(50);
                p4bVar = uqbVar;
                break;
            case 16:
                p4bVar = new a64(context, stbVar);
                break;
            case 17:
                p4bVar = new u0b(context, stbVar);
                break;
            case 18:
                p4b p4bVar2 = new p4b(context);
                String M0 = pf6.M0(2131747550, null);
                if (p4bVar2.c == -1) {
                    z = true;
                } else {
                    z = false;
                }
                p4bVar2.c = -1;
                un unVar = p4bVar2.a;
                unVar.c(M0, z, true);
                int i3 = xtb.o6;
                xtb.u0(i3);
                vub.U(unVar, i3, null);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                ImageView imageView = p4bVar2.b;
                vub.s(imageView, i3, null, mode);
                if (z) {
                    imageView.animate().rotation(0.0f).setDuration(340L).setInterpolator(j63.h);
                } else {
                    imageView.setRotation(0.0f);
                }
                p4bVar2.d = false;
                p4bVar2.setWillNotDraw(true);
                p4bVar = p4bVar2;
                break;
            default:
                p4bVar = new fj5(context, stbVar);
                break;
        }
        return ny6.h(p4bVar, p4bVar, -1, -2);
    }
}
