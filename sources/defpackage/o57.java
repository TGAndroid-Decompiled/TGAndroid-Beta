package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class o57 extends LinearLayout {
    public final bf0 a;
    public final xb b;
    public final TextView c;
    public final pc0 d;
    public final hvb e;
    public Drawable f;
    public boolean h;
    public boolean n;

    public o57(Context context, hvb hvbVar) {
        super(context);
        this.h = false;
        this.e = hvbVar;
        setOrientation(0);
        pc0 pc0Var = new pc0((hvb) null);
        this.d = pc0Var;
        pc0Var.s(pl.M(18.0f));
        bf0 bf0Var = new bf0(context);
        this.a = bf0Var;
        bf0Var.setRoundRadius(pl.M(14.0f));
        addView(bf0Var, j0f.k(8.0f, 4.0f, 0.0f, 0.0f, 28, 28));
        xb xbVar = new xb(context, (byte) 26);
        this.b = xbVar;
        jwb.X(xbVar, lvb.G6, hvbVar);
        xbVar.setTextSize(1, 15.0f);
        xbVar.setSingleLine(true);
        xbVar.setGravity(3);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        xbVar.setEllipsize(truncateAt);
        addView(xbVar, j0f.t(-2, -2, 16, 12, 0, 0, 0));
        TextView textView = new TextView(context);
        this.c = textView;
        jwb.X(textView, lvb.A6, hvbVar);
        textView.setTextSize(1, 15.0f);
        textView.setSingleLine(true);
        textView.setGravity(3);
        textView.setEllipsize(truncateAt);
        addView(textView, j0f.t(-2, -2, 16, 12, 0, 8, 0));
    }

    public final void a() {
        this.b.setPadding(0, 0, 0, 0);
        Drawable drawable = this.f;
        if (drawable != null) {
            if (drawable instanceof em) {
                ((em) drawable).o(this);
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
            if (drawable instanceof em) {
                f = 24.0f;
            } else {
                f = 20.0f;
            }
            int M = pl.M(f);
            if (this.f instanceof em) {
                f2 = -2.0f;
            } else {
                f2 = 0.0f;
            }
            int M2 = pl.M(f2);
            Drawable drawable2 = this.f;
            xb xbVar = this.b;
            drawable2.setBounds(xbVar.getLeft() + M2, ((xbVar.getBottom() + xbVar.getTop()) - M) / 2, xbVar.getLeft() + M2 + M, ((xbVar.getBottom() + xbVar.getTop()) + M) / 2);
            Drawable drawable3 = this.f;
            if (drawable3 instanceof em) {
                ((em) drawable3).p(System.currentTimeMillis());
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
        if (drawable instanceof em) {
            ((em) drawable).b(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.n = false;
        Drawable drawable = this.f;
        if (drawable instanceof em) {
            ((em) drawable).o(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.h) {
            canvas.drawLine(pl.M(52.0f), getHeight() - 1, getWidth() - pl.M(8.0f), getHeight() - 1, lvb.j0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(36.0f), 1073741824));
    }

    public void setChat(TLRPC.Chat chat) {
        a();
        xb xbVar = this.b;
        TextView textView = this.c;
        bf0 bf0Var = this.a;
        if (chat == null) {
            xbVar.setText("");
            textView.setText("");
            bf0Var.setImageDrawable(null);
            return;
        }
        pc0 pc0Var = this.d;
        pc0Var.p(chat);
        TLRPC.ChatPhoto chatPhoto = chat.photo;
        if (chatPhoto != null && chatPhoto.photo_small != null) {
            bf0Var.g(chat, pc0Var);
        } else {
            bf0Var.setImageDrawable(pc0Var);
        }
        xbVar.setText(chat.title);
        String K = ne2.K(chat, false);
        if (K != null) {
            textView.setText("@".concat(K));
        } else {
            textView.setText("");
        }
        bf0Var.setVisibility(0);
        textView.setVisibility(0);
    }

    public void setDivider(boolean z) {
        if (z != this.h) {
            this.h = z;
            setWillNotDraw(!z);
            invalidate();
        }
    }

    public void setEmojiSuggestion(ow6 ow6Var) {
        this.a.setVisibility(4);
        this.c.setVisibility(4);
        String str = ow6Var.a;
        if (str != null && str.startsWith("animated_")) {
            try {
                Drawable drawable = this.f;
                if (drawable instanceof em) {
                    ((em) drawable).o(this);
                    this.f = null;
                }
                em m = em.m(nic.t0, Long.parseLong(ow6Var.a.substring(9)), null, 0);
                this.f = m;
                if (this.n) {
                    m.b(this);
                }
            } catch (Exception unused) {
                this.f = ux3.g(ow6Var.a);
            }
        } else {
            this.f = ux3.g(ow6Var.a);
        }
        Drawable drawable2 = this.f;
        xb xbVar = this.b;
        if (drawable2 == null) {
            xbVar.setPadding(0, 0, 0, 0);
            StringBuilder sb = new StringBuilder();
            sb.append(ow6Var.a);
            sb.append(":  ");
            sb.append(ow6Var.b);
            xbVar.setText(sb);
            return;
        }
        xbVar.setPadding(pl.M(22.0f), 0, 0, 0);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(":  ");
        sb2.append(ow6Var.b);
        xbVar.setText(sb2);
    }

    public void setIsDarkTheme(boolean z) {
        TextView textView = this.c;
        xb xbVar = this.b;
        if (z) {
            jwb.q(xbVar);
            jwb.q(textView);
            xbVar.setTextColor(-1);
            textView.setTextColor(-4473925);
            return;
        }
        int i = lvb.G6;
        hvb hvbVar = this.e;
        jwb.X(xbVar, i, hvbVar);
        jwb.X(textView, lvb.A6, hvbVar);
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
        bf0 bf0Var = this.a;
        if (user == null) {
            xbVar.setText("");
            textView.setText("");
            bf0Var.setImageDrawable(null);
            return;
        }
        pc0 pc0Var = this.d;
        pc0Var.q(user);
        TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
        if (userProfilePhoto != null && userProfilePhoto.photo_small != null) {
            bf0Var.g(user, pc0Var);
        } else {
            bf0Var.setImageDrawable(pc0Var);
        }
        xbVar.setText(bjc.r(user));
        if (bjc.p(user) != null) {
            textView.setText("@" + bjc.p(user));
        } else {
            textView.setText("");
        }
        bf0Var.setVisibility(0);
        textView.setVisibility(0);
    }
}
