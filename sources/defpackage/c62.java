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
public final class c62 extends i22 implements h0c, tw7 {
    public Location A0;
    public int B0;
    public boolean C0;
    public boolean D0;
    public boolean E0;
    public a62 F0;
    public final byte G0;
    public int H0;
    public int I0;
    public final ImageView J;
    public int J0;
    public final t7 K;
    public int K0;
    public final LinearLayout L;
    public float L0;
    public final TextView M;
    public final int[] M0;
    public final kxa N;
    public int N0;
    public boolean O;
    public int O0;
    public as6 P;
    public int P0;
    public TextureView Q;
    public boolean Q0;
    public boolean R;
    public float R0;
    public boolean S;
    public final nd S0;
    public final Paint T;
    public int T0;
    public final RectF U;
    public boolean U0;
    public d75 V;
    public Object V0;
    public uq5 W;
    public int W0;
    public SurfaceView X0;
    public int Y0;
    public int Z0;
    public pq5 a0;
    public int a1;
    public float b0;
    public boolean c0;
    public final View d0;
    public final kd e0;
    public final dk6 f0;
    public final cv g0;
    public final bi9 h0;
    public final z52 i0;
    public final ImageView j0;
    public final x32 k0;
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

    public c62(u22 u22Var, Context context, final k0c k0cVar, boolean z) {
        super(u22Var, k0cVar, context);
        final zv1 zv1Var;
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
        int M = bm.M(120.0f);
        this.H0 = M;
        this.I0 = M;
        this.J0 = -1;
        this.K0 = Integer.MAX_VALUE;
        this.L0 = 1.0f;
        this.M0 = new int[2];
        this.O0 = Integer.MAX_VALUE;
        this.R0 = -1.0f;
        this.S0 = new nd(this, (byte) 4);
        this.Z0 = -1;
        this.a1 = -1;
        bm.b0();
        u22 u22Var2 = this.d;
        e eVar = u22Var2.k1;
        if (eVar instanceof zv1) {
            zv1Var = (zv1) eVar;
        } else {
            zv1Var = null;
        }
        long j0 = u22Var2.j0();
        this.q0 = j0;
        if (this.d.P0) {
            this.G0 = (byte) 7;
            i = 7;
        } else if (z && zv1Var != null && zv1Var.h == null && !zv1Var.U7() && !moc.D(zv1Var.i())) {
            this.G0 = (byte) 1;
            i = 1;
        } else {
            this.G0 = (byte) 0;
            i = 0;
        }
        xw7.e().b(this, xw7.D4);
        xw7.e().b(this, xw7.E4);
        this.v0 = false;
        this.u0 = false;
        this.w0 = false;
        dk6 dk6Var = this.f0;
        if (dk6Var != null) {
            dk6Var.F();
        }
        z52 z52Var = this.i0;
        if (z52Var != null) {
            z52Var.F();
        }
        if (getParentActivity() != null && getParentActivity().checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.o0 = z2;
        kxa a = this.d.h2.D().a(0, 2131232516);
        a.N();
        a.E0 = new y20(this, (byte) 3);
        this.N = a;
        a.setVisibility(8);
        a.setSearchFieldHint(wi6.M0(2131745426, null));
        a.setContentDescription(wi6.M0(2131745426, null));
        EditTextBoldCursor searchField = a.getSearchField();
        int i2 = p0c.d5;
        r1c.X(searchField, i2, k0cVar);
        r1c.v(searchField, i2, k0cVar);
        r1c.D(searchField, p0c.Ge, k0cVar);
        new FrameLayout.LayoutParams(-1, bm.M(21.0f)).gravity = 83;
        kd kdVar = new kd((byte) 10, context, this);
        this.e0 = kdVar;
        kdVar.setWillNotDraw(false);
        View view = new View(context);
        this.d0 = view;
        view.setBackgroundDrawable(new jc1(p0c.B0().o()));
        t7 t7Var = new t7(context, null, 0, p0c.u0(p0c.dj, this.c), false, k0cVar);
        this.K = t7Var;
        t7Var.setClickable(true);
        t7Var.setSubMenuOpenSide(2);
        t7Var.setAdditionalXOffset(bm.M(10.0f));
        t7Var.setAdditionalYOffset(-bm.M(10.0f));
        t7Var.d(2, 2131232227, null, wi6.M0(2131748359, null), true, false, k0cVar);
        t7Var.d(3, 2131232363, null, wi6.M0(2131745538, null), true, false, k0cVar);
        t7Var.d(4, 2131232198, null, wi6.M0(2131748947, null), true, false, k0cVar);
        t7Var.setContentDescription(wi6.M0(2131754834, null));
        int M2 = bm.M(40.0f);
        int i3 = p0c.fj;
        int u0 = p0c.u0(i3, this.c);
        int i4 = p0c.gj;
        tx9 g0 = p0c.g0(M2, u0, p0c.u0(i4, this.c));
        cdf.a(t7Var);
        t7Var.setTranslationZ(bm.M(2.0f));
        sj sjVar = svc.a;
        t7Var.setOutlineProvider(sjVar);
        n1c M3 = r1c.M(i3);
        n1c M4 = r1c.M(i4);
        t7Var.setBackground(g0);
        r1c.j(t7Var, g0, M3, M4, k0cVar);
        t7Var.setIcon(2131232228);
        kdVar.addView(t7Var, o6f.d(40, 40.0f, 53, 0.0f, 12.0f, 12.0f, 0.0f));
        t7Var.setOnClickListener(new u81(this, (byte) 12));
        t7Var.setDelegate(new r52(this));
        ImageView imageView = new ImageView(context);
        this.J = imageView;
        tx9 g02 = p0c.g0(bm.M(40.0f), p0c.u0(i3, this.c), p0c.u0(i4, this.c));
        cdf.a(imageView);
        imageView.setTranslationZ(bm.M(2.0f));
        imageView.setOutlineProvider(sjVar);
        n1c M5 = r1c.M(i3);
        n1c M6 = r1c.M(i4);
        imageView.setBackground(g02);
        r1c.j(imageView, g02, M5, M6, k0cVar);
        imageView.setImageResource(2131232119);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i5 = p0c.ej;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        r1c.s(imageView, i5, k0cVar, mode);
        imageView.setTag(Integer.valueOf(i5));
        imageView.setContentDescription(wi6.M0(2131754826, null));
        kdVar.addView(imageView, o6f.d(40, 40.0f, 85, 0.0f, 0.0f, 12.0f, 12.0f));
        imageView.setOnClickListener(new cd1(this, k0cVar, (byte) 11));
        LinearLayout linearLayout = new LinearLayout(context);
        this.L = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(0, bm.M(160.0f), 0, 0);
        linearLayout.setVisibility(8);
        addView(linearLayout, o6f.c(-1.0f, -1));
        linearLayout.setOnTouchListener(new s52((byte) 0));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(2131231649);
        r1c.s(imageView2, p0c.Q5, k0cVar, mode);
        linearLayout.addView(imageView2, o6f.o(-2, -2));
        TextView textView = new TextView(context);
        int i6 = p0c.R5;
        r1c.X(textView, i6, k0cVar);
        textView.setGravity(17);
        textView.setTypeface(bm.o());
        xu2.p(17.0f, 1, 2131747776, textView, null);
        TextView j = nu9.j(linearLayout, textView, o6f.t(-2, -2, 17, 0, 11, 0, 0), context);
        this.M = j;
        r1c.X(j, i6, k0cVar);
        j.setGravity(17);
        j.setTextSize(1, 15.0f);
        j.setPadding(bm.M(40.0f), 0, bm.M(40.0f), 0);
        linearLayout.addView(j, o6f.t(-2, -2, 17, 0, 6, 0, 0));
        cv cvVar = new cv(this, context, k0cVar, (byte) 9);
        this.g0 = cvVar;
        setBlur3Capture(cvVar);
        this.n = true;
        cvVar.setClipToPadding(false);
        dk6 dk6Var2 = new dk6(context, i, j0, true, k0cVar, this.d.P0, false, false);
        this.f0 = dk6Var2;
        cvVar.setAdapter(dk6Var2);
        u22 u22Var3 = this.d;
        if (u22Var3 != null && (u22Var3.I0 || u22Var3.Q0)) {
            z3 = true;
        } else {
            z3 = false;
        }
        dk6Var2.X = z3;
        cvVar.setItemAnimator(null);
        dk6Var2.O(this.o0, this.n0);
        cvVar.setVerticalScrollBarEnabled(false);
        cvVar.z1();
        x32 x32Var = new x32(this, cvVar);
        this.k0 = x32Var;
        cvVar.setLayoutManager(x32Var);
        addView(cvVar, o6f.e(-1, -1, 51));
        cvVar.setOnScrollListener(new y52(this, (byte) 0));
        cvVar.setOnItemClickListener(new ph9(this) {
            public final c62 b;

            {
                this.b = this;
            }

            @Override
            public final void e(int i7, View view2) {
                byte b = r4;
                k0c k0cVar2 = k0cVar;
                zv1 zv1Var2 = zv1Var;
                c62 c62Var = this.b;
                switch (b) {
                    case 0:
                        c62Var.n0(zv1Var2, k0cVar2, i7);
                        return;
                    default:
                        c62Var.j0(zv1Var2, k0cVar2, i7);
                        return;
                }
            }
        });
        dk6Var2.P(this.H0);
        addView(kdVar, indexOfChild(cvVar), o6f.e(-1, -1, 51));
        uq5 onCreateMapView = ((lif) a.j()).onCreateMapView(context);
        this.W = onCreateMapView;
        ko2 ko2Var = (ko2) onCreateMapView;
        ko2Var.c = new r52(this);
        ko2Var.d = new n11(this, k0cVar, (byte) 24);
        new Thread(new u52(this, onCreateMapView, (byte) 0)).start();
        ImageView imageView3 = new ImageView(context);
        this.j0 = imageView3;
        imageView3.setImageResource(2131231656);
        kdVar.addView(imageView3, o6f.e(28, 48, 49));
        bi9 bi9Var = new bi9(context, k0cVar);
        this.h0 = bi9Var;
        bi9Var.setSections(true);
        bi9Var.setClipToPadding(false);
        bi9Var.setVisibility(8);
        bi9Var.setLayoutManager(new cc6(1, false));
        z52 z52Var2 = new z52(this, context, k0cVar, this.d.P0);
        this.i0 = z52Var2;
        z52Var2.n = new r52(this);
        bi9Var.setItemAnimator(null);
        addView(bi9Var, o6f.e(-1, -1, 51));
        a(bi9Var);
        if (this.d.H4 != null) {
            this.P = new as6(new q52(this, (byte) 9));
        }
        bi9Var.setOnScrollListener(new y52(this, (byte) 1));
        bi9Var.setOnItemClickListener(new ph9(this) {
            public final c62 b;

            {
                this.b = this;
            }

            @Override
            public final void e(int i7, View view2) {
                byte b = r4;
                k0c k0cVar2 = k0cVar;
                zv1 zv1Var2 = zv1Var;
                c62 c62Var = this.b;
                switch (b) {
                    case 0:
                        c62Var.n0(zv1Var2, k0cVar2, i7);
                        return;
                    default:
                        c62Var.j0(zv1Var2, k0cVar2, i7);
                        return;
                }
            }
        });
        y0();
    }

    private int getBottomInset() {
        g0();
        return bm.Y1(0.0f, getDefaultBottomInset(), getMinBottomInset());
    }

    private int getBottomRoom() {
        return this.f - this.h;
    }

    private int getDefaultBottomInset() {
        if (g0()) {
            return bm.M(8.0f) + getBottomRoom();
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

    private qk6 getLocationController() {
        return this.d.k1.getLocationController();
    }

    private int getMapContentHeight() {
        return bm.M(10.0f) + this.I0 + this.Y0;
    }

    private int getMapExtraTop() {
        return bm.M(8.0f) + this.d.T.c;
    }

    private xq5 getMapTarget() {
        Location location;
        if (this.D0 && (location = this.A0) != null) {
            return new xq5(location.getLatitude(), this.A0.getLongitude());
        }
        Location location2 = this.z0;
        if (location2 != null) {
            return new xq5(location2.getLatitude(), this.z0.getLongitude());
        }
        return null;
    }

    private pk7 getMessagesController() {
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
        u22 u22Var = this.d;
        if (u22Var != null && (eVar = u22Var.k1) != null) {
            return eVar.getParentActivity();
        }
        return null;
    }

    private znc getUserConfig() {
        return this.d.k1.getUserConfig();
    }

    public final void A0() {
        if (this.W != null && this.e0 != null && getMeasuredHeight() != 0) {
            cv cvVar = this.g0;
            cj9 N = cvVar.N(0);
            if (N != null) {
                View view = N.a;
                int bottom = view.getBottom();
                dk6 dk6Var = this.f0;
                int b = dk6Var.b();
                int i = 1;
                while (true) {
                    if (i < b) {
                        if (dk6Var.d(i) != 11) {
                            cj9 N2 = cvVar.N(i);
                            if (N2 == null) {
                                break;
                            }
                            bottom = Math.max(bottom, N2.a.getBottom());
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
                int M = bm.M(66.0f);
                byte b2 = this.G0;
                if (b2 != 1 && b2 != 7 && b2 != 8) {
                    i2 = M;
                } else {
                    i2 = bm.M(66.0f) + M;
                }
            }
            int measuredHeight = (cvVar.getMeasuredHeight() - getDefaultBottomInset()) - i2;
            int measuredHeight2 = getMeasuredHeight() + getMapExtraTop();
            int max = Math.max(bm.M(120.0f), measuredHeight - cvVar.getPaddingTop());
            if (measuredHeight2 != this.I0 || max != this.H0) {
                this.I0 = measuredHeight2;
                this.H0 = max;
                bm.g3(new q52(this, (byte) 3));
            }
        }
    }

    @Override
    public final void B(boolean z) {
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
    public final void C() {
        this.S = false;
        z0();
    }

    @Override
    public final void H() {
        boolean z;
        u22 u22Var = this.d;
        if (u22Var != null && !u22Var.G) {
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
    public final void M() {
        uq5 uq5Var = this.W;
        if (uq5Var != null && this.x0) {
            try {
                ((ko2) uq5Var).y();
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
        this.y0 = false;
        z0();
    }

    @Override
    public final void N(int i, int i2) {
        int i3;
        int i4;
        u22 u22Var = this.d;
        if (!u22Var.h2.N && u22Var.y2.J() <= bm.M(20.0f)) {
            if (u22Var.l()) {
                i4 = (int) (i2 / 3.5f);
            } else {
                i4 = (i2 / 5) << 1;
            }
            i3 = i4 - bm.M(52.0f);
            if (i3 < 0) {
                i3 = 0;
            }
            u22Var.J = true;
        } else {
            u22Var.J = false;
            i3 = 0;
        }
        this.g0.y1(0, i3, 0, getMinBottomInset());
        this.h0.y1(0, 0, 0, this.f);
    }

    @Override
    public final void O() {
        uq5 uq5Var = this.W;
        if (uq5Var != null && this.x0) {
            try {
                ((ko2) uq5Var).z();
            } catch (Throwable th) {
                zf4.g(th, true);
            }
        }
        this.y0 = true;
        z0();
    }

    @Override
    public final void R(iz izVar) {
        this.L0 = izVar.v;
        t0();
    }

    @Override
    public final void T(i22 i22Var) {
        long j;
        setHeaderTitle(wi6.M0(2131745040, null));
        if (((k9a) ((ko2) this.W).b).getParent() == null) {
            FrameLayout.LayoutParams e = o6f.e(-1, bm.M(10.0f) + this.H0, 51);
            kd kdVar = this.e0;
            kdVar.addView((k9a) ((ko2) this.W).b, 0, e);
            kdVar.addView(this.d0, 1, o6f.c(-1.0f, -1));
        }
        this.S = true;
        uq5 uq5Var = this.W;
        if (uq5Var != null && this.x0) {
            try {
                ((ko2) uq5Var).z();
            } catch (Throwable th) {
                zf4.g(th, true);
            }
        }
        this.y0 = true;
        s0();
        z0();
        d75 d75Var = this.V;
        if (d75Var != null) {
            try {
                d75Var.k(true);
            } catch (Exception e2) {
                zf4.g(e2, true);
            }
        }
        f0();
        boolean I = this.d.d3.I();
        q52 q52Var = new q52(this, (byte) 1);
        if (I) {
            j = 200;
        } else {
            j = 0;
        }
        bm.h3(q52Var, j);
        this.k0.g1(0, 0);
        x0();
    }

    @Override
    public final void V() {
        this.g0.E0(0);
    }

    @Override
    public final boolean Z() {
        return false;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.u6));
        hashSet.add(Integer.valueOf(p0c.A6));
        hashSet.add(Integer.valueOf(p0c.h5));
        hashSet.add(Integer.valueOf(p0c.U6));
        hashSet.add(Integer.valueOf(p0c.V6));
        hashSet.add(Integer.valueOf(p0c.xi));
        hashSet.add(Integer.valueOf(p0c.Bi));
        hashSet.add(Integer.valueOf(p0c.Xi));
        hashSet.add(Integer.valueOf(p0c.aj));
        hashSet.add(Integer.valueOf(p0c.O7));
        hashSet.add(Integer.valueOf(p0c.N7));
        hashSet.add(Integer.valueOf(p0c.M7));
        hashSet.add(Integer.valueOf(p0c.L7));
        hashSet.add(Integer.valueOf(p0c.K7));
        hashSet.add(Integer.valueOf(p0c.J7));
        hashSet.add(Integer.valueOf(p0c.I7));
        hashSet.add(Integer.valueOf(p0c.D7));
        hashSet.add(Integer.valueOf(p0c.X6));
        hashSet.add(Integer.valueOf(p0c.c6));
    }

    @Override
    public final void b0(ir irVar) {
        boolean z;
        irVar.a(this.P0);
        irVar.d(this.O);
        irVar.d(this.R);
        TextureView textureView = this.Q;
        if (textureView != null && textureView.isAttachedToWindow()) {
            z = true;
        } else {
            z = false;
        }
        irVar.d(z);
    }

    public final void c0(pq5 pq5Var) {
        Object obj = new Object();
        this.V0 = obj;
        this.U0 = true;
        d75 d75Var = this.V;
        a57 a57Var = new a57(this, obj, (byte) 13);
        xq4 xq4Var = d75Var.a;
        dl0 dl0Var = ((a75) pq5Var).a;
        pr4 pr4Var = new pr4(a57Var, (byte) 5);
        xq4Var.getClass();
        try {
            saf.i(dl0Var, "CameraUpdate must not be null.");
            epe epeVar = (epe) xq4Var.b;
            xr5 xr5Var = dl0Var.a;
            wnd wndVar = new wnd(pr4Var);
            Parcel R = epeVar.R();
            xzd.c(R, xr5Var);
            xzd.c(R, wndVar);
            epeVar.V(R, 6);
        } catch (RemoteException e) {
            hed.f(e);
        }
    }

    public final void d0() {
        kd kdVar;
        if (this.W != null && (kdVar = this.e0) != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) kdVar.getLayoutParams();
            if (layoutParams != null) {
                int i = layoutParams.height;
                int i2 = this.I0;
                if (i != i2) {
                    layoutParams.height = i2;
                    kdVar.setLayoutParams(layoutParams);
                }
            }
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ((k9a) ((ko2) this.W).b).getLayoutParams();
            if (layoutParams2 != null && layoutParams2.height != getMapContentHeight() - this.W0) {
                layoutParams2.height = getMapContentHeight() - this.W0;
                ((k9a) ((ko2) this.W).b).setLayoutParams(layoutParams2);
            }
            this.f0.P(this.H0);
            cv cvVar = this.g0;
            cj9 N = cvVar.N(0);
            if (N != null) {
                View view = N.a;
                if (view.getLayoutParams() != null && view.getLayoutParams().height != this.H0) {
                    view.getLayoutParams().height = this.H0;
                    view.requestLayout();
                }
            }
            x32 x32Var = this.k0;
            x32Var.M = 0;
            x32Var.o1();
            cvVar.requestLayout();
            x0();
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = xw7.D4;
        dk6 dk6Var = this.f0;
        int i4 = 0;
        if (i == i3) {
            this.o0 = false;
            this.n0 = false;
            u0();
            if (dk6Var != null) {
                dk6Var.O(this.o0, this.n0);
            }
            d75 d75Var = this.V;
            if (d75Var != null) {
                try {
                    d75Var.k(true);
                } catch (Exception e) {
                    zf4.g(e, true);
                }
            }
        } else if (i == xw7.E4) {
            this.o0 = true;
            this.n0 = false;
            if (dk6Var != null) {
                dk6Var.O(true, false);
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
        t7 t7Var = this.K;
        if (t7Var != null) {
            t7Var.setIconColor(p0c.u0(p0c.dj, this.c));
            this.K.I(p0c.u0(p0c.A8, this.c));
            this.K.O(p0c.u0(p0c.z8, this.c), true);
            this.K.O(p0c.u0(p0c.y8, this.c), false);
        }
        if (this.V != null) {
            if (p0c.I.o() || bm.B(p0c.u0(p0c.X5, this.c)) < 0.721f) {
                z = true;
            } else {
                z = false;
            }
            boolean z2 = this.l0;
            if (z) {
                if (!z2) {
                    this.l0 = true;
                    this.V.i(((lif) a.j()).loadRawResourceStyle(a.b, 2131624088));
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
        k9a k9aVar;
        h(canvas, rectF, this.L, false);
        kd kdVar = this.e0;
        if (kdVar != null && kdVar.getVisibility() == 0 && kdVar.getAlpha() > 0.0f) {
            float x = kdVar.getX();
            float y = kdVar.getY();
            float measuredWidth = x + kdVar.getMeasuredWidth();
            float measuredHeight = (kdVar.getMeasuredHeight() + y) - this.P0;
            if (measuredHeight > y && rectF.intersects(x, y, measuredWidth, measuredHeight)) {
                canvas.save();
                canvas.clipRect(x, y, measuredWidth, measuredHeight);
                int u0 = p0c.u0(p0c.b5, this.c);
                Paint paint = this.T;
                paint.setColor(u0);
                canvas2 = canvas;
                canvas2.drawRect(x, y, measuredWidth, measuredHeight, paint);
                if (!this.O) {
                    uq5 uq5Var = this.W;
                    if (uq5Var != null) {
                        k9aVar = (k9a) ((ko2) uq5Var).b;
                    } else {
                        k9aVar = null;
                    }
                    if (k9aVar != null && k9aVar.getParent() == kdVar && k9aVar.getVisibility() == 0 && k9aVar.getAlpha() > 0.0f) {
                        TextureView textureView = this.Q;
                        if ((textureView != null && textureView.isAttachedToWindow()) || this.R) {
                            h(canvas2, rectF, k9aVar, false);
                        } else if (this.P != null) {
                            float x2 = k9aVar.getX() + x;
                            float y2 = k9aVar.getY() + y;
                            float x3 = k9aVar.getX() + x + k9aVar.getWidth();
                            float y3 = k9aVar.getY() + y + k9aVar.getHeight();
                            RectF rectF2 = this.U;
                            rectF2.set(x2, y2, x3, y3);
                            this.P.a(canvas2, rectF2, k9aVar.getAlpha());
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
            cv cvVar = this.g0;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) cvVar.getLayoutParams();
            layoutParams.topMargin = N0;
            cvVar.setLayoutParams(layoutParams);
            kd kdVar = this.e0;
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) kdVar.getLayoutParams();
            layoutParams2.topMargin = 0;
            layoutParams2.height = this.I0;
            kdVar.setLayoutParams(layoutParams2);
            bi9 bi9Var = this.h0;
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) bi9Var.getLayoutParams();
            layoutParams3.topMargin = N0;
            bi9Var.setLayoutParams(layoutParams3);
            int i = this.H0;
            dk6 dk6Var = this.f0;
            dk6Var.P(i);
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) ((k9a) ((ko2) this.W).b).getLayoutParams();
            if (layoutParams4 != null) {
                layoutParams4.height = bm.M(10.0f) + this.I0;
                ((k9a) ((ko2) this.W).b).setLayoutParams(layoutParams4);
            }
            dk6Var.f();
            x0();
        }
    }

    public final boolean g0() {
        o12 o12Var = this.d.B2;
        if (o12Var != null && o12Var.getVisibility() != 8) {
            return true;
        }
        return false;
    }

    @Override
    public int getButtonsHideOffset() {
        return bm.M(56.0f);
    }

    @Override
    public int getCurrentItemTop() {
        cv cvVar = this.g0;
        if (cvVar.getChildCount() <= 0) {
            return Integer.MAX_VALUE;
        }
        int i = 0;
        lh9 lh9Var = (lh9) cvVar.N(0);
        if (lh9Var != null) {
            i = Math.max((int) lh9Var.a.getY(), 0);
        }
        return bm.M(56.0f) + i;
    }

    @Override
    public int getFirstOffset() {
        return bm.M(56.0f) + getListTopPadding();
    }

    @Override
    public int getListTopPadding() {
        return this.g0.getPaddingTop();
    }

    @Override
    public int getSheetTopMoveDelta() {
        return bm.M(11.0f);
    }

    @Override
    public ArrayList<t1c> getThemeDescriptions() {
        EditTextBoldCursor editTextBoldCursor;
        ArrayList<t1c> arrayList = new ArrayList<>();
        b20 b20Var = new b20(this, (byte) 3);
        arrayList.add(new t1c(this.e0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.b5));
        int i = p0c.u5;
        cv cvVar = this.g0;
        arrayList.add(new t1c(cvVar, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i));
        kxa kxaVar = this.N;
        if (kxaVar != null) {
            editTextBoldCursor = kxaVar.getSearchField();
        } else {
            editTextBoldCursor = null;
        }
        arrayList.add(new t1c(editTextBoldCursor, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.d5));
        int i2 = p0c.fj;
        ImageView imageView = this.J;
        arrayList.add(new t1c(imageView, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i2));
        int i3 = p0c.gj;
        arrayList.add(new t1c(imageView, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i3));
        int i4 = p0c.dj;
        t7 t7Var = this.K;
        arrayList.add(new t1c(t7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, i4));
        arrayList.add(new t1c(t7Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i2));
        arrayList.add(new t1c(t7Var, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i3));
        arrayList.add(new t1c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.bj));
        arrayList.add(new t1c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.cj));
        arrayList.add(new t1c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.hj));
        arrayList.add(new t1c(cvVar, 393216, new Class[]{yfa.class}, new String[]{"imageView"}, (Drawable[]) null, (s1c) null, p0c.Wi));
        arrayList.add(new t1c(cvVar, 393216, new Class[]{yfa.class}, new String[]{"imageView"}, (Drawable[]) null, (s1c) null, p0c.Zi));
        arrayList.add(new t1c(cvVar, 393248, new Class[]{yfa.class}, new String[]{"imageView"}, (Drawable[]) null, (s1c) null, p0c.Vi));
        arrayList.add(new t1c(cvVar, 393248, new Class[]{yfa.class}, new String[]{"imageView"}, (Drawable[]) null, (s1c) null, p0c.Yi));
        arrayList.add(new t1c(cvVar, 196608, new Class[]{rk6.class}, new String[]{"frameLayout"}, (Drawable[]) null, (s1c) null, p0c.zi));
        return arrayList;
    }

    public final void h0(d75 d75Var) {
        PackageManager packageManager;
        this.V = d75Var;
        q52 q52Var = new q52(this, (byte) 4);
        xq4 xq4Var = d75Var.a;
        c45 c45Var = new c45(q52Var, (byte) 6);
        xq4Var.getClass();
        try {
            epe epeVar = (epe) xq4Var.b;
            wnd wndVar = new wnd(c45Var, (char) 0);
            Parcel R = epeVar.R();
            xzd.c(R, wndVar);
            epeVar.V(R, 42);
            if (p0c.I.o() || bm.B(p0c.u0(p0c.X5, this.c)) < 0.721f) {
                this.l0 = true;
                this.V.i(((lif) a.j()).loadRawResourceStyle(a.b, 2131624088));
            }
            if (this.V != null) {
                Location location = new Location("network");
                this.A0 = location;
                location.setLatitude(20.659322d);
                this.A0.setLongitude(-11.40625d);
                try {
                    this.V.k(true);
                } catch (Exception e) {
                    zf4.g(e, true);
                }
                this.V.g().Q0();
                this.V.g().R0();
                this.V.g().P0();
                this.V.l(new r52(this));
                d75 d75Var2 = this.V;
                q52 q52Var2 = new q52(this, (byte) 5);
                xq4 xq4Var2 = d75Var2.a;
                c45 c45Var2 = new c45(q52Var2, (byte) 4);
                xq4Var2.getClass();
                try {
                    epe epeVar2 = (epe) xq4Var2.b;
                    wnd wndVar2 = new wnd(c45Var2, (byte) 0, false);
                    Parcel R2 = epeVar2.R();
                    xzd.c(R2, wndVar2);
                    epeVar2.V(R2, 99);
                    d75 d75Var3 = this.V;
                    w52 w52Var = new w52(this, (byte) 1);
                    xq4 xq4Var3 = d75Var3.a;
                    c45 c45Var3 = new c45(w52Var, (byte) 2);
                    xq4Var3.getClass();
                    try {
                        epe epeVar3 = (epe) xq4Var3.b;
                        wnd wndVar3 = new wnd(c45Var3, (byte) 0);
                        Parcel R3 = epeVar3.R();
                        xzd.c(R3, wndVar3);
                        epeVar3.V(R3, 36);
                        this.V.m(new i32((byte) 7));
                        u0();
                        bm.h3(new q52(this, (byte) 6), 200L);
                        if (this.m0 && getParentActivity() != null) {
                            this.m0 = false;
                            Activity parentActivity = getParentActivity();
                            if (parentActivity == null || (packageManager = parentActivity.getPackageManager()) == null || packageManager.hasSystemFeature("android.hardware.location.gps")) {
                                try {
                                    if (!((LocationManager) a.b.getSystemService("location")).isProviderEnabled("gps")) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getParentActivity());
                                        int i = p0c.F5;
                                        alertDialog$Builder.l(2131624124, 72, p0c.u0(i, this.c), null);
                                        alertDialog$Builder.m(i, this.c);
                                        alertDialog$Builder.a.U = wi6.M0(2131749219, null);
                                        alertDialog$Builder.j(wi6.M0(2131751762, null), new r52(this));
                                        alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                                        alertDialog$Builder.o();
                                    }
                                } catch (Exception e2) {
                                    zf4.g(e2, true);
                                }
                            } else {
                                return;
                            }
                        }
                        x0();
                    } catch (RemoteException e3) {
                        hed.f(e3);
                    }
                } catch (RemoteException e4) {
                    hed.f(e4);
                }
            }
        } catch (RemoteException e5) {
            hed.f(e5);
        }
    }

    public final void i0(uq5 uq5Var) {
        if (this.W != null && getParentActivity() != null) {
            try {
                ((ko2) uq5Var).w();
                ((lif) a.j()).initializeMaps(a.b);
                ((ko2) this.W).p(new w52(this, (byte) 0));
                this.x0 = true;
                if (this.y0) {
                    ((ko2) this.W).z();
                }
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
    }

    @Override
    public final void j(ArrayList arrayList) {
        k9a k9aVar;
        arrayList.add(this.L);
        arrayList.add(this.e0);
        uq5 uq5Var = this.W;
        if (uq5Var != null) {
            k9aVar = (k9a) ((ko2) uq5Var).b;
        } else {
            k9aVar = null;
        }
        arrayList.add(k9aVar);
        arrayList.add(this.d0);
        arrayList.add(this.j0);
        super.j(arrayList);
        arrayList.add(this.h0);
    }

    public final void j0(zv1 zv1Var, k0c k0cVar, int i) {
        TLRPC.TL_messageMediaVenue H = this.i0.H(i);
        if (H != null) {
            byte b = this.G0;
            u22 u22Var = this.d;
            if (b != 7) {
                u22Var.h2.w(true);
                TLRPC.GeoPoint geoPoint = H.geo;
                w0(geoPoint.lat, geoPoint._long);
            } else if (this.F0 != null) {
                if (zv1Var != null && zv1Var.U7()) {
                    dk.I(getParentActivity(), zv1Var.a(), new v52(this, H, (byte) 0), k0cVar);
                    return;
                }
                this.F0.b(H, this.G0, true, 0, 0L);
                u22Var.V(true);
            }
        }
    }

    @Override
    public final boolean k() {
        return true;
    }

    public final void k0(k0c k0cVar) {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null && parentActivity.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
            dk.A(getParentActivity()).show();
        } else if (this.z0 != null && this.V != null) {
            int i = p0c.ej;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            ImageView imageView = this.J;
            r1c.s(imageView, i, k0cVar, mode);
            imageView.setTag(Integer.valueOf(i));
            this.f0.L(null);
            this.D0 = false;
            c0(((lif) a.j()).newCameraUpdateLatLng(new xq5(this.z0.getLatitude(), this.z0.getLongitude())));
        }
    }

    @Override
    public final boolean l() {
        return true;
    }

    public final void l0(zv1 zv1Var, TLRPC.TL_messageMediaGeo tL_messageMediaGeo, k0c k0cVar, Long l) {
        if (zv1Var != null && zv1Var.U7()) {
            dk.I(getParentActivity(), zv1Var.a(), new cf(this, tL_messageMediaGeo, l, (byte) 23), k0cVar);
            return;
        }
        this.F0.b(tL_messageMediaGeo, this.G0, true, 0, l.longValue());
        this.d.V(true);
    }

    public final void m0(zv1 zv1Var, TLRPC.TL_messageMediaVenue tL_messageMediaVenue, k0c k0cVar) {
        if (zv1Var != null && zv1Var.U7()) {
            dk.I(getParentActivity(), zv1Var.a(), new v52(this, tL_messageMediaVenue, (byte) 1), k0cVar);
            return;
        }
        this.F0.b(tL_messageMediaVenue, this.G0, true, 0, 0L);
        this.d.V(true);
    }

    public final void n0(zv1 zv1Var, k0c k0cVar, int i) {
        c62 c62Var;
        zv1 zv1Var2;
        k0c k0cVar2;
        TLRPC.User user;
        TLRPC.TL_messageMediaVenue tL_messageMediaVenue;
        TLRPC.TL_messageMediaVenue tL_messageMediaVenue2;
        dk6 dk6Var = this.f0;
        u22 u22Var = this.d;
        byte b = this.G0;
        if (b == 7) {
            if (i == 1 && (tL_messageMediaVenue2 = dk6Var.V) != null) {
                this.F0.b(tL_messageMediaVenue2, b, true, 0, 0L);
                u22Var.V(true);
                return;
            } else if (i == 2 && (tL_messageMediaVenue = dk6Var.W) != null) {
                this.F0.b(tL_messageMediaVenue, b, true, 0, 0L);
                u22Var.V(true);
                return;
            } else {
                c62Var = this;
                zv1Var2 = zv1Var;
                k0cVar2 = k0cVar;
            }
        } else if (i == 1) {
            if (this.F0 != null && this.A0 != null) {
                TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                tL_messageMediaGeo.geo = tL_geoPoint;
                tL_geoPoint.lat = bm.c0(this.A0.getLatitude());
                tL_messageMediaGeo.geo._long = bm.c0(this.A0.getLongitude());
                dk.X(u22Var.N2, u22Var.j0(), u22Var.e0() + 1, new pv0(this, zv1Var, tL_messageMediaGeo, k0cVar, (byte) 4));
                return;
            } else if (this.o0) {
                dk.A(getParentActivity()).show();
                return;
            } else {
                return;
            }
        } else {
            c62Var = this;
            zv1Var2 = zv1Var;
            k0cVar2 = k0cVar;
            if (i == 2 && b == 1) {
                qk6 locationController = c62Var.getLocationController();
                long j = c62Var.q0;
                if (locationController.i(j)) {
                    c62Var.getLocationController().k(j);
                    u22Var.V(true);
                    return;
                } else if (c62Var.z0 == null && c62Var.o0) {
                    dk.A(c62Var.getParentActivity()).show();
                    return;
                } else if (c62Var.F0 != null && c62Var.getParentActivity() != null && c62Var.z0 != null) {
                    if (qi3.D(j)) {
                        user = u22Var.k1.getMessagesController().Z1(Long.valueOf(j));
                    } else {
                        user = null;
                    }
                    dk.B(c62Var.getParentActivity(), false, user, new jg1(c62Var, (byte) 1), c62Var.c).show();
                    return;
                } else {
                    return;
                }
            }
        }
        Object I = dk6Var.I(i);
        if (I instanceof TLRPC.TL_messageMediaVenue) {
            dk.X(u22Var.N2, u22Var.j0(), u22Var.e0() + 1, new pv0(c62Var, zv1Var2, (TLRPC.TL_messageMediaVenue) I, k0cVar2, (byte) 5));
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

    public final void p0(Location location) {
        byte b;
        u22 u22Var = this.d;
        if (u22Var != null && u22Var.k1 != null) {
            v0(location);
            dk6 dk6Var = this.f0;
            if (dk6Var != null && (((b = this.G0) == 7 || b == 8) && !this.D0)) {
                dk6Var.L(this.A0);
            }
            getLocationController().n(location, this.p0);
            this.p0 = false;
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
        if (this.t0 && (parentActivity = getParentActivity()) != null) {
            this.t0 = false;
            int checkSelfPermission = parentActivity.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION");
            dk6 dk6Var = this.f0;
            u22 u22Var = this.d;
            if (checkSelfPermission != 0) {
                String[] strArr = (!u22Var.P0 || u22Var.y4 == null || Build.VERSION.SDK_INT < 29) ? new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"} : new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_MEDIA_LOCATION"};
                this.n0 = true;
                if (dk6Var != null) {
                    dk6Var.O(this.o0, true);
                }
                parentActivity.requestPermissions(strArr, 2);
            } else if (Build.VERSION.SDK_INT >= 29 && u22Var.P0 && u22Var.y4 != null && parentActivity.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION") != 0) {
                this.n0 = true;
                if (dk6Var != null) {
                    dk6Var.O(this.o0, true);
                }
                parentActivity.requestPermissions(new String[]{"android.permission.ACCESS_MEDIA_LOCATION"}, 211);
            }
        }
    }

    public final void s0() {
        SurfaceView surfaceView;
        uq5 uq5Var;
        SurfaceView surfaceView2;
        if (this.P != null && this.W != null && !this.R) {
            TextureView textureView = this.Q;
            if ((textureView == null || !textureView.isAttachedToWindow()) && (((surfaceView = this.P.d) == null || !surfaceView.isAttachedToWindow()) && this.P != null && (uq5Var = this.W) != null)) {
                k9a k9aVar = (k9a) ((ko2) uq5Var).b;
                TextureView textureView2 = (TextureView) as6.b(k9aVar, TextureView.class);
                this.Q = textureView2;
                if (textureView2 == null) {
                    surfaceView2 = (SurfaceView) as6.b(k9aVar, SurfaceView.class);
                } else {
                    surfaceView2 = null;
                }
                as6 as6Var = this.P;
                if (as6Var.d != surfaceView2) {
                    as6Var.d = surfaceView2;
                    as6Var.c();
                }
                TextureView textureView3 = this.Q;
                if (textureView3 != null && textureView3 != null) {
                    TextureView.SurfaceTextureListener surfaceTextureListener = textureView3.getSurfaceTextureListener();
                    if (!(surfaceTextureListener instanceof b62)) {
                        this.Q.setSurfaceTextureListener(new b62(this, surfaceTextureListener));
                    }
                }
                if (this.Q == null && surfaceView2 == null && this.V != null) {
                    this.R = true;
                    o();
                }
                z0();
            }
            TextureView textureView4 = this.Q;
            if (textureView4 == null) {
                this.P.c();
            } else if (textureView4 != null) {
                TextureView.SurfaceTextureListener surfaceTextureListener2 = textureView4.getSurfaceTextureListener();
                if (!(surfaceTextureListener2 instanceof b62)) {
                    this.Q.setSurfaceTextureListener(new b62(this, surfaceTextureListener2));
                }
            }
        }
    }

    public void setDelegate(a62 a62Var) {
        this.F0 = a62Var;
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
        x0();
    }

    public final void t0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c62.t0():void");
    }

    public final void u0() {
        c62 c62Var;
        u22 u22Var = this.d;
        if (u22Var.P0) {
            if (u22Var.z4 != null) {
                bm.g3(new q52(this, (byte) 2));
                return;
            } else if (!this.o0) {
                File file = u22Var.y4;
                boolean z = u22Var.x4;
                if (file != null) {
                    if (z) {
                        try {
                            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                            mediaMetadataRetriever.setDataSource(file.getAbsolutePath());
                            String extractMetadata = mediaMetadataRetriever.extractMetadata(23);
                            if (extractMetadata != null) {
                                Matcher matcher = Pattern.compile("([+\\-][0-9.]+)([+\\-][0-9.]+)").matcher(extractMetadata);
                                if (matcher.find() && matcher.groupCount() == 2) {
                                    bm.g3(new dva(this, Double.parseDouble(matcher.group(1)), Double.parseDouble(matcher.group(2)), (byte) 2));
                                    return;
                                }
                            }
                        } catch (NumberFormatException | Exception unused) {
                        }
                    } else {
                        c62Var = this;
                        float[] fArr = new float[2];
                        if (new ExifInterface(file.getAbsolutePath()).getLatLong(fArr)) {
                            bm.g3(new dz1(c62Var, fArr, (byte) 17));
                            return;
                        }
                        Location lastLocation = c62Var.getLastLocation();
                        c62Var.z0 = lastLocation;
                        c62Var.v0(lastLocation);
                        return;
                    }
                }
                c62Var = this;
                Location lastLocation2 = c62Var.getLastLocation();
                c62Var.z0 = lastLocation2;
                c62Var.v0(lastLocation2);
                return;
            } else {
                bm.g3(new q52(this, (byte) 8));
                return;
            }
        }
        Location lastLocation3 = getLastLocation();
        this.z0 = lastLocation3;
        v0(lastLocation3);
    }

    @Override
    public final void updateColors() {
        try {
            e0();
        } catch (Exception e) {
            zf4.g(e, true);
        }
        kxa kxaVar = this.N;
        if (kxaVar != null) {
            try {
                if (kxaVar.getSearchField() != null) {
                    kxaVar.getSearchField().setCursorColor(p0c.u0(p0c.d5, this.c));
                }
            } catch (Exception e2) {
                zf4.g(e2, true);
            }
        }
    }

    public final void v0(Location location) {
        if (location != null) {
            Location location2 = new Location(location);
            this.z0 = location2;
            d75 d75Var = this.V;
            dk6 dk6Var = this.f0;
            if (d75Var != null) {
                xq5 xq5Var = new xq5(location.getLatitude(), location.getLongitude());
                if (dk6Var != null) {
                    dk6Var.M(this.z0);
                }
                if (!this.D0) {
                    this.A0 = new Location(location);
                    if (this.E0) {
                        c0(((lif) a.j()).newCameraUpdateLatLng(xq5Var));
                        return;
                    }
                    this.E0 = true;
                    this.V.h(((lif) a.j()).newCameraUpdateLatLngZoom(xq5Var, this.V.e() - 4.0f));
                    return;
                }
                return;
            }
            dk6Var.M(location2);
        }
    }

    @Override
    public final void w() {
        xw7.e().n(this, xw7.D4);
        xw7.e().n(this, xw7.E4);
        this.O = true;
        kd kdVar = this.e0;
        if (kdVar != null) {
            kdVar.invalidate();
        }
        as6 as6Var = this.P;
        if (as6Var != null) {
            as6Var.i = true;
            as6Var.g = false;
            as6Var.f();
            as6Var.d = null;
            as6Var.e = null;
            as6Var.f = null;
            this.P = null;
        }
        TextureView textureView = this.Q;
        if (textureView != null && (textureView.getSurfaceTextureListener() instanceof b62)) {
            TextureView textureView2 = this.Q;
            textureView2.setSurfaceTextureListener(((b62) textureView2.getSurfaceTextureListener()).a);
        }
        this.Q = null;
        this.S = false;
        try {
            d75 d75Var = this.V;
            if (d75Var != null) {
                d75Var.k(false);
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
        uq5 uq5Var = this.W;
        u22 u22Var = this.d;
        if (uq5Var != null) {
            ((k9a) ((ko2) uq5Var).b).setTranslationY((-u22Var.b.getHeight()) * 3);
        }
        try {
            uq5 uq5Var2 = this.W;
            if (uq5Var2 != null) {
                ((ko2) uq5Var2).y();
            }
        } catch (Exception unused) {
        }
        try {
            uq5 uq5Var3 = this.W;
            if (uq5Var3 != null) {
                ((ko2) uq5Var3).x();
                this.W = null;
            }
        } catch (Exception unused2) {
        }
        dk6 dk6Var = this.f0;
        if (dk6Var != null) {
            dk6Var.F();
        }
        z52 z52Var = this.i0;
        if (z52Var != null) {
            z52Var.F();
        }
        u22Var.h2.w(true);
        u22Var.h2.D().removeView(this.N);
    }

    public final void w0(double d, double d2) {
        pq5 newCameraUpdateLatLngZoom;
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
            xq5 xq5Var = new xq5(d, d2);
            if (i != 0 && d2 != 0.0d) {
                newCameraUpdateLatLngZoom = ((lif) a.j()).newCameraUpdateLatLngZoom(xq5Var, this.V.e() - 4.0f);
            } else {
                newCameraUpdateLatLngZoom = ((lif) a.j()).newCameraUpdateLatLngZoom(xq5Var, this.V.f());
            }
            this.a0 = newCameraUpdateLatLngZoom;
            this.V.h(newCameraUpdateLatLngZoom);
            dk6 dk6Var = this.f0;
            if (i != 0 && d2 != 0.0d) {
                dk6Var.L(this.A0);
            } else {
                dk6Var.M(this.z0);
            }
            dk6Var.H();
            this.g0.C0(0, 1, null);
            this.C0 = true;
            if (i != 0 && d2 != 0.0d) {
                this.D0 = true;
            }
        }
    }

    @Override
    public final boolean x() {
        w();
        return false;
    }

    public final void x0() {
        kd kdVar;
        if (this.W != null && (kdVar = this.e0) != null) {
            cv cvVar = this.g0;
            cj9 N = cvVar.N(0);
            if (N != null) {
                N.a.getTop();
            } else {
                kdVar.getMeasuredHeight();
            }
            int i = this.J0;
            if (i < 0) {
                int M = bm.M(66.0f);
                byte b = this.G0;
                if (b != 1 && b != 7 && b != 8) {
                    i = M;
                } else {
                    i = bm.M(66.0f) + M;
                }
            }
            int measuredHeight = (cvVar.getMeasuredHeight() - getBottomInset()) - i;
            this.K0 = measuredHeight;
            if (N != null) {
                int bottom = measuredHeight - N.a.getBottom();
                int childCount = cvVar.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = cvVar.getChildAt(i2);
                    if (RecyclerView.U(childAt) > 0) {
                        childAt.setTranslationY(bottom);
                    }
                }
            }
            t0();
        }
    }

    public final void y0() {
        boolean z = this.u0;
        LinearLayout linearLayout = this.L;
        if (z) {
            boolean z2 = this.w0;
            bi9 bi9Var = this.h0;
            if (z2) {
                bi9Var.setEmptyView(null);
                linearLayout.setVisibility(8);
                return;
            }
            bi9Var.setEmptyView(linearLayout);
            return;
        }
        linearLayout.setVisibility(8);
    }

    public final void z0() {
        uq5 uq5Var;
        boolean z;
        kd kdVar;
        as6 as6Var = this.P;
        if (as6Var != null && (uq5Var = this.W) != null) {
            k9a k9aVar = (k9a) ((ko2) uq5Var).b;
            if (this.Q == null && !this.R && this.S && this.y0 && !this.O && (kdVar = this.e0) != null && x45.f().a && kdVar.getVisibility() == 0 && k9aVar.getParent() != null && k9aVar.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (as6Var.g != z) {
                as6Var.g = z;
                if (z) {
                    as6Var.c();
                } else {
                    as6Var.f();
                }
            }
        }
    }
}
