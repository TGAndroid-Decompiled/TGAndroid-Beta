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
public final class fc8 extends jf9 {
    public final Context c;
    public final boolean d;
    public final mc8 e;

    public fc8(mc8 mc8Var, Context context, int i) {
        this.e = mc8Var;
        this.c = context;
        this.d = i;
    }

    @Override
    public final boolean D(kg9 kg9Var) {
        int i = kg9Var.f;
        if (i != 3 && i != 6 && i != 8 && i != 12) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        return this.e.o0;
    }

    @Override
    public final int d(int i) {
        mc8 mc8Var = this.e;
        if (i != mc8Var.V && i != mc8Var.k0 && i != mc8Var.a0 && i != mc8Var.d0) {
            if (i == mc8Var.U) {
                return 1;
            }
            if (i == mc8Var.W) {
                return 3;
            }
            if (i == mc8Var.b0) {
                return 5;
            }
            if (i == mc8Var.c0) {
                return 6;
            }
            if (i == mc8Var.l0) {
                return 10;
            }
            if (i == mc8Var.m0) {
                return 11;
            }
            if (i == mc8Var.e0) {
                return 7;
            }
            if (i >= mc8Var.f0 && i < mc8Var.g0) {
                if (mc8Var.O == null) {
                    return 8;
                }
                return 12;
            } else if (i >= mc8Var.h0 && i < mc8Var.i0) {
                return 9;
            } else {
                if (i == mc8Var.o0 - 1 || i == mc8Var.n0) {
                    return 4;
                }
                return 2;
            }
        }
        return 2;
    }

