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
public final class eb8 extends xe9 {
    public final Context c;
    public final boolean d;
    public final lb8 e;

    public eb8(lb8 lb8Var, Context context, int i) {
        this.e = lb8Var;
        this.c = context;
        this.d = i;
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        int i = zf9Var.f;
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
        lb8 lb8Var = this.e;
        if (i != lb8Var.S && i != lb8Var.h0 && i != lb8Var.U && i != lb8Var.a0) {
            if (i == lb8Var.R) {
                return 1;
            }
            if (i == lb8Var.T) {
                return 3;
            }
            if (i == lb8Var.V) {
                return 5;
            }
            if (i == lb8Var.W) {
                return 6;
            }
            if (i == lb8Var.i0) {
                return 10;
            }
            if (i == lb8Var.j0) {
                return 11;
            }
            if (i == lb8Var.b0) {
                return 7;
            }
            if (i >= lb8Var.c0 && i < lb8Var.d0) {
                if (lb8Var.L == null) {
                    return 8;
                }
                return 12;
            } else if (i >= lb8Var.e0 && i < lb8Var.f0) {
                return 9;
            } else {
                if (i == lb8Var.l0 - 1 || i == lb8Var.k0) {
                    return 4;
                }
                return 2;
            }
        }
        return 2;
    }

