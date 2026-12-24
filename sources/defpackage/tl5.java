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
public final class tl5 extends to9 {
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public boolean P;
    public final yl5 Q;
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

    public tl5(yl5 yl5Var, LaunchActivity launchActivity) {
        this.Q = yl5Var;
        this.c = launchActivity;
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        int i = vp9Var.f;
        if (i != 3 && i != 4 && i != 5 && i != 6) {
            return true;
        }
        return false;
    }

    public final void E() {
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        yl5 yl5Var = this.Q;
        ArrayList arrayList = yl5Var.i2;
        fh2 fh2Var = yl5Var.S2;
        if (fh2Var != null && !fh2Var.k() && !yl5Var.k2) {
            this.x = -1;
            this.y = -1;
            this.H = -1;
            this.M = -1;
            this.N = -1;
            this.O = -1;
            boolean z = false;
            this.J = 0;
            if (yl5Var.S2.d.h(fi7.F1(yl5Var.t2)) >= 0) {
                z = true;
            }
            this.P = z;
            if (yl5Var.c1()) {
                int i = this.J;
                this.J = i + 1;
                this.O = i;
            }
            int i2 = this.J;
            this.K = i2;
            int size = arrayList.size() + i2;
            this.J = size;
            this.L = size;
            if (arrayList.size() > 0) {
                int i3 = this.J;
                this.J = i3 + 1;
                this.M = i3;
            }
            if (!arrayList.isEmpty() && yl5Var.C0() && yl5Var.S2.b.participants_count > pq7.v1(yl5Var.m1.a).r4.b1.f()) {
                int i4 = this.J;
                this.J = i4 + 1;
                this.N = i4;
            }
            int i5 = this.J;
            this.d = i5;
            int size2 = yl5Var.S2.g.size() + i5;
            this.J = size2;
            this.e = size2;
            if (yl5Var.S2.j.isEmpty()) {
                this.f = -1;
                this.h = -1;
            } else {
                int i6 = this.J;
                this.f = i6;
                int size3 = yl5Var.S2.j.size() + i6;
                this.J = size3;
                this.h = size3;
            }
            if (yl5Var.S2.m.isEmpty()) {
                this.n = -1;
                this.r = -1;
            } else {
                int i7 = this.J;
                this.n = i7;
                int size4 = yl5Var.S2.m.size() + i7;
                this.J = size4;
                this.r = size4;
            }
            if (yl5Var.S2.l.isEmpty()) {
                this.s = -1;
                this.w = -1;
            } else {
                int i8 = this.J;
                this.s = i8;
                int size5 = yl5Var.S2.l.size() + i8;
                this.J = size5;
                this.w = size5;
            }
            if (yl5Var.c1()) {
                int i9 = this.J;
                this.y = i9;
                this.J = i9 + 2;
                this.H = i9 + 1;
            } else if (((!hh2.T(yl5Var.R2) || ((chat2 = yl5Var.R2) != null && chat2.megagroup)) && hh2.B(yl5Var.R2)) || (hh2.T(yl5Var.R2) && (chat = yl5Var.R2) != null && !chat.megagroup && hh2.t0(chat))) {
                int i10 = this.J;
                this.J = i10 + 1;
                this.x = i10;
            }
            int i11 = this.J;
            this.J = i11 + 1;
            this.I = i11;
        }
    }

    @Override
    public final int b() {
        return this.J;
    }

