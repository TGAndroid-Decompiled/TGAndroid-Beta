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
    public wnb y;
    public final Random z;
    public final be0[] b = new be0[3];
    public final be0[] c = new be0[3];
    public float e = 1.0f;
    public final Paint h = new Paint(1);
    public final Paint i = new Paint(1);
    public int q = cm.M(1.67f);
    public float t = 0.8f;
    public float u = 1.0f;
    public short v = 220;

    public ce0(View view, boolean z) {
        i83 i83Var = i83.f;
        this.z = new Random();
        this.r = view;
        for (int i = 0; i < 3; i++) {
            be0[] be0VarArr = this.b;
            ?? obj = new Object();
            be0VarArr[i] = obj;
            obj.e = new ImageReceiver(view);
            ImageReceiver imageReceiver = this.b[i].e;
            imageReceiver.N0 = true;
            imageReceiver.p0(cm.M(12.0f));
            this.b[i].a = new ld0((f6c) null);
            this.b[i].a.s(cm.M(12.0f));
            be0[] be0VarArr2 = this.c;
            ?? obj2 = new Object();
            be0VarArr2[i] = obj2;
            obj2.e = new ImageReceiver(view);
            ImageReceiver imageReceiver2 = this.c[i].e;
            imageReceiver2.N0 = true;
            imageReceiver2.p0(cm.M(12.0f));
            this.c[i].a = new ld0((f6c) null);
            this.c[i].a.s(cm.M(12.0f));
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
                                en5 en5Var = be0Var3.b;
                                be0 be0Var4 = be0VarArr[i2];
                                be0Var3.b = be0Var4.b;
                                be0Var4.b = en5Var;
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
                ofFloat.addUpdateListener(new f0(this, (byte) 13));
                this.f.addListener(new g0(this, (byte) 20));
                this.f.setDuration(this.v);
                this.f.setInterpolator(i83.f);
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
        return cm.M(f);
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
            M = cm.M(12.0f);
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
                M = cm.M(f);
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
                j6c.D0().a(0.0f);
            }
        }
    }

    public final void g(android.graphics.Canvas r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ce0.g(android.graphics.Canvas):void");
    }

    public final void h(int i) {
        ld0 ld0Var;
        ld0 ld0Var2;
        for (int i2 = 0; i2 < 3; i2++) {
            be0 be0Var = this.b[i2];
            if (be0Var != null && (ld0Var2 = be0Var.a) != null) {
                ld0Var2.s(i);
            }
            be0 be0Var2 = this.c[i2];
            if (be0Var2 != null && (ld0Var = be0Var2.a) != null) {
                ld0Var.s(i);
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
        be0[] be0VarArr = this.c;
        be0 be0Var = be0VarArr[i];
        be0Var.g = 0L;
        be0Var.f = null;
        if (tLObject == null) {
            be0Var.e.f0(null);
            d();
            return;
        }
        be0Var.d = -1L;
        be0Var.h = tLObject;
        if (tLObject instanceof TLRPC.GroupCallParticipant) {
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) tLObject;
            be0Var.f = groupCallParticipant;
            long C1 = ug7.C1(groupCallParticipant.peer);
            if (gl3.D(C1)) {
                user = ep7.s1(i2).X1(Long.valueOf(C1));
                be0VarArr[i].a.q(user);
                chat = null;
            } else {
                TLRPC.Chat M0 = ep7.s1(i2).M0(Long.valueOf(-C1));
                be0VarArr[i].a.p(M0);
                chat = M0;
                user = null;
            }
            if (this.k == 4) {
                if (C1 == ztc.h(k5.a(i2).a).e()) {
                    be0VarArr[i].d = 0L;
                } else if (this.m) {
                    be0VarArr[i].d = groupCallParticipant.lastActiveDate;
                } else {
                    be0VarArr[i].d = groupCallParticipant.active_date;
                }
            } else {
                be0VarArr[i].d = groupCallParticipant.active_date;
            }
            be0VarArr[i].g = C1;
        } else if (tLObject instanceof TLRPC.User) {
            TLRPC.User user2 = (TLRPC.User) tLObject;
            if (user2.self && this.a) {
                be0Var.a.f(1);
                be0VarArr[i].a.p = 0.6f;
            } else {
                be0Var.a.f(0);
                ld0 ld0Var = be0VarArr[i].a;
                ld0Var.p = 1.0f;
                ld0Var.q(user2);
            }
            be0VarArr[i].g = user2.id;
            user = user2;
            chat = null;
        } else if (tLObject instanceof TLRPC.Chat) {
            chat = (TLRPC.Chat) tLObject;
            be0Var.a.f(0);
            ld0 ld0Var2 = be0VarArr[i].a;
            ld0Var2.p = 1.0f;
            ld0Var2.p(chat);
            be0VarArr[i].g = -chat.id;
            user = null;
        } else {
            user = null;
            chat = null;
        }
        int b = b();
        if (tLObject instanceof TL_stories.StoryItem) {
            TL_stories.StoryItem storyItem = (TL_stories.StoryItem) tLObject;
            be0VarArr[i].g = storyItem.id;
            TLRPC.MessageMedia messageMedia = storyItem.media;
            TLRPC.Document document = messageMedia.document;
            if (document != null) {
                TLRPC.PhotoSize x = kj4.x(document.thumbs, 50, true, null, false);
                be0VarArr[i].e.Y(qy5.c(kj4.x(storyItem.media.document.thumbs, 50, true, x, true), storyItem.media.document), nk4.o(b, b, "_"), qy5.c(x, storyItem.media.document), nk4.o(b, b, "_"), null, 0L, null, storyItem, 0);
            } else {
                TLRPC.Photo photo = messageMedia.photo;
                if (photo != null) {
                    TLRPC.PhotoSize x2 = kj4.x(photo.sizes, 50, true, null, false);
                    be0VarArr[i].e.Y(qy5.i(kj4.x(storyItem.media.photo.sizes, 50, true, x2, true), storyItem.media.photo), nk4.o(b, b, "_"), qy5.i(x2, storyItem.media.photo), nk4.o(b, b, "_"), null, 0L, null, storyItem, 0);
                }
            }
        } else if (user != null) {
            if (user.self && this.a) {
                be0 be0Var2 = be0VarArr[i];
                be0Var2.e.f0(be0Var2.a);
            } else {
                be0 be0Var3 = be0VarArr[i];
                be0Var3.e.T(user, be0Var3.a, null);
            }
        } else {
            be0 be0Var4 = be0VarArr[i];
            be0Var4.e.T(chat, be0Var4.a, null);
        }
        be0VarArr[i].e.p0(b / 2);
        float f = b;
        be0VarArr[i].e.h0(0.0f, 0.0f, f, f);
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
