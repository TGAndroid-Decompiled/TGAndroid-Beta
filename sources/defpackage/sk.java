package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class sk extends us9 {
    public final ii m1;

    public sk(Context context, int i, cb3 cb3Var, ii iiVar) {
        super(1, cb3Var, context, true);
        int i2;
        this.m1 = iiVar;
        this.x0 = false;
        this.w0 = false;
        ScrollView scrollView = new ScrollView(context);
        scrollView.setFillViewport(true);
        this.Q = scrollView;
        FrameLayout frameLayout = new FrameLayout(context);
        scrollView.addView(frameLayout, mgf.x(-1, -2, 51));
        ?? imageView = new ImageView(context);
        imageView.f(2131624198, 120, 120, null);
        imageView.d();
        frameLayout.addView((View) imageView, mgf.d(160, 160.0f, 49, 17.0f, 14.0f, 17.0f, 0.0f));
        TextView textView = new TextView(context);
        j19.w(textView, 1, 24.0f);
        n9c.X(textView, l8c.d5, cb3Var);
        if (i == 0) {
            textView.setText(xo6.M0(2131745750, null));
        } else if (i == 6) {
            textView.setText(xo6.M0(2131745752, null));
        } else if (i == 1) {
            textView.setText(xo6.M0(2131745749, null));
        } else if (i == 2) {
            textView.setText(xo6.M0(2131745753, null));
        } else if (i == 5) {
            textView.setText(xo6.M0(2131745751, null));
        } else if (i == 100) {
            textView.setText(xo6.M0(2131745789, null));
        }
        TextView m = j19.m(frameLayout, textView, mgf.d(-2, -2.0f, 49, 17.0f, 197.0f, 17.0f, 0.0f), context);
        m.setTextSize(1, 14.0f);
        n9c.X(m, l8c.l5, cb3Var);
        dg9.q(m, 1, null, 2131745776);
        frameLayout.addView(m, mgf.d(-2, -2.0f, 49, 30.0f, 235.0f, 30.0f, 44.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.l1 = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 18.0f);
        n9c.D(editTextBoldCursor, l8c.B6, cb3Var);
        int i3 = l8c.A6;
        n9c.X(editTextBoldCursor, i3, cb3Var);
        editTextBoldCursor.setBackgroundDrawable(null);
        n9c.F(editTextBoldCursor, l8c.e6, l8c.f6, l8c.j7, cb3Var);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setSingleLine(true);
        if (xo6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        editTextBoldCursor.setGravity(i2);
        editTextBoldCursor.setInputType(180224);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setHint(xo6.M0(2131745777, null));
        n9c.l(editTextBoldCursor, 30, i3, cb3Var);
        editTextBoldCursor.setCursorSize(cn.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setOnEditorActionListener(new t6(this, (byte) 22));
        frameLayout.addView(editTextBoldCursor, mgf.d(-1, 36.0f, 51, 17.0f, 305.0f, 17.0f, 0.0f));
        ?? frameLayout2 = new FrameLayout(context);
        View view = new View(context);
        frameLayout2.a = view;
        view.setBackground(d8c.f(l8c.xi, 8.0f));
        frameLayout2.addView(view, mgf.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(context);
        frameLayout2.b = textView2;
        textView2.setLines(1);
        textView2.setSingleLine(true);
        textView2.setGravity(1);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setGravity(17);
        n9c.X(textView2, l8c.Bi, cb3Var);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(cn.o());
        frameLayout2.addView(textView2, mgf.e(-2, -2, 17));
        this.k1 = frameLayout2;
        frameLayout2.setBackground(null);
        frameLayout2.setText(xo6.M0(2131745767, null));
        anf.a(frameLayout2);
        view.setOnClickListener(new v0(this, i, (byte) 23));
        frameLayout.addView((View) frameLayout2, mgf.d(-1, 50.0f, 51, 0.0f, 357.0f, 0.0f, 0.0f));
        this.R0 = true;
    }
}
