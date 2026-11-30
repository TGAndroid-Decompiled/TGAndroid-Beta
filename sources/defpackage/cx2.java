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
public final class cx2 {
    public static TextPaint f0;
    public static volatile cx2 g0;
    public final ImageReceiver A;
    public final ImageReceiver B;
    public u08 C;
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
    public yn8 O;
    public e21 P;
    public FrameLayout Q;
    public boolean R;
    public boolean S;
    public TLRPC.TL_messages_stickerSet T;
    public final yw2 U;
    public int V;
    public TLRPC.Document W;
    public dba X;
    public String Y;
    public TLRPC.BotInlineResult Z;
    public int a;
    public TLRPC.InputStickerSet a0;
    public int b;
    public Object b0;
    public float c;
    public trb c0;
    public float d;
    public VibrationEffect d0;
    public boolean e0;
    public float f;
    public float g;
    public View h;
    public boolean i;
    public nr6 j;
    public m8 k;
    public ax2 l;
    public boolean m;
    public boolean n;
    public ArrayList o;
    public boolean p;
    public int r;
    public final f15 s;
    public final ll0 t;
    public final ColorDrawable u;
    public Bitmap v;
    public Activity w;
    public WindowManager.LayoutParams x;
    public zc y;
    public st z;
    public float e = 0.0f;
    public os5 q = os5.e;

    public cx2() {
        f15 f15Var = new f15();
        this.s = f15Var;
        this.t = new ll0(f15Var, f15Var, f15Var);
        this.u = new ColorDrawable(1895825408);
        this.A = new ImageReceiver(null);
        this.B = new ImageReceiver(null);
        this.E = false;
        this.I = hl.M(200.0f);
        this.N = new Paint(1);
        this.U = new yw2(this);
    }

