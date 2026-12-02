package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.ui.Components.EditTextBoldCursor;
public abstract class n1a extends FrameLayout implements ptb {
    public final View a;
    public final ImageView b;
    public final d7 c;
    public final vt0 d;
    public final stb e;

    public n1a(Context context, float f, stb stbVar) {
        super(context);
        this.e = stbVar;
        View view = new View(context);
        this.a = view;
        view.setBackgroundDrawable(xtb.b0(ol.M(18.0f), xtb.v0(xtb.O5, stbVar)));
        addView(view, tye.i(-1.0f, 36.0f, 8388659, f, 11.0f, f, 0.0f));
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131232757);
        vub.s(imageView, xtb.Q5, stbVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, tye.i(36.0f, 36.0f, 8388659, f + 2.0f, 11.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.b = imageView2;
        imageView2.setScaleType(scaleType);
        d7 d7Var = new d7(this, (byte) 3);
        this.c = d7Var;
        imageView2.setImageDrawable(d7Var);
        d7Var.f = ol.M(7.0f);
        imageView2.setScaleX(0.1f);
        imageView2.setScaleY(0.1f);
        imageView2.setAlpha(0.0f);
        addView(imageView2, tye.i(36.0f, 36.0f, 8388661, f, 11.0f, f, 0.0f));
        imageView2.setOnClickListener(new xs8(this, (byte) 16));
        vt0 vt0Var = new vt0(this, context);
        this.d = vt0Var;
        vt0Var.setTextSize(1, 16.0f);
        vub.D(vt0Var, xtb.P5, stbVar);
        vub.X(vt0Var, xtb.R5, stbVar);
        vt0Var.setBackgroundDrawable(null);
        vt0Var.setPadding(0, 0, 0, 0);
        vt0Var.setMaxLines(1);
        vt0Var.setLines(1);
        vt0Var.setSingleLine(true);
        vt0Var.setGravity(tye.y() | 16);
        vt0Var.setImeOptions(268435459);
        vub.l(vt0Var, 30, xtb.Di, stbVar);
        vt0Var.setCursorSize(ol.M(20.0f));
        vt0Var.setCursorWidth(1.5f);
        float f2 = f + 2.0f;
        addView(vt0Var, tye.i(-1.0f, 40.0f, 8388659, f2 + 38.0f, 9.0f, f2 + 30.0f, 0.0f));
        vt0Var.addTextChangedListener(new pl6(this, (byte) 8));
        vt0Var.setOnEditorActionListener(new j(this, (byte) 22));
    }

    public abstract void a(String str);

    public hl2 getProgressDrawable() {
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
                xtb.A1(xtb.v0(xtb.O5, this.e), view.getBackground());
                view.invalidate();
            } catch (Exception e) {
                ve4.g(e, true);
                return;
            }
        }
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
