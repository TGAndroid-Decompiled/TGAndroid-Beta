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
public final class kl5 extends no9 {
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public boolean P;
    public final pl5 Q;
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

    public kl5(pl5 pl5Var, LaunchActivity launchActivity) {
        this.Q = pl5Var;
        this.c = launchActivity;
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        int i = pp9Var.f;
        if (i != 3 && i != 4 && i != 5 && i != 6) {
            return true;
        }
        return false;
    }

    public final void E() {
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        pl5 pl5Var = this.Q;
        ArrayList arrayList = pl5Var.i2;
        wg2 wg2Var = pl5Var.S2;
        if (wg2Var != null && !wg2Var.k() && !pl5Var.k2) {
            this.x = -1;
            this.y = -1;
            this.H = -1;
            this.M = -1;
            this.N = -1;
            this.O = -1;
            boolean z = false;
            this.J = 0;
            if (pl5Var.S2.d.h(vh7.F1(pl5Var.t2)) >= 0) {
                z = true;
            }
            this.P = z;
            if (pl5Var.c1()) {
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
            if (!arrayList.isEmpty() && pl5Var.C0() && pl5Var.S2.b.participants_count > kq7.w1(pl5Var.m1.a).r4.d1.f()) {
                int i4 = this.J;
                this.J = i4 + 1;
                this.N = i4;
            }
            int i5 = this.J;
            this.d = i5;
            int size2 = pl5Var.S2.g.size() + i5;
            this.J = size2;
            this.e = size2;
            if (pl5Var.S2.j.isEmpty()) {
                this.f = -1;
                this.h = -1;
            } else {
                int i6 = this.J;
                this.f = i6;
                int size3 = pl5Var.S2.j.size() + i6;
                this.J = size3;
                this.h = size3;
            }
            if (pl5Var.S2.m.isEmpty()) {
                this.n = -1;
                this.r = -1;
            } else {
                int i7 = this.J;
                this.n = i7;
                int size4 = pl5Var.S2.m.size() + i7;
                this.J = size4;
                this.r = size4;
            }
            if (pl5Var.S2.l.isEmpty()) {
                this.s = -1;
                this.w = -1;
            } else {
                int i8 = this.J;
                this.s = i8;
                int size5 = pl5Var.S2.l.size() + i8;
                this.J = size5;
                this.w = size5;
            }
            if (pl5Var.c1()) {
                int i9 = this.J;
                this.y = i9;
                this.J = i9 + 2;
                this.H = i9 + 1;
            } else if (((!yg2.T(pl5Var.R2) || ((chat2 = pl5Var.R2) != null && chat2.megagroup)) && yg2.B(pl5Var.R2)) || (yg2.T(pl5Var.R2) && (chat = pl5Var.R2) != null && !chat.megagroup && yg2.t0(chat))) {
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
    public final void t(defpackage.pp9 r17, int r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kl5.t(pp9, int):void");
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        int i2;
        ga2 ga2Var;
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
                            pl5 pl5Var = this.Q;
                            if (i != 6) {
                                if (i != 7) {
                                    ga2Var = new View(launchActivity);
                                } else {
                                    if (pl5Var.h2 == null) {
                                        pl5Var.h2 = new dl5();
                                    }
                                    wbVar = new wb(launchActivity, pl5Var.h2);
                                }
                            } else {
                                TextView textView = new TextView(launchActivity);
                                textView.setTextColor(-8682615);
                                textView.setTextSize(1, 13.0f);
                                textView.setGravity(1);
                                textView.setPadding(0, 0, 0, an.M(10.0f));
                                boolean W = yg2.W(pl5Var.R2);
                                k5 k5Var = pl5Var.m1;
                                if (W) {
                                    textView.setText(qo6.a0(null, null, 2131742894, qo6.G(kq7.w1(k5Var.a).r4.d1.f(), "Participants", new Object[0])));
                                    wbVar = textView;
                                } else {
                                    textView.setText(qo6.a0(null, null, 2131742670, qo6.G(kq7.w1(k5Var.a).r4.d1.f(), "Members", new Object[0])));
                                    wbVar = textView;
                                }
                            }
                        } else {
                            ga2Var = new ga2(launchActivity, (byte) 9);
                        }
                    } else {
                        wbVar = new jl5(this, launchActivity);
                    }
                } else {
                    ?? frameLayout = new FrameLayout(launchActivity);
                    frameLayout.n = ord.ah;
                    Paint paint = new Paint();
                    frameLayout.h = paint;
                    paint.setColor(ord.v0(null, ord.Pg, false));
                    frameLayout.e = new je0((krd) null);
                    vg0 vg0Var = new vg0(launchActivity);
                    frameLayout.a = vg0Var;
                    vg0Var.setRoundRadius(an.M(24.0f));
                    boolean z = qo6.a0;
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
                    frameLayout.addView(vg0Var, tzg.d(46, 46.0f, i9, f, 6.0f, f2, 0.0f));
                    i5b i5bVar = new i5b(launchActivity);
                    frameLayout.b = i5bVar;
                    qsd.W(i5bVar, ord.Wg, null);
                    i5bVar.setTypeface(an.o());
                    i5bVar.setTextSize(16);
                    if (qo6.a0) {
                        i4 = 5;
                    } else {
                        i4 = 3;
                    }
                    i5bVar.setGravity(i4 | 48);
                    boolean z2 = qo6.a0;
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
                    frameLayout.addView(i5bVar, tzg.d(-1, 20.0f, i10, f3, 10.0f, f4, 0.0f));
                    i5b i5bVar2 = new i5b(launchActivity);
                    frameLayout.c = i5bVar2;
                    i5bVar2.setTextSize(15);
                    if (qo6.a0) {
                        i6 = 5;
                    } else {
                        i6 = 3;
                    }
                    i5bVar2.setGravity(i6 | 48);
                    i5bVar2.setTextColor(ord.v0(null, frameLayout.n, false));
                    i5bVar2.l(qo6.M0(2131748747, null), false);
                    boolean z3 = qo6.a0;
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
                    frameLayout.addView(i5bVar2, tzg.d(-1, 20.0f, i11, f5, 32.0f, f6, 0.0f));
                    ImageView imageView = new ImageView(launchActivity);
                    frameLayout.d = imageView;
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    imageView.setImageResource(2131232207);
                    imageView.setImportantForAccessibility(2);
                    imageView.setPadding(0, 0, an.M(4.0f), 0);
                    imageView.setColorFilter(new PorterDuffColorFilter(ord.v0(null, frameLayout.n, false), PorterDuff.Mode.MULTIPLY));
                    if (!qo6.a0) {
                        i8 = 5;
                    }
                    frameLayout.addView(imageView, tzg.d(48, -1.0f, i8 | 16, 6.0f, 0.0f, 6.0f, 0.0f));
                    frameLayout.setWillNotDraw(false);
                    frameLayout.setFocusable(true);
                    ga2Var = frameLayout;
                }
            } else {
                wbVar = new hl5(this, launchActivity);
            }
            ga2Var = wbVar;
        } else {
            ?? frameLayout2 = new FrameLayout(launchActivity);
            frameLayout2.h = 67;
            frameLayout2.n = (byte) 18;
            Paint paint2 = new Paint();
            frameLayout2.r = paint2;
            paint2.setColor(ord.v0(null, ord.Pg, false));
            frameLayout2.e = (byte) 23;
            i5b i5bVar3 = new i5b(launchActivity);
            frameLayout2.a = i5bVar3;
            qsd.W(i5bVar3, ord.A6, null);
            i5bVar3.setTextSize(16);
            if (qo6.a0) {
                i2 = 5;
            } else {
                i2 = 3;
            }
            i5bVar3.setGravity(i2);
            i5bVar3.setImportantForAccessibility(2);
            frameLayout2.addView(i5bVar3);
            i5b i5bVar4 = new i5b(launchActivity);
            frameLayout2.b = i5bVar4;
            qsd.W(i5bVar4, ord.C6, null);
            i5bVar4.setTextSize(16);
            if (!qo6.a0) {
                i8 = 5;
            }
            i5bVar4.setGravity(i8);
            i5bVar4.setImportantForAccessibility(2);
            frameLayout2.addView(i5bVar4);
            ImageView imageView2 = new ImageView(launchActivity);
            frameLayout2.c = imageView2;
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView2.setScaleType(scaleType);
            qsd.s(imageView2, ord.g6, null, PorterDuff.Mode.MULTIPLY);
            frameLayout2.addView(imageView2);
            ImageView imageView3 = new ImageView(launchActivity);
            frameLayout2.d = imageView3;
            imageView3.setScaleType(scaleType);
            frameLayout2.addView(imageView3);
            frameLayout2.setFocusable(true);
            ga2Var = frameLayout2;
        }
        return qz6.h(ga2Var, ga2Var, -1, -2);
    }

    @Override
    public final void y(pp9 pp9Var) {
        int i;
        int i2;
        ik5 ik5Var = this.Q.G1;
        int i3 = pp9Var.f;
        View view = pp9Var.a;
        boolean z = false;
        if (i3 == 1) {
            do5 do5Var = (do5) view;
            if (ik5Var.getTag() != null) {
                i2 = ord.ah;
            } else {
                i2 = ord.Vg;
            }
            do5Var.f(i2, ord.v0(null, i2, false));
            if (pp9Var.b() != this.J - 2) {
                z = true;
            }
            do5Var.setDrawDivider(z);
        } else if (i3 == 2) {
            xl5 xl5Var = (xl5) view;
            if (ik5Var.getTag() != null) {
                i = ord.ah;
            } else {
                i = ord.Vg;
            }
            xl5Var.a(i, ord.v0(null, i, false));
            if (pp9Var.b() != this.J - 2) {
                z = true;
            }
            xl5Var.setDrawDivider(z);
        }
    }
}