    @Override
    public final int d(int i) {
        if (i == this.I) {
            return 3;
        }
        if (i != this.x && i != this.y && i != this.H) {
            if (i == this.M) {
                return 5;
            }
            if (i >= this.d && i < this.e) {
                return 1;
            }
            if (i >= this.K && i < this.L) {
                return 4;
            }
            if (i == this.N) {
                return 6;
            }
            if (i == this.O) {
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
    public final void m(int i, int i2) {
        E();
        super.m(i, i2);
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
    public final void t(defpackage.vp9 r17, int r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tl5.t(vp9, int):void");
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        int i2;
        na2 na2Var;
        wb wbVar;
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
                            yl5 yl5Var = this.Q;
                            if (i != 6) {
                                if (i != 7) {
                                    na2Var = new View(launchActivity);
                                } else {
                                    if (yl5Var.h2 == null) {
                                        yl5Var.h2 = new ml5();
                                    }
                                    wbVar = new wb(launchActivity, yl5Var.h2);
                                }
                            } else {
                                TextView textView = new TextView(launchActivity);
                                textView.setTextColor(-8682615);
                                textView.setTextSize(1, 13.0f);
                                textView.setGravity(1);
                                textView.setPadding(0, 0, 0, cn.M(10.0f));
                                boolean W = hh2.W(yl5Var.R2);
                                k5 k5Var = yl5Var.m1;
                                if (W) {
                                    textView.setText(xo6.a0(null, null, 2131742891, xo6.G(pq7.v1(k5Var.a).r4.b1.f(), "Participants", new Object[0])));
                                    wbVar = textView;
                                } else {
                                    textView.setText(xo6.a0(null, null, 2131742667, xo6.G(pq7.v1(k5Var.a).r4.b1.f(), "Members", new Object[0])));
                                    wbVar = textView;
                                }
                            }
                        } else {
                            na2Var = new na2(launchActivity, (byte) 9);
                        }
                    } else {
                        wbVar = new sl5(this, launchActivity);
                    }
                } else {
                    ?? frameLayout = new FrameLayout(launchActivity);
                    frameLayout.n = l8c.ah;
                    Paint paint = new Paint();
                    frameLayout.h = paint;
                    paint.setColor(l8c.v0(null, l8c.Pg, false));
                    frameLayout.e = new le0((h8c) null);
                    yg0 yg0Var = new yg0(launchActivity);
                    frameLayout.a = yg0Var;
                    yg0Var.setRoundRadius(cn.M(24.0f));
                    boolean z = xo6.a0;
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
                    frameLayout.addView(yg0Var, mgf.d(46, 46.0f, i9, f, 6.0f, f2, 0.0f));
                    p5b p5bVar = new p5b(launchActivity);
                    frameLayout.b = p5bVar;
                    n9c.W(p5bVar, l8c.Wg, null);
                    p5bVar.setTypeface(cn.o());
                    p5bVar.setTextSize(16);
                    if (xo6.a0) {
                        i4 = 5;
                    } else {
                        i4 = 3;
                    }
                    p5bVar.setGravity(i4 | 48);
                    boolean z2 = xo6.a0;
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
                    frameLayout.addView(p5bVar, mgf.d(-1, 20.0f, i10, f3, 10.0f, f4, 0.0f));
                    p5b p5bVar2 = new p5b(launchActivity);
                    frameLayout.c = p5bVar2;
                    p5bVar2.setTextSize(15);
                    if (xo6.a0) {
                        i6 = 5;
                    } else {
                        i6 = 3;
                    }
                    p5bVar2.setGravity(i6 | 48);
                    p5bVar2.setTextColor(l8c.v0(null, frameLayout.n, false));
                    p5bVar2.l(xo6.M0(2131748744, null), false);
                    boolean z3 = xo6.a0;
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
                    frameLayout.addView(p5bVar2, mgf.d(-1, 20.0f, i11, f5, 32.0f, f6, 0.0f));
                    ImageView imageView = new ImageView(launchActivity);
                    frameLayout.d = imageView;
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    imageView.setImageResource(2131232207);
                    imageView.setImportantForAccessibility(2);
                    imageView.setPadding(0, 0, cn.M(4.0f), 0);
                    imageView.setColorFilter(new PorterDuffColorFilter(l8c.v0(null, frameLayout.n, false), PorterDuff.Mode.MULTIPLY));
                    if (!xo6.a0) {
                        i8 = 5;
                    }
                    frameLayout.addView(imageView, mgf.d(48, -1.0f, i8 | 16, 6.0f, 0.0f, 6.0f, 0.0f));
                    frameLayout.setWillNotDraw(false);
                    frameLayout.setFocusable(true);
                    na2Var = frameLayout;
                }
            } else {
                wbVar = new ql5(this, launchActivity);
            }
            na2Var = wbVar;
        } else {
            ?? frameLayout2 = new FrameLayout(launchActivity);
            frameLayout2.h = 67;
            frameLayout2.n = (byte) 18;
            Paint paint2 = new Paint();
            frameLayout2.r = paint2;
            paint2.setColor(l8c.v0(null, l8c.Pg, false));
            frameLayout2.e = (byte) 23;
            p5b p5bVar3 = new p5b(launchActivity);
            frameLayout2.a = p5bVar3;
            n9c.W(p5bVar3, l8c.A6, null);
            p5bVar3.setTextSize(16);
            if (xo6.a0) {
                i2 = 5;
            } else {
                i2 = 3;
            }
            p5bVar3.setGravity(i2);
            p5bVar3.setImportantForAccessibility(2);
            frameLayout2.addView(p5bVar3);
            p5b p5bVar4 = new p5b(launchActivity);
            frameLayout2.b = p5bVar4;
            n9c.W(p5bVar4, l8c.C6, null);
            p5bVar4.setTextSize(16);
            if (!xo6.a0) {
                i8 = 5;
            }
            p5bVar4.setGravity(i8);
            p5bVar4.setImportantForAccessibility(2);
            frameLayout2.addView(p5bVar4);
            ImageView imageView2 = new ImageView(launchActivity);
            frameLayout2.c = imageView2;
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView2.setScaleType(scaleType);
            n9c.s(imageView2, l8c.g6, null, PorterDuff.Mode.MULTIPLY);
            frameLayout2.addView(imageView2);
            ImageView imageView3 = new ImageView(launchActivity);
            frameLayout2.d = imageView3;
            imageView3.setScaleType(scaleType);
            frameLayout2.addView(imageView3);
            frameLayout2.setFocusable(true);
            na2Var = frameLayout2;
        }
        return yz6.g(na2Var, na2Var, -1, -2);
    }

    @Override
    public final void y(vp9 vp9Var) {
        int i;
        int i2;
        rk5 rk5Var = this.Q.G1;
        int i3 = vp9Var.f;
        View view = vp9Var.a;
        boolean z = false;
        if (i3 == 1) {
            mo5 mo5Var = (mo5) view;
            if (rk5Var.getTag() != null) {
                i2 = l8c.ah;
            } else {
                i2 = l8c.Vg;
            }
            mo5Var.f(i2, l8c.v0(null, i2, false));
            if (vp9Var.b() != this.J - 2) {
                z = true;
            }
            mo5Var.setDrawDivider(z);
        } else if (i3 == 2) {
            gm5 gm5Var = (gm5) view;
            if (rk5Var.getTag() != null) {
                i = l8c.ah;
            } else {
                i = l8c.Vg;
            }
            gm5Var.a(i, l8c.v0(null, i, false));
            if (vp9Var.b() != this.J - 2) {
                z = true;
            }
            gm5Var.setDrawDivider(z);
        }
    }
}
