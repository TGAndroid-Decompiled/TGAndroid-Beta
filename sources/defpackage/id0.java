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
public final class id0 {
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
    public a9b y;
    public final Random z;
    public final hd0[] b = new hd0[3];
    public final hd0[] c = new hd0[3];
    public float e = 1.0f;
    public final Paint h = new Paint(1);
    public final Paint i = new Paint(1);
    public int q = hm.L(1.67f);
    public float t = 0.8f;
    public float u = 1.0f;
    public short v = 220;

    public id0(View view, boolean z) {
        r53 r53Var = r53.f;
        this.z = new Random();
        this.r = view;
        for (int i = 0; i < 3; i++) {
            hd0[] hd0VarArr = this.b;
            ?? obj = new Object();
            hd0VarArr[i] = obj;
            obj.e = new ImageReceiver(view);
            ImageReceiver imageReceiver = this.b[i].e;
            imageReceiver.K0 = true;
            imageReceiver.q0(hm.L(12.0f));
            this.b[i].a = new rc0((wqb) null);
            this.b[i].a.s(hm.L(12.0f));
            hd0[] hd0VarArr2 = this.c;
            ?? obj2 = new Object();
            hd0VarArr2[i] = obj2;
            obj2.e = new ImageReceiver(view);
            ImageReceiver imageReceiver2 = this.c[i].e;
            imageReceiver2.K0 = true;
            imageReceiver2.q0(hm.L(12.0f));
            this.c[i].a = new rc0((wqb) null);
            this.c[i].a.s(hm.L(12.0f));
        }
        this.m = z;
        this.i.setColor(0);
        this.i.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    public final void a(boolean z, boolean z2) {
        hd0[] hd0VarArr;
        hd0[] hd0VarArr2;
        if (this.d && z) {
            hd0[] hd0VarArr3 = new hd0[3];
            int i = 0;
            boolean z3 = false;
            while (true) {
                hd0VarArr = this.b;
                hd0VarArr2 = this.c;
                if (i >= 3) {
                    break;
                }
                hd0VarArr3[i] = hd0VarArr[i];
                hd0 hd0Var = hd0VarArr[i];
                long j = hd0Var.g;
                hd0 hd0Var2 = hd0VarArr2[i];
                if (j != hd0Var2.g) {
                    z3 = true;
                } else {
                    hd0Var.d = hd0Var2.d;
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
                        if (hd0VarArr[i3].g == hd0VarArr2[i2].g) {
                            hd0VarArr3[i3] = null;
                            if (i2 == i3) {
                                hd0 hd0Var3 = hd0VarArr2[i2];
                                hd0Var3.i = -1;
                                sd5 sd5Var = hd0Var3.b;
                                hd0 hd0Var4 = hd0VarArr[i2];
                                hd0Var3.b = hd0Var4.b;
                                hd0Var4.b = sd5Var;
                            } else {
                                hd0 hd0Var5 = hd0VarArr2[i2];
                                hd0Var5.i = 2;
                                hd0Var5.j = i3;
                            }
                        } else {
                            i3++;
                        }
                    } else {
                        hd0VarArr2[i2].i = 0;
                        break;
                    }
                }
            }
            for (int i4 = 0; i4 < 3; i4++) {
                hd0 hd0Var6 = hd0VarArr3[i4];
                if (hd0Var6 != null) {
                    hd0Var6.i = 1;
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
                this.f.setInterpolator(r53.f);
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
        return hm.L(f);
    }

    public final float c() {
        boolean z;
        float f;
        int L;
        int i = this.k;
        int i2 = 0;
        if (i != 4 && i != 10) {
            z = false;
        } else {
            z = true;
        }
        if (i == 11) {
            L = hm.L(12.0f);
        } else {
            int i3 = this.s;
            if (i3 != 0) {
                L = (int) (i3 * this.t);
            } else {
                if (z) {
                    f = 24.0f;
                } else {
                    f = 20.0f;
                }
                L = hm.L(f);
            }
        }
        int i4 = 0;
        for (int i5 = 0; i5 < 3; i5++) {
            if (this.b[i5].g != 0) {
                i4++;
            }
        }
        int max = Math.max(0, i4 - 1) * L;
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
                brb.E0().a(0.0f);
            }
        }
    }

    public final void g(android.graphics.Canvas r39) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.id0.g(android.graphics.Canvas):void");
    }

