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
public class qj6 extends e implements uv7 {
    public boolean A0;
    public boolean B0;
    public Location C0;
    public Location D0;
    public int E0;
    public mr2 F0;
    public i85 G0;
    public boolean H;
    public boolean H0;
    public j85 I;
    public dq5 I0;
    public fq5 J;
    public zi6 J0;
    public kq5 K;
    public jub K0;
    public fq5 L;
    public jub L0;
    public boolean M;
    public xa7 M0;
    public float N;
    public boolean N0;
    public dy3 O;
    public boolean O0;
    public double P;
    public mj6 P0;
    public boolean Q;
    public final byte Q0;
    public q59 R;
    public int R0;
    public a6 S;
    public kj6 S0;
    public hj6 T;
    public aj6 T0;
    public ov U;
    public jj6 U0;
    public kf9 V;
    public id5 V0;
    public x52 W;
    public uac W0;
    public View X;
    public boolean X0;
    public tb6 Y;
    public boolean Y0;
    public tta Z;
    public Boolean Z0;
    public ImageView a;
    public FrameLayout a0;
    public TextView b;
    public FrameLayout b0;
    public ImageView c;
    public in0 c0;
    public tta d;
    public final RectF d0;
    public LinearLayout e;
    public int e0;
    public ImageView f;
    public int f0;
    public TextureView g0;
    public TextView h;
    public er6 h0;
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
    public tta r;
    public final ArrayList r0;
    public ym5 s;
    public final xo6 s0;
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

    public qj6(int i) {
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
        this.s0 = new xo6();
        this.t0 = -1L;
        this.w0 = true;
        this.R0 = (nm.q.x - a.getCurrentActionBarHeight()) - nm.M(66.0f);
        this.Y0 = true;
        this.Q0 = i;
        nm.b0();
    }

    public static nq5 H0(nq5 nq5Var, double d, double d2) {
        double d3 = nq5Var.a;
        return new nq5(d3 + Math.toDegrees(d / 6366198.0d), nq5Var.b + Math.toDegrees(d2 / (Math.cos(Math.toRadians(d3)) * 6366198.0d)));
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
        if ((getResourceProvider() == null && aje.I.o()) || nm.B(getThemedColor(aje.X5)) < 0.721f) {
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
            j85 j85Var = this.I;
            if (equals) {
                e = j85Var.e();
                f = 4.0f;
            } else {
                e = j85Var.e();
                f = 9.0f;
            }
            float f2 = e - f;
            j85 j85Var2 = this.I;
            IMapsProvider j = org.telegram.messenger.a.j();
            t0c t0cVar = H.geo;
            j85Var2.b(((q7i) j).newCameraUpdateLatLngZoom(new nq5(t0cVar.lat, t0cVar._long), f2));
            Location location = this.D0;
            if (location != null) {
                location.setLatitude(H.geo.lat);
                this.D0.setLongitude(H.geo._long);
            }
            this.T.L(this.D0);
        }
    }

    public final void C0() {
        aj6 aj6Var;
        getLocationController().j(this.p0);
        if (!this.isPaused && (aj6Var = this.T0) != null) {
            nm.i3(aj6Var, 5000L);
        }
    }

    public final void D0() {
        this.glassEngine.g();
    }

    public final void E0(int i, qzc qzcVar, boolean z) {
        int i2;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        if (z) {
            dk6 h = getLocationController().h(this.p0);
            if (h != null) {
                cxd cxdVar = new cxd();
                cxdVar.peer = getMessagesController().n1(h.a);
                cxdVar.id = h.b;
                TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
                cxdVar.media = tL_inputMediaGeoLive;
                tL_inputMediaGeoLive.stopped = false;
                tL_inputMediaGeoLive.geo_point = new g4c((byte) 0);
                Location location = ek6.f(this.currentAccount).s;
                cxdVar.media.geo_point.lat = nm.c0(location.getLatitude());
                cxdVar.media.geo_point._long = nm.c0(location.getLongitude());
                cxdVar.media.geo_point.accuracy_radius = (int) location.getAccuracy();
                TLRPC.InputMedia inputMedia = cxdVar.media;
                f4c f4cVar = inputMedia.geo_point;
                if (f4cVar.accuracy_radius != 0) {
                    f4cVar.flags |= 1;
                }
                int i3 = h.g;
                int i4 = h.f;
                if (i3 != i4) {
                    inputMedia.proximity_notification_radius = i4;
                    inputMedia.flags |= 8;
                }
                inputMedia.heading = ek6.e(location);
                TLRPC.InputMedia inputMedia2 = cxdVar.media;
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
                xa7 xa7Var = h.h;
                if (xa7Var != null && (message = xa7Var.k) != null && (messageMedia = message.media) != null) {
                    messageMedia.period = i2;
                    getMessagesStorage().w1(h.h.k, null, null, true);
                }
                getConnectionsManager().sendRequest(cxdVar, null);
                yv7.e().k(yv7.M4, new Object[0]);
                return;
            }
            return;
        }
        Q0(i, 0, qzcVar);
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
        if (imageView != null && imageView.getVisibility() == 0 && !this.H && (i = (g1 = gj7.g1()).getInt("proximityhint", 0)) < 3) {
            g1.edit().putInt("proximityhint", i + 1).commit();
            if (fj3.D(this.p0)) {
                this.s.v(ki6.a0("ProximityTooltioUser", null, 2131746176, n6f.k(getMessagesController().b2(Long.valueOf(this.p0)), true)));
            } else {
                this.s.v(ki6.M0(2131746177, null));
            }
            this.s.y();
        }
    }

    public final boolean I0() {
        GLSurfaceView gLSurfaceView;
        kq5 kq5Var = this.K;
        if (kq5Var != null && (gLSurfaceView = (GLSurfaceView) ((un2) kq5Var).f) != null && !this.M) {
            gLSurfaceView.queueEvent(new j66(this, gLSurfaceView, (byte) 23));
            return true;
        }
        return false;
    }

