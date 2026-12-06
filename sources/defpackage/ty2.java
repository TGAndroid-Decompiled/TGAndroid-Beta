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
public final class ty2 {
    public static TextPaint f0;
    public static volatile ty2 g0;
    public final ImageReceiver A;
    public final ImageReceiver B;
    public d48 C;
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
    public jr8 O;
    public h31 P;
    public FrameLayout Q;
    public boolean R;
    public boolean S;
    public TLRPC.TL_messages_stickerSet T;
    public final py2 U;
    public int V;
    public TLRPC.Document W;
    public oea X;
    public String Y;
    public TLRPC.BotInlineResult Z;
    public int a;
    public TLRPC.InputStickerSet a0;
    public int b;
    public Object b0;
    public float c;
    public nvb c0;
    public float d;
    public VibrationEffect d0;
    public boolean e0;
    public float f;
    public float g;
    public View h;
    public boolean i;
    public vt6 j;
    public o8 k;
    public ry2 l;
    public boolean m;
    public boolean n;
    public ArrayList o;
    public boolean p;
    public int r;
    public final m35 s;
    public final nm0 t;
    public final ColorDrawable u;
    public Bitmap v;
    public Activity w;
    public WindowManager.LayoutParams x;
    public ld y;
    public ku z;
    public float e = 0.0f;
    public uu5 q = uu5.e;

    public ty2() {
        m35 m35Var = new m35();
        this.s = m35Var;
        this.t = new nm0(m35Var, m35Var, m35Var);
        this.u = new ColorDrawable(1895825408);
        this.A = new ImageReceiver(null);
        this.B = new ImageReceiver(null);
        this.E = false;
        this.I = ul.M(200.0f);
        this.N = new Paint(1);
        this.U = new py2(this);
    }

