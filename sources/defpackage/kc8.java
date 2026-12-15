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
public final class kc8 extends dg9 {
    public final Context c;
    public final boolean d;
    public final rc8 e;

    public kc8(rc8 rc8Var, Context context, int i) {
        this.e = rc8Var;
        this.c = context;
        this.d = i;
    }

    @Override
    public final boolean D(fh9 fh9Var) {
        int i = fh9Var.f;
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
        rc8 rc8Var = this.e;
        if (i != rc8Var.S && i != rc8Var.h0 && i != rc8Var.U && i != rc8Var.a0) {
            if (i == rc8Var.R) {
                return 1;
            }
            if (i == rc8Var.T) {
                return 3;
            }
            if (i == rc8Var.V) {
                return 5;
            }
            if (i == rc8Var.W) {
                return 6;
            }
            if (i == rc8Var.i0) {
                return 10;
            }
            if (i == rc8Var.j0) {
                return 11;
            }
            if (i == rc8Var.b0) {
                return 7;
            }
            if (i >= rc8Var.c0 && i < rc8Var.d0) {
                if (rc8Var.L == null) {
                    return 8;
                }
                return 12;
            } else if (i >= rc8Var.e0 && i < rc8Var.f0) {
                return 9;
            } else {
                if (i == rc8Var.l0 - 1 || i == rc8Var.k0) {
                    return 4;
                }
                return 2;
            }
        }
        return 2;
    }

