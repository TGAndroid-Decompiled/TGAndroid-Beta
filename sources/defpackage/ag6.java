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
public class ag6 extends e implements gr7 {
    public Location A0;
    public int B0;
    public tq2 C0;
    public l35 D0;
    public boolean E;
    public boolean E0;
    public m35 F;
    public qm5 F0;
    public sm5 G;
    public if6 G0;
    public xm5 H;
    public TLRPC.TL_channelLocation H0;
    public sm5 I;
    public TLRPC.TL_channelLocation I0;
    public boolean J;
    public z77 J0;
    public float K;
    public boolean K0;
    public jl4 L;
    public boolean L0;
    public double M;
    public wf6 M0;
    public boolean N;
    public final byte N0;
    public q19 O;
    public int O0;
    public b6 P;
    public uf6 P0;
    public qf6 Q;
    public jf6 Q0;
    public eu R;
    public tf6 R0;
    public qb9 S;
    public m85 S0;
    public m52 T;
    public TL_stories.MediaArea T0;
    public View U;
    public boolean U0;
    public a86 V;
    public boolean V0;
    public oqa W;
    public Boolean W0;
    public FrameLayout X;
    public FrameLayout Y;
    public ul0 Z;
    public ImageView a;
    public final RectF a0;
    public TextView b;
    public int b0;
    public ImageView c;
    public int c0;
    public oqa d;
    public TextureView d0;
    public LinearLayout e;
    public pn6 e0;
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
    public final fl6 p0;
    public long q0;
    public oqa r;
    public boolean r0;
    public kj5 s;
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

    public ag6(int i) {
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
        this.p0 = new fl6();
        this.q0 = -1L;
        this.t0 = true;
        this.O0 = (gl.q.x - a.getCurrentActionBarHeight()) - gl.M(66.0f);
        this.V0 = true;
        this.N0 = i;
        gl.b0();
    }

    public static View k0(View view, Class cls) {
        if (cls.isInstance(view)) {
            return (View) cls.cast(view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                View k0 = k0(viewGroup.getChildAt(i), cls);
                if (k0 != null) {
                    return k0;
                }
            }
            return null;
        }
        return null;
    }

    public static an5 y0(an5 an5Var, double d, double d2) {
        double d3 = an5Var.a;
        return new an5(d3 + Math.toDegrees(d / 6366198.0d), an5Var.b + Math.toDegrees(d2 / (Math.cos(Math.toRadians(d3)) * 6366198.0d)));
    }

