package defpackage;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.VibrationEffect;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.WeakHashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
public final class fz2 {
    public static TextPaint f0;
    public static volatile fz2 g0;
    public final ImageReceiver A;
    public final ImageReceiver B;
    public y78 C;
    private Path D;
    public boolean E;
    public float F;
    public StaticLayout G;
    public long H;
    public int I;
    public Drawable J;
    public boolean K;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout L;
    public float M;
    public final Paint N;
    public bv8 O;
    public j31 P;
    public FrameLayout Q;
    public boolean R;
    public boolean S;
    public TLRPC.TL_messages_stickerSet T;
    public final bz2 U;
    public int V;
    public TLRPC.Document W;
    public iia X;
    public String Y;
    public TLRPC.BotInlineResult Z;
    public int a;
    public TLRPC.InputStickerSet a0;
    public int b;
    public Object b0;
    public float c;
    public k0c c0;
    public float d;
    public VibrationEffect d0;
    public boolean e0;
    public float f;
    public float g;
    public View h;
    public boolean i;
    public rw6 j;
    public o8 k;
    public dz2 l;
    public boolean m;
    public boolean n;
    public ArrayList o;
    public boolean p;
    public int r;
    public final t55 s;
    public final sm0 t;
    public final ColorDrawable u;
    public Bitmap v;
    public Activity w;
    public WindowManager.LayoutParams x;
    public kd y;
    public k9a z;
    public float e = 0.0f;
    public hx5 q = hx5.e;

    public fz2() {
        t55 t55Var = new t55();
        this.s = t55Var;
        this.t = new sm0(t55Var, t55Var, t55Var);
        this.u = new ColorDrawable(1895825408);
        this.A = new ImageReceiver(null);
        this.B = new ImageReceiver(null);
        this.E = false;
        this.I = bm.M(200.0f);
        this.N = new Paint(1);
        this.U = new bz2(this);
    }

    public static fz2 e() {
        fz2 fz2Var;
        fz2 fz2Var2 = g0;
        if (fz2Var2 == null) {
            synchronized (PhotoViewer.class) {
                fz2Var = g0;
                if (fz2Var == null) {
                    fz2Var = new fz2();
                    g0 = fz2Var;
                }
            }
            return fz2Var;
        }
        return fz2Var2;
    }

