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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.UndoView;
public class vg6 extends e implements ss7 {
    public boolean A0;
    public boolean B0;
    public Location C0;
    public Location D0;
    public int E0;
    public xp2 F0;
    public o55 G0;
    public boolean H;
    public boolean H0;
    public p55 I;
    public zm5 I0;
    public bn5 J;
    public gg6 J0;
    public gn5 K;
    public ypb K0;
    public bn5 L;
    public ypb L0;
    public boolean M;
    public z77 M0;
    public float N;
    public boolean N0;
    public oj3 O;
    public boolean O0;
    public double P;
    public rg6 P0;
    public boolean Q;
    public final byte Q0;
    public a29 R;
    public int R0;
    public c6 S;
    public pg6 S0;
    public ng6 T;
    public hg6 T0;
    public pv U;
    public og6 U0;
    public rb9 V;
    public qa5 V0;
    public u42 W;
    public r9c W0;
    public View X;
    public boolean X0;
    public l86 Y;
    public boolean Y0;
    public woa Z;
    public Boolean Z0;
    public ImageView a;
    public FrameLayout a0;
    public TextView b;
    public FrameLayout b0;
    public ImageView c;
    public cn0 c0;
    public woa d;
    public final RectF d0;
    public LinearLayout e;
    public int e0;
    public ImageView f;
    public int f0;
    public TextureView g0;
    public TextView h;
    public lo6 h0;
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
    public woa r;
    public final ArrayList r0;
    public wj5 s;
    public final bm6 s0;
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

    public vg6(int i) {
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
        this.s0 = new bm6();
        this.t0 = -1L;
        this.w0 = true;
        this.R0 = (pm.q.x - a.getCurrentActionBarHeight()) - pm.M(66.0f);
        this.Y0 = true;
        this.Q0 = i;
        pm.b0();
    }

    public static jn5 H0(jn5 jn5Var, double d, double d2) {
        double d3 = jn5Var.a;
        return new jn5(d3 + Math.toDegrees(d / 6366198.0d), jn5Var.b + Math.toDegrees(d2 / (Math.cos(Math.toRadians(d3)) * 6366198.0d)));
    }

    public static View s0(View view, Class cls) {
        if (cls.isInstance(view)) {
            return (View) cls.cast(view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                View s0 = s0(viewGroup.getChildAt(i), cls);
                if (s0 != null) {
                    return s0;
                }
            }
            return null;
        }
        return null;
    }

    public final void A0(int i) {
        float e;
        float f;
        mgc H = this.W.H(i);
        if (H != null && H.icon != null && this.I != null) {
            this.N0 = true;
            this.simpleActionBar.y(true);
            boolean equals = "pin".equals(H.icon);
            p55 p55Var = this.I;
            if (equals) {
                e = p55Var.e();
                f = 4.0f;
            } else {
                e = p55Var.e();
                f = 9.0f;
            }
            float f2 = e - f;
            p55 p55Var2 = this.I;
            IMapsProvider j = org.telegram.messenger.a.j();
            lyb lybVar = H.geo;
            p55Var2.b(((wii) j).newCameraUpdateLatLngZoom(new jn5(lybVar.lat, lybVar._long), f2));
            Location location = this.D0;
            if (location != null) {
                location.setLatitude(H.geo.lat);
                this.D0.setLongitude(H.geo._long);
            }
            this.T.L(this.D0);
        }
    }

    public final void B0() {
        hg6 hg6Var;
        getLocationController().j(this.p0);
        if (!this.isPaused && (hg6Var = this.T0) != null) {
            pm.i3(hg6Var, 5000L);
        }
    }

    public final void C0() {
        this.glassEngine.g();
    }

    public final void D0(int i, s8d s8dVar, boolean z) {
        int i2;
        fac facVar;
        mfc mfcVar;
        if (z) {
            hh6 h = getLocationController().h(this.p0);
            if (h != null) {
                y8e y8eVar = new y8e();
                y8eVar.peer = getMessagesController().n1(h.a);
                y8eVar.id = h.b;
                w2c w2cVar = new w2c((byte) 1);
                y8eVar.media = w2cVar;
                w2cVar.stopped = false;
                w2cVar.geo_point = new b2c((byte) 0);
                Location location = ih6.f(this.currentAccount).s;
                y8eVar.media.geo_point.lat = pm.c0(location.getLatitude());
                y8eVar.media.geo_point._long = pm.c0(location.getLongitude());
                y8eVar.media.geo_point.accuracy_radius = (int) location.getAccuracy();
                v2c v2cVar = y8eVar.media;
                a2c a2cVar = v2cVar.geo_point;
                if (a2cVar.accuracy_radius != 0) {
                    a2cVar.flags |= 1;
                }
                int i3 = h.g;
                int i4 = h.f;
                if (i3 != i4) {
                    v2cVar.proximity_notification_radius = i4;
                    v2cVar.flags |= 8;
                }
                v2cVar.heading = ih6.e(location);
                v2c v2cVar2 = y8eVar.media;
                int i5 = v2cVar2.flags;
                v2cVar2.flags = i5 | 4;
                int i6 = Integer.MAX_VALUE;
                if (i == Integer.MAX_VALUE) {
                    i2 = Integer.MAX_VALUE;
                } else {
                    i2 = h.d + i;
                }
                h.d = i2;
                v2cVar2.period = i2;
                if (i != Integer.MAX_VALUE) {
                    i6 = h.c + i;
                }
                h.c = i6;
                v2cVar2.flags = i5 | 6;
                z77 z77Var = h.h;
                if (z77Var != null && (facVar = z77Var.k) != null && (mfcVar = facVar.media) != null) {
                    mfcVar.period = i2;
                    getMessagesStorage().x1(h.h.k, null, null, true);
                }
                getConnectionsManager().sendRequest(y8eVar, null);
                ws7.e().k(ws7.M4, new Object[0]);
                return;
            }
            return;
        }
        Q0(i, 0, s8dVar);
    }

    public final void E0() {
        this.glassEngine.g();
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
    }

    public final void F0() {
        SharedPreferences g1;
        int i;
        ImageView imageView = this.c;
        if (imageView != null && imageView.getVisibility() == 0 && !this.H && (i = (g1 = gg7.g1()).getInt("proximityhint", 0)) < 3) {
            g1.edit().putInt("proximityhint", i + 1).commit();
            if (nth.D(this.p0)) {
                this.s.v(rf6.a0("ProximityTooltioUser", null, 2131746143, iif.k(getMessagesController().b2(Long.valueOf(this.p0)), true)));
            } else {
                this.s.v(rf6.M0(2131746144, null));
            }
            this.s.y();
        }
    }

    public final boolean I0() {
        GLSurfaceView gLSurfaceView;
        gn5 gn5Var = this.K;
        if (gn5Var != null && (gLSurfaceView = (GLSurfaceView) ((hm2) gn5Var).f) != null && !this.M) {
            gLSurfaceView.queueEvent(new b36(this, gLSurfaceView, (byte) 25));
            return true;
        }
        return false;
    }

