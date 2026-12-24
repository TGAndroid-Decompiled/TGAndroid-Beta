package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.ui.Components.EditTextBoldCursor;
public abstract class iea extends FrameLayout implements e8c {
    public final View a;
    public final ImageView b;
    public final f7 c;
    public final ad d;
    public final h8c e;

    public iea(Context context, float f, h8c h8cVar) {
        super(context);
        this.e = h8cVar;
        View view = new View(context);
        this.a = view;
        view.setBackgroundDrawable(l8c.Z(cn.M(18.0f), l8c.u0(l8c.I5, h8cVar)));
        addView(view, mgf.i(-1.0f, 36.0f, 8388659, f, 11.0f, f, 0.0f));
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131232769);
        n9c.s(imageView, l8c.K5, h8cVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, mgf.i(36.0f, 36.0f, 8388659, f + 2.0f, 11.0f, 0.0f, 0.0f));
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
        addView(imageView2, mgf.i(36.0f, 36.0f, 8388661, f, 11.0f, f, 0.0f));
        imageView2.setOnClickListener(new h29(this, (byte) 21));
        ad adVar = new ad(this, context);
        this.d = adVar;
        adVar.setTextSize(1, 16.0f);
        n9c.D(adVar, l8c.J5, h8cVar);
        n9c.X(adVar, l8c.L5, h8cVar);
        adVar.setBackgroundDrawable(null);
        adVar.setPadding(0, 0, 0, 0);
        adVar.setMaxLines(1);
        adVar.setLines(1);
        adVar.setSingleLine(true);
        adVar.setGravity(mgf.y() | 16);
        adVar.setImeOptions(268435459);
        n9c.l(adVar, 30, l8c.vi, h8cVar);
        adVar.setCursorSize(cn.M(20.0f));
        adVar.setCursorWidth(1.5f);
        float f2 = f + 2.0f;
        addView(adVar, mgf.i(-1.0f, 40.0f, 8388659, f2 + 38.0f, 9.0f, f2 + 30.0f, 0.0f));
        adVar.addTextChangedListener(new os6(this, (byte) 11));
        adVar.setOnEditorActionListener(new t6(this, (byte) 24));
    }

    public abstract void a(String str);

    public io2 getProgressDrawable() {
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
                l8c.B1(l8c.u0(l8c.I5, this.e), view.getBackground());
                view.invalidate();
            } catch (Exception e) {
                tk4.g(e, true);
                return;
            }
        }
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
