package defpackage;

import android.animation.AnimatorSet;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.location.LocationManager;
import android.media.ExifInterface;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.os.Parcel;
import android.os.RemoteException;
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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class t52 extends g22 implements tqb, kp7 {
    public float A0;
    public final dc B0;
    public int C0;
    public int D0;
    public p25 E;
    public int E0;
    public rl5 F;
    public int F0;
    public ml5 G;
    public float H;
    public boolean I;
    public final View J;
    public final zd K;
    public final ue6 L;
    public final fv M;
    public final u99 N;
    public final r52 O;
    public final ImageView P;
    public final r32 Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean U;
    public boolean V;
    public final long W;
    public final Paint a0;
    public AnimatorSet b0;
    public boolean c0;
    public boolean d0;
    public boolean e0;
    public boolean f0;
    public boolean g0;
    public boolean h0;
    public Location i0;
    public Location j0;
    public int k0;
    public boolean l0;
    public boolean m0;
    public final ImageView n;
    public boolean n0;
    public s52 o0;
    public final byte p0;
    public int q0;
    public final r7 r;
    public int r0;
    public final LinearLayout s;
    public int s0;
    public int t0;
    public float u0;
    public float v0;
    public final TextView w;
    public final int[] w0;
    public final r7 x;
    public int x0;
    public boolean y;
    public int y0;
    public int z0;

    public t52(o22 o22Var, Context context, final wqb wqbVar, boolean z) {
        super(o22Var, wqbVar, context);
        final zv1 zv1Var;
        int i;
        boolean z2;
        boolean z3;
        this.S = true;
        this.T = false;
        this.U = false;
        this.V = true;
        this.a0 = new Paint();
        this.c0 = true;
        int currentActionBarHeight = (hm.q.x - a.getCurrentActionBarHeight()) - hm.L(66.0f);
        this.q0 = currentActionBarHeight;
        this.r0 = currentActionBarHeight;
        this.s0 = -1;
        this.t0 = Integer.MAX_VALUE;
        this.u0 = Float.NaN;
        this.v0 = 1.0f;
        this.w0 = new int[2];
        this.y0 = Integer.MAX_VALUE;
        this.A0 = -1.0f;
        this.B0 = new dc(this, (byte) 3);
        this.E0 = -1;
        this.F0 = -1;
        hm.a0();
        o22 o22Var2 = this.b;
        e eVar = o22Var2.Z1;
        if (eVar instanceof zv1) {
            zv1Var = (zv1) eVar;
        } else {
            zv1Var = null;
        }
        long W0 = o22Var2.W0();
        this.W = W0;
        if (this.b.I1) {
            this.p0 = (byte) 7;
            i = 7;
        } else if (z && zv1Var != null && zv1Var.h == null && !zv1Var.X7() && !nec.D(zv1Var.i())) {
            this.p0 = (byte) 1;
            i = 1;
        } else {
            this.p0 = (byte) 0;
            i = 0;
        }
        op7.e().b(this, op7.y4);
        op7.e().b(this, op7.z4);
        this.e0 = false;
        this.d0 = false;
        this.f0 = false;
        ue6 ue6Var = this.L;
        if (ue6Var != null) {
            ue6Var.F();
        }
        r52 r52Var = this.O;
        if (r52Var != null) {
            r52Var.F();
        }
        if (getParentActivity() != null && getParentActivity().checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.U = z2;
        r7 a = this.b.U2.u().a(0, 2131232503);
        a.N();
        a.I = new q20(this, (byte) 3);
        this.x = a;
        this.b.getClass();
        a.setVisibility(0);
        a.setSearchFieldHint(nd6.M0(2131745532, null));
        a.setContentDescription(nd6.M0(2131745532, null));
        EditTextBoldCursor searchField = a.getSearchField();
        int i2 = brb.j5;
        asb.X(searchField, i2, wqbVar);
        asb.v(searchField, i2, wqbVar);
        asb.D(searchField, brb.Me, wqbVar);
        new FrameLayout.LayoutParams(-1, hm.L(21.0f)).gravity = 83;
        zd zdVar = new zd((byte) 10, context, this);
        this.K = zdVar;
        zdVar.setWillNotDraw(false);
        View view = new View(context);
        this.J = view;
        view.setBackgroundDrawable(new ac1(brb.B0().o()));
        r7 r7Var = new r7(context, null, 0, brb.v0(brb.lj, this.a), false, wqbVar);
        this.r = r7Var;
        r7Var.setClickable(true);
        r7Var.setSubMenuOpenSide(2);
        r7Var.setAdditionalXOffset(hm.L(10.0f));
        r7Var.setAdditionalYOffset(-hm.L(10.0f));
        r7Var.d(2, 2131232219, null, nd6.M0(2131748412, null), true, false, wqbVar);
        r7Var.d(3, 2131232355, null, nd6.M0(2131745644, null), true, false, wqbVar);
        r7Var.d(4, 2131232190, null, nd6.M0(2131748997, null), true, false, wqbVar);
        r7Var.setContentDescription(nd6.M0(2131754834, null));
        int L = hm.L(40.0f);
        int i3 = brb.nj;
        int v0 = brb.v0(i3, this.a);
        int i4 = brb.oj;
        hg0 h0 = brb.h0(L, v0, brb.v0(i4, this.a));
        s1f.a(r7Var);
        r7Var.setTranslationZ(hm.L(2.0f));
        yj yjVar = blc.a;
        r7Var.setOutlineProvider(yjVar);
        wrb M = asb.M(i3);
        wrb M2 = asb.M(i4);
        r7Var.setBackground(h0);
        asb.j(r7Var, h0, M, M2, wqbVar);
        r7Var.setIcon(2131232220);
        zdVar.addView(r7Var, dve.d(40, 40.0f, 53, 0.0f, 12.0f, 12.0f, 0.0f));
        r7Var.setOnClickListener(new l81(this, (byte) 12));
        r7Var.setDelegate(new k52(this));
        ImageView imageView = new ImageView(context);
        this.n = imageView;
        hg0 h02 = brb.h0(hm.L(40.0f), brb.v0(i3, this.a), brb.v0(i4, this.a));
        s1f.a(imageView);
        imageView.setTranslationZ(hm.L(2.0f));
        imageView.setOutlineProvider(yjVar);
        wrb M3 = asb.M(i3);
        wrb M4 = asb.M(i4);
        imageView.setBackground(h02);
        asb.j(imageView, h02, M3, M4, wqbVar);
        imageView.setImageResource(2131232111);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i5 = brb.mj;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        asb.s(imageView, i5, wqbVar, mode);
        imageView.setTag(Integer.valueOf(i5));
        imageView.setContentDescription(nd6.M0(2131754826, null));
        zdVar.addView(imageView, dve.d(40, 40.0f, 85, 0.0f, 0.0f, 12.0f, 12.0f));
        imageView.setOnClickListener(new tc1(this, wqbVar, (byte) 11));
        LinearLayout linearLayout = new LinearLayout(context);
        this.s = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(0, hm.L(160.0f), 0, 0);
        linearLayout.setVisibility(8);
        addView(linearLayout, dve.c(-1.0f, -1));
        linearLayout.setOnTouchListener(new a12((byte) 2));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(2131231645);
        asb.s(imageView2, brb.W5, wqbVar, mode);
        linearLayout.addView(imageView2, dve.o(-2, -2));
        TextView textView = new TextView(context);
        int i6 = brb.X5;
        asb.X(textView, i6, wqbVar);
        textView.setGravity(17);
        textView.setTypeface(hm.o());
        ht2.r(17.0f, 1, 2131747878, textView, null);
        TextView m = um8.m(linearLayout, textView, dve.t(-2, -2, 17, 0, 11, 0, 0), context);
        this.w = m;
        asb.X(m, i6, wqbVar);
        m.setGravity(17);
        m.setTextSize(1, 15.0f);
        m.setPadding(hm.L(40.0f), 0, hm.L(40.0f), 0);
        linearLayout.addView(m, dve.t(-2, -2, 17, 0, 6, 0, 0));
        fv fvVar = new fv(this, context, wqbVar, (byte) 9);
        this.M = fvVar;
        setBlur3Capture(fvVar);
        this.d = fvVar;
        this.f = true;
        fvVar.setClipToPadding(false);
        ue6 ue6Var2 = new ue6(context, i, W0, true, wqbVar, this.b.I1, false, false);
        this.L = ue6Var2;
        fvVar.setAdapter(ue6Var2);
        o22 o22Var3 = this.b;
        if (o22Var3 != null && (o22Var3.B1 || o22Var3.J1)) {
            z3 = true;
        } else {
            z3 = false;
        }
        ue6Var2.X = z3;
        fvVar.setItemAnimator(null);
        ue6Var2.O(this.U, this.T);
        fvVar.setVerticalScrollBarEnabled(false);
        fvVar.t1();
        r32 r32Var = new r32(this, fvVar);
        this.Q = r32Var;
        fvVar.setLayoutManager(r32Var);
        addView(fvVar, dve.e(-1, -1, 51));
        fvVar.setOnScrollListener(new q52(this, (byte) 0));
        fvVar.setOnItemClickListener(new i99(this) {
            public final t52 b;

            {
                this.b = this;
            }

            @Override
            public final void d(int i7, View view2) {
                byte b = r4;
                wqb wqbVar2 = wqbVar;
                zv1 zv1Var2 = zv1Var;
                t52 t52Var = this.b;
                switch (b) {
                    case 0:
                        t52Var.Z(zv1Var2, wqbVar2, i7);
                        return;
                    default:
                        t52Var.U(zv1Var2, wqbVar2, i7);
                        return;
                }
            }
        });
        ue6Var2.P(this.q0);
        addView(zdVar, indexOfChild(fvVar), dve.e(-1, -1, 51));
        rl5 onCreateMapView = ((i7f) org.telegram.messenger.a.j()).onCreateMapView(context);
        this.F = onCreateMapView;
        hn2 hn2Var = (hn2) onCreateMapView;
        hn2Var.c = new k52(this);
        hn2Var.d = new h11(this, wqbVar, (byte) 24);
        new Thread(new m52(this, onCreateMapView, (byte) 0)).start();
        ImageView imageView3 = new ImageView(context);
        this.P = imageView3;
        imageView3.setImageResource(2131231652);
        zdVar.addView(imageView3, dve.e(28, 48, 49));
        u99 u99Var = new u99(context, wqbVar);
        this.N = u99Var;
        u99Var.setSections(true);
        u99Var.setClipToPadding(false);
        u99Var.setVisibility(8);
        u99Var.setLayoutManager(new v66(1, false));
        r52 r52Var2 = new r52(this, context, wqbVar, this.b.I1);
        this.O = r52Var2;
        r52Var2.n = new k52(this);
        u99Var.setItemAnimator(null);
        addView(u99Var, dve.e(-1, -1, 51));
        u99Var.setOnScrollListener(new q52(this, (byte) 1));
        u99Var.setOnItemClickListener(new i99(this) {
            public final t52 b;

            {
                this.b = this;
            }

            @Override
            public final void d(int i7, View view2) {
                byte b = r4;
                wqb wqbVar2 = wqbVar;
                zv1 zv1Var2 = zv1Var;
                t52 t52Var = this.b;
                switch (b) {
                    case 0:
                        t52Var.Z(zv1Var2, wqbVar2, i7);
                        return;
                    default:
                        t52Var.U(zv1Var2, wqbVar2, i7);
                        return;
                }
            }
        });
        i0();
    }

    private int getBottomInset() {
        R();
        return hm.U1(0.0f, getDefaultBottomInset(), getMinBottomInset());
    }

    private int getDefaultBottomInset() {
        if (R()) {
            return hm.L(8.0f) + this.e;
        }
        return getMinBottomInset();
    }

    private Location getLastLocation() {
        LocationManager locationManager = (LocationManager) org.telegram.messenger.a.b.getSystemService("location");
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

    private hf6 getLocationController() {
        return this.b.Z1.getLocationController();
    }

    private int getMapContentHeight() {
        return hm.L(10.0f) + this.r0 + this.D0;
    }

    private int getMapExtraTop() {
        return hm.L(8.0f) + hm.m;
    }

    private ul5 getMapTarget() {
        Location location;
        if (this.m0 && (location = this.j0) != null) {
            return new ul5(location.getLatitude(), this.j0.getLongitude());
        }
        Location location2 = this.i0;
        if (location2 != null) {
            return new ul5(location2.getLatitude(), this.i0.getLongitude());
        }
        return null;
    }

    private ye7 getMessagesController() {
        return this.b.Z1.getMessagesController();
    }

    private int getMinBottomInset() {
        if (R()) {
            return getDefaultBottomInset();
        }
        return Math.min(this.e, hm.n);
    }

    private Activity getParentActivity() {
        e eVar;
        o22 o22Var = this.b;
        if (o22Var != null && (eVar = o22Var.Z1) != null) {
            return eVar.getParentActivity();
        }
        return null;
    }

    private aec getUserConfig() {
        return this.b.Z1.getUserConfig();
    }

    @Override
    public final void A() {
        rl5 rl5Var = this.F;
        if (rl5Var != null && this.g0) {
            try {
                ((hn2) rl5Var).z();
            } catch (Exception e) {
                fd4.g(e, true);
            }
        }
        this.h0 = false;
    }

    @Override
    public final void C(int r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t52.C(int, int):void");
    }

    @Override
    public final void D() {
        rl5 rl5Var = this.F;
        if (rl5Var != null && this.g0) {
            try {
                ((hn2) rl5Var).A();
            } catch (Throwable th) {
                fd4.g(th, true);
            }
        }
        this.h0 = true;
    }

    @Override
    public final void F(float f, float f2) {
        if (this.u0 == f && this.v0 == f2) {
            return;
        }
        this.u0 = f;
        this.v0 = f2;
        d0();
    }

    @Override
    public final void H(g22 g22Var) {
        long j;
        o22 o22Var = this.b;
        o22Var.U2.setTitle(nd6.M0(2131745152, null));
        if (((su) ((hn2) this.F).b).getParent() == null) {
            FrameLayout.LayoutParams e = dve.e(-1, hm.L(10.0f) + this.q0, 51);
            zd zdVar = this.K;
            zdVar.addView((su) ((hn2) this.F).b, 0, e);
            zdVar.addView(this.J, 1, dve.c(-1.0f, -1));
        }
        this.x.setVisibility(0);
        rl5 rl5Var = this.F;
        if (rl5Var != null && this.g0) {
            try {
                ((hn2) rl5Var).A();
            } catch (Throwable th) {
                fd4.g(th, true);
            }
        }
        this.h0 = true;
        p25 p25Var = this.E;
        if (p25Var != null) {
            try {
                p25Var.k(true);
            } catch (Exception e2) {
                fd4.g(e2, true);
            }
        }
        Q();
        boolean J = o22Var.W3.J();
        j52 j52Var = new j52(this, (byte) 1);
        if (J) {
            j = 200;
        } else {
            j = 0;
        }
        hm.d3(j52Var, j);
        this.Q.g1(0, 0);
        h0();
    }

    @Override
    public final void J() {
        this.M.A0(0);
    }

    public final void O() {
        zd zdVar;
        if (this.F != null && (zdVar = this.K) != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) zdVar.getLayoutParams();
            if (layoutParams != null) {
                int i = layoutParams.height;
                int i2 = this.r0;
                if (i != i2) {
                    layoutParams.height = i2;
                    zdVar.setLayoutParams(layoutParams);
                }
            }
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ((su) ((hn2) this.F).b).getLayoutParams();
            if (layoutParams2 != null && layoutParams2.height != getMapContentHeight()) {
                layoutParams2.height = getMapContentHeight();
                ((su) ((hn2) this.F).b).setLayoutParams(layoutParams2);
            }
            this.L.P(this.q0);
            fv fvVar = this.M;
            xa9 L = fvVar.L(0);
            if (L != null) {
                View view = L.a;
                if (view.getLayoutParams() != null && view.getLayoutParams().height != this.q0) {
                    view.getLayoutParams().height = this.q0;
                    view.requestLayout();
                }
            }
            r32 r32Var = this.Q;
            r32Var.M = 0;
            r32Var.o1();
            fvVar.requestLayout();
            h0();
        }
    }

    public final void P() {
        boolean z;
        r7 r7Var = this.r;
        if (r7Var != null) {
            r7Var.setIconColor(brb.v0(brb.lj, this.a));
            this.r.I(brb.v0(brb.G8, this.a));
            this.r.O(brb.v0(brb.F8, this.a), true);
            this.r.O(brb.v0(brb.E8, this.a), false);
        }
        if (this.E != null) {
            if (brb.I.o() || hm.B(brb.v0(brb.d6, this.a)) < 0.721f) {
                z = true;
            } else {
                z = false;
            }
            boolean z2 = this.R;
            if (z) {
                if (!z2) {
                    this.R = true;
                    this.E.i(((i7f) org.telegram.messenger.a.j()).loadRawResourceStyle(org.telegram.messenger.a.b, 2131624086));
                }
            } else if (z2) {
                this.R = false;
                this.E.i(null);
            }
        }
    }

    public final void Q() {
        if (getMeasuredHeight() != 0 && this.F != null) {
            int currentActionBarHeight = a.getCurrentActionBarHeight();
            fv fvVar = this.M;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) fvVar.getLayoutParams();
            layoutParams.topMargin = currentActionBarHeight;
            fvVar.setLayoutParams(layoutParams);
            zd zdVar = this.K;
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) zdVar.getLayoutParams();
            layoutParams2.topMargin = 0;
            layoutParams2.height = this.r0;
            zdVar.setLayoutParams(layoutParams2);
            u99 u99Var = this.N;
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) u99Var.getLayoutParams();
            layoutParams3.topMargin = currentActionBarHeight;
            u99Var.setLayoutParams(layoutParams3);
            int i = this.q0;
            ue6 ue6Var = this.L;
            ue6Var.P(i);
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) ((su) ((hn2) this.F).b).getLayoutParams();
            if (layoutParams4 != null) {
                layoutParams4.height = hm.L(10.0f) + this.r0;
                ((su) ((hn2) this.F).b).setLayoutParams(layoutParams4);
            }
            ue6Var.f();
            h0();
        }
    }

    public final boolean R() {
        l12 l12Var = this.b.u3;
        if (l12Var != null && l12Var.getVisibility() != 8) {
            return true;
        }
        return false;
    }

    public final void S(p25 p25Var) {
        PackageManager packageManager;
        this.E = p25Var;
        j52 j52Var = new j52(this, (byte) 4);
        do4 do4Var = p25Var.a;
        ux4 ux4Var = new ux4(j52Var, (byte) 8);
        do4Var.getClass();
        try {
            bee beeVar = (bee) do4Var.b;
            tcd tcdVar = new tcd(ux4Var, (char) 0);
            Parcel R = beeVar.R();
            sod.c(R, tcdVar);
            beeVar.V(R, 42);
            if (brb.I.o() || hm.B(brb.v0(brb.d6, this.a)) < 0.721f) {
                this.R = true;
                this.E.i(((i7f) org.telegram.messenger.a.j()).loadRawResourceStyle(org.telegram.messenger.a.b, 2131624086));
            }
            if (this.E != null) {
                Location location = new Location("network");
                this.j0 = location;
                location.setLatitude(20.659322d);
                this.j0.setLongitude(-11.40625d);
                try {
                    this.E.k(true);
                } catch (Exception e) {
                    fd4.g(e, true);
                }
                this.E.g().Z();
                this.E.g().a0();
                this.E.g().Y();
                this.E.l(new k52(this));
                p25 p25Var2 = this.E;
                j52 j52Var2 = new j52(this, (byte) 5);
                do4 do4Var2 = p25Var2.a;
                ux4 ux4Var2 = new ux4(j52Var2, (byte) 6);
                do4Var2.getClass();
                try {
                    bee beeVar2 = (bee) do4Var2.b;
                    tcd tcdVar2 = new tcd(ux4Var2, (byte) 0, false);
                    Parcel R2 = beeVar2.R();
                    sod.c(R2, tcdVar2);
                    beeVar2.V(R2, 99);
                    p25 p25Var3 = this.E;
                    o52 o52Var = new o52(this, (byte) 1);
                    do4 do4Var3 = p25Var3.a;
                    ux4 ux4Var3 = new ux4(o52Var, (byte) 4);
                    do4Var3.getClass();
                    try {
                        bee beeVar3 = (bee) do4Var3.b;
                        tcd tcdVar3 = new tcd(ux4Var3, (byte) 0);
                        Parcel R3 = beeVar3.R();
                        sod.c(R3, tcdVar3);
                        beeVar3.V(R3, 36);
                        this.E.m(new d32((byte) 7));
                        e0();
                        hm.d3(new j52(this, (byte) 6), 200L);
                        if (this.S && getParentActivity() != null) {
                            this.S = false;
                            Activity parentActivity = getParentActivity();
                            if (parentActivity == null || (packageManager = parentActivity.getPackageManager()) == null || packageManager.hasSystemFeature("android.hardware.location.gps")) {
                                try {
                                    if (!((LocationManager) org.telegram.messenger.a.b.getSystemService("location")).isProviderEnabled("gps")) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.a, getParentActivity());
                                        int i = brb.L5;
                                        alertDialog$Builder.l(2131624120, 72, brb.v0(i, this.a), null);
                                        alertDialog$Builder.m(i, this.a);
                                        alertDialog$Builder.a.U = nd6.M0(2131749269, null);
                                        alertDialog$Builder.j(nd6.M0(2131751739, null), new k52(this));
                                        alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                                        alertDialog$Builder.o();
                                    }
                                } catch (Exception e2) {
                                    fd4.g(e2, true);
                                }
                            } else {
                                return;
                            }
                        }
                        h0();
                    } catch (RemoteException e3) {
                        w3d.k(e3);
                    }
                } catch (RemoteException e4) {
                    w3d.k(e4);
                }
            }
        } catch (RemoteException e5) {
            w3d.k(e5);
        }
    }

    public final void T(rl5 rl5Var) {
        if (this.F != null && getParentActivity() != null) {
            try {
                ((hn2) rl5Var).w();
                ((i7f) org.telegram.messenger.a.j()).initializeMaps(org.telegram.messenger.a.b);
                ((hn2) this.F).n(new o52(this, (byte) 0));
                this.g0 = true;
                if (this.h0) {
                    ((hn2) this.F).A();
                }
            } catch (Exception e) {
                fd4.g(e, true);
            }
        }
    }

    public final void U(zv1 zv1Var, wqb wqbVar, int i) {
        TLRPC.TL_messageMediaVenue H = this.O.H(i);
        if (H != null) {
            byte b = this.p0;
            o22 o22Var = this.b;
            if (b != 7) {
                o22Var.U2.p(true);
                TLRPC.GeoPoint geoPoint = H.geo;
                g0(geoPoint.lat, geoPoint._long);
            } else if (this.o0 != null) {
                if (zv1Var != null && zv1Var.X7()) {
                    jk.J(getParentActivity(), zv1Var.a(), new n52(this, H, (byte) 0), wqbVar);
                    return;
                }
                this.o0.b(H, this.p0, true, 0, 0L);
                o22Var.a(true);
            }
        }
    }

    public final void V(wqb wqbVar) {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null && parentActivity.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
            jk.A(getParentActivity()).show();
        } else if (this.i0 != null && this.E != null) {
            int i = brb.mj;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            ImageView imageView = this.n;
            asb.s(imageView, i, wqbVar, mode);
            imageView.setTag(Integer.valueOf(i));
            this.L.L(null);
            this.m0 = false;
            this.E.b(((i7f) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new ul5(this.i0.getLatitude(), this.i0.getLongitude())));
        }
    }

    public final void W(zv1 zv1Var, TLRPC.TL_messageMediaGeo tL_messageMediaGeo, wqb wqbVar, Long l) {
        if (zv1Var != null && zv1Var.X7()) {
            jk.J(getParentActivity(), zv1Var.a(), new jf(this, tL_messageMediaGeo, l, (byte) 23), wqbVar);
            return;
        }
        this.o0.b(tL_messageMediaGeo, this.p0, true, 0, l.longValue());
        this.b.a(true);
    }

    public final void Y(zv1 zv1Var, TLRPC.TL_messageMediaVenue tL_messageMediaVenue, wqb wqbVar) {
        if (zv1Var != null && zv1Var.X7()) {
            jk.J(getParentActivity(), zv1Var.a(), new n52(this, tL_messageMediaVenue, (byte) 1), wqbVar);
            return;
        }
        this.o0.b(tL_messageMediaVenue, this.p0, true, 0, 0L);
        this.b.a(true);
    }

    public final void Z(zv1 zv1Var, wqb wqbVar, int i) {
        t52 t52Var;
        zv1 zv1Var2;
        wqb wqbVar2;
        TLRPC.User user;
        TLRPC.TL_messageMediaVenue tL_messageMediaVenue;
        TLRPC.TL_messageMediaVenue tL_messageMediaVenue2;
        ue6 ue6Var = this.L;
        o22 o22Var = this.b;
        byte b = this.p0;
        if (b == 7) {
            if (i == 1 && (tL_messageMediaVenue2 = ue6Var.V) != null) {
                this.o0.b(tL_messageMediaVenue2, b, true, 0, 0L);
                o22Var.a(true);
                return;
            } else if (i == 2 && (tL_messageMediaVenue = ue6Var.W) != null) {
                this.o0.b(tL_messageMediaVenue, b, true, 0, 0L);
                o22Var.a(true);
                return;
            } else {
                t52Var = this;
                zv1Var2 = zv1Var;
                wqbVar2 = wqbVar;
            }
        } else if (i == 1) {
            if (this.o0 != null && this.j0 != null) {
                TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                tL_messageMediaGeo.geo = tL_geoPoint;
                tL_geoPoint.lat = hm.b0(this.j0.getLatitude());
                tL_messageMediaGeo.geo._long = hm.b0(this.j0.getLongitude());
                jk.X(o22Var.G3, o22Var.W0(), o22Var.S0() + 1, new kv0(this, zv1Var, tL_messageMediaGeo, wqbVar, (byte) 4));
                return;
            } else if (this.U) {
                jk.A(getParentActivity()).show();
                return;
            } else {
                return;
            }
        } else {
            t52Var = this;
            zv1Var2 = zv1Var;
            wqbVar2 = wqbVar;
            if (i == 2 && b == 1) {
                hf6 locationController = t52Var.getLocationController();
                long j = t52Var.W;
                if (locationController.i(j)) {
                    t52Var.getLocationController().k(j);
                    o22Var.a(true);
                    return;
                } else if (t52Var.i0 == null && t52Var.U) {
                    jk.A(t52Var.getParentActivity()).show();
                    return;
                } else if (t52Var.o0 != null && t52Var.getParentActivity() != null && t52Var.i0 != null) {
                    if (fh3.D(j)) {
                        user = o22Var.Z1.getMessagesController().Y1(Long.valueOf(j));
                    } else {
                        user = null;
                    }
                    jk.B(t52Var.getParentActivity(), false, user, new zf1(t52Var, (byte) 1), t52Var.a).show();
                    return;
                } else {
                    return;
                }
            }
        }
        Object I = ue6Var.I(i);
        if (I instanceof TLRPC.TL_messageMediaVenue) {
            jk.X(o22Var.G3, o22Var.W0(), o22Var.S0() + 1, new kv0(t52Var, zv1Var2, (TLRPC.TL_messageMediaVenue) I, wqbVar2, (byte) 5));
        }
    }

    public final void a0(Location location) {
        byte b;
        o22 o22Var = this.b;
        if (o22Var != null && o22Var.Z1 != null) {
            f0(location);
            ue6 ue6Var = this.L;
            if (ue6Var != null && (((b = this.p0) == 7 || b == 8) && !this.m0)) {
                ue6Var.L(this.j0);
            }
            getLocationController().n(location, this.V);
            this.V = false;
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.A6));
        hashSet.add(Integer.valueOf(brb.G6));
        hashSet.add(Integer.valueOf(brb.n5));
        hashSet.add(Integer.valueOf(brb.a7));
        hashSet.add(Integer.valueOf(brb.b7));
        hashSet.add(Integer.valueOf(brb.Fi));
        hashSet.add(Integer.valueOf(brb.Ji));
        hashSet.add(Integer.valueOf(brb.fj));
        hashSet.add(Integer.valueOf(brb.ij));
        hashSet.add(Integer.valueOf(brb.U7));
        hashSet.add(Integer.valueOf(brb.T7));
        hashSet.add(Integer.valueOf(brb.S7));
        hashSet.add(Integer.valueOf(brb.R7));
        hashSet.add(Integer.valueOf(brb.Q7));
        hashSet.add(Integer.valueOf(brb.P7));
        hashSet.add(Integer.valueOf(brb.O7));
        hashSet.add(Integer.valueOf(brb.J7));
        hashSet.add(Integer.valueOf(brb.d7));
        hashSet.add(Integer.valueOf(brb.i6));
    }

    public final void b0() {
        if (getParentActivity() != null) {
            try {
                getParentActivity().startActivity(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"));
            } catch (Exception unused) {
            }
        }
    }

    public final void c0() {
        Activity parentActivity;
        if (this.c0 && (parentActivity = getParentActivity()) != null) {
            this.c0 = false;
            int checkSelfPermission = parentActivity.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION");
            ue6 ue6Var = this.L;
            o22 o22Var = this.b;
            if (checkSelfPermission != 0) {
                String[] strArr = (!o22Var.I1 || o22Var.w4 == null || Build.VERSION.SDK_INT < 29) ? new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"} : new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_MEDIA_LOCATION"};
                this.T = true;
                if (ue6Var != null) {
                    ue6Var.O(this.U, true);
                }
                parentActivity.requestPermissions(strArr, 2);
            } else if (Build.VERSION.SDK_INT >= 29 && o22Var.I1 && o22Var.w4 != null && parentActivity.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION") != 0) {
                this.T = true;
                if (ue6Var != null) {
                    ue6Var.O(this.U, true);
                }
                parentActivity.requestPermissions(new String[]{"android.permission.ACCESS_MEDIA_LOCATION"}, 211);
            }
        }
    }

    public final void d0() {
        zd zdVar;
        fv fvVar;
        int i;
        int mapContentHeight;
        ul5 ul5Var;
        if (this.F != null && (zdVar = this.K) != null && (fvVar = this.M) != null) {
            xa9 L = fvVar.L(0);
            if (L != null) {
                i = L.a.getTop() + fvVar.getTop();
            } else {
                i = Integer.MAX_VALUE;
            }
            if (L != null && i < getMeasuredHeight()) {
                if (((su) ((hn2) this.F).b).getVisibility() == 4) {
                    ((su) ((hn2) this.F).b).setVisibility(0);
                    zdVar.setVisibility(0);
                }
                float f = i;
                boolean z = true;
                if (this.v0 < 1.0f) {
                    int[] iArr = this.w0;
                    getLocationInWindow(iArr);
                    f = Math.min(i, hm.U1(this.v0, -iArr[1], i));
                }
                int max = (int) Math.max(f, -getMapExtraTop());
                int max2 = (Math.max(0, L.a.getTop()) + fvVar.getTop()) - max;
                int min = (Math.min(this.t0, fvVar.getMeasuredHeight()) + fvVar.getTop()) - max;
                this.x0 = hm.L(32.0f) + max2;
                this.y0 = min;
                this.z0 = Math.max(0, this.r0 - (getMeasuredHeight() - max));
                float f2 = max;
                zdVar.setTranslationY(f2);
                zdVar.invalidate();
                this.r.setTranslationY(max2);
                this.n.setTranslationY(-Math.max(0, this.r0 - min));
                int top = fvVar.getTop();
                int i2 = min + max;
                float f3 = (top + i2) / 2.0f;
                float max3 = Math.max(f3, ((fvVar.getPaddingTop() + top) + i2) / 2.0f);
                int ceil = (int) Math.ceil(max3 - f3);
                if (ceil != this.D0) {
                    this.D0 = ceil;
                    hm.c3(new j52(this, (byte) 0));
                }
                float w = ow6.w(max + max2 + i2, 2.0f, max3, f3);
                int ceil2 = ((int) Math.ceil(max3)) + getMapExtraTop();
                float f4 = w - ceil2;
                ((su) ((hn2) this.F).b).setTranslationY(f4 - f2);
                int L2 = ((int) (w - f2)) - hm.L(48.0f);
                if (L2 != this.k0) {
                    this.k0 = L2;
                    this.P.setTranslationY(L2);
                }
                if (((su) ((hn2) this.F).b).getMeasuredHeight() > 0) {
                    mapContentHeight = ((su) ((hn2) this.F).b).getMeasuredHeight();
                } else {
                    mapContentHeight = getMapContentHeight();
                }
                int max4 = Math.max(0, (int) (mapContentHeight - (i2 - f4)));
                int i3 = ((ceil2 << 1) - mapContentHeight) + max4;
                p25 p25Var = this.E;
                if (p25Var != null) {
                    int i4 = this.E0;
                    if (i3 != i4 || max4 != this.F0) {
                        if (i4 >= 0) {
                            z = false;
                        }
                        if (z) {
                            ul5Var = getMapTarget();
                        } else if (ceil2 != this.C0) {
                            p25Var.d();
                            ul5Var = (ul5) this.E.d().b;
                        } else {
                            ul5Var = null;
                        }
                        this.C0 = ceil2;
                        this.E0 = i3;
                        this.F0 = max4;
                        this.E.n(0, hm.L(6.0f) + i3, 0, hm.L(6.0f) + max4);
                        if (ul5Var != null) {
                            this.E.h(((i7f) org.telegram.messenger.a.j()).newCameraUpdateLatLng(ul5Var));
                        }
                    }
                }
            } else if (((su) ((hn2) this.F).b).getVisibility() == 0) {
                ((su) ((hn2) this.F).b).setVisibility(4);
                zdVar.setVisibility(4);
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = op7.y4;
        ue6 ue6Var = this.L;
        if (i == i3) {
            this.U = false;
            this.T = false;
            e0();
            if (ue6Var != null) {
                ue6Var.O(this.U, this.T);
            }
            p25 p25Var = this.E;
            if (p25Var != null) {
                try {
                    p25Var.k(true);
                } catch (Exception e) {
                    fd4.g(e, true);
                }
            }
        } else if (i == op7.z4) {
            this.U = true;
            this.T = false;
            if (ue6Var != null) {
                ue6Var.O(true, false);
            }
        }
        Q();
        this.b.getClass();
        this.x.setVisibility(0);
    }

    @Override
    public final boolean e() {
        return !R();
    }

    public final void e0() {
        t52 t52Var;
        o22 o22Var = this.b;
        if (o22Var.I1) {
            if (o22Var.x4 != null) {
                hm.c3(new j52(this, (byte) 2));
                return;
            } else if (!this.U) {
                File file = o22Var.w4;
                boolean z = o22Var.v4;
                if (file != null) {
                    if (z) {
                        try {
                            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                            mediaMetadataRetriever.setDataSource(file.getAbsolutePath());
                            String extractMetadata = mediaMetadataRetriever.extractMetadata(23);
                            if (extractMetadata != null) {
                                Matcher matcher = Pattern.compile("([+\\-][0-9.]+)([+\\-][0-9.]+)").matcher(extractMetadata);
                                if (matcher.find() && matcher.groupCount() == 2) {
                                    hm.c3(new uma(this, Double.parseDouble(matcher.group(1)), Double.parseDouble(matcher.group(2)), (byte) 2));
                                    return;
                                }
                            }
                        } catch (NumberFormatException | Exception unused) {
                        }
                    } else {
                        t52Var = this;
                        float[] fArr = new float[2];
                        if (new ExifInterface(file.getAbsolutePath()).getLatLong(fArr)) {
                            hm.c3(new zy1(t52Var, fArr, (byte) 19));
                            return;
                        }
                        Location lastLocation = t52Var.getLastLocation();
                        t52Var.i0 = lastLocation;
                        t52Var.f0(lastLocation);
                        return;
                    }
                }
                t52Var = this;
                Location lastLocation2 = t52Var.getLastLocation();
                t52Var.i0 = lastLocation2;
                t52Var.f0(lastLocation2);
                return;
            } else {
                hm.c3(new j52(this, (byte) 8));
                return;
            }
        }
        Location lastLocation3 = getLastLocation();
        this.i0 = lastLocation3;
        f0(lastLocation3);
    }

    @Override
    public final boolean f() {
        return true;
    }

    public final void f0(Location location) {
        if (location != null) {
            Location location2 = new Location(location);
            this.i0 = location2;
            p25 p25Var = this.E;
            ue6 ue6Var = this.L;
            if (p25Var != null) {
                ul5 ul5Var = new ul5(location.getLatitude(), location.getLongitude());
                if (ue6Var != null) {
                    ue6Var.M(this.i0);
                }
                if (!this.m0) {
                    this.j0 = new Location(location);
                    if (this.n0) {
                        this.E.b(((i7f) org.telegram.messenger.a.j()).newCameraUpdateLatLng(ul5Var));
                        return;
                    }
                    this.n0 = true;
                    this.E.h(((i7f) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(ul5Var, this.E.e() - 4.0f));
                    return;
                }
                return;
            }
            ue6Var.M(location2);
        }
    }

    public final void g0(double d, double d2) {
        ml5 newCameraUpdateLatLngZoom;
        if (this.E != null) {
            int i = (d > 0.0d ? 1 : (d == 0.0d ? 0 : -1));
            if (i != 0 && d2 != 0.0d) {
                Location location = new Location("");
                this.j0 = location;
                location.reset();
                this.j0.setLatitude(d);
                this.j0.setLongitude(d2);
            } else {
                Location location2 = new Location("");
                this.i0 = location2;
                location2.reset();
                this.i0.setLatitude(d);
                this.i0.setLongitude(d2);
            }
            ul5 ul5Var = new ul5(d, d2);
            if (i != 0 && d2 != 0.0d) {
                newCameraUpdateLatLngZoom = ((i7f) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(ul5Var, this.E.e() - 4.0f);
            } else {
                newCameraUpdateLatLngZoom = ((i7f) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(ul5Var, this.E.f());
            }
            this.G = newCameraUpdateLatLngZoom;
            this.E.h(newCameraUpdateLatLngZoom);
            ue6 ue6Var = this.L;
            if (i != 0 && d2 != 0.0d) {
                ue6Var.L(this.j0);
            } else {
                ue6Var.M(this.i0);
            }
            ue6Var.H();
            this.M.y0(0, 1, null);
            this.l0 = true;
            if (i != 0 && d2 != 0.0d) {
                this.m0 = true;
            }
        }
    }

    @Override
    public int getButtonsHideOffset() {
        return hm.L(56.0f);
    }

    @Override
    public int getCurrentItemTop() {
        fv fvVar = this.M;
        if (fvVar.getChildCount() <= 0) {
            return Integer.MAX_VALUE;
        }
        int i = 0;
        e99 e99Var = (e99) fvVar.L(0);
        if (e99Var != null) {
            i = Math.max((int) e99Var.a.getY(), 0);
        }
        return hm.L(56.0f) + i;
    }

    @Override
    public int getFirstOffset() {
        return hm.L(56.0f) + getListTopPadding();
    }

    @Override
    public int getListTopPadding() {
        return this.M.getPaddingTop();
    }

    @Override
    public ArrayList<csb> getThemeDescriptions() {
        EditTextBoldCursor editTextBoldCursor;
        ArrayList<csb> arrayList = new ArrayList<>();
        t10 t10Var = new t10(this, (byte) 3);
        arrayList.add(new csb(this.K, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.h5));
        int i = brb.A5;
        fv fvVar = this.M;
        arrayList.add(new csb(fvVar, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i));
        r7 r7Var = this.x;
        if (r7Var != null) {
            editTextBoldCursor = r7Var.getSearchField();
        } else {
            editTextBoldCursor = null;
        }
        arrayList.add(new csb(editTextBoldCursor, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.j5));
        int i2 = brb.nj;
        ImageView imageView = this.n;
        arrayList.add(new csb(imageView, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i2));
        int i3 = brb.oj;
        arrayList.add(new csb(imageView, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i3));
        int i4 = brb.lj;
        r7 r7Var2 = this.r;
        arrayList.add(new csb(r7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, t10Var, i4));
        arrayList.add(new csb(r7Var2, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i2));
        arrayList.add(new csb(r7Var2, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i3));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.jj));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.kj));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.pj));
        arrayList.add(new csb(fvVar, 393216, new Class[]{t7a.class}, new String[]{"imageView"}, (Drawable[]) null, (bsb) null, brb.ej));
        arrayList.add(new csb(fvVar, 393216, new Class[]{t7a.class}, new String[]{"imageView"}, (Drawable[]) null, (bsb) null, brb.hj));
        arrayList.add(new csb(fvVar, 393248, new Class[]{t7a.class}, new String[]{"imageView"}, (Drawable[]) null, (bsb) null, brb.dj));
        arrayList.add(new csb(fvVar, 393248, new Class[]{t7a.class}, new String[]{"imageView"}, (Drawable[]) null, (bsb) null, brb.gj));
        arrayList.add(new csb(fvVar, 196608, new Class[]{if6.class}, new String[]{"frameLayout"}, (Drawable[]) null, (bsb) null, brb.Hi));
        return arrayList;
    }

    public final void h0() {
        zd zdVar;
        if (this.F != null && (zdVar = this.K) != null) {
            fv fvVar = this.M;
            xa9 L = fvVar.L(0);
            if (L != null) {
                L.a.getTop();
            } else {
                zdVar.getMeasuredHeight();
            }
            int i = this.s0;
            if (i < 0) {
                int L2 = hm.L(66.0f);
                byte b = this.p0;
                if (b != 1 && b != 7 && b != 8) {
                    i = L2;
                } else {
                    i = hm.L(66.0f) + L2;
                }
            }
            int measuredHeight = (fvVar.getMeasuredHeight() - getBottomInset()) - i;
            this.t0 = measuredHeight;
            if (L != null) {
                int bottom = measuredHeight - L.a.getBottom();
                int childCount = fvVar.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = fvVar.getChildAt(i2);
                    if (RecyclerView.S(childAt) > 0) {
                        childAt.setTranslationY(bottom);
                    }
                }
            }
            d0();
        }
    }

    public final void i0() {
        boolean z = this.d0;
        LinearLayout linearLayout = this.s;
        if (z) {
            boolean z2 = this.f0;
            u99 u99Var = this.N;
            if (z2) {
                u99Var.setEmptyView(null);
                linearLayout.setVisibility(8);
                return;
            }
            u99Var.setEmptyView(linearLayout);
            return;
        }
        linearLayout.setVisibility(8);
    }

    @Override
    public final int j() {
        return 1;
    }

    public final void j0() {
        if (this.F != null && this.K != null && getMeasuredHeight() != 0) {
            fv fvVar = this.M;
            xa9 L = fvVar.L(0);
            if (L != null) {
                View view = L.a;
                int bottom = view.getBottom();
                ue6 ue6Var = this.L;
                int b = ue6Var.b();
                int i = 1;
                while (true) {
                    if (i < b) {
                        if (ue6Var.d(i) != 11) {
                            xa9 L2 = fvVar.L(i);
                            if (L2 == null) {
                                break;
                            }
                            bottom = Math.max(bottom, L2.a.getBottom());
                        }
                        i++;
                    } else {
                        this.s0 = bottom - view.getBottom();
                        break;
                    }
                }
            }
            int i2 = this.s0;
            if (i2 < 0) {
                int L3 = hm.L(66.0f);
                byte b2 = this.p0;
                if (b2 != 1 && b2 != 7 && b2 != 8) {
                    i2 = L3;
                } else {
                    i2 = hm.L(66.0f) + L3;
                }
            }
            int measuredHeight = (fvVar.getMeasuredHeight() - getDefaultBottomInset()) - i2;
            int measuredHeight2 = getMeasuredHeight() + getMapExtraTop();
            int max = Math.max(hm.L(120.0f), measuredHeight - fvVar.getPaddingTop());
            if (measuredHeight2 != this.r0 || max != this.q0) {
                this.r0 = measuredHeight2;
                this.q0 = max;
                hm.c3(new j52(this, (byte) 3));
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnPreDrawListener(this.B0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnPreDrawListener(this.B0);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            Q();
        }
    }

    @Override
    public final void p() {
        op7.e().n(this, op7.y4);
        op7.e().n(this, op7.z4);
        this.y = true;
        zd zdVar = this.K;
        if (zdVar != null) {
            zdVar.invalidate();
        }
        try {
            p25 p25Var = this.E;
            if (p25Var != null) {
                p25Var.k(false);
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
        rl5 rl5Var = this.F;
        if (rl5Var != null) {
            ((su) ((hn2) rl5Var).b).setTranslationY((-hm.q.y) * 3);
        }
        try {
            rl5 rl5Var2 = this.F;
            if (rl5Var2 != null) {
                ((hn2) rl5Var2).z();
            }
        } catch (Exception unused) {
        }
        try {
            rl5 rl5Var3 = this.F;
            if (rl5Var3 != null) {
                ((hn2) rl5Var3).y();
                this.F = null;
            }
        } catch (Exception unused2) {
        }
        ue6 ue6Var = this.L;
        if (ue6Var != null) {
            ue6Var.F();
        }
        r52 r52Var = this.O;
        if (r52Var != null) {
            r52Var.F();
        }
        o22 o22Var = this.b;
        o22Var.U2.p(true);
        o22Var.U2.u().removeView(this.x);
    }

    @Override
    public final boolean q() {
        p();
        return false;
    }

    public void setDelegate(s52 s52Var) {
        this.o0 = s52Var;
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.b.b.invalidate();
        h0();
    }

    @Override
    public final void u() {
        this.x.setVisibility(8);
    }

    @Override
    public final void updateColors() {
        try {
            P();
        } catch (Exception e) {
            fd4.g(e, true);
        }
        r7 r7Var = this.x;
        if (r7Var != null) {
            try {
                if (r7Var.getSearchField() != null) {
                    r7Var.getSearchField().setCursorColor(brb.v0(brb.j5, this.a));
                }
            } catch (Exception e2) {
                fd4.g(e2, true);
            }
        }
    }

    @Override
    public final void y() {
        boolean z;
        o22 o22Var = this.b;
        if (o22Var != null && !o22Var.d) {
            z = true;
        } else {
            z = false;
        }
        this.L.U = z;
    }

    @Override
    public final void z(int i, boolean z) {
        if (z) {
            this.L.U = false;
        }
    }
}
