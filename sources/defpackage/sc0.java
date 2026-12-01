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
public final class sc0 {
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
    public fbb y;
    public final Random z;
    public final rc0[] b = new rc0[3];
    public final rc0[] c = new rc0[3];
    public float e = 1.0f;
    public final Paint h = new Paint(1);
    public final Paint i = new Paint(1);
    public int q = gl.M(1.67f);
    public float t = 0.8f;
    public float u = 1.0f;
    public short v = 220;

    public sc0(View view, boolean z) {
        q53 q53Var = q53.f;
        this.z = new Random();
        this.r = view;
        for (int i = 0; i < 3; i++) {
            rc0[] rc0VarArr = this.b;
            ?? obj = new Object();
            rc0VarArr[i] = obj;
            obj.e = new ImageReceiver(view);
            ImageReceiver imageReceiver = this.b[i].e;
            imageReceiver.K0 = true;
            imageReceiver.q0(gl.M(12.0f));
            this.b[i].a = new bc0((atb) null);
            this.b[i].a.s(gl.M(12.0f));
            rc0[] rc0VarArr2 = this.c;
            ?? obj2 = new Object();
            rc0VarArr2[i] = obj2;
            obj2.e = new ImageReceiver(view);
            ImageReceiver imageReceiver2 = this.c[i].e;
            imageReceiver2.K0 = true;
            imageReceiver2.q0(gl.M(12.0f));
            this.c[i].a = new bc0((atb) null);
            this.c[i].a.s(gl.M(12.0f));
        }
        this.m = z;
        this.i.setColor(0);
        this.i.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    public final void a(boolean z, boolean z2) {
        rc0[] rc0VarArr;
        rc0[] rc0VarArr2;
        if (this.d && z) {
            rc0[] rc0VarArr3 = new rc0[3];
            int i = 0;
            boolean z3 = false;
            while (true) {
                rc0VarArr = this.b;
                rc0VarArr2 = this.c;
                if (i >= 3) {
                    break;
                }
                rc0VarArr3[i] = rc0VarArr[i];
                rc0 rc0Var = rc0VarArr[i];
                long j = rc0Var.g;
                rc0 rc0Var2 = rc0VarArr2[i];
                if (j != rc0Var2.g) {
                    z3 = true;
                } else {
                    rc0Var.d = rc0Var2.d;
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
                        if (rc0VarArr[i3].g == rc0VarArr2[i2].g) {
                            rc0VarArr3[i3] = null;
                            if (i2 == i3) {
                                rc0 rc0Var3 = rc0VarArr2[i2];
                                rc0Var3.i = -1;
                                ye5 ye5Var = rc0Var3.b;
                                rc0 rc0Var4 = rc0VarArr[i2];
                                rc0Var3.b = rc0Var4.b;
                                rc0Var4.b = ye5Var;
                            } else {
                                rc0 rc0Var5 = rc0VarArr2[i2];
                                rc0Var5.i = 2;
                                rc0Var5.j = i3;
                            }
                        } else {
                            i3++;
                        }
                    } else {
                        rc0VarArr2[i2].i = 0;
                        break;
                    }
                }
            }
            for (int i4 = 0; i4 < 3; i4++) {
                rc0 rc0Var6 = rc0VarArr3[i4];
                if (rc0Var6 != null) {
                    rc0Var6.i = 1;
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
                this.f.setInterpolator(q53.f);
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
        return gl.M(f);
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
            M = gl.M(12.0f);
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
                M = gl.M(f);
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
                etb.E0().a(0.0f);
            }
        }
    }

    public final void g(android.graphics.Canvas r39) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sc0.g(android.graphics.Canvas):void");
    }

