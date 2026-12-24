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
public final class n24 extends i01 {
    public static n24 Q1;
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
    public final h24 K1;
    public lv8 L1;
    public View M1;
    public int N1;
    public int O1;
    public final ei3 P1;
    public final i24 k1;
    public final kmd l1;
    public View m1;
    public final FrameLayout n1;
    public WebChromeClient.CustomViewCallback o1;
    public final View p1;
    public final RadialProgressView q1;
    public final Activity r1;
    public final LinearLayout s1;
    public final TextView t1;
    public final me u1;
    public final ImageView v1;
    public boolean w1;
    public final int[] x1;
    public g24 y1;
    public final int z1;

    public n24(Activity activity, String str, String str2, String str3, String str4, int i, int i2, int i3) {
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
        this.K1 = new h24(this);
        this.P1 = new ei3(this);
        this.X = true;
        this.w0 = false;
        this.x0 = false;
        this.J1 = i3;
        if (j19.B(activity)) {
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
            Point point = cn.q;
            this.z1 = point.x;
            this.A1 = point.y / 2;
        }
        FrameLayout frameLayout = new FrameLayout(activity);
        this.n1 = frameLayout;
        frameLayout.setKeepScreenOn(true);
        frameLayout.setBackgroundColor(-16777216);
        frameLayout.setFitsSystemWindows(true);
        frameLayout.setOnTouchListener(new x72((byte) 5));
        this.c.addView(frameLayout, mgf.c(-1.0f, -1));
        frameLayout.setVisibility(4);
        me meVar = new me((byte) 17, activity, this);
        this.u1 = meVar;
        meVar.setOnTouchListener(new x72((byte) 6));
        this.Q = meVar;
        i24 i24Var = new i24(this, activity, activity, (byte) 0);
        this.k1 = i24Var;
        i24Var.getSettings().setJavaScriptEnabled(true);
        i24Var.getSettings().setDomStorageEnabled(true);
        i24Var.getSettings().setMediaPlaybackRequiresUserGesture(false);
        i24Var.getSettings().setMixedContentMode(0);
        CookieManager.getInstance().setAcceptThirdPartyCookies(i24Var, true);
        i24Var.setWebChromeClient(new qw(this, (byte) 1));
        i24Var.setWebViewClient(new rw(this, (byte) 1));
        if (z) {
            i4 = 22;
        } else {
            i4 = 0;
        }
        meVar.addView(i24Var, mgf.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, i4 + 84));
        kmd kmdVar = new kmd(activity, true, new k24(this));
        this.l1 = kmdVar;
        kmdVar.setVisibility(4);
        if (z) {
            i5 = 22;
        } else {
            i5 = 0;
        }
        meVar.addView(kmdVar, mgf.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, i5 + 74));
        View view = new View(activity);
        this.p1 = view;
        view.setBackgroundColor(-16777216);
        view.setVisibility(4);
        if (z) {
            i6 = 22;
        } else {
            i6 = 0;
        }
        meVar.addView(view, mgf.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, i6 + 84));
        RadialProgressView radialProgressView = new RadialProgressView(activity, null);
        this.q1 = radialProgressView;
        radialProgressView.setVisibility(4);
        if (z) {
            i7 = 22;
        } else {
            i7 = 0;
        }
        meVar.addView(radialProgressView, mgf.d(-2, -2.0f, 17, 0.0f, 0.0f, 0.0f, (i7 + 84) / 2));
        if (z) {
            TextView textView = new TextView(activity);
            f = 18.0f;
            textView.setTextSize(1, 16.0f);
            n9c.X(textView, l8c.d5, null);
            textView.setText(str2);
            textView.setSingleLine(true);
            textView.setTypeface(cn.o());
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setPadding(cn.M(18.0f), 0, cn.M(18.0f), 0);
            meVar.addView(textView, mgf.d(-1, -2.0f, 83, 0.0f, 0.0f, 0.0f, 77.0f));
        } else {
            f = 18.0f;
        }
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        n9c.X(textView2, l8c.j5, null);
        textView2.setText(str);
        textView2.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        textView2.setPadding(cn.M(f), 0, cn.M(f), 0);
        meVar.addView(textView2, mgf.d(-1, -2.0f, 83, 0.0f, 0.0f, 0.0f, 57.0f));
        View view2 = new View(activity);
        n9c.h(l8c.E5, null, view2);
        meVar.addView(view2, new FrameLayout.LayoutParams(-1, 1, 83));
        ((FrameLayout.LayoutParams) view2.getLayoutParams()).bottomMargin = cn.M(48.0f);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        n9c.h(l8c.b5, null, frameLayout2);
        meVar.addView(frameLayout2, mgf.e(-1, 48, 83));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        frameLayout2.addView(linearLayout, mgf.e(-2, -1, 53));
        TextView textView3 = new TextView(activity);
        textView3.setTextSize(1, 14.0f);
        int i9 = l8c.i5;
        n9c.X(textView3, i9, null);
        textView3.setGravity(17);
        textView3.setSingleLine(true);
        textView3.setEllipsize(truncateAt);
        int i10 = l8c.C5;
        l4a d0 = l8c.d0(l8c.v0(null, i10, false), 0, -1);
        j9c M = n9c.M(i10);
        textView3.setBackground(d0);
        n9c.j(textView3, d0, null, M, null);
        textView3.setPadding(cn.M(f), 0, cn.M(f), 0);
        textView3.setText(xo6.M0(2131751964, null).toUpperCase());
        textView3.setTypeface(cn.o());
        frameLayout2.addView(textView3, mgf.r(-2, -1, 51));
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final n24 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b2 = r2;
                n24 n24Var = this.b;
                switch (b2) {
                    case 0:
                        n24Var.dismiss();
                        return;
                    case 1:
                        i24 i24Var2 = n24Var.k1;
                        lv8 a = zh3.c().a();
                        if (a != null) {
                            a.b();
                            Objects.requireNonNull(view3);
                            cn.h3(new he(view3, (byte) 2), 300L);
                            return;
                        } else if (n24Var.q1.getVisibility() != 0) {
                            n24Var.F0(i24Var2, n24Var.z1, n24Var.A1);
                            if (n24Var.w1) {
                                i24Var2.evaluateJavascript("hideControls();", null);
                            }
                            n24Var.b.setTranslationY(0.0f);
                            n24Var.D();
                            return;
                        } else {
                            return;
                        }
                    case 2:
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", n24Var.B1));
                        } catch (Exception e) {
                            tk4.g(e, true);
                        }
                        Activity activity2 = n24Var.r1;
                        if (activity2 instanceof LaunchActivity) {
                            ((LaunchActivity) activity2).I0(new hv3((byte) 10));
                        }
                        n24Var.dismiss();
                        return;
                    default:
                        m31.u(n24Var.r1, n24Var.B1);
                        n24Var.dismiss();
                        return;
                }
            }
        });
        LinearLayout linearLayout2 = new LinearLayout(activity);
        this.s1 = linearLayout2;
        linearLayout2.setVisibility(4);
        frameLayout2.addView(linearLayout2, mgf.e(-2, -1, 17));
        ImageView imageView = new ImageView(activity);
        this.v1 = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131231283);
        imageView.setContentDescription(xo6.M0(2131754803, null));
        imageView.setEnabled(false);
        imageView.setAlpha(0.5f);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        n9c.s(imageView, i9, null, mode);
        l4a d02 = l8c.d0(l8c.v0(null, i10, false), 0, -1);
        j9c M2 = n9c.M(i10);
        imageView.setBackground(d02);
        n9c.j(imageView, d02, null, M2, null);
        linearLayout2.addView(imageView, mgf.d(48, 48.0f, 51, 0.0f, 0.0f, 4.0f, 0.0f));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final n24 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b2 = r2;
                n24 n24Var = this.b;
                switch (b2) {
                    case 0:
                        n24Var.dismiss();
                        return;
                    case 1:
                        i24 i24Var2 = n24Var.k1;
                        lv8 a = zh3.c().a();
                        if (a != null) {
                            a.b();
                            Objects.requireNonNull(view3);
                            cn.h3(new he(view3, (byte) 2), 300L);
                            return;
                        } else if (n24Var.q1.getVisibility() != 0) {
                            n24Var.F0(i24Var2, n24Var.z1, n24Var.A1);
                            if (n24Var.w1) {
                                i24Var2.evaluateJavascript("hideControls();", null);
                            }
                            n24Var.b.setTranslationY(0.0f);
                            n24Var.D();
                            return;
                        } else {
                            return;
                        }
                    case 2:
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", n24Var.B1));
                        } catch (Exception e) {
                            tk4.g(e, true);
                        }
                        Activity activity2 = n24Var.r1;
                        if (activity2 instanceof LaunchActivity) {
                            ((LaunchActivity) activity2).I0(new hv3((byte) 10));
                        }
                        n24Var.dismiss();
                        return;
                    default:
                        m31.u(n24Var.r1, n24Var.B1);
                        n24Var.dismiss();
                        return;
                }
            }
        });
        View.OnClickListener onClickListener = new View.OnClickListener(this) {
            public final n24 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b2 = r2;
                n24 n24Var = this.b;
                switch (b2) {
                    case 0:
                        n24Var.dismiss();
                        return;
                    case 1:
                        i24 i24Var2 = n24Var.k1;
                        lv8 a = zh3.c().a();
                        if (a != null) {
                            a.b();
                            Objects.requireNonNull(view3);
                            cn.h3(new he(view3, (byte) 2), 300L);
                            return;
                        } else if (n24Var.q1.getVisibility() != 0) {
                            n24Var.F0(i24Var2, n24Var.z1, n24Var.A1);
                            if (n24Var.w1) {
                                i24Var2.evaluateJavascript("hideControls();", null);
                            }
                            n24Var.b.setTranslationY(0.0f);
                            n24Var.D();
                            return;
                        } else {
                            return;
                        }
                    case 2:
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", n24Var.B1));
                        } catch (Exception e) {
                            tk4.g(e, true);
                        }
                        Activity activity2 = n24Var.r1;
                        if (activity2 instanceof LaunchActivity) {
                            ((LaunchActivity) activity2).I0(new hv3((byte) 10));
                        }
                        n24Var.dismiss();
                        return;
                    default:
                        m31.u(n24Var.r1, n24Var.B1);
                        n24Var.dismiss();
                        return;
                }
            }
        };
        ImageView imageView2 = new ImageView(activity);
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(2131232118);
        imageView2.setContentDescription(xo6.M0(2131751685, null));
        n9c.s(imageView2, i9, null, mode);
        l4a d03 = l8c.d0(l8c.v0(null, i10, false), 0, -1);
        j9c M3 = n9c.M(i10);
        imageView2.setBackground(d03);
        n9c.j(imageView2, d03, null, M3, null);
        linearLayout2.addView(imageView2, mgf.e(48, 48, 51));
        imageView2.setOnClickListener(onClickListener);
        TextView textView4 = new TextView(activity);
        this.t1 = textView4;
        textView4.setTextSize(1, 14.0f);
        n9c.X(textView4, i9, null);
        textView4.setGravity(17);
        textView4.setSingleLine(true);
        textView4.setEllipsize(truncateAt);
        l4a d04 = l8c.d0(l8c.v0(null, i10, false), 0, -1);
        j9c M4 = n9c.M(i10);
        textView4.setBackground(d04);
        n9c.j(textView4, d04, null, M4, null);
        textView4.setPadding(cn.M(f), 0, cn.M(f), 0);
        textView4.setText(xo6.M0(2131751690, null).toUpperCase());
        textView4.setTypeface(cn.o());
        linearLayout.addView(textView4, mgf.e(-2, -1, 51));
        textView4.setOnClickListener(onClickListener);
        TextView textView5 = new TextView(activity);
        textView5.setTextSize(1, 14.0f);
        n9c.X(textView5, i9, null);
        textView5.setGravity(17);
        textView5.setSingleLine(true);
        textView5.setEllipsize(truncateAt);
        l4a d05 = l8c.d0(l8c.v0(null, i10, false), 0, -1);
        j9c M5 = n9c.M(i10);
        textView5.setBackground(d05);
        n9c.j(textView5, d05, null, M5, null);
        textView5.setPadding(cn.M(f), 0, cn.M(f), 0);
        textView5.setText(xo6.M0(2131747360, null).toUpperCase());
        textView5.setTypeface(cn.o());
        linearLayout.addView(textView5, mgf.e(-2, -1, 51));
        textView5.setOnClickListener(new View.OnClickListener(this) {
            public final n24 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b2 = r2;
                n24 n24Var = this.b;
                switch (b2) {
                    case 0:
                        n24Var.dismiss();
                        return;
                    case 1:
                        i24 i24Var2 = n24Var.k1;
                        lv8 a = zh3.c().a();
                        if (a != null) {
                            a.b();
                            Objects.requireNonNull(view3);
                            cn.h3(new he(view3, (byte) 2), 300L);
                            return;
                        } else if (n24Var.q1.getVisibility() != 0) {
                            n24Var.F0(i24Var2, n24Var.z1, n24Var.A1);
                            if (n24Var.w1) {
                                i24Var2.evaluateJavascript("hideControls();", null);
                            }
                            n24Var.b.setTranslationY(0.0f);
                            n24Var.D();
                            return;
                        } else {
                            return;
                        }
                    case 2:
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", n24Var.B1));
                        } catch (Exception e) {
                            tk4.g(e, true);
                        }
                        Activity activity2 = n24Var.r1;
                        if (activity2 instanceof LaunchActivity) {
                            ((LaunchActivity) activity2).I0(new hv3((byte) 10));
                        }
                        n24Var.dismiss();
                        return;
                    default:
                        m31.u(n24Var.r1, n24Var.B1);
                        n24Var.dismiss();
                        return;
                }
            }
        });
        if (!kmd.a(str4) && !kmd.a(str3)) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            i8 = 0;
        } else {
            i8 = 4;
        }
        kmdVar.setVisibility(i8);
        if (z2) {
            gmd gmdVar = kmdVar.j0;
            gmdVar.setVisibility(4);
            b = 0;
            gmdVar.d(false, false);
            kmdVar.j(true, false);
        } else {
            b = 0;
        }
        this.A0 = new l24(this, z2);
        this.y1 = new g24(b, a.b, this);
        String e = kmd.e(str4);
        if (e != null || !z2) {
            radialProgressView.setVisibility(b);
            i24Var.setVisibility(b);
            linearLayout2.setVisibility(b);
            if (e != null) {
                view.setVisibility(b);
            }
            textView4.setVisibility(4);
            i24Var.setKeepScreenOn(true);
            kmdVar.setVisibility(4);
            kmdVar.getControlsView().setVisibility(4);
            kmdVar.getTextureView().setVisibility(4);
            if (kmdVar.getTextureImageView() != null) {
                kmdVar.getTextureImageView().setVisibility(4);
            }
            if (e != null && "disabled".equals(pq7.v1(this.a).r4.X0.f)) {
                imageView.setVisibility(8);
            }
        }
        boolean canDetectOrientation = this.y1.canDetectOrientation();
        g24 g24Var = this.y1;
        if (canDetectOrientation) {
            g24Var.enable();
        } else {
            g24Var.disable();
            this.y1 = null;
        }
        Q1 = this;
    }

    public static void E0(e eVar, fi7 fi7Var, wt8 wt8Var, String str, String str2, String str3, String str4, int i, int i2, int i3, boolean z) {
        String str5;
        TLRPC.MessageMedia messageMedia;
        n24 n24Var = Q1;
        if (n24Var != null) {
            n24Var.A0();
        }
        if (fi7Var != null && (messageMedia = fi7Var.k.media) != null && messageMedia.webpage != null) {
            str5 = kmd.e(str4);
        } else {
            str5 = null;
        }
        if (str5 != null) {
            PhotoViewer.r0().U1(null, eVar, null);
            PhotoViewer.r0().n1(fi7Var, null, null, null, null, null, null, 0, wt8Var, null, 0L, 0L, 0L, true, null, Integer.valueOf(i3));
            return;
        }
        n24 n24Var2 = new n24(eVar.getParentActivity(), str, str2, str3, str4, i, i2, i3);
        n24Var2.j0 = z;
        n24Var2.h = z;
        n24Var2.show();
    }

    @Override
    public final boolean A() {
        kmd kmdVar = this.l1;
        if (kmdVar.getVisibility() == 0 && kmdVar.a0) {
            return false;
        }
        return true;
    }

    public final void A0() {
        i24 i24Var = this.k1;
        if (i24Var != null && i24Var.getVisibility() == 0) {
            this.u1.removeView(i24Var);
            i24Var.stopLoading();
            i24Var.loadUrl("about:blank");
            i24Var.destroy();
        }
        lv8 lv8Var = this.L1;
        if (lv8Var != null) {
            this.L1 = null;
            lv8Var.b();
        }
        kmd kmdVar = this.l1;
        if (kmdVar != null) {
            kmdVar.b();
        }
        Q1 = null;
        D();
    }

    @Override
    public final boolean B() {
        if (this.n1.getVisibility() != 0) {
            return true;
        }
        return false;
    }

    public final void B0() {
        int i;
        ImageView imageView;
        if (this.k1 != null && D0()) {
            if (this.M1 != this.k1) {
                kmd kmdVar = this.l1;
                if (kmdVar.b0 && (imageView = kmdVar.h0) != null) {
                    imageView.callOnClick();
                    return;
                }
                return;
            }
            if (a.x) {
                try {
                    this.r1.startService(new Intent(a.b, BringAppForegroundService.class));
                } catch (Throwable th) {
                    tk4.g(th, true);
                }
            }
            if (this.w1) {
                this.k1.evaluateJavascript("showControls();", null);
            }
            ViewGroup viewGroup = (ViewGroup) this.k1.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(this.k1);
            }
            me meVar = this.u1;
            i24 i24Var = this.k1;
            if (this.C1) {
                i = 22;
            } else {
                i = 0;
            }
            meVar.addView(i24Var, 0, mgf.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, i + 84));
            this.g0 = true;
            show();
            z0();
        }
    }

    public final sn9 C0(boolean z, float f) {
        lv8 lv8Var;
        su4 su4Var;
        RectF rectF = new RectF();
        if (!z && (lv8Var = this.L1) != null && (su4Var = lv8Var.e) != null) {
            su4Var.g(rectF);
        } else {
            su4.k(rectF, 1000, Math.round(1000.0f / f));
        }
        ?? obj = new Object();
        obj.a = rectF.left;
        obj.b = rectF.top;
        obj.c = rectF.width();
        obj.d = rectF.height();
        return obj;
    }

    @Override
    public final void D() {
        super.D();
        g24 g24Var = this.y1;
        if (g24Var != null) {
            g24Var.disable();
            this.y1 = null;
        }
    }

    public final boolean D0() {
        lv8 lv8Var = this.L1;
        if (lv8Var != null && lv8Var.g()) {
            return true;
        }
        return false;
    }

    public final void F0(View view, int i, int i2) {
        lv8 a = zh3.c().a();
        if (a != null) {
            a.b();
        }
        this.M1 = view;
        this.N1 = i;
        this.O1 = i2;
        lv8 h = zh3.c().h(this.P1);
        this.L1 = h;
        h.i(this.r1, null, true);
    }

    public final void G0() {
        kmd kmdVar = this.l1;
        View aspectRatioView = kmdVar.getAspectRatioView();
        int[] iArr = this.x1;
        aspectRatioView.getLocationInWindow(iArr);
        iArr[0] = iArr[0] - M();
        if (!kmdVar.f() && !this.H1) {
            TextureView textureView = kmdVar.getTextureView();
            textureView.setTranslationX(iArr[0]);
            textureView.setTranslationY(iArr[1]);
            ImageView textureImageView = kmdVar.getTextureImageView();
            if (textureImageView != null) {
                textureImageView.setTranslationX(iArr[0]);
                textureImageView.setTranslationY(iArr[1]);
            }
        }
        View controlsView = kmdVar.getControlsView();
        if (controlsView.getParent() == this.c) {
            controlsView.setTranslationY(iArr[1]);
        } else {
            controlsView.setTranslationY(0.0f);
        }
    }

    @Override
    public final void W(Configuration configuration) {
        kmd kmdVar = this.l1;
        if (kmdVar.getVisibility() == 0 && kmdVar.x && !kmdVar.f()) {
            int i = configuration.orientation;
            boolean z = kmdVar.a0;
            if (i == 2) {
                if (!z && !z) {
                    kmdVar.a0 = true;
                    kmdVar.m();
                    kmdVar.l(false);
                }
            } else if (z && z) {
                kmdVar.a0 = false;
                kmdVar.m();
                kmdVar.l(false);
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
                kmd kmdVar = this.l1;
                TextureView textureView = kmdVar.d;
                ImageView imageView = kmdVar.e;
                if (imageView != null) {
                    try {
                        int width = textureView.getWidth();
                        int height = textureView.getHeight();
                        Bitmap.Config config = Bitmap.Config.ARGB_8888;
                        Bitmap a = qf1.a(width, height);
                        kmdVar.h = a;
                        kmdVar.n.getBitmap(a);
                    } catch (Throwable th) {
                        Bitmap bitmap = kmdVar.h;
                        if (bitmap != null) {
                            bitmap.recycle();
                            kmdVar.h = null;
                        }
                        tk4.g(th, true);
                    }
                    if (kmdVar.h != null) {
                        imageView.setVisibility(0);
                        imageView.setImageBitmap(kmdVar.h);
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
        if (view == this.l1.getControlsView()) {
            G0();
            return false;
        }
        return false;
    }

    @Override
    public final boolean e0(View view) {
        int M;
        kmd kmdVar = this.l1;
        if (view == kmdVar.getControlsView()) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.width = kmdVar.getMeasuredWidth();
            int measuredHeight = kmdVar.getAspectRatioView().getMeasuredHeight();
            if (kmdVar.a0) {
                M = 0;
            } else {
                M = cn.M(10.0f);
            }
            layoutParams.height = measuredHeight + M;
        }
        return false;
    }

    public final void z0() {
        lv8 lv8Var = this.L1;
        if (lv8Var != null) {
            this.L1 = null;
            lv8Var.a(new ap0((byte) 10));
            lv8Var.h();
        }
    }
}
