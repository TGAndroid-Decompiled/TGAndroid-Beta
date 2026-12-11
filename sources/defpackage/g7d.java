package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.SurfaceTexture;
import android.media.AudioManager;
import android.net.Uri;
import android.os.AsyncTask;
import android.text.TextUtils;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.JavascriptInterface;
import android.webkit.WebSettings;
import android.widget.ImageView;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.messenger.a;
import org.telegram.ui.Components.RadialProgressView;
public final class g7d extends ViewGroup implements rnc, AudioManager.OnAudioFocusChangeListener {
    public String E;
    public String F;
    public String G;
    public String H;
    public boolean I;
    public final boolean J;
    public boolean K;
    public boolean L;
    public long M;
    public boolean N;
    public float O;
    public int P;
    public boolean Q;
    public final Paint R;
    public AsyncTask S;
    public boolean T;
    public boolean U;
    public boolean V;
    public boolean W;
    public final tnc a;
    public boolean a0;
    public final fa8 b;
    public final RadialProgressView b0;
    public final rj8 c;
    public final ImageView c0;
    public final TextureView d;
    public final ImageView d0;
    public final ImageView e;
    public final ImageView e0;
    public final ViewGroup f;
    public AnimatorSet f0;
    public final c7d g0;
    public Bitmap h;
    public int h0;
    public int i0;
    public final z6d j0;
    public final ix5 k0;
    public final z6d l0;
    public TextureView n;
    public byte r;
    public boolean s;
    public final d7d w;
    public boolean x;
    public String y;
    public static final Pattern m0 = Pattern.compile("(?:youtube(?:-nocookie)?\\.com/(?:[^/\\n\\s]+/\\S+/|(?:v|e(?:mbed)?)/|\\S*?[?&]v=)|youtu\\.be/)([a-zA-Z0-9_-]{11})");
    public static final Pattern n0 = Pattern.compile("https?://(?:(?:www|(player))\\.)?vimeo(pro)?\\.com/(?!(?:channels|album)/[^/?#]+/?(?:$|[?#])|[^/]+/review/|ondemand/)(?:.*?/)?(?:(?:play_redirect_hls|moogaloop\\.swf)\\?clip_id=)?(?:videos?/)?([0-9]+)(?:/[\\da-f]+)?/?(?:[?&].*)?(?:[#].*)?$");
    public static final Pattern o0 = Pattern.compile("(?:coub:|https?://(?:coub\\.com/(?:view|embed|coubs)/|c-cdn\\.coub\\.com/fb-player\\.swf\\?.*\\bcoub(?:ID|id)=))([\\da-z]+)");
    public static final Pattern p0 = Pattern.compile("^https?://(?:www\\.)?aparat\\.com/(?:v/|video/video/embed/videohash/)([a-zA-Z0-9]+)");
    public static final Pattern q0 = Pattern.compile("https?://clips\\.twitch\\.tv/(?:[^/]+/)*([^/?#&]+)");
    public static final Pattern r0 = Pattern.compile("https?://(?:(?:www\\.)?twitch\\.tv/|player\\.twitch\\.tv/\\?.*?\\bchannel=)([^/#?]+)");
    public static final Pattern s0 = Pattern.compile("fileList\\s*=\\s*JSON\\.parse\\('([^']+)'\\)");
    public static final Pattern t0 = Pattern.compile("clipInfo\\s*=\\s*(\\{[^']+\\});");
    public static final Pattern u0 = Pattern.compile("\"sts\"\\s*:\\s*(\\d+)");
    public static final Pattern v0 = Pattern.compile("\"assets\":.+?\"js\":\\s*(\"[^\"]+\")");
    public static final Pattern w0 = Pattern.compile("\\.sig\\|\\|([a-zA-Z0-9$]+)\\(");
    public static final Pattern x0 = Pattern.compile("[\"']signature[\"']\\s*,\\s*([a-zA-Z0-9$]+)\\(");
    public static final Pattern y0 = Pattern.compile("var\\s");
    public static final Pattern z0 = Pattern.compile("return(?:\\s+|$)");
    public static final Pattern A0 = Pattern.compile("[()]");
    public static final Pattern B0 = Pattern.compile(".*?-([a-zA-Z0-9_-]+)(?:/watch_as3|/html5player(?:-new)?|(?:/[a-z]{2}_[A-Z]{2})?/base)?\\.([a-z]+)$");

