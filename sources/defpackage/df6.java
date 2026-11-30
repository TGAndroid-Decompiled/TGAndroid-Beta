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
import android.graphics.Rect;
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
public class df6 extends e implements hq7 {
    public Location A0;
    public int B0;
    public aq2 C0;
    public o25 D0;
    public boolean E;
    public boolean E0;
    public p25 F;
    public tl5 F0;
    public vl5 G;
    public le6 G0;
    public am5 H;
    public TLRPC.TL_channelLocation H0;
    public vl5 I;
    public TLRPC.TL_channelLocation I0;
    public boolean J;
    public a77 J0;
    public float K;
    public boolean K0;
    public ao4 L;
    public boolean L0;
    public double M;
    public ze6 M0;
    public boolean N;
    public final byte N0;
    public q09 O;
    public int O0;
    public b6 P;
    public xe6 P0;
    public te6 Q;
    public me6 Q0;
    public fu R;
    public we6 R0;
    public ra9 S;
    public p75 S0;
    public v42 T;
    public TL_stories.MediaArea T0;
    public View U;
    public boolean U0;
    public e76 V;
    public boolean V0;
    public kpa W;
    public Boolean W0;
    public FrameLayout X;
    public FrameLayout Y;
    public jl0 Z;
    public ImageView a;
    public final RectF a0;
    public TextView b;
    public int b0;
    public ImageView c;
    public int c0;
    public kpa d;
    public TextureView d0;
    public LinearLayout e;
    public sm6 e0;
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
    public final ik6 p0;
    public long q0;
    public kpa r;
    public boolean r0;
    public ni5 s;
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

