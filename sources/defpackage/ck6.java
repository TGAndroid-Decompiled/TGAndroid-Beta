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
import org.telegram.tlgen.TLMethod_messages_editMessage;
import org.telegram.tlgen.TLMethod_messages_getRecentLocations;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.UndoView;
public class ck6 extends e implements tw7 {
    public Location A0;
    public int B0;
    public zr2 C0;
    public c75 D0;
    public boolean E;
    public boolean E0;
    public d75 F;
    public nq5 F0;
    public pq5 G;
    public kj6 G0;
    public uq5 H;
    public TLRPC.TL_channelLocation H0;
    public pq5 I;
    public TLRPC.TL_channelLocation I0;
    public boolean J;
    public fc7 J0;
    public float K;
    public boolean K0;
    public fn4 L;
    public boolean L0;
    public double M;
    public yj6 M0;
    public boolean N;
    public final byte N0;
    public d89 O;
    public int O0;
    public b6 P;
    public wj6 P0;
    public sj6 Q;
    public lj6 Q0;
    public cv R;
    public vj6 R0;
    public bi9 S;
    public ec5 S0;
    public z52 T;
    public TL_stories.MediaArea T0;
    public View U;
    public boolean U0;
    public cc6 V;
    public boolean V0;
    public kxa W;
    public Boolean W0;
    public FrameLayout X;
    public FrameLayout Y;
    public qm0 Z;
    public ImageView a;
    public final RectF a0;
    public TextView b;
    public int b0;
    public ImageView c;
    public int c0;
    public kxa d;
    public TextureView d0;
    public LinearLayout e;
    public as6 e0;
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
    public final kp6 p0;
    public long q0;
    public kxa r;
    public boolean r0;
    public in5 s;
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

    public ck6(int i) {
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
        this.p0 = new kp6();
        this.q0 = -1L;
        this.t0 = true;
        this.O0 = (bm.q.x - a.getCurrentActionBarHeight()) - bm.M(66.0f);
        this.V0 = true;
        this.N0 = i;
        bm.b0();
    }

    public static xq5 A0(xq5 xq5Var, double d, double d2) {
        double d3 = xq5Var.a;
        return new xq5(d3 + Math.toDegrees(d / 6366198.0d), xq5Var.b + Math.toDegrees(d2 / (Math.cos(Math.toRadians(d3)) * 6366198.0d)));
    }

    public static View l0(View view, Class cls) {
        if (cls.isInstance(view)) {
            return (View) cls.cast(view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                View l0 = l0(viewGroup.getChildAt(i), cls);
                if (l0 != null) {
                    return l0;
                }
            }
            return null;
        }
        return null;
    }

    public final boolean B0() {
        GLSurfaceView gLSurfaceView;
        uq5 uq5Var = this.H;
        if (uq5Var != null && (gLSurfaceView = (GLSurfaceView) ((ko2) uq5Var).f) != null && !this.J) {
            gLSurfaceView.queueEvent(new n86(this, gLSurfaceView, (byte) 15));
            return true;
        }
        return false;
    }