    public g7d(Activity activity, boolean z, d7d d7dVar) {
        super(activity);
        this.J = true;
        Paint paint = new Paint();
        this.R = paint;
        this.j0 = new z6d(this, (byte) 0);
        this.k0 = new ix5(this, (byte) 6);
        this.l0 = new z6d(this, (byte) 1);
        setWillNotDraw(false);
        this.w = d7dVar;
        paint.setColor(-16777216);
        rj8 rj8Var = new rj8((byte) 1, activity, this);
        this.c = rj8Var;
        addView(rj8Var, b1f.e(-1, -1, 17));
        fa8 fa8Var = new fa8(activity, activity);
        this.b = fa8Var;
        final cyb cybVar = new cyb(this, (byte) 21);
        fa8Var.addJavascriptInterface(new Object(cybVar) {
            public final cyb a;

            {
                this.a = cybVar;
            }

            @JavascriptInterface
            public void returnResultToJava(String str) {
                g7d g7dVar = (g7d) this.a.b;
                AsyncTask asyncTask = g7dVar.S;
                if (asyncTask != null && !asyncTask.isCancelled()) {
                    AsyncTask asyncTask2 = g7dVar.S;
                    if (asyncTask2 instanceof f7d) {
                        f7d f7dVar = (f7d) asyncTask2;
                        int i = f7d.f;
                        String[] strArr = f7dVar.c;
                        String str2 = strArr[0];
                        String str3 = f7dVar.d;
                        strArr[0] = str2.replace(str3, "/signature/" + str);
                        f7dVar.b.countDown();
                    }
                }
            }
        }, "JavaScriptInterface");
        WebSettings settings = fa8Var.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDefaultTextEncodingName("utf-8");
        ViewGroup h = d7dVar.h();
        this.f = h;
        TextureView textureView = new TextureView(activity);
        this.d = textureView;
        textureView.setPivotX(0.0f);
        textureView.setPivotY(0.0f);
        if (h != null) {
            h.addView(textureView);
            ImageView imageView = new ImageView(activity);
            this.e = imageView;
            imageView.setBackgroundColor(-65536);
            imageView.setPivotX(0.0f);
            imageView.setPivotY(0.0f);
            imageView.setVisibility(4);
            h.addView(imageView);
        } else {
            rj8Var.addView(textureView, b1f.e(-1, -1, 17));
        }
        tnc tncVar = new tnc();
        this.a = tncVar;
        tncVar.K = this;
        tncVar.z0(textureView);
        c7d c7dVar = new c7d(this, activity);
        this.g0 = c7dVar;
        if (h != null) {
            h.addView(c7dVar);
        } else {
            addView(c7dVar, b1f.c(-1.0f, -1));
        }
        RadialProgressView radialProgressView = new RadialProgressView(activity, null);
        this.b0 = radialProgressView;
        radialProgressView.setProgressColor(-1);
        addView(radialProgressView, b1f.e(48, 48, 17));
        ImageView imageView2 = new ImageView(activity);
        this.c0 = imageView2;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        c7dVar.addView(imageView2, b1f.d(56, 56.0f, 85, 0.0f, 0.0f, 0.0f, 5.0f));
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final g7d b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                g7d g7dVar = this.b;
                switch (b) {
                    case 0:
                        if (g7dVar.x && !g7dVar.T && !g7dVar.a0 && g7dVar.N) {
                            g7dVar.U = !g7dVar.U;
                            g7dVar.l(true);
                            return;
                        }
                        return;
                    case 1:
                        tnc tncVar2 = g7dVar.a;
                        if (g7dVar.x && g7dVar.y != null) {
                            if (tncVar2.d == null) {
                                g7dVar.i();
                            }
                            if (tncVar2.c0()) {
                                tncVar2.f0();
                            } else {
                                g7dVar.W = false;
                                tncVar2.g0();
                            }
                            g7dVar.n();
                            return;
                        }
                        return;
                    default:
                        ViewGroup viewGroup = g7dVar.f;
                        boolean z2 = g7dVar.J;
                        d7d d7dVar2 = g7dVar.w;
                        c7d c7dVar2 = g7dVar.g0;
                        rj8 rj8Var2 = g7dVar.c;
                        TextureView textureView2 = g7dVar.d;
                        if (textureView2 != null && d7dVar2.i() && !g7dVar.T && !g7dVar.a0 && g7dVar.N) {
                            g7dVar.a0 = true;
                            if (!g7dVar.V) {
                                g7dVar.U = false;
                                d7dVar2.a(true, g7dVar.l0, rj8Var2.getAspectRatio(), z2);
                                return;
                            }
                            ViewGroup viewGroup2 = (ViewGroup) rj8Var2.getParent();
                            if (viewGroup2 != g7dVar) {
                                if (viewGroup2 != null) {
                                    viewGroup2.removeView(rj8Var2);
                                }
                                g7dVar.addView(rj8Var2, 0, b1f.e(-1, -1, 17));
                                rj8Var2.measure(View.MeasureSpec.makeMeasureSpec(g7dVar.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(g7dVar.getMeasuredHeight() - am.M(10.0f), 1073741824));
                            }
                            Bitmap bitmap = g7dVar.h;
                            if (bitmap != null) {
                                bitmap.recycle();
                                g7dVar.h = null;
                            }
                            g7dVar.T = true;
                            g7dVar.V = false;
                            g7dVar.n();
                            g7dVar.o();
                            g7dVar.k();
                            g7dVar.m();
                            textureView2.setVisibility(4);
                            if (viewGroup != null) {
                                viewGroup.addView(textureView2);
                            } else {
                                rj8Var2.addView(textureView2);
                            }
                            ViewGroup viewGroup3 = (ViewGroup) c7dVar2.getParent();
                            if (viewGroup3 != g7dVar) {
                                if (viewGroup3 != null) {
                                    viewGroup3.removeView(c7dVar2);
                                }
                                if (viewGroup != null) {
                                    viewGroup.addView(c7dVar2);
                                } else {
                                    g7dVar.addView(c7dVar2, 1);
                                }
                            }
                            c7dVar2.d(false, false);
                            d7dVar2.a(false, null, rj8Var2.getAspectRatio(), z2);
                            return;
                        }
                        return;
                }
            }
        });
        ImageView imageView3 = new ImageView(activity);
        this.d0 = imageView3;
        imageView3.setScaleType(scaleType);
        c7dVar.addView(imageView3, b1f.e(48, 48, 17));
        imageView3.setOnClickListener(new View.OnClickListener(this) {
            public final g7d b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                g7d g7dVar = this.b;
                switch (b) {
                    case 0:
                        if (g7dVar.x && !g7dVar.T && !g7dVar.a0 && g7dVar.N) {
                            g7dVar.U = !g7dVar.U;
                            g7dVar.l(true);
                            return;
                        }
                        return;
                    case 1:
                        tnc tncVar2 = g7dVar.a;
                        if (g7dVar.x && g7dVar.y != null) {
                            if (tncVar2.d == null) {
                                g7dVar.i();
                            }
                            if (tncVar2.c0()) {
                                tncVar2.f0();
                            } else {
                                g7dVar.W = false;
                                tncVar2.g0();
                            }
                            g7dVar.n();
                            return;
                        }
                        return;
                    default:
                        ViewGroup viewGroup = g7dVar.f;
                        boolean z2 = g7dVar.J;
                        d7d d7dVar2 = g7dVar.w;
                        c7d c7dVar2 = g7dVar.g0;
                        rj8 rj8Var2 = g7dVar.c;
                        TextureView textureView2 = g7dVar.d;
                        if (textureView2 != null && d7dVar2.i() && !g7dVar.T && !g7dVar.a0 && g7dVar.N) {
                            g7dVar.a0 = true;
                            if (!g7dVar.V) {
                                g7dVar.U = false;
                                d7dVar2.a(true, g7dVar.l0, rj8Var2.getAspectRatio(), z2);
                                return;
                            }
                            ViewGroup viewGroup2 = (ViewGroup) rj8Var2.getParent();
                            if (viewGroup2 != g7dVar) {
                                if (viewGroup2 != null) {
                                    viewGroup2.removeView(rj8Var2);
                                }
                                g7dVar.addView(rj8Var2, 0, b1f.e(-1, -1, 17));
                                rj8Var2.measure(View.MeasureSpec.makeMeasureSpec(g7dVar.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(g7dVar.getMeasuredHeight() - am.M(10.0f), 1073741824));
                            }
                            Bitmap bitmap = g7dVar.h;
                            if (bitmap != null) {
                                bitmap.recycle();
                                g7dVar.h = null;
                            }
                            g7dVar.T = true;
                            g7dVar.V = false;
                            g7dVar.n();
                            g7dVar.o();
                            g7dVar.k();
                            g7dVar.m();
                            textureView2.setVisibility(4);
                            if (viewGroup != null) {
                                viewGroup.addView(textureView2);
                            } else {
                                rj8Var2.addView(textureView2);
                            }
                            ViewGroup viewGroup3 = (ViewGroup) c7dVar2.getParent();
                            if (viewGroup3 != g7dVar) {
                                if (viewGroup3 != null) {
                                    viewGroup3.removeView(c7dVar2);
                                }
                                if (viewGroup != null) {
                                    viewGroup.addView(c7dVar2);
                                } else {
                                    g7dVar.addView(c7dVar2, 1);
                                }
                            }
                            c7dVar2.d(false, false);
                            d7dVar2.a(false, null, rj8Var2.getAspectRatio(), z2);
                            return;
                        }
                        return;
                }
            }
        });
        if (z) {
            ImageView imageView4 = new ImageView(activity);
            this.e0 = imageView4;
            imageView4.setScaleType(scaleType);
            c7dVar.addView(imageView4, b1f.e(56, 48, 53));
            imageView4.setOnClickListener(new View.OnClickListener(this) {
                public final g7d b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    g7d g7dVar = this.b;
                    switch (b) {
                        case 0:
                            if (g7dVar.x && !g7dVar.T && !g7dVar.a0 && g7dVar.N) {
                                g7dVar.U = !g7dVar.U;
                                g7dVar.l(true);
                                return;
                            }
                            return;
                        case 1:
                            tnc tncVar2 = g7dVar.a;
                            if (g7dVar.x && g7dVar.y != null) {
                                if (tncVar2.d == null) {
                                    g7dVar.i();
                                }
                                if (tncVar2.c0()) {
                                    tncVar2.f0();
                                } else {
                                    g7dVar.W = false;
                                    tncVar2.g0();
                                }
                                g7dVar.n();
                                return;
                            }
                            return;
                        default:
                            ViewGroup viewGroup = g7dVar.f;
                            boolean z2 = g7dVar.J;
                            d7d d7dVar2 = g7dVar.w;
                            c7d c7dVar2 = g7dVar.g0;
                            rj8 rj8Var2 = g7dVar.c;
                            TextureView textureView2 = g7dVar.d;
                            if (textureView2 != null && d7dVar2.i() && !g7dVar.T && !g7dVar.a0 && g7dVar.N) {
                                g7dVar.a0 = true;
                                if (!g7dVar.V) {
                                    g7dVar.U = false;
                                    d7dVar2.a(true, g7dVar.l0, rj8Var2.getAspectRatio(), z2);
                                    return;
                                }
                                ViewGroup viewGroup2 = (ViewGroup) rj8Var2.getParent();
                                if (viewGroup2 != g7dVar) {
                                    if (viewGroup2 != null) {
                                        viewGroup2.removeView(rj8Var2);
                                    }
                                    g7dVar.addView(rj8Var2, 0, b1f.e(-1, -1, 17));
                                    rj8Var2.measure(View.MeasureSpec.makeMeasureSpec(g7dVar.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(g7dVar.getMeasuredHeight() - am.M(10.0f), 1073741824));
                                }
                                Bitmap bitmap = g7dVar.h;
                                if (bitmap != null) {
                                    bitmap.recycle();
                                    g7dVar.h = null;
                                }
                                g7dVar.T = true;
                                g7dVar.V = false;
                                g7dVar.n();
                                g7dVar.o();
                                g7dVar.k();
                                g7dVar.m();
                                textureView2.setVisibility(4);
                                if (viewGroup != null) {
                                    viewGroup.addView(textureView2);
                                } else {
                                    rj8Var2.addView(textureView2);
                                }
                                ViewGroup viewGroup3 = (ViewGroup) c7dVar2.getParent();
                                if (viewGroup3 != g7dVar) {
                                    if (viewGroup3 != null) {
                                        viewGroup3.removeView(c7dVar2);
                                    }
                                    if (viewGroup != null) {
                                        viewGroup.addView(c7dVar2);
                                    } else {
                                        g7dVar.addView(c7dVar2, 1);
                                    }
                                }
                                c7dVar2.d(false, false);
                                d7dVar2.a(false, null, rj8Var2.getAspectRatio(), z2);
                                return;
                            }
                            return;
                    }
                }
            });
        }
        n();
        k();
        m();
        o();
    }

    public static boolean a(java.lang.String r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g7d.a(java.lang.String):boolean");
    }

    public static java.lang.String c(android.os.AsyncTask r9, java.lang.String r10, java.util.HashMap r11, boolean r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g7d.c(android.os.AsyncTask, java.lang.String, java.util.HashMap, boolean):java.lang.String");
    }

    public static String d(String str) {
        String str2;
        if (!TextUtils.isEmpty(str)) {
            try {
                Matcher matcher = o0.matcher(str);
                if (matcher.find()) {
                    str2 = matcher.group(1);
                } else {
                    str2 = null;
                }
                if (str2 != null) {
                    return str2;
                }
            } catch (Exception e) {
                lf4.g(e, true);
                return null;
            }
        }
        return null;
    }

    public static String e(String str) {
        if (str == null) {
            return null;
        }
        Matcher matcher = m0.matcher(str);
        if (!matcher.find()) {
            return null;
        }
        return matcher.group(1);
    }

    private View getControlView() {
        return this.g0;
    }

    private View getProgressView() {
        return this.b0;
    }

    public final void b() {
        this.a.l0();
        AsyncTask asyncTask = this.S;
        if (asyncTask != null) {
            asyncTask.cancel(true);
            this.S = null;
        }
        this.b.stopLoading();
    }

    public final boolean f() {
        if (!this.V && !this.a0) {
            return false;
        }
        return true;
    }

    public final boolean g(java.lang.String r28, org.telegram.tgnet.TLRPC.Photo r29, java.lang.Object r30, java.lang.String r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g7d.g(java.lang.String, org.telegram.tgnet.TLRPC$Photo, java.lang.Object, java.lang.String, boolean):boolean");
    }

    public View getAspectRatioView() {
        return this.c;
    }

    public View getControlsView() {
        return this.g0;
    }

    public ImageView getTextureImageView() {
        return this.e;
    }

    public TextureView getTextureView() {
        return this.d;
    }

    public String getYoutubeId() {
        return this.H;
    }

    public final void h() {
        c7d c7dVar = this.g0;
        if (c7dVar.getParent() != this) {
            c7dVar.setVisibility(8);
        }
        this.w.e();
    }

    public final void i() {
        String str = this.y;
        if (str != null) {
            String str2 = this.F;
            tnc tncVar = this.a;
            if (str2 != null) {
                tncVar.k0(Uri.parse(str), this.E, Uri.parse(this.F), this.G);
            } else {
                tncVar.i0(Uri.parse(str), this.E);
            }
            tncVar.t0(this.s);
            int i = (tncVar.U() > (-9223372036854775807L) ? 1 : (tncVar.U() == (-9223372036854775807L) ? 0 : -1));
            c7d c7dVar = this.g0;
            if (i != 0) {
                c7dVar.b((int) (tncVar.U() / 1000));
            } else {
                c7dVar.b(0);
            }
            k();
            o();
            m();
            c7dVar.invalidate();
            int i2 = this.P;
            if (i2 != -1) {
                tncVar.p0(i2 * 1000, false);
            }
        }
    }

    public final void j(boolean z, boolean z2) {
        float f = 0.0f;
        RadialProgressView radialProgressView = this.b0;
        if (z2) {
            AnimatorSet animatorSet = this.f0;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.f0 = animatorSet2;
            if (z) {
                f = 1.0f;
            }
            animatorSet2.playTogether(ObjectAnimator.ofFloat(radialProgressView, "alpha", f));
            this.f0.setDuration(150L);
            this.f0.addListener(new ivc(this, (byte) 8));
            this.f0.start();
            return;
        }
        if (z) {
            f = 1.0f;
        }
        radialProgressView.setAlpha(f);
    }

    public final void k() {
        a94 a94Var = this.a.d;
        ImageView imageView = this.c0;
        if (a94Var != null && !this.V) {
            imageView.setVisibility(0);
            if (!this.U) {
                imageView.setImageResource(2131231279);
                imageView.setLayoutParams(b1f.d(56, 56.0f, 85, 0.0f, 0.0f, 0.0f, 5.0f));
                return;
            }
            imageView.setImageResource(2131231456);
            imageView.setLayoutParams(b1f.d(56, 56.0f, 85, 0.0f, 0.0f, 0.0f, 1.0f));
            return;
        }
        imageView.setVisibility(8);
    }

    public final void l(boolean z) {
        ViewGroup viewGroup;
        TextureView textureView = this.d;
        if (textureView == null) {
            return;
        }
        k();
        ViewGroup viewGroup2 = this.f;
        rj8 rj8Var = this.c;
        if (viewGroup2 == null) {
            this.T = true;
            if (!this.U) {
                if (viewGroup2 != null) {
                    viewGroup2.addView(textureView);
                } else {
                    rj8Var.addView(textureView);
                }
            }
            boolean z2 = this.U;
            c7d c7dVar = this.g0;
            if (z2) {
                ViewGroup viewGroup3 = (ViewGroup) c7dVar.getParent();
                if (viewGroup3 != null) {
                    viewGroup3.removeView(c7dVar);
                }
            } else {
                ViewGroup viewGroup4 = (ViewGroup) c7dVar.getParent();
                if (viewGroup4 != this) {
                    if (viewGroup4 != null) {
                        viewGroup4.removeView(c7dVar);
                    }
                    if (viewGroup2 != null) {
                        viewGroup2.addView(c7dVar);
                    } else {
                        addView(c7dVar, 1);
                    }
                }
            }
            TextureView b = this.w.b(this.g0, this.U, rj8Var.getAspectRatio(), rj8Var.getVideoRotation(), z);
            this.n = b;
            b.setVisibility(4);
            if (this.U && this.n != null && (viewGroup = (ViewGroup) textureView.getParent()) != null) {
                viewGroup.removeView(textureView);
            }
            int i = c7d.J;
            c7dVar.a();
            return;
        }
        if (this.U) {
            ViewGroup viewGroup5 = (ViewGroup) rj8Var.getParent();
            if (viewGroup5 != null) {
                viewGroup5.removeView(rj8Var);
            }
        } else {
            ViewGroup viewGroup6 = (ViewGroup) rj8Var.getParent();
            if (viewGroup6 != this) {
                if (viewGroup6 != null) {
                    viewGroup6.removeView(rj8Var);
                }
                addView(rj8Var, 0);
            }
        }
        this.w.b(this.g0, this.U, rj8Var.getAspectRatio(), rj8Var.getVideoRotation(), z);
    }

    public final void m() {
        int i;
        int i2;
        ImageView imageView = this.e0;
        if (imageView == null) {
            return;
        }
        if (this.V) {
            i = 2131231280;
        } else {
            i = 2131231457;
        }
        imageView.setImageResource(i);
        if (this.a.d != null) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        imageView.setVisibility(i2);
        if (this.V) {
            imageView.setLayoutParams(b1f.e(40, 40, 53));
        } else {
            imageView.setLayoutParams(b1f.e(56, 50, 53));
        }
    }

    public final void n() {
        int i;
        int i2;
        int i3;
        c7d c7dVar = this.g0;
        int i4 = c7d.J;
        c7dVar.a();
        am.r(this.j0);
        if (!this.a.c0()) {
            boolean z = this.W;
            ImageView imageView = this.d0;
            boolean z2 = this.V;
            if (z) {
                if (z2) {
                    i3 = 2131231258;
                } else {
                    i3 = 2131231257;
                }
                imageView.setImageResource(i3);
                return;
            }
            if (z2) {
                i2 = 2131231462;
            } else {
                i2 = 2131231460;
            }
            imageView.setImageResource(i2);
            return;
        }
        ImageView imageView2 = this.d0;
        if (this.V) {
            i = 2131231459;
        } else {
            i = 2131231458;
        }
        imageView2.setImageResource(i);
        am.g3(this.j0, 500L);
        if (!this.K) {
            this.K = true;
            ((AudioManager) a.b.getSystemService("audio")).requestAudioFocus(this, 3, 1);
        }
    }

    @Override
    public final void onAudioFocusChange(int i) {
        am.f3(new okc(this, i, (byte) 8));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - am.M(10.0f), this.R);
    }

    @Override
    public final void onError(tnc tncVar, Exception exc) {
        lf4.g(exc, true);
        h();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i3 - i;
        rj8 rj8Var = this.c;
        int measuredWidth = (i5 - rj8Var.getMeasuredWidth()) / 2;
        int i6 = i4 - i2;
        int M = ((i6 - am.M(10.0f)) - rj8Var.getMeasuredHeight()) / 2;
        rj8Var.layout(measuredWidth, M, rj8Var.getMeasuredWidth() + measuredWidth, rj8Var.getMeasuredHeight() + M);
        c7d c7dVar = this.g0;
        if (c7dVar.getParent() == this) {
            c7dVar.layout(0, 0, c7dVar.getMeasuredWidth(), c7dVar.getMeasuredHeight());
        }
        RadialProgressView radialProgressView = this.b0;
        int measuredWidth2 = (i5 - radialProgressView.getMeasuredWidth()) / 2;
        int measuredHeight = (i6 - radialProgressView.getMeasuredHeight()) / 2;
        radialProgressView.layout(measuredWidth2, measuredHeight, radialProgressView.getMeasuredWidth() + measuredWidth2, radialProgressView.getMeasuredHeight() + measuredHeight);
        c7dVar.a.i0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - am.M(10.0f));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        this.c.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2 - am.M(10.0f), 1073741824));
        c7d c7dVar = this.g0;
        if (c7dVar.getParent() == this) {
            c7dVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        this.b0.measure(View.MeasureSpec.makeMeasureSpec(am.M(44.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(am.M(44.0f), 1073741824));
        setMeasuredDimension(size, size2);
    }

    @Override
    public final void onRenderedFirstFrame() {
        this.N = true;
        this.M = System.currentTimeMillis();
        this.g0.invalidate();
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        c7d c7dVar = this.g0;
        tnc tncVar = this.a;
        if (i != 2) {
            if (tncVar.U() != -9223372036854775807L) {
                c7dVar.b((int) (tncVar.U() / 1000));
            } else {
                c7dVar.b(0);
            }
        }
        d7d d7dVar = this.w;
        if (i != 4 && i != 1 && tncVar.c0()) {
            d7dVar.g(this, true);
        } else {
            d7dVar.g(this, false);
        }
        if (tncVar.c0() && i != 4) {
            n();
        } else if (i == 4) {
            this.W = true;
            tncVar.f0();
            tncVar.p0(0L, false);
            n();
            c7dVar.d(true, true);
        }
    }

    @Override
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        if (this.T) {
            this.T = false;
            if (this.U || this.V) {
                if (this.V) {
                    this.r = (byte) 1;
                }
                this.n.setSurfaceTexture(surfaceTexture);
                this.n.setSurfaceTextureListener(this.k0);
                this.n.setVisibility(0);
                return true;
            }
        }
        return false;
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        if (this.r == 2) {
            ImageView imageView = this.e;
            if (imageView != null) {
                imageView.setVisibility(4);
                imageView.setImageDrawable(null);
                Bitmap bitmap = this.h;
                if (bitmap != null) {
                    bitmap.recycle();
                    this.h = null;
                }
            }
            this.a0 = false;
            int i = this.h0;
            int i2 = this.i0;
            this.c.getVideoRotation();
            this.w.f(this.g0, false, i, i2, this.J);
            this.r = (byte) 0;
        }
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        float f2;
        rj8 rj8Var = this.c;
        if (rj8Var != null) {
            float f3 = i * f;
            this.h0 = (int) f3;
            this.i0 = i2;
            if (i2 == 0) {
                f2 = 1.0f;
            } else {
                f2 = f3 / i2;
            }
            rj8Var.a(f2, 0);
            if (this.U) {
                this.w.d(f2);
            }
        }
    }

    @Override
    public final void onRenderedFirstFrame(nk nkVar) {
    }

    public final void o() {
    }

    @Override
    public final void onSeekFinished(nk nkVar) {
    }

    @Override
    public final void onSeekStarted(nk nkVar) {
    }
}
