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
public final class py2 {
    public static TextPaint f0;
    public static volatile py2 g0;
    public final ImageReceiver A;
    public final ImageReceiver B;
    public p28 C;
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
    public tp8 O;
    public c31 P;
    public FrameLayout Q;
    public boolean R;
    public boolean S;
    public TLRPC.TL_messages_stickerSet T;
    public final ly2 U;
    public int V;
    public TLRPC.Document W;
    public wca X;
    public String Y;
    public TLRPC.BotInlineResult Z;
    public int a;
    public TLRPC.InputStickerSet a0;
    public int b;
    public Object b0;
    public float c;
    public stb c0;
    public float d;
    public VibrationEffect d0;
    public boolean e0;
    public float f;
    public float g;
    public View h;
    public boolean i;
    public ft6 j;
    public m8 k;
    public ny2 l;
    public boolean m;
    public boolean n;
    public ArrayList o;
    public boolean p;
    public int r;
    public final y25 s;
    public final jm0 t;
    public final ColorDrawable u;
    public Bitmap v;
    public Activity w;
    public WindowManager.LayoutParams x;
    public hd y;
    public fu z;
    public float e = 0.0f;
    public gu5 q = gu5.e;

    public py2() {
        y25 y25Var = new y25();
        this.s = y25Var;
        this.t = new jm0(y25Var, y25Var, y25Var);
        this.u = new ColorDrawable(1895825408);
        this.A = new ImageReceiver(null);
        this.B = new ImageReceiver(null);
        this.E = false;
        this.I = pl.M(200.0f);
        this.N = new Paint(1);
        this.U = new ly2(this);
    }

