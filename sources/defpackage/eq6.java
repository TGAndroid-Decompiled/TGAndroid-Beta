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
public class eq6 extends e implements f38 {
    public boolean A0;
    public boolean B0;
    public Location C0;
    public Location D0;
    public int E0;
    public ju2 F0;
    public rc5 G0;
    public boolean H;
    public boolean H0;
    public sc5 I;
    public bw5 I0;
    public dw5 J;
    public mp6 J0;
    public iw5 K;
    public TLRPC.TL_channelLocation K0;
    public dw5 L;
    public TLRPC.TL_channelLocation L0;
    public boolean M;
    public fi7 M0;
    public float N;
    public boolean N0;
    public aj4 O;
    public boolean O0;
    public double P;
    public aq6 P0;
    public boolean Q;
    public final byte Q0;
    public te9 R;
    public int R0;
    public b6 S;
    public yp6 S0;
    public up6 T;
    public np6 T0;
    public ew U;
    public xp6 U0;
    public uo9 V;
    public vh5 V0;
    public e82 W;
    public TL_stories.MediaArea W0;
    public View X;
    public boolean X0;
    public di6 Y;
    public boolean Y0;
    public c5b Z;
    public Boolean Z0;
    public ImageView a;
    public FrameLayout a0;
    public TextView b;
    public FrameLayout b0;
    public ImageView c;
    public io0 c0;
    public c5b d;
    public final RectF d0;
    public LinearLayout e;
    public int e0;
    public ImageView f;
    public int f0;
    public TextureView g0;
    public TextView h;
    public cy6 h0;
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
    public c5b r;
    public final ArrayList r0;
    public ws5 s;
    public final mv6 s0;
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

    public eq6(int i) {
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
        this.s0 = new mv6();
        this.t0 = -1L;
        this.w0 = true;
        this.R0 = (cn.q.x - a.getCurrentActionBarHeight()) - cn.M(66.0f);
        this.Y0 = true;
        this.Q0 = i;
        cn.b0();
    }

    public static lw5 H0(lw5 lw5Var, double d, double d2) {
        double d3 = lw5Var.a;
        return new lw5(d3 + Math.toDegrees(d / 6366198.0d), lw5Var.b + Math.toDegrees(d2 / (Math.cos(Math.toRadians(d3)) * 6366198.0d)));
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
        if ((getResourceProvider() == null && l8c.I.o()) || cn.B(getThemedColor(l8c.X5)) < 0.721f) {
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
            sc5 sc5Var = this.I;
            if (equals) {
                e = sc5Var.e();
                f = 4.0f;
            } else {
                e = sc5Var.e();
                f = 9.0f;
            }
            float f2 = e - f;
            sc5 sc5Var2 = this.I;
            IMapsProvider j = org.telegram.messenger.a.j();
            TLRPC.GeoPoint geoPoint = H.geo;
            sc5Var2.b(((sye) j).newCameraUpdateLatLngZoom(new lw5(geoPoint.lat, geoPoint._long), f2));
            Location location = this.D0;
            if (location != null) {
                location.setLatitude(H.geo.lat);
                this.D0.setLongitude(H.geo._long);
            }
            this.T.L(this.D0);
        }
    }

