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
public class lh6 extends e implements ut7 {
    public Location A0;
    public int B0;
    public lr2 C0;
    public v45 D0;
    public boolean E;
    public boolean E0;
    public w45 F;
    public zn5 F0;
    public bo5 G;
    public tg6 G0;
    public go5 H;
    public TLRPC.TL_channelLocation H0;
    public bo5 I;
    public TLRPC.TL_channelLocation I0;
    public boolean J;
    public k97 J0;
    public float K;
    public boolean K0;
    public xp4 L;
    public boolean L0;
    public double M;
    public hh6 M0;
    public boolean N;
    public final byte N0;
    public c49 O;
    public int O0;
    public b6 P;
    public fh6 P0;
    public bh6 Q;
    public ug6 Q0;
    public xu R;
    public eh6 R0;
    public ce9 S;
    public w95 S0;
    public e62 T;
    public TL_stories.MediaArea T0;
    public View U;
    public boolean U0;
    public l96 V;
    public boolean V0;
    public hta W;
    public Boolean W0;
    public FrameLayout X;
    public FrameLayout Y;
    public lm0 Z;
    public ImageView a;
    public final RectF a0;
    public TextView b;
    public int b0;
    public ImageView c;
    public int c0;
    public hta d;
    public TextureView d0;
    public LinearLayout e;
    public ap6 e0;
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
    public final qm6 p0;
    public long q0;
    public hta r;
    public boolean r0;
    public uk5 s;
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

