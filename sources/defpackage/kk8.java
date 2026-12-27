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
public final class kk8 extends no9 {
    public final Context c;
    public final boolean d;
    public final rk8 e;

    public kk8(rk8 rk8Var, Context context, int i) {
        this.e = rk8Var;
        this.c = context;
        this.d = i;
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        int i = pp9Var.f;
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
        rk8 rk8Var = this.e;
        if (i != rk8Var.V && i != rk8Var.k0 && i != rk8Var.a0 && i != rk8Var.d0) {
            if (i == rk8Var.U) {
                return 1;
            }
            if (i == rk8Var.W) {
                return 3;
            }
            if (i == rk8Var.b0) {
                return 5;
            }
            if (i == rk8Var.c0) {
                return 6;
            }
            if (i == rk8Var.l0) {
                return 10;
            }
            if (i == rk8Var.m0) {
                return 11;
            }
            if (i == rk8Var.e0) {
                return 7;
            }
            if (i >= rk8Var.f0 && i < rk8Var.g0) {
                if (rk8Var.O == null) {
                    return 8;
                }
                return 12;
            } else if (i >= rk8Var.h0 && i < rk8Var.i0) {
                return 9;
            } else {
                if (i == rk8Var.o0 - 1 || i == rk8Var.n0) {
                    return 4;
                }
                return 2;
            }
        }
        return 2;
    }

