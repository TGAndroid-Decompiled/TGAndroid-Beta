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
public final class r58 extends y61 {
    public TLRPC.TL_messageActionStarGiftOnchainOffer g0;
    public boolean h0;
    public int i0;
    public boolean j0;
    public r75 k0;
    public final ArrayList l0;
    public rd m0;
    public int n0;
    public final int[] o0;
    public final float[] p0;
    private final Path q0;
    private final Path r0;
    public final float[] s0;
    public final RectF t0;

    public r58(eg2 eg2Var, int i, f6c f6cVar) {
        super(eg2Var, i, f6cVar);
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
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(cm.I2(str, false, cm.M(6.0f), -cm.M(1.3f), 0.8f, 2131231203));
        spannableStringBuilder.insert(0, (CharSequence) "*");
        spannableStringBuilder.setSpan(new wk3(cm.M(18.0f)), 0, 1, 33);
        if (Build.VERSION.SDK_INT >= 29) {
            bx1.p();
            spannableStringBuilder.setSpan(bx1.g(cm.M(12.0f)), 0, spannableStringBuilder.length(), 33);
        }
        spannableStringBuilder.setSpan(new AlignmentSpan.Standard(Layout.Alignment.ALIGN_NORMAL), 0, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    @Override
    public final boolean A() {
        ug7 ug7Var = this.i;
        if (ug7Var != null && ug7Var.D == 33) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean B() {
        ug7 ug7Var;
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.g0;
        if ((tL_messageActionStarGiftOnchainOffer == null || tL_messageActionStarGiftOnchainOffer.buyer) && (ug7Var = this.i) != null && ug7Var.D == 33) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean D() {
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.g0;
        if (tL_messageActionStarGiftOnchainOffer != null && this.h0 && r78.l(this.c, tL_messageActionStarGiftOnchainOffer.offer_id)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean E(float f, float f2) {
        ug7 ug7Var = this.i;
        if (ug7Var != null && ug7Var.D == 33 && this.s.contains(f, f2)) {
            if (this.M == null || !this.t.contains(f, f2)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean F(ug7 ug7Var) {
        return true;
    }

    @Override
    public final void I(ug7 ug7Var, en1 en1Var) {
        e S;
        if (this.g0 == null) {
            return;
        }
        hb2 hb2Var = this.a;
        hb2Var.playSoundEffect(0);
        if (en1Var != null) {
            S = en1Var.B();
        } else {
            S = LaunchActivity.S();
        }
        if (S != null) {
            final d51 b0 = d51.b0(S);
            if (this.g0.buyer) {
                final Context context = hb2Var.getContext();
                int f1 = ug7Var.f1();
                final TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.g0;
                HashMap hashMap = r78.a;
                final long j = tL_messageActionStarGiftOnchainOffer.offer_id;
                if (r78.b(j)) {
                    TL_stars.cancelStarGiftOnchainOffer cancelstargiftonchainoffer = new TL_stars.cancelStarGiftOnchainOffer();
                    cancelstargiftonchainoffer.offer_msg_id = f1;
                    final int i = this.c;
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
                    tc tcVar = new tc((byte) 0);
                    final f6c f6cVar = this.d;
                    connectionsManager.sendRequestTyped(cancelstargiftonchainoffer, tcVar, new rvc() {
                        @Override
                        public final void a(Object obj, Object obj2) {
                            TL_stars.TL_payments_starGiftOnchainOfferTx tL_payments_starGiftOnchainOfferTx = (TL_stars.TL_payments_starGiftOnchainOfferTx) obj;
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                            long j2 = j;
                            Context context2 = context;
                            int i2 = i;
                            f6c f6cVar2 = f6cVar;
                            d51 d51Var = b0;
                            if (tL_payments_starGiftOnchainOfferTx != null && tL_payments_starGiftOnchainOfferTx.message != null) {
                                nd5 p = r78.p(context2, f6cVar2, d51Var, i2, tL_payments_starGiftOnchainOfferTx);
                                if (p == null) {
                                    r78.g(j2);
                                    return;
                                }
                                a58 a58Var = new a58(context2, i2, tL_messageActionStarGiftOnchainOffer, tL_payments_starGiftOnchainOfferTx, p, f6cVar2, d51Var);
                                int i3 = i78.x2;
                                boolean[] zArr = new boolean[1];
                                ln7 ln7Var = new ln7(zArr, r11, a58Var, (byte) 24);
                                cm.g3(ln7Var, 5000L);
                                Runnable[] runnableArr = {c.D(i2).k(p, new o(zArr, ln7Var, a58Var, (byte) 23))};
                                return;
                            }
                            r78.g(j2);
                            j88.w(context2, i2, f6cVar2, d51Var, tL_error, null);
                        }
                    });
                }
            } else {
                final Context context2 = hb2Var.getContext();
                final int f12 = ug7Var.f1();
                final TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer2 = this.g0;
                HashMap hashMap2 = r78.a;
                final long j2 = tL_messageActionStarGiftOnchainOffer2.offer_id;
                final int i2 = this.c;
                if (r78.k(i2, j2)) {
                    r78.r(b0);
                } else if (r78.b(j2)) {
                    TL_stars.acceptStarGiftOnchainOffer acceptstargiftonchainoffer = new TL_stars.acceptStarGiftOnchainOffer();
                    acceptstargiftonchainoffer.offer_msg_id = f12;
                    ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(i2);
                    tc tcVar2 = new tc((byte) 0);
                    final f6c f6cVar2 = this.d;
                    connectionsManager2.sendRequestTyped(acceptstargiftonchainoffer, tcVar2, new rvc() {
                        @Override
                        public final void a(Object obj, Object obj2) {
                            String str;
                            TL_stars.TL_payments_starGiftOnchainOfferTx tL_payments_starGiftOnchainOfferTx = (TL_stars.TL_payments_starGiftOnchainOfferTx) obj;
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                            long j3 = j2;
                            Context context3 = context2;
                            f6c f6cVar3 = f6cVar2;
                            int i3 = i2;
                            d51 d51Var = b0;
                            if (tL_payments_starGiftOnchainOfferTx != null && tL_payments_starGiftOnchainOfferTx.message != null) {
                                nd5 p = r78.p(context3, f6cVar3, d51Var, i3, tL_payments_starGiftOnchainOfferTx);
                                if (p == null) {
                                    r78.g(j3);
                                    return;
                                }
                                TL_stars.TL_payments_starGiftOnchainOfferTxMessage tL_payments_starGiftOnchainOfferTxMessage = tL_payments_starGiftOnchainOfferTx.gasless_message;
                                if (tL_payments_starGiftOnchainOfferTxMessage != null) {
                                    try {
                                        nd5 b = nd5.b(tL_payments_starGiftOnchainOfferTxMessage);
                                        List list = b.g;
                                        if (list == null) {
                                            list = Collections.singletonList(b);
                                        }
                                        Iterator it = list.iterator();
                                        while (true) {
                                            if (!it.hasNext()) {
                                                break;
                                            } else if (((nd5) it.next()).e != 3) {
                                                b = null;
                                                break;
                                            }
                                        }
                                        p.f = b;
                                    } catch (Exception e) {
                                        pj4.g(e, true);
                                    }
                                }
                                TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer3 = tL_messageActionStarGiftOnchainOffer2;
                                TL_stars.StarGift starGift = tL_messageActionStarGiftOnchainOffer3.gift;
                                if (starGift != null) {
                                    str = j88.j(starGift);
                                } else {
                                    str = "";
                                }
                                i78 i78Var = new i78(context3, i3, tL_messageActionStarGiftOnchainOffer3.gift, f6cVar3);
                                i78Var.b1(cm.V2(on6.a0(null, null, 2131749473, str, j88.n(tL_messageActionStarGiftOnchainOffer3.amount))), on6.M0(2131749472, null));
                                String M0 = on6.M0(2131749439, null);
                                SpannableStringBuilder o = j88.o(tL_messageActionStarGiftOnchainOffer3.amount);
                                q1c q1cVar = i78Var.X1;
                                q1cVar.g(M0, o, null, null);
                                j88.c(i78Var, tL_messageActionStarGiftOnchainOffer3.amount, tL_messageActionStarGiftOnchainOffer3.fee_bps, f6cVar3);
                                TL_stars.StarGift starGift2 = tL_messageActionStarGiftOnchainOffer3.gift;
                                if (starGift2 != null) {
                                    j88.b(i78Var, starGift2);
                                    if (tL_messageActionStarGiftOnchainOffer3.gift.availability_total > 0) {
                                        q1cVar.g(on6.M0(2131750227, null), on6.H(',', "Gift2QuantityIssued1", tL_messageActionStarGiftOnchainOffer3.gift.availability_issued).concat(on6.H(',', "Gift2QuantityIssued2", tL_messageActionStarGiftOnchainOffer3.gift.availability_total)), null, null);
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
                                r78.j(j4, Long.MAX_VALUE);
                                i78Var.setOnDismissListener(new l78(zArr, j4, (byte) 1));
                                i78Var.t2.setVisibility(0);
                                String M02 = on6.M0(2131749509, null);
                                h11 h11Var = new h11(context3, i3, f12, tL_messageActionStarGiftOnchainOffer3, f6cVar3, i78Var);
                                f71 f71Var = i78Var.a2;
                                f71Var.i(M02, false, true);
                                f71Var.setOnClickListener(new k36(i78Var, h11Var, (byte) 16));
                                us6 us6Var = new us6((byte) 9);
                                i78Var.l2 = tL_messageActionStarGiftOnchainOffer3.expires_at - 10;
                                i78Var.m2 = us6Var;
                                i78Var.W0();
                                i78Var.Y0(on6.M0(2131749476, null));
                                i78Var.o2 = 2131749519;
                                i78Var.Z0(p);
                                String str2 = str;
                                i78Var.X0(new zj7(zArr, j4, i3, str2, (byte) 15), new nv0(str2, j4, i3, tL_messageActionStarGiftOnchainOffer3), new j78(context3, i3, f6cVar3, i78Var, (byte) 0));
                                i78Var.show();
                                return;
                            }
                            r78.g(j3);
                            if (tL_error != null && "STARGIFT_ONCHAIN_SALE_ACTIVE".equals(tL_error.text)) {
                                j88.u(context3, f6cVar3, on6.M0(2131749457, null), null);
                            } else {
                                j88.w(context3, i3, f6cVar3, d51Var, tL_error, null);
                            }
                        }
                    });
                }
            }
        }
        hb2Var.invalidate();
    }

    @Override
    public final boolean J(float f, float f2, MotionEvent motionEvent) {
        int i;
        hs0 hs0Var;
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
        f6c f6cVar;
        int i5;
        SpannableStringBuilder V2;
        boolean z2;
        int i6;
        e eVar4;
        ArrayList arrayList = this.l0;
        if (!arrayList.isEmpty()) {
            float f4 = 4.0f;
            float M = cm.M(4.0f) + this.p;
            float M2 = (this.n - cm.M(4.0f)) / 2.0f;
            int action = motionEvent.getAction();
            f6c f6cVar2 = this.d;
            int i7 = -1;
            hb2 hb2Var = this.a;
            if (action == 0) {
                this.n0 = -1;
                int i8 = 0;
                while (i8 < arrayList.size()) {
                    vq0 vq0Var = (vq0) arrayList.get(i8);
                    float M3 = (cm.M(f4) + M2) * i8;
                    RectF rectF = cm.P;
                    rectF.set(M3, M, M3 + M2, vq0Var.f + M);
                    if (rectF.contains(f, f2)) {
                        this.n0 = i8;
                        hb2Var.X();
                        if (vq0Var.s == null) {
                            w2a V = j6c.V(j6c.u0(j6c.Yc, f6cVar2), 6, 6);
                            vq0Var.s = V;
                            V.setCallback(hb2Var);
                        }
                        vq0Var.s.setHotspot(f, f2);
                        vq0Var.s.setState(this.o0);
                        vq0Var.c(!vq0Var.m);
                        return true;
                    }
                    i8++;
                    f4 = 4.0f;
                }
                return false;
            } else if (motionEvent.getAction() == 1) {
                if (this.n0 != -1) {
                    hb2Var.playSoundEffect(0);
                    vq0 vq0Var2 = (vq0) arrayList.get(this.n0);
                    w2a w2aVar = vq0Var2.s;
                    if (w2aVar != null) {
                        w2aVar.setState(StateSet.NOTHING);
                    }
                    vq0Var2.c(false);
                    if (hb2Var.getDelegate() != null && !vq0Var2.m && (hs0Var = vq0Var2.j) != null) {
                        final ug7 ug7Var = this.i;
                        if (ug7Var != null) {
                            en1 delegate = hb2Var.getDelegate();
                            byte b = hs0Var.a;
                            if (b == 5) {
                                if (delegate != null) {
                                    eVar4 = delegate.B();
                                } else {
                                    eVar4 = null;
                                }
                                if (eVar4 != null) {
                                    ek.s0(eVar4, on6.M0(2131749598, null), cm.V2(on6.a0(null, null, 2131749599, gl3.s(ug7.B0(ug7Var.k)))), on6.M0(2131749600, null), true, new ln7(this, ug7Var, eVar4, (byte) 22));
                                }
                            } else if (b == 6) {
                                TLRPC.Message message3 = ug7Var.k;
                                if (message3 != null) {
                                    TLRPC.MessageAction messageAction = message3.action;
                                    if (messageAction instanceof TLRPC.TL_messageActionStarGiftPurchaseOffer) {
                                        TLRPC.TL_messageActionStarGiftPurchaseOffer tL_messageActionStarGiftPurchaseOffer = (TLRPC.TL_messageActionStarGiftPurchaseOffer) messageAction;
                                        e Q = LaunchActivity.Q();
                                        Context context = hb2Var.getContext();
                                        long B0 = ug7.B0(ug7Var.k);
                                        int f1 = ug7Var.f1();
                                        int[] iArr = l65.F1;
                                        jk n = jk.n(tL_messageActionStarGiftPurchaseOffer.price);
                                        kk kkVar = n.a;
                                        int i9 = this.c;
                                        kk kkVar2 = kk.a;
                                        if (kkVar == kkVar2) {
                                            f3 = ep7.s1(i9).q4.m.f();
                                        } else {
                                            f3 = ep7.s1(i9).q4.n.f();
                                        }
                                        jk j3 = jk.j((n.b * f3) / 1000, kkVar);
                                        TL_stars.StarGift starGift = tL_messageActionStarGiftPurchaseOffer.gift;
                                        StringBuilder sb = new StringBuilder();
                                        sb.append(starGift.title);
                                        sb.append(" #");
                                        String k = ny6.k(starGift.num, ',', sb);
                                        if (B0 >= 0) {
                                            j = 0;
                                            M0 = ep7.s1(i9).X1(Long.valueOf(B0));
                                            j2 = B0;
                                            i4 = f1;
                                            eVar3 = Q;
                                        } else {
                                            j = 0;
                                            j2 = B0;
                                            i4 = f1;
                                            eVar3 = Q;
                                            M0 = ep7.s1(i9).M0(Long.valueOf(-j2));
                                        }
                                        TLObject tLObject = M0;
                                        String d = n.d();
                                        String d2 = j3.d();
                                        if (kkVar == kk.b) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        LinearLayout k2 = le9.k(context, 1);
                                        boolean z3 = z;
                                        k2.addView(new qbb(context, starGift, tLObject), zdf.t(-1, -2, 48, 0, -4, 0, 0));
                                        TextView textView = new TextView(context);
                                        m7c.X(textView, j6c.d5, f6cVar2);
                                        textView.setTextSize(1, 16.0f);
                                        if (kkVar == kkVar2) {
                                            a0 = on6.a0(null, null, 2131749576, d, gl3.s(j2), k, d2);
                                        } else {
                                            a0 = on6.a0(null, null, 2131749575, d, gl3.s(j2), k, d2);
                                        }
                                        textView.setText(cm.V2(a0));
                                        k2.addView(textView, zdf.t(-1, -2, 48, 24, 4, 24, 4));
                                        FrameLayout frameLayout = new FrameLayout(context);
                                        frameLayout.setClipChildren(false);
                                        frameLayout.setClipToPadding(false);
                                        q1c q1cVar = new q1c(context, f6cVar2);
                                        frameLayout.addView(q1cVar, zdf.e(-1, -1, 119));
                                        pcb.U0(q1cVar, afb.i(starGift.attributes, TL_stars.starGiftAttributeModel.class));
                                        pcb.U0(q1cVar, afb.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class));
                                        pcb.U0(q1cVar, afb.i(starGift.attributes, TL_stars.starGiftAttributePattern.class));
                                        k2.addView(frameLayout, zdf.t(-1, -2, 48, 23, 16, 23, 4));
                                        jk k3 = jk.k(starGift.value_usd_amount / Math.pow(10.0d, yj0.h().g("USD")), kkVar);
                                        if (k3.c() > 0.0d && starGift.value_usd_amount > j) {
                                            f6cVar = f6cVar2;
                                            if (k3.b >= j3.b) {
                                                int round = (int) Math.round((1.0d - (j3.c() / k3.c())) * 100.0d);
                                                V2 = cm.V2(on6.a0(null, null, 2131749625, fr1.o(round, "%"), starGift.title));
                                                if (round > 10) {
                                                    z2 = true;
                                                } else {
                                                    z2 = false;
                                                }
                                                i5 = 1;
                                            } else {
                                                i5 = 1;
                                                V2 = cm.V2(on6.a0(null, null, 2131749628, fr1.o((int) Math.round(((j3.c() / k3.c()) - 1.0d) * 100.0d), "%"), starGift.title));
                                                z2 = false;
                                            }
                                            TextView textView2 = new TextView(context);
                                            textView2.setTextSize(i5, 13.0f);
                                            textView2.setGravity(17);
                                            textView2.setText(V2);
                                            if (z2) {
                                                i6 = j6c.j7;
                                            } else {
                                                i6 = j6c.s6;
                                            }
                                            m7c.X(textView2, i6, f6cVar);
                                            k2.addView(textView2, zdf.t(-1, -2, 49, 40, 12, 40, 9));
                                        } else {
                                            f6cVar = f6cVar2;
                                        }
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar, context);
                                        alertDialog$Builder.n(k2);
                                        alertDialog$Builder.j(fhb.d1(on6.a0(null, null, 2131749593, d2), z3), new kx3(i4, i9, eVar3));
                                        alertDialog$Builder.g(on6.M0(2131752564, null), null);
                                        alertDialog$Builder.a.show();
                                    }
                                }
                            } else {
                                int i10 = 2131744972;
                                if (b == 7) {
                                    if (delegate != null) {
                                        eVar2 = delegate.B();
                                    } else {
                                        eVar2 = null;
                                    }
                                    if (eVar2 != null && (message2 = ug7Var.k) != null) {
                                        TLRPC.MessageAction messageAction2 = message2.action;
                                        if (messageAction2 instanceof TLRPC.TL_messageActionNoForwardsRequest) {
                                            final TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest = (TLRPC.TL_messageActionNoForwardsRequest) messageAction2;
                                            if (tL_messageActionNoForwardsRequest.prev_value) {
                                                i10 = 2131744983;
                                            }
                                            String M02 = on6.M0(i10, null);
                                            if (tL_messageActionNoForwardsRequest.prev_value) {
                                                i3 = 2131744984;
                                            } else {
                                                i3 = 2131744973;
                                            }
                                            ek.s0(eVar2, M02, on6.M0(i3, null), on6.M0(2131744989, null), false, new Runnable(this) {
                                                public final r58 b;

                                                {
                                                    this.b = this;
                                                }

                                                @Override
                                                public final void run() {
                                                    byte b2 = r4;
                                                    TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest2 = tL_messageActionNoForwardsRequest;
                                                    ug7 ug7Var2 = ug7Var;
                                                    r58 r58Var = this.b;
                                                    switch (b2) {
                                                        case 0:
                                                            ep7.s1(r58Var.c).s5(ug7.B0(ug7Var2.k), ug7Var2.f1(), tL_messageActionNoForwardsRequest2.prev_value, null);
                                                            return;
                                                        default:
                                                            ep7.s1(r58Var.c).s5(ug7.B0(ug7Var2.k), ug7Var2.f1(), tL_messageActionNoForwardsRequest2.new_value, null);
                                                            return;
                                                    }
                                                }
                                            });
                                        }
                                    }
                                } else if (b == 8) {
                                    if (delegate != null) {
                                        eVar = delegate.B();
                                    } else {
                                        eVar = null;
                                    }
                                    if (eVar != null && (message = ug7Var.k) != null) {
                                        TLRPC.MessageAction messageAction3 = message.action;
                                        if (messageAction3 instanceof TLRPC.TL_messageActionNoForwardsRequest) {
                                            final TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest2 = (TLRPC.TL_messageActionNoForwardsRequest) messageAction3;
                                            if (tL_messageActionNoForwardsRequest2.new_value) {
                                                i10 = 2131744983;
                                            }
                                            String M03 = on6.M0(i10, null);
                                            if (tL_messageActionNoForwardsRequest2.new_value) {
                                                i2 = 2131744982;
                                            } else {
                                                i2 = 2131744971;
                                            }
                                            ek.s0(eVar, M03, on6.M0(i2, null), on6.M0(2131744989, null), false, new Runnable(this) {
                                                public final r58 b;

                                                {
                                                    this.b = this;
                                                }

                                                @Override
                                                public final void run() {
                                                    byte b2 = r4;
                                                    TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest22 = tL_messageActionNoForwardsRequest2;
                                                    ug7 ug7Var2 = ug7Var;
                                                    r58 r58Var = this.b;
                                                    switch (b2) {
                                                        case 0:
                                                            ep7.s1(r58Var.c).s5(ug7.B0(ug7Var2.k), ug7Var2.f1(), tL_messageActionNoForwardsRequest22.prev_value, null);
                                                            return;
                                                        default:
                                                            ep7.s1(r58Var.c).s5(ug7.B0(ug7Var2.k), ug7Var2.f1(), tL_messageActionNoForwardsRequest22.new_value, null);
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
                    hb2Var.X();
                    return false;
                }
                return false;
            } else if (motionEvent.getAction() == 3 && (i = this.n0) != -1) {
                vq0 vq0Var3 = (vq0) arrayList.get(i);
                w2a w2aVar2 = vq0Var3.s;
                if (w2aVar2 != null) {
                    w2aVar2.setState(StateSet.NOTHING);
                }
                vq0Var3.c(false);
                this.n0 = -1;
                hb2Var.X();
                return false;
            } else {
                return false;
            }
        }
        return false;
    }

    @Override
    public final void K(ug7 ug7Var, en1 en1Var) {
        TLRPC.Message message;
        TL_stars.StarGift starGift;
        int i = ug7Var.D;
        hb2 hb2Var = this.a;
        if (i == 33) {
            ug7 ug7Var2 = this.i;
            if (ug7Var2 != null && (message = ug7Var2.k) != null) {
                TLRPC.MessageAction messageAction = message.action;
                if (messageAction instanceof TLRPC.TL_messageActionStarGiftOnchainOffer) {
                    starGift = ((TLRPC.TL_messageActionStarGiftOnchainOffer) messageAction).gift;
                } else if (messageAction instanceof TLRPC.TL_messageActionStarGiftPurchaseOffer) {
                    starGift = ((TLRPC.TL_messageActionStarGiftPurchaseOffer) messageAction).gift;
                } else {
                    return;
                }
                if ((starGift instanceof TL_stars.TL_starGiftUnique) && !TextUtils.isEmpty(starGift.slug)) {
                    hb2Var.playSoundEffect(0);
                    pcb pcbVar = new pcb(hb2Var.getContext(), this.c, 0L, this.d, null);
                    pcbVar.j2(starGift.slug, (TL_stars.TL_starGiftUnique) starGift, null);
                    pcbVar.show();
                }
            }
        } else if (en1Var != null) {
            en1Var.q(hb2Var);
            hb2Var.playSoundEffect(0);
        }
    }

    @Override
    public final void P(defpackage.ug7 r20, boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r58.P(ug7, boolean):void");
    }

    @Override
    public final void T(ug7 ug7Var) {
        if (ug7Var.D == 33) {
            this.n = Math.min(this.n, cm.M(220.0f));
            this.o = cm.M(78.0f);
        }
    }

    public final boolean W() {
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.g0;
        if (tL_messageActionStarGiftOnchainOffer != null && this.h0) {
            long j = tL_messageActionStarGiftOnchainOffer.offer_id;
            Long l = (Long) r78.a.get(Long.valueOf(j));
            if (l == null || l.longValue() <= SystemClock.elapsedRealtime() || !r78.b.contains(Long.valueOf(j))) {
                int i = this.c;
                if (r78.k(i, j) || r78.m(i, j)) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final CharSequence X(SpannableStringBuilder spannableStringBuilder, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer) {
        HashMap hashMap = r78.a;
        CharSequence charSequence = null;
        if (tL_messageActionStarGiftOnchainOffer.settled && !tL_messageActionStarGiftOnchainOffer.accepted) {
            charSequence = on6.M0(2131749463, null);
        } else if (!tL_messageActionStarGiftOnchainOffer.accepted && !tL_messageActionStarGiftOnchainOffer.declined) {
            if (tL_messageActionStarGiftOnchainOffer.cancelled) {
                charSequence = on6.M0(2131749462, null);
            } else if (tL_messageActionStarGiftOnchainOffer.cancelling) {
                charSequence = on6.M0(2131749467, null);
            } else {
                int max = Math.max(0, tL_messageActionStarGiftOnchainOffer.expires_at - ConnectionsManager.getInstance(this.c).getCurrentTime());
                charSequence = tL_messageActionStarGiftOnchainOffer.expired ? on6.M0(2131749465, null) : max == 0 ? on6.M0(2131749464, null) : cm.V2(on6.a0(null, null, 2131749501, String.format(Locale.US, "%02d:%02d:%02d", Integer.valueOf(max / 3600), Integer.valueOf((max / 60) % 60), Integer.valueOf(max % 60))));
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
            i = cm.M(44.0f);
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
        Arrays.fill(fArr, cm.M(16.0f));
        float M = cm.M(6.0f);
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
        ug7 ug7Var = this.i;
        TLRPC.MessageAction messageAction = ug7Var.k.action;
        boolean z2 = messageAction instanceof TLRPC.TL_messageActionStarGiftOnchainOffer;
        int i3 = this.c;
        String str = null;
        if (z2) {
            TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) messageAction;
            HashMap hashMap = r78.a;
            this.i0 = Math.max(0, tL_messageActionStarGiftOnchainOffer.expires_at - ConnectionsManager.getInstance(i3).getCurrentTime());
            boolean W = W();
            this.j0 = W;
            if (this.h0) {
                if (W) {
                    str = on6.M0(2131748461, null);
                } else {
                    if (tL_messageActionStarGiftOnchainOffer.buyer) {
                        i2 = 2131749456;
                    } else {
                        i2 = 2131749482;
                    }
                    str = on6.M0(i2, null);
                }
            }
            CharSequence charSequence2 = str;
            CharSequence X = X(r78.d(tL_messageActionStarGiftOnchainOffer), tL_messageActionStarGiftOnchainOffer);
            int i4 = this.n;
            if (this.h0 && !tL_messageActionStarGiftOnchainOffer.buyer) {
                z = true;
            } else {
                z = false;
            }
            n(null, null, X, false, charSequence2, 11, null, i4, z);
            return;
        }
        int i5 = ug7Var.D;
        if (i5 == 33) {
            TLRPC.TL_messageActionStarGiftPurchaseOffer tL_messageActionStarGiftPurchaseOffer = (TLRPC.TL_messageActionStarGiftPurchaseOffer) messageAction;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "\n\n");
            if (tL_messageActionStarGiftPurchaseOffer.accepted) {
                spannableStringBuilder.append((CharSequence) cm.V2(on6.M0(2131749586, null)));
            } else if (tL_messageActionStarGiftPurchaseOffer.declined) {
                spannableStringBuilder.append((CharSequence) cm.V2(on6.M0(2131749583, null)));
            } else {
                int max = Math.max(0, tL_messageActionStarGiftPurchaseOffer.expires_at - ConnectionsManager.getInstance(i3).getCurrentTime());
                if (max == 0) {
                    spannableStringBuilder.append((CharSequence) cm.V2(on6.M0(2131749585, null)));
                } else {
                    int i6 = max / 60;
                    if (max / 3600 > 0) {
                        G = on6.G(i, "ShortHoursAgo", new Object[0]) + " " + on6.G(i6 % 60, "ShortMinutesAgo", new Object[0]);
                    } else {
                        G = on6.G(i6, "ShortMinutesAgo", new Object[0]);
                    }
                    if (G.endsWith(".")) {
                        G = xv2.n(1, 0, G);
                    }
                    ny6.t(null, null, 2131749584, new Object[]{G}, spannableStringBuilder);
                }
            }
            n(null, null, spannableStringBuilder, false, null, 11, null, this.n, false);
        } else if (i5 == 34) {
            n(null, null, charSequence, false, null, 11, null, this.n, false);
        } else if (i5 == 35) {
            TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest = (TLRPC.TL_messageActionNoForwardsRequest) messageAction;
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            String t = gl3.t(ep7.s1(i3).X1(Long.valueOf(ug7.B0(ug7Var.k))));
            if (tL_messageActionNoForwardsRequest.new_value) {
                if (ug7Var.S3()) {
                    V22 = on6.M0(2131744978, null);
                } else {
                    V22 = cm.V2(on6.a0(null, null, 2131744981, t));
                }
                spannableStringBuilder2.append(V22);
            } else {
                if (ug7Var.S3()) {
                    V2 = on6.M0(2131744967, null);
                } else {
                    V2 = cm.V2(on6.a0(null, null, 2131744970, t));
                }
                spannableStringBuilder2.append(V2);
            }
            if (tL_messageActionNoForwardsRequest.new_value) {
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(on6.M0(2131744988, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(on6.M0(2131744987, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(on6.M0(2131744986, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(on6.M0(2131744985, null)));
            } else {
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(on6.M0(2131744977, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(on6.M0(2131744976, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(on6.M0(2131744975, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(on6.M0(2131744974, null)));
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
            hb2 hb2Var = this.a;
            hb2Var.e0(f4, f5);
            float f6 = 4.0f;
            float M = cm.M(4.0f) + this.p;
            float f7 = 2.0f;
            float M2 = (this.n - cm.M(4.0f)) / 2.0f;
            int i4 = 0;
            while (i4 < arrayList.size()) {
                vq0 vq0Var = (vq0) arrayList.get(i4);
                float b = vq0Var.b();
                float M3 = (cm.M(f6) + M2) * i4;
                float f8 = M3 + M2;
                RectF rectF = this.t0;
                rectF.set(M3, M, f8, vq0Var.f + M);
                canvas.save();
                if (b != 1.0f) {
                    f = f6;
                    canvas.scale(b, b, rectF.centerX(), rectF.centerY());
                } else {
                    f = f6;
                }
                float[] fArr = this.p0;
                Arrays.fill(fArr, cm.M(Math.min(6.75f, hwa.U0)));
                if ((vq0Var.g & 9) == 9) {
                    float M4 = cm.M(hwa.U0);
                    fArr[7] = M4;
                    fArr[6] = M4;
                }
                if ((vq0Var.g & 10) == 10) {
                    float M5 = cm.M(hwa.U0);
                    fArr[5] = M5;
                    fArr[4] = M5;
                }
                this.q0.rewind();
                this.q0.addRoundRect(rectF, fArr, Path.Direction.CW);
                canvas.drawPath(this.q0, hb2Var.Q(1.0f, 1));
                canvas.save();
                canvas.clipPath(this.q0);
                w2a w2aVar = vq0Var.s;
                if (w2aVar != null) {
                    int i5 = (int) M;
                    w2aVar.setBounds((int) M3, i5, (int) f8, vq0Var.f + i5);
                    vq0Var.s.setAlpha(255);
                    vq0Var.s.draw(canvas);
                }
                canvas.restore();
                canvas.save();
                if (vq0Var.t != null) {
                    i = cm.M(26.0f);
                } else {
                    i = 0;
                }
                float j = vq0Var.h.j();
                if (vq0Var.t != null) {
                    i2 = cm.M(f);
                } else {
                    i2 = 0;
                }
                float f9 = i;
                float x = fr1.x(M2 - (j + i2), f9, f7, M3);
                Drawable drawable = vq0Var.t;
                if (drawable != null) {
                    int i6 = (int) x;
                    f2 = f7;
                    drawable.setBounds(i6, (int) (((vq0Var.f - cm.M(24.0f)) / f7) + M), cm.M(24.0f) + i6, cm.M(24.0f) + ((int) (((vq0Var.f - cm.M(24.0f)) / f2) + M)));
                    Drawable drawable2 = vq0Var.t;
                    if (vq0Var.m) {
                        i3 = 128;
                    } else {
                        i3 = 255;
                    }
                    drawable2.setAlpha(i3);
                    vq0Var.t.draw(canvas);
                    x += f9;
                } else {
                    f2 = f7;
                }
                vq0Var.h.p = Math.max(1, (((int) M2) - cm.M(15.0f)) - i);
                y2c y2cVar = vq0Var.h;
                float M6 = (cm.M(40.0f) / f2) + M;
                if (vq0Var.m) {
                    f3 = 0.5f;
                } else {
                    f3 = 1.0f;
                }
                y2cVar.f(canvas, x, M6, f3);
                canvas.restore();
                canvas.restore();
                i4++;
                f6 = f;
                f7 = f2;
            }
        }
    }

    @Override
    public final void r(Canvas canvas, ug7 ug7Var) {
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.g0;
        if (tL_messageActionStarGiftOnchainOffer != null && this.k0 != null && (tL_messageActionStarGiftOnchainOffer.gift instanceof TL_stars.TL_starGiftUnique)) {
            float M = this.u + this.w + cm.M(10.0f) + cm.M(1.9805f);
            float M2 = (this.v - cm.M(10.0f)) - cm.M(1.7f);
            int M3 = (int) ((M + cm.M(48.0f)) - cm.M(40.800003f));
            int i = (int) M2;
            this.k0.setBounds(M3 - cm.M(39.0f), i, M3, cm.M(42.6f) + i);
            this.k0.draw(canvas);
        }
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer2 = this.g0;
        hb2 hb2Var = this.a;
        if (tL_messageActionStarGiftOnchainOffer2 != null && this.h0 && this.i != null) {
            boolean W = W();
            boolean z = this.j0;
            if (W != z) {
                this.j0 = !z;
                hb2Var.post(new j18(this, this.i, (byte) 8));
            }
        }
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer3 = this.g0;
        if (tL_messageActionStarGiftOnchainOffer3 != null && this.h0 && this.i != null && this.H != null) {
            HashMap hashMap = r78.a;
            int i2 = tL_messageActionStarGiftOnchainOffer3.expires_at;
            int i3 = this.c;
            int max = Math.max(0, i2 - ConnectionsManager.getInstance(i3).getCurrentTime());
            int i4 = this.i0;
            if (max <= 0) {
                if (i4 != 0) {
                    this.i0 = 0;
                    this.h0 = r78.i(i3, this.g0);
                    hb2Var.post(new j18(this, this.i, (byte) 8));
                    return;
                }
                return;
            }
            if (max != i4) {
                this.i0 = max;
                this.H.a(this.H.c, this.g, X(r78.d(this.g0), this.g0));
            }
            hb2Var.postInvalidateDelayed(1016 - (System.currentTimeMillis() % 1000));
        }
    }

    @Override
    public final int t(ug7 ug7Var) {
        if (ug7Var.D == 33) {
            return cm.M(78.0f);
        }
        return 0;
    }

    @Override
    public final float w(ug7 ug7Var) {
        if (ug7Var.D == 35) {
            return 1.2f;
        }
        return 1.0f;
    }

    @Override
    public final float y() {
        if (this.g0 != null) {
            return this.a.T("paintChatActionText").getTextSize();
        }
        ug7 ug7Var = this.i;
        if (ug7Var != null && ug7Var.D == 35) {
            return cm.M(14.3f);
        }
        return super.y();
    }
}
