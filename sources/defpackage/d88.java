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
public final class d88 extends tb9 {
    public final Context c;
    public final boolean d;
    public final k88 e;

    public d88(k88 k88Var, Context context, int i) {
        this.e = k88Var;
        this.c = context;
        this.d = i;
    }

    @Override
    public final boolean D(zc9 zc9Var) {
        int i = zc9Var.f;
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
        k88 k88Var = this.e;
        if (i != k88Var.S && i != k88Var.h0 && i != k88Var.U && i != k88Var.a0) {
            if (i == k88Var.R) {
                return 1;
            }
            if (i == k88Var.T) {
                return 3;
            }
            if (i == k88Var.V) {
                return 5;
            }
            if (i == k88Var.W) {
                return 6;
            }
            if (i == k88Var.i0) {
                return 10;
            }
            if (i == k88Var.j0) {
                return 11;
            }
            if (i == k88Var.b0) {
                return 7;
            }
            if (i >= k88Var.c0 && i < k88Var.d0) {
                if (k88Var.L == null) {
                    return 8;
                }
                return 12;
            } else if (i >= k88Var.e0 && i < k88Var.f0) {
                return 9;
            } else {
                if (i == k88Var.l0 - 1 || i == k88Var.k0) {
                    return 4;
                }
                return 2;
            }
        }
        return 2;
    }