    @Override
    public final void t(pp9 pp9Var, int i) {
        int i2;
        String M0;
        int i3;
        int i4;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible;
        boolean z;
        int i5;
        boolean z2;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible2;
        View view = pp9Var.a;
        rk8 rk8Var = this.e;
        HashMap hashMap = rk8Var.Q;
        ArrayList arrayList = rk8Var.p0;
        yk8 yk8Var = rk8Var.t0;
        ArrayList arrayList2 = rk8Var.P;
        int d = d(i);
        boolean z3 = this.d;
        int i6 = 1;
        r11 = true;
        boolean z4 = true;
        switch (d) {
            case 1:
                qsd.h(ord.X5, yk8Var.getResourceProvider(), view);
                ((uk8) view).updateColors();
                return;
            case 2:
                xod xodVar = (xod) view;
                xodVar.setFixedSize(0);
                if (i == rk8Var.V) {
                    if (z3) {
                        if (yk8Var.a) {
                            i3 = 2131752367;
                        } else {
                            i3 = 2131743201;
                        }
                        M0 = qo6.M0(i3, null);
                    } else {
                        if (yk8Var.a) {
                            i2 = 2131752251;
                        } else {
                            i2 = 2131743183;
                        }
                        M0 = qo6.M0(i2, null);
                    }
                    xodVar.setText(an.I2(an.S2(M0, -1, 0, new vc8(this, z3 ? 1 : 0), null), true));
                    return;
                } else if (i == rk8Var.d0) {
                    xodVar.setText("");
                    xodVar.setFixedSize(12);
                    return;
                } else if (i == rk8Var.k0) {
                    xodVar.setText(qo6.M0(2131743189, null));
                    return;
                } else {
                    return;
                }
            case 3:
                ((qk8) view).updateColors();
                return;
            case 4:
            case 5:
            case 9:
            default:
                return;
            case 6:
                hod hodVar = (hod) view;
                hodVar.updateColors();
                qsd.h(ord.X5, yk8Var.getResourceProvider(), hodVar);
                hodVar.updateColors();
                if (i == rk8Var.c0) {
                    if (yk8Var.a) {
                        i4 = 2131752253;
                    } else {
                        i4 = 2131743186;
                    }
                    hodVar.k(qo6.M0(i4, null), false);
                    return;
                }
                return;
            case 7:
                or5 or5Var = (or5) view;
                if (i == rk8Var.e0) {
                    or5Var.c(qo6.M0(2131743190, null), false);
                }
                qsd.h(ord.X5, yk8Var.getResourceProvider(), or5Var);
                return;
            case 8:
                fk8 fk8Var = (fk8) view;
                int i7 = i - rk8Var.f0;
                if (i7 >= 0 && i7 < arrayList.size()) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(i7);
                    fk8Var.a(i7, tL_starGiftUnique);
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = rk8Var.r;
                    if ((tL_emojiStatusCollectible != null && tL_emojiStatusCollectible.collectible_id == tL_starGiftUnique.id) || ((tL_peerColorCollectible = rk8Var.s) != null && tL_peerColorCollectible.collectible_id == tL_starGiftUnique.id)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    fk8Var.b(z, false);
                    fk8Var.d.invalidate();
                    return;
                }
                return;
            case 10:
                rk8Var.J = view;
                xk8 xk8Var = rk8Var.I;
                arrayList2.clear();
                hashMap.clear();
                i5 = ((e) yk8Var).currentAccount;
                ArrayList arrayList3 = sgb.v(i5, false).I;
                arrayList2.add(qo6.M0(2131749812, null));
                int i8 = 0;
                int i9 = 0;
                while (i8 < arrayList3.size()) {
                    TL_stars.StarGift starGift = (TL_stars.StarGift) arrayList3.get(i8);
                    if ((!z3 || (z3 == i6 && starGift.peer_color_available)) && starGift.availability_resale > 0) {
                        if (rk8Var.O == starGift) {
                            i9 = arrayList2.size();
                        }
                        hashMap.put(Integer.valueOf(arrayList2.size()), starGift);
                        TextPaint textPaint = new TextPaint(i6);
                        textPaint.setTextSize(an.M(14.0f));
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
                        ao aoVar = new ao(starGift.getDocument(), textPaint.getFontMetricsInt());
                        aoVar.size = an.M(14.0f);
                        spannableStringBuilder.setSpan(aoVar, 0, 1, 33);
                        spannableStringBuilder.append(starGift.title);
                        arrayList2.add(spannableStringBuilder);
                    }
                    i8++;
                    i6 = 1;
                }
                jk8 jk8Var = new jk8(this, (byte) 0);
                ArrayList arrayList4 = xk8Var.f;
                if (xk8Var.O == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                xk8Var.O = 0;
                xk8Var.h = jk8Var;
                arrayList4.clear();
                arrayList4.addAll(arrayList2);
                xk8Var.c.f();
                xk8Var.a(i9, z2);
                rk8Var.l(xk8Var);
                view.post(new hk8(rk8Var, (byte) 2));
                return;
            case 11:
                ((pk8) view).updateColors();
                return;
            case 12:
                r85 r85Var = (r85) view;
                int i10 = i - rk8Var.f0;
                if (rk8Var.N != null && i10 >= 0 && i10 < arrayList.size()) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(i10);
                    r85Var.h(tL_starGiftUnique2, false, false, false, true, false);
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = rk8Var.r;
                    if ((tL_emojiStatusCollectible2 == null || tL_emojiStatusCollectible2.collectible_id != tL_starGiftUnique2.id) && ((tL_peerColorCollectible2 = rk8Var.s) == null || tL_peerColorCollectible2.collectible_id != tL_starGiftUnique2.id)) {
                        z4 = false;
                    }
                    r85Var.f(z4, false);
                    return;
                }
                return;
        }
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        int i2;
        krd krdVar;
        qk8 qk8Var;
        krd krdVar2;
        krd krdVar3;
        krd krdVar4;
        int i3;
        krd krdVar5;
        rk8 rk8Var = this.e;
        yk8 yk8Var = rk8Var.t0;
        switch (i) {
            case 1:
                Context context = rk8Var.getContext();
                i2 = ((e) yk8Var).currentAccount;
                krdVar = ((e) yk8Var).resourceProvider;
                uk8 uk8Var = new uk8(this.d ? 1 : 0, i2, krdVar, context);
                rk8Var.f = uk8Var;
                qsd.h(ord.X5, yk8Var.getResourceProvider(), uk8Var);
                uk8Var.a(rk8Var.h, false);
                uk8Var.setOnColorClick(new jk8(this, (byte) 1));
                qk8Var = uk8Var;
                break;
            case 2:
            default:
                qk8Var = new xod(rk8Var.getContext(), yk8Var.getResourceProvider());
                break;
            case 3:
                qk8 qk8Var2 = new qk8(rk8Var, rk8Var.getContext());
                rk8Var.H = qk8Var2;
                qk8Var2.b(false);
                qk8Var = qk8Var2;
                break;
            case 4:
                View ga2Var = new ga2(rk8Var.getContext(), (byte) 18);
                ga2Var.setTag(-33024);
                qk8Var = ga2Var;
                break;
            case 5:
                View view = new View(rk8Var.getContext());
                view.setTag(-33024);
                qk8Var = view;
                break;
            case 6:
                View hodVar = new hod(rk8Var.getContext(), yk8Var.getResourceProvider());
                qsd.h(ord.X5, yk8Var.getResourceProvider(), hodVar);
                qk8Var = hodVar;
                break;
            case 7:
                Context context2 = rk8Var.getContext();
                krdVar2 = ((e) yk8Var).resourceProvider;
                View or5Var = new or5(context2, krdVar2);
                qsd.h(ord.X5, yk8Var.getResourceProvider(), or5Var);
                qk8Var = or5Var;
                break;
            case 8:
                Context context3 = rk8Var.getContext();
                krdVar3 = ((e) yk8Var).resourceProvider;
                View fk8Var = new fk8(krdVar3, context3, false);
                fk8Var.setTag(-33024);
                qk8Var = fk8Var;
                break;
            case 9:
                Context context4 = this.c;
                krdVar4 = ((e) yk8Var).resourceProvider;
                it4 it4Var = new it4(context4, krdVar4);
                it4Var.setIsSingleCell(true);
                it4Var.setViewType(35);
                it4Var.setTag(-33024);
                qk8Var = it4Var;
                break;
            case 10:
                View ga2Var2 = new ga2(rk8Var.getContext(), (byte) 19);
                ga2Var2.setTag(-33024);
                qk8Var = ga2Var2;
                break;
            case 11:
                qk8Var = new pk8(rk8Var, rk8Var.getContext());
                break;
            case 12:
                Context context5 = rk8Var.getContext();
                i3 = ((e) yk8Var).currentAccount;
                krdVar5 = ((e) yk8Var).resourceProvider;
                View r85Var = new r85(i3, krdVar5, context5);
                r85Var.setTag(-33024);
                qk8Var = r85Var;
                break;
        }
        return new pp9(qk8Var);
    }