    public lh6(int i) {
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
        this.p0 = new qm6();
        this.q0 = -1L;
        this.t0 = true;
        this.O0 = (ul.q.x - a.getCurrentActionBarHeight()) - ul.M(66.0f);
        this.V0 = true;
        this.N0 = i;
        ul.b0();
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

    public static jo5 z0(jo5 jo5Var, double d, double d2) {
        double d3 = jo5Var.a;
        return new jo5(d3 + Math.toDegrees(d / 6366198.0d), jo5Var.b + Math.toDegrees(d2 / (Math.cos(Math.toRadians(d3)) * 6366198.0d)));
    }

    public final boolean A0() {
        GLSurfaceView gLSurfaceView;
        go5 go5Var = this.H;
        if (go5Var != null && (gLSurfaceView = (GLSurfaceView) ((vn2) go5Var).f) != null && !this.J) {
            gLSurfaceView.queueEvent(new j86(this, gLSurfaceView, (byte) 11));
            return true;
        }
        return false;
    }

    public final void B0(gh6 gh6Var) {
        double d;
        double d2;
        TLRPC.Message message;
        if (gh6Var != null && (message = gh6Var.b) != null) {
            TLRPC.GeoPoint geoPoint = message.media.geo;
            d = geoPoint.lat;
            d2 = geoPoint._long;
        } else {
            k97 k97Var = this.J0;
            if (k97Var != null) {
                TLRPC.GeoPoint geoPoint2 = k97Var.k.media.geo;
                d = geoPoint2.lat;
                d2 = geoPoint2._long;
            } else {
                TLRPC.GeoPoint geoPoint3 = this.H0.geo_point;
                d = geoPoint3.lat;
                d2 = geoPoint3._long;
            }
        }
        boolean z = j21.a;
        org.telegram.messenger.a.q();
        if (this.z0 != null) {
            try {
                getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(Locale.US, "http://maps.google.com/maps?saddr=%f,%f&daddr=%f,%f", Double.valueOf(this.z0.getLatitude()), Double.valueOf(this.z0.getLongitude()), Double.valueOf(d), Double.valueOf(d2)))));
                return;
            } catch (Exception e) {
                if4.g(e, true);
                return;
            }
        }
        try {
            getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(Locale.US, "http://maps.google.com/maps?saddr=&daddr=%f,%f", Double.valueOf(d), Double.valueOf(d2)))));
        } catch (Exception e2) {
            if4.g(e2, true);
        }
    }

    public final void C0(final boolean z) {
        final TLRPC.User user;
        if (this.M0 != null && !j0() && getParentActivity() != null && this.z0 != null && g0()) {
            if (ai3.D(this.m0)) {
                user = getMessagesController().X1(Long.valueOf(this.m0));
            } else {
                user = null;
            }
            showDialog(xj.B(getParentActivity(), z, user, new zj7() {
                @Override
                public final void a(int i) {
                    boolean z2 = z;
                    lh6.this.w0(i, user, z2);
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
                ku kuVar = (ku) ((vn2) this.H).b;
                TextureView textureView2 = (TextureView) l0(kuVar, TextureView.class);
                this.d0 = textureView2;
                ap6 ap6Var = this.e0;
                if (textureView2 == null) {
                    surfaceView2 = (SurfaceView) l0(kuVar, SurfaceView.class);
                } else {
                    surfaceView2 = null;
                }
                if (ap6Var.d != surfaceView2) {
                    ap6Var.d = surfaceView2;
                    ap6Var.c();
                }
                TextureView textureView3 = this.d0;
                if (textureView3 != null) {
                    TextureView.SurfaceTextureListener surfaceTextureListener = textureView3.getSurfaceTextureListener();
                    if (!(surfaceTextureListener instanceof ih6)) {
                        this.d0.setSurfaceTextureListener(new ih6(this, surfaceTextureListener));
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
            if (!(surfaceTextureListener2 instanceof ih6)) {
                this.d0.setSurfaceTextureListener(new ih6(this, surfaceTextureListener2));
            }
        }
    }

    public final void E0(Location location) {
        if (location == null) {
            return;
        }
        this.z0 = new Location(location);
        gh6 gh6Var = (gh6) this.p0.f(getUserConfig().e());
        yh6 h = getLocationController().h(this.m0);
        if (gh6Var != null && h != null && gh6Var.b.id == h.b) {
            jo5 jo5Var = new jo5(location.getLatitude(), location.getLongitude());
            gh6Var.e.b(jo5Var);
            v45 v45Var = gh6Var.f;
            if (v45Var != null) {
                v45Var.b(jo5Var);
            }
            if (this.q0 == gh6Var.a) {
                this.F.b(((lcf) org.telegram.messenger.a.j()).newCameraUpdateLatLng(gh6Var.e.a()));
            }
        }
        if (this.J0 == null && this.H0 == null && this.F != null) {
            jo5 jo5Var2 = new jo5(location.getLatitude(), location.getLongitude());
            bh6 bh6Var = this.Q;
            if (bh6Var != null) {
                bh6Var.M(this.z0);
            }
            if (!this.K0) {
                this.A0 = new Location(location);
                if (this.L0) {
                    this.F.b(((lcf) org.telegram.messenger.a.j()).newCameraUpdateLatLng(jo5Var2));
                } else {
                    this.L0 = true;
                    this.F.h(((lcf) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(jo5Var2, this.F.e() - 4.0f));
                }
            }
        } else {
            this.Q.M(this.z0);
        }
        c49 c49Var = this.O;
        if (c49Var != null) {
            c49Var.c(true);
        }
        xp4 xp4Var = this.L;
        if (xp4Var != null) {
            double latitude = this.z0.getLatitude();
            double longitude = this.z0.getLongitude();
            rj2 rj2Var = (rj2) xp4Var.b;
            LatLng latLng = new LatLng(latitude, longitude);
            rj2Var.getClass();
            try {
                qze qzeVar = (qze) rj2Var.a;
                Parcel R = qzeVar.R();
                wtd.b(R, latLng);
                qzeVar.V(R, 3);
            } catch (RemoteException e) {
                i8d.j(e);
                return;
            }
        }
        lr2 lr2Var = this.C0;
        if (lr2Var != null) {
            lr2Var.a(this.z0);
        }
        Q0(true);
        R0();
    }

    public final void F0(View view) {
        lm0 c = getBaseSimpleGlass().c.c(view, null, false);
        c.q(c2e.l(getResourceProvider()));
        c.s(ul.M(23.0f));
        c.r(ul.M(6.0f));
        view.setBackground(c);
        b7f.a(view);
    }

    public final void G0(k97 k97Var) {
        this.J0 = k97Var;
        this.m0 = k97.B0(k97Var.k);
    }

    public final void H0(gh6 gh6Var) {
        if (gh6Var.h == null) {
            TLRPC.User user = gh6Var.c;
            TLRPC.Chat chat = gh6Var.d;
            if (user == null && chat == 0) {
                return;
            }
            uc0 uc0Var = new uc0((nvb) null);
            if (user != null) {
                uc0Var.q(user);
            } else {
                uc0Var.p(chat);
            }
            ImageReceiver imageReceiver = new ImageReceiver(null);
            imageReceiver.d = this.currentAccount;
            imageReceiver.h1 = new c64(this, gh6Var, (byte) 19);
            imageReceiver.I();
            if (user == null) {
                user = chat;
            }
            imageReceiver.U(user, uc0Var, null);
            gh6Var.h = imageReceiver;
        }
    }

    public final void I0(int i, int i2, TLRPC.User user) {
        TLRPC.TL_messageMediaGeoLive tL_messageMediaGeoLive = new TLRPC.TL_messageMediaGeoLive();
        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
        tL_messageMediaGeoLive.geo = tL_geoPoint;
        tL_geoPoint.lat = ul.c0(this.z0.getLatitude());
        tL_messageMediaGeoLive.geo._long = ul.c0(this.z0.getLongitude());
        tL_messageMediaGeoLive.heading = zh6.e(this.z0);
        int i3 = tL_messageMediaGeoLive.flags;
        tL_messageMediaGeoLive.period = i;
        tL_messageMediaGeoLive.proximity_notification_radius = i2;
        tL_messageMediaGeoLive.flags = i3 | 9;
        this.M0.b(tL_messageMediaGeoLive, this.N0, true, 0, 0L);
        if (i2 > 0) {
            this.O.M = true;
            this.c.setImageResource(2131232219);
            c49 c49Var = this.O;
            if (c49Var != null) {
                c49Var.a();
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
        scaleX.scaleY(f4).setInterpolator(n63.h).setDuration(420L).withEndAction(new tic((byte) 24, this, z)).start();
    }

    public final void K0() {
        if (this.F != null && this.y0) {
            lr2 lr2Var = this.C0;
            if (lr2Var == null) {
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
                        lr2Var = new lr2(new tg6(this, (byte) 3));
                        this.C0 = lr2Var;
                    } else {
                        return;
                    }
                } catch (Exception e) {
                    if4.g(e, true);
                    return;
                }
            }
            lr2Var.a(this.z0);
            lr2 lr2Var2 = this.C0;
            if (!lr2Var2.f) {
                try {
                    if (lr2Var2.b == null) {
                        SensorManager sensorManager2 = (SensorManager) org.telegram.messenger.a.b.getSystemService("sensor");
                        lr2Var2.b = sensorManager2;
                        if (sensorManager2 != null) {
                            Sensor defaultSensor = sensorManager2.getDefaultSensor(11);
                            lr2Var2.c = defaultSensor;
                            if (defaultSensor == null) {
                                lr2Var2.d = lr2Var2.b.getDefaultSensor(1);
                                lr2Var2.e = lr2Var2.b.getDefaultSensor(2);
                            }
                        } else {
                            return;
                        }
                    }
                    Sensor sensor = lr2Var2.c;
                    if (sensor != null) {
                        lr2Var2.b.registerListener(lr2Var2, sensor, 1);
                    } else {
                        Sensor sensor2 = lr2Var2.d;
                        if (sensor2 != null && lr2Var2.e != null) {
                            lr2Var2.b.registerListener(lr2Var2, sensor2, 1);
                            lr2Var2.b.registerListener(lr2Var2, lr2Var2.e, 1);
                        } else {
                            return;
                        }
                    }
                    lr2Var2.f = true;
                    lr2Var2.I = 0L;
                } catch (Exception e2) {
                    if4.g(e2, true);
                }
            }
        }
    }

    public final void L0() {
        if (this.y0 && !this.k0) {
            if (this.G0 == null) {
                zn5 onCreateLocationRequest = ((uo3) org.telegram.messenger.a.i()).onCreateLocationRequest();
                this.F0 = onCreateLocationRequest;
                ((s45) onCreateLocationRequest).c();
                ((s45) this.F0).b();
                ((s45) this.F0).a();
                this.G0 = new tg6(this, (byte) 2);
            }
            try {
                ((uo3) org.telegram.messenger.a.i()).requestLocationUpdates(this.F0, this.G0);
            } catch (Exception e) {
                if4.g(e, true);
            }
        }
    }

    public final void M0() {
        lr2 lr2Var = this.C0;
        if (lr2Var != null && lr2Var.f) {
            lr2Var.f = false;
            lr2Var.x = false;
            try {
                lr2Var.b.unregisterListener(lr2Var);
            } catch (Exception e) {
                if4.g(e, true);
            }
        }
    }

    public final void N0(boolean z) {
        int i;
        int i2;
        FrameLayout.LayoutParams layoutParams;
        int i3;
        ef9 L = this.R.L(0);
        if (L != null) {
            i = (int) L.a.getY();
            i2 = Math.min(i, 0) + this.O0;
            this.b0 = (this.O0 + i) - this.h0;
        } else {
            i = -this.P.getMeasuredHeight();
            this.b0 = -ul.M(41.0f);
            i2 = 0;
        }
        this.R.invalidate();
        if (((FrameLayout.LayoutParams) this.P.getLayoutParams()) != null) {
            go5 go5Var = this.H;
            int i4 = 4;
            if (i2 <= 0) {
                if (((ku) ((vn2) go5Var).b).getVisibility() == 0) {
                    ((ku) ((vn2) this.H).b).setVisibility(4);
                    this.P.setVisibility(4);
                }
            } else if (((ku) ((vn2) go5Var).b).getVisibility() == 4) {
                ((ku) ((vn2) this.H).b).setVisibility(0);
                this.P.setVisibility(0);
            }
            this.P.setTranslationY(Math.min(0, i));
            int i5 = -i;
            ((ku) ((vn2) this.H).b).setTranslationY(Math.max(0, i5 / 2));
            FrameLayout frameLayout = this.X;
            float f = 48.0f;
            if (frameLayout != null) {
                frameLayout.setTranslationY(-Math.min(0, i));
                float l = Utilities.l((ez6.x(53.0f, i2 - this.h0, ul.M(46.0f) + hh0.h(this.mSystemInsets.b)) - ul.M(7.0f)) / ul.M(48.0f));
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
                int M = ((i2 / 2) + (i5 - ul.M(f))) - (this.h0 / 2);
                this.B0 = M;
                view.setTranslationY(M);
            }
            if (!z && (layoutParams = (FrameLayout.LayoutParams) ((ku) ((vn2) this.H).b).getLayoutParams()) != null && layoutParams.height != p0()) {
                layoutParams.height = p0();
                w45 w45Var = this.F;
                if (w45Var != null) {
                    w45Var.n(ul.M(70.0f), 0, ul.M(70.0f), o0());
                }
                ((ku) ((vn2) this.H).b).setLayoutParams(layoutParams);
            }
        }
    }

    public final void O0() {
        if (this.u0) {
            boolean z = this.w0;
            ce9 ce9Var = this.S;
            if (z) {
                ce9Var.setEmptyView(null);
                this.e.setVisibility(8);
                this.S.setVisibility(8);
                return;
            }
            ce9Var.setEmptyView(this.e);
            return;
        }
        this.e.setVisibility(8);
    }

    public final void P0() {
        go5 go5Var;
        boolean z;
        b6 b6Var;
        ap6 ap6Var = this.e0;
        if (ap6Var != null && (go5Var = this.H) != null) {
            ku kuVar = (ku) ((vn2) go5Var).b;
            if (this.d0 == null && this.y0 && !isFinishing() && (b6Var = this.P) != null && b6Var.getVisibility() == 0 && kuVar.getParent() != null && kuVar.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (ap6Var.g != z) {
                ap6Var.g = z;
                if (z) {
                    ap6Var.c();
                } else {
                    ap6Var.f();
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
            lr2 lr2Var = this.C0;
            if (lr2Var != null && lr2Var.H) {
                z2 = true;
            } else {
                z2 = false;
            }
            try {
                v45 v45Var = this.D0;
                int i2 = 2131231656;
                if (v45Var == null) {
                    xu4 xu4Var = (xu4) ((lcf) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                    ((up6) xu4Var.b).a = new LatLng(this.z0.getLatitude(), this.z0.getLongitude());
                    up6 up6Var = (up6) xu4Var.b;
                    up6Var.r = true;
                    up6Var.e = 0.5f;
                    up6Var.f = 0.5f;
                    if (z2) {
                        i = 2131231657;
                    } else {
                        i = 2131231656;
                    }
                    up6Var.d = r1e.b(i);
                    this.D0 = this.F.a(xu4Var);
                    this.E0 = z2;
                } else if (z) {
                    double latitude = location.getLatitude();
                    double longitude = this.z0.getLongitude();
                    tp6 tp6Var = v45Var.a;
                    LatLng latLng = new LatLng(latitude, longitude);
                    tp6Var.getClass();
                    try {
                        uuf uufVar = (uuf) tp6Var.a;
                        Parcel R = uufVar.R();
                        wtd.b(R, latLng);
                        uufVar.V(R, 3);
                    } catch (RemoteException e) {
                        throw new RuntimeException(e);
                    }
                }
                v45 v45Var2 = this.D0;
                if (v45Var2 != null) {
                    if (z2 != this.E0) {
                        if (z2) {
                            i2 = 2131231657;
                        }
                        v45Var2.a.a(r1e.b(i2));
                        this.E0 = z2;
                    }
                    v45 v45Var3 = this.D0;
                    if (z2) {
                        f = this.C0.G;
                    } else {
                        f = 0.0f;
                    }
                    v45Var3.c(f);
                }
            } catch (Exception e2) {
                if4.g(e2, true);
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
            TLRPC.Message message = ((gh6) arrayList.get(i4)).b;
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
        hashSet.add(Integer.valueOf(svb.A6));
        hashSet.add(Integer.valueOf(svb.G6));
        hashSet.add(Integer.valueOf(svb.n5));
        hashSet.add(Integer.valueOf(svb.a7));
        hashSet.add(Integer.valueOf(svb.b7));
        hashSet.add(Integer.valueOf(svb.Hi));
        hashSet.add(Integer.valueOf(svb.dj));
        hashSet.add(Integer.valueOf(svb.gj));
        hashSet.add(Integer.valueOf(svb.U7));
        hashSet.add(Integer.valueOf(svb.T7));
        hashSet.add(Integer.valueOf(svb.S7));
        hashSet.add(Integer.valueOf(svb.R7));
        hashSet.add(Integer.valueOf(svb.Q7));
        hashSet.add(Integer.valueOf(svb.P7));
        hashSet.add(Integer.valueOf(svb.O7));
        hashSet.add(Integer.valueOf(svb.J7));
        hashSet.add(Integer.valueOf(svb.d7));
        hashSet.add(Integer.valueOf(svb.i6));
        hashSet.add(Integer.valueOf(svb.wj));
        hashSet.add(Integer.valueOf(svb.uj));
        hashSet.add(Integer.valueOf(svb.vj));
    }

    public final gh6 c0(TLRPC.Message message) {
        gh6 gh6Var;
        TLRPC.GeoPoint geoPoint = message.media.geo;
        double d = geoPoint.lat;
        double d2 = geoPoint._long;
        long C1 = k97.C1(message.from_id);
        qm6 qm6Var = this.p0;
        gh6 gh6Var2 = (gh6) qm6Var.f(C1);
        if (gh6Var2 == null) {
            ?? obj = new Object();
            obj.b = message;
            if (message.from_id instanceof TLRPC.TL_peerUser) {
                obj.c = getMessagesController().X1(Long.valueOf(obj.b.from_id.user_id));
                obj.a = obj.b.from_id.user_id;
            } else {
                long B0 = k97.B0(message);
                if (ai3.D(B0)) {
                    obj.c = getMessagesController().X1(Long.valueOf(B0));
                } else {
                    obj.d = getMessagesController().M0(Long.valueOf(-B0));
                }
                obj.a = B0;
            }
            H0(obj);
            try {
                xu4 xu4Var = (xu4) ((lcf) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                up6 up6Var = (up6) xu4Var.b;
                ((up6) xu4Var.b).a = new LatLng(d, d2);
                Bitmap i0 = i0(obj);
                gh6Var = obj;
                if (i0 != null) {
                    up6Var.d = r1e.a(i0);
                    up6Var.e = 0.5f;
                    up6Var.f = 0.8010882f;
                    obj.e = this.F.a(xu4Var);
                    if (!ijc.D(obj.c)) {
                        xu4 xu4Var2 = (xu4) ((lcf) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                        ((up6) xu4Var2.b).a = new LatLng(d, d2);
                        up6 up6Var2 = (up6) xu4Var2.b;
                        up6Var2.r = true;
                        up6Var2.e = 0.5f;
                        up6Var2.f = 0.5f;
                        v45 a = this.F.a(xu4Var2);
                        obj.f = a;
                        int i = message.media.heading;
                        if (i != 0) {
                            a.c(i);
                            obj.f.a.a(r1e.b(2131231657));
                            obj.g = true;
                        } else {
                            a.c(0.0f);
                            obj.f.a.a(r1e.b(2131231656));
                            obj.g = false;
                        }
                    }
                    this.o0.add(obj);
                    qm6Var.k(obj.a, obj);
                    yh6 h = getLocationController().h(this.m0);
                    int i2 = (obj.a > getUserConfig().e() ? 1 : (obj.a == getUserConfig().e() ? 0 : -1));
                    gh6Var = obj;
                    gh6Var = obj;
                    if (i2 == 0 && h != null) {
                        int i3 = obj.b.id;
                        gh6Var = obj;
                        if (i3 == h.b) {
                            Location location = this.z0;
                            gh6Var = obj;
                            if (location != null) {
                                double latitude = location.getLatitude();
                                double longitude = this.z0.getLongitude();
                                tp6 tp6Var = obj.e.a;
                                LatLng latLng = new LatLng(latitude, longitude);
                                tp6Var.getClass();
                                try {
                                    uuf uufVar = (uuf) tp6Var.a;
                                    Parcel R = uufVar.R();
                                    wtd.b(R, latLng);
                                    uufVar.V(R, 3);
                                    gh6Var = obj;
                                } catch (RemoteException e) {
                                    throw new RuntimeException(e);
                                }
                            }
                        }
                    }
                }
            } catch (Exception e2) {
                if4.g(e2, true);
                gh6Var = obj;
            }
        } else {
            gh6Var2.b = message;
            tp6 tp6Var2 = gh6Var2.e.a;
            LatLng latLng2 = new LatLng(d, d2);
            tp6Var2.getClass();
            try {
                uuf uufVar2 = (uuf) tp6Var2.a;
                Parcel R2 = uufVar2.R();
                wtd.b(R2, latLng2);
                uufVar2.V(R2, 3);
                int i4 = (this.q0 > gh6Var2.a ? 1 : (this.q0 == gh6Var2.a ? 0 : -1));
                gh6Var = gh6Var2;
                if (i4 == 0) {
                    this.F.b(((lcf) org.telegram.messenger.a.j()).newCameraUpdateLatLng(gh6Var2.e.a()));
                    gh6Var = gh6Var2;
                }
            } catch (RemoteException e3) {
                i8d.j(e3);
                return null;
            }
        }
        c49 c49Var = this.O;
        if (c49Var != null) {
            c49Var.c(true);
        }
        R0();
        return gh6Var;
    }

    @Override
    public final android.view.View createView(android.content.Context r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lh6.createView(android.content.Context):android.view.View");
    }

    public final void d0() {
        if (this.fragmentView != null && this.R != null) {
            uu5 uu5Var = this.mSystemInsets;
            int i = uu5Var.b;
            int i2 = uu5Var.d;
            FrameLayout frameLayout = this.X;
            if (frameLayout != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
                int h = hh0.h(i) - ul.M(6.0f);
                if (layoutParams.topMargin != h) {
                    layoutParams.topMargin = h;
                    this.X.requestLayout();
                }
            }
            this.R.setClipToPadding(false);
            this.R.setPadding(0, 0, 0, i2);
            ce9 ce9Var = this.S;
            if (ce9Var != null) {
                ce9Var.setClipToPadding(false);
                hh0.i(this.S, i, i2, a.getCurrentActionBarHeight(), 0);
            }
            if (this.fragmentView.getMeasuredHeight() > 0) {
                n0(false);
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        bh6 bh6Var;
        long B0;
        bh6 bh6Var2;
        if (i == yt7.s) {
            removeSelfFromStack(true);
            return;
        }
        if (i == yt7.A4) {
            this.k0 = false;
            bh6 bh6Var3 = this.Q;
            if (bh6Var3 != null) {
                bh6Var3.O(false, false);
            }
            L0();
        } else if (i == yt7.B4) {
            this.k0 = true;
            bh6 bh6Var4 = this.Q;
            if (bh6Var4 != null) {
                bh6Var4.O(true, false);
            }
        } else if (i == yt7.I4) {
            bh6 bh6Var5 = this.Q;
            if (bh6Var5 != null) {
                bh6Var5.f();
            }
            R0();
        } else if (i == 1) {
            if (!((Boolean) objArr[2]).booleanValue() && ((Long) objArr[0]).longValue() == this.m0 && this.J0 != null) {
                ArrayList arrayList = (ArrayList) objArr[1];
                boolean z = false;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    k97 k97Var = (k97) arrayList.get(i3);
                    boolean D3 = k97Var.D3();
                    TLRPC.Message message = k97Var.k;
                    if (D3) {
                        c0(message);
                        z = true;
                    } else if ((message.action instanceof TLRPC.TL_messageActionGeoProximityReached) && ai3.D(k97.B0(message))) {
                        this.c.setImageResource(2131232218);
                        xp4 xp4Var = this.L;
                        if (xp4Var != null) {
                            xp4Var.C();
                            this.L = null;
                        }
                    }
                }
                if (z && (bh6Var2 = this.Q) != null) {
                    bh6Var2.N(this.o0);
                }
            }
        } else if (i == yt7.o0) {
            long longValue = ((Long) objArr[0]).longValue();
            if (longValue == this.m0 && this.J0 != null) {
                ArrayList arrayList2 = (ArrayList) objArr[1];
                boolean z2 = false;
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    k97 k97Var2 = (k97) arrayList2.get(i4);
                    if (k97Var2.D3()) {
                        TLRPC.Message message2 = k97Var2.k;
                        TLRPC.Peer peer = message2.from_id;
                        if (peer != null) {
                            B0 = k97.C1(peer);
                        } else {
                            B0 = k97.B0(message2);
                        }
                        gh6 gh6Var = (gh6) this.p0.f(B0);
                        if (gh6Var != null) {
                            yh6 h = getLocationController().h(longValue);
                            if (h == null || h.b != k97Var2.f1()) {
                                TLRPC.Message message3 = k97Var2.k;
                                gh6Var.b = message3;
                                TLRPC.GeoPoint geoPoint = message3.media.geo;
                                jo5 jo5Var = new jo5(geoPoint.lat, geoPoint._long);
                                gh6Var.e.b(jo5Var);
                                if (this.q0 == gh6Var.a) {
                                    this.F.b(((lcf) org.telegram.messenger.a.j()).newCameraUpdateLatLng(gh6Var.e.a()));
                                }
                                v45 v45Var = gh6Var.f;
                                if (v45Var != null) {
                                    v45Var.a();
                                    gh6Var.f.b(jo5Var);
                                    int i5 = k97Var2.k.media.heading;
                                    if (i5 != 0) {
                                        gh6Var.f.c(i5);
                                        if (!gh6Var.g) {
                                            gh6Var.f.a.a(r1e.b(2131231657));
                                            gh6Var.g = true;
                                        }
                                    } else if (gh6Var.g) {
                                        gh6Var.f.c(0.0f);
                                        gh6Var.f.a.a(r1e.b(2131231656));
                                        gh6Var.g = false;
                                    }
                                }
                            }
                            z2 = true;
                        }
                    }
                }
                if (z2 && (bh6Var = this.Q) != null) {
                    bh6Var.f();
                    c49 c49Var = this.O;
                    if (c49Var != null) {
                        c49Var.c(true);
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
        ku kuVar;
        int i = svb.h5;
        int themedColor = getThemedColor(i);
        Paint paint = this.g0;
        paint.setColor(themedColor);
        canvas.drawRect(rectF, paint);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        ce9 ce9Var = this.S;
        if (ce9Var != null && ce9Var.getVisibility() == 0) {
            ce9 ce9Var2 = this.S;
            yl0.a(ce9Var2, canvas, rectF, ce9Var2, viewGroup);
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
            go5 go5Var = this.H;
            if (go5Var != null) {
                kuVar = (ku) ((vn2) go5Var).b;
            } else {
                kuVar = null;
            }
            if (kuVar != null && kuVar.getParent() == this.P && kuVar.getVisibility() == 0 && kuVar.getAlpha() > 0.0f) {
                TextureView textureView = this.d0;
                RectF rectF2 = this.f0;
                if (textureView != null && textureView.isAttachedToWindow() && wqc.c(this.d0, this.P, rectF2)) {
                    if (kuVar.getAlpha() < 1.0f) {
                        canvas.saveLayerAlpha(rectF2, (int) (kuVar.getAlpha() * 255.0f));
                    } else {
                        canvas.save();
                    }
                    canvas.translate(rectF2.left, rectF2.top);
                    this.d0.draw(canvas);
                    canvas.restore();
                } else if (this.e0 != null) {
                    rectF2.set(kuVar.getX(), kuVar.getY(), kuVar.getX() + kuVar.getWidth(), kuVar.getY() + kuVar.getHeight());
                    this.e0.a(canvas, rectF2, kuVar.getAlpha());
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
            int M = ul.M(22.0f) + a.getCurrentActionBarHeight() + this.mSystemInsets.b;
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
            xu xuVar = this.R;
            yl0.a(xuVar, canvas2, rectF, xuVar, viewGroup);
            canvas2.restore();
        }
    }

    public final void f0() {
        int i;
        lm0 lm0Var = this.Z;
        if (lm0Var != null) {
            lm0Var.updateColors();
        }
        xu xuVar = this.R;
        if (xuVar != null) {
            xuVar.invalidate();
        }
        if (this.F != null) {
            if (ul.B(getThemedColor(svb.d6)) < 0.721f) {
                i = 2131624087;
            } else {
                i = 0;
            }
            boolean z = this.i0;
            if (i != 0) {
                if (!z) {
                    this.i0 = true;
                    this.F.i(((lcf) org.telegram.messenger.a.j()).loadRawResourceStyle(org.telegram.messenger.a.b, i));
                    xp4 xp4Var = this.L;
                    if (xp4Var != null) {
                        xp4Var.K(-1);
                        this.L.G(553648127);
                    }
                }
            } else if (z) {
                this.i0 = false;
                this.F.i(null);
                xp4 xp4Var2 = this.L;
                if (xp4Var2 != null) {
                    xp4Var2.K(-16777216);
                    this.L.G(536870912);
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
                    int i = svb.L5;
                    alertDialog$Builder.l(2131624123, 72, getThemedColor(i), null);
                    alertDialog$Builder.m(i, getResourceProvider());
                    alertDialog$Builder.a.U = fg6.M0(2131749294, null);
                    alertDialog$Builder.j(fg6.M0(2131751764, null), new tg6(this, (byte) 5));
                    alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                    showDialog(alertDialog$Builder.a);
                    return false;
                }
            } catch (Exception e) {
                if4.g(e, true);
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
            arrayList.add(new swb(undoViewArr[i], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.uj));
            i++;
        }
        arrayList.add(new swb(this.R, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.h5));
        hta htaVar = this.r;
        if (htaVar != null) {
            editTextBoldCursor = htaVar.getSearchField();
        } else {
            editTextBoldCursor = null;
        }
        arrayList.add(new swb(editTextBoldCursor, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.j5));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.hj));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.ij));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.nj));
        arrayList.add(new swb(this.R, 393216, new Class[]{fca.class}, new String[]{"imageView"}, (Drawable[]) null, (rwb) null, svb.cj));
        arrayList.add(new swb(this.R, 393216, new Class[]{fca.class}, new String[]{"imageView"}, (Drawable[]) null, (rwb) null, svb.fj));
        arrayList.add(new swb(this.R, 393248, new Class[]{fca.class}, new String[]{"imageView"}, (Drawable[]) null, (rwb) null, svb.bj));
        arrayList.add(new swb(this.R, 393248, new Class[]{fca.class}, new String[]{"imageView"}, (Drawable[]) null, (rwb) null, svb.ej));
        arrayList.add(new swb(this.R, 196608, new Class[]{ai6.class}, new String[]{"frameLayout"}, (Drawable[]) null, (rwb) null, svb.Fi));
        return arrayList;
    }

    public final void h0(int i) {
        k9f hcdVar;
        if (this.F == null) {
            return;
        }
        List<no5> asList = Arrays.asList(new no5[]{new Object(), new Object()});
        co5 onCreateCircleOptions = ((lcf) org.telegram.messenger.a.j()).onCreateCircleOptions();
        double latitude = this.z0.getLatitude();
        double longitude = this.z0.getLongitude();
        tj2 tj2Var = (tj2) ((pm4) onCreateCircleOptions).a;
        LatLng latLng = new LatLng(latitude, longitude);
        tj2Var.getClass();
        tj2Var.a = latLng;
        double d = i;
        tj2 tj2Var2 = (tj2) ((pm4) onCreateCircleOptions).a;
        tj2Var2.b = d;
        if (s0()) {
            tj2Var2.d = -1771658281;
            tj2Var2.e = 476488663;
        } else {
            tj2Var2.d = -1774024971;
            tj2Var2.e = 474121973;
        }
        ArrayList arrayList = new ArrayList();
        for (no5 no5Var : asList) {
            if (no5Var instanceof mo5) {
                arrayList.add(new c83(20.0f, (byte) 1));
            } else if (no5Var instanceof lo5) {
                arrayList.add(new c83(20.0f, (byte) 0));
            }
        }
        tj2Var2.r = arrayList;
        tj2Var2.c = 2.0f;
        w45 w45Var = this.F;
        et4 et4Var = w45Var.a;
        et4Var.getClass();
        try {
            dje djeVar = (dje) et4Var.b;
            Parcel R = djeVar.R();
            wtd.b(R, tj2Var2);
            Parcel Q = djeVar.Q(R, 35);
            IBinder readStrongBinder = Q.readStrongBinder();
            int i2 = a5f.b;
            if (readStrongBinder == null) {
                hcdVar = 0;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.ICircleDelegate");
                if (queryLocalInterface instanceof k9f) {
                    hcdVar = (k9f) queryLocalInterface;
                } else {
                    hcdVar = new hcd(readStrongBinder, "com.google.android.gms.maps.model.internal.ICircleDelegate", (byte) 6);
                }
            }
            Q.recycle();
            rj2 rj2Var = new rj2(hcdVar);
            xp4 xp4Var = new xp4(w45Var, rj2Var, false, (byte) 3);
            w45Var.c.put(rj2Var, xp4Var);
            this.L = xp4Var;
        } catch (RemoteException e) {
            i8d.j(e);
        }
    }

    public final Bitmap i0(gh6 gh6Var) {
        Bitmap bitmap;
        Bitmap bitmap2 = null;
        try {
            Bitmap createBitmap = Bitmap.createBitmap(ul.M(62.0f), ul.M(85.0f), Bitmap.Config.ARGB_8888);
            try {
                createBitmap.eraseColor(0);
                Canvas canvas = new Canvas(createBitmap);
                Drawable drawable = org.telegram.messenger.a.b.getResources().getDrawable(2131231658);
                drawable.setBounds(0, 0, ul.M(62.0f), ul.M(85.0f));
                drawable.draw(canvas);
                Paint paint = new Paint(1);
                RectF rectF = new RectF();
                canvas.save();
                canvas.save();
                uc0 uc0Var = new uc0((nvb) null);
                TLRPC.User user = gh6Var.c;
                if (user != null) {
                    uc0Var.q(user);
                } else {
                    TLRPC.Chat chat = gh6Var.d;
                    if (chat != null) {
                        uc0Var.p(chat);
                    }
                }
                canvas.translate(ul.M(6.0f), ul.M(6.0f));
                uc0Var.setBounds(0, 0, ul.M(50.0f), ul.M(50.0f));
                uc0Var.draw(canvas);
                canvas.restore();
                ImageReceiver imageReceiver = gh6Var.h;
                if (imageReceiver != null && imageReceiver.C()) {
                    bitmap = gh6Var.h.n();
                } else {
                    bitmap = null;
                }
                if (bitmap != null && !bitmap.isRecycled()) {
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                    Matrix matrix = new Matrix();
                    float M = ul.M(50.0f) / bitmap.getWidth();
                    matrix.postScale(M, M);
                    matrix.postTranslate(ul.M(6.0f), ul.M(6.0f));
                    paint.setShader(bitmapShader);
                    bitmapShader.setLocalMatrix(matrix);
                    rectF.set(ul.M(6.0f), ul.M(6.0f), ul.M(56.0f), ul.M(56.0f));
                    canvas.drawRoundRect(rectF, ul.M(25.0f), ul.M(25.0f), paint);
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
                if4.g(th, true);
                return bitmap2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override
    public final boolean isLightStatusBar() {
        if (qo2.h(getThemedColor(svb.d6)) > 0.699999988079071d) {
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
        return this instanceof nv1;
    }

    public final void k0(ArrayList arrayList) {
        eo5 eo5Var;
        if (this.n0) {
            eo5Var = ((lcf) org.telegram.messenger.a.j()).onCreateLatLngBoundsBuilder();
        } else {
            eo5Var = null;
        }
        int currentTime = getConnectionsManager().getCurrentTime();
        for (int i = 0; i < arrayList.size(); i++) {
            TLRPC.Message message = (TLRPC.Message) arrayList.get(i);
            int i2 = message.date;
            TLRPC.MessageMedia messageMedia = message.media;
            int i3 = messageMedia.period;
            if (i2 + i3 > currentTime || i3 == Integer.MAX_VALUE) {
                if (eo5Var != null) {
                    TLRPC.GeoPoint geoPoint = messageMedia.geo;
                    ((ad3) eo5Var).N(new jo5(geoPoint.lat, geoPoint._long));
                }
                c0(message);
                if (this.c.getVisibility() != 8 && k97.C1(message.from_id) != getUserConfig().e()) {
                    this.c.setVisibility(0);
                    this.E = true;
                    this.c.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(180L).setListener(new xw4(this, (byte) 18)).start();
                }
            }
        }
        if (eo5Var != null) {
            if (this.n0) {
                this.R.A0(0, ul.M(99.0f), null);
            }
            this.n0 = false;
            this.Q.N(this.o0);
            if (this.J0.D3()) {
                try {
                    ad3 ad3Var = (ad3) eo5Var;
                    jo5 a = ad3Var.L().a();
                    jo5 z0 = z0(a, 100.0d, 100.0d);
                    ad3Var.N(z0(a, -100.0d, -100.0d));
                    ad3Var.N(z0);
                    u45 L = ad3Var.L();
                    if (arrayList.size() > 1) {
                        try {
                            bo5 newCameraUpdateLatLngBounds = ((lcf) org.telegram.messenger.a.j()).newCameraUpdateLatLngBounds(L, ul.M(113.0f));
                            this.G = newCameraUpdateLatLngBounds;
                            this.F.h(newCameraUpdateLatLngBounds);
                            this.G = null;
                        } catch (Exception e) {
                            if4.g(e, true);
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
                gh6 gh6Var = (gh6) arrayList2.get(i3);
                v45 v45Var = gh6Var.e;
                if (v45Var != null && (message = gh6Var.b) != null && (messageMedia = message.media) != null && ((i2 = messageMedia.period) == Integer.MAX_VALUE || message.date + i2 > i)) {
                    arrayList.add(v45Var.a());
                }
            }
            if (this.p0.f(getUserConfig().e()) != null) {
                z = true;
            } else {
                z = false;
            }
            Location location = this.z0;
            if (location != null && !z) {
                arrayList.add(new jo5(location.getLatitude(), this.z0.getLongitude()));
            }
            if (arrayList.size() >= 2) {
                try {
                    eo5 onCreateLatLngBoundsBuilder = ((lcf) org.telegram.messenger.a.j()).onCreateLatLngBoundsBuilder();
                    int size2 = arrayList.size();
                    double d = -1.7976931348623157E308d;
                    int i4 = 0;
                    double d2 = Double.MAX_VALUE;
                    double d3 = Double.MAX_VALUE;
                    double d4 = -1.7976931348623157E308d;
                    while (i4 < size2) {
                        jo5 jo5Var = (jo5) arrayList.get(i4);
                        z2 = z4;
                        try {
                            ((ad3) onCreateLatLngBoundsBuilder).N(jo5Var);
                            int i5 = size2;
                            z3 = true;
                            try {
                                double d5 = jo5Var.a;
                                if (d5 < d2) {
                                    d2 = d5;
                                }
                                if (d5 > d) {
                                    d = d5;
                                }
                                double d6 = jo5Var.b;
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
                                if4.g(e, z3);
                                return z2;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            z3 = true;
                            if4.g(e, z3);
                            return z2;
                        }
                    }
                    z2 = z4;
                    z3 = true;
                    double d7 = (d2 + d) / 2.0d;
                    double d8 = (d3 + d4) / 2.0d;
                    double radians = Math.toRadians(d4 - d3) * 6366198.0d * Math.cos(Math.toRadians(d7));
                    if (Math.toRadians(d - d2) * 6366198.0d < 30.0d || radians < 30.0d) {
                        ad3 ad3Var = (ad3) onCreateLatLngBoundsBuilder;
                        ad3Var.N(new jo5(1.3499999414033853E-4d + d7, d8 + Math.toDegrees(15.0d / (Math.cos(Math.toRadians(d7)) * 6366198.0d))));
                        ad3Var.N(new jo5(d7 - 1.3499999414033853E-4d, d8 + Math.toDegrees((-15.0d) / (Math.cos(Math.toRadians(d7)) * 6366198.0d))));
                    }
                    this.F.c(((lcf) org.telegram.messenger.a.j()).newCameraUpdateLatLngBounds(((ad3) onCreateLatLngBoundsBuilder).L(), ul.M(60.0f)));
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
                    this.O0 = ez6.x(66.0f, measuredHeight, i2);
                } else if (b == 2) {
                    this.O0 = ez6.x(73.0f, measuredHeight, i2);
                } else {
                    this.O0 = ez6.x(66.0f, measuredHeight, i2);
                }
                eh6 eh6Var = this.R0;
                if (eh6Var != null && eh6Var.Y(8) > 0) {
                    this.O0 -= ul.M(200.0f);
                }
                this.c0 = ul.M(100.0f) + (measuredHeight - this.O0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.P.getLayoutParams();
                layoutParams.height = ul.M(29.0f) + this.O0;
                this.P.setLayoutParams(layoutParams);
                this.Q.P(this.O0);
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ((ku) ((vn2) this.H).b).getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = p0();
                    w45 w45Var = this.F;
                    if (w45Var != null) {
                        w45Var.n(ul.M(70.0f), 0, ul.M(70.0f), o0());
                    }
                    ((ku) ((vn2) this.H).b).setLayoutParams(layoutParams2);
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
                    this.V.g1(0, -ul.M(i));
                    N0(false);
                    this.R.post(new nx1(this, i, (byte) 3));
                    return;
                }
                N0(false);
            }
        }
    }

    public final int o0() {
        return ul.M(10.0f) + this.h0 + this.c0;
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        c49 c49Var = this.O;
        if (c49Var != null) {
            if (z) {
                c49Var.a();
                return false;
            }
        } else {
            go5 go5Var = this.H;
            if (go5Var != null && ((GLSurfaceView) ((vn2) go5Var).f) != null && !this.J) {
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
        getNotificationCenter().b(this, yt7.s);
        yt7.e().b(this, yt7.A4);
        yt7.e().b(this, yt7.B4);
        yt7.e().b(this, yt7.I4);
        k97 k97Var = this.J0;
        if (k97Var != null && k97Var.D3()) {
            getNotificationCenter().b(this, 1);
            getNotificationCenter().b(this, yt7.o0);
        }
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ap6 ap6Var = this.e0;
        if (ap6Var != null) {
            ap6Var.i = true;
            ap6Var.g = false;
            ap6Var.f();
            ap6Var.d = null;
            ap6Var.e = null;
            ap6Var.f = null;
        }
        yt7.e().n(this, yt7.A4);
        yt7.e().n(this, yt7.B4);
        yt7.e().n(this, yt7.I4);
        getNotificationCenter().n(this, yt7.s);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, yt7.o0);
        M0();
        if (this.G0 != null) {
            try {
                ((uo3) org.telegram.messenger.a.i()).removeLocationUpdates(this.G0);
            } catch (Exception e) {
                if4.g(e, true);
            }
        }
        this.C0 = null;
        this.D0 = null;
        try {
            go5 go5Var = this.H;
            if (go5Var != null) {
                ((vn2) go5Var).z();
            }
        } catch (Exception e2) {
            if4.g(e2, true);
        }
        UndoView undoView = this.x[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        bh6 bh6Var = this.Q;
        if (bh6Var != null) {
            bh6Var.F();
        }
        e62 e62Var = this.T;
        if (e62Var != null) {
            e62Var.F();
        }
        ug6 ug6Var = this.Q0;
        if (ug6Var != null) {
            ul.r(ug6Var);
            this.Q0 = null;
        }
        ArrayList arrayList = this.o0;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            gh6 gh6Var = (gh6) arrayList.get(i);
            ImageReceiver imageReceiver = gh6Var.h;
            if (imageReceiver != null) {
                imageReceiver.K();
                gh6Var.h = null;
            }
        }
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        d0();
    }

    @Override
    public final void onLowMemory() {
        ou9 ou9Var;
        super.onLowMemory();
        go5 go5Var = this.H;
        if (go5Var != null && this.x0 && (ou9Var = (ou9) ((j5c) ((ku) ((vn2) go5Var).b).b).b) != null) {
            try {
                m9f m9fVar = (m9f) ou9Var.c;
                m9fVar.V(m9fVar.R(), 6);
            } catch (RemoteException e) {
                i8d.j(e);
            }
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        go5 go5Var = this.H;
        if (go5Var != null && this.x0) {
            try {
                ((vn2) go5Var).A();
            } catch (Exception e) {
                if4.g(e, true);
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
                ((uo3) org.telegram.messenger.a.i()).removeLocationUpdates(this.G0);
            } catch (Exception e2) {
                if4.g(e2, true);
            }
        }
        P0();
    }

    @Override
    public final void onResume() {
        Activity parentActivity;
        super.onResume();
        ul.X2(getParentActivity(), this.classGuid);
        ul.A2(getParentActivity(), this.classGuid);
        go5 go5Var = this.H;
        if (go5Var != null && this.x0) {
            try {
                ((vn2) go5Var).B();
            } catch (Throwable th) {
                if4.g(th, true);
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
        ug6 ug6Var = this.Q0;
        if (ug6Var != null) {
            ul.r(ug6Var);
            ul.f3(this.Q0, 5000L);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            f0();
        } catch (Exception e) {
            if4.g(e, true);
        }
        try {
            hta htaVar = this.r;
            if (htaVar != null && htaVar.getSearchField() != null) {
                this.r.getSearchField().setCursorColor(getThemedColor(svb.j5));
            }
        } catch (Exception e2) {
            if4.g(e2, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && !z2) {
            try {
                if (((ku) ((vn2) this.H).b).getParent() instanceof ViewGroup) {
                    ((ViewGroup) ((ku) ((vn2) this.H).b).getParent()).removeView((ku) ((vn2) this.H).b);
                }
            } catch (Exception unused) {
            }
            b6 b6Var = this.P;
            if (b6Var != null) {
                b6Var.addView((ku) ((vn2) this.H).b, 0, n0f.e(-1, p0(), 51));
                N0(false);
                y0();
                D0();
                return;
            }
            View view = this.fragmentView;
            if (view != null) {
                ((FrameLayout) view).addView((ku) ((vn2) this.H).b, 0, n0f.e(-1, -1, 51));
            }
        }
    }

    public final int p0() {
        return ul.M(10.0f) + this.O0 + this.c0;
    }

    public final boolean q0() {
        ArrayList arrayList = (ArrayList) getLocationController().c.f(k97.B0(this.J0.k));
        if (arrayList != null && arrayList.isEmpty()) {
            k0(arrayList);
        } else {
            arrayList = null;
        }
        if (ai3.y(this.m0)) {
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-this.m0));
            if (se2.T(M0) && !M0.megagroup) {
                return false;
            }
        }
        TLRPC.TL_messages_getRecentLocations tL_messages_getRecentLocations = new TLRPC.TL_messages_getRecentLocations();
        long B0 = k97.B0(this.J0.k);
        tL_messages_getRecentLocations.peer = getMessagesController().j1(B0);
        tL_messages_getRecentLocations.limit = 100;
        getConnectionsManager().sendRequest(tL_messages_getRecentLocations, new ax2(this, B0, (byte) 1));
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
        if ((getResourceProvider() == null && svb.I.o()) || ul.B(getThemedColor(svb.d6)) < 0.721f) {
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
            w45 w45Var = this.F;
            if (equals) {
                e = w45Var.e();
                f = 4.0f;
            } else {
                e = w45Var.e();
                f = 9.0f;
            }
            float f2 = e - f;
            w45 w45Var2 = this.F;
            IMapsProvider j = org.telegram.messenger.a.j();
            TLRPC.GeoPoint geoPoint = H.geo;
            w45Var2.b(((lcf) j).newCameraUpdateLatLngZoom(new jo5(geoPoint.lat, geoPoint._long), f2));
            Location location = this.A0;
            if (location != null) {
                location.setLatitude(H.geo.lat);
                this.A0.setLongitude(H.geo._long);
            }
            this.Q.L(this.A0);
        }
    }

    public final void u0() {
        ug6 ug6Var;
        getLocationController().j(this.m0);
        if (!this.isPaused && (ug6Var = this.Q0) != null) {
            ul.f3(ug6Var, 5000L);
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
            yh6 h = getLocationController().h(this.m0);
            if (h != null) {
                TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
                tL_messages_editMessage.peer = getMessagesController().j1(h.a);
                tL_messages_editMessage.id = h.b;
                tL_messages_editMessage.flags |= 16384;
                TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
                tL_messages_editMessage.media = tL_inputMediaGeoLive;
                tL_inputMediaGeoLive.stopped = false;
                tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPoint();
                Location location = zh6.f(this.currentAccount).s;
                tL_messages_editMessage.media.geo_point.lat = ul.c0(location.getLatitude());
                tL_messages_editMessage.media.geo_point._long = ul.c0(location.getLongitude());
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
                inputMedia.heading = zh6.e(location);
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
                k97 k97Var = h.h;
                if (k97Var != null && (message = k97Var.k) != null && (messageMedia = message.media) != null) {
                    messageMedia.period = i2;
                    getMessagesStorage().t1(h.h.k, null, null, true);
                }
                getConnectionsManager().sendRequest(tL_messages_editMessage, null);
                yt7.e().k(yt7.I4, new Object[0]);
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
        if (imageView != null && imageView.getVisibility() == 0 && !this.E && (i = (e1 = qh7.e1()).getInt("proximityhint", 0)) < 3) {
            e1.edit().putInt("proximityhint", i + 1).commit();
            if (ai3.D(this.m0)) {
                this.s.u(fg6.a0("ProximityTooltioUser", null, 2131746287, ijc.k(getMessagesController().X1(Long.valueOf(this.m0)), true)));
            } else {
                this.s.u(fg6.M0(2131746288, null));
            }
            this.s.w();
        }
    }
}