    public final void C0() {
        np6 np6Var;
        getLocationController().j(this.p0);
        if (!this.isPaused && (np6Var = this.T0) != null) {
            cn.h3(np6Var, 5000L);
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
            rq6 h = getLocationController().h(this.p0);
            if (h != null) {
                TLMethod_messages_editMessage tLMethod_messages_editMessage = new TLMethod_messages_editMessage();
                tLMethod_messages_editMessage.peer = getMessagesController().m1(h.a);
                tLMethod_messages_editMessage.id = h.b;
                TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
                tLMethod_messages_editMessage.media = tL_inputMediaGeoLive;
                tL_inputMediaGeoLive.stopped = false;
                tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPoint();
                Location location = sq6.f(this.currentAccount).s;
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
                inputMedia.heading = sq6.e(location);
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
                fi7 fi7Var = h.h;
                if (fi7Var != null && (message = fi7Var.k) != null && (messageMedia = message.media) != null) {
                    messageMedia.period = i2;
                    getMessagesStorage().v1(h.h.k, null, null, true);
                }
                getConnectionsManager().sendRequest(tLMethod_messages_editMessage, null);
                j38.e().k(j38.M4, new Object[0]);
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
        SharedPreferences f1;
        int i;
        ImageView imageView = this.c;
        if (imageView != null && imageView.getVisibility() == 0 && !this.H && (i = (f1 = pq7.f1()).getInt("proximityhint", 0)) < 3) {
            f1.edit().putInt("proximityhint", i + 1).commit();
            if (km3.D(this.p0)) {
                this.s.v(xo6.a0("ProximityTooltioUser", null, 2131746173, uwc.k(getMessagesController().a2(Long.valueOf(this.p0)), true)));
            } else {
                this.s.v(xo6.M0(2131746174, null));
            }
            this.s.y();
        }
    }

    public final boolean I0() {
        GLSurfaceView gLSurfaceView;
        iw5 iw5Var = this.K;
        if (iw5Var != null && (gLSurfaceView = (GLSurfaceView) ((rq2) iw5Var).f) != null && !this.M) {
            gLSurfaceView.queueEvent(new pc6(this, gLSurfaceView, (byte) 23));
            return true;
        }
        return false;
    }

    public final void J0(zp6 zp6Var) {
        double d;
        double d2;
        TLRPC.Message message;
        if (zp6Var != null && (message = zp6Var.b) != null) {
            TLRPC.GeoPoint geoPoint = message.media.geo;
            d = geoPoint.lat;
            d2 = geoPoint._long;
        } else {
            fi7 fi7Var = this.M0;
            if (fi7Var != null) {
                TLRPC.GeoPoint geoPoint2 = fi7Var.k.media.geo;
                d = geoPoint2.lat;
                d2 = geoPoint2._long;
            } else {
                TLRPC.GeoPoint geoPoint3 = this.K0.geo_point;
                d = geoPoint3.lat;
                d2 = geoPoint3._long;
            }
        }
        boolean z = g41.a;
        org.telegram.messenger.a.q();
        if (this.C0 != null) {
            try {
                getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(Locale.US, "http://maps.google.com/maps?saddr=%f,%f&daddr=%f,%f", Double.valueOf(this.C0.getLatitude()), Double.valueOf(this.C0.getLongitude()), Double.valueOf(d), Double.valueOf(d2)))));
                return;
            } catch (Exception e) {
                tk4.g(e, true);
                return;
            }
        }
        try {
            getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(Locale.US, "http://maps.google.com/maps?saddr=&daddr=%f,%f", Double.valueOf(d), Double.valueOf(d2)))));
        } catch (Exception e2) {
            tk4.g(e2, true);
        }
    }

    public final void K0(final boolean z) {
        final TLRPC.User user;
        if (this.P0 != null && !q0() && getParentActivity() != null && this.C0 != null && n0()) {
            if (km3.D(this.p0)) {
                user = getMessagesController().a2(Long.valueOf(this.p0));
            } else {
                user = null;
            }
            showDialog(el.B(getParentActivity(), z, user, new xs7() {
                @Override
                public final void a(int i) {
                    boolean z2 = z;
                    eq6.this.E0(i, user, z2);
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
                wga wgaVar = (wga) ((rq2) this.K).b;
                TextureView textureView2 = (TextureView) s0(wgaVar, TextureView.class);
                this.g0 = textureView2;
                cy6 cy6Var = this.h0;
                if (textureView2 == null) {
                    surfaceView2 = (SurfaceView) s0(wgaVar, SurfaceView.class);
                } else {
                    surfaceView2 = null;
                }
                if (cy6Var.d != surfaceView2) {
                    cy6Var.d = surfaceView2;
                    cy6Var.c();
                }
                TextureView textureView3 = this.g0;
                if (textureView3 != null) {
                    TextureView.SurfaceTextureListener surfaceTextureListener = textureView3.getSurfaceTextureListener();
                    if (!(surfaceTextureListener instanceof bq6)) {
                        this.g0.setSurfaceTextureListener(new bq6(this, surfaceTextureListener));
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
            if (!(surfaceTextureListener2 instanceof bq6)) {
                this.g0.setSurfaceTextureListener(new bq6(this, surfaceTextureListener2));
            }
        }
    }

    public final void M0(Location location) {
        if (location == null) {
            return;
        }
        this.C0 = new Location(location);
        zp6 zp6Var = (zp6) this.s0.f(getUserConfig().e());
        rq6 h = getLocationController().h(this.p0);
        if (zp6Var != null && h != null && zp6Var.b.id == h.b) {
            lw5 lw5Var = new lw5(location.getLatitude(), location.getLongitude());
            zp6Var.e.b(lw5Var);
            rc5 rc5Var = zp6Var.f;
            if (rc5Var != null) {
                rc5Var.b(lw5Var);
            }
            if (this.t0 == zp6Var.a) {
                this.I.b(((sye) org.telegram.messenger.a.j()).newCameraUpdateLatLng(zp6Var.e.a()));
            }
        }
        if (this.M0 == null && this.K0 == null && this.I != null) {
            lw5 lw5Var2 = new lw5(location.getLatitude(), location.getLongitude());
            up6 up6Var = this.T;
            if (up6Var != null) {
                up6Var.M(this.C0);
            }
            if (!this.N0) {
                this.D0 = new Location(location);
                if (this.O0) {
                    this.I.b(((sye) org.telegram.messenger.a.j()).newCameraUpdateLatLng(lw5Var2));
                } else {
                    this.O0 = true;
                    this.I.h(((sye) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(lw5Var2, this.I.e() - 4.0f));
                }
            }
        } else {
            this.T.M(this.C0);
        }
        te9 te9Var = this.R;
        if (te9Var != null) {
            te9Var.c(true);
        }
        aj4 aj4Var = this.O;
        if (aj4Var != null) {
            double latitude = this.C0.getLatitude();
            double longitude = this.C0.getLongitude();
            nm2 nm2Var = (nm2) aj4Var.b;
            LatLng latLng = new LatLng(latitude, longitude);
            nm2Var.getClass();
            try {
                cff cffVar = (cff) nm2Var.a;
                Parcel R = cffVar.R();
                j9e.b(R, latLng);
                cffVar.V(R, 3);
            } catch (RemoteException e) {
                uod.k(e);
                return;
            }
        }
        ju2 ju2Var = this.F0;
        if (ju2Var != null) {
            ju2Var.a(this.C0);
        }
        Y0(true);
        Z0();
    }

    public final void N0(View view) {
        io0 c = getBaseSimpleGlass().c.c(view, null, false);
        c.q(fie.m(getResourceProvider()));
        c.s(cn.M(23.0f));
        c.r(cn.M(6.0f));
        view.setBackground(c);
        anf.a(view);
    }

    public final void O0(fi7 fi7Var) {
        this.M0 = fi7Var;
        this.p0 = fi7.E0(fi7Var.k);
    }

    public final void P0(zp6 zp6Var) {
        if (zp6Var.h == null) {
            TLRPC.User user = zp6Var.c;
            TLRPC.Chat chat = zp6Var.d;
            if (user == null && chat == 0) {
                return;
            }
            le0 le0Var = new le0((h8c) null);
            if (user != null) {
                le0Var.q(user);
            } else {
                le0Var.p(chat);
            }
            ImageReceiver imageReceiver = new ImageReceiver(null);
            imageReceiver.d = this.currentAccount;
            imageReceiver.k1 = new x44(this, zp6Var, (byte) 22);
            imageReceiver.H();
            if (user == null) {
                user = chat;
            }
            imageReceiver.T(user, le0Var, null);
            zp6Var.h = imageReceiver;
        }
    }

    public final void Q0(int i, int i2, TLRPC.User user) {
        TLRPC.TL_messageMediaGeoLive tL_messageMediaGeoLive = new TLRPC.TL_messageMediaGeoLive();
        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
        tL_messageMediaGeoLive.geo = tL_geoPoint;
        tL_geoPoint.lat = cn.c0(this.C0.getLatitude());
        tL_messageMediaGeoLive.geo._long = cn.c0(this.C0.getLongitude());
        tL_messageMediaGeoLive.heading = sq6.e(this.C0);
        int i3 = tL_messageMediaGeoLive.flags;
        tL_messageMediaGeoLive.period = i;
        tL_messageMediaGeoLive.proximity_notification_radius = i2;
        tL_messageMediaGeoLive.flags = i3 | 9;
        this.P0.b(tL_messageMediaGeoLive, this.Q0, true, 0, 0L);
        if (i2 > 0) {
            this.R.P = true;
            this.c.setImageResource(2131232226);
            te9 te9Var = this.R;
            if (te9Var != null) {
                te9Var.a();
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
        scaleX.scaleY(f4).setInterpolator(m93.h).setDuration(420L).withEndAction(new gwc((byte) 24, this, z)).start();
    }

    public final void S0() {
        if (this.I != null && this.B0) {
            ju2 ju2Var = this.F0;
            if (ju2Var == null) {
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
                        ju2Var = new ju2(new mp6(this, (byte) 3));
                        this.F0 = ju2Var;
                    } else {
                        return;
                    }
                } catch (Exception e) {
                    tk4.g(e, true);
                    return;
                }
            }
            ju2Var.a(this.C0);
            ju2 ju2Var2 = this.F0;
            if (!ju2Var2.f) {
                try {
                    if (ju2Var2.b == null) {
                        SensorManager sensorManager2 = (SensorManager) org.telegram.messenger.a.b.getSystemService("sensor");
                        ju2Var2.b = sensorManager2;
                        if (sensorManager2 != null) {
                            Sensor defaultSensor = sensorManager2.getDefaultSensor(11);
                            ju2Var2.c = defaultSensor;
                            if (defaultSensor == null) {
                                ju2Var2.d = ju2Var2.b.getDefaultSensor(1);
                                ju2Var2.e = ju2Var2.b.getDefaultSensor(2);
                            }
                        } else {
                            return;
                        }
                    }
                    Sensor sensor = ju2Var2.c;
                    if (sensor != null) {
                        ju2Var2.b.registerListener(ju2Var2, sensor, 1);
                    } else {
                        Sensor sensor2 = ju2Var2.d;
                        if (sensor2 != null && ju2Var2.e != null) {
                            ju2Var2.b.registerListener(ju2Var2, sensor2, 1);
                            ju2Var2.b.registerListener(ju2Var2, ju2Var2.e, 1);
                        } else {
                            return;
                        }
                    }
                    ju2Var2.f = true;
                    ju2Var2.L = 0L;
                } catch (Exception e2) {
                    tk4.g(e2, true);
                }
            }
        }
    }

    public final void T0() {
        if (this.B0 && !this.n0) {
            if (this.J0 == null) {
                bw5 onCreateLocationRequest = ((b73) org.telegram.messenger.a.i()).onCreateLocationRequest();
                this.I0 = onCreateLocationRequest;
                ((oc5) onCreateLocationRequest).c();
                ((oc5) this.I0).b();
                ((oc5) this.I0).a();
                this.J0 = new mp6(this, (byte) 2);
            }
            try {
                ((b73) org.telegram.messenger.a.i()).requestLocationUpdates(this.I0, this.J0);
            } catch (Exception e) {
                tk4.g(e, true);
            }
        }
    }

    public final void U0() {
        ju2 ju2Var = this.F0;
        if (ju2Var != null && ju2Var.f) {
            ju2Var.f = false;
            ju2Var.x = false;
            try {
                ju2Var.b.unregisterListener(ju2Var);
            } catch (Exception e) {
                tk4.g(e, true);
            }
        }
    }

    public final void V0(boolean z) {
        int i;
        int i2;
        FrameLayout.LayoutParams layoutParams;
        int i3;
        vp9 N = this.U.N(0);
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
            iw5 iw5Var = this.K;
            int i4 = 4;
            if (i2 <= 0) {
                if (((wga) ((rq2) iw5Var).b).getVisibility() == 0) {
                    ((wga) ((rq2) this.K).b).setVisibility(4);
                    this.S.setVisibility(4);
                }
            } else if (((wga) ((rq2) iw5Var).b).getVisibility() == 4) {
                ((wga) ((rq2) this.K).b).setVisibility(0);
                this.S.setVisibility(0);
            }
            this.S.setTranslationY(Math.min(0, i));
            int i5 = -i;
            ((wga) ((rq2) this.K).b).setTranslationY(Math.max(0, i5 / 2));
            FrameLayout frameLayout = this.a0;
            float f = 48.0f;
            if (frameLayout != null) {
                frameLayout.setTranslationY(-Math.min(0, i));
                float l = Utilities.l((yz6.y(53.0f, i2 - this.k0, cn.M(46.0f) + zi0.h(this.mSystemInsets.b)) - cn.M(7.0f)) / cn.M(48.0f));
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
            if (!z && (layoutParams = (FrameLayout.LayoutParams) ((wga) ((rq2) this.K).b).getLayoutParams()) != null && layoutParams.height != x0()) {
                layoutParams.height = x0();
                sc5 sc5Var = this.I;
                if (sc5Var != null) {
                    sc5Var.n(cn.M(70.0f), 0, cn.M(70.0f), w0());
                }
                ((wga) ((rq2) this.K).b).setLayoutParams(layoutParams);
            }
        }
    }

    public final void W0() {
        if (this.x0) {
            boolean z = this.z0;
            uo9 uo9Var = this.V;
            if (z) {
                uo9Var.setEmptyView(null);
                this.e.setVisibility(8);
                this.V.setVisibility(8);
                return;
            }
            uo9Var.setEmptyView(this.e);
            return;
        }
        this.e.setVisibility(8);
    }

    public final void X0() {
        iw5 iw5Var;
        boolean z;
        b6 b6Var;
        cy6 cy6Var = this.h0;
        if (cy6Var != null && (iw5Var = this.K) != null) {
            wga wgaVar = (wga) ((rq2) iw5Var).b;
            if (this.g0 == null && this.B0 && !isFinishing() && (b6Var = this.S) != null && b6Var.getVisibility() == 0 && wgaVar.getParent() != null && wgaVar.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (cy6Var.g != z) {
                cy6Var.g = z;
                if (z) {
                    cy6Var.c();
                } else {
                    cy6Var.f();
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
            ju2 ju2Var = this.F0;
            if (ju2Var != null && ju2Var.K) {
                z2 = true;
            } else {
                z2 = false;
            }
            try {
                rc5 rc5Var = this.G0;
                int i2 = 2131231659;
                if (rc5Var == null) {
                    oo4 oo4Var = (oo4) ((sye) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                    ((dz6) oo4Var.b).a = new LatLng(this.C0.getLatitude(), this.C0.getLongitude());
                    dz6 dz6Var = (dz6) oo4Var.b;
                    dz6Var.r = true;
                    dz6Var.e = 0.5f;
                    dz6Var.f = 0.5f;
                    if (z2) {
                        i = 2131231660;
                    } else {
                        i = 2131231659;
                    }
                    dz6Var.d = phe.b(i);
                    this.G0 = this.I.a(oo4Var);
                    this.H0 = z2;
                } else if (z) {
                    double latitude = location.getLatitude();
                    double longitude = this.C0.getLongitude();
                    cz6 cz6Var = rc5Var.a;
                    LatLng latLng = new LatLng(latitude, longitude);
                    cz6Var.getClass();
                    try {
                        dag dagVar = (dag) cz6Var.a;
                        Parcel R = dagVar.R();
                        j9e.b(R, latLng);
                        dagVar.V(R, 3);
                    } catch (RemoteException e) {
                        throw new RuntimeException(e);
                    }
                }
                rc5 rc5Var2 = this.G0;
                if (rc5Var2 != null) {
                    if (z2 != this.H0) {
                        if (z2) {
                            i2 = 2131231660;
                        }
                        rc5Var2.a.a(phe.b(i2));
                        this.H0 = z2;
                    }
                    rc5 rc5Var3 = this.G0;
                    if (z2) {
                        f = this.F0.J;
                    } else {
                        f = 0.0f;
                    }
                    rc5Var3.c(f);
                }
            } catch (Exception e2) {
                tk4.g(e2, true);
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
            TLRPC.Message message = ((zp6) arrayList.get(i4)).b;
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
        hashSet.add(Integer.valueOf(l8c.u6));
        hashSet.add(Integer.valueOf(l8c.A6));
        hashSet.add(Integer.valueOf(l8c.h5));
        hashSet.add(Integer.valueOf(l8c.U6));
        hashSet.add(Integer.valueOf(l8c.V6));
        hashSet.add(Integer.valueOf(l8c.Bi));
        hashSet.add(Integer.valueOf(l8c.Xi));
        hashSet.add(Integer.valueOf(l8c.aj));
        hashSet.add(Integer.valueOf(l8c.O7));
        hashSet.add(Integer.valueOf(l8c.N7));
        hashSet.add(Integer.valueOf(l8c.M7));
        hashSet.add(Integer.valueOf(l8c.L7));
        hashSet.add(Integer.valueOf(l8c.K7));
        hashSet.add(Integer.valueOf(l8c.J7));
        hashSet.add(Integer.valueOf(l8c.I7));
        hashSet.add(Integer.valueOf(l8c.D7));
        hashSet.add(Integer.valueOf(l8c.X6));
        hashSet.add(Integer.valueOf(l8c.c6));
        hashSet.add(Integer.valueOf(l8c.qj));
        hashSet.add(Integer.valueOf(l8c.oj));
        hashSet.add(Integer.valueOf(l8c.pj));
    }

    @Override
    public final android.view.View createView(android.content.Context r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eq6.createView(android.content.Context):android.view.View");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        up6 up6Var;
        long E0;
        up6 up6Var2;
        if (i == j38.s) {
            removeSelfFromStack(true);
            return;
        }
        if (i == j38.E4) {
            this.n0 = false;
            up6 up6Var3 = this.T;
            if (up6Var3 != null) {
                up6Var3.O(false, false);
            }
            T0();
        } else if (i == j38.F4) {
            this.n0 = true;
            up6 up6Var4 = this.T;
            if (up6Var4 != null) {
                up6Var4.O(true, false);
            }
        } else if (i == j38.M4) {
            up6 up6Var5 = this.T;
            if (up6Var5 != null) {
                up6Var5.f();
            }
            Z0();
        } else if (i == 1) {
            if (!((Boolean) objArr[2]).booleanValue() && ((Long) objArr[0]).longValue() == this.p0 && this.M0 != null) {
                ArrayList arrayList = (ArrayList) objArr[1];
                boolean z = false;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    fi7 fi7Var = (fi7) arrayList.get(i3);
                    boolean O3 = fi7Var.O3();
                    TLRPC.Message message = fi7Var.k;
                    if (O3) {
                        j0(message);
                        z = true;
                    } else if ((message.action instanceof TLRPC.TL_messageActionGeoProximityReached) && km3.D(fi7.E0(message))) {
                        this.c.setImageResource(2131232225);
                        aj4 aj4Var = this.O;
                        if (aj4Var != null) {
                            aj4Var.z();
                            this.O = null;
                        }
                    }
                }
                if (z && (up6Var2 = this.T) != null) {
                    up6Var2.N(this.r0);
                }
            }
        } else if (i == j38.o0) {
            long longValue = ((Long) objArr[0]).longValue();
            if (longValue == this.p0 && this.M0 != null) {
                ArrayList arrayList2 = (ArrayList) objArr[1];
                boolean z2 = false;
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    fi7 fi7Var2 = (fi7) arrayList2.get(i4);
                    if (fi7Var2.O3()) {
                        TLRPC.Message message2 = fi7Var2.k;
                        TLRPC.Peer peer = message2.from_id;
                        if (peer != null) {
                            E0 = fi7.F1(peer);
                        } else {
                            E0 = fi7.E0(message2);
                        }
                        zp6 zp6Var = (zp6) this.s0.f(E0);
                        if (zp6Var != null) {
                            rq6 h = getLocationController().h(longValue);
                            if (h == null || h.b != fi7Var2.i1()) {
                                TLRPC.Message message3 = fi7Var2.k;
                                zp6Var.b = message3;
                                TLRPC.GeoPoint geoPoint = message3.media.geo;
                                lw5 lw5Var = new lw5(geoPoint.lat, geoPoint._long);
                                zp6Var.e.b(lw5Var);
                                if (this.t0 == zp6Var.a) {
                                    this.I.b(((sye) org.telegram.messenger.a.j()).newCameraUpdateLatLng(zp6Var.e.a()));
                                }
                                rc5 rc5Var = zp6Var.f;
                                if (rc5Var != null) {
                                    rc5Var.a();
                                    zp6Var.f.b(lw5Var);
                                    int i5 = fi7Var2.k.media.heading;
                                    if (i5 != 0) {
                                        zp6Var.f.c(i5);
                                        if (!zp6Var.g) {
                                            zp6Var.f.a.a(phe.b(2131231660));
                                            zp6Var.g = true;
                                        }
                                    } else if (zp6Var.g) {
                                        zp6Var.f.c(0.0f);
                                        zp6Var.f.a.a(phe.b(2131231659));
                                        zp6Var.g = false;
                                    }
                                }
                            }
                            z2 = true;
                        }
                    }
                }
                if (z2 && (up6Var = this.T) != null) {
                    up6Var.f();
                    te9 te9Var = this.R;
                    if (te9Var != null) {
                        te9Var.c(true);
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
            arrayList.add(new p9c(undoViewArr[i], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.oj));
            i++;
        }
        arrayList.add(new p9c(this.U, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.b5));
        c5b c5bVar = this.r;
        if (c5bVar != null) {
            editTextBoldCursor = c5bVar.getSearchField();
        } else {
            editTextBoldCursor = null;
        }
        arrayList.add(new p9c(editTextBoldCursor, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.d5));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.bj));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.cj));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.hj));
        arrayList.add(new p9c(this.U, 393216, new Class[]{ona.class}, new String[]{"imageView"}, (Drawable[]) null, (o9c) null, l8c.Wi));
        arrayList.add(new p9c(this.U, 393216, new Class[]{ona.class}, new String[]{"imageView"}, (Drawable[]) null, (o9c) null, l8c.Zi));
        arrayList.add(new p9c(this.U, 393248, new Class[]{ona.class}, new String[]{"imageView"}, (Drawable[]) null, (o9c) null, l8c.Vi));
        arrayList.add(new p9c(this.U, 393248, new Class[]{ona.class}, new String[]{"imageView"}, (Drawable[]) null, (o9c) null, l8c.Yi));
        arrayList.add(new p9c(this.U, 196608, new Class[]{tq6.class}, new String[]{"frameLayout"}, (Drawable[]) null, (o9c) null, l8c.zi));
        return arrayList;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (or2.h(getThemedColor(l8c.X5)) > 0.699999988079071d) {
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

    public final zp6 j0(TLRPC.Message message) {
        zp6 zp6Var;
        TLRPC.GeoPoint geoPoint = message.media.geo;
        double d = geoPoint.lat;
        double d2 = geoPoint._long;
        long F1 = fi7.F1(message.from_id);
        mv6 mv6Var = this.s0;
        zp6 zp6Var2 = (zp6) mv6Var.f(F1);
        if (zp6Var2 == null) {
            ?? obj = new Object();
            obj.b = message;
            if (message.from_id instanceof TLRPC.TL_peerUser) {
                obj.c = getMessagesController().a2(Long.valueOf(obj.b.from_id.user_id));
                obj.a = obj.b.from_id.user_id;
            } else {
                long E0 = fi7.E0(message);
                if (km3.D(E0)) {
                    obj.c = getMessagesController().a2(Long.valueOf(E0));
                } else {
                    obj.d = getMessagesController().N0(Long.valueOf(-E0));
                }
                obj.a = E0;
            }
            P0(obj);
            try {
                oo4 oo4Var = (oo4) ((sye) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                dz6 dz6Var = (dz6) oo4Var.b;
                ((dz6) oo4Var.b).a = new LatLng(d, d2);
                Bitmap p0 = p0(obj);
                zp6Var = obj;
                if (p0 != null) {
                    dz6Var.d = phe.a(p0);
                    dz6Var.e = 0.5f;
                    dz6Var.f = 0.8010882f;
                    obj.e = this.I.a(oo4Var);
                    if (!uwc.D(obj.c)) {
                        oo4 oo4Var2 = (oo4) ((sye) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                        ((dz6) oo4Var2.b).a = new LatLng(d, d2);
                        dz6 dz6Var2 = (dz6) oo4Var2.b;
                        dz6Var2.r = true;
                        dz6Var2.e = 0.5f;
                        dz6Var2.f = 0.5f;
                        rc5 a = this.I.a(oo4Var2);
                        obj.f = a;
                        int i = message.media.heading;
                        if (i != 0) {
                            a.c(i);
                            obj.f.a.a(phe.b(2131231660));
                            obj.g = true;
                        } else {
                            a.c(0.0f);
                            obj.f.a.a(phe.b(2131231659));
                            obj.g = false;
                        }
                    }
                    this.r0.add(obj);
                    mv6Var.k(obj.a, obj);
                    rq6 h = getLocationController().h(this.p0);
                    int i2 = (obj.a > getUserConfig().e() ? 1 : (obj.a == getUserConfig().e() ? 0 : -1));
                    zp6Var = obj;
                    zp6Var = obj;
                    if (i2 == 0 && h != null) {
                        int i3 = obj.b.id;
                        zp6Var = obj;
                        if (i3 == h.b) {
                            Location location = this.C0;
                            zp6Var = obj;
                            if (location != null) {
                                double latitude = location.getLatitude();
                                double longitude = this.C0.getLongitude();
                                cz6 cz6Var = obj.e.a;
                                LatLng latLng = new LatLng(latitude, longitude);
                                cz6Var.getClass();
                                try {
                                    dag dagVar = (dag) cz6Var.a;
                                    Parcel R = dagVar.R();
                                    j9e.b(R, latLng);
                                    dagVar.V(R, 3);
                                    zp6Var = obj;
                                } catch (RemoteException e) {
                                    throw new RuntimeException(e);
                                }
                            }
                        }
                    }
                }
            } catch (Exception e2) {
                tk4.g(e2, true);
                zp6Var = obj;
            }
        } else {
            zp6Var2.b = message;
            cz6 cz6Var2 = zp6Var2.e.a;
            LatLng latLng2 = new LatLng(d, d2);
            cz6Var2.getClass();
            try {
                dag dagVar2 = (dag) cz6Var2.a;
                Parcel R2 = dagVar2.R();
                j9e.b(R2, latLng2);
                dagVar2.V(R2, 3);
                int i4 = (this.t0 > zp6Var2.a ? 1 : (this.t0 == zp6Var2.a ? 0 : -1));
                zp6Var = zp6Var2;
                if (i4 == 0) {
                    this.I.b(((sye) org.telegram.messenger.a.j()).newCameraUpdateLatLng(zp6Var2.e.a()));
                    zp6Var = zp6Var2;
                }
            } catch (RemoteException e3) {
                uod.k(e3);
                return null;
            }
        }
        te9 te9Var = this.R;
        if (te9Var != null) {
            te9Var.c(true);
        }
        Z0();
        return zp6Var;
    }

    public final void k0() {
        if (this.fragmentView != null && this.U != null) {
            b36 b36Var = this.mSystemInsets;
            int i = b36Var.b;
            int i2 = b36Var.d;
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
            uo9 uo9Var = this.V;
            if (uo9Var != null) {
                uo9Var.setClipToPadding(false);
                zi0.i(this.V, i, i2, a.getCurrentActionBarHeight(), 0);
            }
            if (this.fragmentView.getMeasuredHeight() > 0) {
                u0(false);
            }
        }
    }

    public final void l0(Canvas canvas, RectF rectF) {
        Canvas canvas2;
        wga wgaVar;
        int i = l8c.b5;
        int themedColor = getThemedColor(i);
        Paint paint = this.j0;
        paint.setColor(themedColor);
        canvas.drawRect(rectF, paint);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        uo9 uo9Var = this.V;
        if (uo9Var != null && uo9Var.getVisibility() == 0) {
            uo9 uo9Var2 = this.V;
            vn0.a(uo9Var2, canvas, rectF, uo9Var2, viewGroup);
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
            iw5 iw5Var = this.K;
            if (iw5Var != null) {
                wgaVar = (wga) ((rq2) iw5Var).b;
            } else {
                wgaVar = null;
            }
            if (wgaVar != null && wgaVar.getParent() == this.S && wgaVar.getVisibility() == 0 && wgaVar.getAlpha() > 0.0f) {
                TextureView textureView = this.g0;
                RectF rectF2 = this.i0;
                if (textureView != null && textureView.isAttachedToWindow() && c6d.c(this.g0, this.S, rectF2)) {
                    if (wgaVar.getAlpha() < 1.0f) {
                        canvas.saveLayerAlpha(rectF2, (int) (wgaVar.getAlpha() * 255.0f));
                    } else {
                        canvas.save();
                    }
                    canvas.translate(rectF2.left, rectF2.top);
                    this.g0.draw(canvas);
                    canvas.restore();
                } else if (this.h0 != null) {
                    rectF2.set(wgaVar.getX(), wgaVar.getY(), wgaVar.getX() + wgaVar.getWidth(), wgaVar.getY() + wgaVar.getHeight());
                    this.h0.a(canvas, rectF2, wgaVar.getAlpha());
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
            vn0.a(ewVar, canvas2, rectF, ewVar, viewGroup);
            canvas2.restore();
        }
    }

    public final void m0() {
        int i;
        io0 io0Var = this.c0;
        if (io0Var != null) {
            io0Var.updateColors();
        }
        ew ewVar = this.U;
        if (ewVar != null) {
            ewVar.invalidate();
        }
        if (this.I != null) {
            if (cn.B(getThemedColor(l8c.X5)) < 0.721f) {
                i = 2131624104;
            } else {
                i = 0;
            }
            boolean z = this.l0;
            if (i != 0) {
                if (!z) {
                    this.l0 = true;
                    this.I.i(((sye) org.telegram.messenger.a.j()).loadRawResourceStyle(org.telegram.messenger.a.b, i));
                    aj4 aj4Var = this.O;
                    if (aj4Var != null) {
                        aj4Var.F(-1);
                        this.O.A(553648127);
                    }
                }
            } else if (z) {
                this.l0 = false;
                this.I.i(null);
                aj4 aj4Var2 = this.O;
                if (aj4Var2 != null) {
                    aj4Var2.F(-16777216);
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
                    int i = l8c.F5;
                    alertDialog$Builder.l(2131624140, 72, getThemedColor(i), null);
                    alertDialog$Builder.m(i, getResourceProvider());
                    alertDialog$Builder.a.X = xo6.M0(2131749186, null);
                    alertDialog$Builder.j(xo6.M0(2131751729, null), new mp6(this, (byte) 5));
                    alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                    showDialog(alertDialog$Builder.a);
                    return false;
                }
            } catch (Exception e) {
                tk4.g(e, true);
                return true;
            }
        }
        return true;
    }

    public final void o0(int i) {
        vof yrdVar;
        if (this.I == null) {
            return;
        }
        List<pw5> asList = Arrays.asList(new pw5[]{new Object(), new Object()});
        ew5 onCreateCircleOptions = ((sye) org.telegram.messenger.a.j()).onCreateCircleOptions();
        double latitude = this.C0.getLatitude();
        double longitude = this.C0.getLongitude();
        pm2 pm2Var = (pm2) ((ei3) onCreateCircleOptions).a;
        LatLng latLng = new LatLng(latitude, longitude);
        pm2Var.getClass();
        pm2Var.a = latLng;
        double d = i;
        pm2 pm2Var2 = (pm2) ((ei3) onCreateCircleOptions).a;
        pm2Var2.b = d;
        if (A0()) {
            pm2Var2.d = -1771658281;
            pm2Var2.e = 476488663;
        } else {
            pm2Var2.d = -1774024971;
            pm2Var2.e = 474121973;
        }
        ArrayList arrayList = new ArrayList();
        for (pw5 pw5Var : asList) {
            if (pw5Var instanceof ow5) {
                arrayList.add(new db3(20.0f, (byte) 1));
            } else if (pw5Var instanceof nw5) {
                arrayList.add(new db3(20.0f, (byte) 0));
            }
        }
        pm2Var2.r = arrayList;
        pm2Var2.c = 2.0f;
        sc5 sc5Var = this.I;
        ct4 ct4Var = sc5Var.a;
        ct4Var.getClass();
        try {
            qye qyeVar = (qye) ct4Var.b;
            Parcel R = qyeVar.R();
            j9e.b(R, pm2Var2);
            Parcel Q = qyeVar.Q(R, 35);
            IBinder readStrongBinder = Q.readStrongBinder();
            int i2 = mkf.b;
            if (readStrongBinder == null) {
                yrdVar = 0;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.ICircleDelegate");
                if (queryLocalInterface instanceof vof) {
                    yrdVar = (vof) queryLocalInterface;
                } else {
                    yrdVar = new yrd(readStrongBinder, "com.google.android.gms.maps.model.internal.ICircleDelegate", (byte) 6);
                }
            }
            Q.recycle();
            nm2 nm2Var = new nm2(yrdVar);
            aj4 aj4Var = new aj4(sc5Var, nm2Var, false, (byte) 6);
            sc5Var.c.put(nm2Var, aj4Var);
            this.O = aj4Var;
        } catch (RemoteException e) {
            uod.k(e);
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        te9 te9Var = this.R;
        if (te9Var != null) {
            if (z) {
                te9Var.a();
                return false;
            }
        } else {
            iw5 iw5Var = this.K;
            if (iw5Var != null && ((GLSurfaceView) ((rq2) iw5Var).f) != null && !this.M) {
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
        getNotificationCenter().b(this, j38.s);
        j38.e().b(this, j38.E4);
        j38.e().b(this, j38.F4);
        j38.e().b(this, j38.M4);
        fi7 fi7Var = this.M0;
        if (fi7Var != null && fi7Var.O3()) {
            getNotificationCenter().b(this, 1);
            getNotificationCenter().b(this, j38.o0);
        }
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        cy6 cy6Var = this.h0;
        if (cy6Var != null) {
            cy6Var.i = true;
            cy6Var.g = false;
            cy6Var.f();
            cy6Var.d = null;
            cy6Var.e = null;
            cy6Var.f = null;
        }
        j38.e().n(this, j38.E4);
        j38.e().n(this, j38.F4);
        j38.e().n(this, j38.M4);
        getNotificationCenter().n(this, j38.s);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, j38.o0);
        U0();
        if (this.J0 != null) {
            try {
                ((b73) org.telegram.messenger.a.i()).removeLocationUpdates(this.J0);
            } catch (Exception e) {
                tk4.g(e, true);
            }
        }
        this.F0 = null;
        this.G0 = null;
        try {
            iw5 iw5Var = this.K;
            if (iw5Var != null) {
                ((rq2) iw5Var).y();
            }
        } catch (Exception e2) {
            tk4.g(e2, true);
        }
        UndoView undoView = this.x[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        up6 up6Var = this.T;
        if (up6Var != null) {
            up6Var.F();
        }
        e82 e82Var = this.W;
        if (e82Var != null) {
            e82Var.F();
        }
        np6 np6Var = this.T0;
        if (np6Var != null) {
            cn.r(np6Var);
            this.T0 = null;
        }
        ArrayList arrayList = this.r0;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            zp6 zp6Var = (zp6) arrayList.get(i);
            ImageReceiver imageReceiver = zp6Var.h;
            if (imageReceiver != null) {
                imageReceiver.J();
                zp6Var.h = null;
            }
        }
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        k0();
    }

    @Override
    public final void onLowMemory() {
        xh8 xh8Var;
        super.onLowMemory();
        iw5 iw5Var = this.K;
        if (iw5Var != null && this.A0 && (xh8Var = (xh8) ((qv2) ((wga) ((rq2) iw5Var).b).b).a) != null) {
            try {
                xof xofVar = (xof) xh8Var.c;
                xofVar.V(xofVar.R(), 6);
            } catch (RemoteException e) {
                uod.k(e);
            }
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        iw5 iw5Var = this.K;
        if (iw5Var != null && this.A0) {
            try {
                ((rq2) iw5Var).A();
            } catch (Exception e) {
                tk4.g(e, true);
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
                ((b73) org.telegram.messenger.a.i()).removeLocationUpdates(this.J0);
            } catch (Exception e2) {
                tk4.g(e2, true);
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
        iw5 iw5Var = this.K;
        if (iw5Var != null && this.A0) {
            try {
                ((rq2) iw5Var).B();
            } catch (Throwable th) {
                tk4.g(th, true);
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
        np6 np6Var = this.T0;
        if (np6Var != null) {
            cn.r(np6Var);
            cn.h3(this.T0, 5000L);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            m0();
        } catch (Exception e) {
            tk4.g(e, true);
        }
        try {
            c5b c5bVar = this.r;
            if (c5bVar != null && c5bVar.getSearchField() != null) {
                this.r.getSearchField().setCursorColor(getThemedColor(l8c.d5));
            }
        } catch (Exception e2) {
            tk4.g(e2, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && !z2) {
            try {
                if (((wga) ((rq2) this.K).b).getParent() instanceof ViewGroup) {
                    ((ViewGroup) ((wga) ((rq2) this.K).b).getParent()).removeView((wga) ((rq2) this.K).b);
                }
            } catch (Exception unused) {
            }
            b6 b6Var = this.S;
            if (b6Var != null) {
                b6Var.addView((wga) ((rq2) this.K).b, 0, mgf.e(-1, x0(), 51));
                V0(false);
                G0();
                L0();
                return;
            }
            View view = this.fragmentView;
            if (view != null) {
                ((FrameLayout) view).addView((wga) ((rq2) this.K).b, 0, mgf.e(-1, -1, 51));
            }
        }
    }

    public final Bitmap p0(zp6 zp6Var) {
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
                le0 le0Var = new le0((h8c) null);
                TLRPC.User user = zp6Var.c;
                if (user != null) {
                    le0Var.q(user);
                } else {
                    TLRPC.Chat chat = zp6Var.d;
                    if (chat != null) {
                        le0Var.p(chat);
                    }
                }
                canvas.translate(cn.M(6.0f), cn.M(6.0f));
                le0Var.setBounds(0, 0, cn.M(50.0f), cn.M(50.0f));
                le0Var.draw(canvas);
                canvas.restore();
                ImageReceiver imageReceiver = zp6Var.h;
                if (imageReceiver != null && imageReceiver.B()) {
                    bitmap = zp6Var.h.m();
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
                tk4.g(th, true);
                return bitmap2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public boolean q0() {
        return this instanceof fx1;
    }

    public final void r0(ArrayList arrayList) {
        gw5 gw5Var;
        if (this.q0) {
            gw5Var = ((sye) org.telegram.messenger.a.j()).onCreateLatLngBoundsBuilder();
        } else {
            gw5Var = null;
        }
        int currentTime = getConnectionsManager().getCurrentTime();
        for (int i = 0; i < arrayList.size(); i++) {
            TLRPC.Message message = (TLRPC.Message) arrayList.get(i);
            int i2 = message.date;
            TLRPC.MessageMedia messageMedia = message.media;
            int i3 = messageMedia.period;
            if (i2 + i3 > currentTime || i3 == Integer.MAX_VALUE) {
                if (gw5Var != null) {
                    TLRPC.GeoPoint geoPoint = messageMedia.geo;
                    ((up4) gw5Var).C(new lw5(geoPoint.lat, geoPoint._long));
                }
                j0(message);
                if (this.c.getVisibility() != 8 && fi7.F1(message.from_id) != getUserConfig().e()) {
                    this.c.setVisibility(0);
                    this.H = true;
                    this.c.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(180L).setListener(new so4(this, (byte) 23)).start();
                }
            }
        }
        if (gw5Var != null) {
            if (this.q0) {
                this.U.C0(0, cn.M(99.0f), null);
            }
            this.q0 = false;
            this.T.N(this.r0);
            if (this.M0.O3()) {
                try {
                    up4 up4Var = (up4) gw5Var;
                    lw5 a = up4Var.v().a();
                    lw5 H0 = H0(a, 100.0d, 100.0d);
                    up4Var.C(H0(a, -100.0d, -100.0d));
                    up4Var.C(H0);
                    qc5 v = up4Var.v();
                    if (arrayList.size() > 1) {
                        try {
                            dw5 newCameraUpdateLatLngBounds = ((sye) org.telegram.messenger.a.j()).newCameraUpdateLatLngBounds(v, cn.M(113.0f));
                            this.J = newCameraUpdateLatLngBounds;
                            this.I.h(newCameraUpdateLatLngBounds);
                            this.J = null;
                        } catch (Exception e) {
                            tk4.g(e, true);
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
                zp6 zp6Var = (zp6) arrayList2.get(i3);
                rc5 rc5Var = zp6Var.e;
                if (rc5Var != null && (message = zp6Var.b) != null && (messageMedia = message.media) != null && ((i2 = messageMedia.period) == Integer.MAX_VALUE || message.date + i2 > i)) {
                    arrayList.add(rc5Var.a());
                }
            }
            if (this.s0.f(getUserConfig().e()) != null) {
                z = true;
            } else {
                z = false;
            }
            Location location = this.C0;
            if (location != null && !z) {
                arrayList.add(new lw5(location.getLatitude(), this.C0.getLongitude()));
            }
            if (arrayList.size() >= 2) {
                try {
                    gw5 onCreateLatLngBoundsBuilder = ((sye) org.telegram.messenger.a.j()).onCreateLatLngBoundsBuilder();
                    int size2 = arrayList.size();
                    double d = -1.7976931348623157E308d;
                    int i4 = 0;
                    double d2 = Double.MAX_VALUE;
                    double d3 = Double.MAX_VALUE;
                    double d4 = -1.7976931348623157E308d;
                    while (i4 < size2) {
                        lw5 lw5Var = (lw5) arrayList.get(i4);
                        z2 = z4;
                        try {
                            ((up4) onCreateLatLngBoundsBuilder).C(lw5Var);
                            int i5 = size2;
                            z3 = true;
                            try {
                                double d5 = lw5Var.a;
                                if (d5 < d2) {
                                    d2 = d5;
                                }
                                if (d5 > d) {
                                    d = d5;
                                }
                                double d6 = lw5Var.b;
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
                                tk4.g(e, z3);
                                return z2;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            z3 = true;
                            tk4.g(e, z3);
                            return z2;
                        }
                    }
                    z2 = z4;
                    z3 = true;
                    double d7 = (d2 + d) / 2.0d;
                    double d8 = (d3 + d4) / 2.0d;
                    double radians = Math.toRadians(d4 - d3) * 6366198.0d * Math.cos(Math.toRadians(d7));
                    if (Math.toRadians(d - d2) * 6366198.0d < 30.0d || radians < 30.0d) {
                        up4 up4Var = (up4) onCreateLatLngBoundsBuilder;
                        up4Var.C(new lw5(1.3499999414033853E-4d + d7, d8 + Math.toDegrees(15.0d / (Math.cos(Math.toRadians(d7)) * 6366198.0d))));
                        up4Var.C(new lw5(d7 - 1.3499999414033853E-4d, d8 + Math.toDegrees((-15.0d) / (Math.cos(Math.toRadians(d7)) * 6366198.0d))));
                    }
                    this.I.c(((sye) org.telegram.messenger.a.j()).newCameraUpdateLatLngBounds(((up4) onCreateLatLngBoundsBuilder).v(), cn.M(60.0f)));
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
                    this.R0 = yz6.y(66.0f, measuredHeight, i2);
                } else if (b == 2) {
                    this.R0 = yz6.y(73.0f, measuredHeight, i2);
                } else {
                    this.R0 = yz6.y(66.0f, measuredHeight, i2);
                }
                xp6 xp6Var = this.U0;
                if (xp6Var != null && xp6Var.X(8) > 0) {
                    this.R0 -= cn.M(200.0f);
                }
                this.f0 = cn.M(100.0f) + (measuredHeight - this.R0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.S.getLayoutParams();
                layoutParams.height = cn.M(29.0f) + this.R0;
                this.S.setLayoutParams(layoutParams);
                this.T.P(this.R0);
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ((wga) ((rq2) this.K).b).getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = x0();
                    sc5 sc5Var = this.I;
                    if (sc5Var != null) {
                        sc5Var.n(cn.M(70.0f), 0, cn.M(70.0f), w0());
                    }
                    ((wga) ((rq2) this.K).b).setLayoutParams(layoutParams2);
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
                    this.U.post(new kz1(this, i, (byte) 3));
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

    public final int w0() {
        return cn.M(10.0f) + this.k0 + this.f0;
    }

    public final int x0() {
        return cn.M(10.0f) + this.R0 + this.f0;
    }

    public final boolean y0() {
        ArrayList arrayList = (ArrayList) getLocationController().c.f(fi7.E0(this.M0.k));
        if (arrayList != null && arrayList.isEmpty()) {
            r0(arrayList);
        } else {
            arrayList = null;
        }
        if (km3.y(this.p0)) {
            TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(-this.p0));
            if (hh2.T(N0) && !N0.megagroup) {
                return false;
            }
        }
        TLMethod_messages_getRecentLocations tLMethod_messages_getRecentLocations = new TLMethod_messages_getRecentLocations();
        long E0 = fi7.E0(this.M0.k);
        tLMethod_messages_getRecentLocations.peer = getMessagesController().m1(E0);
        tLMethod_messages_getRecentLocations.limit = 100;
        getConnectionsManager().sendRequest(tLMethod_messages_getRecentLocations, new xz2(this, E0, (byte) 1));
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
