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
public final class iz2 {
    public static TextPaint f0;
    public static volatile iz2 g0;
    public final ImageReceiver A;
    public final ImageReceiver B;
    public e68 C;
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
    public ht8 O;
    public m31 P;
    public FrameLayout Q;
    public boolean R;
    public boolean S;
    public TLRPC.TL_messages_stickerSet T;
    public final ez2 U;
    public int V;
    public TLRPC.Document W;
    public jga X;
    public String Y;
    public TLRPC.BotInlineResult Z;
    public int a;
    public TLRPC.InputStickerSet a0;
    public int b;
    public Object b0;
    public float c;
    public yxb c0;
    public float d;
    public VibrationEffect d0;
    public boolean e0;
    public float f;
    public float g;
    public View h;
    public boolean i;
    public mv6 j;
    public o8 k;
    public gz2 l;
    public boolean m;
    public boolean n;
    public ArrayList o;
    public boolean p;
    public int r;
    public final h55 s;
    public final tm0 t;
    public final ColorDrawable u;
    public Bitmap v;
    public Activity w;
    public WindowManager.LayoutParams x;
    public kd y;
    public m7a z;
    public float e = 0.0f;
    public uw5 q = uw5.e;

    public iz2() {
        h55 h55Var = new h55();
        this.s = h55Var;
        this.t = new tm0(h55Var, h55Var, h55Var);
        this.u = new ColorDrawable(1895825408);
        this.A = new ImageReceiver(null);
        this.B = new ImageReceiver(null);
        this.E = false;
        this.I = bm.M(200.0f);
        this.N = new Paint(1);
        this.U = new ez2(this);
    }

