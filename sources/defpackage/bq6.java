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
import org.telegram.tlgen.TLMethod_messages_editMessage;
import org.telegram.tlgen.TLMethod_messages_getRecentLocations;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.UndoView;
public class bq6 extends e implements r28 {
    public boolean A0;
    public boolean B0;
    public Location C0;
    public Location D0;
    public int E0;
    public hu2 F0;
    public oc5 G0;
    public boolean H;
    public boolean H0;
    public pc5 I;
    public xv5 I0;
    public zv5 J;
    public jp6 J0;
    public ew5 K;
    public TLRPC.TL_channelLocation K0;
    public zv5 L;
    public TLRPC.TL_channelLocation L0;
    public boolean M;
    public qh7 M0;
    public float N;
    public boolean N0;
    public yi4 O;
    public boolean O0;
    public double P;
    public xp6 P0;
    public boolean Q;
    public final byte Q0;
    public ud9 R;
    public int R0;
    public b6 S;
    public vp6 S0;
    public rp6 T;
    public kp6 T0;
    public ew U;
    public up6 U0;
    public un9 V;
    public rh5 V0;
    public c82 W;
    public TL_stories.MediaArea W0;
    public View X;
    public boolean X0;
    public bi6 Y;
    public boolean Y0;
    public c4b Z;
    public Boolean Z0;
    public ImageView a;
    public FrameLayout a0;
    public TextView b;
    public FrameLayout b0;
    public ImageView c;
    public ho0 c0;
    public c4b d;
    public final RectF d0;
    public LinearLayout e;
    public int e0;
    public ImageView f;
    public int f0;
    public TextureView g0;
    public TextView h;
    public ux6 h0;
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
    public c4b r;
    public final ArrayList r0;
    public ss5 s;
    public final jv6 s0;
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

    public bq6(int i) {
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
        this.s0 = new jv6();
        this.t0 = -1L;
        this.w0 = true;
        this.R0 = (cn.q.x - a.getCurrentActionBarHeight()) - cn.M(66.0f);
        this.Y0 = true;
        this.Q0 = i;
        cn.b0();
    }

    public static hw5 H0(hw5 hw5Var, double d, double d2) {
        double d3 = hw5Var.a;
        return new hw5(d3 + Math.toDegrees(d / 6366198.0d), hw5Var.b + Math.toDegrees(d2 / (Math.cos(Math.toRadians(d3)) * 6366198.0d)));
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
        if ((getResourceProvider() == null && d7c.I.o()) || cn.B(getThemedColor(d7c.X5)) < 0.721f) {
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
            this.simpleActionBar.z(true);
            boolean equals = "pin".equals(H.icon);
            pc5 pc5Var = this.I;
            if (equals) {
                e = pc5Var.e();
                f = 4.0f;
            } else {
                e = pc5Var.e();
                f = 9.0f;
            }
            float f2 = e - f;
            pc5 pc5Var2 = this.I;
            IMapsProvider j = org.telegram.messenger.a.j();
            TLRPC.GeoPoint geoPoint = H.geo;
            pc5Var2.b(((jxe) j).newCameraUpdateLatLngZoom(new hw5(geoPoint.lat, geoPoint._long), f2));
            Location location = this.D0;
            if (location != null) {
                location.setLatitude(H.geo.lat);
                this.D0.setLongitude(H.geo._long);
            }
            this.T.L(this.D0);
        }
    }

