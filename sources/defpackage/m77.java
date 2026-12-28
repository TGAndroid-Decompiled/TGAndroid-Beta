package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class m77 extends LinearLayout {
    public final cg0 a;
    public final l77 b;
    public final TextView c;
    public final sd0 d;
    public final wie e;
    public Drawable f;
    public boolean h;
    public boolean n;

    public m77(Context context, wie wieVar) {
        super(context);
        this.h = false;
        this.e = wieVar;
        setOrientation(0);
        sd0 sd0Var = new sd0((wie) null);
        this.d = sd0Var;
        sd0Var.s(nm.M(18.0f));
        cg0 cg0Var = new cg0(context);
        this.a = cg0Var;
        cg0Var.setRoundRadius(nm.M(14.0f));
        addView(cg0Var, nqh.k(8.0f, 4.0f, 0.0f, 0.0f, 28, 28));
        l77 l77Var = new l77(context, (byte) 0);
        this.b = l77Var;
        cke.X(l77Var, aje.A6, wieVar);
        l77Var.setTextSize(1, 15.0f);
        l77Var.setSingleLine(true);
        l77Var.setGravity(3);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        l77Var.setEllipsize(truncateAt);
        addView(l77Var, nqh.t(-2, -2, 16, 12, 0, 0, 0));
        TextView textView = new TextView(context);
        this.c = textView;
        cke.X(textView, aje.u6, wieVar);
        textView.setTextSize(1, 15.0f);
        textView.setSingleLine(true);
        textView.setGravity(3);
        textView.setEllipsize(truncateAt);
        addView(textView, nqh.t(-2, -2, 16, 12, 0, 8, 0));
    }

    public final void a() {
        this.b.setPadding(0, 0, 0, 0);
        Drawable drawable = this.f;
        if (drawable != null) {
            if (drawable instanceof cn) {
                ((cn) drawable).o(this);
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
            if (drawable instanceof cn) {
                f = 24.0f;
            } else {
                f = 20.0f;
            }
            int M = nm.M(f);
            if (this.f instanceof cn) {
                f2 = -2.0f;
            } else {
                f2 = 0.0f;
            }
            int M2 = nm.M(f2);
            Drawable drawable2 = this.f;
            l77 l77Var = this.b;
            drawable2.setBounds(l77Var.getLeft() + M2, ((l77Var.getBottom() + l77Var.getTop()) - M) / 2, l77Var.getLeft() + M2 + M, ((l77Var.getBottom() + l77Var.getTop()) + M) / 2);
            Drawable drawable3 = this.f;
            if (drawable3 instanceof cn) {
                ((cn) drawable3).p(System.currentTimeMillis());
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
        if (drawable instanceof cn) {
            ((cn) drawable).b(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.n = false;
        Drawable drawable = this.f;
        if (drawable instanceof cn) {
            ((cn) drawable).o(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.h) {
            canvas.drawLine(nm.M(52.0f), getHeight() - 1, getWidth() - nm.M(8.0f), getHeight() - 1, aje.h0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(36.0f), 1073741824));
    }

    public void setChat(tub tubVar) {
        a();
        l77 l77Var = this.b;
        TextView textView = this.c;
        cg0 cg0Var = this.a;
        if (tubVar == null) {
            l77Var.setText("");
            textView.setText("");
            cg0Var.setImageDrawable(null);
            return;
        }
        sd0 sd0Var = this.d;
        sd0Var.o(tubVar);
        TLRPC.ChatPhoto chatPhoto = tubVar.photo;
        if (chatPhoto != null && chatPhoto.photo_small != null) {
            cg0Var.g(tubVar, sd0Var);
        } else {
            cg0Var.setImageDrawable(sd0Var);
        }
        l77Var.setText(tubVar.title);
        String K = pe2.K(tubVar, false);
        if (K != null) {
            textView.setText("@".concat(K));
        } else {
            textView.setText("");
        }
        cg0Var.setVisibility(0);
        textView.setVisibility(0);
    }

    public void setDivider(boolean z) {
        if (z != this.h) {
            this.h = z;
            setWillNotDraw(!z);
            invalidate();
        }
    }

    public void setEmojiSuggestion(oy6 oy6Var) {
        this.a.setVisibility(4);
        this.c.setVisibility(4);
        String str = oy6Var.a;
        if (str != null && str.startsWith("animated_")) {
            try {
                Drawable drawable = this.f;
                if (drawable instanceof cn) {
                    ((cn) drawable).o(this);
                    this.f = null;
                }
                cn m = cn.m(b6f.w0, Long.parseLong(oy6Var.a.substring(9)), null, 0);
                this.f = m;
                if (this.n) {
                    m.b(this);
                }
            } catch (Exception unused) {
                this.f = nz3.g(oy6Var.a);
            }
        } else {
            this.f = nz3.g(oy6Var.a);
        }
        Drawable drawable2 = this.f;
        l77 l77Var = this.b;
        if (drawable2 == null) {
            l77Var.setPadding(0, 0, 0, 0);
            StringBuilder sb = new StringBuilder();
            sb.append(oy6Var.a);
            sb.append(":  ");
            sb.append(oy6Var.b);
            l77Var.setText(sb);
            return;
        }
        l77Var.setPadding(nm.M(22.0f), 0, 0, 0);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(":  ");
        sb2.append(oy6Var.b);
        l77Var.setText(sb2);
    }

    public void setIsDarkTheme(boolean z) {
        TextView textView = this.c;
        l77 l77Var = this.b;
        if (z) {
            cke.q(l77Var);
            cke.q(textView);
            l77Var.setTextColor(-1);
            textView.setTextColor(-4473925);
            return;
        }
        int i = aje.A6;
        wie wieVar = this.e;
        cke.X(l77Var, i, wieVar);
        cke.X(textView, aje.u6, wieVar);
    }

    public void setText(String str) {
        a();
        this.a.setVisibility(4);
        this.c.setVisibility(4);
        this.b.setText(str);
    }

    public void setUser(qzc qzcVar) {
        a();
        l77 l77Var = this.b;
        TextView textView = this.c;
        cg0 cg0Var = this.a;
        if (qzcVar == null) {
            l77Var.setText("");
            textView.setText("");
            cg0Var.setImageDrawable(null);
            return;
        }
        sd0 sd0Var = this.d;
        sd0Var.p(qzcVar);
        TLRPC.UserProfilePhoto userProfilePhoto = qzcVar.photo;
        if (userProfilePhoto != null && userProfilePhoto.photo_small != null) {
            cg0Var.g(qzcVar, sd0Var);
        } else {
            cg0Var.setImageDrawable(sd0Var);
        }
        l77Var.setText(n6f.r(qzcVar));
        if (n6f.p(qzcVar) != null) {
            textView.setText("@" + n6f.p(qzcVar));
        } else {
            textView.setText("");
        }
        cg0Var.setVisibility(0);
        textView.setVisibility(0);
    }
}
