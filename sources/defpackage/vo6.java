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
public class vo6 extends e implements r18 {
    public boolean A0;
    public boolean B0;
    public Location C0;
    public Location D0;
    public int E0;
    public gt2 F0;
    public ib5 G0;
    public boolean H;
    public boolean H0;
    public jb5 I;
    public uu5 I0;
    public wu5 J;
    public do6 J0;
    public bv5 K;
    public TLRPC.TL_channelLocation K0;
    public wu5 L;
    public TLRPC.TL_channelLocation L0;
    public boolean M;
    public ug7 M0;
    public float N;
    public boolean N0;
    public bb4 O;
    public boolean O0;
    public double P;
    public ro6 P0;
    public boolean Q;
    public final byte Q0;
    public bd9 R;
    public int R0;
    public b6 S;
    public po6 S0;
    public lo6 T;
    public eo6 T0;
    public ev U;
    public oo6 U0;
    public bn9 V;
    public og5 V0;
    public h72 W;
    public TL_stories.MediaArea W0;
    public View X;
    public boolean X0;
    public ug6 Y;
    public boolean Y0;
    public g3b Z;
    public Boolean Z0;
    public ImageView a;
    public FrameLayout a0;
    public TextView b;
    public FrameLayout b0;
    public ImageView c;
    public hn0 c0;
    public g3b d;
    public final RectF d0;
    public LinearLayout e;
    public int e0;
    public ImageView f;
    public int f0;
    public TextureView g0;
    public TextView h;
    public rw6 h0;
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
    public g3b r;
    public final ArrayList r0;
    public pr5 s;
    public final cu6 s0;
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

    public vo6(int i) {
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
        this.s0 = new cu6();
        this.t0 = -1L;
        this.w0 = true;
        this.R0 = (cm.q.x - a.getCurrentActionBarHeight()) - cm.M(66.0f);
        this.Y0 = true;
        this.Q0 = i;
        cm.b0();
    }

