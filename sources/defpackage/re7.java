package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class re7 extends LinearLayout {
    public final yg0 a;
    public final ac b;
    public final TextView c;
    public final le0 d;
    public final h8c e;
    public Drawable f;
    public boolean h;
    public boolean n;

    public re7(Context context, h8c h8cVar) {
        super(context);
        this.h = false;
        this.e = h8cVar;
        setOrientation(0);
        le0 le0Var = new le0((h8c) null);
        this.d = le0Var;
        le0Var.s(cn.M(18.0f));
        yg0 yg0Var = new yg0(context);
        this.a = yg0Var;
        yg0Var.setRoundRadius(cn.M(14.0f));
        addView(yg0Var, mgf.k(8.0f, 4.0f, 0.0f, 0.0f, 28, 28));
        ac acVar = new ac(context, (byte) 26);
        this.b = acVar;
        n9c.X(acVar, l8c.A6, h8cVar);
        acVar.setTextSize(1, 15.0f);
        acVar.setSingleLine(true);
        acVar.setGravity(3);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        acVar.setEllipsize(truncateAt);
        addView(acVar, mgf.t(-2, -2, 16, 12, 0, 0, 0));
        TextView textView = new TextView(context);
        this.c = textView;
        n9c.X(textView, l8c.u6, h8cVar);
        textView.setTextSize(1, 15.0f);
        textView.setSingleLine(true);
        textView.setGravity(3);
        textView.setEllipsize(truncateAt);
        addView(textView, mgf.t(-2, -2, 16, 12, 0, 8, 0));
    }

    public final void a() {
        this.b.setPadding(0, 0, 0, 0);
        Drawable drawable = this.f;
        if (drawable != null) {
            if (drawable instanceof rn) {
                ((rn) drawable).o(this);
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
            if (drawable instanceof rn) {
                f = 24.0f;
            } else {
                f = 20.0f;
            }
            int M = cn.M(f);
            if (this.f instanceof rn) {
                f2 = -2.0f;
            } else {
                f2 = 0.0f;
            }
            int M2 = cn.M(f2);
            Drawable drawable2 = this.f;
            ac acVar = this.b;
            drawable2.setBounds(acVar.getLeft() + M2, ((acVar.getBottom() + acVar.getTop()) - M) / 2, acVar.getLeft() + M2 + M, ((acVar.getBottom() + acVar.getTop()) + M) / 2);
            Drawable drawable3 = this.f;
            if (drawable3 instanceof rn) {
                ((rn) drawable3).p(System.currentTimeMillis());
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
        if (drawable instanceof rn) {
            ((rn) drawable).b(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.n = false;
        Drawable drawable = this.f;
        if (drawable instanceof rn) {
            ((rn) drawable).o(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.h) {
            canvas.drawLine(cn.M(52.0f), getHeight() - 1, getWidth() - cn.M(8.0f), getHeight() - 1, l8c.h0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(36.0f), 1073741824));
    }

    public void setChat(TLRPC.Chat chat) {
        a();
        ac acVar = this.b;
        TextView textView = this.c;
        yg0 yg0Var = this.a;
        if (chat == null) {
            acVar.setText("");
            textView.setText("");
            yg0Var.setImageDrawable(null);
            return;
        }
        le0 le0Var = this.d;
        le0Var.p(chat);
        TLRPC.ChatPhoto chatPhoto = chat.photo;
        if (chatPhoto != null && chatPhoto.photo_small != null) {
            yg0Var.g(chat, le0Var);
        } else {
            yg0Var.setImageDrawable(le0Var);
        }
        acVar.setText(chat.title);
        String K = hh2.K(chat, false);
        if (K != null) {
            textView.setText("@".concat(K));
        } else {
            textView.setText("");
        }
        yg0Var.setVisibility(0);
        textView.setVisibility(0);
    }

    public void setDivider(boolean z) {
        if (z != this.h) {
            this.h = z;
            setWillNotDraw(!z);
            invalidate();
        }
    }

    public void setEmojiSuggestion(t57 t57Var) {
        this.a.setVisibility(4);
        this.c.setVisibility(4);
        String str = t57Var.a;
        if (str != null && str.startsWith("animated_")) {
            try {
                Drawable drawable = this.f;
                if (drawable instanceof rn) {
                    ((rn) drawable).o(this);
                    this.f = null;
                }
                rn m = rn.m(hwc.w0, Long.parseLong(t57Var.a.substring(9)), null, 0);
                this.f = m;
                if (this.n) {
                    m.b(this);
                }
            } catch (Exception unused) {
                this.f = u24.g(t57Var.a);
            }
        } else {
            this.f = u24.g(t57Var.a);
        }
        Drawable drawable2 = this.f;
        ac acVar = this.b;
        if (drawable2 == null) {
            acVar.setPadding(0, 0, 0, 0);
            StringBuilder sb = new StringBuilder();
            sb.append(t57Var.a);
            sb.append(":  ");
            sb.append(t57Var.b);
            acVar.setText(sb);
            return;
        }
        acVar.setPadding(cn.M(22.0f), 0, 0, 0);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(":  ");
        sb2.append(t57Var.b);
        acVar.setText(sb2);
    }

    public void setIsDarkTheme(boolean z) {
        TextView textView = this.c;
        ac acVar = this.b;
        if (z) {
            n9c.q(acVar);
            n9c.q(textView);
            acVar.setTextColor(-1);
            textView.setTextColor(-4473925);
            return;
        }
        int i = l8c.A6;
        h8c h8cVar = this.e;
        n9c.X(acVar, i, h8cVar);
        n9c.X(textView, l8c.u6, h8cVar);
    }

    public void setText(String str) {
        a();
        this.a.setVisibility(4);
        this.c.setVisibility(4);
        this.b.setText(str);
    }

    public void setUser(TLRPC.User user) {
        a();
        ac acVar = this.b;
        TextView textView = this.c;
        yg0 yg0Var = this.a;
        if (user == null) {
            acVar.setText("");
            textView.setText("");
            yg0Var.setImageDrawable(null);
            return;
        }
        le0 le0Var = this.d;
        le0Var.q(user);
        TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
        if (userProfilePhoto != null && userProfilePhoto.photo_small != null) {
            yg0Var.g(user, le0Var);
        } else {
            yg0Var.setImageDrawable(le0Var);
        }
        acVar.setText(uwc.r(user));
        if (uwc.p(user) != null) {
            textView.setText("@" + uwc.p(user));
        } else {
            textView.setText("");
        }
        yg0Var.setVisibility(0);
        textView.setVisibility(0);
    }
}
