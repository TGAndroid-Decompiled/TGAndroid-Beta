package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.ui.Components.EditTextBoldCursor;
public abstract class g4a extends FrameLayout implements tie {
    public final View a;
    public final ImageView b;
    public final d7 c;
    public final wc d;
    public final wie e;

    public g4a(Context context, float f, wie wieVar) {
        super(context);
        this.e = wieVar;
        View view = new View(context);
        this.a = view;
        view.setBackgroundDrawable(aje.Z(nm.M(18.0f), aje.u0(aje.I5, wieVar)));
        addView(view, nqh.i(-1.0f, 36.0f, 8388659, f, 11.0f, f, 0.0f));
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131232769);
        cke.s(imageView, aje.K5, wieVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, nqh.i(36.0f, 36.0f, 8388659, f + 2.0f, 11.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.b = imageView2;
        imageView2.setScaleType(scaleType);
        d7 d7Var = new d7(this, (byte) 4);
        this.c = d7Var;
        imageView2.setImageDrawable(d7Var);
        d7Var.f = nm.M(7.0f);
        imageView2.setScaleX(0.1f);
        imageView2.setScaleY(0.1f);
        imageView2.setAlpha(0.0f);
        addView(imageView2, nqh.i(36.0f, 36.0f, 8388661, f, 11.0f, f, 0.0f));
        imageView2.setOnClickListener(new fr8(this, (byte) 22));
        wc wcVar = new wc(this, context);
        this.d = wcVar;
        wcVar.setTextSize(1, 16.0f);
        cke.D(wcVar, aje.J5, wieVar);
        cke.X(wcVar, aje.L5, wieVar);
        wcVar.setBackgroundDrawable(null);
        wcVar.setPadding(0, 0, 0, 0);
        wcVar.setMaxLines(1);
        wcVar.setLines(1);
        wcVar.setSingleLine(true);
        wcVar.setGravity(nqh.y() | 16);
        wcVar.setImeOptions(268435459);
        cke.l(wcVar, 30, aje.vi, wieVar);
        wcVar.setCursorSize(nm.M(20.0f));
        wcVar.setCursorWidth(1.5f);
        float f2 = f + 2.0f;
        addView(wcVar, nqh.i(-1.0f, 40.0f, 8388659, f2 + 38.0f, 9.0f, f2 + 30.0f, 0.0f));
        wcVar.addTextChangedListener(new h25(this, (byte) 17));
        wcVar.setOnEditorActionListener(new s6(this, (byte) 24));
    }

    public abstract void a(String str);

    public ll2 getProgressDrawable() {
        return this.c;
    }

    public View getSearchBackground() {
        return this.a;
    }

    public EditTextBoldCursor getSearchEditText() {
        return this.d;
    }

    public void setHint(String str) {
        this.d.setHint(str);
    }

    @Override
    public final void updateColors() {
        View view = this.a;
        if (view != null) {
            try {
                aje.B1(aje.u0(aje.I5, this.e), view.getBackground());
                view.invalidate();
            } catch (Exception e) {
                tg4.g(e, true);
                return;
            }
        }
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
