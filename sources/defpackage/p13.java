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
public final class p13 {
    public static TextPaint f0;
    public static volatile p13 g0;
    public final ImageReceiver A;
    public final ImageReceiver B;
    public ke8 C;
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
    public p19 O;
    public e51 P;
    public FrameLayout Q;
    public boolean R;
    public boolean S;
    public TLRPC.TL_messages_stickerSet T;
    public final l13 U;
    public int V;
    public TLRPC.Document W;
    public xpa X;
    public String Y;
    public TLRPC.BotInlineResult Z;
    public int a;
    public TLRPC.InputStickerSet a0;
    public int b;
    public Object b0;
    public float c;
    public h8c c0;
    public float d;
    public VibrationEffect d0;
    public boolean e0;
    public float f;
    public float g;
    public View h;
    public boolean i;
    public u27 j;
    public o8 k;
    public n13 l;
    public boolean m;
    public boolean n;
    public ArrayList o;
    public boolean p;
    public int r;
    public final gb5 s;
    public final ko0 t;
    public final ColorDrawable u;
    public Bitmap v;
    public Activity w;
    public WindowManager.LayoutParams x;
    public me y;
    public wga z;
    public float e = 0.0f;
    public b36 q = b36.e;

    public p13() {
        gb5 gb5Var = new gb5();
        this.s = gb5Var;
        this.t = new ko0(gb5Var, gb5Var, gb5Var);
        this.u = new ColorDrawable(1895825408);
        this.A = new ImageReceiver(null);
        this.B = new ImageReceiver(null);
        this.E = false;
        this.I = cn.M(200.0f);
        this.N = new Paint(1);
        this.U = new l13(this);
    }

