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
public final class rhd extends FrameLayout implements w6c {
    public final ge0 a;
    public final ImageView b;
    public final CheckBox c;
    public final View d;
    public boolean e;
    public AnimatorSet f;
    public Object h;
    public int n;
    public int r;
    public final shd s;

    public rhd(shd shdVar, Context context) {
        super(context);
        this.s = shdVar;
        setWillNotDraw(false);
        ge0 ge0Var = new ge0((byte) 11, context, this);
        this.a = ge0Var;
        addView(ge0Var, eff.e(-1, -1, 51));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setImageResource(2131231281);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, eff.e(-1, -1, 51));
        View view = new View(context);
        this.d = view;
        view.setBackgroundDrawable(d7c.L0(false));
        addView(view, eff.c(-1.0f, -1));
        CheckBox checkBox = new CheckBox(context, 2131232707);
        this.c = checkBox;
        checkBox.setVisibility(4);
        checkBox.c(d7c.v0(null, d7c.c7, false), d7c.v0(null, d7c.e7, false));
        addView(checkBox, eff.d(22, 22.0f, 53, 0.0f, 2.0f, 2.0f, 0.0f));
    }

    public final void a(Object obj, Object obj2) {
        boolean z;
        int X0;
        long j;
        long j2;
        int X02;
        yg0 yg0Var;
        this.h = obj;
        yg0 yg0Var2 = this.a;
        int i = 0;
        yg0Var2.setVisibility(0);
        this.b.setVisibility(4);
        TLRPC.PhotoSize photoSize = null;
        yg0Var2.setBackgroundDrawable(null);
        yg0Var2.getImageReceiver().r1 = null;
        yg0Var2.getImageReceiver().setAlpha(1.0f);
        yg0Var2.getImageReceiver().O(null);
        yg0Var2.getImageReceiver().V(null);
        if (obj == obj2) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
        if (obj instanceof TLRPC.TL_wallPaper) {
            TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) obj;
            TLRPC.PhotoSize y = mk4.y(tL_wallPaper.document.thumbs, cn.M(100.0f), false, null, false);
            TLRPC.PhotoSize y2 = mk4.y(tL_wallPaper.document.thumbs, cn.M(180.0f), false, null, false);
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
                    pu7 pu7Var = new pu7(false, wallPaperSettings2.background_color, wallPaperSettings2.second_background_color, wallPaperSettings2.third_background_color, wallPaperSettings2.fourth_background_color);
                    if (tL_wallPaper.settings.intensity < 0 && d7c.I.o()) {
                        yg0Var2.getImageReceiver().V(pu7Var.h);
                    } else {
                        yg0Var2.setBackground(pu7Var);
                        if (Build.VERSION.SDK_INT >= 29) {
                            yg0Var2.getImageReceiver().O(BlendMode.SOFT_LIGHT);
                        }
                    }
                    TLRPC.WallPaperSettings wallPaperSettings3 = tL_wallPaper.settings;
                    X02 = pu7.g(wallPaperSettings3.background_color, wallPaperSettings3.second_background_color, wallPaperSettings3.third_background_color, wallPaperSettings3.fourth_background_color);
                } else {
                    yg0Var2.setBackgroundColor(d7c.a1(wallPaperSettings.background_color));
                    X02 = cn.X0(tL_wallPaper.settings.background_color, false);
                }
                if (Build.VERSION.SDK_INT < 29 || tL_wallPaper.settings.third_background_color == 0) {
                    yg0Var2.getImageReceiver().r1 = new PorterDuffColorFilter(cn.X0(X02, false), PorterDuff.Mode.SRC_IN);
                }
                TLRPC.Document document = tL_wallPaper.document;
                long j3 = j2;
                if (photoSize != null) {
                    tz5 c = tz5.c(photoSize, document);
                    tz5 c2 = tz5.c(y, tL_wallPaper.document);
                    yg0Var = yg0Var2;
                    yg0Var.h(1, j3, c, c2, tL_wallPaper, "180_180", null, "jpg");
                } else {
                    tz5 c3 = tz5.c(y, document);
                    yg0Var = yg0Var2;
                    yg0Var.h(1, j3, c3, null, tL_wallPaper, "180_180", null, "jpg");
                }
                yg0Var.getImageReceiver().setAlpha(Math.abs(tL_wallPaper.settings.intensity) / 100.0f);
                return;
            }
            TLRPC.Document document2 = tL_wallPaper.document;
            if (photoSize != null) {
                yg0Var2.h(1, j2, tz5.c(photoSize, document2), tz5.c(y, tL_wallPaper.document), tL_wallPaper, "180_180", "100_100_b", "jpg");
                return;
            }
            yg0Var2.h(1, j2, tz5.b(document2), tz5.c(y, tL_wallPaper.document), tL_wallPaper, "180_180", "100_100_b", "jpg");
        } else if (obj instanceof qid) {
            qid qidVar = (qid) obj;
            int i2 = qidVar.d;
            int i3 = qidVar.c;
            int i4 = qidVar.b;
            if (qidVar.g == null && !"d".equals(qidVar.a)) {
                yg0Var2.setImageBitmap(null);
                if (qidVar.j) {
                    yg0Var2.setBackground(new pu7(false, qidVar.b, qidVar.c, qidVar.d, qidVar.e));
                    return;
                } else if (i3 != 0) {
                    yg0Var2.setBackground(new GradientDrawable(GradientDrawable.Orientation.BL_TR, new int[]{i4 | (-16777216), i3 | (-16777216)}));
                    return;
                } else {
                    yg0Var2.setBackgroundColor(i4 | (-16777216));
                    return;
                }
            }
            if (i2 != 0) {
                pu7 pu7Var2 = new pu7(false, qidVar.b, qidVar.c, qidVar.d, qidVar.e);
                if (qidVar.h >= 0.0f) {
                    yg0Var2.setBackground(new pu7(false, qidVar.b, qidVar.c, qidVar.d, qidVar.e));
                    if (Build.VERSION.SDK_INT >= 29) {
                        yg0Var2.getImageReceiver().O(BlendMode.SOFT_LIGHT);
                    }
                } else {
                    yg0Var2.getImageReceiver().V(pu7Var2.h);
                }
                X0 = pu7.g(i4, i3, i2, qidVar.e);
            } else {
                yg0Var2.setBackground(new pu7(false, qidVar.b, qidVar.c, 0, 0));
                X0 = cn.X0(i4, false);
            }
            int i5 = X0;
            if ("d".equals(qidVar.a)) {
                Bitmap bitmap = qidVar.l;
                if (bitmap == null) {
                    bitmap = kzb.d(2131623998, 100, 180, -16777216);
                    qidVar.l = bitmap;
                }
                yg0Var2.setImageBitmap(bitmap);
                yg0Var2.getImageReceiver().setAlpha(Math.abs(qidVar.h));
                return;
            }
            TLRPC.PhotoSize y3 = mk4.y(qidVar.g.document.thumbs, 100, false, null, false);
            if (y3 != null) {
                j = y3.size;
            } else {
                j = qidVar.g.document.size;
            }
            yg0Var2.h(1, j, tz5.c(y3, qidVar.g.document), null, qidVar.g, "180_180", null, "jpg");
            yg0Var2.getImageReceiver().setAlpha(Math.abs(qidVar.h));
            if (Build.VERSION.SDK_INT >= 29 && i2 != 0) {
                return;
            }
            yg0Var2.getImageReceiver().r1 = new PorterDuffColorFilter(cn.X0(i5, false), PorterDuff.Mode.SRC_IN);
        } else if (obj instanceof rid) {
            rid ridVar = (rid) obj;
            File file = ridVar.e;
            if (file != null) {
                yg0Var2.p(file.getAbsolutePath(), "180_180", null);
                return;
            }
            File file2 = ridVar.d;
            if (file2 != null) {
                yg0Var2.p(file2.getAbsolutePath(), "180_180", null);
            } else if ("t".equals(ridVar.a)) {
                yg0Var2.setImageDrawable(d7c.Z0(true));
            } else {
                yg0Var2.setImageResource(ridVar.c);
            }
        } else if (obj instanceof p17) {
            p17 p17Var = (p17) obj;
            TLRPC.Photo photo = p17Var.K;
            if (photo != null) {
                TLRPC.PhotoSize y4 = mk4.y(photo.sizes, cn.M(100.0f), false, null, false);
                TLRPC.PhotoSize y5 = mk4.y(p17Var.K.sizes, cn.M(180.0f), false, null, false);
                if (y5 != y4) {
                    photoSize = y5;
                }
                if (photoSize != null) {
                    i = photoSize.size;
                }
                yg0Var2.h(1, i, tz5.i(photoSize, p17Var.K), tz5.i(y4, p17Var.K), p17Var, "180_180", "100_100_b", "jpg");
                return;
            }
            yg0Var2.p(p17Var.D, "180_180", null);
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
        shd shdVar = this.s;
        if (!shdVar.b || !this.c.y) {
            ge0 ge0Var = this.a;
            if (ge0Var.getImageReceiver().A() && ge0Var.getImageReceiver().l1 == 1.0f) {
                return;
            }
        }
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), shdVar.s);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.d.drawableHotspotChanged(motionEvent.getX(), motionEvent.getY());
        return super.onTouchEvent(motionEvent);
    }

    @Override
    public final void updateColors() {
        try {
            int v0 = d7c.v0(null, d7c.c7, false);
            int v02 = d7c.v0(null, d7c.e7, false);
            CheckBox checkBox = this.c;
            if (checkBox != null && (v0 != this.n || v02 != this.r)) {
                this.n = v0;
                this.r = v02;
                checkBox.c(v0, v02);
            }
            invalidate();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
