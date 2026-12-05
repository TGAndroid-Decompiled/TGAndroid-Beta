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
public final class ba8 extends sd9 {
    public final Context c;
    public final boolean d;
    public final ia8 e;

    public ba8(ia8 ia8Var, Context context, int i) {
        this.e = ia8Var;
        this.c = context;
        this.d = i;
    }

    @Override
    public final boolean D(ue9 ue9Var) {
        int i = ue9Var.f;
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
        ia8 ia8Var = this.e;
        if (i != ia8Var.S && i != ia8Var.h0 && i != ia8Var.U && i != ia8Var.a0) {
            if (i == ia8Var.R) {
                return 1;
            }
            if (i == ia8Var.T) {
                return 3;
            }
            if (i == ia8Var.V) {
                return 5;
            }
            if (i == ia8Var.W) {
                return 6;
            }
            if (i == ia8Var.i0) {
                return 10;
            }
            if (i == ia8Var.j0) {
                return 11;
            }
            if (i == ia8Var.b0) {
                return 7;
            }
            if (i >= ia8Var.c0 && i < ia8Var.d0) {
                if (ia8Var.L == null) {
                    return 8;
                }
                return 12;
            } else if (i >= ia8Var.e0 && i < ia8Var.f0) {
                return 9;
            } else {
                if (i == ia8Var.l0 - 1 || i == ia8Var.k0) {
                    return 4;
                }
                return 2;
            }
        }
        return 2;
    }

