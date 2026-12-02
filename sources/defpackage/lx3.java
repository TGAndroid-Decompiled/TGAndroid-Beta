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
public final class lx3 extends ky0 {
    public static lx3 N1;
    public final String A1;
    public int B1;
    public boolean C1;
    public boolean D1;
    public boolean E1;
    public int F1;
    public final int G1;
    public final gx3 H1;
    public sj8 I1;
    public View J1;
    public int K1;
    public int L1;
    public final if9 M1;
    public final hx3 h1;
    public final z4d i1;
    public View j1;
    public final FrameLayout k1;
    public WebChromeClient.CustomViewCallback l1;
    public final View m1;
    public final RadialProgressView n1;
    public final Activity o1;
    public final LinearLayout p1;
    public final TextView q1;
    public final gd r1;
    public final ImageView s1;
    public boolean t1;
    public final int[] u1;
    public fx3 v1;
    public final int w1;
    public final int x1;
    public final String y1;
    public final boolean z1;

    public lx3(Activity activity, String str, String str2, String str3, String str4, int i, int i2, int i3) {
        super(activity, false);
        float f;
        byte b;
        this.u1 = new int[2];
        this.B1 = -2;
        this.H1 = new gx3(this);
        this.M1 = new if9(this, (byte) 28);
        this.U = true;
        this.t0 = false;
        this.u0 = false;
        this.G1 = i3;
        if (op8.A(activity)) {
            this.o1 = activity;
        }
        this.A1 = str4;
        boolean z = str2 != null && str2.length() > 0;
        this.z1 = z;
        this.y1 = str3;
        this.w1 = i;
        this.x1 = i2;
        if (i == 0 || i2 == 0) {
            Point point = ol.q;
            this.w1 = point.x;
            this.x1 = point.y / 2;
        }
        FrameLayout frameLayout = new FrameLayout(activity);
        this.k1 = frameLayout;
        frameLayout.setKeepScreenOn(true);
        frameLayout.setBackgroundColor(-16777216);
        frameLayout.setFitsSystemWindows(true);
        frameLayout.setOnTouchListener(new d12((byte) 7));
        this.c.addView(frameLayout, tye.c(-1.0f, -1));
        frameLayout.setVisibility(4);
        gd gdVar = new gd((byte) 17, activity, this);
        this.r1 = gdVar;
        gdVar.setOnTouchListener(new d12((byte) 8));
        this.N = gdVar;
        hx3 hx3Var = new hx3(this, activity, activity, (byte) 0);
        this.h1 = hx3Var;
        hx3Var.getSettings().setJavaScriptEnabled(true);
        hx3Var.getSettings().setDomStorageEnabled(true);
        hx3Var.getSettings().setMediaPlaybackRequiresUserGesture(false);
        hx3Var.getSettings().setMixedContentMode(0);
        CookieManager.getInstance().setAcceptThirdPartyCookies(hx3Var, true);
        hx3Var.setWebChromeClient(new dv(this, (byte) 1));
        hx3Var.setWebViewClient(new ev(this, (byte) 1));
        gdVar.addView(hx3Var, tye.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, (z ? 22 : 0) + 84));
        z4d z4dVar = new z4d(activity, true, new ix3(this));
        this.i1 = z4dVar;
        z4dVar.setVisibility(4);
        gdVar.addView(z4dVar, tye.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, (z ? 22 : 0) + 74));
        View view = new View(activity);
        this.m1 = view;
        view.setBackgroundColor(-16777216);
        view.setVisibility(4);
        gdVar.addView(view, tye.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, (z ? 22 : 0) + 84));
        RadialProgressView radialProgressView = new RadialProgressView(activity, null);
        this.n1 = radialProgressView;
        radialProgressView.setVisibility(4);
        gdVar.addView(radialProgressView, tye.d(-2, -2.0f, 17, 0.0f, 0.0f, 0.0f, ((z ? 22 : 0) + 84) / 2));
        if (z) {
            TextView textView = new TextView(activity);
            f = 18.0f;
            textView.setTextSize(1, 16.0f);
            vub.X(textView, xtb.j5, null);
            textView.setText(str2);
            textView.setSingleLine(true);
            textView.setTypeface(ol.o());
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setPadding(ol.M(18.0f), 0, ol.M(18.0f), 0);
            gdVar.addView(textView, tye.d(-1, -2.0f, 83, 0.0f, 0.0f, 0.0f, 77.0f));
        } else {
            f = 18.0f;
        }
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        vub.X(textView2, xtb.p5, null);
        textView2.setText(str);
        textView2.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        textView2.setPadding(ol.M(f), 0, ol.M(f), 0);
        gdVar.addView(textView2, tye.d(-1, -2.0f, 83, 0.0f, 0.0f, 0.0f, 57.0f));
        View view2 = new View(activity);
        vub.h(xtb.K5, null, view2);
        gdVar.addView(view2, new FrameLayout.LayoutParams(-1, 1, 83));
        ((FrameLayout.LayoutParams) view2.getLayoutParams()).bottomMargin = ol.M(48.0f);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        vub.h(xtb.h5, null, frameLayout2);
        gdVar.addView(frameLayout2, tye.e(-1, 48, 83));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        frameLayout2.addView(linearLayout, tye.e(-2, -1, 53));
        TextView textView3 = new TextView(activity);
        textView3.setTextSize(1, 14.0f);
        int i4 = xtb.o5;
        vub.X(textView3, i4, null);
        textView3.setGravity(17);
        textView3.setSingleLine(true);
        textView3.setEllipsize(truncateAt);
        int i5 = xtb.I5;
        eg0 f0 = xtb.f0(xtb.w0(null, i5, false), 0, -1);
        rub M = vub.M(i5);
        textView3.setBackground(f0);
        vub.j(textView3, f0, null, M, null);
        textView3.setPadding(ol.M(f), 0, ol.M(f), 0);
        textView3.setText(pf6.M0(2131751998, null).toUpperCase());
        textView3.setTypeface(ol.o());
        frameLayout2.addView(textView3, tye.r(-2, -1, 51));
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final lx3 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b2 = r2;
                lx3 lx3Var = this.b;
                switch (b2) {
                    case 0:
                        lx3Var.dismiss();
                        return;
                    case 1:
                        hx3 hx3Var2 = lx3Var.h1;
                        sj8 a = ee3.b().a();
                        if (a != null) {
                            a.b();
                            Objects.requireNonNull(view3);
                            ol.e3(new cd(view3, (byte) 2), 300L);
                            return;
                        } else if (lx3Var.n1.getVisibility() != 0) {
                            lx3Var.E0(hx3Var2, lx3Var.w1, lx3Var.x1);
                            if (lx3Var.t1) {
                                hx3Var2.evaluateJavascript("hideControls();", null);
                            }
                            lx3Var.b.setTranslationY(0.0f);
                            lx3Var.E();
                            return;
                        } else {
                            return;
                        }
                    case 2:
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", lx3Var.y1));
                        } catch (Exception e) {
                            ve4.g(e, true);
                        }
                        Activity activity2 = lx3Var.o1;
                        if (activity2 instanceof LaunchActivity) {
                            ((LaunchActivity) activity2).H0(new xt3((byte) 5));
                        }
                        lx3Var.dismiss();
                        return;
                    default:
                        k11.u(lx3Var.o1, lx3Var.y1);
                        lx3Var.dismiss();
                        return;
                }
            }
        });
        LinearLayout linearLayout2 = new LinearLayout(activity);
        this.p1 = linearLayout2;
        linearLayout2.setVisibility(4);
        frameLayout2.addView(linearLayout2, tye.e(-2, -1, 17));
        ImageView imageView = new ImageView(activity);
        this.s1 = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131231280);
        imageView.setContentDescription(pf6.M0(2131754803, null));
        imageView.setEnabled(false);
        imageView.setAlpha(0.5f);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        vub.s(imageView, i4, null, mode);
        eg0 f02 = xtb.f0(xtb.w0(null, i5, false), 0, -1);
        rub M2 = vub.M(i5);
        imageView.setBackground(f02);
        vub.j(imageView, f02, null, M2, null);
        linearLayout2.addView(imageView, tye.d(48, 48.0f, 51, 0.0f, 0.0f, 4.0f, 0.0f));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final lx3 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b2 = r2;
                lx3 lx3Var = this.b;
                switch (b2) {
                    case 0:
                        lx3Var.dismiss();
                        return;
                    case 1:
                        hx3 hx3Var2 = lx3Var.h1;
                        sj8 a = ee3.b().a();
                        if (a != null) {
                            a.b();
                            Objects.requireNonNull(view3);
                            ol.e3(new cd(view3, (byte) 2), 300L);
                            return;
                        } else if (lx3Var.n1.getVisibility() != 0) {
                            lx3Var.E0(hx3Var2, lx3Var.w1, lx3Var.x1);
                            if (lx3Var.t1) {
                                hx3Var2.evaluateJavascript("hideControls();", null);
                            }
                            lx3Var.b.setTranslationY(0.0f);
                            lx3Var.E();
                            return;
                        } else {
                            return;
                        }
                    case 2:
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", lx3Var.y1));
                        } catch (Exception e) {
                            ve4.g(e, true);
                        }
                        Activity activity2 = lx3Var.o1;
                        if (activity2 instanceof LaunchActivity) {
                            ((LaunchActivity) activity2).H0(new xt3((byte) 5));
                        }
                        lx3Var.dismiss();
                        return;
                    default:
                        k11.u(lx3Var.o1, lx3Var.y1);
                        lx3Var.dismiss();
                        return;
                }
            }
        });
        View.OnClickListener onClickListener = new View.OnClickListener(this) {
            public final lx3 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b2 = r2;
                lx3 lx3Var = this.b;
                switch (b2) {
                    case 0:
                        lx3Var.dismiss();
                        return;
                    case 1:
                        hx3 hx3Var2 = lx3Var.h1;
                        sj8 a = ee3.b().a();
                        if (a != null) {
                            a.b();
                            Objects.requireNonNull(view3);
                            ol.e3(new cd(view3, (byte) 2), 300L);
                            return;
                        } else if (lx3Var.n1.getVisibility() != 0) {
                            lx3Var.E0(hx3Var2, lx3Var.w1, lx3Var.x1);
                            if (lx3Var.t1) {
                                hx3Var2.evaluateJavascript("hideControls();", null);
                            }
                            lx3Var.b.setTranslationY(0.0f);
                            lx3Var.E();
                            return;
                        } else {
                            return;
                        }
                    case 2:
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", lx3Var.y1));
                        } catch (Exception e) {
                            ve4.g(e, true);
                        }
                        Activity activity2 = lx3Var.o1;
                        if (activity2 instanceof LaunchActivity) {
                            ((LaunchActivity) activity2).H0(new xt3((byte) 5));
                        }
                        lx3Var.dismiss();
                        return;
                    default:
                        k11.u(lx3Var.o1, lx3Var.y1);
                        lx3Var.dismiss();
                        return;
                }
            }
        };
        ImageView imageView2 = new ImageView(activity);
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(2131232111);
        imageView2.setContentDescription(pf6.M0(2131751719, null));
        vub.s(imageView2, i4, null, mode);
        eg0 f03 = xtb.f0(xtb.w0(null, i5, false), 0, -1);
        rub M3 = vub.M(i5);
        imageView2.setBackground(f03);
        vub.j(imageView2, f03, null, M3, null);
        linearLayout2.addView(imageView2, tye.e(48, 48, 51));
        imageView2.setOnClickListener(onClickListener);
        TextView textView4 = new TextView(activity);
        this.q1 = textView4;
        textView4.setTextSize(1, 14.0f);
        vub.X(textView4, i4, null);
        textView4.setGravity(17);
        textView4.setSingleLine(true);
        textView4.setEllipsize(truncateAt);
        eg0 f04 = xtb.f0(xtb.w0(null, i5, false), 0, -1);
        rub M4 = vub.M(i5);
        textView4.setBackground(f04);
        vub.j(textView4, f04, null, M4, null);
        textView4.setPadding(ol.M(f), 0, ol.M(f), 0);
        textView4.setText(pf6.M0(2131751724, null).toUpperCase());
        textView4.setTypeface(ol.o());
        linearLayout.addView(textView4, tye.e(-2, -1, 51));
        textView4.setOnClickListener(onClickListener);
        TextView textView5 = new TextView(activity);
        textView5.setTextSize(1, 14.0f);
        vub.X(textView5, i4, null);
        textView5.setGravity(17);
        textView5.setSingleLine(true);
        textView5.setEllipsize(truncateAt);
        eg0 f05 = xtb.f0(xtb.w0(null, i5, false), 0, -1);
        rub M5 = vub.M(i5);
        textView5.setBackground(f05);
        vub.j(textView5, f05, null, M5, null);
        textView5.setPadding(ol.M(f), 0, ol.M(f), 0);
        textView5.setText(pf6.M0(2131747512, null).toUpperCase());
        textView5.setTypeface(ol.o());
        linearLayout.addView(textView5, tye.e(-2, -1, 51));
        textView5.setOnClickListener(new View.OnClickListener(this) {
            public final lx3 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b2 = r2;
                lx3 lx3Var = this.b;
                switch (b2) {
                    case 0:
                        lx3Var.dismiss();
                        return;
                    case 1:
                        hx3 hx3Var2 = lx3Var.h1;
                        sj8 a = ee3.b().a();
                        if (a != null) {
                            a.b();
                            Objects.requireNonNull(view3);
                            ol.e3(new cd(view3, (byte) 2), 300L);
                            return;
                        } else if (lx3Var.n1.getVisibility() != 0) {
                            lx3Var.E0(hx3Var2, lx3Var.w1, lx3Var.x1);
                            if (lx3Var.t1) {
                                hx3Var2.evaluateJavascript("hideControls();", null);
                            }
                            lx3Var.b.setTranslationY(0.0f);
                            lx3Var.E();
                            return;
                        } else {
                            return;
                        }
                    case 2:
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", lx3Var.y1));
                        } catch (Exception e) {
                            ve4.g(e, true);
                        }
                        Activity activity2 = lx3Var.o1;
                        if (activity2 instanceof LaunchActivity) {
                            ((LaunchActivity) activity2).H0(new xt3((byte) 5));
                        }
                        lx3Var.dismiss();
                        return;
                    default:
                        k11.u(lx3Var.o1, lx3Var.y1);
                        lx3Var.dismiss();
                        return;
                }
            }
        });
        boolean z2 = z4d.a(str4) || z4d.a(str3);
        z4dVar.setVisibility(z2 ? 0 : 4);
        if (z2) {
            v4d v4dVar = z4dVar.g0;
            v4dVar.setVisibility(4);
            b = 0;
            v4dVar.d(false, false);
            z4dVar.j(true, false);
        } else {
            b = 0;
        }
        this.x0 = new jx3(this, z2);
        this.v1 = new fx3(b, a.b, this);
        String e = z4d.e(str4);
        if (e != null || !z2) {
            radialProgressView.setVisibility(b);
            hx3Var.setVisibility(b);
            linearLayout2.setVisibility(b);
            if (e != null) {
                view.setVisibility(b);
            }
            textView4.setVisibility(4);
            hx3Var.setKeepScreenOn(true);
            z4dVar.setVisibility(4);
            z4dVar.getControlsView().setVisibility(4);
            z4dVar.getTextureView().setVisibility(4);
            if (z4dVar.getTextureImageView() != null) {
                z4dVar.getTextureImageView().setVisibility(4);
            }
            if (e != null && "disabled".equals(zg7.s1(this.a).l4.R0.f)) {
                imageView.setVisibility(8);
            }
        }
        boolean canDetectOrientation = this.v1.canDetectOrientation();
        fx3 fx3Var = this.v1;
        if (canDetectOrientation) {
            fx3Var.enable();
        } else {
            fx3Var.disable();
            this.v1 = null;
        }
        N1 = this;
    }

    public static void D0(e eVar, t87 t87Var, bi8 bi8Var, String str, String str2, String str3, String str4, int i, int i2, int i3, boolean z) {
        String str5;
        TLRPC.MessageMedia messageMedia;
        lx3 lx3Var = N1;
        if (lx3Var != null) {
            lx3Var.z0();
        }
        if (t87Var != null && (messageMedia = t87Var.k.media) != null && messageMedia.webpage != null) {
            str5 = z4d.e(str4);
        } else {
            str5 = null;
        }
        if (str5 != null) {
            PhotoViewer.r0().T1(null, eVar, null);
            PhotoViewer.r0().m1(t87Var, null, null, null, null, null, null, 0, bi8Var, null, 0L, 0L, 0L, true, null, Integer.valueOf(i3));
            return;
        }
        lx3 lx3Var2 = new lx3(eVar.getParentActivity(), str, str2, str3, str4, i, i2, i3);
        lx3Var2.g0 = z;
        lx3Var2.h = z;
        lx3Var2.show();
    }

    @Override
    public final boolean A() {
        if (this.k1.getVisibility() != 0) {
            return true;
        }
        return false;
    }

    public final void A0() {
        int i;
        ImageView imageView;
        if (this.h1 != null && C0()) {
            if (this.J1 != this.h1) {
                z4d z4dVar = this.i1;
                if (z4dVar.V && (imageView = z4dVar.e0) != null) {
                    imageView.callOnClick();
                    return;
                }
                return;
            }
            if (a.x) {
                try {
                    this.o1.startService(new Intent(a.b, BringAppForegroundService.class));
                } catch (Throwable th) {
                    ve4.g(th, true);
                }
            }
            if (this.t1) {
                this.h1.evaluateJavascript("showControls();", null);
            }
            ViewGroup viewGroup = (ViewGroup) this.h1.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(this.h1);
            }
            gd gdVar = this.r1;
            hx3 hx3Var = this.h1;
            if (this.z1) {
                i = 22;
            } else {
                i = 0;
            }
            gdVar.addView(hx3Var, 0, tye.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, i + 84));
            this.d0 = true;
            show();
            y0();
        }
    }

    public final jb9 B0(boolean z, float f) {
        sj8 sj8Var;
        qo4 qo4Var;
        RectF rectF = new RectF();
        if (!z && (sj8Var = this.I1) != null && (qo4Var = sj8Var.e) != null) {
            qo4Var.g(rectF);
        } else {
            qo4.k(rectF, 1000, Math.round(1000.0f / f));
        }
        ?? obj = new Object();
        obj.a = rectF.left;
        obj.b = rectF.top;
        obj.c = rectF.width();
        obj.d = rectF.height();
        return obj;
    }

    public final boolean C0() {
        sj8 sj8Var = this.I1;
        if (sj8Var != null && sj8Var.g()) {
            return true;
        }
        return false;
    }

    @Override
    public final void E() {
        super.E();
        fx3 fx3Var = this.v1;
        if (fx3Var != null) {
            fx3Var.disable();
            this.v1 = null;
        }
    }

    public final void E0(View view, int i, int i2) {
        sj8 a = ee3.b().a();
        if (a != null) {
            a.b();
        }
        this.J1 = view;
        this.K1 = i;
        this.L1 = i2;
        sj8 h = ee3.b().h(this.M1);
        this.I1 = h;
        h.i(this.o1, null, true);
    }

    public final void F0() {
        z4d z4dVar = this.i1;
        View aspectRatioView = z4dVar.getAspectRatioView();
        int[] iArr = this.u1;
        aspectRatioView.getLocationInWindow(iArr);
        iArr[0] = iArr[0] - M();
        if (!z4dVar.f() && !this.E1) {
            TextureView textureView = z4dVar.getTextureView();
            textureView.setTranslationX(iArr[0]);
            textureView.setTranslationY(iArr[1]);
            ImageView textureImageView = z4dVar.getTextureImageView();
            if (textureImageView != null) {
                textureImageView.setTranslationX(iArr[0]);
                textureImageView.setTranslationY(iArr[1]);
            }
        }
        View controlsView = z4dVar.getControlsView();
        if (controlsView.getParent() == this.c) {
            controlsView.setTranslationY(iArr[1]);
        } else {
            controlsView.setTranslationY(0.0f);
        }
    }

    @Override
    public final void W(Configuration configuration) {
        z4d z4dVar = this.i1;
        if (z4dVar.getVisibility() == 0 && z4dVar.x && !z4dVar.f()) {
            int i = configuration.orientation;
            boolean z = z4dVar.U;
            if (i == 2) {
                if (!z && !z) {
                    z4dVar.U = true;
                    z4dVar.m();
                    z4dVar.l(false);
                }
            } else if (z && z) {
                z4dVar.U = false;
                z4dVar.m();
                z4dVar.l(false);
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
                z4d z4dVar = this.i1;
                TextureView textureView = z4dVar.d;
                ImageView imageView = z4dVar.e;
                if (imageView != null) {
                    try {
                        int width = textureView.getWidth();
                        int height = textureView.getHeight();
                        Bitmap.Config config = Bitmap.Config.ARGB_8888;
                        Bitmap a = ld1.a(width, height);
                        z4dVar.h = a;
                        z4dVar.n.getBitmap(a);
                    } catch (Throwable th) {
                        Bitmap bitmap = z4dVar.h;
                        if (bitmap != null) {
                            bitmap.recycle();
                            z4dVar.h = null;
                        }
                        ve4.g(th, true);
                    }
                    if (z4dVar.h != null) {
                        imageView.setVisibility(0);
                        imageView.setImageBitmap(z4dVar.h);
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
        z4d z4dVar = this.i1;
        if (view == z4dVar.getControlsView()) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.width = z4dVar.getMeasuredWidth();
            int measuredHeight = z4dVar.getAspectRatioView().getMeasuredHeight();
            if (z4dVar.U) {
                M = 0;
            } else {
                M = ol.M(10.0f);
            }
            layoutParams.height = measuredHeight + M;
        }
        return false;
    }

    public final void y0() {
        sj8 sj8Var = this.I1;
        if (sj8Var != null) {
            this.I1 = null;
            sj8Var.a(new ym0((byte) 10));
            sj8Var.h();
        }
    }

    @Override
    public final boolean z() {
        z4d z4dVar = this.i1;
        if (z4dVar.getVisibility() == 0 && z4dVar.U) {
            return false;
        }
        return true;
    }

    public final void z0() {
        hx3 hx3Var = this.h1;
        if (hx3Var != null && hx3Var.getVisibility() == 0) {
            this.r1.removeView(hx3Var);
            hx3Var.stopLoading();
            hx3Var.loadUrl("about:blank");
            hx3Var.destroy();
        }
        sj8 sj8Var = this.I1;
        if (sj8Var != null) {
            this.I1 = null;
            sj8Var.b();
        }
        z4d z4dVar = this.i1;
        if (z4dVar != null) {
            z4dVar.b();
        }
        N1 = null;
        E();
    }
}
