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
public final class fd0 {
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
    public xbb y;
    public final Random z;
    public final ed0[] b = new ed0[3];
    public final ed0[] c = new ed0[3];
    public float e = 1.0f;
    public final Paint h = new Paint(1);
    public final Paint i = new Paint(1);
    public int q = ol.M(1.67f);
    public float t = 0.8f;
    public float u = 1.0f;
    public short v = 220;

    public fd0(View view, boolean z) {
        j63 j63Var = j63.f;
        this.z = new Random();
        this.r = view;
        for (int i = 0; i < 3; i++) {
            ed0[] ed0VarArr = this.b;
            ?? obj = new Object();
            ed0VarArr[i] = obj;
            obj.e = new ImageReceiver(view);
            ImageReceiver imageReceiver = this.b[i].e;
            imageReceiver.K0 = true;
            imageReceiver.q0(ol.M(12.0f));
            this.b[i].a = new oc0((rtb) null);
            this.b[i].a.s(ol.M(12.0f));
            ed0[] ed0VarArr2 = this.c;
            ?? obj2 = new Object();
            ed0VarArr2[i] = obj2;
            obj2.e = new ImageReceiver(view);
            ImageReceiver imageReceiver2 = this.c[i].e;
            imageReceiver2.K0 = true;
            imageReceiver2.q0(ol.M(12.0f));
            this.c[i].a = new oc0((rtb) null);
            this.c[i].a.s(ol.M(12.0f));
        }
        this.m = z;
        this.i.setColor(0);
        this.i.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    public final void a(boolean z, boolean z2) {
        ed0[] ed0VarArr;
        ed0[] ed0VarArr2;
        if (this.d && z) {
            ed0[] ed0VarArr3 = new ed0[3];
            int i = 0;
            boolean z3 = false;
            while (true) {
                ed0VarArr = this.b;
                ed0VarArr2 = this.c;
                if (i >= 3) {
                    break;
                }
                ed0VarArr3[i] = ed0VarArr[i];
                ed0 ed0Var = ed0VarArr[i];
                long j = ed0Var.g;
                ed0 ed0Var2 = ed0VarArr2[i];
                if (j != ed0Var2.g) {
                    z3 = true;
                } else {
                    ed0Var.d = ed0Var2.d;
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
                        if (ed0VarArr[i3].g == ed0VarArr2[i2].g) {
                            ed0VarArr3[i3] = null;
                            if (i2 == i3) {
                                ed0 ed0Var3 = ed0VarArr2[i2];
                                ed0Var3.i = -1;
                                sf5 sf5Var = ed0Var3.b;
                                ed0 ed0Var4 = ed0VarArr[i2];
                                ed0Var3.b = ed0Var4.b;
                                ed0Var4.b = sf5Var;
                            } else {
                                ed0 ed0Var5 = ed0VarArr2[i2];
                                ed0Var5.i = 2;
                                ed0Var5.j = i3;
                            }
                        } else {
                            i3++;
                        }
                    } else {
                        ed0VarArr2[i2].i = 0;
                        break;
                    }
                }
            }
            for (int i4 = 0; i4 < 3; i4++) {
                ed0 ed0Var6 = ed0VarArr3[i4];
                if (ed0Var6 != null) {
                    ed0Var6.i = 1;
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
                this.f.setInterpolator(j63.f);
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
        return ol.M(f);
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
            M = ol.M(12.0f);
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
                M = ol.M(f);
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
                wtb.E0().a(0.0f);
            }
        }
    }

    public final void g(android.graphics.Canvas r39) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fd0.g(android.graphics.Canvas):void");
    }

