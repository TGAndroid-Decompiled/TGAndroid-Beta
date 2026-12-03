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
public final class tgc extends FrameLayout implements otb {
    public final rtb a;
    public final af0 b;
    public final cg0 c;
    public final tra d;
    public final ImageView e;
    public final oc0 f;
    public String h;
    public int n;
    public final int r;
    public int s;
    public int w;
    public final boolean x;

    public tgc(Context context, rtb rtbVar) {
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
        this.r = xgc.t0;
        this.x = true;
        this.a = rtbVar;
        this.s = wtb.v0(wtb.y6, rtbVar);
        this.w = wtb.v0(wtb.n6, rtbVar);
        this.f = new oc0((rtb) null);
        af0 af0Var = new af0(context);
        this.b = af0Var;
        af0Var.setRoundRadius(ol.M(24.0f));
        boolean z = of6.a0;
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
        addView(af0Var, sye.d(48, 48.0f, i6, f, 11.0f, f2, 0.0f));
        cg0 cg0Var = new cg0(context, (byte) 5);
        this.c = cg0Var;
        ds7.i(cg0Var);
        uub.W(cg0Var, wtb.G6, rtbVar);
        cg0Var.setTextSize(17);
        if (of6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        cg0Var.setGravity(i2 | 48);
        boolean z2 = of6.a0;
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
        addView(cg0Var, sye.d(-1, 20.0f, i7, f3, 14.5f, f4, 0.0f));
        tra traVar = new tra(context);
        this.d = traVar;
        traVar.setTextSize(14);
        if (of6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        traVar.setGravity(i4 | 48);
        boolean z3 = of6.a0;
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
        addView(traVar, sye.d(-1, 20.0f, i8, f5, 37.5f, f6, 0.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        uub.s(imageView, wtb.m6, rtbVar, PorterDuff.Mode.MULTIPLY);
        imageView.setVisibility(8);
        boolean z4 = of6.a0;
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
        af0 af0Var = this.b;
        tra traVar = this.d;
        cg0 cg0Var = this.c;
        if (tLObject == null && str == null) {
            this.h = null;
            cg0Var.k("");
            traVar.l("", false);
            af0Var.setImageDrawable(null);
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
        oc0 oc0Var = this.f;
        if (user != null) {
            oc0Var.q(user);
        } else if (chat != null) {
            oc0Var.p(chat);
        } else {
            oc0Var.j(this.n, "#", null, null);
        }
        if (user != null) {
            str2 = lhc.r(user);
        } else {
            str2 = chat.title;
        }
        cg0Var.k(str2);
        if (this.h != null) {
            traVar.setTextColor(this.s);
            traVar.l(this.h, false);
            if (af0Var != null) {
                af0Var.g(user, oc0Var);
            }
        } else if (user != null) {
            if (user.bot) {
                traVar.setTextColor(this.s);
                if (user.bot_chat_history) {
                    traVar.l(of6.M0(2131752919, null), false);
                } else {
                    traVar.l(of6.M0(2131752920, null), false);
                }
            } else {
                long j = user.id;
                int i = this.r;
                if (j != xgc.h(i).e() && (((userStatus = user.status) == null || userStatus.expires <= ConnectionsManager.getInstance(i).getCurrentTime()) && !yg7.s1(i).a0.containsKey(Long.valueOf(user.id)))) {
                    traVar.setTextColor(this.s);
                    traVar.l(of6.d0(i, user, null, null), false);
                } else {
                    traVar.setTextColor(this.w);
                    traVar.l(of6.M0(2131747540, null), false);
                }
            }
            af0Var.g(user, oc0Var);
        } else if (chat != null) {
            traVar.setTextColor(this.s);
            if (ne2.T(chat) && !chat.megagroup) {
                int i2 = chat.participants_count;
                if (i2 != 0) {
                    traVar.l(of6.G(i2, "Subscribers", new Object[0]), false);
                } else if (!ne2.t0(chat)) {
                    traVar.l(of6.M0(2131752291, null), false);
                } else {
                    traVar.l(of6.M0(2131752280, null), false);
                }
            } else {
                int i3 = chat.participants_count;
                if (i3 != 0) {
                    traVar.l(of6.G(i3, "Members", new Object[0]), false);
                } else if (chat.has_geo) {
                    traVar.l(of6.M0(2131748385, null), false);
                } else if (!ne2.t0(chat)) {
                    traVar.l(of6.M0(2131748384, null), false);
                } else {
                    traVar.l(of6.M0(2131748381, null), false);
                }
            }
            af0Var.g(chat, oc0Var);
        } else {
            af0Var.setImageDrawable(oc0Var);
        }
        if (chat != null && chat.forum) {
            f = 14.0f;
        } else {
            f = 24.0f;
        }
        af0Var.setRoundRadius(ol.M(f));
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(70.0f), 1073741824));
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
            rtb rtbVar = this.a;
            if (this.x) {
                this.s = wtb.v0(wtb.y6, rtbVar);
                this.w = wtb.v0(wtb.n6, rtbVar);
            }
            tra traVar = this.d;
            if (traVar != null) {
                int textColor = traVar.getTextColor();
                if (textColor == i4 && i4 != (i2 = this.w)) {
                    traVar.setTextColor(i2);
                } else if (textColor == i3 && i3 != (i = this.s)) {
                    traVar.setTextColor(i);
                }
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void setCheckDisabled(boolean z) {
    }
}
