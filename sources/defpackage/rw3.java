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
public final class rw3 extends yx0 {
    public static rw3 N1;
    public final String A1;
    public int B1;
    public boolean C1;
    public boolean D1;
    public boolean E1;
    public int F1;
    public final int G1;
    public final mw3 H1;
    public yi8 I1;
    public View J1;
    public int K1;
    public int L1;
    public final xl6 M1;
    public final nw3 h1;
    public final w3d i1;
    public View j1;
    public final FrameLayout k1;
    public WebChromeClient.CustomViewCallback l1;
    public final View m1;
    public final RadialProgressView n1;
    public final Activity o1;
    public final LinearLayout p1;
    public final TextView q1;
    public final yc r1;
    public final ImageView s1;
    public boolean t1;
    public final int[] u1;
    public lw3 v1;
    public final int w1;
    public final int x1;
    public final String y1;
    public final boolean z1;

    public rw3(Activity activity, String str, String str2, String str3, String str4, int i, int i2, int i3) {
        super(activity, false);
        float f;
        byte b;
        this.u1 = new int[2];
        this.B1 = -2;
        this.H1 = new mw3(this);
        this.M1 = new xl6(this, (byte) 28);
        this.U = true;
        this.t0 = false;
        this.u0 = false;
        this.G1 = i3;
        if (vo8.A(activity)) {
            this.o1 = activity;
        }
        this.A1 = str4;
        boolean z = str2 != null && str2.length() > 0;
        this.z1 = z;
        this.y1 = str3;
        this.w1 = i;
        this.x1 = i2;
        if (i == 0 || i2 == 0) {
            Point point = gl.q;
            this.w1 = point.x;
            this.x1 = point.y / 2;
        }
        FrameLayout frameLayout = new FrameLayout(activity);
        this.k1 = frameLayout;
        frameLayout.setKeepScreenOn(true);
        frameLayout.setBackgroundColor(-16777216);
        frameLayout.setFitsSystemWindows(true);
        frameLayout.setOnTouchListener(new q02((byte) 7));
        this.c.addView(frameLayout, rxe.c(-1.0f, -1));
        frameLayout.setVisibility(4);
        yc ycVar = new yc((byte) 17, activity, this);
        this.r1 = ycVar;
        ycVar.setOnTouchListener(new q02((byte) 8));
        this.N = ycVar;
        nw3 nw3Var = new nw3(this, activity, activity, (byte) 0);
        this.h1 = nw3Var;
        nw3Var.getSettings().setJavaScriptEnabled(true);
        nw3Var.getSettings().setDomStorageEnabled(true);
        nw3Var.getSettings().setMediaPlaybackRequiresUserGesture(false);
        nw3Var.getSettings().setMixedContentMode(0);
        CookieManager.getInstance().setAcceptThirdPartyCookies(nw3Var, true);
        nw3Var.setWebChromeClient(new qu(this, (byte) 1));
        nw3Var.setWebViewClient(new ru(this, (byte) 1));
        ycVar.addView(nw3Var, rxe.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, (z ? 22 : 0) + 84));
        w3d w3dVar = new w3d(activity, true, new ow3(this));
        this.i1 = w3dVar;
        w3dVar.setVisibility(4);
        ycVar.addView(w3dVar, rxe.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, (z ? 22 : 0) + 74));
        View view = new View(activity);
        this.m1 = view;
        view.setBackgroundColor(-16777216);
        view.setVisibility(4);
        ycVar.addView(view, rxe.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, (z ? 22 : 0) + 84));
        RadialProgressView radialProgressView = new RadialProgressView(activity, null);
        this.n1 = radialProgressView;
        radialProgressView.setVisibility(4);
        ycVar.addView(radialProgressView, rxe.d(-2, -2.0f, 17, 0.0f, 0.0f, 0.0f, ((z ? 22 : 0) + 84) / 2));
        if (z) {
            TextView textView = new TextView(activity);
            f = 18.0f;
            textView.setTextSize(1, 16.0f);
            xtb.X(textView, zsb.j5, null);
            textView.setText(str2);
            textView.setSingleLine(true);
            textView.setTypeface(gl.o());
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setPadding(gl.M(18.0f), 0, gl.M(18.0f), 0);
            ycVar.addView(textView, rxe.d(-1, -2.0f, 83, 0.0f, 0.0f, 0.0f, 77.0f));
        } else {
            f = 18.0f;
        }
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        xtb.X(textView2, zsb.p5, null);
        textView2.setText(str);
        textView2.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        textView2.setPadding(gl.M(f), 0, gl.M(f), 0);
        ycVar.addView(textView2, rxe.d(-1, -2.0f, 83, 0.0f, 0.0f, 0.0f, 57.0f));
        View view2 = new View(activity);
        xtb.h(zsb.K5, null, view2);
        ycVar.addView(view2, new FrameLayout.LayoutParams(-1, 1, 83));
        ((FrameLayout.LayoutParams) view2.getLayoutParams()).bottomMargin = gl.M(48.0f);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        xtb.h(zsb.h5, null, frameLayout2);
        ycVar.addView(frameLayout2, rxe.e(-1, 48, 83));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        frameLayout2.addView(linearLayout, rxe.e(-2, -1, 53));
        TextView textView3 = new TextView(activity);
        textView3.setTextSize(1, 14.0f);
        int i4 = zsb.o5;
        xtb.X(textView3, i4, null);
        textView3.setGravity(17);
        textView3.setSingleLine(true);
        textView3.setEllipsize(truncateAt);
        int i5 = zsb.I5;
        rf0 f0 = zsb.f0(zsb.w0(null, i5, false), 0, -1);
        ttb M = xtb.M(i5);
        textView3.setBackground(f0);
        xtb.j(textView3, f0, null, M, null);
        textView3.setPadding(gl.M(f), 0, gl.M(f), 0);
        textView3.setText(ue6.M0(2131751998, null).toUpperCase());
        textView3.setTypeface(gl.o());
        frameLayout2.addView(textView3, rxe.r(-2, -1, 51));
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final rw3 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b2 = r2;
                rw3 rw3Var = this.b;
                switch (b2) {
                    case 0:
                        rw3Var.dismiss();
                        return;
                    case 1:
                        nw3 nw3Var2 = rw3Var.h1;
                        yi8 a = ld3.b().a();
                        if (a != null) {
                            a.b();
                            Objects.requireNonNull(view3);
                            gl.e3(new uc(view3, (byte) 2), 300L);
                            return;
                        } else if (rw3Var.n1.getVisibility() != 0) {
                            rw3Var.E0(nw3Var2, rw3Var.w1, rw3Var.x1);
                            if (rw3Var.t1) {
                                nw3Var2.evaluateJavascript("hideControls();", null);
                            }
                            rw3Var.b.setTranslationY(0.0f);
                            rw3Var.F();
                            return;
                        } else {
                            return;
                        }
                    case 2:
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", rw3Var.y1));
                        } catch (Exception e) {
                            zd4.g(e, true);
                        }
                        Activity activity2 = rw3Var.o1;
                        if (activity2 instanceof LaunchActivity) {
                            ((LaunchActivity) activity2).H0(new dt3((byte) 5));
                        }
                        rw3Var.dismiss();
                        return;
                    default:
                        y01.u(rw3Var.o1, rw3Var.y1);
                        rw3Var.dismiss();
                        return;
                }
            }
        });
        LinearLayout linearLayout2 = new LinearLayout(activity);
        this.p1 = linearLayout2;
        linearLayout2.setVisibility(4);
        frameLayout2.addView(linearLayout2, rxe.e(-2, -1, 17));
        ImageView imageView = new ImageView(activity);
        this.s1 = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131231280);
        imageView.setContentDescription(ue6.M0(2131754803, null));
        imageView.setEnabled(false);
        imageView.setAlpha(0.5f);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        xtb.s(imageView, i4, null, mode);
        rf0 f02 = zsb.f0(zsb.w0(null, i5, false), 0, -1);
        ttb M2 = xtb.M(i5);
        imageView.setBackground(f02);
        xtb.j(imageView, f02, null, M2, null);
        linearLayout2.addView(imageView, rxe.d(48, 48.0f, 51, 0.0f, 0.0f, 4.0f, 0.0f));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final rw3 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b2 = r2;
                rw3 rw3Var = this.b;
                switch (b2) {
                    case 0:
                        rw3Var.dismiss();
                        return;
                    case 1:
                        nw3 nw3Var2 = rw3Var.h1;
                        yi8 a = ld3.b().a();
                        if (a != null) {
                            a.b();
                            Objects.requireNonNull(view3);
                            gl.e3(new uc(view3, (byte) 2), 300L);
                            return;
                        } else if (rw3Var.n1.getVisibility() != 0) {
                            rw3Var.E0(nw3Var2, rw3Var.w1, rw3Var.x1);
                            if (rw3Var.t1) {
                                nw3Var2.evaluateJavascript("hideControls();", null);
                            }
                            rw3Var.b.setTranslationY(0.0f);
                            rw3Var.F();
                            return;
                        } else {
                            return;
                        }
                    case 2:
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", rw3Var.y1));
                        } catch (Exception e) {
                            zd4.g(e, true);
                        }
                        Activity activity2 = rw3Var.o1;
                        if (activity2 instanceof LaunchActivity) {
                            ((LaunchActivity) activity2).H0(new dt3((byte) 5));
                        }
                        rw3Var.dismiss();
                        return;
                    default:
                        y01.u(rw3Var.o1, rw3Var.y1);
                        rw3Var.dismiss();
                        return;
                }
            }
        });
        View.OnClickListener onClickListener = new View.OnClickListener(this) {
            public final rw3 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b2 = r2;
                rw3 rw3Var = this.b;
                switch (b2) {
                    case 0:
                        rw3Var.dismiss();
                        return;
                    case 1:
                        nw3 nw3Var2 = rw3Var.h1;
                        yi8 a = ld3.b().a();
                        if (a != null) {
                            a.b();
                            Objects.requireNonNull(view3);
                            gl.e3(new uc(view3, (byte) 2), 300L);
                            return;
                        } else if (rw3Var.n1.getVisibility() != 0) {
                            rw3Var.E0(nw3Var2, rw3Var.w1, rw3Var.x1);
                            if (rw3Var.t1) {
                                nw3Var2.evaluateJavascript("hideControls();", null);
                            }
                            rw3Var.b.setTranslationY(0.0f);
                            rw3Var.F();
                            return;
                        } else {
                            return;
                        }
                    case 2:
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", rw3Var.y1));
                        } catch (Exception e) {
                            zd4.g(e, true);
                        }
                        Activity activity2 = rw3Var.o1;
                        if (activity2 instanceof LaunchActivity) {
                            ((LaunchActivity) activity2).H0(new dt3((byte) 5));
                        }
                        rw3Var.dismiss();
                        return;
                    default:
                        y01.u(rw3Var.o1, rw3Var.y1);
                        rw3Var.dismiss();
                        return;
                }
            }
        };
        ImageView imageView2 = new ImageView(activity);
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(2131232111);
        imageView2.setContentDescription(ue6.M0(2131751719, null));
        xtb.s(imageView2, i4, null, mode);
        rf0 f03 = zsb.f0(zsb.w0(null, i5, false), 0, -1);
        ttb M3 = xtb.M(i5);
        imageView2.setBackground(f03);
        xtb.j(imageView2, f03, null, M3, null);
        linearLayout2.addView(imageView2, rxe.e(48, 48, 51));
        imageView2.setOnClickListener(onClickListener);
        TextView textView4 = new TextView(activity);
        this.q1 = textView4;
        textView4.setTextSize(1, 14.0f);
        xtb.X(textView4, i4, null);
        textView4.setGravity(17);
        textView4.setSingleLine(true);
        textView4.setEllipsize(truncateAt);
        rf0 f04 = zsb.f0(zsb.w0(null, i5, false), 0, -1);
        ttb M4 = xtb.M(i5);
        textView4.setBackground(f04);
        xtb.j(textView4, f04, null, M4, null);
        textView4.setPadding(gl.M(f), 0, gl.M(f), 0);
        textView4.setText(ue6.M0(2131751724, null).toUpperCase());
        textView4.setTypeface(gl.o());
        linearLayout.addView(textView4, rxe.e(-2, -1, 51));
        textView4.setOnClickListener(onClickListener);
        TextView textView5 = new TextView(activity);
        textView5.setTextSize(1, 14.0f);
        xtb.X(textView5, i4, null);
        textView5.setGravity(17);
        textView5.setSingleLine(true);
        textView5.setEllipsize(truncateAt);
        rf0 f05 = zsb.f0(zsb.w0(null, i5, false), 0, -1);
        ttb M5 = xtb.M(i5);
        textView5.setBackground(f05);
        xtb.j(textView5, f05, null, M5, null);
        textView5.setPadding(gl.M(f), 0, gl.M(f), 0);
        textView5.setText(ue6.M0(2131747517, null).toUpperCase());
        textView5.setTypeface(gl.o());
        linearLayout.addView(textView5, rxe.e(-2, -1, 51));
        textView5.setOnClickListener(new View.OnClickListener(this) {
            public final rw3 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b2 = r2;
                rw3 rw3Var = this.b;
                switch (b2) {
                    case 0:
                        rw3Var.dismiss();
                        return;
                    case 1:
                        nw3 nw3Var2 = rw3Var.h1;
                        yi8 a = ld3.b().a();
                        if (a != null) {
                            a.b();
                            Objects.requireNonNull(view3);
                            gl.e3(new uc(view3, (byte) 2), 300L);
                            return;
                        } else if (rw3Var.n1.getVisibility() != 0) {
                            rw3Var.E0(nw3Var2, rw3Var.w1, rw3Var.x1);
                            if (rw3Var.t1) {
                                nw3Var2.evaluateJavascript("hideControls();", null);
                            }
                            rw3Var.b.setTranslationY(0.0f);
                            rw3Var.F();
                            return;
                        } else {
                            return;
                        }
                    case 2:
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", rw3Var.y1));
                        } catch (Exception e) {
                            zd4.g(e, true);
                        }
                        Activity activity2 = rw3Var.o1;
                        if (activity2 instanceof LaunchActivity) {
                            ((LaunchActivity) activity2).H0(new dt3((byte) 5));
                        }
                        rw3Var.dismiss();
                        return;
                    default:
                        y01.u(rw3Var.o1, rw3Var.y1);
                        rw3Var.dismiss();
                        return;
                }
            }
        });
        boolean z2 = w3d.a(str4) || w3d.a(str3);
        w3dVar.setVisibility(z2 ? 0 : 4);
        if (z2) {
            s3d s3dVar = w3dVar.g0;
            s3dVar.setVisibility(4);
            b = 0;
            s3dVar.d(false, false);
            w3dVar.j(true, false);
        } else {
            b = 0;
        }
        this.x0 = new pw3(this, z2);
        this.v1 = new lw3(b, a.b, this);
        String e = w3d.e(str4);
        if (e != null || !z2) {
            radialProgressView.setVisibility(b);
            nw3Var.setVisibility(b);
            linearLayout2.setVisibility(b);
            if (e != null) {
                view.setVisibility(b);
            }
            textView4.setVisibility(4);
            nw3Var.setKeepScreenOn(true);
            w3dVar.setVisibility(4);
            w3dVar.getControlsView().setVisibility(4);
            w3dVar.getTextureView().setVisibility(4);
            if (w3dVar.getTextureImageView() != null) {
                w3dVar.getTextureImageView().setVisibility(4);
            }
            if (e != null && "disabled".equals(fg7.s1(this.a).l4.R0.f)) {
                imageView.setVisibility(8);
            }
        }
        boolean canDetectOrientation = this.v1.canDetectOrientation();
        lw3 lw3Var = this.v1;
        if (canDetectOrientation) {
            lw3Var.enable();
        } else {
            lw3Var.disable();
            this.v1 = null;
        }
        N1 = this;
    }

    public static void D0(e eVar, z77 z77Var, hh8 hh8Var, String str, String str2, String str3, String str4, int i, int i2, int i3, boolean z) {
        String str5;
        TLRPC.MessageMedia messageMedia;
        rw3 rw3Var = N1;
        if (rw3Var != null) {
            rw3Var.z0();
        }
        if (z77Var != null && (messageMedia = z77Var.k.media) != null && messageMedia.webpage != null) {
            str5 = w3d.e(str4);
        } else {
            str5 = null;
        }
        if (str5 != null) {
            PhotoViewer.r0().T1(null, eVar, null);
            PhotoViewer.r0().m1(z77Var, null, null, null, null, null, null, 0, hh8Var, null, 0L, 0L, 0L, true, null, Integer.valueOf(i3));
            return;
        }
        rw3 rw3Var2 = new rw3(eVar.getParentActivity(), str, str2, str3, str4, i, i2, i3);
        rw3Var2.g0 = z;
        rw3Var2.h = z;
        rw3Var2.show();
    }

    @Override
    public final boolean A() {
        w3d w3dVar = this.i1;
        if (w3dVar.getVisibility() == 0 && w3dVar.U) {
            return false;
        }
        return true;
    }

    public final void A0() {
        int i;
        ImageView imageView;
        if (this.h1 != null && C0()) {
            if (this.J1 != this.h1) {
                w3d w3dVar = this.i1;
                if (w3dVar.V && (imageView = w3dVar.e0) != null) {
                    imageView.callOnClick();
                    return;
                }
                return;
            }
            if (a.x) {
                try {
                    this.o1.startService(new Intent(a.b, BringAppForegroundService.class));
                } catch (Throwable th) {
                    zd4.g(th, true);
                }
            }
            if (this.t1) {
                this.h1.evaluateJavascript("showControls();", null);
            }
            ViewGroup viewGroup = (ViewGroup) this.h1.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(this.h1);
            }
            yc ycVar = this.r1;
            nw3 nw3Var = this.h1;
            if (this.z1) {
                i = 22;
            } else {
                i = 0;
            }
            ycVar.addView(nw3Var, 0, rxe.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, i + 84));
            this.d0 = true;
            show();
            y0();
        }
    }

    public final na9 B0(boolean z, float f) {
        yi8 yi8Var;
        wn4 wn4Var;
        RectF rectF = new RectF();
        if (!z && (yi8Var = this.I1) != null && (wn4Var = yi8Var.e) != null) {
            wn4Var.g(rectF);
        } else {
            wn4.k(rectF, 1000, Math.round(1000.0f / f));
        }
        ?? obj = new Object();
        obj.a = rectF.left;
        obj.b = rectF.top;
        obj.c = rectF.width();
        obj.d = rectF.height();
        return obj;
    }

    @Override
    public final boolean C() {
        if (this.k1.getVisibility() != 0) {
            return true;
        }
        return false;
    }

    public final boolean C0() {
        yi8 yi8Var = this.I1;
        if (yi8Var != null && yi8Var.g()) {
            return true;
        }
        return false;
    }

    public final void E0(View view, int i, int i2) {
        yi8 a = ld3.b().a();
        if (a != null) {
            a.b();
        }
        this.J1 = view;
        this.K1 = i;
        this.L1 = i2;
        yi8 h = ld3.b().h(this.M1);
        this.I1 = h;
        h.i(this.o1, null, true);
    }

    @Override
    public final void F() {
        super.F();
        lw3 lw3Var = this.v1;
        if (lw3Var != null) {
            lw3Var.disable();
            this.v1 = null;
        }
    }

    public final void F0() {
        w3d w3dVar = this.i1;
        View aspectRatioView = w3dVar.getAspectRatioView();
        int[] iArr = this.u1;
        aspectRatioView.getLocationInWindow(iArr);
        iArr[0] = iArr[0] - M();
        if (!w3dVar.f() && !this.E1) {
            TextureView textureView = w3dVar.getTextureView();
            textureView.setTranslationX(iArr[0]);
            textureView.setTranslationY(iArr[1]);
            ImageView textureImageView = w3dVar.getTextureImageView();
            if (textureImageView != null) {
                textureImageView.setTranslationX(iArr[0]);
                textureImageView.setTranslationY(iArr[1]);
            }
        }
        View controlsView = w3dVar.getControlsView();
        if (controlsView.getParent() == this.c) {
            controlsView.setTranslationY(iArr[1]);
        } else {
            controlsView.setTranslationY(0.0f);
        }
    }

    @Override
    public final void W(Configuration configuration) {
        w3d w3dVar = this.i1;
        if (w3dVar.getVisibility() == 0 && w3dVar.x && !w3dVar.f()) {
            int i = configuration.orientation;
            boolean z = w3dVar.U;
            if (i == 2) {
                if (!z && !z) {
                    w3dVar.U = true;
                    w3dVar.m();
                    w3dVar.l(false);
                }
            } else if (z && z) {
                w3dVar.U = false;
                w3dVar.m();
                w3dVar.l(false);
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
                w3d w3dVar = this.i1;
                TextureView textureView = w3dVar.d;
                ImageView imageView = w3dVar.e;
                if (imageView != null) {
                    try {
                        int width = textureView.getWidth();
                        int height = textureView.getHeight();
                        Bitmap.Config config = Bitmap.Config.ARGB_8888;
                        Bitmap a = zc1.a(width, height);
                        w3dVar.h = a;
                        w3dVar.n.getBitmap(a);
                    } catch (Throwable th) {
                        Bitmap bitmap = w3dVar.h;
                        if (bitmap != null) {
                            bitmap.recycle();
                            w3dVar.h = null;
                        }
                        zd4.g(th, true);
                    }
                    if (w3dVar.h != null) {
                        imageView.setVisibility(0);
                        imageView.setImageBitmap(w3dVar.h);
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
        w3d w3dVar = this.i1;
        if (view == w3dVar.getControlsView()) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.width = w3dVar.getMeasuredWidth();
            int measuredHeight = w3dVar.getAspectRatioView().getMeasuredHeight();
            if (w3dVar.U) {
                M = 0;
            } else {
                M = gl.M(10.0f);
            }
            layoutParams.height = measuredHeight + M;
        }
        return false;
    }

    public final void y0() {
        yi8 yi8Var = this.I1;
        if (yi8Var != null) {
            this.I1 = null;
            yi8Var.a(new mm0((byte) 10));
            yi8Var.h();
        }
    }

    public final void z0() {
        nw3 nw3Var = this.h1;
        if (nw3Var != null && nw3Var.getVisibility() == 0) {
            this.r1.removeView(nw3Var);
            nw3Var.stopLoading();
            nw3Var.loadUrl("about:blank");
            nw3Var.destroy();
        }
        yi8 yi8Var = this.I1;
        if (yi8Var != null) {
            this.I1 = null;
            yi8Var.b();
        }
        w3d w3dVar = this.i1;
        if (w3dVar != null) {
            w3dVar.b();
        }
        N1 = null;
        F();
    }
}
