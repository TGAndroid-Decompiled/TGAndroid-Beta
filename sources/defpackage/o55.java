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
public final class o55 extends y71 {
    public static final HashMap k0;
    public TLRPC.Document g0;
    public TLRPC.VideoSize h0;
    public boolean i0;
    public final x44 j0;

    static {
        HashMap hashMap = new HashMap();
        k0 = hashMap;
        y50.s(1, hashMap, "1⃣", 3, "2⃣");
        y50.s(6, hashMap, "3⃣", 12, "4⃣");
        hashMap.put(24, "5⃣");
    }

    public o55(zd2 zd2Var, int i, h8c h8cVar) {
        super(zd2Var, i, h8cVar);
        this.j0 = new x44(this, zd2Var, (byte) 5);
    }

    @Override
    public final boolean C() {
        return this.j;
    }

    @Override
    public final void I(fi7 fi7Var, co1 co1Var) {
        if (co1Var == null) {
            return;
        }
        this.a.playSoundEffect(0);
        K(fi7Var, co1Var);
    }

    @Override
    public final void K(fi7 fi7Var, co1 co1Var) {
        TLRPC.Message message;
        int i = fi7Var.D;
        ic2 ic2Var = this.a;
        if (i == 25) {
            co1 delegate = ic2Var.getDelegate();
            if (delegate != null) {
                cn.g3(new qn4(this, delegate, (TLRPC.TL_messageActionGiftCode) this.i.k.action, (byte) 9));
                return;
            }
            return;
        }
        String str = null;
        if (i == 18) {
            TLRPC.TL_premiumGiftOption tL_premiumGiftOption = new TLRPC.TL_premiumGiftOption();
            fi7 fi7Var2 = this.i;
            TLRPC.MessageAction messageAction = fi7Var2.k.action;
            tL_premiumGiftOption.amount = messageAction.amount;
            tL_premiumGiftOption.months = messageAction.months;
            tL_premiumGiftOption.currency = messageAction.currency;
            if (fi7Var2 != null && (messageAction instanceof TLRPC.TL_messageActionGiftCode) && !V()) {
                str = ((TLRPC.TL_messageActionGiftCode) this.i.k.action).slug;
            }
            String str2 = str;
            co1 delegate2 = ic2Var.getDelegate();
            if (delegate2 != null) {
                cn.g3(new dr1(this, delegate2, tL_premiumGiftOption, str2, (byte) 20));
                return;
            }
            return;
        }
        fi7 fi7Var3 = this.i;
        if (fi7Var3 != null && (message = fi7Var3.k) != null) {
            h8c h8cVar = ic2Var.L0.J;
            TLRPC.MessageAction messageAction2 = message.action;
            if (messageAction2 instanceof TLRPC.TL_messageActionGiftStars) {
                Context context = ic2Var.getContext();
                TLRPC.Message message2 = fi7Var3.k;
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
                djb.t1(context, false, 0L, this.c, starsTransaction, h8cVar);
            } else if (messageAction2 instanceof TLRPC.TL_messageActionPrizeStars) {
                Context context2 = ic2Var.getContext();
                TLRPC.Message message3 = fi7Var3.k;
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
                djb.t1(context2, false, 0L, this.c, starsTransaction2, h8cVar);
            } else if (messageAction2 instanceof TLRPC.TL_messageActionGiftTon) {
                Context context3 = ic2Var.getContext();
                TLRPC.Message message4 = fi7Var3.k;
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
                djb.t1(context3, false, 0L, this.c, starsTransaction3, h8cVar);
            } else if (messageAction2 instanceof TLRPC.TL_messageActionStarGift) {
                if (!((TLRPC.TL_messageActionStarGift) messageAction2).forceIn) {
                    meb mebVar = new meb(ic2Var.getContext(), this.c, fi7.E0(fi7Var3.k), this.d, null);
                    mebVar.l2(fi7Var3, null);
                    mebVar.show();
                }
            } else if (messageAction2 instanceof TLRPC.TL_messageActionStarGiftUnique) {
                if (((TLRPC.TL_messageActionStarGiftUnique) messageAction2).gift.burned) {
                    e T = LaunchActivity.T();
                    if (T != null) {
                        ax2.v(null, 2131743326, d61.b0(T), 2131624021, 36);
                        return;
                    }
                    return;
                }
                meb mebVar2 = new meb(ic2Var.getContext(), this.c, fi7.E0(fi7Var3.k), this.d, null);
                mebVar2.l2(fi7Var3, null);
                mebVar2.show();
            } else if (messageAction2 instanceof TLRPC.TL_messageActionSetChatTheme) {
                TLRPC.ChatTheme chatTheme = ((TLRPC.TL_messageActionSetChatTheme) messageAction2).theme;
                if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
                    TL_stars.StarGift starGift = ((TLRPC.TL_chatThemeUniqueGift) chatTheme).gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        meb mebVar3 = new meb(ic2Var.getContext(), this.c, 0L, this.d, null);
                        mebVar3.m2(starGift.slug, (TL_stars.TL_starGiftUnique) starGift, null);
                        mebVar3.show();
                    }
                }
            }
        }
    }

    @Override
    public final void P(defpackage.fi7 r23, boolean r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o55.P(fi7, boolean):void");
    }

    public final boolean V() {
        fi7 fi7Var = this.i;
        if (fi7Var != null) {
            TLRPC.Message message = fi7Var.k;
            TLRPC.MessageAction messageAction = message.action;
            if (((messageAction instanceof TLRPC.TL_messageActionGiftCode) || (messageAction instanceof TLRPC.TL_messageActionGiftStars)) && (message.from_id instanceof TLRPC.TL_peerUser)) {
                return uwc.D(pq7.v1(this.c).a2(Long.valueOf(this.i.k.from_id.user_id)));
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean i() {
        int i;
        fi7 fi7Var = this.i;
        if (fi7Var == null || (i = fi7Var.D) == 18 || i == 25) {
            return false;
        }
        if (i != 30) {
            return true;
        }
        TLRPC.MessageAction messageAction = fi7Var.k.action;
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
        fi7 fi7Var = this.i;
        int i6 = fi7Var.D;
        ic2 ic2Var = this.a;
        int i7 = this.c;
        TextPaint textPaint = this.g;
        if (i6 == 25) {
            int M = this.n - cn.M(16.0f);
            TextPaint textPaint2 = this.f;
            textPaint2.setTextSize(cn.M(14.0f));
            textPaint.setTextSize(cn.M(13.0f));
            TLRPC.TL_messageActionGiftCode tL_messageActionGiftCode = (TLRPC.TL_messageActionGiftCode) this.i.k.action;
            int i8 = tL_messageActionGiftCode.months;
            TLRPC.Chat N0 = pq7.v1(i7).N0(Long.valueOf(-km3.n(tL_messageActionGiftCode.boost_peer)));
            if (N0 == null) {
                str6 = null;
            } else {
                str6 = N0.title;
            }
            boolean z5 = tL_messageActionGiftCode.via_giveaway;
            if (tL_messageActionGiftCode.unclaimed) {
                M03 = xo6.M0(2131753131, null);
            } else {
                M03 = xo6.M0(2131753497, null);
            }
            if (i8 == 12) {
                G = xo6.G(1, "BoldYears", new Object[0]);
            } else {
                G = xo6.G(i8, "BoldMonths", new Object[0]);
            }
            if (z5) {
                if (tL_messageActionGiftCode.unclaimed) {
                    spannableStringBuilder2 = new SpannableStringBuilder(cn.W2(xo6.a0(null, null, 2131753121, str6)));
                    spannableStringBuilder2.append((CharSequence) "\n\n");
                    yz6.t(null, null, 2131753130, new Object[]{G}, spannableStringBuilder2);
                } else {
                    spannableStringBuilder2 = new SpannableStringBuilder(cn.W2(xo6.a0(null, null, 2131753262, str6)));
                    spannableStringBuilder2.append((CharSequence) "\n\n");
                    yz6.t(null, null, 2131753263, new Object[]{G}, spannableStringBuilder2);
                }
            } else {
                if (str6 == null) {
                    a02 = xo6.M0(2131753265, null);
                } else {
                    a02 = xo6.a0(null, null, 2131753266, str6);
                }
                spannableStringBuilder2 = new SpannableStringBuilder(cn.W2(a02));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                yz6.t(null, null, 2131753267, new Object[]{G}, spannableStringBuilder2);
            }
            String M04 = xo6.M0(2131753264, null);
            SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(M03);
            valueOf2.setSpan(new etc(cn.o()), 0, valueOf2.length(), 33);
            Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
            this.y = new StaticLayout(valueOf2, textPaint2, M, alignment, 1.1f, 0.0f, false);
            this.B = null;
            this.A = null;
            x71 x71Var = this.H;
            if (x71Var != null) {
                co.release(x71Var.i.a, x71Var.h);
            }
            x71 x71Var2 = new x71(this);
            this.H = x71Var2;
            x71Var2.a(M, textPaint, spannableStringBuilder2);
            SpannableStringBuilder valueOf3 = SpannableStringBuilder.valueOf(M04);
            valueOf3.setSpan(new etc(cn.o()), 0, valueOf3.length(), 33);
            this.D = false;
            this.E = 0;
            this.L = null;
            StaticLayout staticLayout = new StaticLayout(valueOf3, (TextPaint) ic2Var.Q("paintChatActionText"), M, alignment, 1.0f, 0.0f, false);
            this.M = staticLayout;
            this.O = true;
            this.N = y71.H(staticLayout);
        } else if (i6 == 30) {
            TLRPC.User a2 = pq7.v1(i7).a2(Long.valueOf(fi7.E0(fi7Var.k)));
            TLRPC.MessageAction messageAction = fi7Var.k.action;
            if (messageAction instanceof TLRPC.TL_messageActionGiftStars) {
                CharSequence H = xo6.H(',', "ActionGiftStarsTitle", (int) ((TLRPC.TL_messageActionGiftStars) messageAction).stars);
                if (fi7Var.a4()) {
                    M02 = xo6.a0(null, null, 2131754624, uwc.l(a2));
                } else {
                    M02 = xo6.M0(2131754623, null);
                }
                n(H, null, cn.W2(M02), false, xo6.M0(2131754619, null), 11, null, this.n, true);
            } else if ((messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) && ((TLRPC.TL_messageActionStarGiftUnique) messageAction).refunded) {
                long e = hwc.h(i7).e();
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) fi7Var.k.action;
                if (fi7Var.a4() != (!tL_messageActionStarGiftUnique.upgrade)) {
                    e = fi7.E0(fi7Var.k);
                }
                TLRPC.User a22 = pq7.v1(i7).a2(Long.valueOf(e));
                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                if (tL_messageActionStarGiftUnique.prepaid_upgrade) {
                    i5 = 2131750309;
                } else {
                    i5 = 2131750318;
                }
                spannableStringBuilder3.append((CharSequence) xo6.M0(i5, null)).append((CharSequence) " ");
                if (a22 != null && a22.photo != null) {
                    spannableStringBuilder3.append((CharSequence) "a ");
                    af0 af0Var = new af0(18.0f, i7, ic2Var);
                    af0Var.e(a22);
                    spannableStringBuilder3.setSpan(af0Var, spannableStringBuilder3.length() - 2, spannableStringBuilder3.length() - 1, 33);
                }
                spannableStringBuilder3.append((CharSequence) uwc.l(a22));
                n(spannableStringBuilder3, null, xo6.M0(2131750310, null), false, xo6.M0(2131754619, null), 12, xo6.M0(2131749761, null), this.n, true);
            } else if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                long j = tL_messageActionStarGift.convert_stars;
                long e2 = hwc.h(i7).e();
                TLRPC.Peer peer2 = tL_messageActionStarGift.peer;
                if (peer2 != null && (!tL_messageActionStarGift.prepaid_upgrade || (peer2 instanceof TLRPC.TL_peerChannel))) {
                    z = true;
                } else {
                    z = false;
                }
                if (fi7.E0(fi7Var.k) == e2 && !z) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                long d1 = fi7Var.d1();
                if (!tL_messageActionStarGift.prepaid_upgrade && (peer = tL_messageActionStarGift.from_id) != null) {
                    d1 = km3.n(peer);
                }
                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
                boolean z6 = z;
                TLObject e22 = pq7.v1(i7).e2(d1);
                long n = km3.n(tL_messageActionStarGift.to_id);
                boolean z7 = z2;
                TLObject e23 = pq7.v1(i7).e2(n);
                if (tL_messageActionStarGift.can_upgrade && !tL_messageActionStarGift.converted && tL_messageActionStarGift.upgrade_stars > 0 && !tL_messageActionStarGift.upgraded) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (n != 0 && tL_messageActionStarGift.auction_acquired && e23 != null) {
                    spannableStringBuilder4.append((CharSequence) xo6.M0(2131750315, null)).append((CharSequence) " ");
                    if (!(e23 instanceof TLRPC.User) ? !(!(e23 instanceof TLRPC.Chat) || ((TLRPC.Chat) e23).photo == null) : ((TLRPC.User) e23).photo != null) {
                        spannableStringBuilder4.append((CharSequence) "a ");
                        af0 af0Var2 = new af0(18.0f, i7, ic2Var);
                        le0 le0Var = af0Var2.c;
                        le0Var.o(e23);
                        af0Var2.b.T(e23, le0Var, null);
                        spannableStringBuilder4.setSpan(af0Var2, spannableStringBuilder4.length() - 2, spannableStringBuilder4.length() - 1, 33);
                    }
                    spannableStringBuilder4.append((CharSequence) km3.t(e23));
                } else if (z7) {
                    if (tL_messageActionStarGift.gift_num > 0 && (starGift = tL_messageActionStarGift.gift) != null && (str3 = starGift.title) != null) {
                        spannableStringBuilder4.append((CharSequence) str3).append((CharSequence) " #").append((CharSequence) xo6.E(tL_messageActionStarGift.gift_num, ','));
                    } else {
                        spannableStringBuilder4.append((CharSequence) xo6.M0(2131750320, null));
                    }
                } else {
                    if (tL_messageActionStarGift.prepaid_upgrade) {
                        i2 = 2131750309;
                    } else {
                        i2 = 2131750318;
                    }
                    spannableStringBuilder4.append((CharSequence) xo6.M0(i2, null)).append((CharSequence) " ");
                    if (!(e22 instanceof TLRPC.User) ? !(!(e22 instanceof TLRPC.Chat) || ((TLRPC.Chat) e22).photo == null) : ((TLRPC.User) e22).photo != null) {
                        spannableStringBuilder4.append((CharSequence) "a ");
                        af0 af0Var3 = new af0(18.0f, i7, ic2Var);
                        le0 le0Var2 = af0Var3.c;
                        le0Var2.o(e22);
                        af0Var3.b.T(e22, le0Var2, null);
                        spannableStringBuilder4.setSpan(af0Var3, spannableStringBuilder4.length() - 2, spannableStringBuilder4.length() - 1, 33);
                    }
                    spannableStringBuilder4.append((CharSequence) km3.t(e22));
                }
                int g = ((int) pq7.v1(i7).r4.K3.g(TimeUnit.SECONDS)) - (ConnectionsManager.getInstance(i7).getCurrentTime() - fi7Var.k.date);
                if (((fi7Var.a4() && !z7) || !tL_messageActionStarGift.converted) && tL_messageActionStarGift.convert_stars > 0 && g > 0 && !tL_messageActionStarGift.refunded) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (tL_messageActionStarGift.refunded) {
                    W2 = xo6.M0(2131750346, null);
                } else {
                    TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_messageActionStarGift.message;
                    if (tL_textWithEntities2 != null && !TextUtils.isEmpty(tL_textWithEntities2.text)) {
                        SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(tL_messageActionStarGift.message.text);
                        textPaint.setTextSize(cn.M(13.0f));
                        fi7.b(spannableStringBuilder5, tL_messageActionStarGift.message.entities, false, false, true, true, 0);
                        W2 = fi7.O5(u24.m(spannableStringBuilder5, textPaint.getFontMetricsInt(), false, null, 0), tL_messageActionStarGift.message.entities, textPaint.getFontMetricsInt(), false);
                    } else if (tL_messageActionStarGift.auction_acquired) {
                        W2 = xo6.a0(null, null, 2131750301, xo6.E(tL_messageActionStarGift.gift.stars + tL_messageActionStarGift.upgrade_stars, ','));
                    } else if (z6) {
                        if (tL_messageActionStarGift.converted) {
                            W2 = xo6.H(',', "Gift2ActionConvertedInfo", (int) j);
                        } else if (z4 && j > 0) {
                            W2 = cn.W2(xo6.H(',', "Gift2ActionInfoChannel", (int) j));
                        } else {
                            W2 = cn.W2(xo6.M0(2131750339, null));
                        }
                    } else if (z7) {
                        if (tL_messageActionStarGift.converted && j > 0) {
                            W2 = xo6.H(',', "Gift2ActionConvertedInfo", (int) j);
                        } else if (tL_messageActionStarGift.can_upgrade) {
                            W2 = cn.W2(xo6.M0(2131750323, null));
                        } else {
                            W2 = cn.W2(xo6.M0(2131750324, null));
                        }
                    } else if (z3) {
                        if (fi7Var.a4()) {
                            M0 = xo6.a0(null, null, 2131750311, uwc.l(a2));
                        } else {
                            M0 = xo6.M0(2131750312, null);
                        }
                        W2 = cn.W2(M0);
                    } else if (fi7Var.a4()) {
                        if (z4 && j > 0) {
                            W2 = cn.W2(xo6.K("Gift2ActionOutInfo", (int) j, ',', uwc.l(a2)));
                        } else if (tL_messageActionStarGift.can_upgrade) {
                            W2 = cn.W2(xo6.a0(null, null, 2131750332, uwc.l(a2)));
                        } else {
                            W2 = cn.W2(xo6.a0(null, null, 2131750333, uwc.l(a2)));
                        }
                    } else if (tL_messageActionStarGift.converted) {
                        W2 = xo6.H(',', "Gift2ActionConvertedInfo", (int) j);
                    } else if (tL_messageActionStarGift.saved) {
                        if (!z4) {
                            W2 = xo6.M0(2131750347, null);
                        } else {
                            W2 = xo6.M0(2131750326, null);
                        }
                    } else if (!z4) {
                        W2 = xo6.M0(2131750348, null);
                    } else {
                        W2 = cn.W2(xo6.H(',', "Gift2ActionInfo", (int) j));
                    }
                }
                TL_stars.StarGift starGift2 = tL_messageActionStarGift.gift;
                if (starGift2 != null && starGift2.limited) {
                    int i9 = starGift2.availability_total;
                    if (i9 > 1500) {
                        c = 0;
                        valueOf = cn.p0(i9, 0);
                    } else {
                        c = 0;
                        valueOf = Integer.valueOf(i9);
                    }
                    Object[] objArr = new Object[1];
                    objArr[c] = valueOf;
                    str4 = null;
                    str5 = xo6.a0(null, null, 2131750014, objArr);
                } else {
                    str4 = null;
                    str5 = null;
                }
                CharSequence M05 = xo6.M0(2131754619, str4);
                SpannableStringBuilder spannableStringBuilder6 = M05;
                spannableStringBuilder6 = M05;
                if (!fi7Var.a4() && z3) {
                    SpannableStringBuilder spannableStringBuilder7 = new SpannableStringBuilder();
                    spannableStringBuilder7.append("^  ");
                    pr2 pr2Var = new pr2(2131231228, 0);
                    pr2Var.L = 0.8f;
                    pr2Var.M = 0.8f;
                    spannableStringBuilder7.setSpan(pr2Var, 0, 1, 33);
                    spannableStringBuilder7.append(xo6.M0(2131749752, null));
                    spannableStringBuilder6 = spannableStringBuilder7;
                }
                TL_stars.StarGift starGift3 = tL_messageActionStarGift.gift;
                if (starGift3 != null && starGift3.released_by != null && (q = km3.q(pq7.v1(i7).e2(km3.n(tL_messageActionStarGift.gift.released_by)))) != null) {
                    String a03 = xo6.a0(null, null, 2131750328, "@".concat(q));
                    int[] iArr = meb.E3;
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
                        spannableStringBuilder.setSpan(new id2((byte) 1), indexOf, i3 + indexOf, 0);
                    }
                } else {
                    spannableStringBuilder = null;
                }
                n(spannableStringBuilder4, spannableStringBuilder, W2, false, spannableStringBuilder6, 11, str5, this.n, true);
            } else if (messageAction instanceof TLRPC.TL_messageActionGiftTon) {
                n(xo6.M0(2131754617, null), null, fi7Var.v, false, xo6.M0(2131754619, null), 11, null, this.n, true);
            } else {
                n(xo6.M0(2131754546, null), null, fi7Var.v, false, xo6.M0(2131754619, null), 11, null, this.n, true);
            }
        } else if (i6 == 31) {
            TL_stars.StarGift starGift4 = ((TLRPC.TL_chatThemeUniqueGift) ((TLRPC.TL_messageActionSetChatTheme) fi7Var.k.action).theme).gift;
            StringBuilder sb = new StringBuilder();
            sb.append(starGift4.title);
            sb.append(" #");
            String k = yz6.k(starGift4.num, ',', sb);
            long d12 = fi7Var.d1();
            if (hwc.h(i7).e() == d12) {
                str2 = null;
                a0 = xo6.a0(null, null, 2131749265, k);
            } else {
                str2 = null;
                a0 = xo6.a0(null, null, 2131749266, km3.r(i7, d12), k);
            }
            n(null, null, cn.W2(a0), false, xo6.M0(2131749267, str2), 11, null, this.n, true);
        } else if (i6 == 18) {
            TLRPC.MessageAction messageAction2 = fi7Var.k.action;
            if (messageAction2 instanceof TLRPC.TL_messageActionGiftPremium) {
                tL_textWithEntities = ((TLRPC.TL_messageActionGiftPremium) messageAction2).message;
            } else if (messageAction2 instanceof TLRPC.TL_messageActionGiftCode) {
                tL_textWithEntities = ((TLRPC.TL_messageActionGiftCode) messageAction2).message;
            } else {
                tL_textWithEntities = null;
            }
            if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
                SpannableStringBuilder spannableStringBuilder8 = new SpannableStringBuilder(tL_textWithEntities.text);
                textPaint.setTextSize(cn.M(13.0f));
                fi7.b(spannableStringBuilder8, tL_textWithEntities.entities, false, false, true, true, 0);
                str = null;
                charSequence2 = fi7.O5(u24.m(spannableStringBuilder8, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
            } else {
                str = null;
                charSequence2 = null;
            }
            if (charSequence2 == null) {
                charSequence2 = xo6.M0(2131754634, str);
            }
            CharSequence charSequence3 = charSequence2;
            fi7 fi7Var2 = this.i;
            if (fi7Var2 != null && (fi7Var2.k.action instanceof TLRPC.TL_messageActionGiftCode) && !V()) {
                i = 2131749346;
            } else {
                i = 2131754627;
            }
            CharSequence M06 = xo6.M0(i, null);
            TLRPC.MessageAction messageAction3 = fi7Var.k.action;
            int i10 = messageAction3.months;
            if (i10 >= 1) {
                n(xo6.H(',', "ActionGiftPremiumTitle2", i10), null, charSequence3, true, M06, 11, null, this.n, false);
            } else {
                n(xo6.H(',', "ActionGiftPremiumTitle2Days", messageAction3.days), null, charSequence3, true, M06, 11, null, this.n, false);
            }
        }
    }

    @Override
    public final int x() {
        fi7 fi7Var = this.i;
        if (fi7Var != null && fi7Var.D == 30) {
            return cn.M(16.0f);
        }
        return 0;
    }

    @Override
    public final int z() {
        fi7 fi7Var = this.i;
        if (fi7Var != null && fi7Var.D == 30) {
            return 14;
        }
        return 16;
    }
}
