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
public final class ky3 extends vy0 {
    public static ky3 N1;
    public final String A1;
    public int B1;
    public boolean C1;
    public boolean D1;
    public boolean E1;
    public int F1;
    public final int G1;
    public final fy3 H1;
    public jn8 I1;
    public View J1;
    public int K1;
    public int L1;
    public final ekd M1;
    public final gy3 h1;
    public final o9d i1;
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
    public ey3 v1;
    public final int w1;
    public final int x1;
    public final String y1;
    public final boolean z1;

    public ky3(Activity activity, String str, String str2, String str3, String str4, int i, int i2, int i3) {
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
        this.H1 = new fy3(this);
        this.M1 = new ekd(this);
        this.U = true;
        this.t0 = false;
        this.u0 = false;
        this.G1 = i3;
        if (ft8.B(activity)) {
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
        this.c.addView(frameLayout, l3f.c(-1.0f, -1));
        frameLayout.setVisibility(4);
        kd kdVar = new kd((byte) 17, activity, this);
        this.r1 = kdVar;
        kdVar.setOnTouchListener(new y52((byte) 6));
        this.N = kdVar;
        gy3 gy3Var = new gy3(this, activity, activity, (byte) 0);
        this.h1 = gy3Var;
        gy3Var.getSettings().setJavaScriptEnabled(true);
        gy3Var.getSettings().setDomStorageEnabled(true);
        gy3Var.getSettings().setMediaPlaybackRequiresUserGesture(false);
        gy3Var.getSettings().setMixedContentMode(0);
        CookieManager.getInstance().setAcceptThirdPartyCookies(gy3Var, true);
        gy3Var.setWebChromeClient(new ov(this, (byte) 1));
        gy3Var.setWebViewClient(new pv(this, (byte) 1));
        if (z) {
            i4 = 22;
        } else {
            i4 = 0;
        }
        kdVar.addView(gy3Var, l3f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, i4 + 84));
        o9d o9dVar = new o9d(activity, true, new hy3(this));
        this.i1 = o9dVar;
        o9dVar.setVisibility(4);
        if (z) {
            i5 = 22;
        } else {
            i5 = 0;
        }
        kdVar.addView(o9dVar, l3f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, i5 + 74));
        View view = new View(activity);
        this.m1 = view;
        view.setBackgroundColor(-16777216);
        view.setVisibility(4);
        if (z) {
            i6 = 22;
        } else {
            i6 = 0;
        }
        kdVar.addView(view, l3f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, i6 + 84));
        RadialProgressView radialProgressView = new RadialProgressView(activity, null);
        this.n1 = radialProgressView;
        radialProgressView.setVisibility(4);
        if (z) {
            i7 = 22;
        } else {
            i7 = 0;
        }
        kdVar.addView(radialProgressView, l3f.d(-2, -2.0f, 17, 0.0f, 0.0f, 0.0f, (i7 + 84) / 2));
        if (z) {
            TextView textView = new TextView(activity);
            f = 18.0f;
            textView.setTextSize(1, 16.0f);
            izb.X(textView, gyb.d5, null);
            textView.setText(str2);
            textView.setSingleLine(true);
            textView.setTypeface(bm.o());
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
            kdVar.addView(textView, l3f.d(-1, -2.0f, 83, 0.0f, 0.0f, 0.0f, 77.0f));
        } else {
            f = 18.0f;
        }
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        izb.X(textView2, gyb.j5, null);
        textView2.setText(str);
        textView2.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        textView2.setPadding(bm.M(f), 0, bm.M(f), 0);
        kdVar.addView(textView2, l3f.d(-1, -2.0f, 83, 0.0f, 0.0f, 0.0f, 57.0f));
        View view2 = new View(activity);
        izb.h(gyb.E5, null, view2);
        kdVar.addView(view2, new FrameLayout.LayoutParams(-1, 1, 83));
        ((FrameLayout.LayoutParams) view2.getLayoutParams()).bottomMargin = bm.M(48.0f);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        izb.h(gyb.b5, null, frameLayout2);
        kdVar.addView(frameLayout2, l3f.e(-1, 48, 83));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        frameLayout2.addView(linearLayout, l3f.e(-2, -1, 53));
        TextView textView3 = new TextView(activity);
        textView3.setTextSize(1, 14.0f);
        int i9 = gyb.i5;
        izb.X(textView3, i9, null);
        textView3.setGravity(17);
        textView3.setSingleLine(true);
        textView3.setEllipsize(truncateAt);
        int i10 = gyb.C5;
        zv9 c0 = gyb.c0(gyb.v0(null, i10, false), 0, -1);
        ezb M = izb.M(i10);
        textView3.setBackground(c0);
        izb.j(textView3, c0, null, M, null);
        textView3.setPadding(bm.M(f), 0, bm.M(f), 0);
        textView3.setText(ki6.M0(2131752000, null).toUpperCase());
        textView3.setTypeface(bm.o());
        frameLayout2.addView(textView3, l3f.r(-2, -1, 51));
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final ky3 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b2 = r2;
                ky3 ky3Var = this.b;
                switch (b2) {
                    case 0:
                        ky3Var.dismiss();
                        return;
                    case 1:
                        gy3 gy3Var2 = ky3Var.h1;
                        jn8 a = bf3.c().a();
                        if (a != null) {
                            a.b();
                            Objects.requireNonNull(view3);
                            bm.g3(new gd(view3, (byte) 2), 300L);
                            return;
                        } else if (ky3Var.n1.getVisibility() != 0) {
                            ky3Var.E0(gy3Var2, ky3Var.w1, ky3Var.x1);
                            if (ky3Var.t1) {
                                gy3Var2.evaluateJavascript("hideControls();", null);
                            }
                            ky3Var.b.setTranslationY(0.0f);
                            ky3Var.F();
                            return;
                        } else {
                            return;
                        }
                    case 2:
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", ky3Var.y1));
                        } catch (Exception e) {
                            cg4.g(e, true);
                        }
                        Activity activity2 = ky3Var.o1;
                        if (activity2 instanceof LaunchActivity) {
                            ((LaunchActivity) activity2).H0(new wu3((byte) 5));
                        }
                        ky3Var.dismiss();
                        return;
                    default:
                        v11.u(ky3Var.o1, ky3Var.y1);
                        ky3Var.dismiss();
                        return;
                }
            }
        });
        LinearLayout linearLayout2 = new LinearLayout(activity);
        this.p1 = linearLayout2;
        linearLayout2.setVisibility(4);
        frameLayout2.addView(linearLayout2, l3f.e(-2, -1, 17));
        ImageView imageView = new ImageView(activity);
        this.s1 = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131231280);
        imageView.setContentDescription(ki6.M0(2131754803, null));
        imageView.setEnabled(false);
        imageView.setAlpha(0.5f);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        izb.s(imageView, i9, null, mode);
        zv9 c02 = gyb.c0(gyb.v0(null, i10, false), 0, -1);
        ezb M2 = izb.M(i10);
        imageView.setBackground(c02);
        izb.j(imageView, c02, null, M2, null);
        linearLayout2.addView(imageView, l3f.d(48, 48.0f, 51, 0.0f, 0.0f, 4.0f, 0.0f));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final ky3 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b2 = r2;
                ky3 ky3Var = this.b;
                switch (b2) {
                    case 0:
                        ky3Var.dismiss();
                        return;
                    case 1:
                        gy3 gy3Var2 = ky3Var.h1;
                        jn8 a = bf3.c().a();
                        if (a != null) {
                            a.b();
                            Objects.requireNonNull(view3);
                            bm.g3(new gd(view3, (byte) 2), 300L);
                            return;
                        } else if (ky3Var.n1.getVisibility() != 0) {
                            ky3Var.E0(gy3Var2, ky3Var.w1, ky3Var.x1);
                            if (ky3Var.t1) {
                                gy3Var2.evaluateJavascript("hideControls();", null);
                            }
                            ky3Var.b.setTranslationY(0.0f);
                            ky3Var.F();
                            return;
                        } else {
                            return;
                        }
                    case 2:
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", ky3Var.y1));
                        } catch (Exception e) {
                            cg4.g(e, true);
                        }
                        Activity activity2 = ky3Var.o1;
                        if (activity2 instanceof LaunchActivity) {
                            ((LaunchActivity) activity2).H0(new wu3((byte) 5));
                        }
                        ky3Var.dismiss();
                        return;
                    default:
                        v11.u(ky3Var.o1, ky3Var.y1);
                        ky3Var.dismiss();
                        return;
                }
            }
        });
        View.OnClickListener onClickListener = new View.OnClickListener(this) {
            public final ky3 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b2 = r2;
                ky3 ky3Var = this.b;
                switch (b2) {
                    case 0:
                        ky3Var.dismiss();
                        return;
                    case 1:
                        gy3 gy3Var2 = ky3Var.h1;
                        jn8 a = bf3.c().a();
                        if (a != null) {
                            a.b();
                            Objects.requireNonNull(view3);
                            bm.g3(new gd(view3, (byte) 2), 300L);
                            return;
                        } else if (ky3Var.n1.getVisibility() != 0) {
                            ky3Var.E0(gy3Var2, ky3Var.w1, ky3Var.x1);
                            if (ky3Var.t1) {
                                gy3Var2.evaluateJavascript("hideControls();", null);
                            }
                            ky3Var.b.setTranslationY(0.0f);
                            ky3Var.F();
                            return;
                        } else {
                            return;
                        }
                    case 2:
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", ky3Var.y1));
                        } catch (Exception e) {
                            cg4.g(e, true);
                        }
                        Activity activity2 = ky3Var.o1;
                        if (activity2 instanceof LaunchActivity) {
                            ((LaunchActivity) activity2).H0(new wu3((byte) 5));
                        }
                        ky3Var.dismiss();
                        return;
                    default:
                        v11.u(ky3Var.o1, ky3Var.y1);
                        ky3Var.dismiss();
                        return;
                }
            }
        };
        ImageView imageView2 = new ImageView(activity);
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(2131232113);
        imageView2.setContentDescription(ki6.M0(2131751721, null));
        izb.s(imageView2, i9, null, mode);
        zv9 c03 = gyb.c0(gyb.v0(null, i10, false), 0, -1);
        ezb M3 = izb.M(i10);
        imageView2.setBackground(c03);
        izb.j(imageView2, c03, null, M3, null);
        linearLayout2.addView(imageView2, l3f.e(48, 48, 51));
        imageView2.setOnClickListener(onClickListener);
        TextView textView4 = new TextView(activity);
        this.q1 = textView4;
        textView4.setTextSize(1, 14.0f);
        izb.X(textView4, i9, null);
        textView4.setGravity(17);
        textView4.setSingleLine(true);
        textView4.setEllipsize(truncateAt);
        zv9 c04 = gyb.c0(gyb.v0(null, i10, false), 0, -1);
        ezb M4 = izb.M(i10);
        textView4.setBackground(c04);
        izb.j(textView4, c04, null, M4, null);
        textView4.setPadding(bm.M(f), 0, bm.M(f), 0);
        textView4.setText(ki6.M0(2131751726, null).toUpperCase());
        textView4.setTypeface(bm.o());
        linearLayout.addView(textView4, l3f.e(-2, -1, 51));
        textView4.setOnClickListener(onClickListener);
        TextView textView5 = new TextView(activity);
        textView5.setTextSize(1, 14.0f);
        izb.X(textView5, i9, null);
        textView5.setGravity(17);
        textView5.setSingleLine(true);
        textView5.setEllipsize(truncateAt);
        zv9 c05 = gyb.c0(gyb.v0(null, i10, false), 0, -1);
        ezb M5 = izb.M(i10);
        textView5.setBackground(c05);
        izb.j(textView5, c05, null, M5, null);
        textView5.setPadding(bm.M(f), 0, bm.M(f), 0);
        textView5.setText(ki6.M0(2131747440, null).toUpperCase());
        textView5.setTypeface(bm.o());
        linearLayout.addView(textView5, l3f.e(-2, -1, 51));
        textView5.setOnClickListener(new View.OnClickListener(this) {
            public final ky3 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b2 = r2;
                ky3 ky3Var = this.b;
                switch (b2) {
                    case 0:
                        ky3Var.dismiss();
                        return;
                    case 1:
                        gy3 gy3Var2 = ky3Var.h1;
                        jn8 a = bf3.c().a();
                        if (a != null) {
                            a.b();
                            Objects.requireNonNull(view3);
                            bm.g3(new gd(view3, (byte) 2), 300L);
                            return;
                        } else if (ky3Var.n1.getVisibility() != 0) {
                            ky3Var.E0(gy3Var2, ky3Var.w1, ky3Var.x1);
                            if (ky3Var.t1) {
                                gy3Var2.evaluateJavascript("hideControls();", null);
                            }
                            ky3Var.b.setTranslationY(0.0f);
                            ky3Var.F();
                            return;
                        } else {
                            return;
                        }
                    case 2:
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", ky3Var.y1));
                        } catch (Exception e) {
                            cg4.g(e, true);
                        }
                        Activity activity2 = ky3Var.o1;
                        if (activity2 instanceof LaunchActivity) {
                            ((LaunchActivity) activity2).H0(new wu3((byte) 5));
                        }
                        ky3Var.dismiss();
                        return;
                    default:
                        v11.u(ky3Var.o1, ky3Var.y1);
                        ky3Var.dismiss();
                        return;
                }
            }
        });
        if (!o9d.a(str4) && !o9d.a(str3)) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            i8 = 0;
        } else {
            i8 = 4;
        }
        o9dVar.setVisibility(i8);
        if (z2) {
            k9d k9dVar = o9dVar.g0;
            k9dVar.setVisibility(4);
            b = 0;
            k9dVar.d(false, false);
            o9dVar.j(true, false);
        } else {
            b = 0;
        }
        this.x0 = new iy3(this, z2);
        this.v1 = new ey3(b, a.b, this);
        String e = o9d.e(str4);
        if (e != null || !z2) {
            radialProgressView.setVisibility(b);
            gy3Var.setVisibility(b);
            linearLayout2.setVisibility(b);
            if (e != null) {
                view.setVisibility(b);
            }
            textView4.setVisibility(4);
            gy3Var.setKeepScreenOn(true);
            o9dVar.setVisibility(4);
            o9dVar.getControlsView().setVisibility(4);
            o9dVar.getTextureView().setVisibility(4);
            if (o9dVar.getTextureImageView() != null) {
                o9dVar.getTextureImageView().setVisibility(4);
            }
            if (e != null && "disabled".equals(oj7.s1(this.a).n4.R0.f)) {
                imageView.setVisibility(8);
            }
        }
        boolean canDetectOrientation = this.v1.canDetectOrientation();
        ey3 ey3Var = this.v1;
        if (canDetectOrientation) {
            ey3Var.enable();
        } else {
            ey3Var.disable();
            this.v1 = null;
        }
        N1 = this;
    }

    public static void D0(e eVar, db7 db7Var, ul8 ul8Var, String str, String str2, String str3, String str4, int i, int i2, int i3, boolean z) {
        String str5;
        TLRPC.MessageMedia messageMedia;
        ky3 ky3Var = N1;
        if (ky3Var != null) {
            ky3Var.z0();
        }
        if (db7Var != null && (messageMedia = db7Var.k.media) != null && messageMedia.webpage != null) {
            str5 = o9d.e(str4);
        } else {
            str5 = null;
        }
        if (str5 != null) {
            PhotoViewer.r0().T1(null, eVar, null);
            PhotoViewer.r0().m1(db7Var, null, null, null, null, null, null, 0, ul8Var, null, 0L, 0L, 0L, true, null, Integer.valueOf(i3));
            return;
        }
        ky3 ky3Var2 = new ky3(eVar.getParentActivity(), str, str2, str3, str4, i, i2, i3);
        ky3Var2.g0 = z;
        ky3Var2.h = z;
        ky3Var2.show();
    }

    @Override
    public final boolean A() {
        o9d o9dVar = this.i1;
        if (o9dVar.getVisibility() == 0 && o9dVar.U) {
            return false;
        }
        return true;
    }

    public final void A0() {
        int i;
        ImageView imageView;
        if (this.h1 != null && C0()) {
            if (this.J1 != this.h1) {
                o9d o9dVar = this.i1;
                if (o9dVar.V && (imageView = o9dVar.e0) != null) {
                    imageView.callOnClick();
                    return;
                }
                return;
            }
            if (a.x) {
                try {
                    this.o1.startService(new Intent(a.b, BringAppForegroundService.class));
                } catch (Throwable th) {
                    cg4.g(th, true);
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
            gy3 gy3Var = this.h1;
            if (this.z1) {
                i = 22;
            } else {
                i = 0;
            }
            kdVar.addView(gy3Var, 0, l3f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, i + 84));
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

    public final df9 B0(boolean z, float f) {
        jn8 jn8Var;
        up4 up4Var;
        RectF rectF = new RectF();
        if (!z && (jn8Var = this.I1) != null && (up4Var = jn8Var.e) != null) {
            up4Var.g(rectF);
        } else {
            up4.k(rectF, 1000, Math.round(1000.0f / f));
        }
        ?? obj = new Object();
        obj.a = rectF.left;
        obj.b = rectF.top;
        obj.c = rectF.width();
        obj.d = rectF.height();
        return obj;
    }

    public final boolean C0() {
        jn8 jn8Var = this.I1;
        if (jn8Var != null && jn8Var.g()) {
            return true;
        }
        return false;
    }

    public final void E0(View view, int i, int i2) {
        jn8 a = bf3.c().a();
        if (a != null) {
            a.b();
        }
        this.J1 = view;
        this.K1 = i;
        this.L1 = i2;
        jn8 k = bf3.c().k(this.M1);
        this.I1 = k;
        k.i(this.o1, null, true);
    }

    @Override
    public final void F() {
        super.F();
        ey3 ey3Var = this.v1;
        if (ey3Var != null) {
            ey3Var.disable();
            this.v1 = null;
        }
    }

    public final void F0() {
        o9d o9dVar = this.i1;
        View aspectRatioView = o9dVar.getAspectRatioView();
        int[] iArr = this.u1;
        aspectRatioView.getLocationInWindow(iArr);
        iArr[0] = iArr[0] - M();
        if (!o9dVar.f() && !this.E1) {
            TextureView textureView = o9dVar.getTextureView();
            textureView.setTranslationX(iArr[0]);
            textureView.setTranslationY(iArr[1]);
            ImageView textureImageView = o9dVar.getTextureImageView();
            if (textureImageView != null) {
                textureImageView.setTranslationX(iArr[0]);
                textureImageView.setTranslationY(iArr[1]);
            }
        }
        View controlsView = o9dVar.getControlsView();
        if (controlsView.getParent() == this.c) {
            controlsView.setTranslationY(iArr[1]);
        } else {
            controlsView.setTranslationY(0.0f);
        }
    }

    @Override
    public final void W(Configuration configuration) {
        o9d o9dVar = this.i1;
        if (o9dVar.getVisibility() == 0 && o9dVar.x && !o9dVar.f()) {
            int i = configuration.orientation;
            boolean z = o9dVar.U;
            if (i == 2) {
                if (!z && !z) {
                    o9dVar.U = true;
                    o9dVar.m();
                    o9dVar.l(false);
                }
            } else if (z && z) {
                o9dVar.U = false;
                o9dVar.m();
                o9dVar.l(false);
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
                o9d o9dVar = this.i1;
                TextureView textureView = o9dVar.d;
                ImageView imageView = o9dVar.e;
                if (imageView != null) {
                    try {
                        int width = textureView.getWidth();
                        int height = textureView.getHeight();
                        Bitmap.Config config = Bitmap.Config.ARGB_8888;
                        Bitmap a = zd1.a(width, height);
                        o9dVar.h = a;
                        o9dVar.n.getBitmap(a);
                    } catch (Throwable th) {
                        Bitmap bitmap = o9dVar.h;
                        if (bitmap != null) {
                            bitmap.recycle();
                            o9dVar.h = null;
                        }
                        cg4.g(th, true);
                    }
                    if (o9dVar.h != null) {
                        imageView.setVisibility(0);
                        imageView.setImageBitmap(o9dVar.h);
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
        o9d o9dVar = this.i1;
        if (view == o9dVar.getControlsView()) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.width = o9dVar.getMeasuredWidth();
            int measuredHeight = o9dVar.getAspectRatioView().getMeasuredHeight();
            if (o9dVar.U) {
                M = 0;
            } else {
                M = bm.M(10.0f);
            }
            layoutParams.height = measuredHeight + M;
        }
        return false;
    }

    public final void y0() {
        jn8 jn8Var = this.I1;
        if (jn8Var != null) {
            this.I1 = null;
            jn8Var.a(new jn0((byte) 10));
            jn8Var.h();
        }
    }

    public final void z0() {
        gy3 gy3Var = this.h1;
        if (gy3Var != null && gy3Var.getVisibility() == 0) {
            this.r1.removeView(gy3Var);
            gy3Var.stopLoading();
            gy3Var.loadUrl("about:blank");
            gy3Var.destroy();
        }
        jn8 jn8Var = this.I1;
        if (jn8Var != null) {
            this.I1 = null;
            jn8Var.b();
        }
        o9d o9dVar = this.i1;
        if (o9dVar != null) {
            o9dVar.b();
        }
        N1 = null;
        F();
    }
}
