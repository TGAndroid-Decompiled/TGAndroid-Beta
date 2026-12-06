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
public final class od5 extends be9 {
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public boolean M;
    public final td5 N;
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

    public od5(td5 td5Var, LaunchActivity launchActivity) {
        this.N = td5Var;
        this.c = launchActivity;
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        int i = ef9Var.f;
        if (i != 3 && i != 4 && i != 5 && i != 6) {
            return true;
        }
        return false;
    }

    public final void E() {
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        td5 td5Var = this.N;
        ArrayList arrayList = td5Var.f2;
        qe2 qe2Var = td5Var.P2;
        if (qe2Var != null && !qe2Var.k() && !td5Var.h2) {
            this.x = -1;
            this.y = -1;
            this.E = -1;
            this.J = -1;
            this.K = -1;
            this.L = -1;
            boolean z = false;
            this.G = 0;
            if (td5Var.P2.d.h(k97.C1(td5Var.q2)) >= 0) {
                z = true;
            }
            this.M = z;
            if (td5Var.b1()) {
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
            if (!arrayList.isEmpty() && td5Var.B0() && td5Var.P2.b.participants_count > qh7.s1(td5Var.j1.a).n4.X0.f()) {
                int i4 = this.G;
                this.G = i4 + 1;
                this.K = i4;
            }
            int i5 = this.G;
            this.d = i5;
            int size2 = td5Var.P2.g.size() + i5;
            this.G = size2;
            this.e = size2;
            if (td5Var.P2.j.isEmpty()) {
                this.f = -1;
                this.h = -1;
            } else {
                int i6 = this.G;
                this.f = i6;
                int size3 = td5Var.P2.j.size() + i6;
                this.G = size3;
                this.h = size3;
            }
            if (td5Var.P2.m.isEmpty()) {
                this.n = -1;
                this.r = -1;
            } else {
                int i7 = this.G;
                this.n = i7;
                int size4 = td5Var.P2.m.size() + i7;
                this.G = size4;
                this.r = size4;
            }
            if (td5Var.P2.l.isEmpty()) {
                this.s = -1;
                this.w = -1;
            } else {
                int i8 = this.G;
                this.s = i8;
                int size5 = td5Var.P2.l.size() + i8;
                this.G = size5;
                this.w = size5;
            }
            if (td5Var.b1()) {
                int i9 = this.G;
                this.y = i9;
                this.G = i9 + 2;
                this.E = i9 + 1;
            } else if (((!se2.T(td5Var.O2) || ((chat2 = td5Var.O2) != null && chat2.megagroup)) && se2.B(td5Var.O2)) || (se2.T(td5Var.O2) && (chat = td5Var.O2) != null && !chat.megagroup && se2.t0(chat))) {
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
    public final void t(defpackage.ef9 r17, int r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.od5.t(ef9, int):void");
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        int i2;
        m82 m82Var;
        vb vbVar;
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
                            td5 td5Var = this.N;
                            if (i != 6) {
                                if (i != 7) {
                                    m82Var = new View(launchActivity);
                                } else {
                                    if (td5Var.e2 == null) {
                                        td5Var.e2 = new hd5();
                                    }
                                    vbVar = new vb(launchActivity, td5Var.e2);
                                }
                            } else {
                                TextView textView = new TextView(launchActivity);
                                textView.setTextColor(-8682615);
                                textView.setTextSize(1, 13.0f);
                                textView.setGravity(1);
                                textView.setPadding(0, 0, 0, ul.M(10.0f));
                                boolean W = se2.W(td5Var.O2);
                                k5 k5Var = td5Var.j1;
                                if (W) {
                                    textView.setText(fg6.a0(null, null, 2131743043, fg6.G(qh7.s1(k5Var.a).n4.X0.f(), "Participants", new Object[0])));
                                    vbVar = textView;
                                } else {
                                    textView.setText(fg6.a0(null, null, 2131742819, fg6.G(qh7.s1(k5Var.a).n4.X0.f(), "Members", new Object[0])));
                                    vbVar = textView;
                                }
                            }
                        } else {
                            m82Var = new m82(launchActivity, (byte) 9);
                        }
                    } else {
                        vbVar = new nd5(this, launchActivity);
                    }
                } else {
                    ?? frameLayout = new FrameLayout(launchActivity);
                    frameLayout.n = svb.gh;
                    Paint paint = new Paint();
                    frameLayout.h = paint;
                    paint.setColor(svb.x0(null, svb.Vg, false));
                    frameLayout.e = new uc0((nvb) null);
                    gf0 gf0Var = new gf0(launchActivity);
                    frameLayout.a = gf0Var;
                    gf0Var.setRoundRadius(ul.M(24.0f));
                    boolean z = fg6.a0;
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
                    frameLayout.addView(gf0Var, n0f.d(46, 46.0f, i9, f, 6.0f, f2, 0.0f));
                    tta ttaVar = new tta(launchActivity);
                    frameLayout.b = ttaVar;
                    qwb.W(ttaVar, svb.ch, null);
                    ttaVar.setTypeface(ul.o());
                    ttaVar.setTextSize(16);
                    if (fg6.a0) {
                        i4 = 5;
                    } else {
                        i4 = 3;
                    }
                    ttaVar.setGravity(i4 | 48);
                    boolean z2 = fg6.a0;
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
                    frameLayout.addView(ttaVar, n0f.d(-1, 20.0f, i10, f3, 10.0f, f4, 0.0f));
                    tta ttaVar2 = new tta(launchActivity);
                    frameLayout.c = ttaVar2;
                    ttaVar2.setTextSize(15);
                    if (fg6.a0) {
                        i6 = 5;
                    } else {
                        i6 = 3;
                    }
                    ttaVar2.setGravity(i6 | 48);
                    ttaVar2.setTextColor(svb.x0(null, frameLayout.n, false));
                    ttaVar2.l(fg6.M0(2131748852, null), false);
                    boolean z3 = fg6.a0;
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
                    frameLayout.addView(ttaVar2, n0f.d(-1, 20.0f, i11, f5, 32.0f, f6, 0.0f));
                    ImageView imageView = new ImageView(launchActivity);
                    frameLayout.d = imageView;
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    imageView.setImageResource(2131232200);
                    imageView.setImportantForAccessibility(2);
                    imageView.setPadding(0, 0, ul.M(4.0f), 0);
                    imageView.setColorFilter(new PorterDuffColorFilter(svb.x0(null, frameLayout.n, false), PorterDuff.Mode.MULTIPLY));
                    if (!fg6.a0) {
                        i8 = 5;
                    }
                    frameLayout.addView(imageView, n0f.d(48, -1.0f, i8 | 16, 6.0f, 0.0f, 6.0f, 0.0f));
                    frameLayout.setWillNotDraw(false);
                    frameLayout.setFocusable(true);
                    m82Var = frameLayout;
                }
            } else {
                vbVar = new ld5(this, launchActivity);
            }
            m82Var = vbVar;
        } else {
            ?? frameLayout2 = new FrameLayout(launchActivity);
            frameLayout2.h = 67;
            frameLayout2.n = (byte) 18;
            Paint paint2 = new Paint();
            frameLayout2.r = paint2;
            paint2.setColor(svb.x0(null, svb.Vg, false));
            frameLayout2.e = (byte) 23;
            tta ttaVar3 = new tta(launchActivity);
            frameLayout2.a = ttaVar3;
            qwb.W(ttaVar3, svb.G6, null);
            ttaVar3.setTextSize(16);
            if (fg6.a0) {
                i2 = 5;
            } else {
                i2 = 3;
            }
            ttaVar3.setGravity(i2);
            ttaVar3.setImportantForAccessibility(2);
            frameLayout2.addView(ttaVar3);
            tta ttaVar4 = new tta(launchActivity);
            frameLayout2.b = ttaVar4;
            qwb.W(ttaVar4, svb.I6, null);
            ttaVar4.setTextSize(16);
            if (!fg6.a0) {
                i8 = 5;
            }
            ttaVar4.setGravity(i8);
            ttaVar4.setImportantForAccessibility(2);
            frameLayout2.addView(ttaVar4);
            ImageView imageView2 = new ImageView(launchActivity);
            frameLayout2.c = imageView2;
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView2.setScaleType(scaleType);
            qwb.s(imageView2, svb.m6, null, PorterDuff.Mode.MULTIPLY);
            frameLayout2.addView(imageView2);
            ImageView imageView3 = new ImageView(launchActivity);
            frameLayout2.d = imageView3;
            imageView3.setScaleType(scaleType);
            frameLayout2.addView(imageView3);
            frameLayout2.setFocusable(true);
            m82Var = frameLayout2;
        }
        return ez6.h(m82Var, m82Var, -1, -2);
    }

    @Override
    public final void y(ef9 ef9Var) {
        int i;
        int i2;
        mc5 mc5Var = this.N.D1;
        int i3 = ef9Var.f;
        View view = ef9Var.a;
        boolean z = false;
        if (i3 == 1) {
            ig5 ig5Var = (ig5) view;
            if (mc5Var.getTag() != null) {
                i2 = svb.gh;
            } else {
                i2 = svb.bh;
            }
            ig5Var.f(i2, svb.x0(null, i2, false));
            if (ef9Var.b() != this.G - 2) {
                z = true;
            }
            ig5Var.setDrawDivider(z);
        } else if (i3 == 2) {
            be5 be5Var = (be5) view;
            if (mc5Var.getTag() != null) {
                i = svb.gh;
            } else {
                i = svb.bh;
            }
            be5Var.a(i, svb.x0(null, i, false));
            if (ef9Var.b() != this.G - 2) {
                z = true;
            }
            be5Var.setDrawDivider(z);
        }
    }
}
