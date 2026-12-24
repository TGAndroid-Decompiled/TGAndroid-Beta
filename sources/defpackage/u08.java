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
public final class u08 extends e61 {
    public TLRPC.TL_messageActionStarGiftOnchainOffer g0;
    public boolean h0;
    public int i0;
    public boolean j0;
    public x35 k0;
    public final ArrayList l0;
    public qd m0;
    public int n0;
    public final int[] o0;
    public final float[] p0;
    private final Path q0;
    private final Path r0;
    public final float[] s0;
    public final RectF t0;

    public u08(cf2 cf2Var, int i, k0c k0cVar) {
        super(cf2Var, i, k0cVar);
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
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(bm.J2(str, false, bm.M(6.0f), -bm.M(1.3f), 0.8f, 2131231203));
        spannableStringBuilder.insert(0, (CharSequence) "*");
        spannableStringBuilder.setSpan(new gi3(bm.M(18.0f)), 0, 1, 33);
        if (Build.VERSION.SDK_INT >= 29) {
            bw1.p();
            spannableStringBuilder.setSpan(bw1.g(bm.M(12.0f)), 0, spannableStringBuilder.length(), 33);
        }
        spannableStringBuilder.setSpan(new AlignmentSpan.Standard(Layout.Alignment.ALIGN_NORMAL), 0, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    @Override
    public final boolean A() {
        fc7 fc7Var = this.i;
        if (fc7Var != null && fc7Var.D == 33) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean B() {
        fc7 fc7Var;
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.g0;
        if ((tL_messageActionStarGiftOnchainOffer == null || tL_messageActionStarGiftOnchainOffer.buyer) && (fc7Var = this.i) != null && fc7Var.D == 33) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean D() {
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.g0;
        if (tL_messageActionStarGiftOnchainOffer != null && this.h0 && t28.l(this.c, tL_messageActionStarGiftOnchainOffer.offer_id)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean E(float f, float f2) {
        fc7 fc7Var = this.i;
        if (fc7Var != null && fc7Var.D == 33 && this.s.contains(f, f2)) {
            if (this.M == null || !this.t.contains(f, f2)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean F(fc7 fc7Var) {
        return true;
    }

    @Override
    public final void I(fc7 fc7Var, fm1 fm1Var) {
        e T;
        if (this.g0 == null) {
            return;
        }
        da2 da2Var = this.a;
        da2Var.playSoundEffect(0);
        if (fm1Var != null) {
            T = fm1Var.q();
        } else {
            T = LaunchActivity.T();
        }
        if (T != null) {
            final j41 b0 = j41.b0(T);
            if (this.g0.buyer) {
                final Context context = da2Var.getContext();
                int i1 = fc7Var.i1();
                final TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.g0;
                HashMap hashMap = t28.a;
                final long j = tL_messageActionStarGiftOnchainOffer.offer_id;
                if (t28.b(j)) {
                    TLMethod_payments_cancelStarGiftOnchainOffer tLMethod_payments_cancelStarGiftOnchainOffer = new TLMethod_payments_cancelStarGiftOnchainOffer();
                    tLMethod_payments_cancelStarGiftOnchainOffer.offer_msg_id = i1;
                    final int i = this.c;
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
                    tc tcVar = new tc((byte) 0);
                    final k0c k0cVar = this.d;
                    connectionsManager.sendRequestTyped(tLMethod_payments_cancelStarGiftOnchainOffer, tcVar, new vpc() {
                        @Override
                        public final void a(Object obj, Object obj2) {
                            TL_stars.TL_payments_starGiftOnchainOfferTx tL_payments_starGiftOnchainOfferTx = (TL_stars.TL_payments_starGiftOnchainOfferTx) obj;
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                            long j2 = j;
                            Context context2 = context;
                            int i2 = i;
                            k0c k0cVar2 = k0cVar;
                            j41 j41Var = b0;
                            if (tL_payments_starGiftOnchainOfferTx != null && tL_payments_starGiftOnchainOfferTx.message != null) {
                                h95 p = t28.p(context2, k0cVar2, j41Var, i2, tL_payments_starGiftOnchainOfferTx);
                                if (p == null) {
                                    t28.g(j2);
                                    return;
                                }
                                d08 d08Var = new d08(context2, i2, tL_messageActionStarGiftOnchainOffer, tL_payments_starGiftOnchainOfferTx, p, k0cVar2, j41Var);
                                int i3 = k28.v2;
                                boolean[] zArr = new boolean[1];
                                ki7 ki7Var = new ki7(zArr, r11, d08Var, (byte) 27);
                                bm.h3(ki7Var, 5000L);
                                Runnable[] runnableArr = {c.F(i2).m(p, new p(zArr, ki7Var, d08Var, (byte) 24))};
                                return;
                            }
                            t28.g(j2);
                            l38.w(context2, i2, k0cVar2, j41Var, tL_error, null);
                        }
                    });
                }
            } else {
                final Context context2 = da2Var.getContext();
                final int i12 = fc7Var.i1();
                final TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer2 = this.g0;
                HashMap hashMap2 = t28.a;
                final long j2 = tL_messageActionStarGiftOnchainOffer2.offer_id;
                final int i2 = this.c;
                if (t28.k(i2, j2)) {
                    t28.r(b0);
                } else if (t28.b(j2)) {
                    TLMethod_payments_acceptStarGiftOnchainOffer tLMethod_payments_acceptStarGiftOnchainOffer = new TLMethod_payments_acceptStarGiftOnchainOffer();
                    tLMethod_payments_acceptStarGiftOnchainOffer.offer_msg_id = i12;
                    ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(i2);
                    tc tcVar2 = new tc((byte) 0);
                    final k0c k0cVar2 = this.d;
                    connectionsManager2.sendRequestTyped(tLMethod_payments_acceptStarGiftOnchainOffer, tcVar2, new vpc() {
                        @Override
                        public final void a(Object obj, Object obj2) {
                            String str;
                            TL_stars.TL_payments_starGiftOnchainOfferTx tL_payments_starGiftOnchainOfferTx = (TL_stars.TL_payments_starGiftOnchainOfferTx) obj;
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                            long j3 = j2;
                            Context context3 = context2;
                            k0c k0cVar3 = k0cVar2;
                            int i3 = i2;
                            j41 j41Var = b0;
                            if (tL_payments_starGiftOnchainOfferTx != null && tL_payments_starGiftOnchainOfferTx.message != null) {
                                h95 p = t28.p(context3, k0cVar3, j41Var, i3, tL_payments_starGiftOnchainOfferTx);
                                if (p == null) {
                                    t28.g(j3);
                                    return;
                                }
                                TL_stars.TL_payments_starGiftOnchainOfferTxMessage tL_payments_starGiftOnchainOfferTxMessage = tL_payments_starGiftOnchainOfferTx.gasless_message;
                                if (tL_payments_starGiftOnchainOfferTxMessage != null) {
                                    try {
                                        h95 b = h95.b(tL_payments_starGiftOnchainOfferTxMessage);
                                        List list = b.g;
                                        if (list == null) {
                                            list = Collections.singletonList(b);
                                        }
                                        Iterator it = list.iterator();
                                        while (true) {
                                            if (!it.hasNext()) {
                                                break;
                                            } else if (((h95) it.next()).e != 3) {
                                                b = null;
                                                break;
                                            }
                                        }
                                        p.f = b;
                                    } catch (Exception e) {
                                        zf4.g(e, true);
                                    }
                                }
                                TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer3 = tL_messageActionStarGiftOnchainOffer2;
                                TL_stars.StarGift starGift = tL_messageActionStarGiftOnchainOffer3.gift;
                                if (starGift != null) {
                                    str = l38.j(starGift);
                                } else {
                                    str = "";
                                }
                                k28 k28Var = new k28(context3, i3, tL_messageActionStarGiftOnchainOffer3.gift, k0cVar3);
                                k28Var.c1(bm.W2(wi6.a0(null, null, 2131749460, str, l38.n(tL_messageActionStarGiftOnchainOffer3.amount))), wi6.M0(2131749459, null));
                                String M0 = wi6.M0(2131749426, null);
                                SpannableStringBuilder o = l38.o(tL_messageActionStarGiftOnchainOffer3.amount);
                                vvb vvbVar = k28Var.U1;
                                vvbVar.g(M0, o, null, null);
                                l38.c(k28Var, tL_messageActionStarGiftOnchainOffer3.amount, tL_messageActionStarGiftOnchainOffer3.fee_bps, k0cVar3);
                                TL_stars.StarGift starGift2 = tL_messageActionStarGiftOnchainOffer3.gift;
                                if (starGift2 != null) {
                                    l38.b(k28Var, starGift2);
                                    if (tL_messageActionStarGiftOnchainOffer3.gift.availability_total > 0) {
                                        vvbVar.g(wi6.M0(2131750214, null), wi6.H(',', "Gift2QuantityIssued1", tL_messageActionStarGiftOnchainOffer3.gift.availability_issued).concat(wi6.H(',', "Gift2QuantityIssued2", tL_messageActionStarGiftOnchainOffer3.gift.availability_total)), null, null);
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
                                t28.j(j4, Long.MAX_VALUE);
                                k28Var.setOnDismissListener(new n28(zArr, j4, (byte) 1));
                                k28Var.r2.setVisibility(0);
                                String M02 = wi6.M0(2131749496, null);
                                o01 o01Var = new o01(context3, i3, i12, tL_messageActionStarGiftOnchainOffer3, k0cVar3, k28Var);
                                l61 l61Var = k28Var.X1;
                                l61Var.i(M02, false, true);
                                l61Var.setOnClickListener(new sy5(k28Var, o01Var, (byte) 16));
                                ft6 ft6Var = new ft6((byte) 8);
                                k28Var.i2 = tL_messageActionStarGiftOnchainOffer3.expires_at - 10;
                                k28Var.j2 = ft6Var;
                                k28Var.X0();
                                k28Var.Z0(wi6.M0(2131749463, null));
                                k28Var.l2 = 2131749506;
                                k28Var.a1(p);
                                String str2 = str;
                                k28Var.Y0(new kf7(zArr, j4, i3, str2, (byte) 15), new vu0(str2, j4, i3, tL_messageActionStarGiftOnchainOffer3), new l28(context3, i3, k0cVar3, k28Var, (byte) 0));
                                k28Var.show();
                                return;
                            }
                            t28.g(j3);
                            if (tL_error != null && "STARGIFT_ONCHAIN_SALE_ACTIVE".equals(tL_error.text)) {
                                l38.u(context3, k0cVar3, wi6.M0(2131749444, null), null);
                            } else {
                                l38.w(context3, i3, k0cVar3, j41Var, tL_error, null);
                            }
                        }
                    });
                }
            }
        }
        da2Var.invalidate();
    }

    @Override
    public final boolean J(float f, float f2, MotionEvent motionEvent) {
        int i;
        pr0 pr0Var;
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
        TLObject M0;
        boolean z;
        String a0;
        k0c k0cVar;
        int i5;
        SpannableStringBuilder W2;
        boolean z2;
        int i6;
        e eVar4;
        ArrayList arrayList = this.l0;
        if (!arrayList.isEmpty()) {
            float f4 = 4.0f;
            float M = bm.M(4.0f) + this.p;
            float M2 = (this.n - bm.M(4.0f)) / 2.0f;
            int action = motionEvent.getAction();
            k0c k0cVar2 = this.d;
            int i7 = -1;
            da2 da2Var = this.a;
            if (action == 0) {
                this.n0 = -1;
                int i8 = 0;
                while (i8 < arrayList.size()) {
                    dq0 dq0Var = (dq0) arrayList.get(i8);
                    float M3 = (bm.M(f4) + M2) * i8;
                    RectF rectF = bm.P;
                    rectF.set(M3, M, M3 + M2, dq0Var.f + M);
                    if (rectF.contains(f, f2)) {
                        this.n0 = i8;
                        da2Var.X();
                        if (dq0Var.s == null) {
                            tx9 W = p0c.W(p0c.u0(p0c.Yc, k0cVar2), 6, 6);
                            dq0Var.s = W;
                            W.setCallback(da2Var);
                        }
                        dq0Var.s.setHotspot(f, f2);
                        dq0Var.s.setState(this.o0);
                        dq0Var.c(!dq0Var.m);
                        return true;
                    }
                    i8++;
                    f4 = 4.0f;
                }
                return false;
            } else if (motionEvent.getAction() == 1) {
                if (this.n0 != -1) {
                    da2Var.playSoundEffect(0);
                    dq0 dq0Var2 = (dq0) arrayList.get(this.n0);
                    tx9 tx9Var = dq0Var2.s;
                    if (tx9Var != null) {
                        tx9Var.setState(StateSet.NOTHING);
                    }
                    dq0Var2.c(false);
                    if (da2Var.getDelegate() != null && !dq0Var2.m && (pr0Var = dq0Var2.j) != null) {
                        final fc7 fc7Var = this.i;
                        if (fc7Var != null) {
                            fm1 delegate = da2Var.getDelegate();
                            byte b = pr0Var.a;
                            if (b == 5) {
                                if (delegate != null) {
                                    eVar4 = delegate.q();
                                } else {
                                    eVar4 = null;
                                }
                                if (eVar4 != null) {
                                    dk.s0(eVar4, wi6.M0(2131749585, null), bm.W2(wi6.a0(null, null, 2131749586, qi3.s(fc7.E0(fc7Var.k)))), wi6.M0(2131749587, null), true, new ki7(this, fc7Var, eVar4, (byte) 25));
                                }
                            } else if (b == 6) {
                                TLRPC.Message message3 = fc7Var.k;
                                if (message3 != null) {
                                    TLRPC.MessageAction messageAction = message3.action;
                                    if (messageAction instanceof TLRPC.TL_messageActionStarGiftPurchaseOffer) {
                                        TLRPC.TL_messageActionStarGiftPurchaseOffer tL_messageActionStarGiftPurchaseOffer = (TLRPC.TL_messageActionStarGiftPurchaseOffer) messageAction;
                                        e R = LaunchActivity.R();
                                        Context context = da2Var.getContext();
                                        long E0 = fc7.E0(fc7Var.k);
                                        int i1 = fc7Var.i1();
                                        int[] iArr = s25.C1;
                                        ik n = ik.n(tL_messageActionStarGiftPurchaseOffer.price);
                                        jk jkVar = n.a;
                                        int i9 = this.c;
                                        jk jkVar2 = jk.a;
                                        if (jkVar == jkVar2) {
                                            f3 = pk7.u1(i9).n4.m.f();
                                        } else {
                                            f3 = pk7.u1(i9).n4.n.f();
                                        }
                                        ik j3 = ik.j((n.b * f3) / 1000, jkVar);
                                        TL_stars.StarGift starGift = tL_messageActionStarGiftPurchaseOffer.gift;
                                        StringBuilder sb = new StringBuilder();
                                        sb.append(starGift.title);
                                        sb.append(" #");
                                        String m = j47.m(starGift.num, ',', sb);
                                        if (E0 >= 0) {
                                            j = 0;
                                            M0 = pk7.u1(i9).Z1(Long.valueOf(E0));
                                            j2 = E0;
                                            i4 = i1;
                                            eVar3 = R;
                                        } else {
                                            j = 0;
                                            j2 = E0;
                                            i4 = i1;
                                            eVar3 = R;
                                            M0 = pk7.u1(i9).M0(Long.valueOf(-j2));
                                        }
                                        TLObject tLObject = M0;
                                        String d = n.d();
                                        String d2 = j3.d();
                                        if (jkVar == jk.b) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        LinearLayout i10 = nu9.i(context, 1);
                                        boolean z3 = z;
                                        i10.addView(new p5b(context, starGift, tLObject), o6f.t(-1, -2, 48, 0, -4, 0, 0));
                                        TextView textView = new TextView(context);
                                        r1c.X(textView, p0c.d5, k0cVar2);
                                        textView.setTextSize(1, 16.0f);
                                        if (jkVar == jkVar2) {
                                            a0 = wi6.a0(null, null, 2131749563, d, qi3.s(j2), m, d2);
                                        } else {
                                            a0 = wi6.a0(null, null, 2131749562, d, qi3.s(j2), m, d2);
                                        }
                                        textView.setText(bm.W2(a0));
                                        i10.addView(textView, o6f.t(-1, -2, 48, 24, 4, 24, 4));
                                        FrameLayout frameLayout = new FrameLayout(context);
                                        frameLayout.setClipChildren(false);
                                        frameLayout.setClipToPadding(false);
                                        vvb vvbVar = new vvb(context, k0cVar2);
                                        frameLayout.addView(vvbVar, o6f.e(-1, -1, 119));
                                        o6b.W0(vvbVar, a9b.i(starGift.attributes, TL_stars.starGiftAttributeModel.class));
                                        o6b.W0(vvbVar, a9b.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class));
                                        o6b.W0(vvbVar, a9b.i(starGift.attributes, TL_stars.starGiftAttributePattern.class));
                                        i10.addView(frameLayout, o6f.t(-1, -2, 48, 23, 16, 23, 4));
                                        ik k = ik.k(starGift.value_usd_amount / Math.pow(10.0d, mj0.h().g("USD")), jkVar);
                                        if (k.c() > 0.0d && starGift.value_usd_amount > j) {
                                            k0cVar = k0cVar2;
                                            if (k.b >= j3.b) {
                                                int round = (int) Math.round((1.0d - (j3.c() / k.c())) * 100.0d);
                                                W2 = bm.W2(wi6.a0(null, null, 2131749612, xr1.q(round, "%"), starGift.title));
                                                if (round > 10) {
                                                    z2 = true;
                                                } else {
                                                    z2 = false;
                                                }
                                                i5 = 1;
                                            } else {
                                                i5 = 1;
                                                W2 = bm.W2(wi6.a0(null, null, 2131749615, xr1.q((int) Math.round(((j3.c() / k.c()) - 1.0d) * 100.0d), "%"), starGift.title));
                                                z2 = false;
                                            }
                                            TextView textView2 = new TextView(context);
                                            textView2.setTextSize(i5, 13.0f);
                                            textView2.setGravity(17);
                                            textView2.setText(W2);
                                            if (z2) {
                                                i6 = p0c.j7;
                                            } else {
                                                i6 = p0c.s6;
                                            }
                                            r1c.X(textView2, i6, k0cVar);
                                            i10.addView(textView2, o6f.t(-1, -2, 49, 40, 12, 40, 9));
                                        } else {
                                            k0cVar = k0cVar2;
                                        }
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, k0cVar, context);
                                        alertDialog$Builder.n(i10);
                                        alertDialog$Builder.j(fbb.W0(wi6.a0(null, null, 2131749580, d2), z3), new yu3(i4, i9, eVar3));
                                        alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                                        alertDialog$Builder.a.show();
                                    }
                                }
                            } else {
                                int i11 = 2131744958;
                                if (b == 7) {
                                    if (delegate != null) {
                                        eVar2 = delegate.q();
                                    } else {
                                        eVar2 = null;
                                    }
                                    if (eVar2 != null && (message2 = fc7Var.k) != null) {
                                        TLRPC.MessageAction messageAction2 = message2.action;
                                        if (messageAction2 instanceof TLRPC.TL_messageActionNoForwardsRequest) {
                                            final TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest = (TLRPC.TL_messageActionNoForwardsRequest) messageAction2;
                                            if (tL_messageActionNoForwardsRequest.prev_value) {
                                                i11 = 2131744969;
                                            }
                                            String M02 = wi6.M0(i11, null);
                                            if (tL_messageActionNoForwardsRequest.prev_value) {
                                                i3 = 2131744970;
                                            } else {
                                                i3 = 2131744959;
                                            }
                                            dk.s0(eVar2, M02, wi6.M0(i3, null), wi6.M0(2131744975, null), false, new Runnable(this) {
                                                public final u08 b;

                                                {
                                                    this.b = this;
                                                }

                                                @Override
                                                public final void run() {
                                                    byte b2 = r4;
                                                    TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest2 = tL_messageActionNoForwardsRequest;
                                                    fc7 fc7Var2 = fc7Var;
                                                    u08 u08Var = this.b;
                                                    switch (b2) {
                                                        case 0:
                                                            pk7.u1(u08Var.c).u5(fc7.E0(fc7Var2.k), fc7Var2.i1(), tL_messageActionNoForwardsRequest2.prev_value, null);
                                                            return;
                                                        default:
                                                            pk7.u1(u08Var.c).u5(fc7.E0(fc7Var2.k), fc7Var2.i1(), tL_messageActionNoForwardsRequest2.new_value, null);
                                                            return;
                                                    }
                                                }
                                            });
                                        }
                                    }
                                } else if (b == 8) {
                                    if (delegate != null) {
                                        eVar = delegate.q();
                                    } else {
                                        eVar = null;
                                    }
                                    if (eVar != null && (message = fc7Var.k) != null) {
                                        TLRPC.MessageAction messageAction3 = message.action;
                                        if (messageAction3 instanceof TLRPC.TL_messageActionNoForwardsRequest) {
                                            final TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest2 = (TLRPC.TL_messageActionNoForwardsRequest) messageAction3;
                                            if (tL_messageActionNoForwardsRequest2.new_value) {
                                                i11 = 2131744969;
                                            }
                                            String M03 = wi6.M0(i11, null);
                                            if (tL_messageActionNoForwardsRequest2.new_value) {
                                                i2 = 2131744968;
                                            } else {
                                                i2 = 2131744957;
                                            }
                                            dk.s0(eVar, M03, wi6.M0(i2, null), wi6.M0(2131744975, null), false, new Runnable(this) {
                                                public final u08 b;

                                                {
                                                    this.b = this;
                                                }

                                                @Override
                                                public final void run() {
                                                    byte b2 = r4;
                                                    TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest22 = tL_messageActionNoForwardsRequest2;
                                                    fc7 fc7Var2 = fc7Var;
                                                    u08 u08Var = this.b;
                                                    switch (b2) {
                                                        case 0:
                                                            pk7.u1(u08Var.c).u5(fc7.E0(fc7Var2.k), fc7Var2.i1(), tL_messageActionNoForwardsRequest22.prev_value, null);
                                                            return;
                                                        default:
                                                            pk7.u1(u08Var.c).u5(fc7.E0(fc7Var2.k), fc7Var2.i1(), tL_messageActionNoForwardsRequest22.new_value, null);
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
                    da2Var.X();
                    return false;
                }
                return false;
            } else if (motionEvent.getAction() == 3 && (i = this.n0) != -1) {
                dq0 dq0Var3 = (dq0) arrayList.get(i);
                tx9 tx9Var2 = dq0Var3.s;
                if (tx9Var2 != null) {
                    tx9Var2.setState(StateSet.NOTHING);
                }
                dq0Var3.c(false);
                this.n0 = -1;
                da2Var.X();
                return false;
            } else {
                return false;
            }
        }
        return false;
    }

    @Override
    public final void K(fc7 fc7Var, fm1 fm1Var) {
        TLRPC.Message message;
        TL_stars.StarGift starGift;
        int i = fc7Var.D;
        da2 da2Var = this.a;
        if (i == 33) {
            fc7 fc7Var2 = this.i;
            if (fc7Var2 != null && (message = fc7Var2.k) != null) {
                TLRPC.MessageAction messageAction = message.action;
                if (messageAction instanceof TLRPC.TL_messageActionStarGiftOnchainOffer) {
                    starGift = ((TLRPC.TL_messageActionStarGiftOnchainOffer) messageAction).gift;
                } else if (messageAction instanceof TLRPC.TL_messageActionStarGiftPurchaseOffer) {
                    starGift = ((TLRPC.TL_messageActionStarGiftPurchaseOffer) messageAction).gift;
                } else {
                    return;
                }
                if ((starGift instanceof TL_stars.TL_starGiftUnique) && !TextUtils.isEmpty(starGift.slug)) {
                    da2Var.playSoundEffect(0);
                    o6b o6bVar = new o6b(da2Var.getContext(), this.c, 0L, this.d, null);
                    o6bVar.m2(starGift.slug, (TL_stars.TL_starGiftUnique) starGift, null);
                    o6bVar.show();
                }
            }
        } else if (fm1Var != null) {
            fm1Var.n(da2Var);
            da2Var.playSoundEffect(0);
        }
    }

    @Override
    public final void P(defpackage.fc7 r20, boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u08.P(fc7, boolean):void");
    }

    @Override
    public final void T(fc7 fc7Var) {
        if (fc7Var.D == 33) {
            this.n = Math.min(this.n, bm.M(220.0f));
            this.o = bm.M(78.0f);
        }
    }

    public final boolean W() {
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.g0;
        if (tL_messageActionStarGiftOnchainOffer != null && this.h0) {
            long j = tL_messageActionStarGiftOnchainOffer.offer_id;
            Long l = (Long) t28.a.get(Long.valueOf(j));
            if (l == null || l.longValue() <= SystemClock.elapsedRealtime() || !t28.b.contains(Long.valueOf(j))) {
                int i = this.c;
                if (t28.k(i, j) || t28.m(i, j)) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final CharSequence X(SpannableStringBuilder spannableStringBuilder, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer) {
        HashMap hashMap = t28.a;
        CharSequence charSequence = null;
        if (tL_messageActionStarGiftOnchainOffer.settled && !tL_messageActionStarGiftOnchainOffer.accepted) {
            charSequence = wi6.M0(2131749450, null);
        } else if (!tL_messageActionStarGiftOnchainOffer.accepted && !tL_messageActionStarGiftOnchainOffer.declined) {
            if (tL_messageActionStarGiftOnchainOffer.cancelled) {
                charSequence = wi6.M0(2131749449, null);
            } else if (tL_messageActionStarGiftOnchainOffer.cancelling) {
                charSequence = wi6.M0(2131749454, null);
            } else {
                int max = Math.max(0, tL_messageActionStarGiftOnchainOffer.expires_at - ConnectionsManager.getInstance(this.c).getCurrentTime());
                charSequence = tL_messageActionStarGiftOnchainOffer.expired ? wi6.M0(2131749452, null) : max == 0 ? wi6.M0(2131749451, null) : bm.W2(wi6.a0(null, null, 2131749488, String.format(Locale.US, "%02d:%02d:%02d", Integer.valueOf(max / 3600), Integer.valueOf((max / 60) % 60), Integer.valueOf(max % 60))));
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
            i = bm.M(44.0f);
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
        Arrays.fill(fArr, bm.M(16.0f));
        float M = bm.M(6.0f);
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
        fc7 fc7Var = this.i;
        TLRPC.MessageAction messageAction = fc7Var.k.action;
        boolean z2 = messageAction instanceof TLRPC.TL_messageActionStarGiftOnchainOffer;
        int i3 = this.c;
        String str = null;
        if (z2) {
            TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) messageAction;
            HashMap hashMap = t28.a;
            this.i0 = Math.max(0, tL_messageActionStarGiftOnchainOffer.expires_at - ConnectionsManager.getInstance(i3).getCurrentTime());
            boolean W = W();
            this.j0 = W;
            if (this.h0) {
                if (W) {
                    str = wi6.M0(2131748448, null);
                } else {
                    if (tL_messageActionStarGiftOnchainOffer.buyer) {
                        i2 = 2131749443;
                    } else {
                        i2 = 2131749469;
                    }
                    str = wi6.M0(i2, null);
                }
            }
            CharSequence charSequence2 = str;
            CharSequence X = X(t28.d(tL_messageActionStarGiftOnchainOffer), tL_messageActionStarGiftOnchainOffer);
            int i4 = this.n;
            if (this.h0 && !tL_messageActionStarGiftOnchainOffer.buyer) {
                z = true;
            } else {
                z = false;
            }
            n(null, null, X, false, charSequence2, 11, null, i4, z);
            return;
        }
        int i5 = fc7Var.D;
        if (i5 == 33) {
            TLRPC.TL_messageActionStarGiftPurchaseOffer tL_messageActionStarGiftPurchaseOffer = (TLRPC.TL_messageActionStarGiftPurchaseOffer) messageAction;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "\n\n");
            if (tL_messageActionStarGiftPurchaseOffer.accepted) {
                spannableStringBuilder.append((CharSequence) bm.W2(wi6.M0(2131749573, null)));
            } else if (tL_messageActionStarGiftPurchaseOffer.declined) {
                spannableStringBuilder.append((CharSequence) bm.W2(wi6.M0(2131749570, null)));
            } else {
                int max = Math.max(0, tL_messageActionStarGiftPurchaseOffer.expires_at - ConnectionsManager.getInstance(i3).getCurrentTime());
                if (max == 0) {
                    spannableStringBuilder.append((CharSequence) bm.W2(wi6.M0(2131749572, null)));
                } else {
                    int i6 = max / 60;
                    if (max / 3600 > 0) {
                        G = wi6.G(i, "ShortHoursAgo", new Object[0]) + " " + wi6.G(i6 % 60, "ShortMinutesAgo", new Object[0]);
                    } else {
                        G = wi6.G(i6, "ShortMinutesAgo", new Object[0]);
                    }
                    if (G.endsWith(".")) {
                        G = xu2.l(1, 0, G);
                    }
                    j47.s(null, null, 2131749571, new Object[]{G}, spannableStringBuilder);
                }
            }
            n(null, null, spannableStringBuilder, false, null, 11, null, this.n, false);
        } else if (i5 == 34) {
            n(null, null, charSequence, false, null, 11, null, this.n, false);
        } else if (i5 == 35) {
            TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest = (TLRPC.TL_messageActionNoForwardsRequest) messageAction;
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            String t = qi3.t(pk7.u1(i3).Z1(Long.valueOf(fc7.E0(fc7Var.k))));
            if (tL_messageActionNoForwardsRequest.new_value) {
                if (fc7Var.X3()) {
                    W22 = wi6.M0(2131744964, null);
                } else {
                    W22 = bm.W2(wi6.a0(null, null, 2131744967, t));
                }
                spannableStringBuilder2.append(W22);
            } else {
                if (fc7Var.X3()) {
                    W2 = wi6.M0(2131744953, null);
                } else {
                    W2 = bm.W2(wi6.a0(null, null, 2131744956, t));
                }
                spannableStringBuilder2.append(W2);
            }
            if (tL_messageActionNoForwardsRequest.new_value) {
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(wi6.M0(2131744974, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(wi6.M0(2131744973, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(wi6.M0(2131744972, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(wi6.M0(2131744971, null)));
            } else {
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(wi6.M0(2131744963, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(wi6.M0(2131744962, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(wi6.M0(2131744961, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(wi6.M0(2131744960, null)));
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
            da2 da2Var = this.a;
            da2Var.e0(f4, f5);
            float f6 = 4.0f;
            float M = bm.M(4.0f) + this.p;
            float f7 = 2.0f;
            float M2 = (this.n - bm.M(4.0f)) / 2.0f;
            int i4 = 0;
            while (i4 < arrayList.size()) {
                dq0 dq0Var = (dq0) arrayList.get(i4);
                float b = dq0Var.b();
                float M3 = (bm.M(f6) + M2) * i4;
                float f8 = M3 + M2;
                RectF rectF = this.t0;
                rectF.set(M3, M, f8, dq0Var.f + M);
                canvas.save();
                if (b != 1.0f) {
                    f = f6;
                    canvas.scale(b, b, rectF.centerX(), rectF.centerY());
                } else {
                    f = f6;
                }
                float[] fArr = this.p0;
                Arrays.fill(fArr, bm.M(Math.min(6.75f, hqa.V0)));
                if ((dq0Var.g & 9) == 9) {
                    float M4 = bm.M(hqa.V0);
                    fArr[7] = M4;
                    fArr[6] = M4;
                }
                if ((dq0Var.g & 10) == 10) {
                    float M5 = bm.M(hqa.V0);
                    fArr[5] = M5;
                    fArr[4] = M5;
                }
                this.q0.rewind();
                this.q0.addRoundRect(rectF, fArr, Path.Direction.CW);
                canvas.drawPath(this.q0, da2Var.R(1.0f, 1));
                canvas.save();
                canvas.clipPath(this.q0);
                tx9 tx9Var = dq0Var.s;
                if (tx9Var != null) {
                    int i5 = (int) M;
                    tx9Var.setBounds((int) M3, i5, (int) f8, dq0Var.f + i5);
                    dq0Var.s.setAlpha(255);
                    dq0Var.s.draw(canvas);
                }
                canvas.restore();
                canvas.save();
                if (dq0Var.t != null) {
                    i = bm.M(26.0f);
                } else {
                    i = 0;
                }
                float j = dq0Var.h.j();
                if (dq0Var.t != null) {
                    i2 = bm.M(f);
                } else {
                    i2 = 0;
                }
                float f9 = i;
                float y = xr1.y(M2 - (j + i2), f9, f7, M3);
                Drawable drawable = dq0Var.t;
                if (drawable != null) {
                    int i6 = (int) y;
                    f2 = f7;
                    drawable.setBounds(i6, (int) (((dq0Var.f - bm.M(24.0f)) / f7) + M), bm.M(24.0f) + i6, bm.M(24.0f) + ((int) (((dq0Var.f - bm.M(24.0f)) / f2) + M)));
                    Drawable drawable2 = dq0Var.t;
                    if (dq0Var.m) {
                        i3 = 128;
                    } else {
                        i3 = 255;
                    }
                    drawable2.setAlpha(i3);
                    dq0Var.t.draw(canvas);
                    y += f9;
                } else {
                    f2 = f7;
                }
                dq0Var.h.p = Math.max(1, (((int) M2) - bm.M(15.0f)) - i);
                dxb dxbVar = dq0Var.h;
                float M6 = (bm.M(40.0f) / f2) + M;
                if (dq0Var.m) {
                    f3 = 0.5f;
                } else {
                    f3 = 1.0f;
                }
                dxbVar.f(canvas, y, M6, f3);
                canvas.restore();
                canvas.restore();
                i4++;
                f6 = f;
                f7 = f2;
            }
        }
    }

    @Override
    public final void r(Canvas canvas, fc7 fc7Var) {
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.g0;
        if (tL_messageActionStarGiftOnchainOffer != null && this.k0 != null && (tL_messageActionStarGiftOnchainOffer.gift instanceof TL_stars.TL_starGiftUnique)) {
            float M = this.u + this.w + bm.M(10.0f) + bm.M(1.9805f);
            float M2 = (this.v - bm.M(10.0f)) - bm.M(1.7f);
            int M3 = (int) ((M + bm.M(48.0f)) - bm.M(40.800003f));
            int i = (int) M2;
            this.k0.setBounds(M3 - bm.M(39.0f), i, M3, bm.M(42.6f) + i);
            this.k0.draw(canvas);
        }
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer2 = this.g0;
        da2 da2Var = this.a;
        if (tL_messageActionStarGiftOnchainOffer2 != null && this.h0 && this.i != null) {
            boolean W = W();
            boolean z = this.j0;
            if (W != z) {
                this.j0 = !z;
                da2Var.post(new b08(this, this.i, (byte) 1));
            }
        }
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer3 = this.g0;
        if (tL_messageActionStarGiftOnchainOffer3 != null && this.h0 && this.i != null && this.H != null) {
            HashMap hashMap = t28.a;
            int i2 = tL_messageActionStarGiftOnchainOffer3.expires_at;
            int i3 = this.c;
            int max = Math.max(0, i2 - ConnectionsManager.getInstance(i3).getCurrentTime());
            int i4 = this.i0;
            if (max <= 0) {
                if (i4 != 0) {
                    this.i0 = 0;
                    this.h0 = t28.i(i3, this.g0);
                    da2Var.post(new b08(this, this.i, (byte) 1));
                    return;
                }
                return;
            }
            if (max != i4) {
                this.i0 = max;
                this.H.a(this.H.c, this.g, X(t28.d(this.g0), this.g0));
            }
            da2Var.postInvalidateDelayed(1016 - (System.currentTimeMillis() % 1000));
        }
    }

    @Override
    public final int t(fc7 fc7Var) {
        if (fc7Var.D == 33) {
            return bm.M(78.0f);
        }
        return 0;
    }

    @Override
    public final float w(fc7 fc7Var) {
        if (fc7Var.D == 35) {
            return 1.2f;
        }
        return 1.0f;
    }

    @Override
    public final float y() {
        if (this.g0 != null) {
            return this.a.T("paintChatActionText").getTextSize();
        }
        fc7 fc7Var = this.i;
        if (fc7Var != null && fc7Var.D == 35) {
            return bm.M(14.3f);
        }
        return super.y();
    }
}
