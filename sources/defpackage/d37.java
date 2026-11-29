package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class d37 extends LinearLayout {
    public final df0 a;
    public final xb b;
    public final TextView c;
    public final rc0 d;
    public final wqb e;
    public Drawable f;
    public boolean h;
    public boolean n;

    public d37(Context context, wqb wqbVar) {
        super(context);
        this.h = false;
        this.e = wqbVar;
        setOrientation(0);
        rc0 rc0Var = new rc0((wqb) null);
        this.d = rc0Var;
        rc0Var.s(hm.L(18.0f));
        df0 df0Var = new df0(context);
        this.a = df0Var;
        df0Var.setRoundRadius(hm.L(14.0f));
        addView(df0Var, dve.k(8.0f, 4.0f, 0.0f, 0.0f, 28, 28));
        xb xbVar = new xb(context, (byte) 26);
        this.b = xbVar;
        asb.X(xbVar, brb.G6, wqbVar);
        xbVar.setTextSize(1, 15.0f);
        xbVar.setSingleLine(true);
        xbVar.setGravity(3);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        xbVar.setEllipsize(truncateAt);
        addView(xbVar, dve.t(-2, -2, 16, 12, 0, 0, 0));
        TextView textView = new TextView(context);
        this.c = textView;
        asb.X(textView, brb.A6, wqbVar);
        textView.setTextSize(1, 15.0f);
        textView.setSingleLine(true);
        textView.setGravity(3);
        textView.setEllipsize(truncateAt);
        addView(textView, dve.t(-2, -2, 16, 12, 0, 8, 0));
    }

    public final void a() {
        this.b.setPadding(0, 0, 0, 0);
        Drawable drawable = this.f;
        if (drawable != null) {
            if (drawable instanceof wm) {
                ((wm) drawable).o(this);
            }
            this.f = null;
            invalidate();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        super.dispatchDraw(canvas);
        Drawable drawable = this.f;
        if (drawable != null) {
            if (drawable instanceof wm) {
                f = 24.0f;
            } else {
                f = 20.0f;
            }
            int L = hm.L(f);
            if (this.f instanceof wm) {
                f2 = -2.0f;
            } else {
                f2 = 0.0f;
            }
            int L2 = hm.L(f2);
            Drawable drawable2 = this.f;
            xb xbVar = this.b;
            drawable2.setBounds(xbVar.getLeft() + L2, ((xbVar.getBottom() + xbVar.getTop()) - L) / 2, xbVar.getLeft() + L2 + L, ((xbVar.getBottom() + xbVar.getTop()) + L) / 2);
            Drawable drawable3 = this.f;
            if (drawable3 instanceof wm) {
                ((wm) drawable3).p(System.currentTimeMillis());
            }
            this.f.draw(canvas);
        }
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.b.invalidate();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.n = true;
        Drawable drawable = this.f;
        if (drawable instanceof wm) {
            ((wm) drawable).b(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.n = false;
        Drawable drawable = this.f;
        if (drawable instanceof wm) {
            ((wm) drawable).o(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.h) {
            canvas.drawLine(hm.L(52.0f), getHeight() - 1, getWidth() - hm.L(8.0f), getHeight() - 1, brb.j0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(36.0f), 1073741824));
    }

    public void setChat(TLRPC.Chat chat) {
        a();
        xb xbVar = this.b;
        TextView textView = this.c;
        df0 df0Var = this.a;
        if (chat == null) {
            xbVar.setText("");
            textView.setText("");
            df0Var.setImageDrawable(null);
            return;
        }
        rc0 rc0Var = this.d;
        rc0Var.p(chat);
        TLRPC.ChatPhoto chatPhoto = chat.photo;
        if (chatPhoto != null && chatPhoto.photo_small != null) {
            df0Var.g(chat, rc0Var);
        } else {
            df0Var.setImageDrawable(rc0Var);
        }
        xbVar.setText(chat.title);
        String K = de2.K(chat, false);
        if (K != null) {
            textView.setText("@".concat(K));
        } else {
            textView.setText("");
        }
        df0Var.setVisibility(0);
        textView.setVisibility(0);
    }

    public void setDivider(boolean z) {
        if (z != this.h) {
            this.h = z;
            setWillNotDraw(!z);
            invalidate();
        }
    }

    public void setEmojiSuggestion(eu6 eu6Var) {
        this.a.setVisibility(4);
        this.c.setVisibility(4);
        String str = eu6Var.a;
        if (str != null && str.startsWith("animated_")) {
            try {
                Drawable drawable = this.f;
                if (drawable instanceof wm) {
                    ((wm) drawable).o(this);
                    this.f = null;
                }
                wm m = wm.m(aec.t0, Long.parseLong(eu6Var.a.substring(9)), null, 0);
                this.f = m;
                if (this.n) {
                    m.b(this);
                }
            } catch (Exception unused) {
                this.f = uw3.g(eu6Var.a);
            }
        } else {
            this.f = uw3.g(eu6Var.a);
        }
        Drawable drawable2 = this.f;
        xb xbVar = this.b;
        if (drawable2 == null) {
            xbVar.setPadding(0, 0, 0, 0);
            StringBuilder sb = new StringBuilder();
            sb.append(eu6Var.a);
            sb.append(":  ");
            sb.append(eu6Var.b);
            xbVar.setText(sb);
            return;
        }
        xbVar.setPadding(hm.L(22.0f), 0, 0, 0);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(":  ");
        sb2.append(eu6Var.b);
        xbVar.setText(sb2);
    }

    public void setIsDarkTheme(boolean z) {
        TextView textView = this.c;
        xb xbVar = this.b;
        if (z) {
            asb.q(xbVar);
            asb.q(textView);
            xbVar.setTextColor(-1);
            textView.setTextColor(-4473925);
            return;
        }
        int i = brb.G6;
        wqb wqbVar = this.e;
        asb.X(xbVar, i, wqbVar);
        asb.X(textView, brb.A6, wqbVar);
    }

    public void setText(String str) {
        a();
        this.a.setVisibility(4);
        this.c.setVisibility(4);
        this.b.setText(str);
    }

    public void setUser(TLRPC.User user) {
        a();
        xb xbVar = this.b;
        TextView textView = this.c;
        df0 df0Var = this.a;
        if (user == null) {
            xbVar.setText("");
            textView.setText("");
            df0Var.setImageDrawable(null);
            return;
        }
        rc0 rc0Var = this.d;
        rc0Var.q(user);
        TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
        if (userProfilePhoto != null && userProfilePhoto.photo_small != null) {
            df0Var.g(user, rc0Var);
        } else {
            df0Var.setImageDrawable(rc0Var);
        }
        xbVar.setText(nec.r(user));
        if (nec.p(user) != null) {
            textView.setText("@" + nec.p(user));
        } else {
            textView.setText("");
        }
        df0Var.setVisibility(0);
        textView.setVisibility(0);
    }
}
