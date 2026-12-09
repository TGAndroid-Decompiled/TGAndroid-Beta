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
public final class nb8 extends gf9 {
    public final Context c;
    public final boolean d;
    public final ub8 e;

    public nb8(ub8 ub8Var, Context context, int i) {
        this.e = ub8Var;
        this.c = context;
        this.d = i;
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        int i = ig9Var.f;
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
        ub8 ub8Var = this.e;
        if (i != ub8Var.S && i != ub8Var.h0 && i != ub8Var.U && i != ub8Var.a0) {
            if (i == ub8Var.R) {
                return 1;
            }
            if (i == ub8Var.T) {
                return 3;
            }
            if (i == ub8Var.V) {
                return 5;
            }
            if (i == ub8Var.W) {
                return 6;
            }
            if (i == ub8Var.i0) {
                return 10;
            }
            if (i == ub8Var.j0) {
                return 11;
            }
            if (i == ub8Var.b0) {
                return 7;
            }
            if (i >= ub8Var.c0 && i < ub8Var.d0) {
                if (ub8Var.L == null) {
                    return 8;
                }
                return 12;
            } else if (i >= ub8Var.e0 && i < ub8Var.f0) {
                return 9;
            } else {
                if (i == ub8Var.l0 - 1 || i == ub8Var.k0) {
                    return 4;
                }
                return 2;
            }
        }
        return 2;
    }

