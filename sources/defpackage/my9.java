package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.ui.Components.EditTextBoldCursor;
public abstract class my9 extends FrameLayout implements hqb {
    public final View a;
    public final ImageView b;
    public final d7 c;
    public final xs0 d;
    public final kqb e;

    public my9(Context context, float f, kqb kqbVar) {
        super(context);
        this.e = kqbVar;
        View view = new View(context);
        this.a = view;
        view.setBackgroundDrawable(pqb.b0(gl.M(18.0f), pqb.v0(pqb.O5, kqbVar)));
        addView(view, que.i(-1.0f, 36.0f, 8388659, f, 11.0f, f, 0.0f));
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131232756);
        nrb.s(imageView, pqb.Q5, kqbVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, que.i(36.0f, 36.0f, 8388659, f + 2.0f, 11.0f, 0.0f, 0.0f));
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
        addView(imageView2, que.i(36.0f, 36.0f, 8388661, f, 11.0f, f, 0.0f));
        imageView2.setOnClickListener(new up8(this, (byte) 16));
        xs0 xs0Var = new xs0(this, context);
        this.d = xs0Var;
        xs0Var.setTextSize(1, 16.0f);
        nrb.D(xs0Var, pqb.P5, kqbVar);
        nrb.X(xs0Var, pqb.R5, kqbVar);
        xs0Var.setBackgroundDrawable(null);
        xs0Var.setPadding(0, 0, 0, 0);
        xs0Var.setMaxLines(1);
        xs0Var.setLines(1);
        xs0Var.setSingleLine(true);
        xs0Var.setGravity(que.y() | 16);
        xs0Var.setImeOptions(268435459);
        nrb.l(xs0Var, 30, pqb.Di, kqbVar);
        xs0Var.setCursorSize(gl.M(20.0f));
        xs0Var.setCursorWidth(1.5f);
        float f2 = f + 2.0f;
        addView(xs0Var, que.i(-1.0f, 40.0f, 8388659, f2 + 38.0f, 9.0f, f2 + 30.0f, 0.0f));
        xs0Var.addTextChangedListener(new si6(this, (byte) 8));
        xs0Var.setOnEditorActionListener(new j(this, (byte) 22));
    }

    public abstract void a(String str);

    public ak2 getProgressDrawable() {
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
                pqb.A1(pqb.v0(pqb.O5, this.e), view.getBackground());
                view.invalidate();
            } catch (Exception e) {
                yc4.g(e, true);
                return;
            }
        }
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
