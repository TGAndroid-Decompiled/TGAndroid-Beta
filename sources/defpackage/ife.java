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
public final class ife extends FrameLayout implements hrd {
    public final krd a;
    public final vg0 b;
    public final xh0 c;
    public final i5b d;
    public final ImageView e;
    public final je0 f;
    public String h;
    public int n;
    public final int r;
    public int s;
    public int w;
    public final boolean x;

    public ife(Context context, krd krdVar) {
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
        this.r = mfe.w0;
        this.x = true;
        this.a = krdVar;
        this.s = ord.u0(ord.s6, krdVar);
        this.w = ord.u0(ord.h6, krdVar);
        this.f = new je0((krd) null);
        vg0 vg0Var = new vg0(context);
        this.b = vg0Var;
        vg0Var.setRoundRadius(an.M(24.0f));
        boolean z = qo6.a0;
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
        addView(vg0Var, tzg.d(48, 48.0f, i6, f, 11.0f, f2, 0.0f));
        xh0 xh0Var = new xh0(context, (byte) 5);
        this.c = xh0Var;
        e38.i(xh0Var);
        qsd.W(xh0Var, ord.A6, krdVar);
        xh0Var.setTextSize(17);
        if (qo6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        xh0Var.setGravity(i2 | 48);
        boolean z2 = qo6.a0;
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
        addView(xh0Var, tzg.d(-1, 20.0f, i7, f3, 14.5f, f4, 0.0f));
        i5b i5bVar = new i5b(context);
        this.d = i5bVar;
        i5bVar.setTextSize(14);
        if (qo6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        i5bVar.setGravity(i4 | 48);
        boolean z3 = qo6.a0;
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
        addView(i5bVar, tzg.d(-1, 20.0f, i8, f5, 37.5f, f6, 0.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        qsd.s(imageView, ord.g6, krdVar, PorterDuff.Mode.MULTIPLY);
        imageView.setVisibility(8);
        boolean z4 = qo6.a0;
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
        addView(imageView, tzg.d(-2, -2.0f, i9, f7, 0.0f, f8, 0.0f));
    }

    public final void a(String str, TLObject tLObject) {
        TLRPC.Chat chat;
        TLRPC.User user;
        String str2;
        TLRPC.UserStatus userStatus;
        float f;
        vg0 vg0Var = this.b;
        i5b i5bVar = this.d;
        xh0 xh0Var = this.c;
        if (tLObject == null && str == null) {
            this.h = null;
            xh0Var.k("");
            i5bVar.l("", false);
            vg0Var.setImageDrawable(null);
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
        je0 je0Var = this.f;
        if (user != null) {
            je0Var.q(user);
        } else if (chat != null) {
            je0Var.p(chat);
        } else {
            je0Var.j(this.n, "#", null, null);
        }
        if (user != null) {
            str2 = zfe.r(user);
        } else {
            str2 = chat.title;
        }
        xh0Var.k(str2);
        if (this.h != null) {
            i5bVar.setTextColor(this.s);
            i5bVar.l(this.h, false);
            if (vg0Var != null) {
                vg0Var.g(user, je0Var);
            }
        } else if (user != null) {
            if (user.bot) {
                i5bVar.setTextColor(this.s);
                if (user.bot_chat_history) {
                    i5bVar.l(qo6.M0(2131752889, null), false);
                } else {
                    i5bVar.l(qo6.M0(2131752890, null), false);
                }
            } else {
                long j = user.id;
                int i = this.r;
                if (j != mfe.h(i).e() && (((userStatus = user.status) == null || userStatus.expires <= ConnectionsManager.getInstance(i).getCurrentTime()) && !kq7.w1(i).f0.containsKey(Long.valueOf(user.id)))) {
                    i5bVar.setTextColor(this.s);
                    i5bVar.l(qo6.d0(i, user, null, null), false);
                } else {
                    i5bVar.setTextColor(this.w);
                    i5bVar.l(qo6.M0(2131747391, null), false);
                }
            }
            vg0Var.g(user, je0Var);
        } else if (chat != null) {
            i5bVar.setTextColor(this.s);
            if (yg2.T(chat) && !chat.megagroup) {
                int i2 = chat.participants_count;
                if (i2 != 0) {
                    i5bVar.l(qo6.G(i2, "Subscribers", new Object[0]), false);
                } else if (!yg2.t0(chat)) {
                    i5bVar.l(qo6.M0(2131752258, null), false);
                } else {
                    i5bVar.l(qo6.M0(2131752247, null), false);
                }
            } else {
                int i3 = chat.participants_count;
                if (i3 != 0) {
                    i5bVar.l(qo6.G(i3, "Members", new Object[0]), false);
                } else if (chat.has_geo) {
                    i5bVar.l(qo6.M0(2131748281, null), false);
                } else if (!yg2.t0(chat)) {
                    i5bVar.l(qo6.M0(2131748280, null), false);
                } else {
                    i5bVar.l(qo6.M0(2131748277, null), false);
                }
            }
            vg0Var.g(chat, je0Var);
        } else {
            vg0Var.setImageDrawable(je0Var);
        }
        if (chat != null && chat.forum) {
            f = 14.0f;
        } else {
            f = 24.0f;
        }
        vg0Var.setRoundRadius(an.M(f));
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(70.0f), 1073741824));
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
            krd krdVar = this.a;
            if (this.x) {
                this.s = ord.u0(ord.s6, krdVar);
                this.w = ord.u0(ord.h6, krdVar);
            }
            i5b i5bVar = this.d;
            if (i5bVar != null) {
                int textColor = i5bVar.getTextColor();
                if (textColor == i4 && i4 != (i2 = this.w)) {
                    i5bVar.setTextColor(i2);
                } else if (textColor == i3 && i3 != (i = this.s)) {
                    i5bVar.setTextColor(i);
                }
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void setCheckDisabled(boolean z) {
    }
}
