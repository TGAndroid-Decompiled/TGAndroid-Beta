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
public final class e05 extends h61 {
    public static final HashMap k0;
    public TLRPC.Document g0;
    public TLRPC.VideoSize h0;
    public boolean i0;
    public final s64 j0;

    static {
        HashMap hashMap = new HashMap();
        k0 = hashMap;
        o40.s(1, hashMap, "1⃣", 3, "2⃣");
        o40.s(6, hashMap, "3⃣", 12, "4⃣");
        hashMap.put(24, "5⃣");
    }

    public e05(vb2 vb2Var, int i, rxb rxbVar) {
        super(vb2Var, i, rxbVar);
        this.j0 = new s64(this, vb2Var, (byte) 4);
    }

    @Override
    public final boolean C() {
        return this.j;
    }

    @Override
    public final void I(xa7 xa7Var, im1 im1Var) {
        if (im1Var == null) {
            return;
        }
        this.a.playSoundEffect(0);
        K(xa7Var, im1Var);
    }

    @Override
    public final void K(xa7 xa7Var, im1 im1Var) {
        TLRPC.Message message;
        int i = xa7Var.D;
        ea2 ea2Var = this.a;
        if (i == 25) {
            im1 delegate = ea2Var.getDelegate();
            if (delegate != null) {
                bm.f3(new mj4(this, delegate, (TLRPC.TL_messageActionGiftCode) this.i.k.action, (byte) 7));
                return;
            }
            return;
        }
        String str = null;
        if (i == 18) {
            TLRPC.TL_premiumGiftOption tL_premiumGiftOption = new TLRPC.TL_premiumGiftOption();
            xa7 xa7Var2 = this.i;
            TLRPC.MessageAction messageAction = xa7Var2.k.action;
            tL_premiumGiftOption.amount = messageAction.amount;
            tL_premiumGiftOption.months = messageAction.months;
            tL_premiumGiftOption.currency = messageAction.currency;
            if (xa7Var2 != null && (messageAction instanceof TLRPC.TL_messageActionGiftCode) && !V()) {
                str = ((TLRPC.TL_messageActionGiftCode) this.i.k.action).slug;
            }
            String str2 = str;
            im1 delegate2 = ea2Var.getDelegate();
            if (delegate2 != null) {
                bm.f3(new kp1(this, delegate2, tL_premiumGiftOption, str2, (byte) 22));
                return;
            }
            return;
        }
        xa7 xa7Var3 = this.i;
        if (xa7Var3 != null && (message = xa7Var3.k) != null) {
            rxb rxbVar = ea2Var.I0.J;
            TLRPC.MessageAction messageAction2 = message.action;
            if (messageAction2 instanceof TLRPC.TL_messageActionGiftStars) {
                Context context = ea2Var.getContext();
                TLRPC.Message message2 = xa7Var3.k;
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
                g9b.m1(context, false, 0L, this.c, starsTransaction, rxbVar);
            } else if (messageAction2 instanceof TLRPC.TL_messageActionPrizeStars) {
                Context context2 = ea2Var.getContext();
                TLRPC.Message message3 = xa7Var3.k;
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
                g9b.m1(context2, false, 0L, this.c, starsTransaction2, rxbVar);
            } else if (messageAction2 instanceof TLRPC.TL_messageActionGiftTon) {
                Context context3 = ea2Var.getContext();
                TLRPC.Message message4 = xa7Var3.k;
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
                g9b.m1(context3, false, 0L, this.c, starsTransaction3, rxbVar);
            } else if (messageAction2 instanceof TLRPC.TL_messageActionStarGift) {
                if (!((TLRPC.TL_messageActionStarGift) messageAction2).forceIn) {
                    p4b p4bVar = new p4b(ea2Var.getContext(), this.c, xa7.B0(xa7Var3.k), this.d, null);
                    p4bVar.h2(xa7Var3, null);
                    p4bVar.show();
                }
            } else if (messageAction2 instanceof TLRPC.TL_messageActionStarGiftUnique) {
                if (((TLRPC.TL_messageActionStarGiftUnique) messageAction2).gift.burned) {
                    e S = LaunchActivity.S();
                    if (S != null) {
                        zu2.u(null, 2131743438, m41.b0(S), 2131624021, 36);
                        return;
                    }
                    return;
                }
                p4b p4bVar2 = new p4b(ea2Var.getContext(), this.c, xa7.B0(xa7Var3.k), this.d, null);
                p4bVar2.h2(xa7Var3, null);
                p4bVar2.show();
            } else if (messageAction2 instanceof TLRPC.TL_messageActionSetChatTheme) {
                TLRPC.ChatTheme chatTheme = ((TLRPC.TL_messageActionSetChatTheme) messageAction2).theme;
                if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
                    TL_stars.StarGift starGift = ((TLRPC.TL_chatThemeUniqueGift) chatTheme).gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        p4b p4bVar3 = new p4b(ea2Var.getContext(), this.c, 0L, this.d, null);
                        p4bVar3.i2(starGift.slug, (TL_stars.TL_starGiftUnique) starGift, null);
                        p4bVar3.show();
                    }
                }
            }
        }
    }

    @Override
    public final void P(defpackage.xa7 r23, boolean r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e05.P(xa7, boolean):void");
    }

    public final boolean V() {
        xa7 xa7Var = this.i;
        if (xa7Var != null) {
            TLRPC.Message message = xa7Var.k;
            TLRPC.MessageAction messageAction = message.action;
            if (((messageAction instanceof TLRPC.TL_messageActionGiftCode) || (messageAction instanceof TLRPC.TL_messageActionGiftStars)) && (message.from_id instanceof TLRPC.TL_peerUser)) {
                return klc.D(ij7.s1(this.c).X1(Long.valueOf(this.i.k.from_id.user_id)));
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
        TLRPC.MessageAction messageAction = xa7Var.k.action;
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
        CharSequence V2;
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
        xa7 xa7Var = this.i;
        int i6 = xa7Var.D;
        ea2 ea2Var = this.a;
        int i7 = this.c;
        TextPaint textPaint = this.g;
        if (i6 == 25) {
            int M = this.n - bm.M(16.0f);
            TextPaint textPaint2 = this.f;
            textPaint2.setTextSize(bm.M(14.0f));
            textPaint.setTextSize(bm.M(13.0f));
            TLRPC.TL_messageActionGiftCode tL_messageActionGiftCode = (TLRPC.TL_messageActionGiftCode) this.i.k.action;
            int i8 = tL_messageActionGiftCode.months;
            TLRPC.Chat M04 = ij7.s1(i7).M0(Long.valueOf(-ri3.n(tL_messageActionGiftCode.boost_peer)));
            if (M04 == null) {
                str6 = null;
            } else {
                str6 = M04.title;
            }
            boolean z5 = tL_messageActionGiftCode.via_giveaway;
            if (tL_messageActionGiftCode.unclaimed) {
                M03 = fi6.M0(2131753163, null);
            } else {
                M03 = fi6.M0(2131753529, null);
            }
            if (i8 == 12) {
                G = fi6.G(1, "BoldYears", new Object[0]);
            } else {
                G = fi6.G(i8, "BoldMonths", new Object[0]);
            }
            if (z5) {
                if (tL_messageActionGiftCode.unclaimed) {
                    spannableStringBuilder2 = new SpannableStringBuilder(bm.V2(fi6.a0(null, null, 2131753153, str6)));
                    spannableStringBuilder2.append((CharSequence) "\n\n");
                    a37.s(null, null, 2131753162, new Object[]{G}, spannableStringBuilder2);
                } else {
                    spannableStringBuilder2 = new SpannableStringBuilder(bm.V2(fi6.a0(null, null, 2131753294, str6)));
                    spannableStringBuilder2.append((CharSequence) "\n\n");
                    a37.s(null, null, 2131753295, new Object[]{G}, spannableStringBuilder2);
                }
            } else {
                if (str6 == null) {
                    a02 = fi6.M0(2131753297, null);
                } else {
                    a02 = fi6.a0(null, null, 2131753298, str6);
                }
                spannableStringBuilder2 = new SpannableStringBuilder(bm.V2(a02));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                a37.s(null, null, 2131753299, new Object[]{G}, spannableStringBuilder2);
            }
            String M05 = fi6.M0(2131753296, null);
            SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(M03);
            valueOf2.setSpan(new whc(bm.o()), 0, valueOf2.length(), 33);
            Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
            this.y = new StaticLayout(valueOf2, textPaint2, M, alignment, 1.1f, 0.0f, false);
            this.B = null;
            this.A = null;
            g61 g61Var = this.H;
            if (g61Var != null) {
                bn.release(g61Var.i.a, g61Var.h);
            }
            g61 g61Var2 = new g61(this);
            this.H = g61Var2;
            g61Var2.a(M, textPaint, spannableStringBuilder2);
            SpannableStringBuilder valueOf3 = SpannableStringBuilder.valueOf(M05);
            valueOf3.setSpan(new whc(bm.o()), 0, valueOf3.length(), 33);
            this.D = false;
            this.E = 0;
            this.L = null;
            StaticLayout staticLayout = new StaticLayout(valueOf3, (TextPaint) ea2Var.U("paintChatActionText"), M, alignment, 1.0f, 0.0f, false);
            this.M = staticLayout;
            this.O = true;
            this.N = h61.H(staticLayout);
        } else if (i6 == 30) {
            TLRPC.User X1 = ij7.s1(i7).X1(Long.valueOf(xa7.B0(xa7Var.k)));
            TLRPC.MessageAction messageAction = xa7Var.k.action;
            if (messageAction instanceof TLRPC.TL_messageActionGiftStars) {
                CharSequence H = fi6.H(',', "ActionGiftStarsTitle", (int) ((TLRPC.TL_messageActionGiftStars) messageAction).stars);
                if (xa7Var.Q3()) {
                    M02 = fi6.a0(null, null, 2131754624, klc.l(X1));
                } else {
                    M02 = fi6.M0(2131754623, null);
                }
                n(H, null, bm.V2(M02), false, fi6.M0(2131754619, null), 11, null, this.n, true);
            } else if ((messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) && ((TLRPC.TL_messageActionStarGiftUnique) messageAction).refunded) {
                long e = wkc.h(i7).e();
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) xa7Var.k.action;
                if (xa7Var.Q3() != (!tL_messageActionStarGiftUnique.upgrade)) {
                    e = xa7.B0(xa7Var.k);
                }
                TLRPC.User X12 = ij7.s1(i7).X1(Long.valueOf(e));
                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                if (tL_messageActionStarGiftUnique.prepaid_upgrade) {
                    i5 = 2131750379;
                } else {
                    i5 = 2131750388;
                }
                spannableStringBuilder3.append((CharSequence) fi6.M0(i5, null)).append((CharSequence) " ");
                if (X12 != null && X12.photo != null) {
                    spannableStringBuilder3.append((CharSequence) "a ");
                    pd0 pd0Var = new pd0(18.0f, i7, ea2Var);
                    pd0Var.e(X12);
                    spannableStringBuilder3.setSpan(pd0Var, spannableStringBuilder3.length() - 2, spannableStringBuilder3.length() - 1, 33);
                }
                spannableStringBuilder3.append((CharSequence) klc.l(X12));
                n(spannableStringBuilder3, null, fi6.M0(2131750380, null), false, fi6.M0(2131754619, null), 12, fi6.M0(2131749831, null), this.n, true);
            } else if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                long j = tL_messageActionStarGift.convert_stars;
                long e2 = wkc.h(i7).e();
                TLRPC.Peer peer2 = tL_messageActionStarGift.peer;
                if (peer2 != null && (!tL_messageActionStarGift.prepaid_upgrade || (peer2 instanceof TLRPC.TL_peerChannel))) {
                    z = true;
                } else {
                    z = false;
                }
                if (xa7.B0(xa7Var.k) == e2 && !z) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                long a1 = xa7Var.a1();
                if (!tL_messageActionStarGift.prepaid_upgrade && (peer = tL_messageActionStarGift.from_id) != null) {
                    a1 = ri3.n(peer);
                }
                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
                boolean z6 = z;
                TLObject b2 = ij7.s1(i7).b2(a1);
                long n = ri3.n(tL_messageActionStarGift.to_id);
                boolean z7 = z2;
                TLObject b22 = ij7.s1(i7).b2(n);
                if (tL_messageActionStarGift.can_upgrade && !tL_messageActionStarGift.converted && tL_messageActionStarGift.upgrade_stars > 0 && !tL_messageActionStarGift.upgraded) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (n != 0 && tL_messageActionStarGift.auction_acquired && b22 != null) {
                    spannableStringBuilder4.append((CharSequence) fi6.M0(2131750385, null)).append((CharSequence) " ");
                    if (!(b22 instanceof TLRPC.User) ? !(!(b22 instanceof TLRPC.Chat) || ((TLRPC.Chat) b22).photo == null) : ((TLRPC.User) b22).photo != null) {
                        spannableStringBuilder4.append((CharSequence) "a ");
                        pd0 pd0Var2 = new pd0(18.0f, i7, ea2Var);
                        ad0 ad0Var = pd0Var2.c;
                        ad0Var.o(b22);
                        pd0Var2.b.U(b22, ad0Var, null);
                        spannableStringBuilder4.setSpan(pd0Var2, spannableStringBuilder4.length() - 2, spannableStringBuilder4.length() - 1, 33);
                    }
                    spannableStringBuilder4.append((CharSequence) ri3.t(b22));
                } else if (z7) {
                    if (tL_messageActionStarGift.gift_num > 0 && (starGift = tL_messageActionStarGift.gift) != null && (str3 = starGift.title) != null) {
                        spannableStringBuilder4.append((CharSequence) str3).append((CharSequence) " #").append((CharSequence) fi6.E(tL_messageActionStarGift.gift_num, ','));
                    } else {
                        spannableStringBuilder4.append((CharSequence) fi6.M0(2131750390, null));
                    }
                } else {
                    if (tL_messageActionStarGift.prepaid_upgrade) {
                        i2 = 2131750379;
                    } else {
                        i2 = 2131750388;
                    }
                    spannableStringBuilder4.append((CharSequence) fi6.M0(i2, null)).append((CharSequence) " ");
                    if (!(b2 instanceof TLRPC.User) ? !(!(b2 instanceof TLRPC.Chat) || ((TLRPC.Chat) b2).photo == null) : ((TLRPC.User) b2).photo != null) {
                        spannableStringBuilder4.append((CharSequence) "a ");
                        pd0 pd0Var3 = new pd0(18.0f, i7, ea2Var);
                        ad0 ad0Var2 = pd0Var3.c;
                        ad0Var2.o(b2);
                        pd0Var3.b.U(b2, ad0Var2, null);
                        spannableStringBuilder4.setSpan(pd0Var3, spannableStringBuilder4.length() - 2, spannableStringBuilder4.length() - 1, 33);
                    }
                    spannableStringBuilder4.append((CharSequence) ri3.t(b2));
                }
                int g = ((int) ij7.s1(i7).n4.E3.g(TimeUnit.SECONDS)) - (ConnectionsManager.getInstance(i7).getCurrentTime() - xa7Var.k.date);
                if (((xa7Var.Q3() && !z7) || !tL_messageActionStarGift.converted) && tL_messageActionStarGift.convert_stars > 0 && g > 0 && !tL_messageActionStarGift.refunded) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (tL_messageActionStarGift.refunded) {
                    V2 = fi6.M0(2131750416, null);
                } else {
                    TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_messageActionStarGift.message;
                    if (tL_textWithEntities2 != null && !TextUtils.isEmpty(tL_textWithEntities2.text)) {
                        SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(tL_messageActionStarGift.message.text);
                        textPaint.setTextSize(bm.M(13.0f));
                        xa7.b(spannableStringBuilder5, tL_messageActionStarGift.message.entities, false, false, true, true, 0);
                        V2 = xa7.E5(oy3.m(spannableStringBuilder5, textPaint.getFontMetricsInt(), false, null, 0), tL_messageActionStarGift.message.entities, textPaint.getFontMetricsInt(), false);
                    } else if (tL_messageActionStarGift.auction_acquired) {
                        V2 = fi6.a0(null, null, 2131750371, fi6.E(tL_messageActionStarGift.gift.stars + tL_messageActionStarGift.upgrade_stars, ','));
                    } else if (z6) {
                        if (tL_messageActionStarGift.converted) {
                            V2 = fi6.H(',', "Gift2ActionConvertedInfo", (int) j);
                        } else if (z4 && j > 0) {
                            V2 = bm.V2(fi6.H(',', "Gift2ActionInfoChannel", (int) j));
                        } else {
                            V2 = bm.V2(fi6.M0(2131750409, null));
                        }
                    } else if (z7) {
                        if (tL_messageActionStarGift.converted && j > 0) {
                            V2 = fi6.H(',', "Gift2ActionConvertedInfo", (int) j);
                        } else if (tL_messageActionStarGift.can_upgrade) {
                            V2 = bm.V2(fi6.M0(2131750393, null));
                        } else {
                            V2 = bm.V2(fi6.M0(2131750394, null));
                        }
                    } else if (z3) {
                        if (xa7Var.Q3()) {
                            M0 = fi6.a0(null, null, 2131750381, klc.l(X1));
                        } else {
                            M0 = fi6.M0(2131750382, null);
                        }
                        V2 = bm.V2(M0);
                    } else if (xa7Var.Q3()) {
                        if (z4 && j > 0) {
                            V2 = bm.V2(fi6.K("Gift2ActionOutInfo", (int) j, ',', klc.l(X1)));
                        } else if (tL_messageActionStarGift.can_upgrade) {
                            V2 = bm.V2(fi6.a0(null, null, 2131750402, klc.l(X1)));
                        } else {
                            V2 = bm.V2(fi6.a0(null, null, 2131750403, klc.l(X1)));
                        }
                    } else if (tL_messageActionStarGift.converted) {
                        V2 = fi6.H(',', "Gift2ActionConvertedInfo", (int) j);
                    } else if (tL_messageActionStarGift.saved) {
                        if (!z4) {
                            V2 = fi6.M0(2131750417, null);
                        } else {
                            V2 = fi6.M0(2131750396, null);
                        }
                    } else if (!z4) {
                        V2 = fi6.M0(2131750418, null);
                    } else {
                        V2 = bm.V2(fi6.H(',', "Gift2ActionInfo", (int) j));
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
                    str5 = fi6.a0(null, null, 2131750084, objArr);
                } else {
                    str4 = null;
                    str5 = null;
                }
                CharSequence M06 = fi6.M0(2131754619, str4);
                SpannableStringBuilder spannableStringBuilder6 = M06;
                spannableStringBuilder6 = M06;
                if (!xa7Var.Q3() && z3) {
                    SpannableStringBuilder spannableStringBuilder7 = new SpannableStringBuilder();
                    spannableStringBuilder7.append("^  ");
                    ip2 ip2Var = new ip2(2131231225, 0);
                    ip2Var.I = 0.8f;
                    ip2Var.J = 0.8f;
                    spannableStringBuilder7.setSpan(ip2Var, 0, 1, 33);
                    spannableStringBuilder7.append(fi6.M0(2131749822, null));
                    spannableStringBuilder6 = spannableStringBuilder7;
                }
                TL_stars.StarGift starGift3 = tL_messageActionStarGift.gift;
                if (starGift3 != null && starGift3.released_by != null && (q = ri3.q(ij7.s1(i7).b2(ri3.n(tL_messageActionStarGift.gift.released_by)))) != null) {
                    String a03 = fi6.a0(null, null, 2131750398, "@".concat(q));
                    int i10 = p4b.y3;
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
                        spannableStringBuilder.setSpan(new eb2((byte) 1), indexOf, i3 + indexOf, 0);
                    }
                } else {
                    spannableStringBuilder = null;
                }
                n(spannableStringBuilder4, spannableStringBuilder, V2, false, spannableStringBuilder6, 11, str5, this.n, true);
            } else if (messageAction instanceof TLRPC.TL_messageActionGiftTon) {
                n(fi6.M0(2131754617, null), null, xa7Var.v, false, fi6.M0(2131754619, null), 11, null, this.n, true);
            } else {
                n(fi6.M0(2131754546, null), null, xa7Var.v, false, fi6.M0(2131754619, null), 11, null, this.n, true);
            }
        } else if (i6 == 31) {
            TL_stars.StarGift starGift4 = ((TLRPC.TL_chatThemeUniqueGift) ((TLRPC.TL_messageActionSetChatTheme) xa7Var.k.action).theme).gift;
            StringBuilder sb = new StringBuilder();
            sb.append(starGift4.title);
            sb.append(" #");
            String m = a37.m(starGift4.num, ',', sb);
            long a12 = xa7Var.a1();
            if (wkc.h(i7).e() == a12) {
                str2 = null;
                a0 = fi6.a0(null, null, 2131749335, m);
            } else {
                str2 = null;
                a0 = fi6.a0(null, null, 2131749336, ri3.r(i7, a12), m);
            }
            n(null, null, bm.V2(a0), false, fi6.M0(2131749337, str2), 11, null, this.n, true);
        } else if (i6 == 18) {
            TLRPC.MessageAction messageAction2 = xa7Var.k.action;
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
                xa7.b(spannableStringBuilder8, tL_textWithEntities.entities, false, false, true, true, 0);
                str = null;
                charSequence2 = xa7.E5(oy3.m(spannableStringBuilder8, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
            } else {
                str = null;
                charSequence2 = null;
            }
            if (charSequence2 == null) {
                charSequence2 = fi6.M0(2131754634, str);
            }
            CharSequence charSequence3 = charSequence2;
            xa7 xa7Var2 = this.i;
            if (xa7Var2 != null && (xa7Var2.k.action instanceof TLRPC.TL_messageActionGiftCode) && !V()) {
                i = 2131749416;
            } else {
                i = 2131754627;
            }
            CharSequence M07 = fi6.M0(i, null);
            TLRPC.MessageAction messageAction3 = xa7Var.k.action;
            int i11 = messageAction3.months;
            if (i11 >= 1) {
                n(fi6.H(',', "ActionGiftPremiumTitle2", i11), null, charSequence3, true, M07, 11, null, this.n, false);
            } else {
                n(fi6.H(',', "ActionGiftPremiumTitle2Days", messageAction3.days), null, charSequence3, true, M07, 11, null, this.n, false);
            }
        }
    }

    @Override
    public final int x() {
        xa7 xa7Var = this.i;
        if (xa7Var != null && xa7Var.D == 30) {
            return bm.M(16.0f);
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