    @Override
    public final void t(ue9 ue9Var, int i) {
        int i2;
        String M0;
        int i3;
        int i4;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible;
        boolean z;
        int i5;
        boolean z2;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible2;
        View view = ue9Var.a;
        ia8 ia8Var = this.e;
        HashMap hashMap = ia8Var.N;
        ArrayList arrayList = ia8Var.m0;
        pa8 pa8Var = ia8Var.q0;
        ArrayList arrayList2 = ia8Var.M;
        int d = d(i);
        boolean z3 = this.d;
        int i6 = 1;
        r11 = true;
        boolean z4 = true;
        switch (d) {
            case 1:
                jwb.h(lvb.d6, pa8Var.getResourceProvider(), view);
                ((la8) view).updateColors();
                return;
            case 2:
                tsb tsbVar = (tsb) view;
                tsbVar.setFixedSize(0);
                if (i == ia8Var.S) {
                    if (z3) {
                        if (pa8Var.a) {
                            i3 = 2131752400;
                        } else {
                            i3 = 2131743348;
                        }
                        M0 = ag6.M0(i3, null);
                    } else {
                        if (pa8Var.a) {
                            i2 = 2131752284;
                        } else {
                            i2 = 2131743330;
                        }
                        M0 = ag6.M0(i2, null);
                    }
                    tsbVar.setText(pl.F2(pl.P2(M0, -1, 0, new z98(this, z3 ? 1 : 0), null), true));
                    return;
                } else if (i == ia8Var.a0) {
                    tsbVar.setText("");
                    tsbVar.setFixedSize(12);
                    return;
                } else if (i == ia8Var.h0) {
                    tsbVar.setText(ag6.M0(2131743336, null));
                    return;
                } else {
                    return;
                }
            case 3:
                ((ha8) view).updateColors();
                return;
            case 4:
            case 5:
            case 9:
            default:
                return;
            case 6:
                dsb dsbVar = (dsb) view;
                dsbVar.updateColors();
                jwb.h(lvb.d6, pa8Var.getResourceProvider(), dsbVar);
                dsbVar.updateColors();
                if (i == ia8Var.W) {
                    if (pa8Var.a) {
                        i4 = 2131752286;
                    } else {
                        i4 = 2131743333;
                    }
                    dsbVar.k(ag6.M0(i4, null), false);
                    return;
                }
                return;
            case 7:
                pj5 pj5Var = (pj5) view;
                if (i == ia8Var.b0) {
                    pj5Var.c(ag6.M0(2131743337, null), false);
                }
                jwb.h(lvb.d6, pa8Var.getResourceProvider(), pj5Var);
                return;
            case 8:
                v98 v98Var = (v98) view;
                int i7 = i - ia8Var.c0;
                if (i7 >= 0 && i7 < arrayList.size()) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(i7);
                    v98Var.a(i7, tL_starGiftUnique);
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = ia8Var.r;
                    if ((tL_emojiStatusCollectible != null && tL_emojiStatusCollectible.collectible_id == tL_starGiftUnique.id) || ((tL_peerColorCollectible = ia8Var.s) != null && tL_peerColorCollectible.collectible_id == tL_starGiftUnique.id)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    v98Var.b(z, false);
                    v98Var.d.invalidate();
                    return;
                }
                return;
            case 10:
                ia8Var.G = view;
                oa8 oa8Var = ia8Var.F;
                arrayList2.clear();
                hashMap.clear();
                i5 = ((e) pa8Var).currentAccount;
                ArrayList arrayList3 = o4b.v(i5, false).I;
                arrayList2.add(ag6.M0(2131749884, null));
                int i8 = 0;
                int i9 = 0;
                while (i8 < arrayList3.size()) {
                    TL_stars.StarGift starGift = (TL_stars.StarGift) arrayList3.get(i8);
                    if ((!z3 || (z3 == i6 && starGift.peer_color_available)) && starGift.availability_resale > 0) {
                        if (ia8Var.L == starGift) {
                            i9 = arrayList2.size();
                        }
                        hashMap.put(Integer.valueOf(arrayList2.size()), starGift);
                        TextPaint textPaint = new TextPaint(i6);
                        textPaint.setTextSize(pl.M(14.0f));
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
                        pm pmVar = new pm(starGift.getDocument(), textPaint.getFontMetricsInt());
                        pmVar.size = pl.M(14.0f);
                        spannableStringBuilder.setSpan(pmVar, 0, 1, 33);
                        spannableStringBuilder.append(starGift.title);
                        arrayList2.add(spannableStringBuilder);
                    }
                    i8++;
                    i6 = 1;
                }
                aa8 aa8Var = new aa8(this, (byte) 0);
                ArrayList arrayList4 = oa8Var.f;
                if (oa8Var.L == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                oa8Var.L = 0;
                oa8Var.h = aa8Var;
                arrayList4.clear();
                arrayList4.addAll(arrayList2);
                oa8Var.c.f();
                oa8Var.a(i9, z2);
                ia8Var.l(oa8Var);
                view.post(new x98(ia8Var, (byte) 2));
                return;
            case 11:
                ((ga8) view).updateColors();
                return;
            case 12:
                k15 k15Var = (k15) view;
                int i10 = i - ia8Var.c0;
                if (ia8Var.K != null && i10 >= 0 && i10 < arrayList.size()) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(i10);
                    k15Var.h(tL_starGiftUnique2, false, false, false, true, false);
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = ia8Var.r;
                    if ((tL_emojiStatusCollectible2 == null || tL_emojiStatusCollectible2.collectible_id != tL_starGiftUnique2.id) && ((tL_peerColorCollectible2 = ia8Var.s) == null || tL_peerColorCollectible2.collectible_id != tL_starGiftUnique2.id)) {
                        z4 = false;
                    }
                    k15Var.f(z4, false);
                    return;
                }
                return;
        }
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        int i2;
        hvb hvbVar;
        ha8 ha8Var;
        hvb hvbVar2;
        hvb hvbVar3;
        hvb hvbVar4;
        int i3;
        hvb hvbVar5;
        ia8 ia8Var = this.e;
        pa8 pa8Var = ia8Var.q0;
        switch (i) {
            case 1:
                Context context = ia8Var.getContext();
                i2 = ((e) pa8Var).currentAccount;
                hvbVar = ((e) pa8Var).resourceProvider;
                la8 la8Var = new la8(this.d ? 1 : 0, i2, hvbVar, context);
                ia8Var.f = la8Var;
                jwb.h(lvb.d6, pa8Var.getResourceProvider(), la8Var);
                la8Var.a(ia8Var.h, false);
                la8Var.setOnColorClick(new aa8(this, (byte) 1));
                ha8Var = la8Var;
                break;
            case 2:
            default:
                ha8Var = new tsb(ia8Var.getContext(), pa8Var.getResourceProvider());
                break;
            case 3:
                ha8 ha8Var2 = new ha8(ia8Var, ia8Var.getContext());
                ia8Var.E = ha8Var2;
                ha8Var2.b(false);
                ha8Var = ha8Var2;
                break;
            case 4:
                View h82Var = new h82(ia8Var.getContext(), (byte) 18);
                h82Var.setTag(-33024);
                ha8Var = h82Var;
                break;
            case 5:
                View view = new View(ia8Var.getContext());
                view.setTag(-33024);
                ha8Var = view;
                break;
            case 6:
                View dsbVar = new dsb(ia8Var.getContext(), pa8Var.getResourceProvider());
                jwb.h(lvb.d6, pa8Var.getResourceProvider(), dsbVar);
                ha8Var = dsbVar;
                break;
            case 7:
                Context context2 = ia8Var.getContext();
                hvbVar2 = ((e) pa8Var).resourceProvider;
                View pj5Var = new pj5(context2, hvbVar2);
                jwb.h(lvb.d6, pa8Var.getResourceProvider(), pj5Var);
                ha8Var = pj5Var;
                break;
            case 8:
                Context context3 = ia8Var.getContext();
                hvbVar3 = ((e) pa8Var).resourceProvider;
                View v98Var = new v98(hvbVar3, context3, false);
                v98Var.setTag(-33024);
                ha8Var = v98Var;
                break;
            case 9:
                Context context4 = this.c;
                hvbVar4 = ((e) pa8Var).resourceProvider;
                vn4 vn4Var = new vn4(context4, hvbVar4);
                vn4Var.setIsSingleCell(true);
                vn4Var.setViewType(35);
                vn4Var.setTag(-33024);
                ha8Var = vn4Var;
                break;
            case 10:
                View h82Var2 = new h82(ia8Var.getContext(), (byte) 19);
                h82Var2.setTag(-33024);
                ha8Var = h82Var2;
                break;
            case 11:
                ha8Var = new ga8(ia8Var, ia8Var.getContext());
                break;
            case 12:
                Context context5 = ia8Var.getContext();
                i3 = ((e) pa8Var).currentAccount;
                hvbVar5 = ((e) pa8Var).resourceProvider;
                View k15Var = new k15(i3, hvbVar5, context5);
                k15Var.setTag(-33024);
                ha8Var = k15Var;
                break;
        }
        return new ue9(ha8Var);
    }