    @Override
    public final void t(ig9 ig9Var, int i) {
        int i2;
        String M0;
        int i3;
        int i4;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible;
        boolean z;
        int i5;
        boolean z2;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible2;
        View view = ig9Var.a;
        ub8 ub8Var = this.e;
        HashMap hashMap = ub8Var.N;
        ArrayList arrayList = ub8Var.m0;
        bc8 bc8Var = ub8Var.q0;
        ArrayList arrayList2 = ub8Var.M;
        int d = d(i);
        boolean z3 = this.d;
        int i6 = 1;
        r11 = true;
        boolean z4 = true;
        switch (d) {
            case 1:
                lxb.h(nwb.d6, bc8Var.getResourceProvider(), view);
                ((xb8) view).updateColors();
                return;
            case 2:
                wtb wtbVar = (wtb) view;
                wtbVar.setFixedSize(0);
                if (i == ub8Var.S) {
                    if (z3) {
                        if (bc8Var.a) {
                            i3 = 2131752401;
                        } else {
                            i3 = 2131743340;
                        }
                        M0 = kh6.M0(i3, null);
                    } else {
                        if (bc8Var.a) {
                            i2 = 2131752285;
                        } else {
                            i2 = 2131743322;
                        }
                        M0 = kh6.M0(i2, null);
                    }
                    wtbVar.setText(bm.G2(bm.Q2(M0, -1, 0, new lb8(this, z3 ? 1 : 0), null), true));
                    return;
                } else if (i == ub8Var.a0) {
                    wtbVar.setText("");
                    wtbVar.setFixedSize(12);
                    return;
                } else if (i == ub8Var.h0) {
                    wtbVar.setText(kh6.M0(2131743328, null));
                    return;
                } else {
                    return;
                }
            case 3:
                ((tb8) view).updateColors();
                return;
            case 4:
            case 5:
            case 9:
            default:
                return;
            case 6:
                gtb gtbVar = (gtb) view;
                gtbVar.updateColors();
                lxb.h(nwb.d6, bc8Var.getResourceProvider(), gtbVar);
                gtbVar.updateColors();
                if (i == ub8Var.W) {
                    if (bc8Var.a) {
                        i4 = 2131752287;
                    } else {
                        i4 = 2131743325;
                    }
                    gtbVar.k(kh6.M0(i4, null), false);
                    return;
                }
                return;
            case 7:
                zk5 zk5Var = (zk5) view;
                if (i == ub8Var.b0) {
                    zk5Var.c(kh6.M0(2131743329, null), false);
                }
                lxb.h(nwb.d6, bc8Var.getResourceProvider(), zk5Var);
                return;
            case 8:
                hb8 hb8Var = (hb8) view;
                int i7 = i - ub8Var.c0;
                if (i7 >= 0 && i7 < arrayList.size()) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(i7);
                    hb8Var.a(i7, tL_starGiftUnique);
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = ub8Var.r;
                    if ((tL_emojiStatusCollectible != null && tL_emojiStatusCollectible.collectible_id == tL_starGiftUnique.id) || ((tL_peerColorCollectible = ub8Var.s) != null && tL_peerColorCollectible.collectible_id == tL_starGiftUnique.id)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    hb8Var.b(z, false);
                    hb8Var.d.invalidate();
                    return;
                }
                return;
            case 10:
                ub8Var.G = view;
                ac8 ac8Var = ub8Var.F;
                arrayList2.clear();
                hashMap.clear();
                i5 = ((e) bc8Var).currentAccount;
                ArrayList arrayList3 = s5b.v(i5, false).I;
                arrayList2.add(kh6.M0(2131749886, null));
                int i8 = 0;
                int i9 = 0;
                while (i8 < arrayList3.size()) {
                    TL_stars.StarGift starGift = (TL_stars.StarGift) arrayList3.get(i8);
                    if ((!z3 || (z3 == i6 && starGift.peer_color_available)) && starGift.availability_resale > 0) {
                        if (ub8Var.L == starGift) {
                            i9 = arrayList2.size();
                        }
                        hashMap.put(Integer.valueOf(arrayList2.size()), starGift);
                        TextPaint textPaint = new TextPaint(i6);
                        textPaint.setTextSize(bm.M(14.0f));
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
                        bn bnVar = new bn(starGift.getDocument(), textPaint.getFontMetricsInt());
                        bnVar.size = bm.M(14.0f);
                        spannableStringBuilder.setSpan(bnVar, 0, 1, 33);
                        spannableStringBuilder.append(starGift.title);
                        arrayList2.add(spannableStringBuilder);
                    }
                    i8++;
                    i6 = 1;
                }
                mb8 mb8Var = new mb8(this, (byte) 0);
                ArrayList arrayList4 = ac8Var.f;
                if (ac8Var.L == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ac8Var.L = 0;
                ac8Var.h = mb8Var;
                arrayList4.clear();
                arrayList4.addAll(arrayList2);
                ac8Var.c.f();
                ac8Var.a(i9, z2);
                ub8Var.l(ac8Var);
                view.post(new jb8(ub8Var, (byte) 2));
                return;
            case 11:
                ((sb8) view).updateColors();
                return;
            case 12:
                u25 u25Var = (u25) view;
                int i10 = i - ub8Var.c0;
                if (ub8Var.K != null && i10 >= 0 && i10 < arrayList.size()) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(i10);
                    u25Var.h(tL_starGiftUnique2, false, false, false, true, false);
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = ub8Var.r;
                    if ((tL_emojiStatusCollectible2 == null || tL_emojiStatusCollectible2.collectible_id != tL_starGiftUnique2.id) && ((tL_peerColorCollectible2 = ub8Var.s) == null || tL_peerColorCollectible2.collectible_id != tL_starGiftUnique2.id)) {
                        z4 = false;
                    }
                    u25Var.f(z4, false);
                    return;
                }
                return;
        }
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        int i2;
        iwb iwbVar;
        tb8 tb8Var;
        iwb iwbVar2;
        iwb iwbVar3;
        iwb iwbVar4;
        int i3;
        iwb iwbVar5;
        ub8 ub8Var = this.e;
        bc8 bc8Var = ub8Var.q0;
        switch (i) {
            case 1:
                Context context = ub8Var.getContext();
                i2 = ((e) bc8Var).currentAccount;
                iwbVar = ((e) bc8Var).resourceProvider;
                xb8 xb8Var = new xb8(this.d ? 1 : 0, i2, iwbVar, context);
                ub8Var.f = xb8Var;
                lxb.h(nwb.d6, bc8Var.getResourceProvider(), xb8Var);
                xb8Var.a(ub8Var.h, false);
                xb8Var.setOnColorClick(new mb8(this, (byte) 1));
                tb8Var = xb8Var;
                break;
            case 2:
            default:
                tb8Var = new wtb(ub8Var.getContext(), bc8Var.getResourceProvider());
                break;
            case 3:
                tb8 tb8Var2 = new tb8(ub8Var, ub8Var.getContext());
                ub8Var.E = tb8Var2;
                tb8Var2.b(false);
                tb8Var = tb8Var2;
                break;
            case 4:
                View q82Var = new q82(ub8Var.getContext(), (byte) 18);
                q82Var.setTag(-33024);
                tb8Var = q82Var;
                break;
            case 5:
                View view = new View(ub8Var.getContext());
                view.setTag(-33024);
                tb8Var = view;
                break;
            case 6:
                View gtbVar = new gtb(ub8Var.getContext(), bc8Var.getResourceProvider());
                lxb.h(nwb.d6, bc8Var.getResourceProvider(), gtbVar);
                tb8Var = gtbVar;
                break;
            case 7:
                Context context2 = ub8Var.getContext();
                iwbVar2 = ((e) bc8Var).resourceProvider;
                View zk5Var = new zk5(context2, iwbVar2);
                lxb.h(nwb.d6, bc8Var.getResourceProvider(), zk5Var);
                tb8Var = zk5Var;
                break;
            case 8:
                Context context3 = ub8Var.getContext();
                iwbVar3 = ((e) bc8Var).resourceProvider;
                View hb8Var = new hb8(iwbVar3, context3, false);
                hb8Var.setTag(-33024);
                tb8Var = hb8Var;
                break;
            case 9:
                Context context4 = this.c;
                iwbVar4 = ((e) bc8Var).resourceProvider;
                bo4 bo4Var = new bo4(context4, iwbVar4);
                bo4Var.setIsSingleCell(true);
                bo4Var.setViewType(35);
                bo4Var.setTag(-33024);
                tb8Var = bo4Var;
                break;
            case 10:
                View q82Var2 = new q82(ub8Var.getContext(), (byte) 19);
                q82Var2.setTag(-33024);
                tb8Var = q82Var2;
                break;
            case 11:
                tb8Var = new sb8(ub8Var, ub8Var.getContext());
                break;
            case 12:
                Context context5 = ub8Var.getContext();
                i3 = ((e) bc8Var).currentAccount;
                iwbVar5 = ((e) bc8Var).resourceProvider;
                View u25Var = new u25(i3, iwbVar5, context5);
                u25Var.setTag(-33024);
                tb8Var = u25Var;
                break;
        }
        return new ig9(tb8Var);
    }

