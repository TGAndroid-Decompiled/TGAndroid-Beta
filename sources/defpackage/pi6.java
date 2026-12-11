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
public class pi6 extends e implements nu7 {
    public Location A0;
    public int B0;
    public pr2 C0;
    public z55 D0;
    public boolean E;
    public boolean E0;
    public a65 F;
    public cp5 F0;
    public ep5 G;
    public xh6 G0;
    public jp5 H;
    public TLRPC.TL_channelLocation H0;
    public ep5 I;
    public TLRPC.TL_channelLocation I0;
    public boolean J;
    public ca7 J0;
    public float K;
    public boolean K0;
    public bq4 L;
    public boolean L0;
    public double M;
    public li6 M0;
    public boolean N;
    public final byte N0;
    public c59 O;
    public int O0;
    public b6 P;
    public ji6 P0;
    public fi6 Q;
    public yh6 Q0;
    public bv R;
    public ii6 R0;
    public ye9 S;
    public ab5 S0;
    public f62 T;
    public TL_stories.MediaArea T0;
    public View U;
    public boolean U0;
    public pa6 V;
    public boolean V0;
    public xta W;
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
    public xta d;
    public TextureView d0;
    public LinearLayout e;
    public gq6 e0;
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
    public final vn6 p0;
    public long q0;
    public xta r;
    public boolean r0;
    public xl5 s;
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

    public pi6(int i) {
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
        this.p0 = new vn6();
        this.q0 = -1L;
        this.t0 = true;
        this.O0 = (am.q.x - a.getCurrentActionBarHeight()) - am.M(66.0f);
        this.V0 = true;
        this.N0 = i;
        am.b0();
    }

    public static mp5 A0(mp5 mp5Var, double d, double d2) {
        double d3 = mp5Var.a;
        return new mp5(d3 + Math.toDegrees(d / 6366198.0d), mp5Var.b + Math.toDegrees(d2 / (Math.cos(Math.toRadians(d3)) * 6366198.0d)));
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
        jp5 jp5Var = this.H;
        if (jp5Var != null && (gLSurfaceView = (GLSurfaceView) ((ao2) jp5Var).f) != null && !this.J) {
            gLSurfaceView.queueEvent(new b76(this, gLSurfaceView, (byte) 15));
            return true;
        }
        return false;
    }

