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
public class bg6 extends e implements jr7 {
    public Location A0;
    public int B0;
    public tq2 C0;
    public m35 D0;
    public boolean E;
    public boolean E0;
    public n35 F;
    public rm5 F0;
    public tm5 G;
    public jf6 G0;
    public ym5 H;
    public TLRPC.TL_channelLocation H0;
    public tm5 I;
    public TLRPC.TL_channelLocation I0;
    public boolean J;
    public a87 J0;
    public float K;
    public boolean K0;
    public jl4 L;
    public boolean L0;
    public double M;
    public xf6 M0;
    public boolean N;
    public final byte N0;
    public t19 O;
    public int O0;
    public b6 P;
    public vf6 P0;
    public rf6 Q;
    public kf6 Q0;
    public eu R;
    public uf6 R0;
    public tb9 S;
    public n85 S0;
    public m52 T;
    public TL_stories.MediaArea T0;
    public View U;
    public boolean U0;
    public b86 V;
    public boolean V0;
    public rqa W;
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
    public rqa d;
    public TextureView d0;
    public LinearLayout e;
    public qn6 e0;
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
    public final gl6 p0;
    public long q0;
    public rqa r;
    public boolean r0;
    public lj5 s;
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

    public bg6(int i) {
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
        this.p0 = new gl6();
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

    public static bn5 y0(bn5 bn5Var, double d, double d2) {
        double d3 = bn5Var.a;
        return new bn5(d3 + Math.toDegrees(d / 6366198.0d), bn5Var.b + Math.toDegrees(d2 / (Math.cos(Math.toRadians(d3)) * 6366198.0d)));
    }

    public final void A0(wf6 wf6Var) {
        double d;
        double d2;
        TLRPC.Message message;
        if (wf6Var != null && (message = wf6Var.b) != null) {
            TLRPC.GeoPoint geoPoint = message.media.geo;
            d = geoPoint.lat;
            d2 = geoPoint._long;
        } else {
            a87 a87Var = this.J0;
            if (a87Var != null) {
                TLRPC.GeoPoint geoPoint2 = a87Var.k.media.geo;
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
                ae4.g(e, true);
                return;
            }
        }
        try {
            getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(Locale.US, "http://maps.google.com/maps?saddr=&daddr=%f,%f", Double.valueOf(d), Double.valueOf(d2)))));
        } catch (Exception e2) {
            ae4.g(e2, true);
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
            showDialog(ij.B(getParentActivity(), z, user, new pi7() {
                @Override
                public final void a(int i) {
                    boolean z2 = z;
                    bg6.this.v0(i, user, z2);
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
                qn6 qn6Var = this.e0;
                if (textureView2 == null) {
                    surfaceView2 = (SurfaceView) k0(rtVar, SurfaceView.class);
                } else {
                    surfaceView2 = null;
                }
                if (qn6Var.d != surfaceView2) {
                    qn6Var.d = surfaceView2;
                    qn6Var.c();
                }
                TextureView textureView3 = this.d0;
                if (textureView3 != null) {
                    TextureView.SurfaceTextureListener surfaceTextureListener = textureView3.getSurfaceTextureListener();
                    if (!(surfaceTextureListener instanceof yf6)) {
                        this.d0.setSurfaceTextureListener(new yf6(this, surfaceTextureListener));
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
            if (!(surfaceTextureListener2 instanceof yf6)) {
                this.d0.setSurfaceTextureListener(new yf6(this, surfaceTextureListener2));
            }
        }
    }

    public final void D0(Location location) {
        if (location == null) {
            return;
        }
        this.z0 = new Location(location);
        wf6 wf6Var = (wf6) this.p0.f(getUserConfig().e());
        og6 h = getLocationController().h(this.m0);
        if (wf6Var != null && h != null && wf6Var.b.id == h.b) {
            bn5 bn5Var = new bn5(location.getLatitude(), location.getLongitude());
            wf6Var.e.b(bn5Var);
            m35 m35Var = wf6Var.f;
            if (m35Var != null) {
                m35Var.b(bn5Var);
            }
            if (this.q0 == wf6Var.a) {
                this.F.b(((q9f) org.telegram.messenger.a.j()).newCameraUpdateLatLng(wf6Var.e.a()));
            }
        }
        if (this.J0 == null && this.H0 == null && this.F != null) {
            bn5 bn5Var2 = new bn5(location.getLatitude(), location.getLongitude());
            rf6 rf6Var = this.Q;
            if (rf6Var != null) {
                rf6Var.M(this.z0);
            }
            if (!this.K0) {
                this.A0 = new Location(location);
                if (this.L0) {
                    this.F.b(((q9f) org.telegram.messenger.a.j()).newCameraUpdateLatLng(bn5Var2));
                } else {
                    this.L0 = true;
                    this.F.h(((q9f) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(bn5Var2, this.F.e() - 4.0f));
                }
            }
        } else {
            this.Q.M(this.z0);
        }
        t19 t19Var = this.O;
        if (t19Var != null) {
            t19Var.c(true);
        }
        jl4 jl4Var = this.L;
        if (jl4Var != null) {
            double latitude = this.z0.getLatitude();
            double longitude = this.z0.getLongitude();
            zi2 zi2Var = (zi2) jl4Var.b;
            LatLng latLng = new LatLng(latitude, longitude);
            zi2Var.getClass();
            try {
                xwe xweVar = (xwe) zi2Var.a;
                Parcel R = xweVar.R();
                brd.b(R, latLng);
                xweVar.V(R, 3);
            } catch (RemoteException e) {
                s5d.k(e);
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
        c.q(hzd.l(getResourceProvider()));
        c.s(gl.M(23.0f));
        c.r(gl.M(6.0f));
        view.setBackground(c);
        f4f.a(view);
    }

    public final void F0(a87 a87Var) {
        this.J0 = a87Var;
        this.m0 = a87.B0(a87Var.k);
    }

    public final void G0(wf6 wf6Var) {
        if (wf6Var.h == null) {
            TLRPC.User user = wf6Var.c;
            TLRPC.Chat chat = wf6Var.d;
            if (user == null && chat == 0) {
                return;
            }
            bc0 bc0Var = new bc0((ysb) null);
            if (user != null) {
                bc0Var.q(user);
            } else {
                bc0Var.p(chat);
            }
            ImageReceiver imageReceiver = new ImageReceiver(null);
            imageReceiver.d = this.currentAccount;
            imageReceiver.h1 = new d54(this, wf6Var, (byte) 19);
            imageReceiver.I();
            if (user == null) {
                user = chat;
            }
            imageReceiver.U(user, bc0Var, null);
            wf6Var.h = imageReceiver;
        }
    }

    public final void H0(int i, int i2, TLRPC.User user) {
        TLRPC.TL_messageMediaGeoLive tL_messageMediaGeoLive = new TLRPC.TL_messageMediaGeoLive();
        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
        tL_messageMediaGeoLive.geo = tL_geoPoint;
        tL_geoPoint.lat = gl.c0(this.z0.getLatitude());
        tL_messageMediaGeoLive.geo._long = gl.c0(this.z0.getLongitude());
        tL_messageMediaGeoLive.heading = pg6.e(this.z0);
        int i3 = tL_messageMediaGeoLive.flags;
        tL_messageMediaGeoLive.period = i;
        tL_messageMediaGeoLive.proximity_notification_radius = i2;
        tL_messageMediaGeoLive.flags = i3 | 9;
        this.M0.b(tL_messageMediaGeoLive, this.N0, true, 0, 0L);
        if (i2 > 0) {
            this.O.M = true;
            this.c.setImageResource(2131232219);
            t19 t19Var = this.O;
            if (t19Var != null) {
                t19Var.a();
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
        scaleX.scaleY(f4).setInterpolator(q53.h).setDuration(420L).withEndAction(new agc((byte) 24, this, z)).start();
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
                        tq2Var = new tq2(new jf6(this, (byte) 3));
                        this.C0 = tq2Var;
                    } else {
                        return;
                    }
                } catch (Exception e) {
                    ae4.g(e, true);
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
                    ae4.g(e2, true);
                }
            }
        }
    }

    public final void K0() {
        if (this.y0 && !this.k0) {
            if (this.G0 == null) {
                rm5 onCreateLocationRequest = ((vn3) org.telegram.messenger.a.i()).onCreateLocationRequest();
                this.F0 = onCreateLocationRequest;
                ((j35) onCreateLocationRequest).c();
                ((j35) this.F0).b();
                ((j35) this.F0).a();
                this.G0 = new jf6(this, (byte) 2);
            }
            try {
                ((vn3) org.telegram.messenger.a.i()).requestLocationUpdates(this.F0, this.G0);
            } catch (Exception e) {
                ae4.g(e, true);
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
                ae4.g(e, true);
            }
        }
    }

    public final void M0(boolean z) {
        int i;
        int i2;
        FrameLayout.LayoutParams layoutParams;
        int i3;
        yc9 L = this.R.L(0);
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
            ym5 ym5Var = this.H;
            int i4 = 4;
            if (i2 <= 0) {
                if (((rt) ((dn2) ym5Var).b).getVisibility() == 0) {
                    ((rt) ((dn2) this.H).b).setVisibility(4);
                    this.P.setVisibility(4);
                }
            } else if (((rt) ((dn2) ym5Var).b).getVisibility() == 4) {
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
                float l = Utilities.l((sw6.y(53.0f, i2 - this.h0, gl.M(46.0f) + pg0.h(this.mSystemInsets.b)) - gl.M(7.0f)) / gl.M(48.0f));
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
                n35 n35Var = this.F;
                if (n35Var != null) {
                    n35Var.n(gl.M(70.0f), 0, gl.M(70.0f), n0());
                }
                ((rt) ((dn2) this.H).b).setLayoutParams(layoutParams);
            }
        }
    }

    public final void N0() {
        if (this.u0) {
            boolean z = this.w0;
            tb9 tb9Var = this.S;
            if (z) {
                tb9Var.setEmptyView(null);
                this.e.setVisibility(8);
                this.S.setVisibility(8);
                return;
            }
            tb9Var.setEmptyView(this.e);
            return;
        }
        this.e.setVisibility(8);
    }

    public final void O0() {
        ym5 ym5Var;
        boolean z;
        b6 b6Var;
        qn6 qn6Var = this.e0;
        if (qn6Var != null && (ym5Var = this.H) != null) {
            rt rtVar = (rt) ((dn2) ym5Var).b;
            if (this.d0 == null && this.y0 && !isFinishing() && (b6Var = this.P) != null && b6Var.getVisibility() == 0 && rtVar.getParent() != null && rtVar.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (qn6Var.g != z) {
                qn6Var.g = z;
                if (z) {
                    qn6Var.c();
                } else {
                    qn6Var.f();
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
                m35 m35Var = this.D0;
                int i2 = 2131231656;
                if (m35Var == null) {
                    mi4 mi4Var = (mi4) ((q9f) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                    ((ko6) mi4Var.b).a = new LatLng(this.z0.getLatitude(), this.z0.getLongitude());
                    ko6 ko6Var = (ko6) mi4Var.b;
                    ko6Var.r = true;
                    ko6Var.e = 0.5f;
                    ko6Var.f = 0.5f;
                    if (z2) {
                        i = 2131231657;
                    } else {
                        i = 2131231656;
                    }
                    ko6Var.d = wyd.b(i);
                    this.D0 = this.F.a(mi4Var);
                    this.E0 = z2;
                } else if (z) {
                    double latitude = location.getLatitude();
                    double longitude = this.z0.getLongitude();
                    jo6 jo6Var = m35Var.a;
                    LatLng latLng = new LatLng(latitude, longitude);
                    jo6Var.getClass();
                    try {
                        yrf yrfVar = (yrf) jo6Var.a;
                        Parcel R = yrfVar.R();
                        brd.b(R, latLng);
                        yrfVar.V(R, 3);
                    } catch (RemoteException e) {
                        throw new RuntimeException(e);
                    }
                }
                m35 m35Var2 = this.D0;
                if (m35Var2 != null) {
                    if (z2 != this.E0) {
                        if (z2) {
                            i2 = 2131231657;
                        }
                        m35Var2.a.a(wyd.b(i2));
                        this.E0 = z2;
                    }
                    m35 m35Var3 = this.D0;
                    if (z2) {
                        f = this.C0.G;
                    } else {
                        f = 0.0f;
                    }
                    m35Var3.c(f);
                }
            } catch (Exception e2) {
                ae4.g(e2, true);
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
            TLRPC.Message message = ((wf6) arrayList.get(i4)).b;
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
        hashSet.add(Integer.valueOf(ctb.A6));
        hashSet.add(Integer.valueOf(ctb.G6));
        hashSet.add(Integer.valueOf(ctb.n5));
        hashSet.add(Integer.valueOf(ctb.a7));
        hashSet.add(Integer.valueOf(ctb.b7));
        hashSet.add(Integer.valueOf(ctb.Ji));
        hashSet.add(Integer.valueOf(ctb.fj));
        hashSet.add(Integer.valueOf(ctb.ij));
        hashSet.add(Integer.valueOf(ctb.U7));
        hashSet.add(Integer.valueOf(ctb.T7));
        hashSet.add(Integer.valueOf(ctb.S7));
        hashSet.add(Integer.valueOf(ctb.R7));
        hashSet.add(Integer.valueOf(ctb.Q7));
        hashSet.add(Integer.valueOf(ctb.P7));
        hashSet.add(Integer.valueOf(ctb.O7));
        hashSet.add(Integer.valueOf(ctb.J7));
        hashSet.add(Integer.valueOf(ctb.d7));
        hashSet.add(Integer.valueOf(ctb.i6));
        hashSet.add(Integer.valueOf(ctb.yj));
        hashSet.add(Integer.valueOf(ctb.wj));
        hashSet.add(Integer.valueOf(ctb.xj));
    }

    public final wf6 b0(TLRPC.Message message) {
        wf6 wf6Var;
        TLRPC.GeoPoint geoPoint = message.media.geo;
        double d = geoPoint.lat;
        double d2 = geoPoint._long;
        long B1 = a87.B1(message.from_id);
        gl6 gl6Var = this.p0;
        wf6 wf6Var2 = (wf6) gl6Var.f(B1);
        if (wf6Var2 == null) {
            ?? obj = new Object();
            obj.b = message;
            if (message.from_id instanceof TLRPC.TL_peerUser) {
                obj.c = getMessagesController().X1(Long.valueOf(obj.b.from_id.user_id));
                obj.a = obj.b.from_id.user_id;
            } else {
                long B0 = a87.B0(message);
                if (bh3.D(B0)) {
                    obj.c = getMessagesController().X1(Long.valueOf(B0));
                } else {
                    obj.d = getMessagesController().M0(Long.valueOf(-B0));
                }
                obj.a = B0;
            }
            G0(obj);
            try {
                mi4 mi4Var = (mi4) ((q9f) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                ko6 ko6Var = (ko6) mi4Var.b;
                ((ko6) mi4Var.b).a = new LatLng(d, d2);
                Bitmap h0 = h0(obj);
                wf6Var = obj;
                if (h0 != null) {
                    ko6Var.d = wyd.a(h0);
                    ko6Var.e = 0.5f;
                    ko6Var.f = 0.8010882f;
                    obj.e = this.F.a(mi4Var);
                    if (!ogc.D(obj.c)) {
                        mi4 mi4Var2 = (mi4) ((q9f) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                        ((ko6) mi4Var2.b).a = new LatLng(d, d2);
                        ko6 ko6Var2 = (ko6) mi4Var2.b;
                        ko6Var2.r = true;
                        ko6Var2.e = 0.5f;
                        ko6Var2.f = 0.5f;
                        m35 a = this.F.a(mi4Var2);
                        obj.f = a;
                        int i = message.media.heading;
                        if (i != 0) {
                            a.c(i);
                            obj.f.a.a(wyd.b(2131231657));
                            obj.g = true;
                        } else {
                            a.c(0.0f);
                            obj.f.a.a(wyd.b(2131231656));
                            obj.g = false;
                        }
                    }
                    this.o0.add(obj);
                    gl6Var.k(obj.a, obj);
                    og6 h = getLocationController().h(this.m0);
                    int i2 = (obj.a > getUserConfig().e() ? 1 : (obj.a == getUserConfig().e() ? 0 : -1));
                    wf6Var = obj;
                    wf6Var = obj;
                    if (i2 == 0 && h != null) {
                        int i3 = obj.b.id;
                        wf6Var = obj;
                        if (i3 == h.b) {
                            Location location = this.z0;
                            wf6Var = obj;
                            if (location != null) {
                                double latitude = location.getLatitude();
                                double longitude = this.z0.getLongitude();
                                jo6 jo6Var = obj.e.a;
                                LatLng latLng = new LatLng(latitude, longitude);
                                jo6Var.getClass();
                                try {
                                    yrf yrfVar = (yrf) jo6Var.a;
                                    Parcel R = yrfVar.R();
                                    brd.b(R, latLng);
                                    yrfVar.V(R, 3);
                                    wf6Var = obj;
                                } catch (RemoteException e) {
                                    throw new RuntimeException(e);
                                }
                            }
                        }
                    }
                }
            } catch (Exception e2) {
                ae4.g(e2, true);
                wf6Var = obj;
            }
        } else {
            wf6Var2.b = message;
            jo6 jo6Var2 = wf6Var2.e.a;
            LatLng latLng2 = new LatLng(d, d2);
            jo6Var2.getClass();
            try {
                yrf yrfVar2 = (yrf) jo6Var2.a;
                Parcel R2 = yrfVar2.R();
                brd.b(R2, latLng2);
                yrfVar2.V(R2, 3);
                int i4 = (this.q0 > wf6Var2.a ? 1 : (this.q0 == wf6Var2.a ? 0 : -1));
                wf6Var = wf6Var2;
                if (i4 == 0) {
                    this.F.b(((q9f) org.telegram.messenger.a.j()).newCameraUpdateLatLng(wf6Var2.e.a()));
                    wf6Var = wf6Var2;
                }
            } catch (RemoteException e3) {
                s5d.k(e3);
                return null;
            }
        }
        t19 t19Var = this.O;
        if (t19Var != null) {
            t19Var.c(true);
        }
        Q0();
        return wf6Var;
    }

    public final void c0() {
        if (this.fragmentView != null && this.R != null) {
            lt5 lt5Var = this.mSystemInsets;
            int i = lt5Var.b;
            int i2 = lt5Var.d;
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
            tb9 tb9Var = this.S;
            if (tb9Var != null) {
                tb9Var.setClipToPadding(false);
                pg0.i(this.S, i, i2, a.getCurrentActionBarHeight(), 0);
            }
            if (this.fragmentView.getMeasuredHeight() > 0) {
                m0(false);
            }
        }
    }

    @Override
    public final android.view.View createView(android.content.Context r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bg6.createView(android.content.Context):android.view.View");
    }

    public final void d0(Canvas canvas, RectF rectF) {
        Canvas canvas2;
        rt rtVar;
        int i = ctb.h5;
        int themedColor = getThemedColor(i);
        Paint paint = this.g0;
        paint.setColor(themedColor);
        canvas.drawRect(rectF, paint);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        tb9 tb9Var = this.S;
        if (tb9Var != null && tb9Var.getVisibility() == 0) {
            tb9 tb9Var2 = this.S;
            fl0.a(tb9Var2, canvas, rectF, tb9Var2, viewGroup);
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
            ym5 ym5Var = this.H;
            if (ym5Var != null) {
                rtVar = (rt) ((dn2) ym5Var).b;
            } else {
                rtVar = null;
            }
            if (rtVar != null && rtVar.getParent() == this.P && rtVar.getVisibility() == 0 && rtVar.getAlpha() > 0.0f) {
                TextureView textureView = this.d0;
                RectF rectF2 = this.f0;
                if (textureView != null && textureView.isAttachedToWindow() && aoc.c(this.d0, this.P, rectF2)) {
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
        rf6 rf6Var;
        long B0;
        rf6 rf6Var2;
        if (i == nr7.s) {
            removeSelfFromStack(true);
            return;
        }
        if (i == nr7.y4) {
            this.k0 = false;
            rf6 rf6Var3 = this.Q;
            if (rf6Var3 != null) {
                rf6Var3.O(false, false);
            }
            K0();
        } else if (i == nr7.z4) {
            this.k0 = true;
            rf6 rf6Var4 = this.Q;
            if (rf6Var4 != null) {
                rf6Var4.O(true, false);
            }
        } else if (i == nr7.G4) {
            rf6 rf6Var5 = this.Q;
            if (rf6Var5 != null) {
                rf6Var5.f();
            }
            Q0();
        } else if (i == 1) {
            if (!((Boolean) objArr[2]).booleanValue() && ((Long) objArr[0]).longValue() == this.m0 && this.J0 != null) {
                ArrayList arrayList = (ArrayList) objArr[1];
                boolean z = false;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    a87 a87Var = (a87) arrayList.get(i3);
                    boolean C3 = a87Var.C3();
                    TLRPC.Message message = a87Var.k;
                    if (C3) {
                        b0(message);
                        z = true;
                    } else if ((message.action instanceof TLRPC.TL_messageActionGeoProximityReached) && bh3.D(a87.B0(message))) {
                        this.c.setImageResource(2131232218);
                        jl4 jl4Var = this.L;
                        if (jl4Var != null) {
                            jl4Var.z();
                            this.L = null;
                        }
                    }
                }
                if (z && (rf6Var2 = this.Q) != null) {
                    rf6Var2.N(this.o0);
                }
            }
        } else if (i == nr7.m0) {
            long longValue = ((Long) objArr[0]).longValue();
            if (longValue == this.m0 && this.J0 != null) {
                ArrayList arrayList2 = (ArrayList) objArr[1];
                boolean z2 = false;
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    a87 a87Var2 = (a87) arrayList2.get(i4);
                    if (a87Var2.C3()) {
                        TLRPC.Message message2 = a87Var2.k;
                        TLRPC.Peer peer = message2.from_id;
                        if (peer != null) {
                            B0 = a87.B1(peer);
                        } else {
                            B0 = a87.B0(message2);
                        }
                        wf6 wf6Var = (wf6) this.p0.f(B0);
                        if (wf6Var != null) {
                            og6 h = getLocationController().h(longValue);
                            if (h == null || h.b != a87Var2.e1()) {
                                TLRPC.Message message3 = a87Var2.k;
                                wf6Var.b = message3;
                                TLRPC.GeoPoint geoPoint = message3.media.geo;
                                bn5 bn5Var = new bn5(geoPoint.lat, geoPoint._long);
                                wf6Var.e.b(bn5Var);
                                if (this.q0 == wf6Var.a) {
                                    this.F.b(((q9f) org.telegram.messenger.a.j()).newCameraUpdateLatLng(wf6Var.e.a()));
                                }
                                m35 m35Var = wf6Var.f;
                                if (m35Var != null) {
                                    m35Var.a();
                                    wf6Var.f.b(bn5Var);
                                    int i5 = a87Var2.k.media.heading;
                                    if (i5 != 0) {
                                        wf6Var.f.c(i5);
                                        if (!wf6Var.g) {
                                            wf6Var.f.a.a(wyd.b(2131231657));
                                            wf6Var.g = true;
                                        }
                                    } else if (wf6Var.g) {
                                        wf6Var.f.c(0.0f);
                                        wf6Var.f.a.a(wyd.b(2131231656));
                                        wf6Var.g = false;
                                    }
                                }
                            }
                            z2 = true;
                        }
                    }
                }
                if (z2 && (rf6Var = this.Q) != null) {
                    rf6Var.f();
                    t19 t19Var = this.O;
                    if (t19Var != null) {
                        t19Var.c(true);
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
            if (gl.B(getThemedColor(ctb.d6)) < 0.721f) {
                i = 2131624086;
            } else {
                i = 0;
            }
            boolean z = this.i0;
            if (i != 0) {
                if (!z) {
                    this.i0 = true;
                    this.F.i(((q9f) org.telegram.messenger.a.j()).loadRawResourceStyle(org.telegram.messenger.a.b, i));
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
                    int i = ctb.L5;
                    alertDialog$Builder.l(2131624122, 72, getThemedColor(i), null);
                    alertDialog$Builder.m(i, getResourceProvider());
                    alertDialog$Builder.a.U = ve6.M0(2131749293, null);
                    alertDialog$Builder.j(ve6.M0(2131751763, null), new jf6(this, (byte) 5));
                    alertDialog$Builder.g(ve6.M0(2131752562, null), null);
                    showDialog(alertDialog$Builder.a);
                    return false;
                }
            } catch (Exception e) {
                ae4.g(e, true);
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
        q6f n9dVar;
        if (this.F == null) {
            return;
        }
        List<fn5> asList = Arrays.asList(new fn5[]{new Object(), new Object()});
        um5 onCreateCircleOptions = ((q9f) org.telegram.messenger.a.j()).onCreateCircleOptions();
        double latitude = this.z0.getLatitude();
        double longitude = this.z0.getLongitude();
        bj2 bj2Var = (bj2) ((fo3) onCreateCircleOptions).b;
        LatLng latLng = new LatLng(latitude, longitude);
        bj2Var.getClass();
        bj2Var.a = latLng;
        double d = i;
        bj2 bj2Var2 = (bj2) ((fo3) onCreateCircleOptions).b;
        bj2Var2.b = d;
        if (r0()) {
            bj2Var2.d = -1771658281;
            bj2Var2.e = 476488663;
        } else {
            bj2Var2.d = -1774024971;
            bj2Var2.e = 474121973;
        }
        ArrayList arrayList = new ArrayList();
        for (fn5 fn5Var : asList) {
            if (fn5Var instanceof en5) {
                arrayList.add(new e73(20.0f, (byte) 1));
            } else if (fn5Var instanceof dn5) {
                arrayList.add(new e73(20.0f, (byte) 0));
            }
        }
        bj2Var2.r = arrayList;
        bj2Var2.c = 2.0f;
        n35 n35Var = this.F;
        ap4 ap4Var = n35Var.a;
        ap4Var.getClass();
        try {
            kge kgeVar = (kge) ap4Var.b;
            Parcel R = kgeVar.R();
            brd.b(R, bj2Var2);
            Parcel Q = kgeVar.Q(R, 35);
            IBinder readStrongBinder = Q.readStrongBinder();
            int i2 = h2f.b;
            if (readStrongBinder == null) {
                n9dVar = 0;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.ICircleDelegate");
                if (queryLocalInterface instanceof q6f) {
                    n9dVar = (q6f) queryLocalInterface;
                } else {
                    n9dVar = new n9d(readStrongBinder, "com.google.android.gms.maps.model.internal.ICircleDelegate", (byte) 6);
                }
            }
            Q.recycle();
            zi2 zi2Var = new zi2(n9dVar);
            jl4 jl4Var = new jl4(n35Var, zi2Var, false, (byte) 4);
            n35Var.c.put(zi2Var, jl4Var);
            this.L = jl4Var;
        } catch (RemoteException e) {
            s5d.k(e);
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
            arrayList.add(new cub(undoViewArr[i], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.wj));
            i++;
        }
        arrayList.add(new cub(this.R, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.h5));
        rqa rqaVar = this.r;
        if (rqaVar != null) {
            editTextBoldCursor = rqaVar.getSearchField();
        } else {
            editTextBoldCursor = null;
        }
        arrayList.add(new cub(editTextBoldCursor, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.j5));
        arrayList.add(new cub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.jj));
        arrayList.add(new cub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.kj));
        arrayList.add(new cub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.pj));
        arrayList.add(new cub(this.R, 393216, new Class[]{w9a.class}, new String[]{"imageView"}, (Drawable[]) null, (bub) null, ctb.ej));
        arrayList.add(new cub(this.R, 393216, new Class[]{w9a.class}, new String[]{"imageView"}, (Drawable[]) null, (bub) null, ctb.hj));
        arrayList.add(new cub(this.R, 393248, new Class[]{w9a.class}, new String[]{"imageView"}, (Drawable[]) null, (bub) null, ctb.dj));
        arrayList.add(new cub(this.R, 393248, new Class[]{w9a.class}, new String[]{"imageView"}, (Drawable[]) null, (bub) null, ctb.gj));
        arrayList.add(new cub(this.R, 196608, new Class[]{qg6.class}, new String[]{"frameLayout"}, (Drawable[]) null, (bub) null, ctb.Hi));
        return arrayList;
    }

    public final Bitmap h0(wf6 wf6Var) {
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
                bc0 bc0Var = new bc0((ysb) null);
                TLRPC.User user = wf6Var.c;
                if (user != null) {
                    bc0Var.q(user);
                } else {
                    TLRPC.Chat chat = wf6Var.d;
                    if (chat != null) {
                        bc0Var.p(chat);
                    }
                }
                canvas.translate(gl.M(6.0f), gl.M(6.0f));
                bc0Var.setBounds(0, 0, gl.M(50.0f), gl.M(50.0f));
                bc0Var.draw(canvas);
                canvas.restore();
                ImageReceiver imageReceiver = wf6Var.h;
                if (imageReceiver != null && imageReceiver.C()) {
                    bitmap = wf6Var.h.n();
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
                ae4.g(th, true);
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
        if (yn2.h(getThemedColor(ctb.d6)) > 0.699999988079071d) {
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
        wm5 wm5Var;
        if (this.n0) {
            wm5Var = ((q9f) org.telegram.messenger.a.j()).onCreateLatLngBoundsBuilder();
        } else {
            wm5Var = null;
        }
        int currentTime = getConnectionsManager().getCurrentTime();
        for (int i = 0; i < arrayList.size(); i++) {
            TLRPC.Message message = (TLRPC.Message) arrayList.get(i);
            int i2 = message.date;
            TLRPC.MessageMedia messageMedia = message.media;
            int i3 = messageMedia.period;
            if (i2 + i3 > currentTime || i3 == Integer.MAX_VALUE) {
                if (wm5Var != null) {
                    TLRPC.GeoPoint geoPoint = messageMedia.geo;
                    ((tq3) wm5Var).L(new bn5(geoPoint.lat, geoPoint._long));
                }
                b0(message);
                if (this.c.getVisibility() != 8 && a87.B1(message.from_id) != getUserConfig().e()) {
                    this.c.setVisibility(0);
                    this.E = true;
                    this.c.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(180L).setListener(new gd5(this, (byte) 14)).start();
                }
            }
        }
        if (wm5Var != null) {
            if (this.n0) {
                this.R.A0(0, gl.M(99.0f), null);
            }
            this.n0 = false;
            this.Q.N(this.o0);
            if (this.J0.C3()) {
                try {
                    tq3 tq3Var = (tq3) wm5Var;
                    bn5 a = tq3Var.J().a();
                    bn5 y0 = y0(a, 100.0d, 100.0d);
                    tq3Var.L(y0(a, -100.0d, -100.0d));
                    tq3Var.L(y0);
                    l35 J = tq3Var.J();
                    if (arrayList.size() > 1) {
                        try {
                            tm5 newCameraUpdateLatLngBounds = ((q9f) org.telegram.messenger.a.j()).newCameraUpdateLatLngBounds(J, gl.M(113.0f));
                            this.G = newCameraUpdateLatLngBounds;
                            this.F.h(newCameraUpdateLatLngBounds);
                            this.G = null;
                        } catch (Exception e) {
                            ae4.g(e, true);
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
                wf6 wf6Var = (wf6) arrayList2.get(i3);
                m35 m35Var = wf6Var.e;
                if (m35Var != null && (message = wf6Var.b) != null && (messageMedia = message.media) != null && ((i2 = messageMedia.period) == Integer.MAX_VALUE || message.date + i2 > i)) {
                    arrayList.add(m35Var.a());
                }
            }
            if (this.p0.f(getUserConfig().e()) != null) {
                z = true;
            } else {
                z = false;
            }
            Location location = this.z0;
            if (location != null && !z) {
                arrayList.add(new bn5(location.getLatitude(), this.z0.getLongitude()));
            }
            if (arrayList.size() >= 2) {
                try {
                    wm5 onCreateLatLngBoundsBuilder = ((q9f) org.telegram.messenger.a.j()).onCreateLatLngBoundsBuilder();
                    int size2 = arrayList.size();
                    double d = -1.7976931348623157E308d;
                    int i4 = 0;
                    double d2 = Double.MAX_VALUE;
                    double d3 = Double.MAX_VALUE;
                    double d4 = -1.7976931348623157E308d;
                    while (i4 < size2) {
                        bn5 bn5Var = (bn5) arrayList.get(i4);
                        z2 = z4;
                        try {
                            ((tq3) onCreateLatLngBoundsBuilder).L(bn5Var);
                            int i5 = size2;
                            z3 = true;
                            try {
                                double d5 = bn5Var.a;
                                if (d5 < d2) {
                                    d2 = d5;
                                }
                                if (d5 > d) {
                                    d = d5;
                                }
                                double d6 = bn5Var.b;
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
                                ae4.g(e, z3);
                                return z2;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            z3 = true;
                            ae4.g(e, z3);
                            return z2;
                        }
                    }
                    z2 = z4;
                    z3 = true;
                    double d7 = (d2 + d) / 2.0d;
                    double d8 = (d3 + d4) / 2.0d;
                    double radians = Math.toRadians(d4 - d3) * 6366198.0d * Math.cos(Math.toRadians(d7));
                    if (Math.toRadians(d - d2) * 6366198.0d < 30.0d || radians < 30.0d) {
                        tq3 tq3Var = (tq3) onCreateLatLngBoundsBuilder;
                        tq3Var.L(new bn5(1.3499999414033853E-4d + d7, d8 + Math.toDegrees(15.0d / (Math.cos(Math.toRadians(d7)) * 6366198.0d))));
                        tq3Var.L(new bn5(d7 - 1.3499999414033853E-4d, d8 + Math.toDegrees((-15.0d) / (Math.cos(Math.toRadians(d7)) * 6366198.0d))));
                    }
                    this.F.c(((q9f) org.telegram.messenger.a.j()).newCameraUpdateLatLngBounds(((tq3) onCreateLatLngBoundsBuilder).J(), gl.M(60.0f)));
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
                    this.O0 = sw6.y(66.0f, measuredHeight, i2);
                } else if (b == 2) {
                    this.O0 = sw6.y(73.0f, measuredHeight, i2);
                } else {
                    this.O0 = sw6.y(66.0f, measuredHeight, i2);
                }
                uf6 uf6Var = this.R0;
                if (uf6Var != null && uf6Var.W(8) > 0) {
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
                    n35 n35Var = this.F;
                    if (n35Var != null) {
                        n35Var.n(gl.M(70.0f), 0, gl.M(70.0f), n0());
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
        t19 t19Var = this.O;
        if (t19Var != null) {
            if (z) {
                t19Var.a();
                return false;
            }
        } else {
            ym5 ym5Var = this.H;
            if (ym5Var != null && ((GLSurfaceView) ((dn2) ym5Var).f) != null && !this.J) {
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
        getNotificationCenter().b(this, nr7.s);
        nr7.e().b(this, nr7.y4);
        nr7.e().b(this, nr7.z4);
        nr7.e().b(this, nr7.G4);
        a87 a87Var = this.J0;
        if (a87Var != null && a87Var.C3()) {
            getNotificationCenter().b(this, 1);
            getNotificationCenter().b(this, nr7.m0);
        }
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        qn6 qn6Var = this.e0;
        if (qn6Var != null) {
            qn6Var.i = true;
            qn6Var.g = false;
            qn6Var.f();
            qn6Var.d = null;
            qn6Var.e = null;
            qn6Var.f = null;
        }
        nr7.e().n(this, nr7.y4);
        nr7.e().n(this, nr7.z4);
        nr7.e().n(this, nr7.G4);
        getNotificationCenter().n(this, nr7.s);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, nr7.m0);
        L0();
        if (this.G0 != null) {
            try {
                ((vn3) org.telegram.messenger.a.i()).removeLocationUpdates(this.G0);
            } catch (Exception e) {
                ae4.g(e, true);
            }
        }
        this.C0 = null;
        this.D0 = null;
        try {
            ym5 ym5Var = this.H;
            if (ym5Var != null) {
                ((dn2) ym5Var).z();
            }
        } catch (Exception e2) {
            ae4.g(e2, true);
        }
        UndoView undoView = this.x[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        rf6 rf6Var = this.Q;
        if (rf6Var != null) {
            rf6Var.F();
        }
        m52 m52Var = this.T;
        if (m52Var != null) {
            m52Var.F();
        }
        kf6 kf6Var = this.Q0;
        if (kf6Var != null) {
            gl.r(kf6Var);
            this.Q0 = null;
        }
        ArrayList arrayList = this.o0;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            wf6 wf6Var = (wf6) arrayList.get(i);
            ImageReceiver imageReceiver = wf6Var.h;
            if (imageReceiver != null) {
                imageReceiver.K();
                wf6Var.h = null;
            }
        }
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        c0();
    }

    @Override
    public final void onLowMemory() {
        gs9 gs9Var;
        super.onLowMemory();
        ym5 ym5Var = this.H;
        if (ym5Var != null && this.x0 && (gs9Var = (gs9) ((t2c) ((rt) ((dn2) ym5Var).b).b).b) != null) {
            try {
                s6f s6fVar = (s6f) gs9Var.c;
                s6fVar.V(s6fVar.R(), 6);
            } catch (RemoteException e) {
                s5d.k(e);
            }
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        ym5 ym5Var = this.H;
        if (ym5Var != null && this.x0) {
            try {
                ((dn2) ym5Var).A();
            } catch (Exception e) {
                ae4.g(e, true);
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
                ((vn3) org.telegram.messenger.a.i()).removeLocationUpdates(this.G0);
            } catch (Exception e2) {
                ae4.g(e2, true);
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
        ym5 ym5Var = this.H;
        if (ym5Var != null && this.x0) {
            try {
                ((dn2) ym5Var).B();
            } catch (Throwable th) {
                ae4.g(th, true);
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
        kf6 kf6Var = this.Q0;
        if (kf6Var != null) {
            gl.r(kf6Var);
            gl.e3(this.Q0, 5000L);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            e0();
        } catch (Exception e) {
            ae4.g(e, true);
        }
        try {
            rqa rqaVar = this.r;
            if (rqaVar != null && rqaVar.getSearchField() != null) {
                this.r.getSearchField().setCursorColor(getThemedColor(ctb.j5));
            }
        } catch (Exception e2) {
            ae4.g(e2, true);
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
                b6Var.addView((rt) ((dn2) this.H).b, 0, uxe.e(-1, o0(), 51));
                M0(false);
                x0();
                C0();
                return;
            }
            View view = this.fragmentView;
            if (view != null) {
                ((FrameLayout) view).addView((rt) ((dn2) this.H).b, 0, uxe.e(-1, -1, 51));
            }
        }
    }

    public final boolean p0() {
        ArrayList arrayList = (ArrayList) getLocationController().c.f(a87.B0(this.J0.k));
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
        long B0 = a87.B0(this.J0.k);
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
        if ((getResourceProvider() == null && ctb.I.o()) || gl.B(getThemedColor(ctb.d6)) < 0.721f) {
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
            n35 n35Var = this.F;
            if (equals) {
                e = n35Var.e();
                f = 4.0f;
            } else {
                e = n35Var.e();
                f = 9.0f;
            }
            float f2 = e - f;
            n35 n35Var2 = this.F;
            IMapsProvider j = org.telegram.messenger.a.j();
            TLRPC.GeoPoint geoPoint = H.geo;
            n35Var2.b(((q9f) j).newCameraUpdateLatLngZoom(new bn5(geoPoint.lat, geoPoint._long), f2));
            Location location = this.A0;
            if (location != null) {
                location.setLatitude(H.geo.lat);
                this.A0.setLongitude(H.geo._long);
            }
            this.Q.L(this.A0);
        }
    }

    public final void t0() {
        kf6 kf6Var;
        getLocationController().j(this.m0);
        if (!this.isPaused && (kf6Var = this.Q0) != null) {
            gl.e3(kf6Var, 5000L);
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
            og6 h = getLocationController().h(this.m0);
            if (h != null) {
                TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
                tL_messages_editMessage.peer = getMessagesController().j1(h.a);
                tL_messages_editMessage.id = h.b;
                tL_messages_editMessage.flags |= 16384;
                TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
                tL_messages_editMessage.media = tL_inputMediaGeoLive;
                tL_inputMediaGeoLive.stopped = false;
                tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPoint();
                Location location = pg6.f(this.currentAccount).s;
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
                inputMedia.heading = pg6.e(location);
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
                a87 a87Var = h.h;
                if (a87Var != null && (message = a87Var.k) != null && (messageMedia = message.media) != null) {
                    messageMedia.period = i2;
                    getMessagesStorage().s1(h.h.k, null, null, true);
                }
                getConnectionsManager().sendRequest(tL_messages_editMessage, null);
                nr7.e().k(nr7.G4, new Object[0]);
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
                this.s.u(ve6.a0("ProximityTooltioUser", null, 2131746331, ogc.k(getMessagesController().X1(Long.valueOf(this.m0)), true)));
            } else {
                this.s.u(ve6.M0(2131746332, null));
            }
            this.s.w();
        }
    }

    public final boolean z0() {
        GLSurfaceView gLSurfaceView;
        ym5 ym5Var = this.H;
        if (ym5Var != null && (gLSurfaceView = (GLSurfaceView) ((dn2) ym5Var).f) != null && !this.J) {
            gLSurfaceView.queueEvent(new d96(this, gLSurfaceView, (byte) 9));
            return true;
        }
        return false;
    }
}
