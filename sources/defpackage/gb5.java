package defpackage;

import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class gb5 extends qa9 {
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public boolean M;
    public final lb5 N;
    public final LaunchActivity c;
    public int d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public gb5(lb5 lb5Var, LaunchActivity launchActivity) {
        this.N = lb5Var;
        this.c = launchActivity;
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        int i = ub9Var.f;
        if (i != 3 && i != 4 && i != 5 && i != 6) {
            return true;
        }
        return false;
    }

    public final void E() {
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        lb5 lb5Var = this.N;
        ArrayList arrayList = lb5Var.j2;
        ed2 ed2Var = lb5Var.T2;
        if (ed2Var != null && !ed2Var.k() && !lb5Var.l2) {
            this.x = -1;
            this.y = -1;
            this.E = -1;
            this.J = -1;
            this.K = -1;
            this.L = -1;
            boolean z = false;
            this.G = 0;
            if (lb5Var.T2.d.h(a77.B1(lb5Var.u2)) >= 0) {
                z = true;
            }
            this.M = z;
            if (lb5Var.h1()) {
                int i = this.G;
                this.G = i + 1;
                this.L = i;
            }
            int i2 = this.G;
            this.H = i2;
            int size = arrayList.size() + i2;
            this.G = size;
            this.I = size;
            if (arrayList.size() > 0) {
                int i3 = this.G;
                this.G = i3 + 1;
                this.J = i3;
            }
            if (!arrayList.isEmpty() && lb5Var.H0() && lb5Var.T2.b.participants_count > ef7.s1(lb5Var.n1.a).l4.V0.f()) {
                int i4 = this.G;
                this.G = i4 + 1;
                this.K = i4;
            }
            int i5 = this.G;
            this.d = i5;
            int size2 = lb5Var.T2.g.size() + i5;
            this.G = size2;
            this.e = size2;
            if (lb5Var.T2.j.isEmpty()) {
                this.f = -1;
                this.h = -1;
            } else {
                int i6 = this.G;
                this.f = i6;
                int size3 = lb5Var.T2.j.size() + i6;
                this.G = size3;
                this.h = size3;
            }
            if (lb5Var.T2.m.isEmpty()) {
                this.n = -1;
                this.r = -1;
            } else {
                int i7 = this.G;
                this.n = i7;
                int size4 = lb5Var.T2.m.size() + i7;
                this.G = size4;
                this.r = size4;
            }
            if (lb5Var.T2.l.isEmpty()) {
                this.s = -1;
                this.w = -1;
            } else {
                int i8 = this.G;
                this.s = i8;
                int size5 = lb5Var.T2.l.size() + i8;
                this.G = size5;
                this.w = size5;
            }
            if (lb5Var.h1()) {
                int i9 = this.G;
                this.y = i9;
                this.G = i9 + 2;
                this.E = i9 + 1;
            } else if (((!gd2.T(lb5Var.S2) || ((chat2 = lb5Var.S2) != null && chat2.megagroup)) && gd2.B(lb5Var.S2)) || (gd2.T(lb5Var.S2) && (chat = lb5Var.S2) != null && !chat.megagroup && gd2.t0(chat))) {
                int i10 = this.G;
                this.G = i10 + 1;
                this.x = i10;
            }
            int i11 = this.G;
            this.G = i11 + 1;
            this.F = i11;
        }
    }

    @Override
    public final int b() {
        return this.G;
    }

    @Override
    public final int d(int i) {
        if (i == this.F) {
            return 3;
        }
        if (i != this.x && i != this.y && i != this.E) {
            if (i == this.J) {
                return 5;
            }
            if (i >= this.d && i < this.e) {
                return 1;
            }
            if (i >= this.H && i < this.I) {
                return 4;
            }
            if (i == this.K) {
                return 6;
            }
            if (i == this.L) {
                return 7;
            }
            return 2;
        }
        return 0;
    }

    @Override
    public final void f() {
        E();
        super.f();
    }

    @Override
    public final void g(int i) {
        E();
        super.g(i);
    }

    @Override
    public final void j(int i, int i2) {
        E();
        super.j(i, i2);
    }

    @Override
    public final void l(int i, int i2) {
        E();
        super.l(i, i2);
    }

    @Override
    public final void n(int i, int i2, Object obj) {
        E();
        super.n(i, i2, obj);
    }

    @Override
    public final void p(int i, int i2) {
        E();
        super.p(i, i2);
    }

    @Override
    public final void q(int i, int i2) {
        E();
        super.q(i, i2);
    }

    @Override
    public final void t(defpackage.ub9 r17, int r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gb5.t(ub9, int):void");
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        int i2;
        a72 a72Var;
        tb tbVar;
        int i3;
        float f;
        float f2;
        int i4;
        int i5;
        float f3;
        float f4;
        int i6;
        int i7;
        float f5;
        float f6;
        int i8 = 3;
        LaunchActivity launchActivity = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        if (i != 5) {
                            lb5 lb5Var = this.N;
                            if (i != 6) {
                                if (i != 7) {
                                    a72Var = new View(launchActivity);
                                } else {
                                    if (lb5Var.i2 == null) {
                                        lb5Var.i2 = new za5();
                                    }
                                    tbVar = new tb(launchActivity, lb5Var.i2);
                                }
                            } else {
                                TextView textView = new TextView(launchActivity);
                                textView.setTextColor(-8682615);
                                textView.setTextSize(1, 13.0f);
                                textView.setGravity(1);
                                textView.setPadding(0, 0, 0, hl.M(10.0f));
                                boolean W = gd2.W(lb5Var.S2);
                                k5 k5Var = lb5Var.n1;
                                if (W) {
                                    textView.setText(xd6.a0(null, null, 2131743093, xd6.G(ef7.s1(k5Var.a).l4.V0.f(), "Participants", new Object[0])));
                                    tbVar = textView;
                                } else {
                                    textView.setText(xd6.a0(null, null, 2131742869, xd6.G(ef7.s1(k5Var.a).l4.V0.f(), "Members", new Object[0])));
                                    tbVar = textView;
                                }
                            }
                        } else {
                            a72Var = new a72(launchActivity, (byte) 9);
                        }
                    } else {
                        tbVar = new fb5(this, launchActivity);
                    }
                } else {
                    ?? frameLayout = new FrameLayout(launchActivity);
                    frameLayout.n = xrb.ih;
                    Paint paint = new Paint();
                    frameLayout.h = paint;
                    paint.setColor(xrb.w0(null, xrb.Xg, false));
                    frameLayout.e = new rb0((trb) null);
                    de0 de0Var = new de0(launchActivity);
                    frameLayout.a = de0Var;
                    de0Var.setRoundRadius(hl.M(24.0f));
                    boolean z = xd6.a0;
                    if (z) {
                        i3 = 5;
                    } else {
                        i3 = 3;
                    }
                    int i9 = i3 | 48;
                    if (z) {
                        f = 0.0f;
                    } else {
                        f = 11.0f;
                    }
                    if (z) {
                        f2 = 11.0f;
                    } else {
                        f2 = 0.0f;
                    }
                    frameLayout.addView(de0Var, rwe.d(46, 46.0f, i9, f, 6.0f, f2, 0.0f));
                    xpa xpaVar = new xpa(launchActivity);
                    frameLayout.b = xpaVar;
                    vsb.W(xpaVar, xrb.eh, null);
                    xpaVar.setTypeface(hl.o());
                    xpaVar.setTextSize(16);
                    if (xd6.a0) {
                        i4 = 5;
                    } else {
                        i4 = 3;
                    }
                    xpaVar.setGravity(i4 | 48);
                    boolean z2 = xd6.a0;
                    if (z2) {
                        i5 = 5;
                    } else {
                        i5 = 3;
                    }
                    int i10 = i5 | 48;
                    if (z2) {
                        f3 = 54.0f;
                    } else {
                        f3 = 67.0f;
                    }
                    if (z2) {
                        f4 = 67.0f;
                    } else {
                        f4 = 54.0f;
                    }
                    frameLayout.addView(xpaVar, rwe.d(-1, 20.0f, i10, f3, 10.0f, f4, 0.0f));
                    xpa xpaVar2 = new xpa(launchActivity);
                    frameLayout.c = xpaVar2;
                    xpaVar2.setTextSize(15);
                    if (xd6.a0) {
                        i6 = 5;
                    } else {
                        i6 = 3;
                    }
                    xpaVar2.setGravity(i6 | 48);
                    xpaVar2.setTextColor(xrb.w0(null, frameLayout.n, false));
                    xpaVar2.l(xd6.M0(2131748851, null), false);
                    boolean z3 = xd6.a0;
                    if (z3) {
                        i7 = 5;
                    } else {
                        i7 = 3;
                    }
                    int i11 = i7 | 48;
                    if (z3) {
                        f5 = 54.0f;
                    } else {
                        f5 = 67.0f;
                    }
                    if (z3) {
                        f6 = 67.0f;
                    } else {
                        f6 = 54.0f;
                    }
                    frameLayout.addView(xpaVar2, rwe.d(-1, 20.0f, i11, f5, 32.0f, f6, 0.0f));
                    ImageView imageView = new ImageView(launchActivity);
                    frameLayout.d = imageView;
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    imageView.setImageResource(2131232200);
                    imageView.setImportantForAccessibility(2);
                    imageView.setPadding(0, 0, hl.M(4.0f), 0);
                    imageView.setColorFilter(new PorterDuffColorFilter(xrb.w0(null, frameLayout.n, false), PorterDuff.Mode.MULTIPLY));
                    if (!xd6.a0) {
                        i8 = 5;
                    }
                    frameLayout.addView(imageView, rwe.d(48, -1.0f, i8 | 16, 6.0f, 0.0f, 6.0f, 0.0f));
                    frameLayout.setWillNotDraw(false);
                    frameLayout.setFocusable(true);
                    a72Var = frameLayout;
                }
            } else {
                tbVar = new db5(this, launchActivity);
            }
            a72Var = tbVar;
        } else {
            ?? frameLayout2 = new FrameLayout(launchActivity);
            frameLayout2.h = 67;
            frameLayout2.n = (byte) 18;
            Paint paint2 = new Paint();
            frameLayout2.r = paint2;
            paint2.setColor(xrb.w0(null, xrb.Xg, false));
            frameLayout2.e = (byte) 23;
            xpa xpaVar3 = new xpa(launchActivity);
            frameLayout2.a = xpaVar3;
            vsb.W(xpaVar3, xrb.G6, null);
            xpaVar3.setTextSize(16);
            if (xd6.a0) {
                i2 = 5;
            } else {
                i2 = 3;
            }
            xpaVar3.setGravity(i2);
            xpaVar3.setImportantForAccessibility(2);
            frameLayout2.addView(xpaVar3);
            xpa xpaVar4 = new xpa(launchActivity);
            frameLayout2.b = xpaVar4;
            vsb.W(xpaVar4, xrb.I6, null);
            xpaVar4.setTextSize(16);
            if (!xd6.a0) {
                i8 = 5;
            }
            xpaVar4.setGravity(i8);
            xpaVar4.setImportantForAccessibility(2);
            frameLayout2.addView(xpaVar4);
            ImageView imageView2 = new ImageView(launchActivity);
            frameLayout2.c = imageView2;
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView2.setScaleType(scaleType);
            vsb.s(imageView2, xrb.m6, null, PorterDuff.Mode.MULTIPLY);
            frameLayout2.addView(imageView2);
            ImageView imageView3 = new ImageView(launchActivity);
            frameLayout2.d = imageView3;
            imageView3.setScaleType(scaleType);
            frameLayout2.addView(imageView3);
            frameLayout2.setFocusable(true);
            a72Var = frameLayout2;
        }
        return uv6.h(a72Var, a72Var, -1, -2);
    }

    @Override
    public final void y(ub9 ub9Var) {
        int i;
        int i2;
        fa5 fa5Var = this.N.H1;
        int i3 = ub9Var.f;
        View view = ub9Var.a;
        boolean z = false;
        if (i3 == 1) {
            be5 be5Var = (be5) view;
            if (fa5Var.getTag() != null) {
                i2 = xrb.ih;
            } else {
                i2 = xrb.dh;
            }
            be5Var.f(i2, xrb.w0(null, i2, false));
            if (ub9Var.b() != this.G - 2) {
                z = true;
            }
            be5Var.setDrawDivider(z);
        } else if (i3 == 2) {
            tb5 tb5Var = (tb5) view;
            if (fa5Var.getTag() != null) {
                i = xrb.ih;
            } else {
                i = xrb.dh;
            }
            tb5Var.a(i, xrb.w0(null, i, false));
            if (ub9Var.b() != this.G - 2) {
                z = true;
            }
            tb5Var.setDrawDivider(z);
        }
    }
}