    public final void J0(qg6 qg6Var) {
        double d;
        double d2;
        fac facVar;
        if (qg6Var != null && (facVar = qg6Var.b) != null) {
            lyb lybVar = facVar.media.geo;
            d = lybVar.lat;
            d2 = lybVar._long;
        } else {
            z77 z77Var = this.M0;
            if (z77Var != null) {
                lyb lybVar2 = z77Var.k.media.geo;
                d = lybVar2.lat;
                d2 = lybVar2._long;
            } else {
                lyb lybVar3 = this.K0.geo_point;
                d = lybVar3.lat;
                d2 = lybVar3._long;
            }
        }
        boolean z = n21.a;
        org.telegram.messenger.a.q();
        if (this.C0 != null) {
            try {
                getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(Locale.US, "http://maps.google.com/maps?saddr=%f,%f&daddr=%f,%f", Double.valueOf(this.C0.getLatitude()), Double.valueOf(this.C0.getLongitude()), Double.valueOf(d), Double.valueOf(d2)))));
                return;
            } catch (Exception e) {
                qe4.g(e, true);
                return;
            }
        }
        try {
            getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(Locale.US, "http://maps.google.com/maps?saddr=&daddr=%f,%f", Double.valueOf(d), Double.valueOf(d2)))));
        } catch (Exception e2) {
            qe4.g(e2, true);
        }
    }

    public final void K0(final boolean z) {
        final s8d s8dVar;
        if (this.P0 != null && !q0() && getParentActivity() != null && this.C0 != null && n0()) {
            if (nth.D(this.p0)) {
                s8dVar = getMessagesController().b2(Long.valueOf(this.p0));
            } else {
                s8dVar = null;
            }
            showDialog(sk.B(getParentActivity(), z, s8dVar, new pi7() {
                @Override
                public final void a(int i) {
                    boolean z2 = z;
                    vg6.this.D0(i, s8dVar, z2);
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
                o2a o2aVar = (o2a) ((hm2) this.K).b;
                TextureView textureView2 = (TextureView) s0(o2aVar, TextureView.class);
                this.g0 = textureView2;
                lo6 lo6Var = this.h0;
                if (textureView2 == null) {
                    surfaceView2 = (SurfaceView) s0(o2aVar, SurfaceView.class);
                } else {
                    surfaceView2 = null;
                }
                if (lo6Var.d != surfaceView2) {
                    lo6Var.d = surfaceView2;
                    lo6Var.c();
                }
                TextureView textureView3 = this.g0;
                if (textureView3 != null) {
                    TextureView.SurfaceTextureListener surfaceTextureListener = textureView3.getSurfaceTextureListener();
                    if (!(surfaceTextureListener instanceof sg6)) {
                        this.g0.setSurfaceTextureListener(new sg6(this, surfaceTextureListener));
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
            if (!(surfaceTextureListener2 instanceof sg6)) {
                this.g0.setSurfaceTextureListener(new sg6(this, surfaceTextureListener2));
            }
        }
    }

    public final void M0(Location location) {
        if (location == null) {
            return;
        }
        this.C0 = new Location(location);
        qg6 qg6Var = (qg6) this.s0.f(getUserConfig().e());
        hh6 h = getLocationController().h(this.p0);
        if (qg6Var != null && h != null && qg6Var.b.id == h.b) {
            jn5 jn5Var = new jn5(location.getLatitude(), location.getLongitude());
            qg6Var.e.b(jn5Var);
            o55 o55Var = qg6Var.f;
            if (o55Var != null) {
                o55Var.b(jn5Var);
            }
            if (this.t0 == qg6Var.a) {
                this.I.b(((wii) org.telegram.messenger.a.j()).newCameraUpdateLatLng(qg6Var.e.a()));
            }
        }
        if (this.M0 == null && this.K0 == null && this.I != null) {
            jn5 jn5Var2 = new jn5(location.getLatitude(), location.getLongitude());
            ng6 ng6Var = this.T;
            if (ng6Var != null) {
                ng6Var.M(this.C0);
            }
            if (!this.N0) {
                this.D0 = new Location(location);
                if (this.O0) {
                    this.I.b(((wii) org.telegram.messenger.a.j()).newCameraUpdateLatLng(jn5Var2));
                } else {
                    this.O0 = true;
                    this.I.h(((wii) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(jn5Var2, this.I.e() - 4.0f));
                }
            }
        } else {
            this.T.M(this.C0);
        }
        a29 a29Var = this.R;
        if (a29Var != null) {
            a29Var.c(true);
        }
        oj3 oj3Var = this.O;
        if (oj3Var != null) {
            double latitude = this.C0.getLatitude();
            double longitude = this.C0.getLongitude();
            gi2 gi2Var = (gi2) oj3Var.b;
            LatLng latLng = new LatLng(latitude, longitude);
            gi2Var.getClass();
            try {
                xzh xzhVar = (xzh) gi2Var.a;
                Parcel R = xzhVar.R();
                hug.b(R, latLng);
                xzhVar.V(R, 3);
            } catch (RemoteException e) {
                scg.j(e);
                return;
            }
        }
        xp2 xp2Var = this.F0;
        if (xp2Var != null) {
            xp2Var.a(this.C0);
        }
        Y0(true);
        Z0();
    }

    public final void N0(View view) {
        cn0 c = getBaseSimpleGlass().c.c(view, null, false);
        c.q(u3h.m(getResourceProvider()));
        c.s(pm.M(23.0f));
        c.r(pm.M(6.0f));
        view.setBackground(c);
        u8i.a(view);
    }

    public final void O0(z77 z77Var) {
        this.M0 = z77Var;
        this.p0 = z77.E0(z77Var.k);
    }

    public final void P0(qg6 qg6Var) {
        if (qg6Var.h == null) {
            s8d s8dVar = qg6Var.c;
            iqb iqbVar = qg6Var.d;
            if (s8dVar == null && iqbVar == 0) {
                return;
            }
            nd0 nd0Var = new nd0((wue) null);
            if (s8dVar != null) {
                nd0Var.p(s8dVar);
            } else {
                nd0Var.o(iqbVar);
            }
            ImageReceiver imageReceiver = new ImageReceiver(null);
            imageReceiver.d = this.currentAccount;
            imageReceiver.k1 = new sv3(this, qg6Var, (byte) 24);
            imageReceiver.H();
            if (s8dVar == null) {
                s8dVar = iqbVar;
            }
            imageReceiver.S(s8dVar, nd0Var, null);
            qg6Var.h = imageReceiver;
        }
    }

    public final void Q0(int i, int i2, s8d s8dVar) {
        mfc mfcVar = new mfc();
        ?? tLObject = new TLObject();
        mfcVar.geo = tLObject;
        tLObject.lat = pm.c0(this.C0.getLatitude());
        mfcVar.geo._long = pm.c0(this.C0.getLongitude());
        mfcVar.heading = ih6.e(this.C0);
        int i3 = mfcVar.flags;
        mfcVar.period = i;
        mfcVar.proximity_notification_radius = i2;
        mfcVar.flags = i3 | 9;
        this.P0.c(mfcVar, this.Q0, true, 0, 0L);
        if (i2 > 0) {
            this.R.P = true;
            this.c.setImageResource(2131232226);
            a29 a29Var = this.R;
            if (a29Var != null) {
                a29Var.a();
            }
            y0().k(0L, 24, Integer.valueOf(i2), s8dVar, null, null);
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
        scaleX.scaleY(f4).setInterpolator(t43.h).setDuration(420L).withEndAction(new yhf(this, z, (byte) 25)).start();
    }

    public final void S0() {
        if (this.I != null && this.B0) {
            xp2 xp2Var = this.F0;
            if (xp2Var == null) {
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
                        xp2Var = new xp2(new gg6(this, (byte) 3));
                        this.F0 = xp2Var;
                    } else {
                        return;
                    }
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
            }
            xp2Var.a(this.C0);
            xp2 xp2Var2 = this.F0;
            if (!xp2Var2.f) {
                try {
                    if (xp2Var2.b == null) {
                        SensorManager sensorManager2 = (SensorManager) org.telegram.messenger.a.b.getSystemService("sensor");
                        xp2Var2.b = sensorManager2;
                        if (sensorManager2 != null) {
                            Sensor defaultSensor = sensorManager2.getDefaultSensor(11);
                            xp2Var2.c = defaultSensor;
                            if (defaultSensor == null) {
                                xp2Var2.d = xp2Var2.b.getDefaultSensor(1);
                                xp2Var2.e = xp2Var2.b.getDefaultSensor(2);
                            }
                        } else {
                            return;
                        }
                    }
                    Sensor sensor = xp2Var2.c;
                    if (sensor != null) {
                        xp2Var2.b.registerListener(xp2Var2, sensor, 1);
                    } else {
                        Sensor sensor2 = xp2Var2.d;
                        if (sensor2 != null && xp2Var2.e != null) {
                            xp2Var2.b.registerListener(xp2Var2, sensor2, 1);
                            xp2Var2.b.registerListener(xp2Var2, xp2Var2.e, 1);
                        } else {
                            return;
                        }
                    }
                    xp2Var2.f = true;
                    xp2Var2.L = 0L;
                } catch (Exception e2) {
                    qe4.g(e2, true);
                }
            }
        }
    }

    public final void T0() {
        if (this.B0 && !this.n0) {
            if (this.J0 == null) {
                zm5 onCreateLocationRequest = ((oh2) org.telegram.messenger.a.i()).onCreateLocationRequest();
                this.I0 = onCreateLocationRequest;
                ((l55) onCreateLocationRequest).c();
                ((l55) this.I0).b();
                ((l55) this.I0).a();
                this.J0 = new gg6(this, (byte) 2);
            }
            try {
                ((oh2) org.telegram.messenger.a.i()).requestLocationUpdates(this.I0, this.J0);
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
    }

    public final void U0() {
        xp2 xp2Var = this.F0;
        if (xp2Var != null && xp2Var.f) {
            xp2Var.f = false;
            xp2Var.x = false;
            try {
                xp2Var.b.unregisterListener(xp2Var);
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
    }

    public final void V0(boolean z) {
        int i;
        int i2;
        FrameLayout.LayoutParams layoutParams;
        int i3;
        rc9 N = this.U.N(0);
        if (N != null) {
            i = (int) N.a.getY();
            i2 = Math.min(i, 0) + this.R0;
            this.e0 = (this.R0 + i) - this.k0;
        } else {
            i = -this.S.getMeasuredHeight();
            this.e0 = -pm.M(41.0f);
            i2 = 0;
        }
        this.U.invalidate();
        if (((FrameLayout.LayoutParams) this.S.getLayoutParams()) != null) {
            gn5 gn5Var = this.K;
            int i4 = 4;
            if (i2 <= 0) {
                if (((o2a) ((hm2) gn5Var).b).getVisibility() == 0) {
                    ((o2a) ((hm2) this.K).b).setVisibility(4);
                    this.S.setVisibility(4);
                }
            } else if (((o2a) ((hm2) gn5Var).b).getVisibility() == 4) {
                ((o2a) ((hm2) this.K).b).setVisibility(0);
                this.S.setVisibility(0);
            }
            this.S.setTranslationY(Math.min(0, i));
            int i5 = -i;
            ((o2a) ((hm2) this.K).b).setTranslationY(Math.max(0, i5 / 2));
            FrameLayout frameLayout = this.a0;
            float f = 48.0f;
            if (frameLayout != null) {
                frameLayout.setTranslationY(-Math.min(0, i));
                float l = Utilities.l((zo6.A(53.0f, i2 - this.k0, pm.M(46.0f) + xh0.h(this.mSystemInsets.b)) - pm.M(7.0f)) / pm.M(48.0f));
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
                int M = ((i2 / 2) + (i5 - pm.M(f))) - (this.k0 / 2);
                this.E0 = M;
                view.setTranslationY(M);
            }
            if (!z && (layoutParams = (FrameLayout.LayoutParams) ((o2a) ((hm2) this.K).b).getLayoutParams()) != null && layoutParams.height != w0()) {
                layoutParams.height = w0();
                p55 p55Var = this.I;
                if (p55Var != null) {
                    p55Var.n(pm.M(70.0f), 0, pm.M(70.0f), v0());
                }
                ((o2a) ((hm2) this.K).b).setLayoutParams(layoutParams);
            }
        }
    }

    public final void W0() {
        if (this.x0) {
            boolean z = this.z0;
            rb9 rb9Var = this.V;
            if (z) {
                rb9Var.setEmptyView(null);
                this.e.setVisibility(8);
                this.V.setVisibility(8);
                return;
            }
            rb9Var.setEmptyView(this.e);
            return;
        }
        this.e.setVisibility(8);
    }

    public final void X0() {
        gn5 gn5Var;
        boolean z;
        c6 c6Var;
        lo6 lo6Var = this.h0;
        if (lo6Var != null && (gn5Var = this.K) != null) {
            o2a o2aVar = (o2a) ((hm2) gn5Var).b;
            if (this.g0 == null && this.B0 && !isFinishing() && (c6Var = this.S) != null && c6Var.getVisibility() == 0 && o2aVar.getParent() != null && o2aVar.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (lo6Var.g != z) {
                lo6Var.g = z;
                if (z) {
                    lo6Var.c();
                } else {
                    lo6Var.f();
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
            xp2 xp2Var = this.F0;
            if (xp2Var != null && xp2Var.K) {
                z2 = true;
            } else {
                z2 = false;
            }
            try {
                o55 o55Var = this.G0;
                int i2 = 2131231659;
                if (o55Var == null) {
                    lh3 lh3Var = (lh3) ((wii) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                    ((kp6) lh3Var.b).a = new LatLng(this.C0.getLatitude(), this.C0.getLongitude());
                    kp6 kp6Var = (kp6) lh3Var.b;
                    kp6Var.r = true;
                    kp6Var.e = 0.5f;
                    kp6Var.f = 0.5f;
                    if (z2) {
                        i = 2131231660;
                    } else {
                        i = 2131231659;
                    }
                    kp6Var.d = n3h.b(i);
                    this.G0 = this.I.a(lh3Var);
                    this.H0 = z2;
                } else if (z) {
                    double latitude = location.getLatitude();
                    double longitude = this.C0.getLongitude();
                    jp6 jp6Var = o55Var.a;
                    LatLng latLng = new LatLng(latitude, longitude);
                    jp6Var.getClass();
                    try {
                        wui wuiVar = (wui) jp6Var.a;
                        Parcel R = wuiVar.R();
                        hug.b(R, latLng);
                        wuiVar.V(R, 3);
                    } catch (RemoteException e) {
                        throw new RuntimeException(e);
                    }
                }
                o55 o55Var2 = this.G0;
                if (o55Var2 != null) {
                    if (z2 != this.H0) {
                        if (z2) {
                            i2 = 2131231660;
                        }
                        o55Var2.a.a(n3h.b(i2));
                        this.H0 = z2;
                    }
                    o55 o55Var3 = this.G0;
                    if (z2) {
                        f = this.F0.J;
                    } else {
                        f = 0.0f;
                    }
                    o55Var3.c(f);
                }
            } catch (Exception e2) {
                qe4.g(e2, true);
            }
        }
    }

    public final void Z0() {
        int i;
        boolean z;
        mfc mfcVar;
        int i2;
        if (this.b == null) {
            return;
        }
        boolean z2 = false;
        if (this.u0) {
            R0(false, true);
            t0();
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
            fac facVar = ((qg6) arrayList.get(i4)).b;
            if (facVar != null && (mfcVar = facVar.media) != null && ((i2 = mfcVar.period) == Integer.MAX_VALUE || facVar.date + i2 > i)) {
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
        hashSet.add(Integer.valueOf(ave.u6));
        hashSet.add(Integer.valueOf(ave.A6));
        hashSet.add(Integer.valueOf(ave.h5));
        hashSet.add(Integer.valueOf(ave.U6));
        hashSet.add(Integer.valueOf(ave.V6));
        hashSet.add(Integer.valueOf(ave.Bi));
        hashSet.add(Integer.valueOf(ave.Xi));
        hashSet.add(Integer.valueOf(ave.aj));
        hashSet.add(Integer.valueOf(ave.O7));
        hashSet.add(Integer.valueOf(ave.N7));
        hashSet.add(Integer.valueOf(ave.M7));
        hashSet.add(Integer.valueOf(ave.L7));
        hashSet.add(Integer.valueOf(ave.K7));
        hashSet.add(Integer.valueOf(ave.J7));
        hashSet.add(Integer.valueOf(ave.I7));
        hashSet.add(Integer.valueOf(ave.D7));
        hashSet.add(Integer.valueOf(ave.X6));
        hashSet.add(Integer.valueOf(ave.c6));
        hashSet.add(Integer.valueOf(ave.qj));
        hashSet.add(Integer.valueOf(ave.oj));
        hashSet.add(Integer.valueOf(ave.pj));
    }

    @Override
    public final android.view.View createView(android.content.Context r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vg6.createView(android.content.Context):android.view.View");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ng6 ng6Var;
        long E0;
        ng6 ng6Var2;
        if (i == ws7.s) {
            removeSelfFromStack(true);
            return;
        }
        if (i == ws7.E4) {
            this.n0 = false;
            ng6 ng6Var3 = this.T;
            if (ng6Var3 != null) {
                ng6Var3.O(false, false);
            }
            T0();
        } else if (i == ws7.F4) {
            this.n0 = true;
            ng6 ng6Var4 = this.T;
            if (ng6Var4 != null) {
                ng6Var4.O(true, false);
            }
        } else if (i == ws7.M4) {
            ng6 ng6Var5 = this.T;
            if (ng6Var5 != null) {
                ng6Var5.f();
            }
            Z0();
        } else if (i == 1) {
            if (!((Boolean) objArr[2]).booleanValue() && ((Long) objArr[0]).longValue() == this.p0 && this.M0 != null) {
                ArrayList arrayList = (ArrayList) objArr[1];
                boolean z = false;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    z77 z77Var = (z77) arrayList.get(i3);
                    boolean Q3 = z77Var.Q3();
                    fac facVar = z77Var.k;
                    if (Q3) {
                        j0(facVar);
                        z = true;
                    } else if ((facVar.action instanceof lbc) && nth.D(z77.E0(facVar))) {
                        this.c.setImageResource(2131232225);
                        oj3 oj3Var = this.O;
                        if (oj3Var != null) {
                            oj3Var.t();
                            this.O = null;
                        }
                    }
                }
                if (z && (ng6Var2 = this.T) != null) {
                    ng6Var2.N(this.r0);
                }
            }
        } else if (i == ws7.o0) {
            long longValue = ((Long) objArr[0]).longValue();
            if (longValue == this.p0 && this.M0 != null) {
                ArrayList arrayList2 = (ArrayList) objArr[1];
                boolean z2 = false;
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    z77 z77Var2 = (z77) arrayList2.get(i4);
                    if (z77Var2.Q3()) {
                        fac facVar2 = z77Var2.k;
                        bnc bncVar = facVar2.from_id;
                        if (bncVar != null) {
                            E0 = z77.G1(bncVar);
                        } else {
                            E0 = z77.E0(facVar2);
                        }
                        qg6 qg6Var = (qg6) this.s0.f(E0);
                        if (qg6Var != null) {
                            hh6 h = getLocationController().h(longValue);
                            if (h == null || h.b != z77Var2.j1()) {
                                fac facVar3 = z77Var2.k;
                                qg6Var.b = facVar3;
                                lyb lybVar = facVar3.media.geo;
                                jn5 jn5Var = new jn5(lybVar.lat, lybVar._long);
                                qg6Var.e.b(jn5Var);
                                if (this.t0 == qg6Var.a) {
                                    this.I.b(((wii) org.telegram.messenger.a.j()).newCameraUpdateLatLng(qg6Var.e.a()));
                                }
                                o55 o55Var = qg6Var.f;
                                if (o55Var != null) {
                                    o55Var.a();
                                    qg6Var.f.b(jn5Var);
                                    int i5 = z77Var2.k.media.heading;
                                    if (i5 != 0) {
                                        qg6Var.f.c(i5);
                                        if (!qg6Var.g) {
                                            qg6Var.f.a.a(n3h.b(2131231660));
                                            qg6Var.g = true;
                                        }
                                    } else if (qg6Var.g) {
                                        qg6Var.f.c(0.0f);
                                        qg6Var.f.a.a(n3h.b(2131231659));
                                        qg6Var.g = false;
                                    }
                                }
                            }
                            z2 = true;
                        }
                    }
                }
                if (z2 && (ng6Var = this.T) != null) {
                    ng6Var.f();
                    a29 a29Var = this.R;
                    if (a29Var != null) {
                        a29Var.c(true);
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
            arrayList.add(new dwe(undoViewArr[i], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.oj));
            i++;
        }
        arrayList.add(new dwe(this.U, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.b5));
        woa woaVar = this.r;
        if (woaVar != null) {
            editTextBoldCursor = woaVar.getSearchField();
        } else {
            editTextBoldCursor = null;
        }
        arrayList.add(new dwe(editTextBoldCursor, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.d5));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.bj));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.cj));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.hj));
        arrayList.add(new dwe(this.U, 393216, new Class[]{u8a.class}, new String[]{"imageView"}, (Drawable[]) null, (cwe) null, ave.Wi));
        arrayList.add(new dwe(this.U, 393216, new Class[]{u8a.class}, new String[]{"imageView"}, (Drawable[]) null, (cwe) null, ave.Zi));
        arrayList.add(new dwe(this.U, 393248, new Class[]{u8a.class}, new String[]{"imageView"}, (Drawable[]) null, (cwe) null, ave.Vi));
        arrayList.add(new dwe(this.U, 393248, new Class[]{u8a.class}, new String[]{"imageView"}, (Drawable[]) null, (cwe) null, ave.Yi));
        arrayList.add(new dwe(this.U, 196608, new Class[]{jh6.class}, new String[]{"frameLayout"}, (Drawable[]) null, (cwe) null, ave.zi));
        return arrayList;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (en2.h(getThemedColor(ave.X5)) > 0.699999988079071d) {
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

    public final qg6 j0(fac facVar) {
        qg6 qg6Var;
        lyb lybVar = facVar.media.geo;
        double d = lybVar.lat;
        double d2 = lybVar._long;
        long G1 = z77.G1(facVar.from_id);
        bm6 bm6Var = this.s0;
        qg6 qg6Var2 = (qg6) bm6Var.f(G1);
        if (qg6Var2 == null) {
            ?? obj = new Object();
            obj.b = facVar;
            if (facVar.from_id instanceof wnc) {
                obj.c = getMessagesController().b2(Long.valueOf(obj.b.from_id.user_id));
                obj.a = obj.b.from_id.user_id;
            } else {
                long E0 = z77.E0(facVar);
                if (nth.D(E0)) {
                    obj.c = getMessagesController().b2(Long.valueOf(E0));
                } else {
                    obj.d = getMessagesController().O0(Long.valueOf(-E0));
                }
                obj.a = E0;
            }
            P0(obj);
            try {
                lh3 lh3Var = (lh3) ((wii) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                kp6 kp6Var = (kp6) lh3Var.b;
                ((kp6) lh3Var.b).a = new LatLng(d, d2);
                Bitmap p0 = p0(obj);
                qg6Var = obj;
                if (p0 != null) {
                    kp6Var.d = n3h.a(p0);
                    kp6Var.e = 0.5f;
                    kp6Var.f = 0.8010882f;
                    obj.e = this.I.a(lh3Var);
                    if (!iif.D(obj.c)) {
                        lh3 lh3Var2 = (lh3) ((wii) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                        ((kp6) lh3Var2.b).a = new LatLng(d, d2);
                        kp6 kp6Var2 = (kp6) lh3Var2.b;
                        kp6Var2.r = true;
                        kp6Var2.e = 0.5f;
                        kp6Var2.f = 0.5f;
                        o55 a = this.I.a(lh3Var2);
                        obj.f = a;
                        int i = facVar.media.heading;
                        if (i != 0) {
                            a.c(i);
                            obj.f.a.a(n3h.b(2131231660));
                            obj.g = true;
                        } else {
                            a.c(0.0f);
                            obj.f.a.a(n3h.b(2131231659));
                            obj.g = false;
                        }
                    }
                    this.r0.add(obj);
                    bm6Var.k(obj.a, obj);
                    hh6 h = getLocationController().h(this.p0);
                    int i2 = (obj.a > getUserConfig().e() ? 1 : (obj.a == getUserConfig().e() ? 0 : -1));
                    qg6Var = obj;
                    qg6Var = obj;
                    if (i2 == 0 && h != null) {
                        int i3 = obj.b.id;
                        qg6Var = obj;
                        if (i3 == h.b) {
                            Location location = this.C0;
                            qg6Var = obj;
                            if (location != null) {
                                double latitude = location.getLatitude();
                                double longitude = this.C0.getLongitude();
                                jp6 jp6Var = obj.e.a;
                                LatLng latLng = new LatLng(latitude, longitude);
                                jp6Var.getClass();
                                try {
                                    wui wuiVar = (wui) jp6Var.a;
                                    Parcel R = wuiVar.R();
                                    hug.b(R, latLng);
                                    wuiVar.V(R, 3);
                                    qg6Var = obj;
                                } catch (RemoteException e) {
                                    throw new RuntimeException(e);
                                }
                            }
                        }
                    }
                }
            } catch (Exception e2) {
                qe4.g(e2, true);
                qg6Var = obj;
            }
        } else {
            qg6Var2.b = facVar;
            jp6 jp6Var2 = qg6Var2.e.a;
            LatLng latLng2 = new LatLng(d, d2);
            jp6Var2.getClass();
            try {
                wui wuiVar2 = (wui) jp6Var2.a;
                Parcel R2 = wuiVar2.R();
                hug.b(R2, latLng2);
                wuiVar2.V(R2, 3);
                int i4 = (this.t0 > qg6Var2.a ? 1 : (this.t0 == qg6Var2.a ? 0 : -1));
                qg6Var = qg6Var2;
                if (i4 == 0) {
                    this.I.b(((wii) org.telegram.messenger.a.j()).newCameraUpdateLatLng(qg6Var2.e.a()));
                    qg6Var = qg6Var2;
                }
            } catch (RemoteException e3) {
                scg.j(e3);
                return null;
            }
        }
        a29 a29Var = this.R;
        if (a29Var != null) {
            a29Var.c(true);
        }
        Z0();
        return qg6Var;
    }

    public final void k0() {
        if (this.fragmentView != null && this.U != null) {
            ut5 ut5Var = this.mSystemInsets;
            int i = ut5Var.b;
            int i2 = ut5Var.d;
            FrameLayout frameLayout = this.a0;
            if (frameLayout != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
                int h = xh0.h(i) - pm.M(6.0f);
                if (layoutParams.topMargin != h) {
                    layoutParams.topMargin = h;
                    this.a0.requestLayout();
                }
            }
            this.U.setClipToPadding(false);
            this.U.setPadding(0, 0, 0, i2);
            rb9 rb9Var = this.V;
            if (rb9Var != null) {
                rb9Var.setClipToPadding(false);
                xh0.i(this.V, i, i2, a.getCurrentActionBarHeight(), 0);
            }
            if (this.fragmentView.getMeasuredHeight() > 0) {
                u0(false);
            }
        }
    }

    public final void l0(Canvas canvas, RectF rectF) {
        Canvas canvas2;
        o2a o2aVar;
        int i = ave.b5;
        int themedColor = getThemedColor(i);
        Paint paint = this.j0;
        paint.setColor(themedColor);
        canvas.drawRect(rectF, paint);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        rb9 rb9Var = this.V;
        if (rb9Var != null && rb9Var.getVisibility() == 0) {
            rb9 rb9Var2 = this.V;
            pm0.a(rb9Var2, canvas, rectF, rb9Var2, viewGroup);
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
            gn5 gn5Var = this.K;
            if (gn5Var != null) {
                o2aVar = (o2a) ((hm2) gn5Var).b;
            } else {
                o2aVar = null;
            }
            if (o2aVar != null && o2aVar.getParent() == this.S && o2aVar.getVisibility() == 0 && o2aVar.getAlpha() > 0.0f) {
                TextureView textureView = this.g0;
                RectF rectF2 = this.i0;
                if (textureView != null && textureView.isAttachedToWindow() && xrf.c(this.g0, this.S, rectF2)) {
                    if (o2aVar.getAlpha() < 1.0f) {
                        canvas.saveLayerAlpha(rectF2, (int) (o2aVar.getAlpha() * 255.0f));
                    } else {
                        canvas.save();
                    }
                    canvas.translate(rectF2.left, rectF2.top);
                    this.g0.draw(canvas);
                    canvas.restore();
                } else if (this.h0 != null) {
                    rectF2.set(o2aVar.getX(), o2aVar.getY(), o2aVar.getX() + o2aVar.getWidth(), o2aVar.getY() + o2aVar.getHeight());
                    this.h0.a(canvas, rectF2, o2aVar.getAlpha());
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
            int M = pm.M(22.0f) + a.getCurrentActionBarHeight() + this.mSystemInsets.b;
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
            pv pvVar = this.U;
            pm0.a(pvVar, canvas2, rectF, pvVar, viewGroup);
            canvas2.restore();
        }
    }

    public final void m0() {
        int i;
        cn0 cn0Var = this.c0;
        if (cn0Var != null) {
            cn0Var.updateColors();
        }
        pv pvVar = this.U;
        if (pvVar != null) {
            pvVar.invalidate();
        }
        if (this.I != null) {
            if (pm.B(getThemedColor(ave.X5)) < 0.721f) {
                i = 2131624104;
            } else {
                i = 0;
            }
            boolean z = this.l0;
            if (i != 0) {
                if (!z) {
                    this.l0 = true;
                    this.I.i(((wii) org.telegram.messenger.a.j()).loadRawResourceStyle(org.telegram.messenger.a.b, i));
                    oj3 oj3Var = this.O;
                    if (oj3Var != null) {
                        oj3Var.B(-1);
                        this.O.x(553648127);
                    }
                }
            } else if (z) {
                this.l0 = false;
                this.I.i(null);
                oj3 oj3Var2 = this.O;
                if (oj3Var2 != null) {
                    oj3Var2.B(-16777216);
                    this.O.x(536870912);
                }
            }
            L0();
        }
    }

    public final boolean n0() {
        if (q0()) {
            return false;
        }
        if (getParentActivity().getPackageManager().hasSystemFeature("android.hardware.location.gps")) {
            try {
                if (!((LocationManager) org.telegram.messenger.a.b.getSystemService("location")).isProviderEnabled("gps")) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    int i = ave.F5;
                    alertDialog$Builder.l(2131624140, 72, getThemedColor(i), null);
                    alertDialog$Builder.m(i, getResourceProvider());
                    alertDialog$Builder.a.X = rf6.M0(2131749189, null);
                    alertDialog$Builder.j(rf6.M0(2131751729, null), new gg6(this, (byte) 5));
                    alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                    showDialog(alertDialog$Builder.a);
                    return false;
                }
            } catch (Exception e) {
                qe4.g(e, true);
                return true;
            }
        }
        return true;
    }

    public final void o0(int i) {
        r9i ycgVar;
        if (this.I == null) {
            return;
        }
        List<nn5> asList = Arrays.asList(new nn5[]{new Object(), new Object()});
        cn5 onCreateCircleOptions = ((wii) org.telegram.messenger.a.j()).onCreateCircleOptions();
        double latitude = this.C0.getLatitude();
        double longitude = this.C0.getLongitude();
        ii2 ii2Var = (ii2) ((b93) onCreateCircleOptions).a;
        LatLng latLng = new LatLng(latitude, longitude);
        ii2Var.getClass();
        ii2Var.a = latLng;
        double d = i;
        ii2 ii2Var2 = (ii2) ((b93) onCreateCircleOptions).a;
        ii2Var2.b = d;
        if (z0()) {
            ii2Var2.d = -1771658281;
            ii2Var2.e = 476488663;
        } else {
            ii2Var2.d = -1774024971;
            ii2Var2.e = 474121973;
        }
        ArrayList arrayList = new ArrayList();
        for (nn5 nn5Var : asList) {
            if (nn5Var instanceof mn5) {
                arrayList.add(new k63(20.0f, (byte) 1));
            } else if (nn5Var instanceof ln5) {
                arrayList.add(new k63(20.0f, (byte) 0));
            }
        }
        ii2Var2.r = arrayList;
        ii2Var2.c = 2.0f;
        p55 p55Var = this.I;
        nw3 nw3Var = p55Var.a;
        nw3Var.getClass();
        try {
            mjh mjhVar = (mjh) nw3Var.b;
            Parcel R = mjhVar.R();
            hug.b(R, ii2Var2);
            Parcel Q = mjhVar.Q(R, 35);
            IBinder readStrongBinder = Q.readStrongBinder();
            int i2 = h5i.b;
            if (readStrongBinder == null) {
                ycgVar = 0;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.ICircleDelegate");
                if (queryLocalInterface instanceof r9i) {
                    ycgVar = (r9i) queryLocalInterface;
                } else {
                    ycgVar = new ycg(readStrongBinder, "com.google.android.gms.maps.model.internal.ICircleDelegate", (byte) 6);
                }
            }
            Q.recycle();
            gi2 gi2Var = new gi2(ycgVar);
            oj3 oj3Var = new oj3(p55Var, gi2Var, (byte) 12);
            p55Var.c.put(gi2Var, oj3Var);
            this.O = oj3Var;
        } catch (RemoteException e) {
            scg.j(e);
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        a29 a29Var = this.R;
        if (a29Var != null) {
            if (z) {
                a29Var.a();
                return false;
            }
        } else {
            gn5 gn5Var = this.K;
            if (gn5Var != null && ((GLSurfaceView) ((hm2) gn5Var).f) != null && !this.M) {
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
            undoView.d(true, 0);
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        getNotificationCenter().b(this, ws7.s);
        ws7.e().b(this, ws7.E4);
        ws7.e().b(this, ws7.F4);
        ws7.e().b(this, ws7.M4);
        z77 z77Var = this.M0;
        if (z77Var != null && z77Var.Q3()) {
            getNotificationCenter().b(this, 1);
            getNotificationCenter().b(this, ws7.o0);
        }
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        lo6 lo6Var = this.h0;
        if (lo6Var != null) {
            lo6Var.i = true;
            lo6Var.g = false;
            lo6Var.f();
            lo6Var.d = null;
            lo6Var.e = null;
            lo6Var.f = null;
        }
        ws7.e().n(this, ws7.E4);
        ws7.e().n(this, ws7.F4);
        ws7.e().n(this, ws7.M4);
        getNotificationCenter().n(this, ws7.s);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, ws7.o0);
        U0();
        if (this.J0 != null) {
            try {
                ((oh2) org.telegram.messenger.a.i()).removeLocationUpdates(this.J0);
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
        this.F0 = null;
        this.G0 = null;
        try {
            gn5 gn5Var = this.K;
            if (gn5Var != null) {
                ((hm2) gn5Var).C();
            }
        } catch (Exception e2) {
            qe4.g(e2, true);
        }
        UndoView undoView = this.x[0];
        if (undoView != null) {
            undoView.d(true, 0);
        }
        ng6 ng6Var = this.T;
        if (ng6Var != null) {
            ng6Var.F();
        }
        u42 u42Var = this.W;
        if (u42Var != null) {
            u42Var.F();
        }
        hg6 hg6Var = this.T0;
        if (hg6Var != null) {
            pm.r(hg6Var);
            this.T0 = null;
        }
        ArrayList arrayList = this.r0;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            qg6 qg6Var = (qg6) arrayList.get(i);
            ImageReceiver imageReceiver = qg6Var.h;
            if (imageReceiver != null) {
                imageReceiver.J();
                qg6Var.h = null;
            }
        }
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        k0();
    }

    @Override
    public final void onLowMemory() {
        qqf qqfVar;
        super.onLowMemory();
        gn5 gn5Var = this.K;
        if (gn5Var != null && this.A0 && (qqfVar = (qqf) ((er2) ((o2a) ((hm2) gn5Var).b).b).a) != null) {
            try {
                t9i t9iVar = (t9i) qqfVar.c;
                t9iVar.V(t9iVar.R(), 6);
            } catch (RemoteException e) {
                scg.j(e);
            }
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        gn5 gn5Var = this.K;
        if (gn5Var != null && this.A0) {
            try {
                ((hm2) gn5Var).E();
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
        UndoView undoView = this.x[0];
        if (undoView != null) {
            undoView.d(true, 0);
        }
        this.B0 = false;
        U0();
        if (this.J0 != null) {
            try {
                ((oh2) org.telegram.messenger.a.i()).removeLocationUpdates(this.J0);
            } catch (Exception e2) {
                qe4.g(e2, true);
            }
        }
        X0();
    }

    @Override
    public final void onResume() {
        Activity parentActivity;
        super.onResume();
        pm.a3(getParentActivity(), this.classGuid);
        pm.C2(getParentActivity(), this.classGuid);
        gn5 gn5Var = this.K;
        if (gn5Var != null && this.A0) {
            try {
                ((hm2) gn5Var).G();
            } catch (Throwable th) {
                qe4.g(th, true);
            }
        }
        this.B0 = true;
        S0();
        T0();
        L0();
        u0(true);
        if (q0()) {
            this.w0 = false;
        } else if (this.w0 && (parentActivity = getParentActivity()) != null) {
            this.w0 = false;
            if (parentActivity.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                parentActivity.requestPermissions(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, 2);
            }
        }
        hg6 hg6Var = this.T0;
        if (hg6Var != null) {
            pm.r(hg6Var);
            pm.i3(this.T0, 5000L);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            m0();
        } catch (Exception e) {
            qe4.g(e, true);
        }
        try {
            woa woaVar = this.r;
            if (woaVar != null && woaVar.getSearchField() != null) {
                this.r.getSearchField().setCursorColor(getThemedColor(ave.d5));
            }
        } catch (Exception e2) {
            qe4.g(e2, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && !z2) {
            try {
                if (((o2a) ((hm2) this.K).b).getParent() instanceof ViewGroup) {
                    ((ViewGroup) ((o2a) ((hm2) this.K).b).getParent()).removeView((o2a) ((hm2) this.K).b);
                }
            } catch (Exception unused) {
            }
            c6 c6Var = this.S;
            if (c6Var != null) {
                c6Var.addView((o2a) ((hm2) this.K).b, 0, g2i.e(-1, w0(), 51));
                V0(false);
                F0();
                L0();
                return;
            }
            View view = this.fragmentView;
            if (view != null) {
                ((FrameLayout) view).addView((o2a) ((hm2) this.K).b, 0, g2i.e(-1, -1, 51));
            }
        }
    }

    public final Bitmap p0(qg6 qg6Var) {
        Bitmap bitmap;
        Bitmap bitmap2 = null;
        try {
            Bitmap createBitmap = Bitmap.createBitmap(pm.M(62.0f), pm.M(85.0f), Bitmap.Config.ARGB_8888);
            try {
                createBitmap.eraseColor(0);
                Canvas canvas = new Canvas(createBitmap);
                Drawable drawable = org.telegram.messenger.a.b.getResources().getDrawable(2131231661);
                drawable.setBounds(0, 0, pm.M(62.0f), pm.M(85.0f));
                drawable.draw(canvas);
                Paint paint = new Paint(1);
                RectF rectF = new RectF();
                canvas.save();
                canvas.save();
                nd0 nd0Var = new nd0((wue) null);
                s8d s8dVar = qg6Var.c;
                if (s8dVar != null) {
                    nd0Var.p(s8dVar);
                } else {
                    iqb iqbVar = qg6Var.d;
                    if (iqbVar != null) {
                        nd0Var.o(iqbVar);
                    }
                }
                canvas.translate(pm.M(6.0f), pm.M(6.0f));
                nd0Var.setBounds(0, 0, pm.M(50.0f), pm.M(50.0f));
                nd0Var.draw(canvas);
                canvas.restore();
                ImageReceiver imageReceiver = qg6Var.h;
                if (imageReceiver != null && imageReceiver.B()) {
                    bitmap = qg6Var.h.m();
                } else {
                    bitmap = null;
                }
                if (bitmap != null && !bitmap.isRecycled()) {
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                    Matrix matrix = new Matrix();
                    float M = pm.M(50.0f) / bitmap.getWidth();
                    matrix.postScale(M, M);
                    matrix.postTranslate(pm.M(6.0f), pm.M(6.0f));
                    paint.setShader(bitmapShader);
                    bitmapShader.setLocalMatrix(matrix);
                    rectF.set(pm.M(6.0f), pm.M(6.0f), pm.M(56.0f), pm.M(56.0f));
                    canvas.drawRoundRect(rectF, pm.M(25.0f), pm.M(25.0f), paint);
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
                qe4.g(th, true);
                return bitmap2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public boolean q0() {
        return this instanceof gu1;
    }

    public final void r0(ArrayList arrayList) {
        en5 en5Var;
        if (this.q0) {
            en5Var = ((wii) org.telegram.messenger.a.j()).onCreateLatLngBoundsBuilder();
        } else {
            en5Var = null;
        }
        int currentTime = getConnectionsManager().getCurrentTime();
        for (int i = 0; i < arrayList.size(); i++) {
            fac facVar = (fac) arrayList.get(i);
            int i2 = facVar.date;
            mfc mfcVar = facVar.media;
            int i3 = mfcVar.period;
            if (i2 + i3 > currentTime || i3 == Integer.MAX_VALUE) {
                if (en5Var != null) {
                    lyb lybVar = mfcVar.geo;
                    ((ej4) en5Var).D1(new jn5(lybVar.lat, lybVar._long));
                }
                j0(facVar);
                if (this.c.getVisibility() != 8 && z77.G1(facVar.from_id) != getUserConfig().e()) {
                    this.c.setVisibility(0);
                    this.H = true;
                    this.c.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(180L).setListener(new qg4(this, (byte) 24)).start();
                }
            }
        }
        if (en5Var != null) {
            if (this.q0) {
                this.U.C0(0, pm.M(99.0f), null);
            }
            this.q0 = false;
            this.T.N(this.r0);
            if (this.M0.Q3()) {
                try {
                    ej4 ej4Var = (ej4) en5Var;
                    jn5 a = ej4Var.E().a();
                    jn5 H0 = H0(a, 100.0d, 100.0d);
                    ej4Var.D1(H0(a, -100.0d, -100.0d));
                    ej4Var.D1(H0);
                    n55 E = ej4Var.E();
                    if (arrayList.size() > 1) {
                        try {
                            bn5 newCameraUpdateLatLngBounds = ((wii) org.telegram.messenger.a.j()).newCameraUpdateLatLngBounds(E, pm.M(113.0f));
                            this.J = newCameraUpdateLatLngBounds;
                            this.I.h(newCameraUpdateLatLngBounds);
                            this.J = null;
                        } catch (Exception e) {
                            qe4.g(e, true);
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    public final boolean t0() {
        int i;
        boolean z;
        boolean z2;
        boolean z3;
        fac facVar;
        mfc mfcVar;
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
                qg6 qg6Var = (qg6) arrayList2.get(i3);
                o55 o55Var = qg6Var.e;
                if (o55Var != null && (facVar = qg6Var.b) != null && (mfcVar = facVar.media) != null && ((i2 = mfcVar.period) == Integer.MAX_VALUE || facVar.date + i2 > i)) {
                    arrayList.add(o55Var.a());
                }
            }
            if (this.s0.f(getUserConfig().e()) != null) {
                z = true;
            } else {
                z = false;
            }
            Location location = this.C0;
            if (location != null && !z) {
                arrayList.add(new jn5(location.getLatitude(), this.C0.getLongitude()));
            }
            if (arrayList.size() >= 2) {
                try {
                    en5 onCreateLatLngBoundsBuilder = ((wii) org.telegram.messenger.a.j()).onCreateLatLngBoundsBuilder();
                    int size2 = arrayList.size();
                    double d = -1.7976931348623157E308d;
                    int i4 = 0;
                    double d2 = Double.MAX_VALUE;
                    double d3 = Double.MAX_VALUE;
                    double d4 = -1.7976931348623157E308d;
                    while (i4 < size2) {
                        jn5 jn5Var = (jn5) arrayList.get(i4);
                        z2 = z4;
                        try {
                            ((ej4) onCreateLatLngBoundsBuilder).D1(jn5Var);
                            int i5 = size2;
                            z3 = true;
                            try {
                                double d5 = jn5Var.a;
                                if (d5 < d2) {
                                    d2 = d5;
                                }
                                if (d5 > d) {
                                    d = d5;
                                }
                                double d6 = jn5Var.b;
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
                                qe4.g(e, z3);
                                return z2;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            z3 = true;
                            qe4.g(e, z3);
                            return z2;
                        }
                    }
                    z2 = z4;
                    z3 = true;
                    double d7 = (d2 + d) / 2.0d;
                    double d8 = (d3 + d4) / 2.0d;
                    double radians = Math.toRadians(d4 - d3) * 6366198.0d * Math.cos(Math.toRadians(d7));
                    if (Math.toRadians(d - d2) * 6366198.0d < 30.0d || radians < 30.0d) {
                        ej4 ej4Var = (ej4) onCreateLatLngBoundsBuilder;
                        ej4Var.D1(new jn5(1.3499999414033853E-4d + d7, d8 + Math.toDegrees(15.0d / (Math.cos(Math.toRadians(d7)) * 6366198.0d))));
                        ej4Var.D1(new jn5(d7 - 1.3499999414033853E-4d, d8 + Math.toDegrees((-15.0d) / (Math.cos(Math.toRadians(d7)) * 6366198.0d))));
                    }
                    this.I.c(((wii) org.telegram.messenger.a.j()).newCameraUpdateLatLngBounds(((ej4) onCreateLatLngBoundsBuilder).E(), pm.M(60.0f)));
                    return true;
                } catch (Exception e3) {
                    e = e3;
                    z2 = z4;
                }
            }
        }
        return false;
    }

    public final void u0(boolean z) {
        int i;
        if (this.U != null) {
            int i2 = this.mSystemInsets.d;
            int measuredHeight = this.fragmentView.getMeasuredHeight();
            if (measuredHeight != 0) {
                byte b = this.Q0;
                if (b == 6) {
                    this.R0 = zo6.A(66.0f, measuredHeight, i2);
                } else if (b == 2) {
                    this.R0 = zo6.A(73.0f, measuredHeight, i2);
                } else {
                    this.R0 = zo6.A(66.0f, measuredHeight, i2);
                }
                og6 og6Var = this.U0;
                if (og6Var != null && og6Var.Y(8) > 0) {
                    this.R0 -= pm.M(200.0f);
                }
                this.f0 = pm.M(100.0f) + (measuredHeight - this.R0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.S.getLayoutParams();
                layoutParams.height = pm.M(29.0f) + this.R0;
                this.S.setLayoutParams(layoutParams);
                this.T.P(this.R0);
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ((o2a) ((hm2) this.K).b).getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = w0();
                    p55 p55Var = this.I;
                    if (p55Var != null) {
                        p55Var.n(pm.M(70.0f), 0, pm.M(70.0f), v0());
                    }
                    ((o2a) ((hm2) this.K).b).setLayoutParams(layoutParams2);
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
                    this.Y.g1(0, -pm.M(i));
                    V0(false);
                    this.U.post(new hw1(this, i, (byte) 3));
                    return;
                }
                V0(false);
            }
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final int v0() {
        return pm.M(10.0f) + this.k0 + this.f0;
    }

    public final int w0() {
        return pm.M(10.0f) + this.R0 + this.f0;
    }

    public final boolean x0() {
        ArrayList arrayList = (ArrayList) getLocationController().c.f(z77.E0(this.M0.k));
        if (arrayList != null && arrayList.isEmpty()) {
            r0(arrayList);
        } else {
            arrayList = null;
        }
        if (nth.y(this.p0)) {
            iqb O0 = getMessagesController().O0(Long.valueOf(-this.p0));
            if (gd2.T(O0) && !O0.megagroup) {
                return false;
            }
        }
        ?? tLMethod = new TLMethod();
        long E0 = z77.E0(this.M0.k);
        tLMethod.peer = getMessagesController().n1(E0);
        tLMethod.limit = 100;
        getConnectionsManager().sendRequest(tLMethod, new hv2(this, E0, (byte) 2));
        if (arrayList != null) {
            return true;
        }
        return false;
    }

    public final UndoView y0() {
        UndoView[] undoViewArr = this.x;
        if (undoViewArr[0].getVisibility() == 0) {
            UndoView undoView = undoViewArr[0];
            undoViewArr[0] = undoViewArr[1];
            undoViewArr[1] = undoView;
            undoView.d(true, 2);
            this.S.removeView(undoViewArr[0]);
            this.S.addView(undoViewArr[0]);
        }
        return undoViewArr[0];
    }

    public final boolean z0() {
        if ((getResourceProvider() == null && ave.I.o()) || pm.B(getThemedColor(ave.X5)) < 0.721f) {
            return true;
        }
        return false;
    }
}