    @Override
    public final void y(ig9 ig9Var) {
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible2;
        ub8 ub8Var = this.e;
        ArrayList arrayList = ub8Var.m0;
        int i = ig9Var.f;
        View view = ig9Var.a;
        if (i == 10) {
            ub8Var.G = view;
            view.post(new jb8(ub8Var, (byte) 2));
            return;
        }
        boolean z = true;
        if (i == 8) {
            hb8 hb8Var = (hb8) view;
            int b = ig9Var.b() - ub8Var.c0;
            if (b >= 0 && b < arrayList.size()) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(b);
                hb8Var.a(b, tL_starGiftUnique);
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = ub8Var.r;
                if ((tL_emojiStatusCollectible == null || tL_emojiStatusCollectible.collectible_id != tL_starGiftUnique.id) && ((tL_peerColorCollectible2 = ub8Var.s) == null || tL_peerColorCollectible2.collectible_id != tL_starGiftUnique.id)) {
                    z = false;
                }
                hb8Var.b(z, false);
            }
        } else if (i == 12) {
            u25 u25Var = (u25) view;
            int b2 = ig9Var.b() - ub8Var.c0;
            if (ub8Var.K != null && b2 >= 0 && b2 < arrayList.size()) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(b2);
                u25Var.h(tL_starGiftUnique2, false, false, false, true, false);
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = ub8Var.r;
                if ((tL_emojiStatusCollectible2 == null || tL_emojiStatusCollectible2.collectible_id != tL_starGiftUnique2.id) && ((tL_peerColorCollectible = ub8Var.s) == null || tL_peerColorCollectible.collectible_id != tL_starGiftUnique2.id)) {
                    z = false;
                }
                u25Var.f(z, false);
            }
        }
    }
}
