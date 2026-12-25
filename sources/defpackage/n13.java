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
public final class n13 {
    public static TextPaint f0;
    public static volatile n13 g0;
    public final ImageReceiver A;
    public final ImageReceiver B;
    public kd8 C;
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
    public q09 O;
    public c51 P;
    public FrameLayout Q;
    public boolean R;
    public boolean S;
    public TLRPC.TL_messages_stickerSet T;
    public final j13 U;
    public int V;
    public TLRPC.Document W;
    public xoa X;
    public String Y;
    public TLRPC.BotInlineResult Z;
    public int a;
    public TLRPC.InputStickerSet a0;
    public int b;
    public Object b0;
    public float c;
    public z6c c0;
    public float d;
    public VibrationEffect d0;
    public boolean e0;
    public float f;
    public float g;
    public View h;
    public boolean i;
    public g27 j;
    public o8 k;
    public l13 l;
    public boolean m;
    public boolean n;
    public ArrayList o;
    public boolean p;
    public int r;
    public final eb5 s;
    public final jo0 t;
    public final ColorDrawable u;
    public Bitmap v;
    public Activity w;
    public WindowManager.LayoutParams x;
    public me y;
    public xfa z;
    public float e = 0.0f;
    public x26 q = x26.e;

    public n13() {
        eb5 eb5Var = new eb5();
        this.s = eb5Var;
        this.t = new jo0(eb5Var, eb5Var, eb5Var);
        this.u = new ColorDrawable(1895825408);
        this.A = new ImageReceiver(null);
        this.B = new ImageReceiver(null);
        this.E = false;
        this.I = cn.M(200.0f);
        this.N = new Paint(1);
        this.U = new j13(this);
    }

