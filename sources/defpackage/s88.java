package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class s88 extends kc9 {
    public final Context c;
    public final boolean d;
    public final z88 e;

    public s88(z88 z88Var, Context context, int i) {
        this.e = z88Var;
        this.c = context;
        this.d = i;
    }

    @Override
    public final boolean D(od9 od9Var) {
        int i = od9Var.f;
        if (i != 3 && i != 6 && i != 8 && i != 12) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        return this.e.l0;
    }

    @Override
    public final int d(int i) {
        z88 z88Var = this.e;
        if (i != z88Var.S && i != z88Var.h0 && i != z88Var.U && i != z88Var.a0) {
            if (i == z88Var.R) {
                return 1;
            }
            if (i == z88Var.T) {
                return 3;
            }
            if (i == z88Var.V) {
                return 5;
            }
            if (i == z88Var.W) {
                return 6;
            }
            if (i == z88Var.i0) {
                return 10;
            }
            if (i == z88Var.j0) {
                return 11;
            }
            if (i == z88Var.b0) {
                return 7;
            }
            if (i >= z88Var.c0 && i < z88Var.d0) {
                if (z88Var.L == null) {
                    return 8;
                }
                return 12;
            } else if (i >= z88Var.e0 && i < z88Var.f0) {
                return 9;
            } else {
                if (i == z88Var.l0 - 1 || i == z88Var.k0) {
                    return 4;
                }
                return 2;
            }
        }
        return 2;
    }

    @Override
    public final void t(od9 od9Var, int i) {
        int i2;
        String M0;
        int i3;
        int i4;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible;
        boolean z;
        int i5;
        boolean z2;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible2;
        View view = od9Var.a;
        z88 z88Var = this.e;
        HashMap hashMap = z88Var.N;
        ArrayList arrayList = z88Var.m0;
        g98 g98Var = z88Var.q0;
        ArrayList arrayList2 = z88Var.M;
        int d = d(i);
        boolean z3 = this.d;
        int i6 = 1;
        r11 = true;
        boolean z4 = true;
        switch (d) {
            case 1:
                uub.h(wtb.d6, g98Var.getResourceProvider(), view);
                ((c98) view).updateColors();
                return;
            case 2:
                frb frbVar = (frb) view;
                frbVar.setFixedSize(0);
                if (i == z88Var.S) {
                    if (z3) {
                        if (g98Var.a) {
                            i3 = 2131752400;
                        } else {
                            i3 = 2131743393;
                        }
                        M0 = of6.M0(i3, null);
                    } else {
                        if (g98Var.a) {
                            i2 = 2131752284;
                        } else {
                            i2 = 2131743375;
                        }
                        M0 = of6.M0(i2, null);
                    }
                    frbVar.setText(ol.E2(ol.O2(M0, -1, 0, new q88(this, z3 ? 1 : 0), null), true));
                    return;
                } else if (i == z88Var.a0) {
                    frbVar.setText("");
                    frbVar.setFixedSize(12);
                    return;
                } else if (i == z88Var.h0) {
                    frbVar.setText(of6.M0(2131743381, null));
                    return;
                } else {
                    return;
                }
            case 3:
                ((y88) view).updateColors();
                return;
            case 4:
            case 5:
            case 9:
            default:
                return;
            case 6:
                pqb pqbVar = (pqb) view;
                pqbVar.updateColors();
                uub.h(wtb.d6, g98Var.getResourceProvider(), pqbVar);
                pqbVar.updateColors();
                if (i == z88Var.W) {
                    if (g98Var.a) {
                        i4 = 2131752286;
                    } else {
                        i4 = 2131743378;
                    }
                    pqbVar.k(of6.M0(i4, null), false);
                    return;
                }
                return;
            case 7:
                fj5 fj5Var = (fj5) view;
                if (i == z88Var.b0) {
                    fj5Var.c(of6.M0(2131743382, null), false);
                }
                uub.h(wtb.d6, g98Var.getResourceProvider(), fj5Var);
                return;
            case 8:
                m88 m88Var = (m88) view;
                int i7 = i - z88Var.c0;
                if (i7 >= 0 && i7 < arrayList.size()) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(i7);
                    m88Var.a(i7, tL_starGiftUnique);
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = z88Var.r;
                    if ((tL_emojiStatusCollectible != null && tL_emojiStatusCollectible.collectible_id == tL_starGiftUnique.id) || ((tL_peerColorCollectible = z88Var.s) != null && tL_peerColorCollectible.collectible_id == tL_starGiftUnique.id)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    m88Var.b(z, false);
                    m88Var.d.invalidate();
                    return;
                }
                return;
            case 10:
                z88Var.G = view;
                f98 f98Var = z88Var.F;
                arrayList2.clear();
                hashMap.clear();
                i5 = ((e) g98Var).currentAccount;
                ArrayList arrayList3 = b3b.v(i5, false).I;
                arrayList2.add(of6.M0(2131749884, null));
                int i8 = 0;
                int i9 = 0;
                while (i8 < arrayList3.size()) {
                    TL_stars.StarGift starGift = (TL_stars.StarGift) arrayList3.get(i8);
                    if ((!z3 || (z3 == i6 && starGift.peer_color_available)) && starGift.availability_resale > 0) {
                        if (z88Var.L == starGift) {
                            i9 = arrayList2.size();
                        }
                        hashMap.put(Integer.valueOf(arrayList2.size()), starGift);
                        TextPaint textPaint = new TextPaint(i6);
                        textPaint.setTextSize(ol.M(14.0f));
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
                        om omVar = new om(starGift.getDocument(), textPaint.getFontMetricsInt());
                        omVar.size = ol.M(14.0f);
                        spannableStringBuilder.setSpan(omVar, 0, 1, 33);
                        spannableStringBuilder.append(starGift.title);
                        arrayList2.add(spannableStringBuilder);
                    }
                    i8++;
                    i6 = 1;
                }
                r88 r88Var = new r88(this, (byte) 0);
                ArrayList arrayList4 = f98Var.f;
                if (f98Var.L == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                f98Var.L = 0;
                f98Var.h = r88Var;
                arrayList4.clear();
                arrayList4.addAll(arrayList2);
                f98Var.c.f();
                f98Var.a(i9, z2);
                z88Var.l(f98Var);
                view.post(new o88(z88Var, (byte) 2));
                return;
            case 11:
                ((x88) view).updateColors();
                return;
            case 12:
                a15 a15Var = (a15) view;
                int i10 = i - z88Var.c0;
                if (z88Var.K != null && i10 >= 0 && i10 < arrayList.size()) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(i10);
                    a15Var.h(tL_starGiftUnique2, false, false, false, true, false);
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = z88Var.r;
                    if ((tL_emojiStatusCollectible2 == null || tL_emojiStatusCollectible2.collectible_id != tL_starGiftUnique2.id) && ((tL_peerColorCollectible2 = z88Var.s) == null || tL_peerColorCollectible2.collectible_id != tL_starGiftUnique2.id)) {
                        z4 = false;
                    }
                    a15Var.f(z4, false);
                    return;
                }
                return;
        }
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        int i2;
        rtb rtbVar;
        y88 y88Var;
        rtb rtbVar2;
        rtb rtbVar3;
        rtb rtbVar4;
        int i3;
        rtb rtbVar5;
        z88 z88Var = this.e;
        g98 g98Var = z88Var.q0;
        switch (i) {
            case 1:
                Context context = z88Var.getContext();
                i2 = ((e) g98Var).currentAccount;
                rtbVar = ((e) g98Var).resourceProvider;
                c98 c98Var = new c98(this.d ? 1 : 0, i2, rtbVar, context);
                z88Var.f = c98Var;
                uub.h(wtb.d6, g98Var.getResourceProvider(), c98Var);
                c98Var.a(z88Var.h, false);
                c98Var.setOnColorClick(new r88(this, (byte) 1));
                y88Var = c98Var;
                break;
            case 2:
            default:
                y88Var = new frb(z88Var.getContext(), g98Var.getResourceProvider());
                break;
            case 3:
                y88 y88Var2 = new y88(z88Var, z88Var.getContext());
                z88Var.E = y88Var2;
                y88Var2.b(false);
                y88Var = y88Var2;
                break;
            case 4:
                View h82Var = new h82(z88Var.getContext(), (byte) 18);
                h82Var.setTag(-33024);
                y88Var = h82Var;
                break;
            case 5:
                View view = new View(z88Var.getContext());
                view.setTag(-33024);
                y88Var = view;
                break;
            case 6:
                View pqbVar = new pqb(z88Var.getContext(), g98Var.getResourceProvider());
                uub.h(wtb.d6, g98Var.getResourceProvider(), pqbVar);
                y88Var = pqbVar;
                break;
            case 7:
                Context context2 = z88Var.getContext();
                rtbVar2 = ((e) g98Var).resourceProvider;
                View fj5Var = new fj5(context2, rtbVar2);
                uub.h(wtb.d6, g98Var.getResourceProvider(), fj5Var);
                y88Var = fj5Var;
                break;
            case 8:
                Context context3 = z88Var.getContext();
                rtbVar3 = ((e) g98Var).resourceProvider;
                View m88Var = new m88(rtbVar3, context3, false);
                m88Var.setTag(-33024);
                y88Var = m88Var;
                break;
            case 9:
                Context context4 = this.c;
                rtbVar4 = ((e) g98Var).resourceProvider;
                kn4 kn4Var = new kn4(context4, rtbVar4);
                kn4Var.setIsSingleCell(true);
                kn4Var.setViewType(35);
                kn4Var.setTag(-33024);
                y88Var = kn4Var;
                break;
            case 10:
                View h82Var2 = new h82(z88Var.getContext(), (byte) 19);
                h82Var2.setTag(-33024);
                y88Var = h82Var2;
                break;
            case 11:
                y88Var = new x88(z88Var, z88Var.getContext());
                break;
            case 12:
                Context context5 = z88Var.getContext();
                i3 = ((e) g98Var).currentAccount;
                rtbVar5 = ((e) g98Var).resourceProvider;
                View a15Var = new a15(i3, rtbVar5, context5);
                a15Var.setTag(-33024);
                y88Var = a15Var;
                break;
        }
        return new od9(y88Var);
    }

    @Override
    public final void y(od9 od9Var) {
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible2;
        z88 z88Var = this.e;
        ArrayList arrayList = z88Var.m0;
        int i = od9Var.f;
        View view = od9Var.a;
        if (i == 10) {
            z88Var.G = view;
            view.post(new o88(z88Var, (byte) 2));
            return;
        }
        boolean z = true;
        if (i == 8) {
            m88 m88Var = (m88) view;
            int b = od9Var.b() - z88Var.c0;
            if (b >= 0 && b < arrayList.size()) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(b);
                m88Var.a(b, tL_starGiftUnique);
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = z88Var.r;
                if ((tL_emojiStatusCollectible == null || tL_emojiStatusCollectible.collectible_id != tL_starGiftUnique.id) && ((tL_peerColorCollectible2 = z88Var.s) == null || tL_peerColorCollectible2.collectible_id != tL_starGiftUnique.id)) {
                    z = false;
                }
                m88Var.b(z, false);
            }
        } else if (i == 12) {
            a15 a15Var = (a15) view;
            int b2 = od9Var.b() - z88Var.c0;
            if (z88Var.K != null && b2 >= 0 && b2 < arrayList.size()) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(b2);
                a15Var.h(tL_starGiftUnique2, false, false, false, true, false);
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = z88Var.r;
                if ((tL_emojiStatusCollectible2 == null || tL_emojiStatusCollectible2.collectible_id != tL_starGiftUnique2.id) && ((tL_peerColorCollectible = z88Var.s) == null || tL_peerColorCollectible.collectible_id != tL_starGiftUnique2.id)) {
                    z = false;
                }
                a15Var.f(z, false);
            }
        }
    }
}
