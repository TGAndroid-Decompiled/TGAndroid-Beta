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
public final class o6d extends ViewGroup implements zmc, AudioManager.OnAudioFocusChangeListener {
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
    public final bnc a;
    public boolean a0;
    public final c98 b;
    public final RadialProgressView b0;
    public final ni8 c;
    public final ImageView c0;
    public final TextureView d;
    public final ImageView d0;
    public final ImageView e;
    public final ImageView e0;
    public final ViewGroup f;
    public AnimatorSet f0;
    public final k6d g0;
    public Bitmap h;
    public int h0;
    public int i0;
    public final h6d j0;
    public final aw5 k0;
    public final h6d l0;
    public TextureView n;
    public byte r;
    public boolean s;
    public final l6d w;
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

    public o6d(Activity activity, boolean z, l6d l6dVar) {
        super(activity);
        this.J = true;
        Paint paint = new Paint();
        this.R = paint;
        this.j0 = new h6d(this, (byte) 0);
        this.k0 = new aw5(this, (byte) 6);
        this.l0 = new h6d(this, (byte) 1);
        setWillNotDraw(false);
        this.w = l6dVar;
        paint.setColor(-16777216);
        ni8 ni8Var = new ni8((byte) 1, activity, this);
        this.c = ni8Var;
        addView(ni8Var, j0f.e(-1, -1, 17));
        c98 c98Var = new c98(activity, activity);
        this.b = c98Var;
        final t0c t0cVar = new t0c(this, (byte) 19);
        c98Var.addJavascriptInterface(new Object(t0cVar) {
            public final t0c a;

            {
                this.a = t0cVar;
            }

            @JavascriptInterface
            public void returnResultToJava(String str) {
                o6d o6dVar = (o6d) this.a.b;
                AsyncTask asyncTask = o6dVar.S;
                if (asyncTask != null && !asyncTask.isCancelled()) {
                    AsyncTask asyncTask2 = o6dVar.S;
                    if (asyncTask2 instanceof n6d) {
                        n6d n6dVar = (n6d) asyncTask2;
                        int i = n6d.f;
                        String[] strArr = n6dVar.c;
                        String str2 = strArr[0];
                        String str3 = n6dVar.d;
                        strArr[0] = str2.replace(str3, "/signature/" + str);
                        n6dVar.b.countDown();
                    }
                }
            }
        }, "JavaScriptInterface");
        WebSettings settings = c98Var.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDefaultTextEncodingName("utf-8");
        ViewGroup h = l6dVar.h();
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
            ni8Var.addView(textureView, j0f.e(-1, -1, 17));
        }
        bnc bncVar = new bnc();
        this.a = bncVar;
        bncVar.K = this;
        bncVar.z0(textureView);
        k6d k6dVar = new k6d(this, activity);
        this.g0 = k6dVar;
        if (h != null) {
            h.addView(k6dVar);
        } else {
            addView(k6dVar, j0f.c(-1.0f, -1));
        }
        RadialProgressView radialProgressView = new RadialProgressView(activity, null);
        this.b0 = radialProgressView;
        radialProgressView.setProgressColor(-1);
        addView(radialProgressView, j0f.e(48, 48, 17));
        ImageView imageView2 = new ImageView(activity);
        this.c0 = imageView2;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        k6dVar.addView(imageView2, j0f.d(56, 56.0f, 85, 0.0f, 0.0f, 0.0f, 5.0f));
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final o6d b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                o6d o6dVar = this.b;
                switch (b) {
                    case 0:
                        if (o6dVar.x && !o6dVar.T && !o6dVar.a0 && o6dVar.N) {
                            o6dVar.U = !o6dVar.U;
                            o6dVar.l(true);
                            return;
                        }
                        return;
                    case 1:
                        bnc bncVar2 = o6dVar.a;
                        if (o6dVar.x && o6dVar.y != null) {
                            if (bncVar2.d == null) {
                                o6dVar.i();
                            }
                            if (bncVar2.c0()) {
                                bncVar2.f0();
                            } else {
                                o6dVar.W = false;
                                bncVar2.g0();
                            }
                            o6dVar.n();
                            return;
                        }
                        return;
                    default:
                        ViewGroup viewGroup = o6dVar.f;
                        boolean z2 = o6dVar.J;
                        l6d l6dVar2 = o6dVar.w;
                        k6d k6dVar2 = o6dVar.g0;
                        ni8 ni8Var2 = o6dVar.c;
                        TextureView textureView2 = o6dVar.d;
                        if (textureView2 != null && l6dVar2.i() && !o6dVar.T && !o6dVar.a0 && o6dVar.N) {
                            o6dVar.a0 = true;
                            if (!o6dVar.V) {
                                o6dVar.U = false;
                                l6dVar2.a(true, o6dVar.l0, ni8Var2.getAspectRatio(), z2);
                                return;
                            }
                            ViewGroup viewGroup2 = (ViewGroup) ni8Var2.getParent();
                            if (viewGroup2 != o6dVar) {
                                if (viewGroup2 != null) {
                                    viewGroup2.removeView(ni8Var2);
                                }
                                o6dVar.addView(ni8Var2, 0, j0f.e(-1, -1, 17));
                                ni8Var2.measure(View.MeasureSpec.makeMeasureSpec(o6dVar.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(o6dVar.getMeasuredHeight() - pl.M(10.0f), 1073741824));
                            }
                            Bitmap bitmap = o6dVar.h;
                            if (bitmap != null) {
                                bitmap.recycle();
                                o6dVar.h = null;
                            }
                            o6dVar.T = true;
                            o6dVar.V = false;
                            o6dVar.n();
                            o6dVar.o();
                            o6dVar.k();
                            o6dVar.m();
                            textureView2.setVisibility(4);
                            if (viewGroup != null) {
                                viewGroup.addView(textureView2);
                            } else {
                                ni8Var2.addView(textureView2);
                            }
                            ViewGroup viewGroup3 = (ViewGroup) k6dVar2.getParent();
                            if (viewGroup3 != o6dVar) {
                                if (viewGroup3 != null) {
                                    viewGroup3.removeView(k6dVar2);
                                }
                                if (viewGroup != null) {
                                    viewGroup.addView(k6dVar2);
                                } else {
                                    o6dVar.addView(k6dVar2, 1);
                                }
                            }
                            k6dVar2.d(false, false);
                            l6dVar2.a(false, null, ni8Var2.getAspectRatio(), z2);
                            return;
                        }
                        return;
                }
            }
        });
        ImageView imageView3 = new ImageView(activity);
        this.d0 = imageView3;
        imageView3.setScaleType(scaleType);
        k6dVar.addView(imageView3, j0f.e(48, 48, 17));
        imageView3.setOnClickListener(new View.OnClickListener(this) {
            public final o6d b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                o6d o6dVar = this.b;
                switch (b) {
                    case 0:
                        if (o6dVar.x && !o6dVar.T && !o6dVar.a0 && o6dVar.N) {
                            o6dVar.U = !o6dVar.U;
                            o6dVar.l(true);
                            return;
                        }
                        return;
                    case 1:
                        bnc bncVar2 = o6dVar.a;
                        if (o6dVar.x && o6dVar.y != null) {
                            if (bncVar2.d == null) {
                                o6dVar.i();
                            }
                            if (bncVar2.c0()) {
                                bncVar2.f0();
                            } else {
                                o6dVar.W = false;
                                bncVar2.g0();
                            }
                            o6dVar.n();
                            return;
                        }
                        return;
                    default:
                        ViewGroup viewGroup = o6dVar.f;
                        boolean z2 = o6dVar.J;
                        l6d l6dVar2 = o6dVar.w;
                        k6d k6dVar2 = o6dVar.g0;
                        ni8 ni8Var2 = o6dVar.c;
                        TextureView textureView2 = o6dVar.d;
                        if (textureView2 != null && l6dVar2.i() && !o6dVar.T && !o6dVar.a0 && o6dVar.N) {
                            o6dVar.a0 = true;
                            if (!o6dVar.V) {
                                o6dVar.U = false;
                                l6dVar2.a(true, o6dVar.l0, ni8Var2.getAspectRatio(), z2);
                                return;
                            }
                            ViewGroup viewGroup2 = (ViewGroup) ni8Var2.getParent();
                            if (viewGroup2 != o6dVar) {
                                if (viewGroup2 != null) {
                                    viewGroup2.removeView(ni8Var2);
                                }
                                o6dVar.addView(ni8Var2, 0, j0f.e(-1, -1, 17));
                                ni8Var2.measure(View.MeasureSpec.makeMeasureSpec(o6dVar.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(o6dVar.getMeasuredHeight() - pl.M(10.0f), 1073741824));
                            }
                            Bitmap bitmap = o6dVar.h;
                            if (bitmap != null) {
                                bitmap.recycle();
                                o6dVar.h = null;
                            }
                            o6dVar.T = true;
                            o6dVar.V = false;
                            o6dVar.n();
                            o6dVar.o();
                            o6dVar.k();
                            o6dVar.m();
                            textureView2.setVisibility(4);
                            if (viewGroup != null) {
                                viewGroup.addView(textureView2);
                            } else {
                                ni8Var2.addView(textureView2);
                            }
                            ViewGroup viewGroup3 = (ViewGroup) k6dVar2.getParent();
                            if (viewGroup3 != o6dVar) {
                                if (viewGroup3 != null) {
                                    viewGroup3.removeView(k6dVar2);
                                }
                                if (viewGroup != null) {
                                    viewGroup.addView(k6dVar2);
                                } else {
                                    o6dVar.addView(k6dVar2, 1);
                                }
                            }
                            k6dVar2.d(false, false);
                            l6dVar2.a(false, null, ni8Var2.getAspectRatio(), z2);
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
            k6dVar.addView(imageView4, j0f.e(56, 48, 53));
            imageView4.setOnClickListener(new View.OnClickListener(this) {
                public final o6d b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    o6d o6dVar = this.b;
                    switch (b) {
                        case 0:
                            if (o6dVar.x && !o6dVar.T && !o6dVar.a0 && o6dVar.N) {
                                o6dVar.U = !o6dVar.U;
                                o6dVar.l(true);
                                return;
                            }
                            return;
                        case 1:
                            bnc bncVar2 = o6dVar.a;
                            if (o6dVar.x && o6dVar.y != null) {
                                if (bncVar2.d == null) {
                                    o6dVar.i();
                                }
                                if (bncVar2.c0()) {
                                    bncVar2.f0();
                                } else {
                                    o6dVar.W = false;
                                    bncVar2.g0();
                                }
                                o6dVar.n();
                                return;
                            }
                            return;
                        default:
                            ViewGroup viewGroup = o6dVar.f;
                            boolean z2 = o6dVar.J;
                            l6d l6dVar2 = o6dVar.w;
                            k6d k6dVar2 = o6dVar.g0;
                            ni8 ni8Var2 = o6dVar.c;
                            TextureView textureView2 = o6dVar.d;
                            if (textureView2 != null && l6dVar2.i() && !o6dVar.T && !o6dVar.a0 && o6dVar.N) {
                                o6dVar.a0 = true;
                                if (!o6dVar.V) {
                                    o6dVar.U = false;
                                    l6dVar2.a(true, o6dVar.l0, ni8Var2.getAspectRatio(), z2);
                                    return;
                                }
                                ViewGroup viewGroup2 = (ViewGroup) ni8Var2.getParent();
                                if (viewGroup2 != o6dVar) {
                                    if (viewGroup2 != null) {
                                        viewGroup2.removeView(ni8Var2);
                                    }
                                    o6dVar.addView(ni8Var2, 0, j0f.e(-1, -1, 17));
                                    ni8Var2.measure(View.MeasureSpec.makeMeasureSpec(o6dVar.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(o6dVar.getMeasuredHeight() - pl.M(10.0f), 1073741824));
                                }
                                Bitmap bitmap = o6dVar.h;
                                if (bitmap != null) {
                                    bitmap.recycle();
                                    o6dVar.h = null;
                                }
                                o6dVar.T = true;
                                o6dVar.V = false;
                                o6dVar.n();
                                o6dVar.o();
                                o6dVar.k();
                                o6dVar.m();
                                textureView2.setVisibility(4);
                                if (viewGroup != null) {
                                    viewGroup.addView(textureView2);
                                } else {
                                    ni8Var2.addView(textureView2);
                                }
                                ViewGroup viewGroup3 = (ViewGroup) k6dVar2.getParent();
                                if (viewGroup3 != o6dVar) {
                                    if (viewGroup3 != null) {
                                        viewGroup3.removeView(k6dVar2);
                                    }
                                    if (viewGroup != null) {
                                        viewGroup.addView(k6dVar2);
                                    } else {
                                        o6dVar.addView(k6dVar2, 1);
                                    }
                                }
                                k6dVar2.d(false, false);
                                l6dVar2.a(false, null, ni8Var2.getAspectRatio(), z2);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o6d.a(java.lang.String):boolean");
    }

    public static java.lang.String c(android.os.AsyncTask r9, java.lang.String r10, java.util.HashMap r11, boolean r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o6d.c(android.os.AsyncTask, java.lang.String, java.util.HashMap, boolean):java.lang.String");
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
                ef4.g(e, true);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o6d.g(java.lang.String, org.telegram.tgnet.TLRPC$Photo, java.lang.Object, java.lang.String, boolean):boolean");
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
        k6d k6dVar = this.g0;
        if (k6dVar.getParent() != this) {
            k6dVar.setVisibility(8);
        }
        this.w.e();
    }

    public final void i() {
        String str = this.y;
        if (str != null) {
            String str2 = this.F;
            bnc bncVar = this.a;
            if (str2 != null) {
                bncVar.k0(Uri.parse(str), this.E, Uri.parse(this.F), this.G);
            } else {
                bncVar.i0(Uri.parse(str), this.E);
            }
            bncVar.t0(this.s);
            int i = (bncVar.U() > (-9223372036854775807L) ? 1 : (bncVar.U() == (-9223372036854775807L) ? 0 : -1));
            k6d k6dVar = this.g0;
            if (i != 0) {
                k6dVar.b((int) (bncVar.U() / 1000));
            } else {
                k6dVar.b(0);
            }
            k();
            o();
            m();
            k6dVar.invalidate();
            int i2 = this.P;
            if (i2 != -1) {
                bncVar.p0(i2 * 1000, false);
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
            this.f0.addListener(new qwc(this, (byte) 7));
            this.f0.start();
            return;
        }
        if (z) {
            f = 1.0f;
        }
        radialProgressView.setAlpha(f);
    }

    public final void k() {
        t84 t84Var = this.a.d;
        ImageView imageView = this.c0;
        if (t84Var != null && !this.V) {
            imageView.setVisibility(0);
            if (!this.U) {
                imageView.setImageResource(2131231279);
                imageView.setLayoutParams(j0f.d(56, 56.0f, 85, 0.0f, 0.0f, 0.0f, 5.0f));
                return;
            }
            imageView.setImageResource(2131231456);
            imageView.setLayoutParams(j0f.d(56, 56.0f, 85, 0.0f, 0.0f, 0.0f, 1.0f));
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
        ni8 ni8Var = this.c;
        if (viewGroup2 == null) {
            this.T = true;
            if (!this.U) {
                if (viewGroup2 != null) {
                    viewGroup2.addView(textureView);
                } else {
                    ni8Var.addView(textureView);
                }
            }
            boolean z2 = this.U;
            k6d k6dVar = this.g0;
            if (z2) {
                ViewGroup viewGroup3 = (ViewGroup) k6dVar.getParent();
                if (viewGroup3 != null) {
                    viewGroup3.removeView(k6dVar);
                }
            } else {
                ViewGroup viewGroup4 = (ViewGroup) k6dVar.getParent();
                if (viewGroup4 != this) {
                    if (viewGroup4 != null) {
                        viewGroup4.removeView(k6dVar);
                    }
                    if (viewGroup2 != null) {
                        viewGroup2.addView(k6dVar);
                    } else {
                        addView(k6dVar, 1);
                    }
                }
            }
            TextureView b = this.w.b(this.g0, this.U, ni8Var.getAspectRatio(), ni8Var.getVideoRotation(), z);
            this.n = b;
            b.setVisibility(4);
            if (this.U && this.n != null && (viewGroup = (ViewGroup) textureView.getParent()) != null) {
                viewGroup.removeView(textureView);
            }
            int i = k6d.J;
            k6dVar.a();
            return;
        }
        if (this.U) {
            ViewGroup viewGroup5 = (ViewGroup) ni8Var.getParent();
            if (viewGroup5 != null) {
                viewGroup5.removeView(ni8Var);
            }
        } else {
            ViewGroup viewGroup6 = (ViewGroup) ni8Var.getParent();
            if (viewGroup6 != this) {
                if (viewGroup6 != null) {
                    viewGroup6.removeView(ni8Var);
                }
                addView(ni8Var, 0);
            }
        }
        this.w.b(this.g0, this.U, ni8Var.getAspectRatio(), ni8Var.getVideoRotation(), z);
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
            imageView.setLayoutParams(j0f.e(40, 40, 53));
        } else {
            imageView.setLayoutParams(j0f.e(56, 50, 53));
        }
    }

    public final void n() {
        int i;
        int i2;
        int i3;
        k6d k6dVar = this.g0;
        int i4 = k6d.J;
        k6dVar.a();
        pl.r(this.j0);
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
        pl.f3(this.j0, 500L);
        if (!this.K) {
            this.K = true;
            ((AudioManager) a.b.getSystemService("audio")).requestAudioFocus(this, 3, 1);
        }
    }

    @Override
    public final void onAudioFocusChange(int i) {
        pl.e3(new eqc(this, i, (byte) 7));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - pl.M(10.0f), this.R);
    }

    @Override
    public final void onError(bnc bncVar, Exception exc) {
        ef4.g(exc, true);
        h();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i3 - i;
        ni8 ni8Var = this.c;
        int measuredWidth = (i5 - ni8Var.getMeasuredWidth()) / 2;
        int i6 = i4 - i2;
        int M = ((i6 - pl.M(10.0f)) - ni8Var.getMeasuredHeight()) / 2;
        ni8Var.layout(measuredWidth, M, ni8Var.getMeasuredWidth() + measuredWidth, ni8Var.getMeasuredHeight() + M);
        k6d k6dVar = this.g0;
        if (k6dVar.getParent() == this) {
            k6dVar.layout(0, 0, k6dVar.getMeasuredWidth(), k6dVar.getMeasuredHeight());
        }
        RadialProgressView radialProgressView = this.b0;
        int measuredWidth2 = (i5 - radialProgressView.getMeasuredWidth()) / 2;
        int measuredHeight = (i6 - radialProgressView.getMeasuredHeight()) / 2;
        radialProgressView.layout(measuredWidth2, measuredHeight, radialProgressView.getMeasuredWidth() + measuredWidth2, radialProgressView.getMeasuredHeight() + measuredHeight);
        k6dVar.a.i0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - pl.M(10.0f));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        this.c.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2 - pl.M(10.0f), 1073741824));
        k6d k6dVar = this.g0;
        if (k6dVar.getParent() == this) {
            k6dVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        this.b0.measure(View.MeasureSpec.makeMeasureSpec(pl.M(44.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(44.0f), 1073741824));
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
        k6d k6dVar = this.g0;
        bnc bncVar = this.a;
        if (i != 2) {
            if (bncVar.U() != -9223372036854775807L) {
                k6dVar.b((int) (bncVar.U() / 1000));
            } else {
                k6dVar.b(0);
            }
        }
        l6d l6dVar = this.w;
        if (i != 4 && i != 1 && bncVar.c0()) {
            l6dVar.g(this, true);
        } else {
            l6dVar.g(this, false);
        }
        if (bncVar.c0() && i != 4) {
            n();
        } else if (i == 4) {
            this.W = true;
            bncVar.f0();
            bncVar.p0(0L, false);
            n();
            k6dVar.d(true, true);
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
        ni8 ni8Var = this.c;
        if (ni8Var != null) {
            float f3 = i * f;
            this.h0 = (int) f3;
            this.i0 = i2;
            if (i2 == 0) {
                f2 = 1.0f;
            } else {
                f2 = f3 / i2;
            }
            ni8Var.a(f2, 0);
            if (this.U) {
                this.w.d(f2);
            }
        }
    }

    @Override
    public final void onRenderedFirstFrame(ck ckVar) {
    }

    public final void o() {
    }

    @Override
    public final void onSeekFinished(ck ckVar) {
    }

    @Override
    public final void onSeekStarted(ck ckVar) {
    }
}
