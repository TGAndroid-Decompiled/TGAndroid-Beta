package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class m67 extends LinearLayout {
    public final lf0 a;
    public final zb b;
    public final TextView c;
    public final zc0 d;
    public final ewb e;
    public Drawable f;
    public boolean h;
    public boolean n;

    public m67(Context context, ewb ewbVar) {
        super(context);
        this.h = false;
        this.e = ewbVar;
        setOrientation(0);
        zc0 zc0Var = new zc0((ewb) null);
        this.d = zc0Var;
        zc0Var.s(am.M(18.0f));
        lf0 lf0Var = new lf0(context);
        this.a = lf0Var;
        lf0Var.setRoundRadius(am.M(14.0f));
        addView(lf0Var, b1f.k(8.0f, 4.0f, 0.0f, 0.0f, 28, 28));
        zb zbVar = new zb(context, (byte) 26);
        this.b = zbVar;
        hxb.X(zbVar, jwb.G6, ewbVar);
        zbVar.setTextSize(1, 15.0f);
        zbVar.setSingleLine(true);
        zbVar.setGravity(3);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        zbVar.setEllipsize(truncateAt);
        addView(zbVar, b1f.t(-2, -2, 16, 12, 0, 0, 0));
        TextView textView = new TextView(context);
        this.c = textView;
        hxb.X(textView, jwb.A6, ewbVar);
        textView.setTextSize(1, 15.0f);
        textView.setSingleLine(true);
        textView.setGravity(3);
        textView.setEllipsize(truncateAt);
        addView(textView, b1f.t(-2, -2, 16, 12, 0, 8, 0));
    }

    public final void a() {
        this.b.setPadding(0, 0, 0, 0);
        Drawable drawable = this.f;
        if (drawable != null) {
            if (drawable instanceof pm) {
                ((pm) drawable).o(this);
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
            if (drawable instanceof pm) {
                f = 24.0f;
            } else {
                f = 20.0f;
            }
            int M = am.M(f);
            if (this.f instanceof pm) {
                f2 = -2.0f;
            } else {
                f2 = 0.0f;
            }
            int M2 = am.M(f2);
            Drawable drawable2 = this.f;
            zb zbVar = this.b;
            drawable2.setBounds(zbVar.getLeft() + M2, ((zbVar.getBottom() + zbVar.getTop()) - M) / 2, zbVar.getLeft() + M2 + M, ((zbVar.getBottom() + zbVar.getTop()) + M) / 2);
            Drawable drawable3 = this.f;
            if (drawable3 instanceof pm) {
                ((pm) drawable3).p(System.currentTimeMillis());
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
        if (drawable instanceof pm) {
            ((pm) drawable).b(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.n = false;
        Drawable drawable = this.f;
        if (drawable instanceof pm) {
            ((pm) drawable).o(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.h) {
            canvas.drawLine(am.M(52.0f), getHeight() - 1, getWidth() - am.M(8.0f), getHeight() - 1, jwb.j0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(am.M(36.0f), 1073741824));
    }

    public void setChat(TLRPC.Chat chat) {
        a();
        zb zbVar = this.b;
        TextView textView = this.c;
        lf0 lf0Var = this.a;
        if (chat == null) {
            zbVar.setText("");
            textView.setText("");
            lf0Var.setImageDrawable(null);
            return;
        }
        zc0 zc0Var = this.d;
        zc0Var.p(chat);
        TLRPC.ChatPhoto chatPhoto = chat.photo;
        if (chatPhoto != null && chatPhoto.photo_small != null) {
            lf0Var.g(chat, zc0Var);
        } else {
            lf0Var.setImageDrawable(zc0Var);
        }
        zbVar.setText(chat.title);
        String K = ve2.K(chat, false);
        if (K != null) {
            textView.setText("@".concat(K));
        } else {
            textView.setText("");
        }
        lf0Var.setVisibility(0);
        textView.setVisibility(0);
    }

    public void setDivider(boolean z) {
        if (z != this.h) {
            this.h = z;
            setWillNotDraw(!z);
            invalidate();
        }
    }

    public void setEmojiSuggestion(nx6 nx6Var) {
        this.a.setVisibility(4);
        this.c.setVisibility(4);
        String str = nx6Var.a;
        if (str != null && str.startsWith("animated_")) {
            try {
                Drawable drawable = this.f;
                if (drawable instanceof pm) {
                    ((pm) drawable).o(this);
                    this.f = null;
                }
                pm m = pm.m(djc.t0, Long.parseLong(nx6Var.a.substring(9)), null, 0);
                this.f = m;
                if (this.n) {
                    m.b(this);
                }
            } catch (Exception unused) {
                this.f = ay3.g(nx6Var.a);
            }
        } else {
            this.f = ay3.g(nx6Var.a);
        }
        Drawable drawable2 = this.f;
        zb zbVar = this.b;
        if (drawable2 == null) {
            zbVar.setPadding(0, 0, 0, 0);
            StringBuilder sb = new StringBuilder();
            sb.append(nx6Var.a);
            sb.append(":  ");
            sb.append(nx6Var.b);
            zbVar.setText(sb);
            return;
        }
        zbVar.setPadding(am.M(22.0f), 0, 0, 0);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(":  ");
        sb2.append(nx6Var.b);
        zbVar.setText(sb2);
    }

    public void setIsDarkTheme(boolean z) {
        TextView textView = this.c;
        zb zbVar = this.b;
        if (z) {
            hxb.q(zbVar);
            hxb.q(textView);
            zbVar.setTextColor(-1);
            textView.setTextColor(-4473925);
            return;
        }
        int i = jwb.G6;
        ewb ewbVar = this.e;
        hxb.X(zbVar, i, ewbVar);
        hxb.X(textView, jwb.A6, ewbVar);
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
        lf0 lf0Var = this.a;
        if (user == null) {
            zbVar.setText("");
            textView.setText("");
            lf0Var.setImageDrawable(null);
            return;
        }
        zc0 zc0Var = this.d;
        zc0Var.q(user);
        TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
        if (userProfilePhoto != null && userProfilePhoto.photo_small != null) {
            lf0Var.g(user, zc0Var);
        } else {
            lf0Var.setImageDrawable(zc0Var);
        }
        zbVar.setText(rjc.r(user));
        if (rjc.p(user) != null) {
            textView.setText("@" + rjc.p(user));
        } else {
            textView.setText("");
        }
        lf0Var.setVisibility(0);
        textView.setVisibility(0);
    }
}
