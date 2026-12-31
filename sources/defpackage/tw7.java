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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
public final class tw7 extends d61 {
    public idc g0;
    public boolean h0;
    public int i0;
    public boolean j0;
    public a25 k0;
    public final ArrayList l0;
    public pe m0;
    public int n0;
    public final int[] o0;
    public final float[] p0;
    private final Path q0;
    private final Path r0;
    public final float[] s0;
    public final RectF t0;

    public tw7(hd2 hd2Var, int i, wue wueVar) {
        super(hd2Var, i, wueVar);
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
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(pm.K2(str, false, pm.M(6.0f), -pm.M(1.3f), 0.8f, 2131231204));
        spannableStringBuilder.insert(0, (CharSequence) "*");
        spannableStringBuilder.setSpan(new fh3(pm.M(18.0f)), 0, 1, 33);
        if (Build.VERSION.SDK_INT >= 29) {
            yu1.p();
            spannableStringBuilder.setSpan(yu1.g(pm.M(12.0f)), 0, spannableStringBuilder.length(), 33);
        }
        spannableStringBuilder.setSpan(new AlignmentSpan.Standard(Layout.Alignment.ALIGN_NORMAL), 0, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    @Override
    public final boolean A() {
        z77 z77Var = this.i;
        if (z77Var != null && z77Var.D == 33) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean B() {
        z77 z77Var;
        idc idcVar = this.g0;
        if ((idcVar == null || idcVar.buyer) && (z77Var = this.i) != null && z77Var.D == 33) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean D() {
        idc idcVar = this.g0;
        if (idcVar != null && this.h0 && uy7.l(this.c, idcVar.offer_id)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean E(float f, float f2) {
        z77 z77Var = this.i;
        if (z77Var != null && z77Var.D == 33 && this.s.contains(f, f2)) {
            if (this.M == null || !this.t.contains(f, f2)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean F(z77 z77Var) {
        return true;
    }

    @Override
    public final void I(z77 z77Var, tl1 tl1Var) {
        e T;
        if (this.g0 == null) {
            return;
        }
        s82 s82Var = this.a;
        s82Var.playSoundEffect(0);
        if (tl1Var != null) {
            T = tl1Var.I();
        } else {
            T = LaunchActivity.T();
        }
        if (T != null) {
            final j41 b0 = j41.b0(T);
            if (this.g0.buyer) {
                final Context context = s82Var.getContext();
                int j1 = z77Var.j1();
                final idc idcVar = this.g0;
                HashMap hashMap = uy7.a;
                final long j = idcVar.offer_id;
                if (uy7.b(j)) {
                    ?? tLMethod = new TLMethod();
                    tLMethod.offer_msg_id = j1;
                    final int i = this.c;
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
                    mc mcVar = new mc((byte) 0);
                    final wue wueVar = this.d;
                    connectionsManager.sendRequestTyped(tLMethod, mcVar, new rjf() {
                        @Override
                        public final void a(Object obj, Object obj2) {
                            erd erdVar = (erd) obj;
                            jxb jxbVar = (jxb) obj2;
                            long j2 = j;
                            Context context2 = context;
                            int i2 = i;
                            wue wueVar2 = wueVar;
                            j41 j41Var = b0;
                            if (erdVar != null && erdVar.message != null) {
                                t75 p = uy7.p(context2, wueVar2, j41Var, i2, erdVar);
                                if (p == null) {
                                    uy7.g(j2);
                                    return;
                                }
                                dw7 dw7Var = new dw7(context2, i2, idcVar, erdVar, p, wueVar2, j41Var);
                                int i3 = ly7.y2;
                                boolean[] zArr = new boolean[1];
                                ky7 ky7Var = new ky7(zArr, r11, dw7Var, (byte) 0);
                                pm.i3(ky7Var, 5000L);
                                Runnable[] runnableArr = {c.F(i2).m(p, new p(zArr, ky7Var, dw7Var, (byte) 24))};
                                return;
                            }
                            uy7.g(j2);
                            mz7.v(context2, i2, wueVar2, j41Var, jxbVar, null);
                        }
                    });
                }
            } else {
                final Context context2 = s82Var.getContext();
                final int j12 = z77Var.j1();
                final idc idcVar2 = this.g0;
                HashMap hashMap2 = uy7.a;
                final long j2 = idcVar2.offer_id;
                final int i2 = this.c;
                if (uy7.k(i2, j2)) {
                    uy7.r(b0);
                } else if (uy7.b(j2)) {
                    ?? tLMethod2 = new TLMethod();
                    tLMethod2.offer_msg_id = j12;
                    ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(i2);
                    mc mcVar2 = new mc((byte) 0);
                    final wue wueVar2 = this.d;
                    connectionsManager2.sendRequestTyped(tLMethod2, mcVar2, new rjf() {
                        @Override
                        public final void a(Object obj, Object obj2) {
                            String str;
                            erd erdVar = (erd) obj;
                            jxb jxbVar = (jxb) obj2;
                            long j3 = j2;
                            Context context3 = context2;
                            wue wueVar3 = wueVar2;
                            int i3 = i2;
                            j41 j41Var = b0;
                            if (erdVar != null && erdVar.message != null) {
                                t75 p = uy7.p(context3, wueVar3, j41Var, i3, erdVar);
                                if (p == null) {
                                    uy7.g(j3);
                                    return;
                                }
                                grd grdVar = erdVar.gasless_message;
                                if (grdVar != null) {
                                    try {
                                        t75 a = t75.a(grdVar);
                                        List list = a.g;
                                        if (list == null) {
                                            list = Collections.singletonList(a);
                                        }
                                        Iterator it = list.iterator();
                                        while (true) {
                                            if (!it.hasNext()) {
                                                break;
                                            } else if (((t75) it.next()).e != 3) {
                                                a = null;
                                                break;
                                            }
                                        }
                                        p.f = a;
                                    } catch (Exception e) {
                                        qe4.g(e, true);
                                    }
                                }
                                idc idcVar3 = idcVar2;
                                fwc fwcVar = idcVar3.gift;
                                if (fwcVar != null) {
                                    str = mz7.j(fwcVar);
                                } else {
                                    str = "";
                                }
                                ly7 ly7Var = new ly7(context3, i3, idcVar3.gift, wueVar3);
                                ly7Var.c1(pm.X2(rf6.a0(null, null, 2131749430, str, mz7.n(idcVar3.amount))), rf6.M0(2131749429, null));
                                String M0 = rf6.M0(2131749396, null);
                                SpannableStringBuilder o = mz7.o(idcVar3.amount);
                                mqe mqeVar = ly7Var.X1;
                                mqeVar.g(M0, o, null, null);
                                mz7.c(ly7Var, idcVar3.amount, idcVar3.fee_bps, wueVar3);
                                fwc fwcVar2 = idcVar3.gift;
                                if (fwcVar2 != null) {
                                    mz7.b(ly7Var, fwcVar2);
                                    if (idcVar3.gift.availability_total > 0) {
                                        mqeVar.g(rf6.M0(2131750180, null), rf6.H(',', "Gift2QuantityIssued1", idcVar3.gift.availability_issued).concat(rf6.H(',', "Gift2QuantityIssued2", idcVar3.gift.availability_total)), null, null);
                                    }
                                }
                                ?? tLObject = new TLObject();
                                tLObject.offer_address = idcVar3.offer_address;
                                tLObject.price = idcVar3.amount;
                                fwc fwcVar3 = idcVar3.gift;
                                p.h = tLObject;
                                p.i = fwcVar3;
                                long j4 = idcVar3.offer_id;
                                boolean[] zArr = new boolean[1];
                                uy7.j(j4, Long.MAX_VALUE);
                                ly7Var.setOnDismissListener(new py7(zArr, j4, (byte) 1));
                                ly7Var.u2.setVisibility(0);
                                String M02 = rf6.M0(2131749466, null);
                                p01 p01Var = new p01(context3, i3, j12, idcVar3, wueVar3, ly7Var);
                                k61 k61Var = ly7Var.a2;
                                k61Var.i(M02, false, true);
                                k61Var.setOnClickListener(new kx5(ly7Var, p01Var, (byte) 15));
                                uj6 uj6Var = new uj6((byte) 11);
                                ly7Var.l2 = idcVar3.expires_at - 10;
                                ly7Var.m2 = uj6Var;
                                ly7Var.X0();
                                ly7Var.Z0(rf6.M0(2131749433, null));
                                ly7Var.o2 = 2131749476;
                                ly7Var.a1(p);
                                String str2 = str;
                                ly7Var.Y0(new bb7(zArr, j4, i3, str2, (byte) 15), new wu0(str2, j4, i3, idcVar3), new my7(context3, i3, wueVar3, ly7Var, (byte) 0));
                                ly7Var.show();
                                return;
                            }
                            uy7.g(j3);
                            if (jxbVar != null && "STARGIFT_ONCHAIN_SALE_ACTIVE".equals(jxbVar.text)) {
                                mz7.u(context3, wueVar3, rf6.M0(2131749414, null), null);
                            } else {
                                mz7.v(context3, i3, wueVar3, j41Var, jxbVar, null);
                            }
                        }
                    });
                }
            }
        }
        s82Var.invalidate();
    }

    @Override
    public final boolean J(float f, float f2, MotionEvent motionEvent) {
        int i;
        wr0 wr0Var;
        e eVar;
        fac facVar;
        int i2;
        e eVar2;
        fac facVar2;
        int i3;
        int f3;
        long j;
        long j2;
        int i4;
        e eVar3;
        TLObject O0;
        boolean z;
        String a0;
        wue wueVar;
        int i5;
        SpannableStringBuilder X2;
        boolean z2;
        int i6;
        e eVar4;
        ArrayList arrayList = this.l0;
        if (!arrayList.isEmpty()) {
            float f4 = 4.0f;
            float M = pm.M(4.0f) + this.p;
            float M2 = (this.n - pm.M(4.0f)) / 2.0f;
            int action = motionEvent.getAction();
            wue wueVar2 = this.d;
            int i7 = -1;
            s82 s82Var = this.a;
            if (action == 0) {
                this.n0 = -1;
                int i8 = 0;
                while (i8 < arrayList.size()) {
                    kq0 kq0Var = (kq0) arrayList.get(i8);
                    float M3 = (pm.M(f4) + M2) * i8;
                    RectF rectF = pm.P;
                    rectF.set(M3, M, M3 + M2, kq0Var.f + M);
                    if (rectF.contains(f, f2)) {
                        this.n0 = i8;
                        s82Var.W();
                        if (kq0Var.s == null) {
                            rq9 W = ave.W(ave.u0(ave.Yc, wueVar2), 6, 6);
                            kq0Var.s = W;
                            W.setCallback(s82Var);
                        }
                        kq0Var.s.setHotspot(f, f2);
                        kq0Var.s.setState(this.o0);
                        kq0Var.c(!kq0Var.m);
                        return true;
                    }
                    i8++;
                    f4 = 4.0f;
                }
                return false;
            } else if (motionEvent.getAction() == 1) {
                if (this.n0 != -1) {
                    s82Var.playSoundEffect(0);
                    kq0 kq0Var2 = (kq0) arrayList.get(this.n0);
                    rq9 rq9Var = kq0Var2.s;
                    if (rq9Var != null) {
                        rq9Var.setState(StateSet.NOTHING);
                    }
                    kq0Var2.c(false);
                    if (s82Var.getDelegate() != null && !kq0Var2.m && (wr0Var = kq0Var2.j) != null) {
                        final z77 z77Var = this.i;
                        if (z77Var != null) {
                            tl1 delegate = s82Var.getDelegate();
                            byte b = wr0Var.a;
                            if (b == 5) {
                                if (delegate != null) {
                                    eVar4 = delegate.I();
                                } else {
                                    eVar4 = null;
                                }
                                if (eVar4 != null) {
                                    sk.s0(eVar4, rf6.M0(2131749555, null), pm.X2(rf6.a0(null, null, 2131749556, nth.s(z77.E0(z77Var.k)))), rf6.M0(2131749557, null), true, new xc7(this, z77Var, eVar4, (byte) 28));
                                }
                            } else if (b == 6) {
                                fac facVar3 = z77Var.k;
                                if (facVar3 != null) {
                                    gac gacVar = facVar3.action;
                                    if (gacVar instanceof jdc) {
                                        jdc jdcVar = (jdc) gacVar;
                                        e R = LaunchActivity.R();
                                        Context context = s82Var.getContext();
                                        long E0 = z77.E0(z77Var.k);
                                        int j1 = z77Var.j1();
                                        int[] iArr = x05.F1;
                                        wk n = wk.n(jdcVar.price);
                                        xk xkVar = n.a;
                                        int i9 = this.c;
                                        xk xkVar2 = xk.a;
                                        if (xkVar == xkVar2) {
                                            f3 = gg7.w1(i9).r4.m.f();
                                        } else {
                                            f3 = gg7.w1(i9).r4.n.f();
                                        }
                                        wk j3 = wk.j((n.b * f3) / 1000, xkVar);
                                        fwc fwcVar = jdcVar.gift;
                                        StringBuilder sb = new StringBuilder();
                                        sb.append(fwcVar.title);
                                        sb.append(" #");
                                        String m = zo6.m(fwcVar.num, ',', sb);
                                        if (E0 >= 0) {
                                            j = 0;
                                            O0 = gg7.w1(i9).b2(Long.valueOf(E0));
                                            j2 = E0;
                                            i4 = j1;
                                            eVar3 = R;
                                        } else {
                                            j = 0;
                                            j2 = E0;
                                            i4 = j1;
                                            eVar3 = R;
                                            O0 = gg7.w1(i9).O0(Long.valueOf(-j2));
                                        }
                                        TLObject tLObject = O0;
                                        String d = n.d();
                                        String d2 = j3.d();
                                        if (xkVar == xk.b) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        LinearLayout j4 = dd8.j(context, 1);
                                        boolean z3 = z;
                                        j4.addView(new bxa(context, fwcVar, tLObject), g2i.t(-1, -2, 48, 0, -4, 0, 0));
                                        TextView textView = new TextView(context);
                                        bwe.X(textView, ave.d5, wueVar2);
                                        textView.setTextSize(1, 16.0f);
                                        if (xkVar == xkVar2) {
                                            a0 = rf6.a0(null, null, 2131749533, d, nth.s(j2), m, d2);
                                        } else {
                                            a0 = rf6.a0(null, null, 2131749532, d, nth.s(j2), m, d2);
                                        }
                                        textView.setText(pm.X2(a0));
                                        j4.addView(textView, g2i.t(-1, -2, 48, 24, 4, 24, 4));
                                        FrameLayout frameLayout = new FrameLayout(context);
                                        frameLayout.setClipChildren(false);
                                        frameLayout.setClipToPadding(false);
                                        mqe mqeVar = new mqe(context, wueVar2);
                                        frameLayout.addView(mqeVar, g2i.e(-1, -1, 119));
                                        zxa.X0(mqeVar, l0b.i(fwcVar.attributes, vwc.class));
                                        zxa.X0(mqeVar, l0b.i(fwcVar.attributes, twc.class));
                                        zxa.X0(mqeVar, l0b.i(fwcVar.attributes, zwc.class));
                                        j4.addView(frameLayout, g2i.t(-1, -2, 48, 23, 16, 23, 4));
                                        wk k = wk.k(fwcVar.value_usd_amount / Math.pow(10.0d, wj0.h().g("USD")), xkVar);
                                        if (k.c() > 0.0d && fwcVar.value_usd_amount > j) {
                                            wueVar = wueVar2;
                                            if (k.b >= j3.b) {
                                                int round = (int) Math.round((1.0d - (j3.c() / k.c())) * 100.0d);
                                                X2 = pm.X2(rf6.a0(null, null, 2131749582, vp1.o(round, "%"), fwcVar.title));
                                                if (round > 10) {
                                                    z2 = true;
                                                } else {
                                                    z2 = false;
                                                }
                                                i5 = 1;
                                            } else {
                                                i5 = 1;
                                                X2 = pm.X2(rf6.a0(null, null, 2131749585, vp1.o((int) Math.round(((j3.c() / k.c()) - 1.0d) * 100.0d), "%"), fwcVar.title));
                                                z2 = false;
                                            }
                                            TextView textView2 = new TextView(context);
                                            textView2.setTextSize(i5, 13.0f);
                                            textView2.setGravity(17);
                                            textView2.setText(X2);
                                            if (z2) {
                                                i6 = ave.j7;
                                            } else {
                                                i6 = ave.s6;
                                            }
                                            bwe.X(textView2, i6, wueVar);
                                            j4.addView(textView2, g2i.t(-1, -2, 49, 40, 12, 40, 9));
                                        } else {
                                            wueVar = wueVar2;
                                        }
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar, context);
                                        alertDialog$Builder.n(j4);
                                        alertDialog$Builder.j(n2b.e1(rf6.a0(null, null, 2131749550, d2), z3), new wt3(i4, i9, eVar3));
                                        alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                                        alertDialog$Builder.a.show();
                                    }
                                }
                            } else {
                                int i10 = 2131744897;
                                if (b == 7) {
                                    if (delegate != null) {
                                        eVar2 = delegate.I();
                                    } else {
                                        eVar2 = null;
                                    }
                                    if (eVar2 != null && (facVar2 = z77Var.k) != null) {
                                        gac gacVar2 = facVar2.action;
                                        if (gacVar2 instanceof gcc) {
                                            final gcc gccVar = (gcc) gacVar2;
                                            if (gccVar.prev_value) {
                                                i10 = 2131744908;
                                            }
                                            String M0 = rf6.M0(i10, null);
                                            if (gccVar.prev_value) {
                                                i3 = 2131744909;
                                            } else {
                                                i3 = 2131744898;
                                            }
                                            sk.s0(eVar2, M0, rf6.M0(i3, null), rf6.M0(2131744914, null), false, new Runnable(this) {
                                                public final tw7 b;

                                                {
                                                    this.b = this;
                                                }

                                                @Override
                                                public final void run() {
                                                    byte b2 = r4;
                                                    gcc gccVar2 = gccVar;
                                                    z77 z77Var2 = z77Var;
                                                    tw7 tw7Var = this.b;
                                                    switch (b2) {
                                                        case 0:
                                                            gg7.w1(tw7Var.c).w5(z77.E0(z77Var2.k), z77Var2.j1(), gccVar2.prev_value, null);
                                                            return;
                                                        default:
                                                            gg7.w1(tw7Var.c).w5(z77.E0(z77Var2.k), z77Var2.j1(), gccVar2.new_value, null);
                                                            return;
                                                    }
                                                }
                                            });
                                        }
                                    }
                                } else if (b == 8) {
                                    if (delegate != null) {
                                        eVar = delegate.I();
                                    } else {
                                        eVar = null;
                                    }
                                    if (eVar != null && (facVar = z77Var.k) != null) {
                                        gac gacVar3 = facVar.action;
                                        if (gacVar3 instanceof gcc) {
                                            final gcc gccVar2 = (gcc) gacVar3;
                                            if (gccVar2.new_value) {
                                                i10 = 2131744908;
                                            }
                                            String M02 = rf6.M0(i10, null);
                                            if (gccVar2.new_value) {
                                                i2 = 2131744907;
                                            } else {
                                                i2 = 2131744896;
                                            }
                                            sk.s0(eVar, M02, rf6.M0(i2, null), rf6.M0(2131744914, null), false, new Runnable(this) {
                                                public final tw7 b;

                                                {
                                                    this.b = this;
                                                }

                                                @Override
                                                public final void run() {
                                                    byte b2 = r4;
                                                    gcc gccVar22 = gccVar2;
                                                    z77 z77Var2 = z77Var;
                                                    tw7 tw7Var = this.b;
                                                    switch (b2) {
                                                        case 0:
                                                            gg7.w1(tw7Var.c).w5(z77.E0(z77Var2.k), z77Var2.j1(), gccVar22.prev_value, null);
                                                            return;
                                                        default:
                                                            gg7.w1(tw7Var.c).w5(z77.E0(z77Var2.k), z77Var2.j1(), gccVar22.new_value, null);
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
                    s82Var.W();
                    return false;
                }
                return false;
            } else if (motionEvent.getAction() == 3 && (i = this.n0) != -1) {
                kq0 kq0Var3 = (kq0) arrayList.get(i);
                rq9 rq9Var2 = kq0Var3.s;
                if (rq9Var2 != null) {
                    rq9Var2.setState(StateSet.NOTHING);
                }
                kq0Var3.c(false);
                this.n0 = -1;
                s82Var.W();
                return false;
            } else {
                return false;
            }
        }
        return false;
    }

    @Override
    public final void K(z77 z77Var, tl1 tl1Var) {
        fac facVar;
        fwc fwcVar;
        int i = z77Var.D;
        s82 s82Var = this.a;
        if (i == 33) {
            z77 z77Var2 = this.i;
            if (z77Var2 != null && (facVar = z77Var2.k) != null) {
                gac gacVar = facVar.action;
                if (gacVar instanceof idc) {
                    fwcVar = ((idc) gacVar).gift;
                } else if (gacVar instanceof jdc) {
                    fwcVar = ((jdc) gacVar).gift;
                } else {
                    return;
                }
                if ((fwcVar instanceof nxc) && !TextUtils.isEmpty(fwcVar.slug)) {
                    s82Var.playSoundEffect(0);
                    zxa zxaVar = new zxa(s82Var.getContext(), this.c, 0L, this.d, null);
                    zxaVar.p2(fwcVar.slug, (nxc) fwcVar, null);
                    zxaVar.show();
                }
            }
        } else if (tl1Var != null) {
            tl1Var.p(s82Var);
            s82Var.playSoundEffect(0);
        }
    }

    @Override
    public final void P(defpackage.z77 r20, boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tw7.P(z77, boolean):void");
    }

    @Override
    public final void T(z77 z77Var) {
        if (z77Var.D == 33) {
            this.n = Math.min(this.n, pm.M(220.0f));
            this.o = pm.M(78.0f);
        }
    }

    public final boolean W() {
        idc idcVar = this.g0;
        if (idcVar != null && this.h0) {
            long j = idcVar.offer_id;
            Long l = (Long) uy7.a.get(Long.valueOf(j));
            if (l == null || l.longValue() <= SystemClock.elapsedRealtime() || !uy7.b.contains(Long.valueOf(j))) {
                int i = this.c;
                if (uy7.k(i, j) || uy7.m(i, j)) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final CharSequence X(SpannableStringBuilder spannableStringBuilder, idc idcVar) {
        HashMap hashMap = uy7.a;
        CharSequence charSequence = null;
        if (idcVar.settled && !idcVar.accepted) {
            charSequence = rf6.M0(2131749420, null);
        } else if (!idcVar.accepted && !idcVar.declined) {
            if (idcVar.cancelled) {
                charSequence = rf6.M0(2131749419, null);
            } else if (idcVar.cancelling) {
                charSequence = rf6.M0(2131749424, null);
            } else {
                int max = Math.max(0, idcVar.expires_at - ConnectionsManager.getInstance(this.c).getCurrentTime());
                charSequence = idcVar.expired ? rf6.M0(2131749422, null) : max == 0 ? rf6.M0(2131749421, null) : pm.X2(rf6.a0(null, null, 2131749458, String.format(Locale.US, "%02d:%02d:%02d", Integer.valueOf(max / 3600), Integer.valueOf((max / 60) % 60), Integer.valueOf(max % 60))));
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
            i = pm.M(44.0f);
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
        Arrays.fill(fArr, pm.M(16.0f));
        float M = pm.M(6.0f);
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
        z77 z77Var = this.i;
        gac gacVar = z77Var.k.action;
        boolean z2 = gacVar instanceof idc;
        int i3 = this.c;
        String str = null;
        if (z2) {
            idc idcVar = (idc) gacVar;
            HashMap hashMap = uy7.a;
            this.i0 = Math.max(0, idcVar.expires_at - ConnectionsManager.getInstance(i3).getCurrentTime());
            boolean W = W();
            this.j0 = W;
            if (this.h0) {
                if (W) {
                    str = rf6.M0(2131748415, null);
                } else {
                    if (idcVar.buyer) {
                        i2 = 2131749413;
                    } else {
                        i2 = 2131749439;
                    }
                    str = rf6.M0(i2, null);
                }
            }
            CharSequence charSequence2 = str;
            CharSequence X = X(uy7.d(idcVar), idcVar);
            int i4 = this.n;
            if (this.h0 && !idcVar.buyer) {
                z = true;
            } else {
                z = false;
            }
            n(null, null, X, false, charSequence2, 11, null, i4, z);
            return;
        }
        int i5 = z77Var.D;
        if (i5 == 33) {
            jdc jdcVar = (jdc) gacVar;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "\n\n");
            if (jdcVar.accepted) {
                spannableStringBuilder.append((CharSequence) pm.X2(rf6.M0(2131749543, null)));
            } else if (jdcVar.declined) {
                spannableStringBuilder.append((CharSequence) pm.X2(rf6.M0(2131749540, null)));
            } else {
                int max = Math.max(0, jdcVar.expires_at - ConnectionsManager.getInstance(i3).getCurrentTime());
                if (max == 0) {
                    spannableStringBuilder.append((CharSequence) pm.X2(rf6.M0(2131749542, null)));
                } else {
                    int i6 = max / 60;
                    if (max / 3600 > 0) {
                        G = rf6.G(i, "ShortHoursAgo", new Object[0]) + " " + rf6.G(i6 % 60, "ShortMinutesAgo", new Object[0]);
                    } else {
                        G = rf6.G(i6, "ShortMinutesAgo", new Object[0]);
                    }
                    if (G.endsWith(".")) {
                        G = os2.n(1, 0, G);
                    }
                    zo6.v(null, null, 2131749541, new Object[]{G}, spannableStringBuilder);
                }
            }
            n(null, null, spannableStringBuilder, false, null, 11, null, this.n, false);
        } else if (i5 == 34) {
            n(null, null, charSequence, false, null, 11, null, this.n, false);
        } else if (i5 == 35) {
            gcc gccVar = (gcc) gacVar;
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            String t = nth.t(gg7.w1(i3).b2(Long.valueOf(z77.E0(z77Var.k))));
            if (gccVar.new_value) {
                if (z77Var.b4()) {
                    X22 = rf6.M0(2131744903, null);
                } else {
                    X22 = pm.X2(rf6.a0(null, null, 2131744906, t));
                }
                spannableStringBuilder2.append(X22);
            } else {
                if (z77Var.b4()) {
                    X2 = rf6.M0(2131744892, null);
                } else {
                    X2 = pm.X2(rf6.a0(null, null, 2131744895, t));
                }
                spannableStringBuilder2.append(X2);
            }
            if (gccVar.new_value) {
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(rf6.M0(2131744913, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(rf6.M0(2131744912, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(rf6.M0(2131744911, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(rf6.M0(2131744910, null)));
            } else {
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(rf6.M0(2131744902, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(rf6.M0(2131744901, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(rf6.M0(2131744900, null)));
                spannableStringBuilder2.append((CharSequence) "\n\n");
                spannableStringBuilder2.append((CharSequence) V(rf6.M0(2131744899, null)));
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
            s82 s82Var = this.a;
            s82Var.d0(f4, f5);
            float f6 = 4.0f;
            float M = pm.M(4.0f) + this.p;
            float f7 = 2.0f;
            float M2 = (this.n - pm.M(4.0f)) / 2.0f;
            int i4 = 0;
            while (i4 < arrayList.size()) {
                kq0 kq0Var = (kq0) arrayList.get(i4);
                float b = kq0Var.b();
                float M3 = (pm.M(f6) + M2) * i4;
                float f8 = M3 + M2;
                RectF rectF = this.t0;
                rectF.set(M3, M, f8, kq0Var.f + M);
                canvas.save();
                if (b != 1.0f) {
                    f = f6;
                    canvas.scale(b, b, rectF.centerX(), rectF.centerY());
                } else {
                    f = f6;
                }
                float[] fArr = this.p0;
                Arrays.fill(fArr, pm.M(Math.min(6.75f, oia.U0)));
                if ((kq0Var.g & 9) == 9) {
                    float M4 = pm.M(oia.U0);
                    fArr[7] = M4;
                    fArr[6] = M4;
                }
                if ((kq0Var.g & 10) == 10) {
                    float M5 = pm.M(oia.U0);
                    fArr[5] = M5;
                    fArr[4] = M5;
                }
                this.q0.rewind();
                this.q0.addRoundRect(rectF, fArr, Path.Direction.CW);
                canvas.drawPath(this.q0, s82Var.N(1.0f, 1));
                canvas.save();
                canvas.clipPath(this.q0);
                rq9 rq9Var = kq0Var.s;
                if (rq9Var != null) {
                    int i5 = (int) M;
                    rq9Var.setBounds((int) M3, i5, (int) f8, kq0Var.f + i5);
                    kq0Var.s.setAlpha(255);
                    kq0Var.s.draw(canvas);
                }
                canvas.restore();
                canvas.save();
                if (kq0Var.t != null) {
                    i = pm.M(26.0f);
                } else {
                    i = 0;
                }
                float j = kq0Var.h.j();
                if (kq0Var.t != null) {
                    i2 = pm.M(f);
                } else {
                    i2 = 0;
                }
                float f9 = i;
                float x = vp1.x(M2 - (j + i2), f9, f7, M3);
                Drawable drawable = kq0Var.t;
                if (drawable != null) {
                    int i6 = (int) x;
                    f2 = f7;
                    drawable.setBounds(i6, (int) (((kq0Var.f - pm.M(24.0f)) / f7) + M), pm.M(24.0f) + i6, pm.M(24.0f) + ((int) (((kq0Var.f - pm.M(24.0f)) / f2) + M)));
                    Drawable drawable2 = kq0Var.t;
                    if (kq0Var.m) {
                        i3 = 128;
                    } else {
                        i3 = 255;
                    }
                    drawable2.setAlpha(i3);
                    kq0Var.t.draw(canvas);
                    x += f9;
                } else {
                    f2 = f7;
                }
                kq0Var.h.p = Math.max(1, (((int) M2) - pm.M(15.0f)) - i);
                ore oreVar = kq0Var.h;
                float M6 = (pm.M(40.0f) / f2) + M;
                if (kq0Var.m) {
                    f3 = 0.5f;
                } else {
                    f3 = 1.0f;
                }
                oreVar.f(canvas, x, M6, f3);
                canvas.restore();
                canvas.restore();
                i4++;
                f6 = f;
                f7 = f2;
            }
        }
    }

    @Override
    public final void r(Canvas canvas, z77 z77Var) {
        idc idcVar = this.g0;
        if (idcVar != null && this.k0 != null && (idcVar.gift instanceof nxc)) {
            float M = this.u + this.w + pm.M(10.0f) + pm.M(1.9805f);
            float M2 = (this.v - pm.M(10.0f)) - pm.M(1.7f);
            int M3 = (int) ((M + pm.M(48.0f)) - pm.M(40.800003f));
            int i = (int) M2;
            this.k0.setBounds(M3 - pm.M(39.0f), i, M3, pm.M(42.6f) + i);
            this.k0.draw(canvas);
        }
        idc idcVar2 = this.g0;
        s82 s82Var = this.a;
        if (idcVar2 != null && this.h0 && this.i != null) {
            boolean W = W();
            boolean z = this.j0;
            if (W != z) {
                this.j0 = !z;
                s82Var.post(new dr7(this, this.i, (byte) 13));
            }
        }
        idc idcVar3 = this.g0;
        if (idcVar3 != null && this.h0 && this.i != null && this.H != null) {
            HashMap hashMap = uy7.a;
            int i2 = idcVar3.expires_at;
            int i3 = this.c;
            int max = Math.max(0, i2 - ConnectionsManager.getInstance(i3).getCurrentTime());
            int i4 = this.i0;
            if (max <= 0) {
                if (i4 != 0) {
                    this.i0 = 0;
                    this.h0 = uy7.i(i3, this.g0);
                    s82Var.post(new dr7(this, this.i, (byte) 13));
                    return;
                }
                return;
            }
            if (max != i4) {
                this.i0 = max;
                this.H.a(this.H.c, this.g, X(uy7.d(this.g0), this.g0));
            }
            s82Var.postInvalidateDelayed(1016 - (System.currentTimeMillis() % 1000));
        }
    }

    @Override
    public final int t(z77 z77Var) {
        if (z77Var.D == 33) {
            return pm.M(78.0f);
        }
        return 0;
    }

    @Override
    public final float w(z77 z77Var) {
        if (z77Var.D == 35) {
            return 1.2f;
        }
        return 1.0f;
    }

    @Override
    public final float y() {
        if (this.g0 != null) {
            return this.a.P("paintChatActionText").getTextSize();
        }
        z77 z77Var = this.i;
        if (z77Var != null && z77Var.D == 35) {
            return pm.M(14.3f);
        }
        return super.y();
    }
}
