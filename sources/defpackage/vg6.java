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
public class vg6 extends e implements as7 {
    public Location A0;
    public int B0;
    public gr2 C0;
    public g45 D0;
    public boolean E;
    public boolean E0;
    public h45 F;
    public ln5 F0;
    public nn5 G;
    public dg6 G0;
    public sn5 H;
    public TLRPC.TL_channelLocation H0;
    public nn5 I;
    public TLRPC.TL_channelLocation I0;
    public boolean J;
    public t87 J0;
    public float K;
    public boolean K0;
    public em4 L;
    public boolean L0;
    public double M;
    public rg6 M0;
    public boolean N;
    public final byte N0;
    public l29 O;
    public int O0;
    public b6 P;
    public pg6 P0;
    public lg6 Q;
    public eg6 Q0;
    public ru R;
    public og6 R0;
    public mc9 S;
    public h95 S0;
    public z52 T;
    public TL_stories.MediaArea T0;
    public View U;
    public boolean U0;
    public v86 V;
    public boolean V0;
    public ira W;
    public Boolean W0;
    public FrameLayout X;
    public FrameLayout Y;
    public gm0 Z;
    public ImageView a;
    public final RectF a0;
    public TextView b;
    public int b0;
    public ImageView c;
    public int c0;
    public ira d;
    public TextureView d0;
    public LinearLayout e;
    public jo6 e0;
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
    public final am6 p0;
    public long q0;
    public ira r;
    public boolean r0;
    public fk5 s;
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