    public final void h(int i) {
        oc0 oc0Var;
        oc0 oc0Var2;
        for (int i2 = 0; i2 < 3; i2++) {
            ed0 ed0Var = this.b[i2];
            if (ed0Var != null && (oc0Var2 = ed0Var.a) != null) {
                oc0Var2.s(i);
            }
            ed0 ed0Var2 = this.c[i2];
            if (ed0Var2 != null && (oc0Var = ed0Var2.a) != null) {
                oc0Var.s(i);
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
        ed0[] ed0VarArr = this.c;
        ed0 ed0Var = ed0VarArr[i];
        ed0Var.g = 0L;
        ed0Var.f = null;
        if (tLObject == null) {
            ed0Var.e.g0(null);
            d();
            return;
        }
        ed0Var.d = -1L;
        ed0Var.h = tLObject;
        if (tLObject instanceof TLRPC.GroupCallParticipant) {
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) tLObject;
            ed0Var.f = groupCallParticipant;
            long B1 = s87.B1(groupCallParticipant.peer);
            if (uh3.D(B1)) {
                user = yg7.s1(i2).X1(Long.valueOf(B1));
                ed0VarArr[i].a.q(user);
                chat = null;
            } else {
                TLRPC.Chat M0 = yg7.s1(i2).M0(Long.valueOf(-B1));
                ed0VarArr[i].a.p(M0);
                chat = M0;
                user = null;
            }
            if (this.k == 4) {
                if (B1 == xgc.h(k5.a(i2).a).e()) {
                    ed0VarArr[i].d = 0L;
                } else if (this.m) {
                    ed0VarArr[i].d = groupCallParticipant.lastActiveDate;
                } else {
                    ed0VarArr[i].d = groupCallParticipant.active_date;
                }
            } else {
                ed0VarArr[i].d = groupCallParticipant.active_date;
            }
            ed0VarArr[i].g = B1;
        } else if (tLObject instanceof TLRPC.User) {
            TLRPC.User user2 = (TLRPC.User) tLObject;
            if (user2.self && this.a) {
                ed0Var.a.f(1);
                ed0VarArr[i].a.p = 0.6f;
            } else {
                ed0Var.a.f(0);
                oc0 oc0Var = ed0VarArr[i].a;
                oc0Var.p = 1.0f;
                oc0Var.q(user2);
            }
            ed0VarArr[i].g = user2.id;
            user = user2;
            chat = null;
        } else if (tLObject instanceof TLRPC.Chat) {
            chat = (TLRPC.Chat) tLObject;
            ed0Var.a.f(0);
            oc0 oc0Var2 = ed0VarArr[i].a;
            oc0Var2.p = 1.0f;
            oc0Var2.p(chat);
            ed0VarArr[i].g = -chat.id;
            user = null;
        } else {
            user = null;
            chat = null;
        }
        int b = b();
        if (tLObject instanceof TL_stories.StoryItem) {
            TL_stories.StoryItem storyItem = (TL_stories.StoryItem) tLObject;
            ed0VarArr[i].g = storyItem.id;
            TLRPC.MessageMedia messageMedia = storyItem.media;
            TLRPC.Document document = messageMedia.document;
            if (document != null) {
                TLRPC.PhotoSize x = pe4.x(document.thumbs, 50, true, null, false);
                ed0VarArr[i].e.Z(cr5.c(pe4.x(storyItem.media.document.thumbs, 50, true, x, true), storyItem.media.document), ig4.m(b, b, "_"), cr5.c(x, storyItem.media.document), ig4.m(b, b, "_"), null, 0L, null, storyItem, 0);
            } else {
                TLRPC.Photo photo = messageMedia.photo;
                if (photo != null) {
                    TLRPC.PhotoSize x2 = pe4.x(photo.sizes, 50, true, null, false);
                    ed0VarArr[i].e.Z(cr5.i(pe4.x(storyItem.media.photo.sizes, 50, true, x2, true), storyItem.media.photo), ig4.m(b, b, "_"), cr5.i(x2, storyItem.media.photo), ig4.m(b, b, "_"), null, 0L, null, storyItem, 0);
                }
            }
        } else if (user != null) {
            if (user.self && this.a) {
                ed0 ed0Var2 = ed0VarArr[i];
                ed0Var2.e.g0(ed0Var2.a);
            } else {
                ed0 ed0Var3 = ed0VarArr[i];
                ed0Var3.e.U(user, ed0Var3.a, null);
            }
        } else {
            ed0 ed0Var4 = ed0VarArr[i];
            ed0Var4.e.U(chat, ed0Var4.a, null);
        }
        ed0VarArr[i].e.q0(b / 2);
        float f = b;
        ed0VarArr[i].e.i0(0.0f, 0.0f, f, f);
        d();
    }

    public final void k() {
        for (int i = 0; i < 3; i++) {
            ed0[] ed0VarArr = this.b;
            ed0 ed0Var = ed0VarArr[i];
            ed0[] ed0VarArr2 = this.c;
            ed0VarArr[i] = ed0VarArr2[i];
            ed0VarArr2[i] = ed0Var;
        }
    }
}