    public final boolean a(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        boolean z;
        boolean z2;
        boolean z3;
        float f;
        int i;
        float f2;
        int i2;
        String str;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2;
        qg9 qg9Var;
        String str2;
        qg9 qg9Var2;
        e eVar;
        dz2 dz2Var = this.l;
        if (dz2Var != null) {
            TLRPC.TL_messageMediaPoll d = dz2Var.d();
            TLRPC.PollAnswer g = this.l.g();
            if (d != null && d.poll != null && g != null) {
                TLRPC.PollAnswerVoters I1 = fc7.I1(d, g.option);
                if (I1 != null && I1.voters > 0 && fc7.A(d)) {
                    z = true;
                } else {
                    z = false;
                }
                if (!fc7.g5(d) && !d.poll.closed && !this.l.c()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!z2 && fc7.E(d)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z) {
                    qg9 qg9Var3 = new qg9(this.r, this.c0, actionBarPopupWindow$ActionBarPopupWindowLayout.getContext());
                    g16 g16Var = new g16(actionBarPopupWindow$ActionBarPopupWindowLayout, this.c0);
                    View view = g16Var.I;
                    int b = actionBarPopupWindow$ActionBarPopupWindowLayout.b(view);
                    int i3 = p0c.y8;
                    g16Var.W(p0c.p1(0.06f, p0c.u0(i3, this.c0)));
                    vm0 k = v7e.k(this.c0);
                    if (view != null) {
                        qg9Var = qg9Var3;
                        str2 = null;
                        qm0 c = this.t.c(view, null, true);
                        c.q(k);
                        view.setBackground(c);
                    } else {
                        qg9Var = qg9Var3;
                        str2 = null;
                    }
                    g16Var.b(2131231248, wi6.M0(2131753742, str2), new ty2(actionBarPopupWindow$ActionBarPopupWindowLayout, (byte) 0), false);
                    g16Var.k();
                    fc7 y = this.l.y();
                    Activity activity = this.w;
                    if ((activity instanceof LaunchActivity) && y != null) {
                        LaunchActivity launchActivity = (LaunchActivity) activity;
                        if (launchActivity.O() != null && launchActivity.O().getLastFragment() != null) {
                            eVar = launchActivity.O().getLastFragment();
                        } else {
                            eVar = null;
                        }
                        if (eVar != null) {
                            pmc a = qg9Var.a(eVar, fc7.E0(y.k), y.i1(), g.option, I1.voters, new nx1(this, eVar, (byte) 12));
                            qg9Var2 = qg9Var;
                            g16Var.q(a);
                            qg9Var2.setText(wi6.G(I1.voters, "PollVotesCount", new Object[0]));
                            qg9Var2.a.d(I1.recent_voters, false);
                            qg9Var2.setLayoutParams(o6f.o(-1, 48));
                            int i4 = p0c.C5;
                            tx9 W = p0c.W(p0c.u0(i4, this.c0), 12, 0);
                            n1c M = r1c.M(i4);
                            k0c k0cVar = this.c0;
                            qg9Var2.setBackground(W);
                            r1c.j(qg9Var2, W, null, M, k0cVar);
                            qg9Var2.setOnClickListener(new w0(actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 5));
                            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(qg9Var2);
                            View l8Var = new l8(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext(), this.c0);
                            l8Var.setTag(2131296439, 1);
                            f = 0.06f;
                            r1c.i(l8Var, r1c.K(0.06f, i3), this.c0);
                            i = -1;
                            l8Var.setLayoutParams(o6f.o(-1, 8));
                            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(l8Var);
                        }
                    }
                    qg9Var2 = qg9Var;
                    qg9Var2.setText(wi6.G(I1.voters, "PollVotesCount", new Object[0]));
                    qg9Var2.a.d(I1.recent_voters, false);
                    qg9Var2.setLayoutParams(o6f.o(-1, 48));
                    int i42 = p0c.C5;
                    tx9 W2 = p0c.W(p0c.u0(i42, this.c0), 12, 0);
                    n1c M2 = r1c.M(i42);
                    k0c k0cVar2 = this.c0;
                    qg9Var2.setBackground(W2);
                    r1c.j(qg9Var2, W2, null, M2, k0cVar2);
                    qg9Var2.setOnClickListener(new w0(actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 5));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(qg9Var2);
                    View l8Var2 = new l8(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext(), this.c0);
                    l8Var2.setTag(2131296439, 1);
                    f = 0.06f;
                    r1c.i(l8Var2, r1c.K(0.06f, i3), this.c0);
                    i = -1;
                    l8Var2.setLayoutParams(o6f.o(-1, 8));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(l8Var2);
                } else {
                    f = 0.06f;
                    i = -1;
                }
                if (z2) {
                    i2 = i;
                    str = null;
                    f2 = f;
                    t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232371, wi6.M0(2131746748, null), false, this.c0).setOnClickListener(new sy2(this, (byte) 2));
                } else {
                    f2 = f;
                    i2 = i;
                    str = null;
                }
                if (z3) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                    t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232428, wi6.M0(2131743301, str), false, this.c0).setOnClickListener(new sy2(this, (byte) 3));
                } else {
                    actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                }
                if (!z && (z2 || z3)) {
                    View l8Var3 = new l8(actionBarPopupWindow$ActionBarPopupWindowLayout2.getContext(), this.c0);
                    l8Var3.setTag(2131296439, 1);
                    r1c.i(l8Var3, r1c.K(f2, p0c.y8), this.c0);
                    l8Var3.setLayoutParams(o6f.o(i2, 8));
                    actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(l8Var3);
                }
                if (z || z2 || z3) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final void b() {
        if (this.w != null && !this.K) {
            bm.r(this.U);
            this.F = 1.0f;
            this.H = System.currentTimeMillis();
            this.z.invalidate();
            this.W = null;
            this.a0 = null;
            this.Y = null;
            this.l = null;
            this.E = false;
            bm.h3(new py2(this, (byte) 0), 200L);
            bv8 bv8Var = this.O;
            if (bv8Var != null) {
                bv8Var.animate().alpha(0.0f).translationY(bm.M(56.0f)).setDuration(150L).setInterpolator(a73.f).start();
            }
            FrameLayout frameLayout = this.Q;
            if (frameLayout != null) {
                frameLayout.animate().alpha(0.0f).setDuration(150L).scaleX(0.6f).scaleY(0.6f).setInterpolator(a73.f).start();
            }
            xw7.e().k(xw7.m1, 8);
        }
    }