    public static ty2 e() {
        ty2 ty2Var;
        ty2 ty2Var2 = g0;
        if (ty2Var2 == null) {
            synchronized (PhotoViewer.class) {
                ty2Var = g0;
                if (ty2Var == null) {
                    ty2Var = new ty2();
                    g0 = ty2Var;
                }
            }
            return ty2Var;
        }
        return ty2Var2;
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
        rc9 rc9Var;
        String str2;
        rc9 rc9Var2;
        e eVar;
        ry2 ry2Var = this.l;
        if (ry2Var != null) {
            TLRPC.TL_messageMediaPoll d = ry2Var.d();
            TLRPC.PollAnswer g = this.l.g();
            if (d != null && d.poll != null && g != null) {
                TLRPC.PollAnswerVoters F1 = k97.F1(d, g.option);
                if (F1 != null && F1.voters > 0 && k97.A(d)) {
                    z = true;
                } else {
                    z = false;
                }
                if (!k97.W4(d) && !d.poll.closed && !this.l.c()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!z2 && k97.D(d)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z) {
                    rc9 rc9Var3 = new rc9(this.r, this.c0, actionBarPopupWindow$ActionBarPopupWindowLayout.getContext());
                    sy5 sy5Var = new sy5(actionBarPopupWindow$ActionBarPopupWindowLayout, this.c0);
                    View view = sy5Var.I;
                    int b = actionBarPopupWindow$ActionBarPopupWindowLayout.b(view);
                    int i3 = svb.E8;
                    sy5Var.W(svb.r1(0.06f, svb.w0(i3, this.c0)));
                    rm0 k = c2e.k(this.c0);
                    if (view != null) {
                        rc9Var = rc9Var3;
                        str2 = null;
                        lm0 c = this.t.c(view, null, true);
                        c.q(k);
                        view.setBackground(c);
                    } else {
                        rc9Var = rc9Var3;
                        str2 = null;
                    }
                    sy5Var.b(2131231246, fg6.M0(2131753741, str2), new hy2(actionBarPopupWindow$ActionBarPopupWindowLayout, (byte) 0), false);
                    sy5Var.k();
                    k97 w = this.l.w();
                    Activity activity = this.w;
                    if ((activity instanceof LaunchActivity) && w != null) {
                        LaunchActivity launchActivity = (LaunchActivity) activity;
                        if (launchActivity.N() != null && launchActivity.N().getLastFragment() != null) {
                            eVar = launchActivity.N().getLastFragment();
                        } else {
                            eVar = null;
                        }
                        if (eVar != null) {
                            mhc a = rc9Var.a(eVar, k97.B0(w.k), w.f1(), g.option, F1.voters, new yy1(this, eVar, (byte) 11));
                            rc9Var2 = rc9Var;
                            sy5Var.q(a);
                            rc9Var2.setText(fg6.G(F1.voters, "PollVotesCount", new Object[0]));
                            rc9Var2.a.d(F1.recent_voters, false);
                            rc9Var2.setLayoutParams(n0f.o(-1, 48));
                            int i4 = svb.I5;
                            kg0 Y = svb.Y(svb.w0(i4, this.c0), 12, 0);
                            mwb M = qwb.M(i4);
                            nvb nvbVar = this.c0;
                            rc9Var2.setBackground(Y);
                            qwb.j(rc9Var2, Y, null, M, nvbVar);
                            rc9Var2.setOnClickListener(new w0(actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 5));
                            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(rc9Var2);
                            View l8Var = new l8(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext(), this.c0);
                            l8Var.setTag(2131296439, 1);
                            f = 0.06f;
                            qwb.i(l8Var, qwb.K(0.06f, i3), this.c0);
                            i = -1;
                            l8Var.setLayoutParams(n0f.o(-1, 8));
                            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(l8Var);
                        }
                    }
                    rc9Var2 = rc9Var;
                    rc9Var2.setText(fg6.G(F1.voters, "PollVotesCount", new Object[0]));
                    rc9Var2.a.d(F1.recent_voters, false);
                    rc9Var2.setLayoutParams(n0f.o(-1, 48));
                    int i42 = svb.I5;
                    kg0 Y2 = svb.Y(svb.w0(i42, this.c0), 12, 0);
                    mwb M2 = qwb.M(i42);
                    nvb nvbVar2 = this.c0;
                    rc9Var2.setBackground(Y2);
                    qwb.j(rc9Var2, Y2, null, M2, nvbVar2);
                    rc9Var2.setOnClickListener(new w0(actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 5));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(rc9Var2);
                    View l8Var2 = new l8(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext(), this.c0);
                    l8Var2.setTag(2131296439, 1);
                    f = 0.06f;
                    qwb.i(l8Var2, qwb.K(0.06f, i3), this.c0);
                    i = -1;
                    l8Var2.setLayoutParams(n0f.o(-1, 8));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(l8Var2);
                } else {
                    f = 0.06f;
                    i = -1;
                }
                if (z2) {
                    i2 = i;
                    str = null;
                    f2 = f;
                    t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232365, fg6.M0(2131746831, null), false, this.c0).setOnClickListener(new gy2(this, (byte) 2));
                } else {
                    f2 = f;
                    i2 = i;
                    str = null;
                }
                if (z3) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                    t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232422, fg6.M0(2131743421, str), false, this.c0).setOnClickListener(new gy2(this, (byte) 3));
                } else {
                    actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                }
                if (!z && (z2 || z3)) {
                    View l8Var3 = new l8(actionBarPopupWindow$ActionBarPopupWindowLayout2.getContext(), this.c0);
                    l8Var3.setTag(2131296439, 1);
                    qwb.i(l8Var3, qwb.K(f2, svb.E8), this.c0);
                    l8Var3.setLayoutParams(n0f.o(i2, 8));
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
            ul.r(this.U);
            this.F = 1.0f;
            this.H = System.currentTimeMillis();
            this.z.invalidate();
            this.W = null;
            this.a0 = null;
            this.Y = null;
            this.l = null;
            this.E = false;
            ul.f3(new ey2(this, (byte) 0), 200L);
            jr8 jr8Var = this.O;
            if (jr8Var != null) {
                jr8Var.animate().alpha(0.0f).translationY(ul.M(56.0f)).setDuration(150L).setInterpolator(n63.f).start();
            }
            FrameLayout frameLayout = this.Q;
            if (frameLayout != null) {
                frameLayout.animate().alpha(0.0f).setDuration(150L).scaleX(0.6f).scaleY(0.6f).setInterpolator(n63.f).start();
            }
            yt7.e().k(yt7.m1, 8);
        }
    }

    public final void c() {
        h73 reactionsWindow;
        h31 h31Var = this.P;
        if (h31Var != null && (reactionsWindow = h31Var.getReactionsWindow()) != null && !reactionsWindow.r) {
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
            er8.t(actionBarPopupWindow$ActionBarPopupWindowLayout.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).translationY(ul.M(-12.0f)), n63.h, 320L);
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
        m35 m35Var = this.s;
        m35Var.b(bitmap2);
        yl0.d(m35Var, this.y);
        this.t.d();
        this.e0 = false;
        ku kuVar = this.z;
        if (kuVar != null) {
            kuVar.invalidate();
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
                o1a.d(new ga2(this, (byte) 11));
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
                        canvas.drawColor(svb.r1(this.M, svb.w0(svb.a7, this.c0)));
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
            uu5 uu5Var = this.q;
            int i4 = uu5Var.d;
            int i5 = uu5Var.b;
            int i6 = i4 + i5;
            if (this.V == 1) {
                i = Math.min(this.z.getWidth(), this.z.getHeight() - i6) - ul.M(40.0f);
            } else {
                boolean z3 = this.S;
                ku kuVar = this.z;
                if (z3) {
                    min = Math.min(kuVar.getWidth(), this.z.getHeight() - i6) - ul.O(40.0f);
                } else {
                    min = Math.min(kuVar.getWidth(), this.z.getHeight() - i6) / 1.8f;
                }
                i = (int) min;
            }
            int i7 = (i / 2) + i5;
            if (this.G != null) {
                i2 = ul.M(40.0f);
            } else {
                i2 = 0;
            }
            float max = Math.max(i7 + i2, ((this.z.getHeight() - i6) - this.I) / 2);
            if (this.S) {
                max += ul.M(40.0f);
            }
            canvas.translate(this.z.getWidth() / 2, this.e + max);
            int i8 = (int) (i * ((this.F * 0.8f) / 0.8f));
            if (this.V == 3) {
                canvas.translate(0.0f, ul.M(70.0f));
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
                RectF rectF = ul.P;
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
                int M = (int) (imageReceiver.Q0.top - ul.M(((this.d / ul.M(60.0f)) * 6.0f) + 17.0f));
                this.J.setAlpha((int) ((1.0f - this.g) * 255.0f));
                this.J.setBounds((-intrinsicWidth) / 2, (-intrinsicHeight) + M, intrinsicWidth / 2, M);
                this.J.draw(canvas);
            }
            if (this.G != null) {
                if (this.S) {
                    canvas.translate((-staticLayout.getWidth()) / 2.0f, ((-imageReceiver2.O0) / 2.0f) - ul.M(30.0f));
                } else {
                    canvas.translate((-staticLayout.getWidth()) / 2.0f, ((-imageReceiver.O0) / 2.0f) - ul.M(30.0f));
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
                    ul.M3(this.w);
                    ul.e3(new ey2(this, (byte) 1));
                    Bitmap bitmap = this.v;
                    if (bitmap != null) {
                        bitmap.recycle();
                        this.v = null;
                    }
                    ul.V3(this.O, false, 1.0f, true, false);
                    this.M = 0.0f;
                    try {
                        if (this.y.getParent() != null) {
                            ((WindowManager) this.w.getSystemService("window")).removeView(this.y);
                        }
                    } catch (Exception e) {
                        if4.g(e, true);
                    }
                }
            }
        }
    }

    public final boolean h(MotionEvent motionEvent, ce9 ce9Var, ry2 ry2Var, nvb nvbVar) {
        int i;
        this.l = ry2Var;
        if (ry2Var != null) {
            this.m = ry2Var.i();
            this.n = this.l.n();
        }
        ry2 ry2Var2 = this.l;
        if ((ry2Var2 == null || ry2Var2.h()) && motionEvent.getAction() == 0) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            int childCount = ce9Var.getChildCount();
            int i2 = 0;
            while (true) {
                if (i2 < childCount) {
                    View childAt = ce9Var.getChildAt(i2);
                    if (childAt == null) {
                        break;
                    }
                    int top = childAt.getTop();
                    int bottom = childAt.getBottom();
                    int left = childAt.getLeft();
                    int right = childAt.getRight();
                    if (top <= y && bottom >= y && left <= x && right >= x) {
                        boolean z = childAt instanceof nab;
                        ImageReceiver imageReceiver = this.A;
                        if (z) {
                            if (((nab) childAt).a.E()) {
                                imageReceiver.q0(0);
                                i = 0;
                            }
                            i = -1;
                        } else if (childAt instanceof kab) {
                            if (((kab) childAt).a.getImageReceiver().n() != null) {
                                imageReceiver.q0(0);
                                i = 0;
                            }
                            i = -1;
                        } else {
                            i = 2;
                            if (childAt instanceof xy2) {
                                xy2 xy2Var = (xy2) childAt;
                                if (xy2Var.a.n() != null) {
                                    byte b = xy2Var.Q;
                                    if (b == 6) {
                                        imageReceiver.q0(0);
                                        i = 0;
                                    } else if (b == 2 && xy2Var.w) {
                                        imageReceiver.q0(ul.M(6.0f));
                                        i = 1;
                                    }
                                }
                                i = -1;
                            } else if (childAt instanceof m04) {
                                imageReceiver.q0(0);
                            } else if ((childAt instanceof f44) && ((f44) childAt).getSpan() != null) {
                                imageReceiver.q0(0);
                            } else {
                                if ((childAt instanceof qmb) && (((qmb) childAt).b instanceof jm)) {
                                    imageReceiver.q0(0);
                                }
                                i = -1;
                            }
                        }
                        if (i != -1) {
                            this.a = x;
                            this.b = y;
                            this.h = childAt;
                            vt6 vt6Var = new vt6(this, ce9Var, i, nvbVar, (byte) 18);
                            this.j = vt6Var;
                            ul.f3(vt6Var, 200L);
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

    public final boolean i(android.view.MotionEvent r17, defpackage.ce9 r18, java.lang.Object r19, defpackage.ry2 r20, defpackage.nvb r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ty2.i(android.view.MotionEvent, ce9, java.lang.Object, ry2, nvb):boolean");
    }

    public final void j(org.telegram.tgnet.TLRPC.Document r38, defpackage.oea r39, java.lang.String r40, java.lang.String r41, org.telegram.tgnet.TLRPC.BotInlineResult r42, int r43, boolean r44, java.lang.Object r45, defpackage.nvb r46, int r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ty2.j(org.telegram.tgnet.TLRPC$Document, oea, java.lang.String, java.lang.String, org.telegram.tgnet.TLRPC$BotInlineResult, int, boolean, java.lang.Object, nvb, int):void");
    }

    public final void k() {
        vt6 vt6Var = this.j;
        if (vt6Var != null) {
            ul.r(vt6Var);
            this.j = null;
        }
        View view = this.h;
        if (view != null) {
            if (view instanceof nab) {
                ((nab) view).setScaled(false);
            } else if (view instanceof kab) {
                ((kab) view).setScaled(false);
            } else if (view instanceof xy2) {
                ((xy2) view).setScaled(false);
            }
            this.h = null;
        }
    }

    public final void l(ry2 ry2Var) {
        this.l = ry2Var;
        if (ry2Var != null) {
            this.m = ry2Var.i();
            this.n = this.l.n();
        }
    }

    public final void m(Activity activity) {
        int i = uic.t0;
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
        this.J = activity.getResources().getDrawable(2131232598);
        this.y = new ld((byte) 16, activity, this);
        wqc wqcVar = new wqc(this.y);
        ld ldVar = this.y;
        nm0 nm0Var = this.t;
        nm0Var.h = wqcVar;
        nm0Var.i = ldVar;
        nm0Var.g = new qf9(0, false);
        this.y.setFocusable(true);
        this.y.setFocusableInTouchMode(true);
        this.y.setSystemUiVisibility(1792);
        ld ldVar2 = this.y;
        fy2 fy2Var = new fy2(this);
        WeakHashMap weakHashMap = gpc.a;
        yoc.i(ldVar2, fy2Var);
        ku kuVar = new ku(this, activity);
        this.z = kuVar;
        kuVar.setFocusable(false);
        this.y.addView(this.z, n0f.e(-1, -1, 51));
        this.z.setOnTouchListener(new c7(this, (byte) 3));
        qh7.s1(this.r);
        this.I = qh7.d1().getInt("kbd_height", ul.M(200.0f));
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.x = layoutParams;
        layoutParams.height = -1;
        layoutParams.format = -3;
        layoutParams.width = -1;
        layoutParams.gravity = 48;
        layoutParams.type = 99;
        layoutParams.flags = -2147286784;
        ul.m(layoutParams);
        imageReceiver.S0 = true;
        imageReceiver.K0 = true;
        imageReceiver.p0(this.z);
        imageReceiver2.S0 = true;
        imageReceiver2.K0 = true;
        imageReceiver2.p0(this.z);
    }

    public final boolean n(View view) {
        if (!(view instanceof nab)) {
            return false;
        }
        Activity X = ul.X(view.getContext());
        if (X == null) {
            return true;
        }
        m(X);
        nab nabVar = (nab) view;
        View view2 = this.h;
        if (view2 instanceof nab) {
            ((nab) view2).setScaled(false);
        } else if (view2 instanceof kab) {
            ((kab) view2).setScaled(false);
        } else if (view2 instanceof xy2) {
            ((xy2) view2).setScaled(false);
        }
        this.h = nabVar;
        TLRPC.Document sticker = nabVar.getSticker();
        oea stickerPath = nabVar.getStickerPath();
        String str = null;
        String V = k97.V(nabVar.getSticker(), null, Integer.valueOf(this.r));
        ry2 ry2Var = this.l;
        if (ry2Var != null) {
            str = ry2Var.D(false);
        }
        j(sticker, stickerPath, V, str, null, 0, nabVar.E, nabVar.getParentObject(), this.c0, 0);
        py2 py2Var = this.U;
        ul.r(py2Var);
        ul.f3(py2Var, 16L);
        nabVar.setScaled(true);
        return true;
    }
}
