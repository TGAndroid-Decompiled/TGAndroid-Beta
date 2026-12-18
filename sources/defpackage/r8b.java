package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class r8b extends FrameLayout implements df4, c6c {
    public final f6c a;
    public final FrameLayout b;
    public final l75 c;
    public final xf0 d;
    public final TextView e;
    public final TextView f;
    public Integer h;
    public TLRPC.Document n;
    public final fo0 r;
    public boolean s;
    public p8b w;

    public r8b(Context context, f6c f6cVar) {
        super(context);
        this.r = new fo0(0, this, i83.h, 320L, false);
        this.a = f6cVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        l75 l75Var = new l75(f6cVar, frameLayout, true);
        this.c = l75Var;
        frameLayout.setBackground(l75Var);
        l75Var.x = true;
        addView(frameLayout, zdf.e(-1, -1, 119));
        xf0 xf0Var = new xf0(context);
        this.d = xf0Var;
        xf0Var.getImageReceiver().L(0);
        addView(xf0Var, zdf.d(80, 80.0f, 49, 0.0f, 17.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTypeface(cm.o());
        textView.setTextSize(1, 13.0f);
        textView.setGravity(17);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextColor(-1);
        addView(textView, zdf.d(-1, -2.0f, 0, 12.0f, 106.0f, 12.0f, 14.0f));
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setClickable(false);
        textView2.setTypeface(cm.o());
        textView2.setTextSize(1, 11.0f);
        textView2.setPadding(cm.M(5.0f), cm.M(1.0f), cm.M(5.0f), cm.M(1.0f));
        textView2.setBackground(j6c.Y(cm.M(10.0f), 285212671));
        addView(textView2, zdf.d(-2, -2.0f, 53, 0.0f, 10.0f, 10.0f, 0.0f));
    }

    @Override
    public final void L(int i, float f, float f2, ef4 ef4Var) {
        a();
    }

    public final void a() {
        int f;
        l75 l75Var = this.c;
        l75Var.C = null;
        Integer num = this.h;
        fo0 fo0Var = this.r;
        TextView textView = this.f;
        if (num != null) {
            f = j6c.s(j6c.v0(null, j6c.X5, false), j6c.p1(cm.U1(0.15f, 1.0f, fo0Var.e), this.h.intValue()));
            l75Var.C = this.h;
            this.b.invalidate();
            textView.setTextColor(lq2.f(fo0Var.e, this.h.intValue(), -1));
        } else if (this.s) {
            int i = j6c.X5;
            int v0 = j6c.v0(null, i, false);
            int i2 = j6c.A6;
            int f2 = lq2.f(fo0Var.e, lq2.f(0.05f, v0, j6c.v0(null, i2, false)), j6c.v0(null, j6c.xi, false));
            textView.setTextColor(lq2.f(fo0Var.e, lq2.f(0.5f, j6c.v0(null, i, false), j6c.v0(null, i2, false)), -1));
            f = f2;
        } else {
            f = lq2.f(0.5f, lq2.o(this.w.a.center_color, 255), lq2.o(this.w.a.pattern_color, 255));
            textView.setTextColor(-1);
        }
        if (textView.getBackground() instanceof ShapeDrawable) {
            ((ShapeDrawable) textView.getBackground()).getPaint().setColor(f);
            textView.invalidate();
        } else if (j6c.F1(textView.getBackground(), f, false)) {
            textView.invalidate();
        }
    }

    public final void b(int i, Object obj, TLRPC.Document document, boolean z) {
        String str;
        xf0 xf0Var = this.d;
        if (document == null) {
            xf0Var.c();
            this.n = null;
        } else if (this.n == document) {
        } else {
            this.n = document;
            TLRPC.PhotoSize x = kj4.x(document.thumbs, cm.M(100.0f), false, null, false);
            oyb f = av3.f(document, j6c.U6, 0.3f, null);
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
            xf0Var.setLayoutParams(zdf.d(i, i, 49, 0.0f, i2 + 17, 0.0f, i2));
            xf0Var.k(qy5.b(document), sb2, qy5.c(x, document), sb2, f, obj);
        }
    }

    @Override
    public final void updateColors() {
        p8b p8bVar;
        try {
            if (this.f != null && this.b != null && this.c != null) {
                if (this.h != null || this.s || ((p8bVar = this.w) != null && p8bVar.a != null)) {
                    a();
                }
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void z0(float f, int i) {
    }
}