    public final void c() {
        u73 reactionsWindow;
        j31 j31Var = this.P;
        if (j31Var != null && (reactionsWindow = j31Var.getReactionsWindow()) != null && !reactionsWindow.r) {
            reactionsWindow.d();
            return;
        }
        this.K = false;
        d();
        b();
    }

    public final void d() {
        o8 o8Var = this.k;
        if (o8Var != null) {
            o8Var.dismiss();
            this.k = null;
            return;
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.L;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            vu8.u(actionBarPopupWindow$ActionBarPopupWindowLayout.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).translationY(bm.M(-12.0f)), a73.h, 320L);
            this.L = null;
            this.K = false;
            if (this.R) {
                b();
            }
        }
    }

    public final void f(Bitmap bitmap, Bitmap bitmap2) {
        this.A.t0(true, false);
        this.v = bitmap;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        Matrix matrix = new Matrix();
        matrix.setScale(15.0f, 15.0f);
        bitmapShader.setLocalMatrix(matrix);
        if (Build.VERSION.SDK_INT >= 33) {
            bitmapShader.setFilterMode(2);
        }
        Paint paint = this.N;
        paint.setFilterBitmap(true);
        paint.setShader(bitmapShader);
        t55 t55Var = this.s;
        t55Var.b(bitmap2);
        dm0.d(t55Var, this.y);
        this.t.d();
        this.e0 = false;
        k9a k9aVar = this.z;
        if (k9aVar != null) {
            k9aVar.invalidate();
        }
    }

    public final void g(Canvas canvas) {
        float min;
        int i;
        int i2;
        StaticLayout staticLayout;
        Drawable drawable;
        if (this.z != null) {
            boolean z = this.K;
            ImageReceiver imageReceiver = this.A;
            if (z && this.v == null && this.w != null && !this.e0) {
                this.e0 = true;
                imageReceiver.t0(false, false);
                g5a.d(new ka2(this, (byte) 11));
            }
            if (this.v != null) {
                boolean z2 = this.K;
                float f = this.M;
                if (z2) {
                    if (f != 1.0f) {
                        float f2 = f + 0.13333334f;
                        this.M = f2;
                        if (f2 > 1.0f) {
                            this.M = 1.0f;
                        }
                        this.z.invalidate();
                    }
                } else if (f != 0.0f) {
                    float f3 = f - 0.13333334f;
                    this.M = f3;
                    if (f3 < 0.0f) {
                        this.M = 0.0f;
                    }
                    this.z.invalidate();
                }
                float f4 = this.M;
                if (f4 != 0.0f && this.v != null) {
                    Paint paint = this.N;
                    paint.setAlpha((int) (f4 * 255.0f));
                    if (paint.getAlpha() != 255) {
                        canvas.drawColor(p0c.p1(this.M, p0c.u0(p0c.U6, this.c0)));
                    }
                    canvas.drawPaint(paint);
                }
            }
            int i3 = (int) (this.F * 180.0f);
            ColorDrawable colorDrawable = this.u;
            colorDrawable.setAlpha(i3);
            colorDrawable.setBounds(0, 0, this.z.getWidth(), this.z.getHeight());
            colorDrawable.draw(canvas);
            canvas.save();
            hx5 hx5Var = this.q;
            int i4 = hx5Var.d;
            int i5 = hx5Var.b;
            int i6 = i4 + i5;
            if (this.V == 1) {
                i = Math.min(this.z.getWidth(), this.z.getHeight() - i6) - bm.M(40.0f);
            } else {
                boolean z3 = this.S;
                k9a k9aVar = this.z;
                if (z3) {
                    min = Math.min(k9aVar.getWidth(), this.z.getHeight() - i6) - bm.O(40.0f);
                } else {
                    min = Math.min(k9aVar.getWidth(), this.z.getHeight() - i6) / 1.8f;
                }
                i = (int) min;
            }
            int i7 = (i / 2) + i5;
            if (this.G != null) {
                i2 = bm.M(40.0f);
            } else {
                i2 = 0;
            }
            float max = Math.max(i7 + i2, ((this.z.getHeight() - i6) - this.I) / 2);
            if (this.S) {
                max += bm.M(40.0f);
            }
            canvas.translate(this.z.getWidth() / 2, this.e + max);
            int i8 = (int) (i * ((this.F * 0.8f) / 0.8f));
            if (this.V == 3) {
                canvas.translate(0.0f, bm.M(70.0f));
            }
            boolean z4 = this.S;
            float f5 = this.F;
            ImageReceiver imageReceiver2 = this.B;
            if (z4) {
                float f6 = i8;
                float f7 = 0.6669f * f6;
                imageReceiver.setAlpha(f5);
                float f8 = f6 - f7;
                float f9 = f6 / 2.0f;
                imageReceiver.g0((f8 - f9) - (0.0546875f * f6), (f8 / 2.0f) - f9, f7, f7);
                imageReceiver.g(canvas);
                imageReceiver2.setAlpha(this.F);
                float f10 = (-i8) / 2.0f;
                imageReceiver2.g0(f10, f10, f6, f6);
                imageReceiver2.g(canvas);
            } else {
                imageReceiver.setAlpha(f5);
                float f11 = (-i8) / 2.0f;
                float f12 = i8;
                imageReceiver.g0(f11, f11, f12, f12);
                imageReceiver.g(canvas);
            }
            if (this.C != null) {
                canvas.save();
                float f13 = (-i8) / 2.0f;
                canvas.translate(f13, f13);
                float f14 = i8;
                canvas.scale(f14 / this.C.getWidth(), f14 / this.C.getHeight());
                this.C.setAlpha(this.F);
                Path path = this.D;
                if (path == null) {
                    path = new Path();
                    this.D = path;
                }
                path.rewind();
                RectF rectF = bm.P;
                rectF.set(0.0f, 0.0f, this.C.getWidth(), this.C.getHeight());
                float f15 = f14 / 8.0f;
                this.D.addRoundRect(rectF, f15, f15, Path.Direction.CW);
                canvas.clipPath(this.D);
                this.C.draw(canvas);
                canvas.restore();
            }
            if (this.V == 1 && !this.m && (drawable = this.J) != null) {
                int intrinsicWidth = drawable.getIntrinsicWidth();
                int intrinsicHeight = this.J.getIntrinsicHeight();
                int M = (int) (imageReceiver.Q0.top - bm.M(((this.d / bm.M(60.0f)) * 6.0f) + 17.0f));
                this.J.setAlpha((int) ((1.0f - this.g) * 255.0f));
                this.J.setBounds((-intrinsicWidth) / 2, (-intrinsicHeight) + M, intrinsicWidth / 2, M);
                this.J.draw(canvas);
            }
            if (this.G != null) {
                if (this.S) {
                    canvas.translate((-staticLayout.getWidth()) / 2.0f, ((-imageReceiver2.O0) / 2.0f) - bm.M(30.0f));
                } else {
                    canvas.translate((-staticLayout.getWidth()) / 2.0f, ((-imageReceiver.O0) / 2.0f) - bm.M(30.0f));
                }
                f0.setAlpha((int) (this.F * 255.0f));
                this.G.draw(canvas);
            }
            canvas.restore();
            boolean z5 = this.E;
            float f16 = this.F;
            if (z5) {
                if (f16 != 1.0f) {
                    long currentTimeMillis = System.currentTimeMillis();
                    long j = currentTimeMillis - this.H;
                    this.H = currentTimeMillis;
                    this.F = (((float) j) / 120.0f) + this.F;
                    this.z.invalidate();
                    if (this.F > 1.0f) {
                        this.F = 1.0f;
                    }
                }
            } else if (f16 != 0.0f) {
                long currentTimeMillis2 = System.currentTimeMillis();
                long j2 = currentTimeMillis2 - this.H;
                this.H = currentTimeMillis2;
                this.F -= ((float) j2) / 120.0f;
                this.z.invalidate();
                float f17 = this.F;
                if (f17 < 0.0f) {
                    this.F = 0.0f;
                    f17 = 0.0f;
                }
                if (f17 == 0.0f) {
                    imageReceiver.e0(null);
                    bm.O3(this.w);
                    bm.g3(new py2(this, (byte) 1));
                    Bitmap bitmap = this.v;
                    if (bitmap != null) {
                        bitmap.recycle();
                        this.v = null;
                    }
                    bm.X3(this.O, false, 1.0f, true, false);
                    this.M = 0.0f;
                    try {
                        if (this.y.getParent() != null) {
                            ((WindowManager) this.w.getSystemService("window")).removeView(this.y);
                        }
                    } catch (Exception e) {
                        zf4.g(e, true);
                    }
                }
            }
        }
    }

    public final boolean h(MotionEvent motionEvent, bi9 bi9Var, dz2 dz2Var, k0c k0cVar) {
        int i;
        this.l = dz2Var;
        if (dz2Var != null) {
            this.m = dz2Var.j();
            this.n = this.l.o();
        }
        dz2 dz2Var2 = this.l;
        if ((dz2Var2 == null || dz2Var2.h()) && motionEvent.getAction() == 0) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            int childCount = bi9Var.getChildCount();
            int i2 = 0;
            while (true) {
                if (i2 < childCount) {
                    View childAt = bi9Var.getChildAt(i2);
                    if (childAt == null) {
                        break;
                    }
                    int top = childAt.getTop();
                    int bottom = childAt.getBottom();
                    int left = childAt.getLeft();
                    int right = childAt.getRight();
                    if (top <= y && bottom >= y && left <= x && right >= x) {
                        boolean z = childAt instanceof reb;
                        ImageReceiver imageReceiver = this.A;
                        if (z) {
                            if (((reb) childAt).a.D()) {
                                imageReceiver.o0(0);
                                i = 0;
                            }
                            i = -1;
                        } else if (childAt instanceof oeb) {
                            if (((oeb) childAt).a.getImageReceiver().m() != null) {
                                imageReceiver.o0(0);
                                i = 0;
                            }
                            i = -1;
                        } else {
                            i = 2;
                            if (childAt instanceof jz2) {
                                jz2 jz2Var = (jz2) childAt;
                                if (jz2Var.a.m() != null) {
                                    byte b = jz2Var.Q;
                                    if (b == 6) {
                                        imageReceiver.o0(0);
                                        i = 0;
                                    } else if (b == 2 && jz2Var.w) {
                                        imageReceiver.o0(bm.M(6.0f));
                                        i = 1;
                                    }
                                }
                                i = -1;
                            } else if (childAt instanceof e14) {
                                imageReceiver.o0(0);
                            } else if ((childAt instanceof w44) && ((w44) childAt).getSpan() != null) {
                                imageReceiver.o0(0);
                            } else {
                                if ((childAt instanceof mrb) && (((mrb) childAt).b instanceof qm)) {
                                    imageReceiver.o0(0);
                                }
                                i = -1;
                            }
                        }
                        if (i != -1) {
                            this.a = x;
                            this.b = y;
                            this.h = childAt;
                            rw6 rw6Var = new rw6(this, bi9Var, i, k0cVar, (byte) 18);
                            this.j = rw6Var;
                            bm.h3(rw6Var, 200L);
                            return true;
                        }
                    } else {
                        i2++;
                    }
                } else {
                    break;
                }
            }
        }
        return false;
    }

    public final boolean i(android.view.MotionEvent r17, defpackage.bi9 r18, java.lang.Object r19, defpackage.dz2 r20, defpackage.k0c r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fz2.i(android.view.MotionEvent, bi9, java.lang.Object, dz2, k0c):boolean");
    }

    public final void j(org.telegram.tgnet.TLRPC.Document r38, defpackage.iia r39, java.lang.String r40, java.lang.String r41, org.telegram.tgnet.TLRPC.BotInlineResult r42, int r43, boolean r44, java.lang.Object r45, defpackage.k0c r46, int r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fz2.j(org.telegram.tgnet.TLRPC$Document, iia, java.lang.String, java.lang.String, org.telegram.tgnet.TLRPC$BotInlineResult, int, boolean, java.lang.Object, k0c, int):void");
    }

    public final void k() {
        rw6 rw6Var = this.j;
        if (rw6Var != null) {
            bm.r(rw6Var);
            this.j = null;
        }
        View view = this.h;
        if (view != null) {
            if (view instanceof reb) {
                ((reb) view).setScaled(false);
            } else if (view instanceof oeb) {
                ((oeb) view).setScaled(false);
            } else if (view instanceof jz2) {
                ((jz2) view).setScaled(false);
            }
            this.h = null;
        }
    }

    public final void l(dz2 dz2Var) {
        this.l = dz2Var;
        if (dz2Var != null) {
            this.m = dz2Var.j();
            this.n = this.l.o();
        }
    }

    public final void m(Activity activity) {
        int i = znc.t0;
        this.r = i;
        ImageReceiver imageReceiver = this.A;
        imageReceiver.d = i;
        imageReceiver.k0(Integer.MAX_VALUE);
        int i2 = this.r;
        ImageReceiver imageReceiver2 = this.B;
        imageReceiver2.d = i2;
        imageReceiver2.k0(Integer.MAX_VALUE);
        if (this.w == activity) {
            return;
        }
        this.w = activity;
        this.J = activity.getResources().getDrawable(2131232604);
        this.y = new kd((byte) 16, activity, this);
        rwc rwcVar = new rwc(this.y);
        kd kdVar = this.y;
        sm0 sm0Var = this.t;
        sm0Var.h = rwcVar;
        sm0Var.i = kdVar;
        sm0Var.g = new oj9(0, false);
        this.y.setFocusable(true);
        this.y.setFocusableInTouchMode(true);
        this.y.setSystemUiVisibility(1792);
        kd kdVar2 = this.y;
        ry2 ry2Var = new ry2(this);
        WeakHashMap weakHashMap = cvc.a;
        uuc.i(kdVar2, ry2Var);
        k9a k9aVar = new k9a(this, activity);
        this.z = k9aVar;
        k9aVar.setFocusable(false);
        this.y.addView(this.z, o6f.e(-1, -1, 51));
        this.z.setOnTouchListener(new c7(this, (byte) 3));
        pk7.u1(this.r);
        this.I = pk7.d1().getInt("kbd_height", bm.M(200.0f));
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.x = layoutParams;
        layoutParams.height = -1;
        layoutParams.format = -3;
        layoutParams.width = -1;
        layoutParams.gravity = 48;
        layoutParams.type = 99;
        layoutParams.flags = -2147286784;
        bm.m(layoutParams);
        imageReceiver.S0 = true;
        imageReceiver.K0 = true;
        imageReceiver.n0(this.z);
        imageReceiver2.S0 = true;
        imageReceiver2.K0 = true;
        imageReceiver2.n0(this.z);
    }

    public final boolean n(View view) {
        if (!(view instanceof reb)) {
            return false;
        }
        Activity X = bm.X(view.getContext());
        if (X == null) {
            return true;
        }
        m(X);
        reb rebVar = (reb) view;
        View view2 = this.h;
        if (view2 instanceof reb) {
            ((reb) view2).setScaled(false);
        } else if (view2 instanceof oeb) {
            ((oeb) view2).setScaled(false);
        } else if (view2 instanceof jz2) {
            ((jz2) view2).setScaled(false);
        }
        this.h = rebVar;
        TLRPC.Document sticker = rebVar.getSticker();
        iia stickerPath = rebVar.getStickerPath();
        String str = null;
        String W = fc7.W(rebVar.getSticker(), null, Integer.valueOf(this.r));
        dz2 dz2Var = this.l;
        if (dz2Var != null) {
            str = dz2Var.E(false);
        }
        j(sticker, stickerPath, W, str, null, 0, rebVar.E, rebVar.getParentObject(), this.c0, 0);
        bz2 bz2Var = this.U;
        bm.r(bz2Var);
        bm.h3(bz2Var, 16L);
        rebVar.setScaled(true);
        return true;
    }
}
