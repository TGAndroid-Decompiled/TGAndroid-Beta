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
public final class k72 extends r32 implements c6c, r18 {
    public boolean A0;
    public boolean B0;
    public Location C0;
    public Location D0;
    public int E0;
    public boolean F0;
    public boolean G0;
    public boolean H0;
    public i72 I0;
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
    public final g3b Q;
    public int Q0;
    public boolean R;
    public int R0;
    public rw6 S;
    public int S0;
    public TextureView T;
    public boolean T0;
    public boolean U;
    public float U0;
    public boolean V;
    public final od V0;
    public final Paint W;
    public int W0;
    public boolean X0;
    public Object Y0;
    public int Z0;
    public final RectF a0;
    public SurfaceView a1;
    public jb5 b0;
    public int b1;
    public bv5 c0;
    public int c1;
    public wu5 d0;
    public int d1;
    public float e0;
    public boolean f0;
    public final View g0;
    public final ld h0;
    public final wo6 i0;
    public final ev j0;
    public final bn9 k0;
    public final h72 l0;
    public final ImageView m0;
    public final f52 n0;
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

    public k72(d42 d42Var, Context context, final f6c f6cVar, boolean z) {
        super(d42Var, f6cVar, context);
        final zw1 zw1Var;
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
        int M = cm.M(120.0f);
        this.K0 = M;
        this.L0 = M;
        this.M0 = -1;
        this.N0 = Integer.MAX_VALUE;
        this.O0 = 1.0f;
        this.P0 = new int[2];
        this.R0 = Integer.MAX_VALUE;
        this.U0 = -1.0f;
        this.V0 = new od(this, (byte) 4);
        this.c1 = -1;
        this.d1 = -1;
        cm.b0();
        d42 d42Var2 = this.d;
        e eVar = d42Var2.n1;
        if (eVar instanceof zw1) {
            zw1Var = (zw1) eVar;
        } else {
            zw1Var = null;
        }
        long j0 = d42Var2.j0();
        this.t0 = j0;
        if (this.d.S0) {
            this.J0 = (byte) 7;
            i = 7;
        } else if (z && zw1Var != null && zw1Var.h == null && !zw1Var.a8() && !muc.D(zw1Var.j())) {
            this.J0 = (byte) 1;
            i = 1;
        } else {
            this.J0 = (byte) 0;
            i = 0;
        }
        v18.e().b(this, v18.A4);
        v18.e().b(this, v18.B4);
        this.y0 = false;
        this.x0 = false;
        this.z0 = false;
        wo6 wo6Var = this.i0;
        if (wo6Var != null) {
            wo6Var.F();
        }
        h72 h72Var = this.l0;
        if (h72Var != null) {
            h72Var.F();
        }
        if (getParentActivity() != null && getParentActivity().checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.r0 = z2;
        g3b a = this.d.k2.C().a(0, 2131232516);
        a.N();
        a.H0 = new i30(this, (byte) 3);
        this.Q = a;
        a.setVisibility(8);
        a.setSearchFieldHint(on6.M0(2131745440, null));
        a.setContentDescription(on6.M0(2131745440, null));
        EditTextBoldCursor searchField = a.getSearchField();
        int i2 = j6c.d5;
        m7c.X(searchField, i2, f6cVar);
        m7c.v(searchField, i2, f6cVar);
        m7c.D(searchField, j6c.Ge, f6cVar);
        new FrameLayout.LayoutParams(-1, cm.M(21.0f)).gravity = 83;
        ld ldVar = new ld((byte) 10, context, this);
        this.h0 = ldVar;
        ldVar.setWillNotDraw(false);
        View view = new View(context);
        this.g0 = view;
        view.setBackgroundDrawable(new dd1(j6c.A0().o()));
        t7 t7Var = new t7(context, null, 0, j6c.u0(j6c.dj, this.c), false, f6cVar);
        this.N = t7Var;
        t7Var.setClickable(true);
        t7Var.setSubMenuOpenSide(2);
        t7Var.setAdditionalXOffset(cm.M(10.0f));
        t7Var.setAdditionalYOffset(-cm.M(10.0f));
        t7Var.d(2, 2131232227, null, on6.M0(2131748372, null), true, false, f6cVar);
        t7Var.d(3, 2131232363, null, on6.M0(2131745552, null), true, false, f6cVar);
        t7Var.d(4, 2131232198, null, on6.M0(2131748960, null), true, false, f6cVar);
        t7Var.setContentDescription(on6.M0(2131754834, null));
        int M2 = cm.M(40.0f);
        int i3 = j6c.fj;
        int u0 = j6c.u0(i3, this.c);
        int i4 = j6c.gj;
        w2a f0 = j6c.f0(M2, u0, j6c.u0(i4, this.c));
        nkf.a(t7Var);
        t7Var.setTranslationZ(cm.M(2.0f));
        tj tjVar = t2d.a;
        t7Var.setOutlineProvider(tjVar);
        i7c M3 = m7c.M(i3);
        i7c M4 = m7c.M(i4);
        t7Var.setBackground(f0);
        m7c.j(t7Var, f0, M3, M4, f6cVar);
        t7Var.setIcon(2131232228);
        ldVar.addView(t7Var, zdf.d(40, 40.0f, 53, 0.0f, 12.0f, 12.0f, 0.0f));
        t7Var.setOnClickListener(new o91(this, (byte) 12));
        t7Var.setDelegate(new z62(this));
        ImageView imageView = new ImageView(context);
        this.M = imageView;
        w2a f02 = j6c.f0(cm.M(40.0f), j6c.u0(i3, this.c), j6c.u0(i4, this.c));
        nkf.a(imageView);
        imageView.setTranslationZ(cm.M(2.0f));
        imageView.setOutlineProvider(tjVar);
        i7c M5 = m7c.M(i3);
        i7c M6 = m7c.M(i4);
        imageView.setBackground(f02);
        m7c.j(imageView, f02, M5, M6, f6cVar);
        imageView.setImageResource(2131232119);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i5 = j6c.ej;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        m7c.s(imageView, i5, f6cVar, mode);
        imageView.setTag(Integer.valueOf(i5));
        imageView.setContentDescription(on6.M0(2131754826, null));
        ldVar.addView(imageView, zdf.d(40, 40.0f, 85, 0.0f, 0.0f, 12.0f, 12.0f));
        imageView.setOnClickListener(new wd1(this, f6cVar, (byte) 11));
        LinearLayout linearLayout = new LinearLayout(context);
        this.O = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(0, cm.M(160.0f), 0, 0);
        linearLayout.setVisibility(8);
        addView(linearLayout, zdf.c(-1.0f, -1));
        linearLayout.setOnTouchListener(new a72((byte) 0));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(2131231649);
        m7c.s(imageView2, j6c.Q5, f6cVar, mode);
        linearLayout.addView(imageView2, zdf.o(-2, -2));
        TextView textView = new TextView(context);
        int i6 = j6c.R5;
        m7c.X(textView, i6, f6cVar);
        textView.setGravity(17);
        textView.setTypeface(cm.o());
        xv2.q(17.0f, 1, 2131747789, textView, null);
        TextView m = wz8.m(linearLayout, textView, zdf.t(-2, -2, 17, 0, 11, 0, 0), context);
        this.P = m;
        m7c.X(m, i6, f6cVar);
        m.setGravity(17);
        m.setTextSize(1, 15.0f);
        m.setPadding(cm.M(40.0f), 0, cm.M(40.0f), 0);
        linearLayout.addView(m, zdf.t(-2, -2, 17, 0, 6, 0, 0));
        ev evVar = new ev(this, context, f6cVar, (byte) 9);
        this.j0 = evVar;
        setBlur3Capture(evVar);
        this.n = true;
        evVar.setClipToPadding(false);
        wo6 wo6Var2 = new wo6(context, i, j0, true, f6cVar, this.d.S0, false, false);
        this.i0 = wo6Var2;
        evVar.setAdapter(wo6Var2);
        d42 d42Var3 = this.d;
        if (d42Var3 != null && (d42Var3.L0 || d42Var3.T0)) {
            z3 = true;
        } else {
            z3 = false;
        }
        wo6Var2.a0 = z3;
        evVar.setItemAnimator(null);
        wo6Var2.O(this.r0, this.q0);
        evVar.setVerticalScrollBarEnabled(false);
        evVar.y1();
        f52 f52Var = new f52(this, evVar);
        this.n0 = f52Var;
        evVar.setLayoutManager(f52Var);
        addView(evVar, zdf.e(-1, -1, 51));
        evVar.setOnScrollListener(new g72(this, (byte) 0));
        evVar.setOnItemClickListener(new pm9(this) {
            public final k72 b;

            {
                this.b = this;
            }

            @Override
            public final void d(int i7, View view2) {
                byte b = r4;
                f6c f6cVar2 = f6cVar;
                zw1 zw1Var2 = zw1Var;
                k72 k72Var = this.b;
                switch (b) {
                    case 0:
                        k72Var.n0(zw1Var2, f6cVar2, i7);
                        return;
                    default:
                        k72Var.j0(zw1Var2, f6cVar2, i7);
                        return;
                }
            }
        });
        wo6Var2.P(this.K0);
        addView(ldVar, indexOfChild(evVar), zdf.e(-1, -1, 51));
        bv5 onCreateMapView = ((ewe) a.j()).onCreateMapView(context);
        this.c0 = onCreateMapView;
        pp2 pp2Var = (pp2) onCreateMapView;
        pp2Var.c = new z62(this);
        pp2Var.d = new g21(this, f6cVar, (byte) 24);
        new Thread(new c72(this, onCreateMapView, (byte) 0)).start();
        ImageView imageView3 = new ImageView(context);
        this.m0 = imageView3;
        imageView3.setImageResource(2131231656);
        ldVar.addView(imageView3, zdf.e(28, 48, 49));
        bn9 bn9Var = new bn9(context, f6cVar);
        this.k0 = bn9Var;
        bn9Var.setSections(true);
        bn9Var.setClipToPadding(false);
        bn9Var.setVisibility(8);
        bn9Var.setLayoutManager(new ug6(1, false));
        h72 h72Var2 = new h72(this, context, f6cVar, this.d.S0);
        this.l0 = h72Var2;
        h72Var2.n = new z62(this);
        bn9Var.setItemAnimator(null);
        addView(bn9Var, zdf.e(-1, -1, 51));
        a(bn9Var);
        if (this.d.K4 != null) {
            this.S = new rw6(new y62(this, (byte) 9));
        }
        bn9Var.setOnScrollListener(new g72(this, (byte) 1));
        bn9Var.setOnItemClickListener(new pm9(this) {
            public final k72 b;

            {
                this.b = this;
            }

            @Override
            public final void d(int i7, View view2) {
                byte b = r4;
                f6c f6cVar2 = f6cVar;
                zw1 zw1Var2 = zw1Var;
                k72 k72Var = this.b;
                switch (b) {
                    case 0:
                        k72Var.n0(zw1Var2, f6cVar2, i7);
                        return;
                    default:
                        k72Var.j0(zw1Var2, f6cVar2, i7);
                        return;
                }
            }
        });
        x0();
    }

    private int getBottomInset() {
        g0();
        return cm.X1(0.0f, getDefaultBottomInset(), getMinBottomInset());
    }

    private int getBottomRoom() {
        return this.f - this.h;
    }

    private int getDefaultBottomInset() {
        if (g0()) {
            return cm.M(8.0f) + getBottomRoom();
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

    private jp6 getLocationController() {
        return this.d.n1.getLocationController();
    }

    private int getMapContentHeight() {
        return cm.M(10.0f) + this.L0 + this.b1;
    }

    private int getMapExtraTop() {
        return cm.M(8.0f) + this.d.W.c;
    }

    private ev5 getMapTarget() {
        Location location;
        if (this.G0 && (location = this.D0) != null) {
            return new ev5(location.getLatitude(), this.D0.getLongitude());
        }
        Location location2 = this.C0;
        if (location2 != null) {
            return new ev5(location2.getLatitude(), this.C0.getLongitude());
        }
        return null;
    }

    private ep7 getMessagesController() {
        return this.d.n1.getMessagesController();
    }

    private int getMinBottomInset() {
        if (g0()) {
            return getDefaultBottomInset();
        }
        return Math.min(getBottomRoom(), this.d.W.e);
    }

    private Activity getParentActivity() {
        e eVar;
        d42 d42Var = this.d;
        if (d42Var != null && (eVar = d42Var.n1) != null) {
            return eVar.getParentActivity();
        }
        return null;
    }

    private ztc getUserConfig() {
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
            ev evVar = this.j0;
            co9 N = evVar.N(0);
            if (N != null) {
                View view = N.a;
                int bottom = view.getBottom();
                wo6 wo6Var = this.i0;
                int b = wo6Var.b();
                int i = 1;
                while (true) {
                    if (i < b) {
                        if (wo6Var.d(i) != 11) {
                            co9 N2 = evVar.N(i);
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
                int M = cm.M(66.0f);
                byte b2 = this.J0;
                if (b2 != 1 && b2 != 7 && b2 != 8) {
                    i2 = M;
                } else {
                    i2 = cm.M(66.0f) + M;
                }
            }
            int measuredHeight = (evVar.getMeasuredHeight() - getDefaultBottomInset()) - i2;
            int measuredHeight2 = getMeasuredHeight() + getMapExtraTop();
            int max = Math.max(cm.M(120.0f), measuredHeight - evVar.getPaddingTop());
            if (measuredHeight2 != this.L0 || max != this.K0) {
                this.L0 = measuredHeight2;
                this.K0 = max;
                cm.f3(new y62(this, (byte) 3));
            }
        }
    }

    @Override
    public final void B() {
        this.V = false;
        y0();
    }

    @Override
    public final void G() {
        boolean z;
        d42 d42Var = this.d;
        if (d42Var != null && !d42Var.J) {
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
        bv5 bv5Var = this.c0;
        if (bv5Var != null && this.A0) {
            try {
                ((pp2) bv5Var).A();
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
        this.B0 = false;
        y0();
    }

    @Override
    public final void M(int i, int i2) {
        int i3;
        int i4;
        d42 d42Var = this.d;
        if (!d42Var.k2.Q && d42Var.B2.J() <= cm.M(20.0f)) {
            if (d42Var.l()) {
                i4 = (int) (i2 / 3.5f);
            } else {
                i4 = (i2 / 5) << 1;
            }
            i3 = i4 - cm.M(52.0f);
            if (i3 < 0) {
                i3 = 0;
            }
            d42Var.M = true;
        } else {
            d42Var.M = false;
            i3 = 0;
        }
        this.j0.x1(0, i3, 0, getMinBottomInset());
        this.k0.x1(0, 0, 0, this.f);
    }

    @Override
    public final void N() {
        bv5 bv5Var = this.c0;
        if (bv5Var != null && this.A0) {
            try {
                ((pp2) bv5Var).B();
            } catch (Throwable th) {
                pj4.g(th, true);
            }
        }
        this.B0 = true;
        y0();
    }

    @Override
    public final void R(nz nzVar) {
        this.O0 = nzVar.v;
        s0();
    }

    @Override
    public final void T(r32 r32Var) {
        long j;
        setHeaderTitle(on6.M0(2131745054, null));
        if (((gfa) ((pp2) this.c0).b).getParent() == null) {
            FrameLayout.LayoutParams e = zdf.e(-1, cm.M(10.0f) + this.K0, 51);
            ld ldVar = this.h0;
            ldVar.addView((gfa) ((pp2) this.c0).b, 0, e);
            ldVar.addView(this.g0, 1, zdf.c(-1.0f, -1));
        }
        this.V = true;
        bv5 bv5Var = this.c0;
        if (bv5Var != null && this.A0) {
            try {
                ((pp2) bv5Var).B();
            } catch (Throwable th) {
                pj4.g(th, true);
            }
        }
        this.B0 = true;
        r0();
        y0();
        jb5 jb5Var = this.b0;
        if (jb5Var != null) {
            try {
                jb5Var.k(true);
            } catch (Exception e2) {
                pj4.g(e2, true);
            }
        }
        f0();
        boolean F = this.d.g3.F();
        y62 y62Var = new y62(this, (byte) 1);
        if (F) {
            j = 200;
        } else {
            j = 0;
        }
        cm.g3(y62Var, j);
        this.n0.g1(0, 0);
        w0();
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
        hashSet.add(Integer.valueOf(j6c.u6));
        hashSet.add(Integer.valueOf(j6c.A6));
        hashSet.add(Integer.valueOf(j6c.h5));
        hashSet.add(Integer.valueOf(j6c.U6));
        hashSet.add(Integer.valueOf(j6c.V6));
        hashSet.add(Integer.valueOf(j6c.xi));
        hashSet.add(Integer.valueOf(j6c.Bi));
        hashSet.add(Integer.valueOf(j6c.Xi));
        hashSet.add(Integer.valueOf(j6c.aj));
        hashSet.add(Integer.valueOf(j6c.O7));
        hashSet.add(Integer.valueOf(j6c.N7));
        hashSet.add(Integer.valueOf(j6c.M7));
        hashSet.add(Integer.valueOf(j6c.L7));
        hashSet.add(Integer.valueOf(j6c.K7));
        hashSet.add(Integer.valueOf(j6c.J7));
        hashSet.add(Integer.valueOf(j6c.I7));
        hashSet.add(Integer.valueOf(j6c.D7));
        hashSet.add(Integer.valueOf(j6c.X6));
        hashSet.add(Integer.valueOf(j6c.c6));
    }

    @Override
    public final void b0(jr jrVar) {
        boolean z;
        jrVar.a(this.S0);
        jrVar.d(this.R);
        jrVar.d(this.U);
        TextureView textureView = this.T;
        if (textureView != null && textureView.isAttachedToWindow()) {
            z = true;
        } else {
            z = false;
        }
        jrVar.d(z);
    }

    public final void c0(wu5 wu5Var) {
        Object obj = new Object();
        this.Y0 = obj;
        this.X0 = true;
        jb5 jb5Var = this.b0;
        o97 o97Var = new o97(this, obj);
        lu4 lu4Var = jb5Var.a;
        pl0 pl0Var = ((gb5) wu5Var).a;
        hn4 hn4Var = new hn4(o97Var, (byte) 7);
        lu4Var.getClass();
        try {
            mif.i(pl0Var, "CameraUpdate must not be null.");
            cwe cweVar = (cwe) lu4Var.b;
            ew5 ew5Var = pl0Var.a;
            cvd cvdVar = new cvd(hn4Var);
            Parcel R = cweVar.R();
            u6e.c(R, ew5Var);
            u6e.c(R, cvdVar);
            cweVar.V(R, 6);
        } catch (RemoteException e) {
            hpd.i(e);
        }
    }

    public final void d0() {
        ld ldVar;
        if (this.c0 != null && (ldVar = this.h0) != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ldVar.getLayoutParams();
            if (layoutParams != null) {
                int i = layoutParams.height;
                int i2 = this.L0;
                if (i != i2) {
                    layoutParams.height = i2;
                    ldVar.setLayoutParams(layoutParams);
                }
            }
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ((gfa) ((pp2) this.c0).b).getLayoutParams();
            if (layoutParams2 != null && layoutParams2.height != getMapContentHeight() - this.Z0) {
                layoutParams2.height = getMapContentHeight() - this.Z0;
                ((gfa) ((pp2) this.c0).b).setLayoutParams(layoutParams2);
            }
            this.i0.P(this.K0);
            ev evVar = this.j0;
            co9 N = evVar.N(0);
            if (N != null) {
                View view = N.a;
                if (view.getLayoutParams() != null && view.getLayoutParams().height != this.K0) {
                    view.getLayoutParams().height = this.K0;
                    view.requestLayout();
                }
            }
            f52 f52Var = this.n0;
            f52Var.M = 0;
            f52Var.o1();
            evVar.requestLayout();
            w0();
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = v18.A4;
        wo6 wo6Var = this.i0;
        int i4 = 0;
        if (i == i3) {
            this.r0 = false;
            this.q0 = false;
            t0();
            if (wo6Var != null) {
                wo6Var.O(this.r0, this.q0);
            }
            jb5 jb5Var = this.b0;
            if (jb5Var != null) {
                try {
                    jb5Var.k(true);
                } catch (Exception e) {
                    pj4.g(e, true);
                }
            }
        } else if (i == v18.B4) {
            this.r0 = true;
            this.q0 = false;
            if (wo6Var != null) {
                wo6Var.O(true, false);
            }
        }
        f0();
        if (this.T0) {
            this.d.getClass();
        } else {
            i4 = 8;
        }
        this.Q.setVisibility(i4);
    }

    public final void e0() {
        boolean z;
        t7 t7Var = this.N;
        if (t7Var != null) {
            t7Var.setIconColor(j6c.u0(j6c.dj, this.c));
            this.N.I(j6c.u0(j6c.A8, this.c));
            this.N.O(j6c.u0(j6c.z8, this.c), true);
            this.N.O(j6c.u0(j6c.y8, this.c), false);
        }
        if (this.b0 != null) {
            if (j6c.I.o() || cm.B(j6c.u0(j6c.X5, this.c)) < 0.721f) {
                z = true;
            } else {
                z = false;
            }
            boolean z2 = this.o0;
            if (z) {
                if (!z2) {
                    this.o0 = true;
                    this.b0.i(((ewe) a.j()).loadRawResourceStyle(a.b, 2131624103));
                }
            } else if (z2) {
                this.o0 = false;
                this.b0.i(null);
            }
        }
    }

    @Override
    public final void f(Canvas canvas, RectF rectF) {
        Canvas canvas2;
        gfa gfaVar;
        h(canvas, rectF, this.O, false);
        ld ldVar = this.h0;
        if (ldVar != null && ldVar.getVisibility() == 0 && ldVar.getAlpha() > 0.0f) {
            float x = ldVar.getX();
            float y = ldVar.getY();
            float measuredWidth = x + ldVar.getMeasuredWidth();
            float measuredHeight = (ldVar.getMeasuredHeight() + y) - this.S0;
            if (measuredHeight > y && rectF.intersects(x, y, measuredWidth, measuredHeight)) {
                canvas.save();
                canvas.clipRect(x, y, measuredWidth, measuredHeight);
                int u0 = j6c.u0(j6c.b5, this.c);
                Paint paint = this.W;
                paint.setColor(u0);
                canvas2 = canvas;
                canvas2.drawRect(x, y, measuredWidth, measuredHeight, paint);
                if (!this.R) {
                    bv5 bv5Var = this.c0;
                    if (bv5Var != null) {
                        gfaVar = (gfa) ((pp2) bv5Var).b;
                    } else {
                        gfaVar = null;
                    }
                    if (gfaVar != null && gfaVar.getParent() == ldVar && gfaVar.getVisibility() == 0 && gfaVar.getAlpha() > 0.0f) {
                        TextureView textureView = this.T;
                        if ((textureView != null && textureView.isAttachedToWindow()) || this.U) {
                            h(canvas2, rectF, gfaVar, false);
                        } else if (this.S != null) {
                            float x2 = gfaVar.getX() + x;
                            float y2 = gfaVar.getY() + y;
                            float x3 = gfaVar.getX() + x + gfaVar.getWidth();
                            float y3 = gfaVar.getY() + y + gfaVar.getHeight();
                            RectF rectF2 = this.a0;
                            rectF2.set(x2, y2, x3, y3);
                            this.S.a(canvas2, rectF2, gfaVar.getAlpha());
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
        if (getMeasuredHeight() != 0 && this.c0 != null) {
            int N0 = this.d.N0();
            ev evVar = this.j0;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) evVar.getLayoutParams();
            layoutParams.topMargin = N0;
            evVar.setLayoutParams(layoutParams);
            ld ldVar = this.h0;
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ldVar.getLayoutParams();
            layoutParams2.topMargin = 0;
            layoutParams2.height = this.L0;
            ldVar.setLayoutParams(layoutParams2);
            bn9 bn9Var = this.k0;
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) bn9Var.getLayoutParams();
            layoutParams3.topMargin = N0;
            bn9Var.setLayoutParams(layoutParams3);
            int i = this.K0;
            wo6 wo6Var = this.i0;
            wo6Var.P(i);
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) ((gfa) ((pp2) this.c0).b).getLayoutParams();
            if (layoutParams4 != null) {
                layoutParams4.height = cm.M(10.0f) + this.L0;
                ((gfa) ((pp2) this.c0).b).setLayoutParams(layoutParams4);
            }
            wo6Var.f();
            w0();
        }
    }

    public final boolean g0() {
        x22 x22Var = this.d.E2;
        if (x22Var != null && x22Var.getVisibility() != 8) {
            return true;
        }
        return false;
    }

    @Override
    public int getButtonsHideOffset() {
        return cm.M(56.0f);
    }

    @Override
    public int getCurrentItemTop() {
        ev evVar = this.j0;
        if (evVar.getChildCount() <= 0) {
            return Integer.MAX_VALUE;
        }
        int i = 0;
        lm9 lm9Var = (lm9) evVar.N(0);
        if (lm9Var != null) {
            i = Math.max((int) lm9Var.a.getY(), 0);
        }
        return cm.M(56.0f) + i;
    }

    @Override
    public int getFirstOffset() {
        return cm.M(56.0f) + getListTopPadding();
    }

    @Override
    public int getListTopPadding() {
        return this.j0.getPaddingTop();
    }

    @Override
    public int getSheetTopMoveDelta() {
        return cm.M(11.0f);
    }

    @Override
    public ArrayList<o7c> getThemeDescriptions() {
        EditTextBoldCursor editTextBoldCursor;
        ArrayList<o7c> arrayList = new ArrayList<>();
        l20 l20Var = new l20(this, (byte) 3);
        arrayList.add(new o7c(this.h0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.b5));
        int i = j6c.u5;
        ev evVar = this.j0;
        arrayList.add(new o7c(evVar, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i));
        g3b g3bVar = this.Q;
        if (g3bVar != null) {
            editTextBoldCursor = g3bVar.getSearchField();
        } else {
            editTextBoldCursor = null;
        }
        arrayList.add(new o7c(editTextBoldCursor, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.d5));
        int i2 = j6c.fj;
        ImageView imageView = this.M;
        arrayList.add(new o7c(imageView, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i2));
        int i3 = j6c.gj;
        arrayList.add(new o7c(imageView, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i3));
        int i4 = j6c.dj;
        t7 t7Var = this.N;
        arrayList.add(new o7c(t7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, l20Var, i4));
        arrayList.add(new o7c(t7Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i2));
        arrayList.add(new o7c(t7Var, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i3));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.bj));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.cj));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.hj));
        arrayList.add(new o7c(evVar, 393216, new Class[]{xla.class}, new String[]{"imageView"}, (Drawable[]) null, (n7c) null, j6c.Wi));
        arrayList.add(new o7c(evVar, 393216, new Class[]{xla.class}, new String[]{"imageView"}, (Drawable[]) null, (n7c) null, j6c.Zi));
        arrayList.add(new o7c(evVar, 393248, new Class[]{xla.class}, new String[]{"imageView"}, (Drawable[]) null, (n7c) null, j6c.Vi));
        arrayList.add(new o7c(evVar, 393248, new Class[]{xla.class}, new String[]{"imageView"}, (Drawable[]) null, (n7c) null, j6c.Yi));
        arrayList.add(new o7c(evVar, 196608, new Class[]{kp6.class}, new String[]{"frameLayout"}, (Drawable[]) null, (n7c) null, j6c.zi));
        return arrayList;
    }

    public final void h0(jb5 jb5Var) {
        PackageManager packageManager;
        this.b0 = jb5Var;
        y62 y62Var = new y62(this, (byte) 4);
        lu4 lu4Var = jb5Var.a;
        qa5 qa5Var = new qa5(y62Var, (byte) 5);
        lu4Var.getClass();
        try {
            cwe cweVar = (cwe) lu4Var.b;
            cvd cvdVar = new cvd(qa5Var, (char) 0);
            Parcel R = cweVar.R();
            u6e.c(R, cvdVar);
            cweVar.V(R, 42);
            if (j6c.I.o() || cm.B(j6c.u0(j6c.X5, this.c)) < 0.721f) {
                this.o0 = true;
                this.b0.i(((ewe) a.j()).loadRawResourceStyle(a.b, 2131624103));
            }
            if (this.b0 != null) {
                Location location = new Location("network");
                this.D0 = location;
                location.setLatitude(20.659322d);
                this.D0.setLongitude(-11.40625d);
                try {
                    this.b0.k(true);
                } catch (Exception e) {
                    pj4.g(e, true);
                }
                this.b0.g().P0();
                this.b0.g().Q0();
                this.b0.g().O0();
                this.b0.l(new z62(this));
                jb5 jb5Var2 = this.b0;
                y62 y62Var2 = new y62(this, (byte) 5);
                lu4 lu4Var2 = jb5Var2.a;
                qa5 qa5Var2 = new qa5(y62Var2, (byte) 3);
                lu4Var2.getClass();
                try {
                    cwe cweVar2 = (cwe) lu4Var2.b;
                    cvd cvdVar2 = new cvd(qa5Var2, (byte) 0, false);
                    Parcel R2 = cweVar2.R();
                    u6e.c(R2, cvdVar2);
                    cweVar2.V(R2, 99);
                    jb5 jb5Var3 = this.b0;
                    e72 e72Var = new e72(this, (byte) 1);
                    lu4 lu4Var3 = jb5Var3.a;
                    qa5 qa5Var3 = new qa5(e72Var, (byte) 1);
                    lu4Var3.getClass();
                    try {
                        cwe cweVar3 = (cwe) lu4Var3.b;
                        cvd cvdVar3 = new cvd(qa5Var3, (byte) 0);
                        Parcel R3 = cweVar3.R();
                        u6e.c(R3, cvdVar3);
                        cweVar3.V(R3, 36);
                        this.b0.m(new dz1((byte) 10));
                        t0();
                        cm.g3(new y62(this, (byte) 6), 200L);
                        if (this.p0 && getParentActivity() != null) {
                            this.p0 = false;
                            Activity parentActivity = getParentActivity();
                            if (parentActivity == null || (packageManager = parentActivity.getPackageManager()) == null || packageManager.hasSystemFeature("android.hardware.location.gps")) {
                                try {
                                    if (!((LocationManager) a.b.getSystemService("location")).isProviderEnabled("gps")) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getParentActivity());
                                        int i = j6c.F5;
                                        alertDialog$Builder.l(2131624139, 72, j6c.u0(i, this.c), null);
                                        alertDialog$Builder.m(i, this.c);
                                        alertDialog$Builder.a.X = on6.M0(2131749232, null);
                                        alertDialog$Builder.j(on6.M0(2131751765, null), new z62(this));
                                        alertDialog$Builder.g(on6.M0(2131752564, null), null);
                                        alertDialog$Builder.o();
                                    }
                                } catch (Exception e2) {
                                    pj4.g(e2, true);
                                }
                            } else {
                                return;
                            }
                        }
                        w0();
                    } catch (RemoteException e3) {
                        hpd.i(e3);
                    }
                } catch (RemoteException e4) {
                    hpd.i(e4);
                }
            }
        } catch (RemoteException e5) {
            hpd.i(e5);
        }
    }

    public final void i0(bv5 bv5Var) {
        if (this.c0 != null && getParentActivity() != null) {
            try {
                ((pp2) bv5Var).x();
                ((ewe) a.j()).initializeMaps(a.b);
                ((pp2) this.c0).p(new e72(this, (byte) 0));
                this.A0 = true;
                if (this.B0) {
                    ((pp2) this.c0).B();
                }
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
    }

    @Override
    public final void j(ArrayList arrayList) {
        gfa gfaVar;
        arrayList.add(this.O);
        arrayList.add(this.h0);
        bv5 bv5Var = this.c0;
        if (bv5Var != null) {
            gfaVar = (gfa) ((pp2) bv5Var).b;
        } else {
            gfaVar = null;
        }
        arrayList.add(gfaVar);
        arrayList.add(this.g0);
        arrayList.add(this.m0);
        super.j(arrayList);
        arrayList.add(this.k0);
    }

    public final void j0(zw1 zw1Var, f6c f6cVar, int i) {
        TLRPC.TL_messageMediaVenue H = this.l0.H(i);
        if (H != null) {
            byte b = this.J0;
            d42 d42Var = this.d;
            if (b != 7) {
                d42Var.k2.w(true);
                TLRPC.GeoPoint geoPoint = H.geo;
                v0(geoPoint.lat, geoPoint._long);
            } else if (this.I0 != null) {
                if (zw1Var != null && zw1Var.a8()) {
                    ek.I(getParentActivity(), zw1Var.a(), new d72(this, H, (byte) 0), f6cVar);
                    return;
                }
                this.I0.b(H, this.J0, true, 0, 0L);
                d42Var.V(true);
            }
        }
    }

    @Override
    public final boolean k() {
        return true;
    }

    public final void k0(f6c f6cVar) {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null && parentActivity.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
            ek.A(getParentActivity()).show();
        } else if (this.C0 != null && this.b0 != null) {
            int i = j6c.ej;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            ImageView imageView = this.M;
            m7c.s(imageView, i, f6cVar, mode);
            imageView.setTag(Integer.valueOf(i));
            this.i0.L(null);
            this.G0 = false;
            c0(((ewe) a.j()).newCameraUpdateLatLng(new ev5(this.C0.getLatitude(), this.C0.getLongitude())));
        }
    }

    @Override
    public final boolean l() {
        return true;
    }

    public final void l0(zw1 zw1Var, TLRPC.TL_messageMediaGeo tL_messageMediaGeo, f6c f6cVar, Long l) {
        if (zw1Var != null && zw1Var.a8()) {
            ek.I(getParentActivity(), zw1Var.a(), new df(this, tL_messageMediaGeo, l, (byte) 23), f6cVar);
            return;
        }
        this.I0.b(tL_messageMediaGeo, this.J0, true, 0, l.longValue());
        this.d.V(true);
    }

    public final void m0(zw1 zw1Var, TLRPC.TL_messageMediaVenue tL_messageMediaVenue, f6c f6cVar) {
        if (zw1Var != null && zw1Var.a8()) {
            ek.I(getParentActivity(), zw1Var.a(), new d72(this, tL_messageMediaVenue, (byte) 1), f6cVar);
            return;
        }
        this.I0.b(tL_messageMediaVenue, this.J0, true, 0, 0L);
        this.d.V(true);
    }

    public final void n0(zw1 zw1Var, f6c f6cVar, int i) {
        k72 k72Var;
        zw1 zw1Var2;
        f6c f6cVar2;
        TLRPC.User user;
        TLRPC.TL_messageMediaVenue tL_messageMediaVenue;
        TLRPC.TL_messageMediaVenue tL_messageMediaVenue2;
        wo6 wo6Var = this.i0;
        d42 d42Var = this.d;
        byte b = this.J0;
        if (b == 7) {
            if (i == 1 && (tL_messageMediaVenue2 = wo6Var.Y) != null) {
                this.I0.b(tL_messageMediaVenue2, b, true, 0, 0L);
                d42Var.V(true);
                return;
            } else if (i == 2 && (tL_messageMediaVenue = wo6Var.Z) != null) {
                this.I0.b(tL_messageMediaVenue, b, true, 0, 0L);
                d42Var.V(true);
                return;
            } else {
                k72Var = this;
                zw1Var2 = zw1Var;
                f6cVar2 = f6cVar;
            }
        } else if (i == 1) {
            if (this.I0 != null && this.D0 != null) {
                TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                tL_messageMediaGeo.geo = tL_geoPoint;
                tL_geoPoint.lat = cm.c0(this.D0.getLatitude());
                tL_messageMediaGeo.geo._long = cm.c0(this.D0.getLongitude());
                ek.X(d42Var.Q2, d42Var.j0(), d42Var.e0() + 1, new hw0(this, zw1Var, tL_messageMediaGeo, f6cVar, (byte) 4));
                return;
            } else if (this.r0) {
                ek.A(getParentActivity()).show();
                return;
            } else {
                return;
            }
        } else {
            k72Var = this;
            zw1Var2 = zw1Var;
            f6cVar2 = f6cVar;
            if (i == 2 && b == 1) {
                jp6 locationController = k72Var.getLocationController();
                long j = k72Var.t0;
                if (locationController.i(j)) {
                    k72Var.getLocationController().k(j);
                    d42Var.V(true);
                    return;
                } else if (k72Var.C0 == null && k72Var.r0) {
                    ek.A(k72Var.getParentActivity()).show();
                    return;
                } else if (k72Var.I0 != null && k72Var.getParentActivity() != null && k72Var.C0 != null) {
                    if (gl3.D(j)) {
                        user = d42Var.n1.getMessagesController().X1(Long.valueOf(j));
                    } else {
                        user = null;
                    }
                    ek.B(k72Var.getParentActivity(), false, user, new gh1(k72Var, (byte) 1), k72Var.c).show();
                    return;
                } else {
                    return;
                }
            }
        }
        Object I = wo6Var.I(i);
        if (I instanceof TLRPC.TL_messageMediaVenue) {
            ek.X(d42Var.Q2, d42Var.j0(), d42Var.e0() + 1, new hw0(k72Var, zw1Var2, (TLRPC.TL_messageMediaVenue) I, f6cVar2, (byte) 5));
        }
    }

    public final void o0(Location location) {
        byte b;
        d42 d42Var = this.d;
        if (d42Var != null && d42Var.n1 != null) {
            u0(location);
            wo6 wo6Var = this.i0;
            if (wo6Var != null && (((b = this.J0) == 7 || b == 8) && !this.G0)) {
                wo6Var.L(this.D0);
            }
            getLocationController().n(location, this.s0);
            this.s0 = false;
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

    public final void q0() {
        Activity parentActivity;
        if (this.w0 && (parentActivity = getParentActivity()) != null) {
            this.w0 = false;
            int checkSelfPermission = parentActivity.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION");
            wo6 wo6Var = this.i0;
            d42 d42Var = this.d;
            if (checkSelfPermission != 0) {
                String[] strArr = (!d42Var.S0 || d42Var.B4 == null || Build.VERSION.SDK_INT < 29) ? new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"} : new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_MEDIA_LOCATION"};
                this.q0 = true;
                if (wo6Var != null) {
                    wo6Var.O(this.r0, true);
                }
                parentActivity.requestPermissions(strArr, 2);
            } else if (Build.VERSION.SDK_INT >= 29 && d42Var.S0 && d42Var.B4 != null && parentActivity.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION") != 0) {
                this.q0 = true;
                if (wo6Var != null) {
                    wo6Var.O(this.r0, true);
                }
                parentActivity.requestPermissions(new String[]{"android.permission.ACCESS_MEDIA_LOCATION"}, 211);
            }
        }
    }

    @Override
    public final int r() {
        return 1;
    }

    public final void r0() {
        SurfaceView surfaceView;
        bv5 bv5Var;
        SurfaceView surfaceView2;
        if (this.S != null && this.c0 != null && !this.U) {
            TextureView textureView = this.T;
            if ((textureView == null || !textureView.isAttachedToWindow()) && (((surfaceView = this.S.d) == null || !surfaceView.isAttachedToWindow()) && this.S != null && (bv5Var = this.c0) != null)) {
                gfa gfaVar = (gfa) ((pp2) bv5Var).b;
                TextureView textureView2 = (TextureView) rw6.b(gfaVar, TextureView.class);
                this.T = textureView2;
                if (textureView2 == null) {
                    surfaceView2 = (SurfaceView) rw6.b(gfaVar, SurfaceView.class);
                } else {
                    surfaceView2 = null;
                }
                rw6 rw6Var = this.S;
                if (rw6Var.d != surfaceView2) {
                    rw6Var.d = surfaceView2;
                    rw6Var.c();
                }
                TextureView textureView3 = this.T;
                if (textureView3 != null && textureView3 != null) {
                    TextureView.SurfaceTextureListener surfaceTextureListener = textureView3.getSurfaceTextureListener();
                    if (!(surfaceTextureListener instanceof j72)) {
                        this.T.setSurfaceTextureListener(new j72(this, surfaceTextureListener));
                    }
                }
                if (this.T == null && surfaceView2 == null && this.b0 != null) {
                    this.U = true;
                    o();
                }
                y0();
            }
            TextureView textureView4 = this.T;
            if (textureView4 == null) {
                this.S.c();
            } else if (textureView4 != null) {
                TextureView.SurfaceTextureListener surfaceTextureListener2 = textureView4.getSurfaceTextureListener();
                if (!(surfaceTextureListener2 instanceof j72)) {
                    this.T.setSurfaceTextureListener(new j72(this, surfaceTextureListener2));
                }
            }
        }
    }

    public final void s0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k72.s0():void");
    }

    public void setDelegate(i72 i72Var) {
        this.I0 = i72Var;
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
        w0();
    }

    public final void t0() {
        k72 k72Var;
        d42 d42Var = this.d;
        if (d42Var.S0) {
            if (d42Var.C4 != null) {
                cm.f3(new y62(this, (byte) 2));
                return;
            } else if (!this.r0) {
                File file = d42Var.B4;
                boolean z = d42Var.A4;
                if (file != null) {
                    if (z) {
                        try {
                            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                            mediaMetadataRetriever.setDataSource(file.getAbsolutePath());
                            String extractMetadata = mediaMetadataRetriever.extractMetadata(23);
                            if (extractMetadata != null) {
                                Matcher matcher = Pattern.compile("([+\\-][0-9.]+)([+\\-][0-9.]+)").matcher(extractMetadata);
                                if (matcher.find() && matcher.groupCount() == 2) {
                                    cm.f3(new f1b(this, Double.parseDouble(matcher.group(1)), Double.parseDouble(matcher.group(2)), (byte) 2));
                                    return;
                                }
                            }
                        } catch (NumberFormatException | Exception unused) {
                        }
                    } else {
                        k72Var = this;
                        float[] fArr = new float[2];
                        if (new ExifInterface(file.getAbsolutePath()).getLatLong(fArr)) {
                            cm.f3(new e02(k72Var, fArr, (byte) 18));
                            return;
                        }
                        Location lastLocation = k72Var.getLastLocation();
                        k72Var.C0 = lastLocation;
                        k72Var.u0(lastLocation);
                        return;
                    }
                }
                k72Var = this;
                Location lastLocation2 = k72Var.getLastLocation();
                k72Var.C0 = lastLocation2;
                k72Var.u0(lastLocation2);
                return;
            } else {
                cm.f3(new y62(this, (byte) 8));
                return;
            }
        }
        Location lastLocation3 = getLastLocation();
        this.C0 = lastLocation3;
        u0(lastLocation3);
    }

    public final void u0(Location location) {
        if (location != null) {
            Location location2 = new Location(location);
            this.C0 = location2;
            jb5 jb5Var = this.b0;
            wo6 wo6Var = this.i0;
            if (jb5Var != null) {
                ev5 ev5Var = new ev5(location.getLatitude(), location.getLongitude());
                if (wo6Var != null) {
                    wo6Var.M(this.C0);
                }
                if (!this.G0) {
                    this.D0 = new Location(location);
                    if (this.H0) {
                        c0(((ewe) a.j()).newCameraUpdateLatLng(ev5Var));
                        return;
                    }
                    this.H0 = true;
                    this.b0.h(((ewe) a.j()).newCameraUpdateLatLngZoom(ev5Var, this.b0.e() - 4.0f));
                    return;
                }
                return;
            }
            wo6Var.M(location2);
        }
    }

    @Override
    public final void updateColors() {
        try {
            e0();
        } catch (Exception e) {
            pj4.g(e, true);
        }
        g3b g3bVar = this.Q;
        if (g3bVar != null) {
            try {
                if (g3bVar.getSearchField() != null) {
                    g3bVar.getSearchField().setCursorColor(j6c.u0(j6c.d5, this.c));
                }
            } catch (Exception e2) {
                pj4.g(e2, true);
            }
        }
    }

    public final void v0(double d, double d2) {
        wu5 newCameraUpdateLatLngZoom;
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
            ev5 ev5Var = new ev5(d, d2);
            if (i != 0 && d2 != 0.0d) {
                newCameraUpdateLatLngZoom = ((ewe) a.j()).newCameraUpdateLatLngZoom(ev5Var, this.b0.e() - 4.0f);
            } else {
                newCameraUpdateLatLngZoom = ((ewe) a.j()).newCameraUpdateLatLngZoom(ev5Var, this.b0.f());
            }
            this.d0 = newCameraUpdateLatLngZoom;
            this.b0.h(newCameraUpdateLatLngZoom);
            wo6 wo6Var = this.i0;
            if (i != 0 && d2 != 0.0d) {
                wo6Var.L(this.D0);
            } else {
                wo6Var.M(this.C0);
            }
            wo6Var.H();
            this.j0.C0(0, 1, null);
            this.F0 = true;
            if (i != 0 && d2 != 0.0d) {
                this.G0 = true;
            }
        }
    }

    @Override
    public final void w() {
        v18.e().n(this, v18.A4);
        v18.e().n(this, v18.B4);
        this.R = true;
        ld ldVar = this.h0;
        if (ldVar != null) {
            ldVar.invalidate();
        }
        rw6 rw6Var = this.S;
        if (rw6Var != null) {
            rw6Var.i = true;
            rw6Var.g = false;
            rw6Var.f();
            rw6Var.d = null;
            rw6Var.e = null;
            rw6Var.f = null;
            this.S = null;
        }
        TextureView textureView = this.T;
        if (textureView != null && (textureView.getSurfaceTextureListener() instanceof j72)) {
            TextureView textureView2 = this.T;
            textureView2.setSurfaceTextureListener(((j72) textureView2.getSurfaceTextureListener()).a);
        }
        this.T = null;
        this.V = false;
        try {
            jb5 jb5Var = this.b0;
            if (jb5Var != null) {
                jb5Var.k(false);
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
        bv5 bv5Var = this.c0;
        d42 d42Var = this.d;
        if (bv5Var != null) {
            ((gfa) ((pp2) bv5Var).b).setTranslationY((-d42Var.b.getHeight()) * 3);
        }
        try {
            bv5 bv5Var2 = this.c0;
            if (bv5Var2 != null) {
                ((pp2) bv5Var2).A();
            }
        } catch (Exception unused) {
        }
        try {
            bv5 bv5Var3 = this.c0;
            if (bv5Var3 != null) {
                ((pp2) bv5Var3).y();
                this.c0 = null;
            }
        } catch (Exception unused2) {
        }
        wo6 wo6Var = this.i0;
        if (wo6Var != null) {
            wo6Var.F();
        }
        h72 h72Var = this.l0;
        if (h72Var != null) {
            h72Var.F();
        }
        d42Var.k2.w(true);
        d42Var.k2.C().removeView(this.Q);
    }

    public final void w0() {
        ld ldVar;
        if (this.c0 != null && (ldVar = this.h0) != null) {
            ev evVar = this.j0;
            co9 N = evVar.N(0);
            if (N != null) {
                N.a.getTop();
            } else {
                ldVar.getMeasuredHeight();
            }
            int i = this.M0;
            if (i < 0) {
                int M = cm.M(66.0f);
                byte b = this.J0;
                if (b != 1 && b != 7 && b != 8) {
                    i = M;
                } else {
                    i = cm.M(66.0f) + M;
                }
            }
            int measuredHeight = (evVar.getMeasuredHeight() - getBottomInset()) - i;
            this.N0 = measuredHeight;
            if (N != null) {
                int bottom = measuredHeight - N.a.getBottom();
                int childCount = evVar.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = evVar.getChildAt(i2);
                    if (RecyclerView.U(childAt) > 0) {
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
        boolean z = this.x0;
        LinearLayout linearLayout = this.O;
        if (z) {
            boolean z2 = this.z0;
            bn9 bn9Var = this.k0;
            if (z2) {
                bn9Var.setEmptyView(null);
                linearLayout.setVisibility(8);
                return;
            }
            bn9Var.setEmptyView(linearLayout);
            return;
        }
        linearLayout.setVisibility(8);
    }

    public final void y0() {
        bv5 bv5Var;
        boolean z;
        ld ldVar;
        rw6 rw6Var = this.S;
        if (rw6Var != null && (bv5Var = this.c0) != null) {
            gfa gfaVar = (gfa) ((pp2) bv5Var).b;
            if (this.T == null && !this.U && this.V && this.B0 && !this.R && (ldVar = this.h0) != null && b95.f().a && ldVar.getVisibility() == 0 && gfaVar.getParent() != null && gfaVar.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (rw6Var.g != z) {
                rw6Var.g = z;
                if (z) {
                    rw6Var.c();
                } else {
                    rw6Var.f();
                }
            }
        }
    }
}
