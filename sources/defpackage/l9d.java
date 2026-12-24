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
public final class l9d extends FrameLayout implements h0c {
    public final vc0 a;
    public final ImageView b;
    public final CheckBox c;
    public final View d;
    public boolean e;
    public AnimatorSet f;
    public Object h;
    public int n;
    public int r;
    public final m9d s;

    public l9d(m9d m9dVar, Context context) {
        super(context);
        this.s = m9dVar;
        setWillNotDraw(false);
        vc0 vc0Var = new vc0((byte) 11, context, this);
        this.a = vc0Var;
        addView(vc0Var, o6f.e(-1, -1, 51));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setImageResource(2131231280);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, o6f.e(-1, -1, 51));
        View view = new View(context);
        this.d = view;
        view.setBackgroundDrawable(p0c.L0(false));
        addView(view, o6f.c(-1.0f, -1));
        CheckBox checkBox = new CheckBox(context, 2131232706);
        this.c = checkBox;
        checkBox.setVisibility(4);
        checkBox.c(p0c.v0(null, p0c.c7, false), p0c.v0(null, p0c.e7, false));
        addView(checkBox, o6f.d(22, 22.0f, 53, 0.0f, 2.0f, 2.0f, 0.0f));
    }

    public final void a(Object obj, Object obj2) {
        boolean z;
        int X0;
        long j;
        long j2;
        int X02;
        mf0 mf0Var;
        this.h = obj;
        mf0 mf0Var2 = this.a;
        int i = 0;
        mf0Var2.setVisibility(0);
        this.b.setVisibility(4);
        TLRPC.PhotoSize photoSize = null;
        mf0Var2.setBackgroundDrawable(null);
        mf0Var2.getImageReceiver().o1 = null;
        mf0Var2.getImageReceiver().setAlpha(1.0f);
        mf0Var2.getImageReceiver().O(null);
        mf0Var2.getImageReceiver().U(null);
        if (obj == obj2) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
        if (obj instanceof TLRPC.TL_wallPaper) {
            TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) obj;
            TLRPC.PhotoSize y = uf4.y(tL_wallPaper.document.thumbs, bm.M(100.0f), false, null, false);
            TLRPC.PhotoSize y2 = uf4.y(tL_wallPaper.document.thumbs, bm.M(180.0f), false, null, false);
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
                    cp7 cp7Var = new cp7(false, wallPaperSettings2.background_color, wallPaperSettings2.second_background_color, wallPaperSettings2.third_background_color, wallPaperSettings2.fourth_background_color);
                    if (tL_wallPaper.settings.intensity < 0 && p0c.I.o()) {
                        mf0Var2.getImageReceiver().U(cp7Var.h);
                    } else {
                        mf0Var2.setBackground(cp7Var);
                        if (Build.VERSION.SDK_INT >= 29) {
                            mf0Var2.getImageReceiver().O(BlendMode.SOFT_LIGHT);
                        }
                    }
                    TLRPC.WallPaperSettings wallPaperSettings3 = tL_wallPaper.settings;
                    X02 = cp7.g(wallPaperSettings3.background_color, wallPaperSettings3.second_background_color, wallPaperSettings3.third_background_color, wallPaperSettings3.fourth_background_color);
                } else {
                    mf0Var2.setBackgroundColor(p0c.Z0(wallPaperSettings.background_color));
                    X02 = bm.X0(tL_wallPaper.settings.background_color, false);
                }
                if (Build.VERSION.SDK_INT < 29 || tL_wallPaper.settings.third_background_color == 0) {
                    mf0Var2.getImageReceiver().o1 = new PorterDuffColorFilter(bm.X0(X02, false), PorterDuff.Mode.SRC_IN);
                }
                TLRPC.Document document = tL_wallPaper.document;
                long j3 = j2;
                if (photoSize != null) {
                    gu5 c = gu5.c(photoSize, document);
                    gu5 c2 = gu5.c(y, tL_wallPaper.document);
                    mf0Var = mf0Var2;
                    mf0Var.i(1, j3, c, c2, tL_wallPaper, "180_180", null, "jpg");
                } else {
                    gu5 c3 = gu5.c(y, document);
                    mf0Var = mf0Var2;
                    mf0Var.i(1, j3, c3, null, tL_wallPaper, "180_180", null, "jpg");
                }
                mf0Var.getImageReceiver().setAlpha(Math.abs(tL_wallPaper.settings.intensity) / 100.0f);
                return;
            }
            TLRPC.Document document2 = tL_wallPaper.document;
            if (photoSize != null) {
                mf0Var2.i(1, j2, gu5.c(photoSize, document2), gu5.c(y, tL_wallPaper.document), tL_wallPaper, "180_180", "100_100_b", "jpg");
                return;
            }
            mf0Var2.i(1, j2, gu5.b(document2), gu5.c(y, tL_wallPaper.document), tL_wallPaper, "180_180", "100_100_b", "jpg");
        } else if (obj instanceof kad) {
            kad kadVar = (kad) obj;
            int i2 = kadVar.d;
            int i3 = kadVar.c;
            int i4 = kadVar.b;
            if (kadVar.g == null && !"d".equals(kadVar.a)) {
                mf0Var2.setImageBitmap(null);
                if (kadVar.j) {
                    mf0Var2.setBackground(new cp7(false, kadVar.b, kadVar.c, kadVar.d, kadVar.e));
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
                cp7 cp7Var2 = new cp7(false, kadVar.b, kadVar.c, kadVar.d, kadVar.e);
                if (kadVar.h >= 0.0f) {
                    mf0Var2.setBackground(new cp7(false, kadVar.b, kadVar.c, kadVar.d, kadVar.e));
                    if (Build.VERSION.SDK_INT >= 29) {
                        mf0Var2.getImageReceiver().O(BlendMode.SOFT_LIGHT);
                    }
                } else {
                    mf0Var2.getImageReceiver().U(cp7Var2.h);
                }
                X0 = cp7.g(i4, i3, i2, kadVar.e);
            } else {
                mf0Var2.setBackground(new cp7(false, kadVar.b, kadVar.c, 0, 0));
                X0 = bm.X0(i4, false);
            }
            int i5 = X0;
            if ("d".equals(kadVar.a)) {
                Bitmap bitmap = kadVar.l;
                if (bitmap == null) {
                    bitmap = usb.d(2131623998, 100, 180, -16777216);
                    kadVar.l = bitmap;
                }
                mf0Var2.setImageBitmap(bitmap);
                mf0Var2.getImageReceiver().setAlpha(Math.abs(kadVar.h));
                return;
            }
            TLRPC.PhotoSize y3 = uf4.y(kadVar.g.document.thumbs, 100, false, null, false);
            if (y3 != null) {
                j = y3.size;
            } else {
                j = kadVar.g.document.size;
            }
            mf0Var2.i(1, j, gu5.c(y3, kadVar.g.document), null, kadVar.g, "180_180", null, "jpg");
            mf0Var2.getImageReceiver().setAlpha(Math.abs(kadVar.h));
            if (Build.VERSION.SDK_INT >= 29 && i2 != 0) {
                return;
            }
            mf0Var2.getImageReceiver().o1 = new PorterDuffColorFilter(bm.X0(i5, false), PorterDuff.Mode.SRC_IN);
        } else if (obj instanceof lad) {
            lad ladVar = (lad) obj;
            File file = ladVar.e;
            if (file != null) {
                mf0Var2.p(file.getAbsolutePath(), "180_180", null);
                return;
            }
            File file2 = ladVar.d;
            if (file2 != null) {
                mf0Var2.p(file2.getAbsolutePath(), "180_180", null);
            } else if ("t".equals(ladVar.a)) {
                mf0Var2.setImageDrawable(p0c.Y0(true));
            } else {
                mf0Var2.setImageResource(ladVar.c);
            }
        } else if (obj instanceof bw6) {
            bw6 bw6Var = (bw6) obj;
            TLRPC.Photo photo = bw6Var.K;
            if (photo != null) {
                TLRPC.PhotoSize y4 = uf4.y(photo.sizes, bm.M(100.0f), false, null, false);
                TLRPC.PhotoSize y5 = uf4.y(bw6Var.K.sizes, bm.M(180.0f), false, null, false);
                if (y5 != y4) {
                    photoSize = y5;
                }
                if (photoSize != null) {
                    i = photoSize.size;
                }
                mf0Var2.i(1, i, gu5.i(photoSize, bw6Var.K), gu5.i(y4, bw6Var.K), bw6Var, "180_180", "100_100_b", "jpg");
                return;
            }
            mf0Var2.p(bw6Var.D, "180_180", null);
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
        m9d m9dVar = this.s;
        if (!m9dVar.b || !this.c.y) {
            vc0 vc0Var = this.a;
            if (vc0Var.getImageReceiver().A() && vc0Var.getImageReceiver().i1 == 1.0f) {
                return;
            }
        }
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), m9dVar.s);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.d.drawableHotspotChanged(motionEvent.getX(), motionEvent.getY());
        return super.onTouchEvent(motionEvent);
    }

    @Override
    public final void updateColors() {
        try {
            int v0 = p0c.v0(null, p0c.c7, false);
            int v02 = p0c.v0(null, p0c.e7, false);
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
