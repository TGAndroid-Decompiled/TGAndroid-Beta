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
public final class d62 extends l22 implements ptb, as7 {
    public Location A0;
    public int B0;
    public boolean C0;
    public boolean D0;
    public boolean E0;
    public b62 F0;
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
    public final ira N;
    public int N0;
    public boolean O;
    public int O0;
    public ko6 P;
    public int P0;
    public TextureView Q;
    public boolean Q0;
    public boolean R;
    public float R0;
    public boolean S;
    public final ft1 S0;
    public final Paint T;
    public int T0;
    public final RectF U;
    public boolean U0;
    public i45 V;
    public Object V0;
    public tn5 W;
    public int W0;
    public SurfaceView X0;
    public int Y0;
    public int Z0;
    public on5 a0;
    public int a1;
    public float b0;
    public boolean c0;
    public final View d0;
    public final hd e0;
    public final xg6 f0;
    public final su g0;
    public final mc9 h0;
    public final a62 i0;
    public final ImageView j0;
    public final z32 k0;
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

    public d62(x22 x22Var, Context context, final stb stbVar, boolean z) {
        super(x22Var, stbVar, context);
        cw1 cw1Var;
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
        int M = pl.M(120.0f);
        this.H0 = M;
        this.I0 = M;
        this.J0 = -1;
        this.K0 = Integer.MAX_VALUE;
        this.L0 = 1.0f;
        this.M0 = new int[2];
        this.O0 = Integer.MAX_VALUE;
        this.R0 = -1.0f;
        this.S0 = new ft1(this, (byte) 2);
        this.Z0 = -1;
        this.a1 = -1;
        pl.b0();
        x22 x22Var2 = this.d;
        e eVar = x22Var2.k1;
        if (eVar instanceof cw1) {
            cw1Var = (cw1) eVar;
        } else {
            cw1Var = null;
        }
        long k0 = x22Var2.k0();
        this.q0 = k0;
        if (this.d.P0) {
            this.G0 = (byte) 7;
            i = 7;
        } else if (z && cw1Var != null && cw1Var.h == null && !cw1Var.W7() && !mhc.D(cw1Var.i())) {
            this.G0 = (byte) 1;
            i = 1;
        } else {
            this.G0 = (byte) 0;
            i = 0;
        }
        es7.e().b(this, es7.y4);
        es7.e().b(this, es7.z4);
        this.v0 = false;
        this.u0 = false;
        this.w0 = false;
        xg6 xg6Var = this.f0;
        if (xg6Var != null) {
            xg6Var.F();
        }
        a62 a62Var = this.i0;
        if (a62Var != null) {
            a62Var.F();
        }
        if (getParentActivity() != null && getParentActivity().checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.o0 = z2;
        ira a = this.d.h2.C().a(0, 2131232506);
        a.N();
        a.E0 = new p20(this, (byte) 3);
        this.N = a;
        a.setVisibility(8);
        a.setSearchFieldHint(qf6.M0(2131745549, null));
        a.setContentDescription(qf6.M0(2131745549, null));
        EditTextBoldCursor searchField = a.getSearchField();
        int i2 = wtb.j5;
        uub.X(searchField, i2, stbVar);
        uub.v(searchField, i2, stbVar);
        uub.D(searchField, wtb.Me, stbVar);
        new FrameLayout.LayoutParams(-1, pl.M(21.0f)).gravity = 83;
        hd hdVar = new hd((byte) 10, context, this);
        this.e0 = hdVar;
        hdVar.setWillNotDraw(false);
        View view = new View(context);
        this.d0 = view;
        view.setBackgroundDrawable(new zb1(wtb.B0().o()));
        final cw1 cw1Var2 = cw1Var;
        r7 r7Var = new r7(context, null, 0, wtb.v0(wtb.lj, this.c), false, stbVar);
        this.K = r7Var;
        r7Var.setClickable(true);
        r7Var.setSubMenuOpenSide(2);
        r7Var.setAdditionalXOffset(pl.M(10.0f));
        r7Var.setAdditionalYOffset(-pl.M(10.0f));
        r7Var.d(2, 2131232221, null, qf6.M0(2131748433, null), true, false, stbVar);
        r7Var.d(3, 2131232357, null, qf6.M0(2131745661, null), true, false, stbVar);
        r7Var.d(4, 2131232192, null, qf6.M0(2131749021, null), true, false, stbVar);
        r7Var.setContentDescription(qf6.M0(2131754834, null));
        int M2 = pl.M(40.0f);
        int i3 = wtb.nj;
        int v0 = wtb.v0(i3, this.c);
        int i4 = wtb.oj;
        fg0 h0 = wtb.h0(M2, v0, wtb.v0(i4, this.c));
        d5f.a(r7Var);
        r7Var.setTranslationZ(pl.M(2.0f));
        gj gjVar = aoc.a;
        r7Var.setOutlineProvider(gjVar);
        qub M3 = uub.M(i3);
        qub M4 = uub.M(i4);
        r7Var.setBackground(h0);
        uub.j(r7Var, h0, M3, M4, stbVar);
        r7Var.setIcon(2131232222);
        hdVar.addView(r7Var, sye.d(40, 40.0f, 53, 0.0f, 12.0f, 12.0f, 0.0f));
        r7Var.setOnClickListener(new s91(this, (byte) 11));
        r7Var.setDelegate(new t52(this));
        ImageView imageView = new ImageView(context);
        this.J = imageView;
        fg0 h02 = wtb.h0(pl.M(40.0f), wtb.v0(i3, this.c), wtb.v0(i4, this.c));
        d5f.a(imageView);
        imageView.setTranslationZ(pl.M(2.0f));
        imageView.setOutlineProvider(gjVar);
        qub M5 = uub.M(i3);
        qub M6 = uub.M(i4);
        imageView.setBackground(h02);
        uub.j(imageView, h02, M5, M6, stbVar);
        imageView.setImageResource(2131232113);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i5 = wtb.mj;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        uub.s(imageView, i5, stbVar, mode);
        imageView.setTag(Integer.valueOf(i5));
        imageView.setContentDescription(qf6.M0(2131754826, null));
        hdVar.addView(imageView, sye.d(40, 40.0f, 85, 0.0f, 0.0f, 12.0f, 12.0f));
        imageView.setOnClickListener(new sc1(this, stbVar, (byte) 11));
        LinearLayout linearLayout = new LinearLayout(context);
        this.L = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(0, pl.M(160.0f), 0, 0);
        linearLayout.setVisibility(8);
        addView(linearLayout, sye.c(-1.0f, -1));
        linearLayout.setOnTouchListener(new e12((byte) 2));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(2131231647);
        uub.s(imageView2, wtb.W5, stbVar, mode);
        linearLayout.addView(imageView2, sye.o(-2, -2));
        TextView textView = new TextView(context);
        int i6 = wtb.X5;
        uub.X(textView, i6, stbVar);
        textView.setGravity(17);
        textView.setTypeface(pl.o());
        zt2.q(17.0f, 1, 2131747897, textView, null);
        TextView m = op8.m(linearLayout, textView, sye.t(-2, -2, 17, 0, 11, 0, 0), context);
        this.M = m;
        uub.X(m, i6, stbVar);
        m.setGravity(17);
        m.setTextSize(1, 15.0f);
        m.setPadding(pl.M(40.0f), 0, pl.M(40.0f), 0);
        linearLayout.addView(m, sye.t(-2, -2, 17, 0, 6, 0, 0));
        su suVar = new su(this, context, stbVar, (byte) 9);
        this.g0 = suVar;
        setBlur3Capture(suVar);
        this.n = true;
        suVar.setClipToPadding(false);
        xg6 xg6Var2 = new xg6(context, i, k0, true, stbVar, this.d.P0, false, false);
        this.f0 = xg6Var2;
        suVar.setAdapter(xg6Var2);
        x22 x22Var3 = this.d;
        if (x22Var3 != null && (x22Var3.I0 || x22Var3.Q0)) {
            z3 = true;
        } else {
            z3 = false;
        }
        xg6Var2.X = z3;
        suVar.setItemAnimator(null);
        xg6Var2.O(this.o0, this.n0);
        suVar.setVerticalScrollBarEnabled(false);
        suVar.y1();
        z32 z32Var = new z32(this, suVar);
        this.k0 = z32Var;
        suVar.setLayoutManager(z32Var);
        addView(suVar, sye.e(-1, -1, 51));
        suVar.setOnScrollListener(new z52(this, (byte) 0));
        suVar.setOnItemClickListener(new ac9(this) {
            public final d62 b;

            {
                this.b = this;
            }

            @Override
            public final void c(int i7, View view2) {
                byte b = r4;
                stb stbVar2 = stbVar;
                cw1 cw1Var3 = cw1Var2;
                d62 d62Var = this.b;
                switch (b) {
                    case 0:
                        d62Var.n0(cw1Var3, stbVar2, i7);
                        return;
                    default:
                        d62Var.j0(cw1Var3, stbVar2, i7);
                        return;
                }
            }
        });
        xg6Var2.P(this.H0);
        addView(hdVar, indexOfChild(suVar), sye.e(-1, -1, 51));
        tn5 onCreateMapView = ((qaf) a.j()).onCreateMapView(context);
        this.W = onCreateMapView;
        sn2 sn2Var = (sn2) onCreateMapView;
        sn2Var.c = new t52(this);
        sn2Var.d = new g11(this, stbVar, (byte) 24);
        new Thread(new v52(this, onCreateMapView, (byte) 0)).start();
        ImageView imageView3 = new ImageView(context);
        this.j0 = imageView3;
        imageView3.setImageResource(2131231654);
        hdVar.addView(imageView3, sye.e(28, 48, 49));
        mc9 mc9Var = new mc9(context, stbVar);
        this.h0 = mc9Var;
        mc9Var.setSections(true);
        mc9Var.setClipToPadding(false);
        mc9Var.setVisibility(8);
        mc9Var.setLayoutManager(new w86(1, false));
        a62 a62Var2 = new a62(this, context, stbVar, this.d.P0);
        this.i0 = a62Var2;
        a62Var2.n = new t52(this);
        mc9Var.setItemAnimator(null);
        addView(mc9Var, sye.e(-1, -1, 51));
        a(mc9Var);
        if (this.d.H4 != null) {
            this.P = new ko6(new s52(this, (byte) 9));
        }
        mc9Var.setOnScrollListener(new z52(this, (byte) 1));
        mc9Var.setOnItemClickListener(new ac9(this) {
            public final d62 b;

            {
                this.b = this;
            }

            @Override
            public final void c(int i7, View view2) {
                byte b = r4;
                stb stbVar2 = stbVar;
                cw1 cw1Var3 = cw1Var2;
                d62 d62Var = this.b;
                switch (b) {
                    case 0:
                        d62Var.n0(cw1Var3, stbVar2, i7);
                        return;
                    default:
                        d62Var.j0(cw1Var3, stbVar2, i7);
                        return;
                }
            }
        });
        x0();
    }

    private int getBottomInset() {
        g0();
        return pl.W1(0.0f, getDefaultBottomInset(), getMinBottomInset());
    }

    private int getBottomRoom() {
        return this.f - this.h;
    }

    private int getDefaultBottomInset() {
        if (g0()) {
            return pl.M(8.0f) + getBottomRoom();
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

    private kh6 getLocationController() {
        return this.d.k1.getLocationController();
    }

    private int getMapContentHeight() {
        return pl.M(10.0f) + this.I0 + this.Y0;
    }

    private int getMapExtraTop() {
        return pl.M(8.0f) + this.d.T.c;
    }

    private wn5 getMapTarget() {
        Location location;
        if (this.D0 && (location = this.A0) != null) {
            return new wn5(location.getLatitude(), this.A0.getLongitude());
        }
        Location location2 = this.z0;
        if (location2 != null) {
            return new wn5(location2.getLatitude(), this.z0.getLongitude());
        }
        return null;
    }

    private ah7 getMessagesController() {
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
        x22 x22Var = this.d;
        if (x22Var != null && (eVar = x22Var.k1) != null) {
            return eVar.getParentActivity();
        }
        return null;
    }

    private ygc getUserConfig() {
        return this.d.k1.getUserConfig();
    }

    @Override
    public final void A() {
        this.S = false;
        y0();
    }

    @Override
    public final void H() {
        boolean z;
        x22 x22Var = this.d;
        if (x22Var != null && !x22Var.G) {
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
        tn5 tn5Var = this.W;
        if (tn5Var != null && this.x0) {
            try {
                ((sn2) tn5Var).z();
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
        this.y0 = false;
        y0();
    }

    @Override
    public final void N(int i, int i2) {
        int i3;
        int i4;
        x22 x22Var = this.d;
        if (!x22Var.h2.N && x22Var.y2.R() <= pl.M(20.0f)) {
            if (x22Var.l()) {
                i4 = (int) (i2 / 3.5f);
            } else {
                i4 = (i2 / 5) << 1;
            }
            i3 = i4 - pl.M(52.0f);
            if (i3 < 0) {
                i3 = 0;
            }
            x22Var.J = true;
        } else {
            x22Var.J = false;
            i3 = 0;
        }
        this.g0.x1(0, i3, 0, getMinBottomInset());
        this.h0.x1(0, 0, 0, this.f);
    }

    @Override
    public final void O() {
        tn5 tn5Var = this.W;
        if (tn5Var != null && this.x0) {
            try {
                ((sn2) tn5Var).A();
            } catch (Throwable th) {
                ve4.g(th, true);
            }
        }
        this.y0 = true;
        y0();
    }

    @Override
    public final void R(yy yyVar) {
        this.L0 = yyVar.v;
        s0();
    }

    @Override
    public final void T(l22 l22Var) {
        long j;
        setHeaderTitle(qf6.M0(2131745169, null));
        if (((fu) ((sn2) this.W).b).getParent() == null) {
            FrameLayout.LayoutParams e = sye.e(-1, pl.M(10.0f) + this.H0, 51);
            hd hdVar = this.e0;
            hdVar.addView((fu) ((sn2) this.W).b, 0, e);
            hdVar.addView(this.d0, 1, sye.c(-1.0f, -1));
        }
        this.S = true;
        tn5 tn5Var = this.W;
        if (tn5Var != null && this.x0) {
            try {
                ((sn2) tn5Var).A();
            } catch (Throwable th) {
                ve4.g(th, true);
            }
        }
        this.y0 = true;
        r0();
        y0();
        i45 i45Var = this.V;
        if (i45Var != null) {
            try {
                i45Var.k(true);
            } catch (Exception e2) {
                ve4.g(e2, true);
            }
        }
        f0();
        boolean x = this.d.d3.x();
        s52 s52Var = new s52(this, (byte) 1);
        if (x) {
            j = 200;
        } else {
            j = 0;
        }
        pl.f3(s52Var, j);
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
        hashSet.add(Integer.valueOf(wtb.A6));
        hashSet.add(Integer.valueOf(wtb.G6));
        hashSet.add(Integer.valueOf(wtb.n5));
        hashSet.add(Integer.valueOf(wtb.a7));
        hashSet.add(Integer.valueOf(wtb.b7));
        hashSet.add(Integer.valueOf(wtb.Fi));
        hashSet.add(Integer.valueOf(wtb.Ji));
        hashSet.add(Integer.valueOf(wtb.fj));
        hashSet.add(Integer.valueOf(wtb.ij));
        hashSet.add(Integer.valueOf(wtb.U7));
        hashSet.add(Integer.valueOf(wtb.T7));
        hashSet.add(Integer.valueOf(wtb.S7));
        hashSet.add(Integer.valueOf(wtb.R7));
        hashSet.add(Integer.valueOf(wtb.Q7));
        hashSet.add(Integer.valueOf(wtb.P7));
        hashSet.add(Integer.valueOf(wtb.O7));
        hashSet.add(Integer.valueOf(wtb.J7));
        hashSet.add(Integer.valueOf(wtb.d7));
        hashSet.add(Integer.valueOf(wtb.i6));
    }

    @Override
    public final void b0(vq vqVar) {
        boolean z;
        vqVar.a(this.P0);
        vqVar.d(this.O);
        vqVar.d(this.R);
        TextureView textureView = this.Q;
        if (textureView != null && textureView.isAttachedToWindow()) {
            z = true;
        } else {
            z = false;
        }
        vqVar.d(z);
    }

    public final void c0(on5 on5Var) {
        Object obj = new Object();
        this.V0 = obj;
        this.U0 = true;
        i45 i45Var = this.V;
        bj2 bj2Var = new bj2(this, obj, false, (byte) 15);
        up4 up4Var = i45Var.a;
        vu2 vu2Var = ((f45) on5Var).a;
        do4 do4Var = new do4(bj2Var, (byte) 5);
        up4Var.getClass();
        try {
            u2f.i(vu2Var, "CameraUpdate must not be null.");
            ihe iheVar = (ihe) up4Var.b;
            bgd bgdVar = new bgd(do4Var);
            Parcel R = iheVar.R();
            bsd.c(R, (wo5) vu2Var.a);
            bsd.c(R, bgdVar);
            iheVar.V(R, 6);
        } catch (RemoteException e) {
            h7d.k(e);
        }
    }

    public final void d0() {
        hd hdVar;
        if (this.W != null && (hdVar = this.e0) != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) hdVar.getLayoutParams();
            if (layoutParams != null) {
                int i = layoutParams.height;
                int i2 = this.I0;
                if (i != i2) {
                    layoutParams.height = i2;
                    hdVar.setLayoutParams(layoutParams);
                }
            }
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ((fu) ((sn2) this.W).b).getLayoutParams();
            if (layoutParams2 != null && layoutParams2.height != getMapContentHeight() - this.W0) {
                layoutParams2.height = getMapContentHeight() - this.W0;
                ((fu) ((sn2) this.W).b).setLayoutParams(layoutParams2);
            }
            this.f0.P(this.H0);
            su suVar = this.g0;
            pd9 L = suVar.L(0);
            if (L != null) {
                View view = L.a;
                if (view.getLayoutParams() != null && view.getLayoutParams().height != this.H0) {
                    view.getLayoutParams().height = this.H0;
                    view.requestLayout();
                }
            }
            z32 z32Var = this.k0;
            z32Var.M = 0;
            z32Var.o1();
            suVar.requestLayout();
            w0();
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = es7.y4;
        xg6 xg6Var = this.f0;
        int i4 = 0;
        if (i == i3) {
            this.o0 = false;
            this.n0 = false;
            t0();
            if (xg6Var != null) {
                xg6Var.O(this.o0, this.n0);
            }
            i45 i45Var = this.V;
            if (i45Var != null) {
                try {
                    i45Var.k(true);
                } catch (Exception e) {
                    ve4.g(e, true);
                }
            }
        } else if (i == es7.z4) {
            this.o0 = true;
            this.n0 = false;
            if (xg6Var != null) {
                xg6Var.O(true, false);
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
            r7Var.setIconColor(wtb.v0(wtb.lj, this.c));
            this.K.I(wtb.v0(wtb.G8, this.c));
            this.K.O(wtb.v0(wtb.F8, this.c), true);
            this.K.O(wtb.v0(wtb.E8, this.c), false);
        }
        if (this.V != null) {
            if (wtb.I.o() || pl.B(wtb.v0(wtb.d6, this.c)) < 0.721f) {
                z = true;
            } else {
                z = false;
            }
            boolean z2 = this.l0;
            if (z) {
                if (!z2) {
                    this.l0 = true;
                    this.V.i(((qaf) a.j()).loadRawResourceStyle(a.b, 2131624086));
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
        fu fuVar;
        h(canvas, rectF, this.L, false);
        hd hdVar = this.e0;
        if (hdVar != null && hdVar.getVisibility() == 0 && hdVar.getAlpha() > 0.0f) {
            float x = hdVar.getX();
            float y = hdVar.getY();
            float measuredWidth = x + hdVar.getMeasuredWidth();
            float measuredHeight = (hdVar.getMeasuredHeight() + y) - this.P0;
            if (measuredHeight > y && rectF.intersects(x, y, measuredWidth, measuredHeight)) {
                canvas.save();
                canvas.clipRect(x, y, measuredWidth, measuredHeight);
                int v0 = wtb.v0(wtb.h5, this.c);
                Paint paint = this.T;
                paint.setColor(v0);
                canvas2 = canvas;
                canvas2.drawRect(x, y, measuredWidth, measuredHeight, paint);
                if (!this.O) {
                    tn5 tn5Var = this.W;
                    if (tn5Var != null) {
                        fuVar = (fu) ((sn2) tn5Var).b;
                    } else {
                        fuVar = null;
                    }
                    if (fuVar != null && fuVar.getParent() == hdVar && fuVar.getVisibility() == 0 && fuVar.getAlpha() > 0.0f) {
                        TextureView textureView = this.Q;
                        if ((textureView != null && textureView.isAttachedToWindow()) || this.R) {
                            h(canvas2, rectF, fuVar, false);
                        } else if (this.P != null) {
                            float x2 = fuVar.getX() + x;
                            float y2 = fuVar.getY() + y;
                            float x3 = fuVar.getX() + x + fuVar.getWidth();
                            float y3 = fuVar.getY() + y + fuVar.getHeight();
                            RectF rectF2 = this.U;
                            rectF2.set(x2, y2, x3, y3);
                            this.P.a(canvas2, rectF2, fuVar.getAlpha());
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
            su suVar = this.g0;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) suVar.getLayoutParams();
            layoutParams.topMargin = N0;
            suVar.setLayoutParams(layoutParams);
            hd hdVar = this.e0;
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) hdVar.getLayoutParams();
            layoutParams2.topMargin = 0;
            layoutParams2.height = this.I0;
            hdVar.setLayoutParams(layoutParams2);
            mc9 mc9Var = this.h0;
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) mc9Var.getLayoutParams();
            layoutParams3.topMargin = N0;
            mc9Var.setLayoutParams(layoutParams3);
            int i = this.H0;
            xg6 xg6Var = this.f0;
            xg6Var.P(i);
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) ((fu) ((sn2) this.W).b).getLayoutParams();
            if (layoutParams4 != null) {
                layoutParams4.height = pl.M(10.0f) + this.I0;
                ((fu) ((sn2) this.W).b).setLayoutParams(layoutParams4);
            }
            xg6Var.f();
            w0();
        }
    }

    public final boolean g0() {
        r12 r12Var = this.d.B2;
        if (r12Var != null && r12Var.getVisibility() != 8) {
            return true;
        }
        return false;
    }

    @Override
    public int getButtonsHideOffset() {
        return pl.M(56.0f);
    }

    @Override
    public int getCurrentItemTop() {
        su suVar = this.g0;
        if (suVar.getChildCount() <= 0) {
            return Integer.MAX_VALUE;
        }
        int i = 0;
        wb9 wb9Var = (wb9) suVar.L(0);
        if (wb9Var != null) {
            i = Math.max((int) wb9Var.a.getY(), 0);
        }
        return pl.M(56.0f) + i;
    }

    @Override
    public int getFirstOffset() {
        return pl.M(56.0f) + getListTopPadding();
    }

    @Override
    public int getListTopPadding() {
        return this.g0.getPaddingTop();
    }

    @Override
    public int getSheetTopMoveDelta() {
        return pl.M(11.0f);
    }

    @Override
    public ArrayList<wub> getThemeDescriptions() {
        EditTextBoldCursor editTextBoldCursor;
        ArrayList<wub> arrayList = new ArrayList<>();
        s10 s10Var = new s10(this, (byte) 3);
        arrayList.add(new wub(this.e0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.h5));
        int i = wtb.A5;
        su suVar = this.g0;
        arrayList.add(new wub(suVar, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i));
        ira iraVar = this.N;
        if (iraVar != null) {
            editTextBoldCursor = iraVar.getSearchField();
        } else {
            editTextBoldCursor = null;
        }
        arrayList.add(new wub(editTextBoldCursor, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.j5));
        int i2 = wtb.nj;
        ImageView imageView = this.J;
        arrayList.add(new wub(imageView, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i2));
        int i3 = wtb.oj;
        arrayList.add(new wub(imageView, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i3));
        int i4 = wtb.lj;
        r7 r7Var = this.K;
        arrayList.add(new wub(r7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, s10Var, i4));
        arrayList.add(new wub(r7Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i2));
        arrayList.add(new wub(r7Var, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i3));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.jj));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.kj));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.pj));
        arrayList.add(new wub(suVar, 393216, new Class[]{maa.class}, new String[]{"imageView"}, (Drawable[]) null, (vub) null, wtb.ej));
        arrayList.add(new wub(suVar, 393216, new Class[]{maa.class}, new String[]{"imageView"}, (Drawable[]) null, (vub) null, wtb.hj));
        arrayList.add(new wub(suVar, 393248, new Class[]{maa.class}, new String[]{"imageView"}, (Drawable[]) null, (vub) null, wtb.dj));
        arrayList.add(new wub(suVar, 393248, new Class[]{maa.class}, new String[]{"imageView"}, (Drawable[]) null, (vub) null, wtb.gj));
        arrayList.add(new wub(suVar, 196608, new Class[]{lh6.class}, new String[]{"frameLayout"}, (Drawable[]) null, (vub) null, wtb.Hi));
        return arrayList;
    }

    public final void h0(i45 i45Var) {
        PackageManager packageManager;
        this.V = i45Var;
        s52 s52Var = new s52(this, (byte) 4);
        up4 up4Var = i45Var.a;
        p35 p35Var = new p35(s52Var, (byte) 5);
        up4Var.getClass();
        try {
            ihe iheVar = (ihe) up4Var.b;
            bgd bgdVar = new bgd(p35Var, (char) 0);
            Parcel R = iheVar.R();
            bsd.c(R, bgdVar);
            iheVar.V(R, 42);
            if (wtb.I.o() || pl.B(wtb.v0(wtb.d6, this.c)) < 0.721f) {
                this.l0 = true;
                this.V.i(((qaf) a.j()).loadRawResourceStyle(a.b, 2131624086));
            }
            if (this.V != null) {
                Location location = new Location("network");
                this.A0 = location;
                location.setLatitude(20.659322d);
                this.A0.setLongitude(-11.40625d);
                try {
                    this.V.k(true);
                } catch (Exception e) {
                    ve4.g(e, true);
                }
                this.V.g().h0();
                this.V.g().i0();
                this.V.g().g0();
                this.V.l(new t52(this));
                i45 i45Var2 = this.V;
                s52 s52Var2 = new s52(this, (byte) 5);
                up4 up4Var2 = i45Var2.a;
                p35 p35Var2 = new p35(s52Var2, (byte) 3);
                up4Var2.getClass();
                try {
                    ihe iheVar2 = (ihe) up4Var2.b;
                    bgd bgdVar2 = new bgd(p35Var2, (byte) 0, false);
                    Parcel R2 = iheVar2.R();
                    bsd.c(R2, bgdVar2);
                    iheVar2.V(R2, 99);
                    i45 i45Var3 = this.V;
                    x52 x52Var = new x52(this, (byte) 1);
                    up4 up4Var3 = i45Var3.a;
                    p35 p35Var3 = new p35(x52Var, (byte) 1);
                    up4Var3.getClass();
                    try {
                        ihe iheVar3 = (ihe) up4Var3.b;
                        bgd bgdVar3 = new bgd(p35Var3, (byte) 0);
                        Parcel R3 = iheVar3.R();
                        bsd.c(R3, bgdVar3);
                        iheVar3.V(R3, 36);
                        this.V.m(new l32((byte) 7));
                        t0();
                        pl.f3(new s52(this, (byte) 6), 200L);
                        if (this.m0 && getParentActivity() != null) {
                            this.m0 = false;
                            Activity parentActivity = getParentActivity();
                            if (parentActivity == null || (packageManager = parentActivity.getPackageManager()) == null || packageManager.hasSystemFeature("android.hardware.location.gps")) {
                                try {
                                    if (!((LocationManager) a.b.getSystemService("location")).isProviderEnabled("gps")) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getParentActivity());
                                        int i = wtb.L5;
                                        alertDialog$Builder.l(2131624122, 72, wtb.v0(i, this.c), null);
                                        alertDialog$Builder.m(i, this.c);
                                        alertDialog$Builder.a.U = qf6.M0(2131749293, null);
                                        alertDialog$Builder.j(qf6.M0(2131751763, null), new t52(this));
                                        alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                                        alertDialog$Builder.o();
                                    }
                                } catch (Exception e2) {
                                    ve4.g(e2, true);
                                }
                            } else {
                                return;
                            }
                        }
                        w0();
                    } catch (RemoteException e3) {
                        h7d.k(e3);
                    }
                } catch (RemoteException e4) {
                    h7d.k(e4);
                }
            }
        } catch (RemoteException e5) {
            h7d.k(e5);
        }
    }

    public final void i0(tn5 tn5Var) {
        if (this.W != null && getParentActivity() != null) {
            try {
                ((sn2) tn5Var).w();
                ((qaf) a.j()).initializeMaps(a.b);
                ((sn2) this.W).p(new x52(this, (byte) 0));
                this.x0 = true;
                if (this.y0) {
                    ((sn2) this.W).A();
                }
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
    }

    @Override
    public final void j(ArrayList arrayList) {
        fu fuVar;
        arrayList.add(this.L);
        arrayList.add(this.e0);
        tn5 tn5Var = this.W;
        if (tn5Var != null) {
            fuVar = (fu) ((sn2) tn5Var).b;
        } else {
            fuVar = null;
        }
        arrayList.add(fuVar);
        arrayList.add(this.d0);
        arrayList.add(this.j0);
        super.j(arrayList);
        arrayList.add(this.h0);
    }

    public final void j0(cw1 cw1Var, stb stbVar, int i) {
        TLRPC.TL_messageMediaVenue H = this.i0.H(i);
        if (H != null) {
            byte b = this.G0;
            x22 x22Var = this.d;
            if (b != 7) {
                x22Var.h2.w(true);
                TLRPC.GeoPoint geoPoint = H.geo;
                v0(geoPoint.lat, geoPoint._long);
            } else if (this.F0 != null) {
                if (cw1Var != null && cw1Var.W7()) {
                    rj.I(getParentActivity(), cw1Var.a(), new w52(this, H, (byte) 0), stbVar);
                    return;
                }
                this.F0.b(H, this.G0, true, 0, 0L);
                x22Var.W(true);
            }
        }
    }

    @Override
    public final boolean k() {
        return true;
    }

    public final void k0(stb stbVar) {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null && parentActivity.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
            rj.A(getParentActivity()).show();
        } else if (this.z0 != null && this.V != null) {
            int i = wtb.mj;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            ImageView imageView = this.J;
            uub.s(imageView, i, stbVar, mode);
            imageView.setTag(Integer.valueOf(i));
            this.f0.L(null);
            this.D0 = false;
            c0(((qaf) a.j()).newCameraUpdateLatLng(new wn5(this.z0.getLatitude(), this.z0.getLongitude())));
        }
    }

    @Override
    public final boolean l() {
        return true;
    }

    public final void l0(cw1 cw1Var, TLRPC.TL_messageMediaGeo tL_messageMediaGeo, stb stbVar, Long l) {
        if (cw1Var != null && cw1Var.W7()) {
            rj.I(getParentActivity(), cw1Var.a(), new qe(this, tL_messageMediaGeo, l, (byte) 23), stbVar);
            return;
        }
        this.F0.b(tL_messageMediaGeo, this.G0, true, 0, l.longValue());
        this.d.W(true);
    }

    public final void m0(cw1 cw1Var, TLRPC.TL_messageMediaVenue tL_messageMediaVenue, stb stbVar) {
        if (cw1Var != null && cw1Var.W7()) {
            rj.I(getParentActivity(), cw1Var.a(), new w52(this, tL_messageMediaVenue, (byte) 1), stbVar);
            return;
        }
        this.F0.b(tL_messageMediaVenue, this.G0, true, 0, 0L);
        this.d.W(true);
    }

    public final void n0(cw1 cw1Var, stb stbVar, int i) {
        d62 d62Var;
        cw1 cw1Var2;
        stb stbVar2;
        TLRPC.User user;
        TLRPC.TL_messageMediaVenue tL_messageMediaVenue;
        TLRPC.TL_messageMediaVenue tL_messageMediaVenue2;
        xg6 xg6Var = this.f0;
        x22 x22Var = this.d;
        byte b = this.G0;
        if (b == 7) {
            if (i == 1 && (tL_messageMediaVenue2 = xg6Var.V) != null) {
                this.F0.b(tL_messageMediaVenue2, b, true, 0, 0L);
                x22Var.W(true);
                return;
            } else if (i == 2 && (tL_messageMediaVenue = xg6Var.W) != null) {
                this.F0.b(tL_messageMediaVenue, b, true, 0, 0L);
                x22Var.W(true);
                return;
            } else {
                d62Var = this;
                cw1Var2 = cw1Var;
                stbVar2 = stbVar;
            }
        } else if (i == 1) {
            if (this.F0 != null && this.A0 != null) {
                TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                tL_messageMediaGeo.geo = tL_geoPoint;
                tL_geoPoint.lat = pl.c0(this.A0.getLatitude());
                tL_messageMediaGeo.geo._long = pl.c0(this.A0.getLongitude());
                rj.X(x22Var.N2, x22Var.k0(), x22Var.f0() + 1, new jv0(this, cw1Var, tL_messageMediaGeo, stbVar, (byte) 4));
                return;
            } else if (this.o0) {
                rj.A(getParentActivity()).show();
                return;
            } else {
                return;
            }
        } else {
            d62Var = this;
            cw1Var2 = cw1Var;
            stbVar2 = stbVar;
            if (i == 2 && b == 1) {
                kh6 locationController = d62Var.getLocationController();
                long j = d62Var.q0;
                if (locationController.i(j)) {
                    d62Var.getLocationController().k(j);
                    x22Var.W(true);
                    return;
                } else if (d62Var.z0 == null && d62Var.o0) {
                    rj.A(d62Var.getParentActivity()).show();
                    return;
                } else if (d62Var.F0 != null && d62Var.getParentActivity() != null && d62Var.z0 != null) {
                    if (vh3.D(j)) {
                        user = x22Var.k1.getMessagesController().X1(Long.valueOf(j));
                    } else {
                        user = null;
                    }
                    rj.B(d62Var.getParentActivity(), false, user, new bg1(d62Var, (byte) 1), d62Var.c).show();
                    return;
                } else {
                    return;
                }
            }
        }
        Object I = xg6Var.I(i);
        if (I instanceof TLRPC.TL_messageMediaVenue) {
            rj.X(x22Var.N2, x22Var.k0(), x22Var.f0() + 1, new jv0(d62Var, cw1Var2, (TLRPC.TL_messageMediaVenue) I, stbVar2, (byte) 5));
        }
    }

    public final void o0(Location location) {
        byte b;
        x22 x22Var = this.d;
        if (x22Var != null && x22Var.k1 != null) {
            u0(location);
            xg6 xg6Var = this.f0;
            if (xg6Var != null && (((b = this.G0) == 7 || b == 8) && !this.D0)) {
                xg6Var.L(this.A0);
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
            xg6 xg6Var = this.f0;
            x22 x22Var = this.d;
            if (checkSelfPermission != 0) {
                String[] strArr = (!x22Var.P0 || x22Var.y4 == null || Build.VERSION.SDK_INT < 29) ? new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"} : new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_MEDIA_LOCATION"};
                this.n0 = true;
                if (xg6Var != null) {
                    xg6Var.O(this.o0, true);
                }
                parentActivity.requestPermissions(strArr, 2);
            } else if (Build.VERSION.SDK_INT >= 29 && x22Var.P0 && x22Var.y4 != null && parentActivity.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION") != 0) {
                this.n0 = true;
                if (xg6Var != null) {
                    xg6Var.O(this.o0, true);
                }
                parentActivity.requestPermissions(new String[]{"android.permission.ACCESS_MEDIA_LOCATION"}, 211);
            }
        }
    }

    public final void r0() {
        SurfaceView surfaceView;
        tn5 tn5Var;
        SurfaceView surfaceView2;
        if (this.P != null && this.W != null && !this.R) {
            TextureView textureView = this.Q;
            if ((textureView == null || !textureView.isAttachedToWindow()) && (((surfaceView = this.P.d) == null || !surfaceView.isAttachedToWindow()) && this.P != null && (tn5Var = this.W) != null)) {
                fu fuVar = (fu) ((sn2) tn5Var).b;
                TextureView textureView2 = (TextureView) ko6.b(fuVar, TextureView.class);
                this.Q = textureView2;
                if (textureView2 == null) {
                    surfaceView2 = (SurfaceView) ko6.b(fuVar, SurfaceView.class);
                } else {
                    surfaceView2 = null;
                }
                ko6 ko6Var = this.P;
                if (ko6Var.d != surfaceView2) {
                    ko6Var.d = surfaceView2;
                    ko6Var.c();
                }
                TextureView textureView3 = this.Q;
                if (textureView3 != null && textureView3 != null) {
                    TextureView.SurfaceTextureListener surfaceTextureListener = textureView3.getSurfaceTextureListener();
                    if (!(surfaceTextureListener instanceof c62)) {
                        this.Q.setSurfaceTextureListener(new c62(this, surfaceTextureListener));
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
                if (!(surfaceTextureListener2 instanceof c62)) {
                    this.Q.setSurfaceTextureListener(new c62(this, surfaceTextureListener2));
                }
            }
        }
    }

    public final void s0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d62.s0():void");
    }

    public void setDelegate(b62 b62Var) {
        this.F0 = b62Var;
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
        w0();
    }

    public final void t0() {
        d62 d62Var;
        x22 x22Var = this.d;
        if (x22Var.P0) {
            if (x22Var.z4 != null) {
                pl.e3(new s52(this, (byte) 2));
                return;
            } else if (!this.o0) {
                File file = x22Var.y4;
                boolean z = x22Var.x4;
                if (file != null) {
                    if (z) {
                        try {
                            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                            mediaMetadataRetriever.setDataSource(file.getAbsolutePath());
                            String extractMetadata = mediaMetadataRetriever.extractMetadata(23);
                            if (extractMetadata != null) {
                                Matcher matcher = Pattern.compile("([+\\-][0-9.]+)([+\\-][0-9.]+)").matcher(extractMetadata);
                                if (matcher.find() && matcher.groupCount() == 2) {
                                    pl.e3(new opa(this, Double.parseDouble(matcher.group(1)), Double.parseDouble(matcher.group(2)), (byte) 2));
                                    return;
                                }
                            }
                        } catch (NumberFormatException | Exception unused) {
                        }
                    } else {
                        d62Var = this;
                        float[] fArr = new float[2];
                        if (new ExifInterface(file.getAbsolutePath()).getLatLong(fArr)) {
                            pl.e3(new gz1(d62Var, fArr, (byte) 18));
                            return;
                        }
                        Location lastLocation = d62Var.getLastLocation();
                        d62Var.z0 = lastLocation;
                        d62Var.u0(lastLocation);
                        return;
                    }
                }
                d62Var = this;
                Location lastLocation2 = d62Var.getLastLocation();
                d62Var.z0 = lastLocation2;
                d62Var.u0(lastLocation2);
                return;
            } else {
                pl.e3(new s52(this, (byte) 8));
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
            i45 i45Var = this.V;
            xg6 xg6Var = this.f0;
            if (i45Var != null) {
                wn5 wn5Var = new wn5(location.getLatitude(), location.getLongitude());
                if (xg6Var != null) {
                    xg6Var.M(this.z0);
                }
                if (!this.D0) {
                    this.A0 = new Location(location);
                    if (this.E0) {
                        c0(((qaf) a.j()).newCameraUpdateLatLng(wn5Var));
                        return;
                    }
                    this.E0 = true;
                    this.V.h(((qaf) a.j()).newCameraUpdateLatLngZoom(wn5Var, this.V.e() - 4.0f));
                    return;
                }
                return;
            }
            xg6Var.M(location2);
        }
    }

    @Override
    public final void updateColors() {
        try {
            e0();
        } catch (Exception e) {
            ve4.g(e, true);
        }
        ira iraVar = this.N;
        if (iraVar != null) {
            try {
                if (iraVar.getSearchField() != null) {
                    iraVar.getSearchField().setCursorColor(wtb.v0(wtb.j5, this.c));
                }
            } catch (Exception e2) {
                ve4.g(e2, true);
            }
        }
    }

    @Override
    public final void v() {
        es7.e().n(this, es7.y4);
        es7.e().n(this, es7.z4);
        this.O = true;
        hd hdVar = this.e0;
        if (hdVar != null) {
            hdVar.invalidate();
        }
        ko6 ko6Var = this.P;
        if (ko6Var != null) {
            ko6Var.i = true;
            ko6Var.g = false;
            ko6Var.f();
            ko6Var.d = null;
            ko6Var.e = null;
            ko6Var.f = null;
            this.P = null;
        }
        TextureView textureView = this.Q;
        if (textureView != null && (textureView.getSurfaceTextureListener() instanceof c62)) {
            TextureView textureView2 = this.Q;
            textureView2.setSurfaceTextureListener(((c62) textureView2.getSurfaceTextureListener()).a);
        }
        this.Q = null;
        this.S = false;
        try {
            i45 i45Var = this.V;
            if (i45Var != null) {
                i45Var.k(false);
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
        tn5 tn5Var = this.W;
        x22 x22Var = this.d;
        if (tn5Var != null) {
            ((fu) ((sn2) tn5Var).b).setTranslationY((-x22Var.b.getHeight()) * 3);
        }
        try {
            tn5 tn5Var2 = this.W;
            if (tn5Var2 != null) {
                ((sn2) tn5Var2).z();
            }
        } catch (Exception unused) {
        }
        try {
            tn5 tn5Var3 = this.W;
            if (tn5Var3 != null) {
                ((sn2) tn5Var3).y();
                this.W = null;
            }
        } catch (Exception unused2) {
        }
        xg6 xg6Var = this.f0;
        if (xg6Var != null) {
            xg6Var.F();
        }
        a62 a62Var = this.i0;
        if (a62Var != null) {
            a62Var.F();
        }
        x22Var.h2.w(true);
        x22Var.h2.C().removeView(this.N);
    }

    public final void v0(double d, double d2) {
        on5 newCameraUpdateLatLngZoom;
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
            wn5 wn5Var = new wn5(d, d2);
            if (i != 0 && d2 != 0.0d) {
                newCameraUpdateLatLngZoom = ((qaf) a.j()).newCameraUpdateLatLngZoom(wn5Var, this.V.e() - 4.0f);
            } else {
                newCameraUpdateLatLngZoom = ((qaf) a.j()).newCameraUpdateLatLngZoom(wn5Var, this.V.f());
            }
            this.a0 = newCameraUpdateLatLngZoom;
            this.V.h(newCameraUpdateLatLngZoom);
            xg6 xg6Var = this.f0;
            if (i != 0 && d2 != 0.0d) {
                xg6Var.L(this.A0);
            } else {
                xg6Var.M(this.z0);
            }
            xg6Var.H();
            this.g0.A0(0, 1, null);
            this.C0 = true;
            if (i != 0 && d2 != 0.0d) {
                this.D0 = true;
            }
        }
    }

    @Override
    public final boolean w() {
        v();
        return false;
    }

    public final void w0() {
        hd hdVar;
        if (this.W != null && (hdVar = this.e0) != null) {
            su suVar = this.g0;
            pd9 L = suVar.L(0);
            if (L != null) {
                L.a.getTop();
            } else {
                hdVar.getMeasuredHeight();
            }
            int i = this.J0;
            if (i < 0) {
                int M = pl.M(66.0f);
                byte b = this.G0;
                if (b != 1 && b != 7 && b != 8) {
                    i = M;
                } else {
                    i = pl.M(66.0f) + M;
                }
            }
            int measuredHeight = (suVar.getMeasuredHeight() - getBottomInset()) - i;
            this.K0 = measuredHeight;
            if (L != null) {
                int bottom = measuredHeight - L.a.getBottom();
                int childCount = suVar.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = suVar.getChildAt(i2);
                    if (RecyclerView.S(childAt) > 0) {
                        childAt.setTranslationY(bottom);
                    }
                }
            }
            s0();
        }
    }

    public final void x0() {
        boolean z = this.u0;
        LinearLayout linearLayout = this.L;
        if (z) {
            boolean z2 = this.w0;
            mc9 mc9Var = this.h0;
            if (z2) {
                mc9Var.setEmptyView(null);
                linearLayout.setVisibility(8);
                return;
            }
            mc9Var.setEmptyView(linearLayout);
            return;
        }
        linearLayout.setVisibility(8);
    }

    public final void y0() {
        tn5 tn5Var;
        boolean z;
        hd hdVar;
        ko6 ko6Var = this.P;
        if (ko6Var != null && (tn5Var = this.W) != null) {
            fu fuVar = (fu) ((sn2) tn5Var).b;
            if (this.Q == null && !this.R && this.S && this.y0 && !this.O && (hdVar = this.e0) != null && f25.f().a && hdVar.getVisibility() == 0 && fuVar.getParent() != null && fuVar.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (ko6Var.g != z) {
                ko6Var.g = z;
                if (z) {
                    ko6Var.c();
                } else {
                    ko6Var.f();
                }
            }
        }
    }

    @Override
    public final void z(boolean z) {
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

    public final void z0() {
        if (this.W != null && this.e0 != null && getMeasuredHeight() != 0) {
            su suVar = this.g0;
            pd9 L = suVar.L(0);
            if (L != null) {
                View view = L.a;
                int bottom = view.getBottom();
                xg6 xg6Var = this.f0;
                int b = xg6Var.b();
                int i = 1;
                while (true) {
                    if (i < b) {
                        if (xg6Var.d(i) != 11) {
                            pd9 L2 = suVar.L(i);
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
                int M = pl.M(66.0f);
                byte b2 = this.G0;
                if (b2 != 1 && b2 != 7 && b2 != 8) {
                    i2 = M;
                } else {
                    i2 = pl.M(66.0f) + M;
                }
            }
            int measuredHeight = (suVar.getMeasuredHeight() - getDefaultBottomInset()) - i2;
            int measuredHeight2 = getMeasuredHeight() + getMapExtraTop();
            int max = Math.max(pl.M(120.0f), measuredHeight - suVar.getPaddingTop());
            if (measuredHeight2 != this.I0 || max != this.H0) {
                this.I0 = measuredHeight2;
                this.H0 = max;
                pl.e3(new s52(this, (byte) 3));
            }
        }
    }
}
