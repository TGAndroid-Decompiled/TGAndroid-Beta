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
public final class ugc extends FrameLayout implements ptb {
    public final stb a;
    public final bf0 b;
    public final dg0 c;
    public final ura d;
    public final ImageView e;
    public final pc0 f;
    public String h;
    public int n;
    public final int r;
    public int s;
    public int w;
    public final boolean x;

    public ugc(Context context, stb stbVar) {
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
        this.r = ygc.t0;
        this.x = true;
        this.a = stbVar;
        this.s = wtb.v0(wtb.y6, stbVar);
        this.w = wtb.v0(wtb.n6, stbVar);
        this.f = new pc0((stb) null);
        bf0 bf0Var = new bf0(context);
        this.b = bf0Var;
        bf0Var.setRoundRadius(pl.M(24.0f));
        boolean z = qf6.a0;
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
        addView(bf0Var, sye.d(48, 48.0f, i6, f, 11.0f, f2, 0.0f));
        dg0 dg0Var = new dg0(context, (byte) 5);
        this.c = dg0Var;
        es7.i(dg0Var);
        uub.W(dg0Var, wtb.G6, stbVar);
        dg0Var.setTextSize(17);
        if (qf6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        dg0Var.setGravity(i2 | 48);
        boolean z2 = qf6.a0;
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
        addView(dg0Var, sye.d(-1, 20.0f, i7, f3, 14.5f, f4, 0.0f));
        ura uraVar = new ura(context);
        this.d = uraVar;
        uraVar.setTextSize(14);
        if (qf6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        uraVar.setGravity(i4 | 48);
        boolean z3 = qf6.a0;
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
        addView(uraVar, sye.d(-1, 20.0f, i8, f5, 37.5f, f6, 0.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        uub.s(imageView, wtb.m6, stbVar, PorterDuff.Mode.MULTIPLY);
        imageView.setVisibility(8);
        boolean z4 = qf6.a0;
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
        addView(imageView, sye.d(-2, -2.0f, i9, f7, 0.0f, f8, 0.0f));
    }

    public final void a(String str, TLObject tLObject) {
        TLRPC.Chat chat;
        TLRPC.User user;
        String str2;
        TLRPC.UserStatus userStatus;
        float f;
        bf0 bf0Var = this.b;
        ura uraVar = this.d;
        dg0 dg0Var = this.c;
        if (tLObject == null && str == null) {
            this.h = null;
            dg0Var.k("");
            uraVar.l("", false);
            bf0Var.setImageDrawable(null);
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
        pc0 pc0Var = this.f;
        if (user != null) {
            pc0Var.q(user);
        } else if (chat != null) {
            pc0Var.p(chat);
        } else {
            pc0Var.j(this.n, "#", null, null);
        }
        if (user != null) {
            str2 = mhc.r(user);
        } else {
            str2 = chat.title;
        }
        dg0Var.k(str2);
        if (this.h != null) {
            uraVar.setTextColor(this.s);
            uraVar.l(this.h, false);
            if (bf0Var != null) {
                bf0Var.g(user, pc0Var);
            }
        } else if (user != null) {
            if (user.bot) {
                uraVar.setTextColor(this.s);
                if (user.bot_chat_history) {
                    uraVar.l(qf6.M0(2131752919, null), false);
                } else {
                    uraVar.l(qf6.M0(2131752920, null), false);
                }
            } else {
                long j = user.id;
                int i = this.r;
                if (j != ygc.h(i).e() && (((userStatus = user.status) == null || userStatus.expires <= ConnectionsManager.getInstance(i).getCurrentTime()) && !ah7.s1(i).c0.containsKey(Long.valueOf(user.id)))) {
                    uraVar.setTextColor(this.s);
                    uraVar.l(qf6.d0(i, user, null, null), false);
                } else {
                    uraVar.setTextColor(this.w);
                    uraVar.l(qf6.M0(2131747540, null), false);
                }
            }
            bf0Var.g(user, pc0Var);
        } else if (chat != null) {
            uraVar.setTextColor(this.s);
            if (oe2.T(chat) && !chat.megagroup) {
                int i2 = chat.participants_count;
                if (i2 != 0) {
                    uraVar.l(qf6.G(i2, "Subscribers", new Object[0]), false);
                } else if (!oe2.t0(chat)) {
                    uraVar.l(qf6.M0(2131752291, null), false);
                } else {
                    uraVar.l(qf6.M0(2131752280, null), false);
                }
            } else {
                int i3 = chat.participants_count;
                if (i3 != 0) {
                    uraVar.l(qf6.G(i3, "Members", new Object[0]), false);
                } else if (chat.has_geo) {
                    uraVar.l(qf6.M0(2131748385, null), false);
                } else if (!oe2.t0(chat)) {
                    uraVar.l(qf6.M0(2131748384, null), false);
                } else {
                    uraVar.l(qf6.M0(2131748381, null), false);
                }
            }
            bf0Var.g(chat, pc0Var);
        } else {
            bf0Var.setImageDrawable(pc0Var);
        }
        if (chat != null && chat.forum) {
            f = 14.0f;
        } else {
            f = 24.0f;
        }
        bf0Var.setRoundRadius(pl.M(f));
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(70.0f), 1073741824));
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
            stb stbVar = this.a;
            if (this.x) {
                this.s = wtb.v0(wtb.y6, stbVar);
                this.w = wtb.v0(wtb.n6, stbVar);
            }
            ura uraVar = this.d;
            if (uraVar != null) {
                int textColor = uraVar.getTextColor();
                if (textColor == i4 && i4 != (i2 = this.w)) {
                    uraVar.setTextColor(i2);
                } else if (textColor == i3 && i3 != (i = this.s)) {
                    uraVar.setTextColor(i);
                }
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void setCheckDisabled(boolean z) {
    }
}
