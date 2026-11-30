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
public final class s58 extends k99 {
    public final Context c;
    public final boolean d;
    public final z58 e;

    public s58(z58 z58Var, Context context, int i) {
        this.e = z58Var;
        this.c = context;
        this.d = i;
    }

    @Override
    public final boolean D(na9 na9Var) {
        int i = na9Var.f;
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
        z58 z58Var = this.e;
        if (i != z58Var.S && i != z58Var.h0 && i != z58Var.U && i != z58Var.a0) {
            if (i == z58Var.R) {
                return 1;
            }
            if (i == z58Var.T) {
                return 3;
            }
            if (i == z58Var.V) {
                return 5;
            }
            if (i == z58Var.W) {
                return 6;
            }
            if (i == z58Var.i0) {
                return 10;
            }
            if (i == z58Var.j0) {
                return 11;
            }
            if (i == z58Var.b0) {
                return 7;
            }
            if (i >= z58Var.c0 && i < z58Var.d0) {
                if (z58Var.L == null) {
                    return 8;
                }
                return 12;
            } else if (i >= z58Var.e0 && i < z58Var.f0) {
                return 9;
            } else {
                if (i == z58Var.l0 - 1 || i == z58Var.k0) {
                    return 4;
                }
                return 2;
            }
        }
        return 2;
    }

