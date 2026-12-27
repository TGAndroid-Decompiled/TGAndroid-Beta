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
public final class af0 {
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
    public opb y;
    public final Random z;
    public final ze0[] b = new ze0[3];
    public final ze0[] c = new ze0[3];
    public float e = 1.0f;
    public final Paint h = new Paint(1);
    public final Paint i = new Paint(1);
    public int q = an.M(1.67f);
    public float t = 0.8f;
    public float u = 1.0f;
    public short v = 220;

    public af0(View view, boolean z) {
        d93 d93Var = d93.f;
        this.z = new Random();
        this.r = view;
        for (int i = 0; i < 3; i++) {
            ze0[] ze0VarArr = this.b;
            ?? obj = new Object();
            ze0VarArr[i] = obj;
            obj.e = new ImageReceiver(view);
            ImageReceiver imageReceiver = this.b[i].e;
            imageReceiver.N0 = true;
            imageReceiver.p0(an.M(12.0f));
            this.b[i].a = new je0((krd) null);
            this.b[i].a.s(an.M(12.0f));
            ze0[] ze0VarArr2 = this.c;
            ?? obj2 = new Object();
            ze0VarArr2[i] = obj2;
            obj2.e = new ImageReceiver(view);
            ImageReceiver imageReceiver2 = this.c[i].e;
            imageReceiver2.N0 = true;
            imageReceiver2.p0(an.M(12.0f));
            this.c[i].a = new je0((krd) null);
            this.c[i].a.s(an.M(12.0f));
        }
        this.m = z;
        this.i.setColor(0);
        this.i.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    public final void a(boolean z, boolean z2) {
        ze0[] ze0VarArr;
        ze0[] ze0VarArr2;
        if (this.d && z) {
            ze0[] ze0VarArr3 = new ze0[3];
            int i = 0;
            boolean z3 = false;
            while (true) {
                ze0VarArr = this.b;
                ze0VarArr2 = this.c;
                if (i >= 3) {
                    break;
                }
                ze0VarArr3[i] = ze0VarArr[i];
                ze0 ze0Var = ze0VarArr[i];
                long j = ze0Var.g;
                ze0 ze0Var2 = ze0VarArr2[i];
                if (j != ze0Var2.g) {
                    z3 = true;
                } else {
                    ze0Var.d = ze0Var2.d;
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
                        if (ze0VarArr[i3].g == ze0VarArr2[i2].g) {
                            ze0VarArr3[i3] = null;
                            if (i2 == i3) {
                                ze0 ze0Var3 = ze0VarArr2[i2];
                                ze0Var3.i = -1;
                                co5 co5Var = ze0Var3.b;
                                ze0 ze0Var4 = ze0VarArr[i2];
                                ze0Var3.b = ze0Var4.b;
                                ze0Var4.b = co5Var;
                            } else {
                                ze0 ze0Var5 = ze0VarArr2[i2];
                                ze0Var5.i = 2;
                                ze0Var5.j = i3;
                            }
                        } else {
                            i3++;
                        }
                    } else {
                        ze0VarArr2[i2].i = 0;
                        break;
                    }
                }
            }
            for (int i4 = 0; i4 < 3; i4++) {
                ze0 ze0Var6 = ze0VarArr3[i4];
                if (ze0Var6 != null) {
                    ze0Var6.i = 1;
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
                this.f.addListener(new g0(this, (byte) 22));
                this.f.setDuration(this.v);
                this.f.setInterpolator(d93.f);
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
        return an.M(f);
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
            M = an.M(12.0f);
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
                M = an.M(f);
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
                ord.E0().a(0.0f);
            }
        }
    }

    public final void g(android.graphics.Canvas r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.af0.g(android.graphics.Canvas):void");
    }

    public final void h(int i) {
        je0 je0Var;
        je0 je0Var2;
        for (int i2 = 0; i2 < 3; i2++) {
            ze0 ze0Var = this.b[i2];
            if (ze0Var != null && (je0Var2 = ze0Var.a) != null) {
                je0Var2.s(i);
            }
            ze0 ze0Var2 = this.c[i2];
            if (ze0Var2 != null && (je0Var = ze0Var2.a) != null) {
                je0Var.s(i);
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
        ze0[] ze0VarArr = this.c;
        ze0 ze0Var = ze0VarArr[i];
        ze0Var.g = 0L;
        ze0Var.f = null;
        if (tLObject == null) {
            ze0Var.e.f0(null);
            d();
            return;
        }
        ze0Var.d = -1L;
        ze0Var.h = tLObject;
        if (tLObject instanceof TLRPC.GroupCallParticipant) {
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) tLObject;
            ze0Var.f = groupCallParticipant;
            long F1 = vh7.F1(groupCallParticipant.peer);
            if (dm3.D(F1)) {
                user = kq7.w1(i2).b2(Long.valueOf(F1));
                ze0VarArr[i].a.q(user);
                chat = null;
            } else {
                TLRPC.Chat O0 = kq7.w1(i2).O0(Long.valueOf(-F1));
                ze0VarArr[i].a.p(O0);
                chat = O0;
                user = null;
            }
            if (this.k == 4) {
                if (F1 == mfe.h(k5.a(i2).a).e()) {
                    ze0VarArr[i].d = 0L;
                } else if (this.m) {
                    ze0VarArr[i].d = groupCallParticipant.lastActiveDate;
                } else {
                    ze0VarArr[i].d = groupCallParticipant.active_date;
                }
            } else {
                ze0VarArr[i].d = groupCallParticipant.active_date;
            }
            ze0VarArr[i].g = F1;
        } else if (tLObject instanceof TLRPC.User) {
            TLRPC.User user2 = (TLRPC.User) tLObject;
            if (user2.self && this.a) {
                ze0Var.a.f(1);
                ze0VarArr[i].a.p = 0.6f;
            } else {
                ze0Var.a.f(0);
                je0 je0Var = ze0VarArr[i].a;
                je0Var.p = 1.0f;
                je0Var.q(user2);
            }
            ze0VarArr[i].g = user2.id;
            user = user2;
            chat = null;
        } else if (tLObject instanceof TLRPC.Chat) {
            chat = (TLRPC.Chat) tLObject;
            ze0Var.a.f(0);
            je0 je0Var2 = ze0VarArr[i].a;
            je0Var2.p = 1.0f;
            je0Var2.p(chat);
            ze0VarArr[i].g = -chat.id;
            user = null;
        } else {
            user = null;
            chat = null;
        }
        int b = b();
        if (tLObject instanceof TL_stories.StoryItem) {
            TL_stories.StoryItem storyItem = (TL_stories.StoryItem) tLObject;
            ze0VarArr[i].g = storyItem.id;
            TLRPC.MessageMedia messageMedia = storyItem.media;
            TLRPC.Document document = messageMedia.document;
            if (document != null) {
                TLRPC.PhotoSize y = hk4.y(document.thumbs, 50, true, null, false);
                ze0VarArr[i].e.Y(oz5.c(hk4.y(storyItem.media.document.thumbs, 50, true, y, true), storyItem.media.document), kl4.o(b, b, "_"), oz5.c(y, storyItem.media.document), kl4.o(b, b, "_"), null, 0L, null, storyItem, 0);
            } else {
                TLRPC.Photo photo = messageMedia.photo;
                if (photo != null) {
                    TLRPC.PhotoSize y2 = hk4.y(photo.sizes, 50, true, null, false);
                    ze0VarArr[i].e.Y(oz5.i(hk4.y(storyItem.media.photo.sizes, 50, true, y2, true), storyItem.media.photo), kl4.o(b, b, "_"), oz5.i(y2, storyItem.media.photo), kl4.o(b, b, "_"), null, 0L, null, storyItem, 0);
                }
            }
        } else if (user != null) {
            if (user.self && this.a) {
                ze0 ze0Var2 = ze0VarArr[i];
                ze0Var2.e.f0(ze0Var2.a);
            } else {
                ze0 ze0Var3 = ze0VarArr[i];
                ze0Var3.e.T(user, ze0Var3.a, null);
            }
        } else {
            ze0 ze0Var4 = ze0VarArr[i];
            ze0Var4.e.T(chat, ze0Var4.a, null);
        }
        ze0VarArr[i].e.p0(b / 2);
        float f = b;
        ze0VarArr[i].e.h0(0.0f, 0.0f, f, f);
        d();
    }

    public final void k() {
        for (int i = 0; i < 3; i++) {
            ze0[] ze0VarArr = this.b;
            ze0 ze0Var = ze0VarArr[i];
            ze0[] ze0VarArr2 = this.c;
            ze0VarArr[i] = ze0VarArr2[i];
            ze0VarArr2[i] = ze0Var;
        }
    }
}
