package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class s2b extends FrameLayout implements nb4, h0c {
    public final k0c a;
    public final FrameLayout b;
    public final r35 c;
    public final mf0 d;
    public final TextView e;
    public final TextView f;
    public Integer h;
    public TLRPC.Document n;
    public final mn0 r;
    public boolean s;
    public q2b w;

    public s2b(Context context, k0c k0cVar) {
        super(context);
        this.r = new mn0(0, this, a73.h, 320L, false);
        this.a = k0cVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        r35 r35Var = new r35(k0cVar, frameLayout, true);
        this.c = r35Var;
        frameLayout.setBackground(r35Var);
        r35Var.x = true;
        addView(frameLayout, o6f.e(-1, -1, 119));
        mf0 mf0Var = new mf0(context);
        this.d = mf0Var;
        mf0Var.getImageReceiver().L(0);
        addView(mf0Var, o6f.d(80, 80.0f, 49, 0.0f, 17.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTypeface(bm.o());
        textView.setTextSize(1, 13.0f);
        textView.setGravity(17);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextColor(-1);
        addView(textView, o6f.d(-1, -2.0f, 0, 12.0f, 106.0f, 12.0f, 14.0f));
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setClickable(false);
        textView2.setTypeface(bm.o());
        textView2.setTextSize(1, 11.0f);
        textView2.setPadding(bm.M(5.0f), bm.M(1.0f), bm.M(5.0f), bm.M(1.0f));
        textView2.setBackground(p0c.Z(bm.M(10.0f), 285212671));
        addView(textView2, o6f.d(-2, -2.0f, 53, 0.0f, 10.0f, 10.0f, 0.0f));
    }

    public final void a() {
        int f;
        r35 r35Var = this.c;
        r35Var.B = null;
        Integer num = this.h;
        mn0 mn0Var = this.r;
        TextView textView = this.f;
        if (num != null) {
            f = p0c.s(p0c.v0(null, p0c.X5, false), p0c.p1(bm.V1(0.15f, 1.0f, mn0Var.e), this.h.intValue()));
            r35Var.B = this.h;
            this.b.invalidate();
            textView.setTextColor(fp2.f(mn0Var.e, this.h.intValue(), -1));
        } else if (this.s) {
            int i = p0c.X5;
            int v0 = p0c.v0(null, i, false);
            int i2 = p0c.A6;
            int f2 = fp2.f(mn0Var.e, fp2.f(0.05f, v0, p0c.v0(null, i2, false)), p0c.v0(null, p0c.xi, false));
            textView.setTextColor(fp2.f(mn0Var.e, fp2.f(0.5f, p0c.v0(null, i, false), p0c.v0(null, i2, false)), -1));
            f = f2;
        } else {
            f = fp2.f(0.5f, fp2.p(this.w.a.center_color, 255), fp2.p(this.w.a.pattern_color, 255));
            textView.setTextColor(-1);
        }
        if (textView.getBackground() instanceof ShapeDrawable) {
            ((ShapeDrawable) textView.getBackground()).getPaint().setColor(f);
            textView.invalidate();
        } else if (p0c.F1(textView.getBackground(), f, false)) {
            textView.invalidate();
        }
    }

    public final void b(int i, Object obj, TLRPC.Document document, boolean z) {
        String str;
        mf0 mf0Var = this.d;
        if (document == null) {
            mf0Var.c();
            this.n = null;
        } else if (this.n == document) {
        } else {
            this.n = document;
            TLRPC.PhotoSize y = uf4.y(document.thumbs, bm.M(100.0f), false, null, false);
            tsb f = os3.f(document, p0c.U6, 0.3f, null);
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
            mf0Var.setLayoutParams(o6f.d(i, i, 49, 0.0f, i2 + 17, 0.0f, i2));
            mf0Var.k(gu5.b(document), sb2, gu5.c(y, document), sb2, f, obj);
        }
    }

    @Override
    public final void updateColors() {
        q2b q2bVar;
        try {
            if (this.f != null && this.b != null && this.c != null) {
                if (this.h != null || this.s || ((q2bVar = this.w) != null && q2bVar.a != null)) {
                    a();
                }
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void y(int i, float f, float f2, ob4 ob4Var) {
        a();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void o0(float f, int i) {
    }
}
