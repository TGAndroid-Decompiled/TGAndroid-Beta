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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
public final class px3 extends sy0 {
    public static px3 Q1;
    public final int A1;
    public final String B1;
    public final boolean C1;
    public final String D1;
    public int E1;
    public boolean F1;
    public boolean G1;
    public boolean H1;
    public int I1;
    public final int J1;
    public final kx3 K1;
    public vj8 L1;
    public View M1;
    public int N1;
    public int O1;
    public final lh3 P1;
    public final lx3 k1;
    public final n7g l1;
    public View m1;
    public final FrameLayout n1;
    public WebChromeClient.CustomViewCallback o1;
    public final View p1;
    public final RadialProgressView q1;
    public final Activity r1;
    public final LinearLayout s1;
    public final TextView t1;
    public final ke u1;
    public final ImageView v1;
    public boolean w1;
    public final int[] x1;
    public jx3 y1;
    public final int z1;

    public px3(Activity activity, String str, String str2, String str3, String str4, int i, int i2, int i3) {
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
        this.x1 = new int[2];
        this.E1 = -2;
        this.K1 = new kx3(this);
        this.P1 = new lh3(this, (byte) 2);
        this.X = true;
        this.w0 = false;
        this.x0 = false;
        this.J1 = i3;
        if (qp8.B(activity)) {
            this.r1 = activity;
        }
        this.D1 = str4;
        if (str2 != null && str2.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        this.C1 = z;
        this.B1 = str3;
        this.z1 = i;
        this.A1 = i2;
        if (i == 0 || i2 == 0) {
            Point point = pm.q;
            this.z1 = point.x;
            this.A1 = point.y / 2;
        }
        FrameLayout frameLayout = new FrameLayout(activity);
        this.n1 = frameLayout;
        frameLayout.setKeepScreenOn(true);
        frameLayout.setBackgroundColor(-16777216);
        frameLayout.setFitsSystemWindows(true);
        frameLayout.setOnTouchListener(new n42((byte) 5));
        this.c.addView(frameLayout, g2i.c(-1.0f, -1));
        frameLayout.setVisibility(4);
        ke keVar = new ke((byte) 18, activity, this);
        this.u1 = keVar;
        keVar.setOnTouchListener(new n42((byte) 6));
        this.Q = keVar;
        lx3 lx3Var = new lx3(this, activity, activity, (byte) 0);
        this.k1 = lx3Var;
        lx3Var.getSettings().setJavaScriptEnabled(true);
        lx3Var.getSettings().setDomStorageEnabled(true);
        lx3Var.getSettings().setMediaPlaybackRequiresUserGesture(false);
        lx3Var.getSettings().setMixedContentMode(0);
        CookieManager.getInstance().setAcceptThirdPartyCookies(lx3Var, true);
        lx3Var.setWebChromeClient(new zv(this, (byte) 1));
        lx3Var.setWebViewClient(new aw(this, (byte) 1));
        if (z) {
            i4 = 22;
        } else {
            i4 = 0;
        }
        keVar.addView(lx3Var, g2i.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, i4 + 84));
        n7g n7gVar = new n7g(activity, true, new mx3(this));
        this.l1 = n7gVar;
        n7gVar.setVisibility(4);
        if (z) {
            i5 = 22;
        } else {
            i5 = 0;
        }
        keVar.addView(n7gVar, g2i.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, i5 + 74));
        View view = new View(activity);
        this.p1 = view;
        view.setBackgroundColor(-16777216);
        view.setVisibility(4);
        if (z) {
            i6 = 22;
        } else {
            i6 = 0;
        }
        keVar.addView(view, g2i.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, i6 + 84));
        RadialProgressView radialProgressView = new RadialProgressView(activity, null);
        this.q1 = radialProgressView;
        radialProgressView.setVisibility(4);
        if (z) {
            i7 = 22;
        } else {
            i7 = 0;
        }
        keVar.addView(radialProgressView, g2i.d(-2, -2.0f, 17, 0.0f, 0.0f, 0.0f, (i7 + 84) / 2));
        if (z) {
            TextView textView = new TextView(activity);
            f = 18.0f;
            textView.setTextSize(1, 16.0f);
            bwe.X(textView, ave.d5, null);
            textView.setText(str2);
            textView.setSingleLine(true);
            textView.setTypeface(pm.o());
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setPadding(pm.M(18.0f), 0, pm.M(18.0f), 0);
            keVar.addView(textView, g2i.d(-1, -2.0f, 83, 0.0f, 0.0f, 0.0f, 77.0f));
        } else {
            f = 18.0f;
        }
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        bwe.X(textView2, ave.j5, null);
        textView2.setText(str);
        textView2.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        textView2.setPadding(pm.M(f), 0, pm.M(f), 0);
        keVar.addView(textView2, g2i.d(-1, -2.0f, 83, 0.0f, 0.0f, 0.0f, 57.0f));
        View view2 = new View(activity);
        bwe.h(ave.E5, null, view2);
        keVar.addView(view2, new FrameLayout.LayoutParams(-1, 1, 83));
        ((FrameLayout.LayoutParams) view2.getLayoutParams()).bottomMargin = pm.M(48.0f);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        bwe.h(ave.b5, null, frameLayout2);
        keVar.addView(frameLayout2, g2i.e(-1, 48, 83));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        frameLayout2.addView(linearLayout, g2i.e(-2, -1, 53));
        TextView textView3 = new TextView(activity);
        textView3.setTextSize(1, 14.0f);
        int i9 = ave.i5;
        bwe.X(textView3, i9, null);
        textView3.setGravity(17);
        textView3.setSingleLine(true);
        textView3.setEllipsize(truncateAt);
        int i10 = ave.C5;
        rq9 d0 = ave.d0(ave.v0(null, i10, false), 0, -1);
        xve M = bwe.M(i10);
        textView3.setBackground(d0);
        bwe.j(textView3, d0, null, M, null);
        textView3.setPadding(pm.M(f), 0, pm.M(f), 0);
        textView3.setText(rf6.M0(2131751964, null).toUpperCase());
        textView3.setTypeface(pm.o());
        frameLayout2.addView(textView3, g2i.r(-2, -1, 51));
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final px3 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b2 = r2;
                px3 px3Var = this.b;
                switch (b2) {
                    case 0:
                        px3Var.dismiss();
                        return;
                    case 1:
                        lx3 lx3Var2 = px3Var.k1;
                        vj8 a = gd3.c().a();
                        if (a != null) {
                            a.b();
                            Objects.requireNonNull(view3);
                            pm.i3(new fe(view3, (byte) 2), 300L);
                            return;
                        } else if (px3Var.q1.getVisibility() != 0) {
                            px3Var.E0(lx3Var2, px3Var.z1, px3Var.A1);
                            if (px3Var.w1) {
                                lx3Var2.evaluateJavascript("hideControls();", null);
                            }
                            px3Var.b.setTranslationY(0.0f);
                            px3Var.C();
                            return;
                        } else {
                            return;
                        }
                    case 2:
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", px3Var.B1));
                        } catch (Exception e) {
                            qe4.g(e, true);
                        }
                        Activity activity2 = px3Var.r1;
                        if (activity2 instanceof LaunchActivity) {
                            ((LaunchActivity) activity2).I0(new lq3((byte) 10));
                        }
                        px3Var.dismiss();
                        return;
                    default:
                        j4h.u(px3Var.r1, px3Var.B1);
                        px3Var.dismiss();
                        return;
                }
            }
        });
        LinearLayout linearLayout2 = new LinearLayout(activity);
        this.s1 = linearLayout2;
        linearLayout2.setVisibility(4);
        frameLayout2.addView(linearLayout2, g2i.e(-2, -1, 17));
        ImageView imageView = new ImageView(activity);
        this.v1 = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131231283);
        imageView.setContentDescription(rf6.M0(2131754803, null));
        imageView.setEnabled(false);
        imageView.setAlpha(0.5f);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        bwe.s(imageView, i9, null, mode);
        rq9 d02 = ave.d0(ave.v0(null, i10, false), 0, -1);
        xve M2 = bwe.M(i10);
        imageView.setBackground(d02);
        bwe.j(imageView, d02, null, M2, null);
        linearLayout2.addView(imageView, g2i.d(48, 48.0f, 51, 0.0f, 0.0f, 4.0f, 0.0f));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final px3 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b2 = r2;
                px3 px3Var = this.b;
                switch (b2) {
                    case 0:
                        px3Var.dismiss();
                        return;
                    case 1:
                        lx3 lx3Var2 = px3Var.k1;
                        vj8 a = gd3.c().a();
                        if (a != null) {
                            a.b();
                            Objects.requireNonNull(view3);
                            pm.i3(new fe(view3, (byte) 2), 300L);
                            return;
                        } else if (px3Var.q1.getVisibility() != 0) {
                            px3Var.E0(lx3Var2, px3Var.z1, px3Var.A1);
                            if (px3Var.w1) {
                                lx3Var2.evaluateJavascript("hideControls();", null);
                            }
                            px3Var.b.setTranslationY(0.0f);
                            px3Var.C();
                            return;
                        } else {
                            return;
                        }
                    case 2:
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", px3Var.B1));
                        } catch (Exception e) {
                            qe4.g(e, true);
                        }
                        Activity activity2 = px3Var.r1;
                        if (activity2 instanceof LaunchActivity) {
                            ((LaunchActivity) activity2).I0(new lq3((byte) 10));
                        }
                        px3Var.dismiss();
                        return;
                    default:
                        j4h.u(px3Var.r1, px3Var.B1);
                        px3Var.dismiss();
                        return;
                }
            }
        });
        View.OnClickListener onClickListener = new View.OnClickListener(this) {
            public final px3 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b2 = r2;
                px3 px3Var = this.b;
                switch (b2) {
                    case 0:
                        px3Var.dismiss();
                        return;
                    case 1:
                        lx3 lx3Var2 = px3Var.k1;
                        vj8 a = gd3.c().a();
                        if (a != null) {
                            a.b();
                            Objects.requireNonNull(view3);
                            pm.i3(new fe(view3, (byte) 2), 300L);
                            return;
                        } else if (px3Var.q1.getVisibility() != 0) {
                            px3Var.E0(lx3Var2, px3Var.z1, px3Var.A1);
                            if (px3Var.w1) {
                                lx3Var2.evaluateJavascript("hideControls();", null);
                            }
                            px3Var.b.setTranslationY(0.0f);
                            px3Var.C();
                            return;
                        } else {
                            return;
                        }
                    case 2:
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", px3Var.B1));
                        } catch (Exception e) {
                            qe4.g(e, true);
                        }
                        Activity activity2 = px3Var.r1;
                        if (activity2 instanceof LaunchActivity) {
                            ((LaunchActivity) activity2).I0(new lq3((byte) 10));
                        }
                        px3Var.dismiss();
                        return;
                    default:
                        j4h.u(px3Var.r1, px3Var.B1);
                        px3Var.dismiss();
                        return;
                }
            }
        };
        ImageView imageView2 = new ImageView(activity);
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(2131232118);
        imageView2.setContentDescription(rf6.M0(2131751685, null));
        bwe.s(imageView2, i9, null, mode);
        rq9 d03 = ave.d0(ave.v0(null, i10, false), 0, -1);
        xve M3 = bwe.M(i10);
        imageView2.setBackground(d03);
        bwe.j(imageView2, d03, null, M3, null);
        linearLayout2.addView(imageView2, g2i.e(48, 48, 51));
        imageView2.setOnClickListener(onClickListener);
        TextView textView4 = new TextView(activity);
        this.t1 = textView4;
        textView4.setTextSize(1, 14.0f);
        bwe.X(textView4, i9, null);
        textView4.setGravity(17);
        textView4.setSingleLine(true);
        textView4.setEllipsize(truncateAt);
        rq9 d04 = ave.d0(ave.v0(null, i10, false), 0, -1);
        xve M4 = bwe.M(i10);
        textView4.setBackground(d04);
        bwe.j(textView4, d04, null, M4, null);
        textView4.setPadding(pm.M(f), 0, pm.M(f), 0);
        textView4.setText(rf6.M0(2131751690, null).toUpperCase());
        textView4.setTypeface(pm.o());
        linearLayout.addView(textView4, g2i.e(-2, -1, 51));
        textView4.setOnClickListener(onClickListener);
        TextView textView5 = new TextView(activity);
        textView5.setTextSize(1, 14.0f);
        bwe.X(textView5, i9, null);
        textView5.setGravity(17);
        textView5.setSingleLine(true);
        textView5.setEllipsize(truncateAt);
        rq9 d05 = ave.d0(ave.v0(null, i10, false), 0, -1);
        xve M5 = bwe.M(i10);
        textView5.setBackground(d05);
        bwe.j(textView5, d05, null, M5, null);
        textView5.setPadding(pm.M(f), 0, pm.M(f), 0);
        textView5.setText(rf6.M0(2131747330, null).toUpperCase());
        textView5.setTypeface(pm.o());
        linearLayout.addView(textView5, g2i.e(-2, -1, 51));
        textView5.setOnClickListener(new View.OnClickListener(this) {
            public final px3 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b2 = r2;
                px3 px3Var = this.b;
                switch (b2) {
                    case 0:
                        px3Var.dismiss();
                        return;
                    case 1:
                        lx3 lx3Var2 = px3Var.k1;
                        vj8 a = gd3.c().a();
                        if (a != null) {
                            a.b();
                            Objects.requireNonNull(view3);
                            pm.i3(new fe(view3, (byte) 2), 300L);
                            return;
                        } else if (px3Var.q1.getVisibility() != 0) {
                            px3Var.E0(lx3Var2, px3Var.z1, px3Var.A1);
                            if (px3Var.w1) {
                                lx3Var2.evaluateJavascript("hideControls();", null);
                            }
                            px3Var.b.setTranslationY(0.0f);
                            px3Var.C();
                            return;
                        } else {
                            return;
                        }
                    case 2:
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", px3Var.B1));
                        } catch (Exception e) {
                            qe4.g(e, true);
                        }
                        Activity activity2 = px3Var.r1;
                        if (activity2 instanceof LaunchActivity) {
                            ((LaunchActivity) activity2).I0(new lq3((byte) 10));
                        }
                        px3Var.dismiss();
                        return;
                    default:
                        j4h.u(px3Var.r1, px3Var.B1);
                        px3Var.dismiss();
                        return;
                }
            }
        });
        if (!n7g.a(str4) && !n7g.a(str3)) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            i8 = 0;
        } else {
            i8 = 4;
        }
        n7gVar.setVisibility(i8);
        if (z2) {
            j7g j7gVar = n7gVar.j0;
            j7gVar.setVisibility(4);
            b = 0;
            j7gVar.d(false, false);
            n7gVar.j(true, false);
        } else {
            b = 0;
        }
        this.A0 = new nx3(this, z2);
        this.y1 = new jx3(b, a.b, this);
        String e = n7g.e(str4);
        if (e != null || !z2) {
            radialProgressView.setVisibility(b);
            lx3Var.setVisibility(b);
            linearLayout2.setVisibility(b);
            if (e != null) {
                view.setVisibility(b);
            }
            textView4.setVisibility(4);
            lx3Var.setKeepScreenOn(true);
            n7gVar.setVisibility(4);
            n7gVar.getControlsView().setVisibility(4);
            n7gVar.getTextureView().setVisibility(4);
            if (n7gVar.getTextureImageView() != null) {
                n7gVar.getTextureImageView().setVisibility(4);
            }
            if (e != null && "disabled".equals((String) gg7.w1(this.a).r4.a1.g)) {
                imageView.setVisibility(8);
            }
        }
        boolean canDetectOrientation = this.y1.canDetectOrientation();
        jx3 jx3Var = this.y1;
        if (canDetectOrientation) {
            jx3Var.enable();
        } else {
            jx3Var.disable();
            this.y1 = null;
        }
        Q1 = this;
    }

    public static void D0(e eVar, z77 z77Var, ei8 ei8Var, String str, String str2, String str3, String str4, int i, int i2, int i3, boolean z) {
        String str5;
        mfc mfcVar;
        px3 px3Var = Q1;
        if (px3Var != null) {
            px3Var.z0();
        }
        if (z77Var != null && (mfcVar = z77Var.k.media) != null && mfcVar.webpage != null) {
            str5 = n7g.e(str4);
        } else {
            str5 = null;
        }
        if (str5 != null) {
            PhotoViewer.q0().U1(null, eVar, null);
            PhotoViewer.q0().n1(z77Var, null, null, null, null, null, null, 0, ei8Var, null, 0L, 0L, 0L, true, null, Integer.valueOf(i3));
            return;
        }
        px3 px3Var2 = new px3(eVar.getParentActivity(), str, str2, str3, str4, i, i2, i3);
        px3Var2.j0 = z;
        px3Var2.h = z;
        px3Var2.show();
    }

    @Override
    public final boolean A() {
        if (this.n1.getVisibility() != 0) {
            return true;
        }
        return false;
    }

    public final void A0() {
        int i;
        ImageView imageView;
        if (this.k1 != null && C0()) {
            if (this.M1 != this.k1) {
                n7g n7gVar = this.l1;
                if (n7gVar.b0 && (imageView = n7gVar.h0) != null) {
                    imageView.callOnClick();
                    return;
                }
                return;
            }
            if (a.x) {
                try {
                    this.r1.startService(new Intent(a.b, BringAppForegroundService.class));
                } catch (Throwable th) {
                    qe4.g(th, true);
                }
            }
            if (this.w1) {
                this.k1.evaluateJavascript("showControls();", null);
            }
            ViewGroup viewGroup = (ViewGroup) this.k1.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(this.k1);
            }
            ke keVar = this.u1;
            lx3 lx3Var = this.k1;
            if (this.C1) {
                i = 22;
            } else {
                i = 0;
            }
            keVar.addView(lx3Var, 0, g2i.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, i + 84));
            this.g0 = true;
            show();
            y0();
        }
    }

    public final pa9 B0(boolean z, float f) {
        vj8 vj8Var;
        do4 do4Var;
        RectF rectF = new RectF();
        if (!z && (vj8Var = this.L1) != null && (do4Var = vj8Var.e) != null) {
            do4Var.g(rectF);
        } else {
            do4.k(rectF, 1000, Math.round(1000.0f / f));
        }
        ?? obj = new Object();
        obj.a = rectF.left;
        obj.b = rectF.top;
        obj.c = rectF.width();
        obj.d = rectF.height();
        return obj;
    }

    @Override
    public final void C() {
        super.C();
        jx3 jx3Var = this.y1;
        if (jx3Var != null) {
            jx3Var.disable();
            this.y1 = null;
        }
    }

    public final boolean C0() {
        vj8 vj8Var = this.L1;
        if (vj8Var != null && vj8Var.g()) {
            return true;
        }
        return false;
    }

    public final void E0(View view, int i, int i2) {
        vj8 a = gd3.c().a();
        if (a != null) {
            a.b();
        }
        this.M1 = view;
        this.N1 = i;
        this.O1 = i2;
        vj8 h = gd3.c().h(this.P1);
        this.L1 = h;
        h.i(this.r1, null, true);
    }

    public final void F0() {
        n7g n7gVar = this.l1;
        View aspectRatioView = n7gVar.getAspectRatioView();
        int[] iArr = this.x1;
        aspectRatioView.getLocationInWindow(iArr);
        iArr[0] = iArr[0] - L();
        if (!n7gVar.f() && !this.H1) {
            TextureView textureView = n7gVar.getTextureView();
            textureView.setTranslationX(iArr[0]);
            textureView.setTranslationY(iArr[1]);
            ImageView textureImageView = n7gVar.getTextureImageView();
            if (textureImageView != null) {
                textureImageView.setTranslationX(iArr[0]);
                textureImageView.setTranslationY(iArr[1]);
            }
        }
        View controlsView = n7gVar.getControlsView();
        if (controlsView.getParent() == this.c) {
            controlsView.setTranslationY(iArr[1]);
        } else {
            controlsView.setTranslationY(0.0f);
        }
    }

    @Override
    public final void W(Configuration configuration) {
        n7g n7gVar = this.l1;
        if (n7gVar.getVisibility() == 0 && n7gVar.x && !n7gVar.f()) {
            int i = configuration.orientation;
            boolean z = n7gVar.a0;
            if (i == 2) {
                if (!z && !z) {
                    n7gVar.a0 = true;
                    n7gVar.m();
                    n7gVar.l(false);
                }
            } else if (z && z) {
                n7gVar.a0 = false;
                n7gVar.m();
                n7gVar.l(false);
            }
        }
    }

    @Override
    public final void X() {
        int i = this.I1;
        if (i != 0) {
            int i2 = i - 1;
            this.I1 = i2;
            if (i2 == 0) {
                n7g n7gVar = this.l1;
                TextureView textureView = n7gVar.d;
                ImageView imageView = n7gVar.e;
                if (imageView != null) {
                    try {
                        int width = textureView.getWidth();
                        int height = textureView.getHeight();
                        Bitmap.Config config = Bitmap.Config.ARGB_8888;
                        Bitmap a = pz2.a(width, height);
                        n7gVar.h = a;
                        n7gVar.n.getBitmap(a);
                    } catch (Throwable th) {
                        Bitmap bitmap = n7gVar.h;
                        if (bitmap != null) {
                            bitmap.recycle();
                            n7gVar.h = null;
                        }
                        qe4.g(th, true);
                    }
                    if (n7gVar.h != null) {
                        imageView.setVisibility(0);
                        imageView.setImageBitmap(n7gVar.h);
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
        if (view == this.l1.getControlsView()) {
            F0();
            return false;
        }
        return false;
    }

    @Override
    public final boolean e0(View view) {
        int M;
        n7g n7gVar = this.l1;
        if (view == n7gVar.getControlsView()) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.width = n7gVar.getMeasuredWidth();
            int measuredHeight = n7gVar.getAspectRatioView().getMeasuredHeight();
            if (n7gVar.a0) {
                M = 0;
            } else {
                M = pm.M(10.0f);
            }
            layoutParams.height = measuredHeight + M;
        }
        return false;
    }

    public final void y0() {
        vj8 vj8Var = this.L1;
        if (vj8Var != null) {
            this.L1 = null;
            vj8Var.a(new un0((byte) 10));
            vj8Var.h();
        }
    }

    @Override
    public final boolean z() {
        n7g n7gVar = this.l1;
        if (n7gVar.getVisibility() == 0 && n7gVar.a0) {
            return false;
        }
        return true;
    }

    public final void z0() {
        lx3 lx3Var = this.k1;
        if (lx3Var != null && lx3Var.getVisibility() == 0) {
            this.u1.removeView(lx3Var);
            lx3Var.stopLoading();
            lx3Var.loadUrl("about:blank");
            lx3Var.destroy();
        }
        vj8 vj8Var = this.L1;
        if (vj8Var != null) {
            this.L1 = null;
            vj8Var.b();
        }
        n7g n7gVar = this.l1;
        if (n7gVar != null) {
            n7gVar.b();
        }
        Q1 = null;
        C();
    }
}
