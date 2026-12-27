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
public final class gp0 extends oa {
    public final krd d;
    public oo9 f;
    public nq0 h;
    public nq0 n;
    public nr5 r;
    public nq0 s;
    public TLRPC.Chat w;
    public ArrayList e = new ArrayList();
    public final HashMap x = new HashMap();

    public gp0(krd krdVar) {
        this.d = krdVar;
        yi2 yi2Var = new yi2(this, (byte) 4);
        at7 b0 = at7.b0(mfe.w0);
        b0.a.b(new y20(b0, yi2Var, (byte) 11));
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        int i = pp9Var.f;
        if (i != 2 && i != 11 && i != 8 && i != 10 && i != 15 && i != 12 && i != 17 && i != 18) {
            return false;
        }
        return true;
    }

    public final int F(TLRPC.Chat chat) {
        Integer num;
        int i;
        TLRPC.ChatFull P0 = kq7.w1(mfe.w0).P0(chat.id);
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
            if (((fp0) this.e.get(i)).a == 7) {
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
        return ((fp0) this.e.get(i)).a;
    }

    @Override
    public final void t(pp9 pp9Var, int i) {
        boolean z;
        int i2;
        int i3;
        long j;
        boolean z2;
        int i4 = pp9Var.f;
        View view = pp9Var.a;
        fp0 fp0Var = (fp0) this.e.get(i);
        if (i4 != 0) {
            TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption = null;
            if (i4 != 2) {
                if (i4 != 5) {
                    if (i4 != 6) {
                        if (i4 != 7) {
                            String str = "";
                            switch (i4) {
                                case 9:
                                    dc2 dc2Var = (dc2) view;
                                    TLRPC.InputPeer inputPeer = fp0Var.d;
                                    if (inputPeer != null) {
                                        if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                                            TLRPC.Chat O0 = kq7.w1(mfe.w0).O0(Long.valueOf(inputPeer.chat_id));
                                            dc2Var.f(O0, fp0Var.i, fp0Var.g, F(O0));
                                        } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                                            TLRPC.Chat O02 = kq7.w1(mfe.w0).O0(Long.valueOf(inputPeer.channel_id));
                                            dc2Var.f(O02, fp0Var.i, fp0Var.g, F(O02));
                                        }
                                    } else {
                                        TLRPC.Chat chat = fp0Var.e;
                                        dc2Var.f(chat, fp0Var.i, fp0Var.g, F(chat));
                                    }
                                    dc2Var.setChatDeleteListener(this.n);
                                    return;
                                case 10:
                                    ((be3) view).setDate(fp0Var.h);
                                    return;
                                case 11:
                                    ze8 ze8Var = (ze8) view;
                                    byte b = fp0Var.l;
                                    boolean z3 = fp0Var.b;
                                    boolean z4 = fp0Var.g;
                                    List list = (List) fp0Var.f;
                                    TLRPC.Chat chat2 = this.w;
                                    xh0 xh0Var = ze8Var.d;
                                    ze8Var.s = b;
                                    boolean V = yg2.V(chat2);
                                    if (b == 0) {
                                        if (V) {
                                            i3 = 2131753553;
                                        } else {
                                            i3 = 2131753554;
                                        }
                                        xh0Var.k(qo6.a0(null, null, i3, new Object[0]));
                                    } else if (b == 1) {
                                        if (V) {
                                            i2 = 2131753291;
                                        } else {
                                            i2 = 2131753292;
                                        }
                                        xh0Var.k(qo6.a0(null, null, i2, new Object[0]));
                                    }
                                    ze8Var.f.a(z3, false);
                                    ze8Var.setDivider(z4);
                                    qsd.W(ze8Var.e, ord.h5, ze8Var.a);
                                    if (list.size() == 0) {
                                        ze8Var.setSubtitle(ze8Var.e(qo6.M0(2131753477, null)));
                                        return;
                                    } else if (list.size() <= 3) {
                                        if (list.size() == 1) {
                                            ze8Var.setSubtitle(ze8Var.e(qo6.a0("BoostingFromAllCountries1", null, 2131753476, ((TLRPC.TL_help_country) list.get(0)).default_name)));
                                            return;
                                        } else if (list.size() == 2) {
                                            ze8Var.setSubtitle(ze8Var.e(qo6.a0("BoostingFromAllCountries2", null, 2131753475, ((TLRPC.TL_help_country) list.get(0)).default_name, ((TLRPC.TL_help_country) list.get(1)).default_name)));
                                            return;
                                        } else {
                                            ze8Var.setSubtitle(ze8Var.e(qo6.a0("BoostingFromAllCountries3", null, 2131753474, ((TLRPC.TL_help_country) list.get(0)).default_name, ((TLRPC.TL_help_country) list.get(1)).default_name, ((TLRPC.TL_help_country) list.get(2)).default_name)));
                                            return;
                                        }
                                    } else {
                                        ze8Var.setSubtitle(ze8Var.e(qo6.G(list.size(), "BoostingFromCountriesCount", new Object[0])));
                                        return;
                                    }
                                case 12:
                                    sy3 sy3Var = (sy3) view;
                                    TLObject tLObject = fp0Var.m;
                                    int i5 = fp0Var.i;
                                    int i6 = fp0Var.j;
                                    long j2 = fp0Var.h;
                                    CharSequence charSequence = fp0Var.c;
                                    boolean z5 = fp0Var.g;
                                    boolean z6 = fp0Var.b;
                                    sy3Var.w = tLObject;
                                    xh0 xh0Var2 = sy3Var.d;
                                    if (i5 >= 12) {
                                        xh0Var2.k(qo6.G(1, "Years", new Object[0]));
                                    } else {
                                        xh0Var2.k(qo6.G(i5, "Months", new Object[0]));
                                    }
                                    StringBuilder sb = new StringBuilder();
                                    vk0 h = vk0.h();
                                    if (i6 > 0) {
                                        j = j2 / i6;
                                    } else {
                                        j = j2;
                                    }
                                    sb.append(h.e(j, charSequence.toString()));
                                    sb.append(" x ");
                                    sb.append(i6);
                                    sy3Var.setSubtitle(sb.toString());
                                    i5b i5bVar = sy3Var.s;
                                    vk0 h2 = vk0.h();
                                    if (i6 <= 0) {
                                        j2 = 0;
                                    }
                                    i5bVar.l(h2.e(j2, charSequence.toString()), false);
                                    sy3Var.setDivider(z5);
                                    sy3Var.f.a(z6, false);
                                    return;
                                case 13:
                                    wyb wybVar = (wyb) view;
                                    wybVar.setText(fp0Var.c);
                                    int i7 = fp0Var.i;
                                    ip ipVar = wybVar.r;
                                    if (i7 > 0) {
                                        str = qo6.G(i7, "BoostingBoostsCountTitle", Integer.valueOf(i7));
                                    }
                                    ipVar.a();
                                    ipVar.c(str, true, true);
                                    return;
                                case 14:
                                    ((lq0) view).setGiveaway((TL_stories.PrepaidGiveaway) fp0Var.f);
                                    return;
                                case 15:
                                    r0c r0cVar = (r0c) view;
                                    CharSequence charSequence2 = fp0Var.c;
                                    boolean z7 = fp0Var.b;
                                    boolean z8 = fp0Var.g;
                                    r0cVar.O = fp0Var.l;
                                    r0cVar.f(charSequence2, z7, z8);
                                    return;
                                case 16:
                                    ua4 ua4Var = (ua4) view;
                                    ua4Var.setCount(fp0Var.i);
                                    ua4Var.setAfterTextChangedListener(this.s);
                                    return;
                                case 17:
                                    keb kebVar = (keb) view;
                                    TLObject tLObject2 = fp0Var.m;
                                    if (tLObject2 != null) {
                                        tL_starsGiveawayOption = (TL_stars.TL_starsGiveawayOption) tLObject2;
                                    }
                                    int i8 = fp0Var.i;
                                    long j3 = fp0Var.h;
                                    boolean z9 = fp0Var.b;
                                    TextView textView = kebVar.f;
                                    ip ipVar2 = kebVar.e;
                                    if (kebVar.r == tL_starsGiveawayOption) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    kebVar.a.a(z9, z2);
                                    kebVar.r = tL_starsGiveawayOption;
                                    if (z2) {
                                        ipVar2.a();
                                    }
                                    ip ipVar3 = kebVar.d;
                                    if (tL_starsGiveawayOption == null) {
                                        ipVar3.c(kebVar.h, false, true);
                                        ipVar2.c(kebVar.n, z2, true);
                                        textView.setText("");
                                    } else {
                                        ipVar3.c(qo6.H(' ', "GiveawayStars", (int) tL_starsGiveawayOption.stars), false, true);
                                        ipVar2.c(qo6.H(',', "BoostingStarOptionPerUser", (int) j3), z2, true);
                                        textView.setText(vk0.h().e(tL_starsGiveawayOption.amount, tL_starsGiveawayOption.currency));
                                    }
                                    int i9 = i8 + 1;
                                    kebVar.s = i9;
                                    if (!z2) {
                                        kebVar.w.f(true, i9);
                                    }
                                    kebVar.invalidate();
                                    return;
                                default:
                                    return;
                            }
                        }
                        wod wodVar = (wod) view;
                        wodVar.setText(fp0Var.c);
                        wodVar.setBackground(fp0Var.g);
                        return;
                    }
                    ((or5) view).setText(fp0Var.c);
                    return;
                }
                i6b i6bVar = (i6b) view;
                List list2 = fp0Var.k;
                int i10 = fp0Var.i;
                i6bVar.getClass();
                String[] strArr = new String[list2.size()];
                for (int i11 = 0; i11 < list2.size(); i11++) {
                    strArr[i11] = String.valueOf((Integer) list2.get(i11));
                }
                i6bVar.a.b(i10, null, strArr);
                i6bVar.setCallBack(this.h);
                return;
            }
            kq0 kq0Var = (kq0) view;
            byte b2 = fp0Var.l;
            int i12 = fp0Var.i;
            TLRPC.User user = (TLRPC.User) fp0Var.f;
            boolean z10 = fp0Var.b;
            vg0 vg0Var = kq0Var.c;
            krd krdVar = kq0Var.a;
            xh0 xh0Var3 = kq0Var.d;
            i5b i5bVar2 = kq0Var.e;
            je0 je0Var = kq0Var.b;
            if (kq0Var.s == b2) {
                z = true;
            } else {
                z = false;
            }
            kq0Var.s = b2;
            if (b2 == 0) {
                xh0Var3.k(qo6.M0(2131753496, null));
                kq0Var.setSubtitle(qo6.M0(2131753122, null));
                qsd.W(i5bVar2, ord.l5, krdVar);
                je0Var.f(16);
                je0Var.h(-15292942, -15630089);
                kq0Var.setDivider(true);
                qsd.Z(kq0Var, kq0Var.getContext(), 2131231239, ord.V6);
            } else if (b2 == 1) {
                xh0Var3.k(qo6.M0(2131753548, null));
                if (i12 == 1 && user != null) {
                    kq0Var.setSubtitle(kq0Var.e(w50.f(i5bVar2, zfe.r(user), false, null, 0)));
                } else if (i12 > 0) {
                    kq0Var.setSubtitle(kq0Var.e(qo6.G(i12, "Recipient", new Object[0])));
                } else {
                    kq0Var.setSubtitle(kq0Var.e(qo6.M0(2131753240, null)));
                }
                qsd.W(i5bVar2, ord.h5, krdVar);
                je0Var.f(6);
                je0Var.h(-3905294, -6923014);
                kq0Var.setDivider(false);
                qsd.Z(kq0Var, kq0Var.getContext(), 2131231240, ord.V6);
            } else if (b2 == 2) {
                xh0Var3.k(qo6.M0(2131753287, null));
                if (i12 == 1 && user != null) {
                    kq0Var.setSubtitle(kq0Var.e(w50.f(i5bVar2, zfe.r(user), false, null, 0)));
                } else if (i12 > 0) {
                    kq0Var.setSubtitle(kq0Var.e(qo6.G(i12, "Recipient", new Object[0])));
                } else {
                    kq0Var.setSubtitle(kq0Var.e(qo6.M0(2131753122, null)));
                }
                qsd.W(i5bVar2, ord.h5, krdVar);
                je0Var.f(25);
                je0Var.h(-3905294, -6923014);
                kq0Var.setDivider(true);
                qsd.Z(kq0Var, kq0Var.getContext(), 2131231239, ord.V6);
            } else if (b2 == 3) {
                xh0Var3.k(hod.b(qo6.M0(2131753212, null)));
                kq0Var.setSubtitle(qo6.M0(2131753122, null));
                qsd.W(i5bVar2, ord.l5, krdVar);
                je0Var.f(26);
                je0Var.h(-146917, -625593);
                kq0Var.setDivider(false);
                qsd.Z(kq0Var, kq0Var.getContext(), 2131231240, ord.V6);
            }
            kq0Var.f.a(z10, z);
            vg0Var.setImageDrawable(je0Var);
            vg0Var.setRoundRadius(an.M(20.0f));
            return;
        }
        nr5 nr5Var = (nr5) view;
        this.r = nr5Var;
        nr5Var.setBoostViaGifsText(this.w);
        this.r.setStars(fp0Var.g);
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        fib fibVar;
        boolean z;
        Context context = viewGroup.getContext();
        krd krdVar = this.d;
        switch (i) {
            case 2:
                fibVar = new kq0(context, krdVar);
                break;
            case 3:
                fibVar = new View(context);
                break;
            case 4:
                int i2 = ord.U6;
                View ivaVar = new iva(context, ord.u0(i2, krdVar), 0);
                qsd.h(i2, krdVar, ivaVar);
                fibVar = ivaVar;
                break;
            case 5:
                fibVar = new i6b(context, krdVar);
                break;
            case 6:
                View or5Var = new or5(context, ord.F6, 21, 15, 3, false, false, this.d);
                qsd.h(ord.b5, krdVar, or5Var);
                fibVar = or5Var;
                break;
            case 7:
                fibVar = new wod(context, krdVar);
                break;
            case 8:
                fibVar = new ra(context, krdVar);
                break;
            case 9:
                fibVar = new dc2(context, krdVar);
                break;
            case 10:
                fibVar = new be3(context, krdVar);
                break;
            case 11:
                zh0 zh0Var = new zh0(context, krdVar);
                zh0Var.c.setVisibility(8);
                fibVar = zh0Var;
                break;
            case 12:
                fibVar = new sy3(context, krdVar);
                break;
            case 13:
                View wybVar = new wyb(context, krdVar);
                qsd.h(ord.b5, krdVar, wybVar);
                fibVar = wybVar;
                break;
            case 14:
                fibVar = new kq0(context, krdVar);
                break;
            case 15:
                lod lodVar = new lod(context, krdVar);
                lodVar.setHeight(50);
                fibVar = lodVar;
                break;
            case 16:
                fibVar = new ua4(context, krdVar);
                break;
            case 17:
                fibVar = new keb(context, krdVar);
                break;
            case 18:
                fib fibVar2 = new fib(context);
                String M0 = qo6.M0(2131747401, null);
                if (fibVar2.c == -1) {
                    z = true;
                } else {
                    z = false;
                }
                fibVar2.c = -1;
                ip ipVar = fibVar2.a;
                ipVar.c(M0, z, true);
                int i3 = ord.i6;
                ord.t0(i3);
                qsd.U(ipVar, i3, null);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                ImageView imageView = fibVar2.b;
                qsd.s(imageView, i3, null, mode);
                if (z) {
                    imageView.animate().rotation(0.0f).setDuration(340L).setInterpolator(d93.h);
                } else {
                    imageView.setRotation(0.0f);
                }
                fibVar2.d = false;
                fibVar2.setWillNotDraw(true);
                fibVar = fibVar2;
                break;
            default:
                fibVar = new nr5(context, krdVar);
                break;
        }
        return qz6.h(fibVar, fibVar, -1, -2);
    }
}