    public static ev5 H0(ev5 ev5Var, double d, double d2) {
        double d3 = ev5Var.a;
        return new ev5(d3 + Math.toDegrees(d / 6366198.0d), ev5Var.b + Math.toDegrees(d2 / (Math.cos(Math.toRadians(d3)) * 6366198.0d)));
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

    public final boolean A0() {
        if ((getResourceProvider() == null && j6c.I.o()) || cm.B(getThemedColor(j6c.X5)) < 0.721f) {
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
            this.simpleActionBar.w(true);
            boolean equals = "pin".equals(H.icon);
            jb5 jb5Var = this.I;
            if (equals) {
                e = jb5Var.e();
                f = 4.0f;
            } else {
                e = jb5Var.e();
                f = 9.0f;
            }
            float f2 = e - f;
            jb5 jb5Var2 = this.I;
            IMapsProvider j = org.telegram.messenger.a.j();
            TLRPC.GeoPoint geoPoint = H.geo;
            jb5Var2.b(((ewe) j).newCameraUpdateLatLngZoom(new ev5(geoPoint.lat, geoPoint._long), f2));
            Location location = this.D0;
            if (location != null) {
                location.setLatitude(H.geo.lat);
                this.D0.setLongitude(H.geo._long);
            }
            this.T.L(this.D0);
        }
    }

    public final void C0() {
        eo6 eo6Var;
        getLocationController().j(this.p0);
        if (!this.isPaused && (eo6Var = this.T0) != null) {
            cm.g3(eo6Var, 5000L);
        }
    }

    public final void D0() {
        this.glassEngine.g();
    }

    public final void E0(int i, TLRPC.User user, boolean z) {
        int i2;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        if (z) {
            ip6 h = getLocationController().h(this.p0);
            if (h != null) {
                TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
                tL_messages_editMessage.peer = getMessagesController().j1(h.a);
                tL_messages_editMessage.id = h.b;
                tL_messages_editMessage.flags |= 16384;
                TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
                tL_messages_editMessage.media = tL_inputMediaGeoLive;
                tL_inputMediaGeoLive.stopped = false;
                tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPoint();
                Location location = jp6.f(this.currentAccount).s;
                tL_messages_editMessage.media.geo_point.lat = cm.c0(location.getLatitude());
                tL_messages_editMessage.media.geo_point._long = cm.c0(location.getLongitude());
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
                inputMedia.heading = jp6.e(location);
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
                ug7 ug7Var = h.h;
                if (ug7Var != null && (message = ug7Var.k) != null && (messageMedia = message.media) != null) {
                    messageMedia.period = i2;
                    getMessagesStorage().v1(h.h.k, null, null, true);
                }
                getConnectionsManager().sendRequest(tL_messages_editMessage, null);
                v18.e().k(v18.I4, new Object[0]);
                return;
            }
            return;
        }
        Q0(i, 0, user);
    }

    public final void F0() {
        this.glassEngine.g();
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
    }

    public final void G0() {
        SharedPreferences e1;
        int i;
        ImageView imageView = this.c;
        if (imageView != null && imageView.getVisibility() == 0 && !this.H && (i = (e1 = ep7.e1()).getInt("proximityhint", 0)) < 3) {
            e1.edit().putInt("proximityhint", i + 1).commit();
            if (gl3.D(this.p0)) {
                this.s.v(on6.a0("ProximityTooltioUser", null, 2131746218, muc.k(getMessagesController().X1(Long.valueOf(this.p0)), true)));
            } else {
                this.s.v(on6.M0(2131746219, null));
            }
            this.s.x();
        }
    }

    public final boolean I0() {
        GLSurfaceView gLSurfaceView;
        bv5 bv5Var = this.K;
        if (bv5Var != null && (gLSurfaceView = (GLSurfaceView) ((pp2) bv5Var).f) != null && !this.M) {
            gLSurfaceView.queueEvent(new xb6(this, gLSurfaceView, (byte) 21));
            return true;
        }
        return false;
    }

    public final void J0(qo6 qo6Var) {
        double d;
        double d2;
        TLRPC.Message message;
        if (qo6Var != null && (message = qo6Var.b) != null) {
            TLRPC.GeoPoint geoPoint = message.media.geo;
            d = geoPoint.lat;
            d2 = geoPoint._long;
        } else {
            ug7 ug7Var = this.M0;
            if (ug7Var != null) {
                TLRPC.GeoPoint geoPoint2 = ug7Var.k.media.geo;
                d = geoPoint2.lat;
                d2 = geoPoint2._long;
            } else {
                TLRPC.GeoPoint geoPoint3 = this.K0.geo_point;
                d = geoPoint3.lat;
                d2 = geoPoint3._long;
            }
        }
        boolean z = g31.a;
        org.telegram.messenger.a.q();
        if (this.C0 != null) {
            try {
                getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(Locale.US, "http://maps.google.com/maps?saddr=%f,%f&daddr=%f,%f", Double.valueOf(this.C0.getLatitude()), Double.valueOf(this.C0.getLongitude()), Double.valueOf(d), Double.valueOf(d2)))));
                return;
            } catch (Exception e) {
                pj4.g(e, true);
                return;
            }
        }
        try {
            getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(Locale.US, "http://maps.google.com/maps?saddr=&daddr=%f,%f", Double.valueOf(d), Double.valueOf(d2)))));
        } catch (Exception e2) {
            pj4.g(e2, true);
        }
    }

    public final void K0(final boolean z) {
        final TLRPC.User user;
        if (this.P0 != null && !q0() && getParentActivity() != null && this.C0 != null && n0()) {
            if (gl3.D(this.p0)) {
                user = getMessagesController().X1(Long.valueOf(this.p0));
            } else {
                user = null;
            }
            showDialog(ek.B(getParentActivity(), z, user, new lr7() {
                @Override
                public final void a(int i) {
                    boolean z2 = z;
                    vo6.this.E0(i, user, z2);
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
                gfa gfaVar = (gfa) ((pp2) this.K).b;
                TextureView textureView2 = (TextureView) s0(gfaVar, TextureView.class);
                this.g0 = textureView2;
                rw6 rw6Var = this.h0;
                if (textureView2 == null) {
                    surfaceView2 = (SurfaceView) s0(gfaVar, SurfaceView.class);
                } else {
                    surfaceView2 = null;
                }
                if (rw6Var.d != surfaceView2) {
                    rw6Var.d = surfaceView2;
                    rw6Var.c();
                }
                TextureView textureView3 = this.g0;
                if (textureView3 != null) {
                    TextureView.SurfaceTextureListener surfaceTextureListener = textureView3.getSurfaceTextureListener();
                    if (!(surfaceTextureListener instanceof so6)) {
                        this.g0.setSurfaceTextureListener(new so6(this, surfaceTextureListener));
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
            if (!(surfaceTextureListener2 instanceof so6)) {
                this.g0.setSurfaceTextureListener(new so6(this, surfaceTextureListener2));
            }
        }
    }

    public final void M0(Location location) {
        if (location == null) {
            return;
        }
        this.C0 = new Location(location);
        qo6 qo6Var = (qo6) this.s0.f(getUserConfig().e());
        ip6 h = getLocationController().h(this.p0);
        if (qo6Var != null && h != null && qo6Var.b.id == h.b) {
            ev5 ev5Var = new ev5(location.getLatitude(), location.getLongitude());
            qo6Var.e.b(ev5Var);
            ib5 ib5Var = qo6Var.f;
            if (ib5Var != null) {
                ib5Var.b(ev5Var);
            }
            if (this.t0 == qo6Var.a) {
                this.I.b(((ewe) org.telegram.messenger.a.j()).newCameraUpdateLatLng(qo6Var.e.a()));
            }
        }
        if (this.M0 == null && this.K0 == null && this.I != null) {
            ev5 ev5Var2 = new ev5(location.getLatitude(), location.getLongitude());
            lo6 lo6Var = this.T;
            if (lo6Var != null) {
                lo6Var.M(this.C0);
            }
            if (!this.N0) {
                this.D0 = new Location(location);
                if (this.O0) {
                    this.I.b(((ewe) org.telegram.messenger.a.j()).newCameraUpdateLatLng(ev5Var2));
                } else {
                    this.O0 = true;
                    this.I.h(((ewe) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(ev5Var2, this.I.e() - 4.0f));
                }
            }
        } else {
            this.T.M(this.C0);
        }
        bd9 bd9Var = this.R;
        if (bd9Var != null) {
            bd9Var.c(true);
        }
        bb4 bb4Var = this.O;
        if (bb4Var != null) {
            double latitude = this.C0.getLatitude();
            double longitude = this.C0.getLongitude();
            kl2 kl2Var = (kl2) bb4Var.b;
            LatLng latLng = new LatLng(latitude, longitude);
            kl2Var.getClass();
            try {
                pcf pcfVar = (pcf) kl2Var.a;
                Parcel R = pcfVar.R();
                u6e.b(R, latLng);
                pcfVar.V(R, 3);
            } catch (RemoteException e) {
                hpd.i(e);
                return;
            }
        }
        gt2 gt2Var = this.F0;
        if (gt2Var != null) {
            gt2Var.a(this.C0);
        }
        Y0(true);
        Z0();
    }

    public final void N0(View view) {
        hn0 c = getBaseSimpleGlass().c.c(view, null, false);
        c.q(pfe.l(getResourceProvider()));
        c.s(cm.M(23.0f));
        c.r(cm.M(6.0f));
        view.setBackground(c);
        nkf.a(view);
    }

    public final void O0(ug7 ug7Var) {
        this.M0 = ug7Var;
        this.p0 = ug7.B0(ug7Var.k);
    }

    public final void P0(qo6 qo6Var) {
        if (qo6Var.h == null) {
            TLRPC.User user = qo6Var.c;
            TLRPC.Chat chat = qo6Var.d;
            if (user == null && chat == 0) {
                return;
            }
            ld0 ld0Var = new ld0((f6c) null);
            if (user != null) {
                ld0Var.q(user);
            } else {
                ld0Var.p(chat);
            }
            ImageReceiver imageReceiver = new ImageReceiver(null);
            imageReceiver.d = this.currentAccount;
            imageReceiver.k1 = new p34(this, qo6Var, (byte) 22);
            imageReceiver.H();
            if (user == null) {
                user = chat;
            }
            imageReceiver.T(user, ld0Var, null);
            qo6Var.h = imageReceiver;
        }
    }

    public final void Q0(int i, int i2, TLRPC.User user) {
        TLRPC.TL_messageMediaGeoLive tL_messageMediaGeoLive = new TLRPC.TL_messageMediaGeoLive();
        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
        tL_messageMediaGeoLive.geo = tL_geoPoint;
        tL_geoPoint.lat = cm.c0(this.C0.getLatitude());
        tL_messageMediaGeoLive.geo._long = cm.c0(this.C0.getLongitude());
        tL_messageMediaGeoLive.heading = jp6.e(this.C0);
        int i3 = tL_messageMediaGeoLive.flags;
        tL_messageMediaGeoLive.period = i;
        tL_messageMediaGeoLive.proximity_notification_radius = i2;
        tL_messageMediaGeoLive.flags = i3 | 9;
        this.P0.b(tL_messageMediaGeoLive, this.Q0, true, 0, 0L);
        if (i2 > 0) {
            this.R.P = true;
            this.c.setImageResource(2131232225);
            bd9 bd9Var = this.R;
            if (bd9Var != null) {
                bd9Var.a();
            }
            y0().k(0L, 24, Integer.valueOf(i2), user, null, null);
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
        scaleX.scaleY(f4).setInterpolator(i83.h).setDuration(420L).withEndAction(new ytc((byte) 24, this, z)).start();
    }

    public final void S0() {
        if (this.I != null && this.B0) {
            gt2 gt2Var = this.F0;
            if (gt2Var == null) {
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
                        gt2Var = new gt2(new do6(this, (byte) 3));
                        this.F0 = gt2Var;
                    } else {
                        return;
                    }
                } catch (Exception e) {
                    pj4.g(e, true);
                    return;
                }
            }
            gt2Var.a(this.C0);
            gt2 gt2Var2 = this.F0;
            if (!gt2Var2.f) {
                try {
                    if (gt2Var2.b == null) {
                        SensorManager sensorManager2 = (SensorManager) org.telegram.messenger.a.b.getSystemService("sensor");
                        gt2Var2.b = sensorManager2;
                        if (sensorManager2 != null) {
                            Sensor defaultSensor = sensorManager2.getDefaultSensor(11);
                            gt2Var2.c = defaultSensor;
                            if (defaultSensor == null) {
                                gt2Var2.d = gt2Var2.b.getDefaultSensor(1);
                                gt2Var2.e = gt2Var2.b.getDefaultSensor(2);
                            }
                        } else {
                            return;
                        }
                    }
                    Sensor sensor = gt2Var2.c;
                    if (sensor != null) {
                        gt2Var2.b.registerListener(gt2Var2, sensor, 1);
                    } else {
                        Sensor sensor2 = gt2Var2.d;
                        if (sensor2 != null && gt2Var2.e != null) {
                            gt2Var2.b.registerListener(gt2Var2, sensor2, 1);
                            gt2Var2.b.registerListener(gt2Var2, gt2Var2.e, 1);
                        } else {
                            return;
                        }
                    }
                    gt2Var2.f = true;
                    gt2Var2.L = 0L;
                } catch (Exception e2) {
                    pj4.g(e2, true);
                }
            }
        }
    }

    public final void T0() {
        if (this.B0 && !this.n0) {
            if (this.J0 == null) {
                uu5 onCreateLocationRequest = ((re3) org.telegram.messenger.a.i()).onCreateLocationRequest();
                this.I0 = onCreateLocationRequest;
                ((fb5) onCreateLocationRequest).c();
                ((fb5) this.I0).b();
                ((fb5) this.I0).a();
                this.J0 = new do6(this, (byte) 2);
            }
            try {
                ((re3) org.telegram.messenger.a.i()).requestLocationUpdates(this.I0, this.J0);
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
    }

    public final void U0() {
        gt2 gt2Var = this.F0;
        if (gt2Var != null && gt2Var.f) {
            gt2Var.f = false;
            gt2Var.x = false;
            try {
                gt2Var.b.unregisterListener(gt2Var);
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
    }

    public final void V0(boolean z) {
        int i;
        int i2;
        FrameLayout.LayoutParams layoutParams;
        int i3;
        co9 N = this.U.N(0);
        if (N != null) {
            i = (int) N.a.getY();
            i2 = Math.min(i, 0) + this.R0;
            this.e0 = (this.R0 + i) - this.k0;
        } else {
            i = -this.S.getMeasuredHeight();
            this.e0 = -cm.M(41.0f);
            i2 = 0;
        }
        this.U.invalidate();
        if (((FrameLayout.LayoutParams) this.S.getLayoutParams()) != null) {
            bv5 bv5Var = this.K;
            int i4 = 4;
            if (i2 <= 0) {
                if (((gfa) ((pp2) bv5Var).b).getVisibility() == 0) {
                    ((gfa) ((pp2) this.K).b).setVisibility(4);
                    this.S.setVisibility(4);
                }
            } else if (((gfa) ((pp2) bv5Var).b).getVisibility() == 4) {
                ((gfa) ((pp2) this.K).b).setVisibility(0);
                this.S.setVisibility(0);
            }
            this.S.setTranslationY(Math.min(0, i));
            int i5 = -i;
            ((gfa) ((pp2) this.K).b).setTranslationY(Math.max(0, i5 / 2));
            FrameLayout frameLayout = this.a0;
            float f = 48.0f;
            if (frameLayout != null) {
                frameLayout.setTranslationY(-Math.min(0, i));
                float l = Utilities.l((ny6.y(53.0f, i2 - this.k0, cm.M(46.0f) + zh0.h(this.mSystemInsets.b)) - cm.M(7.0f)) / cm.M(48.0f));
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
                int M = ((i2 / 2) + (i5 - cm.M(f))) - (this.k0 / 2);
                this.E0 = M;
                view.setTranslationY(M);
            }
            if (!z && (layoutParams = (FrameLayout.LayoutParams) ((gfa) ((pp2) this.K).b).getLayoutParams()) != null && layoutParams.height != w0()) {
                layoutParams.height = w0();
                jb5 jb5Var = this.I;
                if (jb5Var != null) {
                    jb5Var.n(cm.M(70.0f), 0, cm.M(70.0f), v0());
                }
                ((gfa) ((pp2) this.K).b).setLayoutParams(layoutParams);
            }
        }
    }

    public final void W0() {
        if (this.x0) {
            boolean z = this.z0;
            bn9 bn9Var = this.V;
            if (z) {
                bn9Var.setEmptyView(null);
                this.e.setVisibility(8);
                this.V.setVisibility(8);
                return;
            }
            bn9Var.setEmptyView(this.e);
            return;
        }
        this.e.setVisibility(8);
    }

    public final void X0() {
        bv5 bv5Var;
        boolean z;
        b6 b6Var;
        rw6 rw6Var = this.h0;
        if (rw6Var != null && (bv5Var = this.K) != null) {
            gfa gfaVar = (gfa) ((pp2) bv5Var).b;
            if (this.g0 == null && this.B0 && !isFinishing() && (b6Var = this.S) != null && b6Var.getVisibility() == 0 && gfaVar.getParent() != null && gfaVar.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (rw6Var.g != z) {
                rw6Var.g = z;
                if (z) {
                    rw6Var.c();
                } else {
                    rw6Var.f();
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
            gt2 gt2Var = this.F0;
            if (gt2Var != null && gt2Var.K) {
                z2 = true;
            } else {
                z2 = false;
            }
            try {
                ib5 ib5Var = this.G0;
                int i2 = 2131231658;
                if (ib5Var == null) {
                    kn4 kn4Var = (kn4) ((ewe) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                    ((tx6) kn4Var.a).a = new LatLng(this.C0.getLatitude(), this.C0.getLongitude());
                    tx6 tx6Var = (tx6) kn4Var.a;
                    tx6Var.r = true;
                    tx6Var.e = 0.5f;
                    tx6Var.f = 0.5f;
                    if (z2) {
                        i = 2131231659;
                    } else {
                        i = 2131231658;
                    }
                    tx6Var.d = zee.b(i);
                    this.G0 = this.I.a(kn4Var);
                    this.H0 = z2;
                } else if (z) {
                    double latitude = location.getLatitude();
                    double longitude = this.C0.getLongitude();
                    sx6 sx6Var = ib5Var.a;
                    LatLng latLng = new LatLng(latitude, longitude);
                    sx6Var.getClass();
                    try {
                        r7g r7gVar = (r7g) sx6Var.a;
                        Parcel R = r7gVar.R();
                        u6e.b(R, latLng);
                        r7gVar.V(R, 3);
                    } catch (RemoteException e) {
                        throw new RuntimeException(e);
                    }
                }
                ib5 ib5Var2 = this.G0;
                if (ib5Var2 != null) {
                    if (z2 != this.H0) {
                        if (z2) {
                            i2 = 2131231659;
                        }
                        ib5Var2.a.a(zee.b(i2));
                        this.H0 = z2;
                    }
                    ib5 ib5Var3 = this.G0;
                    if (z2) {
                        f = this.F0.J;
                    } else {
                        f = 0.0f;
                    }
                    ib5Var3.c(f);
                }
            } catch (Exception e2) {
                pj4.g(e2, true);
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
            TLRPC.Message message = ((qo6) arrayList.get(i4)).b;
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
        hashSet.add(Integer.valueOf(j6c.u6));
        hashSet.add(Integer.valueOf(j6c.A6));
        hashSet.add(Integer.valueOf(j6c.h5));
        hashSet.add(Integer.valueOf(j6c.U6));
        hashSet.add(Integer.valueOf(j6c.V6));
        hashSet.add(Integer.valueOf(j6c.Bi));
        hashSet.add(Integer.valueOf(j6c.Xi));
        hashSet.add(Integer.valueOf(j6c.aj));
        hashSet.add(Integer.valueOf(j6c.O7));
        hashSet.add(Integer.valueOf(j6c.N7));
        hashSet.add(Integer.valueOf(j6c.M7));
        hashSet.add(Integer.valueOf(j6c.L7));
        hashSet.add(Integer.valueOf(j6c.K7));
        hashSet.add(Integer.valueOf(j6c.J7));
        hashSet.add(Integer.valueOf(j6c.I7));
        hashSet.add(Integer.valueOf(j6c.D7));
        hashSet.add(Integer.valueOf(j6c.X6));
        hashSet.add(Integer.valueOf(j6c.c6));
        hashSet.add(Integer.valueOf(j6c.qj));
        hashSet.add(Integer.valueOf(j6c.oj));
        hashSet.add(Integer.valueOf(j6c.pj));
    }

    @Override
    public final android.view.View createView(android.content.Context r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vo6.createView(android.content.Context):android.view.View");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        lo6 lo6Var;
        long B0;
        lo6 lo6Var2;
        if (i == v18.s) {
            removeSelfFromStack(true);
            return;
        }
        if (i == v18.A4) {
            this.n0 = false;
            lo6 lo6Var3 = this.T;
            if (lo6Var3 != null) {
                lo6Var3.O(false, false);
            }
            T0();
        } else if (i == v18.B4) {
            this.n0 = true;
            lo6 lo6Var4 = this.T;
            if (lo6Var4 != null) {
                lo6Var4.O(true, false);
            }
        } else if (i == v18.I4) {
            lo6 lo6Var5 = this.T;
            if (lo6Var5 != null) {
                lo6Var5.f();
            }
            Z0();
        } else if (i == 1) {
            if (!((Boolean) objArr[2]).booleanValue() && ((Long) objArr[0]).longValue() == this.p0 && this.M0 != null) {
                ArrayList arrayList = (ArrayList) objArr[1];
                boolean z = false;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    ug7 ug7Var = (ug7) arrayList.get(i3);
                    boolean H3 = ug7Var.H3();
                    TLRPC.Message message = ug7Var.k;
                    if (H3) {
                        j0(message);
                        z = true;
                    } else if ((message.action instanceof TLRPC.TL_messageActionGeoProximityReached) && gl3.D(ug7.B0(message))) {
                        this.c.setImageResource(2131232224);
                        bb4 bb4Var = this.O;
                        if (bb4Var != null) {
                            bb4Var.A();
                            this.O = null;
                        }
                    }
                }
                if (z && (lo6Var2 = this.T) != null) {
                    lo6Var2.N(this.r0);
                }
            }
        } else if (i == v18.o0) {
            long longValue = ((Long) objArr[0]).longValue();
            if (longValue == this.p0 && this.M0 != null) {
                ArrayList arrayList2 = (ArrayList) objArr[1];
                boolean z2 = false;
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    ug7 ug7Var2 = (ug7) arrayList2.get(i4);
                    if (ug7Var2.H3()) {
                        TLRPC.Message message2 = ug7Var2.k;
                        TLRPC.Peer peer = message2.from_id;
                        if (peer != null) {
                            B0 = ug7.C1(peer);
                        } else {
                            B0 = ug7.B0(message2);
                        }
                        qo6 qo6Var = (qo6) this.s0.f(B0);
                        if (qo6Var != null) {
                            ip6 h = getLocationController().h(longValue);
                            if (h == null || h.b != ug7Var2.f1()) {
                                TLRPC.Message message3 = ug7Var2.k;
                                qo6Var.b = message3;
                                TLRPC.GeoPoint geoPoint = message3.media.geo;
                                ev5 ev5Var = new ev5(geoPoint.lat, geoPoint._long);
                                qo6Var.e.b(ev5Var);
                                if (this.t0 == qo6Var.a) {
                                    this.I.b(((ewe) org.telegram.messenger.a.j()).newCameraUpdateLatLng(qo6Var.e.a()));
                                }
                                ib5 ib5Var = qo6Var.f;
                                if (ib5Var != null) {
                                    ib5Var.a();
                                    qo6Var.f.b(ev5Var);
                                    int i5 = ug7Var2.k.media.heading;
                                    if (i5 != 0) {
                                        qo6Var.f.c(i5);
                                        if (!qo6Var.g) {
                                            qo6Var.f.a.a(zee.b(2131231659));
                                            qo6Var.g = true;
                                        }
                                    } else if (qo6Var.g) {
                                        qo6Var.f.c(0.0f);
                                        qo6Var.f.a.a(zee.b(2131231658));
                                        qo6Var.g = false;
                                    }
                                }
                            }
                            z2 = true;
                        }
                    }
                }
                if (z2 && (lo6Var = this.T) != null) {
                    lo6Var.f();
                    bd9 bd9Var = this.R;
                    if (bd9Var != null) {
                        bd9Var.c(true);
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
            arrayList.add(new o7c(undoViewArr[i], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.oj));
            i++;
        }
        arrayList.add(new o7c(this.U, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.b5));
        g3b g3bVar = this.r;
        if (g3bVar != null) {
            editTextBoldCursor = g3bVar.getSearchField();
        } else {
            editTextBoldCursor = null;
        }
        arrayList.add(new o7c(editTextBoldCursor, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.d5));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.bj));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.cj));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.hj));
        arrayList.add(new o7c(this.U, 393216, new Class[]{xla.class}, new String[]{"imageView"}, (Drawable[]) null, (n7c) null, j6c.Wi));
        arrayList.add(new o7c(this.U, 393216, new Class[]{xla.class}, new String[]{"imageView"}, (Drawable[]) null, (n7c) null, j6c.Zi));
        arrayList.add(new o7c(this.U, 393248, new Class[]{xla.class}, new String[]{"imageView"}, (Drawable[]) null, (n7c) null, j6c.Vi));
        arrayList.add(new o7c(this.U, 393248, new Class[]{xla.class}, new String[]{"imageView"}, (Drawable[]) null, (n7c) null, j6c.Yi));
        arrayList.add(new o7c(this.U, 196608, new Class[]{kp6.class}, new String[]{"frameLayout"}, (Drawable[]) null, (n7c) null, j6c.zi));
        return arrayList;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (lq2.h(getThemedColor(j6c.X5)) > 0.699999988079071d) {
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

    public final qo6 j0(TLRPC.Message message) {
        qo6 qo6Var;
        TLRPC.GeoPoint geoPoint = message.media.geo;
        double d = geoPoint.lat;
        double d2 = geoPoint._long;
        long C1 = ug7.C1(message.from_id);
        cu6 cu6Var = this.s0;
        qo6 qo6Var2 = (qo6) cu6Var.f(C1);
        if (qo6Var2 == null) {
            ?? obj = new Object();
            obj.b = message;
            if (message.from_id instanceof TLRPC.TL_peerUser) {
                obj.c = getMessagesController().X1(Long.valueOf(obj.b.from_id.user_id));
                obj.a = obj.b.from_id.user_id;
            } else {
                long B0 = ug7.B0(message);
                if (gl3.D(B0)) {
                    obj.c = getMessagesController().X1(Long.valueOf(B0));
                } else {
                    obj.d = getMessagesController().M0(Long.valueOf(-B0));
                }
                obj.a = B0;
            }
            P0(obj);
            try {
                kn4 kn4Var = (kn4) ((ewe) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                tx6 tx6Var = (tx6) kn4Var.a;
                ((tx6) kn4Var.a).a = new LatLng(d, d2);
                Bitmap p0 = p0(obj);
                qo6Var = obj;
                if (p0 != null) {
                    tx6Var.d = zee.a(p0);
                    tx6Var.e = 0.5f;
                    tx6Var.f = 0.8010882f;
                    obj.e = this.I.a(kn4Var);
                    if (!muc.D(obj.c)) {
                        kn4 kn4Var2 = (kn4) ((ewe) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                        ((tx6) kn4Var2.a).a = new LatLng(d, d2);
                        tx6 tx6Var2 = (tx6) kn4Var2.a;
                        tx6Var2.r = true;
                        tx6Var2.e = 0.5f;
                        tx6Var2.f = 0.5f;
                        ib5 a = this.I.a(kn4Var2);
                        obj.f = a;
                        int i = message.media.heading;
                        if (i != 0) {
                            a.c(i);
                            obj.f.a.a(zee.b(2131231659));
                            obj.g = true;
                        } else {
                            a.c(0.0f);
                            obj.f.a.a(zee.b(2131231658));
                            obj.g = false;
                        }
                    }
                    this.r0.add(obj);
                    cu6Var.k(obj.a, obj);
                    ip6 h = getLocationController().h(this.p0);
                    int i2 = (obj.a > getUserConfig().e() ? 1 : (obj.a == getUserConfig().e() ? 0 : -1));
                    qo6Var = obj;
                    qo6Var = obj;
                    if (i2 == 0 && h != null) {
                        int i3 = obj.b.id;
                        qo6Var = obj;
                        if (i3 == h.b) {
                            Location location = this.C0;
                            qo6Var = obj;
                            if (location != null) {
                                double latitude = location.getLatitude();
                                double longitude = this.C0.getLongitude();
                                sx6 sx6Var = obj.e.a;
                                LatLng latLng = new LatLng(latitude, longitude);
                                sx6Var.getClass();
                                try {
                                    r7g r7gVar = (r7g) sx6Var.a;
                                    Parcel R = r7gVar.R();
                                    u6e.b(R, latLng);
                                    r7gVar.V(R, 3);
                                    qo6Var = obj;
                                } catch (RemoteException e) {
                                    throw new RuntimeException(e);
                                }
                            }
                        }
                    }
                }
            } catch (Exception e2) {
                pj4.g(e2, true);
                qo6Var = obj;
            }
        } else {
            qo6Var2.b = message;
            sx6 sx6Var2 = qo6Var2.e.a;
            LatLng latLng2 = new LatLng(d, d2);
            sx6Var2.getClass();
            try {
                r7g r7gVar2 = (r7g) sx6Var2.a;
                Parcel R2 = r7gVar2.R();
                u6e.b(R2, latLng2);
                r7gVar2.V(R2, 3);
                int i4 = (this.t0 > qo6Var2.a ? 1 : (this.t0 == qo6Var2.a ? 0 : -1));
                qo6Var = qo6Var2;
                if (i4 == 0) {
                    this.I.b(((ewe) org.telegram.messenger.a.j()).newCameraUpdateLatLng(qo6Var2.e.a()));
                    qo6Var = qo6Var2;
                }
            } catch (RemoteException e3) {
                hpd.i(e3);
                return null;
            }
        }
        bd9 bd9Var = this.R;
        if (bd9Var != null) {
            bd9Var.c(true);
        }
        Z0();
        return qo6Var;
    }

    public final void k0() {
        if (this.fragmentView != null && this.U != null) {
            u16 u16Var = this.mSystemInsets;
            int i = u16Var.b;
            int i2 = u16Var.d;
            FrameLayout frameLayout = this.a0;
            if (frameLayout != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
                int h = zh0.h(i) - cm.M(6.0f);
                if (layoutParams.topMargin != h) {
                    layoutParams.topMargin = h;
                    this.a0.requestLayout();
                }
            }
            this.U.setClipToPadding(false);
            this.U.setPadding(0, 0, 0, i2);
            bn9 bn9Var = this.V;
            if (bn9Var != null) {
                bn9Var.setClipToPadding(false);
                zh0.i(this.V, i, i2, a.getCurrentActionBarHeight(), 0);
            }
            if (this.fragmentView.getMeasuredHeight() > 0) {
                u0(false);
            }
        }
    }

    public final void l0(Canvas canvas, RectF rectF) {
        Canvas canvas2;
        gfa gfaVar;
        int i = j6c.b5;
        int themedColor = getThemedColor(i);
        Paint paint = this.j0;
        paint.setColor(themedColor);
        canvas.drawRect(rectF, paint);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        bn9 bn9Var = this.V;
        if (bn9Var != null && bn9Var.getVisibility() == 0) {
            bn9 bn9Var2 = this.V;
            um0.a(bn9Var2, canvas, rectF, bn9Var2, viewGroup);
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
            bv5 bv5Var = this.K;
            if (bv5Var != null) {
                gfaVar = (gfa) ((pp2) bv5Var).b;
            } else {
                gfaVar = null;
            }
            if (gfaVar != null && gfaVar.getParent() == this.S && gfaVar.getVisibility() == 0 && gfaVar.getAlpha() > 0.0f) {
                TextureView textureView = this.g0;
                RectF rectF2 = this.i0;
                if (textureView != null && textureView.isAttachedToWindow() && s3d.c(this.g0, this.S, rectF2)) {
                    if (gfaVar.getAlpha() < 1.0f) {
                        canvas.saveLayerAlpha(rectF2, (int) (gfaVar.getAlpha() * 255.0f));
                    } else {
                        canvas.save();
                    }
                    canvas.translate(rectF2.left, rectF2.top);
                    this.g0.draw(canvas);
                    canvas.restore();
                } else if (this.h0 != null) {
                    rectF2.set(gfaVar.getX(), gfaVar.getY(), gfaVar.getX() + gfaVar.getWidth(), gfaVar.getY() + gfaVar.getHeight());
                    this.h0.a(canvas, rectF2, gfaVar.getAlpha());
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
            int M = cm.M(22.0f) + a.getCurrentActionBarHeight() + this.mSystemInsets.b;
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
            ev evVar = this.U;
            um0.a(evVar, canvas2, rectF, evVar, viewGroup);
            canvas2.restore();
        }
    }

    public final void m0() {
        int i;
        hn0 hn0Var = this.c0;
        if (hn0Var != null) {
            hn0Var.updateColors();
        }
        ev evVar = this.U;
        if (evVar != null) {
            evVar.invalidate();
        }
        if (this.I != null) {
            if (cm.B(getThemedColor(j6c.X5)) < 0.721f) {
                i = 2131624103;
            } else {
                i = 0;
            }
            boolean z = this.l0;
            if (i != 0) {
                if (!z) {
                    this.l0 = true;
                    this.I.i(((ewe) org.telegram.messenger.a.j()).loadRawResourceStyle(org.telegram.messenger.a.b, i));
                    bb4 bb4Var = this.O;
                    if (bb4Var != null) {
                        bb4Var.H(-1);
                        this.O.B(553648127);
                    }
                }
            } else if (z) {
                this.l0 = false;
                this.I.i(null);
                bb4 bb4Var2 = this.O;
                if (bb4Var2 != null) {
                    bb4Var2.H(-16777216);
                    this.O.B(536870912);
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
                    int i = j6c.F5;
                    alertDialog$Builder.l(2131624139, 72, getThemedColor(i), null);
                    alertDialog$Builder.m(i, getResourceProvider());
                    alertDialog$Builder.a.X = on6.M0(2131749232, null);
                    alertDialog$Builder.j(on6.M0(2131751765, null), new do6(this, (byte) 5));
                    alertDialog$Builder.g(on6.M0(2131752564, null), null);
                    showDialog(alertDialog$Builder.a);
                    return false;
                }
            } catch (Exception e) {
                pj4.g(e, true);
                return true;
            }
        }
        return true;
    }

    public final void o0(int i) {
        imf kpdVar;
        if (this.I == null) {
            return;
        }
        List<iv5> asList = Arrays.asList(new iv5[]{new Object(), new Object()});
        xu5 onCreateCircleOptions = ((ewe) org.telegram.messenger.a.j()).onCreateCircleOptions();
        double latitude = this.C0.getLatitude();
        double longitude = this.C0.getLongitude();
        ml2 ml2Var = (ml2) ((ah3) onCreateCircleOptions).a;
        LatLng latLng = new LatLng(latitude, longitude);
        ml2Var.getClass();
        ml2Var.a = latLng;
        double d = i;
        ml2 ml2Var2 = (ml2) ((ah3) onCreateCircleOptions).a;
        ml2Var2.b = d;
        if (A0()) {
            ml2Var2.d = -1771658281;
            ml2Var2.e = 476488663;
        } else {
            ml2Var2.d = -1774024971;
            ml2Var2.e = 474121973;
        }
        ArrayList arrayList = new ArrayList();
        for (iv5 iv5Var : asList) {
            if (iv5Var instanceof hv5) {
                arrayList.add(new z93(20.0f, (byte) 1));
            } else if (iv5Var instanceof gv5) {
                arrayList.add(new z93(20.0f, (byte) 0));
            }
        }
        ml2Var2.r = arrayList;
        ml2Var2.c = 2.0f;
        jb5 jb5Var = this.I;
        lu4 lu4Var = jb5Var.a;
        lu4Var.getClass();
        try {
            cwe cweVar = (cwe) lu4Var.b;
            Parcel R = cweVar.R();
            u6e.b(R, ml2Var2);
            Parcel Q = cweVar.Q(R, 35);
            IBinder readStrongBinder = Q.readStrongBinder();
            int i2 = zhf.b;
            if (readStrongBinder == null) {
                kpdVar = 0;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.ICircleDelegate");
                if (queryLocalInterface instanceof imf) {
                    kpdVar = (imf) queryLocalInterface;
                } else {
                    kpdVar = new kpd(readStrongBinder, "com.google.android.gms.maps.model.internal.ICircleDelegate", (byte) 6);
                }
            }
            Q.recycle();
            kl2 kl2Var = new kl2(kpdVar);
            bb4 bb4Var = new bb4(jb5Var, kl2Var, false, (byte) 7);
            jb5Var.c.put(kl2Var, bb4Var);
            this.O = bb4Var;
        } catch (RemoteException e) {
            hpd.i(e);
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        bd9 bd9Var = this.R;
        if (bd9Var != null) {
            if (z) {
                bd9Var.a();
                return false;
            }
        } else {
            bv5 bv5Var = this.K;
            if (bv5Var != null && ((GLSurfaceView) ((pp2) bv5Var).f) != null && !this.M) {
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
        getNotificationCenter().b(this, v18.s);
        v18.e().b(this, v18.A4);
        v18.e().b(this, v18.B4);
        v18.e().b(this, v18.I4);
        ug7 ug7Var = this.M0;
        if (ug7Var != null && ug7Var.H3()) {
            getNotificationCenter().b(this, 1);
            getNotificationCenter().b(this, v18.o0);
        }
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        rw6 rw6Var = this.h0;
        if (rw6Var != null) {
            rw6Var.i = true;
            rw6Var.g = false;
            rw6Var.f();
            rw6Var.d = null;
            rw6Var.e = null;
            rw6Var.f = null;
        }
        v18.e().n(this, v18.A4);
        v18.e().n(this, v18.B4);
        v18.e().n(this, v18.I4);
        getNotificationCenter().n(this, v18.s);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, v18.o0);
        U0();
        if (this.J0 != null) {
            try {
                ((re3) org.telegram.messenger.a.i()).removeLocationUpdates(this.J0);
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
        this.F0 = null;
        this.G0 = null;
        try {
            bv5 bv5Var = this.K;
            if (bv5Var != null) {
                ((pp2) bv5Var).y();
            }
        } catch (Exception e2) {
            pj4.g(e2, true);
        }
        UndoView undoView = this.x[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        lo6 lo6Var = this.T;
        if (lo6Var != null) {
            lo6Var.F();
        }
        h72 h72Var = this.W;
        if (h72Var != null) {
            h72Var.F();
        }
        eo6 eo6Var = this.T0;
        if (eo6Var != null) {
            cm.r(eo6Var);
            this.T0 = null;
        }
        ArrayList arrayList = this.r0;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            qo6 qo6Var = (qo6) arrayList.get(i);
            ImageReceiver imageReceiver = qo6Var.h;
            if (imageReceiver != null) {
                imageReceiver.J();
                qo6Var.h = null;
            }
        }
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        k0();
    }

    @Override
    public final void onLowMemory() {
        e29 e29Var;
        super.onLowMemory();
        bv5 bv5Var = this.K;
        if (bv5Var != null && this.A0 && (e29Var = (e29) ((igc) ((gfa) ((pp2) bv5Var).b).b).b) != null) {
            try {
                kmf kmfVar = (kmf) e29Var.c;
                kmfVar.V(kmfVar.R(), 6);
            } catch (RemoteException e) {
                hpd.i(e);
            }
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        bv5 bv5Var = this.K;
        if (bv5Var != null && this.A0) {
            try {
                ((pp2) bv5Var).A();
            } catch (Exception e) {
                pj4.g(e, true);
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
                ((re3) org.telegram.messenger.a.i()).removeLocationUpdates(this.J0);
            } catch (Exception e2) {
                pj4.g(e2, true);
            }
        }
        X0();
    }

    @Override
    public final void onResume() {
        Activity parentActivity;
        super.onResume();
        cm.Y2(getParentActivity(), this.classGuid);
        cm.B2(getParentActivity(), this.classGuid);
        bv5 bv5Var = this.K;
        if (bv5Var != null && this.A0) {
            try {
                ((pp2) bv5Var).B();
            } catch (Throwable th) {
                pj4.g(th, true);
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
        eo6 eo6Var = this.T0;
        if (eo6Var != null) {
            cm.r(eo6Var);
            cm.g3(this.T0, 5000L);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            m0();
        } catch (Exception e) {
            pj4.g(e, true);
        }
        try {
            g3b g3bVar = this.r;
            if (g3bVar != null && g3bVar.getSearchField() != null) {
                this.r.getSearchField().setCursorColor(getThemedColor(j6c.d5));
            }
        } catch (Exception e2) {
            pj4.g(e2, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && !z2) {
            try {
                if (((gfa) ((pp2) this.K).b).getParent() instanceof ViewGroup) {
                    ((ViewGroup) ((gfa) ((pp2) this.K).b).getParent()).removeView((gfa) ((pp2) this.K).b);
                }
            } catch (Exception unused) {
            }
            b6 b6Var = this.S;
            if (b6Var != null) {
                b6Var.addView((gfa) ((pp2) this.K).b, 0, zdf.e(-1, w0(), 51));
                V0(false);
                G0();
                L0();
                return;
            }
            View view = this.fragmentView;
            if (view != null) {
                ((FrameLayout) view).addView((gfa) ((pp2) this.K).b, 0, zdf.e(-1, -1, 51));
            }
        }
    }

    public final Bitmap p0(qo6 qo6Var) {
        Bitmap bitmap;
        Bitmap bitmap2 = null;
        try {
            Bitmap createBitmap = Bitmap.createBitmap(cm.M(62.0f), cm.M(85.0f), Bitmap.Config.ARGB_8888);
            try {
                createBitmap.eraseColor(0);
                Canvas canvas = new Canvas(createBitmap);
                Drawable drawable = org.telegram.messenger.a.b.getResources().getDrawable(2131231660);
                drawable.setBounds(0, 0, cm.M(62.0f), cm.M(85.0f));
                drawable.draw(canvas);
                Paint paint = new Paint(1);
                RectF rectF = new RectF();
                canvas.save();
                canvas.save();
                ld0 ld0Var = new ld0((f6c) null);
                TLRPC.User user = qo6Var.c;
                if (user != null) {
                    ld0Var.q(user);
                } else {
                    TLRPC.Chat chat = qo6Var.d;
                    if (chat != null) {
                        ld0Var.p(chat);
                    }
                }
                canvas.translate(cm.M(6.0f), cm.M(6.0f));
                ld0Var.setBounds(0, 0, cm.M(50.0f), cm.M(50.0f));
                ld0Var.draw(canvas);
                canvas.restore();
                ImageReceiver imageReceiver = qo6Var.h;
                if (imageReceiver != null && imageReceiver.B()) {
                    bitmap = qo6Var.h.m();
                } else {
                    bitmap = null;
                }
                if (bitmap != null && !bitmap.isRecycled()) {
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                    Matrix matrix = new Matrix();
                    float M = cm.M(50.0f) / bitmap.getWidth();
                    matrix.postScale(M, M);
                    matrix.postTranslate(cm.M(6.0f), cm.M(6.0f));
                    paint.setShader(bitmapShader);
                    bitmapShader.setLocalMatrix(matrix);
                    rectF.set(cm.M(6.0f), cm.M(6.0f), cm.M(56.0f), cm.M(56.0f));
                    canvas.drawRoundRect(rectF, cm.M(25.0f), cm.M(25.0f), paint);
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
                pj4.g(th, true);
                return bitmap2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public boolean q0() {
        return this instanceof gw1;
    }

    public final void r0(ArrayList arrayList) {
        zu5 zu5Var;
        if (this.q0) {
            zu5Var = ((ewe) org.telegram.messenger.a.j()).onCreateLatLngBoundsBuilder();
        } else {
            zu5Var = null;
        }
        int currentTime = getConnectionsManager().getCurrentTime();
        for (int i = 0; i < arrayList.size(); i++) {
            TLRPC.Message message = (TLRPC.Message) arrayList.get(i);
            int i2 = message.date;
            TLRPC.MessageMedia messageMedia = message.media;
            int i3 = messageMedia.period;
            if (i2 + i3 > currentTime || i3 == Integer.MAX_VALUE) {
                if (zu5Var != null) {
                    TLRPC.GeoPoint geoPoint = messageMedia.geo;
                    ((br4) zu5Var).B(new ev5(geoPoint.lat, geoPoint._long));
                }
                j0(message);
                if (this.c.getVisibility() != 8 && ug7.C1(message.from_id) != getUserConfig().e()) {
                    this.c.setVisibility(0);
                    this.H = true;
                    this.c.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(180L).setListener(new g15(this, (byte) 21)).start();
                }
            }
        }
        if (zu5Var != null) {
            if (this.q0) {
                this.U.C0(0, cm.M(99.0f), null);
            }
            this.q0 = false;
            this.T.N(this.r0);
            if (this.M0.H3()) {
                try {
                    br4 br4Var = (br4) zu5Var;
                    ev5 a = br4Var.d().a();
                    ev5 H0 = H0(a, 100.0d, 100.0d);
                    br4Var.B(H0(a, -100.0d, -100.0d));
                    br4Var.B(H0);
                    hb5 d = br4Var.d();
                    if (arrayList.size() > 1) {
                        try {
                            wu5 newCameraUpdateLatLngBounds = ((ewe) org.telegram.messenger.a.j()).newCameraUpdateLatLngBounds(d, cm.M(113.0f));
                            this.J = newCameraUpdateLatLngBounds;
                            this.I.h(newCameraUpdateLatLngBounds);
                            this.J = null;
                        } catch (Exception e) {
                            pj4.g(e, true);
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
                qo6 qo6Var = (qo6) arrayList2.get(i3);
                ib5 ib5Var = qo6Var.e;
                if (ib5Var != null && (message = qo6Var.b) != null && (messageMedia = message.media) != null && ((i2 = messageMedia.period) == Integer.MAX_VALUE || message.date + i2 > i)) {
                    arrayList.add(ib5Var.a());
                }
            }
            if (this.s0.f(getUserConfig().e()) != null) {
                z = true;
            } else {
                z = false;
            }
            Location location = this.C0;
            if (location != null && !z) {
                arrayList.add(new ev5(location.getLatitude(), this.C0.getLongitude()));
            }
            if (arrayList.size() >= 2) {
                try {
                    zu5 onCreateLatLngBoundsBuilder = ((ewe) org.telegram.messenger.a.j()).onCreateLatLngBoundsBuilder();
                    int size2 = arrayList.size();
                    double d = -1.7976931348623157E308d;
                    int i4 = 0;
                    double d2 = Double.MAX_VALUE;
                    double d3 = Double.MAX_VALUE;
                    double d4 = -1.7976931348623157E308d;
                    while (i4 < size2) {
                        ev5 ev5Var = (ev5) arrayList.get(i4);
                        z2 = z4;
                        try {
                            ((br4) onCreateLatLngBoundsBuilder).B(ev5Var);
                            int i5 = size2;
                            z3 = true;
                            try {
                                double d5 = ev5Var.a;
                                if (d5 < d2) {
                                    d2 = d5;
                                }
                                if (d5 > d) {
                                    d = d5;
                                }
                                double d6 = ev5Var.b;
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
                                pj4.g(e, z3);
                                return z2;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            z3 = true;
                            pj4.g(e, z3);
                            return z2;
                        }
                    }
                    z2 = z4;
                    z3 = true;
                    double d7 = (d2 + d) / 2.0d;
                    double d8 = (d3 + d4) / 2.0d;
                    double radians = Math.toRadians(d4 - d3) * 6366198.0d * Math.cos(Math.toRadians(d7));
                    if (Math.toRadians(d - d2) * 6366198.0d < 30.0d || radians < 30.0d) {
                        br4 br4Var = (br4) onCreateLatLngBoundsBuilder;
                        br4Var.B(new ev5(1.3499999414033853E-4d + d7, d8 + Math.toDegrees(15.0d / (Math.cos(Math.toRadians(d7)) * 6366198.0d))));
                        br4Var.B(new ev5(d7 - 1.3499999414033853E-4d, d8 + Math.toDegrees((-15.0d) / (Math.cos(Math.toRadians(d7)) * 6366198.0d))));
                    }
                    this.I.c(((ewe) org.telegram.messenger.a.j()).newCameraUpdateLatLngBounds(((br4) onCreateLatLngBoundsBuilder).d(), cm.M(60.0f)));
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
                    this.R0 = ny6.y(66.0f, measuredHeight, i2);
                } else if (b == 2) {
                    this.R0 = ny6.y(73.0f, measuredHeight, i2);
                } else {
                    this.R0 = ny6.y(66.0f, measuredHeight, i2);
                }
                oo6 oo6Var = this.U0;
                if (oo6Var != null && oo6Var.W(8) > 0) {
                    this.R0 -= cm.M(200.0f);
                }
                this.f0 = cm.M(100.0f) + (measuredHeight - this.R0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.S.getLayoutParams();
                layoutParams.height = cm.M(29.0f) + this.R0;
                this.S.setLayoutParams(layoutParams);
                this.T.P(this.R0);
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ((gfa) ((pp2) this.K).b).getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = w0();
                    jb5 jb5Var = this.I;
                    if (jb5Var != null) {
                        jb5Var.n(cm.M(70.0f), 0, cm.M(70.0f), v0());
                    }
                    ((gfa) ((pp2) this.K).b).setLayoutParams(layoutParams2);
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
                    this.Y.g1(0, -cm.M(i));
                    V0(false);
                    this.U.post(new jy1(this, i, (byte) 3));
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
        return cm.M(10.0f) + this.k0 + this.f0;
    }

    public final int w0() {
        return cm.M(10.0f) + this.R0 + this.f0;
    }

    public final boolean x0() {
        ArrayList arrayList = (ArrayList) getLocationController().c.f(ug7.B0(this.M0.k));
        if (arrayList != null && arrayList.isEmpty()) {
            r0(arrayList);
        } else {
            arrayList = null;
        }
        if (gl3.y(this.p0)) {
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-this.p0));
            if (dg2.T(M0) && !M0.megagroup) {
                return false;
            }
        }
        TLRPC.TL_messages_getRecentLocations tL_messages_getRecentLocations = new TLRPC.TL_messages_getRecentLocations();
        long B0 = ug7.B0(this.M0.k);
        tL_messages_getRecentLocations.peer = getMessagesController().j1(B0);
        tL_messages_getRecentLocations.limit = 100;
        getConnectionsManager().sendRequest(tL_messages_getRecentLocations, new uy2(this, B0, (byte) 1));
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
            undoView.d(2, true);
            this.S.removeView(undoViewArr[0]);
            this.S.addView(undoViewArr[0]);
        }
        return undoViewArr[0];
    }
}
