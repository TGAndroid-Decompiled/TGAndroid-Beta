package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class d57 extends LinearLayout {
    public final af0 a;
    public final xb b;
    public final TextView c;
    public final oc0 d;
    public final stb e;
    public Drawable f;
    public boolean h;
    public boolean n;

    public d57(Context context, stb stbVar) {
        super(context);
        this.h = false;
        this.e = stbVar;
        setOrientation(0);
        oc0 oc0Var = new oc0((stb) null);
        this.d = oc0Var;
        oc0Var.s(ol.M(18.0f));
        af0 af0Var = new af0(context);
        this.a = af0Var;
        af0Var.setRoundRadius(ol.M(14.0f));
        addView(af0Var, tye.k(8.0f, 4.0f, 0.0f, 0.0f, 28, 28));
        xb xbVar = new xb(context, (byte) 26);
        this.b = xbVar;
        vub.X(xbVar, xtb.G6, stbVar);
        xbVar.setTextSize(1, 15.0f);
        xbVar.setSingleLine(true);
        xbVar.setGravity(3);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        xbVar.setEllipsize(truncateAt);
        addView(xbVar, tye.t(-2, -2, 16, 12, 0, 0, 0));
        TextView textView = new TextView(context);
        this.c = textView;
        vub.X(textView, xtb.A6, stbVar);
        textView.setTextSize(1, 15.0f);
        textView.setSingleLine(true);
        textView.setGravity(3);
        textView.setEllipsize(truncateAt);
        addView(textView, tye.t(-2, -2, 16, 12, 0, 8, 0));
    }

    public final void a() {
        this.b.setPadding(0, 0, 0, 0);
        Drawable drawable = this.f;
        if (drawable != null) {
            if (drawable instanceof dm) {
                ((dm) drawable).o(this);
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
            if (drawable instanceof dm) {
                f = 24.0f;
            } else {
                f = 20.0f;
            }
            int M = ol.M(f);
            if (this.f instanceof dm) {
                f2 = -2.0f;
            } else {
                f2 = 0.0f;
            }
            int M2 = ol.M(f2);
            Drawable drawable2 = this.f;
            xb xbVar = this.b;
            drawable2.setBounds(xbVar.getLeft() + M2, ((xbVar.getBottom() + xbVar.getTop()) - M) / 2, xbVar.getLeft() + M2 + M, ((xbVar.getBottom() + xbVar.getTop()) + M) / 2);
            Drawable drawable3 = this.f;
            if (drawable3 instanceof dm) {
                ((dm) drawable3).p(System.currentTimeMillis());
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
        if (drawable instanceof dm) {
            ((dm) drawable).b(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.n = false;
        Drawable drawable = this.f;
        if (drawable instanceof dm) {
            ((dm) drawable).o(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.h) {
            canvas.drawLine(ol.M(52.0f), getHeight() - 1, getWidth() - ol.M(8.0f), getHeight() - 1, xtb.j0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(36.0f), 1073741824));
    }

    public void setChat(TLRPC.Chat chat) {
        a();
        xb xbVar = this.b;
        TextView textView = this.c;
        af0 af0Var = this.a;
        if (chat == null) {
            xbVar.setText("");
            textView.setText("");
            af0Var.setImageDrawable(null);
            return;
        }
        oc0 oc0Var = this.d;
        oc0Var.p(chat);
        TLRPC.ChatPhoto chatPhoto = chat.photo;
        if (chatPhoto != null && chatPhoto.photo_small != null) {
            af0Var.g(chat, oc0Var);
        } else {
            af0Var.setImageDrawable(oc0Var);
        }
        xbVar.setText(chat.title);
        String K = ne2.K(chat, false);
        if (K != null) {
            textView.setText("@".concat(K));
        } else {
            textView.setText("");
        }
        af0Var.setVisibility(0);
        textView.setVisibility(0);
    }

    public void setDivider(boolean z) {
        if (z != this.h) {
            this.h = z;
            setWillNotDraw(!z);
            invalidate();
        }
    }

    public void setEmojiSuggestion(dw6 dw6Var) {
        this.a.setVisibility(4);
        this.c.setVisibility(4);
        String str = dw6Var.a;
        if (str != null && str.startsWith("animated_")) {
            try {
                Drawable drawable = this.f;
                if (drawable instanceof dm) {
                    ((dm) drawable).o(this);
                    this.f = null;
                }
                dm m = dm.m(ygc.t0, Long.parseLong(dw6Var.a.substring(9)), null, 0);
                this.f = m;
                if (this.n) {
                    m.b(this);
                }
            } catch (Exception unused) {
                this.f = sx3.g(dw6Var.a);
            }
        } else {
            this.f = sx3.g(dw6Var.a);
        }
        Drawable drawable2 = this.f;
        xb xbVar = this.b;
        if (drawable2 == null) {
            xbVar.setPadding(0, 0, 0, 0);
            StringBuilder sb = new StringBuilder();
            sb.append(dw6Var.a);
            sb.append(":  ");
            sb.append(dw6Var.b);
            xbVar.setText(sb);
            return;
        }
        xbVar.setPadding(ol.M(22.0f), 0, 0, 0);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(":  ");
        sb2.append(dw6Var.b);
        xbVar.setText(sb2);
    }

    public void setIsDarkTheme(boolean z) {
        TextView textView = this.c;
        xb xbVar = this.b;
        if (z) {
            vub.q(xbVar);
            vub.q(textView);
            xbVar.setTextColor(-1);
            textView.setTextColor(-4473925);
            return;
        }
        int i = xtb.G6;
        stb stbVar = this.e;
        vub.X(xbVar, i, stbVar);
        vub.X(textView, xtb.A6, stbVar);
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
        af0 af0Var = this.a;
        if (user == null) {
            xbVar.setText("");
            textView.setText("");
            af0Var.setImageDrawable(null);
            return;
        }
        oc0 oc0Var = this.d;
        oc0Var.q(user);
        TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
        if (userProfilePhoto != null && userProfilePhoto.photo_small != null) {
            af0Var.g(user, oc0Var);
        } else {
            af0Var.setImageDrawable(oc0Var);
        }
        xbVar.setText(mhc.r(user));
        if (mhc.p(user) != null) {
            textView.setText("@" + mhc.p(user));
        } else {
            textView.setText("");
        }
        af0Var.setVisibility(0);
        textView.setVisibility(0);
    }
}
