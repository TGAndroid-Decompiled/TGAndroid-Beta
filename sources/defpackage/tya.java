package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class tya extends FrameLayout implements wa4, kvb {
    public final nvb a;
    public final FrameLayout b;
    public final n15 c;
    public final gf0 d;
    public final TextView e;
    public final TextView f;
    public Integer h;
    public TLRPC.Document n;
    public final in0 r;
    public boolean s;
    public rya w;

    public tya(Context context, nvb nvbVar) {
        super(context);
        this.r = new in0(0, this, n63.h, 320L, false);
        this.a = nvbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        n15 n15Var = new n15(frameLayout, nvbVar, true);
        this.c = n15Var;
        frameLayout.setBackground(n15Var);
        n15Var.x = true;
        addView(frameLayout, n0f.e(-1, -1, 119));
        gf0 gf0Var = new gf0(context);
        this.d = gf0Var;
        gf0Var.getImageReceiver().M(0);
        addView(gf0Var, n0f.d(80, 80.0f, 49, 0.0f, 17.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTypeface(ul.o());
        textView.setTextSize(1, 13.0f);
        textView.setGravity(17);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextColor(-1);
        addView(textView, n0f.d(-1, -2.0f, 0, 12.0f, 106.0f, 12.0f, 14.0f));
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setClickable(false);
        textView2.setTypeface(ul.o());
        textView2.setTextSize(1, 11.0f);
        textView2.setPadding(ul.M(5.0f), ul.M(1.0f), ul.M(5.0f), ul.M(1.0f));
        textView2.setBackground(svb.b0(ul.M(10.0f), 285212671));
        addView(textView2, n0f.d(-2, -2.0f, 53, 0.0f, 10.0f, 10.0f, 0.0f));
    }

    public final void a() {
        int f;
        n15 n15Var = this.c;
        n15Var.C = null;
        Integer num = this.h;
        in0 in0Var = this.r;
        TextView textView = this.f;
        if (num != null) {
            f = svb.v(svb.x0(null, svb.d6, false), svb.r1(ul.T1(0.15f, 1.0f, in0Var.e), this.h.intValue()));
            n15Var.C = this.h;
            this.b.invalidate();
            textView.setTextColor(qo2.f(in0Var.e, this.h.intValue(), -1));
        } else if (this.s) {
            int i = svb.d6;
            int x0 = svb.x0(null, i, false);
            int i2 = svb.G6;
            int f2 = qo2.f(in0Var.e, qo2.f(0.05f, x0, svb.x0(null, i2, false)), svb.x0(null, svb.Di, false));
            textView.setTextColor(qo2.f(in0Var.e, qo2.f(0.5f, svb.x0(null, i, false), svb.x0(null, i2, false)), -1));
            f = f2;
        } else {
            f = qo2.f(0.5f, qo2.o(this.w.a.center_color, 255), qo2.o(this.w.a.pattern_color, 255));
            textView.setTextColor(-1);
        }
        if (textView.getBackground() instanceof ShapeDrawable) {
            ((ShapeDrawable) textView.getBackground()).getPaint().setColor(f);
            textView.invalidate();
        } else if (svb.H1(textView.getBackground(), f, false)) {
            textView.invalidate();
        }
    }

    public final void b(int i, Object obj, TLRPC.Document document, boolean z) {
        String str;
        gf0 gf0Var = this.d;
        if (document == null) {
            gf0Var.c();
            this.n = null;
        } else if (this.n == document) {
        } else {
            this.n = document;
            TLRPC.PhotoSize x = df4.x(document.thumbs, ul.M(100.0f), false, null, false);
            xnb f = sr3.f(document, svb.a7, 0.3f, null);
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
            gf0Var.setLayoutParams(n0f.d(i, i, 49, 0.0f, i2 + 17, 0.0f, i2));
            gf0Var.k(sr5.b(document), sb2, sr5.c(x, document), sb2, f, obj);
        }
    }

    @Override
    public final void q(int i, float f, float f2, xa4 xa4Var) {
        a();
    }

    @Override
    public final void updateColors() {
        rya ryaVar;
        try {
            if (this.f != null && this.b != null && this.c != null) {
                if (this.h != null || this.s || ((ryaVar = this.w) != null && ryaVar.a != null)) {
                    a();
                }
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void J(float f, int i) {
    }
}