    public static py2 e() {
        py2 py2Var;
        py2 py2Var2 = g0;
        if (py2Var2 == null) {
            synchronized (PhotoViewer.class) {
                py2Var = g0;
                if (py2Var == null) {
                    py2Var = new py2();
                    g0 = py2Var;
                }
            }
            return py2Var;
        }
        return py2Var2;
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
        bb9 bb9Var;
        String str2;
        bb9 bb9Var2;
        e eVar;
        ny2 ny2Var = this.l;
        if (ny2Var != null) {
            TLRPC.TL_messageMediaPoll d = ny2Var.d();
            TLRPC.PollAnswer g = this.l.g();
            if (d != null && d.poll != null && g != null) {
                TLRPC.PollAnswerVoters F1 = u87.F1(d, g.option);
                if (F1 != null && F1.voters > 0 && u87.A(d)) {
                    z = true;
                } else {
                    z = false;
                }
                if (!u87.W4(d) && !d.poll.closed && !this.l.c()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!z2 && u87.D(d)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z) {
                    bb9 bb9Var3 = new bb9(this.r, this.c0, actionBarPopupWindow$ActionBarPopupWindowLayout.getContext());
                    dy5 dy5Var = new dy5(actionBarPopupWindow$ActionBarPopupWindowLayout, this.c0);
                    View view = dy5Var.G;
                    int b = actionBarPopupWindow$ActionBarPopupWindowLayout.b(view);
                    int i3 = wtb.E8;
                    dy5Var.W(wtb.p1(0.06f, wtb.v0(i3, this.c0)));
                    mm0 k = h0e.k(this.c0);
                    if (view != null) {
                        bb9Var = bb9Var3;
                        str2 = null;
                        hm0 c = this.t.c(view, null, true);
                        c.q(k);
                        view.setBackground(c);
                    } else {
                        bb9Var = bb9Var3;
                        str2 = null;
                    }
                    dy5Var.b(2131231246, qf6.M0(2131753741, str2), new dy2(actionBarPopupWindow$ActionBarPopupWindowLayout, (byte) 0), false);
                    dy5Var.k();
                    u87 x = this.l.x();
                    Activity activity = this.w;
                    if ((activity instanceof LaunchActivity) && x != null) {
                        LaunchActivity launchActivity = (LaunchActivity) activity;
                        if (launchActivity.N() != null && launchActivity.N().getLastFragment() != null) {
                            eVar = launchActivity.N().getLastFragment();
                        } else {
                            eVar = null;
                        }
                        if (eVar != null) {
                            qfc a = bb9Var.a(eVar, u87.B0(x.k), x.f1(), g.option, F1.voters, new uy1(this, eVar, (byte) 11));
                            bb9Var2 = bb9Var;
                            dy5Var.q(a);
                            bb9Var2.setText(qf6.G(F1.voters, "PollVotesCount", new Object[0]));
                            bb9Var2.a.d(F1.recent_voters, false);
                            bb9Var2.setLayoutParams(sye.o(-1, 48));
                            int i4 = wtb.I5;
                            fg0 Y = wtb.Y(wtb.v0(i4, this.c0), 12, 0);
                            qub M = uub.M(i4);
                            stb stbVar = this.c0;
                            bb9Var2.setBackground(Y);
                            uub.j(bb9Var2, Y, null, M, stbVar);
                            bb9Var2.setOnClickListener(new w0(actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 5));
                            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(bb9Var2);
                            View j8Var = new j8(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext(), this.c0);
                            j8Var.setTag(2131296439, 1);
                            f = 0.06f;
                            uub.i(j8Var, uub.K(0.06f, i3), this.c0);
                            i = -1;
                            j8Var.setLayoutParams(sye.o(-1, 8));
                            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(j8Var);
                        }
                    }
                    bb9Var2 = bb9Var;
                    bb9Var2.setText(qf6.G(F1.voters, "PollVotesCount", new Object[0]));
                    bb9Var2.a.d(F1.recent_voters, false);
                    bb9Var2.setLayoutParams(sye.o(-1, 48));
                    int i42 = wtb.I5;
                    fg0 Y2 = wtb.Y(wtb.v0(i42, this.c0), 12, 0);
                    qub M2 = uub.M(i42);
                    stb stbVar2 = this.c0;
                    bb9Var2.setBackground(Y2);
                    uub.j(bb9Var2, Y2, null, M2, stbVar2);
                    bb9Var2.setOnClickListener(new w0(actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 5));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(bb9Var2);
                    View j8Var2 = new j8(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext(), this.c0);
                    j8Var2.setTag(2131296439, 1);
                    f = 0.06f;
                    uub.i(j8Var2, uub.K(0.06f, i3), this.c0);
                    i = -1;
                    j8Var2.setLayoutParams(sye.o(-1, 8));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(j8Var2);
                } else {
                    f = 0.06f;
                    i = -1;
                }
                if (z2) {
                    i2 = i;
                    str = null;
                    f2 = f;
                    r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232365, qf6.M0(2131746870, null), false, this.c0).setOnClickListener(new cy2(this, (byte) 2));
                } else {
                    f2 = f;
                    i2 = i;
                    str = null;
                }
                if (z3) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                    r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232422, qf6.M0(2131743462, str), false, this.c0).setOnClickListener(new cy2(this, (byte) 3));
                } else {
                    actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                }
                if (!z && (z2 || z3)) {
                    View j8Var3 = new j8(actionBarPopupWindow$ActionBarPopupWindowLayout2.getContext(), this.c0);
                    j8Var3.setTag(2131296439, 1);
                    uub.i(j8Var3, uub.K(f2, wtb.E8), this.c0);
                    j8Var3.setLayoutParams(sye.o(i2, 8));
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
            pl.r(this.U);
            this.F = 1.0f;
            this.H = System.currentTimeMillis();
            this.z.invalidate();
            this.W = null;
            this.a0 = null;
            this.Y = null;
            this.l = null;
            this.E = false;
            pl.f3(new ay2(this, (byte) 0), 200L);
            tp8 tp8Var = this.O;
            if (tp8Var != null) {
                tp8Var.animate().alpha(0.0f).translationY(pl.M(56.0f)).setDuration(150L).setInterpolator(k63.f).start();
            }
            FrameLayout frameLayout = this.Q;
            if (frameLayout != null) {
                frameLayout.animate().alpha(0.0f).setDuration(150L).scaleX(0.6f).scaleY(0.6f).setInterpolator(k63.f).start();
            }
            es7.e().k(es7.k1, 8);
        }
    }

    public final void c() {
        e73 reactionsWindow;
        c31 c31Var = this.P;
        if (c31Var != null && (reactionsWindow = c31Var.getReactionsWindow()) != null && !reactionsWindow.r) {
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
            op8.t(actionBarPopupWindow$ActionBarPopupWindowLayout.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).translationY(pl.M(-12.0f)), k63.h, 320L);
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
        y25 y25Var = this.s;
        y25Var.a(bitmap2);
        sl0.d(y25Var, this.y);
        this.t.d();
        this.e0 = false;
        fu fuVar = this.z;
        if (fuVar != null) {
            fuVar.invalidate();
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
                wz9.d(new ca2(this, (byte) 11));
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
                        canvas.drawColor(wtb.p1(this.M, wtb.v0(wtb.a7, this.c0)));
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
            gu5 gu5Var = this.q;
            int i4 = gu5Var.d;
            int i5 = gu5Var.b;
            int i6 = i4 + i5;
            if (this.V == 1) {
                i = Math.min(this.z.getWidth(), this.z.getHeight() - i6) - pl.M(40.0f);
            } else {
                boolean z3 = this.S;
                fu fuVar = this.z;
                if (z3) {
                    min = Math.min(fuVar.getWidth(), this.z.getHeight() - i6) - pl.O(40.0f);
                } else {
                    min = Math.min(fuVar.getWidth(), this.z.getHeight() - i6) / 1.8f;
                }
                i = (int) min;
            }
            int i7 = (i / 2) + i5;
            if (this.G != null) {
                i2 = pl.M(40.0f);
            } else {
                i2 = 0;
            }
            float max = Math.max(i7 + i2, ((this.z.getHeight() - i6) - this.I) / 2);
            if (this.S) {
                max += pl.M(40.0f);
            }
            canvas.translate(this.z.getWidth() / 2, this.e + max);
            int i8 = (int) (i * ((this.F * 0.8f) / 0.8f));
            if (this.V == 3) {
                canvas.translate(0.0f, pl.M(70.0f));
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
                RectF rectF = pl.P;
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
                int M = (int) (imageReceiver.Q0.top - pl.M(((this.d / pl.M(60.0f)) * 6.0f) + 17.0f));
                this.J.setAlpha((int) ((1.0f - this.g) * 255.0f));
                this.J.setBounds((-intrinsicWidth) / 2, (-intrinsicHeight) + M, intrinsicWidth / 2, M);
                this.J.draw(canvas);
            }
            if (this.G != null) {
                if (this.S) {
                    canvas.translate((-staticLayout.getWidth()) / 2.0f, ((-imageReceiver2.O0) / 2.0f) - pl.M(30.0f));
                } else {
                    canvas.translate((-staticLayout.getWidth()) / 2.0f, ((-imageReceiver.O0) / 2.0f) - pl.M(30.0f));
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
                    pl.M3(this.w);
                    pl.e3(new ay2(this, (byte) 1));
                    Bitmap bitmap = this.v;
                    if (bitmap != null) {
                        bitmap.recycle();
                        this.v = null;
                    }
                    pl.V3(this.O, false, 1.0f, true, false);
                    this.M = 0.0f;
                    try {
                        if (this.y.getParent() != null) {
                            ((WindowManager) this.w.getSystemService("window")).removeView(this.y);
                        }
                    } catch (Exception e) {
                        ve4.g(e, true);
                    }
                }
            }
        }
    }

    public final boolean h(MotionEvent motionEvent, mc9 mc9Var, ny2 ny2Var, stb stbVar) {
        int i;
        this.l = ny2Var;
        if (ny2Var != null) {
            this.m = ny2Var.i();
            this.n = this.l.n();
        }
        ny2 ny2Var2 = this.l;
        if ((ny2Var2 == null || ny2Var2.h()) && motionEvent.getAction() == 0) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            int childCount = mc9Var.getChildCount();
            int i2 = 0;
            while (true) {
                if (i2 < childCount) {
                    View childAt = mc9Var.getChildAt(i2);
                    if (childAt == null) {
                        break;
                    }
                    int top = childAt.getTop();
                    int bottom = childAt.getBottom();
                    int left = childAt.getLeft();
                    int right = childAt.getRight();
                    if (top <= y && bottom >= y && left <= x && right >= x) {
                        boolean z = childAt instanceof r8b;
                        ImageReceiver imageReceiver = this.A;
                        if (z) {
                            if (((r8b) childAt).a.E()) {
                                imageReceiver.q0(0);
                                i = 0;
                            }
                            i = -1;
                        } else if (childAt instanceof o8b) {
                            if (((o8b) childAt).a.getImageReceiver().n() != null) {
                                imageReceiver.q0(0);
                                i = 0;
                            }
                            i = -1;
                        } else {
                            i = 2;
                            if (childAt instanceof ty2) {
                                ty2 ty2Var = (ty2) childAt;
                                if (ty2Var.a.n() != null) {
                                    byte b = ty2Var.Q;
                                    if (b == 6) {
                                        imageReceiver.q0(0);
                                        i = 0;
                                    } else if (b == 2 && ty2Var.w) {
                                        imageReceiver.q0(pl.M(6.0f));
                                        i = 1;
                                    }
                                }
                                i = -1;
                            } else if (childAt instanceof i04) {
                                imageReceiver.q0(0);
                            } else if ((childAt instanceof b44) && ((b44) childAt).getSpan() != null) {
                                imageReceiver.q0(0);
                            } else {
                                if ((childAt instanceof vkb) && (((vkb) childAt).b instanceof em)) {
                                    imageReceiver.q0(0);
                                }
                                i = -1;
                            }
                        }
                        if (i != -1) {
                            this.a = x;
                            this.b = y;
                            this.h = childAt;
                            ft6 ft6Var = new ft6(this, mc9Var, i, stbVar, (byte) 18);
                            this.j = ft6Var;
                            pl.f3(ft6Var, 200L);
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

    public final boolean i(android.view.MotionEvent r17, defpackage.mc9 r18, java.lang.Object r19, defpackage.ny2 r20, defpackage.stb r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.py2.i(android.view.MotionEvent, mc9, java.lang.Object, ny2, stb):boolean");
    }

    public final void j(org.telegram.tgnet.TLRPC.Document r38, defpackage.wca r39, java.lang.String r40, java.lang.String r41, org.telegram.tgnet.TLRPC.BotInlineResult r42, int r43, boolean r44, java.lang.Object r45, defpackage.stb r46, int r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.py2.j(org.telegram.tgnet.TLRPC$Document, wca, java.lang.String, java.lang.String, org.telegram.tgnet.TLRPC$BotInlineResult, int, boolean, java.lang.Object, stb, int):void");
    }

    public final void k() {
        ft6 ft6Var = this.j;
        if (ft6Var != null) {
            pl.r(ft6Var);
            this.j = null;
        }
        View view = this.h;
        if (view != null) {
            if (view instanceof r8b) {
                ((r8b) view).setScaled(false);
            } else if (view instanceof o8b) {
                ((o8b) view).setScaled(false);
            } else if (view instanceof ty2) {
                ((ty2) view).setScaled(false);
            }
            this.h = null;
        }
    }

    public final void l(ny2 ny2Var) {
        this.l = ny2Var;
        if (ny2Var != null) {
            this.m = ny2Var.i();
            this.n = this.l.n();
        }
    }

    public final void m(Activity activity) {
        int i = ygc.t0;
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
        this.J = activity.getResources().getDrawable(2131232594);
        this.y = new hd((byte) 16, activity, this);
        zoc zocVar = new zoc(this.y);
        hd hdVar = this.y;
        jm0 jm0Var = this.t;
        jm0Var.h = zocVar;
        jm0Var.i = hdVar;
        jm0Var.g = new be9(0, false);
        this.y.setFocusable(true);
        this.y.setFocusableInTouchMode(true);
        this.y.setSystemUiVisibility(1792);
        hd hdVar2 = this.y;
        by2 by2Var = new by2(this);
        WeakHashMap weakHashMap = knc.a;
        cnc.i(hdVar2, by2Var);
        fu fuVar = new fu(this, activity);
        this.z = fuVar;
        fuVar.setFocusable(false);
        this.y.addView(this.z, sye.e(-1, -1, 51));
        this.z.setOnTouchListener(new a7(this, (byte) 3));
        ah7.s1(this.r);
        this.I = ah7.d1().getInt("kbd_height", pl.M(200.0f));
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.x = layoutParams;
        layoutParams.height = -1;
        layoutParams.format = -3;
        layoutParams.width = -1;
        layoutParams.gravity = 48;
        layoutParams.type = 99;
        layoutParams.flags = -2147286784;
        pl.m(layoutParams);
        imageReceiver.S0 = true;
        imageReceiver.K0 = true;
        imageReceiver.p0(this.z);
        imageReceiver2.S0 = true;
        imageReceiver2.K0 = true;
        imageReceiver2.p0(this.z);
    }

    public final boolean n(View view) {
        if (!(view instanceof r8b)) {
            return false;
        }
        Activity X = pl.X(view.getContext());
        if (X == null) {
            return true;
        }
        m(X);
        r8b r8bVar = (r8b) view;
        View view2 = this.h;
        if (view2 instanceof r8b) {
            ((r8b) view2).setScaled(false);
        } else if (view2 instanceof o8b) {
            ((o8b) view2).setScaled(false);
        } else if (view2 instanceof ty2) {
            ((ty2) view2).setScaled(false);
        }
        this.h = r8bVar;
        TLRPC.Document sticker = r8bVar.getSticker();
        wca stickerPath = r8bVar.getStickerPath();
        String str = null;
        String V = u87.V(r8bVar.getSticker(), null, Integer.valueOf(this.r));
        ny2 ny2Var = this.l;
        if (ny2Var != null) {
            str = ny2Var.D(false);
        }
        j(sticker, stickerPath, V, str, null, 0, r8bVar.E, r8bVar.getParentObject(), this.c0, 0);
        ly2 ly2Var = this.U;
        pl.r(ly2Var);
        pl.f3(ly2Var, 16L);
        r8bVar.setScaled(true);
        return true;
    }
}
