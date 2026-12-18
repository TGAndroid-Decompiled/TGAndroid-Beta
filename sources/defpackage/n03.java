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
public final class n03 {
    public static TextPaint f0;
    public static volatile n03 g0;
    public final ImageReceiver A;
    public final ImageReceiver B;
    public vc8 C;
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
    public c09 O;
    public e41 P;
    public FrameLayout Q;
    public boolean R;
    public boolean S;
    public TLRPC.TL_messages_stickerSet T;
    public final j03 U;
    public int V;
    public TLRPC.Document W;
    public goa X;
    public String Y;
    public TLRPC.BotInlineResult Z;
    public int a;
    public TLRPC.InputStickerSet a0;
    public int b;
    public Object b0;
    public float c;
    public f6c c0;
    public float d;
    public VibrationEffect d0;
    public boolean e0;
    public float f;
    public float g;
    public View h;
    public boolean i;
    public i17 j;
    public o8 k;
    public l03 l;
    public boolean m;
    public boolean n;
    public ArrayList o;
    public boolean p;
    public int r;
    public final x95 s;
    public final jn0 t;
    public final ColorDrawable u;
    public Bitmap v;
    public Activity w;
    public WindowManager.LayoutParams x;
    public ld y;
    public gfa z;
    public float e = 0.0f;
    public u16 q = u16.e;

    public n03() {
        x95 x95Var = new x95();
        this.s = x95Var;
        this.t = new jn0(x95Var, x95Var, x95Var);
        this.u = new ColorDrawable(1895825408);
        this.A = new ImageReceiver(null);
        this.B = new ImageReceiver(null);
        this.E = false;
        this.I = cm.M(200.0f);
        this.N = new Paint(1);
        this.U = new j03(this);
    }

