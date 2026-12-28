package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class eza extends FrameLayout implements kc4, tie {
    public final wie a;
    public final FrameLayout b;
    public final m45 c;
    public final cg0 d;
    public final TextView e;
    public final TextView f;
    public Integer h;
    public TLRPC.Document n;
    public final fo0 r;
    public boolean s;
    public cza w;

    public eza(Context context, wie wieVar) {
        super(context);
        this.r = new fo0(0, this, h63.h, 320L, false);
        this.a = wieVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        m45 m45Var = new m45(wieVar, frameLayout, true);
        this.c = m45Var;
        frameLayout.setBackground(m45Var);
        m45Var.x = true;
        addView(frameLayout, nqh.e(-1, -1, 119));
        cg0 cg0Var = new cg0(context);
        this.d = cg0Var;
        cg0Var.getImageReceiver().L(0);
        addView(cg0Var, nqh.d(80, 80.0f, 49, 0.0f, 17.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTypeface(nm.o());
        textView.setTextSize(1, 13.0f);
        textView.setGravity(17);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextColor(-1);
        addView(textView, nqh.d(-1, -2.0f, 0, 12.0f, 106.0f, 12.0f, 14.0f));
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setClickable(false);
        textView2.setTypeface(nm.o());
        textView2.setTextSize(1, 11.0f);
        textView2.setPadding(nm.M(5.0f), nm.M(1.0f), nm.M(5.0f), nm.M(1.0f));
        textView2.setBackground(aje.Z(nm.M(10.0f), 285212671));
        addView(textView2, nqh.d(-2, -2.0f, 53, 0.0f, 10.0f, 10.0f, 0.0f));
    }

    @Override
    public final void G(int i, float f, float f2, lc4 lc4Var) {
        a();
    }

    public final void a() {
        int f;
        m45 m45Var = this.c;
        m45Var.B = null;
        Integer num = this.h;
        fo0 fo0Var = this.r;
        TextView textView = this.f;
        if (num != null) {
            f = aje.s(aje.v0(null, aje.X5, false), aje.q1(nm.V1(0.15f, 1.0f, fo0Var.e), this.h.intValue()));
            m45Var.B = this.h;
            this.b.invalidate();
            textView.setTextColor(ro2.f(fo0Var.e, this.h.intValue(), -1));
        } else if (this.s) {
            int i = aje.X5;
            int v0 = aje.v0(null, i, false);
            int i2 = aje.A6;
            int f2 = ro2.f(fo0Var.e, ro2.f(0.05f, v0, aje.v0(null, i2, false)), aje.v0(null, aje.xi, false));
            textView.setTextColor(ro2.f(fo0Var.e, ro2.f(0.5f, aje.v0(null, i, false), aje.v0(null, i2, false)), -1));
            f = f2;
        } else {
            f = ro2.f(0.5f, ro2.p(this.w.a.center_color, 255), ro2.p(this.w.a.pattern_color, 255));
            textView.setTextColor(-1);
        }
        if (textView.getBackground() instanceof ShapeDrawable) {
            ((ShapeDrawable) textView.getBackground()).getPaint().setColor(f);
            textView.invalidate();
        } else if (aje.G1(textView.getBackground(), f, false)) {
            textView.invalidate();
        }
    }

    public final void b(int i, Object obj, TLRPC.Document document, boolean z) {
        String str;
        cg0 cg0Var = this.d;
        if (document == null) {
            cg0Var.c();
            this.n = null;
        } else if (this.n == document) {
        } else {
            this.n = document;
            TLRPC.PhotoSize y = og4.y(document.thumbs, nm.M(100.0f), false, null, false);
            lob f = at3.f(document, aje.U6, 0.3f, null);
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
            cg0Var.setLayoutParams(nqh.d(i, i, 49, 0.0f, i2 + 17, 0.0f, i2));
            cg0Var.k(yt5.b(document), sb2, yt5.c(y, document), sb2, f, obj);
        }
    }

    @Override
    public final void updateColors() {
        cza czaVar;
        try {
            if (this.f != null && this.b != null && this.c != null) {
                if (this.h != null || this.s || ((czaVar = this.w) != null && czaVar.a != null)) {
                    a();
                }
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void a0(float f, int i) {
    }
}
