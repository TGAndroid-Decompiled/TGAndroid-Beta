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
public final class uz7 extends o61 {
    public dec g0;
    public boolean h0;
    public int i0;
    public boolean j0;
    public t45 k0;
    public final ArrayList l0;
    public ne m0;
    public int n0;
    public final int[] o0;
    public final float[] p0;
    private final Path q0;
    private final Path r0;
    public final float[] s0;
    public final RectF t0;

    public uz7(qe2 qe2Var, int i, wie wieVar) {
        super(qe2Var, i, wieVar);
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
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(nm.K2(str, false, nm.M(6.0f), -nm.M(1.3f), 0.8f, 2131231204));
        spannableStringBuilder.insert(0, (CharSequence) "*");
        spannableStringBuilder.setSpan(new vi3(nm.M(18.0f)), 0, 1, 33);
        if (Build.VERSION.SDK_INT >= 29) {
            aw1.p();
            spannableStringBuilder.setSpan(aw1.g(nm.M(12.0f)), 0, spannableStringBuilder.length(), 33);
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
        dec decVar = this.g0;
        if ((decVar == null || decVar.buyer) && (xa7Var = this.i) != null && xa7Var.D == 33) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean D() {
        dec decVar = this.g0;
        if (decVar != null && this.h0 && l18.l(this.c, decVar.offer_id)) {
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
    public final void I(xa7 xa7Var, lm1 lm1Var) {
        e T;
        if (this.g0 == null) {
            return;
        }
        y92 y92Var = this.a;
        y92Var.playSoundEffect(0);
        if (lm1Var != null) {
            T = lm1Var.B();
        } else {
            T = LaunchActivity.T();
        }
        if (T != null) {
            final u41 b0 = u41.b0(T);
            if (this.g0.buyer) {
                final Context context = y92Var.getContext();
                int j1 = xa7Var.j1();
                final dec decVar = this.g0;
                HashMap hashMap = l18.a;
                final long j = decVar.offer_id;
                if (l18.b(j)) {
                    ?? tLMethod = new TLMethod();
                    tLMethod.offer_msg_id = j1;
                    final int i = this.c;
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
                    lc lcVar = new lc((byte) 0);
                    final wie wieVar = this.d;
                    connectionsManager.sendRequestTyped(tLMethod, lcVar, new w7f() {
                        @Override
                        public final void a(Object obj, Object obj2) {
                            sfd sfdVar = (sfd) obj;
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                            long j2 = j;
                            Context context2 = context;
                            int i2 = i;
                            wie wieVar2 = wieVar;
                            u41 u41Var = b0;
                            if (sfdVar != null && sfdVar.message != null) {
                                ma5 p = l18.p(context2, wieVar2, u41Var, i2, sfdVar);
                                if (p == null) {
                                    l18.g(j2);
                                    return;
                                }
                                ez7 ez7Var = new ez7(context2, i2, decVar, sfdVar, p, wieVar2, u41Var);
                                int i3 = c18.y2;
                                boolean[] zArr = new boolean[1];
                                jg7 jg7Var = new jg7(zArr, r11, ez7Var, (byte) 27);
                                nm.i3(jg7Var, 5000L);
                                Runnable[] runnableArr = {c.F(i2).m(p, new p(zArr, jg7Var, ez7Var, (byte) 24))};
                                return;
                            }
                            l18.g(j2);
                            d28.w(context2, i2, wieVar2, u41Var, tL_error, null);
                        }
                    });
                }
            } else {
                final Context context2 = y92Var.getContext();
                final int j12 = xa7Var.j1();
                final dec decVar2 = this.g0;
                HashMap hashMap2 = l18.a;
                final long j2 = decVar2.offer_id;
                final int i2 = this.c;
                if (l18.k(i2, j2)) {
                    l18.r(b0);
                } else if (l18.b(j2)) {
                    ?? tLMethod2 = new TLMethod();
                    tLMethod2.offer_msg_id = j12;
                    ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(i2);
                    lc lcVar2 = new lc((byte) 0);
                    final wie wieVar2 = this.d;
                    connectionsManager2.sendRequestTyped(tLMethod2, lcVar2, new w7f() {
                        @Override
                        public final void a(Object obj, Object obj2) {
                            String str;
                            sfd sfdVar = (sfd) obj;
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                            long j3 = j2;
                            Context context3 = context2;
                            wie wieVar3 = wieVar2;
                            int i3 = i2;
                            u41 u41Var = b0;
                            if (sfdVar != null && sfdVar.message != null) {
                                ma5 p = l18.p(context3, wieVar3, u41Var, i3, sfdVar);
                                if (p == null) {
                                    l18.g(j3);
                                    return;
                                }
                                ufd ufdVar = sfdVar.gasless_message;
                                if (ufdVar != null) {
                                    try {
                                        ma5 a = ma5.a(ufdVar);
                                        List list = a.g;
                                        if (list == null) {
                                            list = Collections.singletonList(a);
                                        }
                                        Iterator it = list.iterator();
                                        while (true) {
                                            if (!it.hasNext()) {
                                                break;
                                            } else if (((ma5) it.next()).e != 3) {
                                                a = null;
                                                break;
                                            }
                                        }
                                        p.f = a;
                                    } catch (Exception e) {
                                        tg4.g(e, true);
                                    }
                                }
                                dec decVar3 = decVar2;
                                TL_stars.StarGift starGift = decVar3.gift;
                                if (starGift != null) {
                                    str = d28.j(starGift);
                                } else {
                                    str = "";
                                }
                                c18 c18Var = new c18(context3, i3, decVar3.gift, wieVar3);
                                c18Var.c1(nm.X2(ki6.a0(null, null, 2131749430, str, d28.n(decVar3.amount))), ki6.M0(2131749429, null));
                                String M0 = ki6.M0(2131749396, null);
                                SpannableStringBuilder o = d28.o(decVar3.amount);
                                nee neeVar = c18Var.X1;
                                neeVar.g(M0, o, null, null);
                                d28.c(c18Var, decVar3.amount, decVar3.fee_bps, wieVar3);
                                TL_stars.StarGift starGift2 = decVar3.gift;
                                if (starGift2 != null) {
                                    d28.b(c18Var, starGift2);
                                    if (decVar3.gift.availability_total > 0) {
                                        neeVar.g(ki6.M0(2131750180, null), ki6.H(',', "Gift2QuantityIssued1", decVar3.gift.availability_issued).concat(ki6.H(',', "Gift2QuantityIssued2", decVar3.gift.availability_total)), null, null);
                                    }
                                }
                                TL_wallet.walletOnchainGiftActionOfferAccept walletonchaingiftactionofferaccept = new TL_wallet.walletOnchainGiftActionOfferAccept();
                                walletonchaingiftactionofferaccept.offer_address = decVar3.offer_address;
                                walletonchaingiftactionofferaccept.price = decVar3.amount;
                                TL_stars.StarGift starGift3 = decVar3.gift;
                                p.h = walletonchaingiftactionofferaccept;
                                p.i = starGift3;
                                long j4 = decVar3.offer_id;
                                boolean[] zArr = new boolean[1];
                                l18.j(j4, Long.MAX_VALUE);
                                c18Var.setOnDismissListener(new g18(zArr, j4, (byte) 1));
                                c18Var.u2.setVisibility(0);
                                String M02 = ki6.M0(2131749466, null);
                                z01 z01Var = new z01(context3, i3, j12, decVar3, wieVar3, c18Var);
                                v61 v61Var = c18Var.a2;
                                v61Var.i(M02, false, true);
                                v61Var.setOnClickListener(new vy5(c18Var, z01Var, (byte) 16));
                                yt6 yt6Var = new yt6((byte) 7);
                                c18Var.l2 = decVar3.expires_at - 10;
                                c18Var.m2 = yt6Var;
                                c18Var.X0();
                                c18Var.Z0(ki6.M0(2131749433, null));
                                c18Var.o2 = 2131749476;
                                c18Var.a1(p);
                                String str2 = str;
                                c18Var.Y0(new xd7(zArr, j4, i3, str2, (byte) 15), new hv0(str2, j4, i3, decVar3), new d18(context3, i3, wieVar3, c18Var, (byte) 0));
                                c18Var.show();
                                return;
                            }
                            l18.g(j3);
                            if (tL_error != null && "STARGIFT_ONCHAIN_SALE_ACTIVE".equals(tL_error.text)) {
                                d28.u(context3, wieVar3, ki6.M0(2131749414, null), null);
                            } else {
                                d28.w(context3, i3, wieVar3, u41Var, tL_error, null);
                            }
                        }
                    });
                }
            }
        }
        y92Var.invalidate();
    }

    @Override
    public final boolean J(float f, float f2, MotionEvent motionEvent) {
        int i;
        es0 es0Var;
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
        wie wieVar;
        int i5;
        SpannableStringBuilder X2;
        boolean z2;
        int i6;
        e eVar4;
        ArrayList arrayList = this.l0;
        if (!arrayList.isEmpty()) {
            float f4 = 4.0f;
            float M = nm.M(4.0f) + this.p;
            float M2 = (this.n - nm.M(4.0f)) / 2.0f;
            int action = motionEvent.getAction();
            wie wieVar2 = this.d;
            int i7 = -1;
            y92 y92Var = this.a;
            if (action == 0) {
                this.n0 = -1;
                int i8 = 0;
                while (i8 < arrayList.size()) {
                    sq0 sq0Var = (sq0) arrayList.get(i8);
                    float M3 = (nm.M(f4) + M2) * i8;
                    RectF rectF = nm.P;
                    rectF.set(M3, M, M3 + M2, sq0Var.f + M);
                    if (rectF.contains(f, f2)) {
                        this.n0 = i8;
                        y92Var.X();
                        if (sq0Var.s == null) {
                            wu9 W = aje.W(aje.u0(aje.Yc, wieVar2), 6, 6);
                            sq0Var.s = W;
                            W.setCallback(y92Var);
                        }
                        sq0Var.s.setHotspot(f, f2);
                        sq0Var.s.setState(this.o0);
                        sq0Var.c(!sq0Var.m);
                        return true;
                    }
                    i8++;
                    f4 = 4.0f;
                }
                return false;
            } else if (motionEvent.getAction() == 1) {
                if (this.n0 != -1) {
                    y92Var.playSoundEffect(0);
                    sq0 sq0Var2 = (sq0) arrayList.get(this.n0);
                    wu9 wu9Var = sq0Var2.s;
                    if (wu9Var != null) {
                        wu9Var.setState(StateSet.NOTHING);
                    }
                    sq0Var2.c(false);
                    if (y92Var.getDelegate() != null && !sq0Var2.m && (es0Var = sq0Var2.j) != null) {
                        final xa7 xa7Var = this.i;
                        if (xa7Var != null) {
                            lm1 delegate = y92Var.getDelegate();
                            byte b = es0Var.a;
                            if (b == 5) {
                                if (delegate != null) {
                                    eVar4 = delegate.B();
                                } else {
                                    eVar4 = null;
                                }
                                if (eVar4 != null) {
                                    qk.s0(eVar4, ki6.M0(2131749555, null), nm.X2(ki6.a0(null, null, 2131749556, fj3.s(xa7.E0(xa7Var.k)))), ki6.M0(2131749557, null), true, new jg7(this, xa7Var, eVar4, (byte) 26));
                                }
                            } else if (b == 6) {
                                TLRPC.Message message3 = xa7Var.k;
                                if (message3 != null) {
                                    ibc ibcVar = message3.action;
                                    if (ibcVar instanceof eec) {
                                        eec eecVar = (eec) ibcVar;
                                        e R = LaunchActivity.R();
                                        Context context = y92Var.getContext();
                                        long E0 = xa7.E0(xa7Var.k);
                                        int j1 = xa7Var.j1();
                                        int[] iArr = n35.F1;
                                        uk n = uk.n(eecVar.price);
                                        vk vkVar = n.a;
                                        int i9 = this.c;
                                        vk vkVar2 = vk.a;
                                        if (vkVar == vkVar2) {
                                            f3 = gj7.w1(i9).r4.m.f();
                                        } else {
                                            f3 = gj7.w1(i9).r4.n.f();
                                        }
                                        uk j3 = uk.j((n.b * f3) / 1000, vkVar);
                                        TL_stars.StarGift starGift = eecVar.gift;
                                        StringBuilder sb = new StringBuilder();
                                        sb.append(starGift.title);
                                        sb.append(" #");
                                        String m = ss6.m(starGift.num, ',', sb);
                                        if (E0 >= 0) {
                                            j = 0;
                                            O0 = gj7.w1(i9).b2(Long.valueOf(E0));
                                            j2 = E0;
                                            i4 = j1;
                                            eVar3 = R;
                                        } else {
                                            j = 0;
                                            j2 = E0;
                                            i4 = j1;
                                            eVar3 = R;
                                            O0 = gj7.w1(i9).O0(Long.valueOf(-j2));
                                        }
                                        TLObject tLObject = O0;
                                        String d = n.d();
                                        String d2 = j3.d();
                                        if (vkVar == vk.b) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        LinearLayout j4 = g59.j(context, 1);
                                        boolean z3 = z;
                                        j4.addView(new d2b(context, starGift, tLObject), nqh.t(-1, -2, 48, 0, -4, 0, 0));
                                        TextView textView = new TextView(context);
                                        cke.X(textView, aje.d5, wieVar2);
                                        textView.setTextSize(1, 16.0f);
                                        if (vkVar == vkVar2) {
                                            a0 = ki6.a0(null, null, 2131749533, d, fj3.s(j2), m, d2);
                                        } else {
                                            a0 = ki6.a0(null, null, 2131749532, d, fj3.s(j2), m, d2);
                                        }
                                        textView.setText(nm.X2(a0));
                                        j4.addView(textView, nqh.t(-1, -2, 48, 24, 4, 24, 4));
                                        FrameLayout frameLayout = new FrameLayout(context);
                                        frameLayout.setClipChildren(false);
                                        frameLayout.setClipToPadding(false);
                                        nee neeVar = new nee(context, wieVar2);
                                        frameLayout.addView(neeVar, nqh.e(-1, -1, 119));
                                        c3b.X0(neeVar, o5b.i(starGift.attributes, tpc.class));
                                        c3b.X0(neeVar, o5b.i(starGift.attributes, rpc.class));
                                        c3b.X0(neeVar, o5b.i(starGift.attributes, xpc.class));
                                        j4.addView(frameLayout, nqh.t(-1, -2, 48, 23, 16, 23, 4));
                                        uk k = uk.k(starGift.value_usd_amount / Math.pow(10.0d, ck0.h().g("USD")), vkVar);
                                        if (k.c() > 0.0d && starGift.value_usd_amount > j) {
                                            wieVar = wieVar2;
                                            if (k.b >= j3.b) {
                                                int round = (int) Math.round((1.0d - (j3.c() / k.c())) * 100.0d);
                                                X2 = nm.X2(ki6.a0(null, null, 2131749582, mq1.o(round, "%"), starGift.title));
                                                if (round > 10) {
                                                    z2 = true;
                                                } else {
                                                    z2 = false;
                                                }
                                                i5 = 1;
                                            } else {
                                                i5 = 1;
                                                X2 = nm.X2(ki6.a0(null, null, 2131749585, mq1.o((int) Math.round(((j3.c() / k.c()) - 1.0d) * 100.0d), "%"), starGift.title));
                                                z2 = false;
                                            }
                                            TextView textView2 = new TextView(context);
                                            textView2.setTextSize(i5, 13.0f);
                                            textView2.setGravity(17);
                                            textView2.setText(X2);
                                            if (z2) {
                                                i6 = aje.j7;
                                            } else {
                                                i6 = aje.s6;
                                            }
                                            cke.X(textView2, i6, wieVar);
                                            j4.addView(textView2, nqh.t(-1, -2, 49, 40, 12, 40, 9));
                                        } else {
                                            wieVar = wieVar2;
                                        }
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wieVar, context);
                                        alertDialog$Builder.n(j4);
                                        alertDialog$Builder.j(s7b.d1(ki6.a0(null, null, 2131749550, d2), z3), new lv3(i4, i9, eVar3));
                                        alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                                        alertDialog$Builder.a.show();
                                    }
                                }
                            } else {
                                int i10 = 2131744930;
                                if (b == 7) {
                                    if (delegate != null) {
                                        eVar2 = delegate.B();
                                    } else {
                                        eVar2 = null;
                                    }
                                    if (eVar2 != null && (message2 = xa7Var.k) != null) {
                                        ibc ibcVar2 = message2.action;
                                        if (ibcVar2 instanceof ddc) {
                                            final ddc ddcVar = (ddc) ibcVar2;
                                            if (ddcVar.prev_value) {
                                                i10 = 2131744941;
                                            }
                                            String M0 = ki6.M0(i10, null);
                                            if (ddcVar.prev_value) {
                                                i3 = 2131744942;
                                            } else {
                                                i3 = 2131744931;
                                            }
                                            qk.s0(eVar2, M0, ki6.M0(i3, null), ki6.M0(2131744947, null), false, new Runnable(this) {
                                                public final uz7 b;

                                                {
                                                    this.b = this;
                                                }

                                                @Override
                                                public final void run() {
                                                    byte b2 = r4;
                                                    ddc ddcVar2 = ddcVar;
                                                    xa7 xa7Var2 = xa7Var;
                                                    uz7 uz7Var = this.b;
                                                    switch (b2) {
                                                        case 0:
                                                            gj7.w1(uz7Var.c).y5(xa7.E0(xa7Var2.k), xa7Var2.j1(), ddcVar2.prev_value, null);
                                                            return;
                                                        default:
                                                            gj7.w1(uz7Var.c).y5(xa7.E0(xa7Var2.k), xa7Var2.j1(), ddcVar2.new_value, null);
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
                                    if (eVar != null && (message = xa7Var.k) != null) {
                                        ibc ibcVar3 = message.action;
                                        if (ibcVar3 instanceof ddc) {
                                            final ddc ddcVar2 = (ddc) ibcVar3;
                                            if (ddcVar2.new_value) {
                                                i10 = 2131744941;
                                            }
                                            String M02 = ki6.M0(i10, null);
                                            if (ddcVar2.new_value) {
                                                i2 = 2131744940;
                                            } else {
                                                i2 = 2131744929;
                                            }
                                            qk.s0(eVar, M02, ki6.M0(i2, null), ki6.M0(2131744947, null), false, new Runnable(this) {
                                                public final uz7 b;

                                                {
                                                    this.b = this;
                                                }

                                                @Override
                                                public final void run() {
                                                    byte b2 = r4;
                                                    ddc ddcVar22 = ddcVar2;
                                                    xa7 xa7Var2 = xa7Var;
                                                    uz7 uz7Var = this.b;
                                                    switch (b2) {
                                                        case 0:
                                                            gj7.w1(uz7Var.c).y5(xa7.E0(xa7Var2.k), xa7Var2.j1(), ddcVar22.prev_value, null);
                                                            return;
                                                        default:
                                                            gj7.w1(uz7Var.c).y5(xa7.E0(xa7Var2.k), xa7Var2.j1(), ddcVar22.new_value, null);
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
                    y92Var.X();
                    return false;
                }
                return false;
            } else if (motionEvent.getAction() == 3 && (i = this.n0) != -1) {
                sq0 sq0Var3 = (sq0) arrayList.get(i);
                wu9 wu9Var2 = sq0Var3.s;
                if (wu9Var2 != null) {
                    wu9Var2.setState(StateSet.NOTHING);
                }
                sq0Var3.c(false);
                this.n0 = -1;
                y92Var.X();
                return false;
            } else {
                return false;
            }
        }
        return false;
    }

    @Override
    public final void K(xa7 xa7Var, lm1 lm1Var) {
        TLRPC.Message message;
        TL_stars.StarGift starGift;
        int i = xa7Var.D;
        y92 y92Var = this.a;
        if (i == 33) {
            xa7 xa7Var2 = this.i;
            if (xa7Var2 != null && (message = xa7Var2.k) != null) {
                ibc ibcVar = message.action;
                if (ibcVar instanceof dec) {
                    starGift = ((dec) ibcVar).gift;
                } else if (ibcVar instanceof eec) {
                    starGift = ((eec) ibcVar).gift;
                } else {
                    return;
                }
                if ((starGift instanceof TL_stars.TL_starGiftUnique) && !TextUtils.isEmpty(starGift.slug)) {
                    y92Var.playSoundEffect(0);
                    c3b c3bVar = new c3b(y92Var.getContext(), this.c, 0L, this.d, null);
                    c3bVar.n2(starGift.slug, (TL_stars.TL_starGiftUnique) starGift, null);
                    c3bVar.show();
                }
            }
        } else if (lm1Var != null) {
            lm1Var.q(y92Var);
            y92Var.playSoundEffect(0);
        }
    }

    @Override
    public final void P(defpackage.xa7 r20, boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uz7.P(xa7, boolean):void");
    }

    @Override
    public final void T(xa7 xa7Var) {
        if (xa7Var.D == 33) {
            this.n = Math.min(this.n, nm.M(220.0f));
            this.o = nm.M(78.0f);
        }
    }

    public final boolean W() {
        dec decVar = this.g0;
        if (decVar != null && this.h0) {
            long j = decVar.offer_id;
            Long l = (Long) l18.a.get(Long.valueOf(j));
            if (l == null || l.longValue() <= SystemClock.elapsedRealtime() || !l18.b.contains(Long.valueOf(j))) {
                int i = this.c;
                if (l18.k(i, j) || l18.m(i, j)) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final CharSequence X(SpannableStringBuilder spannableStringBuilder, dec decVar) {
        HashMap hashMap = l18.a;
        CharSequence charSequence = null;
        if (decVar.settled && !decVar.accepted) {
            charSequence = ki6.M0(2131749420, null);
        } else if (!decVar.accepted && !decVar.declined) {
            if (decVar.cancelled) {
                charSequence = ki6.M0(2131749419, null);
            } else if (decVar.cancelling) {
                charSequence = ki6.M0(2131749424, null);
            } else {
                int max = Math.max(0, decVar.expires_at - ConnectionsManager.getInstance(this.c).getCurrentTime());
                charSequence = decVar.expired ? ki6.M0(2131749422, null) : max == 0 ? ki6.M0(2131749421, null) : nm.X2(ki6.a0(null, null, 2131749458, String.format(Locale.US, "%02d:%02d:%02d", Integer.valueOf(max / 3600), Integer.valueOf((max / 60) % 60), Integer.valueOf(max % 60))));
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
            i = nm.M(44.0f);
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
        Arrays.fill(fArr, nm.M(16.0f));
        float M = nm.M(6.0f);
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
        xa7 xa7Var = this.i;
        ibc ibcVar = xa7Var.k.action;
        boolean z2 = ibcVar instanceof dec;
        int i3 = this.c;
        String str = null;
        if (z2) {
            dec decVar = (dec) ibcVar;
            HashMap hashMap = l18.a;
            this.i0 = Math.max(0, decVar.expires_at - ConnectionsManager.getInstance(i3).getCurrentTime());
            boolean W = W();
            this.j0 = W;
            if (this.h0) {
                if (W) {
                    str = ki6.M0(2131748418, null);
                } else {
                    if (decVar.buyer) {
                        i2 = 2131749413;
                    } else {
                        i2 = 2131749439;
                    }
                    str = ki6.M0(i2, null);
                }
            }
            CharSequence charSequence2 = str;
            CharSequence X = X(l18.d(decVar), decVar);
            int i4 = this.n;
            if (this.h0 && !decVar.buyer) {
                z = true;
            } else {
                z = false;
            }
            n(null, null, X, false, charSequence2, 11, null, i4, z);
            return;
        }
        int i5 = xa7Var.D;
        if (i5 == 33) {
            eec eecVar = (eec) ibcVar;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "\n\n");
            if (eecVar.accepted) {
                spannableStringBuilder.append((CharSequence) nm.X2(ki6.M0(2131749543, null)));
            } else if (eecVar.declined) {
                spannableStringBuilder.append((CharSequence) nm.X2(ki6.M0(2131749540, null)));
            } else {
                int max = Math.max(0, eecVar.expires_at - ConnectionsManager.getInstance(i3).getCurrentTime());
                if (max == 0) {
                    spannableStringBuilder.append((CharSequence) nm.X2(ki6.M0(2131749542, null)));
                } else {
                    int i6 = max / 60;
                    if (max / 3600 > 0) {
                        G = ki6.G(i, "ShortHoursAgo", new Object[0]) + " " + ki6.G(i6 % 60, "ShortMinutesAgo", new Object[0]);
                    } else {
                        G = ki6.G(i6, "ShortMinutesAgo", new Object[0]);
                    }
                    if (G.endsWith(".")) {
                        G = du2.n(1, 0, G);
                    }
                    ss6.v(null, null, 2131749541, new Object[]{G}, spannableStringBuilder);
                }
            }
            n(null, null, spannableStringBuilder, false, null, 11, null, this.n, false);
        } else if (i5 == 34) {
            n(null, null, charSequence, false, null, 11, null, this.n, false);
        } else if (i5 == 35) {
            ddc ddcVar = (ddc) ibcVar;
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            String t = fj3.t(gj7.w1(i3).b2(Long.valueOf(xa7.E0(xa7Var.k))));
            if (ddcVar.new_value) {
                if (xa7Var.a4()) {
                    X22 = ki6.M0(2131744936, null);
                } else {
                    X22 = nm.X2(ki6.a0(null, null, 2131744939, t));
                }
                spannableStringBuilder2.append(X22);
            } else {
                if (xa7Var.a4()) {
                    X2 = ki6.M0(2131744925, null);
                } else {
                    X2 = nm.X2(ki6.a0(null, null, 2131744928, t));
                }
                spannableStringBuilder2.append(X2);
            }
            if (ddcVar.new_value) {
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(ki6.M0(2131744946, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(ki6.M0(2131744945, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(ki6.M0(2131744944, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(ki6.M0(2131744943, null)));
            } else {
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(ki6.M0(2131744935, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(ki6.M0(2131744934, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(ki6.M0(2131744933, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(ki6.M0(2131744932, null)));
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
            y92 y92Var = this.a;
            y92Var.f0(f4, f5);
            float f6 = 4.0f;
            float M = nm.M(4.0f) + this.p;
            float f7 = 2.0f;
            float M2 = (this.n - nm.M(4.0f)) / 2.0f;
            int i4 = 0;
            while (i4 < arrayList.size()) {
                sq0 sq0Var = (sq0) arrayList.get(i4);
                float b = sq0Var.b();
                float M3 = (nm.M(f6) + M2) * i4;
                float f8 = M3 + M2;
                RectF rectF = this.t0;
                rectF.set(M3, M, f8, sq0Var.f + M);
                canvas.save();
                if (b != 1.0f) {
                    f = f6;
                    canvas.scale(b, b, rectF.centerX(), rectF.centerY());
                } else {
                    f = f6;
                }
                float[] fArr = this.p0;
                Arrays.fill(fArr, nm.M(Math.min(6.75f, fna.U0)));
                if ((sq0Var.g & 9) == 9) {
                    float M4 = nm.M(fna.U0);
                    fArr[7] = M4;
                    fArr[6] = M4;
                }
                if ((sq0Var.g & 10) == 10) {
                    float M5 = nm.M(fna.U0);
                    fArr[5] = M5;
                    fArr[4] = M5;
                }
                this.q0.rewind();
                this.q0.addRoundRect(rectF, fArr, Path.Direction.CW);
                canvas.drawPath(this.q0, y92Var.Q(1.0f, 1));
                canvas.save();
                canvas.clipPath(this.q0);
                wu9 wu9Var = sq0Var.s;
                if (wu9Var != null) {
                    int i5 = (int) M;
                    wu9Var.setBounds((int) M3, i5, (int) f8, sq0Var.f + i5);
                    sq0Var.s.setAlpha(255);
                    sq0Var.s.draw(canvas);
                }
                canvas.restore();
                canvas.save();
                if (sq0Var.t != null) {
                    i = nm.M(26.0f);
                } else {
                    i = 0;
                }
                float j = sq0Var.h.j();
                if (sq0Var.t != null) {
                    i2 = nm.M(f);
                } else {
                    i2 = 0;
                }
                float f9 = i;
                float x = mq1.x(M2 - (j + i2), f9, f7, M3);
                Drawable drawable = sq0Var.t;
                if (drawable != null) {
                    int i6 = (int) x;
                    f2 = f7;
                    drawable.setBounds(i6, (int) (((sq0Var.f - nm.M(24.0f)) / f7) + M), nm.M(24.0f) + i6, nm.M(24.0f) + ((int) (((sq0Var.f - nm.M(24.0f)) / f2) + M)));
                    Drawable drawable2 = sq0Var.t;
                    if (sq0Var.m) {
                        i3 = 128;
                    } else {
                        i3 = 255;
                    }
                    drawable2.setAlpha(i3);
                    sq0Var.t.draw(canvas);
                    x += f9;
                } else {
                    f2 = f7;
                }
                sq0Var.h.p = Math.max(1, (((int) M2) - nm.M(15.0f)) - i);
                qfe qfeVar = sq0Var.h;
                float M6 = (nm.M(40.0f) / f2) + M;
                if (sq0Var.m) {
                    f3 = 0.5f;
                } else {
                    f3 = 1.0f;
                }
                qfeVar.f(canvas, x, M6, f3);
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
        dec decVar = this.g0;
        if (decVar != null && this.k0 != null && (decVar.gift instanceof TL_stars.TL_starGiftUnique)) {
            float M = this.u + this.w + nm.M(10.0f) + nm.M(1.9805f);
            float M2 = (this.v - nm.M(10.0f)) - nm.M(1.7f);
            int M3 = (int) ((M + nm.M(48.0f)) - nm.M(40.800003f));
            int i = (int) M2;
            this.k0.setBounds(M3 - nm.M(39.0f), i, M3, nm.M(42.6f) + i);
            this.k0.draw(canvas);
        }
        dec decVar2 = this.g0;
        y92 y92Var = this.a;
        if (decVar2 != null && this.h0 && this.i != null) {
            boolean W = W();
            boolean z = this.j0;
            if (W != z) {
                this.j0 = !z;
                y92Var.post(new wu7(this, this.i, (byte) 10));
            }
        }
        dec decVar3 = this.g0;
        if (decVar3 != null && this.h0 && this.i != null && this.H != null) {
            HashMap hashMap = l18.a;
            int i2 = decVar3.expires_at;
            int i3 = this.c;
            int max = Math.max(0, i2 - ConnectionsManager.getInstance(i3).getCurrentTime());
            int i4 = this.i0;
            if (max <= 0) {
                if (i4 != 0) {
                    this.i0 = 0;
                    this.h0 = l18.i(i3, this.g0);
                    y92Var.post(new wu7(this, this.i, (byte) 10));
                    return;
                }
                return;
            }
            if (max != i4) {
                this.i0 = max;
                this.H.a(this.H.c, this.g, X(l18.d(this.g0), this.g0));
            }
            y92Var.postInvalidateDelayed(1016 - (System.currentTimeMillis() % 1000));
        }
    }

    @Override
    public final int t(xa7 xa7Var) {
        if (xa7Var.D == 33) {
            return nm.M(78.0f);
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
            return this.a.S("paintChatActionText").getTextSize();
        }
        xa7 xa7Var = this.i;
        if (xa7Var != null && xa7Var.D == 35) {
            return nm.M(14.3f);
        }
        return super.y();
    }
}