    @Override
    public final void t(fh9 fh9Var, int i) {
        int i2;
        String M0;
        int i3;
        int i4;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible;
        boolean z;
        int i5;
        boolean z2;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible2;
        View view = fh9Var.a;
        rc8 rc8Var = this.e;
        HashMap hashMap = rc8Var.N;
        ArrayList arrayList = rc8Var.m0;
        yc8 yc8Var = rc8Var.q0;
        ArrayList arrayList2 = rc8Var.M;
        int d = d(i);
        boolean z3 = this.d;
        int i6 = 1;
        r11 = true;
        boolean z4 = true;
        switch (d) {
            case 1:
                gzb.h(eyb.X5, yc8Var.getResourceProvider(), view);
                ((uc8) view).updateColors();
                return;
            case 2:
                ovb ovbVar = (ovb) view;
                ovbVar.setFixedSize(0);
                if (i == rc8Var.S) {
                    if (z3) {
                        if (yc8Var.a) {
                            i3 = 2131752402;
                        } else {
                            i3 = 2131743310;
                        }
                        M0 = ii6.M0(i3, null);
                    } else {
                        if (yc8Var.a) {
                            i2 = 2131752286;
                        } else {
                            i2 = 2131743292;
                        }
                        M0 = ii6.M0(i2, null);
                    }
                    ovbVar.setText(bm.G2(bm.Q2(M0, -1, 0, new ic8(this, z3 ? 1 : 0), null), true));
                    return;
                } else if (i == rc8Var.a0) {
                    ovbVar.setText("");
                    ovbVar.setFixedSize(12);
                    return;
                } else if (i == rc8Var.h0) {
                    ovbVar.setText(ii6.M0(2131743298, null));
                    return;
                } else {
                    return;
                }
            case 3:
                ((qc8) view).updateColors();
                return;
            case 4:
            case 5:
            case 9:
            default:
                return;
            case 6:
                yub yubVar = (yub) view;
                yubVar.updateColors();
                gzb.h(eyb.X5, yc8Var.getResourceProvider(), yubVar);
                yubVar.updateColors();
                if (i == rc8Var.W) {
                    if (yc8Var.a) {
                        i4 = 2131752288;
                    } else {
                        i4 = 2131743295;
                    }
                    yubVar.k(ii6.M0(i4, null), false);
                    return;
                }
                return;
            case 7:
                wl5 wl5Var = (wl5) view;
                if (i == rc8Var.b0) {
                    wl5Var.c(ii6.M0(2131743299, null), false);
                }
                gzb.h(eyb.X5, yc8Var.getResourceProvider(), wl5Var);
                return;
            case 8:
                ec8 ec8Var = (ec8) view;
                int i7 = i - rc8Var.c0;
                if (i7 >= 0 && i7 < arrayList.size()) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(i7);
                    ec8Var.a(i7, tL_starGiftUnique);
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = rc8Var.r;
                    if ((tL_emojiStatusCollectible != null && tL_emojiStatusCollectible.collectible_id == tL_starGiftUnique.id) || ((tL_peerColorCollectible = rc8Var.s) != null && tL_peerColorCollectible.collectible_id == tL_starGiftUnique.id)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ec8Var.b(z, false);
                    ec8Var.d.invalidate();
                    return;
                }
                return;
            case 10:
                rc8Var.G = view;
                xc8 xc8Var = rc8Var.F;
                arrayList2.clear();
                hashMap.clear();
                i5 = ((e) yc8Var).currentAccount;
                ArrayList arrayList3 = e7b.v(i5, false).I;
                arrayList2.add(ii6.M0(2131749883, null));
                int i8 = 0;
                int i9 = 0;
                while (i8 < arrayList3.size()) {
                    TL_stars.StarGift starGift = (TL_stars.StarGift) arrayList3.get(i8);
                    if ((!z3 || (z3 == i6 && starGift.peer_color_available)) && starGift.availability_resale > 0) {
                        if (rc8Var.L == starGift) {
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
                jc8 jc8Var = new jc8(this, (byte) 0);
                ArrayList arrayList4 = xc8Var.f;
                if (xc8Var.L == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                xc8Var.L = 0;
                xc8Var.h = jc8Var;
                arrayList4.clear();
                arrayList4.addAll(arrayList2);
                xc8Var.c.f();
                xc8Var.a(i9, z2);
                rc8Var.l(xc8Var);
                view.post(new gc8(rc8Var, (byte) 2));
                return;
            case 11:
                ((pc8) view).updateColors();
                return;
            case 12:
                k35 k35Var = (k35) view;
                int i10 = i - rc8Var.c0;
                if (rc8Var.K != null && i10 >= 0 && i10 < arrayList.size()) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(i10);
                    k35Var.h(tL_starGiftUnique2, false, false, false, true, false);
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = rc8Var.r;
                    if ((tL_emojiStatusCollectible2 == null || tL_emojiStatusCollectible2.collectible_id != tL_starGiftUnique2.id) && ((tL_peerColorCollectible2 = rc8Var.s) == null || tL_peerColorCollectible2.collectible_id != tL_starGiftUnique2.id)) {
                        z4 = false;
                    }
                    k35Var.f(z4, false);
                    return;
                }
                return;
        }
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        int i2;
        ayb aybVar;
        qc8 qc8Var;
        ayb aybVar2;
        ayb aybVar3;
        ayb aybVar4;
        int i3;
        ayb aybVar5;
        rc8 rc8Var = this.e;
        yc8 yc8Var = rc8Var.q0;
        switch (i) {
            case 1:
                Context context = rc8Var.getContext();
                i2 = ((e) yc8Var).currentAccount;
                aybVar = ((e) yc8Var).resourceProvider;
                uc8 uc8Var = new uc8(this.d ? 1 : 0, i2, aybVar, context);
                rc8Var.f = uc8Var;
                gzb.h(eyb.X5, yc8Var.getResourceProvider(), uc8Var);
                uc8Var.a(rc8Var.h, false);
                uc8Var.setOnColorClick(new jc8(this, (byte) 1));
                qc8Var = uc8Var;
                break;
            case 2:
            default:
                qc8Var = new ovb(rc8Var.getContext(), yc8Var.getResourceProvider());
                break;
            case 3:
                qc8 qc8Var2 = new qc8(rc8Var, rc8Var.getContext());
                rc8Var.E = qc8Var2;
                qc8Var2.b(false);
                qc8Var = qc8Var2;
                break;
            case 4:
                View n82Var = new n82(rc8Var.getContext(), (byte) 18);
                n82Var.setTag(-33024);
                qc8Var = n82Var;
                break;
            case 5:
                View view = new View(rc8Var.getContext());
                view.setTag(-33024);
                qc8Var = view;
                break;
            case 6:
                View yubVar = new yub(rc8Var.getContext(), yc8Var.getResourceProvider());
                gzb.h(eyb.X5, yc8Var.getResourceProvider(), yubVar);
                qc8Var = yubVar;
                break;
            case 7:
                Context context2 = rc8Var.getContext();
                aybVar2 = ((e) yc8Var).resourceProvider;
                View wl5Var = new wl5(context2, aybVar2);
                gzb.h(eyb.X5, yc8Var.getResourceProvider(), wl5Var);
                qc8Var = wl5Var;
                break;
            case 8:
                Context context3 = rc8Var.getContext();
                aybVar3 = ((e) yc8Var).resourceProvider;
                View ec8Var = new ec8(aybVar3, context3, false);
                ec8Var.setTag(-33024);
                qc8Var = ec8Var;
                break;
            case 9:
                Context context4 = this.c;
                aybVar4 = ((e) yc8Var).resourceProvider;
                ro4 ro4Var = new ro4(context4, aybVar4);
                ro4Var.setIsSingleCell(true);
                ro4Var.setViewType(35);
                ro4Var.setTag(-33024);
                qc8Var = ro4Var;
                break;
            case 10:
                View n82Var2 = new n82(rc8Var.getContext(), (byte) 19);
                n82Var2.setTag(-33024);
                qc8Var = n82Var2;
                break;
            case 11:
                qc8Var = new pc8(rc8Var, rc8Var.getContext());
                break;
            case 12:
                Context context5 = rc8Var.getContext();
                i3 = ((e) yc8Var).currentAccount;
                aybVar5 = ((e) yc8Var).resourceProvider;
                View k35Var = new k35(i3, aybVar5, context5);
                k35Var.setTag(-33024);
                qc8Var = k35Var;
                break;
        }
        return new fh9(qc8Var);
    }

    @Override
    public final void y(fh9 fh9Var) {
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible2;
        rc8 rc8Var = this.e;
        ArrayList arrayList = rc8Var.m0;
        int i = fh9Var.f;
        View view = fh9Var.a;
        if (i == 10) {
            rc8Var.G = view;
            view.post(new gc8(rc8Var, (byte) 2));
            return;
        }
        boolean z = true;
        if (i == 8) {
            ec8 ec8Var = (ec8) view;
            int b = fh9Var.b() - rc8Var.c0;
            if (b >= 0 && b < arrayList.size()) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(b);
                ec8Var.a(b, tL_starGiftUnique);
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = rc8Var.r;
                if ((tL_emojiStatusCollectible == null || tL_emojiStatusCollectible.collectible_id != tL_starGiftUnique.id) && ((tL_peerColorCollectible2 = rc8Var.s) == null || tL_peerColorCollectible2.collectible_id != tL_starGiftUnique.id)) {
                    z = false;
                }
                ec8Var.b(z, false);
            }
        } else if (i == 12) {
            k35 k35Var = (k35) view;
            int b2 = fh9Var.b() - rc8Var.c0;
            if (rc8Var.K != null && b2 >= 0 && b2 < arrayList.size()) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(b2);
                k35Var.h(tL_starGiftUnique2, false, false, false, true, false);
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = rc8Var.r;
                if ((tL_emojiStatusCollectible2 == null || tL_emojiStatusCollectible2.collectible_id != tL_starGiftUnique2.id) && ((tL_peerColorCollectible = rc8Var.s) == null || tL_peerColorCollectible.collectible_id != tL_starGiftUnique2.id)) {
                    z = false;
                }
                k35Var.f(z, false);
            }
        }
    }
}
