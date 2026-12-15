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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
public final class kz7 extends h61 {
    public TLRPC.TL_messageActionStarGiftOnchainOffer g0;
    public boolean h0;
    public int i0;
    public boolean j0;
    public k35 k0;
    public final ArrayList l0;
    public qd m0;
    public int n0;
    public final int[] o0;
    public final float[] p0;
    private final Path q0;
    private final Path r0;
    public final float[] s0;
    public final RectF t0;

    public kz7(cf2 cf2Var, int i, rxb rxbVar) {
        super(cf2Var, i, rxbVar);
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
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(bm.I2(str, false, bm.M(6.0f), -bm.M(1.3f), 0.8f, 2131231201));
        spannableStringBuilder.insert(0, (CharSequence) "*");
        spannableStringBuilder.setSpan(new hi3(bm.M(18.0f)), 0, 1, 33);
        if (Build.VERSION.SDK_INT >= 29) {
            iw1.p();
            spannableStringBuilder.setSpan(iw1.g(bm.M(12.0f)), 0, spannableStringBuilder.length(), 33);
        }
        spannableStringBuilder.setSpan(new AlignmentSpan.Standard(Layout.Alignment.ALIGN_NORMAL), 0, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    @Override
    public final boolean A() {
        xa7 xa7Var = this.i;
        if (xa7Var != null && xa7Var.D == 33) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean B() {
        xa7 xa7Var;
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.g0;
        if ((tL_messageActionStarGiftOnchainOffer == null || tL_messageActionStarGiftOnchainOffer.buyer) && (xa7Var = this.i) != null && xa7Var.D == 33) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean D() {
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.g0;
        if (tL_messageActionStarGiftOnchainOffer != null && this.h0 && a18.l(this.c, tL_messageActionStarGiftOnchainOffer.offer_id)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean E(float f, float f2) {
        xa7 xa7Var = this.i;
        if (xa7Var != null && xa7Var.D == 33 && this.s.contains(f, f2)) {
            if (this.M == null || !this.t.contains(f, f2)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean F(xa7 xa7Var) {
        return true;
    }

    @Override
    public final void I(xa7 xa7Var, im1 im1Var) {
        e S;
        if (this.g0 == null) {
            return;
        }
        ea2 ea2Var = this.a;
        ea2Var.playSoundEffect(0);
        if (im1Var != null) {
            S = im1Var.v();
        } else {
            S = LaunchActivity.S();
        }
        if (S != null) {
            final m41 b0 = m41.b0(S);
            if (this.g0.buyer) {
                final Context context = ea2Var.getContext();
                int f1 = xa7Var.f1();
                final TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.g0;
                HashMap hashMap = a18.a;
                final long j = tL_messageActionStarGiftOnchainOffer.offer_id;
                if (a18.b(j)) {
                    TL_stars.cancelStarGiftOnchainOffer cancelstargiftonchainoffer = new TL_stars.cancelStarGiftOnchainOffer();
                    cancelstargiftonchainoffer.offer_msg_id = f1;
                    final int i = this.c;
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
                    tc tcVar = new tc((byte) 0);
                    final rxb rxbVar = this.d;
                    connectionsManager.sendRequestTyped(cancelstargiftonchainoffer, tcVar, new jmc() {
                        @Override
                        public final void a(Object obj, Object obj2) {
                            TL_stars.TL_payments_starGiftOnchainOfferTx tL_payments_starGiftOnchainOfferTx = (TL_stars.TL_payments_starGiftOnchainOfferTx) obj;
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                            long j2 = j;
                            Context context2 = context;
                            int i2 = i;
                            rxb rxbVar2 = rxbVar;
                            m41 m41Var = b0;
                            if (tL_payments_starGiftOnchainOfferTx != null && tL_payments_starGiftOnchainOfferTx.message != null) {
                                u85 p = a18.p(context2, rxbVar2, m41Var, i2, tL_payments_starGiftOnchainOfferTx);
                                if (p == null) {
                                    a18.g(j2);
                                    return;
                                }
                                ty7 ty7Var = new ty7(context2, i2, tL_messageActionStarGiftOnchainOffer, tL_payments_starGiftOnchainOfferTx, p, rxbVar2, m41Var);
                                int i3 = r08.u2;
                                boolean[] zArr = new boolean[1];
                                cj7 cj7Var = new cj7(zArr, r11, ty7Var, (byte) 22);
                                bm.g3(cj7Var, 5000L);
                                Runnable[] runnableArr = {c.D(i2).k(p, new p(zArr, cj7Var, ty7Var, (byte) 23))};
                                return;
                            }
                            a18.g(j2);
                            s18.w(context2, i2, rxbVar2, m41Var, tL_error, null);
                        }
                    });
                }
            } else {
                final Context context2 = ea2Var.getContext();
                final int f12 = xa7Var.f1();
                final TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer2 = this.g0;
                HashMap hashMap2 = a18.a;
                final long j2 = tL_messageActionStarGiftOnchainOffer2.offer_id;
                final int i2 = this.c;
                if (a18.k(i2, j2)) {
                    a18.r(b0);
                } else if (a18.b(j2)) {
                    TL_stars.acceptStarGiftOnchainOffer acceptstargiftonchainoffer = new TL_stars.acceptStarGiftOnchainOffer();
                    acceptstargiftonchainoffer.offer_msg_id = f12;
                    ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(i2);
                    tc tcVar2 = new tc((byte) 0);
                    final rxb rxbVar2 = this.d;
                    connectionsManager2.sendRequestTyped(acceptstargiftonchainoffer, tcVar2, new jmc() {
                        @Override
                        public final void a(Object obj, Object obj2) {
                            String str;
                            TL_stars.TL_payments_starGiftOnchainOfferTx tL_payments_starGiftOnchainOfferTx = (TL_stars.TL_payments_starGiftOnchainOfferTx) obj;
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                            long j3 = j2;
                            Context context3 = context2;
                            rxb rxbVar3 = rxbVar2;
                            int i3 = i2;
                            m41 m41Var = b0;
                            if (tL_payments_starGiftOnchainOfferTx != null && tL_payments_starGiftOnchainOfferTx.message != null) {
                                u85 p = a18.p(context3, rxbVar3, m41Var, i3, tL_payments_starGiftOnchainOfferTx);
                                if (p == null) {
                                    a18.g(j3);
                                    return;
                                }
                                TL_stars.TL_payments_starGiftOnchainOfferTxMessage tL_payments_starGiftOnchainOfferTxMessage = tL_payments_starGiftOnchainOfferTx.gasless_message;
                                if (tL_payments_starGiftOnchainOfferTxMessage != null) {
                                    try {
                                        u85 b = u85.b(tL_payments_starGiftOnchainOfferTxMessage);
                                        List list = b.g;
                                        if (list == null) {
                                            list = Collections.singletonList(b);
                                        }
                                        Iterator it = list.iterator();
                                        while (true) {
                                            if (!it.hasNext()) {
                                                break;
                                            } else if (((u85) it.next()).e != 3) {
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
                                    str = s18.j(starGift);
                                } else {
                                    str = "";
                                }
                                r08 r08Var = new r08(context3, i3, tL_messageActionStarGiftOnchainOffer3.gift, rxbVar3);
                                r08Var.b1(bm.V2(fi6.a0(null, null, 2131749497, str, s18.n(tL_messageActionStarGiftOnchainOffer3.amount))), fi6.M0(2131749496, null));
                                String M0 = fi6.M0(2131749463, null);
                                SpannableStringBuilder o = s18.o(tL_messageActionStarGiftOnchainOffer3.amount);
                                ctb ctbVar = r08Var.U1;
                                ctbVar.g(M0, o, null, null);
                                s18.c(r08Var, tL_messageActionStarGiftOnchainOffer3.amount, tL_messageActionStarGiftOnchainOffer3.fee_bps, rxbVar3);
                                TL_stars.StarGift starGift2 = tL_messageActionStarGiftOnchainOffer3.gift;
                                if (starGift2 != null) {
                                    s18.b(r08Var, starGift2);
                                    if (tL_messageActionStarGiftOnchainOffer3.gift.availability_total > 0) {
                                        ctbVar.g(fi6.M0(2131750251, null), fi6.H(',', "Gift2QuantityIssued1", tL_messageActionStarGiftOnchainOffer3.gift.availability_issued).concat(fi6.H(',', "Gift2QuantityIssued2", tL_messageActionStarGiftOnchainOffer3.gift.availability_total)), null, null);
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
                                a18.j(j4, Long.MAX_VALUE);
                                r08Var.setOnDismissListener(new u08(zArr, j4, (byte) 1));
                                r08Var.q2.setVisibility(0);
                                String M02 = fi6.M0(2131749533, null);
                                r01 r01Var = new r01(context3, i3, f12, tL_messageActionStarGiftOnchainOffer3, rxbVar3, r08Var);
                                o61 o61Var = r08Var.X1;
                                o61Var.i(M02, false, true);
                                o61Var.setOnClickListener(new cy5(r08Var, r01Var, (byte) 16));
                                in6 in6Var = new in6((byte) 9);
                                r08Var.i2 = tL_messageActionStarGiftOnchainOffer3.expires_at - 10;
                                r08Var.j2 = in6Var;
                                r08Var.W0();
                                r08Var.Y0(fi6.M0(2131749500, null));
                                r08Var.l2 = 2131749543;
                                r08Var.Z0(p);
                                String str2 = str;
                                r08Var.X0(new de7(zArr, j4, i3, str2, (byte) 15), new zu0(str2, j4, i3, tL_messageActionStarGiftOnchainOffer3), new s08(context3, i3, rxbVar3, r08Var, (byte) 0));
                                r08Var.show();
                                return;
                            }
                            a18.g(j3);
                            if (tL_error != null && "STARGIFT_ONCHAIN_SALE_ACTIVE".equals(tL_error.text)) {
                                s18.u(context3, rxbVar3, fi6.M0(2131749481, null), null);
                            } else {
                                s18.w(context3, i3, rxbVar3, m41Var, tL_error, null);
                            }
                        }
                    });
                }
            }
        }
        ea2Var.invalidate();
    }

    @Override
    public final boolean J(float f, float f2, MotionEvent motionEvent) {
        int i;
        rr0 rr0Var;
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
        rxb rxbVar;
        int i5;
        SpannableStringBuilder V2;
        boolean z2;
        int i6;
        e eVar4;
        ArrayList arrayList = this.l0;
        if (!arrayList.isEmpty()) {
            float f4 = 4.0f;
            float M = bm.M(4.0f) + this.p;
            float M2 = (this.n - bm.M(4.0f)) / 2.0f;
            int action = motionEvent.getAction();
            rxb rxbVar2 = this.d;
            int i7 = -1;
            ea2 ea2Var = this.a;
            if (action == 0) {
                this.n0 = -1;
                int i8 = 0;
                while (i8 < arrayList.size()) {
                    fq0 fq0Var = (fq0) arrayList.get(i8);
                    float M3 = (bm.M(f4) + M2) * i8;
                    RectF rectF = bm.P;
                    rectF.set(M3, M, M3 + M2, fq0Var.f + M);
                    if (rectF.contains(f, f2)) {
                        this.n0 = i8;
                        ea2Var.Y();
                        if (fq0Var.s == null) {
                            tv9 V = vxb.V(vxb.u0(vxb.Yc, rxbVar2), 6, 6);
                            fq0Var.s = V;
                            V.setCallback(ea2Var);
                        }
                        fq0Var.s.setHotspot(f, f2);
                        fq0Var.s.setState(this.o0);
                        fq0Var.c(!fq0Var.m);
                        return true;
                    }
                    i8++;
                    f4 = 4.0f;
                }
                return false;
            } else if (motionEvent.getAction() == 1) {
                if (this.n0 != -1) {
                    ea2Var.playSoundEffect(0);
                    fq0 fq0Var2 = (fq0) arrayList.get(this.n0);
                    tv9 tv9Var = fq0Var2.s;
                    if (tv9Var != null) {
                        tv9Var.setState(StateSet.NOTHING);
                    }
                    fq0Var2.c(false);
                    if (ea2Var.getDelegate() != null && !fq0Var2.m && (rr0Var = fq0Var2.j) != null) {
                        final xa7 xa7Var = this.i;
                        if (xa7Var != null) {
                            im1 delegate = ea2Var.getDelegate();
                            byte b = rr0Var.a;
                            if (b == 5) {
                                if (delegate != null) {
                                    eVar4 = delegate.v();
                                } else {
                                    eVar4 = null;
                                }
                                if (eVar4 != null) {
                                    dk.s0(eVar4, fi6.M0(2131749622, null), bm.V2(fi6.a0(null, null, 2131749623, ri3.s(xa7.B0(xa7Var.k)))), fi6.M0(2131749624, null), true, new cj7(this, xa7Var, eVar4, (byte) 21));
                                }
                            } else if (b == 6) {
                                TLRPC.Message message3 = xa7Var.k;
                                if (message3 != null) {
                                    TLRPC.MessageAction messageAction = message3.action;
                                    if (messageAction instanceof TLRPC.TL_messageActionStarGiftPurchaseOffer) {
                                        TLRPC.TL_messageActionStarGiftPurchaseOffer tL_messageActionStarGiftPurchaseOffer = (TLRPC.TL_messageActionStarGiftPurchaseOffer) messageAction;
                                        e Q = LaunchActivity.Q();
                                        Context context = ea2Var.getContext();
                                        long B0 = xa7.B0(xa7Var.k);
                                        int f1 = xa7Var.f1();
                                        int[] iArr = e25.C1;
                                        ik n = ik.n(tL_messageActionStarGiftPurchaseOffer.price);
                                        jk jkVar = n.a;
                                        int i9 = this.c;
                                        jk jkVar2 = jk.a;
                                        if (jkVar == jkVar2) {
                                            f3 = ij7.s1(i9).n4.m.f();
                                        } else {
                                            f3 = ij7.s1(i9).n4.n.f();
                                        }
                                        ik j3 = ik.j((n.b * f3) / 1000, jkVar);
                                        TL_stars.StarGift starGift = tL_messageActionStarGiftPurchaseOffer.gift;
                                        StringBuilder sb = new StringBuilder();
                                        sb.append(starGift.title);
                                        sb.append(" #");
                                        String m = a37.m(starGift.num, ',', sb);
                                        if (B0 >= 0) {
                                            j = 0;
                                            M0 = ij7.s1(i9).X1(Long.valueOf(B0));
                                            j2 = B0;
                                            i4 = f1;
                                            eVar3 = Q;
                                        } else {
                                            j = 0;
                                            j2 = B0;
                                            i4 = f1;
                                            eVar3 = Q;
                                            M0 = ij7.s1(i9).M0(Long.valueOf(-j2));
                                        }
                                        TLObject tLObject = M0;
                                        String d = n.d();
                                        String d2 = j3.d();
                                        if (jkVar == jk.b) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        LinearLayout i10 = ms9.i(context, 1);
                                        boolean z3 = z;
                                        i10.addView(new p3b(context, starGift, tLObject), x2f.t(-1, -2, 48, 0, -4, 0, 0));
                                        TextView textView = new TextView(context);
                                        xyb.X(textView, vxb.d5, rxbVar2);
                                        textView.setTextSize(1, 16.0f);
                                        if (jkVar == jkVar2) {
                                            a0 = fi6.a0(null, null, 2131749600, d, ri3.s(j2), m, d2);
                                        } else {
                                            a0 = fi6.a0(null, null, 2131749599, d, ri3.s(j2), m, d2);
                                        }
                                        textView.setText(bm.V2(a0));
                                        i10.addView(textView, x2f.t(-1, -2, 48, 24, 4, 24, 4));
                                        FrameLayout frameLayout = new FrameLayout(context);
                                        frameLayout.setClipChildren(false);
                                        frameLayout.setClipToPadding(false);
                                        ctb ctbVar = new ctb(context, rxbVar2);
                                        frameLayout.addView(ctbVar, x2f.e(-1, -1, 119));
                                        p4b.U0(ctbVar, a7b.i(starGift.attributes, TL_stars.starGiftAttributeModel.class));
                                        p4b.U0(ctbVar, a7b.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class));
                                        p4b.U0(ctbVar, a7b.i(starGift.attributes, TL_stars.starGiftAttributePattern.class));
                                        i10.addView(frameLayout, x2f.t(-1, -2, 48, 23, 16, 23, 4));
                                        ik k = ik.k(starGift.value_usd_amount / Math.pow(10.0d, mj0.h().g("USD")), jkVar);
                                        if (k.c() > 0.0d && starGift.value_usd_amount > j) {
                                            rxbVar = rxbVar2;
                                            if (k.b >= j3.b) {
                                                int round = (int) Math.round((1.0d - (j3.c() / k.c())) * 100.0d);
                                                V2 = bm.V2(fi6.a0(null, null, 2131749649, ds1.q(round, "%"), starGift.title));
                                                if (round > 10) {
                                                    z2 = true;
                                                } else {
                                                    z2 = false;
                                                }
                                                i5 = 1;
                                            } else {
                                                i5 = 1;
                                                V2 = bm.V2(fi6.a0(null, null, 2131749652, ds1.q((int) Math.round(((j3.c() / k.c()) - 1.0d) * 100.0d), "%"), starGift.title));
                                                z2 = false;
                                            }
                                            TextView textView2 = new TextView(context);
                                            textView2.setTextSize(i5, 13.0f);
                                            textView2.setGravity(17);
                                            textView2.setText(V2);
                                            if (z2) {
                                                i6 = vxb.j7;
                                            } else {
                                                i6 = vxb.s6;
                                            }
                                            xyb.X(textView2, i6, rxbVar);
                                            i10.addView(textView2, x2f.t(-1, -2, 49, 40, 12, 40, 9));
                                        } else {
                                            rxbVar = rxbVar2;
                                        }
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rxbVar, context);
                                        alertDialog$Builder.n(i10);
                                        alertDialog$Builder.j(g9b.W0(fi6.a0(null, null, 2131749617, d2), z3), new uu3(i4, i9, eVar3));
                                        alertDialog$Builder.g(fi6.M0(2131752564, null), null);
                                        alertDialog$Builder.a.show();
                                    }
                                }
                            } else {
                                int i11 = 2131745008;
                                if (b == 7) {
                                    if (delegate != null) {
                                        eVar2 = delegate.v();
                                    } else {
                                        eVar2 = null;
                                    }
                                    if (eVar2 != null && (message2 = xa7Var.k) != null) {
                                        TLRPC.MessageAction messageAction2 = message2.action;
                                        if (messageAction2 instanceof TLRPC.TL_messageActionNoForwardsRequest) {
                                            final TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest = (TLRPC.TL_messageActionNoForwardsRequest) messageAction2;
                                            if (tL_messageActionNoForwardsRequest.prev_value) {
                                                i11 = 2131745019;
                                            }
                                            String M02 = fi6.M0(i11, null);
                                            if (tL_messageActionNoForwardsRequest.prev_value) {
                                                i3 = 2131745020;
                                            } else {
                                                i3 = 2131745009;
                                            }
                                            dk.s0(eVar2, M02, fi6.M0(i3, null), fi6.M0(2131745025, null), false, new Runnable(this) {
                                                public final kz7 b;

                                                {
                                                    this.b = this;
                                                }

                                                @Override
                                                public final void run() {
                                                    byte b2 = r4;
                                                    TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest2 = tL_messageActionNoForwardsRequest;
                                                    xa7 xa7Var2 = xa7Var;
                                                    kz7 kz7Var = this.b;
                                                    switch (b2) {
                                                        case 0:
                                                            ij7.s1(kz7Var.c).s5(xa7.B0(xa7Var2.k), xa7Var2.f1(), tL_messageActionNoForwardsRequest2.prev_value, null);
                                                            return;
                                                        default:
                                                            ij7.s1(kz7Var.c).s5(xa7.B0(xa7Var2.k), xa7Var2.f1(), tL_messageActionNoForwardsRequest2.new_value, null);
                                                            return;
                                                    }
                                                }
                                            });
                                        }
                                    }
                                } else if (b == 8) {
                                    if (delegate != null) {
                                        eVar = delegate.v();
                                    } else {
                                        eVar = null;
                                    }
                                    if (eVar != null && (message = xa7Var.k) != null) {
                                        TLRPC.MessageAction messageAction3 = message.action;
                                        if (messageAction3 instanceof TLRPC.TL_messageActionNoForwardsRequest) {
                                            final TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest2 = (TLRPC.TL_messageActionNoForwardsRequest) messageAction3;
                                            if (tL_messageActionNoForwardsRequest2.new_value) {
                                                i11 = 2131745019;
                                            }
                                            String M03 = fi6.M0(i11, null);
                                            if (tL_messageActionNoForwardsRequest2.new_value) {
                                                i2 = 2131745018;
                                            } else {
                                                i2 = 2131745007;
                                            }
                                            dk.s0(eVar, M03, fi6.M0(i2, null), fi6.M0(2131745025, null), false, new Runnable(this) {
                                                public final kz7 b;

                                                {
                                                    this.b = this;
                                                }

                                                @Override
                                                public final void run() {
                                                    byte b2 = r4;
                                                    TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest22 = tL_messageActionNoForwardsRequest2;
                                                    xa7 xa7Var2 = xa7Var;
                                                    kz7 kz7Var = this.b;
                                                    switch (b2) {
                                                        case 0:
                                                            ij7.s1(kz7Var.c).s5(xa7.B0(xa7Var2.k), xa7Var2.f1(), tL_messageActionNoForwardsRequest22.prev_value, null);
                                                            return;
                                                        default:
                                                            ij7.s1(kz7Var.c).s5(xa7.B0(xa7Var2.k), xa7Var2.f1(), tL_messageActionNoForwardsRequest22.new_value, null);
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
                    ea2Var.Y();
                    return false;
                }
                return false;
            } else if (motionEvent.getAction() == 3 && (i = this.n0) != -1) {
                fq0 fq0Var3 = (fq0) arrayList.get(i);
                tv9 tv9Var2 = fq0Var3.s;
                if (tv9Var2 != null) {
                    tv9Var2.setState(StateSet.NOTHING);
                }
                fq0Var3.c(false);
                this.n0 = -1;
                ea2Var.Y();
                return false;
            } else {
                return false;
            }
        }
        return false;
    }

    @Override
    public final void K(xa7 xa7Var, im1 im1Var) {
        TLRPC.Message message;
        TL_stars.StarGift starGift;
        int i = xa7Var.D;
        ea2 ea2Var = this.a;
        if (i == 33) {
            xa7 xa7Var2 = this.i;
            if (xa7Var2 != null && (message = xa7Var2.k) != null) {
                TLRPC.MessageAction messageAction = message.action;
                if (messageAction instanceof TLRPC.TL_messageActionStarGiftOnchainOffer) {
                    starGift = ((TLRPC.TL_messageActionStarGiftOnchainOffer) messageAction).gift;
                } else if (messageAction instanceof TLRPC.TL_messageActionStarGiftPurchaseOffer) {
                    starGift = ((TLRPC.TL_messageActionStarGiftPurchaseOffer) messageAction).gift;
                } else {
                    return;
                }
                if ((starGift instanceof TL_stars.TL_starGiftUnique) && !TextUtils.isEmpty(starGift.slug)) {
                    ea2Var.playSoundEffect(0);
                    p4b p4bVar = new p4b(ea2Var.getContext(), this.c, 0L, this.d, null);
                    p4bVar.i2(starGift.slug, (TL_stars.TL_starGiftUnique) starGift, null);
                    p4bVar.show();
                }
            }
        } else if (im1Var != null) {
            im1Var.s(ea2Var);
            ea2Var.playSoundEffect(0);
        }
    }

    @Override
    public final void P(defpackage.xa7 r20, boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kz7.P(xa7, boolean):void");
    }

    @Override
    public final void T(xa7 xa7Var) {
        if (xa7Var.D == 33) {
            this.n = Math.min(this.n, bm.M(220.0f));
            this.o = bm.M(78.0f);
        }
    }

    public final boolean W() {
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.g0;
        if (tL_messageActionStarGiftOnchainOffer != null && this.h0) {
            long j = tL_messageActionStarGiftOnchainOffer.offer_id;
            Long l = (Long) a18.a.get(Long.valueOf(j));
            if (l == null || l.longValue() <= SystemClock.elapsedRealtime() || !a18.b.contains(Long.valueOf(j))) {
                int i = this.c;
                if (a18.k(i, j) || a18.m(i, j)) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final CharSequence X(SpannableStringBuilder spannableStringBuilder, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer) {
        HashMap hashMap = a18.a;
        CharSequence charSequence = null;
        if (tL_messageActionStarGiftOnchainOffer.settled && !tL_messageActionStarGiftOnchainOffer.accepted) {
            charSequence = fi6.M0(2131749487, null);
        } else if (!tL_messageActionStarGiftOnchainOffer.accepted && !tL_messageActionStarGiftOnchainOffer.declined) {
            if (tL_messageActionStarGiftOnchainOffer.cancelled) {
                charSequence = fi6.M0(2131749486, null);
            } else if (tL_messageActionStarGiftOnchainOffer.cancelling) {
                charSequence = fi6.M0(2131749491, null);
            } else {
                int max = Math.max(0, tL_messageActionStarGiftOnchainOffer.expires_at - ConnectionsManager.getInstance(this.c).getCurrentTime());
                charSequence = tL_messageActionStarGiftOnchainOffer.expired ? fi6.M0(2131749489, null) : max == 0 ? fi6.M0(2131749488, null) : bm.V2(fi6.a0(null, null, 2131749525, String.format(Locale.US, "%02d:%02d:%02d", Integer.valueOf(max / 3600), Integer.valueOf((max / 60) % 60), Integer.valueOf(max % 60))));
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
        CharSequence V2;
        CharSequence V22;
        int i;
        String G;
        int i2;
        boolean z;
        xa7 xa7Var = this.i;
        TLRPC.MessageAction messageAction = xa7Var.k.action;
        boolean z2 = messageAction instanceof TLRPC.TL_messageActionStarGiftOnchainOffer;
        int i3 = this.c;
        String str = null;
        if (z2) {
            TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) messageAction;
            HashMap hashMap = a18.a;
            this.i0 = Math.max(0, tL_messageActionStarGiftOnchainOffer.expires_at - ConnectionsManager.getInstance(i3).getCurrentTime());
            boolean W = W();
            this.j0 = W;
            if (this.h0) {
                if (W) {
                    str = fi6.M0(2131748497, null);
                } else {
                    if (tL_messageActionStarGiftOnchainOffer.buyer) {
                        i2 = 2131749480;
                    } else {
                        i2 = 2131749506;
                    }
                    str = fi6.M0(i2, null);
                }
            }
            CharSequence charSequence2 = str;
            CharSequence X = X(a18.d(tL_messageActionStarGiftOnchainOffer), tL_messageActionStarGiftOnchainOffer);
            int i4 = this.n;
            if (this.h0 && !tL_messageActionStarGiftOnchainOffer.buyer) {
                z = true;
            } else {
                z = false;
            }
            n(null, null, X, false, charSequence2, 11, null, i4, z);
            return;
        }
        int i5 = xa7Var.D;
        if (i5 == 33) {
            TLRPC.TL_messageActionStarGiftPurchaseOffer tL_messageActionStarGiftPurchaseOffer = (TLRPC.TL_messageActionStarGiftPurchaseOffer) messageAction;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "\n\n");
            if (tL_messageActionStarGiftPurchaseOffer.accepted) {
                spannableStringBuilder.append((CharSequence) bm.V2(fi6.M0(2131749610, null)));
            } else if (tL_messageActionStarGiftPurchaseOffer.declined) {
                spannableStringBuilder.append((CharSequence) bm.V2(fi6.M0(2131749607, null)));
            } else {
                int max = Math.max(0, tL_messageActionStarGiftPurchaseOffer.expires_at - ConnectionsManager.getInstance(i3).getCurrentTime());
                if (max == 0) {
                    spannableStringBuilder.append((CharSequence) bm.V2(fi6.M0(2131749609, null)));
                } else {
                    int i6 = max / 60;
                    if (max / 3600 > 0) {
                        G = fi6.G(i, "ShortHoursAgo", new Object[0]) + " " + fi6.G(i6 % 60, "ShortMinutesAgo", new Object[0]);
                    } else {
                        G = fi6.G(i6, "ShortMinutesAgo", new Object[0]);
                    }
                    if (G.endsWith(".")) {
                        G = zu2.l(1, 0, G);
                    }
                    a37.s(null, null, 2131749608, new Object[]{G}, spannableStringBuilder);
                }
            }
            n(null, null, spannableStringBuilder, false, null, 11, null, this.n, false);
        } else if (i5 == 34) {
            n(null, null, charSequence, false, null, 11, null, this.n, false);
        } else if (i5 == 35) {
            TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest = (TLRPC.TL_messageActionNoForwardsRequest) messageAction;
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            String t = ri3.t(ij7.s1(i3).X1(Long.valueOf(xa7.B0(xa7Var.k))));
            if (tL_messageActionNoForwardsRequest.new_value) {
                if (xa7Var.P3()) {
                    V22 = fi6.M0(2131745014, null);
                } else {
                    V22 = bm.V2(fi6.a0(null, null, 2131745017, t));
                }
                spannableStringBuilder2.append(V22);
            } else {
                if (xa7Var.P3()) {
                    V2 = fi6.M0(2131745003, null);
                } else {
                    V2 = bm.V2(fi6.a0(null, null, 2131745006, t));
                }
                spannableStringBuilder2.append(V2);
            }
            if (tL_messageActionNoForwardsRequest.new_value) {
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(fi6.M0(2131745024, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(fi6.M0(2131745023, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(fi6.M0(2131745022, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(fi6.M0(2131745021, null)));
            } else {
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(fi6.M0(2131745013, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(fi6.M0(2131745012, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(fi6.M0(2131745011, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(fi6.M0(2131745010, null)));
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
            ea2 ea2Var = this.a;
            ea2Var.f0(f4, f5);
            float f6 = 4.0f;
            float M = bm.M(4.0f) + this.p;
            float f7 = 2.0f;
            float M2 = (this.n - bm.M(4.0f)) / 2.0f;
            int i4 = 0;
            while (i4 < arrayList.size()) {
                fq0 fq0Var = (fq0) arrayList.get(i4);
                float b = fq0Var.b();
                float M3 = (bm.M(f6) + M2) * i4;
                float f8 = M3 + M2;
                RectF rectF = this.t0;
                rectF.set(M3, M, f8, fq0Var.f + M);
                canvas.save();
                if (b != 1.0f) {
                    f = f6;
                    canvas.scale(b, b, rectF.centerX(), rectF.centerY());
                } else {
                    f = f6;
                }
                float[] fArr = this.p0;
                Arrays.fill(fArr, bm.M(Math.min(6.75f, doa.U0)));
                if ((fq0Var.g & 9) == 9) {
                    float M4 = bm.M(doa.U0);
                    fArr[7] = M4;
                    fArr[6] = M4;
                }
                if ((fq0Var.g & 10) == 10) {
                    float M5 = bm.M(doa.U0);
                    fArr[5] = M5;
                    fArr[4] = M5;
                }
                this.q0.rewind();
                this.q0.addRoundRect(rectF, fArr, Path.Direction.CW);
                canvas.drawPath(this.q0, ea2Var.S(1.0f, 1));
                canvas.save();
                canvas.clipPath(this.q0);
                tv9 tv9Var = fq0Var.s;
                if (tv9Var != null) {
                    int i5 = (int) M;
                    tv9Var.setBounds((int) M3, i5, (int) f8, fq0Var.f + i5);
                    fq0Var.s.setAlpha(255);
                    fq0Var.s.draw(canvas);
                }
                canvas.restore();
                canvas.save();
                if (fq0Var.t != null) {
                    i = bm.M(26.0f);
                } else {
                    i = 0;
                }
                float j = fq0Var.h.j();
                if (fq0Var.t != null) {
                    i2 = bm.M(f);
                } else {
                    i2 = 0;
                }
                float f9 = i;
                float y = ds1.y(M2 - (j + i2), f9, f7, M3);
                Drawable drawable = fq0Var.t;
                if (drawable != null) {
                    int i6 = (int) y;
                    f2 = f7;
                    drawable.setBounds(i6, (int) (((fq0Var.f - bm.M(24.0f)) / f7) + M), bm.M(24.0f) + i6, bm.M(24.0f) + ((int) (((fq0Var.f - bm.M(24.0f)) / f2) + M)));
                    Drawable drawable2 = fq0Var.t;
                    if (fq0Var.m) {
                        i3 = 128;
                    } else {
                        i3 = 255;
                    }
                    drawable2.setAlpha(i3);
                    fq0Var.t.draw(canvas);
                    y += f9;
                } else {
                    f2 = f7;
                }
                fq0Var.h.p = Math.max(1, (((int) M2) - bm.M(15.0f)) - i);
                mub mubVar = fq0Var.h;
                float M6 = (bm.M(40.0f) / f2) + M;
                if (fq0Var.m) {
                    f3 = 0.5f;
                } else {
                    f3 = 1.0f;
                }
                mubVar.f(canvas, y, M6, f3);
                canvas.restore();
                canvas.restore();
                i4++;
                f6 = f;
                f7 = f2;
            }
        }
    }

    @Override
    public final void r(Canvas canvas, xa7 xa7Var) {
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
        ea2 ea2Var = this.a;
        if (tL_messageActionStarGiftOnchainOffer2 != null && this.h0 && this.i != null) {
            boolean W = W();
            boolean z = this.j0;
            if (W != z) {
                this.j0 = !z;
                ea2Var.post(new cl7(this, this.i, (byte) 27));
            }
        }
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer3 = this.g0;
        if (tL_messageActionStarGiftOnchainOffer3 != null && this.h0 && this.i != null && this.H != null) {
            HashMap hashMap = a18.a;
            int i2 = tL_messageActionStarGiftOnchainOffer3.expires_at;
            int i3 = this.c;
            int max = Math.max(0, i2 - ConnectionsManager.getInstance(i3).getCurrentTime());
            int i4 = this.i0;
            if (max <= 0) {
                if (i4 != 0) {
                    this.i0 = 0;
                    this.h0 = a18.i(i3, this.g0);
                    ea2Var.post(new cl7(this, this.i, (byte) 27));
                    return;
                }
                return;
            }
            if (max != i4) {
                this.i0 = max;
                this.H.a(this.H.c, this.g, X(a18.d(this.g0), this.g0));
            }
            ea2Var.postInvalidateDelayed(1016 - (System.currentTimeMillis() % 1000));
        }
    }

    @Override
    public final int t(xa7 xa7Var) {
        if (xa7Var.D == 33) {
            return bm.M(78.0f);
        }
        return 0;
    }

    @Override
    public final float w(xa7 xa7Var) {
        if (xa7Var.D == 35) {
            return 1.2f;
        }
        return 1.0f;
    }

    @Override
    public final float y() {
        if (this.g0 != null) {
            return this.a.U("paintChatActionText").getTextSize();
        }
        xa7 xa7Var = this.i;
        if (xa7Var != null && xa7Var.D == 35) {
            return bm.M(14.3f);
        }
        return super.y();
    }
}
