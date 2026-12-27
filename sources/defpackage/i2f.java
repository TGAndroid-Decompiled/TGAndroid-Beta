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
public final class i2f extends FrameLayout implements hrd {
    public final ee0 a;
    public final ImageView b;
    public final CheckBox c;
    public final View d;
    public boolean e;
    public AnimatorSet f;
    public Object h;
    public int n;
    public int r;
    public final j2f s;

    public i2f(j2f j2fVar, Context context) {
        super(context);
        this.s = j2fVar;
        setWillNotDraw(false);
        ee0 ee0Var = new ee0((byte) 11, context, this);
        this.a = ee0Var;
        addView(ee0Var, tzg.e(-1, -1, 51));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setImageResource(2131231281);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, tzg.e(-1, -1, 51));
        View view = new View(context);
        this.d = view;
        view.setBackgroundDrawable(ord.L0(false));
        addView(view, tzg.c(-1.0f, -1));
        CheckBox checkBox = new CheckBox(context, 2131232707);
        this.c = checkBox;
        checkBox.setVisibility(4);
        checkBox.c(ord.v0(null, ord.c7, false), ord.v0(null, ord.e7, false));
        addView(checkBox, tzg.d(22, 22.0f, 53, 0.0f, 2.0f, 2.0f, 0.0f));
    }

    public final void a(Object obj, Object obj2) {
        boolean z;
        int X0;
        long j;
        long j2;
        int X02;
        vg0 vg0Var;
        this.h = obj;
        vg0 vg0Var2 = this.a;
        int i = 0;
        vg0Var2.setVisibility(0);
        this.b.setVisibility(4);
        TLRPC.PhotoSize photoSize = null;
        vg0Var2.setBackgroundDrawable(null);
        vg0Var2.getImageReceiver().r1 = null;
        vg0Var2.getImageReceiver().setAlpha(1.0f);
        vg0Var2.getImageReceiver().O(null);
        vg0Var2.getImageReceiver().V(null);
        if (obj == obj2) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
        if (obj instanceof TLRPC.TL_wallPaper) {
            TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) obj;
            TLRPC.PhotoSize y = hk4.y(tL_wallPaper.document.thumbs, an.M(100.0f), false, null, false);
            TLRPC.PhotoSize y2 = hk4.y(tL_wallPaper.document.thumbs, an.M(180.0f), false, null, false);
            if (y2 != y) {
                photoSize = y2;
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
                    zu7 zu7Var = new zu7(false, wallPaperSettings2.background_color, wallPaperSettings2.second_background_color, wallPaperSettings2.third_background_color, wallPaperSettings2.fourth_background_color);
                    if (tL_wallPaper.settings.intensity < 0 && ord.I.o()) {
                        vg0Var2.getImageReceiver().V(zu7Var.h);
                    } else {
                        vg0Var2.setBackground(zu7Var);
                        if (Build.VERSION.SDK_INT >= 29) {
                            vg0Var2.getImageReceiver().O(BlendMode.SOFT_LIGHT);
                        }
                    }
                    TLRPC.WallPaperSettings wallPaperSettings3 = tL_wallPaper.settings;
                    X02 = zu7.g(wallPaperSettings3.background_color, wallPaperSettings3.second_background_color, wallPaperSettings3.third_background_color, wallPaperSettings3.fourth_background_color);
                } else {
                    vg0Var2.setBackgroundColor(ord.a1(wallPaperSettings.background_color));
                    X02 = an.X0(tL_wallPaper.settings.background_color, false);
                }
                if (Build.VERSION.SDK_INT < 29 || tL_wallPaper.settings.third_background_color == 0) {
                    vg0Var2.getImageReceiver().r1 = new PorterDuffColorFilter(an.X0(X02, false), PorterDuff.Mode.SRC_IN);
                }
                TLRPC.Document document = tL_wallPaper.document;
                long j3 = j2;
                if (photoSize != null) {
                    oz5 c = oz5.c(photoSize, document);
                    oz5 c2 = oz5.c(y, tL_wallPaper.document);
                    vg0Var = vg0Var2;
                    vg0Var.h(1, j3, c, c2, tL_wallPaper, "180_180", null, "jpg");
                } else {
                    oz5 c3 = oz5.c(y, document);
                    vg0Var = vg0Var2;
                    vg0Var.h(1, j3, c3, null, tL_wallPaper, "180_180", null, "jpg");
                }
                vg0Var.getImageReceiver().setAlpha(Math.abs(tL_wallPaper.settings.intensity) / 100.0f);
                return;
            }
            TLRPC.Document document2 = tL_wallPaper.document;
            if (photoSize != null) {
                vg0Var2.h(1, j2, oz5.c(photoSize, document2), oz5.c(y, tL_wallPaper.document), tL_wallPaper, "180_180", "100_100_b", "jpg");
                return;
            }
            vg0Var2.h(1, j2, oz5.b(document2), oz5.c(y, tL_wallPaper.document), tL_wallPaper, "180_180", "100_100_b", "jpg");
        } else if (obj instanceof g3f) {
            g3f g3fVar = (g3f) obj;
            int i2 = g3fVar.d;
            int i3 = g3fVar.c;
            int i4 = g3fVar.b;
            if (g3fVar.g == null && !"d".equals(g3fVar.a)) {
                vg0Var2.setImageBitmap(null);
                if (g3fVar.j) {
                    vg0Var2.setBackground(new zu7(false, g3fVar.b, g3fVar.c, g3fVar.d, g3fVar.e));
                    return;
                } else if (i3 != 0) {
                    vg0Var2.setBackground(new GradientDrawable(GradientDrawable.Orientation.BL_TR, new int[]{i4 | (-16777216), i3 | (-16777216)}));
                    return;
                } else {
                    vg0Var2.setBackgroundColor(i4 | (-16777216));
                    return;
                }
            }
            if (i2 != 0) {
                zu7 zu7Var2 = new zu7(false, g3fVar.b, g3fVar.c, g3fVar.d, g3fVar.e);
                if (g3fVar.h >= 0.0f) {
                    vg0Var2.setBackground(new zu7(false, g3fVar.b, g3fVar.c, g3fVar.d, g3fVar.e));
                    if (Build.VERSION.SDK_INT >= 29) {
                        vg0Var2.getImageReceiver().O(BlendMode.SOFT_LIGHT);
                    }
                } else {
                    vg0Var2.getImageReceiver().V(zu7Var2.h);
                }
                X0 = zu7.g(i4, i3, i2, g3fVar.e);
            } else {
                vg0Var2.setBackground(new zu7(false, g3fVar.b, g3fVar.c, 0, 0));
                X0 = an.X0(i4, false);
            }
            int i5 = X0;
            if ("d".equals(g3fVar.a)) {
                Bitmap bitmap = g3fVar.l;
                if (bitmap == null) {
                    bitmap = k0c.d(2131623998, 100, 180, -16777216);
                    g3fVar.l = bitmap;
                }
                vg0Var2.setImageBitmap(bitmap);
                vg0Var2.getImageReceiver().setAlpha(Math.abs(g3fVar.h));
                return;
            }
            TLRPC.PhotoSize y3 = hk4.y(g3fVar.g.document.thumbs, 100, false, null, false);
            if (y3 != null) {
                j = y3.size;
            } else {
                j = g3fVar.g.document.size;
            }
            vg0Var2.h(1, j, oz5.c(y3, g3fVar.g.document), null, g3fVar.g, "180_180", null, "jpg");
            vg0Var2.getImageReceiver().setAlpha(Math.abs(g3fVar.h));
            if (Build.VERSION.SDK_INT >= 29 && i2 != 0) {
                return;
            }
            vg0Var2.getImageReceiver().r1 = new PorterDuffColorFilter(an.X0(i5, false), PorterDuff.Mode.SRC_IN);
        } else if (obj instanceof h3f) {
            h3f h3fVar = (h3f) obj;
            File file = h3fVar.e;
            if (file != null) {
                vg0Var2.p(file.getAbsolutePath(), "180_180", null);
                return;
            }
            File file2 = h3fVar.d;
            if (file2 != null) {
                vg0Var2.p(file2.getAbsolutePath(), "180_180", null);
            } else if ("t".equals(h3fVar.a)) {
                vg0Var2.setImageDrawable(ord.Z0(true));
            } else {
                vg0Var2.setImageResource(h3fVar.c);
            }
        } else if (obj instanceof x17) {
            x17 x17Var = (x17) obj;
            TLRPC.Photo photo = x17Var.K;
            if (photo != null) {
                TLRPC.PhotoSize y4 = hk4.y(photo.sizes, an.M(100.0f), false, null, false);
                TLRPC.PhotoSize y5 = hk4.y(x17Var.K.sizes, an.M(180.0f), false, null, false);
                if (y5 != y4) {
                    photoSize = y5;
                }
                if (photoSize != null) {
                    i = photoSize.size;
                }
                vg0Var2.h(1, i, oz5.i(photoSize, x17Var.K), oz5.i(y4, x17Var.K), x17Var, "180_180", "100_100_b", "jpg");
                return;
            }
            vg0Var2.p(x17Var.D, "180_180", null);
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
        j2f j2fVar = this.s;
        if (!j2fVar.b || !this.c.y) {
            ee0 ee0Var = this.a;
            if (ee0Var.getImageReceiver().A() && ee0Var.getImageReceiver().l1 == 1.0f) {
                return;
            }
        }
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), j2fVar.s);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.d.drawableHotspotChanged(motionEvent.getX(), motionEvent.getY());
        return super.onTouchEvent(motionEvent);
    }

    @Override
    public final void updateColors() {
        try {
            int v0 = ord.v0(null, ord.c7, false);
            int v02 = ord.v0(null, ord.e7, false);
            CheckBox checkBox = this.c;
            if (checkBox != null && (v0 != this.n || v02 != this.r)) {
                this.n = v0;
                this.r = v02;
                checkBox.c(v0, v02);
            }
            invalidate();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
