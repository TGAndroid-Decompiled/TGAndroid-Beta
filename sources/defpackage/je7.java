package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class je7 extends LinearLayout {
    public final vg0 a;
    public final ac b;
    public final TextView c;
    public final je0 d;
    public final krd e;
    public Drawable f;
    public boolean h;
    public boolean n;

    public je7(Context context, krd krdVar) {
        super(context);
        this.h = false;
        this.e = krdVar;
        setOrientation(0);
        je0 je0Var = new je0((krd) null);
        this.d = je0Var;
        je0Var.s(an.M(18.0f));
        vg0 vg0Var = new vg0(context);
        this.a = vg0Var;
        vg0Var.setRoundRadius(an.M(14.0f));
        addView(vg0Var, tzg.k(8.0f, 4.0f, 0.0f, 0.0f, 28, 28));
        ac acVar = new ac(context, (byte) 26);
        this.b = acVar;
        qsd.X(acVar, ord.A6, krdVar);
        acVar.setTextSize(1, 15.0f);
        acVar.setSingleLine(true);
        acVar.setGravity(3);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        acVar.setEllipsize(truncateAt);
        addView(acVar, tzg.t(-2, -2, 16, 12, 0, 0, 0));
        TextView textView = new TextView(context);
        this.c = textView;
        qsd.X(textView, ord.u6, krdVar);
        textView.setTextSize(1, 15.0f);
        textView.setSingleLine(true);
        textView.setGravity(3);
        textView.setEllipsize(truncateAt);
        addView(textView, tzg.t(-2, -2, 16, 12, 0, 8, 0));
    }

    public final void a() {
        this.b.setPadding(0, 0, 0, 0);
        Drawable drawable = this.f;
        if (drawable != null) {
            if (drawable instanceof pn) {
                ((pn) drawable).o(this);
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
            if (drawable instanceof pn) {
                f = 24.0f;
            } else {
                f = 20.0f;
            }
            int M = an.M(f);
            if (this.f instanceof pn) {
                f2 = -2.0f;
            } else {
                f2 = 0.0f;
            }
            int M2 = an.M(f2);
            Drawable drawable2 = this.f;
            ac acVar = this.b;
            drawable2.setBounds(acVar.getLeft() + M2, ((acVar.getBottom() + acVar.getTop()) - M) / 2, acVar.getLeft() + M2 + M, ((acVar.getBottom() + acVar.getTop()) + M) / 2);
            Drawable drawable3 = this.f;
            if (drawable3 instanceof pn) {
                ((pn) drawable3).p(System.currentTimeMillis());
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
        if (drawable instanceof pn) {
            ((pn) drawable).b(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.n = false;
        Drawable drawable = this.f;
        if (drawable instanceof pn) {
            ((pn) drawable).o(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.h) {
            canvas.drawLine(an.M(52.0f), getHeight() - 1, getWidth() - an.M(8.0f), getHeight() - 1, ord.h0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(36.0f), 1073741824));
    }

    public void setChat(TLRPC.Chat chat) {
        a();
        ac acVar = this.b;
        TextView textView = this.c;
        vg0 vg0Var = this.a;
        if (chat == null) {
            acVar.setText("");
            textView.setText("");
            vg0Var.setImageDrawable(null);
            return;
        }
        je0 je0Var = this.d;
        je0Var.p(chat);
        TLRPC.ChatPhoto chatPhoto = chat.photo;
        if (chatPhoto != null && chatPhoto.photo_small != null) {
            vg0Var.g(chat, je0Var);
        } else {
            vg0Var.setImageDrawable(je0Var);
        }
        acVar.setText(chat.title);
        String K = yg2.K(chat, false);
        if (K != null) {
            textView.setText("@".concat(K));
        } else {
            textView.setText("");
        }
        vg0Var.setVisibility(0);
        textView.setVisibility(0);
    }

    public void setDivider(boolean z) {
        if (z != this.h) {
            this.h = z;
            setWillNotDraw(!z);
            invalidate();
        }
    }

    public void setEmojiSuggestion(m57 m57Var) {
        this.a.setVisibility(4);
        this.c.setVisibility(4);
        String str = m57Var.a;
        if (str != null && str.startsWith("animated_")) {
            try {
                Drawable drawable = this.f;
                if (drawable instanceof pn) {
                    ((pn) drawable).o(this);
                    this.f = null;
                }
                pn m = pn.m(mfe.w0, Long.parseLong(m57Var.a.substring(9)), null, 0);
                this.f = m;
                if (this.n) {
                    m.b(this);
                }
            } catch (Exception unused) {
                this.f = p24.g(m57Var.a);
            }
        } else {
            this.f = p24.g(m57Var.a);
        }
        Drawable drawable2 = this.f;
        ac acVar = this.b;
        if (drawable2 == null) {
            acVar.setPadding(0, 0, 0, 0);
            StringBuilder sb = new StringBuilder();
            sb.append(m57Var.a);
            sb.append(":  ");
            sb.append(m57Var.b);
            acVar.setText(sb);
            return;
        }
        acVar.setPadding(an.M(22.0f), 0, 0, 0);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(":  ");
        sb2.append(m57Var.b);
        acVar.setText(sb2);
    }

    public void setIsDarkTheme(boolean z) {
        TextView textView = this.c;
        ac acVar = this.b;
        if (z) {
            qsd.q(acVar);
            qsd.q(textView);
            acVar.setTextColor(-1);
            textView.setTextColor(-4473925);
            return;
        }
        int i = ord.A6;
        krd krdVar = this.e;
        qsd.X(acVar, i, krdVar);
        qsd.X(textView, ord.u6, krdVar);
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
        vg0 vg0Var = this.a;
        if (user == null) {
            acVar.setText("");
            textView.setText("");
            vg0Var.setImageDrawable(null);
            return;
        }
        je0 je0Var = this.d;
        je0Var.q(user);
        TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
        if (userProfilePhoto != null && userProfilePhoto.photo_small != null) {
            vg0Var.g(user, je0Var);
        } else {
            vg0Var.setImageDrawable(je0Var);
        }
        acVar.setText(zfe.r(user));
        if (zfe.p(user) != null) {
            textView.setText("@" + zfe.p(user));
        } else {
            textView.setText("");
        }
        vg0Var.setVisibility(0);
        textView.setVisibility(0);
    }
}
