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
public final class nwf extends FrameLayout implements rle {
    public final od0 a;
    public final ImageView b;
    public final CheckBox c;
    public final View d;
    public boolean e;
    public AnimatorSet f;
    public Object h;
    public int n;
    public int r;
    public final owf s;

    public nwf(owf owfVar, Context context) {
        super(context);
        this.s = owfVar;
        setWillNotDraw(false);
        od0 od0Var = new od0((byte) 11, context, this);
        this.a = od0Var;
        addView(od0Var, euh.e(-1, -1, 51));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setImageResource(2131231281);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, euh.e(-1, -1, 51));
        View view = new View(context);
        this.d = view;
        view.setBackgroundDrawable(yle.L0(false));
        addView(view, euh.c(-1.0f, -1));
        CheckBox checkBox = new CheckBox(context, 2131232707);
        this.c = checkBox;
        checkBox.setVisibility(4);
        checkBox.c(yle.v0(null, yle.c7, false), yle.v0(null, yle.e7, false));
        addView(checkBox, euh.d(22, 22.0f, 53, 0.0f, 2.0f, 2.0f, 0.0f));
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
        if (obj instanceof q4d) {
            q4d q4dVar = (q4d) obj;
            TLRPC.PhotoSize y = pg4.y(q4dVar.document.thumbs, nm.M(100.0f), false, null, false);
            TLRPC.PhotoSize y2 = pg4.y(q4dVar.document.thumbs, nm.M(180.0f), false, null, false);
            if (y2 != y) {
                photoSize = y2;
            }
            if (photoSize != null) {
                j2 = photoSize.size;
            } else {
                j2 = q4dVar.document.size;
            }
            if (q4dVar.pattern) {
                n4d n4dVar = q4dVar.settings;
                if (n4dVar.third_background_color != 0) {
                    n4d n4dVar2 = q4dVar.settings;
                    bp7 bp7Var = new bp7(false, n4dVar2.background_color, n4dVar2.second_background_color, n4dVar2.third_background_color, n4dVar2.fourth_background_color);
                    if (q4dVar.settings.intensity < 0 && yle.I.o()) {
                        cg0Var2.getImageReceiver().U(bp7Var.h);
                    } else {
                        cg0Var2.setBackground(bp7Var);
                        if (Build.VERSION.SDK_INT >= 29) {
                            cg0Var2.getImageReceiver().O(BlendMode.SOFT_LIGHT);
                        }
                    }
                    n4d n4dVar3 = q4dVar.settings;
                    X02 = bp7.g(n4dVar3.background_color, n4dVar3.second_background_color, n4dVar3.third_background_color, n4dVar3.fourth_background_color);
                } else {
                    cg0Var2.setBackgroundColor(yle.a1(n4dVar.background_color));
                    X02 = nm.X0(q4dVar.settings.background_color, false);
                }
                if (Build.VERSION.SDK_INT < 29 || q4dVar.settings.third_background_color == 0) {
                    cg0Var2.getImageReceiver().r1 = new PorterDuffColorFilter(nm.X0(X02, false), PorterDuff.Mode.SRC_IN);
                }
                TLRPC.Document document = q4dVar.document;
                long j3 = j2;
                if (photoSize != null) {
                    au5 c = au5.c(photoSize, document);
                    au5 c2 = au5.c(y, q4dVar.document);
                    cg0Var = cg0Var2;
                    cg0Var.h(1, j3, c, c2, q4dVar, "180_180", null, "jpg");
                } else {
                    au5 c3 = au5.c(y, document);
                    cg0Var = cg0Var2;
                    cg0Var.h(1, j3, c3, null, q4dVar, "180_180", null, "jpg");
                }
                cg0Var.getImageReceiver().setAlpha(Math.abs(q4dVar.settings.intensity) / 100.0f);
                return;
            }
            TLRPC.Document document2 = q4dVar.document;
            if (photoSize != null) {
                cg0Var2.h(1, j2, au5.c(photoSize, document2), au5.c(y, q4dVar.document), q4dVar, "180_180", "100_100_b", "jpg");
                return;
            }
            cg0Var2.h(1, j2, au5.b(document2), au5.c(y, q4dVar.document), q4dVar, "180_180", "100_100_b", "jpg");
        } else if (obj instanceof mxf) {
            mxf mxfVar = (mxf) obj;
            int i2 = mxfVar.d;
            int i3 = mxfVar.c;
            int i4 = mxfVar.b;
            if (mxfVar.g == null && !"d".equals(mxfVar.a)) {
                cg0Var2.setImageBitmap(null);
                if (mxfVar.j) {
                    cg0Var2.setBackground(new bp7(false, mxfVar.b, mxfVar.c, mxfVar.d, mxfVar.e));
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
                bp7 bp7Var2 = new bp7(false, mxfVar.b, mxfVar.c, mxfVar.d, mxfVar.e);
                if (mxfVar.h >= 0.0f) {
                    cg0Var2.setBackground(new bp7(false, mxfVar.b, mxfVar.c, mxfVar.d, mxfVar.e));
                    if (Build.VERSION.SDK_INT >= 29) {
                        cg0Var2.getImageReceiver().O(BlendMode.SOFT_LIGHT);
                    }
                } else {
                    cg0Var2.getImageReceiver().U(bp7Var2.h);
                }
                X0 = bp7.g(i4, i3, i2, mxfVar.e);
            } else {
                cg0Var2.setBackground(new bp7(false, mxfVar.b, mxfVar.c, 0, 0));
                X0 = nm.X0(i4, false);
            }
            int i5 = X0;
            if ("d".equals(mxfVar.a)) {
                Bitmap bitmap = mxfVar.l;
                if (bitmap == null) {
                    bitmap = uqb.d(2131623998, 100, 180, -16777216);
                    mxfVar.l = bitmap;
                }
                cg0Var2.setImageBitmap(bitmap);
                cg0Var2.getImageReceiver().setAlpha(Math.abs(mxfVar.h));
                return;
            }
            TLRPC.PhotoSize y3 = pg4.y(mxfVar.g.document.thumbs, 100, false, null, false);
            if (y3 != null) {
                j = y3.size;
            } else {
                j = mxfVar.g.document.size;
            }
            cg0Var2.h(1, j, au5.c(y3, mxfVar.g.document), null, mxfVar.g, "180_180", null, "jpg");
            cg0Var2.getImageReceiver().setAlpha(Math.abs(mxfVar.h));
            if (Build.VERSION.SDK_INT >= 29 && i2 != 0) {
                return;
            }
            cg0Var2.getImageReceiver().r1 = new PorterDuffColorFilter(nm.X0(i5, false), PorterDuff.Mode.SRC_IN);
        } else if (obj instanceof nxf) {
            nxf nxfVar = (nxf) obj;
            File file = nxfVar.e;
            if (file != null) {
                cg0Var2.p(file.getAbsolutePath(), "180_180", null);
                return;
            }
            File file2 = nxfVar.d;
            if (file2 != null) {
                cg0Var2.p(file2.getAbsolutePath(), "180_180", null);
            } else if ("t".equals(nxfVar.a)) {
                cg0Var2.setImageDrawable(yle.Z0(true));
            } else {
                cg0Var2.setImageResource(nxfVar.c);
            }
        } else if (obj instanceof fw6) {
            fw6 fw6Var = (fw6) obj;
            TLRPC.Photo photo = fw6Var.K;
            if (photo != null) {
                TLRPC.PhotoSize y4 = pg4.y(photo.sizes, nm.M(100.0f), false, null, false);
                TLRPC.PhotoSize y5 = pg4.y(fw6Var.K.sizes, nm.M(180.0f), false, null, false);
                if (y5 != y4) {
                    photoSize = y5;
                }
                if (photoSize != null) {
                    i = photoSize.size;
                }
                cg0Var2.h(1, i, au5.i(photoSize, fw6Var.K), au5.i(y4, fw6Var.K), fw6Var, "180_180", "100_100_b", "jpg");
                return;
            }
            cg0Var2.p(fw6Var.D, "180_180", null);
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
        owf owfVar = this.s;
        if (!owfVar.b || !this.c.y) {
            od0 od0Var = this.a;
            if (od0Var.getImageReceiver().A() && od0Var.getImageReceiver().l1 == 1.0f) {
                return;
            }
        }
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), owfVar.s);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.d.drawableHotspotChanged(motionEvent.getX(), motionEvent.getY());
        return super.onTouchEvent(motionEvent);
    }

    @Override
    public final void updateColors() {
        try {
            int v0 = yle.v0(null, yle.c7, false);
            int v02 = yle.v0(null, yle.e7, false);
            CheckBox checkBox = this.c;
            if (checkBox != null && (v0 != this.n || v02 != this.r)) {
                this.n = v0;
                this.r = v02;
                checkBox.c(v0, v02);
            }
            invalidate();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
