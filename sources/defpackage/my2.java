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
public final class my2 {
    public static TextPaint f0;
    public static volatile my2 g0;
    public final ImageReceiver A;
    public final ImageReceiver B;
    public l68 C;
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
    public bt8 O;
    public v31 P;
    public FrameLayout Q;
    public boolean R;
    public boolean S;
    public TLRPC.TL_messages_stickerSet T;
    public final jy2 U;
    public int V;
    public TLRPC.Document W;
    public ofa X;
    public String Y;
    public frb Z;
    public int a;
    public x7c a0;
    public int b;
    public Object b0;
    public float c;
    public wie c0;
    public float d;
    public VibrationEffect d0;
    public boolean e0;
    public float f;
    public float g;
    public View h;
    public boolean i;
    public qv6 j;
    public m8 k;
    public ky2 l;
    public boolean m;
    public boolean n;
    public ArrayList o;
    public boolean p;
    public int r;
    public final y65 s;
    public final kn0 t;
    public final ColorDrawable u;
    public Bitmap v;
    public Activity w;
    public WindowManager.LayoutParams x;
    public ie y;
    public u6a z;
    public float e = 0.0f;
    public dx5 q = dx5.e;

    public my2() {
        y65 y65Var = new y65();
        this.s = y65Var;
        this.t = new kn0(y65Var, y65Var, y65Var);
        this.u = new ColorDrawable(1895825408);
        this.A = new ImageReceiver(null);
        this.B = new ImageReceiver(null);
        this.E = false;
        this.I = nm.M(200.0f);
        this.N = new Paint(1);
        this.U = new jy2(this);
    }