    @Override
    public final void t(kg9 kg9Var, int i) {
        int i2;
        String M0;
        int i3;
        int i4;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible;
        boolean z;
        int i5;
        boolean z2;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible2;
        View view = kg9Var.a;
        mc8 mc8Var = this.e;
        HashMap hashMap = mc8Var.Q;
        ArrayList arrayList = mc8Var.p0;
        uc8 uc8Var = mc8Var.t0;
        ArrayList arrayList2 = mc8Var.P;
        int d = d(i);
        boolean z3 = this.d;
        int i6 = 1;
        r11 = true;
        boolean z4 = true;
        switch (d) {
            case 1:
                cke.h(aje.X5, uc8Var.getResourceProvider(), view);
                ((pc8) view).updateColors();
                return;
            case 2:
                jge jgeVar = (jge) view;
                jgeVar.setFixedSize(0);
                if (i == mc8Var.V) {
                    if (z3) {
                        if (uc8Var.a) {
                            i3 = 2131752367;
                        } else {
                            i3 = 2131743201;
                        }
                        M0 = ki6.M0(i3, null);
                    } else {
                        if (uc8Var.a) {
                            i2 = 2131752251;
                        } else {
                            i2 = 2131743183;
                        }
                        M0 = ki6.M0(i2, null);
                    }
                    jgeVar.setText(nm.I2(nm.S2(M0, -1, 0, new dc8(this, z3 ? 1 : 0), null), true));
                    return;
                } else if (i == mc8Var.d0) {
                    jgeVar.setText("");
                    jgeVar.setFixedSize(12);
                    return;
                } else if (i == mc8Var.k0) {
                    jgeVar.setText(ki6.M0(2131743189, null));
                    return;
                } else {
                    return;
                }
            case 3:
                ((lc8) view).updateColors();
                return;
            case 4:
            case 5:
            case 9:
            default:
                return;
            case 6:
                tfe tfeVar = (tfe) view;
                tfeVar.updateColors();
                cke.h(aje.X5, uc8Var.getResourceProvider(), tfeVar);
                tfeVar.updateColors();
                if (i == mc8Var.c0) {
                    if (uc8Var.a) {
                        i4 = 2131752253;
                    } else {
                        i4 = 2131743186;
                    }
                    tfeVar.k(ki6.M0(i4, null), false);
                    return;
                }
                return;
            case 7:
                zl5 zl5Var = (zl5) view;
                if (i == mc8Var.e0) {
                    zl5Var.c(ki6.M0(2131743190, null), false);
                }
                cke.h(aje.X5, uc8Var.getResourceProvider(), zl5Var);
                return;
            case 8:
                zb8 zb8Var = (zb8) view;
                int i7 = i - mc8Var.f0;
                if (i7 >= 0 && i7 < arrayList.size()) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(i7);
                    zb8Var.a(i7, tL_starGiftUnique);
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = mc8Var.r;
                    if ((tL_emojiStatusCollectible != null && tL_emojiStatusCollectible.collectible_id == tL_starGiftUnique.id) || ((tL_peerColorCollectible = mc8Var.s) != null && tL_peerColorCollectible.collectible_id == tL_starGiftUnique.id)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    zb8Var.b(z, false);
                    zb8Var.d.invalidate();
                    return;
                }
                return;
            case 10:
                mc8Var.J = view;
                tc8 tc8Var = mc8Var.I;
                arrayList2.clear();
                hashMap.clear();
                i5 = ((e) uc8Var).currentAccount;
                ArrayList arrayList3 = o5b.v(i5, false).I;
                arrayList2.add(ki6.M0(2131749812, null));
                int i8 = 0;
                int i9 = 0;
                while (i8 < arrayList3.size()) {
                    TL_stars.StarGift starGift = (TL_stars.StarGift) arrayList3.get(i8);
                    if ((!z3 || (z3 == i6 && starGift.peer_color_available)) && starGift.availability_resale > 0) {
                        if (mc8Var.O == starGift) {
                            i9 = arrayList2.size();
                        }
                        hashMap.put(Integer.valueOf(arrayList2.size()), starGift);
                        TextPaint textPaint = new TextPaint(i6);
                        textPaint.setTextSize(nm.M(14.0f));
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
                        nn nnVar = new nn(starGift.getDocument(), textPaint.getFontMetricsInt());
                        nnVar.size = nm.M(14.0f);
                        spannableStringBuilder.setSpan(nnVar, 0, 1, 33);
                        spannableStringBuilder.append(starGift.title);
                        arrayList2.add(spannableStringBuilder);
                    }
                    i8++;
                    i6 = 1;
                }
                ec8 ec8Var = new ec8(this, (byte) 0);
                ArrayList arrayList4 = tc8Var.f;
                if (tc8Var.O == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                tc8Var.O = 0;
                tc8Var.h = ec8Var;
                arrayList4.clear();
                arrayList4.addAll(arrayList2);
                tc8Var.c.f();
                tc8Var.a(i9, z2);
                mc8Var.l(tc8Var);
                view.post(new bc8(mc8Var, (byte) 2));
                return;
            case 11:
                ((kc8) view).updateColors();
                return;
            case 12:
                p45 p45Var = (p45) view;
                int i10 = i - mc8Var.f0;
                if (mc8Var.N != null && i10 >= 0 && i10 < arrayList.size()) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(i10);
                    p45Var.h(tL_starGiftUnique2, false, false, false, true, false);
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = mc8Var.r;
                    if ((tL_emojiStatusCollectible2 == null || tL_emojiStatusCollectible2.collectible_id != tL_starGiftUnique2.id) && ((tL_peerColorCollectible2 = mc8Var.s) == null || tL_peerColorCollectible2.collectible_id != tL_starGiftUnique2.id)) {
                        z4 = false;
                    }
                    p45Var.f(z4, false);
                    return;
                }
                return;
        }
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        int i2;
        wie wieVar;
        lc8 lc8Var;
        wie wieVar2;
        wie wieVar3;
        wie wieVar4;
        int i3;
        wie wieVar5;
        mc8 mc8Var = this.e;
        uc8 uc8Var = mc8Var.t0;
        switch (i) {
            case 1:
                Context context = mc8Var.getContext();
                i2 = ((e) uc8Var).currentAccount;
                wieVar = ((e) uc8Var).resourceProvider;
                pc8 pc8Var = new pc8(this.d ? 1 : 0, i2, wieVar, context);
                mc8Var.f = pc8Var;
                cke.h(aje.X5, uc8Var.getResourceProvider(), pc8Var);
                pc8Var.a(mc8Var.h, false);
                pc8Var.setOnColorClick(new ec8(this, (byte) 1));
                lc8Var = pc8Var;
                break;
            case 2:
            default:
                lc8Var = new jge(mc8Var.getContext(), uc8Var.getResourceProvider());
                break;
            case 3:
                lc8 lc8Var2 = new lc8(mc8Var, mc8Var.getContext());
                mc8Var.H = lc8Var2;
                lc8Var2.b(false);
                lc8Var = lc8Var2;
                break;
            case 4:
                View g82Var = new g82(mc8Var.getContext(), (byte) 19);
                g82Var.setTag(-33024);
                lc8Var = g82Var;
                break;
            case 5:
                View view = new View(mc8Var.getContext());
                view.setTag(-33024);
                lc8Var = view;
                break;
            case 6:
                View tfeVar = new tfe(mc8Var.getContext(), uc8Var.getResourceProvider());
                cke.h(aje.X5, uc8Var.getResourceProvider(), tfeVar);
                lc8Var = tfeVar;
                break;
            case 7:
                Context context2 = mc8Var.getContext();
                wieVar2 = ((e) uc8Var).resourceProvider;
                View zl5Var = new zl5(context2, wieVar2);
                cke.h(aje.X5, uc8Var.getResourceProvider(), zl5Var);
                lc8Var = zl5Var;
                break;
            case 8:
                Context context3 = mc8Var.getContext();
                wieVar3 = ((e) uc8Var).resourceProvider;
                View zb8Var = new zb8(wieVar3, context3, false);
                zb8Var.setTag(-33024);
                lc8Var = zb8Var;
                break;
            case 9:
                Context context4 = this.c;
                wieVar4 = ((e) uc8Var).resourceProvider;
                kp4 kp4Var = new kp4(context4, wieVar4);
                kp4Var.setIsSingleCell(true);
                kp4Var.setViewType(35);
                kp4Var.setTag(-33024);
                lc8Var = kp4Var;
                break;
            case 10:
                View g82Var2 = new g82(mc8Var.getContext(), (byte) 20);
                g82Var2.setTag(-33024);
                lc8Var = g82Var2;
                break;
            case 11:
                lc8Var = new kc8(mc8Var, mc8Var.getContext());
                break;
            case 12:
                Context context5 = mc8Var.getContext();
                i3 = ((e) uc8Var).currentAccount;
                wieVar5 = ((e) uc8Var).resourceProvider;
                View p45Var = new p45(i3, wieVar5, context5);
                p45Var.setTag(-33024);
                lc8Var = p45Var;
                break;
        }
        return new kg9(lc8Var);
    }

