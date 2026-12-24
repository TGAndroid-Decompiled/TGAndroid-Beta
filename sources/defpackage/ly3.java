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
public final class ly3 extends ry0 {
    public static ly3 N1;
    public final String A1;
    public int B1;
    public boolean C1;
    public boolean D1;
    public boolean E1;
    public int F1;
    public final int G1;
    public final gy3 H1;
    public zo8 I1;
    public View J1;
    public int K1;
    public int L1;
    public final zd3 M1;
    public final hy3 h1;
    public final tcd i1;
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
    public fy3 v1;
    public final int w1;
    public final int x1;
    public final String y1;
    public final boolean z1;

    public ly3(Activity activity, String str, String str2, String str3, String str4, int i, int i2, int i3) {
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
        this.H1 = new gy3(this);
        this.M1 = new zd3(this);
        this.U = true;
        this.t0 = false;
        this.u0 = false;
        this.G1 = i3;
        if (vu8.B(activity)) {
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
        frameLayout.setOnTouchListener(new s52((byte) 5));
        this.c.addView(frameLayout, o6f.c(-1.0f, -1));
        frameLayout.setVisibility(4);
        kd kdVar = new kd((byte) 17, activity, this);
        this.r1 = kdVar;
        kdVar.setOnTouchListener(new s52((byte) 6));
        this.N = kdVar;
        hy3 hy3Var = new hy3(this, activity, activity, (byte) 0);
        this.h1 = hy3Var;
        hy3Var.getSettings().setJavaScriptEnabled(true);
        hy3Var.getSettings().setDomStorageEnabled(true);
        hy3Var.getSettings().setMediaPlaybackRequiresUserGesture(false);
        hy3Var.getSettings().setMixedContentMode(0);
        CookieManager.getInstance().setAcceptThirdPartyCookies(hy3Var, true);
        hy3Var.setWebChromeClient(new ov(this, (byte) 1));
        hy3Var.setWebViewClient(new pv(this, (byte) 1));
        if (z) {
            i4 = 22;
        } else {
            i4 = 0;
        }
        kdVar.addView(hy3Var, o6f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, i4 + 84));
        tcd tcdVar = new tcd(activity, true, new iy3(this));
        this.i1 = tcdVar;
        tcdVar.setVisibility(4);
        if (z) {
            i5 = 22;
        } else {
            i5 = 0;
        }
        kdVar.addView(tcdVar, o6f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, i5 + 74));
        View view = new View(activity);
        this.m1 = view;
        view.setBackgroundColor(-16777216);
        view.setVisibility(4);
        if (z) {
            i6 = 22;
        } else {
            i6 = 0;
        }
        kdVar.addView(view, o6f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, i6 + 84));
        RadialProgressView radialProgressView = new RadialProgressView(activity, null);
        this.n1 = radialProgressView;
        radialProgressView.setVisibility(4);
        if (z) {
            i7 = 22;
        } else {
            i7 = 0;
        }
        kdVar.addView(radialProgressView, o6f.d(-2, -2.0f, 17, 0.0f, 0.0f, 0.0f, (i7 + 84) / 2));
        if (z) {
            TextView textView = new TextView(activity);
            f = 18.0f;
            textView.setTextSize(1, 16.0f);
            r1c.X(textView, p0c.d5, null);
            textView.setText(str2);
            textView.setSingleLine(true);
            textView.setTypeface(bm.o());
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
            kdVar.addView(textView, o6f.d(-1, -2.0f, 83, 0.0f, 0.0f, 0.0f, 77.0f));
        } else {
            f = 18.0f;
        }
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        r1c.X(textView2, p0c.j5, null);
        textView2.setText(str);
        textView2.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        textView2.setPadding(bm.M(f), 0, bm.M(f), 0);
        kdVar.addView(textView2, o6f.d(-1, -2.0f, 83, 0.0f, 0.0f, 0.0f, 57.0f));
        View view2 = new View(activity);
        r1c.h(p0c.E5, null, view2);
        kdVar.addView(view2, new FrameLayout.LayoutParams(-1, 1, 83));
        ((FrameLayout.LayoutParams) view2.getLayoutParams()).bottomMargin = bm.M(48.0f);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        r1c.h(p0c.b5, null, frameLayout2);
        kdVar.addView(frameLayout2, o6f.e(-1, 48, 83));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        frameLayout2.addView(linearLayout, o6f.e(-2, -1, 53));
        TextView textView3 = new TextView(activity);
        textView3.setTextSize(1, 14.0f);
        int i9 = p0c.i5;
        r1c.X(textView3, i9, null);
        textView3.setGravity(17);
        textView3.setSingleLine(true);
        textView3.setEllipsize(truncateAt);
        int i10 = p0c.C5;
        tx9 d0 = p0c.d0(p0c.v0(null, i10, false), 0, -1);
        n1c M = r1c.M(i10);
        textView3.setBackground(d0);
        r1c.j(textView3, d0, null, M, null);
        textView3.setPadding(bm.M(f), 0, bm.M(f), 0);
        textView3.setText(wi6.M0(2131751997, null).toUpperCase());
        textView3.setTypeface(bm.o());
        frameLayout2.addView(textView3, o6f.r(-2, -1, 51));
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final ly3 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b2 = r2;
                ly3 ly3Var = this.b;
                switch (b2) {
                    case 0:
                        ly3Var.dismiss();
                        return;
                    case 1:
                        hy3 hy3Var2 = ly3Var.h1;
                        zo8 a = xe3.c().a();
                        if (a != null) {
                            a.b();
                            Objects.requireNonNull(view3);
                            bm.h3(new gd(view3, (byte) 2), 300L);
                            return;
                        } else if (ly3Var.n1.getVisibility() != 0) {
                            ly3Var.F0(hy3Var2, ly3Var.w1, ly3Var.x1);
                            if (ly3Var.t1) {
                                hy3Var2.evaluateJavascript("hideControls();", null);
                            }
                            ly3Var.b.setTranslationY(0.0f);
                            ly3Var.E();
                            return;
                        } else {
                            return;
                        }
                    case 2:
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", ly3Var.y1));
                        } catch (Exception e) {
                            zf4.g(e, true);
                        }
                        Activity activity2 = ly3Var.o1;
                        if (activity2 instanceof LaunchActivity) {
                            ((LaunchActivity) activity2).I0(new xu3((byte) 5));
                        }
                        ly3Var.dismiss();
                        return;
                    default:
                        s11.u(ly3Var.o1, ly3Var.y1);
                        ly3Var.dismiss();
                        return;
                }
            }
        });
        LinearLayout linearLayout2 = new LinearLayout(activity);
        this.p1 = linearLayout2;
        linearLayout2.setVisibility(4);
        frameLayout2.addView(linearLayout2, o6f.e(-2, -1, 17));
        ImageView imageView = new ImageView(activity);
        this.s1 = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131231282);
        imageView.setContentDescription(wi6.M0(2131754803, null));
        imageView.setEnabled(false);
        imageView.setAlpha(0.5f);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        r1c.s(imageView, i9, null, mode);
        tx9 d02 = p0c.d0(p0c.v0(null, i10, false), 0, -1);
        n1c M2 = r1c.M(i10);
        imageView.setBackground(d02);
        r1c.j(imageView, d02, null, M2, null);
        linearLayout2.addView(imageView, o6f.d(48, 48.0f, 51, 0.0f, 0.0f, 4.0f, 0.0f));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final ly3 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b2 = r2;
                ly3 ly3Var = this.b;
                switch (b2) {
                    case 0:
                        ly3Var.dismiss();
                        return;
                    case 1:
                        hy3 hy3Var2 = ly3Var.h1;
                        zo8 a = xe3.c().a();
                        if (a != null) {
                            a.b();
                            Objects.requireNonNull(view3);
                            bm.h3(new gd(view3, (byte) 2), 300L);
                            return;
                        } else if (ly3Var.n1.getVisibility() != 0) {
                            ly3Var.F0(hy3Var2, ly3Var.w1, ly3Var.x1);
                            if (ly3Var.t1) {
                                hy3Var2.evaluateJavascript("hideControls();", null);
                            }
                            ly3Var.b.setTranslationY(0.0f);
                            ly3Var.E();
                            return;
                        } else {
                            return;
                        }
                    case 2:
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", ly3Var.y1));
                        } catch (Exception e) {
                            zf4.g(e, true);
                        }
                        Activity activity2 = ly3Var.o1;
                        if (activity2 instanceof LaunchActivity) {
                            ((LaunchActivity) activity2).I0(new xu3((byte) 5));
                        }
                        ly3Var.dismiss();
                        return;
                    default:
                        s11.u(ly3Var.o1, ly3Var.y1);
                        ly3Var.dismiss();
                        return;
                }
            }
        });
        View.OnClickListener onClickListener = new View.OnClickListener(this) {
            public final ly3 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b2 = r2;
                ly3 ly3Var = this.b;
                switch (b2) {
                    case 0:
                        ly3Var.dismiss();
                        return;
                    case 1:
                        hy3 hy3Var2 = ly3Var.h1;
                        zo8 a = xe3.c().a();
                        if (a != null) {
                            a.b();
                            Objects.requireNonNull(view3);
                            bm.h3(new gd(view3, (byte) 2), 300L);
                            return;
                        } else if (ly3Var.n1.getVisibility() != 0) {
                            ly3Var.F0(hy3Var2, ly3Var.w1, ly3Var.x1);
                            if (ly3Var.t1) {
                                hy3Var2.evaluateJavascript("hideControls();", null);
                            }
                            ly3Var.b.setTranslationY(0.0f);
                            ly3Var.E();
                            return;
                        } else {
                            return;
                        }
                    case 2:
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", ly3Var.y1));
                        } catch (Exception e) {
                            zf4.g(e, true);
                        }
                        Activity activity2 = ly3Var.o1;
                        if (activity2 instanceof LaunchActivity) {
                            ((LaunchActivity) activity2).I0(new xu3((byte) 5));
                        }
                        ly3Var.dismiss();
                        return;
                    default:
                        s11.u(ly3Var.o1, ly3Var.y1);
                        ly3Var.dismiss();
                        return;
                }
            }
        };
        ImageView imageView2 = new ImageView(activity);
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(2131232117);
        imageView2.setContentDescription(wi6.M0(2131751718, null));
        r1c.s(imageView2, i9, null, mode);
        tx9 d03 = p0c.d0(p0c.v0(null, i10, false), 0, -1);
        n1c M3 = r1c.M(i10);
        imageView2.setBackground(d03);
        r1c.j(imageView2, d03, null, M3, null);
        linearLayout2.addView(imageView2, o6f.e(48, 48, 51));
        imageView2.setOnClickListener(onClickListener);
        TextView textView4 = new TextView(activity);
        this.q1 = textView4;
        textView4.setTextSize(1, 14.0f);
        r1c.X(textView4, i9, null);
        textView4.setGravity(17);
        textView4.setSingleLine(true);
        textView4.setEllipsize(truncateAt);
        tx9 d04 = p0c.d0(p0c.v0(null, i10, false), 0, -1);
        n1c M4 = r1c.M(i10);
        textView4.setBackground(d04);
        r1c.j(textView4, d04, null, M4, null);
        textView4.setPadding(bm.M(f), 0, bm.M(f), 0);
        textView4.setText(wi6.M0(2131751723, null).toUpperCase());
        textView4.setTypeface(bm.o());
        linearLayout.addView(textView4, o6f.e(-2, -1, 51));
        textView4.setOnClickListener(onClickListener);
        TextView textView5 = new TextView(activity);
        textView5.setTextSize(1, 14.0f);
        r1c.X(textView5, i9, null);
        textView5.setGravity(17);
        textView5.setSingleLine(true);
        textView5.setEllipsize(truncateAt);
        tx9 d05 = p0c.d0(p0c.v0(null, i10, false), 0, -1);
        n1c M5 = r1c.M(i10);
        textView5.setBackground(d05);
        r1c.j(textView5, d05, null, M5, null);
        textView5.setPadding(bm.M(f), 0, bm.M(f), 0);
        textView5.setText(wi6.M0(2131747391, null).toUpperCase());
        textView5.setTypeface(bm.o());
        linearLayout.addView(textView5, o6f.e(-2, -1, 51));
        textView5.setOnClickListener(new View.OnClickListener(this) {
            public final ly3 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b2 = r2;
                ly3 ly3Var = this.b;
                switch (b2) {
                    case 0:
                        ly3Var.dismiss();
                        return;
                    case 1:
                        hy3 hy3Var2 = ly3Var.h1;
                        zo8 a = xe3.c().a();
                        if (a != null) {
                            a.b();
                            Objects.requireNonNull(view3);
                            bm.h3(new gd(view3, (byte) 2), 300L);
                            return;
                        } else if (ly3Var.n1.getVisibility() != 0) {
                            ly3Var.F0(hy3Var2, ly3Var.w1, ly3Var.x1);
                            if (ly3Var.t1) {
                                hy3Var2.evaluateJavascript("hideControls();", null);
                            }
                            ly3Var.b.setTranslationY(0.0f);
                            ly3Var.E();
                            return;
                        } else {
                            return;
                        }
                    case 2:
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", ly3Var.y1));
                        } catch (Exception e) {
                            zf4.g(e, true);
                        }
                        Activity activity2 = ly3Var.o1;
                        if (activity2 instanceof LaunchActivity) {
                            ((LaunchActivity) activity2).I0(new xu3((byte) 5));
                        }
                        ly3Var.dismiss();
                        return;
                    default:
                        s11.u(ly3Var.o1, ly3Var.y1);
                        ly3Var.dismiss();
                        return;
                }
            }
        });
        if (!tcd.a(str4) && !tcd.a(str3)) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            i8 = 0;
        } else {
            i8 = 4;
        }
        tcdVar.setVisibility(i8);
        if (z2) {
            pcd pcdVar = tcdVar.g0;
            pcdVar.setVisibility(4);
            b = 0;
            pcdVar.d(false, false);
            tcdVar.j(true, false);
        } else {
            b = 0;
        }
        this.x0 = new jy3(this, z2);
        this.v1 = new fy3(b, a.b, this);
        String e = tcd.e(str4);
        if (e != null || !z2) {
            radialProgressView.setVisibility(b);
            hy3Var.setVisibility(b);
            linearLayout2.setVisibility(b);
            if (e != null) {
                view.setVisibility(b);
            }
            textView4.setVisibility(4);
            hy3Var.setKeepScreenOn(true);
            tcdVar.setVisibility(4);
            tcdVar.getControlsView().setVisibility(4);
            tcdVar.getTextureView().setVisibility(4);
            if (tcdVar.getTextureImageView() != null) {
                tcdVar.getTextureImageView().setVisibility(4);
            }
            if (e != null && "disabled".equals(pk7.u1(this.a).n4.X0.f)) {
                imageView.setVisibility(8);
            }
        }
        boolean canDetectOrientation = this.v1.canDetectOrientation();
        fy3 fy3Var = this.v1;
        if (canDetectOrientation) {
            fy3Var.enable();
        } else {
            fy3Var.disable();
            this.v1 = null;
        }
        N1 = this;
    }

    public static void E0(e eVar, fc7 fc7Var, kn8 kn8Var, String str, String str2, String str3, String str4, int i, int i2, int i3, boolean z) {
        String str5;
        TLRPC.MessageMedia messageMedia;
        ly3 ly3Var = N1;
        if (ly3Var != null) {
            ly3Var.A0();
        }
        if (fc7Var != null && (messageMedia = fc7Var.k.media) != null && messageMedia.webpage != null) {
            str5 = tcd.e(str4);
        } else {
            str5 = null;
        }
        if (str5 != null) {
            PhotoViewer.s0().U1(null, eVar, null);
            PhotoViewer.s0().n1(fc7Var, null, null, null, null, null, null, 0, kn8Var, null, 0L, 0L, 0L, true, null, Integer.valueOf(i3));
            return;
        }
        ly3 ly3Var2 = new ly3(eVar.getParentActivity(), str, str2, str3, str4, i, i2, i3);
        ly3Var2.g0 = z;
        ly3Var2.h = z;
        ly3Var2.show();
    }

    @Override
    public final boolean A() {
        tcd tcdVar = this.i1;
        if (tcdVar.getVisibility() == 0 && tcdVar.U) {
            return false;
        }
        return true;
    }

    public final void A0() {
        hy3 hy3Var = this.h1;
        if (hy3Var != null && hy3Var.getVisibility() == 0) {
            this.r1.removeView(hy3Var);
            hy3Var.stopLoading();
            hy3Var.loadUrl("about:blank");
            hy3Var.destroy();
        }
        zo8 zo8Var = this.I1;
        if (zo8Var != null) {
            this.I1 = null;
            zo8Var.b();
        }
        tcd tcdVar = this.i1;
        if (tcdVar != null) {
            tcdVar.b();
        }
        N1 = null;
        E();
    }

    @Override
    public final boolean B() {
        if (this.k1.getVisibility() != 0) {
            return true;
        }
        return false;
    }

    public final void B0() {
        int i;
        ImageView imageView;
        if (this.h1 != null && D0()) {
            if (this.J1 != this.h1) {
                tcd tcdVar = this.i1;
                if (tcdVar.V && (imageView = tcdVar.e0) != null) {
                    imageView.callOnClick();
                    return;
                }
                return;
            }
            if (a.x) {
                try {
                    this.o1.startService(new Intent(a.b, BringAppForegroundService.class));
                } catch (Throwable th) {
                    zf4.g(th, true);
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
            hy3 hy3Var = this.h1;
            if (this.z1) {
                i = 22;
            } else {
                i = 0;
            }
            kdVar.addView(hy3Var, 0, o6f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, i + 84));
            this.d0 = true;
            show();
            z0();
        }
    }

    public final yg9 C0(boolean z, float f) {
        zo8 zo8Var;
        tp4 tp4Var;
        RectF rectF = new RectF();
        if (!z && (zo8Var = this.I1) != null && (tp4Var = zo8Var.e) != null) {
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

    public final boolean D0() {
        zo8 zo8Var = this.I1;
        if (zo8Var != null && zo8Var.g()) {
            return true;
        }
        return false;
    }

    @Override
    public final void E() {
        super.E();
        fy3 fy3Var = this.v1;
        if (fy3Var != null) {
            fy3Var.disable();
            this.v1 = null;
        }
    }

    public final void F0(View view, int i, int i2) {
        zo8 a = xe3.c().a();
        if (a != null) {
            a.b();
        }
        this.J1 = view;
        this.K1 = i;
        this.L1 = i2;
        zo8 k = xe3.c().k(this.M1);
        this.I1 = k;
        k.i(this.o1, null, true);
    }

    public final void G0() {
        tcd tcdVar = this.i1;
        View aspectRatioView = tcdVar.getAspectRatioView();
        int[] iArr = this.u1;
        aspectRatioView.getLocationInWindow(iArr);
        iArr[0] = iArr[0] - M();
        if (!tcdVar.f() && !this.E1) {
            TextureView textureView = tcdVar.getTextureView();
            textureView.setTranslationX(iArr[0]);
            textureView.setTranslationY(iArr[1]);
            ImageView textureImageView = tcdVar.getTextureImageView();
            if (textureImageView != null) {
                textureImageView.setTranslationX(iArr[0]);
                textureImageView.setTranslationY(iArr[1]);
            }
        }
        View controlsView = tcdVar.getControlsView();
        if (controlsView.getParent() == this.c) {
            controlsView.setTranslationY(iArr[1]);
        } else {
            controlsView.setTranslationY(0.0f);
        }
    }

    @Override
    public final void W(Configuration configuration) {
        tcd tcdVar = this.i1;
        if (tcdVar.getVisibility() == 0 && tcdVar.x && !tcdVar.f()) {
            int i = configuration.orientation;
            boolean z = tcdVar.U;
            if (i == 2) {
                if (!z && !z) {
                    tcdVar.U = true;
                    tcdVar.m();
                    tcdVar.l(false);
                }
            } else if (z && z) {
                tcdVar.U = false;
                tcdVar.m();
                tcdVar.l(false);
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
                tcd tcdVar = this.i1;
                TextureView textureView = tcdVar.d;
                ImageView imageView = tcdVar.e;
                if (imageView != null) {
                    try {
                        int width = textureView.getWidth();
                        int height = textureView.getHeight();
                        Bitmap.Config config = Bitmap.Config.ARGB_8888;
                        Bitmap a = wd1.a(width, height);
                        tcdVar.h = a;
                        tcdVar.n.getBitmap(a);
                    } catch (Throwable th) {
                        Bitmap bitmap = tcdVar.h;
                        if (bitmap != null) {
                            bitmap.recycle();
                            tcdVar.h = null;
                        }
                        zf4.g(th, true);
                    }
                    if (tcdVar.h != null) {
                        imageView.setVisibility(0);
                        imageView.setImageBitmap(tcdVar.h);
                    } else {
                        imageView.setImageDrawable(null);
                    }
                }
                z0();
                return;
            }
            this.c.invalidate();
        }
    }

    @Override
    public final void a0(float f) {
        G0();
    }

    @Override
    public final boolean d0(View view) {
        if (view == this.i1.getControlsView()) {
            G0();
            return false;
        }
        return false;
    }

    @Override
    public final boolean e0(View view) {
        int M;
        tcd tcdVar = this.i1;
        if (view == tcdVar.getControlsView()) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.width = tcdVar.getMeasuredWidth();
            int measuredHeight = tcdVar.getAspectRatioView().getMeasuredHeight();
            if (tcdVar.U) {
                M = 0;
            } else {
                M = bm.M(10.0f);
            }
            layoutParams.height = measuredHeight + M;
        }
        return false;
    }

    public final void z0() {
        zo8 zo8Var = this.I1;
        if (zo8Var != null) {
            this.I1 = null;
            zo8Var.a(new hn0((byte) 10));
            zo8Var.h();
        }
    }
}
