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
public final class tsf extends FrameLayout implements tie {
    public final od0 a;
    public final ImageView b;
    public final CheckBox c;
    public final View d;
    public boolean e;
    public AnimatorSet f;
    public Object h;
    public int n;
    public int r;
    public final usf s;

    public tsf(usf usfVar, Context context) {
        super(context);
        this.s = usfVar;
        setWillNotDraw(false);
        od0 od0Var = new od0((byte) 11, context, this);
        this.a = od0Var;
        addView(od0Var, nqh.e(-1, -1, 51));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setImageResource(2131231281);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, nqh.e(-1, -1, 51));
        View view = new View(context);
        this.d = view;
        view.setBackgroundDrawable(aje.L0(false));
        addView(view, nqh.c(-1.0f, -1));
        CheckBox checkBox = new CheckBox(context, 2131232707);
        this.c = checkBox;
        checkBox.setVisibility(4);
        checkBox.c(aje.v0(null, aje.c7, false), aje.v0(null, aje.e7, false));
        addView(checkBox, nqh.d(22, 22.0f, 53, 0.0f, 2.0f, 2.0f, 0.0f));
    }

    public final void a(Object obj, Object obj2) {
        boolean z;
        int X0;
        long j;
        long j2;
        int X02;
        cg0 cg0Var;
        this.h = obj;
        cg0 cg0Var2 = this.a;
        int i = 0;
        cg0Var2.setVisibility(0);
        this.b.setVisibility(4);
        TLRPC.PhotoSize photoSize = null;
        cg0Var2.setBackgroundDrawable(null);
        cg0Var2.getImageReceiver().r1 = null;
        cg0Var2.getImageReceiver().setAlpha(1.0f);
        cg0Var2.getImageReceiver().O(null);
        cg0Var2.getImageReceiver().U(null);
        if (obj == obj2) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
        if (obj instanceof w1d) {
            w1d w1dVar = (w1d) obj;
            TLRPC.PhotoSize y = og4.y(w1dVar.document.thumbs, nm.M(100.0f), false, null, false);
            TLRPC.PhotoSize y2 = og4.y(w1dVar.document.thumbs, nm.M(180.0f), false, null, false);
            if (y2 != y) {
                photoSize = y2;
            }
            if (photoSize != null) {
                j2 = photoSize.size;
            } else {
                j2 = w1dVar.document.size;
            }
            if (w1dVar.pattern) {
                t1d t1dVar = w1dVar.settings;
                if (t1dVar.third_background_color != 0) {
                    t1d t1dVar2 = w1dVar.settings;
                    wn7 wn7Var = new wn7(false, t1dVar2.background_color, t1dVar2.second_background_color, t1dVar2.third_background_color, t1dVar2.fourth_background_color);
                    if (w1dVar.settings.intensity < 0 && aje.I.o()) {
                        cg0Var2.getImageReceiver().U(wn7Var.h);
                    } else {
                        cg0Var2.setBackground(wn7Var);
                        if (Build.VERSION.SDK_INT >= 29) {
                            cg0Var2.getImageReceiver().O(BlendMode.SOFT_LIGHT);
                        }
                    }
                    t1d t1dVar3 = w1dVar.settings;
                    X02 = wn7.g(t1dVar3.background_color, t1dVar3.second_background_color, t1dVar3.third_background_color, t1dVar3.fourth_background_color);
                } else {
                    cg0Var2.setBackgroundColor(aje.a1(t1dVar.background_color));
                    X02 = nm.X0(w1dVar.settings.background_color, false);
                }
                if (Build.VERSION.SDK_INT < 29 || w1dVar.settings.third_background_color == 0) {
                    cg0Var2.getImageReceiver().r1 = new PorterDuffColorFilter(nm.X0(X02, false), PorterDuff.Mode.SRC_IN);
                }
                TLRPC.Document document = w1dVar.document;
                long j3 = j2;
                if (photoSize != null) {
                    yt5 c = yt5.c(photoSize, document);
                    yt5 c2 = yt5.c(y, w1dVar.document);
                    cg0Var = cg0Var2;
                    cg0Var.h(1, j3, c, c2, w1dVar, "180_180", null, "jpg");
                } else {
                    yt5 c3 = yt5.c(y, document);
                    cg0Var = cg0Var2;
                    cg0Var.h(1, j3, c3, null, w1dVar, "180_180", null, "jpg");
                }
                cg0Var.getImageReceiver().setAlpha(Math.abs(w1dVar.settings.intensity) / 100.0f);
                return;
            }
            TLRPC.Document document2 = w1dVar.document;
            if (photoSize != null) {
                cg0Var2.h(1, j2, yt5.c(photoSize, document2), yt5.c(y, w1dVar.document), w1dVar, "180_180", "100_100_b", "jpg");
                return;
            }
            cg0Var2.h(1, j2, yt5.b(document2), yt5.c(y, w1dVar.document), w1dVar, "180_180", "100_100_b", "jpg");
        } else if (obj instanceof qtf) {
            qtf qtfVar = (qtf) obj;
            int i2 = qtfVar.d;
            int i3 = qtfVar.c;
            int i4 = qtfVar.b;
            if (qtfVar.g == null && !"d".equals(qtfVar.a)) {
                cg0Var2.setImageBitmap(null);
                if (qtfVar.j) {
                    cg0Var2.setBackground(new wn7(false, qtfVar.b, qtfVar.c, qtfVar.d, qtfVar.e));
                    return;
                } else if (i3 != 0) {
                    cg0Var2.setBackground(new GradientDrawable(GradientDrawable.Orientation.BL_TR, new int[]{i4 | (-16777216), i3 | (-16777216)}));
                    return;
                } else {
                    cg0Var2.setBackgroundColor(i4 | (-16777216));
                    return;
                }
            }
            if (i2 != 0) {
                wn7 wn7Var2 = new wn7(false, qtfVar.b, qtfVar.c, qtfVar.d, qtfVar.e);
                if (qtfVar.h >= 0.0f) {
                    cg0Var2.setBackground(new wn7(false, qtfVar.b, qtfVar.c, qtfVar.d, qtfVar.e));
                    if (Build.VERSION.SDK_INT >= 29) {
                        cg0Var2.getImageReceiver().O(BlendMode.SOFT_LIGHT);
                    }
                } else {
                    cg0Var2.getImageReceiver().U(wn7Var2.h);
                }
                X0 = wn7.g(i4, i3, i2, qtfVar.e);
            } else {
                cg0Var2.setBackground(new wn7(false, qtfVar.b, qtfVar.c, 0, 0));
                X0 = nm.X0(i4, false);
            }
            int i5 = X0;
            if ("d".equals(qtfVar.a)) {
                Bitmap bitmap = qtfVar.l;
                if (bitmap == null) {
                    bitmap = mob.d(2131623998, 100, 180, -16777216);
                    qtfVar.l = bitmap;
                }
                cg0Var2.setImageBitmap(bitmap);
                cg0Var2.getImageReceiver().setAlpha(Math.abs(qtfVar.h));
                return;
            }
            TLRPC.PhotoSize y3 = og4.y(qtfVar.g.document.thumbs, 100, false, null, false);
            if (y3 != null) {
                j = y3.size;
            } else {
                j = qtfVar.g.document.size;
            }
            cg0Var2.h(1, j, yt5.c(y3, qtfVar.g.document), null, qtfVar.g, "180_180", null, "jpg");
            cg0Var2.getImageReceiver().setAlpha(Math.abs(qtfVar.h));
            if (Build.VERSION.SDK_INT >= 29 && i2 != 0) {
                return;
            }
            cg0Var2.getImageReceiver().r1 = new PorterDuffColorFilter(nm.X0(i5, false), PorterDuff.Mode.SRC_IN);
        } else if (obj instanceof rtf) {
            rtf rtfVar = (rtf) obj;
            File file = rtfVar.e;
            if (file != null) {
                cg0Var2.p(file.getAbsolutePath(), "180_180", null);
                return;
            }
            File file2 = rtfVar.d;
            if (file2 != null) {
                cg0Var2.p(file2.getAbsolutePath(), "180_180", null);
            } else if ("t".equals(rtfVar.a)) {
                cg0Var2.setImageDrawable(aje.Z0(true));
            } else {
                cg0Var2.setImageResource(rtfVar.c);
            }
        } else if (obj instanceof yu6) {
            yu6 yu6Var = (yu6) obj;
            TLRPC.Photo photo = yu6Var.K;
            if (photo != null) {
                TLRPC.PhotoSize y4 = og4.y(photo.sizes, nm.M(100.0f), false, null, false);
                TLRPC.PhotoSize y5 = og4.y(yu6Var.K.sizes, nm.M(180.0f), false, null, false);
                if (y5 != y4) {
                    photoSize = y5;
                }
                if (photoSize != null) {
                    i = photoSize.size;
                }
                cg0Var2.h(1, i, yt5.i(photoSize, yu6Var.K), yt5.i(y4, yu6Var.K), yu6Var, "180_180", "100_100_b", "jpg");
                return;
            }
            cg0Var2.p(yu6Var.D, "180_180", null);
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
        usf usfVar = this.s;
        if (!usfVar.b || !this.c.y) {
            od0 od0Var = this.a;
            if (od0Var.getImageReceiver().A() && od0Var.getImageReceiver().l1 == 1.0f) {
                return;
            }
        }
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), usfVar.s);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.d.drawableHotspotChanged(motionEvent.getX(), motionEvent.getY());
        return super.onTouchEvent(motionEvent);
    }

    @Override
    public final void updateColors() {
        try {
            int v0 = aje.v0(null, aje.c7, false);
            int v02 = aje.v0(null, aje.e7, false);
            CheckBox checkBox = this.c;
            if (checkBox != null && (v0 != this.n || v02 != this.r)) {
                this.n = v0;
                this.r = v02;
                checkBox.c(v0, v02);
            }
            invalidate();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
