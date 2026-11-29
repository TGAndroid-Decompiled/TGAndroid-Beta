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
public final class b68 extends t99 {
    public final Context c;
    public final boolean d;
    public final i68 e;

    public b68(i68 i68Var, Context context, int i) {
        this.e = i68Var;
        this.c = context;
        this.d = i;
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        int i = xa9Var.f;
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
        i68 i68Var = this.e;
        if (i != i68Var.S && i != i68Var.h0 && i != i68Var.U && i != i68Var.a0) {
            if (i == i68Var.R) {
                return 1;
            }
            if (i == i68Var.T) {
                return 3;
            }
            if (i == i68Var.V) {
                return 5;
            }
            if (i == i68Var.W) {
                return 6;
            }
            if (i == i68Var.i0) {
                return 10;
            }
            if (i == i68Var.j0) {
                return 11;
            }
            if (i == i68Var.b0) {
                return 7;
            }
            if (i >= i68Var.c0 && i < i68Var.d0) {
                if (i68Var.L == null) {
                    return 8;
                }
                return 12;
            } else if (i >= i68Var.e0 && i < i68Var.f0) {
                return 9;
            } else {
                if (i == i68Var.l0 - 1 || i == i68Var.k0) {
                    return 4;
                }
                return 2;
            }
        }
        return 2;
    }

