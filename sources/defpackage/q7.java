package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class q7 extends FrameLayout implements d94, qrb {
    public int E;
    public int F;
    public jn2 G;
    public int H;
    public int I;
    public ColorFilter J;
    public int K;
    public final fm0 a;
    public jn2 b;
    public final de0 c;
    public final ImageView d;
    public final TextView e;
    public ti4 f;
    public final c1 h;
    public final trb n;
    public boolean r;
    public boolean s;
    public int w;
    public int x;
    public jn2 y;

    public q7(Context context, trb trbVar) {
        super(context);
        this.a = new fm0(0, this, v43.h, 380L, false);
        this.h = new c1(this, (byte) 4);
        this.n = trbVar;
        de0 de0Var = new de0(context);
        this.c = de0Var;
        addView(de0Var, rwe.c(32.0f, 32));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImageResource(2131231275);
        addView(imageView, rwe.d(24, 24.0f, 16, 8.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextSize(1, 14.0f);
        addView(textView, rwe.d(-2, -2.0f, 16, 38.0f, 0.0f, 12.0f, 0.0f));
        this.x = hl.M(28.0f);
        updateColors();
    }

    @Override
    public final void B(int i, float f, float f2, e94 e94Var) {
        if (i == 0) {
            updateColors();
            invalidate();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float width = getWidth();
        float height = getHeight();
        int i = this.x;
        canvas.drawRoundRect(0.0f, 0.0f, width, height, i, i, xrb.l0(this.w));
        super.dispatchDraw(canvas);
    }

    public ti4 getFilter() {
        return this.f;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (this.s) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(hl.M(135.0f), Integer.MIN_VALUE), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }

    public void setData(ti4 ti4Var) {
        this.f = ti4Var;
        this.s = false;
        String str = ti4Var.c;
        if (str == null) {
            str = xd6.M0(ti4Var.b, null);
        }
        this.e.setText(str);
        jn2 M = xrb.M(hl.M(32.0f), ti4Var.a);
        this.b = M;
        int i = xrb.Fi;
        trb trbVar = this.n;
        xrb.z1(M, xrb.v0(i, trbVar), false);
        jn2 jn2Var = this.b;
        int i2 = xrb.Ji;
        xrb.z1(jn2Var, xrb.v0(i2, trbVar), true);
        byte b = ti4Var.d;
        float f = 16.0f;
        de0 de0Var = this.c;
        if (b == 4) {
            TLObject tLObject = ti4Var.f;
            if (tLObject instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) tLObject;
                if (wec.h(wec.t0).f().id == user.id) {
                    jn2 M2 = xrb.M(hl.M(32.0f), 2131231005);
                    int M3 = hl.M(16.0f);
                    int M4 = hl.M(16.0f);
                    M2.e = M3;
                    M2.f = M4;
                    xrb.z1(M2, xrb.v0(i, trbVar), false);
                    xrb.z1(M2, xrb.v0(i2, trbVar), true);
                    de0Var.setImageDrawable(M2);
                    return;
                }
                de0Var.getImageReceiver().q0(hl.M(16.0f));
                de0Var.getImageReceiver().U(user, this.b, null);
            } else if (tLObject instanceof TLRPC.Chat) {
                TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                this.s = gd2.Y(chat);
                ImageReceiver imageReceiver = de0Var.getImageReceiver();
                if (this.s) {
                    f = 10.0f;
                }
                int M5 = hl.M(f);
                this.x = M5;
                imageReceiver.q0(M5);
                de0Var.getImageReceiver().U(chat, this.b, null);
            }
        } else if (b == 7) {
            jn2 M6 = xrb.M(hl.M(32.0f), 2131230998);
            int M7 = hl.M(16.0f);
            int M8 = hl.M(16.0f);
            M6.e = M7;
            M6.f = M8;
            xrb.z1(M6, xrb.v0(i, trbVar), false);
            xrb.z1(M6, xrb.v0(i2, trbVar), true);
            de0Var.setImageDrawable(M6);
            this.y = M6;
            this.E = xrb.v0(i, trbVar);
            this.F = xrb.v0(i2, trbVar);
        } else {
            de0Var.setImageDrawable(this.b);
        }
    }

    public void setExpanded(boolean z) {
        TextView textView = this.e;
        if (z) {
            textView.setVisibility(0);
            return;
        }
        textView.setVisibility(8);
        setSelectedForDelete(false);
    }

    public void setSelectedForDelete(boolean z) {
        fm0 fm0Var = this.a;
        if (fm0Var.f != z) {
            c1 c1Var = this.h;
            hl.r(c1Var);
            fm0Var.a(z, true);
            if (z) {
                hl.e3(c1Var, 2000L);
            }
        }
    }

    @Override
    public final void updateColors() {
        int v0;
        float f = this.a.e;
        boolean z = this.r;
        trb trbVar = this.n;
        if (z) {
            v0 = xrb.p1(0.075f, xrb.v0(xrb.G6, trbVar));
        } else {
            v0 = xrb.v0(xrb.Ti, trbVar);
        }
        int i = xrb.Fi;
        int v02 = xrb.v0(i, trbVar);
        int v03 = xrb.v0(xrb.G6, trbVar);
        int i2 = xrb.Ji;
        int v04 = xrb.v0(i2, trbVar);
        this.w = fn2.f(f, v0, v02);
        this.e.setTextColor(fn2.f(f, v03, v04));
        ImageView imageView = this.d;
        if (imageView.getColorFilter() != this.J || this.K != v04) {
            imageView.setColorFilter(v04);
            this.J = imageView.getColorFilter();
            this.K = v04;
        }
        imageView.setAlpha(f);
        float f2 = 0.82f * f;
        imageView.setScaleX(f2);
        imageView.setScaleY(f2);
        int v05 = xrb.v0(i, trbVar);
        int v06 = xrb.v0(i2, trbVar);
        jn2 jn2Var = this.b;
        if (jn2Var != null && (jn2Var != this.G || v05 != this.H || v06 != this.I)) {
            xrb.z1(jn2Var, v05, false);
            xrb.z1(this.b, v06, true);
            this.G = this.b;
            this.H = v05;
            this.I = v06;
        }
        float f3 = 1.0f - f;
        de0 de0Var = this.c;
        de0Var.setAlpha(f3);
        ti4 ti4Var = this.f;
        if (ti4Var != null && ti4Var.d == 7) {
            jn2 jn2Var2 = this.y;
            if (jn2Var2 != null) {
                if (v05 != this.E || v06 != this.F) {
                    xrb.z1(jn2Var2, v05, false);
                    xrb.z1(this.y, v06, true);
                    this.E = v05;
                    this.F = v06;
                    de0Var.invalidate();
                }
            } else {
                setData(ti4Var);
            }
        }
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void X(float f, int i) {
    }
}
