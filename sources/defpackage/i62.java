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
public final class i62 extends p22 implements bwb, nu7 {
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
    public final xta N;
    public int N0;
    public boolean O;
    public int O0;
    public gq6 P;
    public int P0;
    public TextureView Q;
    public boolean Q0;
    public boolean R;
    public float R0;
    public boolean S;
    public final md S0;
    public final Paint T;
    public int T0;
    public final RectF U;
    public boolean U0;
    public a65 V;
    public Object V0;
    public jp5 W;
    public int W0;
    public SurfaceView X0;
    public int Y0;
    public int Z0;
    public ep5 a0;
    public int a1;
    public float b0;
    public boolean c0;
    public final View d0;
    public final jd e0;
    public final qi6 f0;
    public final bv g0;
    public final ye9 h0;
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

    public i62(b32 b32Var, Context context, final ewb ewbVar, boolean z) {
        super(b32Var, ewbVar, context);
        final hw1 hw1Var;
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
        int M = am.M(120.0f);
        this.H0 = M;
        this.I0 = M;
        this.J0 = -1;
        this.K0 = Integer.MAX_VALUE;
        this.L0 = 1.0f;
        this.M0 = new int[2];
        this.O0 = Integer.MAX_VALUE;
        this.R0 = -1.0f;
        this.S0 = new md(this, (byte) 4);
        this.Z0 = -1;
        this.a1 = -1;
        am.b0();
        b32 b32Var2 = this.d;
        e eVar = b32Var2.k1;
        if (eVar instanceof hw1) {
            hw1Var = (hw1) eVar;
        } else {
            hw1Var = null;
        }
        long k0 = b32Var2.k0();
        this.q0 = k0;
        if (this.d.P0) {
            this.G0 = (byte) 7;
            i = 7;
        } else if (z && hw1Var != null && hw1Var.h == null && !hw1Var.X7() && !rjc.D(hw1Var.i())) {
            this.G0 = (byte) 1;
            i = 1;
        } else {
            this.G0 = (byte) 0;
            i = 0;
        }
        ru7.e().b(this, ru7.A4);
        ru7.e().b(this, ru7.B4);
        this.v0 = false;
        this.u0 = false;
        this.w0 = false;
        qi6 qi6Var = this.f0;
        if (qi6Var != null) {
            qi6Var.F();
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
        xta a = this.d.h2.D().a(0, 2131232512);
        a.N();
        a.E0 = new y20(this, (byte) 3);
        this.N = a;
        a.setVisibility(8);
        a.setSearchFieldHint(jh6.M0(2131745492, null));
        a.setContentDescription(jh6.M0(2131745492, null));
        EditTextBoldCursor searchField = a.getSearchField();
        int i2 = jwb.j5;
        hxb.X(searchField, i2, ewbVar);
        hxb.v(searchField, i2, ewbVar);
        hxb.D(searchField, jwb.Me, ewbVar);
        new FrameLayout.LayoutParams(-1, am.M(21.0f)).gravity = 83;
        jd jdVar = new jd((byte) 10, context, this);
        this.e0 = jdVar;
        jdVar.setWillNotDraw(false);
        View view = new View(context);
        this.d0 = view;
        view.setBackgroundDrawable(new jc1(jwb.C0().o()));
        t7 t7Var = new t7(context, null, 0, jwb.w0(jwb.jj, this.c), false, ewbVar);
        this.K = t7Var;
        t7Var.setClickable(true);
        t7Var.setSubMenuOpenSide(2);
        t7Var.setAdditionalXOffset(am.M(10.0f));
        t7Var.setAdditionalYOffset(-am.M(10.0f));
        t7Var.d(2, 2131232223, null, jh6.M0(2131748417, null), true, false, ewbVar);
        t7Var.d(3, 2131232359, null, jh6.M0(2131745604, null), true, false, ewbVar);
        t7Var.d(4, 2131232194, null, jh6.M0(2131749005, null), true, false, ewbVar);
        t7Var.setContentDescription(jh6.M0(2131754834, null));
        int M2 = am.M(40.0f);
        int i3 = jwb.lj;
        int w0 = jwb.w0(i3, this.c);
        int i4 = jwb.mj;
        pg0 h0 = jwb.h0(M2, w0, jwb.w0(i4, this.c));
        n7f.a(t7Var);
        t7Var.setTranslationZ(am.M(2.0f));
        rj rjVar = gqc.a;
        t7Var.setOutlineProvider(rjVar);
        dxb M3 = hxb.M(i3);
        dxb M4 = hxb.M(i4);
        t7Var.setBackground(h0);
        hxb.j(t7Var, h0, M3, M4, ewbVar);
        t7Var.setIcon(2131232224);
        jdVar.addView(t7Var, b1f.d(40, 40.0f, 53, 0.0f, 12.0f, 12.0f, 0.0f));
        t7Var.setOnClickListener(new u81(this, (byte) 12));
        t7Var.setDelegate(new x52(this));
        ImageView imageView = new ImageView(context);
        this.J = imageView;
        pg0 h02 = jwb.h0(am.M(40.0f), jwb.w0(i3, this.c), jwb.w0(i4, this.c));
        n7f.a(imageView);
        imageView.setTranslationZ(am.M(2.0f));
        imageView.setOutlineProvider(rjVar);
        dxb M5 = hxb.M(i3);
        dxb M6 = hxb.M(i4);
        imageView.setBackground(h02);
        hxb.j(imageView, h02, M5, M6, ewbVar);
        imageView.setImageResource(2131232115);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i5 = jwb.kj;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        hxb.s(imageView, i5, ewbVar, mode);
        imageView.setTag(Integer.valueOf(i5));
        imageView.setContentDescription(jh6.M0(2131754826, null));
        jdVar.addView(imageView, b1f.d(40, 40.0f, 85, 0.0f, 0.0f, 12.0f, 12.0f));
        imageView.setOnClickListener(new cd1(this, ewbVar, (byte) 11));
        LinearLayout linearLayout = new LinearLayout(context);
        this.L = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(0, am.M(160.0f), 0, 0);
        linearLayout.setVisibility(8);
        addView(linearLayout, b1f.c(-1.0f, -1));
        linearLayout.setOnTouchListener(new y52((byte) 0));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(2131231647);
        hxb.s(imageView2, jwb.W5, ewbVar, mode);
        linearLayout.addView(imageView2, b1f.o(-2, -2));
        TextView textView = new TextView(context);
        int i6 = jwb.X5;
        hxb.X(textView, i6, ewbVar);
        textView.setGravity(17);
        textView.setTypeface(am.o());
        ku2.q(17.0f, 1, 2131747841, textView, null);
        TextView m = zr8.m(linearLayout, textView, b1f.t(-2, -2, 17, 0, 11, 0, 0), context);
        this.M = m;
        hxb.X(m, i6, ewbVar);
        m.setGravity(17);
        m.setTextSize(1, 15.0f);
        m.setPadding(am.M(40.0f), 0, am.M(40.0f), 0);
        linearLayout.addView(m, b1f.t(-2, -2, 17, 0, 6, 0, 0));
        bv bvVar = new bv(this, context, ewbVar, (byte) 9);
        this.g0 = bvVar;
        setBlur3Capture(bvVar);
        this.n = true;
        bvVar.setClipToPadding(false);
        qi6 qi6Var2 = new qi6(context, i, k0, true, ewbVar, this.d.P0, false, false);
        this.f0 = qi6Var2;
        bvVar.setAdapter(qi6Var2);
        b32 b32Var3 = this.d;
        if (b32Var3 != null && (b32Var3.I0 || b32Var3.Q0)) {
            z3 = true;
        } else {
            z3 = false;
        }
        qi6Var2.X = z3;
        bvVar.setItemAnimator(null);
        qi6Var2.O(this.o0, this.n0);
        bvVar.setVerticalScrollBarEnabled(false);
        bvVar.y1();
        d42 d42Var = new d42(this, bvVar);
        this.k0 = d42Var;
        bvVar.setLayoutManager(d42Var);
        addView(bvVar, b1f.e(-1, -1, 51));
        bvVar.setOnScrollListener(new e62(this, (byte) 0));
        bvVar.setOnItemClickListener(new me9(this) {
            public final i62 b;

            {
                this.b = this;
            }

            @Override
            public final void d(int i7, View view2) {
                byte b = r4;
                ewb ewbVar2 = ewbVar;
                hw1 hw1Var2 = hw1Var;
                i62 i62Var = this.b;
                switch (b) {
                    case 0:
                        i62Var.n0(hw1Var2, ewbVar2, i7);
                        return;
                    default:
                        i62Var.j0(hw1Var2, ewbVar2, i7);
                        return;
                }
            }
        });
        qi6Var2.P(this.H0);
        addView(jdVar, indexOfChild(bvVar), b1f.e(-1, -1, 51));
        jp5 onCreateMapView = ((wcf) a.j()).onCreateMapView(context);
        this.W = onCreateMapView;
        ao2 ao2Var = (ao2) onCreateMapView;
        ao2Var.c = new x52(this);
        ao2Var.d = new q11(this, ewbVar, (byte) 24);
        new Thread(new a62(this, onCreateMapView, (byte) 0)).start();
        ImageView imageView3 = new ImageView(context);
        this.j0 = imageView3;
        imageView3.setImageResource(2131231654);
        jdVar.addView(imageView3, b1f.e(28, 48, 49));
        ye9 ye9Var = new ye9(context, ewbVar);
        this.h0 = ye9Var;
        ye9Var.setSections(true);
        ye9Var.setClipToPadding(false);
        ye9Var.setVisibility(8);
        ye9Var.setLayoutManager(new pa6(1, false));
        f62 f62Var2 = new f62(this, context, ewbVar, this.d.P0);
        this.i0 = f62Var2;
        f62Var2.n = new x52(this);
        ye9Var.setItemAnimator(null);
        addView(ye9Var, b1f.e(-1, -1, 51));
        a(ye9Var);
        if (this.d.H4 != null) {
            this.P = new gq6(new w52(this, (byte) 9));
        }
        ye9Var.setOnScrollListener(new e62(this, (byte) 1));
        ye9Var.setOnItemClickListener(new me9(this) {
            public final i62 b;

            {
                this.b = this;
            }

            @Override
            public final void d(int i7, View view2) {
                byte b = r4;
                ewb ewbVar2 = ewbVar;
                hw1 hw1Var2 = hw1Var;
                i62 i62Var = this.b;
                switch (b) {
                    case 0:
                        i62Var.n0(hw1Var2, ewbVar2, i7);
                        return;
                    default:
                        i62Var.j0(hw1Var2, ewbVar2, i7);
                        return;
                }
            }
        });
        x0();
    }

    private int getBottomInset() {
        g0();
        return am.X1(0.0f, getDefaultBottomInset(), getMinBottomInset());
    }

    private int getBottomRoom() {
        return this.f - this.h;
    }

    private int getDefaultBottomInset() {
        if (g0()) {
            return am.M(8.0f) + getBottomRoom();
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

    private dj6 getLocationController() {
        return this.d.k1.getLocationController();
    }

    private int getMapContentHeight() {
        return am.M(10.0f) + this.I0 + this.Y0;
    }

    private int getMapExtraTop() {
        return am.M(8.0f) + this.d.T.c;
    }

    private mp5 getMapTarget() {
        Location location;
        if (this.D0 && (location = this.A0) != null) {
            return new mp5(location.getLatitude(), this.A0.getLongitude());
        }
        Location location2 = this.z0;
        if (location2 != null) {
            return new mp5(location2.getLatitude(), this.z0.getLongitude());
        }
        return null;
    }

    private li7 getMessagesController() {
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
        b32 b32Var = this.d;
        if (b32Var != null && (eVar = b32Var.k1) != null) {
            return eVar.getParentActivity();
        }
        return null;
    }

    private djc getUserConfig() {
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
    public final void G() {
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
    public final void H(boolean z) {
        if (z) {
            this.f0.U = false;
        }
    }

    @Override
    public final void L() {
        jp5 jp5Var = this.W;
        if (jp5Var != null && this.x0) {
            try {
                ((ao2) jp5Var).A();
            } catch (Exception e) {
                lf4.g(e, true);
            }
        }
        this.y0 = false;
        y0();
    }

    @Override
    public final void N(int i, int i2) {
        int i3;
        int i4;
        b32 b32Var = this.d;
        if (!b32Var.h2.N && b32Var.y2.J() <= am.M(20.0f)) {
            if (b32Var.l()) {
                i4 = (int) (i2 / 3.5f);
            } else {
                i4 = (i2 / 5) << 1;
            }
            i3 = i4 - am.M(52.0f);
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
    public final void O() {
        jp5 jp5Var = this.W;
        if (jp5Var != null && this.x0) {
            try {
                ((ao2) jp5Var).B();
            } catch (Throwable th) {
                lf4.g(th, true);
            }
        }
        this.y0 = true;
        y0();
    }

    @Override
    public final void R(hz hzVar) {
        this.L0 = hzVar.v;
        s0();
    }

    @Override
    public final void T(p22 p22Var) {
        long j;
        setHeaderTitle(jh6.M0(2131745106, null));
        if (((f6a) ((ao2) this.W).b).getParent() == null) {
            FrameLayout.LayoutParams e = b1f.e(-1, am.M(10.0f) + this.H0, 51);
            jd jdVar = this.e0;
            jdVar.addView((f6a) ((ao2) this.W).b, 0, e);
            jdVar.addView(this.d0, 1, b1f.c(-1.0f, -1));
        }
        this.S = true;
        jp5 jp5Var = this.W;
        if (jp5Var != null && this.x0) {
            try {
                ((ao2) jp5Var).B();
            } catch (Throwable th) {
                lf4.g(th, true);
            }
        }
        this.y0 = true;
        r0();
        y0();
        a65 a65Var = this.V;
        if (a65Var != null) {
            try {
                a65Var.k(true);
            } catch (Exception e2) {
                lf4.g(e2, true);
            }
        }
        f0();
        boolean w = this.d.d3.w();
        w52 w52Var = new w52(this, (byte) 1);
        if (w) {
            j = 200;
        } else {
            j = 0;
        }
        am.g3(w52Var, j);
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
        hashSet.add(Integer.valueOf(jwb.A6));
        hashSet.add(Integer.valueOf(jwb.G6));
        hashSet.add(Integer.valueOf(jwb.n5));
        hashSet.add(Integer.valueOf(jwb.a7));
        hashSet.add(Integer.valueOf(jwb.b7));
        hashSet.add(Integer.valueOf(jwb.Di));
        hashSet.add(Integer.valueOf(jwb.Hi));
        hashSet.add(Integer.valueOf(jwb.dj));
        hashSet.add(Integer.valueOf(jwb.gj));
        hashSet.add(Integer.valueOf(jwb.U7));
        hashSet.add(Integer.valueOf(jwb.T7));
        hashSet.add(Integer.valueOf(jwb.S7));
        hashSet.add(Integer.valueOf(jwb.R7));
        hashSet.add(Integer.valueOf(jwb.Q7));
        hashSet.add(Integer.valueOf(jwb.P7));
        hashSet.add(Integer.valueOf(jwb.O7));
        hashSet.add(Integer.valueOf(jwb.J7));
        hashSet.add(Integer.valueOf(jwb.d7));
        hashSet.add(Integer.valueOf(jwb.i6));
    }

    @Override
    public final void b0(hr hrVar) {
        boolean z;
        hrVar.a(this.P0);
        hrVar.d(this.O);
        hrVar.d(this.R);
        TextureView textureView = this.Q;
        if (textureView != null && textureView.isAttachedToWindow()) {
            z = true;
        } else {
            z = false;
        }
        hrVar.d(z);
    }

    public final void c0(ep5 ep5Var) {
        Object obj = new Object();
        this.V0 = obj;
        this.U0 = true;
        a65 a65Var = this.V;
        jj2 jj2Var = new jj2(this, obj, false, (byte) 14);
        it4 it4Var = a65Var.a;
        el0 el0Var = ((x55) ep5Var).a;
        dd3 dd3Var = new dd3(jj2Var, (byte) 11);
        it4Var.getClass();
        try {
            f5f.i(el0Var, "CameraUpdate must not be null.");
            pje pjeVar = (pje) it4Var.b;
            mq5 mq5Var = el0Var.a;
            hid hidVar = new hid(dd3Var);
            Parcel R = pjeVar.R();
            iud.c(R, mq5Var);
            iud.c(R, hidVar);
            pjeVar.V(R, 6);
        } catch (RemoteException e) {
            t8d.j(e);
        }
    }

    public final void d0() {
        jd jdVar;
        if (this.W != null && (jdVar = this.e0) != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) jdVar.getLayoutParams();
            if (layoutParams != null) {
                int i = layoutParams.height;
                int i2 = this.I0;
                if (i != i2) {
                    layoutParams.height = i2;
                    jdVar.setLayoutParams(layoutParams);
                }
            }
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ((f6a) ((ao2) this.W).b).getLayoutParams();
            if (layoutParams2 != null && layoutParams2.height != getMapContentHeight() - this.W0) {
                layoutParams2.height = getMapContentHeight() - this.W0;
                ((f6a) ((ao2) this.W).b).setLayoutParams(layoutParams2);
            }
            this.f0.P(this.H0);
            bv bvVar = this.g0;
            zf9 L = bvVar.L(0);
            if (L != null) {
                View view = L.a;
                if (view.getLayoutParams() != null && view.getLayoutParams().height != this.H0) {
                    view.getLayoutParams().height = this.H0;
                    view.requestLayout();
                }
            }
            d42 d42Var = this.k0;
            d42Var.M = 0;
            d42Var.o1();
            bvVar.requestLayout();
            w0();
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ru7.A4;
        qi6 qi6Var = this.f0;
        int i4 = 0;
        if (i == i3) {
            this.o0 = false;
            this.n0 = false;
            t0();
            if (qi6Var != null) {
                qi6Var.O(this.o0, this.n0);
            }
            a65 a65Var = this.V;
            if (a65Var != null) {
                try {
                    a65Var.k(true);
                } catch (Exception e) {
                    lf4.g(e, true);
                }
            }
        } else if (i == ru7.B4) {
            this.o0 = true;
            this.n0 = false;
            if (qi6Var != null) {
                qi6Var.O(true, false);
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
            t7Var.setIconColor(jwb.w0(jwb.jj, this.c));
            this.K.I(jwb.w0(jwb.G8, this.c));
            this.K.O(jwb.w0(jwb.F8, this.c), true);
            this.K.O(jwb.w0(jwb.E8, this.c), false);
        }
        if (this.V != null) {
            if (jwb.I.o() || am.B(jwb.w0(jwb.d6, this.c)) < 0.721f) {
                z = true;
            } else {
                z = false;
            }
            boolean z2 = this.l0;
            if (z) {
                if (!z2) {
                    this.l0 = true;
                    this.V.i(((wcf) a.j()).loadRawResourceStyle(a.b, 2131624087));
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
        f6a f6aVar;
        h(canvas, rectF, this.L, false);
        jd jdVar = this.e0;
        if (jdVar != null && jdVar.getVisibility() == 0 && jdVar.getAlpha() > 0.0f) {
            float x = jdVar.getX();
            float y = jdVar.getY();
            float measuredWidth = x + jdVar.getMeasuredWidth();
            float measuredHeight = (jdVar.getMeasuredHeight() + y) - this.P0;
            if (measuredHeight > y && rectF.intersects(x, y, measuredWidth, measuredHeight)) {
                canvas.save();
                canvas.clipRect(x, y, measuredWidth, measuredHeight);
                int w0 = jwb.w0(jwb.h5, this.c);
                Paint paint = this.T;
                paint.setColor(w0);
                canvas2 = canvas;
                canvas2.drawRect(x, y, measuredWidth, measuredHeight, paint);
                if (!this.O) {
                    jp5 jp5Var = this.W;
                    if (jp5Var != null) {
                        f6aVar = (f6a) ((ao2) jp5Var).b;
                    } else {
                        f6aVar = null;
                    }
                    if (f6aVar != null && f6aVar.getParent() == jdVar && f6aVar.getVisibility() == 0 && f6aVar.getAlpha() > 0.0f) {
                        TextureView textureView = this.Q;
                        if ((textureView != null && textureView.isAttachedToWindow()) || this.R) {
                            h(canvas2, rectF, f6aVar, false);
                        } else if (this.P != null) {
                            float x2 = f6aVar.getX() + x;
                            float y2 = f6aVar.getY() + y;
                            float x3 = f6aVar.getX() + x + f6aVar.getWidth();
                            float y3 = f6aVar.getY() + y + f6aVar.getHeight();
                            RectF rectF2 = this.U;
                            rectF2.set(x2, y2, x3, y3);
                            this.P.a(canvas2, rectF2, f6aVar.getAlpha());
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
            bv bvVar = this.g0;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) bvVar.getLayoutParams();
            layoutParams.topMargin = N0;
            bvVar.setLayoutParams(layoutParams);
            jd jdVar = this.e0;
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) jdVar.getLayoutParams();
            layoutParams2.topMargin = 0;
            layoutParams2.height = this.I0;
            jdVar.setLayoutParams(layoutParams2);
            ye9 ye9Var = this.h0;
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) ye9Var.getLayoutParams();
            layoutParams3.topMargin = N0;
            ye9Var.setLayoutParams(layoutParams3);
            int i = this.H0;
            qi6 qi6Var = this.f0;
            qi6Var.P(i);
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) ((f6a) ((ao2) this.W).b).getLayoutParams();
            if (layoutParams4 != null) {
                layoutParams4.height = am.M(10.0f) + this.I0;
                ((f6a) ((ao2) this.W).b).setLayoutParams(layoutParams4);
            }
            qi6Var.f();
            w0();
        }
    }

    public final boolean g0() {
        v12 v12Var = this.d.B2;
        if (v12Var != null && v12Var.getVisibility() != 8) {
            return true;
        }
        return false;
    }

    @Override
    public int getButtonsHideOffset() {
        return am.M(56.0f);
    }

    @Override
    public int getCurrentItemTop() {
        bv bvVar = this.g0;
        if (bvVar.getChildCount() <= 0) {
            return Integer.MAX_VALUE;
        }
        int i = 0;
        ie9 ie9Var = (ie9) bvVar.L(0);
        if (ie9Var != null) {
            i = Math.max((int) ie9Var.a.getY(), 0);
        }
        return am.M(56.0f) + i;
    }

    @Override
    public int getFirstOffset() {
        return am.M(56.0f) + getListTopPadding();
    }

    @Override
    public int getListTopPadding() {
        return this.g0.getPaddingTop();
    }

    @Override
    public int getSheetTopMoveDelta() {
        return am.M(11.0f);
    }

    @Override
    public ArrayList<jxb> getThemeDescriptions() {
        EditTextBoldCursor editTextBoldCursor;
        ArrayList<jxb> arrayList = new ArrayList<>();
        b20 b20Var = new b20(this, (byte) 3);
        arrayList.add(new jxb(this.e0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.h5));
        int i = jwb.A5;
        bv bvVar = this.g0;
        arrayList.add(new jxb(bvVar, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i));
        xta xtaVar = this.N;
        if (xtaVar != null) {
            editTextBoldCursor = xtaVar.getSearchField();
        } else {
            editTextBoldCursor = null;
        }
        arrayList.add(new jxb(editTextBoldCursor, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.j5));
        int i2 = jwb.lj;
        ImageView imageView = this.J;
        arrayList.add(new jxb(imageView, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i2));
        int i3 = jwb.mj;
        arrayList.add(new jxb(imageView, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i3));
        int i4 = jwb.jj;
        t7 t7Var = this.K;
        arrayList.add(new jxb(t7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, i4));
        arrayList.add(new jxb(t7Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i2));
        arrayList.add(new jxb(t7Var, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i3));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.hj));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.ij));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.nj));
        arrayList.add(new jxb(bvVar, 393216, new Class[]{sca.class}, new String[]{"imageView"}, (Drawable[]) null, (ixb) null, jwb.cj));
        arrayList.add(new jxb(bvVar, 393216, new Class[]{sca.class}, new String[]{"imageView"}, (Drawable[]) null, (ixb) null, jwb.fj));
        arrayList.add(new jxb(bvVar, 393248, new Class[]{sca.class}, new String[]{"imageView"}, (Drawable[]) null, (ixb) null, jwb.bj));
        arrayList.add(new jxb(bvVar, 393248, new Class[]{sca.class}, new String[]{"imageView"}, (Drawable[]) null, (ixb) null, jwb.ej));
        arrayList.add(new jxb(bvVar, 196608, new Class[]{ej6.class}, new String[]{"frameLayout"}, (Drawable[]) null, (ixb) null, jwb.Fi));
        return arrayList;
    }

    public final void h0(a65 a65Var) {
        PackageManager packageManager;
        this.V = a65Var;
        w52 w52Var = new w52(this, (byte) 4);
        it4 it4Var = a65Var.a;
        c35 c35Var = new c35(w52Var, (byte) 6);
        it4Var.getClass();
        try {
            pje pjeVar = (pje) it4Var.b;
            hid hidVar = new hid(c35Var, (char) 0);
            Parcel R = pjeVar.R();
            iud.c(R, hidVar);
            pjeVar.V(R, 42);
            if (jwb.I.o() || am.B(jwb.w0(jwb.d6, this.c)) < 0.721f) {
                this.l0 = true;
                this.V.i(((wcf) a.j()).loadRawResourceStyle(a.b, 2131624087));
            }
            if (this.V != null) {
                Location location = new Location("network");
                this.A0 = location;
                location.setLatitude(20.659322d);
                this.A0.setLongitude(-11.40625d);
                try {
                    this.V.k(true);
                } catch (Exception e) {
                    lf4.g(e, true);
                }
                this.V.g().i0();
                this.V.g().j0();
                this.V.g().g0();
                this.V.l(new x52(this));
                a65 a65Var2 = this.V;
                w52 w52Var2 = new w52(this, (byte) 5);
                it4 it4Var2 = a65Var2.a;
                c35 c35Var2 = new c35(w52Var2, (byte) 4);
                it4Var2.getClass();
                try {
                    pje pjeVar2 = (pje) it4Var2.b;
                    hid hidVar2 = new hid(c35Var2, (byte) 0, false);
                    Parcel R2 = pjeVar2.R();
                    iud.c(R2, hidVar2);
                    pjeVar2.V(R2, 99);
                    a65 a65Var3 = this.V;
                    c62 c62Var = new c62(this, (byte) 1);
                    it4 it4Var3 = a65Var3.a;
                    c35 c35Var3 = new c35(c62Var, (byte) 2);
                    it4Var3.getClass();
                    try {
                        pje pjeVar3 = (pje) it4Var3.b;
                        hid hidVar3 = new hid(c35Var3, (byte) 0);
                        Parcel R3 = pjeVar3.R();
                        iud.c(R3, hidVar3);
                        pjeVar3.V(R3, 36);
                        this.V.m(new p32((byte) 7));
                        t0();
                        am.g3(new w52(this, (byte) 6), 200L);
                        if (this.m0 && getParentActivity() != null) {
                            this.m0 = false;
                            Activity parentActivity = getParentActivity();
                            if (parentActivity == null || (packageManager = parentActivity.getPackageManager()) == null || packageManager.hasSystemFeature("android.hardware.location.gps")) {
                                try {
                                    if (!((LocationManager) a.b.getSystemService("location")).isProviderEnabled("gps")) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getParentActivity());
                                        int i = jwb.L5;
                                        alertDialog$Builder.l(2131624123, 72, jwb.w0(i, this.c), null);
                                        alertDialog$Builder.m(i, this.c);
                                        alertDialog$Builder.a.U = jh6.M0(2131749277, null);
                                        alertDialog$Builder.j(jh6.M0(2131751765, null), new x52(this));
                                        alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                                        alertDialog$Builder.o();
                                    }
                                } catch (Exception e2) {
                                    lf4.g(e2, true);
                                }
                            } else {
                                return;
                            }
                        }
                        w0();
                    } catch (RemoteException e3) {
                        t8d.j(e3);
                    }
                } catch (RemoteException e4) {
                    t8d.j(e4);
                }
            }
        } catch (RemoteException e5) {
            t8d.j(e5);
        }
    }

    public final void i0(jp5 jp5Var) {
        if (this.W != null && getParentActivity() != null) {
            try {
                ((ao2) jp5Var).y();
                ((wcf) a.j()).initializeMaps(a.b);
                ((ao2) this.W).o(new c62(this, (byte) 0));
                this.x0 = true;
                if (this.y0) {
                    ((ao2) this.W).B();
                }
            } catch (Exception e) {
                lf4.g(e, true);
            }
        }
    }

    @Override
    public final void j(ArrayList arrayList) {
        f6a f6aVar;
        arrayList.add(this.L);
        arrayList.add(this.e0);
        jp5 jp5Var = this.W;
        if (jp5Var != null) {
            f6aVar = (f6a) ((ao2) jp5Var).b;
        } else {
            f6aVar = null;
        }
        arrayList.add(f6aVar);
        arrayList.add(this.d0);
        arrayList.add(this.j0);
        super.j(arrayList);
        arrayList.add(this.h0);
    }

    public final void j0(hw1 hw1Var, ewb ewbVar, int i) {
        TLRPC.TL_messageMediaVenue H = this.i0.H(i);
        if (H != null) {
            byte b = this.G0;
            b32 b32Var = this.d;
            if (b != 7) {
                b32Var.h2.x(true);
                TLRPC.GeoPoint geoPoint = H.geo;
                v0(geoPoint.lat, geoPoint._long);
            } else if (this.F0 != null) {
                if (hw1Var != null && hw1Var.X7()) {
                    ck.I(getParentActivity(), hw1Var.a(), new b62(this, H, (byte) 0), ewbVar);
                    return;
                }
                this.F0.b(H, this.G0, true, 0, 0L);
                b32Var.W(true);
            }
        }
    }

    @Override
    public final boolean k() {
        return true;
    }

    public final void k0(ewb ewbVar) {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null && parentActivity.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
            ck.A(getParentActivity()).show();
        } else if (this.z0 != null && this.V != null) {
            int i = jwb.kj;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            ImageView imageView = this.J;
            hxb.s(imageView, i, ewbVar, mode);
            imageView.setTag(Integer.valueOf(i));
            this.f0.L(null);
            this.D0 = false;
            c0(((wcf) a.j()).newCameraUpdateLatLng(new mp5(this.z0.getLatitude(), this.z0.getLongitude())));
        }
    }

    @Override
    public final boolean l() {
        return true;
    }

    public final void l0(hw1 hw1Var, TLRPC.TL_messageMediaGeo tL_messageMediaGeo, ewb ewbVar, Long l) {
        if (hw1Var != null && hw1Var.X7()) {
            ck.I(getParentActivity(), hw1Var.a(), new bf(this, tL_messageMediaGeo, l, (byte) 23), ewbVar);
            return;
        }
        this.F0.b(tL_messageMediaGeo, this.G0, true, 0, l.longValue());
        this.d.W(true);
    }

    public final void m0(hw1 hw1Var, TLRPC.TL_messageMediaVenue tL_messageMediaVenue, ewb ewbVar) {
        if (hw1Var != null && hw1Var.X7()) {
            ck.I(getParentActivity(), hw1Var.a(), new b62(this, tL_messageMediaVenue, (byte) 1), ewbVar);
            return;
        }
        this.F0.b(tL_messageMediaVenue, this.G0, true, 0, 0L);
        this.d.W(true);
    }

    public final void n0(hw1 hw1Var, ewb ewbVar, int i) {
        i62 i62Var;
        hw1 hw1Var2;
        ewb ewbVar2;
        TLRPC.User user;
        TLRPC.TL_messageMediaVenue tL_messageMediaVenue;
        TLRPC.TL_messageMediaVenue tL_messageMediaVenue2;
        qi6 qi6Var = this.f0;
        b32 b32Var = this.d;
        byte b = this.G0;
        if (b == 7) {
            if (i == 1 && (tL_messageMediaVenue2 = qi6Var.V) != null) {
                this.F0.b(tL_messageMediaVenue2, b, true, 0, 0L);
                b32Var.W(true);
                return;
            } else if (i == 2 && (tL_messageMediaVenue = qi6Var.W) != null) {
                this.F0.b(tL_messageMediaVenue, b, true, 0, 0L);
                b32Var.W(true);
                return;
            } else {
                i62Var = this;
                hw1Var2 = hw1Var;
                ewbVar2 = ewbVar;
            }
        } else if (i == 1) {
            if (this.F0 != null && this.A0 != null) {
                TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                tL_messageMediaGeo.geo = tL_geoPoint;
                tL_geoPoint.lat = am.c0(this.A0.getLatitude());
                tL_messageMediaGeo.geo._long = am.c0(this.A0.getLongitude());
                ck.X(b32Var.N2, b32Var.k0(), b32Var.f0() + 1, new tv0(this, hw1Var, tL_messageMediaGeo, ewbVar, (byte) 4));
                return;
            } else if (this.o0) {
                ck.A(getParentActivity()).show();
                return;
            } else {
                return;
            }
        } else {
            i62Var = this;
            hw1Var2 = hw1Var;
            ewbVar2 = ewbVar;
            if (i == 2 && b == 1) {
                dj6 locationController = i62Var.getLocationController();
                long j = i62Var.q0;
                if (locationController.i(j)) {
                    i62Var.getLocationController().k(j);
                    b32Var.W(true);
                    return;
                } else if (i62Var.z0 == null && i62Var.o0) {
                    ck.A(i62Var.getParentActivity()).show();
                    return;
                } else if (i62Var.F0 != null && i62Var.getParentActivity() != null && i62Var.z0 != null) {
                    if (fi3.D(j)) {
                        user = b32Var.k1.getMessagesController().X1(Long.valueOf(j));
                    } else {
                        user = null;
                    }
                    ck.B(i62Var.getParentActivity(), false, user, new ig1(i62Var, (byte) 1), i62Var.c).show();
                    return;
                } else {
                    return;
                }
            }
        }
        Object I = qi6Var.I(i);
        if (I instanceof TLRPC.TL_messageMediaVenue) {
            ck.X(b32Var.N2, b32Var.k0(), b32Var.f0() + 1, new tv0(i62Var, hw1Var2, (TLRPC.TL_messageMediaVenue) I, ewbVar2, (byte) 5));
        }
    }

    public final void o0(Location location) {
        byte b;
        b32 b32Var = this.d;
        if (b32Var != null && b32Var.k1 != null) {
            u0(location);
            qi6 qi6Var = this.f0;
            if (qi6Var != null && (((b = this.G0) == 7 || b == 8) && !this.D0)) {
                qi6Var.L(this.A0);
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

    public final void q0() {
        Activity parentActivity;
        if (this.t0 && (parentActivity = getParentActivity()) != null) {
            this.t0 = false;
            int checkSelfPermission = parentActivity.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION");
            qi6 qi6Var = this.f0;
            b32 b32Var = this.d;
            if (checkSelfPermission != 0) {
                String[] strArr = (!b32Var.P0 || b32Var.y4 == null || Build.VERSION.SDK_INT < 29) ? new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"} : new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_MEDIA_LOCATION"};
                this.n0 = true;
                if (qi6Var != null) {
                    qi6Var.O(this.o0, true);
                }
                parentActivity.requestPermissions(strArr, 2);
            } else if (Build.VERSION.SDK_INT >= 29 && b32Var.P0 && b32Var.y4 != null && parentActivity.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION") != 0) {
                this.n0 = true;
                if (qi6Var != null) {
                    qi6Var.O(this.o0, true);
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
        jp5 jp5Var;
        SurfaceView surfaceView2;
        if (this.P != null && this.W != null && !this.R) {
            TextureView textureView = this.Q;
            if ((textureView == null || !textureView.isAttachedToWindow()) && (((surfaceView = this.P.d) == null || !surfaceView.isAttachedToWindow()) && this.P != null && (jp5Var = this.W) != null)) {
                f6a f6aVar = (f6a) ((ao2) jp5Var).b;
                TextureView textureView2 = (TextureView) gq6.b(f6aVar, TextureView.class);
                this.Q = textureView2;
                if (textureView2 == null) {
                    surfaceView2 = (SurfaceView) gq6.b(f6aVar, SurfaceView.class);
                } else {
                    surfaceView2 = null;
                }
                gq6 gq6Var = this.P;
                if (gq6Var.d != surfaceView2) {
                    gq6Var.d = surfaceView2;
                    gq6Var.c();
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
                    this.d.e.g();
                }
                y0();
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

    public final void s0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i62.s0():void");
    }

    public void setDelegate(g62 g62Var) {
        this.F0 = g62Var;
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
        w0();
    }

    public final void t0() {
        i62 i62Var;
        b32 b32Var = this.d;
        if (b32Var.P0) {
            if (b32Var.z4 != null) {
                am.f3(new w52(this, (byte) 2));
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
                                    am.f3(new xra(this, Double.parseDouble(matcher.group(1)), Double.parseDouble(matcher.group(2)), (byte) 2));
                                    return;
                                }
                            }
                        } catch (NumberFormatException | Exception unused) {
                        }
                    } else {
                        i62Var = this;
                        float[] fArr = new float[2];
                        if (new ExifInterface(file.getAbsolutePath()).getLatLong(fArr)) {
                            am.f3(new gz1(i62Var, fArr, (byte) 19));
                            return;
                        }
                        Location lastLocation = i62Var.getLastLocation();
                        i62Var.z0 = lastLocation;
                        i62Var.u0(lastLocation);
                        return;
                    }
                }
                i62Var = this;
                Location lastLocation2 = i62Var.getLastLocation();
                i62Var.z0 = lastLocation2;
                i62Var.u0(lastLocation2);
                return;
            } else {
                am.f3(new w52(this, (byte) 8));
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
            a65 a65Var = this.V;
            qi6 qi6Var = this.f0;
            if (a65Var != null) {
                mp5 mp5Var = new mp5(location.getLatitude(), location.getLongitude());
                if (qi6Var != null) {
                    qi6Var.M(this.z0);
                }
                if (!this.D0) {
                    this.A0 = new Location(location);
                    if (this.E0) {
                        c0(((wcf) a.j()).newCameraUpdateLatLng(mp5Var));
                        return;
                    }
                    this.E0 = true;
                    this.V.h(((wcf) a.j()).newCameraUpdateLatLngZoom(mp5Var, this.V.e() - 4.0f));
                    return;
                }
                return;
            }
            qi6Var.M(location2);
        }
    }

    @Override
    public final void updateColors() {
        try {
            e0();
        } catch (Exception e) {
            lf4.g(e, true);
        }
        xta xtaVar = this.N;
        if (xtaVar != null) {
            try {
                if (xtaVar.getSearchField() != null) {
                    xtaVar.getSearchField().setCursorColor(jwb.w0(jwb.j5, this.c));
                }
            } catch (Exception e2) {
                lf4.g(e2, true);
            }
        }
    }

    public final void v0(double d, double d2) {
        ep5 newCameraUpdateLatLngZoom;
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
            mp5 mp5Var = new mp5(d, d2);
            if (i != 0 && d2 != 0.0d) {
                newCameraUpdateLatLngZoom = ((wcf) a.j()).newCameraUpdateLatLngZoom(mp5Var, this.V.e() - 4.0f);
            } else {
                newCameraUpdateLatLngZoom = ((wcf) a.j()).newCameraUpdateLatLngZoom(mp5Var, this.V.f());
            }
            this.a0 = newCameraUpdateLatLngZoom;
            this.V.h(newCameraUpdateLatLngZoom);
            qi6 qi6Var = this.f0;
            if (i != 0 && d2 != 0.0d) {
                qi6Var.L(this.A0);
            } else {
                qi6Var.M(this.z0);
            }
            qi6Var.H();
            this.g0.A0(0, 1, null);
            this.C0 = true;
            if (i != 0 && d2 != 0.0d) {
                this.D0 = true;
            }
        }
    }

    @Override
    public final void w() {
        ru7.e().n(this, ru7.A4);
        ru7.e().n(this, ru7.B4);
        this.O = true;
        jd jdVar = this.e0;
        if (jdVar != null) {
            jdVar.invalidate();
        }
        gq6 gq6Var = this.P;
        if (gq6Var != null) {
            gq6Var.i = true;
            gq6Var.g = false;
            gq6Var.f();
            gq6Var.d = null;
            gq6Var.e = null;
            gq6Var.f = null;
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
            a65 a65Var = this.V;
            if (a65Var != null) {
                a65Var.k(false);
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
        jp5 jp5Var = this.W;
        b32 b32Var = this.d;
        if (jp5Var != null) {
            ((f6a) ((ao2) jp5Var).b).setTranslationY((-b32Var.b.getHeight()) * 3);
        }
        try {
            jp5 jp5Var2 = this.W;
            if (jp5Var2 != null) {
                ((ao2) jp5Var2).A();
            }
        } catch (Exception unused) {
        }
        try {
            jp5 jp5Var3 = this.W;
            if (jp5Var3 != null) {
                ((ao2) jp5Var3).z();
                this.W = null;
            }
        } catch (Exception unused2) {
        }
        qi6 qi6Var = this.f0;
        if (qi6Var != null) {
            qi6Var.F();
        }
        f62 f62Var = this.i0;
        if (f62Var != null) {
            f62Var.F();
        }
        b32Var.h2.x(true);
        b32Var.h2.D().removeView(this.N);
    }

    public final void w0() {
        jd jdVar;
        if (this.W != null && (jdVar = this.e0) != null) {
            bv bvVar = this.g0;
            zf9 L = bvVar.L(0);
            if (L != null) {
                L.a.getTop();
            } else {
                jdVar.getMeasuredHeight();
            }
            int i = this.J0;
            if (i < 0) {
                int M = am.M(66.0f);
                byte b = this.G0;
                if (b != 1 && b != 7 && b != 8) {
                    i = M;
                } else {
                    i = am.M(66.0f) + M;
                }
            }
            int measuredHeight = (bvVar.getMeasuredHeight() - getBottomInset()) - i;
            this.K0 = measuredHeight;
            if (L != null) {
                int bottom = measuredHeight - L.a.getBottom();
                int childCount = bvVar.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = bvVar.getChildAt(i2);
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
            ye9 ye9Var = this.h0;
            if (z2) {
                ye9Var.setEmptyView(null);
                linearLayout.setVisibility(8);
                return;
            }
            ye9Var.setEmptyView(linearLayout);
            return;
        }
        linearLayout.setVisibility(8);
    }

    public final void y0() {
        jp5 jp5Var;
        boolean z;
        jd jdVar;
        gq6 gq6Var = this.P;
        if (gq6Var != null && (jp5Var = this.W) != null) {
            f6a f6aVar = (f6a) ((ao2) jp5Var).b;
            if (this.Q == null && !this.R && this.S && this.y0 && !this.O && (jdVar = this.e0) != null && y35.f().a && jdVar.getVisibility() == 0 && f6aVar.getParent() != null && f6aVar.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (gq6Var.g != z) {
                gq6Var.g = z;
                if (z) {
                    gq6Var.c();
                } else {
                    gq6Var.f();
                }
            }
        }
    }

    public final void z0() {
        if (this.W != null && this.e0 != null && getMeasuredHeight() != 0) {
            bv bvVar = this.g0;
            zf9 L = bvVar.L(0);
            if (L != null) {
                View view = L.a;
                int bottom = view.getBottom();
                qi6 qi6Var = this.f0;
                int b = qi6Var.b();
                int i = 1;
                while (true) {
                    if (i < b) {
                        if (qi6Var.d(i) != 11) {
                            zf9 L2 = bvVar.L(i);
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
                int M = am.M(66.0f);
                byte b2 = this.G0;
                if (b2 != 1 && b2 != 7 && b2 != 8) {
                    i2 = M;
                } else {
                    i2 = am.M(66.0f) + M;
                }
            }
            int measuredHeight = (bvVar.getMeasuredHeight() - getDefaultBottomInset()) - i2;
            int measuredHeight2 = getMeasuredHeight() + getMapExtraTop();
            int max = Math.max(am.M(120.0f), measuredHeight - bvVar.getPaddingTop());
            if (measuredHeight2 != this.I0 || max != this.H0) {
                this.I0 = measuredHeight2;
                this.H0 = max;
                am.f3(new w52(this, (byte) 3));
            }
        }
    }
}
