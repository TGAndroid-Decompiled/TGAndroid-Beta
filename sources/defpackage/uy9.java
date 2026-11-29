package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.ui.Components.EditTextBoldCursor;
public abstract class uy9 extends FrameLayout implements tqb {
    public final View a;
    public final ImageView b;
    public final d7 c;
    public final wc d;
    public final wqb e;

    public uy9(Context context, float f, wqb wqbVar) {
        super(context);
        this.e = wqbVar;
        View view = new View(context);
        this.a = view;
        view.setBackgroundDrawable(brb.b0(hm.L(18.0f), brb.v0(brb.O5, wqbVar)));
        addView(view, dve.i(-1.0f, 36.0f, 8388659, f, 11.0f, f, 0.0f));
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131232754);
        asb.s(imageView, brb.Q5, wqbVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, dve.i(36.0f, 36.0f, 8388659, f + 2.0f, 11.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.b = imageView2;
        imageView2.setScaleType(scaleType);
        d7 d7Var = new d7(this, (byte) 3);
        this.c = d7Var;
        imageView2.setImageDrawable(d7Var);
        d7Var.f = hm.L(7.0f);
        imageView2.setScaleX(0.1f);
        imageView2.setScaleY(0.1f);
        imageView2.setAlpha(0.0f);
        addView(imageView2, dve.i(36.0f, 36.0f, 8388661, f, 11.0f, f, 0.0f));
        imageView2.setOnClickListener(new uo8(this, (byte) 19));
        wc wcVar = new wc(this, context);
        this.d = wcVar;
        wcVar.setTextSize(1, 16.0f);
        asb.D(wcVar, brb.P5, wqbVar);
        asb.X(wcVar, brb.R5, wqbVar);
        wcVar.setBackgroundDrawable(null);
        wcVar.setPadding(0, 0, 0, 0);
        wcVar.setMaxLines(1);
        wcVar.setLines(1);
        wcVar.setSingleLine(true);
        wcVar.setGravity(dve.y() | 16);
        wcVar.setImeOptions(268435459);
        asb.l(wcVar, 30, brb.Di, wqbVar);
        wcVar.setCursorSize(hm.L(20.0f));
        wcVar.setCursorWidth(1.5f);
        float f2 = f + 2.0f;
        addView(wcVar, dve.i(-1.0f, 40.0f, 8388659, f2 + 38.0f, 9.0f, f2 + 30.0f, 0.0f));
        wcVar.addTextChangedListener(new ti6(this, (byte) 9));
        wcVar.setOnEditorActionListener(new j(this, (byte) 23));
    }

    public abstract void a(String str);

    public zk2 getProgressDrawable() {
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
                brb.A1(brb.v0(brb.O5, this.e), view.getBackground());
                view.invalidate();
            } catch (Exception e) {
                fd4.g(e, true);
                return;
            }
        }
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
