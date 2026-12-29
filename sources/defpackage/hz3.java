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
public final class hz3 extends dz0 {
    public static hz3 Q1;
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
    public final cz3 K1;
    public po8 L1;
    public View M1;
    public int N1;
    public int O1;
    public final zd3 P1;
    public final dz3 k1;
    public final vzf l1;
    public View m1;
    public final FrameLayout n1;
    public WebChromeClient.CustomViewCallback o1;
    public final View p1;
    public final RadialProgressView q1;
    public final Activity r1;
    public final LinearLayout s1;
    public final TextView t1;
    public final ie u1;
    public final ImageView v1;
    public boolean w1;
    public final int[] x1;
    public bz3 y1;
    public final int z1;

    public hz3(Activity activity, String str, String str2, String str3, String str4, int i, int i2, int i3) {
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
        this.K1 = new cz3(this);
        this.P1 = new zd3(this, (byte) 4);
        this.X = true;
        this.w0 = false;
        this.x0 = false;
        this.J1 = i3;
        if (nu8.B(activity)) {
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
            Point point = nm.q;
            this.z1 = point.x;
            this.A1 = point.y / 2;
        }
        FrameLayout frameLayout = new FrameLayout(activity);
        this.n1 = frameLayout;
        frameLayout.setKeepScreenOn(true);
        frameLayout.setBackgroundColor(-16777216);
        frameLayout.setFitsSystemWindows(true);
        frameLayout.setOnTouchListener(new r52((byte) 5));
        this.c.addView(frameLayout, euh.c(-1.0f, -1));
        frameLayout.setVisibility(4);
        ie ieVar = new ie((byte) 18, activity, this);
        this.u1 = ieVar;
        ieVar.setOnTouchListener(new r52((byte) 6));
        this.Q = ieVar;
        dz3 dz3Var = new dz3(this, activity, activity, (byte) 0);
        this.k1 = dz3Var;
        dz3Var.getSettings().setJavaScriptEnabled(true);
        dz3Var.getSettings().setDomStorageEnabled(true);
        dz3Var.getSettings().setMediaPlaybackRequiresUserGesture(false);
        dz3Var.getSettings().setMixedContentMode(0);
        CookieManager.getInstance().setAcceptThirdPartyCookies(dz3Var, true);
        dz3Var.setWebChromeClient(new aw(this, (byte) 1));
        dz3Var.setWebViewClient(new bw(this, (byte) 1));
        if (z) {
            i4 = 22;
        } else {
            i4 = 0;
        }
        ieVar.addView(dz3Var, euh.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, i4 + 84));
        vzf vzfVar = new vzf(activity, true, new ez3(this));
        this.l1 = vzfVar;
        vzfVar.setVisibility(4);
        if (z) {
            i5 = 22;
        } else {
            i5 = 0;
        }
        ieVar.addView(vzfVar, euh.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, i5 + 74));
        View view = new View(activity);
        this.p1 = view;
        view.setBackgroundColor(-16777216);
        view.setVisibility(4);
        if (z) {
            i6 = 22;
        } else {
            i6 = 0;
        }
        ieVar.addView(view, euh.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, i6 + 84));
        RadialProgressView radialProgressView = new RadialProgressView(activity, null);
        this.q1 = radialProgressView;
        radialProgressView.setVisibility(4);
        if (z) {
            i7 = 22;
        } else {
            i7 = 0;
        }
        ieVar.addView(radialProgressView, euh.d(-2, -2.0f, 17, 0.0f, 0.0f, 0.0f, (i7 + 84) / 2));
        if (z) {
            TextView textView = new TextView(activity);
            f = 18.0f;
            textView.setTextSize(1, 16.0f);
            ane.X(textView, yle.d5, null);
            textView.setText(str2);
            textView.setSingleLine(true);
            textView.setTypeface(nm.o());
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setPadding(nm.M(18.0f), 0, nm.M(18.0f), 0);
            ieVar.addView(textView, euh.d(-1, -2.0f, 83, 0.0f, 0.0f, 0.0f, 77.0f));
        } else {
            f = 18.0f;
        }
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        ane.X(textView2, yle.j5, null);
        textView2.setText(str);
        textView2.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        textView2.setPadding(nm.M(f), 0, nm.M(f), 0);
        ieVar.addView(textView2, euh.d(-1, -2.0f, 83, 0.0f, 0.0f, 0.0f, 57.0f));
        View view2 = new View(activity);
        ane.h(yle.E5, null, view2);
        ieVar.addView(view2, new FrameLayout.LayoutParams(-1, 1, 83));
        ((FrameLayout.LayoutParams) view2.getLayoutParams()).bottomMargin = nm.M(48.0f);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        ane.h(yle.b5, null, frameLayout2);
        ieVar.addView(frameLayout2, euh.e(-1, 48, 83));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        frameLayout2.addView(linearLayout, euh.e(-2, -1, 53));
        TextView textView3 = new TextView(activity);
        textView3.setTextSize(1, 14.0f);
        int i9 = yle.i5;
        ane.X(textView3, i9, null);
        textView3.setGravity(17);
        textView3.setSingleLine(true);
        textView3.setEllipsize(truncateAt);
        int i10 = yle.C5;
        qw9 d0 = yle.d0(yle.v0(null, i10, false), 0, -1);
        wme M = ane.M(i10);
        textView3.setBackground(d0);
        ane.j(textView3, d0, null, M, null);
        textView3.setPadding(nm.M(f), 0, nm.M(f), 0);
        textView3.setText(fj6.M0(2131751964, null).toUpperCase());
        textView3.setTypeface(nm.o());
        frameLayout2.addView(textView3, euh.r(-2, -1, 51));
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final hz3 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b2 = r2;
                hz3 hz3Var = this.b;
                switch (b2) {
                    case 0:
                        hz3Var.dismiss();
                        return;
                    case 1:
                        dz3 dz3Var2 = hz3Var.k1;
                        po8 a = xe3.b().a();
                        if (a != null) {
                            a.b();
                            Objects.requireNonNull(view3);
                            nm.i3(new de(view3, (byte) 2), 300L);
                            return;
                        } else if (hz3Var.q1.getVisibility() != 0) {
                            hz3Var.F0(dz3Var2, hz3Var.z1, hz3Var.A1);
                            if (hz3Var.w1) {
                                dz3Var2.evaluateJavascript("hideControls();", null);
                            }
                            hz3Var.b.setTranslationY(0.0f);
                            hz3Var.C();
                            return;
                        } else {
                            return;
                        }
                    case 2:
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", hz3Var.B1));
                        } catch (Exception e) {
                            ug4.g(e, true);
                        }
                        Activity activity2 = hz3Var.r1;
                        if (activity2 instanceof LaunchActivity) {
                            ((LaunchActivity) activity2).I0(new bs3((byte) 10));
                        }
                        hz3Var.dismiss();
                        return;
                    default:
                        f21.u(hz3Var.r1, hz3Var.B1);
                        hz3Var.dismiss();
                        return;
                }
            }
        });
        LinearLayout linearLayout2 = new LinearLayout(activity);
        this.s1 = linearLayout2;
        linearLayout2.setVisibility(4);
        frameLayout2.addView(linearLayout2, euh.e(-2, -1, 17));
        ImageView imageView = new ImageView(activity);
        this.v1 = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131231283);
        imageView.setContentDescription(fj6.M0(2131754803, null));
        imageView.setEnabled(false);
        imageView.setAlpha(0.5f);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ane.s(imageView, i9, null, mode);
        qw9 d02 = yle.d0(yle.v0(null, i10, false), 0, -1);
        wme M2 = ane.M(i10);
        imageView.setBackground(d02);
        ane.j(imageView, d02, null, M2, null);
        linearLayout2.addView(imageView, euh.d(48, 48.0f, 51, 0.0f, 0.0f, 4.0f, 0.0f));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final hz3 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b2 = r2;
                hz3 hz3Var = this.b;
                switch (b2) {
                    case 0:
                        hz3Var.dismiss();
                        return;
                    case 1:
                        dz3 dz3Var2 = hz3Var.k1;
                        po8 a = xe3.b().a();
                        if (a != null) {
                            a.b();
                            Objects.requireNonNull(view3);
                            nm.i3(new de(view3, (byte) 2), 300L);
                            return;
                        } else if (hz3Var.q1.getVisibility() != 0) {
                            hz3Var.F0(dz3Var2, hz3Var.z1, hz3Var.A1);
                            if (hz3Var.w1) {
                                dz3Var2.evaluateJavascript("hideControls();", null);
                            }
                            hz3Var.b.setTranslationY(0.0f);
                            hz3Var.C();
                            return;
                        } else {
                            return;
                        }
                    case 2:
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", hz3Var.B1));
                        } catch (Exception e) {
                            ug4.g(e, true);
                        }
                        Activity activity2 = hz3Var.r1;
                        if (activity2 instanceof LaunchActivity) {
                            ((LaunchActivity) activity2).I0(new bs3((byte) 10));
                        }
                        hz3Var.dismiss();
                        return;
                    default:
                        f21.u(hz3Var.r1, hz3Var.B1);
                        hz3Var.dismiss();
                        return;
                }
            }
        });
        View.OnClickListener onClickListener = new View.OnClickListener(this) {
            public final hz3 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b2 = r2;
                hz3 hz3Var = this.b;
                switch (b2) {
                    case 0:
                        hz3Var.dismiss();
                        return;
                    case 1:
                        dz3 dz3Var2 = hz3Var.k1;
                        po8 a = xe3.b().a();
                        if (a != null) {
                            a.b();
                            Objects.requireNonNull(view3);
                            nm.i3(new de(view3, (byte) 2), 300L);
                            return;
                        } else if (hz3Var.q1.getVisibility() != 0) {
                            hz3Var.F0(dz3Var2, hz3Var.z1, hz3Var.A1);
                            if (hz3Var.w1) {
                                dz3Var2.evaluateJavascript("hideControls();", null);
                            }
                            hz3Var.b.setTranslationY(0.0f);
                            hz3Var.C();
                            return;
                        } else {
                            return;
                        }
                    case 2:
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", hz3Var.B1));
                        } catch (Exception e) {
                            ug4.g(e, true);
                        }
                        Activity activity2 = hz3Var.r1;
                        if (activity2 instanceof LaunchActivity) {
                            ((LaunchActivity) activity2).I0(new bs3((byte) 10));
                        }
                        hz3Var.dismiss();
                        return;
                    default:
                        f21.u(hz3Var.r1, hz3Var.B1);
                        hz3Var.dismiss();
                        return;
                }
            }
        };
        ImageView imageView2 = new ImageView(activity);
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(2131232118);
        imageView2.setContentDescription(fj6.M0(2131751685, null));
        ane.s(imageView2, i9, null, mode);
        qw9 d03 = yle.d0(yle.v0(null, i10, false), 0, -1);
        wme M3 = ane.M(i10);
        imageView2.setBackground(d03);
        ane.j(imageView2, d03, null, M3, null);
        linearLayout2.addView(imageView2, euh.e(48, 48, 51));
        imageView2.setOnClickListener(onClickListener);
        TextView textView4 = new TextView(activity);
        this.t1 = textView4;
        textView4.setTextSize(1, 14.0f);
        ane.X(textView4, i9, null);
        textView4.setGravity(17);
        textView4.setSingleLine(true);
        textView4.setEllipsize(truncateAt);
        qw9 d04 = yle.d0(yle.v0(null, i10, false), 0, -1);
        wme M4 = ane.M(i10);
        textView4.setBackground(d04);
        ane.j(textView4, d04, null, M4, null);
        textView4.setPadding(nm.M(f), 0, nm.M(f), 0);
        textView4.setText(fj6.M0(2131751690, null).toUpperCase());
        textView4.setTypeface(nm.o());
        linearLayout.addView(textView4, euh.e(-2, -1, 51));
        textView4.setOnClickListener(onClickListener);
        TextView textView5 = new TextView(activity);
        textView5.setTextSize(1, 14.0f);
        ane.X(textView5, i9, null);
        textView5.setGravity(17);
        textView5.setSingleLine(true);
        textView5.setEllipsize(truncateAt);
        qw9 d05 = yle.d0(yle.v0(null, i10, false), 0, -1);
        wme M5 = ane.M(i10);
        textView5.setBackground(d05);
        ane.j(textView5, d05, null, M5, null);
        textView5.setPadding(nm.M(f), 0, nm.M(f), 0);
        textView5.setText(fj6.M0(2131747330, null).toUpperCase());
        textView5.setTypeface(nm.o());
        linearLayout.addView(textView5, euh.e(-2, -1, 51));
        textView5.setOnClickListener(new View.OnClickListener(this) {
            public final hz3 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b2 = r2;
                hz3 hz3Var = this.b;
                switch (b2) {
                    case 0:
                        hz3Var.dismiss();
                        return;
                    case 1:
                        dz3 dz3Var2 = hz3Var.k1;
                        po8 a = xe3.b().a();
                        if (a != null) {
                            a.b();
                            Objects.requireNonNull(view3);
                            nm.i3(new de(view3, (byte) 2), 300L);
                            return;
                        } else if (hz3Var.q1.getVisibility() != 0) {
                            hz3Var.F0(dz3Var2, hz3Var.z1, hz3Var.A1);
                            if (hz3Var.w1) {
                                dz3Var2.evaluateJavascript("hideControls();", null);
                            }
                            hz3Var.b.setTranslationY(0.0f);
                            hz3Var.C();
                            return;
                        } else {
                            return;
                        }
                    case 2:
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", hz3Var.B1));
                        } catch (Exception e) {
                            ug4.g(e, true);
                        }
                        Activity activity2 = hz3Var.r1;
                        if (activity2 instanceof LaunchActivity) {
                            ((LaunchActivity) activity2).I0(new bs3((byte) 10));
                        }
                        hz3Var.dismiss();
                        return;
                    default:
                        f21.u(hz3Var.r1, hz3Var.B1);
                        hz3Var.dismiss();
                        return;
                }
            }
        });
        if (!vzf.a(str4) && !vzf.a(str3)) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            i8 = 0;
        } else {
            i8 = 4;
        }
        vzfVar.setVisibility(i8);
        if (z2) {
            rzf rzfVar = vzfVar.j0;
            rzfVar.setVisibility(4);
            b = 0;
            rzfVar.d(false, false);
            vzfVar.j(true, false);
        } else {
            b = 0;
        }
        this.A0 = new fz3(this, z2);
        this.y1 = new bz3(b, a.b, this);
        String e = vzf.e(str4);
        if (e != null || !z2) {
            radialProgressView.setVisibility(b);
            dz3Var.setVisibility(b);
            linearLayout2.setVisibility(b);
            if (e != null) {
                view.setVisibility(b);
            }
            textView4.setVisibility(4);
            dz3Var.setKeepScreenOn(true);
            vzfVar.setVisibility(4);
            vzfVar.getControlsView().setVisibility(4);
            vzfVar.getTextureView().setVisibility(4);
            if (vzfVar.getTextureImageView() != null) {
                vzfVar.getTextureImageView().setVisibility(4);
            }
            if (e != null && "disabled".equals((String) mk7.w1(this.a).r4.a1.g)) {
                imageView.setVisibility(8);
            }
        }
        boolean canDetectOrientation = this.y1.canDetectOrientation();
        bz3 bz3Var = this.y1;
        if (canDetectOrientation) {
            bz3Var.enable();
        } else {
            bz3Var.disable();
            this.y1 = null;
        }
        Q1 = this;
    }

    public static void E0(e eVar, dc7 dc7Var, zm8 zm8Var, String str, String str2, String str3, String str4, int i, int i2, int i3, boolean z) {
        String str5;
        TLRPC.MessageMedia messageMedia;
        hz3 hz3Var = Q1;
        if (hz3Var != null) {
            hz3Var.A0();
        }
        if (dc7Var != null && (messageMedia = dc7Var.k.media) != null && messageMedia.webpage != null) {
            str5 = vzf.e(str4);
        } else {
            str5 = null;
        }
        if (str5 != null) {
            PhotoViewer.s0().U1(null, eVar, null);
            PhotoViewer.s0().n1(dc7Var, null, null, null, null, null, null, 0, zm8Var, null, 0L, 0L, 0L, true, null, Integer.valueOf(i3));
            return;
        }
        hz3 hz3Var2 = new hz3(eVar.getParentActivity(), str, str2, str3, str4, i, i2, i3);
        hz3Var2.j0 = z;
        hz3Var2.h = z;
        hz3Var2.show();
    }

    @Override
    public final boolean A() {
        if (this.n1.getVisibility() != 0) {
            return true;
        }
        return false;
    }

    public final void A0() {
        dz3 dz3Var = this.k1;
        if (dz3Var != null && dz3Var.getVisibility() == 0) {
            this.u1.removeView(dz3Var);
            dz3Var.stopLoading();
            dz3Var.loadUrl("about:blank");
            dz3Var.destroy();
        }
        po8 po8Var = this.L1;
        if (po8Var != null) {
            this.L1 = null;
            po8Var.b();
        }
        vzf vzfVar = this.l1;
        if (vzfVar != null) {
            vzfVar.b();
        }
        Q1 = null;
        C();
    }

    public final void B0() {
        int i;
        ImageView imageView;
        if (this.k1 != null && D0()) {
            if (this.M1 != this.k1) {
                vzf vzfVar = this.l1;
                if (vzfVar.b0 && (imageView = vzfVar.h0) != null) {
                    imageView.callOnClick();
                    return;
                }
                return;
            }
            if (a.x) {
                try {
                    this.r1.startService(new Intent(a.b, BringAppForegroundService.class));
                } catch (Throwable th) {
                    ug4.g(th, true);
                }
            }
            if (this.w1) {
                this.k1.evaluateJavascript("showControls();", null);
            }
            ViewGroup viewGroup = (ViewGroup) this.k1.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(this.k1);
            }
            ie ieVar = this.u1;
            dz3 dz3Var = this.k1;
            if (this.C1) {
                i = 22;
            } else {
                i = 0;
            }
            ieVar.addView(dz3Var, 0, euh.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, i + 84));
            this.g0 = true;
            show();
            z0();
        }
    }

    @Override
    public final void C() {
        super.C();
        bz3 bz3Var = this.y1;
        if (bz3Var != null) {
            bz3Var.disable();
            this.y1 = null;
        }
    }

    public final ag9 C0(boolean z, float f) {
        po8 po8Var;
        pq4 pq4Var;
        RectF rectF = new RectF();
        if (!z && (po8Var = this.L1) != null && (pq4Var = po8Var.e) != null) {
            pq4Var.g(rectF);
        } else {
            pq4.k(rectF, 1000, Math.round(1000.0f / f));
        }
        ?? obj = new Object();
        obj.a = rectF.left;
        obj.b = rectF.top;
        obj.c = rectF.width();
        obj.d = rectF.height();
        return obj;
    }

    public final boolean D0() {
        po8 po8Var = this.L1;
        if (po8Var != null && po8Var.g()) {
            return true;
        }
        return false;
    }

    public final void F0(View view, int i, int i2) {
        po8 a = xe3.b().a();
        if (a != null) {
            a.b();
        }
        this.M1 = view;
        this.N1 = i;
        this.O1 = i2;
        po8 h = xe3.b().h(this.P1);
        this.L1 = h;
        h.i(this.r1, null, true);
    }

    public final void G0() {
        vzf vzfVar = this.l1;
        View aspectRatioView = vzfVar.getAspectRatioView();
        int[] iArr = this.x1;
        aspectRatioView.getLocationInWindow(iArr);
        iArr[0] = iArr[0] - M();
        if (!vzfVar.f() && !this.H1) {
            TextureView textureView = vzfVar.getTextureView();
            textureView.setTranslationX(iArr[0]);
            textureView.setTranslationY(iArr[1]);
            ImageView textureImageView = vzfVar.getTextureImageView();
            if (textureImageView != null) {
                textureImageView.setTranslationX(iArr[0]);
                textureImageView.setTranslationY(iArr[1]);
            }
        }
        View controlsView = vzfVar.getControlsView();
        if (controlsView.getParent() == this.c) {
            controlsView.setTranslationY(iArr[1]);
        } else {
            controlsView.setTranslationY(0.0f);
        }
    }

    @Override
    public final void X(Configuration configuration) {
        vzf vzfVar = this.l1;
        if (vzfVar.getVisibility() == 0 && vzfVar.x && !vzfVar.f()) {
            int i = configuration.orientation;
            boolean z = vzfVar.a0;
            if (i == 2) {
                if (!z && !z) {
                    vzfVar.a0 = true;
                    vzfVar.m();
                    vzfVar.l(false);
                }
            } else if (z && z) {
                vzfVar.a0 = false;
                vzfVar.m();
                vzfVar.l(false);
            }
        }
    }

    @Override
    public final void Y() {
        int i = this.I1;
        if (i != 0) {
            int i2 = i - 1;
            this.I1 = i2;
            if (i2 == 0) {
                vzf vzfVar = this.l1;
                TextureView textureView = vzfVar.d;
                ImageView imageView = vzfVar.e;
                if (imageView != null) {
                    try {
                        int width = textureView.getWidth();
                        int height = textureView.getHeight();
                        Bitmap.Config config = Bitmap.Config.ARGB_8888;
                        Bitmap a = e13.a(width, height);
                        vzfVar.h = a;
                        vzfVar.n.getBitmap(a);
                    } catch (Throwable th) {
                        Bitmap bitmap = vzfVar.h;
                        if (bitmap != null) {
                            bitmap.recycle();
                            vzfVar.h = null;
                        }
                        ug4.g(th, true);
                    }
                    if (vzfVar.h != null) {
                        imageView.setVisibility(0);
                        imageView.setImageBitmap(vzfVar.h);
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
    public final void b0(float f) {
        G0();
    }

    @Override
    public final boolean e0(View view) {
        if (view == this.l1.getControlsView()) {
            G0();
            return false;
        }
        return false;
    }

    @Override
    public final boolean f0(View view) {
        int M;
        vzf vzfVar = this.l1;
        if (view == vzfVar.getControlsView()) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.width = vzfVar.getMeasuredWidth();
            int measuredHeight = vzfVar.getAspectRatioView().getMeasuredHeight();
            if (vzfVar.a0) {
                M = 0;
            } else {
                M = nm.M(10.0f);
            }
            layoutParams.height = measuredHeight + M;
        }
        return false;
    }

    @Override
    public final boolean z() {
        vzf vzfVar = this.l1;
        if (vzfVar.getVisibility() == 0 && vzfVar.a0) {
            return false;
        }
        return true;
    }

    public final void z0() {
        po8 po8Var = this.L1;
        if (po8Var != null) {
            this.L1 = null;
            po8Var.a(new ao0((byte) 10));
            po8Var.h();
        }
    }
}