    @Override
    public final void y(ue9 ue9Var) {
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible2;
        ia8 ia8Var = this.e;
        ArrayList arrayList = ia8Var.m0;
        int i = ue9Var.f;
        View view = ue9Var.a;
        if (i == 10) {
            ia8Var.G = view;
            view.post(new x98(ia8Var, (byte) 2));
            return;
        }
        boolean z = true;
        if (i == 8) {
            v98 v98Var = (v98) view;
            int b = ue9Var.b() - ia8Var.c0;
            if (b >= 0 && b < arrayList.size()) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(b);
                v98Var.a(b, tL_starGiftUnique);
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = ia8Var.r;
                if ((tL_emojiStatusCollectible == null || tL_emojiStatusCollectible.collectible_id != tL_starGiftUnique.id) && ((tL_peerColorCollectible2 = ia8Var.s) == null || tL_peerColorCollectible2.collectible_id != tL_starGiftUnique.id)) {
                    z = false;
                }
                v98Var.b(z, false);
            }
        } else if (i == 12) {
            k15 k15Var = (k15) view;
            int b2 = ue9Var.b() - ia8Var.c0;
            if (ia8Var.K != null && b2 >= 0 && b2 < arrayList.size()) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(b2);
                k15Var.h(tL_starGiftUnique2, false, false, false, true, false);
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = ia8Var.r;
                if ((tL_emojiStatusCollectible2 == null || tL_emojiStatusCollectible2.collectible_id != tL_starGiftUnique2.id) && ((tL_peerColorCollectible = ia8Var.s) == null || tL_peerColorCollectible.collectible_id != tL_starGiftUnique2.id)) {
                    z = false;
                }
                k15Var.f(z, false);
            }
        }
    }
}