    @Override
    public final void t(xa9 xa9Var, int i) {
        int i2;
        String M0;
        int i3;
        int i4;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible;
        boolean z;
        int i5;
        boolean z2;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible2;
        View view = xa9Var.a;
        i68 i68Var = this.e;
        HashMap hashMap = i68Var.N;
        ArrayList arrayList = i68Var.m0;
        p68 p68Var = i68Var.q0;
        ArrayList arrayList2 = i68Var.M;
        int d = d(i);
        boolean z3 = this.d;
        int i6 = 1;
        r11 = true;
        boolean z4 = true;
        switch (d) {
            case 1:
                asb.h(brb.d6, p68Var.getResourceProvider(), view);
                ((l68) view).updateColors();
                return;
            case 2:
                job jobVar = (job) view;
                jobVar.setFixedSize(0);
                if (i == i68Var.S) {
                    if (z3) {
                        if (p68Var.a) {
                            i3 = 2131752376;
                        } else {
                            i3 = 2131743375;
                        }
                        M0 = nd6.M0(i3, null);
                    } else {
                        if (p68Var.a) {
                            i2 = 2131752260;
                        } else {
                            i2 = 2131743357;
                        }
                        M0 = nd6.M0(i2, null);
                    }
                    jobVar.setText(hm.D2(hm.N2(M0, -1, 0, new z58(this, z3 ? 1 : 0), null), true));
                    return;
                } else if (i == i68Var.a0) {
                    jobVar.setText("");
                    jobVar.setFixedSize(12);
                    return;
                } else if (i == i68Var.h0) {
                    jobVar.setText(nd6.M0(2131743363, null));
                    return;
                } else {
                    return;
                }
            case 3:
                ((h68) view).updateColors();
                return;
            case 4:
            case 5:
            case 9:
            default:
                return;
            case 6:
                tnb tnbVar = (tnb) view;
                tnbVar.updateColors();
                asb.h(brb.d6, p68Var.getResourceProvider(), tnbVar);
                tnbVar.updateColors();
                if (i == i68Var.W) {
                    if (p68Var.a) {
                        i4 = 2131752262;
                    } else {
                        i4 = 2131743360;
                    }
                    tnbVar.k(nd6.M0(i4, null), false);
                    return;
                }
                return;
            case 7:
                fh5 fh5Var = (fh5) view;
                if (i == i68Var.b0) {
                    fh5Var.c(nd6.M0(2131743364, null), false);
                }
                asb.h(brb.d6, p68Var.getResourceProvider(), fh5Var);
                return;
            case 8:
                v58 v58Var = (v58) view;
                int i7 = i - i68Var.c0;
                if (i7 >= 0 && i7 < arrayList.size()) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(i7);
                    v58Var.a(i7, tL_starGiftUnique);
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = i68Var.r;
                    if ((tL_emojiStatusCollectible != null && tL_emojiStatusCollectible.collectible_id == tL_starGiftUnique.id) || ((tL_peerColorCollectible = i68Var.s) != null && tL_peerColorCollectible.collectible_id == tL_starGiftUnique.id)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    v58Var.b(z, false);
                    v58Var.d.invalidate();
                    return;
                }
                return;
            case 10:
                i68Var.G = view;
                o68 o68Var = i68Var.F;
                arrayList2.clear();
                hashMap.clear();
                i5 = ((e) p68Var).currentAccount;
                ArrayList arrayList3 = e0b.v(i5, false).I;
                arrayList2.add(nd6.M0(2131749860, null));
                int i8 = 0;
                int i9 = 0;
                while (i8 < arrayList3.size()) {
                    TL_stars.StarGift starGift = (TL_stars.StarGift) arrayList3.get(i8);
                    if ((!z3 || (z3 == i6 && starGift.peer_color_available)) && starGift.availability_resale > 0) {
                        if (i68Var.L == starGift) {
                            i9 = arrayList2.size();
                        }
                        hashMap.put(Integer.valueOf(arrayList2.size()), starGift);
                        TextPaint textPaint = new TextPaint(i6);
                        textPaint.setTextSize(hm.L(14.0f));
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
                        hn hnVar = new hn(starGift.getDocument(), textPaint.getFontMetricsInt());
                        hnVar.size = hm.L(14.0f);
                        spannableStringBuilder.setSpan(hnVar, 0, 1, 33);
                        spannableStringBuilder.append(starGift.title);
                        arrayList2.add(spannableStringBuilder);
                    }
                    i8++;
                    i6 = 1;
                }
                a68 a68Var = new a68(this, (byte) 0);
                ArrayList arrayList4 = o68Var.f;
                if (o68Var.L == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                o68Var.L = 0;
                o68Var.h = a68Var;
                arrayList4.clear();
                arrayList4.addAll(arrayList2);
                o68Var.c.f();
                o68Var.a(i9, z2);
                i68Var.l(o68Var);
                view.post(new x58(i68Var, (byte) 2));
                return;
            case 11:
                ((g68) view).updateColors();
                return;
            case 12:
                lz4 lz4Var = (lz4) view;
                int i10 = i - i68Var.c0;
                if (i68Var.K != null && i10 >= 0 && i10 < arrayList.size()) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(i10);
                    lz4Var.h(tL_starGiftUnique2, false, false, false, true, false);
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = i68Var.r;
                    if ((tL_emojiStatusCollectible2 == null || tL_emojiStatusCollectible2.collectible_id != tL_starGiftUnique2.id) && ((tL_peerColorCollectible2 = i68Var.s) == null || tL_peerColorCollectible2.collectible_id != tL_starGiftUnique2.id)) {
                        z4 = false;
                    }
                    lz4Var.f(z4, false);
                    return;
                }
                return;
        }
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        int i2;
        wqb wqbVar;
        h68 h68Var;
        wqb wqbVar2;
        wqb wqbVar3;
        wqb wqbVar4;
        int i3;
        wqb wqbVar5;
        i68 i68Var = this.e;
        p68 p68Var = i68Var.q0;
        switch (i) {
            case 1:
                Context context = i68Var.getContext();
                i2 = ((e) p68Var).currentAccount;
                wqbVar = ((e) p68Var).resourceProvider;
                l68 l68Var = new l68(this.d ? 1 : 0, i2, wqbVar, context);
                i68Var.f = l68Var;
                asb.h(brb.d6, p68Var.getResourceProvider(), l68Var);
                l68Var.a(i68Var.h, false);
                l68Var.setOnColorClick(new a68(this, (byte) 1));
                h68Var = l68Var;
                break;
            case 2:
            default:
                h68Var = new job(i68Var.getContext(), p68Var.getResourceProvider());
                break;
            case 3:
                h68 h68Var2 = new h68(i68Var, i68Var.getContext());
                i68Var.E = h68Var2;
                h68Var2.b(false);
                h68Var = h68Var2;
                break;
            case 4:
                View w72Var = new w72(i68Var.getContext(), (byte) 18);
                w72Var.setTag(-33024);
                h68Var = w72Var;
                break;
            case 5:
                View view = new View(i68Var.getContext());
                view.setTag(-33024);
                h68Var = view;
                break;
            case 6:
                View tnbVar = new tnb(i68Var.getContext(), p68Var.getResourceProvider());
                asb.h(brb.d6, p68Var.getResourceProvider(), tnbVar);
                h68Var = tnbVar;
                break;
            case 7:
                Context context2 = i68Var.getContext();
                wqbVar2 = ((e) p68Var).resourceProvider;
                View fh5Var = new fh5(context2, wqbVar2);
                asb.h(brb.d6, p68Var.getResourceProvider(), fh5Var);
                h68Var = fh5Var;
                break;
            case 8:
                Context context3 = i68Var.getContext();
                wqbVar3 = ((e) p68Var).resourceProvider;
                View v58Var = new v58(wqbVar3, context3, false);
                v58Var.setTag(-33024);
                h68Var = v58Var;
                break;
            case 9:
                Context context4 = this.c;
                wqbVar4 = ((e) p68Var).resourceProvider;
                xl4 xl4Var = new xl4(context4, wqbVar4);
                xl4Var.setIsSingleCell(true);
                xl4Var.setViewType(35);
                xl4Var.setTag(-33024);
                h68Var = xl4Var;
                break;
            case 10:
                View w72Var2 = new w72(i68Var.getContext(), (byte) 19);
                w72Var2.setTag(-33024);
                h68Var = w72Var2;
                break;
            case 11:
                h68Var = new g68(i68Var, i68Var.getContext());
                break;
            case 12:
                Context context5 = i68Var.getContext();
                i3 = ((e) p68Var).currentAccount;
                wqbVar5 = ((e) p68Var).resourceProvider;
                View lz4Var = new lz4(i3, wqbVar5, context5);
                lz4Var.setTag(-33024);
                h68Var = lz4Var;
                break;
        }
        return new xa9(h68Var);
    }

