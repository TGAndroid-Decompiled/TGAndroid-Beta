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
public final class p52 extends x12 implements xsb, kr7 {
    public Location A0;
    public int B0;
    public boolean C0;
    public boolean D0;
    public boolean E0;
    public n52 F0;
    public final byte G0;
    public int H0;
    public int I0;
    public final ImageView J;
    public int J0;
    public final r7 K;
    public int K0;
    public final LinearLayout L;
    public float L0;
    public final TextView M;
    public final int[] M0;
    public final sqa N;
    public int N0;
    public boolean O;
    public int O0;
    public pn6 P;
    public int P0;
    public TextureView Q;
    public boolean Q0;
    public boolean R;
    public float R0;
    public boolean S;
    public final rs1 S0;
    public final Paint T;
    public int T0;
    public final RectF U;
    public boolean U0;
    public m35 V;
    public Object V0;
    public xm5 W;
    public int W0;
    public SurfaceView X0;
    public int Y0;
    public int Z0;
    public sm5 a0;
    public int a1;
    public float b0;
    public boolean c0;
    public final View d0;
    public final yc e0;
    public final bg6 f0;
    public final eu g0;
    public final ub9 h0;
    public final m52 i0;
    public final ImageView j0;
    public final l32 k0;
    public boolean l0;
    public boolean m0;
    public boolean n0;
    public boolean o0;
    public boolean p0;
    public final long q0;
    public final Paint r0;
    public AnimatorSet s0;
    public boolean t0;
    public boolean u0;
    public boolean v0;
    public boolean w0;
    public boolean x0;
    public boolean y0;
    public Location z0;

