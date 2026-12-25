package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.ui.Components.EditTextBoldCursor;
public abstract class ida extends FrameLayout implements w6c {
    public final View a;
    public final ImageView b;
    public final f7 c;
    public final ad d;
    public final z6c e;

    public ida(Context context, float f, z6c z6cVar) {
        super(context);
        this.e = z6cVar;
        View view = new View(context);
        this.a = view;
        view.setBackgroundDrawable(d7c.Z(cn.M(18.0f), d7c.u0(d7c.I5, z6cVar)));
        addView(view, eff.i(-1.0f, 36.0f, 8388659, f, 11.0f, f, 0.0f));
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131232769);
        f8c.s(imageView, d7c.K5, z6cVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, eff.i(36.0f, 36.0f, 8388659, f + 2.0f, 11.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.b = imageView2;
        imageView2.setScaleType(scaleType);
        f7 f7Var = new f7(this, (byte) 4);
        this.c = f7Var;
        imageView2.setImageDrawable(f7Var);
        f7Var.f = cn.M(7.0f);
        imageView2.setScaleX(0.1f);
        imageView2.setScaleY(0.1f);
        imageView2.setAlpha(0.0f);
        addView(imageView2, eff.i(36.0f, 36.0f, 8388661, f, 11.0f, f, 0.0f));
        imageView2.setOnClickListener(new uy8(this, (byte) 22));
        ad adVar = new ad(this, context);
        this.d = adVar;
        adVar.setTextSize(1, 16.0f);
        f8c.D(adVar, d7c.J5, z6cVar);
        f8c.X(adVar, d7c.L5, z6cVar);
        adVar.setBackgroundDrawable(null);
        adVar.setPadding(0, 0, 0, 0);
        adVar.setMaxLines(1);
        adVar.setLines(1);
        adVar.setSingleLine(true);
        adVar.setGravity(eff.y() | 16);
        adVar.setImeOptions(268435459);
        f8c.l(adVar, 30, d7c.vi, z6cVar);
        adVar.setCursorSize(cn.M(20.0f));
        adVar.setCursorWidth(1.5f);
        float f2 = f + 2.0f;
        addView(adVar, eff.i(-1.0f, 40.0f, 8388659, f2 + 38.0f, 9.0f, f2 + 30.0f, 0.0f));
        adVar.addTextChangedListener(new ms6(this, (byte) 11));
        adVar.setOnEditorActionListener(new t6(this, (byte) 24));
    }

    public abstract void a(String str);

    public go2 getProgressDrawable() {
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
                d7c.B1(d7c.u0(d7c.I5, this.e), view.getBackground());
                view.invalidate();
            } catch (Exception e) {
                rk4.g(e, true);
                return;
            }
        }
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
