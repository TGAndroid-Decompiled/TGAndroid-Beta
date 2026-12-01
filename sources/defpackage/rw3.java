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
    public cj8 I1;
    public View J1;
    public int K1;
    public int L1;
    public final xl6 M1;
    public final nw3 h1;
    public final a4d i1;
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
        if (zo8.A(activity)) {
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
        this.c.addView(frameLayout, vxe.c(-1.0f, -1));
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
        ycVar.addView(nw3Var, vxe.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, (z ? 22 : 0) + 84));
        a4d a4dVar = new a4d(activity, true, new ow3(this));
        this.i1 = a4dVar;
        a4dVar.setVisibility(4);
        ycVar.addView(a4dVar, vxe.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, (z ? 22 : 0) + 74));
        View view = new View(activity);
        this.m1 = view;
        view.setBackgroundColor(-16777216);
        view.setVisibility(4);
        ycVar.addView(view, vxe.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, (z ? 22 : 0) + 84));
        RadialProgressView radialProgressView = new RadialProgressView(activity, null);
        this.n1 = radialProgressView;
        radialProgressView.setVisibility(4);
        ycVar.addView(radialProgressView, vxe.d(-2, -2.0f, 17, 0.0f, 0.0f, 0.0f, ((z ? 22 : 0) + 84) / 2));
        if (z) {
            TextView textView = new TextView(activity);
            f = 18.0f;
            textView.setTextSize(1, 16.0f);
            cub.X(textView, etb.j5, null);
            textView.setText(str2);
            textView.setSingleLine(true);
            textView.setTypeface(gl.o());
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setPadding(gl.M(18.0f), 0, gl.M(18.0f), 0);
            ycVar.addView(textView, vxe.d(-1, -2.0f, 83, 0.0f, 0.0f, 0.0f, 77.0f));
        } else {
            f = 18.0f;
        }
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        cub.X(textView2, etb.p5, null);
        textView2.setText(str);
        textView2.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        textView2.setPadding(gl.M(f), 0, gl.M(f), 0);
        ycVar.addView(textView2, vxe.d(-1, -2.0f, 83, 0.0f, 0.0f, 0.0f, 57.0f));
        View view2 = new View(activity);
        cub.h(etb.K5, null, view2);
        ycVar.addView(view2, new FrameLayout.LayoutParams(-1, 1, 83));
        ((FrameLayout.LayoutParams) view2.getLayoutParams()).bottomMargin = gl.M(48.0f);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        cub.h(etb.h5, null, frameLayout2);
        ycVar.addView(frameLayout2, vxe.e(-1, 48, 83));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        frameLayout2.addView(linearLayout, vxe.e(-2, -1, 53));
        TextView textView3 = new TextView(activity);
        textView3.setTextSize(1, 14.0f);
        int i4 = etb.o5;
        cub.X(textView3, i4, null);
        textView3.setGravity(17);
        textView3.setSingleLine(true);
        textView3.setEllipsize(truncateAt);
        int i5 = etb.I5;
        rf0 f0 = etb.f0(etb.w0(null, i5, false), 0, -1);
        ytb M = cub.M(i5);
        textView3.setBackground(f0);
        cub.j(textView3, f0, null, M, null);
        textView3.setPadding(gl.M(f), 0, gl.M(f), 0);
        textView3.setText(ue6.M0(2131751998, null).toUpperCase());
        textView3.setTypeface(gl.o());
        frameLayout2.addView(textView3, vxe.r(-2, -1, 51));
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
                        cj8 a = ld3.b().a();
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
        frameLayout2.addView(linearLayout2, vxe.e(-2, -1, 17));
        ImageView imageView = new ImageView(activity);
        this.s1 = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131231280);
        imageView.setContentDescription(ue6.M0(2131754803, null));
        imageView.setEnabled(false);
        imageView.setAlpha(0.5f);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        cub.s(imageView, i4, null, mode);
        rf0 f02 = etb.f0(etb.w0(null, i5, false), 0, -1);
        ytb M2 = cub.M(i5);
        imageView.setBackground(f02);
        cub.j(imageView, f02, null, M2, null);
        linearLayout2.addView(imageView, vxe.d(48, 48.0f, 51, 0.0f, 0.0f, 4.0f, 0.0f));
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
                        cj8 a = ld3.b().a();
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
                        cj8 a = ld3.b().a();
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
        cub.s(imageView2, i4, null, mode);
        rf0 f03 = etb.f0(etb.w0(null, i5, false), 0, -1);
        ytb M3 = cub.M(i5);
        imageView2.setBackground(f03);
        cub.j(imageView2, f03, null, M3, null);
        linearLayout2.addView(imageView2, vxe.e(48, 48, 51));
        imageView2.setOnClickListener(onClickListener);
        TextView textView4 = new TextView(activity);
        this.q1 = textView4;
        textView4.setTextSize(1, 14.0f);
        cub.X(textView4, i4, null);
        textView4.setGravity(17);
        textView4.setSingleLine(true);
        textView4.setEllipsize(truncateAt);
        rf0 f04 = etb.f0(etb.w0(null, i5, false), 0, -1);
        ytb M4 = cub.M(i5);
        textView4.setBackground(f04);
        cub.j(textView4, f04, null, M4, null);
        textView4.setPadding(gl.M(f), 0, gl.M(f), 0);
        textView4.setText(ue6.M0(2131751724, null).toUpperCase());
        textView4.setTypeface(gl.o());
        linearLayout.addView(textView4, vxe.e(-2, -1, 51));
        textView4.setOnClickListener(onClickListener);
        TextView textView5 = new TextView(activity);
        textView5.setTextSize(1, 14.0f);
        cub.X(textView5, i4, null);
        textView5.setGravity(17);
        textView5.setSingleLine(true);
        textView5.setEllipsize(truncateAt);
        rf0 f05 = etb.f0(etb.w0(null, i5, false), 0, -1);
        ytb M5 = cub.M(i5);
        textView5.setBackground(f05);
        cub.j(textView5, f05, null, M5, null);
        textView5.setPadding(gl.M(f), 0, gl.M(f), 0);
        textView5.setText(ue6.M0(2131747515, null).toUpperCase());
        textView5.setTypeface(gl.o());
        linearLayout.addView(textView5, vxe.e(-2, -1, 51));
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
                        cj8 a = ld3.b().a();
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
        boolean z2 = a4d.a(str4) || a4d.a(str3);
        a4dVar.setVisibility(z2 ? 0 : 4);
        if (z2) {
            w3d w3dVar = a4dVar.g0;
            w3dVar.setVisibility(4);
            b = 0;
            w3dVar.d(false, false);
            a4dVar.j(true, false);
        } else {
            b = 0;
        }
        this.x0 = new pw3(this, z2);
        this.v1 = new lw3(b, a.b, this);
        String e = a4d.e(str4);
        if (e != null || !z2) {
            radialProgressView.setVisibility(b);
            nw3Var.setVisibility(b);
            linearLayout2.setVisibility(b);
            if (e != null) {
                view.setVisibility(b);
            }
            textView4.setVisibility(4);
            nw3Var.setKeepScreenOn(true);
            a4dVar.setVisibility(4);
            a4dVar.getControlsView().setVisibility(4);
            a4dVar.getTextureView().setVisibility(4);
            if (a4dVar.getTextureImageView() != null) {
                a4dVar.getTextureImageView().setVisibility(4);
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

    public static void D0(e eVar, z77 z77Var, lh8 lh8Var, String str, String str2, String str3, String str4, int i, int i2, int i3, boolean z) {
        String str5;
        TLRPC.MessageMedia messageMedia;
        rw3 rw3Var = N1;
        if (rw3Var != null) {
            rw3Var.z0();
        }
        if (z77Var != null && (messageMedia = z77Var.k.media) != null && messageMedia.webpage != null) {
            str5 = a4d.e(str4);
        } else {
            str5 = null;
        }
        if (str5 != null) {
            PhotoViewer.r0().T1(null, eVar, null);
            PhotoViewer.r0().m1(z77Var, null, null, null, null, null, null, 0, lh8Var, null, 0L, 0L, 0L, true, null, Integer.valueOf(i3));
            return;
        }
        rw3 rw3Var2 = new rw3(eVar.getParentActivity(), str, str2, str3, str4, i, i2, i3);
        rw3Var2.g0 = z;
        rw3Var2.h = z;
        rw3Var2.show();
    }

    @Override
    public final boolean A() {
        a4d a4dVar = this.i1;
        if (a4dVar.getVisibility() == 0 && a4dVar.U) {
            return false;
        }
        return true;
    }

    public final void A0() {
        int i;
        ImageView imageView;
        if (this.h1 != null && C0()) {
            if (this.J1 != this.h1) {
                a4d a4dVar = this.i1;
                if (a4dVar.V && (imageView = a4dVar.e0) != null) {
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
            ycVar.addView(nw3Var, 0, vxe.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, i + 84));
            this.d0 = true;
            show();
            y0();
        }
    }

    public final ra9 B0(boolean z, float f) {
        cj8 cj8Var;
        wn4 wn4Var;
        RectF rectF = new RectF();
        if (!z && (cj8Var = this.I1) != null && (wn4Var = cj8Var.e) != null) {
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
        cj8 cj8Var = this.I1;
        if (cj8Var != null && cj8Var.g()) {
            return true;
        }
        return false;
    }

    public final void E0(View view, int i, int i2) {
        cj8 a = ld3.b().a();
        if (a != null) {
            a.b();
        }
        this.J1 = view;
        this.K1 = i;
        this.L1 = i2;
        cj8 h = ld3.b().h(this.M1);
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
        a4d a4dVar = this.i1;
        View aspectRatioView = a4dVar.getAspectRatioView();
        int[] iArr = this.u1;
        aspectRatioView.getLocationInWindow(iArr);
        iArr[0] = iArr[0] - M();
        if (!a4dVar.f() && !this.E1) {
            TextureView textureView = a4dVar.getTextureView();
            textureView.setTranslationX(iArr[0]);
            textureView.setTranslationY(iArr[1]);
            ImageView textureImageView = a4dVar.getTextureImageView();
            if (textureImageView != null) {
                textureImageView.setTranslationX(iArr[0]);
                textureImageView.setTranslationY(iArr[1]);
            }
        }
        View controlsView = a4dVar.getControlsView();
        if (controlsView.getParent() == this.c) {
            controlsView.setTranslationY(iArr[1]);
        } else {
            controlsView.setTranslationY(0.0f);
        }
    }

    @Override
    public final void W(Configuration configuration) {
        a4d a4dVar = this.i1;
        if (a4dVar.getVisibility() == 0 && a4dVar.x && !a4dVar.f()) {
            int i = configuration.orientation;
            boolean z = a4dVar.U;
            if (i == 2) {
                if (!z && !z) {
                    a4dVar.U = true;
                    a4dVar.m();
                    a4dVar.l(false);
                }
            } else if (z && z) {
                a4dVar.U = false;
                a4dVar.m();
                a4dVar.l(false);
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
                a4d a4dVar = this.i1;
                TextureView textureView = a4dVar.d;
                ImageView imageView = a4dVar.e;
                if (imageView != null) {
                    try {
                        int width = textureView.getWidth();
                        int height = textureView.getHeight();
                        Bitmap.Config config = Bitmap.Config.ARGB_8888;
                        Bitmap a = zc1.a(width, height);
                        a4dVar.h = a;
                        a4dVar.n.getBitmap(a);
                    } catch (Throwable th) {
                        Bitmap bitmap = a4dVar.h;
                        if (bitmap != null) {
                            bitmap.recycle();
                            a4dVar.h = null;
                        }
                        zd4.g(th, true);
                    }
                    if (a4dVar.h != null) {
                        imageView.setVisibility(0);
                        imageView.setImageBitmap(a4dVar.h);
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
        a4d a4dVar = this.i1;
        if (view == a4dVar.getControlsView()) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.width = a4dVar.getMeasuredWidth();
            int measuredHeight = a4dVar.getAspectRatioView().getMeasuredHeight();
            if (a4dVar.U) {
                M = 0;
            } else {
                M = gl.M(10.0f);
            }
            layoutParams.height = measuredHeight + M;
        }
        return false;
    }

    public final void y0() {
        cj8 cj8Var = this.I1;
        if (cj8Var != null) {
            this.I1 = null;
            cj8Var.a(new mm0((byte) 10));
            cj8Var.h();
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
        cj8 cj8Var = this.I1;
        if (cj8Var != null) {
            this.I1 = null;
            cj8Var.b();
        }
        a4d a4dVar = this.i1;
        if (a4dVar != null) {
            a4dVar.b();
        }
        N1 = null;
        F();
    }
}
