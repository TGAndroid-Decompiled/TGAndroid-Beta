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
public class te6 extends e implements kp7 {
    public Location A0;
    public int B0;
    public wq2 C0;
    public o25 D0;
    public boolean E;
    public boolean E0;
    public p25 F;
    public kl5 F0;
    public ml5 G;
    public be6 G0;
    public rl5 H;
    public TLRPC.TL_channelLocation H0;
    public ml5 I;
    public TLRPC.TL_channelLocation I0;
    public boolean J;
    public s67 J0;
    public float K;
    public boolean K0;
    public pk4 L;
    public boolean L0;
    public double M;
    public pe6 M0;
    public boolean N;
    public final byte N0;
    public qz8 O;
    public int O0;
    public b6 P;
    public ne6 P0;
    public je6 Q;
    public ce6 Q0;
    public fv R;
    public me6 R0;
    public u99 S;
    public h75 S0;
    public r52 T;
    public TL_stories.MediaArea T0;
    public View U;
    public boolean U0;
    public v66 V;
    public boolean V0;
    public moa W;
    public Boolean W0;
    public FrameLayout X;
    public FrameLayout Y;
    public jm0 Z;
    public ImageView a;
    public final RectF a0;
    public TextView b;
    public int b0;
    public ImageView c;
    public int c0;
    public moa d;
    public TextureView d0;
    public LinearLayout e;
    public jm6 e0;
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
    public final zj6 p0;
    public long q0;
    public moa r;
    public boolean r0;
    public ei5 s;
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

