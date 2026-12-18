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
public final class vjd extends ViewGroup implements zzc, AudioManager.OnAudioFocusChangeListener {
    public String H;
    public String I;
    public String J;
    public String K;
    public boolean L;
    public final boolean M;
    public boolean N;
    public boolean O;
    public long P;
    public boolean Q;
    public float R;
    public int S;
    public boolean T;
    public final Paint U;
    public AsyncTask V;
    public boolean W;
    public final b0d a;
    public boolean a0;
    public final ei8 b;
    public boolean b0;
    public final nr8 c;
    public boolean c0;
    public final TextureView d;
    public boolean d0;
    public final ImageView e;
    public final RadialProgressView e0;
    public final ViewGroup f;
    public final ImageView f0;
    public final ImageView g0;
    public Bitmap h;
    public final ImageView h0;
    public AnimatorSet i0;
    public final rjd j0;
    public int k0;
    public int l0;
    public final ojd m0;
    public TextureView n;
    public final m36 n0;
    public final ojd o0;
    public byte r;
    public boolean s;
    public final sjd w;
    public boolean x;
    public String y;
    public static final Pattern p0 = Pattern.compile("(?:youtube(?:-nocookie)?\\.com/(?:[^/\\n\\s]+/\\S+/|(?:v|e(?:mbed)?)/|\\S*?[?&]v=)|youtu\\.be/)([a-zA-Z0-9_-]{11})");
    public static final Pattern q0 = Pattern.compile("https?://(?:(?:www|(player))\\.)?vimeo(pro)?\\.com/(?!(?:channels|album)/[^/?#]+/?(?:$|[?#])|[^/]+/review/|ondemand/)(?:.*?/)?(?:(?:play_redirect_hls|moogaloop\\.swf)\\?clip_id=)?(?:videos?/)?([0-9]+)(?:/[\\da-f]+)?/?(?:[?&].*)?(?:[#].*)?$");
    public static final Pattern r0 = Pattern.compile("(?:coub:|https?://(?:coub\\.com/(?:view|embed|coubs)/|c-cdn\\.coub\\.com/fb-player\\.swf\\?.*\\bcoub(?:ID|id)=))([\\da-z]+)");
    public static final Pattern s0 = Pattern.compile("^https?://(?:www\\.)?aparat\\.com/(?:v/|video/video/embed/videohash/)([a-zA-Z0-9]+)");
    public static final Pattern t0 = Pattern.compile("https?://clips\\.twitch\\.tv/(?:[^/]+/)*([^/?#&]+)");
    public static final Pattern u0 = Pattern.compile("https?://(?:(?:www\\.)?twitch\\.tv/|player\\.twitch\\.tv/\\?.*?\\bchannel=)([^/#?]+)");
    public static final Pattern v0 = Pattern.compile("fileList\\s*=\\s*JSON\\.parse\\('([^']+)'\\)");
    public static final Pattern w0 = Pattern.compile("clipInfo\\s*=\\s*(\\{[^']+\\});");
    public static final Pattern x0 = Pattern.compile("\"sts\"\\s*:\\s*(\\d+)");
    public static final Pattern y0 = Pattern.compile("\"assets\":.+?\"js\":\\s*(\"[^\"]+\")");
    public static final Pattern z0 = Pattern.compile("\\.sig\\|\\|([a-zA-Z0-9$]+)\\(");
    public static final Pattern A0 = Pattern.compile("[\"']signature[\"']\\s*,\\s*([a-zA-Z0-9$]+)\\(");
    public static final Pattern B0 = Pattern.compile("var\\s");
    public static final Pattern C0 = Pattern.compile("return(?:\\s+|$)");
    public static final Pattern D0 = Pattern.compile("[()]");
    public static final Pattern E0 = Pattern.compile(".*?-([a-zA-Z0-9_-]+)(?:/watch_as3|/html5player(?:-new)?|(?:/[a-z]{2}_[A-Z]{2})?/base)?\\.([a-z]+)$");

