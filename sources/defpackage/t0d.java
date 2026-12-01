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
public final class t0d extends FrameLayout implements vsb {
    public final wb0 a;
    public final ImageView b;
    public final CheckBox c;
    public final View d;
    public boolean e;
    public AnimatorSet f;
    public Object h;
    public int n;
    public int r;
    public final u0d s;

    public t0d(u0d u0dVar, Context context) {
        super(context);
        this.s = u0dVar;
        setWillNotDraw(false);
        wb0 wb0Var = new wb0((byte) 11, context, this);
        this.a = wb0Var;
        addView(wb0Var, uxe.e(-1, -1, 51));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setImageResource(2131231278);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, uxe.e(-1, -1, 51));
        View view = new View(context);
        this.d = view;
        view.setBackgroundDrawable(ctb.L0(false));
        addView(view, uxe.c(-1.0f, -1));
        CheckBox checkBox = new CheckBox(context, 2131232695);
        this.c = checkBox;
        checkBox.setVisibility(4);
        checkBox.c(ctb.w0(null, ctb.i7, false), ctb.w0(null, ctb.k7, false));
        addView(checkBox, uxe.d(22, 22.0f, 53, 0.0f, 2.0f, 2.0f, 0.0f));
    }

    public final void a(Object obj, Object obj2) {
        boolean z;
        int V0;
        long j;
        long j2;
        int V02;
        ne0 ne0Var;
        this.h = obj;
        ne0 ne0Var2 = this.a;
        int i = 0;
        ne0Var2.setVisibility(0);
        this.b.setVisibility(4);
        TLRPC.PhotoSize photoSize = null;
        ne0Var2.setBackgroundDrawable(null);
        ne0Var2.getImageReceiver().p1 = null;
        ne0Var2.getImageReceiver().setAlpha(1.0f);
        ne0Var2.getImageReceiver().P(null);
        ne0Var2.getImageReceiver().W(null);
        if (obj == obj2) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
        if (obj instanceof TLRPC.TL_wallPaper) {
            TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) obj;
            TLRPC.PhotoSize x = vd4.x(tL_wallPaper.document.thumbs, gl.M(100.0f), false, null, false);
            TLRPC.PhotoSize x2 = vd4.x(tL_wallPaper.document.thumbs, gl.M(180.0f), false, null, false);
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
                    tk7 tk7Var = new tk7(wallPaperSettings2.background_color, wallPaperSettings2.second_background_color, wallPaperSettings2.third_background_color, wallPaperSettings2.fourth_background_color, true, false);
                    if (tL_wallPaper.settings.intensity < 0 && ctb.I.o()) {
                        ne0Var2.getImageReceiver().W(tk7Var.k);
                    } else {
                        ne0Var2.setBackground(tk7Var);
                        if (Build.VERSION.SDK_INT >= 29) {
                            ne0Var2.getImageReceiver().P(BlendMode.SOFT_LIGHT);
                        }
                    }
                    TLRPC.WallPaperSettings wallPaperSettings3 = tL_wallPaper.settings;
                    V02 = tk7.g(wallPaperSettings3.background_color, wallPaperSettings3.second_background_color, wallPaperSettings3.third_background_color, wallPaperSettings3.fourth_background_color);
                } else {
                    ne0Var2.setBackgroundColor(ctb.Y0(wallPaperSettings.background_color));
                    V02 = gl.V0(tL_wallPaper.settings.background_color, false);
                }
                if (Build.VERSION.SDK_INT < 29 || tL_wallPaper.settings.third_background_color == 0) {
                    ne0Var2.getImageReceiver().p1 = new PorterDuffColorFilter(gl.V0(V02, false), PorterDuff.Mode.SRC_IN);
                }
                TLRPC.Document document = tL_wallPaper.document;
                long j3 = j2;
                if (photoSize != null) {
                    jq5 c = jq5.c(photoSize, document);
                    jq5 c2 = jq5.c(x, tL_wallPaper.document);
                    ne0Var = ne0Var2;
                    ne0Var.i(1, j3, c, c2, tL_wallPaper, "180_180", null, "jpg");
                } else {
                    jq5 c3 = jq5.c(x, document);
                    ne0Var = ne0Var2;
                    ne0Var.i(1, j3, c3, null, tL_wallPaper, "180_180", null, "jpg");
                }
                ne0Var.getImageReceiver().setAlpha(Math.abs(tL_wallPaper.settings.intensity) / 100.0f);
                return;
            }
            TLRPC.Document document2 = tL_wallPaper.document;
            if (photoSize != null) {
                ne0Var2.i(1, j2, jq5.c(photoSize, document2), jq5.c(x, tL_wallPaper.document), tL_wallPaper, "180_180", "100_100_b", "jpg");
                return;
            }
            ne0Var2.i(1, j2, jq5.b(document2), jq5.c(x, tL_wallPaper.document), tL_wallPaper, "180_180", "100_100_b", "jpg");
        } else if (obj instanceof o1d) {
            o1d o1dVar = (o1d) obj;
            int i2 = o1dVar.d;
            int i3 = o1dVar.c;
            int i4 = o1dVar.b;
            if (o1dVar.g == null && !"d".equals(o1dVar.a)) {
                ne0Var2.setImageBitmap(null);
                if (o1dVar.j) {
                    ne0Var2.setBackground(new tk7(o1dVar.b, o1dVar.c, o1dVar.d, o1dVar.e, true, false));
                    return;
                } else if (i3 != 0) {
                    ne0Var2.setBackground(new GradientDrawable(GradientDrawable.Orientation.BL_TR, new int[]{i4 | (-16777216), i3 | (-16777216)}));
                    return;
                } else {
                    ne0Var2.setBackgroundColor(i4 | (-16777216));
                    return;
                }
            }
            if (i2 != 0) {
                tk7 tk7Var2 = new tk7(o1dVar.b, o1dVar.c, o1dVar.d, o1dVar.e, true, false);
                if (o1dVar.h >= 0.0f) {
                    ne0Var2.setBackground(new tk7(o1dVar.b, o1dVar.c, o1dVar.d, o1dVar.e, true, false));
                    if (Build.VERSION.SDK_INT >= 29) {
                        ne0Var2.getImageReceiver().P(BlendMode.SOFT_LIGHT);
                    }
                } else {
                    ne0Var2.getImageReceiver().W(tk7Var2.k);
                }
                V0 = tk7.g(i4, i3, i2, o1dVar.e);
            } else {
                ne0Var2.setBackground(new tk7(o1dVar.b, o1dVar.c, 0, 0, true, false));
                V0 = gl.V0(i4, false);
            }
            int i5 = V0;
            if ("d".equals(o1dVar.a)) {
                Bitmap bitmap = o1dVar.l;
                if (bitmap == null) {
                    bitmap = jlb.d(2131623998, 100, 180, -16777216);
                    o1dVar.l = bitmap;
                }
                ne0Var2.setImageBitmap(bitmap);
                ne0Var2.getImageReceiver().setAlpha(Math.abs(o1dVar.h));
                return;
            }
            TLRPC.PhotoSize x3 = vd4.x(o1dVar.g.document.thumbs, 100, false, null, false);
            if (x3 != null) {
                j = x3.size;
            } else {
                j = o1dVar.g.document.size;
            }
            ne0Var2.i(1, j, jq5.c(x3, o1dVar.g.document), null, o1dVar.g, "180_180", null, "jpg");
            ne0Var2.getImageReceiver().setAlpha(Math.abs(o1dVar.h));
            if (Build.VERSION.SDK_INT >= 29 && i2 != 0) {
                return;
            }
            ne0Var2.getImageReceiver().p1 = new PorterDuffColorFilter(gl.V0(i5, false), PorterDuff.Mode.SRC_IN);
        } else if (obj instanceof p1d) {
            p1d p1dVar = (p1d) obj;
            File file = p1dVar.e;
            if (file != null) {
                ne0Var2.p(file.getAbsolutePath(), "180_180", null);
                return;
            }
            File file2 = p1dVar.d;
            if (file2 != null) {
                ne0Var2.p(file2.getAbsolutePath(), "180_180", null);
            } else if ("t".equals(p1dVar.a)) {
                ne0Var2.setImageDrawable(ctb.X0(true));
            } else {
                ne0Var2.setImageResource(p1dVar.c);
            }
        } else if (obj instanceof wr6) {
            wr6 wr6Var = (wr6) obj;
            TLRPC.Photo photo = wr6Var.K;
            if (photo != null) {
                TLRPC.PhotoSize x4 = vd4.x(photo.sizes, gl.M(100.0f), false, null, false);
                TLRPC.PhotoSize x5 = vd4.x(wr6Var.K.sizes, gl.M(180.0f), false, null, false);
                if (x5 != x4) {
                    photoSize = x5;
                }
                if (photoSize != null) {
                    i = photoSize.size;
                }
                ne0Var2.i(1, i, jq5.i(photoSize, wr6Var.K), jq5.i(x4, wr6Var.K), wr6Var, "180_180", "100_100_b", "jpg");
                return;
            }
            ne0Var2.p(wr6Var.D, "180_180", null);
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
        u0d u0dVar = this.s;
        if (!u0dVar.b || !this.c.y) {
            wb0 wb0Var = this.a;
            if (wb0Var.getImageReceiver().B() && wb0Var.getImageReceiver().i1 == 1.0f) {
                return;
            }
        }
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), u0dVar.s);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.d.drawableHotspotChanged(motionEvent.getX(), motionEvent.getY());
        return super.onTouchEvent(motionEvent);
    }

    @Override
    public final void updateColors() {
        try {
            int w0 = ctb.w0(null, ctb.i7, false);
            int w02 = ctb.w0(null, ctb.k7, false);
            CheckBox checkBox = this.c;
            if (checkBox != null && (w0 != this.n || w02 != this.r)) {
                this.n = w0;
                this.r = w02;
                checkBox.c(w0, w02);
            }
            invalidate();
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