    public df6(int i) {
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
        this.p0 = new ik6();
        this.q0 = -1L;
        this.t0 = true;
        this.O0 = (hl.q.x - a.getCurrentActionBarHeight()) - hl.M(66.0f);
        this.V0 = true;
        this.N0 = i;
        hl.b0();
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

    public static dm5 y0(dm5 dm5Var, double d, double d2) {
        double d3 = dm5Var.a;
        return new dm5(d3 + Math.toDegrees(d / 6366198.0d), dm5Var.b + Math.toDegrees(d2 / (Math.cos(Math.toRadians(d3)) * 6366198.0d)));
    }

    public final void A0(ye6 ye6Var) {
        double d;
        double d2;
        TLRPC.Message message;
        if (ye6Var != null && (message = ye6Var.b) != null) {
            TLRPC.GeoPoint geoPoint = message.media.geo;
            d = geoPoint.lat;
            d2 = geoPoint._long;
        } else {
            a77 a77Var = this.J0;
            if (a77Var != null) {
                TLRPC.GeoPoint geoPoint2 = a77Var.k.media.geo;
                d = geoPoint2.lat;
                d2 = geoPoint2._long;
            } else {
                TLRPC.GeoPoint geoPoint3 = this.H0.geo_point;
                d = geoPoint3.lat;
                d2 = geoPoint3._long;
            }
        }
        boolean z = g11.a;
        org.telegram.messenger.a.q();
        if (this.z0 != null) {
            try {
                getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(Locale.US, "http://maps.google.com/maps?saddr=%f,%f&daddr=%f,%f", Double.valueOf(this.z0.getLatitude()), Double.valueOf(this.z0.getLongitude()), Double.valueOf(d), Double.valueOf(d2)))));
                return;
            } catch (Exception e) {
                ed4.g(e, true);
                return;
            }
        }
        try {
            getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(Locale.US, "http://maps.google.com/maps?saddr=&daddr=%f,%f", Double.valueOf(d), Double.valueOf(d2)))));
        } catch (Exception e2) {
            ed4.g(e2, true);
        }
    }

    public final void B0(final boolean z) {
        final TLRPC.User user;
        if (this.M0 != null && !i0() && getParentActivity() != null && this.z0 != null && f0()) {
            if (ig3.D(this.m0)) {
                user = getMessagesController().X1(Long.valueOf(this.m0));
            } else {
                user = null;
            }
            showDialog(jj.B(getParentActivity(), z, user, new oh7() {
                @Override
                public final void a(int i) {
                    boolean z2 = z;
                    df6.this.v0(i, user, z2);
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
                st stVar = (st) ((km2) this.H).b;
                TextureView textureView2 = (TextureView) k0(stVar, TextureView.class);
                this.d0 = textureView2;
                sm6 sm6Var = this.e0;
                if (textureView2 == null) {
                    surfaceView2 = (SurfaceView) k0(stVar, SurfaceView.class);
                } else {
                    surfaceView2 = null;
                }
                if (sm6Var.d != surfaceView2) {
                    sm6Var.d = surfaceView2;
                    sm6Var.a();
                }
                TextureView textureView3 = this.d0;
                if (textureView3 != null) {
                    TextureView.SurfaceTextureListener surfaceTextureListener = textureView3.getSurfaceTextureListener();
                    if (!(surfaceTextureListener instanceof af6)) {
                        this.d0.setSurfaceTextureListener(new af6(this, surfaceTextureListener));
                    }
                }
                O0();
            }
            TextureView textureView4 = this.d0;
            if (textureView4 == null) {
                this.e0.a();
                return;
            }
            TextureView.SurfaceTextureListener surfaceTextureListener2 = textureView4.getSurfaceTextureListener();
            if (!(surfaceTextureListener2 instanceof af6)) {
                this.d0.setSurfaceTextureListener(new af6(this, surfaceTextureListener2));
            }
        }
    }

    public final void D0(Location location) {
        if (location == null) {
            return;
        }
        this.z0 = new Location(location);
        ye6 ye6Var = (ye6) this.p0.f(getUserConfig().e());
        qf6 h = getLocationController().h(this.m0);
        if (ye6Var != null && h != null && ye6Var.b.id == h.b) {
            dm5 dm5Var = new dm5(location.getLatitude(), location.getLongitude());
            ye6Var.e.b(dm5Var);
            o25 o25Var = ye6Var.f;
            if (o25Var != null) {
                o25Var.b(dm5Var);
            }
            if (this.q0 == ye6Var.a) {
                this.F.b(((o8f) org.telegram.messenger.a.j()).newCameraUpdateLatLng(ye6Var.e.a()));
            }
        }
        if (this.J0 == null && this.H0 == null && this.F != null) {
            dm5 dm5Var2 = new dm5(location.getLatitude(), location.getLongitude());
            te6 te6Var = this.Q;
            if (te6Var != null) {
                te6Var.M(this.z0);
            }
            if (!this.K0) {
                this.A0 = new Location(location);
                if (this.L0) {
                    this.F.b(((o8f) org.telegram.messenger.a.j()).newCameraUpdateLatLng(dm5Var2));
                } else {
                    this.L0 = true;
                    this.F.h(((o8f) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(dm5Var2, this.F.e() - 4.0f));
                }
            }
        } else {
            this.Q.M(this.z0);
        }
        q09 q09Var = this.O;
        if (q09Var != null) {
            q09Var.c(true);
        }
        ao4 ao4Var = this.L;
        if (ao4Var != null) {
            double latitude = this.z0.getLatitude();
            double longitude = this.z0.getLongitude();
            gi2 gi2Var = (gi2) ao4Var.b;
            LatLng latLng = new LatLng(latitude, longitude);
            gi2Var.getClass();
            try {
                vve vveVar = (vve) gi2Var.a;
                Parcel R = vveVar.R();
                ypd.b(R, latLng);
                vveVar.V(R, 3);
            } catch (RemoteException e) {
                p4d.k(e);
                return;
            }
        }
        aq2 aq2Var = this.C0;
        if (aq2Var != null) {
            aq2Var.a(this.z0);
        }
        P0(true);
        Q0();
    }

    public final void E0(View view) {
        jl0 c = getBaseSimpleGlass().c.c(view, null, false);
        c.q(cyd.l(getResourceProvider()));
        c.s(hl.M(23.0f));
        c.r(hl.M(6.0f));
        view.setBackground(c);
        c3f.a(view);
    }

    public final void F0(a77 a77Var) {
        this.J0 = a77Var;
        this.m0 = a77.B0(a77Var.k);
    }

    public final void G0(ye6 ye6Var) {
        if (ye6Var.h == null) {
            TLRPC.User user = ye6Var.c;
            TLRPC.Chat chat = ye6Var.d;
            if (user == null && chat == 0) {
                return;
            }
            rb0 rb0Var = new rb0((trb) null);
            if (user != null) {
                rb0Var.q(user);
            } else {
                rb0Var.p(chat);
            }
            ImageReceiver imageReceiver = new ImageReceiver(null);
            imageReceiver.d = this.currentAccount;
            imageReceiver.h1 = new g44(this, ye6Var, (byte) 19);
            imageReceiver.I();
            if (user == null) {
                user = chat;
            }
            imageReceiver.U(user, rb0Var, null);
            ye6Var.h = imageReceiver;
        }
    }

    public final void H0(int i, int i2, TLRPC.User user) {
        TLRPC.TL_messageMediaGeoLive tL_messageMediaGeoLive = new TLRPC.TL_messageMediaGeoLive();
        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
        tL_messageMediaGeoLive.geo = tL_geoPoint;
        tL_geoPoint.lat = hl.c0(this.z0.getLatitude());
        tL_messageMediaGeoLive.geo._long = hl.c0(this.z0.getLongitude());
        tL_messageMediaGeoLive.heading = rf6.e(this.z0);
        int i3 = tL_messageMediaGeoLive.flags;
        tL_messageMediaGeoLive.period = i;
        tL_messageMediaGeoLive.proximity_notification_radius = i2;
        tL_messageMediaGeoLive.flags = i3 | 9;
        this.M0.b(tL_messageMediaGeoLive, this.N0, true, 0, 0L);
        if (i2 > 0) {
            this.O.M = true;
            this.c.setImageResource(2131232219);
            q09 q09Var = this.O;
            if (q09Var != null) {
                q09Var.a();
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
        scaleX.scaleY(f4).setInterpolator(v43.h).setDuration(420L).withEndAction(new vec((byte) 24, this, z)).start();
    }

    public final void J0() {
        if (this.F != null && this.y0) {
            aq2 aq2Var = this.C0;
            if (aq2Var == null) {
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
                        aq2Var = new aq2(new le6(this, (byte) 3));
                        this.C0 = aq2Var;
                    } else {
                        return;
                    }
                } catch (Exception e) {
                    ed4.g(e, true);
                    return;
                }
            }
            aq2Var.a(this.z0);
            aq2 aq2Var2 = this.C0;
            if (!aq2Var2.f) {
                try {
                    if (aq2Var2.b == null) {
                        SensorManager sensorManager2 = (SensorManager) org.telegram.messenger.a.b.getSystemService("sensor");
                        aq2Var2.b = sensorManager2;
                        if (sensorManager2 != null) {
                            Sensor defaultSensor = sensorManager2.getDefaultSensor(11);
                            aq2Var2.c = defaultSensor;
                            if (defaultSensor == null) {
                                aq2Var2.d = aq2Var2.b.getDefaultSensor(1);
                                aq2Var2.e = aq2Var2.b.getDefaultSensor(2);
                            }
                        } else {
                            return;
                        }
                    }
                    Sensor sensor = aq2Var2.c;
                    if (sensor != null) {
                        aq2Var2.b.registerListener(aq2Var2, sensor, 1);
                    } else {
                        Sensor sensor2 = aq2Var2.d;
                        if (sensor2 != null && aq2Var2.e != null) {
                            aq2Var2.b.registerListener(aq2Var2, sensor2, 1);
                            aq2Var2.b.registerListener(aq2Var2, aq2Var2.e, 1);
                        } else {
                            return;
                        }
                    }
                    aq2Var2.f = true;
                    aq2Var2.I = 0L;
                } catch (Exception e2) {
                    ed4.g(e2, true);
                }
            }
        }
    }

    public final void K0() {
        if (this.y0 && !this.k0) {
            if (this.G0 == null) {
                tl5 onCreateLocationRequest = ((cn3) org.telegram.messenger.a.i()).onCreateLocationRequest();
                this.F0 = onCreateLocationRequest;
                ((k25) onCreateLocationRequest).c();
                ((k25) this.F0).b();
                ((k25) this.F0).a();
                this.G0 = new le6(this, (byte) 2);
            }
            try {
                ((cn3) org.telegram.messenger.a.i()).requestLocationUpdates(this.F0, this.G0);
            } catch (Exception e) {
                ed4.g(e, true);
            }
        }
    }

    public final void L0() {
        aq2 aq2Var = this.C0;
        if (aq2Var != null && aq2Var.f) {
            aq2Var.f = false;
            aq2Var.x = false;
            try {
                aq2Var.b.unregisterListener(aq2Var);
            } catch (Exception e) {
                ed4.g(e, true);
            }
        }
    }

    public final void M0(boolean z) {
        int i;
        int i2;
        FrameLayout.LayoutParams layoutParams;
        int i3;
        ub9 L = this.R.L(0);
        if (L != null) {
            i = (int) L.a.getY();
            i2 = Math.min(i, 0) + this.O0;
            this.b0 = (this.O0 + i) - this.h0;
        } else {
            i = -this.P.getMeasuredHeight();
            this.b0 = -hl.M(41.0f);
            i2 = 0;
        }
        this.R.invalidate();
        if (((FrameLayout.LayoutParams) this.P.getLayoutParams()) != null) {
            am5 am5Var = this.H;
            int i4 = 4;
            if (i2 <= 0) {
                if (((st) ((km2) am5Var).b).getVisibility() == 0) {
                    ((st) ((km2) this.H).b).setVisibility(4);
                    this.P.setVisibility(4);
                }
            } else if (((st) ((km2) am5Var).b).getVisibility() == 4) {
                ((st) ((km2) this.H).b).setVisibility(0);
                this.P.setVisibility(0);
            }
            this.P.setTranslationY(Math.min(0, i));
            int i5 = -i;
            ((st) ((km2) this.H).b).setTranslationY(Math.max(0, i5 / 2));
            FrameLayout frameLayout = this.X;
            float f = 48.0f;
            if (frameLayout != null) {
                frameLayout.setTranslationY(-Math.min(0, i));
                float l = Utilities.l((uv6.y(53.0f, i2 - this.h0, hl.M(46.0f) + eg0.f(this.mSystemInsets.b)) - hl.M(7.0f)) / hl.M(48.0f));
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
                int M = ((i2 / 2) + (i5 - hl.M(f))) - (this.h0 / 2);
                this.B0 = M;
                view.setTranslationY(M);
            }
            if (!z && (layoutParams = (FrameLayout.LayoutParams) ((st) ((km2) this.H).b).getLayoutParams()) != null && layoutParams.height != o0()) {
                layoutParams.height = o0();
                p25 p25Var = this.F;
                if (p25Var != null) {
                    p25Var.n(hl.M(70.0f), 0, hl.M(70.0f), n0());
                }
                ((st) ((km2) this.H).b).setLayoutParams(layoutParams);
            }
        }
    }

    public final void N0() {
        if (this.u0) {
            boolean z = this.w0;
            ra9 ra9Var = this.S;
            if (z) {
                ra9Var.setEmptyView(null);
                this.e.setVisibility(8);
                this.S.setVisibility(8);
                return;
            }
            ra9Var.setEmptyView(this.e);
            return;
        }
        this.e.setVisibility(8);
    }

    public final void O0() {
        am5 am5Var;
        boolean z;
        b6 b6Var;
        sm6 sm6Var = this.e0;
        if (sm6Var != null && (am5Var = this.H) != null) {
            st stVar = (st) ((km2) am5Var).b;
            if (this.d0 == null && this.y0 && !isFinishing() && (b6Var = this.P) != null && b6Var.getVisibility() == 0 && stVar.getParent() != null && stVar.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (sm6Var.g != z) {
                sm6Var.g = z;
                if (z) {
                    sm6Var.a();
                } else {
                    sm6Var.d();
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
            aq2 aq2Var = this.C0;
            if (aq2Var != null && aq2Var.H) {
                z2 = true;
            } else {
                z2 = false;
            }
            try {
                o25 o25Var = this.D0;
                int i2 = 2131231656;
                if (o25Var == null) {
                    yj3 yj3Var = (yj3) ((o8f) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                    ((mn6) yj3Var.b).a = new LatLng(this.z0.getLatitude(), this.z0.getLongitude());
                    mn6 mn6Var = (mn6) yj3Var.b;
                    mn6Var.r = true;
                    mn6Var.e = 0.5f;
                    mn6Var.f = 0.5f;
                    if (z2) {
                        i = 2131231657;
                    } else {
                        i = 2131231656;
                    }
                    mn6Var.d = txd.b(i);
                    this.D0 = this.F.a(yj3Var);
                    this.E0 = z2;
                } else if (z) {
                    double latitude = location.getLatitude();
                    double longitude = this.z0.getLongitude();
                    ln6 ln6Var = o25Var.a;
                    LatLng latLng = new LatLng(latitude, longitude);
                    ln6Var.getClass();
                    try {
                        wqf wqfVar = (wqf) ln6Var.a;
                        Parcel R = wqfVar.R();
                        ypd.b(R, latLng);
                        wqfVar.V(R, 3);
                    } catch (RemoteException e) {
                        throw new RuntimeException(e);
                    }
                }
                o25 o25Var2 = this.D0;
                if (o25Var2 != null) {
                    if (z2 != this.E0) {
                        if (z2) {
                            i2 = 2131231657;
                        }
                        o25Var2.a.a(txd.b(i2));
                        this.E0 = z2;
                    }
                    o25 o25Var3 = this.D0;
                    if (z2) {
                        f = this.C0.G;
                    } else {
                        f = 0.0f;
                    }
                    o25Var3.c(f);
                }
            } catch (Exception e2) {
                ed4.g(e2, true);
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
            TLRPC.Message message = ((ye6) arrayList.get(i4)).b;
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
        hashSet.add(Integer.valueOf(xrb.A6));
        hashSet.add(Integer.valueOf(xrb.G6));
        hashSet.add(Integer.valueOf(xrb.n5));
        hashSet.add(Integer.valueOf(xrb.a7));
        hashSet.add(Integer.valueOf(xrb.b7));
        hashSet.add(Integer.valueOf(xrb.Ji));
        hashSet.add(Integer.valueOf(xrb.fj));
        hashSet.add(Integer.valueOf(xrb.ij));
        hashSet.add(Integer.valueOf(xrb.U7));
        hashSet.add(Integer.valueOf(xrb.T7));
        hashSet.add(Integer.valueOf(xrb.S7));
        hashSet.add(Integer.valueOf(xrb.R7));
        hashSet.add(Integer.valueOf(xrb.Q7));
        hashSet.add(Integer.valueOf(xrb.P7));
        hashSet.add(Integer.valueOf(xrb.O7));
        hashSet.add(Integer.valueOf(xrb.J7));
        hashSet.add(Integer.valueOf(xrb.d7));
        hashSet.add(Integer.valueOf(xrb.i6));
        hashSet.add(Integer.valueOf(xrb.yj));
        hashSet.add(Integer.valueOf(xrb.wj));
        hashSet.add(Integer.valueOf(xrb.xj));
    }

    public final ye6 b0(TLRPC.Message message) {
        ye6 ye6Var;
        TLRPC.GeoPoint geoPoint = message.media.geo;
        double d = geoPoint.lat;
        double d2 = geoPoint._long;
        long B1 = a77.B1(message.from_id);
        ik6 ik6Var = this.p0;
        ye6 ye6Var2 = (ye6) ik6Var.f(B1);
        if (ye6Var2 == null) {
            ?? obj = new Object();
            obj.b = message;
            if (message.from_id instanceof TLRPC.TL_peerUser) {
                obj.c = getMessagesController().X1(Long.valueOf(obj.b.from_id.user_id));
                obj.a = obj.b.from_id.user_id;
            } else {
                long B0 = a77.B0(message);
                if (ig3.D(B0)) {
                    obj.c = getMessagesController().X1(Long.valueOf(B0));
                } else {
                    obj.d = getMessagesController().M0(Long.valueOf(-B0));
                }
                obj.a = B0;
            }
            G0(obj);
            try {
                yj3 yj3Var = (yj3) ((o8f) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                mn6 mn6Var = (mn6) yj3Var.b;
                ((mn6) yj3Var.b).a = new LatLng(d, d2);
                Bitmap h0 = h0(obj);
                ye6Var = obj;
                if (h0 != null) {
                    mn6Var.d = txd.a(h0);
                    mn6Var.e = 0.5f;
                    mn6Var.f = 0.8010882f;
                    obj.e = this.F.a(yj3Var);
                    if (!jfc.D(obj.c)) {
                        yj3 yj3Var2 = (yj3) ((o8f) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                        ((mn6) yj3Var2.b).a = new LatLng(d, d2);
                        mn6 mn6Var2 = (mn6) yj3Var2.b;
                        mn6Var2.r = true;
                        mn6Var2.e = 0.5f;
                        mn6Var2.f = 0.5f;
                        o25 a = this.F.a(yj3Var2);
                        obj.f = a;
                        int i = message.media.heading;
                        if (i != 0) {
                            a.c(i);
                            obj.f.a.a(txd.b(2131231657));
                            obj.g = true;
                        } else {
                            a.c(0.0f);
                            obj.f.a.a(txd.b(2131231656));
                            obj.g = false;
                        }
                    }
                    this.o0.add(obj);
                    ik6Var.k(obj.a, obj);
                    qf6 h = getLocationController().h(this.m0);
                    int i2 = (obj.a > getUserConfig().e() ? 1 : (obj.a == getUserConfig().e() ? 0 : -1));
                    ye6Var = obj;
                    ye6Var = obj;
                    if (i2 == 0 && h != null) {
                        int i3 = obj.b.id;
                        ye6Var = obj;
                        if (i3 == h.b) {
                            Location location = this.z0;
                            ye6Var = obj;
                            if (location != null) {
                                double latitude = location.getLatitude();
                                double longitude = this.z0.getLongitude();
                                ln6 ln6Var = obj.e.a;
                                LatLng latLng = new LatLng(latitude, longitude);
                                ln6Var.getClass();
                                try {
                                    wqf wqfVar = (wqf) ln6Var.a;
                                    Parcel R = wqfVar.R();
                                    ypd.b(R, latLng);
                                    wqfVar.V(R, 3);
                                    ye6Var = obj;
                                } catch (RemoteException e) {
                                    throw new RuntimeException(e);
                                }
                            }
                        }
                    }
                }
            } catch (Exception e2) {
                ed4.g(e2, true);
                ye6Var = obj;
            }
        } else {
            ye6Var2.b = message;
            ln6 ln6Var2 = ye6Var2.e.a;
            LatLng latLng2 = new LatLng(d, d2);
            ln6Var2.getClass();
            try {
                wqf wqfVar2 = (wqf) ln6Var2.a;
                Parcel R2 = wqfVar2.R();
                ypd.b(R2, latLng2);
                wqfVar2.V(R2, 3);
                int i4 = (this.q0 > ye6Var2.a ? 1 : (this.q0 == ye6Var2.a ? 0 : -1));
                ye6Var = ye6Var2;
                if (i4 == 0) {
                    this.F.b(((o8f) org.telegram.messenger.a.j()).newCameraUpdateLatLng(ye6Var2.e.a()));
                    ye6Var = ye6Var2;
                }
            } catch (RemoteException e3) {
                p4d.k(e3);
                return null;
            }
        }
        q09 q09Var = this.O;
        if (q09Var != null) {
            q09Var.c(true);
        }
        Q0();
        return ye6Var;
    }

    public final void c0() {
        if (this.fragmentView != null && this.R != null) {
            os5 os5Var = this.mSystemInsets;
            int i = os5Var.b;
            int i2 = os5Var.d;
            FrameLayout frameLayout = this.X;
            if (frameLayout != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
                int f = eg0.f(i) - hl.M(6.0f);
                if (layoutParams.topMargin != f) {
                    layoutParams.topMargin = f;
                    this.X.requestLayout();
                }
            }
            this.R.setClipToPadding(false);
            this.R.setPadding(0, 0, 0, i2);
            ra9 ra9Var = this.S;
            if (ra9Var != null) {
                ra9Var.setClipToPadding(false);
                eg0.g(this.S, i, i2, a.getCurrentActionBarHeight(), 0);
            }
            if (this.fragmentView.getMeasuredHeight() > 0) {
                m0(false);
            }
        }
    }

    @Override
    public final android.view.View createView(android.content.Context r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.df6.createView(android.content.Context):android.view.View");
    }

    public final void d0(Canvas canvas, RectF rectF) {
        st stVar;
        int i = xrb.h5;
        int themedColor = getThemedColor(i);
        Paint paint = this.g0;
        paint.setColor(themedColor);
        canvas.drawRect(rectF, paint);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        ra9 ra9Var = this.S;
        if (ra9Var != null && ra9Var.getVisibility() == 0) {
            ra9 ra9Var2 = this.S;
            uk0.a(ra9Var2, canvas, rectF, ra9Var2, viewGroup);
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
            am5 am5Var = this.H;
            if (am5Var != null) {
                stVar = (st) ((km2) am5Var).b;
            } else {
                stVar = null;
            }
            if (stVar != null && stVar.getParent() == this.P && stVar.getVisibility() == 0 && stVar.getAlpha() > 0.0f) {
                TextureView textureView = this.d0;
                RectF rectF2 = this.f0;
                if (textureView != null && textureView.isAttachedToWindow() && xmc.c(this.d0, this.P, rectF2)) {
                    if (stVar.getAlpha() < 1.0f) {
                        canvas.saveLayerAlpha(rectF2, (int) (stVar.getAlpha() * 255.0f));
                    } else {
                        canvas.save();
                    }
                    canvas.translate(rectF2.left, rectF2.top);
                    this.d0.draw(canvas);
                    canvas.restore();
                } else if (this.e0 != null) {
                    rectF2.set(stVar.getX(), stVar.getY(), stVar.getX() + stVar.getWidth(), stVar.getY() + stVar.getHeight());
                    sm6 sm6Var = this.e0;
                    float alpha = stVar.getAlpha();
                    Paint paint2 = sm6Var.c;
                    Bitmap bitmap = sm6Var.e;
                    if (bitmap != null && !bitmap.isRecycled() && alpha > 0.0f) {
                        paint2.setAlpha((int) (Math.min(1.0f, alpha) * 255.0f));
                        canvas.drawBitmap(bitmap, (Rect) null, rectF2, paint2);
                    }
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
            int M = hl.M(22.0f) + a.getCurrentActionBarHeight() + this.mSystemInsets.b;
            float f = M;
            if (rectF.top >= f) {
                return;
            }
            canvas.save();
            canvas.clipRect(0.0f, Math.min(rectF.top, f), viewGroup.getWidth(), f);
            if (this.b0 < M) {
                paint.setColor(getThemedColor(i));
                paint.setAlpha(205);
                canvas.drawRect(0.0f, Math.max(this.b0, rectF.top), viewGroup.getWidth(), f, paint);
            }
            fu fuVar = this.R;
            uk0.a(fuVar, canvas, rectF, fuVar, viewGroup);
            canvas.restore();
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        te6 te6Var;
        long B0;
        te6 te6Var2;
        if (i == lq7.s) {
            removeSelfFromStack(true);
            return;
        }
        if (i == lq7.y4) {
            this.k0 = false;
            te6 te6Var3 = this.Q;
            if (te6Var3 != null) {
                te6Var3.O(false, false);
            }
            K0();
        } else if (i == lq7.z4) {
            this.k0 = true;
            te6 te6Var4 = this.Q;
            if (te6Var4 != null) {
                te6Var4.O(true, false);
            }
        } else if (i == lq7.G4) {
            te6 te6Var5 = this.Q;
            if (te6Var5 != null) {
                te6Var5.f();
            }
            Q0();
        } else if (i == 1) {
            if (!((Boolean) objArr[2]).booleanValue() && ((Long) objArr[0]).longValue() == this.m0 && this.J0 != null) {
                ArrayList arrayList = (ArrayList) objArr[1];
                boolean z = false;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    a77 a77Var = (a77) arrayList.get(i3);
                    boolean C3 = a77Var.C3();
                    TLRPC.Message message = a77Var.k;
                    if (C3) {
                        b0(message);
                        z = true;
                    } else if ((message.action instanceof TLRPC.TL_messageActionGeoProximityReached) && ig3.D(a77.B0(message))) {
                        this.c.setImageResource(2131232218);
                        ao4 ao4Var = this.L;
                        if (ao4Var != null) {
                            ao4Var.D0();
                            this.L = null;
                        }
                    }
                }
                if (z && (te6Var2 = this.Q) != null) {
                    te6Var2.N(this.o0);
                }
            }
        } else if (i == lq7.m0) {
            long longValue = ((Long) objArr[0]).longValue();
            if (longValue == this.m0 && this.J0 != null) {
                ArrayList arrayList2 = (ArrayList) objArr[1];
                boolean z2 = false;
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    a77 a77Var2 = (a77) arrayList2.get(i4);
                    if (a77Var2.C3()) {
                        TLRPC.Message message2 = a77Var2.k;
                        TLRPC.Peer peer = message2.from_id;
                        if (peer != null) {
                            B0 = a77.B1(peer);
                        } else {
                            B0 = a77.B0(message2);
                        }
                        ye6 ye6Var = (ye6) this.p0.f(B0);
                        if (ye6Var != null) {
                            qf6 h = getLocationController().h(longValue);
                            if (h == null || h.b != a77Var2.e1()) {
                                TLRPC.Message message3 = a77Var2.k;
                                ye6Var.b = message3;
                                TLRPC.GeoPoint geoPoint = message3.media.geo;
                                dm5 dm5Var = new dm5(geoPoint.lat, geoPoint._long);
                                ye6Var.e.b(dm5Var);
                                if (this.q0 == ye6Var.a) {
                                    this.F.b(((o8f) org.telegram.messenger.a.j()).newCameraUpdateLatLng(ye6Var.e.a()));
                                }
                                o25 o25Var = ye6Var.f;
                                if (o25Var != null) {
                                    o25Var.a();
                                    ye6Var.f.b(dm5Var);
                                    int i5 = a77Var2.k.media.heading;
                                    if (i5 != 0) {
                                        ye6Var.f.c(i5);
                                        if (!ye6Var.g) {
                                            ye6Var.f.a.a(txd.b(2131231657));
                                            ye6Var.g = true;
                                        }
                                    } else if (ye6Var.g) {
                                        ye6Var.f.c(0.0f);
                                        ye6Var.f.a.a(txd.b(2131231656));
                                        ye6Var.g = false;
                                    }
                                }
                            }
                            z2 = true;
                        }
                    }
                }
                if (z2 && (te6Var = this.Q) != null) {
                    te6Var.f();
                    q09 q09Var = this.O;
                    if (q09Var != null) {
                        q09Var.c(true);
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
        jl0 jl0Var = this.Z;
        if (jl0Var != null) {
            jl0Var.updateColors();
        }
        fu fuVar = this.R;
        if (fuVar != null) {
            fuVar.invalidate();
        }
        if (this.F != null) {
            if (hl.B(getThemedColor(xrb.d6)) < 0.721f) {
                i = 2131624086;
            } else {
                i = 0;
            }
            boolean z = this.i0;
            if (i != 0) {
                if (!z) {
                    this.i0 = true;
                    this.F.i(((o8f) org.telegram.messenger.a.j()).loadRawResourceStyle(org.telegram.messenger.a.b, i));
                    ao4 ao4Var = this.L;
                    if (ao4Var != null) {
                        ao4Var.R0(-1);
                        this.L.F0(553648127);
                    }
                }
            } else if (z) {
                this.i0 = false;
                this.F.i(null);
                ao4 ao4Var2 = this.L;
                if (ao4Var2 != null) {
                    ao4Var2.R0(-16777216);
                    this.L.F0(536870912);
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
                    int i = xrb.L5;
                    alertDialog$Builder.l(2131624122, 72, getThemedColor(i), null);
                    alertDialog$Builder.m(i, getResourceProvider());
                    alertDialog$Builder.a.U = xd6.M0(2131749293, null);
                    alertDialog$Builder.j(xd6.M0(2131751763, null), new le6(this, (byte) 5));
                    alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                    showDialog(alertDialog$Builder.a);
                    return false;
                }
            } catch (Exception e) {
                ed4.g(e, true);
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
        o5f k8dVar;
        if (this.F == null) {
            return;
        }
        List<hm5> asList = Arrays.asList(new hm5[]{new Object(), new Object()});
        wl5 onCreateCircleOptions = ((o8f) org.telegram.messenger.a.j()).onCreateCircleOptions();
        double latitude = this.z0.getLatitude();
        double longitude = this.z0.getLongitude();
        ii2 ii2Var = (ii2) ((zh4) onCreateCircleOptions).b;
        LatLng latLng = new LatLng(latitude, longitude);
        ii2Var.getClass();
        ii2Var.a = latLng;
        double d = i;
        ii2 ii2Var2 = (ii2) ((zh4) onCreateCircleOptions).b;
        ii2Var2.b = d;
        if (r0()) {
            ii2Var2.d = -1771658281;
            ii2Var2.e = 476488663;
        } else {
            ii2Var2.d = -1774024971;
            ii2Var2.e = 474121973;
        }
        ArrayList arrayList = new ArrayList();
        for (hm5 hm5Var : asList) {
            if (hm5Var instanceof gm5) {
                arrayList.add(new k63(20.0f, (byte) 1));
            } else if (hm5Var instanceof fm5) {
                arrayList.add(new k63(20.0f, (byte) 0));
            }
        }
        ii2Var2.r = arrayList;
        ii2Var2.c = 2.0f;
        p25 p25Var = this.F;
        wn4 wn4Var = p25Var.a;
        wn4Var.getClass();
        try {
            hfe hfeVar = (hfe) wn4Var.b;
            Parcel R = hfeVar.R();
            ypd.b(R, ii2Var2);
            Parcel Q = hfeVar.Q(R, 35);
            IBinder readStrongBinder = Q.readStrongBinder();
            int i2 = f1f.b;
            if (readStrongBinder == null) {
                k8dVar = 0;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.ICircleDelegate");
                if (queryLocalInterface instanceof o5f) {
                    k8dVar = (o5f) queryLocalInterface;
                } else {
                    k8dVar = new k8d(readStrongBinder, "com.google.android.gms.maps.model.internal.ICircleDelegate", (byte) 6);
                }
            }
            Q.recycle();
            gi2 gi2Var = new gi2(k8dVar);
            ao4 ao4Var = new ao4(p25Var, gi2Var, false, (byte) 2);
            p25Var.c.put(gi2Var, ao4Var);
            this.L = ao4Var;
        } catch (RemoteException e) {
            p4d.k(e);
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
            arrayList.add(new xsb(undoViewArr[i], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.wj));
            i++;
        }
        arrayList.add(new xsb(this.R, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.h5));
        kpa kpaVar = this.r;
        if (kpaVar != null) {
            editTextBoldCursor = kpaVar.getSearchField();
        } else {
            editTextBoldCursor = null;
        }
        arrayList.add(new xsb(editTextBoldCursor, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.j5));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.jj));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.kj));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.pj));
        arrayList.add(new xsb(this.R, 393216, new Class[]{t8a.class}, new String[]{"imageView"}, (Drawable[]) null, (wsb) null, xrb.ej));
        arrayList.add(new xsb(this.R, 393216, new Class[]{t8a.class}, new String[]{"imageView"}, (Drawable[]) null, (wsb) null, xrb.hj));
        arrayList.add(new xsb(this.R, 393248, new Class[]{t8a.class}, new String[]{"imageView"}, (Drawable[]) null, (wsb) null, xrb.dj));
        arrayList.add(new xsb(this.R, 393248, new Class[]{t8a.class}, new String[]{"imageView"}, (Drawable[]) null, (wsb) null, xrb.gj));
        arrayList.add(new xsb(this.R, 196608, new Class[]{sf6.class}, new String[]{"frameLayout"}, (Drawable[]) null, (wsb) null, xrb.Hi));
        return arrayList;
    }

    public final Bitmap h0(ye6 ye6Var) {
        Bitmap bitmap;
        Bitmap bitmap2 = null;
        try {
            Bitmap createBitmap = Bitmap.createBitmap(hl.M(62.0f), hl.M(85.0f), Bitmap.Config.ARGB_8888);
            try {
                createBitmap.eraseColor(0);
                Canvas canvas = new Canvas(createBitmap);
                Drawable drawable = org.telegram.messenger.a.b.getResources().getDrawable(2131231658);
                drawable.setBounds(0, 0, hl.M(62.0f), hl.M(85.0f));
                drawable.draw(canvas);
                Paint paint = new Paint(1);
                RectF rectF = new RectF();
                canvas.save();
                canvas.save();
                rb0 rb0Var = new rb0((trb) null);
                TLRPC.User user = ye6Var.c;
                if (user != null) {
                    rb0Var.q(user);
                } else {
                    TLRPC.Chat chat = ye6Var.d;
                    if (chat != null) {
                        rb0Var.p(chat);
                    }
                }
                canvas.translate(hl.M(6.0f), hl.M(6.0f));
                rb0Var.setBounds(0, 0, hl.M(50.0f), hl.M(50.0f));
                rb0Var.draw(canvas);
                canvas.restore();
                ImageReceiver imageReceiver = ye6Var.h;
                if (imageReceiver != null && imageReceiver.C()) {
                    bitmap = ye6Var.h.n();
                } else {
                    bitmap = null;
                }
                if (bitmap != null && !bitmap.isRecycled()) {
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                    Matrix matrix = new Matrix();
                    float M = hl.M(50.0f) / bitmap.getWidth();
                    matrix.postScale(M, M);
                    matrix.postTranslate(hl.M(6.0f), hl.M(6.0f));
                    paint.setShader(bitmapShader);
                    bitmapShader.setLocalMatrix(matrix);
                    rectF.set(hl.M(6.0f), hl.M(6.0f), hl.M(56.0f), hl.M(56.0f));
                    canvas.drawRoundRect(rectF, hl.M(25.0f), hl.M(25.0f), paint);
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
                ed4.g(th, true);
                return bitmap2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public boolean i0() {
        return this instanceof ju1;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (fn2.h(getThemedColor(xrb.d6)) > 0.699999988079071d) {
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
        yl5 yl5Var;
        if (this.n0) {
            yl5Var = ((o8f) org.telegram.messenger.a.j()).onCreateLatLngBoundsBuilder();
        } else {
            yl5Var = null;
        }
        int currentTime = getConnectionsManager().getCurrentTime();
        for (int i = 0; i < arrayList.size(); i++) {
            TLRPC.Message message = (TLRPC.Message) arrayList.get(i);
            int i2 = message.date;
            TLRPC.MessageMedia messageMedia = message.media;
            int i3 = messageMedia.period;
            if (i2 + i3 > currentTime || i3 == Integer.MAX_VALUE) {
                if (yl5Var != null) {
                    TLRPC.GeoPoint geoPoint = messageMedia.geo;
                    ((bj4) yl5Var).T(new dm5(geoPoint.lat, geoPoint._long));
                }
                b0(message);
                if (this.c.getVisibility() != 8 && a77.B1(message.from_id) != getUserConfig().e()) {
                    this.c.setVisibility(0);
                    this.E = true;
                    this.c.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(180L).setListener(new cf5(this, (byte) 12)).start();
                }
            }
        }
        if (yl5Var != null) {
            if (this.n0) {
                this.R.z0(0, hl.M(99.0f), null);
            }
            this.n0 = false;
            this.Q.N(this.o0);
            if (this.J0.C3()) {
                try {
                    bj4 bj4Var = (bj4) yl5Var;
                    dm5 a = bj4Var.G().a();
                    dm5 y0 = y0(a, 100.0d, 100.0d);
                    bj4Var.T(y0(a, -100.0d, -100.0d));
                    bj4Var.T(y0);
                    m25 G = bj4Var.G();
                    if (arrayList.size() > 1) {
                        try {
                            vl5 newCameraUpdateLatLngBounds = ((o8f) org.telegram.messenger.a.j()).newCameraUpdateLatLngBounds(G, hl.M(113.0f));
                            this.G = newCameraUpdateLatLngBounds;
                            this.F.h(newCameraUpdateLatLngBounds);
                            this.G = null;
                        } catch (Exception e) {
                            ed4.g(e, true);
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
                ye6 ye6Var = (ye6) arrayList2.get(i3);
                o25 o25Var = ye6Var.e;
                if (o25Var != null && (message = ye6Var.b) != null && (messageMedia = message.media) != null && ((i2 = messageMedia.period) == Integer.MAX_VALUE || message.date + i2 > i)) {
                    arrayList.add(o25Var.a());
                }
            }
            if (this.p0.f(getUserConfig().e()) != null) {
                z = true;
            } else {
                z = false;
            }
            Location location = this.z0;
            if (location != null && !z) {
                arrayList.add(new dm5(location.getLatitude(), this.z0.getLongitude()));
            }
            if (arrayList.size() >= 2) {
                try {
                    yl5 onCreateLatLngBoundsBuilder = ((o8f) org.telegram.messenger.a.j()).onCreateLatLngBoundsBuilder();
                    int size2 = arrayList.size();
                    double d = -1.7976931348623157E308d;
                    int i4 = 0;
                    double d2 = Double.MAX_VALUE;
                    double d3 = Double.MAX_VALUE;
                    double d4 = -1.7976931348623157E308d;
                    while (i4 < size2) {
                        dm5 dm5Var = (dm5) arrayList.get(i4);
                        z2 = z4;
                        try {
                            ((bj4) onCreateLatLngBoundsBuilder).T(dm5Var);
                            int i5 = size2;
                            z3 = true;
                            try {
                                double d5 = dm5Var.a;
                                if (d5 < d2) {
                                    d2 = d5;
                                }
                                if (d5 > d) {
                                    d = d5;
                                }
                                double d6 = dm5Var.b;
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
                                ed4.g(e, z3);
                                return z2;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            z3 = true;
                            ed4.g(e, z3);
                            return z2;
                        }
                    }
                    z2 = z4;
                    z3 = true;
                    double d7 = (d2 + d) / 2.0d;
                    double d8 = (d3 + d4) / 2.0d;
                    double radians = Math.toRadians(d4 - d3) * 6366198.0d * Math.cos(Math.toRadians(d7));
                    if (Math.toRadians(d - d2) * 6366198.0d < 30.0d || radians < 30.0d) {
                        bj4 bj4Var = (bj4) onCreateLatLngBoundsBuilder;
                        bj4Var.T(new dm5(1.3499999414033853E-4d + d7, d8 + Math.toDegrees(15.0d / (Math.cos(Math.toRadians(d7)) * 6366198.0d))));
                        bj4Var.T(new dm5(d7 - 1.3499999414033853E-4d, d8 + Math.toDegrees((-15.0d) / (Math.cos(Math.toRadians(d7)) * 6366198.0d))));
                    }
                    this.F.c(((o8f) org.telegram.messenger.a.j()).newCameraUpdateLatLngBounds(((bj4) onCreateLatLngBoundsBuilder).G(), hl.M(60.0f)));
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
                    this.O0 = uv6.y(66.0f, measuredHeight, i2);
                } else if (b == 2) {
                    this.O0 = uv6.y(73.0f, measuredHeight, i2);
                } else {
                    this.O0 = uv6.y(66.0f, measuredHeight, i2);
                }
                we6 we6Var = this.R0;
                if (we6Var != null && we6Var.W(8) > 0) {
                    this.O0 -= hl.M(200.0f);
                }
                this.c0 = hl.M(100.0f) + (measuredHeight - this.O0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.P.getLayoutParams();
                layoutParams.height = hl.M(29.0f) + this.O0;
                this.P.setLayoutParams(layoutParams);
                this.Q.P(this.O0);
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ((st) ((km2) this.H).b).getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = o0();
                    p25 p25Var = this.F;
                    if (p25Var != null) {
                        p25Var.n(hl.M(70.0f), 0, hl.M(70.0f), n0());
                    }
                    ((st) ((km2) this.H).b).setLayoutParams(layoutParams2);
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
                    this.V.g1(0, -hl.M(i));
                    M0(false);
                    this.R.post(new jw1(this, i, (byte) 3));
                    return;
                }
                M0(false);
            }
        }
    }

    public final int n0() {
        return hl.M(10.0f) + this.h0 + this.c0;
    }

    public final int o0() {
        return hl.M(10.0f) + this.O0 + this.c0;
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        q09 q09Var = this.O;
        if (q09Var != null) {
            if (z) {
                q09Var.a();
                return false;
            }
        } else {
            am5 am5Var = this.H;
            if (am5Var != null && ((GLSurfaceView) ((km2) am5Var).f) != null && !this.J) {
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
        getNotificationCenter().b(this, lq7.s);
        lq7.e().b(this, lq7.y4);
        lq7.e().b(this, lq7.z4);
        lq7.e().b(this, lq7.G4);
        a77 a77Var = this.J0;
        if (a77Var != null && a77Var.C3()) {
            getNotificationCenter().b(this, 1);
            getNotificationCenter().b(this, lq7.m0);
        }
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        sm6 sm6Var = this.e0;
        if (sm6Var != null) {
            sm6Var.i = true;
            sm6Var.g = false;
            sm6Var.d();
            sm6Var.d = null;
            sm6Var.e = null;
            sm6Var.f = null;
        }
        lq7.e().n(this, lq7.y4);
        lq7.e().n(this, lq7.z4);
        lq7.e().n(this, lq7.G4);
        getNotificationCenter().n(this, lq7.s);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, lq7.m0);
        L0();
        if (this.G0 != null) {
            try {
                ((cn3) org.telegram.messenger.a.i()).removeLocationUpdates(this.G0);
            } catch (Exception e) {
                ed4.g(e, true);
            }
        }
        this.C0 = null;
        this.D0 = null;
        try {
            am5 am5Var = this.H;
            if (am5Var != null) {
                ((km2) am5Var).y();
            }
        } catch (Exception e2) {
            ed4.g(e2, true);
        }
        UndoView undoView = this.x[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        te6 te6Var = this.Q;
        if (te6Var != null) {
            te6Var.F();
        }
        v42 v42Var = this.T;
        if (v42Var != null) {
            v42Var.F();
        }
        me6 me6Var = this.Q0;
        if (me6Var != null) {
            hl.r(me6Var);
            this.Q0 = null;
        }
        ArrayList arrayList = this.o0;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ye6 ye6Var = (ye6) arrayList.get(i);
            ImageReceiver imageReceiver = ye6Var.h;
            if (imageReceiver != null) {
                imageReceiver.K();
                ye6Var.h = null;
            }
        }
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        c0();
    }

    @Override
    public final void onLowMemory() {
        er9 er9Var;
        super.onLowMemory();
        am5 am5Var = this.H;
        if (am5Var != null && this.x0 && (er9Var = (er9) ((m1c) ((st) ((km2) am5Var).b).b).b) != null) {
            try {
                q5f q5fVar = (q5f) er9Var.c;
                q5fVar.V(q5fVar.R(), 6);
            } catch (RemoteException e) {
                p4d.k(e);
            }
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        am5 am5Var = this.H;
        if (am5Var != null && this.x0) {
            try {
                ((km2) am5Var).z();
            } catch (Exception e) {
                ed4.g(e, true);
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
                ((cn3) org.telegram.messenger.a.i()).removeLocationUpdates(this.G0);
            } catch (Exception e2) {
                ed4.g(e2, true);
            }
        }
        O0();
    }

    @Override
    public final void onResume() {
        Activity parentActivity;
        super.onResume();
        hl.W2(getParentActivity(), this.classGuid);
        hl.z2(getParentActivity(), this.classGuid);
        am5 am5Var = this.H;
        if (am5Var != null && this.x0) {
            try {
                ((km2) am5Var).A();
            } catch (Throwable th) {
                ed4.g(th, true);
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
        me6 me6Var = this.Q0;
        if (me6Var != null) {
            hl.r(me6Var);
            hl.e3(this.Q0, 5000L);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            e0();
        } catch (Exception e) {
            ed4.g(e, true);
        }
        try {
            kpa kpaVar = this.r;
            if (kpaVar != null && kpaVar.getSearchField() != null) {
                this.r.getSearchField().setCursorColor(getThemedColor(xrb.j5));
            }
        } catch (Exception e2) {
            ed4.g(e2, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && !z2) {
            try {
                if (((st) ((km2) this.H).b).getParent() instanceof ViewGroup) {
                    ((ViewGroup) ((st) ((km2) this.H).b).getParent()).removeView((st) ((km2) this.H).b);
                }
            } catch (Exception unused) {
            }
            b6 b6Var = this.P;
            if (b6Var != null) {
                b6Var.addView((st) ((km2) this.H).b, 0, rwe.e(-1, o0(), 51));
                M0(false);
                x0();
                C0();
                return;
            }
            View view = this.fragmentView;
            if (view != null) {
                ((FrameLayout) view).addView((st) ((km2) this.H).b, 0, rwe.e(-1, -1, 51));
            }
        }
    }

    public final boolean p0() {
        ArrayList arrayList = (ArrayList) getLocationController().c.f(a77.B0(this.J0.k));
        if (arrayList != null && arrayList.isEmpty()) {
            j0(arrayList);
        } else {
            arrayList = null;
        }
        if (ig3.y(this.m0)) {
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-this.m0));
            if (gd2.T(M0) && !M0.megagroup) {
                return false;
            }
        }
        TLRPC.TL_messages_getRecentLocations tL_messages_getRecentLocations = new TLRPC.TL_messages_getRecentLocations();
        long B0 = a77.B0(this.J0.k);
        tL_messages_getRecentLocations.peer = getMessagesController().j1(B0);
        tL_messages_getRecentLocations.limit = 100;
        getConnectionsManager().sendRequest(tL_messages_getRecentLocations, new jv2(this, B0, (byte) 1));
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
        if ((getResourceProvider() == null && xrb.I.o()) || hl.B(getThemedColor(xrb.d6)) < 0.721f) {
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
            this.simpleActionBar.o(true);
            boolean equals = "pin".equals(H.icon);
            p25 p25Var = this.F;
            if (equals) {
                e = p25Var.e();
                f = 4.0f;
            } else {
                e = p25Var.e();
                f = 9.0f;
            }
            float f2 = e - f;
            p25 p25Var2 = this.F;
            IMapsProvider j = org.telegram.messenger.a.j();
            TLRPC.GeoPoint geoPoint = H.geo;
            p25Var2.b(((o8f) j).newCameraUpdateLatLngZoom(new dm5(geoPoint.lat, geoPoint._long), f2));
            Location location = this.A0;
            if (location != null) {
                location.setLatitude(H.geo.lat);
                this.A0.setLongitude(H.geo._long);
            }
            this.Q.L(this.A0);
        }
    }

    public final void t0() {
        me6 me6Var;
        getLocationController().j(this.m0);
        if (!this.isPaused && (me6Var = this.Q0) != null) {
            hl.e3(me6Var, 5000L);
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
            qf6 h = getLocationController().h(this.m0);
            if (h != null) {
                TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
                tL_messages_editMessage.peer = getMessagesController().j1(h.a);
                tL_messages_editMessage.id = h.b;
                tL_messages_editMessage.flags |= 16384;
                TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
                tL_messages_editMessage.media = tL_inputMediaGeoLive;
                tL_inputMediaGeoLive.stopped = false;
                tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPoint();
                Location location = rf6.f(this.currentAccount).s;
                tL_messages_editMessage.media.geo_point.lat = hl.c0(location.getLatitude());
                tL_messages_editMessage.media.geo_point._long = hl.c0(location.getLongitude());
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
                inputMedia.heading = rf6.e(location);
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
                a77 a77Var = h.h;
                if (a77Var != null && (message = a77Var.k) != null && (messageMedia = message.media) != null) {
                    messageMedia.period = i2;
                    getMessagesStorage().s1(h.h.k, null, null, true);
                }
                getConnectionsManager().sendRequest(tL_messages_editMessage, null);
                lq7.e().k(lq7.G4, new Object[0]);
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
        if (imageView != null && imageView.getVisibility() == 0 && !this.E && (i = (e1 = ef7.e1()).getInt("proximityhint", 0)) < 3) {
            e1.edit().putInt("proximityhint", i + 1).commit();
            if (ig3.D(this.m0)) {
                this.s.u(xd6.a0("ProximityTooltioUser", null, 2131746331, jfc.k(getMessagesController().X1(Long.valueOf(this.m0)), true)));
            } else {
                this.s.u(xd6.M0(2131746332, null));
            }
            this.s.w();
        }
    }

    public final boolean z0() {
        GLSurfaceView gLSurfaceView;
        am5 am5Var = this.H;
        if (am5Var != null && (gLSurfaceView = (GLSurfaceView) ((km2) am5Var).f) != null && !this.J) {
            gLSurfaceView.queueEvent(new f66(this, gLSurfaceView, (byte) 10));
            return true;
        }
        return false;
    }
}
