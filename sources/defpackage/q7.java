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
public final class q7 extends FrameLayout implements y94, ssb {
    public int E;
    public int F;
    public co2 G;
    public int H;
    public int I;
    public ColorFilter J;
    public int K;
    public final qm0 a;
    public co2 b;
    public final ne0 c;
    public final ImageView d;
    public final TextView e;
    public qj4 f;
    public final c1 h;
    public final vsb n;
    public boolean r;
    public boolean s;
    public int w;
    public int x;
    public co2 y;

    public q7(Context context, vsb vsbVar) {
        super(context);
        this.a = new qm0(0, this, q53.h, 380L, false);
        this.h = new c1(this, (byte) 4);
        this.n = vsbVar;
        ne0 ne0Var = new ne0(context);
        this.c = ne0Var;
        addView(ne0Var, rxe.c(32.0f, 32));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImageResource(2131231275);
        addView(imageView, rxe.d(24, 24.0f, 16, 8.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextSize(1, 14.0f);
        addView(textView, rxe.d(-2, -2.0f, 16, 38.0f, 0.0f, 12.0f, 0.0f));
        this.x = gl.M(28.0f);
        updateColors();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float width = getWidth();
        float height = getHeight();
        int i = this.x;
        canvas.drawRoundRect(0.0f, 0.0f, width, height, i, i, zsb.l0(this.w));
        super.dispatchDraw(canvas);
    }

    public qj4 getFilter() {
        return this.f;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (this.s) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(gl.M(135.0f), Integer.MIN_VALUE), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }

    public void setData(qj4 qj4Var) {
        this.f = qj4Var;
        this.s = false;
        String str = qj4Var.c;
        if (str == null) {
            str = ue6.M0(qj4Var.b, null);
        }
        this.e.setText(str);
        co2 M = zsb.M(gl.M(32.0f), qj4Var.a);
        this.b = M;
        int i = zsb.Fi;
        vsb vsbVar = this.n;
        zsb.z1(M, zsb.v0(i, vsbVar), false);
        co2 co2Var = this.b;
        int i2 = zsb.Ji;
        zsb.z1(co2Var, zsb.v0(i2, vsbVar), true);
        byte b = qj4Var.d;
        float f = 16.0f;
        ne0 ne0Var = this.c;
        if (b == 4) {
            TLObject tLObject = qj4Var.f;
            if (tLObject instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) tLObject;
                if (yfc.h(yfc.t0).f().id == user.id) {
                    co2 M2 = zsb.M(gl.M(32.0f), 2131231005);
                    int M3 = gl.M(16.0f);
                    int M4 = gl.M(16.0f);
                    M2.e = M3;
                    M2.f = M4;
                    zsb.z1(M2, zsb.v0(i, vsbVar), false);
                    zsb.z1(M2, zsb.v0(i2, vsbVar), true);
                    ne0Var.setImageDrawable(M2);
                    return;
                }
                ne0Var.getImageReceiver().q0(gl.M(16.0f));
                ne0Var.getImageReceiver().U(user, this.b, null);
            } else if (tLObject instanceof TLRPC.Chat) {
                TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                this.s = ae2.Y(chat);
                ImageReceiver imageReceiver = ne0Var.getImageReceiver();
                if (this.s) {
                    f = 10.0f;
                }
                int M5 = gl.M(f);
                this.x = M5;
                imageReceiver.q0(M5);
                ne0Var.getImageReceiver().U(chat, this.b, null);
            }
        } else if (b == 7) {
            co2 M6 = zsb.M(gl.M(32.0f), 2131230998);
            int M7 = gl.M(16.0f);
            int M8 = gl.M(16.0f);
            M6.e = M7;
            M6.f = M8;
            zsb.z1(M6, zsb.v0(i, vsbVar), false);
            zsb.z1(M6, zsb.v0(i2, vsbVar), true);
            ne0Var.setImageDrawable(M6);
            this.y = M6;
            this.E = zsb.v0(i, vsbVar);
            this.F = zsb.v0(i2, vsbVar);
        } else {
            ne0Var.setImageDrawable(this.b);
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
        qm0 qm0Var = this.a;
        if (qm0Var.f != z) {
            c1 c1Var = this.h;
            gl.r(c1Var);
            qm0Var.a(z, true);
            if (z) {
                gl.e3(c1Var, 2000L);
            }
        }
    }

    @Override
    public final void updateColors() {
        int v0;
        float f = this.a.e;
        boolean z = this.r;
        vsb vsbVar = this.n;
        if (z) {
            v0 = zsb.p1(0.075f, zsb.v0(zsb.G6, vsbVar));
        } else {
            v0 = zsb.v0(zsb.Ti, vsbVar);
        }
        int i = zsb.Fi;
        int v02 = zsb.v0(i, vsbVar);
        int v03 = zsb.v0(zsb.G6, vsbVar);
        int i2 = zsb.Ji;
        int v04 = zsb.v0(i2, vsbVar);
        this.w = yn2.f(f, v0, v02);
        this.e.setTextColor(yn2.f(f, v03, v04));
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
        int v05 = zsb.v0(i, vsbVar);
        int v06 = zsb.v0(i2, vsbVar);
        co2 co2Var = this.b;
        if (co2Var != null && (co2Var != this.G || v05 != this.H || v06 != this.I)) {
            zsb.z1(co2Var, v05, false);
            zsb.z1(this.b, v06, true);
            this.G = this.b;
            this.H = v05;
            this.I = v06;
        }
        float f3 = 1.0f - f;
        ne0 ne0Var = this.c;
        ne0Var.setAlpha(f3);
        qj4 qj4Var = this.f;
        if (qj4Var != null && qj4Var.d == 7) {
            co2 co2Var2 = this.y;
            if (co2Var2 != null) {
                if (v05 != this.E || v06 != this.F) {
                    zsb.z1(co2Var2, v05, false);
                    zsb.z1(this.y, v06, true);
                    this.E = v05;
                    this.F = v06;
                    ne0Var.invalidate();
                }
            } else {
                setData(qj4Var);
            }
        }
        invalidate();
    }

    @Override
    public final void v(int i, float f, float f2, z94 z94Var) {
        if (i == 0) {
            updateColors();
            invalidate();
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void D(float f, int i) {
    }
}
