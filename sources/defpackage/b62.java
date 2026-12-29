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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class b62 extends k22 implements rle, ax7 {
    public boolean A0;
    public boolean B0;
    public Location C0;
    public Location D0;
    public int E0;
    public boolean F0;
    public boolean G0;
    public boolean H0;
    public z52 I0;
    public final byte J0;
    public int K0;
    public int L0;
    public final ImageView M;
    public int M0;
    public final r7 N;
    public int N0;
    public final LinearLayout O;
    public float O0;
    public final TextView P;
    public final int[] P0;
    public final nva Q;
    public int Q0;
    public boolean R;
    public int R0;
    public es6 S;
    public int S0;
    public TextureView T;
    public boolean T0;
    public boolean U;
    public float U0;
    public boolean V;
    public final ec V0;
    public final Paint W;
    public int W0;
    public boolean X0;
    public Object Y0;
    public int Z0;
    public final RectF a0;
    public SurfaceView a1;
    public k85 b0;
    public int b1;
    public mq5 c0;
    public int c1;
    public hq5 d0;
    public int d1;
    public float e0;
    public boolean f0;
    public final View g0;
    public final ie h0;
    public final mk6 i0;
    public final ov j0;
    public final ch9 k0;
    public final y52 l0;
    public final ImageView m0;
    public final y32 n0;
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

    public b62(w22 w22Var, Context context, final ule uleVar, boolean z) {
        super(w22Var, uleVar, context);
        final yv1 yv1Var;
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
        int M = nm.M(120.0f);
        this.K0 = M;
        this.L0 = M;
        this.M0 = -1;
        this.N0 = Integer.MAX_VALUE;
        this.O0 = 1.0f;
        this.P0 = new int[2];
        this.R0 = Integer.MAX_VALUE;
        this.U0 = -1.0f;
        this.V0 = new ec(this, (byte) 6);
        this.c1 = -1;
        this.d1 = -1;
        nm.b0();
        w22 w22Var2 = this.d;
        e eVar = w22Var2.n1;
        if (eVar instanceof yv1) {
            yv1Var = (yv1) eVar;
        } else {
            yv1Var = null;
        }
        long k0 = w22Var2.k0();
        this.t0 = k0;
        if (this.d.S0) {
            this.J0 = (byte) 7;
            i = 7;
        } else if (z && yv1Var != null && yv1Var.h == null && !yv1Var.f8() && !faf.D(yv1Var.i())) {
            this.J0 = (byte) 1;
            i = 1;
        } else {
            this.J0 = (byte) 0;
            i = 0;
        }
        ex7.e().b(this, ex7.E4);
        ex7.e().b(this, ex7.F4);
        this.y0 = false;
        this.x0 = false;
        this.z0 = false;
        mk6 mk6Var = this.i0;
        if (mk6Var != null) {
            mk6Var.F();
        }
        y52 y52Var = this.l0;
        if (y52Var != null) {
            y52Var.F();
        }
        if (getParentActivity() != null && getParentActivity().checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.r0 = z2;
        nva a = this.d.k2.E().a(0, 2131232517);
        a.O();
        a.H0 = new s30(this, (byte) 3);
        this.Q = a;
        a.setVisibility(8);
        a.setSearchFieldHint(fj6.M0(2131745365, null));
        a.setContentDescription(fj6.M0(2131745365, null));
        EditTextBoldCursor searchField = a.getSearchField();
        int i2 = yle.d5;
        ane.X(searchField, i2, uleVar);
        ane.v(searchField, i2, uleVar);
        ane.D(searchField, yle.Ge, uleVar);
        new FrameLayout.LayoutParams(-1, nm.M(21.0f)).gravity = 83;
        ie ieVar = new ie((byte) 11, context, this);
        this.h0 = ieVar;
        ieVar.setWillNotDraw(false);
        View view = new View(context);
        this.g0 = view;
        view.setBackgroundDrawable(new pc1(yle.B0().o()));
        r7 r7Var = new r7(context, null, 0, yle.u0(yle.dj, this.c), false, uleVar);
        this.N = r7Var;
        r7Var.setClickable(true);
        r7Var.setSubMenuOpenSide(2);
        r7Var.setAdditionalXOffset(nm.M(10.0f));
        r7Var.setAdditionalYOffset(-nm.M(10.0f));
        r7Var.d(2, 2131232228, null, fj6.M0(2131748296, null), true, false, uleVar);
        r7Var.d(3, 2131232364, null, fj6.M0(2131745477, null), true, false, uleVar);
        r7Var.d(4, 2131232199, null, fj6.M0(2131748917, null), true, false, uleVar);
        r7Var.setContentDescription(fj6.M0(2131754834, null));
        int M2 = nm.M(40.0f);
        int i3 = yle.fj;
        int u0 = yle.u0(i3, this.c);
        int i4 = yle.gj;
        qw9 g0 = yle.g0(M2, u0, yle.u0(i4, this.c));
        u0i.a(r7Var);
        r7Var.setTranslationZ(nm.M(2.0f));
        hk hkVar = uif.a;
        r7Var.setOutlineProvider(hkVar);
        wme M3 = ane.M(i3);
        wme M4 = ane.M(i4);
        r7Var.setBackground(g0);
        ane.j(r7Var, g0, M3, M4, uleVar);
        r7Var.setIcon(2131232229);
        ieVar.addView(r7Var, euh.d(40, 40.0f, 53, 0.0f, 12.0f, 12.0f, 0.0f));
        r7Var.setOnClickListener(new p81(this, (byte) 13));
        r7Var.setDelegate(new q52(this));
        ImageView imageView = new ImageView(context);
        this.M = imageView;
        qw9 g02 = yle.g0(nm.M(40.0f), yle.u0(i3, this.c), yle.u0(i4, this.c));
        u0i.a(imageView);
        imageView.setTranslationZ(nm.M(2.0f));
        imageView.setOutlineProvider(hkVar);
        wme M5 = ane.M(i3);
        wme M6 = ane.M(i4);
        imageView.setBackground(g02);
        ane.j(imageView, g02, M5, M6, uleVar);
        imageView.setImageResource(2131232120);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i5 = yle.ej;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ane.s(imageView, i5, uleVar, mode);
        imageView.setTag(Integer.valueOf(i5));
        imageView.setContentDescription(fj6.M0(2131754826, null));
        ieVar.addView(imageView, euh.d(40, 40.0f, 85, 0.0f, 0.0f, 12.0f, 12.0f));
        imageView.setOnClickListener(new hd1(this, uleVar, (byte) 11));
        LinearLayout linearLayout = new LinearLayout(context);
        this.O = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(0, nm.M(160.0f), 0, 0);
        linearLayout.setVisibility(8);
        addView(linearLayout, euh.c(-1.0f, -1));
        linearLayout.setOnTouchListener(new r52((byte) 0));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(2131231650);
        ane.s(imageView2, yle.Q5, uleVar, mode);
        linearLayout.addView(imageView2, euh.o(-2, -2));
        TextView textView = new TextView(context);
        int i6 = yle.R5;
        ane.X(textView, i6, uleVar);
        textView.setGravity(17);
        textView.setTypeface(nm.o());
        eu2.q(17.0f, 1, 2131747715, textView, null);
        TextView l = y69.l(linearLayout, textView, euh.t(-2, -2, 17, 0, 11, 0, 0), context);
        this.P = l;
        ane.X(l, i6, uleVar);
        l.setGravity(17);
        l.setTextSize(1, 15.0f);
        l.setPadding(nm.M(40.0f), 0, nm.M(40.0f), 0);
        linearLayout.addView(l, euh.t(-2, -2, 17, 0, 6, 0, 0));
        ov ovVar = new ov(this, context, uleVar, (byte) 9);
        this.j0 = ovVar;
        setBlur3Capture(ovVar);
        this.n = true;
        ovVar.setClipToPadding(false);
        mk6 mk6Var2 = new mk6(context, i, k0, true, uleVar, this.d.S0, false, false);
        this.i0 = mk6Var2;
        ovVar.setAdapter(mk6Var2);
        w22 w22Var3 = this.d;
        if (w22Var3 != null && (w22Var3.L0 || w22Var3.T0)) {
            z3 = true;
        } else {
            z3 = false;
        }
        mk6Var2.a0 = z3;
        ovVar.setItemAnimator(null);
        mk6Var2.O(this.r0, this.q0);
        ovVar.setVerticalScrollBarEnabled(false);
        ovVar.z1();
        y32 y32Var = new y32(this, ovVar);
        this.n0 = y32Var;
        ovVar.setLayoutManager(y32Var);
        addView(ovVar, euh.e(-1, -1, 51));
        ovVar.setOnScrollListener(new x52(this, (byte) 0));
        ovVar.setOnItemClickListener(new qg9(this) {
            public final b62 b;

            {
                this.b = this;
            }

            @Override
            public final void f(int i7, View view2) {
                byte b = r4;
                ule uleVar2 = uleVar;
                yv1 yv1Var2 = yv1Var;
                b62 b62Var = this.b;
                switch (b) {
                    case 0:
                        b62Var.o0(yv1Var2, uleVar2, i7);
                        return;
                    default:
                        b62Var.k0(yv1Var2, uleVar2, i7);
                        return;
                }
            }
        });
        mk6Var2.P(this.K0);
        addView(ieVar, indexOfChild(ovVar), euh.e(-1, -1, 51));
        mq5 onCreateMapView = ((jbi) a.j()).onCreateMapView(context);
        this.c0 = onCreateMapView;
        vn2 vn2Var = (vn2) onCreateMapView;
        vn2Var.c = new q52(this);
        vn2Var.d = new z11(this, uleVar, (byte) 24);
        new Thread(new t52(this, onCreateMapView, (byte) 0)).start();
        ImageView imageView3 = new ImageView(context);
        this.m0 = imageView3;
        imageView3.setImageResource(2131231657);
        ieVar.addView(imageView3, euh.e(28, 48, 49));
        ch9 ch9Var = new ch9(context, uleVar);
        this.k0 = ch9Var;
        ch9Var.setSections(true);
        ch9Var.setClipToPadding(false);
        ch9Var.setVisibility(8);
        ch9Var.setLayoutManager(new xb6(1, false));
        y52 y52Var2 = new y52(this, context, uleVar, this.d.S0);
        this.l0 = y52Var2;
        y52Var2.n = new q52(this);
        ch9Var.setItemAnimator(null);
        addView(ch9Var, euh.e(-1, -1, 51));
        a(ch9Var);
        if (this.d.K4 != null) {
            this.S = new es6(new p52(this, (byte) 9));
        }
        ch9Var.setOnScrollListener(new x52(this, (byte) 1));
        ch9Var.setOnItemClickListener(new qg9(this) {
            public final b62 b;

            {
                this.b = this;
            }

            @Override
            public final void f(int i7, View view2) {
                byte b = r4;
                ule uleVar2 = uleVar;
                yv1 yv1Var2 = yv1Var;
                b62 b62Var = this.b;
                switch (b) {
                    case 0:
                        b62Var.o0(yv1Var2, uleVar2, i7);
                        return;
                    default:
                        b62Var.k0(yv1Var2, uleVar2, i7);
                        return;
                }
            }
        });
        y0();
    }

    private int getBottomInset() {
        h0();
        return nm.Y1(0.0f, getDefaultBottomInset(), getMinBottomInset());
    }

    private int getBottomRoom() {
        return this.f - this.h;
    }

    private int getDefaultBottomInset() {
        if (h0()) {
            return nm.M(8.0f) + getBottomRoom();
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

    private zk6 getLocationController() {
        return this.d.n1.getLocationController();
    }

    private int getMapContentHeight() {
        return nm.M(10.0f) + this.L0 + this.b1;
    }

    private int getMapExtraTop() {
        return nm.M(8.0f) + this.d.W.c;
    }

    private pq5 getMapTarget() {
        Location location;
        if (this.G0 && (location = this.D0) != null) {
            return new pq5(location.getLatitude(), this.D0.getLongitude());
        }
        Location location2 = this.C0;
        if (location2 != null) {
            return new pq5(location2.getLatitude(), this.C0.getLongitude());
        }
        return null;
    }

    private mk7 getMessagesController() {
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
        w22 w22Var = this.d;
        if (w22Var != null && (eVar = w22Var.n1) != null) {
            return eVar.getParentActivity();
        }
        return null;
    }

    private t9f getUserConfig() {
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
            ov ovVar = this.j0;
            ci9 N = ovVar.N(0);
            if (N != null) {
                View view = N.a;
                int bottom = view.getBottom();
                mk6 mk6Var = this.i0;
                int b = mk6Var.b();
                int i = 1;
                while (true) {
                    if (i < b) {
                        if (mk6Var.d(i) != 11) {
                            ci9 N2 = ovVar.N(i);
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
                int M = nm.M(66.0f);
                byte b2 = this.J0;
                if (b2 != 1 && b2 != 7 && b2 != 8) {
                    i2 = M;
                } else {
                    i2 = nm.M(66.0f) + M;
                }
            }
            int measuredHeight = (ovVar.getMeasuredHeight() - getDefaultBottomInset()) - i2;
            int measuredHeight2 = getMeasuredHeight() + getMapExtraTop();
            int max = Math.max(nm.M(120.0f), measuredHeight - ovVar.getPaddingTop());
            if (measuredHeight2 != this.L0 || max != this.K0) {
                this.L0 = measuredHeight2;
                this.K0 = max;
                nm.h3(new p52(this, (byte) 3));
            }
        }
    }

    @Override
    public final void B() {
        this.V = false;
        z0();
    }

    @Override
    public final void H() {
        boolean z;
        w22 w22Var = this.d;
        if (w22Var != null && !w22Var.J) {
            z = true;
        } else {
            z = false;
        }
        this.i0.X = z;
    }

    @Override
    public final void I(boolean z) {
        if (z) {
            this.i0.X = false;
        }
    }

    @Override
    public final void L() {
        mq5 mq5Var = this.c0;
        if (mq5Var != null && this.A0) {
            try {
                ((vn2) mq5Var).C();
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
        this.B0 = false;
        z0();
    }

    @Override
    public final void M(int i, int i2) {
        int i3;
        int i4;
        w22 w22Var = this.d;
        if (!w22Var.k2.Q && w22Var.B2.J() <= nm.M(20.0f)) {
            if (w22Var.l()) {
                i4 = (int) (i2 / 3.5f);
            } else {
                i4 = (i2 / 5) << 1;
            }
            i3 = i4 - nm.M(52.0f);
            if (i3 < 0) {
                i3 = 0;
            }
            w22Var.M = true;
        } else {
            w22Var.M = false;
            i3 = 0;
        }
        this.j0.y1(0, i3, 0, getMinBottomInset());
        this.k0.y1(0, 0, 0, this.f);
    }

    @Override
    public final void N() {
        mq5 mq5Var = this.c0;
        if (mq5Var != null && this.A0) {
            try {
                ((vn2) mq5Var).D();
            } catch (Throwable th) {
                ug4.g(th, true);
            }
        }
        this.B0 = true;
        z0();
    }

    @Override
    public final void Q(yz yzVar) {
        this.O0 = yzVar.v;
        t0();
    }

    @Override
    public final void T(k22 k22Var) {
        long j;
        setHeaderTitle(fj6.M0(2131744979, null));
        if (((p8a) ((vn2) this.c0).b).getParent() == null) {
            FrameLayout.LayoutParams e = euh.e(-1, nm.M(10.0f) + this.K0, 51);
            ie ieVar = this.h0;
            ieVar.addView((p8a) ((vn2) this.c0).b, 0, e);
            ieVar.addView(this.g0, 1, euh.c(-1.0f, -1));
        }
        this.V = true;
        mq5 mq5Var = this.c0;
        if (mq5Var != null && this.A0) {
            try {
                ((vn2) mq5Var).D();
            } catch (Throwable th) {
                ug4.g(th, true);
            }
        }
        this.B0 = true;
        s0();
        z0();
        k85 k85Var = this.b0;
        if (k85Var != null) {
            try {
                k85Var.k(true);
            } catch (Exception e2) {
                ug4.g(e2, true);
            }
        }
        g0();
        boolean Z = this.d.g3.Z();
        p52 p52Var = new p52(this, (byte) 1);
        if (Z) {
            j = 200;
        } else {
            j = 0;
        }
        nm.i3(p52Var, j);
        this.n0.g1(0, 0);
        x0();
    }

    @Override
    public final void W() {
        this.j0.E0(0);
    }

    @Override
    public final boolean a0() {
        return false;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.u6));
        hashSet.add(Integer.valueOf(yle.A6));
        hashSet.add(Integer.valueOf(yle.h5));
        hashSet.add(Integer.valueOf(yle.U6));
        hashSet.add(Integer.valueOf(yle.V6));
        hashSet.add(Integer.valueOf(yle.xi));
        hashSet.add(Integer.valueOf(yle.Bi));
        hashSet.add(Integer.valueOf(yle.Xi));
        hashSet.add(Integer.valueOf(yle.aj));
        hashSet.add(Integer.valueOf(yle.O7));
        hashSet.add(Integer.valueOf(yle.N7));
        hashSet.add(Integer.valueOf(yle.M7));
        hashSet.add(Integer.valueOf(yle.L7));
        hashSet.add(Integer.valueOf(yle.K7));
        hashSet.add(Integer.valueOf(yle.J7));
        hashSet.add(Integer.valueOf(yle.I7));
        hashSet.add(Integer.valueOf(yle.D7));
        hashSet.add(Integer.valueOf(yle.X6));
        hashSet.add(Integer.valueOf(yle.c6));
    }

    @Override
    public final void c0(ur urVar) {
        boolean z;
        urVar.a(this.S0);
        urVar.d(this.R);
        urVar.d(this.U);
        TextureView textureView = this.T;
        if (textureView != null && textureView.isAttachedToWindow()) {
            z = true;
        } else {
            z = false;
        }
        urVar.d(z);
    }

    public final void d0(hq5 hq5Var) {
        Object obj = new Object();
        this.Y0 = obj;
        this.X0 = true;
        k85 k85Var = this.b0;
        c57 c57Var = new c57(this, obj, false, (byte) 14);
        kf4 kf4Var = k85Var.a;
        oag oagVar = ((h85) hq5Var).a;
        nk4 nk4Var = new nk4(c57Var);
        kf4Var.getClass();
        try {
            ryh.i(oagVar, "CameraUpdate must not be null.");
            ybh ybhVar = (ybh) kf4Var.b;
            xag xagVar = new xag(nk4Var);
            Parcel R = ybhVar.R();
            smg.c(R, (pr5) oagVar.a);
            smg.c(R, xagVar);
            ybhVar.V(R, 6);
        } catch (RemoteException e) {
            i3g.k(e);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ex7.E4;
        mk6 mk6Var = this.i0;
        int i4 = 0;
        if (i == i3) {
            this.r0 = false;
            this.q0 = false;
            u0();
            if (mk6Var != null) {
                mk6Var.O(this.r0, this.q0);
            }
            k85 k85Var = this.b0;
            if (k85Var != null) {
                try {
                    k85Var.k(true);
                } catch (Exception e) {
                    ug4.g(e, true);
                }
            }
        } else if (i == ex7.F4) {
            this.r0 = true;
            this.q0 = false;
            if (mk6Var != null) {
                mk6Var.O(true, false);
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

    public final void e0() {
        ie ieVar;
        if (this.c0 != null && (ieVar = this.h0) != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ieVar.getLayoutParams();
            if (layoutParams != null) {
                int i = layoutParams.height;
                int i2 = this.L0;
                if (i != i2) {
                    layoutParams.height = i2;
                    ieVar.setLayoutParams(layoutParams);
                }
            }
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ((p8a) ((vn2) this.c0).b).getLayoutParams();
            if (layoutParams2 != null && layoutParams2.height != getMapContentHeight() - this.Z0) {
                layoutParams2.height = getMapContentHeight() - this.Z0;
                ((p8a) ((vn2) this.c0).b).setLayoutParams(layoutParams2);
            }
            this.i0.P(this.K0);
            ov ovVar = this.j0;
            ci9 N = ovVar.N(0);
            if (N != null) {
                View view = N.a;
                if (view.getLayoutParams() != null && view.getLayoutParams().height != this.K0) {
                    view.getLayoutParams().height = this.K0;
                    view.requestLayout();
                }
            }
            y32 y32Var = this.n0;
            y32Var.M = 0;
            y32Var.o1();
            ovVar.requestLayout();
            x0();
        }
    }

    @Override
    public final void f(Canvas canvas, RectF rectF) {
        Canvas canvas2;
        p8a p8aVar;
        h(canvas, rectF, this.O, false);
        ie ieVar = this.h0;
        if (ieVar != null && ieVar.getVisibility() == 0 && ieVar.getAlpha() > 0.0f) {
            float x = ieVar.getX();
            float y = ieVar.getY();
            float measuredWidth = x + ieVar.getMeasuredWidth();
            float measuredHeight = (ieVar.getMeasuredHeight() + y) - this.S0;
            if (measuredHeight > y && rectF.intersects(x, y, measuredWidth, measuredHeight)) {
                canvas.save();
                canvas.clipRect(x, y, measuredWidth, measuredHeight);
                int u0 = yle.u0(yle.b5, this.c);
                Paint paint = this.W;
                paint.setColor(u0);
                canvas2 = canvas;
                canvas2.drawRect(x, y, measuredWidth, measuredHeight, paint);
                if (!this.R) {
                    mq5 mq5Var = this.c0;
                    if (mq5Var != null) {
                        p8aVar = (p8a) ((vn2) mq5Var).b;
                    } else {
                        p8aVar = null;
                    }
                    if (p8aVar != null && p8aVar.getParent() == ieVar && p8aVar.getVisibility() == 0 && p8aVar.getAlpha() > 0.0f) {
                        TextureView textureView = this.T;
                        if ((textureView != null && textureView.isAttachedToWindow()) || this.U) {
                            h(canvas2, rectF, p8aVar, false);
                        } else if (this.S != null) {
                            float x2 = p8aVar.getX() + x;
                            float y2 = p8aVar.getY() + y;
                            float x3 = p8aVar.getX() + x + p8aVar.getWidth();
                            float y3 = p8aVar.getY() + y + p8aVar.getHeight();
                            RectF rectF2 = this.a0;
                            rectF2.set(x2, y2, x3, y3);
                            this.S.a(canvas2, rectF2, p8aVar.getAlpha());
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
        r7 r7Var = this.N;
        if (r7Var != null) {
            r7Var.setIconColor(yle.u0(yle.dj, this.c));
            this.N.J(yle.u0(yle.A8, this.c));
            this.N.P(yle.u0(yle.z8, this.c), true);
            this.N.P(yle.u0(yle.y8, this.c), false);
        }
        if (this.b0 != null) {
            if (yle.I.o() || nm.B(yle.u0(yle.X5, this.c)) < 0.721f) {
                z = true;
            } else {
                z = false;
            }
            boolean z2 = this.o0;
            if (z) {
                if (!z2) {
                    this.o0 = true;
                    this.b0.i(((jbi) a.j()).loadRawResourceStyle(a.b, 2131624104));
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
            ov ovVar = this.j0;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ovVar.getLayoutParams();
            layoutParams.topMargin = N0;
            ovVar.setLayoutParams(layoutParams);
            ie ieVar = this.h0;
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ieVar.getLayoutParams();
            layoutParams2.topMargin = 0;
            layoutParams2.height = this.L0;
            ieVar.setLayoutParams(layoutParams2);
            ch9 ch9Var = this.k0;
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) ch9Var.getLayoutParams();
            layoutParams3.topMargin = N0;
            ch9Var.setLayoutParams(layoutParams3);
            int i = this.K0;
            mk6 mk6Var = this.i0;
            mk6Var.P(i);
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) ((p8a) ((vn2) this.c0).b).getLayoutParams();
            if (layoutParams4 != null) {
                layoutParams4.height = nm.M(10.0f) + this.L0;
                ((p8a) ((vn2) this.c0).b).setLayoutParams(layoutParams4);
            }
            mk6Var.f();
            x0();
        }
    }

    @Override
    public int getButtonsHideOffset() {
        return nm.M(56.0f);
    }

    @Override
    public int getCurrentItemTop() {
        ov ovVar = this.j0;
        if (ovVar.getChildCount() <= 0) {
            return Integer.MAX_VALUE;
        }
        int i = 0;
        mg9 mg9Var = (mg9) ovVar.N(0);
        if (mg9Var != null) {
            i = Math.max((int) mg9Var.a.getY(), 0);
        }
        return nm.M(56.0f) + i;
    }

    @Override
    public int getFirstOffset() {
        return nm.M(56.0f) + getListTopPadding();
    }

    @Override
    public int getListTopPadding() {
        return this.j0.getPaddingTop();
    }

    @Override
    public int getSheetTopMoveDelta() {
        return nm.M(11.0f);
    }

    @Override
    public ArrayList<cne> getThemeDescriptions() {
        EditTextBoldCursor editTextBoldCursor;
        ArrayList<cne> arrayList = new ArrayList<>();
        v20 v20Var = new v20(this, (byte) 3);
        arrayList.add(new cne(this.h0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.b5));
        int i = yle.u5;
        ov ovVar = this.j0;
        arrayList.add(new cne(ovVar, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i));
        nva nvaVar = this.Q;
        if (nvaVar != null) {
            editTextBoldCursor = nvaVar.getSearchField();
        } else {
            editTextBoldCursor = null;
        }
        arrayList.add(new cne(editTextBoldCursor, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.d5));
        int i2 = yle.fj;
        ImageView imageView = this.M;
        arrayList.add(new cne(imageView, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i2));
        int i3 = yle.gj;
        arrayList.add(new cne(imageView, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i3));
        int i4 = yle.dj;
        r7 r7Var = this.N;
        arrayList.add(new cne(r7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, v20Var, i4));
        arrayList.add(new cne(r7Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i2));
        arrayList.add(new cne(r7Var, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i3));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.bj));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.cj));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.hj));
        arrayList.add(new cne(ovVar, 393216, new Class[]{yea.class}, new String[]{"imageView"}, (Drawable[]) null, (bne) null, yle.Wi));
        arrayList.add(new cne(ovVar, 393216, new Class[]{yea.class}, new String[]{"imageView"}, (Drawable[]) null, (bne) null, yle.Zi));
        arrayList.add(new cne(ovVar, 393248, new Class[]{yea.class}, new String[]{"imageView"}, (Drawable[]) null, (bne) null, yle.Vi));
        arrayList.add(new cne(ovVar, 393248, new Class[]{yea.class}, new String[]{"imageView"}, (Drawable[]) null, (bne) null, yle.Yi));
        arrayList.add(new cne(ovVar, 196608, new Class[]{al6.class}, new String[]{"frameLayout"}, (Drawable[]) null, (bne) null, yle.zi));
        return arrayList;
    }

    public final boolean h0() {
        t12 t12Var = this.d.E2;
        if (t12Var != null && t12Var.getVisibility() != 8) {
            return true;
        }
        return false;
    }

    public final void i0(k85 k85Var) {
        PackageManager packageManager;
        this.b0 = k85Var;
        p52 p52Var = new p52(this, (byte) 4);
        kf4 kf4Var = k85Var.a;
        t15 t15Var = new t15(p52Var, (byte) 9);
        kf4Var.getClass();
        try {
            ybh ybhVar = (ybh) kf4Var.b;
            xag xagVar = new xag(t15Var, (char) 0);
            Parcel R = ybhVar.R();
            smg.c(R, xagVar);
            ybhVar.V(R, 42);
            if (yle.I.o() || nm.B(yle.u0(yle.X5, this.c)) < 0.721f) {
                this.o0 = true;
                this.b0.i(((jbi) a.j()).loadRawResourceStyle(a.b, 2131624104));
            }
            if (this.b0 != null) {
                Location location = new Location("network");
                this.D0 = location;
                location.setLatitude(20.659322d);
                this.D0.setLongitude(-11.40625d);
                try {
                    this.b0.k(true);
                } catch (Exception e) {
                    ug4.g(e, true);
                }
                this.b0.g().B0();
                this.b0.g().C0();
                this.b0.g().y0();
                this.b0.l(new q52(this));
                k85 k85Var2 = this.b0;
                p52 p52Var2 = new p52(this, (byte) 5);
                kf4 kf4Var2 = k85Var2.a;
                t15 t15Var2 = new t15(p52Var2, (byte) 7);
                kf4Var2.getClass();
                try {
                    ybh ybhVar2 = (ybh) kf4Var2.b;
                    xag xagVar2 = new xag(t15Var2, (byte) 0, false);
                    Parcel R2 = ybhVar2.R();
                    smg.c(R2, xagVar2);
                    ybhVar2.V(R2, 99);
                    k85 k85Var3 = this.b0;
                    v52 v52Var = new v52(this, (byte) 1);
                    kf4 kf4Var3 = k85Var3.a;
                    t15 t15Var3 = new t15(v52Var, (byte) 5);
                    kf4Var3.getClass();
                    try {
                        ybh ybhVar3 = (ybh) kf4Var3.b;
                        xag xagVar3 = new xag(t15Var3, (byte) 0);
                        Parcel R3 = ybhVar3.R();
                        smg.c(R3, xagVar3);
                        ybhVar3.V(R3, 36);
                        this.b0.m(new ay1((byte) 10));
                        u0();
                        nm.i3(new p52(this, (byte) 6), 200L);
                        if (this.p0 && getParentActivity() != null) {
                            this.p0 = false;
                            Activity parentActivity = getParentActivity();
                            if (parentActivity == null || (packageManager = parentActivity.getPackageManager()) == null || packageManager.hasSystemFeature("android.hardware.location.gps")) {
                                try {
                                    if (!((LocationManager) a.b.getSystemService("location")).isProviderEnabled("gps")) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getParentActivity());
                                        int i = yle.F5;
                                        alertDialog$Builder.l(2131624140, 72, yle.u0(i, this.c), null);
                                        alertDialog$Builder.m(i, this.c);
                                        alertDialog$Builder.a.X = fj6.M0(2131749189, null);
                                        alertDialog$Builder.j(fj6.M0(2131751729, null), new q52(this));
                                        alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                                        alertDialog$Builder.o();
                                    }
                                } catch (Exception e2) {
                                    ug4.g(e2, true);
                                }
                            } else {
                                return;
                            }
                        }
                        x0();
                    } catch (RemoteException e3) {
                        i3g.k(e3);
                    }
                } catch (RemoteException e4) {
                    i3g.k(e4);
                }
            }
        } catch (RemoteException e5) {
            i3g.k(e5);
        }
    }

    @Override
    public final void j(ArrayList arrayList) {
        p8a p8aVar;
        arrayList.add(this.O);
        arrayList.add(this.h0);
        mq5 mq5Var = this.c0;
        if (mq5Var != null) {
            p8aVar = (p8a) ((vn2) mq5Var).b;
        } else {
            p8aVar = null;
        }
        arrayList.add(p8aVar);
        arrayList.add(this.g0);
        arrayList.add(this.m0);
        super.j(arrayList);
        arrayList.add(this.k0);
    }

    public final void j0(mq5 mq5Var) {
        if (this.c0 != null && getParentActivity() != null) {
            try {
                ((vn2) mq5Var).z();
                ((jbi) a.j()).initializeMaps(a.b);
                ((vn2) this.c0).q(new v52(this, (byte) 0));
                this.A0 = true;
                if (this.B0) {
                    ((vn2) this.c0).D();
                }
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
    }

    @Override
    public final boolean k() {
        return true;
    }

    public final void k0(yv1 yv1Var, ule uleVar, int i) {
        TLRPC.TL_messageMediaVenue H = this.l0.H(i);
        if (H != null) {
            byte b = this.J0;
            w22 w22Var = this.d;
            if (b != 7) {
                w22Var.k2.y(true);
                k3c k3cVar = H.geo;
                w0(k3cVar.lat, k3cVar._long);
            } else if (this.I0 != null) {
                if (yv1Var != null && yv1Var.f8()) {
                    qk.I(getParentActivity(), yv1Var.a(), new u52(this, H, (byte) 0), uleVar);
                    return;
                }
                this.I0.c(H, this.J0, true, 0, 0L);
                w22Var.W(true);
            }
        }
    }

    @Override
    public final boolean l() {
        return true;
    }

    public final void l0(ule uleVar) {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null && parentActivity.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
            qk.A(getParentActivity()).show();
        } else if (this.C0 != null && this.b0 != null) {
            int i = yle.ej;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            ImageView imageView = this.M;
            ane.s(imageView, i, uleVar, mode);
            imageView.setTag(Integer.valueOf(i));
            this.i0.L(null);
            this.G0 = false;
            d0(((jbi) a.j()).newCameraUpdateLatLng(new pq5(this.C0.getLatitude(), this.C0.getLongitude())));
        }
    }

    public final void m0(yv1 yv1Var, TLRPC.TL_messageMediaGeo tL_messageMediaGeo, ule uleVar, Long l) {
        if (yv1Var != null && yv1Var.f8()) {
            qk.I(getParentActivity(), yv1Var.a(), new ag(this, tL_messageMediaGeo, l, (byte) 23), uleVar);
            return;
        }
        this.I0.c(tL_messageMediaGeo, this.J0, true, 0, l.longValue());
        this.d.W(true);
    }

    public final void n0(yv1 yv1Var, TLRPC.TL_messageMediaVenue tL_messageMediaVenue, ule uleVar) {
        if (yv1Var != null && yv1Var.f8()) {
            qk.I(getParentActivity(), yv1Var.a(), new u52(this, tL_messageMediaVenue, (byte) 1), uleVar);
            return;
        }
        this.I0.c(tL_messageMediaVenue, this.J0, true, 0, 0L);
        this.d.W(true);
    }

    public final void o0(yv1 yv1Var, ule uleVar, int i) {
        b62 b62Var;
        yv1 yv1Var2;
        ule uleVar2;
        k2d k2dVar;
        TLRPC.TL_messageMediaVenue tL_messageMediaVenue;
        TLRPC.TL_messageMediaVenue tL_messageMediaVenue2;
        mk6 mk6Var = this.i0;
        w22 w22Var = this.d;
        byte b = this.J0;
        if (b == 7) {
            if (i == 1 && (tL_messageMediaVenue2 = mk6Var.Y) != null) {
                this.I0.c(tL_messageMediaVenue2, b, true, 0, 0L);
                w22Var.W(true);
                return;
            } else if (i == 2 && (tL_messageMediaVenue = mk6Var.Z) != null) {
                this.I0.c(tL_messageMediaVenue, b, true, 0, 0L);
                w22Var.W(true);
                return;
            } else {
                b62Var = this;
                yv1Var2 = yv1Var;
                uleVar2 = uleVar;
            }
        } else if (i == 1) {
            if (this.I0 != null && this.D0 != null) {
                TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                ?? tLObject = new TLObject();
                tL_messageMediaGeo.geo = tLObject;
                tLObject.lat = nm.c0(this.D0.getLatitude());
                tL_messageMediaGeo.geo._long = nm.c0(this.D0.getLongitude());
                qk.X(w22Var.Q2, w22Var.k0(), w22Var.f0() + 1, new bw0(this, yv1Var, tL_messageMediaGeo, uleVar, (byte) 4));
                return;
            } else if (this.r0) {
                qk.A(getParentActivity()).show();
                return;
            } else {
                return;
            }
        } else {
            b62Var = this;
            yv1Var2 = yv1Var;
            uleVar2 = uleVar;
            if (i == 2 && b == 1) {
                zk6 locationController = b62Var.getLocationController();
                long j = b62Var.t0;
                if (locationController.i(j)) {
                    b62Var.getLocationController().k(j);
                    w22Var.W(true);
                    return;
                } else if (b62Var.C0 == null && b62Var.r0) {
                    qk.A(b62Var.getParentActivity()).show();
                    return;
                } else if (b62Var.I0 != null && b62Var.getParentActivity() != null && b62Var.C0 != null) {
                    if (gj3.D(j)) {
                        k2dVar = w22Var.n1.getMessagesController().b2(Long.valueOf(j));
                    } else {
                        k2dVar = null;
                    }
                    qk.B(b62Var.getParentActivity(), false, k2dVar, new rg1(b62Var, (byte) 1), b62Var.c).show();
                    return;
                } else {
                    return;
                }
            }
        }
        Object I = mk6Var.I(i);
        if (I instanceof TLRPC.TL_messageMediaVenue) {
            qk.X(w22Var.Q2, w22Var.k0(), w22Var.f0() + 1, new bw0(b62Var, yv1Var2, (TLRPC.TL_messageMediaVenue) I, uleVar2, (byte) 5));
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
        w22 w22Var = this.d;
        if (w22Var != null && w22Var.n1 != null) {
            v0(location);
            mk6 mk6Var = this.i0;
            if (mk6Var != null && (((b = this.J0) == 7 || b == 8) && !this.G0)) {
                mk6Var.L(this.D0);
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
            mk6 mk6Var = this.i0;
            w22 w22Var = this.d;
            if (checkSelfPermission != 0) {
                String[] strArr = (!w22Var.S0 || w22Var.B4 == null || Build.VERSION.SDK_INT < 29) ? new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"} : new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_MEDIA_LOCATION"};
                this.q0 = true;
                if (mk6Var != null) {
                    mk6Var.O(this.r0, true);
                }
                parentActivity.requestPermissions(strArr, 2);
            } else if (Build.VERSION.SDK_INT >= 29 && w22Var.S0 && w22Var.B4 != null && parentActivity.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION") != 0) {
                this.q0 = true;
                if (mk6Var != null) {
                    mk6Var.O(this.r0, true);
                }
                parentActivity.requestPermissions(new String[]{"android.permission.ACCESS_MEDIA_LOCATION"}, 211);
            }
        }
    }

    public final void s0() {
        SurfaceView surfaceView;
        mq5 mq5Var;
        SurfaceView surfaceView2;
        if (this.S != null && this.c0 != null && !this.U) {
            TextureView textureView = this.T;
            if ((textureView == null || !textureView.isAttachedToWindow()) && (((surfaceView = this.S.d) == null || !surfaceView.isAttachedToWindow()) && this.S != null && (mq5Var = this.c0) != null)) {
                p8a p8aVar = (p8a) ((vn2) mq5Var).b;
                TextureView textureView2 = (TextureView) es6.b(p8aVar, TextureView.class);
                this.T = textureView2;
                if (textureView2 == null) {
                    surfaceView2 = (SurfaceView) es6.b(p8aVar, SurfaceView.class);
                } else {
                    surfaceView2 = null;
                }
                es6 es6Var = this.S;
                if (es6Var.d != surfaceView2) {
                    es6Var.d = surfaceView2;
                    es6Var.c();
                }
                TextureView textureView3 = this.T;
                if (textureView3 != null && textureView3 != null) {
                    TextureView.SurfaceTextureListener surfaceTextureListener = textureView3.getSurfaceTextureListener();
                    if (!(surfaceTextureListener instanceof a62)) {
                        this.T.setSurfaceTextureListener(new a62(this, surfaceTextureListener));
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
                if (!(surfaceTextureListener2 instanceof a62)) {
                    this.T.setSurfaceTextureListener(new a62(this, surfaceTextureListener2));
                }
            }
        }
    }

    public void setDelegate(z52 z52Var) {
        this.I0 = z52Var;
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
        x0();
    }

    public final void t0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b62.t0():void");
    }

    public final void u0() {
        b62 b62Var;
        w22 w22Var = this.d;
        if (w22Var.S0) {
            if (w22Var.C4 != null) {
                nm.h3(new p52(this, (byte) 2));
                return;
            } else if (!this.r0) {
                File file = w22Var.B4;
                boolean z = w22Var.A4;
                if (file != null) {
                    if (z) {
                        try {
                            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                            mediaMetadataRetriever.setDataSource(file.getAbsolutePath());
                            String extractMetadata = mediaMetadataRetriever.extractMetadata(23);
                            if (extractMetadata != null) {
                                Matcher matcher = Pattern.compile("([+\\-][0-9.]+)([+\\-][0-9.]+)").matcher(extractMetadata);
                                if (matcher.find() && matcher.groupCount() == 2) {
                                    nm.h3(new gta(this, Double.parseDouble(matcher.group(1)), Double.parseDouble(matcher.group(2)), (byte) 2));
                                    return;
                                }
                            }
                        } catch (NumberFormatException | Exception unused) {
                        }
                    } else {
                        b62Var = this;
                        float[] fArr = new float[2];
                        if (new ExifInterface(file.getAbsolutePath()).getLatLong(fArr)) {
                            nm.h3(new bz1(b62Var, fArr, (byte) 19));
                            return;
                        }
                        Location lastLocation = b62Var.getLastLocation();
                        b62Var.C0 = lastLocation;
                        b62Var.v0(lastLocation);
                        return;
                    }
                }
                b62Var = this;
                Location lastLocation2 = b62Var.getLastLocation();
                b62Var.C0 = lastLocation2;
                b62Var.v0(lastLocation2);
                return;
            } else {
                nm.h3(new p52(this, (byte) 8));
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
            ug4.g(e, true);
        }
        nva nvaVar = this.Q;
        if (nvaVar != null) {
            try {
                if (nvaVar.getSearchField() != null) {
                    nvaVar.getSearchField().setCursorColor(yle.u0(yle.d5, this.c));
                }
            } catch (Exception e2) {
                ug4.g(e2, true);
            }
        }
    }

    public final void v0(Location location) {
        if (location != null) {
            Location location2 = new Location(location);
            this.C0 = location2;
            k85 k85Var = this.b0;
            mk6 mk6Var = this.i0;
            if (k85Var != null) {
                pq5 pq5Var = new pq5(location.getLatitude(), location.getLongitude());
                if (mk6Var != null) {
                    mk6Var.M(this.C0);
                }
                if (!this.G0) {
                    this.D0 = new Location(location);
                    if (this.H0) {
                        d0(((jbi) a.j()).newCameraUpdateLatLng(pq5Var));
                        return;
                    }
                    this.H0 = true;
                    this.b0.h(((jbi) a.j()).newCameraUpdateLatLngZoom(pq5Var, this.b0.e() - 4.0f));
                    return;
                }
                return;
            }
            mk6Var.M(location2);
        }
    }

    @Override
    public final void w() {
        ex7.e().n(this, ex7.E4);
        ex7.e().n(this, ex7.F4);
        this.R = true;
        ie ieVar = this.h0;
        if (ieVar != null) {
            ieVar.invalidate();
        }
        es6 es6Var = this.S;
        if (es6Var != null) {
            es6Var.i = true;
            es6Var.g = false;
            es6Var.f();
            es6Var.d = null;
            es6Var.e = null;
            es6Var.f = null;
            this.S = null;
        }
        TextureView textureView = this.T;
        if (textureView != null && (textureView.getSurfaceTextureListener() instanceof a62)) {
            TextureView textureView2 = this.T;
            textureView2.setSurfaceTextureListener(((a62) textureView2.getSurfaceTextureListener()).a);
        }
        this.T = null;
        this.V = false;
        try {
            k85 k85Var = this.b0;
            if (k85Var != null) {
                k85Var.k(false);
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
        mq5 mq5Var = this.c0;
        w22 w22Var = this.d;
        if (mq5Var != null) {
            ((p8a) ((vn2) mq5Var).b).setTranslationY((-w22Var.b.getHeight()) * 3);
        }
        try {
            mq5 mq5Var2 = this.c0;
            if (mq5Var2 != null) {
                ((vn2) mq5Var2).C();
            }
        } catch (Exception unused) {
        }
        try {
            mq5 mq5Var3 = this.c0;
            if (mq5Var3 != null) {
                ((vn2) mq5Var3).A();
                this.c0 = null;
            }
        } catch (Exception unused2) {
        }
        mk6 mk6Var = this.i0;
        if (mk6Var != null) {
            mk6Var.F();
        }
        y52 y52Var = this.l0;
        if (y52Var != null) {
            y52Var.F();
        }
        w22Var.k2.y(true);
        w22Var.k2.E().removeView(this.Q);
    }

    public final void w0(double d, double d2) {
        hq5 newCameraUpdateLatLngZoom;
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
            pq5 pq5Var = new pq5(d, d2);
            if (i != 0 && d2 != 0.0d) {
                newCameraUpdateLatLngZoom = ((jbi) a.j()).newCameraUpdateLatLngZoom(pq5Var, this.b0.e() - 4.0f);
            } else {
                newCameraUpdateLatLngZoom = ((jbi) a.j()).newCameraUpdateLatLngZoom(pq5Var, this.b0.f());
            }
            this.d0 = newCameraUpdateLatLngZoom;
            this.b0.h(newCameraUpdateLatLngZoom);
            mk6 mk6Var = this.i0;
            if (i != 0 && d2 != 0.0d) {
                mk6Var.L(this.D0);
            } else {
                mk6Var.M(this.C0);
            }
            mk6Var.H();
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
        ie ieVar;
        if (this.c0 != null && (ieVar = this.h0) != null) {
            ov ovVar = this.j0;
            ci9 N = ovVar.N(0);
            if (N != null) {
                N.a.getTop();
            } else {
                ieVar.getMeasuredHeight();
            }
            int i = this.M0;
            if (i < 0) {
                int M = nm.M(66.0f);
                byte b = this.J0;
                if (b != 1 && b != 7 && b != 8) {
                    i = M;
                } else {
                    i = nm.M(66.0f) + M;
                }
            }
            int measuredHeight = (ovVar.getMeasuredHeight() - getBottomInset()) - i;
            this.N0 = measuredHeight;
            if (N != null) {
                int bottom = measuredHeight - N.a.getBottom();
                int childCount = ovVar.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = ovVar.getChildAt(i2);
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
            ch9 ch9Var = this.k0;
            if (z2) {
                ch9Var.setEmptyView(null);
                linearLayout.setVisibility(8);
                return;
            }
            ch9Var.setEmptyView(linearLayout);
            return;
        }
        linearLayout.setVisibility(8);
    }

    public final void z0() {
        mq5 mq5Var;
        boolean z;
        ie ieVar;
        es6 es6Var = this.S;
        if (es6Var != null && (mq5Var = this.c0) != null) {
            p8a p8aVar = (p8a) ((vn2) mq5Var).b;
            if (this.T == null && !this.U && this.V && this.B0 && !this.R && (ieVar = this.h0) != null && d65.f().a && ieVar.getVisibility() == 0 && p8aVar.getParent() != null && p8aVar.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (es6Var.g != z) {
                es6Var.g = z;
                if (z) {
                    es6Var.c();
                } else {
                    es6Var.f();
                }
            }
        }
    }
}
