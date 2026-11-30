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
public final class ax2 {
    public static TextPaint f0;
    public static volatile ax2 g0;
    public final ImageReceiver A;
    public final ImageReceiver B;
    public nz7 C;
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
    public qm8 O;
    public e21 P;
    public FrameLayout Q;
    public boolean R;
    public boolean S;
    public TLRPC.TL_messages_stickerSet T;
    public final ww2 U;
    public int V;
    public TLRPC.Document W;
    public w9a X;
    public String Y;
    public TLRPC.BotInlineResult Z;
    public int a;
    public TLRPC.InputStickerSet a0;
    public int b;
    public Object b0;
    public float c;
    public kqb c0;
    public float d;
    public VibrationEffect d0;
    public boolean e0;
    public float f;
    public float g;
    public View h;
    public boolean i;
    public kq6 j;
    public m8 k;
    public yw2 l;
    public boolean m;
    public boolean n;
    public ArrayList o;
    public boolean p;
    public int r;
    public final k05 s;
    public final ll0 t;
    public final ColorDrawable u;
    public Bitmap v;
    public Activity w;
    public WindowManager.LayoutParams x;
    public yc y;
    public st z;
    public float e = 0.0f;
    public lr5 q = lr5.e;

    public ax2() {
        k05 k05Var = new k05();
        this.s = k05Var;
        this.t = new ll0(k05Var, k05Var, k05Var);
        this.u = new ColorDrawable(1895825408);
        this.A = new ImageReceiver(null);
        this.B = new ImageReceiver(null);
        this.E = false;
        this.I = gl.M(200.0f);
        this.N = new Paint(1);
        this.U = new ww2(this);
    }

