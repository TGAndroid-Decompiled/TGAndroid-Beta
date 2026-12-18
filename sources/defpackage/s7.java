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
public final class s7 extends FrameLayout implements df4, c6c {
    public int H;
    public int I;
    public pq2 J;
    public int K;
    public int L;
    public ColorFilter M;
    public int N;
    public final fo0 a;
    public pq2 b;
    public final xf0 c;
    public final ImageView d;
    public final TextView e;
    public hp4 f;
    public final b1 h;
    public final f6c n;
    public boolean r;
    public boolean s;
    public int w;
    public int x;
    public pq2 y;

    public s7(Context context, f6c f6cVar) {
        super(context);
        this.a = new fo0(0, this, i83.h, 380L, false);
        this.h = new b1(this, (byte) 4);
        this.n = f6cVar;
        xf0 xf0Var = new xf0(context);
        this.c = xf0Var;
        addView(xf0Var, zdf.c(32.0f, 32));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImageResource(2131231277);
        addView(imageView, zdf.d(24, 24.0f, 16, 8.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextSize(1, 14.0f);
        addView(textView, zdf.d(-2, -2.0f, 16, 38.0f, 0.0f, 12.0f, 0.0f));
        this.x = cm.M(28.0f);
        updateColors();
    }

    @Override
    public final void L(int i, float f, float f2, ef4 ef4Var) {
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
        canvas.drawRoundRect(0.0f, 0.0f, width, height, i, i, j6c.j0(this.w));
        super.dispatchDraw(canvas);
    }

    public hp4 getFilter() {
        return this.f;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (this.s) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(cm.M(135.0f), Integer.MIN_VALUE), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }

    public void setData(hp4 hp4Var) {
        this.f = hp4Var;
        this.s = false;
        String str = hp4Var.c;
        if (str == null) {
            str = on6.M0(hp4Var.b, null);
        }
        this.e.setText(str);
        pq2 J = j6c.J(cm.M(32.0f), hp4Var.a);
        this.b = J;
        int i = j6c.xi;
        f6c f6cVar = this.n;
        j6c.z1(J, j6c.u0(i, f6cVar), false);
        pq2 pq2Var = this.b;
        int i2 = j6c.Bi;
        j6c.z1(pq2Var, j6c.u0(i2, f6cVar), true);
        byte b = hp4Var.d;
        float f = 16.0f;
        xf0 xf0Var = this.c;
        if (b == 4) {
            TLObject tLObject = hp4Var.f;
            if (tLObject instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) tLObject;
                if (ztc.h(ztc.w0).f().id == user.id) {
                    pq2 J2 = j6c.J(cm.M(32.0f), 2131231005);
                    int M = cm.M(16.0f);
                    int M2 = cm.M(16.0f);
                    J2.e = M;
                    J2.f = M2;
                    j6c.z1(J2, j6c.u0(i, f6cVar), false);
                    j6c.z1(J2, j6c.u0(i2, f6cVar), true);
                    xf0Var.setImageDrawable(J2);
                    return;
                }
                xf0Var.getImageReceiver().p0(cm.M(16.0f));
                xf0Var.getImageReceiver().T(user, this.b, null);
            } else if (tLObject instanceof TLRPC.Chat) {
                TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                this.s = dg2.Y(chat);
                ImageReceiver imageReceiver = xf0Var.getImageReceiver();
                if (this.s) {
                    f = 10.0f;
                }
                int M3 = cm.M(f);
                this.x = M3;
                imageReceiver.p0(M3);
                xf0Var.getImageReceiver().T(chat, this.b, null);
            }
        } else if (b == 7) {
            pq2 J3 = j6c.J(cm.M(32.0f), 2131230998);
            int M4 = cm.M(16.0f);
            int M5 = cm.M(16.0f);
            J3.e = M4;
            J3.f = M5;
            j6c.z1(J3, j6c.u0(i, f6cVar), false);
            j6c.z1(J3, j6c.u0(i2, f6cVar), true);
            xf0Var.setImageDrawable(J3);
            this.y = J3;
            this.H = j6c.u0(i, f6cVar);
            this.I = j6c.u0(i2, f6cVar);
        } else {
            xf0Var.setImageDrawable(this.b);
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
        fo0 fo0Var = this.a;
        if (fo0Var.f != z) {
            b1 b1Var = this.h;
            cm.r(b1Var);
            fo0Var.a(z, true);
            if (z) {
                cm.g3(b1Var, 2000L);
            }
        }
    }

    @Override
    public final void updateColors() {
        int u0;
        float f = this.a.e;
        boolean z = this.r;
        f6c f6cVar = this.n;
        if (z) {
            u0 = j6c.p1(0.075f, j6c.u0(j6c.A6, f6cVar));
        } else {
            u0 = j6c.u0(j6c.Li, f6cVar);
        }
        int i = j6c.xi;
        int u02 = j6c.u0(i, f6cVar);
        int u03 = j6c.u0(j6c.A6, f6cVar);
        int i2 = j6c.Bi;
        int u04 = j6c.u0(i2, f6cVar);
        this.w = lq2.f(f, u0, u02);
        this.e.setTextColor(lq2.f(f, u03, u04));
        ImageView imageView = this.d;
        if (imageView.getColorFilter() != this.M || this.N != u04) {
            imageView.setColorFilter(u04);
            this.M = imageView.getColorFilter();
            this.N = u04;
        }
        imageView.setAlpha(f);
        float f2 = 0.82f * f;
        imageView.setScaleX(f2);
        imageView.setScaleY(f2);
        int u05 = j6c.u0(i, f6cVar);
        int u06 = j6c.u0(i2, f6cVar);
        pq2 pq2Var = this.b;
        if (pq2Var != null && (pq2Var != this.J || u05 != this.K || u06 != this.L)) {
            j6c.z1(pq2Var, u05, false);
            j6c.z1(this.b, u06, true);
            this.J = this.b;
            this.K = u05;
            this.L = u06;
        }
        float f3 = 1.0f - f;
        xf0 xf0Var = this.c;
        xf0Var.setAlpha(f3);
        hp4 hp4Var = this.f;
        if (hp4Var != null && hp4Var.d == 7) {
            pq2 pq2Var2 = this.y;
            if (pq2Var2 != null) {
                if (u05 != this.H || u06 != this.I) {
                    j6c.z1(pq2Var2, u05, false);
                    j6c.z1(this.y, u06, true);
                    this.H = u05;
                    this.I = u06;
                    xf0Var.invalidate();
                }
            } else {
                setData(hp4Var);
            }
        }
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void z0(float f, int i) {
    }
}