    public p52(j22 j22Var, Context context, final atb atbVar, boolean z) {
        super(j22Var, atbVar, context);
        ov1 ov1Var;
        int i;
        boolean z2;
        boolean z3;
        this.T = new Paint();
        this.U = new RectF();
        this.m0 = true;
        this.n0 = false;
        this.o0 = false;
        this.p0 = true;
        this.r0 = new Paint();
        this.t0 = true;
        int M = gl.M(120.0f);
        this.H0 = M;
        this.I0 = M;
        this.J0 = -1;
        this.K0 = Integer.MAX_VALUE;
        this.L0 = 1.0f;
        this.M0 = new int[2];
        this.O0 = Integer.MAX_VALUE;
        this.R0 = -1.0f;
        this.S0 = new rs1(this, (byte) 2);
        this.Z0 = -1;
        this.a1 = -1;
        gl.b0();
        j22 j22Var2 = this.d;
        e eVar = j22Var2.k1;
        if (eVar instanceof ov1) {
            ov1Var = (ov1) eVar;
        } else {
            ov1Var = null;
        }
        long k0 = j22Var2.k0();
        this.q0 = k0;
        if (this.d.P0) {
            this.G0 = (byte) 7;
            i = 7;
        } else if (z && ov1Var != null && ov1Var.h == null && !ov1Var.W7() && !rgc.D(ov1Var.i())) {
            this.G0 = (byte) 1;
            i = 1;
        } else {
            this.G0 = (byte) 0;
            i = 0;
        }
        or7.e().b(this, or7.y4);
        or7.e().b(this, or7.z4);
        this.v0 = false;
        this.u0 = false;
        this.w0 = false;
        bg6 bg6Var = this.f0;
        if (bg6Var != null) {
            bg6Var.F();
        }
        m52 m52Var = this.i0;
        if (m52Var != null) {
            m52Var.F();
        }
        if (getParentActivity() != null && getParentActivity().checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.o0 = z2;
        sqa a = this.d.h2.F().a(0, 2131232506);
        a.N();
        a.E0 = new b20(this, (byte) 3);
        this.N = a;
        a.setVisibility(8);
        a.setSearchFieldHint(ue6.M0(2131745554, null));
        a.setContentDescription(ue6.M0(2131745554, null));
        EditTextBoldCursor searchField = a.getSearchField();
        int i2 = etb.j5;
        cub.X(searchField, i2, atbVar);
        cub.v(searchField, i2, atbVar);
        cub.D(searchField, etb.Me, atbVar);
        new FrameLayout.LayoutParams(-1, gl.M(21.0f)).gravity = 83;
        yc ycVar = new yc((byte) 10, context, this);
        this.e0 = ycVar;
        ycVar.setWillNotDraw(false);
        View view = new View(context);
        this.d0 = view;
        view.setBackgroundDrawable(new mb1(etb.B0().o()));
        final ov1 ov1Var2 = ov1Var;
        r7 r7Var = new r7(context, null, 0, etb.v0(etb.lj, this.c), false, atbVar);
        this.K = r7Var;
        r7Var.setClickable(true);
        r7Var.setSubMenuOpenSide(2);
        r7Var.setAdditionalXOffset(gl.M(10.0f));
        r7Var.setAdditionalYOffset(-gl.M(10.0f));
        r7Var.d(2, 2131232221, null, ue6.M0(2131748436, null), true, false, atbVar);
        r7Var.d(3, 2131232357, null, ue6.M0(2131745666, null), true, false, atbVar);
        r7Var.d(4, 2131232192, null, ue6.M0(2131749021, null), true, false, atbVar);
        r7Var.setContentDescription(ue6.M0(2131754834, null));
        int M2 = gl.M(40.0f);
        int i3 = etb.nj;
        int v0 = etb.v0(i3, this.c);
        int i4 = etb.oj;
        rf0 h0 = etb.h0(M2, v0, etb.v0(i4, this.c));
        g4f.a(r7Var);
        r7Var.setTranslationZ(gl.M(2.0f));
        xi xiVar = fnc.a;
        r7Var.setOutlineProvider(xiVar);
        ytb M3 = cub.M(i3);
        ytb M4 = cub.M(i4);
        r7Var.setBackground(h0);
        cub.j(r7Var, h0, M3, M4, atbVar);
        r7Var.setIcon(2131232222);
        ycVar.addView(r7Var, vxe.d(40, 40.0f, 53, 0.0f, 12.0f, 12.0f, 0.0f));
        r7Var.setOnClickListener(new f91(this, (byte) 11));
        r7Var.setDelegate(new f52(this));
        ImageView imageView = new ImageView(context);
        this.J = imageView;
        rf0 h02 = etb.h0(gl.M(40.0f), etb.v0(i3, this.c), etb.v0(i4, this.c));
        g4f.a(imageView);
        imageView.setTranslationZ(gl.M(2.0f));
        imageView.setOutlineProvider(xiVar);
        ytb M5 = cub.M(i3);
        ytb M6 = cub.M(i4);
        imageView.setBackground(h02);
        cub.j(imageView, h02, M5, M6, atbVar);
        imageView.setImageResource(2131232113);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i5 = etb.mj;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        cub.s(imageView, i5, atbVar, mode);
        imageView.setTag(Integer.valueOf(i5));
        imageView.setContentDescription(ue6.M0(2131754826, null));
        ycVar.addView(imageView, vxe.d(40, 40.0f, 85, 0.0f, 0.0f, 12.0f, 12.0f));
        imageView.setOnClickListener(new fc1(this, atbVar, (byte) 11));
        LinearLayout linearLayout = new LinearLayout(context);
        this.L = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(0, gl.M(160.0f), 0, 0);
        linearLayout.setVisibility(8);
        addView(linearLayout, vxe.c(-1.0f, -1));
        linearLayout.setOnTouchListener(new q02((byte) 2));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(2131231647);
        cub.s(imageView2, etb.W5, atbVar, mode);
        linearLayout.addView(imageView2, vxe.o(-2, -2));
        TextView textView = new TextView(context);
        int i6 = etb.X5;
        cub.X(textView, i6, atbVar);
        textView.setGravity(17);
        textView.setTypeface(gl.o());
        et2.q(17.0f, 1, 2131747900, textView, null);
        TextView m = zo8.m(linearLayout, textView, vxe.t(-2, -2, 17, 0, 11, 0, 0), context);
        this.M = m;
        cub.X(m, i6, atbVar);
        m.setGravity(17);
        m.setTextSize(1, 15.0f);
        m.setPadding(gl.M(40.0f), 0, gl.M(40.0f), 0);
        linearLayout.addView(m, vxe.t(-2, -2, 17, 0, 6, 0, 0));
        eu euVar = new eu(this, context, atbVar, (byte) 9);
        this.g0 = euVar;
        setBlur3Capture(euVar);
        this.n = true;
        euVar.setClipToPadding(false);
        bg6 bg6Var2 = new bg6(context, i, k0, true, atbVar, this.d.P0, false, false);
        this.f0 = bg6Var2;
        euVar.setAdapter(bg6Var2);
        j22 j22Var3 = this.d;
        if (j22Var3 != null && (j22Var3.I0 || j22Var3.Q0)) {
            z3 = true;
        } else {
            z3 = false;
        }
        bg6Var2.X = z3;
        euVar.setItemAnimator(null);
        bg6Var2.O(this.o0, this.n0);
        euVar.setVerticalScrollBarEnabled(false);
        euVar.x1();
        l32 l32Var = new l32(this, euVar);
        this.k0 = l32Var;
        euVar.setLayoutManager(l32Var);
        addView(euVar, vxe.e(-1, -1, 51));
        euVar.setOnScrollListener(new l52(this, (byte) 0));
        euVar.setOnItemClickListener(new ib9(this) {
            public final p52 b;

            {
                this.b = this;
            }

            @Override
            public final void c(int i7, View view2) {
                byte b = r4;
                atb atbVar2 = atbVar;
                ov1 ov1Var3 = ov1Var2;
                p52 p52Var = this.b;
                switch (b) {
                    case 0:
                        p52Var.n0(ov1Var3, atbVar2, i7);
                        return;
                    default:
                        p52Var.j0(ov1Var3, atbVar2, i7);
                        return;
                }
            }
        });
        bg6Var2.P(this.H0);
        addView(ycVar, indexOfChild(euVar), vxe.e(-1, -1, 51));
        xm5 onCreateMapView = ((r9f) a.j()).onCreateMapView(context);
        this.W = onCreateMapView;
        dn2 dn2Var = (dn2) onCreateMapView;
        dn2Var.c = new f52(this);
        dn2Var.d = new t01(this, atbVar, (byte) 24);
        new Thread(new h52(this, onCreateMapView, (byte) 0)).start();
        ImageView imageView3 = new ImageView(context);
        this.j0 = imageView3;
        imageView3.setImageResource(2131231654);
        ycVar.addView(imageView3, vxe.e(28, 48, 49));
        ub9 ub9Var = new ub9(context, atbVar);
        this.h0 = ub9Var;
        ub9Var.setSections(true);
        ub9Var.setClipToPadding(false);
        ub9Var.setVisibility(8);
        ub9Var.setLayoutManager(new a86(1, false));
        m52 m52Var2 = new m52(this, context, atbVar, this.d.P0);
        this.i0 = m52Var2;
        m52Var2.n = new f52(this);
        ub9Var.setItemAnimator(null);
        addView(ub9Var, vxe.e(-1, -1, 51));
        a(ub9Var);
        if (this.d.H4 != null) {
            this.P = new pn6(new e52(this, (byte) 9));
        }
        ub9Var.setOnScrollListener(new l52(this, (byte) 1));
        ub9Var.setOnItemClickListener(new ib9(this) {
            public final p52 b;

            {
                this.b = this;
            }

            @Override
            public final void c(int i7, View view2) {
                byte b = r4;
                atb atbVar2 = atbVar;
                ov1 ov1Var3 = ov1Var2;
                p52 p52Var = this.b;
                switch (b) {
                    case 0:
                        p52Var.n0(ov1Var3, atbVar2, i7);
                        return;
                    default:
                        p52Var.j0(ov1Var3, atbVar2, i7);
                        return;
                }
            }
        });
        x0();
    }

    private int getBottomInset() {
        g0();
        return gl.V1(0.0f, getDefaultBottomInset(), getMinBottomInset());
    }

    private int getBottomRoom() {
        return this.f - this.h;
    }

    private int getDefaultBottomInset() {
        if (g0()) {
            return gl.M(8.0f) + getBottomRoom();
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

    private og6 getLocationController() {
        return this.d.k1.getLocationController();
    }

    private int getMapContentHeight() {
        return gl.M(10.0f) + this.I0 + this.Y0;
    }

    private int getMapExtraTop() {
        return gl.M(8.0f) + this.d.T.c;
    }

    private an5 getMapTarget() {
        Location location;
        if (this.D0 && (location = this.A0) != null) {
            return new an5(location.getLatitude(), this.A0.getLongitude());
        }
        Location location2 = this.z0;
        if (location2 != null) {
            return new an5(location2.getLatitude(), this.z0.getLongitude());
        }
        return null;
    }

    private fg7 getMessagesController() {
        return this.d.k1.getMessagesController();
    }

    private int getMinBottomInset() {
        if (g0()) {
            return getDefaultBottomInset();
        }
        return Math.min(getBottomRoom(), this.d.T.e);
    }

    private Activity getParentActivity() {
        e eVar;
        j22 j22Var = this.d;
        if (j22Var != null && (eVar = j22Var.k1) != null) {
            return eVar.getParentActivity();
        }
        return null;
    }

    private dgc getUserConfig() {
        return this.d.k1.getUserConfig();
    }

    @Override
    public final void A(boolean z) {
        int i;
        this.Q0 = z;
        if (z) {
            this.d.getClass();
            i = 0;
        } else {
            i = 8;
        }
        this.N.setVisibility(i);
    }

    @Override
    public final void B() {
        this.S = false;
        y0();
    }

    @Override
    public final void H() {
        boolean z;
        j22 j22Var = this.d;
        if (j22Var != null && !j22Var.G) {
            z = true;
        } else {
            z = false;
        }
        this.f0.U = z;
    }

    @Override
    public final void I(boolean z) {
        if (z) {
            this.f0.U = false;
        }
    }

    @Override
    public final void L() {
        xm5 xm5Var = this.W;
        if (xm5Var != null && this.x0) {
            try {
                ((dn2) xm5Var).A();
            } catch (Exception e) {
                zd4.g(e, true);
            }
        }
        this.y0 = false;
        y0();
    }

    @Override
    public final void N(int i, int i2) {
        int i3;
        int i4;
        j22 j22Var = this.d;
        if (!j22Var.h2.N && j22Var.y2.Q() <= gl.M(20.0f)) {
            if (j22Var.l()) {
                i4 = (int) (i2 / 3.5f);
            } else {
                i4 = (i2 / 5) << 1;
            }
            i3 = i4 - gl.M(52.0f);
            if (i3 < 0) {
                i3 = 0;
            }
            j22Var.J = true;
        } else {
            j22Var.J = false;
            i3 = 0;
        }
        this.g0.w1(0, i3, 0, getMinBottomInset());
        this.h0.w1(0, 0, 0, this.f);
    }

    @Override
    public final void O() {
        xm5 xm5Var = this.W;
        if (xm5Var != null && this.x0) {
            try {
                ((dn2) xm5Var).B();
            } catch (Throwable th) {
                zd4.g(th, true);
            }
        }
        this.y0 = true;
        y0();
    }

    @Override
    public final void R(ky kyVar) {
        this.L0 = kyVar.v;
        s0();
    }

    @Override
    public final void T(x12 x12Var) {
        long j;
        setHeaderTitle(ue6.M0(2131745174, null));
        if (((rt) ((dn2) this.W).b).getParent() == null) {
            FrameLayout.LayoutParams e = vxe.e(-1, gl.M(10.0f) + this.H0, 51);
            yc ycVar = this.e0;
            ycVar.addView((rt) ((dn2) this.W).b, 0, e);
            ycVar.addView(this.d0, 1, vxe.c(-1.0f, -1));
        }
        this.S = true;
        xm5 xm5Var = this.W;
        if (xm5Var != null && this.x0) {
            try {
                ((dn2) xm5Var).B();
            } catch (Throwable th) {
                zd4.g(th, true);
            }
        }
        this.y0 = true;
        r0();
        y0();
        m35 m35Var = this.V;
        if (m35Var != null) {
            try {
                m35Var.k(true);
            } catch (Exception e2) {
                zd4.g(e2, true);
            }
        }
        f0();
        boolean x = this.d.d3.x();
        e52 e52Var = new e52(this, (byte) 1);
        if (x) {
            j = 200;
        } else {
            j = 0;
        }
        gl.e3(e52Var, j);
        this.k0.g1(0, 0);
        w0();
    }

    @Override
    public final void V() {
        this.g0.C0(0);
    }

    @Override
    public final boolean Z() {
        return false;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(etb.A6));
        hashSet.add(Integer.valueOf(etb.G6));
        hashSet.add(Integer.valueOf(etb.n5));
        hashSet.add(Integer.valueOf(etb.a7));
        hashSet.add(Integer.valueOf(etb.b7));
        hashSet.add(Integer.valueOf(etb.Fi));
        hashSet.add(Integer.valueOf(etb.Ji));
        hashSet.add(Integer.valueOf(etb.fj));
        hashSet.add(Integer.valueOf(etb.ij));
        hashSet.add(Integer.valueOf(etb.U7));
        hashSet.add(Integer.valueOf(etb.T7));
        hashSet.add(Integer.valueOf(etb.S7));
        hashSet.add(Integer.valueOf(etb.R7));
        hashSet.add(Integer.valueOf(etb.Q7));
        hashSet.add(Integer.valueOf(etb.P7));
        hashSet.add(Integer.valueOf(etb.O7));
        hashSet.add(Integer.valueOf(etb.J7));
        hashSet.add(Integer.valueOf(etb.d7));
        hashSet.add(Integer.valueOf(etb.i6));
    }

    @Override
    public final void b0(hq hqVar) {
        boolean z;
        hqVar.a(this.P0);
        hqVar.d(this.O);
        hqVar.d(this.R);
        TextureView textureView = this.Q;
        if (textureView != null && textureView.isAttachedToWindow()) {
            z = true;
        } else {
            z = false;
        }
        hqVar.d(z);
    }

    public final void c0(sm5 sm5Var) {
        Object obj = new Object();
        this.V0 = obj;
        this.U0 = true;
        m35 m35Var = this.V;
        ni2 ni2Var = new ni2(this, obj, false, (byte) 15);
        zo4 zo4Var = m35Var.a;
        l25 l25Var = ((j35) sm5Var).a;
        th4 th4Var = new th4(ni2Var, (byte) 7);
        zo4Var.getClass();
        try {
            x1f.i(l25Var, "CameraUpdate must not be null.");
            lge lgeVar = (lge) zo4Var.b;
            dfd dfdVar = new dfd(th4Var);
            Parcel R = lgeVar.R();
            crd.c(R, (ao5) l25Var.a);
            crd.c(R, dfdVar);
            lgeVar.V(R, 6);
        } catch (RemoteException e) {
            u5d.k(e);
        }
    }

    public final void d0() {
        yc ycVar;
        if (this.W != null && (ycVar = this.e0) != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ycVar.getLayoutParams();
            if (layoutParams != null) {
                int i = layoutParams.height;
                int i2 = this.I0;
                if (i != i2) {
                    layoutParams.height = i2;
                    ycVar.setLayoutParams(layoutParams);
                }
            }
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ((rt) ((dn2) this.W).b).getLayoutParams();
            if (layoutParams2 != null && layoutParams2.height != getMapContentHeight() - this.W0) {
                layoutParams2.height = getMapContentHeight() - this.W0;
                ((rt) ((dn2) this.W).b).setLayoutParams(layoutParams2);
            }
            this.f0.P(this.H0);
            eu euVar = this.g0;
            zc9 L = euVar.L(0);
            if (L != null) {
                View view = L.a;
                if (view.getLayoutParams() != null && view.getLayoutParams().height != this.H0) {
                    view.getLayoutParams().height = this.H0;
                    view.requestLayout();
                }
            }
            l32 l32Var = this.k0;
            l32Var.M = 0;
            l32Var.o1();
            euVar.requestLayout();
            w0();
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = or7.y4;
        bg6 bg6Var = this.f0;
        int i4 = 0;
        if (i == i3) {
            this.o0 = false;
            this.n0 = false;
            t0();
            if (bg6Var != null) {
                bg6Var.O(this.o0, this.n0);
            }
            m35 m35Var = this.V;
            if (m35Var != null) {
                try {
                    m35Var.k(true);
                } catch (Exception e) {
                    zd4.g(e, true);
                }
            }
        } else if (i == or7.z4) {
            this.o0 = true;
            this.n0 = false;
            if (bg6Var != null) {
                bg6Var.O(true, false);
            }
        }
        f0();
        if (this.Q0) {
            this.d.getClass();
        } else {
            i4 = 8;
        }
        this.N.setVisibility(i4);
    }

    public final void e0() {
        boolean z;
        r7 r7Var = this.K;
        if (r7Var != null) {
            r7Var.setIconColor(etb.v0(etb.lj, this.c));
            this.K.I(etb.v0(etb.G8, this.c));
            this.K.O(etb.v0(etb.F8, this.c), true);
            this.K.O(etb.v0(etb.E8, this.c), false);
        }
        if (this.V != null) {
            if (etb.I.o() || gl.B(etb.v0(etb.d6, this.c)) < 0.721f) {
                z = true;
            } else {
                z = false;
            }
            boolean z2 = this.l0;
            if (z) {
                if (!z2) {
                    this.l0 = true;
                    this.V.i(((r9f) a.j()).loadRawResourceStyle(a.b, 2131624086));
                }
            } else if (z2) {
                this.l0 = false;
                this.V.i(null);
            }
        }
    }

    @Override
    public final void f(Canvas canvas, RectF rectF) {
        Canvas canvas2;
        rt rtVar;
        h(canvas, rectF, this.L, false);
        yc ycVar = this.e0;
        if (ycVar != null && ycVar.getVisibility() == 0 && ycVar.getAlpha() > 0.0f) {
            float x = ycVar.getX();
            float y = ycVar.getY();
            float measuredWidth = x + ycVar.getMeasuredWidth();
            float measuredHeight = (ycVar.getMeasuredHeight() + y) - this.P0;
            if (measuredHeight > y && rectF.intersects(x, y, measuredWidth, measuredHeight)) {
                canvas.save();
                canvas.clipRect(x, y, measuredWidth, measuredHeight);
                int v0 = etb.v0(etb.h5, this.c);
                Paint paint = this.T;
                paint.setColor(v0);
                canvas2 = canvas;
                canvas2.drawRect(x, y, measuredWidth, measuredHeight, paint);
                if (!this.O) {
                    xm5 xm5Var = this.W;
                    if (xm5Var != null) {
                        rtVar = (rt) ((dn2) xm5Var).b;
                    } else {
                        rtVar = null;
                    }
                    if (rtVar != null && rtVar.getParent() == ycVar && rtVar.getVisibility() == 0 && rtVar.getAlpha() > 0.0f) {
                        TextureView textureView = this.Q;
                        if ((textureView != null && textureView.isAttachedToWindow()) || this.R) {
                            h(canvas2, rectF, rtVar, false);
                        } else if (this.P != null) {
                            float x2 = rtVar.getX() + x;
                            float y2 = rtVar.getY() + y;
                            float x3 = rtVar.getX() + x + rtVar.getWidth();
                            float y3 = rtVar.getY() + y + rtVar.getHeight();
                            RectF rectF2 = this.U;
                            rectF2.set(x2, y2, x3, y3);
                            this.P.a(canvas2, rectF2, rtVar.getAlpha());
                        }
                    }
                    h(canvas2, rectF, this.d0, false);
                    h(canvas2, rectF, this.j0, false);
                }
                canvas2.restore();
                h(canvas2, rectF, this.g0, false);
                h(canvas2, rectF, this.h0, false);
            }
        }
        canvas2 = canvas;
        h(canvas2, rectF, this.g0, false);
        h(canvas2, rectF, this.h0, false);
    }

    public final void f0() {
        if (getMeasuredHeight() != 0 && this.W != null) {
            int N0 = this.d.N0();
            eu euVar = this.g0;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) euVar.getLayoutParams();
            layoutParams.topMargin = N0;
            euVar.setLayoutParams(layoutParams);
            yc ycVar = this.e0;
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ycVar.getLayoutParams();
            layoutParams2.topMargin = 0;
            layoutParams2.height = this.I0;
            ycVar.setLayoutParams(layoutParams2);
            ub9 ub9Var = this.h0;
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) ub9Var.getLayoutParams();
            layoutParams3.topMargin = N0;
            ub9Var.setLayoutParams(layoutParams3);
            int i = this.H0;
            bg6 bg6Var = this.f0;
            bg6Var.P(i);
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) ((rt) ((dn2) this.W).b).getLayoutParams();
            if (layoutParams4 != null) {
                layoutParams4.height = gl.M(10.0f) + this.I0;
                ((rt) ((dn2) this.W).b).setLayoutParams(layoutParams4);
            }
            bg6Var.f();
            w0();
        }
    }

