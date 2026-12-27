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
public final class j55 extends s71 {
    public static final HashMap k0;
    public TLRPC.Document g0;
    public TLRPC.VideoSize h0;
    public boolean i0;
    public final j04 j0;

    static {
        HashMap hashMap = new HashMap();
        k0 = hashMap;
        w50.s(1, hashMap, "1⃣", 3, "2⃣");
        w50.s(6, hashMap, "3⃣", 12, "4⃣");
        hashMap.put(24, "5⃣");
    }

    public j55(rd2 rd2Var, int i, krd krdVar) {
        super(rd2Var, i, krdVar);
        this.j0 = new j04(this, rd2Var, (byte) 6);
    }

    @Override
    public final boolean C() {
        return this.j;
    }

    @Override
    public final void I(vh7 vh7Var, wn1 wn1Var) {
        if (wn1Var == null) {
            return;
        }
        this.a.playSoundEffect(0);
        K(vh7Var, wn1Var);
    }

    @Override
    public final void K(vh7 vh7Var, wn1 wn1Var) {
        TLRPC.Message message;
        int i = vh7Var.D;
        ac2 ac2Var = this.a;
        if (i == 25) {
            wn1 delegate = ac2Var.getDelegate();
            if (delegate != null) {
                an.h3(new jn4(this, delegate, (TLRPC.TL_messageActionGiftCode) this.i.k.action, (byte) 9));
                return;
            }
            return;
        }
        String str = null;
        if (i == 18) {
            TLRPC.TL_premiumGiftOption tL_premiumGiftOption = new TLRPC.TL_premiumGiftOption();
            vh7 vh7Var2 = this.i;
            TLRPC.MessageAction messageAction = vh7Var2.k.action;
            tL_premiumGiftOption.amount = messageAction.amount;
            tL_premiumGiftOption.months = messageAction.months;
            tL_premiumGiftOption.currency = messageAction.currency;
            if (vh7Var2 != null && (messageAction instanceof TLRPC.TL_messageActionGiftCode) && !V()) {
                str = ((TLRPC.TL_messageActionGiftCode) this.i.k.action).slug;
            }
            String str2 = str;
            wn1 delegate2 = ac2Var.getDelegate();
            if (delegate2 != null) {
                an.h3(new xq1(this, delegate2, tL_premiumGiftOption, str2, (byte) 20));
                return;
            }
            return;
        }
        vh7 vh7Var3 = this.i;
        if (vh7Var3 != null && (message = vh7Var3.k) != null) {
            krd krdVar = ac2Var.L0.J;
            TLRPC.MessageAction messageAction2 = message.action;
            if (messageAction2 instanceof TLRPC.TL_messageActionGiftStars) {
                Context context = ac2Var.getContext();
                TLRPC.Message message2 = vh7Var3.k;
                int i2 = message2.date;
                TLRPC.Peer peer = message2.from_id;
                TLRPC.Peer peer2 = message2.peer_id;
                TLRPC.TL_messageActionGiftStars tL_messageActionGiftStars = (TLRPC.TL_messageActionGiftStars) message2.action;
                TL_stars.StarsTransaction starsTransaction = new TL_stars.StarsTransaction();
                starsTransaction.title = null;
                starsTransaction.description = null;
                starsTransaction.photo = null;
                TL_stars.TL_starsTransactionPeer tL_starsTransactionPeer = new TL_stars.TL_starsTransactionPeer();
                starsTransaction.peer = tL_starsTransactionPeer;
                tL_starsTransactionPeer.peer = peer;
                starsTransaction.date = i2;
                starsTransaction.amount = TL_stars.StarsAmount.ofStars(tL_messageActionGiftStars.stars);
                starsTransaction.id = tL_messageActionGiftStars.transaction_id;
                starsTransaction.gift = true;
                starsTransaction.sent_by = peer;
                starsTransaction.received_by = peer2;
                wib.t1(context, false, 0L, this.c, starsTransaction, krdVar);
            } else if (messageAction2 instanceof TLRPC.TL_messageActionPrizeStars) {
                Context context2 = ac2Var.getContext();
                TLRPC.Message message3 = vh7Var3.k;
                int i3 = message3.date;
                TLRPC.Peer peer3 = message3.from_id;
                TLRPC.Peer peer4 = message3.peer_id;
                TLRPC.TL_messageActionPrizeStars tL_messageActionPrizeStars = (TLRPC.TL_messageActionPrizeStars) message3.action;
                TL_stars.StarsTransaction starsTransaction2 = new TL_stars.StarsTransaction();
                starsTransaction2.title = null;
                starsTransaction2.description = null;
                starsTransaction2.photo = null;
                TL_stars.TL_starsTransactionPeer tL_starsTransactionPeer2 = new TL_stars.TL_starsTransactionPeer();
                starsTransaction2.peer = tL_starsTransactionPeer2;
                tL_starsTransactionPeer2.peer = tL_messageActionPrizeStars.boost_peer;
                starsTransaction2.date = i3;
                starsTransaction2.amount = TL_stars.StarsAmount.ofStars(tL_messageActionPrizeStars.stars);
                starsTransaction2.id = tL_messageActionPrizeStars.transaction_id;
                starsTransaction2.gift = true;
                starsTransaction2.flags |= 8192;
                starsTransaction2.giveaway_post_id = tL_messageActionPrizeStars.giveaway_msg_id;
                starsTransaction2.sent_by = peer3;
                starsTransaction2.received_by = peer4;
                wib.t1(context2, false, 0L, this.c, starsTransaction2, krdVar);
            } else if (messageAction2 instanceof TLRPC.TL_messageActionGiftTon) {
                Context context3 = ac2Var.getContext();
                TLRPC.Message message4 = vh7Var3.k;
                int i4 = message4.date;
                TLRPC.Peer peer5 = message4.from_id;
                TLRPC.Peer peer6 = message4.peer_id;
                TLRPC.TL_messageActionGiftTon tL_messageActionGiftTon = (TLRPC.TL_messageActionGiftTon) message4.action;
                TL_stars.StarsTransaction starsTransaction3 = new TL_stars.StarsTransaction();
                starsTransaction3.title = null;
                starsTransaction3.description = null;
                starsTransaction3.photo = null;
                TL_stars.TL_starsTransactionPeer tL_starsTransactionPeer3 = new TL_stars.TL_starsTransactionPeer();
                starsTransaction3.peer = tL_starsTransactionPeer3;
                tL_starsTransactionPeer3.peer = peer5;
                starsTransaction3.date = i4;
                TL_stars.TL_starsTonAmount tL_starsTonAmount = new TL_stars.TL_starsTonAmount();
                starsTransaction3.amount = tL_starsTonAmount;
                tL_starsTonAmount.amount = tL_messageActionGiftTon.cryptoAmount;
                starsTransaction3.id = tL_messageActionGiftTon.transaction_id;
                starsTransaction3.gift = true;
                starsTransaction3.sent_by = peer5;
                starsTransaction3.received_by = peer6;
                wib.t1(context3, false, 0L, this.c, starsTransaction3, krdVar);
            } else if (messageAction2 instanceof TLRPC.TL_messageActionStarGift) {
                if (!((TLRPC.TL_messageActionStarGift) messageAction2).forceIn) {
                    geb gebVar = new geb(ac2Var.getContext(), this.c, vh7.E0(vh7Var3.k), this.d, null);
                    gebVar.l2(vh7Var3, null);
                    gebVar.show();
                }
            } else if (messageAction2 instanceof TLRPC.TL_messageActionStarGiftUnique) {
                if (((TLRPC.TL_messageActionStarGiftUnique) messageAction2).gift.burned) {
                    e T = LaunchActivity.T();
                    if (T != null) {
                        sw2.v(null, 2131743329, x51.b0(T), 2131624021, 36);
                        return;
                    }
                    return;
                }
                geb gebVar2 = new geb(ac2Var.getContext(), this.c, vh7.E0(vh7Var3.k), this.d, null);
                gebVar2.l2(vh7Var3, null);
                gebVar2.show();
            } else if (messageAction2 instanceof TLRPC.TL_messageActionSetChatTheme) {
                TLRPC.ChatTheme chatTheme = ((TLRPC.TL_messageActionSetChatTheme) messageAction2).theme;
                if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
                    TL_stars.StarGift starGift = ((TLRPC.TL_chatThemeUniqueGift) chatTheme).gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        geb gebVar3 = new geb(ac2Var.getContext(), this.c, 0L, this.d, null);
                        gebVar3.m2(starGift.slug, (TL_stars.TL_starGiftUnique) starGift, null);
                        gebVar3.show();
                    }
                }
            }
        }
    }

    @Override
    public final void P(defpackage.vh7 r23, boolean r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j55.P(vh7, boolean):void");
    }

    public final boolean V() {
        vh7 vh7Var = this.i;
        if (vh7Var != null) {
            TLRPC.Message message = vh7Var.k;
            TLRPC.MessageAction messageAction = message.action;
            if (((messageAction instanceof TLRPC.TL_messageActionGiftCode) || (messageAction instanceof TLRPC.TL_messageActionGiftStars)) && (message.from_id instanceof TLRPC.TL_peerUser)) {
                return zfe.D(kq7.w1(this.c).b2(Long.valueOf(this.i.k.from_id.user_id)));
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean i() {
        int i;
        vh7 vh7Var = this.i;
        if (vh7Var == null || (i = vh7Var.D) == 18 || i == 25) {
            return false;
        }
        if (i != 30) {
            return true;
        }
        TLRPC.MessageAction messageAction = vh7Var.k.action;
        if ((messageAction instanceof TLRPC.TL_messageActionGiftStars) || (messageAction instanceof TLRPC.TL_messageActionStarGift) || (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique)) {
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
        TLRPC.Peer peer;
        int i5;
        String M02;
        String str6;
        String M03;
        String G;
        SpannableStringBuilder spannableStringBuilder2;
        String a02;
        vh7 vh7Var = this.i;
        int i6 = vh7Var.D;
        ac2 ac2Var = this.a;
        int i7 = this.c;
        TextPaint textPaint = this.g;
        if (i6 == 25) {
            int M = this.n - an.M(16.0f);
            TextPaint textPaint2 = this.f;
            textPaint2.setTextSize(an.M(14.0f));
            textPaint.setTextSize(an.M(13.0f));
            TLRPC.TL_messageActionGiftCode tL_messageActionGiftCode = (TLRPC.TL_messageActionGiftCode) this.i.k.action;
            int i8 = tL_messageActionGiftCode.months;
            TLRPC.Chat O0 = kq7.w1(i7).O0(Long.valueOf(-dm3.n(tL_messageActionGiftCode.boost_peer)));
            if (O0 == null) {
                str6 = null;
            } else {
                str6 = O0.title;
            }
            boolean z5 = tL_messageActionGiftCode.via_giveaway;
            if (tL_messageActionGiftCode.unclaimed) {
                M03 = qo6.M0(2131753131, null);
            } else {
                M03 = qo6.M0(2131753497, null);
            }
            if (i8 == 12) {
                G = qo6.G(1, "BoldYears", new Object[0]);
            } else {
                G = qo6.G(i8, "BoldMonths", new Object[0]);
            }
            if (z5) {
                if (tL_messageActionGiftCode.unclaimed) {
                    spannableStringBuilder2 = new SpannableStringBuilder(an.X2(qo6.a0(null, null, 2131753121, str6)));
                    spannableStringBuilder2.append((CharSequence) "\n\n");
                    qz6.u(null, null, 2131753130, new Object[]{G}, spannableStringBuilder2);
                } else {
                    spannableStringBuilder2 = new SpannableStringBuilder(an.X2(qo6.a0(null, null, 2131753262, str6)));
                    spannableStringBuilder2.append((CharSequence) "\n\n");
                    qz6.u(null, null, 2131753263, new Object[]{G}, spannableStringBuilder2);
                }
            } else {
                if (str6 == null) {
                    a02 = qo6.M0(2131753265, null);
                } else {
                    a02 = qo6.a0(null, null, 2131753266, str6);
                }
                spannableStringBuilder2 = new SpannableStringBuilder(an.X2(a02));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                qz6.u(null, null, 2131753267, new Object[]{G}, spannableStringBuilder2);
            }
            String M04 = qo6.M0(2131753264, null);
            SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(M03);
            valueOf2.setSpan(new ice(an.o()), 0, valueOf2.length(), 33);
            Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
            this.y = new StaticLayout(valueOf2, textPaint2, M, alignment, 1.1f, 0.0f, false);
            this.B = null;
            this.A = null;
            r71 r71Var = this.H;
            if (r71Var != null) {
                ao.release(r71Var.i.a, r71Var.h);
            }
            r71 r71Var2 = new r71(this);
            this.H = r71Var2;
            r71Var2.a(M, textPaint, spannableStringBuilder2);
            SpannableStringBuilder valueOf3 = SpannableStringBuilder.valueOf(M04);
            valueOf3.setSpan(new ice(an.o()), 0, valueOf3.length(), 33);
            this.D = false;
            this.E = 0;
            this.L = null;
            StaticLayout staticLayout = new StaticLayout(valueOf3, (TextPaint) ac2Var.Q("paintChatActionText"), M, alignment, 1.0f, 0.0f, false);
            this.M = staticLayout;
            this.O = true;
            this.N = s71.H(staticLayout);
        } else if (i6 == 30) {
            TLRPC.User b2 = kq7.w1(i7).b2(Long.valueOf(vh7.E0(vh7Var.k)));
            TLRPC.MessageAction messageAction = vh7Var.k.action;
            if (messageAction instanceof TLRPC.TL_messageActionGiftStars) {
                CharSequence H = qo6.H(',', "ActionGiftStarsTitle", (int) ((TLRPC.TL_messageActionGiftStars) messageAction).stars);
                if (vh7Var.a4()) {
                    M02 = qo6.a0(null, null, 2131754624, zfe.l(b2));
                } else {
                    M02 = qo6.M0(2131754623, null);
                }
                n(H, null, an.X2(M02), false, qo6.M0(2131754619, null), 11, null, this.n, true);
            } else if ((messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) && ((TLRPC.TL_messageActionStarGiftUnique) messageAction).refunded) {
                long e = mfe.h(i7).e();
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) vh7Var.k.action;
                if (vh7Var.a4() != (!tL_messageActionStarGiftUnique.upgrade)) {
                    e = vh7.E0(vh7Var.k);
                }
                TLRPC.User b22 = kq7.w1(i7).b2(Long.valueOf(e));
                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                if (tL_messageActionStarGiftUnique.prepaid_upgrade) {
                    i5 = 2131750308;
                } else {
                    i5 = 2131750317;
                }
                spannableStringBuilder3.append((CharSequence) qo6.M0(i5, null)).append((CharSequence) " ");
                if (b22 != null && b22.photo != null) {
                    spannableStringBuilder3.append((CharSequence) "a ");
                    ye0 ye0Var = new ye0(18.0f, i7, ac2Var);
                    ye0Var.e(b22);
                    spannableStringBuilder3.setSpan(ye0Var, spannableStringBuilder3.length() - 2, spannableStringBuilder3.length() - 1, 33);
                }
                spannableStringBuilder3.append((CharSequence) zfe.l(b22));
                n(spannableStringBuilder3, null, qo6.M0(2131750309, null), false, qo6.M0(2131754619, null), 12, qo6.M0(2131749760, null), this.n, true);
            } else if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                long j = tL_messageActionStarGift.convert_stars;
                long e2 = mfe.h(i7).e();
                TLRPC.Peer peer2 = tL_messageActionStarGift.peer;
                if (peer2 != null && (!tL_messageActionStarGift.prepaid_upgrade || (peer2 instanceof TLRPC.TL_peerChannel))) {
                    z = true;
                } else {
                    z = false;
                }
                if (vh7.E0(vh7Var.k) == e2 && !z) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                long d1 = vh7Var.d1();
                if (!tL_messageActionStarGift.prepaid_upgrade && (peer = tL_messageActionStarGift.from_id) != null) {
                    d1 = dm3.n(peer);
                }
                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
                boolean z6 = z;
                TLObject f2 = kq7.w1(i7).f2(d1);
                long n = dm3.n(tL_messageActionStarGift.to_id);
                boolean z7 = z2;
                TLObject f22 = kq7.w1(i7).f2(n);
                if (tL_messageActionStarGift.can_upgrade && !tL_messageActionStarGift.converted && tL_messageActionStarGift.upgrade_stars > 0 && !tL_messageActionStarGift.upgraded) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (n != 0 && tL_messageActionStarGift.auction_acquired && f22 != null) {
                    spannableStringBuilder4.append((CharSequence) qo6.M0(2131750314, null)).append((CharSequence) " ");
                    if (!(f22 instanceof TLRPC.User) ? !(!(f22 instanceof TLRPC.Chat) || ((TLRPC.Chat) f22).photo == null) : ((TLRPC.User) f22).photo != null) {
                        spannableStringBuilder4.append((CharSequence) "a ");
                        ye0 ye0Var2 = new ye0(18.0f, i7, ac2Var);
                        je0 je0Var = ye0Var2.c;
                        je0Var.o(f22);
                        ye0Var2.b.T(f22, je0Var, null);
                        spannableStringBuilder4.setSpan(ye0Var2, spannableStringBuilder4.length() - 2, spannableStringBuilder4.length() - 1, 33);
                    }
                    spannableStringBuilder4.append((CharSequence) dm3.t(f22));
                } else if (z7) {
                    if (tL_messageActionStarGift.gift_num > 0 && (starGift = tL_messageActionStarGift.gift) != null && (str3 = starGift.title) != null) {
                        spannableStringBuilder4.append((CharSequence) str3).append((CharSequence) " #").append((CharSequence) qo6.E(tL_messageActionStarGift.gift_num, ','));
                    } else {
                        spannableStringBuilder4.append((CharSequence) qo6.M0(2131750319, null));
                    }
                } else {
                    if (tL_messageActionStarGift.prepaid_upgrade) {
                        i2 = 2131750308;
                    } else {
                        i2 = 2131750317;
                    }
                    spannableStringBuilder4.append((CharSequence) qo6.M0(i2, null)).append((CharSequence) " ");
                    if (!(f2 instanceof TLRPC.User) ? !(!(f2 instanceof TLRPC.Chat) || ((TLRPC.Chat) f2).photo == null) : ((TLRPC.User) f2).photo != null) {
                        spannableStringBuilder4.append((CharSequence) "a ");
                        ye0 ye0Var3 = new ye0(18.0f, i7, ac2Var);
                        je0 je0Var2 = ye0Var3.c;
                        je0Var2.o(f2);
                        ye0Var3.b.T(f2, je0Var2, null);
                        spannableStringBuilder4.setSpan(ye0Var3, spannableStringBuilder4.length() - 2, spannableStringBuilder4.length() - 1, 33);
                    }
                    spannableStringBuilder4.append((CharSequence) dm3.t(f2));
                }
                int g = ((int) kq7.w1(i7).r4.M3.g(TimeUnit.SECONDS)) - (ConnectionsManager.getInstance(i7).getCurrentTime() - vh7Var.k.date);
                if (((vh7Var.a4() && !z7) || !tL_messageActionStarGift.converted) && tL_messageActionStarGift.convert_stars > 0 && g > 0 && !tL_messageActionStarGift.refunded) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (tL_messageActionStarGift.refunded) {
                    X2 = qo6.M0(2131750345, null);
                } else {
                    TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_messageActionStarGift.message;
                    if (tL_textWithEntities2 != null && !TextUtils.isEmpty(tL_textWithEntities2.text)) {
                        SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(tL_messageActionStarGift.message.text);
                        textPaint.setTextSize(an.M(13.0f));
                        vh7.b(spannableStringBuilder5, tL_messageActionStarGift.message.entities, false, false, true, true, 0);
                        X2 = vh7.O5(p24.m(spannableStringBuilder5, textPaint.getFontMetricsInt(), false, null, 0), tL_messageActionStarGift.message.entities, textPaint.getFontMetricsInt(), false);
                    } else if (tL_messageActionStarGift.auction_acquired) {
                        X2 = qo6.a0(null, null, 2131750300, qo6.E(tL_messageActionStarGift.gift.stars + tL_messageActionStarGift.upgrade_stars, ','));
                    } else if (z6) {
                        if (tL_messageActionStarGift.converted) {
                            X2 = qo6.H(',', "Gift2ActionConvertedInfo", (int) j);
                        } else if (z4 && j > 0) {
                            X2 = an.X2(qo6.H(',', "Gift2ActionInfoChannel", (int) j));
                        } else {
                            X2 = an.X2(qo6.M0(2131750338, null));
                        }
                    } else if (z7) {
                        if (tL_messageActionStarGift.converted && j > 0) {
                            X2 = qo6.H(',', "Gift2ActionConvertedInfo", (int) j);
                        } else if (tL_messageActionStarGift.can_upgrade) {
                            X2 = an.X2(qo6.M0(2131750322, null));
                        } else {
                            X2 = an.X2(qo6.M0(2131750323, null));
                        }
                    } else if (z3) {
                        if (vh7Var.a4()) {
                            M0 = qo6.a0(null, null, 2131750310, zfe.l(b2));
                        } else {
                            M0 = qo6.M0(2131750311, null);
                        }
                        X2 = an.X2(M0);
                    } else if (vh7Var.a4()) {
                        if (z4 && j > 0) {
                            X2 = an.X2(qo6.K("Gift2ActionOutInfo", (int) j, ',', zfe.l(b2)));
                        } else if (tL_messageActionStarGift.can_upgrade) {
                            X2 = an.X2(qo6.a0(null, null, 2131750331, zfe.l(b2)));
                        } else {
                            X2 = an.X2(qo6.a0(null, null, 2131750332, zfe.l(b2)));
                        }
                    } else if (tL_messageActionStarGift.converted) {
                        X2 = qo6.H(',', "Gift2ActionConvertedInfo", (int) j);
                    } else if (tL_messageActionStarGift.saved) {
                        if (!z4) {
                            X2 = qo6.M0(2131750346, null);
                        } else {
                            X2 = qo6.M0(2131750325, null);
                        }
                    } else if (!z4) {
                        X2 = qo6.M0(2131750347, null);
                    } else {
                        X2 = an.X2(qo6.H(',', "Gift2ActionInfo", (int) j));
                    }
                }
                TL_stars.StarGift starGift2 = tL_messageActionStarGift.gift;
                if (starGift2 != null && starGift2.limited) {
                    int i9 = starGift2.availability_total;
                    if (i9 > 1500) {
                        c = 0;
                        valueOf = an.p0(i9, 0);
                    } else {
                        c = 0;
                        valueOf = Integer.valueOf(i9);
                    }
                    Object[] objArr = new Object[1];
                    objArr[c] = valueOf;
                    str4 = null;
                    str5 = qo6.a0(null, null, 2131750013, objArr);
                } else {
                    str4 = null;
                    str5 = null;
                }
                CharSequence M05 = qo6.M0(2131754619, str4);
                SpannableStringBuilder spannableStringBuilder6 = M05;
                spannableStringBuilder6 = M05;
                if (!vh7Var.a4() && z3) {
                    SpannableStringBuilder spannableStringBuilder7 = new SpannableStringBuilder();
                    spannableStringBuilder7.append("^  ");
                    hr2 hr2Var = new hr2(2131231228, 0);
                    hr2Var.L = 0.8f;
                    hr2Var.M = 0.8f;
                    spannableStringBuilder7.setSpan(hr2Var, 0, 1, 33);
                    spannableStringBuilder7.append(qo6.M0(2131749751, null));
                    spannableStringBuilder6 = spannableStringBuilder7;
                }
                TL_stars.StarGift starGift3 = tL_messageActionStarGift.gift;
                if (starGift3 != null && starGift3.released_by != null && (q = dm3.q(kq7.w1(i7).f2(dm3.n(tL_messageActionStarGift.gift.released_by)))) != null) {
                    String a03 = qo6.a0(null, null, 2131750327, "@".concat(q));
                    int[] iArr = geb.E3;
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
                        spannableStringBuilder.setSpan(new bd2((byte) 1), indexOf, i3 + indexOf, 0);
                    }
                } else {
                    spannableStringBuilder = null;
                }
                n(spannableStringBuilder4, spannableStringBuilder, X2, false, spannableStringBuilder6, 11, str5, this.n, true);
            } else if (messageAction instanceof TLRPC.TL_messageActionGiftTon) {
                n(qo6.M0(2131754617, null), null, vh7Var.v, false, qo6.M0(2131754619, null), 11, null, this.n, true);
            } else {
                n(qo6.M0(2131754546, null), null, vh7Var.v, false, qo6.M0(2131754619, null), 11, null, this.n, true);
            }
        } else if (i6 == 31) {
            TL_stars.StarGift starGift4 = ((TLRPC.TL_chatThemeUniqueGift) ((TLRPC.TL_messageActionSetChatTheme) vh7Var.k.action).theme).gift;
            StringBuilder sb = new StringBuilder();
            sb.append(starGift4.title);
            sb.append(" #");
            String l = qz6.l(starGift4.num, ',', sb);
            long d12 = vh7Var.d1();
            if (mfe.h(i7).e() == d12) {
                str2 = null;
                a0 = qo6.a0(null, null, 2131749268, l);
            } else {
                str2 = null;
                a0 = qo6.a0(null, null, 2131749269, dm3.r(i7, d12), l);
            }
            n(null, null, an.X2(a0), false, qo6.M0(2131749270, str2), 11, null, this.n, true);
        } else if (i6 == 18) {
            TLRPC.MessageAction messageAction2 = vh7Var.k.action;
            if (messageAction2 instanceof TLRPC.TL_messageActionGiftPremium) {
                tL_textWithEntities = ((TLRPC.TL_messageActionGiftPremium) messageAction2).message;
            } else if (messageAction2 instanceof TLRPC.TL_messageActionGiftCode) {
                tL_textWithEntities = ((TLRPC.TL_messageActionGiftCode) messageAction2).message;
            } else {
                tL_textWithEntities = null;
            }
            if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
                SpannableStringBuilder spannableStringBuilder8 = new SpannableStringBuilder(tL_textWithEntities.text);
                textPaint.setTextSize(an.M(13.0f));
                vh7.b(spannableStringBuilder8, tL_textWithEntities.entities, false, false, true, true, 0);
                str = null;
                charSequence2 = vh7.O5(p24.m(spannableStringBuilder8, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
            } else {
                str = null;
                charSequence2 = null;
            }
            if (charSequence2 == null) {
                charSequence2 = qo6.M0(2131754634, str);
            }
            CharSequence charSequence3 = charSequence2;
            vh7 vh7Var2 = this.i;
            if (vh7Var2 != null && (vh7Var2.k.action instanceof TLRPC.TL_messageActionGiftCode) && !V()) {
                i = 2131749349;
            } else {
                i = 2131754627;
            }
            CharSequence M06 = qo6.M0(i, null);
            TLRPC.MessageAction messageAction3 = vh7Var.k.action;
            int i10 = messageAction3.months;
            if (i10 >= 1) {
                n(qo6.H(',', "ActionGiftPremiumTitle2", i10), null, charSequence3, true, M06, 11, null, this.n, false);
            } else {
                n(qo6.H(',', "ActionGiftPremiumTitle2Days", messageAction3.days), null, charSequence3, true, M06, 11, null, this.n, false);
            }
        }
    }

    @Override
    public final int x() {
        vh7 vh7Var = this.i;
        if (vh7Var != null && vh7Var.D == 30) {
            return an.M(16.0f);
        }
        return 0;
    }

    @Override
    public final int z() {
        vh7 vh7Var = this.i;
        if (vh7Var != null && vh7Var.D == 30) {
            return 14;
        }
        return 16;
    }
}