    public final void h(int i) {
        rc0 rc0Var;
        rc0 rc0Var2;
        for (int i2 = 0; i2 < 3; i2++) {
            hd0 hd0Var = this.b[i2];
            if (hd0Var != null && (rc0Var2 = hd0Var.a) != null) {
                rc0Var2.s(i);
            }
            hd0 hd0Var2 = this.c[i2];
            if (hd0Var2 != null && (rc0Var = hd0Var2.a) != null) {
                rc0Var.s(i);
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
        hd0[] hd0VarArr = this.c;
        hd0 hd0Var = hd0VarArr[i];
        hd0Var.g = 0L;
        hd0Var.f = null;
        if (tLObject == null) {
            hd0Var.e.g0(null);
            d();
            return;
        }
        hd0Var.d = -1L;
        hd0Var.h = tLObject;
        if (tLObject instanceof TLRPC.GroupCallParticipant) {
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) tLObject;
            hd0Var.f = groupCallParticipant;
            long B1 = s67.B1(groupCallParticipant.peer);
            if (fh3.D(B1)) {
                user = ye7.t1(i2).Y1(Long.valueOf(B1));
                hd0VarArr[i].a.q(user);
                chat = null;
            } else {
                TLRPC.Chat N0 = ye7.t1(i2).N0(Long.valueOf(-B1));
                hd0VarArr[i].a.p(N0);
                chat = N0;
                user = null;
            }
            if (this.k == 4) {
                if (B1 == aec.h(k5.a(i2).a).e()) {
                    hd0VarArr[i].d = 0L;
                } else if (this.m) {
                    hd0VarArr[i].d = groupCallParticipant.lastActiveDate;
                } else {
                    hd0VarArr[i].d = groupCallParticipant.active_date;
                }
            } else {
                hd0VarArr[i].d = groupCallParticipant.active_date;
            }
            hd0VarArr[i].g = B1;
        } else if (tLObject instanceof TLRPC.User) {
            TLRPC.User user2 = (TLRPC.User) tLObject;
            if (user2.self && this.a) {
                hd0Var.a.f(1);
                hd0VarArr[i].a.p = 0.6f;
            } else {
                hd0Var.a.f(0);
                rc0 rc0Var = hd0VarArr[i].a;
                rc0Var.p = 1.0f;
                rc0Var.q(user2);
            }
            hd0VarArr[i].g = user2.id;
            user = user2;
            chat = null;
        } else if (tLObject instanceof TLRPC.Chat) {
            chat = (TLRPC.Chat) tLObject;
            hd0Var.a.f(0);
            rc0 rc0Var2 = hd0VarArr[i].a;
            rc0Var2.p = 1.0f;
            rc0Var2.p(chat);
            hd0VarArr[i].g = -chat.id;
            user = null;
        } else {
            user = null;
            chat = null;
        }
        int b = b();
        if (tLObject instanceof TL_stories.StoryItem) {
            TL_stories.StoryItem storyItem = (TL_stories.StoryItem) tLObject;
            hd0VarArr[i].g = storyItem.id;
            TLRPC.MessageMedia messageMedia = storyItem.media;
            TLRPC.Document document = messageMedia.document;
            if (document != null) {
                TLRPC.PhotoSize w = ad4.w(document.thumbs, 50, true, null, false);
                hd0VarArr[i].e.Z(ep5.c(ad4.w(storyItem.media.document.thumbs, 50, true, w, true), storyItem.media.document), te4.m(b, b, "_"), ep5.c(w, storyItem.media.document), te4.m(b, b, "_"), null, 0L, null, storyItem, 0);
            } else {
                TLRPC.Photo photo = messageMedia.photo;
                if (photo != null) {
                    TLRPC.PhotoSize w2 = ad4.w(photo.sizes, 50, true, null, false);
                    hd0VarArr[i].e.Z(ep5.i(ad4.w(storyItem.media.photo.sizes, 50, true, w2, true), storyItem.media.photo), te4.m(b, b, "_"), ep5.i(w2, storyItem.media.photo), te4.m(b, b, "_"), null, 0L, null, storyItem, 0);
                }
            }
        } else if (user != null) {
            if (user.self && this.a) {
                hd0 hd0Var2 = hd0VarArr[i];
                hd0Var2.e.g0(hd0Var2.a);
            } else {
                hd0 hd0Var3 = hd0VarArr[i];
                hd0Var3.e.U(user, hd0Var3.a, null);
            }
        } else {
            hd0 hd0Var4 = hd0VarArr[i];
            hd0Var4.e.U(chat, hd0Var4.a, null);
        }
        hd0VarArr[i].e.q0(b / 2);
        float f = b;
        hd0VarArr[i].e.i0(0.0f, 0.0f, f, f);
        d();
    }

    public final void k() {
        for (int i = 0; i < 3; i++) {
            hd0[] hd0VarArr = this.b;
            hd0 hd0Var = hd0VarArr[i];
            hd0[] hd0VarArr2 = this.c;
            hd0VarArr[i] = hd0VarArr2[i];
            hd0VarArr2[i] = hd0Var;
        }
    }
}
