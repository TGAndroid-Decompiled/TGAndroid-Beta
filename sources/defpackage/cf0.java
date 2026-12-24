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
public final class cf0 {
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
    public vpb y;
    public final Random z;
    public final bf0[] b = new bf0[3];
    public final bf0[] c = new bf0[3];
    public float e = 1.0f;
    public final Paint h = new Paint(1);
    public final Paint i = new Paint(1);
    public int q = cn.M(1.67f);
    public float t = 0.8f;
    public float u = 1.0f;
    public short v = 220;

    public cf0(View view, boolean z) {
        m93 m93Var = m93.f;
        this.z = new Random();
        this.r = view;
        for (int i = 0; i < 3; i++) {
            bf0[] bf0VarArr = this.b;
            ?? obj = new Object();
            bf0VarArr[i] = obj;
            obj.e = new ImageReceiver(view);
            ImageReceiver imageReceiver = this.b[i].e;
            imageReceiver.N0 = true;
            imageReceiver.p0(cn.M(12.0f));
            this.b[i].a = new le0((h8c) null);
            this.b[i].a.s(cn.M(12.0f));
            bf0[] bf0VarArr2 = this.c;
            ?? obj2 = new Object();
            bf0VarArr2[i] = obj2;
            obj2.e = new ImageReceiver(view);
            ImageReceiver imageReceiver2 = this.c[i].e;
            imageReceiver2.N0 = true;
            imageReceiver2.p0(cn.M(12.0f));
            this.c[i].a = new le0((h8c) null);
            this.c[i].a.s(cn.M(12.0f));
        }
        this.m = z;
        this.i.setColor(0);
        this.i.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    public final void a(boolean z, boolean z2) {
        bf0[] bf0VarArr;
        bf0[] bf0VarArr2;
        if (this.d && z) {
            bf0[] bf0VarArr3 = new bf0[3];
            int i = 0;
            boolean z3 = false;
            while (true) {
                bf0VarArr = this.b;
                bf0VarArr2 = this.c;
                if (i >= 3) {
                    break;
                }
                bf0VarArr3[i] = bf0VarArr[i];
                bf0 bf0Var = bf0VarArr[i];
                long j = bf0Var.g;
                bf0 bf0Var2 = bf0VarArr2[i];
                if (j != bf0Var2.g) {
                    z3 = true;
                } else {
                    bf0Var.d = bf0Var2.d;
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
                        if (bf0VarArr[i3].g == bf0VarArr2[i2].g) {
                            bf0VarArr3[i3] = null;
                            if (i2 == i3) {
                                bf0 bf0Var3 = bf0VarArr2[i2];
                                bf0Var3.i = -1;
                                lo5 lo5Var = bf0Var3.b;
                                bf0 bf0Var4 = bf0VarArr[i2];
                                bf0Var3.b = bf0Var4.b;
                                bf0Var4.b = lo5Var;
                            } else {
                                bf0 bf0Var5 = bf0VarArr2[i2];
                                bf0Var5.i = 2;
                                bf0Var5.j = i3;
                            }
                        } else {
                            i3++;
                        }
                    } else {
                        bf0VarArr2[i2].i = 0;
                        break;
                    }
                }
            }
            for (int i4 = 0; i4 < 3; i4++) {
                bf0 bf0Var6 = bf0VarArr3[i4];
                if (bf0Var6 != null) {
                    bf0Var6.i = 1;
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
                this.f.setInterpolator(m93.f);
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
        return cn.M(f);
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
            M = cn.M(12.0f);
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
                M = cn.M(f);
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
                l8c.E0().a(0.0f);
            }
        }
    }

    public final void g(android.graphics.Canvas r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cf0.g(android.graphics.Canvas):void");
    }

    public final void h(int i) {
        le0 le0Var;
        le0 le0Var2;
        for (int i2 = 0; i2 < 3; i2++) {
            bf0 bf0Var = this.b[i2];
            if (bf0Var != null && (le0Var2 = bf0Var.a) != null) {
                le0Var2.s(i);
            }
            bf0 bf0Var2 = this.c[i2];
            if (bf0Var2 != null && (le0Var = bf0Var2.a) != null) {
                le0Var.s(i);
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
        bf0[] bf0VarArr = this.c;
        bf0 bf0Var = bf0VarArr[i];
        bf0Var.g = 0L;
        bf0Var.f = null;
        if (tLObject == null) {
            bf0Var.e.f0(null);
            d();
            return;
        }
        bf0Var.d = -1L;
        bf0Var.h = tLObject;
        if (tLObject instanceof TLRPC.GroupCallParticipant) {
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) tLObject;
            bf0Var.f = groupCallParticipant;
            long F1 = fi7.F1(groupCallParticipant.peer);
            if (km3.D(F1)) {
                user = pq7.v1(i2).a2(Long.valueOf(F1));
                bf0VarArr[i].a.q(user);
                chat = null;
            } else {
                TLRPC.Chat N0 = pq7.v1(i2).N0(Long.valueOf(-F1));
                bf0VarArr[i].a.p(N0);
                chat = N0;
                user = null;
            }
            if (this.k == 4) {
                if (F1 == hwc.h(k5.a(i2).a).e()) {
                    bf0VarArr[i].d = 0L;
                } else if (this.m) {
                    bf0VarArr[i].d = groupCallParticipant.lastActiveDate;
                } else {
                    bf0VarArr[i].d = groupCallParticipant.active_date;
                }
            } else {
                bf0VarArr[i].d = groupCallParticipant.active_date;
            }
            bf0VarArr[i].g = F1;
        } else if (tLObject instanceof TLRPC.User) {
            TLRPC.User user2 = (TLRPC.User) tLObject;
            if (user2.self && this.a) {
                bf0Var.a.f(1);
                bf0VarArr[i].a.p = 0.6f;
            } else {
                bf0Var.a.f(0);
                le0 le0Var = bf0VarArr[i].a;
                le0Var.p = 1.0f;
                le0Var.q(user2);
            }
            bf0VarArr[i].g = user2.id;
            user = user2;
            chat = null;
        } else if (tLObject instanceof TLRPC.Chat) {
            chat = (TLRPC.Chat) tLObject;
            bf0Var.a.f(0);
            le0 le0Var2 = bf0VarArr[i].a;
            le0Var2.p = 1.0f;
            le0Var2.p(chat);
            bf0VarArr[i].g = -chat.id;
            user = null;
        } else {
            user = null;
            chat = null;
        }
        int b = b();
        if (tLObject instanceof TL_stories.StoryItem) {
            TL_stories.StoryItem storyItem = (TL_stories.StoryItem) tLObject;
            bf0VarArr[i].g = storyItem.id;
            TLRPC.MessageMedia messageMedia = storyItem.media;
            TLRPC.Document document = messageMedia.document;
            if (document != null) {
                TLRPC.PhotoSize y = ok4.y(document.thumbs, 50, true, null, false);
                bf0VarArr[i].e.Y(xz5.c(ok4.y(storyItem.media.document.thumbs, 50, true, y, true), storyItem.media.document), rl4.o(b, b, "_"), xz5.c(y, storyItem.media.document), rl4.o(b, b, "_"), null, 0L, null, storyItem, 0);
            } else {
                TLRPC.Photo photo = messageMedia.photo;
                if (photo != null) {
                    TLRPC.PhotoSize y2 = ok4.y(photo.sizes, 50, true, null, false);
                    bf0VarArr[i].e.Y(xz5.i(ok4.y(storyItem.media.photo.sizes, 50, true, y2, true), storyItem.media.photo), rl4.o(b, b, "_"), xz5.i(y2, storyItem.media.photo), rl4.o(b, b, "_"), null, 0L, null, storyItem, 0);
                }
            }
        } else if (user != null) {
            if (user.self && this.a) {
                bf0 bf0Var2 = bf0VarArr[i];
                bf0Var2.e.f0(bf0Var2.a);
            } else {
                bf0 bf0Var3 = bf0VarArr[i];
                bf0Var3.e.T(user, bf0Var3.a, null);
            }
        } else {
            bf0 bf0Var4 = bf0VarArr[i];
            bf0Var4.e.T(chat, bf0Var4.a, null);
        }
        bf0VarArr[i].e.p0(b / 2);
        float f = b;
        bf0VarArr[i].e.h0(0.0f, 0.0f, f, f);
        d();
    }

    public final void k() {
        for (int i = 0; i < 3; i++) {
            bf0[] bf0VarArr = this.b;
            bf0 bf0Var = bf0VarArr[i];
            bf0[] bf0VarArr2 = this.c;
            bf0VarArr[i] = bf0VarArr2[i];
            bf0VarArr2[i] = bf0Var;
        }
    }
}
