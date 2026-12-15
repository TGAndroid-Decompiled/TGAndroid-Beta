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
    public f68 C;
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
    public it8 O;
    public m31 P;
    public FrameLayout Q;
    public boolean R;
    public boolean S;
    public TLRPC.TL_messages_stickerSet T;
    public final ez2 U;
    public int V;
    public TLRPC.Document W;
    public kga X;
    public String Y;
    public TLRPC.BotInlineResult Z;
    public int a;
    public TLRPC.InputStickerSet a0;
    public int b;
    public Object b0;
    public float c;
    public ayb c0;
    public float d;
    public VibrationEffect d0;
    public boolean e0;
    public float f;
    public float g;
    public View h;
    public boolean i;
    public nv6 j;
    public o8 k;
    public gz2 l;
    public boolean m;
    public boolean n;
    public ArrayList o;
    public boolean p;
    public int r;
    public final i55 s;
    public final tm0 t;
    public final ColorDrawable u;
    public Bitmap v;
    public Activity w;
    public WindowManager.LayoutParams x;
    public kd y;
    public n7a z;
    public float e = 0.0f;
    public vw5 q = vw5.e;

    public iz2() {
        i55 i55Var = new i55();
        this.s = i55Var;
        this.t = new tm0(i55Var, i55Var, i55Var);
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
        te9 te9Var;
        String str2;
        te9 te9Var2;
        e eVar;
        gz2 gz2Var = this.l;
        if (gz2Var != null) {
            TLRPC.TL_messageMediaPoll d = gz2Var.d();
            TLRPC.PollAnswer g = this.l.g();
            if (d != null && d.poll != null && g != null) {
                TLRPC.PollAnswerVoters F1 = bb7.F1(d, g.option);
                if (F1 != null && F1.voters > 0 && bb7.A(d)) {
                    z = true;
                } else {
                    z = false;
                }
                if (!bb7.Y4(d) && !d.poll.closed && !this.l.c()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!z2 && bb7.D(d)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z) {
                    te9 te9Var3 = new te9(this.r, this.c0, actionBarPopupWindow$ActionBarPopupWindowLayout.getContext());
                    t06 t06Var = new t06(actionBarPopupWindow$ActionBarPopupWindowLayout, this.c0);
                    View view = t06Var.I;
                    int b = actionBarPopupWindow$ActionBarPopupWindowLayout.b(view);
                    int i3 = eyb.y8;
                    t06Var.W(eyb.p1(0.06f, eyb.u0(i3, this.c0)));
                    xm0 k = s4e.k(this.c0);
                    if (view != null) {
                        te9Var = te9Var3;
                        str2 = null;
                        rm0 c = this.t.c(view, null, true);
                        c.q(k);
                        view.setBackground(c);
                    } else {
                        te9Var = te9Var3;
                        str2 = null;
                    }
                    t06Var.b(2131231246, ii6.M0(2131753742, str2), new wy2(actionBarPopupWindow$ActionBarPopupWindowLayout, (byte) 0), false);
                    t06Var.k();
                    bb7 x = this.l.x();
                    Activity activity = this.w;
                    if ((activity instanceof LaunchActivity) && x != null) {
                        LaunchActivity launchActivity = (LaunchActivity) activity;
                        if (launchActivity.N() != null && launchActivity.N().getLastFragment() != null) {
                            eVar = launchActivity.N().getLastFragment();
                        } else {
                            eVar = null;
                        }
                        if (eVar != null) {
                            yjc a = te9Var.a(eVar, bb7.B0(x.k), x.f1(), g.option, F1.voters, new ux1(this, eVar, (byte) 12));
                            te9Var2 = te9Var;
                            t06Var.q(a);
                            te9Var2.setText(ii6.G(F1.voters, "PollVotesCount", new Object[0]));
                            te9Var2.a.d(F1.recent_voters, false);
                            te9Var2.setLayoutParams(j3f.o(-1, 48));
                            int i4 = eyb.C5;
                            xv9 V = eyb.V(eyb.u0(i4, this.c0), 12, 0);
                            czb M = gzb.M(i4);
                            ayb aybVar = this.c0;
                            te9Var2.setBackground(V);
                            gzb.j(te9Var2, V, null, M, aybVar);
                            te9Var2.setOnClickListener(new w0(actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 5));
                            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(te9Var2);
                            View l8Var = new l8(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext(), this.c0);
                            l8Var.setTag(2131296439, 1);
                            f = 0.06f;
                            gzb.i(l8Var, gzb.K(0.06f, i3), this.c0);
                            i = -1;
                            l8Var.setLayoutParams(j3f.o(-1, 8));
                            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(l8Var);
                        }
                    }
                    te9Var2 = te9Var;
                    te9Var2.setText(ii6.G(F1.voters, "PollVotesCount", new Object[0]));
                    te9Var2.a.d(F1.recent_voters, false);
                    te9Var2.setLayoutParams(j3f.o(-1, 48));
                    int i42 = eyb.C5;
                    xv9 V2 = eyb.V(eyb.u0(i42, this.c0), 12, 0);
                    czb M2 = gzb.M(i42);
                    ayb aybVar2 = this.c0;
                    te9Var2.setBackground(V2);
                    gzb.j(te9Var2, V2, null, M2, aybVar2);
                    te9Var2.setOnClickListener(new w0(actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 5));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(te9Var2);
                    View l8Var2 = new l8(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext(), this.c0);
                    l8Var2.setTag(2131296439, 1);
                    f = 0.06f;
                    gzb.i(l8Var2, gzb.K(0.06f, i3), this.c0);
                    i = -1;
                    l8Var2.setLayoutParams(j3f.o(-1, 8));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(l8Var2);
                } else {
                    f = 0.06f;
                    i = -1;
                }
                if (z2) {
                    i2 = i;
                    str = null;
                    f2 = f;
                    t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232367, ii6.M0(2131746798, null), false, this.c0).setOnClickListener(new vy2(this, (byte) 2));
                } else {
                    f2 = f;
                    i2 = i;
                    str = null;
                }
                if (z3) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                    t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232424, ii6.M0(2131743382, str), false, this.c0).setOnClickListener(new vy2(this, (byte) 3));
                } else {
                    actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                }
                if (!z && (z2 || z3)) {
                    View l8Var3 = new l8(actionBarPopupWindow$ActionBarPopupWindowLayout2.getContext(), this.c0);
                    l8Var3.setTag(2131296439, 1);
                    gzb.i(l8Var3, gzb.K(f2, eyb.y8), this.c0);
                    l8Var3.setLayoutParams(j3f.o(i2, 8));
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
            it8 it8Var = this.O;
            if (it8Var != null) {
                it8Var.animate().alpha(0.0f).translationY(bm.M(56.0f)).setDuration(150L).setInterpolator(f73.f).start();
            }
            FrameLayout frameLayout = this.Q;
            if (frameLayout != null) {
                frameLayout.animate().alpha(0.0f).setDuration(150L).scaleX(0.6f).scaleY(0.6f).setInterpolator(f73.f).start();
            }
            sv7.e().k(sv7.m1, 8);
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
            dt8.u(actionBarPopupWindow$ActionBarPopupWindowLayout.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).translationY(bm.M(-12.0f)), f73.h, 320L);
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
        i55 i55Var = this.s;
        i55Var.c(bitmap2);
        em0.d(i55Var, this.y);
        this.t.d();
        this.e0 = false;
        n7a n7aVar = this.z;
        if (n7aVar != null) {
            n7aVar.invalidate();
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
                k3a.d(new la2(this, (byte) 11));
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
                        canvas.drawColor(eyb.p1(this.M, eyb.u0(eyb.U6, this.c0)));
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
            vw5 vw5Var = this.q;
            int i4 = vw5Var.d;
            int i5 = vw5Var.b;
            int i6 = i4 + i5;
            if (this.V == 1) {
                i = Math.min(this.z.getWidth(), this.z.getHeight() - i6) - bm.M(40.0f);
            } else {
                boolean z3 = this.S;
                n7a n7aVar = this.z;
                if (z3) {
                    min = Math.min(n7aVar.getWidth(), this.z.getHeight() - i6) - bm.O(40.0f);
                } else {
                    min = Math.min(n7aVar.getWidth(), this.z.getHeight() - i6) / 1.8f;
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
                        cg4.g(e, true);
                    }
                }
            }
        }
    }

    public final boolean h(MotionEvent motionEvent, eg9 eg9Var, gz2 gz2Var, ayb aybVar) {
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
            int childCount = eg9Var.getChildCount();
            int i2 = 0;
            while (true) {
                if (i2 < childCount) {
                    View childAt = eg9Var.getChildAt(i2);
                    if (childAt == null) {
                        break;
                    }
                    int top = childAt.getTop();
                    int bottom = childAt.getBottom();
                    int left = childAt.getLeft();
                    int right = childAt.getRight();
                    if (top <= y && bottom >= y && left <= x && right >= x) {
                        boolean z = childAt instanceof vcb;
                        ImageReceiver imageReceiver = this.A;
                        if (z) {
                            if (((vcb) childAt).a.E()) {
                                imageReceiver.q0(0);
                                i = 0;
                            }
                            i = -1;
                        } else if (childAt instanceof scb) {
                            if (((scb) childAt).a.getImageReceiver().n() != null) {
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
                            } else if (childAt instanceof f14) {
                                imageReceiver.q0(0);
                            } else if ((childAt instanceof y44) && ((y44) childAt).getSpan() != null) {
                                imageReceiver.q0(0);
                            } else {
                                if ((childAt instanceof epb) && (((epb) childAt).b instanceof qm)) {
                                    imageReceiver.q0(0);
                                }
                                i = -1;
                            }
                        }
                        if (i != -1) {
                            this.a = x;
                            this.b = y;
                            this.h = childAt;
                            nv6 nv6Var = new nv6(this, eg9Var, i, aybVar, (byte) 18);
                            this.j = nv6Var;
                            bm.g3(nv6Var, 200L);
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

    public final boolean i(android.view.MotionEvent r17, defpackage.eg9 r18, java.lang.Object r19, defpackage.gz2 r20, defpackage.ayb r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iz2.i(android.view.MotionEvent, eg9, java.lang.Object, gz2, ayb):boolean");
    }

    public final void j(org.telegram.tgnet.TLRPC.Document r38, defpackage.kga r39, java.lang.String r40, java.lang.String r41, org.telegram.tgnet.TLRPC.BotInlineResult r42, int r43, boolean r44, java.lang.Object r45, defpackage.ayb r46, int r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iz2.j(org.telegram.tgnet.TLRPC$Document, kga, java.lang.String, java.lang.String, org.telegram.tgnet.TLRPC$BotInlineResult, int, boolean, java.lang.Object, ayb, int):void");
    }

    public final void k() {
        nv6 nv6Var = this.j;
        if (nv6Var != null) {
            bm.r(nv6Var);
            this.j = null;
        }
        View view = this.h;
        if (view != null) {
            if (view instanceof vcb) {
                ((vcb) view).setScaled(false);
            } else if (view instanceof scb) {
                ((scb) view).setScaled(false);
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
        int i = glc.t0;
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
        itc itcVar = new itc(this.y);
        kd kdVar = this.y;
        tm0 tm0Var = this.t;
        tm0Var.h = itcVar;
        tm0Var.i = kdVar;
        tm0Var.g = new rh9(0, false);
        this.y.setFocusable(true);
        this.y.setFocusableInTouchMode(true);
        this.y.setSystemUiVisibility(1792);
        kd kdVar2 = this.y;
        uy2 uy2Var = new uy2(this);
        WeakHashMap weakHashMap = trc.a;
        lrc.i(kdVar2, uy2Var);
        n7a n7aVar = new n7a(this, activity);
        this.z = n7aVar;
        n7aVar.setFocusable(false);
        this.y.addView(this.z, j3f.e(-1, -1, 51));
        this.z.setOnTouchListener(new c7(this, (byte) 3));
        mj7.s1(this.r);
        this.I = mj7.d1().getInt("kbd_height", bm.M(200.0f));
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
        if (!(view instanceof vcb)) {
            return false;
        }
        Activity X = bm.X(view.getContext());
        if (X == null) {
            return true;
        }
        m(X);
        vcb vcbVar = (vcb) view;
        View view2 = this.h;
        if (view2 instanceof vcb) {
            ((vcb) view2).setScaled(false);
        } else if (view2 instanceof scb) {
            ((scb) view2).setScaled(false);
        } else if (view2 instanceof mz2) {
            ((mz2) view2).setScaled(false);
        }
        this.h = vcbVar;
        TLRPC.Document sticker = vcbVar.getSticker();
        kga stickerPath = vcbVar.getStickerPath();
        String str = null;
        String V = bb7.V(vcbVar.getSticker(), null, Integer.valueOf(this.r));
        gz2 gz2Var = this.l;
        if (gz2Var != null) {
            str = gz2Var.D(false);
        }
        j(sticker, stickerPath, V, str, null, 0, vcbVar.E, vcbVar.getParentObject(), this.c0, 0);
        ez2 ez2Var = this.U;
        bm.r(ez2Var);
        bm.g3(ez2Var, 16L);
        vcbVar.setScaled(true);
        return true;
    }
}
