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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.UndoView;
public class lk6 extends e implements ax7 {
    public boolean A0;
    public boolean B0;
    public Location C0;
    public Location D0;
    public int E0;
    public nr2 F0;
    public j85 G0;
    public boolean H;
    public boolean H0;
    public k85 I;
    public fq5 I0;
    public hq5 J;
    public uj6 J0;
    public mq5 K;
    public rwb K0;
    public hq5 L;
    public rwb L0;
    public boolean M;
    public dc7 M0;
    public float N;
    public boolean N0;
    public ey3 O;
    public boolean O0;
    public double P;
    public hk6 P0;
    public boolean Q;
    public final byte Q0;
    public i79 R;
    public int R0;
    public a6 S;
    public fk6 S0;
    public ck6 T;
    public vj6 T0;
    public ov U;
    public ek6 U0;
    public ch9 V;
    public kd5 V0;
    public y52 W;
    public mdc W0;
    public View X;
    public boolean X0;
    public xb6 Y;
    public boolean Y0;
    public nva Z;
    public Boolean Z0;
    public ImageView a;
    public FrameLayout a0;
    public TextView b;
    public FrameLayout b0;
    public ImageView c;
    public in0 c0;
    public nva d;
    public final RectF d0;
    public LinearLayout e;
    public int e0;
    public ImageView f;
    public int f0;
    public TextureView g0;
    public TextView h;
    public es6 h0;
    public final RectF i0;
    public final Paint j0;
    public int k0;
    public boolean l0;
    public boolean m0;
    public TextView n;
    public boolean n0;
    public boolean o0;
    public long p0;
    public boolean q0;
    public nva r;
    public final ArrayList r0;
    public an5 s;
    public final sp6 s0;
    public long t0;
    public boolean u0;
    public AnimatorSet v0;
    public boolean w;
    public boolean w0;
    public final UndoView[] x;
    public boolean x0;
    public boolean y;
    public boolean y0;
    public boolean z0;

    public lk6(int i) {
        super(null);
        this.x = new UndoView[2];
        this.d0 = new RectF();
        this.i0 = new RectF();
        this.j0 = new Paint();
        this.m0 = true;
        this.n0 = false;
        this.o0 = true;
        this.q0 = true;
        this.r0 = new ArrayList();
        this.s0 = new sp6();
        this.t0 = -1L;
        this.w0 = true;
        this.R0 = (nm.q.x - a.getCurrentActionBarHeight()) - nm.M(66.0f);
        this.Y0 = true;
        this.Q0 = i;
        nm.b0();
    }

    public static pq5 H0(pq5 pq5Var, double d, double d2) {
        double d3 = pq5Var.a;
        return new pq5(d3 + Math.toDegrees(d / 6366198.0d), pq5Var.b + Math.toDegrees(d2 / (Math.cos(Math.toRadians(d3)) * 6366198.0d)));
    }

    public static View t0(View view, Class cls) {
        if (cls.isInstance(view)) {
            return (View) cls.cast(view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                View t0 = t0(viewGroup.getChildAt(i), cls);
                if (t0 != null) {
                    return t0;
                }
            }
            return null;
        }
        return null;
    }

    public final boolean A0() {
        if ((getResourceProvider() == null && yle.I.o()) || nm.B(getThemedColor(yle.X5)) < 0.721f) {
            return true;
        }
        return false;
    }

    public final void B0(int i) {
        float e;
        float f;
        TLRPC.TL_messageMediaVenue H = this.W.H(i);
        if (H != null && H.icon != null && this.I != null) {
            this.N0 = true;
            this.simpleActionBar.y(true);
            boolean equals = "pin".equals(H.icon);
            k85 k85Var = this.I;
            if (equals) {
                e = k85Var.e();
                f = 4.0f;
            } else {
                e = k85Var.e();
                f = 9.0f;
            }
            float f2 = e - f;
            k85 k85Var2 = this.I;
            IMapsProvider j = org.telegram.messenger.a.j();
            k3c k3cVar = H.geo;
            k85Var2.b(((jbi) j).newCameraUpdateLatLngZoom(new pq5(k3cVar.lat, k3cVar._long), f2));
            Location location = this.D0;
            if (location != null) {
                location.setLatitude(H.geo.lat);
                this.D0.setLongitude(H.geo._long);
            }
            this.T.L(this.D0);
        }
    }

    public final void C0() {
        vj6 vj6Var;
        getLocationController().j(this.p0);
        if (!this.isPaused && (vj6Var = this.T0) != null) {
            nm.i3(vj6Var, 5000L);
        }
    }

    public final void D0() {
        this.glassEngine.g();
    }

    public final void E0(int i, k2d k2dVar, boolean z) {
        int i2;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        if (z) {
            yk6 h = getLocationController().h(this.p0);
            if (h != null) {
                xzd xzdVar = new xzd();
                xzdVar.peer = getMessagesController().n1(h.a);
                xzdVar.id = h.b;
                TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
                xzdVar.media = tL_inputMediaGeoLive;
                tL_inputMediaGeoLive.stopped = false;
                tL_inputMediaGeoLive.geo_point = new x6c((byte) 0);
                Location location = zk6.f(this.currentAccount).s;
                xzdVar.media.geo_point.lat = nm.c0(location.getLatitude());
                xzdVar.media.geo_point._long = nm.c0(location.getLongitude());
                xzdVar.media.geo_point.accuracy_radius = (int) location.getAccuracy();
                TLRPC.InputMedia inputMedia = xzdVar.media;
                w6c w6cVar = inputMedia.geo_point;
                if (w6cVar.accuracy_radius != 0) {
                    w6cVar.flags |= 1;
                }
                int i3 = h.g;
                int i4 = h.f;
                if (i3 != i4) {
                    inputMedia.proximity_notification_radius = i4;
                    inputMedia.flags |= 8;
                }
                inputMedia.heading = zk6.e(location);
                TLRPC.InputMedia inputMedia2 = xzdVar.media;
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
                dc7 dc7Var = h.h;
                if (dc7Var != null && (message = dc7Var.k) != null && (messageMedia = message.media) != null) {
                    messageMedia.period = i2;
                    getMessagesStorage().x1(h.h.k, null, null, true);
                }
                getConnectionsManager().sendRequest(xzdVar, null);
                ex7.e().k(ex7.M4, new Object[0]);
                return;
            }
            return;
        }
        Q0(i, 0, k2dVar);
    }

    public final void F0() {
        this.glassEngine.g();
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
    }

    public final void G0() {
        SharedPreferences g1;
        int i;
        ImageView imageView = this.c;
        if (imageView != null && imageView.getVisibility() == 0 && !this.H && (i = (g1 = mk7.g1()).getInt("proximityhint", 0)) < 3) {
            g1.edit().putInt("proximityhint", i + 1).commit();
            if (gj3.D(this.p0)) {
                this.s.v(fj6.a0("ProximityTooltioUser", null, 2131746143, faf.k(getMessagesController().b2(Long.valueOf(this.p0)), true)));
            } else {
                this.s.v(fj6.M0(2131746144, null));
            }
            this.s.y();
        }
    }

    public final boolean I0() {
        GLSurfaceView gLSurfaceView;
        mq5 mq5Var = this.K;
        if (mq5Var != null && (gLSurfaceView = (GLSurfaceView) ((vn2) mq5Var).f) != null && !this.M) {
            gLSurfaceView.queueEvent(new m66(this, gLSurfaceView, (byte) 25));
            return true;
        }
        return false;
    }

