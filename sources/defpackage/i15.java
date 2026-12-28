package defpackage;

import android.content.Context;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class i15 extends o61 {
    public static final HashMap k0;
    public TLRPC.Document g0;
    public TLRPC.VideoSize h0;
    public boolean i0;
    public final ix3 j0;

    static {
        HashMap hashMap = new HashMap();
        k0 = hashMap;
        h50.s(1, hashMap, "1⃣", 3, "2⃣");
        h50.s(6, hashMap, "3⃣", 12, "4⃣");
        hashMap.put(24, "5⃣");
    }

    public i15(ob2 ob2Var, int i, wie wieVar) {
        super(ob2Var, i, wieVar);
        this.j0 = new ix3(this, ob2Var, (byte) 6);
    }

    @Override
    public final boolean C() {
        return this.j;
    }

    @Override
    public final void I(xa7 xa7Var, lm1 lm1Var) {
        if (lm1Var == null) {
            return;
        }
        this.a.playSoundEffect(0);
        K(xa7Var, lm1Var);
    }

    @Override
    public final void K(xa7 xa7Var, lm1 lm1Var) {
        TLRPC.Message message;
        int i = xa7Var.D;
        y92 y92Var = this.a;
        if (i == 25) {
            lm1 delegate = y92Var.getDelegate();
            if (delegate != null) {
                nm.h3(new rj4(this, delegate, (mcc) this.i.k.action, (byte) 9));
                return;
            }
            return;
        }
        String str = null;
        if (i == 18) {
            TLRPC.TL_premiumGiftOption tL_premiumGiftOption = new TLRPC.TL_premiumGiftOption();
            ibc ibcVar = this.i.k.action;
            tL_premiumGiftOption.amount = ibcVar.amount;
            tL_premiumGiftOption.months = xa7.g1(ibcVar);
            tL_premiumGiftOption.currency = ibcVar.currency;
            xa7 xa7Var2 = this.i;
            if (xa7Var2 != null && (xa7Var2.k.action instanceof mcc) && !V()) {
                str = ((mcc) this.i.k.action).slug;
            }
            String str2 = str;
            lm1 delegate2 = y92Var.getDelegate();
            if (delegate2 != null) {
                nm.h3(new mp1(this, delegate2, tL_premiumGiftOption, str2, (byte) 20));
                return;
            }
            return;
        }
        xa7 xa7Var3 = this.i;
        if (xa7Var3 != null && (message = xa7Var3.k) != null) {
            wie wieVar = y92Var.L0.J;
            ibc ibcVar2 = message.action;
            if (ibcVar2 instanceof occ) {
                Context context = y92Var.getContext();
                TLRPC.Message message2 = xa7Var3.k;
                int i2 = message2.date;
                cic cicVar = message2.from_id;
                cic cicVar2 = message2.peer_id;
                occ occVar = (occ) message2.action;
                TL_stars.StarsTransaction starsTransaction = new TL_stars.StarsTransaction();
                starsTransaction.title = null;
                starsTransaction.description = null;
                starsTransaction.photo = null;
                ?? tLObject = new TLObject();
                starsTransaction.peer = tLObject;
                tLObject.peer = cicVar;
                starsTransaction.date = i2;
                starsTransaction.amount = TL_stars.StarsAmount.ofStars(occVar.stars);
                starsTransaction.id = occVar.transaction_id;
                starsTransaction.gift = true;
                starsTransaction.sent_by = cicVar;
                starsTransaction.received_by = cicVar2;
                s7b.t1(context, false, 0L, this.c, starsTransaction, wieVar);
            } else if (ibcVar2 instanceof sdc) {
                Context context2 = y92Var.getContext();
                TLRPC.Message message3 = xa7Var3.k;
                int i3 = message3.date;
                cic cicVar3 = message3.from_id;
                cic cicVar4 = message3.peer_id;
                sdc sdcVar = (sdc) message3.action;
                TL_stars.StarsTransaction starsTransaction2 = new TL_stars.StarsTransaction();
                starsTransaction2.title = null;
                starsTransaction2.description = null;
                starsTransaction2.photo = null;
                ?? tLObject2 = new TLObject();
                starsTransaction2.peer = tLObject2;
                tLObject2.peer = sdcVar.boost_peer;
                starsTransaction2.date = i3;
                starsTransaction2.amount = TL_stars.StarsAmount.ofStars(sdcVar.stars);
                starsTransaction2.id = sdcVar.transaction_id;
                starsTransaction2.gift = true;
                starsTransaction2.flags |= 8192;
                starsTransaction2.giveaway_post_id = sdcVar.giveaway_msg_id;
                starsTransaction2.sent_by = cicVar3;
                starsTransaction2.received_by = cicVar4;
                s7b.t1(context2, false, 0L, this.c, starsTransaction2, wieVar);
            } else if (ibcVar2 instanceof pcc) {
                Context context3 = y92Var.getContext();
                TLRPC.Message message4 = xa7Var3.k;
                int i4 = message4.date;
                cic cicVar5 = message4.from_id;
                cic cicVar6 = message4.peer_id;
                pcc pccVar = (pcc) message4.action;
                TL_stars.StarsTransaction starsTransaction3 = new TL_stars.StarsTransaction();
                starsTransaction3.title = null;
                starsTransaction3.description = null;
                starsTransaction3.photo = null;
                ?? tLObject3 = new TLObject();
                starsTransaction3.peer = tLObject3;
                tLObject3.peer = cicVar5;
                starsTransaction3.date = i4;
                TL_stars.TL_starsTonAmount tL_starsTonAmount = new TL_stars.TL_starsTonAmount();
                starsTransaction3.amount = tL_starsTonAmount;
                tL_starsTonAmount.amount = pccVar.cryptoAmount;
                starsTransaction3.id = pccVar.transaction_id;
                starsTransaction3.gift = true;
                starsTransaction3.sent_by = cicVar5;
                starsTransaction3.received_by = cicVar6;
                s7b.t1(context3, false, 0L, this.c, starsTransaction3, wieVar);
            } else if (ibcVar2 instanceof cec) {
                if (!((cec) ibcVar2).forceIn) {
                    c3b c3bVar = new c3b(y92Var.getContext(), this.c, xa7.E0(xa7Var3.k), this.d, null);
                    c3bVar.l2(xa7Var3, null);
                    c3bVar.show();
                }
            } else if (ibcVar2 instanceof gec) {
                if (((gec) ibcVar2).gift.burned) {
                    e T = LaunchActivity.T();
                    if (T != null) {
                        du2.v(null, 2131743329, u41.b0(T), 2131624021, 36);
                        return;
                    }
                    return;
                }
                c3b c3bVar2 = new c3b(y92Var.getContext(), this.c, xa7.E0(xa7Var3.k), this.d, null);
                c3bVar2.l2(xa7Var3, null);
                c3bVar2.show();
            } else if (ibcVar2 instanceof wdc) {
                uwb uwbVar = ((wdc) ibcVar2).theme;
                if (uwbVar instanceof wwb) {
                    TL_stars.StarGift starGift = ((wwb) uwbVar).gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        c3b c3bVar3 = new c3b(y92Var.getContext(), this.c, 0L, this.d, null);
                        c3bVar3.n2(starGift.slug, (TL_stars.TL_starGiftUnique) starGift, null);
                        c3bVar3.show();
                    }
                }
            }
        }
    }

    @Override
    public final void P(defpackage.xa7 r23, boolean r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i15.P(xa7, boolean):void");
    }

    public final boolean V() {
        xa7 xa7Var = this.i;
        if (xa7Var != null) {
            TLRPC.Message message = xa7Var.k;
            ibc ibcVar = message.action;
            if (((ibcVar instanceof mcc) || (ibcVar instanceof occ)) && (message.from_id instanceof tic)) {
                return n6f.D(gj7.w1(this.c).b2(Long.valueOf(this.i.k.from_id.user_id)));
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean i() {
        int i;
        xa7 xa7Var = this.i;
        if (xa7Var == null || (i = xa7Var.D) == 18 || i == 25) {
            return false;
        }
        if (i != 30) {
            return true;
        }
        ibc ibcVar = xa7Var.k.action;
        if ((ibcVar instanceof occ) || (ibcVar instanceof cec) || (ibcVar instanceof gec)) {
            return false;
        }
        return true;
    }

    @Override
    public final void l(CharSequence charSequence) {
        TLRPC.TL_textWithEntities tL_textWithEntities;
        String str;
        CharSequence charSequence2;
        int i;
        String str2;
        String a0;
        boolean z;
        boolean z2;
        boolean z3;
        int i2;
        TL_stars.StarGift starGift;
        String str3;
        boolean z4;
        CharSequence X2;
        String M0;
        String str4;
        String str5;
        SpannableStringBuilder spannableStringBuilder;
        String q;
        int i3;
        int i4;
        char c;
        Object valueOf;
        cic cicVar;
        int i5;
        String M02;
        String str6;
        String M03;
        String G;
        SpannableStringBuilder spannableStringBuilder2;
        String a02;
        xa7 xa7Var = this.i;
        int i6 = xa7Var.D;
        y92 y92Var = this.a;
        int i7 = this.c;
        TextPaint textPaint = this.g;
        if (i6 == 25) {
            int M = this.n - nm.M(16.0f);
            TextPaint textPaint2 = this.f;
            textPaint2.setTextSize(nm.M(14.0f));
            textPaint.setTextSize(nm.M(13.0f));
            mcc mccVar = (mcc) this.i.k.action;
            int g1 = xa7.g1(mccVar);
            tub O0 = gj7.w1(i7).O0(Long.valueOf(-fj3.n(mccVar.boost_peer)));
            if (O0 == null) {
                str6 = null;
            } else {
                str6 = O0.title;
            }
            boolean z5 = mccVar.via_giveaway;
            if (mccVar.unclaimed) {
                M03 = ki6.M0(2131753131, null);
            } else {
                M03 = ki6.M0(2131753497, null);
            }
            if (g1 == 12) {
                G = ki6.G(1, "BoldYears", new Object[0]);
            } else {
                G = ki6.G(g1, "BoldMonths", new Object[0]);
            }
            if (z5) {
                if (mccVar.unclaimed) {
                    spannableStringBuilder2 = new SpannableStringBuilder(nm.X2(ki6.a0(null, null, 2131753121, str6)));
                    spannableStringBuilder2.append((CharSequence) "\n\n");
                    ss6.v(null, null, 2131753130, new Object[]{G}, spannableStringBuilder2);
                } else {
                    spannableStringBuilder2 = new SpannableStringBuilder(nm.X2(ki6.a0(null, null, 2131753262, str6)));
                    spannableStringBuilder2.append((CharSequence) "\n\n");
                    ss6.v(null, null, 2131753263, new Object[]{G}, spannableStringBuilder2);
                }
            } else {
                if (str6 == null) {
                    a02 = ki6.M0(2131753265, null);
                } else {
                    a02 = ki6.a0(null, null, 2131753266, str6);
                }
                spannableStringBuilder2 = new SpannableStringBuilder(nm.X2(a02));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                ss6.v(null, null, 2131753267, new Object[]{G}, spannableStringBuilder2);
            }
            String M04 = ki6.M0(2131753264, null);
            SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(M03);
            valueOf2.setSpan(new a3f(nm.o()), 0, valueOf2.length(), 33);
            Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
            this.y = new StaticLayout(valueOf2, textPaint2, M, alignment, 1.1f, 0.0f, false);
            this.B = null;
            this.A = null;
            n61 n61Var = this.H;
            if (n61Var != null) {
                nn.release(n61Var.i.a, n61Var.h);
            }
            n61 n61Var2 = new n61(this);
            this.H = n61Var2;
            n61Var2.a(M, textPaint, spannableStringBuilder2);
            SpannableStringBuilder valueOf3 = SpannableStringBuilder.valueOf(M04);
            valueOf3.setSpan(new a3f(nm.o()), 0, valueOf3.length(), 33);
            this.D = false;
            this.E = 0;
            this.L = null;
            StaticLayout staticLayout = new StaticLayout(valueOf3, (TextPaint) y92Var.S("paintChatActionText"), M, alignment, 1.0f, 0.0f, false);
            this.M = staticLayout;
            this.O = true;
            this.N = o61.H(staticLayout);
        } else if (i6 == 30) {
            qzc b2 = gj7.w1(i7).b2(Long.valueOf(xa7.E0(xa7Var.k)));
            ibc ibcVar = xa7Var.k.action;
            if (ibcVar instanceof occ) {
                CharSequence H = ki6.H(',', "ActionGiftStarsTitle", (int) ((occ) ibcVar).stars);
                if (xa7Var.b4()) {
                    M02 = ki6.a0(null, null, 2131754624, n6f.l(b2));
                } else {
                    M02 = ki6.M0(2131754623, null);
                }
                n(H, null, nm.X2(M02), false, ki6.M0(2131754619, null), 11, null, this.n, true);
            } else if ((ibcVar instanceof gec) && ((gec) ibcVar).refunded) {
                long e = b6f.h(i7).e();
                gec gecVar = (gec) xa7Var.k.action;
                if (xa7Var.b4() != (!gecVar.upgrade)) {
                    e = xa7.E0(xa7Var.k);
                }
                qzc b22 = gj7.w1(i7).b2(Long.valueOf(e));
                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                if (gecVar.prepaid_upgrade) {
                    i5 = 2131750308;
                } else {
                    i5 = 2131750317;
                }
                spannableStringBuilder3.append((CharSequence) ki6.M0(i5, null)).append((CharSequence) " ");
                if (b22 != null && b22.photo != null) {
                    spannableStringBuilder3.append((CharSequence) "a ");
                    fe0 fe0Var = new fe0(18.0f, i7, y92Var);
                    fe0Var.e(b22);
                    spannableStringBuilder3.setSpan(fe0Var, spannableStringBuilder3.length() - 2, spannableStringBuilder3.length() - 1, 33);
                }
                spannableStringBuilder3.append((CharSequence) n6f.l(b22));
                n(spannableStringBuilder3, null, ki6.M0(2131750309, null), false, ki6.M0(2131754619, null), 12, ki6.M0(2131749760, null), this.n, true);
            } else if (ibcVar instanceof cec) {
                cec cecVar = (cec) ibcVar;
                long j = cecVar.convert_stars;
                long e2 = b6f.h(i7).e();
                cic cicVar2 = cecVar.peer;
                if (cicVar2 != null && (!cecVar.prepaid_upgrade || (cicVar2 instanceof pic))) {
                    z = true;
                } else {
                    z = false;
                }
                if (xa7.E0(xa7Var.k) == e2 && !z) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                long d1 = xa7Var.d1();
                if (!cecVar.prepaid_upgrade && (cicVar = cecVar.from_id) != null) {
                    d1 = fj3.n(cicVar);
                }
                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
                boolean z6 = z;
                TLObject f2 = gj7.w1(i7).f2(d1);
                long n = fj3.n(cecVar.to_id);
                boolean z7 = z2;
                TLObject f22 = gj7.w1(i7).f2(n);
                if (cecVar.can_upgrade && !cecVar.converted && cecVar.upgrade_stars > 0 && !cecVar.upgraded) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (n != 0 && cecVar.auction_acquired && f22 != null) {
                    spannableStringBuilder4.append((CharSequence) ki6.M0(2131750314, null)).append((CharSequence) " ");
                    if (!(f22 instanceof qzc) ? !(!(f22 instanceof tub) || ((tub) f22).photo == null) : ((qzc) f22).photo != null) {
                        spannableStringBuilder4.append((CharSequence) "a ");
                        fe0 fe0Var2 = new fe0(18.0f, i7, y92Var);
                        sd0 sd0Var = fe0Var2.c;
                        sd0Var.q(f22);
                        fe0Var2.b.S(f22, sd0Var, null);
                        spannableStringBuilder4.setSpan(fe0Var2, spannableStringBuilder4.length() - 2, spannableStringBuilder4.length() - 1, 33);
                    }
                    spannableStringBuilder4.append((CharSequence) fj3.t(f22));
                } else if (z7) {
                    if (cecVar.gift_num > 0 && (starGift = cecVar.gift) != null && (str3 = starGift.title) != null) {
                        spannableStringBuilder4.append((CharSequence) str3).append((CharSequence) " #").append((CharSequence) ki6.E(cecVar.gift_num, ','));
                    } else {
                        spannableStringBuilder4.append((CharSequence) ki6.M0(2131750319, null));
                    }
                } else {
                    if (cecVar.prepaid_upgrade) {
                        i2 = 2131750308;
                    } else {
                        i2 = 2131750317;
                    }
                    spannableStringBuilder4.append((CharSequence) ki6.M0(i2, null)).append((CharSequence) " ");
                    if (!(f2 instanceof qzc) ? !(!(f2 instanceof tub) || ((tub) f2).photo == null) : ((qzc) f2).photo != null) {
                        spannableStringBuilder4.append((CharSequence) "a ");
                        fe0 fe0Var3 = new fe0(18.0f, i7, y92Var);
                        sd0 sd0Var2 = fe0Var3.c;
                        sd0Var2.q(f2);
                        fe0Var3.b.S(f2, sd0Var2, null);
                        spannableStringBuilder4.setSpan(fe0Var3, spannableStringBuilder4.length() - 2, spannableStringBuilder4.length() - 1, 33);
                    }
                    spannableStringBuilder4.append((CharSequence) fj3.t(f2));
                }
                int g = ((int) gj7.w1(i7).r4.L3.g(TimeUnit.SECONDS)) - (ConnectionsManager.getInstance(i7).getCurrentTime() - xa7Var.k.date);
                if (((xa7Var.b4() && !z7) || !cecVar.converted) && cecVar.convert_stars > 0 && g > 0 && !cecVar.refunded) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (cecVar.refunded) {
                    X2 = ki6.M0(2131750345, null);
                } else {
                    TLRPC.TL_textWithEntities tL_textWithEntities2 = cecVar.message;
                    if (tL_textWithEntities2 != null && !TextUtils.isEmpty(tL_textWithEntities2.text)) {
                        SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(cecVar.message.text);
                        textPaint.setTextSize(nm.M(13.0f));
                        xa7.b(spannableStringBuilder5, cecVar.message.entities, false, false, true, true, 0);
                        X2 = xa7.P5(nz3.m(spannableStringBuilder5, textPaint.getFontMetricsInt(), false, null, 0), cecVar.message.entities, textPaint.getFontMetricsInt(), false);
                    } else if (cecVar.auction_acquired) {
                        X2 = ki6.a0(null, null, 2131750300, ki6.E(cecVar.gift.stars + cecVar.upgrade_stars, ','));
                    } else if (z6) {
                        if (cecVar.converted) {
                            X2 = ki6.H(',', "Gift2ActionConvertedInfo", (int) j);
                        } else if (z4 && j > 0) {
                            X2 = nm.X2(ki6.H(',', "Gift2ActionInfoChannel", (int) j));
                        } else {
                            X2 = nm.X2(ki6.M0(2131750338, null));
                        }
                    } else if (z7) {
                        if (cecVar.converted && j > 0) {
                            X2 = ki6.H(',', "Gift2ActionConvertedInfo", (int) j);
                        } else if (cecVar.can_upgrade) {
                            X2 = nm.X2(ki6.M0(2131750322, null));
                        } else {
                            X2 = nm.X2(ki6.M0(2131750323, null));
                        }
                    } else if (z3) {
                        if (xa7Var.b4()) {
                            M0 = ki6.a0(null, null, 2131750310, n6f.l(b2));
                        } else {
                            M0 = ki6.M0(2131750311, null);
                        }
                        X2 = nm.X2(M0);
                    } else if (xa7Var.b4()) {
                        if (z4 && j > 0) {
                            X2 = nm.X2(ki6.K("Gift2ActionOutInfo", (int) j, ',', n6f.l(b2)));
                        } else if (cecVar.can_upgrade) {
                            X2 = nm.X2(ki6.a0(null, null, 2131750331, n6f.l(b2)));
                        } else {
                            X2 = nm.X2(ki6.a0(null, null, 2131750332, n6f.l(b2)));
                        }
                    } else if (cecVar.converted) {
                        X2 = ki6.H(',', "Gift2ActionConvertedInfo", (int) j);
                    } else if (cecVar.saved) {
                        if (!z4) {
                            X2 = ki6.M0(2131750346, null);
                        } else {
                            X2 = ki6.M0(2131750325, null);
                        }
                    } else if (!z4) {
                        X2 = ki6.M0(2131750347, null);
                    } else {
                        X2 = nm.X2(ki6.H(',', "Gift2ActionInfo", (int) j));
                    }
                }
                TL_stars.StarGift starGift2 = cecVar.gift;
                if (starGift2 != null && starGift2.limited) {
                    int i8 = starGift2.availability_total;
                    if (i8 > 1500) {
                        c = 0;
                        valueOf = nm.p0(i8, 0);
                    } else {
                        c = 0;
                        valueOf = Integer.valueOf(i8);
                    }
                    Object[] objArr = new Object[1];
                    objArr[c] = valueOf;
                    str4 = null;
                    str5 = ki6.a0(null, null, 2131750013, objArr);
                } else {
                    str4 = null;
                    str5 = null;
                }
                CharSequence M05 = ki6.M0(2131754619, str4);
                SpannableStringBuilder spannableStringBuilder6 = M05;
                spannableStringBuilder6 = M05;
                if (!xa7Var.b4() && z3) {
                    SpannableStringBuilder spannableStringBuilder7 = new SpannableStringBuilder();
                    spannableStringBuilder7.append("^  ");
                    so2 so2Var = new so2(2131231228, 0);
                    so2Var.L = 0.8f;
                    so2Var.M = 0.8f;
                    spannableStringBuilder7.setSpan(so2Var, 0, 1, 33);
                    spannableStringBuilder7.append(ki6.M0(2131749751, null));
                    spannableStringBuilder6 = spannableStringBuilder7;
                }
                TL_stars.StarGift starGift3 = cecVar.gift;
                if (starGift3 != null && starGift3.released_by != null && (q = fj3.q(gj7.w1(i7).f2(fj3.n(cecVar.gift.released_by)))) != null) {
                    String a03 = ki6.a0(null, null, 2131750327, "@".concat(q));
                    int[] iArr = c3b.E3;
                    int indexOf = a03.indexOf("**");
                    int indexOf2 = a03.indexOf("**", indexOf + 1);
                    String replace = a03.replace("**", "");
                    if (indexOf >= 0 && indexOf2 >= 0 && (i4 = indexOf2 - indexOf) > 2) {
                        i3 = i4 - 2;
                    } else {
                        indexOf = -1;
                        i3 = 0;
                    }
                    spannableStringBuilder = new SpannableStringBuilder(replace);
                    if (indexOf >= 0) {
                        spannableStringBuilder.setSpan(new za2((byte) 1), indexOf, i3 + indexOf, 0);
                    }
                } else {
                    spannableStringBuilder = null;
                }
                n(spannableStringBuilder4, spannableStringBuilder, X2, false, spannableStringBuilder6, 11, str5, this.n, true);
            } else if (ibcVar instanceof pcc) {
                n(ki6.M0(2131754617, null), null, xa7Var.v, false, ki6.M0(2131754619, null), 11, null, this.n, true);
            } else {
                n(ki6.M0(2131754546, null), null, xa7Var.v, false, ki6.M0(2131754619, null), 11, null, this.n, true);
            }
        } else if (i6 == 31) {
            TL_stars.StarGift starGift4 = ((wwb) ((wdc) xa7Var.k.action).theme).gift;
            StringBuilder sb = new StringBuilder();
            sb.append(starGift4.title);
            sb.append(" #");
            String m = ss6.m(starGift4.num, ',', sb);
            long d12 = xa7Var.d1();
            if (b6f.h(i7).e() == d12) {
                str2 = null;
                a0 = ki6.a0(null, null, 2131749268, m);
            } else {
                str2 = null;
                a0 = ki6.a0(null, null, 2131749269, fj3.r(i7, d12), m);
            }
            n(null, null, nm.X2(a0), false, ki6.M0(2131749270, str2), 11, null, this.n, true);
        } else if (i6 == 18) {
            ibc ibcVar2 = xa7Var.k.action;
            if (ibcVar2 instanceof ncc) {
                tL_textWithEntities = ((ncc) ibcVar2).message;
            } else if (ibcVar2 instanceof mcc) {
                tL_textWithEntities = ((mcc) ibcVar2).message;
            } else {
                tL_textWithEntities = null;
            }
            if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
                SpannableStringBuilder spannableStringBuilder8 = new SpannableStringBuilder(tL_textWithEntities.text);
                textPaint.setTextSize(nm.M(13.0f));
                xa7.b(spannableStringBuilder8, tL_textWithEntities.entities, false, false, true, true, 0);
                str = null;
                charSequence2 = xa7.P5(nz3.m(spannableStringBuilder8, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
            } else {
                str = null;
                charSequence2 = null;
            }
            if (charSequence2 == null) {
                charSequence2 = ki6.M0(2131754634, str);
            }
            CharSequence charSequence3 = charSequence2;
            xa7 xa7Var2 = this.i;
            if (xa7Var2 != null && (xa7Var2.k.action instanceof mcc) && !V()) {
                i = 2131749349;
            } else {
                i = 2131754627;
            }
            CharSequence M06 = ki6.M0(i, null);
            int g12 = xa7.g1(xa7Var.k.action);
            if (g12 >= 1) {
                n(ki6.H(',', "ActionGiftPremiumTitle2", g12), null, charSequence3, true, M06, 11, null, this.n, false);
            } else {
                n(ki6.H(',', "ActionGiftPremiumTitle2Days", xa7Var.k.action.days), null, charSequence3, true, M06, 11, null, this.n, false);
            }
        }
    }

    @Override
    public final int x() {
        xa7 xa7Var = this.i;
        if (xa7Var != null && xa7Var.D == 30) {
            return nm.M(16.0f);
        }
        return 0;
    }

    @Override
    public final int z() {
        xa7 xa7Var = this.i;
        if (xa7Var != null && xa7Var.D == 30) {
            return 14;
        }
        return 16;
    }
}
