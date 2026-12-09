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
public class qi6 extends e implements zu7 {
    public Location A0;
    public int B0;
    public qr2 C0;
    public z55 D0;
    public boolean E;
    public boolean E0;
    public a65 F;
    public dp5 F0;
    public fp5 G;
    public yh6 G0;
    public kp5 H;
    public TLRPC.TL_channelLocation H0;
    public fp5 I;
    public TLRPC.TL_channelLocation I0;
    public boolean J;
    public pa7 J0;
    public float K;
    public boolean K0;
    public dq4 L;
    public boolean L0;
    public double M;
    public mi6 M0;
    public boolean N;
    public final byte N0;
    public m59 O;
    public int O0;
    public b6 P;
    public ki6 P0;
    public gi6 Q;
    public zh6 Q0;
    public cv R;
    public ji6 R0;
    public hf9 S;
    public bb5 S0;
    public i62 T;
    public TL_stories.MediaArea T0;
    public View U;
    public boolean U0;
    public ra6 V;
    public boolean V0;
    public eua W;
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
    public eua d;
    public TextureView d0;
    public LinearLayout e;
    public hq6 e0;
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
    public final wn6 p0;
    public long q0;
    public eua r;
    public boolean r0;
    public yl5 s;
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

    public qi6(int i) {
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
        this.p0 = new wn6();
        this.q0 = -1L;
        this.t0 = true;
        this.O0 = (bm.q.x - a.getCurrentActionBarHeight()) - bm.M(66.0f);
        this.V0 = true;
        this.N0 = i;
        bm.b0();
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

    public static np5 z0(np5 np5Var, double d, double d2) {
        double d3 = np5Var.a;
        return new np5(d3 + Math.toDegrees(d / 6366198.0d), np5Var.b + Math.toDegrees(d2 / (Math.cos(Math.toRadians(d3)) * 6366198.0d)));
    }

    public final boolean A0() {
        GLSurfaceView gLSurfaceView;
        kp5 kp5Var = this.H;
        if (kp5Var != null && (gLSurfaceView = (GLSurfaceView) ((ao2) kp5Var).f) != null && !this.J) {
            gLSurfaceView.queueEvent(new g76(this, gLSurfaceView, (byte) 14));
            return true;
        }
        return false;
    }

    public final void B0(li6 li6Var) {
        double d;
        double d2;
        TLRPC.Message message;
        if (li6Var != null && (message = li6Var.b) != null) {
            TLRPC.GeoPoint geoPoint = message.media.geo;
            d = geoPoint.lat;
            d2 = geoPoint._long;
        } else {
            pa7 pa7Var = this.J0;
            if (pa7Var != null) {
                TLRPC.GeoPoint geoPoint2 = pa7Var.k.media.geo;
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
                mf4.g(e, true);
                return;
            }
        }
        try {
            getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(Locale.US, "http://maps.google.com/maps?saddr=&daddr=%f,%f", Double.valueOf(d), Double.valueOf(d2)))));
        } catch (Exception e2) {
            mf4.g(e2, true);
        }
    }

    public final void C0(final boolean z) {
        final TLRPC.User user;
        if (this.M0 != null && !j0() && getParentActivity() != null && this.z0 != null && g0()) {
            if (gi3.D(this.m0)) {
                user = getMessagesController().X1(Long.valueOf(this.m0));
            } else {
                user = null;
            }
            showDialog(dk.B(getParentActivity(), z, user, new fl7() {
                @Override
                public final void a(int i) {
                    boolean z2 = z;
                    qi6.this.w0(i, user, z2);
                }
            }, null));
        }
    }

    public final void D0() {
        SurfaceView surfaceView;
        SurfaceView surfaceView2;
        if (this.e0 != null && this.H != null) {
            TextureView textureView = this.d0;
            if ((textureView == null || !textureView.isAttachedToWindow()) && ((surfaceView = this.e0.d) == null || !surfaceView.isAttachedToWindow())) {
                pu puVar = (pu) ((ao2) this.H).b;
                TextureView textureView2 = (TextureView) l0(puVar, TextureView.class);
                this.d0 = textureView2;
                hq6 hq6Var = this.e0;
                if (textureView2 == null) {
                    surfaceView2 = (SurfaceView) l0(puVar, SurfaceView.class);
                } else {
                    surfaceView2 = null;
                }
                if (hq6Var.d != surfaceView2) {
                    hq6Var.d = surfaceView2;
                    hq6Var.c();
                }
                TextureView textureView3 = this.d0;
                if (textureView3 != null) {
                    TextureView.SurfaceTextureListener surfaceTextureListener = textureView3.getSurfaceTextureListener();
                    if (!(surfaceTextureListener instanceof ni6)) {
                        this.d0.setSurfaceTextureListener(new ni6(this, surfaceTextureListener));
                    }
                }
                P0();
            }
            TextureView textureView4 = this.d0;
            if (textureView4 == null) {
                this.e0.c();
                return;
            }
            TextureView.SurfaceTextureListener surfaceTextureListener2 = textureView4.getSurfaceTextureListener();
            if (!(surfaceTextureListener2 instanceof ni6)) {
                this.d0.setSurfaceTextureListener(new ni6(this, surfaceTextureListener2));
            }
        }
    }

    public final void E0(Location location) {
        if (location == null) {
            return;
        }
        this.z0 = new Location(location);
        li6 li6Var = (li6) this.p0.f(getUserConfig().e());
        dj6 h = getLocationController().h(this.m0);
        if (li6Var != null && h != null && li6Var.b.id == h.b) {
            np5 np5Var = new np5(location.getLatitude(), location.getLongitude());
            li6Var.e.b(np5Var);
            z55 z55Var = li6Var.f;
            if (z55Var != null) {
                z55Var.b(np5Var);
            }
            if (this.q0 == li6Var.a) {
                this.F.b(((edf) org.telegram.messenger.a.j()).newCameraUpdateLatLng(li6Var.e.a()));
            }
        }
        if (this.J0 == null && this.H0 == null && this.F != null) {
            np5 np5Var2 = new np5(location.getLatitude(), location.getLongitude());
            gi6 gi6Var = this.Q;
            if (gi6Var != null) {
                gi6Var.M(this.z0);
            }
            if (!this.K0) {
                this.A0 = new Location(location);
                if (this.L0) {
                    this.F.b(((edf) org.telegram.messenger.a.j()).newCameraUpdateLatLng(np5Var2));
                } else {
                    this.L0 = true;
                    this.F.h(((edf) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(np5Var2, this.F.e() - 4.0f));
                }
            }
        } else {
            this.Q.M(this.z0);
        }
        m59 m59Var = this.O;
        if (m59Var != null) {
            m59Var.c(true);
        }
        dq4 dq4Var = this.L;
        if (dq4Var != null) {
            double latitude = this.z0.getLatitude();
            double longitude = this.z0.getLongitude();
            vj2 vj2Var = (vj2) dq4Var.b;
            LatLng latLng = new LatLng(latitude, longitude);
            vj2Var.getClass();
            try {
                k0f k0fVar = (k0f) vj2Var.a;
                Parcel R = k0fVar.R();
                oud.b(R, latLng);
                k0fVar.V(R, 3);
            } catch (RemoteException e) {
                c9d.j(e);
                return;
            }
        }
        qr2 qr2Var = this.C0;
        if (qr2Var != null) {
            qr2Var.a(this.z0);
        }
        Q0(true);
        R0();
    }

    public final void F0(View view) {
        qm0 c = getBaseSimpleGlass().c.c(view, null, false);
        c.q(v2e.l(getResourceProvider()));
        c.s(bm.M(23.0f));
        c.r(bm.M(6.0f));
        view.setBackground(c);
        w7f.a(view);
    }

    public final void G0(pa7 pa7Var) {
        this.J0 = pa7Var;
        this.m0 = pa7.B0(pa7Var.k);
    }

    public final void H0(li6 li6Var) {
        if (li6Var.h == null) {
            TLRPC.User user = li6Var.c;
            TLRPC.Chat chat = li6Var.d;
            if (user == null && chat == 0) {
                return;
            }
            zc0 zc0Var = new zc0((iwb) null);
            if (user != null) {
                zc0Var.q(user);
            } else {
                zc0Var.p(chat);
            }
            ImageReceiver imageReceiver = new ImageReceiver(null);
            imageReceiver.d = this.currentAccount;
            imageReceiver.h1 = new g64(this, li6Var, (byte) 19);
            imageReceiver.I();
            if (user == null) {
                user = chat;
            }
            imageReceiver.U(user, zc0Var, null);
            li6Var.h = imageReceiver;
        }
    }

    public final void I0(int i, int i2, TLRPC.User user) {
        TLRPC.TL_messageMediaGeoLive tL_messageMediaGeoLive = new TLRPC.TL_messageMediaGeoLive();
        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
        tL_messageMediaGeoLive.geo = tL_geoPoint;
        tL_geoPoint.lat = bm.c0(this.z0.getLatitude());
        tL_messageMediaGeoLive.geo._long = bm.c0(this.z0.getLongitude());
        tL_messageMediaGeoLive.heading = ej6.e(this.z0);
        int i3 = tL_messageMediaGeoLive.flags;
        tL_messageMediaGeoLive.period = i;
        tL_messageMediaGeoLive.proximity_notification_radius = i2;
        tL_messageMediaGeoLive.flags = i3 | 9;
        this.M0.b(tL_messageMediaGeoLive, this.N0, true, 0, 0L);
        if (i2 > 0) {
            this.O.M = true;
            this.c.setImageResource(2131232221);
            m59 m59Var = this.O;
            if (m59Var != null) {
                m59Var.a();
            }
            r0().k(0L, 24, Integer.valueOf(i2), user, null, null);
            return;
        }
        finishFragment();
    }

    public final void J0(boolean z, boolean z2) {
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
        scaleX.scaleY(f4).setInterpolator(t63.h).setDuration(420L).withEndAction(new mjc((byte) 24, this, z)).start();
    }

    public final void K0() {
        if (this.F != null && this.y0) {
            qr2 qr2Var = this.C0;
            if (qr2Var == null) {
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
                        qr2Var = new qr2(new yh6(this, (byte) 3));
                        this.C0 = qr2Var;
                    } else {
                        return;
                    }
                } catch (Exception e) {
                    mf4.g(e, true);
                    return;
                }
            }
            qr2Var.a(this.z0);
            qr2 qr2Var2 = this.C0;
            if (!qr2Var2.f) {
                try {
                    if (qr2Var2.b == null) {
                        SensorManager sensorManager2 = (SensorManager) org.telegram.messenger.a.b.getSystemService("sensor");
                        qr2Var2.b = sensorManager2;
                        if (sensorManager2 != null) {
                            Sensor defaultSensor = sensorManager2.getDefaultSensor(11);
                            qr2Var2.c = defaultSensor;
                            if (defaultSensor == null) {
                                qr2Var2.d = qr2Var2.b.getDefaultSensor(1);
                                qr2Var2.e = qr2Var2.b.getDefaultSensor(2);
                            }
                        } else {
                            return;
                        }
                    }
                    Sensor sensor = qr2Var2.c;
                    if (sensor != null) {
                        qr2Var2.b.registerListener(qr2Var2, sensor, 1);
                    } else {
                        Sensor sensor2 = qr2Var2.d;
                        if (sensor2 != null && qr2Var2.e != null) {
                            qr2Var2.b.registerListener(qr2Var2, sensor2, 1);
                            qr2Var2.b.registerListener(qr2Var2, qr2Var2.e, 1);
                        } else {
                            return;
                        }
                    }
                    qr2Var2.f = true;
                    qr2Var2.I = 0L;
                } catch (Exception e2) {
                    mf4.g(e2, true);
                }
            }
        }
    }

    public final void L0() {
        if (this.y0 && !this.k0) {
            if (this.G0 == null) {
                dp5 onCreateLocationRequest = ((xo3) org.telegram.messenger.a.i()).onCreateLocationRequest();
                this.F0 = onCreateLocationRequest;
                ((w55) onCreateLocationRequest).c();
                ((w55) this.F0).b();
                ((w55) this.F0).a();
                this.G0 = new yh6(this, (byte) 2);
            }
            try {
                ((xo3) org.telegram.messenger.a.i()).requestLocationUpdates(this.F0, this.G0);
            } catch (Exception e) {
                mf4.g(e, true);
            }
        }
    }

    public final void M0() {
        qr2 qr2Var = this.C0;
        if (qr2Var != null && qr2Var.f) {
            qr2Var.f = false;
            qr2Var.x = false;
            try {
                qr2Var.b.unregisterListener(qr2Var);
            } catch (Exception e) {
                mf4.g(e, true);
            }
        }
    }

    public final void N0(boolean z) {
        int i;
        int i2;
        FrameLayout.LayoutParams layoutParams;
        int i3;
        ig9 L = this.R.L(0);
        if (L != null) {
            i = (int) L.a.getY();
            i2 = Math.min(i, 0) + this.O0;
            this.b0 = (this.O0 + i) - this.h0;
        } else {
            i = -this.P.getMeasuredHeight();
            this.b0 = -bm.M(41.0f);
            i2 = 0;
        }
        this.R.invalidate();
        if (((FrameLayout.LayoutParams) this.P.getLayoutParams()) != null) {
            kp5 kp5Var = this.H;
            int i4 = 4;
            if (i2 <= 0) {
                if (((pu) ((ao2) kp5Var).b).getVisibility() == 0) {
                    ((pu) ((ao2) this.H).b).setVisibility(4);
                    this.P.setVisibility(4);
                }
            } else if (((pu) ((ao2) kp5Var).b).getVisibility() == 4) {
                ((pu) ((ao2) this.H).b).setVisibility(0);
                this.P.setVisibility(0);
            }
            this.P.setTranslationY(Math.min(0, i));
            int i5 = -i;
            ((pu) ((ao2) this.H).b).setTranslationY(Math.max(0, i5 / 2));
            FrameLayout frameLayout = this.X;
            float f = 48.0f;
            if (frameLayout != null) {
                frameLayout.setTranslationY(-Math.min(0, i));
                float l = Utilities.l((j07.x(53.0f, i2 - this.h0, bm.M(46.0f) + nh0.h(this.mSystemInsets.b)) - bm.M(7.0f)) / bm.M(48.0f));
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
                P0();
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
            if (!z && (layoutParams = (FrameLayout.LayoutParams) ((pu) ((ao2) this.H).b).getLayoutParams()) != null && layoutParams.height != p0()) {
                layoutParams.height = p0();
                a65 a65Var = this.F;
                if (a65Var != null) {
                    a65Var.n(bm.M(70.0f), 0, bm.M(70.0f), o0());
                }
                ((pu) ((ao2) this.H).b).setLayoutParams(layoutParams);
            }
        }
    }

    public final void O0() {
        if (this.u0) {
            boolean z = this.w0;
            hf9 hf9Var = this.S;
            if (z) {
                hf9Var.setEmptyView(null);
                this.e.setVisibility(8);
                this.S.setVisibility(8);
                return;
            }
            hf9Var.setEmptyView(this.e);
            return;
        }
        this.e.setVisibility(8);
    }

    public final void P0() {
        kp5 kp5Var;
        boolean z;
        b6 b6Var;
        hq6 hq6Var = this.e0;
        if (hq6Var != null && (kp5Var = this.H) != null) {
            pu puVar = (pu) ((ao2) kp5Var).b;
            if (this.d0 == null && this.y0 && !isFinishing() && (b6Var = this.P) != null && b6Var.getVisibility() == 0 && puVar.getParent() != null && puVar.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (hq6Var.g != z) {
                hq6Var.g = z;
                if (z) {
                    hq6Var.c();
                } else {
                    hq6Var.f();
                }
            }
        }
    }

    public final void Q0(boolean z) {
        Location location;
        boolean z2;
        float f;
        int i;
        if (this.F != null && (location = this.z0) != null) {
            qr2 qr2Var = this.C0;
            if (qr2Var != null && qr2Var.H) {
                z2 = true;
            } else {
                z2 = false;
            }
            try {
                z55 z55Var = this.D0;
                int i2 = 2131231656;
                if (z55Var == null) {
                    so4 so4Var = (so4) ((edf) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                    ((br6) so4Var.b).a = new LatLng(this.z0.getLatitude(), this.z0.getLongitude());
                    br6 br6Var = (br6) so4Var.b;
                    br6Var.r = true;
                    br6Var.e = 0.5f;
                    br6Var.f = 0.5f;
                    if (z2) {
                        i = 2131231657;
                    } else {
                        i = 2131231656;
                    }
                    br6Var.d = k2e.b(i);
                    this.D0 = this.F.a(so4Var);
                    this.E0 = z2;
                } else if (z) {
                    double latitude = location.getLatitude();
                    double longitude = this.z0.getLongitude();
                    ar6 ar6Var = z55Var.a;
                    LatLng latLng = new LatLng(latitude, longitude);
                    ar6Var.getClass();
                    try {
                        nvf nvfVar = (nvf) ar6Var.a;
                        Parcel R = nvfVar.R();
                        oud.b(R, latLng);
                        nvfVar.V(R, 3);
                    } catch (RemoteException e) {
                        throw new RuntimeException(e);
                    }
                }
                z55 z55Var2 = this.D0;
                if (z55Var2 != null) {
                    if (z2 != this.E0) {
                        if (z2) {
                            i2 = 2131231657;
                        }
                        z55Var2.a.a(k2e.b(i2));
                        this.E0 = z2;
                    }
                    z55 z55Var3 = this.D0;
                    if (z2) {
                        f = this.C0.G;
                    } else {
                        f = 0.0f;
                    }
                    z55Var3.c(f);
                }
            } catch (Exception e2) {
                mf4.g(e2, true);
            }
        }
    }

    public final void R0() {
        int i;
        boolean z;
        TLRPC.MessageMedia messageMedia;
        int i2;
        if (this.b == null) {
            return;
        }
        boolean z2 = false;
        if (this.r0) {
            J0(false, true);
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
            TLRPC.Message message = ((li6) arrayList.get(i4)).b;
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
        J0(z2, true);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(nwb.A6));
        hashSet.add(Integer.valueOf(nwb.G6));
        hashSet.add(Integer.valueOf(nwb.n5));
        hashSet.add(Integer.valueOf(nwb.a7));
        hashSet.add(Integer.valueOf(nwb.b7));
        hashSet.add(Integer.valueOf(nwb.Hi));
        hashSet.add(Integer.valueOf(nwb.dj));
        hashSet.add(Integer.valueOf(nwb.gj));
        hashSet.add(Integer.valueOf(nwb.U7));
        hashSet.add(Integer.valueOf(nwb.T7));
        hashSet.add(Integer.valueOf(nwb.S7));
        hashSet.add(Integer.valueOf(nwb.R7));
        hashSet.add(Integer.valueOf(nwb.Q7));
        hashSet.add(Integer.valueOf(nwb.P7));
        hashSet.add(Integer.valueOf(nwb.O7));
        hashSet.add(Integer.valueOf(nwb.J7));
        hashSet.add(Integer.valueOf(nwb.d7));
        hashSet.add(Integer.valueOf(nwb.i6));
        hashSet.add(Integer.valueOf(nwb.wj));
        hashSet.add(Integer.valueOf(nwb.uj));
        hashSet.add(Integer.valueOf(nwb.vj));
    }

    public final li6 c0(TLRPC.Message message) {
        li6 li6Var;
        TLRPC.GeoPoint geoPoint = message.media.geo;
        double d = geoPoint.lat;
        double d2 = geoPoint._long;
        long C1 = pa7.C1(message.from_id);
        wn6 wn6Var = this.p0;
        li6 li6Var2 = (li6) wn6Var.f(C1);
        if (li6Var2 == null) {
            ?? obj = new Object();
            obj.b = message;
            if (message.from_id instanceof TLRPC.TL_peerUser) {
                obj.c = getMessagesController().X1(Long.valueOf(obj.b.from_id.user_id));
                obj.a = obj.b.from_id.user_id;
            } else {
                long B0 = pa7.B0(message);
                if (gi3.D(B0)) {
                    obj.c = getMessagesController().X1(Long.valueOf(B0));
                } else {
                    obj.d = getMessagesController().M0(Long.valueOf(-B0));
                }
                obj.a = B0;
            }
            H0(obj);
            try {
                so4 so4Var = (so4) ((edf) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                br6 br6Var = (br6) so4Var.b;
                ((br6) so4Var.b).a = new LatLng(d, d2);
                Bitmap i0 = i0(obj);
                li6Var = obj;
                if (i0 != null) {
                    br6Var.d = k2e.a(i0);
                    br6Var.e = 0.5f;
                    br6Var.f = 0.8010882f;
                    obj.e = this.F.a(so4Var);
                    if (!bkc.D(obj.c)) {
                        so4 so4Var2 = (so4) ((edf) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                        ((br6) so4Var2.b).a = new LatLng(d, d2);
                        br6 br6Var2 = (br6) so4Var2.b;
                        br6Var2.r = true;
                        br6Var2.e = 0.5f;
                        br6Var2.f = 0.5f;
                        z55 a = this.F.a(so4Var2);
                        obj.f = a;
                        int i = message.media.heading;
                        if (i != 0) {
                            a.c(i);
                            obj.f.a.a(k2e.b(2131231657));
                            obj.g = true;
                        } else {
                            a.c(0.0f);
                            obj.f.a.a(k2e.b(2131231656));
                            obj.g = false;
                        }
                    }
                    this.o0.add(obj);
                    wn6Var.k(obj.a, obj);
                    dj6 h = getLocationController().h(this.m0);
                    int i2 = (obj.a > getUserConfig().e() ? 1 : (obj.a == getUserConfig().e() ? 0 : -1));
                    li6Var = obj;
                    li6Var = obj;
                    if (i2 == 0 && h != null) {
                        int i3 = obj.b.id;
                        li6Var = obj;
                        if (i3 == h.b) {
                            Location location = this.z0;
                            li6Var = obj;
                            if (location != null) {
                                double latitude = location.getLatitude();
                                double longitude = this.z0.getLongitude();
                                ar6 ar6Var = obj.e.a;
                                LatLng latLng = new LatLng(latitude, longitude);
                                ar6Var.getClass();
                                try {
                                    nvf nvfVar = (nvf) ar6Var.a;
                                    Parcel R = nvfVar.R();
                                    oud.b(R, latLng);
                                    nvfVar.V(R, 3);
                                    li6Var = obj;
                                } catch (RemoteException e) {
                                    throw new RuntimeException(e);
                                }
                            }
                        }
                    }
                }
            } catch (Exception e2) {
                mf4.g(e2, true);
                li6Var = obj;
            }
        } else {
            li6Var2.b = message;
            ar6 ar6Var2 = li6Var2.e.a;
            LatLng latLng2 = new LatLng(d, d2);
            ar6Var2.getClass();
            try {
                nvf nvfVar2 = (nvf) ar6Var2.a;
                Parcel R2 = nvfVar2.R();
                oud.b(R2, latLng2);
                nvfVar2.V(R2, 3);
                int i4 = (this.q0 > li6Var2.a ? 1 : (this.q0 == li6Var2.a ? 0 : -1));
                li6Var = li6Var2;
                if (i4 == 0) {
                    this.F.b(((edf) org.telegram.messenger.a.j()).newCameraUpdateLatLng(li6Var2.e.a()));
                    li6Var = li6Var2;
                }
            } catch (RemoteException e3) {
                c9d.j(e3);
                return null;
            }
        }
        m59 m59Var = this.O;
        if (m59Var != null) {
            m59Var.c(true);
        }
        R0();
        return li6Var;
    }

    @Override
    public final android.view.View createView(android.content.Context r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qi6.createView(android.content.Context):android.view.View");
    }

    public final void d0() {
        if (this.fragmentView != null && this.R != null) {
            yv5 yv5Var = this.mSystemInsets;
            int i = yv5Var.b;
            int i2 = yv5Var.d;
            FrameLayout frameLayout = this.X;
            if (frameLayout != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
                int h = nh0.h(i) - bm.M(6.0f);
                if (layoutParams.topMargin != h) {
                    layoutParams.topMargin = h;
                    this.X.requestLayout();
                }
            }
            this.R.setClipToPadding(false);
            this.R.setPadding(0, 0, 0, i2);
            hf9 hf9Var = this.S;
            if (hf9Var != null) {
                hf9Var.setClipToPadding(false);
                nh0.i(this.S, i, i2, a.getCurrentActionBarHeight(), 0);
            }
            if (this.fragmentView.getMeasuredHeight() > 0) {
                n0(false);
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        gi6 gi6Var;
        long B0;
        gi6 gi6Var2;
        if (i == dv7.s) {
            removeSelfFromStack(true);
            return;
        }
        if (i == dv7.A4) {
            this.k0 = false;
            gi6 gi6Var3 = this.Q;
            if (gi6Var3 != null) {
                gi6Var3.O(false, false);
            }
            L0();
        } else if (i == dv7.B4) {
            this.k0 = true;
            gi6 gi6Var4 = this.Q;
            if (gi6Var4 != null) {
                gi6Var4.O(true, false);
            }
        } else if (i == dv7.I4) {
            gi6 gi6Var5 = this.Q;
            if (gi6Var5 != null) {
                gi6Var5.f();
            }
            R0();
        } else if (i == 1) {
            if (!((Boolean) objArr[2]).booleanValue() && ((Long) objArr[0]).longValue() == this.m0 && this.J0 != null) {
                ArrayList arrayList = (ArrayList) objArr[1];
                boolean z = false;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    pa7 pa7Var = (pa7) arrayList.get(i3);
                    boolean D3 = pa7Var.D3();
                    TLRPC.Message message = pa7Var.k;
                    if (D3) {
                        c0(message);
                        z = true;
                    } else if ((message.action instanceof TLRPC.TL_messageActionGeoProximityReached) && gi3.D(pa7.B0(message))) {
                        this.c.setImageResource(2131232220);
                        dq4 dq4Var = this.L;
                        if (dq4Var != null) {
                            dq4Var.B();
                            this.L = null;
                        }
                    }
                }
                if (z && (gi6Var2 = this.Q) != null) {
                    gi6Var2.N(this.o0);
                }
            }
        } else if (i == dv7.o0) {
            long longValue = ((Long) objArr[0]).longValue();
            if (longValue == this.m0 && this.J0 != null) {
                ArrayList arrayList2 = (ArrayList) objArr[1];
                boolean z2 = false;
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    pa7 pa7Var2 = (pa7) arrayList2.get(i4);
                    if (pa7Var2.D3()) {
                        TLRPC.Message message2 = pa7Var2.k;
                        TLRPC.Peer peer = message2.from_id;
                        if (peer != null) {
                            B0 = pa7.C1(peer);
                        } else {
                            B0 = pa7.B0(message2);
                        }
                        li6 li6Var = (li6) this.p0.f(B0);
                        if (li6Var != null) {
                            dj6 h = getLocationController().h(longValue);
                            if (h == null || h.b != pa7Var2.f1()) {
                                TLRPC.Message message3 = pa7Var2.k;
                                li6Var.b = message3;
                                TLRPC.GeoPoint geoPoint = message3.media.geo;
                                np5 np5Var = new np5(geoPoint.lat, geoPoint._long);
                                li6Var.e.b(np5Var);
                                if (this.q0 == li6Var.a) {
                                    this.F.b(((edf) org.telegram.messenger.a.j()).newCameraUpdateLatLng(li6Var.e.a()));
                                }
                                z55 z55Var = li6Var.f;
                                if (z55Var != null) {
                                    z55Var.a();
                                    li6Var.f.b(np5Var);
                                    int i5 = pa7Var2.k.media.heading;
                                    if (i5 != 0) {
                                        li6Var.f.c(i5);
                                        if (!li6Var.g) {
                                            li6Var.f.a.a(k2e.b(2131231657));
                                            li6Var.g = true;
                                        }
                                    } else if (li6Var.g) {
                                        li6Var.f.c(0.0f);
                                        li6Var.f.a.a(k2e.b(2131231656));
                                        li6Var.g = false;
                                    }
                                }
                            }
                            z2 = true;
                        }
                    }
                }
                if (z2 && (gi6Var = this.Q) != null) {
                    gi6Var.f();
                    m59 m59Var = this.O;
                    if (m59Var != null) {
                        m59Var.c(true);
                    }
                }
                if (z2) {
                    R0();
                }
            }
        }
    }

    public final void e0(Canvas canvas, RectF rectF) {
        Canvas canvas2;
        pu puVar;
        int i = nwb.h5;
        int themedColor = getThemedColor(i);
        Paint paint = this.g0;
        paint.setColor(themedColor);
        canvas.drawRect(rectF, paint);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        hf9 hf9Var = this.S;
        if (hf9Var != null && hf9Var.getVisibility() == 0) {
            hf9 hf9Var2 = this.S;
            dm0.a(hf9Var2, canvas, rectF, hf9Var2, viewGroup);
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
            kp5 kp5Var = this.H;
            if (kp5Var != null) {
                puVar = (pu) ((ao2) kp5Var).b;
            } else {
                puVar = null;
            }
            if (puVar != null && puVar.getParent() == this.P && puVar.getVisibility() == 0 && puVar.getAlpha() > 0.0f) {
                TextureView textureView = this.d0;
                RectF rectF2 = this.f0;
                if (textureView != null && textureView.isAttachedToWindow() && prc.c(this.d0, this.P, rectF2)) {
                    if (puVar.getAlpha() < 1.0f) {
                        canvas.saveLayerAlpha(rectF2, (int) (puVar.getAlpha() * 255.0f));
                    } else {
                        canvas.save();
                    }
                    canvas.translate(rectF2.left, rectF2.top);
                    this.d0.draw(canvas);
                    canvas.restore();
                } else if (this.e0 != null) {
                    rectF2.set(puVar.getX(), puVar.getY(), puVar.getX() + puVar.getWidth(), puVar.getY() + puVar.getHeight());
                    this.e0.a(canvas, rectF2, puVar.getAlpha());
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
            if (bm.B(getThemedColor(nwb.d6)) < 0.721f) {
                i = 2131624087;
            } else {
                i = 0;
            }
            boolean z = this.i0;
            if (i != 0) {
                if (!z) {
                    this.i0 = true;
                    this.F.i(((edf) org.telegram.messenger.a.j()).loadRawResourceStyle(org.telegram.messenger.a.b, i));
                    dq4 dq4Var = this.L;
                    if (dq4Var != null) {
                        dq4Var.M(-1);
                        this.L.D(553648127);
                    }
                }
            } else if (z) {
                this.i0 = false;
                this.F.i(null);
                dq4 dq4Var2 = this.L;
                if (dq4Var2 != null) {
                    dq4Var2.M(-16777216);
                    this.L.D(536870912);
                }
            }
            D0();
        }
    }

    @Override
    public final boolean finishFragment(boolean z) {
        if (A0()) {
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
                    int i = nwb.L5;
                    alertDialog$Builder.l(2131624123, 72, getThemedColor(i), null);
                    alertDialog$Builder.m(i, getResourceProvider());
                    alertDialog$Builder.a.U = kh6.M0(2131749285, null);
                    alertDialog$Builder.j(kh6.M0(2131751764, null), new yh6(this, (byte) 5));
                    alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                    showDialog(alertDialog$Builder.a);
                    return false;
                }
            } catch (Exception e) {
                mf4.g(e, true);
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
            arrayList.add(new nxb(undoViewArr[i], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.uj));
            i++;
        }
        arrayList.add(new nxb(this.R, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.h5));
        eua euaVar = this.r;
        if (euaVar != null) {
            editTextBoldCursor = euaVar.getSearchField();
        } else {
            editTextBoldCursor = null;
        }
        arrayList.add(new nxb(editTextBoldCursor, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.j5));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.hj));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.ij));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.nj));
        arrayList.add(new nxb(this.R, 393216, new Class[]{zca.class}, new String[]{"imageView"}, (Drawable[]) null, (mxb) null, nwb.cj));
        arrayList.add(new nxb(this.R, 393216, new Class[]{zca.class}, new String[]{"imageView"}, (Drawable[]) null, (mxb) null, nwb.fj));
        arrayList.add(new nxb(this.R, 393248, new Class[]{zca.class}, new String[]{"imageView"}, (Drawable[]) null, (mxb) null, nwb.bj));
        arrayList.add(new nxb(this.R, 393248, new Class[]{zca.class}, new String[]{"imageView"}, (Drawable[]) null, (mxb) null, nwb.ej));
        arrayList.add(new nxb(this.R, 196608, new Class[]{fj6.class}, new String[]{"frameLayout"}, (Drawable[]) null, (mxb) null, nwb.Fi));
        return arrayList;
    }

    public final void h0(int i) {
        eaf addVar;
        if (this.F == null) {
            return;
        }
        List<rp5> asList = Arrays.asList(new rp5[]{new Object(), new Object()});
        gp5 onCreateCircleOptions = ((edf) org.telegram.messenger.a.j()).onCreateCircleOptions();
        double latitude = this.z0.getLatitude();
        double longitude = this.z0.getLongitude();
        xj2 xj2Var = (xj2) ((cv4) onCreateCircleOptions).a;
        LatLng latLng = new LatLng(latitude, longitude);
        xj2Var.getClass();
        xj2Var.a = latLng;
        double d = i;
        xj2 xj2Var2 = (xj2) ((cv4) onCreateCircleOptions).a;
        xj2Var2.b = d;
        if (s0()) {
            xj2Var2.d = -1771658281;
            xj2Var2.e = 476488663;
        } else {
            xj2Var2.d = -1774024971;
            xj2Var2.e = 474121973;
        }
        ArrayList arrayList = new ArrayList();
        for (rp5 rp5Var : asList) {
            if (rp5Var instanceof qp5) {
                arrayList.add(new h83(20.0f, (byte) 1));
            } else if (rp5Var instanceof pp5) {
                arrayList.add(new h83(20.0f, (byte) 0));
            }
        }
        xj2Var2.r = arrayList;
        xj2Var2.c = 2.0f;
        a65 a65Var = this.F;
        kt4 kt4Var = a65Var.a;
        kt4Var.getClass();
        try {
            wje wjeVar = (wje) kt4Var.b;
            Parcel R = wjeVar.R();
            oud.b(R, xj2Var2);
            Parcel Q = wjeVar.Q(R, 35);
            IBinder readStrongBinder = Q.readStrongBinder();
            int i2 = u5f.b;
            if (readStrongBinder == null) {
                addVar = 0;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.ICircleDelegate");
                if (queryLocalInterface instanceof eaf) {
                    addVar = (eaf) queryLocalInterface;
                } else {
                    addVar = new add(readStrongBinder, "com.google.android.gms.maps.model.internal.ICircleDelegate", (byte) 6);
                }
            }
            Q.recycle();
            vj2 vj2Var = new vj2(addVar);
            dq4 dq4Var = new dq4(a65Var, vj2Var, false, (byte) 3);
            a65Var.c.put(vj2Var, dq4Var);
            this.L = dq4Var;
        } catch (RemoteException e) {
            c9d.j(e);
        }
    }

    public final Bitmap i0(li6 li6Var) {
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
                zc0 zc0Var = new zc0((iwb) null);
                TLRPC.User user = li6Var.c;
                if (user != null) {
                    zc0Var.q(user);
                } else {
                    TLRPC.Chat chat = li6Var.d;
                    if (chat != null) {
                        zc0Var.p(chat);
                    }
                }
                canvas.translate(bm.M(6.0f), bm.M(6.0f));
                zc0Var.setBounds(0, 0, bm.M(50.0f), bm.M(50.0f));
                zc0Var.draw(canvas);
                canvas.restore();
                ImageReceiver imageReceiver = li6Var.h;
                if (imageReceiver != null && imageReceiver.C()) {
                    bitmap = li6Var.h.n();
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
                mf4.g(th, true);
                return bitmap2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override
    public final boolean isLightStatusBar() {
        if (vo2.h(getThemedColor(nwb.d6)) > 0.699999988079071d) {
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
        return this instanceof rv1;
    }

    public final void k0(ArrayList arrayList) {
        ip5 ip5Var;
        if (this.n0) {
            ip5Var = ((edf) org.telegram.messenger.a.j()).onCreateLatLngBoundsBuilder();
        } else {
            ip5Var = null;
        }
        int currentTime = getConnectionsManager().getCurrentTime();
        for (int i = 0; i < arrayList.size(); i++) {
            TLRPC.Message message = (TLRPC.Message) arrayList.get(i);
            int i2 = message.date;
            TLRPC.MessageMedia messageMedia = message.media;
            int i3 = messageMedia.period;
            if (i2 + i3 > currentTime || i3 == Integer.MAX_VALUE) {
                if (ip5Var != null) {
                    TLRPC.GeoPoint geoPoint = messageMedia.geo;
                    ((tm4) ip5Var).T(new np5(geoPoint.lat, geoPoint._long));
                }
                c0(message);
                if (this.c.getVisibility() != 8 && pa7.C1(message.from_id) != getUserConfig().e()) {
                    this.c.setVisibility(0);
                    this.E = true;
                    this.c.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(180L).setListener(new cx4(this, (byte) 20)).start();
                }
            }
        }
        if (ip5Var != null) {
            if (this.n0) {
                this.R.A0(0, bm.M(99.0f), null);
            }
            this.n0 = false;
            this.Q.N(this.o0);
            if (this.J0.D3()) {
                try {
                    tm4 tm4Var = (tm4) ip5Var;
                    np5 a = tm4Var.L().a();
                    np5 z0 = z0(a, 100.0d, 100.0d);
                    tm4Var.T(z0(a, -100.0d, -100.0d));
                    tm4Var.T(z0);
                    y55 L = tm4Var.L();
                    if (arrayList.size() > 1) {
                        try {
                            fp5 newCameraUpdateLatLngBounds = ((edf) org.telegram.messenger.a.j()).newCameraUpdateLatLngBounds(L, bm.M(113.0f));
                            this.G = newCameraUpdateLatLngBounds;
                            this.F.h(newCameraUpdateLatLngBounds);
                            this.G = null;
                        } catch (Exception e) {
                            mf4.g(e, true);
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
                li6 li6Var = (li6) arrayList2.get(i3);
                z55 z55Var = li6Var.e;
                if (z55Var != null && (message = li6Var.b) != null && (messageMedia = message.media) != null && ((i2 = messageMedia.period) == Integer.MAX_VALUE || message.date + i2 > i)) {
                    arrayList.add(z55Var.a());
                }
            }
            if (this.p0.f(getUserConfig().e()) != null) {
                z = true;
            } else {
                z = false;
            }
            Location location = this.z0;
            if (location != null && !z) {
                arrayList.add(new np5(location.getLatitude(), this.z0.getLongitude()));
            }
            if (arrayList.size() >= 2) {
                try {
                    ip5 onCreateLatLngBoundsBuilder = ((edf) org.telegram.messenger.a.j()).onCreateLatLngBoundsBuilder();
                    int size2 = arrayList.size();
                    double d = -1.7976931348623157E308d;
                    int i4 = 0;
                    double d2 = Double.MAX_VALUE;
                    double d3 = Double.MAX_VALUE;
                    double d4 = -1.7976931348623157E308d;
                    while (i4 < size2) {
                        np5 np5Var = (np5) arrayList.get(i4);
                        z2 = z4;
                        try {
                            ((tm4) onCreateLatLngBoundsBuilder).T(np5Var);
                            int i5 = size2;
                            z3 = true;
                            try {
                                double d5 = np5Var.a;
                                if (d5 < d2) {
                                    d2 = d5;
                                }
                                if (d5 > d) {
                                    d = d5;
                                }
                                double d6 = np5Var.b;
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
                                mf4.g(e, z3);
                                return z2;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            z3 = true;
                            mf4.g(e, z3);
                            return z2;
                        }
                    }
                    z2 = z4;
                    z3 = true;
                    double d7 = (d2 + d) / 2.0d;
                    double d8 = (d3 + d4) / 2.0d;
                    double radians = Math.toRadians(d4 - d3) * 6366198.0d * Math.cos(Math.toRadians(d7));
                    if (Math.toRadians(d - d2) * 6366198.0d < 30.0d || radians < 30.0d) {
                        tm4 tm4Var = (tm4) onCreateLatLngBoundsBuilder;
                        tm4Var.T(new np5(1.3499999414033853E-4d + d7, d8 + Math.toDegrees(15.0d / (Math.cos(Math.toRadians(d7)) * 6366198.0d))));
                        tm4Var.T(new np5(d7 - 1.3499999414033853E-4d, d8 + Math.toDegrees((-15.0d) / (Math.cos(Math.toRadians(d7)) * 6366198.0d))));
                    }
                    this.F.c(((edf) org.telegram.messenger.a.j()).newCameraUpdateLatLngBounds(((tm4) onCreateLatLngBoundsBuilder).L(), bm.M(60.0f)));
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
                    this.O0 = j07.x(66.0f, measuredHeight, i2);
                } else if (b == 2) {
                    this.O0 = j07.x(73.0f, measuredHeight, i2);
                } else {
                    this.O0 = j07.x(66.0f, measuredHeight, i2);
                }
                ji6 ji6Var = this.R0;
                if (ji6Var != null && ji6Var.Y(8) > 0) {
                    this.O0 -= bm.M(200.0f);
                }
                this.c0 = bm.M(100.0f) + (measuredHeight - this.O0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.P.getLayoutParams();
                layoutParams.height = bm.M(29.0f) + this.O0;
                this.P.setLayoutParams(layoutParams);
                this.Q.P(this.O0);
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ((pu) ((ao2) this.H).b).getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = p0();
                    a65 a65Var = this.F;
                    if (a65Var != null) {
                        a65Var.n(bm.M(70.0f), 0, bm.M(70.0f), o0());
                    }
                    ((pu) ((ao2) this.H).b).setLayoutParams(layoutParams2);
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
                    N0(false);
                    this.R.post(new rx1(this, i, (byte) 3));
                    return;
                }
                N0(false);
            }
        }
    }

    public final int o0() {
        return bm.M(10.0f) + this.h0 + this.c0;
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        m59 m59Var = this.O;
        if (m59Var != null) {
            if (z) {
                m59Var.a();
                return false;
            }
        } else {
            kp5 kp5Var = this.H;
            if (kp5Var != null && ((GLSurfaceView) ((ao2) kp5Var).f) != null && !this.J) {
                if (z) {
                    A0();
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
        getNotificationCenter().b(this, dv7.s);
        dv7.e().b(this, dv7.A4);
        dv7.e().b(this, dv7.B4);
        dv7.e().b(this, dv7.I4);
        pa7 pa7Var = this.J0;
        if (pa7Var != null && pa7Var.D3()) {
            getNotificationCenter().b(this, 1);
            getNotificationCenter().b(this, dv7.o0);
        }
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        hq6 hq6Var = this.e0;
        if (hq6Var != null) {
            hq6Var.i = true;
            hq6Var.g = false;
            hq6Var.f();
            hq6Var.d = null;
            hq6Var.e = null;
            hq6Var.f = null;
        }
        dv7.e().n(this, dv7.A4);
        dv7.e().n(this, dv7.B4);
        dv7.e().n(this, dv7.I4);
        getNotificationCenter().n(this, dv7.s);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, dv7.o0);
        M0();
        if (this.G0 != null) {
            try {
                ((xo3) org.telegram.messenger.a.i()).removeLocationUpdates(this.G0);
            } catch (Exception e) {
                mf4.g(e, true);
            }
        }
        this.C0 = null;
        this.D0 = null;
        try {
            kp5 kp5Var = this.H;
            if (kp5Var != null) {
                ((ao2) kp5Var).z();
            }
        } catch (Exception e2) {
            mf4.g(e2, true);
        }
        UndoView undoView = this.x[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        gi6 gi6Var = this.Q;
        if (gi6Var != null) {
            gi6Var.F();
        }
        i62 i62Var = this.T;
        if (i62Var != null) {
            i62Var.F();
        }
        zh6 zh6Var = this.Q0;
        if (zh6Var != null) {
            bm.r(zh6Var);
            this.Q0 = null;
        }
        ArrayList arrayList = this.o0;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            li6 li6Var = (li6) arrayList.get(i);
            ImageReceiver imageReceiver = li6Var.h;
            if (imageReceiver != null) {
                imageReceiver.K();
                li6Var.h = null;
            }
        }
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        d0();
    }

    @Override
    public final void onLowMemory() {
        kv9 kv9Var;
        super.onLowMemory();
        kp5 kp5Var = this.H;
        if (kp5Var != null && this.x0 && (kv9Var = (kv9) ((d6c) ((pu) ((ao2) kp5Var).b).b).b) != null) {
            try {
                gaf gafVar = (gaf) kv9Var.c;
                gafVar.V(gafVar.R(), 6);
            } catch (RemoteException e) {
                c9d.j(e);
            }
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        kp5 kp5Var = this.H;
        if (kp5Var != null && this.x0) {
            try {
                ((ao2) kp5Var).A();
            } catch (Exception e) {
                mf4.g(e, true);
            }
        }
        UndoView undoView = this.x[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        this.y0 = false;
        M0();
        if (this.G0 != null) {
            try {
                ((xo3) org.telegram.messenger.a.i()).removeLocationUpdates(this.G0);
            } catch (Exception e2) {
                mf4.g(e2, true);
            }
        }
        P0();
    }

    @Override
    public final void onResume() {
        Activity parentActivity;
        super.onResume();
        bm.Y2(getParentActivity(), this.classGuid);
        bm.B2(getParentActivity(), this.classGuid);
        kp5 kp5Var = this.H;
        if (kp5Var != null && this.x0) {
            try {
                ((ao2) kp5Var).B();
            } catch (Throwable th) {
                mf4.g(th, true);
            }
        }
        this.y0 = true;
        K0();
        L0();
        D0();
        n0(true);
        if (j0()) {
            this.t0 = false;
        } else if (this.t0 && (parentActivity = getParentActivity()) != null) {
            this.t0 = false;
            if (parentActivity.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                parentActivity.requestPermissions(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, 2);
            }
        }
        zh6 zh6Var = this.Q0;
        if (zh6Var != null) {
            bm.r(zh6Var);
            bm.g3(this.Q0, 5000L);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            f0();
        } catch (Exception e) {
            mf4.g(e, true);
        }
        try {
            eua euaVar = this.r;
            if (euaVar != null && euaVar.getSearchField() != null) {
                this.r.getSearchField().setCursorColor(getThemedColor(nwb.j5));
            }
        } catch (Exception e2) {
            mf4.g(e2, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && !z2) {
            try {
                if (((pu) ((ao2) this.H).b).getParent() instanceof ViewGroup) {
                    ((ViewGroup) ((pu) ((ao2) this.H).b).getParent()).removeView((pu) ((ao2) this.H).b);
                }
            } catch (Exception unused) {
            }
            b6 b6Var = this.P;
            if (b6Var != null) {
                b6Var.addView((pu) ((ao2) this.H).b, 0, k1f.e(-1, p0(), 51));
                N0(false);
                y0();
                D0();
                return;
            }
            View view = this.fragmentView;
            if (view != null) {
                ((FrameLayout) view).addView((pu) ((ao2) this.H).b, 0, k1f.e(-1, -1, 51));
            }
        }
    }

    public final int p0() {
        return bm.M(10.0f) + this.O0 + this.c0;
    }

    public final boolean q0() {
        ArrayList arrayList = (ArrayList) getLocationController().c.f(pa7.B0(this.J0.k));
        if (arrayList != null && arrayList.isEmpty()) {
            k0(arrayList);
        } else {
            arrayList = null;
        }
        if (gi3.y(this.m0)) {
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-this.m0));
            if (we2.T(M0) && !M0.megagroup) {
                return false;
            }
        }
        TLRPC.TL_messages_getRecentLocations tL_messages_getRecentLocations = new TLRPC.TL_messages_getRecentLocations();
        long B0 = pa7.B0(this.J0.k);
        tL_messages_getRecentLocations.peer = getMessagesController().j1(B0);
        tL_messages_getRecentLocations.limit = 100;
        getConnectionsManager().sendRequest(tL_messages_getRecentLocations, new fx2(this, B0, (byte) 1));
        if (arrayList != null) {
            return true;
        }
        return false;
    }

    public final UndoView r0() {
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

    public final boolean s0() {
        if ((getResourceProvider() == null && nwb.I.o()) || bm.B(getThemedColor(nwb.d6)) < 0.721f) {
            return true;
        }
        return false;
    }

    public final void t0(int i) {
        float e;
        float f;
        TLRPC.TL_messageMediaVenue H = this.T.H(i);
        if (H != null && H.icon != null && this.F != null) {
            this.K0 = true;
            this.simpleActionBar.x(true);
            boolean equals = "pin".equals(H.icon);
            a65 a65Var = this.F;
            if (equals) {
                e = a65Var.e();
                f = 4.0f;
            } else {
                e = a65Var.e();
                f = 9.0f;
            }
            float f2 = e - f;
            a65 a65Var2 = this.F;
            IMapsProvider j = org.telegram.messenger.a.j();
            TLRPC.GeoPoint geoPoint = H.geo;
            a65Var2.b(((edf) j).newCameraUpdateLatLngZoom(new np5(geoPoint.lat, geoPoint._long), f2));
            Location location = this.A0;
            if (location != null) {
                location.setLatitude(H.geo.lat);
                this.A0.setLongitude(H.geo._long);
            }
            this.Q.L(this.A0);
        }
    }

    public final void u0() {
        zh6 zh6Var;
        getLocationController().j(this.m0);
        if (!this.isPaused && (zh6Var = this.Q0) != null) {
            bm.g3(zh6Var, 5000L);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0() {
        this.glassEngine.g();
    }

    public final void w0(int i, TLRPC.User user, boolean z) {
        int i2;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        if (z) {
            dj6 h = getLocationController().h(this.m0);
            if (h != null) {
                TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
                tL_messages_editMessage.peer = getMessagesController().j1(h.a);
                tL_messages_editMessage.id = h.b;
                tL_messages_editMessage.flags |= 16384;
                TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
                tL_messages_editMessage.media = tL_inputMediaGeoLive;
                tL_inputMediaGeoLive.stopped = false;
                tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPoint();
                Location location = ej6.f(this.currentAccount).s;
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
                inputMedia.heading = ej6.e(location);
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
                pa7 pa7Var = h.h;
                if (pa7Var != null && (message = pa7Var.k) != null && (messageMedia = message.media) != null) {
                    messageMedia.period = i2;
                    getMessagesStorage().t1(h.h.k, null, null, true);
                }
                getConnectionsManager().sendRequest(tL_messages_editMessage, null);
                dv7.e().k(dv7.I4, new Object[0]);
                return;
            }
            return;
        }
        I0(i, 0, user);
    }

    public final void x0() {
        this.glassEngine.g();
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
    }

    public final void y0() {
        SharedPreferences e1;
        int i;
        ImageView imageView = this.c;
        if (imageView != null && imageView.getVisibility() == 0 && !this.E && (i = (e1 = xi7.e1()).getInt("proximityhint", 0)) < 3) {
            e1.edit().putInt("proximityhint", i + 1).commit();
            if (gi3.D(this.m0)) {
                this.s.u(kh6.a0("ProximityTooltioUser", null, 2131746278, bkc.k(getMessagesController().X1(Long.valueOf(this.m0)), true)));
            } else {
                this.s.u(kh6.M0(2131746279, null));
            }
            this.s.w();
        }
    }
}
