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
public final class q0d extends FrameLayout implements ssb {
    public final wb0 a;
    public final ImageView b;
    public final CheckBox c;
    public final View d;
    public boolean e;
    public AnimatorSet f;
    public Object h;
    public int n;
    public int r;
    public final r0d s;

    public q0d(r0d r0dVar, Context context) {
        super(context);
        this.s = r0dVar;
        setWillNotDraw(false);
        wb0 wb0Var = new wb0((byte) 11, context, this);
        this.a = wb0Var;
        addView(wb0Var, rxe.e(-1, -1, 51));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setImageResource(2131231278);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, rxe.e(-1, -1, 51));
        View view = new View(context);
        this.d = view;
        view.setBackgroundDrawable(zsb.L0(false));
        addView(view, rxe.c(-1.0f, -1));
        CheckBox checkBox = new CheckBox(context, 2131232695);
        this.c = checkBox;
        checkBox.setVisibility(4);
        checkBox.c(zsb.w0(null, zsb.i7, false), zsb.w0(null, zsb.k7, false));
        addView(checkBox, rxe.d(22, 22.0f, 53, 0.0f, 2.0f, 2.0f, 0.0f));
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
            TLRPC.PhotoSize x = ud4.x(tL_wallPaper.document.thumbs, gl.M(100.0f), false, null, false);
            TLRPC.PhotoSize x2 = ud4.x(tL_wallPaper.document.thumbs, gl.M(180.0f), false, null, false);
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
                    sk7 sk7Var = new sk7(wallPaperSettings2.background_color, wallPaperSettings2.second_background_color, wallPaperSettings2.third_background_color, wallPaperSettings2.fourth_background_color, true, false);
                    if (tL_wallPaper.settings.intensity < 0 && zsb.I.o()) {
                        ne0Var2.getImageReceiver().W(sk7Var.k);
                    } else {
                        ne0Var2.setBackground(sk7Var);
                        if (Build.VERSION.SDK_INT >= 29) {
                            ne0Var2.getImageReceiver().P(BlendMode.SOFT_LIGHT);
                        }
                    }
                    TLRPC.WallPaperSettings wallPaperSettings3 = tL_wallPaper.settings;
                    V02 = sk7.g(wallPaperSettings3.background_color, wallPaperSettings3.second_background_color, wallPaperSettings3.third_background_color, wallPaperSettings3.fourth_background_color);
                } else {
                    ne0Var2.setBackgroundColor(zsb.Y0(wallPaperSettings.background_color));
                    V02 = gl.V0(tL_wallPaper.settings.background_color, false);
                }
                if (Build.VERSION.SDK_INT < 29 || tL_wallPaper.settings.third_background_color == 0) {
                    ne0Var2.getImageReceiver().p1 = new PorterDuffColorFilter(gl.V0(V02, false), PorterDuff.Mode.SRC_IN);
                }
                TLRPC.Document document = tL_wallPaper.document;
                long j3 = j2;
                if (photoSize != null) {
                    iq5 c = iq5.c(photoSize, document);
                    iq5 c2 = iq5.c(x, tL_wallPaper.document);
                    ne0Var = ne0Var2;
                    ne0Var.i(1, j3, c, c2, tL_wallPaper, "180_180", null, "jpg");
                } else {
                    iq5 c3 = iq5.c(x, document);
                    ne0Var = ne0Var2;
                    ne0Var.i(1, j3, c3, null, tL_wallPaper, "180_180", null, "jpg");
                }
                ne0Var.getImageReceiver().setAlpha(Math.abs(tL_wallPaper.settings.intensity) / 100.0f);
                return;
            }
            TLRPC.Document document2 = tL_wallPaper.document;
            if (photoSize != null) {
                ne0Var2.i(1, j2, iq5.c(photoSize, document2), iq5.c(x, tL_wallPaper.document), tL_wallPaper, "180_180", "100_100_b", "jpg");
                return;
            }
            ne0Var2.i(1, j2, iq5.b(document2), iq5.c(x, tL_wallPaper.document), tL_wallPaper, "180_180", "100_100_b", "jpg");
        } else if (obj instanceof l1d) {
            l1d l1dVar = (l1d) obj;
            int i2 = l1dVar.d;
            int i3 = l1dVar.c;
            int i4 = l1dVar.b;
            if (l1dVar.g == null && !"d".equals(l1dVar.a)) {
                ne0Var2.setImageBitmap(null);
                if (l1dVar.j) {
                    ne0Var2.setBackground(new sk7(l1dVar.b, l1dVar.c, l1dVar.d, l1dVar.e, true, false));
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
                sk7 sk7Var2 = new sk7(l1dVar.b, l1dVar.c, l1dVar.d, l1dVar.e, true, false);
                if (l1dVar.h >= 0.0f) {
                    ne0Var2.setBackground(new sk7(l1dVar.b, l1dVar.c, l1dVar.d, l1dVar.e, true, false));
                    if (Build.VERSION.SDK_INT >= 29) {
                        ne0Var2.getImageReceiver().P(BlendMode.SOFT_LIGHT);
                    }
                } else {
                    ne0Var2.getImageReceiver().W(sk7Var2.k);
                }
                V0 = sk7.g(i4, i3, i2, l1dVar.e);
            } else {
                ne0Var2.setBackground(new sk7(l1dVar.b, l1dVar.c, 0, 0, true, false));
                V0 = gl.V0(i4, false);
            }
            int i5 = V0;
            if ("d".equals(l1dVar.a)) {
                Bitmap bitmap = l1dVar.l;
                if (bitmap == null) {
                    bitmap = glb.d(2131623998, 100, 180, -16777216);
                    l1dVar.l = bitmap;
                }
                ne0Var2.setImageBitmap(bitmap);
                ne0Var2.getImageReceiver().setAlpha(Math.abs(l1dVar.h));
                return;
            }
            TLRPC.PhotoSize x3 = ud4.x(l1dVar.g.document.thumbs, 100, false, null, false);
            if (x3 != null) {
                j = x3.size;
            } else {
                j = l1dVar.g.document.size;
            }
            ne0Var2.i(1, j, iq5.c(x3, l1dVar.g.document), null, l1dVar.g, "180_180", null, "jpg");
            ne0Var2.getImageReceiver().setAlpha(Math.abs(l1dVar.h));
            if (Build.VERSION.SDK_INT >= 29 && i2 != 0) {
                return;
            }
            ne0Var2.getImageReceiver().p1 = new PorterDuffColorFilter(gl.V0(i5, false), PorterDuff.Mode.SRC_IN);
        } else if (obj instanceof m1d) {
            m1d m1dVar = (m1d) obj;
            File file = m1dVar.e;
            if (file != null) {
                ne0Var2.p(file.getAbsolutePath(), "180_180", null);
                return;
            }
            File file2 = m1dVar.d;
            if (file2 != null) {
                ne0Var2.p(file2.getAbsolutePath(), "180_180", null);
            } else if ("t".equals(m1dVar.a)) {
                ne0Var2.setImageDrawable(zsb.X0(true));
            } else {
                ne0Var2.setImageResource(m1dVar.c);
            }
        } else if (obj instanceof vr6) {
            vr6 vr6Var = (vr6) obj;
            TLRPC.Photo photo = vr6Var.K;
            if (photo != null) {
                TLRPC.PhotoSize x4 = ud4.x(photo.sizes, gl.M(100.0f), false, null, false);
                TLRPC.PhotoSize x5 = ud4.x(vr6Var.K.sizes, gl.M(180.0f), false, null, false);
                if (x5 != x4) {
                    photoSize = x5;
                }
                if (photoSize != null) {
                    i = photoSize.size;
                }
                ne0Var2.i(1, i, iq5.i(photoSize, vr6Var.K), iq5.i(x4, vr6Var.K), vr6Var, "180_180", "100_100_b", "jpg");
                return;
            }
            ne0Var2.p(vr6Var.D, "180_180", null);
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
        r0d r0dVar = this.s;
        if (!r0dVar.b || !this.c.y) {
            wb0 wb0Var = this.a;
            if (wb0Var.getImageReceiver().B() && wb0Var.getImageReceiver().i1 == 1.0f) {
                return;
            }
        }
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), r0dVar.s);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.d.drawableHotspotChanged(motionEvent.getX(), motionEvent.getY());
        return super.onTouchEvent(motionEvent);
    }

    @Override
    public final void updateColors() {
        try {
            int w0 = zsb.w0(null, zsb.i7, false);
            int w02 = zsb.w0(null, zsb.k7, false);
            CheckBox checkBox = this.c;
            if (checkBox != null && (w0 != this.n || w02 != this.r)) {
                this.n = w0;
                this.r = w02;
                checkBox.c(w0, w02);
            }
            invalidate();
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
