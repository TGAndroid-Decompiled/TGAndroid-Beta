package defpackage;

import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.io.File;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.CheckBox;
public final class c6d extends FrameLayout implements xxb {
    public final vc0 a;
    public final ImageView b;
    public final CheckBox c;
    public final View d;
    public boolean e;
    public AnimatorSet f;
    public Object h;
    public int n;
    public int r;
    public final d6d s;

    public c6d(d6d d6dVar, Context context) {
        super(context);
        this.s = d6dVar;
        setWillNotDraw(false);
        vc0 vc0Var = new vc0((byte) 11, context, this);
        this.a = vc0Var;
        addView(vc0Var, j3f.e(-1, -1, 51));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setImageResource(2131231278);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, j3f.e(-1, -1, 51));
        View view = new View(context);
        this.d = view;
        view.setBackgroundDrawable(eyb.K0(false));
        addView(view, j3f.c(-1.0f, -1));
        CheckBox checkBox = new CheckBox(context, 2131232702);
        this.c = checkBox;
        checkBox.setVisibility(4);
        checkBox.c(eyb.v0(null, eyb.c7, false), eyb.v0(null, eyb.e7, false));
        addView(checkBox, j3f.d(22, 22.0f, 53, 0.0f, 2.0f, 2.0f, 0.0f));
    }

    public final void a(Object obj, Object obj2) {
        boolean z;
        int W0;
        long j;
        long j2;
        int W02;
        mf0 mf0Var;
        this.h = obj;
        mf0 mf0Var2 = this.a;
        int i = 0;
        mf0Var2.setVisibility(0);
        this.b.setVisibility(4);
        TLRPC.PhotoSize photoSize = null;
        mf0Var2.setBackgroundDrawable(null);
        mf0Var2.getImageReceiver().p1 = null;
        mf0Var2.getImageReceiver().setAlpha(1.0f);
        mf0Var2.getImageReceiver().P(null);
        mf0Var2.getImageReceiver().W(null);
        if (obj == obj2) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
        if (obj instanceof TLRPC.TL_wallPaper) {
            TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) obj;
            TLRPC.PhotoSize x = xf4.x(tL_wallPaper.document.thumbs, bm.M(100.0f), false, null, false);
            TLRPC.PhotoSize x2 = xf4.x(tL_wallPaper.document.thumbs, bm.M(180.0f), false, null, false);
            if (x2 != x) {
                photoSize = x2;
            }
            if (photoSize != null) {
                j2 = photoSize.size;
            } else {
                j2 = tL_wallPaper.document.size;
            }
            if (tL_wallPaper.pattern) {
                TLRPC.WallPaperSettings wallPaperSettings = tL_wallPaper.settings;
                if (wallPaperSettings.third_background_color != 0) {
                    TLRPC.WallPaperSettings wallPaperSettings2 = tL_wallPaper.settings;
                    yn7 yn7Var = new yn7(false, wallPaperSettings2.background_color, wallPaperSettings2.second_background_color, wallPaperSettings2.third_background_color, wallPaperSettings2.fourth_background_color);
                    if (tL_wallPaper.settings.intensity < 0 && eyb.I.o()) {
                        mf0Var2.getImageReceiver().W(yn7Var.h);
                    } else {
                        mf0Var2.setBackground(yn7Var);
                        if (Build.VERSION.SDK_INT >= 29) {
                            mf0Var2.getImageReceiver().P(BlendMode.SOFT_LIGHT);
                        }
                    }
                    TLRPC.WallPaperSettings wallPaperSettings3 = tL_wallPaper.settings;
                    W02 = yn7.g(wallPaperSettings3.background_color, wallPaperSettings3.second_background_color, wallPaperSettings3.third_background_color, wallPaperSettings3.fourth_background_color);
                } else {
                    mf0Var2.setBackgroundColor(eyb.Y0(wallPaperSettings.background_color));
                    W02 = bm.W0(tL_wallPaper.settings.background_color, false);
                }
                if (Build.VERSION.SDK_INT < 29 || tL_wallPaper.settings.third_background_color == 0) {
                    mf0Var2.getImageReceiver().p1 = new PorterDuffColorFilter(bm.W0(W02, false), PorterDuff.Mode.SRC_IN);
                }
                TLRPC.Document document = tL_wallPaper.document;
                long j3 = j2;
                if (photoSize != null) {
                    tt5 c = tt5.c(photoSize, document);
                    tt5 c2 = tt5.c(x, tL_wallPaper.document);
                    mf0Var = mf0Var2;
                    mf0Var.h(1, j3, c, c2, tL_wallPaper, "180_180", null, "jpg");
                } else {
                    tt5 c3 = tt5.c(x, document);
                    mf0Var = mf0Var2;
                    mf0Var.h(1, j3, c3, null, tL_wallPaper, "180_180", null, "jpg");
                }
                mf0Var.getImageReceiver().setAlpha(Math.abs(tL_wallPaper.settings.intensity) / 100.0f);
                return;
            }
            TLRPC.Document document2 = tL_wallPaper.document;
            if (photoSize != null) {
                mf0Var2.h(1, j2, tt5.c(photoSize, document2), tt5.c(x, tL_wallPaper.document), tL_wallPaper, "180_180", "100_100_b", "jpg");
                return;
            }
            mf0Var2.h(1, j2, tt5.b(document2), tt5.c(x, tL_wallPaper.document), tL_wallPaper, "180_180", "100_100_b", "jpg");
        } else if (obj instanceof b7d) {
            b7d b7dVar = (b7d) obj;
            int i2 = b7dVar.d;
            int i3 = b7dVar.c;
            int i4 = b7dVar.b;
            if (b7dVar.g == null && !"d".equals(b7dVar.a)) {
                mf0Var2.setImageBitmap(null);
                if (b7dVar.j) {
                    mf0Var2.setBackground(new yn7(false, b7dVar.b, b7dVar.c, b7dVar.d, b7dVar.e));
                    return;
                } else if (i3 != 0) {
                    mf0Var2.setBackground(new GradientDrawable(GradientDrawable.Orientation.BL_TR, new int[]{i4 | (-16777216), i3 | (-16777216)}));
                    return;
                } else {
                    mf0Var2.setBackgroundColor(i4 | (-16777216));
                    return;
                }
            }
            if (i2 != 0) {
                yn7 yn7Var2 = new yn7(false, b7dVar.b, b7dVar.c, b7dVar.d, b7dVar.e);
                if (b7dVar.h >= 0.0f) {
                    mf0Var2.setBackground(new yn7(false, b7dVar.b, b7dVar.c, b7dVar.d, b7dVar.e));
                    if (Build.VERSION.SDK_INT >= 29) {
                        mf0Var2.getImageReceiver().P(BlendMode.SOFT_LIGHT);
                    }
                } else {
                    mf0Var2.getImageReceiver().W(yn7Var2.h);
                }
                W0 = yn7.g(i4, i3, i2, b7dVar.e);
            } else {
                mf0Var2.setBackground(new yn7(false, b7dVar.b, b7dVar.c, 0, 0));
                W0 = bm.W0(i4, false);
            }
            int i5 = W0;
            if ("d".equals(b7dVar.a)) {
                Bitmap bitmap = b7dVar.l;
                if (bitmap == null) {
                    bitmap = mqb.d(2131623998, 100, 180, -16777216);
                    b7dVar.l = bitmap;
                }
                mf0Var2.setImageBitmap(bitmap);
                mf0Var2.getImageReceiver().setAlpha(Math.abs(b7dVar.h));
                return;
            }
            TLRPC.PhotoSize x3 = xf4.x(b7dVar.g.document.thumbs, 100, false, null, false);
            if (x3 != null) {
                j = x3.size;
            } else {
                j = b7dVar.g.document.size;
            }
            mf0Var2.h(1, j, tt5.c(x3, b7dVar.g.document), null, b7dVar.g, "180_180", null, "jpg");
            mf0Var2.getImageReceiver().setAlpha(Math.abs(b7dVar.h));
            if (Build.VERSION.SDK_INT >= 29 && i2 != 0) {
                return;
            }
            mf0Var2.getImageReceiver().p1 = new PorterDuffColorFilter(bm.W0(i5, false), PorterDuff.Mode.SRC_IN);
        } else if (obj instanceof c7d) {
            c7d c7dVar = (c7d) obj;
            File file = c7dVar.e;
            if (file != null) {
                mf0Var2.p(file.getAbsolutePath(), "180_180", null);
                return;
            }
            File file2 = c7dVar.d;
            if (file2 != null) {
                mf0Var2.p(file2.getAbsolutePath(), "180_180", null);
            } else if ("t".equals(c7dVar.a)) {
                mf0Var2.setImageDrawable(eyb.X0(true));
            } else {
                mf0Var2.setImageResource(c7dVar.c);
            }
        } else if (obj instanceof yu6) {
            yu6 yu6Var = (yu6) obj;
            TLRPC.Photo photo = yu6Var.K;
            if (photo != null) {
                TLRPC.PhotoSize x4 = xf4.x(photo.sizes, bm.M(100.0f), false, null, false);
                TLRPC.PhotoSize x5 = xf4.x(yu6Var.K.sizes, bm.M(180.0f), false, null, false);
                if (x5 != x4) {
                    photoSize = x5;
                }
                if (photoSize != null) {
                    i = photoSize.size;
                }
                mf0Var2.h(1, i, tt5.i(photoSize, yu6Var.K), tt5.i(x4, yu6Var.K), yu6Var, "180_180", "100_100_b", "jpg");
                return;
            }
            mf0Var2.p(yu6Var.D, "180_180", null);
        } else {
            this.e = false;
        }
    }

    @Override
    public final void clearAnimation() {
        super.clearAnimation();
        AnimatorSet animatorSet = this.f;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.f = null;
        }
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.a.invalidate();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        d6d d6dVar = this.s;
        if (!d6dVar.b || !this.c.y) {
            vc0 vc0Var = this.a;
            if (vc0Var.getImageReceiver().B() && vc0Var.getImageReceiver().i1 == 1.0f) {
                return;
            }
        }
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), d6dVar.s);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.d.drawableHotspotChanged(motionEvent.getX(), motionEvent.getY());
        return super.onTouchEvent(motionEvent);
    }

    @Override
    public final void updateColors() {
        try {
            int v0 = eyb.v0(null, eyb.c7, false);
            int v02 = eyb.v0(null, eyb.e7, false);
            CheckBox checkBox = this.c;
            if (checkBox != null && (v0 != this.n || v02 != this.r)) {
                this.n = v0;
                this.r = v02;
                checkBox.c(v0, v02);
            }
            invalidate();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
