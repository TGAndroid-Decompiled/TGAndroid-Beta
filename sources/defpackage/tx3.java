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
public final class tx3 extends vy0 {
    public static tx3 N1;
    public final String A1;
    public int B1;
    public boolean C1;
    public boolean D1;
    public boolean E1;
    public int F1;
    public final int G1;
    public final ox3 H1;
    public dm8 I1;
    public View J1;
    public int K1;
    public int L1;
    public final no6 M1;
    public final px3 h1;
    public final g7d i1;
    public View j1;
    public final FrameLayout k1;
    public WebChromeClient.CustomViewCallback l1;
    public final View m1;
    public final RadialProgressView n1;
    public final Activity o1;
    public final LinearLayout p1;
    public final TextView q1;
    public final jd r1;
    public final ImageView s1;
    public boolean t1;
    public final int[] u1;
    public nx3 v1;
    public final int w1;
    public final int x1;
    public final String y1;
    public final boolean z1;

    public tx3(Activity activity, String str, String str2, String str3, String str4, int i, int i2, int i3) {
        super(activity, false);
        float f;
        byte b;
        this.u1 = new int[2];
        this.B1 = -2;
        this.H1 = new ox3(this);
        this.M1 = new no6(this);
        this.U = true;
        this.t0 = false;
        this.u0 = false;
        this.G1 = i3;
        if (zr8.A(activity)) {
            this.o1 = activity;
        }
        this.A1 = str4;
        boolean z = str2 != null && str2.length() > 0;
        this.z1 = z;
        this.y1 = str3;
        this.w1 = i;
        this.x1 = i2;
        if (i == 0 || i2 == 0) {
            Point point = am.q;
            this.w1 = point.x;
            this.x1 = point.y / 2;
        }
        FrameLayout frameLayout = new FrameLayout(activity);
        this.k1 = frameLayout;
        frameLayout.setKeepScreenOn(true);
        frameLayout.setBackgroundColor(-16777216);
        frameLayout.setFitsSystemWindows(true);
        frameLayout.setOnTouchListener(new y52((byte) 5));
        this.c.addView(frameLayout, b1f.c(-1.0f, -1));
        frameLayout.setVisibility(4);
        jd jdVar = new jd((byte) 17, activity, this);
        this.r1 = jdVar;
        jdVar.setOnTouchListener(new y52((byte) 6));
        this.N = jdVar;
        px3 px3Var = new px3(this, activity, activity, (byte) 0);
        this.h1 = px3Var;
        px3Var.getSettings().setJavaScriptEnabled(true);
        px3Var.getSettings().setDomStorageEnabled(true);
        px3Var.getSettings().setMediaPlaybackRequiresUserGesture(false);
        px3Var.getSettings().setMixedContentMode(0);
        CookieManager.getInstance().setAcceptThirdPartyCookies(px3Var, true);
        px3Var.setWebChromeClient(new nv(this, (byte) 1));
        px3Var.setWebViewClient(new ov(this, (byte) 1));
        jdVar.addView(px3Var, b1f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, (z ? 22 : 0) + 84));
        g7d g7dVar = new g7d(activity, true, new qx3(this));
        this.i1 = g7dVar;
        g7dVar.setVisibility(4);
        jdVar.addView(g7dVar, b1f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, (z ? 22 : 0) + 74));
        View view = new View(activity);
        this.m1 = view;
        view.setBackgroundColor(-16777216);
        view.setVisibility(4);
        jdVar.addView(view, b1f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, (z ? 22 : 0) + 84));
        RadialProgressView radialProgressView = new RadialProgressView(activity, null);
        this.n1 = radialProgressView;
        radialProgressView.setVisibility(4);
        jdVar.addView(radialProgressView, b1f.d(-2, -2.0f, 17, 0.0f, 0.0f, 0.0f, ((z ? 22 : 0) + 84) / 2));
        if (z) {
            TextView textView = new TextView(activity);
            f = 18.0f;
            textView.setTextSize(1, 16.0f);
            hxb.X(textView, jwb.j5, null);
            textView.setText(str2);
            textView.setSingleLine(true);
            textView.setTypeface(am.o());
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setPadding(am.M(18.0f), 0, am.M(18.0f), 0);
            jdVar.addView(textView, b1f.d(-1, -2.0f, 83, 0.0f, 0.0f, 0.0f, 77.0f));
        } else {
            f = 18.0f;
        }
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        hxb.X(textView2, jwb.p5, null);
        textView2.setText(str);
        textView2.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        textView2.setPadding(am.M(f), 0, am.M(f), 0);
        jdVar.addView(textView2, b1f.d(-1, -2.0f, 83, 0.0f, 0.0f, 0.0f, 57.0f));
        View view2 = new View(activity);
        hxb.h(jwb.K5, null, view2);
        jdVar.addView(view2, new FrameLayout.LayoutParams(-1, 1, 83));
        ((FrameLayout.LayoutParams) view2.getLayoutParams()).bottomMargin = am.M(48.0f);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        hxb.h(jwb.h5, null, frameLayout2);
        jdVar.addView(frameLayout2, b1f.e(-1, 48, 83));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        frameLayout2.addView(linearLayout, b1f.e(-2, -1, 53));
        TextView textView3 = new TextView(activity);
        textView3.setTextSize(1, 14.0f);
        int i4 = jwb.o5;
        hxb.X(textView3, i4, null);
        textView3.setGravity(17);
        textView3.setSingleLine(true);
        textView3.setEllipsize(truncateAt);
        int i5 = jwb.I5;
        pg0 f0 = jwb.f0(jwb.x0(null, i5, false), 0, -1);
        dxb M = hxb.M(i5);
        textView3.setBackground(f0);
        hxb.j(textView3, f0, null, M, null);
        textView3.setPadding(am.M(f), 0, am.M(f), 0);
        textView3.setText(jh6.M0(2131752000, null).toUpperCase());
        textView3.setTypeface(am.o());
        frameLayout2.addView(textView3, b1f.r(-2, -1, 51));
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final tx3 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b2 = r2;
                tx3 tx3Var = this.b;
                switch (b2) {
                    case 0:
                        tx3Var.dismiss();
                        return;
                    case 1:
                        px3 px3Var2 = tx3Var.h1;
                        dm8 a = ne3.b().a();
                        if (a != null) {
                            a.b();
                            Objects.requireNonNull(view3);
                            am.g3(new fd(view3, (byte) 2), 300L);
                            return;
                        } else if (tx3Var.n1.getVisibility() != 0) {
                            tx3Var.E0(px3Var2, tx3Var.w1, tx3Var.x1);
                            if (tx3Var.t1) {
                                px3Var2.evaluateJavascript("hideControls();", null);
                            }
                            tx3Var.b.setTranslationY(0.0f);
                            tx3Var.E();
                            return;
                        } else {
                            return;
                        }
                    case 2:
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tx3Var.y1));
                        } catch (Exception e) {
                            lf4.g(e, true);
                        }
                        Activity activity2 = tx3Var.o1;
                        if (activity2 instanceof LaunchActivity) {
                            ((LaunchActivity) activity2).H0(new fu3((byte) 5));
                        }
                        tx3Var.dismiss();
                        return;
                    default:
                        v11.u(tx3Var.o1, tx3Var.y1);
                        tx3Var.dismiss();
                        return;
                }
            }
        });
        LinearLayout linearLayout2 = new LinearLayout(activity);
        this.p1 = linearLayout2;
        linearLayout2.setVisibility(4);
        frameLayout2.addView(linearLayout2, b1f.e(-2, -1, 17));
        ImageView imageView = new ImageView(activity);
        this.s1 = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131231280);
        imageView.setContentDescription(jh6.M0(2131754803, null));
        imageView.setEnabled(false);
        imageView.setAlpha(0.5f);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        hxb.s(imageView, i4, null, mode);
        pg0 f02 = jwb.f0(jwb.x0(null, i5, false), 0, -1);
        dxb M2 = hxb.M(i5);
        imageView.setBackground(f02);
        hxb.j(imageView, f02, null, M2, null);
        linearLayout2.addView(imageView, b1f.d(48, 48.0f, 51, 0.0f, 0.0f, 4.0f, 0.0f));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final tx3 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b2 = r2;
                tx3 tx3Var = this.b;
                switch (b2) {
                    case 0:
                        tx3Var.dismiss();
                        return;
                    case 1:
                        px3 px3Var2 = tx3Var.h1;
                        dm8 a = ne3.b().a();
                        if (a != null) {
                            a.b();
                            Objects.requireNonNull(view3);
                            am.g3(new fd(view3, (byte) 2), 300L);
                            return;
                        } else if (tx3Var.n1.getVisibility() != 0) {
                            tx3Var.E0(px3Var2, tx3Var.w1, tx3Var.x1);
                            if (tx3Var.t1) {
                                px3Var2.evaluateJavascript("hideControls();", null);
                            }
                            tx3Var.b.setTranslationY(0.0f);
                            tx3Var.E();
                            return;
                        } else {
                            return;
                        }
                    case 2:
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tx3Var.y1));
                        } catch (Exception e) {
                            lf4.g(e, true);
                        }
                        Activity activity2 = tx3Var.o1;
                        if (activity2 instanceof LaunchActivity) {
                            ((LaunchActivity) activity2).H0(new fu3((byte) 5));
                        }
                        tx3Var.dismiss();
                        return;
                    default:
                        v11.u(tx3Var.o1, tx3Var.y1);
                        tx3Var.dismiss();
                        return;
                }
            }
        });
        View.OnClickListener onClickListener = new View.OnClickListener(this) {
            public final tx3 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b2 = r2;
                tx3 tx3Var = this.b;
                switch (b2) {
                    case 0:
                        tx3Var.dismiss();
                        return;
                    case 1:
                        px3 px3Var2 = tx3Var.h1;
                        dm8 a = ne3.b().a();
                        if (a != null) {
                            a.b();
                            Objects.requireNonNull(view3);
                            am.g3(new fd(view3, (byte) 2), 300L);
                            return;
                        } else if (tx3Var.n1.getVisibility() != 0) {
                            tx3Var.E0(px3Var2, tx3Var.w1, tx3Var.x1);
                            if (tx3Var.t1) {
                                px3Var2.evaluateJavascript("hideControls();", null);
                            }
                            tx3Var.b.setTranslationY(0.0f);
                            tx3Var.E();
                            return;
                        } else {
                            return;
                        }
                    case 2:
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tx3Var.y1));
                        } catch (Exception e) {
                            lf4.g(e, true);
                        }
                        Activity activity2 = tx3Var.o1;
                        if (activity2 instanceof LaunchActivity) {
                            ((LaunchActivity) activity2).H0(new fu3((byte) 5));
                        }
                        tx3Var.dismiss();
                        return;
                    default:
                        v11.u(tx3Var.o1, tx3Var.y1);
                        tx3Var.dismiss();
                        return;
                }
            }
        };
        ImageView imageView2 = new ImageView(activity);
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(2131232113);
        imageView2.setContentDescription(jh6.M0(2131751721, null));
        hxb.s(imageView2, i4, null, mode);
        pg0 f03 = jwb.f0(jwb.x0(null, i5, false), 0, -1);
        dxb M3 = hxb.M(i5);
        imageView2.setBackground(f03);
        hxb.j(imageView2, f03, null, M3, null);
        linearLayout2.addView(imageView2, b1f.e(48, 48, 51));
        imageView2.setOnClickListener(onClickListener);
        TextView textView4 = new TextView(activity);
        this.q1 = textView4;
        textView4.setTextSize(1, 14.0f);
        hxb.X(textView4, i4, null);
        textView4.setGravity(17);
        textView4.setSingleLine(true);
        textView4.setEllipsize(truncateAt);
        pg0 f04 = jwb.f0(jwb.x0(null, i5, false), 0, -1);
        dxb M4 = hxb.M(i5);
        textView4.setBackground(f04);
        hxb.j(textView4, f04, null, M4, null);
        textView4.setPadding(am.M(f), 0, am.M(f), 0);
        textView4.setText(jh6.M0(2131751726, null).toUpperCase());
        textView4.setTypeface(am.o());
        linearLayout.addView(textView4, b1f.e(-2, -1, 51));
        textView4.setOnClickListener(onClickListener);
        TextView textView5 = new TextView(activity);
        textView5.setTextSize(1, 14.0f);
        hxb.X(textView5, i4, null);
        textView5.setGravity(17);
        textView5.setSingleLine(true);
        textView5.setEllipsize(truncateAt);
        pg0 f05 = jwb.f0(jwb.x0(null, i5, false), 0, -1);
        dxb M5 = hxb.M(i5);
        textView5.setBackground(f05);
        hxb.j(textView5, f05, null, M5, null);
        textView5.setPadding(am.M(f), 0, am.M(f), 0);
        textView5.setText(jh6.M0(2131747456, null).toUpperCase());
        textView5.setTypeface(am.o());
        linearLayout.addView(textView5, b1f.e(-2, -1, 51));
        textView5.setOnClickListener(new View.OnClickListener(this) {
            public final tx3 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b2 = r2;
                tx3 tx3Var = this.b;
                switch (b2) {
                    case 0:
                        tx3Var.dismiss();
                        return;
                    case 1:
                        px3 px3Var2 = tx3Var.h1;
                        dm8 a = ne3.b().a();
                        if (a != null) {
                            a.b();
                            Objects.requireNonNull(view3);
                            am.g3(new fd(view3, (byte) 2), 300L);
                            return;
                        } else if (tx3Var.n1.getVisibility() != 0) {
                            tx3Var.E0(px3Var2, tx3Var.w1, tx3Var.x1);
                            if (tx3Var.t1) {
                                px3Var2.evaluateJavascript("hideControls();", null);
                            }
                            tx3Var.b.setTranslationY(0.0f);
                            tx3Var.E();
                            return;
                        } else {
                            return;
                        }
                    case 2:
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tx3Var.y1));
                        } catch (Exception e) {
                            lf4.g(e, true);
                        }
                        Activity activity2 = tx3Var.o1;
                        if (activity2 instanceof LaunchActivity) {
                            ((LaunchActivity) activity2).H0(new fu3((byte) 5));
                        }
                        tx3Var.dismiss();
                        return;
                    default:
                        v11.u(tx3Var.o1, tx3Var.y1);
                        tx3Var.dismiss();
                        return;
                }
            }
        });
        boolean z2 = g7d.a(str4) || g7d.a(str3);
        g7dVar.setVisibility(z2 ? 0 : 4);
        if (z2) {
            c7d c7dVar = g7dVar.g0;
            c7dVar.setVisibility(4);
            b = 0;
            c7dVar.d(false, false);
            g7dVar.j(true, false);
        } else {
            b = 0;
        }
        this.x0 = new rx3(this, z2);
        this.v1 = new nx3(b, a.b, this);
        String e = g7d.e(str4);
        if (e != null || !z2) {
            radialProgressView.setVisibility(b);
            px3Var.setVisibility(b);
            linearLayout2.setVisibility(b);
            if (e != null) {
                view.setVisibility(b);
            }
            textView4.setVisibility(4);
            px3Var.setKeepScreenOn(true);
            g7dVar.setVisibility(4);
            g7dVar.getControlsView().setVisibility(4);
            g7dVar.getTextureView().setVisibility(4);
            if (g7dVar.getTextureImageView() != null) {
                g7dVar.getTextureImageView().setVisibility(4);
            }
            if (e != null && "disabled".equals(li7.s1(this.a).n4.S0.f)) {
                imageView.setVisibility(8);
            }
        }
        boolean canDetectOrientation = this.v1.canDetectOrientation();
        nx3 nx3Var = this.v1;
        if (canDetectOrientation) {
            nx3Var.enable();
        } else {
            nx3Var.disable();
            this.v1 = null;
        }
        N1 = this;
    }

    public static void D0(e eVar, ca7 ca7Var, nk8 nk8Var, String str, String str2, String str3, String str4, int i, int i2, int i3, boolean z) {
        String str5;
        TLRPC.MessageMedia messageMedia;
        tx3 tx3Var = N1;
        if (tx3Var != null) {
            tx3Var.z0();
        }
        if (ca7Var != null && (messageMedia = ca7Var.k.media) != null && messageMedia.webpage != null) {
            str5 = g7d.e(str4);
        } else {
            str5 = null;
        }
        if (str5 != null) {
            PhotoViewer.r0().T1(null, eVar, null);
            PhotoViewer.r0().m1(ca7Var, null, null, null, null, null, null, 0, nk8Var, null, 0L, 0L, 0L, true, null, Integer.valueOf(i3));
            return;
        }
        tx3 tx3Var2 = new tx3(eVar.getParentActivity(), str, str2, str3, str4, i, i2, i3);
        tx3Var2.g0 = z;
        tx3Var2.h = z;
        tx3Var2.show();
    }

    @Override
    public final boolean A() {
        g7d g7dVar = this.i1;
        if (g7dVar.getVisibility() == 0 && g7dVar.U) {
            return false;
        }
        return true;
    }

    public final void A0() {
        int i;
        ImageView imageView;
        if (this.h1 != null && C0()) {
            if (this.J1 != this.h1) {
                g7d g7dVar = this.i1;
                if (g7dVar.V && (imageView = g7dVar.e0) != null) {
                    imageView.callOnClick();
                    return;
                }
                return;
            }
            if (a.x) {
                try {
                    this.o1.startService(new Intent(a.b, BringAppForegroundService.class));
                } catch (Throwable th) {
                    lf4.g(th, true);
                }
            }
            if (this.t1) {
                this.h1.evaluateJavascript("showControls();", null);
            }
            ViewGroup viewGroup = (ViewGroup) this.h1.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(this.h1);
            }
            jd jdVar = this.r1;
            px3 px3Var = this.h1;
            if (this.z1) {
                i = 22;
            } else {
                i = 0;
            }
            jdVar.addView(px3Var, 0, b1f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, i + 84));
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

    public final vd9 B0(boolean z, float f) {
        dm8 dm8Var;
        ep4 ep4Var;
        RectF rectF = new RectF();
        if (!z && (dm8Var = this.I1) != null && (ep4Var = dm8Var.e) != null) {
            ep4Var.g(rectF);
        } else {
            ep4.k(rectF, 1000, Math.round(1000.0f / f));
        }
        ?? obj = new Object();
        obj.a = rectF.left;
        obj.b = rectF.top;
        obj.c = rectF.width();
        obj.d = rectF.height();
        return obj;
    }

    public final boolean C0() {
        dm8 dm8Var = this.I1;
        if (dm8Var != null && dm8Var.g()) {
            return true;
        }
        return false;
    }

    @Override
    public final void E() {
        super.E();
        nx3 nx3Var = this.v1;
        if (nx3Var != null) {
            nx3Var.disable();
            this.v1 = null;
        }
    }

    public final void E0(View view, int i, int i2) {
        dm8 a = ne3.b().a();
        if (a != null) {
            a.b();
        }
        this.J1 = view;
        this.K1 = i;
        this.L1 = i2;
        dm8 h = ne3.b().h(this.M1);
        this.I1 = h;
        h.i(this.o1, null, true);
    }

    public final void F0() {
        g7d g7dVar = this.i1;
        View aspectRatioView = g7dVar.getAspectRatioView();
        int[] iArr = this.u1;
        aspectRatioView.getLocationInWindow(iArr);
        iArr[0] = iArr[0] - M();
        if (!g7dVar.f() && !this.E1) {
            TextureView textureView = g7dVar.getTextureView();
            textureView.setTranslationX(iArr[0]);
            textureView.setTranslationY(iArr[1]);
            ImageView textureImageView = g7dVar.getTextureImageView();
            if (textureImageView != null) {
                textureImageView.setTranslationX(iArr[0]);
                textureImageView.setTranslationY(iArr[1]);
            }
        }
        View controlsView = g7dVar.getControlsView();
        if (controlsView.getParent() == this.c) {
            controlsView.setTranslationY(iArr[1]);
        } else {
            controlsView.setTranslationY(0.0f);
        }
    }

    @Override
    public final void W(Configuration configuration) {
        g7d g7dVar = this.i1;
        if (g7dVar.getVisibility() == 0 && g7dVar.x && !g7dVar.f()) {
            int i = configuration.orientation;
            boolean z = g7dVar.U;
            if (i == 2) {
                if (!z && !z) {
                    g7dVar.U = true;
                    g7dVar.m();
                    g7dVar.l(false);
                }
            } else if (z && z) {
                g7dVar.U = false;
                g7dVar.m();
                g7dVar.l(false);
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
                g7d g7dVar = this.i1;
                TextureView textureView = g7dVar.d;
                ImageView imageView = g7dVar.e;
                if (imageView != null) {
                    try {
                        int width = textureView.getWidth();
                        int height = textureView.getHeight();
                        Bitmap.Config config = Bitmap.Config.ARGB_8888;
                        Bitmap a = wd1.a(width, height);
                        g7dVar.h = a;
                        g7dVar.n.getBitmap(a);
                    } catch (Throwable th) {
                        Bitmap bitmap = g7dVar.h;
                        if (bitmap != null) {
                            bitmap.recycle();
                            g7dVar.h = null;
                        }
                        lf4.g(th, true);
                    }
                    if (g7dVar.h != null) {
                        imageView.setVisibility(0);
                        imageView.setImageBitmap(g7dVar.h);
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
        g7d g7dVar = this.i1;
        if (view == g7dVar.getControlsView()) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.width = g7dVar.getMeasuredWidth();
            int measuredHeight = g7dVar.getAspectRatioView().getMeasuredHeight();
            if (g7dVar.U) {
                M = 0;
            } else {
                M = am.M(10.0f);
            }
            layoutParams.height = measuredHeight + M;
        }
        return false;
    }

    public final void y0() {
        dm8 dm8Var = this.I1;
        if (dm8Var != null) {
            this.I1 = null;
            dm8Var.a(new jn0((byte) 10));
            dm8Var.h();
        }
    }

    public final void z0() {
        px3 px3Var = this.h1;
        if (px3Var != null && px3Var.getVisibility() == 0) {
            this.r1.removeView(px3Var);
            px3Var.stopLoading();
            px3Var.loadUrl("about:blank");
            px3Var.destroy();
        }
        dm8 dm8Var = this.I1;
        if (dm8Var != null) {
            this.I1 = null;
            dm8Var.b();
        }
        g7d g7dVar = this.i1;
        if (g7dVar != null) {
            g7dVar.b();
        }
        N1 = null;
        E();
    }
}
