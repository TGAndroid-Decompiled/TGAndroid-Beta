package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.view.View;
import java.util.Random;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ce0 {
    public float A;
    public boolean B;
    public boolean a;
    public boolean d;
    public ValueAnimator f;
    public boolean g;
    public Runnable j;
    public int k;
    public boolean l;
    public final boolean m;
    public int n;
    public int o;
    public int p;
    public final View r;
    public int s;
    public boolean w;
    public boolean x;
    public u8b y;
    public final Random z;
    public final be0[] b = new be0[3];
    public final be0[] c = new be0[3];
    public float e = 1.0f;
    public final Paint h = new Paint(1);
    public final Paint i = new Paint(1);
    public int q = pm.M(1.67f);
    public float t = 0.8f;
    public float u = 1.0f;
    public short v = 220;

    public ce0(View view, boolean z) {
        t43 t43Var = t43.f;
        this.z = new Random();
        this.r = view;
        for (int i = 0; i < 3; i++) {
            be0[] be0VarArr = this.b;
            ?? obj = new Object();
            be0VarArr[i] = obj;
            obj.e = new ImageReceiver(view);
            ImageReceiver imageReceiver = this.b[i].e;
            imageReceiver.N0 = true;
            imageReceiver.o0(pm.M(12.0f));
            this.b[i].a = new nd0((wue) null);
            this.b[i].a.s(pm.M(12.0f));
            be0[] be0VarArr2 = this.c;
            ?? obj2 = new Object();
            be0VarArr2[i] = obj2;
            obj2.e = new ImageReceiver(view);
            ImageReceiver imageReceiver2 = this.c[i].e;
            imageReceiver2.N0 = true;
            imageReceiver2.o0(pm.M(12.0f));
            this.c[i].a = new nd0((wue) null);
            this.c[i].a.s(pm.M(12.0f));
        }
        this.m = z;
        this.i.setColor(0);
        this.i.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    public final void a(boolean z, boolean z2) {
        be0[] be0VarArr;
        be0[] be0VarArr2;
        if (this.d && z) {
            be0[] be0VarArr3 = new be0[3];
            int i = 0;
            boolean z3 = false;
            while (true) {
                be0VarArr = this.b;
                be0VarArr2 = this.c;
                if (i >= 3) {
                    break;
                }
                be0VarArr3[i] = be0VarArr[i];
                be0 be0Var = be0VarArr[i];
                long j = be0Var.g;
                be0 be0Var2 = be0VarArr2[i];
                if (j != be0Var2.g) {
                    z3 = true;
                } else {
                    be0Var.d = be0Var2.d;
                }
                i++;
            }
            if (!z3) {
                this.e = 1.0f;
                return;
            }
            for (int i2 = 0; i2 < 3; i2++) {
                int i3 = 0;
                while (true) {
                    if (i3 < 3) {
                        if (be0VarArr[i3].g == be0VarArr2[i2].g) {
                            be0VarArr3[i3] = null;
                            if (i2 == i3) {
                                be0 be0Var3 = be0VarArr2[i2];
                                be0Var3.i = -1;
                                uf5 uf5Var = be0Var3.b;
                                be0 be0Var4 = be0VarArr[i2];
                                be0Var3.b = be0Var4.b;
                                be0Var4.b = uf5Var;
                            } else {
                                be0 be0Var5 = be0VarArr2[i2];
                                be0Var5.i = 2;
                                be0Var5.j = i3;
                            }
                        } else {
                            i3++;
                        }
                    } else {
                        be0VarArr2[i2].i = 0;
                        break;
                    }
                }
            }
            for (int i4 = 0; i4 < 3; i4++) {
                be0 be0Var6 = be0VarArr3[i4];
                if (be0Var6 != null) {
                    be0Var6.i = 1;
                }
            }
            ValueAnimator valueAnimator = this.f;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                this.f.cancel();
                if (this.w) {
                    k();
                    this.w = false;
                }
            }
            this.e = 0.0f;
            if (z2) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.f = ofFloat;
                ofFloat.addUpdateListener(new f0(this, (byte) 14));
                this.f.addListener(new g0(this, (byte) 21));
                this.f.setDuration(this.v);
                this.f.setInterpolator(t43.f);
                this.f.start();
            } else {
                this.w = true;
            }
            d();
            return;
        }
        this.e = 1.0f;
        k();
    }

    public final int b() {
        float f;
        int i = this.s;
        if (i != 0) {
            return i;
        }
        int i2 = this.k;
        if (i2 != 4 && i2 != 10) {
            f = 24.0f;
        } else {
            f = 32.0f;
        }
        return pm.M(f);
    }

    public final float c() {
        boolean z;
        float f;
        int M;
        int i = this.k;
        int i2 = 0;
        if (i != 4 && i != 10) {
            z = false;
        } else {
            z = true;
        }
        if (i == 11) {
            M = pm.M(12.0f);
        } else {
            int i3 = this.s;
            if (i3 != 0) {
                M = (int) (i3 * this.t);
            } else {
                if (z) {
                    f = 24.0f;
                } else {
                    f = 20.0f;
                }
                M = pm.M(f);
            }
        }
        int i4 = 0;
        for (int i5 = 0; i5 < 3; i5++) {
            if (this.b[i5].g != 0) {
                i4++;
            }
        }
        int max = Math.max(0, i4 - 1) * M;
        if (i4 > 0) {
            i2 = b();
        }
        return max + i2;
    }

    public final void d() {
        View view = this.r;
        if (view != null) {
            view.invalidate();
        }
    }

    public final void e() {
        if (!this.B) {
            this.B = true;
            for (int i = 0; i < 3; i++) {
                this.b[i].e.H();
                this.c[i].e.H();
            }
        }
    }

    public final void f() {
        if (this.B) {
            this.B = false;
            this.d = false;
            for (int i = 0; i < 3; i++) {
                this.b[i].e.J();
                this.c[i].e.J();
            }
            if (this.k == 3) {
                ave.E0().a(0.0f);
            }
        }
    }

    public final void g(android.graphics.Canvas r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ce0.g(android.graphics.Canvas):void");
    }

    public final void h(int i) {
        nd0 nd0Var;
        nd0 nd0Var2;
        for (int i2 = 0; i2 < 3; i2++) {
            be0 be0Var = this.b[i2];
            if (be0Var != null && (nd0Var2 = be0Var.a) != null) {
                nd0Var2.s(i);
            }
            be0 be0Var2 = this.c[i2];
            if (be0Var2 != null && (nd0Var = be0Var2.a) != null) {
                nd0Var.s(i);
            }
        }
    }

    public final void i(int i) {
        this.n = i;
        View view = this.r;
        if (view != null) {
            view.requestLayout();
        }
    }

    public final void j(int i, int i2, TLObject tLObject) {
        s8d s8dVar;
        iqb iqbVar;
        be0[] be0VarArr = this.c;
        be0 be0Var = be0VarArr[i];
        be0Var.g = 0L;
        be0Var.f = null;
        if (tLObject == null) {
            be0Var.e.e0(null);
            d();
            return;
        }
        be0Var.d = -1L;
        be0Var.h = tLObject;
        if (tLObject instanceof xyb) {
            xyb xybVar = (xyb) tLObject;
            be0Var.f = xybVar;
            long G1 = z77.G1(xybVar.peer);
            if (nth.D(G1)) {
                s8dVar = gg7.w1(i2).b2(Long.valueOf(G1));
                be0VarArr[i].a.p(s8dVar);
                iqbVar = null;
            } else {
                iqb O0 = gg7.w1(i2).O0(Long.valueOf(-G1));
                be0VarArr[i].a.o(O0);
                iqbVar = O0;
                s8dVar = null;
            }
            if (this.k == 4) {
                if (G1 == zhf.h(l5.a(i2).a).e()) {
                    be0VarArr[i].d = 0L;
                } else if (this.m) {
                    be0VarArr[i].d = xybVar.lastActiveDate;
                } else {
                    be0VarArr[i].d = xybVar.active_date;
                }
            } else {
                be0VarArr[i].d = xybVar.active_date;
            }
            be0VarArr[i].g = G1;
        } else if (tLObject instanceof s8d) {
            s8d s8dVar2 = (s8d) tLObject;
            if (s8dVar2.self && this.a) {
                be0Var.a.f(1);
                be0VarArr[i].a.p = 0.6f;
            } else {
                be0Var.a.f(0);
                nd0 nd0Var = be0VarArr[i].a;
                nd0Var.p = 1.0f;
                nd0Var.p(s8dVar2);
            }
            be0VarArr[i].g = s8dVar2.id;
            s8dVar = s8dVar2;
            iqbVar = null;
        } else if (tLObject instanceof iqb) {
            iqbVar = (iqb) tLObject;
            be0Var.a.f(0);
            nd0 nd0Var2 = be0VarArr[i].a;
            nd0Var2.p = 1.0f;
            nd0Var2.o(iqbVar);
            be0VarArr[i].g = -iqbVar.id;
            s8dVar = null;
        } else {
            s8dVar = null;
            iqbVar = null;
        }
        int b = b();
        if (tLObject instanceof e0d) {
            e0d e0dVar = (e0d) tLObject;
            be0VarArr[i].g = e0dVar.id;
            mfc mfcVar = e0dVar.media;
            TLRPC.Document document = mfcVar.document;
            if (document != null) {
                TLRPC.PhotoSize y = le4.y(document.thumbs, 50, true, null, false);
                be0VarArr[i].e.X(tq5.d(le4.y(e0dVar.media.document.thumbs, 50, true, y, true), e0dVar.media.document), of4.p(b, b, "_"), tq5.d(y, e0dVar.media.document), of4.p(b, b, "_"), null, 0L, null, e0dVar, 0);
            } else {
                TLRPC.Photo photo = mfcVar.photo;
                if (photo != null) {
                    TLRPC.PhotoSize y2 = le4.y(photo.sizes, 50, true, null, false);
                    be0VarArr[i].e.X(tq5.j(le4.y(e0dVar.media.photo.sizes, 50, true, y2, true), e0dVar.media.photo), of4.p(b, b, "_"), tq5.j(y2, e0dVar.media.photo), of4.p(b, b, "_"), null, 0L, null, e0dVar, 0);
                }
            }
        } else if (s8dVar != null) {
            if (s8dVar.self && this.a) {
                be0 be0Var2 = be0VarArr[i];
                be0Var2.e.e0(be0Var2.a);
            } else {
                be0 be0Var3 = be0VarArr[i];
                be0Var3.e.S(s8dVar, be0Var3.a, null);
            }
        } else {
            be0 be0Var4 = be0VarArr[i];
            be0Var4.e.S(iqbVar, be0Var4.a, null);
        }
        be0VarArr[i].e.o0(b / 2);
        float f = b;
        be0VarArr[i].e.g0(0.0f, 0.0f, f, f);
        d();
    }

    public final void k() {
        for (int i = 0; i < 3; i++) {
            be0[] be0VarArr = this.b;
            be0 be0Var = be0VarArr[i];
            be0[] be0VarArr2 = this.c;
            be0VarArr[i] = be0VarArr2[i];
            be0VarArr2[i] = be0Var;
        }
    }
}
