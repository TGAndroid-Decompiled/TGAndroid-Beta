package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.ui.Components.EditTextBoldCursor;
public abstract class tz9 extends FrameLayout implements qrb {
    public final View a;
    public final ImageView b;
    public final d7 c;
    public final xs0 d;
    public final trb e;

    public tz9(Context context, float f, trb trbVar) {
        super(context);
        this.e = trbVar;
        View view = new View(context);
        this.a = view;
        view.setBackgroundDrawable(xrb.b0(hl.M(18.0f), xrb.v0(xrb.O5, trbVar)));
        addView(view, rwe.i(-1.0f, 36.0f, 8388659, f, 11.0f, f, 0.0f));
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131232756);
        vsb.s(imageView, xrb.Q5, trbVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, rwe.i(36.0f, 36.0f, 8388659, f + 2.0f, 11.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.b = imageView2;
        imageView2.setScaleType(scaleType);
        d7 d7Var = new d7(this, (byte) 3);
        this.c = d7Var;
        imageView2.setImageDrawable(d7Var);
        d7Var.f = hl.M(7.0f);
        imageView2.setScaleX(0.1f);
        imageView2.setScaleY(0.1f);
        imageView2.setAlpha(0.0f);
        addView(imageView2, rwe.i(36.0f, 36.0f, 8388661, f, 11.0f, f, 0.0f));
        imageView2.setOnClickListener(new cr8(this, (byte) 16));
        xs0 xs0Var = new xs0(this, context);
        this.d = xs0Var;
        xs0Var.setTextSize(1, 16.0f);
        vsb.D(xs0Var, xrb.P5, trbVar);
        vsb.X(xs0Var, xrb.R5, trbVar);
        xs0Var.setBackgroundDrawable(null);
        xs0Var.setPadding(0, 0, 0, 0);
        xs0Var.setMaxLines(1);
        xs0Var.setLines(1);
        xs0Var.setSingleLine(true);
        xs0Var.setGravity(rwe.y() | 16);
        xs0Var.setImeOptions(268435459);
        vsb.l(xs0Var, 30, xrb.Di, trbVar);
        xs0Var.setCursorSize(hl.M(20.0f));
        xs0Var.setCursorWidth(1.5f);
        float f2 = f + 2.0f;
        addView(xs0Var, rwe.i(-1.0f, 40.0f, 8388659, f2 + 38.0f, 9.0f, f2 + 30.0f, 0.0f));
        xs0Var.addTextChangedListener(new xj6(this, (byte) 8));
        xs0Var.setOnEditorActionListener(new j(this, (byte) 22));
    }

    public abstract void a(String str);

    public bk2 getProgressDrawable() {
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
                xrb.A1(xrb.v0(xrb.O5, this.e), view.getBackground());
                view.invalidate();
            } catch (Exception e) {
                ed4.g(e, true);
                return;
            }
        }
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
