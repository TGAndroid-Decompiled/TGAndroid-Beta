package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.ui.Components.EditTextBoldCursor;
public abstract class t0a extends FrameLayout implements ssb {
    public final View a;
    public final ImageView b;
    public final d7 c;
    public final jt0 d;
    public final vsb e;

    public t0a(Context context, float f, vsb vsbVar) {
        super(context);
        this.e = vsbVar;
        View view = new View(context);
        this.a = view;
        view.setBackgroundDrawable(zsb.b0(gl.M(18.0f), zsb.v0(zsb.O5, vsbVar)));
        addView(view, rxe.i(-1.0f, 36.0f, 8388659, f, 11.0f, f, 0.0f));
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131232756);
        xtb.s(imageView, zsb.Q5, vsbVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, rxe.i(36.0f, 36.0f, 8388659, f + 2.0f, 11.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.b = imageView2;
        imageView2.setScaleType(scaleType);
        d7 d7Var = new d7(this, (byte) 3);
        this.c = d7Var;
        imageView2.setImageDrawable(d7Var);
        d7Var.f = gl.M(7.0f);
        imageView2.setScaleX(0.1f);
        imageView2.setScaleY(0.1f);
        imageView2.setAlpha(0.0f);
        addView(imageView2, rxe.i(36.0f, 36.0f, 8388661, f, 11.0f, f, 0.0f));
        imageView2.setOnClickListener(new ds8(this, (byte) 16));
        jt0 jt0Var = new jt0(this, context);
        this.d = jt0Var;
        jt0Var.setTextSize(1, 16.0f);
        xtb.D(jt0Var, zsb.P5, vsbVar);
        xtb.X(jt0Var, zsb.R5, vsbVar);
        jt0Var.setBackgroundDrawable(null);
        jt0Var.setPadding(0, 0, 0, 0);
        jt0Var.setMaxLines(1);
        jt0Var.setLines(1);
        jt0Var.setSingleLine(true);
        jt0Var.setGravity(rxe.y() | 16);
        jt0Var.setImeOptions(268435459);
        xtb.l(jt0Var, 30, zsb.Di, vsbVar);
        jt0Var.setCursorSize(gl.M(20.0f));
        jt0Var.setCursorWidth(1.5f);
        float f2 = f + 2.0f;
        addView(jt0Var, rxe.i(-1.0f, 40.0f, 8388659, f2 + 38.0f, 9.0f, f2 + 30.0f, 0.0f));
        jt0Var.addTextChangedListener(new uk6(this, (byte) 8));
        jt0Var.setOnEditorActionListener(new j(this, (byte) 22));
    }

    public abstract void a(String str);

    public uk2 getProgressDrawable() {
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
                zsb.A1(zsb.v0(zsb.O5, this.e), view.getBackground());
                view.invalidate();
            } catch (Exception e) {
                zd4.g(e, true);
                return;
            }
        }
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
