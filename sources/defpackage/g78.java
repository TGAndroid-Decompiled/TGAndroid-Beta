package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.SystemClock;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.AlignmentSpan;
import android.util.StateSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.TLMethod_payments_acceptStarGiftOnchainOffer;
import org.telegram.tlgen.TLMethod_payments_cancelStarGiftOnchainOffer;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
public final class g78 extends y71 {
    public TLRPC.TL_messageActionStarGiftOnchainOffer g0;
    public boolean h0;
    public int i0;
    public boolean j0;
    public z85 k0;
    public final ArrayList l0;
    public re m0;
    public int n0;
    public final int[] o0;
    public final float[] p0;
    private final Path q0;
    private final Path r0;
    public final float[] s0;
    public final RectF t0;

    public g78(ih2 ih2Var, int i, h8c h8cVar) {
        super(ih2Var, i, h8cVar);
        this.i0 = -1;
        this.l0 = new ArrayList();
        this.o0 = new int[]{16842910, 16842919};
        this.p0 = new float[8];
        this.q0 = new Path();
        this.r0 = new Path();
        this.s0 = new float[8];
        this.t0 = new RectF();
    }

    public static SpannableStringBuilder V(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(cn.J2(str, false, cn.M(6.0f), -cn.M(1.3f), 0.8f, 2131231204));
        spannableStringBuilder.insert(0, (CharSequence) "*");
        spannableStringBuilder.setSpan(new am3(cn.M(18.0f)), 0, 1, 33);
        if (Build.VERSION.SDK_INT >= 29) {
            ay1.p();
            spannableStringBuilder.setSpan(ay1.g(cn.M(12.0f)), 0, spannableStringBuilder.length(), 33);
        }
        spannableStringBuilder.setSpan(new AlignmentSpan.Standard(Layout.Alignment.ALIGN_NORMAL), 0, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    @Override
    public final boolean A() {
        fi7 fi7Var = this.i;
        if (fi7Var != null && fi7Var.D == 33) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean B() {
        fi7 fi7Var;
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.g0;
        if ((tL_messageActionStarGiftOnchainOffer == null || tL_messageActionStarGiftOnchainOffer.buyer) && (fi7Var = this.i) != null && fi7Var.D == 33) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean D() {
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.g0;
        if (tL_messageActionStarGiftOnchainOffer != null && this.h0 && g98.l(this.c, tL_messageActionStarGiftOnchainOffer.offer_id)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean E(float f, float f2) {
        fi7 fi7Var = this.i;
        if (fi7Var != null && fi7Var.D == 33 && this.s.contains(f, f2)) {
            if (this.M == null || !this.t.contains(f, f2)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean F(fi7 fi7Var) {
        return true;
    }

    @Override
    public final void I(fi7 fi7Var, co1 co1Var) {
        e T;
        if (this.g0 == null) {
            return;
        }
        ic2 ic2Var = this.a;
        ic2Var.playSoundEffect(0);
        if (co1Var != null) {
            T = co1Var.x();
        } else {
            T = LaunchActivity.T();
        }
        if (T != null) {
            final d61 b0 = d61.b0(T);
            if (this.g0.buyer) {
                final Context context = ic2Var.getContext();
                int i1 = fi7Var.i1();
                final TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.g0;
                HashMap hashMap = g98.a;
                final long j = tL_messageActionStarGiftOnchainOffer.offer_id;
                if (g98.b(j)) {
                    TLMethod_payments_cancelStarGiftOnchainOffer tLMethod_payments_cancelStarGiftOnchainOffer = new TLMethod_payments_cancelStarGiftOnchainOffer();
                    tLMethod_payments_cancelStarGiftOnchainOffer.offer_msg_id = i1;
                    final int i = this.c;
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
                    oc ocVar = new oc((byte) 0);
                    final h8c h8cVar = this.d;
                    connectionsManager.sendRequestTyped(tLMethod_payments_cancelStarGiftOnchainOffer, ocVar, new dyc() {
                        @Override
                        public final void a(Object obj, Object obj2) {
                            TL_stars.TL_payments_starGiftOnchainOfferTx tL_payments_starGiftOnchainOfferTx = (TL_stars.TL_payments_starGiftOnchainOfferTx) obj;
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                            long j2 = j;
                            Context context2 = context;
                            int i2 = i;
                            h8c h8cVar2 = h8cVar;
                            d61 d61Var = b0;
                            if (tL_payments_starGiftOnchainOfferTx != null && tL_payments_starGiftOnchainOfferTx.message != null) {
                                we5 p = g98.p(context2, h8cVar2, d61Var, i2, tL_payments_starGiftOnchainOfferTx);
                                if (p == null) {
                                    g98.g(j2);
                                    return;
                                }
                                p68 p68Var = new p68(context2, i2, tL_messageActionStarGiftOnchainOffer, tL_payments_starGiftOnchainOfferTx, p, h8cVar2, d61Var);
                                int i3 = x88.y2;
                                boolean[] zArr = new boolean[1];
                                vn7 vn7Var = new vn7(zArr, r11, p68Var, (byte) 28);
                                cn.h3(vn7Var, 5000L);
                                Runnable[] runnableArr = {c.F(i2).m(p, new o(zArr, vn7Var, p68Var, (byte) 24))};
                                return;
                            }
                            g98.g(j2);
                            z98.w(context2, i2, h8cVar2, d61Var, tL_error, null);
                        }
                    });
                }
            } else {
                final Context context2 = ic2Var.getContext();
                final int i12 = fi7Var.i1();
                final TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer2 = this.g0;
                HashMap hashMap2 = g98.a;
                final long j2 = tL_messageActionStarGiftOnchainOffer2.offer_id;
                final int i2 = this.c;
                if (g98.k(i2, j2)) {
                    g98.r(b0);
                } else if (g98.b(j2)) {
                    TLMethod_payments_acceptStarGiftOnchainOffer tLMethod_payments_acceptStarGiftOnchainOffer = new TLMethod_payments_acceptStarGiftOnchainOffer();
                    tLMethod_payments_acceptStarGiftOnchainOffer.offer_msg_id = i12;
                    ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(i2);
                    oc ocVar2 = new oc((byte) 0);
                    final h8c h8cVar2 = this.d;
                    connectionsManager2.sendRequestTyped(tLMethod_payments_acceptStarGiftOnchainOffer, ocVar2, new dyc() {
                        @Override
                        public final void a(Object obj, Object obj2) {
                            String str;
                            TL_stars.TL_payments_starGiftOnchainOfferTx tL_payments_starGiftOnchainOfferTx = (TL_stars.TL_payments_starGiftOnchainOfferTx) obj;
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                            long j3 = j2;
                            Context context3 = context2;
                            h8c h8cVar3 = h8cVar2;
                            int i3 = i2;
                            d61 d61Var = b0;
                            if (tL_payments_starGiftOnchainOfferTx != null && tL_payments_starGiftOnchainOfferTx.message != null) {
                                we5 p = g98.p(context3, h8cVar3, d61Var, i3, tL_payments_starGiftOnchainOfferTx);
                                if (p == null) {
                                    g98.g(j3);
                                    return;
                                }
                                TL_stars.TL_payments_starGiftOnchainOfferTxMessage tL_payments_starGiftOnchainOfferTxMessage = tL_payments_starGiftOnchainOfferTx.gasless_message;
                                if (tL_payments_starGiftOnchainOfferTxMessage != null) {
                                    try {
                                        we5 b = we5.b(tL_payments_starGiftOnchainOfferTxMessage);
                                        List list = b.g;
                                        if (list == null) {
                                            list = Collections.singletonList(b);
                                        }
                                        Iterator it = list.iterator();
                                        while (true) {
                                            if (!it.hasNext()) {
                                                break;
                                            } else if (((we5) it.next()).e != 3) {
                                                b = null;
                                                break;
                                            }
                                        }
                                        p.f = b;
                                    } catch (Exception e) {
                                        tk4.g(e, true);
                                    }
                                }
                                TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer3 = tL_messageActionStarGiftOnchainOffer2;
                                TL_stars.StarGift starGift = tL_messageActionStarGiftOnchainOffer3.gift;
                                if (starGift != null) {
                                    str = z98.j(starGift);
                                } else {
                                    str = "";
                                }
                                x88 x88Var = new x88(context3, i3, tL_messageActionStarGiftOnchainOffer3.gift, h8cVar3);
                                x88Var.c1(cn.W2(xo6.a0(null, null, 2131749427, str, z98.n(tL_messageActionStarGiftOnchainOffer3.amount))), xo6.M0(2131749426, null));
                                String M0 = xo6.M0(2131749393, null);
                                SpannableStringBuilder o = z98.o(tL_messageActionStarGiftOnchainOffer3.amount);
                                r3c r3cVar = x88Var.X1;
                                r3cVar.g(M0, o, null, null);
                                z98.c(x88Var, tL_messageActionStarGiftOnchainOffer3.amount, tL_messageActionStarGiftOnchainOffer3.fee_bps, h8cVar3);
                                TL_stars.StarGift starGift2 = tL_messageActionStarGiftOnchainOffer3.gift;
                                if (starGift2 != null) {
                                    z98.b(x88Var, starGift2);
                                    if (tL_messageActionStarGiftOnchainOffer3.gift.availability_total > 0) {
                                        r3cVar.g(xo6.M0(2131750181, null), xo6.H(',', "Gift2QuantityIssued1", tL_messageActionStarGiftOnchainOffer3.gift.availability_issued).concat(xo6.H(',', "Gift2QuantityIssued2", tL_messageActionStarGiftOnchainOffer3.gift.availability_total)), null, null);
                                    }
                                }
                                TL_wallet.walletOnchainGiftActionOfferAccept walletonchaingiftactionofferaccept = new TL_wallet.walletOnchainGiftActionOfferAccept();
                                walletonchaingiftactionofferaccept.offer_address = tL_messageActionStarGiftOnchainOffer3.offer_address;
                                walletonchaingiftactionofferaccept.price = tL_messageActionStarGiftOnchainOffer3.amount;
                                TL_stars.StarGift starGift3 = tL_messageActionStarGiftOnchainOffer3.gift;
                                p.h = walletonchaingiftactionofferaccept;
                                p.i = starGift3;
                                long j4 = tL_messageActionStarGiftOnchainOffer3.offer_id;
                                boolean[] zArr = new boolean[1];
                                g98.j(j4, Long.MAX_VALUE);
                                x88Var.setOnDismissListener(new a98(zArr, j4, (byte) 1));
                                x88Var.u2.setVisibility(0);
                                String M02 = xo6.M0(2131749463, null);
                                h21 h21Var = new h21(context3, i3, i12, tL_messageActionStarGiftOnchainOffer3, h8cVar3, x88Var);
                                f81 f81Var = x88Var.a2;
                                f81Var.i(M02, false, true);
                                f81Var.setOnClickListener(new r46(x88Var, h21Var, (byte) 16));
                                hz6 hz6Var = new hz6((byte) 8);
                                x88Var.l2 = tL_messageActionStarGiftOnchainOffer3.expires_at - 10;
                                x88Var.m2 = hz6Var;
                                x88Var.X0();
                                x88Var.Z0(xo6.M0(2131749430, null));
                                x88Var.o2 = 2131749473;
                                x88Var.a1(p);
                                String str2 = str;
                                x88Var.Y0(new ll7(zArr, j4, i3, str2, (byte) 15), new mw0(str2, j4, i3, tL_messageActionStarGiftOnchainOffer3), new y88(context3, i3, h8cVar3, x88Var, (byte) 0));
                                x88Var.show();
                                return;
                            }
                            g98.g(j3);
                            if (tL_error != null && "STARGIFT_ONCHAIN_SALE_ACTIVE".equals(tL_error.text)) {
                                z98.u(context3, h8cVar3, xo6.M0(2131749411, null), null);
                            } else {
                                z98.w(context3, i3, h8cVar3, d61Var, tL_error, null);
                            }
                        }
                    });
                }
            }
        }
        ic2Var.invalidate();
    }

    @Override
    public final boolean J(float f, float f2, MotionEvent motionEvent) {
        int i;
        ht0 ht0Var;
        e eVar;
        TLRPC.Message message;
        int i2;
        e eVar2;
        TLRPC.Message message2;
        int i3;
        int f3;
        long j;
        long j2;
        int i4;
        e eVar3;
        TLObject N0;
        boolean z;
        String a0;
        h8c h8cVar;
        int i5;
        SpannableStringBuilder W2;
        boolean z2;
        int i6;
        e eVar4;
        ArrayList arrayList = this.l0;
        if (!arrayList.isEmpty()) {
            float f4 = 4.0f;
            float M = cn.M(4.0f) + this.p;
            float M2 = (this.n - cn.M(4.0f)) / 2.0f;
            int action = motionEvent.getAction();
            h8c h8cVar2 = this.d;
            int i7 = -1;
            ic2 ic2Var = this.a;
            if (action == 0) {
                this.n0 = -1;
                int i8 = 0;
                while (i8 < arrayList.size()) {
                    vr0 vr0Var = (vr0) arrayList.get(i8);
                    float M3 = (cn.M(f4) + M2) * i8;
                    RectF rectF = cn.P;
                    rectF.set(M3, M, M3 + M2, vr0Var.f + M);
                    if (rectF.contains(f, f2)) {
                        this.n0 = i8;
                        ic2Var.V();
                        if (vr0Var.s == null) {
                            l4a W = l8c.W(l8c.u0(l8c.Yc, h8cVar2), 6, 6);
                            vr0Var.s = W;
                            W.setCallback(ic2Var);
                        }
                        vr0Var.s.setHotspot(f, f2);
                        vr0Var.s.setState(this.o0);
                        vr0Var.c(!vr0Var.m);
                        return true;
                    }
                    i8++;
                    f4 = 4.0f;
                }
                return false;
            } else if (motionEvent.getAction() == 1) {
                if (this.n0 != -1) {
                    ic2Var.playSoundEffect(0);
                    vr0 vr0Var2 = (vr0) arrayList.get(this.n0);
                    l4a l4aVar = vr0Var2.s;
                    if (l4aVar != null) {
                        l4aVar.setState(StateSet.NOTHING);
                    }
                    vr0Var2.c(false);
                    if (ic2Var.getDelegate() != null && !vr0Var2.m && (ht0Var = vr0Var2.j) != null) {
                        final fi7 fi7Var = this.i;
                        if (fi7Var != null) {
                            co1 delegate = ic2Var.getDelegate();
                            byte b = ht0Var.a;
                            if (b == 5) {
                                if (delegate != null) {
                                    eVar4 = delegate.x();
                                } else {
                                    eVar4 = null;
                                }
                                if (eVar4 != null) {
                                    el.s0(eVar4, xo6.M0(2131749552, null), cn.W2(xo6.a0(null, null, 2131749553, km3.s(fi7.E0(fi7Var.k)))), xo6.M0(2131749554, null), true, new vn7(this, fi7Var, eVar4, (byte) 26));
                                }
                            } else if (b == 6) {
                                TLRPC.Message message3 = fi7Var.k;
                                if (message3 != null) {
                                    TLRPC.MessageAction messageAction = message3.action;
                                    if (messageAction instanceof TLRPC.TL_messageActionStarGiftPurchaseOffer) {
                                        TLRPC.TL_messageActionStarGiftPurchaseOffer tL_messageActionStarGiftPurchaseOffer = (TLRPC.TL_messageActionStarGiftPurchaseOffer) messageAction;
                                        e R = LaunchActivity.R();
                                        Context context = ic2Var.getContext();
                                        long E0 = fi7.E0(fi7Var.k);
                                        int i1 = fi7Var.i1();
                                        int[] iArr = u75.F1;
                                        jl n = jl.n(tL_messageActionStarGiftPurchaseOffer.price);
                                        kl klVar = n.a;
                                        int i9 = this.c;
                                        kl klVar2 = kl.a;
                                        if (klVar == klVar2) {
                                            f3 = pq7.v1(i9).r4.m.f();
                                        } else {
                                            f3 = pq7.v1(i9).r4.n.f();
                                        }
                                        jl j3 = jl.j((n.b * f3) / 1000, klVar);
                                        TL_stars.StarGift starGift = tL_messageActionStarGiftPurchaseOffer.gift;
                                        StringBuilder sb = new StringBuilder();
                                        sb.append(starGift.title);
                                        sb.append(" #");
                                        String k = yz6.k(starGift.num, ',', sb);
                                        if (E0 >= 0) {
                                            j = 0;
                                            N0 = pq7.v1(i9).a2(Long.valueOf(E0));
                                            j2 = E0;
                                            i4 = i1;
                                            eVar3 = R;
                                        } else {
                                            j = 0;
                                            j2 = E0;
                                            i4 = i1;
                                            eVar3 = R;
                                            N0 = pq7.v1(i9).N0(Long.valueOf(-j2));
                                        }
                                        TLObject tLObject = N0;
                                        String d = n.d();
                                        String d2 = j3.d();
                                        if (klVar == kl.b) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        LinearLayout j4 = dg9.j(context, 1);
                                        boolean z3 = z;
                                        j4.addView(new ndb(context, starGift, tLObject), mgf.t(-1, -2, 48, 0, -4, 0, 0));
                                        TextView textView = new TextView(context);
                                        n9c.X(textView, l8c.d5, h8cVar2);
                                        textView.setTextSize(1, 16.0f);
                                        if (klVar == klVar2) {
                                            a0 = xo6.a0(null, null, 2131749530, d, km3.s(j2), k, d2);
                                        } else {
                                            a0 = xo6.a0(null, null, 2131749529, d, km3.s(j2), k, d2);
                                        }
                                        textView.setText(cn.W2(a0));
                                        j4.addView(textView, mgf.t(-1, -2, 48, 24, 4, 24, 4));
                                        FrameLayout frameLayout = new FrameLayout(context);
                                        frameLayout.setClipChildren(false);
                                        frameLayout.setClipToPadding(false);
                                        r3c r3cVar = new r3c(context, h8cVar2);
                                        frameLayout.addView(r3cVar, mgf.e(-1, -1, 119));
                                        meb.W0(r3cVar, ygb.i(starGift.attributes, TL_stars.starGiftAttributeModel.class));
                                        meb.W0(r3cVar, ygb.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class));
                                        meb.W0(r3cVar, ygb.i(starGift.attributes, TL_stars.starGiftAttributePattern.class));
                                        j4.addView(frameLayout, mgf.t(-1, -2, 48, 23, 16, 23, 4));
                                        jl k2 = jl.k(starGift.value_usd_amount / Math.pow(10.0d, yk0.h().g("USD")), klVar);
                                        if (k2.c() > 0.0d && starGift.value_usd_amount > j) {
                                            h8cVar = h8cVar2;
                                            if (k2.b >= j3.b) {
                                                int round = (int) Math.round((1.0d - (j3.c() / k2.c())) * 100.0d);
                                                W2 = cn.W2(xo6.a0(null, null, 2131749579, ds1.o(round, "%"), starGift.title));
                                                if (round > 10) {
                                                    z2 = true;
                                                } else {
                                                    z2 = false;
                                                }
                                                i5 = 1;
                                            } else {
                                                i5 = 1;
                                                W2 = cn.W2(xo6.a0(null, null, 2131749582, ds1.o((int) Math.round(((j3.c() / k2.c()) - 1.0d) * 100.0d), "%"), starGift.title));
                                                z2 = false;
                                            }
                                            TextView textView2 = new TextView(context);
                                            textView2.setTextSize(i5, 13.0f);
                                            textView2.setGravity(17);
                                            textView2.setText(W2);
                                            if (z2) {
                                                i6 = l8c.j7;
                                            } else {
                                                i6 = l8c.s6;
                                            }
                                            n9c.X(textView2, i6, h8cVar);
                                            j4.addView(textView2, mgf.t(-1, -2, 49, 40, 12, 40, 9));
                                        } else {
                                            h8cVar = h8cVar2;
                                        }
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar, context);
                                        alertDialog$Builder.n(j4);
                                        alertDialog$Builder.j(djb.d1(xo6.a0(null, null, 2131749547, d2), z3), new sy3(i4, i9, eVar3));
                                        alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                                        alertDialog$Builder.a.show();
                                    }
                                }
                            } else {
                                int i10 = 2131744927;
                                if (b == 7) {
                                    if (delegate != null) {
                                        eVar2 = delegate.x();
                                    } else {
                                        eVar2 = null;
                                    }
                                    if (eVar2 != null && (message2 = fi7Var.k) != null) {
                                        TLRPC.MessageAction messageAction2 = message2.action;
                                        if (messageAction2 instanceof TLRPC.TL_messageActionNoForwardsRequest) {
                                            final TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest = (TLRPC.TL_messageActionNoForwardsRequest) messageAction2;
                                            if (tL_messageActionNoForwardsRequest.prev_value) {
                                                i10 = 2131744938;
                                            }
                                            String M0 = xo6.M0(i10, null);
                                            if (tL_messageActionNoForwardsRequest.prev_value) {
                                                i3 = 2131744939;
                                            } else {
                                                i3 = 2131744928;
                                            }
                                            el.s0(eVar2, M0, xo6.M0(i3, null), xo6.M0(2131744944, null), false, new Runnable(this) {
                                                public final g78 b;

                                                {
                                                    this.b = this;
                                                }

                                                @Override
                                                public final void run() {
                                                    byte b2 = r4;
                                                    TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest2 = tL_messageActionNoForwardsRequest;
                                                    fi7 fi7Var2 = fi7Var;
                                                    g78 g78Var = this.b;
                                                    switch (b2) {
                                                        case 0:
                                                            pq7.v1(g78Var.c).w5(fi7.E0(fi7Var2.k), fi7Var2.i1(), tL_messageActionNoForwardsRequest2.prev_value, null);
                                                            return;
                                                        default:
                                                            pq7.v1(g78Var.c).w5(fi7.E0(fi7Var2.k), fi7Var2.i1(), tL_messageActionNoForwardsRequest2.new_value, null);
                                                            return;
                                                    }
                                                }
                                            });
                                        }
                                    }
                                } else if (b == 8) {
                                    if (delegate != null) {
                                        eVar = delegate.x();
                                    } else {
                                        eVar = null;
                                    }
                                    if (eVar != null && (message = fi7Var.k) != null) {
                                        TLRPC.MessageAction messageAction3 = message.action;
                                        if (messageAction3 instanceof TLRPC.TL_messageActionNoForwardsRequest) {
                                            final TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest2 = (TLRPC.TL_messageActionNoForwardsRequest) messageAction3;
                                            if (tL_messageActionNoForwardsRequest2.new_value) {
                                                i10 = 2131744938;
                                            }
                                            String M02 = xo6.M0(i10, null);
                                            if (tL_messageActionNoForwardsRequest2.new_value) {
                                                i2 = 2131744937;
                                            } else {
                                                i2 = 2131744926;
                                            }
                                            el.s0(eVar, M02, xo6.M0(i2, null), xo6.M0(2131744944, null), false, new Runnable(this) {
                                                public final g78 b;

                                                {
                                                    this.b = this;
                                                }

                                                @Override
                                                public final void run() {
                                                    byte b2 = r4;
                                                    TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest22 = tL_messageActionNoForwardsRequest2;
                                                    fi7 fi7Var2 = fi7Var;
                                                    g78 g78Var = this.b;
                                                    switch (b2) {
                                                        case 0:
                                                            pq7.v1(g78Var.c).w5(fi7.E0(fi7Var2.k), fi7Var2.i1(), tL_messageActionNoForwardsRequest22.prev_value, null);
                                                            return;
                                                        default:
                                                            pq7.v1(g78Var.c).w5(fi7.E0(fi7Var2.k), fi7Var2.i1(), tL_messageActionNoForwardsRequest22.new_value, null);
                                                            return;
                                                    }
                                                }
                                            });
                                        }
                                    }
                                }
                            }
                        }
                        i7 = -1;
                    }
                    this.n0 = i7;
                    ic2Var.V();
                    return false;
                }
                return false;
            } else if (motionEvent.getAction() == 3 && (i = this.n0) != -1) {
                vr0 vr0Var3 = (vr0) arrayList.get(i);
                l4a l4aVar2 = vr0Var3.s;
                if (l4aVar2 != null) {
                    l4aVar2.setState(StateSet.NOTHING);
                }
                vr0Var3.c(false);
                this.n0 = -1;
                ic2Var.V();
                return false;
            } else {
                return false;
            }
        }
        return false;
    }

    @Override
    public final void K(fi7 fi7Var, co1 co1Var) {
        TLRPC.Message message;
        TL_stars.StarGift starGift;
        int i = fi7Var.D;
        ic2 ic2Var = this.a;
        if (i == 33) {
            fi7 fi7Var2 = this.i;
            if (fi7Var2 != null && (message = fi7Var2.k) != null) {
                TLRPC.MessageAction messageAction = message.action;
                if (messageAction instanceof TLRPC.TL_messageActionStarGiftOnchainOffer) {
                    starGift = ((TLRPC.TL_messageActionStarGiftOnchainOffer) messageAction).gift;
                } else if (messageAction instanceof TLRPC.TL_messageActionStarGiftPurchaseOffer) {
                    starGift = ((TLRPC.TL_messageActionStarGiftPurchaseOffer) messageAction).gift;
                } else {
                    return;
                }
                if ((starGift instanceof TL_stars.TL_starGiftUnique) && !TextUtils.isEmpty(starGift.slug)) {
                    ic2Var.playSoundEffect(0);
                    meb mebVar = new meb(ic2Var.getContext(), this.c, 0L, this.d, null);
                    mebVar.m2(starGift.slug, (TL_stars.TL_starGiftUnique) starGift, null);
                    mebVar.show();
                }
            }
        } else if (co1Var != null) {
            co1Var.r(ic2Var);
            ic2Var.playSoundEffect(0);
        }
    }

    @Override
    public final void P(defpackage.fi7 r20, boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g78.P(fi7, boolean):void");
    }

    @Override
    public final void T(fi7 fi7Var) {
        if (fi7Var.D == 33) {
            this.n = Math.min(this.n, cn.M(220.0f));
            this.o = cn.M(78.0f);
        }
    }

    public final boolean W() {
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.g0;
        if (tL_messageActionStarGiftOnchainOffer != null && this.h0) {
            long j = tL_messageActionStarGiftOnchainOffer.offer_id;
            Long l = (Long) g98.a.get(Long.valueOf(j));
            if (l == null || l.longValue() <= SystemClock.elapsedRealtime() || !g98.b.contains(Long.valueOf(j))) {
                int i = this.c;
                if (g98.k(i, j) || g98.m(i, j)) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final CharSequence X(SpannableStringBuilder spannableStringBuilder, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer) {
        HashMap hashMap = g98.a;
        CharSequence charSequence = null;
        if (tL_messageActionStarGiftOnchainOffer.settled && !tL_messageActionStarGiftOnchainOffer.accepted) {
            charSequence = xo6.M0(2131749417, null);
        } else if (!tL_messageActionStarGiftOnchainOffer.accepted && !tL_messageActionStarGiftOnchainOffer.declined) {
            if (tL_messageActionStarGiftOnchainOffer.cancelled) {
                charSequence = xo6.M0(2131749416, null);
            } else if (tL_messageActionStarGiftOnchainOffer.cancelling) {
                charSequence = xo6.M0(2131749421, null);
            } else {
                int max = Math.max(0, tL_messageActionStarGiftOnchainOffer.expires_at - ConnectionsManager.getInstance(this.c).getCurrentTime());
                charSequence = tL_messageActionStarGiftOnchainOffer.expired ? xo6.M0(2131749419, null) : max == 0 ? xo6.M0(2131749418, null) : cn.W2(xo6.a0(null, null, 2131749455, String.format(Locale.US, "%02d:%02d:%02d", Integer.valueOf(max / 3600), Integer.valueOf((max / 60) % 60), Integer.valueOf(max % 60))));
            }
        }
        if (charSequence == null) {
            return spannableStringBuilder;
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
        spannableStringBuilder2.append((CharSequence) "\n\n");
        spannableStringBuilder2.append(charSequence);
        return spannableStringBuilder2;
    }

    @Override
    public final int j() {
        int i;
        int j = super.j();
        if (this.m0 != null) {
            i = cn.M(44.0f);
        } else {
            i = 0;
        }
        return j + i;
    }

    @Override
    public final void k(Canvas canvas, RectF rectF, Paint paint, Paint paint2) {
        if (this.m0 == null) {
            super.k(canvas, rectF, paint, paint2);
            return;
        }
        float[] fArr = this.s0;
        Arrays.fill(fArr, cn.M(16.0f));
        float M = cn.M(6.0f);
        fArr[7] = M;
        fArr[6] = M;
        fArr[5] = M;
        fArr[4] = M;
        this.r0.rewind();
        this.r0.addRoundRect(rectF, fArr, Path.Direction.CW);
        canvas.drawPath(this.r0, paint);
    }

    @Override
    public final void l(CharSequence charSequence) {
        CharSequence W2;
        CharSequence W22;
        int i;
        String G;
        int i2;
        boolean z;
        fi7 fi7Var = this.i;
        TLRPC.MessageAction messageAction = fi7Var.k.action;
        boolean z2 = messageAction instanceof TLRPC.TL_messageActionStarGiftOnchainOffer;
        int i3 = this.c;
        String str = null;
        if (z2) {
            TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) messageAction;
            HashMap hashMap = g98.a;
            this.i0 = Math.max(0, tL_messageActionStarGiftOnchainOffer.expires_at - ConnectionsManager.getInstance(i3).getCurrentTime());
            boolean W = W();
            this.j0 = W;
            if (this.h0) {
                if (W) {
                    str = xo6.M0(2131748415, null);
                } else {
                    if (tL_messageActionStarGiftOnchainOffer.buyer) {
                        i2 = 2131749410;
                    } else {
                        i2 = 2131749436;
                    }
                    str = xo6.M0(i2, null);
                }
            }
            CharSequence charSequence2 = str;
            CharSequence X = X(g98.d(tL_messageActionStarGiftOnchainOffer), tL_messageActionStarGiftOnchainOffer);
            int i4 = this.n;
            if (this.h0 && !tL_messageActionStarGiftOnchainOffer.buyer) {
                z = true;
            } else {
                z = false;
            }
            n(null, null, X, false, charSequence2, 11, null, i4, z);
            return;
        }
        int i5 = fi7Var.D;
        if (i5 == 33) {
            TLRPC.TL_messageActionStarGiftPurchaseOffer tL_messageActionStarGiftPurchaseOffer = (TLRPC.TL_messageActionStarGiftPurchaseOffer) messageAction;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "\n\n");
            if (tL_messageActionStarGiftPurchaseOffer.accepted) {
                spannableStringBuilder.append((CharSequence) cn.W2(xo6.M0(2131749540, null)));
            } else if (tL_messageActionStarGiftPurchaseOffer.declined) {
                spannableStringBuilder.append((CharSequence) cn.W2(xo6.M0(2131749537, null)));
            } else {
                int max = Math.max(0, tL_messageActionStarGiftPurchaseOffer.expires_at - ConnectionsManager.getInstance(i3).getCurrentTime());
                if (max == 0) {
                    spannableStringBuilder.append((CharSequence) cn.W2(xo6.M0(2131749539, null)));
                } else {
                    int i6 = max / 60;
                    if (max / 3600 > 0) {
                        G = xo6.G(i, "ShortHoursAgo", new Object[0]) + " " + xo6.G(i6 % 60, "ShortMinutesAgo", new Object[0]);
                    } else {
                        G = xo6.G(i6, "ShortMinutesAgo", new Object[0]);
                    }
                    if (G.endsWith(".")) {
                        G = ax2.n(1, 0, G);
                    }
                    yz6.t(null, null, 2131749538, new Object[]{G}, spannableStringBuilder);
                }
            }
            n(null, null, spannableStringBuilder, false, null, 11, null, this.n, false);
        } else if (i5 == 34) {
            n(null, null, charSequence, false, null, 11, null, this.n, false);
        } else if (i5 == 35) {
            TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest = (TLRPC.TL_messageActionNoForwardsRequest) messageAction;
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            String t = km3.t(pq7.v1(i3).a2(Long.valueOf(fi7.E0(fi7Var.k))));
            if (tL_messageActionNoForwardsRequest.new_value) {
                if (fi7Var.Z3()) {
                    W22 = xo6.M0(2131744933, null);
                } else {
                    W22 = cn.W2(xo6.a0(null, null, 2131744936, t));
                }
                spannableStringBuilder2.append(W22);
            } else {
                if (fi7Var.Z3()) {
                    W2 = xo6.M0(2131744922, null);
                } else {
                    W2 = cn.W2(xo6.a0(null, null, 2131744925, t));
                }
                spannableStringBuilder2.append(W2);
            }
            if (tL_messageActionNoForwardsRequest.new_value) {
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(xo6.M0(2131744943, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(xo6.M0(2131744942, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(xo6.M0(2131744941, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(xo6.M0(2131744940, null)));
            } else {
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(xo6.M0(2131744932, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(xo6.M0(2131744931, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(xo6.M0(2131744930, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(xo6.M0(2131744929, null)));
            }
            n(null, null, spannableStringBuilder2, false, null, 11, null, this.n, false);
        }
    }

    @Override
    public final void o(Canvas canvas) {
        float f;
        int i;
        int i2;
        float f2;
        float f3;
        int i3;
        ArrayList arrayList = this.l0;
        if (!arrayList.isEmpty()) {
            float f4 = this.k;
            float f5 = this.l;
            ic2 ic2Var = this.a;
            ic2Var.d0(f4, f5);
            float f6 = 4.0f;
            float M = cn.M(4.0f) + this.p;
            float f7 = 2.0f;
            float M2 = (this.n - cn.M(4.0f)) / 2.0f;
            int i4 = 0;
            while (i4 < arrayList.size()) {
                vr0 vr0Var = (vr0) arrayList.get(i4);
                float b = vr0Var.b();
                float M3 = (cn.M(f6) + M2) * i4;
                float f8 = M3 + M2;
                RectF rectF = this.t0;
                rectF.set(M3, M, f8, vr0Var.f + M);
                canvas.save();
                if (b != 1.0f) {
                    f = f6;
                    canvas.scale(b, b, rectF.centerX(), rectF.centerY());
                } else {
                    f = f6;
                }
                float[] fArr = this.p0;
                Arrays.fill(fArr, cn.M(Math.min(6.75f, yxa.U0)));
                if ((vr0Var.g & 9) == 9) {
                    float M4 = cn.M(yxa.U0);
                    fArr[7] = M4;
                    fArr[6] = M4;
                }
                if ((vr0Var.g & 10) == 10) {
                    float M5 = cn.M(yxa.U0);
                    fArr[5] = M5;
                    fArr[4] = M5;
                }
                this.q0.rewind();
                this.q0.addRoundRect(rectF, fArr, Path.Direction.CW);
                canvas.drawPath(this.q0, ic2Var.O(1.0f, 1));
                canvas.save();
                canvas.clipPath(this.q0);
                l4a l4aVar = vr0Var.s;
                if (l4aVar != null) {
                    int i5 = (int) M;
                    l4aVar.setBounds((int) M3, i5, (int) f8, vr0Var.f + i5);
                    vr0Var.s.setAlpha(255);
                    vr0Var.s.draw(canvas);
                }
                canvas.restore();
                canvas.save();
                if (vr0Var.t != null) {
                    i = cn.M(26.0f);
                } else {
                    i = 0;
                }
                float j = vr0Var.h.j();
                if (vr0Var.t != null) {
                    i2 = cn.M(f);
                } else {
                    i2 = 0;
                }
                float f9 = i;
                float x = ds1.x(M2 - (j + i2), f9, f7, M3);
                Drawable drawable = vr0Var.t;
                if (drawable != null) {
                    int i6 = (int) x;
                    f2 = f7;
                    drawable.setBounds(i6, (int) (((vr0Var.f - cn.M(24.0f)) / f7) + M), cn.M(24.0f) + i6, cn.M(24.0f) + ((int) (((vr0Var.f - cn.M(24.0f)) / f2) + M)));
                    Drawable drawable2 = vr0Var.t;
                    if (vr0Var.m) {
                        i3 = 128;
                    } else {
                        i3 = 255;
                    }
                    drawable2.setAlpha(i3);
                    vr0Var.t.draw(canvas);
                    x += f9;
                } else {
                    f2 = f7;
                }
                vr0Var.h.p = Math.max(1, (((int) M2) - cn.M(15.0f)) - i);
                z4c z4cVar = vr0Var.h;
                float M6 = (cn.M(40.0f) / f2) + M;
                if (vr0Var.m) {
                    f3 = 0.5f;
                } else {
                    f3 = 1.0f;
                }
                z4cVar.f(canvas, x, M6, f3);
                canvas.restore();
                canvas.restore();
                i4++;
                f6 = f;
                f7 = f2;
            }
        }
    }

    @Override
    public final void r(Canvas canvas, fi7 fi7Var) {
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.g0;
        if (tL_messageActionStarGiftOnchainOffer != null && this.k0 != null && (tL_messageActionStarGiftOnchainOffer.gift instanceof TL_stars.TL_starGiftUnique)) {
            float M = this.u + this.w + cn.M(10.0f) + cn.M(1.9805f);
            float M2 = (this.v - cn.M(10.0f)) - cn.M(1.7f);
            int M3 = (int) ((M + cn.M(48.0f)) - cn.M(40.800003f));
            int i = (int) M2;
            this.k0.setBounds(M3 - cn.M(39.0f), i, M3, cn.M(42.6f) + i);
            this.k0.draw(canvas);
        }
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer2 = this.g0;
        ic2 ic2Var = this.a;
        if (tL_messageActionStarGiftOnchainOffer2 != null && this.h0 && this.i != null) {
            boolean W = W();
            boolean z = this.j0;
            if (W != z) {
                this.j0 = !z;
                ic2Var.post(new d28(this, this.i, (byte) 11));
            }
        }
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer3 = this.g0;
        if (tL_messageActionStarGiftOnchainOffer3 != null && this.h0 && this.i != null && this.H != null) {
            HashMap hashMap = g98.a;
            int i2 = tL_messageActionStarGiftOnchainOffer3.expires_at;
            int i3 = this.c;
            int max = Math.max(0, i2 - ConnectionsManager.getInstance(i3).getCurrentTime());
            int i4 = this.i0;
            if (max <= 0) {
                if (i4 != 0) {
                    this.i0 = 0;
                    this.h0 = g98.i(i3, this.g0);
                    ic2Var.post(new d28(this, this.i, (byte) 11));
                    return;
                }
                return;
            }
            if (max != i4) {
                this.i0 = max;
                this.H.a(this.H.c, this.g, X(g98.d(this.g0), this.g0));
            }
            ic2Var.postInvalidateDelayed(1016 - (System.currentTimeMillis() % 1000));
        }
    }

    @Override
    public final int t(fi7 fi7Var) {
        if (fi7Var.D == 33) {
            return cn.M(78.0f);
        }
        return 0;
    }

    @Override
    public final float w(fi7 fi7Var) {
        if (fi7Var.D == 35) {
            return 1.2f;
        }
        return 1.0f;
    }

    @Override
    public final float y() {
        if (this.g0 != null) {
            return this.a.Q("paintChatActionText").getTextSize();
        }
        fi7 fi7Var = this.i;
        if (fi7Var != null && fi7Var.D == 35) {
            return cn.M(14.3f);
        }
        return super.y();
    }
}
