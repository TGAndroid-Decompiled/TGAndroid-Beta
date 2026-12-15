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
public final class gc8 extends zf9 {
    public final Context c;
    public final boolean d;
    public final nc8 e;

    public gc8(nc8 nc8Var, Context context, int i) {
        this.e = nc8Var;
        this.c = context;
        this.d = i;
    }

    @Override
    public final boolean D(bh9 bh9Var) {
        int i = bh9Var.f;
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
        nc8 nc8Var = this.e;
        if (i != nc8Var.S && i != nc8Var.h0 && i != nc8Var.U && i != nc8Var.a0) {
            if (i == nc8Var.R) {
                return 1;
            }
            if (i == nc8Var.T) {
                return 3;
            }
            if (i == nc8Var.V) {
                return 5;
            }
            if (i == nc8Var.W) {
                return 6;
            }
            if (i == nc8Var.i0) {
                return 10;
            }
            if (i == nc8Var.j0) {
                return 11;
            }
            if (i == nc8Var.b0) {
                return 7;
            }
            if (i >= nc8Var.c0 && i < nc8Var.d0) {
                if (nc8Var.L == null) {
                    return 8;
                }
                return 12;
            } else if (i >= nc8Var.e0 && i < nc8Var.f0) {
                return 9;
            } else {
                if (i == nc8Var.l0 - 1 || i == nc8Var.k0) {
                    return 4;
                }
                return 2;
            }
        }
        return 2;
    }

