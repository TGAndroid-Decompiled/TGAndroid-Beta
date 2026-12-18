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
public final class mk5 extends an9 {
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public boolean P;
    public final rk5 Q;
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

    public mk5(rk5 rk5Var, LaunchActivity launchActivity) {
        this.Q = rk5Var;
        this.c = launchActivity;
    }

    @Override
    public final boolean D(co9 co9Var) {
        int i = co9Var.f;
        if (i != 3 && i != 4 && i != 5 && i != 6) {
            return true;
        }
        return false;
    }

    public final void E() {
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        rk5 rk5Var = this.Q;
        ArrayList arrayList = rk5Var.i2;
        bg2 bg2Var = rk5Var.S2;
        if (bg2Var != null && !bg2Var.k() && !rk5Var.k2) {
            this.x = -1;
            this.y = -1;
            this.H = -1;
            this.M = -1;
            this.N = -1;
            this.O = -1;
            boolean z = false;
            this.J = 0;
            if (rk5Var.S2.d.h(ug7.C1(rk5Var.t2)) >= 0) {
                z = true;
            }
            this.P = z;
            if (rk5Var.b1()) {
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
            if (!arrayList.isEmpty() && rk5Var.B0() && rk5Var.S2.b.participants_count > ep7.s1(rk5Var.m1.a).q4.W0.f()) {
                int i4 = this.J;
                this.J = i4 + 1;
                this.N = i4;
            }
            int i5 = this.J;
            this.d = i5;
            int size2 = rk5Var.S2.g.size() + i5;
            this.J = size2;
            this.e = size2;
            if (rk5Var.S2.j.isEmpty()) {
                this.f = -1;
                this.h = -1;
            } else {
                int i6 = this.J;
                this.f = i6;
                int size3 = rk5Var.S2.j.size() + i6;
                this.J = size3;
                this.h = size3;
            }
            if (rk5Var.S2.m.isEmpty()) {
                this.n = -1;
                this.r = -1;
            } else {
                int i7 = this.J;
                this.n = i7;
                int size4 = rk5Var.S2.m.size() + i7;
                this.J = size4;
                this.r = size4;
            }
            if (rk5Var.S2.l.isEmpty()) {
                this.s = -1;
                this.w = -1;
            } else {
                int i8 = this.J;
                this.s = i8;
                int size5 = rk5Var.S2.l.size() + i8;
                this.J = size5;
                this.w = size5;
            }
            if (rk5Var.b1()) {
                int i9 = this.J;
                this.y = i9;
                this.J = i9 + 2;
                this.H = i9 + 1;
            } else if (((!dg2.T(rk5Var.R2) || ((chat2 = rk5Var.R2) != null && chat2.megagroup)) && dg2.B(rk5Var.R2)) || (dg2.T(rk5Var.R2) && (chat = rk5Var.R2) != null && !chat.megagroup && dg2.t0(chat))) {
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
    public final void t(defpackage.co9 r17, int r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mk5.t(co9, int):void");
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        int i2;
        q92 q92Var;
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
                            rk5 rk5Var = this.Q;
                            if (i != 6) {
                                if (i != 7) {
                                    q92Var = new View(launchActivity);
                                } else {
                                    if (rk5Var.h2 == null) {
                                        rk5Var.h2 = new fk5();
                                    }
                                    wbVar = new wb(launchActivity, rk5Var.h2);
                                }
                            } else {
                                TextView textView = new TextView(launchActivity);
                                textView.setTextColor(-8682615);
                                textView.setTextSize(1, 13.0f);
                                textView.setGravity(1);
                                textView.setPadding(0, 0, 0, cm.M(10.0f));
                                boolean W = dg2.W(rk5Var.R2);
                                k5 k5Var = rk5Var.m1;
                                if (W) {
                                    textView.setText(on6.a0(null, null, 2131742967, on6.G(ep7.s1(k5Var.a).q4.W0.f(), "Participants", new Object[0])));
                                    wbVar = textView;
                                } else {
                                    textView.setText(on6.a0(null, null, 2131742743, on6.G(ep7.s1(k5Var.a).q4.W0.f(), "Members", new Object[0])));
                                    wbVar = textView;
                                }
                            }
                        } else {
                            q92Var = new q92(launchActivity, (byte) 9);
                        }
                    } else {
                        wbVar = new lk5(this, launchActivity);
                    }
                } else {
                    ?? frameLayout = new FrameLayout(launchActivity);
                    frameLayout.n = j6c.ah;
                    Paint paint = new Paint();
                    frameLayout.h = paint;
                    paint.setColor(j6c.v0(null, j6c.Pg, false));
                    frameLayout.e = new ld0((f6c) null);
                    xf0 xf0Var = new xf0(launchActivity);
                    frameLayout.a = xf0Var;
                    xf0Var.setRoundRadius(cm.M(24.0f));
                    boolean z = on6.a0;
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
                    frameLayout.addView(xf0Var, zdf.d(46, 46.0f, i9, f, 6.0f, f2, 0.0f));
                    t3b t3bVar = new t3b(launchActivity);
                    frameLayout.b = t3bVar;
                    m7c.W(t3bVar, j6c.Wg, null);
                    t3bVar.setTypeface(cm.o());
                    t3bVar.setTextSize(16);
                    if (on6.a0) {
                        i4 = 5;
                    } else {
                        i4 = 3;
                    }
                    t3bVar.setGravity(i4 | 48);
                    boolean z2 = on6.a0;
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
                    frameLayout.addView(t3bVar, zdf.d(-1, 20.0f, i10, f3, 10.0f, f4, 0.0f));
                    t3b t3bVar2 = new t3b(launchActivity);
                    frameLayout.c = t3bVar2;
                    t3bVar2.setTextSize(15);
                    if (on6.a0) {
                        i6 = 5;
                    } else {
                        i6 = 3;
                    }
                    t3bVar2.setGravity(i6 | 48);
                    t3bVar2.setTextColor(j6c.v0(null, frameLayout.n, false));
                    t3bVar2.l(on6.M0(2131748790, null), false);
                    boolean z3 = on6.a0;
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
                    frameLayout.addView(t3bVar2, zdf.d(-1, 20.0f, i11, f5, 32.0f, f6, 0.0f));
                    ImageView imageView = new ImageView(launchActivity);
                    frameLayout.d = imageView;
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    imageView.setImageResource(2131232206);
                    imageView.setImportantForAccessibility(2);
                    imageView.setPadding(0, 0, cm.M(4.0f), 0);
                    imageView.setColorFilter(new PorterDuffColorFilter(j6c.v0(null, frameLayout.n, false), PorterDuff.Mode.MULTIPLY));
                    if (!on6.a0) {
                        i8 = 5;
                    }
                    frameLayout.addView(imageView, zdf.d(48, -1.0f, i8 | 16, 6.0f, 0.0f, 6.0f, 0.0f));
                    frameLayout.setWillNotDraw(false);
                    frameLayout.setFocusable(true);
                    q92Var = frameLayout;
                }
            } else {
                wbVar = new jk5(this, launchActivity);
            }
            q92Var = wbVar;
        } else {
            ?? frameLayout2 = new FrameLayout(launchActivity);
            frameLayout2.h = 67;
            frameLayout2.n = (byte) 18;
            Paint paint2 = new Paint();
            frameLayout2.r = paint2;
            paint2.setColor(j6c.v0(null, j6c.Pg, false));
            frameLayout2.e = (byte) 23;
            t3b t3bVar3 = new t3b(launchActivity);
            frameLayout2.a = t3bVar3;
            m7c.W(t3bVar3, j6c.A6, null);
            t3bVar3.setTextSize(16);
            if (on6.a0) {
                i2 = 5;
            } else {
                i2 = 3;
            }
            t3bVar3.setGravity(i2);
            t3bVar3.setImportantForAccessibility(2);
            frameLayout2.addView(t3bVar3);
            t3b t3bVar4 = new t3b(launchActivity);
            frameLayout2.b = t3bVar4;
            m7c.W(t3bVar4, j6c.C6, null);
            t3bVar4.setTextSize(16);
            if (!on6.a0) {
                i8 = 5;
            }
            t3bVar4.setGravity(i8);
            t3bVar4.setImportantForAccessibility(2);
            frameLayout2.addView(t3bVar4);
            ImageView imageView2 = new ImageView(launchActivity);
            frameLayout2.c = imageView2;
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView2.setScaleType(scaleType);
            m7c.s(imageView2, j6c.g6, null, PorterDuff.Mode.MULTIPLY);
            frameLayout2.addView(imageView2);
            ImageView imageView3 = new ImageView(launchActivity);
            frameLayout2.d = imageView3;
            imageView3.setScaleType(scaleType);
            frameLayout2.addView(imageView3);
            frameLayout2.setFocusable(true);
            q92Var = frameLayout2;
        }
        return ny6.g(q92Var, q92Var, -1, -2);
    }

    @Override
    public final void y(co9 co9Var) {
        int i;
        int i2;
        kj5 kj5Var = this.Q.G1;
        int i3 = co9Var.f;
        View view = co9Var.a;
        boolean z = false;
        if (i3 == 1) {
            fn5 fn5Var = (fn5) view;
            if (kj5Var.getTag() != null) {
                i2 = j6c.ah;
            } else {
                i2 = j6c.Vg;
            }
            fn5Var.f(i2, j6c.v0(null, i2, false));
            if (co9Var.b() != this.J - 2) {
                z = true;
            }
            fn5Var.setDrawDivider(z);
        } else if (i3 == 2) {
            zk5 zk5Var = (zk5) view;
            if (kj5Var.getTag() != null) {
                i = j6c.ah;
            } else {
                i = j6c.Vg;
            }
            zk5Var.a(i, j6c.v0(null, i, false));
            if (co9Var.b() != this.J - 2) {
                z = true;
            }
            zk5Var.setDrawDivider(z);
        }
    }
}
