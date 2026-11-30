package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class qta extends FrameLayout implements b94, hqb {
    public final kqb a;
    public final FrameLayout b;
    public final my4 c;
    public final de0 d;
    public final TextView e;
    public final TextView f;
    public Integer h;
    public TLRPC.Document n;
    public final fm0 r;
    public boolean s;
    public ota w;

    public qta(Context context, kqb kqbVar) {
        super(context);
        this.r = new fm0(0, this, t43.h, 320L, false);
        this.a = kqbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        my4 my4Var = new my4(frameLayout, kqbVar, true);
        this.c = my4Var;
        frameLayout.setBackground(my4Var);
        my4Var.x = true;
        addView(frameLayout, que.e(-1, -1, 119));
        de0 de0Var = new de0(context);
        this.d = de0Var;
        de0Var.getImageReceiver().M(0);
        addView(de0Var, que.d(80, 80.0f, 49, 0.0f, 17.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTypeface(gl.o());
        textView.setTextSize(1, 13.0f);
        textView.setGravity(17);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextColor(-1);
        addView(textView, que.d(-1, -2.0f, 0, 12.0f, 106.0f, 12.0f, 14.0f));
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setClickable(false);
        textView2.setTypeface(gl.o());
        textView2.setTextSize(1, 11.0f);
        textView2.setPadding(gl.M(5.0f), gl.M(1.0f), gl.M(5.0f), gl.M(1.0f));
        textView2.setBackground(pqb.b0(gl.M(10.0f), 285212671));
        addView(textView2, que.d(-2, -2.0f, 53, 0.0f, 10.0f, 10.0f, 0.0f));
    }

    public final void a() {
        int f;
        my4 my4Var = this.c;
        my4Var.A = null;
        Integer num = this.h;
        fm0 fm0Var = this.r;
        TextView textView = this.f;
        if (num != null) {
            f = pqb.v(pqb.w0(null, pqb.d6, false), pqb.p1(gl.S1(0.15f, 1.0f, fm0Var.e), this.h.intValue()));
            my4Var.A = this.h;
            this.b.invalidate();
            textView.setTextColor(en2.f(fm0Var.e, this.h.intValue(), -1));
        } else if (this.s) {
            int i = pqb.d6;
            int w0 = pqb.w0(null, i, false);
            int i2 = pqb.G6;
            int f2 = en2.f(fm0Var.e, en2.f(0.05f, w0, pqb.w0(null, i2, false)), pqb.w0(null, pqb.Fi, false));
            textView.setTextColor(en2.f(fm0Var.e, en2.f(0.5f, pqb.w0(null, i, false), pqb.w0(null, i2, false)), -1));
            f = f2;
        } else {
            f = en2.f(0.5f, en2.o(this.w.a.center_color, 255), en2.o(this.w.a.pattern_color, 255));
            textView.setTextColor(-1);
        }
        if (textView.getBackground() instanceof ShapeDrawable) {
            ((ShapeDrawable) textView.getBackground()).getPaint().setColor(f);
            textView.invalidate();
        } else if (pqb.F1(textView.getBackground(), f, false)) {
            textView.invalidate();
        }
    }

    public final void b(int i, Object obj, TLRPC.Document document, boolean z) {
        String str;
        de0 de0Var = this.d;
        if (document == null) {
            de0Var.b();
            this.n = null;
        } else if (this.n == document) {
        } else {
            this.n = document;
            TLRPC.PhotoSize x = tc4.x(document.thumbs, gl.M(100.0f), false, null, false);
            wib f = vp3.f(document, pqb.a7, 0.3f, null);
            StringBuilder sb = new StringBuilder();
            sb.append(i);
            sb.append("_");
            sb.append(i);
            if (z) {
                str = "_nolimit_pcache";
            } else {
                str = "";
            }
            sb.append(str);
            String sb2 = sb.toString();
            int i2 = (80 - i) / 2;
            de0Var.setLayoutParams(que.d(i, i, 49, 0.0f, i2 + 17, 0.0f, i2));
            de0Var.k(io5.b(document), sb2, io5.c(x, document), sb2, f, obj);
        }
    }

    @Override
    public final void t(int i, float f, float f2, c94 c94Var) {
        a();
    }

    @Override
    public final void updateColors() {
        ota otaVar;
        try {
            if (this.f != null && this.b != null && this.c != null) {
                if (this.h != null || this.s || ((otaVar = this.w) != null && otaVar.a != null)) {
                    a();
                }
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void v0(float f, int i) {
    }
}
