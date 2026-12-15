package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.messenger.AnimatedFileDrawableStream;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public class um8 {
    public float A;
    public float B;
    public ValueAnimator C;
    public xa7 D;
    public rm8 E;
    public sm8 F;
    public float G;
    public float H;
    public float I;
    public float J;
    public float K;
    public boolean L;
    public int M;
    public int N;
    public float O;
    public float P;
    public final float[] Q;
    public boolean R;
    public ColorMatrixColorFilter S;
    public final ViewGroup a;
    public final ViewGroup b;
    public final boolean c;
    public tm8 d;
    public ViewGroup e;
    public ImageReceiver f;
    public ImageReceiver g;
    public ImageReceiver h;
    public boolean i;
    public final zya j;
    public yya k;
    private Path l;
    public final float[] m;
    public boolean n;
    public float o;
    public float p;
    public float q;
    public float r;
    public float s;
    public float t;
    public float u;
    public float v;
    public float w;
    public float x;
    public float y;
    public float z;

    public um8(ViewGroup viewGroup, ViewGroup viewGroup2) {
        this.g = new ImageReceiver(null);
        this.h = new ImageReceiver(null);
        this.j = new zya();
        this.l = new Path();
        this.m = new float[8];
        this.Q = new float[2];
        this.a = viewGroup;
        this.b = viewGroup2;
        this.c = false;
    }

    public final boolean b(MotionEvent motionEvent, ViewGroup viewGroup, ImageReceiver imageReceiver, xa7 xa7Var, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        boolean z;
        qt5 c;
        qt5 qt5Var;
        if (!j(viewGroup, imageReceiver)) {
            return false;
        }
        if (motionEvent.getActionMasked() != 0 && motionEvent.getActionMasked() != 5) {
            if (motionEvent.getActionMasked() == 2 && this.L) {
                int i6 = -1;
                int i7 = -1;
                for (int i8 = 0; i8 < motionEvent.getPointerCount(); i8++) {
                    if (this.M == motionEvent.getPointerId(i8)) {
                        i6 = i8;
                    }
                    if (this.N == motionEvent.getPointerId(i8)) {
                        i7 = i8;
                    }
                }
                if (i6 != -1 && i7 != -1) {
                    float hypot = ((float) Math.hypot(motionEvent.getX(i7) - motionEvent.getX(i6), motionEvent.getY(i7) - motionEvent.getY(i6))) / this.I;
                    this.O = hypot;
                    if (hypot > 1.005f && !this.n) {
                        this.I = (float) Math.hypot(motionEvent.getX(i7) - motionEvent.getX(i6), motionEvent.getY(i7) - motionEvent.getY(i6));
                        float x = (motionEvent.getX(i7) + motionEvent.getX(i6)) / 2.0f;
                        this.s = x;
                        this.G = x;
                        float y = (motionEvent.getY(i7) + motionEvent.getY(i6)) / 2.0f;
                        this.t = y;
                        this.H = y;
                        this.O = 1.0f;
                        this.J = 0.0f;
                        this.K = 0.0f;
                        viewGroup.getParent().requestDisallowInterceptTouchEvent(true);
                        this.e = viewGroup;
                        this.D = xa7Var;
                        tm8 tm8Var = this.d;
                        ViewGroup viewGroup2 = this.a;
                        boolean z2 = this.c;
                        if (tm8Var == null && !z2) {
                            i4 = -1;
                            tm8 tm8Var2 = new tm8(this, viewGroup2.getContext());
                            this.d = tm8Var2;
                            tm8Var2.setFocusable(false);
                            this.d.setFocusableInTouchMode(false);
                            this.d.setEnabled(false);
                        } else {
                            i4 = -1;
                        }
                        if (this.g == null) {
                            ImageReceiver imageReceiver2 = new ImageReceiver(null);
                            this.g = imageReceiver2;
                            imageReceiver2.l1 = (byte) 2;
                            imageReceiver2.B0 = false;
                            imageReceiver2.I();
                            ImageReceiver imageReceiver3 = new ImageReceiver(null);
                            this.h = imageReceiver3;
                            imageReceiver3.l1 = (byte) 2;
                            imageReceiver3.B0 = false;
                            imageReceiver3.I();
                        }
                        this.n = true;
                        this.A = 1.0f;
                        this.B = 0.0f;
                        if (!z2) {
                            viewGroup2.addView(this.d);
                            if (xa7Var != null && xa7Var.u2() && !xa7Var.O0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            this.i = z;
                            if (z && this.k == null) {
                                yya e = yya.e(this.d);
                                this.k = e;
                                if (e != null) {
                                    e.k.put(this.d, Integer.valueOf(i));
                                }
                            }
                            if (this.h.n() != null) {
                                this.h.n().recycle();
                                this.h.g0(null);
                            }
                            if (imageReceiver.n() != null && !imageReceiver.n().isRecycled() && this.i) {
                                this.h.f0(Utilities.D(imageReceiver.n(), false));
                                ImageReceiver imageReceiver4 = this.h;
                                ColorMatrixColorFilter colorMatrixColorFilter = this.S;
                                if (colorMatrixColorFilter == null) {
                                    ColorMatrix colorMatrix = new ColorMatrix();
                                    bm.o2(colorMatrix, 0.9f);
                                    bm.i(colorMatrix, 0.6f);
                                    ColorMatrixColorFilter colorMatrixColorFilter2 = new ColorMatrixColorFilter(colorMatrix);
                                    this.S = colorMatrixColorFilter2;
                                    colorMatrixColorFilter = colorMatrixColorFilter2;
                                }
                                imageReceiver4.p1 = colorMatrixColorFilter;
                            } else {
                                this.h.p1 = null;
                            }
                            if (xa7Var == null || !xa7.T3(xa7Var.k)) {
                                i5 = i6;
                                i2 = i7;
                            } else {
                                int[] iArr = new int[1];
                                TLRPC.Message message = xa7Var.k;
                                if (message instanceof TLRPC.TL_messageService) {
                                    if (!(message.action instanceof TLRPC.TL_messageActionUserUpdatedPhoto)) {
                                        TLRPC.PhotoSize x2 = uf4.x(xa7Var.p0, bm.a1(false), false, null, false);
                                        if (x2 != null) {
                                            int i9 = x2.size;
                                            iArr[0] = i9;
                                            if (i9 == 0) {
                                                iArr[0] = i4;
                                            }
                                            c = qt5.f(x2, xa7Var.n0);
                                            qt5Var = c;
                                        } else {
                                            iArr[0] = i4;
                                        }
                                    }
                                    qt5Var = null;
                                } else {
                                    TLRPC.MessageMedia messageMedia = message.media;
                                    if (((messageMedia instanceof TLRPC.TL_messageMediaPhoto) && messageMedia.photo != null) || ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) && messageMedia.webpage != null)) {
                                        if (xa7.v3(message)) {
                                            c = qt5.b(xa7Var.F0());
                                        } else {
                                            TLRPC.PhotoSize x3 = uf4.x(xa7Var.p0, bm.a1(false), false, null, true);
                                            if (x3 != null) {
                                                int i10 = x3.size;
                                                iArr[0] = i10;
                                                if (i10 == 0) {
                                                    iArr[0] = i4;
                                                }
                                                c = qt5.f(x3, xa7Var.n0);
                                            } else {
                                                iArr[0] = i4;
                                                qt5Var = null;
                                            }
                                        }
                                        qt5Var = c;
                                    } else {
                                        if (messageMedia instanceof TLRPC.TL_messageMediaInvoice) {
                                            c = qt5.p(b8d.c(((TLRPC.TL_messageMediaInvoice) messageMedia).webPhoto));
                                        } else {
                                            if (xa7Var.F0() != null) {
                                                TLRPC.Document F0 = xa7Var.F0();
                                                if (xa7.Y2(xa7Var.F0())) {
                                                    TLRPC.PhotoSize x4 = uf4.x(F0.thumbs, 90, false, null, false);
                                                    int i11 = x4.size;
                                                    iArr[0] = i11;
                                                    if (i11 == 0) {
                                                        iArr[0] = i4;
                                                    }
                                                    c = qt5.c(x4, F0);
                                                }
                                            }
                                            qt5Var = null;
                                        }
                                        qt5Var = c;
                                    }
                                }
                                if (qt5Var != null) {
                                    i2 = i7;
                                    i5 = i6;
                                    this.g.Z(qt5Var, null, null, null, null, iArr[0], null, xa7Var, xa7Var.b5() ? 1 : 0);
                                    this.g.l1 = (byte) 2;
                                } else {
                                    i5 = i6;
                                    i2 = i7;
                                }
                                i();
                            }
                            this.u = imageReceiver.L0;
                            this.v = imageReceiver.M0 + viewGroup.getPaddingTop();
                            this.w = imageReceiver.O0;
                            this.x = imageReceiver.N0;
                            this.y = imageReceiver.o();
                            float q = imageReceiver.q();
                            this.z = q;
                            float f = this.y;
                            float f2 = f / q;
                            float f3 = this.w;
                            float f4 = this.x;
                            float f5 = f3 / f4;
                            if (f2 != f5) {
                                if (f2 < f5) {
                                    this.z = (q / f) * f3;
                                    this.y = f3;
                                } else {
                                    this.y = f2 * f4;
                                    this.z = f4;
                                }
                            } else {
                                this.y = f3;
                                this.z = f4;
                            }
                            if (xa7Var != null && xa7.N4(xa7Var.k) && MediaController.y().H(xa7Var)) {
                                this.R = true;
                                MediaController y2 = MediaController.y();
                                tm8 tm8Var3 = this.d;
                                y2.o0(tm8Var3.b, tm8Var3.c, tm8Var3.a, true);
                                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.d.a.getLayoutParams();
                                this.d.a.setTag(2131296593, imageReceiver);
                                if (layoutParams.width != imageReceiver.N0 || layoutParams.height != imageReceiver.O0) {
                                    this.d.c.setResizeMode(3);
                                    layoutParams.width = (int) imageReceiver.N0;
                                    layoutParams.height = (int) imageReceiver.O0;
                                    this.d.a.setLayoutParams(layoutParams);
                                }
                                this.d.b.setScaleX(1.0f);
                                this.d.b.setScaleY(1.0f);
                                rm8 rm8Var = this.E;
                                if (rm8Var != null) {
                                    this.d.d.setImageBitmap(rm8Var.m0().getBitmap((int) this.z, (int) this.y));
                                    this.d.d.u((int) this.z, (int) this.y);
                                    this.d.d.getImageReceiver().s0(imageReceiver.z());
                                }
                                this.d.a.setVisibility(0);
                            } else {
                                this.R = false;
                                ImageReceiver imageReceiver5 = new ImageReceiver(null);
                                this.f = imageReceiver5;
                                imageReceiver5.I();
                                Drawable t = imageReceiver.t();
                                this.f.g0(t);
                                if (t instanceof fn) {
                                    fn fnVar = (fn) t;
                                    fnVar.f(this.d);
                                    fnVar.S = true;
                                }
                                this.f.i0(this.u, this.v, this.x, this.w);
                                ImageReceiver imageReceiver6 = this.f;
                                imageReceiver6.S0 = imageReceiver.S0;
                                imageReceiver6.s0(imageReceiver.z());
                                this.g.s0(imageReceiver.z());
                                this.g.S0 = imageReceiver.S0;
                                this.d.a.setVisibility(8);
                            }
                        } else {
                            i5 = i6;
                            i2 = i7;
                        }
                        rm8 rm8Var2 = this.E;
                        if (rm8Var2 != null) {
                            rm8Var2.h(xa7Var);
                        }
                        this.P = 0.0f;
                        i3 = i5;
                    } else {
                        i2 = i7;
                        i3 = i6;
                    }
                    float x5 = motionEvent.getX(i3);
                    int i12 = i2;
                    float y3 = motionEvent.getY(i3);
                    float x6 = this.G - ((motionEvent.getX(i12) + x5) / 2.0f);
                    float y4 = this.H - ((motionEvent.getY(i12) + y3) / 2.0f);
                    float f6 = -x6;
                    float f7 = this.O;
                    this.J = f6 / f7;
                    this.K = (-y4) / f7;
                    f();
                } else {
                    this.L = false;
                    viewGroup.getParent().requestDisallowInterceptTouchEvent(false);
                    e();
                    return false;
                }
            } else if ((motionEvent.getActionMasked() == 1 || ((motionEvent.getActionMasked() == 6 && motionEvent.getPointerCount() >= 2 && ((this.M == motionEvent.getPointerId(0) && this.N == motionEvent.getPointerId(1)) || (this.M == motionEvent.getPointerId(1) && this.N == motionEvent.getPointerId(0)))) || motionEvent.getActionMasked() == 3)) && this.L) {
                this.L = false;
                if (viewGroup != null && viewGroup.getParent() != null) {
                    viewGroup.getParent().requestDisallowInterceptTouchEvent(false);
                }
                e();
            }
        } else if (!this.L && motionEvent.getPointerCount() == 2) {
            this.I = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
            float x7 = (motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f;
            this.s = x7;
            this.G = x7;
            float y5 = (motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f;
            this.t = y5;
            this.H = y5;
            this.O = 1.0f;
            this.M = motionEvent.getPointerId(0);
            this.N = motionEvent.getPointerId(1);
            this.L = true;
        }
        return g(viewGroup);
    }

    public final void c() {
        if (this.n) {
            rm8 rm8Var = this.E;
            if (rm8Var != null) {
                rm8Var.w0(this.D);
            }
            this.n = false;
        }
        tm8 tm8Var = this.d;
        if (tm8Var != null && tm8Var.getParent() != null) {
            this.a.removeView(this.d);
            this.d.d.getImageReceiver().f();
            yya yyaVar = this.k;
            if (yyaVar != null) {
                yyaVar.b(this.d);
                this.k = null;
            }
            ImageReceiver imageReceiver = this.f;
            if (imageReceiver != null) {
                Drawable t = imageReceiver.t();
                if (t instanceof fn) {
                    ((fn) t).w(this.d);
                }
            }
        }
        ViewGroup viewGroup = this.e;
        if (viewGroup != null) {
            viewGroup.invalidate();
            this.e = null;
        }
        ImageReceiver imageReceiver2 = this.f;
        if (imageReceiver2 != null) {
            imageReceiver2.K();
            this.f.f();
            this.f = null;
        }
        ImageReceiver imageReceiver3 = this.g;
        if (imageReceiver3 != null) {
            imageReceiver3.K();
            this.g.f();
            this.g = null;
        }
        ImageReceiver imageReceiver4 = this.h;
        if (imageReceiver4 != null) {
            imageReceiver4.K();
            this.h.f();
            this.h = null;
        }
        this.D = null;
    }

    public final void e() {
        if (this.C == null && this.n) {
            if (!this.c && !i()) {
                c();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.C = ofFloat;
            ofFloat.addUpdateListener(new qf6(this, (byte) 19));
            this.C.addListener(new x38(this, (byte) 21));
            this.C.setDuration(220L);
            this.C.setInterpolator(f73.f);
            this.C.start();
        }
    }

    public void f() {
        ViewGroup viewGroup;
        if (this.c && (viewGroup = this.e) != null) {
            viewGroup.invalidate();
        }
        tm8 tm8Var = this.d;
        if (tm8Var != null) {
            tm8Var.invalidate();
        }
    }

    public final boolean g(View view) {
        if (this.n && view == this.e) {
            return true;
        }
        return false;
    }

    public final boolean h(MotionEvent motionEvent) {
        if (i() && this.e != null) {
            motionEvent.offsetLocation(-this.q, -this.r);
            return this.e.onTouchEvent(motionEvent);
        }
        return false;
    }

    public final boolean i() {
        float f = 0.0f;
        float f2 = 0.0f;
        float f3 = 0.0f;
        for (View view = this.e; view != this.a; view = (View) view.getParent()) {
            if (view != null) {
                f2 += view.getLeft();
                f3 += view.getTop();
                if (!(view.getParent() instanceof View)) {
                    break;
                }
            } else {
                return false;
            }
        }
        float f4 = 0.0f;
        for (View view2 = this.e; view2 != this.b; view2 = (View) view2.getParent()) {
            if (view2 == null) {
                return false;
            }
            f += view2.getLeft();
            f4 += view2.getTop();
        }
        this.q = f;
        this.r = f4;
        this.o = f2;
        this.p = f3;
        return true;
    }

    public boolean j(ViewGroup viewGroup, ImageReceiver imageReceiver) {
        if (!this.c) {
            if (imageReceiver.t() instanceof fn) {
                AnimatedFileDrawableStream animatedFileDrawableStream = ((fn) imageReceiver.t()).v0;
                if (animatedFileDrawableStream != null && animatedFileDrawableStream.s) {
                    return false;
                }
                return true;
            } else if (imageReceiver.T == null && imageReceiver.k0 == null) {
                Drawable drawable = imageReceiver.n0;
                if (!(drawable instanceof jnc)) {
                    if (drawable == null || (drawable instanceof ad0) || imageReceiver.R != null || imageReceiver.i0 != null) {
                        return false;
                    }
                    return true;
                }
                return true;
            } else {
                return true;
            }
        }
        return true;
    }

    public um8() {
        this.g = new ImageReceiver(null);
        this.h = new ImageReceiver(null);
        this.j = new zya();
        this.l = new Path();
        this.m = new float[8];
        this.Q = new float[2];
        this.a = null;
        this.b = null;
        this.c = true;
    }

    public void d(Canvas canvas, float f, float f2, float f3, float f4, float f5) {
    }
}