    @Override
    public final void y(pp9 pp9Var) {
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible2;
        rk8 rk8Var = this.e;
        ArrayList arrayList = rk8Var.p0;
        int i = pp9Var.f;
        View view = pp9Var.a;
        if (i == 10) {
            rk8Var.J = view;
            view.post(new hk8(rk8Var, (byte) 2));
            return;
        }
        boolean z = true;
        if (i == 8) {
            fk8 fk8Var = (fk8) view;
            int b = pp9Var.b() - rk8Var.f0;
            if (b >= 0 && b < arrayList.size()) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(b);
                fk8Var.a(b, tL_starGiftUnique);
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = rk8Var.r;
                if ((tL_emojiStatusCollectible == null || tL_emojiStatusCollectible.collectible_id != tL_starGiftUnique.id) && ((tL_peerColorCollectible2 = rk8Var.s) == null || tL_peerColorCollectible2.collectible_id != tL_starGiftUnique.id)) {
                    z = false;
                }
                fk8Var.b(z, false);
            }
        } else if (i == 12) {
            r85 r85Var = (r85) view;
            int b2 = pp9Var.b() - rk8Var.f0;
            if (rk8Var.N != null && b2 >= 0 && b2 < arrayList.size()) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(b2);
                r85Var.h(tL_starGiftUnique2, false, false, false, true, false);
                TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = rk8Var.r;
                if ((tL_emojiStatusCollectible2 == null || tL_emojiStatusCollectible2.collectible_id != tL_starGiftUnique2.id) && ((tL_peerColorCollectible = rk8Var.s) == null || tL_peerColorCollectible.collectible_id != tL_starGiftUnique2.id)) {
                    z = false;
                }
                r85Var.f(z, false);
            }
        }
    }
}
