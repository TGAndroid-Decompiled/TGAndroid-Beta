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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class ty4 extends d61 {
    public static final HashMap k0;
    public TLRPC.Document g0;
    public dbd h0;
    public boolean i0;
    public final sv3 j0;

    static {
        HashMap hashMap = new HashMap();
        k0 = hashMap;
        c50.s(1, hashMap, "1⃣", 3, "2⃣");
        c50.s(6, hashMap, "3⃣", 12, "4⃣");
        hashMap.put(24, "5⃣");
    }

    public ty4(ha2 ha2Var, int i, wue wueVar) {
        super(ha2Var, i, wueVar);
        this.j0 = new sv3(this, ha2Var, (byte) 6);
    }

    @Override
    public final boolean C() {
        return this.j;
    }

    @Override
    public final void I(z77 z77Var, tl1 tl1Var) {
        if (tl1Var == null) {
            return;
        }
        this.a.playSoundEffect(0);
        K(z77Var, tl1Var);
    }

    @Override
    public final void K(z77 z77Var, tl1 tl1Var) {
        fac facVar;
        int i = z77Var.D;
        s82 s82Var = this.a;
        if (i == 25) {
            tl1 delegate = s82Var.getDelegate();
            if (delegate != null) {
                pm.h3(new ih4(this, delegate, (mbc) this.i.k.action, (byte) 10));
                return;
            }
            return;
        }
        String str = null;
        if (i == 18) {
            TLRPC.TL_premiumGiftOption tL_premiumGiftOption = new TLRPC.TL_premiumGiftOption();
            gac gacVar = this.i.k.action;
            tL_premiumGiftOption.amount = gacVar.amount;
            tL_premiumGiftOption.months = z77.g1(gacVar);
            tL_premiumGiftOption.currency = gacVar.currency;
            z77 z77Var2 = this.i;
            if (z77Var2 != null && (z77Var2.k.action instanceof mbc) && !V()) {
                str = ((mbc) this.i.k.action).slug;
            }
            String str2 = str;
            tl1 delegate2 = s82Var.getDelegate();
            if (delegate2 != null) {
                pm.h3(new wo1(this, delegate2, tL_premiumGiftOption, str2, (byte) 20));
                return;
            }
            return;
        }
        z77 z77Var3 = this.i;
        if (z77Var3 != null && (facVar = z77Var3.k) != null) {
            wue wueVar = s82Var.L0.J;
            gac gacVar2 = facVar.action;
            if (gacVar2 instanceof rbc) {
                Context context = s82Var.getContext();
                fac facVar2 = z77Var3.k;
                int i2 = facVar2.date;
                bnc bncVar = facVar2.from_id;
                bnc bncVar2 = facVar2.peer_id;
                rbc rbcVar = (rbc) facVar2.action;
                kyc kycVar = new kyc();
                kycVar.title = null;
                kycVar.description = null;
                kycVar.photo = null;
                ?? tLObject = new TLObject();
                kycVar.peer = tLObject;
                tLObject.peer = bncVar;
                kycVar.date = i2;
                kycVar.amount = zbi.b(rbcVar.stars);
                kycVar.id = rbcVar.transaction_id;
                kycVar.gift = true;
                kycVar.sent_by = bncVar;
                kycVar.received_by = bncVar2;
                n2b.t1(context, false, 0L, this.c, kycVar, wueVar);
            } else if (gacVar2 instanceof vcc) {
                Context context2 = s82Var.getContext();
                fac facVar3 = z77Var3.k;
                int i3 = facVar3.date;
                bnc bncVar3 = facVar3.from_id;
                bnc bncVar4 = facVar3.peer_id;
                vcc vccVar = (vcc) facVar3.action;
                kyc kycVar2 = new kyc();
                kycVar2.title = null;
                kycVar2.description = null;
                kycVar2.photo = null;
                ?? tLObject2 = new TLObject();
                kycVar2.peer = tLObject2;
                tLObject2.peer = vccVar.boost_peer;
                kycVar2.date = i3;
                kycVar2.amount = zbi.b(vccVar.stars);
                kycVar2.id = vccVar.transaction_id;
                kycVar2.gift = true;
                kycVar2.flags |= 8192;
                kycVar2.giveaway_post_id = vccVar.giveaway_msg_id;
                kycVar2.sent_by = bncVar3;
                kycVar2.received_by = bncVar4;
                n2b.t1(context2, false, 0L, this.c, kycVar2, wueVar);
            } else if (gacVar2 instanceof sbc) {
                Context context3 = s82Var.getContext();
                fac facVar4 = z77Var3.k;
                int i4 = facVar4.date;
                bnc bncVar5 = facVar4.from_id;
                bnc bncVar6 = facVar4.peer_id;
                sbc sbcVar = (sbc) facVar4.action;
                kyc kycVar3 = new kyc();
                kycVar3.title = null;
                kycVar3.description = null;
                kycVar3.photo = null;
                ?? tLObject3 = new TLObject();
                kycVar3.peer = tLObject3;
                tLObject3.peer = bncVar5;
                kycVar3.date = i4;
                ?? tLObject4 = new TLObject();
                kycVar3.amount = tLObject4;
                tLObject4.amount = sbcVar.cryptoAmount;
                kycVar3.id = sbcVar.transaction_id;
                kycVar3.gift = true;
                kycVar3.sent_by = bncVar5;
                kycVar3.received_by = bncVar6;
                n2b.t1(context3, false, 0L, this.c, kycVar3, wueVar);
            } else if (gacVar2 instanceof hdc) {
                if (!((hdc) gacVar2).forceIn) {
                    zxa zxaVar = new zxa(s82Var.getContext(), this.c, z77.E0(z77Var3.k), this.d, null);
                    zxaVar.m2(z77Var3, null);
                    zxaVar.show();
                }
            } else if (gacVar2 instanceof ldc) {
                if (((ldc) gacVar2).gift.burned) {
                    e T = LaunchActivity.T();
                    if (T != null) {
                        os2.v(null, 2131743293, j41.b0(T), 2131624021, 36);
                        return;
                    }
                    return;
                }
                zxa zxaVar2 = new zxa(s82Var.getContext(), this.c, z77.E0(z77Var3.k), this.d, null);
                zxaVar2.m2(z77Var3, null);
                zxaVar2.show();
            } else if (gacVar2 instanceof adc) {
                dtb dtbVar = ((adc) gacVar2).theme;
                if (dtbVar instanceof ftb) {
                    fwc fwcVar = ((ftb) dtbVar).gift;
                    if (fwcVar instanceof nxc) {
                        zxa zxaVar3 = new zxa(s82Var.getContext(), this.c, 0L, this.d, null);
                        zxaVar3.p2(fwcVar.slug, (nxc) fwcVar, null);
                        zxaVar3.show();
                    }
                }
            }
        }
    }

    @Override
    public final void P(defpackage.z77 r23, boolean r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ty4.P(z77, boolean):void");
    }

    public final boolean V() {
        z77 z77Var = this.i;
        if (z77Var != null) {
            fac facVar = z77Var.k;
            gac gacVar = facVar.action;
            if (((gacVar instanceof mbc) || (gacVar instanceof rbc)) && (facVar.from_id instanceof wnc)) {
                return iif.D(gg7.w1(this.c).b2(Long.valueOf(this.i.k.from_id.user_id)));
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean i() {
        int i;
        z77 z77Var = this.i;
        if (z77Var == null || (i = z77Var.D) == 18 || i == 25) {
            return false;
        }
        if (i != 30) {
            return true;
        }
        gac gacVar = z77Var.k.action;
        if ((gacVar instanceof rbc) || (gacVar instanceof hdc) || (gacVar instanceof ldc)) {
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
        fwc fwcVar;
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
        bnc bncVar;
        int i5;
        String M02;
        String str6;
        String M03;
        String G;
        SpannableStringBuilder spannableStringBuilder2;
        String a02;
        z77 z77Var = this.i;
        int i6 = z77Var.D;
        s82 s82Var = this.a;
        int i7 = this.c;
        TextPaint textPaint = this.g;
        if (i6 == 25) {
            int M = this.n - pm.M(16.0f);
            TextPaint textPaint2 = this.f;
            textPaint2.setTextSize(pm.M(14.0f));
            textPaint.setTextSize(pm.M(13.0f));
            mbc mbcVar = (mbc) this.i.k.action;
            int g1 = z77.g1(mbcVar);
            iqb O0 = gg7.w1(i7).O0(Long.valueOf(-nth.n(mbcVar.boost_peer)));
            if (O0 == null) {
                str6 = null;
            } else {
                str6 = O0.title;
            }
            boolean z5 = mbcVar.via_giveaway;
            if (mbcVar.unclaimed) {
                M03 = rf6.M0(2131753131, null);
            } else {
                M03 = rf6.M0(2131753497, null);
            }
            if (g1 == 12) {
                G = rf6.G(1, "BoldYears", new Object[0]);
            } else {
                G = rf6.G(g1, "BoldMonths", new Object[0]);
            }
            if (z5) {
                if (mbcVar.unclaimed) {
                    spannableStringBuilder2 = new SpannableStringBuilder(pm.X2(rf6.a0(null, null, 2131753121, str6)));
                    spannableStringBuilder2.append((CharSequence) "\n\n");
                    zo6.v(null, null, 2131753130, new Object[]{G}, spannableStringBuilder2);
                } else {
                    spannableStringBuilder2 = new SpannableStringBuilder(pm.X2(rf6.a0(null, null, 2131753262, str6)));
                    spannableStringBuilder2.append((CharSequence) "\n\n");
                    zo6.v(null, null, 2131753263, new Object[]{G}, spannableStringBuilder2);
                }
            } else {
                if (str6 == null) {
                    a02 = rf6.M0(2131753265, null);
                } else {
                    a02 = rf6.a0(null, null, 2131753266, str6);
                }
                spannableStringBuilder2 = new SpannableStringBuilder(pm.X2(a02));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                zo6.v(null, null, 2131753267, new Object[]{G}, spannableStringBuilder2);
            }
            String M04 = rf6.M0(2131753264, null);
            SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(M03);
            valueOf2.setSpan(new xef(pm.o()), 0, valueOf2.length(), 33);
            Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
            this.y = new StaticLayout(valueOf2, textPaint2, M, alignment, 1.1f, 0.0f, false);
            this.B = null;
            this.A = null;
            c61 c61Var = this.H;
            if (c61Var != null) {
                pn.release(c61Var.i.a, c61Var.h);
            }
            c61 c61Var2 = new c61(this);
            this.H = c61Var2;
            c61Var2.a(M, textPaint, spannableStringBuilder2);
            SpannableStringBuilder valueOf3 = SpannableStringBuilder.valueOf(M04);
            valueOf3.setSpan(new xef(pm.o()), 0, valueOf3.length(), 33);
            this.D = false;
            this.E = 0;
            this.L = null;
            StaticLayout staticLayout = new StaticLayout(valueOf3, (TextPaint) s82Var.P("paintChatActionText"), M, alignment, 1.0f, 0.0f, false);
            this.M = staticLayout;
            this.O = true;
            this.N = d61.H(staticLayout);
        } else if (i6 == 30) {
            s8d b2 = gg7.w1(i7).b2(Long.valueOf(z77.E0(z77Var.k)));
            gac gacVar = z77Var.k.action;
            if (gacVar instanceof rbc) {
                CharSequence H = rf6.H(',', "ActionGiftStarsTitle", (int) ((rbc) gacVar).stars);
                if (z77Var.c4()) {
                    M02 = rf6.a0(null, null, 2131754624, iif.l(b2));
                } else {
                    M02 = rf6.M0(2131754623, null);
                }
                n(H, null, pm.X2(M02), false, rf6.M0(2131754619, null), 11, null, this.n, true);
            } else if ((gacVar instanceof ldc) && ((ldc) gacVar).refunded) {
                long e = zhf.h(i7).e();
                ldc ldcVar = (ldc) z77Var.k.action;
                if (z77Var.c4() != (!ldcVar.upgrade)) {
                    e = z77.E0(z77Var.k);
                }
                s8d b22 = gg7.w1(i7).b2(Long.valueOf(e));
                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                if (ldcVar.prepaid_upgrade) {
                    i5 = 2131750308;
                } else {
                    i5 = 2131750317;
                }
                spannableStringBuilder3.append((CharSequence) rf6.M0(i5, null)).append((CharSequence) " ");
                if (b22 != null && b22.photo != null) {
                    spannableStringBuilder3.append((CharSequence) "a ");
                    ae0 ae0Var = new ae0(18.0f, i7, s82Var);
                    ae0Var.e(b22);
                    spannableStringBuilder3.setSpan(ae0Var, spannableStringBuilder3.length() - 2, spannableStringBuilder3.length() - 1, 33);
                }
                spannableStringBuilder3.append((CharSequence) iif.l(b22));
                n(spannableStringBuilder3, null, rf6.M0(2131750309, null), false, rf6.M0(2131754619, null), 12, rf6.M0(2131749760, null), this.n, true);
            } else if (gacVar instanceof hdc) {
                hdc hdcVar = (hdc) gacVar;
                long j = hdcVar.convert_stars;
                long e2 = zhf.h(i7).e();
                bnc bncVar2 = hdcVar.peer;
                if (bncVar2 != null && (!hdcVar.prepaid_upgrade || (bncVar2 instanceof snc))) {
                    z = true;
                } else {
                    z = false;
                }
                if (z77.E0(z77Var.k) == e2 && !z) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                long d1 = z77Var.d1();
                if (!hdcVar.prepaid_upgrade && (bncVar = hdcVar.from_id) != null) {
                    d1 = nth.n(bncVar);
                }
                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
                boolean z6 = z;
                TLObject f2 = gg7.w1(i7).f2(d1);
                long n = nth.n(hdcVar.to_id);
                boolean z7 = z2;
                TLObject f22 = gg7.w1(i7).f2(n);
                if (hdcVar.can_upgrade && !hdcVar.converted && hdcVar.upgrade_stars > 0 && !hdcVar.upgraded) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (n != 0 && hdcVar.auction_acquired && f22 != null) {
                    spannableStringBuilder4.append((CharSequence) rf6.M0(2131750314, null)).append((CharSequence) " ");
                    if (!(f22 instanceof s8d) ? !(!(f22 instanceof iqb) || ((iqb) f22).photo == null) : ((s8d) f22).photo != null) {
                        spannableStringBuilder4.append((CharSequence) "a ");
                        ae0 ae0Var2 = new ae0(18.0f, i7, s82Var);
                        nd0 nd0Var = ae0Var2.c;
                        nd0Var.q(f22);
                        ae0Var2.b.S(f22, nd0Var, null);
                        spannableStringBuilder4.setSpan(ae0Var2, spannableStringBuilder4.length() - 2, spannableStringBuilder4.length() - 1, 33);
                    }
                    spannableStringBuilder4.append((CharSequence) nth.t(f22));
                } else if (z7) {
                    if (hdcVar.gift_num > 0 && (fwcVar = hdcVar.gift) != null && (str3 = fwcVar.title) != null) {
                        spannableStringBuilder4.append((CharSequence) str3).append((CharSequence) " #").append((CharSequence) rf6.E(hdcVar.gift_num, ','));
                    } else {
                        spannableStringBuilder4.append((CharSequence) rf6.M0(2131750319, null));
                    }
                } else {
                    if (hdcVar.prepaid_upgrade) {
                        i2 = 2131750308;
                    } else {
                        i2 = 2131750317;
                    }
                    spannableStringBuilder4.append((CharSequence) rf6.M0(i2, null)).append((CharSequence) " ");
                    if (!(f2 instanceof s8d) ? !(!(f2 instanceof iqb) || ((iqb) f2).photo == null) : ((s8d) f2).photo != null) {
                        spannableStringBuilder4.append((CharSequence) "a ");
                        ae0 ae0Var3 = new ae0(18.0f, i7, s82Var);
                        nd0 nd0Var2 = ae0Var3.c;
                        nd0Var2.q(f2);
                        ae0Var3.b.S(f2, nd0Var2, null);
                        spannableStringBuilder4.setSpan(ae0Var3, spannableStringBuilder4.length() - 2, spannableStringBuilder4.length() - 1, 33);
                    }
                    spannableStringBuilder4.append((CharSequence) nth.t(f2));
                }
                int g = ((int) gg7.w1(i7).r4.N3.g(TimeUnit.SECONDS)) - (ConnectionsManager.getInstance(i7).getCurrentTime() - z77Var.k.date);
                if (((z77Var.c4() && !z7) || !hdcVar.converted) && hdcVar.convert_stars > 0 && g > 0 && !hdcVar.refunded) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (hdcVar.refunded) {
                    X2 = rf6.M0(2131750345, null);
                } else {
                    TLRPC.TL_textWithEntities tL_textWithEntities2 = hdcVar.message;
                    if (tL_textWithEntities2 != null && !TextUtils.isEmpty(tL_textWithEntities2.text)) {
                        SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(hdcVar.message.text);
                        textPaint.setTextSize(pm.M(13.0f));
                        z77.b(spannableStringBuilder5, hdcVar.message.entities, false, false, true, true, 0);
                        X2 = z77.Q5(wx3.m(spannableStringBuilder5, textPaint.getFontMetricsInt(), false, null, 0), hdcVar.message.entities, textPaint.getFontMetricsInt(), false);
                    } else if (hdcVar.auction_acquired) {
                        X2 = rf6.a0(null, null, 2131750300, rf6.E(hdcVar.gift.stars + hdcVar.upgrade_stars, ','));
                    } else if (z6) {
                        if (hdcVar.converted) {
                            X2 = rf6.H(',', "Gift2ActionConvertedInfo", (int) j);
                        } else if (z4 && j > 0) {
                            X2 = pm.X2(rf6.H(',', "Gift2ActionInfoChannel", (int) j));
                        } else {
                            X2 = pm.X2(rf6.M0(2131750338, null));
                        }
                    } else if (z7) {
                        if (hdcVar.converted && j > 0) {
                            X2 = rf6.H(',', "Gift2ActionConvertedInfo", (int) j);
                        } else if (hdcVar.can_upgrade) {
                            X2 = pm.X2(rf6.M0(2131750322, null));
                        } else {
                            X2 = pm.X2(rf6.M0(2131750323, null));
                        }
                    } else if (z3) {
                        if (z77Var.c4()) {
                            M0 = rf6.a0(null, null, 2131750310, iif.l(b2));
                        } else {
                            M0 = rf6.M0(2131750311, null);
                        }
                        X2 = pm.X2(M0);
                    } else if (z77Var.c4()) {
                        if (z4 && j > 0) {
                            X2 = pm.X2(rf6.K("Gift2ActionOutInfo", (int) j, ',', iif.l(b2)));
                        } else if (hdcVar.can_upgrade) {
                            X2 = pm.X2(rf6.a0(null, null, 2131750331, iif.l(b2)));
                        } else {
                            X2 = pm.X2(rf6.a0(null, null, 2131750332, iif.l(b2)));
                        }
                    } else if (hdcVar.converted) {
                        X2 = rf6.H(',', "Gift2ActionConvertedInfo", (int) j);
                    } else if (hdcVar.saved) {
                        if (!z4) {
                            X2 = rf6.M0(2131750346, null);
                        } else {
                            X2 = rf6.M0(2131750325, null);
                        }
                    } else if (!z4) {
                        X2 = rf6.M0(2131750347, null);
                    } else {
                        X2 = pm.X2(rf6.H(',', "Gift2ActionInfo", (int) j));
                    }
                }
                fwc fwcVar2 = hdcVar.gift;
                if (fwcVar2 != null && fwcVar2.limited) {
                    int i8 = fwcVar2.availability_total;
                    if (i8 > 1500) {
                        c = 0;
                        valueOf = pm.p0(i8, 0);
                    } else {
                        c = 0;
                        valueOf = Integer.valueOf(i8);
                    }
                    Object[] objArr = new Object[1];
                    objArr[c] = valueOf;
                    str4 = null;
                    str5 = rf6.a0(null, null, 2131750013, objArr);
                } else {
                    str4 = null;
                    str5 = null;
                }
                CharSequence M05 = rf6.M0(2131754619, str4);
                SpannableStringBuilder spannableStringBuilder6 = M05;
                spannableStringBuilder6 = M05;
                if (!z77Var.c4() && z3) {
                    SpannableStringBuilder spannableStringBuilder7 = new SpannableStringBuilder();
                    spannableStringBuilder7.append("^  ");
                    fn2 fn2Var = new fn2(2131231228, 0);
                    fn2Var.L = 0.8f;
                    fn2Var.M = 0.8f;
                    spannableStringBuilder7.setSpan(fn2Var, 0, 1, 33);
                    spannableStringBuilder7.append(rf6.M0(2131749751, null));
                    spannableStringBuilder6 = spannableStringBuilder7;
                }
                fwc fwcVar3 = hdcVar.gift;
                if (fwcVar3 != null && fwcVar3.released_by != null && (q = nth.q(gg7.w1(i7).f2(nth.n(hdcVar.gift.released_by)))) != null) {
                    String a03 = rf6.a0(null, null, 2131750327, "@".concat(q));
                    int[] iArr = zxa.E3;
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
                        spannableStringBuilder.setSpan(new t92((byte) 1), indexOf, i3 + indexOf, 0);
                    }
                } else {
                    spannableStringBuilder = null;
                }
                n(spannableStringBuilder4, spannableStringBuilder, X2, false, spannableStringBuilder6, 11, str5, this.n, true);
            } else if (gacVar instanceof sbc) {
                n(rf6.M0(2131754617, null), null, z77Var.v, false, rf6.M0(2131754619, null), 11, null, this.n, true);
            } else {
                n(rf6.M0(2131754546, null), null, z77Var.v, false, rf6.M0(2131754619, null), 11, null, this.n, true);
            }
        } else if (i6 == 31) {
            fwc fwcVar4 = ((ftb) ((adc) z77Var.k.action).theme).gift;
            StringBuilder sb = new StringBuilder();
            sb.append(fwcVar4.title);
            sb.append(" #");
            String m = zo6.m(fwcVar4.num, ',', sb);
            long d12 = z77Var.d1();
            if (zhf.h(i7).e() == d12) {
                str2 = null;
                a0 = rf6.a0(null, null, 2131749268, m);
            } else {
                str2 = null;
                a0 = rf6.a0(null, null, 2131749269, nth.r(i7, d12), m);
            }
            n(null, null, pm.X2(a0), false, rf6.M0(2131749270, str2), 11, null, this.n, true);
        } else if (i6 == 18) {
            gac gacVar2 = z77Var.k.action;
            if (gacVar2 instanceof obc) {
                tL_textWithEntities = ((obc) gacVar2).message;
            } else if (gacVar2 instanceof mbc) {
                tL_textWithEntities = ((mbc) gacVar2).message;
            } else {
                tL_textWithEntities = null;
            }
            if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
                SpannableStringBuilder spannableStringBuilder8 = new SpannableStringBuilder(tL_textWithEntities.text);
                textPaint.setTextSize(pm.M(13.0f));
                z77.b(spannableStringBuilder8, tL_textWithEntities.entities, false, false, true, true, 0);
                str = null;
                charSequence2 = z77.Q5(wx3.m(spannableStringBuilder8, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
            } else {
                str = null;
                charSequence2 = null;
            }
            if (charSequence2 == null) {
                charSequence2 = rf6.M0(2131754634, str);
            }
            CharSequence charSequence3 = charSequence2;
            z77 z77Var2 = this.i;
            if (z77Var2 != null && (z77Var2.k.action instanceof mbc) && !V()) {
                i = 2131749349;
            } else {
                i = 2131754627;
            }
            CharSequence M06 = rf6.M0(i, null);
            int g12 = z77.g1(z77Var.k.action);
            if (g12 >= 1) {
                n(rf6.H(',', "ActionGiftPremiumTitle2", g12), null, charSequence3, true, M06, 11, null, this.n, false);
            } else {
                n(rf6.H(',', "ActionGiftPremiumTitle2Days", z77Var.k.action.days), null, charSequence3, true, M06, 11, null, this.n, false);
            }
        }
    }

    @Override
    public final int x() {
        z77 z77Var = this.i;
        if (z77Var != null && z77Var.D == 30) {
            return pm.M(16.0f);
        }
        return 0;
    }

    @Override
    public final int z() {
        z77 z77Var = this.i;
        if (z77Var != null && z77Var.D == 30) {
            return 14;
        }
        return 16;
    }
}