    public static cx2 e() {
        cx2 cx2Var;
        cx2 cx2Var2 = g0;
        if (cx2Var2 == null) {
            synchronized (PhotoViewer.class) {
                cx2Var = g0;
                if (cx2Var == null) {
                    cx2Var = new cx2();
                    g0 = cx2Var;
                }
            }
            return cx2Var;
        }
        return cx2Var2;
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
        f99 f99Var;
        String str2;
        f99 f99Var2;
        e eVar;
        ax2 ax2Var = this.l;
        if (ax2Var != null) {
            TLRPC.TL_messageMediaPoll d = ax2Var.d();
            TLRPC.PollAnswer g = this.l.g();
            if (d != null && d.poll != null && g != null) {
                TLRPC.PollAnswerVoters E1 = a77.E1(d, g.option);
                if (E1 != null && E1.voters > 0 && a77.A(d)) {
                    z = true;
                } else {
                    z = false;
                }
                if (!a77.V4(d) && !d.poll.closed && !this.l.c()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!z2 && a77.D(d)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z) {
                    f99 f99Var3 = new f99(this.r, this.c0, actionBarPopupWindow$ActionBarPopupWindowLayout.getContext());
                    jw5 jw5Var = new jw5(actionBarPopupWindow$ActionBarPopupWindowLayout, this.c0);
                    View view = jw5Var.G;
                    int b = actionBarPopupWindow$ActionBarPopupWindowLayout.b(view);
                    int i3 = xrb.E8;
                    jw5Var.W(xrb.p1(0.06f, xrb.v0(i3, this.c0)));
                    ol0 k = cyd.k(this.c0);
                    if (view != null) {
                        f99Var = f99Var3;
                        str2 = null;
                        jl0 c = this.t.c(view, null, true);
                        c.q(k);
                        view.setBackground(c);
                    } else {
                        f99Var = f99Var3;
                        str2 = null;
                    }
                    jw5Var.b(2131231246, xd6.M0(2131753741, str2), new qw2(actionBarPopupWindow$ActionBarPopupWindowLayout, (byte) 0), false);
                    jw5Var.k();
                    a77 x = this.l.x();
                    Activity activity = this.w;
                    if ((activity instanceof LaunchActivity) && x != null) {
                        LaunchActivity launchActivity = (LaunchActivity) activity;
                        if (launchActivity.N() != null && launchActivity.N().getLastFragment() != null) {
                            eVar = launchActivity.N().getLastFragment();
                        } else {
                            eVar = null;
                        }
                        if (eVar != null) {
                            odc a = f99Var.a(eVar, a77.B0(x.k), x.e1(), g.option, E1.voters, new ux1(this, eVar, (byte) 11));
                            f99Var2 = f99Var;
                            jw5Var.q(a);
                            f99Var2.setText(xd6.G(E1.voters, "PollVotesCount", new Object[0]));
                            f99Var2.a.d(E1.recent_voters, false);
                            f99Var2.setLayoutParams(rwe.o(-1, 48));
                            int i4 = xrb.I5;
                            hf0 Y = xrb.Y(xrb.v0(i4, this.c0), 12, 0);
                            rsb M = vsb.M(i4);
                            trb trbVar = this.c0;
                            f99Var2.setBackground(Y);
                            vsb.j(f99Var2, Y, null, M, trbVar);
                            f99Var2.setOnClickListener(new w0(actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 5));
                            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(f99Var2);
                            View j8Var = new j8(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext(), this.c0);
                            j8Var.setTag(2131296439, 1);
                            f = 0.06f;
                            vsb.i(j8Var, vsb.K(0.06f, i3), this.c0);
                            i = -1;
                            j8Var.setLayoutParams(rwe.o(-1, 8));
                            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(j8Var);
                        }
                    }
                    f99Var2 = f99Var;
                    f99Var2.setText(xd6.G(E1.voters, "PollVotesCount", new Object[0]));
                    f99Var2.a.d(E1.recent_voters, false);
                    f99Var2.setLayoutParams(rwe.o(-1, 48));
                    int i42 = xrb.I5;
                    hf0 Y2 = xrb.Y(xrb.v0(i42, this.c0), 12, 0);
                    rsb M2 = vsb.M(i42);
                    trb trbVar2 = this.c0;
                    f99Var2.setBackground(Y2);
                    vsb.j(f99Var2, Y2, null, M2, trbVar2);
                    f99Var2.setOnClickListener(new w0(actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 5));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(f99Var2);
                    View j8Var2 = new j8(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext(), this.c0);
                    j8Var2.setTag(2131296439, 1);
                    f = 0.06f;
                    vsb.i(j8Var2, vsb.K(0.06f, i3), this.c0);
                    i = -1;
                    j8Var2.setLayoutParams(rwe.o(-1, 8));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(j8Var2);
                } else {
                    f = 0.06f;
                    i = -1;
                }
                if (z2) {
                    i2 = i;
                    str = null;
                    f2 = f;
                    r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232365, xd6.M0(2131746875, null), false, this.c0).setOnClickListener(new pw2(this, (byte) 2));
                } else {
                    f2 = f;
                    i2 = i;
                    str = null;
                }
                if (z3) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                    r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232422, xd6.M0(2131743471, str), false, this.c0).setOnClickListener(new pw2(this, (byte) 3));
                } else {
                    actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                }
                if (!z && (z2 || z3)) {
                    View j8Var3 = new j8(actionBarPopupWindow$ActionBarPopupWindowLayout2.getContext(), this.c0);
                    j8Var3.setTag(2131296439, 1);
                    vsb.i(j8Var3, vsb.K(f2, xrb.E8), this.c0);
                    j8Var3.setLayoutParams(rwe.o(i2, 8));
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
            hl.r(this.U);
            this.F = 1.0f;
            this.H = System.currentTimeMillis();
            this.z.invalidate();
            this.W = null;
            this.a0 = null;
            this.Y = null;
            this.l = null;
            this.E = false;
            hl.e3(new nw2(this, (byte) 0), 200L);
            yn8 yn8Var = this.O;
            if (yn8Var != null) {
                yn8Var.animate().alpha(0.0f).translationY(hl.M(56.0f)).setDuration(150L).setInterpolator(v43.f).start();
            }
            FrameLayout frameLayout = this.Q;
            if (frameLayout != null) {
                frameLayout.animate().alpha(0.0f).setDuration(150L).scaleX(0.6f).scaleY(0.6f).setInterpolator(v43.f).start();
            }
            lq7.e().k(lq7.k1, 8);
        }
    }

    public final void c() {
        p53 reactionsWindow;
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
            tn8.t(actionBarPopupWindow$ActionBarPopupWindowLayout.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).translationY(hl.M(-12.0f)), v43.h, 320L);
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
        f15 f15Var = this.s;
        f15Var.a(bitmap2);
        uk0.c(f15Var, this.y);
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
                dy9.d(new u82(this, (byte) 11));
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
                        canvas.drawColor(xrb.p1(this.M, xrb.v0(xrb.a7, this.c0)));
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
            os5 os5Var = this.q;
            int i4 = os5Var.d;
            int i5 = os5Var.b;
            int i6 = i4 + i5;
            if (this.V == 1) {
                i = Math.min(this.z.getWidth(), this.z.getHeight() - i6) - hl.M(40.0f);
            } else {
                boolean z3 = this.S;
                st stVar = this.z;
                if (z3) {
                    min = Math.min(stVar.getWidth(), this.z.getHeight() - i6) - hl.O(40.0f);
                } else {
                    min = Math.min(stVar.getWidth(), this.z.getHeight() - i6) / 1.8f;
                }
                i = (int) min;
            }
            int i7 = (i / 2) + i5;
            if (this.G != null) {
                i2 = hl.M(40.0f);
            } else {
                i2 = 0;
            }
            float max = Math.max(i7 + i2, ((this.z.getHeight() - i6) - this.I) / 2);
            if (this.S) {
                max += hl.M(40.0f);
            }
            canvas.translate(this.z.getWidth() / 2, this.e + max);
            int i8 = (int) (i * ((this.F * 0.8f) / 0.8f));
            if (this.V == 3) {
                canvas.translate(0.0f, hl.M(70.0f));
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
                RectF rectF = hl.P;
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
                int M = (int) (imageReceiver.Q0.top - hl.M(((this.d / hl.M(60.0f)) * 6.0f) + 17.0f));
                this.J.setAlpha((int) ((1.0f - this.g) * 255.0f));
                this.J.setBounds((-intrinsicWidth) / 2, (-intrinsicHeight) + M, intrinsicWidth / 2, M);
                this.J.draw(canvas);
            }
            if (this.G != null) {
                if (this.S) {
                    canvas.translate((-staticLayout.getWidth()) / 2.0f, ((-imageReceiver2.O0) / 2.0f) - hl.M(30.0f));
                } else {
                    canvas.translate((-staticLayout.getWidth()) / 2.0f, ((-imageReceiver.O0) / 2.0f) - hl.M(30.0f));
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
                    hl.L3(this.w);
                    hl.d3(new nw2(this, (byte) 1));
                    Bitmap bitmap = this.v;
                    if (bitmap != null) {
                        bitmap.recycle();
                        this.v = null;
                    }
                    hl.U3(this.O, false, 1.0f, true, false);
                    this.M = 0.0f;
                    try {
                        if (this.y.getParent() != null) {
                            ((WindowManager) this.w.getSystemService("window")).removeView(this.y);
                        }
                    } catch (Exception e) {
                        ed4.g(e, true);
                    }
                }
            }
        }
    }

    public final boolean h(MotionEvent motionEvent, ra9 ra9Var, ax2 ax2Var, trb trbVar) {
        int i;
        this.l = ax2Var;
        if (ax2Var != null) {
            this.m = ax2Var.i();
            this.n = this.l.n();
        }
        ax2 ax2Var2 = this.l;
        if ((ax2Var2 == null || ax2Var2.h()) && motionEvent.getAction() == 0) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            int childCount = ra9Var.getChildCount();
            int i2 = 0;
            while (true) {
                if (i2 < childCount) {
                    View childAt = ra9Var.getChildAt(i2);
                    if (childAt == null) {
                        break;
                    }
                    int top = childAt.getTop();
                    int bottom = childAt.getBottom();
                    int left = childAt.getLeft();
                    int right = childAt.getRight();
                    if (top <= y && bottom >= y && left <= x && right >= x) {
                        boolean z = childAt instanceof s6b;
                        ImageReceiver imageReceiver = this.A;
                        if (z) {
                            if (((s6b) childAt).a.E()) {
                                imageReceiver.q0(0);
                                i = 0;
                            }
                            i = -1;
                        } else if (childAt instanceof p6b) {
                            if (((p6b) childAt).a.getImageReceiver().n() != null) {
                                imageReceiver.q0(0);
                                i = 0;
                            }
                            i = -1;
                        } else {
                            i = 2;
                            if (childAt instanceof gx2) {
                                gx2 gx2Var = (gx2) childAt;
                                if (gx2Var.a.n() != null) {
                                    byte b = gx2Var.Q;
                                    if (b == 6) {
                                        imageReceiver.q0(0);
                                        i = 0;
                                    } else if (b == 2 && gx2Var.w) {
                                        imageReceiver.q0(hl.M(6.0f));
                                        i = 1;
                                    }
                                }
                                i = -1;
                            } else if (childAt instanceof qy3) {
                                imageReceiver.q0(0);
                            } else if ((childAt instanceof j24) && ((j24) childAt).getSpan() != null) {
                                imageReceiver.q0(0);
                            } else {
                                if ((childAt instanceof wib) && (((wib) childAt).b instanceof wl)) {
                                    imageReceiver.q0(0);
                                }
                                i = -1;
                            }
                        }
                        if (i != -1) {
                            this.a = x;
                            this.b = y;
                            this.h = childAt;
                            nr6 nr6Var = new nr6(this, ra9Var, i, trbVar, (byte) 18);
                            this.j = nr6Var;
                            hl.e3(nr6Var, 200L);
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

    public final boolean i(android.view.MotionEvent r17, defpackage.ra9 r18, java.lang.Object r19, defpackage.ax2 r20, defpackage.trb r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cx2.i(android.view.MotionEvent, ra9, java.lang.Object, ax2, trb):boolean");
    }

    public final void j(org.telegram.tgnet.TLRPC.Document r38, defpackage.dba r39, java.lang.String r40, java.lang.String r41, org.telegram.tgnet.TLRPC.BotInlineResult r42, int r43, boolean r44, java.lang.Object r45, defpackage.trb r46, int r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cx2.j(org.telegram.tgnet.TLRPC$Document, dba, java.lang.String, java.lang.String, org.telegram.tgnet.TLRPC$BotInlineResult, int, boolean, java.lang.Object, trb, int):void");
    }

    public final void k() {
        nr6 nr6Var = this.j;
        if (nr6Var != null) {
            hl.r(nr6Var);
            this.j = null;
        }
        View view = this.h;
        if (view != null) {
            if (view instanceof s6b) {
                ((s6b) view).setScaled(false);
            } else if (view instanceof p6b) {
                ((p6b) view).setScaled(false);
            } else if (view instanceof gx2) {
                ((gx2) view).setScaled(false);
            }
            this.h = null;
        }
    }

    public final void l(ax2 ax2Var) {
        this.l = ax2Var;
        if (ax2Var != null) {
            this.m = ax2Var.i();
            this.n = this.l.n();
        }
    }

    public final void m(Activity activity) {
        int i = wec.t0;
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
        this.y = new zc((byte) 16, activity, this);
        xmc xmcVar = new xmc(this.y);
        zc zcVar = this.y;
        ll0 ll0Var = this.t;
        ll0Var.h = xmcVar;
        ll0Var.i = zcVar;
        ll0Var.g = new gc9(0, false);
        this.y.setFocusable(true);
        this.y.setFocusableInTouchMode(true);
        this.y.setSystemUiVisibility(1792);
        zc zcVar2 = this.y;
        ow2 ow2Var = new ow2(this);
        WeakHashMap weakHashMap = hlc.a;
        zkc.i(zcVar2, ow2Var);
        st stVar = new st(this, activity);
        this.z = stVar;
        stVar.setFocusable(false);
        this.y.addView(this.z, rwe.e(-1, -1, 51));
        this.z.setOnTouchListener(new a7(this, (byte) 3));
        ef7.s1(this.r);
        this.I = ef7.d1().getInt("kbd_height", hl.M(200.0f));
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.x = layoutParams;
        layoutParams.height = -1;
        layoutParams.format = -3;
        layoutParams.width = -1;
        layoutParams.gravity = 48;
        layoutParams.type = 99;
        layoutParams.flags = -2147286784;
        hl.m(layoutParams);
        imageReceiver.S0 = true;
        imageReceiver.K0 = true;
        imageReceiver.p0(this.z);
        imageReceiver2.S0 = true;
        imageReceiver2.K0 = true;
        imageReceiver2.p0(this.z);
    }

    public final boolean n(View view) {
        if (!(view instanceof s6b)) {
            return false;
        }
        Activity X = hl.X(view.getContext());
        if (X == null) {
            return true;
        }
        m(X);
        s6b s6bVar = (s6b) view;
        View view2 = this.h;
        if (view2 instanceof s6b) {
            ((s6b) view2).setScaled(false);
        } else if (view2 instanceof p6b) {
            ((p6b) view2).setScaled(false);
        } else if (view2 instanceof gx2) {
            ((gx2) view2).setScaled(false);
        }
        this.h = s6bVar;
        TLRPC.Document sticker = s6bVar.getSticker();
        dba stickerPath = s6bVar.getStickerPath();
        String str = null;
        String V = a77.V(s6bVar.getSticker(), null, Integer.valueOf(this.r));
        ax2 ax2Var = this.l;
        if (ax2Var != null) {
            str = ax2Var.E(false);
        }
        j(sticker, stickerPath, V, str, null, 0, s6bVar.E, s6bVar.getParentObject(), this.c0, 0);
        yw2 yw2Var = this.U;
        hl.r(yw2Var);
        hl.e3(yw2Var, 16L);
        s6bVar.setScaled(true);
        return true;
    }
}
