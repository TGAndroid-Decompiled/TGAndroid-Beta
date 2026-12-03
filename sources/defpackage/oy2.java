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
public final class oy2 {
    public static TextPaint f0;
    public static volatile oy2 g0;
    public final ImageReceiver A;
    public final ImageReceiver B;
    public o28 C;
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
    public sp8 O;
    public b31 P;
    public FrameLayout Q;
    public boolean R;
    public boolean S;
    public TLRPC.TL_messages_stickerSet T;
    public final ky2 U;
    public int V;
    public TLRPC.Document W;
    public vca X;
    public String Y;
    public TLRPC.BotInlineResult Z;
    public int a;
    public TLRPC.InputStickerSet a0;
    public int b;
    public Object b0;
    public float c;
    public rtb c0;
    public float d;
    public VibrationEffect d0;
    public boolean e0;
    public float f;
    public float g;
    public View h;
    public boolean i;
    public dt6 j;
    public m8 k;
    public my2 l;
    public boolean m;
    public boolean n;
    public ArrayList o;
    public boolean p;
    public int r;
    public final w25 s;
    public final im0 t;
    public final ColorDrawable u;
    public Bitmap v;
    public Activity w;
    public WindowManager.LayoutParams x;
    public gd y;
    public eu z;
    public float e = 0.0f;
    public eu5 q = eu5.e;

    public oy2() {
        w25 w25Var = new w25();
        this.s = w25Var;
        this.t = new im0(w25Var, w25Var, w25Var);
        this.u = new ColorDrawable(1895825408);
        this.A = new ImageReceiver(null);
        this.B = new ImageReceiver(null);
        this.E = false;
        this.I = ol.M(200.0f);
        this.N = new Paint(1);
        this.U = new ky2(this);
    }