    public final void C0(xj6 xj6Var) {
        double d;
        double d2;
        TLRPC.Message message;
        if (xj6Var != null && (message = xj6Var.b) != null) {
            TLRPC.GeoPoint geoPoint = message.media.geo;
            d = geoPoint.lat;
            d2 = geoPoint._long;
        } else {
            fc7 fc7Var = this.J0;
            if (fc7Var != null) {
                TLRPC.GeoPoint geoPoint2 = fc7Var.k.media.geo;
                d = geoPoint2.lat;
                d2 = geoPoint2._long;
            } else {
                TLRPC.GeoPoint geoPoint3 = this.H0.geo_point;
                d = geoPoint3.lat;
                d2 = geoPoint3._long;
            }
        }
        boolean z = l21.a;
        org.telegram.messenger.a.q();
        if (this.z0 != null) {
            try {
                getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(Locale.US, "http://maps.google.com/maps?saddr=%f,%f&daddr=%f,%f", Double.valueOf(this.z0.getLatitude()), Double.valueOf(this.z0.getLongitude()), Double.valueOf(d), Double.valueOf(d2)))));
                return;
            } catch (Exception e) {
                zf4.g(e, true);
                return;
            }
        }
        try {
            getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(Locale.US, "http://maps.google.com/maps?saddr=&daddr=%f,%f", Double.valueOf(d), Double.valueOf(d2)))));
        } catch (Exception e2) {
            zf4.g(e2, true);
        }
    }

    public final void D0(final boolean z) {
        final TLRPC.User user;
        if (this.M0 != null && !j0() && getParentActivity() != null && this.z0 != null && g0()) {
            if (qi3.D(this.m0)) {
                user = getMessagesController().Z1(Long.valueOf(this.m0));
            } else {
                user = null;
            }
            showDialog(dk.B(getParentActivity(), z, user, new xm7() {
                @Override
                public final void a(int i) {
                    boolean z2 = z;
                    ck6.this.x0(i, user, z2);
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
                k9a k9aVar = (k9a) ((ko2) this.H).b;
                TextureView textureView2 = (TextureView) l0(k9aVar, TextureView.class);
                this.d0 = textureView2;
                as6 as6Var = this.e0;
                if (textureView2 == null) {
                    surfaceView2 = (SurfaceView) l0(k9aVar, SurfaceView.class);
                } else {
                    surfaceView2 = null;
                }
                if (as6Var.d != surfaceView2) {
                    as6Var.d = surfaceView2;
                    as6Var.c();
                }
                TextureView textureView3 = this.d0;
                if (textureView3 != null) {
                    TextureView.SurfaceTextureListener surfaceTextureListener = textureView3.getSurfaceTextureListener();
                    if (!(surfaceTextureListener instanceof zj6)) {
                        this.d0.setSurfaceTextureListener(new zj6(this, surfaceTextureListener));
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
            if (!(surfaceTextureListener2 instanceof zj6)) {
                this.d0.setSurfaceTextureListener(new zj6(this, surfaceTextureListener2));
            }
        }
    }

    public final void F0(Location location) {
        if (location == null) {
            return;
        }
        this.z0 = new Location(location);
        xj6 xj6Var = (xj6) this.p0.f(getUserConfig().e());
        pk6 h = getLocationController().h(this.m0);
        if (xj6Var != null && h != null && xj6Var.b.id == h.b) {
            xq5 xq5Var = new xq5(location.getLatitude(), location.getLongitude());
            xj6Var.e.b(xq5Var);
            c75 c75Var = xj6Var.f;
            if (c75Var != null) {
                c75Var.b(xq5Var);
            }
            if (this.q0 == xj6Var.a) {
                this.F.b(((lif) org.telegram.messenger.a.j()).newCameraUpdateLatLng(xj6Var.e.a()));
            }
        }
        if (this.J0 == null && this.H0 == null && this.F != null) {
            xq5 xq5Var2 = new xq5(location.getLatitude(), location.getLongitude());
            sj6 sj6Var = this.Q;
            if (sj6Var != null) {
                sj6Var.M(this.z0);
            }
            if (!this.K0) {
                this.A0 = new Location(location);
                if (this.L0) {
                    this.F.b(((lif) org.telegram.messenger.a.j()).newCameraUpdateLatLng(xq5Var2));
                } else {
                    this.L0 = true;
                    this.F.h(((lif) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(xq5Var2, this.F.e() - 4.0f));
                }
            }
        } else {
            this.Q.M(this.z0);
        }
        d89 d89Var = this.O;
        if (d89Var != null) {
            d89Var.c(true);
        }
        fn4 fn4Var = this.L;
        if (fn4Var != null) {
            double latitude = this.z0.getLatitude();
            double longitude = this.z0.getLongitude();
            hk2 hk2Var = (hk2) fn4Var.b;
            LatLng latLng = new LatLng(latitude, longitude);
            hk2Var.getClass();
            try {
                r5f r5fVar = (r5f) hk2Var.a;
                Parcel R = r5fVar.R();
                xzd.b(R, latLng);
                r5fVar.V(R, 3);
            } catch (RemoteException e) {
                hed.f(e);
                return;
            }
        }
        zr2 zr2Var = this.C0;
        if (zr2Var != null) {
            zr2Var.a(this.z0);
        }
        R0(true);
        S0();
    }

    public final void G0(View view) {
        qm0 c = getBaseSimpleGlass().c.c(view, null, false);
        c.q(v7e.m(getResourceProvider()));
        c.s(bm.M(23.0f));
        c.r(bm.M(6.0f));
        view.setBackground(c);
        cdf.a(view);
    }

    public final void H0(fc7 fc7Var) {
        this.J0 = fc7Var;
        this.m0 = fc7.E0(fc7Var.k);
    }

    public final void I0(xj6 xj6Var) {
        if (xj6Var.h == null) {
            TLRPC.User user = xj6Var.c;
            TLRPC.Chat chat = xj6Var.d;
            if (user == null && chat == 0) {
                return;
            }
            ad0 ad0Var = new ad0((k0c) null);
            if (user != null) {
                ad0Var.q(user);
            } else {
                ad0Var.p(chat);
            }
            ImageReceiver imageReceiver = new ImageReceiver(null);
            imageReceiver.d = this.currentAccount;
            imageReceiver.h1 = new t64(this, xj6Var, (byte) 20);
            imageReceiver.H();
            if (user == null) {
                user = chat;
            }
            imageReceiver.S(user, ad0Var, null);
            xj6Var.h = imageReceiver;
        }
    }

    public final void J0(int i, int i2, TLRPC.User user) {
        TLRPC.TL_messageMediaGeoLive tL_messageMediaGeoLive = new TLRPC.TL_messageMediaGeoLive();
        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
        tL_messageMediaGeoLive.geo = tL_geoPoint;
        tL_geoPoint.lat = bm.c0(this.z0.getLatitude());
        tL_messageMediaGeoLive.geo._long = bm.c0(this.z0.getLongitude());
        tL_messageMediaGeoLive.heading = qk6.e(this.z0);
        int i3 = tL_messageMediaGeoLive.flags;
        tL_messageMediaGeoLive.period = i;
        tL_messageMediaGeoLive.proximity_notification_radius = i2;
        tL_messageMediaGeoLive.flags = i3 | 9;
        this.M0.b(tL_messageMediaGeoLive, this.N0, true, 0, 0L);
        if (i2 > 0) {
            this.O.M = true;
            this.c.setImageResource(2131232225);
            d89 d89Var = this.O;
            if (d89Var != null) {
                d89Var.a();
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
        scaleX.scaleY(f4).setInterpolator(a73.h).setDuration(420L).withEndAction(new ync((byte) 24, this, z)).start();
    }

    public final void L0() {
        if (this.F != null && this.y0) {
            zr2 zr2Var = this.C0;
            if (zr2Var == null) {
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
                        zr2Var = new zr2(new kj6(this, (byte) 3));
                        this.C0 = zr2Var;
                    } else {
                        return;
                    }
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            }
            zr2Var.a(this.z0);
            zr2 zr2Var2 = this.C0;
            if (!zr2Var2.f) {
                try {
                    if (zr2Var2.b == null) {
                        SensorManager sensorManager2 = (SensorManager) org.telegram.messenger.a.b.getSystemService("sensor");
                        zr2Var2.b = sensorManager2;
                        if (sensorManager2 != null) {
                            Sensor defaultSensor = sensorManager2.getDefaultSensor(11);
                            zr2Var2.c = defaultSensor;
                            if (defaultSensor == null) {
                                zr2Var2.d = zr2Var2.b.getDefaultSensor(1);
                                zr2Var2.e = zr2Var2.b.getDefaultSensor(2);
                            }
                        } else {
                            return;
                        }
                    }
                    Sensor sensor = zr2Var2.c;
                    if (sensor != null) {
                        zr2Var2.b.registerListener(zr2Var2, sensor, 1);
                    } else {
                        Sensor sensor2 = zr2Var2.d;
                        if (sensor2 != null && zr2Var2.e != null) {
                            zr2Var2.b.registerListener(zr2Var2, sensor2, 1);
                            zr2Var2.b.registerListener(zr2Var2, zr2Var2.e, 1);
                        } else {
                            return;
                        }
                    }
                    zr2Var2.f = true;
                    zr2Var2.I = 0L;
                } catch (Exception e2) {
                    zf4.g(e2, true);
                }
            }
        }
    }

    public final void M0() {
        if (this.y0 && !this.k0) {
            if (this.G0 == null) {
                nq5 onCreateLocationRequest = ((ue3) org.telegram.messenger.a.i()).onCreateLocationRequest();
                this.F0 = onCreateLocationRequest;
                ((z65) onCreateLocationRequest).c();
                ((z65) this.F0).b();
                ((z65) this.F0).a();
                this.G0 = new kj6(this, (byte) 2);
            }
            try {
                ((ue3) org.telegram.messenger.a.i()).requestLocationUpdates(this.F0, this.G0);
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
    }

    public final void N0() {
        zr2 zr2Var = this.C0;
        if (zr2Var != null && zr2Var.f) {
            zr2Var.f = false;
            zr2Var.x = false;
            try {
                zr2Var.b.unregisterListener(zr2Var);
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
    }

    public final void O0(boolean z) {
        int i;
        int i2;
        FrameLayout.LayoutParams layoutParams;
        int i3;
        cj9 N = this.R.N(0);
        if (N != null) {
            i = (int) N.a.getY();
            i2 = Math.min(i, 0) + this.O0;
            this.b0 = (this.O0 + i) - this.h0;
        } else {
            i = -this.P.getMeasuredHeight();
            this.b0 = -bm.M(41.0f);
            i2 = 0;
        }
        this.R.invalidate();
        if (((FrameLayout.LayoutParams) this.P.getLayoutParams()) != null) {
            uq5 uq5Var = this.H;
            int i4 = 4;
            if (i2 <= 0) {
                if (((k9a) ((ko2) uq5Var).b).getVisibility() == 0) {
                    ((k9a) ((ko2) this.H).b).setVisibility(4);
                    this.P.setVisibility(4);
                }
            } else if (((k9a) ((ko2) uq5Var).b).getVisibility() == 4) {
                ((k9a) ((ko2) this.H).b).setVisibility(0);
                this.P.setVisibility(0);
            }
            this.P.setTranslationY(Math.min(0, i));
            int i5 = -i;
            ((k9a) ((ko2) this.H).b).setTranslationY(Math.max(0, i5 / 2));
            FrameLayout frameLayout = this.X;
            float f = 48.0f;
            if (frameLayout != null) {
                frameLayout.setTranslationY(-Math.min(0, i));
                float l = Utilities.l((j47.x(53.0f, i2 - this.h0, bm.M(46.0f) + oh0.h(this.mSystemInsets.b)) - bm.M(7.0f)) / bm.M(48.0f));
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
                int M = ((i2 / 2) + (i5 - bm.M(f))) - (this.h0 / 2);
                this.B0 = M;
                view.setTranslationY(M);
            }
            if (!z && (layoutParams = (FrameLayout.LayoutParams) ((k9a) ((ko2) this.H).b).getLayoutParams()) != null && layoutParams.height != q0()) {
                layoutParams.height = q0();
                d75 d75Var = this.F;
                if (d75Var != null) {
                    d75Var.n(bm.M(70.0f), 0, bm.M(70.0f), p0());
                }
                ((k9a) ((ko2) this.H).b).setLayoutParams(layoutParams);
            }
        }
    }

    public final void P0() {
        if (this.u0) {
            boolean z = this.w0;
            bi9 bi9Var = this.S;
            if (z) {
                bi9Var.setEmptyView(null);
                this.e.setVisibility(8);
                this.S.setVisibility(8);
                return;
            }
            bi9Var.setEmptyView(this.e);
            return;
        }
        this.e.setVisibility(8);
    }

    public final void Q0() {
        uq5 uq5Var;
        boolean z;
        b6 b6Var;
        as6 as6Var = this.e0;
        if (as6Var != null && (uq5Var = this.H) != null) {
            k9a k9aVar = (k9a) ((ko2) uq5Var).b;
            if (this.d0 == null && this.y0 && !isFinishing() && (b6Var = this.P) != null && b6Var.getVisibility() == 0 && k9aVar.getParent() != null && k9aVar.getVisibility() == 0) {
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

    public final void R0(boolean z) {
        Location location;
        boolean z2;
        float f;
        int i;
        if (this.F != null && (location = this.z0) != null) {
            zr2 zr2Var = this.C0;
            if (zr2Var != null && zr2Var.H) {
                z2 = true;
            } else {
                z2 = false;
            }
            try {
                c75 c75Var = this.D0;
                int i2 = 2131231658;
                if (c75Var == null) {
                    gm3 gm3Var = (gm3) ((lif) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                    ((bt6) gm3Var.b).a = new LatLng(this.z0.getLatitude(), this.z0.getLongitude());
                    bt6 bt6Var = (bt6) gm3Var.b;
                    bt6Var.r = true;
                    bt6Var.e = 0.5f;
                    bt6Var.f = 0.5f;
                    if (z2) {
                        i = 2131231659;
                    } else {
                        i = 2131231658;
                    }
                    bt6Var.d = j7e.b(i);
                    this.D0 = this.F.a(gm3Var);
                    this.E0 = z2;
                } else if (z) {
                    double latitude = location.getLatitude();
                    double longitude = this.z0.getLongitude();
                    at6 at6Var = c75Var.a;
                    LatLng latLng = new LatLng(latitude, longitude);
                    at6Var.getClass();
                    try {
                        t0g t0gVar = (t0g) at6Var.a;
                        Parcel R = t0gVar.R();
                        xzd.b(R, latLng);
                        t0gVar.V(R, 3);
                    } catch (RemoteException e) {
                        throw new RuntimeException(e);
                    }
                }
                c75 c75Var2 = this.D0;
                if (c75Var2 != null) {
                    if (z2 != this.E0) {
                        if (z2) {
                            i2 = 2131231659;
                        }
                        c75Var2.a.a(j7e.b(i2));
                        this.E0 = z2;
                    }
                    c75 c75Var3 = this.D0;
                    if (z2) {
                        f = this.C0.G;
                    } else {
                        f = 0.0f;
                    }
                    c75Var3.c(f);
                }
            } catch (Exception e2) {
                zf4.g(e2, true);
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
            m0();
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
            TLRPC.Message message = ((xj6) arrayList.get(i4)).b;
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
        hashSet.add(Integer.valueOf(p0c.u6));
        hashSet.add(Integer.valueOf(p0c.A6));
        hashSet.add(Integer.valueOf(p0c.h5));
        hashSet.add(Integer.valueOf(p0c.U6));
        hashSet.add(Integer.valueOf(p0c.V6));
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
        hashSet.add(Integer.valueOf(p0c.qj));
        hashSet.add(Integer.valueOf(p0c.oj));
        hashSet.add(Integer.valueOf(p0c.pj));
    }

    public final xj6 c0(TLRPC.Message message) {
        xj6 xj6Var;
        TLRPC.GeoPoint geoPoint = message.media.geo;
        double d = geoPoint.lat;
        double d2 = geoPoint._long;
        long F1 = fc7.F1(message.from_id);
        kp6 kp6Var = this.p0;
        xj6 xj6Var2 = (xj6) kp6Var.f(F1);
        if (xj6Var2 == null) {
            ?? obj = new Object();
            obj.b = message;
            if (message.from_id instanceof TLRPC.TL_peerUser) {
                obj.c = getMessagesController().Z1(Long.valueOf(obj.b.from_id.user_id));
                obj.a = obj.b.from_id.user_id;
            } else {
                long E0 = fc7.E0(message);
                if (qi3.D(E0)) {
                    obj.c = getMessagesController().Z1(Long.valueOf(E0));
                } else {
                    obj.d = getMessagesController().M0(Long.valueOf(-E0));
                }
                obj.a = E0;
            }
            I0(obj);
            try {
                gm3 gm3Var = (gm3) ((lif) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                bt6 bt6Var = (bt6) gm3Var.b;
                ((bt6) gm3Var.b).a = new LatLng(d, d2);
                Bitmap i0 = i0(obj);
                xj6Var = obj;
                if (i0 != null) {
                    bt6Var.d = j7e.a(i0);
                    bt6Var.e = 0.5f;
                    bt6Var.f = 0.8010882f;
                    obj.e = this.F.a(gm3Var);
                    if (!moc.D(obj.c)) {
                        gm3 gm3Var2 = (gm3) ((lif) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                        ((bt6) gm3Var2.b).a = new LatLng(d, d2);
                        bt6 bt6Var2 = (bt6) gm3Var2.b;
                        bt6Var2.r = true;
                        bt6Var2.e = 0.5f;
                        bt6Var2.f = 0.5f;
                        c75 a = this.F.a(gm3Var2);
                        obj.f = a;
                        int i = message.media.heading;
                        if (i != 0) {
                            a.c(i);
                            obj.f.a.a(j7e.b(2131231659));
                            obj.g = true;
                        } else {
                            a.c(0.0f);
                            obj.f.a.a(j7e.b(2131231658));
                            obj.g = false;
                        }
                    }
                    this.o0.add(obj);
                    kp6Var.k(obj.a, obj);
                    pk6 h = getLocationController().h(this.m0);
                    int i2 = (obj.a > getUserConfig().e() ? 1 : (obj.a == getUserConfig().e() ? 0 : -1));
                    xj6Var = obj;
                    xj6Var = obj;
                    if (i2 == 0 && h != null) {
                        int i3 = obj.b.id;
                        xj6Var = obj;
                        if (i3 == h.b) {
                            Location location = this.z0;
                            xj6Var = obj;
                            if (location != null) {
                                double latitude = location.getLatitude();
                                double longitude = this.z0.getLongitude();
                                at6 at6Var = obj.e.a;
                                LatLng latLng = new LatLng(latitude, longitude);
                                at6Var.getClass();
                                try {
                                    t0g t0gVar = (t0g) at6Var.a;
                                    Parcel R = t0gVar.R();
                                    xzd.b(R, latLng);
                                    t0gVar.V(R, 3);
                                    xj6Var = obj;
                                } catch (RemoteException e) {
                                    throw new RuntimeException(e);
                                }
                            }
                        }
                    }
                }
            } catch (Exception e2) {
                zf4.g(e2, true);
                xj6Var = obj;
            }
        } else {
            xj6Var2.b = message;
            at6 at6Var2 = xj6Var2.e.a;
            LatLng latLng2 = new LatLng(d, d2);
            at6Var2.getClass();
            try {
                t0g t0gVar2 = (t0g) at6Var2.a;
                Parcel R2 = t0gVar2.R();
                xzd.b(R2, latLng2);
                t0gVar2.V(R2, 3);
                int i4 = (this.q0 > xj6Var2.a ? 1 : (this.q0 == xj6Var2.a ? 0 : -1));
                xj6Var = xj6Var2;
                if (i4 == 0) {
                    this.F.b(((lif) org.telegram.messenger.a.j()).newCameraUpdateLatLng(xj6Var2.e.a()));
                    xj6Var = xj6Var2;
                }
            } catch (RemoteException e3) {
                hed.f(e3);
                return null;
            }
        }
        d89 d89Var = this.O;
        if (d89Var != null) {
            d89Var.c(true);
        }
        S0();
        return xj6Var;
    }

    @Override
    public final android.view.View createView(android.content.Context r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ck6.createView(android.content.Context):android.view.View");
    }

    public final void d0() {
        if (this.fragmentView != null && this.R != null) {
            hx5 hx5Var = this.mSystemInsets;
            int i = hx5Var.b;
            int i2 = hx5Var.d;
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
            bi9 bi9Var = this.S;
            if (bi9Var != null) {
                bi9Var.setClipToPadding(false);
                oh0.i(this.S, i, i2, a.getCurrentActionBarHeight(), 0);
            }
            if (this.fragmentView.getMeasuredHeight() > 0) {
                n0(false);
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        sj6 sj6Var;
        long E0;
        sj6 sj6Var2;
        if (i == xw7.s) {
            removeSelfFromStack(true);
            return;
        }
        if (i == xw7.D4) {
            this.k0 = false;
            sj6 sj6Var3 = this.Q;
            if (sj6Var3 != null) {
                sj6Var3.O(false, false);
            }
            M0();
        } else if (i == xw7.E4) {
            this.k0 = true;
            sj6 sj6Var4 = this.Q;
            if (sj6Var4 != null) {
                sj6Var4.O(true, false);
            }
        } else if (i == xw7.L4) {
            sj6 sj6Var5 = this.Q;
            if (sj6Var5 != null) {
                sj6Var5.f();
            }
            S0();
        } else if (i == 1) {
            if (!((Boolean) objArr[2]).booleanValue() && ((Long) objArr[0]).longValue() == this.m0 && this.J0 != null) {
                ArrayList arrayList = (ArrayList) objArr[1];
                boolean z = false;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    fc7 fc7Var = (fc7) arrayList.get(i3);
                    boolean M3 = fc7Var.M3();
                    TLRPC.Message message = fc7Var.k;
                    if (M3) {
                        c0(message);
                        z = true;
                    } else if ((message.action instanceof TLRPC.TL_messageActionGeoProximityReached) && qi3.D(fc7.E0(message))) {
                        this.c.setImageResource(2131232224);
                        fn4 fn4Var = this.L;
                        if (fn4Var != null) {
                            fn4Var.C();
                            this.L = null;
                        }
                    }
                }
                if (z && (sj6Var2 = this.Q) != null) {
                    sj6Var2.N(this.o0);
                }
            }
        } else if (i == xw7.o0) {
            long longValue = ((Long) objArr[0]).longValue();
            if (longValue == this.m0 && this.J0 != null) {
                ArrayList arrayList2 = (ArrayList) objArr[1];
                boolean z2 = false;
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    fc7 fc7Var2 = (fc7) arrayList2.get(i4);
                    if (fc7Var2.M3()) {
                        TLRPC.Message message2 = fc7Var2.k;
                        TLRPC.Peer peer = message2.from_id;
                        if (peer != null) {
                            E0 = fc7.F1(peer);
                        } else {
                            E0 = fc7.E0(message2);
                        }
                        xj6 xj6Var = (xj6) this.p0.f(E0);
                        if (xj6Var != null) {
                            pk6 h = getLocationController().h(longValue);
                            if (h == null || h.b != fc7Var2.i1()) {
                                TLRPC.Message message3 = fc7Var2.k;
                                xj6Var.b = message3;
                                TLRPC.GeoPoint geoPoint = message3.media.geo;
                                xq5 xq5Var = new xq5(geoPoint.lat, geoPoint._long);
                                xj6Var.e.b(xq5Var);
                                if (this.q0 == xj6Var.a) {
                                    this.F.b(((lif) org.telegram.messenger.a.j()).newCameraUpdateLatLng(xj6Var.e.a()));
                                }
                                c75 c75Var = xj6Var.f;
                                if (c75Var != null) {
                                    c75Var.a();
                                    xj6Var.f.b(xq5Var);
                                    int i5 = fc7Var2.k.media.heading;
                                    if (i5 != 0) {
                                        xj6Var.f.c(i5);
                                        if (!xj6Var.g) {
                                            xj6Var.f.a.a(j7e.b(2131231659));
                                            xj6Var.g = true;
                                        }
                                    } else if (xj6Var.g) {
                                        xj6Var.f.c(0.0f);
                                        xj6Var.f.a.a(j7e.b(2131231658));
                                        xj6Var.g = false;
                                    }
                                }
                            }
                            z2 = true;
                        }
                    }
                }
                if (z2 && (sj6Var = this.Q) != null) {
                    sj6Var.f();
                    d89 d89Var = this.O;
                    if (d89Var != null) {
                        d89Var.c(true);
                    }
                }
                if (z2) {
                    S0();
                }
            }
        }
    }

    public final void e0(Canvas canvas, RectF rectF) {
        Canvas canvas2;
        k9a k9aVar;
        int i = p0c.b5;
        int themedColor = getThemedColor(i);
        Paint paint = this.g0;
        paint.setColor(themedColor);
        canvas.drawRect(rectF, paint);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        bi9 bi9Var = this.S;
        if (bi9Var != null && bi9Var.getVisibility() == 0) {
            bi9 bi9Var2 = this.S;
            dm0.a(bi9Var2, canvas, rectF, bi9Var2, viewGroup);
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
            uq5 uq5Var = this.H;
            if (uq5Var != null) {
                k9aVar = (k9a) ((ko2) uq5Var).b;
            } else {
                k9aVar = null;
            }
            if (k9aVar != null && k9aVar.getParent() == this.P && k9aVar.getVisibility() == 0 && k9aVar.getAlpha() > 0.0f) {
                TextureView textureView = this.d0;
                RectF rectF2 = this.f0;
                if (textureView != null && textureView.isAttachedToWindow() && rwc.c(this.d0, this.P, rectF2)) {
                    if (k9aVar.getAlpha() < 1.0f) {
                        canvas.saveLayerAlpha(rectF2, (int) (k9aVar.getAlpha() * 255.0f));
                    } else {
                        canvas.save();
                    }
                    canvas.translate(rectF2.left, rectF2.top);
                    this.d0.draw(canvas);
                    canvas.restore();
                } else if (this.e0 != null) {
                    rectF2.set(k9aVar.getX(), k9aVar.getY(), k9aVar.getX() + k9aVar.getWidth(), k9aVar.getY() + k9aVar.getHeight());
                    this.e0.a(canvas, rectF2, k9aVar.getAlpha());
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
            dm0.a(cvVar, canvas2, rectF, cvVar, viewGroup);
            canvas2.restore();
        }
    }

    public final void f0() {
        int i;
        qm0 qm0Var = this.Z;
        if (qm0Var != null) {
            qm0Var.updateColors();
        }
        cv cvVar = this.R;
        if (cvVar != null) {
            cvVar.invalidate();
        }
        if (this.F != null) {
            if (bm.B(getThemedColor(p0c.X5)) < 0.721f) {
                i = 2131624088;
            } else {
                i = 0;
            }
            boolean z = this.i0;
            if (i != 0) {
                if (!z) {
                    this.i0 = true;
                    this.F.i(((lif) org.telegram.messenger.a.j()).loadRawResourceStyle(org.telegram.messenger.a.b, i));
                    fn4 fn4Var = this.L;
                    if (fn4Var != null) {
                        fn4Var.G(-1);
                        this.L.D(553648127);
                    }
                }
            } else if (z) {
                this.i0 = false;
                this.F.i(null);
                fn4 fn4Var2 = this.L;
                if (fn4Var2 != null) {
                    fn4Var2.G(-16777216);
                    this.L.D(536870912);
                }
            }
            E0();
        }
    }

    @Override
    public final boolean finishFragment(boolean z) {
        if (B0()) {
            return false;
        }
        return super.finishFragment(z);
    }

    public final boolean g0() {
        if (j0()) {
            return false;
        }
        if (getParentActivity().getPackageManager().hasSystemFeature("android.hardware.location.gps")) {
            try {
                if (!((LocationManager) org.telegram.messenger.a.b.getSystemService("location")).isProviderEnabled("gps")) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    int i = p0c.F5;
                    alertDialog$Builder.l(2131624124, 72, getThemedColor(i), null);
                    alertDialog$Builder.m(i, getResourceProvider());
                    alertDialog$Builder.a.U = wi6.M0(2131749219, null);
                    alertDialog$Builder.j(wi6.M0(2131751762, null), new kj6(this, (byte) 5));
                    alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                    showDialog(alertDialog$Builder.a);
                    return false;
                }
            } catch (Exception e) {
                zf4.g(e, true);
                return true;
            }
        }
        return true;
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
            arrayList.add(new t1c(undoViewArr[i], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.oj));
            i++;
        }
        arrayList.add(new t1c(this.R, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.b5));
        kxa kxaVar = this.r;
        if (kxaVar != null) {
            editTextBoldCursor = kxaVar.getSearchField();
        } else {
            editTextBoldCursor = null;
        }
        arrayList.add(new t1c(editTextBoldCursor, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.d5));
        arrayList.add(new t1c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.bj));
        arrayList.add(new t1c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.cj));
        arrayList.add(new t1c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.hj));
        arrayList.add(new t1c(this.R, 393216, new Class[]{yfa.class}, new String[]{"imageView"}, (Drawable[]) null, (s1c) null, p0c.Wi));
        arrayList.add(new t1c(this.R, 393216, new Class[]{yfa.class}, new String[]{"imageView"}, (Drawable[]) null, (s1c) null, p0c.Zi));
        arrayList.add(new t1c(this.R, 393248, new Class[]{yfa.class}, new String[]{"imageView"}, (Drawable[]) null, (s1c) null, p0c.Vi));
        arrayList.add(new t1c(this.R, 393248, new Class[]{yfa.class}, new String[]{"imageView"}, (Drawable[]) null, (s1c) null, p0c.Yi));
        arrayList.add(new t1c(this.R, 196608, new Class[]{rk6.class}, new String[]{"frameLayout"}, (Drawable[]) null, (s1c) null, p0c.zi));
        return arrayList;
    }

    public final void h0(int i) {
        lff iidVar;
        if (this.F == null) {
            return;
        }
        List<br5> asList = Arrays.asList(new br5[]{new Object(), new Object()});
        qq5 onCreateCircleOptions = ((lif) org.telegram.messenger.a.j()).onCreateCircleOptions();
        double latitude = this.z0.getLatitude();
        double longitude = this.z0.getLongitude();
        jk2 jk2Var = (jk2) ((zd3) onCreateCircleOptions).a;
        LatLng latLng = new LatLng(latitude, longitude);
        jk2Var.getClass();
        jk2Var.a = latLng;
        double d = i;
        jk2 jk2Var2 = (jk2) ((zd3) onCreateCircleOptions).a;
        jk2Var2.b = d;
        if (t0()) {
            jk2Var2.d = -1771658281;
            jk2Var2.e = 476488663;
        } else {
            jk2Var2.d = -1774024971;
            jk2Var2.e = 474121973;
        }
        ArrayList arrayList = new ArrayList();
        for (br5 br5Var : asList) {
            if (br5Var instanceof ar5) {
                arrayList.add(new o83(20.0f, (byte) 1));
            } else if (br5Var instanceof zq5) {
                arrayList.add(new o83(20.0f, (byte) 0));
            }
        }
        jk2Var2.r = arrayList;
        jk2Var2.c = 2.0f;
        d75 d75Var = this.F;
        xq4 xq4Var = d75Var.a;
        xq4Var.getClass();
        try {
            epe epeVar = (epe) xq4Var.b;
            Parcel R = epeVar.R();
            xzd.b(R, jk2Var2);
            Parcel Q = epeVar.Q(R, 35);
            IBinder readStrongBinder = Q.readStrongBinder();
            int i2 = bbf.b;
            if (readStrongBinder == null) {
                iidVar = 0;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.ICircleDelegate");
                if (queryLocalInterface instanceof lff) {
                    iidVar = (lff) queryLocalInterface;
                } else {
                    iidVar = new iid(readStrongBinder, "com.google.android.gms.maps.model.internal.ICircleDelegate", (byte) 6);
                }
            }
            Q.recycle();
            hk2 hk2Var = new hk2(iidVar);
            fn4 fn4Var = new fn4(d75Var, hk2Var, false, (byte) 4);
            d75Var.c.put(hk2Var, fn4Var);
            this.L = fn4Var;
        } catch (RemoteException e) {
            hed.f(e);
        }
    }

    public final Bitmap i0(xj6 xj6Var) {
        Bitmap bitmap;
        Bitmap bitmap2 = null;
        try {
            Bitmap createBitmap = Bitmap.createBitmap(bm.M(62.0f), bm.M(85.0f), Bitmap.Config.ARGB_8888);
            try {
                createBitmap.eraseColor(0);
                Canvas canvas = new Canvas(createBitmap);
                Drawable drawable = org.telegram.messenger.a.b.getResources().getDrawable(2131231660);
                drawable.setBounds(0, 0, bm.M(62.0f), bm.M(85.0f));
                drawable.draw(canvas);
                Paint paint = new Paint(1);
                RectF rectF = new RectF();
                canvas.save();
                canvas.save();
                ad0 ad0Var = new ad0((k0c) null);
                TLRPC.User user = xj6Var.c;
                if (user != null) {
                    ad0Var.q(user);
                } else {
                    TLRPC.Chat chat = xj6Var.d;
                    if (chat != null) {
                        ad0Var.p(chat);
                    }
                }
                canvas.translate(bm.M(6.0f), bm.M(6.0f));
                ad0Var.setBounds(0, 0, bm.M(50.0f), bm.M(50.0f));
                ad0Var.draw(canvas);
                canvas.restore();
                ImageReceiver imageReceiver = xj6Var.h;
                if (imageReceiver != null && imageReceiver.B()) {
                    bitmap = xj6Var.h.m();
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
                zf4.g(th, true);
                return bitmap2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override
    public final boolean isLightStatusBar() {
        if (fp2.h(getThemedColor(p0c.X5)) > 0.699999988079071d) {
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

    public boolean j0() {
        return this instanceof gv1;
    }

    public final void k0(ArrayList arrayList) {
        sq5 sq5Var;
        if (this.n0) {
            sq5Var = ((lif) org.telegram.messenger.a.j()).onCreateLatLngBoundsBuilder();
        } else {
            sq5Var = null;
        }
        int currentTime = getConnectionsManager().getCurrentTime();
        for (int i = 0; i < arrayList.size(); i++) {
            TLRPC.Message message = (TLRPC.Message) arrayList.get(i);
            int i2 = message.date;
            TLRPC.MessageMedia messageMedia = message.media;
            int i3 = messageMedia.period;
            if (i2 + i3 > currentTime || i3 == Integer.MAX_VALUE) {
                if (sq5Var != null) {
                    TLRPC.GeoPoint geoPoint = messageMedia.geo;
                    ((en4) sq5Var).J(new xq5(geoPoint.lat, geoPoint._long));
                }
                c0(message);
                if (this.c.getVisibility() != 8 && fc7.F1(message.from_id) != getUserConfig().e()) {
                    this.c.setVisibility(0);
                    this.E = true;
                    this.c.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(180L).setListener(new xx4(this, (byte) 21)).start();
                }
            }
        }
        if (sq5Var != null) {
            if (this.n0) {
                this.R.C0(0, bm.M(99.0f), null);
            }
            this.n0 = false;
            this.Q.N(this.o0);
            if (this.J0.M3()) {
                try {
                    en4 en4Var = (en4) sq5Var;
                    xq5 a = en4Var.E().a();
                    xq5 A0 = A0(a, 100.0d, 100.0d);
                    en4Var.J(A0(a, -100.0d, -100.0d));
                    en4Var.J(A0);
                    b75 E = en4Var.E();
                    if (arrayList.size() > 1) {
                        try {
                            pq5 newCameraUpdateLatLngBounds = ((lif) org.telegram.messenger.a.j()).newCameraUpdateLatLngBounds(E, bm.M(113.0f));
                            this.G = newCameraUpdateLatLngBounds;
                            this.F.h(newCameraUpdateLatLngBounds);
                            this.G = null;
                        } catch (Exception e) {
                            zf4.g(e, true);
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    public final boolean m0() {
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
                xj6 xj6Var = (xj6) arrayList2.get(i3);
                c75 c75Var = xj6Var.e;
                if (c75Var != null && (message = xj6Var.b) != null && (messageMedia = message.media) != null && ((i2 = messageMedia.period) == Integer.MAX_VALUE || message.date + i2 > i)) {
                    arrayList.add(c75Var.a());
                }
            }
            if (this.p0.f(getUserConfig().e()) != null) {
                z = true;
            } else {
                z = false;
            }
            Location location = this.z0;
            if (location != null && !z) {
                arrayList.add(new xq5(location.getLatitude(), this.z0.getLongitude()));
            }
            if (arrayList.size() >= 2) {
                try {
                    sq5 onCreateLatLngBoundsBuilder = ((lif) org.telegram.messenger.a.j()).onCreateLatLngBoundsBuilder();
                    int size2 = arrayList.size();
                    double d = -1.7976931348623157E308d;
                    int i4 = 0;
                    double d2 = Double.MAX_VALUE;
                    double d3 = Double.MAX_VALUE;
                    double d4 = -1.7976931348623157E308d;
                    while (i4 < size2) {
                        xq5 xq5Var = (xq5) arrayList.get(i4);
                        z2 = z4;
                        try {
                            ((en4) onCreateLatLngBoundsBuilder).J(xq5Var);
                            int i5 = size2;
                            z3 = true;
                            try {
                                double d5 = xq5Var.a;
                                if (d5 < d2) {
                                    d2 = d5;
                                }
                                if (d5 > d) {
                                    d = d5;
                                }
                                double d6 = xq5Var.b;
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
                                zf4.g(e, z3);
                                return z2;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            z3 = true;
                            zf4.g(e, z3);
                            return z2;
                        }
                    }
                    z2 = z4;
                    z3 = true;
                    double d7 = (d2 + d) / 2.0d;
                    double d8 = (d3 + d4) / 2.0d;
                    double radians = Math.toRadians(d4 - d3) * 6366198.0d * Math.cos(Math.toRadians(d7));
                    if (Math.toRadians(d - d2) * 6366198.0d < 30.0d || radians < 30.0d) {
                        en4 en4Var = (en4) onCreateLatLngBoundsBuilder;
                        en4Var.J(new xq5(1.3499999414033853E-4d + d7, d8 + Math.toDegrees(15.0d / (Math.cos(Math.toRadians(d7)) * 6366198.0d))));
                        en4Var.J(new xq5(d7 - 1.3499999414033853E-4d, d8 + Math.toDegrees((-15.0d) / (Math.cos(Math.toRadians(d7)) * 6366198.0d))));
                    }
                    this.F.c(((lif) org.telegram.messenger.a.j()).newCameraUpdateLatLngBounds(((en4) onCreateLatLngBoundsBuilder).E(), bm.M(60.0f)));
                    return true;
                } catch (Exception e3) {
                    e = e3;
                    z2 = z4;
                }
            }
        }
        return false;
    }

    public final void n0(boolean z) {
        int i;
        if (this.R != null) {
            int i2 = this.mSystemInsets.d;
            int measuredHeight = this.fragmentView.getMeasuredHeight();
            if (measuredHeight != 0) {
                byte b = this.N0;
                if (b == 6) {
                    this.O0 = j47.x(66.0f, measuredHeight, i2);
                } else if (b == 2) {
                    this.O0 = j47.x(73.0f, measuredHeight, i2);
                } else {
                    this.O0 = j47.x(66.0f, measuredHeight, i2);
                }
                vj6 vj6Var = this.R0;
                if (vj6Var != null && vj6Var.X(8) > 0) {
                    this.O0 -= bm.M(200.0f);
                }
                this.c0 = bm.M(100.0f) + (measuredHeight - this.O0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.P.getLayoutParams();
                layoutParams.height = bm.M(29.0f) + this.O0;
                this.P.setLayoutParams(layoutParams);
                this.Q.P(this.O0);
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ((k9a) ((ko2) this.H).b).getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = q0();
                    d75 d75Var = this.F;
                    if (d75Var != null) {
                        d75Var.n(bm.M(70.0f), 0, bm.M(70.0f), p0());
                    }
                    ((k9a) ((ko2) this.H).b).setLayoutParams(layoutParams2);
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
                    this.R.post(new hx1(this, i, (byte) 3));
                    return;
                }
                O0(false);
            }
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        d89 d89Var = this.O;
        if (d89Var != null) {
            if (z) {
                d89Var.a();
                return false;
            }
        } else {
            uq5 uq5Var = this.H;
            if (uq5Var != null && ((GLSurfaceView) ((ko2) uq5Var).f) != null && !this.J) {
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
        getNotificationCenter().b(this, xw7.s);
        xw7.e().b(this, xw7.D4);
        xw7.e().b(this, xw7.E4);
        xw7.e().b(this, xw7.L4);
        fc7 fc7Var = this.J0;
        if (fc7Var != null && fc7Var.M3()) {
            getNotificationCenter().b(this, 1);
            getNotificationCenter().b(this, xw7.o0);
        }
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        as6 as6Var = this.e0;
        if (as6Var != null) {
            as6Var.i = true;
            as6Var.g = false;
            as6Var.f();
            as6Var.d = null;
            as6Var.e = null;
            as6Var.f = null;
        }
        xw7.e().n(this, xw7.D4);
        xw7.e().n(this, xw7.E4);
        xw7.e().n(this, xw7.L4);
        getNotificationCenter().n(this, xw7.s);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, xw7.o0);
        N0();
        if (this.G0 != null) {
            try {
                ((ue3) org.telegram.messenger.a.i()).removeLocationUpdates(this.G0);
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
        this.C0 = null;
        this.D0 = null;
        try {
            uq5 uq5Var = this.H;
            if (uq5Var != null) {
                ((ko2) uq5Var).x();
            }
        } catch (Exception e2) {
            zf4.g(e2, true);
        }
        UndoView undoView = this.x[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        sj6 sj6Var = this.Q;
        if (sj6Var != null) {
            sj6Var.F();
        }
        z52 z52Var = this.T;
        if (z52Var != null) {
            z52Var.F();
        }
        lj6 lj6Var = this.Q0;
        if (lj6Var != null) {
            bm.r(lj6Var);
            this.Q0 = null;
        }
        ArrayList arrayList = this.o0;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            xj6 xj6Var = (xj6) arrayList.get(i);
            ImageReceiver imageReceiver = xj6Var.h;
            if (imageReceiver != null) {
                imageReceiver.J();
                xj6Var.h = null;
            }
        }
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        d0();
    }

    @Override
    public final void onLowMemory() {
        on9 on9Var;
        super.onLowMemory();
        uq5 uq5Var = this.H;
        if (uq5Var != null && this.x0 && (on9Var = (on9) ((gt2) ((k9a) ((ko2) uq5Var).b).b).a) != null) {
            try {
                nff nffVar = (nff) on9Var.c;
                nffVar.V(nffVar.R(), 6);
            } catch (RemoteException e) {
                hed.f(e);
            }
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        uq5 uq5Var = this.H;
        if (uq5Var != null && this.x0) {
            try {
                ((ko2) uq5Var).y();
            } catch (Exception e) {
                zf4.g(e, true);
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
                ((ue3) org.telegram.messenger.a.i()).removeLocationUpdates(this.G0);
            } catch (Exception e2) {
                zf4.g(e2, true);
            }
        }
        Q0();
    }

    @Override
    public final void onResume() {
        Activity parentActivity;
        super.onResume();
        bm.Z2(getParentActivity(), this.classGuid);
        bm.C2(getParentActivity(), this.classGuid);
        uq5 uq5Var = this.H;
        if (uq5Var != null && this.x0) {
            try {
                ((ko2) uq5Var).z();
            } catch (Throwable th) {
                zf4.g(th, true);
            }
        }
        this.y0 = true;
        L0();
        M0();
        E0();
        n0(true);
        if (j0()) {
            this.t0 = false;
        } else if (this.t0 && (parentActivity = getParentActivity()) != null) {
            this.t0 = false;
            if (parentActivity.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                parentActivity.requestPermissions(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, 2);
            }
        }
        lj6 lj6Var = this.Q0;
        if (lj6Var != null) {
            bm.r(lj6Var);
            bm.h3(this.Q0, 5000L);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            f0();
        } catch (Exception e) {
            zf4.g(e, true);
        }
        try {
            kxa kxaVar = this.r;
            if (kxaVar != null && kxaVar.getSearchField() != null) {
                this.r.getSearchField().setCursorColor(getThemedColor(p0c.d5));
            }
        } catch (Exception e2) {
            zf4.g(e2, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && !z2) {
            try {
                if (((k9a) ((ko2) this.H).b).getParent() instanceof ViewGroup) {
                    ((ViewGroup) ((k9a) ((ko2) this.H).b).getParent()).removeView((k9a) ((ko2) this.H).b);
                }
            } catch (Exception unused) {
            }
            b6 b6Var = this.P;
            if (b6Var != null) {
                b6Var.addView((k9a) ((ko2) this.H).b, 0, o6f.e(-1, q0(), 51));
                O0(false);
                z0();
                E0();
                return;
            }
            View view = this.fragmentView;
            if (view != null) {
                ((FrameLayout) view).addView((k9a) ((ko2) this.H).b, 0, o6f.e(-1, -1, 51));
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
        ArrayList arrayList = (ArrayList) getLocationController().c.f(fc7.E0(this.J0.k));
        if (arrayList != null && arrayList.isEmpty()) {
            k0(arrayList);
        } else {
            arrayList = null;
        }
        if (qi3.y(this.m0)) {
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-this.m0));
            if (bf2.T(M0) && !M0.megagroup) {
                return false;
            }
        }
        TLMethod_messages_getRecentLocations tLMethod_messages_getRecentLocations = new TLMethod_messages_getRecentLocations();
        long E0 = fc7.E0(this.J0.k);
        tLMethod_messages_getRecentLocations.peer = getMessagesController().l1(E0);
        tLMethod_messages_getRecentLocations.limit = 100;
        getConnectionsManager().sendRequest(tLMethod_messages_getRecentLocations, new nx2(this, E0, (byte) 1));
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
        if ((getResourceProvider() == null && p0c.I.o()) || bm.B(getThemedColor(p0c.X5)) < 0.721f) {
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
            this.simpleActionBar.w(true);
            boolean equals = "pin".equals(H.icon);
            d75 d75Var = this.F;
            if (equals) {
                e = d75Var.e();
                f = 4.0f;
            } else {
                e = d75Var.e();
                f = 9.0f;
            }
            float f2 = e - f;
            d75 d75Var2 = this.F;
            IMapsProvider j = org.telegram.messenger.a.j();
            TLRPC.GeoPoint geoPoint = H.geo;
            d75Var2.b(((lif) j).newCameraUpdateLatLngZoom(new xq5(geoPoint.lat, geoPoint._long), f2));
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
        lj6 lj6Var;
        getLocationController().j(this.m0);
        if (!this.isPaused && (lj6Var = this.Q0) != null) {
            bm.h3(lj6Var, 5000L);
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
            pk6 h = getLocationController().h(this.m0);
            if (h != null) {
                TLMethod_messages_editMessage tLMethod_messages_editMessage = new TLMethod_messages_editMessage();
                tLMethod_messages_editMessage.peer = getMessagesController().l1(h.a);
                tLMethod_messages_editMessage.id = h.b;
                TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
                tLMethod_messages_editMessage.media = tL_inputMediaGeoLive;
                tL_inputMediaGeoLive.stopped = false;
                tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPoint();
                Location location = qk6.f(this.currentAccount).s;
                tLMethod_messages_editMessage.media.geo_point.lat = bm.c0(location.getLatitude());
                tLMethod_messages_editMessage.media.geo_point._long = bm.c0(location.getLongitude());
                tLMethod_messages_editMessage.media.geo_point.accuracy_radius = (int) location.getAccuracy();
                TLRPC.InputMedia inputMedia = tLMethod_messages_editMessage.media;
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
                inputMedia.heading = qk6.e(location);
                TLRPC.InputMedia inputMedia2 = tLMethod_messages_editMessage.media;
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
                fc7 fc7Var = h.h;
                if (fc7Var != null && (message = fc7Var.k) != null && (messageMedia = message.media) != null) {
                    messageMedia.period = i2;
                    getMessagesStorage().v1(h.h.k, null, null, true);
                }
                getConnectionsManager().sendRequest(tLMethod_messages_editMessage, null);
                xw7.e().k(xw7.L4, new Object[0]);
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
        if (imageView != null && imageView.getVisibility() == 0 && !this.E && (i = (e1 = pk7.e1()).getInt("proximityhint", 0)) < 3) {
            e1.edit().putInt("proximityhint", i + 1).commit();
            if (qi3.D(this.m0)) {
                this.s.u(wi6.a0("ProximityTooltioUser", null, 2131746204, moc.k(getMessagesController().Z1(Long.valueOf(this.m0)), true)));
            } else {
                this.s.u(wi6.M0(2131746205, null));
            }
            this.s.x();
        }
    }
}