    public final void C0(ki6 ki6Var) {
        double d;
        double d2;
        TLRPC.Message message;
        if (ki6Var != null && (message = ki6Var.b) != null) {
            TLRPC.GeoPoint geoPoint = message.media.geo;
            d = geoPoint.lat;
            d2 = geoPoint._long;
        } else {
            ca7 ca7Var = this.J0;
            if (ca7Var != null) {
                TLRPC.GeoPoint geoPoint2 = ca7Var.k.media.geo;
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
                lf4.g(e, true);
                return;
            }
        }
        try {
            getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(Locale.US, "http://maps.google.com/maps?saddr=&daddr=%f,%f", Double.valueOf(d), Double.valueOf(d2)))));
        } catch (Exception e2) {
            lf4.g(e2, true);
        }
    }

    public final void D0(final boolean z) {
        final TLRPC.User user;
        if (this.M0 != null && !k0() && getParentActivity() != null && this.z0 != null && h0()) {
            if (fi3.D(this.m0)) {
                user = getMessagesController().X1(Long.valueOf(this.m0));
            } else {
                user = null;
            }
            showDialog(ck.B(getParentActivity(), z, user, new sk7() {
                @Override
                public final void a(int i) {
                    boolean z2 = z;
                    pi6.this.x0(i, user, z2);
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
                f6a f6aVar = (f6a) ((ao2) this.H).b;
                TextureView textureView2 = (TextureView) m0(f6aVar, TextureView.class);
                this.d0 = textureView2;
                gq6 gq6Var = this.e0;
                if (textureView2 == null) {
                    surfaceView2 = (SurfaceView) m0(f6aVar, SurfaceView.class);
                } else {
                    surfaceView2 = null;
                }
                if (gq6Var.d != surfaceView2) {
                    gq6Var.d = surfaceView2;
                    gq6Var.c();
                }
                TextureView textureView3 = this.d0;
                if (textureView3 != null) {
                    TextureView.SurfaceTextureListener surfaceTextureListener = textureView3.getSurfaceTextureListener();
                    if (!(surfaceTextureListener instanceof mi6)) {
                        this.d0.setSurfaceTextureListener(new mi6(this, surfaceTextureListener));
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
            if (!(surfaceTextureListener2 instanceof mi6)) {
                this.d0.setSurfaceTextureListener(new mi6(this, surfaceTextureListener2));
            }
        }
    }

    public final void F0(Location location) {
        if (location == null) {
            return;
        }
        this.z0 = new Location(location);
        ki6 ki6Var = (ki6) this.p0.f(getUserConfig().e());
        cj6 h = getLocationController().h(this.m0);
        if (ki6Var != null && h != null && ki6Var.b.id == h.b) {
            mp5 mp5Var = new mp5(location.getLatitude(), location.getLongitude());
            ki6Var.e.b(mp5Var);
            z55 z55Var = ki6Var.f;
            if (z55Var != null) {
                z55Var.b(mp5Var);
            }
            if (this.q0 == ki6Var.a) {
                this.F.b(((wcf) org.telegram.messenger.a.j()).newCameraUpdateLatLng(ki6Var.e.a()));
            }
        }
        if (this.J0 == null && this.H0 == null && this.F != null) {
            mp5 mp5Var2 = new mp5(location.getLatitude(), location.getLongitude());
            fi6 fi6Var = this.Q;
            if (fi6Var != null) {
                fi6Var.M(this.z0);
            }
            if (!this.K0) {
                this.A0 = new Location(location);
                if (this.L0) {
                    this.F.b(((wcf) org.telegram.messenger.a.j()).newCameraUpdateLatLng(mp5Var2));
                } else {
                    this.L0 = true;
                    this.F.h(((wcf) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(mp5Var2, this.F.e() - 4.0f));
                }
            }
        } else {
            this.Q.M(this.z0);
        }
        c59 c59Var = this.O;
        if (c59Var != null) {
            c59Var.c(true);
        }
        bq4 bq4Var = this.L;
        if (bq4Var != null) {
            double latitude = this.z0.getLatitude();
            double longitude = this.z0.getLongitude();
            vj2 vj2Var = (vj2) bq4Var.b;
            LatLng latLng = new LatLng(latitude, longitude);
            vj2Var.getClass();
            try {
                b0f b0fVar = (b0f) vj2Var.a;
                Parcel R = b0fVar.R();
                iud.b(R, latLng);
                b0fVar.V(R, 3);
            } catch (RemoteException e) {
                t8d.j(e);
                return;
            }
        }
        pr2 pr2Var = this.C0;
        if (pr2Var != null) {
            pr2Var.a(this.z0);
        }
        R0(true);
        S0();
    }

    public final void G0(View view) {
        rm0 c = getBaseSimpleGlass().c.c(view, null, false);
        c.q(o2e.l(getResourceProvider()));
        c.s(am.M(23.0f));
        c.r(am.M(6.0f));
        view.setBackground(c);
        n7f.a(view);
    }

    public final void H0(ca7 ca7Var) {
        this.J0 = ca7Var;
        this.m0 = ca7.B0(ca7Var.k);
    }

    public final void I0(ki6 ki6Var) {
        if (ki6Var.h == null) {
            TLRPC.User user = ki6Var.c;
            TLRPC.Chat chat = ki6Var.d;
            if (user == null && chat == 0) {
                return;
            }
            zc0 zc0Var = new zc0((ewb) null);
            if (user != null) {
                zc0Var.q(user);
            } else {
                zc0Var.p(chat);
            }
            ImageReceiver imageReceiver = new ImageReceiver(null);
            imageReceiver.d = this.currentAccount;
            imageReceiver.h1 = new e64(this, ki6Var, (byte) 19);
            imageReceiver.I();
            if (user == null) {
                user = chat;
            }
            imageReceiver.U(user, zc0Var, null);
            ki6Var.h = imageReceiver;
        }
    }

    public final void J0(int i, int i2, TLRPC.User user) {
        TLRPC.TL_messageMediaGeoLive tL_messageMediaGeoLive = new TLRPC.TL_messageMediaGeoLive();
        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
        tL_messageMediaGeoLive.geo = tL_geoPoint;
        tL_geoPoint.lat = am.c0(this.z0.getLatitude());
        tL_messageMediaGeoLive.geo._long = am.c0(this.z0.getLongitude());
        tL_messageMediaGeoLive.heading = dj6.e(this.z0);
        int i3 = tL_messageMediaGeoLive.flags;
        tL_messageMediaGeoLive.period = i;
        tL_messageMediaGeoLive.proximity_notification_radius = i2;
        tL_messageMediaGeoLive.flags = i3 | 9;
        this.M0.b(tL_messageMediaGeoLive, this.N0, true, 0, 0L);
        if (i2 > 0) {
            this.O.M = true;
            this.c.setImageResource(2131232221);
            c59 c59Var = this.O;
            if (c59Var != null) {
                c59Var.a();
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
        scaleX.scaleY(f4).setInterpolator(r63.h).setDuration(420L).withEndAction(new cjc((byte) 24, this, z)).start();
    }

    public final void L0() {
        if (this.F != null && this.y0) {
            pr2 pr2Var = this.C0;
            if (pr2Var == null) {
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
                        pr2Var = new pr2(new xh6(this, (byte) 3));
                        this.C0 = pr2Var;
                    } else {
                        return;
                    }
                } catch (Exception e) {
                    lf4.g(e, true);
                    return;
                }
            }
            pr2Var.a(this.z0);
            pr2 pr2Var2 = this.C0;
            if (!pr2Var2.f) {
                try {
                    if (pr2Var2.b == null) {
                        SensorManager sensorManager2 = (SensorManager) org.telegram.messenger.a.b.getSystemService("sensor");
                        pr2Var2.b = sensorManager2;
                        if (sensorManager2 != null) {
                            Sensor defaultSensor = sensorManager2.getDefaultSensor(11);
                            pr2Var2.c = defaultSensor;
                            if (defaultSensor == null) {
                                pr2Var2.d = pr2Var2.b.getDefaultSensor(1);
                                pr2Var2.e = pr2Var2.b.getDefaultSensor(2);
                            }
                        } else {
                            return;
                        }
                    }
                    Sensor sensor = pr2Var2.c;
                    if (sensor != null) {
                        pr2Var2.b.registerListener(pr2Var2, sensor, 1);
                    } else {
                        Sensor sensor2 = pr2Var2.d;
                        if (sensor2 != null && pr2Var2.e != null) {
                            pr2Var2.b.registerListener(pr2Var2, sensor2, 1);
                            pr2Var2.b.registerListener(pr2Var2, pr2Var2.e, 1);
                        } else {
                            return;
                        }
                    }
                    pr2Var2.f = true;
                    pr2Var2.I = 0L;
                } catch (Exception e2) {
                    lf4.g(e2, true);
                }
            }
        }
    }

    public final void M0() {
        if (this.y0 && !this.k0) {
            if (this.G0 == null) {
                cp5 onCreateLocationRequest = ((wo3) org.telegram.messenger.a.i()).onCreateLocationRequest();
                this.F0 = onCreateLocationRequest;
                ((w55) onCreateLocationRequest).c();
                ((w55) this.F0).b();
                ((w55) this.F0).a();
                this.G0 = new xh6(this, (byte) 2);
            }
            try {
                ((wo3) org.telegram.messenger.a.i()).requestLocationUpdates(this.F0, this.G0);
            } catch (Exception e) {
                lf4.g(e, true);
            }
        }
    }

    public final void N0() {
        pr2 pr2Var = this.C0;
        if (pr2Var != null && pr2Var.f) {
            pr2Var.f = false;
            pr2Var.x = false;
            try {
                pr2Var.b.unregisterListener(pr2Var);
            } catch (Exception e) {
                lf4.g(e, true);
            }
        }
    }

    public final void O0(boolean z) {
        int i;
        int i2;
        FrameLayout.LayoutParams layoutParams;
        int i3;
        zf9 L = this.R.L(0);
        if (L != null) {
            i = (int) L.a.getY();
            i2 = Math.min(i, 0) + this.O0;
            this.b0 = (this.O0 + i) - this.h0;
        } else {
            i = -this.P.getMeasuredHeight();
            this.b0 = -am.M(41.0f);
            i2 = 0;
        }
        this.R.invalidate();
        if (((FrameLayout.LayoutParams) this.P.getLayoutParams()) != null) {
            jp5 jp5Var = this.H;
            int i4 = 4;
            if (i2 <= 0) {
                if (((f6a) ((ao2) jp5Var).b).getVisibility() == 0) {
                    ((f6a) ((ao2) this.H).b).setVisibility(4);
                    this.P.setVisibility(4);
                }
            } else if (((f6a) ((ao2) jp5Var).b).getVisibility() == 4) {
                ((f6a) ((ao2) this.H).b).setVisibility(0);
                this.P.setVisibility(0);
            }
            this.P.setTranslationY(Math.min(0, i));
            int i5 = -i;
            ((f6a) ((ao2) this.H).b).setTranslationY(Math.max(0, i5 / 2));
            FrameLayout frameLayout = this.X;
            float f = 48.0f;
            if (frameLayout != null) {
                frameLayout.setTranslationY(-Math.min(0, i));
                float l = Utilities.l((xz6.x(53.0f, i2 - this.h0, am.M(46.0f) + oh0.h(this.mSystemInsets.b)) - am.M(7.0f)) / am.M(48.0f));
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
                int M = ((i2 / 2) + (i5 - am.M(f))) - (this.h0 / 2);
                this.B0 = M;
                view.setTranslationY(M);
            }
            if (!z && (layoutParams = (FrameLayout.LayoutParams) ((f6a) ((ao2) this.H).b).getLayoutParams()) != null && layoutParams.height != q0()) {
                layoutParams.height = q0();
                a65 a65Var = this.F;
                if (a65Var != null) {
                    a65Var.n(am.M(70.0f), 0, am.M(70.0f), p0());
                }
                ((f6a) ((ao2) this.H).b).setLayoutParams(layoutParams);
            }
        }
    }

    public final void P0() {
        if (this.u0) {
            boolean z = this.w0;
            ye9 ye9Var = this.S;
            if (z) {
                ye9Var.setEmptyView(null);
                this.e.setVisibility(8);
                this.S.setVisibility(8);
                return;
            }
            ye9Var.setEmptyView(this.e);
            return;
        }
        this.e.setVisibility(8);
    }

    public final void Q0() {
        jp5 jp5Var;
        boolean z;
        b6 b6Var;
        gq6 gq6Var = this.e0;
        if (gq6Var != null && (jp5Var = this.H) != null) {
            f6a f6aVar = (f6a) ((ao2) jp5Var).b;
            if (this.d0 == null && this.y0 && !isFinishing() && (b6Var = this.P) != null && b6Var.getVisibility() == 0 && f6aVar.getParent() != null && f6aVar.getVisibility() == 0) {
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

    public final void R0(boolean z) {
        Location location;
        boolean z2;
        float f;
        int i;
        if (this.F != null && (location = this.z0) != null) {
            pr2 pr2Var = this.C0;
            if (pr2Var != null && pr2Var.H) {
                z2 = true;
            } else {
                z2 = false;
            }
            try {
                z55 z55Var = this.D0;
                int i2 = 2131231656;
                if (z55Var == null) {
                    fj4 fj4Var = (fj4) ((wcf) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                    ((ar6) fj4Var.b).a = new LatLng(this.z0.getLatitude(), this.z0.getLongitude());
                    ar6 ar6Var = (ar6) fj4Var.b;
                    ar6Var.r = true;
                    ar6Var.e = 0.5f;
                    ar6Var.f = 0.5f;
                    if (z2) {
                        i = 2131231657;
                    } else {
                        i = 2131231656;
                    }
                    ar6Var.d = d2e.b(i);
                    this.D0 = this.F.a(fj4Var);
                    this.E0 = z2;
                } else if (z) {
                    double latitude = location.getLatitude();
                    double longitude = this.z0.getLongitude();
                    zq6 zq6Var = z55Var.a;
                    LatLng latLng = new LatLng(latitude, longitude);
                    zq6Var.getClass();
                    try {
                        fvf fvfVar = (fvf) zq6Var.a;
                        Parcel R = fvfVar.R();
                        iud.b(R, latLng);
                        fvfVar.V(R, 3);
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
                        z55Var2.a.a(d2e.b(i2));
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
                lf4.g(e2, true);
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
            TLRPC.Message message = ((ki6) arrayList.get(i4)).b;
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
        hashSet.add(Integer.valueOf(jwb.A6));
        hashSet.add(Integer.valueOf(jwb.G6));
        hashSet.add(Integer.valueOf(jwb.n5));
        hashSet.add(Integer.valueOf(jwb.a7));
        hashSet.add(Integer.valueOf(jwb.b7));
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
        hashSet.add(Integer.valueOf(jwb.wj));
        hashSet.add(Integer.valueOf(jwb.uj));
        hashSet.add(Integer.valueOf(jwb.vj));
    }

    @Override
    public final android.view.View createView(android.content.Context r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pi6.createView(android.content.Context):android.view.View");
    }

    public final ki6 d0(TLRPC.Message message) {
        ki6 ki6Var;
        TLRPC.GeoPoint geoPoint = message.media.geo;
        double d = geoPoint.lat;
        double d2 = geoPoint._long;
        long C1 = ca7.C1(message.from_id);
        vn6 vn6Var = this.p0;
        ki6 ki6Var2 = (ki6) vn6Var.f(C1);
        if (ki6Var2 == null) {
            ?? obj = new Object();
            obj.b = message;
            if (message.from_id instanceof TLRPC.TL_peerUser) {
                obj.c = getMessagesController().X1(Long.valueOf(obj.b.from_id.user_id));
                obj.a = obj.b.from_id.user_id;
            } else {
                long B0 = ca7.B0(message);
                if (fi3.D(B0)) {
                    obj.c = getMessagesController().X1(Long.valueOf(B0));
                } else {
                    obj.d = getMessagesController().M0(Long.valueOf(-B0));
                }
                obj.a = B0;
            }
            I0(obj);
            try {
                fj4 fj4Var = (fj4) ((wcf) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                ar6 ar6Var = (ar6) fj4Var.b;
                ((ar6) fj4Var.b).a = new LatLng(d, d2);
                Bitmap j0 = j0(obj);
                ki6Var = obj;
                if (j0 != null) {
                    ar6Var.d = d2e.a(j0);
                    ar6Var.e = 0.5f;
                    ar6Var.f = 0.8010882f;
                    obj.e = this.F.a(fj4Var);
                    if (!rjc.D(obj.c)) {
                        fj4 fj4Var2 = (fj4) ((wcf) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                        ((ar6) fj4Var2.b).a = new LatLng(d, d2);
                        ar6 ar6Var2 = (ar6) fj4Var2.b;
                        ar6Var2.r = true;
                        ar6Var2.e = 0.5f;
                        ar6Var2.f = 0.5f;
                        z55 a = this.F.a(fj4Var2);
                        obj.f = a;
                        int i = message.media.heading;
                        if (i != 0) {
                            a.c(i);
                            obj.f.a.a(d2e.b(2131231657));
                            obj.g = true;
                        } else {
                            a.c(0.0f);
                            obj.f.a.a(d2e.b(2131231656));
                            obj.g = false;
                        }
                    }
                    this.o0.add(obj);
                    vn6Var.k(obj.a, obj);
                    cj6 h = getLocationController().h(this.m0);
                    int i2 = (obj.a > getUserConfig().e() ? 1 : (obj.a == getUserConfig().e() ? 0 : -1));
                    ki6Var = obj;
                    ki6Var = obj;
                    if (i2 == 0 && h != null) {
                        int i3 = obj.b.id;
                        ki6Var = obj;
                        if (i3 == h.b) {
                            Location location = this.z0;
                            ki6Var = obj;
                            if (location != null) {
                                double latitude = location.getLatitude();
                                double longitude = this.z0.getLongitude();
                                zq6 zq6Var = obj.e.a;
                                LatLng latLng = new LatLng(latitude, longitude);
                                zq6Var.getClass();
                                try {
                                    fvf fvfVar = (fvf) zq6Var.a;
                                    Parcel R = fvfVar.R();
                                    iud.b(R, latLng);
                                    fvfVar.V(R, 3);
                                    ki6Var = obj;
                                } catch (RemoteException e) {
                                    throw new RuntimeException(e);
                                }
                            }
                        }
                    }
                }
            } catch (Exception e2) {
                lf4.g(e2, true);
                ki6Var = obj;
            }
        } else {
            ki6Var2.b = message;
            zq6 zq6Var2 = ki6Var2.e.a;
            LatLng latLng2 = new LatLng(d, d2);
            zq6Var2.getClass();
            try {
                fvf fvfVar2 = (fvf) zq6Var2.a;
                Parcel R2 = fvfVar2.R();
                iud.b(R2, latLng2);
                fvfVar2.V(R2, 3);
                int i4 = (this.q0 > ki6Var2.a ? 1 : (this.q0 == ki6Var2.a ? 0 : -1));
                ki6Var = ki6Var2;
                if (i4 == 0) {
                    this.F.b(((wcf) org.telegram.messenger.a.j()).newCameraUpdateLatLng(ki6Var2.e.a()));
                    ki6Var = ki6Var2;
                }
            } catch (RemoteException e3) {
                t8d.j(e3);
                return null;
            }
        }
        c59 c59Var = this.O;
        if (c59Var != null) {
            c59Var.c(true);
        }
        S0();
        return ki6Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        fi6 fi6Var;
        long B0;
        fi6 fi6Var2;
        if (i == ru7.s) {
            removeSelfFromStack(true);
            return;
        }
        if (i == ru7.A4) {
            this.k0 = false;
            fi6 fi6Var3 = this.Q;
            if (fi6Var3 != null) {
                fi6Var3.O(false, false);
            }
            M0();
        } else if (i == ru7.B4) {
            this.k0 = true;
            fi6 fi6Var4 = this.Q;
            if (fi6Var4 != null) {
                fi6Var4.O(true, false);
            }
        } else if (i == ru7.I4) {
            fi6 fi6Var5 = this.Q;
            if (fi6Var5 != null) {
                fi6Var5.f();
            }
            S0();
        } else if (i == 1) {
            if (!((Boolean) objArr[2]).booleanValue() && ((Long) objArr[0]).longValue() == this.m0 && this.J0 != null) {
                ArrayList arrayList = (ArrayList) objArr[1];
                boolean z = false;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    ca7 ca7Var = (ca7) arrayList.get(i3);
                    boolean D3 = ca7Var.D3();
                    TLRPC.Message message = ca7Var.k;
                    if (D3) {
                        d0(message);
                        z = true;
                    } else if ((message.action instanceof TLRPC.TL_messageActionGeoProximityReached) && fi3.D(ca7.B0(message))) {
                        this.c.setImageResource(2131232220);
                        bq4 bq4Var = this.L;
                        if (bq4Var != null) {
                            bq4Var.E();
                            this.L = null;
                        }
                    }
                }
                if (z && (fi6Var2 = this.Q) != null) {
                    fi6Var2.N(this.o0);
                }
            }
        } else if (i == ru7.o0) {
            long longValue = ((Long) objArr[0]).longValue();
            if (longValue == this.m0 && this.J0 != null) {
                ArrayList arrayList2 = (ArrayList) objArr[1];
                boolean z2 = false;
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    ca7 ca7Var2 = (ca7) arrayList2.get(i4);
                    if (ca7Var2.D3()) {
                        TLRPC.Message message2 = ca7Var2.k;
                        TLRPC.Peer peer = message2.from_id;
                        if (peer != null) {
                            B0 = ca7.C1(peer);
                        } else {
                            B0 = ca7.B0(message2);
                        }
                        ki6 ki6Var = (ki6) this.p0.f(B0);
                        if (ki6Var != null) {
                            cj6 h = getLocationController().h(longValue);
                            if (h == null || h.b != ca7Var2.f1()) {
                                TLRPC.Message message3 = ca7Var2.k;
                                ki6Var.b = message3;
                                TLRPC.GeoPoint geoPoint = message3.media.geo;
                                mp5 mp5Var = new mp5(geoPoint.lat, geoPoint._long);
                                ki6Var.e.b(mp5Var);
                                if (this.q0 == ki6Var.a) {
                                    this.F.b(((wcf) org.telegram.messenger.a.j()).newCameraUpdateLatLng(ki6Var.e.a()));
                                }
                                z55 z55Var = ki6Var.f;
                                if (z55Var != null) {
                                    z55Var.a();
                                    ki6Var.f.b(mp5Var);
                                    int i5 = ca7Var2.k.media.heading;
                                    if (i5 != 0) {
                                        ki6Var.f.c(i5);
                                        if (!ki6Var.g) {
                                            ki6Var.f.a.a(d2e.b(2131231657));
                                            ki6Var.g = true;
                                        }
                                    } else if (ki6Var.g) {
                                        ki6Var.f.c(0.0f);
                                        ki6Var.f.a.a(d2e.b(2131231656));
                                        ki6Var.g = false;
                                    }
                                }
                            }
                            z2 = true;
                        }
                    }
                }
                if (z2 && (fi6Var = this.Q) != null) {
                    fi6Var.f();
                    c59 c59Var = this.O;
                    if (c59Var != null) {
                        c59Var.c(true);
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
            xv5 xv5Var = this.mSystemInsets;
            int i = xv5Var.b;
            int i2 = xv5Var.d;
            FrameLayout frameLayout = this.X;
            if (frameLayout != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
                int h = oh0.h(i) - am.M(6.0f);
                if (layoutParams.topMargin != h) {
                    layoutParams.topMargin = h;
                    this.X.requestLayout();
                }
            }
            this.R.setClipToPadding(false);
            this.R.setPadding(0, 0, 0, i2);
            ye9 ye9Var = this.S;
            if (ye9Var != null) {
                ye9Var.setClipToPadding(false);
                oh0.i(this.S, i, i2, a.getCurrentActionBarHeight(), 0);
            }
            if (this.fragmentView.getMeasuredHeight() > 0) {
                o0(false);
            }
        }
    }

    public final void f0(Canvas canvas, RectF rectF) {
        Canvas canvas2;
        f6a f6aVar;
        int i = jwb.h5;
        int themedColor = getThemedColor(i);
        Paint paint = this.g0;
        paint.setColor(themedColor);
        canvas.drawRect(rectF, paint);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        ye9 ye9Var = this.S;
        if (ye9Var != null && ye9Var.getVisibility() == 0) {
            ye9 ye9Var2 = this.S;
            em0.a(ye9Var2, canvas, rectF, ye9Var2, viewGroup);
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
            jp5 jp5Var = this.H;
            if (jp5Var != null) {
                f6aVar = (f6a) ((ao2) jp5Var).b;
            } else {
                f6aVar = null;
            }
            if (f6aVar != null && f6aVar.getParent() == this.P && f6aVar.getVisibility() == 0 && f6aVar.getAlpha() > 0.0f) {
                TextureView textureView = this.d0;
                RectF rectF2 = this.f0;
                if (textureView != null && textureView.isAttachedToWindow() && frc.c(this.d0, this.P, rectF2)) {
                    if (f6aVar.getAlpha() < 1.0f) {
                        canvas.saveLayerAlpha(rectF2, (int) (f6aVar.getAlpha() * 255.0f));
                    } else {
                        canvas.save();
                    }
                    canvas.translate(rectF2.left, rectF2.top);
                    this.d0.draw(canvas);
                    canvas.restore();
                } else if (this.e0 != null) {
                    rectF2.set(f6aVar.getX(), f6aVar.getY(), f6aVar.getX() + f6aVar.getWidth(), f6aVar.getY() + f6aVar.getHeight());
                    this.e0.a(canvas, rectF2, f6aVar.getAlpha());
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
            int M = am.M(22.0f) + a.getCurrentActionBarHeight() + this.mSystemInsets.b;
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
            bv bvVar = this.R;
            em0.a(bvVar, canvas2, rectF, bvVar, viewGroup);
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
        bv bvVar = this.R;
        if (bvVar != null) {
            bvVar.invalidate();
        }
        if (this.F != null) {
            if (am.B(getThemedColor(jwb.d6)) < 0.721f) {
                i = 2131624087;
            } else {
                i = 0;
            }
            boolean z = this.i0;
            if (i != 0) {
                if (!z) {
                    this.i0 = true;
                    this.F.i(((wcf) org.telegram.messenger.a.j()).loadRawResourceStyle(org.telegram.messenger.a.b, i));
                    bq4 bq4Var = this.L;
                    if (bq4Var != null) {
                        bq4Var.K(-1);
                        this.L.H(553648127);
                    }
                }
            } else if (z) {
                this.i0 = false;
                this.F.i(null);
                bq4 bq4Var2 = this.L;
                if (bq4Var2 != null) {
                    bq4Var2.K(-16777216);
                    this.L.H(536870912);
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
            arrayList.add(new jxb(undoViewArr[i], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.uj));
            i++;
        }
        arrayList.add(new jxb(this.R, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.h5));
        xta xtaVar = this.r;
        if (xtaVar != null) {
            editTextBoldCursor = xtaVar.getSearchField();
        } else {
            editTextBoldCursor = null;
        }
        arrayList.add(new jxb(editTextBoldCursor, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.j5));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.hj));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.ij));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.nj));
        arrayList.add(new jxb(this.R, 393216, new Class[]{sca.class}, new String[]{"imageView"}, (Drawable[]) null, (ixb) null, jwb.cj));
        arrayList.add(new jxb(this.R, 393216, new Class[]{sca.class}, new String[]{"imageView"}, (Drawable[]) null, (ixb) null, jwb.fj));
        arrayList.add(new jxb(this.R, 393248, new Class[]{sca.class}, new String[]{"imageView"}, (Drawable[]) null, (ixb) null, jwb.bj));
        arrayList.add(new jxb(this.R, 393248, new Class[]{sca.class}, new String[]{"imageView"}, (Drawable[]) null, (ixb) null, jwb.ej));
        arrayList.add(new jxb(this.R, 196608, new Class[]{ej6.class}, new String[]{"frameLayout"}, (Drawable[]) null, (ixb) null, jwb.Fi));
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
                    int i = jwb.L5;
                    alertDialog$Builder.l(2131624123, 72, getThemedColor(i), null);
                    alertDialog$Builder.m(i, getResourceProvider());
                    alertDialog$Builder.a.U = jh6.M0(2131749277, null);
                    alertDialog$Builder.j(jh6.M0(2131751765, null), new xh6(this, (byte) 5));
                    alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                    showDialog(alertDialog$Builder.a);
                    return false;
                }
            } catch (Exception e) {
                lf4.g(e, true);
                return true;
            }
        }
        return true;
    }

    public final void i0(int i) {
        v9f tcdVar;
        if (this.F == null) {
            return;
        }
        List<qp5> asList = Arrays.asList(new qp5[]{new Object(), new Object()});
        fp5 onCreateCircleOptions = ((wcf) org.telegram.messenger.a.j()).onCreateCircleOptions();
        double latitude = this.z0.getLatitude();
        double longitude = this.z0.getLongitude();
        xj2 xj2Var = (xj2) ((av4) onCreateCircleOptions).a;
        LatLng latLng = new LatLng(latitude, longitude);
        xj2Var.getClass();
        xj2Var.a = latLng;
        double d = i;
        xj2 xj2Var2 = (xj2) ((av4) onCreateCircleOptions).a;
        xj2Var2.b = d;
        if (t0()) {
            xj2Var2.d = -1771658281;
            xj2Var2.e = 476488663;
        } else {
            xj2Var2.d = -1774024971;
            xj2Var2.e = 474121973;
        }
        ArrayList arrayList = new ArrayList();
        for (qp5 qp5Var : asList) {
            if (qp5Var instanceof pp5) {
                arrayList.add(new f83(20.0f, (byte) 1));
            } else if (qp5Var instanceof op5) {
                arrayList.add(new f83(20.0f, (byte) 0));
            }
        }
        xj2Var2.r = arrayList;
        xj2Var2.c = 2.0f;
        a65 a65Var = this.F;
        it4 it4Var = a65Var.a;
        it4Var.getClass();
        try {
            pje pjeVar = (pje) it4Var.b;
            Parcel R = pjeVar.R();
            iud.b(R, xj2Var2);
            Parcel Q = pjeVar.Q(R, 35);
            IBinder readStrongBinder = Q.readStrongBinder();
            int i2 = l5f.b;
            if (readStrongBinder == null) {
                tcdVar = 0;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.ICircleDelegate");
                if (queryLocalInterface instanceof v9f) {
                    tcdVar = (v9f) queryLocalInterface;
                } else {
                    tcdVar = new tcd(readStrongBinder, "com.google.android.gms.maps.model.internal.ICircleDelegate", (byte) 6);
                }
            }
            Q.recycle();
            vj2 vj2Var = new vj2(tcdVar);
            bq4 bq4Var = new bq4(a65Var, vj2Var, false, (byte) 3);
            a65Var.c.put(vj2Var, bq4Var);
            this.L = bq4Var;
        } catch (RemoteException e) {
            t8d.j(e);
        }
    }

    @Override
    public final boolean isLightStatusBar() {
        if (vo2.h(getThemedColor(jwb.d6)) > 0.699999988079071d) {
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

    public final Bitmap j0(ki6 ki6Var) {
        Bitmap bitmap;
        Bitmap bitmap2 = null;
        try {
            Bitmap createBitmap = Bitmap.createBitmap(am.M(62.0f), am.M(85.0f), Bitmap.Config.ARGB_8888);
            try {
                createBitmap.eraseColor(0);
                Canvas canvas = new Canvas(createBitmap);
                Drawable drawable = org.telegram.messenger.a.b.getResources().getDrawable(2131231658);
                drawable.setBounds(0, 0, am.M(62.0f), am.M(85.0f));
                drawable.draw(canvas);
                Paint paint = new Paint(1);
                RectF rectF = new RectF();
                canvas.save();
                canvas.save();
                zc0 zc0Var = new zc0((ewb) null);
                TLRPC.User user = ki6Var.c;
                if (user != null) {
                    zc0Var.q(user);
                } else {
                    TLRPC.Chat chat = ki6Var.d;
                    if (chat != null) {
                        zc0Var.p(chat);
                    }
                }
                canvas.translate(am.M(6.0f), am.M(6.0f));
                zc0Var.setBounds(0, 0, am.M(50.0f), am.M(50.0f));
                zc0Var.draw(canvas);
                canvas.restore();
                ImageReceiver imageReceiver = ki6Var.h;
                if (imageReceiver != null && imageReceiver.C()) {
                    bitmap = ki6Var.h.n();
                } else {
                    bitmap = null;
                }
                if (bitmap != null && !bitmap.isRecycled()) {
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                    Matrix matrix = new Matrix();
                    float M = am.M(50.0f) / bitmap.getWidth();
                    matrix.postScale(M, M);
                    matrix.postTranslate(am.M(6.0f), am.M(6.0f));
                    paint.setShader(bitmapShader);
                    bitmapShader.setLocalMatrix(matrix);
                    rectF.set(am.M(6.0f), am.M(6.0f), am.M(56.0f), am.M(56.0f));
                    canvas.drawRoundRect(rectF, am.M(25.0f), am.M(25.0f), paint);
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
                lf4.g(th, true);
                return bitmap2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public boolean k0() {
        return this instanceof ov1;
    }

    public final void l0(ArrayList arrayList) {
        hp5 hp5Var;
        if (this.n0) {
            hp5Var = ((wcf) org.telegram.messenger.a.j()).onCreateLatLngBoundsBuilder();
        } else {
            hp5Var = null;
        }
        int currentTime = getConnectionsManager().getCurrentTime();
        for (int i = 0; i < arrayList.size(); i++) {
            TLRPC.Message message = (TLRPC.Message) arrayList.get(i);
            int i2 = message.date;
            TLRPC.MessageMedia messageMedia = message.media;
            int i3 = messageMedia.period;
            if (i2 + i3 > currentTime || i3 == Integer.MAX_VALUE) {
                if (hp5Var != null) {
                    TLRPC.GeoPoint geoPoint = messageMedia.geo;
                    ((w64) hp5Var).P(new mp5(geoPoint.lat, geoPoint._long));
                }
                d0(message);
                if (this.c.getVisibility() != 8 && ca7.C1(message.from_id) != getUserConfig().e()) {
                    this.c.setVisibility(0);
                    this.E = true;
                    this.c.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(180L).setListener(new ax4(this, (byte) 20)).start();
                }
            }
        }
        if (hp5Var != null) {
            if (this.n0) {
                this.R.A0(0, am.M(99.0f), null);
            }
            this.n0 = false;
            this.Q.N(this.o0);
            if (this.J0.D3()) {
                try {
                    w64 w64Var = (w64) hp5Var;
                    mp5 a = w64Var.I().a();
                    mp5 A0 = A0(a, 100.0d, 100.0d);
                    w64Var.P(A0(a, -100.0d, -100.0d));
                    w64Var.P(A0);
                    y55 I = w64Var.I();
                    if (arrayList.size() > 1) {
                        try {
                            ep5 newCameraUpdateLatLngBounds = ((wcf) org.telegram.messenger.a.j()).newCameraUpdateLatLngBounds(I, am.M(113.0f));
                            this.G = newCameraUpdateLatLngBounds;
                            this.F.h(newCameraUpdateLatLngBounds);
                            this.G = null;
                        } catch (Exception e) {
                            lf4.g(e, true);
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
                ki6 ki6Var = (ki6) arrayList2.get(i3);
                z55 z55Var = ki6Var.e;
                if (z55Var != null && (message = ki6Var.b) != null && (messageMedia = message.media) != null && ((i2 = messageMedia.period) == Integer.MAX_VALUE || message.date + i2 > i)) {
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
                arrayList.add(new mp5(location.getLatitude(), this.z0.getLongitude()));
            }
            if (arrayList.size() >= 2) {
                try {
                    hp5 onCreateLatLngBoundsBuilder = ((wcf) org.telegram.messenger.a.j()).onCreateLatLngBoundsBuilder();
                    int size2 = arrayList.size();
                    double d = -1.7976931348623157E308d;
                    int i4 = 0;
                    double d2 = Double.MAX_VALUE;
                    double d3 = Double.MAX_VALUE;
                    double d4 = -1.7976931348623157E308d;
                    while (i4 < size2) {
                        mp5 mp5Var = (mp5) arrayList.get(i4);
                        z2 = z4;
                        try {
                            ((w64) onCreateLatLngBoundsBuilder).P(mp5Var);
                            int i5 = size2;
                            z3 = true;
                            try {
                                double d5 = mp5Var.a;
                                if (d5 < d2) {
                                    d2 = d5;
                                }
                                if (d5 > d) {
                                    d = d5;
                                }
                                double d6 = mp5Var.b;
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
                                lf4.g(e, z3);
                                return z2;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            z3 = true;
                            lf4.g(e, z3);
                            return z2;
                        }
                    }
                    z2 = z4;
                    z3 = true;
                    double d7 = (d2 + d) / 2.0d;
                    double d8 = (d3 + d4) / 2.0d;
                    double radians = Math.toRadians(d4 - d3) * 6366198.0d * Math.cos(Math.toRadians(d7));
                    if (Math.toRadians(d - d2) * 6366198.0d < 30.0d || radians < 30.0d) {
                        w64 w64Var = (w64) onCreateLatLngBoundsBuilder;
                        w64Var.P(new mp5(1.3499999414033853E-4d + d7, d8 + Math.toDegrees(15.0d / (Math.cos(Math.toRadians(d7)) * 6366198.0d))));
                        w64Var.P(new mp5(d7 - 1.3499999414033853E-4d, d8 + Math.toDegrees((-15.0d) / (Math.cos(Math.toRadians(d7)) * 6366198.0d))));
                    }
                    this.F.c(((wcf) org.telegram.messenger.a.j()).newCameraUpdateLatLngBounds(((w64) onCreateLatLngBoundsBuilder).I(), am.M(60.0f)));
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
                    this.O0 = xz6.x(66.0f, measuredHeight, i2);
                } else if (b == 2) {
                    this.O0 = xz6.x(73.0f, measuredHeight, i2);
                } else {
                    this.O0 = xz6.x(66.0f, measuredHeight, i2);
                }
                ii6 ii6Var = this.R0;
                if (ii6Var != null && ii6Var.Y(8) > 0) {
                    this.O0 -= am.M(200.0f);
                }
                this.c0 = am.M(100.0f) + (measuredHeight - this.O0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.P.getLayoutParams();
                layoutParams.height = am.M(29.0f) + this.O0;
                this.P.setLayoutParams(layoutParams);
                this.Q.P(this.O0);
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ((f6a) ((ao2) this.H).b).getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = q0();
                    a65 a65Var = this.F;
                    if (a65Var != null) {
                        a65Var.n(am.M(70.0f), 0, am.M(70.0f), p0());
                    }
                    ((f6a) ((ao2) this.H).b).setLayoutParams(layoutParams2);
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
                    this.V.g1(0, -am.M(i));
                    O0(false);
                    this.R.post(new nx1(this, i, (byte) 3));
                    return;
                }
                O0(false);
            }
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        c59 c59Var = this.O;
        if (c59Var != null) {
            if (z) {
                c59Var.a();
                return false;
            }
        } else {
            jp5 jp5Var = this.H;
            if (jp5Var != null && ((GLSurfaceView) ((ao2) jp5Var).f) != null && !this.J) {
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
        getNotificationCenter().b(this, ru7.s);
        ru7.e().b(this, ru7.A4);
        ru7.e().b(this, ru7.B4);
        ru7.e().b(this, ru7.I4);
        ca7 ca7Var = this.J0;
        if (ca7Var != null && ca7Var.D3()) {
            getNotificationCenter().b(this, 1);
            getNotificationCenter().b(this, ru7.o0);
        }
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        gq6 gq6Var = this.e0;
        if (gq6Var != null) {
            gq6Var.i = true;
            gq6Var.g = false;
            gq6Var.f();
            gq6Var.d = null;
            gq6Var.e = null;
            gq6Var.f = null;
        }
        ru7.e().n(this, ru7.A4);
        ru7.e().n(this, ru7.B4);
        ru7.e().n(this, ru7.I4);
        getNotificationCenter().n(this, ru7.s);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, ru7.o0);
        N0();
        if (this.G0 != null) {
            try {
                ((wo3) org.telegram.messenger.a.i()).removeLocationUpdates(this.G0);
            } catch (Exception e) {
                lf4.g(e, true);
            }
        }
        this.C0 = null;
        this.D0 = null;
        try {
            jp5 jp5Var = this.H;
            if (jp5Var != null) {
                ((ao2) jp5Var).z();
            }
        } catch (Exception e2) {
            lf4.g(e2, true);
        }
        UndoView undoView = this.x[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        fi6 fi6Var = this.Q;
        if (fi6Var != null) {
            fi6Var.F();
        }
        f62 f62Var = this.T;
        if (f62Var != null) {
            f62Var.F();
        }
        yh6 yh6Var = this.Q0;
        if (yh6Var != null) {
            am.r(yh6Var);
            this.Q0 = null;
        }
        ArrayList arrayList = this.o0;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ki6 ki6Var = (ki6) arrayList.get(i);
            ImageReceiver imageReceiver = ki6Var.h;
            if (imageReceiver != null) {
                imageReceiver.K();
                ki6Var.h = null;
            }
        }
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        e0();
    }

    @Override
    public final void onLowMemory() {
        op9 op9Var;
        super.onLowMemory();
        jp5 jp5Var = this.H;
        if (jp5Var != null && this.x0 && (op9Var = (op9) ((x5c) ((f6a) ((ao2) jp5Var).b).b).b) != null) {
            try {
                x9f x9fVar = (x9f) op9Var.c;
                x9fVar.V(x9fVar.R(), 6);
            } catch (RemoteException e) {
                t8d.j(e);
            }
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        jp5 jp5Var = this.H;
        if (jp5Var != null && this.x0) {
            try {
                ((ao2) jp5Var).A();
            } catch (Exception e) {
                lf4.g(e, true);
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
                ((wo3) org.telegram.messenger.a.i()).removeLocationUpdates(this.G0);
            } catch (Exception e2) {
                lf4.g(e2, true);
            }
        }
        Q0();
    }

    @Override
    public final void onResume() {
        Activity parentActivity;
        super.onResume();
        am.Y2(getParentActivity(), this.classGuid);
        am.B2(getParentActivity(), this.classGuid);
        jp5 jp5Var = this.H;
        if (jp5Var != null && this.x0) {
            try {
                ((ao2) jp5Var).B();
            } catch (Throwable th) {
                lf4.g(th, true);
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
        yh6 yh6Var = this.Q0;
        if (yh6Var != null) {
            am.r(yh6Var);
            am.g3(this.Q0, 5000L);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            g0();
        } catch (Exception e) {
            lf4.g(e, true);
        }
        try {
            xta xtaVar = this.r;
            if (xtaVar != null && xtaVar.getSearchField() != null) {
                this.r.getSearchField().setCursorColor(getThemedColor(jwb.j5));
            }
        } catch (Exception e2) {
            lf4.g(e2, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && !z2) {
            try {
                if (((f6a) ((ao2) this.H).b).getParent() instanceof ViewGroup) {
                    ((ViewGroup) ((f6a) ((ao2) this.H).b).getParent()).removeView((f6a) ((ao2) this.H).b);
                }
            } catch (Exception unused) {
            }
            b6 b6Var = this.P;
            if (b6Var != null) {
                b6Var.addView((f6a) ((ao2) this.H).b, 0, b1f.e(-1, q0(), 51));
                O0(false);
                z0();
                E0();
                return;
            }
            View view = this.fragmentView;
            if (view != null) {
                ((FrameLayout) view).addView((f6a) ((ao2) this.H).b, 0, b1f.e(-1, -1, 51));
            }
        }
    }

    public final int p0() {
        return am.M(10.0f) + this.h0 + this.c0;
    }

    public final int q0() {
        return am.M(10.0f) + this.O0 + this.c0;
    }

    public final boolean r0() {
        ArrayList arrayList = (ArrayList) getLocationController().c.f(ca7.B0(this.J0.k));
        if (arrayList != null && arrayList.isEmpty()) {
            l0(arrayList);
        } else {
            arrayList = null;
        }
        if (fi3.y(this.m0)) {
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-this.m0));
            if (ve2.T(M0) && !M0.megagroup) {
                return false;
            }
        }
        TLRPC.TL_messages_getRecentLocations tL_messages_getRecentLocations = new TLRPC.TL_messages_getRecentLocations();
        long B0 = ca7.B0(this.J0.k);
        tL_messages_getRecentLocations.peer = getMessagesController().j1(B0);
        tL_messages_getRecentLocations.limit = 100;
        getConnectionsManager().sendRequest(tL_messages_getRecentLocations, new dx2(this, B0, (byte) 1));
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
        if ((getResourceProvider() == null && jwb.I.o()) || am.B(getThemedColor(jwb.d6)) < 0.721f) {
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
            a65Var2.b(((wcf) j).newCameraUpdateLatLngZoom(new mp5(geoPoint.lat, geoPoint._long), f2));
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
        yh6 yh6Var;
        getLocationController().j(this.m0);
        if (!this.isPaused && (yh6Var = this.Q0) != null) {
            am.g3(yh6Var, 5000L);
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
            cj6 h = getLocationController().h(this.m0);
            if (h != null) {
                TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
                tL_messages_editMessage.peer = getMessagesController().j1(h.a);
                tL_messages_editMessage.id = h.b;
                tL_messages_editMessage.flags |= 16384;
                TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
                tL_messages_editMessage.media = tL_inputMediaGeoLive;
                tL_inputMediaGeoLive.stopped = false;
                tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPoint();
                Location location = dj6.f(this.currentAccount).s;
                tL_messages_editMessage.media.geo_point.lat = am.c0(location.getLatitude());
                tL_messages_editMessage.media.geo_point._long = am.c0(location.getLongitude());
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
                inputMedia.heading = dj6.e(location);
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
                ca7 ca7Var = h.h;
                if (ca7Var != null && (message = ca7Var.k) != null && (messageMedia = message.media) != null) {
                    messageMedia.period = i2;
                    getMessagesStorage().t1(h.h.k, null, null, true);
                }
                getConnectionsManager().sendRequest(tL_messages_editMessage, null);
                ru7.e().k(ru7.I4, new Object[0]);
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
        if (imageView != null && imageView.getVisibility() == 0 && !this.E && (i = (e1 = li7.e1()).getInt("proximityhint", 0)) < 3) {
            e1.edit().putInt("proximityhint", i + 1).commit();
            if (fi3.D(this.m0)) {
                this.s.u(jh6.a0("ProximityTooltioUser", null, 2131746270, rjc.k(getMessagesController().X1(Long.valueOf(this.m0)), true)));
            } else {
                this.s.u(jh6.M0(2131746271, null));
            }
            this.s.w();
        }
    }
}