    public static oy2 e() {
        oy2 oy2Var;
        oy2 oy2Var2 = g0;
        if (oy2Var2 == null) {
            synchronized (PhotoViewer.class) {
                oy2Var = g0;
                if (oy2Var == null) {
                    oy2Var = new oy2();
                    g0 = oy2Var;
                }
            }
            return oy2Var;
        }
        return oy2Var2;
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
        ab9 ab9Var;
        String str2;
        ab9 ab9Var2;
        e eVar;
        my2 my2Var = this.l;
        if (my2Var != null) {
            TLRPC.TL_messageMediaPoll d = my2Var.d();
            TLRPC.PollAnswer g = this.l.g();
            if (d != null && d.poll != null && g != null) {
                TLRPC.PollAnswerVoters E1 = s87.E1(d, g.option);
                if (E1 != null && E1.voters > 0 && s87.A(d)) {
                    z = true;
                } else {
                    z = false;
                }
                if (!s87.V4(d) && !d.poll.closed && !this.l.c()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!z2 && s87.D(d)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z) {
                    ab9 ab9Var3 = new ab9(this.r, this.c0, actionBarPopupWindow$ActionBarPopupWindowLayout.getContext());
                    by5 by5Var = new by5(actionBarPopupWindow$ActionBarPopupWindowLayout, this.c0);
                    View view = by5Var.G;
                    int b = actionBarPopupWindow$ActionBarPopupWindowLayout.b(view);
                    int i3 = wtb.E8;
                    by5Var.W(wtb.p1(0.06f, wtb.v0(i3, this.c0)));
                    lm0 k = h0e.k(this.c0);
                    if (view != null) {
                        ab9Var = ab9Var3;
                        str2 = null;
                        gm0 c = this.t.c(view, null, true);
                        c.q(k);
                        view.setBackground(c);
                    } else {
                        ab9Var = ab9Var3;
                        str2 = null;
                    }
                    by5Var.b(2131231246, of6.M0(2131753741, str2), new cy2(actionBarPopupWindow$ActionBarPopupWindowLayout, (byte) 0), false);
                    by5Var.k();
                    s87 x = this.l.x();
                    Activity activity = this.w;
                    if ((activity instanceof LaunchActivity) && x != null) {
                        LaunchActivity launchActivity = (LaunchActivity) activity;
                        if (launchActivity.N() != null && launchActivity.N().getLastFragment() != null) {
                            eVar = launchActivity.N().getLastFragment();
                        } else {
                            eVar = null;
                        }
                        if (eVar != null) {
                            pfc a = ab9Var.a(eVar, s87.B0(x.k), x.e1(), g.option, E1.voters, new ty1(this, eVar, (byte) 11));
                            ab9Var2 = ab9Var;
                            by5Var.q(a);
                            ab9Var2.setText(of6.G(E1.voters, "PollVotesCount", new Object[0]));
                            ab9Var2.a.d(E1.recent_voters, false);
                            ab9Var2.setLayoutParams(sye.o(-1, 48));
                            int i4 = wtb.I5;
                            eg0 Y = wtb.Y(wtb.v0(i4, this.c0), 12, 0);
                            qub M = uub.M(i4);
                            rtb rtbVar = this.c0;
                            ab9Var2.setBackground(Y);
                            uub.j(ab9Var2, Y, null, M, rtbVar);
                            ab9Var2.setOnClickListener(new w0(actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 5));
                            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(ab9Var2);
                            View j8Var = new j8(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext(), this.c0);
                            j8Var.setTag(2131296439, 1);
                            f = 0.06f;
                            uub.i(j8Var, uub.K(0.06f, i3), this.c0);
                            i = -1;
                            j8Var.setLayoutParams(sye.o(-1, 8));
                            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(j8Var);
                        }
                    }
                    ab9Var2 = ab9Var;
                    ab9Var2.setText(of6.G(E1.voters, "PollVotesCount", new Object[0]));
                    ab9Var2.a.d(E1.recent_voters, false);
                    ab9Var2.setLayoutParams(sye.o(-1, 48));
                    int i42 = wtb.I5;
                    eg0 Y2 = wtb.Y(wtb.v0(i42, this.c0), 12, 0);
                    qub M2 = uub.M(i42);
                    rtb rtbVar2 = this.c0;
                    ab9Var2.setBackground(Y2);
                    uub.j(ab9Var2, Y2, null, M2, rtbVar2);
                    ab9Var2.setOnClickListener(new w0(actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 5));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(ab9Var2);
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
                    r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232365, of6.M0(2131746870, null), false, this.c0).setOnClickListener(new by2(this, (byte) 2));
                } else {
                    f2 = f;
                    i2 = i;
                    str = null;
                }
                if (z3) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                    r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232422, of6.M0(2131743465, str), false, this.c0).setOnClickListener(new by2(this, (byte) 3));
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
            ol.r(this.U);
            this.F = 1.0f;
            this.H = System.currentTimeMillis();
            this.z.invalidate();
            this.W = null;
            this.a0 = null;
            this.Y = null;
            this.l = null;
            this.E = false;
            ol.e3(new zx2(this, (byte) 0), 200L);
            sp8 sp8Var = this.O;
            if (sp8Var != null) {
                sp8Var.animate().alpha(0.0f).translationY(ol.M(56.0f)).setDuration(150L).setInterpolator(j63.f).start();
            }
            FrameLayout frameLayout = this.Q;
            if (frameLayout != null) {
                frameLayout.animate().alpha(0.0f).setDuration(150L).scaleX(0.6f).scaleY(0.6f).setInterpolator(j63.f).start();
            }
            ds7.e().k(ds7.k1, 8);
        }
    }

    public final void c() {
        d73 reactionsWindow;
        b31 b31Var = this.P;
        if (b31Var != null && (reactionsWindow = b31Var.getReactionsWindow()) != null && !reactionsWindow.r) {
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
            np8.t(actionBarPopupWindow$ActionBarPopupWindowLayout.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).translationY(ol.M(-12.0f)), j63.h, 320L);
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
        w25 w25Var = this.s;
        w25Var.a(bitmap2);
        rl0.d(w25Var, this.y);
        this.t.d();
        this.e0 = false;
        eu euVar = this.z;
        if (euVar != null) {
            euVar.invalidate();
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
                vz9.d(new ba2(this, (byte) 11));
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
            eu5 eu5Var = this.q;
            int i4 = eu5Var.d;
            int i5 = eu5Var.b;
            int i6 = i4 + i5;
            if (this.V == 1) {
                i = Math.min(this.z.getWidth(), this.z.getHeight() - i6) - ol.M(40.0f);
            } else {
                boolean z3 = this.S;
                eu euVar = this.z;
                if (z3) {
                    min = Math.min(euVar.getWidth(), this.z.getHeight() - i6) - ol.O(40.0f);
                } else {
                    min = Math.min(euVar.getWidth(), this.z.getHeight() - i6) / 1.8f;
                }
                i = (int) min;
            }
            int i7 = (i / 2) + i5;
            if (this.G != null) {
                i2 = ol.M(40.0f);
            } else {
                i2 = 0;
            }
            float max = Math.max(i7 + i2, ((this.z.getHeight() - i6) - this.I) / 2);
            if (this.S) {
                max += ol.M(40.0f);
            }
            canvas.translate(this.z.getWidth() / 2, this.e + max);
            int i8 = (int) (i * ((this.F * 0.8f) / 0.8f));
            if (this.V == 3) {
                canvas.translate(0.0f, ol.M(70.0f));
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
                RectF rectF = ol.P;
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
                int M = (int) (imageReceiver.Q0.top - ol.M(((this.d / ol.M(60.0f)) * 6.0f) + 17.0f));
                this.J.setAlpha((int) ((1.0f - this.g) * 255.0f));
                this.J.setBounds((-intrinsicWidth) / 2, (-intrinsicHeight) + M, intrinsicWidth / 2, M);
                this.J.draw(canvas);
            }
            if (this.G != null) {
                if (this.S) {
                    canvas.translate((-staticLayout.getWidth()) / 2.0f, ((-imageReceiver2.O0) / 2.0f) - ol.M(30.0f));
                } else {
                    canvas.translate((-staticLayout.getWidth()) / 2.0f, ((-imageReceiver.O0) / 2.0f) - ol.M(30.0f));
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
                    ol.L3(this.w);
                    ol.d3(new zx2(this, (byte) 1));
                    Bitmap bitmap = this.v;
                    if (bitmap != null) {
                        bitmap.recycle();
                        this.v = null;
                    }
                    ol.U3(this.O, false, 1.0f, true, false);
                    this.M = 0.0f;
                    try {
                        if (this.y.getParent() != null) {
                            ((WindowManager) this.w.getSystemService("window")).removeView(this.y);
                        }
                    } catch (Exception e) {
                        ue4.g(e, true);
                    }
                }
            }
        }
    }

    public final boolean h(MotionEvent motionEvent, lc9 lc9Var, my2 my2Var, rtb rtbVar) {
        int i;
        this.l = my2Var;
        if (my2Var != null) {
            this.m = my2Var.i();
            this.n = this.l.n();
        }
        my2 my2Var2 = this.l;
        if ((my2Var2 == null || my2Var2.h()) && motionEvent.getAction() == 0) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            int childCount = lc9Var.getChildCount();
            int i2 = 0;
            while (true) {
                if (i2 < childCount) {
                    View childAt = lc9Var.getChildAt(i2);
                    if (childAt == null) {
                        break;
                    }
                    int top = childAt.getTop();
                    int bottom = childAt.getBottom();
                    int left = childAt.getLeft();
                    int right = childAt.getRight();
                    if (top <= y && bottom >= y && left <= x && right >= x) {
                        boolean z = childAt instanceof q8b;
                        ImageReceiver imageReceiver = this.A;
                        if (z) {
                            if (((q8b) childAt).a.E()) {
                                imageReceiver.q0(0);
                                i = 0;
                            }
                            i = -1;
                        } else if (childAt instanceof n8b) {
                            if (((n8b) childAt).a.getImageReceiver().n() != null) {
                                imageReceiver.q0(0);
                                i = 0;
                            }
                            i = -1;
                        } else {
                            i = 2;
                            if (childAt instanceof sy2) {
                                sy2 sy2Var = (sy2) childAt;
                                if (sy2Var.a.n() != null) {
                                    byte b = sy2Var.Q;
                                    if (b == 6) {
                                        imageReceiver.q0(0);
                                        i = 0;
                                    } else if (b == 2 && sy2Var.w) {
                                        imageReceiver.q0(ol.M(6.0f));
                                        i = 1;
                                    }
                                }
                                i = -1;
                            } else if (childAt instanceof h04) {
                                imageReceiver.q0(0);
                            } else if ((childAt instanceof a44) && ((a44) childAt).getSpan() != null) {
                                imageReceiver.q0(0);
                            } else {
                                if ((childAt instanceof ukb) && (((ukb) childAt).b instanceof dm)) {
                                    imageReceiver.q0(0);
                                }
                                i = -1;
                            }
                        }
                        if (i != -1) {
                            this.a = x;
                            this.b = y;
                            this.h = childAt;
                            dt6 dt6Var = new dt6(this, lc9Var, i, rtbVar, (byte) 18);
                            this.j = dt6Var;
                            ol.e3(dt6Var, 200L);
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

    public final boolean i(android.view.MotionEvent r17, defpackage.lc9 r18, java.lang.Object r19, defpackage.my2 r20, defpackage.rtb r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oy2.i(android.view.MotionEvent, lc9, java.lang.Object, my2, rtb):boolean");
    }

    public final void j(org.telegram.tgnet.TLRPC.Document r38, defpackage.vca r39, java.lang.String r40, java.lang.String r41, org.telegram.tgnet.TLRPC.BotInlineResult r42, int r43, boolean r44, java.lang.Object r45, defpackage.rtb r46, int r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oy2.j(org.telegram.tgnet.TLRPC$Document, vca, java.lang.String, java.lang.String, org.telegram.tgnet.TLRPC$BotInlineResult, int, boolean, java.lang.Object, rtb, int):void");
    }

    public final void k() {
        dt6 dt6Var = this.j;
        if (dt6Var != null) {
            ol.r(dt6Var);
            this.j = null;
        }
        View view = this.h;
        if (view != null) {
            if (view instanceof q8b) {
                ((q8b) view).setScaled(false);
            } else if (view instanceof n8b) {
                ((n8b) view).setScaled(false);
            } else if (view instanceof sy2) {
                ((sy2) view).setScaled(false);
            }
            this.h = null;
        }
    }

    public final void l(my2 my2Var) {
        this.l = my2Var;
        if (my2Var != null) {
            this.m = my2Var.i();
            this.n = this.l.n();
        }
    }

    public final void m(Activity activity) {
        int i = xgc.t0;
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
        this.y = new gd((byte) 16, activity, this);
        yoc yocVar = new yoc(this.y);
        gd gdVar = this.y;
        im0 im0Var = this.t;
        im0Var.h = yocVar;
        im0Var.i = gdVar;
        im0Var.g = new ae9(0, false);
        this.y.setFocusable(true);
        this.y.setFocusableInTouchMode(true);
        this.y.setSystemUiVisibility(1792);
        gd gdVar2 = this.y;
        ay2 ay2Var = new ay2(this);
        WeakHashMap weakHashMap = jnc.a;
        bnc.i(gdVar2, ay2Var);
        eu euVar = new eu(this, activity);
        this.z = euVar;
        euVar.setFocusable(false);
        this.y.addView(this.z, sye.e(-1, -1, 51));
        this.z.setOnTouchListener(new a7(this, (byte) 3));
        yg7.s1(this.r);
        this.I = yg7.d1().getInt("kbd_height", ol.M(200.0f));
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.x = layoutParams;
        layoutParams.height = -1;
        layoutParams.format = -3;
        layoutParams.width = -1;
        layoutParams.gravity = 48;
        layoutParams.type = 99;
        layoutParams.flags = -2147286784;
        ol.m(layoutParams);
        imageReceiver.S0 = true;
        imageReceiver.K0 = true;
        imageReceiver.p0(this.z);
        imageReceiver2.S0 = true;
        imageReceiver2.K0 = true;
        imageReceiver2.p0(this.z);
    }

    public final boolean n(View view) {
        if (!(view instanceof q8b)) {
            return false;
        }
        Activity X = ol.X(view.getContext());
        if (X == null) {
            return true;
        }
        m(X);
        q8b q8bVar = (q8b) view;
        View view2 = this.h;
        if (view2 instanceof q8b) {
            ((q8b) view2).setScaled(false);
        } else if (view2 instanceof n8b) {
            ((n8b) view2).setScaled(false);
        } else if (view2 instanceof sy2) {
            ((sy2) view2).setScaled(false);
        }
        this.h = q8bVar;
        TLRPC.Document sticker = q8bVar.getSticker();
        vca stickerPath = q8bVar.getStickerPath();
        String str = null;
        String V = s87.V(q8bVar.getSticker(), null, Integer.valueOf(this.r));
        my2 my2Var = this.l;
        if (my2Var != null) {
            str = my2Var.D(false);
        }
        j(sticker, stickerPath, V, str, null, 0, q8bVar.E, q8bVar.getParentObject(), this.c0, 0);
        ky2 ky2Var = this.U;
        ol.r(ky2Var);
        ol.e3(ky2Var, 16L);
        q8bVar.setScaled(true);
        return true;
    }
}
