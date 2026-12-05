package defpackage;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.text.TextUtils;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.CookieManager;
import android.webkit.WebChromeClient;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Objects;
import org.telegram.messenger.BringAppForegroundService;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
public final class nx3 extends ly0 {
    public static nx3 N1;
    public final String A1;
    public int B1;
    public boolean C1;
    public boolean D1;
    public boolean E1;
    public int F1;
    public final int G1;
    public final ix3 H1;
    public zk8 I1;
    public View J1;
    public int K1;
    public int L1;
    public final ng9 M1;
    public final jx3 h1;
    public final o6d i1;
    public View j1;
    public final FrameLayout k1;
    public WebChromeClient.CustomViewCallback l1;
    public final View m1;
    public final RadialProgressView n1;
    public final Activity o1;
    public final LinearLayout p1;
    public final TextView q1;
    public final hd r1;
    public final ImageView s1;
    public boolean t1;
    public final int[] u1;
    public hx3 v1;
    public final int w1;
    public final int x1;
    public final String y1;
    public final boolean z1;

    public nx3(Activity activity, String str, String str2, String str3, String str4, int i, int i2, int i3) {
        super(activity, false);
        boolean z;
        int i4;
        int i5;
        int i6;
        int i7;
        float f;
        boolean z2;
        int i8;
        byte b;
        this.u1 = new int[2];
        this.B1 = -2;
        this.H1 = new ix3(this);
        this.M1 = new ng9(this, (byte) 28);
        this.U = true;
        this.t0 = false;
        this.u0 = false;
        this.G1 = i3;
        if (xq8.A(activity)) {
            this.o1 = activity;
        }
        this.A1 = str4;
        if (str2 != null && str2.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        this.z1 = z;
        this.y1 = str3;
        this.w1 = i;
        this.x1 = i2;
        if (i == 0 || i2 == 0) {
            Point point = pl.q;
            this.w1 = point.x;
            this.x1 = point.y / 2;
        }
        FrameLayout frameLayout = new FrameLayout(activity);
        this.k1 = frameLayout;
        frameLayout.setKeepScreenOn(true);
        frameLayout.setBackgroundColor(-16777216);
        frameLayout.setFitsSystemWindows(true);
        frameLayout.setOnTouchListener(new d12((byte) 7));
        this.c.addView(frameLayout, j0f.c(-1.0f, -1));
        frameLayout.setVisibility(4);
        hd hdVar = new hd((byte) 17, activity, this);
        this.r1 = hdVar;
        hdVar.setOnTouchListener(new d12((byte) 8));
        this.N = hdVar;
        jx3 jx3Var = new jx3(this, activity, activity, (byte) 0);
        this.h1 = jx3Var;
        jx3Var.getSettings().setJavaScriptEnabled(true);
        jx3Var.getSettings().setDomStorageEnabled(true);
        jx3Var.getSettings().setMediaPlaybackRequiresUserGesture(false);
        jx3Var.getSettings().setMixedContentMode(0);
        CookieManager.getInstance().setAcceptThirdPartyCookies(jx3Var, true);
        jx3Var.setWebChromeClient(new ev(this, (byte) 1));
        jx3Var.setWebViewClient(new fv(this, (byte) 1));
        if (z) {
            i4 = 22;
        } else {
            i4 = 0;
        }
        hdVar.addView(jx3Var, j0f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, i4 + 84));
        o6d o6dVar = new o6d(activity, true, new kx3(this));
        this.i1 = o6dVar;
        o6dVar.setVisibility(4);
        if (z) {
            i5 = 22;
        } else {
            i5 = 0;
        }
        hdVar.addView(o6dVar, j0f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, i5 + 74));
        View view = new View(activity);
        this.m1 = view;
        view.setBackgroundColor(-16777216);
        view.setVisibility(4);
        if (z) {
            i6 = 22;
        } else {
            i6 = 0;
        }
        hdVar.addView(view, j0f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, i6 + 84));
        RadialProgressView radialProgressView = new RadialProgressView(activity, null);
        this.n1 = radialProgressView;
        radialProgressView.setVisibility(4);
        if (z) {
            i7 = 22;
        } else {
            i7 = 0;
        }
        hdVar.addView(radialProgressView, j0f.d(-2, -2.0f, 17, 0.0f, 0.0f, 0.0f, (i7 + 84) / 2));
        if (z) {
            TextView textView = new TextView(activity);
            f = 18.0f;
            textView.setTextSize(1, 16.0f);
            jwb.X(textView, lvb.j5, null);
            textView.setText(str2);
            textView.setSingleLine(true);
            textView.setTypeface(pl.o());
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setPadding(pl.M(18.0f), 0, pl.M(18.0f), 0);
            hdVar.addView(textView, j0f.d(-1, -2.0f, 83, 0.0f, 0.0f, 0.0f, 77.0f));
        } else {
            f = 18.0f;
        }
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        jwb.X(textView2, lvb.p5, null);
        textView2.setText(str);
        textView2.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        textView2.setPadding(pl.M(f), 0, pl.M(f), 0);
        hdVar.addView(textView2, j0f.d(-1, -2.0f, 83, 0.0f, 0.0f, 0.0f, 57.0f));
        View view2 = new View(activity);
        jwb.h(lvb.K5, null, view2);
        hdVar.addView(view2, new FrameLayout.LayoutParams(-1, 1, 83));
        ((FrameLayout.LayoutParams) view2.getLayoutParams()).bottomMargin = pl.M(48.0f);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        jwb.h(lvb.h5, null, frameLayout2);
        hdVar.addView(frameLayout2, j0f.e(-1, 48, 83));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        frameLayout2.addView(linearLayout, j0f.e(-2, -1, 53));
        TextView textView3 = new TextView(activity);
        textView3.setTextSize(1, 14.0f);
        int i9 = lvb.o5;
        jwb.X(textView3, i9, null);
        textView3.setGravity(17);
        textView3.setSingleLine(true);
        textView3.setEllipsize(truncateAt);
        int i10 = lvb.I5;
        fg0 f0 = lvb.f0(lvb.w0(null, i10, false), 0, -1);
        fwb M = jwb.M(i10);
        textView3.setBackground(f0);
        jwb.j(textView3, f0, null, M, null);
        textView3.setPadding(pl.M(f), 0, pl.M(f), 0);
        textView3.setText(ag6.M0(2131751998, null).toUpperCase());
        textView3.setTypeface(pl.o());
        frameLayout2.addView(textView3, j0f.r(-2, -1, 51));
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final nx3 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b2 = r2;
                nx3 nx3Var = this.b;
                switch (b2) {
                    case 0:
                        nx3Var.dismiss();
                        return;
                    case 1:
                        jx3 jx3Var2 = nx3Var.h1;
                        zk8 a = ee3.b().a();
                        if (a != null) {
                            a.b();
                            Objects.requireNonNull(view3);
                            pl.f3(new dd(view3, (byte) 2), 300L);
                            return;
                        } else if (nx3Var.n1.getVisibility() != 0) {
                            nx3Var.E0(jx3Var2, nx3Var.w1, nx3Var.x1);
                            if (nx3Var.t1) {
                                jx3Var2.evaluateJavascript("hideControls();", null);
                            }
                            nx3Var.b.setTranslationY(0.0f);
                            nx3Var.E();
                            return;
                        } else {
                            return;
                        }
                    case 2:
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", nx3Var.y1));
                        } catch (Exception e) {
                            ef4.g(e, true);
                        }
                        Activity activity2 = nx3Var.o1;
                        if (activity2 instanceof LaunchActivity) {
                            ((LaunchActivity) activity2).H0(new zt3((byte) 5));
                        }
                        nx3Var.dismiss();
                        return;
                    default:
                        l11.u(nx3Var.o1, nx3Var.y1);
                        nx3Var.dismiss();
                        return;
                }
            }
        });
        LinearLayout linearLayout2 = new LinearLayout(activity);
        this.p1 = linearLayout2;
        linearLayout2.setVisibility(4);
        frameLayout2.addView(linearLayout2, j0f.e(-2, -1, 17));
        ImageView imageView = new ImageView(activity);
        this.s1 = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131231280);
        imageView.setContentDescription(ag6.M0(2131754803, null));
        imageView.setEnabled(false);
        imageView.setAlpha(0.5f);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        jwb.s(imageView, i9, null, mode);
        fg0 f02 = lvb.f0(lvb.w0(null, i10, false), 0, -1);
        fwb M2 = jwb.M(i10);
        imageView.setBackground(f02);
        jwb.j(imageView, f02, null, M2, null);
        linearLayout2.addView(imageView, j0f.d(48, 48.0f, 51, 0.0f, 0.0f, 4.0f, 0.0f));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final nx3 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b2 = r2;
                nx3 nx3Var = this.b;
                switch (b2) {
                    case 0:
                        nx3Var.dismiss();
                        return;
                    case 1:
                        jx3 jx3Var2 = nx3Var.h1;
                        zk8 a = ee3.b().a();
                        if (a != null) {
                            a.b();
                            Objects.requireNonNull(view3);
                            pl.f3(new dd(view3, (byte) 2), 300L);
                            return;
                        } else if (nx3Var.n1.getVisibility() != 0) {
                            nx3Var.E0(jx3Var2, nx3Var.w1, nx3Var.x1);
                            if (nx3Var.t1) {
                                jx3Var2.evaluateJavascript("hideControls();", null);
                            }
                            nx3Var.b.setTranslationY(0.0f);
                            nx3Var.E();
                            return;
                        } else {
                            return;
                        }
                    case 2:
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", nx3Var.y1));
                        } catch (Exception e) {
                            ef4.g(e, true);
                        }
                        Activity activity2 = nx3Var.o1;
                        if (activity2 instanceof LaunchActivity) {
                            ((LaunchActivity) activity2).H0(new zt3((byte) 5));
                        }
                        nx3Var.dismiss();
                        return;
                    default:
                        l11.u(nx3Var.o1, nx3Var.y1);
                        nx3Var.dismiss();
                        return;
                }
            }
        });
        View.OnClickListener onClickListener = new View.OnClickListener(this) {
            public final nx3 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b2 = r2;
                nx3 nx3Var = this.b;
                switch (b2) {
                    case 0:
                        nx3Var.dismiss();
                        return;
                    case 1:
                        jx3 jx3Var2 = nx3Var.h1;
                        zk8 a = ee3.b().a();
                        if (a != null) {
                            a.b();
                            Objects.requireNonNull(view3);
                            pl.f3(new dd(view3, (byte) 2), 300L);
                            return;
                        } else if (nx3Var.n1.getVisibility() != 0) {
                            nx3Var.E0(jx3Var2, nx3Var.w1, nx3Var.x1);
                            if (nx3Var.t1) {
                                jx3Var2.evaluateJavascript("hideControls();", null);
                            }
                            nx3Var.b.setTranslationY(0.0f);
                            nx3Var.E();
                            return;
                        } else {
                            return;
                        }
                    case 2:
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", nx3Var.y1));
                        } catch (Exception e) {
                            ef4.g(e, true);
                        }
                        Activity activity2 = nx3Var.o1;
                        if (activity2 instanceof LaunchActivity) {
                            ((LaunchActivity) activity2).H0(new zt3((byte) 5));
                        }
                        nx3Var.dismiss();
                        return;
                    default:
                        l11.u(nx3Var.o1, nx3Var.y1);
                        nx3Var.dismiss();
                        return;
                }
            }
        };
        ImageView imageView2 = new ImageView(activity);
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(2131232111);
        imageView2.setContentDescription(ag6.M0(2131751719, null));
        jwb.s(imageView2, i9, null, mode);
        fg0 f03 = lvb.f0(lvb.w0(null, i10, false), 0, -1);
        fwb M3 = jwb.M(i10);
        imageView2.setBackground(f03);
        jwb.j(imageView2, f03, null, M3, null);
        linearLayout2.addView(imageView2, j0f.e(48, 48, 51));
        imageView2.setOnClickListener(onClickListener);
        TextView textView4 = new TextView(activity);
        this.q1 = textView4;
        textView4.setTextSize(1, 14.0f);
        jwb.X(textView4, i9, null);
        textView4.setGravity(17);
        textView4.setSingleLine(true);
        textView4.setEllipsize(truncateAt);
        fg0 f04 = lvb.f0(lvb.w0(null, i10, false), 0, -1);
        fwb M4 = jwb.M(i10);
        textView4.setBackground(f04);
        jwb.j(textView4, f04, null, M4, null);
        textView4.setPadding(pl.M(f), 0, pl.M(f), 0);
        textView4.setText(ag6.M0(2131751724, null).toUpperCase());
        textView4.setTypeface(pl.o());
        linearLayout.addView(textView4, j0f.e(-2, -1, 51));
        textView4.setOnClickListener(onClickListener);
        TextView textView5 = new TextView(activity);
        textView5.setTextSize(1, 14.0f);
        jwb.X(textView5, i9, null);
        textView5.setGravity(17);
        textView5.setSingleLine(true);
        textView5.setEllipsize(truncateAt);
        fg0 f05 = lvb.f0(lvb.w0(null, i10, false), 0, -1);
        fwb M5 = jwb.M(i10);
        textView5.setBackground(f05);
        jwb.j(textView5, f05, null, M5, null);
        textView5.setPadding(pl.M(f), 0, pl.M(f), 0);
        textView5.setText(ag6.M0(2131747472, null).toUpperCase());
        textView5.setTypeface(pl.o());
        linearLayout.addView(textView5, j0f.e(-2, -1, 51));
        textView5.setOnClickListener(new View.OnClickListener(this) {
            public final nx3 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b2 = r2;
                nx3 nx3Var = this.b;
                switch (b2) {
                    case 0:
                        nx3Var.dismiss();
                        return;
                    case 1:
                        jx3 jx3Var2 = nx3Var.h1;
                        zk8 a = ee3.b().a();
                        if (a != null) {
                            a.b();
                            Objects.requireNonNull(view3);
                            pl.f3(new dd(view3, (byte) 2), 300L);
                            return;
                        } else if (nx3Var.n1.getVisibility() != 0) {
                            nx3Var.E0(jx3Var2, nx3Var.w1, nx3Var.x1);
                            if (nx3Var.t1) {
                                jx3Var2.evaluateJavascript("hideControls();", null);
                            }
                            nx3Var.b.setTranslationY(0.0f);
                            nx3Var.E();
                            return;
                        } else {
                            return;
                        }
                    case 2:
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", nx3Var.y1));
                        } catch (Exception e) {
                            ef4.g(e, true);
                        }
                        Activity activity2 = nx3Var.o1;
                        if (activity2 instanceof LaunchActivity) {
                            ((LaunchActivity) activity2).H0(new zt3((byte) 5));
                        }
                        nx3Var.dismiss();
                        return;
                    default:
                        l11.u(nx3Var.o1, nx3Var.y1);
                        nx3Var.dismiss();
                        return;
                }
            }
        });
        if (!o6d.a(str4) && !o6d.a(str3)) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            i8 = 0;
        } else {
            i8 = 4;
        }
        o6dVar.setVisibility(i8);
        if (z2) {
            k6d k6dVar = o6dVar.g0;
            k6dVar.setVisibility(4);
            b = 0;
            k6dVar.d(false, false);
            o6dVar.j(true, false);
        } else {
            b = 0;
        }
        this.x0 = new lx3(this, z2);
        this.v1 = new hx3(b, a.b, this);
        String e = o6d.e(str4);
        if (e != null || !z2) {
            radialProgressView.setVisibility(b);
            jx3Var.setVisibility(b);
            linearLayout2.setVisibility(b);
            if (e != null) {
                view.setVisibility(b);
            }
            textView4.setVisibility(4);
            jx3Var.setKeepScreenOn(true);
            o6dVar.setVisibility(4);
            o6dVar.getControlsView().setVisibility(4);
            o6dVar.getTextureView().setVisibility(4);
            if (o6dVar.getTextureImageView() != null) {
                o6dVar.getTextureImageView().setVisibility(4);
            }
            if (e != null && "disabled".equals(kh7.s1(this.a).n4.T0.f)) {
                imageView.setVisibility(8);
            }
        }
        boolean canDetectOrientation = this.v1.canDetectOrientation();
        hx3 hx3Var = this.v1;
        if (canDetectOrientation) {
            hx3Var.enable();
        } else {
            hx3Var.disable();
            this.v1 = null;
        }
        N1 = this;
    }

    public static void D0(e eVar, e97 e97Var, ij8 ij8Var, String str, String str2, String str3, String str4, int i, int i2, int i3, boolean z) {
        String str5;
        TLRPC.MessageMedia messageMedia;
        nx3 nx3Var = N1;
        if (nx3Var != null) {
            nx3Var.z0();
        }
        if (e97Var != null && (messageMedia = e97Var.k.media) != null && messageMedia.webpage != null) {
            str5 = o6d.e(str4);
        } else {
            str5 = null;
        }
        if (str5 != null) {
            PhotoViewer.r0().T1(null, eVar, null);
            PhotoViewer.r0().m1(e97Var, null, null, null, null, null, null, 0, ij8Var, null, 0L, 0L, 0L, true, null, Integer.valueOf(i3));
            return;
        }
        nx3 nx3Var2 = new nx3(eVar.getParentActivity(), str, str2, str3, str4, i, i2, i3);
        nx3Var2.g0 = z;
        nx3Var2.h = z;
        nx3Var2.show();
    }

    public final void A0() {
        int i;
        ImageView imageView;
        if (this.h1 != null && C0()) {
            if (this.J1 != this.h1) {
                o6d o6dVar = this.i1;
                if (o6dVar.V && (imageView = o6dVar.e0) != null) {
                    imageView.callOnClick();
                    return;
                }
                return;
            }
            if (a.x) {
                try {
                    this.o1.startService(new Intent(a.b, BringAppForegroundService.class));
                } catch (Throwable th) {
                    ef4.g(th, true);
                }
            }
            if (this.t1) {
                this.h1.evaluateJavascript("showControls();", null);
            }
            ViewGroup viewGroup = (ViewGroup) this.h1.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(this.h1);
            }
            hd hdVar = this.r1;
            jx3 jx3Var = this.h1;
            if (this.z1) {
                i = 22;
            } else {
                i = 0;
            }
            hdVar.addView(jx3Var, 0, j0f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, i + 84));
            this.d0 = true;
            show();
            y0();
        }
    }

    @Override
    public final boolean B() {
        if (this.k1.getVisibility() != 0) {
            return true;
        }
        return false;
    }

    public final rc9 B0(boolean z, float f) {
        zk8 zk8Var;
        zo4 zo4Var;
        RectF rectF = new RectF();
        if (!z && (zk8Var = this.I1) != null && (zo4Var = zk8Var.e) != null) {
            zo4Var.g(rectF);
        } else {
            zo4.k(rectF, 1000, Math.round(1000.0f / f));
        }
        ?? obj = new Object();
        obj.a = rectF.left;
        obj.b = rectF.top;
        obj.c = rectF.width();
        obj.d = rectF.height();
        return obj;
    }

    public final boolean C0() {
        zk8 zk8Var = this.I1;
        if (zk8Var != null && zk8Var.g()) {
            return true;
        }
        return false;
    }

    @Override
    public final void E() {
        super.E();
        hx3 hx3Var = this.v1;
        if (hx3Var != null) {
            hx3Var.disable();
            this.v1 = null;
        }
    }

    public final void E0(View view, int i, int i2) {
        zk8 a = ee3.b().a();
        if (a != null) {
            a.b();
        }
        this.J1 = view;
        this.K1 = i;
        this.L1 = i2;
        zk8 h = ee3.b().h(this.M1);
        this.I1 = h;
        h.i(this.o1, null, true);
    }

    public final void F0() {
        o6d o6dVar = this.i1;
        View aspectRatioView = o6dVar.getAspectRatioView();
        int[] iArr = this.u1;
        aspectRatioView.getLocationInWindow(iArr);
        iArr[0] = iArr[0] - M();
        if (!o6dVar.f() && !this.E1) {
            TextureView textureView = o6dVar.getTextureView();
            textureView.setTranslationX(iArr[0]);
            textureView.setTranslationY(iArr[1]);
            ImageView textureImageView = o6dVar.getTextureImageView();
            if (textureImageView != null) {
                textureImageView.setTranslationX(iArr[0]);
                textureImageView.setTranslationY(iArr[1]);
            }
        }
        View controlsView = o6dVar.getControlsView();
        if (controlsView.getParent() == this.c) {
            controlsView.setTranslationY(iArr[1]);
        } else {
            controlsView.setTranslationY(0.0f);
        }
    }

    @Override
    public final void W(Configuration configuration) {
        o6d o6dVar = this.i1;
        if (o6dVar.getVisibility() == 0 && o6dVar.x && !o6dVar.f()) {
            int i = configuration.orientation;
            boolean z = o6dVar.U;
            if (i == 2) {
                if (!z && !z) {
                    o6dVar.U = true;
                    o6dVar.m();
                    o6dVar.l(false);
                }
            } else if (z && z) {
                o6dVar.U = false;
                o6dVar.m();
                o6dVar.l(false);
            }
        }
    }

    @Override
    public final void X() {
        int i = this.F1;
        if (i != 0) {
            int i2 = i - 1;
            this.F1 = i2;
            if (i2 == 0) {
                o6d o6dVar = this.i1;
                TextureView textureView = o6dVar.d;
                ImageView imageView = o6dVar.e;
                if (imageView != null) {
                    try {
                        int width = textureView.getWidth();
                        int height = textureView.getHeight();
                        Bitmap.Config config = Bitmap.Config.ARGB_8888;
                        Bitmap a = md1.a(width, height);
                        o6dVar.h = a;
                        o6dVar.n.getBitmap(a);
                    } catch (Throwable th) {
                        Bitmap bitmap = o6dVar.h;
                        if (bitmap != null) {
                            bitmap.recycle();
                            o6dVar.h = null;
                        }
                        ef4.g(th, true);
                    }
                    if (o6dVar.h != null) {
                        imageView.setVisibility(0);
                        imageView.setImageBitmap(o6dVar.h);
                    } else {
                        imageView.setImageDrawable(null);
                    }
                }
                y0();
                return;
            }
            this.c.invalidate();
        }
    }

    @Override
    public final void a0(float f) {
        F0();
    }

    @Override
    public final boolean d0(View view) {
        if (view == this.i1.getControlsView()) {
            F0();
            return false;
        }
        return false;
    }

    @Override
    public final boolean e0(View view) {
        int M;
        o6d o6dVar = this.i1;
        if (view == o6dVar.getControlsView()) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.width = o6dVar.getMeasuredWidth();
            int measuredHeight = o6dVar.getAspectRatioView().getMeasuredHeight();
            if (o6dVar.U) {
                M = 0;
            } else {
                M = pl.M(10.0f);
            }
            layoutParams.height = measuredHeight + M;
        }
        return false;
    }

    public final void y0() {
        zk8 zk8Var = this.I1;
        if (zk8Var != null) {
            this.I1 = null;
            zk8Var.a(new zm0((byte) 10));
            zk8Var.h();
        }
    }

    @Override
    public final boolean z() {
        o6d o6dVar = this.i1;
        if (o6dVar.getVisibility() == 0 && o6dVar.U) {
            return false;
        }
        return true;
    }

    public final void z0() {
        jx3 jx3Var = this.h1;
        if (jx3Var != null && jx3Var.getVisibility() == 0) {
            this.r1.removeView(jx3Var);
            jx3Var.stopLoading();
            jx3Var.loadUrl("about:blank");
            jx3Var.destroy();
        }
        zk8 zk8Var = this.I1;
        if (zk8Var != null) {
            this.I1 = null;
            zk8Var.b();
        }
        o6d o6dVar = this.i1;
        if (o6dVar != null) {
            o6dVar.b();
        }
        N1 = null;
        E();
    }
}
