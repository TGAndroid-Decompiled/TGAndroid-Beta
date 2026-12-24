package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class nab extends FrameLayout implements hg4, e8c {
    public final h8c a;
    public final FrameLayout b;
    public final t85 c;
    public final yg0 d;
    public final TextView e;
    public final TextView f;
    public Integer h;
    public TLRPC.Document n;
    public final fp0 r;
    public boolean s;
    public lab w;

    public nab(Context context, h8c h8cVar) {
        super(context);
        this.r = new fp0(0, this, m93.h, 320L, false);
        this.a = h8cVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        t85 t85Var = new t85(h8cVar, frameLayout, true);
        this.c = t85Var;
        frameLayout.setBackground(t85Var);
        t85Var.x = true;
        addView(frameLayout, mgf.e(-1, -1, 119));
        yg0 yg0Var = new yg0(context);
        this.d = yg0Var;
        yg0Var.getImageReceiver().L(0);
        addView(yg0Var, mgf.d(80, 80.0f, 49, 0.0f, 17.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTypeface(cn.o());
        textView.setTextSize(1, 13.0f);
        textView.setGravity(17);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextColor(-1);
        addView(textView, mgf.d(-1, -2.0f, 0, 12.0f, 106.0f, 12.0f, 14.0f));
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setClickable(false);
        textView2.setTypeface(cn.o());
        textView2.setTextSize(1, 11.0f);
        textView2.setPadding(cn.M(5.0f), cn.M(1.0f), cn.M(5.0f), cn.M(1.0f));
        textView2.setBackground(l8c.Z(cn.M(10.0f), 285212671));
        addView(textView2, mgf.d(-2, -2.0f, 53, 0.0f, 10.0f, 10.0f, 0.0f));
    }

    public final void a() {
        int f;
        t85 t85Var = this.c;
        t85Var.B = null;
        Integer num = this.h;
        fp0 fp0Var = this.r;
        TextView textView = this.f;
        if (num != null) {
            f = l8c.s(l8c.v0(null, l8c.X5, false), l8c.q1(cn.V1(0.15f, 1.0f, fp0Var.e), this.h.intValue()));
            t85Var.B = this.h;
            this.b.invalidate();
            textView.setTextColor(or2.f(fp0Var.e, this.h.intValue(), -1));
        } else if (this.s) {
            int i = l8c.X5;
            int v0 = l8c.v0(null, i, false);
            int i2 = l8c.A6;
            int f2 = or2.f(fp0Var.e, or2.f(0.05f, v0, l8c.v0(null, i2, false)), l8c.v0(null, l8c.xi, false));
            textView.setTextColor(or2.f(fp0Var.e, or2.f(0.5f, l8c.v0(null, i, false), l8c.v0(null, i2, false)), -1));
            f = f2;
        } else {
            f = or2.f(0.5f, or2.p(this.w.a.center_color, 255), or2.p(this.w.a.pattern_color, 255));
            textView.setTextColor(-1);
        }
        if (textView.getBackground() instanceof ShapeDrawable) {
            ((ShapeDrawable) textView.getBackground()).getPaint().setColor(f);
            textView.invalidate();
        } else if (l8c.G1(textView.getBackground(), f, false)) {
            textView.invalidate();
        }
    }

    public final void b(int i, Object obj, TLRPC.Document document, boolean z) {
        String str;
        yg0 yg0Var = this.d;
        if (document == null) {
            yg0Var.c();
            this.n = null;
        } else if (this.n == document) {
        } else {
            this.n = document;
            TLRPC.PhotoSize y = ok4.y(document.thumbs, cn.M(100.0f), false, null, false);
            q0c f = hw3.f(document, l8c.U6, 0.3f, null);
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
            yg0Var.setLayoutParams(mgf.d(i, i, 49, 0.0f, i2 + 17, 0.0f, i2));
            yg0Var.k(xz5.b(document), sb2, xz5.c(y, document), sb2, f, obj);
        }
    }

    @Override
    public final void updateColors() {
        lab labVar;
        try {
            if (this.f != null && this.b != null && this.c != null) {
                if (this.h != null || this.s || ((labVar = this.w) != null && labVar.a != null)) {
                    a();
                }
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void w(int i, float f, float f2, ig4 ig4Var) {
        a();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void v0(float f, int i) {
    }
}
