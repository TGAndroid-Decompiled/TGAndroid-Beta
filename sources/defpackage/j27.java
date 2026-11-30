package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class j27 extends LinearLayout {
    public final de0 a;
    public final wb b;
    public final TextView c;
    public final rb0 d;
    public final kqb e;
    public Drawable f;
    public boolean h;
    public boolean n;

    public j27(Context context, kqb kqbVar) {
        super(context);
        this.h = false;
        this.e = kqbVar;
        setOrientation(0);
        rb0 rb0Var = new rb0((kqb) null);
        this.d = rb0Var;
        rb0Var.s(gl.M(18.0f));
        de0 de0Var = new de0(context);
        this.a = de0Var;
        de0Var.setRoundRadius(gl.M(14.0f));
        addView(de0Var, que.k(8.0f, 4.0f, 0.0f, 0.0f, 28, 28));
        wb wbVar = new wb(context, (byte) 26);
        this.b = wbVar;
        nrb.X(wbVar, pqb.G6, kqbVar);
        wbVar.setTextSize(1, 15.0f);
        wbVar.setSingleLine(true);
        wbVar.setGravity(3);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        wbVar.setEllipsize(truncateAt);
        addView(wbVar, que.t(-2, -2, 16, 12, 0, 0, 0));
        TextView textView = new TextView(context);
        this.c = textView;
        nrb.X(textView, pqb.A6, kqbVar);
        textView.setTextSize(1, 15.0f);
        textView.setSingleLine(true);
        textView.setGravity(3);
        textView.setEllipsize(truncateAt);
        addView(textView, que.t(-2, -2, 16, 12, 0, 8, 0));
    }

    public final void a() {
        this.b.setPadding(0, 0, 0, 0);
        Drawable drawable = this.f;
        if (drawable != null) {
            if (drawable instanceof vl) {
                ((vl) drawable).o(this);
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
            if (drawable instanceof vl) {
                f = 24.0f;
            } else {
                f = 20.0f;
            }
            int M = gl.M(f);
            if (this.f instanceof vl) {
                f2 = -2.0f;
            } else {
                f2 = 0.0f;
            }
            int M2 = gl.M(f2);
            Drawable drawable2 = this.f;
            wb wbVar = this.b;
            drawable2.setBounds(wbVar.getLeft() + M2, ((wbVar.getBottom() + wbVar.getTop()) - M) / 2, wbVar.getLeft() + M2 + M, ((wbVar.getBottom() + wbVar.getTop()) + M) / 2);
            Drawable drawable3 = this.f;
            if (drawable3 instanceof vl) {
                ((vl) drawable3).p(System.currentTimeMillis());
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
        if (drawable instanceof vl) {
            ((vl) drawable).b(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.n = false;
        Drawable drawable = this.f;
        if (drawable instanceof vl) {
            ((vl) drawable).o(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.h) {
            canvas.drawLine(gl.M(52.0f), getHeight() - 1, getWidth() - gl.M(8.0f), getHeight() - 1, pqb.j0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(36.0f), 1073741824));
    }

    public void setChat(TLRPC.Chat chat) {
        a();
        wb wbVar = this.b;
        TextView textView = this.c;
        de0 de0Var = this.a;
        if (chat == null) {
            wbVar.setText("");
            textView.setText("");
            de0Var.setImageDrawable(null);
            return;
        }
        rb0 rb0Var = this.d;
        rb0Var.p(chat);
        TLRPC.ChatPhoto chatPhoto = chat.photo;
        if (chatPhoto != null && chatPhoto.photo_small != null) {
            de0Var.g(chat, rb0Var);
        } else {
            de0Var.setImageDrawable(rb0Var);
        }
        wbVar.setText(chat.title);
        String K = fd2.K(chat, false);
        if (K != null) {
            textView.setText("@".concat(K));
        } else {
            textView.setText("");
        }
        de0Var.setVisibility(0);
        textView.setVisibility(0);
    }

    public void setDivider(boolean z) {
        if (z != this.h) {
            this.h = z;
            setWillNotDraw(!z);
            invalidate();
        }
    }

    public void setEmojiSuggestion(kt6 kt6Var) {
        this.a.setVisibility(4);
        this.c.setVisibility(4);
        String str = kt6Var.a;
        if (str != null && str.startsWith("animated_")) {
            try {
                Drawable drawable = this.f;
                if (drawable instanceof vl) {
                    ((vl) drawable).o(this);
                    this.f = null;
                }
                vl m = vl.m(pdc.t0, Long.parseLong(kt6Var.a.substring(9)), null, 0);
                this.f = m;
                if (this.n) {
                    m.b(this);
                }
            } catch (Exception unused) {
                this.f = yv3.g(kt6Var.a);
            }
        } else {
            this.f = yv3.g(kt6Var.a);
        }
        Drawable drawable2 = this.f;
        wb wbVar = this.b;
        if (drawable2 == null) {
            wbVar.setPadding(0, 0, 0, 0);
            StringBuilder sb = new StringBuilder();
            sb.append(kt6Var.a);
            sb.append(":  ");
            sb.append(kt6Var.b);
            wbVar.setText(sb);
            return;
        }
        wbVar.setPadding(gl.M(22.0f), 0, 0, 0);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(":  ");
        sb2.append(kt6Var.b);
        wbVar.setText(sb2);
    }

    public void setIsDarkTheme(boolean z) {
        TextView textView = this.c;
        wb wbVar = this.b;
        if (z) {
            nrb.q(wbVar);
            nrb.q(textView);
            wbVar.setTextColor(-1);
            textView.setTextColor(-4473925);
            return;
        }
        int i = pqb.G6;
        kqb kqbVar = this.e;
        nrb.X(wbVar, i, kqbVar);
        nrb.X(textView, pqb.A6, kqbVar);
    }

    public void setText(String str) {
        a();
        this.a.setVisibility(4);
        this.c.setVisibility(4);
        this.b.setText(str);
    }

    public void setUser(TLRPC.User user) {
        a();
        wb wbVar = this.b;
        TextView textView = this.c;
        de0 de0Var = this.a;
        if (user == null) {
            wbVar.setText("");
            textView.setText("");
            de0Var.setImageDrawable(null);
            return;
        }
        rb0 rb0Var = this.d;
        rb0Var.q(user);
        TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
        if (userProfilePhoto != null && userProfilePhoto.photo_small != null) {
            de0Var.g(user, rb0Var);
        } else {
            de0Var.setImageDrawable(rb0Var);
        }
        wbVar.setText(cec.r(user));
        if (cec.p(user) != null) {
            textView.setText("@" + cec.p(user));
        } else {
            textView.setText("");
        }
        de0Var.setVisibility(0);
        textView.setVisibility(0);
    }
}