    @Override
    public final void y(kg9 kg9Var) {
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible2;
        mc8 mc8Var = this.e;
        ArrayList arrayList = mc8Var.p0;
        int i = kg9Var.f;
        View view = kg9Var.a;
        if (i == 10) {
            mc8Var.J = view;
            view.post(new bc8(mc8Var, (byte) 2));
            return;
        }
        boolean z = true;
        if (i == 8) {
            zb8 zb8Var = (zb8) view;
            int b = kg9Var.b() - mc8Var.f0;
            if (b >= 0 && b < arrayList.size()) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(b);
                zb8Var.a(b, tL_starGiftUnique);
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = mc8Var.r;
                if ((tL_emojiStatusCollectible == null || tL_emojiStatusCollectible.collectible_id != tL_starGiftUnique.id) && ((tL_peerColorCollectible2 = mc8Var.s) == null || tL_peerColorCollectible2.collectible_id != tL_starGiftUnique.id)) {
                    z = false;
                }
                zb8Var.b(z, false);
            }
        } else if (i == 12) {
            p45 p45Var = (p45) view;
            int b2 = kg9Var.b() - mc8Var.f0;
            if (mc8Var.N != null && b2 >= 0 && b2 < arrayList.size()) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(b2);
                p45Var.h(tL_starGiftUnique2, false, false, false, true, false);
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = mc8Var.r;
                if ((tL_emojiStatusCollectible2 == null || tL_emojiStatusCollectible2.collectible_id != tL_starGiftUnique2.id) && ((tL_peerColorCollectible = mc8Var.s) == null || tL_peerColorCollectible.collectible_id != tL_starGiftUnique2.id)) {
                    z = false;
                }
                p45Var.f(z, false);
            }
        }
    }
}