    public te6(int i) {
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
        this.p0 = new zj6();
        this.q0 = -1L;
        this.t0 = true;
        this.O0 = (hm.q.x - a.getCurrentActionBarHeight()) - hm.L(66.0f);
        this.V0 = true;
        this.N0 = i;
        hm.a0();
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

    public static ul5 z0(ul5 ul5Var, double d, double d2) {
        double d3 = ul5Var.a;
        return new ul5(d3 + Math.toDegrees(d / 6366198.0d), ul5Var.b + Math.toDegrees(d2 / (Math.cos(Math.toRadians(d3)) * 6366198.0d)));
    }

    public final boolean A0() {
        GLSurfaceView gLSurfaceView;
        rl5 rl5Var = this.H;
        if (rl5Var != null && (gLSurfaceView = (GLSurfaceView) ((hn2) rl5Var).f) != null && !this.J) {
            gLSurfaceView.queueEvent(new x56(this, gLSurfaceView, (byte) 10));
            return true;
        }
        return false;
    }

    public final void B0(oe6 oe6Var) {
        double d;
        double d2;
        TLRPC.Message message;
        if (oe6Var != null && (message = oe6Var.b) != null) {
            TLRPC.GeoPoint geoPoint = message.media.geo;
            d = geoPoint.lat;
            d2 = geoPoint._long;
        } else {
            s67 s67Var = this.J0;
            if (s67Var != null) {
                TLRPC.GeoPoint geoPoint2 = s67Var.k.media.geo;
                d = geoPoint2.lat;
                d2 = geoPoint2._long;
            } else {
                TLRPC.GeoPoint geoPoint3 = this.H0.geo_point;
                d = geoPoint3.lat;
                d2 = geoPoint3._long;
            }
        }
        boolean z = f21.a;
        org.telegram.messenger.a.q();
        if (this.z0 != null) {
            try {
                getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(Locale.US, "http://maps.google.com/maps?saddr=%f,%f&daddr=%f,%f", Double.valueOf(this.z0.getLatitude()), Double.valueOf(this.z0.getLongitude()), Double.valueOf(d), Double.valueOf(d2)))));
                return;
            } catch (Exception e) {
                fd4.g(e, true);
                return;
            }
        }
        try {
            getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(Locale.US, "http://maps.google.com/maps?saddr=&daddr=%f,%f", Double.valueOf(d), Double.valueOf(d2)))));
        } catch (Exception e2) {
            fd4.g(e2, true);
        }
    }

    public final void C0(final boolean z) {
        final TLRPC.User user;
        if (this.M0 != null && !j0() && getParentActivity() != null && this.z0 != null && g0()) {
            if (fh3.D(this.m0)) {
                user = getMessagesController().Y1(Long.valueOf(this.m0));
            } else {
                user = null;
            }
            showDialog(jk.B(getParentActivity(), z, user, new hh7() {
                @Override
                public final void a(int i) {
                    boolean z2 = z;
                    te6.this.w0(i, user, z2);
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
                su suVar = (su) ((hn2) this.H).b;
                TextureView textureView2 = (TextureView) l0(suVar, TextureView.class);
                this.d0 = textureView2;
                jm6 jm6Var = this.e0;
                if (textureView2 == null) {
                    surfaceView2 = (SurfaceView) l0(suVar, SurfaceView.class);
                } else {
                    surfaceView2 = null;
                }
                if (jm6Var.d != surfaceView2) {
                    jm6Var.d = surfaceView2;
                    jm6Var.a();
                }
                TextureView textureView3 = this.d0;
                if (textureView3 != null) {
                    TextureView.SurfaceTextureListener surfaceTextureListener = textureView3.getSurfaceTextureListener();
                    if (!(surfaceTextureListener instanceof qe6)) {
                        this.d0.setSurfaceTextureListener(new qe6(this, surfaceTextureListener));
                    }
                }
                P0();
            }
            TextureView textureView4 = this.d0;
            if (textureView4 == null) {
                this.e0.a();
                return;
            }
            TextureView.SurfaceTextureListener surfaceTextureListener2 = textureView4.getSurfaceTextureListener();
            if (!(surfaceTextureListener2 instanceof qe6)) {
                this.d0.setSurfaceTextureListener(new qe6(this, surfaceTextureListener2));
            }
        }
    }

    public final void E0(Location location) {
        if (location == null) {
            return;
        }
        this.z0 = new Location(location);
        oe6 oe6Var = (oe6) this.p0.f(getUserConfig().e());
        gf6 h = getLocationController().h(this.m0);
        if (oe6Var != null && h != null && oe6Var.b.id == h.b) {
            ul5 ul5Var = new ul5(location.getLatitude(), location.getLongitude());
            oe6Var.e.b(ul5Var);
            o25 o25Var = oe6Var.f;
            if (o25Var != null) {
                o25Var.b(ul5Var);
            }
            if (this.q0 == oe6Var.a) {
                this.F.b(((i7f) org.telegram.messenger.a.j()).newCameraUpdateLatLng(oe6Var.e.a()));
            }
        }
        if (this.J0 == null && this.H0 == null && this.F != null) {
            ul5 ul5Var2 = new ul5(location.getLatitude(), location.getLongitude());
            je6 je6Var = this.Q;
            if (je6Var != null) {
                je6Var.M(this.z0);
            }
            if (!this.K0) {
                this.A0 = new Location(location);
                if (this.L0) {
                    this.F.b(((i7f) org.telegram.messenger.a.j()).newCameraUpdateLatLng(ul5Var2));
                } else {
                    this.L0 = true;
                    this.F.h(((i7f) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(ul5Var2, this.F.e() - 4.0f));
                }
            }
        } else {
            this.Q.M(this.z0);
        }
        qz8 qz8Var = this.O;
        if (qz8Var != null) {
            qz8Var.c(true);
        }
        pk4 pk4Var = this.L;
        if (pk4Var != null) {
            double latitude = this.z0.getLatitude();
            double longitude = this.z0.getLongitude();
            ej2 ej2Var = (ej2) pk4Var.b;
            LatLng latLng = new LatLng(latitude, longitude);
            ej2Var.getClass();
            try {
                oue oueVar = (oue) ej2Var.a;
                Parcel R = oueVar.R();
                sod.b(R, latLng);
                oueVar.V(R, 3);
            } catch (RemoteException e) {
                w3d.k(e);
                return;
            }
        }
        wq2 wq2Var = this.C0;
        if (wq2Var != null) {
            wq2Var.a(this.z0);
        }
        Q0(true);
        R0();
    }

    public final void F0(View view) {
        jm0 c = getBaseSimpleGlass().c.c(view, null, false);
        c.q(swd.l(getResourceProvider()));
        c.s(hm.L(23.0f));
        c.r(hm.L(6.0f));
        view.setBackground(c);
        s1f.a(view);
    }

    public final void G0(s67 s67Var) {
        this.J0 = s67Var;
        this.m0 = s67.B0(s67Var.k);
    }

    public final void H0(oe6 oe6Var) {
        if (oe6Var.h == null) {
            TLRPC.User user = oe6Var.c;
            TLRPC.Chat chat = oe6Var.d;
            if (user == null && chat == 0) {
                return;
            }
            rc0 rc0Var = new rc0((wqb) null);
            if (user != null) {
                rc0Var.q(user);
            } else {
                rc0Var.p(chat);
            }
            ImageReceiver imageReceiver = new ImageReceiver(null);
            imageReceiver.d = this.currentAccount;
            imageReceiver.h1 = new z44(this, oe6Var, (byte) 19);
            imageReceiver.I();
            if (user == null) {
                user = chat;
            }
            imageReceiver.U(user, rc0Var, null);
            oe6Var.h = imageReceiver;
        }
    }

    public final void I0(int i, int i2, TLRPC.User user) {
        TLRPC.TL_messageMediaGeoLive tL_messageMediaGeoLive = new TLRPC.TL_messageMediaGeoLive();
        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
        tL_messageMediaGeoLive.geo = tL_geoPoint;
        tL_geoPoint.lat = hm.b0(this.z0.getLatitude());
        tL_messageMediaGeoLive.geo._long = hm.b0(this.z0.getLongitude());
        tL_messageMediaGeoLive.heading = hf6.e(this.z0);
        int i3 = tL_messageMediaGeoLive.flags;
        tL_messageMediaGeoLive.period = i;
        tL_messageMediaGeoLive.proximity_notification_radius = i2;
        tL_messageMediaGeoLive.flags = i3 | 9;
        this.M0.b(tL_messageMediaGeoLive, this.N0, true, 0, 0L);
        if (i2 > 0) {
            this.O.M = true;
            this.c.setImageResource(2131232217);
            qz8 qz8Var = this.O;
            if (qz8Var != null) {
                qz8Var.a();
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
        scaleX.scaleY(f4).setInterpolator(r53.h).setDuration(420L).withEndAction(new zdc((byte) 24, this, z)).start();
    }

    public final void K0() {
        if (this.F != null && this.y0) {
            wq2 wq2Var = this.C0;
            if (wq2Var == null) {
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
                        wq2Var = new wq2(new be6(this, (byte) 3));
                        this.C0 = wq2Var;
                    } else {
                        return;
                    }
                } catch (Exception e) {
                    fd4.g(e, true);
                    return;
                }
            }
            wq2Var.a(this.z0);
            wq2 wq2Var2 = this.C0;
            if (!wq2Var2.f) {
                try {
                    if (wq2Var2.b == null) {
                        SensorManager sensorManager2 = (SensorManager) org.telegram.messenger.a.b.getSystemService("sensor");
                        wq2Var2.b = sensorManager2;
                        if (sensorManager2 != null) {
                            Sensor defaultSensor = sensorManager2.getDefaultSensor(11);
                            wq2Var2.c = defaultSensor;
                            if (defaultSensor == null) {
                                wq2Var2.d = wq2Var2.b.getDefaultSensor(1);
                                wq2Var2.e = wq2Var2.b.getDefaultSensor(2);
                            }
                        } else {
                            return;
                        }
                    }
                    Sensor sensor = wq2Var2.c;
                    if (sensor != null) {
                        wq2Var2.b.registerListener(wq2Var2, sensor, 1);
                    } else {
                        Sensor sensor2 = wq2Var2.d;
                        if (sensor2 != null && wq2Var2.e != null) {
                            wq2Var2.b.registerListener(wq2Var2, sensor2, 1);
                            wq2Var2.b.registerListener(wq2Var2, wq2Var2.e, 1);
                        } else {
                            return;
                        }
                    }
                    wq2Var2.f = true;
                    wq2Var2.I = 0L;
                } catch (Exception e2) {
                    fd4.g(e2, true);
                }
            }
        }
    }

    public final void L0() {
        if (this.y0 && !this.k0) {
            if (this.G0 == null) {
                kl5 onCreateLocationRequest = ((wn3) org.telegram.messenger.a.i()).onCreateLocationRequest();
                this.F0 = onCreateLocationRequest;
                ((l25) onCreateLocationRequest).c();
                ((l25) this.F0).b();
                ((l25) this.F0).a();
                this.G0 = new be6(this, (byte) 2);
            }
            try {
                ((wn3) org.telegram.messenger.a.i()).requestLocationUpdates(this.F0, this.G0);
            } catch (Exception e) {
                fd4.g(e, true);
            }
        }
    }

    public final void M0() {
        wq2 wq2Var = this.C0;
        if (wq2Var != null && wq2Var.f) {
            wq2Var.f = false;
            wq2Var.x = false;
            try {
                wq2Var.b.unregisterListener(wq2Var);
            } catch (Exception e) {
                fd4.g(e, true);
            }
        }
    }

    public final void N0(boolean z) {
        int i;
        int i2;
        FrameLayout.LayoutParams layoutParams;
        int i3;
        xa9 L = this.R.L(0);
        if (L != null) {
            i = (int) L.a.getY();
            i2 = Math.min(i, 0) + this.O0;
            this.b0 = (this.O0 + i) - this.h0;
        } else {
            i = -this.P.getMeasuredHeight();
            this.b0 = -hm.L(41.0f);
            i2 = 0;
        }
        this.R.invalidate();
        if (((FrameLayout.LayoutParams) this.P.getLayoutParams()) != null) {
            rl5 rl5Var = this.H;
            int i4 = 4;
            if (i2 <= 0) {
                if (((su) ((hn2) rl5Var).b).getVisibility() == 0) {
                    ((su) ((hn2) this.H).b).setVisibility(4);
                    this.P.setVisibility(4);
                }
            } else if (((su) ((hn2) rl5Var).b).getVisibility() == 4) {
                ((su) ((hn2) this.H).b).setVisibility(0);
                this.P.setVisibility(0);
            }
            this.P.setTranslationY(Math.min(0, i));
            int i5 = -i;
            ((su) ((hn2) this.H).b).setTranslationY(Math.max(0, i5 / 2));
            FrameLayout frameLayout = this.X;
            float f = 48.0f;
            if (frameLayout != null) {
                frameLayout.setTranslationY(-Math.min(0, i));
                float l = Utilities.l((ow6.x(53.0f, i2 - this.h0, hm.L(46.0f) + fh0.f(this.mSystemInsets.b)) - hm.L(7.0f)) / hm.L(48.0f));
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
                int L2 = ((i2 / 2) + (i5 - hm.L(f))) - (this.h0 / 2);
                this.B0 = L2;
                view.setTranslationY(L2);
            }
            if (!z && (layoutParams = (FrameLayout.LayoutParams) ((su) ((hn2) this.H).b).getLayoutParams()) != null && layoutParams.height != p0()) {
                layoutParams.height = p0();
                p25 p25Var = this.F;
                if (p25Var != null) {
                    p25Var.n(hm.L(70.0f), 0, hm.L(70.0f), o0());
                }
                ((su) ((hn2) this.H).b).setLayoutParams(layoutParams);
            }
        }
    }

    public final void O0() {
        if (this.u0) {
            boolean z = this.w0;
            u99 u99Var = this.S;
            if (z) {
                u99Var.setEmptyView(null);
                this.e.setVisibility(8);
                this.S.setVisibility(8);
                return;
            }
            u99Var.setEmptyView(this.e);
            return;
        }
        this.e.setVisibility(8);
    }

    public final void P0() {
        rl5 rl5Var;
        boolean z;
        b6 b6Var;
        jm6 jm6Var = this.e0;
        if (jm6Var != null && (rl5Var = this.H) != null) {
            su suVar = (su) ((hn2) rl5Var).b;
            if (this.d0 == null && this.y0 && !isFinishing() && (b6Var = this.P) != null && b6Var.getVisibility() == 0 && suVar.getParent() != null && suVar.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (jm6Var.g != z) {
                jm6Var.g = z;
                if (z) {
                    jm6Var.a();
                } else {
                    jm6Var.d();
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
            wq2 wq2Var = this.C0;
            if (wq2Var != null && wq2Var.H) {
                z2 = true;
            } else {
                z2 = false;
            }
            try {
                o25 o25Var = this.D0;
                int i2 = 2131231654;
                if (o25Var == null) {
                    tk3 tk3Var = (tk3) ((i7f) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                    ((dn6) tk3Var.b).a = new LatLng(this.z0.getLatitude(), this.z0.getLongitude());
                    dn6 dn6Var = (dn6) tk3Var.b;
                    dn6Var.r = true;
                    dn6Var.e = 0.5f;
                    dn6Var.f = 0.5f;
                    if (z2) {
                        i = 2131231655;
                    } else {
                        i = 2131231654;
                    }
                    dn6Var.d = gwd.b(i);
                    this.D0 = this.F.a(tk3Var);
                    this.E0 = z2;
                } else if (z) {
                    double latitude = location.getLatitude();
                    double longitude = this.z0.getLongitude();
                    cn6 cn6Var = o25Var.a;
                    LatLng latLng = new LatLng(latitude, longitude);
                    cn6Var.getClass();
                    try {
                        qpf qpfVar = (qpf) cn6Var.a;
                        Parcel R = qpfVar.R();
                        sod.b(R, latLng);
                        qpfVar.V(R, 3);
                    } catch (RemoteException e) {
                        throw new RuntimeException(e);
                    }
                }
                o25 o25Var2 = this.D0;
                if (o25Var2 != null) {
                    if (z2 != this.E0) {
                        if (z2) {
                            i2 = 2131231655;
                        }
                        o25Var2.a.a(gwd.b(i2));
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
                fd4.g(e2, true);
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
            TLRPC.Message message = ((oe6) arrayList.get(i4)).b;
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
        hashSet.add(Integer.valueOf(brb.A6));
        hashSet.add(Integer.valueOf(brb.G6));
        hashSet.add(Integer.valueOf(brb.n5));
        hashSet.add(Integer.valueOf(brb.a7));
        hashSet.add(Integer.valueOf(brb.b7));
        hashSet.add(Integer.valueOf(brb.Ji));
        hashSet.add(Integer.valueOf(brb.fj));
        hashSet.add(Integer.valueOf(brb.ij));
        hashSet.add(Integer.valueOf(brb.U7));
        hashSet.add(Integer.valueOf(brb.T7));
        hashSet.add(Integer.valueOf(brb.S7));
        hashSet.add(Integer.valueOf(brb.R7));
        hashSet.add(Integer.valueOf(brb.Q7));
        hashSet.add(Integer.valueOf(brb.P7));
        hashSet.add(Integer.valueOf(brb.O7));
        hashSet.add(Integer.valueOf(brb.J7));
        hashSet.add(Integer.valueOf(brb.d7));
        hashSet.add(Integer.valueOf(brb.i6));
        hashSet.add(Integer.valueOf(brb.yj));
        hashSet.add(Integer.valueOf(brb.wj));
        hashSet.add(Integer.valueOf(brb.xj));
    }

    public final oe6 c0(TLRPC.Message message) {
        oe6 oe6Var;
        TLRPC.GeoPoint geoPoint = message.media.geo;
        double d = geoPoint.lat;
        double d2 = geoPoint._long;
        long B1 = s67.B1(message.from_id);
        zj6 zj6Var = this.p0;
        oe6 oe6Var2 = (oe6) zj6Var.f(B1);
        if (oe6Var2 == null) {
            ?? obj = new Object();
            obj.b = message;
            if (message.from_id instanceof TLRPC.TL_peerUser) {
                obj.c = getMessagesController().Y1(Long.valueOf(obj.b.from_id.user_id));
                obj.a = obj.b.from_id.user_id;
            } else {
                long B0 = s67.B0(message);
                if (fh3.D(B0)) {
                    obj.c = getMessagesController().Y1(Long.valueOf(B0));
                } else {
                    obj.d = getMessagesController().N0(Long.valueOf(-B0));
                }
                obj.a = B0;
            }
            H0(obj);
            try {
                tk3 tk3Var = (tk3) ((i7f) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                dn6 dn6Var = (dn6) tk3Var.b;
                ((dn6) tk3Var.b).a = new LatLng(d, d2);
                Bitmap i0 = i0(obj);
                oe6Var = obj;
                if (i0 != null) {
                    dn6Var.d = gwd.a(i0);
                    dn6Var.e = 0.5f;
                    dn6Var.f = 0.8010882f;
                    obj.e = this.F.a(tk3Var);
                    if (!nec.D(obj.c)) {
                        tk3 tk3Var2 = (tk3) ((i7f) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                        ((dn6) tk3Var2.b).a = new LatLng(d, d2);
                        dn6 dn6Var2 = (dn6) tk3Var2.b;
                        dn6Var2.r = true;
                        dn6Var2.e = 0.5f;
                        dn6Var2.f = 0.5f;
                        o25 a = this.F.a(tk3Var2);
                        obj.f = a;
                        int i = message.media.heading;
                        if (i != 0) {
                            a.c(i);
                            obj.f.a.a(gwd.b(2131231655));
                            obj.g = true;
                        } else {
                            a.c(0.0f);
                            obj.f.a.a(gwd.b(2131231654));
                            obj.g = false;
                        }
                    }
                    this.o0.add(obj);
                    zj6Var.k(obj.a, obj);
                    gf6 h = getLocationController().h(this.m0);
                    int i2 = (obj.a > getUserConfig().e() ? 1 : (obj.a == getUserConfig().e() ? 0 : -1));
                    oe6Var = obj;
                    oe6Var = obj;
                    if (i2 == 0 && h != null) {
                        int i3 = obj.b.id;
                        oe6Var = obj;
                        if (i3 == h.b) {
                            Location location = this.z0;
                            oe6Var = obj;
                            if (location != null) {
                                double latitude = location.getLatitude();
                                double longitude = this.z0.getLongitude();
                                cn6 cn6Var = obj.e.a;
                                LatLng latLng = new LatLng(latitude, longitude);
                                cn6Var.getClass();
                                try {
                                    qpf qpfVar = (qpf) cn6Var.a;
                                    Parcel R = qpfVar.R();
                                    sod.b(R, latLng);
                                    qpfVar.V(R, 3);
                                    oe6Var = obj;
                                } catch (RemoteException e) {
                                    throw new RuntimeException(e);
                                }
                            }
                        }
                    }
                }
            } catch (Exception e2) {
                fd4.g(e2, true);
                oe6Var = obj;
            }
        } else {
            oe6Var2.b = message;
            cn6 cn6Var2 = oe6Var2.e.a;
            LatLng latLng2 = new LatLng(d, d2);
            cn6Var2.getClass();
            try {
                qpf qpfVar2 = (qpf) cn6Var2.a;
                Parcel R2 = qpfVar2.R();
                sod.b(R2, latLng2);
                qpfVar2.V(R2, 3);
                int i4 = (this.q0 > oe6Var2.a ? 1 : (this.q0 == oe6Var2.a ? 0 : -1));
                oe6Var = oe6Var2;
                if (i4 == 0) {
                    this.F.b(((i7f) org.telegram.messenger.a.j()).newCameraUpdateLatLng(oe6Var2.e.a()));
                    oe6Var = oe6Var2;
                }
            } catch (RemoteException e3) {
                w3d.k(e3);
                return null;
            }
        }
        qz8 qz8Var = this.O;
        if (qz8Var != null) {
            qz8Var.c(true);
        }
        R0();
        return oe6Var;
    }

    @Override
    public final android.view.View createView(android.content.Context r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.te6.createView(android.content.Context):android.view.View");
    }

    public final void d0() {
        if (this.fragmentView != null && this.R != null) {
            gs5 gs5Var = this.mSystemInsets;
            int i = gs5Var.b;
            int i2 = gs5Var.d;
            FrameLayout frameLayout = this.X;
            if (frameLayout != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
                int f = fh0.f(i) - hm.L(6.0f);
                if (layoutParams.topMargin != f) {
                    layoutParams.topMargin = f;
                    this.X.requestLayout();
                }
            }
            this.R.setClipToPadding(false);
            this.R.setPadding(0, 0, 0, i2);
            u99 u99Var = this.S;
            if (u99Var != null) {
                u99Var.setClipToPadding(false);
                fh0.g(this.S, i, i2, a.getCurrentActionBarHeight(), 0);
            }
            if (this.fragmentView.getMeasuredHeight() > 0) {
                n0(false);
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        je6 je6Var;
        long B0;
        je6 je6Var2;
        if (i == op7.s) {
            removeSelfFromStack(true);
            return;
        }
        if (i == op7.y4) {
            this.k0 = false;
            je6 je6Var3 = this.Q;
            if (je6Var3 != null) {
                je6Var3.O(false, false);
            }
            L0();
        } else if (i == op7.z4) {
            this.k0 = true;
            je6 je6Var4 = this.Q;
            if (je6Var4 != null) {
                je6Var4.O(true, false);
            }
        } else if (i == op7.G4) {
            je6 je6Var5 = this.Q;
            if (je6Var5 != null) {
                je6Var5.f();
            }
            R0();
        } else if (i == 1) {
            if (!((Boolean) objArr[2]).booleanValue() && ((Long) objArr[0]).longValue() == this.m0 && this.J0 != null) {
                ArrayList arrayList = (ArrayList) objArr[1];
                boolean z = false;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    s67 s67Var = (s67) arrayList.get(i3);
                    boolean C3 = s67Var.C3();
                    TLRPC.Message message = s67Var.k;
                    if (C3) {
                        c0(message);
                        z = true;
                    } else if ((message.action instanceof TLRPC.TL_messageActionGeoProximityReached) && fh3.D(s67.B0(message))) {
                        this.c.setImageResource(2131232216);
                        pk4 pk4Var = this.L;
                        if (pk4Var != null) {
                            pk4Var.y();
                            this.L = null;
                        }
                    }
                }
                if (z && (je6Var2 = this.Q) != null) {
                    je6Var2.N(this.o0);
                }
            }
        } else if (i == op7.m0) {
            long longValue = ((Long) objArr[0]).longValue();
            if (longValue == this.m0 && this.J0 != null) {
                ArrayList arrayList2 = (ArrayList) objArr[1];
                boolean z2 = false;
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    s67 s67Var2 = (s67) arrayList2.get(i4);
                    if (s67Var2.C3()) {
                        TLRPC.Message message2 = s67Var2.k;
                        TLRPC.Peer peer = message2.from_id;
                        if (peer != null) {
                            B0 = s67.B1(peer);
                        } else {
                            B0 = s67.B0(message2);
                        }
                        oe6 oe6Var = (oe6) this.p0.f(B0);
                        if (oe6Var != null) {
                            gf6 h = getLocationController().h(longValue);
                            if (h == null || h.b != s67Var2.e1()) {
                                TLRPC.Message message3 = s67Var2.k;
                                oe6Var.b = message3;
                                TLRPC.GeoPoint geoPoint = message3.media.geo;
                                ul5 ul5Var = new ul5(geoPoint.lat, geoPoint._long);
                                oe6Var.e.b(ul5Var);
                                if (this.q0 == oe6Var.a) {
                                    this.F.b(((i7f) org.telegram.messenger.a.j()).newCameraUpdateLatLng(oe6Var.e.a()));
                                }
                                o25 o25Var = oe6Var.f;
                                if (o25Var != null) {
                                    o25Var.a();
                                    oe6Var.f.b(ul5Var);
                                    int i5 = s67Var2.k.media.heading;
                                    if (i5 != 0) {
                                        oe6Var.f.c(i5);
                                        if (!oe6Var.g) {
                                            oe6Var.f.a.a(gwd.b(2131231655));
                                            oe6Var.g = true;
                                        }
                                    } else if (oe6Var.g) {
                                        oe6Var.f.c(0.0f);
                                        oe6Var.f.a.a(gwd.b(2131231654));
                                        oe6Var.g = false;
                                    }
                                }
                            }
                            z2 = true;
                        }
                    }
                }
                if (z2 && (je6Var = this.Q) != null) {
                    je6Var.f();
                    qz8 qz8Var = this.O;
                    if (qz8Var != null) {
                        qz8Var.c(true);
                    }
                }
                if (z2) {
                    R0();
                }
            }
        }
    }

    public final void e0(Canvas canvas, RectF rectF) {
        su suVar;
        int i = brb.h5;
        int themedColor = getThemedColor(i);
        Paint paint = this.g0;
        paint.setColor(themedColor);
        canvas.drawRect(rectF, paint);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        u99 u99Var = this.S;
        if (u99Var != null && u99Var.getVisibility() == 0) {
            u99 u99Var2 = this.S;
            ul0.a(u99Var2, canvas, rectF, u99Var2, viewGroup);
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
            rl5 rl5Var = this.H;
            if (rl5Var != null) {
                suVar = (su) ((hn2) rl5Var).b;
            } else {
                suVar = null;
            }
            if (suVar != null && suVar.getParent() == this.P && suVar.getVisibility() == 0 && suVar.getAlpha() > 0.0f) {
                TextureView textureView = this.d0;
                RectF rectF2 = this.f0;
                if (textureView != null && textureView.isAttachedToWindow() && amc.c(this.d0, this.P, rectF2)) {
                    if (suVar.getAlpha() < 1.0f) {
                        canvas.saveLayerAlpha(rectF2, (int) (suVar.getAlpha() * 255.0f));
                    } else {
                        canvas.save();
                    }
                    canvas.translate(rectF2.left, rectF2.top);
                    this.d0.draw(canvas);
                    canvas.restore();
                } else if (this.e0 != null) {
                    rectF2.set(suVar.getX(), suVar.getY(), suVar.getX() + suVar.getWidth(), suVar.getY() + suVar.getHeight());
                    jm6 jm6Var = this.e0;
                    float alpha = suVar.getAlpha();
                    Paint paint2 = jm6Var.c;
                    Bitmap bitmap = jm6Var.e;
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
            int L = hm.L(22.0f) + a.getCurrentActionBarHeight() + this.mSystemInsets.b;
            float f = L;
            if (rectF.top >= f) {
                return;
            }
            canvas.save();
            canvas.clipRect(0.0f, Math.min(rectF.top, f), viewGroup.getWidth(), f);
            if (this.b0 < L) {
                paint.setColor(getThemedColor(i));
                paint.setAlpha(205);
                canvas.drawRect(0.0f, Math.max(this.b0, rectF.top), viewGroup.getWidth(), f, paint);
            }
            fv fvVar = this.R;
            ul0.a(fvVar, canvas, rectF, fvVar, viewGroup);
            canvas.restore();
        }
    }

    public final void f0() {
        int i;
        jm0 jm0Var = this.Z;
        if (jm0Var != null) {
            jm0Var.updateColors();
        }
        fv fvVar = this.R;
        if (fvVar != null) {
            fvVar.invalidate();
        }
        if (this.F != null) {
            if (hm.B(getThemedColor(brb.d6)) < 0.721f) {
                i = 2131624086;
            } else {
                i = 0;
            }
            boolean z = this.i0;
            if (i != 0) {
                if (!z) {
                    this.i0 = true;
                    this.F.i(((i7f) org.telegram.messenger.a.j()).loadRawResourceStyle(org.telegram.messenger.a.b, i));
                    pk4 pk4Var = this.L;
                    if (pk4Var != null) {
                        pk4Var.B(-1);
                        this.L.z(553648127);
                    }
                }
            } else if (z) {
                this.i0 = false;
                this.F.i(null);
                pk4 pk4Var2 = this.L;
                if (pk4Var2 != null) {
                    pk4Var2.B(-16777216);
                    this.L.z(536870912);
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
                    int i = brb.L5;
                    alertDialog$Builder.l(2131624120, 72, getThemedColor(i), null);
                    alertDialog$Builder.m(i, getResourceProvider());
                    alertDialog$Builder.a.U = nd6.M0(2131749269, null);
                    alertDialog$Builder.j(nd6.M0(2131751739, null), new be6(this, (byte) 5));
                    alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                    showDialog(alertDialog$Builder.a);
                    return false;
                }
            } catch (Exception e) {
                fd4.g(e, true);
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
            arrayList.add(new csb(undoViewArr[i], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.wj));
            i++;
        }
        arrayList.add(new csb(this.R, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.h5));
        moa moaVar = this.r;
        if (moaVar != null) {
            editTextBoldCursor = moaVar.getSearchField();
        } else {
            editTextBoldCursor = null;
        }
        arrayList.add(new csb(editTextBoldCursor, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.j5));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.jj));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.kj));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.pj));
        arrayList.add(new csb(this.R, 393216, new Class[]{t7a.class}, new String[]{"imageView"}, (Drawable[]) null, (bsb) null, brb.ej));
        arrayList.add(new csb(this.R, 393216, new Class[]{t7a.class}, new String[]{"imageView"}, (Drawable[]) null, (bsb) null, brb.hj));
        arrayList.add(new csb(this.R, 393248, new Class[]{t7a.class}, new String[]{"imageView"}, (Drawable[]) null, (bsb) null, brb.dj));
        arrayList.add(new csb(this.R, 393248, new Class[]{t7a.class}, new String[]{"imageView"}, (Drawable[]) null, (bsb) null, brb.gj));
        arrayList.add(new csb(this.R, 196608, new Class[]{if6.class}, new String[]{"frameLayout"}, (Drawable[]) null, (bsb) null, brb.Hi));
        return arrayList;
    }

    public final void h0(int i) {
        i4f e7dVar;
        if (this.F == null) {
            return;
        }
        List<yl5> asList = Arrays.asList(new yl5[]{new Object(), new Object()});
        nl5 onCreateCircleOptions = ((i7f) org.telegram.messenger.a.j()).onCreateCircleOptions();
        double latitude = this.z0.getLatitude();
        double longitude = this.z0.getLongitude();
        gj2 gj2Var = (gj2) ((ci4) onCreateCircleOptions).b;
        LatLng latLng = new LatLng(latitude, longitude);
        gj2Var.getClass();
        gj2Var.a = latLng;
        double d = i;
        gj2 gj2Var2 = (gj2) ((ci4) onCreateCircleOptions).b;
        gj2Var2.b = d;
        if (s0()) {
            gj2Var2.d = -1771658281;
            gj2Var2.e = 476488663;
        } else {
            gj2Var2.d = -1774024971;
            gj2Var2.e = 474121973;
        }
        ArrayList arrayList = new ArrayList();
        for (yl5 yl5Var : asList) {
            if (yl5Var instanceof xl5) {
                arrayList.add(new g73(20.0f, (byte) 1));
            } else if (yl5Var instanceof wl5) {
                arrayList.add(new g73(20.0f, (byte) 0));
            }
        }
        gj2Var2.r = arrayList;
        gj2Var2.c = 2.0f;
        p25 p25Var = this.F;
        do4 do4Var = p25Var.a;
        do4Var.getClass();
        try {
            bee beeVar = (bee) do4Var.b;
            Parcel R = beeVar.R();
            sod.b(R, gj2Var2);
            Parcel Q = beeVar.Q(R, 35);
            IBinder readStrongBinder = Q.readStrongBinder();
            int i2 = yze.b;
            if (readStrongBinder == null) {
                e7dVar = 0;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.ICircleDelegate");
                if (queryLocalInterface instanceof i4f) {
                    e7dVar = (i4f) queryLocalInterface;
                } else {
                    e7dVar = new e7d(readStrongBinder, "com.google.android.gms.maps.model.internal.ICircleDelegate", (byte) 6);
                }
            }
            Q.recycle();
            ej2 ej2Var = new ej2(e7dVar);
            pk4 pk4Var = new pk4(p25Var, ej2Var, false, (byte) 4);
            p25Var.c.put(ej2Var, pk4Var);
            this.L = pk4Var;
        } catch (RemoteException e) {
            w3d.k(e);
        }
    }

    public final Bitmap i0(oe6 oe6Var) {
        Bitmap bitmap;
        Bitmap bitmap2 = null;
        try {
            Bitmap createBitmap = Bitmap.createBitmap(hm.L(62.0f), hm.L(85.0f), Bitmap.Config.ARGB_8888);
            try {
                createBitmap.eraseColor(0);
                Canvas canvas = new Canvas(createBitmap);
                Drawable drawable = org.telegram.messenger.a.b.getResources().getDrawable(2131231656);
                drawable.setBounds(0, 0, hm.L(62.0f), hm.L(85.0f));
                drawable.draw(canvas);
                Paint paint = new Paint(1);
                RectF rectF = new RectF();
                canvas.save();
                canvas.save();
                rc0 rc0Var = new rc0((wqb) null);
                TLRPC.User user = oe6Var.c;
                if (user != null) {
                    rc0Var.q(user);
                } else {
                    TLRPC.Chat chat = oe6Var.d;
                    if (chat != null) {
                        rc0Var.p(chat);
                    }
                }
                canvas.translate(hm.L(6.0f), hm.L(6.0f));
                rc0Var.setBounds(0, 0, hm.L(50.0f), hm.L(50.0f));
                rc0Var.draw(canvas);
                canvas.restore();
                ImageReceiver imageReceiver = oe6Var.h;
                if (imageReceiver != null && imageReceiver.C()) {
                    bitmap = oe6Var.h.n();
                } else {
                    bitmap = null;
                }
                if (bitmap != null && !bitmap.isRecycled()) {
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                    Matrix matrix = new Matrix();
                    float L = hm.L(50.0f) / bitmap.getWidth();
                    matrix.postScale(L, L);
                    matrix.postTranslate(hm.L(6.0f), hm.L(6.0f));
                    paint.setShader(bitmapShader);
                    bitmapShader.setLocalMatrix(matrix);
                    rectF.set(hm.L(6.0f), hm.L(6.0f), hm.L(56.0f), hm.L(56.0f));
                    canvas.drawRoundRect(rectF, hm.L(25.0f), hm.L(25.0f), paint);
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
                fd4.g(th, true);
                return bitmap2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override
    public final boolean isLightStatusBar() {
        if (co2.h(getThemedColor(brb.d6)) > 0.699999988079071d) {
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
        pl5 pl5Var;
        if (this.n0) {
            pl5Var = ((i7f) org.telegram.messenger.a.j()).onCreateLatLngBoundsBuilder();
        } else {
            pl5Var = null;
        }
        int currentTime = getConnectionsManager().getCurrentTime();
        for (int i = 0; i < arrayList.size(); i++) {
            TLRPC.Message message = (TLRPC.Message) arrayList.get(i);
            int i2 = message.date;
            TLRPC.MessageMedia messageMedia = message.media;
            int i3 = messageMedia.period;
            if (i2 + i3 > currentTime || i3 == Integer.MAX_VALUE) {
                if (pl5Var != null) {
                    TLRPC.GeoPoint geoPoint = messageMedia.geo;
                    ((dj4) pl5Var).S(new ul5(geoPoint.lat, geoPoint._long));
                }
                c0(message);
                if (this.c.getVisibility() != 8 && s67.B1(message.from_id) != getUserConfig().e()) {
                    this.c.setVisibility(0);
                    this.E = true;
                    this.c.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(180L).setListener(new zb5(this, (byte) 14)).start();
                }
            }
        }
        if (pl5Var != null) {
            if (this.n0) {
                this.R.y0(0, hm.L(99.0f), null);
            }
            this.n0 = false;
            this.Q.N(this.o0);
            if (this.J0.C3()) {
                try {
                    dj4 dj4Var = (dj4) pl5Var;
                    ul5 a = dj4Var.h().a();
                    ul5 z0 = z0(a, 100.0d, 100.0d);
                    dj4Var.S(z0(a, -100.0d, -100.0d));
                    dj4Var.S(z0);
                    n25 h = dj4Var.h();
                    if (arrayList.size() > 1) {
                        try {
                            ml5 newCameraUpdateLatLngBounds = ((i7f) org.telegram.messenger.a.j()).newCameraUpdateLatLngBounds(h, hm.L(113.0f));
                            this.G = newCameraUpdateLatLngBounds;
                            this.F.h(newCameraUpdateLatLngBounds);
                            this.G = null;
                        } catch (Exception e) {
                            fd4.g(e, true);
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
                oe6 oe6Var = (oe6) arrayList2.get(i3);
                o25 o25Var = oe6Var.e;
                if (o25Var != null && (message = oe6Var.b) != null && (messageMedia = message.media) != null && ((i2 = messageMedia.period) == Integer.MAX_VALUE || message.date + i2 > i)) {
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
                arrayList.add(new ul5(location.getLatitude(), this.z0.getLongitude()));
            }
            if (arrayList.size() >= 2) {
                try {
                    pl5 onCreateLatLngBoundsBuilder = ((i7f) org.telegram.messenger.a.j()).onCreateLatLngBoundsBuilder();
                    int size2 = arrayList.size();
                    double d = -1.7976931348623157E308d;
                    int i4 = 0;
                    double d2 = Double.MAX_VALUE;
                    double d3 = Double.MAX_VALUE;
                    double d4 = -1.7976931348623157E308d;
                    while (i4 < size2) {
                        ul5 ul5Var = (ul5) arrayList.get(i4);
                        z2 = z4;
                        try {
                            ((dj4) onCreateLatLngBoundsBuilder).S(ul5Var);
                            int i5 = size2;
                            z3 = true;
                            try {
                                double d5 = ul5Var.a;
                                if (d5 < d2) {
                                    d2 = d5;
                                }
                                if (d5 > d) {
                                    d = d5;
                                }
                                double d6 = ul5Var.b;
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
                                fd4.g(e, z3);
                                return z2;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            z3 = true;
                            fd4.g(e, z3);
                            return z2;
                        }
                    }
                    z2 = z4;
                    z3 = true;
                    double d7 = (d2 + d) / 2.0d;
                    double d8 = (d3 + d4) / 2.0d;
                    double radians = Math.toRadians(d4 - d3) * 6366198.0d * Math.cos(Math.toRadians(d7));
                    if (Math.toRadians(d - d2) * 6366198.0d < 30.0d || radians < 30.0d) {
                        dj4 dj4Var = (dj4) onCreateLatLngBoundsBuilder;
                        dj4Var.S(new ul5(1.3499999414033853E-4d + d7, d8 + Math.toDegrees(15.0d / (Math.cos(Math.toRadians(d7)) * 6366198.0d))));
                        dj4Var.S(new ul5(d7 - 1.3499999414033853E-4d, d8 + Math.toDegrees((-15.0d) / (Math.cos(Math.toRadians(d7)) * 6366198.0d))));
                    }
                    this.F.c(((i7f) org.telegram.messenger.a.j()).newCameraUpdateLatLngBounds(((dj4) onCreateLatLngBoundsBuilder).h(), hm.L(60.0f)));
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
                    this.O0 = ow6.x(66.0f, measuredHeight, i2);
                } else if (b == 2) {
                    this.O0 = ow6.x(73.0f, measuredHeight, i2);
                } else {
                    this.O0 = ow6.x(66.0f, measuredHeight, i2);
                }
                me6 me6Var = this.R0;
                if (me6Var != null && me6Var.W(8) > 0) {
                    this.O0 -= hm.L(200.0f);
                }
                this.c0 = hm.L(100.0f) + (measuredHeight - this.O0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.P.getLayoutParams();
                layoutParams.height = hm.L(29.0f) + this.O0;
                this.P.setLayoutParams(layoutParams);
                this.Q.P(this.O0);
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ((su) ((hn2) this.H).b).getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = p0();
                    p25 p25Var = this.F;
                    if (p25Var != null) {
                        p25Var.n(hm.L(70.0f), 0, hm.L(70.0f), o0());
                    }
                    ((su) ((hn2) this.H).b).setLayoutParams(layoutParams2);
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
                    this.V.g1(0, -hm.L(i));
                    N0(false);
                    this.R.post(new jx1(this, i, (byte) 3));
                    return;
                }
                N0(false);
            }
        }
    }

    public final int o0() {
        return hm.L(10.0f) + this.h0 + this.c0;
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        qz8 qz8Var = this.O;
        if (qz8Var != null) {
            if (z) {
                qz8Var.a();
                return false;
            }
        } else {
            rl5 rl5Var = this.H;
            if (rl5Var != null && ((GLSurfaceView) ((hn2) rl5Var).f) != null && !this.J) {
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
        getNotificationCenter().b(this, op7.s);
        op7.e().b(this, op7.y4);
        op7.e().b(this, op7.z4);
        op7.e().b(this, op7.G4);
        s67 s67Var = this.J0;
        if (s67Var != null && s67Var.C3()) {
            getNotificationCenter().b(this, 1);
            getNotificationCenter().b(this, op7.m0);
        }
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        jm6 jm6Var = this.e0;
        if (jm6Var != null) {
            jm6Var.i = true;
            jm6Var.g = false;
            jm6Var.d();
            jm6Var.d = null;
            jm6Var.e = null;
            jm6Var.f = null;
        }
        op7.e().n(this, op7.y4);
        op7.e().n(this, op7.z4);
        op7.e().n(this, op7.G4);
        getNotificationCenter().n(this, op7.s);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, op7.m0);
        M0();
        if (this.G0 != null) {
            try {
                ((wn3) org.telegram.messenger.a.i()).removeLocationUpdates(this.G0);
            } catch (Exception e) {
                fd4.g(e, true);
            }
        }
        this.C0 = null;
        this.D0 = null;
        try {
            rl5 rl5Var = this.H;
            if (rl5Var != null) {
                ((hn2) rl5Var).y();
            }
        } catch (Exception e2) {
            fd4.g(e2, true);
        }
        UndoView undoView = this.x[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        je6 je6Var = this.Q;
        if (je6Var != null) {
            je6Var.F();
        }
        r52 r52Var = this.T;
        if (r52Var != null) {
            r52Var.F();
        }
        ce6 ce6Var = this.Q0;
        if (ce6Var != null) {
            hm.r(ce6Var);
            this.Q0 = null;
        }
        ArrayList arrayList = this.o0;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            oe6 oe6Var = (oe6) arrayList.get(i);
            ImageReceiver imageReceiver = oe6Var.h;
            if (imageReceiver != null) {
                imageReceiver.K();
                oe6Var.h = null;
            }
        }
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        d0();
    }

    @Override
    public final void onLowMemory() {
        gq9 gq9Var;
        super.onLowMemory();
        rl5 rl5Var = this.H;
        if (rl5Var != null && this.x0 && (gq9Var = (gq9) ((ds2) ((su) ((hn2) rl5Var).b).b).a) != null) {
            try {
                k4f k4fVar = (k4f) gq9Var.c;
                k4fVar.V(k4fVar.R(), 6);
            } catch (RemoteException e) {
                w3d.k(e);
            }
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        rl5 rl5Var = this.H;
        if (rl5Var != null && this.x0) {
            try {
                ((hn2) rl5Var).z();
            } catch (Exception e) {
                fd4.g(e, true);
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
                ((wn3) org.telegram.messenger.a.i()).removeLocationUpdates(this.G0);
            } catch (Exception e2) {
                fd4.g(e2, true);
            }
        }
        P0();
    }

    @Override
    public final void onResume() {
        Activity parentActivity;
        super.onResume();
        hm.V2(getParentActivity(), this.classGuid);
        hm.y2(getParentActivity(), this.classGuid);
        rl5 rl5Var = this.H;
        if (rl5Var != null && this.x0) {
            try {
                ((hn2) rl5Var).A();
            } catch (Throwable th) {
                fd4.g(th, true);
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
        ce6 ce6Var = this.Q0;
        if (ce6Var != null) {
            hm.r(ce6Var);
            hm.d3(this.Q0, 5000L);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            f0();
        } catch (Exception e) {
            fd4.g(e, true);
        }
        try {
            moa moaVar = this.r;
            if (moaVar != null && moaVar.getSearchField() != null) {
                this.r.getSearchField().setCursorColor(getThemedColor(brb.j5));
            }
        } catch (Exception e2) {
            fd4.g(e2, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && !z2) {
            try {
                if (((su) ((hn2) this.H).b).getParent() instanceof ViewGroup) {
                    ((ViewGroup) ((su) ((hn2) this.H).b).getParent()).removeView((su) ((hn2) this.H).b);
                }
            } catch (Exception unused) {
            }
            b6 b6Var = this.P;
            if (b6Var != null) {
                b6Var.addView((su) ((hn2) this.H).b, 0, dve.e(-1, p0(), 51));
                N0(false);
                y0();
                D0();
                return;
            }
            View view = this.fragmentView;
            if (view != null) {
                ((FrameLayout) view).addView((su) ((hn2) this.H).b, 0, dve.e(-1, -1, 51));
            }
        }
    }

    public final int p0() {
        return hm.L(10.0f) + this.O0 + this.c0;
    }

    public final boolean q0() {
        ArrayList arrayList = (ArrayList) getLocationController().c.f(s67.B0(this.J0.k));
        if (arrayList != null && arrayList.isEmpty()) {
            k0(arrayList);
        } else {
            arrayList = null;
        }
        if (fh3.y(this.m0)) {
            TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(-this.m0));
            if (de2.T(N0) && !N0.megagroup) {
                return false;
            }
        }
        TLRPC.TL_messages_getRecentLocations tL_messages_getRecentLocations = new TLRPC.TL_messages_getRecentLocations();
        long B0 = s67.B0(this.J0.k);
        tL_messages_getRecentLocations.peer = getMessagesController().k1(B0);
        tL_messages_getRecentLocations.limit = 100;
        getConnectionsManager().sendRequest(tL_messages_getRecentLocations, new ew2(this, B0, (byte) 1));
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
        if ((getResourceProvider() == null && brb.I.o()) || hm.B(getThemedColor(brb.d6)) < 0.721f) {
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
            this.simpleActionBar.p(true);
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
            p25Var2.b(((i7f) j).newCameraUpdateLatLngZoom(new ul5(geoPoint.lat, geoPoint._long), f2));
            Location location = this.A0;
            if (location != null) {
                location.setLatitude(H.geo.lat);
                this.A0.setLongitude(H.geo._long);
            }
            this.Q.L(this.A0);
        }
    }

    public final void u0() {
        ce6 ce6Var;
        getLocationController().j(this.m0);
        if (!this.isPaused && (ce6Var = this.Q0) != null) {
            hm.d3(ce6Var, 5000L);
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
            gf6 h = getLocationController().h(this.m0);
            if (h != null) {
                TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
                tL_messages_editMessage.peer = getMessagesController().k1(h.a);
                tL_messages_editMessage.id = h.b;
                tL_messages_editMessage.flags |= 16384;
                TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
                tL_messages_editMessage.media = tL_inputMediaGeoLive;
                tL_inputMediaGeoLive.stopped = false;
                tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPoint();
                Location location = hf6.f(this.currentAccount).s;
                tL_messages_editMessage.media.geo_point.lat = hm.b0(location.getLatitude());
                tL_messages_editMessage.media.geo_point._long = hm.b0(location.getLongitude());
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
                inputMedia.heading = hf6.e(location);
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
                s67 s67Var = h.h;
                if (s67Var != null && (message = s67Var.k) != null && (messageMedia = message.media) != null) {
                    messageMedia.period = i2;
                    getMessagesStorage().s1(h.h.k, null, null, true);
                }
                getConnectionsManager().sendRequest(tL_messages_editMessage, null);
                op7.e().k(op7.G4, new Object[0]);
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
        SharedPreferences f1;
        int i;
        ImageView imageView = this.c;
        if (imageView != null && imageView.getVisibility() == 0 && !this.E && (i = (f1 = ye7.f1()).getInt("proximityhint", 0)) < 3) {
            f1.edit().putInt("proximityhint", i + 1).commit();
            if (fh3.D(this.m0)) {
                this.s.u(nd6.a0("ProximityTooltioUser", null, 2131746307, nec.k(getMessagesController().Y1(Long.valueOf(this.m0)), true)));
            } else {
                this.s.u(nd6.M0(2131746308, null));
            }
            this.s.w();
        }
    }
}