    public final void h(int i) {
        bc0 bc0Var;
        bc0 bc0Var2;
        for (int i2 = 0; i2 < 3; i2++) {
            rc0 rc0Var = this.b[i2];
            if (rc0Var != null && (bc0Var2 = rc0Var.a) != null) {
                bc0Var2.s(i);
            }
            rc0 rc0Var2 = this.c[i2];
            if (rc0Var2 != null && (bc0Var = rc0Var2.a) != null) {
                bc0Var.s(i);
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
        rc0[] rc0VarArr = this.c;
        rc0 rc0Var = rc0VarArr[i];
        rc0Var.g = 0L;
        rc0Var.f = null;
        if (tLObject == null) {
            rc0Var.e.g0(null);
            d();
            return;
        }
        rc0Var.d = -1L;
        rc0Var.h = tLObject;
        if (tLObject instanceof TLRPC.GroupCallParticipant) {
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) tLObject;
            rc0Var.f = groupCallParticipant;
            long B1 = z77.B1(groupCallParticipant.peer);
            if (bh3.D(B1)) {
                user = fg7.s1(i2).X1(Long.valueOf(B1));
                rc0VarArr[i].a.q(user);
                chat = null;
            } else {
                TLRPC.Chat M0 = fg7.s1(i2).M0(Long.valueOf(-B1));
                rc0VarArr[i].a.p(M0);
                chat = M0;
                user = null;
            }
            if (this.k == 4) {
                if (B1 == dgc.h(k5.a(i2).a).e()) {
                    rc0VarArr[i].d = 0L;
                } else if (this.m) {
                    rc0VarArr[i].d = groupCallParticipant.lastActiveDate;
                } else {
                    rc0VarArr[i].d = groupCallParticipant.active_date;
                }
            } else {
                rc0VarArr[i].d = groupCallParticipant.active_date;
            }
            rc0VarArr[i].g = B1;
        } else if (tLObject instanceof TLRPC.User) {
            TLRPC.User user2 = (TLRPC.User) tLObject;
            if (user2.self && this.a) {
                rc0Var.a.f(1);
                rc0VarArr[i].a.p = 0.6f;
            } else {
                rc0Var.a.f(0);
                bc0 bc0Var = rc0VarArr[i].a;
                bc0Var.p = 1.0f;
                bc0Var.q(user2);
            }
            rc0VarArr[i].g = user2.id;
            user = user2;
            chat = null;
        } else if (tLObject instanceof TLRPC.Chat) {
            chat = (TLRPC.Chat) tLObject;
            rc0Var.a.f(0);
            bc0 bc0Var2 = rc0VarArr[i].a;
            bc0Var2.p = 1.0f;
            bc0Var2.p(chat);
            rc0VarArr[i].g = -chat.id;
            user = null;
        } else {
            user = null;
            chat = null;
        }
        int b = b();
        if (tLObject instanceof TL_stories.StoryItem) {
            TL_stories.StoryItem storyItem = (TL_stories.StoryItem) tLObject;
            rc0VarArr[i].g = storyItem.id;
            TLRPC.MessageMedia messageMedia = storyItem.media;
            TLRPC.Document document = messageMedia.document;
            if (document != null) {
                TLRPC.PhotoSize x = ud4.x(document.thumbs, 50, true, null, false);
                rc0VarArr[i].e.Z(iq5.c(ud4.x(storyItem.media.document.thumbs, 50, true, x, true), storyItem.media.document), nf4.n(b, b, "_"), iq5.c(x, storyItem.media.document), nf4.n(b, b, "_"), null, 0L, null, storyItem, 0);
            } else {
                TLRPC.Photo photo = messageMedia.photo;
                if (photo != null) {
                    TLRPC.PhotoSize x2 = ud4.x(photo.sizes, 50, true, null, false);
                    rc0VarArr[i].e.Z(iq5.i(ud4.x(storyItem.media.photo.sizes, 50, true, x2, true), storyItem.media.photo), nf4.n(b, b, "_"), iq5.i(x2, storyItem.media.photo), nf4.n(b, b, "_"), null, 0L, null, storyItem, 0);
                }
            }
        } else if (user != null) {
            if (user.self && this.a) {
                rc0 rc0Var2 = rc0VarArr[i];
                rc0Var2.e.g0(rc0Var2.a);
            } else {
                rc0 rc0Var3 = rc0VarArr[i];
                rc0Var3.e.U(user, rc0Var3.a, null);
            }
        } else {
            rc0 rc0Var4 = rc0VarArr[i];
            rc0Var4.e.U(chat, rc0Var4.a, null);
        }
        rc0VarArr[i].e.q0(b / 2);
        float f = b;
        rc0VarArr[i].e.i0(0.0f, 0.0f, f, f);
        d();
    }

    public final void k() {
        for (int i = 0; i < 3; i++) {
            rc0[] rc0VarArr = this.b;
            rc0 rc0Var = rc0VarArr[i];
            rc0[] rc0VarArr2 = this.c;
            rc0VarArr[i] = rc0VarArr2[i];
            rc0VarArr2[i] = rc0Var;
        }
    }
}
