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
public final class h13 {
    public static TextPaint f0;
    public static volatile h13 g0;
    public final ImageReceiver A;
    public final ImageReceiver B;
    public fe8 C;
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
    public m19 O;
    public y41 P;
    public FrameLayout Q;
    public boolean R;
    public boolean S;
    public TLRPC.TL_messages_stickerSet T;
    public final d13 U;
    public int V;
    public TLRPC.Document W;
    public ppa X;
    public String Y;
    public TLRPC.BotInlineResult Z;
    public int a;
    public TLRPC.InputStickerSet a0;
    public int b;
    public Object b0;
    public float c;
    public krd c0;
    public float d;
    public VibrationEffect d0;
    public boolean e0;
    public float f;
    public float g;
    public View h;
    public boolean i;
    public n27 j;
    public o8 k;
    public f13 l;
    public boolean m;
    public boolean n;
    public ArrayList o;
    public boolean p;
    public int r;
    public final ab5 s;
    public final go0 t;
    public final ColorDrawable u;
    public Bitmap v;
    public Activity w;
    public WindowManager.LayoutParams x;
    public me y;
    public pga z;
    public float e = 0.0f;
    public t26 q = t26.e;

    public h13() {
        ab5 ab5Var = new ab5();
        this.s = ab5Var;
        this.t = new go0(ab5Var, ab5Var, ab5Var);
        this.u = new ColorDrawable(1895825408);
        this.A = new ImageReceiver(null);
        this.B = new ImageReceiver(null);
        this.E = false;
        this.I = an.M(200.0f);
        this.N = new Paint(1);
        this.U = new d13(this);
    }

