package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class q87 extends LinearLayout {
    public final mf0 a;
    public final ac b;
    public final TextView c;
    public final ad0 d;
    public final k0c e;
    public Drawable f;
    public boolean h;
    public boolean n;

    public q87(Context context, k0c k0cVar) {
        super(context);
        this.h = false;
        this.e = k0cVar;
        setOrientation(0);
        ad0 ad0Var = new ad0((k0c) null);
        this.d = ad0Var;
        ad0Var.s(bm.M(18.0f));
        mf0 mf0Var = new mf0(context);
        this.a = mf0Var;
        mf0Var.setRoundRadius(bm.M(14.0f));
        addView(mf0Var, o6f.k(8.0f, 4.0f, 0.0f, 0.0f, 28, 28));
        ac acVar = new ac(context, (byte) 26);
        this.b = acVar;
        r1c.X(acVar, p0c.A6, k0cVar);
        acVar.setTextSize(1, 15.0f);
        acVar.setSingleLine(true);
        acVar.setGravity(3);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        acVar.setEllipsize(truncateAt);
        addView(acVar, o6f.t(-2, -2, 16, 12, 0, 0, 0));
        TextView textView = new TextView(context);
        this.c = textView;
        r1c.X(textView, p0c.u6, k0cVar);
        textView.setTextSize(1, 15.0f);
        textView.setSingleLine(true);
        textView.setGravity(3);
        textView.setEllipsize(truncateAt);
        addView(textView, o6f.t(-2, -2, 16, 12, 0, 8, 0));
    }

    public final void a() {
        this.b.setPadding(0, 0, 0, 0);
        Drawable drawable = this.f;
        if (drawable != null) {
            if (drawable instanceof qm) {
                ((qm) drawable).o(this);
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
            if (drawable instanceof qm) {
                f = 24.0f;
            } else {
                f = 20.0f;
            }
            int M = bm.M(f);
            if (this.f instanceof qm) {
                f2 = -2.0f;
            } else {
                f2 = 0.0f;
            }
            int M2 = bm.M(f2);
            Drawable drawable2 = this.f;
            ac acVar = this.b;
            drawable2.setBounds(acVar.getLeft() + M2, ((acVar.getBottom() + acVar.getTop()) - M) / 2, acVar.getLeft() + M2 + M, ((acVar.getBottom() + acVar.getTop()) + M) / 2);
            Drawable drawable3 = this.f;
            if (drawable3 instanceof qm) {
                ((qm) drawable3).p(System.currentTimeMillis());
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
        if (drawable instanceof qm) {
            ((qm) drawable).b(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.n = false;
        Drawable drawable = this.f;
        if (drawable instanceof qm) {
            ((qm) drawable).o(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.h) {
            canvas.drawLine(bm.M(52.0f), getHeight() - 1, getWidth() - bm.M(8.0f), getHeight() - 1, p0c.h0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(36.0f), 1073741824));
    }

    public void setChat(TLRPC.Chat chat) {
        a();
        ac acVar = this.b;
        TextView textView = this.c;
        mf0 mf0Var = this.a;
        if (chat == null) {
            acVar.setText("");
            textView.setText("");
            mf0Var.setImageDrawable(null);
            return;
        }
        ad0 ad0Var = this.d;
        ad0Var.p(chat);
        TLRPC.ChatPhoto chatPhoto = chat.photo;
        if (chatPhoto != null && chatPhoto.photo_small != null) {
            mf0Var.g(chat, ad0Var);
        } else {
            mf0Var.setImageDrawable(ad0Var);
        }
        acVar.setText(chat.title);
        String K = bf2.K(chat, false);
        if (K != null) {
            textView.setText("@".concat(K));
        } else {
            textView.setText("");
        }
        mf0Var.setVisibility(0);
        textView.setVisibility(0);
    }

    public void setDivider(boolean z) {
        if (z != this.h) {
            this.h = z;
            setWillNotDraw(!z);
            invalidate();
        }
    }

    public void setEmojiSuggestion(qz6 qz6Var) {
        this.a.setVisibility(4);
        this.c.setVisibility(4);
        String str = qz6Var.a;
        if (str != null && str.startsWith("animated_")) {
            try {
                Drawable drawable = this.f;
                if (drawable instanceof qm) {
                    ((qm) drawable).o(this);
                    this.f = null;
                }
                qm m = qm.m(znc.t0, Long.parseLong(qz6Var.a.substring(9)), null, 0);
                this.f = m;
                if (this.n) {
                    m.b(this);
                }
            } catch (Exception unused) {
                this.f = sy3.g(qz6Var.a);
            }
        } else {
            this.f = sy3.g(qz6Var.a);
        }
        Drawable drawable2 = this.f;
        ac acVar = this.b;
        if (drawable2 == null) {
            acVar.setPadding(0, 0, 0, 0);
            StringBuilder sb = new StringBuilder();
            sb.append(qz6Var.a);
            sb.append(":  ");
            sb.append(qz6Var.b);
            acVar.setText(sb);
            return;
        }
        acVar.setPadding(bm.M(22.0f), 0, 0, 0);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(":  ");
        sb2.append(qz6Var.b);
        acVar.setText(sb2);
    }

    public void setIsDarkTheme(boolean z) {
        TextView textView = this.c;
        ac acVar = this.b;
        if (z) {
            r1c.q(acVar);
            r1c.q(textView);
            acVar.setTextColor(-1);
            textView.setTextColor(-4473925);
            return;
        }
        int i = p0c.A6;
        k0c k0cVar = this.e;
        r1c.X(acVar, i, k0cVar);
        r1c.X(textView, p0c.u6, k0cVar);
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
        mf0 mf0Var = this.a;
        if (user == null) {
            acVar.setText("");
            textView.setText("");
            mf0Var.setImageDrawable(null);
            return;
        }
        ad0 ad0Var = this.d;
        ad0Var.q(user);
        TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
        if (userProfilePhoto != null && userProfilePhoto.photo_small != null) {
            mf0Var.g(user, ad0Var);
        } else {
            mf0Var.setImageDrawable(ad0Var);
        }
        acVar.setText(moc.r(user));
        if (moc.p(user) != null) {
            textView.setText("@" + moc.p(user));
        } else {
            textView.setText("");
        }
        mf0Var.setVisibility(0);
        textView.setVisibility(0);
    }
}