    @Override
    public final void t(na9 na9Var, int i) {
        int i2;
        String M0;
        int i3;
        int i4;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible;
        boolean z;
        int i5;
        boolean z2;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible2;
        View view = na9Var.a;
        z58 z58Var = this.e;
        HashMap hashMap = z58Var.N;
        ArrayList arrayList = z58Var.m0;
        g68 g68Var = z58Var.q0;
        ArrayList arrayList2 = z58Var.M;
        int d = d(i);
        boolean z3 = this.d;
        int i6 = 1;
        r11 = true;
        boolean z4 = true;
        switch (d) {
            case 1:
                nrb.h(pqb.d6, g68Var.getResourceProvider(), view);
                ((c68) view).updateColors();
                return;
            case 2:
                xnb xnbVar = (xnb) view;
                xnbVar.setFixedSize(0);
                if (i == z58Var.S) {
                    if (z3) {
                        if (g68Var.a) {
                            i3 = 2131752400;
                        } else {
                            i3 = 2131743399;
                        }
                        M0 = sc6.M0(i3, null);
                    } else {
                        if (g68Var.a) {
                            i2 = 2131752284;
                        } else {
                            i2 = 2131743381;
                        }
                        M0 = sc6.M0(i2, null);
                    }
                    xnbVar.setText(gl.E2(gl.O2(M0, -1, 0, new q58(this, z3 ? 1 : 0), null), true));
                    return;
                } else if (i == z58Var.a0) {
                    xnbVar.setText("");
                    xnbVar.setFixedSize(12);
                    return;
                } else if (i == z58Var.h0) {
                    xnbVar.setText(sc6.M0(2131743387, null));
                    return;
                } else {
                    return;
                }
            case 3:
                ((y58) view).updateColors();
                return;
            case 4:
            case 5:
            case 9:
            default:
                return;
            case 6:
                hnb hnbVar = (hnb) view;
                hnbVar.updateColors();
                nrb.h(pqb.d6, g68Var.getResourceProvider(), hnbVar);
                hnbVar.updateColors();
                if (i == z58Var.W) {
                    if (g68Var.a) {
                        i4 = 2131752286;
                    } else {
                        i4 = 2131743384;
                    }
                    hnbVar.k(sc6.M0(i4, null), false);
                    return;
                }
                return;
            case 7:
                kg5 kg5Var = (kg5) view;
                if (i == z58Var.b0) {
                    kg5Var.c(sc6.M0(2131743388, null), false);
                }
                nrb.h(pqb.d6, g68Var.getResourceProvider(), kg5Var);
                return;
            case 8:
                m58 m58Var = (m58) view;
                int i7 = i - z58Var.c0;
                if (i7 >= 0 && i7 < arrayList.size()) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(i7);
                    m58Var.a(i7, tL_starGiftUnique);
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = z58Var.r;
                    if ((tL_emojiStatusCollectible != null && tL_emojiStatusCollectible.collectible_id == tL_starGiftUnique.id) || ((tL_peerColorCollectible = z58Var.s) != null && tL_peerColorCollectible.collectible_id == tL_starGiftUnique.id)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    m58Var.b(z, false);
                    m58Var.d.invalidate();
                    return;
                }
                return;
            case 10:
                z58Var.G = view;
                f68 f68Var = z58Var.F;
                arrayList2.clear();
                hashMap.clear();
                i5 = ((e) g68Var).currentAccount;
                ArrayList arrayList3 = wza.v(i5, false).I;
                arrayList2.add(sc6.M0(2131749884, null));
                int i8 = 0;
                int i9 = 0;
                while (i8 < arrayList3.size()) {
                    TL_stars.StarGift starGift = (TL_stars.StarGift) arrayList3.get(i8);
                    if ((!z3 || (z3 == i6 && starGift.peer_color_available)) && starGift.availability_resale > 0) {
                        if (z58Var.L == starGift) {
                            i9 = arrayList2.size();
                        }
                        hashMap.put(Integer.valueOf(arrayList2.size()), starGift);
                        TextPaint textPaint = new TextPaint(i6);
                        textPaint.setTextSize(gl.M(14.0f));
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
                        gm gmVar = new gm(starGift.getDocument(), textPaint.getFontMetricsInt());
                        gmVar.size = gl.M(14.0f);
                        spannableStringBuilder.setSpan(gmVar, 0, 1, 33);
                        spannableStringBuilder.append(starGift.title);
                        arrayList2.add(spannableStringBuilder);
                    }
                    i8++;
                    i6 = 1;
                }
                r58 r58Var = new r58(this, (byte) 0);
                ArrayList arrayList4 = f68Var.f;
                if (f68Var.L == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                f68Var.L = 0;
                f68Var.h = r58Var;
                arrayList4.clear();
                arrayList4.addAll(arrayList2);
                f68Var.c.f();
                f68Var.a(i9, z2);
                z58Var.l(f68Var);
                view.post(new o58(z58Var, (byte) 2));
                return;
            case 11:
                ((x58) view).updateColors();
                return;
            case 12:
                py4 py4Var = (py4) view;
                int i10 = i - z58Var.c0;
                if (z58Var.K != null && i10 >= 0 && i10 < arrayList.size()) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(i10);
                    py4Var.h(tL_starGiftUnique2, false, false, false, true, false);
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = z58Var.r;
                    if ((tL_emojiStatusCollectible2 == null || tL_emojiStatusCollectible2.collectible_id != tL_starGiftUnique2.id) && ((tL_peerColorCollectible2 = z58Var.s) == null || tL_peerColorCollectible2.collectible_id != tL_starGiftUnique2.id)) {
                        z4 = false;
                    }
                    py4Var.f(z4, false);
                    return;
                }
                return;
        }
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        int i2;
        kqb kqbVar;
        y58 y58Var;
        kqb kqbVar2;
        kqb kqbVar3;
        kqb kqbVar4;
        int i3;
        kqb kqbVar5;
        z58 z58Var = this.e;
        g68 g68Var = z58Var.q0;
        switch (i) {
            case 1:
                Context context = z58Var.getContext();
                i2 = ((e) g68Var).currentAccount;
                kqbVar = ((e) g68Var).resourceProvider;
                c68 c68Var = new c68(this.d ? 1 : 0, i2, kqbVar, context);
                z58Var.f = c68Var;
                nrb.h(pqb.d6, g68Var.getResourceProvider(), c68Var);
                c68Var.a(z58Var.h, false);
                c68Var.setOnColorClick(new r58(this, (byte) 1));
                y58Var = c68Var;
                break;
            case 2:
            default:
                y58Var = new xnb(z58Var.getContext(), g68Var.getResourceProvider());
                break;
            case 3:
                y58 y58Var2 = new y58(z58Var, z58Var.getContext());
                z58Var.E = y58Var2;
                y58Var2.b(false);
                y58Var = y58Var2;
                break;
            case 4:
                View z62Var = new z62(z58Var.getContext(), (byte) 18);
                z62Var.setTag(-33024);
                y58Var = z62Var;
                break;
            case 5:
                View view = new View(z58Var.getContext());
                view.setTag(-33024);
                y58Var = view;
                break;
            case 6:
                View hnbVar = new hnb(z58Var.getContext(), g68Var.getResourceProvider());
                nrb.h(pqb.d6, g68Var.getResourceProvider(), hnbVar);
                y58Var = hnbVar;
                break;
            case 7:
                Context context2 = z58Var.getContext();
                kqbVar2 = ((e) g68Var).resourceProvider;
                View kg5Var = new kg5(context2, kqbVar2);
                nrb.h(pqb.d6, g68Var.getResourceProvider(), kg5Var);
                y58Var = kg5Var;
                break;
            case 8:
                Context context3 = z58Var.getContext();
                kqbVar3 = ((e) g68Var).resourceProvider;
                View m58Var = new m58(kqbVar3, context3, false);
                m58Var.setTag(-33024);
                y58Var = m58Var;
                break;
            case 9:
                Context context4 = this.c;
                kqbVar4 = ((e) g68Var).resourceProvider;
                pl4 pl4Var = new pl4(context4, kqbVar4);
                pl4Var.setIsSingleCell(true);
                pl4Var.setViewType(35);
                pl4Var.setTag(-33024);
                y58Var = pl4Var;
                break;
            case 10:
                View z62Var2 = new z62(z58Var.getContext(), (byte) 19);
                z62Var2.setTag(-33024);
                y58Var = z62Var2;
                break;
            case 11:
                y58Var = new x58(z58Var, z58Var.getContext());
                break;
            case 12:
                Context context5 = z58Var.getContext();
                i3 = ((e) g68Var).currentAccount;
                kqbVar5 = ((e) g68Var).resourceProvider;
                View py4Var = new py4(i3, kqbVar5, context5);
                py4Var.setTag(-33024);
                y58Var = py4Var;
                break;
        }
        return new na9(y58Var);
    }