    public static iz2 e() {
        iz2 iz2Var;
        iz2 iz2Var2 = g0;
        if (iz2Var2 == null) {
            synchronized (PhotoViewer.class) {
                iz2Var = g0;
                if (iz2Var == null) {
                    iz2Var = new iz2();
                    g0 = iz2Var;
                }
            }
            return iz2Var;
        }
        return iz2Var2;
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
        se9 se9Var;
        String str2;
        se9 se9Var2;
        e eVar;
        gz2 gz2Var = this.l;
        if (gz2Var != null) {
            TLRPC.TL_messageMediaPoll d = gz2Var.d();
            TLRPC.PollAnswer g = this.l.g();
            if (d != null && d.poll != null && g != null) {
                TLRPC.PollAnswerVoters F1 = ab7.F1(d, g.option);
                if (F1 != null && F1.voters > 0 && ab7.A(d)) {
                    z = true;
                } else {
                    z = false;
                }
                if (!ab7.Y4(d) && !d.poll.closed && !this.l.c()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!z2 && ab7.D(d)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z) {
                    se9 se9Var3 = new se9(this.r, this.c0, actionBarPopupWindow$ActionBarPopupWindowLayout.getContext());
                    s06 s06Var = new s06(actionBarPopupWindow$ActionBarPopupWindowLayout, this.c0);
                    View view = s06Var.I;
                    int b = actionBarPopupWindow$ActionBarPopupWindowLayout.b(view);
                    int i3 = cyb.y8;
                    s06Var.W(cyb.p1(0.06f, cyb.u0(i3, this.c0)));
                    xm0 k = q4e.k(this.c0);
                    if (view != null) {
                        se9Var = se9Var3;
                        str2 = null;
                        rm0 c = this.t.c(view, null, true);
                        c.q(k);
                        view.setBackground(c);
                    } else {
                        se9Var = se9Var3;
                        str2 = null;
                    }
                    s06Var.b(2131231246, hi6.M0(2131753742, str2), new wy2(actionBarPopupWindow$ActionBarPopupWindowLayout, (byte) 0), false);
                    s06Var.k();
                    ab7 x = this.l.x();
                    Activity activity = this.w;
                    if ((activity instanceof LaunchActivity) && x != null) {
                        LaunchActivity launchActivity = (LaunchActivity) activity;
                        if (launchActivity.N() != null && launchActivity.N().getLastFragment() != null) {
                            eVar = launchActivity.N().getLastFragment();
                        } else {
                            eVar = null;
                        }
                        if (eVar != null) {
                            wjc a = se9Var.a(eVar, ab7.B0(x.k), x.f1(), g.option, F1.voters, new ux1(this, eVar, (byte) 12));
                            se9Var2 = se9Var;
                            s06Var.q(a);
                            se9Var2.setText(hi6.G(F1.voters, "PollVotesCount", new Object[0]));
                            se9Var2.a.d(F1.recent_voters, false);
                            se9Var2.setLayoutParams(h3f.o(-1, 48));
                            int i4 = cyb.C5;
                            wv9 V = cyb.V(cyb.u0(i4, this.c0), 12, 0);
                            azb M = ezb.M(i4);
                            yxb yxbVar = this.c0;
                            se9Var2.setBackground(V);
                            ezb.j(se9Var2, V, null, M, yxbVar);
                            se9Var2.setOnClickListener(new w0(actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 5));
                            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(se9Var2);
                            View l8Var = new l8(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext(), this.c0);
                            l8Var.setTag(2131296439, 1);
                            f = 0.06f;
                            ezb.i(l8Var, ezb.K(0.06f, i3), this.c0);
                            i = -1;
                            l8Var.setLayoutParams(h3f.o(-1, 8));
                            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(l8Var);
                        }
                    }
                    se9Var2 = se9Var;
                    se9Var2.setText(hi6.G(F1.voters, "PollVotesCount", new Object[0]));
                    se9Var2.a.d(F1.recent_voters, false);
                    se9Var2.setLayoutParams(h3f.o(-1, 48));
                    int i42 = cyb.C5;
                    wv9 V2 = cyb.V(cyb.u0(i42, this.c0), 12, 0);
                    azb M2 = ezb.M(i42);
                    yxb yxbVar2 = this.c0;
                    se9Var2.setBackground(V2);
                    ezb.j(se9Var2, V2, null, M2, yxbVar2);
                    se9Var2.setOnClickListener(new w0(actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 5));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(se9Var2);
                    View l8Var2 = new l8(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext(), this.c0);
                    l8Var2.setTag(2131296439, 1);
                    f = 0.06f;
                    ezb.i(l8Var2, ezb.K(0.06f, i3), this.c0);
                    i = -1;
                    l8Var2.setLayoutParams(h3f.o(-1, 8));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(l8Var2);
                } else {
                    f = 0.06f;
                    i = -1;
                }
                if (z2) {
                    i2 = i;
                    str = null;
                    f2 = f;
                    t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232367, hi6.M0(2131746798, null), false, this.c0).setOnClickListener(new vy2(this, (byte) 2));
                } else {
                    f2 = f;
                    i2 = i;
                    str = null;
                }
                if (z3) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                    t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232424, hi6.M0(2131743382, str), false, this.c0).setOnClickListener(new vy2(this, (byte) 3));
                } else {
                    actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                }
                if (!z && (z2 || z3)) {
                    View l8Var3 = new l8(actionBarPopupWindow$ActionBarPopupWindowLayout2.getContext(), this.c0);
                    l8Var3.setTag(2131296439, 1);
                    ezb.i(l8Var3, ezb.K(f2, cyb.y8), this.c0);
                    l8Var3.setLayoutParams(h3f.o(i2, 8));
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
            bm.g3(new sy2(this, (byte) 0), 200L);
            ht8 ht8Var = this.O;
            if (ht8Var != null) {
                ht8Var.animate().alpha(0.0f).translationY(bm.M(56.0f)).setDuration(150L).setInterpolator(f73.f).start();
            }
            FrameLayout frameLayout = this.Q;
            if (frameLayout != null) {
                frameLayout.animate().alpha(0.0f).setDuration(150L).scaleX(0.6f).scaleY(0.6f).setInterpolator(f73.f).start();
            }
            rv7.e().k(rv7.m1, 8);
        }
    }

    public final void c() {
        z73 reactionsWindow;
        m31 m31Var = this.P;
        if (m31Var != null && (reactionsWindow = m31Var.getReactionsWindow()) != null && !reactionsWindow.r) {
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
            ct8.u(actionBarPopupWindow$ActionBarPopupWindowLayout.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).translationY(bm.M(-12.0f)), f73.h, 320L);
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
        h55 h55Var = this.s;
        h55Var.c(bitmap2);
        em0.d(h55Var, this.y);
        this.t.d();
        this.e0 = false;
        m7a m7aVar = this.z;
        if (m7aVar != null) {
            m7aVar.invalidate();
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
                j3a.d(new la2(this, (byte) 11));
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
                        canvas.drawColor(cyb.p1(this.M, cyb.u0(cyb.U6, this.c0)));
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
            uw5 uw5Var = this.q;
            int i4 = uw5Var.d;
            int i5 = uw5Var.b;
            int i6 = i4 + i5;
            if (this.V == 1) {
                i = Math.min(this.z.getWidth(), this.z.getHeight() - i6) - bm.M(40.0f);
            } else {
                boolean z3 = this.S;
                m7a m7aVar = this.z;
                if (z3) {
                    min = Math.min(m7aVar.getWidth(), this.z.getHeight() - i6) - bm.O(40.0f);
                } else {
                    min = Math.min(m7aVar.getWidth(), this.z.getHeight() - i6) / 1.8f;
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
                    imageReceiver.g0(null);
                    bm.N3(this.w);
                    bm.f3(new sy2(this, (byte) 1));
                    Bitmap bitmap = this.v;
                    if (bitmap != null) {
                        bitmap.recycle();
                        this.v = null;
                    }
                    bm.W3(this.O, false, 1.0f, true, false);
                    this.M = 0.0f;
                    try {
                        if (this.y.getParent() != null) {
                            ((WindowManager) this.w.getSystemService("window")).removeView(this.y);
                        }
                    } catch (Exception e) {
                        bg4.g(e, true);
                    }
                }
            }
        }
    }

    public final boolean h(MotionEvent motionEvent, dg9 dg9Var, gz2 gz2Var, yxb yxbVar) {
        int i;
        this.l = gz2Var;
        if (gz2Var != null) {
            this.m = gz2Var.j();
            this.n = this.l.o();
        }
        gz2 gz2Var2 = this.l;
        if ((gz2Var2 == null || gz2Var2.h()) && motionEvent.getAction() == 0) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            int childCount = dg9Var.getChildCount();
            int i2 = 0;
            while (true) {
                if (i2 < childCount) {
                    View childAt = dg9Var.getChildAt(i2);
                    if (childAt == null) {
                        break;
                    }
                    int top = childAt.getTop();
                    int bottom = childAt.getBottom();
                    int left = childAt.getLeft();
                    int right = childAt.getRight();
                    if (top <= y && bottom >= y && left <= x && right >= x) {
                        boolean z = childAt instanceof ucb;
                        ImageReceiver imageReceiver = this.A;
                        if (z) {
                            if (((ucb) childAt).a.E()) {
                                imageReceiver.q0(0);
                                i = 0;
                            }
                            i = -1;
                        } else if (childAt instanceof rcb) {
                            if (((rcb) childAt).a.getImageReceiver().n() != null) {
                                imageReceiver.q0(0);
                                i = 0;
                            }
                            i = -1;
                        } else {
                            i = 2;
                            if (childAt instanceof mz2) {
                                mz2 mz2Var = (mz2) childAt;
                                if (mz2Var.a.n() != null) {
                                    byte b = mz2Var.Q;
                                    if (b == 6) {
                                        imageReceiver.q0(0);
                                        i = 0;
                                    } else if (b == 2 && mz2Var.w) {
                                        imageReceiver.q0(bm.M(6.0f));
                                        i = 1;
                                    }
                                }
                                i = -1;
                            } else if (childAt instanceof e14) {
                                imageReceiver.q0(0);
                            } else if ((childAt instanceof x44) && ((x44) childAt).getSpan() != null) {
                                imageReceiver.q0(0);
                            } else {
                                if ((childAt instanceof apb) && (((apb) childAt).b instanceof qm)) {
                                    imageReceiver.q0(0);
                                }
                                i = -1;
                            }
                        }
                        if (i != -1) {
                            this.a = x;
                            this.b = y;
                            this.h = childAt;
                            mv6 mv6Var = new mv6(this, dg9Var, i, yxbVar, (byte) 18);
                            this.j = mv6Var;
                            bm.g3(mv6Var, 200L);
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

    public final boolean i(android.view.MotionEvent r17, defpackage.dg9 r18, java.lang.Object r19, defpackage.gz2 r20, defpackage.yxb r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iz2.i(android.view.MotionEvent, dg9, java.lang.Object, gz2, yxb):boolean");
    }

    public final void j(org.telegram.tgnet.TLRPC.Document r38, defpackage.jga r39, java.lang.String r40, java.lang.String r41, org.telegram.tgnet.TLRPC.BotInlineResult r42, int r43, boolean r44, java.lang.Object r45, defpackage.yxb r46, int r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iz2.j(org.telegram.tgnet.TLRPC$Document, jga, java.lang.String, java.lang.String, org.telegram.tgnet.TLRPC$BotInlineResult, int, boolean, java.lang.Object, yxb, int):void");
    }

    public final void k() {
        mv6 mv6Var = this.j;
        if (mv6Var != null) {
            bm.r(mv6Var);
            this.j = null;
        }
        View view = this.h;
        if (view != null) {
            if (view instanceof ucb) {
                ((ucb) view).setScaled(false);
            } else if (view instanceof rcb) {
                ((rcb) view).setScaled(false);
            } else if (view instanceof mz2) {
                ((mz2) view).setScaled(false);
            }
            this.h = null;
        }
    }

    public final void l(gz2 gz2Var) {
        this.l = gz2Var;
        if (gz2Var != null) {
            this.m = gz2Var.j();
            this.n = this.l.o();
        }
    }

    public final void m(Activity activity) {
        int i = dlc.t0;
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
        this.J = activity.getResources().getDrawable(2131232600);
        this.y = new kd((byte) 16, activity, this);
        gtc gtcVar = new gtc(this.y);
        kd kdVar = this.y;
        tm0 tm0Var = this.t;
        tm0Var.h = gtcVar;
        tm0Var.i = kdVar;
        tm0Var.g = new qh9(0, false);
        this.y.setFocusable(true);
        this.y.setFocusableInTouchMode(true);
        this.y.setSystemUiVisibility(1792);
        kd kdVar2 = this.y;
        uy2 uy2Var = new uy2(this);
        WeakHashMap weakHashMap = rrc.a;
        jrc.i(kdVar2, uy2Var);
        m7a m7aVar = new m7a(this, activity);
        this.z = m7aVar;
        m7aVar.setFocusable(false);
        this.y.addView(this.z, h3f.e(-1, -1, 51));
        this.z.setOnTouchListener(new c7(this, (byte) 3));
        lj7.s1(this.r);
        this.I = lj7.d1().getInt("kbd_height", bm.M(200.0f));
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
        imageReceiver.p0(this.z);
        imageReceiver2.S0 = true;
        imageReceiver2.K0 = true;
        imageReceiver2.p0(this.z);
    }

    public final boolean n(View view) {
        if (!(view instanceof ucb)) {
            return false;
        }
        Activity X = bm.X(view.getContext());
        if (X == null) {
            return true;
        }
        m(X);
        ucb ucbVar = (ucb) view;
        View view2 = this.h;
        if (view2 instanceof ucb) {
            ((ucb) view2).setScaled(false);
        } else if (view2 instanceof rcb) {
            ((rcb) view2).setScaled(false);
        } else if (view2 instanceof mz2) {
            ((mz2) view2).setScaled(false);
        }
        this.h = ucbVar;
        TLRPC.Document sticker = ucbVar.getSticker();
        jga stickerPath = ucbVar.getStickerPath();
        String str = null;
        String V = ab7.V(ucbVar.getSticker(), null, Integer.valueOf(this.r));
        gz2 gz2Var = this.l;
        if (gz2Var != null) {
            str = gz2Var.D(false);
        }
        j(sticker, stickerPath, V, str, null, 0, ucbVar.E, ucbVar.getParentObject(), this.c0, 0);
        ez2 ez2Var = this.U;
        bm.r(ez2Var);
        bm.g3(ez2Var, 16L);
        ucbVar.setScaled(true);
        return true;
    }
}
