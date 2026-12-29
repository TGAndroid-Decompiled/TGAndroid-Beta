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
import org.telegram.tgnet.tl.TL_stories;
public final class he0 {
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
    public yfb y;
    public final Random z;
    public final ge0[] b = new ge0[3];
    public final ge0[] c = new ge0[3];
    public float e = 1.0f;
    public final Paint h = new Paint(1);
    public final Paint i = new Paint(1);
    public int q = nm.M(1.67f);
    public float t = 0.8f;
    public float u = 1.0f;
    public short v = 220;

    public he0(View view, boolean z) {
        i63 i63Var = i63.f;
        this.z = new Random();
        this.r = view;
        for (int i = 0; i < 3; i++) {
            ge0[] ge0VarArr = this.b;
            ?? obj = new Object();
            ge0VarArr[i] = obj;
            obj.e = new ImageReceiver(view);
            ImageReceiver imageReceiver = this.b[i].e;
            imageReceiver.N0 = true;
            imageReceiver.o0(nm.M(12.0f));
            this.b[i].a = new sd0((ule) null);
            this.b[i].a.s(nm.M(12.0f));
            ge0[] ge0VarArr2 = this.c;
            ?? obj2 = new Object();
            ge0VarArr2[i] = obj2;
            obj2.e = new ImageReceiver(view);
            ImageReceiver imageReceiver2 = this.c[i].e;
            imageReceiver2.N0 = true;
            imageReceiver2.o0(nm.M(12.0f));
            this.c[i].a = new sd0((ule) null);
            this.c[i].a.s(nm.M(12.0f));
        }
        this.m = z;
        this.i.setColor(0);
        this.i.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    public final void a(boolean z, boolean z2) {
        ge0[] ge0VarArr;
        ge0[] ge0VarArr2;
        if (this.d && z) {
            ge0[] ge0VarArr3 = new ge0[3];
            int i = 0;
            boolean z3 = false;
            while (true) {
                ge0VarArr = this.b;
                ge0VarArr2 = this.c;
                if (i >= 3) {
                    break;
                }
                ge0VarArr3[i] = ge0VarArr[i];
                ge0 ge0Var = ge0VarArr[i];
                long j = ge0Var.g;
                ge0 ge0Var2 = ge0VarArr2[i];
                if (j != ge0Var2.g) {
                    z3 = true;
                } else {
                    ge0Var.d = ge0Var2.d;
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
                        if (ge0VarArr[i3].g == ge0VarArr2[i2].g) {
                            ge0VarArr3[i3] = null;
                            if (i2 == i3) {
                                ge0 ge0Var3 = ge0VarArr2[i2];
                                ge0Var3.i = -1;
                                ti5 ti5Var = ge0Var3.b;
                                ge0 ge0Var4 = ge0VarArr[i2];
                                ge0Var3.b = ge0Var4.b;
                                ge0Var4.b = ti5Var;
                            } else {
                                ge0 ge0Var5 = ge0VarArr2[i2];
                                ge0Var5.i = 2;
                                ge0Var5.j = i3;
                            }
                        } else {
                            i3++;
                        }
                    } else {
                        ge0VarArr2[i2].i = 0;
                        break;
                    }
                }
            }
            for (int i4 = 0; i4 < 3; i4++) {
                ge0 ge0Var6 = ge0VarArr3[i4];
                if (ge0Var6 != null) {
                    ge0Var6.i = 1;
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
                this.f.setInterpolator(i63.f);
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
        return nm.M(f);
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
            M = nm.M(12.0f);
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
                M = nm.M(f);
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
                yle.E0().a(0.0f);
            }
        }
    }

    public final void g(android.graphics.Canvas r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.he0.g(android.graphics.Canvas):void");
    }

    public final void h(int i) {
        sd0 sd0Var;
        sd0 sd0Var2;
        for (int i2 = 0; i2 < 3; i2++) {
            ge0 ge0Var = this.b[i2];
            if (ge0Var != null && (sd0Var2 = ge0Var.a) != null) {
                sd0Var2.s(i);
            }
            ge0 ge0Var2 = this.c[i2];
            if (ge0Var2 != null && (sd0Var = ge0Var2.a) != null) {
                sd0Var.s(i);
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
        k2d k2dVar;
        bxb bxbVar;
        ge0[] ge0VarArr = this.c;
        ge0 ge0Var = ge0VarArr[i];
        ge0Var.g = 0L;
        ge0Var.f = null;
        if (tLObject == null) {
            ge0Var.e.e0(null);
            d();
            return;
        }
        ge0Var.d = -1L;
        ge0Var.h = tLObject;
        if (tLObject instanceof u3c) {
            u3c u3cVar = (u3c) tLObject;
            ge0Var.f = u3cVar;
            long G1 = dc7.G1(u3cVar.peer);
            if (gj3.D(G1)) {
                k2dVar = mk7.w1(i2).b2(Long.valueOf(G1));
                ge0VarArr[i].a.p(k2dVar);
                bxbVar = null;
            } else {
                bxb O0 = mk7.w1(i2).O0(Long.valueOf(-G1));
                ge0VarArr[i].a.o(O0);
                bxbVar = O0;
                k2dVar = null;
            }
            if (this.k == 4) {
                if (G1 == t9f.h(j5.a(i2).a).e()) {
                    ge0VarArr[i].d = 0L;
                } else if (this.m) {
                    ge0VarArr[i].d = u3cVar.lastActiveDate;
                } else {
                    ge0VarArr[i].d = u3cVar.active_date;
                }
            } else {
                ge0VarArr[i].d = u3cVar.active_date;
            }
            ge0VarArr[i].g = G1;
        } else if (tLObject instanceof k2d) {
            k2d k2dVar2 = (k2d) tLObject;
            if (k2dVar2.self && this.a) {
                ge0Var.a.f(1);
                ge0VarArr[i].a.p = 0.6f;
            } else {
                ge0Var.a.f(0);
                sd0 sd0Var = ge0VarArr[i].a;
                sd0Var.p = 1.0f;
                sd0Var.p(k2dVar2);
            }
            ge0VarArr[i].g = k2dVar2.id;
            k2dVar = k2dVar2;
            bxbVar = null;
        } else if (tLObject instanceof bxb) {
            bxbVar = (bxb) tLObject;
            ge0Var.a.f(0);
            sd0 sd0Var2 = ge0VarArr[i].a;
            sd0Var2.p = 1.0f;
            sd0Var2.o(bxbVar);
            ge0VarArr[i].g = -bxbVar.id;
            k2dVar = null;
        } else {
            k2dVar = null;
            bxbVar = null;
        }
        int b = b();
        if (tLObject instanceof TL_stories.StoryItem) {
            TL_stories.StoryItem storyItem = (TL_stories.StoryItem) tLObject;
            ge0VarArr[i].g = storyItem.id;
            TLRPC.MessageMedia messageMedia = storyItem.media;
            TLRPC.Document document = messageMedia.document;
            if (document != null) {
                TLRPC.PhotoSize y = pg4.y(document.thumbs, 50, true, null, false);
                ge0VarArr[i].e.X(au5.c(pg4.y(storyItem.media.document.thumbs, 50, true, y, true), storyItem.media.document), sh4.o(b, b, "_"), au5.c(y, storyItem.media.document), sh4.o(b, b, "_"), null, 0L, null, storyItem, 0);
            } else {
                TLRPC.Photo photo = messageMedia.photo;
                if (photo != null) {
                    TLRPC.PhotoSize y2 = pg4.y(photo.sizes, 50, true, null, false);
                    ge0VarArr[i].e.X(au5.i(pg4.y(storyItem.media.photo.sizes, 50, true, y2, true), storyItem.media.photo), sh4.o(b, b, "_"), au5.i(y2, storyItem.media.photo), sh4.o(b, b, "_"), null, 0L, null, storyItem, 0);
                }
            }
        } else if (k2dVar != null) {
            if (k2dVar.self && this.a) {
                ge0 ge0Var2 = ge0VarArr[i];
                ge0Var2.e.e0(ge0Var2.a);
            } else {
                ge0 ge0Var3 = ge0VarArr[i];
                ge0Var3.e.S(k2dVar, ge0Var3.a, null);
            }
        } else {
            ge0 ge0Var4 = ge0VarArr[i];
            ge0Var4.e.S(bxbVar, ge0Var4.a, null);
        }
        ge0VarArr[i].e.o0(b / 2);
        float f = b;
        ge0VarArr[i].e.g0(0.0f, 0.0f, f, f);
        d();
    }

    public final void k() {
        for (int i = 0; i < 3; i++) {
            ge0[] ge0VarArr = this.b;
            ge0 ge0Var = ge0VarArr[i];
            ge0[] ge0VarArr2 = this.c;
            ge0VarArr[i] = ge0VarArr2[i];
            ge0VarArr2[i] = ge0Var;
        }
    }
}
