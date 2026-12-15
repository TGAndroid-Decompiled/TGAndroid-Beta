package defpackage;

import android.animation.AnimatorSet;
import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.location.Location;
import android.location.LocationManager;
import android.net.Uri;
import android.opengl.GLSurfaceView;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.gms.maps.model.LatLng;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import org.telegram.messenger.IMapsProvider;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.UndoView;
public class nj6 extends e implements nv7 {
    public Location A0;
    public int B0;
    public bs2 C0;
    public r65 D0;
    public boolean E;
    public boolean E0;
    public s65 F;
    public zp5 F0;
    public bq5 G;
    public vi6 G0;
    public gq5 H;
    public TLRPC.TL_channelLocation H0;
    public bq5 I;
    public TLRPC.TL_channelLocation I0;
    public boolean J;
    public ab7 J0;
    public float K;
    public boolean K0;
    public qq4 L;
    public boolean L0;
    public double M;
    public jj6 M0;
    public boolean N;
    public final byte N0;
    public g69 O;
    public int O0;
    public b6 P;
    public hj6 P0;
    public dj6 Q;
    public wi6 Q0;
    public cv R;
    public gj6 R0;
    public dg9 S;
    public ub5 S0;
    public f62 T;
    public TL_stories.MediaArea T0;
    public View U;
    public boolean U0;
    public nb6 V;
    public boolean V0;
    public iva W;
    public Boolean W0;
    public FrameLayout X;
    public FrameLayout Y;
    public rm0 Z;
    public ImageView a;
    public final RectF a0;
    public TextView b;
    public int b0;
    public ImageView c;
    public int c0;
    public iva d;
    public TextureView d0;
    public LinearLayout e;
    public cr6 e0;
    public ImageView f;
    public final RectF f0;
    public final Paint g0;
    public TextView h;
    public int h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public boolean l0;
    public long m0;
    public TextView n;
    public boolean n0;
    public final ArrayList o0;
    public final to6 p0;
    public long q0;
    public iva r;
    public boolean r0;
    public um5 s;
    public AnimatorSet s0;
    public boolean t0;
    public boolean u0;
    public boolean v0;
    public boolean w;
    public boolean w0;
    public final UndoView[] x;
    public boolean x0;
    public boolean y;
    public boolean y0;
    public Location z0;

    public nj6(int i) {
        super(null);
        this.x = new UndoView[2];
        this.a0 = new RectF();
        this.f0 = new RectF();
        this.g0 = new Paint();
        this.j0 = true;
        this.k0 = false;
        this.l0 = true;
        this.n0 = true;
        this.o0 = new ArrayList();
        this.p0 = new to6();
        this.q0 = -1L;
        this.t0 = true;
        this.O0 = (bm.q.x - a.getCurrentActionBarHeight()) - bm.M(66.0f);
        this.V0 = true;
        this.N0 = i;
        bm.b0();
    }

    public static jq5 A0(jq5 jq5Var, double d, double d2) {
        double d3 = jq5Var.a;
        return new jq5(d3 + Math.toDegrees(d / 6366198.0d), jq5Var.b + Math.toDegrees(d2 / (Math.cos(Math.toRadians(d3)) * 6366198.0d)));
    }

    public static View m0(View view, Class cls) {
        if (cls.isInstance(view)) {
            return (View) cls.cast(view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                View m0 = m0(viewGroup.getChildAt(i), cls);
                if (m0 != null) {
                    return m0;
                }
            }
            return null;
        }
        return null;
    }

    public final boolean B0() {
        GLSurfaceView gLSurfaceView;
        gq5 gq5Var = this.H;
        if (gq5Var != null && (gLSurfaceView = (GLSurfaceView) ((mo2) gq5Var).f) != null && !this.J) {
            gLSurfaceView.queueEvent(new z76(this, gLSurfaceView, (byte) 14));
            return true;
        }
        return false;
    }

