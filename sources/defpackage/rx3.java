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
public final class rx3 extends qy0 {
    public static rx3 N1;
    public final String A1;
    public int B1;
    public boolean C1;
    public boolean D1;
    public boolean E1;
    public int F1;
    public final int G1;
    public final mx3 H1;
    public gl8 I1;
    public View J1;
    public int K1;
    public int L1;
    public final v35 M1;
    public final nx3 h1;
    public final v6d i1;
    public View j1;
    public final FrameLayout k1;
    public WebChromeClient.CustomViewCallback l1;
    public final View m1;
    public final RadialProgressView n1;
    public final Activity o1;
    public final LinearLayout p1;
    public final TextView q1;
    public final ld r1;
    public final ImageView s1;
    public boolean t1;
    public final int[] u1;
    public lx3 v1;
    public final int w1;
    public final int x1;
    public final String y1;
    public final boolean z1;

    public rx3(Activity activity, String str, String str2, String str3, String str4, int i, int i2, int i3) {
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
        this.H1 = new mx3(this);
        this.M1 = new v35(this, (byte) 25);
        this.U = true;
        this.t0 = false;
        this.u0 = false;
        this.G1 = i3;
        if (er8.A(activity)) {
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
            Point point = ul.q;
            this.w1 = point.x;
            this.x1 = point.y / 2;
        }
        FrameLayout frameLayout = new FrameLayout(activity);
        this.k1 = frameLayout;
        frameLayout.setKeepScreenOn(true);
        frameLayout.setBackgroundColor(-16777216);
        frameLayout.setFitsSystemWindows(true);
        frameLayout.setOnTouchListener(new i12((byte) 7));
        this.c.addView(frameLayout, n0f.c(-1.0f, -1));
        frameLayout.setVisibility(4);
        ld ldVar = new ld((byte) 17, activity, this);
        this.r1 = ldVar;
        ldVar.setOnTouchListener(new i12((byte) 8));
        this.N = ldVar;
        nx3 nx3Var = new nx3(this, activity, activity, (byte) 0);
        this.h1 = nx3Var;
        nx3Var.getSettings().setJavaScriptEnabled(true);
        nx3Var.getSettings().setDomStorageEnabled(true);
        nx3Var.getSettings().setMediaPlaybackRequiresUserGesture(false);
        nx3Var.getSettings().setMixedContentMode(0);
        CookieManager.getInstance().setAcceptThirdPartyCookies(nx3Var, true);
        nx3Var.setWebChromeClient(new jv(this, (byte) 1));
        nx3Var.setWebViewClient(new kv(this, (byte) 1));
        if (z) {
            i4 = 22;
        } else {
            i4 = 0;
        }
        ldVar.addView(nx3Var, n0f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, i4 + 84));
        v6d v6dVar = new v6d(activity, true, new ox3(this));
        this.i1 = v6dVar;
        v6dVar.setVisibility(4);
        if (z) {
            i5 = 22;
        } else {
            i5 = 0;
        }
        ldVar.addView(v6dVar, n0f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, i5 + 74));
        View view = new View(activity);
        this.m1 = view;
        view.setBackgroundColor(-16777216);
        view.setVisibility(4);
        if (z) {
            i6 = 22;
        } else {
            i6 = 0;
        }
        ldVar.addView(view, n0f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, i6 + 84));
        RadialProgressView radialProgressView = new RadialProgressView(activity, null);
        this.n1 = radialProgressView;
        radialProgressView.setVisibility(4);
        if (z) {
            i7 = 22;
        } else {
            i7 = 0;
        }
        ldVar.addView(radialProgressView, n0f.d(-2, -2.0f, 17, 0.0f, 0.0f, 0.0f, (i7 + 84) / 2));
        if (z) {
            TextView textView = new TextView(activity);
            f = 18.0f;
            textView.setTextSize(1, 16.0f);
            qwb.X(textView, svb.j5, null);
            textView.setText(str2);
            textView.setSingleLine(true);
            textView.setTypeface(ul.o());
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setPadding(ul.M(18.0f), 0, ul.M(18.0f), 0);
            ldVar.addView(textView, n0f.d(-1, -2.0f, 83, 0.0f, 0.0f, 0.0f, 77.0f));
        } else {
            f = 18.0f;
        }
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        qwb.X(textView2, svb.p5, null);
        textView2.setText(str);
        textView2.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        textView2.setPadding(ul.M(f), 0, ul.M(f), 0);
        ldVar.addView(textView2, n0f.d(-1, -2.0f, 83, 0.0f, 0.0f, 0.0f, 57.0f));
        View view2 = new View(activity);
        qwb.h(svb.K5, null, view2);
        ldVar.addView(view2, new FrameLayout.LayoutParams(-1, 1, 83));
        ((FrameLayout.LayoutParams) view2.getLayoutParams()).bottomMargin = ul.M(48.0f);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        qwb.h(svb.h5, null, frameLayout2);
        ldVar.addView(frameLayout2, n0f.e(-1, 48, 83));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        frameLayout2.addView(linearLayout, n0f.e(-2, -1, 53));
        TextView textView3 = new TextView(activity);
        textView3.setTextSize(1, 14.0f);
        int i9 = svb.o5;
        qwb.X(textView3, i9, null);
        textView3.setGravity(17);
        textView3.setSingleLine(true);
        textView3.setEllipsize(truncateAt);
        int i10 = svb.I5;
        kg0 f0 = svb.f0(svb.x0(null, i10, false), 0, -1);
        mwb M = qwb.M(i10);
        textView3.setBackground(f0);
        qwb.j(textView3, f0, null, M, null);
        textView3.setPadding(ul.M(f), 0, ul.M(f), 0);
        textView3.setText(fg6.M0(2131751999, null).toUpperCase());
        textView3.setTypeface(ul.o());
        frameLayout2.addView(textView3, n0f.r(-2, -1, 51));
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final rx3 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b2 = r2;
                rx3 rx3Var = this.b;
                switch (b2) {
                    case 0:
                        rx3Var.dismiss();
                        return;
                    case 1:
                        nx3 nx3Var2 = rx3Var.h1;
                        gl8 a = ke3.b().a();
                        if (a != null) {
                            a.b();
                            Objects.requireNonNull(view3);
                            ul.f3(new gd(view3, (byte) 2), 300L);
                            return;
                        } else if (rx3Var.n1.getVisibility() != 0) {
                            rx3Var.E0(nx3Var2, rx3Var.w1, rx3Var.x1);
                            if (rx3Var.t1) {
                                nx3Var2.evaluateJavascript("hideControls();", null);
                            }
                            rx3Var.b.setTranslationY(0.0f);
                            rx3Var.E();
                            return;
                        } else {
                            return;
                        }
                    case 2:
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", rx3Var.y1));
                        } catch (Exception e) {
                            if4.g(e, true);
                        }
                        Activity activity2 = rx3Var.o1;
                        if (activity2 instanceof LaunchActivity) {
                            ((LaunchActivity) activity2).H0(new du3((byte) 5));
                        }
                        rx3Var.dismiss();
                        return;
                    default:
                        q11.u(rx3Var.o1, rx3Var.y1);
                        rx3Var.dismiss();
                        return;
                }
            }
        });
        LinearLayout linearLayout2 = new LinearLayout(activity);
        this.p1 = linearLayout2;
        linearLayout2.setVisibility(4);
        frameLayout2.addView(linearLayout2, n0f.e(-2, -1, 17));
        ImageView imageView = new ImageView(activity);
        this.s1 = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131231280);
        imageView.setContentDescription(fg6.M0(2131754803, null));
        imageView.setEnabled(false);
        imageView.setAlpha(0.5f);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        qwb.s(imageView, i9, null, mode);
        kg0 f02 = svb.f0(svb.x0(null, i10, false), 0, -1);
        mwb M2 = qwb.M(i10);
        imageView.setBackground(f02);
        qwb.j(imageView, f02, null, M2, null);
        linearLayout2.addView(imageView, n0f.d(48, 48.0f, 51, 0.0f, 0.0f, 4.0f, 0.0f));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final rx3 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b2 = r2;
                rx3 rx3Var = this.b;
                switch (b2) {
                    case 0:
                        rx3Var.dismiss();
                        return;
                    case 1:
                        nx3 nx3Var2 = rx3Var.h1;
                        gl8 a = ke3.b().a();
                        if (a != null) {
                            a.b();
                            Objects.requireNonNull(view3);
                            ul.f3(new gd(view3, (byte) 2), 300L);
                            return;
                        } else if (rx3Var.n1.getVisibility() != 0) {
                            rx3Var.E0(nx3Var2, rx3Var.w1, rx3Var.x1);
                            if (rx3Var.t1) {
                                nx3Var2.evaluateJavascript("hideControls();", null);
                            }
                            rx3Var.b.setTranslationY(0.0f);
                            rx3Var.E();
                            return;
                        } else {
                            return;
                        }
                    case 2:
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", rx3Var.y1));
                        } catch (Exception e) {
                            if4.g(e, true);
                        }
                        Activity activity2 = rx3Var.o1;
                        if (activity2 instanceof LaunchActivity) {
                            ((LaunchActivity) activity2).H0(new du3((byte) 5));
                        }
                        rx3Var.dismiss();
                        return;
                    default:
                        q11.u(rx3Var.o1, rx3Var.y1);
                        rx3Var.dismiss();
                        return;
                }
            }
        });
        View.OnClickListener onClickListener = new View.OnClickListener(this) {
            public final rx3 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b2 = r2;
                rx3 rx3Var = this.b;
                switch (b2) {
                    case 0:
                        rx3Var.dismiss();
                        return;
                    case 1:
                        nx3 nx3Var2 = rx3Var.h1;
                        gl8 a = ke3.b().a();
                        if (a != null) {
                            a.b();
                            Objects.requireNonNull(view3);
                            ul.f3(new gd(view3, (byte) 2), 300L);
                            return;
                        } else if (rx3Var.n1.getVisibility() != 0) {
                            rx3Var.E0(nx3Var2, rx3Var.w1, rx3Var.x1);
                            if (rx3Var.t1) {
                                nx3Var2.evaluateJavascript("hideControls();", null);
                            }
                            rx3Var.b.setTranslationY(0.0f);
                            rx3Var.E();
                            return;
                        } else {
                            return;
                        }
                    case 2:
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", rx3Var.y1));
                        } catch (Exception e) {
                            if4.g(e, true);
                        }
                        Activity activity2 = rx3Var.o1;
                        if (activity2 instanceof LaunchActivity) {
                            ((LaunchActivity) activity2).H0(new du3((byte) 5));
                        }
                        rx3Var.dismiss();
                        return;
                    default:
                        q11.u(rx3Var.o1, rx3Var.y1);
                        rx3Var.dismiss();
                        return;
                }
            }
        };
        ImageView imageView2 = new ImageView(activity);
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(2131232111);
        imageView2.setContentDescription(fg6.M0(2131751720, null));
        qwb.s(imageView2, i9, null, mode);
        kg0 f03 = svb.f0(svb.x0(null, i10, false), 0, -1);
        mwb M3 = qwb.M(i10);
        imageView2.setBackground(f03);
        qwb.j(imageView2, f03, null, M3, null);
        linearLayout2.addView(imageView2, n0f.e(48, 48, 51));
        imageView2.setOnClickListener(onClickListener);
        TextView textView4 = new TextView(activity);
        this.q1 = textView4;
        textView4.setTextSize(1, 14.0f);
        qwb.X(textView4, i9, null);
        textView4.setGravity(17);
        textView4.setSingleLine(true);
        textView4.setEllipsize(truncateAt);
        kg0 f04 = svb.f0(svb.x0(null, i10, false), 0, -1);
        mwb M4 = qwb.M(i10);
        textView4.setBackground(f04);
        qwb.j(textView4, f04, null, M4, null);
        textView4.setPadding(ul.M(f), 0, ul.M(f), 0);
        textView4.setText(fg6.M0(2131751725, null).toUpperCase());
        textView4.setTypeface(ul.o());
        linearLayout.addView(textView4, n0f.e(-2, -1, 51));
        textView4.setOnClickListener(onClickListener);
        TextView textView5 = new TextView(activity);
        textView5.setTextSize(1, 14.0f);
        qwb.X(textView5, i9, null);
        textView5.setGravity(17);
        textView5.setSingleLine(true);
        textView5.setEllipsize(truncateAt);
        kg0 f05 = svb.f0(svb.x0(null, i10, false), 0, -1);
        mwb M5 = qwb.M(i10);
        textView5.setBackground(f05);
        qwb.j(textView5, f05, null, M5, null);
        textView5.setPadding(ul.M(f), 0, ul.M(f), 0);
        textView5.setText(fg6.M0(2131747473, null).toUpperCase());
        textView5.setTypeface(ul.o());
        linearLayout.addView(textView5, n0f.e(-2, -1, 51));
        textView5.setOnClickListener(new View.OnClickListener(this) {
            public final rx3 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b2 = r2;
                rx3 rx3Var = this.b;
                switch (b2) {
                    case 0:
                        rx3Var.dismiss();
                        return;
                    case 1:
                        nx3 nx3Var2 = rx3Var.h1;
                        gl8 a = ke3.b().a();
                        if (a != null) {
                            a.b();
                            Objects.requireNonNull(view3);
                            ul.f3(new gd(view3, (byte) 2), 300L);
                            return;
                        } else if (rx3Var.n1.getVisibility() != 0) {
                            rx3Var.E0(nx3Var2, rx3Var.w1, rx3Var.x1);
                            if (rx3Var.t1) {
                                nx3Var2.evaluateJavascript("hideControls();", null);
                            }
                            rx3Var.b.setTranslationY(0.0f);
                            rx3Var.E();
                            return;
                        } else {
                            return;
                        }
                    case 2:
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", rx3Var.y1));
                        } catch (Exception e) {
                            if4.g(e, true);
                        }
                        Activity activity2 = rx3Var.o1;
                        if (activity2 instanceof LaunchActivity) {
                            ((LaunchActivity) activity2).H0(new du3((byte) 5));
                        }
                        rx3Var.dismiss();
                        return;
                    default:
                        q11.u(rx3Var.o1, rx3Var.y1);
                        rx3Var.dismiss();
                        return;
                }
            }
        });
        if (!v6d.a(str4) && !v6d.a(str3)) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            i8 = 0;
        } else {
            i8 = 4;
        }
        v6dVar.setVisibility(i8);
        if (z2) {
            r6d r6dVar = v6dVar.g0;
            r6dVar.setVisibility(4);
            b = 0;
            r6dVar.d(false, false);
            v6dVar.j(true, false);
        } else {
            b = 0;
        }
        this.x0 = new px3(this, z2);
        this.v1 = new lx3(b, a.b, this);
        String e = v6d.e(str4);
        if (e != null || !z2) {
            radialProgressView.setVisibility(b);
            nx3Var.setVisibility(b);
            linearLayout2.setVisibility(b);
            if (e != null) {
                view.setVisibility(b);
            }
            textView4.setVisibility(4);
            nx3Var.setKeepScreenOn(true);
            v6dVar.setVisibility(4);
            v6dVar.getControlsView().setVisibility(4);
            v6dVar.getTextureView().setVisibility(4);
            if (v6dVar.getTextureImageView() != null) {
                v6dVar.getTextureImageView().setVisibility(4);
            }
            if (e != null && "disabled".equals(qh7.s1(this.a).n4.T0.f)) {
                imageView.setVisibility(8);
            }
        }
        boolean canDetectOrientation = this.v1.canDetectOrientation();
        lx3 lx3Var = this.v1;
        if (canDetectOrientation) {
            lx3Var.enable();
        } else {
            lx3Var.disable();
            this.v1 = null;
        }
        N1 = this;
    }

    public static void D0(e eVar, k97 k97Var, qj8 qj8Var, String str, String str2, String str3, String str4, int i, int i2, int i3, boolean z) {
        String str5;
        TLRPC.MessageMedia messageMedia;
        rx3 rx3Var = N1;
        if (rx3Var != null) {
            rx3Var.z0();
        }
        if (k97Var != null && (messageMedia = k97Var.k.media) != null && messageMedia.webpage != null) {
            str5 = v6d.e(str4);
        } else {
            str5 = null;
        }
        if (str5 != null) {
            PhotoViewer.r0().T1(null, eVar, null);
            PhotoViewer.r0().m1(k97Var, null, null, null, null, null, null, 0, qj8Var, null, 0L, 0L, 0L, true, null, Integer.valueOf(i3));
            return;
        }
        rx3 rx3Var2 = new rx3(eVar.getParentActivity(), str, str2, str3, str4, i, i2, i3);
        rx3Var2.g0 = z;
        rx3Var2.h = z;
        rx3Var2.show();
    }

    @Override
    public final boolean A() {
        v6d v6dVar = this.i1;
        if (v6dVar.getVisibility() == 0 && v6dVar.U) {
            return false;
        }
        return true;
    }

    public final void A0() {
        int i;
        ImageView imageView;
        if (this.h1 != null && C0()) {
            if (this.J1 != this.h1) {
                v6d v6dVar = this.i1;
                if (v6dVar.V && (imageView = v6dVar.e0) != null) {
                    imageView.callOnClick();
                    return;
                }
                return;
            }
            if (a.x) {
                try {
                    this.o1.startService(new Intent(a.b, BringAppForegroundService.class));
                } catch (Throwable th) {
                    if4.g(th, true);
                }
            }
            if (this.t1) {
                this.h1.evaluateJavascript("showControls();", null);
            }
            ViewGroup viewGroup = (ViewGroup) this.h1.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(this.h1);
            }
            ld ldVar = this.r1;
            nx3 nx3Var = this.h1;
            if (this.z1) {
                i = 22;
            } else {
                i = 0;
            }
            ldVar.addView(nx3Var, 0, n0f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, i + 84));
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

    public final zc9 B0(boolean z, float f) {
        gl8 gl8Var;
        ap4 ap4Var;
        RectF rectF = new RectF();
        if (!z && (gl8Var = this.I1) != null && (ap4Var = gl8Var.e) != null) {
            ap4Var.g(rectF);
        } else {
            ap4.k(rectF, 1000, Math.round(1000.0f / f));
        }
        ?? obj = new Object();
        obj.a = rectF.left;
        obj.b = rectF.top;
        obj.c = rectF.width();
        obj.d = rectF.height();
        return obj;
    }

    public final boolean C0() {
        gl8 gl8Var = this.I1;
        if (gl8Var != null && gl8Var.g()) {
            return true;
        }
        return false;
    }

    @Override
    public final void E() {
        super.E();
        lx3 lx3Var = this.v1;
        if (lx3Var != null) {
            lx3Var.disable();
            this.v1 = null;
        }
    }

    public final void E0(View view, int i, int i2) {
        gl8 a = ke3.b().a();
        if (a != null) {
            a.b();
        }
        this.J1 = view;
        this.K1 = i;
        this.L1 = i2;
        gl8 h = ke3.b().h(this.M1);
        this.I1 = h;
        h.i(this.o1, null, true);
    }

    public final void F0() {
        v6d v6dVar = this.i1;
        View aspectRatioView = v6dVar.getAspectRatioView();
        int[] iArr = this.u1;
        aspectRatioView.getLocationInWindow(iArr);
        iArr[0] = iArr[0] - M();
        if (!v6dVar.f() && !this.E1) {
            TextureView textureView = v6dVar.getTextureView();
            textureView.setTranslationX(iArr[0]);
            textureView.setTranslationY(iArr[1]);
            ImageView textureImageView = v6dVar.getTextureImageView();
            if (textureImageView != null) {
                textureImageView.setTranslationX(iArr[0]);
                textureImageView.setTranslationY(iArr[1]);
            }
        }
        View controlsView = v6dVar.getControlsView();
        if (controlsView.getParent() == this.c) {
            controlsView.setTranslationY(iArr[1]);
        } else {
            controlsView.setTranslationY(0.0f);
        }
    }

    @Override
    public final void W(Configuration configuration) {
        v6d v6dVar = this.i1;
        if (v6dVar.getVisibility() == 0 && v6dVar.x && !v6dVar.f()) {
            int i = configuration.orientation;
            boolean z = v6dVar.U;
            if (i == 2) {
                if (!z && !z) {
                    v6dVar.U = true;
                    v6dVar.m();
                    v6dVar.l(false);
                }
            } else if (z && z) {
                v6dVar.U = false;
                v6dVar.m();
                v6dVar.l(false);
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
                v6d v6dVar = this.i1;
                TextureView textureView = v6dVar.d;
                ImageView imageView = v6dVar.e;
                if (imageView != null) {
                    try {
                        int width = textureView.getWidth();
                        int height = textureView.getHeight();
                        Bitmap.Config config = Bitmap.Config.ARGB_8888;
                        Bitmap a = rd1.a(width, height);
                        v6dVar.h = a;
                        v6dVar.n.getBitmap(a);
                    } catch (Throwable th) {
                        Bitmap bitmap = v6dVar.h;
                        if (bitmap != null) {
                            bitmap.recycle();
                            v6dVar.h = null;
                        }
                        if4.g(th, true);
                    }
                    if (v6dVar.h != null) {
                        imageView.setVisibility(0);
                        imageView.setImageBitmap(v6dVar.h);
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
        v6d v6dVar = this.i1;
        if (view == v6dVar.getControlsView()) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.width = v6dVar.getMeasuredWidth();
            int measuredHeight = v6dVar.getAspectRatioView().getMeasuredHeight();
            if (v6dVar.U) {
                M = 0;
            } else {
                M = ul.M(10.0f);
            }
            layoutParams.height = measuredHeight + M;
        }
        return false;
    }

    public final void y0() {
        gl8 gl8Var = this.I1;
        if (gl8Var != null) {
            this.I1 = null;
            gl8Var.a(new en0((byte) 10));
            gl8Var.h();
        }
    }

    public final void z0() {
        nx3 nx3Var = this.h1;
        if (nx3Var != null && nx3Var.getVisibility() == 0) {
            this.r1.removeView(nx3Var);
            nx3Var.stopLoading();
            nx3Var.loadUrl("about:blank");
            nx3Var.destroy();
        }
        gl8 gl8Var = this.I1;
        if (gl8Var != null) {
            this.I1 = null;
            gl8Var.b();
        }
        v6d v6dVar = this.i1;
        if (v6dVar != null) {
            v6dVar.b();
        }
        N1 = null;
        E();
    }
}
