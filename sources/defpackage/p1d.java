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
public final class p1d extends FrameLayout implements ptb {
    public final kc0 a;
    public final ImageView b;
    public final CheckBox c;
    public final View d;
    public boolean e;
    public AnimatorSet f;
    public Object h;
    public int n;
    public int r;
    public final q1d s;

    public p1d(q1d q1dVar, Context context) {
        super(context);
        this.s = q1dVar;
        setWillNotDraw(false);
        kc0 kc0Var = new kc0((byte) 11, context, this);
        this.a = kc0Var;
        addView(kc0Var, sye.e(-1, -1, 51));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setImageResource(2131231278);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, sye.e(-1, -1, 51));
        View view = new View(context);
        this.d = view;
        view.setBackgroundDrawable(wtb.L0(false));
        addView(view, sye.c(-1.0f, -1));
        CheckBox checkBox = new CheckBox(context, 2131232696);
        this.c = checkBox;
        checkBox.setVisibility(4);
        checkBox.c(wtb.w0(null, wtb.i7, false), wtb.w0(null, wtb.k7, false));
        addView(checkBox, sye.d(22, 22.0f, 53, 0.0f, 2.0f, 2.0f, 0.0f));
    }

    public final void a(Object obj, Object obj2) {
        boolean z;
        int V0;
        long j;
        long j2;
        int V02;
        bf0 bf0Var;
        this.h = obj;
        bf0 bf0Var2 = this.a;
        int i = 0;
        bf0Var2.setVisibility(0);
        this.b.setVisibility(4);
        TLRPC.PhotoSize photoSize = null;
        bf0Var2.setBackgroundDrawable(null);
        bf0Var2.getImageReceiver().p1 = null;
        bf0Var2.getImageReceiver().setAlpha(1.0f);
        bf0Var2.getImageReceiver().P(null);
        bf0Var2.getImageReceiver().W(null);
        if (obj == obj2) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
        if (obj instanceof TLRPC.TL_wallPaper) {
            TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) obj;
            TLRPC.PhotoSize x = qe4.x(tL_wallPaper.document.thumbs, pl.M(100.0f), false, null, false);
            TLRPC.PhotoSize x2 = qe4.x(tL_wallPaper.document.thumbs, pl.M(180.0f), false, null, false);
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
                    nl7 nl7Var = new nl7(false, wallPaperSettings2.background_color, wallPaperSettings2.second_background_color, wallPaperSettings2.third_background_color, wallPaperSettings2.fourth_background_color);
                    if (tL_wallPaper.settings.intensity < 0 && wtb.I.o()) {
                        bf0Var2.getImageReceiver().W(nl7Var.h);
                    } else {
                        bf0Var2.setBackground(nl7Var);
                        if (Build.VERSION.SDK_INT >= 29) {
                            bf0Var2.getImageReceiver().P(BlendMode.SOFT_LIGHT);
                        }
                    }
                    TLRPC.WallPaperSettings wallPaperSettings3 = tL_wallPaper.settings;
                    V02 = nl7.f(wallPaperSettings3.background_color, wallPaperSettings3.second_background_color, wallPaperSettings3.third_background_color, wallPaperSettings3.fourth_background_color);
                } else {
                    bf0Var2.setBackgroundColor(wtb.Y0(wallPaperSettings.background_color));
                    V02 = pl.V0(tL_wallPaper.settings.background_color, false);
                }
                if (Build.VERSION.SDK_INT < 29 || tL_wallPaper.settings.third_background_color == 0) {
                    bf0Var2.getImageReceiver().p1 = new PorterDuffColorFilter(pl.V0(V02, false), PorterDuff.Mode.SRC_IN);
                }
                TLRPC.Document document = tL_wallPaper.document;
                long j3 = j2;
                if (photoSize != null) {
                    er5 c = er5.c(photoSize, document);
                    er5 c2 = er5.c(x, tL_wallPaper.document);
                    bf0Var = bf0Var2;
                    bf0Var.i(1, j3, c, c2, tL_wallPaper, "180_180", null, "jpg");
                } else {
                    er5 c3 = er5.c(x, document);
                    bf0Var = bf0Var2;
                    bf0Var.i(1, j3, c3, null, tL_wallPaper, "180_180", null, "jpg");
                }
                bf0Var.getImageReceiver().setAlpha(Math.abs(tL_wallPaper.settings.intensity) / 100.0f);
                return;
            }
            TLRPC.Document document2 = tL_wallPaper.document;
            if (photoSize != null) {
                bf0Var2.i(1, j2, er5.c(photoSize, document2), er5.c(x, tL_wallPaper.document), tL_wallPaper, "180_180", "100_100_b", "jpg");
                return;
            }
            bf0Var2.i(1, j2, er5.b(document2), er5.c(x, tL_wallPaper.document), tL_wallPaper, "180_180", "100_100_b", "jpg");
        } else if (obj instanceof o2d) {
            o2d o2dVar = (o2d) obj;
            int i2 = o2dVar.d;
            int i3 = o2dVar.c;
            int i4 = o2dVar.b;
            if (o2dVar.g == null && !"d".equals(o2dVar.a)) {
                bf0Var2.setImageBitmap(null);
                if (o2dVar.j) {
                    bf0Var2.setBackground(new nl7(false, o2dVar.b, o2dVar.c, o2dVar.d, o2dVar.e));
                    return;
                } else if (i3 != 0) {
                    bf0Var2.setBackground(new GradientDrawable(GradientDrawable.Orientation.BL_TR, new int[]{i4 | (-16777216), i3 | (-16777216)}));
                    return;
                } else {
                    bf0Var2.setBackgroundColor(i4 | (-16777216));
                    return;
                }
            }
            if (i2 != 0) {
                nl7 nl7Var2 = new nl7(false, o2dVar.b, o2dVar.c, o2dVar.d, o2dVar.e);
                if (o2dVar.h >= 0.0f) {
                    bf0Var2.setBackground(new nl7(false, o2dVar.b, o2dVar.c, o2dVar.d, o2dVar.e));
                    if (Build.VERSION.SDK_INT >= 29) {
                        bf0Var2.getImageReceiver().P(BlendMode.SOFT_LIGHT);
                    }
                } else {
                    bf0Var2.getImageReceiver().W(nl7Var2.h);
                }
                V0 = nl7.f(i4, i3, i2, o2dVar.e);
            } else {
                bf0Var2.setBackground(new nl7(false, o2dVar.b, o2dVar.c, 0, 0));
                V0 = pl.V0(i4, false);
            }
            int i5 = V0;
            if ("d".equals(o2dVar.a)) {
                Bitmap bitmap = o2dVar.l;
                if (bitmap == null) {
                    bitmap = dmb.d(2131623998, 100, 180, -16777216);
                    o2dVar.l = bitmap;
                }
                bf0Var2.setImageBitmap(bitmap);
                bf0Var2.getImageReceiver().setAlpha(Math.abs(o2dVar.h));
                return;
            }
            TLRPC.PhotoSize x3 = qe4.x(o2dVar.g.document.thumbs, 100, false, null, false);
            if (x3 != null) {
                j = x3.size;
            } else {
                j = o2dVar.g.document.size;
            }
            bf0Var2.i(1, j, er5.c(x3, o2dVar.g.document), null, o2dVar.g, "180_180", null, "jpg");
            bf0Var2.getImageReceiver().setAlpha(Math.abs(o2dVar.h));
            if (Build.VERSION.SDK_INT >= 29 && i2 != 0) {
                return;
            }
            bf0Var2.getImageReceiver().p1 = new PorterDuffColorFilter(pl.V0(i5, false), PorterDuff.Mode.SRC_IN);
        } else if (obj instanceof p2d) {
            p2d p2dVar = (p2d) obj;
            File file = p2dVar.e;
            if (file != null) {
                bf0Var2.p(file.getAbsolutePath(), "180_180", null);
                return;
            }
            File file2 = p2dVar.d;
            if (file2 != null) {
                bf0Var2.p(file2.getAbsolutePath(), "180_180", null);
            } else if ("t".equals(p2dVar.a)) {
                bf0Var2.setImageDrawable(wtb.X0(true));
            } else {
                bf0Var2.setImageResource(p2dVar.c);
            }
        } else if (obj instanceof qs6) {
            qs6 qs6Var = (qs6) obj;
            TLRPC.Photo photo = qs6Var.K;
            if (photo != null) {
                TLRPC.PhotoSize x4 = qe4.x(photo.sizes, pl.M(100.0f), false, null, false);
                TLRPC.PhotoSize x5 = qe4.x(qs6Var.K.sizes, pl.M(180.0f), false, null, false);
                if (x5 != x4) {
                    photoSize = x5;
                }
                if (photoSize != null) {
                    i = photoSize.size;
                }
                bf0Var2.i(1, i, er5.i(photoSize, qs6Var.K), er5.i(x4, qs6Var.K), qs6Var, "180_180", "100_100_b", "jpg");
                return;
            }
            bf0Var2.p(qs6Var.D, "180_180", null);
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
        q1d q1dVar = this.s;
        if (!q1dVar.b || !this.c.y) {
            kc0 kc0Var = this.a;
            if (kc0Var.getImageReceiver().B() && kc0Var.getImageReceiver().i1 == 1.0f) {
                return;
            }
        }
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), q1dVar.s);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.d.drawableHotspotChanged(motionEvent.getX(), motionEvent.getY());
        return super.onTouchEvent(motionEvent);
    }

    @Override
    public final void updateColors() {
        try {
            int w0 = wtb.w0(null, wtb.i7, false);
            int w02 = wtb.w0(null, wtb.k7, false);
            CheckBox checkBox = this.c;
            if (checkBox != null && (w0 != this.n || w02 != this.r)) {
                this.n = w0;
                this.r = w02;
                checkBox.c(w0, w02);
            }
            invalidate();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