    public static h13 e() {
        h13 h13Var;
        h13 h13Var2 = g0;
        if (h13Var2 == null) {
            synchronized (PhotoViewer.class) {
                h13Var = g0;
                if (h13Var == null) {
                    h13Var = new h13();
                    g0 = h13Var;
                }
            }
            return h13Var;
        }
        return h13Var2;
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
        en9 en9Var;
        String str2;
        en9 en9Var2;
        e eVar;
        f13 f13Var = this.l;
        if (f13Var != null) {
            TLRPC.TL_messageMediaPoll e = f13Var.e();
            TLRPC.PollAnswer h = this.l.h();
            if (e != null && e.poll != null && h != null) {
                TLRPC.PollAnswerVoters I1 = vh7.I1(e, h.option);
                if (I1 != null && I1.voters > 0 && vh7.A(e)) {
                    z = true;
                } else {
                    z = false;
                }
                if (!vh7.i5(e) && !e.poll.closed && !this.l.d()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!z2 && vh7.E(e)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z) {
                    en9 en9Var3 = new en9(this.r, this.c0, actionBarPopupWindow$ActionBarPopupWindowLayout.getContext());
                    y66 y66Var = new y66(actionBarPopupWindow$ActionBarPopupWindowLayout, this.c0);
                    View view = y66Var.I;
                    int b = actionBarPopupWindow$ActionBarPopupWindowLayout.b(view);
                    int i3 = ord.y8;
                    y66Var.W(ord.q1(0.06f, ord.u0(i3, this.c0)));
                    jo0 k = r1g.k(this.c0);
                    if (view != null) {
                        en9Var = en9Var3;
                        str2 = null;
                        eo0 c = this.t.c(view, null, true);
                        c.q(k);
                        view.setBackground(c);
                    } else {
                        en9Var = en9Var3;
                        str2 = null;
                    }
                    y66Var.b(2131231249, qo6.M0(2131753710, str2), new v03(actionBarPopupWindow$ActionBarPopupWindowLayout, (byte) 0), false);
                    y66Var.k();
                    vh7 D = this.l.D();
                    Activity activity = this.w;
                    if ((activity instanceof LaunchActivity) && D != null) {
                        LaunchActivity launchActivity = (LaunchActivity) activity;
                        if (launchActivity.O() != null && launchActivity.O().getLastFragment() != null) {
                            eVar = launchActivity.O().getLastFragment();
                        } else {
                            eVar = null;
                        }
                        if (eVar != null) {
                            cee a = en9Var.a(eVar, vh7.E0(D.k), D.i1(), h.option, I1.voters, new pw1(this, eVar, (byte) 13));
                            en9Var2 = en9Var;
                            y66Var.q(a);
                            en9Var2.setText(qo6.G(I1.voters, "PollVotesCount", new Object[0]));
                            en9Var2.a.d(I1.recent_voters, false);
                            en9Var2.setLayoutParams(tzg.o(-1, 48));
                            int i4 = ord.C5;
                            e4a W = ord.W(ord.u0(i4, this.c0), 12, 0);
                            msd M = qsd.M(i4);
                            krd krdVar = this.c0;
                            en9Var2.setBackground(W);
                            qsd.j(en9Var2, W, null, M, krdVar);
                            en9Var2.setOnClickListener(new v0(actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 5));
                            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(en9Var2);
                            View l8Var = new l8(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext(), this.c0);
                            l8Var.setTag(2131296439, 1);
                            f = 0.06f;
                            qsd.i(l8Var, qsd.K(0.06f, i3), this.c0);
                            i = -1;
                            l8Var.setLayoutParams(tzg.o(-1, 8));
                            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(l8Var);
                        }
                    }
                    en9Var2 = en9Var;
                    en9Var2.setText(qo6.G(I1.voters, "PollVotesCount", new Object[0]));
                    en9Var2.a.d(I1.recent_voters, false);
                    en9Var2.setLayoutParams(tzg.o(-1, 48));
                    int i42 = ord.C5;
                    e4a W2 = ord.W(ord.u0(i42, this.c0), 12, 0);
                    msd M2 = qsd.M(i42);
                    krd krdVar2 = this.c0;
                    en9Var2.setBackground(W2);
                    qsd.j(en9Var2, W2, null, M2, krdVar2);
                    en9Var2.setOnClickListener(new v0(actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 5));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(en9Var2);
                    View l8Var2 = new l8(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext(), this.c0);
                    l8Var2.setTag(2131296439, 1);
                    f = 0.06f;
                    qsd.i(l8Var2, qsd.K(0.06f, i3), this.c0);
                    i = -1;
                    l8Var2.setLayoutParams(tzg.o(-1, 8));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(l8Var2);
                } else {
                    f = 0.06f;
                    i = -1;
                }
                if (z2) {
                    i2 = i;
                    str = null;
                    f2 = f;
                    t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232372, qo6.M0(2131746720, null), false, this.c0).setOnClickListener(new u03(this, (byte) 2));
                } else {
                    f2 = f;
                    i2 = i;
                    str = null;
                }
                if (z3) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                    t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232429, qo6.M0(2131743273, str), false, this.c0).setOnClickListener(new u03(this, (byte) 3));
                } else {
                    actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                }
                if (!z && (z2 || z3)) {
                    View l8Var3 = new l8(actionBarPopupWindow$ActionBarPopupWindowLayout2.getContext(), this.c0);
                    l8Var3.setTag(2131296439, 1);
                    qsd.i(l8Var3, qsd.K(f2, ord.y8), this.c0);
                    l8Var3.setLayoutParams(tzg.o(i2, 8));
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
            an.r(this.U);
            this.F = 1.0f;
            this.H = System.currentTimeMillis();
            this.z.invalidate();
            this.W = null;
            this.a0 = null;
            this.Y = null;
            this.l = null;
            this.E = false;
            an.i3(new s03(this, (byte) 0), 200L);
            m19 m19Var = this.O;
            if (m19Var != null) {
                m19Var.animate().alpha(0.0f).translationY(an.M(56.0f)).setDuration(150L).setInterpolator(d93.f).start();
            }
            FrameLayout frameLayout = this.Q;
            if (frameLayout != null) {
                frameLayout.animate().alpha(0.0f).setDuration(150L).scaleX(0.6f).scaleY(0.6f).setInterpolator(d93.f).start();
            }
            e38.e().k(e38.m1, 8);
        }
    }

    public final void c() {
        x93 reactionsWindow;
        y41 y41Var = this.P;
        if (y41Var != null && (reactionsWindow = y41Var.getReactionsWindow()) != null && !reactionsWindow.r) {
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
            g19.u(actionBarPopupWindow$ActionBarPopupWindowLayout.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).translationY(an.M(-12.0f)), d93.h, 320L);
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
        ab5 ab5Var = this.s;
        ab5Var.b(bitmap2);
        rn0.d(ab5Var, this.y);
        this.t.d();
        this.e0 = false;
        pga pgaVar = this.z;
        if (pgaVar != null) {
            pgaVar.invalidate();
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
                ica.d(new hc2(this, (byte) 11));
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
                        canvas.drawColor(ord.q1(this.M, ord.u0(ord.U6, this.c0)));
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
            t26 t26Var = this.q;
            int i4 = t26Var.d;
            int i5 = t26Var.b;
            int i6 = i4 + i5;
            if (this.V == 1) {
                i = Math.min(this.z.getWidth(), this.z.getHeight() - i6) - an.M(40.0f);
            } else {
                boolean z3 = this.S;
                pga pgaVar = this.z;
                if (z3) {
                    min = Math.min(pgaVar.getWidth(), this.z.getHeight() - i6) - an.O(40.0f);
                } else {
                    min = Math.min(pgaVar.getWidth(), this.z.getHeight() - i6) / 1.8f;
                }
                i = (int) min;
            }
            int i7 = (i / 2) + i5;
            if (this.G != null) {
                i2 = an.M(40.0f);
            } else {
                i2 = 0;
            }
            float max = Math.max(i7 + i2, ((this.z.getHeight() - i6) - this.I) / 2);
            if (this.S) {
                max += an.M(40.0f);
            }
            canvas.translate(this.z.getWidth() / 2, this.e + max);
            int i8 = (int) (i * ((this.F * 0.8f) / 0.8f));
            if (this.V == 3) {
                canvas.translate(0.0f, an.M(70.0f));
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
                RectF rectF = an.P;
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
                int M = (int) (imageReceiver.T0.top - an.M(((this.d / an.M(60.0f)) * 6.0f) + 17.0f));
                this.J.setAlpha((int) ((1.0f - this.g) * 255.0f));
                this.J.setBounds((-intrinsicWidth) / 2, (-intrinsicHeight) + M, intrinsicWidth / 2, M);
                this.J.draw(canvas);
            }
            if (this.G != null) {
                if (this.S) {
                    canvas.translate((-staticLayout.getWidth()) / 2.0f, ((-imageReceiver2.R0) / 2.0f) - an.M(30.0f));
                } else {
                    canvas.translate((-staticLayout.getWidth()) / 2.0f, ((-imageReceiver.R0) / 2.0f) - an.M(30.0f));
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
                    an.P3(this.w);
                    an.h3(new s03(this, (byte) 1));
                    Bitmap bitmap = this.v;
                    if (bitmap != null) {
                        bitmap.recycle();
                        this.v = null;
                    }
                    an.Y3(this.O, false, 1.0f, true, false);
                    this.M = 0.0f;
                    try {
                        if (this.y.getParent() != null) {
                            ((WindowManager) this.w.getSystemService("window")).removeView(this.y);
                        }
                    } catch (Exception e) {
                        mk4.g(e, true);
                    }
                }
            }
        }
    }

    public final boolean h(MotionEvent motionEvent, oo9 oo9Var, f13 f13Var, krd krdVar) {
        int i;
        this.l = f13Var;
        if (f13Var != null) {
            this.m = f13Var.m();
            this.n = this.l.s();
        }
        f13 f13Var2 = this.l;
        if ((f13Var2 == null || f13Var2.k()) && motionEvent.getAction() == 0) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            int childCount = oo9Var.getChildCount();
            int i2 = 0;
            while (true) {
                if (i2 < childCount) {
                    View childAt = oo9Var.getChildAt(i2);
                    if (childAt == null) {
                        break;
                    }
                    int top = childAt.getTop();
                    int bottom = childAt.getBottom();
                    int left = childAt.getLeft();
                    int right = childAt.getRight();
                    if (top <= y && bottom >= y && left <= x && right >= x) {
                        boolean z = childAt instanceof fmb;
                        ImageReceiver imageReceiver = this.A;
                        if (z) {
                            if (((fmb) childAt).a.D()) {
                                imageReceiver.p0(0);
                                i = 0;
                            }
                            i = -1;
                        } else if (childAt instanceof cmb) {
                            if (((cmb) childAt).a.getImageReceiver().m() != null) {
                                imageReceiver.p0(0);
                                i = 0;
                            }
                            i = -1;
                        } else {
                            i = 2;
                            if (childAt instanceof l13) {
                                l13 l13Var = (l13) childAt;
                                if (l13Var.a.m() != null) {
                                    byte b = l13Var.T;
                                    if (b == 6) {
                                        imageReceiver.p0(0);
                                        i = 0;
                                    } else if (b == 2 && l13Var.w) {
                                        imageReceiver.p0(an.M(6.0f));
                                        i = 1;
                                    }
                                }
                                i = -1;
                            } else if (childAt instanceof b54) {
                                imageReceiver.p0(0);
                            } else if ((childAt instanceof s84) && ((s84) childAt).getSpan() != null) {
                                imageReceiver.p0(0);
                            } else {
                                if ((childAt instanceof bzb) && (((bzb) childAt).b instanceof pn)) {
                                    imageReceiver.p0(0);
                                }
                                i = -1;
                            }
                        }
                        if (i != -1) {
                            this.a = x;
                            this.b = y;
                            this.h = childAt;
                            n27 n27Var = new n27(this, oo9Var, i, krdVar, (byte) 18);
                            this.j = n27Var;
                            an.i3(n27Var, 200L);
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

    public final boolean i(android.view.MotionEvent r17, defpackage.oo9 r18, java.lang.Object r19, defpackage.f13 r20, defpackage.krd r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h13.i(android.view.MotionEvent, oo9, java.lang.Object, f13, krd):boolean");
    }

    public final void j(org.telegram.tgnet.TLRPC.Document r38, defpackage.ppa r39, java.lang.String r40, java.lang.String r41, org.telegram.tgnet.TLRPC.BotInlineResult r42, int r43, boolean r44, java.lang.Object r45, defpackage.krd r46, int r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h13.j(org.telegram.tgnet.TLRPC$Document, ppa, java.lang.String, java.lang.String, org.telegram.tgnet.TLRPC$BotInlineResult, int, boolean, java.lang.Object, krd, int):void");
    }

    public final void k() {
        n27 n27Var = this.j;
        if (n27Var != null) {
            an.r(n27Var);
            this.j = null;
        }
        View view = this.h;
        if (view != null) {
            if (view instanceof fmb) {
                ((fmb) view).setScaled(false);
            } else if (view instanceof cmb) {
                ((cmb) view).setScaled(false);
            } else if (view instanceof l13) {
                ((l13) view).setScaled(false);
            }
            this.h = null;
        }
    }

    public final void l(f13 f13Var) {
        this.l = f13Var;
        if (f13Var != null) {
            this.m = f13Var.m();
            this.n = this.l.s();
        }
    }

    public final void m(Activity activity) {
        int i = mfe.w0;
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
        ipe ipeVar = new ipe(this.y);
        me meVar = this.y;
        go0 go0Var = this.t;
        go0Var.h = ipeVar;
        go0Var.i = meVar;
        go0Var.g = new bq9(0, false);
        this.y.setFocusable(true);
        this.y.setFocusableInTouchMode(true);
        this.y.setSystemUiVisibility(1792);
        me meVar2 = this.y;
        t03 t03Var = new t03(this);
        WeakHashMap weakHashMap = sne.a;
        kne.i(meVar2, t03Var);
        pga pgaVar = new pga(this, activity);
        this.z = pgaVar;
        pgaVar.setFocusable(false);
        this.y.addView(this.z, tzg.e(-1, -1, 51));
        this.z.setOnTouchListener(new c7(this, (byte) 3));
        kq7.w1(this.r);
        this.I = kq7.f1().getInt("kbd_height", an.M(200.0f));
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.x = layoutParams;
        layoutParams.height = -1;
        layoutParams.format = -3;
        layoutParams.width = -1;
        layoutParams.gravity = 48;
        layoutParams.type = 99;
        layoutParams.flags = -2147286784;
        an.m(layoutParams);
        imageReceiver.V0 = true;
        imageReceiver.N0 = true;
        imageReceiver.o0(this.z);
        imageReceiver2.V0 = true;
        imageReceiver2.N0 = true;
        imageReceiver2.o0(this.z);
    }

    public final boolean n(View view) {
        if (!(view instanceof fmb)) {
            return false;
        }
        Activity X = an.X(view.getContext());
        if (X == null) {
            return true;
        }
        m(X);
        fmb fmbVar = (fmb) view;
        View view2 = this.h;
        if (view2 instanceof fmb) {
            ((fmb) view2).setScaled(false);
        } else if (view2 instanceof cmb) {
            ((cmb) view2).setScaled(false);
        } else if (view2 instanceof l13) {
            ((l13) view2).setScaled(false);
        }
        this.h = fmbVar;
        TLRPC.Document sticker = fmbVar.getSticker();
        ppa stickerPath = fmbVar.getStickerPath();
        String str = null;
        String W = vh7.W(fmbVar.getSticker(), null, Integer.valueOf(this.r));
        f13 f13Var = this.l;
        if (f13Var != null) {
            str = f13Var.J(false);
        }
        j(sticker, stickerPath, W, str, null, 0, fmbVar.H, fmbVar.getParentObject(), this.c0, 0);
        d13 d13Var = this.U;
        an.r(d13Var);
        an.i3(d13Var, 16L);
        fmbVar.setScaled(true);
        return true;
    }
}