    @Override
    public final void t(zc9 zc9Var, int i) {
        int i2;
        String M0;
        int i3;
        int i4;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible;
        boolean z;
        int i5;
        boolean z2;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible2;
        View view = zc9Var.a;
        k88 k88Var = this.e;
        HashMap hashMap = k88Var.N;
        ArrayList arrayList = k88Var.m0;
        r88 r88Var = k88Var.q0;
        ArrayList arrayList2 = k88Var.M;
        int d = d(i);
        boolean z3 = this.d;
        int i6 = 1;
        r11 = true;
        boolean z4 = true;
        switch (d) {
            case 1:
                cub.h(etb.d6, r88Var.getResourceProvider(), view);
                ((n88) view).updateColors();
                return;
            case 2:
                nqb nqbVar = (nqb) view;
                nqbVar.setFixedSize(0);
                if (i == k88Var.S) {
                    if (z3) {
                        if (r88Var.a) {
                            i3 = 2131752400;
                        } else {
                            i3 = 2131743397;
                        }
                        M0 = ue6.M0(i3, null);
                    } else {
                        if (r88Var.a) {
                            i2 = 2131752284;
                        } else {
                            i2 = 2131743379;
                        }
                        M0 = ue6.M0(i2, null);
                    }
                    nqbVar.setText(gl.E2(gl.O2(M0, -1, 0, new b88(this, z3 ? 1 : 0), null), true));
                    return;
                } else if (i == k88Var.a0) {
                    nqbVar.setText("");
                    nqbVar.setFixedSize(12);
                    return;
                } else if (i == k88Var.h0) {
                    nqbVar.setText(ue6.M0(2131743385, null));
                    return;
                } else {
                    return;
                }
            case 3:
                ((j88) view).updateColors();
                return;
            case 4:
            case 5:
            case 9:
            default:
                return;
            case 6:
                xpb xpbVar = (xpb) view;
                xpbVar.updateColors();
                cub.h(etb.d6, r88Var.getResourceProvider(), xpbVar);
                xpbVar.updateColors();
                if (i == k88Var.W) {
                    if (r88Var.a) {
                        i4 = 2131752286;
                    } else {
                        i4 = 2131743382;
                    }
                    xpbVar.k(ue6.M0(i4, null), false);
                    return;
                }
                return;
            case 7:
                li5 li5Var = (li5) view;
                if (i == k88Var.b0) {
                    li5Var.c(ue6.M0(2131743386, null), false);
                }
                cub.h(etb.d6, r88Var.getResourceProvider(), li5Var);
                return;
            case 8:
                x78 x78Var = (x78) view;
                int i7 = i - k88Var.c0;
                if (i7 >= 0 && i7 < arrayList.size()) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(i7);
                    x78Var.a(i7, tL_starGiftUnique);
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = k88Var.r;
                    if ((tL_emojiStatusCollectible != null && tL_emojiStatusCollectible.collectible_id == tL_starGiftUnique.id) || ((tL_peerColorCollectible = k88Var.s) != null && tL_peerColorCollectible.collectible_id == tL_starGiftUnique.id)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    x78Var.b(z, false);
                    x78Var.d.invalidate();
                    return;
                }
                return;
            case 10:
                k88Var.G = view;
                q88 q88Var = k88Var.F;
                arrayList2.clear();
                hashMap.clear();
                i5 = ((e) r88Var).currentAccount;
                ArrayList arrayList3 = j2b.v(i5, false).I;
                arrayList2.add(ue6.M0(2131749884, null));
                int i8 = 0;
                int i9 = 0;
                while (i8 < arrayList3.size()) {
                    TL_stars.StarGift starGift = (TL_stars.StarGift) arrayList3.get(i8);
                    if ((!z3 || (z3 == i6 && starGift.peer_color_available)) && starGift.availability_resale > 0) {
                        if (k88Var.L == starGift) {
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
                c88 c88Var = new c88(this, (byte) 0);
                ArrayList arrayList4 = q88Var.f;
                if (q88Var.L == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                q88Var.L = 0;
                q88Var.h = c88Var;
                arrayList4.clear();
                arrayList4.addAll(arrayList2);
                q88Var.c.f();
                q88Var.a(i9, z2);
                k88Var.l(q88Var);
                view.post(new z78(k88Var, (byte) 2));
                return;
            case 11:
                ((i88) view).updateColors();
                return;
            case 12:
                g05 g05Var = (g05) view;
                int i10 = i - k88Var.c0;
                if (k88Var.K != null && i10 >= 0 && i10 < arrayList.size()) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(i10);
                    g05Var.h(tL_starGiftUnique2, false, false, false, true, false);
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = k88Var.r;
                    if ((tL_emojiStatusCollectible2 == null || tL_emojiStatusCollectible2.collectible_id != tL_starGiftUnique2.id) && ((tL_peerColorCollectible2 = k88Var.s) == null || tL_peerColorCollectible2.collectible_id != tL_starGiftUnique2.id)) {
                        z4 = false;
                    }
                    g05Var.f(z4, false);
                    return;
                }
                return;
        }
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
        int i2;
        atb atbVar;
        j88 j88Var;
        atb atbVar2;
        atb atbVar3;
        atb atbVar4;
        int i3;
        atb atbVar5;
        k88 k88Var = this.e;
        r88 r88Var = k88Var.q0;
        switch (i) {
            case 1:
                Context context = k88Var.getContext();
                i2 = ((e) r88Var).currentAccount;
                atbVar = ((e) r88Var).resourceProvider;
                n88 n88Var = new n88(this.d ? 1 : 0, i2, atbVar, context);
                k88Var.f = n88Var;
                cub.h(etb.d6, r88Var.getResourceProvider(), n88Var);
                n88Var.a(k88Var.h, false);
                n88Var.setOnColorClick(new c88(this, (byte) 1));
                j88Var = n88Var;
                break;
            case 2:
            default:
                j88Var = new nqb(k88Var.getContext(), r88Var.getResourceProvider());
                break;
            case 3:
                j88 j88Var2 = new j88(k88Var, k88Var.getContext());
                k88Var.E = j88Var2;
                j88Var2.b(false);
                j88Var = j88Var2;
                break;
            case 4:
                View u72Var = new u72(k88Var.getContext(), (byte) 18);
                u72Var.setTag(-33024);
                j88Var = u72Var;
                break;
            case 5:
                View view = new View(k88Var.getContext());
                view.setTag(-33024);
                j88Var = view;
                break;
            case 6:
                View xpbVar = new xpb(k88Var.getContext(), r88Var.getResourceProvider());
                cub.h(etb.d6, r88Var.getResourceProvider(), xpbVar);
                j88Var = xpbVar;
                break;
            case 7:
                Context context2 = k88Var.getContext();
                atbVar2 = ((e) r88Var).resourceProvider;
                View li5Var = new li5(context2, atbVar2);
                cub.h(etb.d6, r88Var.getResourceProvider(), li5Var);
                j88Var = li5Var;
                break;
            case 8:
                Context context3 = k88Var.getContext();
                atbVar3 = ((e) r88Var).resourceProvider;
                View x78Var = new x78(atbVar3, context3, false);
                x78Var.setTag(-33024);
                j88Var = x78Var;
                break;
            case 9:
                Context context4 = this.c;
                atbVar4 = ((e) r88Var).resourceProvider;
                rm4 rm4Var = new rm4(context4, atbVar4);
                rm4Var.setIsSingleCell(true);
                rm4Var.setViewType(35);
                rm4Var.setTag(-33024);
                j88Var = rm4Var;
                break;
            case 10:
                View u72Var2 = new u72(k88Var.getContext(), (byte) 19);
                u72Var2.setTag(-33024);
                j88Var = u72Var2;
                break;
            case 11:
                j88Var = new i88(k88Var, k88Var.getContext());
                break;
            case 12:
                Context context5 = k88Var.getContext();
                i3 = ((e) r88Var).currentAccount;
                atbVar5 = ((e) r88Var).resourceProvider;
                View g05Var = new g05(i3, atbVar5, context5);
                g05Var.setTag(-33024);
                j88Var = g05Var;
                break;
        }
        return new zc9(j88Var);
    }

    @Override
    public final void y(zc9 zc9Var) {
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible2;
        k88 k88Var = this.e;
        ArrayList arrayList = k88Var.m0;
        int i = zc9Var.f;
        View view = zc9Var.a;
        if (i == 10) {
            k88Var.G = view;
            view.post(new z78(k88Var, (byte) 2));
            return;
        }
        boolean z = true;
        if (i == 8) {
            x78 x78Var = (x78) view;
            int b = zc9Var.b() - k88Var.c0;
            if (b >= 0 && b < arrayList.size()) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(b);
                x78Var.a(b, tL_starGiftUnique);
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = k88Var.r;
                if ((tL_emojiStatusCollectible == null || tL_emojiStatusCollectible.collectible_id != tL_starGiftUnique.id) && ((tL_peerColorCollectible2 = k88Var.s) == null || tL_peerColorCollectible2.collectible_id != tL_starGiftUnique.id)) {
                    z = false;
                }
                x78Var.b(z, false);
            }
        } else if (i == 12) {
            g05 g05Var = (g05) view;
            int b2 = zc9Var.b() - k88Var.c0;
            if (k88Var.K != null && b2 >= 0 && b2 < arrayList.size()) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(b2);
                g05Var.h(tL_starGiftUnique2, false, false, false, true, false);
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = k88Var.r;
                if ((tL_emojiStatusCollectible2 == null || tL_emojiStatusCollectible2.collectible_id != tL_starGiftUnique2.id) && ((tL_peerColorCollectible = k88Var.s) == null || tL_peerColorCollectible.collectible_id != tL_starGiftUnique2.id)) {
                    z = false;
                }
                g05Var.f(z, false);
            }
        }
    }
}