    public static n03 e() {
        n03 n03Var;
        n03 n03Var2 = g0;
        if (n03Var2 == null) {
            synchronized (PhotoViewer.class) {
                n03Var = g0;
                if (n03Var == null) {
                    n03Var = new n03();
                    g0 = n03Var;
                }
            }
            return n03Var;
        }
        return n03Var2;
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
        ql9 ql9Var;
        String str2;
        ql9 ql9Var2;
        e eVar;
        l03 l03Var = this.l;
        if (l03Var != null) {
            TLRPC.TL_messageMediaPoll e = l03Var.e();
            TLRPC.PollAnswer j = this.l.j();
            if (e != null && e.poll != null && j != null) {
                TLRPC.PollAnswerVoters F1 = ug7.F1(e, j.option);
                if (F1 != null && F1.voters > 0 && ug7.A(e)) {
                    z = true;
                } else {
                    z = false;
                }
                if (!ug7.b5(e) && !e.poll.closed && !this.l.d()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!z2 && ug7.D(e)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z) {
                    ql9 ql9Var3 = new ql9(this.r, this.c0, actionBarPopupWindow$ActionBarPopupWindowLayout.getContext());
                    y56 y56Var = new y56(actionBarPopupWindow$ActionBarPopupWindowLayout, this.c0);
                    View view = y56Var.I;
                    int b = actionBarPopupWindow$ActionBarPopupWindowLayout.b(view);
                    int i3 = j6c.y8;
                    y56Var.W(j6c.p1(0.06f, j6c.u0(i3, this.c0)));
                    nn0 k = pfe.k(this.c0);
                    if (view != null) {
                        ql9Var = ql9Var3;
                        str2 = null;
                        hn0 c = this.t.c(view, null, true);
                        c.q(k);
                        view.setBackground(c);
                    } else {
                        ql9Var = ql9Var3;
                        str2 = null;
                    }
                    y56Var.b(2131231248, on6.M0(2131753742, str2), new b03(actionBarPopupWindow$ActionBarPopupWindowLayout, (byte) 0), false);
                    y56Var.k();
                    ug7 B = this.l.B();
                    Activity activity = this.w;
                    if ((activity instanceof LaunchActivity) && B != null) {
                        LaunchActivity launchActivity = (LaunchActivity) activity;
                        if (launchActivity.N() != null && launchActivity.N().getLastFragment() != null) {
                            eVar = launchActivity.N().getLastFragment();
                        } else {
                            eVar = null;
                        }
                        if (eVar != null) {
                            qsc a = ql9Var.a(eVar, ug7.B0(B.k), B.f1(), j.option, F1.voters, new py1(this, eVar, (byte) 12));
                            ql9Var2 = ql9Var;
                            y56Var.q(a);
                            ql9Var2.setText(on6.G(F1.voters, "PollVotesCount", new Object[0]));
                            ql9Var2.a.d(F1.recent_voters, false);
                            ql9Var2.setLayoutParams(zdf.o(-1, 48));
                            int i4 = j6c.C5;
                            w2a V = j6c.V(j6c.u0(i4, this.c0), 12, 0);
                            i7c M = m7c.M(i4);
                            f6c f6cVar = this.c0;
                            ql9Var2.setBackground(V);
                            m7c.j(ql9Var2, V, null, M, f6cVar);
                            ql9Var2.setOnClickListener(new v0(actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 5));
                            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(ql9Var2);
                            View l8Var = new l8(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext(), this.c0);
                            l8Var.setTag(2131296439, 1);
                            f = 0.06f;
                            m7c.i(l8Var, m7c.K(0.06f, i3), this.c0);
                            i = -1;
                            l8Var.setLayoutParams(zdf.o(-1, 8));
                            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(l8Var);
                        }
                    }
                    ql9Var2 = ql9Var;
                    ql9Var2.setText(on6.G(F1.voters, "PollVotesCount", new Object[0]));
                    ql9Var2.a.d(F1.recent_voters, false);
                    ql9Var2.setLayoutParams(zdf.o(-1, 48));
                    int i42 = j6c.C5;
                    w2a V2 = j6c.V(j6c.u0(i42, this.c0), 12, 0);
                    i7c M2 = m7c.M(i42);
                    f6c f6cVar2 = this.c0;
                    ql9Var2.setBackground(V2);
                    m7c.j(ql9Var2, V2, null, M2, f6cVar2);
                    ql9Var2.setOnClickListener(new v0(actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 5));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(ql9Var2);
                    View l8Var2 = new l8(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext(), this.c0);
                    l8Var2.setTag(2131296439, 1);
                    f = 0.06f;
                    m7c.i(l8Var2, m7c.K(0.06f, i3), this.c0);
                    i = -1;
                    l8Var2.setLayoutParams(zdf.o(-1, 8));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(l8Var2);
                } else {
                    f = 0.06f;
                    i = -1;
                }
                if (z2) {
                    i2 = i;
                    str = null;
                    f2 = f;
                    t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232371, on6.M0(2131746762, null), false, this.c0).setOnClickListener(new a03(this, (byte) 2));
                } else {
                    f2 = f;
                    i2 = i;
                    str = null;
                }
                if (z3) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                    t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232428, on6.M0(2131743346, str), false, this.c0).setOnClickListener(new a03(this, (byte) 3));
                } else {
                    actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                }
                if (!z && (z2 || z3)) {
                    View l8Var3 = new l8(actionBarPopupWindow$ActionBarPopupWindowLayout2.getContext(), this.c0);
                    l8Var3.setTag(2131296439, 1);
                    m7c.i(l8Var3, m7c.K(f2, j6c.y8), this.c0);
                    l8Var3.setLayoutParams(zdf.o(i2, 8));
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
            cm.r(this.U);
            this.F = 1.0f;
            this.H = System.currentTimeMillis();
            this.z.invalidate();
            this.W = null;
            this.a0 = null;
            this.Y = null;
            this.l = null;
            this.E = false;
            cm.g3(new yz2(this, (byte) 0), 200L);
            c09 c09Var = this.O;
            if (c09Var != null) {
                c09Var.animate().alpha(0.0f).translationY(cm.M(56.0f)).setDuration(150L).setInterpolator(i83.f).start();
            }
            FrameLayout frameLayout = this.Q;
            if (frameLayout != null) {
                frameLayout.animate().alpha(0.0f).setDuration(150L).scaleX(0.6f).scaleY(0.6f).setInterpolator(i83.f).start();
            }
            v18.e().k(v18.m1, 8);
        }
    }

    public final void c() {
        c93 reactionsWindow;
        e41 e41Var = this.P;
        if (e41Var != null && (reactionsWindow = e41Var.getReactionsWindow()) != null && !reactionsWindow.r) {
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
            wz8.u(actionBarPopupWindow$ActionBarPopupWindowLayout.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).translationY(cm.M(-12.0f)), i83.h, 320L);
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
        x95 x95Var = this.s;
        x95Var.c(bitmap2);
        um0.d(x95Var, this.y);
        this.t.d();
        this.e0 = false;
        gfa gfaVar = this.z;
        if (gfaVar != null) {
            gfaVar.invalidate();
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
                cba.d(new ob2(this, (byte) 11));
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
                        canvas.drawColor(j6c.p1(this.M, j6c.u0(j6c.U6, this.c0)));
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
            u16 u16Var = this.q;
            int i4 = u16Var.d;
            int i5 = u16Var.b;
            int i6 = i4 + i5;
            if (this.V == 1) {
                i = Math.min(this.z.getWidth(), this.z.getHeight() - i6) - cm.M(40.0f);
            } else {
                boolean z3 = this.S;
                gfa gfaVar = this.z;
                if (z3) {
                    min = Math.min(gfaVar.getWidth(), this.z.getHeight() - i6) - cm.O(40.0f);
                } else {
                    min = Math.min(gfaVar.getWidth(), this.z.getHeight() - i6) / 1.8f;
                }
                i = (int) min;
            }
            int i7 = (i / 2) + i5;
            if (this.G != null) {
                i2 = cm.M(40.0f);
            } else {
                i2 = 0;
            }
            float max = Math.max(i7 + i2, ((this.z.getHeight() - i6) - this.I) / 2);
            if (this.S) {
                max += cm.M(40.0f);
            }
            canvas.translate(this.z.getWidth() / 2, this.e + max);
            int i8 = (int) (i * ((this.F * 0.8f) / 0.8f));
            if (this.V == 3) {
                canvas.translate(0.0f, cm.M(70.0f));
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
                RectF rectF = cm.P;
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
                int M = (int) (imageReceiver.T0.top - cm.M(((this.d / cm.M(60.0f)) * 6.0f) + 17.0f));
                this.J.setAlpha((int) ((1.0f - this.g) * 255.0f));
                this.J.setBounds((-intrinsicWidth) / 2, (-intrinsicHeight) + M, intrinsicWidth / 2, M);
                this.J.draw(canvas);
            }
            if (this.G != null) {
                if (this.S) {
                    canvas.translate((-staticLayout.getWidth()) / 2.0f, ((-imageReceiver2.R0) / 2.0f) - cm.M(30.0f));
                } else {
                    canvas.translate((-staticLayout.getWidth()) / 2.0f, ((-imageReceiver.R0) / 2.0f) - cm.M(30.0f));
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
                    cm.N3(this.w);
                    cm.f3(new yz2(this, (byte) 1));
                    Bitmap bitmap = this.v;
                    if (bitmap != null) {
                        bitmap.recycle();
                        this.v = null;
                    }
                    cm.W3(this.O, false, 1.0f, true, false);
                    this.M = 0.0f;
                    try {
                        if (this.y.getParent() != null) {
                            ((WindowManager) this.w.getSystemService("window")).removeView(this.y);
                        }
                    } catch (Exception e) {
                        pj4.g(e, true);
                    }
                }
            }
        }
    }

    public final boolean h(MotionEvent motionEvent, bn9 bn9Var, l03 l03Var, f6c f6cVar) {
        int i;
        this.l = l03Var;
        if (l03Var != null) {
            this.m = l03Var.n();
            this.n = this.l.s();
        }
        l03 l03Var2 = this.l;
        if ((l03Var2 == null || l03Var2.l()) && motionEvent.getAction() == 0) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            int childCount = bn9Var.getChildCount();
            int i2 = 0;
            while (true) {
                if (i2 < childCount) {
                    View childAt = bn9Var.getChildAt(i2);
                    if (childAt == null) {
                        break;
                    }
                    int top = childAt.getTop();
                    int bottom = childAt.getBottom();
                    int left = childAt.getLeft();
                    int right = childAt.getRight();
                    if (top <= y && bottom >= y && left <= x && right >= x) {
                        boolean z = childAt instanceof pkb;
                        ImageReceiver imageReceiver = this.A;
                        if (z) {
                            if (((pkb) childAt).a.D()) {
                                imageReceiver.p0(0);
                                i = 0;
                            }
                            i = -1;
                        } else if (childAt instanceof mkb) {
                            if (((mkb) childAt).a.getImageReceiver().m() != null) {
                                imageReceiver.p0(0);
                                i = 0;
                            }
                            i = -1;
                        } else {
                            i = 2;
                            if (childAt instanceof r03) {
                                r03 r03Var = (r03) childAt;
                                if (r03Var.a.m() != null) {
                                    byte b = r03Var.T;
                                    if (b == 6) {
                                        imageReceiver.p0(0);
                                        i = 0;
                                    } else if (b == 2 && r03Var.w) {
                                        imageReceiver.p0(cm.M(6.0f));
                                        i = 1;
                                    }
                                }
                                i = -1;
                            } else if (childAt instanceof a44) {
                                imageReceiver.p0(0);
                            } else if ((childAt instanceof r74) && ((r74) childAt).getSpan() != null) {
                                imageReceiver.p0(0);
                            } else {
                                if ((childAt instanceof fxb) && (((fxb) childAt).b instanceof rm)) {
                                    imageReceiver.p0(0);
                                }
                                i = -1;
                            }
                        }
                        if (i != -1) {
                            this.a = x;
                            this.b = y;
                            this.h = childAt;
                            i17 i17Var = new i17(this, bn9Var, i, f6cVar, (byte) 18);
                            this.j = i17Var;
                            cm.g3(i17Var, 200L);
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

    public final boolean i(android.view.MotionEvent r17, defpackage.bn9 r18, java.lang.Object r19, defpackage.l03 r20, defpackage.f6c r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n03.i(android.view.MotionEvent, bn9, java.lang.Object, l03, f6c):boolean");
    }

    public final void j(org.telegram.tgnet.TLRPC.Document r38, defpackage.goa r39, java.lang.String r40, java.lang.String r41, org.telegram.tgnet.TLRPC.BotInlineResult r42, int r43, boolean r44, java.lang.Object r45, defpackage.f6c r46, int r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n03.j(org.telegram.tgnet.TLRPC$Document, goa, java.lang.String, java.lang.String, org.telegram.tgnet.TLRPC$BotInlineResult, int, boolean, java.lang.Object, f6c, int):void");
    }

    public final void k() {
        i17 i17Var = this.j;
        if (i17Var != null) {
            cm.r(i17Var);
            this.j = null;
        }
        View view = this.h;
        if (view != null) {
            if (view instanceof pkb) {
                ((pkb) view).setScaled(false);
            } else if (view instanceof mkb) {
                ((mkb) view).setScaled(false);
            } else if (view instanceof r03) {
                ((r03) view).setScaled(false);
            }
            this.h = null;
        }
    }

    public final void l(l03 l03Var) {
        this.l = l03Var;
        if (l03Var != null) {
            this.m = l03Var.n();
            this.n = this.l.s();
        }
    }

    public final void m(Activity activity) {
        int i = ztc.w0;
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
        this.J = activity.getResources().getDrawable(2131232604);
        this.y = new ld((byte) 16, activity, this);
        s3d s3dVar = new s3d(this.y);
        ld ldVar = this.y;
        jn0 jn0Var = this.t;
        jn0Var.h = s3dVar;
        jn0Var.i = ldVar;
        jn0Var.g = new oo9(0, false);
        this.y.setFocusable(true);
        this.y.setFocusableInTouchMode(true);
        this.y.setSystemUiVisibility(1792);
        ld ldVar2 = this.y;
        zz2 zz2Var = new zz2(this);
        WeakHashMap weakHashMap = c2d.a;
        u1d.i(ldVar2, zz2Var);
        gfa gfaVar = new gfa(this, activity);
        this.z = gfaVar;
        gfaVar.setFocusable(false);
        this.y.addView(this.z, zdf.e(-1, -1, 51));
        this.z.setOnTouchListener(new c7(this, (byte) 3));
        ep7.s1(this.r);
        this.I = ep7.d1().getInt("kbd_height", cm.M(200.0f));
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.x = layoutParams;
        layoutParams.height = -1;
        layoutParams.format = -3;
        layoutParams.width = -1;
        layoutParams.gravity = 48;
        layoutParams.type = 99;
        layoutParams.flags = -2147286784;
        cm.m(layoutParams);
        imageReceiver.V0 = true;
        imageReceiver.N0 = true;
        imageReceiver.o0(this.z);
        imageReceiver2.V0 = true;
        imageReceiver2.N0 = true;
        imageReceiver2.o0(this.z);
    }

    public final boolean n(View view) {
        if (!(view instanceof pkb)) {
            return false;
        }
        Activity X = cm.X(view.getContext());
        if (X == null) {
            return true;
        }
        m(X);
        pkb pkbVar = (pkb) view;
        View view2 = this.h;
        if (view2 instanceof pkb) {
            ((pkb) view2).setScaled(false);
        } else if (view2 instanceof mkb) {
            ((mkb) view2).setScaled(false);
        } else if (view2 instanceof r03) {
            ((r03) view2).setScaled(false);
        }
        this.h = pkbVar;
        TLRPC.Document sticker = pkbVar.getSticker();
        goa stickerPath = pkbVar.getStickerPath();
        String str = null;
        String V = ug7.V(pkbVar.getSticker(), null, Integer.valueOf(this.r));
        l03 l03Var = this.l;
        if (l03Var != null) {
            str = l03Var.I(false);
        }
        j(sticker, stickerPath, V, str, null, 0, pkbVar.H, pkbVar.getParentObject(), this.c0, 0);
        j03 j03Var = this.U;
        cm.r(j03Var);
        cm.g3(j03Var, 16L);
        pkbVar.setScaled(true);
        return true;
    }
}
