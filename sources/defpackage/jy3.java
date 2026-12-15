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
public final class jy3 extends vy0 {
    public static jy3 N1;
    public final String A1;
    public int B1;
    public boolean C1;
    public boolean D1;
    public boolean E1;
    public int F1;
    public final int G1;
    public final ey3 H1;
    public gn8 I1;
    public View J1;
    public int K1;
    public int L1;
    public final akd M1;
    public final fy3 h1;
    public final k9d i1;
    public View j1;
    public final FrameLayout k1;
    public WebChromeClient.CustomViewCallback l1;
    public final View m1;
    public final RadialProgressView n1;
    public final Activity o1;
    public final LinearLayout p1;
    public final TextView q1;
    public final kd r1;
    public final ImageView s1;
    public boolean t1;
    public final int[] u1;
    public dy3 v1;
    public final int w1;
    public final int x1;
    public final String y1;
    public final boolean z1;

    public jy3(Activity activity, String str, String str2, String str3, String str4, int i, int i2, int i3) {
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
        this.H1 = new ey3(this);
        this.M1 = new akd(this);
        this.U = true;
        this.t0 = false;
        this.u0 = false;
        this.G1 = i3;
        if (ct8.B(activity)) {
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
            Point point = bm.q;
            this.w1 = point.x;
            this.x1 = point.y / 2;
        }
        FrameLayout frameLayout = new FrameLayout(activity);
        this.k1 = frameLayout;
        frameLayout.setKeepScreenOn(true);
        frameLayout.setBackgroundColor(-16777216);
        frameLayout.setFitsSystemWindows(true);
        frameLayout.setOnTouchListener(new y52((byte) 5));
        this.c.addView(frameLayout, h3f.c(-1.0f, -1));
        frameLayout.setVisibility(4);
        kd kdVar = new kd((byte) 17, activity, this);
        this.r1 = kdVar;
        kdVar.setOnTouchListener(new y52((byte) 6));
        this.N = kdVar;
        fy3 fy3Var = new fy3(this, activity, activity, (byte) 0);
        this.h1 = fy3Var;
        fy3Var.getSettings().setJavaScriptEnabled(true);
        fy3Var.getSettings().setDomStorageEnabled(true);
        fy3Var.getSettings().setMediaPlaybackRequiresUserGesture(false);
        fy3Var.getSettings().setMixedContentMode(0);
        CookieManager.getInstance().setAcceptThirdPartyCookies(fy3Var, true);
        fy3Var.setWebChromeClient(new ov(this, (byte) 1));
        fy3Var.setWebViewClient(new pv(this, (byte) 1));
        if (z) {
            i4 = 22;
        } else {
            i4 = 0;
        }
        kdVar.addView(fy3Var, h3f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, i4 + 84));
        k9d k9dVar = new k9d(activity, true, new gy3(this));
        this.i1 = k9dVar;
        k9dVar.setVisibility(4);
        if (z) {
            i5 = 22;
        } else {
            i5 = 0;
        }
        kdVar.addView(k9dVar, h3f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, i5 + 74));
        View view = new View(activity);
        this.m1 = view;
        view.setBackgroundColor(-16777216);
        view.setVisibility(4);
        if (z) {
            i6 = 22;
        } else {
            i6 = 0;
        }
        kdVar.addView(view, h3f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, i6 + 84));
        RadialProgressView radialProgressView = new RadialProgressView(activity, null);
        this.n1 = radialProgressView;
        radialProgressView.setVisibility(4);
        if (z) {
            i7 = 22;
        } else {
            i7 = 0;
        }
        kdVar.addView(radialProgressView, h3f.d(-2, -2.0f, 17, 0.0f, 0.0f, 0.0f, (i7 + 84) / 2));
        if (z) {
            TextView textView = new TextView(activity);
            f = 18.0f;
            textView.setTextSize(1, 16.0f);
            ezb.X(textView, cyb.d5, null);
            textView.setText(str2);
            textView.setSingleLine(true);
            textView.setTypeface(bm.o());
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
            kdVar.addView(textView, h3f.d(-1, -2.0f, 83, 0.0f, 0.0f, 0.0f, 77.0f));
        } else {
            f = 18.0f;
        }
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        ezb.X(textView2, cyb.j5, null);
        textView2.setText(str);
        textView2.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        textView2.setPadding(bm.M(f), 0, bm.M(f), 0);
        kdVar.addView(textView2, h3f.d(-1, -2.0f, 83, 0.0f, 0.0f, 0.0f, 57.0f));
        View view2 = new View(activity);
        ezb.h(cyb.E5, null, view2);
        kdVar.addView(view2, new FrameLayout.LayoutParams(-1, 1, 83));
        ((FrameLayout.LayoutParams) view2.getLayoutParams()).bottomMargin = bm.M(48.0f);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        ezb.h(cyb.b5, null, frameLayout2);
        kdVar.addView(frameLayout2, h3f.e(-1, 48, 83));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        frameLayout2.addView(linearLayout, h3f.e(-2, -1, 53));
        TextView textView3 = new TextView(activity);
        textView3.setTextSize(1, 14.0f);
        int i9 = cyb.i5;
        ezb.X(textView3, i9, null);
        textView3.setGravity(17);
        textView3.setSingleLine(true);
        textView3.setEllipsize(truncateAt);
        int i10 = cyb.C5;
        wv9 c0 = cyb.c0(cyb.v0(null, i10, false), 0, -1);
        azb M = ezb.M(i10);
        textView3.setBackground(c0);
        ezb.j(textView3, c0, null, M, null);
        textView3.setPadding(bm.M(f), 0, bm.M(f), 0);
        textView3.setText(hi6.M0(2131752000, null).toUpperCase());
        textView3.setTypeface(bm.o());
        frameLayout2.addView(textView3, h3f.r(-2, -1, 51));
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final jy3 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b2 = r2;
                jy3 jy3Var = this.b;
                switch (b2) {
                    case 0:
                        jy3Var.dismiss();
                        return;
                    case 1:
                        fy3 fy3Var2 = jy3Var.h1;
                        gn8 a = bf3.c().a();
                        if (a != null) {
                            a.b();
                            Objects.requireNonNull(view3);
                            bm.g3(new gd(view3, (byte) 2), 300L);
                            return;
                        } else if (jy3Var.n1.getVisibility() != 0) {
                            jy3Var.E0(fy3Var2, jy3Var.w1, jy3Var.x1);
                            if (jy3Var.t1) {
                                fy3Var2.evaluateJavascript("hideControls();", null);
                            }
                            jy3Var.b.setTranslationY(0.0f);
                            jy3Var.F();
                            return;
                        } else {
                            return;
                        }
                    case 2:
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", jy3Var.y1));
                        } catch (Exception e) {
                            bg4.g(e, true);
                        }
                        Activity activity2 = jy3Var.o1;
                        if (activity2 instanceof LaunchActivity) {
                            ((LaunchActivity) activity2).H0(new vu3((byte) 5));
                        }
                        jy3Var.dismiss();
                        return;
                    default:
                        v11.u(jy3Var.o1, jy3Var.y1);
                        jy3Var.dismiss();
                        return;
                }
            }
        });
        LinearLayout linearLayout2 = new LinearLayout(activity);
        this.p1 = linearLayout2;
        linearLayout2.setVisibility(4);
        frameLayout2.addView(linearLayout2, h3f.e(-2, -1, 17));
        ImageView imageView = new ImageView(activity);
        this.s1 = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131231280);
        imageView.setContentDescription(hi6.M0(2131754803, null));
        imageView.setEnabled(false);
        imageView.setAlpha(0.5f);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ezb.s(imageView, i9, null, mode);
        wv9 c02 = cyb.c0(cyb.v0(null, i10, false), 0, -1);
        azb M2 = ezb.M(i10);
        imageView.setBackground(c02);
        ezb.j(imageView, c02, null, M2, null);
        linearLayout2.addView(imageView, h3f.d(48, 48.0f, 51, 0.0f, 0.0f, 4.0f, 0.0f));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final jy3 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b2 = r2;
                jy3 jy3Var = this.b;
                switch (b2) {
                    case 0:
                        jy3Var.dismiss();
                        return;
                    case 1:
                        fy3 fy3Var2 = jy3Var.h1;
                        gn8 a = bf3.c().a();
                        if (a != null) {
                            a.b();
                            Objects.requireNonNull(view3);
                            bm.g3(new gd(view3, (byte) 2), 300L);
                            return;
                        } else if (jy3Var.n1.getVisibility() != 0) {
                            jy3Var.E0(fy3Var2, jy3Var.w1, jy3Var.x1);
                            if (jy3Var.t1) {
                                fy3Var2.evaluateJavascript("hideControls();", null);
                            }
                            jy3Var.b.setTranslationY(0.0f);
                            jy3Var.F();
                            return;
                        } else {
                            return;
                        }
                    case 2:
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", jy3Var.y1));
                        } catch (Exception e) {
                            bg4.g(e, true);
                        }
                        Activity activity2 = jy3Var.o1;
                        if (activity2 instanceof LaunchActivity) {
                            ((LaunchActivity) activity2).H0(new vu3((byte) 5));
                        }
                        jy3Var.dismiss();
                        return;
                    default:
                        v11.u(jy3Var.o1, jy3Var.y1);
                        jy3Var.dismiss();
                        return;
                }
            }
        });
        View.OnClickListener onClickListener = new View.OnClickListener(this) {
            public final jy3 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b2 = r2;
                jy3 jy3Var = this.b;
                switch (b2) {
                    case 0:
                        jy3Var.dismiss();
                        return;
                    case 1:
                        fy3 fy3Var2 = jy3Var.h1;
                        gn8 a = bf3.c().a();
                        if (a != null) {
                            a.b();
                            Objects.requireNonNull(view3);
                            bm.g3(new gd(view3, (byte) 2), 300L);
                            return;
                        } else if (jy3Var.n1.getVisibility() != 0) {
                            jy3Var.E0(fy3Var2, jy3Var.w1, jy3Var.x1);
                            if (jy3Var.t1) {
                                fy3Var2.evaluateJavascript("hideControls();", null);
                            }
                            jy3Var.b.setTranslationY(0.0f);
                            jy3Var.F();
                            return;
                        } else {
                            return;
                        }
                    case 2:
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", jy3Var.y1));
                        } catch (Exception e) {
                            bg4.g(e, true);
                        }
                        Activity activity2 = jy3Var.o1;
                        if (activity2 instanceof LaunchActivity) {
                            ((LaunchActivity) activity2).H0(new vu3((byte) 5));
                        }
                        jy3Var.dismiss();
                        return;
                    default:
                        v11.u(jy3Var.o1, jy3Var.y1);
                        jy3Var.dismiss();
                        return;
                }
            }
        };
        ImageView imageView2 = new ImageView(activity);
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(2131232113);
        imageView2.setContentDescription(hi6.M0(2131751721, null));
        ezb.s(imageView2, i9, null, mode);
        wv9 c03 = cyb.c0(cyb.v0(null, i10, false), 0, -1);
        azb M3 = ezb.M(i10);
        imageView2.setBackground(c03);
        ezb.j(imageView2, c03, null, M3, null);
        linearLayout2.addView(imageView2, h3f.e(48, 48, 51));
        imageView2.setOnClickListener(onClickListener);
        TextView textView4 = new TextView(activity);
        this.q1 = textView4;
        textView4.setTextSize(1, 14.0f);
        ezb.X(textView4, i9, null);
        textView4.setGravity(17);
        textView4.setSingleLine(true);
        textView4.setEllipsize(truncateAt);
        wv9 c04 = cyb.c0(cyb.v0(null, i10, false), 0, -1);
        azb M4 = ezb.M(i10);
        textView4.setBackground(c04);
        ezb.j(textView4, c04, null, M4, null);
        textView4.setPadding(bm.M(f), 0, bm.M(f), 0);
        textView4.setText(hi6.M0(2131751726, null).toUpperCase());
        textView4.setTypeface(bm.o());
        linearLayout.addView(textView4, h3f.e(-2, -1, 51));
        textView4.setOnClickListener(onClickListener);
        TextView textView5 = new TextView(activity);
        textView5.setTextSize(1, 14.0f);
        ezb.X(textView5, i9, null);
        textView5.setGravity(17);
        textView5.setSingleLine(true);
        textView5.setEllipsize(truncateAt);
        wv9 c05 = cyb.c0(cyb.v0(null, i10, false), 0, -1);
        azb M5 = ezb.M(i10);
        textView5.setBackground(c05);
        ezb.j(textView5, c05, null, M5, null);
        textView5.setPadding(bm.M(f), 0, bm.M(f), 0);
        textView5.setText(hi6.M0(2131747440, null).toUpperCase());
        textView5.setTypeface(bm.o());
        linearLayout.addView(textView5, h3f.e(-2, -1, 51));
        textView5.setOnClickListener(new View.OnClickListener(this) {
            public final jy3 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b2 = r2;
                jy3 jy3Var = this.b;
                switch (b2) {
                    case 0:
                        jy3Var.dismiss();
                        return;
                    case 1:
                        fy3 fy3Var2 = jy3Var.h1;
                        gn8 a = bf3.c().a();
                        if (a != null) {
                            a.b();
                            Objects.requireNonNull(view3);
                            bm.g3(new gd(view3, (byte) 2), 300L);
                            return;
                        } else if (jy3Var.n1.getVisibility() != 0) {
                            jy3Var.E0(fy3Var2, jy3Var.w1, jy3Var.x1);
                            if (jy3Var.t1) {
                                fy3Var2.evaluateJavascript("hideControls();", null);
                            }
                            jy3Var.b.setTranslationY(0.0f);
                            jy3Var.F();
                            return;
                        } else {
                            return;
                        }
                    case 2:
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", jy3Var.y1));
                        } catch (Exception e) {
                            bg4.g(e, true);
                        }
                        Activity activity2 = jy3Var.o1;
                        if (activity2 instanceof LaunchActivity) {
                            ((LaunchActivity) activity2).H0(new vu3((byte) 5));
                        }
                        jy3Var.dismiss();
                        return;
                    default:
                        v11.u(jy3Var.o1, jy3Var.y1);
                        jy3Var.dismiss();
                        return;
                }
            }
        });
        if (!k9d.a(str4) && !k9d.a(str3)) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            i8 = 0;
        } else {
            i8 = 4;
        }
        k9dVar.setVisibility(i8);
        if (z2) {
            g9d g9dVar = k9dVar.g0;
            g9dVar.setVisibility(4);
            b = 0;
            g9dVar.d(false, false);
            k9dVar.j(true, false);
        } else {
            b = 0;
        }
        this.x0 = new hy3(this, z2);
        this.v1 = new dy3(b, a.b, this);
        String e = k9d.e(str4);
        if (e != null || !z2) {
            radialProgressView.setVisibility(b);
            fy3Var.setVisibility(b);
            linearLayout2.setVisibility(b);
            if (e != null) {
                view.setVisibility(b);
            }
            textView4.setVisibility(4);
            fy3Var.setKeepScreenOn(true);
            k9dVar.setVisibility(4);
            k9dVar.getControlsView().setVisibility(4);
            k9dVar.getTextureView().setVisibility(4);
            if (k9dVar.getTextureImageView() != null) {
                k9dVar.getTextureImageView().setVisibility(4);
            }
            if (e != null && "disabled".equals(lj7.s1(this.a).n4.R0.f)) {
                imageView.setVisibility(8);
            }
        }
        boolean canDetectOrientation = this.v1.canDetectOrientation();
        dy3 dy3Var = this.v1;
        if (canDetectOrientation) {
            dy3Var.enable();
        } else {
            dy3Var.disable();
            this.v1 = null;
        }
        N1 = this;
    }

    public static void D0(e eVar, ab7 ab7Var, rl8 rl8Var, String str, String str2, String str3, String str4, int i, int i2, int i3, boolean z) {
        String str5;
        TLRPC.MessageMedia messageMedia;
        jy3 jy3Var = N1;
        if (jy3Var != null) {
            jy3Var.z0();
        }
        if (ab7Var != null && (messageMedia = ab7Var.k.media) != null && messageMedia.webpage != null) {
            str5 = k9d.e(str4);
        } else {
            str5 = null;
        }
        if (str5 != null) {
            PhotoViewer.r0().T1(null, eVar, null);
            PhotoViewer.r0().m1(ab7Var, null, null, null, null, null, null, 0, rl8Var, null, 0L, 0L, 0L, true, null, Integer.valueOf(i3));
            return;
        }
        jy3 jy3Var2 = new jy3(eVar.getParentActivity(), str, str2, str3, str4, i, i2, i3);
        jy3Var2.g0 = z;
        jy3Var2.h = z;
        jy3Var2.show();
    }

    @Override
    public final boolean A() {
        k9d k9dVar = this.i1;
        if (k9dVar.getVisibility() == 0 && k9dVar.U) {
            return false;
        }
        return true;
    }

    public final void A0() {
        int i;
        ImageView imageView;
        if (this.h1 != null && C0()) {
            if (this.J1 != this.h1) {
                k9d k9dVar = this.i1;
                if (k9dVar.V && (imageView = k9dVar.e0) != null) {
                    imageView.callOnClick();
                    return;
                }
                return;
            }
            if (a.x) {
                try {
                    this.o1.startService(new Intent(a.b, BringAppForegroundService.class));
                } catch (Throwable th) {
                    bg4.g(th, true);
                }
            }
            if (this.t1) {
                this.h1.evaluateJavascript("showControls();", null);
            }
            ViewGroup viewGroup = (ViewGroup) this.h1.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(this.h1);
            }
            kd kdVar = this.r1;
            fy3 fy3Var = this.h1;
            if (this.z1) {
                i = 22;
            } else {
                i = 0;
            }
            kdVar.addView(fy3Var, 0, h3f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, i + 84));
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

    public final af9 B0(boolean z, float f) {
        gn8 gn8Var;
        tp4 tp4Var;
        RectF rectF = new RectF();
        if (!z && (gn8Var = this.I1) != null && (tp4Var = gn8Var.e) != null) {
            tp4Var.g(rectF);
        } else {
            tp4.k(rectF, 1000, Math.round(1000.0f / f));
        }
        ?? obj = new Object();
        obj.a = rectF.left;
        obj.b = rectF.top;
        obj.c = rectF.width();
        obj.d = rectF.height();
        return obj;
    }

    public final boolean C0() {
        gn8 gn8Var = this.I1;
        if (gn8Var != null && gn8Var.g()) {
            return true;
        }
        return false;
    }

    public final void E0(View view, int i, int i2) {
        gn8 a = bf3.c().a();
        if (a != null) {
            a.b();
        }
        this.J1 = view;
        this.K1 = i;
        this.L1 = i2;
        gn8 k = bf3.c().k(this.M1);
        this.I1 = k;
        k.i(this.o1, null, true);
    }

    @Override
    public final void F() {
        super.F();
        dy3 dy3Var = this.v1;
        if (dy3Var != null) {
            dy3Var.disable();
            this.v1 = null;
        }
    }

    public final void F0() {
        k9d k9dVar = this.i1;
        View aspectRatioView = k9dVar.getAspectRatioView();
        int[] iArr = this.u1;
        aspectRatioView.getLocationInWindow(iArr);
        iArr[0] = iArr[0] - M();
        if (!k9dVar.f() && !this.E1) {
            TextureView textureView = k9dVar.getTextureView();
            textureView.setTranslationX(iArr[0]);
            textureView.setTranslationY(iArr[1]);
            ImageView textureImageView = k9dVar.getTextureImageView();
            if (textureImageView != null) {
                textureImageView.setTranslationX(iArr[0]);
                textureImageView.setTranslationY(iArr[1]);
            }
        }
        View controlsView = k9dVar.getControlsView();
        if (controlsView.getParent() == this.c) {
            controlsView.setTranslationY(iArr[1]);
        } else {
            controlsView.setTranslationY(0.0f);
        }
    }

    @Override
    public final void W(Configuration configuration) {
        k9d k9dVar = this.i1;
        if (k9dVar.getVisibility() == 0 && k9dVar.x && !k9dVar.f()) {
            int i = configuration.orientation;
            boolean z = k9dVar.U;
            if (i == 2) {
                if (!z && !z) {
                    k9dVar.U = true;
                    k9dVar.m();
                    k9dVar.l(false);
                }
            } else if (z && z) {
                k9dVar.U = false;
                k9dVar.m();
                k9dVar.l(false);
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
                k9d k9dVar = this.i1;
                TextureView textureView = k9dVar.d;
                ImageView imageView = k9dVar.e;
                if (imageView != null) {
                    try {
                        int width = textureView.getWidth();
                        int height = textureView.getHeight();
                        Bitmap.Config config = Bitmap.Config.ARGB_8888;
                        Bitmap a = zd1.a(width, height);
                        k9dVar.h = a;
                        k9dVar.n.getBitmap(a);
                    } catch (Throwable th) {
                        Bitmap bitmap = k9dVar.h;
                        if (bitmap != null) {
                            bitmap.recycle();
                            k9dVar.h = null;
                        }
                        bg4.g(th, true);
                    }
                    if (k9dVar.h != null) {
                        imageView.setVisibility(0);
                        imageView.setImageBitmap(k9dVar.h);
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
        k9d k9dVar = this.i1;
        if (view == k9dVar.getControlsView()) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.width = k9dVar.getMeasuredWidth();
            int measuredHeight = k9dVar.getAspectRatioView().getMeasuredHeight();
            if (k9dVar.U) {
                M = 0;
            } else {
                M = bm.M(10.0f);
            }
            layoutParams.height = measuredHeight + M;
        }
        return false;
    }

    public final void y0() {
        gn8 gn8Var = this.I1;
        if (gn8Var != null) {
            this.I1 = null;
            gn8Var.a(new jn0((byte) 10));
            gn8Var.h();
        }
    }

    public final void z0() {
        fy3 fy3Var = this.h1;
        if (fy3Var != null && fy3Var.getVisibility() == 0) {
            this.r1.removeView(fy3Var);
            fy3Var.stopLoading();
            fy3Var.loadUrl("about:blank");
            fy3Var.destroy();
        }
        gn8 gn8Var = this.I1;
        if (gn8Var != null) {
            this.I1 = null;
            gn8Var.b();
        }
        k9d k9dVar = this.i1;
        if (k9dVar != null) {
            k9dVar.b();
        }
        N1 = null;
        F();
    }
}
