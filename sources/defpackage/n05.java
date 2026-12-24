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
public final class n05 extends e61 {
    public static final HashMap k0;
    public TLRPC.Document g0;
    public TLRPC.VideoSize h0;
    public boolean i0;
    public final t64 j0;

    static {
        HashMap hashMap = new HashMap();
        k0 = hashMap;
        o40.s(1, hashMap, "1⃣", 3, "2⃣");
        o40.s(6, hashMap, "3⃣", 12, "4⃣");
        hashMap.put(24, "5⃣");
    }

    public n05(ub2 ub2Var, int i, k0c k0cVar) {
        super(ub2Var, i, k0cVar);
        this.j0 = new t64(this, ub2Var, (byte) 4);
    }

    @Override
    public final boolean C() {
        return this.j;
    }

    @Override
    public final void I(fc7 fc7Var, fm1 fm1Var) {
        if (fm1Var == null) {
            return;
        }
        this.a.playSoundEffect(0);
        K(fc7Var, fm1Var);
    }

    @Override
    public final void K(fc7 fc7Var, fm1 fm1Var) {
        TLRPC.Message message;
        int i = fc7Var.D;
        da2 da2Var = this.a;
        if (i == 25) {
            fm1 delegate = da2Var.getDelegate();
            if (delegate != null) {
                bm.g3(new ui4(this, delegate, (TLRPC.TL_messageActionGiftCode) this.i.k.action, (byte) 9));
                return;
            }
            return;
        }
        String str = null;
        if (i == 18) {
            TLRPC.TL_premiumGiftOption tL_premiumGiftOption = new TLRPC.TL_premiumGiftOption();
            fc7 fc7Var2 = this.i;
            TLRPC.MessageAction messageAction = fc7Var2.k.action;
            tL_premiumGiftOption.amount = messageAction.amount;
            tL_premiumGiftOption.months = messageAction.months;
            tL_premiumGiftOption.currency = messageAction.currency;
            if (fc7Var2 != null && (messageAction instanceof TLRPC.TL_messageActionGiftCode) && !V()) {
                str = ((TLRPC.TL_messageActionGiftCode) this.i.k.action).slug;
            }
            String str2 = str;
            fm1 delegate2 = da2Var.getDelegate();
            if (delegate2 != null) {
                bm.g3(new hp1(this, delegate2, tL_premiumGiftOption, str2, (byte) 20));
                return;
            }
            return;
        }
        fc7 fc7Var3 = this.i;
        if (fc7Var3 != null && (message = fc7Var3.k) != null) {
            k0c k0cVar = da2Var.I0.J;
            TLRPC.MessageAction messageAction2 = message.action;
            if (messageAction2 instanceof TLRPC.TL_messageActionGiftStars) {
                Context context = da2Var.getContext();
                TLRPC.Message message2 = fc7Var3.k;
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
                fbb.m1(context, false, 0L, this.c, starsTransaction, k0cVar);
            } else if (messageAction2 instanceof TLRPC.TL_messageActionPrizeStars) {
                Context context2 = da2Var.getContext();
                TLRPC.Message message3 = fc7Var3.k;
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
                fbb.m1(context2, false, 0L, this.c, starsTransaction2, k0cVar);
            } else if (messageAction2 instanceof TLRPC.TL_messageActionGiftTon) {
                Context context3 = da2Var.getContext();
                TLRPC.Message message4 = fc7Var3.k;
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
                fbb.m1(context3, false, 0L, this.c, starsTransaction3, k0cVar);
            } else if (messageAction2 instanceof TLRPC.TL_messageActionStarGift) {
                if (!((TLRPC.TL_messageActionStarGift) messageAction2).forceIn) {
                    o6b o6bVar = new o6b(da2Var.getContext(), this.c, fc7.E0(fc7Var3.k), this.d, null);
                    o6bVar.l2(fc7Var3, null);
                    o6bVar.show();
                }
            } else if (messageAction2 instanceof TLRPC.TL_messageActionStarGiftUnique) {
                if (((TLRPC.TL_messageActionStarGiftUnique) messageAction2).gift.burned) {
                    e T = LaunchActivity.T();
                    if (T != null) {
                        xu2.u(null, 2131743357, j41.b0(T), 2131624021, 36);
                        return;
                    }
                    return;
                }
                o6b o6bVar2 = new o6b(da2Var.getContext(), this.c, fc7.E0(fc7Var3.k), this.d, null);
                o6bVar2.l2(fc7Var3, null);
                o6bVar2.show();
            } else if (messageAction2 instanceof TLRPC.TL_messageActionSetChatTheme) {
                TLRPC.ChatTheme chatTheme = ((TLRPC.TL_messageActionSetChatTheme) messageAction2).theme;
                if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
                    TL_stars.StarGift starGift = ((TLRPC.TL_chatThemeUniqueGift) chatTheme).gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        o6b o6bVar3 = new o6b(da2Var.getContext(), this.c, 0L, this.d, null);
                        o6bVar3.m2(starGift.slug, (TL_stars.TL_starGiftUnique) starGift, null);
                        o6bVar3.show();
                    }
                }
            }
        }
    }

    @Override
    public final void P(defpackage.fc7 r23, boolean r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n05.P(fc7, boolean):void");
    }

    public final boolean V() {
        fc7 fc7Var = this.i;
        if (fc7Var != null) {
            TLRPC.Message message = fc7Var.k;
            TLRPC.MessageAction messageAction = message.action;
            if (((messageAction instanceof TLRPC.TL_messageActionGiftCode) || (messageAction instanceof TLRPC.TL_messageActionGiftStars)) && (message.from_id instanceof TLRPC.TL_peerUser)) {
                return moc.D(pk7.u1(this.c).Z1(Long.valueOf(this.i.k.from_id.user_id)));
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean i() {
        int i;
        fc7 fc7Var = this.i;
        if (fc7Var == null || (i = fc7Var.D) == 18 || i == 25) {
            return false;
        }
        if (i != 30) {
            return true;
        }
        TLRPC.MessageAction messageAction = fc7Var.k.action;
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
        CharSequence W2;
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
        fc7 fc7Var = this.i;
        int i6 = fc7Var.D;
        da2 da2Var = this.a;
        int i7 = this.c;
        TextPaint textPaint = this.g;
        if (i6 == 25) {
            int M = this.n - bm.M(16.0f);
            TextPaint textPaint2 = this.f;
            textPaint2.setTextSize(bm.M(14.0f));
            textPaint.setTextSize(bm.M(13.0f));
            TLRPC.TL_messageActionGiftCode tL_messageActionGiftCode = (TLRPC.TL_messageActionGiftCode) this.i.k.action;
            int i8 = tL_messageActionGiftCode.months;
            TLRPC.Chat M04 = pk7.u1(i7).M0(Long.valueOf(-qi3.n(tL_messageActionGiftCode.boost_peer)));
            if (M04 == null) {
                str6 = null;
            } else {
                str6 = M04.title;
            }
            boolean z5 = tL_messageActionGiftCode.via_giveaway;
            if (tL_messageActionGiftCode.unclaimed) {
                M03 = wi6.M0(2131753163, null);
            } else {
                M03 = wi6.M0(2131753529, null);
            }
            if (i8 == 12) {
                G = wi6.G(1, "BoldYears", new Object[0]);
            } else {
                G = wi6.G(i8, "BoldMonths", new Object[0]);
            }
            if (z5) {
                if (tL_messageActionGiftCode.unclaimed) {
                    spannableStringBuilder2 = new SpannableStringBuilder(bm.W2(wi6.a0(null, null, 2131753153, str6)));
                    spannableStringBuilder2.append((CharSequence) "\n\n");
                    j47.s(null, null, 2131753162, new Object[]{G}, spannableStringBuilder2);
                } else {
                    spannableStringBuilder2 = new SpannableStringBuilder(bm.W2(wi6.a0(null, null, 2131753294, str6)));
                    spannableStringBuilder2.append((CharSequence) "\n\n");
                    j47.s(null, null, 2131753295, new Object[]{G}, spannableStringBuilder2);
                }
            } else {
                if (str6 == null) {
                    a02 = wi6.M0(2131753297, null);
                } else {
                    a02 = wi6.a0(null, null, 2131753298, str6);
                }
                spannableStringBuilder2 = new SpannableStringBuilder(bm.W2(a02));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                j47.s(null, null, 2131753299, new Object[]{G}, spannableStringBuilder2);
            }
            String M05 = wi6.M0(2131753296, null);
            SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(M03);
            valueOf2.setSpan(new vkc(bm.o()), 0, valueOf2.length(), 33);
            Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
            this.y = new StaticLayout(valueOf2, textPaint2, M, alignment, 1.1f, 0.0f, false);
            this.B = null;
            this.A = null;
            d61 d61Var = this.H;
            if (d61Var != null) {
                bn.release(d61Var.i.a, d61Var.h);
            }
            d61 d61Var2 = new d61(this);
            this.H = d61Var2;
            d61Var2.a(M, textPaint, spannableStringBuilder2);
            SpannableStringBuilder valueOf3 = SpannableStringBuilder.valueOf(M05);
            valueOf3.setSpan(new vkc(bm.o()), 0, valueOf3.length(), 33);
            this.D = false;
            this.E = 0;
            this.L = null;
            StaticLayout staticLayout = new StaticLayout(valueOf3, (TextPaint) da2Var.T("paintChatActionText"), M, alignment, 1.0f, 0.0f, false);
            this.M = staticLayout;
            this.O = true;
            this.N = e61.H(staticLayout);
        } else if (i6 == 30) {
            TLRPC.User Z1 = pk7.u1(i7).Z1(Long.valueOf(fc7.E0(fc7Var.k)));
            TLRPC.MessageAction messageAction = fc7Var.k.action;
            if (messageAction instanceof TLRPC.TL_messageActionGiftStars) {
                CharSequence H = wi6.H(',', "ActionGiftStarsTitle", (int) ((TLRPC.TL_messageActionGiftStars) messageAction).stars);
                if (fc7Var.Y3()) {
                    M02 = wi6.a0(null, null, 2131754624, moc.l(Z1));
                } else {
                    M02 = wi6.M0(2131754623, null);
                }
                n(H, null, bm.W2(M02), false, wi6.M0(2131754619, null), 11, null, this.n, true);
            } else if ((messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) && ((TLRPC.TL_messageActionStarGiftUnique) messageAction).refunded) {
                long e = znc.h(i7).e();
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) fc7Var.k.action;
                if (fc7Var.Y3() != (!tL_messageActionStarGiftUnique.upgrade)) {
                    e = fc7.E0(fc7Var.k);
                }
                TLRPC.User Z12 = pk7.u1(i7).Z1(Long.valueOf(e));
                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                if (tL_messageActionStarGiftUnique.prepaid_upgrade) {
                    i5 = 2131750342;
                } else {
                    i5 = 2131750351;
                }
                spannableStringBuilder3.append((CharSequence) wi6.M0(i5, null)).append((CharSequence) " ");
                if (Z12 != null && Z12.photo != null) {
                    spannableStringBuilder3.append((CharSequence) "a ");
                    pd0 pd0Var = new pd0(18.0f, i7, da2Var);
                    pd0Var.e(Z12);
                    spannableStringBuilder3.setSpan(pd0Var, spannableStringBuilder3.length() - 2, spannableStringBuilder3.length() - 1, 33);
                }
                spannableStringBuilder3.append((CharSequence) moc.l(Z12));
                n(spannableStringBuilder3, null, wi6.M0(2131750343, null), false, wi6.M0(2131754619, null), 12, wi6.M0(2131749794, null), this.n, true);
            } else if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                long j = tL_messageActionStarGift.convert_stars;
                long e2 = znc.h(i7).e();
                TLRPC.Peer peer2 = tL_messageActionStarGift.peer;
                if (peer2 != null && (!tL_messageActionStarGift.prepaid_upgrade || (peer2 instanceof TLRPC.TL_peerChannel))) {
                    z = true;
                } else {
                    z = false;
                }
                if (fc7.E0(fc7Var.k) == e2 && !z) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                long d1 = fc7Var.d1();
                if (!tL_messageActionStarGift.prepaid_upgrade && (peer = tL_messageActionStarGift.from_id) != null) {
                    d1 = qi3.n(peer);
                }
                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
                boolean z6 = z;
                TLObject d2 = pk7.u1(i7).d2(d1);
                long n = qi3.n(tL_messageActionStarGift.to_id);
                boolean z7 = z2;
                TLObject d22 = pk7.u1(i7).d2(n);
                if (tL_messageActionStarGift.can_upgrade && !tL_messageActionStarGift.converted && tL_messageActionStarGift.upgrade_stars > 0 && !tL_messageActionStarGift.upgraded) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (n != 0 && tL_messageActionStarGift.auction_acquired && d22 != null) {
                    spannableStringBuilder4.append((CharSequence) wi6.M0(2131750348, null)).append((CharSequence) " ");
                    if (!(d22 instanceof TLRPC.User) ? !(!(d22 instanceof TLRPC.Chat) || ((TLRPC.Chat) d22).photo == null) : ((TLRPC.User) d22).photo != null) {
                        spannableStringBuilder4.append((CharSequence) "a ");
                        pd0 pd0Var2 = new pd0(18.0f, i7, da2Var);
                        ad0 ad0Var = pd0Var2.c;
                        ad0Var.o(d22);
                        pd0Var2.b.S(d22, ad0Var, null);
                        spannableStringBuilder4.setSpan(pd0Var2, spannableStringBuilder4.length() - 2, spannableStringBuilder4.length() - 1, 33);
                    }
                    spannableStringBuilder4.append((CharSequence) qi3.t(d22));
                } else if (z7) {
                    if (tL_messageActionStarGift.gift_num > 0 && (starGift = tL_messageActionStarGift.gift) != null && (str3 = starGift.title) != null) {
                        spannableStringBuilder4.append((CharSequence) str3).append((CharSequence) " #").append((CharSequence) wi6.E(tL_messageActionStarGift.gift_num, ','));
                    } else {
                        spannableStringBuilder4.append((CharSequence) wi6.M0(2131750353, null));
                    }
                } else {
                    if (tL_messageActionStarGift.prepaid_upgrade) {
                        i2 = 2131750342;
                    } else {
                        i2 = 2131750351;
                    }
                    spannableStringBuilder4.append((CharSequence) wi6.M0(i2, null)).append((CharSequence) " ");
                    if (!(d2 instanceof TLRPC.User) ? !(!(d2 instanceof TLRPC.Chat) || ((TLRPC.Chat) d2).photo == null) : ((TLRPC.User) d2).photo != null) {
                        spannableStringBuilder4.append((CharSequence) "a ");
                        pd0 pd0Var3 = new pd0(18.0f, i7, da2Var);
                        ad0 ad0Var2 = pd0Var3.c;
                        ad0Var2.o(d2);
                        pd0Var3.b.S(d2, ad0Var2, null);
                        spannableStringBuilder4.setSpan(pd0Var3, spannableStringBuilder4.length() - 2, spannableStringBuilder4.length() - 1, 33);
                    }
                    spannableStringBuilder4.append((CharSequence) qi3.t(d2));
                }
                int g = ((int) pk7.u1(i7).n4.K3.g(TimeUnit.SECONDS)) - (ConnectionsManager.getInstance(i7).getCurrentTime() - fc7Var.k.date);
                if (((fc7Var.Y3() && !z7) || !tL_messageActionStarGift.converted) && tL_messageActionStarGift.convert_stars > 0 && g > 0 && !tL_messageActionStarGift.refunded) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (tL_messageActionStarGift.refunded) {
                    W2 = wi6.M0(2131750379, null);
                } else {
                    TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_messageActionStarGift.message;
                    if (tL_textWithEntities2 != null && !TextUtils.isEmpty(tL_textWithEntities2.text)) {
                        SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(tL_messageActionStarGift.message.text);
                        textPaint.setTextSize(bm.M(13.0f));
                        fc7.b(spannableStringBuilder5, tL_messageActionStarGift.message.entities, false, false, true, true, 0);
                        W2 = fc7.M5(sy3.m(spannableStringBuilder5, textPaint.getFontMetricsInt(), false, null, 0), tL_messageActionStarGift.message.entities, textPaint.getFontMetricsInt(), false);
                    } else if (tL_messageActionStarGift.auction_acquired) {
                        W2 = wi6.a0(null, null, 2131750334, wi6.E(tL_messageActionStarGift.gift.stars + tL_messageActionStarGift.upgrade_stars, ','));
                    } else if (z6) {
                        if (tL_messageActionStarGift.converted) {
                            W2 = wi6.H(',', "Gift2ActionConvertedInfo", (int) j);
                        } else if (z4 && j > 0) {
                            W2 = bm.W2(wi6.H(',', "Gift2ActionInfoChannel", (int) j));
                        } else {
                            W2 = bm.W2(wi6.M0(2131750372, null));
                        }
                    } else if (z7) {
                        if (tL_messageActionStarGift.converted && j > 0) {
                            W2 = wi6.H(',', "Gift2ActionConvertedInfo", (int) j);
                        } else if (tL_messageActionStarGift.can_upgrade) {
                            W2 = bm.W2(wi6.M0(2131750356, null));
                        } else {
                            W2 = bm.W2(wi6.M0(2131750357, null));
                        }
                    } else if (z3) {
                        if (fc7Var.Y3()) {
                            M0 = wi6.a0(null, null, 2131750344, moc.l(Z1));
                        } else {
                            M0 = wi6.M0(2131750345, null);
                        }
                        W2 = bm.W2(M0);
                    } else if (fc7Var.Y3()) {
                        if (z4 && j > 0) {
                            W2 = bm.W2(wi6.K("Gift2ActionOutInfo", (int) j, ',', moc.l(Z1)));
                        } else if (tL_messageActionStarGift.can_upgrade) {
                            W2 = bm.W2(wi6.a0(null, null, 2131750365, moc.l(Z1)));
                        } else {
                            W2 = bm.W2(wi6.a0(null, null, 2131750366, moc.l(Z1)));
                        }
                    } else if (tL_messageActionStarGift.converted) {
                        W2 = wi6.H(',', "Gift2ActionConvertedInfo", (int) j);
                    } else if (tL_messageActionStarGift.saved) {
                        if (!z4) {
                            W2 = wi6.M0(2131750380, null);
                        } else {
                            W2 = wi6.M0(2131750359, null);
                        }
                    } else if (!z4) {
                        W2 = wi6.M0(2131750381, null);
                    } else {
                        W2 = bm.W2(wi6.H(',', "Gift2ActionInfo", (int) j));
                    }
                }
                TL_stars.StarGift starGift2 = tL_messageActionStarGift.gift;
                if (starGift2 != null && starGift2.limited) {
                    int i9 = starGift2.availability_total;
                    if (i9 > 1500) {
                        c = 0;
                        valueOf = bm.p0(i9, 0);
                    } else {
                        c = 0;
                        valueOf = Integer.valueOf(i9);
                    }
                    Object[] objArr = new Object[1];
                    objArr[c] = valueOf;
                    str4 = null;
                    str5 = wi6.a0(null, null, 2131750047, objArr);
                } else {
                    str4 = null;
                    str5 = null;
                }
                CharSequence M06 = wi6.M0(2131754619, str4);
                SpannableStringBuilder spannableStringBuilder6 = M06;
                spannableStringBuilder6 = M06;
                if (!fc7Var.Y3() && z3) {
                    SpannableStringBuilder spannableStringBuilder7 = new SpannableStringBuilder();
                    spannableStringBuilder7.append("^  ");
                    gp2 gp2Var = new gp2(2131231227, 0);
                    gp2Var.I = 0.8f;
                    gp2Var.J = 0.8f;
                    spannableStringBuilder7.setSpan(gp2Var, 0, 1, 33);
                    spannableStringBuilder7.append(wi6.M0(2131749785, null));
                    spannableStringBuilder6 = spannableStringBuilder7;
                }
                TL_stars.StarGift starGift3 = tL_messageActionStarGift.gift;
                if (starGift3 != null && starGift3.released_by != null && (q = qi3.q(pk7.u1(i7).d2(qi3.n(tL_messageActionStarGift.gift.released_by)))) != null) {
                    String a03 = wi6.a0(null, null, 2131750361, "@".concat(q));
                    int[] iArr = o6b.B3;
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
                        spannableStringBuilder.setSpan(new db2((byte) 1), indexOf, i3 + indexOf, 0);
                    }
                } else {
                    spannableStringBuilder = null;
                }
                n(spannableStringBuilder4, spannableStringBuilder, W2, false, spannableStringBuilder6, 11, str5, this.n, true);
            } else if (messageAction instanceof TLRPC.TL_messageActionGiftTon) {
                n(wi6.M0(2131754617, null), null, fc7Var.v, false, wi6.M0(2131754619, null), 11, null, this.n, true);
            } else {
                n(wi6.M0(2131754546, null), null, fc7Var.v, false, wi6.M0(2131754619, null), 11, null, this.n, true);
            }
        } else if (i6 == 31) {
            TL_stars.StarGift starGift4 = ((TLRPC.TL_chatThemeUniqueGift) ((TLRPC.TL_messageActionSetChatTheme) fc7Var.k.action).theme).gift;
            StringBuilder sb = new StringBuilder();
            sb.append(starGift4.title);
            sb.append(" #");
            String m = j47.m(starGift4.num, ',', sb);
            long d12 = fc7Var.d1();
            if (znc.h(i7).e() == d12) {
                str2 = null;
                a0 = wi6.a0(null, null, 2131749298, m);
            } else {
                str2 = null;
                a0 = wi6.a0(null, null, 2131749299, qi3.r(i7, d12), m);
            }
            n(null, null, bm.W2(a0), false, wi6.M0(2131749300, str2), 11, null, this.n, true);
        } else if (i6 == 18) {
            TLRPC.MessageAction messageAction2 = fc7Var.k.action;
            if (messageAction2 instanceof TLRPC.TL_messageActionGiftPremium) {
                tL_textWithEntities = ((TLRPC.TL_messageActionGiftPremium) messageAction2).message;
            } else if (messageAction2 instanceof TLRPC.TL_messageActionGiftCode) {
                tL_textWithEntities = ((TLRPC.TL_messageActionGiftCode) messageAction2).message;
            } else {
                tL_textWithEntities = null;
            }
            if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
                SpannableStringBuilder spannableStringBuilder8 = new SpannableStringBuilder(tL_textWithEntities.text);
                textPaint.setTextSize(bm.M(13.0f));
                fc7.b(spannableStringBuilder8, tL_textWithEntities.entities, false, false, true, true, 0);
                str = null;
                charSequence2 = fc7.M5(sy3.m(spannableStringBuilder8, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
            } else {
                str = null;
                charSequence2 = null;
            }
            if (charSequence2 == null) {
                charSequence2 = wi6.M0(2131754634, str);
            }
            CharSequence charSequence3 = charSequence2;
            fc7 fc7Var2 = this.i;
            if (fc7Var2 != null && (fc7Var2.k.action instanceof TLRPC.TL_messageActionGiftCode) && !V()) {
                i = 2131749379;
            } else {
                i = 2131754627;
            }
            CharSequence M07 = wi6.M0(i, null);
            TLRPC.MessageAction messageAction3 = fc7Var.k.action;
            int i10 = messageAction3.months;
            if (i10 >= 1) {
                n(wi6.H(',', "ActionGiftPremiumTitle2", i10), null, charSequence3, true, M07, 11, null, this.n, false);
            } else {
                n(wi6.H(',', "ActionGiftPremiumTitle2Days", messageAction3.days), null, charSequence3, true, M07, 11, null, this.n, false);
            }
        }
    }

    @Override
    public final int x() {
        fc7 fc7Var = this.i;
        if (fc7Var != null && fc7Var.D == 30) {
            return bm.M(16.0f);
        }
        return 0;
    }

    @Override
    public final int z() {
        fc7 fc7Var = this.i;
        if (fc7Var != null && fc7Var.D == 30) {
            return 14;
        }
        return 16;
    }
}
