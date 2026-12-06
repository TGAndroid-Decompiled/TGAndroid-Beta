package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class u57 extends LinearLayout {
    public final gf0 a;
    public final zb b;
    public final TextView c;
    public final uc0 d;
    public final nvb e;
    public Drawable f;
    public boolean h;
    public boolean n;

    public u57(Context context, nvb nvbVar) {
        super(context);
        this.h = false;
        this.e = nvbVar;
        setOrientation(0);
        uc0 uc0Var = new uc0((nvb) null);
        this.d = uc0Var;
        uc0Var.s(ul.M(18.0f));
        gf0 gf0Var = new gf0(context);
        this.a = gf0Var;
        gf0Var.setRoundRadius(ul.M(14.0f));
        addView(gf0Var, n0f.k(8.0f, 4.0f, 0.0f, 0.0f, 28, 28));
        zb zbVar = new zb(context, (byte) 26);
        this.b = zbVar;
        qwb.X(zbVar, svb.G6, nvbVar);
        zbVar.setTextSize(1, 15.0f);
        zbVar.setSingleLine(true);
        zbVar.setGravity(3);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        zbVar.setEllipsize(truncateAt);
        addView(zbVar, n0f.t(-2, -2, 16, 12, 0, 0, 0));
        TextView textView = new TextView(context);
        this.c = textView;
        qwb.X(textView, svb.A6, nvbVar);
        textView.setTextSize(1, 15.0f);
        textView.setSingleLine(true);
        textView.setGravity(3);
        textView.setEllipsize(truncateAt);
        addView(textView, n0f.t(-2, -2, 16, 12, 0, 8, 0));
    }

    public final void a() {
        this.b.setPadding(0, 0, 0, 0);
        Drawable drawable = this.f;
        if (drawable != null) {
            if (drawable instanceof jm) {
                ((jm) drawable).o(this);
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
            if (drawable instanceof jm) {
                f = 24.0f;
            } else {
                f = 20.0f;
            }
            int M = ul.M(f);
            if (this.f instanceof jm) {
                f2 = -2.0f;
            } else {
                f2 = 0.0f;
            }
            int M2 = ul.M(f2);
            Drawable drawable2 = this.f;
            zb zbVar = this.b;
            drawable2.setBounds(zbVar.getLeft() + M2, ((zbVar.getBottom() + zbVar.getTop()) - M) / 2, zbVar.getLeft() + M2 + M, ((zbVar.getBottom() + zbVar.getTop()) + M) / 2);
            Drawable drawable3 = this.f;
            if (drawable3 instanceof jm) {
                ((jm) drawable3).p(System.currentTimeMillis());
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
        if (drawable instanceof jm) {
            ((jm) drawable).b(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.n = false;
        Drawable drawable = this.f;
        if (drawable instanceof jm) {
            ((jm) drawable).o(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.h) {
            canvas.drawLine(ul.M(52.0f), getHeight() - 1, getWidth() - ul.M(8.0f), getHeight() - 1, svb.j0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(36.0f), 1073741824));
    }

    public void setChat(TLRPC.Chat chat) {
        a();
        zb zbVar = this.b;
        TextView textView = this.c;
        gf0 gf0Var = this.a;
        if (chat == null) {
            zbVar.setText("");
            textView.setText("");
            gf0Var.setImageDrawable(null);
            return;
        }
        uc0 uc0Var = this.d;
        uc0Var.p(chat);
        TLRPC.ChatPhoto chatPhoto = chat.photo;
        if (chatPhoto != null && chatPhoto.photo_small != null) {
            gf0Var.g(chat, uc0Var);
        } else {
            gf0Var.setImageDrawable(uc0Var);
        }
        zbVar.setText(chat.title);
        String K = se2.K(chat, false);
        if (K != null) {
            textView.setText("@".concat(K));
        } else {
            textView.setText("");
        }
        gf0Var.setVisibility(0);
        textView.setVisibility(0);
    }

    public void setDivider(boolean z) {
        if (z != this.h) {
            this.h = z;
            setWillNotDraw(!z);
            invalidate();
        }
    }

    public void setEmojiSuggestion(uw6 uw6Var) {
        this.a.setVisibility(4);
        this.c.setVisibility(4);
        String str = uw6Var.a;
        if (str != null && str.startsWith("animated_")) {
            try {
                Drawable drawable = this.f;
                if (drawable instanceof jm) {
                    ((jm) drawable).o(this);
                    this.f = null;
                }
                jm m = jm.m(uic.t0, Long.parseLong(uw6Var.a.substring(9)), null, 0);
                this.f = m;
                if (this.n) {
                    m.b(this);
                }
            } catch (Exception unused) {
                this.f = yx3.g(uw6Var.a);
            }
        } else {
            this.f = yx3.g(uw6Var.a);
        }
        Drawable drawable2 = this.f;
        zb zbVar = this.b;
        if (drawable2 == null) {
            zbVar.setPadding(0, 0, 0, 0);
            StringBuilder sb = new StringBuilder();
            sb.append(uw6Var.a);
            sb.append(":  ");
            sb.append(uw6Var.b);
            zbVar.setText(sb);
            return;
        }
        zbVar.setPadding(ul.M(22.0f), 0, 0, 0);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(":  ");
        sb2.append(uw6Var.b);
        zbVar.setText(sb2);
    }

    public void setIsDarkTheme(boolean z) {
        TextView textView = this.c;
        zb zbVar = this.b;
        if (z) {
            qwb.q(zbVar);
            qwb.q(textView);
            zbVar.setTextColor(-1);
            textView.setTextColor(-4473925);
            return;
        }
        int i = svb.G6;
        nvb nvbVar = this.e;
        qwb.X(zbVar, i, nvbVar);
        qwb.X(textView, svb.A6, nvbVar);
    }

    public void setText(String str) {
        a();
        this.a.setVisibility(4);
        this.c.setVisibility(4);
        this.b.setText(str);
    }

    public void setUser(TLRPC.User user) {
        a();
        zb zbVar = this.b;
        TextView textView = this.c;
        gf0 gf0Var = this.a;
        if (user == null) {
            zbVar.setText("");
            textView.setText("");
            gf0Var.setImageDrawable(null);
            return;
        }
        uc0 uc0Var = this.d;
        uc0Var.q(user);
        TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
        if (userProfilePhoto != null && userProfilePhoto.photo_small != null) {
            gf0Var.g(user, uc0Var);
        } else {
            gf0Var.setImageDrawable(uc0Var);
        }
        zbVar.setText(ijc.r(user));
        if (ijc.p(user) != null) {
            textView.setText("@" + ijc.p(user));
        } else {
            textView.setText("");
        }
        gf0Var.setVisibility(0);
        textView.setVisibility(0);
    }
}
