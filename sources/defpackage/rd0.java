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
public final class rd0 {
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
    public fgb y;
    public final Random z;
    public final qd0[] b = new qd0[3];
    public final qd0[] c = new qd0[3];
    public float e = 1.0f;
    public final Paint h = new Paint(1);
    public final Paint i = new Paint(1);
    public int q = bm.M(1.67f);
    public float t = 0.8f;
    public float u = 1.0f;
    public short v = 220;

    public rd0(View view, boolean z) {
        f73 f73Var = f73.f;
        this.z = new Random();
        this.r = view;
        for (int i = 0; i < 3; i++) {
            qd0[] qd0VarArr = this.b;
            ?? obj = new Object();
            qd0VarArr[i] = obj;
            obj.e = new ImageReceiver(view);
            ImageReceiver imageReceiver = this.b[i].e;
            imageReceiver.K0 = true;
            imageReceiver.q0(bm.M(12.0f));
            this.b[i].a = new ad0((cyb) null);
            this.b[i].a.s(bm.M(12.0f));
            qd0[] qd0VarArr2 = this.c;
            ?? obj2 = new Object();
            qd0VarArr2[i] = obj2;
            obj2.e = new ImageReceiver(view);
            ImageReceiver imageReceiver2 = this.c[i].e;
            imageReceiver2.K0 = true;
            imageReceiver2.q0(bm.M(12.0f));
            this.c[i].a = new ad0((cyb) null);
            this.c[i].a.s(bm.M(12.0f));
        }
        this.m = z;
        this.i.setColor(0);
        this.i.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    public final void a(boolean z, boolean z2) {
        qd0[] qd0VarArr;
        qd0[] qd0VarArr2;
        if (this.d && z) {
            qd0[] qd0VarArr3 = new qd0[3];
            int i = 0;
            boolean z3 = false;
            while (true) {
                qd0VarArr = this.b;
                qd0VarArr2 = this.c;
                if (i >= 3) {
                    break;
                }
                qd0VarArr3[i] = qd0VarArr[i];
                qd0 qd0Var = qd0VarArr[i];
                long j = qd0Var.g;
                qd0 qd0Var2 = qd0VarArr2[i];
                if (j != qd0Var2.g) {
                    z3 = true;
                } else {
                    qd0Var.d = qd0Var2.d;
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
                        if (qd0VarArr[i3].g == qd0VarArr2[i2].g) {
                            qd0VarArr3[i3] = null;
                            if (i2 == i3) {
                                qd0 qd0Var3 = qd0VarArr2[i2];
                                qd0Var3.i = -1;
                                li5 li5Var = qd0Var3.b;
                                qd0 qd0Var4 = qd0VarArr[i2];
                                qd0Var3.b = qd0Var4.b;
                                qd0Var4.b = li5Var;
                            } else {
                                qd0 qd0Var5 = qd0VarArr2[i2];
                                qd0Var5.i = 2;
                                qd0Var5.j = i3;
                            }
                        } else {
                            i3++;
                        }
                    } else {
                        qd0VarArr2[i2].i = 0;
                        break;
                    }
                }
            }
            for (int i4 = 0; i4 < 3; i4++) {
                qd0 qd0Var6 = qd0VarArr3[i4];
                if (qd0Var6 != null) {
                    qd0Var6.i = 1;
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
                ofFloat.addUpdateListener(new g0(this, (byte) 13));
                this.f.addListener(new h0(this, (byte) 20));
                this.f.setDuration(this.v);
                this.f.setInterpolator(f73.f);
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
        return bm.M(f);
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
            M = bm.M(12.0f);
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
                M = bm.M(f);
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
                this.b[i].e.I();
                this.c[i].e.I();
            }
        }
    }

    public final void f() {
        if (this.B) {
            this.B = false;
            this.d = false;
            for (int i = 0; i < 3; i++) {
                this.b[i].e.K();
                this.c[i].e.K();
            }
            if (this.k == 3) {
                gyb.D0().a(0.0f);
            }
        }
    }

    public final void g(android.graphics.Canvas r39) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rd0.g(android.graphics.Canvas):void");
    }