    @Override
    public final void y(na9 na9Var) {
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible2;
        z58 z58Var = this.e;
        ArrayList arrayList = z58Var.m0;
        int i = na9Var.f;
        View view = na9Var.a;
        if (i == 10) {
            z58Var.G = view;
            view.post(new o58(z58Var, (byte) 2));
            return;
        }
        boolean z = true;
        if (i == 8) {
            m58 m58Var = (m58) view;
            int b = na9Var.b() - z58Var.c0;
            if (b >= 0 && b < arrayList.size()) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(b);
                m58Var.a(b, tL_starGiftUnique);
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = z58Var.r;
                if ((tL_emojiStatusCollectible == null || tL_emojiStatusCollectible.collectible_id != tL_starGiftUnique.id) && ((tL_peerColorCollectible2 = z58Var.s) == null || tL_peerColorCollectible2.collectible_id != tL_starGiftUnique.id)) {
                    z = false;
                }
                m58Var.b(z, false);
            }
        } else if (i == 12) {
            py4 py4Var = (py4) view;
            int b2 = na9Var.b() - z58Var.c0;
            if (z58Var.K != null && b2 >= 0 && b2 < arrayList.size()) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(b2);
                py4Var.h(tL_starGiftUnique2, false, false, false, true, false);
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = z58Var.r;
                if ((tL_emojiStatusCollectible2 == null || tL_emojiStatusCollectible2.collectible_id != tL_starGiftUnique2.id) && ((tL_peerColorCollectible = z58Var.s) == null || tL_peerColorCollectible.collectible_id != tL_starGiftUnique2.id)) {
                    z = false;
                }
                py4Var.f(z, false);
            }
        }
    }
}
