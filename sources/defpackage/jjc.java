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
public final class jjc extends FrameLayout implements fwb {
    public final iwb a;
    public final lf0 b;
    public final ng0 c;
    public final qua d;
    public final ImageView e;
    public final zc0 f;
    public String h;
    public int n;
    public final int r;
    public int s;
    public int w;
    public final boolean x;

    public jjc(Context context, iwb iwbVar) {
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
        this.r = njc.t0;
        this.x = true;
        this.a = iwbVar;
        this.s = nwb.w0(nwb.y6, iwbVar);
        this.w = nwb.w0(nwb.n6, iwbVar);
        this.f = new zc0((iwb) null);
        lf0 lf0Var = new lf0(context);
        this.b = lf0Var;
        lf0Var.setRoundRadius(bm.M(24.0f));
        boolean z = kh6.a0;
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
        addView(lf0Var, k1f.d(48, 48.0f, i6, f, 11.0f, f2, 0.0f));
        ng0 ng0Var = new ng0(context, (byte) 5);
        this.c = ng0Var;
        dv7.i(ng0Var);
        lxb.W(ng0Var, nwb.G6, iwbVar);
        ng0Var.setTextSize(17);
        if (kh6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        ng0Var.setGravity(i2 | 48);
        boolean z2 = kh6.a0;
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
        addView(ng0Var, k1f.d(-1, 20.0f, i7, f3, 14.5f, f4, 0.0f));
        qua quaVar = new qua(context);
        this.d = quaVar;
        quaVar.setTextSize(14);
        if (kh6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        quaVar.setGravity(i4 | 48);
        boolean z3 = kh6.a0;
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
        addView(quaVar, k1f.d(-1, 20.0f, i8, f5, 37.5f, f6, 0.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        lxb.s(imageView, nwb.m6, iwbVar, PorterDuff.Mode.MULTIPLY);
        imageView.setVisibility(8);
        boolean z4 = kh6.a0;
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
        addView(imageView, k1f.d(-2, -2.0f, i9, f7, 0.0f, f8, 0.0f));
    }

    public final void a(String str, TLObject tLObject) {
        TLRPC.Chat chat;
        TLRPC.User user;
        String str2;
        TLRPC.UserStatus userStatus;
        float f;
        lf0 lf0Var = this.b;
        qua quaVar = this.d;
        ng0 ng0Var = this.c;
        if (tLObject == null && str == null) {
            this.h = null;
            ng0Var.k("");
            quaVar.l("", false);
            lf0Var.setImageDrawable(null);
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
        zc0 zc0Var = this.f;
        if (user != null) {
            zc0Var.q(user);
        } else if (chat != null) {
            zc0Var.p(chat);
        } else {
            zc0Var.j(this.n, "#", null, null);
        }
        if (user != null) {
            str2 = bkc.r(user);
        } else {
            str2 = chat.title;
        }
        ng0Var.k(str2);
        if (this.h != null) {
            quaVar.setTextColor(this.s);
            quaVar.l(this.h, false);
            if (lf0Var != null) {
                lf0Var.g(user, zc0Var);
            }
        } else if (user != null) {
            if (user.bot) {
                quaVar.setTextColor(this.s);
                if (user.bot_chat_history) {
                    quaVar.l(kh6.M0(2131752920, null), false);
                } else {
                    quaVar.l(kh6.M0(2131752921, null), false);
                }
            } else {
                long j = user.id;
                int i = this.r;
                if (j != njc.h(i).e() && (((userStatus = user.status) == null || userStatus.expires <= ConnectionsManager.getInstance(i).getCurrentTime()) && !xi7.s1(i).c0.containsKey(Long.valueOf(user.id)))) {
                    quaVar.setTextColor(this.s);
                    quaVar.l(kh6.d0(i, user, null, null), false);
                } else {
                    quaVar.setTextColor(this.w);
                    quaVar.l(kh6.M0(2131747492, null), false);
                }
            }
            lf0Var.g(user, zc0Var);
        } else if (chat != null) {
            quaVar.setTextColor(this.s);
            if (we2.T(chat) && !chat.megagroup) {
                int i2 = chat.participants_count;
                if (i2 != 0) {
                    quaVar.l(kh6.G(i2, "Subscribers", new Object[0]), false);
                } else if (!we2.t0(chat)) {
                    quaVar.l(kh6.M0(2131752292, null), false);
                } else {
                    quaVar.l(kh6.M0(2131752281, null), false);
                }
            } else {
                int i3 = chat.participants_count;
                if (i3 != 0) {
                    quaVar.l(kh6.G(i3, "Members", new Object[0]), false);
                } else if (chat.has_geo) {
                    quaVar.l(kh6.M0(2131748377, null), false);
                } else if (!we2.t0(chat)) {
                    quaVar.l(kh6.M0(2131748376, null), false);
                } else {
                    quaVar.l(kh6.M0(2131748373, null), false);
                }
            }
            lf0Var.g(chat, zc0Var);
        } else {
            lf0Var.setImageDrawable(zc0Var);
        }
        if (chat != null && chat.forum) {
            f = 14.0f;
        } else {
            f = 24.0f;
        }
        lf0Var.setRoundRadius(bm.M(f));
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(70.0f), 1073741824));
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
            iwb iwbVar = this.a;
            if (this.x) {
                this.s = nwb.w0(nwb.y6, iwbVar);
                this.w = nwb.w0(nwb.n6, iwbVar);
            }
            qua quaVar = this.d;
            if (quaVar != null) {
                int textColor = quaVar.getTextColor();
                if (textColor == i4 && i4 != (i2 = this.w)) {
                    quaVar.setTextColor(i2);
                } else if (textColor == i3 && i3 != (i = this.s)) {
                    quaVar.setTextColor(i);
                }
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void setCheckDisabled(boolean z) {
    }
}
