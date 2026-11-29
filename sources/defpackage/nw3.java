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
public final class nw3 extends my0 {
    public static nw3 R1;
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
    public final iw3 L1;
    public xg8 M1;
    public View N1;
    public int O1;
    public int P1;
    public final tp9 Q1;
    public final jw3 l1;
    public final p1d m1;
    public View n1;
    public final FrameLayout o1;
    public WebChromeClient.CustomViewCallback p1;
    public final View q1;
    public final RadialProgressView r1;
    public final Activity s1;
    public final LinearLayout t1;
    public final TextView u1;
    public final zd v1;
    public final ImageView w1;
    public boolean x1;
    public final int[] y1;
    public hw3 z1;

    public nw3(Activity activity, String str, String str2, String str3, String str4, int i, int i2, int i3) {
        super(activity, false);
        float f;
        byte b;
        this.y1 = new int[2];
        this.F1 = -2;
        this.L1 = new iw3(this);
        this.Q1 = new tp9(this, (byte) 29);
        this.V = true;
        this.v0 = false;
        this.w0 = false;
        this.K1 = i3;
        if (um8.A(activity)) {
            this.s1 = activity;
        }
        this.E1 = str4;
        boolean z = str2 != null && str2.length() > 0;
        this.D1 = z;
        this.C1 = str3;
        this.A1 = i;
        this.B1 = i2;
        if (i == 0 || i2 == 0) {
            Point point = hm.q;
            this.A1 = point.x;
            this.B1 = point.y / 2;
        }
        FrameLayout frameLayout = new FrameLayout(activity);
        this.o1 = frameLayout;
        frameLayout.setKeepScreenOn(true);
        frameLayout.setBackgroundColor(-16777216);
        frameLayout.setFitsSystemWindows(true);
        frameLayout.setOnTouchListener(new a12((byte) 7));
        this.c.addView(frameLayout, dve.c(-1.0f, -1));
        frameLayout.setVisibility(4);
        zd zdVar = new zd((byte) 17, activity, this);
        this.v1 = zdVar;
        zdVar.setOnTouchListener(new a12((byte) 8));
        this.O = zdVar;
        jw3 jw3Var = new jw3(this, activity, activity, (byte) 0);
        this.l1 = jw3Var;
        jw3Var.getSettings().setJavaScriptEnabled(true);
        jw3Var.getSettings().setDomStorageEnabled(true);
        jw3Var.getSettings().setMediaPlaybackRequiresUserGesture(false);
        jw3Var.getSettings().setMixedContentMode(0);
        CookieManager.getInstance().setAcceptThirdPartyCookies(jw3Var, true);
        jw3Var.setWebChromeClient(new rv(this, (byte) 1));
        jw3Var.setWebViewClient(new sv(this, (byte) 1));
        zdVar.addView(jw3Var, dve.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, (z ? 22 : 0) + 84));
        p1d p1dVar = new p1d(activity, true, new kw3(this));
        this.m1 = p1dVar;
        p1dVar.setVisibility(4);
        zdVar.addView(p1dVar, dve.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, (z ? 22 : 0) + 74));
        View view = new View(activity);
        this.q1 = view;
        view.setBackgroundColor(-16777216);
        view.setVisibility(4);
        zdVar.addView(view, dve.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, (z ? 22 : 0) + 84));
        RadialProgressView radialProgressView = new RadialProgressView(activity, null);
        this.r1 = radialProgressView;
        radialProgressView.setVisibility(4);
        zdVar.addView(radialProgressView, dve.d(-2, -2.0f, 17, 0.0f, 0.0f, 0.0f, ((z ? 22 : 0) + 84) / 2));
        if (z) {
            TextView textView = new TextView(activity);
            f = 18.0f;
            textView.setTextSize(1, 16.0f);
            asb.X(textView, brb.j5, null);
            textView.setText(str2);
            textView.setSingleLine(true);
            textView.setTypeface(hm.o());
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setPadding(hm.L(18.0f), 0, hm.L(18.0f), 0);
            zdVar.addView(textView, dve.d(-1, -2.0f, 83, 0.0f, 0.0f, 0.0f, 77.0f));
        } else {
            f = 18.0f;
        }
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        asb.X(textView2, brb.p5, null);
        textView2.setText(str);
        textView2.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        textView2.setPadding(hm.L(f), 0, hm.L(f), 0);
        zdVar.addView(textView2, dve.d(-1, -2.0f, 83, 0.0f, 0.0f, 0.0f, 57.0f));
        View view2 = new View(activity);
        asb.h(brb.K5, null, view2);
        zdVar.addView(view2, new FrameLayout.LayoutParams(-1, 1, 83));
        ((FrameLayout.LayoutParams) view2.getLayoutParams()).bottomMargin = hm.L(48.0f);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        asb.h(brb.h5, null, frameLayout2);
        zdVar.addView(frameLayout2, dve.e(-1, 48, 83));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        frameLayout2.addView(linearLayout, dve.e(-2, -1, 53));
        TextView textView3 = new TextView(activity);
        textView3.setTextSize(1, 14.0f);
        int i4 = brb.o5;
        asb.X(textView3, i4, null);
        textView3.setGravity(17);
        textView3.setSingleLine(true);
        textView3.setEllipsize(truncateAt);
        int i5 = brb.I5;
        hg0 f0 = brb.f0(brb.w0(null, i5, false), 0, -1);
        wrb M = asb.M(i5);
        textView3.setBackground(f0);
        asb.j(textView3, f0, null, M, null);
        textView3.setPadding(hm.L(f), 0, hm.L(f), 0);
        textView3.setText(nd6.M0(2131751974, null).toUpperCase());
        textView3.setTypeface(hm.o());
        frameLayout2.addView(textView3, dve.r(-2, -1, 51));
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final nw3 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b2 = r2;
                nw3 nw3Var = this.b;
                switch (b2) {
                    case 0:
                        nw3Var.dismiss();
                        return;
                    case 1:
                        jw3 jw3Var2 = nw3Var.l1;
                        xg8 a = nd3.b().a();
                        if (a != null) {
                            a.b();
                            Objects.requireNonNull(view3);
                            hm.d3(new vd(view3, (byte) 2), 300L);
                            return;
                        } else if (nw3Var.r1.getVisibility() != 0) {
                            nw3Var.K0(jw3Var2, nw3Var.A1, nw3Var.B1);
                            if (nw3Var.x1) {
                                jw3Var2.evaluateJavascript("hideControls();", null);
                            }
                            nw3Var.b.setTranslationY(0.0f);
                            nw3Var.H();
                            return;
                        } else {
                            return;
                        }
                    case 2:
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", nw3Var.C1));
                        } catch (Exception e) {
                            fd4.g(e, true);
                        }
                        Activity activity2 = nw3Var.s1;
                        if (activity2 instanceof LaunchActivity) {
                            ((LaunchActivity) activity2).H0(new et3((byte) 5));
                        }
                        nw3Var.dismiss();
                        return;
                    default:
                        m11.u(nw3Var.s1, nw3Var.C1);
                        nw3Var.dismiss();
                        return;
                }
            }
        });
        LinearLayout linearLayout2 = new LinearLayout(activity);
        this.t1 = linearLayout2;
        linearLayout2.setVisibility(4);
        frameLayout2.addView(linearLayout2, dve.e(-2, -1, 17));
        ImageView imageView = new ImageView(activity);
        this.w1 = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131231278);
        imageView.setContentDescription(nd6.M0(2131754803, null));
        imageView.setEnabled(false);
        imageView.setAlpha(0.5f);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        asb.s(imageView, i4, null, mode);
        hg0 f02 = brb.f0(brb.w0(null, i5, false), 0, -1);
        wrb M2 = asb.M(i5);
        imageView.setBackground(f02);
        asb.j(imageView, f02, null, M2, null);
        linearLayout2.addView(imageView, dve.d(48, 48.0f, 51, 0.0f, 0.0f, 4.0f, 0.0f));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final nw3 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b2 = r2;
                nw3 nw3Var = this.b;
                switch (b2) {
                    case 0:
                        nw3Var.dismiss();
                        return;
                    case 1:
                        jw3 jw3Var2 = nw3Var.l1;
                        xg8 a = nd3.b().a();
                        if (a != null) {
                            a.b();
                            Objects.requireNonNull(view3);
                            hm.d3(new vd(view3, (byte) 2), 300L);
                            return;
                        } else if (nw3Var.r1.getVisibility() != 0) {
                            nw3Var.K0(jw3Var2, nw3Var.A1, nw3Var.B1);
                            if (nw3Var.x1) {
                                jw3Var2.evaluateJavascript("hideControls();", null);
                            }
                            nw3Var.b.setTranslationY(0.0f);
                            nw3Var.H();
                            return;
                        } else {
                            return;
                        }
                    case 2:
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", nw3Var.C1));
                        } catch (Exception e) {
                            fd4.g(e, true);
                        }
                        Activity activity2 = nw3Var.s1;
                        if (activity2 instanceof LaunchActivity) {
                            ((LaunchActivity) activity2).H0(new et3((byte) 5));
                        }
                        nw3Var.dismiss();
                        return;
                    default:
                        m11.u(nw3Var.s1, nw3Var.C1);
                        nw3Var.dismiss();
                        return;
                }
            }
        });
        View.OnClickListener onClickListener = new View.OnClickListener(this) {
            public final nw3 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b2 = r2;
                nw3 nw3Var = this.b;
                switch (b2) {
                    case 0:
                        nw3Var.dismiss();
                        return;
                    case 1:
                        jw3 jw3Var2 = nw3Var.l1;
                        xg8 a = nd3.b().a();
                        if (a != null) {
                            a.b();
                            Objects.requireNonNull(view3);
                            hm.d3(new vd(view3, (byte) 2), 300L);
                            return;
                        } else if (nw3Var.r1.getVisibility() != 0) {
                            nw3Var.K0(jw3Var2, nw3Var.A1, nw3Var.B1);
                            if (nw3Var.x1) {
                                jw3Var2.evaluateJavascript("hideControls();", null);
                            }
                            nw3Var.b.setTranslationY(0.0f);
                            nw3Var.H();
                            return;
                        } else {
                            return;
                        }
                    case 2:
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", nw3Var.C1));
                        } catch (Exception e) {
                            fd4.g(e, true);
                        }
                        Activity activity2 = nw3Var.s1;
                        if (activity2 instanceof LaunchActivity) {
                            ((LaunchActivity) activity2).H0(new et3((byte) 5));
                        }
                        nw3Var.dismiss();
                        return;
                    default:
                        m11.u(nw3Var.s1, nw3Var.C1);
                        nw3Var.dismiss();
                        return;
                }
            }
        };
        ImageView imageView2 = new ImageView(activity);
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(2131232109);
        imageView2.setContentDescription(nd6.M0(2131751695, null));
        asb.s(imageView2, i4, null, mode);
        hg0 f03 = brb.f0(brb.w0(null, i5, false), 0, -1);
        wrb M3 = asb.M(i5);
        imageView2.setBackground(f03);
        asb.j(imageView2, f03, null, M3, null);
        linearLayout2.addView(imageView2, dve.e(48, 48, 51));
        imageView2.setOnClickListener(onClickListener);
        TextView textView4 = new TextView(activity);
        this.u1 = textView4;
        textView4.setTextSize(1, 14.0f);
        asb.X(textView4, i4, null);
        textView4.setGravity(17);
        textView4.setSingleLine(true);
        textView4.setEllipsize(truncateAt);
        hg0 f04 = brb.f0(brb.w0(null, i5, false), 0, -1);
        wrb M4 = asb.M(i5);
        textView4.setBackground(f04);
        asb.j(textView4, f04, null, M4, null);
        textView4.setPadding(hm.L(f), 0, hm.L(f), 0);
        textView4.setText(nd6.M0(2131751700, null).toUpperCase());
        textView4.setTypeface(hm.o());
        linearLayout.addView(textView4, dve.e(-2, -1, 51));
        textView4.setOnClickListener(onClickListener);
        TextView textView5 = new TextView(activity);
        textView5.setTextSize(1, 14.0f);
        asb.X(textView5, i4, null);
        textView5.setGravity(17);
        textView5.setSingleLine(true);
        textView5.setEllipsize(truncateAt);
        hg0 f05 = brb.f0(brb.w0(null, i5, false), 0, -1);
        wrb M5 = asb.M(i5);
        textView5.setBackground(f05);
        asb.j(textView5, f05, null, M5, null);
        textView5.setPadding(hm.L(f), 0, hm.L(f), 0);
        textView5.setText(nd6.M0(2131747493, null).toUpperCase());
        textView5.setTypeface(hm.o());
        linearLayout.addView(textView5, dve.e(-2, -1, 51));
        textView5.setOnClickListener(new View.OnClickListener(this) {
            public final nw3 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b2 = r2;
                nw3 nw3Var = this.b;
                switch (b2) {
                    case 0:
                        nw3Var.dismiss();
                        return;
                    case 1:
                        jw3 jw3Var2 = nw3Var.l1;
                        xg8 a = nd3.b().a();
                        if (a != null) {
                            a.b();
                            Objects.requireNonNull(view3);
                            hm.d3(new vd(view3, (byte) 2), 300L);
                            return;
                        } else if (nw3Var.r1.getVisibility() != 0) {
                            nw3Var.K0(jw3Var2, nw3Var.A1, nw3Var.B1);
                            if (nw3Var.x1) {
                                jw3Var2.evaluateJavascript("hideControls();", null);
                            }
                            nw3Var.b.setTranslationY(0.0f);
                            nw3Var.H();
                            return;
                        } else {
                            return;
                        }
                    case 2:
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", nw3Var.C1));
                        } catch (Exception e) {
                            fd4.g(e, true);
                        }
                        Activity activity2 = nw3Var.s1;
                        if (activity2 instanceof LaunchActivity) {
                            ((LaunchActivity) activity2).H0(new et3((byte) 5));
                        }
                        nw3Var.dismiss();
                        return;
                    default:
                        m11.u(nw3Var.s1, nw3Var.C1);
                        nw3Var.dismiss();
                        return;
                }
            }
        });
        boolean z2 = p1d.a(str4) || p1d.a(str3);
        p1dVar.setVisibility(z2 ? 0 : 4);
        if (z2) {
            l1d l1dVar = p1dVar.g0;
            l1dVar.setVisibility(4);
            b = 0;
            l1dVar.d(false, false);
            p1dVar.j(true, false);
        } else {
            b = 0;
        }
        this.z0 = new lw3(this, z2);
        this.z1 = new hw3(b, a.b, this);
        String e = p1d.e(str4);
        if (e != null || !z2) {
            radialProgressView.setVisibility(b);
            jw3Var.setVisibility(b);
            linearLayout2.setVisibility(b);
            if (e != null) {
                view.setVisibility(b);
            }
            textView4.setVisibility(4);
            jw3Var.setKeepScreenOn(true);
            p1dVar.setVisibility(4);
            p1dVar.getControlsView().setVisibility(4);
            p1dVar.getTextureView().setVisibility(4);
            if (p1dVar.getTextureImageView() != null) {
                p1dVar.getTextureImageView().setVisibility(4);
            }
            if (e != null && "disabled".equals(ye7.t1(this.a).m4.Q0.f)) {
                imageView.setVisibility(8);
            }
        }
        boolean canDetectOrientation = this.z1.canDetectOrientation();
        hw3 hw3Var = this.z1;
        if (canDetectOrientation) {
            hw3Var.enable();
        } else {
            hw3Var.disable();
            this.z1 = null;
        }
        R1 = this;
    }

    public static void J0(e eVar, s67 s67Var, if8 if8Var, String str, String str2, String str3, String str4, int i, int i2, int i3, boolean z) {
        String str5;
        TLRPC.MessageMedia messageMedia;
        nw3 nw3Var = R1;
        if (nw3Var != null) {
            nw3Var.F0();
        }
        if (s67Var != null && (messageMedia = s67Var.k.media) != null && messageMedia.webpage != null) {
            str5 = p1d.e(str4);
        } else {
            str5 = null;
        }
        if (str5 != null) {
            PhotoViewer.r0().T1(null, eVar, null);
            PhotoViewer.r0().m1(s67Var, null, null, null, null, null, null, 0, if8Var, null, 0L, 0L, 0L, true, null, Integer.valueOf(i3));
            return;
        }
        nw3 nw3Var2 = new nw3(eVar.getParentActivity(), str, str2, str3, str4, i, i2, i3);
        nw3Var2.i0 = z;
        nw3Var2.n = z;
        nw3Var2.show();
    }

    @Override
    public final boolean D() {
        p1d p1dVar = this.m1;
        if (p1dVar.getVisibility() == 0 && p1dVar.U) {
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
        xg8 xg8Var = this.M1;
        if (xg8Var != null) {
            this.M1 = null;
            xg8Var.a(new bn0((byte) 10));
            xg8Var.h();
        }
    }

    public final void F0() {
        jw3 jw3Var = this.l1;
        if (jw3Var != null && jw3Var.getVisibility() == 0) {
            this.v1.removeView(jw3Var);
            jw3Var.stopLoading();
            jw3Var.loadUrl("about:blank");
            jw3Var.destroy();
        }
        xg8 xg8Var = this.M1;
        if (xg8Var != null) {
            this.M1 = null;
            xg8Var.b();
        }
        p1d p1dVar = this.m1;
        if (p1dVar != null) {
            p1dVar.b();
        }
        R1 = null;
        H();
    }

    public final void G0() {
        int i;
        ImageView imageView;
        if (this.l1 != null && I0()) {
            if (this.N1 != this.l1) {
                p1d p1dVar = this.m1;
                if (p1dVar.V && (imageView = p1dVar.e0) != null) {
                    imageView.callOnClick();
                    return;
                }
                return;
            }
            if (a.x) {
                try {
                    this.s1.startService(new Intent(a.b, BringAppForegroundService.class));
                } catch (Throwable th) {
                    fd4.g(th, true);
                }
            }
            if (this.x1) {
                this.l1.evaluateJavascript("showControls();", null);
            }
            ViewGroup viewGroup = (ViewGroup) this.l1.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(this.l1);
            }
            zd zdVar = this.v1;
            jw3 jw3Var = this.l1;
            if (this.D1) {
                i = 22;
            } else {
                i = 0;
            }
            zdVar.addView(jw3Var, 0, dve.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, i + 84));
            this.f0 = true;
            show();
            E0();
        }
    }

    @Override
    public final void H() {
        super.H();
        hw3 hw3Var = this.z1;
        if (hw3Var != null) {
            hw3Var.disable();
            this.z1 = null;
        }
    }

    public final p89 H0(boolean z, float f) {
        xg8 xg8Var;
        an4 an4Var;
        RectF rectF = new RectF();
        if (!z && (xg8Var = this.M1) != null && (an4Var = xg8Var.e) != null) {
            an4Var.g(rectF);
        } else {
            an4.k(rectF, 1000, Math.round(1000.0f / f));
        }
        ?? obj = new Object();
        obj.a = rectF.left;
        obj.b = rectF.top;
        obj.c = rectF.width();
        obj.d = rectF.height();
        return obj;
    }

    public final boolean I0() {
        xg8 xg8Var = this.M1;
        if (xg8Var != null && xg8Var.g()) {
            return true;
        }
        return false;
    }

    public final void K0(View view, int i, int i2) {
        xg8 a = nd3.b().a();
        if (a != null) {
            a.b();
        }
        this.N1 = view;
        this.O1 = i;
        this.P1 = i2;
        xg8 k = nd3.b().k(this.Q1);
        this.M1 = k;
        k.i(this.s1, null, true);
    }

    public final void L0() {
        p1d p1dVar = this.m1;
        View aspectRatioView = p1dVar.getAspectRatioView();
        int[] iArr = this.y1;
        aspectRatioView.getLocationInWindow(iArr);
        iArr[0] = iArr[0] - Q();
        if (!p1dVar.f() && !this.I1) {
            TextureView textureView = p1dVar.getTextureView();
            textureView.setTranslationX(iArr[0]);
            textureView.setTranslationY(iArr[1]);
            ImageView textureImageView = p1dVar.getTextureImageView();
            if (textureImageView != null) {
                textureImageView.setTranslationX(iArr[0]);
                textureImageView.setTranslationY(iArr[1]);
            }
        }
        View controlsView = p1dVar.getControlsView();
        if (controlsView.getParent() == this.c) {
            controlsView.setTranslationY(iArr[1]);
        } else {
            controlsView.setTranslationY(0.0f);
        }
    }

    @Override
    public final void a0(Configuration configuration) {
        p1d p1dVar = this.m1;
        if (p1dVar.getVisibility() == 0 && p1dVar.x && !p1dVar.f()) {
            int i = configuration.orientation;
            boolean z = p1dVar.U;
            if (i == 2) {
                if (!z && !z) {
                    p1dVar.U = true;
                    p1dVar.m();
                    p1dVar.l(false);
                }
            } else if (z && z) {
                p1dVar.U = false;
                p1dVar.m();
                p1dVar.l(false);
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
                p1d p1dVar = this.m1;
                TextureView textureView = p1dVar.d;
                ImageView imageView = p1dVar.e;
                if (imageView != null) {
                    try {
                        int width = textureView.getWidth();
                        int height = textureView.getHeight();
                        Bitmap.Config config = Bitmap.Config.ARGB_8888;
                        Bitmap a = nd1.a(width, height);
                        p1dVar.h = a;
                        p1dVar.n.getBitmap(a);
                    } catch (Throwable th) {
                        Bitmap bitmap = p1dVar.h;
                        if (bitmap != null) {
                            bitmap.recycle();
                            p1dVar.h = null;
                        }
                        fd4.g(th, true);
                    }
                    if (p1dVar.h != null) {
                        imageView.setVisibility(0);
                        imageView.setImageBitmap(p1dVar.h);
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
        int L;
        p1d p1dVar = this.m1;
        if (view == p1dVar.getControlsView()) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.width = p1dVar.getMeasuredWidth();
            int measuredHeight = p1dVar.getAspectRatioView().getMeasuredHeight();
            if (p1dVar.U) {
                L = 0;
            } else {
                L = hm.L(10.0f);
            }
            layoutParams.height = measuredHeight + L;
        }
        return false;
    }
}
