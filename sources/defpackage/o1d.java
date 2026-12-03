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
public final class o1d extends FrameLayout implements otb {
    public final jc0 a;
    public final ImageView b;
    public final CheckBox c;
    public final View d;
    public boolean e;
    public AnimatorSet f;
    public Object h;
    public int n;
    public int r;
    public final p1d s;

    public o1d(p1d p1dVar, Context context) {
        super(context);
        this.s = p1dVar;
        setWillNotDraw(false);
        jc0 jc0Var = new jc0((byte) 11, context, this);
        this.a = jc0Var;
        addView(jc0Var, sye.e(-1, -1, 51));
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
        af0 af0Var;
        this.h = obj;
        af0 af0Var2 = this.a;
        int i = 0;
        af0Var2.setVisibility(0);
        this.b.setVisibility(4);
        TLRPC.PhotoSize photoSize = null;
        af0Var2.setBackgroundDrawable(null);
        af0Var2.getImageReceiver().p1 = null;
        af0Var2.getImageReceiver().setAlpha(1.0f);
        af0Var2.getImageReceiver().P(null);
        af0Var2.getImageReceiver().W(null);
        if (obj == obj2) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
        if (obj instanceof TLRPC.TL_wallPaper) {
            TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) obj;
            TLRPC.PhotoSize x = pe4.x(tL_wallPaper.document.thumbs, ol.M(100.0f), false, null, false);
            TLRPC.PhotoSize x2 = pe4.x(tL_wallPaper.document.thumbs, ol.M(180.0f), false, null, false);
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
                    ml7 ml7Var = new ml7(false, wallPaperSettings2.background_color, wallPaperSettings2.second_background_color, wallPaperSettings2.third_background_color, wallPaperSettings2.fourth_background_color);
                    if (tL_wallPaper.settings.intensity < 0 && wtb.I.o()) {
                        af0Var2.getImageReceiver().W(ml7Var.h);
                    } else {
                        af0Var2.setBackground(ml7Var);
                        if (Build.VERSION.SDK_INT >= 29) {
                            af0Var2.getImageReceiver().P(BlendMode.SOFT_LIGHT);
                        }
                    }
                    TLRPC.WallPaperSettings wallPaperSettings3 = tL_wallPaper.settings;
                    V02 = ml7.f(wallPaperSettings3.background_color, wallPaperSettings3.second_background_color, wallPaperSettings3.third_background_color, wallPaperSettings3.fourth_background_color);
                } else {
                    af0Var2.setBackgroundColor(wtb.Y0(wallPaperSettings.background_color));
                    V02 = ol.V0(tL_wallPaper.settings.background_color, false);
                }
                if (Build.VERSION.SDK_INT < 29 || tL_wallPaper.settings.third_background_color == 0) {
                    af0Var2.getImageReceiver().p1 = new PorterDuffColorFilter(ol.V0(V02, false), PorterDuff.Mode.SRC_IN);
                }
                TLRPC.Document document = tL_wallPaper.document;
                long j3 = j2;
                if (photoSize != null) {
                    cr5 c = cr5.c(photoSize, document);
                    cr5 c2 = cr5.c(x, tL_wallPaper.document);
                    af0Var = af0Var2;
                    af0Var.i(1, j3, c, c2, tL_wallPaper, "180_180", null, "jpg");
                } else {
                    cr5 c3 = cr5.c(x, document);
                    af0Var = af0Var2;
                    af0Var.i(1, j3, c3, null, tL_wallPaper, "180_180", null, "jpg");
                }
                af0Var.getImageReceiver().setAlpha(Math.abs(tL_wallPaper.settings.intensity) / 100.0f);
                return;
            }
            TLRPC.Document document2 = tL_wallPaper.document;
            if (photoSize != null) {
                af0Var2.i(1, j2, cr5.c(photoSize, document2), cr5.c(x, tL_wallPaper.document), tL_wallPaper, "180_180", "100_100_b", "jpg");
                return;
            }
            af0Var2.i(1, j2, cr5.b(document2), cr5.c(x, tL_wallPaper.document), tL_wallPaper, "180_180", "100_100_b", "jpg");
        } else if (obj instanceof n2d) {
            n2d n2dVar = (n2d) obj;
            int i2 = n2dVar.d;
            int i3 = n2dVar.c;
            int i4 = n2dVar.b;
            if (n2dVar.g == null && !"d".equals(n2dVar.a)) {
                af0Var2.setImageBitmap(null);
                if (n2dVar.j) {
                    af0Var2.setBackground(new ml7(false, n2dVar.b, n2dVar.c, n2dVar.d, n2dVar.e));
                    return;
                } else if (i3 != 0) {
                    af0Var2.setBackground(new GradientDrawable(GradientDrawable.Orientation.BL_TR, new int[]{i4 | (-16777216), i3 | (-16777216)}));
                    return;
                } else {
                    af0Var2.setBackgroundColor(i4 | (-16777216));
                    return;
                }
            }
            if (i2 != 0) {
                ml7 ml7Var2 = new ml7(false, n2dVar.b, n2dVar.c, n2dVar.d, n2dVar.e);
                if (n2dVar.h >= 0.0f) {
                    af0Var2.setBackground(new ml7(false, n2dVar.b, n2dVar.c, n2dVar.d, n2dVar.e));
                    if (Build.VERSION.SDK_INT >= 29) {
                        af0Var2.getImageReceiver().P(BlendMode.SOFT_LIGHT);
                    }
                } else {
                    af0Var2.getImageReceiver().W(ml7Var2.h);
                }
                V0 = ml7.f(i4, i3, i2, n2dVar.e);
            } else {
                af0Var2.setBackground(new ml7(false, n2dVar.b, n2dVar.c, 0, 0));
                V0 = ol.V0(i4, false);
            }
            int i5 = V0;
            if ("d".equals(n2dVar.a)) {
                Bitmap bitmap = n2dVar.l;
                if (bitmap == null) {
                    bitmap = cmb.d(2131623998, 100, 180, -16777216);
                    n2dVar.l = bitmap;
                }
                af0Var2.setImageBitmap(bitmap);
                af0Var2.getImageReceiver().setAlpha(Math.abs(n2dVar.h));
                return;
            }
            TLRPC.PhotoSize x3 = pe4.x(n2dVar.g.document.thumbs, 100, false, null, false);
            if (x3 != null) {
                j = x3.size;
            } else {
                j = n2dVar.g.document.size;
            }
            af0Var2.i(1, j, cr5.c(x3, n2dVar.g.document), null, n2dVar.g, "180_180", null, "jpg");
            af0Var2.getImageReceiver().setAlpha(Math.abs(n2dVar.h));
            if (Build.VERSION.SDK_INT >= 29 && i2 != 0) {
                return;
            }
            af0Var2.getImageReceiver().p1 = new PorterDuffColorFilter(ol.V0(i5, false), PorterDuff.Mode.SRC_IN);
        } else if (obj instanceof o2d) {
            o2d o2dVar = (o2d) obj;
            File file = o2dVar.e;
            if (file != null) {
                af0Var2.p(file.getAbsolutePath(), "180_180", null);
                return;
            }
            File file2 = o2dVar.d;
            if (file2 != null) {
                af0Var2.p(file2.getAbsolutePath(), "180_180", null);
            } else if ("t".equals(o2dVar.a)) {
                af0Var2.setImageDrawable(wtb.X0(true));
            } else {
                af0Var2.setImageResource(o2dVar.c);
            }
        } else if (obj instanceof os6) {
            os6 os6Var = (os6) obj;
            TLRPC.Photo photo = os6Var.K;
            if (photo != null) {
                TLRPC.PhotoSize x4 = pe4.x(photo.sizes, ol.M(100.0f), false, null, false);
                TLRPC.PhotoSize x5 = pe4.x(os6Var.K.sizes, ol.M(180.0f), false, null, false);
                if (x5 != x4) {
                    photoSize = x5;
                }
                if (photoSize != null) {
                    i = photoSize.size;
                }
                af0Var2.i(1, i, cr5.i(photoSize, os6Var.K), cr5.i(x4, os6Var.K), os6Var, "180_180", "100_100_b", "jpg");
                return;
            }
            af0Var2.p(os6Var.D, "180_180", null);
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
        p1d p1dVar = this.s;
        if (!p1dVar.b || !this.c.y) {
            jc0 jc0Var = this.a;
            if (jc0Var.getImageReceiver().B() && jc0Var.getImageReceiver().i1 == 1.0f) {
                return;
            }
        }
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), p1dVar.s);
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
            ue4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