    public vjd(Activity activity, boolean z, sjd sjdVar) {
        super(activity);
        this.M = true;
        Paint paint = new Paint();
        this.U = paint;
        this.m0 = new ojd(this, (byte) 0);
        this.n0 = new m36(this, (byte) 6);
        this.o0 = new ojd(this, (byte) 1);
        setWillNotDraw(false);
        this.w = sjdVar;
        paint.setColor(-16777216);
        nr8 nr8Var = new nr8((byte) 1, activity, this);
        this.c = nr8Var;
        addView(nr8Var, zdf.e(-1, -1, 17));
        ei8 ei8Var = new ei8(activity, activity);
        this.b = ei8Var;
        final t6c t6cVar = new t6c(this, (byte) 26);
        ei8Var.addJavascriptInterface(new Object(t6cVar) {
            public final t6c a;

            {
                this.a = t6cVar;
            }

            @JavascriptInterface
            public void returnResultToJava(String str) {
                vjd vjdVar = (vjd) this.a.b;
                AsyncTask asyncTask = vjdVar.V;
                if (asyncTask != null && !asyncTask.isCancelled()) {
                    AsyncTask asyncTask2 = vjdVar.V;
                    if (asyncTask2 instanceof ujd) {
                        ujd ujdVar = (ujd) asyncTask2;
                        int i = ujd.f;
                        String[] strArr = ujdVar.c;
                        String str2 = strArr[0];
                        String str3 = ujdVar.d;
                        strArr[0] = str2.replace(str3, "/signature/" + str);
                        ujdVar.b.countDown();
                    }
                }
            }
        }, "JavaScriptInterface");
        WebSettings settings = ei8Var.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDefaultTextEncodingName("utf-8");
        ViewGroup h = sjdVar.h();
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
            nr8Var.addView(textureView, zdf.e(-1, -1, 17));
        }
        b0d b0dVar = new b0d();
        this.a = b0dVar;
        b0dVar.N = this;
        b0dVar.z0(textureView);
        rjd rjdVar = new rjd(this, activity);
        this.j0 = rjdVar;
        if (h != null) {
            h.addView(rjdVar);
        } else {
            addView(rjdVar, zdf.c(-1.0f, -1));
        }
        RadialProgressView radialProgressView = new RadialProgressView(activity, null);
        this.e0 = radialProgressView;
        radialProgressView.setProgressColor(-1);
        addView(radialProgressView, zdf.e(48, 48, 17));
        ImageView imageView2 = new ImageView(activity);
        this.f0 = imageView2;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        rjdVar.addView(imageView2, zdf.d(56, 56.0f, 85, 0.0f, 0.0f, 0.0f, 5.0f));
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final vjd b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                vjd vjdVar = this.b;
                switch (b) {
                    case 0:
                        if (vjdVar.x && !vjdVar.W && !vjdVar.d0 && vjdVar.Q) {
                            vjdVar.a0 = !vjdVar.a0;
                            vjdVar.l(true);
                            return;
                        }
                        return;
                    case 1:
                        b0d b0dVar2 = vjdVar.a;
                        if (vjdVar.x && vjdVar.y != null) {
                            if (b0dVar2.d == null) {
                                vjdVar.i();
                            }
                            if (b0dVar2.c0()) {
                                b0dVar2.f0();
                            } else {
                                vjdVar.c0 = false;
                                b0dVar2.g0();
                            }
                            vjdVar.n();
                            return;
                        }
                        return;
                    default:
                        ViewGroup viewGroup = vjdVar.f;
                        boolean z2 = vjdVar.M;
                        sjd sjdVar2 = vjdVar.w;
                        rjd rjdVar2 = vjdVar.j0;
                        nr8 nr8Var2 = vjdVar.c;
                        TextureView textureView2 = vjdVar.d;
                        if (textureView2 != null && sjdVar2.i() && !vjdVar.W && !vjdVar.d0 && vjdVar.Q) {
                            vjdVar.d0 = true;
                            if (!vjdVar.b0) {
                                vjdVar.a0 = false;
                                sjdVar2.a(true, vjdVar.o0, nr8Var2.getAspectRatio(), z2);
                                return;
                            }
                            ViewGroup viewGroup2 = (ViewGroup) nr8Var2.getParent();
                            if (viewGroup2 != vjdVar) {
                                if (viewGroup2 != null) {
                                    viewGroup2.removeView(nr8Var2);
                                }
                                vjdVar.addView(nr8Var2, 0, zdf.e(-1, -1, 17));
                                nr8Var2.measure(View.MeasureSpec.makeMeasureSpec(vjdVar.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(vjdVar.getMeasuredHeight() - cm.M(10.0f), 1073741824));
                            }
                            Bitmap bitmap = vjdVar.h;
                            if (bitmap != null) {
                                bitmap.recycle();
                                vjdVar.h = null;
                            }
                            vjdVar.W = true;
                            vjdVar.b0 = false;
                            vjdVar.n();
                            vjdVar.o();
                            vjdVar.k();
                            vjdVar.m();
                            textureView2.setVisibility(4);
                            if (viewGroup != null) {
                                viewGroup.addView(textureView2);
                            } else {
                                nr8Var2.addView(textureView2);
                            }
                            ViewGroup viewGroup3 = (ViewGroup) rjdVar2.getParent();
                            if (viewGroup3 != vjdVar) {
                                if (viewGroup3 != null) {
                                    viewGroup3.removeView(rjdVar2);
                                }
                                if (viewGroup != null) {
                                    viewGroup.addView(rjdVar2);
                                } else {
                                    vjdVar.addView(rjdVar2, 1);
                                }
                            }
                            rjdVar2.d(false, false);
                            sjdVar2.a(false, null, nr8Var2.getAspectRatio(), z2);
                            return;
                        }
                        return;
                }
            }
        });
        ImageView imageView3 = new ImageView(activity);
        this.g0 = imageView3;
        imageView3.setScaleType(scaleType);
        rjdVar.addView(imageView3, zdf.e(48, 48, 17));
        imageView3.setOnClickListener(new View.OnClickListener(this) {
            public final vjd b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                vjd vjdVar = this.b;
                switch (b) {
                    case 0:
                        if (vjdVar.x && !vjdVar.W && !vjdVar.d0 && vjdVar.Q) {
                            vjdVar.a0 = !vjdVar.a0;
                            vjdVar.l(true);
                            return;
                        }
                        return;
                    case 1:
                        b0d b0dVar2 = vjdVar.a;
                        if (vjdVar.x && vjdVar.y != null) {
                            if (b0dVar2.d == null) {
                                vjdVar.i();
                            }
                            if (b0dVar2.c0()) {
                                b0dVar2.f0();
                            } else {
                                vjdVar.c0 = false;
                                b0dVar2.g0();
                            }
                            vjdVar.n();
                            return;
                        }
                        return;
                    default:
                        ViewGroup viewGroup = vjdVar.f;
                        boolean z2 = vjdVar.M;
                        sjd sjdVar2 = vjdVar.w;
                        rjd rjdVar2 = vjdVar.j0;
                        nr8 nr8Var2 = vjdVar.c;
                        TextureView textureView2 = vjdVar.d;
                        if (textureView2 != null && sjdVar2.i() && !vjdVar.W && !vjdVar.d0 && vjdVar.Q) {
                            vjdVar.d0 = true;
                            if (!vjdVar.b0) {
                                vjdVar.a0 = false;
                                sjdVar2.a(true, vjdVar.o0, nr8Var2.getAspectRatio(), z2);
                                return;
                            }
                            ViewGroup viewGroup2 = (ViewGroup) nr8Var2.getParent();
                            if (viewGroup2 != vjdVar) {
                                if (viewGroup2 != null) {
                                    viewGroup2.removeView(nr8Var2);
                                }
                                vjdVar.addView(nr8Var2, 0, zdf.e(-1, -1, 17));
                                nr8Var2.measure(View.MeasureSpec.makeMeasureSpec(vjdVar.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(vjdVar.getMeasuredHeight() - cm.M(10.0f), 1073741824));
                            }
                            Bitmap bitmap = vjdVar.h;
                            if (bitmap != null) {
                                bitmap.recycle();
                                vjdVar.h = null;
                            }
                            vjdVar.W = true;
                            vjdVar.b0 = false;
                            vjdVar.n();
                            vjdVar.o();
                            vjdVar.k();
                            vjdVar.m();
                            textureView2.setVisibility(4);
                            if (viewGroup != null) {
                                viewGroup.addView(textureView2);
                            } else {
                                nr8Var2.addView(textureView2);
                            }
                            ViewGroup viewGroup3 = (ViewGroup) rjdVar2.getParent();
                            if (viewGroup3 != vjdVar) {
                                if (viewGroup3 != null) {
                                    viewGroup3.removeView(rjdVar2);
                                }
                                if (viewGroup != null) {
                                    viewGroup.addView(rjdVar2);
                                } else {
                                    vjdVar.addView(rjdVar2, 1);
                                }
                            }
                            rjdVar2.d(false, false);
                            sjdVar2.a(false, null, nr8Var2.getAspectRatio(), z2);
                            return;
                        }
                        return;
                }
            }
        });
        if (z) {
            ImageView imageView4 = new ImageView(activity);
            this.h0 = imageView4;
            imageView4.setScaleType(scaleType);
            rjdVar.addView(imageView4, zdf.e(56, 48, 53));
            imageView4.setOnClickListener(new View.OnClickListener(this) {
                public final vjd b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    vjd vjdVar = this.b;
                    switch (b) {
                        case 0:
                            if (vjdVar.x && !vjdVar.W && !vjdVar.d0 && vjdVar.Q) {
                                vjdVar.a0 = !vjdVar.a0;
                                vjdVar.l(true);
                                return;
                            }
                            return;
                        case 1:
                            b0d b0dVar2 = vjdVar.a;
                            if (vjdVar.x && vjdVar.y != null) {
                                if (b0dVar2.d == null) {
                                    vjdVar.i();
                                }
                                if (b0dVar2.c0()) {
                                    b0dVar2.f0();
                                } else {
                                    vjdVar.c0 = false;
                                    b0dVar2.g0();
                                }
                                vjdVar.n();
                                return;
                            }
                            return;
                        default:
                            ViewGroup viewGroup = vjdVar.f;
                            boolean z2 = vjdVar.M;
                            sjd sjdVar2 = vjdVar.w;
                            rjd rjdVar2 = vjdVar.j0;
                            nr8 nr8Var2 = vjdVar.c;
                            TextureView textureView2 = vjdVar.d;
                            if (textureView2 != null && sjdVar2.i() && !vjdVar.W && !vjdVar.d0 && vjdVar.Q) {
                                vjdVar.d0 = true;
                                if (!vjdVar.b0) {
                                    vjdVar.a0 = false;
                                    sjdVar2.a(true, vjdVar.o0, nr8Var2.getAspectRatio(), z2);
                                    return;
                                }
                                ViewGroup viewGroup2 = (ViewGroup) nr8Var2.getParent();
                                if (viewGroup2 != vjdVar) {
                                    if (viewGroup2 != null) {
                                        viewGroup2.removeView(nr8Var2);
                                    }
                                    vjdVar.addView(nr8Var2, 0, zdf.e(-1, -1, 17));
                                    nr8Var2.measure(View.MeasureSpec.makeMeasureSpec(vjdVar.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(vjdVar.getMeasuredHeight() - cm.M(10.0f), 1073741824));
                                }
                                Bitmap bitmap = vjdVar.h;
                                if (bitmap != null) {
                                    bitmap.recycle();
                                    vjdVar.h = null;
                                }
                                vjdVar.W = true;
                                vjdVar.b0 = false;
                                vjdVar.n();
                                vjdVar.o();
                                vjdVar.k();
                                vjdVar.m();
                                textureView2.setVisibility(4);
                                if (viewGroup != null) {
                                    viewGroup.addView(textureView2);
                                } else {
                                    nr8Var2.addView(textureView2);
                                }
                                ViewGroup viewGroup3 = (ViewGroup) rjdVar2.getParent();
                                if (viewGroup3 != vjdVar) {
                                    if (viewGroup3 != null) {
                                        viewGroup3.removeView(rjdVar2);
                                    }
                                    if (viewGroup != null) {
                                        viewGroup.addView(rjdVar2);
                                    } else {
                                        vjdVar.addView(rjdVar2, 1);
                                    }
                                }
                                rjdVar2.d(false, false);
                                sjdVar2.a(false, null, nr8Var2.getAspectRatio(), z2);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vjd.a(java.lang.String):boolean");
    }

    public static java.lang.String c(android.os.AsyncTask r9, java.lang.String r10, java.util.HashMap r11, boolean r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vjd.c(android.os.AsyncTask, java.lang.String, java.util.HashMap, boolean):java.lang.String");
    }

    public static String d(String str) {
        String str2;
        if (!TextUtils.isEmpty(str)) {
            try {
                Matcher matcher = r0.matcher(str);
                if (matcher.find()) {
                    str2 = matcher.group(1);
                } else {
                    str2 = null;
                }
                if (str2 != null) {
                    return str2;
                }
            } catch (Exception e) {
                pj4.g(e, true);
                return null;
            }
        }
        return null;
    }

    public static String e(String str) {
        if (str == null) {
            return null;
        }
        Matcher matcher = p0.matcher(str);
        if (!matcher.find()) {
            return null;
        }
        return matcher.group(1);
    }

    private View getControlView() {
        return this.j0;
    }

    private View getProgressView() {
        return this.e0;
    }

    public final void b() {
        this.a.l0();
        AsyncTask asyncTask = this.V;
        if (asyncTask != null) {
            asyncTask.cancel(true);
            this.V = null;
        }
        this.b.stopLoading();
    }

    public final boolean f() {
        if (!this.b0 && !this.d0) {
            return false;
        }
        return true;
    }

    public final boolean g(java.lang.String r28, org.telegram.tgnet.TLRPC.Photo r29, java.lang.Object r30, java.lang.String r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vjd.g(java.lang.String, org.telegram.tgnet.TLRPC$Photo, java.lang.Object, java.lang.String, boolean):boolean");
    }

    public View getAspectRatioView() {
        return this.c;
    }

    public View getControlsView() {
        return this.j0;
    }

    public ImageView getTextureImageView() {
        return this.e;
    }

    public TextureView getTextureView() {
        return this.d;
    }

    public String getYoutubeId() {
        return this.K;
    }

    public final void h() {
        rjd rjdVar = this.j0;
        if (rjdVar.getParent() != this) {
            rjdVar.setVisibility(8);
        }
        this.w.e();
    }

    public final void i() {
        String str = this.y;
        if (str != null) {
            String str2 = this.I;
            b0d b0dVar = this.a;
            if (str2 != null) {
                b0dVar.k0(Uri.parse(str), this.H, Uri.parse(this.I), this.J);
            } else {
                b0dVar.i0(Uri.parse(str), this.H);
            }
            b0dVar.t0(this.s);
            int i = (b0dVar.U() > (-9223372036854775807L) ? 1 : (b0dVar.U() == (-9223372036854775807L) ? 0 : -1));
            rjd rjdVar = this.j0;
            if (i != 0) {
                rjdVar.b((int) (b0dVar.U() / 1000));
            } else {
                rjdVar.b(0);
            }
            k();
            o();
            m();
            rjdVar.invalidate();
            int i2 = this.S;
            if (i2 != -1) {
                b0dVar.p0(i2 * 1000, false);
            }
        }
    }

    public final void j(boolean z, boolean z2) {
        float f = 0.0f;
        RadialProgressView radialProgressView = this.e0;
        if (z2) {
            AnimatorSet animatorSet = this.i0;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.i0 = animatorSet2;
            if (z) {
                f = 1.0f;
            }
            animatorSet2.playTogether(ObjectAnimator.ofFloat(radialProgressView, "alpha", f));
            this.i0.setDuration(150L);
            this.i0.addListener(new n7d(this, (byte) 10));
            this.i0.start();
            return;
        }
        if (z) {
            f = 1.0f;
        }
        radialProgressView.setAlpha(f);
    }

    public final void k() {
        vc4 vc4Var = this.a.d;
        ImageView imageView = this.f0;
        if (vc4Var != null && !this.b0) {
            imageView.setVisibility(0);
            if (!this.a0) {
                imageView.setImageResource(2131231281);
                imageView.setLayoutParams(zdf.d(56, 56.0f, 85, 0.0f, 0.0f, 0.0f, 5.0f));
                return;
            }
            imageView.setImageResource(2131231458);
            imageView.setLayoutParams(zdf.d(56, 56.0f, 85, 0.0f, 0.0f, 0.0f, 1.0f));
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
        nr8 nr8Var = this.c;
        if (viewGroup2 == null) {
            this.W = true;
            if (!this.a0) {
                if (viewGroup2 != null) {
                    viewGroup2.addView(textureView);
                } else {
                    nr8Var.addView(textureView);
                }
            }
            boolean z2 = this.a0;
            rjd rjdVar = this.j0;
            if (z2) {
                ViewGroup viewGroup3 = (ViewGroup) rjdVar.getParent();
                if (viewGroup3 != null) {
                    viewGroup3.removeView(rjdVar);
                }
            } else {
                ViewGroup viewGroup4 = (ViewGroup) rjdVar.getParent();
                if (viewGroup4 != this) {
                    if (viewGroup4 != null) {
                        viewGroup4.removeView(rjdVar);
                    }
                    if (viewGroup2 != null) {
                        viewGroup2.addView(rjdVar);
                    } else {
                        addView(rjdVar, 1);
                    }
                }
            }
            TextureView b = this.w.b(this.j0, this.a0, nr8Var.getAspectRatio(), nr8Var.getVideoRotation(), z);
            this.n = b;
            b.setVisibility(4);
            if (this.a0 && this.n != null && (viewGroup = (ViewGroup) textureView.getParent()) != null) {
                viewGroup.removeView(textureView);
            }
            int i = rjd.M;
            rjdVar.a();
            return;
        }
        if (this.a0) {
            ViewGroup viewGroup5 = (ViewGroup) nr8Var.getParent();
            if (viewGroup5 != null) {
                viewGroup5.removeView(nr8Var);
            }
        } else {
            ViewGroup viewGroup6 = (ViewGroup) nr8Var.getParent();
            if (viewGroup6 != this) {
                if (viewGroup6 != null) {
                    viewGroup6.removeView(nr8Var);
                }
                addView(nr8Var, 0);
            }
        }
        this.w.b(this.j0, this.a0, nr8Var.getAspectRatio(), nr8Var.getVideoRotation(), z);
    }

    public final void m() {
        int i;
        int i2;
        ImageView imageView = this.h0;
        if (imageView == null) {
            return;
        }
        if (this.b0) {
            i = 2131231282;
        } else {
            i = 2131231459;
        }
        imageView.setImageResource(i);
        if (this.a.d != null) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        imageView.setVisibility(i2);
        if (this.b0) {
            imageView.setLayoutParams(zdf.e(40, 40, 53));
        } else {
            imageView.setLayoutParams(zdf.e(56, 50, 53));
        }
    }

    public final void n() {
        int i;
        int i2;
        int i3;
        rjd rjdVar = this.j0;
        int i4 = rjd.M;
        rjdVar.a();
        cm.r(this.m0);
        if (!this.a.c0()) {
            boolean z = this.c0;
            ImageView imageView = this.g0;
            boolean z2 = this.b0;
            if (z) {
                if (z2) {
                    i3 = 2131231260;
                } else {
                    i3 = 2131231259;
                }
                imageView.setImageResource(i3);
                return;
            }
            if (z2) {
                i2 = 2131231464;
            } else {
                i2 = 2131231462;
            }
            imageView.setImageResource(i2);
            return;
        }
        ImageView imageView2 = this.g0;
        if (this.b0) {
            i = 2131231461;
        } else {
            i = 2131231460;
        }
        imageView2.setImageResource(i);
        cm.g3(this.m0, 500L);
        if (!this.N) {
            this.N = true;
            ((AudioManager) a.b.getSystemService("audio")).requestAudioFocus(this, 3, 1);
        }
    }

    @Override
    public final void onAudioFocusChange(int i) {
        cm.f3(new pvc(this, i, (byte) 8));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - cm.M(10.0f), this.U);
    }

    @Override
    public final void onError(b0d b0dVar, Exception exc) {
        pj4.g(exc, true);
        h();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i3 - i;
        nr8 nr8Var = this.c;
        int measuredWidth = (i5 - nr8Var.getMeasuredWidth()) / 2;
        int i6 = i4 - i2;
        int M = ((i6 - cm.M(10.0f)) - nr8Var.getMeasuredHeight()) / 2;
        nr8Var.layout(measuredWidth, M, nr8Var.getMeasuredWidth() + measuredWidth, nr8Var.getMeasuredHeight() + M);
        rjd rjdVar = this.j0;
        if (rjdVar.getParent() == this) {
            rjdVar.layout(0, 0, rjdVar.getMeasuredWidth(), rjdVar.getMeasuredHeight());
        }
        RadialProgressView radialProgressView = this.e0;
        int measuredWidth2 = (i5 - radialProgressView.getMeasuredWidth()) / 2;
        int measuredHeight = (i6 - radialProgressView.getMeasuredHeight()) / 2;
        radialProgressView.layout(measuredWidth2, measuredHeight, radialProgressView.getMeasuredWidth() + measuredWidth2, radialProgressView.getMeasuredHeight() + measuredHeight);
        rjdVar.a.h0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - cm.M(10.0f));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        this.c.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2 - cm.M(10.0f), 1073741824));
        rjd rjdVar = this.j0;
        if (rjdVar.getParent() == this) {
            rjdVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        this.e0.measure(View.MeasureSpec.makeMeasureSpec(cm.M(44.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(44.0f), 1073741824));
        setMeasuredDimension(size, size2);
    }

    @Override
    public final void onRenderedFirstFrame() {
        this.Q = true;
        this.P = System.currentTimeMillis();
        this.j0.invalidate();
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        rjd rjdVar = this.j0;
        b0d b0dVar = this.a;
        if (i != 2) {
            if (b0dVar.U() != -9223372036854775807L) {
                rjdVar.b((int) (b0dVar.U() / 1000));
            } else {
                rjdVar.b(0);
            }
        }
        sjd sjdVar = this.w;
        if (i != 4 && i != 1 && b0dVar.c0()) {
            sjdVar.g(this, true);
        } else {
            sjdVar.g(this, false);
        }
        if (b0dVar.c0() && i != 4) {
            n();
        } else if (i == 4) {
            this.c0 = true;
            b0dVar.f0();
            b0dVar.p0(0L, false);
            n();
            rjdVar.d(true, true);
        }
    }

    @Override
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        if (this.W) {
            this.W = false;
            if (this.a0 || this.b0) {
                if (this.b0) {
                    this.r = (byte) 1;
                }
                this.n.setSurfaceTexture(surfaceTexture);
                this.n.setSurfaceTextureListener(this.n0);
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
            this.d0 = false;
            int i = this.k0;
            int i2 = this.l0;
            this.c.getVideoRotation();
            this.w.f(this.j0, false, i, i2, this.M);
            this.r = (byte) 0;
        }
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        float f2;
        nr8 nr8Var = this.c;
        if (nr8Var != null) {
            float f3 = i * f;
            this.k0 = (int) f3;
            this.l0 = i2;
            if (i2 == 0) {
                f2 = 1.0f;
            } else {
                f2 = f3 / i2;
            }
            nr8Var.a(f2, 0);
            if (this.a0) {
                this.w.d(f2);
            }
        }
    }

    @Override
    public final void onRenderedFirstFrame(pk pkVar) {
    }

    public final void o() {
    }

    @Override
    public final void onSeekFinished(pk pkVar) {
    }

    @Override
    public final void onSeekStarted(pk pkVar) {
    }
}