    @Override
    public final void t(zf9 zf9Var, int i) {
        int i2;
        String M0;
        int i3;
        int i4;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible;
        boolean z;
        int i5;
        boolean z2;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible2;
        View view = zf9Var.a;
        lb8 lb8Var = this.e;
        HashMap hashMap = lb8Var.N;
        ArrayList arrayList = lb8Var.m0;
        sb8 sb8Var = lb8Var.q0;
        ArrayList arrayList2 = lb8Var.M;
        int d = d(i);
        boolean z3 = this.d;
        int i6 = 1;
        r11 = true;
        boolean z4 = true;
        switch (d) {
            case 1:
                hxb.h(jwb.d6, sb8Var.getResourceProvider(), view);
                ((ob8) view).updateColors();
                return;
            case 2:
                rtb rtbVar = (rtb) view;
                rtbVar.setFixedSize(0);
                if (i == lb8Var.S) {
                    if (z3) {
                        if (sb8Var.a) {
                            i3 = 2131752402;
                        } else {
                            i3 = 2131743326;
                        }
                        M0 = jh6.M0(i3, null);
                    } else {
                        if (sb8Var.a) {
                            i2 = 2131752286;
                        } else {
                            i2 = 2131743308;
                        }
                        M0 = jh6.M0(i2, null);
                    }
                    rtbVar.setText(am.G2(am.Q2(M0, -1, 0, new cb8(this, z3 ? 1 : 0), null), true));
                    return;
                } else if (i == lb8Var.a0) {
                    rtbVar.setText("");
                    rtbVar.setFixedSize(12);
                    return;
                } else if (i == lb8Var.h0) {
                    rtbVar.setText(jh6.M0(2131743314, null));
                    return;
                } else {
                    return;
                }
            case 3:
                ((kb8) view).updateColors();
                return;
            case 4:
            case 5:
            case 9:
            default:
                return;
            case 6:
                btb btbVar = (btb) view;
                btbVar.updateColors();
                hxb.h(jwb.d6, sb8Var.getResourceProvider(), btbVar);
                btbVar.updateColors();
                if (i == lb8Var.W) {
                    if (sb8Var.a) {
                        i4 = 2131752288;
                    } else {
                        i4 = 2131743311;
                    }
                    btbVar.k(jh6.M0(i4, null), false);
                    return;
                }
                return;
            case 7:
                yk5 yk5Var = (yk5) view;
                if (i == lb8Var.b0) {
                    yk5Var.c(jh6.M0(2131743315, null), false);
                }
                hxb.h(jwb.d6, sb8Var.getResourceProvider(), yk5Var);
                return;
            case 8:
                ya8 ya8Var = (ya8) view;
                int i7 = i - lb8Var.c0;
                if (i7 >= 0 && i7 < arrayList.size()) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(i7);
                    ya8Var.a(i7, tL_starGiftUnique);
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = lb8Var.r;
                    if ((tL_emojiStatusCollectible != null && tL_emojiStatusCollectible.collectible_id == tL_starGiftUnique.id) || ((tL_peerColorCollectible = lb8Var.s) != null && tL_peerColorCollectible.collectible_id == tL_starGiftUnique.id)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ya8Var.b(z, false);
                    ya8Var.d.invalidate();
                    return;
                }
                return;
            case 10:
                lb8Var.G = view;
                rb8 rb8Var = lb8Var.F;
                arrayList2.clear();
                hashMap.clear();
                i5 = ((e) sb8Var).currentAccount;
                ArrayList arrayList3 = o5b.v(i5, false).I;
                arrayList2.add(jh6.M0(2131749887, null));
                int i8 = 0;
                int i9 = 0;
                while (i8 < arrayList3.size()) {
                    TL_stars.StarGift starGift = (TL_stars.StarGift) arrayList3.get(i8);
                    if ((!z3 || (z3 == i6 && starGift.peer_color_available)) && starGift.availability_resale > 0) {
                        if (lb8Var.L == starGift) {
                            i9 = arrayList2.size();
                        }
                        hashMap.put(Integer.valueOf(arrayList2.size()), starGift);
                        TextPaint textPaint = new TextPaint(i6);
                        textPaint.setTextSize(am.M(14.0f));
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
                        an anVar = new an(starGift.getDocument(), textPaint.getFontMetricsInt());
                        anVar.size = am.M(14.0f);
                        spannableStringBuilder.setSpan(anVar, 0, 1, 33);
                        spannableStringBuilder.append(starGift.title);
                        arrayList2.add(spannableStringBuilder);
                    }
                    i8++;
                    i6 = 1;
                }
                db8 db8Var = new db8(this, (byte) 0);
                ArrayList arrayList4 = rb8Var.f;
                if (rb8Var.L == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                rb8Var.L = 0;
                rb8Var.h = db8Var;
                arrayList4.clear();
                arrayList4.addAll(arrayList2);
                rb8Var.c.f();
                rb8Var.a(i9, z2);
                lb8Var.l(rb8Var);
                view.post(new ab8(lb8Var, (byte) 2));
                return;
            case 11:
                ((jb8) view).updateColors();
                return;
            case 12:
                u25 u25Var = (u25) view;
                int i10 = i - lb8Var.c0;
                if (lb8Var.K != null && i10 >= 0 && i10 < arrayList.size()) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(i10);
                    u25Var.h(tL_starGiftUnique2, false, false, false, true, false);
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = lb8Var.r;
                    if ((tL_emojiStatusCollectible2 == null || tL_emojiStatusCollectible2.collectible_id != tL_starGiftUnique2.id) && ((tL_peerColorCollectible2 = lb8Var.s) == null || tL_peerColorCollectible2.collectible_id != tL_starGiftUnique2.id)) {
                        z4 = false;
                    }
                    u25Var.f(z4, false);
                    return;
                }
                return;
        }
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        int i2;
        ewb ewbVar;
        kb8 kb8Var;
        ewb ewbVar2;
        ewb ewbVar3;
        ewb ewbVar4;
        int i3;
        ewb ewbVar5;
        lb8 lb8Var = this.e;
        sb8 sb8Var = lb8Var.q0;
        switch (i) {
            case 1:
                Context context = lb8Var.getContext();
                i2 = ((e) sb8Var).currentAccount;
                ewbVar = ((e) sb8Var).resourceProvider;
                ob8 ob8Var = new ob8(this.d ? 1 : 0, i2, ewbVar, context);
                lb8Var.f = ob8Var;
                hxb.h(jwb.d6, sb8Var.getResourceProvider(), ob8Var);
                ob8Var.a(lb8Var.h, false);
                ob8Var.setOnColorClick(new db8(this, (byte) 1));
                kb8Var = ob8Var;
                break;
            case 2:
            default:
                kb8Var = new rtb(lb8Var.getContext(), sb8Var.getResourceProvider());
                break;
            case 3:
                kb8 kb8Var2 = new kb8(lb8Var, lb8Var.getContext());
                lb8Var.E = kb8Var2;
                kb8Var2.b(false);
                kb8Var = kb8Var2;
                break;
            case 4:
                View n82Var = new n82(lb8Var.getContext(), (byte) 18);
                n82Var.setTag(-33024);
                kb8Var = n82Var;
                break;
            case 5:
                View view = new View(lb8Var.getContext());
                view.setTag(-33024);
                kb8Var = view;
                break;
            case 6:
                View btbVar = new btb(lb8Var.getContext(), sb8Var.getResourceProvider());
                hxb.h(jwb.d6, sb8Var.getResourceProvider(), btbVar);
                kb8Var = btbVar;
                break;
            case 7:
                Context context2 = lb8Var.getContext();
                ewbVar2 = ((e) sb8Var).resourceProvider;
                View yk5Var = new yk5(context2, ewbVar2);
                hxb.h(jwb.d6, sb8Var.getResourceProvider(), yk5Var);
                kb8Var = yk5Var;
                break;
            case 8:
                Context context3 = lb8Var.getContext();
                ewbVar3 = ((e) sb8Var).resourceProvider;
                View ya8Var = new ya8(ewbVar3, context3, false);
                ya8Var.setTag(-33024);
                kb8Var = ya8Var;
                break;
            case 9:
                Context context4 = this.c;
                ewbVar4 = ((e) sb8Var).resourceProvider;
                ao4 ao4Var = new ao4(context4, ewbVar4);
                ao4Var.setIsSingleCell(true);
                ao4Var.setViewType(35);
                ao4Var.setTag(-33024);
                kb8Var = ao4Var;
                break;
            case 10:
                View n82Var2 = new n82(lb8Var.getContext(), (byte) 19);
                n82Var2.setTag(-33024);
                kb8Var = n82Var2;
                break;
            case 11:
                kb8Var = new jb8(lb8Var, lb8Var.getContext());
                break;
            case 12:
                Context context5 = lb8Var.getContext();
                i3 = ((e) sb8Var).currentAccount;
                ewbVar5 = ((e) sb8Var).resourceProvider;
                View u25Var = new u25(i3, ewbVar5, context5);
                u25Var.setTag(-33024);
                kb8Var = u25Var;
                break;
        }
        return new zf9(kb8Var);
    }