    public vg6(int i) {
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
        this.p0 = new am6();
        this.q0 = -1L;
        this.t0 = true;
        this.O0 = (ol.q.x - a.getCurrentActionBarHeight()) - ol.M(66.0f);
        this.V0 = true;
        this.N0 = i;
        ol.b0();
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

    public static vn5 z0(vn5 vn5Var, double d, double d2) {
        double d3 = vn5Var.a;
        return new vn5(d3 + Math.toDegrees(d / 6366198.0d), vn5Var.b + Math.toDegrees(d2 / (Math.cos(Math.toRadians(d3)) * 6366198.0d)));
    }

    public final boolean A0() {
        GLSurfaceView gLSurfaceView;
        sn5 sn5Var = this.H;
        if (sn5Var != null && (gLSurfaceView = (GLSurfaceView) ((rn2) sn5Var).f) != null && !this.J) {
            gLSurfaceView.queueEvent(new x96(this, gLSurfaceView, (byte) 9));
            return true;
        }
        return false;
    }

    public final void B0(qg6 qg6Var) {
        double d;
        double d2;
        TLRPC.Message message;
        if (qg6Var != null && (message = qg6Var.b) != null) {
            TLRPC.GeoPoint geoPoint = message.media.geo;
            d = geoPoint.lat;
            d2 = geoPoint._long;
        } else {
            t87 t87Var = this.J0;
            if (t87Var != null) {
                TLRPC.GeoPoint geoPoint2 = t87Var.k.media.geo;
                d = geoPoint2.lat;
                d2 = geoPoint2._long;
            } else {
                TLRPC.GeoPoint geoPoint3 = this.H0.geo_point;
                d = geoPoint3.lat;
                d2 = geoPoint3._long;
            }
        }
        boolean z = d21.a;
        org.telegram.messenger.a.q();
        if (this.z0 != null) {
            try {
                getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(Locale.US, "http://maps.google.com/maps?saddr=%f,%f&daddr=%f,%f", Double.valueOf(this.z0.getLatitude()), Double.valueOf(this.z0.getLongitude()), Double.valueOf(d), Double.valueOf(d2)))));
                return;
            } catch (Exception e) {
                ve4.g(e, true);
                return;
            }
        }
        try {
            getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(Locale.US, "http://maps.google.com/maps?saddr=&daddr=%f,%f", Double.valueOf(d), Double.valueOf(d2)))));
        } catch (Exception e2) {
            ve4.g(e2, true);
        }
    }

    public final void C0(final boolean z) {
        final TLRPC.User user;
        if (this.M0 != null && !j0() && getParentActivity() != null && this.z0 != null && g0()) {
            if (uh3.D(this.m0)) {
                user = getMessagesController().X1(Long.valueOf(this.m0));
            } else {
                user = null;
            }
            showDialog(qj.B(getParentActivity(), z, user, new ij7() {
                @Override
                public final void a(int i) {
                    boolean z2 = z;
                    vg6.this.w0(i, user, z2);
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
                eu euVar = (eu) ((rn2) this.H).b;
                TextureView textureView2 = (TextureView) l0(euVar, TextureView.class);
                this.d0 = textureView2;
                jo6 jo6Var = this.e0;
                if (textureView2 == null) {
                    surfaceView2 = (SurfaceView) l0(euVar, SurfaceView.class);
                } else {
                    surfaceView2 = null;
                }
                if (jo6Var.d != surfaceView2) {
                    jo6Var.d = surfaceView2;
                    jo6Var.c();
                }
                TextureView textureView3 = this.d0;
                if (textureView3 != null) {
                    TextureView.SurfaceTextureListener surfaceTextureListener = textureView3.getSurfaceTextureListener();
                    if (!(surfaceTextureListener instanceof sg6)) {
                        this.d0.setSurfaceTextureListener(new sg6(this, surfaceTextureListener));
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
            if (!(surfaceTextureListener2 instanceof sg6)) {
                this.d0.setSurfaceTextureListener(new sg6(this, surfaceTextureListener2));
            }
        }
    }

    public final void E0(Location location) {
        if (location == null) {
            return;
        }
        this.z0 = new Location(location);
        qg6 qg6Var = (qg6) this.p0.f(getUserConfig().e());
        ih6 h = getLocationController().h(this.m0);
        if (qg6Var != null && h != null && qg6Var.b.id == h.b) {
            vn5 vn5Var = new vn5(location.getLatitude(), location.getLongitude());
            qg6Var.e.b(vn5Var);
            g45 g45Var = qg6Var.f;
            if (g45Var != null) {
                g45Var.b(vn5Var);
            }
            if (this.q0 == qg6Var.a) {
                this.F.b(((raf) org.telegram.messenger.a.j()).newCameraUpdateLatLng(qg6Var.e.a()));
            }
        }
        if (this.J0 == null && this.H0 == null && this.F != null) {
            vn5 vn5Var2 = new vn5(location.getLatitude(), location.getLongitude());
            lg6 lg6Var = this.Q;
            if (lg6Var != null) {
                lg6Var.M(this.z0);
            }
            if (!this.K0) {
                this.A0 = new Location(location);
                if (this.L0) {
                    this.F.b(((raf) org.telegram.messenger.a.j()).newCameraUpdateLatLng(vn5Var2));
                } else {
                    this.L0 = true;
                    this.F.h(((raf) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(vn5Var2, this.F.e() - 4.0f));
                }
            }
        } else {
            this.Q.M(this.z0);
        }
        l29 l29Var = this.O;
        if (l29Var != null) {
            l29Var.c(true);
        }
        em4 em4Var = this.L;
        if (em4Var != null) {
            double latitude = this.z0.getLatitude();
            double longitude = this.z0.getLongitude();
            mj2 mj2Var = (mj2) em4Var.b;
            LatLng latLng = new LatLng(latitude, longitude);
            mj2Var.getClass();
            try {
                wxe wxeVar = (wxe) mj2Var.a;
                Parcel R = wxeVar.R();
                csd.b(R, latLng);
                wxeVar.V(R, 3);
            } catch (RemoteException e) {
                h7d.k(e);
                return;
            }
        }
        gr2 gr2Var = this.C0;
        if (gr2Var != null) {
            gr2Var.a(this.z0);
        }
        Q0(true);
        R0();
    }

    public final void F0(View view) {
        gm0 c = getBaseSimpleGlass().c.c(view, null, false);
        c.q(i0e.l(getResourceProvider()));
        c.s(ol.M(23.0f));
        c.r(ol.M(6.0f));
        view.setBackground(c);
        e5f.a(view);
    }

    public final void G0(t87 t87Var) {
        this.J0 = t87Var;
        this.m0 = t87.B0(t87Var.k);
    }

    public final void H0(qg6 qg6Var) {
        if (qg6Var.h == null) {
            TLRPC.User user = qg6Var.c;
            TLRPC.Chat chat = qg6Var.d;
            if (user == null && chat == 0) {
                return;
            }
            oc0 oc0Var = new oc0((stb) null);
            if (user != null) {
                oc0Var.q(user);
            } else {
                oc0Var.p(chat);
            }
            ImageReceiver imageReceiver = new ImageReceiver(null);
            imageReceiver.d = this.currentAccount;
            imageReceiver.h1 = new x54(this, qg6Var, (byte) 19);
            imageReceiver.I();
            if (user == null) {
                user = chat;
            }
            imageReceiver.U(user, oc0Var, null);
            qg6Var.h = imageReceiver;
        }
    }

    public final void I0(int i, int i2, TLRPC.User user) {
        TLRPC.TL_messageMediaGeoLive tL_messageMediaGeoLive = new TLRPC.TL_messageMediaGeoLive();
        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
        tL_messageMediaGeoLive.geo = tL_geoPoint;
        tL_geoPoint.lat = ol.c0(this.z0.getLatitude());
        tL_messageMediaGeoLive.geo._long = ol.c0(this.z0.getLongitude());
        tL_messageMediaGeoLive.heading = jh6.e(this.z0);
        int i3 = tL_messageMediaGeoLive.flags;
        tL_messageMediaGeoLive.period = i;
        tL_messageMediaGeoLive.proximity_notification_radius = i2;
        tL_messageMediaGeoLive.flags = i3 | 9;
        this.M0.b(tL_messageMediaGeoLive, this.N0, true, 0, 0L);
        if (i2 > 0) {
            this.O.M = true;
            this.c.setImageResource(2131232219);
            l29 l29Var = this.O;
            if (l29Var != null) {
                l29Var.a();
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
        scaleX.scaleY(f4).setInterpolator(j63.h).setDuration(420L).withEndAction(new xgc((byte) 24, this, z)).start();
    }

    public final void K0() {
        if (this.F != null && this.y0) {
            gr2 gr2Var = this.C0;
            if (gr2Var == null) {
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
                        gr2Var = new gr2(new dg6(this, (byte) 3));
                        this.C0 = gr2Var;
                    } else {
                        return;
                    }
                } catch (Exception e) {
                    ve4.g(e, true);
                    return;
                }
            }
            gr2Var.a(this.z0);
            gr2 gr2Var2 = this.C0;
            if (!gr2Var2.f) {
                try {
                    if (gr2Var2.b == null) {
                        SensorManager sensorManager2 = (SensorManager) org.telegram.messenger.a.b.getSystemService("sensor");
                        gr2Var2.b = sensorManager2;
                        if (sensorManager2 != null) {
                            Sensor defaultSensor = sensorManager2.getDefaultSensor(11);
                            gr2Var2.c = defaultSensor;
                            if (defaultSensor == null) {
                                gr2Var2.d = gr2Var2.b.getDefaultSensor(1);
                                gr2Var2.e = gr2Var2.b.getDefaultSensor(2);
                            }
                        } else {
                            return;
                        }
                    }
                    Sensor sensor = gr2Var2.c;
                    if (sensor != null) {
                        gr2Var2.b.registerListener(gr2Var2, sensor, 1);
                    } else {
                        Sensor sensor2 = gr2Var2.d;
                        if (sensor2 != null && gr2Var2.e != null) {
                            gr2Var2.b.registerListener(gr2Var2, sensor2, 1);
                            gr2Var2.b.registerListener(gr2Var2, gr2Var2.e, 1);
                        } else {
                            return;
                        }
                    }
                    gr2Var2.f = true;
                    gr2Var2.I = 0L;
                } catch (Exception e2) {
                    ve4.g(e2, true);
                }
            }
        }
    }

    public final void L0() {
        if (this.y0 && !this.k0) {
            if (this.G0 == null) {
                ln5 onCreateLocationRequest = ((no3) org.telegram.messenger.a.i()).onCreateLocationRequest();
                this.F0 = onCreateLocationRequest;
                ((d45) onCreateLocationRequest).c();
                ((d45) this.F0).b();
                ((d45) this.F0).a();
                this.G0 = new dg6(this, (byte) 2);
            }
            try {
                ((no3) org.telegram.messenger.a.i()).requestLocationUpdates(this.F0, this.G0);
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
    }

    public final void M0() {
        gr2 gr2Var = this.C0;
        if (gr2Var != null && gr2Var.f) {
            gr2Var.f = false;
            gr2Var.x = false;
            try {
                gr2Var.b.unregisterListener(gr2Var);
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
    }

    public final void N0(boolean z) {
        int i;
        int i2;
        FrameLayout.LayoutParams layoutParams;
        int i3;
        pd9 L = this.R.L(0);
        if (L != null) {
            i = (int) L.a.getY();
            i2 = Math.min(i, 0) + this.O0;
            this.b0 = (this.O0 + i) - this.h0;
        } else {
            i = -this.P.getMeasuredHeight();
            this.b0 = -ol.M(41.0f);
            i2 = 0;
        }
        this.R.invalidate();
        if (((FrameLayout.LayoutParams) this.P.getLayoutParams()) != null) {
            sn5 sn5Var = this.H;
            int i4 = 4;
            if (i2 <= 0) {
                if (((eu) ((rn2) sn5Var).b).getVisibility() == 0) {
                    ((eu) ((rn2) this.H).b).setVisibility(4);
                    this.P.setVisibility(4);
                }
            } else if (((eu) ((rn2) sn5Var).b).getVisibility() == 4) {
                ((eu) ((rn2) this.H).b).setVisibility(0);
                this.P.setVisibility(0);
            }
            this.P.setTranslationY(Math.min(0, i));
            int i5 = -i;
            ((eu) ((rn2) this.H).b).setTranslationY(Math.max(0, i5 / 2));
            FrameLayout frameLayout = this.X;
            float f = 48.0f;
            if (frameLayout != null) {
                frameLayout.setTranslationY(-Math.min(0, i));
                float l = Utilities.l((ny6.x(53.0f, i2 - this.h0, ol.M(46.0f) + ch0.h(this.mSystemInsets.b)) - ol.M(7.0f)) / ol.M(48.0f));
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
                int M = ((i2 / 2) + (i5 - ol.M(f))) - (this.h0 / 2);
                this.B0 = M;
                view.setTranslationY(M);
            }
            if (!z && (layoutParams = (FrameLayout.LayoutParams) ((eu) ((rn2) this.H).b).getLayoutParams()) != null && layoutParams.height != p0()) {
                layoutParams.height = p0();
                h45 h45Var = this.F;
                if (h45Var != null) {
                    h45Var.n(ol.M(70.0f), 0, ol.M(70.0f), o0());
                }
                ((eu) ((rn2) this.H).b).setLayoutParams(layoutParams);
            }
        }
    }

    public final void O0() {
        if (this.u0) {
            boolean z = this.w0;
            mc9 mc9Var = this.S;
            if (z) {
                mc9Var.setEmptyView(null);
                this.e.setVisibility(8);
                this.S.setVisibility(8);
                return;
            }
            mc9Var.setEmptyView(this.e);
            return;
        }
        this.e.setVisibility(8);
    }

    public final void P0() {
        sn5 sn5Var;
        boolean z;
        b6 b6Var;
        jo6 jo6Var = this.e0;
        if (jo6Var != null && (sn5Var = this.H) != null) {
            eu euVar = (eu) ((rn2) sn5Var).b;
            if (this.d0 == null && this.y0 && !isFinishing() && (b6Var = this.P) != null && b6Var.getVisibility() == 0 && euVar.getParent() != null && euVar.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (jo6Var.g != z) {
                jo6Var.g = z;
                if (z) {
                    jo6Var.c();
                } else {
                    jo6Var.f();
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
            gr2 gr2Var = this.C0;
            if (gr2Var != null && gr2Var.H) {
                z2 = true;
            } else {
                z2 = false;
            }
            try {
                g45 g45Var = this.D0;
                int i2 = 2131231656;
                if (g45Var == null) {
                    gj4 gj4Var = (gj4) ((raf) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                    ((dp6) gj4Var.b).a = new LatLng(this.z0.getLatitude(), this.z0.getLongitude());
                    dp6 dp6Var = (dp6) gj4Var.b;
                    dp6Var.r = true;
                    dp6Var.e = 0.5f;
                    dp6Var.f = 0.5f;
                    if (z2) {
                        i = 2131231657;
                    } else {
                        i = 2131231656;
                    }
                    dp6Var.d = xzd.b(i);
                    this.D0 = this.F.a(gj4Var);
                    this.E0 = z2;
                } else if (z) {
                    double latitude = location.getLatitude();
                    double longitude = this.z0.getLongitude();
                    cp6 cp6Var = g45Var.a;
                    LatLng latLng = new LatLng(latitude, longitude);
                    cp6Var.getClass();
                    try {
                        zsf zsfVar = (zsf) cp6Var.a;
                        Parcel R = zsfVar.R();
                        csd.b(R, latLng);
                        zsfVar.V(R, 3);
                    } catch (RemoteException e) {
                        throw new RuntimeException(e);
                    }
                }
                g45 g45Var2 = this.D0;
                if (g45Var2 != null) {
                    if (z2 != this.E0) {
                        if (z2) {
                            i2 = 2131231657;
                        }
                        g45Var2.a.a(xzd.b(i2));
                        this.E0 = z2;
                    }
                    g45 g45Var3 = this.D0;
                    if (z2) {
                        f = this.C0.G;
                    } else {
                        f = 0.0f;
                    }
                    g45Var3.c(f);
                }
            } catch (Exception e2) {
                ve4.g(e2, true);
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
            TLRPC.Message message = ((qg6) arrayList.get(i4)).b;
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
        hashSet.add(Integer.valueOf(xtb.A6));
        hashSet.add(Integer.valueOf(xtb.G6));
        hashSet.add(Integer.valueOf(xtb.n5));
        hashSet.add(Integer.valueOf(xtb.a7));
        hashSet.add(Integer.valueOf(xtb.b7));
        hashSet.add(Integer.valueOf(xtb.Ji));
        hashSet.add(Integer.valueOf(xtb.fj));
        hashSet.add(Integer.valueOf(xtb.ij));
        hashSet.add(Integer.valueOf(xtb.U7));
        hashSet.add(Integer.valueOf(xtb.T7));
        hashSet.add(Integer.valueOf(xtb.S7));
        hashSet.add(Integer.valueOf(xtb.R7));
        hashSet.add(Integer.valueOf(xtb.Q7));
        hashSet.add(Integer.valueOf(xtb.P7));
        hashSet.add(Integer.valueOf(xtb.O7));
        hashSet.add(Integer.valueOf(xtb.J7));
        hashSet.add(Integer.valueOf(xtb.d7));
        hashSet.add(Integer.valueOf(xtb.i6));
        hashSet.add(Integer.valueOf(xtb.yj));
        hashSet.add(Integer.valueOf(xtb.wj));
        hashSet.add(Integer.valueOf(xtb.xj));
    }

    public final qg6 c0(TLRPC.Message message) {
        qg6 qg6Var;
        TLRPC.GeoPoint geoPoint = message.media.geo;
        double d = geoPoint.lat;
        double d2 = geoPoint._long;
        long B1 = t87.B1(message.from_id);
        am6 am6Var = this.p0;
        qg6 qg6Var2 = (qg6) am6Var.f(B1);
        if (qg6Var2 == null) {
            ?? obj = new Object();
            obj.b = message;
            if (message.from_id instanceof TLRPC.TL_peerUser) {
                obj.c = getMessagesController().X1(Long.valueOf(obj.b.from_id.user_id));
                obj.a = obj.b.from_id.user_id;
            } else {
                long B0 = t87.B0(message);
                if (uh3.D(B0)) {
                    obj.c = getMessagesController().X1(Long.valueOf(B0));
                } else {
                    obj.d = getMessagesController().M0(Long.valueOf(-B0));
                }
                obj.a = B0;
            }
            H0(obj);
            try {
                gj4 gj4Var = (gj4) ((raf) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                dp6 dp6Var = (dp6) gj4Var.b;
                ((dp6) gj4Var.b).a = new LatLng(d, d2);
                Bitmap i0 = i0(obj);
                qg6Var = obj;
                if (i0 != null) {
                    dp6Var.d = xzd.a(i0);
                    dp6Var.e = 0.5f;
                    dp6Var.f = 0.8010882f;
                    obj.e = this.F.a(gj4Var);
                    if (!mhc.D(obj.c)) {
                        gj4 gj4Var2 = (gj4) ((raf) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                        ((dp6) gj4Var2.b).a = new LatLng(d, d2);
                        dp6 dp6Var2 = (dp6) gj4Var2.b;
                        dp6Var2.r = true;
                        dp6Var2.e = 0.5f;
                        dp6Var2.f = 0.5f;
                        g45 a = this.F.a(gj4Var2);
                        obj.f = a;
                        int i = message.media.heading;
                        if (i != 0) {
                            a.c(i);
                            obj.f.a.a(xzd.b(2131231657));
                            obj.g = true;
                        } else {
                            a.c(0.0f);
                            obj.f.a.a(xzd.b(2131231656));
                            obj.g = false;
                        }
                    }
                    this.o0.add(obj);
                    am6Var.k(obj.a, obj);
                    ih6 h = getLocationController().h(this.m0);
                    int i2 = (obj.a > getUserConfig().e() ? 1 : (obj.a == getUserConfig().e() ? 0 : -1));
                    qg6Var = obj;
                    qg6Var = obj;
                    if (i2 == 0 && h != null) {
                        int i3 = obj.b.id;
                        qg6Var = obj;
                        if (i3 == h.b) {
                            Location location = this.z0;
                            qg6Var = obj;
                            if (location != null) {
                                double latitude = location.getLatitude();
                                double longitude = this.z0.getLongitude();
                                cp6 cp6Var = obj.e.a;
                                LatLng latLng = new LatLng(latitude, longitude);
                                cp6Var.getClass();
                                try {
                                    zsf zsfVar = (zsf) cp6Var.a;
                                    Parcel R = zsfVar.R();
                                    csd.b(R, latLng);
                                    zsfVar.V(R, 3);
                                    qg6Var = obj;
                                } catch (RemoteException e) {
                                    throw new RuntimeException(e);
                                }
                            }
                        }
                    }
                }
            } catch (Exception e2) {
                ve4.g(e2, true);
                qg6Var = obj;
            }
        } else {
            qg6Var2.b = message;
            cp6 cp6Var2 = qg6Var2.e.a;
            LatLng latLng2 = new LatLng(d, d2);
            cp6Var2.getClass();
            try {
                zsf zsfVar2 = (zsf) cp6Var2.a;
                Parcel R2 = zsfVar2.R();
                csd.b(R2, latLng2);
                zsfVar2.V(R2, 3);
                int i4 = (this.q0 > qg6Var2.a ? 1 : (this.q0 == qg6Var2.a ? 0 : -1));
                qg6Var = qg6Var2;
                if (i4 == 0) {
                    this.F.b(((raf) org.telegram.messenger.a.j()).newCameraUpdateLatLng(qg6Var2.e.a()));
                    qg6Var = qg6Var2;
                }
            } catch (RemoteException e3) {
                h7d.k(e3);
                return null;
            }
        }
        l29 l29Var = this.O;
        if (l29Var != null) {
            l29Var.c(true);
        }
        R0();
        return qg6Var;
    }

    @Override
    public final android.view.View createView(android.content.Context r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vg6.createView(android.content.Context):android.view.View");
    }

    public final void d0() {
        if (this.fragmentView != null && this.R != null) {
            fu5 fu5Var = this.mSystemInsets;
            int i = fu5Var.b;
            int i2 = fu5Var.d;
            FrameLayout frameLayout = this.X;
            if (frameLayout != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
                int h = ch0.h(i) - ol.M(6.0f);
                if (layoutParams.topMargin != h) {
                    layoutParams.topMargin = h;
                    this.X.requestLayout();
                }
            }
            this.R.setClipToPadding(false);
            this.R.setPadding(0, 0, 0, i2);
            mc9 mc9Var = this.S;
            if (mc9Var != null) {
                mc9Var.setClipToPadding(false);
                ch0.i(this.S, i, i2, a.getCurrentActionBarHeight(), 0);
            }
            if (this.fragmentView.getMeasuredHeight() > 0) {
                n0(false);
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        lg6 lg6Var;
        long B0;
        lg6 lg6Var2;
        if (i == es7.s) {
            removeSelfFromStack(true);
            return;
        }
        if (i == es7.y4) {
            this.k0 = false;
            lg6 lg6Var3 = this.Q;
            if (lg6Var3 != null) {
                lg6Var3.O(false, false);
            }
            L0();
        } else if (i == es7.z4) {
            this.k0 = true;
            lg6 lg6Var4 = this.Q;
            if (lg6Var4 != null) {
                lg6Var4.O(true, false);
            }
        } else if (i == es7.G4) {
            lg6 lg6Var5 = this.Q;
            if (lg6Var5 != null) {
                lg6Var5.f();
            }
            R0();
        } else if (i == 1) {
            if (!((Boolean) objArr[2]).booleanValue() && ((Long) objArr[0]).longValue() == this.m0 && this.J0 != null) {
                ArrayList arrayList = (ArrayList) objArr[1];
                boolean z = false;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    t87 t87Var = (t87) arrayList.get(i3);
                    boolean C3 = t87Var.C3();
                    TLRPC.Message message = t87Var.k;
                    if (C3) {
                        c0(message);
                        z = true;
                    } else if ((message.action instanceof TLRPC.TL_messageActionGeoProximityReached) && uh3.D(t87.B0(message))) {
                        this.c.setImageResource(2131232218);
                        em4 em4Var = this.L;
                        if (em4Var != null) {
                            em4Var.A();
                            this.L = null;
                        }
                    }
                }
                if (z && (lg6Var2 = this.Q) != null) {
                    lg6Var2.N(this.o0);
                }
            }
        } else if (i == es7.m0) {
            long longValue = ((Long) objArr[0]).longValue();
            if (longValue == this.m0 && this.J0 != null) {
                ArrayList arrayList2 = (ArrayList) objArr[1];
                boolean z2 = false;
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    t87 t87Var2 = (t87) arrayList2.get(i4);
                    if (t87Var2.C3()) {
                        TLRPC.Message message2 = t87Var2.k;
                        TLRPC.Peer peer = message2.from_id;
                        if (peer != null) {
                            B0 = t87.B1(peer);
                        } else {
                            B0 = t87.B0(message2);
                        }
                        qg6 qg6Var = (qg6) this.p0.f(B0);
                        if (qg6Var != null) {
                            ih6 h = getLocationController().h(longValue);
                            if (h == null || h.b != t87Var2.e1()) {
                                TLRPC.Message message3 = t87Var2.k;
                                qg6Var.b = message3;
                                TLRPC.GeoPoint geoPoint = message3.media.geo;
                                vn5 vn5Var = new vn5(geoPoint.lat, geoPoint._long);
                                qg6Var.e.b(vn5Var);
                                if (this.q0 == qg6Var.a) {
                                    this.F.b(((raf) org.telegram.messenger.a.j()).newCameraUpdateLatLng(qg6Var.e.a()));
                                }
                                g45 g45Var = qg6Var.f;
                                if (g45Var != null) {
                                    g45Var.a();
                                    qg6Var.f.b(vn5Var);
                                    int i5 = t87Var2.k.media.heading;
                                    if (i5 != 0) {
                                        qg6Var.f.c(i5);
                                        if (!qg6Var.g) {
                                            qg6Var.f.a.a(xzd.b(2131231657));
                                            qg6Var.g = true;
                                        }
                                    } else if (qg6Var.g) {
                                        qg6Var.f.c(0.0f);
                                        qg6Var.f.a.a(xzd.b(2131231656));
                                        qg6Var.g = false;
                                    }
                                }
                            }
                            z2 = true;
                        }
                    }
                }
                if (z2 && (lg6Var = this.Q) != null) {
                    lg6Var.f();
                    l29 l29Var = this.O;
                    if (l29Var != null) {
                        l29Var.c(true);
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
        eu euVar;
        int i = xtb.h5;
        int themedColor = getThemedColor(i);
        Paint paint = this.g0;
        paint.setColor(themedColor);
        canvas.drawRect(rectF, paint);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        mc9 mc9Var = this.S;
        if (mc9Var != null && mc9Var.getVisibility() == 0) {
            mc9 mc9Var2 = this.S;
            rl0.a(mc9Var2, canvas, rectF, mc9Var2, viewGroup);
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
            sn5 sn5Var = this.H;
            if (sn5Var != null) {
                euVar = (eu) ((rn2) sn5Var).b;
            } else {
                euVar = null;
            }
            if (euVar != null && euVar.getParent() == this.P && euVar.getVisibility() == 0 && euVar.getAlpha() > 0.0f) {
                TextureView textureView = this.d0;
                RectF rectF2 = this.f0;
                if (textureView != null && textureView.isAttachedToWindow() && zoc.c(this.d0, this.P, rectF2)) {
                    if (euVar.getAlpha() < 1.0f) {
                        canvas.saveLayerAlpha(rectF2, (int) (euVar.getAlpha() * 255.0f));
                    } else {
                        canvas.save();
                    }
                    canvas.translate(rectF2.left, rectF2.top);
                    this.d0.draw(canvas);
                    canvas.restore();
                } else if (this.e0 != null) {
                    rectF2.set(euVar.getX(), euVar.getY(), euVar.getX() + euVar.getWidth(), euVar.getY() + euVar.getHeight());
                    this.e0.a(canvas, rectF2, euVar.getAlpha());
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
            int M = ol.M(22.0f) + a.getCurrentActionBarHeight() + this.mSystemInsets.b;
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
            ru ruVar = this.R;
            rl0.a(ruVar, canvas2, rectF, ruVar, viewGroup);
            canvas2.restore();
        }
    }

    public final void f0() {
        int i;
        gm0 gm0Var = this.Z;
        if (gm0Var != null) {
            gm0Var.updateColors();
        }
        ru ruVar = this.R;
        if (ruVar != null) {
            ruVar.invalidate();
        }
        if (this.F != null) {
            if (ol.B(getThemedColor(xtb.d6)) < 0.721f) {
                i = 2131624086;
            } else {
                i = 0;
            }
            boolean z = this.i0;
            if (i != 0) {
                if (!z) {
                    this.i0 = true;
                    this.F.i(((raf) org.telegram.messenger.a.j()).loadRawResourceStyle(org.telegram.messenger.a.b, i));
                    em4 em4Var = this.L;
                    if (em4Var != null) {
                        em4Var.E(-1);
                        this.L.B(553648127);
                    }
                }
            } else if (z) {
                this.i0 = false;
                this.F.i(null);
                em4 em4Var2 = this.L;
                if (em4Var2 != null) {
                    em4Var2.E(-16777216);
                    this.L.B(536870912);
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
                    int i = xtb.L5;
                    alertDialog$Builder.l(2131624122, 72, getThemedColor(i), null);
                    alertDialog$Builder.m(i, getResourceProvider());
                    alertDialog$Builder.a.U = pf6.M0(2131749293, null);
                    alertDialog$Builder.j(pf6.M0(2131751763, null), new dg6(this, (byte) 5));
                    alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                    showDialog(alertDialog$Builder.a);
                    return false;
                }
            } catch (Exception e) {
                ve4.g(e, true);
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
            arrayList.add(new xub(undoViewArr[i], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.wj));
            i++;
        }
        arrayList.add(new xub(this.R, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.h5));
        ira iraVar = this.r;
        if (iraVar != null) {
            editTextBoldCursor = iraVar.getSearchField();
        } else {
            editTextBoldCursor = null;
        }
        arrayList.add(new xub(editTextBoldCursor, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.j5));
        arrayList.add(new xub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.jj));
        arrayList.add(new xub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.kj));
        arrayList.add(new xub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.pj));
        arrayList.add(new xub(this.R, 393216, new Class[]{maa.class}, new String[]{"imageView"}, (Drawable[]) null, (wub) null, xtb.ej));
        arrayList.add(new xub(this.R, 393216, new Class[]{maa.class}, new String[]{"imageView"}, (Drawable[]) null, (wub) null, xtb.hj));
        arrayList.add(new xub(this.R, 393248, new Class[]{maa.class}, new String[]{"imageView"}, (Drawable[]) null, (wub) null, xtb.dj));
        arrayList.add(new xub(this.R, 393248, new Class[]{maa.class}, new String[]{"imageView"}, (Drawable[]) null, (wub) null, xtb.gj));
        arrayList.add(new xub(this.R, 196608, new Class[]{kh6.class}, new String[]{"frameLayout"}, (Drawable[]) null, (wub) null, xtb.Hi));
        return arrayList;
    }

    public final void h0(int i) {
        q7f nadVar;
        if (this.F == null) {
            return;
        }
        List<zn5> asList = Arrays.asList(new zn5[]{new Object(), new Object()});
        on5 onCreateCircleOptions = ((raf) org.telegram.messenger.a.j()).onCreateCircleOptions();
        double latitude = this.z0.getLatitude();
        double longitude = this.z0.getLongitude();
        oj2 oj2Var = (oj2) ((zo3) onCreateCircleOptions).b;
        LatLng latLng = new LatLng(latitude, longitude);
        oj2Var.getClass();
        oj2Var.a = latLng;
        double d = i;
        oj2 oj2Var2 = (oj2) ((zo3) onCreateCircleOptions).b;
        oj2Var2.b = d;
        if (s0()) {
            oj2Var2.d = -1771658281;
            oj2Var2.e = 476488663;
        } else {
            oj2Var2.d = -1774024971;
            oj2Var2.e = 474121973;
        }
        ArrayList arrayList = new ArrayList();
        for (zn5 zn5Var : asList) {
            if (zn5Var instanceof yn5) {
                arrayList.add(new x73(20.0f, (byte) 1));
            } else if (zn5Var instanceof xn5) {
                arrayList.add(new x73(20.0f, (byte) 0));
            }
        }
        oj2Var2.r = arrayList;
        oj2Var2.c = 2.0f;
        h45 h45Var = this.F;
        tp4 tp4Var = h45Var.a;
        tp4Var.getClass();
        try {
            jhe jheVar = (jhe) tp4Var.b;
            Parcel R = jheVar.R();
            csd.b(R, oj2Var2);
            Parcel Q = jheVar.Q(R, 35);
            IBinder readStrongBinder = Q.readStrongBinder();
            int i2 = g3f.b;
            if (readStrongBinder == null) {
                nadVar = 0;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.ICircleDelegate");
                if (queryLocalInterface instanceof q7f) {
                    nadVar = (q7f) queryLocalInterface;
                } else {
                    nadVar = new nad(readStrongBinder, "com.google.android.gms.maps.model.internal.ICircleDelegate", (byte) 6);
                }
            }
            Q.recycle();
            mj2 mj2Var = new mj2(nadVar);
            em4 em4Var = new em4(h45Var, mj2Var, false, (byte) 4);
            h45Var.c.put(mj2Var, em4Var);
            this.L = em4Var;
        } catch (RemoteException e) {
            h7d.k(e);
        }
    }

    public final Bitmap i0(qg6 qg6Var) {
        Bitmap bitmap;
        Bitmap bitmap2 = null;
        try {
            Bitmap createBitmap = Bitmap.createBitmap(ol.M(62.0f), ol.M(85.0f), Bitmap.Config.ARGB_8888);
            try {
                createBitmap.eraseColor(0);
                Canvas canvas = new Canvas(createBitmap);
                Drawable drawable = org.telegram.messenger.a.b.getResources().getDrawable(2131231658);
                drawable.setBounds(0, 0, ol.M(62.0f), ol.M(85.0f));
                drawable.draw(canvas);
                Paint paint = new Paint(1);
                RectF rectF = new RectF();
                canvas.save();
                canvas.save();
                oc0 oc0Var = new oc0((stb) null);
                TLRPC.User user = qg6Var.c;
                if (user != null) {
                    oc0Var.q(user);
                } else {
                    TLRPC.Chat chat = qg6Var.d;
                    if (chat != null) {
                        oc0Var.p(chat);
                    }
                }
                canvas.translate(ol.M(6.0f), ol.M(6.0f));
                oc0Var.setBounds(0, 0, ol.M(50.0f), ol.M(50.0f));
                oc0Var.draw(canvas);
                canvas.restore();
                ImageReceiver imageReceiver = qg6Var.h;
                if (imageReceiver != null && imageReceiver.C()) {
                    bitmap = qg6Var.h.n();
                } else {
                    bitmap = null;
                }
                if (bitmap != null && !bitmap.isRecycled()) {
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                    Matrix matrix = new Matrix();
                    float M = ol.M(50.0f) / bitmap.getWidth();
                    matrix.postScale(M, M);
                    matrix.postTranslate(ol.M(6.0f), ol.M(6.0f));
                    paint.setShader(bitmapShader);
                    bitmapShader.setLocalMatrix(matrix);
                    rectF.set(ol.M(6.0f), ol.M(6.0f), ol.M(56.0f), ol.M(56.0f));
                    canvas.drawRoundRect(rectF, ol.M(25.0f), ol.M(25.0f), paint);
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
                ve4.g(th, true);
                return bitmap2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override
    public final boolean isLightStatusBar() {
        if (lo2.h(getThemedColor(xtb.d6)) > 0.699999988079071d) {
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
        return this instanceof iv1;
    }

    public final void k0(ArrayList arrayList) {
        qn5 qn5Var;
        if (this.n0) {
            qn5Var = ((raf) org.telegram.messenger.a.j()).onCreateLatLngBoundsBuilder();
        } else {
            qn5Var = null;
        }
        int currentTime = getConnectionsManager().getCurrentTime();
        for (int i = 0; i < arrayList.size(); i++) {
            TLRPC.Message message = (TLRPC.Message) arrayList.get(i);
            int i2 = message.date;
            TLRPC.MessageMedia messageMedia = message.media;
            int i3 = messageMedia.period;
            if (i2 + i3 > currentTime || i3 == Integer.MAX_VALUE) {
                if (qn5Var != null) {
                    TLRPC.GeoPoint geoPoint = messageMedia.geo;
                    ((nz3) qn5Var).C(new vn5(geoPoint.lat, geoPoint._long));
                }
                c0(message);
                if (this.c.getVisibility() != 8 && t87.B1(message.from_id) != getUserConfig().e()) {
                    this.c.setVisibility(0);
                    this.E = true;
                    this.c.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(180L).setListener(new ae5(this, (byte) 14)).start();
                }
            }
        }
        if (qn5Var != null) {
            if (this.n0) {
                this.R.A0(0, ol.M(99.0f), null);
            }
            this.n0 = false;
            this.Q.N(this.o0);
            if (this.J0.C3()) {
                try {
                    nz3 nz3Var = (nz3) qn5Var;
                    vn5 a = nz3Var.z().a();
                    vn5 z0 = z0(a, 100.0d, 100.0d);
                    nz3Var.C(z0(a, -100.0d, -100.0d));
                    nz3Var.C(z0);
                    f45 z = nz3Var.z();
                    if (arrayList.size() > 1) {
                        try {
                            nn5 newCameraUpdateLatLngBounds = ((raf) org.telegram.messenger.a.j()).newCameraUpdateLatLngBounds(z, ol.M(113.0f));
                            this.G = newCameraUpdateLatLngBounds;
                            this.F.h(newCameraUpdateLatLngBounds);
                            this.G = null;
                        } catch (Exception e) {
                            ve4.g(e, true);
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
                qg6 qg6Var = (qg6) arrayList2.get(i3);
                g45 g45Var = qg6Var.e;
                if (g45Var != null && (message = qg6Var.b) != null && (messageMedia = message.media) != null && ((i2 = messageMedia.period) == Integer.MAX_VALUE || message.date + i2 > i)) {
                    arrayList.add(g45Var.a());
                }
            }
            if (this.p0.f(getUserConfig().e()) != null) {
                z = true;
            } else {
                z = false;
            }
            Location location = this.z0;
            if (location != null && !z) {
                arrayList.add(new vn5(location.getLatitude(), this.z0.getLongitude()));
            }
            if (arrayList.size() >= 2) {
                try {
                    qn5 onCreateLatLngBoundsBuilder = ((raf) org.telegram.messenger.a.j()).onCreateLatLngBoundsBuilder();
                    int size2 = arrayList.size();
                    double d = -1.7976931348623157E308d;
                    int i4 = 0;
                    double d2 = Double.MAX_VALUE;
                    double d3 = Double.MAX_VALUE;
                    double d4 = -1.7976931348623157E308d;
                    while (i4 < size2) {
                        vn5 vn5Var = (vn5) arrayList.get(i4);
                        z2 = z4;
                        try {
                            ((nz3) onCreateLatLngBoundsBuilder).C(vn5Var);
                            int i5 = size2;
                            z3 = true;
                            try {
                                double d5 = vn5Var.a;
                                if (d5 < d2) {
                                    d2 = d5;
                                }
                                if (d5 > d) {
                                    d = d5;
                                }
                                double d6 = vn5Var.b;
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
                                ve4.g(e, z3);
                                return z2;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            z3 = true;
                            ve4.g(e, z3);
                            return z2;
                        }
                    }
                    z2 = z4;
                    z3 = true;
                    double d7 = (d2 + d) / 2.0d;
                    double d8 = (d3 + d4) / 2.0d;
                    double radians = Math.toRadians(d4 - d3) * 6366198.0d * Math.cos(Math.toRadians(d7));
                    if (Math.toRadians(d - d2) * 6366198.0d < 30.0d || radians < 30.0d) {
                        nz3 nz3Var = (nz3) onCreateLatLngBoundsBuilder;
                        nz3Var.C(new vn5(1.3499999414033853E-4d + d7, d8 + Math.toDegrees(15.0d / (Math.cos(Math.toRadians(d7)) * 6366198.0d))));
                        nz3Var.C(new vn5(d7 - 1.3499999414033853E-4d, d8 + Math.toDegrees((-15.0d) / (Math.cos(Math.toRadians(d7)) * 6366198.0d))));
                    }
                    this.F.c(((raf) org.telegram.messenger.a.j()).newCameraUpdateLatLngBounds(((nz3) onCreateLatLngBoundsBuilder).z(), ol.M(60.0f)));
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
                    this.O0 = ny6.x(66.0f, measuredHeight, i2);
                } else if (b == 2) {
                    this.O0 = ny6.x(73.0f, measuredHeight, i2);
                } else {
                    this.O0 = ny6.x(66.0f, measuredHeight, i2);
                }
                og6 og6Var = this.R0;
                if (og6Var != null && og6Var.W(8) > 0) {
                    this.O0 -= ol.M(200.0f);
                }
                this.c0 = ol.M(100.0f) + (measuredHeight - this.O0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.P.getLayoutParams();
                layoutParams.height = ol.M(29.0f) + this.O0;
                this.P.setLayoutParams(layoutParams);
                this.Q.P(this.O0);
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ((eu) ((rn2) this.H).b).getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = p0();
                    h45 h45Var = this.F;
                    if (h45Var != null) {
                        h45Var.n(ol.M(70.0f), 0, ol.M(70.0f), o0());
                    }
                    ((eu) ((rn2) this.H).b).setLayoutParams(layoutParams2);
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
                    this.V.g1(0, -ol.M(i));
                    N0(false);
                    this.R.post(new ix1(this, i, (byte) 3));
                    return;
                }
                N0(false);
            }
        }
    }

    public final int o0() {
        return ol.M(10.0f) + this.h0 + this.c0;
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        l29 l29Var = this.O;
        if (l29Var != null) {
            if (z) {
                l29Var.a();
                return false;
            }
        } else {
            sn5 sn5Var = this.H;
            if (sn5Var != null && ((GLSurfaceView) ((rn2) sn5Var).f) != null && !this.J) {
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
        getNotificationCenter().b(this, es7.s);
        es7.e().b(this, es7.y4);
        es7.e().b(this, es7.z4);
        es7.e().b(this, es7.G4);
        t87 t87Var = this.J0;
        if (t87Var != null && t87Var.C3()) {
            getNotificationCenter().b(this, 1);
            getNotificationCenter().b(this, es7.m0);
        }
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        jo6 jo6Var = this.e0;
        if (jo6Var != null) {
            jo6Var.i = true;
            jo6Var.g = false;
            jo6Var.f();
            jo6Var.d = null;
            jo6Var.e = null;
            jo6Var.f = null;
        }
        es7.e().n(this, es7.y4);
        es7.e().n(this, es7.z4);
        es7.e().n(this, es7.G4);
        getNotificationCenter().n(this, es7.s);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, es7.m0);
        M0();
        if (this.G0 != null) {
            try {
                ((no3) org.telegram.messenger.a.i()).removeLocationUpdates(this.G0);
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
        this.C0 = null;
        this.D0 = null;
        try {
            sn5 sn5Var = this.H;
            if (sn5Var != null) {
                ((rn2) sn5Var).y();
            }
        } catch (Exception e2) {
            ve4.g(e2, true);
        }
        UndoView undoView = this.x[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        lg6 lg6Var = this.Q;
        if (lg6Var != null) {
            lg6Var.F();
        }
        z52 z52Var = this.T;
        if (z52Var != null) {
            z52Var.F();
        }
        eg6 eg6Var = this.Q0;
        if (eg6Var != null) {
            ol.r(eg6Var);
            this.Q0 = null;
        }
        ArrayList arrayList = this.o0;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            qg6 qg6Var = (qg6) arrayList.get(i);
            ImageReceiver imageReceiver = qg6Var.h;
            if (imageReceiver != null) {
                imageReceiver.K();
                qg6Var.h = null;
            }
        }
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        d0();
    }

    @Override
    public final void onLowMemory() {
        ys9 ys9Var;
        super.onLowMemory();
        sn5 sn5Var = this.H;
        if (sn5Var != null && this.x0 && (ys9Var = (ys9) ((o3c) ((eu) ((rn2) sn5Var).b).b).b) != null) {
            try {
                s7f s7fVar = (s7f) ys9Var.c;
                s7fVar.V(s7fVar.R(), 6);
            } catch (RemoteException e) {
                h7d.k(e);
            }
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        sn5 sn5Var = this.H;
        if (sn5Var != null && this.x0) {
            try {
                ((rn2) sn5Var).z();
            } catch (Exception e) {
                ve4.g(e, true);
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
                ((no3) org.telegram.messenger.a.i()).removeLocationUpdates(this.G0);
            } catch (Exception e2) {
                ve4.g(e2, true);
            }
        }
        P0();
    }

    @Override
    public final void onResume() {
        Activity parentActivity;
        super.onResume();
        ol.W2(getParentActivity(), this.classGuid);
        ol.z2(getParentActivity(), this.classGuid);
        sn5 sn5Var = this.H;
        if (sn5Var != null && this.x0) {
            try {
                ((rn2) sn5Var).A();
            } catch (Throwable th) {
                ve4.g(th, true);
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
        eg6 eg6Var = this.Q0;
        if (eg6Var != null) {
            ol.r(eg6Var);
            ol.e3(this.Q0, 5000L);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            f0();
        } catch (Exception e) {
            ve4.g(e, true);
        }
        try {
            ira iraVar = this.r;
            if (iraVar != null && iraVar.getSearchField() != null) {
                this.r.getSearchField().setCursorColor(getThemedColor(xtb.j5));
            }
        } catch (Exception e2) {
            ve4.g(e2, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && !z2) {
            try {
                if (((eu) ((rn2) this.H).b).getParent() instanceof ViewGroup) {
                    ((ViewGroup) ((eu) ((rn2) this.H).b).getParent()).removeView((eu) ((rn2) this.H).b);
                }
            } catch (Exception unused) {
            }
            b6 b6Var = this.P;
            if (b6Var != null) {
                b6Var.addView((eu) ((rn2) this.H).b, 0, tye.e(-1, p0(), 51));
                N0(false);
                y0();
                D0();
                return;
            }
            View view = this.fragmentView;
            if (view != null) {
                ((FrameLayout) view).addView((eu) ((rn2) this.H).b, 0, tye.e(-1, -1, 51));
            }
        }
    }

    public final int p0() {
        return ol.M(10.0f) + this.O0 + this.c0;
    }

    public final boolean q0() {
        ArrayList arrayList = (ArrayList) getLocationController().c.f(t87.B0(this.J0.k));
        if (arrayList != null && arrayList.isEmpty()) {
            k0(arrayList);
        } else {
            arrayList = null;
        }
        if (uh3.y(this.m0)) {
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-this.m0));
            if (ne2.T(M0) && !M0.megagroup) {
                return false;
            }
        }
        TLRPC.TL_messages_getRecentLocations tL_messages_getRecentLocations = new TLRPC.TL_messages_getRecentLocations();
        long B0 = t87.B0(this.J0.k);
        tL_messages_getRecentLocations.peer = getMessagesController().j1(B0);
        tL_messages_getRecentLocations.limit = 100;
        getConnectionsManager().sendRequest(tL_messages_getRecentLocations, new vw2(this, B0, (byte) 1));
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
        if ((getResourceProvider() == null && xtb.I.o()) || ol.B(getThemedColor(xtb.d6)) < 0.721f) {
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
            this.simpleActionBar.w(true);
            boolean equals = "pin".equals(H.icon);
            h45 h45Var = this.F;
            if (equals) {
                e = h45Var.e();
                f = 4.0f;
            } else {
                e = h45Var.e();
                f = 9.0f;
            }
            float f2 = e - f;
            h45 h45Var2 = this.F;
            IMapsProvider j = org.telegram.messenger.a.j();
            TLRPC.GeoPoint geoPoint = H.geo;
            h45Var2.b(((raf) j).newCameraUpdateLatLngZoom(new vn5(geoPoint.lat, geoPoint._long), f2));
            Location location = this.A0;
            if (location != null) {
                location.setLatitude(H.geo.lat);
                this.A0.setLongitude(H.geo._long);
            }
            this.Q.L(this.A0);
        }
    }

    public final void u0() {
        eg6 eg6Var;
        getLocationController().j(this.m0);
        if (!this.isPaused && (eg6Var = this.Q0) != null) {
            ol.e3(eg6Var, 5000L);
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
            ih6 h = getLocationController().h(this.m0);
            if (h != null) {
                TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
                tL_messages_editMessage.peer = getMessagesController().j1(h.a);
                tL_messages_editMessage.id = h.b;
                tL_messages_editMessage.flags |= 16384;
                TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
                tL_messages_editMessage.media = tL_inputMediaGeoLive;
                tL_inputMediaGeoLive.stopped = false;
                tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPoint();
                Location location = jh6.f(this.currentAccount).s;
                tL_messages_editMessage.media.geo_point.lat = ol.c0(location.getLatitude());
                tL_messages_editMessage.media.geo_point._long = ol.c0(location.getLongitude());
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
                inputMedia.heading = jh6.e(location);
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
                t87 t87Var = h.h;
                if (t87Var != null && (message = t87Var.k) != null && (messageMedia = message.media) != null) {
                    messageMedia.period = i2;
                    getMessagesStorage().s1(h.h.k, null, null, true);
                }
                getConnectionsManager().sendRequest(tL_messages_editMessage, null);
                es7.e().k(es7.G4, new Object[0]);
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
        if (imageView != null && imageView.getVisibility() == 0 && !this.E && (i = (e1 = zg7.e1()).getInt("proximityhint", 0)) < 3) {
            e1.edit().putInt("proximityhint", i + 1).commit();
            if (uh3.D(this.m0)) {
                this.s.u(pf6.a0("ProximityTooltioUser", null, 2131746326, mhc.k(getMessagesController().X1(Long.valueOf(this.m0)), true)));
            } else {
                this.s.u(pf6.M0(2131746327, null));
            }
            this.s.w();
        }
    }
}
