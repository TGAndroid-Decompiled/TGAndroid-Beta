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
public final class iyc extends FrameLayout implements tqb {
    public final mc0 a;
    public final ImageView b;
    public final CheckBox c;
    public final View d;
    public boolean e;
    public AnimatorSet f;
    public Object h;
    public int n;
    public int r;
    public final jyc s;

    public iyc(jyc jycVar, Context context) {
        super(context);
        this.s = jycVar;
        setWillNotDraw(false);
        mc0 mc0Var = new mc0((byte) 11, context, this);
        this.a = mc0Var;
        addView(mc0Var, dve.e(-1, -1, 51));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setImageResource(2131231276);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, dve.e(-1, -1, 51));
        View view = new View(context);
        this.d = view;
        view.setBackgroundDrawable(brb.L0(false));
        addView(view, dve.c(-1.0f, -1));
        CheckBox checkBox = new CheckBox(context, 2131232693);
        this.c = checkBox;
        checkBox.setVisibility(4);
        checkBox.c(brb.w0(null, brb.i7, false), brb.w0(null, brb.k7, false));
        addView(checkBox, dve.d(22, 22.0f, 53, 0.0f, 2.0f, 2.0f, 0.0f));
    }

    public final void a(Object obj, Object obj2) {
        boolean z;
        int U0;
        long j;
        long j2;
        int U02;
        df0 df0Var;
        this.h = obj;
        df0 df0Var2 = this.a;
        int i = 0;
        df0Var2.setVisibility(0);
        this.b.setVisibility(4);
        TLRPC.PhotoSize photoSize = null;
        df0Var2.setBackgroundDrawable(null);
        df0Var2.getImageReceiver().p1 = null;
        df0Var2.getImageReceiver().setAlpha(1.0f);
        df0Var2.getImageReceiver().P(null);
        df0Var2.getImageReceiver().W(null);
        if (obj == obj2) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
        if (obj instanceof TLRPC.TL_wallPaper) {
            TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) obj;
            TLRPC.PhotoSize w = ad4.w(tL_wallPaper.document.thumbs, hm.L(100.0f), false, null, false);
            TLRPC.PhotoSize w2 = ad4.w(tL_wallPaper.document.thumbs, hm.L(180.0f), false, null, false);
            if (w2 != w) {
                photoSize = w2;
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
                    lj7 lj7Var = new lj7(wallPaperSettings2.background_color, wallPaperSettings2.second_background_color, wallPaperSettings2.third_background_color, wallPaperSettings2.fourth_background_color, true, false);
                    if (tL_wallPaper.settings.intensity < 0 && brb.I.o()) {
                        df0Var2.getImageReceiver().W(lj7Var.k);
                    } else {
                        df0Var2.setBackground(lj7Var);
                        if (Build.VERSION.SDK_INT >= 29) {
                            df0Var2.getImageReceiver().P(BlendMode.SOFT_LIGHT);
                        }
                    }
                    TLRPC.WallPaperSettings wallPaperSettings3 = tL_wallPaper.settings;
                    U02 = lj7.g(wallPaperSettings3.background_color, wallPaperSettings3.second_background_color, wallPaperSettings3.third_background_color, wallPaperSettings3.fourth_background_color);
                } else {
                    df0Var2.setBackgroundColor(brb.Y0(wallPaperSettings.background_color));
                    U02 = hm.U0(tL_wallPaper.settings.background_color, false);
                }
                if (Build.VERSION.SDK_INT < 29 || tL_wallPaper.settings.third_background_color == 0) {
                    df0Var2.getImageReceiver().p1 = new PorterDuffColorFilter(hm.U0(U02, false), PorterDuff.Mode.SRC_IN);
                }
                TLRPC.Document document = tL_wallPaper.document;
                long j3 = j2;
                if (photoSize != null) {
                    ep5 c = ep5.c(photoSize, document);
                    ep5 c2 = ep5.c(w, tL_wallPaper.document);
                    df0Var = df0Var2;
                    df0Var.i(1, j3, c, c2, tL_wallPaper, "180_180", null, "jpg");
                } else {
                    ep5 c3 = ep5.c(w, document);
                    df0Var = df0Var2;
                    df0Var.i(1, j3, c3, null, tL_wallPaper, "180_180", null, "jpg");
                }
                df0Var.getImageReceiver().setAlpha(Math.abs(tL_wallPaper.settings.intensity) / 100.0f);
                return;
            }
            TLRPC.Document document2 = tL_wallPaper.document;
            if (photoSize != null) {
                df0Var2.i(1, j2, ep5.c(photoSize, document2), ep5.c(w, tL_wallPaper.document), tL_wallPaper, "180_180", "100_100_b", "jpg");
                return;
            }
            df0Var2.i(1, j2, ep5.b(document2), ep5.c(w, tL_wallPaper.document), tL_wallPaper, "180_180", "100_100_b", "jpg");
        } else if (obj instanceof ezc) {
            ezc ezcVar = (ezc) obj;
            int i2 = ezcVar.d;
            int i3 = ezcVar.c;
            int i4 = ezcVar.b;
            if (ezcVar.g == null && !"d".equals(ezcVar.a)) {
                df0Var2.setImageBitmap(null);
                if (ezcVar.j) {
                    df0Var2.setBackground(new lj7(ezcVar.b, ezcVar.c, ezcVar.d, ezcVar.e, true, false));
                    return;
                } else if (i3 != 0) {
                    df0Var2.setBackground(new GradientDrawable(GradientDrawable.Orientation.BL_TR, new int[]{i4 | (-16777216), i3 | (-16777216)}));
                    return;
                } else {
                    df0Var2.setBackgroundColor(i4 | (-16777216));
                    return;
                }
            }
            if (i2 != 0) {
                lj7 lj7Var2 = new lj7(ezcVar.b, ezcVar.c, ezcVar.d, ezcVar.e, true, false);
                if (ezcVar.h >= 0.0f) {
                    df0Var2.setBackground(new lj7(ezcVar.b, ezcVar.c, ezcVar.d, ezcVar.e, true, false));
                    if (Build.VERSION.SDK_INT >= 29) {
                        df0Var2.getImageReceiver().P(BlendMode.SOFT_LIGHT);
                    }
                } else {
                    df0Var2.getImageReceiver().W(lj7Var2.k);
                }
                U0 = lj7.g(i4, i3, i2, ezcVar.e);
            } else {
                df0Var2.setBackground(new lj7(ezcVar.b, ezcVar.c, 0, 0, true, false));
                U0 = hm.U0(i4, false);
            }
            int i5 = U0;
            if ("d".equals(ezcVar.a)) {
                Bitmap bitmap = ezcVar.l;
                if (bitmap == null) {
                    bitmap = hjb.d(2131623998, 100, 180, -16777216);
                    ezcVar.l = bitmap;
                }
                df0Var2.setImageBitmap(bitmap);
                df0Var2.getImageReceiver().setAlpha(Math.abs(ezcVar.h));
                return;
            }
            TLRPC.PhotoSize w3 = ad4.w(ezcVar.g.document.thumbs, 100, false, null, false);
            if (w3 != null) {
                j = w3.size;
            } else {
                j = ezcVar.g.document.size;
            }
            df0Var2.i(1, j, ep5.c(w3, ezcVar.g.document), null, ezcVar.g, "180_180", null, "jpg");
            df0Var2.getImageReceiver().setAlpha(Math.abs(ezcVar.h));
            if (Build.VERSION.SDK_INT >= 29 && i2 != 0) {
                return;
            }
            df0Var2.getImageReceiver().p1 = new PorterDuffColorFilter(hm.U0(i5, false), PorterDuff.Mode.SRC_IN);
        } else if (obj instanceof fzc) {
            fzc fzcVar = (fzc) obj;
            File file = fzcVar.e;
            if (file != null) {
                df0Var2.p(file.getAbsolutePath(), "180_180", null);
                return;
            }
            File file2 = fzcVar.d;
            if (file2 != null) {
                df0Var2.p(file2.getAbsolutePath(), "180_180", null);
            } else if ("t".equals(fzcVar.a)) {
                df0Var2.setImageDrawable(brb.X0(true));
            } else {
                df0Var2.setImageResource(fzcVar.c);
            }
        } else if (obj instanceof pq6) {
            pq6 pq6Var = (pq6) obj;
            TLRPC.Photo photo = pq6Var.K;
            if (photo != null) {
                TLRPC.PhotoSize w4 = ad4.w(photo.sizes, hm.L(100.0f), false, null, false);
                TLRPC.PhotoSize w5 = ad4.w(pq6Var.K.sizes, hm.L(180.0f), false, null, false);
                if (w5 != w4) {
                    photoSize = w5;
                }
                if (photoSize != null) {
                    i = photoSize.size;
                }
                df0Var2.i(1, i, ep5.i(photoSize, pq6Var.K), ep5.i(w4, pq6Var.K), pq6Var, "180_180", "100_100_b", "jpg");
                return;
            }
            df0Var2.p(pq6Var.D, "180_180", null);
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
        jyc jycVar = this.s;
        if (!jycVar.b || !this.c.y) {
            mc0 mc0Var = this.a;
            if (mc0Var.getImageReceiver().B() && mc0Var.getImageReceiver().i1 == 1.0f) {
                return;
            }
        }
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), jycVar.s);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.d.drawableHotspotChanged(motionEvent.getX(), motionEvent.getY());
        return super.onTouchEvent(motionEvent);
    }

    @Override
    public final void updateColors() {
        try {
            int w0 = brb.w0(null, brb.i7, false);
            int w02 = brb.w0(null, brb.k7, false);
            CheckBox checkBox = this.c;
            if (checkBox != null && (w0 != this.n || w02 != this.r)) {
                this.n = w0;
                this.r = w02;
                checkBox.c(w0, w02);
            }
            invalidate();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