    @Override
    public final void y(zf9 zf9Var) {
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible2;
        lb8 lb8Var = this.e;
        ArrayList arrayList = lb8Var.m0;
        int i = zf9Var.f;
        View view = zf9Var.a;
        if (i == 10) {
            lb8Var.G = view;
            view.post(new ab8(lb8Var, (byte) 2));
            return;
        }
        boolean z = true;
        if (i == 8) {
            ya8 ya8Var = (ya8) view;
            int b = zf9Var.b() - lb8Var.c0;
            if (b >= 0 && b < arrayList.size()) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(b);
                ya8Var.a(b, tL_starGiftUnique);
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = lb8Var.r;
                if ((tL_emojiStatusCollectible == null || tL_emojiStatusCollectible.collectible_id != tL_starGiftUnique.id) && ((tL_peerColorCollectible2 = lb8Var.s) == null || tL_peerColorCollectible2.collectible_id != tL_starGiftUnique.id)) {
                    z = false;
                }
                ya8Var.b(z, false);
            }
        } else if (i == 12) {
            u25 u25Var = (u25) view;
            int b2 = zf9Var.b() - lb8Var.c0;
            if (lb8Var.K != null && b2 >= 0 && b2 < arrayList.size()) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(b2);
                u25Var.h(tL_starGiftUnique2, false, false, false, true, false);
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = lb8Var.r;
                if ((tL_emojiStatusCollectible2 == null || tL_emojiStatusCollectible2.collectible_id != tL_starGiftUnique2.id) && ((tL_peerColorCollectible = lb8Var.s) == null || tL_peerColorCollectible.collectible_id != tL_starGiftUnique2.id)) {
                    z = false;
                }
                u25Var.f(z, false);
            }
        }
    }
}
