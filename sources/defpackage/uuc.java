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
public final class uuc extends FrameLayout implements w6c {
    public final z6c a;
    public final yg0 b;
    public final ai0 c;
    public final q4b d;
    public final ImageView e;
    public final le0 f;
    public String h;
    public int n;
    public final int r;
    public int s;
    public int w;
    public final boolean x;

    public uuc(Context context, z6c z6cVar) {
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
        this.r = yuc.w0;
        this.x = true;
        this.a = z6cVar;
        this.s = d7c.u0(d7c.s6, z6cVar);
        this.w = d7c.u0(d7c.h6, z6cVar);
        this.f = new le0((z6c) null);
        yg0 yg0Var = new yg0(context);
        this.b = yg0Var;
        yg0Var.setRoundRadius(cn.M(24.0f));
        boolean z = uo6.a0;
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
        addView(yg0Var, eff.d(48, 48.0f, i6, f, 11.0f, f2, 0.0f));
        ai0 ai0Var = new ai0(context, (byte) 5);
        this.c = ai0Var;
        v28.i(ai0Var);
        f8c.W(ai0Var, d7c.A6, z6cVar);
        ai0Var.setTextSize(17);
        if (uo6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        ai0Var.setGravity(i2 | 48);
        boolean z2 = uo6.a0;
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
        addView(ai0Var, eff.d(-1, 20.0f, i7, f3, 14.5f, f4, 0.0f));
        q4b q4bVar = new q4b(context);
        this.d = q4bVar;
        q4bVar.setTextSize(14);
        if (uo6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        q4bVar.setGravity(i4 | 48);
        boolean z3 = uo6.a0;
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
        addView(q4bVar, eff.d(-1, 20.0f, i8, f5, 37.5f, f6, 0.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        f8c.s(imageView, d7c.g6, z6cVar, PorterDuff.Mode.MULTIPLY);
        imageView.setVisibility(8);
        boolean z4 = uo6.a0;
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
        addView(imageView, eff.d(-2, -2.0f, i9, f7, 0.0f, f8, 0.0f));
    }

    public final void a(String str, TLObject tLObject) {
        TLRPC.Chat chat;
        TLRPC.User user;
        String str2;
        TLRPC.UserStatus userStatus;
        float f;
        yg0 yg0Var = this.b;
        q4b q4bVar = this.d;
        ai0 ai0Var = this.c;
        if (tLObject == null && str == null) {
            this.h = null;
            ai0Var.k("");
            q4bVar.l("", false);
            yg0Var.setImageDrawable(null);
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
        le0 le0Var = this.f;
        if (user != null) {
            le0Var.q(user);
        } else if (chat != null) {
            le0Var.p(chat);
        } else {
            le0Var.j(this.n, "#", null, null);
        }
        if (user != null) {
            str2 = lvc.r(user);
        } else {
            str2 = chat.title;
        }
        ai0Var.k(str2);
        if (this.h != null) {
            q4bVar.setTextColor(this.s);
            q4bVar.l(this.h, false);
            if (yg0Var != null) {
                yg0Var.g(user, le0Var);
            }
        } else if (user != null) {
            if (user.bot) {
                q4bVar.setTextColor(this.s);
                if (user.bot_chat_history) {
                    q4bVar.l(uo6.M0(2131752889, null), false);
                } else {
                    q4bVar.l(uo6.M0(2131752890, null), false);
                }
            } else {
                long j = user.id;
                int i = this.r;
                if (j != yuc.h(i).e() && (((userStatus = user.status) == null || userStatus.expires <= ConnectionsManager.getInstance(i).getCurrentTime()) && !cq7.w1(i).f0.containsKey(Long.valueOf(user.id)))) {
                    q4bVar.setTextColor(this.s);
                    q4bVar.l(uo6.d0(i, user, null, null), false);
                } else {
                    q4bVar.setTextColor(this.w);
                    q4bVar.l(uo6.M0(2131747391, null), false);
                }
            }
            yg0Var.g(user, le0Var);
        } else if (chat != null) {
            q4bVar.setTextColor(this.s);
            if (fh2.T(chat) && !chat.megagroup) {
                int i2 = chat.participants_count;
                if (i2 != 0) {
                    q4bVar.l(uo6.G(i2, "Subscribers", new Object[0]), false);
                } else if (!fh2.t0(chat)) {
                    q4bVar.l(uo6.M0(2131752258, null), false);
                } else {
                    q4bVar.l(uo6.M0(2131752247, null), false);
                }
            } else {
                int i3 = chat.participants_count;
                if (i3 != 0) {
                    q4bVar.l(uo6.G(i3, "Members", new Object[0]), false);
                } else if (chat.has_geo) {
                    q4bVar.l(uo6.M0(2131748281, null), false);
                } else if (!fh2.t0(chat)) {
                    q4bVar.l(uo6.M0(2131748280, null), false);
                } else {
                    q4bVar.l(uo6.M0(2131748277, null), false);
                }
            }
            yg0Var.g(chat, le0Var);
        } else {
            yg0Var.setImageDrawable(le0Var);
        }
        if (chat != null && chat.forum) {
            f = 14.0f;
        } else {
            f = 24.0f;
        }
        yg0Var.setRoundRadius(cn.M(f));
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(70.0f), 1073741824));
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
            z6c z6cVar = this.a;
            if (this.x) {
                this.s = d7c.u0(d7c.s6, z6cVar);
                this.w = d7c.u0(d7c.h6, z6cVar);
            }
            q4b q4bVar = this.d;
            if (q4bVar != null) {
                int textColor = q4bVar.getTextColor();
                if (textColor == i4 && i4 != (i2 = this.w)) {
                    q4bVar.setTextColor(i2);
                } else if (textColor == i3 && i3 != (i = this.s)) {
                    q4bVar.setTextColor(i);
                }
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void setCheckDisabled(boolean z) {
    }
}