    public static n13 e() {
        n13 n13Var;
        n13 n13Var2 = g0;
        if (n13Var2 == null) {
            synchronized (PhotoViewer.class) {
                n13Var = g0;
                if (n13Var == null) {
                    n13Var = new n13();
                    g0 = n13Var;
                }
            }
            return n13Var;
        }
        return n13Var2;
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
        km9 km9Var;
        String str2;
        km9 km9Var2;
        e eVar;
        l13 l13Var = this.l;
        if (l13Var != null) {
            TLRPC.TL_messageMediaPoll e = l13Var.e();
            TLRPC.PollAnswer j = this.l.j();
            if (e != null && e.poll != null && j != null) {
                TLRPC.PollAnswerVoters I1 = qh7.I1(e, j.option);
                if (I1 != null && I1.voters > 0 && qh7.A(e)) {
                    z = true;
                } else {
                    z = false;
                }
                if (!qh7.i5(e) && !e.poll.closed && !this.l.d()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!z2 && qh7.E(e)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z) {
                    km9 km9Var3 = new km9(this.r, this.c0, actionBarPopupWindow$ActionBarPopupWindowLayout.getContext());
                    d76 d76Var = new d76(actionBarPopupWindow$ActionBarPopupWindowLayout, this.c0);
                    View view = d76Var.I;
                    int b = actionBarPopupWindow$ActionBarPopupWindowLayout.b(view);
                    int i3 = d7c.y8;
                    d76Var.W(d7c.q1(0.06f, d7c.u0(i3, this.c0)));
                    mo0 k = che.k(this.c0);
                    if (view != null) {
                        km9Var = km9Var3;
                        str2 = null;
                        ho0 c = this.t.c(view, null, true);
                        c.q(k);
                        view.setBackground(c);
                    } else {
                        km9Var = km9Var3;
                        str2 = null;
                    }
                    d76Var.b(2131231249, uo6.M0(2131753710, str2), new b13(actionBarPopupWindow$ActionBarPopupWindowLayout, (byte) 0), false);
                    d76Var.k();
                    qh7 B = this.l.B();
                    Activity activity = this.w;
                    if ((activity instanceof LaunchActivity) && B != null) {
                        LaunchActivity launchActivity = (LaunchActivity) activity;
                        if (launchActivity.O() != null && launchActivity.O().getLastFragment() != null) {
                            eVar = launchActivity.O().getLastFragment();
                        } else {
                            eVar = null;
                        }
                        if (eVar != null) {
                            ptc a = km9Var.a(eVar, qh7.E0(B.k), B.i1(), j.option, I1.voters, new uw1(this, eVar, (byte) 13));
                            km9Var2 = km9Var;
                            d76Var.q(a);
                            km9Var2.setText(uo6.G(I1.voters, "PollVotesCount", new Object[0]));
                            km9Var2.a.d(I1.recent_voters, false);
                            km9Var2.setLayoutParams(eff.o(-1, 48));
                            int i4 = d7c.C5;
                            k3a W = d7c.W(d7c.u0(i4, this.c0), 12, 0);
                            b8c M = f8c.M(i4);
                            z6c z6cVar = this.c0;
                            km9Var2.setBackground(W);
                            f8c.j(km9Var2, W, null, M, z6cVar);
                            km9Var2.setOnClickListener(new v0(actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 5));
                            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(km9Var2);
                            View l8Var = new l8(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext(), this.c0);
                            l8Var.setTag(2131296439, 1);
                            f = 0.06f;
                            f8c.i(l8Var, f8c.K(0.06f, i3), this.c0);
                            i = -1;
                            l8Var.setLayoutParams(eff.o(-1, 8));
                            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(l8Var);
                        }
                    }
                    km9Var2 = km9Var;
                    km9Var2.setText(uo6.G(I1.voters, "PollVotesCount", new Object[0]));
                    km9Var2.a.d(I1.recent_voters, false);
                    km9Var2.setLayoutParams(eff.o(-1, 48));
                    int i42 = d7c.C5;
                    k3a W2 = d7c.W(d7c.u0(i42, this.c0), 12, 0);
                    b8c M2 = f8c.M(i42);
                    z6c z6cVar2 = this.c0;
                    km9Var2.setBackground(W2);
                    f8c.j(km9Var2, W2, null, M2, z6cVar2);
                    km9Var2.setOnClickListener(new v0(actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 5));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(km9Var2);
                    View l8Var2 = new l8(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext(), this.c0);
                    l8Var2.setTag(2131296439, 1);
                    f = 0.06f;
                    f8c.i(l8Var2, f8c.K(0.06f, i3), this.c0);
                    i = -1;
                    l8Var2.setLayoutParams(eff.o(-1, 8));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(l8Var2);
                } else {
                    f = 0.06f;
                    i = -1;
                }
                if (z2) {
                    i2 = i;
                    str = null;
                    f2 = f;
                    t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232372, uo6.M0(2131746720, null), false, this.c0).setOnClickListener(new a13(this, (byte) 2));
                } else {
                    f2 = f;
                    i2 = i;
                    str = null;
                }
                if (z3) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                    t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232429, uo6.M0(2131743273, str), false, this.c0).setOnClickListener(new a13(this, (byte) 3));
                } else {
                    actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                }
                if (!z && (z2 || z3)) {
                    View l8Var3 = new l8(actionBarPopupWindow$ActionBarPopupWindowLayout2.getContext(), this.c0);
                    l8Var3.setTag(2131296439, 1);
                    f8c.i(l8Var3, f8c.K(f2, d7c.y8), this.c0);
                    l8Var3.setLayoutParams(eff.o(i2, 8));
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
            cn.h3(new y03(this, (byte) 0), 200L);
            q09 q09Var = this.O;
            if (q09Var != null) {
                q09Var.animate().alpha(0.0f).translationY(cn.M(56.0f)).setDuration(150L).setInterpolator(k93.f).start();
            }
            FrameLayout frameLayout = this.Q;
            if (frameLayout != null) {
                frameLayout.animate().alpha(0.0f).setDuration(150L).scaleX(0.6f).scaleY(0.6f).setInterpolator(k93.f).start();
            }
            v28.e().k(v28.m1, 8);
        }
    }

    public final void c() {
        ea3 reactionsWindow;
        c51 c51Var = this.P;
        if (c51Var != null && (reactionsWindow = c51Var.getReactionsWindow()) != null && !reactionsWindow.r) {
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
            k09.u(actionBarPopupWindow$ActionBarPopupWindowLayout.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).translationY(cn.M(-12.0f)), k93.h, 320L);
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
        eb5 eb5Var = this.s;
        eb5Var.b(bitmap2);
        un0.d(eb5Var, this.y);
        this.t.d();
        this.e0 = false;
        xfa xfaVar = this.z;
        if (xfaVar != null) {
            xfaVar.invalidate();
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
                qba.d(new nc2(this, (byte) 11));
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
                        canvas.drawColor(d7c.q1(this.M, d7c.u0(d7c.U6, this.c0)));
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
            x26 x26Var = this.q;
            int i4 = x26Var.d;
            int i5 = x26Var.b;
            int i6 = i4 + i5;
            if (this.V == 1) {
                i = Math.min(this.z.getWidth(), this.z.getHeight() - i6) - cn.M(40.0f);
            } else {
                boolean z3 = this.S;
                xfa xfaVar = this.z;
                if (z3) {
                    min = Math.min(xfaVar.getWidth(), this.z.getHeight() - i6) - cn.O(40.0f);
                } else {
                    min = Math.min(xfaVar.getWidth(), this.z.getHeight() - i6) / 1.8f;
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
                    cn.g3(new y03(this, (byte) 1));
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
                        rk4.g(e, true);
                    }
                }
            }
        }
    }

    public final boolean h(MotionEvent motionEvent, un9 un9Var, l13 l13Var, z6c z6cVar) {
        int i;
        this.l = l13Var;
        if (l13Var != null) {
            this.m = l13Var.n();
            this.n = this.l.s();
        }
        l13 l13Var2 = this.l;
        if ((l13Var2 == null || l13Var2.l()) && motionEvent.getAction() == 0) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            int childCount = un9Var.getChildCount();
            int i2 = 0;
            while (true) {
                if (i2 < childCount) {
                    View childAt = un9Var.getChildAt(i2);
                    if (childAt == null) {
                        break;
                    }
                    int top = childAt.getTop();
                    int bottom = childAt.getBottom();
                    int left = childAt.getLeft();
                    int right = childAt.getRight();
                    if (top <= y && bottom >= y && left <= x && right >= x) {
                        boolean z = childAt instanceof nlb;
                        ImageReceiver imageReceiver = this.A;
                        if (z) {
                            if (((nlb) childAt).a.D()) {
                                imageReceiver.p0(0);
                                i = 0;
                            }
                            i = -1;
                        } else if (childAt instanceof klb) {
                            if (((klb) childAt).a.getImageReceiver().m() != null) {
                                imageReceiver.p0(0);
                                i = 0;
                            }
                            i = -1;
                        } else {
                            i = 2;
                            if (childAt instanceof r13) {
                                r13 r13Var = (r13) childAt;
                                if (r13Var.a.m() != null) {
                                    byte b = r13Var.T;
                                    if (b == 6) {
                                        imageReceiver.p0(0);
                                        i = 0;
                                    } else if (b == 2 && r13Var.w) {
                                        imageReceiver.p0(cn.M(6.0f));
                                        i = 1;
                                    }
                                }
                                i = -1;
                            } else if (childAt instanceof f54) {
                                imageReceiver.p0(0);
                            } else if ((childAt instanceof w84) && ((w84) childAt).getSpan() != null) {
                                imageReceiver.p0(0);
                            } else {
                                if ((childAt instanceof byb) && (((byb) childAt).b instanceof rn)) {
                                    imageReceiver.p0(0);
                                }
                                i = -1;
                            }
                        }
                        if (i != -1) {
                            this.a = x;
                            this.b = y;
                            this.h = childAt;
                            g27 g27Var = new g27(this, un9Var, i, z6cVar, (byte) 18);
                            this.j = g27Var;
                            cn.h3(g27Var, 200L);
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

    public final boolean i(android.view.MotionEvent r17, defpackage.un9 r18, java.lang.Object r19, defpackage.l13 r20, defpackage.z6c r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n13.i(android.view.MotionEvent, un9, java.lang.Object, l13, z6c):boolean");
    }

    public final void j(org.telegram.tgnet.TLRPC.Document r38, defpackage.xoa r39, java.lang.String r40, java.lang.String r41, org.telegram.tgnet.TLRPC.BotInlineResult r42, int r43, boolean r44, java.lang.Object r45, defpackage.z6c r46, int r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n13.j(org.telegram.tgnet.TLRPC$Document, xoa, java.lang.String, java.lang.String, org.telegram.tgnet.TLRPC$BotInlineResult, int, boolean, java.lang.Object, z6c, int):void");
    }

    public final void k() {
        g27 g27Var = this.j;
        if (g27Var != null) {
            cn.r(g27Var);
            this.j = null;
        }
        View view = this.h;
        if (view != null) {
            if (view instanceof nlb) {
                ((nlb) view).setScaled(false);
            } else if (view instanceof klb) {
                ((klb) view).setScaled(false);
            } else if (view instanceof r13) {
                ((r13) view).setScaled(false);
            }
            this.h = null;
        }
    }

    public final void l(l13 l13Var) {
        this.l = l13Var;
        if (l13Var != null) {
            this.m = l13Var.n();
            this.n = this.l.s();
        }
    }

    public final void m(Activity activity) {
        int i = yuc.w0;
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
        r4d r4dVar = new r4d(this.y);
        me meVar = this.y;
        jo0 jo0Var = this.t;
        jo0Var.h = r4dVar;
        jo0Var.i = meVar;
        jo0Var.g = new hp9(0, false);
        this.y.setFocusable(true);
        this.y.setFocusableInTouchMode(true);
        this.y.setSystemUiVisibility(1792);
        me meVar2 = this.y;
        z03 z03Var = new z03(this);
        WeakHashMap weakHashMap = b3d.a;
        t2d.i(meVar2, z03Var);
        xfa xfaVar = new xfa(this, activity);
        this.z = xfaVar;
        xfaVar.setFocusable(false);
        this.y.addView(this.z, eff.e(-1, -1, 51));
        this.z.setOnTouchListener(new c7(this, (byte) 3));
        cq7.w1(this.r);
        this.I = cq7.f1().getInt("kbd_height", cn.M(200.0f));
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
        if (!(view instanceof nlb)) {
            return false;
        }
        Activity X = cn.X(view.getContext());
        if (X == null) {
            return true;
        }
        m(X);
        nlb nlbVar = (nlb) view;
        View view2 = this.h;
        if (view2 instanceof nlb) {
            ((nlb) view2).setScaled(false);
        } else if (view2 instanceof klb) {
            ((klb) view2).setScaled(false);
        } else if (view2 instanceof r13) {
            ((r13) view2).setScaled(false);
        }
        this.h = nlbVar;
        TLRPC.Document sticker = nlbVar.getSticker();
        xoa stickerPath = nlbVar.getStickerPath();
        String str = null;
        String W = qh7.W(nlbVar.getSticker(), null, Integer.valueOf(this.r));
        l13 l13Var = this.l;
        if (l13Var != null) {
            str = l13Var.I(false);
        }
        j(sticker, stickerPath, W, str, null, 0, nlbVar.H, nlbVar.getParentObject(), this.c0, 0);
        j13 j13Var = this.U;
        cn.r(j13Var);
        cn.h3(j13Var, 16L);
        nlbVar.setScaled(true);
        return true;
    }
}