    public final boolean g0() {
        d12 d12Var = this.d.B2;
        if (d12Var != null && d12Var.getVisibility() != 8) {
            return true;
        }
        return false;
    }

    @Override
    public int getButtonsHideOffset() {
        return gl.M(56.0f);
    }

    @Override
    public int getCurrentItemTop() {
        eu euVar = this.g0;
        if (euVar.getChildCount() <= 0) {
            return Integer.MAX_VALUE;
        }
        int i = 0;
        eb9 eb9Var = (eb9) euVar.L(0);
        if (eb9Var != null) {
            i = Math.max((int) eb9Var.a.getY(), 0);
        }
        return gl.M(56.0f) + i;
    }

    @Override
    public int getFirstOffset() {
        return gl.M(56.0f) + getListTopPadding();
    }

    @Override
    public int getListTopPadding() {
        return this.g0.getPaddingTop();
    }

    @Override
    public int getSheetTopMoveDelta() {
        return gl.M(11.0f);
    }

    @Override
    public ArrayList<eub> getThemeDescriptions() {
        EditTextBoldCursor editTextBoldCursor;
        ArrayList<eub> arrayList = new ArrayList<>();
        e10 e10Var = new e10(this, (byte) 3);
        arrayList.add(new eub(this.e0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.h5));
        int i = etb.A5;
        eu euVar = this.g0;
        arrayList.add(new eub(euVar, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, i));
        sqa sqaVar = this.N;
        if (sqaVar != null) {
            editTextBoldCursor = sqaVar.getSearchField();
        } else {
            editTextBoldCursor = null;
        }
        arrayList.add(new eub(editTextBoldCursor, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.j5));
        int i2 = etb.nj;
        ImageView imageView = this.J;
        arrayList.add(new eub(imageView, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, i2));
        int i3 = etb.oj;
        arrayList.add(new eub(imageView, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, i3));
        int i4 = etb.lj;
        r7 r7Var = this.K;
        arrayList.add(new eub(r7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, e10Var, i4));
        arrayList.add(new eub(r7Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, i2));
        arrayList.add(new eub(r7Var, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, i3));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.jj));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.kj));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.pj));
        arrayList.add(new eub(euVar, 393216, new Class[]{x9a.class}, new String[]{"imageView"}, (Drawable[]) null, (dub) null, etb.ej));
        arrayList.add(new eub(euVar, 393216, new Class[]{x9a.class}, new String[]{"imageView"}, (Drawable[]) null, (dub) null, etb.hj));
        arrayList.add(new eub(euVar, 393248, new Class[]{x9a.class}, new String[]{"imageView"}, (Drawable[]) null, (dub) null, etb.dj));
        arrayList.add(new eub(euVar, 393248, new Class[]{x9a.class}, new String[]{"imageView"}, (Drawable[]) null, (dub) null, etb.gj));
        arrayList.add(new eub(euVar, 196608, new Class[]{pg6.class}, new String[]{"frameLayout"}, (Drawable[]) null, (dub) null, etb.Hi));
        return arrayList;
    }

    public final void h0(m35 m35Var) {
        PackageManager packageManager;
        this.V = m35Var;
        e52 e52Var = new e52(this, (byte) 4);
        zo4 zo4Var = m35Var.a;
        t25 t25Var = new t25(e52Var, (byte) 5);
        zo4Var.getClass();
        try {
            lge lgeVar = (lge) zo4Var.b;
            dfd dfdVar = new dfd(t25Var, (char) 0);
            Parcel R = lgeVar.R();
            crd.c(R, dfdVar);
            lgeVar.V(R, 42);
            if (etb.I.o() || gl.B(etb.v0(etb.d6, this.c)) < 0.721f) {
                this.l0 = true;
                this.V.i(((r9f) a.j()).loadRawResourceStyle(a.b, 2131624086));
            }
            if (this.V != null) {
                Location location = new Location("network");
                this.A0 = location;
                location.setLatitude(20.659322d);
                this.A0.setLongitude(-11.40625d);
                try {
                    this.V.k(true);
                } catch (Exception e) {
                    zd4.g(e, true);
                }
                this.V.g().S();
                this.V.g().T();
                this.V.g().R();
                this.V.l(new f52(this));
                m35 m35Var2 = this.V;
                e52 e52Var2 = new e52(this, (byte) 5);
                zo4 zo4Var2 = m35Var2.a;
                t25 t25Var2 = new t25(e52Var2, (byte) 3);
                zo4Var2.getClass();
                try {
                    lge lgeVar2 = (lge) zo4Var2.b;
                    dfd dfdVar2 = new dfd(t25Var2, (byte) 0, false);
                    Parcel R2 = lgeVar2.R();
                    crd.c(R2, dfdVar2);
                    lgeVar2.V(R2, 99);
                    m35 m35Var3 = this.V;
                    j52 j52Var = new j52(this, (byte) 1);
                    zo4 zo4Var3 = m35Var3.a;
                    t25 t25Var3 = new t25(j52Var, (byte) 1);
                    zo4Var3.getClass();
                    try {
                        lge lgeVar3 = (lge) zo4Var3.b;
                        dfd dfdVar3 = new dfd(t25Var3, (byte) 0);
                        Parcel R3 = lgeVar3.R();
                        crd.c(R3, dfdVar3);
                        lgeVar3.V(R3, 36);
                        this.V.m(new x22((byte) 7));
                        t0();
                        gl.e3(new e52(this, (byte) 6), 200L);
                        if (this.m0 && getParentActivity() != null) {
                            this.m0 = false;
                            Activity parentActivity = getParentActivity();
                            if (parentActivity == null || (packageManager = parentActivity.getPackageManager()) == null || packageManager.hasSystemFeature("android.hardware.location.gps")) {
                                try {
                                    if (!((LocationManager) a.b.getSystemService("location")).isProviderEnabled("gps")) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getParentActivity());
                                        int i = etb.L5;
                                        alertDialog$Builder.l(2131624122, 72, etb.v0(i, this.c), null);
                                        alertDialog$Builder.m(i, this.c);
                                        alertDialog$Builder.a.U = ue6.M0(2131749293, null);
                                        alertDialog$Builder.j(ue6.M0(2131751763, null), new f52(this));
                                        alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                                        alertDialog$Builder.o();
                                    }
                                } catch (Exception e2) {
                                    zd4.g(e2, true);
                                }
                            } else {
                                return;
                            }
                        }
                        w0();
                    } catch (RemoteException e3) {
                        u5d.k(e3);
                    }
                } catch (RemoteException e4) {
                    u5d.k(e4);
                }
            }
        } catch (RemoteException e5) {
            u5d.k(e5);
        }
    }

    public final void i0(xm5 xm5Var) {
        if (this.W != null && getParentActivity() != null) {
            try {
                ((dn2) xm5Var).t();
                ((r9f) a.j()).initializeMaps(a.b);
                ((dn2) this.W).l(new j52(this, (byte) 0));
                this.x0 = true;
                if (this.y0) {
                    ((dn2) this.W).B();
                }
            } catch (Exception e) {
                zd4.g(e, true);
            }
        }
    }

    @Override
    public final void j(ArrayList arrayList) {
        rt rtVar;
        arrayList.add(this.L);
        arrayList.add(this.e0);
        xm5 xm5Var = this.W;
        if (xm5Var != null) {
            rtVar = (rt) ((dn2) xm5Var).b;
        } else {
            rtVar = null;
        }
        arrayList.add(rtVar);
        arrayList.add(this.d0);
        arrayList.add(this.j0);
        super.j(arrayList);
        arrayList.add(this.h0);
    }

    public final void j0(ov1 ov1Var, atb atbVar, int i) {
        TLRPC.TL_messageMediaVenue H = this.i0.H(i);
        if (H != null) {
            byte b = this.G0;
            j22 j22Var = this.d;
            if (b != 7) {
                j22Var.h2.x(true);
                TLRPC.GeoPoint geoPoint = H.geo;
                v0(geoPoint.lat, geoPoint._long);
            } else if (this.F0 != null) {
                if (ov1Var != null && ov1Var.W7()) {
                    ij.I(getParentActivity(), ov1Var.a(), new i52(this, H, (byte) 0), atbVar);
                    return;
                }
                this.F0.b(H, this.G0, true, 0, 0L);
                j22Var.W(true);
            }
        }
    }

    @Override
    public final boolean k() {
        return true;
    }

    public final void k0(atb atbVar) {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null && parentActivity.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
            ij.A(getParentActivity()).show();
        } else if (this.z0 != null && this.V != null) {
            int i = etb.mj;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            ImageView imageView = this.J;
            cub.s(imageView, i, atbVar, mode);
            imageView.setTag(Integer.valueOf(i));
            this.f0.L(null);
            this.D0 = false;
            c0(((r9f) a.j()).newCameraUpdateLatLng(new an5(this.z0.getLatitude(), this.z0.getLongitude())));
        }
    }

    @Override
    public final boolean l() {
        return true;
    }

    public final void l0(ov1 ov1Var, TLRPC.TL_messageMediaGeo tL_messageMediaGeo, atb atbVar, Long l) {
        if (ov1Var != null && ov1Var.W7()) {
            ij.I(getParentActivity(), ov1Var.a(), new he(this, tL_messageMediaGeo, l, (byte) 23), atbVar);
            return;
        }
        this.F0.b(tL_messageMediaGeo, this.G0, true, 0, l.longValue());
        this.d.W(true);
    }

    public final void m0(ov1 ov1Var, TLRPC.TL_messageMediaVenue tL_messageMediaVenue, atb atbVar) {
        if (ov1Var != null && ov1Var.W7()) {
            ij.I(getParentActivity(), ov1Var.a(), new i52(this, tL_messageMediaVenue, (byte) 1), atbVar);
            return;
        }
        this.F0.b(tL_messageMediaVenue, this.G0, true, 0, 0L);
        this.d.W(true);
    }

    public final void n0(ov1 ov1Var, atb atbVar, int i) {
        p52 p52Var;
        ov1 ov1Var2;
        atb atbVar2;
        TLRPC.User user;
        TLRPC.TL_messageMediaVenue tL_messageMediaVenue;
        TLRPC.TL_messageMediaVenue tL_messageMediaVenue2;
        bg6 bg6Var = this.f0;
        j22 j22Var = this.d;
        byte b = this.G0;
        if (b == 7) {
            if (i == 1 && (tL_messageMediaVenue2 = bg6Var.V) != null) {
                this.F0.b(tL_messageMediaVenue2, b, true, 0, 0L);
                j22Var.W(true);
                return;
            } else if (i == 2 && (tL_messageMediaVenue = bg6Var.W) != null) {
                this.F0.b(tL_messageMediaVenue, b, true, 0, 0L);
                j22Var.W(true);
                return;
            } else {
                p52Var = this;
                ov1Var2 = ov1Var;
                atbVar2 = atbVar;
            }
        } else if (i == 1) {
            if (this.F0 != null && this.A0 != null) {
                TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                tL_messageMediaGeo.geo = tL_geoPoint;
                tL_geoPoint.lat = gl.c0(this.A0.getLatitude());
                tL_messageMediaGeo.geo._long = gl.c0(this.A0.getLongitude());
                ij.X(j22Var.N2, j22Var.k0(), j22Var.f0() + 1, new wu0(this, ov1Var, tL_messageMediaGeo, atbVar, (byte) 4));
                return;
            } else if (this.o0) {
                ij.A(getParentActivity()).show();
                return;
            } else {
                return;
            }
        } else {
            p52Var = this;
            ov1Var2 = ov1Var;
            atbVar2 = atbVar;
            if (i == 2 && b == 1) {
                og6 locationController = p52Var.getLocationController();
                long j = p52Var.q0;
                if (locationController.i(j)) {
                    p52Var.getLocationController().k(j);
                    j22Var.W(true);
                    return;
                } else if (p52Var.z0 == null && p52Var.o0) {
                    ij.A(p52Var.getParentActivity()).show();
                    return;
                } else if (p52Var.F0 != null && p52Var.getParentActivity() != null && p52Var.z0 != null) {
                    if (bh3.D(j)) {
                        user = j22Var.k1.getMessagesController().X1(Long.valueOf(j));
                    } else {
                        user = null;
                    }
                    ij.B(p52Var.getParentActivity(), false, user, new nf1(p52Var, (byte) 1), p52Var.c).show();
                    return;
                } else {
                    return;
                }
            }
        }
        Object I = bg6Var.I(i);
        if (I instanceof TLRPC.TL_messageMediaVenue) {
            ij.X(j22Var.N2, j22Var.k0(), j22Var.f0() + 1, new wu0(p52Var, ov1Var2, (TLRPC.TL_messageMediaVenue) I, atbVar2, (byte) 5));
        }
    }

    public final void o0(Location location) {
        byte b;
        j22 j22Var = this.d;
        if (j22Var != null && j22Var.k1 != null) {
            u0(location);
            bg6 bg6Var = this.f0;
            if (bg6Var != null && (((b = this.G0) == 7 || b == 8) && !this.D0)) {
                bg6Var.L(this.A0);
            }
            getLocationController().n(location, this.p0);
            this.p0 = false;
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnPreDrawListener(this.S0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnPreDrawListener(this.S0);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            f0();
        }
    }

    public final void p0() {
        if (getParentActivity() != null) {
            try {
                getParentActivity().startActivity(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"));
            } catch (Exception unused) {
            }
        }
    }

    @Override
    public final int q() {
        return 1;
    }

    public final void q0() {
        Activity parentActivity;
        if (this.t0 && (parentActivity = getParentActivity()) != null) {
            this.t0 = false;
            int checkSelfPermission = parentActivity.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION");
            bg6 bg6Var = this.f0;
            j22 j22Var = this.d;
            if (checkSelfPermission != 0) {
                String[] strArr = (!j22Var.P0 || j22Var.y4 == null || Build.VERSION.SDK_INT < 29) ? new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"} : new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_MEDIA_LOCATION"};
                this.n0 = true;
                if (bg6Var != null) {
                    bg6Var.O(this.o0, true);
                }
                parentActivity.requestPermissions(strArr, 2);
            } else if (Build.VERSION.SDK_INT >= 29 && j22Var.P0 && j22Var.y4 != null && parentActivity.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION") != 0) {
                this.n0 = true;
                if (bg6Var != null) {
                    bg6Var.O(this.o0, true);
                }
                parentActivity.requestPermissions(new String[]{"android.permission.ACCESS_MEDIA_LOCATION"}, 211);
            }
        }
    }

    public final void r0() {
        SurfaceView surfaceView;
        xm5 xm5Var;
        SurfaceView surfaceView2;
        if (this.P != null && this.W != null && !this.R) {
            TextureView textureView = this.Q;
            if ((textureView == null || !textureView.isAttachedToWindow()) && (((surfaceView = this.P.d) == null || !surfaceView.isAttachedToWindow()) && this.P != null && (xm5Var = this.W) != null)) {
                rt rtVar = (rt) ((dn2) xm5Var).b;
                TextureView textureView2 = (TextureView) pn6.b(rtVar, TextureView.class);
                this.Q = textureView2;
                if (textureView2 == null) {
                    surfaceView2 = (SurfaceView) pn6.b(rtVar, SurfaceView.class);
                } else {
                    surfaceView2 = null;
                }
                pn6 pn6Var = this.P;
                if (pn6Var.d != surfaceView2) {
                    pn6Var.d = surfaceView2;
                    pn6Var.c();
                }
                TextureView textureView3 = this.Q;
                if (textureView3 != null && textureView3 != null) {
                    TextureView.SurfaceTextureListener surfaceTextureListener = textureView3.getSurfaceTextureListener();
                    if (!(surfaceTextureListener instanceof o52)) {
                        this.Q.setSurfaceTextureListener(new o52(this, surfaceTextureListener));
                    }
                }
                if (this.Q == null && surfaceView2 == null && this.V != null) {
                    this.R = true;
                    this.d.e.g();
                }
                y0();
            }
            TextureView textureView4 = this.Q;
            if (textureView4 == null) {
                this.P.c();
            } else if (textureView4 != null) {
                TextureView.SurfaceTextureListener surfaceTextureListener2 = textureView4.getSurfaceTextureListener();
                if (!(surfaceTextureListener2 instanceof o52)) {
                    this.Q.setSurfaceTextureListener(new o52(this, surfaceTextureListener2));
                }
            }
        }
    }

    public final void s0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p52.s0():void");
    }

    public void setDelegate(n52 n52Var) {
        this.F0 = n52Var;
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
        w0();
    }

    public final void t0() {
        p52 p52Var;
        j22 j22Var = this.d;
        if (j22Var.P0) {
            if (j22Var.z4 != null) {
                gl.d3(new e52(this, (byte) 2));
                return;
            } else if (!this.o0) {
                File file = j22Var.y4;
                boolean z = j22Var.x4;
                if (file != null) {
                    if (z) {
                        try {
                            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                            mediaMetadataRetriever.setDataSource(file.getAbsolutePath());
                            String extractMetadata = mediaMetadataRetriever.extractMetadata(23);
                            if (extractMetadata != null) {
                                Matcher matcher = Pattern.compile("([+\\-][0-9.]+)([+\\-][0-9.]+)").matcher(extractMetadata);
                                if (matcher.find() && matcher.groupCount() == 2) {
                                    gl.d3(new zoa(this, Double.parseDouble(matcher.group(1)), Double.parseDouble(matcher.group(2)), (byte) 2));
                                    return;
                                }
                            }
                        } catch (NumberFormatException | Exception unused) {
                        }
                    } else {
                        p52Var = this;
                        float[] fArr = new float[2];
                        if (new ExifInterface(file.getAbsolutePath()).getLatLong(fArr)) {
                            gl.d3(new sy1(p52Var, fArr, (byte) 18));
                            return;
                        }
                        Location lastLocation = p52Var.getLastLocation();
                        p52Var.z0 = lastLocation;
                        p52Var.u0(lastLocation);
                        return;
                    }
                }
                p52Var = this;
                Location lastLocation2 = p52Var.getLastLocation();
                p52Var.z0 = lastLocation2;
                p52Var.u0(lastLocation2);
                return;
            } else {
                gl.d3(new e52(this, (byte) 8));
                return;
            }
        }
        Location lastLocation3 = getLastLocation();
        this.z0 = lastLocation3;
        u0(lastLocation3);
    }

    public final void u0(Location location) {
        if (location != null) {
            Location location2 = new Location(location);
            this.z0 = location2;
            m35 m35Var = this.V;
            bg6 bg6Var = this.f0;
            if (m35Var != null) {
                an5 an5Var = new an5(location.getLatitude(), location.getLongitude());
                if (bg6Var != null) {
                    bg6Var.M(this.z0);
                }
                if (!this.D0) {
                    this.A0 = new Location(location);
                    if (this.E0) {
                        c0(((r9f) a.j()).newCameraUpdateLatLng(an5Var));
                        return;
                    }
                    this.E0 = true;
                    this.V.h(((r9f) a.j()).newCameraUpdateLatLngZoom(an5Var, this.V.e() - 4.0f));
                    return;
                }
                return;
            }
            bg6Var.M(location2);
        }
    }

    @Override
    public final void updateColors() {
        try {
            e0();
        } catch (Exception e) {
            zd4.g(e, true);
        }
        sqa sqaVar = this.N;
        if (sqaVar != null) {
            try {
                if (sqaVar.getSearchField() != null) {
                    sqaVar.getSearchField().setCursorColor(etb.v0(etb.j5, this.c));
                }
            } catch (Exception e2) {
                zd4.g(e2, true);
            }
        }
    }

    public final void v0(double d, double d2) {
        sm5 newCameraUpdateLatLngZoom;
        if (this.V != null) {
            int i = (d > 0.0d ? 1 : (d == 0.0d ? 0 : -1));
            if (i != 0 && d2 != 0.0d) {
                Location location = new Location("");
                this.A0 = location;
                location.reset();
                this.A0.setLatitude(d);
                this.A0.setLongitude(d2);
            } else {
                Location location2 = new Location("");
                this.z0 = location2;
                location2.reset();
                this.z0.setLatitude(d);
                this.z0.setLongitude(d2);
            }
            an5 an5Var = new an5(d, d2);
            if (i != 0 && d2 != 0.0d) {
                newCameraUpdateLatLngZoom = ((r9f) a.j()).newCameraUpdateLatLngZoom(an5Var, this.V.e() - 4.0f);
            } else {
                newCameraUpdateLatLngZoom = ((r9f) a.j()).newCameraUpdateLatLngZoom(an5Var, this.V.f());
            }
            this.a0 = newCameraUpdateLatLngZoom;
            this.V.h(newCameraUpdateLatLngZoom);
            bg6 bg6Var = this.f0;
            if (i != 0 && d2 != 0.0d) {
                bg6Var.L(this.A0);
            } else {
                bg6Var.M(this.z0);
            }
            bg6Var.H();
            this.g0.A0(0, 1, null);
            this.C0 = true;
            if (i != 0 && d2 != 0.0d) {
                this.D0 = true;
            }
        }
    }

    @Override
    public final void w() {
        or7.e().n(this, or7.y4);
        or7.e().n(this, or7.z4);
        this.O = true;
        yc ycVar = this.e0;
        if (ycVar != null) {
            ycVar.invalidate();
        }
        pn6 pn6Var = this.P;
        if (pn6Var != null) {
            pn6Var.i = true;
            pn6Var.g = false;
            pn6Var.f();
            pn6Var.d = null;
            pn6Var.e = null;
            pn6Var.f = null;
            this.P = null;
        }
        TextureView textureView = this.Q;
        if (textureView != null && (textureView.getSurfaceTextureListener() instanceof o52)) {
            TextureView textureView2 = this.Q;
            textureView2.setSurfaceTextureListener(((o52) textureView2.getSurfaceTextureListener()).a);
        }
        this.Q = null;
        this.S = false;
        try {
            m35 m35Var = this.V;
            if (m35Var != null) {
                m35Var.k(false);
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
        xm5 xm5Var = this.W;
        j22 j22Var = this.d;
        if (xm5Var != null) {
            ((rt) ((dn2) xm5Var).b).setTranslationY((-j22Var.b.getHeight()) * 3);
        }
        try {
            xm5 xm5Var2 = this.W;
            if (xm5Var2 != null) {
                ((dn2) xm5Var2).A();
            }
        } catch (Exception unused) {
        }
        try {
            xm5 xm5Var3 = this.W;
            if (xm5Var3 != null) {
                ((dn2) xm5Var3).z();
                this.W = null;
            }
        } catch (Exception unused2) {
        }
        bg6 bg6Var = this.f0;
        if (bg6Var != null) {
            bg6Var.F();
        }
        m52 m52Var = this.i0;
        if (m52Var != null) {
            m52Var.F();
        }
        j22Var.h2.x(true);
        j22Var.h2.F().removeView(this.N);
    }

    public final void w0() {
        yc ycVar;
        if (this.W != null && (ycVar = this.e0) != null) {
            eu euVar = this.g0;
            zc9 L = euVar.L(0);
            if (L != null) {
                L.a.getTop();
            } else {
                ycVar.getMeasuredHeight();
            }
            int i = this.J0;
            if (i < 0) {
                int M = gl.M(66.0f);
                byte b = this.G0;
                if (b != 1 && b != 7 && b != 8) {
                    i = M;
                } else {
                    i = gl.M(66.0f) + M;
                }
            }
            int measuredHeight = (euVar.getMeasuredHeight() - getBottomInset()) - i;
            this.K0 = measuredHeight;
            if (L != null) {
                int bottom = measuredHeight - L.a.getBottom();
                int childCount = euVar.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = euVar.getChildAt(i2);
                    if (RecyclerView.S(childAt) > 0) {
                        childAt.setTranslationY(bottom);
                    }
                }
            }
            s0();
        }
    }

    @Override
    public final boolean x() {
        w();
        return false;
    }

    public final void x0() {
        boolean z = this.u0;
        LinearLayout linearLayout = this.L;
        if (z) {
            boolean z2 = this.w0;
            ub9 ub9Var = this.h0;
            if (z2) {
                ub9Var.setEmptyView(null);
                linearLayout.setVisibility(8);
                return;
            }
            ub9Var.setEmptyView(linearLayout);
            return;
        }
        linearLayout.setVisibility(8);
    }

    public final void y0() {
        xm5 xm5Var;
        boolean z;
        yc ycVar;
        pn6 pn6Var = this.P;
        if (pn6Var != null && (xm5Var = this.W) != null) {
            rt rtVar = (rt) ((dn2) xm5Var).b;
            if (this.Q == null && !this.R && this.S && this.y0 && !this.O && (ycVar = this.e0) != null && j15.f().a && ycVar.getVisibility() == 0 && rtVar.getParent() != null && rtVar.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (pn6Var.g != z) {
                pn6Var.g = z;
                if (z) {
                    pn6Var.c();
                } else {
                    pn6Var.f();
                }
            }
        }
    }

    public final void z0() {
        if (this.W != null && this.e0 != null && getMeasuredHeight() != 0) {
            eu euVar = this.g0;
            zc9 L = euVar.L(0);
            if (L != null) {
                View view = L.a;
                int bottom = view.getBottom();
                bg6 bg6Var = this.f0;
                int b = bg6Var.b();
                int i = 1;
                while (true) {
                    if (i < b) {
                        if (bg6Var.d(i) != 11) {
                            zc9 L2 = euVar.L(i);
                            if (L2 == null) {
                                break;
                            }
                            bottom = Math.max(bottom, L2.a.getBottom());
                        }
                        i++;
                    } else {
                        this.J0 = bottom - view.getBottom();
                        break;
                    }
                }
            }
            int i2 = this.J0;
            if (i2 < 0) {
                int M = gl.M(66.0f);
                byte b2 = this.G0;
                if (b2 != 1 && b2 != 7 && b2 != 8) {
                    i2 = M;
                } else {
                    i2 = gl.M(66.0f) + M;
                }
            }
            int measuredHeight = (euVar.getMeasuredHeight() - getDefaultBottomInset()) - i2;
            int measuredHeight2 = getMeasuredHeight() + getMapExtraTop();
            int max = Math.max(gl.M(120.0f), measuredHeight - euVar.getPaddingTop());
            if (measuredHeight2 != this.I0 || max != this.H0) {
                this.I0 = measuredHeight2;
                this.H0 = max;
                gl.d3(new e52(this, (byte) 3));
            }
        }
    }
}