    public final void J0(lj6 lj6Var) {
        double d;
        double d2;
        TLRPC.Message message;
        if (lj6Var != null && (message = lj6Var.b) != null) {
            t0c t0cVar = message.media.geo;
            d = t0cVar.lat;
            d2 = t0cVar._long;
        } else {
            xa7 xa7Var = this.M0;
            if (xa7Var != null) {
                t0c t0cVar2 = xa7Var.k.media.geo;
                d = t0cVar2.lat;
                d2 = t0cVar2._long;
            } else {
                t0c t0cVar3 = this.K0.geo_point;
                d = t0cVar3.lat;
                d2 = t0cVar3._long;
            }
        }
        boolean z = y21.a;
        org.telegram.messenger.a.q();
        if (this.C0 != null) {
            try {
                getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(Locale.US, "http://maps.google.com/maps?saddr=%f,%f&daddr=%f,%f", Double.valueOf(this.C0.getLatitude()), Double.valueOf(this.C0.getLongitude()), Double.valueOf(d), Double.valueOf(d2)))));
                return;
            } catch (Exception e) {
                tg4.g(e, true);
                return;
            }
        }
        try {
            getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(Locale.US, "http://maps.google.com/maps?saddr=&daddr=%f,%f", Double.valueOf(d), Double.valueOf(d2)))));
        } catch (Exception e2) {
            tg4.g(e2, true);
        }
    }

    public final void K0(final boolean z) {
        final qzc qzcVar;
        if (this.P0 != null && !r0() && getParentActivity() != null && this.C0 != null && o0()) {
            if (fj3.D(this.p0)) {
                qzcVar = getMessagesController().b2(Long.valueOf(this.p0));
            } else {
                qzcVar = null;
            }
            showDialog(qk.B(getParentActivity(), z, qzcVar, new ql7() {
                @Override
                public final void a(int i) {
                    boolean z2 = z;
                    qj6.this.E0(i, qzcVar, z2);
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
                u6a u6aVar = (u6a) ((un2) this.K).b;
                TextureView textureView2 = (TextureView) t0(u6aVar, TextureView.class);
                this.g0 = textureView2;
                er6 er6Var = this.h0;
                if (textureView2 == null) {
                    surfaceView2 = (SurfaceView) t0(u6aVar, SurfaceView.class);
                } else {
                    surfaceView2 = null;
                }
                if (er6Var.d != surfaceView2) {
                    er6Var.d = surfaceView2;
                    er6Var.c();
                }
                TextureView textureView3 = this.g0;
                if (textureView3 != null) {
                    TextureView.SurfaceTextureListener surfaceTextureListener = textureView3.getSurfaceTextureListener();
                    if (!(surfaceTextureListener instanceof nj6)) {
                        this.g0.setSurfaceTextureListener(new nj6(this, surfaceTextureListener));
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
            if (!(surfaceTextureListener2 instanceof nj6)) {
                this.g0.setSurfaceTextureListener(new nj6(this, surfaceTextureListener2));
            }
        }
    }

    public final void M0(Location location) {
        if (location == null) {
            return;
        }
        this.C0 = new Location(location);
        lj6 lj6Var = (lj6) this.s0.f(getUserConfig().e());
        dk6 h = getLocationController().h(this.p0);
        if (lj6Var != null && h != null && lj6Var.b.id == h.b) {
            nq5 nq5Var = new nq5(location.getLatitude(), location.getLongitude());
            lj6Var.e.b(nq5Var);
            i85 i85Var = lj6Var.f;
            if (i85Var != null) {
                i85Var.b(nq5Var);
            }
            if (this.t0 == lj6Var.a) {
                this.I.b(((q7i) org.telegram.messenger.a.j()).newCameraUpdateLatLng(lj6Var.e.a()));
            }
        }
        if (this.M0 == null && this.K0 == null && this.I != null) {
            nq5 nq5Var2 = new nq5(location.getLatitude(), location.getLongitude());
            hj6 hj6Var = this.T;
            if (hj6Var != null) {
                hj6Var.M(this.C0);
            }
            if (!this.N0) {
                this.D0 = new Location(location);
                if (this.O0) {
                    this.I.b(((q7i) org.telegram.messenger.a.j()).newCameraUpdateLatLng(nq5Var2));
                } else {
                    this.O0 = true;
                    this.I.h(((q7i) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(nq5Var2, this.I.e() - 4.0f));
                }
            }
        } else {
            this.T.M(this.C0);
        }
        q59 q59Var = this.R;
        if (q59Var != null) {
            q59Var.c(true);
        }
        dy3 dy3Var = this.O;
        if (dy3Var != null) {
            double latitude = this.C0.getLatitude();
            double longitude = this.C0.getLongitude();
            rj2 rj2Var = (rj2) dy3Var.b;
            LatLng latLng = new LatLng(latitude, longitude);
            rj2Var.getClass();
            try {
                poh pohVar = (poh) rj2Var.a;
                Parcel R = pohVar.R();
                yig.b(R, latLng);
                pohVar.V(R, 3);
            } catch (RemoteException e) {
                i1g.i(e);
                return;
            }
        }
        mr2 mr2Var = this.F0;
        if (mr2Var != null) {
            mr2Var.a(this.C0);
        }
        Y0(true);
        Z0();
    }

    public final void N0(View view) {
        in0 c = getBaseSimpleGlass().c.c(view, null, false);
        c.q(ksg.m(getResourceProvider()));
        c.s(nm.M(23.0f));
        c.r(nm.M(6.0f));
        view.setBackground(c);
        cxh.a(view);
    }

    public final void O0(xa7 xa7Var) {
        this.M0 = xa7Var;
        this.p0 = xa7.E0(xa7Var.k);
    }

    public final void P0(lj6 lj6Var) {
        if (lj6Var.h == null) {
            qzc qzcVar = lj6Var.c;
            tub tubVar = lj6Var.d;
            if (qzcVar == null && tubVar == 0) {
                return;
            }
            sd0 sd0Var = new sd0((wie) null);
            if (qzcVar != null) {
                sd0Var.p(qzcVar);
            } else {
                sd0Var.o(tubVar);
            }
            ImageReceiver imageReceiver = new ImageReceiver(null);
            imageReceiver.d = this.currentAccount;
            imageReceiver.k1 = new ix3(this, lj6Var, (byte) 23);
            imageReceiver.H();
            if (qzcVar == null) {
                qzcVar = tubVar;
            }
            imageReceiver.S(qzcVar, sd0Var, null);
            lj6Var.h = imageReceiver;
        }
    }

    public final void Q0(int i, int i2, qzc qzcVar) {
        TLRPC.TL_messageMediaGeoLive tL_messageMediaGeoLive = new TLRPC.TL_messageMediaGeoLive();
        ?? tLObject = new TLObject();
        tL_messageMediaGeoLive.geo = tLObject;
        tLObject.lat = nm.c0(this.C0.getLatitude());
        tL_messageMediaGeoLive.geo._long = nm.c0(this.C0.getLongitude());
        tL_messageMediaGeoLive.heading = ek6.e(this.C0);
        int i3 = tL_messageMediaGeoLive.flags;
        tL_messageMediaGeoLive.period = i;
        tL_messageMediaGeoLive.proximity_notification_radius = i2;
        tL_messageMediaGeoLive.flags = i3 | 9;
        this.P0.c(tL_messageMediaGeoLive, this.Q0, true, 0, 0L);
        if (i2 > 0) {
            this.R.P = true;
            this.c.setImageResource(2131232226);
            q59 q59Var = this.R;
            if (q59Var != null) {
                q59Var.a();
            }
            z0().k(0L, 24, Integer.valueOf(i2), qzcVar, null, null);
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
        scaleX.scaleY(f4).setInterpolator(h63.h).setDuration(420L).withEndAction(new a6f(this, z, (byte) 24)).start();
    }

    public final void S0() {
        if (this.I != null && this.B0) {
            mr2 mr2Var = this.F0;
            if (mr2Var == null) {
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
                        mr2Var = new mr2(new zi6(this, (byte) 3));
                        this.F0 = mr2Var;
                    } else {
                        return;
                    }
                } catch (Exception e) {
                    tg4.g(e, true);
                    return;
                }
            }
            mr2Var.a(this.C0);
            mr2 mr2Var2 = this.F0;
            if (!mr2Var2.f) {
                try {
                    if (mr2Var2.b == null) {
                        SensorManager sensorManager2 = (SensorManager) org.telegram.messenger.a.b.getSystemService("sensor");
                        mr2Var2.b = sensorManager2;
                        if (sensorManager2 != null) {
                            Sensor defaultSensor = sensorManager2.getDefaultSensor(11);
                            mr2Var2.c = defaultSensor;
                            if (defaultSensor == null) {
                                mr2Var2.d = mr2Var2.b.getDefaultSensor(1);
                                mr2Var2.e = mr2Var2.b.getDefaultSensor(2);
                            }
                        } else {
                            return;
                        }
                    }
                    Sensor sensor = mr2Var2.c;
                    if (sensor != null) {
                        mr2Var2.b.registerListener(mr2Var2, sensor, 1);
                    } else {
                        Sensor sensor2 = mr2Var2.d;
                        if (sensor2 != null && mr2Var2.e != null) {
                            mr2Var2.b.registerListener(mr2Var2, sensor2, 1);
                            mr2Var2.b.registerListener(mr2Var2, mr2Var2.e, 1);
                        } else {
                            return;
                        }
                    }
                    mr2Var2.f = true;
                    mr2Var2.L = 0L;
                } catch (Exception e2) {
                    tg4.g(e2, true);
                }
            }
        }
    }

    public final void T0() {
        if (this.B0 && !this.n0) {
            if (this.J0 == null) {
                dq5 onCreateLocationRequest = ((bl2) org.telegram.messenger.a.i()).onCreateLocationRequest();
                this.I0 = onCreateLocationRequest;
                ((f85) onCreateLocationRequest).c();
                ((f85) this.I0).b();
                ((f85) this.I0).a();
                this.J0 = new zi6(this, (byte) 2);
            }
            try {
                ((bl2) org.telegram.messenger.a.i()).requestLocationUpdates(this.I0, this.J0);
            } catch (Exception e) {
                tg4.g(e, true);
            }
        }
    }

    public final void U0() {
        mr2 mr2Var = this.F0;
        if (mr2Var != null && mr2Var.f) {
            mr2Var.f = false;
            mr2Var.x = false;
            try {
                mr2Var.b.unregisterListener(mr2Var);
            } catch (Exception e) {
                tg4.g(e, true);
            }
        }
    }

    public final void V0(boolean z) {
        int i;
        int i2;
        FrameLayout.LayoutParams layoutParams;
        int i3;
        kg9 N = this.U.N(0);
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
            kq5 kq5Var = this.K;
            int i4 = 4;
            if (i2 <= 0) {
                if (((u6a) ((un2) kq5Var).b).getVisibility() == 0) {
                    ((u6a) ((un2) this.K).b).setVisibility(4);
                    this.S.setVisibility(4);
                }
            } else if (((u6a) ((un2) kq5Var).b).getVisibility() == 4) {
                ((u6a) ((un2) this.K).b).setVisibility(0);
                this.S.setVisibility(0);
            }
            this.S.setTranslationY(Math.min(0, i));
            int i5 = -i;
            ((u6a) ((un2) this.K).b).setTranslationY(Math.max(0, i5 / 2));
            FrameLayout frameLayout = this.a0;
            float f = 48.0f;
            if (frameLayout != null) {
                frameLayout.setTranslationY(-Math.min(0, i));
                float l = Utilities.l((ss6.A(53.0f, i2 - this.k0, nm.M(46.0f) + di0.h(this.mSystemInsets.b)) - nm.M(7.0f)) / nm.M(48.0f));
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
            if (!z && (layoutParams = (FrameLayout.LayoutParams) ((u6a) ((un2) this.K).b).getLayoutParams()) != null && layoutParams.height != x0()) {
                layoutParams.height = x0();
                j85 j85Var = this.I;
                if (j85Var != null) {
                    j85Var.n(nm.M(70.0f), 0, nm.M(70.0f), w0());
                }
                ((u6a) ((un2) this.K).b).setLayoutParams(layoutParams);
            }
        }
    }

    public final void W0() {
        if (this.x0) {
            boolean z = this.z0;
            kf9 kf9Var = this.V;
            if (z) {
                kf9Var.setEmptyView(null);
                this.e.setVisibility(8);
                this.V.setVisibility(8);
                return;
            }
            kf9Var.setEmptyView(this.e);
            return;
        }
        this.e.setVisibility(8);
    }

    public final void X0() {
        kq5 kq5Var;
        boolean z;
        a6 a6Var;
        er6 er6Var = this.h0;
        if (er6Var != null && (kq5Var = this.K) != null) {
            u6a u6aVar = (u6a) ((un2) kq5Var).b;
            if (this.g0 == null && this.B0 && !isFinishing() && (a6Var = this.S) != null && a6Var.getVisibility() == 0 && u6aVar.getParent() != null && u6aVar.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (er6Var.g != z) {
                er6Var.g = z;
                if (z) {
                    er6Var.c();
                } else {
                    er6Var.f();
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
            mr2 mr2Var = this.F0;
            if (mr2Var != null && mr2Var.K) {
                z2 = true;
            } else {
                z2 = false;
            }
            try {
                i85 i85Var = this.G0;
                int i2 = 2131231659;
                if (i85Var == null) {
                    bf3 bf3Var = (bf3) ((q7i) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                    ((yr6) bf3Var.b).a = new LatLng(this.C0.getLatitude(), this.C0.getLongitude());
                    yr6 yr6Var = (yr6) bf3Var.b;
                    yr6Var.r = true;
                    yr6Var.e = 0.5f;
                    yr6Var.f = 0.5f;
                    if (z2) {
                        i = 2131231660;
                    } else {
                        i = 2131231659;
                    }
                    yr6Var.d = zrg.b(i);
                    this.G0 = this.I.a(bf3Var);
                    this.H0 = z2;
                } else if (z) {
                    double latitude = location.getLatitude();
                    double longitude = this.C0.getLongitude();
                    xr6 xr6Var = i85Var.a;
                    LatLng latLng = new LatLng(latitude, longitude);
                    xr6Var.getClass();
                    try {
                        rji rjiVar = (rji) xr6Var.a;
                        Parcel R = rjiVar.R();
                        yig.b(R, latLng);
                        rjiVar.V(R, 3);
                    } catch (RemoteException e) {
                        throw new RuntimeException(e);
                    }
                }
                i85 i85Var2 = this.G0;
                if (i85Var2 != null) {
                    if (z2 != this.H0) {
                        if (z2) {
                            i2 = 2131231660;
                        }
                        i85Var2.a.a(zrg.b(i2));
                        this.H0 = z2;
                    }
                    i85 i85Var3 = this.G0;
                    if (z2) {
                        f = this.F0.J;
                    } else {
                        f = 0.0f;
                    }
                    i85Var3.c(f);
                }
            } catch (Exception e2) {
                tg4.g(e2, true);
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
            TLRPC.Message message = ((lj6) arrayList.get(i4)).b;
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
        hashSet.add(Integer.valueOf(aje.u6));
        hashSet.add(Integer.valueOf(aje.A6));
        hashSet.add(Integer.valueOf(aje.h5));
        hashSet.add(Integer.valueOf(aje.U6));
        hashSet.add(Integer.valueOf(aje.V6));
        hashSet.add(Integer.valueOf(aje.Bi));
        hashSet.add(Integer.valueOf(aje.Xi));
        hashSet.add(Integer.valueOf(aje.aj));
        hashSet.add(Integer.valueOf(aje.O7));
        hashSet.add(Integer.valueOf(aje.N7));
        hashSet.add(Integer.valueOf(aje.M7));
        hashSet.add(Integer.valueOf(aje.L7));
        hashSet.add(Integer.valueOf(aje.K7));
        hashSet.add(Integer.valueOf(aje.J7));
        hashSet.add(Integer.valueOf(aje.I7));
        hashSet.add(Integer.valueOf(aje.D7));
        hashSet.add(Integer.valueOf(aje.X6));
        hashSet.add(Integer.valueOf(aje.c6));
        hashSet.add(Integer.valueOf(aje.qj));
        hashSet.add(Integer.valueOf(aje.oj));
        hashSet.add(Integer.valueOf(aje.pj));
    }

    @Override
    public final android.view.View createView(android.content.Context r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qj6.createView(android.content.Context):android.view.View");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        hj6 hj6Var;
        long E0;
        hj6 hj6Var2;
        if (i == yv7.s) {
            removeSelfFromStack(true);
            return;
        }
        if (i == yv7.E4) {
            this.n0 = false;
            hj6 hj6Var3 = this.T;
            if (hj6Var3 != null) {
                hj6Var3.O(false, false);
            }
            T0();
        } else if (i == yv7.F4) {
            this.n0 = true;
            hj6 hj6Var4 = this.T;
            if (hj6Var4 != null) {
                hj6Var4.O(true, false);
            }
        } else if (i == yv7.M4) {
            hj6 hj6Var5 = this.T;
            if (hj6Var5 != null) {
                hj6Var5.f();
            }
            Z0();
        } else if (i == 1) {
            if (!((Boolean) objArr[2]).booleanValue() && ((Long) objArr[0]).longValue() == this.p0 && this.M0 != null) {
                ArrayList arrayList = (ArrayList) objArr[1];
                boolean z = false;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    xa7 xa7Var = (xa7) arrayList.get(i3);
                    boolean P3 = xa7Var.P3();
                    TLRPC.Message message = xa7Var.k;
                    if (P3) {
                        k0(message);
                        z = true;
                    } else if ((message.action instanceof lcc) && fj3.D(xa7.E0(message))) {
                        this.c.setImageResource(2131232225);
                        dy3 dy3Var = this.O;
                        if (dy3Var != null) {
                            dy3Var.B();
                            this.O = null;
                        }
                    }
                }
                if (z && (hj6Var2 = this.T) != null) {
                    hj6Var2.N(this.r0);
                }
            }
        } else if (i == yv7.o0) {
            long longValue = ((Long) objArr[0]).longValue();
            if (longValue == this.p0 && this.M0 != null) {
                ArrayList arrayList2 = (ArrayList) objArr[1];
                boolean z2 = false;
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    xa7 xa7Var2 = (xa7) arrayList2.get(i4);
                    if (xa7Var2.P3()) {
                        TLRPC.Message message2 = xa7Var2.k;
                        cic cicVar = message2.from_id;
                        if (cicVar != null) {
                            E0 = xa7.G1(cicVar);
                        } else {
                            E0 = xa7.E0(message2);
                        }
                        lj6 lj6Var = (lj6) this.s0.f(E0);
                        if (lj6Var != null) {
                            dk6 h = getLocationController().h(longValue);
                            if (h == null || h.b != xa7Var2.j1()) {
                                TLRPC.Message message3 = xa7Var2.k;
                                lj6Var.b = message3;
                                t0c t0cVar = message3.media.geo;
                                nq5 nq5Var = new nq5(t0cVar.lat, t0cVar._long);
                                lj6Var.e.b(nq5Var);
                                if (this.t0 == lj6Var.a) {
                                    this.I.b(((q7i) org.telegram.messenger.a.j()).newCameraUpdateLatLng(lj6Var.e.a()));
                                }
                                i85 i85Var = lj6Var.f;
                                if (i85Var != null) {
                                    i85Var.a();
                                    lj6Var.f.b(nq5Var);
                                    int i5 = xa7Var2.k.media.heading;
                                    if (i5 != 0) {
                                        lj6Var.f.c(i5);
                                        if (!lj6Var.g) {
                                            lj6Var.f.a.a(zrg.b(2131231660));
                                            lj6Var.g = true;
                                        }
                                    } else if (lj6Var.g) {
                                        lj6Var.f.c(0.0f);
                                        lj6Var.f.a.a(zrg.b(2131231659));
                                        lj6Var.g = false;
                                    }
                                }
                            }
                            z2 = true;
                        }
                    }
                }
                if (z2 && (hj6Var = this.T) != null) {
                    hj6Var.f();
                    q59 q59Var = this.R;
                    if (q59Var != null) {
                        q59Var.c(true);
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
            arrayList.add(new eke(undoViewArr[i], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.oj));
            i++;
        }
        arrayList.add(new eke(this.U, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.b5));
        tta ttaVar = this.r;
        if (ttaVar != null) {
            editTextBoldCursor = ttaVar.getSearchField();
        } else {
            editTextBoldCursor = null;
        }
        arrayList.add(new eke(editTextBoldCursor, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.d5));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.bj));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.cj));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.hj));
        arrayList.add(new eke(this.U, 393216, new Class[]{eda.class}, new String[]{"imageView"}, (Drawable[]) null, (dke) null, aje.Wi));
        arrayList.add(new eke(this.U, 393216, new Class[]{eda.class}, new String[]{"imageView"}, (Drawable[]) null, (dke) null, aje.Zi));
        arrayList.add(new eke(this.U, 393248, new Class[]{eda.class}, new String[]{"imageView"}, (Drawable[]) null, (dke) null, aje.Vi));
        arrayList.add(new eke(this.U, 393248, new Class[]{eda.class}, new String[]{"imageView"}, (Drawable[]) null, (dke) null, aje.Yi));
        arrayList.add(new eke(this.U, 196608, new Class[]{fk6.class}, new String[]{"frameLayout"}, (Drawable[]) null, (dke) null, aje.zi));
        return arrayList;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (ro2.h(getThemedColor(aje.X5)) > 0.699999988079071d) {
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

    public final lj6 k0(TLRPC.Message message) {
        lj6 lj6Var;
        t0c t0cVar = message.media.geo;
        double d = t0cVar.lat;
        double d2 = t0cVar._long;
        long G1 = xa7.G1(message.from_id);
        xo6 xo6Var = this.s0;
        lj6 lj6Var2 = (lj6) xo6Var.f(G1);
        if (lj6Var2 == null) {
            ?? obj = new Object();
            obj.b = message;
            if (message.from_id instanceof tic) {
                obj.c = getMessagesController().b2(Long.valueOf(obj.b.from_id.user_id));
                obj.a = obj.b.from_id.user_id;
            } else {
                long E0 = xa7.E0(message);
                if (fj3.D(E0)) {
                    obj.c = getMessagesController().b2(Long.valueOf(E0));
                } else {
                    obj.d = getMessagesController().O0(Long.valueOf(-E0));
                }
                obj.a = E0;
            }
            P0(obj);
            try {
                bf3 bf3Var = (bf3) ((q7i) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                yr6 yr6Var = (yr6) bf3Var.b;
                ((yr6) bf3Var.b).a = new LatLng(d, d2);
                Bitmap q0 = q0(obj);
                lj6Var = obj;
                if (q0 != null) {
                    yr6Var.d = zrg.a(q0);
                    yr6Var.e = 0.5f;
                    yr6Var.f = 0.8010882f;
                    obj.e = this.I.a(bf3Var);
                    if (!n6f.D(obj.c)) {
                        bf3 bf3Var2 = (bf3) ((q7i) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                        ((yr6) bf3Var2.b).a = new LatLng(d, d2);
                        yr6 yr6Var2 = (yr6) bf3Var2.b;
                        yr6Var2.r = true;
                        yr6Var2.e = 0.5f;
                        yr6Var2.f = 0.5f;
                        i85 a = this.I.a(bf3Var2);
                        obj.f = a;
                        int i = message.media.heading;
                        if (i != 0) {
                            a.c(i);
                            obj.f.a.a(zrg.b(2131231660));
                            obj.g = true;
                        } else {
                            a.c(0.0f);
                            obj.f.a.a(zrg.b(2131231659));
                            obj.g = false;
                        }
                    }
                    this.r0.add(obj);
                    xo6Var.k(obj.a, obj);
                    dk6 h = getLocationController().h(this.p0);
                    int i2 = (obj.a > getUserConfig().e() ? 1 : (obj.a == getUserConfig().e() ? 0 : -1));
                    lj6Var = obj;
                    lj6Var = obj;
                    if (i2 == 0 && h != null) {
                        int i3 = obj.b.id;
                        lj6Var = obj;
                        if (i3 == h.b) {
                            Location location = this.C0;
                            lj6Var = obj;
                            if (location != null) {
                                double latitude = location.getLatitude();
                                double longitude = this.C0.getLongitude();
                                xr6 xr6Var = obj.e.a;
                                LatLng latLng = new LatLng(latitude, longitude);
                                xr6Var.getClass();
                                try {
                                    rji rjiVar = (rji) xr6Var.a;
                                    Parcel R = rjiVar.R();
                                    yig.b(R, latLng);
                                    rjiVar.V(R, 3);
                                    lj6Var = obj;
                                } catch (RemoteException e) {
                                    throw new RuntimeException(e);
                                }
                            }
                        }
                    }
                }
            } catch (Exception e2) {
                tg4.g(e2, true);
                lj6Var = obj;
            }
        } else {
            lj6Var2.b = message;
            xr6 xr6Var2 = lj6Var2.e.a;
            LatLng latLng2 = new LatLng(d, d2);
            xr6Var2.getClass();
            try {
                rji rjiVar2 = (rji) xr6Var2.a;
                Parcel R2 = rjiVar2.R();
                yig.b(R2, latLng2);
                rjiVar2.V(R2, 3);
                int i4 = (this.t0 > lj6Var2.a ? 1 : (this.t0 == lj6Var2.a ? 0 : -1));
                lj6Var = lj6Var2;
                if (i4 == 0) {
                    this.I.b(((q7i) org.telegram.messenger.a.j()).newCameraUpdateLatLng(lj6Var2.e.a()));
                    lj6Var = lj6Var2;
                }
            } catch (RemoteException e3) {
                i1g.i(e3);
                return null;
            }
        }
        q59 q59Var = this.R;
        if (q59Var != null) {
            q59Var.c(true);
        }
        Z0();
        return lj6Var;
    }

    public final void l0() {
        if (this.fragmentView != null && this.U != null) {
            dx5 dx5Var = this.mSystemInsets;
            int i = dx5Var.b;
            int i2 = dx5Var.d;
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
            kf9 kf9Var = this.V;
            if (kf9Var != null) {
                kf9Var.setClipToPadding(false);
                di0.i(this.V, i, i2, a.getCurrentActionBarHeight(), 0);
            }
            if (this.fragmentView.getMeasuredHeight() > 0) {
                v0(false);
            }
        }
    }

    public final void m0(Canvas canvas, RectF rectF) {
        Canvas canvas2;
        u6a u6aVar;
        int i = aje.b5;
        int themedColor = getThemedColor(i);
        Paint paint = this.j0;
        paint.setColor(themedColor);
        canvas.drawRect(rectF, paint);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        kf9 kf9Var = this.V;
        if (kf9Var != null && kf9Var.getVisibility() == 0) {
            kf9 kf9Var2 = this.V;
            vm0.a(kf9Var2, canvas, rectF, kf9Var2, viewGroup);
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
            kq5 kq5Var = this.K;
            if (kq5Var != null) {
                u6aVar = (u6a) ((un2) kq5Var).b;
            } else {
                u6aVar = null;
            }
            if (u6aVar != null && u6aVar.getParent() == this.S && u6aVar.getVisibility() == 0 && u6aVar.getAlpha() > 0.0f) {
                TextureView textureView = this.g0;
                RectF rectF2 = this.i0;
                if (textureView != null && textureView.isAttachedToWindow() && wff.c(this.g0, this.S, rectF2)) {
                    if (u6aVar.getAlpha() < 1.0f) {
                        canvas.saveLayerAlpha(rectF2, (int) (u6aVar.getAlpha() * 255.0f));
                    } else {
                        canvas.save();
                    }
                    canvas.translate(rectF2.left, rectF2.top);
                    this.g0.draw(canvas);
                    canvas.restore();
                } else if (this.h0 != null) {
                    rectF2.set(u6aVar.getX(), u6aVar.getY(), u6aVar.getX() + u6aVar.getWidth(), u6aVar.getY() + u6aVar.getHeight());
                    this.h0.a(canvas, rectF2, u6aVar.getAlpha());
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
            if (nm.B(getThemedColor(aje.X5)) < 0.721f) {
                i = 2131624104;
            } else {
                i = 0;
            }
            boolean z = this.l0;
            if (i != 0) {
                if (!z) {
                    this.l0 = true;
                    this.I.i(((q7i) org.telegram.messenger.a.j()).loadRawResourceStyle(org.telegram.messenger.a.b, i));
                    dy3 dy3Var = this.O;
                    if (dy3Var != null) {
                        dy3Var.J(-1);
                        this.O.E(553648127);
                    }
                }
            } else if (z) {
                this.l0 = false;
                this.I.i(null);
                dy3 dy3Var2 = this.O;
                if (dy3Var2 != null) {
                    dy3Var2.J(-16777216);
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
                    int i = aje.F5;
                    alertDialog$Builder.l(2131624140, 72, getThemedColor(i), null);
                    alertDialog$Builder.m(i, getResourceProvider());
                    alertDialog$Builder.a.X = ki6.M0(2131749189, null);
                    alertDialog$Builder.j(ki6.M0(2131751729, null), new zi6(this, (byte) 5));
                    alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                    showDialog(alertDialog$Builder.a);
                    return false;
                }
            } catch (Exception e) {
                tg4.g(e, true);
                return true;
            }
        }
        return true;
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        q59 q59Var = this.R;
        if (q59Var != null) {
            if (z) {
                q59Var.a();
                return false;
            }
        } else {
            kq5 kq5Var = this.K;
            if (kq5Var != null && ((GLSurfaceView) ((un2) kq5Var).f) != null && !this.M) {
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
        getNotificationCenter().b(this, yv7.s);
        yv7.e().b(this, yv7.E4);
        yv7.e().b(this, yv7.F4);
        yv7.e().b(this, yv7.M4);
        xa7 xa7Var = this.M0;
        if (xa7Var != null && xa7Var.P3()) {
            getNotificationCenter().b(this, 1);
            getNotificationCenter().b(this, yv7.o0);
        }
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        er6 er6Var = this.h0;
        if (er6Var != null) {
            er6Var.i = true;
            er6Var.g = false;
            er6Var.f();
            er6Var.d = null;
            er6Var.e = null;
            er6Var.f = null;
        }
        yv7.e().n(this, yv7.E4);
        yv7.e().n(this, yv7.F4);
        yv7.e().n(this, yv7.M4);
        getNotificationCenter().n(this, yv7.s);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, yv7.o0);
        U0();
        if (this.J0 != null) {
            try {
                ((bl2) org.telegram.messenger.a.i()).removeLocationUpdates(this.J0);
            } catch (Exception e) {
                tg4.g(e, true);
            }
        }
        this.F0 = null;
        this.G0 = null;
        try {
            kq5 kq5Var = this.K;
            if (kq5Var != null) {
                ((un2) kq5Var).A();
            }
        } catch (Exception e2) {
            tg4.g(e2, true);
        }
        UndoView undoView = this.x[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        hj6 hj6Var = this.T;
        if (hj6Var != null) {
            hj6Var.F();
        }
        x52 x52Var = this.W;
        if (x52Var != null) {
            x52Var.F();
        }
        aj6 aj6Var = this.T0;
        if (aj6Var != null) {
            nm.r(aj6Var);
            this.T0 = null;
        }
        ArrayList arrayList = this.r0;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            lj6 lj6Var = (lj6) arrayList.get(i);
            ImageReceiver imageReceiver = lj6Var.h;
            if (imageReceiver != null) {
                imageReceiver.J();
                lj6Var.h = null;
            }
        }
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        l0();
    }

    @Override
    public final void onLowMemory() {
        y7g y7gVar;
        super.onLowMemory();
        kq5 kq5Var = this.K;
        if (kq5Var != null && this.A0 && (y7gVar = (y7g) ((ts2) ((u6a) ((un2) kq5Var).b).b).a) != null) {
            try {
                lyh lyhVar = (lyh) y7gVar.c;
                lyhVar.V(lyhVar.R(), 6);
            } catch (RemoteException e) {
                i1g.i(e);
            }
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        kq5 kq5Var = this.K;
        if (kq5Var != null && this.A0) {
            try {
                ((un2) kq5Var).C();
            } catch (Exception e) {
                tg4.g(e, true);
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
                ((bl2) org.telegram.messenger.a.i()).removeLocationUpdates(this.J0);
            } catch (Exception e2) {
                tg4.g(e2, true);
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
        kq5 kq5Var = this.K;
        if (kq5Var != null && this.A0) {
            try {
                ((un2) kq5Var).D();
            } catch (Throwable th) {
                tg4.g(th, true);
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
        aj6 aj6Var = this.T0;
        if (aj6Var != null) {
            nm.r(aj6Var);
            nm.i3(this.T0, 5000L);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            n0();
        } catch (Exception e) {
            tg4.g(e, true);
        }
        try {
            tta ttaVar = this.r;
            if (ttaVar != null && ttaVar.getSearchField() != null) {
                this.r.getSearchField().setCursorColor(getThemedColor(aje.d5));
            }
        } catch (Exception e2) {
            tg4.g(e2, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && !z2) {
            try {
                if (((u6a) ((un2) this.K).b).getParent() instanceof ViewGroup) {
                    ((ViewGroup) ((u6a) ((un2) this.K).b).getParent()).removeView((u6a) ((un2) this.K).b);
                }
            } catch (Exception unused) {
            }
            a6 a6Var = this.S;
            if (a6Var != null) {
                a6Var.addView((u6a) ((un2) this.K).b, 0, nqh.e(-1, x0(), 51));
                V0(false);
                G0();
                L0();
                return;
            }
            View view = this.fragmentView;
            if (view != null) {
                ((FrameLayout) view).addView((u6a) ((un2) this.K).b, 0, nqh.e(-1, -1, 51));
            }
        }
    }

    public final void p0(int i) {
        jyh o1gVar;
        if (this.I == null) {
            return;
        }
        List<rq5> asList = Arrays.asList(new rq5[]{new Object(), new Object()});
        gq5 onCreateCircleOptions = ((q7i) org.telegram.messenger.a.j()).onCreateCircleOptions();
        double latitude = this.C0.getLatitude();
        double longitude = this.C0.getLongitude();
        tj2 tj2Var = (tj2) ((yd3) onCreateCircleOptions).b;
        LatLng latLng = new LatLng(latitude, longitude);
        tj2Var.getClass();
        tj2Var.a = latLng;
        double d = i;
        tj2 tj2Var2 = (tj2) ((yd3) onCreateCircleOptions).b;
        tj2Var2.b = d;
        if (A0()) {
            tj2Var2.d = -1771658281;
            tj2Var2.e = 476488663;
        } else {
            tj2Var2.d = -1774024971;
            tj2Var2.e = 474121973;
        }
        ArrayList arrayList = new ArrayList();
        for (rq5 rq5Var : asList) {
            if (rq5Var instanceof qq5) {
                arrayList.add(new y73(20.0f, (byte) 1));
            } else if (rq5Var instanceof pq5) {
                arrayList.add(new y73(20.0f, (byte) 0));
            }
        }
        tj2Var2.r = arrayList;
        tj2Var2.c = 2.0f;
        j85 j85Var = this.I;
        jf4 jf4Var = j85Var.a;
        jf4Var.getClass();
        try {
            e8h e8hVar = (e8h) jf4Var.b;
            Parcel R = e8hVar.R();
            yig.b(R, tj2Var2);
            Parcel Q = e8hVar.Q(R, 35);
            IBinder readStrongBinder = Q.readStrongBinder();
            int i2 = zth.b;
            if (readStrongBinder == null) {
                o1gVar = 0;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.ICircleDelegate");
                if (queryLocalInterface instanceof jyh) {
                    o1gVar = (jyh) queryLocalInterface;
                } else {
                    o1gVar = new o1g(readStrongBinder, "com.google.android.gms.maps.model.internal.ICircleDelegate", (byte) 6);
                }
            }
            Q.recycle();
            rj2 rj2Var = new rj2(o1gVar);
            dy3 dy3Var = new dy3(j85Var, rj2Var, false, (byte) 10);
            j85Var.c.put(rj2Var, dy3Var);
            this.O = dy3Var;
        } catch (RemoteException e) {
            i1g.i(e);
        }
    }

    public final Bitmap q0(lj6 lj6Var) {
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
                sd0 sd0Var = new sd0((wie) null);
                qzc qzcVar = lj6Var.c;
                if (qzcVar != null) {
                    sd0Var.p(qzcVar);
                } else {
                    tub tubVar = lj6Var.d;
                    if (tubVar != null) {
                        sd0Var.o(tubVar);
                    }
                }
                canvas.translate(nm.M(6.0f), nm.M(6.0f));
                sd0Var.setBounds(0, 0, nm.M(50.0f), nm.M(50.0f));
                sd0Var.draw(canvas);
                canvas.restore();
                ImageReceiver imageReceiver = lj6Var.h;
                if (imageReceiver != null && imageReceiver.B()) {
                    bitmap = lj6Var.h.m();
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
                tg4.g(th, true);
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
        iq5 iq5Var;
        if (this.q0) {
            iq5Var = ((q7i) org.telegram.messenger.a.j()).onCreateLatLngBoundsBuilder();
        } else {
            iq5Var = null;
        }
        int currentTime = getConnectionsManager().getCurrentTime();
        for (int i = 0; i < arrayList.size(); i++) {
            TLRPC.Message message = (TLRPC.Message) arrayList.get(i);
            int i2 = message.date;
            TLRPC.MessageMedia messageMedia = message.media;
            int i3 = messageMedia.period;
            if (i2 + i3 > currentTime || i3 == Integer.MAX_VALUE) {
                if (iq5Var != null) {
                    t0c t0cVar = messageMedia.geo;
                    ((ae3) iq5Var).w(new nq5(t0cVar.lat, t0cVar._long));
                }
                k0(message);
                if (this.c.getVisibility() != 8 && xa7.G1(message.from_id) != getUserConfig().e()) {
                    this.c.setVisibility(0);
                    this.H = true;
                    this.c.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(180L).setListener(new ti4(this, (byte) 24)).start();
                }
            }
        }
        if (iq5Var != null) {
            if (this.q0) {
                this.U.C0(0, nm.M(99.0f), null);
            }
            this.q0 = false;
            this.T.N(this.r0);
            if (this.M0.P3()) {
                try {
                    ae3 ae3Var = (ae3) iq5Var;
                    nq5 a = ae3Var.s().a();
                    nq5 H0 = H0(a, 100.0d, 100.0d);
                    ae3Var.w(H0(a, -100.0d, -100.0d));
                    ae3Var.w(H0);
                    h85 s = ae3Var.s();
                    if (arrayList.size() > 1) {
                        try {
                            fq5 newCameraUpdateLatLngBounds = ((q7i) org.telegram.messenger.a.j()).newCameraUpdateLatLngBounds(s, nm.M(113.0f));
                            this.J = newCameraUpdateLatLngBounds;
                            this.I.h(newCameraUpdateLatLngBounds);
                            this.J = null;
                        } catch (Exception e) {
                            tg4.g(e, true);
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
                lj6 lj6Var = (lj6) arrayList2.get(i3);
                i85 i85Var = lj6Var.e;
                if (i85Var != null && (message = lj6Var.b) != null && (messageMedia = message.media) != null && ((i2 = messageMedia.period) == Integer.MAX_VALUE || message.date + i2 > i)) {
                    arrayList.add(i85Var.a());
                }
            }
            if (this.s0.f(getUserConfig().e()) != null) {
                z = true;
            } else {
                z = false;
            }
            Location location = this.C0;
            if (location != null && !z) {
                arrayList.add(new nq5(location.getLatitude(), this.C0.getLongitude()));
            }
            if (arrayList.size() >= 2) {
                try {
                    iq5 onCreateLatLngBoundsBuilder = ((q7i) org.telegram.messenger.a.j()).onCreateLatLngBoundsBuilder();
                    int size2 = arrayList.size();
                    double d = -1.7976931348623157E308d;
                    int i4 = 0;
                    double d2 = Double.MAX_VALUE;
                    double d3 = Double.MAX_VALUE;
                    double d4 = -1.7976931348623157E308d;
                    while (i4 < size2) {
                        nq5 nq5Var = (nq5) arrayList.get(i4);
                        z2 = z4;
                        try {
                            ((ae3) onCreateLatLngBoundsBuilder).w(nq5Var);
                            int i5 = size2;
                            z3 = true;
                            try {
                                double d5 = nq5Var.a;
                                if (d5 < d2) {
                                    d2 = d5;
                                }
                                if (d5 > d) {
                                    d = d5;
                                }
                                double d6 = nq5Var.b;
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
                                tg4.g(e, z3);
                                return z2;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            z3 = true;
                            tg4.g(e, z3);
                            return z2;
                        }
                    }
                    z2 = z4;
                    z3 = true;
                    double d7 = (d2 + d) / 2.0d;
                    double d8 = (d3 + d4) / 2.0d;
                    double radians = Math.toRadians(d4 - d3) * 6366198.0d * Math.cos(Math.toRadians(d7));
                    if (Math.toRadians(d - d2) * 6366198.0d < 30.0d || radians < 30.0d) {
                        ae3 ae3Var = (ae3) onCreateLatLngBoundsBuilder;
                        ae3Var.w(new nq5(1.3499999414033853E-4d + d7, d8 + Math.toDegrees(15.0d / (Math.cos(Math.toRadians(d7)) * 6366198.0d))));
                        ae3Var.w(new nq5(d7 - 1.3499999414033853E-4d, d8 + Math.toDegrees((-15.0d) / (Math.cos(Math.toRadians(d7)) * 6366198.0d))));
                    }
                    this.I.c(((q7i) org.telegram.messenger.a.j()).newCameraUpdateLatLngBounds(((ae3) onCreateLatLngBoundsBuilder).s(), nm.M(60.0f)));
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
                    this.R0 = ss6.A(66.0f, measuredHeight, i2);
                } else if (b == 2) {
                    this.R0 = ss6.A(73.0f, measuredHeight, i2);
                } else {
                    this.R0 = ss6.A(66.0f, measuredHeight, i2);
                }
                jj6 jj6Var = this.U0;
                if (jj6Var != null && jj6Var.Y(8) > 0) {
                    this.R0 -= nm.M(200.0f);
                }
                this.f0 = nm.M(100.0f) + (measuredHeight - this.R0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.S.getLayoutParams();
                layoutParams.height = nm.M(29.0f) + this.R0;
                this.S.setLayoutParams(layoutParams);
                this.T.P(this.R0);
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ((u6a) ((un2) this.K).b).getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = x0();
                    j85 j85Var = this.I;
                    if (j85Var != null) {
                        j85Var.n(nm.M(70.0f), 0, nm.M(70.0f), w0());
                    }
                    ((u6a) ((un2) this.K).b).setLayoutParams(layoutParams2);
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
        ArrayList arrayList = (ArrayList) getLocationController().c.f(xa7.E0(this.M0.k));
        if (arrayList != null && arrayList.isEmpty()) {
            s0(arrayList);
        } else {
            arrayList = null;
        }
        if (fj3.y(this.p0)) {
            tub O0 = getMessagesController().O0(Long.valueOf(-this.p0));
            if (pe2.T(O0) && !O0.megagroup) {
                return false;
            }
        }
        ?? tLMethod = new TLMethod();
        long E0 = xa7.E0(this.M0.k);
        tLMethod.peer = getMessagesController().n1(E0);
        tLMethod.limit = 100;
        getConnectionsManager().sendRequest(tLMethod, new vw2(this, E0, (byte) 2));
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