    public final void C0(ij6 ij6Var) {
        double d;
        double d2;
        TLRPC.Message message;
        if (ij6Var != null && (message = ij6Var.b) != null) {
            TLRPC.GeoPoint geoPoint = message.media.geo;
            d = geoPoint.lat;
            d2 = geoPoint._long;
        } else {
            ab7 ab7Var = this.J0;
            if (ab7Var != null) {
                TLRPC.GeoPoint geoPoint2 = ab7Var.k.media.geo;
                d = geoPoint2.lat;
                d2 = geoPoint2._long;
            } else {
                TLRPC.GeoPoint geoPoint3 = this.H0.geo_point;
                d = geoPoint3.lat;
                d2 = geoPoint3._long;
            }
        }
        boolean z = o21.a;
        org.telegram.messenger.a.q();
        if (this.z0 != null) {
            try {
                getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(Locale.US, "http://maps.google.com/maps?saddr=%f,%f&daddr=%f,%f", Double.valueOf(this.z0.getLatitude()), Double.valueOf(this.z0.getLongitude()), Double.valueOf(d), Double.valueOf(d2)))));
                return;
            } catch (Exception e) {
                bg4.g(e, true);
                return;
            }
        }
        try {
            getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(Locale.US, "http://maps.google.com/maps?saddr=&daddr=%f,%f", Double.valueOf(d), Double.valueOf(d2)))));
        } catch (Exception e2) {
            bg4.g(e2, true);
        }
    }

    public final void D0(final boolean z) {
        final TLRPC.User user;
        if (this.M0 != null && !k0() && getParentActivity() != null && this.z0 != null && h0()) {
            if (si3.D(this.m0)) {
                user = getMessagesController().X1(Long.valueOf(this.m0));
            } else {
                user = null;
            }
            showDialog(dk.B(getParentActivity(), z, user, new sl7() {
                @Override
                public final void a(int i) {
                    boolean z2 = z;
                    nj6.this.x0(i, user, z2);
                }
            }, null));
        }
    }

    public final void E0() {
        SurfaceView surfaceView;
        SurfaceView surfaceView2;
        if (this.e0 != null && this.H != null) {
            TextureView textureView = this.d0;
            if ((textureView == null || !textureView.isAttachedToWindow()) && ((surfaceView = this.e0.d) == null || !surfaceView.isAttachedToWindow())) {
                m7a m7aVar = (m7a) ((mo2) this.H).b;
                TextureView textureView2 = (TextureView) m0(m7aVar, TextureView.class);
                this.d0 = textureView2;
                cr6 cr6Var = this.e0;
                if (textureView2 == null) {
                    surfaceView2 = (SurfaceView) m0(m7aVar, SurfaceView.class);
                } else {
                    surfaceView2 = null;
                }
                if (cr6Var.d != surfaceView2) {
                    cr6Var.d = surfaceView2;
                    cr6Var.c();
                }
                TextureView textureView3 = this.d0;
                if (textureView3 != null) {
                    TextureView.SurfaceTextureListener surfaceTextureListener = textureView3.getSurfaceTextureListener();
                    if (!(surfaceTextureListener instanceof kj6)) {
                        this.d0.setSurfaceTextureListener(new kj6(this, surfaceTextureListener));
                    }
                }
                Q0();
            }
            TextureView textureView4 = this.d0;
            if (textureView4 == null) {
                this.e0.c();
                return;
            }
            TextureView.SurfaceTextureListener surfaceTextureListener2 = textureView4.getSurfaceTextureListener();
            if (!(surfaceTextureListener2 instanceof kj6)) {
                this.d0.setSurfaceTextureListener(new kj6(this, surfaceTextureListener2));
            }
        }
    }

    public final void F0(Location location) {
        if (location == null) {
            return;
        }
        this.z0 = new Location(location);
        ij6 ij6Var = (ij6) this.p0.f(getUserConfig().e());
        ak6 h = getLocationController().h(this.m0);
        if (ij6Var != null && h != null && ij6Var.b.id == h.b) {
            jq5 jq5Var = new jq5(location.getLatitude(), location.getLongitude());
            ij6Var.e.b(jq5Var);
            r65 r65Var = ij6Var.f;
            if (r65Var != null) {
                r65Var.b(jq5Var);
            }
            if (this.q0 == ij6Var.a) {
                this.F.b(((yef) org.telegram.messenger.a.j()).newCameraUpdateLatLng(ij6Var.e.a()));
            }
        }
        if (this.J0 == null && this.H0 == null && this.F != null) {
            jq5 jq5Var2 = new jq5(location.getLatitude(), location.getLongitude());
            dj6 dj6Var = this.Q;
            if (dj6Var != null) {
                dj6Var.M(this.z0);
            }
            if (!this.K0) {
                this.A0 = new Location(location);
                if (this.L0) {
                    this.F.b(((yef) org.telegram.messenger.a.j()).newCameraUpdateLatLng(jq5Var2));
                } else {
                    this.L0 = true;
                    this.F.h(((yef) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(jq5Var2, this.F.e() - 4.0f));
                }
            }
        } else {
            this.Q.M(this.z0);
        }
        g69 g69Var = this.O;
        if (g69Var != null) {
            g69Var.c(true);
        }
        qq4 qq4Var = this.L;
        if (qq4Var != null) {
            double latitude = this.z0.getLatitude();
            double longitude = this.z0.getLongitude();
            hk2 hk2Var = (hk2) qq4Var.b;
            LatLng latLng = new LatLng(latitude, longitude);
            hk2Var.getClass();
            try {
                e2f e2fVar = (e2f) hk2Var.a;
                Parcel R = e2fVar.R();
                jwd.b(R, latLng);
                e2fVar.V(R, 3);
            } catch (RemoteException e) {
                xad.g(e);
                return;
            }
        }
        bs2 bs2Var = this.C0;
        if (bs2Var != null) {
            bs2Var.a(this.z0);
        }
        R0(true);
        S0();
    }

    public final void G0(View view) {
        rm0 c = getBaseSimpleGlass().c.c(view, null, false);
        c.q(q4e.l(getResourceProvider()));
        c.s(bm.M(23.0f));
        c.r(bm.M(6.0f));
        view.setBackground(c);
        r9f.a(view);
    }

    public final void H0(ab7 ab7Var) {
        this.J0 = ab7Var;
        this.m0 = ab7.B0(ab7Var.k);
    }

    public final void I0(ij6 ij6Var) {
        if (ij6Var.h == null) {
            TLRPC.User user = ij6Var.c;
            TLRPC.Chat chat = ij6Var.d;
            if (user == null && chat == 0) {
                return;
            }
            ad0 ad0Var = new ad0((yxb) null);
            if (user != null) {
                ad0Var.q(user);
            } else {
                ad0Var.p(chat);
            }
            ImageReceiver imageReceiver = new ImageReceiver(null);
            imageReceiver.d = this.currentAccount;
            imageReceiver.h1 = new u64(this, ij6Var, (byte) 20);
            imageReceiver.I();
            if (user == null) {
                user = chat;
            }
            imageReceiver.U(user, ad0Var, null);
            ij6Var.h = imageReceiver;
        }
    }

    public final void J0(int i, int i2, TLRPC.User user) {
        TLRPC.TL_messageMediaGeoLive tL_messageMediaGeoLive = new TLRPC.TL_messageMediaGeoLive();
        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
        tL_messageMediaGeoLive.geo = tL_geoPoint;
        tL_geoPoint.lat = bm.c0(this.z0.getLatitude());
        tL_messageMediaGeoLive.geo._long = bm.c0(this.z0.getLongitude());
        tL_messageMediaGeoLive.heading = bk6.e(this.z0);
        int i3 = tL_messageMediaGeoLive.flags;
        tL_messageMediaGeoLive.period = i;
        tL_messageMediaGeoLive.proximity_notification_radius = i2;
        tL_messageMediaGeoLive.flags = i3 | 9;
        this.M0.b(tL_messageMediaGeoLive, this.N0, true, 0, 0L);
        if (i2 > 0) {
            this.O.M = true;
            this.c.setImageResource(2131232221);
            g69 g69Var = this.O;
            if (g69Var != null) {
                g69Var.a();
            }
            s0().k(0L, 24, Integer.valueOf(i2), user, null, null);
            return;
        }
        finishFragment();
    }

    public final void K0(boolean z, boolean z2) {
        float f;
        float f2;
        Boolean bool = this.W0;
        if (bool != null && bool.booleanValue() == z) {
            return;
        }
        this.W0 = Boolean.valueOf(z);
        TextView textView = this.b;
        float f3 = 0.0f;
        int i = 0;
        float f4 = 0.7f;
        if (!z2) {
            if (!z) {
                i = 8;
            }
            textView.setVisibility(i);
            TextView textView2 = this.b;
            if (z) {
                f3 = 1.0f;
            }
            textView2.setAlpha(f3);
            TextView textView3 = this.b;
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.7f;
            }
            textView3.setScaleX(f2);
            TextView textView4 = this.b;
            if (z) {
                f4 = 1.0f;
            }
            textView4.setScaleY(f4);
            return;
        }
        textView.setVisibility(0);
        ViewPropertyAnimator animate = this.b.animate();
        if (z) {
            f3 = 1.0f;
        }
        ViewPropertyAnimator alpha = animate.alpha(f3);
        if (z) {
            f = 1.0f;
        } else {
            f = 0.7f;
        }
        ViewPropertyAnimator scaleX = alpha.scaleX(f);
        if (z) {
            f4 = 1.0f;
        }
        scaleX.scaleY(f4).setInterpolator(f73.h).setDuration(420L).withEndAction(new clc((byte) 24, this, z)).start();
    }

    public final void L0() {
        if (this.F != null && this.y0) {
            bs2 bs2Var = this.C0;
            if (bs2Var == null) {
                try {
                    SensorManager sensorManager = (SensorManager) org.telegram.messenger.a.b.getSystemService("sensor");
                    if (sensorManager != null) {
                        if (sensorManager.getDefaultSensor(11) == null) {
                            if (sensorManager.getDefaultSensor(2) != null) {
                                if (sensorManager.getDefaultSensor(1) == null) {
                                    return;
                                }
                            } else {
                                return;
                            }
                        }
                        bs2Var = new bs2(new vi6(this, (byte) 3));
                        this.C0 = bs2Var;
                    } else {
                        return;
                    }
                } catch (Exception e) {
                    bg4.g(e, true);
                    return;
                }
            }
            bs2Var.a(this.z0);
            bs2 bs2Var2 = this.C0;
            if (!bs2Var2.f) {
                try {
                    if (bs2Var2.b == null) {
                        SensorManager sensorManager2 = (SensorManager) org.telegram.messenger.a.b.getSystemService("sensor");
                        bs2Var2.b = sensorManager2;
                        if (sensorManager2 != null) {
                            Sensor defaultSensor = sensorManager2.getDefaultSensor(11);
                            bs2Var2.c = defaultSensor;
                            if (defaultSensor == null) {
                                bs2Var2.d = bs2Var2.b.getDefaultSensor(1);
                                bs2Var2.e = bs2Var2.b.getDefaultSensor(2);
                            }
                        } else {
                            return;
                        }
                    }
                    Sensor sensor = bs2Var2.c;
                    if (sensor != null) {
                        bs2Var2.b.registerListener(bs2Var2, sensor, 1);
                    } else {
                        Sensor sensor2 = bs2Var2.d;
                        if (sensor2 != null && bs2Var2.e != null) {
                            bs2Var2.b.registerListener(bs2Var2, sensor2, 1);
                            bs2Var2.b.registerListener(bs2Var2, bs2Var2.e, 1);
                        } else {
                            return;
                        }
                    }
                    bs2Var2.f = true;
                    bs2Var2.I = 0L;
                } catch (Exception e2) {
                    bg4.g(e2, true);
                }
            }
        }
    }

    public final void M0() {
        if (this.y0 && !this.k0) {
            if (this.G0 == null) {
                zp5 onCreateLocationRequest = ((lp3) org.telegram.messenger.a.i()).onCreateLocationRequest();
                this.F0 = onCreateLocationRequest;
                ((o65) onCreateLocationRequest).c();
                ((o65) this.F0).b();
                ((o65) this.F0).a();
                this.G0 = new vi6(this, (byte) 2);
            }
            try {
                ((lp3) org.telegram.messenger.a.i()).requestLocationUpdates(this.F0, this.G0);
            } catch (Exception e) {
                bg4.g(e, true);
            }
        }
    }

    public final void N0() {
        bs2 bs2Var = this.C0;
        if (bs2Var != null && bs2Var.f) {
            bs2Var.f = false;
            bs2Var.x = false;
            try {
                bs2Var.b.unregisterListener(bs2Var);
            } catch (Exception e) {
                bg4.g(e, true);
            }
        }
    }

    public final void O0(boolean z) {
        int i;
        int i2;
        FrameLayout.LayoutParams layoutParams;
        int i3;
        eh9 M = this.R.M(0);
        if (M != null) {
            i = (int) M.a.getY();
            i2 = Math.min(i, 0) + this.O0;
            this.b0 = (this.O0 + i) - this.h0;
        } else {
            i = -this.P.getMeasuredHeight();
            this.b0 = -bm.M(41.0f);
            i2 = 0;
        }
        this.R.invalidate();
        if (((FrameLayout.LayoutParams) this.P.getLayoutParams()) != null) {
            gq5 gq5Var = this.H;
            int i4 = 4;
            if (i2 <= 0) {
                if (((m7a) ((mo2) gq5Var).b).getVisibility() == 0) {
                    ((m7a) ((mo2) this.H).b).setVisibility(4);
                    this.P.setVisibility(4);
                }
            } else if (((m7a) ((mo2) gq5Var).b).getVisibility() == 4) {
                ((m7a) ((mo2) this.H).b).setVisibility(0);
                this.P.setVisibility(0);
            }
            this.P.setTranslationY(Math.min(0, i));
            int i5 = -i;
            ((m7a) ((mo2) this.H).b).setTranslationY(Math.max(0, i5 / 2));
            FrameLayout frameLayout = this.X;
            float f = 48.0f;
            if (frameLayout != null) {
                frameLayout.setTranslationY(-Math.min(0, i));
                float l = Utilities.l((d37.x(53.0f, i2 - this.h0, bm.M(46.0f) + oh0.h(this.mSystemInsets.b)) - bm.M(7.0f)) / bm.M(48.0f));
                FrameLayout frameLayout2 = this.X;
                frameLayout2.setAlpha(l);
                int i6 = (l > 0.0f ? 1 : (l == 0.0f ? 0 : -1));
                if (i6 > 0) {
                    i3 = 0;
                } else {
                    i3 = 4;
                }
                frameLayout2.setVisibility(i3);
                FrameLayout frameLayout3 = this.Y;
                frameLayout3.setAlpha(l);
                if (i6 > 0) {
                    i4 = 0;
                }
                frameLayout3.setVisibility(i4);
                Q0();
            }
            View view = this.U;
            if (view != null) {
                if (view.getTag() != null) {
                    f = 69.0f;
                }
                int M2 = ((i2 / 2) + (i5 - bm.M(f))) - (this.h0 / 2);
                this.B0 = M2;
                view.setTranslationY(M2);
            }
            if (!z && (layoutParams = (FrameLayout.LayoutParams) ((m7a) ((mo2) this.H).b).getLayoutParams()) != null && layoutParams.height != q0()) {
                layoutParams.height = q0();
                s65 s65Var = this.F;
                if (s65Var != null) {
                    s65Var.n(bm.M(70.0f), 0, bm.M(70.0f), p0());
                }
                ((m7a) ((mo2) this.H).b).setLayoutParams(layoutParams);
            }
        }
    }

    public final void P0() {
        if (this.u0) {
            boolean z = this.w0;
            dg9 dg9Var = this.S;
            if (z) {
                dg9Var.setEmptyView(null);
                this.e.setVisibility(8);
                this.S.setVisibility(8);
                return;
            }
            dg9Var.setEmptyView(this.e);
            return;
        }
        this.e.setVisibility(8);
    }

    public final void Q0() {
        gq5 gq5Var;
        boolean z;
        b6 b6Var;
        cr6 cr6Var = this.e0;
        if (cr6Var != null && (gq5Var = this.H) != null) {
            m7a m7aVar = (m7a) ((mo2) gq5Var).b;
            if (this.d0 == null && this.y0 && !isFinishing() && (b6Var = this.P) != null && b6Var.getVisibility() == 0 && m7aVar.getParent() != null && m7aVar.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (cr6Var.g != z) {
                cr6Var.g = z;
                if (z) {
                    cr6Var.c();
                } else {
                    cr6Var.f();
                }
            }
        }
    }

    public final void R0(boolean z) {
        Location location;
        boolean z2;
        float f;
        int i;
        if (this.F != null && (location = this.z0) != null) {
            bs2 bs2Var = this.C0;
            if (bs2Var != null && bs2Var.H) {
                z2 = true;
            } else {
                z2 = false;
            }
            try {
                r65 r65Var = this.D0;
                int i2 = 2131231656;
                if (r65Var == null) {
                    xl4 xl4Var = (xl4) ((yef) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                    ((wr6) xl4Var.b).a = new LatLng(this.z0.getLatitude(), this.z0.getLongitude());
                    wr6 wr6Var = (wr6) xl4Var.b;
                    wr6Var.r = true;
                    wr6Var.e = 0.5f;
                    wr6Var.f = 0.5f;
                    if (z2) {
                        i = 2131231657;
                    } else {
                        i = 2131231656;
                    }
                    wr6Var.d = f4e.b(i);
                    this.D0 = this.F.a(xl4Var);
                    this.E0 = z2;
                } else if (z) {
                    double latitude = location.getLatitude();
                    double longitude = this.z0.getLongitude();
                    vr6 vr6Var = r65Var.a;
                    LatLng latLng = new LatLng(latitude, longitude);
                    vr6Var.getClass();
                    try {
                        hxf hxfVar = (hxf) vr6Var.a;
                        Parcel R = hxfVar.R();
                        jwd.b(R, latLng);
                        hxfVar.V(R, 3);
                    } catch (RemoteException e) {
                        throw new RuntimeException(e);
                    }
                }
                r65 r65Var2 = this.D0;
                if (r65Var2 != null) {
                    if (z2 != this.E0) {
                        if (z2) {
                            i2 = 2131231657;
                        }
                        r65Var2.a.a(f4e.b(i2));
                        this.E0 = z2;
                    }
                    r65 r65Var3 = this.D0;
                    if (z2) {
                        f = this.C0.G;
                    } else {
                        f = 0.0f;
                    }
                    r65Var3.c(f);
                }
            } catch (Exception e2) {
                bg4.g(e2, true);
            }
        }
    }

    public final void S0() {
        int i;
        boolean z;
        TLRPC.MessageMedia messageMedia;
        int i2;
        if (this.b == null) {
            return;
        }
        boolean z2 = false;
        if (this.r0) {
            K0(false, true);
            n0();
            return;
        }
        if (getConnectionsManager() != null) {
            i = getConnectionsManager().getCurrentTime();
        } else {
            i = 0;
        }
        ArrayList arrayList = this.o0;
        int size = arrayList.size();
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            TLRPC.Message message = ((ij6) arrayList.get(i4)).b;
            if (message != null && (messageMedia = message.media) != null && ((i2 = messageMedia.period) == Integer.MAX_VALUE || message.date + i2 > i)) {
                i3++;
            }
        }
        if (this.p0.f(getUserConfig().e()) != null) {
            z = true;
        } else {
            z = false;
        }
        if (this.z0 != null && !z) {
            i3++;
        }
        if (i3 >= 2) {
            z2 = true;
        }
        K0(z2, true);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(cyb.u6));
        hashSet.add(Integer.valueOf(cyb.A6));
        hashSet.add(Integer.valueOf(cyb.h5));
        hashSet.add(Integer.valueOf(cyb.U6));
        hashSet.add(Integer.valueOf(cyb.V6));
        hashSet.add(Integer.valueOf(cyb.Bi));
        hashSet.add(Integer.valueOf(cyb.Xi));
        hashSet.add(Integer.valueOf(cyb.aj));
        hashSet.add(Integer.valueOf(cyb.O7));
        hashSet.add(Integer.valueOf(cyb.N7));
        hashSet.add(Integer.valueOf(cyb.M7));
        hashSet.add(Integer.valueOf(cyb.L7));
        hashSet.add(Integer.valueOf(cyb.K7));
        hashSet.add(Integer.valueOf(cyb.J7));
        hashSet.add(Integer.valueOf(cyb.I7));
        hashSet.add(Integer.valueOf(cyb.D7));
        hashSet.add(Integer.valueOf(cyb.X6));
        hashSet.add(Integer.valueOf(cyb.c6));
        hashSet.add(Integer.valueOf(cyb.qj));
        hashSet.add(Integer.valueOf(cyb.oj));
        hashSet.add(Integer.valueOf(cyb.pj));
    }

    @Override
    public final android.view.View createView(android.content.Context r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nj6.createView(android.content.Context):android.view.View");
    }

    public final ij6 d0(TLRPC.Message message) {
        ij6 ij6Var;
        TLRPC.GeoPoint geoPoint = message.media.geo;
        double d = geoPoint.lat;
        double d2 = geoPoint._long;
        long C1 = ab7.C1(message.from_id);
        to6 to6Var = this.p0;
        ij6 ij6Var2 = (ij6) to6Var.f(C1);
        if (ij6Var2 == null) {
            ?? obj = new Object();
            obj.b = message;
            if (message.from_id instanceof TLRPC.TL_peerUser) {
                obj.c = getMessagesController().X1(Long.valueOf(obj.b.from_id.user_id));
                obj.a = obj.b.from_id.user_id;
            } else {
                long B0 = ab7.B0(message);
                if (si3.D(B0)) {
                    obj.c = getMessagesController().X1(Long.valueOf(B0));
                } else {
                    obj.d = getMessagesController().M0(Long.valueOf(-B0));
                }
                obj.a = B0;
            }
            I0(obj);
            try {
                xl4 xl4Var = (xl4) ((yef) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                wr6 wr6Var = (wr6) xl4Var.b;
                ((wr6) xl4Var.b).a = new LatLng(d, d2);
                Bitmap j0 = j0(obj);
                ij6Var = obj;
                if (j0 != null) {
                    wr6Var.d = f4e.a(j0);
                    wr6Var.e = 0.5f;
                    wr6Var.f = 0.8010882f;
                    obj.e = this.F.a(xl4Var);
                    if (!rlc.D(obj.c)) {
                        xl4 xl4Var2 = (xl4) ((yef) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                        ((wr6) xl4Var2.b).a = new LatLng(d, d2);
                        wr6 wr6Var2 = (wr6) xl4Var2.b;
                        wr6Var2.r = true;
                        wr6Var2.e = 0.5f;
                        wr6Var2.f = 0.5f;
                        r65 a = this.F.a(xl4Var2);
                        obj.f = a;
                        int i = message.media.heading;
                        if (i != 0) {
                            a.c(i);
                            obj.f.a.a(f4e.b(2131231657));
                            obj.g = true;
                        } else {
                            a.c(0.0f);
                            obj.f.a.a(f4e.b(2131231656));
                            obj.g = false;
                        }
                    }
                    this.o0.add(obj);
                    to6Var.k(obj.a, obj);
                    ak6 h = getLocationController().h(this.m0);
                    int i2 = (obj.a > getUserConfig().e() ? 1 : (obj.a == getUserConfig().e() ? 0 : -1));
                    ij6Var = obj;
                    ij6Var = obj;
                    if (i2 == 0 && h != null) {
                        int i3 = obj.b.id;
                        ij6Var = obj;
                        if (i3 == h.b) {
                            Location location = this.z0;
                            ij6Var = obj;
                            if (location != null) {
                                double latitude = location.getLatitude();
                                double longitude = this.z0.getLongitude();
                                vr6 vr6Var = obj.e.a;
                                LatLng latLng = new LatLng(latitude, longitude);
                                vr6Var.getClass();
                                try {
                                    hxf hxfVar = (hxf) vr6Var.a;
                                    Parcel R = hxfVar.R();
                                    jwd.b(R, latLng);
                                    hxfVar.V(R, 3);
                                    ij6Var = obj;
                                } catch (RemoteException e) {
                                    throw new RuntimeException(e);
                                }
                            }
                        }
                    }
                }
            } catch (Exception e2) {
                bg4.g(e2, true);
                ij6Var = obj;
            }
        } else {
            ij6Var2.b = message;
            vr6 vr6Var2 = ij6Var2.e.a;
            LatLng latLng2 = new LatLng(d, d2);
            vr6Var2.getClass();
            try {
                hxf hxfVar2 = (hxf) vr6Var2.a;
                Parcel R2 = hxfVar2.R();
                jwd.b(R2, latLng2);
                hxfVar2.V(R2, 3);
                int i4 = (this.q0 > ij6Var2.a ? 1 : (this.q0 == ij6Var2.a ? 0 : -1));
                ij6Var = ij6Var2;
                if (i4 == 0) {
                    this.F.b(((yef) org.telegram.messenger.a.j()).newCameraUpdateLatLng(ij6Var2.e.a()));
                    ij6Var = ij6Var2;
                }
            } catch (RemoteException e3) {
                xad.g(e3);
                return null;
            }
        }
        g69 g69Var = this.O;
        if (g69Var != null) {
            g69Var.c(true);
        }
        S0();
        return ij6Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        dj6 dj6Var;
        long B0;
        dj6 dj6Var2;
        if (i == rv7.s) {
            removeSelfFromStack(true);
            return;
        }
        if (i == rv7.A4) {
            this.k0 = false;
            dj6 dj6Var3 = this.Q;
            if (dj6Var3 != null) {
                dj6Var3.O(false, false);
            }
            M0();
        } else if (i == rv7.B4) {
            this.k0 = true;
            dj6 dj6Var4 = this.Q;
            if (dj6Var4 != null) {
                dj6Var4.O(true, false);
            }
        } else if (i == rv7.I4) {
            dj6 dj6Var5 = this.Q;
            if (dj6Var5 != null) {
                dj6Var5.f();
            }
            S0();
        } else if (i == 1) {
            if (!((Boolean) objArr[2]).booleanValue() && ((Long) objArr[0]).longValue() == this.m0 && this.J0 != null) {
                ArrayList arrayList = (ArrayList) objArr[1];
                boolean z = false;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    ab7 ab7Var = (ab7) arrayList.get(i3);
                    boolean E3 = ab7Var.E3();
                    TLRPC.Message message = ab7Var.k;
                    if (E3) {
                        d0(message);
                        z = true;
                    } else if ((message.action instanceof TLRPC.TL_messageActionGeoProximityReached) && si3.D(ab7.B0(message))) {
                        this.c.setImageResource(2131232220);
                        qq4 qq4Var = this.L;
                        if (qq4Var != null) {
                            qq4Var.B();
                            this.L = null;
                        }
                    }
                }
                if (z && (dj6Var2 = this.Q) != null) {
                    dj6Var2.N(this.o0);
                }
            }
        } else if (i == rv7.o0) {
            long longValue = ((Long) objArr[0]).longValue();
            if (longValue == this.m0 && this.J0 != null) {
                ArrayList arrayList2 = (ArrayList) objArr[1];
                boolean z2 = false;
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    ab7 ab7Var2 = (ab7) arrayList2.get(i4);
                    if (ab7Var2.E3()) {
                        TLRPC.Message message2 = ab7Var2.k;
                        TLRPC.Peer peer = message2.from_id;
                        if (peer != null) {
                            B0 = ab7.C1(peer);
                        } else {
                            B0 = ab7.B0(message2);
                        }
                        ij6 ij6Var = (ij6) this.p0.f(B0);
                        if (ij6Var != null) {
                            ak6 h = getLocationController().h(longValue);
                            if (h == null || h.b != ab7Var2.f1()) {
                                TLRPC.Message message3 = ab7Var2.k;
                                ij6Var.b = message3;
                                TLRPC.GeoPoint geoPoint = message3.media.geo;
                                jq5 jq5Var = new jq5(geoPoint.lat, geoPoint._long);
                                ij6Var.e.b(jq5Var);
                                if (this.q0 == ij6Var.a) {
                                    this.F.b(((yef) org.telegram.messenger.a.j()).newCameraUpdateLatLng(ij6Var.e.a()));
                                }
                                r65 r65Var = ij6Var.f;
                                if (r65Var != null) {
                                    r65Var.a();
                                    ij6Var.f.b(jq5Var);
                                    int i5 = ab7Var2.k.media.heading;
                                    if (i5 != 0) {
                                        ij6Var.f.c(i5);
                                        if (!ij6Var.g) {
                                            ij6Var.f.a.a(f4e.b(2131231657));
                                            ij6Var.g = true;
                                        }
                                    } else if (ij6Var.g) {
                                        ij6Var.f.c(0.0f);
                                        ij6Var.f.a.a(f4e.b(2131231656));
                                        ij6Var.g = false;
                                    }
                                }
                            }
                            z2 = true;
                        }
                    }
                }
                if (z2 && (dj6Var = this.Q) != null) {
                    dj6Var.f();
                    g69 g69Var = this.O;
                    if (g69Var != null) {
                        g69Var.c(true);
                    }
                }
                if (z2) {
                    S0();
                }
            }
        }
    }

    public final void e0() {
        if (this.fragmentView != null && this.R != null) {
            uw5 uw5Var = this.mSystemInsets;
            int i = uw5Var.b;
            int i2 = uw5Var.d;
            FrameLayout frameLayout = this.X;
            if (frameLayout != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
                int h = oh0.h(i) - bm.M(6.0f);
                if (layoutParams.topMargin != h) {
                    layoutParams.topMargin = h;
                    this.X.requestLayout();
                }
            }
            this.R.setClipToPadding(false);
            this.R.setPadding(0, 0, 0, i2);
            dg9 dg9Var = this.S;
            if (dg9Var != null) {
                dg9Var.setClipToPadding(false);
                oh0.i(this.S, i, i2, a.getCurrentActionBarHeight(), 0);
            }
            if (this.fragmentView.getMeasuredHeight() > 0) {
                o0(false);
            }
        }
    }

    public final void f0(Canvas canvas, RectF rectF) {
        Canvas canvas2;
        m7a m7aVar;
        int i = cyb.b5;
        int themedColor = getThemedColor(i);
        Paint paint = this.g0;
        paint.setColor(themedColor);
        canvas.drawRect(rectF, paint);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        dg9 dg9Var = this.S;
        if (dg9Var != null && dg9Var.getVisibility() == 0) {
            dg9 dg9Var2 = this.S;
            em0.a(dg9Var2, canvas, rectF, dg9Var2, viewGroup);
            return;
        }
        if (this.P.getVisibility() == 0) {
            canvas.save();
            canvas.translate(this.P.getX(), this.P.getY());
            canvas.clipRect(0.0f, 0.0f, this.P.getWidth(), viewGroup.getHeight() - this.P.getY());
            Drawable background = this.P.getBackground();
            if (background != null) {
                background.draw(canvas);
            }
            gq5 gq5Var = this.H;
            if (gq5Var != null) {
                m7aVar = (m7a) ((mo2) gq5Var).b;
            } else {
                m7aVar = null;
            }
            if (m7aVar != null && m7aVar.getParent() == this.P && m7aVar.getVisibility() == 0 && m7aVar.getAlpha() > 0.0f) {
                TextureView textureView = this.d0;
                RectF rectF2 = this.f0;
                if (textureView != null && textureView.isAttachedToWindow() && gtc.c(this.d0, this.P, rectF2)) {
                    if (m7aVar.getAlpha() < 1.0f) {
                        canvas.saveLayerAlpha(rectF2, (int) (m7aVar.getAlpha() * 255.0f));
                    } else {
                        canvas.save();
                    }
                    canvas.translate(rectF2.left, rectF2.top);
                    this.d0.draw(canvas);
                    canvas.restore();
                } else if (this.e0 != null) {
                    rectF2.set(m7aVar.getX(), m7aVar.getY(), m7aVar.getX() + m7aVar.getWidth(), m7aVar.getY() + m7aVar.getHeight());
                    this.e0.a(canvas, rectF2, m7aVar.getAlpha());
                }
            }
            View view = this.U;
            if (view != null && view.getParent() != null && view.getVisibility() == 0 && view.getAlpha() > 0.0f) {
                canvas.save();
                canvas.translate(view.getX(), view.getY());
                view.draw(canvas);
                canvas.restore();
            }
            canvas.restore();
        }
        if (this.R.getVisibility() == 0) {
            int M = bm.M(22.0f) + a.getCurrentActionBarHeight() + this.mSystemInsets.b;
            float f = M;
            if (rectF.top >= f) {
                return;
            }
            canvas.save();
            canvas.clipRect(0.0f, Math.min(rectF.top, f), viewGroup.getWidth(), f);
            if (this.b0 < M) {
                paint.setColor(getThemedColor(i));
                paint.setAlpha(205);
                canvas2 = canvas;
                canvas2.drawRect(0.0f, Math.max(this.b0, rectF.top), viewGroup.getWidth(), f, paint);
            } else {
                canvas2 = canvas;
            }
            cv cvVar = this.R;
            em0.a(cvVar, canvas2, rectF, cvVar, viewGroup);
            canvas2.restore();
        }
    }

    @Override
    public final boolean finishFragment(boolean z) {
        if (B0()) {
            return false;
        }
        return super.finishFragment(z);
    }

    public final void g0() {
        int i;
        rm0 rm0Var = this.Z;
        if (rm0Var != null) {
            rm0Var.updateColors();
        }
        cv cvVar = this.R;
        if (cvVar != null) {
            cvVar.invalidate();
        }
        if (this.F != null) {
            if (bm.B(getThemedColor(cyb.X5)) < 0.721f) {
                i = 2131624087;
            } else {
                i = 0;
            }
            boolean z = this.i0;
            if (i != 0) {
                if (!z) {
                    this.i0 = true;
                    this.F.i(((yef) org.telegram.messenger.a.j()).loadRawResourceStyle(org.telegram.messenger.a.b, i));
                    qq4 qq4Var = this.L;
                    if (qq4Var != null) {
                        qq4Var.F(-1);
                        this.L.D(553648127);
                    }
                }
            } else if (z) {
                this.i0 = false;
                this.F.i(null);
                qq4 qq4Var2 = this.L;
                if (qq4Var2 != null) {
                    qq4Var2.F(-16777216);
                    this.L.D(536870912);
                }
            }
            E0();
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        EditTextBoldCursor editTextBoldCursor;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            UndoView[] undoViewArr = this.x;
            if (i >= undoViewArr.length) {
                break;
            }
            arrayList.add(new gzb(undoViewArr[i], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.oj));
            i++;
        }
        arrayList.add(new gzb(this.R, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.b5));
        iva ivaVar = this.r;
        if (ivaVar != null) {
            editTextBoldCursor = ivaVar.getSearchField();
        } else {
            editTextBoldCursor = null;
        }
        arrayList.add(new gzb(editTextBoldCursor, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.d5));
        arrayList.add(new gzb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.bj));
        arrayList.add(new gzb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.cj));
        arrayList.add(new gzb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.hj));
        arrayList.add(new gzb(this.R, 393216, new Class[]{zda.class}, new String[]{"imageView"}, (Drawable[]) null, (fzb) null, cyb.Wi));
        arrayList.add(new gzb(this.R, 393216, new Class[]{zda.class}, new String[]{"imageView"}, (Drawable[]) null, (fzb) null, cyb.Zi));
        arrayList.add(new gzb(this.R, 393248, new Class[]{zda.class}, new String[]{"imageView"}, (Drawable[]) null, (fzb) null, cyb.Vi));
        arrayList.add(new gzb(this.R, 393248, new Class[]{zda.class}, new String[]{"imageView"}, (Drawable[]) null, (fzb) null, cyb.Yi));
        arrayList.add(new gzb(this.R, 196608, new Class[]{ck6.class}, new String[]{"frameLayout"}, (Drawable[]) null, (fzb) null, cyb.zi));
        return arrayList;
    }

    public final boolean h0() {
        if (k0()) {
            return false;
        }
        if (getParentActivity().getPackageManager().hasSystemFeature("android.hardware.location.gps")) {
            try {
                if (!((LocationManager) org.telegram.messenger.a.b.getSystemService("location")).isProviderEnabled("gps")) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    int i = cyb.F5;
                    alertDialog$Builder.l(2131624123, 72, getThemedColor(i), null);
                    alertDialog$Builder.m(i, getResourceProvider());
                    alertDialog$Builder.a.U = hi6.M0(2131749268, null);
                    alertDialog$Builder.j(hi6.M0(2131751765, null), new vi6(this, (byte) 5));
                    alertDialog$Builder.g(hi6.M0(2131752564, null), null);
                    showDialog(alertDialog$Builder.a);
                    return false;
                }
            } catch (Exception e) {
                bg4.g(e, true);
                return true;
            }
        }
        return true;
    }

    public final void i0(int i) {
        ybf uedVar;
        if (this.F == null) {
            return;
        }
        List<nq5> asList = Arrays.asList(new nq5[]{new Object(), new Object()});
        cq5 onCreateCircleOptions = ((yef) org.telegram.messenger.a.j()).onCreateCircleOptions();
        double latitude = this.z0.getLatitude();
        double longitude = this.z0.getLongitude();
        jk2 jk2Var = (jk2) ((v64) onCreateCircleOptions).a;
        LatLng latLng = new LatLng(latitude, longitude);
        jk2Var.getClass();
        jk2Var.a = latLng;
        double d = i;
        jk2 jk2Var2 = (jk2) ((v64) onCreateCircleOptions).a;
        jk2Var2.b = d;
        if (t0()) {
            jk2Var2.d = -1771658281;
            jk2Var2.e = 476488663;
        } else {
            jk2Var2.d = -1774024971;
            jk2Var2.e = 474121973;
        }
        ArrayList arrayList = new ArrayList();
        for (nq5 nq5Var : asList) {
            if (nq5Var instanceof mq5) {
                arrayList.add(new t83(20.0f, (byte) 1));
            } else if (nq5Var instanceof lq5) {
                arrayList.add(new t83(20.0f, (byte) 0));
            }
        }
        jk2Var2.r = arrayList;
        jk2Var2.c = 2.0f;
        s65 s65Var = this.F;
        xt4 xt4Var = s65Var.a;
        xt4Var.getClass();
        try {
            sle sleVar = (sle) xt4Var.b;
            Parcel R = sleVar.R();
            jwd.b(R, jk2Var2);
            Parcel Q = sleVar.Q(R, 35);
            IBinder readStrongBinder = Q.readStrongBinder();
            int i2 = o7f.b;
            if (readStrongBinder == null) {
                uedVar = 0;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.ICircleDelegate");
                if (queryLocalInterface instanceof ybf) {
                    uedVar = (ybf) queryLocalInterface;
                } else {
                    uedVar = new ued(readStrongBinder, "com.google.android.gms.maps.model.internal.ICircleDelegate", (byte) 6);
                }
            }
            Q.recycle();
            hk2 hk2Var = new hk2(uedVar);
            qq4 qq4Var = new qq4(s65Var, hk2Var, false, (byte) 3);
            s65Var.c.put(hk2Var, qq4Var);
            this.L = qq4Var;
        } catch (RemoteException e) {
            xad.g(e);
        }
    }

    @Override
    public final boolean isLightStatusBar() {
        if (hp2.h(getThemedColor(cyb.X5)) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return false;
    }

    public final Bitmap j0(ij6 ij6Var) {
        Bitmap bitmap;
        Bitmap bitmap2 = null;
        try {
            Bitmap createBitmap = Bitmap.createBitmap(bm.M(62.0f), bm.M(85.0f), Bitmap.Config.ARGB_8888);
            try {
                createBitmap.eraseColor(0);
                Canvas canvas = new Canvas(createBitmap);
                Drawable drawable = org.telegram.messenger.a.b.getResources().getDrawable(2131231658);
                drawable.setBounds(0, 0, bm.M(62.0f), bm.M(85.0f));
                drawable.draw(canvas);
                Paint paint = new Paint(1);
                RectF rectF = new RectF();
                canvas.save();
                canvas.save();
                ad0 ad0Var = new ad0((yxb) null);
                TLRPC.User user = ij6Var.c;
                if (user != null) {
                    ad0Var.q(user);
                } else {
                    TLRPC.Chat chat = ij6Var.d;
                    if (chat != null) {
                        ad0Var.p(chat);
                    }
                }
                canvas.translate(bm.M(6.0f), bm.M(6.0f));
                ad0Var.setBounds(0, 0, bm.M(50.0f), bm.M(50.0f));
                ad0Var.draw(canvas);
                canvas.restore();
                ImageReceiver imageReceiver = ij6Var.h;
                if (imageReceiver != null && imageReceiver.C()) {
                    bitmap = ij6Var.h.n();
                } else {
                    bitmap = null;
                }
                if (bitmap != null && !bitmap.isRecycled()) {
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                    Matrix matrix = new Matrix();
                    float M = bm.M(50.0f) / bitmap.getWidth();
                    matrix.postScale(M, M);
                    matrix.postTranslate(bm.M(6.0f), bm.M(6.0f));
                    paint.setShader(bitmapShader);
                    bitmapShader.setLocalMatrix(matrix);
                    rectF.set(bm.M(6.0f), bm.M(6.0f), bm.M(56.0f), bm.M(56.0f));
                    canvas.drawRoundRect(rectF, bm.M(25.0f), bm.M(25.0f), paint);
                }
                canvas.restore();
                try {
                    canvas.setBitmap(null);
                    return createBitmap;
                } catch (Exception unused) {
                    return createBitmap;
                }
            } catch (Throwable th) {
                th = th;
                bitmap2 = createBitmap;
                bg4.g(th, true);
                return bitmap2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public boolean k0() {
        return this instanceof nv1;
    }

    public final void l0(ArrayList arrayList) {
        eq5 eq5Var;
        if (this.n0) {
            eq5Var = ((yef) org.telegram.messenger.a.j()).onCreateLatLngBoundsBuilder();
        } else {
            eq5Var = null;
        }
        int currentTime = getConnectionsManager().getCurrentTime();
        for (int i = 0; i < arrayList.size(); i++) {
            TLRPC.Message message = (TLRPC.Message) arrayList.get(i);
            int i2 = message.date;
            TLRPC.MessageMedia messageMedia = message.media;
            int i3 = messageMedia.period;
            if (i2 + i3 > currentTime || i3 == Integer.MAX_VALUE) {
                if (eq5Var != null) {
                    TLRPC.GeoPoint geoPoint = messageMedia.geo;
                    ((pd3) eq5Var).D(new jq5(geoPoint.lat, geoPoint._long));
                }
                d0(message);
                if (this.c.getVisibility() != 8 && ab7.C1(message.from_id) != getUserConfig().e()) {
                    this.c.setVisibility(0);
                    this.E = true;
                    this.c.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(180L).setListener(new px4(this, (byte) 21)).start();
                }
            }
        }
        if (eq5Var != null) {
            if (this.n0) {
                this.R.B0(0, bm.M(99.0f), null);
            }
            this.n0 = false;
            this.Q.N(this.o0);
            if (this.J0.E3()) {
                try {
                    pd3 pd3Var = (pd3) eq5Var;
                    jq5 a = pd3Var.r().a();
                    jq5 A0 = A0(a, 100.0d, 100.0d);
                    pd3Var.D(A0(a, -100.0d, -100.0d));
                    pd3Var.D(A0);
                    q65 r = pd3Var.r();
                    if (arrayList.size() > 1) {
                        try {
                            bq5 newCameraUpdateLatLngBounds = ((yef) org.telegram.messenger.a.j()).newCameraUpdateLatLngBounds(r, bm.M(113.0f));
                            this.G = newCameraUpdateLatLngBounds;
                            this.F.h(newCameraUpdateLatLngBounds);
                            this.G = null;
                        } catch (Exception e) {
                            bg4.g(e, true);
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    public final boolean n0() {
        int i;
        boolean z;
        boolean z2;
        boolean z3;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        int i2;
        boolean z4 = false;
        if (this.F != null) {
            ArrayList arrayList = new ArrayList();
            if (getConnectionsManager() != null) {
                i = getConnectionsManager().getCurrentTime();
            } else {
                i = 0;
            }
            ArrayList arrayList2 = this.o0;
            int size = arrayList2.size();
            for (int i3 = 0; i3 < size; i3++) {
                ij6 ij6Var = (ij6) arrayList2.get(i3);
                r65 r65Var = ij6Var.e;
                if (r65Var != null && (message = ij6Var.b) != null && (messageMedia = message.media) != null && ((i2 = messageMedia.period) == Integer.MAX_VALUE || message.date + i2 > i)) {
                    arrayList.add(r65Var.a());
                }
            }
            if (this.p0.f(getUserConfig().e()) != null) {
                z = true;
            } else {
                z = false;
            }
            Location location = this.z0;
            if (location != null && !z) {
                arrayList.add(new jq5(location.getLatitude(), this.z0.getLongitude()));
            }
            if (arrayList.size() >= 2) {
                try {
                    eq5 onCreateLatLngBoundsBuilder = ((yef) org.telegram.messenger.a.j()).onCreateLatLngBoundsBuilder();
                    int size2 = arrayList.size();
                    double d = -1.7976931348623157E308d;
                    int i4 = 0;
                    double d2 = Double.MAX_VALUE;
                    double d3 = Double.MAX_VALUE;
                    double d4 = -1.7976931348623157E308d;
                    while (i4 < size2) {
                        jq5 jq5Var = (jq5) arrayList.get(i4);
                        z2 = z4;
                        try {
                            ((pd3) onCreateLatLngBoundsBuilder).D(jq5Var);
                            int i5 = size2;
                            z3 = true;
                            try {
                                double d5 = jq5Var.a;
                                if (d5 < d2) {
                                    d2 = d5;
                                }
                                if (d5 > d) {
                                    d = d5;
                                }
                                double d6 = jq5Var.b;
                                if (d6 < d3) {
                                    d3 = d6;
                                }
                                if (d6 > d4) {
                                    d4 = d6;
                                }
                                i4++;
                                z4 = z2;
                                size2 = i5;
                            } catch (Exception e) {
                                e = e;
                                bg4.g(e, z3);
                                return z2;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            z3 = true;
                            bg4.g(e, z3);
                            return z2;
                        }
                    }
                    z2 = z4;
                    z3 = true;
                    double d7 = (d2 + d) / 2.0d;
                    double d8 = (d3 + d4) / 2.0d;
                    double radians = Math.toRadians(d4 - d3) * 6366198.0d * Math.cos(Math.toRadians(d7));
                    if (Math.toRadians(d - d2) * 6366198.0d < 30.0d || radians < 30.0d) {
                        pd3 pd3Var = (pd3) onCreateLatLngBoundsBuilder;
                        pd3Var.D(new jq5(1.3499999414033853E-4d + d7, d8 + Math.toDegrees(15.0d / (Math.cos(Math.toRadians(d7)) * 6366198.0d))));
                        pd3Var.D(new jq5(d7 - 1.3499999414033853E-4d, d8 + Math.toDegrees((-15.0d) / (Math.cos(Math.toRadians(d7)) * 6366198.0d))));
                    }
                    this.F.c(((yef) org.telegram.messenger.a.j()).newCameraUpdateLatLngBounds(((pd3) onCreateLatLngBoundsBuilder).r(), bm.M(60.0f)));
                    return true;
                } catch (Exception e3) {
                    e = e3;
                    z2 = z4;
                }
            }
        }
        return false;
    }

    public final void o0(boolean z) {
        int i;
        if (this.R != null) {
            int i2 = this.mSystemInsets.d;
            int measuredHeight = this.fragmentView.getMeasuredHeight();
            if (measuredHeight != 0) {
                byte b = this.N0;
                if (b == 6) {
                    this.O0 = d37.x(66.0f, measuredHeight, i2);
                } else if (b == 2) {
                    this.O0 = d37.x(73.0f, measuredHeight, i2);
                } else {
                    this.O0 = d37.x(66.0f, measuredHeight, i2);
                }
                gj6 gj6Var = this.R0;
                if (gj6Var != null && gj6Var.Y(8) > 0) {
                    this.O0 -= bm.M(200.0f);
                }
                this.c0 = bm.M(100.0f) + (measuredHeight - this.O0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.P.getLayoutParams();
                layoutParams.height = bm.M(29.0f) + this.O0;
                this.P.setLayoutParams(layoutParams);
                this.Q.P(this.O0);
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ((m7a) ((mo2) this.H).b).getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = q0();
                    s65 s65Var = this.F;
                    if (s65Var != null) {
                        s65Var.n(bm.M(70.0f), 0, bm.M(70.0f), p0());
                    }
                    ((m7a) ((mo2) this.H).b).setLayoutParams(layoutParams2);
                }
                this.Q.f();
                if (z) {
                    if (b == 3) {
                        i = 73;
                    } else if (b != 1 && b != 2) {
                        i = 0;
                    } else {
                        i = 66;
                    }
                    this.V.g1(0, -bm.M(i));
                    O0(false);
                    this.R.post(new ox1(this, i, (byte) 3));
                    return;
                }
                O0(false);
            }
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        g69 g69Var = this.O;
        if (g69Var != null) {
            if (z) {
                g69Var.a();
                return false;
            }
        } else {
            gq5 gq5Var = this.H;
            if (gq5Var != null && ((GLSurfaceView) ((mo2) gq5Var).f) != null && !this.J) {
                if (z) {
                    B0();
                }
            } else {
                return super.onBackPressed(z);
            }
        }
        return false;
    }

    @Override
    public final void onBecomeFullyHidden() {
        UndoView undoView = this.x[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        getNotificationCenter().b(this, rv7.s);
        rv7.e().b(this, rv7.A4);
        rv7.e().b(this, rv7.B4);
        rv7.e().b(this, rv7.I4);
        ab7 ab7Var = this.J0;
        if (ab7Var != null && ab7Var.E3()) {
            getNotificationCenter().b(this, 1);
            getNotificationCenter().b(this, rv7.o0);
        }
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        cr6 cr6Var = this.e0;
        if (cr6Var != null) {
            cr6Var.i = true;
            cr6Var.g = false;
            cr6Var.f();
            cr6Var.d = null;
            cr6Var.e = null;
            cr6Var.f = null;
        }
        rv7.e().n(this, rv7.A4);
        rv7.e().n(this, rv7.B4);
        rv7.e().n(this, rv7.I4);
        getNotificationCenter().n(this, rv7.s);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, rv7.o0);
        N0();
        if (this.G0 != null) {
            try {
                ((lp3) org.telegram.messenger.a.i()).removeLocationUpdates(this.G0);
            } catch (Exception e) {
                bg4.g(e, true);
            }
        }
        this.C0 = null;
        this.D0 = null;
        try {
            gq5 gq5Var = this.H;
            if (gq5Var != null) {
                ((mo2) gq5Var).y();
            }
        } catch (Exception e2) {
            bg4.g(e2, true);
        }
        UndoView undoView = this.x[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        dj6 dj6Var = this.Q;
        if (dj6Var != null) {
            dj6Var.F();
        }
        f62 f62Var = this.T;
        if (f62Var != null) {
            f62Var.F();
        }
        wi6 wi6Var = this.Q0;
        if (wi6Var != null) {
            bm.r(wi6Var);
            this.Q0 = null;
        }
        ArrayList arrayList = this.o0;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ij6 ij6Var = (ij6) arrayList.get(i);
            ImageReceiver imageReceiver = ij6Var.h;
            if (imageReceiver != null) {
                imageReceiver.K();
                ij6Var.h = null;
            }
        }
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        e0();
    }

    @Override
    public final void onLowMemory() {
        bn9 bn9Var;
        super.onLowMemory();
        gq5 gq5Var = this.H;
        if (gq5Var != null && this.x0 && (bn9Var = (bn9) ((x7c) ((m7a) ((mo2) gq5Var).b).b).b) != null) {
            try {
                acf acfVar = (acf) bn9Var.c;
                acfVar.V(acfVar.R(), 6);
            } catch (RemoteException e) {
                xad.g(e);
            }
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        gq5 gq5Var = this.H;
        if (gq5Var != null && this.x0) {
            try {
                ((mo2) gq5Var).z();
            } catch (Exception e) {
                bg4.g(e, true);
            }
        }
        UndoView undoView = this.x[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        this.y0 = false;
        N0();
        if (this.G0 != null) {
            try {
                ((lp3) org.telegram.messenger.a.i()).removeLocationUpdates(this.G0);
            } catch (Exception e2) {
                bg4.g(e2, true);
            }
        }
        Q0();
    }

    @Override
    public final void onResume() {
        Activity parentActivity;
        super.onResume();
        bm.Y2(getParentActivity(), this.classGuid);
        bm.B2(getParentActivity(), this.classGuid);
        gq5 gq5Var = this.H;
        if (gq5Var != null && this.x0) {
            try {
                ((mo2) gq5Var).B();
            } catch (Throwable th) {
                bg4.g(th, true);
            }
        }
        this.y0 = true;
        L0();
        M0();
        E0();
        o0(true);
        if (k0()) {
            this.t0 = false;
        } else if (this.t0 && (parentActivity = getParentActivity()) != null) {
            this.t0 = false;
            if (parentActivity.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                parentActivity.requestPermissions(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, 2);
            }
        }
        wi6 wi6Var = this.Q0;
        if (wi6Var != null) {
            bm.r(wi6Var);
            bm.g3(this.Q0, 5000L);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            g0();
        } catch (Exception e) {
            bg4.g(e, true);
        }
        try {
            iva ivaVar = this.r;
            if (ivaVar != null && ivaVar.getSearchField() != null) {
                this.r.getSearchField().setCursorColor(getThemedColor(cyb.d5));
            }
        } catch (Exception e2) {
            bg4.g(e2, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && !z2) {
            try {
                if (((m7a) ((mo2) this.H).b).getParent() instanceof ViewGroup) {
                    ((ViewGroup) ((m7a) ((mo2) this.H).b).getParent()).removeView((m7a) ((mo2) this.H).b);
                }
            } catch (Exception unused) {
            }
            b6 b6Var = this.P;
            if (b6Var != null) {
                b6Var.addView((m7a) ((mo2) this.H).b, 0, h3f.e(-1, q0(), 51));
                O0(false);
                z0();
                E0();
                return;
            }
            View view = this.fragmentView;
            if (view != null) {
                ((FrameLayout) view).addView((m7a) ((mo2) this.H).b, 0, h3f.e(-1, -1, 51));
            }
        }
    }

    public final int p0() {
        return bm.M(10.0f) + this.h0 + this.c0;
    }

    public final int q0() {
        return bm.M(10.0f) + this.O0 + this.c0;
    }

    public final boolean r0() {
        ArrayList arrayList = (ArrayList) getLocationController().c.f(ab7.B0(this.J0.k));
        if (arrayList != null && arrayList.isEmpty()) {
            l0(arrayList);
        } else {
            arrayList = null;
        }
        if (si3.y(this.m0)) {
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-this.m0));
            if (bf2.T(M0) && !M0.megagroup) {
                return false;
            }
        }
        TLRPC.TL_messages_getRecentLocations tL_messages_getRecentLocations = new TLRPC.TL_messages_getRecentLocations();
        long B0 = ab7.B0(this.J0.k);
        tL_messages_getRecentLocations.peer = getMessagesController().j1(B0);
        tL_messages_getRecentLocations.limit = 100;
        getConnectionsManager().sendRequest(tL_messages_getRecentLocations, new qx2(this, B0, (byte) 1));
        if (arrayList != null) {
            return true;
        }
        return false;
    }

    public final UndoView s0() {
        UndoView[] undoViewArr = this.x;
        if (undoViewArr[0].getVisibility() == 0) {
            UndoView undoView = undoViewArr[0];
            undoViewArr[0] = undoViewArr[1];
            undoViewArr[1] = undoView;
            undoView.d(2, true);
            this.P.removeView(undoViewArr[0]);
            this.P.addView(undoViewArr[0]);
        }
        return undoViewArr[0];
    }

    public final boolean t0() {
        if ((getResourceProvider() == null && cyb.I.o()) || bm.B(getThemedColor(cyb.X5)) < 0.721f) {
            return true;
        }
        return false;
    }

    public final void u0(int i) {
        float e;
        float f;
        TLRPC.TL_messageMediaVenue H = this.T.H(i);
        if (H != null && H.icon != null && this.F != null) {
            this.K0 = true;
            this.simpleActionBar.x(true);
            boolean equals = "pin".equals(H.icon);
            s65 s65Var = this.F;
            if (equals) {
                e = s65Var.e();
                f = 4.0f;
            } else {
                e = s65Var.e();
                f = 9.0f;
            }
            float f2 = e - f;
            s65 s65Var2 = this.F;
            IMapsProvider j = org.telegram.messenger.a.j();
            TLRPC.GeoPoint geoPoint = H.geo;
            s65Var2.b(((yef) j).newCameraUpdateLatLngZoom(new jq5(geoPoint.lat, geoPoint._long), f2));
            Location location = this.A0;
            if (location != null) {
                location.setLatitude(H.geo.lat);
                this.A0.setLongitude(H.geo._long);
            }
            this.Q.L(this.A0);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0() {
        wi6 wi6Var;
        getLocationController().j(this.m0);
        if (!this.isPaused && (wi6Var = this.Q0) != null) {
            bm.g3(wi6Var, 5000L);
        }
    }

    public final void w0() {
        this.glassEngine.g();
    }

    public final void x0(int i, TLRPC.User user, boolean z) {
        int i2;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        if (z) {
            ak6 h = getLocationController().h(this.m0);
            if (h != null) {
                TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
                tL_messages_editMessage.peer = getMessagesController().j1(h.a);
                tL_messages_editMessage.id = h.b;
                tL_messages_editMessage.flags |= 16384;
                TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
                tL_messages_editMessage.media = tL_inputMediaGeoLive;
                tL_inputMediaGeoLive.stopped = false;
                tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPoint();
                Location location = bk6.f(this.currentAccount).s;
                tL_messages_editMessage.media.geo_point.lat = bm.c0(location.getLatitude());
                tL_messages_editMessage.media.geo_point._long = bm.c0(location.getLongitude());
                tL_messages_editMessage.media.geo_point.accuracy_radius = (int) location.getAccuracy();
                TLRPC.InputMedia inputMedia = tL_messages_editMessage.media;
                TLRPC.InputGeoPoint inputGeoPoint = inputMedia.geo_point;
                if (inputGeoPoint.accuracy_radius != 0) {
                    inputGeoPoint.flags |= 1;
                }
                int i3 = h.g;
                int i4 = h.f;
                if (i3 != i4) {
                    inputMedia.proximity_notification_radius = i4;
                    inputMedia.flags |= 8;
                }
                inputMedia.heading = bk6.e(location);
                TLRPC.InputMedia inputMedia2 = tL_messages_editMessage.media;
                int i5 = inputMedia2.flags;
                inputMedia2.flags = i5 | 4;
                int i6 = Integer.MAX_VALUE;
                if (i == Integer.MAX_VALUE) {
                    i2 = Integer.MAX_VALUE;
                } else {
                    i2 = h.d + i;
                }
                h.d = i2;
                inputMedia2.period = i2;
                if (i != Integer.MAX_VALUE) {
                    i6 = h.c + i;
                }
                h.c = i6;
                inputMedia2.flags = i5 | 6;
                ab7 ab7Var = h.h;
                if (ab7Var != null && (message = ab7Var.k) != null && (messageMedia = message.media) != null) {
                    messageMedia.period = i2;
                    getMessagesStorage().v1(h.h.k, null, null, true);
                }
                getConnectionsManager().sendRequest(tL_messages_editMessage, null);
                rv7.e().k(rv7.I4, new Object[0]);
                return;
            }
            return;
        }
        J0(i, 0, user);
    }

    public final void y0() {
        this.glassEngine.g();
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
    }

    public final void z0() {
        SharedPreferences e1;
        int i;
        ImageView imageView = this.c;
        if (imageView != null && imageView.getVisibility() == 0 && !this.E && (i = (e1 = lj7.e1()).getInt("proximityhint", 0)) < 3) {
            e1.edit().putInt("proximityhint", i + 1).commit();
            if (si3.D(this.m0)) {
                this.s.u(hi6.a0("ProximityTooltioUser", null, 2131746254, rlc.k(getMessagesController().X1(Long.valueOf(this.m0)), true)));
            } else {
                this.s.u(hi6.M0(2131746255, null));
            }
            this.s.w();
        }
    }
}
