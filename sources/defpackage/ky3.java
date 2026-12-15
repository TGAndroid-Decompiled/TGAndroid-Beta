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
    public hn8 I1;
    public View J1;
    public int K1;
    public int L1;
    public final ckd M1;
    public final gy3 h1;
    public final m9d i1;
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
        this.M1 = new ckd(this);
        this.U = true;
        this.t0 = false;
        this.u0 = false;
        this.G1 = i3;
        if (dt8.B(activity)) {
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
        this.c.addView(frameLayout, j3f.c(-1.0f, -1));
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
        kdVar.addView(gy3Var, j3f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, i4 + 84));
        m9d m9dVar = new m9d(activity, true, new hy3(this));
        this.i1 = m9dVar;
        m9dVar.setVisibility(4);
        if (z) {
            i5 = 22;
        } else {
            i5 = 0;
        }
        kdVar.addView(m9dVar, j3f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, i5 + 74));
        View view = new View(activity);
        this.m1 = view;
        view.setBackgroundColor(-16777216);
        view.setVisibility(4);
        if (z) {
            i6 = 22;
        } else {
            i6 = 0;
        }
        kdVar.addView(view, j3f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, i6 + 84));
        RadialProgressView radialProgressView = new RadialProgressView(activity, null);
        this.n1 = radialProgressView;
        radialProgressView.setVisibility(4);
        if (z) {
            i7 = 22;
        } else {
            i7 = 0;
        }
        kdVar.addView(radialProgressView, j3f.d(-2, -2.0f, 17, 0.0f, 0.0f, 0.0f, (i7 + 84) / 2));
        if (z) {
            TextView textView = new TextView(activity);
            f = 18.0f;
            textView.setTextSize(1, 16.0f);
            gzb.X(textView, eyb.d5, null);
            textView.setText(str2);
            textView.setSingleLine(true);
            textView.setTypeface(bm.o());
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
            kdVar.addView(textView, j3f.d(-1, -2.0f, 83, 0.0f, 0.0f, 0.0f, 77.0f));
        } else {
            f = 18.0f;
        }
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        gzb.X(textView2, eyb.j5, null);
        textView2.setText(str);
        textView2.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        textView2.setPadding(bm.M(f), 0, bm.M(f), 0);
        kdVar.addView(textView2, j3f.d(-1, -2.0f, 83, 0.0f, 0.0f, 0.0f, 57.0f));
        View view2 = new View(activity);
        gzb.h(eyb.E5, null, view2);
        kdVar.addView(view2, new FrameLayout.LayoutParams(-1, 1, 83));
        ((FrameLayout.LayoutParams) view2.getLayoutParams()).bottomMargin = bm.M(48.0f);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        gzb.h(eyb.b5, null, frameLayout2);
        kdVar.addView(frameLayout2, j3f.e(-1, 48, 83));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        frameLayout2.addView(linearLayout, j3f.e(-2, -1, 53));
        TextView textView3 = new TextView(activity);
        textView3.setTextSize(1, 14.0f);
        int i9 = eyb.i5;
        gzb.X(textView3, i9, null);
        textView3.setGravity(17);
        textView3.setSingleLine(true);
        textView3.setEllipsize(truncateAt);
        int i10 = eyb.C5;
        xv9 c0 = eyb.c0(eyb.v0(null, i10, false), 0, -1);
        czb M = gzb.M(i10);
        textView3.setBackground(c0);
        gzb.j(textView3, c0, null, M, null);
        textView3.setPadding(bm.M(f), 0, bm.M(f), 0);
        textView3.setText(ii6.M0(2131752000, null).toUpperCase());
        textView3.setTypeface(bm.o());
        frameLayout2.addView(textView3, j3f.r(-2, -1, 51));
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
                        hn8 a = bf3.c().a();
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
        frameLayout2.addView(linearLayout2, j3f.e(-2, -1, 17));
        ImageView imageView = new ImageView(activity);
        this.s1 = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131231280);
        imageView.setContentDescription(ii6.M0(2131754803, null));
        imageView.setEnabled(false);
        imageView.setAlpha(0.5f);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        gzb.s(imageView, i9, null, mode);
        xv9 c02 = eyb.c0(eyb.v0(null, i10, false), 0, -1);
        czb M2 = gzb.M(i10);
        imageView.setBackground(c02);
        gzb.j(imageView, c02, null, M2, null);
        linearLayout2.addView(imageView, j3f.d(48, 48.0f, 51, 0.0f, 0.0f, 4.0f, 0.0f));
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
                        hn8 a = bf3.c().a();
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
                        hn8 a = bf3.c().a();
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
        imageView2.setContentDescription(ii6.M0(2131751721, null));
        gzb.s(imageView2, i9, null, mode);
        xv9 c03 = eyb.c0(eyb.v0(null, i10, false), 0, -1);
        czb M3 = gzb.M(i10);
        imageView2.setBackground(c03);
        gzb.j(imageView2, c03, null, M3, null);
        linearLayout2.addView(imageView2, j3f.e(48, 48, 51));
        imageView2.setOnClickListener(onClickListener);
        TextView textView4 = new TextView(activity);
        this.q1 = textView4;
        textView4.setTextSize(1, 14.0f);
        gzb.X(textView4, i9, null);
        textView4.setGravity(17);
        textView4.setSingleLine(true);
        textView4.setEllipsize(truncateAt);
        xv9 c04 = eyb.c0(eyb.v0(null, i10, false), 0, -1);
        czb M4 = gzb.M(i10);
        textView4.setBackground(c04);
        gzb.j(textView4, c04, null, M4, null);
        textView4.setPadding(bm.M(f), 0, bm.M(f), 0);
        textView4.setText(ii6.M0(2131751726, null).toUpperCase());
        textView4.setTypeface(bm.o());
        linearLayout.addView(textView4, j3f.e(-2, -1, 51));
        textView4.setOnClickListener(onClickListener);
        TextView textView5 = new TextView(activity);
        textView5.setTextSize(1, 14.0f);
        gzb.X(textView5, i9, null);
        textView5.setGravity(17);
        textView5.setSingleLine(true);
        textView5.setEllipsize(truncateAt);
        xv9 c05 = eyb.c0(eyb.v0(null, i10, false), 0, -1);
        czb M5 = gzb.M(i10);
        textView5.setBackground(c05);
        gzb.j(textView5, c05, null, M5, null);
        textView5.setPadding(bm.M(f), 0, bm.M(f), 0);
        textView5.setText(ii6.M0(2131747440, null).toUpperCase());
        textView5.setTypeface(bm.o());
        linearLayout.addView(textView5, j3f.e(-2, -1, 51));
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
                        hn8 a = bf3.c().a();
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
        if (!m9d.a(str4) && !m9d.a(str3)) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            i8 = 0;
        } else {
            i8 = 4;
        }
        m9dVar.setVisibility(i8);
        if (z2) {
            i9d i9dVar = m9dVar.g0;
            i9dVar.setVisibility(4);
            b = 0;
            i9dVar.d(false, false);
            m9dVar.j(true, false);
        } else {
            b = 0;
        }
        this.x0 = new iy3(this, z2);
        this.v1 = new ey3(b, a.b, this);
        String e = m9d.e(str4);
        if (e != null || !z2) {
            radialProgressView.setVisibility(b);
            gy3Var.setVisibility(b);
            linearLayout2.setVisibility(b);
            if (e != null) {
                view.setVisibility(b);
            }
            textView4.setVisibility(4);
            gy3Var.setKeepScreenOn(true);
            m9dVar.setVisibility(4);
            m9dVar.getControlsView().setVisibility(4);
            m9dVar.getTextureView().setVisibility(4);
            if (m9dVar.getTextureImageView() != null) {
                m9dVar.getTextureImageView().setVisibility(4);
            }
            if (e != null && "disabled".equals(mj7.s1(this.a).n4.R0.f)) {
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

    public static void D0(e eVar, bb7 bb7Var, sl8 sl8Var, String str, String str2, String str3, String str4, int i, int i2, int i3, boolean z) {
        String str5;
        TLRPC.MessageMedia messageMedia;
        ky3 ky3Var = N1;
        if (ky3Var != null) {
            ky3Var.z0();
        }
        if (bb7Var != null && (messageMedia = bb7Var.k.media) != null && messageMedia.webpage != null) {
            str5 = m9d.e(str4);
        } else {
            str5 = null;
        }
        if (str5 != null) {
            PhotoViewer.r0().T1(null, eVar, null);
            PhotoViewer.r0().m1(bb7Var, null, null, null, null, null, null, 0, sl8Var, null, 0L, 0L, 0L, true, null, Integer.valueOf(i3));
            return;
        }
        ky3 ky3Var2 = new ky3(eVar.getParentActivity(), str, str2, str3, str4, i, i2, i3);
        ky3Var2.g0 = z;
        ky3Var2.h = z;
        ky3Var2.show();
    }

    @Override
    public final boolean A() {
        m9d m9dVar = this.i1;
        if (m9dVar.getVisibility() == 0 && m9dVar.U) {
            return false;
        }
        return true;
    }

    public final void A0() {
        int i;
        ImageView imageView;
        if (this.h1 != null && C0()) {
            if (this.J1 != this.h1) {
                m9d m9dVar = this.i1;
                if (m9dVar.V && (imageView = m9dVar.e0) != null) {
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
            kdVar.addView(gy3Var, 0, j3f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, i + 84));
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

    public final bf9 B0(boolean z, float f) {
        hn8 hn8Var;
        up4 up4Var;
        RectF rectF = new RectF();
        if (!z && (hn8Var = this.I1) != null && (up4Var = hn8Var.e) != null) {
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
        hn8 hn8Var = this.I1;
        if (hn8Var != null && hn8Var.g()) {
            return true;
        }
        return false;
    }

    public final void E0(View view, int i, int i2) {
        hn8 a = bf3.c().a();
        if (a != null) {
            a.b();
        }
        this.J1 = view;
        this.K1 = i;
        this.L1 = i2;
        hn8 k = bf3.c().k(this.M1);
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
        m9d m9dVar = this.i1;
        View aspectRatioView = m9dVar.getAspectRatioView();
        int[] iArr = this.u1;
        aspectRatioView.getLocationInWindow(iArr);
        iArr[0] = iArr[0] - M();
        if (!m9dVar.f() && !this.E1) {
            TextureView textureView = m9dVar.getTextureView();
            textureView.setTranslationX(iArr[0]);
            textureView.setTranslationY(iArr[1]);
            ImageView textureImageView = m9dVar.getTextureImageView();
            if (textureImageView != null) {
                textureImageView.setTranslationX(iArr[0]);
                textureImageView.setTranslationY(iArr[1]);
            }
        }
        View controlsView = m9dVar.getControlsView();
        if (controlsView.getParent() == this.c) {
            controlsView.setTranslationY(iArr[1]);
        } else {
            controlsView.setTranslationY(0.0f);
        }
    }

    @Override
    public final void W(Configuration configuration) {
        m9d m9dVar = this.i1;
        if (m9dVar.getVisibility() == 0 && m9dVar.x && !m9dVar.f()) {
            int i = configuration.orientation;
            boolean z = m9dVar.U;
            if (i == 2) {
                if (!z && !z) {
                    m9dVar.U = true;
                    m9dVar.m();
                    m9dVar.l(false);
                }
            } else if (z && z) {
                m9dVar.U = false;
                m9dVar.m();
                m9dVar.l(false);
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
                m9d m9dVar = this.i1;
                TextureView textureView = m9dVar.d;
                ImageView imageView = m9dVar.e;
                if (imageView != null) {
                    try {
                        int width = textureView.getWidth();
                        int height = textureView.getHeight();
                        Bitmap.Config config = Bitmap.Config.ARGB_8888;
                        Bitmap a = zd1.a(width, height);
                        m9dVar.h = a;
                        m9dVar.n.getBitmap(a);
                    } catch (Throwable th) {
                        Bitmap bitmap = m9dVar.h;
                        if (bitmap != null) {
                            bitmap.recycle();
                            m9dVar.h = null;
                        }
                        cg4.g(th, true);
                    }
                    if (m9dVar.h != null) {
                        imageView.setVisibility(0);
                        imageView.setImageBitmap(m9dVar.h);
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
        m9d m9dVar = this.i1;
        if (view == m9dVar.getControlsView()) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.width = m9dVar.getMeasuredWidth();
            int measuredHeight = m9dVar.getAspectRatioView().getMeasuredHeight();
            if (m9dVar.U) {
                M = 0;
            } else {
                M = bm.M(10.0f);
            }
            layoutParams.height = measuredHeight + M;
        }
        return false;
    }

    public final void y0() {
        hn8 hn8Var = this.I1;
        if (hn8Var != null) {
            this.I1 = null;
            hn8Var.a(new jn0((byte) 10));
            hn8Var.h();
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
        hn8 hn8Var = this.I1;
        if (hn8Var != null) {
            this.I1 = null;
            hn8Var.b();
        }
        m9d m9dVar = this.i1;
        if (m9dVar != null) {
            m9dVar.b();
        }
        N1 = null;
        F();
    }
}