    public final void J0(gk6 gk6Var) {
        double d;
        double d2;
        TLRPC.Message message;
        if (gk6Var != null && (message = gk6Var.b) != null) {
            k3c k3cVar = message.media.geo;
            d = k3cVar.lat;
            d2 = k3cVar._long;
        } else {
            dc7 dc7Var = this.M0;
            if (dc7Var != null) {
                k3c k3cVar2 = dc7Var.k.media.geo;
                d = k3cVar2.lat;
                d2 = k3cVar2._long;
            } else {
                k3c k3cVar3 = this.K0.geo_point;
                d = k3cVar3.lat;
                d2 = k3cVar3._long;
            }
        }
        boolean z = z21.a;
        org.telegram.messenger.a.q();
        if (this.C0 != null) {
            try {
                getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(Locale.US, "http://maps.google.com/maps?saddr=%f,%f&daddr=%f,%f", Double.valueOf(this.C0.getLatitude()), Double.valueOf(this.C0.getLongitude()), Double.valueOf(d), Double.valueOf(d2)))));
                return;
            } catch (Exception e) {
                ug4.g(e, true);
                return;
            }
        }
        try {
            getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(Locale.US, "http://maps.google.com/maps?saddr=&daddr=%f,%f", Double.valueOf(d), Double.valueOf(d2)))));
        } catch (Exception e2) {
            ug4.g(e2, true);
        }
    }

    public final void K0(final boolean z) {
        final k2d k2dVar;
        if (this.P0 != null && !r0() && getParentActivity() != null && this.C0 != null && o0()) {
            if (gj3.D(this.p0)) {
                k2dVar = getMessagesController().b2(Long.valueOf(this.p0));
            } else {
                k2dVar = null;
            }
            showDialog(qk.B(getParentActivity(), z, k2dVar, new vm7() {
                @Override
                public final void a(int i) {
                    boolean z2 = z;
                    lk6.this.E0(i, k2dVar, z2);
                }
            }, null));
        }
    }

    public final void L0() {
        SurfaceView surfaceView;
        SurfaceView surfaceView2;
        if (this.h0 != null && this.K != null) {
            TextureView textureView = this.g0;
            if ((textureView == null || !textureView.isAttachedToWindow()) && ((surfaceView = this.h0.d) == null || !surfaceView.isAttachedToWindow())) {
                p8a p8aVar = (p8a) ((vn2) this.K).b;
                TextureView textureView2 = (TextureView) t0(p8aVar, TextureView.class);
                this.g0 = textureView2;
                es6 es6Var = this.h0;
                if (textureView2 == null) {
                    surfaceView2 = (SurfaceView) t0(p8aVar, SurfaceView.class);
                } else {
                    surfaceView2 = null;
                }
                if (es6Var.d != surfaceView2) {
                    es6Var.d = surfaceView2;
                    es6Var.c();
                }
                TextureView textureView3 = this.g0;
                if (textureView3 != null) {
                    TextureView.SurfaceTextureListener surfaceTextureListener = textureView3.getSurfaceTextureListener();
                    if (!(surfaceTextureListener instanceof ik6)) {
                        this.g0.setSurfaceTextureListener(new ik6(this, surfaceTextureListener));
                    }
                }
                X0();
            }
            TextureView textureView4 = this.g0;
            if (textureView4 == null) {
                this.h0.c();
                return;
            }
            TextureView.SurfaceTextureListener surfaceTextureListener2 = textureView4.getSurfaceTextureListener();
            if (!(surfaceTextureListener2 instanceof ik6)) {
                this.g0.setSurfaceTextureListener(new ik6(this, surfaceTextureListener2));
            }
        }
    }

    public final void M0(Location location) {
        if (location == null) {
            return;
        }
        this.C0 = new Location(location);
        gk6 gk6Var = (gk6) this.s0.f(getUserConfig().e());
        yk6 h = getLocationController().h(this.p0);
        if (gk6Var != null && h != null && gk6Var.b.id == h.b) {
            pq5 pq5Var = new pq5(location.getLatitude(), location.getLongitude());
            gk6Var.e.b(pq5Var);
            j85 j85Var = gk6Var.f;
            if (j85Var != null) {
                j85Var.b(pq5Var);
            }
            if (this.t0 == gk6Var.a) {
                this.I.b(((jbi) org.telegram.messenger.a.j()).newCameraUpdateLatLng(gk6Var.e.a()));
            }
        }
        if (this.M0 == null && this.K0 == null && this.I != null) {
            pq5 pq5Var2 = new pq5(location.getLatitude(), location.getLongitude());
            ck6 ck6Var = this.T;
            if (ck6Var != null) {
                ck6Var.M(this.C0);
            }
            if (!this.N0) {
                this.D0 = new Location(location);
                if (this.O0) {
                    this.I.b(((jbi) org.telegram.messenger.a.j()).newCameraUpdateLatLng(pq5Var2));
                } else {
                    this.O0 = true;
                    this.I.h(((jbi) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(pq5Var2, this.I.e() - 4.0f));
                }
            }
        } else {
            this.T.M(this.C0);
        }
        i79 i79Var = this.R;
        if (i79Var != null) {
            i79Var.c(true);
        }
        ey3 ey3Var = this.O;
        if (ey3Var != null) {
            double latitude = this.C0.getLatitude();
            double longitude = this.C0.getLongitude();
            sj2 sj2Var = (sj2) ey3Var.b;
            LatLng latLng = new LatLng(latitude, longitude);
            sj2Var.getClass();
            try {
                jsh jshVar = (jsh) sj2Var.a;
                Parcel R = jshVar.R();
                smg.b(R, latLng);
                jshVar.V(R, 3);
            } catch (RemoteException e) {
                i3g.k(e);
                return;
            }
        }
        nr2 nr2Var = this.F0;
        if (nr2Var != null) {
            nr2Var.a(this.C0);
        }
        Y0(true);
        Z0();
    }

    public final void N0(View view) {
        in0 c = getBaseSimpleGlass().c.c(view, null, false);
        c.q(awg.m(getResourceProvider()));
        c.s(nm.M(23.0f));
        c.r(nm.M(6.0f));
        view.setBackground(c);
        u0i.a(view);
    }

    public final void O0(dc7 dc7Var) {
        this.M0 = dc7Var;
        this.p0 = dc7.E0(dc7Var.k);
    }

    public final void P0(gk6 gk6Var) {
        if (gk6Var.h == null) {
            k2d k2dVar = gk6Var.c;
            bxb bxbVar = gk6Var.d;
            if (k2dVar == null && bxbVar == 0) {
                return;
            }
            sd0 sd0Var = new sd0((ule) null);
            if (k2dVar != null) {
                sd0Var.p(k2dVar);
            } else {
                sd0Var.o(bxbVar);
            }
            ImageReceiver imageReceiver = new ImageReceiver(null);
            imageReceiver.d = this.currentAccount;
            imageReceiver.k1 = new jx3(this, gk6Var, (byte) 24);
            imageReceiver.H();
            if (k2dVar == null) {
                k2dVar = bxbVar;
            }
            imageReceiver.S(k2dVar, sd0Var, null);
            gk6Var.h = imageReceiver;
        }
    }

    public final void Q0(int i, int i2, k2d k2dVar) {
        TLRPC.TL_messageMediaGeoLive tL_messageMediaGeoLive = new TLRPC.TL_messageMediaGeoLive();
        ?? tLObject = new TLObject();
        tL_messageMediaGeoLive.geo = tLObject;
        tLObject.lat = nm.c0(this.C0.getLatitude());
        tL_messageMediaGeoLive.geo._long = nm.c0(this.C0.getLongitude());
        tL_messageMediaGeoLive.heading = zk6.e(this.C0);
        int i3 = tL_messageMediaGeoLive.flags;
        tL_messageMediaGeoLive.period = i;
        tL_messageMediaGeoLive.proximity_notification_radius = i2;
        tL_messageMediaGeoLive.flags = i3 | 9;
        this.P0.c(tL_messageMediaGeoLive, this.Q0, true, 0, 0L);
        if (i2 > 0) {
            this.R.P = true;
            this.c.setImageResource(2131232226);
            i79 i79Var = this.R;
            if (i79Var != null) {
                i79Var.a();
            }
            z0().k(0L, 24, Integer.valueOf(i2), k2dVar, null, null);
            return;
        }
        finishFragment();
    }

    public final void R0(boolean z, boolean z2) {
        float f;
        float f2;
        Boolean bool = this.Z0;
        if (bool != null && bool.booleanValue() == z) {
            return;
        }
        this.Z0 = Boolean.valueOf(z);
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
        scaleX.scaleY(f4).setInterpolator(i63.h).setDuration(420L).withEndAction(new s9f(this, z, (byte) 25)).start();
    }

    public final void S0() {
        if (this.I != null && this.B0) {
            nr2 nr2Var = this.F0;
            if (nr2Var == null) {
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
                        nr2Var = new nr2(new uj6(this, (byte) 3));
                        this.F0 = nr2Var;
                    } else {
                        return;
                    }
                } catch (Exception e) {
                    ug4.g(e, true);
                    return;
                }
            }
            nr2Var.a(this.C0);
            nr2 nr2Var2 = this.F0;
            if (!nr2Var2.f) {
                try {
                    if (nr2Var2.b == null) {
                        SensorManager sensorManager2 = (SensorManager) org.telegram.messenger.a.b.getSystemService("sensor");
                        nr2Var2.b = sensorManager2;
                        if (sensorManager2 != null) {
                            Sensor defaultSensor = sensorManager2.getDefaultSensor(11);
                            nr2Var2.c = defaultSensor;
                            if (defaultSensor == null) {
                                nr2Var2.d = nr2Var2.b.getDefaultSensor(1);
                                nr2Var2.e = nr2Var2.b.getDefaultSensor(2);
                            }
                        } else {
                            return;
                        }
                    }
                    Sensor sensor = nr2Var2.c;
                    if (sensor != null) {
                        nr2Var2.b.registerListener(nr2Var2, sensor, 1);
                    } else {
                        Sensor sensor2 = nr2Var2.d;
                        if (sensor2 != null && nr2Var2.e != null) {
                            nr2Var2.b.registerListener(nr2Var2, sensor2, 1);
                            nr2Var2.b.registerListener(nr2Var2, nr2Var2.e, 1);
                        } else {
                            return;
                        }
                    }
                    nr2Var2.f = true;
                    nr2Var2.L = 0L;
                } catch (Exception e2) {
                    ug4.g(e2, true);
                }
            }
        }
    }

    public final void T0() {
        if (this.B0 && !this.n0) {
            if (this.J0 == null) {
                fq5 onCreateLocationRequest = ((cl2) org.telegram.messenger.a.i()).onCreateLocationRequest();
                this.I0 = onCreateLocationRequest;
                ((g85) onCreateLocationRequest).c();
                ((g85) this.I0).b();
                ((g85) this.I0).a();
                this.J0 = new uj6(this, (byte) 2);
            }
            try {
                ((cl2) org.telegram.messenger.a.i()).requestLocationUpdates(this.I0, this.J0);
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
    }

    public final void U0() {
        nr2 nr2Var = this.F0;
        if (nr2Var != null && nr2Var.f) {
            nr2Var.f = false;
            nr2Var.x = false;
            try {
                nr2Var.b.unregisterListener(nr2Var);
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
    }

    public final void V0(boolean z) {
        int i;
        int i2;
        FrameLayout.LayoutParams layoutParams;
        int i3;
        ci9 N = this.U.N(0);
        if (N != null) {
            i = (int) N.a.getY();
            i2 = Math.min(i, 0) + this.R0;
            this.e0 = (this.R0 + i) - this.k0;
        } else {
            i = -this.S.getMeasuredHeight();
            this.e0 = -nm.M(41.0f);
            i2 = 0;
        }
        this.U.invalidate();
        if (((FrameLayout.LayoutParams) this.S.getLayoutParams()) != null) {
            mq5 mq5Var = this.K;
            int i4 = 4;
            if (i2 <= 0) {
                if (((p8a) ((vn2) mq5Var).b).getVisibility() == 0) {
                    ((p8a) ((vn2) this.K).b).setVisibility(4);
                    this.S.setVisibility(4);
                }
            } else if (((p8a) ((vn2) mq5Var).b).getVisibility() == 4) {
                ((p8a) ((vn2) this.K).b).setVisibility(0);
                this.S.setVisibility(0);
            }
            this.S.setTranslationY(Math.min(0, i));
            int i5 = -i;
            ((p8a) ((vn2) this.K).b).setTranslationY(Math.max(0, i5 / 2));
            FrameLayout frameLayout = this.a0;
            float f = 48.0f;
            if (frameLayout != null) {
                frameLayout.setTranslationY(-Math.min(0, i));
                float l = Utilities.l((zt6.A(53.0f, i2 - this.k0, nm.M(46.0f) + di0.h(this.mSystemInsets.b)) - nm.M(7.0f)) / nm.M(48.0f));
                FrameLayout frameLayout2 = this.a0;
                frameLayout2.setAlpha(l);
                int i6 = (l > 0.0f ? 1 : (l == 0.0f ? 0 : -1));
                if (i6 > 0) {
                    i3 = 0;
                } else {
                    i3 = 4;
                }
                frameLayout2.setVisibility(i3);
                FrameLayout frameLayout3 = this.b0;
                frameLayout3.setAlpha(l);
                if (i6 > 0) {
                    i4 = 0;
                }
                frameLayout3.setVisibility(i4);
                X0();
            }
            View view = this.X;
            if (view != null) {
                if (view.getTag() != null) {
                    f = 69.0f;
                }
                int M = ((i2 / 2) + (i5 - nm.M(f))) - (this.k0 / 2);
                this.E0 = M;
                view.setTranslationY(M);
            }
            if (!z && (layoutParams = (FrameLayout.LayoutParams) ((p8a) ((vn2) this.K).b).getLayoutParams()) != null && layoutParams.height != x0()) {
                layoutParams.height = x0();
                k85 k85Var = this.I;
                if (k85Var != null) {
                    k85Var.n(nm.M(70.0f), 0, nm.M(70.0f), w0());
                }
                ((p8a) ((vn2) this.K).b).setLayoutParams(layoutParams);
            }
        }
    }

    public final void W0() {
        if (this.x0) {
            boolean z = this.z0;
            ch9 ch9Var = this.V;
            if (z) {
                ch9Var.setEmptyView(null);
                this.e.setVisibility(8);
                this.V.setVisibility(8);
                return;
            }
            ch9Var.setEmptyView(this.e);
            return;
        }
        this.e.setVisibility(8);
    }

    public final void X0() {
        mq5 mq5Var;
        boolean z;
        a6 a6Var;
        es6 es6Var = this.h0;
        if (es6Var != null && (mq5Var = this.K) != null) {
            p8a p8aVar = (p8a) ((vn2) mq5Var).b;
            if (this.g0 == null && this.B0 && !isFinishing() && (a6Var = this.S) != null && a6Var.getVisibility() == 0 && p8aVar.getParent() != null && p8aVar.getVisibility() == 0) {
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

    public final void Y0(boolean z) {
        Location location;
        boolean z2;
        float f;
        int i;
        if (this.I != null && (location = this.C0) != null) {
            nr2 nr2Var = this.F0;
            if (nr2Var != null && nr2Var.K) {
                z2 = true;
            } else {
                z2 = false;
            }
            try {
                j85 j85Var = this.G0;
                int i2 = 2131231659;
                if (j85Var == null) {
                    cf3 cf3Var = (cf3) ((jbi) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                    ((ft6) cf3Var.b).a = new LatLng(this.C0.getLatitude(), this.C0.getLongitude());
                    ft6 ft6Var = (ft6) cf3Var.b;
                    ft6Var.r = true;
                    ft6Var.e = 0.5f;
                    ft6Var.f = 0.5f;
                    if (z2) {
                        i = 2131231660;
                    } else {
                        i = 2131231659;
                    }
                    ft6Var.d = tvg.b(i);
                    this.G0 = this.I.a(cf3Var);
                    this.H0 = z2;
                } else if (z) {
                    double latitude = location.getLatitude();
                    double longitude = this.C0.getLongitude();
                    et6 et6Var = j85Var.a;
                    LatLng latLng = new LatLng(latitude, longitude);
                    et6Var.getClass();
                    try {
                        lni lniVar = (lni) et6Var.a;
                        Parcel R = lniVar.R();
                        smg.b(R, latLng);
                        lniVar.V(R, 3);
                    } catch (RemoteException e) {
                        throw new RuntimeException(e);
                    }
                }
                j85 j85Var2 = this.G0;
                if (j85Var2 != null) {
                    if (z2 != this.H0) {
                        if (z2) {
                            i2 = 2131231660;
                        }
                        j85Var2.a.a(tvg.b(i2));
                        this.H0 = z2;
                    }
                    j85 j85Var3 = this.G0;
                    if (z2) {
                        f = this.F0.J;
                    } else {
                        f = 0.0f;
                    }
                    j85Var3.c(f);
                }
            } catch (Exception e2) {
                ug4.g(e2, true);
            }
        }
    }

    public final void Z0() {
        int i;
        boolean z;
        TLRPC.MessageMedia messageMedia;
        int i2;
        if (this.b == null) {
            return;
        }
        boolean z2 = false;
        if (this.u0) {
            R0(false, true);
            u0();
            return;
        }
        if (getConnectionsManager() != null) {
            i = getConnectionsManager().getCurrentTime();
        } else {
            i = 0;
        }
        ArrayList arrayList = this.r0;
        int size = arrayList.size();
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            TLRPC.Message message = ((gk6) arrayList.get(i4)).b;
            if (message != null && (messageMedia = message.media) != null && ((i2 = messageMedia.period) == Integer.MAX_VALUE || message.date + i2 > i)) {
                i3++;
            }
        }
        if (this.s0.f(getUserConfig().e()) != null) {
            z = true;
        } else {
            z = false;
        }
        if (this.C0 != null && !z) {
            i3++;
        }
        if (i3 >= 2) {
            z2 = true;
        }
        R0(z2, true);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(yle.u6));
        hashSet.add(Integer.valueOf(yle.A6));
        hashSet.add(Integer.valueOf(yle.h5));
        hashSet.add(Integer.valueOf(yle.U6));
        hashSet.add(Integer.valueOf(yle.V6));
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
        hashSet.add(Integer.valueOf(yle.qj));
        hashSet.add(Integer.valueOf(yle.oj));
        hashSet.add(Integer.valueOf(yle.pj));
    }

    @Override
    public final android.view.View createView(android.content.Context r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lk6.createView(android.content.Context):android.view.View");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ck6 ck6Var;
        long E0;
        ck6 ck6Var2;
        if (i == ex7.s) {
            removeSelfFromStack(true);
            return;
        }
        if (i == ex7.E4) {
            this.n0 = false;
            ck6 ck6Var3 = this.T;
            if (ck6Var3 != null) {
                ck6Var3.O(false, false);
            }
            T0();
        } else if (i == ex7.F4) {
            this.n0 = true;
            ck6 ck6Var4 = this.T;
            if (ck6Var4 != null) {
                ck6Var4.O(true, false);
            }
        } else if (i == ex7.M4) {
            ck6 ck6Var5 = this.T;
            if (ck6Var5 != null) {
                ck6Var5.f();
            }
            Z0();
        } else if (i == 1) {
            if (!((Boolean) objArr[2]).booleanValue() && ((Long) objArr[0]).longValue() == this.p0 && this.M0 != null) {
                ArrayList arrayList = (ArrayList) objArr[1];
                boolean z = false;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    dc7 dc7Var = (dc7) arrayList.get(i3);
                    boolean Q3 = dc7Var.Q3();
                    TLRPC.Message message = dc7Var.k;
                    if (Q3) {
                        k0(message);
                        z = true;
                    } else if ((message.action instanceof dfc) && gj3.D(dc7.E0(message))) {
                        this.c.setImageResource(2131232225);
                        ey3 ey3Var = this.O;
                        if (ey3Var != null) {
                            ey3Var.B();
                            this.O = null;
                        }
                    }
                }
                if (z && (ck6Var2 = this.T) != null) {
                    ck6Var2.N(this.r0);
                }
            }
        } else if (i == ex7.o0) {
            long longValue = ((Long) objArr[0]).longValue();
            if (longValue == this.p0 && this.M0 != null) {
                ArrayList arrayList2 = (ArrayList) objArr[1];
                boolean z2 = false;
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    dc7 dc7Var2 = (dc7) arrayList2.get(i4);
                    if (dc7Var2.Q3()) {
                        TLRPC.Message message2 = dc7Var2.k;
                        ukc ukcVar = message2.from_id;
                        if (ukcVar != null) {
                            E0 = dc7.G1(ukcVar);
                        } else {
                            E0 = dc7.E0(message2);
                        }
                        gk6 gk6Var = (gk6) this.s0.f(E0);
                        if (gk6Var != null) {
                            yk6 h = getLocationController().h(longValue);
                            if (h == null || h.b != dc7Var2.j1()) {
                                TLRPC.Message message3 = dc7Var2.k;
                                gk6Var.b = message3;
                                k3c k3cVar = message3.media.geo;
                                pq5 pq5Var = new pq5(k3cVar.lat, k3cVar._long);
                                gk6Var.e.b(pq5Var);
                                if (this.t0 == gk6Var.a) {
                                    this.I.b(((jbi) org.telegram.messenger.a.j()).newCameraUpdateLatLng(gk6Var.e.a()));
                                }
                                j85 j85Var = gk6Var.f;
                                if (j85Var != null) {
                                    j85Var.a();
                                    gk6Var.f.b(pq5Var);
                                    int i5 = dc7Var2.k.media.heading;
                                    if (i5 != 0) {
                                        gk6Var.f.c(i5);
                                        if (!gk6Var.g) {
                                            gk6Var.f.a.a(tvg.b(2131231660));
                                            gk6Var.g = true;
                                        }
                                    } else if (gk6Var.g) {
                                        gk6Var.f.c(0.0f);
                                        gk6Var.f.a.a(tvg.b(2131231659));
                                        gk6Var.g = false;
                                    }
                                }
                            }
                            z2 = true;
                        }
                    }
                }
                if (z2 && (ck6Var = this.T) != null) {
                    ck6Var.f();
                    i79 i79Var = this.R;
                    if (i79Var != null) {
                        i79Var.c(true);
                    }
                }
                if (z2) {
                    Z0();
                }
            }
        }
    }

    @Override
    public final boolean finishFragment(boolean z) {
        if (I0()) {
            return false;
        }
        return super.finishFragment(z);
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
            arrayList.add(new cne(undoViewArr[i], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.oj));
            i++;
        }
        arrayList.add(new cne(this.U, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.b5));
        nva nvaVar = this.r;
        if (nvaVar != null) {
            editTextBoldCursor = nvaVar.getSearchField();
        } else {
            editTextBoldCursor = null;
        }
        arrayList.add(new cne(editTextBoldCursor, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.d5));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.bj));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.cj));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.hj));
        arrayList.add(new cne(this.U, 393216, new Class[]{yea.class}, new String[]{"imageView"}, (Drawable[]) null, (bne) null, yle.Wi));
        arrayList.add(new cne(this.U, 393216, new Class[]{yea.class}, new String[]{"imageView"}, (Drawable[]) null, (bne) null, yle.Zi));
        arrayList.add(new cne(this.U, 393248, new Class[]{yea.class}, new String[]{"imageView"}, (Drawable[]) null, (bne) null, yle.Vi));
        arrayList.add(new cne(this.U, 393248, new Class[]{yea.class}, new String[]{"imageView"}, (Drawable[]) null, (bne) null, yle.Yi));
        arrayList.add(new cne(this.U, 196608, new Class[]{al6.class}, new String[]{"frameLayout"}, (Drawable[]) null, (bne) null, yle.zi));
        return arrayList;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (so2.h(getThemedColor(yle.X5)) > 0.699999988079071d) {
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

    public final gk6 k0(TLRPC.Message message) {
        gk6 gk6Var;
        k3c k3cVar = message.media.geo;
        double d = k3cVar.lat;
        double d2 = k3cVar._long;
        long G1 = dc7.G1(message.from_id);
        sp6 sp6Var = this.s0;
        gk6 gk6Var2 = (gk6) sp6Var.f(G1);
        if (gk6Var2 == null) {
            ?? obj = new Object();
            obj.b = message;
            if (message.from_id instanceof llc) {
                obj.c = getMessagesController().b2(Long.valueOf(obj.b.from_id.user_id));
                obj.a = obj.b.from_id.user_id;
            } else {
                long E0 = dc7.E0(message);
                if (gj3.D(E0)) {
                    obj.c = getMessagesController().b2(Long.valueOf(E0));
                } else {
                    obj.d = getMessagesController().O0(Long.valueOf(-E0));
                }
                obj.a = E0;
            }
            P0(obj);
            try {
                cf3 cf3Var = (cf3) ((jbi) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                ft6 ft6Var = (ft6) cf3Var.b;
                ((ft6) cf3Var.b).a = new LatLng(d, d2);
                Bitmap q0 = q0(obj);
                gk6Var = obj;
                if (q0 != null) {
                    ft6Var.d = tvg.a(q0);
                    ft6Var.e = 0.5f;
                    ft6Var.f = 0.8010882f;
                    obj.e = this.I.a(cf3Var);
                    if (!faf.D(obj.c)) {
                        cf3 cf3Var2 = (cf3) ((jbi) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                        ((ft6) cf3Var2.b).a = new LatLng(d, d2);
                        ft6 ft6Var2 = (ft6) cf3Var2.b;
                        ft6Var2.r = true;
                        ft6Var2.e = 0.5f;
                        ft6Var2.f = 0.5f;
                        j85 a = this.I.a(cf3Var2);
                        obj.f = a;
                        int i = message.media.heading;
                        if (i != 0) {
                            a.c(i);
                            obj.f.a.a(tvg.b(2131231660));
                            obj.g = true;
                        } else {
                            a.c(0.0f);
                            obj.f.a.a(tvg.b(2131231659));
                            obj.g = false;
                        }
                    }
                    this.r0.add(obj);
                    sp6Var.k(obj.a, obj);
                    yk6 h = getLocationController().h(this.p0);
                    int i2 = (obj.a > getUserConfig().e() ? 1 : (obj.a == getUserConfig().e() ? 0 : -1));
                    gk6Var = obj;
                    gk6Var = obj;
                    if (i2 == 0 && h != null) {
                        int i3 = obj.b.id;
                        gk6Var = obj;
                        if (i3 == h.b) {
                            Location location = this.C0;
                            gk6Var = obj;
                            if (location != null) {
                                double latitude = location.getLatitude();
                                double longitude = this.C0.getLongitude();
                                et6 et6Var = obj.e.a;
                                LatLng latLng = new LatLng(latitude, longitude);
                                et6Var.getClass();
                                try {
                                    lni lniVar = (lni) et6Var.a;
                                    Parcel R = lniVar.R();
                                    smg.b(R, latLng);
                                    lniVar.V(R, 3);
                                    gk6Var = obj;
                                } catch (RemoteException e) {
                                    throw new RuntimeException(e);
                                }
                            }
                        }
                    }
                }
            } catch (Exception e2) {
                ug4.g(e2, true);
                gk6Var = obj;
            }
        } else {
            gk6Var2.b = message;
            et6 et6Var2 = gk6Var2.e.a;
            LatLng latLng2 = new LatLng(d, d2);
            et6Var2.getClass();
            try {
                lni lniVar2 = (lni) et6Var2.a;
                Parcel R2 = lniVar2.R();
                smg.b(R2, latLng2);
                lniVar2.V(R2, 3);
                int i4 = (this.t0 > gk6Var2.a ? 1 : (this.t0 == gk6Var2.a ? 0 : -1));
                gk6Var = gk6Var2;
                if (i4 == 0) {
                    this.I.b(((jbi) org.telegram.messenger.a.j()).newCameraUpdateLatLng(gk6Var2.e.a()));
                    gk6Var = gk6Var2;
                }
            } catch (RemoteException e3) {
                i3g.k(e3);
                return null;
            }
        }
        i79 i79Var = this.R;
        if (i79Var != null) {
            i79Var.c(true);
        }
        Z0();
        return gk6Var;
    }

    public final void l0() {
        if (this.fragmentView != null && this.U != null) {
            ex5 ex5Var = this.mSystemInsets;
            int i = ex5Var.b;
            int i2 = ex5Var.d;
            FrameLayout frameLayout = this.a0;
            if (frameLayout != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
                int h = di0.h(i) - nm.M(6.0f);
                if (layoutParams.topMargin != h) {
                    layoutParams.topMargin = h;
                    this.a0.requestLayout();
                }
            }
            this.U.setClipToPadding(false);
            this.U.setPadding(0, 0, 0, i2);
            ch9 ch9Var = this.V;
            if (ch9Var != null) {
                ch9Var.setClipToPadding(false);
                di0.i(this.V, i, i2, a.getCurrentActionBarHeight(), 0);
            }
            if (this.fragmentView.getMeasuredHeight() > 0) {
                v0(false);
            }
        }
    }

    public final void m0(Canvas canvas, RectF rectF) {
        Canvas canvas2;
        p8a p8aVar;
        int i = yle.b5;
        int themedColor = getThemedColor(i);
        Paint paint = this.j0;
        paint.setColor(themedColor);
        canvas.drawRect(rectF, paint);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        ch9 ch9Var = this.V;
        if (ch9Var != null && ch9Var.getVisibility() == 0) {
            ch9 ch9Var2 = this.V;
            vm0.a(ch9Var2, canvas, rectF, ch9Var2, viewGroup);
            return;
        }
        if (this.S.getVisibility() == 0) {
            canvas.save();
            canvas.translate(this.S.getX(), this.S.getY());
            canvas.clipRect(0.0f, 0.0f, this.S.getWidth(), viewGroup.getHeight() - this.S.getY());
            Drawable background = this.S.getBackground();
            if (background != null) {
                background.draw(canvas);
            }
            mq5 mq5Var = this.K;
            if (mq5Var != null) {
                p8aVar = (p8a) ((vn2) mq5Var).b;
            } else {
                p8aVar = null;
            }
            if (p8aVar != null && p8aVar.getParent() == this.S && p8aVar.getVisibility() == 0 && p8aVar.getAlpha() > 0.0f) {
                TextureView textureView = this.g0;
                RectF rectF2 = this.i0;
                if (textureView != null && textureView.isAttachedToWindow() && tjf.c(this.g0, this.S, rectF2)) {
                    if (p8aVar.getAlpha() < 1.0f) {
                        canvas.saveLayerAlpha(rectF2, (int) (p8aVar.getAlpha() * 255.0f));
                    } else {
                        canvas.save();
                    }
                    canvas.translate(rectF2.left, rectF2.top);
                    this.g0.draw(canvas);
                    canvas.restore();
                } else if (this.h0 != null) {
                    rectF2.set(p8aVar.getX(), p8aVar.getY(), p8aVar.getX() + p8aVar.getWidth(), p8aVar.getY() + p8aVar.getHeight());
                    this.h0.a(canvas, rectF2, p8aVar.getAlpha());
                }
            }
            View view = this.X;
            if (view != null && view.getParent() != null && view.getVisibility() == 0 && view.getAlpha() > 0.0f) {
                canvas.save();
                canvas.translate(view.getX(), view.getY());
                view.draw(canvas);
                canvas.restore();
            }
            canvas.restore();
        }
        if (this.U.getVisibility() == 0) {
            int M = nm.M(22.0f) + a.getCurrentActionBarHeight() + this.mSystemInsets.b;
            float f = M;
            if (rectF.top >= f) {
                return;
            }
            canvas.save();
            canvas.clipRect(0.0f, Math.min(rectF.top, f), viewGroup.getWidth(), f);
            if (this.e0 < M) {
                paint.setColor(getThemedColor(i));
                paint.setAlpha(205);
                canvas2 = canvas;
                canvas2.drawRect(0.0f, Math.max(this.e0, rectF.top), viewGroup.getWidth(), f, paint);
            } else {
                canvas2 = canvas;
            }
            ov ovVar = this.U;
            vm0.a(ovVar, canvas2, rectF, ovVar, viewGroup);
            canvas2.restore();
        }
    }

    public final void n0() {
        int i;
        in0 in0Var = this.c0;
        if (in0Var != null) {
            in0Var.updateColors();
        }
        ov ovVar = this.U;
        if (ovVar != null) {
            ovVar.invalidate();
        }
        if (this.I != null) {
            if (nm.B(getThemedColor(yle.X5)) < 0.721f) {
                i = 2131624104;
            } else {
                i = 0;
            }
            boolean z = this.l0;
            if (i != 0) {
                if (!z) {
                    this.l0 = true;
                    this.I.i(((jbi) org.telegram.messenger.a.j()).loadRawResourceStyle(org.telegram.messenger.a.b, i));
                    ey3 ey3Var = this.O;
                    if (ey3Var != null) {
                        ey3Var.J(-1);
                        this.O.E(553648127);
                    }
                }
            } else if (z) {
                this.l0 = false;
                this.I.i(null);
                ey3 ey3Var2 = this.O;
                if (ey3Var2 != null) {
                    ey3Var2.J(-16777216);
                    this.O.E(536870912);
                }
            }
            L0();
        }
    }

    public final boolean o0() {
        if (r0()) {
            return false;
        }
        if (getParentActivity().getPackageManager().hasSystemFeature("android.hardware.location.gps")) {
            try {
                if (!((LocationManager) org.telegram.messenger.a.b.getSystemService("location")).isProviderEnabled("gps")) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    int i = yle.F5;
                    alertDialog$Builder.l(2131624140, 72, getThemedColor(i), null);
                    alertDialog$Builder.m(i, getResourceProvider());
                    alertDialog$Builder.a.X = fj6.M0(2131749189, null);
                    alertDialog$Builder.j(fj6.M0(2131751729, null), new uj6(this, (byte) 5));
                    alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                    showDialog(alertDialog$Builder.a);
                    return false;
                }
            } catch (Exception e) {
                ug4.g(e, true);
                return true;
            }
        }
        return true;
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        i79 i79Var = this.R;
        if (i79Var != null) {
            if (z) {
                i79Var.a();
                return false;
            }
        } else {
            mq5 mq5Var = this.K;
            if (mq5Var != null && ((GLSurfaceView) ((vn2) mq5Var).f) != null && !this.M) {
                if (z) {
                    I0();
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
        getNotificationCenter().b(this, ex7.s);
        ex7.e().b(this, ex7.E4);
        ex7.e().b(this, ex7.F4);
        ex7.e().b(this, ex7.M4);
        dc7 dc7Var = this.M0;
        if (dc7Var != null && dc7Var.Q3()) {
            getNotificationCenter().b(this, 1);
            getNotificationCenter().b(this, ex7.o0);
        }
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        es6 es6Var = this.h0;
        if (es6Var != null) {
            es6Var.i = true;
            es6Var.g = false;
            es6Var.f();
            es6Var.d = null;
            es6Var.e = null;
            es6Var.f = null;
        }
        ex7.e().n(this, ex7.E4);
        ex7.e().n(this, ex7.F4);
        ex7.e().n(this, ex7.M4);
        getNotificationCenter().n(this, ex7.s);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, ex7.o0);
        U0();
        if (this.J0 != null) {
            try {
                ((cl2) org.telegram.messenger.a.i()).removeLocationUpdates(this.J0);
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
        this.F0 = null;
        this.G0 = null;
        try {
            mq5 mq5Var = this.K;
            if (mq5Var != null) {
                ((vn2) mq5Var).A();
            }
        } catch (Exception e2) {
            ug4.g(e2, true);
        }
        UndoView undoView = this.x[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        ck6 ck6Var = this.T;
        if (ck6Var != null) {
            ck6Var.F();
        }
        y52 y52Var = this.W;
        if (y52Var != null) {
            y52Var.F();
        }
        vj6 vj6Var = this.T0;
        if (vj6Var != null) {
            nm.r(vj6Var);
            this.T0 = null;
        }
        ArrayList arrayList = this.r0;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            gk6 gk6Var = (gk6) arrayList.get(i);
            ImageReceiver imageReceiver = gk6Var.h;
            if (imageReceiver != null) {
                imageReceiver.J();
                gk6Var.h = null;
            }
        }
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        l0();
    }

    @Override
    public final void onLowMemory() {
        sbg sbgVar;
        super.onLowMemory();
        mq5 mq5Var = this.K;
        if (mq5Var != null && this.A0 && (sbgVar = (sbg) ((us2) ((p8a) ((vn2) mq5Var).b).b).a) != null) {
            try {
                e2i e2iVar = (e2i) sbgVar.c;
                e2iVar.V(e2iVar.R(), 6);
            } catch (RemoteException e) {
                i3g.k(e);
            }
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        mq5 mq5Var = this.K;
        if (mq5Var != null && this.A0) {
            try {
                ((vn2) mq5Var).C();
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
        UndoView undoView = this.x[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        this.B0 = false;
        U0();
        if (this.J0 != null) {
            try {
                ((cl2) org.telegram.messenger.a.i()).removeLocationUpdates(this.J0);
            } catch (Exception e2) {
                ug4.g(e2, true);
            }
        }
        X0();
    }

    @Override
    public final void onResume() {
        Activity parentActivity;
        super.onResume();
        nm.a3(getParentActivity(), this.classGuid);
        nm.C2(getParentActivity(), this.classGuid);
        mq5 mq5Var = this.K;
        if (mq5Var != null && this.A0) {
            try {
                ((vn2) mq5Var).D();
            } catch (Throwable th) {
                ug4.g(th, true);
            }
        }
        this.B0 = true;
        S0();
        T0();
        L0();
        v0(true);
        if (r0()) {
            this.w0 = false;
        } else if (this.w0 && (parentActivity = getParentActivity()) != null) {
            this.w0 = false;
            if (parentActivity.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                parentActivity.requestPermissions(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, 2);
            }
        }
        vj6 vj6Var = this.T0;
        if (vj6Var != null) {
            nm.r(vj6Var);
            nm.i3(this.T0, 5000L);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            n0();
        } catch (Exception e) {
            ug4.g(e, true);
        }
        try {
            nva nvaVar = this.r;
            if (nvaVar != null && nvaVar.getSearchField() != null) {
                this.r.getSearchField().setCursorColor(getThemedColor(yle.d5));
            }
        } catch (Exception e2) {
            ug4.g(e2, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && !z2) {
            try {
                if (((p8a) ((vn2) this.K).b).getParent() instanceof ViewGroup) {
                    ((ViewGroup) ((p8a) ((vn2) this.K).b).getParent()).removeView((p8a) ((vn2) this.K).b);
                }
            } catch (Exception unused) {
            }
            a6 a6Var = this.S;
            if (a6Var != null) {
                a6Var.addView((p8a) ((vn2) this.K).b, 0, euh.e(-1, x0(), 51));
                V0(false);
                G0();
                L0();
                return;
            }
            View view = this.fragmentView;
            if (view != null) {
                ((FrameLayout) view).addView((p8a) ((vn2) this.K).b, 0, euh.e(-1, -1, 51));
            }
        }
    }

    public final void p0(int i) {
        c2i i5gVar;
        if (this.I == null) {
            return;
        }
        List<tq5> asList = Arrays.asList(new tq5[]{new Object(), new Object()});
        iq5 onCreateCircleOptions = ((jbi) org.telegram.messenger.a.j()).onCreateCircleOptions();
        double latitude = this.C0.getLatitude();
        double longitude = this.C0.getLongitude();
        uj2 uj2Var = (uj2) ((zd3) onCreateCircleOptions).b;
        LatLng latLng = new LatLng(latitude, longitude);
        uj2Var.getClass();
        uj2Var.a = latLng;
        double d = i;
        uj2 uj2Var2 = (uj2) ((zd3) onCreateCircleOptions).b;
        uj2Var2.b = d;
        if (A0()) {
            uj2Var2.d = -1771658281;
            uj2Var2.e = 476488663;
        } else {
            uj2Var2.d = -1774024971;
            uj2Var2.e = 474121973;
        }
        ArrayList arrayList = new ArrayList();
        for (tq5 tq5Var : asList) {
            if (tq5Var instanceof sq5) {
                arrayList.add(new z73(20.0f, (byte) 1));
            } else if (tq5Var instanceof rq5) {
                arrayList.add(new z73(20.0f, (byte) 0));
            }
        }
        uj2Var2.r = arrayList;
        uj2Var2.c = 2.0f;
        k85 k85Var = this.I;
        kf4 kf4Var = k85Var.a;
        kf4Var.getClass();
        try {
            ybh ybhVar = (ybh) kf4Var.b;
            Parcel R = ybhVar.R();
            smg.b(R, uj2Var2);
            Parcel Q = ybhVar.Q(R, 35);
            IBinder readStrongBinder = Q.readStrongBinder();
            int i2 = txh.b;
            if (readStrongBinder == null) {
                i5gVar = 0;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.ICircleDelegate");
                if (queryLocalInterface instanceof c2i) {
                    i5gVar = (c2i) queryLocalInterface;
                } else {
                    i5gVar = new i5g(readStrongBinder, "com.google.android.gms.maps.model.internal.ICircleDelegate", (byte) 6);
                }
            }
            Q.recycle();
            sj2 sj2Var = new sj2(i5gVar);
            ey3 ey3Var = new ey3(k85Var, sj2Var, false, (byte) 10);
            k85Var.c.put(sj2Var, ey3Var);
            this.O = ey3Var;
        } catch (RemoteException e) {
            i3g.k(e);
        }
    }

    public final Bitmap q0(gk6 gk6Var) {
        Bitmap bitmap;
        Bitmap bitmap2 = null;
        try {
            Bitmap createBitmap = Bitmap.createBitmap(nm.M(62.0f), nm.M(85.0f), Bitmap.Config.ARGB_8888);
            try {
                createBitmap.eraseColor(0);
                Canvas canvas = new Canvas(createBitmap);
                Drawable drawable = org.telegram.messenger.a.b.getResources().getDrawable(2131231661);
                drawable.setBounds(0, 0, nm.M(62.0f), nm.M(85.0f));
                drawable.draw(canvas);
                Paint paint = new Paint(1);
                RectF rectF = new RectF();
                canvas.save();
                canvas.save();
                sd0 sd0Var = new sd0((ule) null);
                k2d k2dVar = gk6Var.c;
                if (k2dVar != null) {
                    sd0Var.p(k2dVar);
                } else {
                    bxb bxbVar = gk6Var.d;
                    if (bxbVar != null) {
                        sd0Var.o(bxbVar);
                    }
                }
                canvas.translate(nm.M(6.0f), nm.M(6.0f));
                sd0Var.setBounds(0, 0, nm.M(50.0f), nm.M(50.0f));
                sd0Var.draw(canvas);
                canvas.restore();
                ImageReceiver imageReceiver = gk6Var.h;
                if (imageReceiver != null && imageReceiver.B()) {
                    bitmap = gk6Var.h.m();
                } else {
                    bitmap = null;
                }
                if (bitmap != null && !bitmap.isRecycled()) {
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                    Matrix matrix = new Matrix();
                    float M = nm.M(50.0f) / bitmap.getWidth();
                    matrix.postScale(M, M);
                    matrix.postTranslate(nm.M(6.0f), nm.M(6.0f));
                    paint.setShader(bitmapShader);
                    bitmapShader.setLocalMatrix(matrix);
                    rectF.set(nm.M(6.0f), nm.M(6.0f), nm.M(56.0f), nm.M(56.0f));
                    canvas.drawRoundRect(rectF, nm.M(25.0f), nm.M(25.0f), paint);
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
                ug4.g(th, true);
                return bitmap2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public boolean r0() {
        return this instanceof hv1;
    }

    public final void s0(ArrayList arrayList) {
        kq5 kq5Var;
        if (this.q0) {
            kq5Var = ((jbi) org.telegram.messenger.a.j()).onCreateLatLngBoundsBuilder();
        } else {
            kq5Var = null;
        }
        int currentTime = getConnectionsManager().getCurrentTime();
        for (int i = 0; i < arrayList.size(); i++) {
            TLRPC.Message message = (TLRPC.Message) arrayList.get(i);
            int i2 = message.date;
            TLRPC.MessageMedia messageMedia = message.media;
            int i3 = messageMedia.period;
            if (i2 + i3 > currentTime || i3 == Integer.MAX_VALUE) {
                if (kq5Var != null) {
                    k3c k3cVar = messageMedia.geo;
                    ((be3) kq5Var).w(new pq5(k3cVar.lat, k3cVar._long));
                }
                k0(message);
                if (this.c.getVisibility() != 8 && dc7.G1(message.from_id) != getUserConfig().e()) {
                    this.c.setVisibility(0);
                    this.H = true;
                    this.c.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(180L).setListener(new ui4(this, (byte) 24)).start();
                }
            }
        }
        if (kq5Var != null) {
            if (this.q0) {
                this.U.C0(0, nm.M(99.0f), null);
            }
            this.q0 = false;
            this.T.N(this.r0);
            if (this.M0.Q3()) {
                try {
                    be3 be3Var = (be3) kq5Var;
                    pq5 a = be3Var.s().a();
                    pq5 H0 = H0(a, 100.0d, 100.0d);
                    be3Var.w(H0(a, -100.0d, -100.0d));
                    be3Var.w(H0);
                    i85 s = be3Var.s();
                    if (arrayList.size() > 1) {
                        try {
                            hq5 newCameraUpdateLatLngBounds = ((jbi) org.telegram.messenger.a.j()).newCameraUpdateLatLngBounds(s, nm.M(113.0f));
                            this.J = newCameraUpdateLatLngBounds;
                            this.I.h(newCameraUpdateLatLngBounds);
                            this.J = null;
                        } catch (Exception e) {
                            ug4.g(e, true);
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    public final boolean u0() {
        int i;
        boolean z;
        boolean z2;
        boolean z3;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        int i2;
        boolean z4 = false;
        if (this.I != null) {
            ArrayList arrayList = new ArrayList();
            if (getConnectionsManager() != null) {
                i = getConnectionsManager().getCurrentTime();
            } else {
                i = 0;
            }
            ArrayList arrayList2 = this.r0;
            int size = arrayList2.size();
            for (int i3 = 0; i3 < size; i3++) {
                gk6 gk6Var = (gk6) arrayList2.get(i3);
                j85 j85Var = gk6Var.e;
                if (j85Var != null && (message = gk6Var.b) != null && (messageMedia = message.media) != null && ((i2 = messageMedia.period) == Integer.MAX_VALUE || message.date + i2 > i)) {
                    arrayList.add(j85Var.a());
                }
            }
            if (this.s0.f(getUserConfig().e()) != null) {
                z = true;
            } else {
                z = false;
            }
            Location location = this.C0;
            if (location != null && !z) {
                arrayList.add(new pq5(location.getLatitude(), this.C0.getLongitude()));
            }
            if (arrayList.size() >= 2) {
                try {
                    kq5 onCreateLatLngBoundsBuilder = ((jbi) org.telegram.messenger.a.j()).onCreateLatLngBoundsBuilder();
                    int size2 = arrayList.size();
                    double d = -1.7976931348623157E308d;
                    int i4 = 0;
                    double d2 = Double.MAX_VALUE;
                    double d3 = Double.MAX_VALUE;
                    double d4 = -1.7976931348623157E308d;
                    while (i4 < size2) {
                        pq5 pq5Var = (pq5) arrayList.get(i4);
                        z2 = z4;
                        try {
                            ((be3) onCreateLatLngBoundsBuilder).w(pq5Var);
                            int i5 = size2;
                            z3 = true;
                            try {
                                double d5 = pq5Var.a;
                                if (d5 < d2) {
                                    d2 = d5;
                                }
                                if (d5 > d) {
                                    d = d5;
                                }
                                double d6 = pq5Var.b;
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
                                ug4.g(e, z3);
                                return z2;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            z3 = true;
                            ug4.g(e, z3);
                            return z2;
                        }
                    }
                    z2 = z4;
                    z3 = true;
                    double d7 = (d2 + d) / 2.0d;
                    double d8 = (d3 + d4) / 2.0d;
                    double radians = Math.toRadians(d4 - d3) * 6366198.0d * Math.cos(Math.toRadians(d7));
                    if (Math.toRadians(d - d2) * 6366198.0d < 30.0d || radians < 30.0d) {
                        be3 be3Var = (be3) onCreateLatLngBoundsBuilder;
                        be3Var.w(new pq5(1.3499999414033853E-4d + d7, d8 + Math.toDegrees(15.0d / (Math.cos(Math.toRadians(d7)) * 6366198.0d))));
                        be3Var.w(new pq5(d7 - 1.3499999414033853E-4d, d8 + Math.toDegrees((-15.0d) / (Math.cos(Math.toRadians(d7)) * 6366198.0d))));
                    }
                    this.I.c(((jbi) org.telegram.messenger.a.j()).newCameraUpdateLatLngBounds(((be3) onCreateLatLngBoundsBuilder).s(), nm.M(60.0f)));
                    return true;
                } catch (Exception e3) {
                    e = e3;
                    z2 = z4;
                }
            }
        }
        return false;
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(boolean z) {
        int i;
        if (this.U != null) {
            int i2 = this.mSystemInsets.d;
            int measuredHeight = this.fragmentView.getMeasuredHeight();
            if (measuredHeight != 0) {
                byte b = this.Q0;
                if (b == 6) {
                    this.R0 = zt6.A(66.0f, measuredHeight, i2);
                } else if (b == 2) {
                    this.R0 = zt6.A(73.0f, measuredHeight, i2);
                } else {
                    this.R0 = zt6.A(66.0f, measuredHeight, i2);
                }
                ek6 ek6Var = this.U0;
                if (ek6Var != null && ek6Var.Y(8) > 0) {
                    this.R0 -= nm.M(200.0f);
                }
                this.f0 = nm.M(100.0f) + (measuredHeight - this.R0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.S.getLayoutParams();
                layoutParams.height = nm.M(29.0f) + this.R0;
                this.S.setLayoutParams(layoutParams);
                this.T.P(this.R0);
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ((p8a) ((vn2) this.K).b).getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = x0();
                    k85 k85Var = this.I;
                    if (k85Var != null) {
                        k85Var.n(nm.M(70.0f), 0, nm.M(70.0f), w0());
                    }
                    ((p8a) ((vn2) this.K).b).setLayoutParams(layoutParams2);
                }
                this.T.f();
                if (z) {
                    if (b == 3) {
                        i = 73;
                    } else if (b != 1 && b != 2) {
                        i = 0;
                    } else {
                        i = 66;
                    }
                    this.Y.g1(0, -nm.M(i));
                    V0(false);
                    this.U.post(new jx1(this, i, (byte) 3));
                    return;
                }
                V0(false);
            }
        }
    }

    public final int w0() {
        return nm.M(10.0f) + this.k0 + this.f0;
    }

    public final int x0() {
        return nm.M(10.0f) + this.R0 + this.f0;
    }

    public final boolean y0() {
        ArrayList arrayList = (ArrayList) getLocationController().c.f(dc7.E0(this.M0.k));
        if (arrayList != null && arrayList.isEmpty()) {
            s0(arrayList);
        } else {
            arrayList = null;
        }
        if (gj3.y(this.p0)) {
            bxb O0 = getMessagesController().O0(Long.valueOf(-this.p0));
            if (qe2.T(O0) && !O0.megagroup) {
                return false;
            }
        }
        ?? tLMethod = new TLMethod();
        long E0 = dc7.E0(this.M0.k);
        tLMethod.peer = getMessagesController().n1(E0);
        tLMethod.limit = 100;
        getConnectionsManager().sendRequest(tLMethod, new ww2(this, E0, (byte) 2));
        if (arrayList != null) {
            return true;
        }
        return false;
    }

    public final UndoView z0() {
        UndoView[] undoViewArr = this.x;
        if (undoViewArr[0].getVisibility() == 0) {
            UndoView undoView = undoViewArr[0];
            undoViewArr[0] = undoViewArr[1];
            undoViewArr[1] = undoView;
            undoView.d(2, true);
            this.S.removeView(undoViewArr[0]);
            this.S.addView(undoViewArr[0]);
        }
        return undoViewArr[0];
    }
}
