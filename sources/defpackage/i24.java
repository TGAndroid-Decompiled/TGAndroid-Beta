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
public final class i24 extends d01 {
    public static i24 Q1;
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
    public final c24 K1;
    public hv8 L1;
    public View M1;
    public int N1;
    public int O1;
    public final kb5 P1;
    public final d24 k1;
    public final p5f l1;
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
    public b24 y1;
    public final int z1;

    public i24(Activity activity, String str, String str2, String str3, String str4, int i, int i2, int i3) {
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
        this.K1 = new c24(this);
        this.P1 = new kb5(this);
        this.X = true;
        this.w0 = false;
        this.x0 = false;
        this.J1 = i3;
        if (g19.B(activity)) {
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
            Point point = an.q;
            this.z1 = point.x;
            this.A1 = point.y / 2;
        }
        FrameLayout frameLayout = new FrameLayout(activity);
        this.n1 = frameLayout;
        frameLayout.setKeepScreenOn(true);
        frameLayout.setBackgroundColor(-16777216);
        frameLayout.setFitsSystemWindows(true);
        frameLayout.setOnTouchListener(new q72((byte) 5));
        this.c.addView(frameLayout, tzg.c(-1.0f, -1));
        frameLayout.setVisibility(4);
        me meVar = new me((byte) 17, activity, this);
        this.u1 = meVar;
        meVar.setOnTouchListener(new q72((byte) 6));
        this.Q = meVar;
        d24 d24Var = new d24(this, activity, activity, (byte) 0);
        this.k1 = d24Var;
        d24Var.getSettings().setJavaScriptEnabled(true);
        d24Var.getSettings().setDomStorageEnabled(true);
        d24Var.getSettings().setMediaPlaybackRequiresUserGesture(false);
        d24Var.getSettings().setMixedContentMode(0);
        CookieManager.getInstance().setAcceptThirdPartyCookies(d24Var, true);
        d24Var.setWebChromeClient(new ow(this, (byte) 1));
        d24Var.setWebViewClient(new pw(this, (byte) 1));
        if (z) {
            i4 = 22;
        } else {
            i4 = 0;
        }
        meVar.addView(d24Var, tzg.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, i4 + 84));
        p5f p5fVar = new p5f(activity, true, new e24(this));
        this.l1 = p5fVar;
        p5fVar.setVisibility(4);
        if (z) {
            i5 = 22;
        } else {
            i5 = 0;
        }
        meVar.addView(p5fVar, tzg.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, i5 + 74));
        View view = new View(activity);
        this.p1 = view;
        view.setBackgroundColor(-16777216);
        view.setVisibility(4);
        if (z) {
            i6 = 22;
        } else {
            i6 = 0;
        }
        meVar.addView(view, tzg.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, i6 + 84));
        RadialProgressView radialProgressView = new RadialProgressView(activity, null);
        this.q1 = radialProgressView;
        radialProgressView.setVisibility(4);
        if (z) {
            i7 = 22;
        } else {
            i7 = 0;
        }
        meVar.addView(radialProgressView, tzg.d(-2, -2.0f, 17, 0.0f, 0.0f, 0.0f, (i7 + 84) / 2));
        if (z) {
            TextView textView = new TextView(activity);
            f = 18.0f;
            textView.setTextSize(1, 16.0f);
            qsd.X(textView, ord.d5, null);
            textView.setText(str2);
            textView.setSingleLine(true);
            textView.setTypeface(an.o());
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setPadding(an.M(18.0f), 0, an.M(18.0f), 0);
            meVar.addView(textView, tzg.d(-1, -2.0f, 83, 0.0f, 0.0f, 0.0f, 77.0f));
        } else {
            f = 18.0f;
        }
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        qsd.X(textView2, ord.j5, null);
        textView2.setText(str);
        textView2.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        textView2.setPadding(an.M(f), 0, an.M(f), 0);
        meVar.addView(textView2, tzg.d(-1, -2.0f, 83, 0.0f, 0.0f, 0.0f, 57.0f));
        View view2 = new View(activity);
        qsd.h(ord.E5, null, view2);
        meVar.addView(view2, new FrameLayout.LayoutParams(-1, 1, 83));
        ((FrameLayout.LayoutParams) view2.getLayoutParams()).bottomMargin = an.M(48.0f);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        qsd.h(ord.b5, null, frameLayout2);
        meVar.addView(frameLayout2, tzg.e(-1, 48, 83));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        frameLayout2.addView(linearLayout, tzg.e(-2, -1, 53));
        TextView textView3 = new TextView(activity);
        textView3.setTextSize(1, 14.0f);
        int i9 = ord.i5;
        qsd.X(textView3, i9, null);
        textView3.setGravity(17);
        textView3.setSingleLine(true);
        textView3.setEllipsize(truncateAt);
        int i10 = ord.C5;
        e4a d0 = ord.d0(ord.v0(null, i10, false), 0, -1);
        msd M = qsd.M(i10);
        textView3.setBackground(d0);
        qsd.j(textView3, d0, null, M, null);
        textView3.setPadding(an.M(f), 0, an.M(f), 0);
        textView3.setText(qo6.M0(2131751964, null).toUpperCase());
        textView3.setTypeface(an.o());
        frameLayout2.addView(textView3, tzg.r(-2, -1, 51));
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final i24 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b2 = r2;
                i24 i24Var = this.b;
                switch (b2) {
                    case 0:
                        i24Var.dismiss();
                        return;
                    case 1:
                        d24 d24Var2 = i24Var.k1;
                        hv8 b3 = rh3.c().b();
                        if (b3 != null) {
                            b3.b();
                            Objects.requireNonNull(view3);
                            an.i3(new he(view3, (byte) 2), 300L);
                            return;
                        } else if (i24Var.q1.getVisibility() != 0) {
                            i24Var.F0(d24Var2, i24Var.z1, i24Var.A1);
                            if (i24Var.w1) {
                                d24Var2.evaluateJavascript("hideControls();", null);
                            }
                            i24Var.b.setTranslationY(0.0f);
                            i24Var.C();
                            return;
                        } else {
                            return;
                        }
                    case 2:
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", i24Var.B1));
                        } catch (Exception e) {
                            mk4.g(e, true);
                        }
                        Activity activity2 = i24Var.r1;
                        if (activity2 instanceof LaunchActivity) {
                            ((LaunchActivity) activity2).I0(new bv3((byte) 10));
                        }
                        i24Var.dismiss();
                        return;
                    default:
                        g31.u(i24Var.r1, i24Var.B1);
                        i24Var.dismiss();
                        return;
                }
            }
        });
        LinearLayout linearLayout2 = new LinearLayout(activity);
        this.s1 = linearLayout2;
        linearLayout2.setVisibility(4);
        frameLayout2.addView(linearLayout2, tzg.e(-2, -1, 17));
        ImageView imageView = new ImageView(activity);
        this.v1 = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131231283);
        imageView.setContentDescription(qo6.M0(2131754803, null));
        imageView.setEnabled(false);
        imageView.setAlpha(0.5f);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        qsd.s(imageView, i9, null, mode);
        e4a d02 = ord.d0(ord.v0(null, i10, false), 0, -1);
        msd M2 = qsd.M(i10);
        imageView.setBackground(d02);
        qsd.j(imageView, d02, null, M2, null);
        linearLayout2.addView(imageView, tzg.d(48, 48.0f, 51, 0.0f, 0.0f, 4.0f, 0.0f));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final i24 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b2 = r2;
                i24 i24Var = this.b;
                switch (b2) {
                    case 0:
                        i24Var.dismiss();
                        return;
                    case 1:
                        d24 d24Var2 = i24Var.k1;
                        hv8 b3 = rh3.c().b();
                        if (b3 != null) {
                            b3.b();
                            Objects.requireNonNull(view3);
                            an.i3(new he(view3, (byte) 2), 300L);
                            return;
                        } else if (i24Var.q1.getVisibility() != 0) {
                            i24Var.F0(d24Var2, i24Var.z1, i24Var.A1);
                            if (i24Var.w1) {
                                d24Var2.evaluateJavascript("hideControls();", null);
                            }
                            i24Var.b.setTranslationY(0.0f);
                            i24Var.C();
                            return;
                        } else {
                            return;
                        }
                    case 2:
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", i24Var.B1));
                        } catch (Exception e) {
                            mk4.g(e, true);
                        }
                        Activity activity2 = i24Var.r1;
                        if (activity2 instanceof LaunchActivity) {
                            ((LaunchActivity) activity2).I0(new bv3((byte) 10));
                        }
                        i24Var.dismiss();
                        return;
                    default:
                        g31.u(i24Var.r1, i24Var.B1);
                        i24Var.dismiss();
                        return;
                }
            }
        });
        View.OnClickListener onClickListener = new View.OnClickListener(this) {
            public final i24 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b2 = r2;
                i24 i24Var = this.b;
                switch (b2) {
                    case 0:
                        i24Var.dismiss();
                        return;
                    case 1:
                        d24 d24Var2 = i24Var.k1;
                        hv8 b3 = rh3.c().b();
                        if (b3 != null) {
                            b3.b();
                            Objects.requireNonNull(view3);
                            an.i3(new he(view3, (byte) 2), 300L);
                            return;
                        } else if (i24Var.q1.getVisibility() != 0) {
                            i24Var.F0(d24Var2, i24Var.z1, i24Var.A1);
                            if (i24Var.w1) {
                                d24Var2.evaluateJavascript("hideControls();", null);
                            }
                            i24Var.b.setTranslationY(0.0f);
                            i24Var.C();
                            return;
                        } else {
                            return;
                        }
                    case 2:
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", i24Var.B1));
                        } catch (Exception e) {
                            mk4.g(e, true);
                        }
                        Activity activity2 = i24Var.r1;
                        if (activity2 instanceof LaunchActivity) {
                            ((LaunchActivity) activity2).I0(new bv3((byte) 10));
                        }
                        i24Var.dismiss();
                        return;
                    default:
                        g31.u(i24Var.r1, i24Var.B1);
                        i24Var.dismiss();
                        return;
                }
            }
        };
        ImageView imageView2 = new ImageView(activity);
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(2131232118);
        imageView2.setContentDescription(qo6.M0(2131751685, null));
        qsd.s(imageView2, i9, null, mode);
        e4a d03 = ord.d0(ord.v0(null, i10, false), 0, -1);
        msd M3 = qsd.M(i10);
        imageView2.setBackground(d03);
        qsd.j(imageView2, d03, null, M3, null);
        linearLayout2.addView(imageView2, tzg.e(48, 48, 51));
        imageView2.setOnClickListener(onClickListener);
        TextView textView4 = new TextView(activity);
        this.t1 = textView4;
        textView4.setTextSize(1, 14.0f);
        qsd.X(textView4, i9, null);
        textView4.setGravity(17);
        textView4.setSingleLine(true);
        textView4.setEllipsize(truncateAt);
        e4a d04 = ord.d0(ord.v0(null, i10, false), 0, -1);
        msd M4 = qsd.M(i10);
        textView4.setBackground(d04);
        qsd.j(textView4, d04, null, M4, null);
        textView4.setPadding(an.M(f), 0, an.M(f), 0);
        textView4.setText(qo6.M0(2131751690, null).toUpperCase());
        textView4.setTypeface(an.o());
        linearLayout.addView(textView4, tzg.e(-2, -1, 51));
        textView4.setOnClickListener(onClickListener);
        TextView textView5 = new TextView(activity);
        textView5.setTextSize(1, 14.0f);
        qsd.X(textView5, i9, null);
        textView5.setGravity(17);
        textView5.setSingleLine(true);
        textView5.setEllipsize(truncateAt);
        e4a d05 = ord.d0(ord.v0(null, i10, false), 0, -1);
        msd M5 = qsd.M(i10);
        textView5.setBackground(d05);
        qsd.j(textView5, d05, null, M5, null);
        textView5.setPadding(an.M(f), 0, an.M(f), 0);
        textView5.setText(qo6.M0(2131747363, null).toUpperCase());
        textView5.setTypeface(an.o());
        linearLayout.addView(textView5, tzg.e(-2, -1, 51));
        textView5.setOnClickListener(new View.OnClickListener(this) {
            public final i24 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b2 = r2;
                i24 i24Var = this.b;
                switch (b2) {
                    case 0:
                        i24Var.dismiss();
                        return;
                    case 1:
                        d24 d24Var2 = i24Var.k1;
                        hv8 b3 = rh3.c().b();
                        if (b3 != null) {
                            b3.b();
                            Objects.requireNonNull(view3);
                            an.i3(new he(view3, (byte) 2), 300L);
                            return;
                        } else if (i24Var.q1.getVisibility() != 0) {
                            i24Var.F0(d24Var2, i24Var.z1, i24Var.A1);
                            if (i24Var.w1) {
                                d24Var2.evaluateJavascript("hideControls();", null);
                            }
                            i24Var.b.setTranslationY(0.0f);
                            i24Var.C();
                            return;
                        } else {
                            return;
                        }
                    case 2:
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", i24Var.B1));
                        } catch (Exception e) {
                            mk4.g(e, true);
                        }
                        Activity activity2 = i24Var.r1;
                        if (activity2 instanceof LaunchActivity) {
                            ((LaunchActivity) activity2).I0(new bv3((byte) 10));
                        }
                        i24Var.dismiss();
                        return;
                    default:
                        g31.u(i24Var.r1, i24Var.B1);
                        i24Var.dismiss();
                        return;
                }
            }
        });
        if (!p5f.a(str4) && !p5f.a(str3)) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            i8 = 0;
        } else {
            i8 = 4;
        }
        p5fVar.setVisibility(i8);
        if (z2) {
            l5f l5fVar = p5fVar.j0;
            l5fVar.setVisibility(4);
            b = 0;
            l5fVar.d(false, false);
            p5fVar.j(true, false);
        } else {
            b = 0;
        }
        this.A0 = new f24(this, z2);
        this.y1 = new b24(b, a.b, this);
        String e = p5f.e(str4);
        if (e != null || !z2) {
            radialProgressView.setVisibility(b);
            d24Var.setVisibility(b);
            linearLayout2.setVisibility(b);
            if (e != null) {
                view.setVisibility(b);
            }
            textView4.setVisibility(4);
            d24Var.setKeepScreenOn(true);
            p5fVar.setVisibility(4);
            p5fVar.getControlsView().setVisibility(4);
            p5fVar.getTextureView().setVisibility(4);
            if (p5fVar.getTextureImageView() != null) {
                p5fVar.getTextureImageView().setVisibility(4);
            }
            if (e != null && "disabled".equals(kq7.w1(this.a).r4.Z0.f)) {
                imageView.setVisibility(8);
            }
        }
        boolean canDetectOrientation = this.y1.canDetectOrientation();
        b24 b24Var = this.y1;
        if (canDetectOrientation) {
            b24Var.enable();
        } else {
            b24Var.disable();
            this.y1 = null;
        }
        Q1 = this;
    }

    public static void E0(e eVar, vh7 vh7Var, st8 st8Var, String str, String str2, String str3, String str4, int i, int i2, int i3, boolean z) {
        String str5;
        TLRPC.MessageMedia messageMedia;
        i24 i24Var = Q1;
        if (i24Var != null) {
            i24Var.A0();
        }
        if (vh7Var != null && (messageMedia = vh7Var.k.media) != null && messageMedia.webpage != null) {
            str5 = p5f.e(str4);
        } else {
            str5 = null;
        }
        if (str5 != null) {
            PhotoViewer.s0().U1(null, eVar, null);
            PhotoViewer.s0().n1(vh7Var, null, null, null, null, null, null, 0, st8Var, null, 0L, 0L, 0L, true, null, Integer.valueOf(i3));
            return;
        }
        i24 i24Var2 = new i24(eVar.getParentActivity(), str, str2, str3, str4, i, i2, i3);
        i24Var2.j0 = z;
        i24Var2.h = z;
        i24Var2.show();
    }

    @Override
    public final boolean A() {
        if (this.n1.getVisibility() != 0) {
            return true;
        }
        return false;
    }

    public final void A0() {
        d24 d24Var = this.k1;
        if (d24Var != null && d24Var.getVisibility() == 0) {
            this.u1.removeView(d24Var);
            d24Var.stopLoading();
            d24Var.loadUrl("about:blank");
            d24Var.destroy();
        }
        hv8 hv8Var = this.L1;
        if (hv8Var != null) {
            this.L1 = null;
            hv8Var.b();
        }
        p5f p5fVar = this.l1;
        if (p5fVar != null) {
            p5fVar.b();
        }
        Q1 = null;
        C();
    }

    public final void B0() {
        int i;
        ImageView imageView;
        if (this.k1 != null && D0()) {
            if (this.M1 != this.k1) {
                p5f p5fVar = this.l1;
                if (p5fVar.b0 && (imageView = p5fVar.h0) != null) {
                    imageView.callOnClick();
                    return;
                }
                return;
            }
            if (a.x) {
                try {
                    this.r1.startService(new Intent(a.b, BringAppForegroundService.class));
                } catch (Throwable th) {
                    mk4.g(th, true);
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
            d24 d24Var = this.k1;
            if (this.C1) {
                i = 22;
            } else {
                i = 0;
            }
            meVar.addView(d24Var, 0, tzg.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, i + 84));
            this.g0 = true;
            show();
            z0();
        }
    }

    @Override
    public final void C() {
        super.C();
        b24 b24Var = this.y1;
        if (b24Var != null) {
            b24Var.disable();
            this.y1 = null;
        }
    }

    public final mn9 C0(boolean z, float f) {
        hv8 hv8Var;
        mu4 mu4Var;
        RectF rectF = new RectF();
        if (!z && (hv8Var = this.L1) != null && (mu4Var = hv8Var.e) != null) {
            mu4Var.g(rectF);
        } else {
            mu4.k(rectF, 1000, Math.round(1000.0f / f));
        }
        ?? obj = new Object();
        obj.a = rectF.left;
        obj.b = rectF.top;
        obj.c = rectF.width();
        obj.d = rectF.height();
        return obj;
    }

    public final boolean D0() {
        hv8 hv8Var = this.L1;
        if (hv8Var != null && hv8Var.g()) {
            return true;
        }
        return false;
    }

    public final void F0(View view, int i, int i2) {
        hv8 b = rh3.c().b();
        if (b != null) {
            b.b();
        }
        this.M1 = view;
        this.N1 = i;
        this.O1 = i2;
        hv8 h = rh3.c().h(this.P1);
        this.L1 = h;
        h.i(this.r1, null, true);
    }

    public final void G0() {
        p5f p5fVar = this.l1;
        View aspectRatioView = p5fVar.getAspectRatioView();
        int[] iArr = this.x1;
        aspectRatioView.getLocationInWindow(iArr);
        iArr[0] = iArr[0] - L();
        if (!p5fVar.f() && !this.H1) {
            TextureView textureView = p5fVar.getTextureView();
            textureView.setTranslationX(iArr[0]);
            textureView.setTranslationY(iArr[1]);
            ImageView textureImageView = p5fVar.getTextureImageView();
            if (textureImageView != null) {
                textureImageView.setTranslationX(iArr[0]);
                textureImageView.setTranslationY(iArr[1]);
            }
        }
        View controlsView = p5fVar.getControlsView();
        if (controlsView.getParent() == this.c) {
            controlsView.setTranslationY(iArr[1]);
        } else {
            controlsView.setTranslationY(0.0f);
        }
    }

    @Override
    public final void W(Configuration configuration) {
        p5f p5fVar = this.l1;
        if (p5fVar.getVisibility() == 0 && p5fVar.x && !p5fVar.f()) {
            int i = configuration.orientation;
            boolean z = p5fVar.a0;
            if (i == 2) {
                if (!z && !z) {
                    p5fVar.a0 = true;
                    p5fVar.m();
                    p5fVar.l(false);
                }
            } else if (z && z) {
                p5fVar.a0 = false;
                p5fVar.m();
                p5fVar.l(false);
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
                p5f p5fVar = this.l1;
                TextureView textureView = p5fVar.d;
                ImageView imageView = p5fVar.e;
                if (imageView != null) {
                    try {
                        int width = textureView.getWidth();
                        int height = textureView.getHeight();
                        Bitmap.Config config = Bitmap.Config.ARGB_8888;
                        Bitmap a = y33.a(width, height);
                        p5fVar.h = a;
                        p5fVar.n.getBitmap(a);
                    } catch (Throwable th) {
                        Bitmap bitmap = p5fVar.h;
                        if (bitmap != null) {
                            bitmap.recycle();
                            p5fVar.h = null;
                        }
                        mk4.g(th, true);
                    }
                    if (p5fVar.h != null) {
                        imageView.setVisibility(0);
                        imageView.setImageBitmap(p5fVar.h);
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
    public final boolean f0(View view) {
        int M;
        p5f p5fVar = this.l1;
        if (view == p5fVar.getControlsView()) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.width = p5fVar.getMeasuredWidth();
            int measuredHeight = p5fVar.getAspectRatioView().getMeasuredHeight();
            if (p5fVar.a0) {
                M = 0;
            } else {
                M = an.M(10.0f);
            }
            layoutParams.height = measuredHeight + M;
        }
        return false;
    }

    @Override
    public final boolean z() {
        p5f p5fVar = this.l1;
        if (p5fVar.getVisibility() == 0 && p5fVar.a0) {
            return false;
        }
        return true;
    }

    public final void z0() {
        hv8 hv8Var = this.L1;
        if (hv8Var != null) {
            this.L1 = null;
            hv8Var.a(new wo0((byte) 10));
            hv8Var.h();
        }
    }
}
