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
public final class a18 extends p61 {
    public vgc g0;
    public boolean h0;
    public int i0;
    public boolean j0;
    public u45 k0;
    public final ArrayList l0;
    public ne m0;
    public int n0;
    public final int[] o0;
    public final float[] p0;
    private final Path q0;
    private final Path r0;
    public final float[] s0;
    public final RectF t0;

    public a18(re2 re2Var, int i, ule uleVar) {
        super(re2Var, i, uleVar);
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
        spannableStringBuilder.setSpan(new wi3(nm.M(18.0f)), 0, 1, 33);
        if (Build.VERSION.SDK_INT >= 29) {
            aw1.p();
            spannableStringBuilder.setSpan(aw1.g(nm.M(12.0f)), 0, spannableStringBuilder.length(), 33);
        }
        spannableStringBuilder.setSpan(new AlignmentSpan.Standard(Layout.Alignment.ALIGN_NORMAL), 0, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    @Override
    public final boolean A() {
        dc7 dc7Var = this.i;
        if (dc7Var != null && dc7Var.D == 33) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean B() {
        dc7 dc7Var;
        vgc vgcVar = this.g0;
        if ((vgcVar == null || vgcVar.buyer) && (dc7Var = this.i) != null && dc7Var.D == 33) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean D() {
        vgc vgcVar = this.g0;
        if (vgcVar != null && this.h0 && d38.l(this.c, vgcVar.offer_id)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean E(float f, float f2) {
        dc7 dc7Var = this.i;
        if (dc7Var != null && dc7Var.D == 33 && this.s.contains(f, f2)) {
            if (this.M == null || !this.t.contains(f, f2)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean F(dc7 dc7Var) {
        return true;
    }

    @Override
    public final void I(dc7 dc7Var, mm1 mm1Var) {
        e T;
        if (this.g0 == null) {
            return;
        }
        z92 z92Var = this.a;
        z92Var.playSoundEffect(0);
        if (mm1Var != null) {
            T = mm1Var.B();
        } else {
            T = LaunchActivity.T();
        }
        if (T != null) {
            final v41 b0 = v41.b0(T);
            if (this.g0.buyer) {
                final Context context = z92Var.getContext();
                int j1 = dc7Var.j1();
                final vgc vgcVar = this.g0;
                HashMap hashMap = d38.a;
                final long j = vgcVar.offer_id;
                if (d38.b(j)) {
                    ?? tLMethod = new TLMethod();
                    tLMethod.offer_msg_id = j1;
                    final int i = this.c;
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
                    lc lcVar = new lc((byte) 0);
                    final ule uleVar = this.d;
                    connectionsManager.sendRequestTyped(tLMethod, lcVar, new nbf() {
                        @Override
                        public final void a(Object obj, Object obj2) {
                            mid midVar = (mid) obj;
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                            long j2 = j;
                            Context context2 = context;
                            int i2 = i;
                            ule uleVar2 = uleVar;
                            v41 v41Var = b0;
                            if (midVar != null && midVar.message != null) {
                                na5 p = d38.p(context2, uleVar2, v41Var, i2, midVar);
                                if (p == null) {
                                    d38.g(j2);
                                    return;
                                }
                                k08 k08Var = new k08(context2, i2, vgcVar, midVar, p, uleVar2, v41Var);
                                int i3 = u28.y2;
                                boolean[] zArr = new boolean[1];
                                s28 s28Var = new s28(zArr, r11, k08Var, (byte) 0);
                                nm.i3(s28Var, 5000L);
                                Runnable[] runnableArr = {c.F(i2).m(p, new p(zArr, s28Var, k08Var, (byte) 24))};
                                return;
                            }
                            d38.g(j2);
                            v38.w(context2, i2, uleVar2, v41Var, tL_error, null);
                        }
                    });
                }
            } else {
                final Context context2 = z92Var.getContext();
                final int j12 = dc7Var.j1();
                final vgc vgcVar2 = this.g0;
                HashMap hashMap2 = d38.a;
                final long j2 = vgcVar2.offer_id;
                final int i2 = this.c;
                if (d38.k(i2, j2)) {
                    d38.r(b0);
                } else if (d38.b(j2)) {
                    ?? tLMethod2 = new TLMethod();
                    tLMethod2.offer_msg_id = j12;
                    ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(i2);
                    lc lcVar2 = new lc((byte) 0);
                    final ule uleVar2 = this.d;
                    connectionsManager2.sendRequestTyped(tLMethod2, lcVar2, new nbf() {
                        @Override
                        public final void a(Object obj, Object obj2) {
                            String str;
                            mid midVar = (mid) obj;
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                            long j3 = j2;
                            Context context3 = context2;
                            ule uleVar3 = uleVar2;
                            int i3 = i2;
                            v41 v41Var = b0;
                            if (midVar != null && midVar.message != null) {
                                na5 p = d38.p(context3, uleVar3, v41Var, i3, midVar);
                                if (p == null) {
                                    d38.g(j3);
                                    return;
                                }
                                oid oidVar = midVar.gasless_message;
                                if (oidVar != null) {
                                    try {
                                        na5 a = na5.a(oidVar);
                                        List list = a.g;
                                        if (list == null) {
                                            list = Collections.singletonList(a);
                                        }
                                        Iterator it = list.iterator();
                                        while (true) {
                                            if (!it.hasNext()) {
                                                break;
                                            } else if (((na5) it.next()).e != 3) {
                                                a = null;
                                                break;
                                            }
                                        }
                                        p.f = a;
                                    } catch (Exception e) {
                                        ug4.g(e, true);
                                    }
                                }
                                vgc vgcVar3 = vgcVar2;
                                TL_stars.StarGift starGift = vgcVar3.gift;
                                if (starGift != null) {
                                    str = v38.j(starGift);
                                } else {
                                    str = "";
                                }
                                u28 u28Var = new u28(context3, i3, vgcVar3.gift, uleVar3);
                                u28Var.c1(nm.X2(fj6.a0(null, null, 2131749430, str, v38.n(vgcVar3.amount))), fj6.M0(2131749429, null));
                                String M0 = fj6.M0(2131749396, null);
                                SpannableStringBuilder o = v38.o(vgcVar3.amount);
                                jhe jheVar = u28Var.X1;
                                jheVar.g(M0, o, null, null);
                                v38.c(u28Var, vgcVar3.amount, vgcVar3.fee_bps, uleVar3);
                                TL_stars.StarGift starGift2 = vgcVar3.gift;
                                if (starGift2 != null) {
                                    v38.b(u28Var, starGift2);
                                    if (vgcVar3.gift.availability_total > 0) {
                                        jheVar.g(fj6.M0(2131750180, null), fj6.H(',', "Gift2QuantityIssued1", vgcVar3.gift.availability_issued).concat(fj6.H(',', "Gift2QuantityIssued2", vgcVar3.gift.availability_total)), null, null);
                                    }
                                }
                                TL_wallet.walletOnchainGiftActionOfferAccept walletonchaingiftactionofferaccept = new TL_wallet.walletOnchainGiftActionOfferAccept();
                                walletonchaingiftactionofferaccept.offer_address = vgcVar3.offer_address;
                                walletonchaingiftactionofferaccept.price = vgcVar3.amount;
                                TL_stars.StarGift starGift3 = vgcVar3.gift;
                                p.h = walletonchaingiftactionofferaccept;
                                p.i = starGift3;
                                long j4 = vgcVar3.offer_id;
                                boolean[] zArr = new boolean[1];
                                d38.j(j4, Long.MAX_VALUE);
                                u28Var.setOnDismissListener(new y28(zArr, j4, (byte) 1));
                                u28Var.u2.setVisibility(0);
                                String M02 = fj6.M0(2131749466, null);
                                a11 a11Var = new a11(context3, i3, j12, vgcVar3, uleVar3, u28Var);
                                w61 w61Var = u28Var.a2;
                                w61Var.i(M02, false, true);
                                w61Var.setOnClickListener(new wy5(u28Var, a11Var, (byte) 16));
                                ln6 ln6Var = new ln6((byte) 11);
                                u28Var.l2 = vgcVar3.expires_at - 10;
                                u28Var.m2 = ln6Var;
                                u28Var.X0();
                                u28Var.Z0(fj6.M0(2131749433, null));
                                u28Var.o2 = 2131749476;
                                u28Var.a1(p);
                                String str2 = str;
                                u28Var.Y0(new ef7(zArr, j4, i3, str2, (byte) 15), new hv0(str2, j4, i3, vgcVar3), new v28(context3, i3, uleVar3, u28Var, (byte) 0));
                                u28Var.show();
                                return;
                            }
                            d38.g(j3);
                            if (tL_error != null && "STARGIFT_ONCHAIN_SALE_ACTIVE".equals(tL_error.text)) {
                                v38.u(context3, uleVar3, fj6.M0(2131749414, null), null);
                            } else {
                                v38.w(context3, i3, uleVar3, v41Var, tL_error, null);
                            }
                        }
                    });
                }
            }
        }
        z92Var.invalidate();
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
        ule uleVar;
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
            ule uleVar2 = this.d;
            int i7 = -1;
            z92 z92Var = this.a;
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
                        z92Var.Y();
                        if (sq0Var.s == null) {
                            qw9 W = yle.W(yle.u0(yle.Yc, uleVar2), 6, 6);
                            sq0Var.s = W;
                            W.setCallback(z92Var);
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
                    z92Var.playSoundEffect(0);
                    sq0 sq0Var2 = (sq0) arrayList.get(this.n0);
                    qw9 qw9Var = sq0Var2.s;
                    if (qw9Var != null) {
                        qw9Var.setState(StateSet.NOTHING);
                    }
                    sq0Var2.c(false);
                    if (z92Var.getDelegate() != null && !sq0Var2.m && (es0Var = sq0Var2.j) != null) {
                        final dc7 dc7Var = this.i;
                        if (dc7Var != null) {
                            mm1 delegate = z92Var.getDelegate();
                            byte b = es0Var.a;
                            if (b == 5) {
                                if (delegate != null) {
                                    eVar4 = delegate.B();
                                } else {
                                    eVar4 = null;
                                }
                                if (eVar4 != null) {
                                    qk.s0(eVar4, fj6.M0(2131749555, null), nm.X2(fj6.a0(null, null, 2131749556, gj3.s(dc7.E0(dc7Var.k)))), fj6.M0(2131749557, null), true, new kh7(this, dc7Var, eVar4, (byte) 28));
                                }
                            } else if (b == 6) {
                                TLRPC.Message message3 = dc7Var.k;
                                if (message3 != null) {
                                    aec aecVar = message3.action;
                                    if (aecVar instanceof wgc) {
                                        wgc wgcVar = (wgc) aecVar;
                                        e R = LaunchActivity.R();
                                        Context context = z92Var.getContext();
                                        long E0 = dc7.E0(dc7Var.k);
                                        int j1 = dc7Var.j1();
                                        int[] iArr = o35.F1;
                                        uk n = uk.n(wgcVar.price);
                                        vk vkVar = n.a;
                                        int i9 = this.c;
                                        vk vkVar2 = vk.a;
                                        if (vkVar == vkVar2) {
                                            f3 = mk7.w1(i9).r4.m.f();
                                        } else {
                                            f3 = mk7.w1(i9).r4.n.f();
                                        }
                                        uk j3 = uk.j((n.b * f3) / 1000, vkVar);
                                        TL_stars.StarGift starGift = wgcVar.gift;
                                        StringBuilder sb = new StringBuilder();
                                        sb.append(starGift.title);
                                        sb.append(" #");
                                        String m = zt6.m(starGift.num, ',', sb);
                                        if (E0 >= 0) {
                                            j = 0;
                                            O0 = mk7.w1(i9).b2(Long.valueOf(E0));
                                            j2 = E0;
                                            i4 = j1;
                                            eVar3 = R;
                                        } else {
                                            j = 0;
                                            j2 = E0;
                                            i4 = j1;
                                            eVar3 = R;
                                            O0 = mk7.w1(i9).O0(Long.valueOf(-j2));
                                        }
                                        TLObject tLObject = O0;
                                        String d = n.d();
                                        String d2 = j3.d();
                                        if (vkVar == vk.b) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        LinearLayout j4 = y69.j(context, 1);
                                        boolean z3 = z;
                                        j4.addView(new w3b(context, starGift, tLObject), euh.t(-1, -2, 48, 0, -4, 0, 0));
                                        TextView textView = new TextView(context);
                                        ane.X(textView, yle.d5, uleVar2);
                                        textView.setTextSize(1, 16.0f);
                                        if (vkVar == vkVar2) {
                                            a0 = fj6.a0(null, null, 2131749533, d, gj3.s(j2), m, d2);
                                        } else {
                                            a0 = fj6.a0(null, null, 2131749532, d, gj3.s(j2), m, d2);
                                        }
                                        textView.setText(nm.X2(a0));
                                        j4.addView(textView, euh.t(-1, -2, 48, 24, 4, 24, 4));
                                        FrameLayout frameLayout = new FrameLayout(context);
                                        frameLayout.setClipChildren(false);
                                        frameLayout.setClipToPadding(false);
                                        jhe jheVar = new jhe(context, uleVar2);
                                        frameLayout.addView(jheVar, euh.e(-1, -1, 119));
                                        v4b.X0(jheVar, h7b.i(starGift.attributes, lsc.class));
                                        v4b.X0(jheVar, h7b.i(starGift.attributes, jsc.class));
                                        v4b.X0(jheVar, h7b.i(starGift.attributes, psc.class));
                                        j4.addView(frameLayout, euh.t(-1, -2, 48, 23, 16, 23, 4));
                                        uk k = uk.k(starGift.value_usd_amount / Math.pow(10.0d, ck0.h().g("USD")), vkVar);
                                        if (k.c() > 0.0d && starGift.value_usd_amount > j) {
                                            uleVar = uleVar2;
                                            if (k.b >= j3.b) {
                                                int round = (int) Math.round((1.0d - (j3.c() / k.c())) * 100.0d);
                                                X2 = nm.X2(fj6.a0(null, null, 2131749582, oq1.o(round, "%"), starGift.title));
                                                if (round > 10) {
                                                    z2 = true;
                                                } else {
                                                    z2 = false;
                                                }
                                                i5 = 1;
                                            } else {
                                                i5 = 1;
                                                X2 = nm.X2(fj6.a0(null, null, 2131749585, oq1.o((int) Math.round(((j3.c() / k.c()) - 1.0d) * 100.0d), "%"), starGift.title));
                                                z2 = false;
                                            }
                                            TextView textView2 = new TextView(context);
                                            textView2.setTextSize(i5, 13.0f);
                                            textView2.setGravity(17);
                                            textView2.setText(X2);
                                            if (z2) {
                                                i6 = yle.j7;
                                            } else {
                                                i6 = yle.s6;
                                            }
                                            ane.X(textView2, i6, uleVar);
                                            j4.addView(textView2, euh.t(-1, -2, 49, 40, 12, 40, 9));
                                        } else {
                                            uleVar = uleVar2;
                                        }
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar, context);
                                        alertDialog$Builder.n(j4);
                                        alertDialog$Builder.j(l9b.d1(fj6.a0(null, null, 2131749550, d2), z3), new mv3(i4, i9, eVar3));
                                        alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                                        alertDialog$Builder.a.show();
                                    }
                                }
                            } else {
                                int i10 = 2131744897;
                                if (b == 7) {
                                    if (delegate != null) {
                                        eVar2 = delegate.B();
                                    } else {
                                        eVar2 = null;
                                    }
                                    if (eVar2 != null && (message2 = dc7Var.k) != null) {
                                        aec aecVar2 = message2.action;
                                        if (aecVar2 instanceof vfc) {
                                            final vfc vfcVar = (vfc) aecVar2;
                                            if (vfcVar.prev_value) {
                                                i10 = 2131744908;
                                            }
                                            String M0 = fj6.M0(i10, null);
                                            if (vfcVar.prev_value) {
                                                i3 = 2131744909;
                                            } else {
                                                i3 = 2131744898;
                                            }
                                            qk.s0(eVar2, M0, fj6.M0(i3, null), fj6.M0(2131744914, null), false, new Runnable(this) {
                                                public final a18 b;

                                                {
                                                    this.b = this;
                                                }

                                                @Override
                                                public final void run() {
                                                    byte b2 = r4;
                                                    vfc vfcVar2 = vfcVar;
                                                    dc7 dc7Var2 = dc7Var;
                                                    a18 a18Var = this.b;
                                                    switch (b2) {
                                                        case 0:
                                                            mk7.w1(a18Var.c).w5(dc7.E0(dc7Var2.k), dc7Var2.j1(), vfcVar2.prev_value, null);
                                                            return;
                                                        default:
                                                            mk7.w1(a18Var.c).w5(dc7.E0(dc7Var2.k), dc7Var2.j1(), vfcVar2.new_value, null);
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
                                    if (eVar != null && (message = dc7Var.k) != null) {
                                        aec aecVar3 = message.action;
                                        if (aecVar3 instanceof vfc) {
                                            final vfc vfcVar2 = (vfc) aecVar3;
                                            if (vfcVar2.new_value) {
                                                i10 = 2131744908;
                                            }
                                            String M02 = fj6.M0(i10, null);
                                            if (vfcVar2.new_value) {
                                                i2 = 2131744907;
                                            } else {
                                                i2 = 2131744896;
                                            }
                                            qk.s0(eVar, M02, fj6.M0(i2, null), fj6.M0(2131744914, null), false, new Runnable(this) {
                                                public final a18 b;

                                                {
                                                    this.b = this;
                                                }

                                                @Override
                                                public final void run() {
                                                    byte b2 = r4;
                                                    vfc vfcVar22 = vfcVar2;
                                                    dc7 dc7Var2 = dc7Var;
                                                    a18 a18Var = this.b;
                                                    switch (b2) {
                                                        case 0:
                                                            mk7.w1(a18Var.c).w5(dc7.E0(dc7Var2.k), dc7Var2.j1(), vfcVar22.prev_value, null);
                                                            return;
                                                        default:
                                                            mk7.w1(a18Var.c).w5(dc7.E0(dc7Var2.k), dc7Var2.j1(), vfcVar22.new_value, null);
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
                    z92Var.Y();
                    return false;
                }
                return false;
            } else if (motionEvent.getAction() == 3 && (i = this.n0) != -1) {
                sq0 sq0Var3 = (sq0) arrayList.get(i);
                qw9 qw9Var2 = sq0Var3.s;
                if (qw9Var2 != null) {
                    qw9Var2.setState(StateSet.NOTHING);
                }
                sq0Var3.c(false);
                this.n0 = -1;
                z92Var.Y();
                return false;
            } else {
                return false;
            }
        }
        return false;
    }

    @Override
    public final void K(dc7 dc7Var, mm1 mm1Var) {
        TLRPC.Message message;
        TL_stars.StarGift starGift;
        int i = dc7Var.D;
        z92 z92Var = this.a;
        if (i == 33) {
            dc7 dc7Var2 = this.i;
            if (dc7Var2 != null && (message = dc7Var2.k) != null) {
                aec aecVar = message.action;
                if (aecVar instanceof vgc) {
                    starGift = ((vgc) aecVar).gift;
                } else if (aecVar instanceof wgc) {
                    starGift = ((wgc) aecVar).gift;
                } else {
                    return;
                }
                if ((starGift instanceof TL_stars.TL_starGiftUnique) && !TextUtils.isEmpty(starGift.slug)) {
                    z92Var.playSoundEffect(0);
                    v4b v4bVar = new v4b(z92Var.getContext(), this.c, 0L, this.d, null);
                    v4bVar.n2(starGift.slug, (TL_stars.TL_starGiftUnique) starGift, null);
                    v4bVar.show();
                }
            }
        } else if (mm1Var != null) {
            mm1Var.q(z92Var);
            z92Var.playSoundEffect(0);
        }
    }

    @Override
    public final void P(defpackage.dc7 r20, boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a18.P(dc7, boolean):void");
    }

    @Override
    public final void T(dc7 dc7Var) {
        if (dc7Var.D == 33) {
            this.n = Math.min(this.n, nm.M(220.0f));
            this.o = nm.M(78.0f);
        }
    }

    public final boolean W() {
        vgc vgcVar = this.g0;
        if (vgcVar != null && this.h0) {
            long j = vgcVar.offer_id;
            Long l = (Long) d38.a.get(Long.valueOf(j));
            if (l == null || l.longValue() <= SystemClock.elapsedRealtime() || !d38.b.contains(Long.valueOf(j))) {
                int i = this.c;
                if (d38.k(i, j) || d38.m(i, j)) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final CharSequence X(SpannableStringBuilder spannableStringBuilder, vgc vgcVar) {
        HashMap hashMap = d38.a;
        CharSequence charSequence = null;
        if (vgcVar.settled && !vgcVar.accepted) {
            charSequence = fj6.M0(2131749420, null);
        } else if (!vgcVar.accepted && !vgcVar.declined) {
            if (vgcVar.cancelled) {
                charSequence = fj6.M0(2131749419, null);
            } else if (vgcVar.cancelling) {
                charSequence = fj6.M0(2131749424, null);
            } else {
                int max = Math.max(0, vgcVar.expires_at - ConnectionsManager.getInstance(this.c).getCurrentTime());
                charSequence = vgcVar.expired ? fj6.M0(2131749422, null) : max == 0 ? fj6.M0(2131749421, null) : nm.X2(fj6.a0(null, null, 2131749458, String.format(Locale.US, "%02d:%02d:%02d", Integer.valueOf(max / 3600), Integer.valueOf((max / 60) % 60), Integer.valueOf(max % 60))));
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
        dc7 dc7Var = this.i;
        aec aecVar = dc7Var.k.action;
        boolean z2 = aecVar instanceof vgc;
        int i3 = this.c;
        String str = null;
        if (z2) {
            vgc vgcVar = (vgc) aecVar;
            HashMap hashMap = d38.a;
            this.i0 = Math.max(0, vgcVar.expires_at - ConnectionsManager.getInstance(i3).getCurrentTime());
            boolean W = W();
            this.j0 = W;
            if (this.h0) {
                if (W) {
                    str = fj6.M0(2131748415, null);
                } else {
                    if (vgcVar.buyer) {
                        i2 = 2131749413;
                    } else {
                        i2 = 2131749439;
                    }
                    str = fj6.M0(i2, null);
                }
            }
            CharSequence charSequence2 = str;
            CharSequence X = X(d38.d(vgcVar), vgcVar);
            int i4 = this.n;
            if (this.h0 && !vgcVar.buyer) {
                z = true;
            } else {
                z = false;
            }
            n(null, null, X, false, charSequence2, 11, null, i4, z);
            return;
        }
        int i5 = dc7Var.D;
        if (i5 == 33) {
            wgc wgcVar = (wgc) aecVar;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "\n\n");
            if (wgcVar.accepted) {
                spannableStringBuilder.append((CharSequence) nm.X2(fj6.M0(2131749543, null)));
            } else if (wgcVar.declined) {
                spannableStringBuilder.append((CharSequence) nm.X2(fj6.M0(2131749540, null)));
            } else {
                int max = Math.max(0, wgcVar.expires_at - ConnectionsManager.getInstance(i3).getCurrentTime());
                if (max == 0) {
                    spannableStringBuilder.append((CharSequence) nm.X2(fj6.M0(2131749542, null)));
                } else {
                    int i6 = max / 60;
                    if (max / 3600 > 0) {
                        G = fj6.G(i, "ShortHoursAgo", new Object[0]) + " " + fj6.G(i6 % 60, "ShortMinutesAgo", new Object[0]);
                    } else {
                        G = fj6.G(i6, "ShortMinutesAgo", new Object[0]);
                    }
                    if (G.endsWith(".")) {
                        G = eu2.n(1, 0, G);
                    }
                    zt6.v(null, null, 2131749541, new Object[]{G}, spannableStringBuilder);
                }
            }
            n(null, null, spannableStringBuilder, false, null, 11, null, this.n, false);
        } else if (i5 == 34) {
            n(null, null, charSequence, false, null, 11, null, this.n, false);
        } else if (i5 == 35) {
            vfc vfcVar = (vfc) aecVar;
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            String t = gj3.t(mk7.w1(i3).b2(Long.valueOf(dc7.E0(dc7Var.k))));
            if (vfcVar.new_value) {
                if (dc7Var.b4()) {
                    X22 = fj6.M0(2131744903, null);
                } else {
                    X22 = nm.X2(fj6.a0(null, null, 2131744906, t));
                }
                spannableStringBuilder2.append(X22);
            } else {
                if (dc7Var.b4()) {
                    X2 = fj6.M0(2131744892, null);
                } else {
                    X2 = nm.X2(fj6.a0(null, null, 2131744895, t));
                }
                spannableStringBuilder2.append(X2);
            }
            if (vfcVar.new_value) {
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(fj6.M0(2131744913, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(fj6.M0(2131744912, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(fj6.M0(2131744911, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(fj6.M0(2131744910, null)));
            } else {
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(fj6.M0(2131744902, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(fj6.M0(2131744901, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(fj6.M0(2131744900, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(fj6.M0(2131744899, null)));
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
            z92 z92Var = this.a;
            z92Var.f0(f4, f5);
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
                Arrays.fill(fArr, nm.M(Math.min(6.75f, apa.U0)));
                if ((sq0Var.g & 9) == 9) {
                    float M4 = nm.M(apa.U0);
                    fArr[7] = M4;
                    fArr[6] = M4;
                }
                if ((sq0Var.g & 10) == 10) {
                    float M5 = nm.M(apa.U0);
                    fArr[5] = M5;
                    fArr[4] = M5;
                }
                this.q0.rewind();
                this.q0.addRoundRect(rectF, fArr, Path.Direction.CW);
                canvas.drawPath(this.q0, z92Var.Q(1.0f, 1));
                canvas.save();
                canvas.clipPath(this.q0);
                qw9 qw9Var = sq0Var.s;
                if (qw9Var != null) {
                    int i5 = (int) M;
                    qw9Var.setBounds((int) M3, i5, (int) f8, sq0Var.f + i5);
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
                float x = oq1.x(M2 - (j + i2), f9, f7, M3);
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
                mie mieVar = sq0Var.h;
                float M6 = (nm.M(40.0f) / f2) + M;
                if (sq0Var.m) {
                    f3 = 0.5f;
                } else {
                    f3 = 1.0f;
                }
                mieVar.f(canvas, x, M6, f3);
                canvas.restore();
                canvas.restore();
                i4++;
                f6 = f;
                f7 = f2;
            }
        }
    }

    @Override
    public final void r(Canvas canvas, dc7 dc7Var) {
        vgc vgcVar = this.g0;
        if (vgcVar != null && this.k0 != null && (vgcVar.gift instanceof TL_stars.TL_starGiftUnique)) {
            float M = this.u + this.w + nm.M(10.0f) + nm.M(1.9805f);
            float M2 = (this.v - nm.M(10.0f)) - nm.M(1.7f);
            int M3 = (int) ((M + nm.M(48.0f)) - nm.M(40.800003f));
            int i = (int) M2;
            this.k0.setBounds(M3 - nm.M(39.0f), i, M3, nm.M(42.6f) + i);
            this.k0.draw(canvas);
        }
        vgc vgcVar2 = this.g0;
        z92 z92Var = this.a;
        if (vgcVar2 != null && this.h0 && this.i != null) {
            boolean W = W();
            boolean z = this.j0;
            if (W != z) {
                this.j0 = !z;
                z92Var.post(new lv7(this, this.i, (byte) 13));
            }
        }
        vgc vgcVar3 = this.g0;
        if (vgcVar3 != null && this.h0 && this.i != null && this.H != null) {
            HashMap hashMap = d38.a;
            int i2 = vgcVar3.expires_at;
            int i3 = this.c;
            int max = Math.max(0, i2 - ConnectionsManager.getInstance(i3).getCurrentTime());
            int i4 = this.i0;
            if (max <= 0) {
                if (i4 != 0) {
                    this.i0 = 0;
                    this.h0 = d38.i(i3, this.g0);
                    z92Var.post(new lv7(this, this.i, (byte) 13));
                    return;
                }
                return;
            }
            if (max != i4) {
                this.i0 = max;
                this.H.a(this.H.c, this.g, X(d38.d(this.g0), this.g0));
            }
            z92Var.postInvalidateDelayed(1016 - (System.currentTimeMillis() % 1000));
        }
    }

    @Override
    public final int t(dc7 dc7Var) {
        if (dc7Var.D == 33) {
            return nm.M(78.0f);
        }
        return 0;
    }

    @Override
    public final float w(dc7 dc7Var) {
        if (dc7Var.D == 35) {
            return 1.2f;
        }
        return 1.0f;
    }

    @Override
    public final float y() {
        if (this.g0 != null) {
            return this.a.S("paintChatActionText").getTextSize();
        }
        dc7 dc7Var = this.i;
        if (dc7Var != null && dc7Var.D == 35) {
            return nm.M(14.3f);
        }
        return super.y();
    }
}
