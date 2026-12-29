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
public final class j15 extends p61 {
    public static final HashMap k0;
    public TLRPC.Document g0;
    public TLRPC.VideoSize h0;
    public boolean i0;
    public final jx3 j0;

    static {
        HashMap hashMap = new HashMap();
        k0 = hashMap;
        h50.s(1, hashMap, "1⃣", 3, "2⃣");
        h50.s(6, hashMap, "3⃣", 12, "4⃣");
        hashMap.put(24, "5⃣");
    }

    public j15(pb2 pb2Var, int i, ule uleVar) {
        super(pb2Var, i, uleVar);
        this.j0 = new jx3(this, pb2Var, (byte) 6);
    }

    @Override
    public final boolean C() {
        return this.j;
    }

    @Override
    public final void I(dc7 dc7Var, mm1 mm1Var) {
        if (mm1Var == null) {
            return;
        }
        this.a.playSoundEffect(0);
        K(dc7Var, mm1Var);
    }

    @Override
    public final void K(dc7 dc7Var, mm1 mm1Var) {
        TLRPC.Message message;
        int i = dc7Var.D;
        z92 z92Var = this.a;
        if (i == 25) {
            mm1 delegate = z92Var.getDelegate();
            if (delegate != null) {
                nm.h3(new oj4(this, delegate, (efc) this.i.k.action, (byte) 10));
                return;
            }
            return;
        }
        String str = null;
        if (i == 18) {
            TLRPC.TL_premiumGiftOption tL_premiumGiftOption = new TLRPC.TL_premiumGiftOption();
            aec aecVar = this.i.k.action;
            tL_premiumGiftOption.amount = aecVar.amount;
            tL_premiumGiftOption.months = dc7.g1(aecVar);
            tL_premiumGiftOption.currency = aecVar.currency;
            dc7 dc7Var2 = this.i;
            if (dc7Var2 != null && (dc7Var2.k.action instanceof efc) && !V()) {
                str = ((efc) this.i.k.action).slug;
            }
            String str2 = str;
            mm1 delegate2 = z92Var.getDelegate();
            if (delegate2 != null) {
                nm.h3(new qp1(this, delegate2, tL_premiumGiftOption, str2, (byte) 20));
                return;
            }
            return;
        }
        dc7 dc7Var3 = this.i;
        if (dc7Var3 != null && (message = dc7Var3.k) != null) {
            ule uleVar = z92Var.L0.J;
            aec aecVar2 = message.action;
            if (aecVar2 instanceof gfc) {
                Context context = z92Var.getContext();
                TLRPC.Message message2 = dc7Var3.k;
                int i2 = message2.date;
                ukc ukcVar = message2.from_id;
                ukc ukcVar2 = message2.peer_id;
                gfc gfcVar = (gfc) message2.action;
                TL_stars.StarsTransaction starsTransaction = new TL_stars.StarsTransaction();
                starsTransaction.title = null;
                starsTransaction.description = null;
                starsTransaction.photo = null;
                ?? tLObject = new TLObject();
                starsTransaction.peer = tLObject;
                tLObject.peer = ukcVar;
                starsTransaction.date = i2;
                starsTransaction.amount = TL_stars.StarsAmount.ofStars(gfcVar.stars);
                starsTransaction.id = gfcVar.transaction_id;
                starsTransaction.gift = true;
                starsTransaction.sent_by = ukcVar;
                starsTransaction.received_by = ukcVar2;
                l9b.t1(context, false, 0L, this.c, starsTransaction, uleVar);
            } else if (aecVar2 instanceof kgc) {
                Context context2 = z92Var.getContext();
                TLRPC.Message message3 = dc7Var3.k;
                int i3 = message3.date;
                ukc ukcVar3 = message3.from_id;
                ukc ukcVar4 = message3.peer_id;
                kgc kgcVar = (kgc) message3.action;
                TL_stars.StarsTransaction starsTransaction2 = new TL_stars.StarsTransaction();
                starsTransaction2.title = null;
                starsTransaction2.description = null;
                starsTransaction2.photo = null;
                ?? tLObject2 = new TLObject();
                starsTransaction2.peer = tLObject2;
                tLObject2.peer = kgcVar.boost_peer;
                starsTransaction2.date = i3;
                starsTransaction2.amount = TL_stars.StarsAmount.ofStars(kgcVar.stars);
                starsTransaction2.id = kgcVar.transaction_id;
                starsTransaction2.gift = true;
                starsTransaction2.flags |= 8192;
                starsTransaction2.giveaway_post_id = kgcVar.giveaway_msg_id;
                starsTransaction2.sent_by = ukcVar3;
                starsTransaction2.received_by = ukcVar4;
                l9b.t1(context2, false, 0L, this.c, starsTransaction2, uleVar);
            } else if (aecVar2 instanceof hfc) {
                Context context3 = z92Var.getContext();
                TLRPC.Message message4 = dc7Var3.k;
                int i4 = message4.date;
                ukc ukcVar5 = message4.from_id;
                ukc ukcVar6 = message4.peer_id;
                hfc hfcVar = (hfc) message4.action;
                TL_stars.StarsTransaction starsTransaction3 = new TL_stars.StarsTransaction();
                starsTransaction3.title = null;
                starsTransaction3.description = null;
                starsTransaction3.photo = null;
                ?? tLObject3 = new TLObject();
                starsTransaction3.peer = tLObject3;
                tLObject3.peer = ukcVar5;
                starsTransaction3.date = i4;
                TL_stars.TL_starsTonAmount tL_starsTonAmount = new TL_stars.TL_starsTonAmount();
                starsTransaction3.amount = tL_starsTonAmount;
                tL_starsTonAmount.amount = hfcVar.cryptoAmount;
                starsTransaction3.id = hfcVar.transaction_id;
                starsTransaction3.gift = true;
                starsTransaction3.sent_by = ukcVar5;
                starsTransaction3.received_by = ukcVar6;
                l9b.t1(context3, false, 0L, this.c, starsTransaction3, uleVar);
            } else if (aecVar2 instanceof ugc) {
                if (!((ugc) aecVar2).forceIn) {
                    v4b v4bVar = new v4b(z92Var.getContext(), this.c, dc7.E0(dc7Var3.k), this.d, null);
                    v4bVar.l2(dc7Var3, null);
                    v4bVar.show();
                }
            } else if (aecVar2 instanceof ygc) {
                if (((ygc) aecVar2).gift.burned) {
                    e T = LaunchActivity.T();
                    if (T != null) {
                        eu2.v(null, 2131743295, v41.b0(T), 2131624021, 36);
                        return;
                    }
                    return;
                }
                v4b v4bVar2 = new v4b(z92Var.getContext(), this.c, dc7.E0(dc7Var3.k), this.d, null);
                v4bVar2.l2(dc7Var3, null);
                v4bVar2.show();
            } else if (aecVar2 instanceof ogc) {
                czb czbVar = ((ogc) aecVar2).theme;
                if (czbVar instanceof ezb) {
                    TL_stars.StarGift starGift = ((ezb) czbVar).gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        v4b v4bVar3 = new v4b(z92Var.getContext(), this.c, 0L, this.d, null);
                        v4bVar3.n2(starGift.slug, (TL_stars.TL_starGiftUnique) starGift, null);
                        v4bVar3.show();
                    }
                }
            }
        }
    }

    @Override
    public final void P(defpackage.dc7 r23, boolean r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j15.P(dc7, boolean):void");
    }

    public final boolean V() {
        dc7 dc7Var = this.i;
        if (dc7Var != null) {
            TLRPC.Message message = dc7Var.k;
            aec aecVar = message.action;
            if (((aecVar instanceof efc) || (aecVar instanceof gfc)) && (message.from_id instanceof llc)) {
                return faf.D(mk7.w1(this.c).b2(Long.valueOf(this.i.k.from_id.user_id)));
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean i() {
        int i;
        dc7 dc7Var = this.i;
        if (dc7Var == null || (i = dc7Var.D) == 18 || i == 25) {
            return false;
        }
        if (i != 30) {
            return true;
        }
        aec aecVar = dc7Var.k.action;
        if ((aecVar instanceof gfc) || (aecVar instanceof ugc) || (aecVar instanceof ygc)) {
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
        ukc ukcVar;
        int i5;
        String M02;
        String str6;
        String M03;
        String G;
        SpannableStringBuilder spannableStringBuilder2;
        String a02;
        dc7 dc7Var = this.i;
        int i6 = dc7Var.D;
        z92 z92Var = this.a;
        int i7 = this.c;
        TextPaint textPaint = this.g;
        if (i6 == 25) {
            int M = this.n - nm.M(16.0f);
            TextPaint textPaint2 = this.f;
            textPaint2.setTextSize(nm.M(14.0f));
            textPaint.setTextSize(nm.M(13.0f));
            efc efcVar = (efc) this.i.k.action;
            int g1 = dc7.g1(efcVar);
            bxb O0 = mk7.w1(i7).O0(Long.valueOf(-gj3.n(efcVar.boost_peer)));
            if (O0 == null) {
                str6 = null;
            } else {
                str6 = O0.title;
            }
            boolean z5 = efcVar.via_giveaway;
            if (efcVar.unclaimed) {
                M03 = fj6.M0(2131753131, null);
            } else {
                M03 = fj6.M0(2131753497, null);
            }
            if (g1 == 12) {
                G = fj6.G(1, "BoldYears", new Object[0]);
            } else {
                G = fj6.G(g1, "BoldMonths", new Object[0]);
            }
            if (z5) {
                if (efcVar.unclaimed) {
                    spannableStringBuilder2 = new SpannableStringBuilder(nm.X2(fj6.a0(null, null, 2131753121, str6)));
                    spannableStringBuilder2.append((CharSequence) "\n\n");
                    zt6.v(null, null, 2131753130, new Object[]{G}, spannableStringBuilder2);
                } else {
                    spannableStringBuilder2 = new SpannableStringBuilder(nm.X2(fj6.a0(null, null, 2131753262, str6)));
                    spannableStringBuilder2.append((CharSequence) "\n\n");
                    zt6.v(null, null, 2131753263, new Object[]{G}, spannableStringBuilder2);
                }
            } else {
                if (str6 == null) {
                    a02 = fj6.M0(2131753265, null);
                } else {
                    a02 = fj6.a0(null, null, 2131753266, str6);
                }
                spannableStringBuilder2 = new SpannableStringBuilder(nm.X2(a02));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                zt6.v(null, null, 2131753267, new Object[]{G}, spannableStringBuilder2);
            }
            String M04 = fj6.M0(2131753264, null);
            SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(M03);
            valueOf2.setSpan(new s6f(nm.o()), 0, valueOf2.length(), 33);
            Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
            this.y = new StaticLayout(valueOf2, textPaint2, M, alignment, 1.1f, 0.0f, false);
            this.B = null;
            this.A = null;
            o61 o61Var = this.H;
            if (o61Var != null) {
                nn.release(o61Var.i.a, o61Var.h);
            }
            o61 o61Var2 = new o61(this);
            this.H = o61Var2;
            o61Var2.a(M, textPaint, spannableStringBuilder2);
            SpannableStringBuilder valueOf3 = SpannableStringBuilder.valueOf(M04);
            valueOf3.setSpan(new s6f(nm.o()), 0, valueOf3.length(), 33);
            this.D = false;
            this.E = 0;
            this.L = null;
            StaticLayout staticLayout = new StaticLayout(valueOf3, (TextPaint) z92Var.S("paintChatActionText"), M, alignment, 1.0f, 0.0f, false);
            this.M = staticLayout;
            this.O = true;
            this.N = p61.H(staticLayout);
        } else if (i6 == 30) {
            k2d b2 = mk7.w1(i7).b2(Long.valueOf(dc7.E0(dc7Var.k)));
            aec aecVar = dc7Var.k.action;
            if (aecVar instanceof gfc) {
                CharSequence H = fj6.H(',', "ActionGiftStarsTitle", (int) ((gfc) aecVar).stars);
                if (dc7Var.c4()) {
                    M02 = fj6.a0(null, null, 2131754624, faf.l(b2));
                } else {
                    M02 = fj6.M0(2131754623, null);
                }
                n(H, null, nm.X2(M02), false, fj6.M0(2131754619, null), 11, null, this.n, true);
            } else if ((aecVar instanceof ygc) && ((ygc) aecVar).refunded) {
                long e = t9f.h(i7).e();
                ygc ygcVar = (ygc) dc7Var.k.action;
                if (dc7Var.c4() != (!ygcVar.upgrade)) {
                    e = dc7.E0(dc7Var.k);
                }
                k2d b22 = mk7.w1(i7).b2(Long.valueOf(e));
                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                if (ygcVar.prepaid_upgrade) {
                    i5 = 2131750308;
                } else {
                    i5 = 2131750317;
                }
                spannableStringBuilder3.append((CharSequence) fj6.M0(i5, null)).append((CharSequence) " ");
                if (b22 != null && b22.photo != null) {
                    spannableStringBuilder3.append((CharSequence) "a ");
                    fe0 fe0Var = new fe0(18.0f, i7, z92Var);
                    fe0Var.e(b22);
                    spannableStringBuilder3.setSpan(fe0Var, spannableStringBuilder3.length() - 2, spannableStringBuilder3.length() - 1, 33);
                }
                spannableStringBuilder3.append((CharSequence) faf.l(b22));
                n(spannableStringBuilder3, null, fj6.M0(2131750309, null), false, fj6.M0(2131754619, null), 12, fj6.M0(2131749760, null), this.n, true);
            } else if (aecVar instanceof ugc) {
                ugc ugcVar = (ugc) aecVar;
                long j = ugcVar.convert_stars;
                long e2 = t9f.h(i7).e();
                ukc ukcVar2 = ugcVar.peer;
                if (ukcVar2 != null && (!ugcVar.prepaid_upgrade || (ukcVar2 instanceof hlc))) {
                    z = true;
                } else {
                    z = false;
                }
                if (dc7.E0(dc7Var.k) == e2 && !z) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                long d1 = dc7Var.d1();
                if (!ugcVar.prepaid_upgrade && (ukcVar = ugcVar.from_id) != null) {
                    d1 = gj3.n(ukcVar);
                }
                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
                boolean z6 = z;
                TLObject f2 = mk7.w1(i7).f2(d1);
                long n = gj3.n(ugcVar.to_id);
                boolean z7 = z2;
                TLObject f22 = mk7.w1(i7).f2(n);
                if (ugcVar.can_upgrade && !ugcVar.converted && ugcVar.upgrade_stars > 0 && !ugcVar.upgraded) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (n != 0 && ugcVar.auction_acquired && f22 != null) {
                    spannableStringBuilder4.append((CharSequence) fj6.M0(2131750314, null)).append((CharSequence) " ");
                    if (!(f22 instanceof k2d) ? !(!(f22 instanceof bxb) || ((bxb) f22).photo == null) : ((k2d) f22).photo != null) {
                        spannableStringBuilder4.append((CharSequence) "a ");
                        fe0 fe0Var2 = new fe0(18.0f, i7, z92Var);
                        sd0 sd0Var = fe0Var2.c;
                        sd0Var.q(f22);
                        fe0Var2.b.S(f22, sd0Var, null);
                        spannableStringBuilder4.setSpan(fe0Var2, spannableStringBuilder4.length() - 2, spannableStringBuilder4.length() - 1, 33);
                    }
                    spannableStringBuilder4.append((CharSequence) gj3.t(f22));
                } else if (z7) {
                    if (ugcVar.gift_num > 0 && (starGift = ugcVar.gift) != null && (str3 = starGift.title) != null) {
                        spannableStringBuilder4.append((CharSequence) str3).append((CharSequence) " #").append((CharSequence) fj6.E(ugcVar.gift_num, ','));
                    } else {
                        spannableStringBuilder4.append((CharSequence) fj6.M0(2131750319, null));
                    }
                } else {
                    if (ugcVar.prepaid_upgrade) {
                        i2 = 2131750308;
                    } else {
                        i2 = 2131750317;
                    }
                    spannableStringBuilder4.append((CharSequence) fj6.M0(i2, null)).append((CharSequence) " ");
                    if (!(f2 instanceof k2d) ? !(!(f2 instanceof bxb) || ((bxb) f2).photo == null) : ((k2d) f2).photo != null) {
                        spannableStringBuilder4.append((CharSequence) "a ");
                        fe0 fe0Var3 = new fe0(18.0f, i7, z92Var);
                        sd0 sd0Var2 = fe0Var3.c;
                        sd0Var2.q(f2);
                        fe0Var3.b.S(f2, sd0Var2, null);
                        spannableStringBuilder4.setSpan(fe0Var3, spannableStringBuilder4.length() - 2, spannableStringBuilder4.length() - 1, 33);
                    }
                    spannableStringBuilder4.append((CharSequence) gj3.t(f2));
                }
                int g = ((int) mk7.w1(i7).r4.N3.g(TimeUnit.SECONDS)) - (ConnectionsManager.getInstance(i7).getCurrentTime() - dc7Var.k.date);
                if (((dc7Var.c4() && !z7) || !ugcVar.converted) && ugcVar.convert_stars > 0 && g > 0 && !ugcVar.refunded) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (ugcVar.refunded) {
                    X2 = fj6.M0(2131750345, null);
                } else {
                    TLRPC.TL_textWithEntities tL_textWithEntities2 = ugcVar.message;
                    if (tL_textWithEntities2 != null && !TextUtils.isEmpty(tL_textWithEntities2.text)) {
                        SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(ugcVar.message.text);
                        textPaint.setTextSize(nm.M(13.0f));
                        dc7.b(spannableStringBuilder5, ugcVar.message.entities, false, false, true, true, 0);
                        X2 = dc7.Q5(oz3.m(spannableStringBuilder5, textPaint.getFontMetricsInt(), false, null, 0), ugcVar.message.entities, textPaint.getFontMetricsInt(), false);
                    } else if (ugcVar.auction_acquired) {
                        X2 = fj6.a0(null, null, 2131750300, fj6.E(ugcVar.gift.stars + ugcVar.upgrade_stars, ','));
                    } else if (z6) {
                        if (ugcVar.converted) {
                            X2 = fj6.H(',', "Gift2ActionConvertedInfo", (int) j);
                        } else if (z4 && j > 0) {
                            X2 = nm.X2(fj6.H(',', "Gift2ActionInfoChannel", (int) j));
                        } else {
                            X2 = nm.X2(fj6.M0(2131750338, null));
                        }
                    } else if (z7) {
                        if (ugcVar.converted && j > 0) {
                            X2 = fj6.H(',', "Gift2ActionConvertedInfo", (int) j);
                        } else if (ugcVar.can_upgrade) {
                            X2 = nm.X2(fj6.M0(2131750322, null));
                        } else {
                            X2 = nm.X2(fj6.M0(2131750323, null));
                        }
                    } else if (z3) {
                        if (dc7Var.c4()) {
                            M0 = fj6.a0(null, null, 2131750310, faf.l(b2));
                        } else {
                            M0 = fj6.M0(2131750311, null);
                        }
                        X2 = nm.X2(M0);
                    } else if (dc7Var.c4()) {
                        if (z4 && j > 0) {
                            X2 = nm.X2(fj6.K("Gift2ActionOutInfo", (int) j, ',', faf.l(b2)));
                        } else if (ugcVar.can_upgrade) {
                            X2 = nm.X2(fj6.a0(null, null, 2131750331, faf.l(b2)));
                        } else {
                            X2 = nm.X2(fj6.a0(null, null, 2131750332, faf.l(b2)));
                        }
                    } else if (ugcVar.converted) {
                        X2 = fj6.H(',', "Gift2ActionConvertedInfo", (int) j);
                    } else if (ugcVar.saved) {
                        if (!z4) {
                            X2 = fj6.M0(2131750346, null);
                        } else {
                            X2 = fj6.M0(2131750325, null);
                        }
                    } else if (!z4) {
                        X2 = fj6.M0(2131750347, null);
                    } else {
                        X2 = nm.X2(fj6.H(',', "Gift2ActionInfo", (int) j));
                    }
                }
                TL_stars.StarGift starGift2 = ugcVar.gift;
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
                    str5 = fj6.a0(null, null, 2131750013, objArr);
                } else {
                    str4 = null;
                    str5 = null;
                }
                CharSequence M05 = fj6.M0(2131754619, str4);
                SpannableStringBuilder spannableStringBuilder6 = M05;
                spannableStringBuilder6 = M05;
                if (!dc7Var.c4() && z3) {
                    SpannableStringBuilder spannableStringBuilder7 = new SpannableStringBuilder();
                    spannableStringBuilder7.append("^  ");
                    to2 to2Var = new to2(2131231228, 0);
                    to2Var.L = 0.8f;
                    to2Var.M = 0.8f;
                    spannableStringBuilder7.setSpan(to2Var, 0, 1, 33);
                    spannableStringBuilder7.append(fj6.M0(2131749751, null));
                    spannableStringBuilder6 = spannableStringBuilder7;
                }
                TL_stars.StarGift starGift3 = ugcVar.gift;
                if (starGift3 != null && starGift3.released_by != null && (q = gj3.q(mk7.w1(i7).f2(gj3.n(ugcVar.gift.released_by)))) != null) {
                    String a03 = fj6.a0(null, null, 2131750327, "@".concat(q));
                    int[] iArr = v4b.E3;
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
                        spannableStringBuilder.setSpan(new ab2((byte) 1), indexOf, i3 + indexOf, 0);
                    }
                } else {
                    spannableStringBuilder = null;
                }
                n(spannableStringBuilder4, spannableStringBuilder, X2, false, spannableStringBuilder6, 11, str5, this.n, true);
            } else if (aecVar instanceof hfc) {
                n(fj6.M0(2131754617, null), null, dc7Var.v, false, fj6.M0(2131754619, null), 11, null, this.n, true);
            } else {
                n(fj6.M0(2131754546, null), null, dc7Var.v, false, fj6.M0(2131754619, null), 11, null, this.n, true);
            }
        } else if (i6 == 31) {
            TL_stars.StarGift starGift4 = ((ezb) ((ogc) dc7Var.k.action).theme).gift;
            StringBuilder sb = new StringBuilder();
            sb.append(starGift4.title);
            sb.append(" #");
            String m = zt6.m(starGift4.num, ',', sb);
            long d12 = dc7Var.d1();
            if (t9f.h(i7).e() == d12) {
                str2 = null;
                a0 = fj6.a0(null, null, 2131749268, m);
            } else {
                str2 = null;
                a0 = fj6.a0(null, null, 2131749269, gj3.r(i7, d12), m);
            }
            n(null, null, nm.X2(a0), false, fj6.M0(2131749270, str2), 11, null, this.n, true);
        } else if (i6 == 18) {
            aec aecVar2 = dc7Var.k.action;
            if (aecVar2 instanceof ffc) {
                tL_textWithEntities = ((ffc) aecVar2).message;
            } else if (aecVar2 instanceof efc) {
                tL_textWithEntities = ((efc) aecVar2).message;
            } else {
                tL_textWithEntities = null;
            }
            if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
                SpannableStringBuilder spannableStringBuilder8 = new SpannableStringBuilder(tL_textWithEntities.text);
                textPaint.setTextSize(nm.M(13.0f));
                dc7.b(spannableStringBuilder8, tL_textWithEntities.entities, false, false, true, true, 0);
                str = null;
                charSequence2 = dc7.Q5(oz3.m(spannableStringBuilder8, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
            } else {
                str = null;
                charSequence2 = null;
            }
            if (charSequence2 == null) {
                charSequence2 = fj6.M0(2131754634, str);
            }
            CharSequence charSequence3 = charSequence2;
            dc7 dc7Var2 = this.i;
            if (dc7Var2 != null && (dc7Var2.k.action instanceof efc) && !V()) {
                i = 2131749349;
            } else {
                i = 2131754627;
            }
            CharSequence M06 = fj6.M0(i, null);
            int g12 = dc7.g1(dc7Var.k.action);
            if (g12 >= 1) {
                n(fj6.H(',', "ActionGiftPremiumTitle2", g12), null, charSequence3, true, M06, 11, null, this.n, false);
            } else {
                n(fj6.H(',', "ActionGiftPremiumTitle2Days", dc7Var.k.action.days), null, charSequence3, true, M06, 11, null, this.n, false);
            }
        }
    }

    @Override
    public final int x() {
        dc7 dc7Var = this.i;
        if (dc7Var != null && dc7Var.D == 30) {
            return nm.M(16.0f);
        }
        return 0;
    }

    @Override
    public final int z() {
        dc7 dc7Var = this.i;
        if (dc7Var != null && dc7Var.D == 30) {
            return 14;
        }
        return 16;
    }
}
