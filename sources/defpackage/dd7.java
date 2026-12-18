package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class dd7 extends LinearLayout {
    public final xf0 a;
    public final ac b;
    public final TextView c;
    public final ld0 d;
    public final f6c e;
    public Drawable f;
    public boolean h;
    public boolean n;

    public dd7(Context context, f6c f6cVar) {
        super(context);
        this.h = false;
        this.e = f6cVar;
        setOrientation(0);
        ld0 ld0Var = new ld0((f6c) null);
        this.d = ld0Var;
        ld0Var.s(cm.M(18.0f));
        xf0 xf0Var = new xf0(context);
        this.a = xf0Var;
        xf0Var.setRoundRadius(cm.M(14.0f));
        addView(xf0Var, zdf.k(8.0f, 4.0f, 0.0f, 0.0f, 28, 28));
        ac acVar = new ac(context, (byte) 26);
        this.b = acVar;
        m7c.X(acVar, j6c.A6, f6cVar);
        acVar.setTextSize(1, 15.0f);
        acVar.setSingleLine(true);
        acVar.setGravity(3);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        acVar.setEllipsize(truncateAt);
        addView(acVar, zdf.t(-2, -2, 16, 12, 0, 0, 0));
        TextView textView = new TextView(context);
        this.c = textView;
        m7c.X(textView, j6c.u6, f6cVar);
        textView.setTextSize(1, 15.0f);
        textView.setSingleLine(true);
        textView.setGravity(3);
        textView.setEllipsize(truncateAt);
        addView(textView, zdf.t(-2, -2, 16, 12, 0, 8, 0));
    }

    public final void a() {
        this.b.setPadding(0, 0, 0, 0);
        Drawable drawable = this.f;
        if (drawable != null) {
            if (drawable instanceof rm) {
                ((rm) drawable).o(this);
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
            if (drawable instanceof rm) {
                f = 24.0f;
            } else {
                f = 20.0f;
            }
            int M = cm.M(f);
            if (this.f instanceof rm) {
                f2 = -2.0f;
            } else {
                f2 = 0.0f;
            }
            int M2 = cm.M(f2);
            Drawable drawable2 = this.f;
            ac acVar = this.b;
            drawable2.setBounds(acVar.getLeft() + M2, ((acVar.getBottom() + acVar.getTop()) - M) / 2, acVar.getLeft() + M2 + M, ((acVar.getBottom() + acVar.getTop()) + M) / 2);
            Drawable drawable3 = this.f;
            if (drawable3 instanceof rm) {
                ((rm) drawable3).p(System.currentTimeMillis());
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
        if (drawable instanceof rm) {
            ((rm) drawable).b(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.n = false;
        Drawable drawable = this.f;
        if (drawable instanceof rm) {
            ((rm) drawable).o(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.h) {
            canvas.drawLine(cm.M(52.0f), getHeight() - 1, getWidth() - cm.M(8.0f), getHeight() - 1, j6c.h0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(36.0f), 1073741824));
    }

    public void setChat(TLRPC.Chat chat) {
        a();
        ac acVar = this.b;
        TextView textView = this.c;
        xf0 xf0Var = this.a;
        if (chat == null) {
            acVar.setText("");
            textView.setText("");
            xf0Var.setImageDrawable(null);
            return;
        }
        ld0 ld0Var = this.d;
        ld0Var.p(chat);
        TLRPC.ChatPhoto chatPhoto = chat.photo;
        if (chatPhoto != null && chatPhoto.photo_small != null) {
            xf0Var.g(chat, ld0Var);
        } else {
            xf0Var.setImageDrawable(ld0Var);
        }
        acVar.setText(chat.title);
        String K = dg2.K(chat, false);
        if (K != null) {
            textView.setText("@".concat(K));
        } else {
            textView.setText("");
        }
        xf0Var.setVisibility(0);
        textView.setVisibility(0);
    }

    public void setDivider(boolean z) {
        if (z != this.h) {
            this.h = z;
            setWillNotDraw(!z);
            invalidate();
        }
    }

    public void setEmojiSuggestion(h47 h47Var) {
        this.a.setVisibility(4);
        this.c.setVisibility(4);
        String str = h47Var.a;
        if (str != null && str.startsWith("animated_")) {
            try {
                Drawable drawable = this.f;
                if (drawable instanceof rm) {
                    ((rm) drawable).o(this);
                    this.f = null;
                }
                rm m = rm.m(ztc.w0, Long.parseLong(h47Var.a.substring(9)), null, 0);
                this.f = m;
                if (this.n) {
                    m.b(this);
                }
            } catch (Exception unused) {
                this.f = m14.g(h47Var.a);
            }
        } else {
            this.f = m14.g(h47Var.a);
        }
        Drawable drawable2 = this.f;
        ac acVar = this.b;
        if (drawable2 == null) {
            acVar.setPadding(0, 0, 0, 0);
            StringBuilder sb = new StringBuilder();
            sb.append(h47Var.a);
            sb.append(":  ");
            sb.append(h47Var.b);
            acVar.setText(sb);
            return;
        }
        acVar.setPadding(cm.M(22.0f), 0, 0, 0);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(":  ");
        sb2.append(h47Var.b);
        acVar.setText(sb2);
    }

    public void setIsDarkTheme(boolean z) {
        TextView textView = this.c;
        ac acVar = this.b;
        if (z) {
            m7c.q(acVar);
            m7c.q(textView);
            acVar.setTextColor(-1);
            textView.setTextColor(-4473925);
            return;
        }
        int i = j6c.A6;
        f6c f6cVar = this.e;
        m7c.X(acVar, i, f6cVar);
        m7c.X(textView, j6c.u6, f6cVar);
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
        xf0 xf0Var = this.a;
        if (user == null) {
            acVar.setText("");
            textView.setText("");
            xf0Var.setImageDrawable(null);
            return;
        }
        ld0 ld0Var = this.d;
        ld0Var.q(user);
        TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
        if (userProfilePhoto != null && userProfilePhoto.photo_small != null) {
            xf0Var.g(user, ld0Var);
        } else {
            xf0Var.setImageDrawable(ld0Var);
        }
        acVar.setText(muc.r(user));
        if (muc.p(user) != null) {
            textView.setText("@" + muc.p(user));
        } else {
            textView.setText("");
        }
        xf0Var.setVisibility(0);
        textView.setVisibility(0);
    }
}
