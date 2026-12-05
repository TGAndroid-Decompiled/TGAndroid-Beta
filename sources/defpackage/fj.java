package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class fj extends rh9 {
    public final vg j1;

    public fj(Context context, int i, w73 w73Var, vg vgVar) {
        super(1, w73Var, context, true);
        int i2;
        this.j1 = vgVar;
        this.u0 = false;
        this.t0 = false;
        ScrollView scrollView = new ScrollView(context);
        scrollView.setFillViewport(true);
        this.N = scrollView;
        FrameLayout frameLayout = new FrameLayout(context);
        scrollView.addView(frameLayout, j0f.x(-1, -2, 51));
        ?? imageView = new ImageView(context);
        imageView.f(2131624180, 120, 120, null);
        imageView.d();
        frameLayout.addView((View) imageView, j0f.d(160, 160.0f, 49, 17.0f, 14.0f, 17.0f, 0.0f));
        TextView textView = new TextView(context);
        xq8.v(textView, 1, 24.0f);
        jwb.X(textView, lvb.j5, w73Var);
        if (i == 0) {
            textView.setText(ag6.M0(2131745863, null));
        } else if (i == 6) {
            textView.setText(ag6.M0(2131745865, null));
        } else if (i == 1) {
            textView.setText(ag6.M0(2131745862, null));
        } else if (i == 2) {
            textView.setText(ag6.M0(2131745866, null));
        } else if (i == 5) {
            textView.setText(ag6.M0(2131745864, null));
        } else if (i == 100) {
            textView.setText(ag6.M0(2131745902, null));
        }
        TextView l = xq8.l(frameLayout, textView, j0f.d(-2, -2.0f, 49, 17.0f, 197.0f, 17.0f, 0.0f), context);
        l.setTextSize(1, 14.0f);
        jwb.X(l, lvb.r5, w73Var);
        io9.p(l, 1, null, 2131745889);
        frameLayout.addView(l, j0f.d(-2, -2.0f, 49, 30.0f, 235.0f, 30.0f, 44.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.i1 = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 18.0f);
        jwb.D(editTextBoldCursor, lvb.H6, w73Var);
        int i3 = lvb.G6;
        jwb.X(editTextBoldCursor, i3, w73Var);
        editTextBoldCursor.setBackgroundDrawable(null);
        jwb.F(editTextBoldCursor, lvb.k6, lvb.l6, lvb.p7, w73Var);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setSingleLine(true);
        if (ag6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        editTextBoldCursor.setGravity(i2);
        editTextBoldCursor.setInputType(180224);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setHint(ag6.M0(2131745890, null));
        jwb.l(editTextBoldCursor, 30, i3, w73Var);
        editTextBoldCursor.setCursorSize(pl.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setOnEditorActionListener(new s6(this, (byte) 19));
        frameLayout.addView(editTextBoldCursor, j0f.d(-1, 36.0f, 51, 17.0f, 305.0f, 17.0f, 0.0f));
        ?? frameLayout2 = new FrameLayout(context);
        View view = new View(context);
        frameLayout2.a = view;
        view.setBackground(dvb.f(lvb.Fi, 8.0f));
        frameLayout2.addView(view, j0f.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(context);
        frameLayout2.b = textView2;
        textView2.setLines(1);
        textView2.setSingleLine(true);
        textView2.setGravity(1);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setGravity(17);
        jwb.X(textView2, lvb.Ji, w73Var);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(pl.o());
        frameLayout2.addView(textView2, j0f.e(-2, -2, 17));
        this.h1 = frameLayout2;
        frameLayout2.setBackground(null);
        frameLayout2.setText(ag6.M0(2131745880, null));
        x6f.a(frameLayout2);
        view.setOnClickListener(new w0(this, i, (byte) 23));
        frameLayout.addView((View) frameLayout2, j0f.d(-1, 50.0f, 51, 0.0f, 357.0f, 0.0f, 0.0f));
        this.O0 = true;
    }
}