    public static my2 e() {
        my2 my2Var;
        my2 my2Var2 = g0;
        if (my2Var2 == null) {
            synchronized (PhotoViewer.class) {
                my2Var = g0;
                if (my2Var == null) {
                    my2Var = new my2();
                    g0 = my2Var;
                }
            }
            return my2Var;
        }
        return my2Var2;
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
        ae9 ae9Var;
        String str2;
        ae9 ae9Var2;
        e eVar;
        ky2 ky2Var = this.l;
        if (ky2Var != null) {
            TLRPC.TL_messageMediaPoll g = ky2Var.g();
            TLRPC.PollAnswer o = this.l.o();
            if (g != null && g.poll != null && o != null) {
                pjc J1 = xa7.J1(g, o.option);
                if (J1 != null && J1.voters > 0 && xa7.A(g)) {
                    z = true;
                } else {
                    z = false;
                }
                if (!xa7.j5(g) && !g.poll.closed && !this.l.e()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!z2 && xa7.E(g)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z) {
                    ae9 ae9Var3 = new ae9(this.r, this.c0, actionBarPopupWindow$ActionBarPopupWindowLayout.getContext());
                    g16 g16Var = new g16(actionBarPopupWindow$ActionBarPopupWindowLayout, this.c0);
                    View view = g16Var.I;
                    int b = actionBarPopupWindow$ActionBarPopupWindowLayout.b(view);
                    int i3 = aje.y8;
                    g16Var.W(aje.q1(0.06f, aje.u0(i3, this.c0)));
                    nn0 k = ksg.k(this.c0);
                    if (view != null) {
                        ae9Var = ae9Var3;
                        str2 = null;
                        in0 c = this.t.c(view, null, true);
                        c.q(k);
                        view.setBackground(c);
                    } else {
                        ae9Var = ae9Var3;
                        str2 = null;
                    }
                    g16Var.b(2131231249, ki6.M0(2131753710, str2), new by2(actionBarPopupWindow$ActionBarPopupWindowLayout, (byte) 0), false);
                    g16Var.k();
                    xa7 z0 = this.l.z0();
                    Activity activity = this.w;
                    if ((activity instanceof LaunchActivity) && z0 != null) {
                        LaunchActivity launchActivity = (LaunchActivity) activity;
                        if (launchActivity.O() != null && launchActivity.O().getLastFragment() != null) {
                            eVar = launchActivity.O().getLastFragment();
                        } else {
                            eVar = null;
                        }
                        if (eVar != null) {
                            t4f a = ae9Var.a(eVar, xa7.E0(z0.k), z0.j1(), o.option, J1.voters, new av1(this, eVar, (byte) 13));
                            ae9Var2 = ae9Var;
                            g16Var.q(a);
                            ae9Var2.setText(ki6.G(J1.voters, "PollVotesCount", new Object[0]));
                            ae9Var2.a.d(J1.recent_voters, false);
                            ae9Var2.setLayoutParams(nqh.o(-1, 48));
                            int i4 = aje.C5;
                            wu9 W = aje.W(aje.u0(i4, this.c0), 12, 0);
                            yje M = cke.M(i4);
                            wie wieVar = this.c0;
                            ae9Var2.setBackground(W);
                            cke.j(ae9Var2, W, null, M, wieVar);
                            ae9Var2.setOnClickListener(new v0(actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 5));
                            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(ae9Var2);
                            View j8Var = new j8(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext(), this.c0);
                            j8Var.setTag(2131296439, 1);
                            f = 0.06f;
                            cke.i(j8Var, cke.K(0.06f, i3), this.c0);
                            i = -1;
                            j8Var.setLayoutParams(nqh.o(-1, 8));
                            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(j8Var);
                        }
                    }
                    ae9Var2 = ae9Var;
                    ae9Var2.setText(ki6.G(J1.voters, "PollVotesCount", new Object[0]));
                    ae9Var2.a.d(J1.recent_voters, false);
                    ae9Var2.setLayoutParams(nqh.o(-1, 48));
                    int i42 = aje.C5;
                    wu9 W2 = aje.W(aje.u0(i42, this.c0), 12, 0);
                    yje M2 = cke.M(i42);
                    wie wieVar2 = this.c0;
                    ae9Var2.setBackground(W2);
                    cke.j(ae9Var2, W2, null, M2, wieVar2);
                    ae9Var2.setOnClickListener(new v0(actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 5));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(ae9Var2);
                    View j8Var2 = new j8(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext(), this.c0);
                    j8Var2.setTag(2131296439, 1);
                    f = 0.06f;
                    cke.i(j8Var2, cke.K(0.06f, i3), this.c0);
                    i = -1;
                    j8Var2.setLayoutParams(nqh.o(-1, 8));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(j8Var2);
                } else {
                    f = 0.06f;
                    i = -1;
                }
                if (z2) {
                    i2 = i;
                    str = null;
                    f2 = f;
                    r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232372, ki6.M0(2131746720, null), false, this.c0).setOnClickListener(new ay2(this, (byte) 2));
                } else {
                    f2 = f;
                    i2 = i;
                    str = null;
                }
                if (z3) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                    r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232429, ki6.M0(2131743273, str), false, this.c0).setOnClickListener(new ay2(this, (byte) 3));
                } else {
                    actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                }
                if (!z && (z2 || z3)) {
                    View j8Var3 = new j8(actionBarPopupWindow$ActionBarPopupWindowLayout2.getContext(), this.c0);
                    j8Var3.setTag(2131296439, 1);
                    cke.i(j8Var3, cke.K(f2, aje.y8), this.c0);
                    j8Var3.setLayoutParams(nqh.o(i2, 8));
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
            nm.r(this.U);
            this.F = 1.0f;
            this.H = System.currentTimeMillis();
            this.z.invalidate();
            this.W = null;
            this.a0 = null;
            this.Y = null;
            this.l = null;
            this.E = false;
            nm.i3(new yx2(this, (byte) 0), 200L);
            bt8 bt8Var = this.O;
            if (bt8Var != null) {
                bt8Var.animate().alpha(0.0f).translationY(nm.M(56.0f)).setDuration(150L).setInterpolator(h63.f).start();
            }
            FrameLayout frameLayout = this.Q;
            if (frameLayout != null) {
                frameLayout.animate().alpha(0.0f).setDuration(150L).scaleX(0.6f).scaleY(0.6f).setInterpolator(h63.f).start();
            }
            yv7.e().k(yv7.m1, 8);
        }
    }

    public final void c() {
        b73 reactionsWindow;
        v31 v31Var = this.P;
        if (v31Var != null && (reactionsWindow = v31Var.getReactionsWindow()) != null && !reactionsWindow.r) {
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
            vs8.u(actionBarPopupWindow$ActionBarPopupWindowLayout.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).translationY(nm.M(-12.0f)), h63.h, 320L);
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
        y65 y65Var = this.s;
        y65Var.b(bitmap2);
        vm0.d(y65Var, this.y);
        this.t.d();
        this.e0 = false;
        u6a u6aVar = this.z;
        if (u6aVar != null) {
            u6aVar.invalidate();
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
                q2a.d(new fa2(this, (byte) 11));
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
                        canvas.drawColor(aje.q1(this.M, aje.u0(aje.U6, this.c0)));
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
            dx5 dx5Var = this.q;
            int i4 = dx5Var.d;
            int i5 = dx5Var.b;
            int i6 = i4 + i5;
            if (this.V == 1) {
                i = Math.min(this.z.getWidth(), this.z.getHeight() - i6) - nm.M(40.0f);
            } else {
                boolean z3 = this.S;
                u6a u6aVar = this.z;
                if (z3) {
                    min = Math.min(u6aVar.getWidth(), this.z.getHeight() - i6) - nm.O(40.0f);
                } else {
                    min = Math.min(u6aVar.getWidth(), this.z.getHeight() - i6) / 1.8f;
                }
                i = (int) min;
            }
            int i7 = (i / 2) + i5;
            if (this.G != null) {
                i2 = nm.M(40.0f);
            } else {
                i2 = 0;
            }
            float max = Math.max(i7 + i2, ((this.z.getHeight() - i6) - this.I) / 2);
            if (this.S) {
                max += nm.M(40.0f);
            }
            canvas.translate(this.z.getWidth() / 2, this.e + max);
            int i8 = (int) (i * ((this.F * 0.8f) / 0.8f));
            if (this.V == 3) {
                canvas.translate(0.0f, nm.M(70.0f));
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
                RectF rectF = nm.P;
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
                int M = (int) (imageReceiver.T0.top - nm.M(((this.d / nm.M(60.0f)) * 6.0f) + 17.0f));
                this.J.setAlpha((int) ((1.0f - this.g) * 255.0f));
                this.J.setBounds((-intrinsicWidth) / 2, (-intrinsicHeight) + M, intrinsicWidth / 2, M);
                this.J.draw(canvas);
            }
            if (this.G != null) {
                if (this.S) {
                    canvas.translate((-staticLayout.getWidth()) / 2.0f, ((-imageReceiver2.R0) / 2.0f) - nm.M(30.0f));
                } else {
                    canvas.translate((-staticLayout.getWidth()) / 2.0f, ((-imageReceiver.R0) / 2.0f) - nm.M(30.0f));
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
                    nm.P3(this.w);
                    nm.h3(new yx2(this, (byte) 1));
                    Bitmap bitmap = this.v;
                    if (bitmap != null) {
                        bitmap.recycle();
                        this.v = null;
                    }
                    nm.Y3(this.O, false, 1.0f, true, false);
                    this.M = 0.0f;
                    try {
                        if (this.y.getParent() != null) {
                            ((WindowManager) this.w.getSystemService("window")).removeView(this.y);
                        }
                    } catch (Exception e) {
                        tg4.g(e, true);
                    }
                }
            }
        }
    }

    public final boolean h(MotionEvent motionEvent, kf9 kf9Var, ky2 ky2Var, wie wieVar) {
        int i;
        this.l = ky2Var;
        if (ky2Var != null) {
            this.m = ky2Var.s();
            this.n = this.l.I();
        }
        ky2 ky2Var2 = this.l;
        if ((ky2Var2 == null || ky2Var2.q()) && motionEvent.getAction() == 0) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            int childCount = kf9Var.getChildCount();
            int i2 = 0;
            while (true) {
                if (i2 < childCount) {
                    View childAt = kf9Var.getChildAt(i2);
                    if (childAt == null) {
                        break;
                    }
                    int top = childAt.getTop();
                    int bottom = childAt.getBottom();
                    int left = childAt.getLeft();
                    int right = childAt.getRight();
                    if (top <= y && bottom >= y && left <= x && right >= x) {
                        boolean z = childAt instanceof xab;
                        ImageReceiver imageReceiver = this.A;
                        if (z) {
                            if (((xab) childAt).a.D()) {
                                imageReceiver.o0(0);
                                i = 0;
                            }
                            i = -1;
                        } else if (childAt instanceof uab) {
                            if (((uab) childAt).a.getImageReceiver().m() != null) {
                                imageReceiver.o0(0);
                                i = 0;
                            }
                            i = -1;
                        } else {
                            i = 2;
                            if (childAt instanceof qy2) {
                                qy2 qy2Var = (qy2) childAt;
                                if (qy2Var.a.m() != null) {
                                    byte b = qy2Var.T;
                                    if (b == 6) {
                                        imageReceiver.o0(0);
                                        i = 0;
                                    } else if (b == 2 && qy2Var.w) {
                                        imageReceiver.o0(nm.M(6.0f));
                                        i = 1;
                                    }
                                }
                                i = -1;
                            } else if (childAt instanceof x14) {
                                imageReceiver.o0(0);
                            } else if ((childAt instanceof d54) && ((d54) childAt).getSpan() != null) {
                                imageReceiver.o0(0);
                            } else {
                                if ((childAt instanceof dnb) && (((dnb) childAt).b instanceof cn)) {
                                    imageReceiver.o0(0);
                                }
                                i = -1;
                            }
                        }
                        if (i != -1) {
                            this.a = x;
                            this.b = y;
                            this.h = childAt;
                            qv6 qv6Var = new qv6(this, kf9Var, i, wieVar, (byte) 18);
                            this.j = qv6Var;
                            nm.i3(qv6Var, 200L);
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

    public final boolean i(android.view.MotionEvent r17, defpackage.kf9 r18, java.lang.Object r19, defpackage.ky2 r20, defpackage.wie r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.my2.i(android.view.MotionEvent, kf9, java.lang.Object, ky2, wie):boolean");
    }

    public final void j(org.telegram.tgnet.TLRPC.Document r38, defpackage.ofa r39, java.lang.String r40, java.lang.String r41, defpackage.frb r42, int r43, boolean r44, java.lang.Object r45, defpackage.wie r46, int r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.my2.j(org.telegram.tgnet.TLRPC$Document, ofa, java.lang.String, java.lang.String, frb, int, boolean, java.lang.Object, wie, int):void");
    }

    public final void k() {
        qv6 qv6Var = this.j;
        if (qv6Var != null) {
            nm.r(qv6Var);
            this.j = null;
        }
        View view = this.h;
        if (view != null) {
            if (view instanceof xab) {
                ((xab) view).setScaled(false);
            } else if (view instanceof uab) {
                ((uab) view).setScaled(false);
            } else if (view instanceof qy2) {
                ((qy2) view).setScaled(false);
            }
            this.h = null;
        }
    }

    public final void l(ky2 ky2Var) {
        this.l = ky2Var;
        if (ky2Var != null) {
            this.m = ky2Var.s();
            this.n = this.l.I();
        }
    }

    public final void m(Activity activity) {
        int i = b6f.w0;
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
        this.J = activity.getResources().getDrawable(2131232605);
        this.y = new ie((byte) 17, activity, this);
        wff wffVar = new wff(this.y);
        ie ieVar = this.y;
        kn0 kn0Var = this.t;
        kn0Var.h = wffVar;
        kn0Var.i = ieVar;
        kn0Var.g = new wg9(0, false);
        this.y.setFocusable(true);
        this.y.setFocusableInTouchMode(true);
        this.y.setSystemUiVisibility(1792);
        ie ieVar2 = this.y;
        zx2 zx2Var = new zx2(this);
        WeakHashMap weakHashMap = fef.a;
        xdf.i(ieVar2, zx2Var);
        u6a u6aVar = new u6a(this, activity);
        this.z = u6aVar;
        u6aVar.setFocusable(false);
        this.y.addView(this.z, nqh.e(-1, -1, 51));
        this.z.setOnTouchListener(new b7(this, (byte) 3));
        gj7.w1(this.r);
        this.I = gj7.f1().getInt("kbd_height", nm.M(200.0f));
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.x = layoutParams;
        layoutParams.height = -1;
        layoutParams.format = -3;
        layoutParams.width = -1;
        layoutParams.gravity = 48;
        layoutParams.type = 99;
        layoutParams.flags = -2147286784;
        nm.m(layoutParams);
        imageReceiver.V0 = true;
        imageReceiver.N0 = true;
        imageReceiver.n0(this.z);
        imageReceiver2.V0 = true;
        imageReceiver2.N0 = true;
        imageReceiver2.n0(this.z);
    }

    public final boolean n(View view) {
        if (!(view instanceof xab)) {
            return false;
        }
        Activity X = nm.X(view.getContext());
        if (X == null) {
            return true;
        }
        m(X);
        xab xabVar = (xab) view;
        View view2 = this.h;
        if (view2 instanceof xab) {
            ((xab) view2).setScaled(false);
        } else if (view2 instanceof uab) {
            ((uab) view2).setScaled(false);
        } else if (view2 instanceof qy2) {
            ((qy2) view2).setScaled(false);
        }
        this.h = xabVar;
        TLRPC.Document sticker = xabVar.getSticker();
        ofa stickerPath = xabVar.getStickerPath();
        String str = null;
        String W = xa7.W(xabVar.getSticker(), null, Integer.valueOf(this.r));
        ky2 ky2Var = this.l;
        if (ky2Var != null) {
            str = ky2Var.Z0(false);
        }
        j(sticker, stickerPath, W, str, null, 0, xabVar.H, xabVar.getParentObject(), this.c0, 0);
        jy2 jy2Var = this.U;
        nm.r(jy2Var);
        nm.i3(jy2Var, 16L);
        xabVar.setScaled(true);
        return true;
    }
}
