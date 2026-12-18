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
public final class f14 extends jz0 {
    public static f14 Q1;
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
    public final a14 K1;
    public zt8 L1;
    public View M1;
    public int N1;
    public int O1;
    public final ah3 P1;
    public final b14 k1;
    public final vjd l1;
    public View m1;
    public final FrameLayout n1;
    public WebChromeClient.CustomViewCallback o1;
    public final View p1;
    public final RadialProgressView q1;
    public final Activity r1;
    public final LinearLayout s1;
    public final TextView t1;
    public final ld u1;
    public final ImageView v1;
    public boolean w1;
    public final int[] x1;
    public z04 y1;
    public final int z1;

    public f14(Activity activity, String str, String str2, String str3, String str4, int i, int i2, int i3) {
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
        this.K1 = new a14(this);
        this.P1 = new ah3(this);
        this.X = true;
        this.w0 = false;
        this.x0 = false;
        this.J1 = i3;
        if (wz8.B(activity)) {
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
            Point point = cm.q;
            this.z1 = point.x;
            this.A1 = point.y / 2;
        }
        FrameLayout frameLayout = new FrameLayout(activity);
        this.n1 = frameLayout;
        frameLayout.setKeepScreenOn(true);
        frameLayout.setBackgroundColor(-16777216);
        frameLayout.setFitsSystemWindows(true);
        frameLayout.setOnTouchListener(new a72((byte) 5));
        this.c.addView(frameLayout, zdf.c(-1.0f, -1));
        frameLayout.setVisibility(4);
        ld ldVar = new ld((byte) 17, activity, this);
        this.u1 = ldVar;
        ldVar.setOnTouchListener(new a72((byte) 6));
        this.Q = ldVar;
        b14 b14Var = new b14(this, activity, activity, (byte) 0);
        this.k1 = b14Var;
        b14Var.getSettings().setJavaScriptEnabled(true);
        b14Var.getSettings().setDomStorageEnabled(true);
        b14Var.getSettings().setMediaPlaybackRequiresUserGesture(false);
        b14Var.getSettings().setMixedContentMode(0);
        CookieManager.getInstance().setAcceptThirdPartyCookies(b14Var, true);
        b14Var.setWebChromeClient(new qv(this, (byte) 1));
        b14Var.setWebViewClient(new rv(this, (byte) 1));
        if (z) {
            i4 = 22;
        } else {
            i4 = 0;
        }
        ldVar.addView(b14Var, zdf.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, i4 + 84));
        vjd vjdVar = new vjd(activity, true, new c14(this));
        this.l1 = vjdVar;
        vjdVar.setVisibility(4);
        if (z) {
            i5 = 22;
        } else {
            i5 = 0;
        }
        ldVar.addView(vjdVar, zdf.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, i5 + 74));
        View view = new View(activity);
        this.p1 = view;
        view.setBackgroundColor(-16777216);
        view.setVisibility(4);
        if (z) {
            i6 = 22;
        } else {
            i6 = 0;
        }
        ldVar.addView(view, zdf.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, i6 + 84));
        RadialProgressView radialProgressView = new RadialProgressView(activity, null);
        this.q1 = radialProgressView;
        radialProgressView.setVisibility(4);
        if (z) {
            i7 = 22;
        } else {
            i7 = 0;
        }
        ldVar.addView(radialProgressView, zdf.d(-2, -2.0f, 17, 0.0f, 0.0f, 0.0f, (i7 + 84) / 2));
        if (z) {
            TextView textView = new TextView(activity);
            f = 18.0f;
            textView.setTextSize(1, 16.0f);
            m7c.X(textView, j6c.d5, null);
            textView.setText(str2);
            textView.setSingleLine(true);
            textView.setTypeface(cm.o());
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setPadding(cm.M(18.0f), 0, cm.M(18.0f), 0);
            ldVar.addView(textView, zdf.d(-1, -2.0f, 83, 0.0f, 0.0f, 0.0f, 77.0f));
        } else {
            f = 18.0f;
        }
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        m7c.X(textView2, j6c.j5, null);
        textView2.setText(str);
        textView2.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        textView2.setPadding(cm.M(f), 0, cm.M(f), 0);
        ldVar.addView(textView2, zdf.d(-1, -2.0f, 83, 0.0f, 0.0f, 0.0f, 57.0f));
        View view2 = new View(activity);
        m7c.h(j6c.E5, null, view2);
        ldVar.addView(view2, new FrameLayout.LayoutParams(-1, 1, 83));
        ((FrameLayout.LayoutParams) view2.getLayoutParams()).bottomMargin = cm.M(48.0f);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        m7c.h(j6c.b5, null, frameLayout2);
        ldVar.addView(frameLayout2, zdf.e(-1, 48, 83));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        frameLayout2.addView(linearLayout, zdf.e(-2, -1, 53));
        TextView textView3 = new TextView(activity);
        textView3.setTextSize(1, 14.0f);
        int i9 = j6c.i5;
        m7c.X(textView3, i9, null);
        textView3.setGravity(17);
        textView3.setSingleLine(true);
        textView3.setEllipsize(truncateAt);
        int i10 = j6c.C5;
        w2a c0 = j6c.c0(j6c.v0(null, i10, false), 0, -1);
        i7c M = m7c.M(i10);
        textView3.setBackground(c0);
        m7c.j(textView3, c0, null, M, null);
        textView3.setPadding(cm.M(f), 0, cm.M(f), 0);
        textView3.setText(on6.M0(2131752000, null).toUpperCase());
        textView3.setTypeface(cm.o());
        frameLayout2.addView(textView3, zdf.r(-2, -1, 51));
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final f14 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b2 = r2;
                f14 f14Var = this.b;
                switch (b2) {
                    case 0:
                        f14Var.dismiss();
                        return;
                    case 1:
                        b14 b14Var2 = f14Var.k1;
                        zt8 a = vg3.c().a();
                        if (a != null) {
                            a.b();
                            Objects.requireNonNull(view3);
                            cm.g3(new gd(view3, (byte) 2), 300L);
                            return;
                        } else if (f14Var.q1.getVisibility() != 0) {
                            f14Var.E0(b14Var2, f14Var.z1, f14Var.A1);
                            if (f14Var.w1) {
                                b14Var2.evaluateJavascript("hideControls();", null);
                            }
                            f14Var.b.setTranslationY(0.0f);
                            f14Var.C();
                            return;
                        } else {
                            return;
                        }
                    case 2:
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", f14Var.B1));
                        } catch (Exception e) {
                            pj4.g(e, true);
                        }
                        Activity activity2 = f14Var.r1;
                        if (activity2 instanceof LaunchActivity) {
                            ((LaunchActivity) activity2).H0(new au3((byte) 10));
                        }
                        f14Var.dismiss();
                        return;
                    default:
                        l21.u(f14Var.r1, f14Var.B1);
                        f14Var.dismiss();
                        return;
                }
            }
        });
        LinearLayout linearLayout2 = new LinearLayout(activity);
        this.s1 = linearLayout2;
        linearLayout2.setVisibility(4);
        frameLayout2.addView(linearLayout2, zdf.e(-2, -1, 17));
        ImageView imageView = new ImageView(activity);
        this.v1 = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131231282);
        imageView.setContentDescription(on6.M0(2131754803, null));
        imageView.setEnabled(false);
        imageView.setAlpha(0.5f);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        m7c.s(imageView, i9, null, mode);
        w2a c02 = j6c.c0(j6c.v0(null, i10, false), 0, -1);
        i7c M2 = m7c.M(i10);
        imageView.setBackground(c02);
        m7c.j(imageView, c02, null, M2, null);
        linearLayout2.addView(imageView, zdf.d(48, 48.0f, 51, 0.0f, 0.0f, 4.0f, 0.0f));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final f14 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b2 = r2;
                f14 f14Var = this.b;
                switch (b2) {
                    case 0:
                        f14Var.dismiss();
                        return;
                    case 1:
                        b14 b14Var2 = f14Var.k1;
                        zt8 a = vg3.c().a();
                        if (a != null) {
                            a.b();
                            Objects.requireNonNull(view3);
                            cm.g3(new gd(view3, (byte) 2), 300L);
                            return;
                        } else if (f14Var.q1.getVisibility() != 0) {
                            f14Var.E0(b14Var2, f14Var.z1, f14Var.A1);
                            if (f14Var.w1) {
                                b14Var2.evaluateJavascript("hideControls();", null);
                            }
                            f14Var.b.setTranslationY(0.0f);
                            f14Var.C();
                            return;
                        } else {
                            return;
                        }
                    case 2:
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", f14Var.B1));
                        } catch (Exception e) {
                            pj4.g(e, true);
                        }
                        Activity activity2 = f14Var.r1;
                        if (activity2 instanceof LaunchActivity) {
                            ((LaunchActivity) activity2).H0(new au3((byte) 10));
                        }
                        f14Var.dismiss();
                        return;
                    default:
                        l21.u(f14Var.r1, f14Var.B1);
                        f14Var.dismiss();
                        return;
                }
            }
        });
        View.OnClickListener onClickListener = new View.OnClickListener(this) {
            public final f14 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b2 = r2;
                f14 f14Var = this.b;
                switch (b2) {
                    case 0:
                        f14Var.dismiss();
                        return;
                    case 1:
                        b14 b14Var2 = f14Var.k1;
                        zt8 a = vg3.c().a();
                        if (a != null) {
                            a.b();
                            Objects.requireNonNull(view3);
                            cm.g3(new gd(view3, (byte) 2), 300L);
                            return;
                        } else if (f14Var.q1.getVisibility() != 0) {
                            f14Var.E0(b14Var2, f14Var.z1, f14Var.A1);
                            if (f14Var.w1) {
                                b14Var2.evaluateJavascript("hideControls();", null);
                            }
                            f14Var.b.setTranslationY(0.0f);
                            f14Var.C();
                            return;
                        } else {
                            return;
                        }
                    case 2:
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", f14Var.B1));
                        } catch (Exception e) {
                            pj4.g(e, true);
                        }
                        Activity activity2 = f14Var.r1;
                        if (activity2 instanceof LaunchActivity) {
                            ((LaunchActivity) activity2).H0(new au3((byte) 10));
                        }
                        f14Var.dismiss();
                        return;
                    default:
                        l21.u(f14Var.r1, f14Var.B1);
                        f14Var.dismiss();
                        return;
                }
            }
        };
        ImageView imageView2 = new ImageView(activity);
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(2131232117);
        imageView2.setContentDescription(on6.M0(2131751721, null));
        m7c.s(imageView2, i9, null, mode);
        w2a c03 = j6c.c0(j6c.v0(null, i10, false), 0, -1);
        i7c M3 = m7c.M(i10);
        imageView2.setBackground(c03);
        m7c.j(imageView2, c03, null, M3, null);
        linearLayout2.addView(imageView2, zdf.e(48, 48, 51));
        imageView2.setOnClickListener(onClickListener);
        TextView textView4 = new TextView(activity);
        this.t1 = textView4;
        textView4.setTextSize(1, 14.0f);
        m7c.X(textView4, i9, null);
        textView4.setGravity(17);
        textView4.setSingleLine(true);
        textView4.setEllipsize(truncateAt);
        w2a c04 = j6c.c0(j6c.v0(null, i10, false), 0, -1);
        i7c M4 = m7c.M(i10);
        textView4.setBackground(c04);
        m7c.j(textView4, c04, null, M4, null);
        textView4.setPadding(cm.M(f), 0, cm.M(f), 0);
        textView4.setText(on6.M0(2131751726, null).toUpperCase());
        textView4.setTypeface(cm.o());
        linearLayout.addView(textView4, zdf.e(-2, -1, 51));
        textView4.setOnClickListener(onClickListener);
        TextView textView5 = new TextView(activity);
        textView5.setTextSize(1, 14.0f);
        m7c.X(textView5, i9, null);
        textView5.setGravity(17);
        textView5.setSingleLine(true);
        textView5.setEllipsize(truncateAt);
        w2a c05 = j6c.c0(j6c.v0(null, i10, false), 0, -1);
        i7c M5 = m7c.M(i10);
        textView5.setBackground(c05);
        m7c.j(textView5, c05, null, M5, null);
        textView5.setPadding(cm.M(f), 0, cm.M(f), 0);
        textView5.setText(on6.M0(2131747404, null).toUpperCase());
        textView5.setTypeface(cm.o());
        linearLayout.addView(textView5, zdf.e(-2, -1, 51));
        textView5.setOnClickListener(new View.OnClickListener(this) {
            public final f14 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b2 = r2;
                f14 f14Var = this.b;
                switch (b2) {
                    case 0:
                        f14Var.dismiss();
                        return;
                    case 1:
                        b14 b14Var2 = f14Var.k1;
                        zt8 a = vg3.c().a();
                        if (a != null) {
                            a.b();
                            Objects.requireNonNull(view3);
                            cm.g3(new gd(view3, (byte) 2), 300L);
                            return;
                        } else if (f14Var.q1.getVisibility() != 0) {
                            f14Var.E0(b14Var2, f14Var.z1, f14Var.A1);
                            if (f14Var.w1) {
                                b14Var2.evaluateJavascript("hideControls();", null);
                            }
                            f14Var.b.setTranslationY(0.0f);
                            f14Var.C();
                            return;
                        } else {
                            return;
                        }
                    case 2:
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", f14Var.B1));
                        } catch (Exception e) {
                            pj4.g(e, true);
                        }
                        Activity activity2 = f14Var.r1;
                        if (activity2 instanceof LaunchActivity) {
                            ((LaunchActivity) activity2).H0(new au3((byte) 10));
                        }
                        f14Var.dismiss();
                        return;
                    default:
                        l21.u(f14Var.r1, f14Var.B1);
                        f14Var.dismiss();
                        return;
                }
            }
        });
        if (!vjd.a(str4) && !vjd.a(str3)) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            i8 = 0;
        } else {
            i8 = 4;
        }
        vjdVar.setVisibility(i8);
        if (z2) {
            rjd rjdVar = vjdVar.j0;
            rjdVar.setVisibility(4);
            b = 0;
            rjdVar.d(false, false);
            vjdVar.j(true, false);
        } else {
            b = 0;
        }
        this.A0 = new d14(this, z2);
        this.y1 = new z04(b, a.b, this);
        String e = vjd.e(str4);
        if (e != null || !z2) {
            radialProgressView.setVisibility(b);
            b14Var.setVisibility(b);
            linearLayout2.setVisibility(b);
            if (e != null) {
                view.setVisibility(b);
            }
            textView4.setVisibility(4);
            b14Var.setKeepScreenOn(true);
            vjdVar.setVisibility(4);
            vjdVar.getControlsView().setVisibility(4);
            vjdVar.getTextureView().setVisibility(4);
            if (vjdVar.getTextureImageView() != null) {
                vjdVar.getTextureImageView().setVisibility(4);
            }
            if (e != null && "disabled".equals(ep7.s1(this.a).q4.S0.f)) {
                imageView.setVisibility(8);
            }
        }
        boolean canDetectOrientation = this.y1.canDetectOrientation();
        z04 z04Var = this.y1;
        if (canDetectOrientation) {
            z04Var.enable();
        } else {
            z04Var.disable();
            this.y1 = null;
        }
        Q1 = this;
    }

    public static void D0(e eVar, ug7 ug7Var, js8 js8Var, String str, String str2, String str3, String str4, int i, int i2, int i3, boolean z) {
        String str5;
        TLRPC.MessageMedia messageMedia;
        f14 f14Var = Q1;
        if (f14Var != null) {
            f14Var.y0();
        }
        if (ug7Var != null && (messageMedia = ug7Var.k.media) != null && messageMedia.webpage != null) {
            str5 = vjd.e(str4);
        } else {
            str5 = null;
        }
        if (str5 != null) {
            PhotoViewer.q0().T1(null, eVar, null);
            PhotoViewer.q0().m1(ug7Var, null, null, null, null, null, null, 0, js8Var, null, 0L, 0L, 0L, true, null, Integer.valueOf(i3));
            return;
        }
        f14 f14Var2 = new f14(eVar.getParentActivity(), str, str2, str3, str4, i, i2, i3);
        f14Var2.j0 = z;
        f14Var2.h = z;
        f14Var2.show();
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
                vjd vjdVar = this.l1;
                if (vjdVar.b0 && (imageView = vjdVar.h0) != null) {
                    imageView.callOnClick();
                    return;
                }
                return;
            }
            if (a.x) {
                try {
                    this.r1.startService(new Intent(a.b, BringAppForegroundService.class));
                } catch (Throwable th) {
                    pj4.g(th, true);
                }
            }
            if (this.w1) {
                this.k1.evaluateJavascript("showControls();", null);
            }
            ViewGroup viewGroup = (ViewGroup) this.k1.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(this.k1);
            }
            ld ldVar = this.u1;
            b14 b14Var = this.k1;
            if (this.C1) {
                i = 22;
            } else {
                i = 0;
            }
            ldVar.addView(b14Var, 0, zdf.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, i + 84));
            this.g0 = true;
            show();
            x0();
        }
    }

    public final yl9 B0(boolean z, float f) {
        zt8 zt8Var;
        nt4 nt4Var;
        RectF rectF = new RectF();
        if (!z && (zt8Var = this.L1) != null && (nt4Var = zt8Var.e) != null) {
            nt4Var.g(rectF);
        } else {
            nt4.k(rectF, 1000, Math.round(1000.0f / f));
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
        z04 z04Var = this.y1;
        if (z04Var != null) {
            z04Var.disable();
            this.y1 = null;
        }
    }

    public final boolean C0() {
        zt8 zt8Var = this.L1;
        if (zt8Var != null && zt8Var.g()) {
            return true;
        }
        return false;
    }

    public final void E0(View view, int i, int i2) {
        zt8 a = vg3.c().a();
        if (a != null) {
            a.b();
        }
        this.M1 = view;
        this.N1 = i;
        this.O1 = i2;
        zt8 h = vg3.c().h(this.P1);
        this.L1 = h;
        h.i(this.r1, null, true);
    }

    public final void F0() {
        vjd vjdVar = this.l1;
        View aspectRatioView = vjdVar.getAspectRatioView();
        int[] iArr = this.x1;
        aspectRatioView.getLocationInWindow(iArr);
        iArr[0] = iArr[0] - K();
        if (!vjdVar.f() && !this.H1) {
            TextureView textureView = vjdVar.getTextureView();
            textureView.setTranslationX(iArr[0]);
            textureView.setTranslationY(iArr[1]);
            ImageView textureImageView = vjdVar.getTextureImageView();
            if (textureImageView != null) {
                textureImageView.setTranslationX(iArr[0]);
                textureImageView.setTranslationY(iArr[1]);
            }
        }
        View controlsView = vjdVar.getControlsView();
        if (controlsView.getParent() == this.c) {
            controlsView.setTranslationY(iArr[1]);
        } else {
            controlsView.setTranslationY(0.0f);
        }
    }

    @Override
    public final void V(Configuration configuration) {
        vjd vjdVar = this.l1;
        if (vjdVar.getVisibility() == 0 && vjdVar.x && !vjdVar.f()) {
            int i = configuration.orientation;
            boolean z = vjdVar.a0;
            if (i == 2) {
                if (!z && !z) {
                    vjdVar.a0 = true;
                    vjdVar.m();
                    vjdVar.l(false);
                }
            } else if (z && z) {
                vjdVar.a0 = false;
                vjdVar.m();
                vjdVar.l(false);
            }
        }
    }

    @Override
    public final void W() {
        int i = this.I1;
        if (i != 0) {
            int i2 = i - 1;
            this.I1 = i2;
            if (i2 == 0) {
                vjd vjdVar = this.l1;
                TextureView textureView = vjdVar.d;
                ImageView imageView = vjdVar.e;
                if (imageView != null) {
                    try {
                        int width = textureView.getWidth();
                        int height = textureView.getHeight();
                        Bitmap.Config config = Bitmap.Config.ARGB_8888;
                        Bitmap a = qe1.a(width, height);
                        vjdVar.h = a;
                        vjdVar.n.getBitmap(a);
                    } catch (Throwable th) {
                        Bitmap bitmap = vjdVar.h;
                        if (bitmap != null) {
                            bitmap.recycle();
                            vjdVar.h = null;
                        }
                        pj4.g(th, true);
                    }
                    if (vjdVar.h != null) {
                        imageView.setVisibility(0);
                        imageView.setImageBitmap(vjdVar.h);
                    } else {
                        imageView.setImageDrawable(null);
                    }
                }
                x0();
                return;
            }
            this.c.invalidate();
        }
    }

    @Override
    public final void Z(float f) {
        F0();
    }

    @Override
    public final boolean c0(View view) {
        if (view == this.l1.getControlsView()) {
            F0();
            return false;
        }
        return false;
    }

    @Override
    public final boolean d0(View view) {
        int M;
        vjd vjdVar = this.l1;
        if (view == vjdVar.getControlsView()) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.width = vjdVar.getMeasuredWidth();
            int measuredHeight = vjdVar.getAspectRatioView().getMeasuredHeight();
            if (vjdVar.a0) {
                M = 0;
            } else {
                M = cm.M(10.0f);
            }
            layoutParams.height = measuredHeight + M;
        }
        return false;
    }

    public final void x0() {
        zt8 zt8Var = this.L1;
        if (zt8Var != null) {
            this.L1 = null;
            zt8Var.a(new ao0((byte) 10));
            zt8Var.h();
        }
    }

    public final void y0() {
        b14 b14Var = this.k1;
        if (b14Var != null && b14Var.getVisibility() == 0) {
            this.u1.removeView(b14Var);
            b14Var.stopLoading();
            b14Var.loadUrl("about:blank");
            b14Var.destroy();
        }
        zt8 zt8Var = this.L1;
        if (zt8Var != null) {
            this.L1 = null;
            zt8Var.b();
        }
        vjd vjdVar = this.l1;
        if (vjdVar != null) {
            vjdVar.b();
        }
        Q1 = null;
        C();
    }

    @Override
    public final boolean z() {
        vjd vjdVar = this.l1;
        if (vjdVar.getVisibility() == 0 && vjdVar.a0) {
            return false;
        }
        return true;
    }
}