    @Override
    public final void t(bh9 bh9Var, int i) {
        int i2;
        String M0;
        int i3;
        int i4;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible;
        boolean z;
        int i5;
        boolean z2;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible2;
        View view = bh9Var.a;
        nc8 nc8Var = this.e;
        HashMap hashMap = nc8Var.N;
        ArrayList arrayList = nc8Var.m0;
        uc8 uc8Var = nc8Var.q0;
        ArrayList arrayList2 = nc8Var.M;
        int d = d(i);
        boolean z3 = this.d;
        int i6 = 1;
        r11 = true;
        boolean z4 = true;
        switch (d) {
            case 1:
                xyb.h(vxb.X5, uc8Var.getResourceProvider(), view);
                ((qc8) view).updateColors();
                return;
            case 2:
                fvb fvbVar = (fvb) view;
                fvbVar.setFixedSize(0);
                if (i == nc8Var.S) {
                    if (z3) {
                        if (uc8Var.a) {
                            i3 = 2131752402;
                        } else {
                            i3 = 2131743310;
                        }
                        M0 = fi6.M0(i3, null);
                    } else {
                        if (uc8Var.a) {
                            i2 = 2131752286;
                        } else {
                            i2 = 2131743292;
                        }
                        M0 = fi6.M0(i2, null);
                    }
                    fvbVar.setText(bm.G2(bm.Q2(M0, -1, 0, new ec8(this, z3 ? 1 : 0), null), true));
                    return;
                } else if (i == nc8Var.a0) {
                    fvbVar.setText("");
                    fvbVar.setFixedSize(12);
                    return;
                } else if (i == nc8Var.h0) {
                    fvbVar.setText(fi6.M0(2131743298, null));
                    return;
                } else {
                    return;
                }
            case 3:
                ((mc8) view).updateColors();
                return;
            case 4:
            case 5:
            case 9:
            default:
                return;
            case 6:
                pub pubVar = (pub) view;
                pubVar.updateColors();
                xyb.h(vxb.X5, uc8Var.getResourceProvider(), pubVar);
                pubVar.updateColors();
                if (i == nc8Var.W) {
                    if (uc8Var.a) {
                        i4 = 2131752288;
                    } else {
                        i4 = 2131743295;
                    }
                    pubVar.k(fi6.M0(i4, null), false);
                    return;
                }
                return;
            case 7:
                tl5 tl5Var = (tl5) view;
                if (i == nc8Var.b0) {
                    tl5Var.c(fi6.M0(2131743299, null), false);
                }
                xyb.h(vxb.X5, uc8Var.getResourceProvider(), tl5Var);
                return;
            case 8:
                ac8 ac8Var = (ac8) view;
                int i7 = i - nc8Var.c0;
                if (i7 >= 0 && i7 < arrayList.size()) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(i7);
                    ac8Var.a(i7, tL_starGiftUnique);
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = nc8Var.r;
                    if ((tL_emojiStatusCollectible != null && tL_emojiStatusCollectible.collectible_id == tL_starGiftUnique.id) || ((tL_peerColorCollectible = nc8Var.s) != null && tL_peerColorCollectible.collectible_id == tL_starGiftUnique.id)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ac8Var.b(z, false);
                    ac8Var.d.invalidate();
                    return;
                }
                return;
            case 10:
                nc8Var.G = view;
                tc8 tc8Var = nc8Var.F;
                arrayList2.clear();
                hashMap.clear();
                i5 = ((e) uc8Var).currentAccount;
                ArrayList arrayList3 = a7b.v(i5, false).I;
                arrayList2.add(fi6.M0(2131749883, null));
                int i8 = 0;
                int i9 = 0;
                while (i8 < arrayList3.size()) {
                    TL_stars.StarGift starGift = (TL_stars.StarGift) arrayList3.get(i8);
                    if ((!z3 || (z3 == i6 && starGift.peer_color_available)) && starGift.availability_resale > 0) {
                        if (nc8Var.L == starGift) {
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
                fc8 fc8Var = new fc8(this, (byte) 0);
                ArrayList arrayList4 = tc8Var.f;
                if (tc8Var.L == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                tc8Var.L = 0;
                tc8Var.h = fc8Var;
                arrayList4.clear();
                arrayList4.addAll(arrayList2);
                tc8Var.c.f();
                tc8Var.a(i9, z2);
                nc8Var.l(tc8Var);
                view.post(new cc8(nc8Var, (byte) 2));
                return;
            case 11:
                ((lc8) view).updateColors();
                return;
            case 12:
                h35 h35Var = (h35) view;
                int i10 = i - nc8Var.c0;
                if (nc8Var.K != null && i10 >= 0 && i10 < arrayList.size()) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(i10);
                    h35Var.h(tL_starGiftUnique2, false, false, false, true, false);
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = nc8Var.r;
                    if ((tL_emojiStatusCollectible2 == null || tL_emojiStatusCollectible2.collectible_id != tL_starGiftUnique2.id) && ((tL_peerColorCollectible2 = nc8Var.s) == null || tL_peerColorCollectible2.collectible_id != tL_starGiftUnique2.id)) {
                        z4 = false;
                    }
                    h35Var.f(z4, false);
                    return;
                }
                return;
        }
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        int i2;
        rxb rxbVar;
        mc8 mc8Var;
        rxb rxbVar2;
        rxb rxbVar3;
        rxb rxbVar4;
        int i3;
        rxb rxbVar5;
        nc8 nc8Var = this.e;
        uc8 uc8Var = nc8Var.q0;
        switch (i) {
            case 1:
                Context context = nc8Var.getContext();
                i2 = ((e) uc8Var).currentAccount;
                rxbVar = ((e) uc8Var).resourceProvider;
                qc8 qc8Var = new qc8(this.d ? 1 : 0, i2, rxbVar, context);
                nc8Var.f = qc8Var;
                xyb.h(vxb.X5, uc8Var.getResourceProvider(), qc8Var);
                qc8Var.a(nc8Var.h, false);
                qc8Var.setOnColorClick(new fc8(this, (byte) 1));
                mc8Var = qc8Var;
                break;
            case 2:
            default:
                mc8Var = new fvb(nc8Var.getContext(), uc8Var.getResourceProvider());
                break;
            case 3:
                mc8 mc8Var2 = new mc8(nc8Var, nc8Var.getContext());
                nc8Var.E = mc8Var2;
                mc8Var2.b(false);
                mc8Var = mc8Var2;
                break;
            case 4:
                View n82Var = new n82(nc8Var.getContext(), (byte) 18);
                n82Var.setTag(-33024);
                mc8Var = n82Var;
                break;
            case 5:
                View view = new View(nc8Var.getContext());
                view.setTag(-33024);
                mc8Var = view;
                break;
            case 6:
                View pubVar = new pub(nc8Var.getContext(), uc8Var.getResourceProvider());
                xyb.h(vxb.X5, uc8Var.getResourceProvider(), pubVar);
                mc8Var = pubVar;
                break;
            case 7:
                Context context2 = nc8Var.getContext();
                rxbVar2 = ((e) uc8Var).resourceProvider;
                View tl5Var = new tl5(context2, rxbVar2);
                xyb.h(vxb.X5, uc8Var.getResourceProvider(), tl5Var);
                mc8Var = tl5Var;
                break;
            case 8:
                Context context3 = nc8Var.getContext();
                rxbVar3 = ((e) uc8Var).resourceProvider;
                View ac8Var = new ac8(rxbVar3, context3, false);
                ac8Var.setTag(-33024);
                mc8Var = ac8Var;
                break;
            case 9:
                Context context4 = this.c;
                rxbVar4 = ((e) uc8Var).resourceProvider;
                oo4 oo4Var = new oo4(context4, rxbVar4);
                oo4Var.setIsSingleCell(true);
                oo4Var.setViewType(35);
                oo4Var.setTag(-33024);
                mc8Var = oo4Var;
                break;
            case 10:
                View n82Var2 = new n82(nc8Var.getContext(), (byte) 19);
                n82Var2.setTag(-33024);
                mc8Var = n82Var2;
                break;
            case 11:
                mc8Var = new lc8(nc8Var, nc8Var.getContext());
                break;
            case 12:
                Context context5 = nc8Var.getContext();
                i3 = ((e) uc8Var).currentAccount;
                rxbVar5 = ((e) uc8Var).resourceProvider;
                View h35Var = new h35(i3, rxbVar5, context5);
                h35Var.setTag(-33024);
                mc8Var = h35Var;
                break;
        }
        return new bh9(mc8Var);
    }

    @Override
    public final void y(bh9 bh9Var) {
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible2;
        nc8 nc8Var = this.e;
        ArrayList arrayList = nc8Var.m0;
        int i = bh9Var.f;
        View view = bh9Var.a;
        if (i == 10) {
            nc8Var.G = view;
            view.post(new cc8(nc8Var, (byte) 2));
            return;
        }
        boolean z = true;
        if (i == 8) {
            ac8 ac8Var = (ac8) view;
            int b = bh9Var.b() - nc8Var.c0;
            if (b >= 0 && b < arrayList.size()) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(b);
                ac8Var.a(b, tL_starGiftUnique);
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = nc8Var.r;
                if ((tL_emojiStatusCollectible == null || tL_emojiStatusCollectible.collectible_id != tL_starGiftUnique.id) && ((tL_peerColorCollectible2 = nc8Var.s) == null || tL_peerColorCollectible2.collectible_id != tL_starGiftUnique.id)) {
                    z = false;
                }
                ac8Var.b(z, false);
            }
        } else if (i == 12) {
            h35 h35Var = (h35) view;
            int b2 = bh9Var.b() - nc8Var.c0;
            if (nc8Var.K != null && b2 >= 0 && b2 < arrayList.size()) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(b2);
                h35Var.h(tL_starGiftUnique2, false, false, false, true, false);
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = nc8Var.r;
                if ((tL_emojiStatusCollectible2 == null || tL_emojiStatusCollectible2.collectible_id != tL_starGiftUnique2.id) && ((tL_peerColorCollectible = nc8Var.s) == null || tL_peerColorCollectible.collectible_id != tL_starGiftUnique2.id)) {
                    z = false;
                }
                h35Var.f(z, false);
            }
        }
    }
}
