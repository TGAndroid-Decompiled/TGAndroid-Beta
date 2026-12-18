package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class vtc extends FrameLayout implements c6c {
    public final f6c a;
    public final xf0 b;
    public final zg0 c;
    public final t3b d;
    public final ImageView e;
    public final ld0 f;
    public String h;
    public int n;
    public final int r;
    public int s;
    public int w;
    public final boolean x;

    public vtc(Context context, f6c f6cVar) {
        super(context);
        int i;
        float f;
        float f2;
        int i2;
        int i3;
        float f3;
        float f4;
        int i4;
        int i5;
        float f5;
        float f6;
        float f7;
        float f8;
        this.r = ztc.w0;
        this.x = true;
        this.a = f6cVar;
        this.s = j6c.u0(j6c.s6, f6cVar);
        this.w = j6c.u0(j6c.h6, f6cVar);
        this.f = new ld0((f6c) null);
        xf0 xf0Var = new xf0(context);
        this.b = xf0Var;
        xf0Var.setRoundRadius(cm.M(24.0f));
        boolean z = on6.a0;
        if (z) {
            i = 5;
        } else {
            i = 3;
        }
        int i6 = i | 48;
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
        addView(xf0Var, zdf.d(48, 48.0f, i6, f, 11.0f, f2, 0.0f));
        zg0 zg0Var = new zg0(context, (byte) 5);
        this.c = zg0Var;
        v18.i(zg0Var);
        m7c.W(zg0Var, j6c.A6, f6cVar);
        zg0Var.setTextSize(17);
        if (on6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        zg0Var.setGravity(i2 | 48);
        boolean z2 = on6.a0;
        if (z2) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        int i7 = i3 | 48;
        if (z2) {
            f3 = 28.0f;
        } else {
            f3 = 72.0f;
        }
        if (z2) {
            f4 = 72.0f;
        } else {
            f4 = 28.0f;
        }
        addView(zg0Var, zdf.d(-1, 20.0f, i7, f3, 14.5f, f4, 0.0f));
        t3b t3bVar = new t3b(context);
        this.d = t3bVar;
        t3bVar.setTextSize(14);
        if (on6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        t3bVar.setGravity(i4 | 48);
        boolean z3 = on6.a0;
        if (z3) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        int i8 = i5 | 48;
        if (z3) {
            f5 = 28.0f;
        } else {
            f5 = 72.0f;
        }
        if (z3) {
            f6 = 72.0f;
        } else {
            f6 = 28.0f;
        }
        addView(t3bVar, zdf.d(-1, 20.0f, i8, f5, 37.5f, f6, 0.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        m7c.s(imageView, j6c.g6, f6cVar, PorterDuff.Mode.MULTIPLY);
        imageView.setVisibility(8);
        boolean z4 = on6.a0;
        int i9 = (z4 ? 5 : 3) | 16;
        if (z4) {
            f7 = 0.0f;
        } else {
            f7 = 16.0f;
        }
        if (z4) {
            f8 = 16.0f;
        } else {
            f8 = 0.0f;
        }
        addView(imageView, zdf.d(-2, -2.0f, i9, f7, 0.0f, f8, 0.0f));
    }

    public final void a(String str, TLObject tLObject) {
        TLRPC.Chat chat;
        TLRPC.User user;
        String str2;
        TLRPC.UserStatus userStatus;
        float f;
        xf0 xf0Var = this.b;
        t3b t3bVar = this.d;
        zg0 zg0Var = this.c;
        if (tLObject == null && str == null) {
            this.h = null;
            zg0Var.k("");
            t3bVar.l("", false);
            xf0Var.setImageDrawable(null);
            return;
        }
        this.h = str;
        if (tLObject instanceof TLRPC.User) {
            user = (TLRPC.User) tLObject;
            chat = null;
        } else if (tLObject instanceof TLRPC.Chat) {
            chat = (TLRPC.Chat) tLObject;
            user = null;
        } else {
            chat = null;
            user = null;
        }
        ld0 ld0Var = this.f;
        if (user != null) {
            ld0Var.q(user);
        } else if (chat != null) {
            ld0Var.p(chat);
        } else {
            ld0Var.j(this.n, "#", null, null);
        }
        if (user != null) {
            str2 = muc.r(user);
        } else {
            str2 = chat.title;
        }
        zg0Var.k(str2);
        if (this.h != null) {
            t3bVar.setTextColor(this.s);
            t3bVar.l(this.h, false);
            if (xf0Var != null) {
                xf0Var.g(user, ld0Var);
            }
        } else if (user != null) {
            if (user.bot) {
                t3bVar.setTextColor(this.s);
                if (user.bot_chat_history) {
                    t3bVar.l(on6.M0(2131752921, null), false);
                } else {
                    t3bVar.l(on6.M0(2131752922, null), false);
                }
            } else {
                long j = user.id;
                int i = this.r;
                if (j != ztc.h(i).e() && (((userStatus = user.status) == null || userStatus.expires <= ConnectionsManager.getInstance(i).getCurrentTime()) && !ep7.s1(i).f0.containsKey(Long.valueOf(user.id)))) {
                    t3bVar.setTextColor(this.s);
                    t3bVar.l(on6.d0(i, user, null, null), false);
                } else {
                    t3bVar.setTextColor(this.w);
                    t3bVar.l(on6.M0(2131747432, null), false);
                }
            }
            xf0Var.g(user, ld0Var);
        } else if (chat != null) {
            t3bVar.setTextColor(this.s);
            if (dg2.T(chat) && !chat.megagroup) {
                int i2 = chat.participants_count;
                if (i2 != 0) {
                    t3bVar.l(on6.G(i2, "Subscribers", new Object[0]), false);
                } else if (!dg2.t0(chat)) {
                    t3bVar.l(on6.M0(2131752293, null), false);
                } else {
                    t3bVar.l(on6.M0(2131752282, null), false);
                }
            } else {
                int i3 = chat.participants_count;
                if (i3 != 0) {
                    t3bVar.l(on6.G(i3, "Members", new Object[0]), false);
                } else if (chat.has_geo) {
                    t3bVar.l(on6.M0(2131748324, null), false);
                } else if (!dg2.t0(chat)) {
                    t3bVar.l(on6.M0(2131748323, null), false);
                } else {
                    t3bVar.l(on6.M0(2131748320, null), false);
                }
            }
            xf0Var.g(chat, ld0Var);
        } else {
            xf0Var.setImageDrawable(ld0Var);
        }
        if (chat != null && chat.forum) {
            f = 14.0f;
        } else {
            f = 24.0f;
        }
        xf0Var.setRoundRadius(cm.M(f));
        ImageView imageView = this.e;
        if (imageView.getVisibility() == 0) {
            imageView.setVisibility(8);
            imageView.setImageResource(0);
            return;
        }
        imageView.getVisibility();
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(70.0f), 1073741824));
    }

    public void setCurrentId(int i) {
        this.n = i;
    }

    public void setNameTypeface(Typeface typeface) {
        this.c.setTypeface(typeface);
    }

    @Override
    public final void updateColors() {
        int i;
        int i2;
        try {
            int i3 = this.s;
            int i4 = this.w;
            f6c f6cVar = this.a;
            if (this.x) {
                this.s = j6c.u0(j6c.s6, f6cVar);
                this.w = j6c.u0(j6c.h6, f6cVar);
            }
            t3b t3bVar = this.d;
            if (t3bVar != null) {
                int textColor = t3bVar.getTextColor();
                if (textColor == i4 && i4 != (i2 = this.w)) {
                    t3bVar.setTextColor(i2);
                } else if (textColor == i3 && i3 != (i = this.s)) {
                    t3bVar.setTextColor(i);
                }
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void setCheckDisabled(boolean z) {
    }
}
