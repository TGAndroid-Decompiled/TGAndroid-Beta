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
public final class uv3 extends nx0 {
    public static uv3 R1;
    public final int A1;
    public final int B1;
    public final String C1;
    public final boolean D1;
    public final String E1;
    public int F1;
    public boolean G1;
    public boolean H1;
    public boolean I1;
    public int J1;
    public final int K1;
    public final pv3 L1;
    public wh8 M1;
    public View N1;
    public int O1;
    public int P1;
    public final rq9 Q1;
    public final qv3 l1;
    public final w2d m1;
    public View n1;
    public final FrameLayout o1;
    public WebChromeClient.CustomViewCallback p1;
    public final View q1;
    public final RadialProgressView r1;
    public final Activity s1;
    public final LinearLayout t1;
    public final TextView u1;
    public final zc v1;
    public final ImageView w1;
    public boolean x1;
    public final int[] y1;
    public ov3 z1;

    public uv3(Activity activity, String str, String str2, String str3, String str4, int i, int i2, int i3) {
        super(activity, false);
        float f;
        byte b;
        this.y1 = new int[2];
        this.F1 = -2;
        this.L1 = new pv3(this);
        this.Q1 = new rq9(this, (byte) 29);
        this.V = true;
        this.v0 = false;
        this.w0 = false;
        this.K1 = i3;
        if (tn8.A(activity)) {
            this.s1 = activity;
        }
        this.E1 = str4;
        boolean z = str2 != null && str2.length() > 0;
        this.D1 = z;
        this.C1 = str3;
        this.A1 = i;
        this.B1 = i2;
        if (i == 0 || i2 == 0) {
            Point point = hl.q;
            this.A1 = point.x;
            this.B1 = point.y / 2;
        }
        FrameLayout frameLayout = new FrameLayout(activity);
        this.o1 = frameLayout;
        frameLayout.setKeepScreenOn(true);
        frameLayout.setBackgroundColor(-16777216);
        frameLayout.setFitsSystemWindows(true);
        frameLayout.setOnTouchListener(new e02((byte) 7));
        this.c.addView(frameLayout, rwe.c(-1.0f, -1));
        frameLayout.setVisibility(4);
        zc zcVar = new zc((byte) 17, activity, this);
        this.v1 = zcVar;
        zcVar.setOnTouchListener(new e02((byte) 8));
        this.O = zcVar;
        qv3 qv3Var = new qv3(this, activity, activity, (byte) 0);
        this.l1 = qv3Var;
        qv3Var.getSettings().setJavaScriptEnabled(true);
        qv3Var.getSettings().setDomStorageEnabled(true);
        qv3Var.getSettings().setMediaPlaybackRequiresUserGesture(false);
        qv3Var.getSettings().setMixedContentMode(0);
        CookieManager.getInstance().setAcceptThirdPartyCookies(qv3Var, true);
        qv3Var.setWebChromeClient(new ru(this, (byte) 1));
        qv3Var.setWebViewClient(new su(this, (byte) 1));
        zcVar.addView(qv3Var, rwe.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, (z ? 22 : 0) + 84));
        w2d w2dVar = new w2d(activity, true, new rv3(this));
        this.m1 = w2dVar;
        w2dVar.setVisibility(4);
        zcVar.addView(w2dVar, rwe.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, (z ? 22 : 0) + 74));
        View view = new View(activity);
        this.q1 = view;
        view.setBackgroundColor(-16777216);
        view.setVisibility(4);
        zcVar.addView(view, rwe.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, (z ? 22 : 0) + 84));
        RadialProgressView radialProgressView = new RadialProgressView(activity, null);
        this.r1 = radialProgressView;
        radialProgressView.setVisibility(4);
        zcVar.addView(radialProgressView, rwe.d(-2, -2.0f, 17, 0.0f, 0.0f, 0.0f, ((z ? 22 : 0) + 84) / 2));
        if (z) {
            TextView textView = new TextView(activity);
            f = 18.0f;
            textView.setTextSize(1, 16.0f);
            vsb.X(textView, xrb.j5, null);
            textView.setText(str2);
            textView.setSingleLine(true);
            textView.setTypeface(hl.o());
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setPadding(hl.M(18.0f), 0, hl.M(18.0f), 0);
            zcVar.addView(textView, rwe.d(-1, -2.0f, 83, 0.0f, 0.0f, 0.0f, 77.0f));
        } else {
            f = 18.0f;
        }
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        vsb.X(textView2, xrb.p5, null);
        textView2.setText(str);
        textView2.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        textView2.setPadding(hl.M(f), 0, hl.M(f), 0);
        zcVar.addView(textView2, rwe.d(-1, -2.0f, 83, 0.0f, 0.0f, 0.0f, 57.0f));
        View view2 = new View(activity);
        vsb.h(xrb.K5, null, view2);
        zcVar.addView(view2, new FrameLayout.LayoutParams(-1, 1, 83));
        ((FrameLayout.LayoutParams) view2.getLayoutParams()).bottomMargin = hl.M(48.0f);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        vsb.h(xrb.h5, null, frameLayout2);
        zcVar.addView(frameLayout2, rwe.e(-1, 48, 83));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        frameLayout2.addView(linearLayout, rwe.e(-2, -1, 53));
        TextView textView3 = new TextView(activity);
        textView3.setTextSize(1, 14.0f);
        int i4 = xrb.o5;
        vsb.X(textView3, i4, null);
        textView3.setGravity(17);
        textView3.setSingleLine(true);
        textView3.setEllipsize(truncateAt);
        int i5 = xrb.I5;
        hf0 f0 = xrb.f0(xrb.w0(null, i5, false), 0, -1);
        rsb M = vsb.M(i5);
        textView3.setBackground(f0);
        vsb.j(textView3, f0, null, M, null);
        textView3.setPadding(hl.M(f), 0, hl.M(f), 0);
        textView3.setText(xd6.M0(2131751998, null).toUpperCase());
        textView3.setTypeface(hl.o());
        frameLayout2.addView(textView3, rwe.r(-2, -1, 51));
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final uv3 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b2 = r2;
                uv3 uv3Var = this.b;
                switch (b2) {
                    case 0:
                        uv3Var.dismiss();
                        return;
                    case 1:
                        qv3 qv3Var2 = uv3Var.l1;
                        wh8 a = rc3.b().a();
                        if (a != null) {
                            a.b();
                            Objects.requireNonNull(view3);
                            hl.e3(new vc(view3, (byte) 2), 300L);
                            return;
                        } else if (uv3Var.r1.getVisibility() != 0) {
                            uv3Var.K0(qv3Var2, uv3Var.A1, uv3Var.B1);
                            if (uv3Var.x1) {
                                qv3Var2.evaluateJavascript("hideControls();", null);
                            }
                            uv3Var.b.setTranslationY(0.0f);
                            uv3Var.H();
                            return;
                        } else {
                            return;
                        }
                    case 2:
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", uv3Var.C1));
                        } catch (Exception e) {
                            ed4.g(e, true);
                        }
                        Activity activity2 = uv3Var.s1;
                        if (activity2 instanceof LaunchActivity) {
                            ((LaunchActivity) activity2).H0(new js3((byte) 5));
                        }
                        uv3Var.dismiss();
                        return;
                    default:
                        n01.u(uv3Var.s1, uv3Var.C1);
                        uv3Var.dismiss();
                        return;
                }
            }
        });
        LinearLayout linearLayout2 = new LinearLayout(activity);
        this.t1 = linearLayout2;
        linearLayout2.setVisibility(4);
        frameLayout2.addView(linearLayout2, rwe.e(-2, -1, 17));
        ImageView imageView = new ImageView(activity);
        this.w1 = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131231280);
        imageView.setContentDescription(xd6.M0(2131754803, null));
        imageView.setEnabled(false);
        imageView.setAlpha(0.5f);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        vsb.s(imageView, i4, null, mode);
        hf0 f02 = xrb.f0(xrb.w0(null, i5, false), 0, -1);
        rsb M2 = vsb.M(i5);
        imageView.setBackground(f02);
        vsb.j(imageView, f02, null, M2, null);
        linearLayout2.addView(imageView, rwe.d(48, 48.0f, 51, 0.0f, 0.0f, 4.0f, 0.0f));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final uv3 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b2 = r2;
                uv3 uv3Var = this.b;
                switch (b2) {
                    case 0:
                        uv3Var.dismiss();
                        return;
                    case 1:
                        qv3 qv3Var2 = uv3Var.l1;
                        wh8 a = rc3.b().a();
                        if (a != null) {
                            a.b();
                            Objects.requireNonNull(view3);
                            hl.e3(new vc(view3, (byte) 2), 300L);
                            return;
                        } else if (uv3Var.r1.getVisibility() != 0) {
                            uv3Var.K0(qv3Var2, uv3Var.A1, uv3Var.B1);
                            if (uv3Var.x1) {
                                qv3Var2.evaluateJavascript("hideControls();", null);
                            }
                            uv3Var.b.setTranslationY(0.0f);
                            uv3Var.H();
                            return;
                        } else {
                            return;
                        }
                    case 2:
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", uv3Var.C1));
                        } catch (Exception e) {
                            ed4.g(e, true);
                        }
                        Activity activity2 = uv3Var.s1;
                        if (activity2 instanceof LaunchActivity) {
                            ((LaunchActivity) activity2).H0(new js3((byte) 5));
                        }
                        uv3Var.dismiss();
                        return;
                    default:
                        n01.u(uv3Var.s1, uv3Var.C1);
                        uv3Var.dismiss();
                        return;
                }
            }
        });
        View.OnClickListener onClickListener = new View.OnClickListener(this) {
            public final uv3 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b2 = r2;
                uv3 uv3Var = this.b;
                switch (b2) {
                    case 0:
                        uv3Var.dismiss();
                        return;
                    case 1:
                        qv3 qv3Var2 = uv3Var.l1;
                        wh8 a = rc3.b().a();
                        if (a != null) {
                            a.b();
                            Objects.requireNonNull(view3);
                            hl.e3(new vc(view3, (byte) 2), 300L);
                            return;
                        } else if (uv3Var.r1.getVisibility() != 0) {
                            uv3Var.K0(qv3Var2, uv3Var.A1, uv3Var.B1);
                            if (uv3Var.x1) {
                                qv3Var2.evaluateJavascript("hideControls();", null);
                            }
                            uv3Var.b.setTranslationY(0.0f);
                            uv3Var.H();
                            return;
                        } else {
                            return;
                        }
                    case 2:
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", uv3Var.C1));
                        } catch (Exception e) {
                            ed4.g(e, true);
                        }
                        Activity activity2 = uv3Var.s1;
                        if (activity2 instanceof LaunchActivity) {
                            ((LaunchActivity) activity2).H0(new js3((byte) 5));
                        }
                        uv3Var.dismiss();
                        return;
                    default:
                        n01.u(uv3Var.s1, uv3Var.C1);
                        uv3Var.dismiss();
                        return;
                }
            }
        };
        ImageView imageView2 = new ImageView(activity);
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(2131232111);
        imageView2.setContentDescription(xd6.M0(2131751719, null));
        vsb.s(imageView2, i4, null, mode);
        hf0 f03 = xrb.f0(xrb.w0(null, i5, false), 0, -1);
        rsb M3 = vsb.M(i5);
        imageView2.setBackground(f03);
        vsb.j(imageView2, f03, null, M3, null);
        linearLayout2.addView(imageView2, rwe.e(48, 48, 51));
        imageView2.setOnClickListener(onClickListener);
        TextView textView4 = new TextView(activity);
        this.u1 = textView4;
        textView4.setTextSize(1, 14.0f);
        vsb.X(textView4, i4, null);
        textView4.setGravity(17);
        textView4.setSingleLine(true);
        textView4.setEllipsize(truncateAt);
        hf0 f04 = xrb.f0(xrb.w0(null, i5, false), 0, -1);
        rsb M4 = vsb.M(i5);
        textView4.setBackground(f04);
        vsb.j(textView4, f04, null, M4, null);
        textView4.setPadding(hl.M(f), 0, hl.M(f), 0);
        textView4.setText(xd6.M0(2131751724, null).toUpperCase());
        textView4.setTypeface(hl.o());
        linearLayout.addView(textView4, rwe.e(-2, -1, 51));
        textView4.setOnClickListener(onClickListener);
        TextView textView5 = new TextView(activity);
        textView5.setTextSize(1, 14.0f);
        vsb.X(textView5, i4, null);
        textView5.setGravity(17);
        textView5.setSingleLine(true);
        textView5.setEllipsize(truncateAt);
        hf0 f05 = xrb.f0(xrb.w0(null, i5, false), 0, -1);
        rsb M5 = vsb.M(i5);
        textView5.setBackground(f05);
        vsb.j(textView5, f05, null, M5, null);
        textView5.setPadding(hl.M(f), 0, hl.M(f), 0);
        textView5.setText(xd6.M0(2131747517, null).toUpperCase());
        textView5.setTypeface(hl.o());
        linearLayout.addView(textView5, rwe.e(-2, -1, 51));
        textView5.setOnClickListener(new View.OnClickListener(this) {
            public final uv3 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b2 = r2;
                uv3 uv3Var = this.b;
                switch (b2) {
                    case 0:
                        uv3Var.dismiss();
                        return;
                    case 1:
                        qv3 qv3Var2 = uv3Var.l1;
                        wh8 a = rc3.b().a();
                        if (a != null) {
                            a.b();
                            Objects.requireNonNull(view3);
                            hl.e3(new vc(view3, (byte) 2), 300L);
                            return;
                        } else if (uv3Var.r1.getVisibility() != 0) {
                            uv3Var.K0(qv3Var2, uv3Var.A1, uv3Var.B1);
                            if (uv3Var.x1) {
                                qv3Var2.evaluateJavascript("hideControls();", null);
                            }
                            uv3Var.b.setTranslationY(0.0f);
                            uv3Var.H();
                            return;
                        } else {
                            return;
                        }
                    case 2:
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", uv3Var.C1));
                        } catch (Exception e) {
                            ed4.g(e, true);
                        }
                        Activity activity2 = uv3Var.s1;
                        if (activity2 instanceof LaunchActivity) {
                            ((LaunchActivity) activity2).H0(new js3((byte) 5));
                        }
                        uv3Var.dismiss();
                        return;
                    default:
                        n01.u(uv3Var.s1, uv3Var.C1);
                        uv3Var.dismiss();
                        return;
                }
            }
        });
        boolean z2 = w2d.a(str4) || w2d.a(str3);
        w2dVar.setVisibility(z2 ? 0 : 4);
        if (z2) {
            s2d s2dVar = w2dVar.g0;
            s2dVar.setVisibility(4);
            b = 0;
            s2dVar.d(false, false);
            w2dVar.j(true, false);
        } else {
            b = 0;
        }
        this.z0 = new sv3(this, z2);
        this.z1 = new ov3(b, a.b, this);
        String e = w2d.e(str4);
        if (e != null || !z2) {
            radialProgressView.setVisibility(b);
            qv3Var.setVisibility(b);
            linearLayout2.setVisibility(b);
            if (e != null) {
                view.setVisibility(b);
            }
            textView4.setVisibility(4);
            qv3Var.setKeepScreenOn(true);
            w2dVar.setVisibility(4);
            w2dVar.getControlsView().setVisibility(4);
            w2dVar.getTextureView().setVisibility(4);
            if (w2dVar.getTextureImageView() != null) {
                w2dVar.getTextureImageView().setVisibility(4);
            }
            if (e != null && "disabled".equals(ef7.s1(this.a).l4.R0.f)) {
                imageView.setVisibility(8);
            }
        }
        boolean canDetectOrientation = this.z1.canDetectOrientation();
        ov3 ov3Var = this.z1;
        if (canDetectOrientation) {
            ov3Var.enable();
        } else {
            ov3Var.disable();
            this.z1 = null;
        }
        R1 = this;
    }

    public static void J0(e eVar, a77 a77Var, gg8 gg8Var, String str, String str2, String str3, String str4, int i, int i2, int i3, boolean z) {
        String str5;
        TLRPC.MessageMedia messageMedia;
        uv3 uv3Var = R1;
        if (uv3Var != null) {
            uv3Var.F0();
        }
        if (a77Var != null && (messageMedia = a77Var.k.media) != null && messageMedia.webpage != null) {
            str5 = w2d.e(str4);
        } else {
            str5 = null;
        }
        if (str5 != null) {
            PhotoViewer.r0().T1(null, eVar, null);
            PhotoViewer.r0().m1(a77Var, null, null, null, null, null, null, 0, gg8Var, null, 0L, 0L, 0L, true, null, Integer.valueOf(i3));
            return;
        }
        uv3 uv3Var2 = new uv3(eVar.getParentActivity(), str, str2, str3, str4, i, i2, i3);
        uv3Var2.i0 = z;
        uv3Var2.n = z;
        uv3Var2.show();
    }

    @Override
    public final boolean D() {
        w2d w2dVar = this.m1;
        if (w2dVar.getVisibility() == 0 && w2dVar.U) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean E() {
        if (this.o1.getVisibility() != 0) {
            return true;
        }
        return false;
    }

    public final void E0() {
        wh8 wh8Var = this.M1;
        if (wh8Var != null) {
            this.M1 = null;
            wh8Var.a(new bm0((byte) 10));
            wh8Var.h();
        }
    }

    public final void F0() {
        qv3 qv3Var = this.l1;
        if (qv3Var != null && qv3Var.getVisibility() == 0) {
            this.v1.removeView(qv3Var);
            qv3Var.stopLoading();
            qv3Var.loadUrl("about:blank");
            qv3Var.destroy();
        }
        wh8 wh8Var = this.M1;
        if (wh8Var != null) {
            this.M1 = null;
            wh8Var.b();
        }
        w2d w2dVar = this.m1;
        if (w2dVar != null) {
            w2dVar.b();
        }
        R1 = null;
        H();
    }

    public final void G0() {
        int i;
        ImageView imageView;
        if (this.l1 != null && I0()) {
            if (this.N1 != this.l1) {
                w2d w2dVar = this.m1;
                if (w2dVar.V && (imageView = w2dVar.e0) != null) {
                    imageView.callOnClick();
                    return;
                }
                return;
            }
            if (a.x) {
                try {
                    this.s1.startService(new Intent(a.b, BringAppForegroundService.class));
                } catch (Throwable th) {
                    ed4.g(th, true);
                }
            }
            if (this.x1) {
                this.l1.evaluateJavascript("showControls();", null);
            }
            ViewGroup viewGroup = (ViewGroup) this.l1.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(this.l1);
            }
            zc zcVar = this.v1;
            qv3 qv3Var = this.l1;
            if (this.D1) {
                i = 22;
            } else {
                i = 0;
            }
            zcVar.addView(qv3Var, 0, rwe.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, i + 84));
            this.f0 = true;
            show();
            E0();
        }
    }

    @Override
    public final void H() {
        super.H();
        ov3 ov3Var = this.z1;
        if (ov3Var != null) {
            ov3Var.disable();
            this.z1 = null;
        }
    }

    public final o99 H0(boolean z, float f) {
        wh8 wh8Var;
        zm4 zm4Var;
        RectF rectF = new RectF();
        if (!z && (wh8Var = this.M1) != null && (zm4Var = wh8Var.e) != null) {
            zm4Var.g(rectF);
        } else {
            zm4.k(rectF, 1000, Math.round(1000.0f / f));
        }
        ?? obj = new Object();
        obj.a = rectF.left;
        obj.b = rectF.top;
        obj.c = rectF.width();
        obj.d = rectF.height();
        return obj;
    }

    public final boolean I0() {
        wh8 wh8Var = this.M1;
        if (wh8Var != null && wh8Var.g()) {
            return true;
        }
        return false;
    }

    public final void K0(View view, int i, int i2) {
        wh8 a = rc3.b().a();
        if (a != null) {
            a.b();
        }
        this.N1 = view;
        this.O1 = i;
        this.P1 = i2;
        wh8 k = rc3.b().k(this.Q1);
        this.M1 = k;
        k.i(this.s1, null, true);
    }

    public final void L0() {
        w2d w2dVar = this.m1;
        View aspectRatioView = w2dVar.getAspectRatioView();
        int[] iArr = this.y1;
        aspectRatioView.getLocationInWindow(iArr);
        iArr[0] = iArr[0] - Q();
        if (!w2dVar.f() && !this.I1) {
            TextureView textureView = w2dVar.getTextureView();
            textureView.setTranslationX(iArr[0]);
            textureView.setTranslationY(iArr[1]);
            ImageView textureImageView = w2dVar.getTextureImageView();
            if (textureImageView != null) {
                textureImageView.setTranslationX(iArr[0]);
                textureImageView.setTranslationY(iArr[1]);
            }
        }
        View controlsView = w2dVar.getControlsView();
        if (controlsView.getParent() == this.c) {
            controlsView.setTranslationY(iArr[1]);
        } else {
            controlsView.setTranslationY(0.0f);
        }
    }

    @Override
    public final void a0(Configuration configuration) {
        w2d w2dVar = this.m1;
        if (w2dVar.getVisibility() == 0 && w2dVar.x && !w2dVar.f()) {
            int i = configuration.orientation;
            boolean z = w2dVar.U;
            if (i == 2) {
                if (!z && !z) {
                    w2dVar.U = true;
                    w2dVar.m();
                    w2dVar.l(false);
                }
            } else if (z && z) {
                w2dVar.U = false;
                w2dVar.m();
                w2dVar.l(false);
            }
        }
    }

    @Override
    public final void b0() {
        int i = this.J1;
        if (i != 0) {
            int i2 = i - 1;
            this.J1 = i2;
            if (i2 == 0) {
                w2d w2dVar = this.m1;
                TextureView textureView = w2dVar.d;
                ImageView imageView = w2dVar.e;
                if (imageView != null) {
                    try {
                        int width = textureView.getWidth();
                        int height = textureView.getHeight();
                        Bitmap.Config config = Bitmap.Config.ARGB_8888;
                        Bitmap a = oc1.a(width, height);
                        w2dVar.h = a;
                        w2dVar.n.getBitmap(a);
                    } catch (Throwable th) {
                        Bitmap bitmap = w2dVar.h;
                        if (bitmap != null) {
                            bitmap.recycle();
                            w2dVar.h = null;
                        }
                        ed4.g(th, true);
                    }
                    if (w2dVar.h != null) {
                        imageView.setVisibility(0);
                        imageView.setImageBitmap(w2dVar.h);
                    } else {
                        imageView.setImageDrawable(null);
                    }
                }
                E0();
                return;
            }
            this.c.invalidate();
        }
    }

    @Override
    public final void e0(float f) {
        L0();
    }

    @Override
    public final boolean i0(View view, int i, int i2, int i3, int i4) {
        if (view == this.m1.getControlsView()) {
            L0();
            return false;
        }
        return false;
    }

    @Override
    public final boolean j0(View view, int i, int i2) {
        int M;
        w2d w2dVar = this.m1;
        if (view == w2dVar.getControlsView()) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.width = w2dVar.getMeasuredWidth();
            int measuredHeight = w2dVar.getAspectRatioView().getMeasuredHeight();
            if (w2dVar.U) {
                M = 0;
            } else {
                M = hl.M(10.0f);
            }
            layoutParams.height = measuredHeight + M;
        }
        return false;
    }
}
