package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class t47 extends LinearLayout {
    public final wf0 a;
    public final s47 b;
    public final TextView c;
    public final nd0 d;
    public final wue e;
    public Drawable f;
    public boolean h;
    public boolean n;

    public t47(Context context, wue wueVar) {
        super(context);
        this.h = false;
        this.e = wueVar;
        setOrientation(0);
        nd0 nd0Var = new nd0((wue) null);
        this.d = nd0Var;
        nd0Var.s(pm.M(18.0f));
        wf0 wf0Var = new wf0(context);
        this.a = wf0Var;
        wf0Var.setRoundRadius(pm.M(14.0f));
        addView(wf0Var, g2i.k(8.0f, 4.0f, 0.0f, 0.0f, 28, 28));
        s47 s47Var = new s47(context, (byte) 0);
        this.b = s47Var;
        bwe.X(s47Var, ave.A6, wueVar);
        s47Var.setTextSize(1, 15.0f);
        s47Var.setSingleLine(true);
        s47Var.setGravity(3);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        s47Var.setEllipsize(truncateAt);
        addView(s47Var, g2i.t(-2, -2, 16, 12, 0, 0, 0));
        TextView textView = new TextView(context);
        this.c = textView;
        bwe.X(textView, ave.u6, wueVar);
        textView.setTextSize(1, 15.0f);
        textView.setSingleLine(true);
        textView.setGravity(3);
        textView.setEllipsize(truncateAt);
        addView(textView, g2i.t(-2, -2, 16, 12, 0, 8, 0));
    }

    public final void a() {
        this.b.setPadding(0, 0, 0, 0);
        Drawable drawable = this.f;
        if (drawable != null) {
            if (drawable instanceof en) {
                ((en) drawable).o(this);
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
            if (drawable instanceof en) {
                f = 24.0f;
            } else {
                f = 20.0f;
            }
            int M = pm.M(f);
            if (this.f instanceof en) {
                f2 = -2.0f;
            } else {
                f2 = 0.0f;
            }
            int M2 = pm.M(f2);
            Drawable drawable2 = this.f;
            s47 s47Var = this.b;
            drawable2.setBounds(s47Var.getLeft() + M2, ((s47Var.getBottom() + s47Var.getTop()) - M) / 2, s47Var.getLeft() + M2 + M, ((s47Var.getBottom() + s47Var.getTop()) + M) / 2);
            Drawable drawable3 = this.f;
            if (drawable3 instanceof en) {
                ((en) drawable3).p(System.currentTimeMillis());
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
        if (drawable instanceof en) {
            ((en) drawable).b(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.n = false;
        Drawable drawable = this.f;
        if (drawable instanceof en) {
            ((en) drawable).o(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.h) {
            canvas.drawLine(pm.M(52.0f), getHeight() - 1, getWidth() - pm.M(8.0f), getHeight() - 1, ave.h0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(36.0f), 1073741824));
    }

    public void setChat(iqb iqbVar) {
        a();
        s47 s47Var = this.b;
        TextView textView = this.c;
        wf0 wf0Var = this.a;
        if (iqbVar == null) {
            s47Var.setText("");
            textView.setText("");
            wf0Var.setImageDrawable(null);
            return;
        }
        nd0 nd0Var = this.d;
        nd0Var.o(iqbVar);
        wsb wsbVar = iqbVar.photo;
        if (wsbVar != null && wsbVar.photo_small != null) {
            wf0Var.g(iqbVar, nd0Var);
        } else {
            wf0Var.setImageDrawable(nd0Var);
        }
        s47Var.setText(iqbVar.title);
        String K = gd2.K(false, iqbVar);
        if (K != null) {
            textView.setText("@".concat(K));
        } else {
            textView.setText("");
        }
        wf0Var.setVisibility(0);
        textView.setVisibility(0);
    }

    public void setDivider(boolean z) {
        if (z != this.h) {
            this.h = z;
            setWillNotDraw(!z);
            invalidate();
        }
    }

    public void setEmojiSuggestion(yv6 yv6Var) {
        this.a.setVisibility(4);
        this.c.setVisibility(4);
        String str = yv6Var.a;
        if (str != null && str.startsWith("animated_")) {
            try {
                Drawable drawable = this.f;
                if (drawable instanceof en) {
                    ((en) drawable).o(this);
                    this.f = null;
                }
                en m = en.m(zhf.w0, Long.parseLong(yv6Var.a.substring(9)), null, 0);
                this.f = m;
                if (this.n) {
                    m.b(this);
                }
            } catch (Exception unused) {
                this.f = wx3.g(yv6Var.a);
            }
        } else {
            this.f = wx3.g(yv6Var.a);
        }
        Drawable drawable2 = this.f;
        s47 s47Var = this.b;
        if (drawable2 == null) {
            s47Var.setPadding(0, 0, 0, 0);
            StringBuilder sb = new StringBuilder();
            sb.append(yv6Var.a);
            sb.append(":  ");
            sb.append(yv6Var.b);
            s47Var.setText(sb);
            return;
        }
        s47Var.setPadding(pm.M(22.0f), 0, 0, 0);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(":  ");
        sb2.append(yv6Var.b);
        s47Var.setText(sb2);
    }

    public void setIsDarkTheme(boolean z) {
        TextView textView = this.c;
        s47 s47Var = this.b;
        if (z) {
            bwe.q(s47Var);
            bwe.q(textView);
            s47Var.setTextColor(-1);
            textView.setTextColor(-4473925);
            return;
        }
        int i = ave.A6;
        wue wueVar = this.e;
        bwe.X(s47Var, i, wueVar);
        bwe.X(textView, ave.u6, wueVar);
    }

    public void setText(String str) {
        a();
        this.a.setVisibility(4);
        this.c.setVisibility(4);
        this.b.setText(str);
    }

    public void setUser(s8d s8dVar) {
        a();
        s47 s47Var = this.b;
        TextView textView = this.c;
        wf0 wf0Var = this.a;
        if (s8dVar == null) {
            s47Var.setText("");
            textView.setText("");
            wf0Var.setImageDrawable(null);
            return;
        }
        nd0 nd0Var = this.d;
        nd0Var.p(s8dVar);
        q9d q9dVar = s8dVar.photo;
        if (q9dVar != null && q9dVar.photo_small != null) {
            wf0Var.g(s8dVar, nd0Var);
        } else {
            wf0Var.setImageDrawable(nd0Var);
        }
        s47Var.setText(iif.r(s8dVar));
        if (iif.p(s8dVar) != null) {
            textView.setText("@" + iif.p(s8dVar));
        } else {
            textView.setText("");
        }
        wf0Var.setVisibility(0);
        textView.setVisibility(0);
    }
}
