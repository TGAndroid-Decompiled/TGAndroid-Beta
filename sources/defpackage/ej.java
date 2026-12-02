package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class ej extends mg9 {
    public final ug j1;

    public ej(Context context, int i, w73 w73Var, ug ugVar) {
        super(1, w73Var, context, true);
        int i2;
        this.j1 = ugVar;
        this.u0 = false;
        this.t0 = false;
        ScrollView scrollView = new ScrollView(context);
        scrollView.setFillViewport(true);
        this.N = scrollView;
        FrameLayout frameLayout = new FrameLayout(context);
        scrollView.addView(frameLayout, tye.x(-1, -2, 51));
        ?? imageView = new ImageView(context);
        imageView.f(2131624180, 120, 120, null);
        imageView.d();
        frameLayout.addView((View) imageView, tye.d(160, 160.0f, 49, 17.0f, 14.0f, 17.0f, 0.0f));
        TextView textView = new TextView(context);
        op8.v(textView, 1, 24.0f);
        vub.X(textView, xtb.j5, w73Var);
        if (i == 0) {
            textView.setText(pf6.M0(2131745905, null));
        } else if (i == 6) {
            textView.setText(pf6.M0(2131745907, null));
        } else if (i == 1) {
            textView.setText(pf6.M0(2131745904, null));
        } else if (i == 2) {
            textView.setText(pf6.M0(2131745908, null));
        } else if (i == 5) {
            textView.setText(pf6.M0(2131745906, null));
        } else if (i == 100) {
            textView.setText(pf6.M0(2131745944, null));
        }
        TextView l = op8.l(frameLayout, textView, tye.d(-2, -2.0f, 49, 17.0f, 197.0f, 17.0f, 0.0f), context);
        l.setTextSize(1, 14.0f);
        vub.X(l, xtb.r5, w73Var);
        dn9.q(l, 1, null, 2131745931);
        frameLayout.addView(l, tye.d(-2, -2.0f, 49, 30.0f, 235.0f, 30.0f, 44.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.i1 = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 18.0f);
        vub.D(editTextBoldCursor, xtb.H6, w73Var);
        int i3 = xtb.G6;
        vub.X(editTextBoldCursor, i3, w73Var);
        editTextBoldCursor.setBackgroundDrawable(null);
        vub.F(editTextBoldCursor, xtb.k6, xtb.l6, xtb.p7, w73Var);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setSingleLine(true);
        if (pf6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        editTextBoldCursor.setGravity(i2);
        editTextBoldCursor.setInputType(180224);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setHint(pf6.M0(2131745932, null));
        vub.l(editTextBoldCursor, 30, i3, w73Var);
        editTextBoldCursor.setCursorSize(ol.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setOnEditorActionListener(new j(this, (byte) 20));
        frameLayout.addView(editTextBoldCursor, tye.d(-1, 36.0f, 51, 17.0f, 305.0f, 17.0f, 0.0f));
        ?? frameLayout2 = new FrameLayout(context);
        View view = new View(context);
        frameLayout2.a = view;
        view.setBackground(otb.f(xtb.Fi, 8.0f));
        frameLayout2.addView(view, tye.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(context);
        frameLayout2.b = textView2;
        textView2.setLines(1);
        textView2.setSingleLine(true);
        textView2.setGravity(1);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setGravity(17);
        vub.X(textView2, xtb.Ji, w73Var);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(ol.o());
        frameLayout2.addView(textView2, tye.e(-2, -2, 17));
        this.h1 = frameLayout2;
        frameLayout2.setBackground(null);
        frameLayout2.setText(pf6.M0(2131745922, null));
        e5f.a(frameLayout2);
        view.setOnClickListener(new w0(this, i, (byte) 22));
        frameLayout.addView((View) frameLayout2, tye.d(-1, 50.0f, 51, 0.0f, 357.0f, 0.0f, 0.0f));
        this.O0 = true;
    }
}
