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
public final class q5d extends FrameLayout implements oxb {
    public final vc0 a;
    public final ImageView b;
    public final CheckBox c;
    public final View d;
    public boolean e;
    public AnimatorSet f;
    public Object h;
    public int n;
    public int r;
    public final r5d s;

    public q5d(r5d r5dVar, Context context) {
        super(context);
        this.s = r5dVar;
        setWillNotDraw(false);
        vc0 vc0Var = new vc0((byte) 11, context, this);
        this.a = vc0Var;
        addView(vc0Var, x2f.e(-1, -1, 51));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setImageResource(2131231278);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, x2f.e(-1, -1, 51));
        View view = new View(context);
        this.d = view;
        view.setBackgroundDrawable(vxb.K0(false));
        addView(view, x2f.c(-1.0f, -1));
        CheckBox checkBox = new CheckBox(context, 2131232702);
        this.c = checkBox;
        checkBox.setVisibility(4);
        checkBox.c(vxb.v0(null, vxb.c7, false), vxb.v0(null, vxb.e7, false));
        addView(checkBox, x2f.d(22, 22.0f, 53, 0.0f, 2.0f, 2.0f, 0.0f));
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
            TLRPC.PhotoSize x = uf4.x(tL_wallPaper.document.thumbs, bm.M(100.0f), false, null, false);
            TLRPC.PhotoSize x2 = uf4.x(tL_wallPaper.document.thumbs, bm.M(180.0f), false, null, false);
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
                    un7 un7Var = new un7(false, wallPaperSettings2.background_color, wallPaperSettings2.second_background_color, wallPaperSettings2.third_background_color, wallPaperSettings2.fourth_background_color);
                    if (tL_wallPaper.settings.intensity < 0 && vxb.I.o()) {
                        mf0Var2.getImageReceiver().W(un7Var.h);
                    } else {
                        mf0Var2.setBackground(un7Var);
                        if (Build.VERSION.SDK_INT >= 29) {
                            mf0Var2.getImageReceiver().P(BlendMode.SOFT_LIGHT);
                        }
                    }
                    TLRPC.WallPaperSettings wallPaperSettings3 = tL_wallPaper.settings;
                    W02 = un7.g(wallPaperSettings3.background_color, wallPaperSettings3.second_background_color, wallPaperSettings3.third_background_color, wallPaperSettings3.fourth_background_color);
                } else {
                    mf0Var2.setBackgroundColor(vxb.Y0(wallPaperSettings.background_color));
                    W02 = bm.W0(tL_wallPaper.settings.background_color, false);
                }
                if (Build.VERSION.SDK_INT < 29 || tL_wallPaper.settings.third_background_color == 0) {
                    mf0Var2.getImageReceiver().p1 = new PorterDuffColorFilter(bm.W0(W02, false), PorterDuff.Mode.SRC_IN);
                }
                TLRPC.Document document = tL_wallPaper.document;
                long j3 = j2;
                if (photoSize != null) {
                    qt5 c = qt5.c(photoSize, document);
                    qt5 c2 = qt5.c(x, tL_wallPaper.document);
                    mf0Var = mf0Var2;
                    mf0Var.h(1, j3, c, c2, tL_wallPaper, "180_180", null, "jpg");
                } else {
                    qt5 c3 = qt5.c(x, document);
                    mf0Var = mf0Var2;
                    mf0Var.h(1, j3, c3, null, tL_wallPaper, "180_180", null, "jpg");
                }
                mf0Var.getImageReceiver().setAlpha(Math.abs(tL_wallPaper.settings.intensity) / 100.0f);
                return;
            }
            TLRPC.Document document2 = tL_wallPaper.document;
            if (photoSize != null) {
                mf0Var2.h(1, j2, qt5.c(photoSize, document2), qt5.c(x, tL_wallPaper.document), tL_wallPaper, "180_180", "100_100_b", "jpg");
                return;
            }
            mf0Var2.h(1, j2, qt5.b(document2), qt5.c(x, tL_wallPaper.document), tL_wallPaper, "180_180", "100_100_b", "jpg");
        } else if (obj instanceof p6d) {
            p6d p6dVar = (p6d) obj;
            int i2 = p6dVar.d;
            int i3 = p6dVar.c;
            int i4 = p6dVar.b;
            if (p6dVar.g == null && !"d".equals(p6dVar.a)) {
                mf0Var2.setImageBitmap(null);
                if (p6dVar.j) {
                    mf0Var2.setBackground(new un7(false, p6dVar.b, p6dVar.c, p6dVar.d, p6dVar.e));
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
                un7 un7Var2 = new un7(false, p6dVar.b, p6dVar.c, p6dVar.d, p6dVar.e);
                if (p6dVar.h >= 0.0f) {
                    mf0Var2.setBackground(new un7(false, p6dVar.b, p6dVar.c, p6dVar.d, p6dVar.e));
                    if (Build.VERSION.SDK_INT >= 29) {
                        mf0Var2.getImageReceiver().P(BlendMode.SOFT_LIGHT);
                    }
                } else {
                    mf0Var2.getImageReceiver().W(un7Var2.h);
                }
                W0 = un7.g(i4, i3, i2, p6dVar.e);
            } else {
                mf0Var2.setBackground(new un7(false, p6dVar.b, p6dVar.c, 0, 0));
                W0 = bm.W0(i4, false);
            }
            int i5 = W0;
            if ("d".equals(p6dVar.a)) {
                Bitmap bitmap = p6dVar.l;
                if (bitmap == null) {
                    bitmap = bqb.d(2131623998, 100, 180, -16777216);
                    p6dVar.l = bitmap;
                }
                mf0Var2.setImageBitmap(bitmap);
                mf0Var2.getImageReceiver().setAlpha(Math.abs(p6dVar.h));
                return;
            }
            TLRPC.PhotoSize x3 = uf4.x(p6dVar.g.document.thumbs, 100, false, null, false);
            if (x3 != null) {
                j = x3.size;
            } else {
                j = p6dVar.g.document.size;
            }
            mf0Var2.h(1, j, qt5.c(x3, p6dVar.g.document), null, p6dVar.g, "180_180", null, "jpg");
            mf0Var2.getImageReceiver().setAlpha(Math.abs(p6dVar.h));
            if (Build.VERSION.SDK_INT >= 29 && i2 != 0) {
                return;
            }
            mf0Var2.getImageReceiver().p1 = new PorterDuffColorFilter(bm.W0(i5, false), PorterDuff.Mode.SRC_IN);
        } else if (obj instanceof q6d) {
            q6d q6dVar = (q6d) obj;
            File file = q6dVar.e;
            if (file != null) {
                mf0Var2.p(file.getAbsolutePath(), "180_180", null);
                return;
            }
            File file2 = q6dVar.d;
            if (file2 != null) {
                mf0Var2.p(file2.getAbsolutePath(), "180_180", null);
            } else if ("t".equals(q6dVar.a)) {
                mf0Var2.setImageDrawable(vxb.X0(true));
            } else {
                mf0Var2.setImageResource(q6dVar.c);
            }
        } else if (obj instanceof uu6) {
            uu6 uu6Var = (uu6) obj;
            TLRPC.Photo photo = uu6Var.K;
            if (photo != null) {
                TLRPC.PhotoSize x4 = uf4.x(photo.sizes, bm.M(100.0f), false, null, false);
                TLRPC.PhotoSize x5 = uf4.x(uu6Var.K.sizes, bm.M(180.0f), false, null, false);
                if (x5 != x4) {
                    photoSize = x5;
                }
                if (photoSize != null) {
                    i = photoSize.size;
                }
                mf0Var2.h(1, i, qt5.i(photoSize, uu6Var.K), qt5.i(x4, uu6Var.K), uu6Var, "180_180", "100_100_b", "jpg");
                return;
            }
            mf0Var2.p(uu6Var.D, "180_180", null);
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
        r5d r5dVar = this.s;
        if (!r5dVar.b || !this.c.y) {
            vc0 vc0Var = this.a;
            if (vc0Var.getImageReceiver().B() && vc0Var.getImageReceiver().i1 == 1.0f) {
                return;
            }
        }
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), r5dVar.s);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.d.drawableHotspotChanged(motionEvent.getX(), motionEvent.getY());
        return super.onTouchEvent(motionEvent);
    }

    @Override
    public final void updateColors() {
        try {
            int v0 = vxb.v0(null, vxb.c7, false);
            int v02 = vxb.v0(null, vxb.e7, false);
            CheckBox checkBox = this.c;
            if (checkBox != null && (v0 != this.n || v02 != this.r)) {
                this.n = v0;
                this.r = v02;
                checkBox.c(v0, v02);
            }
            invalidate();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
