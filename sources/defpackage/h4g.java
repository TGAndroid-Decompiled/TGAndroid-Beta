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
public final class h4g extends FrameLayout implements tue {
    public final jd0 a;
    public final ImageView b;
    public final CheckBox c;
    public final View d;
    public boolean e;
    public AnimatorSet f;
    public Object h;
    public int n;
    public int r;
    public final i4g s;

    public h4g(i4g i4gVar, Context context) {
        super(context);
        this.s = i4gVar;
        setWillNotDraw(false);
        jd0 jd0Var = new jd0((byte) 12, context, this);
        this.a = jd0Var;
        addView(jd0Var, g2i.e(-1, -1, 51));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setImageResource(2131231281);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, g2i.e(-1, -1, 51));
        View view = new View(context);
        this.d = view;
        view.setBackgroundDrawable(ave.L0(false));
        addView(view, g2i.c(-1.0f, -1));
        CheckBox checkBox = new CheckBox(context, 2131232707);
        this.c = checkBox;
        checkBox.setVisibility(4);
        checkBox.c(ave.v0(null, ave.c7, false), ave.v0(null, ave.e7, false));
        addView(checkBox, g2i.d(22, 22.0f, 53, 0.0f, 2.0f, 2.0f, 0.0f));
    }

    public final void a(Object obj, Object obj2) {
        boolean z;
        int X0;
        long j;
        long j2;
        int X02;
        wf0 wf0Var;
        this.h = obj;
        wf0 wf0Var2 = this.a;
        int i = 0;
        wf0Var2.setVisibility(0);
        this.b.setVisibility(4);
        TLRPC.PhotoSize photoSize = null;
        wf0Var2.setBackgroundDrawable(null);
        wf0Var2.getImageReceiver().r1 = null;
        wf0Var2.getImageReceiver().setAlpha(1.0f);
        wf0Var2.getImageReceiver().O(null);
        wf0Var2.getImageReceiver().U(null);
        if (obj == obj2) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
        if (obj instanceof mbd) {
            mbd mbdVar = (mbd) obj;
            TLRPC.PhotoSize y = le4.y(mbdVar.document.thumbs, pm.M(100.0f), false, null, false);
            TLRPC.PhotoSize y2 = le4.y(mbdVar.document.thumbs, pm.M(180.0f), false, null, false);
            if (y2 != y) {
                photoSize = y2;
            }
            if (photoSize != null) {
                j2 = photoSize.size;
            } else {
                j2 = mbdVar.document.size;
            }
            if (mbdVar.pattern) {
                jbd jbdVar = mbdVar.settings;
                if (jbdVar.third_background_color != 0) {
                    jbd jbdVar2 = mbdVar.settings;
                    vk7 vk7Var = new vk7(false, jbdVar2.background_color, jbdVar2.second_background_color, jbdVar2.third_background_color, jbdVar2.fourth_background_color);
                    if (mbdVar.settings.intensity < 0 && ave.I.o()) {
                        wf0Var2.getImageReceiver().U(vk7Var.h);
                    } else {
                        wf0Var2.setBackground(vk7Var);
                        if (Build.VERSION.SDK_INT >= 29) {
                            wf0Var2.getImageReceiver().O(BlendMode.SOFT_LIGHT);
                        }
                    }
                    jbd jbdVar3 = mbdVar.settings;
                    X02 = vk7.g(jbdVar3.background_color, jbdVar3.second_background_color, jbdVar3.third_background_color, jbdVar3.fourth_background_color);
                } else {
                    wf0Var2.setBackgroundColor(ave.a1(jbdVar.background_color));
                    X02 = pm.X0(mbdVar.settings.background_color, false);
                }
                if (Build.VERSION.SDK_INT < 29 || mbdVar.settings.third_background_color == 0) {
                    wf0Var2.getImageReceiver().r1 = new PorterDuffColorFilter(pm.X0(X02, false), PorterDuff.Mode.SRC_IN);
                }
                TLRPC.Document document = mbdVar.document;
                long j3 = j2;
                if (photoSize != null) {
                    tq5 d = tq5.d(photoSize, document);
                    tq5 d2 = tq5.d(y, mbdVar.document);
                    wf0Var = wf0Var2;
                    wf0Var.h(1, j3, d, d2, mbdVar, "180_180", null, "jpg");
                } else {
                    tq5 d3 = tq5.d(y, document);
                    wf0Var = wf0Var2;
                    wf0Var.h(1, j3, d3, null, mbdVar, "180_180", null, "jpg");
                }
                wf0Var.getImageReceiver().setAlpha(Math.abs(mbdVar.settings.intensity) / 100.0f);
                return;
            }
            TLRPC.Document document2 = mbdVar.document;
            if (photoSize != null) {
                wf0Var2.h(1, j2, tq5.d(photoSize, document2), tq5.d(y, mbdVar.document), mbdVar, "180_180", "100_100_b", "jpg");
                return;
            }
            wf0Var2.h(1, j2, tq5.c(document2), tq5.d(y, mbdVar.document), mbdVar, "180_180", "100_100_b", "jpg");
        } else if (obj instanceof g5g) {
            g5g g5gVar = (g5g) obj;
            int i2 = g5gVar.d;
            int i3 = g5gVar.c;
            int i4 = g5gVar.b;
            if (g5gVar.g == null && !"d".equals(g5gVar.a)) {
                wf0Var2.setImageBitmap(null);
                if (g5gVar.j) {
                    wf0Var2.setBackground(new vk7(false, g5gVar.b, g5gVar.c, g5gVar.d, g5gVar.e));
                    return;
                } else if (i3 != 0) {
                    wf0Var2.setBackground(new GradientDrawable(GradientDrawable.Orientation.BL_TR, new int[]{i4 | (-16777216), i3 | (-16777216)}));
                    return;
                } else {
                    wf0Var2.setBackgroundColor(i4 | (-16777216));
                    return;
                }
            }
            if (i2 != 0) {
                vk7 vk7Var2 = new vk7(false, g5gVar.b, g5gVar.c, g5gVar.d, g5gVar.e);
                if (g5gVar.h >= 0.0f) {
                    wf0Var2.setBackground(new vk7(false, g5gVar.b, g5gVar.c, g5gVar.d, g5gVar.e));
                    if (Build.VERSION.SDK_INT >= 29) {
                        wf0Var2.getImageReceiver().O(BlendMode.SOFT_LIGHT);
                    }
                } else {
                    wf0Var2.getImageReceiver().U(vk7Var2.h);
                }
                X0 = vk7.g(i4, i3, i2, g5gVar.e);
            } else {
                wf0Var2.setBackground(new vk7(false, g5gVar.b, g5gVar.c, 0, 0));
                X0 = pm.X0(i4, false);
            }
            int i5 = X0;
            if ("d".equals(g5gVar.a)) {
                Bitmap bitmap = g5gVar.l;
                if (bitmap == null) {
                    bitmap = jjb.d(2131623998, 100, 180, -16777216);
                    g5gVar.l = bitmap;
                }
                wf0Var2.setImageBitmap(bitmap);
                wf0Var2.getImageReceiver().setAlpha(Math.abs(g5gVar.h));
                return;
            }
            TLRPC.PhotoSize y3 = le4.y(g5gVar.g.document.thumbs, 100, false, null, false);
            if (y3 != null) {
                j = y3.size;
            } else {
                j = g5gVar.g.document.size;
            }
            wf0Var2.h(1, j, tq5.d(y3, g5gVar.g.document), null, g5gVar.g, "180_180", null, "jpg");
            wf0Var2.getImageReceiver().setAlpha(Math.abs(g5gVar.h));
            if (Build.VERSION.SDK_INT >= 29 && i2 != 0) {
                return;
            }
            wf0Var2.getImageReceiver().r1 = new PorterDuffColorFilter(pm.X0(i5, false), PorterDuff.Mode.SRC_IN);
        } else if (obj instanceof h5g) {
            h5g h5gVar = (h5g) obj;
            File file = h5gVar.e;
            if (file != null) {
                wf0Var2.p(file.getAbsolutePath(), "180_180", null);
                return;
            }
            File file2 = h5gVar.d;
            if (file2 != null) {
                wf0Var2.p(file2.getAbsolutePath(), "180_180", null);
            } else if ("t".equals(h5gVar.a)) {
                wf0Var2.setImageDrawable(ave.Z0(true));
            } else {
                wf0Var2.setImageResource(h5gVar.c);
            }
        } else if (obj instanceof hs6) {
            hs6 hs6Var = (hs6) obj;
            TLRPC.Photo photo = hs6Var.K;
            if (photo != null) {
                TLRPC.PhotoSize y4 = le4.y(photo.sizes, pm.M(100.0f), false, null, false);
                TLRPC.PhotoSize y5 = le4.y(hs6Var.K.sizes, pm.M(180.0f), false, null, false);
                if (y5 != y4) {
                    photoSize = y5;
                }
                if (photoSize != null) {
                    i = photoSize.size;
                }
                wf0Var2.h(1, i, tq5.j(photoSize, hs6Var.K), tq5.j(y4, hs6Var.K), hs6Var, "180_180", "100_100_b", "jpg");
                return;
            }
            wf0Var2.p(hs6Var.D, "180_180", null);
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
        i4g i4gVar = this.s;
        if (!i4gVar.b || !this.c.y) {
            jd0 jd0Var = this.a;
            if (jd0Var.getImageReceiver().A() && jd0Var.getImageReceiver().l1 == 1.0f) {
                return;
            }
        }
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), i4gVar.s);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.d.drawableHotspotChanged(motionEvent.getX(), motionEvent.getY());
        return super.onTouchEvent(motionEvent);
    }

    @Override
    public final void updateColors() {
        try {
            int v0 = ave.v0(null, ave.c7, false);
            int v02 = ave.v0(null, ave.e7, false);
            CheckBox checkBox = this.c;
            if (checkBox != null && (v0 != this.n || v02 != this.r)) {
                this.n = v0;
                this.r = v02;
                checkBox.c(v0, v02);
            }
            invalidate();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
