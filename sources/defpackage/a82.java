package defpackage;

import android.animation.AnimatorSet;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.location.LocationManager;
import android.media.ExifInterface;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class a82 extends h42 implements hrd, a38 {
    public boolean A0;
    public boolean B0;
    public Location C0;
    public Location D0;
    public int E0;
    public boolean F0;
    public boolean G0;
    public boolean H0;
    public y72 I0;
    public final byte J0;
    public int K0;
    public int L0;
    public final ImageView M;
    public int M0;
    public final t7 N;
    public int N0;
    public final LinearLayout O;
    public float O0;
    public final TextView P;
    public final int[] P0;
    public final u4b Q;
    public int Q0;
    public boolean R;
    public int R0;
    public vx6 S;
    public int S0;
    public TextureView T;
    public boolean T0;
    public boolean U;
    public float U0;
    public boolean V;
    public final gc V0;
    public final Paint W;
    public int W0;
    public boolean X0;
    public Object Y0;
    public int Z0;
    public final RectF a0;
    public SurfaceView a1;
    public mc5 b0;
    public int b1;
    public zv5 c0;
    public int c1;
    public uv5 d0;
    public int d1;
    public float e0;
    public boolean f0;
    public final View g0;
    public final me h0;
    public final yp6 i0;
    public final cw j0;
    public final oo9 k0;
    public final x72 l0;
    public final ImageView m0;
    public final v52 n0;
    public boolean o0;
    public boolean p0;
    public boolean q0;
    public boolean r0;
    public boolean s0;
    public final long t0;
    public final Paint u0;
    public AnimatorSet v0;
    public boolean w0;
    public boolean x0;
    public boolean y0;
    public boolean z0;

    public a82(t42 t42Var, Context context, final krd krdVar, boolean z) {
        super(t42Var, krdVar, context);
        final rx1 rx1Var;
        int i;
        boolean z2;
        boolean z3;
        this.W = new Paint();
        this.a0 = new RectF();
        this.p0 = true;
        this.q0 = false;
        this.r0 = false;
        this.s0 = true;
        this.u0 = new Paint();
        this.w0 = true;
        int M = an.M(120.0f);
        this.K0 = M;
        this.L0 = M;
        this.M0 = -1;
        this.N0 = Integer.MAX_VALUE;
        this.O0 = 1.0f;
        this.P0 = new int[2];
        this.R0 = Integer.MAX_VALUE;
        this.U0 = -1.0f;
        this.V0 = new gc(this, (byte) 6);
        this.c1 = -1;
        this.d1 = -1;
        an.b0();
        t42 t42Var2 = this.d;
        e eVar = t42Var2.n1;
        if (eVar instanceof rx1) {
            rx1Var = (rx1) eVar;
        } else {
            rx1Var = null;
        }
        long k0 = t42Var2.k0();
        this.t0 = k0;
        if (this.d.S0) {
            this.J0 = (byte) 7;
            i = 7;
        } else if (z && rx1Var != null && rx1Var.h == null && !rx1Var.f8() && !zfe.D(rx1Var.j())) {
            this.J0 = (byte) 1;
            i = 1;
        } else {
            this.J0 = (byte) 0;
            i = 0;
        }
        e38.e().b(this, e38.E4);
        e38.e().b(this, e38.F4);
        this.y0 = false;
        this.x0 = false;
        this.z0 = false;
        yp6 yp6Var = this.i0;
        if (yp6Var != null) {
            yp6Var.F();
        }
        x72 x72Var = this.l0;
        if (x72Var != null) {
            x72Var.F();
        }
        if (getParentActivity() != null && getParentActivity().checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.r0 = z2;
        u4b a = this.d.k2.E().a(0, 2131232517);
        a.N();
        a.H0 = new h40(this, (byte) 3);
        this.Q = a;
        a.setVisibility(8);
        a.setSearchFieldHint(qo6.M0(2131745398, null));
        a.setContentDescription(qo6.M0(2131745398, null));
        EditTextBoldCursor searchField = a.getSearchField();
        int i2 = ord.d5;
        qsd.X(searchField, i2, krdVar);
        qsd.v(searchField, i2, krdVar);
        qsd.D(searchField, ord.Ge, krdVar);
        new FrameLayout.LayoutParams(-1, an.M(21.0f)).gravity = 83;
        me meVar = new me((byte) 10, context, this);
        this.h0 = meVar;
        meVar.setWillNotDraw(false);
        View view = new View(context);
        this.g0 = view;
        view.setBackgroundDrawable(new wd1(ord.B0().o()));
        t7 t7Var = new t7(context, null, 0, ord.u0(ord.dj, this.c), false, krdVar);
        this.N = t7Var;
        t7Var.setClickable(true);
        t7Var.setSubMenuOpenSide(2);
        t7Var.setAdditionalXOffset(an.M(10.0f));
        t7Var.setAdditionalYOffset(-an.M(10.0f));
        t7Var.d(2, 2131232228, null, qo6.M0(2131748329, null), true, false, krdVar);
        t7Var.d(3, 2131232364, null, qo6.M0(2131745510, null), true, false, krdVar);
        t7Var.d(4, 2131232199, null, qo6.M0(2131748917, null), true, false, krdVar);
        t7Var.setContentDescription(qo6.M0(2131754834, null));
        int M2 = an.M(40.0f);
        int i3 = ord.fj;
        int u0 = ord.u0(i3, this.c);
        int i4 = ord.gj;
        e4a g0 = ord.g0(M2, u0, ord.u0(i4, this.c));
        m6h.a(t7Var);
        t7Var.setTranslationZ(an.M(2.0f));
        sk skVar = joe.a;
        t7Var.setOutlineProvider(skVar);
        msd M3 = qsd.M(i3);
        msd M4 = qsd.M(i4);
        t7Var.setBackground(g0);
        qsd.j(t7Var, g0, M3, M4, krdVar);
        t7Var.setIcon(2131232229);
        meVar.addView(t7Var, tzg.d(40, 40.0f, 53, 0.0f, 12.0f, 12.0f, 0.0f));
        t7Var.setOnClickListener(new t91(this, (byte) 13));
        t7Var.setDelegate(new p72(this));
        ImageView imageView = new ImageView(context);
        this.M = imageView;
        e4a g02 = ord.g0(an.M(40.0f), ord.u0(i3, this.c), ord.u0(i4, this.c));
        m6h.a(imageView);
        imageView.setTranslationZ(an.M(2.0f));
        imageView.setOutlineProvider(skVar);
        msd M5 = qsd.M(i3);
        msd M6 = qsd.M(i4);
        imageView.setBackground(g02);
        qsd.j(imageView, g02, M5, M6, krdVar);
        imageView.setImageResource(2131232120);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i5 = ord.ej;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        qsd.s(imageView, i5, krdVar, mode);
        imageView.setTag(Integer.valueOf(i5));
        imageView.setContentDescription(qo6.M0(2131754826, null));
        meVar.addView(imageView, tzg.d(40, 40.0f, 85, 0.0f, 0.0f, 12.0f, 12.0f));
        imageView.setOnClickListener(new pe1(this, krdVar, (byte) 11));
        LinearLayout linearLayout = new LinearLayout(context);
        this.O = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(0, an.M(160.0f), 0, 0);
        linearLayout.setVisibility(8);
        addView(linearLayout, tzg.c(-1.0f, -1));
        linearLayout.setOnTouchListener(new q72((byte) 0));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(2131231650);
        qsd.s(imageView2, ord.Q5, krdVar, mode);
        linearLayout.addView(imageView2, tzg.o(-2, -2));
        TextView textView = new TextView(context);
        int i6 = ord.R5;
        qsd.X(textView, i6, krdVar);
        textView.setGravity(17);
        textView.setTypeface(an.o());
        sw2.q(17.0f, 1, 2131747748, textView, null);
        TextView l = de9.l(linearLayout, textView, tzg.t(-2, -2, 17, 0, 11, 0, 0), context);
        this.P = l;
        qsd.X(l, i6, krdVar);
        l.setGravity(17);
        l.setTextSize(1, 15.0f);
        l.setPadding(an.M(40.0f), 0, an.M(40.0f), 0);
        linearLayout.addView(l, tzg.t(-2, -2, 17, 0, 6, 0, 0));
        cw cwVar = new cw(this, context, krdVar, (byte) 9);
        this.j0 = cwVar;
        setBlur3Capture(cwVar);
        this.n = true;
        cwVar.setClipToPadding(false);
        yp6 yp6Var2 = new yp6(context, i, k0, true, krdVar, this.d.S0, false, false);
        this.i0 = yp6Var2;
        cwVar.setAdapter(yp6Var2);
        t42 t42Var3 = this.d;
        if (t42Var3 != null && (t42Var3.L0 || t42Var3.T0)) {
            z3 = true;
        } else {
            z3 = false;
        }
        yp6Var2.a0 = z3;
        cwVar.setItemAnimator(null);
        yp6Var2.O(this.r0, this.q0);
        cwVar.setVerticalScrollBarEnabled(false);
        cwVar.z1();
        v52 v52Var = new v52(this, cwVar);
        this.n0 = v52Var;
        cwVar.setLayoutManager(v52Var);
        addView(cwVar, tzg.e(-1, -1, 51));
        cwVar.setOnScrollListener(new w72(this, (byte) 0));
        cwVar.setOnItemClickListener(new co9(this) {
            public final a82 b;

            {
                this.b = this;
            }

            @Override
            public final void e(int i7, View view2) {
                byte b = r4;
                krd krdVar2 = krdVar;
                rx1 rx1Var2 = rx1Var;
                a82 a82Var = this.b;
                switch (b) {
                    case 0:
                        a82Var.o0(rx1Var2, krdVar2, i7);
                        return;
                    default:
                        a82Var.k0(rx1Var2, krdVar2, i7);
                        return;
                }
            }
        });
        yp6Var2.P(this.K0);
        addView(meVar, indexOfChild(cwVar), tzg.e(-1, -1, 51));
        zv5 onCreateMapView = ((yhg) a.j()).onCreateMapView(context);
        this.c0 = onCreateMapView;
        jq2 jq2Var = (jq2) onCreateMapView;
        jq2Var.c = new p72(this);
        jq2Var.d = new a31(this, krdVar, (byte) 24);
        new Thread(new s72(this, onCreateMapView, (byte) 0)).start();
        ImageView imageView3 = new ImageView(context);
        this.m0 = imageView3;
        imageView3.setImageResource(2131231657);
        meVar.addView(imageView3, tzg.e(28, 48, 49));
        oo9 oo9Var = new oo9(context, krdVar);
        this.k0 = oo9Var;
        oo9Var.setSections(true);
        oo9Var.setClipToPadding(false);
        oo9Var.setVisibility(8);
        oo9Var.setLayoutManager(new xh6(1, false));
        x72 x72Var2 = new x72(this, context, krdVar, this.d.S0);
        this.l0 = x72Var2;
        x72Var2.n = new p72(this);
        oo9Var.setItemAnimator(null);
        addView(oo9Var, tzg.e(-1, -1, 51));
        a(oo9Var);
        if (this.d.K4 != null) {
            this.S = new vx6(new o72(this, (byte) 9));
        }
        oo9Var.setOnScrollListener(new w72(this, (byte) 1));
        oo9Var.setOnItemClickListener(new co9(this) {
            public final a82 b;

            {
                this.b = this;
            }

            @Override
            public final void e(int i7, View view2) {
                byte b = r4;
                krd krdVar2 = krdVar;
                rx1 rx1Var2 = rx1Var;
                a82 a82Var = this.b;
                switch (b) {
                    case 0:
                        a82Var.o0(rx1Var2, krdVar2, i7);
                        return;
                    default:
                        a82Var.k0(rx1Var2, krdVar2, i7);
                        return;
                }
            }
        });
        y0();
    }

    private int getBottomInset() {
        h0();
        return an.Y1(0.0f, getDefaultBottomInset(), getMinBottomInset());
    }

    private int getBottomRoom() {
        return this.f - this.h;
    }

    private int getDefaultBottomInset() {
        if (h0()) {
            return an.M(8.0f) + getBottomRoom();
        }
        return getMinBottomInset();
    }

    private Location getLastLocation() {
        LocationManager locationManager = (LocationManager) a.b.getSystemService("location");
        List<String> providers = locationManager.getProviders(true);
        Location location = null;
        for (int size = providers.size() - 1; size >= 0; size--) {
            location = locationManager.getLastKnownLocation(providers.get(size));
            if (location != null) {
                return location;
            }
        }
        return location;
    }

    private lq6 getLocationController() {
        return this.d.n1.getLocationController();
    }

    private int getMapContentHeight() {
        return an.M(10.0f) + this.L0 + this.b1;
    }

    private int getMapExtraTop() {
        return an.M(8.0f) + this.d.W.c;
    }

    private cw5 getMapTarget() {
        Location location;
        if (this.G0 && (location = this.D0) != null) {
            return new cw5(location.getLatitude(), this.D0.getLongitude());
        }
        Location location2 = this.C0;
        if (location2 != null) {
            return new cw5(location2.getLatitude(), this.C0.getLongitude());
        }
        return null;
    }

    private kq7 getMessagesController() {
        return this.d.n1.getMessagesController();
    }

    private int getMinBottomInset() {
        if (h0()) {
            return getDefaultBottomInset();
        }
        return Math.min(getBottomRoom(), this.d.W.e);
    }

    private Activity getParentActivity() {
        e eVar;
        t42 t42Var = this.d;
        if (t42Var != null && (eVar = t42Var.n1) != null) {
            return eVar.getParentActivity();
        }
        return null;
    }

    private mfe getUserConfig() {
        return this.d.n1.getUserConfig();
    }

    @Override
    public final void A(boolean z) {
        int i;
        this.T0 = z;
        if (z) {
            this.d.getClass();
            i = 0;
        } else {
            i = 8;
        }
        this.Q.setVisibility(i);
    }

    public final void A0() {
        if (this.c0 != null && this.h0 != null && getMeasuredHeight() != 0) {
            cw cwVar = this.j0;
            pp9 N = cwVar.N(0);
            if (N != null) {
                View view = N.a;
                int bottom = view.getBottom();
                yp6 yp6Var = this.i0;
                int b = yp6Var.b();
                int i = 1;
                while (true) {
                    if (i < b) {
                        if (yp6Var.d(i) != 11) {
                            pp9 N2 = cwVar.N(i);
                            if (N2 == null) {
                                break;
                            }
                            bottom = Math.max(bottom, N2.a.getBottom());
                        }
                        i++;
                    } else {
                        this.M0 = bottom - view.getBottom();
                        break;
                    }
                }
            }
            int i2 = this.M0;
            if (i2 < 0) {
                int M = an.M(66.0f);
                byte b2 = this.J0;
                if (b2 != 1 && b2 != 7 && b2 != 8) {
                    i2 = M;
                } else {
                    i2 = an.M(66.0f) + M;
                }
            }
            int measuredHeight = (cwVar.getMeasuredHeight() - getDefaultBottomInset()) - i2;
            int measuredHeight2 = getMeasuredHeight() + getMapExtraTop();
            int max = Math.max(an.M(120.0f), measuredHeight - cwVar.getPaddingTop());
            if (measuredHeight2 != this.L0 || max != this.K0) {
                this.L0 = measuredHeight2;
                this.K0 = max;
                an.h3(new o72(this, (byte) 3));
            }
        }
    }

    @Override
    public final void B() {
        this.V = false;
        z0();
    }

    @Override
    public final void G() {
        boolean z;
        t42 t42Var = this.d;
        if (t42Var != null && !t42Var.J) {
            z = true;
        } else {
            z = false;
        }
        this.i0.X = z;
    }

    @Override
    public final void H(boolean z) {
        if (z) {
            this.i0.X = false;
        }
    }

    @Override
    public final void K() {
        zv5 zv5Var = this.c0;
        if (zv5Var != null && this.A0) {
            try {
                ((jq2) zv5Var).y();
            } catch (Exception e) {
                mk4.g(e, true);
            }
        }
        this.B0 = false;
        z0();
    }

    @Override
    public final void L(int i, int i2) {
        int i3;
        int i4;
        t42 t42Var = this.d;
        if (!t42Var.k2.Q && t42Var.B2.J() <= an.M(20.0f)) {
            if (t42Var.l()) {
                i4 = (int) (i2 / 3.5f);
            } else {
                i4 = (i2 / 5) << 1;
            }
            i3 = i4 - an.M(52.0f);
            if (i3 < 0) {
                i3 = 0;
            }
            t42Var.M = true;
        } else {
            t42Var.M = false;
            i3 = 0;
        }
        this.j0.y1(0, i3, 0, getMinBottomInset());
        this.k0.y1(0, 0, 0, this.f);
    }

    @Override
    public final void M() {
        zv5 zv5Var = this.c0;
        if (zv5Var != null && this.A0) {
            try {
                ((jq2) zv5Var).z();
            } catch (Throwable th) {
                mk4.g(th, true);
            }
        }
        this.B0 = true;
        z0();
    }

    @Override
    public final void R(n00 n00Var) {
        this.O0 = n00Var.v;
        t0();
    }

    @Override
    public final void T(h42 h42Var) {
        long j;
        setHeaderTitle(qo6.M0(2131745012, null));
        if (((pga) ((jq2) this.c0).b).getParent() == null) {
            FrameLayout.LayoutParams e = tzg.e(-1, an.M(10.0f) + this.K0, 51);
            me meVar = this.h0;
            meVar.addView((pga) ((jq2) this.c0).b, 0, e);
            meVar.addView(this.g0, 1, tzg.c(-1.0f, -1));
        }
        this.V = true;
        zv5 zv5Var = this.c0;
        if (zv5Var != null && this.A0) {
            try {
                ((jq2) zv5Var).z();
            } catch (Throwable th) {
                mk4.g(th, true);
            }
        }
        this.B0 = true;
        s0();
        z0();
        mc5 mc5Var = this.b0;
        if (mc5Var != null) {
            try {
                mc5Var.k(true);
            } catch (Exception e2) {
                mk4.g(e2, true);
            }
        }
        g0();
        boolean I = this.d.g3.I();
        o72 o72Var = new o72(this, (byte) 1);
        if (I) {
            j = 200;
        } else {
            j = 0;
        }
        an.i3(o72Var, j);
        this.n0.g1(0, 0);
        x0();
    }

    @Override
    public final void V() {
        this.j0.E0(0);
    }

    @Override
    public final boolean Z() {
        return false;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.u6));
        hashSet.add(Integer.valueOf(ord.A6));
        hashSet.add(Integer.valueOf(ord.h5));
        hashSet.add(Integer.valueOf(ord.U6));
        hashSet.add(Integer.valueOf(ord.V6));
        hashSet.add(Integer.valueOf(ord.xi));
        hashSet.add(Integer.valueOf(ord.Bi));
        hashSet.add(Integer.valueOf(ord.Xi));
        hashSet.add(Integer.valueOf(ord.aj));
        hashSet.add(Integer.valueOf(ord.O7));
        hashSet.add(Integer.valueOf(ord.N7));
        hashSet.add(Integer.valueOf(ord.M7));
        hashSet.add(Integer.valueOf(ord.L7));
        hashSet.add(Integer.valueOf(ord.K7));
        hashSet.add(Integer.valueOf(ord.J7));
        hashSet.add(Integer.valueOf(ord.I7));
        hashSet.add(Integer.valueOf(ord.D7));
        hashSet.add(Integer.valueOf(ord.X6));
        hashSet.add(Integer.valueOf(ord.c6));
    }

    @Override
    public final void b0(hs hsVar) {
        boolean z;
        hsVar.a(this.S0);
        hsVar.d(this.R);
        hsVar.d(this.U);
        TextureView textureView = this.T;
        if (textureView != null && textureView.isAttachedToWindow()) {
            z = true;
        } else {
            z = false;
        }
        hsVar.d(z);
    }

    public final void c0(uv5 uv5Var) {
        Object obj = new Object();
        this.Y0 = obj;
        this.X0 = true;
        mc5 mc5Var = this.b0;
        sl2 sl2Var = new sl2(this, obj, (byte) 14);
        us4 us4Var = mc5Var.a;
        mm0 mm0Var = ((ic5) uv5Var).a;
        kc5 kc5Var = new kc5(sl2Var, (byte) 0);
        us4Var.getClass();
        try {
            g4h.i(mm0Var, "CameraUpdate must not be null.");
            whg whgVar = (whg) us4Var.b;
            cx5 cx5Var = mm0Var.a;
            xgf xgfVar = new xgf(kc5Var);
            Parcel R = whgVar.R();
            qsf.c(R, cx5Var);
            qsf.c(R, xgfVar);
            whgVar.V(R, 6);
        } catch (RemoteException e) {
            yaf.j(e);
        }
    }

    public final void d0() {
        me meVar;
        if (this.c0 != null && (meVar = this.h0) != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) meVar.getLayoutParams();
            if (layoutParams != null) {
                int i = layoutParams.height;
                int i2 = this.L0;
                if (i != i2) {
                    layoutParams.height = i2;
                    meVar.setLayoutParams(layoutParams);
                }
            }
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ((pga) ((jq2) this.c0).b).getLayoutParams();
            if (layoutParams2 != null && layoutParams2.height != getMapContentHeight() - this.Z0) {
                layoutParams2.height = getMapContentHeight() - this.Z0;
                ((pga) ((jq2) this.c0).b).setLayoutParams(layoutParams2);
            }
            this.i0.P(this.K0);
            cw cwVar = this.j0;
            pp9 N = cwVar.N(0);
            if (N != null) {
                View view = N.a;
                if (view.getLayoutParams() != null && view.getLayoutParams().height != this.K0) {
                    view.getLayoutParams().height = this.K0;
                    view.requestLayout();
                }
            }
            v52 v52Var = this.n0;
            v52Var.M = 0;
            v52Var.o1();
            cwVar.requestLayout();
            x0();
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = e38.E4;
        yp6 yp6Var = this.i0;
        int i4 = 0;
        if (i == i3) {
            this.r0 = false;
            this.q0 = false;
            u0();
            if (yp6Var != null) {
                yp6Var.O(this.r0, this.q0);
            }
            mc5 mc5Var = this.b0;
            if (mc5Var != null) {
                try {
                    mc5Var.k(true);
                } catch (Exception e) {
                    mk4.g(e, true);
                }
            }
        } else if (i == e38.F4) {
            this.r0 = true;
            this.q0 = false;
            if (yp6Var != null) {
                yp6Var.O(true, false);
            }
        }
        g0();
        if (this.T0) {
            this.d.getClass();
        } else {
            i4 = 8;
        }
        this.Q.setVisibility(i4);
    }

    @Override
    public final void f(Canvas canvas, RectF rectF) {
        Canvas canvas2;
        pga pgaVar;
        h(canvas, rectF, this.O, false);
        me meVar = this.h0;
        if (meVar != null && meVar.getVisibility() == 0 && meVar.getAlpha() > 0.0f) {
            float x = meVar.getX();
            float y = meVar.getY();
            float measuredWidth = x + meVar.getMeasuredWidth();
            float measuredHeight = (meVar.getMeasuredHeight() + y) - this.S0;
            if (measuredHeight > y && rectF.intersects(x, y, measuredWidth, measuredHeight)) {
                canvas.save();
                canvas.clipRect(x, y, measuredWidth, measuredHeight);
                int u0 = ord.u0(ord.b5, this.c);
                Paint paint = this.W;
                paint.setColor(u0);
                canvas2 = canvas;
                canvas2.drawRect(x, y, measuredWidth, measuredHeight, paint);
                if (!this.R) {
                    zv5 zv5Var = this.c0;
                    if (zv5Var != null) {
                        pgaVar = (pga) ((jq2) zv5Var).b;
                    } else {
                        pgaVar = null;
                    }
                    if (pgaVar != null && pgaVar.getParent() == meVar && pgaVar.getVisibility() == 0 && pgaVar.getAlpha() > 0.0f) {
                        TextureView textureView = this.T;
                        if ((textureView != null && textureView.isAttachedToWindow()) || this.U) {
                            h(canvas2, rectF, pgaVar, false);
                        } else if (this.S != null) {
                            float x2 = pgaVar.getX() + x;
                            float y2 = pgaVar.getY() + y;
                            float x3 = pgaVar.getX() + x + pgaVar.getWidth();
                            float y3 = pgaVar.getY() + y + pgaVar.getHeight();
                            RectF rectF2 = this.a0;
                            rectF2.set(x2, y2, x3, y3);
                            this.S.a(canvas2, rectF2, pgaVar.getAlpha());
                        }
                    }
                    h(canvas2, rectF, this.g0, false);
                    h(canvas2, rectF, this.m0, false);
                }
                canvas2.restore();
                h(canvas2, rectF, this.j0, false);
                h(canvas2, rectF, this.k0, false);
            }
        }
        canvas2 = canvas;
        h(canvas2, rectF, this.j0, false);
        h(canvas2, rectF, this.k0, false);
    }

    public final void f0() {
        boolean z;
        t7 t7Var = this.N;
        if (t7Var != null) {
            t7Var.setIconColor(ord.u0(ord.dj, this.c));
            this.N.I(ord.u0(ord.A8, this.c));
            this.N.O(ord.u0(ord.z8, this.c), true);
            this.N.O(ord.u0(ord.y8, this.c), false);
        }
        if (this.b0 != null) {
            if (ord.I.o() || an.B(ord.u0(ord.X5, this.c)) < 0.721f) {
                z = true;
            } else {
                z = false;
            }
            boolean z2 = this.o0;
            if (z) {
                if (!z2) {
                    this.o0 = true;
                    this.b0.i(((yhg) a.j()).loadRawResourceStyle(a.b, 2131624104));
                }
            } else if (z2) {
                this.o0 = false;
                this.b0.i(null);
            }
        }
    }

    public final void g0() {
        if (getMeasuredHeight() != 0 && this.c0 != null) {
            int N0 = this.d.N0();
            cw cwVar = this.j0;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) cwVar.getLayoutParams();
            layoutParams.topMargin = N0;
            cwVar.setLayoutParams(layoutParams);
            me meVar = this.h0;
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) meVar.getLayoutParams();
            layoutParams2.topMargin = 0;
            layoutParams2.height = this.L0;
            meVar.setLayoutParams(layoutParams2);
            oo9 oo9Var = this.k0;
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) oo9Var.getLayoutParams();
            layoutParams3.topMargin = N0;
            oo9Var.setLayoutParams(layoutParams3);
            int i = this.K0;
            yp6 yp6Var = this.i0;
            yp6Var.P(i);
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) ((pga) ((jq2) this.c0).b).getLayoutParams();
            if (layoutParams4 != null) {
                layoutParams4.height = an.M(10.0f) + this.L0;
                ((pga) ((jq2) this.c0).b).setLayoutParams(layoutParams4);
            }
            yp6Var.f();
            x0();
        }
    }

    @Override
    public int getButtonsHideOffset() {
        return an.M(56.0f);
    }

    @Override
    public int getCurrentItemTop() {
        cw cwVar = this.j0;
        if (cwVar.getChildCount() <= 0) {
            return Integer.MAX_VALUE;
        }
        int i = 0;
        yn9 yn9Var = (yn9) cwVar.N(0);
        if (yn9Var != null) {
            i = Math.max((int) yn9Var.a.getY(), 0);
        }
        return an.M(56.0f) + i;
    }

    @Override
    public int getFirstOffset() {
        return an.M(56.0f) + getListTopPadding();
    }

    @Override
    public int getListTopPadding() {
        return this.j0.getPaddingTop();
    }

    @Override
    public int getSheetTopMoveDelta() {
        return an.M(11.0f);
    }

    @Override
    public ArrayList<ssd> getThemeDescriptions() {
        EditTextBoldCursor editTextBoldCursor;
        ArrayList<ssd> arrayList = new ArrayList<>();
        k30 k30Var = new k30(this, (byte) 3);
        arrayList.add(new ssd(this.h0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.b5));
        int i = ord.u5;
        cw cwVar = this.j0;
        arrayList.add(new ssd(cwVar, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i));
        u4b u4bVar = this.Q;
        if (u4bVar != null) {
            editTextBoldCursor = u4bVar.getSearchField();
        } else {
            editTextBoldCursor = null;
        }
        arrayList.add(new ssd(editTextBoldCursor, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.d5));
        int i2 = ord.fj;
        ImageView imageView = this.M;
        arrayList.add(new ssd(imageView, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i2));
        int i3 = ord.gj;
        arrayList.add(new ssd(imageView, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i3));
        int i4 = ord.dj;
        t7 t7Var = this.N;
        arrayList.add(new ssd(t7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, k30Var, i4));
        arrayList.add(new ssd(t7Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i2));
        arrayList.add(new ssd(t7Var, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i3));
        arrayList.add(new ssd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.bj));
        arrayList.add(new ssd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.cj));
        arrayList.add(new ssd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.hj));
        arrayList.add(new ssd(cwVar, 393216, new Class[]{gna.class}, new String[]{"imageView"}, (Drawable[]) null, (rsd) null, ord.Wi));
        arrayList.add(new ssd(cwVar, 393216, new Class[]{gna.class}, new String[]{"imageView"}, (Drawable[]) null, (rsd) null, ord.Zi));
        arrayList.add(new ssd(cwVar, 393248, new Class[]{gna.class}, new String[]{"imageView"}, (Drawable[]) null, (rsd) null, ord.Vi));
        arrayList.add(new ssd(cwVar, 393248, new Class[]{gna.class}, new String[]{"imageView"}, (Drawable[]) null, (rsd) null, ord.Yi));
        arrayList.add(new ssd(cwVar, 196608, new Class[]{mq6.class}, new String[]{"frameLayout"}, (Drawable[]) null, (rsd) null, ord.zi));
        return arrayList;
    }

    public final boolean h0() {
        n32 n32Var = this.d.E2;
        if (n32Var != null && n32Var.getVisibility() != 8) {
            return true;
        }
        return false;
    }

    public final void i0(mc5 mc5Var) {
        PackageManager packageManager;
        this.b0 = mc5Var;
        o72 o72Var = new o72(this, (byte) 4);
        us4 us4Var = mc5Var.a;
        t55 t55Var = new t55(o72Var, (byte) 9);
        us4Var.getClass();
        try {
            whg whgVar = (whg) us4Var.b;
            xgf xgfVar = new xgf(t55Var, (char) 0);
            Parcel R = whgVar.R();
            qsf.c(R, xgfVar);
            whgVar.V(R, 42);
            if (ord.I.o() || an.B(ord.u0(ord.X5, this.c)) < 0.721f) {
                this.o0 = true;
                this.b0.i(((yhg) a.j()).loadRawResourceStyle(a.b, 2131624104));
            }
            if (this.b0 != null) {
                Location location = new Location("network");
                this.D0 = location;
                location.setLatitude(20.659322d);
                this.D0.setLongitude(-11.40625d);
                try {
                    this.b0.k(true);
                } catch (Exception e) {
                    mk4.g(e, true);
                }
                this.b0.g().b0();
                this.b0.g().c0();
                this.b0.g().Z();
                this.b0.l(new p72(this));
                mc5 mc5Var2 = this.b0;
                o72 o72Var2 = new o72(this, (byte) 5);
                us4 us4Var2 = mc5Var2.a;
                t55 t55Var2 = new t55(o72Var2, (byte) 7);
                us4Var2.getClass();
                try {
                    whg whgVar2 = (whg) us4Var2.b;
                    xgf xgfVar2 = new xgf(t55Var2, (byte) 0, false);
                    Parcel R2 = whgVar2.R();
                    qsf.c(R2, xgfVar2);
                    whgVar2.V(R2, 99);
                    mc5 mc5Var3 = this.b0;
                    u72 u72Var = new u72(this, (byte) 1);
                    us4 us4Var3 = mc5Var3.a;
                    t55 t55Var3 = new t55(u72Var, (byte) 5);
                    us4Var3.getClass();
                    try {
                        whg whgVar3 = (whg) us4Var3.b;
                        xgf xgfVar3 = new xgf(t55Var3, (byte) 0);
                        Parcel R3 = whgVar3.R();
                        qsf.c(R3, xgfVar3);
                        whgVar3.V(R3, 36);
                        this.b0.m(new uz1((byte) 10));
                        u0();
                        an.i3(new o72(this, (byte) 6), 200L);
                        if (this.p0 && getParentActivity() != null) {
                            this.p0 = false;
                            Activity parentActivity = getParentActivity();
                            if (parentActivity == null || (packageManager = parentActivity.getPackageManager()) == null || packageManager.hasSystemFeature("android.hardware.location.gps")) {
                                try {
                                    if (!((LocationManager) a.b.getSystemService("location")).isProviderEnabled("gps")) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getParentActivity());
                                        int i = ord.F5;
                                        alertDialog$Builder.l(2131624140, 72, ord.u0(i, this.c), null);
                                        alertDialog$Builder.m(i, this.c);
                                        alertDialog$Builder.a.X = qo6.M0(2131749189, null);
                                        alertDialog$Builder.j(qo6.M0(2131751729, null), new p72(this));
                                        alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                                        alertDialog$Builder.o();
                                    }
                                } catch (Exception e2) {
                                    mk4.g(e2, true);
                                }
                            } else {
                                return;
                            }
                        }
                        x0();
                    } catch (RemoteException e3) {
                        yaf.j(e3);
                    }
                } catch (RemoteException e4) {
                    yaf.j(e4);
                }
            }
        } catch (RemoteException e5) {
            yaf.j(e5);
        }
    }

    @Override
    public final void j(ArrayList arrayList) {
        pga pgaVar;
        arrayList.add(this.O);
        arrayList.add(this.h0);
        zv5 zv5Var = this.c0;
        if (zv5Var != null) {
            pgaVar = (pga) ((jq2) zv5Var).b;
        } else {
            pgaVar = null;
        }
        arrayList.add(pgaVar);
        arrayList.add(this.g0);
        arrayList.add(this.m0);
        super.j(arrayList);
        arrayList.add(this.k0);
    }

    public final void j0(zv5 zv5Var) {
        if (this.c0 != null && getParentActivity() != null) {
            try {
                ((jq2) zv5Var).t();
                ((yhg) a.j()).initializeMaps(a.b);
                ((jq2) this.c0).l(new u72(this, (byte) 0));
                this.A0 = true;
                if (this.B0) {
                    ((jq2) this.c0).z();
                }
            } catch (Exception e) {
                mk4.g(e, true);
            }
        }
    }

    @Override
    public final boolean k() {
        return true;
    }

    public final void k0(rx1 rx1Var, krd krdVar, int i) {
        TLRPC.TL_messageMediaVenue H = this.l0.H(i);
        if (H != null) {
            byte b = this.J0;
            t42 t42Var = this.d;
            if (b != 7) {
                t42Var.k2.y(true);
                TLRPC.GeoPoint geoPoint = H.geo;
                w0(geoPoint.lat, geoPoint._long);
            } else if (this.I0 != null) {
                if (rx1Var != null && rx1Var.f8()) {
                    dl.I(getParentActivity(), rx1Var.a(), new t72(this, H, (byte) 0), krdVar);
                    return;
                }
                this.I0.b(H, this.J0, true, 0, 0L);
                t42Var.V(true);
            }
        }
    }

    @Override
    public final boolean l() {
        return true;
    }

    public final void l0(krd krdVar) {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null && parentActivity.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
            dl.A(getParentActivity()).show();
        } else if (this.C0 != null && this.b0 != null) {
            int i = ord.ej;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            ImageView imageView = this.M;
            qsd.s(imageView, i, krdVar, mode);
            imageView.setTag(Integer.valueOf(i));
            this.i0.L(null);
            this.G0 = false;
            c0(((yhg) a.j()).newCameraUpdateLatLng(new cw5(this.C0.getLatitude(), this.C0.getLongitude())));
        }
    }

    public final void m0(rx1 rx1Var, TLRPC.TL_messageMediaGeo tL_messageMediaGeo, krd krdVar, Long l) {
        if (rx1Var != null && rx1Var.f8()) {
            dl.I(getParentActivity(), rx1Var.a(), new dg(this, tL_messageMediaGeo, l, (byte) 23), krdVar);
            return;
        }
        this.I0.b(tL_messageMediaGeo, this.J0, true, 0, l.longValue());
        this.d.V(true);
    }

    public final void n0(rx1 rx1Var, TLRPC.TL_messageMediaVenue tL_messageMediaVenue, krd krdVar) {
        if (rx1Var != null && rx1Var.f8()) {
            dl.I(getParentActivity(), rx1Var.a(), new t72(this, tL_messageMediaVenue, (byte) 1), krdVar);
            return;
        }
        this.I0.b(tL_messageMediaVenue, this.J0, true, 0, 0L);
        this.d.V(true);
    }

    public final void o0(rx1 rx1Var, krd krdVar, int i) {
        a82 a82Var;
        rx1 rx1Var2;
        krd krdVar2;
        TLRPC.User user;
        TLRPC.TL_messageMediaVenue tL_messageMediaVenue;
        TLRPC.TL_messageMediaVenue tL_messageMediaVenue2;
        yp6 yp6Var = this.i0;
        t42 t42Var = this.d;
        byte b = this.J0;
        if (b == 7) {
            if (i == 1 && (tL_messageMediaVenue2 = yp6Var.Y) != null) {
                this.I0.b(tL_messageMediaVenue2, b, true, 0, 0L);
                t42Var.V(true);
                return;
            } else if (i == 2 && (tL_messageMediaVenue = yp6Var.Z) != null) {
                this.I0.b(tL_messageMediaVenue, b, true, 0, 0L);
                t42Var.V(true);
                return;
            } else {
                a82Var = this;
                rx1Var2 = rx1Var;
                krdVar2 = krdVar;
            }
        } else if (i == 1) {
            if (this.I0 != null && this.D0 != null) {
                TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                tL_messageMediaGeo.geo = tL_geoPoint;
                tL_geoPoint.lat = an.c0(this.D0.getLatitude());
                tL_messageMediaGeo.geo._long = an.c0(this.D0.getLongitude());
                dl.X(t42Var.Q2, t42Var.k0(), t42Var.f0() + 1, new bx0(this, rx1Var, tL_messageMediaGeo, krdVar, (byte) 4));
                return;
            } else if (this.r0) {
                dl.A(getParentActivity()).show();
                return;
            } else {
                return;
            }
        } else {
            a82Var = this;
            rx1Var2 = rx1Var;
            krdVar2 = krdVar;
            if (i == 2 && b == 1) {
                lq6 locationController = a82Var.getLocationController();
                long j = a82Var.t0;
                if (locationController.i(j)) {
                    a82Var.getLocationController().k(j);
                    t42Var.V(true);
                    return;
                } else if (a82Var.C0 == null && a82Var.r0) {
                    dl.A(a82Var.getParentActivity()).show();
                    return;
                } else if (a82Var.I0 != null && a82Var.getParentActivity() != null && a82Var.C0 != null) {
                    if (dm3.D(j)) {
                        user = t42Var.n1.getMessagesController().b2(Long.valueOf(j));
                    } else {
                        user = null;
                    }
                    dl.B(a82Var.getParentActivity(), false, user, new yh1(a82Var, (byte) 1), a82Var.c).show();
                    return;
                } else {
                    return;
                }
            }
        }
        Object I = yp6Var.I(i);
        if (I instanceof TLRPC.TL_messageMediaVenue) {
            dl.X(t42Var.Q2, t42Var.k0(), t42Var.f0() + 1, new bx0(a82Var, rx1Var2, (TLRPC.TL_messageMediaVenue) I, krdVar2, (byte) 5));
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnPreDrawListener(this.V0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnPreDrawListener(this.V0);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            g0();
        }
    }

    public final void p0(Location location) {
        byte b;
        t42 t42Var = this.d;
        if (t42Var != null && t42Var.n1 != null) {
            v0(location);
            yp6 yp6Var = this.i0;
            if (yp6Var != null && (((b = this.J0) == 7 || b == 8) && !this.G0)) {
                yp6Var.L(this.D0);
            }
            getLocationController().n(location, this.s0);
            this.s0 = false;
        }
    }

    public final void q0() {
        if (getParentActivity() != null) {
            try {
                getParentActivity().startActivity(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"));
            } catch (Exception unused) {
            }
        }
    }

    @Override
    public final int r() {
        return 1;
    }

    public final void r0() {
        Activity parentActivity;
        if (this.w0 && (parentActivity = getParentActivity()) != null) {
            this.w0 = false;
            int checkSelfPermission = parentActivity.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION");
            yp6 yp6Var = this.i0;
            t42 t42Var = this.d;
            if (checkSelfPermission != 0) {
                String[] strArr = (!t42Var.S0 || t42Var.B4 == null || Build.VERSION.SDK_INT < 29) ? new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"} : new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_MEDIA_LOCATION"};
                this.q0 = true;
                if (yp6Var != null) {
                    yp6Var.O(this.r0, true);
                }
                parentActivity.requestPermissions(strArr, 2);
            } else if (Build.VERSION.SDK_INT >= 29 && t42Var.S0 && t42Var.B4 != null && parentActivity.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION") != 0) {
                this.q0 = true;
                if (yp6Var != null) {
                    yp6Var.O(this.r0, true);
                }
                parentActivity.requestPermissions(new String[]{"android.permission.ACCESS_MEDIA_LOCATION"}, 211);
            }
        }
    }

    public final void s0() {
        SurfaceView surfaceView;
        zv5 zv5Var;
        SurfaceView surfaceView2;
        if (this.S != null && this.c0 != null && !this.U) {
            TextureView textureView = this.T;
            if ((textureView == null || !textureView.isAttachedToWindow()) && (((surfaceView = this.S.d) == null || !surfaceView.isAttachedToWindow()) && this.S != null && (zv5Var = this.c0) != null)) {
                pga pgaVar = (pga) ((jq2) zv5Var).b;
                TextureView textureView2 = (TextureView) vx6.b(pgaVar, TextureView.class);
                this.T = textureView2;
                if (textureView2 == null) {
                    surfaceView2 = (SurfaceView) vx6.b(pgaVar, SurfaceView.class);
                } else {
                    surfaceView2 = null;
                }
                vx6 vx6Var = this.S;
                if (vx6Var.d != surfaceView2) {
                    vx6Var.d = surfaceView2;
                    vx6Var.c();
                }
                TextureView textureView3 = this.T;
                if (textureView3 != null && textureView3 != null) {
                    TextureView.SurfaceTextureListener surfaceTextureListener = textureView3.getSurfaceTextureListener();
                    if (!(surfaceTextureListener instanceof z72)) {
                        this.T.setSurfaceTextureListener(new z72(this, surfaceTextureListener));
                    }
                }
                if (this.T == null && surfaceView2 == null && this.b0 != null) {
                    this.U = true;
                    o();
                }
                z0();
            }
            TextureView textureView4 = this.T;
            if (textureView4 == null) {
                this.S.c();
            } else if (textureView4 != null) {
                TextureView.SurfaceTextureListener surfaceTextureListener2 = textureView4.getSurfaceTextureListener();
                if (!(surfaceTextureListener2 instanceof z72)) {
                    this.T.setSurfaceTextureListener(new z72(this, surfaceTextureListener2));
                }
            }
        }
    }

    public void setDelegate(y72 y72Var) {
        this.I0 = y72Var;
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
        x0();
    }

    public final void t0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a82.t0():void");
    }

    public final void u0() {
        a82 a82Var;
        t42 t42Var = this.d;
        if (t42Var.S0) {
            if (t42Var.C4 != null) {
                an.h3(new o72(this, (byte) 2));
                return;
            } else if (!this.r0) {
                File file = t42Var.B4;
                boolean z = t42Var.A4;
                if (file != null) {
                    if (z) {
                        try {
                            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                            mediaMetadataRetriever.setDataSource(file.getAbsolutePath());
                            String extractMetadata = mediaMetadataRetriever.extractMetadata(23);
                            if (extractMetadata != null) {
                                Matcher matcher = Pattern.compile("([+\\-][0-9.]+)([+\\-][0-9.]+)").matcher(extractMetadata);
                                if (matcher.find() && matcher.groupCount() == 2) {
                                    an.h3(new l2b(this, Double.parseDouble(matcher.group(1)), Double.parseDouble(matcher.group(2)), (byte) 2));
                                    return;
                                }
                            }
                        } catch (NumberFormatException | Exception unused) {
                        }
                    } else {
                        a82Var = this;
                        float[] fArr = new float[2];
                        if (new ExifInterface(file.getAbsolutePath()).getLatLong(fArr)) {
                            an.h3(new v02(a82Var, fArr, (byte) 19));
                            return;
                        }
                        Location lastLocation = a82Var.getLastLocation();
                        a82Var.C0 = lastLocation;
                        a82Var.v0(lastLocation);
                        return;
                    }
                }
                a82Var = this;
                Location lastLocation2 = a82Var.getLastLocation();
                a82Var.C0 = lastLocation2;
                a82Var.v0(lastLocation2);
                return;
            } else {
                an.h3(new o72(this, (byte) 8));
                return;
            }
        }
        Location lastLocation3 = getLastLocation();
        this.C0 = lastLocation3;
        v0(lastLocation3);
    }

    @Override
    public final void updateColors() {
        try {
            f0();
        } catch (Exception e) {
            mk4.g(e, true);
        }
        u4b u4bVar = this.Q;
        if (u4bVar != null) {
            try {
                if (u4bVar.getSearchField() != null) {
                    u4bVar.getSearchField().setCursorColor(ord.u0(ord.d5, this.c));
                }
            } catch (Exception e2) {
                mk4.g(e2, true);
            }
        }
    }

    public final void v0(Location location) {
        if (location != null) {
            Location location2 = new Location(location);
            this.C0 = location2;
            mc5 mc5Var = this.b0;
            yp6 yp6Var = this.i0;
            if (mc5Var != null) {
                cw5 cw5Var = new cw5(location.getLatitude(), location.getLongitude());
                if (yp6Var != null) {
                    yp6Var.M(this.C0);
                }
                if (!this.G0) {
                    this.D0 = new Location(location);
                    if (this.H0) {
                        c0(((yhg) a.j()).newCameraUpdateLatLng(cw5Var));
                        return;
                    }
                    this.H0 = true;
                    this.b0.h(((yhg) a.j()).newCameraUpdateLatLngZoom(cw5Var, this.b0.e() - 4.0f));
                    return;
                }
                return;
            }
            yp6Var.M(location2);
        }
    }

    @Override
    public final void w() {
        e38.e().n(this, e38.E4);
        e38.e().n(this, e38.F4);
        this.R = true;
        me meVar = this.h0;
        if (meVar != null) {
            meVar.invalidate();
        }
        vx6 vx6Var = this.S;
        if (vx6Var != null) {
            vx6Var.i = true;
            vx6Var.g = false;
            vx6Var.f();
            vx6Var.d = null;
            vx6Var.e = null;
            vx6Var.f = null;
            this.S = null;
        }
        TextureView textureView = this.T;
        if (textureView != null && (textureView.getSurfaceTextureListener() instanceof z72)) {
            TextureView textureView2 = this.T;
            textureView2.setSurfaceTextureListener(((z72) textureView2.getSurfaceTextureListener()).a);
        }
        this.T = null;
        this.V = false;
        try {
            mc5 mc5Var = this.b0;
            if (mc5Var != null) {
                mc5Var.k(false);
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
        zv5 zv5Var = this.c0;
        t42 t42Var = this.d;
        if (zv5Var != null) {
            ((pga) ((jq2) zv5Var).b).setTranslationY((-t42Var.b.getHeight()) * 3);
        }
        try {
            zv5 zv5Var2 = this.c0;
            if (zv5Var2 != null) {
                ((jq2) zv5Var2).y();
            }
        } catch (Exception unused) {
        }
        try {
            zv5 zv5Var3 = this.c0;
            if (zv5Var3 != null) {
                ((jq2) zv5Var3).v();
                this.c0 = null;
            }
        } catch (Exception unused2) {
        }
        yp6 yp6Var = this.i0;
        if (yp6Var != null) {
            yp6Var.F();
        }
        x72 x72Var = this.l0;
        if (x72Var != null) {
            x72Var.F();
        }
        t42Var.k2.y(true);
        t42Var.k2.E().removeView(this.Q);
    }

    public final void w0(double d, double d2) {
        uv5 newCameraUpdateLatLngZoom;
        if (this.b0 != null) {
            int i = (d > 0.0d ? 1 : (d == 0.0d ? 0 : -1));
            if (i != 0 && d2 != 0.0d) {
                Location location = new Location("");
                this.D0 = location;
                location.reset();
                this.D0.setLatitude(d);
                this.D0.setLongitude(d2);
            } else {
                Location location2 = new Location("");
                this.C0 = location2;
                location2.reset();
                this.C0.setLatitude(d);
                this.C0.setLongitude(d2);
            }
            cw5 cw5Var = new cw5(d, d2);
            if (i != 0 && d2 != 0.0d) {
                newCameraUpdateLatLngZoom = ((yhg) a.j()).newCameraUpdateLatLngZoom(cw5Var, this.b0.e() - 4.0f);
            } else {
                newCameraUpdateLatLngZoom = ((yhg) a.j()).newCameraUpdateLatLngZoom(cw5Var, this.b0.f());
            }
            this.d0 = newCameraUpdateLatLngZoom;
            this.b0.h(newCameraUpdateLatLngZoom);
            yp6 yp6Var = this.i0;
            if (i != 0 && d2 != 0.0d) {
                yp6Var.L(this.D0);
            } else {
                yp6Var.M(this.C0);
            }
            yp6Var.H();
            this.j0.C0(0, 1, null);
            this.F0 = true;
            if (i != 0 && d2 != 0.0d) {
                this.G0 = true;
            }
        }
    }

    @Override
    public final boolean x() {
        w();
        return false;
    }

    public final void x0() {
        me meVar;
        if (this.c0 != null && (meVar = this.h0) != null) {
            cw cwVar = this.j0;
            pp9 N = cwVar.N(0);
            if (N != null) {
                N.a.getTop();
            } else {
                meVar.getMeasuredHeight();
            }
            int i = this.M0;
            if (i < 0) {
                int M = an.M(66.0f);
                byte b = this.J0;
                if (b != 1 && b != 7 && b != 8) {
                    i = M;
                } else {
                    i = an.M(66.0f) + M;
                }
            }
            int measuredHeight = (cwVar.getMeasuredHeight() - getBottomInset()) - i;
            this.N0 = measuredHeight;
            if (N != null) {
                int bottom = measuredHeight - N.a.getBottom();
                int childCount = cwVar.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = cwVar.getChildAt(i2);
                    if (RecyclerView.U(childAt) > 0) {
                        childAt.setTranslationY(bottom);
                    }
                }
            }
            t0();
        }
    }

    public final void y0() {
        boolean z = this.x0;
        LinearLayout linearLayout = this.O;
        if (z) {
            boolean z2 = this.z0;
            oo9 oo9Var = this.k0;
            if (z2) {
                oo9Var.setEmptyView(null);
                linearLayout.setVisibility(8);
                return;
            }
            oo9Var.setEmptyView(linearLayout);
            return;
        }
        linearLayout.setVisibility(8);
    }

    public final void z0() {
        zv5 zv5Var;
        boolean z;
        me meVar;
        vx6 vx6Var = this.S;
        if (vx6Var != null && (zv5Var = this.c0) != null) {
            pga pgaVar = (pga) ((jq2) zv5Var).b;
            if (this.T == null && !this.U && this.V && this.B0 && !this.R && (meVar = this.h0) != null && ea5.f().a && meVar.getVisibility() == 0 && pgaVar.getParent() != null && pgaVar.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (vx6Var.g != z) {
                vx6Var.g = z;
                if (z) {
                    vx6Var.c();
                } else {
                    vx6Var.f();
                }
            }
        }
    }
}
