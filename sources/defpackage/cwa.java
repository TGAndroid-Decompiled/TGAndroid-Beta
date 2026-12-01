package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class cwa extends FrameLayout implements z94, vsb {
    public final ysb a;
    public final FrameLayout b;
    public final e05 c;
    public final ne0 d;
    public final TextView e;
    public final TextView f;
    public Integer h;
    public TLRPC.Document n;
    public final qm0 r;
    public boolean s;
    public awa w;

    public cwa(Context context, ysb ysbVar) {
        super(context);
        this.r = new qm0(0, this, q53.h, 320L, false);
        this.a = ysbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        e05 e05Var = new e05(frameLayout, ysbVar, true);
        this.c = e05Var;
        frameLayout.setBackground(e05Var);
        e05Var.x = true;
        addView(frameLayout, uxe.e(-1, -1, 119));
        ne0 ne0Var = new ne0(context);
        this.d = ne0Var;
        ne0Var.getImageReceiver().M(0);
        addView(ne0Var, uxe.d(80, 80.0f, 49, 0.0f, 17.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTypeface(gl.o());
        textView.setTextSize(1, 13.0f);
        textView.setGravity(17);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextColor(-1);
        addView(textView, uxe.d(-1, -2.0f, 0, 12.0f, 106.0f, 12.0f, 14.0f));
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setClickable(false);
        textView2.setTypeface(gl.o());
        textView2.setTextSize(1, 11.0f);
        textView2.setPadding(gl.M(5.0f), gl.M(1.0f), gl.M(5.0f), gl.M(1.0f));
        textView2.setBackground(ctb.b0(gl.M(10.0f), 285212671));
        addView(textView2, uxe.d(-2, -2.0f, 53, 0.0f, 10.0f, 10.0f, 0.0f));
    }

    public final void a() {
        int f;
        e05 e05Var = this.c;
        e05Var.A = null;
        Integer num = this.h;
        qm0 qm0Var = this.r;
        TextView textView = this.f;
        if (num != null) {
            f = ctb.v(ctb.w0(null, ctb.d6, false), ctb.p1(gl.S1(0.15f, 1.0f, qm0Var.e), this.h.intValue()));
            e05Var.A = this.h;
            this.b.invalidate();
            textView.setTextColor(yn2.f(qm0Var.e, this.h.intValue(), -1));
        } else if (this.s) {
            int i = ctb.d6;
            int w0 = ctb.w0(null, i, false);
            int i2 = ctb.G6;
            int f2 = yn2.f(qm0Var.e, yn2.f(0.05f, w0, ctb.w0(null, i2, false)), ctb.w0(null, ctb.Fi, false));
            textView.setTextColor(yn2.f(qm0Var.e, yn2.f(0.5f, ctb.w0(null, i, false), ctb.w0(null, i2, false)), -1));
            f = f2;
        } else {
            f = yn2.f(0.5f, yn2.o(this.w.a.center_color, 255), yn2.o(this.w.a.pattern_color, 255));
            textView.setTextColor(-1);
        }
        if (textView.getBackground() instanceof ShapeDrawable) {
            ((ShapeDrawable) textView.getBackground()).getPaint().setColor(f);
            textView.invalidate();
        } else if (ctb.F1(textView.getBackground(), f, false)) {
            textView.invalidate();
        }
    }

    public final void b(int i, Object obj, TLRPC.Document document, boolean z) {
        String str;
        ne0 ne0Var = this.d;
        if (document == null) {
            ne0Var.b();
            this.n = null;
        } else if (this.n == document) {
        } else {
            this.n = document;
            TLRPC.PhotoSize x = vd4.x(document.thumbs, gl.M(100.0f), false, null, false);
            ilb f = sq3.f(document, ctb.a7, 0.3f, null);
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
            ne0Var.setLayoutParams(uxe.d(i, i, 49, 0.0f, i2 + 17, 0.0f, i2));
            ne0Var.k(jq5.b(document), sb2, jq5.c(x, document), sb2, f, obj);
        }
    }

    @Override
    public final void updateColors() {
        awa awaVar;
        try {
            if (this.f != null && this.b != null && this.c != null) {
                if (this.h != null || this.s || ((awaVar = this.w) != null && awaVar.a != null)) {
                    a();
                }
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override
    public final void v(int i, float f, float f2, aa4 aa4Var) {
        a();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void D(float f, int i) {
    }
}