    @Override
    public final void y(xa9 xa9Var) {
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible2;
        i68 i68Var = this.e;
        ArrayList arrayList = i68Var.m0;
        int i = xa9Var.f;
        View view = xa9Var.a;
        if (i == 10) {
            i68Var.G = view;
            view.post(new x58(i68Var, (byte) 2));
            return;
        }
        boolean z = true;
        if (i == 8) {
            v58 v58Var = (v58) view;
            int b = xa9Var.b() - i68Var.c0;
            if (b >= 0 && b < arrayList.size()) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(b);
                v58Var.a(b, tL_starGiftUnique);
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = i68Var.r;
                if ((tL_emojiStatusCollectible == null || tL_emojiStatusCollectible.collectible_id != tL_starGiftUnique.id) && ((tL_peerColorCollectible2 = i68Var.s) == null || tL_peerColorCollectible2.collectible_id != tL_starGiftUnique.id)) {
                    z = false;
                }
                v58Var.b(z, false);
            }
        } else if (i == 12) {
            lz4 lz4Var = (lz4) view;
            int b2 = xa9Var.b() - i68Var.c0;
            if (i68Var.K != null && b2 >= 0 && b2 < arrayList.size()) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(b2);
                lz4Var.h(tL_starGiftUnique2, false, false, false, true, false);
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = i68Var.r;
                if ((tL_emojiStatusCollectible2 == null || tL_emojiStatusCollectible2.collectible_id != tL_starGiftUnique2.id) && ((tL_peerColorCollectible = i68Var.s) == null || tL_peerColorCollectible.collectible_id != tL_starGiftUnique2.id)) {
                    z = false;
                }
                lz4Var.f(z, false);
            }
        }
    }
}
