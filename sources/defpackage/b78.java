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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
public final class b78 extends s71 {
    public TLRPC.TL_messageActionStarGiftOnchainOffer g0;
    public boolean h0;
    public int i0;
    public boolean j0;
    public u85 k0;
    public final ArrayList l0;
    public re m0;
    public int n0;
    public final int[] o0;
    public final float[] p0;
    private final Path q0;
    private final Path r0;
    public final float[] s0;
    public final RectF t0;

    public b78(zg2 zg2Var, int i, krd krdVar) {
        super(zg2Var, i, krdVar);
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
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(an.K2(str, false, an.M(6.0f), -an.M(1.3f), 0.8f, 2131231204));
        spannableStringBuilder.insert(0, (CharSequence) "*");
        spannableStringBuilder.setSpan(new tl3(an.M(18.0f)), 0, 1, 33);
        if (Build.VERSION.SDK_INT >= 29) {
            tx1.p();
            spannableStringBuilder.setSpan(tx1.g(an.M(12.0f)), 0, spannableStringBuilder.length(), 33);
        }
        spannableStringBuilder.setSpan(new AlignmentSpan.Standard(Layout.Alignment.ALIGN_NORMAL), 0, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    @Override
    public final boolean A() {
        vh7 vh7Var = this.i;
        if (vh7Var != null && vh7Var.D == 33) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean B() {
        vh7 vh7Var;
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.g0;
        if ((tL_messageActionStarGiftOnchainOffer == null || tL_messageActionStarGiftOnchainOffer.buyer) && (vh7Var = this.i) != null && vh7Var.D == 33) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean D() {
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.g0;
        if (tL_messageActionStarGiftOnchainOffer != null && this.h0 && b98.l(this.c, tL_messageActionStarGiftOnchainOffer.offer_id)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean E(float f, float f2) {
        vh7 vh7Var = this.i;
        if (vh7Var != null && vh7Var.D == 33 && this.s.contains(f, f2)) {
            if (this.M == null || !this.t.contains(f, f2)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean F(vh7 vh7Var) {
        return true;
    }

    @Override
    public final void I(vh7 vh7Var, wn1 wn1Var) {
        e T;
        if (this.g0 == null) {
            return;
        }
        ac2 ac2Var = this.a;
        ac2Var.playSoundEffect(0);
        if (wn1Var != null) {
            T = wn1Var.y();
        } else {
            T = LaunchActivity.T();
        }
        if (T != null) {
            final x51 b0 = x51.b0(T);
            if (this.g0.buyer) {
                final Context context = ac2Var.getContext();
                int i1 = vh7Var.i1();
                final TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.g0;
                HashMap hashMap = b98.a;
                final long j = tL_messageActionStarGiftOnchainOffer.offer_id;
                if (b98.b(j)) {
                    ?? tLMethod = new TLMethod();
                    tLMethod.offer_msg_id = i1;
                    final int i = this.c;
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
                    oc ocVar = new oc((byte) 0);
                    final krd krdVar = this.d;
                    connectionsManager.sendRequestTyped(tLMethod, ocVar, new jhe() {
                        @Override
                        public final void a(Object obj, Object obj2) {
                            roc rocVar = (roc) obj;
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                            long j2 = j;
                            Context context2 = context;
                            int i2 = i;
                            krd krdVar2 = krdVar;
                            x51 x51Var = b0;
                            if (rocVar != null && rocVar.message != null) {
                                pe5 p = b98.p(context2, krdVar2, x51Var, i2, rocVar);
                                if (p == null) {
                                    b98.g(j2);
                                    return;
                                }
                                k68 k68Var = new k68(context2, i2, tL_messageActionStarGiftOnchainOffer, rocVar, p, krdVar2, x51Var);
                                int i3 = s88.y2;
                                boolean[] zArr = new boolean[1];
                                rn7 rn7Var = new rn7(zArr, r11, k68Var, (byte) 28);
                                an.i3(rn7Var, 5000L);
                                Runnable[] runnableArr = {c.F(i2).m(p, new o(zArr, rn7Var, k68Var, (byte) 24))};
                                return;
                            }
                            b98.g(j2);
                            u98.w(context2, i2, krdVar2, x51Var, tL_error, null);
                        }
                    });
                }
            } else {
                final Context context2 = ac2Var.getContext();
                final int i12 = vh7Var.i1();
                final TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer2 = this.g0;
                HashMap hashMap2 = b98.a;
                final long j2 = tL_messageActionStarGiftOnchainOffer2.offer_id;
                final int i2 = this.c;
                if (b98.k(i2, j2)) {
                    b98.r(b0);
                } else if (b98.b(j2)) {
                    ?? tLMethod2 = new TLMethod();
                    tLMethod2.offer_msg_id = i12;
                    ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(i2);
                    oc ocVar2 = new oc((byte) 0);
                    final krd krdVar2 = this.d;
                    connectionsManager2.sendRequestTyped(tLMethod2, ocVar2, new jhe() {
                        @Override
                        public final void a(Object obj, Object obj2) {
                            String str;
                            roc rocVar = (roc) obj;
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                            long j3 = j2;
                            Context context3 = context2;
                            krd krdVar3 = krdVar2;
                            int i3 = i2;
                            x51 x51Var = b0;
                            if (rocVar != null && rocVar.message != null) {
                                pe5 p = b98.p(context3, krdVar3, x51Var, i3, rocVar);
                                if (p == null) {
                                    b98.g(j3);
                                    return;
                                }
                                toc tocVar = rocVar.gasless_message;
                                if (tocVar != null) {
                                    try {
                                        pe5 a = pe5.a(tocVar);
                                        List list = a.g;
                                        if (list == null) {
                                            list = Collections.singletonList(a);
                                        }
                                        Iterator it = list.iterator();
                                        while (true) {
                                            if (!it.hasNext()) {
                                                break;
                                            } else if (((pe5) it.next()).e != 3) {
                                                a = null;
                                                break;
                                            }
                                        }
                                        p.f = a;
                                    } catch (Exception e) {
                                        mk4.g(e, true);
                                    }
                                }
                                TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer3 = tL_messageActionStarGiftOnchainOffer2;
                                TL_stars.StarGift starGift = tL_messageActionStarGiftOnchainOffer3.gift;
                                if (starGift != null) {
                                    str = u98.j(starGift);
                                } else {
                                    str = "";
                                }
                                s88 s88Var = new s88(context3, i3, tL_messageActionStarGiftOnchainOffer3.gift, krdVar3);
                                s88Var.c1(an.X2(qo6.a0(null, null, 2131749430, str, u98.n(tL_messageActionStarGiftOnchainOffer3.amount))), qo6.M0(2131749429, null));
                                String M0 = qo6.M0(2131749396, null);
                                SpannableStringBuilder o = u98.o(tL_messageActionStarGiftOnchainOffer3.amount);
                                wmd wmdVar = s88Var.X1;
                                wmdVar.g(M0, o, null, null);
                                u98.c(s88Var, tL_messageActionStarGiftOnchainOffer3.amount, tL_messageActionStarGiftOnchainOffer3.fee_bps, krdVar3);
                                TL_stars.StarGift starGift2 = tL_messageActionStarGiftOnchainOffer3.gift;
                                if (starGift2 != null) {
                                    u98.b(s88Var, starGift2);
                                    if (tL_messageActionStarGiftOnchainOffer3.gift.availability_total > 0) {
                                        wmdVar.g(qo6.M0(2131750180, null), qo6.H(',', "Gift2QuantityIssued1", tL_messageActionStarGiftOnchainOffer3.gift.availability_issued).concat(qo6.H(',', "Gift2QuantityIssued2", tL_messageActionStarGiftOnchainOffer3.gift.availability_total)), null, null);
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
                                b98.j(j4, Long.MAX_VALUE);
                                s88Var.setOnDismissListener(new u88(zArr, j4, (byte) 1));
                                s88Var.u2.setVisibility(0);
                                String M02 = qo6.M0(2131749466, null);
                                b21 b21Var = new b21(context3, i3, i12, tL_messageActionStarGiftOnchainOffer3, krdVar3, s88Var);
                                z71 z71Var = s88Var.a2;
                                z71Var.i(M02, false, true);
                                z71Var.setOnClickListener(new j46(s88Var, b21Var, (byte) 16));
                                w07 w07Var = new w07((byte) 7);
                                s88Var.l2 = tL_messageActionStarGiftOnchainOffer3.expires_at - 10;
                                s88Var.m2 = w07Var;
                                s88Var.X0();
                                s88Var.Z0(qo6.M0(2131749433, null));
                                s88Var.o2 = 2131749476;
                                s88Var.a1(p);
                                String str2 = str;
                                s88Var.Y0(new zk7(zArr, j4, i3, str2, (byte) 15), new hw0(str2, j4, i3, tL_messageActionStarGiftOnchainOffer3), new t88(context3, i3, krdVar3, s88Var, (byte) 0));
                                s88Var.show();
                                return;
                            }
                            b98.g(j3);
                            if (tL_error != null && "STARGIFT_ONCHAIN_SALE_ACTIVE".equals(tL_error.text)) {
                                u98.u(context3, krdVar3, qo6.M0(2131749414, null), null);
                            } else {
                                u98.w(context3, i3, krdVar3, x51Var, tL_error, null);
                            }
                        }
                    });
                }
            }
        }
        ac2Var.invalidate();
    }

    @Override
    public final boolean J(float f, float f2, MotionEvent motionEvent) {
        int i;
        ct0 ct0Var;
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
        TLObject O0;
        boolean z;
        String a0;
        krd krdVar;
        int i5;
        SpannableStringBuilder X2;
        boolean z2;
        int i6;
        e eVar4;
        ArrayList arrayList = this.l0;
        if (!arrayList.isEmpty()) {
            float f4 = 4.0f;
            float M = an.M(4.0f) + this.p;
            float M2 = (this.n - an.M(4.0f)) / 2.0f;
            int action = motionEvent.getAction();
            krd krdVar2 = this.d;
            int i7 = -1;
            ac2 ac2Var = this.a;
            if (action == 0) {
                this.n0 = -1;
                int i8 = 0;
                while (i8 < arrayList.size()) {
                    qr0 qr0Var = (qr0) arrayList.get(i8);
                    float M3 = (an.M(f4) + M2) * i8;
                    RectF rectF = an.P;
                    rectF.set(M3, M, M3 + M2, qr0Var.f + M);
                    if (rectF.contains(f, f2)) {
                        this.n0 = i8;
                        ac2Var.V();
                        if (qr0Var.s == null) {
                            e4a W = ord.W(ord.u0(ord.Yc, krdVar2), 6, 6);
                            qr0Var.s = W;
                            W.setCallback(ac2Var);
                        }
                        qr0Var.s.setHotspot(f, f2);
                        qr0Var.s.setState(this.o0);
                        qr0Var.c(!qr0Var.m);
                        return true;
                    }
                    i8++;
                    f4 = 4.0f;
                }
                return false;
            } else if (motionEvent.getAction() == 1) {
                if (this.n0 != -1) {
                    ac2Var.playSoundEffect(0);
                    qr0 qr0Var2 = (qr0) arrayList.get(this.n0);
                    e4a e4aVar = qr0Var2.s;
                    if (e4aVar != null) {
                        e4aVar.setState(StateSet.NOTHING);
                    }
                    qr0Var2.c(false);
                    if (ac2Var.getDelegate() != null && !qr0Var2.m && (ct0Var = qr0Var2.j) != null) {
                        final vh7 vh7Var = this.i;
                        if (vh7Var != null) {
                            wn1 delegate = ac2Var.getDelegate();
                            byte b = ct0Var.a;
                            if (b == 5) {
                                if (delegate != null) {
                                    eVar4 = delegate.y();
                                } else {
                                    eVar4 = null;
                                }
                                if (eVar4 != null) {
                                    dl.s0(eVar4, qo6.M0(2131749555, null), an.X2(qo6.a0(null, null, 2131749556, dm3.s(vh7.E0(vh7Var.k)))), qo6.M0(2131749557, null), true, new rn7(this, vh7Var, eVar4, (byte) 26));
                                }
                            } else if (b == 6) {
                                TLRPC.Message message3 = vh7Var.k;
                                if (message3 != null) {
                                    TLRPC.MessageAction messageAction = message3.action;
                                    if (messageAction instanceof TLRPC.TL_messageActionStarGiftPurchaseOffer) {
                                        TLRPC.TL_messageActionStarGiftPurchaseOffer tL_messageActionStarGiftPurchaseOffer = (TLRPC.TL_messageActionStarGiftPurchaseOffer) messageAction;
                                        e R = LaunchActivity.R();
                                        Context context = ac2Var.getContext();
                                        long E0 = vh7.E0(vh7Var.k);
                                        int i1 = vh7Var.i1();
                                        int[] iArr = o75.F1;
                                        hl n = hl.n(tL_messageActionStarGiftPurchaseOffer.price);
                                        il ilVar = n.a;
                                        int i9 = this.c;
                                        il ilVar2 = il.a;
                                        if (ilVar == ilVar2) {
                                            f3 = kq7.w1(i9).r4.m.f();
                                        } else {
                                            f3 = kq7.w1(i9).r4.n.f();
                                        }
                                        hl j3 = hl.j((n.b * f3) / 1000, ilVar);
                                        TL_stars.StarGift starGift = tL_messageActionStarGiftPurchaseOffer.gift;
                                        StringBuilder sb = new StringBuilder();
                                        sb.append(starGift.title);
                                        sb.append(" #");
                                        String l = qz6.l(starGift.num, ',', sb);
                                        if (E0 >= 0) {
                                            j = 0;
                                            O0 = kq7.w1(i9).b2(Long.valueOf(E0));
                                            j2 = E0;
                                            i4 = i1;
                                            eVar3 = R;
                                        } else {
                                            j = 0;
                                            j2 = E0;
                                            i4 = i1;
                                            eVar3 = R;
                                            O0 = kq7.w1(i9).O0(Long.valueOf(-j2));
                                        }
                                        TLObject tLObject = O0;
                                        String d = n.d();
                                        String d2 = j3.d();
                                        if (ilVar == il.b) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        LinearLayout j4 = de9.j(context, 1);
                                        boolean z3 = z;
                                        j4.addView(new hdb(context, starGift, tLObject), tzg.t(-1, -2, 48, 0, -4, 0, 0));
                                        TextView textView = new TextView(context);
                                        qsd.X(textView, ord.d5, krdVar2);
                                        textView.setTextSize(1, 16.0f);
                                        if (ilVar == ilVar2) {
                                            a0 = qo6.a0(null, null, 2131749533, d, dm3.s(j2), l, d2);
                                        } else {
                                            a0 = qo6.a0(null, null, 2131749532, d, dm3.s(j2), l, d2);
                                        }
                                        textView.setText(an.X2(a0));
                                        j4.addView(textView, tzg.t(-1, -2, 48, 24, 4, 24, 4));
                                        FrameLayout frameLayout = new FrameLayout(context);
                                        frameLayout.setClipChildren(false);
                                        frameLayout.setClipToPadding(false);
                                        wmd wmdVar = new wmd(context, krdVar2);
                                        frameLayout.addView(wmdVar, tzg.e(-1, -1, 119));
                                        geb.W0(wmdVar, sgb.i(starGift.attributes, TL_stars.starGiftAttributeModel.class));
                                        geb.W0(wmdVar, sgb.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class));
                                        geb.W0(wmdVar, sgb.i(starGift.attributes, TL_stars.starGiftAttributePattern.class));
                                        j4.addView(frameLayout, tzg.t(-1, -2, 48, 23, 16, 23, 4));
                                        hl k = hl.k(starGift.value_usd_amount / Math.pow(10.0d, vk0.h().g("USD")), ilVar);
                                        if (k.c() > 0.0d && starGift.value_usd_amount > j) {
                                            krdVar = krdVar2;
                                            if (k.b >= j3.b) {
                                                int round = (int) Math.round((1.0d - (j3.c() / k.c())) * 100.0d);
                                                X2 = an.X2(qo6.a0(null, null, 2131749582, xr1.o(round, "%"), starGift.title));
                                                if (round > 10) {
                                                    z2 = true;
                                                } else {
                                                    z2 = false;
                                                }
                                                i5 = 1;
                                            } else {
                                                i5 = 1;
                                                X2 = an.X2(qo6.a0(null, null, 2131749585, xr1.o((int) Math.round(((j3.c() / k.c()) - 1.0d) * 100.0d), "%"), starGift.title));
                                                z2 = false;
                                            }
                                            TextView textView2 = new TextView(context);
                                            textView2.setTextSize(i5, 13.0f);
                                            textView2.setGravity(17);
                                            textView2.setText(X2);
                                            if (z2) {
                                                i6 = ord.j7;
                                            } else {
                                                i6 = ord.s6;
                                            }
                                            qsd.X(textView2, i6, krdVar);
                                            j4.addView(textView2, tzg.t(-1, -2, 49, 40, 12, 40, 9));
                                        } else {
                                            krdVar = krdVar2;
                                        }
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar, context);
                                        alertDialog$Builder.n(j4);
                                        alertDialog$Builder.j(wib.d1(qo6.a0(null, null, 2131749550, d2), z3), new my3(i4, i9, eVar3));
                                        alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                                        alertDialog$Builder.a.show();
                                    }
                                }
                            } else {
                                int i10 = 2131744930;
                                if (b == 7) {
                                    if (delegate != null) {
                                        eVar2 = delegate.y();
                                    } else {
                                        eVar2 = null;
                                    }
                                    if (eVar2 != null && (message2 = vh7Var.k) != null) {
                                        TLRPC.MessageAction messageAction2 = message2.action;
                                        if (messageAction2 instanceof TLRPC.TL_messageActionNoForwardsRequest) {
                                            final TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest = (TLRPC.TL_messageActionNoForwardsRequest) messageAction2;
                                            if (tL_messageActionNoForwardsRequest.prev_value) {
                                                i10 = 2131744941;
                                            }
                                            String M0 = qo6.M0(i10, null);
                                            if (tL_messageActionNoForwardsRequest.prev_value) {
                                                i3 = 2131744942;
                                            } else {
                                                i3 = 2131744931;
                                            }
                                            dl.s0(eVar2, M0, qo6.M0(i3, null), qo6.M0(2131744947, null), false, new Runnable(this) {
                                                public final b78 b;

                                                {
                                                    this.b = this;
                                                }

                                                @Override
                                                public final void run() {
                                                    byte b2 = r4;
                                                    TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest2 = tL_messageActionNoForwardsRequest;
                                                    vh7 vh7Var2 = vh7Var;
                                                    b78 b78Var = this.b;
                                                    switch (b2) {
                                                        case 0:
                                                            kq7.w1(b78Var.c).y5(vh7.E0(vh7Var2.k), vh7Var2.i1(), tL_messageActionNoForwardsRequest2.prev_value, null);
                                                            return;
                                                        default:
                                                            kq7.w1(b78Var.c).y5(vh7.E0(vh7Var2.k), vh7Var2.i1(), tL_messageActionNoForwardsRequest2.new_value, null);
                                                            return;
                                                    }
                                                }
                                            });
                                        }
                                    }
                                } else if (b == 8) {
                                    if (delegate != null) {
                                        eVar = delegate.y();
                                    } else {
                                        eVar = null;
                                    }
                                    if (eVar != null && (message = vh7Var.k) != null) {
                                        TLRPC.MessageAction messageAction3 = message.action;
                                        if (messageAction3 instanceof TLRPC.TL_messageActionNoForwardsRequest) {
                                            final TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest2 = (TLRPC.TL_messageActionNoForwardsRequest) messageAction3;
                                            if (tL_messageActionNoForwardsRequest2.new_value) {
                                                i10 = 2131744941;
                                            }
                                            String M02 = qo6.M0(i10, null);
                                            if (tL_messageActionNoForwardsRequest2.new_value) {
                                                i2 = 2131744940;
                                            } else {
                                                i2 = 2131744929;
                                            }
                                            dl.s0(eVar, M02, qo6.M0(i2, null), qo6.M0(2131744947, null), false, new Runnable(this) {
                                                public final b78 b;

                                                {
                                                    this.b = this;
                                                }

                                                @Override
                                                public final void run() {
                                                    byte b2 = r4;
                                                    TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest22 = tL_messageActionNoForwardsRequest2;
                                                    vh7 vh7Var2 = vh7Var;
                                                    b78 b78Var = this.b;
                                                    switch (b2) {
                                                        case 0:
                                                            kq7.w1(b78Var.c).y5(vh7.E0(vh7Var2.k), vh7Var2.i1(), tL_messageActionNoForwardsRequest22.prev_value, null);
                                                            return;
                                                        default:
                                                            kq7.w1(b78Var.c).y5(vh7.E0(vh7Var2.k), vh7Var2.i1(), tL_messageActionNoForwardsRequest22.new_value, null);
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
                    ac2Var.V();
                    return false;
                }
                return false;
            } else if (motionEvent.getAction() == 3 && (i = this.n0) != -1) {
                qr0 qr0Var3 = (qr0) arrayList.get(i);
                e4a e4aVar2 = qr0Var3.s;
                if (e4aVar2 != null) {
                    e4aVar2.setState(StateSet.NOTHING);
                }
                qr0Var3.c(false);
                this.n0 = -1;
                ac2Var.V();
                return false;
            } else {
                return false;
            }
        }
        return false;
    }

    @Override
    public final void K(vh7 vh7Var, wn1 wn1Var) {
        TLRPC.Message message;
        TL_stars.StarGift starGift;
        int i = vh7Var.D;
        ac2 ac2Var = this.a;
        if (i == 33) {
            vh7 vh7Var2 = this.i;
            if (vh7Var2 != null && (message = vh7Var2.k) != null) {
                TLRPC.MessageAction messageAction = message.action;
                if (messageAction instanceof TLRPC.TL_messageActionStarGiftOnchainOffer) {
                    starGift = ((TLRPC.TL_messageActionStarGiftOnchainOffer) messageAction).gift;
                } else if (messageAction instanceof TLRPC.TL_messageActionStarGiftPurchaseOffer) {
                    starGift = ((TLRPC.TL_messageActionStarGiftPurchaseOffer) messageAction).gift;
                } else {
                    return;
                }
                if ((starGift instanceof TL_stars.TL_starGiftUnique) && !TextUtils.isEmpty(starGift.slug)) {
                    ac2Var.playSoundEffect(0);
                    geb gebVar = new geb(ac2Var.getContext(), this.c, 0L, this.d, null);
                    gebVar.m2(starGift.slug, (TL_stars.TL_starGiftUnique) starGift, null);
                    gebVar.show();
                }
            }
        } else if (wn1Var != null) {
            wn1Var.p(ac2Var);
            ac2Var.playSoundEffect(0);
        }
    }

    @Override
    public final void P(defpackage.vh7 r20, boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b78.P(vh7, boolean):void");
    }

    @Override
    public final void T(vh7 vh7Var) {
        if (vh7Var.D == 33) {
            this.n = Math.min(this.n, an.M(220.0f));
            this.o = an.M(78.0f);
        }
    }

    public final boolean W() {
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.g0;
        if (tL_messageActionStarGiftOnchainOffer != null && this.h0) {
            long j = tL_messageActionStarGiftOnchainOffer.offer_id;
            Long l = (Long) b98.a.get(Long.valueOf(j));
            if (l == null || l.longValue() <= SystemClock.elapsedRealtime() || !b98.b.contains(Long.valueOf(j))) {
                int i = this.c;
                if (b98.k(i, j) || b98.m(i, j)) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final CharSequence X(SpannableStringBuilder spannableStringBuilder, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer) {
        HashMap hashMap = b98.a;
        CharSequence charSequence = null;
        if (tL_messageActionStarGiftOnchainOffer.settled && !tL_messageActionStarGiftOnchainOffer.accepted) {
            charSequence = qo6.M0(2131749420, null);
        } else if (!tL_messageActionStarGiftOnchainOffer.accepted && !tL_messageActionStarGiftOnchainOffer.declined) {
            if (tL_messageActionStarGiftOnchainOffer.cancelled) {
                charSequence = qo6.M0(2131749419, null);
            } else if (tL_messageActionStarGiftOnchainOffer.cancelling) {
                charSequence = qo6.M0(2131749424, null);
            } else {
                int max = Math.max(0, tL_messageActionStarGiftOnchainOffer.expires_at - ConnectionsManager.getInstance(this.c).getCurrentTime());
                charSequence = tL_messageActionStarGiftOnchainOffer.expired ? qo6.M0(2131749422, null) : max == 0 ? qo6.M0(2131749421, null) : an.X2(qo6.a0(null, null, 2131749458, String.format(Locale.US, "%02d:%02d:%02d", Integer.valueOf(max / 3600), Integer.valueOf((max / 60) % 60), Integer.valueOf(max % 60))));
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
            i = an.M(44.0f);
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
        Arrays.fill(fArr, an.M(16.0f));
        float M = an.M(6.0f);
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
        CharSequence X2;
        CharSequence X22;
        int i;
        String G;
        int i2;
        boolean z;
        vh7 vh7Var = this.i;
        TLRPC.MessageAction messageAction = vh7Var.k.action;
        boolean z2 = messageAction instanceof TLRPC.TL_messageActionStarGiftOnchainOffer;
        int i3 = this.c;
        String str = null;
        if (z2) {
            TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) messageAction;
            HashMap hashMap = b98.a;
            this.i0 = Math.max(0, tL_messageActionStarGiftOnchainOffer.expires_at - ConnectionsManager.getInstance(i3).getCurrentTime());
            boolean W = W();
            this.j0 = W;
            if (this.h0) {
                if (W) {
                    str = qo6.M0(2131748418, null);
                } else {
                    if (tL_messageActionStarGiftOnchainOffer.buyer) {
                        i2 = 2131749413;
                    } else {
                        i2 = 2131749439;
                    }
                    str = qo6.M0(i2, null);
                }
            }
            CharSequence charSequence2 = str;
            CharSequence X = X(b98.d(tL_messageActionStarGiftOnchainOffer), tL_messageActionStarGiftOnchainOffer);
            int i4 = this.n;
            if (this.h0 && !tL_messageActionStarGiftOnchainOffer.buyer) {
                z = true;
            } else {
                z = false;
            }
            n(null, null, X, false, charSequence2, 11, null, i4, z);
            return;
        }
        int i5 = vh7Var.D;
        if (i5 == 33) {
            TLRPC.TL_messageActionStarGiftPurchaseOffer tL_messageActionStarGiftPurchaseOffer = (TLRPC.TL_messageActionStarGiftPurchaseOffer) messageAction;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "\n\n");
            if (tL_messageActionStarGiftPurchaseOffer.accepted) {
                spannableStringBuilder.append((CharSequence) an.X2(qo6.M0(2131749543, null)));
            } else if (tL_messageActionStarGiftPurchaseOffer.declined) {
                spannableStringBuilder.append((CharSequence) an.X2(qo6.M0(2131749540, null)));
            } else {
                int max = Math.max(0, tL_messageActionStarGiftPurchaseOffer.expires_at - ConnectionsManager.getInstance(i3).getCurrentTime());
                if (max == 0) {
                    spannableStringBuilder.append((CharSequence) an.X2(qo6.M0(2131749542, null)));
                } else {
                    int i6 = max / 60;
                    if (max / 3600 > 0) {
                        G = qo6.G(i, "ShortHoursAgo", new Object[0]) + " " + qo6.G(i6 % 60, "ShortMinutesAgo", new Object[0]);
                    } else {
                        G = qo6.G(i6, "ShortMinutesAgo", new Object[0]);
                    }
                    if (G.endsWith(".")) {
                        G = sw2.n(1, 0, G);
                    }
                    qz6.u(null, null, 2131749541, new Object[]{G}, spannableStringBuilder);
                }
            }
            n(null, null, spannableStringBuilder, false, null, 11, null, this.n, false);
        } else if (i5 == 34) {
            n(null, null, charSequence, false, null, 11, null, this.n, false);
        } else if (i5 == 35) {
            TLRPC.TL_messageActionNoForwardsRequest tL_messageActionNoForwardsRequest = (TLRPC.TL_messageActionNoForwardsRequest) messageAction;
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            String t = dm3.t(kq7.w1(i3).b2(Long.valueOf(vh7.E0(vh7Var.k))));
            if (tL_messageActionNoForwardsRequest.new_value) {
                if (vh7Var.Z3()) {
                    X22 = qo6.M0(2131744936, null);
                } else {
                    X22 = an.X2(qo6.a0(null, null, 2131744939, t));
                }
                spannableStringBuilder2.append(X22);
            } else {
                if (vh7Var.Z3()) {
                    X2 = qo6.M0(2131744925, null);
                } else {
                    X2 = an.X2(qo6.a0(null, null, 2131744928, t));
                }
                spannableStringBuilder2.append(X2);
            }
            if (tL_messageActionNoForwardsRequest.new_value) {
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(qo6.M0(2131744946, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(qo6.M0(2131744945, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(qo6.M0(2131744944, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(qo6.M0(2131744943, null)));
            } else {
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(qo6.M0(2131744935, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(qo6.M0(2131744934, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(qo6.M0(2131744933, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(qo6.M0(2131744932, null)));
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
            ac2 ac2Var = this.a;
            ac2Var.d0(f4, f5);
            float f6 = 4.0f;
            float M = an.M(4.0f) + this.p;
            float f7 = 2.0f;
            float M2 = (this.n - an.M(4.0f)) / 2.0f;
            int i4 = 0;
            while (i4 < arrayList.size()) {
                qr0 qr0Var = (qr0) arrayList.get(i4);
                float b = qr0Var.b();
                float M3 = (an.M(f6) + M2) * i4;
                float f8 = M3 + M2;
                RectF rectF = this.t0;
                rectF.set(M3, M, f8, qr0Var.f + M);
                canvas.save();
                if (b != 1.0f) {
                    f = f6;
                    canvas.scale(b, b, rectF.centerX(), rectF.centerY());
                } else {
                    f = f6;
                }
                float[] fArr = this.p0;
                Arrays.fill(fArr, an.M(Math.min(6.75f, pxa.U0)));
                if ((qr0Var.g & 9) == 9) {
                    float M4 = an.M(pxa.U0);
                    fArr[7] = M4;
                    fArr[6] = M4;
                }
                if ((qr0Var.g & 10) == 10) {
                    float M5 = an.M(pxa.U0);
                    fArr[5] = M5;
                    fArr[4] = M5;
                }
                this.q0.rewind();
                this.q0.addRoundRect(rectF, fArr, Path.Direction.CW);
                canvas.drawPath(this.q0, ac2Var.M(1.0f, 1));
                canvas.save();
                canvas.clipPath(this.q0);
                e4a e4aVar = qr0Var.s;
                if (e4aVar != null) {
                    int i5 = (int) M;
                    e4aVar.setBounds((int) M3, i5, (int) f8, qr0Var.f + i5);
                    qr0Var.s.setAlpha(255);
                    qr0Var.s.draw(canvas);
                }
                canvas.restore();
                canvas.save();
                if (qr0Var.t != null) {
                    i = an.M(26.0f);
                } else {
                    i = 0;
                }
                float j = qr0Var.h.j();
                if (qr0Var.t != null) {
                    i2 = an.M(f);
                } else {
                    i2 = 0;
                }
                float f9 = i;
                float x = xr1.x(M2 - (j + i2), f9, f7, M3);
                Drawable drawable = qr0Var.t;
                if (drawable != null) {
                    int i6 = (int) x;
                    f2 = f7;
                    drawable.setBounds(i6, (int) (((qr0Var.f - an.M(24.0f)) / f7) + M), an.M(24.0f) + i6, an.M(24.0f) + ((int) (((qr0Var.f - an.M(24.0f)) / f2) + M)));
                    Drawable drawable2 = qr0Var.t;
                    if (qr0Var.m) {
                        i3 = 128;
                    } else {
                        i3 = 255;
                    }
                    drawable2.setAlpha(i3);
                    qr0Var.t.draw(canvas);
                    x += f9;
                } else {
                    f2 = f7;
                }
                qr0Var.h.p = Math.max(1, (((int) M2) - an.M(15.0f)) - i);
                eod eodVar = qr0Var.h;
                float M6 = (an.M(40.0f) / f2) + M;
                if (qr0Var.m) {
                    f3 = 0.5f;
                } else {
                    f3 = 1.0f;
                }
                eodVar.f(canvas, x, M6, f3);
                canvas.restore();
                canvas.restore();
                i4++;
                f6 = f;
                f7 = f2;
            }
        }
    }

    @Override
    public final void r(Canvas canvas, vh7 vh7Var) {
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = this.g0;
        if (tL_messageActionStarGiftOnchainOffer != null && this.k0 != null && (tL_messageActionStarGiftOnchainOffer.gift instanceof TL_stars.TL_starGiftUnique)) {
            float M = this.u + this.w + an.M(10.0f) + an.M(1.9805f);
            float M2 = (this.v - an.M(10.0f)) - an.M(1.7f);
            int M3 = (int) ((M + an.M(48.0f)) - an.M(40.800003f));
            int i = (int) M2;
            this.k0.setBounds(M3 - an.M(39.0f), i, M3, an.M(42.6f) + i);
            this.k0.draw(canvas);
        }
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer2 = this.g0;
        ac2 ac2Var = this.a;
        if (tL_messageActionStarGiftOnchainOffer2 != null && this.h0 && this.i != null) {
            boolean W = W();
            boolean z = this.j0;
            if (W != z) {
                this.j0 = !z;
                ac2Var.post(new y18(this, this.i, (byte) 11));
            }
        }
        TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer3 = this.g0;
        if (tL_messageActionStarGiftOnchainOffer3 != null && this.h0 && this.i != null && this.H != null) {
            HashMap hashMap = b98.a;
            int i2 = tL_messageActionStarGiftOnchainOffer3.expires_at;
            int i3 = this.c;
            int max = Math.max(0, i2 - ConnectionsManager.getInstance(i3).getCurrentTime());
            int i4 = this.i0;
            if (max <= 0) {
                if (i4 != 0) {
                    this.i0 = 0;
                    this.h0 = b98.i(i3, this.g0);
                    ac2Var.post(new y18(this, this.i, (byte) 11));
                    return;
                }
                return;
            }
            if (max != i4) {
                this.i0 = max;
                this.H.a(this.H.c, this.g, X(b98.d(this.g0), this.g0));
            }
            ac2Var.postInvalidateDelayed(1016 - (System.currentTimeMillis() % 1000));
        }
    }

    @Override
    public final int t(vh7 vh7Var) {
        if (vh7Var.D == 33) {
            return an.M(78.0f);
        }
        return 0;
    }

    @Override
    public final float w(vh7 vh7Var) {
        if (vh7Var.D == 35) {
            return 1.2f;
        }
        return 1.0f;
    }

    @Override
    public final float y() {
        if (this.g0 != null) {
            return this.a.Q("paintChatActionText").getTextSize();
        }
        vh7 vh7Var = this.i;
        if (vh7Var != null && vh7Var.D == 35) {
            return an.M(14.3f);
        }
        return super.y();
    }
}