    public final void A0(vf6 vf6Var) {
        double d;
        double d2;
        TLRPC.Message message;
        if (vf6Var != null && (message = vf6Var.b) != null) {
            TLRPC.GeoPoint geoPoint = message.media.geo;
            d = geoPoint.lat;
            d2 = geoPoint._long;
        } else {
            z77 z77Var = this.J0;
            if (z77Var != null) {
                TLRPC.GeoPoint geoPoint2 = z77Var.k.media.geo;
                d = geoPoint2.lat;
                d2 = geoPoint2._long;
            } else {
                TLRPC.GeoPoint geoPoint3 = this.H0.geo_point;
                d = geoPoint3.lat;
                d2 = geoPoint3._long;
            }
        }
        boolean z = r11.a;
        org.telegram.messenger.a.q();
        if (this.z0 != null) {
            try {
                getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(Locale.US, "http://maps.google.com/maps?saddr=%f,%f&daddr=%f,%f", Double.valueOf(this.z0.getLatitude()), Double.valueOf(this.z0.getLongitude()), Double.valueOf(d), Double.valueOf(d2)))));
                return;
            } catch (Exception e) {
                zd4.g(e, true);
                return;
            }
        }
        try {
            getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(Locale.US, "http://maps.google.com/maps?saddr=&daddr=%f,%f", Double.valueOf(d), Double.valueOf(d2)))));
        } catch (Exception e2) {
            zd4.g(e2, true);
        }
    }

    public final void B0(final boolean z) {
        final TLRPC.User user;
        if (this.M0 != null && !i0() && getParentActivity() != null && this.z0 != null && f0()) {
            if (bh3.D(this.m0)) {
                user = getMessagesController().X1(Long.valueOf(this.m0));
            } else {
                user = null;
            }
            showDialog(ij.B(getParentActivity(), z, user, new oi7() {
                @Override
                public final void a(int i) {
                    boolean z2 = z;
                    ag6.this.v0(i, user, z2);
                }
            }, null));
        }
    }

    public final void C0() {
        SurfaceView surfaceView;
        SurfaceView surfaceView2;
        if (this.e0 != null && this.H != null) {
            TextureView textureView = this.d0;
            if ((textureView == null || !textureView.isAttachedToWindow()) && ((surfaceView = this.e0.d) == null || !surfaceView.isAttachedToWindow())) {
                rt rtVar = (rt) ((dn2) this.H).b;
                TextureView textureView2 = (TextureView) k0(rtVar, TextureView.class);
                this.d0 = textureView2;
                pn6 pn6Var = this.e0;
                if (textureView2 == null) {
                    surfaceView2 = (SurfaceView) k0(rtVar, SurfaceView.class);
                } else {
                    surfaceView2 = null;
                }
                if (pn6Var.d != surfaceView2) {
                    pn6Var.d = surfaceView2;
                    pn6Var.c();
                }
                TextureView textureView3 = this.d0;
                if (textureView3 != null) {
                    TextureView.SurfaceTextureListener surfaceTextureListener = textureView3.getSurfaceTextureListener();
                    if (!(surfaceTextureListener instanceof xf6)) {
                        this.d0.setSurfaceTextureListener(new xf6(this, surfaceTextureListener));
                    }
                }
                O0();
            }
            TextureView textureView4 = this.d0;
            if (textureView4 == null) {
                this.e0.c();
                return;
            }
            TextureView.SurfaceTextureListener surfaceTextureListener2 = textureView4.getSurfaceTextureListener();
            if (!(surfaceTextureListener2 instanceof xf6)) {
                this.d0.setSurfaceTextureListener(new xf6(this, surfaceTextureListener2));
            }
        }
    }

    public final void D0(Location location) {
        if (location == null) {
            return;
        }
        this.z0 = new Location(location);
        vf6 vf6Var = (vf6) this.p0.f(getUserConfig().e());
        ng6 h = getLocationController().h(this.m0);
        if (vf6Var != null && h != null && vf6Var.b.id == h.b) {
            an5 an5Var = new an5(location.getLatitude(), location.getLongitude());
            vf6Var.e.b(an5Var);
            l35 l35Var = vf6Var.f;
            if (l35Var != null) {
                l35Var.b(an5Var);
            }
            if (this.q0 == vf6Var.a) {
                this.F.b(((n9f) org.telegram.messenger.a.j()).newCameraUpdateLatLng(vf6Var.e.a()));
            }
        }
        if (this.J0 == null && this.H0 == null && this.F != null) {
            an5 an5Var2 = new an5(location.getLatitude(), location.getLongitude());
            qf6 qf6Var = this.Q;
            if (qf6Var != null) {
                qf6Var.M(this.z0);
            }
            if (!this.K0) {
                this.A0 = new Location(location);
                if (this.L0) {
                    this.F.b(((n9f) org.telegram.messenger.a.j()).newCameraUpdateLatLng(an5Var2));
                } else {
                    this.L0 = true;
                    this.F.h(((n9f) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(an5Var2, this.F.e() - 4.0f));
                }
            }
        } else {
            this.Q.M(this.z0);
        }
        q19 q19Var = this.O;
        if (q19Var != null) {
            q19Var.c(true);
        }
        jl4 jl4Var = this.L;
        if (jl4Var != null) {
            double latitude = this.z0.getLatitude();
            double longitude = this.z0.getLongitude();
            zi2 zi2Var = (zi2) jl4Var.b;
            LatLng latLng = new LatLng(latitude, longitude);
            zi2Var.getClass();
            try {
                uwe uweVar = (uwe) zi2Var.a;
                Parcel R = uweVar.R();
                yqd.b(R, latLng);
                uweVar.V(R, 3);
            } catch (RemoteException e) {
                p5d.k(e);
                return;
            }
        }
        tq2 tq2Var = this.C0;
        if (tq2Var != null) {
            tq2Var.a(this.z0);
        }
        P0(true);
        Q0();
    }

    public final void E0(View view) {
        ul0 c = getBaseSimpleGlass().c.c(view, null, false);
        c.q(ezd.l(getResourceProvider()));
        c.s(gl.M(23.0f));
        c.r(gl.M(6.0f));
        view.setBackground(c);
        c4f.a(view);
    }

    public final void F0(z77 z77Var) {
        this.J0 = z77Var;
        this.m0 = z77.B0(z77Var.k);
    }

    public final void G0(vf6 vf6Var) {
        if (vf6Var.h == null) {
            TLRPC.User user = vf6Var.c;
            TLRPC.Chat chat = vf6Var.d;
            if (user == null && chat == 0) {
                return;
            }
            bc0 bc0Var = new bc0((vsb) null);
            if (user != null) {
                bc0Var.q(user);
            } else {
                bc0Var.p(chat);
            }
            ImageReceiver imageReceiver = new ImageReceiver(null);
            imageReceiver.d = this.currentAccount;
            imageReceiver.h1 = new c54(this, vf6Var, (byte) 19);
            imageReceiver.I();
            if (user == null) {
                user = chat;
            }
            imageReceiver.U(user, bc0Var, null);
            vf6Var.h = imageReceiver;
        }
    }

    public final void H0(int i, int i2, TLRPC.User user) {
        TLRPC.TL_messageMediaGeoLive tL_messageMediaGeoLive = new TLRPC.TL_messageMediaGeoLive();
        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
        tL_messageMediaGeoLive.geo = tL_geoPoint;
        tL_geoPoint.lat = gl.c0(this.z0.getLatitude());
        tL_messageMediaGeoLive.geo._long = gl.c0(this.z0.getLongitude());
        tL_messageMediaGeoLive.heading = og6.e(this.z0);
        int i3 = tL_messageMediaGeoLive.flags;
        tL_messageMediaGeoLive.period = i;
        tL_messageMediaGeoLive.proximity_notification_radius = i2;
        tL_messageMediaGeoLive.flags = i3 | 9;
        this.M0.b(tL_messageMediaGeoLive, this.N0, true, 0, 0L);
        if (i2 > 0) {
            this.O.M = true;
            this.c.setImageResource(2131232219);
            q19 q19Var = this.O;
            if (q19Var != null) {
                q19Var.a();
            }
            q0().k(0L, 24, Integer.valueOf(i2), user, null, null);
            return;
        }
        finishFragment();
    }

    public final void I0(boolean z, boolean z2) {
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
        scaleX.scaleY(f4).setInterpolator(q53.h).setDuration(420L).withEndAction(new xfc((byte) 24, this, z)).start();
    }

    public final void J0() {
        if (this.F != null && this.y0) {
            tq2 tq2Var = this.C0;
            if (tq2Var == null) {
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
                        tq2Var = new tq2(new if6(this, (byte) 3));
                        this.C0 = tq2Var;
                    } else {
                        return;
                    }
                } catch (Exception e) {
                    zd4.g(e, true);
                    return;
                }
            }
            tq2Var.a(this.z0);
            tq2 tq2Var2 = this.C0;
            if (!tq2Var2.f) {
                try {
                    if (tq2Var2.b == null) {
                        SensorManager sensorManager2 = (SensorManager) org.telegram.messenger.a.b.getSystemService("sensor");
                        tq2Var2.b = sensorManager2;
                        if (sensorManager2 != null) {
                            Sensor defaultSensor = sensorManager2.getDefaultSensor(11);
                            tq2Var2.c = defaultSensor;
                            if (defaultSensor == null) {
                                tq2Var2.d = tq2Var2.b.getDefaultSensor(1);
                                tq2Var2.e = tq2Var2.b.getDefaultSensor(2);
                            }
                        } else {
                            return;
                        }
                    }
                    Sensor sensor = tq2Var2.c;
                    if (sensor != null) {
                        tq2Var2.b.registerListener(tq2Var2, sensor, 1);
                    } else {
                        Sensor sensor2 = tq2Var2.d;
                        if (sensor2 != null && tq2Var2.e != null) {
                            tq2Var2.b.registerListener(tq2Var2, sensor2, 1);
                            tq2Var2.b.registerListener(tq2Var2, tq2Var2.e, 1);
                        } else {
                            return;
                        }
                    }
                    tq2Var2.f = true;
                    tq2Var2.I = 0L;
                } catch (Exception e2) {
                    zd4.g(e2, true);
                }
            }
        }
    }

    public final void K0() {
        if (this.y0 && !this.k0) {
            if (this.G0 == null) {
                qm5 onCreateLocationRequest = ((un3) org.telegram.messenger.a.i()).onCreateLocationRequest();
                this.F0 = onCreateLocationRequest;
                ((i35) onCreateLocationRequest).c();
                ((i35) this.F0).b();
                ((i35) this.F0).a();
                this.G0 = new if6(this, (byte) 2);
            }
            try {
                ((un3) org.telegram.messenger.a.i()).requestLocationUpdates(this.F0, this.G0);
            } catch (Exception e) {
                zd4.g(e, true);
            }
        }
    }

    public final void L0() {
        tq2 tq2Var = this.C0;
        if (tq2Var != null && tq2Var.f) {
            tq2Var.f = false;
            tq2Var.x = false;
            try {
                tq2Var.b.unregisterListener(tq2Var);
            } catch (Exception e) {
                zd4.g(e, true);
            }
        }
    }

    public final void M0(boolean z) {
        int i;
        int i2;
        FrameLayout.LayoutParams layoutParams;
        int i3;
        vc9 L = this.R.L(0);
        if (L != null) {
            i = (int) L.a.getY();
            i2 = Math.min(i, 0) + this.O0;
            this.b0 = (this.O0 + i) - this.h0;
        } else {
            i = -this.P.getMeasuredHeight();
            this.b0 = -gl.M(41.0f);
            i2 = 0;
        }
        this.R.invalidate();
        if (((FrameLayout.LayoutParams) this.P.getLayoutParams()) != null) {
            xm5 xm5Var = this.H;
            int i4 = 4;
            if (i2 <= 0) {
                if (((rt) ((dn2) xm5Var).b).getVisibility() == 0) {
                    ((rt) ((dn2) this.H).b).setVisibility(4);
                    this.P.setVisibility(4);
                }
            } else if (((rt) ((dn2) xm5Var).b).getVisibility() == 4) {
                ((rt) ((dn2) this.H).b).setVisibility(0);
                this.P.setVisibility(0);
            }
            this.P.setTranslationY(Math.min(0, i));
            int i5 = -i;
            ((rt) ((dn2) this.H).b).setTranslationY(Math.max(0, i5 / 2));
            FrameLayout frameLayout = this.X;
            float f = 48.0f;
            if (frameLayout != null) {
                frameLayout.setTranslationY(-Math.min(0, i));
                float l = Utilities.l((rw6.y(53.0f, i2 - this.h0, gl.M(46.0f) + pg0.h(this.mSystemInsets.b)) - gl.M(7.0f)) / gl.M(48.0f));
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
                O0();
            }
            View view = this.U;
            if (view != null) {
                if (view.getTag() != null) {
                    f = 69.0f;
                }
                int M = ((i2 / 2) + (i5 - gl.M(f))) - (this.h0 / 2);
                this.B0 = M;
                view.setTranslationY(M);
            }
            if (!z && (layoutParams = (FrameLayout.LayoutParams) ((rt) ((dn2) this.H).b).getLayoutParams()) != null && layoutParams.height != o0()) {
                layoutParams.height = o0();
                m35 m35Var = this.F;
                if (m35Var != null) {
                    m35Var.n(gl.M(70.0f), 0, gl.M(70.0f), n0());
                }
                ((rt) ((dn2) this.H).b).setLayoutParams(layoutParams);
            }
        }
    }

    public final void N0() {
        if (this.u0) {
            boolean z = this.w0;
            qb9 qb9Var = this.S;
            if (z) {
                qb9Var.setEmptyView(null);
                this.e.setVisibility(8);
                this.S.setVisibility(8);
                return;
            }
            qb9Var.setEmptyView(this.e);
            return;
        }
        this.e.setVisibility(8);
    }

    public final void O0() {
        xm5 xm5Var;
        boolean z;
        b6 b6Var;
        pn6 pn6Var = this.e0;
        if (pn6Var != null && (xm5Var = this.H) != null) {
            rt rtVar = (rt) ((dn2) xm5Var).b;
            if (this.d0 == null && this.y0 && !isFinishing() && (b6Var = this.P) != null && b6Var.getVisibility() == 0 && rtVar.getParent() != null && rtVar.getVisibility() == 0) {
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

    public final void P0(boolean z) {
        Location location;
        boolean z2;
        float f;
        int i;
        if (this.F != null && (location = this.z0) != null) {
            tq2 tq2Var = this.C0;
            if (tq2Var != null && tq2Var.H) {
                z2 = true;
            } else {
                z2 = false;
            }
            try {
                l35 l35Var = this.D0;
                int i2 = 2131231656;
                if (l35Var == null) {
                    li4 li4Var = (li4) ((n9f) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                    ((jo6) li4Var.b).a = new LatLng(this.z0.getLatitude(), this.z0.getLongitude());
                    jo6 jo6Var = (jo6) li4Var.b;
                    jo6Var.r = true;
                    jo6Var.e = 0.5f;
                    jo6Var.f = 0.5f;
                    if (z2) {
                        i = 2131231657;
                    } else {
                        i = 2131231656;
                    }
                    jo6Var.d = tyd.b(i);
                    this.D0 = this.F.a(li4Var);
                    this.E0 = z2;
                } else if (z) {
                    double latitude = location.getLatitude();
                    double longitude = this.z0.getLongitude();
                    io6 io6Var = l35Var.a;
                    LatLng latLng = new LatLng(latitude, longitude);
                    io6Var.getClass();
                    try {
                        vrf vrfVar = (vrf) io6Var.a;
                        Parcel R = vrfVar.R();
                        yqd.b(R, latLng);
                        vrfVar.V(R, 3);
                    } catch (RemoteException e) {
                        throw new RuntimeException(e);
                    }
                }
                l35 l35Var2 = this.D0;
                if (l35Var2 != null) {
                    if (z2 != this.E0) {
                        if (z2) {
                            i2 = 2131231657;
                        }
                        l35Var2.a.a(tyd.b(i2));
                        this.E0 = z2;
                    }
                    l35 l35Var3 = this.D0;
                    if (z2) {
                        f = this.C0.G;
                    } else {
                        f = 0.0f;
                    }
                    l35Var3.c(f);
                }
            } catch (Exception e2) {
                zd4.g(e2, true);
            }
        }
    }

    public final void Q0() {
        int i;
        boolean z;
        TLRPC.MessageMedia messageMedia;
        int i2;
        if (this.b == null) {
            return;
        }
        boolean z2 = false;
        if (this.r0) {
            I0(false, true);
            l0();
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
            TLRPC.Message message = ((vf6) arrayList.get(i4)).b;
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
        I0(z2, true);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(zsb.A6));
        hashSet.add(Integer.valueOf(zsb.G6));
        hashSet.add(Integer.valueOf(zsb.n5));
        hashSet.add(Integer.valueOf(zsb.a7));
        hashSet.add(Integer.valueOf(zsb.b7));
        hashSet.add(Integer.valueOf(zsb.Ji));
        hashSet.add(Integer.valueOf(zsb.fj));
        hashSet.add(Integer.valueOf(zsb.ij));
        hashSet.add(Integer.valueOf(zsb.U7));
        hashSet.add(Integer.valueOf(zsb.T7));
        hashSet.add(Integer.valueOf(zsb.S7));
        hashSet.add(Integer.valueOf(zsb.R7));
        hashSet.add(Integer.valueOf(zsb.Q7));
        hashSet.add(Integer.valueOf(zsb.P7));
        hashSet.add(Integer.valueOf(zsb.O7));
        hashSet.add(Integer.valueOf(zsb.J7));
        hashSet.add(Integer.valueOf(zsb.d7));
        hashSet.add(Integer.valueOf(zsb.i6));
        hashSet.add(Integer.valueOf(zsb.yj));
        hashSet.add(Integer.valueOf(zsb.wj));
        hashSet.add(Integer.valueOf(zsb.xj));
    }

    public final vf6 b0(TLRPC.Message message) {
        vf6 vf6Var;
        TLRPC.GeoPoint geoPoint = message.media.geo;
        double d = geoPoint.lat;
        double d2 = geoPoint._long;
        long B1 = z77.B1(message.from_id);
        fl6 fl6Var = this.p0;
        vf6 vf6Var2 = (vf6) fl6Var.f(B1);
        if (vf6Var2 == null) {
            ?? obj = new Object();
            obj.b = message;
            if (message.from_id instanceof TLRPC.TL_peerUser) {
                obj.c = getMessagesController().X1(Long.valueOf(obj.b.from_id.user_id));
                obj.a = obj.b.from_id.user_id;
            } else {
                long B0 = z77.B0(message);
                if (bh3.D(B0)) {
                    obj.c = getMessagesController().X1(Long.valueOf(B0));
                } else {
                    obj.d = getMessagesController().M0(Long.valueOf(-B0));
                }
                obj.a = B0;
            }
            G0(obj);
            try {
                li4 li4Var = (li4) ((n9f) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                jo6 jo6Var = (jo6) li4Var.b;
                ((jo6) li4Var.b).a = new LatLng(d, d2);
                Bitmap h0 = h0(obj);
                vf6Var = obj;
                if (h0 != null) {
                    jo6Var.d = tyd.a(h0);
                    jo6Var.e = 0.5f;
                    jo6Var.f = 0.8010882f;
                    obj.e = this.F.a(li4Var);
                    if (!lgc.D(obj.c)) {
                        li4 li4Var2 = (li4) ((n9f) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                        ((jo6) li4Var2.b).a = new LatLng(d, d2);
                        jo6 jo6Var2 = (jo6) li4Var2.b;
                        jo6Var2.r = true;
                        jo6Var2.e = 0.5f;
                        jo6Var2.f = 0.5f;
                        l35 a = this.F.a(li4Var2);
                        obj.f = a;
                        int i = message.media.heading;
                        if (i != 0) {
                            a.c(i);
                            obj.f.a.a(tyd.b(2131231657));
                            obj.g = true;
                        } else {
                            a.c(0.0f);
                            obj.f.a.a(tyd.b(2131231656));
                            obj.g = false;
                        }
                    }
                    this.o0.add(obj);
                    fl6Var.k(obj.a, obj);
                    ng6 h = getLocationController().h(this.m0);
                    int i2 = (obj.a > getUserConfig().e() ? 1 : (obj.a == getUserConfig().e() ? 0 : -1));
                    vf6Var = obj;
                    vf6Var = obj;
                    if (i2 == 0 && h != null) {
                        int i3 = obj.b.id;
                        vf6Var = obj;
                        if (i3 == h.b) {
                            Location location = this.z0;
                            vf6Var = obj;
                            if (location != null) {
                                double latitude = location.getLatitude();
                                double longitude = this.z0.getLongitude();
                                io6 io6Var = obj.e.a;
                                LatLng latLng = new LatLng(latitude, longitude);
                                io6Var.getClass();
                                try {
                                    vrf vrfVar = (vrf) io6Var.a;
                                    Parcel R = vrfVar.R();
                                    yqd.b(R, latLng);
                                    vrfVar.V(R, 3);
                                    vf6Var = obj;
                                } catch (RemoteException e) {
                                    throw new RuntimeException(e);
                                }
                            }
                        }
                    }
                }
            } catch (Exception e2) {
                zd4.g(e2, true);
                vf6Var = obj;
            }
        } else {
            vf6Var2.b = message;
            io6 io6Var2 = vf6Var2.e.a;
            LatLng latLng2 = new LatLng(d, d2);
            io6Var2.getClass();
            try {
                vrf vrfVar2 = (vrf) io6Var2.a;
                Parcel R2 = vrfVar2.R();
                yqd.b(R2, latLng2);
                vrfVar2.V(R2, 3);
                int i4 = (this.q0 > vf6Var2.a ? 1 : (this.q0 == vf6Var2.a ? 0 : -1));
                vf6Var = vf6Var2;
                if (i4 == 0) {
                    this.F.b(((n9f) org.telegram.messenger.a.j()).newCameraUpdateLatLng(vf6Var2.e.a()));
                    vf6Var = vf6Var2;
                }
            } catch (RemoteException e3) {
                p5d.k(e3);
                return null;
            }
        }
        q19 q19Var = this.O;
        if (q19Var != null) {
            q19Var.c(true);
        }
        Q0();
        return vf6Var;
    }

    public final void c0() {
        if (this.fragmentView != null && this.R != null) {
            kt5 kt5Var = this.mSystemInsets;
            int i = kt5Var.b;
            int i2 = kt5Var.d;
            FrameLayout frameLayout = this.X;
            if (frameLayout != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
                int h = pg0.h(i) - gl.M(6.0f);
                if (layoutParams.topMargin != h) {
                    layoutParams.topMargin = h;
                    this.X.requestLayout();
                }
            }
            this.R.setClipToPadding(false);
            this.R.setPadding(0, 0, 0, i2);
            qb9 qb9Var = this.S;
            if (qb9Var != null) {
                qb9Var.setClipToPadding(false);
                pg0.i(this.S, i, i2, a.getCurrentActionBarHeight(), 0);
            }
            if (this.fragmentView.getMeasuredHeight() > 0) {
                m0(false);
            }
        }
    }

    @Override
    public final android.view.View createView(android.content.Context r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ag6.createView(android.content.Context):android.view.View");
    }

    public final void d0(Canvas canvas, RectF rectF) {
        Canvas canvas2;
        rt rtVar;
        int i = zsb.h5;
        int themedColor = getThemedColor(i);
        Paint paint = this.g0;
        paint.setColor(themedColor);
        canvas.drawRect(rectF, paint);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        qb9 qb9Var = this.S;
        if (qb9Var != null && qb9Var.getVisibility() == 0) {
            qb9 qb9Var2 = this.S;
            fl0.a(qb9Var2, canvas, rectF, qb9Var2, viewGroup);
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
            xm5 xm5Var = this.H;
            if (xm5Var != null) {
                rtVar = (rt) ((dn2) xm5Var).b;
            } else {
                rtVar = null;
            }
            if (rtVar != null && rtVar.getParent() == this.P && rtVar.getVisibility() == 0 && rtVar.getAlpha() > 0.0f) {
                TextureView textureView = this.d0;
                RectF rectF2 = this.f0;
                if (textureView != null && textureView.isAttachedToWindow() && xnc.c(this.d0, this.P, rectF2)) {
                    if (rtVar.getAlpha() < 1.0f) {
                        canvas.saveLayerAlpha(rectF2, (int) (rtVar.getAlpha() * 255.0f));
                    } else {
                        canvas.save();
                    }
                    canvas.translate(rectF2.left, rectF2.top);
                    this.d0.draw(canvas);
                    canvas.restore();
                } else if (this.e0 != null) {
                    rectF2.set(rtVar.getX(), rtVar.getY(), rtVar.getX() + rtVar.getWidth(), rtVar.getY() + rtVar.getHeight());
                    this.e0.a(canvas, rectF2, rtVar.getAlpha());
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
            int M = gl.M(22.0f) + a.getCurrentActionBarHeight() + this.mSystemInsets.b;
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
            eu euVar = this.R;
            fl0.a(euVar, canvas2, rectF, euVar, viewGroup);
            canvas2.restore();
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        qf6 qf6Var;
        long B0;
        qf6 qf6Var2;
        if (i == kr7.s) {
            removeSelfFromStack(true);
            return;
        }
        if (i == kr7.y4) {
            this.k0 = false;
            qf6 qf6Var3 = this.Q;
            if (qf6Var3 != null) {
                qf6Var3.O(false, false);
            }
            K0();
        } else if (i == kr7.z4) {
            this.k0 = true;
            qf6 qf6Var4 = this.Q;
            if (qf6Var4 != null) {
                qf6Var4.O(true, false);
            }
        } else if (i == kr7.G4) {
            qf6 qf6Var5 = this.Q;
            if (qf6Var5 != null) {
                qf6Var5.f();
            }
            Q0();
        } else if (i == 1) {
            if (!((Boolean) objArr[2]).booleanValue() && ((Long) objArr[0]).longValue() == this.m0 && this.J0 != null) {
                ArrayList arrayList = (ArrayList) objArr[1];
                boolean z = false;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    z77 z77Var = (z77) arrayList.get(i3);
                    boolean C3 = z77Var.C3();
                    TLRPC.Message message = z77Var.k;
                    if (C3) {
                        b0(message);
                        z = true;
                    } else if ((message.action instanceof TLRPC.TL_messageActionGeoProximityReached) && bh3.D(z77.B0(message))) {
                        this.c.setImageResource(2131232218);
                        jl4 jl4Var = this.L;
                        if (jl4Var != null) {
                            jl4Var.z();
                            this.L = null;
                        }
                    }
                }
                if (z && (qf6Var2 = this.Q) != null) {
                    qf6Var2.N(this.o0);
                }
            }
        } else if (i == kr7.m0) {
            long longValue = ((Long) objArr[0]).longValue();
            if (longValue == this.m0 && this.J0 != null) {
                ArrayList arrayList2 = (ArrayList) objArr[1];
                boolean z2 = false;
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    z77 z77Var2 = (z77) arrayList2.get(i4);
                    if (z77Var2.C3()) {
                        TLRPC.Message message2 = z77Var2.k;
                        TLRPC.Peer peer = message2.from_id;
                        if (peer != null) {
                            B0 = z77.B1(peer);
                        } else {
                            B0 = z77.B0(message2);
                        }
                        vf6 vf6Var = (vf6) this.p0.f(B0);
                        if (vf6Var != null) {
                            ng6 h = getLocationController().h(longValue);
                            if (h == null || h.b != z77Var2.e1()) {
                                TLRPC.Message message3 = z77Var2.k;
                                vf6Var.b = message3;
                                TLRPC.GeoPoint geoPoint = message3.media.geo;
                                an5 an5Var = new an5(geoPoint.lat, geoPoint._long);
                                vf6Var.e.b(an5Var);
                                if (this.q0 == vf6Var.a) {
                                    this.F.b(((n9f) org.telegram.messenger.a.j()).newCameraUpdateLatLng(vf6Var.e.a()));
                                }
                                l35 l35Var = vf6Var.f;
                                if (l35Var != null) {
                                    l35Var.a();
                                    vf6Var.f.b(an5Var);
                                    int i5 = z77Var2.k.media.heading;
                                    if (i5 != 0) {
                                        vf6Var.f.c(i5);
                                        if (!vf6Var.g) {
                                            vf6Var.f.a.a(tyd.b(2131231657));
                                            vf6Var.g = true;
                                        }
                                    } else if (vf6Var.g) {
                                        vf6Var.f.c(0.0f);
                                        vf6Var.f.a.a(tyd.b(2131231656));
                                        vf6Var.g = false;
                                    }
                                }
                            }
                            z2 = true;
                        }
                    }
                }
                if (z2 && (qf6Var = this.Q) != null) {
                    qf6Var.f();
                    q19 q19Var = this.O;
                    if (q19Var != null) {
                        q19Var.c(true);
                    }
                }
                if (z2) {
                    Q0();
                }
            }
        }
    }

    public final void e0() {
        int i;
        ul0 ul0Var = this.Z;
        if (ul0Var != null) {
            ul0Var.updateColors();
        }
        eu euVar = this.R;
        if (euVar != null) {
            euVar.invalidate();
        }
        if (this.F != null) {
            if (gl.B(getThemedColor(zsb.d6)) < 0.721f) {
                i = 2131624086;
            } else {
                i = 0;
            }
            boolean z = this.i0;
            if (i != 0) {
                if (!z) {
                    this.i0 = true;
                    this.F.i(((n9f) org.telegram.messenger.a.j()).loadRawResourceStyle(org.telegram.messenger.a.b, i));
                    jl4 jl4Var = this.L;
                    if (jl4Var != null) {
                        jl4Var.E(-1);
                        this.L.B(553648127);
                    }
                }
            } else if (z) {
                this.i0 = false;
                this.F.i(null);
                jl4 jl4Var2 = this.L;
                if (jl4Var2 != null) {
                    jl4Var2.E(-16777216);
                    this.L.B(536870912);
                }
            }
            C0();
        }
    }

    public final boolean f0() {
        if (i0()) {
            return false;
        }
        if (getParentActivity().getPackageManager().hasSystemFeature("android.hardware.location.gps")) {
            try {
                if (!((LocationManager) org.telegram.messenger.a.b.getSystemService("location")).isProviderEnabled("gps")) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    int i = zsb.L5;
                    alertDialog$Builder.l(2131624122, 72, getThemedColor(i), null);
                    alertDialog$Builder.m(i, getResourceProvider());
                    alertDialog$Builder.a.U = ue6.M0(2131749293, null);
                    alertDialog$Builder.j(ue6.M0(2131751763, null), new if6(this, (byte) 5));
                    alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                    showDialog(alertDialog$Builder.a);
                    return false;
                }
            } catch (Exception e) {
                zd4.g(e, true);
                return true;
            }
        }
        return true;
    }

    @Override
    public final boolean finishFragment(boolean z) {
        if (z0()) {
            return false;
        }
        return super.finishFragment(z);
    }

    public final void g0(int i) {
        n6f k9dVar;
        if (this.F == null) {
            return;
        }
        List<en5> asList = Arrays.asList(new en5[]{new Object(), new Object()});
        tm5 onCreateCircleOptions = ((n9f) org.telegram.messenger.a.j()).onCreateCircleOptions();
        double latitude = this.z0.getLatitude();
        double longitude = this.z0.getLongitude();
        bj2 bj2Var = (bj2) ((eo3) onCreateCircleOptions).b;
        LatLng latLng = new LatLng(latitude, longitude);
        bj2Var.getClass();
        bj2Var.a = latLng;
        double d = i;
        bj2 bj2Var2 = (bj2) ((eo3) onCreateCircleOptions).b;
        bj2Var2.b = d;
        if (r0()) {
            bj2Var2.d = -1771658281;
            bj2Var2.e = 476488663;
        } else {
            bj2Var2.d = -1774024971;
            bj2Var2.e = 474121973;
        }
        ArrayList arrayList = new ArrayList();
        for (en5 en5Var : asList) {
            if (en5Var instanceof dn5) {
                arrayList.add(new e73(20.0f, (byte) 1));
            } else if (en5Var instanceof cn5) {
                arrayList.add(new e73(20.0f, (byte) 0));
            }
        }
        bj2Var2.r = arrayList;
        bj2Var2.c = 2.0f;
        m35 m35Var = this.F;
        zo4 zo4Var = m35Var.a;
        zo4Var.getClass();
        try {
            hge hgeVar = (hge) zo4Var.b;
            Parcel R = hgeVar.R();
            yqd.b(R, bj2Var2);
            Parcel Q = hgeVar.Q(R, 35);
            IBinder readStrongBinder = Q.readStrongBinder();
            int i2 = e2f.b;
            if (readStrongBinder == null) {
                k9dVar = 0;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.ICircleDelegate");
                if (queryLocalInterface instanceof n6f) {
                    k9dVar = (n6f) queryLocalInterface;
                } else {
                    k9dVar = new k9d(readStrongBinder, "com.google.android.gms.maps.model.internal.ICircleDelegate", (byte) 6);
                }
            }
            Q.recycle();
            zi2 zi2Var = new zi2(k9dVar);
            jl4 jl4Var = new jl4(m35Var, zi2Var, false, (byte) 4);
            m35Var.c.put(zi2Var, jl4Var);
            this.L = jl4Var;
        } catch (RemoteException e) {
            p5d.k(e);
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
            arrayList.add(new ztb(undoViewArr[i], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.wj));
            i++;
        }
        arrayList.add(new ztb(this.R, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.h5));
        oqa oqaVar = this.r;
        if (oqaVar != null) {
            editTextBoldCursor = oqaVar.getSearchField();
        } else {
            editTextBoldCursor = null;
        }
        arrayList.add(new ztb(editTextBoldCursor, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.j5));
        arrayList.add(new ztb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.jj));
        arrayList.add(new ztb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.kj));
        arrayList.add(new ztb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.pj));
        arrayList.add(new ztb(this.R, 393216, new Class[]{t9a.class}, new String[]{"imageView"}, (Drawable[]) null, (ytb) null, zsb.ej));
        arrayList.add(new ztb(this.R, 393216, new Class[]{t9a.class}, new String[]{"imageView"}, (Drawable[]) null, (ytb) null, zsb.hj));
        arrayList.add(new ztb(this.R, 393248, new Class[]{t9a.class}, new String[]{"imageView"}, (Drawable[]) null, (ytb) null, zsb.dj));
        arrayList.add(new ztb(this.R, 393248, new Class[]{t9a.class}, new String[]{"imageView"}, (Drawable[]) null, (ytb) null, zsb.gj));
        arrayList.add(new ztb(this.R, 196608, new Class[]{pg6.class}, new String[]{"frameLayout"}, (Drawable[]) null, (ytb) null, zsb.Hi));
        return arrayList;
    }

    public final Bitmap h0(vf6 vf6Var) {
        Bitmap bitmap;
        Bitmap bitmap2 = null;
        try {
            Bitmap createBitmap = Bitmap.createBitmap(gl.M(62.0f), gl.M(85.0f), Bitmap.Config.ARGB_8888);
            try {
                createBitmap.eraseColor(0);
                Canvas canvas = new Canvas(createBitmap);
                Drawable drawable = org.telegram.messenger.a.b.getResources().getDrawable(2131231658);
                drawable.setBounds(0, 0, gl.M(62.0f), gl.M(85.0f));
                drawable.draw(canvas);
                Paint paint = new Paint(1);
                RectF rectF = new RectF();
                canvas.save();
                canvas.save();
                bc0 bc0Var = new bc0((vsb) null);
                TLRPC.User user = vf6Var.c;
                if (user != null) {
                    bc0Var.q(user);
                } else {
                    TLRPC.Chat chat = vf6Var.d;
                    if (chat != null) {
                        bc0Var.p(chat);
                    }
                }
                canvas.translate(gl.M(6.0f), gl.M(6.0f));
                bc0Var.setBounds(0, 0, gl.M(50.0f), gl.M(50.0f));
                bc0Var.draw(canvas);
                canvas.restore();
                ImageReceiver imageReceiver = vf6Var.h;
                if (imageReceiver != null && imageReceiver.C()) {
                    bitmap = vf6Var.h.n();
                } else {
                    bitmap = null;
                }
                if (bitmap != null && !bitmap.isRecycled()) {
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                    Matrix matrix = new Matrix();
                    float M = gl.M(50.0f) / bitmap.getWidth();
                    matrix.postScale(M, M);
                    matrix.postTranslate(gl.M(6.0f), gl.M(6.0f));
                    paint.setShader(bitmapShader);
                    bitmapShader.setLocalMatrix(matrix);
                    rectF.set(gl.M(6.0f), gl.M(6.0f), gl.M(56.0f), gl.M(56.0f));
                    canvas.drawRoundRect(rectF, gl.M(25.0f), gl.M(25.0f), paint);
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
                zd4.g(th, true);
                return bitmap2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public boolean i0() {
        return this instanceof vu1;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (yn2.h(getThemedColor(zsb.d6)) > 0.699999988079071d) {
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

    public final void j0(ArrayList arrayList) {
        vm5 vm5Var;
        if (this.n0) {
            vm5Var = ((n9f) org.telegram.messenger.a.j()).onCreateLatLngBoundsBuilder();
        } else {
            vm5Var = null;
        }
        int currentTime = getConnectionsManager().getCurrentTime();
        for (int i = 0; i < arrayList.size(); i++) {
            TLRPC.Message message = (TLRPC.Message) arrayList.get(i);
            int i2 = message.date;
            TLRPC.MessageMedia messageMedia = message.media;
            int i3 = messageMedia.period;
            if (i2 + i3 > currentTime || i3 == Integer.MAX_VALUE) {
                if (vm5Var != null) {
                    TLRPC.GeoPoint geoPoint = messageMedia.geo;
                    ((sq3) vm5Var).L(new an5(geoPoint.lat, geoPoint._long));
                }
                b0(message);
                if (this.c.getVisibility() != 8 && z77.B1(message.from_id) != getUserConfig().e()) {
                    this.c.setVisibility(0);
                    this.E = true;
                    this.c.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(180L).setListener(new fd5(this, (byte) 14)).start();
                }
            }
        }
        if (vm5Var != null) {
            if (this.n0) {
                this.R.A0(0, gl.M(99.0f), null);
            }
            this.n0 = false;
            this.Q.N(this.o0);
            if (this.J0.C3()) {
                try {
                    sq3 sq3Var = (sq3) vm5Var;
                    an5 a = sq3Var.J().a();
                    an5 y0 = y0(a, 100.0d, 100.0d);
                    sq3Var.L(y0(a, -100.0d, -100.0d));
                    sq3Var.L(y0);
                    k35 J = sq3Var.J();
                    if (arrayList.size() > 1) {
                        try {
                            sm5 newCameraUpdateLatLngBounds = ((n9f) org.telegram.messenger.a.j()).newCameraUpdateLatLngBounds(J, gl.M(113.0f));
                            this.G = newCameraUpdateLatLngBounds;
                            this.F.h(newCameraUpdateLatLngBounds);
                            this.G = null;
                        } catch (Exception e) {
                            zd4.g(e, true);
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    public final boolean l0() {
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
                vf6 vf6Var = (vf6) arrayList2.get(i3);
                l35 l35Var = vf6Var.e;
                if (l35Var != null && (message = vf6Var.b) != null && (messageMedia = message.media) != null && ((i2 = messageMedia.period) == Integer.MAX_VALUE || message.date + i2 > i)) {
                    arrayList.add(l35Var.a());
                }
            }
            if (this.p0.f(getUserConfig().e()) != null) {
                z = true;
            } else {
                z = false;
            }
            Location location = this.z0;
            if (location != null && !z) {
                arrayList.add(new an5(location.getLatitude(), this.z0.getLongitude()));
            }
            if (arrayList.size() >= 2) {
                try {
                    vm5 onCreateLatLngBoundsBuilder = ((n9f) org.telegram.messenger.a.j()).onCreateLatLngBoundsBuilder();
                    int size2 = arrayList.size();
                    double d = -1.7976931348623157E308d;
                    int i4 = 0;
                    double d2 = Double.MAX_VALUE;
                    double d3 = Double.MAX_VALUE;
                    double d4 = -1.7976931348623157E308d;
                    while (i4 < size2) {
                        an5 an5Var = (an5) arrayList.get(i4);
                        z2 = z4;
                        try {
                            ((sq3) onCreateLatLngBoundsBuilder).L(an5Var);
                            int i5 = size2;
                            z3 = true;
                            try {
                                double d5 = an5Var.a;
                                if (d5 < d2) {
                                    d2 = d5;
                                }
                                if (d5 > d) {
                                    d = d5;
                                }
                                double d6 = an5Var.b;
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
                                zd4.g(e, z3);
                                return z2;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            z3 = true;
                            zd4.g(e, z3);
                            return z2;
                        }
                    }
                    z2 = z4;
                    z3 = true;
                    double d7 = (d2 + d) / 2.0d;
                    double d8 = (d3 + d4) / 2.0d;
                    double radians = Math.toRadians(d4 - d3) * 6366198.0d * Math.cos(Math.toRadians(d7));
                    if (Math.toRadians(d - d2) * 6366198.0d < 30.0d || radians < 30.0d) {
                        sq3 sq3Var = (sq3) onCreateLatLngBoundsBuilder;
                        sq3Var.L(new an5(1.3499999414033853E-4d + d7, d8 + Math.toDegrees(15.0d / (Math.cos(Math.toRadians(d7)) * 6366198.0d))));
                        sq3Var.L(new an5(d7 - 1.3499999414033853E-4d, d8 + Math.toDegrees((-15.0d) / (Math.cos(Math.toRadians(d7)) * 6366198.0d))));
                    }
                    this.F.c(((n9f) org.telegram.messenger.a.j()).newCameraUpdateLatLngBounds(((sq3) onCreateLatLngBoundsBuilder).J(), gl.M(60.0f)));
                    return true;
                } catch (Exception e3) {
                    e = e3;
                    z2 = z4;
                }
            }
        }
        return false;
    }

    public final void m0(boolean z) {
        int i;
        if (this.R != null) {
            int i2 = this.mSystemInsets.d;
            int measuredHeight = this.fragmentView.getMeasuredHeight();
            if (measuredHeight != 0) {
                byte b = this.N0;
                if (b == 6) {
                    this.O0 = rw6.y(66.0f, measuredHeight, i2);
                } else if (b == 2) {
                    this.O0 = rw6.y(73.0f, measuredHeight, i2);
                } else {
                    this.O0 = rw6.y(66.0f, measuredHeight, i2);
                }
                tf6 tf6Var = this.R0;
                if (tf6Var != null && tf6Var.W(8) > 0) {
                    this.O0 -= gl.M(200.0f);
                }
                this.c0 = gl.M(100.0f) + (measuredHeight - this.O0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.P.getLayoutParams();
                layoutParams.height = gl.M(29.0f) + this.O0;
                this.P.setLayoutParams(layoutParams);
                this.Q.P(this.O0);
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ((rt) ((dn2) this.H).b).getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = o0();
                    m35 m35Var = this.F;
                    if (m35Var != null) {
                        m35Var.n(gl.M(70.0f), 0, gl.M(70.0f), n0());
                    }
                    ((rt) ((dn2) this.H).b).setLayoutParams(layoutParams2);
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
                    this.V.g1(0, -gl.M(i));
                    M0(false);
                    this.R.post(new vw1(this, i, (byte) 3));
                    return;
                }
                M0(false);
            }
        }
    }

    public final int n0() {
        return gl.M(10.0f) + this.h0 + this.c0;
    }

    public final int o0() {
        return gl.M(10.0f) + this.O0 + this.c0;
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        q19 q19Var = this.O;
        if (q19Var != null) {
            if (z) {
                q19Var.a();
                return false;
            }
        } else {
            xm5 xm5Var = this.H;
            if (xm5Var != null && ((GLSurfaceView) ((dn2) xm5Var).f) != null && !this.J) {
                if (z) {
                    z0();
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
        getNotificationCenter().b(this, kr7.s);
        kr7.e().b(this, kr7.y4);
        kr7.e().b(this, kr7.z4);
        kr7.e().b(this, kr7.G4);
        z77 z77Var = this.J0;
        if (z77Var != null && z77Var.C3()) {
            getNotificationCenter().b(this, 1);
            getNotificationCenter().b(this, kr7.m0);
        }
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        pn6 pn6Var = this.e0;
        if (pn6Var != null) {
            pn6Var.i = true;
            pn6Var.g = false;
            pn6Var.f();
            pn6Var.d = null;
            pn6Var.e = null;
            pn6Var.f = null;
        }
        kr7.e().n(this, kr7.y4);
        kr7.e().n(this, kr7.z4);
        kr7.e().n(this, kr7.G4);
        getNotificationCenter().n(this, kr7.s);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, kr7.m0);
        L0();
        if (this.G0 != null) {
            try {
                ((un3) org.telegram.messenger.a.i()).removeLocationUpdates(this.G0);
            } catch (Exception e) {
                zd4.g(e, true);
            }
        }
        this.C0 = null;
        this.D0 = null;
        try {
            xm5 xm5Var = this.H;
            if (xm5Var != null) {
                ((dn2) xm5Var).z();
            }
        } catch (Exception e2) {
            zd4.g(e2, true);
        }
        UndoView undoView = this.x[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        qf6 qf6Var = this.Q;
        if (qf6Var != null) {
            qf6Var.F();
        }
        m52 m52Var = this.T;
        if (m52Var != null) {
            m52Var.F();
        }
        jf6 jf6Var = this.Q0;
        if (jf6Var != null) {
            gl.r(jf6Var);
            this.Q0 = null;
        }
        ArrayList arrayList = this.o0;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            vf6 vf6Var = (vf6) arrayList.get(i);
            ImageReceiver imageReceiver = vf6Var.h;
            if (imageReceiver != null) {
                imageReceiver.K();
                vf6Var.h = null;
            }
        }
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        c0();
    }

    @Override
    public final void onLowMemory() {
        ds9 ds9Var;
        super.onLowMemory();
        xm5 xm5Var = this.H;
        if (xm5Var != null && this.x0 && (ds9Var = (ds9) ((q2c) ((rt) ((dn2) xm5Var).b).b).b) != null) {
            try {
                p6f p6fVar = (p6f) ds9Var.c;
                p6fVar.V(p6fVar.R(), 6);
            } catch (RemoteException e) {
                p5d.k(e);
            }
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        xm5 xm5Var = this.H;
        if (xm5Var != null && this.x0) {
            try {
                ((dn2) xm5Var).A();
            } catch (Exception e) {
                zd4.g(e, true);
            }
        }
        UndoView undoView = this.x[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        this.y0 = false;
        L0();
        if (this.G0 != null) {
            try {
                ((un3) org.telegram.messenger.a.i()).removeLocationUpdates(this.G0);
            } catch (Exception e2) {
                zd4.g(e2, true);
            }
        }
        O0();
    }

    @Override
    public final void onResume() {
        Activity parentActivity;
        super.onResume();
        gl.W2(getParentActivity(), this.classGuid);
        gl.z2(getParentActivity(), this.classGuid);
        xm5 xm5Var = this.H;
        if (xm5Var != null && this.x0) {
            try {
                ((dn2) xm5Var).B();
            } catch (Throwable th) {
                zd4.g(th, true);
            }
        }
        this.y0 = true;
        J0();
        K0();
        C0();
        m0(true);
        if (i0()) {
            this.t0 = false;
        } else if (this.t0 && (parentActivity = getParentActivity()) != null) {
            this.t0 = false;
            if (parentActivity.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                parentActivity.requestPermissions(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, 2);
            }
        }
        jf6 jf6Var = this.Q0;
        if (jf6Var != null) {
            gl.r(jf6Var);
            gl.e3(this.Q0, 5000L);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            e0();
        } catch (Exception e) {
            zd4.g(e, true);
        }
        try {
            oqa oqaVar = this.r;
            if (oqaVar != null && oqaVar.getSearchField() != null) {
                this.r.getSearchField().setCursorColor(getThemedColor(zsb.j5));
            }
        } catch (Exception e2) {
            zd4.g(e2, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && !z2) {
            try {
                if (((rt) ((dn2) this.H).b).getParent() instanceof ViewGroup) {
                    ((ViewGroup) ((rt) ((dn2) this.H).b).getParent()).removeView((rt) ((dn2) this.H).b);
                }
            } catch (Exception unused) {
            }
            b6 b6Var = this.P;
            if (b6Var != null) {
                b6Var.addView((rt) ((dn2) this.H).b, 0, rxe.e(-1, o0(), 51));
                M0(false);
                x0();
                C0();
                return;
            }
            View view = this.fragmentView;
            if (view != null) {
                ((FrameLayout) view).addView((rt) ((dn2) this.H).b, 0, rxe.e(-1, -1, 51));
            }
        }
    }

    public final boolean p0() {
        ArrayList arrayList = (ArrayList) getLocationController().c.f(z77.B0(this.J0.k));
        if (arrayList != null && arrayList.isEmpty()) {
            j0(arrayList);
        } else {
            arrayList = null;
        }
        if (bh3.y(this.m0)) {
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-this.m0));
            if (ae2.T(M0) && !M0.megagroup) {
                return false;
            }
        }
        TLRPC.TL_messages_getRecentLocations tL_messages_getRecentLocations = new TLRPC.TL_messages_getRecentLocations();
        long B0 = z77.B0(this.J0.k);
        tL_messages_getRecentLocations.peer = getMessagesController().j1(B0);
        tL_messages_getRecentLocations.limit = 100;
        getConnectionsManager().sendRequest(tL_messages_getRecentLocations, new cw2(this, B0, (byte) 1));
        if (arrayList != null) {
            return true;
        }
        return false;
    }

    public final UndoView q0() {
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

    public final boolean r0() {
        if ((getResourceProvider() == null && zsb.I.o()) || gl.B(getThemedColor(zsb.d6)) < 0.721f) {
            return true;
        }
        return false;
    }

    public final void s0(int i) {
        float e;
        float f;
        TLRPC.TL_messageMediaVenue H = this.T.H(i);
        if (H != null && H.icon != null && this.F != null) {
            this.K0 = true;
            this.simpleActionBar.x(true);
            boolean equals = "pin".equals(H.icon);
            m35 m35Var = this.F;
            if (equals) {
                e = m35Var.e();
                f = 4.0f;
            } else {
                e = m35Var.e();
                f = 9.0f;
            }
            float f2 = e - f;
            m35 m35Var2 = this.F;
            IMapsProvider j = org.telegram.messenger.a.j();
            TLRPC.GeoPoint geoPoint = H.geo;
            m35Var2.b(((n9f) j).newCameraUpdateLatLngZoom(new an5(geoPoint.lat, geoPoint._long), f2));
            Location location = this.A0;
            if (location != null) {
                location.setLatitude(H.geo.lat);
                this.A0.setLongitude(H.geo._long);
            }
            this.Q.L(this.A0);
        }
    }

    public final void t0() {
        jf6 jf6Var;
        getLocationController().j(this.m0);
        if (!this.isPaused && (jf6Var = this.Q0) != null) {
            gl.e3(jf6Var, 5000L);
        }
    }

    public final void u0() {
        this.glassEngine.g();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(int i, TLRPC.User user, boolean z) {
        int i2;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        if (z) {
            ng6 h = getLocationController().h(this.m0);
            if (h != null) {
                TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
                tL_messages_editMessage.peer = getMessagesController().j1(h.a);
                tL_messages_editMessage.id = h.b;
                tL_messages_editMessage.flags |= 16384;
                TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
                tL_messages_editMessage.media = tL_inputMediaGeoLive;
                tL_inputMediaGeoLive.stopped = false;
                tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPoint();
                Location location = og6.f(this.currentAccount).s;
                tL_messages_editMessage.media.geo_point.lat = gl.c0(location.getLatitude());
                tL_messages_editMessage.media.geo_point._long = gl.c0(location.getLongitude());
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
                inputMedia.heading = og6.e(location);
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
                z77 z77Var = h.h;
                if (z77Var != null && (message = z77Var.k) != null && (messageMedia = message.media) != null) {
                    messageMedia.period = i2;
                    getMessagesStorage().s1(h.h.k, null, null, true);
                }
                getConnectionsManager().sendRequest(tL_messages_editMessage, null);
                kr7.e().k(kr7.G4, new Object[0]);
                return;
            }
            return;
        }
        H0(i, 0, user);
    }

    public final void w0() {
        this.glassEngine.g();
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
    }

    public final void x0() {
        SharedPreferences e1;
        int i;
        ImageView imageView = this.c;
        if (imageView != null && imageView.getVisibility() == 0 && !this.E && (i = (e1 = fg7.e1()).getInt("proximityhint", 0)) < 3) {
            e1.edit().putInt("proximityhint", i + 1).commit();
            if (bh3.D(this.m0)) {
                this.s.u(ue6.a0("ProximityTooltioUser", null, 2131746331, lgc.k(getMessagesController().X1(Long.valueOf(this.m0)), true)));
            } else {
                this.s.u(ue6.M0(2131746332, null));
            }
            this.s.w();
        }
    }

    public final boolean z0() {
        GLSurfaceView gLSurfaceView;
        xm5 xm5Var = this.H;
        if (xm5Var != null && (gLSurfaceView = (GLSurfaceView) ((dn2) xm5Var).f) != null && !this.J) {
            gLSurfaceView.queueEvent(new c96(this, gLSurfaceView, (byte) 9));
            return true;
        }
        return false;
    }
}