    public final void h(int i) {
        ad0 ad0Var;
        ad0 ad0Var2;
        for (int i2 = 0; i2 < 3; i2++) {
            qd0 qd0Var = this.b[i2];
            if (qd0Var != null && (ad0Var2 = qd0Var.a) != null) {
                ad0Var2.s(i);
            }
            qd0 qd0Var2 = this.c[i2];
            if (qd0Var2 != null && (ad0Var = qd0Var2.a) != null) {
                ad0Var.s(i);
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
        TLRPC.User user;
        TLRPC.Chat chat;
        qd0[] qd0VarArr = this.c;
        qd0 qd0Var = qd0VarArr[i];
        qd0Var.g = 0L;
        qd0Var.f = null;
        if (tLObject == null) {
            qd0Var.e.g0(null);
            d();
            return;
        }
        qd0Var.d = -1L;
        qd0Var.h = tLObject;
        if (tLObject instanceof TLRPC.GroupCallParticipant) {
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) tLObject;
            qd0Var.f = groupCallParticipant;
            long C1 = db7.C1(groupCallParticipant.peer);
            if (si3.D(C1)) {
                user = oj7.s1(i2).X1(Long.valueOf(C1));
                qd0VarArr[i].a.q(user);
                chat = null;
            } else {
                TLRPC.Chat M0 = oj7.s1(i2).M0(Long.valueOf(-C1));
                qd0VarArr[i].a.p(M0);
                chat = M0;
                user = null;
            }
            if (this.k == 4) {
                if (C1 == ilc.h(k5.a(i2).a).e()) {
                    qd0VarArr[i].d = 0L;
                } else if (this.m) {
                    qd0VarArr[i].d = groupCallParticipant.lastActiveDate;
                } else {
                    qd0VarArr[i].d = groupCallParticipant.active_date;
                }
            } else {
                qd0VarArr[i].d = groupCallParticipant.active_date;
            }
            qd0VarArr[i].g = C1;
        } else if (tLObject instanceof TLRPC.User) {
            TLRPC.User user2 = (TLRPC.User) tLObject;
            if (user2.self && this.a) {
                qd0Var.a.f(1);
                qd0VarArr[i].a.p = 0.6f;
            } else {
                qd0Var.a.f(0);
                ad0 ad0Var = qd0VarArr[i].a;
                ad0Var.p = 1.0f;
                ad0Var.q(user2);
            }
            qd0VarArr[i].g = user2.id;
            user = user2;
            chat = null;
        } else if (tLObject instanceof TLRPC.Chat) {
            chat = (TLRPC.Chat) tLObject;
            qd0Var.a.f(0);
            ad0 ad0Var2 = qd0VarArr[i].a;
            ad0Var2.p = 1.0f;
            ad0Var2.p(chat);
            qd0VarArr[i].g = -chat.id;
            user = null;
        } else {
            user = null;
            chat = null;
        }
        int b = b();
        if (tLObject instanceof TL_stories.StoryItem) {
            TL_stories.StoryItem storyItem = (TL_stories.StoryItem) tLObject;
            qd0VarArr[i].g = storyItem.id;
            TLRPC.MessageMedia messageMedia = storyItem.media;
            TLRPC.Document document = messageMedia.document;
            if (document != null) {
                TLRPC.PhotoSize x = xf4.x(document.thumbs, 50, true, null, false);
                qd0VarArr[i].e.Z(vt5.c(xf4.x(storyItem.media.document.thumbs, 50, true, x, true), storyItem.media.document), jo4.m(b, b, "_"), vt5.c(x, storyItem.media.document), jo4.m(b, b, "_"), null, 0L, null, storyItem, 0);
            } else {
                TLRPC.Photo photo = messageMedia.photo;
                if (photo != null) {
                    TLRPC.PhotoSize x2 = xf4.x(photo.sizes, 50, true, null, false);
                    qd0VarArr[i].e.Z(vt5.i(xf4.x(storyItem.media.photo.sizes, 50, true, x2, true), storyItem.media.photo), jo4.m(b, b, "_"), vt5.i(x2, storyItem.media.photo), jo4.m(b, b, "_"), null, 0L, null, storyItem, 0);
                }
            }
        } else if (user != null) {
            if (user.self && this.a) {
                qd0 qd0Var2 = qd0VarArr[i];
                qd0Var2.e.g0(qd0Var2.a);
            } else {
                qd0 qd0Var3 = qd0VarArr[i];
                qd0Var3.e.U(user, qd0Var3.a, null);
            }
        } else {
            qd0 qd0Var4 = qd0VarArr[i];
            qd0Var4.e.U(chat, qd0Var4.a, null);
        }
        qd0VarArr[i].e.q0(b / 2);
        float f = b;
        qd0VarArr[i].e.i0(0.0f, 0.0f, f, f);
        d();
    }

    public final void k() {
        for (int i = 0; i < 3; i++) {
            qd0[] qd0VarArr = this.b;
            qd0 qd0Var = qd0VarArr[i];
            qd0[] qd0VarArr2 = this.c;
            qd0VarArr[i] = qd0VarArr2[i];
            qd0VarArr2[i] = qd0Var;
        }
    }
}
