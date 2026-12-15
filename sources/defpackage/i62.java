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
public final class i62 extends p22 implements xxb, ov7 {
    public Location A0;
    public int B0;
    public boolean C0;
    public boolean D0;
    public boolean E0;
    public g62 F0;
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
    public final jva N;
    public int N0;
    public boolean O;
    public int O0;
    public dr6 P;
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
    public t65 V;
    public Object V0;
    public hq5 W;
    public int W0;
    public SurfaceView X0;
    public int Y0;
    public int Z0;
    public cq5 a0;
    public int a1;
    public float b0;
    public boolean c0;
    public final View d0;
    public final kd e0;
    public final pj6 f0;
    public final cv g0;
    public final eg9 h0;
    public final f62 i0;
    public final ImageView j0;
    public final d42 k0;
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

    public i62(b32 b32Var, Context context, final ayb aybVar, boolean z) {
        super(b32Var, aybVar, context);
        final gw1 gw1Var;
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
        b32 b32Var2 = this.d;
        e eVar = b32Var2.k1;
        if (eVar instanceof gw1) {
            gw1Var = (gw1) eVar;
        } else {
            gw1Var = null;
        }
        long k0 = b32Var2.k0();
        this.q0 = k0;
        if (this.d.P0) {
            this.G0 = (byte) 7;
            i = 7;
        } else if (z && gw1Var != null && gw1Var.h == null && !gw1Var.T7() && !tlc.D(gw1Var.h())) {
            this.G0 = (byte) 1;
            i = 1;
        } else {
            this.G0 = (byte) 0;
            i = 0;
        }
        sv7.e().b(this, sv7.A4);
        sv7.e().b(this, sv7.B4);
        this.v0 = false;
        this.u0 = false;
        this.w0 = false;
        pj6 pj6Var = this.f0;
        if (pj6Var != null) {
            pj6Var.F();
        }
        f62 f62Var = this.i0;
        if (f62Var != null) {
            f62Var.F();
        }
        if (getParentActivity() != null && getParentActivity().checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.o0 = z2;
        jva a = this.d.h2.D().a(0, 2131232512);
        a.N();
        a.E0 = new y20(this, (byte) 3);
        this.N = a;
        a.setVisibility(8);
        a.setSearchFieldHint(ii6.M0(2131745476, null));
        a.setContentDescription(ii6.M0(2131745476, null));
        EditTextBoldCursor searchField = a.getSearchField();
        int i2 = eyb.d5;
        gzb.X(searchField, i2, aybVar);
        gzb.v(searchField, i2, aybVar);
        gzb.D(searchField, eyb.Ge, aybVar);
        new FrameLayout.LayoutParams(-1, bm.M(21.0f)).gravity = 83;
        kd kdVar = new kd((byte) 10, context, this);
        this.e0 = kdVar;
        kdVar.setWillNotDraw(false);
        View view = new View(context);
        this.d0 = view;
        view.setBackgroundDrawable(new mc1(eyb.A0().o()));
        t7 t7Var = new t7(context, null, 0, eyb.u0(eyb.dj, this.c), false, aybVar);
        this.K = t7Var;
        t7Var.setClickable(true);
        t7Var.setSubMenuOpenSide(2);
        t7Var.setAdditionalXOffset(bm.M(10.0f));
        t7Var.setAdditionalYOffset(-bm.M(10.0f));
        t7Var.d(2, 2131232223, null, ii6.M0(2131748408, null), true, false, aybVar);
        t7Var.d(3, 2131232359, null, ii6.M0(2131745588, null), true, false, aybVar);
        t7Var.d(4, 2131232194, null, ii6.M0(2131748996, null), true, false, aybVar);
        t7Var.setContentDescription(ii6.M0(2131754834, null));
        int M2 = bm.M(40.0f);
        int i3 = eyb.fj;
        int u0 = eyb.u0(i3, this.c);
        int i4 = eyb.gj;
        xv9 f0 = eyb.f0(M2, u0, eyb.u0(i4, this.c));
        t9f.a(t7Var);
        t7Var.setTranslationZ(bm.M(2.0f));
        sj sjVar = jsc.a;
        t7Var.setOutlineProvider(sjVar);
        czb M3 = gzb.M(i3);
        czb M4 = gzb.M(i4);
        t7Var.setBackground(f0);
        gzb.j(t7Var, f0, M3, M4, aybVar);
        t7Var.setIcon(2131232224);
        kdVar.addView(t7Var, j3f.d(40, 40.0f, 53, 0.0f, 12.0f, 12.0f, 0.0f));
        t7Var.setOnClickListener(new x81(this, (byte) 12));
        t7Var.setDelegate(new x52(this));
        ImageView imageView = new ImageView(context);
        this.J = imageView;
        xv9 f02 = eyb.f0(bm.M(40.0f), eyb.u0(i3, this.c), eyb.u0(i4, this.c));
        t9f.a(imageView);
        imageView.setTranslationZ(bm.M(2.0f));
        imageView.setOutlineProvider(sjVar);
        czb M5 = gzb.M(i3);
        czb M6 = gzb.M(i4);
        imageView.setBackground(f02);
        gzb.j(imageView, f02, M5, M6, aybVar);
        imageView.setImageResource(2131232115);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i5 = eyb.ej;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        gzb.s(imageView, i5, aybVar, mode);
        imageView.setTag(Integer.valueOf(i5));
        imageView.setContentDescription(ii6.M0(2131754826, null));
        kdVar.addView(imageView, j3f.d(40, 40.0f, 85, 0.0f, 0.0f, 12.0f, 12.0f));
        imageView.setOnClickListener(new fd1(this, aybVar, (byte) 11));
        LinearLayout linearLayout = new LinearLayout(context);
        this.L = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(0, bm.M(160.0f), 0, 0);
        linearLayout.setVisibility(8);
        addView(linearLayout, j3f.c(-1.0f, -1));
        linearLayout.setOnTouchListener(new y52((byte) 0));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(2131231647);
        gzb.s(imageView2, eyb.Q5, aybVar, mode);
        linearLayout.addView(imageView2, j3f.o(-2, -2));
        TextView textView = new TextView(context);
        int i6 = eyb.R5;
        gzb.X(textView, i6, aybVar);
        textView.setGravity(17);
        textView.setTypeface(bm.o());
        zu2.p(17.0f, 1, 2131747825, textView, null);
        TextView m = dt8.m(linearLayout, textView, j3f.t(-2, -2, 17, 0, 11, 0, 0), context);
        this.M = m;
        gzb.X(m, i6, aybVar);
        m.setGravity(17);
        m.setTextSize(1, 15.0f);
        m.setPadding(bm.M(40.0f), 0, bm.M(40.0f), 0);
        linearLayout.addView(m, j3f.t(-2, -2, 17, 0, 6, 0, 0));
        cv cvVar = new cv(this, context, aybVar, (byte) 9);
        this.g0 = cvVar;
        setBlur3Capture(cvVar);
        this.n = true;
        cvVar.setClipToPadding(false);
        pj6 pj6Var2 = new pj6(context, i, k0, true, aybVar, this.d.P0, false, false);
        this.f0 = pj6Var2;
        cvVar.setAdapter(pj6Var2);
        b32 b32Var3 = this.d;
        if (b32Var3 != null && (b32Var3.I0 || b32Var3.Q0)) {
            z3 = true;
        } else {
            z3 = false;
        }
        pj6Var2.X = z3;
        cvVar.setItemAnimator(null);
        pj6Var2.O(this.o0, this.n0);
        cvVar.setVerticalScrollBarEnabled(false);
        cvVar.y1();
        d42 d42Var = new d42(this, cvVar);
        this.k0 = d42Var;
        cvVar.setLayoutManager(d42Var);
        addView(cvVar, j3f.e(-1, -1, 51));
        cvVar.setOnScrollListener(new e62(this, (byte) 0));
        cvVar.setOnItemClickListener(new sf9(this) {
            public final i62 b;

            {
                this.b = this;
            }

            @Override
            public final void c(int i7, View view2) {
                byte b = r4;
                ayb aybVar2 = aybVar;
                gw1 gw1Var2 = gw1Var;
                i62 i62Var = this.b;
                switch (b) {
                    case 0:
                        i62Var.o0(gw1Var2, aybVar2, i7);
                        return;
                    default:
                        i62Var.k0(gw1Var2, aybVar2, i7);
                        return;
                }
            }
        });
        pj6Var2.P(this.H0);
        addView(kdVar, indexOfChild(cvVar), j3f.e(-1, -1, 51));
        hq5 onCreateMapView = ((aff) a.j()).onCreateMapView(context);
        this.W = onCreateMapView;
        mo2 mo2Var = (mo2) onCreateMapView;
        mo2Var.c = new x52(this);
        mo2Var.d = new q11(this, aybVar, (byte) 24);
        new Thread(new a62(this, onCreateMapView, (byte) 0)).start();
        ImageView imageView3 = new ImageView(context);
        this.j0 = imageView3;
        imageView3.setImageResource(2131231654);
        kdVar.addView(imageView3, j3f.e(28, 48, 49));
        eg9 eg9Var = new eg9(context, aybVar);
        this.h0 = eg9Var;
        eg9Var.setSections(true);
        eg9Var.setClipToPadding(false);
        eg9Var.setVisibility(8);
        eg9Var.setLayoutManager(new ob6(1, false));
        f62 f62Var2 = new f62(this, context, aybVar, this.d.P0);
        this.i0 = f62Var2;
        f62Var2.n = new x52(this);
        eg9Var.setItemAnimator(null);
        addView(eg9Var, j3f.e(-1, -1, 51));
        a(eg9Var);
        if (this.d.H4 != null) {
            this.P = new dr6(new w52(this, (byte) 9));
        }
        eg9Var.setOnScrollListener(new e62(this, (byte) 1));
        eg9Var.setOnItemClickListener(new sf9(this) {
            public final i62 b;

            {
                this.b = this;
            }

            @Override
            public final void c(int i7, View view2) {
                byte b = r4;
                ayb aybVar2 = aybVar;
                gw1 gw1Var2 = gw1Var;
                i62 i62Var = this.b;
                switch (b) {
                    case 0:
                        i62Var.o0(gw1Var2, aybVar2, i7);
                        return;
                    default:
                        i62Var.k0(gw1Var2, aybVar2, i7);
                        return;
                }
            }
        });
        y0();
    }

    private int getBottomInset() {
        h0();
        return bm.X1(0.0f, getDefaultBottomInset(), getMinBottomInset());
    }

    private int getBottomRoom() {
        return this.f - this.h;
    }

    private int getDefaultBottomInset() {
        if (h0()) {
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

    private ck6 getLocationController() {
        return this.d.k1.getLocationController();
    }

    private int getMapContentHeight() {
        return bm.M(10.0f) + this.I0 + this.Y0;
    }

    private int getMapExtraTop() {
        return bm.M(8.0f) + this.d.T.c;
    }

    private kq5 getMapTarget() {
        Location location;
        if (this.D0 && (location = this.A0) != null) {
            return new kq5(location.getLatitude(), this.A0.getLongitude());
        }
        Location location2 = this.z0;
        if (location2 != null) {
            return new kq5(location2.getLatitude(), this.z0.getLongitude());
        }
        return null;
    }

    private mj7 getMessagesController() {
        return this.d.k1.getMessagesController();
    }

    private int getMinBottomInset() {
        if (h0()) {
            return getDefaultBottomInset();
        }
        return Math.min(getBottomRoom(), this.d.T.e);
    }

    private Activity getParentActivity() {
        e eVar;
        b32 b32Var = this.d;
        if (b32Var != null && (eVar = b32Var.k1) != null) {
            return eVar.getParentActivity();
        }
        return null;
    }

    private glc getUserConfig() {
        return this.d.k1.getUserConfig();
    }

    public final void A0() {
        if (this.W != null && this.e0 != null && getMeasuredHeight() != 0) {
            cv cvVar = this.g0;
            fh9 M = cvVar.M(0);
            if (M != null) {
                View view = M.a;
                int bottom = view.getBottom();
                pj6 pj6Var = this.f0;
                int b = pj6Var.b();
                int i = 1;
                while (true) {
                    if (i < b) {
                        if (pj6Var.d(i) != 11) {
                            fh9 M2 = cvVar.M(i);
                            if (M2 == null) {
                                break;
                            }
                            bottom = Math.max(bottom, M2.a.getBottom());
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
                int M3 = bm.M(66.0f);
                byte b2 = this.G0;
                if (b2 != 1 && b2 != 7 && b2 != 8) {
                    i2 = M3;
                } else {
                    i2 = bm.M(66.0f) + M3;
                }
            }
            int measuredHeight = (cvVar.getMeasuredHeight() - getDefaultBottomInset()) - i2;
            int measuredHeight2 = getMeasuredHeight() + getMapExtraTop();
            int max = Math.max(bm.M(120.0f), measuredHeight - cvVar.getPaddingTop());
            if (measuredHeight2 != this.I0 || max != this.H0) {
                this.I0 = measuredHeight2;
                this.H0 = max;
                bm.f3(new w52(this, (byte) 3));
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
    public final void I() {
        boolean z;
        b32 b32Var = this.d;
        if (b32Var != null && !b32Var.G) {
            z = true;
        } else {
            z = false;
        }
        this.f0.U = z;
    }

    @Override
    public final void J(boolean z) {
        if (z) {
            this.f0.U = false;
        }
    }

    @Override
    public final void N() {
        hq5 hq5Var = this.W;
        if (hq5Var != null && this.x0) {
            try {
                ((mo2) hq5Var).z();
            } catch (Exception e) {
                cg4.g(e, true);
            }
        }
        this.y0 = false;
        z0();
    }

    @Override
    public final void O(int i, int i2) {
        int i3;
        int i4;
        b32 b32Var = this.d;
        if (!b32Var.h2.N && b32Var.y2.J() <= bm.M(20.0f)) {
            if (b32Var.l()) {
                i4 = (int) (i2 / 3.5f);
            } else {
                i4 = (i2 / 5) << 1;
            }
            i3 = i4 - bm.M(52.0f);
            if (i3 < 0) {
                i3 = 0;
            }
            b32Var.J = true;
        } else {
            b32Var.J = false;
            i3 = 0;
        }
        this.g0.x1(0, i3, 0, getMinBottomInset());
        this.h0.x1(0, 0, 0, this.f);
    }

    @Override
    public final void P() {
        hq5 hq5Var = this.W;
        if (hq5Var != null && this.x0) {
            try {
                ((mo2) hq5Var).B();
            } catch (Throwable th) {
                cg4.g(th, true);
            }
        }
        this.y0 = true;
        z0();
    }

    @Override
    public final void S(iz izVar) {
        this.L0 = izVar.v;
        t0();
    }

    @Override
    public final void U(p22 p22Var) {
        long j;
        setHeaderTitle(ii6.M0(2131745090, null));
        if (((n7a) ((mo2) this.W).b).getParent() == null) {
            FrameLayout.LayoutParams e = j3f.e(-1, bm.M(10.0f) + this.H0, 51);
            kd kdVar = this.e0;
            kdVar.addView((n7a) ((mo2) this.W).b, 0, e);
            kdVar.addView(this.d0, 1, j3f.c(-1.0f, -1));
        }
        this.S = true;
        hq5 hq5Var = this.W;
        if (hq5Var != null && this.x0) {
            try {
                ((mo2) hq5Var).B();
            } catch (Throwable th) {
                cg4.g(th, true);
            }
        }
        this.y0 = true;
        s0();
        z0();
        t65 t65Var = this.V;
        if (t65Var != null) {
            try {
                t65Var.k(true);
            } catch (Exception e2) {
                cg4.g(e2, true);
            }
        }
        g0();
        boolean V = this.d.d3.V();
        w52 w52Var = new w52(this, (byte) 1);
        if (V) {
            j = 200;
        } else {
            j = 0;
        }
        bm.g3(w52Var, j);
        this.k0.g1(0, 0);
        x0();
    }

    @Override
    public final void W() {
        this.g0.D0(0);
    }

    @Override
    public final boolean a0() {
        return false;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eyb.u6));
        hashSet.add(Integer.valueOf(eyb.A6));
        hashSet.add(Integer.valueOf(eyb.h5));
        hashSet.add(Integer.valueOf(eyb.U6));
        hashSet.add(Integer.valueOf(eyb.V6));
        hashSet.add(Integer.valueOf(eyb.xi));
        hashSet.add(Integer.valueOf(eyb.Bi));
        hashSet.add(Integer.valueOf(eyb.Xi));
        hashSet.add(Integer.valueOf(eyb.aj));
        hashSet.add(Integer.valueOf(eyb.O7));
        hashSet.add(Integer.valueOf(eyb.N7));
        hashSet.add(Integer.valueOf(eyb.M7));
        hashSet.add(Integer.valueOf(eyb.L7));
        hashSet.add(Integer.valueOf(eyb.K7));
        hashSet.add(Integer.valueOf(eyb.J7));
        hashSet.add(Integer.valueOf(eyb.I7));
        hashSet.add(Integer.valueOf(eyb.D7));
        hashSet.add(Integer.valueOf(eyb.X6));
        hashSet.add(Integer.valueOf(eyb.c6));
    }

    @Override
    public final void c0(ir irVar) {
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

    public final void d0(cq5 cq5Var) {
        Object obj = new Object();
        this.V0 = obj;
        this.U0 = true;
        t65 t65Var = this.V;
        vj2 vj2Var = new vj2(this, obj, false, (byte) 14);
        yt4 yt4Var = t65Var.a;
        el0 el0Var = ((q65) cq5Var).a;
        xl4 xl4Var = new xl4(vj2Var, (byte) 7);
        yt4Var.getClass();
        try {
            l7f.i(el0Var, "CameraUpdate must not be null.");
            ule uleVar = (ule) yt4Var.b;
            kr5 kr5Var = el0Var.a;
            mkd mkdVar = new mkd(xl4Var);
            Parcel R = uleVar.R();
            lwd.c(R, kr5Var);
            lwd.c(R, mkdVar);
            uleVar.V(R, 6);
        } catch (RemoteException e) {
            zad.g(e);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = sv7.A4;
        pj6 pj6Var = this.f0;
        int i4 = 0;
        if (i == i3) {
            this.o0 = false;
            this.n0 = false;
            u0();
            if (pj6Var != null) {
                pj6Var.O(this.o0, this.n0);
            }
            t65 t65Var = this.V;
            if (t65Var != null) {
                try {
                    t65Var.k(true);
                } catch (Exception e) {
                    cg4.g(e, true);
                }
            }
        } else if (i == sv7.B4) {
            this.o0 = true;
            this.n0 = false;
            if (pj6Var != null) {
                pj6Var.O(true, false);
            }
        }
        g0();
        if (this.Q0) {
            this.d.getClass();
        } else {
            i4 = 8;
        }
        this.N.setVisibility(i4);
    }

    public final void e0() {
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
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ((n7a) ((mo2) this.W).b).getLayoutParams();
            if (layoutParams2 != null && layoutParams2.height != getMapContentHeight() - this.W0) {
                layoutParams2.height = getMapContentHeight() - this.W0;
                ((n7a) ((mo2) this.W).b).setLayoutParams(layoutParams2);
            }
            this.f0.P(this.H0);
            cv cvVar = this.g0;
            fh9 M = cvVar.M(0);
            if (M != null) {
                View view = M.a;
                if (view.getLayoutParams() != null && view.getLayoutParams().height != this.H0) {
                    view.getLayoutParams().height = this.H0;
                    view.requestLayout();
                }
            }
            d42 d42Var = this.k0;
            d42Var.M = 0;
            d42Var.o1();
            cvVar.requestLayout();
            x0();
        }
    }

    @Override
    public final void f(Canvas canvas, RectF rectF) {
        Canvas canvas2;
        n7a n7aVar;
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
                int u0 = eyb.u0(eyb.b5, this.c);
                Paint paint = this.T;
                paint.setColor(u0);
                canvas2 = canvas;
                canvas2.drawRect(x, y, measuredWidth, measuredHeight, paint);
                if (!this.O) {
                    hq5 hq5Var = this.W;
                    if (hq5Var != null) {
                        n7aVar = (n7a) ((mo2) hq5Var).b;
                    } else {
                        n7aVar = null;
                    }
                    if (n7aVar != null && n7aVar.getParent() == kdVar && n7aVar.getVisibility() == 0 && n7aVar.getAlpha() > 0.0f) {
                        TextureView textureView = this.Q;
                        if ((textureView != null && textureView.isAttachedToWindow()) || this.R) {
                            h(canvas2, rectF, n7aVar, false);
                        } else if (this.P != null) {
                            float x2 = n7aVar.getX() + x;
                            float y2 = n7aVar.getY() + y;
                            float x3 = n7aVar.getX() + x + n7aVar.getWidth();
                            float y3 = n7aVar.getY() + y + n7aVar.getHeight();
                            RectF rectF2 = this.U;
                            rectF2.set(x2, y2, x3, y3);
                            this.P.a(canvas2, rectF2, n7aVar.getAlpha());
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
        boolean z;
        t7 t7Var = this.K;
        if (t7Var != null) {
            t7Var.setIconColor(eyb.u0(eyb.dj, this.c));
            this.K.I(eyb.u0(eyb.A8, this.c));
            this.K.O(eyb.u0(eyb.z8, this.c), true);
            this.K.O(eyb.u0(eyb.y8, this.c), false);
        }
        if (this.V != null) {
            if (eyb.I.o() || bm.B(eyb.u0(eyb.X5, this.c)) < 0.721f) {
                z = true;
            } else {
                z = false;
            }
            boolean z2 = this.l0;
            if (z) {
                if (!z2) {
                    this.l0 = true;
                    this.V.i(((aff) a.j()).loadRawResourceStyle(a.b, 2131624087));
                }
            } else if (z2) {
                this.l0 = false;
                this.V.i(null);
            }
        }
    }

    public final void g0() {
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
            eg9 eg9Var = this.h0;
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) eg9Var.getLayoutParams();
            layoutParams3.topMargin = N0;
            eg9Var.setLayoutParams(layoutParams3);
            int i = this.H0;
            pj6 pj6Var = this.f0;
            pj6Var.P(i);
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) ((n7a) ((mo2) this.W).b).getLayoutParams();
            if (layoutParams4 != null) {
                layoutParams4.height = bm.M(10.0f) + this.I0;
                ((n7a) ((mo2) this.W).b).setLayoutParams(layoutParams4);
            }
            pj6Var.f();
            x0();
        }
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
        of9 of9Var = (of9) cvVar.M(0);
        if (of9Var != null) {
            i = Math.max((int) of9Var.a.getY(), 0);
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
    public ArrayList<izb> getThemeDescriptions() {
        EditTextBoldCursor editTextBoldCursor;
        ArrayList<izb> arrayList = new ArrayList<>();
        b20 b20Var = new b20(this, (byte) 3);
        arrayList.add(new izb(this.e0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.b5));
        int i = eyb.u5;
        cv cvVar = this.g0;
        arrayList.add(new izb(cvVar, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, i));
        jva jvaVar = this.N;
        if (jvaVar != null) {
            editTextBoldCursor = jvaVar.getSearchField();
        } else {
            editTextBoldCursor = null;
        }
        arrayList.add(new izb(editTextBoldCursor, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.d5));
        int i2 = eyb.fj;
        ImageView imageView = this.J;
        arrayList.add(new izb(imageView, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, i2));
        int i3 = eyb.gj;
        arrayList.add(new izb(imageView, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, i3));
        int i4 = eyb.dj;
        t7 t7Var = this.K;
        arrayList.add(new izb(t7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, i4));
        arrayList.add(new izb(t7Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, i2));
        arrayList.add(new izb(t7Var, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, i3));
        arrayList.add(new izb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.bj));
        arrayList.add(new izb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.cj));
        arrayList.add(new izb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.hj));
        arrayList.add(new izb(cvVar, 393216, new Class[]{aea.class}, new String[]{"imageView"}, (Drawable[]) null, (hzb) null, eyb.Wi));
        arrayList.add(new izb(cvVar, 393216, new Class[]{aea.class}, new String[]{"imageView"}, (Drawable[]) null, (hzb) null, eyb.Zi));
        arrayList.add(new izb(cvVar, 393248, new Class[]{aea.class}, new String[]{"imageView"}, (Drawable[]) null, (hzb) null, eyb.Vi));
        arrayList.add(new izb(cvVar, 393248, new Class[]{aea.class}, new String[]{"imageView"}, (Drawable[]) null, (hzb) null, eyb.Yi));
        arrayList.add(new izb(cvVar, 196608, new Class[]{dk6.class}, new String[]{"frameLayout"}, (Drawable[]) null, (hzb) null, eyb.zi));
        return arrayList;
    }

    public final boolean h0() {
        v12 v12Var = this.d.B2;
        if (v12Var != null && v12Var.getVisibility() != 8) {
            return true;
        }
        return false;
    }

    public final void i0(t65 t65Var) {
        PackageManager packageManager;
        this.V = t65Var;
        w52 w52Var = new w52(this, (byte) 4);
        yt4 yt4Var = t65Var.a;
        a65 a65Var = new a65(w52Var, (byte) 5);
        yt4Var.getClass();
        try {
            ule uleVar = (ule) yt4Var.b;
            mkd mkdVar = new mkd(a65Var, (char) 0);
            Parcel R = uleVar.R();
            lwd.c(R, mkdVar);
            uleVar.V(R, 42);
            if (eyb.I.o() || bm.B(eyb.u0(eyb.X5, this.c)) < 0.721f) {
                this.l0 = true;
                this.V.i(((aff) a.j()).loadRawResourceStyle(a.b, 2131624087));
            }
            if (this.V != null) {
                Location location = new Location("network");
                this.A0 = location;
                location.setLatitude(20.659322d);
                this.A0.setLongitude(-11.40625d);
                try {
                    this.V.k(true);
                } catch (Exception e) {
                    cg4.g(e, true);
                }
                this.V.g().x0();
                this.V.g().y0();
                this.V.g().w0();
                this.V.l(new x52(this));
                t65 t65Var2 = this.V;
                w52 w52Var2 = new w52(this, (byte) 5);
                yt4 yt4Var2 = t65Var2.a;
                a65 a65Var2 = new a65(w52Var2, (byte) 3);
                yt4Var2.getClass();
                try {
                    ule uleVar2 = (ule) yt4Var2.b;
                    mkd mkdVar2 = new mkd(a65Var2, (byte) 0, false);
                    Parcel R2 = uleVar2.R();
                    lwd.c(R2, mkdVar2);
                    uleVar2.V(R2, 99);
                    t65 t65Var3 = this.V;
                    c62 c62Var = new c62(this, (byte) 1);
                    yt4 yt4Var3 = t65Var3.a;
                    a65 a65Var3 = new a65(c62Var, (byte) 1);
                    yt4Var3.getClass();
                    try {
                        ule uleVar3 = (ule) yt4Var3.b;
                        mkd mkdVar3 = new mkd(a65Var3, (byte) 0);
                        Parcel R3 = uleVar3.R();
                        lwd.c(R3, mkdVar3);
                        uleVar3.V(R3, 36);
                        this.V.m(new p32((byte) 7));
                        u0();
                        bm.g3(new w52(this, (byte) 6), 200L);
                        if (this.m0 && getParentActivity() != null) {
                            this.m0 = false;
                            Activity parentActivity = getParentActivity();
                            if (parentActivity == null || (packageManager = parentActivity.getPackageManager()) == null || packageManager.hasSystemFeature("android.hardware.location.gps")) {
                                try {
                                    if (!((LocationManager) a.b.getSystemService("location")).isProviderEnabled("gps")) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getParentActivity());
                                        int i = eyb.F5;
                                        alertDialog$Builder.l(2131624123, 72, eyb.u0(i, this.c), null);
                                        alertDialog$Builder.m(i, this.c);
                                        alertDialog$Builder.a.U = ii6.M0(2131749268, null);
                                        alertDialog$Builder.j(ii6.M0(2131751765, null), new x52(this));
                                        alertDialog$Builder.g(ii6.M0(2131752564, null), null);
                                        alertDialog$Builder.o();
                                    }
                                } catch (Exception e2) {
                                    cg4.g(e2, true);
                                }
                            } else {
                                return;
                            }
                        }
                        x0();
                    } catch (RemoteException e3) {
                        zad.g(e3);
                    }
                } catch (RemoteException e4) {
                    zad.g(e4);
                }
            }
        } catch (RemoteException e5) {
            zad.g(e5);
        }
    }

    @Override
    public final void j(ArrayList arrayList) {
        n7a n7aVar;
        arrayList.add(this.L);
        arrayList.add(this.e0);
        hq5 hq5Var = this.W;
        if (hq5Var != null) {
            n7aVar = (n7a) ((mo2) hq5Var).b;
        } else {
            n7aVar = null;
        }
        arrayList.add(n7aVar);
        arrayList.add(this.d0);
        arrayList.add(this.j0);
        super.j(arrayList);
        arrayList.add(this.h0);
    }

    public final void j0(hq5 hq5Var) {
        if (this.W != null && getParentActivity() != null) {
            try {
                ((mo2) hq5Var).x();
                ((aff) a.j()).initializeMaps(a.b);
                ((mo2) this.W).p(new c62(this, (byte) 0));
                this.x0 = true;
                if (this.y0) {
                    ((mo2) this.W).B();
                }
            } catch (Exception e) {
                cg4.g(e, true);
            }
        }
    }

    @Override
    public final boolean k() {
        return true;
    }

    public final void k0(gw1 gw1Var, ayb aybVar, int i) {
        TLRPC.TL_messageMediaVenue H = this.i0.H(i);
        if (H != null) {
            byte b = this.G0;
            b32 b32Var = this.d;
            if (b != 7) {
                b32Var.h2.x(true);
                TLRPC.GeoPoint geoPoint = H.geo;
                w0(geoPoint.lat, geoPoint._long);
            } else if (this.F0 != null) {
                if (gw1Var != null && gw1Var.T7()) {
                    dk.I(getParentActivity(), gw1Var.a(), new b62(this, H, (byte) 0), aybVar);
                    return;
                }
                this.F0.b(H, this.G0, true, 0, 0L);
                b32Var.W(true);
            }
        }
    }

    @Override
    public final boolean l() {
        return true;
    }

    public final void l0(ayb aybVar) {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null && parentActivity.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
            dk.A(getParentActivity()).show();
        } else if (this.z0 != null && this.V != null) {
            int i = eyb.ej;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            ImageView imageView = this.J;
            gzb.s(imageView, i, aybVar, mode);
            imageView.setTag(Integer.valueOf(i));
            this.f0.L(null);
            this.D0 = false;
            d0(((aff) a.j()).newCameraUpdateLatLng(new kq5(this.z0.getLatitude(), this.z0.getLongitude())));
        }
    }

    public final void m0(gw1 gw1Var, TLRPC.TL_messageMediaGeo tL_messageMediaGeo, ayb aybVar, Long l) {
        if (gw1Var != null && gw1Var.T7()) {
            dk.I(getParentActivity(), gw1Var.a(), new cf(this, tL_messageMediaGeo, l, (byte) 23), aybVar);
            return;
        }
        this.F0.b(tL_messageMediaGeo, this.G0, true, 0, l.longValue());
        this.d.W(true);
    }

    public final void n0(gw1 gw1Var, TLRPC.TL_messageMediaVenue tL_messageMediaVenue, ayb aybVar) {
        if (gw1Var != null && gw1Var.T7()) {
            dk.I(getParentActivity(), gw1Var.a(), new b62(this, tL_messageMediaVenue, (byte) 1), aybVar);
            return;
        }
        this.F0.b(tL_messageMediaVenue, this.G0, true, 0, 0L);
        this.d.W(true);
    }

    public final void o0(gw1 gw1Var, ayb aybVar, int i) {
        i62 i62Var;
        gw1 gw1Var2;
        ayb aybVar2;
        TLRPC.User user;
        TLRPC.TL_messageMediaVenue tL_messageMediaVenue;
        TLRPC.TL_messageMediaVenue tL_messageMediaVenue2;
        pj6 pj6Var = this.f0;
        b32 b32Var = this.d;
        byte b = this.G0;
        if (b == 7) {
            if (i == 1 && (tL_messageMediaVenue2 = pj6Var.V) != null) {
                this.F0.b(tL_messageMediaVenue2, b, true, 0, 0L);
                b32Var.W(true);
                return;
            } else if (i == 2 && (tL_messageMediaVenue = pj6Var.W) != null) {
                this.F0.b(tL_messageMediaVenue, b, true, 0, 0L);
                b32Var.W(true);
                return;
            } else {
                i62Var = this;
                gw1Var2 = gw1Var;
                aybVar2 = aybVar;
            }
        } else if (i == 1) {
            if (this.F0 != null && this.A0 != null) {
                TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                tL_messageMediaGeo.geo = tL_geoPoint;
                tL_geoPoint.lat = bm.c0(this.A0.getLatitude());
                tL_messageMediaGeo.geo._long = bm.c0(this.A0.getLongitude());
                dk.X(b32Var.N2, b32Var.k0(), b32Var.f0() + 1, new tv0(this, gw1Var, tL_messageMediaGeo, aybVar, (byte) 4));
                return;
            } else if (this.o0) {
                dk.A(getParentActivity()).show();
                return;
            } else {
                return;
            }
        } else {
            i62Var = this;
            gw1Var2 = gw1Var;
            aybVar2 = aybVar;
            if (i == 2 && b == 1) {
                ck6 locationController = i62Var.getLocationController();
                long j = i62Var.q0;
                if (locationController.i(j)) {
                    i62Var.getLocationController().k(j);
                    b32Var.W(true);
                    return;
                } else if (i62Var.z0 == null && i62Var.o0) {
                    dk.A(i62Var.getParentActivity()).show();
                    return;
                } else if (i62Var.F0 != null && i62Var.getParentActivity() != null && i62Var.z0 != null) {
                    if (si3.D(j)) {
                        user = b32Var.k1.getMessagesController().X1(Long.valueOf(j));
                    } else {
                        user = null;
                    }
                    dk.B(i62Var.getParentActivity(), false, user, new mg1(i62Var, (byte) 1), i62Var.c).show();
                    return;
                } else {
                    return;
                }
            }
        }
        Object I = pj6Var.I(i);
        if (I instanceof TLRPC.TL_messageMediaVenue) {
            dk.X(b32Var.N2, b32Var.k0(), b32Var.f0() + 1, new tv0(i62Var, gw1Var2, (TLRPC.TL_messageMediaVenue) I, aybVar2, (byte) 5));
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
            g0();
        }
    }

    public final void p0(Location location) {
        byte b;
        b32 b32Var = this.d;
        if (b32Var != null && b32Var.k1 != null) {
            v0(location);
            pj6 pj6Var = this.f0;
            if (pj6Var != null && (((b = this.G0) == 7 || b == 8) && !this.D0)) {
                pj6Var.L(this.A0);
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
            pj6 pj6Var = this.f0;
            b32 b32Var = this.d;
            if (checkSelfPermission != 0) {
                String[] strArr = (!b32Var.P0 || b32Var.y4 == null || Build.VERSION.SDK_INT < 29) ? new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"} : new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_MEDIA_LOCATION"};
                this.n0 = true;
                if (pj6Var != null) {
                    pj6Var.O(this.o0, true);
                }
                parentActivity.requestPermissions(strArr, 2);
            } else if (Build.VERSION.SDK_INT >= 29 && b32Var.P0 && b32Var.y4 != null && parentActivity.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION") != 0) {
                this.n0 = true;
                if (pj6Var != null) {
                    pj6Var.O(this.o0, true);
                }
                parentActivity.requestPermissions(new String[]{"android.permission.ACCESS_MEDIA_LOCATION"}, 211);
            }
        }
    }

    public final void s0() {
        SurfaceView surfaceView;
        hq5 hq5Var;
        SurfaceView surfaceView2;
        if (this.P != null && this.W != null && !this.R) {
            TextureView textureView = this.Q;
            if ((textureView == null || !textureView.isAttachedToWindow()) && (((surfaceView = this.P.d) == null || !surfaceView.isAttachedToWindow()) && this.P != null && (hq5Var = this.W) != null)) {
                n7a n7aVar = (n7a) ((mo2) hq5Var).b;
                TextureView textureView2 = (TextureView) dr6.b(n7aVar, TextureView.class);
                this.Q = textureView2;
                if (textureView2 == null) {
                    surfaceView2 = (SurfaceView) dr6.b(n7aVar, SurfaceView.class);
                } else {
                    surfaceView2 = null;
                }
                dr6 dr6Var = this.P;
                if (dr6Var.d != surfaceView2) {
                    dr6Var.d = surfaceView2;
                    dr6Var.c();
                }
                TextureView textureView3 = this.Q;
                if (textureView3 != null && textureView3 != null) {
                    TextureView.SurfaceTextureListener surfaceTextureListener = textureView3.getSurfaceTextureListener();
                    if (!(surfaceTextureListener instanceof h62)) {
                        this.Q.setSurfaceTextureListener(new h62(this, surfaceTextureListener));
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
                if (!(surfaceTextureListener2 instanceof h62)) {
                    this.Q.setSurfaceTextureListener(new h62(this, surfaceTextureListener2));
                }
            }
        }
    }

    public void setDelegate(g62 g62Var) {
        this.F0 = g62Var;
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
        x0();
    }

    public final void t0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i62.t0():void");
    }

    public final void u0() {
        i62 i62Var;
        b32 b32Var = this.d;
        if (b32Var.P0) {
            if (b32Var.z4 != null) {
                bm.f3(new w52(this, (byte) 2));
                return;
            } else if (!this.o0) {
                File file = b32Var.y4;
                boolean z = b32Var.x4;
                if (file != null) {
                    if (z) {
                        try {
                            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                            mediaMetadataRetriever.setDataSource(file.getAbsolutePath());
                            String extractMetadata = mediaMetadataRetriever.extractMetadata(23);
                            if (extractMetadata != null) {
                                Matcher matcher = Pattern.compile("([+\\-][0-9.]+)([+\\-][0-9.]+)").matcher(extractMetadata);
                                if (matcher.find() && matcher.groupCount() == 2) {
                                    bm.f3(new kta(this, Double.parseDouble(matcher.group(1)), Double.parseDouble(matcher.group(2)), (byte) 2));
                                    return;
                                }
                            }
                        } catch (NumberFormatException | Exception unused) {
                        }
                    } else {
                        i62Var = this;
                        float[] fArr = new float[2];
                        if (new ExifInterface(file.getAbsolutePath()).getLatLong(fArr)) {
                            bm.f3(new kz1(i62Var, fArr, (byte) 17));
                            return;
                        }
                        Location lastLocation = i62Var.getLastLocation();
                        i62Var.z0 = lastLocation;
                        i62Var.v0(lastLocation);
                        return;
                    }
                }
                i62Var = this;
                Location lastLocation2 = i62Var.getLastLocation();
                i62Var.z0 = lastLocation2;
                i62Var.v0(lastLocation2);
                return;
            } else {
                bm.f3(new w52(this, (byte) 8));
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
            f0();
        } catch (Exception e) {
            cg4.g(e, true);
        }
        jva jvaVar = this.N;
        if (jvaVar != null) {
            try {
                if (jvaVar.getSearchField() != null) {
                    jvaVar.getSearchField().setCursorColor(eyb.u0(eyb.d5, this.c));
                }
            } catch (Exception e2) {
                cg4.g(e2, true);
            }
        }
    }

    public final void v0(Location location) {
        if (location != null) {
            Location location2 = new Location(location);
            this.z0 = location2;
            t65 t65Var = this.V;
            pj6 pj6Var = this.f0;
            if (t65Var != null) {
                kq5 kq5Var = new kq5(location.getLatitude(), location.getLongitude());
                if (pj6Var != null) {
                    pj6Var.M(this.z0);
                }
                if (!this.D0) {
                    this.A0 = new Location(location);
                    if (this.E0) {
                        d0(((aff) a.j()).newCameraUpdateLatLng(kq5Var));
                        return;
                    }
                    this.E0 = true;
                    this.V.h(((aff) a.j()).newCameraUpdateLatLngZoom(kq5Var, this.V.e() - 4.0f));
                    return;
                }
                return;
            }
            pj6Var.M(location2);
        }
    }

    public final void w0(double d, double d2) {
        cq5 newCameraUpdateLatLngZoom;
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
            kq5 kq5Var = new kq5(d, d2);
            if (i != 0 && d2 != 0.0d) {
                newCameraUpdateLatLngZoom = ((aff) a.j()).newCameraUpdateLatLngZoom(kq5Var, this.V.e() - 4.0f);
            } else {
                newCameraUpdateLatLngZoom = ((aff) a.j()).newCameraUpdateLatLngZoom(kq5Var, this.V.f());
            }
            this.a0 = newCameraUpdateLatLngZoom;
            this.V.h(newCameraUpdateLatLngZoom);
            pj6 pj6Var = this.f0;
            if (i != 0 && d2 != 0.0d) {
                pj6Var.L(this.A0);
            } else {
                pj6Var.M(this.z0);
            }
            pj6Var.H();
            this.g0.B0(0, 1, null);
            this.C0 = true;
            if (i != 0 && d2 != 0.0d) {
                this.D0 = true;
            }
        }
    }

    @Override
    public final void x() {
        sv7.e().n(this, sv7.A4);
        sv7.e().n(this, sv7.B4);
        this.O = true;
        kd kdVar = this.e0;
        if (kdVar != null) {
            kdVar.invalidate();
        }
        dr6 dr6Var = this.P;
        if (dr6Var != null) {
            dr6Var.i = true;
            dr6Var.g = false;
            dr6Var.f();
            dr6Var.d = null;
            dr6Var.e = null;
            dr6Var.f = null;
            this.P = null;
        }
        TextureView textureView = this.Q;
        if (textureView != null && (textureView.getSurfaceTextureListener() instanceof h62)) {
            TextureView textureView2 = this.Q;
            textureView2.setSurfaceTextureListener(((h62) textureView2.getSurfaceTextureListener()).a);
        }
        this.Q = null;
        this.S = false;
        try {
            t65 t65Var = this.V;
            if (t65Var != null) {
                t65Var.k(false);
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
        hq5 hq5Var = this.W;
        b32 b32Var = this.d;
        if (hq5Var != null) {
            ((n7a) ((mo2) hq5Var).b).setTranslationY((-b32Var.b.getHeight()) * 3);
        }
        try {
            hq5 hq5Var2 = this.W;
            if (hq5Var2 != null) {
                ((mo2) hq5Var2).z();
            }
        } catch (Exception unused) {
        }
        try {
            hq5 hq5Var3 = this.W;
            if (hq5Var3 != null) {
                ((mo2) hq5Var3).y();
                this.W = null;
            }
        } catch (Exception unused2) {
        }
        pj6 pj6Var = this.f0;
        if (pj6Var != null) {
            pj6Var.F();
        }
        f62 f62Var = this.i0;
        if (f62Var != null) {
            f62Var.F();
        }
        b32Var.h2.x(true);
        b32Var.h2.D().removeView(this.N);
    }

    public final void x0() {
        kd kdVar;
        if (this.W != null && (kdVar = this.e0) != null) {
            cv cvVar = this.g0;
            fh9 M = cvVar.M(0);
            if (M != null) {
                M.a.getTop();
            } else {
                kdVar.getMeasuredHeight();
            }
            int i = this.J0;
            if (i < 0) {
                int M2 = bm.M(66.0f);
                byte b = this.G0;
                if (b != 1 && b != 7 && b != 8) {
                    i = M2;
                } else {
                    i = bm.M(66.0f) + M2;
                }
            }
            int measuredHeight = (cvVar.getMeasuredHeight() - getBottomInset()) - i;
            this.K0 = measuredHeight;
            if (M != null) {
                int bottom = measuredHeight - M.a.getBottom();
                int childCount = cvVar.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = cvVar.getChildAt(i2);
                    if (RecyclerView.T(childAt) > 0) {
                        childAt.setTranslationY(bottom);
                    }
                }
            }
            t0();
        }
    }

    @Override
    public final boolean y() {
        x();
        return false;
    }

    public final void y0() {
        boolean z = this.u0;
        LinearLayout linearLayout = this.L;
        if (z) {
            boolean z2 = this.w0;
            eg9 eg9Var = this.h0;
            if (z2) {
                eg9Var.setEmptyView(null);
                linearLayout.setVisibility(8);
                return;
            }
            eg9Var.setEmptyView(linearLayout);
            return;
        }
        linearLayout.setVisibility(8);
    }

    public final void z0() {
        hq5 hq5Var;
        boolean z;
        kd kdVar;
        dr6 dr6Var = this.P;
        if (dr6Var != null && (hq5Var = this.W) != null) {
            n7a n7aVar = (n7a) ((mo2) hq5Var).b;
            if (this.Q == null && !this.R && this.S && this.y0 && !this.O && (kdVar = this.e0) != null && m45.f().a && kdVar.getVisibility() == 0 && n7aVar.getParent() != null && n7aVar.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (dr6Var.g != z) {
                dr6Var.g = z;
                if (z) {
                    dr6Var.c();
                } else {
                    dr6Var.f();
                }
            }
        }
    }
}