    public static ax2 e() {
        ax2 ax2Var;
        ax2 ax2Var2 = g0;
        if (ax2Var2 == null) {
            synchronized (PhotoViewer.class) {
                ax2Var = g0;
                if (ax2Var == null) {
                    ax2Var = new ax2();
                    g0 = ax2Var;
                }
            }
            return ax2Var;
        }
        return ax2Var2;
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
        z79 z79Var;
        String str2;
        z79 z79Var2;
        e eVar;
        yw2 yw2Var = this.l;
        if (yw2Var != null) {
            TLRPC.TL_messageMediaPoll d = yw2Var.d();
            TLRPC.PollAnswer g = this.l.g();
            if (d != null && d.poll != null && g != null) {
                TLRPC.PollAnswerVoters E1 = y57.E1(d, g.option);
                if (E1 != null && E1.voters > 0 && y57.A(d)) {
                    z = true;
                } else {
                    z = false;
                }
                if (!y57.V4(d) && !d.poll.closed && !this.l.c()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!z2 && y57.D(d)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z) {
                    z79 z79Var3 = new z79(this.r, this.c0, actionBarPopupWindow$ActionBarPopupWindowLayout.getContext());
                    gv5 gv5Var = new gv5(actionBarPopupWindow$ActionBarPopupWindowLayout, this.c0);
                    View view = gv5Var.G;
                    int b = actionBarPopupWindow$ActionBarPopupWindowLayout.b(view);
                    int i3 = pqb.E8;
                    gv5Var.W(pqb.p1(0.06f, pqb.v0(i3, this.c0)));
                    ol0 k = awd.k(this.c0);
                    if (view != null) {
                        z79Var = z79Var3;
                        str2 = null;
                        jl0 c = this.t.c(view, null, true);
                        c.q(k);
                        view.setBackground(c);
                    } else {
                        z79Var = z79Var3;
                        str2 = null;
                    }
                    gv5Var.b(2131231246, sc6.M0(2131753741, str2), new ow2(actionBarPopupWindow$ActionBarPopupWindowLayout, (byte) 0), false);
                    gv5Var.k();
                    y57 x = this.l.x();
                    Activity activity = this.w;
                    if ((activity instanceof LaunchActivity) && x != null) {
                        LaunchActivity launchActivity = (LaunchActivity) activity;
                        if (launchActivity.N() != null && launchActivity.N().getLastFragment() != null) {
                            eVar = launchActivity.N().getLastFragment();
                        } else {
                            eVar = null;
                        }
                        if (eVar != null) {
                            hcc a = z79Var.a(eVar, y57.B0(x.k), x.e1(), g.option, E1.voters, new ux1(this, eVar, (byte) 11));
                            z79Var2 = z79Var;
                            gv5Var.q(a);
                            z79Var2.setText(sc6.G(E1.voters, "PollVotesCount", new Object[0]));
                            z79Var2.a.d(E1.recent_voters, false);
                            z79Var2.setLayoutParams(que.o(-1, 48));
                            int i4 = pqb.I5;
                            hf0 Y = pqb.Y(pqb.v0(i4, this.c0), 12, 0);
                            jrb M = nrb.M(i4);
                            kqb kqbVar = this.c0;
                            z79Var2.setBackground(Y);
                            nrb.j(z79Var2, Y, null, M, kqbVar);
                            z79Var2.setOnClickListener(new w0(actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 5));
                            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(z79Var2);
                            View j8Var = new j8(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext(), this.c0);
                            j8Var.setTag(2131296439, 1);
                            f = 0.06f;
                            nrb.i(j8Var, nrb.K(0.06f, i3), this.c0);
                            i = -1;
                            j8Var.setLayoutParams(que.o(-1, 8));
                            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(j8Var);
                        }
                    }
                    z79Var2 = z79Var;
                    z79Var2.setText(sc6.G(E1.voters, "PollVotesCount", new Object[0]));
                    z79Var2.a.d(E1.recent_voters, false);
                    z79Var2.setLayoutParams(que.o(-1, 48));
                    int i42 = pqb.I5;
                    hf0 Y2 = pqb.Y(pqb.v0(i42, this.c0), 12, 0);
                    jrb M2 = nrb.M(i42);
                    kqb kqbVar2 = this.c0;
                    z79Var2.setBackground(Y2);
                    nrb.j(z79Var2, Y2, null, M2, kqbVar2);
                    z79Var2.setOnClickListener(new w0(actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 5));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(z79Var2);
                    View j8Var2 = new j8(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext(), this.c0);
                    j8Var2.setTag(2131296439, 1);
                    f = 0.06f;
                    nrb.i(j8Var2, nrb.K(0.06f, i3), this.c0);
                    i = -1;
                    j8Var2.setLayoutParams(que.o(-1, 8));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(j8Var2);
                } else {
                    f = 0.06f;
                    i = -1;
                }
                if (z2) {
                    i2 = i;
                    str = null;
                    f2 = f;
                    r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232365, sc6.M0(2131746875, null), false, this.c0).setOnClickListener(new nw2(this, (byte) 2));
                } else {
                    f2 = f;
                    i2 = i;
                    str = null;
                }
                if (z3) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                    r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232422, sc6.M0(2131743471, str), false, this.c0).setOnClickListener(new nw2(this, (byte) 3));
                } else {
                    actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                }
                if (!z && (z2 || z3)) {
                    View j8Var3 = new j8(actionBarPopupWindow$ActionBarPopupWindowLayout2.getContext(), this.c0);
                    j8Var3.setTag(2131296439, 1);
                    nrb.i(j8Var3, nrb.K(f2, pqb.E8), this.c0);
                    j8Var3.setLayoutParams(que.o(i2, 8));
                    actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(j8Var3);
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
            gl.r(this.U);
            this.F = 1.0f;
            this.H = System.currentTimeMillis();
            this.z.invalidate();
            this.W = null;
            this.a0 = null;
            this.Y = null;
            this.l = null;
            this.E = false;
            gl.e3(new lw2(this, (byte) 0), 200L);
            qm8 qm8Var = this.O;
            if (qm8Var != null) {
                qm8Var.animate().alpha(0.0f).translationY(gl.M(56.0f)).setDuration(150L).setInterpolator(t43.f).start();
            }
            FrameLayout frameLayout = this.Q;
            if (frameLayout != null) {
                frameLayout.animate().alpha(0.0f).setDuration(150L).scaleX(0.6f).scaleY(0.6f).setInterpolator(t43.f).start();
            }
            ep7.e().k(ep7.k1, 8);
        }
    }

    public final void c() {
        n53 reactionsWindow;
        e21 e21Var = this.P;
        if (e21Var != null && (reactionsWindow = e21Var.getReactionsWindow()) != null && !reactionsWindow.r) {
            reactionsWindow.d();
            return;
        }
        this.K = false;
        d();
        b();
    }

    public final void d() {
        m8 m8Var = this.k;
        if (m8Var != null) {
            m8Var.dismiss();
            this.k = null;
            return;
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.L;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            km8.t(actionBarPopupWindow$ActionBarPopupWindowLayout.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).translationY(gl.M(-12.0f)), t43.h, 320L);
            this.L = null;
            this.K = false;
            if (this.R) {
                b();
            }
        }
    }

    public final void f(Bitmap bitmap, Bitmap bitmap2) {
        this.A.v0(true, false);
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
        k05 k05Var = this.s;
        k05Var.a(bitmap2);
        uk0.c(k05Var, this.y);
        this.t.d();
        this.e0 = false;
        st stVar = this.z;
        if (stVar != null) {
            stVar.invalidate();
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
                imageReceiver.v0(false, false);
                ww9.d(new t82(this, (byte) 11));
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
                        canvas.drawColor(pqb.p1(this.M, pqb.v0(pqb.a7, this.c0)));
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
            lr5 lr5Var = this.q;
            int i4 = lr5Var.d;
            int i5 = lr5Var.b;
            int i6 = i4 + i5;
            if (this.V == 1) {
                i = Math.min(this.z.getWidth(), this.z.getHeight() - i6) - gl.M(40.0f);
            } else {
                boolean z3 = this.S;
                st stVar = this.z;
                if (z3) {
                    min = Math.min(stVar.getWidth(), this.z.getHeight() - i6) - gl.O(40.0f);
                } else {
                    min = Math.min(stVar.getWidth(), this.z.getHeight() - i6) / 1.8f;
                }
                i = (int) min;
            }
            int i7 = (i / 2) + i5;
            if (this.G != null) {
                i2 = gl.M(40.0f);
            } else {
                i2 = 0;
            }
            float max = Math.max(i7 + i2, ((this.z.getHeight() - i6) - this.I) / 2);
            if (this.S) {
                max += gl.M(40.0f);
            }
            canvas.translate(this.z.getWidth() / 2, this.e + max);
            int i8 = (int) (i * ((this.F * 0.8f) / 0.8f));
            if (this.V == 3) {
                canvas.translate(0.0f, gl.M(70.0f));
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
                imageReceiver.i0((f8 - f9) - (0.0546875f * f6), (f8 / 2.0f) - f9, f7, f7);
                imageReceiver.h(canvas, null);
                imageReceiver2.setAlpha(this.F);
                float f10 = (-i8) / 2.0f;
                imageReceiver2.i0(f10, f10, f6, f6);
                imageReceiver2.h(canvas, null);
            } else {
                imageReceiver.setAlpha(f5);
                float f11 = (-i8) / 2.0f;
                float f12 = i8;
                imageReceiver.i0(f11, f11, f12, f12);
                imageReceiver.h(canvas, null);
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
                RectF rectF = gl.P;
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
                int M = (int) (imageReceiver.Q0.top - gl.M(((this.d / gl.M(60.0f)) * 6.0f) + 17.0f));
                this.J.setAlpha((int) ((1.0f - this.g) * 255.0f));
                this.J.setBounds((-intrinsicWidth) / 2, (-intrinsicHeight) + M, intrinsicWidth / 2, M);
                this.J.draw(canvas);
            }
            if (this.G != null) {
                if (this.S) {
                    canvas.translate((-staticLayout.getWidth()) / 2.0f, ((-imageReceiver2.O0) / 2.0f) - gl.M(30.0f));
                } else {
                    canvas.translate((-staticLayout.getWidth()) / 2.0f, ((-imageReceiver.O0) / 2.0f) - gl.M(30.0f));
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
                    imageReceiver.g0(null);
                    gl.L3(this.w);
                    gl.d3(new lw2(this, (byte) 1));
                    Bitmap bitmap = this.v;
                    if (bitmap != null) {
                        bitmap.recycle();
                        this.v = null;
                    }
                    gl.U3(this.O, false, 1.0f, true, false);
                    this.M = 0.0f;
                    try {
                        if (this.y.getParent() != null) {
                            ((WindowManager) this.w.getSystemService("window")).removeView(this.y);
                        }
                    } catch (Exception e) {
                        yc4.g(e, true);
                    }
                }
            }
        }
    }

    public final boolean h(MotionEvent motionEvent, l99 l99Var, yw2 yw2Var, kqb kqbVar) {
        int i;
        this.l = yw2Var;
        if (yw2Var != null) {
            this.m = yw2Var.i();
            this.n = this.l.n();
        }
        yw2 yw2Var2 = this.l;
        if ((yw2Var2 == null || yw2Var2.h()) && motionEvent.getAction() == 0) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            int childCount = l99Var.getChildCount();
            int i2 = 0;
            while (true) {
                if (i2 < childCount) {
                    View childAt = l99Var.getChildAt(i2);
                    if (childAt == null) {
                        break;
                    }
                    int top = childAt.getTop();
                    int bottom = childAt.getBottom();
                    int left = childAt.getLeft();
                    int right = childAt.getRight();
                    if (top <= y && bottom >= y && left <= x && right >= x) {
                        boolean z = childAt instanceof m5b;
                        ImageReceiver imageReceiver = this.A;
                        if (z) {
                            if (((m5b) childAt).a.E()) {
                                imageReceiver.q0(0);
                                i = 0;
                            }
                            i = -1;
                        } else if (childAt instanceof j5b) {
                            if (((j5b) childAt).a.getImageReceiver().n() != null) {
                                imageReceiver.q0(0);
                                i = 0;
                            }
                            i = -1;
                        } else {
                            i = 2;
                            if (childAt instanceof ex2) {
                                ex2 ex2Var = (ex2) childAt;
                                if (ex2Var.a.n() != null) {
                                    byte b = ex2Var.Q;
                                    if (b == 6) {
                                        imageReceiver.q0(0);
                                        i = 0;
                                    } else if (b == 2 && ex2Var.w) {
                                        imageReceiver.q0(gl.M(6.0f));
                                        i = 1;
                                    }
                                }
                                i = -1;
                            } else if (childAt instanceof ny3) {
                                imageReceiver.q0(0);
                            } else if ((childAt instanceof g24) && ((g24) childAt).getSpan() != null) {
                                imageReceiver.q0(0);
                            } else {
                                if ((childAt instanceof phb) && (((phb) childAt).b instanceof vl)) {
                                    imageReceiver.q0(0);
                                }
                                i = -1;
                            }
                        }
                        if (i != -1) {
                            this.a = x;
                            this.b = y;
                            this.h = childAt;
                            kq6 kq6Var = new kq6(this, l99Var, i, kqbVar, (byte) 18);
                            this.j = kq6Var;
                            gl.e3(kq6Var, 200L);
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

    public final boolean i(android.view.MotionEvent r17, defpackage.l99 r18, java.lang.Object r19, defpackage.yw2 r20, defpackage.kqb r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ax2.i(android.view.MotionEvent, l99, java.lang.Object, yw2, kqb):boolean");
    }

    public final void j(org.telegram.tgnet.TLRPC.Document r38, defpackage.w9a r39, java.lang.String r40, java.lang.String r41, org.telegram.tgnet.TLRPC.BotInlineResult r42, int r43, boolean r44, java.lang.Object r45, defpackage.kqb r46, int r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ax2.j(org.telegram.tgnet.TLRPC$Document, w9a, java.lang.String, java.lang.String, org.telegram.tgnet.TLRPC$BotInlineResult, int, boolean, java.lang.Object, kqb, int):void");
    }

    public final void k() {
        kq6 kq6Var = this.j;
        if (kq6Var != null) {
            gl.r(kq6Var);
            this.j = null;
        }
        View view = this.h;
        if (view != null) {
            if (view instanceof m5b) {
                ((m5b) view).setScaled(false);
            } else if (view instanceof j5b) {
                ((j5b) view).setScaled(false);
            } else if (view instanceof ex2) {
                ((ex2) view).setScaled(false);
            }
            this.h = null;
        }
    }

    public final void l(yw2 yw2Var) {
        this.l = yw2Var;
        if (yw2Var != null) {
            this.m = yw2Var.i();
            this.n = this.l.n();
        }
    }

    public final void m(Activity activity) {
        int i = pdc.t0;
        this.r = i;
        ImageReceiver imageReceiver = this.A;
        imageReceiver.d = i;
        imageReceiver.m0(Integer.MAX_VALUE);
        int i2 = this.r;
        ImageReceiver imageReceiver2 = this.B;
        imageReceiver2.d = i2;
        imageReceiver2.m0(Integer.MAX_VALUE);
        if (this.w == activity) {
            return;
        }
        this.w = activity;
        this.J = activity.getResources().getDrawable(2131232593);
        this.y = new yc((byte) 16, activity, this);
        plc plcVar = new plc(this.y);
        yc ycVar = this.y;
        ll0 ll0Var = this.t;
        ll0Var.h = plcVar;
        ll0Var.i = ycVar;
        ll0Var.g = new za9(0, false);
        this.y.setFocusable(true);
        this.y.setFocusableInTouchMode(true);
        this.y.setSystemUiVisibility(1792);
        yc ycVar2 = this.y;
        mw2 mw2Var = new mw2(this);
        WeakHashMap weakHashMap = zjc.a;
        rjc.i(ycVar2, mw2Var);
        st stVar = new st(this, activity);
        this.z = stVar;
        stVar.setFocusable(false);
        this.y.addView(this.z, que.e(-1, -1, 51));
        this.z.setOnTouchListener(new a7(this, (byte) 3));
        ce7.s1(this.r);
        this.I = ce7.d1().getInt("kbd_height", gl.M(200.0f));
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.x = layoutParams;
        layoutParams.height = -1;
        layoutParams.format = -3;
        layoutParams.width = -1;
        layoutParams.gravity = 48;
        layoutParams.type = 99;
        layoutParams.flags = -2147286784;
        gl.m(layoutParams);
        imageReceiver.S0 = true;
        imageReceiver.K0 = true;
        imageReceiver.p0(this.z);
        imageReceiver2.S0 = true;
        imageReceiver2.K0 = true;
        imageReceiver2.p0(this.z);
    }

    public final boolean n(View view) {
        if (!(view instanceof m5b)) {
            return false;
        }
        Activity X = gl.X(view.getContext());
        if (X == null) {
            return true;
        }
        m(X);
        m5b m5bVar = (m5b) view;
        View view2 = this.h;
        if (view2 instanceof m5b) {
            ((m5b) view2).setScaled(false);
        } else if (view2 instanceof j5b) {
            ((j5b) view2).setScaled(false);
        } else if (view2 instanceof ex2) {
            ((ex2) view2).setScaled(false);
        }
        this.h = m5bVar;
        TLRPC.Document sticker = m5bVar.getSticker();
        w9a stickerPath = m5bVar.getStickerPath();
        String str = null;
        String V = y57.V(m5bVar.getSticker(), null, Integer.valueOf(this.r));
        yw2 yw2Var = this.l;
        if (yw2Var != null) {
            str = yw2Var.E(false);
        }
        j(sticker, stickerPath, V, str, null, 0, m5bVar.E, m5bVar.getParentObject(), this.c0, 0);
        ww2 ww2Var = this.U;
        gl.r(ww2Var);
        gl.e3(ww2Var, 16L);
        m5bVar.setScaled(true);
        return true;
    }
}