    public final void C0() {
        kp6 kp6Var;
        getLocationController().j(this.p0);
        if (!this.isPaused && (kp6Var = this.T0) != null) {
            cn.h3(kp6Var, 5000L);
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
            oq6 h = getLocationController().h(this.p0);
            if (h != null) {
                TLMethod_messages_editMessage tLMethod_messages_editMessage = new TLMethod_messages_editMessage();
                tLMethod_messages_editMessage.peer = getMessagesController().n1(h.a);
                tLMethod_messages_editMessage.id = h.b;
                TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
                tLMethod_messages_editMessage.media = tL_inputMediaGeoLive;
                tL_inputMediaGeoLive.stopped = false;
                tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPoint();
                Location location = pq6.f(this.currentAccount).s;
                tLMethod_messages_editMessage.media.geo_point.lat = cn.c0(location.getLatitude());
                tLMethod_messages_editMessage.media.geo_point._long = cn.c0(location.getLongitude());
                tLMethod_messages_editMessage.media.geo_point.accuracy_radius = (int) location.getAccuracy();
                TLRPC.InputMedia inputMedia = tLMethod_messages_editMessage.media;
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
                inputMedia.heading = pq6.e(location);
                TLRPC.InputMedia inputMedia2 = tLMethod_messages_editMessage.media;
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
                qh7 qh7Var = h.h;
                if (qh7Var != null && (message = qh7Var.k) != null && (messageMedia = message.media) != null) {
                    messageMedia.period = i2;
                    getMessagesStorage().v1(h.h.k, null, null, true);
                }
                getConnectionsManager().sendRequest(tLMethod_messages_editMessage, null);
                v28.e().k(v28.M4, new Object[0]);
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
        SharedPreferences g1;
        int i;
        ImageView imageView = this.c;
        if (imageView != null && imageView.getVisibility() == 0 && !this.H && (i = (g1 = cq7.g1()).getInt("proximityhint", 0)) < 3) {
            g1.edit().putInt("proximityhint", i + 1).commit();
            if (im3.D(this.p0)) {
                this.s.v(uo6.a0("ProximityTooltioUser", null, 2131746176, lvc.k(getMessagesController().b2(Long.valueOf(this.p0)), true)));
            } else {
                this.s.v(uo6.M0(2131746177, null));
            }
            this.s.y();
        }
    }

    public final boolean I0() {
        GLSurfaceView gLSurfaceView;
        ew5 ew5Var = this.K;
        if (ew5Var != null && (gLSurfaceView = (GLSurfaceView) ((pq2) ew5Var).f) != null && !this.M) {
            gLSurfaceView.queueEvent(new mc6(this, gLSurfaceView, (byte) 23));
            return true;
        }
        return false;
    }

    public final void J0(wp6 wp6Var) {
        double d;
        double d2;
        TLRPC.Message message;
        if (wp6Var != null && (message = wp6Var.b) != null) {
            TLRPC.GeoPoint geoPoint = message.media.geo;
            d = geoPoint.lat;
            d2 = geoPoint._long;
        } else {
            qh7 qh7Var = this.M0;
            if (qh7Var != null) {
                TLRPC.GeoPoint geoPoint2 = qh7Var.k.media.geo;
                d = geoPoint2.lat;
                d2 = geoPoint2._long;
            } else {
                TLRPC.GeoPoint geoPoint3 = this.K0.geo_point;
                d = geoPoint3.lat;
                d2 = geoPoint3._long;
            }
        }
        boolean z = e41.a;
        org.telegram.messenger.a.q();
        if (this.C0 != null) {
            try {
                getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(Locale.US, "http://maps.google.com/maps?saddr=%f,%f&daddr=%f,%f", Double.valueOf(this.C0.getLatitude()), Double.valueOf(this.C0.getLongitude()), Double.valueOf(d), Double.valueOf(d2)))));
                return;
            } catch (Exception e) {
                rk4.g(e, true);
                return;
            }
        }
        try {
            getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(Locale.US, "http://maps.google.com/maps?saddr=&daddr=%f,%f", Double.valueOf(d), Double.valueOf(d2)))));
        } catch (Exception e2) {
            rk4.g(e2, true);
        }
    }

    public final void K0(final boolean z) {
        final TLRPC.User user;
        if (this.P0 != null && !q0() && getParentActivity() != null && this.C0 != null && n0()) {
            if (im3.D(this.p0)) {
                user = getMessagesController().b2(Long.valueOf(this.p0));
            } else {
                user = null;
            }
            showDialog(el.B(getParentActivity(), z, user, new js7() {
                @Override
                public final void a(int i) {
                    boolean z2 = z;
                    bq6.this.E0(i, user, z2);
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
                xfa xfaVar = (xfa) ((pq2) this.K).b;
                TextureView textureView2 = (TextureView) s0(xfaVar, TextureView.class);
                this.g0 = textureView2;
                ux6 ux6Var = this.h0;
                if (textureView2 == null) {
                    surfaceView2 = (SurfaceView) s0(xfaVar, SurfaceView.class);
                } else {
                    surfaceView2 = null;
                }
                if (ux6Var.d != surfaceView2) {
                    ux6Var.d = surfaceView2;
                    ux6Var.c();
                }
                TextureView textureView3 = this.g0;
                if (textureView3 != null) {
                    TextureView.SurfaceTextureListener surfaceTextureListener = textureView3.getSurfaceTextureListener();
                    if (!(surfaceTextureListener instanceof yp6)) {
                        this.g0.setSurfaceTextureListener(new yp6(this, surfaceTextureListener));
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
            if (!(surfaceTextureListener2 instanceof yp6)) {
                this.g0.setSurfaceTextureListener(new yp6(this, surfaceTextureListener2));
            }
        }
    }

    public final void M0(Location location) {
        if (location == null) {
            return;
        }
        this.C0 = new Location(location);
        wp6 wp6Var = (wp6) this.s0.f(getUserConfig().e());
        oq6 h = getLocationController().h(this.p0);
        if (wp6Var != null && h != null && wp6Var.b.id == h.b) {
            hw5 hw5Var = new hw5(location.getLatitude(), location.getLongitude());
            wp6Var.e.b(hw5Var);
            oc5 oc5Var = wp6Var.f;
            if (oc5Var != null) {
                oc5Var.b(hw5Var);
            }
            if (this.t0 == wp6Var.a) {
                this.I.b(((jxe) org.telegram.messenger.a.j()).newCameraUpdateLatLng(wp6Var.e.a()));
            }
        }
        if (this.M0 == null && this.K0 == null && this.I != null) {
            hw5 hw5Var2 = new hw5(location.getLatitude(), location.getLongitude());
            rp6 rp6Var = this.T;
            if (rp6Var != null) {
                rp6Var.M(this.C0);
            }
            if (!this.N0) {
                this.D0 = new Location(location);
                if (this.O0) {
                    this.I.b(((jxe) org.telegram.messenger.a.j()).newCameraUpdateLatLng(hw5Var2));
                } else {
                    this.O0 = true;
                    this.I.h(((jxe) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(hw5Var2, this.I.e() - 4.0f));
                }
            }
        } else {
            this.T.M(this.C0);
        }
        ud9 ud9Var = this.R;
        if (ud9Var != null) {
            ud9Var.c(true);
        }
        yi4 yi4Var = this.O;
        if (yi4Var != null) {
            double latitude = this.C0.getLatitude();
            double longitude = this.C0.getLongitude();
            lm2 lm2Var = (lm2) yi4Var.b;
            LatLng latLng = new LatLng(latitude, longitude);
            lm2Var.getClass();
            try {
                tdf tdfVar = (tdf) lm2Var.a;
                Parcel R = tdfVar.R();
                a8e.b(R, latLng);
                tdfVar.V(R, 3);
            } catch (RemoteException e) {
                pod.k(e);
                return;
            }
        }
        hu2 hu2Var = this.F0;
        if (hu2Var != null) {
            hu2Var.a(this.C0);
        }
        Y0(true);
        Z0();
    }

    public final void N0(View view) {
        ho0 c = getBaseSimpleGlass().c.c(view, null, false);
        c.q(che.m(getResourceProvider()));
        c.s(cn.M(23.0f));
        c.r(cn.M(6.0f));
        view.setBackground(c);
        slf.a(view);
    }

    public final void O0(qh7 qh7Var) {
        this.M0 = qh7Var;
        this.p0 = qh7.E0(qh7Var.k);
    }

    public final void P0(wp6 wp6Var) {
        if (wp6Var.h == null) {
            TLRPC.User user = wp6Var.c;
            TLRPC.Chat chat = wp6Var.d;
            if (user == null && chat == 0) {
                return;
            }
            le0 le0Var = new le0((z6c) null);
            if (user != null) {
                le0Var.q(user);
            } else {
                le0Var.p(chat);
            }
            ImageReceiver imageReceiver = new ImageReceiver(null);
            imageReceiver.d = this.currentAccount;
            imageReceiver.k1 = new v44(this, wp6Var, (byte) 22);
            imageReceiver.H();
            if (user == null) {
                user = chat;
            }
            imageReceiver.T(user, le0Var, null);
            wp6Var.h = imageReceiver;
        }
    }

    public final void Q0(int i, int i2, TLRPC.User user) {
        TLRPC.TL_messageMediaGeoLive tL_messageMediaGeoLive = new TLRPC.TL_messageMediaGeoLive();
        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
        tL_messageMediaGeoLive.geo = tL_geoPoint;
        tL_geoPoint.lat = cn.c0(this.C0.getLatitude());
        tL_messageMediaGeoLive.geo._long = cn.c0(this.C0.getLongitude());
        tL_messageMediaGeoLive.heading = pq6.e(this.C0);
        int i3 = tL_messageMediaGeoLive.flags;
        tL_messageMediaGeoLive.period = i;
        tL_messageMediaGeoLive.proximity_notification_radius = i2;
        tL_messageMediaGeoLive.flags = i3 | 9;
        this.P0.b(tL_messageMediaGeoLive, this.Q0, true, 0, 0L);
        if (i2 > 0) {
            this.R.P = true;
            this.c.setImageResource(2131232226);
            ud9 ud9Var = this.R;
            if (ud9Var != null) {
                ud9Var.a();
            }
            z0().k(0L, 24, Integer.valueOf(i2), user, null, null);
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
        scaleX.scaleY(f4).setInterpolator(k93.h).setDuration(420L).withEndAction(new xuc((byte) 24, this, z)).start();
    }

    public final void S0() {
        if (this.I != null && this.B0) {
            hu2 hu2Var = this.F0;
            if (hu2Var == null) {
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
                        hu2Var = new hu2(new jp6(this, (byte) 3));
                        this.F0 = hu2Var;
                    } else {
                        return;
                    }
                } catch (Exception e) {
                    rk4.g(e, true);
                    return;
                }
            }
            hu2Var.a(this.C0);
            hu2 hu2Var2 = this.F0;
            if (!hu2Var2.f) {
                try {
                    if (hu2Var2.b == null) {
                        SensorManager sensorManager2 = (SensorManager) org.telegram.messenger.a.b.getSystemService("sensor");
                        hu2Var2.b = sensorManager2;
                        if (sensorManager2 != null) {
                            Sensor defaultSensor = sensorManager2.getDefaultSensor(11);
                            hu2Var2.c = defaultSensor;
                            if (defaultSensor == null) {
                                hu2Var2.d = hu2Var2.b.getDefaultSensor(1);
                                hu2Var2.e = hu2Var2.b.getDefaultSensor(2);
                            }
                        } else {
                            return;
                        }
                    }
                    Sensor sensor = hu2Var2.c;
                    if (sensor != null) {
                        hu2Var2.b.registerListener(hu2Var2, sensor, 1);
                    } else {
                        Sensor sensor2 = hu2Var2.d;
                        if (sensor2 != null && hu2Var2.e != null) {
                            hu2Var2.b.registerListener(hu2Var2, sensor2, 1);
                            hu2Var2.b.registerListener(hu2Var2, hu2Var2.e, 1);
                        } else {
                            return;
                        }
                    }
                    hu2Var2.f = true;
                    hu2Var2.L = 0L;
                } catch (Exception e2) {
                    rk4.g(e2, true);
                }
            }
        }
    }

    public final void T0() {
        if (this.B0 && !this.n0) {
            if (this.J0 == null) {
                xv5 onCreateLocationRequest = ((z63) org.telegram.messenger.a.i()).onCreateLocationRequest();
                this.I0 = onCreateLocationRequest;
                ((lc5) onCreateLocationRequest).c();
                ((lc5) this.I0).b();
                ((lc5) this.I0).a();
                this.J0 = new jp6(this, (byte) 2);
            }
            try {
                ((z63) org.telegram.messenger.a.i()).requestLocationUpdates(this.I0, this.J0);
            } catch (Exception e) {
                rk4.g(e, true);
            }
        }
    }

    public final void U0() {
        hu2 hu2Var = this.F0;
        if (hu2Var != null && hu2Var.f) {
            hu2Var.f = false;
            hu2Var.x = false;
            try {
                hu2Var.b.unregisterListener(hu2Var);
            } catch (Exception e) {
                rk4.g(e, true);
            }
        }
    }

    public final void V0(boolean z) {
        int i;
        int i2;
        FrameLayout.LayoutParams layoutParams;
        int i3;
        vo9 N = this.U.N(0);
        if (N != null) {
            i = (int) N.a.getY();
            i2 = Math.min(i, 0) + this.R0;
            this.e0 = (this.R0 + i) - this.k0;
        } else {
            i = -this.S.getMeasuredHeight();
            this.e0 = -cn.M(41.0f);
            i2 = 0;
        }
        this.U.invalidate();
        if (((FrameLayout.LayoutParams) this.S.getLayoutParams()) != null) {
            ew5 ew5Var = this.K;
            int i4 = 4;
            if (i2 <= 0) {
                if (((xfa) ((pq2) ew5Var).b).getVisibility() == 0) {
                    ((xfa) ((pq2) this.K).b).setVisibility(4);
                    this.S.setVisibility(4);
                }
            } else if (((xfa) ((pq2) ew5Var).b).getVisibility() == 4) {
                ((xfa) ((pq2) this.K).b).setVisibility(0);
                this.S.setVisibility(0);
            }
            this.S.setTranslationY(Math.min(0, i));
            int i5 = -i;
            ((xfa) ((pq2) this.K).b).setTranslationY(Math.max(0, i5 / 2));
            FrameLayout frameLayout = this.a0;
            float f = 48.0f;
            if (frameLayout != null) {
                frameLayout.setTranslationY(-Math.min(0, i));
                float l = Utilities.l((jz6.z(53.0f, i2 - this.k0, cn.M(46.0f) + zi0.h(this.mSystemInsets.b)) - cn.M(7.0f)) / cn.M(48.0f));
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
                int M = ((i2 / 2) + (i5 - cn.M(f))) - (this.k0 / 2);
                this.E0 = M;
                view.setTranslationY(M);
            }
            if (!z && (layoutParams = (FrameLayout.LayoutParams) ((xfa) ((pq2) this.K).b).getLayoutParams()) != null && layoutParams.height != x0()) {
                layoutParams.height = x0();
                pc5 pc5Var = this.I;
                if (pc5Var != null) {
                    pc5Var.n(cn.M(70.0f), 0, cn.M(70.0f), w0());
                }
                ((xfa) ((pq2) this.K).b).setLayoutParams(layoutParams);
            }
        }
    }

    public final void W0() {
        if (this.x0) {
            boolean z = this.z0;
            un9 un9Var = this.V;
            if (z) {
                un9Var.setEmptyView(null);
                this.e.setVisibility(8);
                this.V.setVisibility(8);
                return;
            }
            un9Var.setEmptyView(this.e);
            return;
        }
        this.e.setVisibility(8);
    }

    public final void X0() {
        ew5 ew5Var;
        boolean z;
        b6 b6Var;
        ux6 ux6Var = this.h0;
        if (ux6Var != null && (ew5Var = this.K) != null) {
            xfa xfaVar = (xfa) ((pq2) ew5Var).b;
            if (this.g0 == null && this.B0 && !isFinishing() && (b6Var = this.S) != null && b6Var.getVisibility() == 0 && xfaVar.getParent() != null && xfaVar.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (ux6Var.g != z) {
                ux6Var.g = z;
                if (z) {
                    ux6Var.c();
                } else {
                    ux6Var.f();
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
            hu2 hu2Var = this.F0;
            if (hu2Var != null && hu2Var.K) {
                z2 = true;
            } else {
                z2 = false;
            }
            try {
                oc5 oc5Var = this.G0;
                int i2 = 2131231659;
                if (oc5Var == null) {
                    mo4 mo4Var = (mo4) ((jxe) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                    ((oy6) mo4Var.b).a = new LatLng(this.C0.getLatitude(), this.C0.getLongitude());
                    oy6 oy6Var = (oy6) mo4Var.b;
                    oy6Var.r = true;
                    oy6Var.e = 0.5f;
                    oy6Var.f = 0.5f;
                    if (z2) {
                        i = 2131231660;
                    } else {
                        i = 2131231659;
                    }
                    oy6Var.d = kge.b(i);
                    this.G0 = this.I.a(mo4Var);
                    this.H0 = z2;
                } else if (z) {
                    double latitude = location.getLatitude();
                    double longitude = this.C0.getLongitude();
                    ny6 ny6Var = oc5Var.a;
                    LatLng latLng = new LatLng(latitude, longitude);
                    ny6Var.getClass();
                    try {
                        u8g u8gVar = (u8g) ny6Var.a;
                        Parcel R = u8gVar.R();
                        a8e.b(R, latLng);
                        u8gVar.V(R, 3);
                    } catch (RemoteException e) {
                        throw new RuntimeException(e);
                    }
                }
                oc5 oc5Var2 = this.G0;
                if (oc5Var2 != null) {
                    if (z2 != this.H0) {
                        if (z2) {
                            i2 = 2131231660;
                        }
                        oc5Var2.a.a(kge.b(i2));
                        this.H0 = z2;
                    }
                    oc5 oc5Var3 = this.G0;
                    if (z2) {
                        f = this.F0.J;
                    } else {
                        f = 0.0f;
                    }
                    oc5Var3.c(f);
                }
            } catch (Exception e2) {
                rk4.g(e2, true);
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
            TLRPC.Message message = ((wp6) arrayList.get(i4)).b;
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
        hashSet.add(Integer.valueOf(d7c.u6));
        hashSet.add(Integer.valueOf(d7c.A6));
        hashSet.add(Integer.valueOf(d7c.h5));
        hashSet.add(Integer.valueOf(d7c.U6));
        hashSet.add(Integer.valueOf(d7c.V6));
        hashSet.add(Integer.valueOf(d7c.Bi));
        hashSet.add(Integer.valueOf(d7c.Xi));
        hashSet.add(Integer.valueOf(d7c.aj));
        hashSet.add(Integer.valueOf(d7c.O7));
        hashSet.add(Integer.valueOf(d7c.N7));
        hashSet.add(Integer.valueOf(d7c.M7));
        hashSet.add(Integer.valueOf(d7c.L7));
        hashSet.add(Integer.valueOf(d7c.K7));
        hashSet.add(Integer.valueOf(d7c.J7));
        hashSet.add(Integer.valueOf(d7c.I7));
        hashSet.add(Integer.valueOf(d7c.D7));
        hashSet.add(Integer.valueOf(d7c.X6));
        hashSet.add(Integer.valueOf(d7c.c6));
        hashSet.add(Integer.valueOf(d7c.qj));
        hashSet.add(Integer.valueOf(d7c.oj));
        hashSet.add(Integer.valueOf(d7c.pj));
    }

    @Override
    public final android.view.View createView(android.content.Context r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bq6.createView(android.content.Context):android.view.View");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        rp6 rp6Var;
        long E0;
        rp6 rp6Var2;
        if (i == v28.s) {
            removeSelfFromStack(true);
            return;
        }
        if (i == v28.E4) {
            this.n0 = false;
            rp6 rp6Var3 = this.T;
            if (rp6Var3 != null) {
                rp6Var3.O(false, false);
            }
            T0();
        } else if (i == v28.F4) {
            this.n0 = true;
            rp6 rp6Var4 = this.T;
            if (rp6Var4 != null) {
                rp6Var4.O(true, false);
            }
        } else if (i == v28.M4) {
            rp6 rp6Var5 = this.T;
            if (rp6Var5 != null) {
                rp6Var5.f();
            }
            Z0();
        } else if (i == 1) {
            if (!((Boolean) objArr[2]).booleanValue() && ((Long) objArr[0]).longValue() == this.p0 && this.M0 != null) {
                ArrayList arrayList = (ArrayList) objArr[1];
                boolean z = false;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    qh7 qh7Var = (qh7) arrayList.get(i3);
                    boolean O3 = qh7Var.O3();
                    TLRPC.Message message = qh7Var.k;
                    if (O3) {
                        j0(message);
                        z = true;
                    } else if ((message.action instanceof TLRPC.TL_messageActionGeoProximityReached) && im3.D(qh7.E0(message))) {
                        this.c.setImageResource(2131232225);
                        yi4 yi4Var = this.O;
                        if (yi4Var != null) {
                            yi4Var.z();
                            this.O = null;
                        }
                    }
                }
                if (z && (rp6Var2 = this.T) != null) {
                    rp6Var2.N(this.r0);
                }
            }
        } else if (i == v28.o0) {
            long longValue = ((Long) objArr[0]).longValue();
            if (longValue == this.p0 && this.M0 != null) {
                ArrayList arrayList2 = (ArrayList) objArr[1];
                boolean z2 = false;
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    qh7 qh7Var2 = (qh7) arrayList2.get(i4);
                    if (qh7Var2.O3()) {
                        TLRPC.Message message2 = qh7Var2.k;
                        TLRPC.Peer peer = message2.from_id;
                        if (peer != null) {
                            E0 = qh7.F1(peer);
                        } else {
                            E0 = qh7.E0(message2);
                        }
                        wp6 wp6Var = (wp6) this.s0.f(E0);
                        if (wp6Var != null) {
                            oq6 h = getLocationController().h(longValue);
                            if (h == null || h.b != qh7Var2.i1()) {
                                TLRPC.Message message3 = qh7Var2.k;
                                wp6Var.b = message3;
                                TLRPC.GeoPoint geoPoint = message3.media.geo;
                                hw5 hw5Var = new hw5(geoPoint.lat, geoPoint._long);
                                wp6Var.e.b(hw5Var);
                                if (this.t0 == wp6Var.a) {
                                    this.I.b(((jxe) org.telegram.messenger.a.j()).newCameraUpdateLatLng(wp6Var.e.a()));
                                }
                                oc5 oc5Var = wp6Var.f;
                                if (oc5Var != null) {
                                    oc5Var.a();
                                    wp6Var.f.b(hw5Var);
                                    int i5 = qh7Var2.k.media.heading;
                                    if (i5 != 0) {
                                        wp6Var.f.c(i5);
                                        if (!wp6Var.g) {
                                            wp6Var.f.a.a(kge.b(2131231660));
                                            wp6Var.g = true;
                                        }
                                    } else if (wp6Var.g) {
                                        wp6Var.f.c(0.0f);
                                        wp6Var.f.a.a(kge.b(2131231659));
                                        wp6Var.g = false;
                                    }
                                }
                            }
                            z2 = true;
                        }
                    }
                }
                if (z2 && (rp6Var = this.T) != null) {
                    rp6Var.f();
                    ud9 ud9Var = this.R;
                    if (ud9Var != null) {
                        ud9Var.c(true);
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
            arrayList.add(new h8c(undoViewArr[i], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.oj));
            i++;
        }
        arrayList.add(new h8c(this.U, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.b5));
        c4b c4bVar = this.r;
        if (c4bVar != null) {
            editTextBoldCursor = c4bVar.getSearchField();
        } else {
            editTextBoldCursor = null;
        }
        arrayList.add(new h8c(editTextBoldCursor, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.d5));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.bj));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.cj));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.hj));
        arrayList.add(new h8c(this.U, 393216, new Class[]{oma.class}, new String[]{"imageView"}, (Drawable[]) null, (g8c) null, d7c.Wi));
        arrayList.add(new h8c(this.U, 393216, new Class[]{oma.class}, new String[]{"imageView"}, (Drawable[]) null, (g8c) null, d7c.Zi));
        arrayList.add(new h8c(this.U, 393248, new Class[]{oma.class}, new String[]{"imageView"}, (Drawable[]) null, (g8c) null, d7c.Vi));
        arrayList.add(new h8c(this.U, 393248, new Class[]{oma.class}, new String[]{"imageView"}, (Drawable[]) null, (g8c) null, d7c.Yi));
        arrayList.add(new h8c(this.U, 196608, new Class[]{qq6.class}, new String[]{"frameLayout"}, (Drawable[]) null, (g8c) null, d7c.zi));
        return arrayList;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (mr2.h(getThemedColor(d7c.X5)) > 0.699999988079071d) {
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

    public final wp6 j0(TLRPC.Message message) {
        wp6 wp6Var;
        TLRPC.GeoPoint geoPoint = message.media.geo;
        double d = geoPoint.lat;
        double d2 = geoPoint._long;
        long F1 = qh7.F1(message.from_id);
        jv6 jv6Var = this.s0;
        wp6 wp6Var2 = (wp6) jv6Var.f(F1);
        if (wp6Var2 == null) {
            ?? obj = new Object();
            obj.b = message;
            if (message.from_id instanceof TLRPC.TL_peerUser) {
                obj.c = getMessagesController().b2(Long.valueOf(obj.b.from_id.user_id));
                obj.a = obj.b.from_id.user_id;
            } else {
                long E0 = qh7.E0(message);
                if (im3.D(E0)) {
                    obj.c = getMessagesController().b2(Long.valueOf(E0));
                } else {
                    obj.d = getMessagesController().O0(Long.valueOf(-E0));
                }
                obj.a = E0;
            }
            P0(obj);
            try {
                mo4 mo4Var = (mo4) ((jxe) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                oy6 oy6Var = (oy6) mo4Var.b;
                ((oy6) mo4Var.b).a = new LatLng(d, d2);
                Bitmap p0 = p0(obj);
                wp6Var = obj;
                if (p0 != null) {
                    oy6Var.d = kge.a(p0);
                    oy6Var.e = 0.5f;
                    oy6Var.f = 0.8010882f;
                    obj.e = this.I.a(mo4Var);
                    if (!lvc.D(obj.c)) {
                        mo4 mo4Var2 = (mo4) ((jxe) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                        ((oy6) mo4Var2.b).a = new LatLng(d, d2);
                        oy6 oy6Var2 = (oy6) mo4Var2.b;
                        oy6Var2.r = true;
                        oy6Var2.e = 0.5f;
                        oy6Var2.f = 0.5f;
                        oc5 a = this.I.a(mo4Var2);
                        obj.f = a;
                        int i = message.media.heading;
                        if (i != 0) {
                            a.c(i);
                            obj.f.a.a(kge.b(2131231660));
                            obj.g = true;
                        } else {
                            a.c(0.0f);
                            obj.f.a.a(kge.b(2131231659));
                            obj.g = false;
                        }
                    }
                    this.r0.add(obj);
                    jv6Var.k(obj.a, obj);
                    oq6 h = getLocationController().h(this.p0);
                    int i2 = (obj.a > getUserConfig().e() ? 1 : (obj.a == getUserConfig().e() ? 0 : -1));
                    wp6Var = obj;
                    wp6Var = obj;
                    if (i2 == 0 && h != null) {
                        int i3 = obj.b.id;
                        wp6Var = obj;
                        if (i3 == h.b) {
                            Location location = this.C0;
                            wp6Var = obj;
                            if (location != null) {
                                double latitude = location.getLatitude();
                                double longitude = this.C0.getLongitude();
                                ny6 ny6Var = obj.e.a;
                                LatLng latLng = new LatLng(latitude, longitude);
                                ny6Var.getClass();
                                try {
                                    u8g u8gVar = (u8g) ny6Var.a;
                                    Parcel R = u8gVar.R();
                                    a8e.b(R, latLng);
                                    u8gVar.V(R, 3);
                                    wp6Var = obj;
                                } catch (RemoteException e) {
                                    throw new RuntimeException(e);
                                }
                            }
                        }
                    }
                }
            } catch (Exception e2) {
                rk4.g(e2, true);
                wp6Var = obj;
            }
        } else {
            wp6Var2.b = message;
            ny6 ny6Var2 = wp6Var2.e.a;
            LatLng latLng2 = new LatLng(d, d2);
            ny6Var2.getClass();
            try {
                u8g u8gVar2 = (u8g) ny6Var2.a;
                Parcel R2 = u8gVar2.R();
                a8e.b(R2, latLng2);
                u8gVar2.V(R2, 3);
                int i4 = (this.t0 > wp6Var2.a ? 1 : (this.t0 == wp6Var2.a ? 0 : -1));
                wp6Var = wp6Var2;
                if (i4 == 0) {
                    this.I.b(((jxe) org.telegram.messenger.a.j()).newCameraUpdateLatLng(wp6Var2.e.a()));
                    wp6Var = wp6Var2;
                }
            } catch (RemoteException e3) {
                pod.k(e3);
                return null;
            }
        }
        ud9 ud9Var = this.R;
        if (ud9Var != null) {
            ud9Var.c(true);
        }
        Z0();
        return wp6Var;
    }

    public final void k0() {
        if (this.fragmentView != null && this.U != null) {
            x26 x26Var = this.mSystemInsets;
            int i = x26Var.b;
            int i2 = x26Var.d;
            FrameLayout frameLayout = this.a0;
            if (frameLayout != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
                int h = zi0.h(i) - cn.M(6.0f);
                if (layoutParams.topMargin != h) {
                    layoutParams.topMargin = h;
                    this.a0.requestLayout();
                }
            }
            this.U.setClipToPadding(false);
            this.U.setPadding(0, 0, 0, i2);
            un9 un9Var = this.V;
            if (un9Var != null) {
                un9Var.setClipToPadding(false);
                zi0.i(this.V, i, i2, a.getCurrentActionBarHeight(), 0);
            }
            if (this.fragmentView.getMeasuredHeight() > 0) {
                v0(false);
            }
        }
    }

    public final void l0(Canvas canvas, RectF rectF) {
        Canvas canvas2;
        xfa xfaVar;
        int i = d7c.b5;
        int themedColor = getThemedColor(i);
        Paint paint = this.j0;
        paint.setColor(themedColor);
        canvas.drawRect(rectF, paint);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        un9 un9Var = this.V;
        if (un9Var != null && un9Var.getVisibility() == 0) {
            un9 un9Var2 = this.V;
            un0.a(un9Var2, canvas, rectF, un9Var2, viewGroup);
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
            ew5 ew5Var = this.K;
            if (ew5Var != null) {
                xfaVar = (xfa) ((pq2) ew5Var).b;
            } else {
                xfaVar = null;
            }
            if (xfaVar != null && xfaVar.getParent() == this.S && xfaVar.getVisibility() == 0 && xfaVar.getAlpha() > 0.0f) {
                TextureView textureView = this.g0;
                RectF rectF2 = this.i0;
                if (textureView != null && textureView.isAttachedToWindow() && r4d.c(this.g0, this.S, rectF2)) {
                    if (xfaVar.getAlpha() < 1.0f) {
                        canvas.saveLayerAlpha(rectF2, (int) (xfaVar.getAlpha() * 255.0f));
                    } else {
                        canvas.save();
                    }
                    canvas.translate(rectF2.left, rectF2.top);
                    this.g0.draw(canvas);
                    canvas.restore();
                } else if (this.h0 != null) {
                    rectF2.set(xfaVar.getX(), xfaVar.getY(), xfaVar.getX() + xfaVar.getWidth(), xfaVar.getY() + xfaVar.getHeight());
                    this.h0.a(canvas, rectF2, xfaVar.getAlpha());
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
            int M = cn.M(22.0f) + a.getCurrentActionBarHeight() + this.mSystemInsets.b;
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
            ew ewVar = this.U;
            un0.a(ewVar, canvas2, rectF, ewVar, viewGroup);
            canvas2.restore();
        }
    }

    public final void m0() {
        int i;
        ho0 ho0Var = this.c0;
        if (ho0Var != null) {
            ho0Var.updateColors();
        }
        ew ewVar = this.U;
        if (ewVar != null) {
            ewVar.invalidate();
        }
        if (this.I != null) {
            if (cn.B(getThemedColor(d7c.X5)) < 0.721f) {
                i = 2131624104;
            } else {
                i = 0;
            }
            boolean z = this.l0;
            if (i != 0) {
                if (!z) {
                    this.l0 = true;
                    this.I.i(((jxe) org.telegram.messenger.a.j()).loadRawResourceStyle(org.telegram.messenger.a.b, i));
                    yi4 yi4Var = this.O;
                    if (yi4Var != null) {
                        yi4Var.F(-1);
                        this.O.A(553648127);
                    }
                }
            } else if (z) {
                this.l0 = false;
                this.I.i(null);
                yi4 yi4Var2 = this.O;
                if (yi4Var2 != null) {
                    yi4Var2.F(-16777216);
                    this.O.A(536870912);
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
                    int i = d7c.F5;
                    alertDialog$Builder.l(2131624140, 72, getThemedColor(i), null);
                    alertDialog$Builder.m(i, getResourceProvider());
                    alertDialog$Builder.a.X = uo6.M0(2131749189, null);
                    alertDialog$Builder.j(uo6.M0(2131751729, null), new jp6(this, (byte) 5));
                    alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                    showDialog(alertDialog$Builder.a);
                    return false;
                }
            } catch (Exception e) {
                rk4.g(e, true);
                return true;
            }
        }
        return true;
    }

    public final void o0(int i) {
        mnf pqdVar;
        if (this.I == null) {
            return;
        }
        List<lw5> asList = Arrays.asList(new lw5[]{new Object(), new Object()});
        aw5 onCreateCircleOptions = ((jxe) org.telegram.messenger.a.j()).onCreateCircleOptions();
        double latitude = this.C0.getLatitude();
        double longitude = this.C0.getLongitude();
        nm2 nm2Var = (nm2) ((ci3) onCreateCircleOptions).a;
        LatLng latLng = new LatLng(latitude, longitude);
        nm2Var.getClass();
        nm2Var.a = latLng;
        double d = i;
        nm2 nm2Var2 = (nm2) ((ci3) onCreateCircleOptions).a;
        nm2Var2.b = d;
        if (A0()) {
            nm2Var2.d = -1771658281;
            nm2Var2.e = 476488663;
        } else {
            nm2Var2.d = -1774024971;
            nm2Var2.e = 474121973;
        }
        ArrayList arrayList = new ArrayList();
        for (lw5 lw5Var : asList) {
            if (lw5Var instanceof kw5) {
                arrayList.add(new bb3(20.0f, (byte) 1));
            } else if (lw5Var instanceof jw5) {
                arrayList.add(new bb3(20.0f, (byte) 0));
            }
        }
        nm2Var2.r = arrayList;
        nm2Var2.c = 2.0f;
        pc5 pc5Var = this.I;
        at4 at4Var = pc5Var.a;
        at4Var.getClass();
        try {
            hxe hxeVar = (hxe) at4Var.b;
            Parcel R = hxeVar.R();
            a8e.b(R, nm2Var2);
            Parcel Q = hxeVar.Q(R, 35);
            IBinder readStrongBinder = Q.readStrongBinder();
            int i2 = djf.b;
            if (readStrongBinder == null) {
                pqdVar = 0;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.ICircleDelegate");
                if (queryLocalInterface instanceof mnf) {
                    pqdVar = (mnf) queryLocalInterface;
                } else {
                    pqdVar = new pqd(readStrongBinder, "com.google.android.gms.maps.model.internal.ICircleDelegate", (byte) 6);
                }
            }
            Q.recycle();
            lm2 lm2Var = new lm2(pqdVar);
            yi4 yi4Var = new yi4(pc5Var, lm2Var, false, (byte) 6);
            pc5Var.c.put(lm2Var, yi4Var);
            this.O = yi4Var;
        } catch (RemoteException e) {
            pod.k(e);
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        ud9 ud9Var = this.R;
        if (ud9Var != null) {
            if (z) {
                ud9Var.a();
                return false;
            }
        } else {
            ew5 ew5Var = this.K;
            if (ew5Var != null && ((GLSurfaceView) ((pq2) ew5Var).f) != null && !this.M) {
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
        getNotificationCenter().b(this, v28.s);
        v28.e().b(this, v28.E4);
        v28.e().b(this, v28.F4);
        v28.e().b(this, v28.M4);
        qh7 qh7Var = this.M0;
        if (qh7Var != null && qh7Var.O3()) {
            getNotificationCenter().b(this, 1);
            getNotificationCenter().b(this, v28.o0);
        }
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ux6 ux6Var = this.h0;
        if (ux6Var != null) {
            ux6Var.i = true;
            ux6Var.g = false;
            ux6Var.f();
            ux6Var.d = null;
            ux6Var.e = null;
            ux6Var.f = null;
        }
        v28.e().n(this, v28.E4);
        v28.e().n(this, v28.F4);
        v28.e().n(this, v28.M4);
        getNotificationCenter().n(this, v28.s);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, v28.o0);
        U0();
        if (this.J0 != null) {
            try {
                ((z63) org.telegram.messenger.a.i()).removeLocationUpdates(this.J0);
            } catch (Exception e) {
                rk4.g(e, true);
            }
        }
        this.F0 = null;
        this.G0 = null;
        try {
            ew5 ew5Var = this.K;
            if (ew5Var != null) {
                ((pq2) ew5Var).y();
            }
        } catch (Exception e2) {
            rk4.g(e2, true);
        }
        UndoView undoView = this.x[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        rp6 rp6Var = this.T;
        if (rp6Var != null) {
            rp6Var.F();
        }
        c82 c82Var = this.W;
        if (c82Var != null) {
            c82Var.F();
        }
        kp6 kp6Var = this.T0;
        if (kp6Var != null) {
            cn.r(kp6Var);
            this.T0 = null;
        }
        ArrayList arrayList = this.r0;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            wp6 wp6Var = (wp6) arrayList.get(i);
            ImageReceiver imageReceiver = wp6Var.h;
            if (imageReceiver != null) {
                imageReceiver.J();
                wp6Var.h = null;
            }
        }
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        k0();
    }

    @Override
    public final void onLowMemory() {
        xg8 xg8Var;
        super.onLowMemory();
        ew5 ew5Var = this.K;
        if (ew5Var != null && this.A0 && (xg8Var = (xg8) ((ov2) ((xfa) ((pq2) ew5Var).b).b).a) != null) {
            try {
                onf onfVar = (onf) xg8Var.c;
                onfVar.V(onfVar.R(), 6);
            } catch (RemoteException e) {
                pod.k(e);
            }
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        ew5 ew5Var = this.K;
        if (ew5Var != null && this.A0) {
            try {
                ((pq2) ew5Var).A();
            } catch (Exception e) {
                rk4.g(e, true);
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
                ((z63) org.telegram.messenger.a.i()).removeLocationUpdates(this.J0);
            } catch (Exception e2) {
                rk4.g(e2, true);
            }
        }
        X0();
    }

    @Override
    public final void onResume() {
        Activity parentActivity;
        super.onResume();
        cn.Z2(getParentActivity(), this.classGuid);
        cn.C2(getParentActivity(), this.classGuid);
        ew5 ew5Var = this.K;
        if (ew5Var != null && this.A0) {
            try {
                ((pq2) ew5Var).B();
            } catch (Throwable th) {
                rk4.g(th, true);
            }
        }
        this.B0 = true;
        S0();
        T0();
        L0();
        v0(true);
        if (q0()) {
            this.w0 = false;
        } else if (this.w0 && (parentActivity = getParentActivity()) != null) {
            this.w0 = false;
            if (parentActivity.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                parentActivity.requestPermissions(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, 2);
            }
        }
        kp6 kp6Var = this.T0;
        if (kp6Var != null) {
            cn.r(kp6Var);
            cn.h3(this.T0, 5000L);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            m0();
        } catch (Exception e) {
            rk4.g(e, true);
        }
        try {
            c4b c4bVar = this.r;
            if (c4bVar != null && c4bVar.getSearchField() != null) {
                this.r.getSearchField().setCursorColor(getThemedColor(d7c.d5));
            }
        } catch (Exception e2) {
            rk4.g(e2, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && !z2) {
            try {
                if (((xfa) ((pq2) this.K).b).getParent() instanceof ViewGroup) {
                    ((ViewGroup) ((xfa) ((pq2) this.K).b).getParent()).removeView((xfa) ((pq2) this.K).b);
                }
            } catch (Exception unused) {
            }
            b6 b6Var = this.S;
            if (b6Var != null) {
                b6Var.addView((xfa) ((pq2) this.K).b, 0, eff.e(-1, x0(), 51));
                V0(false);
                G0();
                L0();
                return;
            }
            View view = this.fragmentView;
            if (view != null) {
                ((FrameLayout) view).addView((xfa) ((pq2) this.K).b, 0, eff.e(-1, -1, 51));
            }
        }
    }

    public final Bitmap p0(wp6 wp6Var) {
        Bitmap bitmap;
        Bitmap bitmap2 = null;
        try {
            Bitmap createBitmap = Bitmap.createBitmap(cn.M(62.0f), cn.M(85.0f), Bitmap.Config.ARGB_8888);
            try {
                createBitmap.eraseColor(0);
                Canvas canvas = new Canvas(createBitmap);
                Drawable drawable = org.telegram.messenger.a.b.getResources().getDrawable(2131231661);
                drawable.setBounds(0, 0, cn.M(62.0f), cn.M(85.0f));
                drawable.draw(canvas);
                Paint paint = new Paint(1);
                RectF rectF = new RectF();
                canvas.save();
                canvas.save();
                le0 le0Var = new le0((z6c) null);
                TLRPC.User user = wp6Var.c;
                if (user != null) {
                    le0Var.q(user);
                } else {
                    TLRPC.Chat chat = wp6Var.d;
                    if (chat != null) {
                        le0Var.p(chat);
                    }
                }
                canvas.translate(cn.M(6.0f), cn.M(6.0f));
                le0Var.setBounds(0, 0, cn.M(50.0f), cn.M(50.0f));
                le0Var.draw(canvas);
                canvas.restore();
                ImageReceiver imageReceiver = wp6Var.h;
                if (imageReceiver != null && imageReceiver.B()) {
                    bitmap = wp6Var.h.m();
                } else {
                    bitmap = null;
                }
                if (bitmap != null && !bitmap.isRecycled()) {
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                    Matrix matrix = new Matrix();
                    float M = cn.M(50.0f) / bitmap.getWidth();
                    matrix.postScale(M, M);
                    matrix.postTranslate(cn.M(6.0f), cn.M(6.0f));
                    paint.setShader(bitmapShader);
                    bitmapShader.setLocalMatrix(matrix);
                    rectF.set(cn.M(6.0f), cn.M(6.0f), cn.M(56.0f), cn.M(56.0f));
                    canvas.drawRoundRect(rectF, cn.M(25.0f), cn.M(25.0f), paint);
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
                rk4.g(th, true);
                return bitmap2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public boolean q0() {
        return this instanceof dx1;
    }

    public final void r0(ArrayList arrayList) {
        cw5 cw5Var;
        if (this.q0) {
            cw5Var = ((jxe) org.telegram.messenger.a.j()).onCreateLatLngBoundsBuilder();
        } else {
            cw5Var = null;
        }
        int currentTime = getConnectionsManager().getCurrentTime();
        for (int i = 0; i < arrayList.size(); i++) {
            TLRPC.Message message = (TLRPC.Message) arrayList.get(i);
            int i2 = message.date;
            TLRPC.MessageMedia messageMedia = message.media;
            int i3 = messageMedia.period;
            if (i2 + i3 > currentTime || i3 == Integer.MAX_VALUE) {
                if (cw5Var != null) {
                    TLRPC.GeoPoint geoPoint = messageMedia.geo;
                    ((sp4) cw5Var).C(new hw5(geoPoint.lat, geoPoint._long));
                }
                j0(message);
                if (this.c.getVisibility() != 8 && qh7.F1(message.from_id) != getUserConfig().e()) {
                    this.c.setVisibility(0);
                    this.H = true;
                    this.c.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(180L).setListener(new qo4(this, (byte) 23)).start();
                }
            }
        }
        if (cw5Var != null) {
            if (this.q0) {
                this.U.C0(0, cn.M(99.0f), null);
            }
            this.q0 = false;
            this.T.N(this.r0);
            if (this.M0.O3()) {
                try {
                    sp4 sp4Var = (sp4) cw5Var;
                    hw5 a = sp4Var.v().a();
                    hw5 H0 = H0(a, 100.0d, 100.0d);
                    sp4Var.C(H0(a, -100.0d, -100.0d));
                    sp4Var.C(H0);
                    nc5 v = sp4Var.v();
                    if (arrayList.size() > 1) {
                        try {
                            zv5 newCameraUpdateLatLngBounds = ((jxe) org.telegram.messenger.a.j()).newCameraUpdateLatLngBounds(v, cn.M(113.0f));
                            this.J = newCameraUpdateLatLngBounds;
                            this.I.h(newCameraUpdateLatLngBounds);
                            this.J = null;
                        } catch (Exception e) {
                            rk4.g(e, true);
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
                wp6 wp6Var = (wp6) arrayList2.get(i3);
                oc5 oc5Var = wp6Var.e;
                if (oc5Var != null && (message = wp6Var.b) != null && (messageMedia = message.media) != null && ((i2 = messageMedia.period) == Integer.MAX_VALUE || message.date + i2 > i)) {
                    arrayList.add(oc5Var.a());
                }
            }
            if (this.s0.f(getUserConfig().e()) != null) {
                z = true;
            } else {
                z = false;
            }
            Location location = this.C0;
            if (location != null && !z) {
                arrayList.add(new hw5(location.getLatitude(), this.C0.getLongitude()));
            }
            if (arrayList.size() >= 2) {
                try {
                    cw5 onCreateLatLngBoundsBuilder = ((jxe) org.telegram.messenger.a.j()).onCreateLatLngBoundsBuilder();
                    int size2 = arrayList.size();
                    double d = -1.7976931348623157E308d;
                    int i4 = 0;
                    double d2 = Double.MAX_VALUE;
                    double d3 = Double.MAX_VALUE;
                    double d4 = -1.7976931348623157E308d;
                    while (i4 < size2) {
                        hw5 hw5Var = (hw5) arrayList.get(i4);
                        z2 = z4;
                        try {
                            ((sp4) onCreateLatLngBoundsBuilder).C(hw5Var);
                            int i5 = size2;
                            z3 = true;
                            try {
                                double d5 = hw5Var.a;
                                if (d5 < d2) {
                                    d2 = d5;
                                }
                                if (d5 > d) {
                                    d = d5;
                                }
                                double d6 = hw5Var.b;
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
                                rk4.g(e, z3);
                                return z2;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            z3 = true;
                            rk4.g(e, z3);
                            return z2;
                        }
                    }
                    z2 = z4;
                    z3 = true;
                    double d7 = (d2 + d) / 2.0d;
                    double d8 = (d3 + d4) / 2.0d;
                    double radians = Math.toRadians(d4 - d3) * 6366198.0d * Math.cos(Math.toRadians(d7));
                    if (Math.toRadians(d - d2) * 6366198.0d < 30.0d || radians < 30.0d) {
                        sp4 sp4Var = (sp4) onCreateLatLngBoundsBuilder;
                        sp4Var.C(new hw5(1.3499999414033853E-4d + d7, d8 + Math.toDegrees(15.0d / (Math.cos(Math.toRadians(d7)) * 6366198.0d))));
                        sp4Var.C(new hw5(d7 - 1.3499999414033853E-4d, d8 + Math.toDegrees((-15.0d) / (Math.cos(Math.toRadians(d7)) * 6366198.0d))));
                    }
                    this.I.c(((jxe) org.telegram.messenger.a.j()).newCameraUpdateLatLngBounds(((sp4) onCreateLatLngBoundsBuilder).v(), cn.M(60.0f)));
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
                    this.R0 = jz6.z(66.0f, measuredHeight, i2);
                } else if (b == 2) {
                    this.R0 = jz6.z(73.0f, measuredHeight, i2);
                } else {
                    this.R0 = jz6.z(66.0f, measuredHeight, i2);
                }
                up6 up6Var = this.U0;
                if (up6Var != null && up6Var.X(8) > 0) {
                    this.R0 -= cn.M(200.0f);
                }
                this.f0 = cn.M(100.0f) + (measuredHeight - this.R0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.S.getLayoutParams();
                layoutParams.height = cn.M(29.0f) + this.R0;
                this.S.setLayoutParams(layoutParams);
                this.T.P(this.R0);
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ((xfa) ((pq2) this.K).b).getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = x0();
                    pc5 pc5Var = this.I;
                    if (pc5Var != null) {
                        pc5Var.n(cn.M(70.0f), 0, cn.M(70.0f), w0());
                    }
                    ((xfa) ((pq2) this.K).b).setLayoutParams(layoutParams2);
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
                    this.Y.g1(0, -cn.M(i));
                    V0(false);
                    this.U.post(new iz1(this, i, (byte) 3));
                    return;
                }
                V0(false);
            }
        }
    }

    public final int w0() {
        return cn.M(10.0f) + this.k0 + this.f0;
    }

    public final int x0() {
        return cn.M(10.0f) + this.R0 + this.f0;
    }

    public final boolean y0() {
        ArrayList arrayList = (ArrayList) getLocationController().c.f(qh7.E0(this.M0.k));
        if (arrayList != null && arrayList.isEmpty()) {
            r0(arrayList);
        } else {
            arrayList = null;
        }
        if (im3.y(this.p0)) {
            TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(-this.p0));
            if (fh2.T(O0) && !O0.megagroup) {
                return false;
            }
        }
        TLMethod_messages_getRecentLocations tLMethod_messages_getRecentLocations = new TLMethod_messages_getRecentLocations();
        long E0 = qh7.E0(this.M0.k);
        tLMethod_messages_getRecentLocations.peer = getMessagesController().n1(E0);
        tLMethod_messages_getRecentLocations.limit = 100;
        getConnectionsManager().sendRequest(tLMethod_messages_getRecentLocations, new vz2(this, E0, (byte) 1));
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