    public static p13 e() {
        p13 p13Var;
        p13 p13Var2 = g0;
        if (p13Var2 == null) {
            synchronized (PhotoViewer.class) {
                p13Var = g0;
                if (p13Var == null) {
                    p13Var = new p13();
                    g0 = p13Var;
                }
            }
            return p13Var;
        }
        return p13Var2;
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
        kn9 kn9Var;
        String str2;
        kn9 kn9Var2;
        e eVar;
        n13 n13Var = this.l;
        if (n13Var != null) {
            TLRPC.TL_messageMediaPoll e = n13Var.e();
            TLRPC.PollAnswer j = this.l.j();
            if (e != null && e.poll != null && j != null) {
                TLRPC.PollAnswerVoters I1 = fi7.I1(e, j.option);
                if (I1 != null && I1.voters > 0 && fi7.A(e)) {
                    z = true;
                } else {
                    z = false;
                }
                if (!fi7.i5(e) && !e.poll.closed && !this.l.d()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!z2 && fi7.E(e)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z) {
                    kn9 kn9Var3 = new kn9(this.r, this.c0, actionBarPopupWindow$ActionBarPopupWindowLayout.getContext());
                    g76 g76Var = new g76(actionBarPopupWindow$ActionBarPopupWindowLayout, this.c0);
                    View view = g76Var.I;
                    int b = actionBarPopupWindow$ActionBarPopupWindowLayout.b(view);
                    int i3 = l8c.y8;
                    g76Var.W(l8c.q1(0.06f, l8c.u0(i3, this.c0)));
                    no0 k = fie.k(this.c0);
                    if (view != null) {
                        kn9Var = kn9Var3;
                        str2 = null;
                        io0 c = this.t.c(view, null, true);
                        c.q(k);
                        view.setBackground(c);
                    } else {
                        kn9Var = kn9Var3;
                        str2 = null;
                    }
                    g76Var.b(2131231249, xo6.M0(2131753710, str2), new d13(actionBarPopupWindow$ActionBarPopupWindowLayout, (byte) 0), false);
                    g76Var.k();
                    fi7 B = this.l.B();
                    Activity activity = this.w;
                    if ((activity instanceof LaunchActivity) && B != null) {
                        LaunchActivity launchActivity = (LaunchActivity) activity;
                        if (launchActivity.O() != null && launchActivity.O().getLastFragment() != null) {
                            eVar = launchActivity.O().getLastFragment();
                        } else {
                            eVar = null;
                        }
                        if (eVar != null) {
                            yuc a = kn9Var.a(eVar, fi7.E0(B.k), B.i1(), j.option, I1.voters, new ww1(this, eVar, (byte) 13));
                            kn9Var2 = kn9Var;
                            g76Var.q(a);
                            kn9Var2.setText(xo6.G(I1.voters, "PollVotesCount", new Object[0]));
                            kn9Var2.a.d(I1.recent_voters, false);
                            kn9Var2.setLayoutParams(mgf.o(-1, 48));
                            int i4 = l8c.C5;
                            l4a W = l8c.W(l8c.u0(i4, this.c0), 12, 0);
                            j9c M = n9c.M(i4);
                            h8c h8cVar = this.c0;
                            kn9Var2.setBackground(W);
                            n9c.j(kn9Var2, W, null, M, h8cVar);
                            kn9Var2.setOnClickListener(new v0(actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 5));
                            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(kn9Var2);
                            View l8Var = new l8(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext(), this.c0);
                            l8Var.setTag(2131296439, 1);
                            f = 0.06f;
                            n9c.i(l8Var, n9c.K(0.06f, i3), this.c0);
                            i = -1;
                            l8Var.setLayoutParams(mgf.o(-1, 8));
                            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(l8Var);
                        }
                    }
                    kn9Var2 = kn9Var;
                    kn9Var2.setText(xo6.G(I1.voters, "PollVotesCount", new Object[0]));
                    kn9Var2.a.d(I1.recent_voters, false);
                    kn9Var2.setLayoutParams(mgf.o(-1, 48));
                    int i42 = l8c.C5;
                    l4a W2 = l8c.W(l8c.u0(i42, this.c0), 12, 0);
                    j9c M2 = n9c.M(i42);
                    h8c h8cVar2 = this.c0;
                    kn9Var2.setBackground(W2);
                    n9c.j(kn9Var2, W2, null, M2, h8cVar2);
                    kn9Var2.setOnClickListener(new v0(actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 5));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(kn9Var2);
                    View l8Var2 = new l8(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext(), this.c0);
                    l8Var2.setTag(2131296439, 1);
                    f = 0.06f;
                    n9c.i(l8Var2, n9c.K(0.06f, i3), this.c0);
                    i = -1;
                    l8Var2.setLayoutParams(mgf.o(-1, 8));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(l8Var2);
                } else {
                    f = 0.06f;
                    i = -1;
                }
                if (z2) {
                    i2 = i;
                    str = null;
                    f2 = f;
                    t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232372, xo6.M0(2131746717, null), false, this.c0).setOnClickListener(new c13(this, (byte) 2));
                } else {
                    f2 = f;
                    i2 = i;
                    str = null;
                }
                if (z3) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                    t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232429, xo6.M0(2131743270, str), false, this.c0).setOnClickListener(new c13(this, (byte) 3));
                } else {
                    actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                }
                if (!z && (z2 || z3)) {
                    View l8Var3 = new l8(actionBarPopupWindow$ActionBarPopupWindowLayout2.getContext(), this.c0);
                    l8Var3.setTag(2131296439, 1);
                    n9c.i(l8Var3, n9c.K(f2, l8c.y8), this.c0);
                    l8Var3.setLayoutParams(mgf.o(i2, 8));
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
            cn.r(this.U);
            this.F = 1.0f;
            this.H = System.currentTimeMillis();
            this.z.invalidate();
            this.W = null;
            this.a0 = null;
            this.Y = null;
            this.l = null;
            this.E = false;
            cn.h3(new a13(this, (byte) 0), 200L);
            p19 p19Var = this.O;
            if (p19Var != null) {
                p19Var.animate().alpha(0.0f).translationY(cn.M(56.0f)).setDuration(150L).setInterpolator(m93.f).start();
            }
            FrameLayout frameLayout = this.Q;
            if (frameLayout != null) {
                frameLayout.animate().alpha(0.0f).setDuration(150L).scaleX(0.6f).scaleY(0.6f).setInterpolator(m93.f).start();
            }
            j38.e().k(j38.m1, 8);
        }
    }

    public final void c() {
        ga3 reactionsWindow;
        e51 e51Var = this.P;
        if (e51Var != null && (reactionsWindow = e51Var.getReactionsWindow()) != null && !reactionsWindow.r) {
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
            j19.u(actionBarPopupWindow$ActionBarPopupWindowLayout.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).translationY(cn.M(-12.0f)), m93.h, 320L);
            this.L = null;
            this.K = false;
            if (this.R) {
                b();
            }
        }
    }

    public final void f(Bitmap bitmap, Bitmap bitmap2) {
        this.A.u0(true, false);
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
        gb5 gb5Var = this.s;
        gb5Var.b(bitmap2);
        vn0.d(gb5Var, this.y);
        this.t.d();
        this.e0 = false;
        wga wgaVar = this.z;
        if (wgaVar != null) {
            wgaVar.invalidate();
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
                imageReceiver.u0(false, false);
                qca.d(new pc2(this, (byte) 11));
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
                        canvas.drawColor(l8c.q1(this.M, l8c.u0(l8c.U6, this.c0)));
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
            b36 b36Var = this.q;
            int i4 = b36Var.d;
            int i5 = b36Var.b;
            int i6 = i4 + i5;
            if (this.V == 1) {
                i = Math.min(this.z.getWidth(), this.z.getHeight() - i6) - cn.M(40.0f);
            } else {
                boolean z3 = this.S;
                wga wgaVar = this.z;
                if (z3) {
                    min = Math.min(wgaVar.getWidth(), this.z.getHeight() - i6) - cn.O(40.0f);
                } else {
                    min = Math.min(wgaVar.getWidth(), this.z.getHeight() - i6) / 1.8f;
                }
                i = (int) min;
            }
            int i7 = (i / 2) + i5;
            if (this.G != null) {
                i2 = cn.M(40.0f);
            } else {
                i2 = 0;
            }
            float max = Math.max(i7 + i2, ((this.z.getHeight() - i6) - this.I) / 2);
            if (this.S) {
                max += cn.M(40.0f);
            }
            canvas.translate(this.z.getWidth() / 2, this.e + max);
            int i8 = (int) (i * ((this.F * 0.8f) / 0.8f));
            if (this.V == 3) {
                canvas.translate(0.0f, cn.M(70.0f));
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
                imageReceiver.h0((f8 - f9) - (0.0546875f * f6), (f8 / 2.0f) - f9, f7, f7);
                imageReceiver.g(canvas);
                imageReceiver2.setAlpha(this.F);
                float f10 = (-i8) / 2.0f;
                imageReceiver2.h0(f10, f10, f6, f6);
                imageReceiver2.g(canvas);
            } else {
                imageReceiver.setAlpha(f5);
                float f11 = (-i8) / 2.0f;
                float f12 = i8;
                imageReceiver.h0(f11, f11, f12, f12);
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
                RectF rectF = cn.P;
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
                int M = (int) (imageReceiver.T0.top - cn.M(((this.d / cn.M(60.0f)) * 6.0f) + 17.0f));
                this.J.setAlpha((int) ((1.0f - this.g) * 255.0f));
                this.J.setBounds((-intrinsicWidth) / 2, (-intrinsicHeight) + M, intrinsicWidth / 2, M);
                this.J.draw(canvas);
            }
            if (this.G != null) {
                if (this.S) {
                    canvas.translate((-staticLayout.getWidth()) / 2.0f, ((-imageReceiver2.R0) / 2.0f) - cn.M(30.0f));
                } else {
                    canvas.translate((-staticLayout.getWidth()) / 2.0f, ((-imageReceiver.R0) / 2.0f) - cn.M(30.0f));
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
                    imageReceiver.f0(null);
                    cn.O3(this.w);
                    cn.g3(new a13(this, (byte) 1));
                    Bitmap bitmap = this.v;
                    if (bitmap != null) {
                        bitmap.recycle();
                        this.v = null;
                    }
                    cn.X3(this.O, false, 1.0f, true, false);
                    this.M = 0.0f;
                    try {
                        if (this.y.getParent() != null) {
                            ((WindowManager) this.w.getSystemService("window")).removeView(this.y);
                        }
                    } catch (Exception e) {
                        tk4.g(e, true);
                    }
                }
            }
        }
    }

    public final boolean h(MotionEvent motionEvent, uo9 uo9Var, n13 n13Var, h8c h8cVar) {
        int i;
        this.l = n13Var;
        if (n13Var != null) {
            this.m = n13Var.n();
            this.n = this.l.s();
        }
        n13 n13Var2 = this.l;
        if ((n13Var2 == null || n13Var2.l()) && motionEvent.getAction() == 0) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            int childCount = uo9Var.getChildCount();
            int i2 = 0;
            while (true) {
                if (i2 < childCount) {
                    View childAt = uo9Var.getChildAt(i2);
                    if (childAt == null) {
                        break;
                    }
                    int top = childAt.getTop();
                    int bottom = childAt.getBottom();
                    int left = childAt.getLeft();
                    int right = childAt.getRight();
                    if (top <= y && bottom >= y && left <= x && right >= x) {
                        boolean z = childAt instanceof mmb;
                        ImageReceiver imageReceiver = this.A;
                        if (z) {
                            if (((mmb) childAt).a.D()) {
                                imageReceiver.p0(0);
                                i = 0;
                            }
                            i = -1;
                        } else if (childAt instanceof jmb) {
                            if (((jmb) childAt).a.getImageReceiver().m() != null) {
                                imageReceiver.p0(0);
                                i = 0;
                            }
                            i = -1;
                        } else {
                            i = 2;
                            if (childAt instanceof t13) {
                                t13 t13Var = (t13) childAt;
                                if (t13Var.a.m() != null) {
                                    byte b = t13Var.T;
                                    if (b == 6) {
                                        imageReceiver.p0(0);
                                        i = 0;
                                    } else if (b == 2 && t13Var.w) {
                                        imageReceiver.p0(cn.M(6.0f));
                                        i = 1;
                                    }
                                }
                                i = -1;
                            } else if (childAt instanceof h54) {
                                imageReceiver.p0(0);
                            } else if ((childAt instanceof y84) && ((y84) childAt).getSpan() != null) {
                                imageReceiver.p0(0);
                            } else {
                                if ((childAt instanceof hzb) && (((hzb) childAt).b instanceof rn)) {
                                    imageReceiver.p0(0);
                                }
                                i = -1;
                            }
                        }
                        if (i != -1) {
                            this.a = x;
                            this.b = y;
                            this.h = childAt;
                            u27 u27Var = new u27(this, uo9Var, i, h8cVar, (byte) 18);
                            this.j = u27Var;
                            cn.h3(u27Var, 200L);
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

    public final boolean i(android.view.MotionEvent r17, defpackage.uo9 r18, java.lang.Object r19, defpackage.n13 r20, defpackage.h8c r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p13.i(android.view.MotionEvent, uo9, java.lang.Object, n13, h8c):boolean");
    }

    public final void j(org.telegram.tgnet.TLRPC.Document r38, defpackage.xpa r39, java.lang.String r40, java.lang.String r41, org.telegram.tgnet.TLRPC.BotInlineResult r42, int r43, boolean r44, java.lang.Object r45, defpackage.h8c r46, int r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p13.j(org.telegram.tgnet.TLRPC$Document, xpa, java.lang.String, java.lang.String, org.telegram.tgnet.TLRPC$BotInlineResult, int, boolean, java.lang.Object, h8c, int):void");
    }

    public final void k() {
        u27 u27Var = this.j;
        if (u27Var != null) {
            cn.r(u27Var);
            this.j = null;
        }
        View view = this.h;
        if (view != null) {
            if (view instanceof mmb) {
                ((mmb) view).setScaled(false);
            } else if (view instanceof jmb) {
                ((jmb) view).setScaled(false);
            } else if (view instanceof t13) {
                ((t13) view).setScaled(false);
            }
            this.h = null;
        }
    }

    public final void l(n13 n13Var) {
        this.l = n13Var;
        if (n13Var != null) {
            this.m = n13Var.n();
            this.n = this.l.s();
        }
    }

    public final void m(Activity activity) {
        int i = hwc.w0;
        this.r = i;
        ImageReceiver imageReceiver = this.A;
        imageReceiver.d = i;
        imageReceiver.l0(Integer.MAX_VALUE);
        int i2 = this.r;
        ImageReceiver imageReceiver2 = this.B;
        imageReceiver2.d = i2;
        imageReceiver2.l0(Integer.MAX_VALUE);
        if (this.w == activity) {
            return;
        }
        this.w = activity;
        this.J = activity.getResources().getDrawable(2131232605);
        this.y = new me((byte) 16, activity, this);
        c6d c6dVar = new c6d(this.y);
        me meVar = this.y;
        ko0 ko0Var = this.t;
        ko0Var.h = c6dVar;
        ko0Var.i = meVar;
        ko0Var.g = new hq9(0, false);
        this.y.setFocusable(true);
        this.y.setFocusableInTouchMode(true);
        this.y.setSystemUiVisibility(1792);
        me meVar2 = this.y;
        b13 b13Var = new b13(this);
        WeakHashMap weakHashMap = m4d.a;
        e4d.i(meVar2, b13Var);
        wga wgaVar = new wga(this, activity);
        this.z = wgaVar;
        wgaVar.setFocusable(false);
        this.y.addView(this.z, mgf.e(-1, -1, 51));
        this.z.setOnTouchListener(new c7(this, (byte) 3));
        pq7.v1(this.r);
        this.I = pq7.e1().getInt("kbd_height", cn.M(200.0f));
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.x = layoutParams;
        layoutParams.height = -1;
        layoutParams.format = -3;
        layoutParams.width = -1;
        layoutParams.gravity = 48;
        layoutParams.type = 99;
        layoutParams.flags = -2147286784;
        cn.m(layoutParams);
        imageReceiver.V0 = true;
        imageReceiver.N0 = true;
        imageReceiver.o0(this.z);
        imageReceiver2.V0 = true;
        imageReceiver2.N0 = true;
        imageReceiver2.o0(this.z);
    }

    public final boolean n(View view) {
        if (!(view instanceof mmb)) {
            return false;
        }
        Activity X = cn.X(view.getContext());
        if (X == null) {
            return true;
        }
        m(X);
        mmb mmbVar = (mmb) view;
        View view2 = this.h;
        if (view2 instanceof mmb) {
            ((mmb) view2).setScaled(false);
        } else if (view2 instanceof jmb) {
            ((jmb) view2).setScaled(false);
        } else if (view2 instanceof t13) {
            ((t13) view2).setScaled(false);
        }
        this.h = mmbVar;
        TLRPC.Document sticker = mmbVar.getSticker();
        xpa stickerPath = mmbVar.getStickerPath();
        String str = null;
        String W = fi7.W(mmbVar.getSticker(), null, Integer.valueOf(this.r));
        n13 n13Var = this.l;
        if (n13Var != null) {
            str = n13Var.I(false);
        }
        j(sticker, stickerPath, W, str, null, 0, mmbVar.H, mmbVar.getParentObject(), this.c0, 0);
        l13 l13Var = this.U;
        cn.r(l13Var);
        cn.h3(l13Var, 16L);
        mmbVar.setScaled(true);
        return true;
    }
}
