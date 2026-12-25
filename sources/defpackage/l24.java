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
public final class l24 extends h01 {
    public static l24 Q1;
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
    public final g24 K1;
    public lu8 L1;
    public View M1;
    public int N1;
    public int O1;
    public final ci3 P1;
    public final h24 k1;
    public final bld l1;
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
    public f24 y1;
    public final int z1;

    public l24(Activity activity, String str, String str2, String str3, String str4, int i, int i2, int i3) {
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
        this.K1 = new g24(this);
        this.P1 = new ci3(this);
        this.X = true;
        this.w0 = false;
        this.x0 = false;
        this.J1 = i3;
        if (k09.B(activity)) {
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
        frameLayout.setOnTouchListener(new v72((byte) 5));
        this.c.addView(frameLayout, eff.c(-1.0f, -1));
        frameLayout.setVisibility(4);
        me meVar = new me((byte) 17, activity, this);
        this.u1 = meVar;
        meVar.setOnTouchListener(new v72((byte) 6));
        this.Q = meVar;
        h24 h24Var = new h24(this, activity, activity, (byte) 0);
        this.k1 = h24Var;
        h24Var.getSettings().setJavaScriptEnabled(true);
        h24Var.getSettings().setDomStorageEnabled(true);
        h24Var.getSettings().setMediaPlaybackRequiresUserGesture(false);
        h24Var.getSettings().setMixedContentMode(0);
        CookieManager.getInstance().setAcceptThirdPartyCookies(h24Var, true);
        h24Var.setWebChromeClient(new qw(this, (byte) 1));
        h24Var.setWebViewClient(new rw(this, (byte) 1));
        if (z) {
            i4 = 22;
        } else {
            i4 = 0;
        }
        meVar.addView(h24Var, eff.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, i4 + 84));
        bld bldVar = new bld(activity, true, new i24(this));
        this.l1 = bldVar;
        bldVar.setVisibility(4);
        if (z) {
            i5 = 22;
        } else {
            i5 = 0;
        }
        meVar.addView(bldVar, eff.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, i5 + 74));
        View view = new View(activity);
        this.p1 = view;
        view.setBackgroundColor(-16777216);
        view.setVisibility(4);
        if (z) {
            i6 = 22;
        } else {
            i6 = 0;
        }
        meVar.addView(view, eff.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, i6 + 84));
        RadialProgressView radialProgressView = new RadialProgressView(activity, null);
        this.q1 = radialProgressView;
        radialProgressView.setVisibility(4);
        if (z) {
            i7 = 22;
        } else {
            i7 = 0;
        }
        meVar.addView(radialProgressView, eff.d(-2, -2.0f, 17, 0.0f, 0.0f, 0.0f, (i7 + 84) / 2));
        if (z) {
            TextView textView = new TextView(activity);
            f = 18.0f;
            textView.setTextSize(1, 16.0f);
            f8c.X(textView, d7c.d5, null);
            textView.setText(str2);
            textView.setSingleLine(true);
            textView.setTypeface(cn.o());
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setPadding(cn.M(18.0f), 0, cn.M(18.0f), 0);
            meVar.addView(textView, eff.d(-1, -2.0f, 83, 0.0f, 0.0f, 0.0f, 77.0f));
        } else {
            f = 18.0f;
        }
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        f8c.X(textView2, d7c.j5, null);
        textView2.setText(str);
        textView2.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        textView2.setPadding(cn.M(f), 0, cn.M(f), 0);
        meVar.addView(textView2, eff.d(-1, -2.0f, 83, 0.0f, 0.0f, 0.0f, 57.0f));
        View view2 = new View(activity);
        f8c.h(d7c.E5, null, view2);
        meVar.addView(view2, new FrameLayout.LayoutParams(-1, 1, 83));
        ((FrameLayout.LayoutParams) view2.getLayoutParams()).bottomMargin = cn.M(48.0f);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        f8c.h(d7c.b5, null, frameLayout2);
        meVar.addView(frameLayout2, eff.e(-1, 48, 83));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        frameLayout2.addView(linearLayout, eff.e(-2, -1, 53));
        TextView textView3 = new TextView(activity);
        textView3.setTextSize(1, 14.0f);
        int i9 = d7c.i5;
        f8c.X(textView3, i9, null);
        textView3.setGravity(17);
        textView3.setSingleLine(true);
        textView3.setEllipsize(truncateAt);
        int i10 = d7c.C5;
        k3a d0 = d7c.d0(d7c.v0(null, i10, false), 0, -1);
        b8c M = f8c.M(i10);
        textView3.setBackground(d0);
        f8c.j(textView3, d0, null, M, null);
        textView3.setPadding(cn.M(f), 0, cn.M(f), 0);
        textView3.setText(uo6.M0(2131751964, null).toUpperCase());
        textView3.setTypeface(cn.o());
        frameLayout2.addView(textView3, eff.r(-2, -1, 51));
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final l24 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b2 = r2;
                l24 l24Var = this.b;
                switch (b2) {
                    case 0:
                        l24Var.dismiss();
                        return;
                    case 1:
                        h24 h24Var2 = l24Var.k1;
                        lu8 a = xh3.c().a();
                        if (a != null) {
                            a.b();
                            Objects.requireNonNull(view3);
                            cn.h3(new he(view3, (byte) 2), 300L);
                            return;
                        } else if (l24Var.q1.getVisibility() != 0) {
                            l24Var.F0(h24Var2, l24Var.z1, l24Var.A1);
                            if (l24Var.w1) {
                                h24Var2.evaluateJavascript("hideControls();", null);
                            }
                            l24Var.b.setTranslationY(0.0f);
                            l24Var.D();
                            return;
                        } else {
                            return;
                        }
                    case 2:
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", l24Var.B1));
                        } catch (Exception e) {
                            rk4.g(e, true);
                        }
                        Activity activity2 = l24Var.r1;
                        if (activity2 instanceof LaunchActivity) {
                            ((LaunchActivity) activity2).I0(new fv3((byte) 10));
                        }
                        l24Var.dismiss();
                        return;
                    default:
                        k31.u(l24Var.r1, l24Var.B1);
                        l24Var.dismiss();
                        return;
                }
            }
        });
        LinearLayout linearLayout2 = new LinearLayout(activity);
        this.s1 = linearLayout2;
        linearLayout2.setVisibility(4);
        frameLayout2.addView(linearLayout2, eff.e(-2, -1, 17));
        ImageView imageView = new ImageView(activity);
        this.v1 = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131231283);
        imageView.setContentDescription(uo6.M0(2131754803, null));
        imageView.setEnabled(false);
        imageView.setAlpha(0.5f);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        f8c.s(imageView, i9, null, mode);
        k3a d02 = d7c.d0(d7c.v0(null, i10, false), 0, -1);
        b8c M2 = f8c.M(i10);
        imageView.setBackground(d02);
        f8c.j(imageView, d02, null, M2, null);
        linearLayout2.addView(imageView, eff.d(48, 48.0f, 51, 0.0f, 0.0f, 4.0f, 0.0f));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final l24 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b2 = r2;
                l24 l24Var = this.b;
                switch (b2) {
                    case 0:
                        l24Var.dismiss();
                        return;
                    case 1:
                        h24 h24Var2 = l24Var.k1;
                        lu8 a = xh3.c().a();
                        if (a != null) {
                            a.b();
                            Objects.requireNonNull(view3);
                            cn.h3(new he(view3, (byte) 2), 300L);
                            return;
                        } else if (l24Var.q1.getVisibility() != 0) {
                            l24Var.F0(h24Var2, l24Var.z1, l24Var.A1);
                            if (l24Var.w1) {
                                h24Var2.evaluateJavascript("hideControls();", null);
                            }
                            l24Var.b.setTranslationY(0.0f);
                            l24Var.D();
                            return;
                        } else {
                            return;
                        }
                    case 2:
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", l24Var.B1));
                        } catch (Exception e) {
                            rk4.g(e, true);
                        }
                        Activity activity2 = l24Var.r1;
                        if (activity2 instanceof LaunchActivity) {
                            ((LaunchActivity) activity2).I0(new fv3((byte) 10));
                        }
                        l24Var.dismiss();
                        return;
                    default:
                        k31.u(l24Var.r1, l24Var.B1);
                        l24Var.dismiss();
                        return;
                }
            }
        });
        View.OnClickListener onClickListener = new View.OnClickListener(this) {
            public final l24 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b2 = r2;
                l24 l24Var = this.b;
                switch (b2) {
                    case 0:
                        l24Var.dismiss();
                        return;
                    case 1:
                        h24 h24Var2 = l24Var.k1;
                        lu8 a = xh3.c().a();
                        if (a != null) {
                            a.b();
                            Objects.requireNonNull(view3);
                            cn.h3(new he(view3, (byte) 2), 300L);
                            return;
                        } else if (l24Var.q1.getVisibility() != 0) {
                            l24Var.F0(h24Var2, l24Var.z1, l24Var.A1);
                            if (l24Var.w1) {
                                h24Var2.evaluateJavascript("hideControls();", null);
                            }
                            l24Var.b.setTranslationY(0.0f);
                            l24Var.D();
                            return;
                        } else {
                            return;
                        }
                    case 2:
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", l24Var.B1));
                        } catch (Exception e) {
                            rk4.g(e, true);
                        }
                        Activity activity2 = l24Var.r1;
                        if (activity2 instanceof LaunchActivity) {
                            ((LaunchActivity) activity2).I0(new fv3((byte) 10));
                        }
                        l24Var.dismiss();
                        return;
                    default:
                        k31.u(l24Var.r1, l24Var.B1);
                        l24Var.dismiss();
                        return;
                }
            }
        };
        ImageView imageView2 = new ImageView(activity);
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(2131232118);
        imageView2.setContentDescription(uo6.M0(2131751685, null));
        f8c.s(imageView2, i9, null, mode);
        k3a d03 = d7c.d0(d7c.v0(null, i10, false), 0, -1);
        b8c M3 = f8c.M(i10);
        imageView2.setBackground(d03);
        f8c.j(imageView2, d03, null, M3, null);
        linearLayout2.addView(imageView2, eff.e(48, 48, 51));
        imageView2.setOnClickListener(onClickListener);
        TextView textView4 = new TextView(activity);
        this.t1 = textView4;
        textView4.setTextSize(1, 14.0f);
        f8c.X(textView4, i9, null);
        textView4.setGravity(17);
        textView4.setSingleLine(true);
        textView4.setEllipsize(truncateAt);
        k3a d04 = d7c.d0(d7c.v0(null, i10, false), 0, -1);
        b8c M4 = f8c.M(i10);
        textView4.setBackground(d04);
        f8c.j(textView4, d04, null, M4, null);
        textView4.setPadding(cn.M(f), 0, cn.M(f), 0);
        textView4.setText(uo6.M0(2131751690, null).toUpperCase());
        textView4.setTypeface(cn.o());
        linearLayout.addView(textView4, eff.e(-2, -1, 51));
        textView4.setOnClickListener(onClickListener);
        TextView textView5 = new TextView(activity);
        textView5.setTextSize(1, 14.0f);
        f8c.X(textView5, i9, null);
        textView5.setGravity(17);
        textView5.setSingleLine(true);
        textView5.setEllipsize(truncateAt);
        k3a d05 = d7c.d0(d7c.v0(null, i10, false), 0, -1);
        b8c M5 = f8c.M(i10);
        textView5.setBackground(d05);
        f8c.j(textView5, d05, null, M5, null);
        textView5.setPadding(cn.M(f), 0, cn.M(f), 0);
        textView5.setText(uo6.M0(2131747363, null).toUpperCase());
        textView5.setTypeface(cn.o());
        linearLayout.addView(textView5, eff.e(-2, -1, 51));
        textView5.setOnClickListener(new View.OnClickListener(this) {
            public final l24 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b2 = r2;
                l24 l24Var = this.b;
                switch (b2) {
                    case 0:
                        l24Var.dismiss();
                        return;
                    case 1:
                        h24 h24Var2 = l24Var.k1;
                        lu8 a = xh3.c().a();
                        if (a != null) {
                            a.b();
                            Objects.requireNonNull(view3);
                            cn.h3(new he(view3, (byte) 2), 300L);
                            return;
                        } else if (l24Var.q1.getVisibility() != 0) {
                            l24Var.F0(h24Var2, l24Var.z1, l24Var.A1);
                            if (l24Var.w1) {
                                h24Var2.evaluateJavascript("hideControls();", null);
                            }
                            l24Var.b.setTranslationY(0.0f);
                            l24Var.D();
                            return;
                        } else {
                            return;
                        }
                    case 2:
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", l24Var.B1));
                        } catch (Exception e) {
                            rk4.g(e, true);
                        }
                        Activity activity2 = l24Var.r1;
                        if (activity2 instanceof LaunchActivity) {
                            ((LaunchActivity) activity2).I0(new fv3((byte) 10));
                        }
                        l24Var.dismiss();
                        return;
                    default:
                        k31.u(l24Var.r1, l24Var.B1);
                        l24Var.dismiss();
                        return;
                }
            }
        });
        if (!bld.a(str4) && !bld.a(str3)) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            i8 = 0;
        } else {
            i8 = 4;
        }
        bldVar.setVisibility(i8);
        if (z2) {
            xkd xkdVar = bldVar.j0;
            xkdVar.setVisibility(4);
            b = 0;
            xkdVar.d(false, false);
            bldVar.j(true, false);
        } else {
            b = 0;
        }
        this.A0 = new j24(this, z2);
        this.y1 = new f24(b, a.b, this);
        String e = bld.e(str4);
        if (e != null || !z2) {
            radialProgressView.setVisibility(b);
            h24Var.setVisibility(b);
            linearLayout2.setVisibility(b);
            if (e != null) {
                view.setVisibility(b);
            }
            textView4.setVisibility(4);
            h24Var.setKeepScreenOn(true);
            bldVar.setVisibility(4);
            bldVar.getControlsView().setVisibility(4);
            bldVar.getTextureView().setVisibility(4);
            if (bldVar.getTextureImageView() != null) {
                bldVar.getTextureImageView().setVisibility(4);
            }
            if (e != null && "disabled".equals(cq7.w1(this.a).r4.X0.f)) {
                imageView.setVisibility(8);
            }
        }
        boolean canDetectOrientation = this.y1.canDetectOrientation();
        f24 f24Var = this.y1;
        if (canDetectOrientation) {
            f24Var.enable();
        } else {
            f24Var.disable();
            this.y1 = null;
        }
        Q1 = this;
    }

    public static void E0(e eVar, qh7 qh7Var, ws8 ws8Var, String str, String str2, String str3, String str4, int i, int i2, int i3, boolean z) {
        String str5;
        TLRPC.MessageMedia messageMedia;
        l24 l24Var = Q1;
        if (l24Var != null) {
            l24Var.A0();
        }
        if (qh7Var != null && (messageMedia = qh7Var.k.media) != null && messageMedia.webpage != null) {
            str5 = bld.e(str4);
        } else {
            str5 = null;
        }
        if (str5 != null) {
            PhotoViewer.r0().U1(null, eVar, null);
            PhotoViewer.r0().n1(qh7Var, null, null, null, null, null, null, 0, ws8Var, null, 0L, 0L, 0L, true, null, Integer.valueOf(i3));
            return;
        }
        l24 l24Var2 = new l24(eVar.getParentActivity(), str, str2, str3, str4, i, i2, i3);
        l24Var2.j0 = z;
        l24Var2.h = z;
        l24Var2.show();
    }

    @Override
    public final boolean A() {
        bld bldVar = this.l1;
        if (bldVar.getVisibility() == 0 && bldVar.a0) {
            return false;
        }
        return true;
    }

    public final void A0() {
        h24 h24Var = this.k1;
        if (h24Var != null && h24Var.getVisibility() == 0) {
            this.u1.removeView(h24Var);
            h24Var.stopLoading();
            h24Var.loadUrl("about:blank");
            h24Var.destroy();
        }
        lu8 lu8Var = this.L1;
        if (lu8Var != null) {
            this.L1 = null;
            lu8Var.b();
        }
        bld bldVar = this.l1;
        if (bldVar != null) {
            bldVar.b();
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
                bld bldVar = this.l1;
                if (bldVar.b0 && (imageView = bldVar.h0) != null) {
                    imageView.callOnClick();
                    return;
                }
                return;
            }
            if (a.x) {
                try {
                    this.r1.startService(new Intent(a.b, BringAppForegroundService.class));
                } catch (Throwable th) {
                    rk4.g(th, true);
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
            h24 h24Var = this.k1;
            if (this.C1) {
                i = 22;
            } else {
                i = 0;
            }
            meVar.addView(h24Var, 0, eff.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, i + 84));
            this.g0 = true;
            show();
            z0();
        }
    }

    public final sm9 C0(boolean z, float f) {
        lu8 lu8Var;
        qu4 qu4Var;
        RectF rectF = new RectF();
        if (!z && (lu8Var = this.L1) != null && (qu4Var = lu8Var.e) != null) {
            qu4Var.g(rectF);
        } else {
            qu4.k(rectF, 1000, Math.round(1000.0f / f));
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
        f24 f24Var = this.y1;
        if (f24Var != null) {
            f24Var.disable();
            this.y1 = null;
        }
    }

    public final boolean D0() {
        lu8 lu8Var = this.L1;
        if (lu8Var != null && lu8Var.g()) {
            return true;
        }
        return false;
    }

    public final void F0(View view, int i, int i2) {
        lu8 a = xh3.c().a();
        if (a != null) {
            a.b();
        }
        this.M1 = view;
        this.N1 = i;
        this.O1 = i2;
        lu8 h = xh3.c().h(this.P1);
        this.L1 = h;
        h.i(this.r1, null, true);
    }

    public final void G0() {
        bld bldVar = this.l1;
        View aspectRatioView = bldVar.getAspectRatioView();
        int[] iArr = this.x1;
        aspectRatioView.getLocationInWindow(iArr);
        iArr[0] = iArr[0] - M();
        if (!bldVar.f() && !this.H1) {
            TextureView textureView = bldVar.getTextureView();
            textureView.setTranslationX(iArr[0]);
            textureView.setTranslationY(iArr[1]);
            ImageView textureImageView = bldVar.getTextureImageView();
            if (textureImageView != null) {
                textureImageView.setTranslationX(iArr[0]);
                textureImageView.setTranslationY(iArr[1]);
            }
        }
        View controlsView = bldVar.getControlsView();
        if (controlsView.getParent() == this.c) {
            controlsView.setTranslationY(iArr[1]);
        } else {
            controlsView.setTranslationY(0.0f);
        }
    }

    @Override
    public final void W(Configuration configuration) {
        bld bldVar = this.l1;
        if (bldVar.getVisibility() == 0 && bldVar.x && !bldVar.f()) {
            int i = configuration.orientation;
            boolean z = bldVar.a0;
            if (i == 2) {
                if (!z && !z) {
                    bldVar.a0 = true;
                    bldVar.m();
                    bldVar.l(false);
                }
            } else if (z && z) {
                bldVar.a0 = false;
                bldVar.m();
                bldVar.l(false);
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
                bld bldVar = this.l1;
                TextureView textureView = bldVar.d;
                ImageView imageView = bldVar.e;
                if (imageView != null) {
                    try {
                        int width = textureView.getWidth();
                        int height = textureView.getHeight();
                        Bitmap.Config config = Bitmap.Config.ARGB_8888;
                        Bitmap a = of1.a(width, height);
                        bldVar.h = a;
                        bldVar.n.getBitmap(a);
                    } catch (Throwable th) {
                        Bitmap bitmap = bldVar.h;
                        if (bitmap != null) {
                            bitmap.recycle();
                            bldVar.h = null;
                        }
                        rk4.g(th, true);
                    }
                    if (bldVar.h != null) {
                        imageView.setVisibility(0);
                        imageView.setImageBitmap(bldVar.h);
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
        bld bldVar = this.l1;
        if (view == bldVar.getControlsView()) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.width = bldVar.getMeasuredWidth();
            int measuredHeight = bldVar.getAspectRatioView().getMeasuredHeight();
            if (bldVar.a0) {
                M = 0;
            } else {
                M = cn.M(10.0f);
            }
            layoutParams.height = measuredHeight + M;
        }
        return false;
    }

    public final void z0() {
        lu8 lu8Var = this.L1;
        if (lu8Var != null) {
            this.L1 = null;
            lu8Var.a(new zo0((byte) 10));
            lu8Var.h();
        }
    }
}
